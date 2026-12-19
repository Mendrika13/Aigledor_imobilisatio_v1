package immobilisation;

import bean.ClassMAPTable;
import java.sql.Connection;
import java.sql.Date;
import utilitaire.Utilitaire;

public class ImmobilisationHistorique extends ClassMAPTable {

    private String id;
    private String idimmobilisation;
    private String heure;
    private String iduser;
    private String motif;
    private String details;
    private Date daty;
    private Date anciendatemiseenservice;
    private Date nouveaudatemiseenservice;
    private double ancienvaleuracquisition;
    private double nouveauvaleuracquisition;
    private double ancienvaleurresiduelle;
    private double nouveauvaleurresiduelle;
    private int ancienduree;
    private int nouveauduree;

    public ImmobilisationHistorique() {
        this.setNomTable("immobilisationhistorique");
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
        this.preparePk("IMH", "getseqimmohistorique");
        this.setId(makePK(c));
    }

    private String comparer(String libelle, Object ancien, Object nouveau) {
        String avant = ancien == null ? "" : ancien.toString();
        String apres = nouveau == null ? "" : nouveau.toString();
        return avant.equals(apres) ? "" : libelle + " : " + avant + " -> " + apres + " ; ";
    }

    public void tracer(Immobilisation ancien, Immobilisation nouveau, String u, Connection c) throws Exception {
        String modifications = comparer("Code", ancien.getCode(), nouveau.getCode())
                + comparer("Designation", ancien.getDesignation(), nouveau.getDesignation())
                + comparer("Categorie", ancien.getCategorie(), nouveau.getCategorie())
                + comparer("Description", ancien.getDescription(), nouveau.getDescription())
                + comparer("Date acquisition", ancien.getDateacquisition(), nouveau.getDateacquisition())
                + comparer("Date mise en service", ancien.getDatemiseenservice(), nouveau.getDatemiseenservice())
                + comparer("Valeur acquisition", Utilitaire.formaterAr(ancien.getValeuracquisition()), Utilitaire.formaterAr(nouveau.getValeuracquisition()))
                + comparer("Valeur residuelle", Utilitaire.formaterAr(ancien.getValeurresiduelle()), Utilitaire.formaterAr(nouveau.getValeurresiduelle()))
                + comparer("Duree", ancien.getDuree(), nouveau.getDuree());
        if (modifications.isEmpty()) {
            return;
        }
        setIdimmobilisation(ancien.getId());
        setDaty(Utilitaire.dateDuJourSql());
        setHeure(Utilitaire.heureCourante());
        setIduser(u);
        setMotif(nouveau.getMotif());
        setDetails(modifications);
        setAncienvaleuracquisition(ancien.getValeuracquisition());
        setNouveauvaleuracquisition(nouveau.getValeuracquisition());
        setAncienvaleurresiduelle(ancien.getValeurresiduelle());
        setNouveauvaleurresiduelle(nouveau.getValeurresiduelle());
        setAncienduree(ancien.getDuree());
        setNouveauduree(nouveau.getDuree());
        setAnciendatemiseenservice(ancien.getDatemiseenservice());
        setNouveaudatemiseenservice(nouveau.getDatemiseenservice());
        createObject(u, c);
    }

    @Override
    public int updateObject(String u, Connection c) throws Exception {
        throw new Exception("L historique ne peut pas etre modifie");
    }

    @Override
    public void controlerDelete(Connection c) throws Exception {
        throw new Exception("L historique ne peut pas etre supprime");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdimmobilisation() {
        return idimmobilisation;
    }

    public void setIdimmobilisation(String idimmobilisation) {
        this.idimmobilisation = idimmobilisation;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public String getIduser() {
        return iduser;
    }

    public void setIduser(String iduser) {
        this.iduser = iduser;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Date getDaty() {
        return daty;
    }

    public void setDaty(Date daty) {
        this.daty = daty;
    }

    public Date getAnciendatemiseenservice() {
        return anciendatemiseenservice;
    }

    public void setAnciendatemiseenservice(Date anciendatemiseenservice) {
        this.anciendatemiseenservice = anciendatemiseenservice;
    }

    public Date getNouveaudatemiseenservice() {
        return nouveaudatemiseenservice;
    }

    public void setNouveaudatemiseenservice(Date nouveaudatemiseenservice) {
        this.nouveaudatemiseenservice = nouveaudatemiseenservice;
    }

    public double getAncienvaleuracquisition() {
        return ancienvaleuracquisition;
    }

    public void setAncienvaleuracquisition(double ancienvaleuracquisition) {
        this.ancienvaleuracquisition = ancienvaleuracquisition;
    }

    public double getNouveauvaleuracquisition() {
        return nouveauvaleuracquisition;
    }

    public void setNouveauvaleuracquisition(double nouveauvaleuracquisition) {
        this.nouveauvaleuracquisition = nouveauvaleuracquisition;
    }

    public double getAncienvaleurresiduelle() {
        return ancienvaleurresiduelle;
    }

    public void setAncienvaleurresiduelle(double ancienvaleurresiduelle) {
        this.ancienvaleurresiduelle = ancienvaleurresiduelle;
    }

    public double getNouveauvaleurresiduelle() {
        return nouveauvaleurresiduelle;
    }

    public void setNouveauvaleurresiduelle(double nouveauvaleurresiduelle) {
        this.nouveauvaleurresiduelle = nouveauvaleurresiduelle;
    }

    public int getAncienduree() {
        return ancienduree;
    }

    public void setAncienduree(int ancienduree) {
        this.ancienduree = ancienduree;
    }

    public int getNouveauduree() {
        return nouveauduree;
    }

    public void setNouveauduree(int nouveauduree) {
        this.nouveauduree = nouveauduree;
    }
}
