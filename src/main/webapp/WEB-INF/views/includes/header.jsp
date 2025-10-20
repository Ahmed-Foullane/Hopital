<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.oop.housepital.entities.Personne" %> <% Personne user = (Personne)
session.getAttribute("user"); String userName = (String)
session.getAttribute("userName"); String userRole =
session.getAttribute("userRole") != null ?
session.getAttribute("userRole").toString() : ""; %>
<!DOCTYPE html>
<html lang="fr">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>
      <%= request.getAttribute("pageTitle") != null ?
      request.getAttribute("pageTitle") : "Housepital" %>
    </title>
    <style>
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
      }

      body {
        font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
        background: #f5f7fa;
        min-height: 100vh;
      }

      .navbar {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        padding: 15px 30px;
        display: flex;
        justify-content: space-between;
        align-items: center;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
      }

      .navbar-brand {
        font-size: 24px;
        font-weight: bold;
      }

      .navbar-user {
        display: flex;
        align-items: center;
        gap: 20px;
      }

      .user-info {
        text-align: right;
      }

      .user-name {
        font-weight: 600;
        font-size: 14px;
      }

      .user-role {
        font-size: 12px;
        opacity: 0.9;
      }

      .logout-btn {
        background: rgba(255, 255, 255, 0.2);
        color: white;
        border: 1px solid rgba(255, 255, 255, 0.3);
        padding: 8px 16px;
        border-radius: 6px;
        text-decoration: none;
        font-size: 14px;
        transition: all 0.3s;
      }

      .logout-btn:hover {
        background: rgba(255, 255, 255, 0.3);
      }

      .container {
        max-width: 1200px;
        margin: 0 auto;
        padding: 30px 20px;
      }

      .page-header {
        background: white;
        padding: 25px 30px;
        border-radius: 10px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        margin-bottom: 30px;
      }

      .page-header h1 {
        color: #333;
        font-size: 28px;
        margin-bottom: 5px;
      }

      .page-header p {
        color: #666;
        font-size: 14px;
      }

      .card {
        background: white;
        border-radius: 10px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        padding: 25px;
        margin-bottom: 20px;
      }

      .card h2 {
        color: #333;
        font-size: 20px;
        margin-bottom: 15px;
      }

      .btn {
        display: inline-block;
        padding: 10px 20px;
        border-radius: 6px;
        text-decoration: none;
        font-size: 14px;
        font-weight: 600;
        transition: all 0.3s;
        border: none;
        cursor: pointer;
      }

      .btn-primary {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
      }

      .btn-primary:hover {
        transform: translateY(-2px);
        box-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
      }

      .btn-secondary {
        background: #6c757d;
        color: white;
      }

      .btn-secondary:hover {
        background: #5a6268;
      }

      .btn-success {
        background: #28a745;
        color: white;
      }

      .btn-success:hover {
        background: #218838;
      }

      .btn-danger {
        background: #dc3545;
        color: white;
      }

      .btn-danger:hover {
        background: #c82333;
      }

      .stats-grid {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 20px;
        margin-bottom: 30px;
      }

      .stat-card {
        background: white;
        border-radius: 10px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        padding: 25px;
        display: flex;
        align-items: center;
        gap: 20px;
      }

      .stat-icon {
        width: 60px;
        height: 60px;
        border-radius: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 28px;
      }

      .stat-icon.blue {
        background: rgba(102, 126, 234, 0.1);
      }

      .stat-icon.green {
        background: rgba(40, 167, 69, 0.1);
      }

      .stat-icon.orange {
        background: rgba(255, 152, 0, 0.1);
      }

      .stat-icon.red {
        background: rgba(220, 53, 69, 0.1);
      }

      .stat-info h3 {
        font-size: 32px;
        color: #333;
        margin-bottom: 5px;
      }

      .stat-info p {
        color: #666;
        font-size: 14px;
      }

      table {
        width: 100%;
        border-collapse: collapse;
      }

      table th {
        background: #f8f9fa;
        padding: 12px;
        text-align: left;
        color: #333;
        font-weight: 600;
        font-size: 14px;
      }

      table td {
        padding: 12px;
        border-bottom: 1px solid #e9ecef;
        color: #666;
        font-size: 14px;
      }

      table tr:hover {
        background: #f8f9fa;
      }
    </style>
  </head>
  <body>
    <nav class="navbar">
      <div class="navbar-brand"> Housepital</div>
      <div class="navbar-user">
        <div class="user-info">
          <div class="user-name"><%= userName %></div>
          <div class="user-role"><%= userRole %></div>
        </div>
        <a href="<%= request.getContextPath() %>/logout" class="logout-btn"
          >Déconnexion</a
        >
      </div>
    </nav>
  </body>
</html>
