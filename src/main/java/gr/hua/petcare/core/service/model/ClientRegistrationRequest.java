package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.PersonType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;

public record ClientRegistrationRequest(
    @NotBlank(message = "First name is required")
    @Pattern(
            regexp = "^[\\p{L}\\s'-]+$",
            message = "first name must contain only letters, spaces, hyphens, or apostrophes"
    )
    @Size(max = 50, message = "First name must be at most 50 characters")
    String firstName,
    @Pattern(
            regexp = "^[\\p{L}\\s'-]+$",
            message = "Last name must contain only letters, spaces, hyphens, or apostrophes"
    )
    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name must be at most 50 characters")
    String lastName,
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    String email,
    @NotBlank(message = "Mobile number is required")
    String mobileNumber,
    @NotBlank(message = "Password is required")
    String rawPassword,
    @NotBlank(message = "Please confirm your password")
    String confirmRawPassword
) {}
