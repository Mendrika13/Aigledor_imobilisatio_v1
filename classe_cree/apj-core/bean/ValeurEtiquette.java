/*    */ package bean;
/*    */ 
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ValeurEtiquette
/*    */ {
/*    */   String valeur;
/*    */   String lien;
/* 15 */   String type = "valeur";
/* 16 */   String align = "right";
/*    */   
/*    */   public String getAlign() {
/* 19 */     return this.align;
/*    */   }
/*    */   
/*    */   public void setAlign(String align) {
/* 23 */     this.align = align;
/*    */   }
/*    */   
/*    */   public String getType() {
/* 27 */     return this.type;
/*    */   }
/*    */   
/*    */   public void setType(String type) {
/* 31 */     this.type = type;
/*    */   }
/*    */   
/*    */   public String getValeur() {
/* 35 */     return this.valeur;
/*    */   }
/*    */   
/*    */   public void setValeur(String valeur) {
/* 39 */     this.valeur = valeur;
/*    */   }
/*    */   
/*    */   public String getLien() {
/* 43 */     return this.lien;
/*    */   }
/*    */   
/*    */   public void setLien(String lien) {
/* 47 */     this.lien = lien;
/*    */   }
/*    */   
/*    */   public ValeurEtiquette(String val, String lie) {
/* 51 */     setValeur(formatter(val));
/* 52 */     setLien(lie);
/* 53 */     setType("entete");
/* 54 */     setAlign("left");
/*    */   }
/*    */   
/*    */   public ValeurEtiquette(double val, String lie) {
/* 58 */     setValeur(Utilitaire.formaterAr(val));
/* 59 */     setLien(lie);
/*    */   }
/*    */   
/*    */   public ValeurEtiquette(ValeurCroises v) {
/* 63 */     if (v != null) {
/*    */       
/* 65 */       if (v.getListeVal() != null && (v.getListeVal()).length > 0) {
/*    */         
/* 67 */         String retour = "";
/* 68 */         for (int i = 0; i < (v.getListeVal()).length; i++) {
/*    */           
/* 70 */           retour = retour + Utilitaire.formaterAr(v.getListeVal()[i]);
/* 71 */           if (i < (v.getListeVal()).length - 1) retour = retour + "<BR>"; 
/*    */         } 
/* 73 */         setValeur(retour);
/*    */       } else {
/* 75 */         setValeur(Utilitaire.formaterAr(v.getValeur()));
/* 76 */       }  setLien(v.getLien());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String formatter(String val) {
/*    */     try {
/* 90 */       boolean dat = Utilitaire.isValidDate(val, "yyyy-mm-dd");
/* 91 */       boolean dat2 = Utilitaire.isValidDate(val, "yy-mm-dd");
/* 92 */       if (dat || dat2) return Utilitaire.formatterDaty(val); 
/* 93 */       return val;
/*    */     }
/* 95 */     catch (Exception e) {
/*    */       
/* 97 */       return val;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ValeurEtiquette.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */