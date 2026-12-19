/*    */ package affichage;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PageConsulteLien
/*    */ {
/*    */   private String lien;
/*    */   private String queryString;
/*    */   
/*    */   public PageConsulteLien() {}
/*    */   
/*    */   public PageConsulteLien(String lien, String queryString) {
/* 22 */     setLien(lien);
/* 23 */     setQueryString(queryString);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getLien() {
/* 31 */     return this.lien;
/*    */   }
/*    */   
/*    */   public void setLien(String lien) {
/* 35 */     this.lien = lien;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getQueryString() {
/* 42 */     return this.queryString;
/*    */   }
/*    */   
/*    */   public void setQueryString(String queryString) {
/* 46 */     this.queryString = queryString;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageConsulteLien.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */