package com.oop.housepital.service.auth;

import java.util.Optional;

import com.oop.housepital.entities.Personne;
import com.oop.housepital.entities.enume.Role;

/**
 * Singleton class to manage user session across the application
 */
public class SessionManager {
    
    private static SessionManager instance;
    private Personne currentUser;
    
    private SessionManager() {
        this.currentUser = null;
    }
    
    /**
     * Get the singleton instance of SessionManager
     */
    public static SessionManager getInstance() {
        if (instance == null) {
            synchronized (SessionManager.class) {
                if (instance == null) {
                    instance = new SessionManager();
                }
            }
        }
        return instance;
    }
    
    /**
     * Set the current logged-in user
     */
    public void setCurrentUser(Personne user) {
        this.currentUser = user;
    }
    
    /**
     * Get the current logged-in user
     */
    public Optional<Personne> getCurrentUser() {
        return Optional.ofNullable(currentUser);
    }
    
    /**
     * Check if a user is currently logged in
     */
    public boolean isAuthenticated() {
        return currentUser != null;
    }
    
    /**
     * Check if current user has a specific role
     */
    public boolean hasRole(Role role) {
        return currentUser != null && currentUser.getRole() == role;
    }
    
    /**
     * Check if current user is an admin
     */
    public boolean isAdmin() {
        return hasRole(Role.ADMIN);
    }
    
    /**
     * Check if current user is a doctor
     */
    public boolean isDocteur() {
        return hasRole(Role.DOCTEUR);
    }
    
    /**
     * Check if current user is a patient
     */
    public boolean isPatient() {
        return hasRole(Role.PATIENT);
    }
    
    /**
     * Clear the current session (logout)
     */
    public void clearSession() {
        this.currentUser = null;
    }
    
    /**
     * Get the ID of the current user
     */
    public Long getCurrentUserId() {
        return currentUser != null ? currentUser.getIdPersonne() : null;
    }
    
    /**
     * Get the role of the current user
     */
    public Role getCurrentUserRole() {
        return currentUser != null ? currentUser.getRole() : null;
    }
}

