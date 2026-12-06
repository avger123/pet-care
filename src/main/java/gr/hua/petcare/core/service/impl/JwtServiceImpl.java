package gr.hua.petcare.core.service.impl;

import gr.hua.petcare.config.security.PetCareUserDetails;
import gr.hua.petcare.core.service.JwtService;
import gr.hua.petcare.core.service.model.JwtClaims;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import java.time.Instant;

import java.util.Objects;

/**
 * A service class that simply generates a JWT token for a given authenticated user
 */

@Service
public class JwtServiceImpl implements JwtService {
    // The JwtEncoder is responsible for encoding the JWT with the specified claims and signing it with the appropriate algorithm.
    private final JwtEncoder jwtEncoder;
    private final long expirationSeconds;

    public JwtServiceImpl(final JwtEncoder jwtEncoder, @Value("${spring.application.jwt.expirationSeconds}") final long expirationSeconds) {
        if (expirationSeconds <= 0) {
            throw new IllegalArgumentException("JWT expiration must be greater than zero");
        }
        this.jwtEncoder = Objects.requireNonNull(jwtEncoder, "jwtEncoder must not be null");
        this.expirationSeconds = expirationSeconds;
    }

    @Override
    public String generateToken(final PetCareUserDetails petCareUserDetails) {
        final Instant now = Instant.now();
        final JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(String.valueOf(petCareUserDetails.getId())) // Who gets the token
                .issuedAt(now) // When the token was issued
                .expiresAt(now.plusSeconds(expirationSeconds)) // When the token will expire
                .claims(claimsMap -> {
                    claimsMap.put(JwtClaims.getEmailClaim(), petCareUserDetails.getUsername());
                    // authorities are stored as plain strings because a JWT payload is JSON
                    claimsMap.put(JwtClaims.getAuthoritiesClaim(), petCareUserDetails.getAuthorities()
                            .stream()
                            .map(GrantedAuthority::getAuthority)
                            .toList());
                })
                .build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build(); // HS256 is a symmetric algorithm that uses the same secret key for both signing and verifying the JWT.
        return jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();
    }
    public long getExpirationSeconds() {
        return expirationSeconds;
    }
}
