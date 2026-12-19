/*    */ package chatbot.templates;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ 
/*    */ public class Client extends ClassMAPTable {
/*    */   String id;
/*    */   
/*    */   public Client() {
/*  9 */     setNomTable("client");
/*    */   } String nom; int age; public String getTuppleID() {
/* 11 */     return this.id;
/*    */   } public String getAttributIDName() {
/* 13 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\templates\Client.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */