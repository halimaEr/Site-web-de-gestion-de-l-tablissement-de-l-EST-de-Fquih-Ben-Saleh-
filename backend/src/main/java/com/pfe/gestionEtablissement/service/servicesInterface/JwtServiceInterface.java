package com.pfe.gestionEtablissement.service.servicesInterface;

import com.pfe.gestionEtablissement.model.User;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

public interface JwtServiceInterface {
    public String extractUsername(String token);
    public boolean isValid(String token, UserDetails user);
    public boolean isTokenExpired(String token);
    public Date extractExpiration(String token);
    public <T> T extractClaim(String token, Function<Claims, T> resolver);
    public Claims extractAllClaims(String token);
    public String generateToken(User user);
    public SecretKey getSigninKey();
}
