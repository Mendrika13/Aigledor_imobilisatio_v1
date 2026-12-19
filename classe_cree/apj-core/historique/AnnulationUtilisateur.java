/*     */ package historique;
/*     */ 
/*     */ import bean.ClassMAPTable;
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
/*     */ public class AnnulationUtilisateur
/*     */   extends ClassMAPTable
/*     */ {
/*     */   public String idAnnulationUser;
/*     */   public int refUser;
/*     */   public Date daty;
/*     */   
/*     */   public AnnulationUtilisateur(String id, String ref, Date dat) {
/*  22 */     setIdAnnulationUser(id);
/*  23 */     setRefUser(ref);
/*  24 */     setDaty(dat);
/*  25 */     setNomTable("AnnulationUtilisateur");
/*     */   }
/*     */   
/*     */   public AnnulationUtilisateur(String ref, Date dat) {
/*  29 */     setIndicePk("ANU");
/*     */     
/*  31 */     setNomProcedureSequence("GET_SEQ_ANNULATIONUTILISATEUR");
/*  32 */     setIdAnnulationUser(makePK());
/*  33 */     setRefUser(ref);
/*  34 */     setDaty(dat);
/*  35 */     setNomTable("AnnulationUtilisateur");
/*     */   }
/*     */   
/*     */   public AnnulationUtilisateur(String ref, String dat) {
/*  39 */     setIndicePk("ANU");
/*  40 */     setNomProcedureSequence("GET_SEQ_ANNULATIONUTILISATEUR");
/*  41 */     setIdAnnulationUser(makePK());
/*  42 */     setRefUser(ref);
/*  43 */     if (ref.compareTo("") == 0 || ref == null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     if (String.valueOf(dat).compareTo("") == 0 || dat == null) {
/*  51 */       setDaty(Utilitaire.dateDuJourSql());
/*     */     } else {
/*  53 */       setDaty(Utilitaire.string_date("dd/MM/yyyy", dat));
/*     */     } 
/*     */     
/*  56 */     setNomTable("AnnulationUtilisateur");
/*     */   }
/*     */   
/*     */   public AnnulationUtilisateur(String ref) {
/*  60 */     setIndicePk("ANU");
/*  61 */     setNomProcedureSequence("GET_SEQ_ANNULATIONUTILISATEUR");
/*  62 */     setIdAnnulationUser(makePK());
/*  63 */     setRefUser(ref);
/*  64 */     setDaty(Utilitaire.dateDuJourSql());
/*  65 */     setNomTable("AnnulationUtilisateur");
/*     */   }
/*     */   
/*     */   public String getAttributIDName() {
/*  69 */     return "idAnnulationUser";
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  73 */     return getIdAnnulationUser();
/*     */   }
/*     */   
/*     */   public void setIdAnnulationUser(String idAnnulationUser) {
/*  77 */     this.idAnnulationUser = idAnnulationUser;
/*     */   }
/*     */   
/*     */   public String getIdAnnulationUser() {
/*  81 */     return this.idAnnulationUser;
/*     */   }
/*     */   
/*     */   public void setRefUser(String refUser) {
/*  85 */     setRefUser(Integer.parseInt(refUser));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRefUser() {
/*  93 */     return this.refUser;
/*     */   }
/*     */   
/*     */   public void setRefUser(int refUser) {
/*  97 */     this.refUser = refUser;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/* 101 */     if (String.valueOf(daty).compareTo("") == 0 || daty == null) {
/* 102 */       this.daty = Utilitaire.dateDuJourSql();
/*     */     } else {
/* 104 */       this.daty = daty;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 109 */     return this.daty;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\AnnulationUtilisateur.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */