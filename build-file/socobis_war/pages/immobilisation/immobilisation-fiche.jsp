<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageConsulte" %>
<%@ page import="immobilisation.ImmobilisationLib" %>
<%@ page import="java.util.Arrays" %>
<%@ page import="user.UserEJB" %>
<%
    try {
        UserEJB u = (UserEJB) session.getValue("u");
        PageConsulte pc = new PageConsulte(new ImmobilisationLib(), request, u);
        pc.setTitre("Fiche de l&rsquo;immobilisation");
        ImmobilisationLib base = (ImmobilisationLib) pc.getBase();
        String id = base.getTuppleID();
        String lien = (String) session.getValue("lien");
        String pageActuel = "immobilisation/immobilisation-fiche.jsp";
        pc.getChampByName("id").setLibelle("Id");
        pc.getChampByName("code").setLibelle("Code");
        pc.getChampByName("designation").setLibelle("D&eacute;signation");
        pc.getChampByName("categorielib").setLibelle("Cat&eacute;gorie");
        pc.getChampByName("description").setLibelle("Description");
        pc.getChampByName("dateacquisition").setLibelle("Date d&rsquo;acquisition");
        pc.getChampByName("datemiseenservice").setLibelle("Date de mise en service");
        pc.getChampByName("valeuracquisition").setLibelle("Valeur d&rsquo;acquisition (Ar)");
        pc.getChampByName("valeurresiduelle").setLibelle("Valeur r&eacute;siduelle (Ar)");
        pc.getChampByName("duree").setLibelle("Dur&eacute;e d&rsquo;utilisation (ans)");
        pc.getChampByName("valeuramortissable").setLibelle("Valeur amortissable (Ar)");
        pc.getChampByName("dotationannuelle").setLibelle("Dotation annuelle (Ar)");
        pc.getChampByName("taux").setLibelle("Taux annuel (%)");
        pc.getChampByName("cumulvalide").setLibelle("Amortissements valid&eacute;s (Ar)");
        pc.getChampByName("vnc").setLibelle("Valeur nette comptable (Ar)");
        pc.getChampByName("dernierexercice").setLibelle("Dernier exercice valid&eacute;");
        pc.getChampByName("composeelib").setLibelle("Regroupement");
        pc.getChampByName("datesaisie").setLibelle("Date de saisie");
        for (String cache : new String[]{"categorie", "idimmobilisationcomposee", "iduser", "etat"}) {
            pc.getChampByName(cache).setVisible(false);
        }
        String tab = request.getParameter("tab");
        if (!Arrays.asList("inc/plan", "inc/remplacees", "inc/historique").contains(tab)) {
            tab = "inc/plan";
        }
%>
<div class="content-wrapper">
    <h1 class="box-title"><a href="<%= lien %>?but=immobilisation/immobilisation-liste.jsp"><i class="fa fa-angle-left"></i></a><%= pc.getTitre() %></h1>
    <div class="row m-0">
        <div class="col-md-3"></div>
        <div class="col-md-6">
            <div class="box-fiche">
                <div class="box">
                    <div class="box-body">
                        <% out.println(pc.getHtml()); %>
                        <div class="box-footer">
                            <a class="btn btn-danger pull-left" href="<%= lien %>?but=apresTarif.jsp&id=<%= id %>&acte=delete&bute=immobilisation/immobilisation-liste.jsp&classe=immobilisation.Immobilisation&nomtable=immobilisation">Supprimer</a>
                            <a class="btn btn-secondary pull-right" href="<%= lien %>?but=immobilisation/immobilisation-saisie.jsp&acte=update&id=<%= id %>">Modifier</a>
                            <a class="btn btn-secondary pull-right" style="margin-right: 10px" href="<%= lien %>?but=apresTarif.jsp&id=<%= id %>&acte=custom&acteDetail=recalculer&bute=immobilisation/immobilisation-fiche.jsp&classe=immobilisation.Immobilisation&nomtable=immobilisation">Recalculer les pr&eacute;visions</a>
                            <% if (base.getIdimmobilisationcomposee() != null) { %>
                            <a class="btn btn-secondary pull-right" style="margin-right: 10px" href="<%= lien %>?but=immobilisation/composee/composee-fiche.jsp&id=<%= base.getIdimmobilisationcomposee() %>">Voir le regroupement</a>
                            <% } %>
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
                    <li class="<%= tab.equals("inc/plan") ? "active" : "" %>"><a href="<%= lien %>?but=<%= pageActuel %>&id=<%= id %>&tab=inc/plan">Plan d&rsquo;amortissement</a></li>
                    <li class="<%= tab.equals("inc/remplacees") ? "active" : "" %>"><a href="<%= lien %>?but=<%= pageActuel %>&id=<%= id %>&tab=inc/remplacees">Anciennes pr&eacute;visions</a></li>
                    <li class="<%= tab.equals("inc/historique") ? "active" : "" %>"><a href="<%= lien %>?but=<%= pageActuel %>&id=<%= id %>&tab=inc/historique">Historique des modifications</a></li>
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
