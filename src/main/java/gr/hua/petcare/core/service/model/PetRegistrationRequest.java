package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.PetGender;
import gr.hua.petcare.core.model.PetSpecies;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PetRegistrationRequest(

        @NotBlank
        @Size(max = 50)
        String name,

        @NotNull
        PetSpecies species,

        @Size(max = 100)
        String breed,

        @NotNull
        PetGender gender,

        @PastOrPresent
        LocalDate birthDate

) {}