package com.oop.housepital.service.auth;

import java.util.Optional;

import com.oop.housepital.entities.Admin;
import com.oop.housepital.entities.Docteur;
import com.oop.housepital.entities.Patient;
import com.oop.housepital.entities.Personne;
import com.oop.housepital.entities.enume.Role;
import com.oop.housepital.repository.IAuthRepo;
import com.oop.housepital.repository.impl.AuthRepoImpl;

/**
 * Main Authentication Service using SessionManager
 */
public class AuthenticationService {
    
    private final IAuthRepo authRepo;
    private final SessionManager sessionManager;
    
    public AuthenticationService() {
        this.authRepo = new AuthRepoImpl();
        this.sessionManager = SessionManager.getInstance();
    }
    
    /**
     * Authenticate user with email and password
     * @return Optional containing the authenticated user or empty if authentication fails
     */
    public Optional<Personne> login(String email, String password) {
        if (email == null || email.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            System.out.println("Login failed: Email or password is empty");
            return Optional.empty();
        }
        
        Optional<Personne> personneOpt = authRepo.findByEmailAndPassword(email, password);
        
        if (personneOpt.isPresent()) {
            Personne personne = personneOpt.get();
            sessionManager.setCurrentUser(personne);
            System.out.println("✓ Login successful!");
            System.out.println("  User: " + personne.getPrenom() + " " + personne.getNom());
            System.out.println("  Role: " + personne.getRole());
            System.out.println("  Email: " + personne.getEmail());
            return personneOpt;
        } else {
            System.out.println("✗ Login failed: Invalid email or password");
            return Optional.empty();
        }
    }
    
    /**
     * Login as Admin
     */
    public Optional<Admin> loginAsAdmin(String email, String password) {
        Optional<Personne> personne = login(email, password);
        if (personne.isPresent() && personne.get().getRole() == Role.ADMIN) {
            return Optional.of((Admin) personne.get());
        }
        if (personne.isPresent()) {
            logout(); // Clear session if role doesn't match
            System.out.println("✗ Access denied: User is not an Admin");
        }
        return Optional.empty();
    }
    
    /**
     * Login as Docteur
     */
    public Optional<Docteur> loginAsDocteur(String email, String password) {
        Optional<Personne> personne = login(email, password);
        if (personne.isPresent() && personne.get().getRole() == Role.DOCTEUR) {
            return Optional.of((Docteur) personne.get());
        }
        if (personne.isPresent()) {
            logout();
            System.out.println("✗ Access denied: User is not a Docteur");
        }
        return Optional.empty();
    }
    
    /**
     * Login as Patient
     */
    public Optional<Patient> loginAsPatient(String email, String password) {
        Optional<Personne> personne = login(email, password);
        if (personne.isPresent() && personne.get().getRole() == Role.PATIENT) {
            return Optional.of((Patient) personne.get());
        }
        if (personne.isPresent()) {
            logout();
            System.out.println("✗ Access denied: User is not a Patient");
        }
        return Optional.empty();
    }
    
    /**
     * Logout current user
     */
    public void logout() {
        if (sessionManager.isAuthenticated()) {
            Personne user = sessionManager.getCurrentUser().orElse(null);
            if (user != null) {
                System.out.println("✓ Logout successful for: " + user.getEmail());
            }
            sessionManager.clearSession();
        }
    }
    
    /**
     * Check if user is authenticated
     */
    public boolean isAuthenticated() {
        return sessionManager.isAuthenticated();
    }
    
    /**
     * Get current logged-in user
     */
    public Optional<Personne> getCurrentUser() {
        return sessionManager.getCurrentUser();
    }
    
    /**
     * Check if current user has specific role
     */
    public boolean hasRole(Role role) {
        return sessionManager.hasRole(role);
    }
    
    /**
     * Require authentication - throws exception if not authenticated
     */
    public void requireAuth() {
        if (!isAuthenticated()) {
            throw new SecurityException("Authentication required. Please login first.");
        }
    }
    
    /**
     * Require specific role - throws exception if user doesn't have the role
     */
    public void requireRole(Role role) {
        requireAuth();
        if (!hasRole(role)) {
            throw new SecurityException("Access denied. Required role: " + role);
        }
    }
    
    /**
     * Require admin role
     */
    public void requireAdmin() {
        requireRole(Role.ADMIN);
    }
    
    /**
     * Require docteur role
     */
    public void requireDocteur() {
        requireRole(Role.DOCTEUR);
    }
    
    /**
     * Require patient role
     */
    public void requirePatient() {
        requireRole(Role.PATIENT);
    }
}

