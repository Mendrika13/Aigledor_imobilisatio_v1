/*    */ package affichage;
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
/*    */ 
/*    */ public class DashboardKpiData
/*    */ {
/*    */   private String titre;
/*    */   private String valeur;
/*    */   private String variation;
/*    */   private String standard;
/*    */   
/*    */   public enum Tendance
/*    */   {
/* 22 */     hausse, baisse, stable;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 28 */   private String libelleStandard = "Standard";
/* 29 */   private Tendance tendance = Tendance.stable;
/*    */   private boolean alerte;
/*    */   private boolean principal;
/*    */   
/*    */   public DashboardKpiData(String titre, String valeur, String variation, String standard) {
/* 34 */     this.titre = titre;
/* 35 */     this.valeur = valeur;
/* 36 */     this.variation = variation;
/* 37 */     this.standard = standard;
/*    */   }
/*    */   
/* 40 */   public String getTitre() { return this.titre; }
/* 41 */   public void setTitre(String titre) { this.titre = titre; }
/* 42 */   public String getValeur() { return this.valeur; }
/* 43 */   public void setValeur(String valeur) { this.valeur = valeur; }
/* 44 */   public String getVariation() { return this.variation; }
/* 45 */   public void setVariation(String variation) { this.variation = variation; }
/* 46 */   public String getStandard() { return this.standard; }
/* 47 */   public void setStandard(String standard) { this.standard = standard; }
/* 48 */   public String getLibelleStandard() { return this.libelleStandard; }
/* 49 */   public void setLibelleStandard(String libelleStandard) { this.libelleStandard = libelleStandard; }
/* 50 */   public Tendance getTendance() { return this.tendance; }
/* 51 */   public void setTendance(Tendance tendance) { this.tendance = (tendance == null) ? Tendance.stable : tendance; }
/* 52 */   public boolean isAlerte() { return this.alerte; }
/* 53 */   public void setAlerte(boolean alerte) { this.alerte = alerte; }
/* 54 */   public boolean isPrincipal() { return this.principal; } public void setPrincipal(boolean principal) {
/* 55 */     this.principal = principal;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardKpiData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */