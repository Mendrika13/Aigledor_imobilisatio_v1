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
/*    */ 
/*    */ 
/*    */ public class ResultatGroupe
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String nomColonne;
/*    */   private double somme;
/*    */   private double nombre;
/*    */   
/*    */   public ResultatGroupe() {}
/*    */   
/*    */   public ResultatGroupe(String nomCol, double som, double nb) {
/* 23 */     setNomColonne(nomCol);
/* 24 */     setSomme(som);
/* 25 */     setNombre(nb);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 30 */     throw new UnsupportedOperationException("Method getAttributIDName() not yet implemented.");
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 34 */     throw new UnsupportedOperationException("Method getTuppleID() not yet implemented.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setNomColonne(String nomColonne) {
/* 41 */     this.nomColonne = nomColonne;
/*    */   }
/*    */   
/*    */   public String getNomColonne() {
/* 45 */     return this.nomColonne;
/*    */   }
/*    */   public void setSomme(double somme) {
/* 48 */     this.somme = somme;
/*    */   }
/*    */   public double getSomme() {
/* 51 */     return this.somme;
/*    */   }
/*    */   public void setNombre(double nombre) {
/* 54 */     this.nombre = nombre;
/*    */   }
/*    */   public double getNombre() {
/* 57 */     return this.nombre;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ResultatGroupe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */