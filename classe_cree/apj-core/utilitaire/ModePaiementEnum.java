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
/*    */ public enum ModePaiementEnum
/*    */ {
/* 13 */   CHEQUE("pay02", "Cheque"),
/* 14 */   ESPECE("pay01", "Espece");
/*    */   
/*    */   private final String id;
/*    */   private final String val;
/*    */   
/*    */   ModePaiementEnum(String id, String val) {
/* 20 */     this.id = id;
/* 21 */     this.val = val;
/*    */   }
/*    */   public String id() {
/* 24 */     return this.id;
/*    */   }
/*    */   public String val() {
/* 27 */     return this.val;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\ModePaiementEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */