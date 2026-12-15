package gr.hua.petcare.core.service.impl;

import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PersonType;
import gr.hua.petcare.core.repository.PersonRepository;
import gr.hua.petcare.core.service.mapper.PersonMapper;
import gr.hua.petcare.core.service.model.ClientRegistrationRequest;
import gr.hua.petcare.core.service.model.PersonView;
import gr.hua.petcare.core.service.model.RegistrationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceImplTest {

    @Mock
    private PersonMapper personMapper;


    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonServiceImpl personService;

    private ClientRegistrationRequest validRequest;

    @Captor
    private ArgumentCaptor<Person> personCaptor;

    @BeforeEach
    void setUp(){
        // check for the trimmed and lowercased values of the email and mobile number in the validRequest object
        validRequest = new ClientRegistrationRequest(
                "John ",
                "Doe ",
                "  JOHN.DOE@EXAMPLE.COM  ",
                "  1234567890  ",
                "password123",
                "password123"
        );
    }

    @Test
    @DisplayName("Test registerClient method with valid input")
    void successRegisterClient() {

        // Arrange
        when(personRepository.existsByMobileNumber(validRequest.mobileNumber().trim())).thenReturn(false);
        when(personRepository.existsByEmail(validRequest.email().trim().toLowerCase(Locale.ROOT))).thenReturn(false);
        when(passwordEncoder.encode(validRequest.rawPassword())).thenReturn("encodedPassword");

        Person savedPerson = new Person(
                validRequest.firstName().trim(),
                validRequest.lastName().trim(),
                validRequest.email().trim().toLowerCase(Locale.ROOT),
                validRequest.mobileNumber().trim(),
                "encodedPassword"
        );
        when(personRepository.save(any(Person.class))).thenReturn(savedPerson);

        PersonView expectedPersonView = new PersonView(
                savedPerson.getId(),
                savedPerson.getFirstName(),
                savedPerson.getLastName(),
                savedPerson.getEmail(),
                savedPerson.getMobileNumber(),
                savedPerson.getPersonType()
        );
        when(personMapper.convertPersonToPersonView(any(Person.class))).thenReturn(expectedPersonView);

        // Act
        RegistrationResult result = personService.registerClient(validRequest);

        verify(personRepository).existsByMobileNumber(validRequest.mobileNumber().trim());
        verify(personRepository).existsByEmail(validRequest.email().trim().toLowerCase(Locale.ROOT));
        verify(passwordEncoder).encode(validRequest.rawPassword());
        verify(personRepository).save(personCaptor.capture());
        verify(personMapper).convertPersonToPersonView(savedPerson);
        verifyNoMoreInteractions(personRepository, passwordEncoder, personMapper);
        verify(passwordEncoder).encode(validRequest.rawPassword());

        Person capturedPerson = personCaptor.getValue();

        // Assert
        assertEquals(validRequest.firstName().trim(), capturedPerson.getFirstName());
        assertEquals(validRequest.lastName().trim(), capturedPerson.getLastName());
        assertEquals(validRequest.email().trim().toLowerCase(Locale.ROOT), capturedPerson.getEmail());
        assertEquals(validRequest.mobileNumber().trim(), capturedPerson.getMobileNumber());

        assertNotNull(result);
        assertEquals(expectedPersonView, result.personView());
        assertEquals(PersonType.CLIENT, capturedPerson.getPersonType());

    }

    @Test
    @DisplayName("Test registerClient fails when passwords do not match")
    void failRegisterClientWhenPasswordsDoNotMatch() {

        // Arrange
        ClientRegistrationRequest mismatchedPasswordRequest = new ClientRegistrationRequest(
                "John",
                "Doe",
                "john.doe@example.com",
                "1234567890",
                "password123",
                "differentPassword"
        );

        // Act
        RegistrationResult result = personService.registerClient(mismatchedPasswordRequest);

        // Assert
        assertNotNull(result);
        assertFalse(result.created());
        assertEquals("Passwords do not match.", result.message());
        assertNull(result.personView());
        verifyNoInteractions(personRepository, passwordEncoder, personMapper);
    }

}