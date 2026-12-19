<%@ page import="java.time.LocalDate, java.time.format.DateTimeFormatter" %>
<%@ page import="utils.CalendarUtil" %>
<%@ page import="vente.CaHebdoCalendrier" %>
<%@ page import="vente.CaHebdomadaire" %>

<style>
    .table-container {
        max-width: 100%;
        max-height: 80vh;
        overflow-y: auto;
        overflow-x: auto;
        border: 1px solid #ccc;
        padding: 0;
    }

    table {
        border-collapse: collapse;
        width: 100%;
        table-layout: auto;
        min-width: fit-content;
    }

    th, td {
        border: 1px solid #999;
        padding: 6px;
        text-align: right;
        font-size: 12px;
    }

    th {
        background-color: #f2f2f2;
        text-align: center;
        position: sticky;
        top: 0;
        z-index: 2;
    }

    .jour-cell {
        text-align: center;
        position: sticky;
        left: 0;
        background: #fff;
        z-index: 1;
        width: 120px;
    }

    .jour {
        text-align: left;
        position: sticky;
        left: 0;
        background: #fff;
        z-index: 3;
        min-width: 120px;
        max-width: 120px;
        white-space: nowrap;
    }

    .montant {
        text-align: right;
    }

    .total {
        font-weight: bold;
    }

</style>

<%
    try {
        String lien = (String) session.getValue("lien");
        DateTimeFormatter formatCourt = DateTimeFormatter.ofPattern("dd/MM");

        /* Dates de debut et de fin (par defaut : l'annee en cours) */
        String[] debutEtFin = CalendarUtil.getDebutFinAnnee(LocalDate.now(), request.getParameter("moisDebut"), request.getParameter("anneeDebut"), request.getParameter("moisFin"), request.getParameter("anneeFin"));

        /* Lecture de la base et calcul : tout est fait dans la classe */
        CaHebdoCalendrier eta = new CaHebdoCalendrier(debutEtFin[0], debutEtFin[1]);
        int[] annees = eta.getAnnees();
        int[] semaines = eta.getSemaines();

        String bute = "vente/analyse/ca-hebdomadaire.jsp";

        String[] mois = {
                "Janvier", "F&eacute;vrier", "Mars",
                "Avril", "Mai", "Juin",
                "Juillet", "Aout", "Septembre",
                "Octobre", "Novembre", "D&eacute;cembre"
        };
        String defaultYear = String.valueOf(LocalDate.now().getYear());
%>
<div class="content-wrapper">
    <section class="content-header">
        <h1>Tableau CA Hebdomadaire</h1>
    </section>
    <div style="width: 100%;display: flex;justify-content: space-between;align-items: end">
        <form class="col-md-6 col-xs-12 nopadding" action="<%=lien%>?but=<%= bute %>" method="Get" style="border-radius: 8px;display: flex;align-items: end;">
            <div class="form-input col-md-4 col-xs-12 nopadding">
                <label class="input-label">Mois & Ann&eacute;e D&eacute;but</label>
                <span style="display: flex;gap: 2px">
                    <select class="form-control" name="moisDebut">
                        <% for (int i = 0; i < mois.length; i++) {
                            String isSelected = "";
                            String moisDebutParam = request.getParameter("moisDebut");
                            if (moisDebutParam != null && moisDebutParam.equals(String.valueOf(i+1))){
                                isSelected = "selected";
                            }
                        %>
                            <option value="<%=i+1%>" <%=isSelected%>><%=mois[i]%></option>
                        <% } %>
                    </select>
                    <input class="form-control" type="number" name="anneeDebut" value="<%= (request.getParameter("anneeDebut") != null && !request.getParameter("anneeDebut").trim().isEmpty()) ? request.getParameter("anneeDebut") : defaultYear %>">
                </span>
            </div>
            <div class="form-input col-md-4 col-xs-12">
                <label class="input-label">Mois & Ann&eacute;e Fin</label>
                <span style="display: flex;gap: 2px">
                    <select class="form-control" name="moisFin">
                        <% for (int i = 0; i < mois.length; i++) {
                            String isSelected = "";
                            String moisFinParam = request.getParameter("moisFin");
                            if (moisFinParam != null && moisFinParam.equals(String.valueOf(i+1))){
                                isSelected = "selected";
                            }
                        %>
                            <option value="<%=i+1%>" <%=isSelected%>><%=mois[i]%></option>
                        <% } %>
                    </select>
                    <input class="form-control" type="number" name="anneeFin" value="<%= (request.getParameter("anneeFin") != null && !request.getParameter("anneeFin").trim().isEmpty()) ? request.getParameter("anneeFin") : defaultYear %>">
                </span>
            </div>
            <input type='hidden' value='<%=bute%>' name='but'>
            <div class="form-input col-md-4 col-xs-12">
                <button class="btn btn-primary btn-small" style="width: 70%;height: 32px;text-align: center" type="submit">Afficher</button>
            </div>
        </form>
    </div>

    <div class="table-container">
        <table>
            <thead>
            <tr style="position: sticky;top:0;z-index: 5;">
                <th class="jour-cell">ANN&Eacute;E</th>
                <th class="jour-cell">SEMAINE</th>
                <th class="jour-cell">DATES</th>
                <th class="jour-cell">CHIFFRE D'AFFAIRES</th>
            </tr>
            </thead>
            <tbody>
            <% for (int annee : annees) {
                for (int semaine : semaines) {
                    CaHebdomadaire caSemaine = eta.getCaSemaine(annee, semaine);
            %>
            <tr>
                <td class="jour-cell"><%= annee %></td>
                <td class="jour-cell">Semaine <%= semaine %></td>
                <% if (caSemaine != null) {
                        LocalDate debutSem = caSemaine.getDebutsemaine().toLocalDate();
                        LocalDate finSem = caSemaine.getFinsemaine().toLocalDate();
                        String plage = debutSem.format(formatCourt) + " - " + finSem.format(formatCourt);
                %>
                <td class="jour-cell"><%= plage %></td>
                <td class="jour-cell montant">
                    <%= String.format("%,.2f (%d vente%s)", caSemaine.getMontant(), caSemaine.getNombreventes(), caSemaine.getNombreventes() > 1 ? "s" : "") %>
                </td>
                <% } else { %>
                <td class="jour-cell">-</td>
                <td class="jour-cell montant">-</td>
                <% } %>
            </tr>
            <% } } %>
            </tbody>
            <tfoot>
            <tr>
                <td class="jour-cell total" colspan="3">TOTAL P&Eacute;RIODE</td>
                <td class="jour-cell montant total">
                    <%= String.format("%,.2f (%d ventes)", eta.getTotalMontant(), eta.getTotalVentes()) %>
                </td>
            </tr>
            </tfoot>
        </table>
    </div>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
    } %>