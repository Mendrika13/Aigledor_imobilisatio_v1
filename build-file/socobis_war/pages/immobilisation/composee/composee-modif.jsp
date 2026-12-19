<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageUpdate" %>
<%@ page import="immobilisation.ImmobilisationComposee" %>
<%@ page import="user.UserEJB" %>
<%
    try {
        PageUpdate pu = new PageUpdate(new ImmobilisationComposee(), request, (UserEJB) session.getValue("u"));
        pu.setLien((String) session.getValue("lien"));
        pu.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pu.getFormu().getChamp("description").setLibelle("Description");
        pu.getFormu().getChamp("datesaisie").setVisible(false);
        pu.getFormu().getChamp("iduser").setVisible(false);
        pu.getFormu().getChamp("etat").setVisible(false);
        pu.preparerDataFormu();
%>
<div class="content-wrapper">
    <h1>Modification d&rsquo;une immobilisation compos&eacute;e</h1>
    <form action="<%= pu.getLien() %>?but=apresTarif.jsp" method="post" name="immobilisationcomposee" id="immobilisationcomposee">
        <%
            pu.getFormu().makeHtmlInsertTabIndex();
            out.println(pu.getFormu().getHtmlInsert());
        %>
        <input name="acte" type="hidden" value="update">
        <input name="bute" type="hidden" value="immobilisation/composee/composee-fiche.jsp">
        <input name="classe" type="hidden" value="immobilisation.ImmobilisationComposee">
        <input name="nomtable" type="hidden" value="immobilisationcomposee">
    </form>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
