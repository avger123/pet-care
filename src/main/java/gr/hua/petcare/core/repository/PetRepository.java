package gr.hua.petcare.core.repository;

import gr.hua.petcare.core.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PetRepository  extends JpaRepository<Pet, Long> {
    List<Pet> findAllByOwnerIdOrderByNameAsc(Long ownerId);
    Optional<Pet> findByIdAndOwner_Id(Long petId, Long ownerId);
}
