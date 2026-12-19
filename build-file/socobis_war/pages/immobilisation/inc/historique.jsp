<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationHistoriqueLib" %>
<%
    try {
        String id = request.getParameter("id").replace("'", "''");
        String[] libEntete = {"id", "daty", "heure", "utilisateurlib", "motif", "details"};
        String[] libEnteteAffiche = {"Id", "Date", "Heure", "Utilisateur", "Motif", "Modifications"};
        PageRecherche pr = new PageRecherche(new ImmobilisationHistoriqueLib(), request, new String[]{}, new String[]{}, 3, libEntete, libEntete.length);
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/immobilisation-fiche.jsp&id=" + id + "&tab=inc/historique");
        pr.setNpp(1000);
        pr.setAWhere(" and idimmobilisation = '" + id + "'");
        pr.setOrdre(" order by id desc");
        String[] colSomme = null;
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLibelleAffiche(libEnteteAffiche);
%>
<div class="box-body">
    <% if (pr.getTableau().getHtml() != null) {
        out.println(pr.getTableau().getHtml());
    } else { %>
    <h4>Aucune donn&eacute;e trouv&eacute;e</h4>
    <% } %>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
