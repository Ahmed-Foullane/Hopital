package com.oop.housepital.filter;

import java.io.IOException;

import com.oop.housepital.entities.Personne;
import com.oop.housepital.entities.enume.Role;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String uri = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        
        // Public paths that don't require authentication
        if (isPublicPath(uri, contextPath)) {
            chain.doFilter(request, response);
            return;
        }
        
        // Check if user is authenticated
        HttpSession session = httpRequest.getSession(false);
        Personne user = (session != null) ? (Personne) session.getAttribute("user") : null;
        
        if (user == null) {
            httpResponse.sendRedirect(contextPath + "/login");
            return;
        }
        
        if (!hasRoleAccess(uri, contextPath, user.getRole())) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Acces refuse");
            return;
        }
        
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
    }
    
    private boolean isPublicPath(String uri, String contextPath) {
        String path = uri.substring(contextPath.length());
        
        return path.equals("/") || 
               path.equals("/login") || 
               path.equals("/index.jsp") ||
               path.startsWith("/css/") ||
               path.startsWith("/js/") ||
               path.startsWith("/images/") ||
               path.startsWith("/static/");
    }
    
    private boolean hasRoleAccess(String uri, String contextPath, Role role) {
        String path = uri.substring(contextPath.length());
        
        if (path.startsWith("/admin/")) {
            return role == Role.ADMIN;
        } else if (path.startsWith("/docteur/")) {
            return role == Role.DOCTEUR;
        } else if (path.startsWith("/patient/")) {
            return role == Role.PATIENT;
        }
        
        return true;
    }
}

