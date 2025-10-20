package com.oop.housepital.servlet.auth;

import java.io.IOException;
import java.util.Optional;

import com.oop.housepital.entities.Personne;
import com.oop.housepital.entities.enume.Role;
import com.oop.housepital.service.auth.AuthenticationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private AuthenticationService authService;
    
    @Override
    public void init() throws ServletException {
        authService = new AuthenticationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session != null && session.getAttribute("user") != null) {
            Personne user = (Personne) session.getAttribute("user");
            redirectToDashboard(response, user.getRole());
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        Optional<Personne> userOpt = authService.login(email, password);
        
        if (userOpt.isPresent()) {
            Personne user = userOpt.get();
            
            // Create session and store user
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getIdPersonne());
            session.setAttribute("userRole", user.getRole());
            session.setAttribute("userName", user.getPrenom() + " " + user.getNom());
            
            session.setMaxInactiveInterval(30 * 60);
            
            redirectToDashboard(response, user.getRole());
        } else {
            request.setAttribute("error", "Email ou mot de passe incorrect");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    
    private void redirectToDashboard(HttpServletResponse response, Role role) throws IOException {
        switch (role) {
            case ADMIN:
                response.sendRedirect("admin/dashboard");
                break;
            case DOCTEUR:
                response.sendRedirect("docteur/dashboard");
                break;
            case PATIENT:
                response.sendRedirect("patient/dashboard");
                break;
            default:
                response.sendRedirect("login");
        }
    }
}

