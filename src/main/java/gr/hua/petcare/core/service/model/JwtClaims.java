package gr.hua.petcare.core.service.model;

public class JwtClaims{
    private static final String AUTHORITIES_CLAIM = "authorities";
    private static final String EMAIL_CLAIM = "email";

    private JwtClaims() {
        // private constructor to prevent instantiation
    }

    public static String getAuthoritiesClaim() {
        return AUTHORITIES_CLAIM;
    }

    public static String getEmailClaim() {
        return EMAIL_CLAIM;
    }
}
