package gr.hua.petcare.core.fixture;

import com.github.javafaker.Faker;
import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PersonType;
import gr.hua.petcare.core.repository.PersonRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Objects;
import java.util.Random;

/*
* just a fixture to create some veterinarians in the database
* It will only run if there are no veterinarians in the database
*
*/

@Component
public class VetFixture {
    private static final Logger LOGGER = LoggerFactory.getLogger(VetFixture.class);

    private final PasswordEncoder passwordEncoder;

    private final PersonRepository personRepository;

    public VetFixture(final PersonRepository personRepository, PasswordEncoder passwordEncoder) {
        this.personRepository = Objects.requireNonNull(personRepository);
        this.passwordEncoder = Objects.requireNonNull(passwordEncoder);
    }

    @Transactional
    @PostConstruct
    public void run() {
        if (personRepository.countByPersonType(PersonType.VETERINARIAN) > 0) {
            LOGGER.info("VetFixture  already initialized.");
            return;
        }

        final Faker faker = new Faker(new Locale("en-US"), new Random(42));

        final int numberOfVetsToCreate = 5;
        for (int i = 0; i < numberOfVetsToCreate; i++) {
            this.personRepository.save(
                    new Person(
                            faker.name().firstName(),
                            faker.name().lastName(),
                            "vet" + i + "@example.com",
                            "123456789" + i,
                            passwordEncoder.encode("veterinarian" + i),
                            PersonType.VETERINARIAN
            )
            );
        }
        LOGGER.info("VetFixture initialized with {} veterinarians.", numberOfVetsToCreate);
    }
}
