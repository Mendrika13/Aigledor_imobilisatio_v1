/*    */ package affichage;
/*    */ 
/*    */ public enum DashboardPeriod {
/*  4 */   JOUR("jour", "Par jour"),
/*  5 */   SEMAINE("semaine", "Par semaine"),
/*  6 */   MOIS("mois", "Par mois"),
/*  7 */   ANNEE("annee", "Par ann&eacute;e");
/*    */   
/*    */   private final String value;
/*    */   private final String label;
/*    */   
/*    */   DashboardPeriod(String value, String label) {
/* 13 */     this.value = value;
/* 14 */     this.label = label;
/*    */   }
/*    */   
/*    */   public String getValue() {
/* 18 */     return this.value;
/*    */   }
/*    */   
/*    */   public String getLabel() {
/* 22 */     return this.label;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardPeriod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */