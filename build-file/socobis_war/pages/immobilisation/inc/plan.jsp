<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.AmortissementLib" %>
<%
    try {
        String id = request.getParameter("id").replace("'", "''");
        String[] libEntete = {"id", "annee", "datedebut", "datefin", "jours", "valeurorigine", "baseamortissable", "taux", "dotation", "cumul", "vnc", "etatlib", "datevalidation"};
        String[] libEnteteAffiche = {"Id", "Ann&eacute;e", "D&eacute;but", "Fin", "Jours", "Valeur d&rsquo;origine", "Base amortissable", "Taux (%)", "Dotation annuelle", "Amortissements cumul&eacute;s", "VNC", "&Eacute;tat", "Valid&eacute;e le"};
        PageRecherche pr = new PageRecherche(new AmortissementLib(), request, new String[]{}, new String[]{}, 3, libEntete, libEntete.length);
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/immobilisation-fiche.jsp&id=" + id + "&tab=inc/plan");
        pr.setNpp(1000);
        pr.setAWhere(" and etat > 0 and idimmobilisation = '" + id + "'");
        pr.setOrdre(" order by annee");
        String[] colSomme = null;
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setAfficheBouttondevalider(false);
        pr.getTableau().setNameActe("validerMultiple");
        pr.getTableau().setNameBoutton("Valider les dotations coch&eacute;es");
        String derniereValidee = null;
        for (AmortissementLib ligne : (AmortissementLib[]) pr.getTableau().getData()) {
            if (ligne.getEtat() >= utilitaire.ConstanteEtat.getEtatValider()) {
                derniereValidee = ligne.getId();
            }
        }
        pr.getTableau().setLibelleAffiche(libEnteteAffiche);
%>
<div class="box-body">
    <form action="<%= pr.getLien() %>?but=apresMultiple.jsp" method="post">
        <input name="classe" type="hidden" value="immobilisation.Amortissement">
        <input name="nomtable" type="hidden" value="amortissement">
        <input name="acte" type="hidden" value="validerMultiple">
        <input name="bute" type="hidden" value="immobilisation/immobilisation-fiche.jsp&id=<%= id %>&tab=inc/plan">
        <% out.println(pr.getTableau().getHtmlWithCheckbox()); %>
    </form>
    <% if (derniereValidee != null) { %>
    <a class="btn btn-danger" href="<%= pr.getLien() %>?but=apresTarif.jsp&acte=annulerVisa&id=<%= derniereValidee %>&classe=immobilisation.Amortissement&nomtable=amortissement&bute=immobilisation/immobilisation-fiche.jsp%26id%3D<%= id %>">Annuler la derni&egrave;re validation</a>
    <% } %>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
