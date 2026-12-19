/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import user.UserEJB;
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
/*     */ public class AnalyseLien
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String page;
/*     */   private int idUtilisateur;
/*     */   private String titre;
/*     */   private String lien;
/*     */   
/*     */   public AnalyseLien() {
/*  31 */     setNomTable("analyselien");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  37 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(String id) {
/*  44 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPage() {
/*  51 */     return this.page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPage(String page) {
/*  58 */     this.page = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIdUtilisateur() {
/*  65 */     return this.idUtilisateur;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIdUtilisateur(int idUtilisateur) {
/*  72 */     this.idUtilisateur = idUtilisateur;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTitre() {
/*  79 */     return this.titre;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTitre(String titre) throws Exception {
/*  87 */     if (getMode().compareTo("modif") == 0 && (
/*  88 */       titre.isEmpty() || titre == null)) {
/*  89 */       throw new Exception("Titre ne peut etre null");
/*     */     }
/*  91 */     this.titre = titre;
/*     */   }
/*     */ 
/*     */   
/*     */   public void controler(UserEJB user) throws Exception {
/*  96 */     if (getIdUtilisateur() != user.getUser().getRefuser())
/*     */     {
/*  98 */       throw new Exception("Utilisateur non valide");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLien() {
/* 105 */     return this.lien;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLien(String lien) {
/* 112 */     this.lien = lien;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 117 */     return getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 122 */     return "id";
/*     */   }
/*     */   public void construirePK(Connection c) throws Exception {
/* 125 */     preparePk("AL", "getseqanalyselien");
/* 126 */     setId(makePK(c));
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\AnalyseLien.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */