package gr.hua.petcare.core.service.mapper;

import gr.hua.petcare.core.model.Pet;
import gr.hua.petcare.core.service.model.PetView;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {
    public PetView convertPetToPetView(Pet pet) {
        return new PetView(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getBreed(),
                pet.getGender(),
                pet.getBirthDate()
        );
    }
}
