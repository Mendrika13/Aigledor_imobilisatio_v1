<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageConsulte" %>
<%@ page import="immobilisation.ImmobilisationComposeeLib" %>
<%@ page import="java.util.Arrays" %>
<%@ page import="user.UserEJB" %>
<%
    try {
        UserEJB u = (UserEJB) session.getValue("u");
        PageConsulte pc = new PageConsulte(new ImmobilisationComposeeLib(), request, u);
        pc.setTitre("Fiche de l&rsquo;immobilisation compos&eacute;e");
        ImmobilisationComposeeLib base = (ImmobilisationComposeeLib) pc.getBase();
        String id = base.getTuppleID();
        String lien = (String) session.getValue("lien");
        String pageActuel = "immobilisation/composee/composee-fiche.jsp";
        pc.getChampByName("id").setLibelle("Id");
        pc.getChampByName("designation").setLibelle("D&eacute;signation");
        pc.getChampByName("description").setLibelle("Description");
        pc.getChampByName("nombre").setLibelle("Nombre de composants");
        pc.getChampByName("dureemax").setLibelle("Dur&eacute;e du plan global (ans)");
        pc.getChampByName("valeuracquisition").setLibelle("Valeur totale d&rsquo;origine (Ar)");
        pc.getChampByName("valeuramortissable").setLibelle("Valeur amortissable (Ar)");
        pc.getChampByName("cumulvalide").setLibelle("Amortissements valid&eacute;s (Ar)");
        pc.getChampByName("vnc").setLibelle("Valeur nette comptable globale (Ar)");
        pc.getChampByName("datesaisie").setLibelle("Date de saisie");
        for (String cache : new String[]{"iduser", "etat"}) {
            pc.getChampByName(cache).setVisible(false);
        }
        String tab = request.getParameter("tab");
        if (!Arrays.asList("inc/plan-global", "inc/composants").contains(tab)) {
            tab = "inc/plan-global";
        }
%>
<div class="content-wrapper">
    <h1 class="box-title"><a href="<%= lien %>?but=immobilisation/composee/composee-liste.jsp"><i class="fa fa-angle-left"></i></a><%= pc.getTitre() %></h1>
    <div class="row m-0">
        <div class="col-md-3"></div>
        <div class="col-md-6">
            <div class="box-fiche">
                <div class="box">
                    <div class="box-body">
                        <% out.println(pc.getHtml()); %>
                        <div class="box-footer">
                            <a class="btn btn-danger pull-left" href="<%= lien %>?but=apresTarif.jsp&id=<%= id %>&acte=delete&bute=immobilisation/composee/composee-liste.jsp&classe=immobilisation.ImmobilisationComposee&nomtable=immobilisationcomposee">Dissoudre</a>
                            <a class="btn btn-secondary pull-right" href="<%= lien %>?but=immobilisation/composee/composee-modif.jsp&id=<%= id %>">Modifier la d&eacute;signation</a>
                            <a class="btn btn-secondary pull-right" href="<%= lien %>?but=immobilisation/composee/composee-saisie.jsp">Nouveau</a>
                            <a class="btn btn-secondary pull-right" style="margin-right: 10px" href="<%= lien %>?but=immobilisation/composee/composee-saisie.jsp&idComposee=<%= id %>">Ajouter des immobilisations</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="row m-0">
        <div class="col-md-12 nopadding">
            <div class="nav-tabs-custom">
                <ul class="nav nav-tabs">
                    <li class="<%= tab.equals("inc/plan-global") ? "active" : "" %>"><a href="<%= lien %>?but=<%= pageActuel %>&id=<%= id %>&tab=inc/plan-global">Plan d&rsquo;amortissement global</a></li>
                    <li class="<%= tab.equals("inc/composants") ? "active" : "" %>"><a href="<%= lien %>?but=<%= pageActuel %>&id=<%= id %>&tab=inc/composants">Composants</a></li>
                </ul>
                <div class="tab-content">
                    <% String pageOnglet = tab + ".jsp"; %>
                    <jsp:include page="<%= pageOnglet %>">
                        <jsp:param name="id" value="<%= id %>"/>
                    </jsp:include>
                </div>
            </div>
        </div>
    </div>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
