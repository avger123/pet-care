package gr.hua.petcare.core.service.model;

public record RegistrationResult(
    boolean created,
    String message,
    PersonView personView
) {
    public static RegistrationResult success(final PersonView personView) {
        if (personView == null) throw new NullPointerException();
        return new RegistrationResult(true, null, personView);
    }

    public static RegistrationResult fail(final String reason) {
        if (reason == null) throw new NullPointerException();
        if (reason.isBlank()) throw new IllegalArgumentException();
        return new RegistrationResult(false, reason, null);
    }
}
