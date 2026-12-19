/*    */ package historique;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ import java.sql.Statement;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ public class HistoInsert extends MapHistorique {
/*    */   String remarque;
/*    */   
/*    */   public HistoInsert() {
/* 11 */     setNomTable("HISTOINSERT");
/*    */   }
/*    */   String fiche;
/*    */   public void construirePK(Connection c) throws Exception {
/* 15 */     setNomTable("HISTORIQUE");
/* 16 */     preparePk("EX", "getSeqHistorique");
/* 17 */     setIdHistorique(makePK(c));
/*    */   }
/*    */   
/*    */   public static int ajoutRemarque(String idObjet, String ajoutRemarque, Connection c) throws Exception {
/* 21 */     String req = "update histoinsert set remarque=remarque||' " + ajoutRemarque + "' where refobjet='" + idObjet + "'";
/* 22 */     Statement st = c.createStatement();
/* 23 */     return st.executeUpdate(req);
/*    */   }
/*    */   
/*    */   public static void ajoutRemarqueBatch(String idObjet, String ajoutRemarque, Statement st) throws Exception {
/* 27 */     String req = "update histoinsert set remarque=remarque||' " + ajoutRemarque + "' where refobjet='" + idObjet + "'";
/* 28 */     st.addBatch(req);
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 32 */     return String.valueOf(getIdHistorique());
/*    */   }
/*    */   
/*    */   public String getAttributIDName() {
/* 36 */     return "idHistorique";
/*    */   }
/*    */   
/*    */   public HistoInsert(String objet, String action, String refUser, String refObje) throws Exception {
/* 40 */     setNomTable("HISTOINSERT");
/* 41 */     setNomProcedureSequence("GETSEQ_HistoInsert");
/* 42 */     setLonguerClePrimaire(10);
/* 43 */     setIdHistorique(makePK());
/* 44 */     setDateHistorique(Utilitaire.dateDuJourSql());
/* 45 */     setHeure(Utilitaire.heureCourante());
/* 46 */     setAction(action);
/* 47 */     setIdUtilisateur(refUser);
/* 48 */     setRefObjet(refObje);
/* 49 */     setObjet(objet);
/*    */   }
/*    */   
/*    */   public HistoInsert(String objet, String action, String refUser, String refObje, Connection c) throws Exception {
/* 53 */     setNomTable("HISTOINSERT");
/* 54 */     setNomProcedureSequence("GETSEQ_HistoInsert");
/* 55 */     setLonguerClePrimaire(10);
/* 56 */     setIdHistorique(makePK(c));
/* 57 */     setDateHistorique(Utilitaire.dateDuJourSql());
/* 58 */     setHeure(Utilitaire.heureCourante());
/* 59 */     setAction(action);
/* 60 */     setIdUtilisateur(refUser);
/* 61 */     setRefObjet(refObje);
/* 62 */     setObjet(objet);
/*    */   }
/*    */   
/*    */   public String getRemarque() {
/* 66 */     if (this.remarque != null) this.remarque = this.remarque.replace("null", ""); 
/* 67 */     return this.remarque;
/*    */   }
/*    */   
/*    */   public void setRemarque(String remarque) {
/* 71 */     this.remarque = remarque;
/*    */   }
/*    */   
/*    */   public boolean isSynchro() {
/* 75 */     return true;
/*    */   }
/*    */   
/*    */   public String getFiche() {
/* 79 */     return this.fiche;
/*    */   }
/*    */   
/*    */   public void setFiche(String fiche) {
/* 83 */     this.fiche = fiche;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoInsert.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */