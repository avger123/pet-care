package gr.hua.petcare.core.service.impl;

import gr.hua.petcare.config.exception.BusinessRuleViolationException;
import gr.hua.petcare.config.exception.ResourceNotFoundException;
import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.model.PersonType;
import gr.hua.petcare.core.model.Pet;
import gr.hua.petcare.core.repository.PersonRepository;
import gr.hua.petcare.core.repository.PetRepository;
import gr.hua.petcare.core.service.PetService;
import gr.hua.petcare.core.service.mapper.PetMapper;
import gr.hua.petcare.core.service.model.PetRegistrationRequest;
import gr.hua.petcare.core.service.model.PetView;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private static final Logger logger = LoggerFactory.getLogger(PetServiceImpl.class);

    private final PetRepository petRepository;
    private final PetMapper petMapper;
    private final PersonRepository personRepository;

    public PetServiceImpl(final PetRepository petRepository, final PetMapper petMapper, final PersonRepository personRepository) {
        this.petRepository = petRepository;
        this.petMapper = petMapper;
        this.personRepository = personRepository;
    }

    @Override
    @Transactional
    public PetView registerPet(
            final Long ownerId,
            final PetRegistrationRequest request) {
        if(request == null) {
            throw new IllegalArgumentException("Pet registration request cannot be null");
        }
        if(ownerId == null){
            throw new IllegalArgumentException("Owner id cannot be null");
        }
        final Person owner = personRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Owner with id " + ownerId + " not found"));
        if(owner.getPersonType() != PersonType.CLIENT) {
            throw new BusinessRuleViolationException("Owner with id " + ownerId + " is not a client");
        }
        final Pet pet = new Pet(
                request.name(),
                request.species(),
                request.gender(),
                request.breed(),
                request.birthDate(),
                owner
        );
        final Pet saved = petRepository.save(pet);
        final PetView petView = petMapper.convertPetToPetView(saved);

        logger.info("Pet registered successfully with id: {}", petView.id());

        return petView;
    }

    @Transactional(readOnly = true)
    public List<PetView> getPetsByOwnerId(final Long ownerId) {
        if(ownerId == null){
            throw new IllegalArgumentException("Owner id cannot be null");
        }
        final List<Pet> pets = petRepository.findAllByOwnerIdOrderByNameAsc(ownerId);
        return pets.stream()
                .map(petMapper::convertPetToPetView)
                .toList();
    }

    public PetView viewPetDetails(final Long petId, final Long ownerId) {
        if(petId == null){
            throw new IllegalArgumentException("Pet id cannot be null");
        }
        if(ownerId == null){
            throw new IllegalArgumentException("Owner id cannot be null");
        }

        final Pet pet = petRepository.findByIdAndOwner_Id(petId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pet with id " + petId + " not found for owner with id " + ownerId));

        return petMapper.convertPetToPetView(pet);
    }

    @Transactional
    public void deletePet(final Long ownerId, final Long petId) {
        if(ownerId == null){
            throw new IllegalArgumentException("Owner id cannot be null");
        }
        if(petId == null){
            throw new IllegalArgumentException("Pet id cannot be null");
        }

        final Pet pet = petRepository.findByIdAndOwner_Id(petId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pet with id " + petId + " not found for owner with id " + ownerId));

        petRepository.delete(pet);

        logger.info("Pet with id {} deleted successfully for owner with id {}", petId, ownerId);
    }
}
