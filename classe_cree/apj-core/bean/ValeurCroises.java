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
/*    */ public class ValeurCroises
/*    */ {
/*    */   double valeur;
/*    */   String lien;
/*    */   double[] listeVal;
/*    */   
/*    */   public double[] getListeVal() {
/* 18 */     return this.listeVal;
/*    */   }
/*    */   
/*    */   public void setListeVal(double[] listeVal) {
/* 22 */     this.listeVal = listeVal;
/*    */   }
/*    */   public double getValeur() {
/* 25 */     return this.valeur;
/*    */   }
/*    */   
/*    */   public void setValeur(double valeur) {
/* 29 */     this.valeur = valeur;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getLien() {
/* 34 */     return this.lien;
/*    */   }
/*    */   
/*    */   public void setLien(String lien) {
/* 38 */     this.lien = lien;
/*    */   }
/*    */   
/*    */   public ValeurCroises(double val, String lie) {
/* 42 */     setValeur(val);
/* 43 */     setLien(lie);
/*    */   }
/*    */   
/*    */   public ValeurCroises(double[] val, String lie) {
/* 47 */     setListeVal(val);
/* 48 */     if (val.length >= 1) setValeur(val[0]); 
/* 49 */     setLien(lie);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ValeurCroises.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */