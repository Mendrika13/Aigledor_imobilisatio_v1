/*     */ package bean;
/*     */ 
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.Connection;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.Statement;
/*     */ import java.util.Arrays;
/*     */ import java.util.Hashtable;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ListeColonneTable
/*     */ {
/*  22 */   static Hashtable listeColPTable = new Hashtable<>();
/*  23 */   static Hashtable listeFieldHeritage = new Hashtable<>();
/*  24 */   static Hashtable listeFieldHeritageClassMAPTable = new Hashtable<>();
/*  25 */   static Hashtable listeMethodHeritage = new Hashtable<>();
/*  26 */   static Hashtable classeEtPackage = new Hashtable<>();
/*     */   
/*     */   public static Hashtable getClasseEtPackage() {
/*  29 */     return classeEtPackage;
/*     */   }
/*     */   
/*     */   public static void setClasseEtPackage(Hashtable classeEtPackage) {
/*  33 */     ListeColonneTable.classeEtPackage = classeEtPackage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Method[] getMethodListeHeritage(ClassMAPTable e) throws Exception {
/*  42 */     boolean testDedans = listeMethodHeritage.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*  43 */     if (testDedans == true)
/*     */     {
/*  45 */       return (Method[])listeMethodHeritage.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */     }
/*  47 */     Method[] prim = e.getClass().getDeclaredMethods();
/*     */     
/*  49 */     if (e.getClass().getSuperclass().getName().endsWith("ClassMAPTable") == true) {
/*  50 */       return prim;
/*     */     }
/*  52 */     Vector<Method> listeF = new Vector();
/*  53 */     List<Method> temp = Arrays.asList(prim);
/*  54 */     listeF.addAll(temp);
/*  55 */     Class<?> p = e.getClass().getSuperclass();
/*     */     while (true) {
/*  57 */       if (p.getName().endsWith("ClassMAPTable") == true) {
/*     */         
/*  59 */         if (e.getMode().compareToIgnoreCase("groupe") == 0);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  69 */       Method[] second = p.getDeclaredMethods();
/*     */       
/*  71 */       listeF.addAll(Arrays.asList(second));
/*  72 */       p = p.getSuperclass();
/*     */     } 
/*     */     
/*  75 */     Method[] retour = new Method[listeF.size()];
/*  76 */     listeF.copyInto((Object[])retour);
/*  77 */     listeMethodHeritage.put(e.getNomTable() + e.getNomTableSelect() + e.getClassName(), retour);
/*  78 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Method[] getMethodListeHeritageWithClassMAPTable(ClassMAPTable e) throws Exception {
/*  87 */     Method[] prim = e.getClass().getDeclaredMethods();
/*     */     
/*  89 */     if (e.getClass().getSuperclass().getName().endsWith("ClassMAPTable") == true) {
/*  90 */       return prim;
/*     */     }
/*  92 */     Vector<Method> listeF = new Vector();
/*  93 */     List<Method> temp = Arrays.asList(prim);
/*  94 */     listeF.addAll(temp);
/*  95 */     Class<?> p = e.getClass().getSuperclass();
/*     */     while (true) {
/*  97 */       if (p.getName().endsWith("ClassMAPTable") == true) {
/*     */         
/*  99 */         if (e.getMode().compareToIgnoreCase("groupe") == 0);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 104 */         Method[] arrayOfMethod = p.getDeclaredMethods();
/*     */         
/* 106 */         listeF.addAll(Arrays.asList(arrayOfMethod));
/*     */         break;
/*     */       } 
/* 109 */       Method[] second = p.getDeclaredMethods();
/*     */       
/* 111 */       listeF.addAll(Arrays.asList(second));
/* 112 */       p = p.getSuperclass();
/*     */     } 
/*     */     
/* 115 */     Method[] retour = new Method[listeF.size()];
/* 116 */     listeF.copyInto((Object[])retour);
/* 117 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Field[] getFieldListeHeritage(ClassMAPTable e) throws Exception {
/* 126 */     boolean testDedans = listeFieldHeritage.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/* 127 */     if (testDedans == true)
/*     */     {
/* 129 */       return (Field[])listeFieldHeritage.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */     }
/* 131 */     Field[] prim = e.getClass().getDeclaredFields();
/*     */     
/* 133 */     if (e.getClass().getSuperclass().getName().endsWith("ClassMAPTable") == true);
/*     */ 
/*     */     
/* 136 */     Vector<Field> listeF = new Vector();
/* 137 */     List<Field> temp = Arrays.asList(prim);
/* 138 */     listeF.addAll(temp);
/* 139 */     Class<?> p = e.getClass().getSuperclass();
/*     */     while (true) {
/* 141 */       if (p.getName().endsWith("ClassMAPTable") == true) {
/*     */         
/* 143 */         if (e.getMode().compareToIgnoreCase("groupe") == 0);
/*     */ 
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 152 */       Field[] second = p.getDeclaredFields();
/*     */       
/* 154 */       listeF.addAll(Arrays.asList(second));
/* 155 */       p = p.getSuperclass();
/*     */     } 
/*     */     
/* 158 */     Field[] retour = new Field[listeF.size()];
/* 159 */     listeF.copyInto((Object[])retour);
/* 160 */     if (e.getClass().getPackage() != null) classeEtPackage.put(e.getClassName(), e.getClass().getPackage().getName()); 
/* 161 */     listeFieldHeritage.put(e.getNomTable() + e.getNomTableSelect() + e.getClassName(), retour);
/* 162 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Field[] getFieldListeHeritageWithClassMAPTAble(ClassMAPTable e) throws Exception {
/* 171 */     boolean testDedans = listeFieldHeritageClassMAPTable.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/* 172 */     if (testDedans == true)
/*     */     {
/* 174 */       return (Field[])listeFieldHeritageClassMAPTable.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */     }
/* 176 */     Field[] prim = e.getClass().getDeclaredFields();
/*     */     
/* 178 */     if (e.getClass().getSuperclass().getName().endsWith("ClassMAPTable") == true);
/*     */ 
/*     */     
/* 181 */     Vector<Field> listeF = new Vector();
/* 182 */     List<Field> temp = Arrays.asList(prim);
/* 183 */     listeF.addAll(temp);
/* 184 */     Class<?> p = e.getClass().getSuperclass();
/*     */     while (true) {
/* 186 */       if (p.getName().endsWith("ClassMAPTable") == true) {
/*     */         
/* 188 */         if (e.getMode().compareToIgnoreCase("groupe") == 0);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 193 */         Field[] arrayOfField = p.getDeclaredFields();
/* 194 */         listeF.addAll(Arrays.asList(arrayOfField));
/*     */         break;
/*     */       } 
/* 197 */       Field[] second = p.getDeclaredFields();
/*     */       
/* 199 */       listeF.addAll(Arrays.asList(second));
/* 200 */       p = p.getSuperclass();
/*     */     } 
/*     */     
/* 203 */     Field[] retour = new Field[listeF.size()];
/* 204 */     listeF.copyInto((Object[])retour);
/* 205 */     listeFieldHeritageClassMAPTable.put(e.getNomTable() + e.getNomTableSelect() + e.getClassName(), retour);
/* 206 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void ajouterAlaListe(ClassMAPTable e, Connection c) throws Exception {
/* 215 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 218 */       String nomTable = e.getNomTableSelect();
/* 219 */       boolean testDedans = listeColPTable.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/* 220 */       if (!testDedans) {
/* 221 */         if (c == null) {
/*     */           
/* 223 */           c = (new UtilDB()).GetConn();
/* 224 */           estOuvert = true;
/*     */         } 
/* 226 */         Vector<Champ> r = getChampFromTable(nomTable, c);
/* 227 */         Field[] fieldlist = getFieldListeHeritageWithClassMAPTAble(e);
/*     */ 
/*     */         
/* 230 */         Champ[] retour = new Champ[r.size()];
/* 231 */         Vector<Champ> intersect = new Vector();
/* 232 */         for (int i = 0; i < r.size(); i++) {
/* 233 */           retour[i] = r.get(i);
/* 234 */           for (int k = 0; k < fieldlist.length; k++) {
/* 235 */             if (retour[i].getNomColonne().compareToIgnoreCase(fieldlist[k].getName()) == 0 && retour[i].getNomColonne().compareToIgnoreCase("NOMBREPARGROUPE") != 0) {
/* 236 */               intersect.add(new Champ(fieldlist[k], retour[i].getPrecision()));
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/* 241 */         Champ[] valiny = new Champ[intersect.size()];
/*     */         
/* 243 */         intersect.copyInto((Object[])valiny);
/*     */ 
/*     */         
/* 246 */         if (valiny.length > 0) {
/* 247 */           listeColPTable.put(e.getNomTable() + e.getNomTableSelect() + e.getClassName(), valiny);
/*     */         }
/*     */       }
/*     */     
/* 251 */     } catch (Exception ex) {
/*     */       
/* 253 */       if (c != null) c.rollback(); 
/* 254 */       throw ex;
/*     */     }
/*     */     finally {
/*     */       
/* 258 */       if (estOuvert == true && c != null) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Field[] getChampBase(ClassMAPTable e, Connection c) throws Exception {
/* 269 */     String nomTable = e.getNomTable();
/* 270 */     boolean testDedans = listeColPTable.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/* 271 */     Champ[] retour = null;
/* 272 */     if (!testDedans) {
/* 273 */       Vector r = getChampFromTable(nomTable, c);
/* 274 */       retour = new Champ[r.size()];
/* 275 */       r.copyInto((Object[])retour);
/*     */     } else {
/* 277 */       retour = (Champ[])listeColPTable.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */     } 
/* 279 */     Field[] fieldlist = getFieldListeHeritage(e);
/* 280 */     Vector<Field> intersect = new Vector();
/* 281 */     for (int i = 0; i < retour.length; i++) {
/* 282 */       for (int k = 0; k < fieldlist.length; k++) {
/* 283 */         if (retour[i].getNomColonne().compareToIgnoreCase(fieldlist[k].getName()) == 0) {
/* 284 */           intersect.add(fieldlist[k]);
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 289 */     Field[] valiny = new Field[intersect.size()];
/* 290 */     intersect.copyInto((Object[])valiny);
/* 291 */     return valiny;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Champ[] getFromListe(ClassMAPTable e, Connection c) throws Exception {
/* 301 */     ajouterAlaListe(e, c);
/* 302 */     return (Champ[])listeColPTable.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Champ getChamp(ClassMAPTable e, String col, Connection cnx) throws Exception {
/*     */     try {
/* 314 */       Champ[] liste = null;
/*     */ 
/*     */       
/* 317 */       if (!listeColPTable.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName())) {
/*     */ 
/*     */ 
/*     */         
/* 321 */         liste = getFromListe(e, cnx);
/*     */       }
/*     */       else {
/*     */         
/* 325 */         liste = (Champ[])listeColPTable.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */       } 
/* 327 */       if (liste == null) return null; 
/* 328 */       for (int i = 0; i < liste.length; i++) {
/*     */         
/* 330 */         if (liste[i].getNomColonne().compareToIgnoreCase(col) == 0) {
/* 331 */           return liste[i];
/*     */         }
/*     */       } 
/* 334 */       return null;
/* 335 */     } catch (Exception ex) {
/* 336 */       ex.printStackTrace();
/* 337 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Champ getChamp(ClassMAPTable e, String col) throws Exception {
/* 347 */     Connection cnx = null;
/*     */     try {
/* 349 */       Champ[] liste = null;
/*     */ 
/*     */       
/* 352 */       if (!listeColPTable.containsKey(e.getNomTable() + e.getNomTableSelect() + e.getClassName())) {
/*     */ 
/*     */         
/* 355 */         cnx = (new UtilDB()).GetConn();
/* 356 */         liste = getFromListe(e, cnx);
/*     */       }
/*     */       else {
/*     */         
/* 360 */         liste = (Champ[])listeColPTable.get(e.getNomTable() + e.getNomTableSelect() + e.getClassName());
/*     */       } 
/* 362 */       for (int i = 0; i < liste.length; i++) {
/*     */         
/* 364 */         if (liste[i].getNomColonne().compareToIgnoreCase(col) == 0) {
/* 365 */           return liste[i];
/*     */         }
/*     */       } 
/* 368 */       return null;
/* 369 */     } catch (Exception ex) {
/* 370 */       ex.printStackTrace();
/* 371 */       return null;
/*     */     }
/*     */     finally {
/*     */       
/* 375 */       if (cnx != null) cnx.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vector getChampFromTable(String nomT, Connection c) throws Exception {
/* 387 */     Statement st = null;
/* 388 */     ResultSet dr = null;
/*     */     try {
/* 390 */       String comande = "SELECT * FROM INFORMATION_SCHEMA.COLUMNS where upper(table_Name) = upper('" + nomT + "') order by ordinal_position asc";
/* 391 */       st = c.createStatement();
/* 392 */       dr = st.executeQuery(comande);
/* 393 */       Vector<Champ> retour = new Vector();
/* 394 */       int i = 0;
/* 395 */       while (dr.next()) {
/* 396 */         Champ champ = new Champ(dr.getString("column_name"), dr.getString("data_type"), dr.getInt("character_maximum_length"), dr.getInt("numeric_precision"));
/* 397 */         retour.add(champ);
/* 398 */         i++;
/*     */       } 
/* 400 */       Champ temp = new Champ("nombrepargroupe", "NUMBER", 10, 0);
/*     */       
/* 402 */       return retour;
/* 403 */     } catch (Exception ex) {
/* 404 */       throw ex;
/*     */     } finally {
/* 406 */       if (st != null) {
/* 407 */         st.close();
/*     */       }
/* 409 */       if (dr != null) dr.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ListeColonneTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */