/*    */ package lc;
/*    */ 
/*    */ import bean.GenUtil;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class DirectionUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public DirectionUtil() {
/* 12 */     super("direction", "lc.Direction");
/*    */   }
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 17 */       int i = 0;
/* 18 */       Direction temp = null;
/* 19 */       Vector<Direction> vect = new Vector();
/* 20 */       while (rs.next()) {
/* 21 */         temp = new Direction(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getString(5));
/* 22 */         vect.add(i, temp);
/* 23 */         i++;
/*    */       } 
/*    */       
/* 26 */       Direction[] retour = new Direction[i];
/* 27 */       vect.copyInto((Object[])retour);
/* 28 */       return (Object[])retour;
/*    */     }
/* 30 */     catch (Exception s) {
/* 31 */       System.out.println("Recherche Direction " + s.getMessage());
/* 32 */       return null;
/*    */     } finally {
/*    */       try {
/* 35 */         if (rs != null)
/* 36 */           rs.close(); 
/* 37 */       } catch (SQLException e) {
/* 38 */         System.out.println("Erreur Fermeture SQL Direction " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 44 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\lc\DirectionUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */