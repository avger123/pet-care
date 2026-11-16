package gr.hua.petcare.core.repository;

import gr.hua.petcare.core.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PersonRepository extends JpaRepository<Person, Long> {
    boolean existsByMobileNumber(String mobileNumber);
    boolean existsByEmail(String email);
}
