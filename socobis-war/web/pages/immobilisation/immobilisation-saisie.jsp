<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.Champ" %>
<%@ page import="affichage.Liste" %>
<%@ page import="affichage.PageInsert" %>
<%@ page import="bean.TypeObjet" %>
<%@ page import="immobilisation.Immobilisation" %>
<%@ page import="user.UserEJB" %>
<%
    try {
        UserEJB u = (UserEJB) session.getValue("u");
        boolean modification = "update".equalsIgnoreCase(request.getParameter("acte"));
        Immobilisation immobilisation = new Immobilisation();
        immobilisation.setNomTable("immobilisation_saisie");
        PageInsert pi = new PageInsert(immobilisation, request, u);
        pi.setLien((String) session.getValue("lien"));
        TypeObjet categorie = new TypeObjet();
        categorie.setNomTable("immobilisationcategorie");
        pi.getFormu().changerEnChamp(new Champ[]{new Liste("categorie", categorie, "val", "id")});
        pi.getFormu().getChamp("code").setLibelle("Code (automatique si vide)");
        pi.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pi.getFormu().getChamp("designation").setAutre("required");
        pi.getFormu().getChamp("categorie").setLibelle("Cat&eacute;gorie");
        pi.getFormu().getChamp("description").setLibelle("Description");
        pi.getFormu().getChamp("dateacquisition").setLibelle("Date d&rsquo;acquisition");
        pi.getFormu().getChamp("datemiseenservice").setLibelle("Date de mise en service");
        pi.getFormu().getChamp("valeuracquisition").setLibelle("Valeur d&rsquo;acquisition (Ar)");
        pi.getFormu().getChamp("valeurresiduelle").setLibelle("Valeur r&eacute;siduelle (Ar)");
        pi.getFormu().getChamp("duree").setLibelle("Dur&eacute;e d&rsquo;utilisation (ans)");
        pi.getFormu().getChamp("duree").setAutre("required pattern='[0-9]{1,3}' title='Nombre entier de 1 &agrave; 100'");
        pi.getFormu().getChamp("motif").setLibelle("Motif de la modification");
        pi.getFormu().getChamp("motif").setVisible(modification);
        pi.preparerDataFormu();
%>
<div class="content-wrapper">
    <h1><%= modification ? "Modification d&rsquo;une immobilisation" : "Saisie d&rsquo;une immobilisation" %></h1>
    <form action="<%= pi.getLien() %>?but=apresTarif.jsp" method="post" name="immobilisation" id="immobilisation">
        <%
            pi.getFormu().makeHtmlInsertTabIndex();
            out.println(pi.getFormu().getHtmlInsert());
        %>
        <input name="acte" type="hidden" value="insert">
        <input name="bute" type="hidden" value="immobilisation/immobilisation-fiche.jsp">
        <input name="classe" type="hidden" value="immobilisation.Immobilisation">
        <input name="nomtable" type="hidden" value="immobilisation">
    </form>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
