package gr.hua.petcare.core.service;

import gr.hua.petcare.core.service.model.PetRegistrationRequest;
import gr.hua.petcare.core.service.model.PetView;

public interface PetService {
    PetView registerPet(final Long ownerId, final PetRegistrationRequest request);
}
