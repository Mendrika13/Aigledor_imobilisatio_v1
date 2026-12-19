/*    */ package historique;
/*    */ 
/*    */ import bean.GenUtil;
/*    */ import java.io.Serializable;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class RoleUtil
/*    */   extends GenUtil
/*    */   implements Serializable, Cloneable {
/*    */   public RoleUtil() {
/* 13 */     super("roles");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapRoles rechercheById(int id) {
/* 22 */     MapRoles retour = ((MapRoles[])rechercher(1, String.valueOf(id)))[0];
/* 23 */     return retour;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapRoles rechercheByDesc(String desc) {
/* 31 */     MapRoles retour = ((MapRoles[])rechercher(2, desc))[0];
/* 32 */     return retour;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 41 */       int i = 0, k = 0;
/* 42 */       MapRoles temp = null;
/* 43 */       Vector<MapRoles> vect = new Vector();
/*    */       
/* 45 */       while (rs.next()) {
/*    */         
/* 47 */         temp = new MapRoles(rs.getString(1), rs.getString(2));
/* 48 */         vect.add(i, temp);
/* 49 */         i++;
/*    */       } 
/*    */       
/* 52 */       MapRoles[] retour = new MapRoles[i];
/*    */       
/* 54 */       while (k < i) {
/*    */         
/* 56 */         retour[k] = vect.elementAt(k);
/* 57 */         k++;
/*    */       } 
/* 59 */       return (Object[])retour;
/*    */     }
/* 61 */     catch (Exception s) {
/*    */       
/* 63 */       System.out.println("Resultat " + s.getMessage());
/* 64 */       return null;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 70 */         if (rs != null) rs.close();
/*    */       
/* 72 */       } catch (SQLException e) {
/*    */         
/* 74 */         System.out.println("Erreur Fermeture SQL HistoriqueOrdUtil " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 80 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\RoleUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */