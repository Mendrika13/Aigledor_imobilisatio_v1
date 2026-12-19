<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationLib" %>
<%
    try {
        ImmobilisationLib critere = new ImmobilisationLib();
        String[] listeCrt = {"code", "designation", "categorielib", "datemiseenservice"};
        String[] listeInt = {"datemiseenservice"};
        String[] libEntete = {"id", "code", "designation", "categorielib", "datemiseenservice", "duree", "valeuracquisition", "valeurresiduelle", "cumulvalide", "vnc", "composeelib"};
        String[] libEnteteAffiche = {"Id", "Code", "D&eacute;signation", "Cat&eacute;gorie", "Mise en service", "Dur&eacute;e (ans)", "Valeur d&rsquo;acquisition", "Valeur r&eacute;siduelle", "Amortissements valid&eacute;s", "VNC", "Regroupement"};
        PageRecherche pr = new PageRecherche(critere, request, listeCrt, listeInt, 3, libEntete, libEntete.length);
        pr.setTitre("Liste des immobilisations");
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/immobilisation-liste.jsp");
        String[] colSomme = {"valeuracquisition", "cumulvalide", "vnc"};
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLien(new String[]{pr.getLien() + "?but=immobilisation/immobilisation-fiche.jsp"});
        pr.getTableau().setColonneLien(new String[]{"id"});
        pr.getFormu().getChamp("code").setLibelle("Code");
        pr.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pr.getFormu().getChamp("categorielib").setLibelle("Cat&eacute;gorie");
        pr.getFormu().getChamp("datemiseenservice1").setLibelle("Mise en service min");
        pr.getFormu().getChamp("datemiseenservice2").setLibelle("Mise en service max");
        pr.getTableauRecap().setLibeEntete(new String[]{"", "Nombre", "Valeur d&rsquo;acquisition", "Amortissements valid&eacute;s", "VNC"});
        pr.getFormu().setAnotherButton("<a class='btn btn-primary pull-right btn-small' href='" + pr.getLien() + "?but=immobilisation/immobilisation-saisie.jsp'><i class='material-symbols-rounded'>add</i>Saisir une immobilisation</a>");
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
