package gr.hua.petcare.core.service.model;

public record ClientRegistrationRequest(
    String firstName,
    String lastName,
    String email,
    String mobileNumber,
    String rawPassword,
    String confirmRawPassword
) {
}
