/*    */ package bean;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RgMultiple
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String[] colonneGroupe;
/*    */   private double[] sommeGroupe;
/*    */   private int nombre;
/*    */   
/*    */   public RgMultiple() {}
/*    */   
/*    */   public RgMultiple(String[] col, double[] s, int nb) {
/* 21 */     setColonneGroupe(col);
/* 22 */     setSommeGroupe(s);
/* 23 */     setNombre(nb);
/*    */   }
/*    */   
/*    */   public String getAttributIDName() {
/* 27 */     throw new UnsupportedOperationException("Method getAttributIDName() not yet implemented.");
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 31 */     throw new UnsupportedOperationException("Method getTuppleID() not yet implemented.");
/*    */   }
/*    */   public void setColonneGroupe(String[] colonneGroupe) {
/* 34 */     this.colonneGroupe = colonneGroupe;
/*    */   }
/*    */   public String[] getColonneGroupe() {
/* 37 */     return this.colonneGroupe;
/*    */   }
/*    */   public void setSommeGroupe(double[] sommeGroupe) {
/* 40 */     this.sommeGroupe = sommeGroupe;
/*    */   }
/*    */   public double[] getSommeGroupe() {
/* 43 */     return this.sommeGroupe;
/*    */   }
/*    */   public void setNombre(int nombre) {
/* 46 */     this.nombre = nombre;
/*    */   }
/*    */   public int getNombre() {
/* 49 */     return this.nombre;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\RgMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */