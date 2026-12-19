/*    */ package affichage;
/*    */ 
/*    */ public enum DashboardGraphType {
/*  4 */   BAR("bar"),
/*  5 */   STACKED_BAR("bar"),
/*  6 */   LINE("line"),
/*  7 */   PIE("pie"),
/*  8 */   DOUGHNUT("doughnut"),
/*  9 */   UNDEFINED(""),
/* 10 */   CARD("card"),
/* 11 */   KPI("kpi"),
/* 12 */   kpiComparatif("kpi-comparatif"),
/* 13 */   funnel("funnel"),
/* 14 */   barChart("bar-chart");
/*    */   
/*    */   private final String val;
/*    */   
/*    */   DashboardGraphType(String val) {
/* 19 */     this.val = val;
/*    */   }
/*    */   
/*    */   public String getVal() {
/* 23 */     return this.val;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardGraphType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */