/*    */ package reporting.mail;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ import java.sql.Date;
/*    */ import reporting.utilitaire.UtilitaireCR;
/*    */ import utilitaire.UtilDB;
/*    */ 
/*    */ 
/*    */ public class PageMailGroupe
/*    */ {
/*    */   public String genererPageMailGroupe(MailContentGroupe[] mailContentGroupes, int nature, Date daty, Connection c) throws Exception {
/* 12 */     if (c == null) {
/* 13 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 16 */     StringBuilder sb = new StringBuilder();
/* 17 */     sb.append(UtilitaireCR.pageGroupeEntete());
/* 18 */     for (int i = 0; i < mailContentGroupes.length; i++) {
/* 19 */       sb.append(mailContentGroupes[i].genererMailContentGroupe(nature, daty, c));
/*    */     }
/* 21 */     sb.append(UtilitaireCR.basPage());
/* 22 */     return sb.toString();
/*    */   }
/*    */   
/*    */   public String genererPageMailGroupeAWhere(MailContentGroupe[] mailContentGroupes, Connection c, String aWhere) throws Exception {
/* 26 */     if (c == null) {
/* 27 */       c = (new UtilDB()).GetConn();
/*    */     }
/*    */     
/* 30 */     StringBuilder sb = new StringBuilder();
/* 31 */     sb.append(UtilitaireCR.pageGroupeEntete());
/* 32 */     for (int i = 0; i < mailContentGroupes.length; i++) {
/* 33 */       sb.append(mailContentGroupes[i].genererMailContentGroupeAWhere(c, aWhere));
/*    */     }
/* 35 */     sb.append(UtilitaireCR.basPage());
/* 36 */     return sb.toString();
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\PageMailGroupe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */