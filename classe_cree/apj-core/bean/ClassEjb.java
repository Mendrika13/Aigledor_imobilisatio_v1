/*    */ package bean;
/*    */ 
/*    */ import historique.MapHistorique;
/*    */ import historique.MapUtilisateur;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClassEjb
/*    */ {
/*    */   public int create(ClassMAPTable a, MapUtilisateur b) throws Exception {
/* 16 */     MapHistorique h = new MapHistorique(a.getClassName(), "insert", b.getTuppleID(), a.getTuppleID());
/* 17 */     return a.insertToTable((ClassMAPTable)h);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int update(ClassMAPTable a, MapUtilisateur b) throws Exception {
/* 23 */     MapHistorique h = new MapHistorique(a.getClassName(), "update", b.getTuppleID(), a.getTuppleID());
/* 24 */     return a.updateToTableWithHisto((ClassMAPTable)h);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int delete(ClassMAPTable a, MapUtilisateur b) throws Exception {
/* 30 */     MapHistorique h = new MapHistorique(a.getClassName(), "delete", b.getTuppleID(), a.getTuppleID());
/* 31 */     return a.deleteToTable((ClassMAPTable)h);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassEjb.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */