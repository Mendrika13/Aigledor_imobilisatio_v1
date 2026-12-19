/*    */ package reporting.mapping;
/*    */ 
/*    */ import bean.ClassFille;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CRContentFille
/*    */   extends ClassFille
/*    */ {
/*    */   private String id;
/*    */   private String idCrContent;
/*    */   private String libEntete;
/*    */   private String libEnteteAfficher;
/*    */   private int colSomme;
/*    */   private int colDate;
/*    */   
/*    */   public CRContentFille() throws Exception {
/* 22 */     setNomTable("CRCONTENTFILLE");
/* 23 */     setNomClasseMere("reporting.mapping.CRContent");
/* 24 */     setLiaisonMere("idCrContent");
/*    */   }
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 28 */     preparePk("CRCF", "getseqCRContentFille");
/* 29 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 34 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 39 */     return "id";
/*    */   }
/*    */   
/*    */   public String getId() {
/* 43 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 47 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getIdCrContent() {
/* 51 */     return this.idCrContent;
/*    */   }
/*    */   
/*    */   public void setIdCrContent(String idCrContent) {
/* 55 */     this.idCrContent = idCrContent;
/*    */   }
/*    */   
/*    */   public String getLibEntete() {
/* 59 */     return this.libEntete;
/*    */   }
/*    */   
/*    */   public void setLibEntete(String libEntete) {
/* 63 */     this.libEntete = libEntete;
/*    */   }
/*    */   
/*    */   public String getLibEnteteAfficher() {
/* 67 */     return this.libEnteteAfficher;
/*    */   }
/*    */   
/*    */   public void setLibEnteteAfficher(String libEnteteAfficher) {
/* 71 */     this.libEnteteAfficher = libEnteteAfficher;
/*    */   }
/*    */   
/*    */   public int getColSomme() {
/* 75 */     return this.colSomme;
/*    */   }
/*    */   
/*    */   public void setColSomme(int colSomme) {
/* 79 */     this.colSomme = colSomme;
/*    */   }
/*    */   
/*    */   public int getColDate() {
/* 83 */     return this.colDate;
/*    */   }
/*    */   
/*    */   public void setColDate(int colDate) {
/* 87 */     this.colDate = colDate;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\CRContentFille.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */