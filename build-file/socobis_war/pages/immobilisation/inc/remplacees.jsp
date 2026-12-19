<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.AmortissementLib" %>
<%
    try {
        String id = request.getParameter("id").replace("'", "''");
        String[] libEntete = {"id", "annee", "datedebut", "datefin", "jours", "valeurorigine", "duree", "baseamortissable", "dotation", "cumul", "vnc", "datesaisie"};
        String[] libEnteteAffiche = {"Id", "Ann&eacute;e", "D&eacute;but", "Fin", "Jours", "Valeur d&rsquo;origine", "Dur&eacute;e (ans)", "Base amortissable", "Dotation annuelle", "Amortissements cumul&eacute;s", "VNC", "Calcul&eacute;e le"};
        PageRecherche pr = new PageRecherche(new AmortissementLib(), request, new String[]{}, new String[]{}, 3, libEntete, libEntete.length);
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/immobilisation-fiche.jsp&id=" + id + "&tab=inc/remplacees");
        pr.setNpp(1000);
        pr.setAWhere(" and etat = 0 and idimmobilisation = '" + id + "'");
        pr.setOrdre(" order by id");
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
