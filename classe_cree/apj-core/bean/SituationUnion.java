/*    */ package bean;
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
/*    */ public class SituationUnion
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private double montant;
/*    */   private double montantMap;
/*    */   private int nombreMap;
/*    */   
/*    */   public String getAttributIDName() {
/* 21 */     return "id";
/*    */   }
/*    */   public String getTuppleID() {
/* 24 */     return this.id;
/*    */   }
/*    */   public void setId(String id) {
/* 27 */     this.id = id;
/*    */   }
/*    */   public String getId() {
/* 30 */     return this.id;
/*    */   }
/*    */   public void setMontant(double montant) {
/* 33 */     this.montant = montant;
/*    */   }
/*    */   public double getMontant() {
/* 36 */     return this.montant;
/*    */   }
/*    */   public void setMontantMap(double montantMap) {
/* 39 */     this.montantMap = montantMap;
/*    */   }
/*    */   public double getMontantMap() {
/* 42 */     return this.montantMap;
/*    */   }
/*    */   public void setNombreMap(int nombreMap) {
/* 45 */     this.nombreMap = nombreMap;
/*    */   }
/*    */   public int getNombreMap() {
/* 48 */     return this.nombreMap;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\SituationUnion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */