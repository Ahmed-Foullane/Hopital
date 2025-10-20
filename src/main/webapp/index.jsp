<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.oop.housepital.entities.Personne" %> <%@ page
import="com.oop.housepital.entities.enume.Role" %> <% Personne user = (Personne)
session.getAttribute("user"); if (user != null) { Role role = user.getRole(); if
(role == Role.ADMIN) { response.sendRedirect(request.getContextPath() +
"/admin/dashboard"); return; } else if (role == Role.DOCTEUR) {
response.sendRedirect(request.getContextPath() + "/docteur/dashboard"); return;
} else if (role == Role.PATIENT) {
response.sendRedirect(request.getContextPath() + "/patient/dashboard"); return;
} } response.sendRedirect(request.getContextPath() + "/login"); %>
