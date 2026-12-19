package affichage;

import bean.ClassMAPTable;
import com.google.gson.Gson;
import utilitaire.Utilitaire;

public class FormulaireSommePage extends Formulaire {
    @Override
    public void makeHtmlInsertTableauIndexTemplate() throws Exception {
        super.makeHtmlInsertTableauIndexTemplate();
        String recap = makeRecapSommePage();
        if (!recap.isEmpty()) {
            setHtmlTableauInsert(getHtmlTableauInsert() + recap);
        }
    }

    private String makeRecapSommePage() {
        if (!isEstFille() || getObjet() == null) {
            return "";
        }

        String className = getObjet().getClass().getName();
        String[] colonnes;
        if ("faturefournisseur.As_BonDeCommande_Fille".equals(className)
                || "vente.BonDeCommandeFille".equals(className)) {
            colonnes = new String[] { "quantite", "montant" };
        } else if ("vente.As_BondeLivraisonClientFille".equals(className)) {
            colonnes = new String[] { "quantite" };
        } else if ("encaissement.EncaissementDetails".equals(className)) {
            colonnes = new String[] { "montant" };
        } else {
            return "";
        }

        ClassMAPTable[] lignes = getDataFille();
        if (lignes == null) {
            lignes = new ClassMAPTable[0];
        }
        double[] sommes = PageRecherche.calculSommePage(lignes, colonnes);
        Gson gson = new Gson();
        StringBuilder html = new StringBuilder();
        html.append("<div class='table-responsive apj-recap-page' style='margin-top:15px;'>")
                .append("<h4>Somme de la page</h4><table class='table table-bordered'><thead><tr>")
                .append("<th>Page ici</th>");
        for (String colonne : colonnes) {
            html.append("<th>Somme de ")
                    .append("quantite".equals(colonne) ? "Quantit&eacute;" : "Montant")
                    .append("</th>");
        }
        html.append("</tr></thead><tbody><tr><td>Page ici</td>");
        for (int i = 0; i < sommes.length; i++) {
            html.append("<td id='apj-somme-page-").append(colonnes[i]).append("'>")
                    .append(Utilitaire.formaterAr(sommes[i])).append("</td>");
        }
        html.append("</tr></tbody></table></div>");
        html.append("<script>(function(){")
                .append("var tbody=document.getElementById('ajout_multiple_ligne');")
                .append("if(!tbody)return;var colonnes=").append(gson.toJson(colonnes)).append(";")
                .append("function nombre(v){var s=String(v||'').replace(/[\\s\\u00a0]/g,'');")
                .append("var c=s.lastIndexOf(','),p=s.lastIndexOf('.');")
                .append("if(c>p){s=s.replace(/\\./g,'').replace(',','.');}else{s=s.replace(/,/g,'');}")
                .append("var n=Number(s);return isFinite(n)?n:0;}")
                .append("function recalculer(){colonnes.forEach(function(col){var total=0;")
                .append("tbody.querySelectorAll('tr').forEach(function(ligne){")
                .append("var index=ligne.id.replace('ligne-multiple-','');")
                .append("var champ=ligne.querySelector('[name=\\\"'+col+'_'+index+'\\\"]');")
                .append("if(champ)total+=nombre(champ.value);});")
                .append("var cellule=document.getElementById('apj-somme-page-'+col);")
                .append("if(cellule)cellule.textContent=total.toLocaleString('fr-FR',{minimumFractionDigits:2,maximumFractionDigits:2});")
                .append("});}")
                .append("tbody.addEventListener('input',recalculer);tbody.addEventListener('change',recalculer);")
                .append("tbody.addEventListener('click',function(){window.setTimeout(recalculer,0);});")
                .append("recalculer();})();</script>");
        return html.toString();
    }
}
