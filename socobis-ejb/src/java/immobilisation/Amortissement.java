package immobilisation;

import bean.CGenUtil;
import bean.ClassEtat;
import java.sql.Connection;
import java.sql.Date;
import mg.cnaps.compta.ComptaExercice;
import utilitaire.ConstanteEtat;
import utilitaire.Utilitaire;

public class Amortissement extends ClassEtat {

    private String id;
    private String idimmobilisation;
    private int exercice;
    private int jours;
    private int duree;
    private Date datedebut;
    private Date datefin;
    private Date datevalidation;
    private double valeurorigine;
    private double valeurresiduelle;
    private double taux;
    private double baseamortissable;
    private double dotation;
    private double cumul;
    private double vnc;

    public Amortissement() {
        this.setNomTable("amortissement");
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
        this.preparePk("AMO", "getseqimmoamortissement");
        this.setId(makePK(c));
    }

    private Amortissement charger(Connection c) throws Exception {
        Amortissement retour = (Amortissement) new Amortissement().getById(getId(), null, c);
        if (retour == null) {
            throw new Exception("Amortissement introuvable");
        }
        return retour;
    }

    private Amortissement[] chercherPeriodes(String condition, Connection c) throws Exception {
        return (Amortissement[]) CGenUtil.rechercher(new Amortissement(), null, null, c,
                " and idimmobilisation = '" + getIdimmobilisation() + "'" + condition);
    }

    @Override
    public Object validerObject(String u, Connection c) throws Exception {
        Amortissement actuel = charger(c);
        if (actuel.getEtat() >= ConstanteEtat.getEtatValider()) {
            throw new Exception("La dotation " + getExercice() + " est deja validee");
        }
        if (actuel.getEtat() != ConstanteEtat.getEtatCreer()) {
            throw new Exception("Cette prevision a ete remplacee");
        }
        if (getDatedebut().after(Utilitaire.dateDuJourSql())) {
            throw new Exception("L exercice " + getExercice() + " n a pas encore commence");
        }
        if (chercherPeriodes(" and etat = " + ConstanteEtat.getEtatCreer() + " and exercice < " + getExercice(), c).length > 0) {
            throw new Exception("Les exercices anterieurs a " + getExercice() + " doivent etre valides en premier");
        }
        setDatevalidation(Utilitaire.dateDuJourSql());
        return super.validerObject(u, c);
    }

    @Override
    public void controlerAnnulationVisa(Connection c) throws Exception {
        if (charger(c).getEtat() < ConstanteEtat.getEtatValider()) {
            throw new Exception("Cette dotation n est pas validee");
        }
        if (chercherPeriodes(" and etat >= " + ConstanteEtat.getEtatValider() + " and exercice > " + getExercice(), c).length > 0) {
            throw new Exception("Seule la derniere dotation validee peut etre annulee");
        }
        if (CGenUtil.rechercher(new ComptaExercice(), null, null, c,
                " and id = " + getExercice() + " and etat = " + ConstanteEtat.getEtatCloture()).length > 0) {
            throw new Exception("L exercice " + getExercice() + " est cloture");
        }
        setDatevalidation(null);
    }

    public void remplacer(String u, Connection c) throws Exception {
        setMode("modif");
        setEtat(ConstanteEtat.getEtatAnnuler());
        updateToTableWithHisto(u, c);
    }

    @Override
    public int updateObject(String u, Connection c) throws Exception {
        throw new Exception("Le plan se modifie depuis la fiche de l immobilisation");
    }

    @Override
    public void controlerDelete(Connection c) throws Exception {
        throw new Exception("Un amortissement ne peut pas etre supprime");
    }

    @Override
    public void controleAnnule(Connection c) throws Exception {
        throw new Exception("Un amortissement ne peut pas etre annule directement");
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

    public int getExercice() {
        return exercice;
    }

    public void setExercice(int exercice) {
        this.exercice = exercice;
    }

    public int getJours() {
        return jours;
    }

    public void setJours(int jours) {
        this.jours = jours;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public Date getDatedebut() {
        return datedebut;
    }

    public void setDatedebut(Date datedebut) {
        this.datedebut = datedebut;
    }

    public Date getDatefin() {
        return datefin;
    }

    public void setDatefin(Date datefin) {
        this.datefin = datefin;
    }

    public Date getDatevalidation() {
        return datevalidation;
    }

    public void setDatevalidation(Date datevalidation) {
        this.datevalidation = datevalidation;
    }

    public double getValeurorigine() {
        return valeurorigine;
    }

    public void setValeurorigine(double valeurorigine) {
        this.valeurorigine = valeurorigine;
    }

    public double getValeurresiduelle() {
        return valeurresiduelle;
    }

    public void setValeurresiduelle(double valeurresiduelle) {
        this.valeurresiduelle = valeurresiduelle;
    }

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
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
