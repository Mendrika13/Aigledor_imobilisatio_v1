/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UploadPj
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String libelle;
/*     */   private String chemin;
/*     */   private String mere;
/*     */   
/*     */   public UploadPj(String nomTable, String nomProcedure, String suff, String libelle, String chemin, String mere) {
/*  32 */     setNomTable(nomTable);
/*  33 */     setNomProcedureSequence(nomProcedure);
/*  34 */     setIndicePk(suff);
/*  35 */     setLibelle(libelle);
/*  36 */     setChemin(chemin);
/*  37 */     setMere(mere);
/*     */   }
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  42 */     preparePk(getINDICE_PK(), getNomProcedureSequence());
/*  43 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UploadPj(String nt) {
/*  51 */     setNomTable(nt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UploadPj() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  62 */     return "id";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  67 */     return this.id;
/*     */   }
/*     */   
/*     */   public String getChemin() {
/*  71 */     return this.chemin;
/*     */   }
/*     */   
/*     */   public void setChemin(String chemin) {
/*  75 */     this.chemin = chemin;
/*     */   }
/*     */   
/*     */   public String getMere() {
/*  79 */     return this.mere;
/*     */   }
/*     */   
/*     */   public void setMere(String mere) {
/*  83 */     this.mere = mere;
/*     */   }
/*     */   
/*     */   public void setLibelle(String libelle) {
/*  87 */     if (libelle == null) {
/*  88 */       this.libelle = "-";
/*     */     } else {
/*  90 */       this.libelle = libelle;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getLibelle() {
/*  95 */     return this.libelle;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  99 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getId() {
/* 103 */     return this.id;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\UploadPj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */