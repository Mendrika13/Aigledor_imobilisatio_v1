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
/*    */ 
/*    */ public class Action
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String val;
/*    */   private String desce;
/*    */   
/*    */   public String getId() {
/* 25 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 29 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getVal() {
/* 33 */     return this.val;
/*    */   }
/*    */   
/*    */   public void setVal(String val) {
/* 37 */     this.val = val;
/*    */   }
/*    */   
/*    */   public String getDesce() {
/* 41 */     return this.desce;
/*    */   }
/*    */   
/*    */   public void setDesce(String desce) {
/* 45 */     this.desce = desce;
/*    */   }
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 49 */     setNomTable("action");
/* 50 */     preparePk("ACT", "SEQ_ACT");
/* 51 */     setId(makePK(c));
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 55 */     return getId();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 60 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\Action.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */