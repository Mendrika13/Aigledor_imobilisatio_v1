/*     */ package reporting;
/*     */ 
/*     */ import bean.ClassEtat;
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
/*     */ public class ServeurPDF
/*     */   extends ClassEtat
/*     */ {
/*     */   private String id;
/*     */   private String nom_objet;
/*     */   private String idobjet;
/*     */   private String remarque;
/*     */   
/*     */   public ServeurPDF() {
/*  25 */     setNomTable("SERVEUR_PDF_CNAPS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServeurPDF(String id, String nom_objet, String idobjet) {
/*  35 */     setId(id);
/*  36 */     setNom_objet(nom_objet);
/*  37 */     setIdobjet(idobjet);
/*  38 */     setNomTable("SERVEUR_PDF_CNAPS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServeurPDF(String nom_objet, String idobjet) {
/*  47 */     setNom_objet(nom_objet);
/*  48 */     setIdobjet(idobjet);
/*  49 */     setNomTable("SERVEUR_PDF_CNAPS");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServeurPDF(String id, String nom_objet, String idobjet, String remarque) {
/*  60 */     setId(id);
/*  61 */     setNom_objet(nom_objet);
/*  62 */     setIdobjet(idobjet);
/*  63 */     setRemarque(remarque);
/*  64 */     setNomTable("SERVEUR_PDF_CNAPS");
/*     */   }
/*     */   public String getId() {
/*  67 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  71 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNom_objet() {
/*  79 */     return this.nom_objet;
/*     */   }
/*     */   
/*     */   public void setNom_objet(String nom_objet) {
/*  83 */     this.nom_objet = nom_objet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdobjet() {
/*  91 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) {
/*  95 */     this.idobjet = idobjet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRemarque() {
/* 103 */     return this.remarque;
/*     */   }
/*     */   
/*     */   public void setRemarque(String remarque) {
/* 107 */     this.remarque = remarque;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 112 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 117 */     return "id";
/*     */   }
/*     */   public void construirePK(Connection c) throws Exception {
/* 120 */     preparePk("PEX", "getSeqServeurPdfCnaps");
/* 121 */     setId(makePK(c));
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\ServeurPDF.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */