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
/*    */ public class TypeObjetClasseUtil
/*    */   extends GenUtil
/*    */ {
/*    */   private static final long serialVersionUID = -3722295495031696148L;
/*    */   
/*    */   public TypeObjetClasse[] findTypeObjetClasse(String nomTable, String id, String val, String desc, String idParent) throws Exception {
/*    */     try {
/* 18 */       TypeObjetClasseUtil to = new TypeObjetClasseUtil();
/* 19 */       to.setNomTable(nomTable);
/* 20 */       int[] a = { 1, 2, 3, 4 };
/*    */       
/* 22 */       String[] valeurs = new String[a.length];
/* 23 */       valeurs[0] = id;
/* 24 */       valeurs[1] = val;
/* 25 */       valeurs[2] = desc;
/* 26 */       valeurs[3] = idParent;
/* 27 */       TypeObjetClasse[] retour = (TypeObjetClasse[])to.rechercher(a, (Object[])valeurs, "ORDER BY VAL ASC");
/*    */       
/* 29 */       return retour;
/*    */     }
/* 31 */     catch (Exception ex) {
/* 32 */       throw new Exception(ex.getMessage());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 38 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*    */   }
/*    */ 
/*    */   
/*    */   public Object[] resultatGen(ResultSet rs) {
/*    */     try {
/* 44 */       int i = 0, k = 0;
/* 45 */       TypeObjetClasse temp = null;
/* 46 */       Vector<TypeObjetClasse> vect = new Vector();
/* 47 */       while (rs.next()) {
/*    */         
/* 49 */         temp = new TypeObjetClasse(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4));
/* 50 */         vect.add(i, temp);
/* 51 */         i++;
/*    */       } 
/*    */       
/* 54 */       TypeObjetClasse[] retour = new TypeObjetClasse[i];
/*    */       
/* 56 */       while (k < i) {
/*    */         
/* 58 */         retour[k] = vect.elementAt(k);
/* 59 */         k++;
/*    */       } 
/* 61 */       return (Object[])retour;
/*    */     }
/* 63 */     catch (Exception s) {
/*    */       
/* 65 */       System.out.println("Resultat TypeObjetClasse" + s.getMessage());
/* 66 */       return null;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 72 */         if (rs != null) rs.close();
/*    */       
/* 74 */       } catch (SQLException e) {
/*    */         
/* 76 */         System.out.println("Erreur Fermeture SQL Type TypeObjetClasse " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjetClasseUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */