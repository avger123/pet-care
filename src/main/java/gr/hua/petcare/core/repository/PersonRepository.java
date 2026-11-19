package gr.hua.petcare.core.repository;

import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PersonType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface PersonRepository extends JpaRepository<Person, Long> {
    boolean existsByMobileNumber(String mobileNumber);
    boolean existsByEmail(String email);
    Optional<Person> findByEmail(String email);

    int countByPersonType(PersonType personType);
}
