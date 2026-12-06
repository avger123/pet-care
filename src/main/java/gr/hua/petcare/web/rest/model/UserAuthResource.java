package gr.hua.petcare.web.rest.model;

import gr.hua.petcare.config.security.PetCareUserDetails;
import gr.hua.petcare.core.service.JwtService;
import gr.hua.petcare.core.service.model.LoginRequest;
import gr.hua.petcare.core.service.model.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for authentication.
 */
@RestController
@RequestMapping(value = "/api/auth", produces =MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
public class UserAuthResource {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserAuthResource(final JwtService jwtService, final AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse loginResponse(@RequestBody @Valid LoginRequest loginRequest) {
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
