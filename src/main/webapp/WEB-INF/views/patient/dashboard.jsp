<%@ include file="../includes/header.jsp" %>

<div class="container">
  <div class="page-header">
    <h1>Tableau de Bord Patient</h1>
    <p>Gérez vos rendez-vous et consultations médicales</p>
  </div>

  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-icon blue">📅</div>
      <div class="stat-info">
        <h3>2</h3>
        <p>Rendez-vous à Venir</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>12</h3>
        <p>Consultations Passées</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>3</h3>
        <p>Médecins Suivis</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>5</h3>
        <p>Prescriptions Actives</p>
      </div>
    </div>
  </div>

  <div
    style="
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
      gap: 20px;
    "
  >
    <div class="card">
      <h2> Réserver une Consultation</h2>
      <p style="color: #666; margin-bottom: 15px">
        Prenez rendez-vous avec un médecin
      </p>
      <a
        href="<%= request.getContextPath() %>/patient/book-consultation"
        class="btn btn-success"
        >Réserver Maintenant</a
      >
    </div>

    <div class="card">
      <h2> Mes Consultations</h2>
      <p style="color: #666; margin-bottom: 15px">
        Consultez l'historique de vos rendez-vous
      </p>
      <a
        href="<%= request.getContextPath() %>/patient/consultations"
        class="btn btn-primary"
        >Voir Consultations</a
      >
    </div>

    <div class="card">
      <h2>Mes Réservations</h2>
      <p style="color: #666; margin-bottom: 15px">
        Gérez vos réservations actives
      </p>
      <a
        href="<%= request.getContextPath() %>/patient/reservations"
        class="btn btn-primary"
        >Gérer Réservations</a
      >
    </div>

    <div class="card">
      <h2>👤 Mon Compte</h2>
      <p style="color: #666; margin-bottom: 15px">
        Modifier vos informations personnelles
      </p>
      <a
        href="<%= request.getContextPath() %>/patient/account"
        class="btn btn-secondary"
        >Gérer Compte</a
      >
    </div>
  </div>

  <div class="card" style="margin-top: 30px">
    <h2> Mes Prochains Rendez-vous</h2>
    <table>
      <thead>
        <tr>
          <th>Date & Heure</th>
          <th>Médecin</th>
          <th>Spécialité</th>
          <th>Département</th>
          <th>Statut</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <tr>
          <td>25/10/2025 - 10:00</td>
          <td>Dr. Sophie Laurent</td>
          <td>Cardiologie</td>
          <td>Cardiologie</td>
          <td>
            <span
              style="
                background: #28a745;
                color: white;
                padding: 4px 8px;
                border-radius: 4px;
                font-size: 12px;
              "
              >Confirmé</span
            >
          </td>
          <td>
            <a
              href="#"
              class="btn btn-primary"
              style="padding: 6px 12px; font-size: 12px"
              >Détails</a
            >
            <a
              href="#"
              class="btn btn-danger"
              style="padding: 6px 12px; font-size: 12px"
              >Annuler</a
            >
          </td>
        </tr>
        <tr>
          <td>28/10/2025 - 14:30</td>
          <td>Dr. Marc Dubois</td>
          <td>Médecine Générale</td>
          <td>Consultation</td>
          <td>
            <span
              style="
                background: #ffc107;
                color: #333;
                padding: 4px 8px;
                border-radius: 4px;
                font-size: 12px;
              "
              >En Attente</span
            >
          </td>
          <td>
            <a
              href="#"
              class="btn btn-primary"
              style="padding: 6px 12px; font-size: 12px"
              >Détails</a
            >
            <a
              href="#"
              class="btn btn-danger"
              style="padding: 6px 12px; font-size: 12px"
              >Annuler</a
            >
          </td>
        </tr>
      </tbody>
    </table>
  </div>

  <div class="card" style="margin-top: 20px">
    <h2> Informations Importantes</h2>
    <div
      style="
        background: #e7f3ff;
        padding: 15px;
        border-radius: 8px;
        border-left: 4px solid #667eea;
      "
    >
      <p style="color: #333; line-height: 1.6">
        <strong>Rappel:</strong> Veuillez arriver 15 minutes avant votre
        rendez-vous. N'oubliez pas d'apporter votre carte d'identité et votre
        carte vitale.
      </p>
    </div>
  </div>
</div>

<%@ include file="../includes/footer.jsp" %>
