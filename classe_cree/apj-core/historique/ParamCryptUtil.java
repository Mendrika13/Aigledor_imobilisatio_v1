/*    */ package historique;
/*    */ 
/*    */ import bean.GenUtil;
/*    */ import java.sql.Connection;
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
/*    */ public class ParamCryptUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public ParamCryptUtil() {
/* 23 */     super("ParamCrypt");
/*    */   }
/*    */   public ParamCryptUtil(Connection c) {
/* 26 */     super("ParamCrypt", c);
/*    */   }
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 31 */       int i = 0, k = 0;
/* 32 */       ParamCrypt temp = null;
/* 33 */       Vector<ParamCrypt> vect = new Vector();
/* 34 */       while (rs.next()) {
/*    */         
/* 36 */         temp = new ParamCrypt(rs.getString(1), rs.getInt(2), rs.getInt(3), rs.getString(4));
/* 37 */         vect.add(i, temp);
/* 38 */         i++;
/*    */       } 
/*    */       
/* 41 */       ParamCrypt[] retour = new ParamCrypt[i];
/*    */       
/* 43 */       while (k < i) {
/* 44 */         retour[k] = vect.elementAt(k);
/* 45 */         k++;
/*    */       } 
/* 47 */       return (Object[])retour;
/*    */     }
/* 49 */     catch (Exception s) {
/* 50 */       System.out.println("Recherche ParamCrypt " + s.getMessage());
/* 51 */       return null;
/*    */     } finally {
/*    */       
/*    */       try {
/* 55 */         if (rs != null) rs.close();
/*    */       
/* 57 */       } catch (SQLException e) {
/* 58 */         System.out.println("Erreur Fermeture SQL ParamCrypt " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 65 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\ParamCryptUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */