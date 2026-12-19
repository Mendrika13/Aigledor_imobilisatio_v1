/*    */ package utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum TypeAPayerEnum
/*    */ {
/* 13 */   ECOLAGE("TAP1", 1610000.0D),
/* 14 */   INSCRIPTION("TAP2", 145000.0D),
/* 15 */   ASSURANCE("TAP3", 20000.0D);
/*    */   private final String id;
/*    */   private final double montant;
/*    */   
/*    */   TypeAPayerEnum(String id, double montant) {
/* 20 */     this.id = id;
/* 21 */     this.montant = montant;
/*    */   }
/*    */   public String id() {
/* 24 */     return this.id;
/*    */   }
/*    */   public double montant() {
/* 27 */     return this.montant;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\TypeAPayerEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */