package immobilisation;


public class AmortissementLib extends Amortissement {

    private String code;
    private String designation;
    private String annee;
    private String etatlib;
    private String idimmobilisationcomposee;

    public AmortissementLib() {
        this.setNomTable("amortissement_lib");
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public String getEtatlib() {
        return etatlib;
    }

    public void setEtatlib(String etatlib) {
        this.etatlib = etatlib;
    }

    public String getIdimmobilisationcomposee() {
        return idimmobilisationcomposee;
    }

    public void setIdimmobilisationcomposee(String idimmobilisationcomposee) {
        this.idimmobilisationcomposee = idimmobilisationcomposee;
    }
}
