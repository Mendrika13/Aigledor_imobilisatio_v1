/*    */ package chatbot.templates;
/*    */ 
/*    */ import bean.ClassEtat;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExempleEtat
/*    */   extends ClassEtat
/*    */ {
/*    */   String id;
/*    */   String var1;
/*    */   String var2;
/*    */   
/*    */   public ExempleEtat() {
/* 16 */     setNomTable("exemple_etat");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 22 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 28 */     return "id";
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 33 */     preparePk("ET", "getSeqExempleEtat");
/* 34 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getId() {
/* 40 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 44 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getVar1() {
/* 48 */     return this.var1;
/*    */   }
/*    */   
/*    */   public void setVar1(String var1) {
/* 52 */     this.var1 = var1;
/*    */   }
/*    */   
/*    */   public String getVar2() {
/* 56 */     return this.var2;
/*    */   }
/*    */   
/*    */   public void setVar2(String var2) {
/* 60 */     this.var2 = var2;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\templates\ExempleEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */