/*    */ package bean;
/*    */ 
/*    */ import utilitaire.ConstanteEtat;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class FicheAnneeEtat
/*    */   extends ClassUser
/*    */ {
/* 16 */   int etat = 1;
/*    */   int annee;
/*    */   
/*    */   public int getAnnee() {
/* 20 */     return this.annee;
/*    */   }
/*    */   
/*    */   public void setAnnee(int annee) {
/* 24 */     this.annee = annee;
/*    */   }
/*    */   
/*    */   public int getEtat() {
/* 28 */     return this.etat;
/*    */   }
/*    */   
/*    */   public void setEtat(int etat) {
/* 32 */     this.etat = etat;
/*    */   }
/*    */   
/*    */   public String getEtatText(int value) {
/* 36 */     return chaineEtat(value);
/*    */   }
/*    */   
/*    */   public String chaineEtat(int value) {
/* 40 */     if (value == ConstanteEtat.getEtatCreer()) {
/* 41 */       return "<b style='color:lightskyblue'>CR&Eacute;&Eacute;(E)</b>";
/*    */     }
/* 43 */     if (value == ConstanteEtat.getEtatValider()) {
/* 44 */       return "<b style='color:green'>VIS&Eacute;(E)</b>";
/*    */     }
/* 46 */     if (value == ConstanteEtat.getEtatAnnuler()) {
/* 47 */       return "<b style='color:orange'>ANNUL&Eacute;(E)</b>";
/*    */     }
/* 49 */     if (value == ConstanteEtat.getEtatCloture()) {
/* 50 */       return "<b style='color:orange'>CLOTUR&Eacute;(E)</b>";
/*    */     }
/* 52 */     if (value == ConstanteEtat.getConstanteEtatFinaliser()) {
/* 53 */       return "<b style='color:orange'>CR&Eacute;&Eacute;(E)</b>";
/*    */     }
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\FicheAnneeEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */