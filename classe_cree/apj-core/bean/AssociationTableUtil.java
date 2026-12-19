/*    */ package bean;
/*    */ 
/*    */ import java.sql.ResultSet;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AssociationTableUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public AssociationTableUtil() {
/* 17 */     super("AssociationTable", "bean.AssociationTable");
/*    */   }
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 21 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AssociationTable[] findAssociationTable(String id, String t1, String t2, String vueLettre, String vueComplet, String tUnion) throws Exception {
/*    */     try {
/* 29 */       int[] a = { 1, 2, 3, 4, 5, 6 };
/* 30 */       String[] val = { id, t1, t2, tUnion, vueLettre, vueComplet };
/* 31 */       AssociationTable[] at = (AssociationTable[])rechercher(a, (Object[])val);
/* 32 */       return at;
/*    */     }
/* 34 */     catch (Exception ex) {
/*    */       
/* 36 */       ex.printStackTrace();
/* 37 */       throw new Exception("Erreur dans AssociationTableUtil " + ex.getMessage());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\AssociationTableUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */