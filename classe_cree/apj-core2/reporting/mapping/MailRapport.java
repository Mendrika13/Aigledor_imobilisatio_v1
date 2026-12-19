/*    */ package reporting.mapping;
/*    */ 
/*    */ import bean.TypeObjet;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class MailRapport
/*    */   extends TypeObjet
/*    */ {
/*    */   public MailRapport() {
/* 10 */     setNomTable("MAILRAPPORT");
/*    */   }
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 14 */     preparePk("MR", "getseqMailRapport");
/* 15 */     setId(makePK(c));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\MailRapport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */