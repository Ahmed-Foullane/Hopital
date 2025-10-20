<%@ include file="../includes/header.jsp" %>

<div class="container">
  <div class="page-header">
    <h1>Tableau de Bord Administrateur</h1>
    <p>Vue d'ensemble du système hospitalier</p>
  </div>

  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-info">
        <h3>25</h3>
        <p>Docteurs</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>150</h3>
        <p>Patients</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>42</h3>
        <p>Consultations</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>8</h3>
        <p>Départements</p>
      </div>
    </div>
  </div>

  <div
    style="
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
      gap: 20px;
    "
  >
    <div class="card">
      <h2>👨‍⚕️ Gestion des Docteurs</h2>
      <p style="color: #666; margin-bottom: 15px">
        Gérer les médecins et leurs spécialités
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/doctors"
        class="btn btn-primary"
        >Gérer les Docteurs</a
      >
    </div>

    <div class="card">
      <h2>🤒 Gestion des Patients</h2>
      <p style="color: #666; margin-bottom: 15px">
        Consulter et gérer les dossiers patients
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/patients"
        class="btn btn-primary"
        >Gérer les Patients</a
      >
    </div>

    <div class="card">
      <h2>🏢 Gestion des Départements</h2>
      <p style="color: #666; margin-bottom: 15px">
        Organiser les services hospitaliers
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/departments"
        class="btn btn-primary"
        >Gérer les Départements</a
      >
    </div>

    <div class="card">
      <h2>🚪 Gestion des Salles</h2>
      <p style="color: #666; margin-bottom: 15px">
        Gérer les salles de consultation
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/rooms"
        class="btn btn-primary"
        >Gérer les Salles</a
      >
    </div>

    <div class="card">
      <h2>📋 Gestion des Consultations</h2>
      <p style="color: #666; margin-bottom: 15px">
        Superviser toutes les consultations
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/consultations"
        class="btn btn-primary"
        >Voir les Consultations</a
      >
    </div>

    <div class="card">
      <h2> Statistiques Globales</h2>
      <p style="color: #666; margin-bottom: 15px">
        Rapports et analyses détaillés
      </p>
      <a
        href="<%= request.getContextPath() %>/admin/statistics"
        class="btn btn-primary"
        >Voir les Statistiques</a
      >
    </div>
  </div>
</div>

<%@ include file="../includes/footer.jsp" %>
