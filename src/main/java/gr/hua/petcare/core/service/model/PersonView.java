package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.PersonType;

public record PersonView (
        Long id,
        String firstName,
        String lastName,
        String email,
        String mobileNumber,
        PersonType personType
){
}
