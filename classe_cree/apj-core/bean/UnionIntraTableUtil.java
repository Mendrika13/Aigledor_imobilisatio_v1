/*    */ package bean;
/*    */ 
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Vector;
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
/*    */ public class UnionIntraTableUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 21 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UnionIntraTable[] findUnionIntraTable(String nomTable, String id, String id1, String id2, String rem, String mont1, String mont2, String eta, String apresW) throws Exception {
/*    */     try {
/* 29 */       setNomTable(nomTable);
/* 30 */       int[] a = { 1, 2, 3, 4, 6 };
/* 31 */       String[] val = { id, id1, id2, rem, eta };
/* 32 */       int[] b = { 5 };
/* 33 */       String[] valInt = { mont1, mont2 };
/* 34 */       utiliserChampBase();
/* 35 */       UnionIntraTable[] atypeobjet = (UnionIntraTable[])rechercher(a, (Object[])val, apresW, b, valInt);
/* 36 */       for (int i = 0; i < atypeobjet.length; i++)
/* 37 */         atypeobjet[i].setNomTable(nomTable); 
/* 38 */       return atypeobjet;
/*    */     }
/* 40 */     catch (Exception ex) {
/*    */       
/* 42 */       ex.printStackTrace();
/* 43 */       throw new Exception("Erreur dans UnionIntraTableUtil " + ex.getMessage());
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 49 */       int i = 0;
/* 50 */       int k = 0;
/* 51 */       UnionIntraTable temp = null;
/* 52 */       Vector<UnionIntraTable> vect = new Vector();
/* 53 */       while (rs.next()) {
/*    */         
/* 55 */         temp = new UnionIntraTable(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDouble(5), rs.getInt(6));
/* 56 */         vect.add(i, temp);
/* 57 */         i++;
/*    */       } 
/* 59 */       UnionIntraTable[] retour = new UnionIntraTable[i];
/* 60 */       vect.copyInto((Object[])retour);
/* 61 */       return (Object[])retour;
/*    */     }
/* 63 */     catch (Exception s) {
/*    */       
/* 65 */       s.printStackTrace();
/* 66 */       System.out.println("Erreur dans " + getClass().getName() + " " + s.getMessage());
/* 67 */       return null;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 73 */         if (rs != null) {
/* 74 */           rs.close();
/*    */         }
/* 76 */       } catch (SQLException e) {
/*    */         
/* 78 */         System.out.println("Erreur Fermeture SQL Type Objet " + getClass().getName() + " " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\UnionIntraTableUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */