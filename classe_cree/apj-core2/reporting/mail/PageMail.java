/*    */ package reporting.mail;
/*    */ 
/*    */ import bean.CGenUtil;
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Date;
/*    */ import reporting.mapping.CRContent;
/*    */ import reporting.utilitaire.UtilitaireCR;
/*    */ import utilitaire.UtilDB;
/*    */ 
/*    */ public class PageMail
/*    */ {
/*    */   private String Objet;
/*    */   
/*    */   public String getObjet() {
/* 16 */     return this.Objet;
/*    */   }
/*    */   
/*    */   public void setObjet(String objet) {
/* 20 */     this.Objet = objet;
/*    */   }
/*    */ 
/*    */   
/*    */   public MailContent[] allMailContent(Connection c) throws Exception {
/* 25 */     if (c == null) {
/* 26 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 29 */     CRContent crContent = new CRContent();
/* 30 */     CRContent[] crContents = (CRContent[])CGenUtil.rechercher((ClassMAPTable)crContent, null, null, c, " order by ordre asc");
/*    */     
/* 32 */     MailContent[] mailContents = new MailContent[crContents.length];
/* 33 */     for (int i = 0; i < crContents.length; i++) {
/* 34 */       mailContents[i] = MailContent.transformerCRtoMail(crContents[i], c);
/*    */     }
/*    */     
/* 37 */     return mailContents;
/*    */   }
/*    */ 
/*    */   
/*    */   public String genererPageMail(int nature, Date daty, Connection c) throws Exception {
/* 42 */     if (c == null) {
/* 43 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 46 */     MailContent[] mailContents = allMailContent(c);
/*    */     
/* 48 */     String page = genererPageMail(mailContents, nature, daty, c);
/*    */     
/* 50 */     return page;
/*    */   }
/*    */ 
/*    */   
/*    */   public String genererPageMail(MailContent[] mailContents, int nature, Date daty, Connection c) throws Exception {
/* 55 */     if (c == null) {
/* 56 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 59 */     String page = UtilitaireCR.pageEntete();
/*    */     
/* 61 */     for (int i = 0; i < mailContents.length; i++) {
/* 62 */       page = page + mailContents[i].genererMailContent(nature, daty, c);
/*    */     }
/*    */     
/* 65 */     page = page + UtilitaireCR.basPage();
/* 66 */     return page;
/*    */   }
/*    */   
/*    */   public String genererPageMailAWhere(MailContent[] mailContents, Connection c, String aWhere) throws Exception {
/* 70 */     if (c == null) {
/* 71 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 74 */     String page = UtilitaireCR.pageEntete();
/*    */     
/* 76 */     for (int i = 0; i < mailContents.length; i++) {
/* 77 */       page = page + mailContents[i].genererMailContent(c, aWhere);
/*    */     }
/*    */     
/* 80 */     page = page + UtilitaireCR.basPage();
/* 81 */     return page;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\PageMail.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */