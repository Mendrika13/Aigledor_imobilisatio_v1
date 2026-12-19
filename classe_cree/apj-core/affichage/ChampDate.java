/*    */ package affichage;
/*    */ 
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChampDate
/*    */   extends Champ
/*    */ {
/* 13 */   private final String MODEUPDATE = "UPDATE";
/* 14 */   private String mode = "";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ChampDate() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ChampDate(String nom) {
/* 26 */     super(nom);
/*    */   }
/*    */   
/*    */   public ChampDate(String nom, String mode) {
/* 30 */     super(nom);
/* 31 */     this.mode = mode;
/*    */   }
/*    */   
/*    */   public void makeHtml() throws Exception {
/* 35 */     String temp = "";
/* 36 */     String val = getValeur();
/* 37 */     if (this.mode.compareToIgnoreCase("UPDATE") == 0) {
/* 38 */       val = Utilitaire.convertDatyFormtoRealDatyFormat(getValeur());
/* 39 */     } else if (getValeur() == null || getValeur().compareToIgnoreCase("") == 0) {
/* 40 */       val = Utilitaire.dateDuJour();
/*    */     } 
/* 42 */     if (!getVisible()) {
/*    */       
/* 44 */       temp = "<input data-type='date' name=" + getNom() + " type='hidden' class=" + getCss() + "  id=" + getNom() + " value='" + val + "' onmouseover=\"datepicker('" + getNom() + "')\" " + getAutre() + ">";
/*    */     
/*    */     }
/* 47 */     else if (getIsDateHeure()) {
/* 48 */       temp = "<input data-type='date' name=" + getNom() + " type='datetime-local' class='" + getCss() + "'  id=" + getNom() + " value='" + val + "'  " + getAutre() + ">";
/*    */     } else {
/* 50 */       temp = "<input data-type='date' name=" + getNom() + " type=" + getType() + " class='" + getCss() + " datepicker'  id=" + getNom() + " value='" + val + "'  " + getAutre() + ">";
/*    */     } 
/*    */     
/* 53 */     setHtml(temp);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChampDate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */