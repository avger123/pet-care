package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PetGender;
import gr.hua.petcare.core.model.PetSpecies;

public record PetView(
    Long id,
    String name,
    PetSpecies species,
    String breed,
    PetGender gender
) {
}
