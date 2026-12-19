package immobilisation;

import java.sql.Date;

public class ImmobilisationComposeeFilleLib extends ImmobilisationComposeeFille {

    private String code;
    private String designation;
    private Date datemiseenservice;
    private int duree;
    private double valeuracquisition;
    private double valeurresiduelle;
    private double valeuramortissable;
    private double dotationannuelle;
    private double cumulvalide;
    private double vnc;

    public ImmobilisationComposeeFilleLib() throws Exception {
        this.setNomTable("immobilisationcomposeefille_lib");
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

    public Date getDatemiseenservice() {
        return datemiseenservice;
    }

    public void setDatemiseenservice(Date datemiseenservice) {
        this.datemiseenservice = datemiseenservice;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public double getValeuracquisition() {
        return valeuracquisition;
    }

    public void setValeuracquisition(double valeuracquisition) {
        this.valeuracquisition = valeuracquisition;
    }

    public double getValeurresiduelle() {
        return valeurresiduelle;
    }

    public void setValeurresiduelle(double valeurresiduelle) {
        this.valeurresiduelle = valeurresiduelle;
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
