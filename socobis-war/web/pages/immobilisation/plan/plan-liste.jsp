<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationLib" %>
<%
    try {
        ImmobilisationLib critere = new ImmobilisationLib();
        String[] listeCrt = {"code", "designation", "categorielib", "datemiseenservice"};
        String[] listeInt = {"datemiseenservice"};
        String[] libEntete = {"id", "code", "designation", "datemiseenservice", "duree", "valeuramortissable", "taux", "dotationannuelle", "cumulvalide", "vnc", "dernierexercice"};
        String[] libEnteteAffiche = {"Id", "Code", "D&eacute;signation", "Mise en service", "Dur&eacute;e (ans)", "Base amortissable", "Taux (%)", "Dotation annuelle", "Amortissements valid&eacute;s", "VNC", "Dernier exercice valid&eacute;"};
        PageRecherche pr = new PageRecherche(critere, request, listeCrt, listeInt, 3, libEntete, libEntete.length);
        pr.setTitre("Plans d&rsquo;amortissement");
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/plan/plan-liste.jsp");
        String[] colSomme = {"valeuramortissable", "dotationannuelle", "cumulvalide", "vnc"};
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLien(new String[]{pr.getLien() + "?but=immobilisation/immobilisation-fiche.jsp&tab=inc/plan"});
        pr.getTableau().setColonneLien(new String[]{"id"});
        pr.getFormu().getChamp("code").setLibelle("Code");
        pr.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pr.getFormu().getChamp("categorielib").setLibelle("Cat&eacute;gorie");
        pr.getFormu().getChamp("datemiseenservice1").setLibelle("Mise en service min");
        pr.getFormu().getChamp("datemiseenservice2").setLibelle("Mise en service max");
        pr.getTableauRecap().setLibeEntete(new String[]{"", "Nombre", "Base amortissable", "Dotation annuelle", "Amortissements valid&eacute;s", "VNC"});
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
