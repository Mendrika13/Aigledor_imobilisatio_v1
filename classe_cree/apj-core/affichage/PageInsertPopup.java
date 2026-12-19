/*    */ package affichage;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import user.UserEJB;
/*    */ 
/*    */ public class PageInsertPopup
/*    */   extends PageInsert {
/*    */   protected String champReturn;
/*    */   protected String champUrl;
/*    */   
/*    */   public String getChampReturn() {
/* 13 */     return this.champReturn;
/*    */   }
/*    */   public void setChampReturn(String champReturn) {
/* 16 */     this.champReturn = champReturn;
/*    */   }
/*    */   public String getChampUrl() {
/* 19 */     return this.champUrl;
/*    */   }
/*    */   public void setChampUrl(String champUrl) {
/* 22 */     this.champUrl = champUrl;
/*    */   }
/*    */   
/*    */   public PageInsertPopup(ClassMAPTable o, HttpServletRequest req, UserEJB u) throws Exception {
/* 26 */     super(o, req, u);
/*    */   }
/*    */ 
/*    */   
/*    */   public void makeFormulaire() throws Exception {
/* 31 */     super.makeFormulaire();
/* 32 */     setChampReturn(getReq().getParameter("champReturn"));
/* 33 */     setChampUrl(getReq().getParameter("champUrl"));
/*    */   }
/*    */   
/*    */   public String getHtmlAddOnPopup() {
/* 37 */     String rep = "";
/* 38 */     rep = rep + "<input type=\"hidden\" name=\"champReturn\" value=\"" + this.champReturn + "\" />";
/* 39 */     rep = rep + "<input type=\"hidden\" name=\"champUrl\" value=\"" + this.champUrl + "\" />";
/* 40 */     rep = rep + "<input type=\"hidden\" name=\"rajoutLien\" value=\"champReturn-champUrl" + getRajoutLienAPartirChampUrl() + "\" />";
/* 41 */     return rep;
/*    */   }
/*    */   
/*    */   private String getRajoutLienAPartirChampUrl() {
/* 45 */     String[] champs = this.champUrl.split(";");
/* 46 */     if (champs[0].compareToIgnoreCase(champs[1]) != 0) {
/* 47 */       return "-" + champs[1];
/*    */     }
/* 49 */     return "";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageInsertPopup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */