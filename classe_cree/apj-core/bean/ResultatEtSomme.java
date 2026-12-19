/*    */ package bean;
/*    */ 
/*    */ import java.lang.reflect.Field;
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
/*    */ public class ResultatEtSomme
/*    */ {
/*    */   Object[] resultat;
/*    */   private double[] sommeEtNombre;
/*    */   
/*    */   public ResultatEtSomme() {}
/*    */   
/*    */   public ResultatEtSomme(Object[] r, double[] rn) {
/* 28 */     setResultat(r);
/* 29 */     setSommeEtNombre(rn);
/*    */   }
/*    */   
/*    */   public ResultatEtSomme(Object[] r) {
/* 33 */     setResultat(r);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object[] getResultat() {
/* 41 */     return this.resultat;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public double[] getSommeEtNombre() {
/* 48 */     return this.sommeEtNombre;
/*    */   }
/*    */   
/*    */   public void setResultat(Object[] resultat) {
/* 52 */     this.resultat = resultat;
/*    */   }
/*    */   
/*    */   public void setSommeEtNombre(double[] sommeEtNombre) {
/* 56 */     this.sommeEtNombre = sommeEtNombre;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void initialise(String[] colSomme) {
/* 63 */     this.resultat = (Object[])new ClassMAPTable[0];
/*    */     
/* 65 */     if (colSomme == null) {
/* 66 */       this.sommeEtNombre = new double[1];
/* 67 */       this.sommeEtNombre[0] = 0.0D;
/*    */     } else {
/* 69 */       this.sommeEtNombre = new double[colSomme.length + 1];
/* 70 */       for (int i = 0; i < colSomme.length; i++) {
/* 71 */         this.sommeEtNombre[i] = 0.0D;
/*    */       }
/* 73 */       this.sommeEtNombre[colSomme.length] = 0.0D;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void cacher(String nomChamp) throws Exception {
/* 78 */     if (this.resultat.length == 0)
/* 79 */       return;  ClassMAPTable[] eq = (ClassMAPTable[])this.resultat;
/* 80 */     Field attr = eq[0].getFieldByName(nomChamp);
/* 81 */     if (attr == null)
/* 82 */       return;  for (int i = 0; i < eq.length; i++)
/*    */     {
/* 84 */       CGenUtil.setValChamp(eq[i], attr, Integer.valueOf(0));
/*    */     }
/* 86 */     for (int j = 0; j < this.sommeEtNombre.length; j++)
/*    */     {
/* 88 */       this.sommeEtNombre[j] = 0.0D;
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void cacherMontant() throws Exception {
/* 94 */     cacher("montant");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ResultatEtSomme.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */