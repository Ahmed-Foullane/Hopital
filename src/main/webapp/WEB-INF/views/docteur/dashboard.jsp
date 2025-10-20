<%@ include file="../includes/header.jsp" %>

<div class="container">
  <div class="page-header">
    <h1>Tableau de Bord Docteur</h1>
    <p>Gérez vos consultations et rendez-vous</p>
  </div>

  <div class="stats-grid">
    <div class="stat-card">
      <div class="stat-info">
        <h3>8</h3>
        <p>Rendez-vous Aujourd'hui</p>
      </div>
    </div>

    <div class="stat-card">
      <div class="stat-info">
        <h3>5</h3>
        <p>Consultations Terminées</p>
      </div>
    </div>

    <div class="stat-card">

      <div class="stat-info">
        <h3>3</h3>
        <p>En Attente</p>
      </div>
    </div>

    <div class="stat-card">

      <div class="stat-info">
        <h3>45</h3>
        <p>Patients Totaux</p>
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
      <h2> Mes Consultations</h2>
      <p style="color: #666; margin-bottom: 15px">
        Consultez et gérez vos rendez-vous médicaux
      </p>
      <a
        href="<%= request.getContextPath() %>/docteur/consultations"
        class="btn btn-primary"
        >Voir Consultations</a
      >
    </div>

    <div class="card">
      <h2> Gestion des Réservations</h2>
      <p style="color: #666; margin-bottom: 15px">
        Gérer votre emploi du temps et disponibilités
      </p>
      <a
        href="<%= request.getContextPath() %>/docteur/reservations"
        class="btn btn-primary"
        >Gérer Réservations</a
      >
    </div>

    <div class="card">
      <h2> Historique des Patients</h2>
      <p style="color: #666; margin-bottom: 15px">
        Consulter l'historique médical de vos patients
      </p>
      <a
        href="<%= request.getContextPath() %>/docteur/patient-history"
        class="btn btn-primary"
        >Voir Historique</a
      >
    </div>

    <div class="card">
      <h2> Mon Département</h2>
      <p style="color: #666; margin-bottom: 15px">
        Informations sur votre département
      </p>
      <a
        href="<%= request.getContextPath() %>/docteur/department"
        class="btn btn-secondary"
        >Voir Département</a
      >
    </div>
  </div>

  <div class="card" style="margin-top: 30px">
    <h2> Prochains Rendez-vous</h2>
    <table>
      <thead>
        <tr>
          <th>Heure</th>
          <th>Patient</th>
          <th>Type</th>
          <th>Statut</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <tr>
          <td>09:00</td>
          <td>Jean Dupont</td>
          <td>Consultation Générale</td>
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
          </td>
        </tr>
        <tr>
          <td>10:30</td>
          <td>Marie Martin</td>
          <td>Suivi</td>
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
          </td>
        </tr>
        <tr>
          <td>14:00</td>
          <td>Pierre Durand</td>
          <td>Consultation Urgente</td>
          <td>
            <span
              style="
                background: #dc3545;
                color: white;
                padding: 4px 8px;
                border-radius: 4px;
                font-size: 12px;
              "
              >Urgent</span
            >
          </td>
          <td>
            <a
              href="#"
              class="btn btn-primary"
              style="padding: 6px 12px; font-size: 12px"
              >Détails</a
            >
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</div>

<%@ include file="../includes/footer.jsp" %>
