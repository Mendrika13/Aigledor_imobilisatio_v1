/*     */ package bean;
/*     */ 
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TypeObjetSupprime
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private static final long serialVersionUID = -253144357449988256L;
/*     */   public String ID;
/*     */   public String HEURE;
/*     */   public String RMQ;
/*     */   public String IDOBJET;
/*     */   public Date DATY;
/*     */   public String IDUTILISATEUR;
/*     */   
/*     */   public TypeObjetSupprime(String nomtable, String nomProcedure, String suff, String idobjet, String iduser, Date daty, String heure, String rmq) {
/*  25 */     setNomTable(nomtable);
/*  26 */     setNomProcedureSequence(nomProcedure);
/*  27 */     setIndicePk(suff);
/*  28 */     this.ID = makePK();
/*     */     
/*  30 */     setIDOBJET(idobjet);
/*  31 */     setIDUTILISATEUR(iduser);
/*  32 */     setDATY(daty);
/*  33 */     setHEURE(heure);
/*  34 */     setRMQ(rmq);
/*     */   }
/*     */   
/*     */   public TypeObjetSupprime(String nomtable, String id, String idobjet, String iduser, Date daty, String heure, String rmq) {
/*  38 */     setID(id);
/*  39 */     setNomTable(nomtable);
/*  40 */     setIDOBJET(idobjet);
/*  41 */     setIDUTILISATEUR(iduser);
/*  42 */     setDATY(daty);
/*  43 */     setHEURE(heure);
/*  44 */     setRMQ(rmq);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeObjetSupprime(String id, String idobjet, String iduser, Date daty, String rmq, String utilBDD) {
/*  49 */     setID(id);
/*  50 */     setIDOBJET(idobjet);
/*  51 */     setIDUTILISATEUR(iduser);
/*  52 */     setDATY(daty);
/*  53 */     setRMQ(rmq);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  58 */     return "ID";
/*     */   }
/*     */   public String getTuppleID() {
/*  61 */     return this.ID;
/*     */   }
/*     */   public void setDATY(Date DATY) {
/*  64 */     if (String.valueOf(DATY).compareTo("") == 0 || DATY == null) {
/*  65 */       this.DATY = Utilitaire.dateDuJourSql();
/*     */     } else {
/*  67 */       this.DATY = DATY;
/*     */     } 
/*     */   }
/*     */   public void setID(String ID) {
/*  71 */     this.ID = ID;
/*     */   }
/*     */   public void setIDOBJET(String IDOBJET) {
/*  74 */     this.IDOBJET = IDOBJET;
/*     */   }
/*     */   public void setIDUTILISATEUR(String IDUTILISATEUR) {
/*  77 */     this.IDUTILISATEUR = IDUTILISATEUR;
/*     */   }
/*     */   public void setRMQ(String RMQ) {
/*  80 */     if (RMQ == null || String.valueOf(RMQ).compareTo("") == 0) {
/*  81 */       this.RMQ = "-";
/*     */     } else {
/*  83 */       this.RMQ = RMQ;
/*     */     } 
/*     */   } public String getRMQ() {
/*  86 */     return this.RMQ;
/*     */   }
/*     */   public String getIDUTILISATEUR() {
/*  89 */     return this.IDUTILISATEUR;
/*     */   }
/*     */   public String getIDOBJET() {
/*  92 */     return this.IDOBJET;
/*     */   }
/*     */   public String getID() {
/*  95 */     return this.ID;
/*     */   }
/*     */   public String getHEURE() {
/*  98 */     return this.HEURE;
/*     */   }
/*     */   public Date getDATY() {
/* 101 */     return this.DATY;
/*     */   }
/*     */   public void setHEURE(String HEURE) {
/* 104 */     if (String.valueOf(HEURE).compareTo("") == 0 || this.DATY == null) {
/* 105 */       this.HEURE = Utilitaire.heureCourante();
/*     */     } else {
/* 107 */       this.HEURE = HEURE;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjetSupprime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */