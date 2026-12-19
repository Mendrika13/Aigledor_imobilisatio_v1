/*     */ package historique;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ParamCrypt
/*     */   extends ClassMAPTable
/*     */ {
/*     */   public String id;
/*     */   public int niveau;
/*     */   public int croissante;
/*     */   public String idUtilisateur;
/*     */   
/*     */   public ParamCrypt() {
/*  27 */     setNomTable("ParamCrypt");
/*     */   }
/*     */   public ParamCrypt(String id, int niveau, int croissante, String idUtilisateur) {
/*  30 */     this.id = id;
/*  31 */     this.niveau = niveau;
/*  32 */     this.croissante = croissante;
/*  33 */     this.idUtilisateur = idUtilisateur;
/*  34 */     setNomTable("ParamCrypt");
/*     */   }
/*     */   
/*     */   public ParamCrypt(int niveau, int croissante, String idUtilisateur) {
/*  38 */     this.niveau = niveau;
/*  39 */     this.croissante = croissante;
/*  40 */     this.idUtilisateur = idUtilisateur;
/*     */     
/*  42 */     setNomTable("ParamCrypt");
/*  43 */     setIndicePk("CRY");
/*  44 */     setNomProcedureSequence("getseqParamCrypt");
/*  45 */     setId(makePK());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  51 */     return "id";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  57 */     return String.valueOf(this.id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCroissante() {
/*  65 */     return this.croissante;
/*     */   }
/*     */   
/*     */   public void setCroissante(int croissante) {
/*  69 */     this.croissante = croissante;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  76 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  80 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdUtilisateur() {
/*  87 */     return this.idUtilisateur;
/*     */   }
/*     */   
/*     */   public void setIdUtilisateur(String idUtilisateur) {
/*  91 */     this.idUtilisateur = idUtilisateur;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNiveau() {
/*  98 */     return this.niveau;
/*     */   }
/*     */   
/*     */   public void setNiveau(int niveau) {
/* 102 */     this.niveau = niveau;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\ParamCrypt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */