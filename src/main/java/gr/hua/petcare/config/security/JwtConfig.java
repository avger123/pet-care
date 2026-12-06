package gr.hua.petcare.config.security;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
* This class is responsible for configuring the JWT encoder and decoder beans.
* It uses a secret key to sign and verify the JWT tokens.
* The secret key is read from the application properties file and must be at least 256 bits (32 bytes) long.
* The JwtEncoder bean is used to encode the JWT with the specified claims and sign it with the appropriate algorithm.
* The JwtDecoder bean is used to decode the JWT and verify its signature using the same secret key.
* */

@Configuration
public class JwtConfig{
    @Bean
    public SecretKey jwtSecretKey(@Value("${JWT_SECRET}") final String jwtSecret) throws IllegalArgumentException {
        final byte[] secretKeyBytes = Base64.getDecoder().decode(jwtSecret);

        if(secretKeyBytes.length < 32) {
            throw new IllegalArgumentException("The secret key must be at least 256 bits (32 bytes) long.");
        }
        return new SecretKeySpec(secretKeyBytes, "HmacSHA256");
    }

    @Bean
    public JwtEncoder jwtEncoder(final SecretKey jwtSecretKey) throws JwtEncodingException{
        return new NimbusJwtEncoder(
                new ImmutableSecret<>(jwtSecretKey)
        );
    }

    @Bean
    public JwtDecoder jwtDecoder(final SecretKey jwtSecretKey){
        return NimbusJwtDecoder
                .withSecretKey(jwtSecretKey)
                .macAlgorithm(MacAlgorithm.HS256) //
                .build();
    }

}
