package vente;

import bean.CGenUtil;
import utilitaire.UtilDB;

import java.sql.Connection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Vector;
import java.time.temporal.IsoFields;

public class CaHebdoCalendrier {
    static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.FRANCE);

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int[] annees;
    private int[] semaines;
    private HashMap<String, CaHebdomadaire> caHebdomadaires;
    private double totalMontant;
    private int totalVentes;

    public CaHebdoCalendrier(String dtMin, String dtMax) throws Exception {
        Connection c = null;
        try {
            c = new UtilDB().GetConn();
            this.setPeriode(dtMin, dtMax);
            this.setReservations(c);
        } finally {
            if (c != null) c.close();
        }
    }

    private void setPeriode(String dtMin, String dtMax) {
        this.dateDebut = LocalDate.parse(dtMin, FORMAT);
        this.dateFin = LocalDate.parse(dtMax, FORMAT);
        if (dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("La date de fin doit etre posterieure a la date de debut.");
        }

        int anneeDebut = dateDebut.get(IsoFields.WEEK_BASED_YEAR);
        int anneeFin = dateFin.get(IsoFields.WEEK_BASED_YEAR);
        this.annees = new int[anneeFin - anneeDebut + 1];
        for (int i = 0; i < annees.length; i++) {
            annees[i] = anneeDebut + i;
        }

        this.semaines = new int[53];
        for (int i = 0; i < semaines.length; i++) {
            semaines[i] = i + 1;
        }
    }

    public int[] getAnnees() {
        return annees;
    }

    public int[] getSemaines() {
        return semaines;
    }

    public void setReservations(Connection c) throws Exception {
        HashMap<String, Vector> brut = CGenUtil.rechercher2D(new CaHebdomadaire(), new String[0], new String[0], "debutsemaine", c, "");
        this.caHebdomadaires = new HashMap<>();
        this.totalMontant = 0;
        this.totalVentes = 0;
        if (brut == null) {
            return;
        }

        for (Vector v : brut.values()) {
            for (Object o : v) {
                if (!(o instanceof CaHebdomadaire)) {
                    continue;
                }
                CaHebdomadaire h = (CaHebdomadaire) o;
                if (h.getDebutsemaine() == null || h.getFinsemaine() == null) {
                    continue;
                }
                LocalDate debut = h.getDebutsemaine().toLocalDate();
                LocalDate fin = h.getFinsemaine().toLocalDate();
                if (fin.isBefore(dateDebut) || debut.isAfter(dateFin)) {
                    continue;
                }

                caHebdomadaires.put(cleSemaine(h.getAnnee(), h.getSemaine()), h);
                totalMontant += h.getMontant();
                totalVentes += h.getNombreventes();
            }
        }
    }

    private static String cleSemaine(int annee, int semaine) {
        return annee + "-" + semaine;
    }

    public CaHebdomadaire getCaSemaine(int annee, int semaine) {
        return caHebdomadaires.get(cleSemaine(annee, semaine));
    }

    public double getTotalMontant() {
        return totalMontant;
    }

    public int getTotalVentes() {
        return totalVentes;
    }
}