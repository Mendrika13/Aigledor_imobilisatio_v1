<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.AmortissementLib" %>
<%
    try {
        AmortissementLib critere = new AmortissementLib();
        String[] listeCrt = {"code", "designation", "annee", "etatlib"};
        String[] listeInt = {"annee"};
        String[] libEntete = {"idimmobilisation", "code", "designation", "annee", "datedebut", "datefin", "jours", "valeurorigine", "baseamortissable", "dotation", "cumul", "vnc", "etatlib"};
        String[] libEnteteAffiche = {"Immobilisation", "Code", "D&eacute;signation", "Ann&eacute;e", "D&eacute;but", "Fin", "Jours", "Valeur d&rsquo;origine", "Base amortissable", "Dotation", "Cumul", "VNC", "&Eacute;tat"};
        PageRecherche pr = new PageRecherche(critere, request, listeCrt, listeInt, 3, libEntete, libEntete.length);
        pr.setTitre("Dotations annuelles");
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/plan/amortissement-liste.jsp");
        pr.getFormu().changerEnChamp(new affichage.Champ[]{new affichage.Liste("etatlib", new String[]{"Tous", "Pr&eacute;visionnel", "Valid&eacute;"}, new String[]{"%", "PREVISIONNEL", "VALIDE"})});
        pr.setAWhere(" and etat > 0");
        pr.setOrdre(" order by code, annee");
        String[] colSomme = {"dotation"};
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLien(new String[]{pr.getLien() + "?but=immobilisation/immobilisation-fiche.jsp&tab=inc/plan"});
        pr.getTableau().setColonneLien(new String[]{"idimmobilisation"});
        pr.getTableau().setAttLien(new String[]{"id"});
        pr.getFormu().getChamp("code").setLibelle("Code");
        pr.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pr.getFormu().getChamp("annee1").setLibelle("Ann&eacute;e min");
        pr.getFormu().getChamp("annee2").setLibelle("Ann&eacute;e max");
        pr.getFormu().getChamp("etatlib").setLibelle("&Eacute;tat");
        pr.getTableauRecap().setLibeEntete(new String[]{"", "Nombre", "Dotation"});
        pr.getTableau().setLibelleAffiche(libEnteteAffiche);
%>
<style>
    [data-target="#exporter"] {
        display: none !important;
    }
</style>
<div class="content-wrapper">
    <section class="content-header">
        <h1><%= pr.getTitre() %></h1>
    </section>
    <section class="content">
        <form action="<%= pr.getLien() %>?but=<%= pr.getApres() %>" method="post">
            <% out.println(pr.getFormu().getHtmlEnsemble()); %>
        </form>
        <% out.println(pr.getTableauRecap().getHtml()); %>
        <br>
        <%
            out.println(pr.getTableau().getHtml());
            out.println(pr.getBasPage());
        %>
    </section>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
