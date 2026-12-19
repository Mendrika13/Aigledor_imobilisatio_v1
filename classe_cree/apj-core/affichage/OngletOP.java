/*    */ package affichage;
/*    */ 
/*    */ public class OngletOP
/*    */ {
/*    */   private String lien;
/*    */   private String rajoutLien;
/*    */   private String nom;
/*    */   private String but;
/*    */   private String classe;
/*    */   private boolean isOnePage = false;
/*    */   private String html;
/*    */   
/*    */   public OngletOP(String lien, String rajoutLien, String nom, String classe, String but) {
/* 14 */     this.lien = lien;
/* 15 */     this.rajoutLien = rajoutLien;
/* 16 */     this.nom = nom;
/* 17 */     this.classe = classe;
/* 18 */     this.but = but;
/*    */   }
/*    */   
/*    */   public OngletOP(String html) {
/* 22 */     this.html = html;
/*    */   }
/*    */   
/*    */   public String getLien() {
/* 26 */     return this.lien;
/*    */   }
/*    */   public void setLien(String lien) {
/* 29 */     this.lien = lien;
/*    */   }
/*    */   public String getRajoutLien() {
/* 32 */     return this.rajoutLien;
/*    */   }
/*    */   public void setRajoutLien(String rajoutLien) {
/* 35 */     this.rajoutLien = rajoutLien;
/*    */   }
/*    */   public String getNom() {
/* 38 */     return this.nom;
/*    */   }
/*    */   public void setNom(String nom) {
/* 41 */     this.nom = nom;
/*    */   }
/*    */   public void setBut(String but) {
/* 44 */     this.but = but;
/*    */   }
/*    */   public String getClasse() {
/* 47 */     return this.classe;
/*    */   }
/*    */   public void setClasse(String classe) {
/* 50 */     this.classe = classe;
/*    */   }
/*    */   public boolean isOnePage() {
/* 53 */     return this.isOnePage;
/*    */   }
/*    */   public void setOnePage(boolean isOnePage) {
/* 56 */     this.isOnePage = isOnePage;
/*    */   }
/*    */   public void setHtml(String html) {
/* 59 */     this.html = html;
/*    */   }
/*    */   
/*    */   String getPageTarget() {
/* 63 */     return "['butjsp']";
/*    */   }
/*    */   
/*    */   String getBut() {
/* 67 */     return "&but=" + this.but;
/*    */   }
/*    */   
/*    */   public void makeHtml() {
/* 71 */     this.html = "<li class=\"" + this.classe + "\"><a class=\"btn btn-link\" onclick=\"loadPage('" + this.lien + getBut() + this.rajoutLien + "&isOnePage=" + (this.isOnePage ? 1 : 0) + "', " + getPageTarget() + ")\">" + this.nom + "</a></li>";
/*    */   }
/*    */   
/*    */   public String getHtml() {
/* 75 */     if (this.html == null || this.html.isEmpty()) {
/* 76 */       makeHtml();
/*    */     }
/* 78 */     return this.html;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\OngletOP.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */