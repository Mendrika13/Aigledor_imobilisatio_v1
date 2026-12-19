/*    */ package historique;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.io.Serializable;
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
/*    */ public class MapRoles
/*    */   extends ClassMAPTable
/*    */   implements Serializable
/*    */ {
/*    */   public String idrole;
/*    */   public String descrole;
/*    */   public int rang;
/*    */   
/*    */   public MapRoles() {
/* 24 */     setNomTable("roles");
/*    */   }
/*    */   
/*    */   public MapRoles(String descRole, String idRole) {
/* 28 */     this.descrole = descRole;
/* 29 */     this.idrole = idRole;
/* 30 */     setNomTable("roles");
/*    */   }
/*    */   
/*    */   public MapRoles(String descRole, String idRole, int rang) {
/* 34 */     this.descrole = descRole;
/* 35 */     this.idrole = idRole;
/* 36 */     setRang(rang);
/* 37 */     setNomTable("roles");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 44 */     return "idrole";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 51 */     return this.idrole;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getRang() {
/* 58 */     return this.rang;
/*    */   }
/*    */   
/*    */   public void setRang(int rang) {
/* 62 */     this.rang = rang;
/*    */   }
/*    */   
/*    */   public String getDescrole() {
/* 66 */     return this.descrole;
/*    */   }
/*    */   
/*    */   public void setDescrole(String descrole) {
/* 70 */     this.descrole = descrole;
/*    */   }
/*    */   
/*    */   public void setIdrole(String idrole) {
/* 74 */     this.idrole = idrole;
/*    */   }
/*    */   
/*    */   public String getIdrole() {
/* 78 */     return this.idrole;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\MapRoles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */