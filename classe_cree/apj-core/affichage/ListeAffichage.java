/*    */ package affichage;
/*    */ 
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ListeAffichage
/*    */ {
/*    */   HttpServletRequest request;
/*    */   private String[] listeFiltre;
/*    */   private String[] valeurFiltre;
/*    */   private int nbFiltre;
/*    */   
/*    */   public ListeAffichage(HttpServletRequest req, String[] listeF) {
/* 16 */     this.request = req;
/* 17 */     setListeFiltre(listeF);
/*    */   }
/*    */   public String[] getListeFiltre() {
/* 20 */     return this.listeFiltre;
/*    */   }
/*    */   public void setListeFiltre(String[] listeFiltre) {
/* 23 */     this.listeFiltre = listeFiltre;
/*    */   }
/*    */   public void setValeurFiltre(String[] valeurFiltre) {
/* 26 */     this.valeurFiltre = valeurFiltre;
/*    */   }
/*    */   public String[] getValeurFiltre() {
/* 29 */     return this.valeurFiltre;
/*    */   }
/*    */   public void setNbFiltre(int nbFiltre) {
/* 32 */     this.nbFiltre = nbFiltre;
/*    */   }
/*    */   public int getNbFiltre() {
/* 35 */     return this.nbFiltre;
/*    */   }
/*    */   
/*    */   public void getValeur() {
/* 39 */     for (int i = 0; i < this.listeFiltre.length; i++) {
/*    */       
/* 41 */       String temp = this.request.getParameter(this.listeFiltre[i]);
/* 42 */       if (temp != null && temp.compareToIgnoreCase("") != 0)
/* 43 */         this.valeurFiltre[i] = temp; 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ListeAffichage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */