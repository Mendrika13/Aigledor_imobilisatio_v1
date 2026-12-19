package immobilisation;


public class ImmobilisationComposeeLib extends ImmobilisationComposee {

    private int nombre;
    private int dureemax;
    private double valeuracquisition;
    private double valeuramortissable;
    private double cumulvalide;
    private double vnc;

    public ImmobilisationComposeeLib() throws Exception {
        this.setNomTable("immobilisationcomposee_lib");
    }

    public int getNombre() {
        return nombre;
    }

    public void setNombre(int nombre) {
        this.nombre = nombre;
    }

    public int getDureemax() {
        return dureemax;
    }

    public void setDureemax(int dureemax) {
        this.dureemax = dureemax;
    }

    public double getValeuracquisition() {
        return valeuracquisition;
    }

    public void setValeuracquisition(double valeuracquisition) {
        this.valeuracquisition = valeuracquisition;
    }

    public double getValeuramortissable() {
        return valeuramortissable;
    }

    public void setValeuramortissable(double valeuramortissable) {
        this.valeuramortissable = valeuramortissable;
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
