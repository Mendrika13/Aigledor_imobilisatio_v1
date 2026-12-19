<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationComposeeLib" %>
<%
    try {
        ImmobilisationComposeeLib critere = new ImmobilisationComposeeLib();
        String[] listeCrt = {"id", "designation"};
        String[] listeInt = {};
        String[] libEntete = {"id", "designation", "nombre", "dureemax", "valeuracquisition", "cumulvalide", "vnc"};
        String[] libEnteteAffiche = {"Id", "D&eacute;signation", "Composants", "Dur&eacute;e du plan (ans)", "Valeur totale d&rsquo;origine", "Amortissements valid&eacute;s", "VNC globale"};
        PageRecherche pr = new PageRecherche(critere, request, listeCrt, listeInt, 3, libEntete, libEntete.length);
        pr.setTitre("Liste des immobilisations compos&eacute;es");
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/composee/composee-liste.jsp");
        String[] colSomme = {"valeuracquisition", "cumulvalide", "vnc"};
        pr.creerObjetPage(libEntete, colSomme);
        pr.getTableau().setLien(new String[]{pr.getLien() + "?but=immobilisation/composee/composee-fiche.jsp"});
        pr.getTableau().setColonneLien(new String[]{"id"});
        pr.getFormu().getChamp("id").setLibelle("Id");
        pr.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pr.getTableauRecap().setLibeEntete(new String[]{"", "Nombre", "Valeur totale d&rsquo;origine", "Amortissements valid&eacute;s", "VNC globale"});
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
