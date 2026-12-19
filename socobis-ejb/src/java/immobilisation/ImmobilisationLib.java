package immobilisation;


public class ImmobilisationLib extends Immobilisation {

    private String categorielib;
    private String dernierexercice;
    private String idimmobilisationcomposee;
    private String composeelib;
    private double valeuramortissable;
    private double dotationannuelle;
    private double taux;
    private double cumulvalide;
    private double vnc;

    public ImmobilisationLib() {
        this.setNomTable("immobilisation_lib");
    }

    public String getCategorielib() {
        return categorielib;
    }

    public void setCategorielib(String categorielib) {
        this.categorielib = categorielib;
    }

    public String getDernierexercice() {
        return dernierexercice;
    }

    public void setDernierexercice(String dernierexercice) {
        this.dernierexercice = dernierexercice;
    }

    public String getIdimmobilisationcomposee() {
        return idimmobilisationcomposee;
    }

    public void setIdimmobilisationcomposee(String idimmobilisationcomposee) {
        this.idimmobilisationcomposee = idimmobilisationcomposee;
    }

    public String getComposeelib() {
        return composeelib;
    }

    public void setComposeelib(String composeelib) {
        this.composeelib = composeelib;
    }

    public double getValeuramortissable() {
        return valeuramortissable;
    }

    public void setValeuramortissable(double valeuramortissable) {
        this.valeuramortissable = valeuramortissable;
    }

    public double getDotationannuelle() {
        return dotationannuelle;
    }

    public void setDotationannuelle(double dotationannuelle) {
        this.dotationannuelle = dotationannuelle;
    }

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }

    public double getCumulvalide() {
        return cumulvalide;
    }

    public void setCumulvalide(double cumulvalide) {
        this.cumulvalide = cumulvalide;
    }

    public double getVnc() {
        return vnc;
    }

    public void setVnc(double vnc) {
        this.vnc = vnc;
    }
}
