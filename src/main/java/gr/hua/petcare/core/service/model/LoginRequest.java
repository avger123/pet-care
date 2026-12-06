package gr.hua.petcare.core.service.model;

public record LoginRequest(
        String email,
        String password
) {
}
