package gr.hua.petcare.web.ui;

import gr.hua.petcare.config.security.PetCareUserDetails;
import gr.hua.petcare.core.model.PetGender;
import gr.hua.petcare.core.model.PetSpecies;
import gr.hua.petcare.core.service.PetService;
import gr.hua.petcare.core.service.model.PetRegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RequestMapping("/client/pets")
@Controller
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        if (petService == null) {
            throw new IllegalArgumentException("PetService cannot be null");
        }
        this.petService = petService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute(
                "petRegistrationRequest",
                new PetRegistrationRequest(null, null, null, null, null)
        );

        model.addAttribute("petSpecies", PetSpecies.values());
        model.addAttribute("petGenders", PetGender.values());

        return "client/register-pet";
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('CLIENT')")
    public String registerPet(
            @Valid @ModelAttribute("petRegistrationRequest") final PetRegistrationRequest request,
            final BindingResult bindingResult,
            @AuthenticationPrincipal final PetCareUserDetails userDetails,
            final RedirectAttributes redirectAttributes,
            final Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("petSpecies", PetSpecies.values());
            model.addAttribute("petGenders", PetGender.values());

            return "client/register-pet";
        }

        petService.registerPet(userDetails.getId(), request);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Your pet was registered successfully!"
        );

        return "redirect:/client/dashboard";
    }

    @GetMapping
    @PreAuthorize("hasRole('CLIENT')")
    public String viewPets(
            @AuthenticationPrincipal final PetCareUserDetails userDetails,
            final Model model
    ) {
        model.addAttribute(
                "pets", petService.getPetsByOwnerId(userDetails.getId())
        );
        return "client/pets";
    }

    @GetMapping("/{petId}")
    @PreAuthorize("hasRole('CLIENT')")
    public String viewPetDetails(
            @AuthenticationPrincipal final PetCareUserDetails userDetails,
            final Model model,
            @PathVariable final Long petId
    ) {
        model.addAttribute(
                "pet", petService.viewPetDetails(petId, userDetails.getId())
        );
        return "client/pet-details";
    }

    @PostMapping("/{petId}/delete")
    @PreAuthorize("hasRole('CLIENT')")
    public String deletePet(
            @AuthenticationPrincipal final PetCareUserDetails userDetails,
            @PathVariable final Long petId,
            final RedirectAttributes redirectAttributes
    ) {
        petService.deletePet(userDetails.getId(), petId);
        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Pet deleted successfully!"
        );
        return "redirect:/client/pets";
    }
}
