package vente;

import bean.ClassMAPTable;

import java.sql.Date;

public class CaHebdomadaire extends ClassMAPTable {
    int annee, semaine, nombreventes;
    Date debutsemaine, finsemaine;
    double montant;

    public CaHebdomadaire() {
        this.setNomTable("CA_HEBDOMADAIRE");
    }

    @Override
    public String getTuppleID() {
        return "";
    }

    @Override
    public String getAttributIDName() {
        return "";
    }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public int getSemaine() { return semaine; }
    public void setSemaine(int semaine) { this.semaine = semaine; }

    public Date getDebutsemaine() { return debutsemaine; }
    public void setDebutsemaine(Date debutsemaine) { this.debutsemaine = debutsemaine; }

    public Date getFinsemaine() { return finsemaine; }
    public void setFinsemaine(Date finsemaine) { this.finsemaine = finsemaine; }

    public int getNombreventes() { return nombreventes; }
    public void setNombreventes(int nombreventes) { this.nombreventes = nombreventes; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
}

