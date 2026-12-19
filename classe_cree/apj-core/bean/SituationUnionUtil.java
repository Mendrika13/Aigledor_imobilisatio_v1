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
/*    */ public class SituationUnionUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public SituationUnionUtil() {
/* 17 */     super("situationDedBc", "bean.SituationUnion");
/*    */   }
/*    */   
/*    */   public SituationUnion[] findSituationUnion(String nomTable, String id) {
/* 21 */     setNomTable(nomTable);
/* 22 */     return (SituationUnion[])rechercher(1, id);
/*    */   }
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 26 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\SituationUnionUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */