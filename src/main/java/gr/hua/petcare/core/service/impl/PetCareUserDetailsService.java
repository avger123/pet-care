package gr.hua.petcare.core.service.impl;

import gr.hua.petcare.config.security.PetCareUserDetails;
import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.repository.PersonRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Objects;

@Service
public class PetCareUserDetailsService implements UserDetailsService {

    private final PersonRepository personRepository;

    public PetCareUserDetailsService(final PersonRepository personRepository) {
        this.personRepository = Objects.requireNonNull(personRepository);
    }

    @Override
    public UserDetails loadUserByUsername(final String email) throws UsernameNotFoundException {

        final Person person = personRepository
                .findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .orElseThrow(() ->
                        new UsernameNotFoundException("Invalid email or password."));

        return new PetCareUserDetails(
                person.getId(),
                person.getEmail(),
                person.getEncodedPassword(),
                person.getPersonType()
        );
    }
}