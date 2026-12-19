/*    */ package configuration;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Parametre
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String idrole;
/*    */   private double valeurpourc;
/*    */   
/*    */   public String getId() {
/* 15 */     return this.id;
/*    */   }
/*    */   
/*    */   public Parametre(String id, String idrole, double valeurpourc) {
/* 19 */     setNomTable("parametre");
/* 20 */     setId(id);
/* 21 */     setIdrole(idrole);
/* 22 */     setValeurpourc(valeurpourc);
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 26 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getIdrole() {
/* 30 */     return this.idrole;
/*    */   }
/*    */   
/*    */   public void setIdrole(String idrole) {
/* 34 */     this.idrole = idrole;
/*    */   }
/*    */   
/*    */   public double getValeurpourc() {
/* 38 */     return this.valeurpourc;
/*    */   }
/*    */   
/*    */   public void setValeurpourc(double valeurpourc) {
/* 42 */     this.valeurpourc = valeurpourc;
/*    */   }
/*    */   
/*    */   public Parametre() {
/* 46 */     setNomTable("parametre");
/*    */   }
/*    */   
/*    */   public String getAttributIDName() {
/* 50 */     return "id";
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 54 */     return this.id;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\configuration\Parametre.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */