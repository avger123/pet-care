package gr.hua.petcare.web.ui;

import gr.hua.petcare.core.service.impl.PetCareUserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    private final PetCareUserDetailsService petCareUserDetailsService;

    public LoginController(final PetCareUserDetailsService petCareUserDetailsService) {
        this.petCareUserDetailsService = petCareUserDetailsService;
    }

    @GetMapping("/login")
    public String showLoginForm(){

        return "login";
    }


}
