package gr.hua.petcare.core.service;

import gr.hua.petcare.config.security.PetCareUserDetails;

public interface JwtService {
    String generateToken(PetCareUserDetails userDetails);
    long getExpirationSeconds();
}
