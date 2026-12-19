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
/*    */ public class Lien
/*    */ {
/*    */   private String page;
/*    */   private String nomArgument;
/*    */   private String valeurArg;
/*    */   private String html;
/*    */   private String apresLien;
/*    */   
/*    */   public Lien() {}
/*    */   
/*    */   public Lien(String p, String nomArg, String valA) {
/* 23 */     setPage(p);
/* 24 */     setNomArgument(nomArg);
/* 25 */     setValeurArg(valA);
/*    */   }
/*    */   
/*    */   public String getHtml(String valeurAffiche) {
/* 29 */     String retour = "";
/* 30 */     if (valeurAffiche == null || valeurAffiche.compareToIgnoreCase("") == 0)
/* 31 */       valeurAffiche = getValeurArg(); 
/* 32 */     retour = "<a href=" + getPage() + "&" + getNomArgument() + "=" + getValeurArg() + getApresLien() + ">";
/* 33 */     retour = retour + valeurAffiche;
/* 34 */     retour = retour + "</a>";
/* 35 */     return retour;
/*    */   }
/*    */   public String getPage() {
/* 38 */     return this.page;
/*    */   }
/*    */   public void setPage(String page) {
/* 41 */     this.page = page;
/*    */   }
/*    */   public void setNomArgument(String nomArgument) {
/* 44 */     this.nomArgument = nomArgument;
/*    */   }
/*    */   public String getNomArgument() {
/* 47 */     return this.nomArgument;
/*    */   }
/*    */   public void setValeurArg(String valeurArg) {
/* 50 */     this.valeurArg = valeurArg;
/*    */   }
/*    */   public String getValeurArg() {
/* 53 */     return this.valeurArg;
/*    */   }
/*    */   public void setHtml(String html) {
/* 56 */     this.html = html;
/*    */   }
/*    */   public String getHtml() {
/* 59 */     return this.html;
/*    */   }
/*    */   public void setApresLien(String apresLien) {
/* 62 */     this.apresLien = apresLien;
/*    */   }
/*    */   public String getApresLien() {
/* 65 */     return this.apresLien;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Lien.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */