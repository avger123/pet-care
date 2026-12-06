package gr.hua.petcare.core.service.model;

public record LoginResponse (
        String token,
        String tokenType,
        long expiresIn
){}
