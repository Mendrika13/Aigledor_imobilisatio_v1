package immobilisation;

import bean.CGenUtil;
import bean.ClassMAPTable;
import bean.ClassMere;
import java.sql.Connection;
import utilitaire.Utilitaire;

public class ImmobilisationComposee extends ClassMere {

    private String id;
    private String designation;
    private String description;

    public ImmobilisationComposee() throws Exception {
        this.setNomTable("immobilisationcomposee");
        this.setLiaisonFille("idimmobilisationcomposee");
        this.setNomClasseFille("immobilisation.ImmobilisationComposeeFille");
    }

    @Override
    public String getTuppleID() {
        return id;
    }

    @Override
    public String getAttributIDName() {
        return "id";
    }

    @Override
    public void construirePK(Connection c) throws Exception {
        this.preparePk("IMC", "getseqimmogroupe");
        this.setId(makePK(c));
    }

    private void controlerDesignation() throws Exception {
        setDesignation(Utilitaire.champNull(getDesignation()).trim());
        if (getDesignation().isEmpty()) {
            throw new Exception("La designation est obligatoire");
        }
    }

    @Override
    public void controler(Connection c) throws Exception {
        controlerDesignation();
        if (getFille() == null || getFille().length < 2) {
            throw new Exception("Selectionnez au moins deux immobilisations");
        }
    }

    @Override
    public ClassMAPTable createObject(String u, Connection c) throws Exception {
        setDatesaisie(Utilitaire.dateDuJourSql());
        return super.createObject(u, c);
    }

    @Override
    public int updateObject(String u, Connection c) throws Exception {
        ImmobilisationComposee ancien = (ImmobilisationComposee) new ImmobilisationComposee().getById(getId(), null, c);
        if (ancien == null) {
            throw new Exception("Immobilisation composee introuvable");
        }
        controlerDesignation();
        setEtat(ancien.getEtat());
        setIduser(ancien.getIduser());
        setDatesaisie(ancien.getDatesaisie());
        return updateToTableWithHisto(u, c);
    }

    @Override
    public int deleteToTableWithHisto(String u, Connection c) throws Exception {
        ImmobilisationComposeeFille[] composants = (ImmobilisationComposeeFille[]) CGenUtil.rechercher(new ImmobilisationComposeeFille(), null, null, c,
                " and idimmobilisationcomposee = '" + getId() + "'");
        for (ImmobilisationComposeeFille composant : composants) {
            composant.deleteToTable(c);
        }
        return super.deleteToTableWithHisto(u, c);
    }

    @Override
    public void controleAnnule(Connection c) throws Exception {
        throw new Exception("Supprimez le regroupement au lieu de l annuler");
    }

    @Override
    public Object validerObject(String u, Connection c) throws Exception {
        throw new Exception("La validation se fait sur les dotations des immobilisations individuelles");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
