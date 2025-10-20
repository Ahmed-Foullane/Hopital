package com.oop.housepital.servlet.docteur;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/docteur/dashboard")
public class DocteurDashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setAttribute("pageTitle", "Tableau de Bord Docteur");
        request.getRequestDispatcher("/WEB-INF/views/docteur/dashboard.jsp").forward(request, response);
    }
}

