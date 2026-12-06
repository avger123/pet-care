package gr.hua.petcare.web.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for testing JWT authentication.
 */

@RestController
@RequestMapping("/api/test")
public class JwtTestResource {

    @GetMapping("/protected")
    public String protectedEndpoint() {
        return "This is a protected endpoint. You are authenticated.";
    }
}
