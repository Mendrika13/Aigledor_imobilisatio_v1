/*    */ package historique;
/*    */ 
/*    */ import bean.GenUtil;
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
/*    */ public class ObjetUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public ObjetUtil() {
/* 19 */     super("objet");
/*    */   }
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 22 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 33 */       int i = 0, k = 0;
/* 34 */       Objet temp = null;
/* 35 */       Vector<Objet> vect = new Vector();
/* 36 */       while (rs.next()) {
/*    */         
/* 38 */         temp = new Objet(rs.getString(1), rs.getString(2));
/* 39 */         vect.add(i, temp);
/* 40 */         i++;
/*    */       } 
/*    */       
/* 43 */       Objet[] retour = new Objet[i];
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
/* 54 */       System.out.println("Resultat " + s.getMessage());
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
/* 65 */         System.out.println("Erreur Fermeture SQL Operation Util " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\ObjetUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */