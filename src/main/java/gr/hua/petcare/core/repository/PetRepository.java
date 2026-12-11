package gr.hua.petcare.core.repository;

import gr.hua.petcare.core.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository  extends JpaRepository<Pet, Long> {}
