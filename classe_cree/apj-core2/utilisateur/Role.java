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
/*    */ public class Role
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String idrole;
/*    */   private String descrole;
/*    */   private int rang;
/*    */   
/*    */   public Role() {
/* 23 */     setNomTable("roles");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getIdrole() {
/* 30 */     return this.idrole;
/*    */   }
/*    */   
/*    */   public void setIdrole(String idrole) {
/* 34 */     this.idrole = idrole;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getDescrole() {
/* 41 */     return this.descrole;
/*    */   }
/*    */   
/*    */   public void setDescrole(String descrole) {
/* 45 */     this.descrole = descrole;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getRang() {
/* 52 */     return this.rang;
/*    */   }
/*    */   
/*    */   public void setRang(int rang) {
/* 56 */     this.rang = rang;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 62 */     setNomTable("roles");
/* 63 */     preparePk("ROL", "getSeqRoles");
/* 64 */     setIdrole(makePK(c));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 69 */     return getIdrole();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 74 */     return "idrole";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\Role.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */