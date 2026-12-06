package gr.hua.petcare.web.ui;

import gr.hua.petcare.config.security.PetCareUserDetails;
import gr.hua.petcare.core.service.JwtService;
import gr.hua.petcare.core.service.model.LoginRequest;
import gr.hua.petcare.core.service.model.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginController(final JwtService jwtService, AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @GetMapping("/login")
    public String showLoginForm(){

        return "login";
    }

    @PostMapping("/api/auth/login")
    public LoginResponse handleLoginFormSubmission(@Valid @RequestBody LoginRequest loginRequest) {
        final Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );
        final PetCareUserDetails userDetails = (PetCareUserDetails) authentication.getPrincipal();
        return new LoginResponse(
                jwtService.generateToken(userDetails),
                "Bearer",
                jwtService.getExpirationSeconds()
                );
    }
}
