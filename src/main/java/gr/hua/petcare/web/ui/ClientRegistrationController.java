package gr.hua.petcare.web.ui;

import gr.hua.petcare.core.service.RegistrationService;
import gr.hua.petcare.core.service.model.ClientRegistrationRequest;
import gr.hua.petcare.core.service.model.RegistrationResult;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Objects;

@Controller
public class ClientRegistrationController {

    private final RegistrationService registrationService;

    public ClientRegistrationController(final RegistrationService registrationService) {
        if (registrationService == null) throw new NullPointerException();
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(final Model model) {
        final ClientRegistrationRequest request = new ClientRegistrationRequest("", "", "", "", "", "");
        model.addAttribute("clientRegistrationRequest", request);
        return "register";
    }

    @PostMapping("/register")
    public String handleFormSubmition(
            @Valid
            @ModelAttribute("clientRegistrationRequest")
            final ClientRegistrationRequest request,
            final BindingResult bindingResult,
            final Model model,
            final RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("clientRegistrationRequest", request);
            return "register";
        }
        if (!Objects.equals(request.rawPassword(), request.confirmRawPassword())) {
            bindingResult.rejectValue(
                    "confirmRawPassword",
                    "password.mismatch",
                    "Passwords do not match."
            );

            return "register";
        }
        final RegistrationResult result = registrationService.registerClient(request);

        if (result.created()) {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Registration successful! You can now log in."
            );
            return "redirect:/login";
        }
        model.addAttribute("clientRegistrationRequest", request);
        model.addAttribute("errorMessage", result.message());
        return "register";
    }
}
