<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="affichage.PageRecherche" %>
<%@ page import="immobilisation.ImmobilisationLib" %>
<%@ page import="utilitaire.Utilitaire" %>
<%
    try {
        String idComposee = Utilitaire.champNull(request.getParameter("idComposee")).replaceAll("[^A-Za-z0-9]", "");
        boolean ajout = !idComposee.isEmpty();
        String[] listeCrt = {"code", "designation", "categorielib"};
        String[] libEntete = {"id", "code", "designation", "duree", "valeuracquisition", "valeurresiduelle", "vnc"};
        PageRecherche pr = new PageRecherche(new ImmobilisationLib(), request, listeCrt, new String[]{}, 3, libEntete, libEntete.length);
        pr.setUtilisateur((user.UserEJB) session.getValue("u"));
        pr.setLien((String) session.getValue("lien"));
        pr.setApres("immobilisation/composee/composee-saisie.jsp" + (ajout ? "&idComposee=" + idComposee : ""));
        pr.setNpp(9000);
        pr.setAWhere(" and idimmobilisationcomposee is null");
        pr.setOrdre(" order by code");
        String[] colSomme = null;
        pr.creerObjetPage(libEntete, colSomme);
        pr.getFormu().getChamp("code").setLibelle("Code");
        pr.getFormu().getChamp("designation").setLibelle("D&eacute;signation");
        pr.getFormu().getChamp("categorielib").setLibelle("Cat&eacute;gorie");
        ImmobilisationLib[] immobilisations = (ImmobilisationLib[]) pr.getTableau().getData();
%>
<style>
    [data-target="#exporter"] {
        display: none !important;
    }
</style>
<div class="content-wrapper">
    <section class="content-header">
        <h1><%= ajout ? "Ajout d&rsquo;immobilisations au regroupement " + idComposee : "Nouvelle immobilisation compos&eacute;e" %></h1>
    </section>
    <section class="content">
        <form action="<%= pr.getLien() %>?but=<%= pr.getApres() %>" method="post">
            <% out.println(pr.getFormu().getHtmlEnsemble()); %>
        </form>
        <br>
        <form action="<%= pr.getLien() %>?but=apresMultiple.jsp" method="post" name="immobilisationcomposee" id="immobilisationcomposee">
            <% if (!ajout) { %>
            <div class="row">
                <div class="col-md-4 form-input">
                    <label class="col-md-12 nopadding fontinter labelinput" for="designationComposee">D&eacute;signation</label>
                    <input name="designation" type="text" class="form-control" id="designationComposee" maxlength="255" required>
                </div>
                <div class="col-md-8 form-input">
                    <label class="col-md-12 nopadding fontinter labelinput" for="descriptionComposee">Description</label>
                    <input name="description" type="text" class="form-control" id="descriptionComposee" maxlength="500">
                </div>
            </div>
            <br>
            <% } else { %>
            <input name="idMere" type="hidden" value="<%= idComposee %>">
            <% } %>
            <div class="box table-box">
                <div class="box-body table-responsive no-padding">
                    <table class="table table-hover table-striped">
                        <thead>
                            <tr class="head">
                                <th><input type="checkbox" onclick="CocheToutCheckbox(this, 'ids')"></th>
                                <th>Code</th>
                                <th>D&eacute;signation</th>
                                <th>Dur&eacute;e (ans)</th>
                                <th>Valeur d&rsquo;acquisition</th>
                                <th>Valeur r&eacute;siduelle</th>
                                <th>VNC</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (int i = 0; i < immobilisations.length; i++) { %>
                            <tr>
                                <td>
                                    <input type="checkbox" name="ids" value="<%= i %>" id="checkbox<%= i %>">
                                    <input type="hidden" name="idimmobilisation_<%= i %>" value="<%= immobilisations[i].getId() %>">
                                </td>
                                <td><%= Utilitaire.champNull(immobilisations[i].getCode()).replace("<", "&lt;") %></td>
                                <td><%= Utilitaire.champNull(immobilisations[i].getDesignation()).replace("<", "&lt;") %></td>
                                <td><%= immobilisations[i].getDuree() %></td>
                                <td align="right"><%= Utilitaire.formaterAr(immobilisations[i].getValeuracquisition()) %></td>
                                <td align="right"><%= Utilitaire.formaterAr(immobilisations[i].getValeurresiduelle()) %></td>
                                <td align="right"><%= Utilitaire.formaterAr(immobilisations[i].getVnc()) %></td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
                <div class="box-footer">
                    <button type="submit" class="btn btn-primary pull-right"><%= ajout ? "Ajouter" : "Valider la composition" %></button>
                </div>
            </div>
            <input name="acte" type="hidden" value="<%= ajout ? "insertFille" : "insert" %>">
            <input name="bute" type="hidden" value="immobilisation/composee/composee-fiche.jsp<%= ajout ? "&id=" + idComposee : "" %>">
            <input name="classe" type="hidden" value="immobilisation.ImmobilisationComposee">
            <input name="classefille" type="hidden" value="immobilisation.ImmobilisationComposeeFille">
            <input name="colonneMere" type="hidden" value="idimmobilisationcomposee">
            <input name="nombreLigne" type="hidden" value="<%= immobilisations.length %>">
            <input name="nomtable" type="hidden" value="immobilisationcomposeefille">
        </form>
    </section>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
