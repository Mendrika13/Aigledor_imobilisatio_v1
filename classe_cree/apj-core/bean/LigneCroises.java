/*    */ package bean;
/*    */ 
/*    */ import java.util.ArrayList;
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
/*    */ public class LigneCroises
/*    */ {
/* 16 */   ArrayList<ValeurCroises> ligne = new ArrayList<>();
/*    */   
/*    */   public ArrayList<ValeurCroises> getLigne() {
/* 19 */     return this.ligne;
/*    */   }
/*    */   
/*    */   public void setLigne(ArrayList<ValeurCroises> ligne) {
/* 23 */     this.ligne = ligne;
/*    */   }
/*    */ 
/*    */   
/*    */   public void ajouter(ValeurCroises v) throws Exception {
/* 28 */     getLigne().add(v);
/*    */   }
/*    */   
/*    */   public LigneCroises(double c, String lien) throws Exception {
/* 32 */     this.ligne.add(new ValeurCroises(c, lien));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\LigneCroises.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */