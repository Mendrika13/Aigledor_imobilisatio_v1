package immobilisation;

import bean.ClassMAPTable;

public class AmortissementCompose extends ClassMAPTable {

    private String id;
    private String idimmobilisationcomposee;
    private String annee;
    private double valeurorigine;
    private double baseamortissable;
    private double dotation;
    private double dotationvalidee;
    private double cumul;
    private double vnc;

    public AmortissementCompose() {
        this.setNomTable("amortissementcompose");
    }

    @Override
    public String getTuppleID() {
        return id;
    }

    @Override
    public String getAttributIDName() {
        return "id";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdimmobilisationcomposee() {
        return idimmobilisationcomposee;
    }

    public void setIdimmobilisationcomposee(String idimmobilisationcomposee) {
        this.idimmobilisationcomposee = idimmobilisationcomposee;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public double getValeurorigine() {
        return valeurorigine;
    }

    public void setValeurorigine(double valeurorigine) {
        this.valeurorigine = valeurorigine;
    }

    public double getBaseamortissable() {
        return baseamortissable;
    }

    public void setBaseamortissable(double baseamortissable) {
        this.baseamortissable = baseamortissable;
    }

    public double getDotation() {
        return dotation;
    }

    public void setDotation(double dotation) {
        this.dotation = dotation;
    }

    public double getDotationvalidee() {
        return dotationvalidee;
    }

    public void setDotationvalidee(double dotationvalidee) {
        this.dotationvalidee = dotationvalidee;
    }

    public double getCumul() {
        return cumul;
    }

    public void setCumul(double cumul) {
        this.cumul = cumul;
    }

    public double getVnc() {
        return vnc;
    }

    public void setVnc(double vnc) {
        this.vnc = vnc;
    }
}
