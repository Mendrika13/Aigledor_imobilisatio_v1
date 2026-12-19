<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationComposeeFilleLib" %>
<%
    try {
        String id = request.getParameter("id").replace("'", "''");
        String[] libEntete = {"idimmobilisation", "code", "designation", "datemiseenservice", "duree", "valeuracquisition", "valeurresiduelle", "dotationannuelle", "cumulvalide", "vnc"};
        String[] libEnteteAffiche = {"Immobilisation", "Code", "D&eacute;signation", "Mise en service", "Dur&eacute;e (ans)", "Valeur d&rsquo;acquisition", "Valeur r&eacute;siduelle", "Dotation annuelle", "Amortissements valid&eacute;s", "VNC"};
        PageRecherche pr = new PageRecherche(new ImmobilisationComposeeFilleLib(), request, new String[]{}, new String[]{}, 3, libEntete, libEntete.length);
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/composee/composee-fiche.jsp&id=" + id + "&tab=inc/composants");
        pr.setNpp(1000);
        pr.setAWhere(" and idimmobilisationcomposee = '" + id + "'");
        pr.setOrdre(" order by code");
        String[] colSomme = null;
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLien(new String[]{pr.getLien() + "?but=immobilisation/immobilisation-fiche.jsp"});
        pr.getTableau().setColonneLien(new String[]{"idimmobilisation"});
        pr.getTableau().setAttLien(new String[]{"id"});
        ImmobilisationComposeeFilleLib[] composants = (ImmobilisationComposeeFilleLib[]) pr.getTableau().getData();
        pr.getTableau().setLibelleAffiche(libEnteteAffiche);
%>
<div class="box-body">
    <% if (pr.getTableau().getHtml() != null) {
        out.println(pr.getTableau().getHtml());
    } else { %>
    <h4>Aucune donn&eacute;e trouv&eacute;e</h4>
    <% } %>
    <% if (composants.length > 2) {
        for (ImmobilisationComposeeFilleLib composant : composants) { %>
    <a class="btn btn-secondary" href="<%= pr.getLien() %>?but=apresTarif.jsp&acte=delete&id=<%= composant.getId() %>&classe=immobilisation.ImmobilisationComposeeFille&nomtable=immobilisationcomposeefille&bute=immobilisation/composee/composee-fiche.jsp%26id%3D<%= id %>">Retirer <%= composant.getIdimmobilisation() %></a>
    <% }
    } %>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
