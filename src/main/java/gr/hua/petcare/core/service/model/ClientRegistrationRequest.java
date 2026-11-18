package gr.hua.petcare.core.service.model;

import gr.hua.petcare.core.model.PersonType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;

public record ClientRegistrationRequest(
    @NotBlank(message = "First name cannot be blank")
    @Pattern(
            regexp = "^[\\p{L}\\s'-]+$",
            message = "Last name must contain only letters, spaces, hyphens, or apostrophes"
    )
    String firstName,
    @Pattern(
            regexp = "^[\\p{L}\\s'-]+$",
            message = "Last name must contain only letters, spaces, hyphens, or apostrophes"
    )
    @NotBlank(message = "Last name cannot be blank")
    String lastName,
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    String email,
    @NotBlank(message = "Mobile number cannot be blank")
    String mobileNumber,
    @NotBlank
    String rawPassword,
    @NotBlank
    String confirmRawPassword
) {}
