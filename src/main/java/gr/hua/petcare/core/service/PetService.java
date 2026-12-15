package gr.hua.petcare.core.service;

import gr.hua.petcare.core.service.model.PetRegistrationRequest;
import gr.hua.petcare.core.service.model.PetView;

import java.util.List;

public interface PetService {
    PetView registerPet(final Long ownerId, final PetRegistrationRequest request);

    List<PetView> getPetsByOwnerId(Long ownerId);

    PetView viewPetDetails(final Long petId, final Long ownerId);

    void deletePet(Long ownerId, Long petId);
}
