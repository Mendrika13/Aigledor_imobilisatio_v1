/*     */ package utilisateur;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RestrictionLibelle
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String idrole;
/*     */   private String tablename;
/*     */   private String ajout;
/*     */   private String modif;
/*     */   private String suppr;
/*     */   private String read;
/*     */   private String idaction;
/*     */   private String iddirection;
/*     */   
/*     */   public RestrictionLibelle(String idrole, String tablename, String ajout, String modif, String suppr, String read, String idaction, String iddirection) {
/*  22 */     setIdrole(idrole);
/*  23 */     setTablename(tablename);
/*  24 */     setAjout(ajout);
/*  25 */     setModif(modif);
/*  26 */     setSuppr(suppr);
/*  27 */     setRead(read);
/*  28 */     setIdaction(idaction);
/*  29 */     setIddirection(iddirection);
/*  30 */     setNomTable("RESTRICTION_LIBELLE");
/*     */   }
/*     */   
/*     */   public String getIddirection() {
/*  34 */     return this.iddirection;
/*     */   }
/*     */   
/*     */   public void setIddirection(String iddirection) {
/*  38 */     this.iddirection = iddirection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RestrictionLibelle() {
/*  44 */     setNomTable("RESTRICTION_LIBELLE");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdrole() {
/*  51 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/*  55 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTablename() {
/*  62 */     return this.tablename;
/*     */   }
/*     */   
/*     */   public void setTablename(String tablename) {
/*  66 */     this.tablename = tablename;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAjout() {
/*  73 */     return this.ajout;
/*     */   }
/*     */   
/*     */   public void setAjout(String ajout) {
/*  77 */     this.ajout = ajout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getModif() {
/*  84 */     return this.modif;
/*     */   }
/*     */   
/*     */   public void setModif(String modif) {
/*  88 */     this.modif = modif;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSuppr() {
/*  95 */     return this.suppr;
/*     */   }
/*     */   
/*     */   public void setSuppr(String suppr) {
/*  99 */     this.suppr = suppr;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRead() {
/* 106 */     return this.read;
/*     */   }
/*     */   
/*     */   public void setRead(String read) {
/* 110 */     this.read = read;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 115 */     return getIdrole();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 120 */     return "idrole";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdaction() {
/* 127 */     return this.idaction;
/*     */   }
/*     */   
/*     */   public void setIdaction(String idaction) {
/* 131 */     this.idaction = idaction;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\RestrictionLibelle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */