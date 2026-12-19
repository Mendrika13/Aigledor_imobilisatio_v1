package immobilisation;


public class ImmobilisationHistoriqueLib extends ImmobilisationHistorique {

    private String utilisateurlib;

    public ImmobilisationHistoriqueLib() {
        this.setNomTable("immobilisationhistorique_lib");
    }

    public String getUtilisateurlib() {
        return utilisateurlib;
    }

    public void setUtilisateurlib(String utilisateurlib) {
        this.utilisateurlib = utilisateurlib;
    }
}
