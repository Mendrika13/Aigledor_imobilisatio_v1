/*    */ package chatbot.templates;
/*    */ 
/*    */ import bean.ClassMere;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ public class ExempleMere
/*    */   extends ClassMere
/*    */ {
/*    */   String id;
/*    */   String var1;
/*    */   String var2;
/*    */   
/*    */   public ExempleMere() {
/* 15 */     setNomTable("exemple_mere");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 21 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 27 */     return "id";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNomClasseFille() {
/* 34 */     return "chatbot.templates.ExempleFille";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getLiaisonFille() {
/* 40 */     return "idMere";
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 45 */     preparePk("EM", "getSeqExempleMere");
/* 46 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getId() {
/* 52 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 56 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getVar1() {
/* 60 */     return this.var1;
/*    */   }
/*    */   
/*    */   public void setVar1(String var1) {
/* 64 */     this.var1 = var1;
/*    */   }
/*    */   
/*    */   public String getVar2() {
/* 68 */     return this.var2;
/*    */   }
/*    */   
/*    */   public void setVar2(String var2) {
/* 72 */     this.var2 = var2;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\templates\ExempleMere.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */