/*    */ package historique;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Date;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ public class HistoriqueEtat extends ClassMAPTable {
/*    */   public String id;
/*    */   public String idMere;
/*    */   
/*    */   public HistoriqueEtat(String i, String mere, String user, String idEta, Date dateModif) {
/* 12 */     setNomTable("historiqueetat");
/* 13 */     setId(i);
/* 14 */     setIdMere(mere);
/* 15 */     setIdUser(user);
/* 16 */     setIdEtat(idEta);
/* 17 */     setDateModification(dateModif);
/*    */   } public String idUser; public String idEtat; public Date dateModification;
/*    */   public HistoriqueEtat(String mere, String user, String idEta, Date dateModif) {
/* 20 */     setNomTable("historiqueetat");
/* 21 */     setIndicePk("HE");
/* 22 */     setNomProcedureSequence("getSeqHistoriqueEtat");
/* 23 */     setId(makePK());
/* 24 */     setIdMere(mere);
/* 25 */     setIdUser(user);
/* 26 */     setIdEtat(idEta);
/* 27 */     setDateModification(dateModif);
/*    */   }
/*    */   public HistoriqueEtat(String mere, String user, String idEta, String dateModif) {
/* 30 */     setNomTable("historiqueetat");
/* 31 */     setIndicePk("HE");
/* 32 */     setNomProcedureSequence("getSeqHistoriqueEtat");
/* 33 */     setId(makePK());
/*    */     
/* 35 */     if (mere.compareTo("") == 0 || mere == null) {
/* 36 */       setIdMere("-");
/*    */     } else {
/* 38 */       setIdMere(mere);
/*    */     } 
/*    */     
/* 41 */     if (user.compareTo("") == 0 || user == null) {
/* 42 */       setIdUser("-");
/*    */     } else {
/* 44 */       setIdUser(user);
/*    */     } 
/*    */     
/* 47 */     if (idEta.compareTo("") == 0 || idEta == null) {
/* 48 */       setIdEtat("-");
/*    */     } else {
/* 50 */       setIdEtat(idEta);
/*    */     } 
/*    */     
/* 53 */     if (String.valueOf(dateModif).compareTo("") == 0 || dateModif == null) {
/* 54 */       setDateModification(Utilitaire.dateDuJourSql());
/*    */     } else {
/* 56 */       setDateModification(Utilitaire.string_date("dd/MM/yyyy", dateModif));
/*    */     } 
/*    */   }
/*    */   public String getAttributIDName() {
/* 60 */     return "id";
/*    */   }
/*    */   public String getTuppleID() {
/* 63 */     return String.valueOf(this.id);
/*    */   }
/*    */   public void setId(String id) {
/* 66 */     this.id = id;
/*    */   }
/*    */   public String getId() {
/* 69 */     return this.id;
/*    */   }
/*    */   public void setIdMere(String idMere) {
/* 72 */     this.idMere = idMere;
/*    */   }
/*    */   public String getIdMere() {
/* 75 */     return this.idMere;
/*    */   }
/*    */   public void setIdUser(String idUser) {
/* 78 */     this.idUser = idUser;
/*    */   }
/*    */   public String getIdUser() {
/* 81 */     return this.idUser;
/*    */   }
/*    */   public void setIdEtat(String idEtat) {
/* 84 */     this.idEtat = idEtat;
/*    */   }
/*    */   public String getIdEtat() {
/* 87 */     return this.idEtat;
/*    */   }
/*    */   public void setDateModification(Date dateModification) {
/* 90 */     this.dateModification = dateModification;
/*    */   }
/*    */   public Date getDateModification() {
/* 93 */     return this.dateModification;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoriqueEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */