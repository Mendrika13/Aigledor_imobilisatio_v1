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
/*    */ 
/*    */ public class AnnulationUtilisateurUtil
/*    */   extends GenUtil
/*    */ {
/*    */   public AnnulationUtilisateurUtil() {
/* 20 */     super("AnnulationUtilisateur");
/*    */   }
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 24 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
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
/* 36 */       int i = 0, k = 0;
/* 37 */       AnnulationUtilisateur temp = null;
/* 38 */       Vector<AnnulationUtilisateur> vect = new Vector();
/* 39 */       while (rs.next()) {
/*    */         
/* 41 */         temp = new AnnulationUtilisateur(rs.getString(1), rs.getString(2), rs.getDate(3));
/* 42 */         vect.add(i, temp);
/* 43 */         i++;
/*    */       } 
/*    */       
/* 46 */       AnnulationUtilisateur[] retour = new AnnulationUtilisateur[i];
/*    */       
/* 48 */       while (k < i) {
/*    */         
/* 50 */         retour[k] = vect.elementAt(k);
/* 51 */         k++;
/*    */       } 
/* 53 */       return (Object[])retour;
/*    */     }
/* 55 */     catch (Exception s) {
/*    */       
/* 57 */       System.out.println("AnnulationUtilisateur " + s.getMessage());
/* 58 */       return null;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 64 */         if (rs != null) rs.close();
/*    */       
/* 66 */       } catch (SQLException e) {
/*    */         
/* 68 */         System.out.println("Erreur Fermeture SQL AnnulationUtilisateur " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\AnnulationUtilisateurUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */