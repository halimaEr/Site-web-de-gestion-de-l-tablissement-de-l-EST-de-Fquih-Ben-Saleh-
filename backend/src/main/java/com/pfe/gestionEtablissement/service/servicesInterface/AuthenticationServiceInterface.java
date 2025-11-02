package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.model.AuthenticationResponse;
import com.pfe.gestionEtablissement.model.User;
import com.pfe.gestionEtablissement.repository.UserRepository;
import com.pfe.gestionEtablissement.service.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

public interface AuthenticationServiceInterface {
    public AuthenticationResponse register(User request);
    public AuthenticationResponse authenticate (User request);

}
