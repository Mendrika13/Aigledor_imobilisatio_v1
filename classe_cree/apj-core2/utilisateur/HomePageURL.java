/*    */ package utilisateur;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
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
/*    */ public class HomePageURL
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String codeservice;
/*    */   private String urlpage;
/*    */   private String idrole;
/*    */   private String codedir;
/*    */   
/*    */   public HomePageURL() {
/* 26 */     setNomTable("USERHOMEPAGE");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getId() {
/* 33 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 37 */     this.id = id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCodeservice() {
/* 44 */     return this.codeservice;
/*    */   }
/*    */   
/*    */   public void setCodeservice(String codeservice) {
/* 48 */     this.codeservice = codeservice;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getUrlpage() {
/* 55 */     return this.urlpage;
/*    */   }
/*    */   
/*    */   public void setUrlpage(String urlpage) {
/* 59 */     this.urlpage = urlpage;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getIdrole() {
/* 66 */     return this.idrole;
/*    */   }
/*    */   
/*    */   public void setIdrole(String idrole) {
/* 70 */     this.idrole = idrole;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getCodedir() {
/* 77 */     return this.codedir;
/*    */   }
/*    */   
/*    */   public void setCodedir(String codedir) {
/* 81 */     this.codedir = codedir;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 86 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 91 */     return "id";
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 96 */     preparePk("UHP", "getSeqHomePageURL");
/* 97 */     setId(makePK(c));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\HomePageURL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */