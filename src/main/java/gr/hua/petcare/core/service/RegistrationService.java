package gr.hua.petcare.core.service;

import gr.hua.petcare.core.service.model.ClientRegistrationRequest;
import gr.hua.petcare.core.service.model.RegistrationResult;

public interface RegistrationService {
    RegistrationResult registerClient(final ClientRegistrationRequest request);
}
