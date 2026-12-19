/*    */ package chatbot.templates;
/*    */ 
/*    */ import bean.ClassFille;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ 
/*    */ public class ExempleFille
/*    */   extends ClassFille
/*    */ {
/*    */   String id;
/*    */   String idMere;
/*    */   String var2;
/*    */   
/*    */   public ExempleFille() {
/* 15 */     setNomTable("exemple_fille");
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
/*    */   public String getNomClasseMere() {
/* 34 */     return "chatbot.templates.ExempleMere";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getLiaisonMere() {
/* 40 */     return "idMere";
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 45 */     preparePk("EF", "getSeqExempleFille");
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
/*    */   public String getIdMere() {
/* 60 */     return this.idMere;
/*    */   }
/*    */   
/*    */   public void setIdMere(String idMere) {
/* 64 */     this.idMere = idMere;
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


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\templates\ExempleFille.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */