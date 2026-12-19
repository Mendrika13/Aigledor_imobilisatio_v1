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
/*    */ public enum CaisseEnum
/*    */ {
/* 13 */   CAISSEITU("CE000541", "Caisse ITU"),
/* 14 */   EFFETARECEVOIR("CE000112", "EffetARecevoir");
/*    */   
/*    */   private final String idcaisse;
/*    */   private final String desccaisse;
/*    */   
/*    */   CaisseEnum(String idcaisse, String desccaisse) {
/* 20 */     this.idcaisse = idcaisse;
/* 21 */     this.desccaisse = desccaisse;
/*    */   }
/*    */   public String idcaisse() {
/* 24 */     return this.idcaisse;
/*    */   }
/*    */   public String desccaisse() {
/* 27 */     return this.desccaisse;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\CaisseEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */