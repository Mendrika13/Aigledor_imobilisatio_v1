/*    */ package affichage;
/*    */ 
/*    */ public class Button {
/*    */   private String lien;
/*    */   private String rajoutLien;
/*    */   private String nom;
/*    */   private String but;
/*    */   private String butOnePage;
/*    */   private String classe;
/*    */   private boolean isOnePage = false;
/*    */   private String html;
/*    */   
/*    */   public Button(String lien, String rajoutLien, String nom, String classe, String but, String butOnePage) {
/* 14 */     this.lien = lien;
/* 15 */     this.rajoutLien = rajoutLien;
/* 16 */     this.nom = nom;
/* 17 */     this.classe = classe;
/* 18 */     this.but = but;
/* 19 */     this.butOnePage = butOnePage;
/*    */   }
/*    */   
/*    */   public Button(String html) {
/* 23 */     this.html = html;
/*    */   }
/*    */   
/*    */   public void setRajoutLien(String rajoutLien) {
/* 27 */     this.rajoutLien = rajoutLien;
/*    */   }
/*    */   public String getRajoutLien() {
/* 30 */     return this.rajoutLien;
/*    */   }
/*    */   public void setLien(String lien) {
/* 33 */     this.lien = lien;
/*    */   }
/*    */   public String getLien() {
/* 36 */     return this.lien;
/*    */   }
/*    */   public void setOnePage(boolean isOnePage) {
/* 39 */     this.isOnePage = isOnePage;
/*    */   }
/*    */   public boolean isOnePage() {
/* 42 */     return this.isOnePage;
/*    */   }
/*    */   public void setNom(String nom) {
/* 45 */     this.nom = nom;
/*    */   }
/*    */   public String getNom() {
/* 48 */     return this.nom;
/*    */   }
/*    */   public void setHtml(String html) {
/* 51 */     this.html = html;
/*    */   }
/*    */   
/*    */   String getTarifTarget() {
/* 55 */     return "['butjsp']";
/*    */   }
/*    */   
/*    */   String getBut() {
/* 59 */     if (this.isOnePage && this.butOnePage != null && !this.butOnePage.isEmpty())
/* 60 */       return "&bute=" + this.butOnePage; 
/* 61 */     if (this.but != null && !this.but.isEmpty()) {
/* 62 */       return "&bute=" + this.but;
/*    */     }
/* 64 */     return "";
/*    */   }
/*    */   
/*    */   public void makeHtml() {
/* 68 */     if (this.isOnePage == true) {
/* 69 */       this.html = "<a href=\"#\"><button class=\"" + this.classe + "\" style=\"margin-right: 10px\" onclick=\"loadTarifGet(event, '" + this.rajoutLien + getBut() + "', " + getTarifTarget() + ", '&isOnePage=" + (this.isOnePage ? 1 : 0) + "')\">" + this.nom + "</button></a>";
/*    */     } else {
/* 71 */       this.html = "<a href=\"" + this.lien + this.rajoutLien + getBut() + "\" style=\"margin-right: 10px\"><button class=\"" + this.classe + "\">" + this.nom + "</button></a>";
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getHtml() {
/* 76 */     if (this.html == null || this.html.isEmpty()) {
/* 77 */       makeHtml();
/*    */     }
/* 79 */     return this.html;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Button.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */