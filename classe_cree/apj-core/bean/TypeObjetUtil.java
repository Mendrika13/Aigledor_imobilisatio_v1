/*     */ package bean;
/*     */ 
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TypeObjetUtil
/*     */   extends GenUtil
/*     */ {
/*     */   public TypeObjet[] findTypeObjet(String nomTable, String id, String typ) throws Exception {
/*     */     try {
/*  43 */       TypeObjetUtil to = new TypeObjetUtil();
/*  44 */       to.setNomTable(nomTable);
/*  45 */       int[] a = { 1, 2 };
/*     */ 
/*     */       
/*  48 */       String[] val = new String[a.length];
/*  49 */       val[0] = id;
/*  50 */       val[1] = typ;
/*  51 */       TypeObjet[] atypeobjet = (TypeObjet[])to.rechercher(a, (Object[])val);
/*  52 */       return atypeobjet;
/*     */     }
/*  54 */     catch (Exception ex) {
/*     */       
/*  56 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/*  62 */     throw new UnsupportedOperationException("Method resultatLimit() not yet implemented.");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object[] resultatGen(ResultSet rs) {
/*     */     try {
/*  77 */       int i = 0;
/*  78 */       int k = 0;
/*  79 */       TypeObjet temp = null;
/*  80 */       Vector<TypeObjet> vect = new Vector();
/*  81 */       while (rs.next()) {
/*     */         
/*  83 */         temp = new TypeObjet(rs.getString(1), rs.getString(2), rs.getString(3));
/*  84 */         vect.add(i, temp);
/*  85 */         i++;
/*     */       } 
/*  87 */       TypeObjet[] retour = new TypeObjet[i];
/*  88 */       for (; k < i; k++) {
/*  89 */         retour[k] = vect.elementAt(k);
/*     */       }
/*  91 */       TypeObjet[] atypeobjet = retour;
/*  92 */       return (Object[])atypeobjet;
/*     */     }
/*  94 */     catch (Exception s) {
/*     */       
/*  96 */       System.out.println("Resultat ".concat(String.valueOf(String.valueOf(s.getMessage()))));
/*  97 */       return null;
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 104 */         if (rs != null) {
/* 105 */           rs.close();
/*     */         }
/* 107 */       } catch (SQLException e) {
/*     */         
/* 109 */         System.out.println("Erreur Fermeture SQL Type Objet ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjetUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */