/*    */ package affichage;
/*    */ 
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ import utilitaire.Utilitaire;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChampCalcul
/*    */   extends Champ
/*    */ {
/*    */   public ChampCalcul() {}
/*    */   
/*    */   public ChampCalcul(String nom) {
/* 29 */     super(nom);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void makeHtml() throws Exception {
/* 36 */     String temp = "";
/* 37 */     if (!getVisible()) {
/*    */       
/* 39 */       temp = "<input data-type='nombre' name=" + getNom() + " type='hidden' class=" + getCss() + "  id=" + getNom() + " value='" + Utilitaire.doubleWithoutExponential(Utilitaire.stringToDouble(getValeur()), getFormulaire().getObjet().getNombreApresVirgule()) + "' onblur=\"calculer('" + getNom() + "')\" " + getAutre() + ">";
/*    */     } else {
/*    */       
/* 42 */       String nb = "";
/* 43 */       Pattern pattern = Pattern.compile(".*_(\\d+)$");
/* 44 */       Matcher matcher = pattern.matcher(getNom());
/* 45 */       if (matcher.matches()) {
/* 46 */         String number = matcher.group(1);
/* 47 */         nb = number;
/*    */       } 
/* 49 */       String valeurFormatee = "";
/*    */       try {
/* 51 */         double valeurDouble = Utilitaire.stringToDouble(getValeur());
/* 52 */         if (valeurDouble != 0.0D) {
/* 53 */           boolean estEntier = (valeurDouble % 1.0D == 0.0D);
/* 54 */           if (estEntier) {
/* 55 */             long valeurLong = (long)valeurDouble;
/* 56 */             valeurFormatee = Utilitaire.formaterAr(valeurLong);
/*    */           } else {
/* 58 */             valeurFormatee = Utilitaire.formaterAr(valeurDouble);
/*    */           } 
/*    */         } else {
/* 61 */           valeurFormatee = "0";
/*    */         } 
/* 63 */       } catch (Exception e) {
/* 64 */         valeurFormatee = Utilitaire.doubleWithoutExponential(Utilitaire.stringToDouble(getValeur()));
/*    */       } 
/* 66 */       temp = "<input data-type='nombre' name=" + getNom() + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value='" + valeurFormatee + "' onblur=\"calculer('" + getNom() + "'); formaterAvecSeparateurMillier(this);\" oninput=\"formaterAvecSeparateurMillier(this); if(this.value !== '') { synchro(this,checkbox" + nb + ".id) }\"" + getAutre() + ">";
/*    */     } 
/*    */     
/* 69 */     setHtml(temp);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChampCalcul.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */