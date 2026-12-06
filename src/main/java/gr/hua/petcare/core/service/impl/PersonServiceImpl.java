package gr.hua.petcare.core.service.impl;

import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PersonType;
import gr.hua.petcare.core.repository.PersonRepository;
import gr.hua.petcare.core.service.RegistrationService;
import gr.hua.petcare.core.service.mapper.PersonMapper;
import gr.hua.petcare.core.service.model.ClientRegistrationRequest;
import gr.hua.petcare.core.service.model.PersonView;
import gr.hua.petcare.core.service.model.RegistrationResult;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Objects;

/**
 * Service implementation for handling person-related operations, including client registration.
 * This class implements the RegistrationService interface and provides the logic for registering new clients.
 */

@Service
public class PersonServiceImpl implements RegistrationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PersonServiceImpl.class);

    private final PersonRepository personRepository;
    private final PersonMapper personMapper;
    private final PasswordEncoder passwordEncoder;

    public PersonServiceImpl(PersonRepository personRepository, PersonMapper personMapper, PasswordEncoder passwordEncoder) {
        this.personRepository = personRepository;
        this.personMapper = personMapper;
        this.passwordEncoder = passwordEncoder;
    }

    // We don't need transactional annotation here because the save operation
    // is already transactional by default in Spring Data JPA.
    @Override
    public RegistrationResult registerClient(final ClientRegistrationRequest request) {
        if (request == null) {
            // We don't need to log this because it indicated a programming error in the caller's code,
            // not an issue with the registration process itself.
            throw new IllegalArgumentException("ClientRegistrationRequest cannot be null");
        }

        // Validate the input fields to ensure they meet the required criteria.
        if (!Objects.equals(request.rawPassword(), request.confirmRawPassword())) {
            return RegistrationResult.fail("Passwords do not match.");
        }

        // Check if the email or mobile number is already in use to prevent duplicate registrations.
        if (personRepository.existsByMobileNumber(request.mobileNumber().trim())) {
            return RegistrationResult.fail("Mobile number is already in use.");
        }
        if (personRepository.existsByEmail(request.email().trim().toLowerCase(Locale.ROOT))) {
            return RegistrationResult.fail("Email is already in use.");
        }


        String encodedPassword = passwordEncoder.encode(request.rawPassword()); // using Argon2id for password hashing

        Person person = new Person(
                request.firstName().trim(),
                request.lastName().trim(),
                request.email().trim().toLowerCase(Locale.ROOT),
                request.mobileNumber().trim(),
                encodedPassword
        );

        final Person saved;

        try {
            saved = personRepository.save(person);
        } catch (DataIntegrityViolationException e) {
            return RegistrationResult.fail("Email or mobile number is already in use.");
        }

        final PersonView personView = personMapper.convertPersonToPersonView(saved);

        LOGGER.info("Successfully registered new client with id {}", personView.id());

        return RegistrationResult.success(personView);
    }
}
