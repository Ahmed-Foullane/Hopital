package com.oop.housepital.service.auth;

import java.util.Optional;

import com.oop.housepital.entities.Personne;

public interface IAuthService {
    Optional<Personne> login(String email, String password);
    void logout();
    Optional<Personne> getCurrentUser();
    boolean isAuthenticated();
    boolean hasRole(String role);
}

