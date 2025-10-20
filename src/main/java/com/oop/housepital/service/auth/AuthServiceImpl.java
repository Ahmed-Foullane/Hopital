package com.oop.housepital.service.auth;

import java.util.Optional;

import com.oop.housepital.entities.Personne;
import com.oop.housepital.repository.IAuthRepo;
import com.oop.housepital.repository.impl.AuthRepoImpl;

public class AuthServiceImpl implements IAuthService {

    private final IAuthRepo authRepo;
    private Personne currentUser;

    public AuthServiceImpl() {
        this.authRepo = new AuthRepoImpl();
        this.currentUser = null;
    }

    @Override
    public Optional<Personne> login(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return Optional.empty();
        }

        Optional<Personne> personne = authRepo.findByEmailAndPassword(email, password);
        
        if (personne.isPresent()) {
            this.currentUser = personne.get();
            System.out.println("Login successful for: " + currentUser.getEmail() + " with role: " + currentUser.getRole());
        } else {
            System.out.println("Login failed: Invalid credentials");
        }
        
        return personne;
    }

    @Override
    public void logout() {
        if (currentUser != null) {
            System.out.println("Logout successful for: " + currentUser.getEmail());
            this.currentUser = null;
        }
    }

    @Override
    public Optional<Personne> getCurrentUser() {
        return Optional.ofNullable(currentUser);
    }

    @Override
    public boolean isAuthenticated() {
        return currentUser != null;
    }

    @Override
    public boolean hasRole(String role) {
        if (currentUser == null) {
            return false;
        }
        return currentUser.getRole().name().equalsIgnoreCase(role);
    }
}

