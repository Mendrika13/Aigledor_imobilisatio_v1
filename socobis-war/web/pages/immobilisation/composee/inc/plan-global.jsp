<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="bean.CGenUtil" %>
<%@ page import="immobilisation.AmortissementCompose" %>
<%@ page import="immobilisation.AmortissementLib" %>
<%@ page import="immobilisation.ImmobilisationComposeeFilleLib" %>
<%@ page import="utilitaire.Utilitaire" %>
<%
    try {
        String condition = " and idimmobilisationcomposee = '" + request.getParameter("id").replace("'", "''") + "'";
        AmortissementCompose[] plan = (AmortissementCompose[]) CGenUtil.rechercher(new AmortissementCompose(), null, null, condition + " order by annee");
        ImmobilisationComposeeFilleLib[] composants = (ImmobilisationComposeeFilleLib[]) CGenUtil.rechercher(new ImmobilisationComposeeFilleLib(), null, null, condition + " order by code");
        AmortissementLib[] dotations = (AmortissementLib[]) CGenUtil.rechercher(new AmortissementLib(), null, null, condition + " and etat > 0");
%>
<div class="box-body table-responsive">
    <table class="table table-hover table-striped">
        <thead>
            <tr class="head">
                <th>Ann&eacute;e</th>
                <th>Valeur totale d&rsquo;origine</th>
                <% for (ImmobilisationComposeeFilleLib composant : composants) { %>
                <th>Dotation <%= Utilitaire.champNull(composant.getCode()).replace("<", "&lt;") %> (<%= composant.getDuree() %> ans)</th>
                <% } %>
                <th>Dotation globale</th>
                <th>Dont valid&eacute;e</th>
                <th>Cumul global</th>
                <th>VNC globale</th>
            </tr>
        </thead>
        <tbody>
            <% for (AmortissementCompose ligne : plan) { %>
            <tr>
                <td><%= ligne.getAnnee() %></td>
                <td align="right"><%= Utilitaire.formaterAr(ligne.getValeurorigine()) %></td>
                <% for (ImmobilisationComposeeFilleLib composant : composants) {
                    double dotation = 0;
                    for (AmortissementLib amortissement : dotations) {
                        if (amortissement.getIdimmobilisation().equals(composant.getIdimmobilisation()) && amortissement.getAnnee().equals(ligne.getAnnee())) {
                            dotation = amortissement.getDotation();
                        }
                    } %>
                <td align="right"><%= Utilitaire.formaterAr(dotation) %></td>
                <% } %>
                <td align="right"><b><%= Utilitaire.formaterAr(ligne.getDotation()) %></b></td>
                <td align="right"><%= Utilitaire.formaterAr(ligne.getDotationvalidee()) %></td>
                <td align="right"><%= Utilitaire.formaterAr(ligne.getCumul()) %></td>
                <td align="right"><%= Utilitaire.formaterAr(ligne.getVnc()) %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</div>
<%
    } catch (Exception e) {
        e.printStackTrace();
%>
<script language="JavaScript">alert("<%= String.valueOf(e.getMessage()).replace("\\", " ").replace("\"", " ").replace("<", " ").replace("\r", " ").replace("\n", " ") %>");
    history.back();</script>
<% } %>
