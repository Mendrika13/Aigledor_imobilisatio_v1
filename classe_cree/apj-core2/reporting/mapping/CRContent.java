/*     */ package reporting.mapping;
/*     */ 
/*     */ import bean.ClassMere;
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
/*     */ public class CRContent
/*     */   extends ClassMere
/*     */ {
/*     */   private String id;
/*     */   private String titre;
/*     */   private String paragraphe;
/*     */   private String mapping;
/*     */   private String vue;
/*     */   private int graphe;
/*     */   private int ordre;
/*     */   private String requeteSql;
/*     */   
/*     */   public CRContent() throws Exception {
/*  28 */     setNomTable("CRCONTENT");
/*  29 */     setNomClasseFille("reporting.mapping.CRContentFille");
/*  30 */     setLiaisonFille("idCrContent");
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  34 */     preparePk("CRC", "getseqCRContent");
/*  35 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  40 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  45 */     return "id";
/*     */   }
/*     */   
/*     */   public String getId() {
/*  49 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  53 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getTitre() {
/*  57 */     return this.titre;
/*     */   }
/*     */   
/*     */   public void setTitre(String titre) {
/*  61 */     this.titre = titre;
/*     */   }
/*     */   
/*     */   public String getParagraphe() {
/*  65 */     return this.paragraphe;
/*     */   }
/*     */   
/*     */   public void setParagraphe(String paragraphe) {
/*  69 */     this.paragraphe = paragraphe;
/*     */   }
/*     */   
/*     */   public String getMapping() {
/*  73 */     return this.mapping;
/*     */   }
/*     */   
/*     */   public void setMapping(String mapping) {
/*  77 */     this.mapping = mapping;
/*     */   }
/*     */   
/*     */   public String getVue() {
/*  81 */     return this.vue;
/*     */   }
/*     */   
/*     */   public void setVue(String vue) {
/*  85 */     this.vue = vue;
/*     */   }
/*     */   
/*     */   public int getGraphe() {
/*  89 */     return this.graphe;
/*     */   }
/*     */   
/*     */   public void setGraphe(int graphe) {
/*  93 */     this.graphe = graphe;
/*     */   }
/*     */   
/*     */   public int getOrdre() {
/*  97 */     return this.ordre;
/*     */   }
/*     */   
/*     */   public void setOrdre(int ordre) {
/* 101 */     this.ordre = ordre;
/*     */   }
/*     */   
/*     */   public String getRequeteSql() {
/* 105 */     return this.requeteSql;
/*     */   }
/*     */   
/*     */   public void setRequeteSql(String requeteSql) {
/* 109 */     this.requeteSql = requeteSql;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\CRContent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */