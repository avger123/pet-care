package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.PetGender;
import gr.hua.petcare.core.model.PetSpecies;

import java.time.LocalDate;

public record PetView(
    Long id,
    String name,
    PetSpecies species,
    String breed,
    PetGender gender,
    LocalDate birthDate
) {
}
