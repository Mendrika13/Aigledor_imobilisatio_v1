package immobilisation;

import bean.CGenUtil;
import bean.ClassFille;
import java.sql.Connection;

public class ImmobilisationComposeeFille extends ClassFille {

    private String id;
    private String idimmobilisationcomposee;
    private String idimmobilisation;

    public ImmobilisationComposeeFille() throws Exception {
        this.setNomTable("immobilisationcomposeefille");
        this.setLiaisonMere("idimmobilisationcomposee");
        this.setNomClasseMere("immobilisation.ImmobilisationComposee");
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
        this.preparePk("ICF", "getseqimmobilisationfille");
        this.setId(makePK(c));
    }

    @Override
    public String getLiaisonMere() {
        return "idimmobilisationcomposee";
    }

    @Override
    public String getNomClasseMere() {
        return "immobilisation.ImmobilisationComposee";
    }

    @Override
    public void controler(Connection c) throws Exception {
        if (new Immobilisation().getById(getIdimmobilisation(), null, c) == null) {
            throw new Exception("Immobilisation introuvable");
        }
        if (CGenUtil.rechercher(new ImmobilisationComposeeFille(), null, null, c, " and idimmobilisation = '" + getIdimmobilisation() + "'").length > 0) {
            throw new Exception("L immobilisation " + getIdimmobilisation() + " appartient deja a une immobilisation composee");
        }
    }

    @Override
    public int updateObject(String u, Connection c) throws Exception {
        throw new Exception("Retirez le composant puis ajoutez le nouveau");
    }

    @Override
    public void controlerDelete(Connection c) throws Exception {
        if (CGenUtil.rechercher(new ImmobilisationComposeeFille(), null, null, c, " and idimmobilisationcomposee = '" + getIdimmobilisationcomposee() + "'").length <= 2) {
            throw new Exception("Une immobilisation composee garde au moins deux composants : supprimez le regroupement");
        }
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

    public String getIdimmobilisation() {
        return idimmobilisation;
    }

    public void setIdimmobilisation(String idimmobilisation) {
        this.idimmobilisation = idimmobilisation;
    }
}
