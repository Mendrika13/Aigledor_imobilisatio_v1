package immobilisation;

import bean.CGenUtil;
import bean.ClassEtat;
import bean.ClassMAPTable;
import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import mg.cnaps.compta.ComptaExercice;
import utilitaire.ConstanteEtat;
import utilitaire.Utilitaire;

public class Immobilisation extends ClassEtat {

    private String id;
    private String code;
    private String designation;
    private String categorie;
    private String description;
    private String motif;
    private Date dateacquisition;
    private Date datemiseenservice;
    private double valeuracquisition;
    private double valeurresiduelle;
    private int duree;
    private static final int JOURS_PAR_ANNEE = 360;
    private static final int DUREE_MAX = 100;

    public Immobilisation() {
        this.setNomTable("immobilisation");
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
        this.preparePk("IMM", "getseqimmobilisation");
        this.setId(makePK(c));
    }

    public double calculerValeurAmortissable() {
        return Utilitaire.arrondir(getValeuracquisition() - getValeurresiduelle(), 2);
    }

    public double calculerTaux() {
        return Utilitaire.arrondir(100.0 / getDuree(), 4);
    }

    @Override
    public void controler(Connection c) throws Exception {
        if (Utilitaire.champNull(getDesignation()).trim().isEmpty()) {
            throw new Exception("La designation est obligatoire");
        }
        if (getDateacquisition() == null || getDatemiseenservice() == null) {
            throw new Exception("Les dates d acquisition et de mise en service sont obligatoires");
        }
        if (getDatemiseenservice().before(getDateacquisition())) {
            throw new Exception("La mise en service ne peut pas preceder l acquisition");
        }
        if (getValeuracquisition() <= 0) {
            throw new Exception("La valeur d acquisition doit etre superieure a zero");
        }
        if (getValeurresiduelle() < 0) {
            throw new Exception("La valeur residuelle ne peut pas etre negative");
        }
        if (getValeurresiduelle() > getValeuracquisition()) {
            throw new Exception("La valeur residuelle ne peut pas depasser la valeur d acquisition");
        }
        if (getDuree() <= 0 || getDuree() > DUREE_MAX) {
            throw new Exception("La duree doit etre comprise entre 1 et " + DUREE_MAX + " ans");
        }
        controlerCode(c);
    }

    private void controlerCode(Connection c) throws Exception {
        String codeSql = Utilitaire.champNull(getCode()).replace("'", "''");
        String idSql = Utilitaire.champNull(getId()).replace("'", "''");
        Immobilisation[] existantes = (Immobilisation[]) CGenUtil.rechercher(new Immobilisation(), null, null, c,
                " and upper(code) = upper('" + codeSql + "') and id <> '" + idSql + "'");
        if (existantes.length > 0) {
            throw new Exception("Le code " + getCode().replace("'", " ").replace("\"", " ") + " est deja utilise");
        }
    }

    private void normaliser() {
        setCode(Utilitaire.champNull(getCode()).trim());
        setDesignation(Utilitaire.champNull(getDesignation()).trim());
        setValeuracquisition(Utilitaire.arrondir(getValeuracquisition(), 2));
        setValeurresiduelle(Utilitaire.arrondir(getValeurresiduelle(), 2));
    }

    @Override
    public ClassMAPTable createObject(String u, Connection c) throws Exception {
        normaliser();
        if (getId() == null || getId().isEmpty()) {
            construirePK(c);
        }
        if (getCode().isEmpty()) {
            setCode(getId());
        }
        setDatesaisie(Utilitaire.dateDuJourSql());
        ClassMAPTable retour = super.createObject(u, c);
        genererPlan(u, c);
        return retour;
    }

    public Immobilisation charger(Connection c) throws Exception {
        Immobilisation retour = (Immobilisation) new Immobilisation().getById(getId(), null, c);
        if (retour == null) {
            throw new Exception("Immobilisation introuvable");
        }
        return retour;
    }

    public Amortissement[] getAmortissements(int etatRecherche, Connection c) throws Exception {
        return (Amortissement[]) CGenUtil.rechercher(new Amortissement(), null, null, c,
                " and idimmobilisation = '" + getId() + "' and etat = " + etatRecherche + " order by exercice");
    }

    private boolean estParametreModifie(Immobilisation ancien) {
        return getValeuracquisition() != ancien.getValeuracquisition()
                || getValeurresiduelle() != ancien.getValeurresiduelle()
                || getDuree() != ancien.getDuree()
                || !getDatemiseenservice().toString().equals(ancien.getDatemiseenservice().toString());
    }

    private void controlerParametres(Immobilisation ancien, Amortissement[] valides) throws Exception {
        if (Utilitaire.champNull(getMotif()).trim().isEmpty()) {
            throw new Exception("Le motif est obligatoire pour modifier les parametres d amortissement");
        }
        if (valides.length == 0) {
            return;
        }
        if (!getDatemiseenservice().toString().equals(ancien.getDatemiseenservice().toString())) {
            throw new Exception("La date de mise en service ne peut plus changer : des periodes sont validees");
        }
        Amortissement dernier = valides[valides.length - 1];
        if (calculerValeurAmortissable() < dernier.getCumul()) {
            throw new Exception("La valeur amortissable serait inferieure aux amortissements deja valides");
        }
        if (compterJours(valides) >= getDuree() * JOURS_PAR_ANNEE && calculerValeurAmortissable() > dernier.getCumul()) {
            throw new Exception("La duree est insuffisante par rapport aux periodes deja validees");
        }
    }

    @Override
    public int updateObject(String u, Connection c) throws Exception {
        Immobilisation ancien = charger(c);
        normaliser();
        if (getCode().isEmpty()) {
            setCode(ancien.getCode());
        }
        setEtat(ancien.getEtat());
        setIduser(ancien.getIduser());
        setDatesaisie(ancien.getDatesaisie());
        controler(c);
        boolean parametreModifie = estParametreModifie(ancien);
        if (parametreModifie) {
            controlerParametres(ancien, getAmortissements(ConstanteEtat.getEtatValider(), c));
        }
        int retour = updateToTableWithHisto(u, c);
        new ImmobilisationHistorique().tracer(ancien, this, u, c);
        if (parametreModifie) {
            genererPlan(u, c);
        }
        return retour;
    }

    @Override
    public void changeState(String acte, String u, Connection c) throws Exception {
        if (!"recalculer".equalsIgnoreCase(acte)) {
            throw new Exception("Action inconnue");
        }
        genererPlan(u, c);
    }

    private int compterJours(Amortissement[] periodes) {
        int total = 0;
        for (Amortissement periode : periodes) {
            total += periode.getJours();
        }
        return total;
    }

    public void genererPlan(String u, Connection c) throws Exception {
        Amortissement[] previsions = getAmortissements(ConstanteEtat.getEtatCreer(), c);
        for (Amortissement prevision : previsions) {
            prevision.remplacer(u, c);
        }
        Amortissement[] valides = getAmortissements(ConstanteEtat.getEtatValider(), c);
        ComptaExercice[] exercices = (ComptaExercice[]) CGenUtil.rechercher(new ComptaExercice(), null, null, c, " order by id");
        double base = calculerValeurAmortissable();
        double cumul = 0;
        int joursRestants = getDuree() * JOURS_PAR_ANNEE - compterJours(valides);
        LocalDate debut = getDatemiseenservice().toLocalDate();
        int exercice = trouverExercice(debut, exercices);
        if (valides.length > 0) {
            Amortissement dernier = valides[valides.length - 1];
            cumul = dernier.getCumul();
            debut = dernier.getDatefin().toLocalDate().plusDays(1);
            exercice = Math.max(dernier.getExercice() + 1, trouverExercice(debut, exercices));
        }
        double baseRestante = Utilitaire.arrondir(base - cumul, 2);
        int joursBase = joursRestants;
        LocalDate finPlan = getDatemiseenservice().toLocalDate().plusYears(getDuree()).minusDays(1);
        while (joursRestants > 0) {
            LocalDate debutSuivant = trouverDebutExercice(exercice + 1, exercices);
            int jours = Math.min(joursRestants, compterJours360(debut, debutSuivant));
            boolean derniere = jours == joursRestants;
            double dotation = derniere ? Utilitaire.arrondir(base - cumul, 2)
                    : Utilitaire.arrondir(baseRestante * jours / joursBase, 2);
            cumul = Utilitaire.arrondir(cumul + dotation, 2);
            LocalDate fin = derniere && finPlan.isBefore(debutSuivant) && !finPlan.isBefore(debut)
                    ? finPlan : debutSuivant.minusDays(1);
            creerPrevision(exercice, debut, fin, jours, dotation, cumul, u, c);
            joursRestants -= jours;
            debut = debutSuivant;
            exercice++;
        }
    }

    private void creerPrevision(int exercice, LocalDate debut, LocalDate fin, int jours, double dotation, double cumul, String u, Connection c) throws Exception {
        Amortissement prevision = new Amortissement();
        prevision.setIdimmobilisation(getId());
        prevision.setExercice(exercice);
        prevision.setDatedebut(Date.valueOf(debut));
        prevision.setDatefin(Date.valueOf(fin));
        prevision.setJours(jours);
        prevision.setValeurorigine(getValeuracquisition());
        prevision.setValeurresiduelle(getValeurresiduelle());
        prevision.setDuree(getDuree());
        prevision.setTaux(calculerTaux());
        prevision.setBaseamortissable(calculerValeurAmortissable());
        prevision.setDotation(dotation);
        prevision.setCumul(cumul);
        prevision.setVnc(Utilitaire.arrondir(getValeuracquisition() - cumul, 2));
        prevision.setDatesaisie(Utilitaire.dateDuJourSql());
        prevision.setIduser(getIduser());
        prevision.setEtat(ConstanteEtat.getEtatCreer());
        prevision.createObject(u, c);
    }

    private LocalDate trouverDebutExercice(int annee, ComptaExercice[] exercices) {
        int mois = exercices.length > 0 ? exercices[0].getMois_debut() : 1;
        for (ComptaExercice exercice : exercices) {
            if (exercice.getId() <= annee) {
                mois = exercice.getMois_debut();
            }
        }
        return LocalDate.of(annee, Math.max(1, mois), 1);
    }

    private int trouverExercice(LocalDate date, ComptaExercice[] exercices) {
        int annee = date.getYear();
        return date.isBefore(trouverDebutExercice(annee, exercices)) ? annee - 1 : annee;
    }

    private int compterJours360(LocalDate debut, LocalDate finExclue) {
        return (finExclue.getYear() - debut.getYear()) * JOURS_PAR_ANNEE
                + (finExclue.getMonthValue() - debut.getMonthValue()) * 30
                + Math.min(finExclue.getDayOfMonth(), 30) - Math.min(debut.getDayOfMonth(), 30);
    }

    @Override
    public int deleteToTableWithHisto(String u, Connection c) throws Exception {
        if (getAmortissements(ConstanteEtat.getEtatValider(), c).length > 0) {
            throw new Exception("Suppression impossible : des amortissements sont valides");
        }
        if (CGenUtil.rechercher(new ImmobilisationComposeeFille(), null, null, c, " and idimmobilisation = '" + getId() + "'").length > 0) {
            throw new Exception("Suppression impossible : l immobilisation appartient a une immobilisation composee");
        }
        Amortissement[] amortissements = (Amortissement[]) CGenUtil.rechercher(new Amortissement(), null, null, c,
                " and idimmobilisation = '" + getId() + "'");
        for (Amortissement amortissement : amortissements) {
            amortissement.deleteToTable(c);
        }
        return super.deleteToTableWithHisto(u, c);
    }

    @Override
    public void controleAnnule(Connection c) throws Exception {
        throw new Exception("Une immobilisation ne peut pas etre annulee");
    }

    @Override
    public Object validerObject(String u, Connection c) throws Exception {
        throw new Exception("La validation se fait sur les dotations annuelles");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Date getDateacquisition() {
        return dateacquisition;
    }

    public void setDateacquisition(Date dateacquisition) {
        this.dateacquisition = dateacquisition;
    }

    public Date getDatemiseenservice() {
        return datemiseenservice;
    }

    public void setDatemiseenservice(Date datemiseenservice) {
        this.datemiseenservice = datemiseenservice;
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

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }
}
