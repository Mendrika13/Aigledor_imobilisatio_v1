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
/*    */ public class TypeObjetSupprimeUtil
/*    */   extends GenUtil
/*    */ {
/*    */   private static final long serialVersionUID = 4805940850425269963L;
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 20 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 32 */       int i = 0, k = 0;
/* 33 */       TypeObjetSupprime temp = null;
/* 34 */       Vector<TypeObjetSupprime> vect = new Vector();
/* 35 */       while (rs.next()) {
/*    */ 
/*    */         
/* 38 */         temp = new TypeObjetSupprime(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDate(4), rs.getString(5), "");
/* 39 */         vect.add(i, temp);
/* 40 */         i++;
/*    */       } 
/*    */       
/* 43 */       TypeObjetSupprime[] retour = new TypeObjetSupprime[i];
/*    */       
/* 45 */       while (k < i) {
/*    */         
/* 47 */         retour[k] = vect.elementAt(k);
/* 48 */         k++;
/*    */       } 
/* 50 */       return (Object[])retour;
/*    */     }
/* 52 */     catch (Exception s) {
/*    */       
/* 54 */       System.out.println("Resultat TypeObjetSupprime:" + s.getMessage());
/* 55 */       return null;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 61 */         if (rs != null) rs.close();
/*    */       
/* 63 */       } catch (SQLException e) {
/*    */         
/* 65 */         System.out.println("Erreur Fermeture SQL Type Objet Supprime" + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjetSupprimeUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */