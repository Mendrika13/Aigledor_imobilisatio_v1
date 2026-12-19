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
/*    */ public class EtiquetteLigneCol
/*    */ {
/* 15 */   ArrayList<ValeurEtiquette> ligne = new ArrayList<>();
/*    */   
/*    */   public ArrayList<ValeurEtiquette> getLigne() {
/* 18 */     return this.ligne;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setLigne(ArrayList<ValeurEtiquette> ligne) {
/* 26 */     this.ligne = ligne;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EtiquetteLigneCol() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EtiquetteLigneCol(ValeurEtiquette v) throws Exception {
/* 39 */     getLigne().add(v);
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
/*    */   public void ajouter(ClassMAPTable c) throws Exception {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean comparer(EtiquetteLigneCol autre) throws Exception {
/* 61 */     int i = 0;
/* 62 */     for (ValeurEtiquette valLigne : this.ligne) {
/*    */       
/* 64 */       ValeurEtiquette valAutre = autre.getLigne().get(i);
/* 65 */       if (valAutre.getValeur().compareToIgnoreCase(valLigne.getValeur()) != 0) return false; 
/* 66 */       i++;
/*    */     } 
/* 68 */     return true;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\EtiquetteLigneCol.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */