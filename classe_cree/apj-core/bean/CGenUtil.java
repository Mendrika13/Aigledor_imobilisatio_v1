/*      */ package bean;
/*      */ 
/*      */ import historique.MapHistorique;
/*      */ import java.lang.reflect.Array;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.InvocationTargetException;
/*      */ import java.lang.reflect.Method;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.HashMap;
/*      */ import java.util.Vector;
/*      */ import java.util.regex.Pattern;
/*      */ import org.postgis.PGgeometry;
/*      */ import utilitaire.Parametre;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Utilitaire;
/*      */ import utilitaire.UtilitaireString;
/*      */ import web.servlet.DateAutoComplete;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CGenUtil
/*      */ {
/*      */   public static String getListeChampPage(ClassMAPTable e, Connection c) throws Exception {
/*   39 */     String retour = "";
/*   40 */     Champ[] liste = ListeColonneTable.getFromListe(e, c);
/*   41 */     if (liste.length == 0) {
/*   42 */       throw new Exception("Table non existante");
/*      */     }
/*   44 */     retour = liste[0].getNomColonne();
/*   45 */     for (int i = 1; i < liste.length; i++) {
/*   46 */       retour = retour + "," + liste[i].getNomColonne();
/*      */     }
/*   48 */     return retour;
/*      */   }
/*      */   
/*      */   public static Object[] getValFromEntete(ClassMAPTable e, String[] entete) throws Exception {
/*   52 */     Object[] results = new Object[entete.length];
/*   53 */     for (int i = 0; i < entete.length; i++) {
/*   54 */       System.out.println("Test entete" + entete[i]);
/*   55 */       results[i] = getValeurFieldByMethod(e, entete[i]);
/*      */     } 
/*      */     
/*   58 */     return results;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getListeChampGroupeSomme(String[] groupe, String[] somme) throws Exception {
/*   68 */     if (groupe == null || groupe.length == 0) {
/*   69 */       return "*";
/*      */     }
/*   71 */     String retour = groupe[0];
/*   72 */     for (int i = 1; i < groupe.length; i++) {
/*   73 */       if (groupe[i] != null && groupe[i].compareToIgnoreCase("") != 0 && groupe[i].compareToIgnoreCase("-") != 0 && 
/*   74 */         !groupeDejaPresent(retour, groupe[i])) {
/*   75 */         retour = retour + "," + groupe[i];
/*      */       }
/*      */     } 
/*   78 */     if (somme == null) {
/*   79 */       return retour;
/*      */     }
/*   81 */     for (int j = 0; j < somme.length; j++) {
/*   82 */       if (somme[j] != null && somme[j].compareToIgnoreCase("") != 0 && somme[j].compareToIgnoreCase("-") != 0) {
/*   83 */         retour = retour + ", sum(" + somme[j] + ") as " + somme[j];
/*      */       }
/*      */     } 
/*   86 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean groupeDejaPresent(String listeColonnes, String colonne) {
/*   96 */     String[] colonnes = listeColonnes.split(",");
/*   97 */     for (int i = 0; i < colonnes.length; i++) {
/*   98 */       if (colonnes[i] != null && colonnes[i].trim().compareToIgnoreCase(colonne) == 0) {
/*   99 */         return true;
/*      */       }
/*      */     } 
/*  102 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getListeChampGroupeSimple(String[] groupe, String[] somme) throws Exception {
/*  112 */     if (groupe == null) {
/*  113 */       return "*";
/*      */     }
/*  115 */     String retour = groupe[0];
/*  116 */     for (int i = 1; i < groupe.length; i++) {
/*  117 */       if (groupe[i] != null && groupe[i].compareToIgnoreCase("") != 0 && groupe[i].compareToIgnoreCase("-") != 0 && 
/*  118 */         !groupeDejaPresent(retour, groupe[i])) {
/*  119 */         retour = retour + "," + groupe[i];
/*      */       }
/*      */     } 
/*  122 */     if (somme == null) {
/*  123 */       return retour;
/*      */     }
/*  125 */     for (int j = 0; j < somme.length; j++) {
/*  126 */       if (somme[j] != null && somme[j].compareToIgnoreCase("") != 0 && somme[j].compareToIgnoreCase("-") != 0) {
/*  127 */         retour = retour + ", " + somme[j];
/*      */       }
/*      */     } 
/*  130 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[] calculSommeNombreGroupe(String selectInterne, String[] nomColSomme, Connection c) throws Exception {
/*  141 */     ResultSet dr = null;
/*      */     try {
/*  143 */       String param = null;
/*  144 */       if (nomColSomme == null || nomColSomme.length == 0) {
/*  145 */         param = "SELECT COUNT(*) FROM (" + selectInterne + ") as x";
/*      */       } else {
/*  147 */         param = "SELECT " + getColonneSomme(nomColSomme) + ",COUNT(*) FROM (" + selectInterne + ") as x";
/*      */       } 
/*  149 */       Statement st = c.createStatement(1004, 1007);
/*  150 */       dr = st.executeQuery(param);
/*  151 */       double[] retour = null;
/*  152 */       if (nomColSomme == null) {
/*  153 */         retour = new double[1];
/*      */       } else {
/*  155 */         retour = new double[nomColSomme.length + 1];
/*      */       } 
/*  157 */       dr.next();
/*  158 */       int i = 0;
/*  159 */       for (i = 0; i < retour.length - 1; i++) {
/*  160 */         retour[i] = dr.getDouble(i + 1);
/*      */       }
/*  162 */       retour[i] = dr.getDouble(i + 1);
/*  163 */       return retour;
/*  164 */     } catch (Exception s) {
/*  165 */       s.printStackTrace();
/*  166 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*  168 */       if (dr != null) {
/*  169 */         dr.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[] calculSommeNombre(ClassMAPTable e, String apresWhere, String[] numChampDaty, String[] daty, String[] nomColSomme, Connection c) throws Exception {
/*  185 */     ResultSet dr = null;
/*  186 */     Statement st = null;
/*      */     try {
/*  188 */       String param = null;
/*  189 */       if (apresWhere != null && apresWhere.compareToIgnoreCase("") != 0) apresWhere = apresWhere.split("order by")[0]; 
/*  190 */       if (nomColSomme == null) {
/*  191 */         param = "SELECT COUNT(*) FROM " + e.getNomTableSelect() + " WHERE " + makeWhere(e, c) + " " + makeWhereIntervalle(e, numChampDaty, daty) + " " + apresWhere;
/*      */       } else {
/*  193 */         param = "SELECT " + getColonneSomme(nomColSomme) + ",COUNT(*) FROM " + e.getNomTableSelect() + " WHERE " + makeWhere(e, c) + " " + makeWhereIntervalle(e, numChampDaty, daty) + " " + apresWhere;
/*      */       } 
/*      */ 
/*      */       
/*  197 */       st = c.createStatement(1004, 1007);
/*  198 */       dr = st.executeQuery(param);
/*  199 */       double[] retour = null;
/*  200 */       if (nomColSomme == null) {
/*  201 */         retour = new double[1];
/*      */       } else {
/*  203 */         retour = new double[nomColSomme.length + 1];
/*      */       } 
/*  205 */       dr.next();
/*  206 */       int i = 0;
/*  207 */       for (i = 0; i < retour.length - 1; i++) {
/*  208 */         retour[i] = dr.getDouble(i + 1);
/*      */       }
/*  210 */       retour[i] = dr.getDouble(i + 1);
/*  211 */       return retour;
/*  212 */     } catch (Exception s) {
/*  213 */       s.printStackTrace();
/*  214 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*  216 */       if (st != null) {
/*  217 */         st.close();
/*      */       }
/*  219 */       if (dr != null) {
/*  220 */         dr.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[] calculSommeNombre(ClassMAPTable e, String req, String apresWhere, String[] numChampDaty, String[] daty, String[] nomColSomme, Connection c) throws Exception {
/*  236 */     ResultSet dr = null;
/*  237 */     Statement st = null;
/*      */     try {
/*  239 */       String param = null;
/*  240 */       if (apresWhere != null && apresWhere.compareToIgnoreCase("") != 0) apresWhere = apresWhere.split("order by")[0]; 
/*  241 */       if (nomColSomme == null) {
/*  242 */         param = "SELECT COUNT(*) FROM (" + req + ") as x WHERE " + makeWhere(e, c) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/*      */       } else {
/*  244 */         param = "SELECT " + getColonneSomme(nomColSomme) + ",COUNT(*) FROM (" + req + ") as x WHERE " + makeWhere(e, c) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/*      */       } 
/*  246 */       st = c.createStatement(1004, 1007);
/*  247 */       dr = st.executeQuery(param);
/*  248 */       double[] retour = null;
/*  249 */       if (nomColSomme == null) {
/*  250 */         retour = new double[1];
/*      */       } else {
/*  252 */         retour = new double[nomColSomme.length + 1];
/*      */       } 
/*  254 */       dr.next();
/*  255 */       int i = 0;
/*  256 */       for (i = 0; i < retour.length - 1; i++) {
/*  257 */         retour[i] = dr.getDouble(i + 1);
/*      */       }
/*  259 */       retour[i] = dr.getDouble(i + 1);
/*  260 */       return retour;
/*  261 */     } catch (Exception s) {
/*  262 */       s.printStackTrace();
/*  263 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*  265 */       if (st != null) {
/*  266 */         st.close();
/*      */       }
/*  268 */       if (dr != null) {
/*  269 */         dr.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getColonneSomme(String[] listeCol) {
/*  279 */     if (listeCol == null || listeCol.length == 0) {
/*  280 */       return "0";
/*      */     }
/*  282 */     String retour = "sum(" + listeCol[0] + ")";
/*  283 */     for (int i = 1; i < listeCol.length; i++) {
/*  284 */       retour = retour + ",sum(" + listeCol[i] + ")";
/*      */     }
/*  286 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makePK(ClassMAPTable e, Connection c) {
/*  296 */     int maxSeq = Utilitaire.getMaxSeq(e.getNomProcedureSequence());
/*  297 */     String nombre = Utilitaire.completerInt(e.getLonguerClePrimaire(), maxSeq);
/*  298 */     return e.getINDICE_PK() + nombre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable saveWithPKSeq(ClassMAPTable e, Connection c) throws Exception {
/*  308 */     makePK(e, c);
/*  309 */     return save(e, c);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable save(ClassMAPTable e) throws Exception {
/*  318 */     Connection c = null;
/*      */     try {
/*  320 */       c = (new UtilDB()).GetConn();
/*  321 */       return save(e, c);
/*  322 */     } catch (Exception ex) {
/*  323 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  325 */       if (c != null) {
/*  326 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int insertBatch(ClassMAPTable[] liste, Connection c) throws Exception {
/*  339 */     Statement cmd = null;
/*      */     
/*      */     try {
/*  342 */       cmd = c.createStatement();
/*  343 */       for (ClassMAPTable obj : liste) {
/*      */         
/*  345 */         obj.construirePK(c);
/*  346 */         String req = obj.getComandeInsert(c);
/*  347 */         cmd.addBatch(req);
/*      */       } 
/*  349 */       return (cmd.executeBatch()).length;
/*      */     }
/*  351 */     catch (Exception e) {
/*      */       
/*  353 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/*  357 */       if (cmd != null) cmd.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int updateBatch(ClassMAPTable[] liste, Connection c) throws Exception {
/*  362 */     Statement cmd = null;
/*      */     
/*      */     try {
/*  365 */       cmd = c.createStatement();
/*  366 */       for (ClassMAPTable obj : liste) {
/*      */         
/*  368 */         String req = obj.getComandeUpdate(c);
/*  369 */         cmd.addBatch(req);
/*      */       } 
/*  371 */       return (cmd.executeBatch()).length;
/*      */     }
/*  373 */     catch (Exception e) {
/*      */       
/*  375 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/*  379 */       if (cmd != null) cmd.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static ClassMAPTable save(ClassMAPTable e, Connection c) throws Exception {
/*      */     try {
/*  385 */       Statement cmd = null;
/*  386 */       Champ[] listeC = ListeColonneTable.getFromListe(e, c);
/*      */       
/*  388 */       String comande = "insert into " + e.getNomTable() + " values (";
/*  389 */       comande = comande + "'" + getValeurFieldByMethod(e, listeC[0].getNomColonne()) + "'";
/*  390 */       for (int i = 1; i < listeC.length; i++) {
/*  391 */         comande = comande + ",";
/*  392 */         if (getValeurFieldByMethod(e, listeC[i].getNomColonne()) == null) {
/*  393 */           comande = comande + " null ";
/*      */         } else {
/*  395 */           comande = comande + "'" + getValeurFieldByMethod(e, listeC[i].getNomColonne()) + "'";
/*      */         } 
/*      */       } 
/*  398 */       comande = comande + ")";
/*  399 */       cmd = c.createStatement();
/*      */       
/*  401 */       cmd.executeUpdate(comande);
/*  402 */       return e;
/*  403 */     } catch (Exception ex) {
/*  404 */       ex.printStackTrace();
/*  405 */       throw new Exception(ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercher(ClassMAPTable e, String[] colInt, String[] valInt, String apresWhere) throws Exception {
/*  418 */     Connection c = null;
/*      */     try {
/*  420 */       c = (new UtilDB()).GetConn();
/*  421 */       return rechercher(e, colInt, valInt, c, apresWhere);
/*  422 */     } catch (Exception ex) {
/*  423 */       ex.printStackTrace();
/*  424 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  426 */       if (c != null) {
/*  427 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Object rechercherSimple(String requete, Connection c) throws Exception {
/*  433 */     ResultSet dr = null;
/*  434 */     Statement cmd = null;
/*  435 */     boolean ifconnnull = false;
/*  436 */     Object val = null;
/*      */     try {
/*  438 */       if (c == null) {
/*  439 */         c = (new UtilDB()).GetConn();
/*  440 */         ifconnnull = true;
/*      */       } 
/*  442 */       cmd = c.createStatement(1004, 1008);
/*  443 */       dr = cmd.executeQuery(requete);
/*  444 */       if (dr.next()) {
/*  445 */         val = dr.getObject(1);
/*      */       }
/*  447 */     } catch (Exception x) {
/*  448 */       x.printStackTrace();
/*  449 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  451 */       if (dr != null) {
/*  452 */         dr.close();
/*      */       }
/*  454 */       if (cmd != null) {
/*  455 */         cmd.close();
/*      */       }
/*  457 */       if (ifconnnull && c != null) {
/*  458 */         c.close();
/*      */       }
/*      */     } 
/*  461 */     return val;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercher(ClassMAPTable e, String requete) throws Exception {
/*  473 */     Connection c = null;
/*      */     try {
/*  475 */       c = (new UtilDB()).GetConn();
/*  476 */       return rechercher(e, requete, c);
/*  477 */     } catch (Exception ex) {
/*  478 */       ex.printStackTrace();
/*  479 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  481 */       if (c != null)
/*  482 */         c.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static ClassMere getMereAvecFille(ClassMere crt, Connection c, String nTableFille) throws Exception {
/*  487 */     boolean estOuvert = false;
/*  488 */     ClassMere ret = null;
/*      */     
/*      */     try {
/*  491 */       if (c == null) {
/*      */         
/*  493 */         c = (new UtilDB()).GetConn();
/*  494 */         estOuvert = true;
/*      */       } 
/*  496 */       ret = (ClassMere)crt.getById(crt.getTuppleID(), null, c);
/*  497 */       ClassMAPTable cfille = (ClassFille)Class.forName(ret.getNomClasseFille()).newInstance();
/*  498 */       String nt = cfille.getNomTable();
/*  499 */       if (nTableFille != null && nTableFille.compareToIgnoreCase("") != 0) nt = nTableFille; 
/*  500 */       ClassFille[] cf = ret.getFille(nt, c, "");
/*  501 */       ret.setFille(cf);
/*      */     }
/*  503 */     catch (Exception e) {
/*      */       
/*  505 */       e.printStackTrace();
/*  506 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/*  510 */       if (estOuvert == true && c != null) c.close(); 
/*      */     } 
/*  512 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercher(ClassMAPTable e, String requete, Connection c) throws Exception {
/*  523 */     ResultSet dr = null;
/*  524 */     Statement cmd = null;
/*  525 */     boolean ifconnnull = false;
/*      */     try {
/*  527 */       if (c == null) {
/*  528 */         c = (new UtilDB()).GetConn();
/*  529 */         ifconnnull = true;
/*      */       } 
/*  531 */       cmd = c.createStatement(1004, 1008);
/*  532 */       dr = cmd.executeQuery(requete);
/*  533 */       return transformeDataReader(dr, e, c);
/*  534 */     } catch (Exception x) {
/*  535 */       x.printStackTrace();
/*  536 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  538 */       if (dr != null) {
/*  539 */         dr.close();
/*      */       }
/*  541 */       if (cmd != null) {
/*  542 */         cmd.close();
/*      */       }
/*  544 */       if (ifconnnull && c != null) {
/*  545 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercher(ClassMAPTable e, String requete, String[] nomColSomme) throws Exception {
/*  558 */     Connection c = null;
/*      */     try {
/*  560 */       c = (new UtilDB()).GetConn();
/*  561 */       return rechercher(e, requete, c, nomColSomme);
/*  562 */     } catch (Exception ex) {
/*  563 */       ex.printStackTrace();
/*  564 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  566 */       if (c != null) {
/*  567 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercher(ClassMAPTable e, String requete, Connection c, String[] nomColSomme) throws Exception {
/*  581 */     ResultSet dr = null;
/*  582 */     Statement cmd = null;
/*  583 */     boolean ifconnnull = false;
/*      */     try {
/*  585 */       if (c == null) {
/*  586 */         c = (new UtilDB()).GetConn();
/*  587 */         ifconnnull = true;
/*      */       } 
/*  589 */       cmd = c.createStatement(1004, 1008);
/*  590 */       dr = cmd.executeQuery(requete);
/*  591 */       Object[] resultat = transformeDataReader(dr, e, c);
/*  592 */       double[] somme = calculSommeNombreGroupe(requete, nomColSomme, c);
/*  593 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*  594 */       return rs;
/*      */     }
/*  596 */     catch (Exception x) {
/*  597 */       x.printStackTrace();
/*  598 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  600 */       if (dr != null) {
/*  601 */         dr.close();
/*      */       }
/*  603 */       if (cmd != null) {
/*  604 */         cmd.close();
/*      */       }
/*  606 */       if (ifconnnull && c != null) {
/*  607 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static HashMap<String, Vector> rechercher2D(ClassMAPTable e, String[] colInt, String[] valInt, String attr2D, Connection c, String apresWhere) throws Exception {
/*  623 */     ResultSet dr = null;
/*  624 */     Statement cmd = null;
/*  625 */     boolean ifconnnull = false;
/*      */     try {
/*  627 */       if (c == null) {
/*  628 */         c = (new UtilDB()).GetConn();
/*  629 */         ifconnnull = true;
/*      */       } 
/*  631 */       String comandeInterne = "select * from " + e.getNomTableSelect();
/*      */       
/*  633 */       if (apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) apresWhere = " order by " + attr2D + " asc"; 
/*  634 */       comandeInterne = comandeInterne + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere;
/*      */ 
/*      */       
/*  637 */       cmd = c.createStatement(1004, 1008);
/*  638 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/*  639 */         System.out.println("Requete select rechercher : " + comandeInterne); 
/*  640 */       dr = cmd.executeQuery(comandeInterne);
/*  641 */       HashMap<String, Vector> ret = transformeDataReader2D(dr, e, attr2D, c);
/*      */       
/*  643 */       return ret;
/*  644 */     } catch (Exception x) {
/*  645 */       x.printStackTrace();
/*  646 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  648 */       if (dr != null) {
/*  649 */         dr.close();
/*      */       }
/*  651 */       if (cmd != null) {
/*  652 */         cmd.close();
/*      */       }
/*  654 */       if (ifconnnull && c != null) {
/*  655 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercher(ClassMAPTable e, String[] colInt, String[] valInt, Connection c, String apresWhere) throws Exception {
/*  670 */     ResultSet dr = null;
/*  671 */     Statement cmd = null;
/*  672 */     boolean ifconnnull = false;
/*      */     try {
/*  674 */       apresWhere = castLikeNumerique(e, apresWhere, c);
/*  675 */       if (c == null) {
/*  676 */         c = (new UtilDB()).GetConn();
/*  677 */         ifconnnull = true;
/*      */       } 
/*  679 */       String comandeInterne = "select * from " + e.getNomTableSelect();
/*  680 */       comandeInterne = comandeInterne + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere;
/*  681 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/*  682 */         System.out.println("Requete select rechercher : " + comandeInterne); 
/*  683 */       cmd = c.createStatement();
/*  684 */       dr = cmd.executeQuery(comandeInterne);
/*  685 */       Object[] ret = transformeDataReader(dr, e, c);
/*  686 */       return ret;
/*  687 */     } catch (Exception x) {
/*  688 */       x.printStackTrace();
/*  689 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  691 */       if (dr != null) {
/*  692 */         dr.close();
/*      */       }
/*  694 */       if (cmd != null) {
/*  695 */         cmd.close();
/*      */       }
/*  697 */       if (ifconnnull && c != null) {
/*  698 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercherPrecis(ClassMAPTable e, String[] colInt, String[] valInt, Connection c, String apresWhere) throws Exception {
/*  714 */     ResultSet dr = null;
/*  715 */     Statement cmd = null;
/*  716 */     boolean ifconnnull = false;
/*      */     try {
/*  718 */       if (c == null) {
/*  719 */         c = (new UtilDB()).GetConn();
/*  720 */         ifconnnull = true;
/*      */       } 
/*  722 */       String comandeInterne = "select * from " + e.getNomTableSelect();
/*  723 */       comandeInterne = comandeInterne + " where " + makeWherePrecis(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere;
/*  724 */       cmd = c.createStatement();
/*  725 */       dr = cmd.executeQuery(comandeInterne);
/*  726 */       Object[] ret = transformeDataReader(dr, e, c);
/*  727 */       return ret;
/*  728 */     } catch (Exception x) {
/*  729 */       x.printStackTrace();
/*  730 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  732 */       if (dr != null) {
/*  733 */         dr.close();
/*      */       }
/*  735 */       if (cmd != null) {
/*  736 */         cmd.close();
/*      */       }
/*  738 */       if (ifconnnull && c != null) {
/*  739 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercherANDOR(ClassMAPTable e, String[] colInt, String[] valInt, Connection c, String[] colOr, String[][] valOr, String apresWhere) throws Exception {
/*  757 */     ResultSet dr = null;
/*  758 */     Statement cmd = null;
/*      */     try {
/*  760 */       String comandeInterne = "select * from " + e.getNomTableSelect();
/*      */       
/*  762 */       comandeInterne = comandeInterne + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " and (" + makeOr(colOr, valOr) + ") " + apresWhere;
/*      */ 
/*      */       
/*  765 */       cmd = c.createStatement(1004, 1008);
/*  766 */       dr = cmd.executeQuery(comandeInterne);
/*  767 */       return transformeDataReader(dr, e, c);
/*  768 */     } catch (Exception x) {
/*  769 */       x.printStackTrace();
/*  770 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/*  772 */       if (dr != null) {
/*  773 */         dr.close();
/*      */       }
/*  775 */       if (cmd != null) {
/*  776 */         cmd.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String colOrdre, String ordre) throws Exception {
/*  794 */     Connection c = null;
/*      */     try {
/*  796 */       c = (new UtilDB()).GetConn();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  801 */       if (colOrdre != null && colOrdre.compareToIgnoreCase("") != 0) {
/*  802 */         apresWhere = apresWhere + " order by " + colOrdre + " " + ordre;
/*      */       }
/*  804 */       return rechercherPage(e, colInt, valInt, numPage, apresWhere, nomColSomme, c);
/*  805 */     } catch (Exception ex) {
/*  806 */       ex.printStackTrace();
/*  807 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  809 */       if (c != null) {
/*  810 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme) throws Exception {
/*  826 */     Connection c = null;
/*      */     try {
/*  828 */       c = (new UtilDB()).GetConn();
/*  829 */       return rechercherPage(e, colInt, valInt, numPage, apresWhere, nomColSomme, c);
/*  830 */     } catch (Exception ex) {
/*  831 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  833 */       if (c != null) {
/*  834 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String requete, int numPage, String[] nomColSomme, int nbPage) throws Exception {
/*  849 */     Connection c = null;
/*      */     try {
/*  851 */       c = (new UtilDB()).GetConn();
/*  852 */       return rechercherPage(e, requete, numPage, nomColSomme, c, nbPage);
/*  853 */     } catch (Exception ex) {
/*  854 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  856 */       if (c != null) {
/*  857 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherParCritere(ClassMAPTable e, String apresWhere) throws Exception {
/*  869 */     Connection c = null;
/*      */     try {
/*  871 */       c = (new UtilDB()).GetConn();
/*  872 */       return rechercherPCritere(e, apresWhere, c);
/*  873 */     } catch (Exception ex) {
/*  874 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  876 */       if (c != null) {
/*  877 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] copierPartiel(Object[] o, int iInf, int iSup) {
/*  889 */     Object[] retour = new Object[iSup - iInf + 1];
/*  890 */     for (int i = iInf; i < iSup || i < o.length; i++) {
/*  891 */       retour[i] = o[i];
/*      */     }
/*  893 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] separerOrderBy(String apresWhere) {
/*  901 */     String[] retour = new String[2];
/*  902 */     retour[0] = "";
/*  903 */     retour[1] = apresWhere;
/*  904 */     char[] cv = apresWhere.toCharArray();
/*  905 */     if (apresWhere == null || apresWhere.compareTo("") == 0);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  910 */     for (int i = 0; i < cv.length; i++) {
/*  911 */       if (UtilitaireString.testMotDansUnePhrase(apresWhere, i, "order") == true) {
/*  912 */         retour[0] = apresWhere.substring(0, i);
/*  913 */         retour[1] = apresWhere.substring(i, apresWhere.length());
/*  914 */         return retour;
/*      */       } 
/*      */     } 
/*  917 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String requete, int numPage, String[] nomColSomme, String apresWhere, Connection c, int nbPage) throws Exception {
/*  931 */     boolean estOuvert = false;
/*  932 */     ResultSet dr = null;
/*  933 */     Statement st = null;
/*      */     try {
/*  935 */       if (c == null) {
/*      */         
/*  937 */         c = (new UtilDB()).GetConn();
/*  938 */         estOuvert = true;
/*      */       } 
/*  940 */       int npp = 0;
/*  941 */       if (nbPage <= 1) {
/*  942 */         npp = Parametre.getNbParPage();
/*      */       } else {
/*  944 */         npp = nbPage;
/*      */       } 
/*  946 */       if (numPage == 0) numPage = 1; 
/*  947 */       int indiceInf = npp * (numPage - 1) + 1;
/*  948 */       int indiceSup = npp * numPage;
/*  949 */       String commande = "select * from (select dt.*,ROW_NUMBER() OVER () AS r from (" + requete + ") dt where " + makeWhere(e, c) + " " + apresWhere + ") x  where x.r between " + indiceInf + " and " + indiceSup;
/*  950 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/*  951 */         System.out.println("Requete select rechercher Page : " + commande); 
/*  952 */       st = c.createStatement(1004, 1007);
/*  953 */       dr = st.executeQuery(commande);
/*      */ 
/*      */       
/*  956 */       e.setRequete(commande);
/*  957 */       Object[] resultat = transformeDataReader(dr, e, c);
/*  958 */       double[] somme = calculSommeNombre(e, requete, apresWhere, null, null, nomColSomme, c);
/*  959 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*  960 */       return rs;
/*      */     }
/*  962 */     catch (Exception ex) {
/*  963 */       ex.printStackTrace();
/*  964 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/*  966 */       if (c != null && estOuvert == true) c.close(); 
/*  967 */       if (dr != null) {
/*  968 */         dr.close();
/*      */       }
/*  970 */       if (st != null) {
/*  971 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String requete, int numPage, String[] nomColSomme, Connection c, int nbPage) throws Exception {
/*  987 */     ResultSet dr = null;
/*  988 */     Statement st = null;
/*      */     try {
/*  990 */       int npp = 0;
/*  991 */       if (nbPage <= 0) {
/*  992 */         npp = Parametre.getNbParPage();
/*      */       } else {
/*  994 */         npp = nbPage;
/*      */       } 
/*  996 */       int indiceInf = npp * (numPage - 1);
/*  997 */       String commande = "select * from (" + requete + ") as qc offset " + indiceInf + " limit " + npp + "";
/*  998 */       st = c.createStatement(1004, 1007);
/*  999 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1000 */         System.out.println("Requete select rechercher Page : " + commande); 
/* 1001 */       dr = st.executeQuery(commande);
/* 1002 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 1003 */       double[] somme = calculSommeNombre(e, "", null, null, nomColSomme, c);
/* 1004 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/* 1005 */       return rs;
/*      */     }
/* 1007 */     catch (Exception ex) {
/* 1008 */       ex.printStackTrace();
/* 1009 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1011 */       if (dr != null) {
/* 1012 */         dr.close();
/*      */       }
/* 1014 */       if (st != null) {
/* 1015 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageMax(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int nbPage) throws Exception {
/* 1033 */     ResultSet dr = null;
/* 1034 */     Statement st = null;
/*      */     try {
/* 1036 */       apresWhere = castLikeNumerique(e, apresWhere, c);
/* 1037 */       int npp = 0;
/* 1038 */       if (nbPage <= 0) {
/* 1039 */         npp = 50;
/*      */       } else {
/* 1041 */         npp = nbPage;
/*      */       } 
/* 1043 */       if (apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) {
/* 1044 */         String colOrdre = e.getAttributIDName();
/* 1045 */         String ordre = "DESC";
/* 1046 */         apresWhere = " order by " + colOrdre + " " + ordre;
/*      */       } 
/*      */ 
/*      */       
/* 1050 */       int indiceInf = npp * (numPage - 1) + 1;
/* 1051 */       int indiceSup = npp * numPage;
/* 1052 */       String comande = "select * from (select " + getListeChampPage(e, c) + " from (select * from " + e.getNomTableSelect() + " where " + makeWhere(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + ") as A ) as B limit " + npp;
/*      */ 
/*      */       
/* 1055 */       st = c.createStatement(1004, 1007);
/* 1056 */       dr = st.executeQuery(comande);
/* 1057 */       Object[] resultat = transformeDataReader(dr, e, c);
/*      */       
/* 1059 */       double[] somme = calculSommeNombre(e, apresWhere, colInt, valInt, nomColSomme, c);
/* 1060 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */ 
/*      */       
/* 1063 */       return rs;
/* 1064 */     } catch (Exception ex) {
/* 1065 */       ex.printStackTrace();
/* 1066 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1068 */       if (dr != null) {
/* 1069 */         dr.close();
/*      */       }
/* 1071 */       if (st != null) {
/* 1072 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageMaxSansRecap(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int nbPage) throws Exception {
/* 1091 */     ResultSet dr = null;
/* 1092 */     Statement st = null;
/*      */     try {
/* 1094 */       apresWhere = castLikeNumerique(e, apresWhere, c);
/* 1095 */       int npp = 0;
/* 1096 */       if (nbPage <= 0) {
/* 1097 */         npp = 50;
/*      */       } else {
/* 1099 */         npp = nbPage;
/*      */       } 
/* 1101 */       if (apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) {
/* 1102 */         String colOrdre = e.getAttributIDName();
/* 1103 */         String ordre = "DESC";
/* 1104 */         apresWhere = " order by " + colOrdre + " " + ordre;
/*      */       } 
/* 1106 */       int indiceInf = npp * (numPage - 1) + 1;
/* 1107 */       int indiceSup = npp * numPage;
/* 1108 */       String comande = "select * from (select " + getListeChampPage(e, c) + " from (select * from " + e.getNomTableSelect() + " where " + makeWhere(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + ") as A ) as B limit " + indiceSup;
/*      */ 
/*      */       
/* 1111 */       st = c.createStatement(1004, 1007);
/* 1112 */       dr = st.executeQuery(comande);
/* 1113 */       Object[] resultat = transformeDataReader(dr, e, c);
/*      */ 
/*      */ 
/*      */       
/* 1117 */       double[] somme = null;
/* 1118 */       if (nomColSomme == null) {
/* 1119 */         somme = new double[1];
/*      */       } else {
/* 1121 */         somme = new double[nomColSomme.length + 1];
/*      */       } 
/* 1123 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */ 
/*      */       
/* 1126 */       return rs;
/* 1127 */     } catch (Exception ex) {
/* 1128 */       ex.printStackTrace();
/* 1129 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1131 */       if (dr != null) {
/* 1132 */         dr.close();
/*      */       }
/* 1134 */       if (st != null) {
/* 1135 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int nbPage) throws Exception {
/* 1153 */     ResultSet dr = null;
/* 1154 */     Statement st = null;
/*      */     try {
/* 1156 */       apresWhere = castLikeNumerique(e, apresWhere, c);
/* 1157 */       int npp = 0;
/* 1158 */       if (nbPage <= 0) {
/* 1159 */         if (nbPage == -2) {
/*      */           
/* 1161 */           double[] sommeNeg = { 0.0D };
/* 1162 */           Object[] valiny = rechercher(e, colInt, valInt, c, apresWhere);
/* 1163 */           return new ResultatEtSomme(valiny, sommeNeg);
/* 1164 */         }  npp = Parametre.getNbParPage();
/*      */       } else {
/* 1166 */         npp = nbPage;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1174 */       int indiceInf = npp * (numPage - 1);
/* 1175 */       String comande = "select " + getListeChampPage(e, c) + " from " + e.getNomTableSelect() + " where " + makeWhere(e) + makeWhereIntervalle(e, colInt, valInt) + " " + apresWhere + " offset " + indiceInf + " limit " + npp;
/* 1176 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1177 */         System.out.println("Requete select rechercher Page : " + comande); 
/* 1178 */       st = c.createStatement(1003, 1007);
/* 1179 */       st.setFetchSize(500);
/*      */ 
/*      */       
/* 1182 */       dr = st.executeQuery(comande);
/*      */       
/* 1184 */       e.setRequete(comande);
/* 1185 */       Object[] resultat = transformeDataReader(dr, e, c);
/*      */       
/* 1187 */       double[] somme = calculSommeNombre(e, apresWhere, colInt, valInt, nomColSomme, c);
/*      */       
/* 1189 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */ 
/*      */       
/* 1192 */       return rs;
/* 1193 */     } catch (Exception ex) {
/* 1194 */       ex.printStackTrace();
/* 1195 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1197 */       if (dr != null) {
/* 1198 */         dr.close();
/*      */       }
/* 1200 */       if (st != null) {
/* 1201 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, Connection c, int nbPage) throws Exception {
/* 1218 */     ResultSet dr = null;
/* 1219 */     Statement st = null;
/*      */     try {
/* 1221 */       int npp = 0;
/* 1222 */       if (nbPage <= 0) {
/* 1223 */         if (nbPage == -2) {
/*      */           
/* 1225 */           double[] sommeNeg = { 0.0D };
/* 1226 */           return rechercher(e, colInt, valInt, c, apresWhere);
/* 1227 */         }  npp = Parametre.getNbParPage();
/*      */       } else {
/* 1229 */         npp = nbPage;
/*      */       } 
/* 1231 */       int indiceInf = npp * (numPage - 1) + 1;
/* 1232 */       int indiceSup = npp * numPage;
/* 1233 */       String comande = "select * from (select " + getListeChampPage(e, c) + ",rowNum as r from (select * from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + ")) where r between " + indiceInf + " and " + indiceSup;
/* 1234 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1235 */         System.out.println("Requete select rechercher Page : " + comande); 
/* 1236 */       st = c.createStatement(1004, 1007);
/* 1237 */       dr = st.executeQuery(comande);
/*      */       
/* 1239 */       return transformeDataReader(dr, e, c);
/* 1240 */     } catch (Exception ex) {
/* 1241 */       ex.printStackTrace();
/* 1242 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1244 */       if (dr != null) {
/* 1245 */         dr.close();
/*      */       }
/* 1247 */       if (st != null) {
/* 1248 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, int nbPage) throws Exception {
/* 1264 */     Connection c = null;
/*      */     try {
/* 1266 */       c = (new UtilDB()).GetConn();
/* 1267 */       return rechercherPage(e, colInt, valInt, numPage, apresWhere, c, nbPage);
/*      */     }
/* 1269 */     catch (Exception ex) {
/* 1270 */       ex.printStackTrace();
/*      */     } finally {
/* 1272 */       if (c != null) {
/* 1273 */         c.close();
/*      */       }
/*      */     } 
/* 1276 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherCritere(ClassMAPTable e, String apresWhere, Connection c) throws Exception {
/* 1287 */     ResultSet dr = null;
/* 1288 */     Statement st = null;
/*      */     try {
/* 1290 */       String comande = "select * from " + e.getNomTableSelect() + " where " + apresWhere;
/* 1291 */       st = c.createStatement(1004, 1007);
/* 1292 */       dr = st.executeQuery(comande);
/* 1293 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 1294 */       ResultatEtSomme rs = new ResultatEtSomme(resultat);
/* 1295 */       return rs;
/* 1296 */     } catch (Exception ex) {
/* 1297 */       ex.printStackTrace();
/* 1298 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 1300 */       if (dr != null) {
/* 1301 */         dr.close();
/*      */       }
/* 1303 */       if (st != null) {
/* 1304 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c) throws Exception {
/* 1321 */     return rechercherPage(e, colInt, valInt, numPage, apresWhere, nomColSomme, c, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPCritere(ClassMAPTable e, String apresWhere, Connection c) throws Exception {
/* 1332 */     return rechercherCritere(e, apresWhere, c);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupe(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c) throws Exception {
/* 1350 */     return rechercherPageGroupe(e, groupe, sommeGroupe, colInt, valInt, numPage, apresWhere, nomColSomme, ordre, c, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupe(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa) throws Exception {
/* 1369 */     ResultSet dr = null;
/* 1370 */     Statement st = null;
/* 1371 */     boolean ouvertInterne = false; try {
/*      */       int npp;
/* 1373 */       e.setMode("groupe");
/* 1374 */       if (c == null) {
/* 1375 */         c = (new UtilDB()).GetConn();
/* 1376 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 1379 */       if (nppa <= 0) {
/* 1380 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 1382 */         npp = nppa;
/*      */       } 
/* 1384 */       if ((apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) && (ordre == null || ordre.compareToIgnoreCase("") == 0)) {
/* 1385 */         boolean test = false;
/* 1386 */         String groupeInit = "";
/* 1387 */         for (String objet : groupe) {
/* 1388 */           if (objet.equalsIgnoreCase(e.getAttributIDName())) test = true; 
/* 1389 */           groupeInit = objet;
/*      */         } 
/* 1391 */         String colOrdre = test ? e.getAttributIDName() : groupeInit;
/* 1392 */         String ordre2 = "DESC";
/* 1393 */         ordre = " order by " + colOrdre + " " + ordre2;
/*      */       } 
/* 1395 */       int indiceInf = npp * (numPage - 1);
/* 1396 */       int indiceSup = npp * numPage;
/* 1397 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + ", COUNT(*) as nombrepargroupe from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + ordre;
/* 1398 */       String comande = "select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe from (" + selectInterne + ") as interne offset " + indiceInf + " limit " + npp;
/* 1399 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1400 */         System.out.println("Requete select rechercher Page Groupe : " + comande); 
/* 1401 */       st = c.createStatement(1004, 1007);
/* 1402 */       dr = st.executeQuery(comande);
/* 1403 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 1404 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 1405 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 1407 */       return rs;
/* 1408 */     } catch (Exception ex) {
/* 1409 */       ex.printStackTrace();
/* 1410 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/*      */       
/* 1413 */       if (dr != null) {
/* 1414 */         dr.close();
/*      */       }
/* 1416 */       if (st != null) {
/* 1417 */         st.close();
/*      */       }
/* 1419 */       if (ouvertInterne == true && c != null) {
/* 1420 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupe(ClassMAPTable e, String req, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa) throws Exception {
/* 1442 */     ResultSet dr = null;
/* 1443 */     Statement st = null;
/* 1444 */     boolean ouvertInterne = false; try {
/*      */       int npp;
/* 1446 */       e.setMode("groupe");
/* 1447 */       if (c == null) {
/* 1448 */         c = (new UtilDB()).GetConn();
/* 1449 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 1452 */       if (nppa <= 0) {
/* 1453 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 1455 */         npp = nppa;
/*      */       } 
/* 1457 */       if ((apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) && (ordre == null || ordre.compareToIgnoreCase("") == 0)) {
/* 1458 */         boolean test = false;
/* 1459 */         String groupeInit = "";
/* 1460 */         for (String objet : groupe) {
/* 1461 */           if (objet.equalsIgnoreCase(e.getAttributIDName())) test = true; 
/* 1462 */           groupeInit = objet;
/*      */         } 
/* 1464 */         String colOrdre = test ? e.getAttributIDName() : groupeInit;
/* 1465 */         String ordre2 = "DESC";
/* 1466 */         ordre = " order by " + colOrdre + " " + ordre2;
/*      */       } 
/* 1468 */       int indiceInf = npp * (numPage - 1) + 1;
/* 1469 */       int indiceSup = npp * numPage;
/* 1470 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + ", COUNT(*) as nombrepargroupe from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + ordre;
/* 1471 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe,rowNum as r from (" + selectInterne + ")) where r between " + indiceInf + " and " + indiceSup;
/* 1472 */       if (req != null && !req.equalsIgnoreCase("")) comande = req; 
/* 1473 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1474 */         System.out.println("Requete select rechercher Page Groupe : " + comande); 
/* 1475 */       st = c.createStatement(1004, 1007);
/* 1476 */       dr = st.executeQuery(comande);
/* 1477 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 1478 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 1479 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 1481 */       return rs;
/* 1482 */     } catch (Exception ex) {
/* 1483 */       ex.printStackTrace();
/* 1484 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/*      */       
/* 1487 */       if (dr != null) {
/* 1488 */         dr.close();
/*      */       }
/* 1490 */       if (st != null) {
/* 1491 */         st.close();
/*      */       }
/* 1493 */       if (ouvertInterne == true && c != null) {
/* 1494 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static ResultatEtSomme rechercherPageGroupeMoyenneCompte(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] moygroupe, String[] cptgroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa) throws Exception {
/* 1517 */     ResultSet dr = null;
/* 1518 */     Statement st = null;
/* 1519 */     boolean ouvertInterne = false; try {
/*      */       int npp;
/* 1521 */       if (c == null) {
/* 1522 */         c = (new UtilDB()).GetConn();
/* 1523 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 1526 */       if (nppa <= 0) {
/* 1527 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 1529 */         npp = nppa;
/*      */       } 
/* 1531 */       if ((apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) && (ordre == null || ordre.compareToIgnoreCase("") == 0)) {
/* 1532 */         String colOrdre = e.getAttributIDName();
/* 1533 */         String ordre2 = "DESC";
/* 1534 */         apresWhere = " order by " + colOrdre + " " + ordre2;
/*      */       } 
/* 1536 */       int indiceInf = npp * (numPage - 1) + 1;
/* 1537 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + " from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + ordre;
/* 1538 */       String comande = "select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe from (" + selectInterne + ") offset " + indiceInf + " limit " + npp;
/*      */       
/* 1540 */       st = c.createStatement(1004, 1007);
/* 1541 */       dr = st.executeQuery(comande);
/* 1542 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 1543 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 1544 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 1546 */       return rs;
/* 1547 */     } catch (Exception ex) {
/* 1548 */       ex.printStackTrace();
/* 1549 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 1551 */       if (ouvertInterne == true && c != null) {
/* 1552 */         c.close();
/*      */       }
/* 1554 */       if (dr != null) {
/* 1555 */         dr.close();
/*      */       }
/* 1557 */       if (st != null) {
/* 1558 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setValChamp(ClassMAPTable e, Field nomChamp, Object valeur) throws Exception {
/*      */     PGgeometry[] arrayOfPGgeometry;
/* 1571 */     String nomMethode = "set" + Utilitaire.convertDebutMajuscule(nomChamp.getName());
/* 1572 */     Class[] paramT = { nomChamp.getType() };
/* 1573 */     Object[] args = { valeur };
/*      */     try {
/* 1575 */       if (valeur != null)
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1591 */         if (nomMethode.compareTo("setGeom") == 0) {
/* 1592 */           PGgeometry[] lpg = new PGgeometry[1];
/* 1593 */           lpg[0] = new PGgeometry();
/* 1594 */           if (valeur != null && valeur.toString().compareTo("") != 0) {
/*      */             try {
/* 1596 */               if (valeur.getClass().getName().compareTo("java.lang.String") == 0) {
/* 1597 */                 if (((String)valeur).compareTo("") != 0) {
/* 1598 */                   lpg[0] = new PGgeometry((String)valeur);
/*      */                 }
/*      */               } else {
/* 1601 */                 lpg[0] = (PGgeometry)valeur;
/*      */               }
/*      */             
/* 1604 */             } catch (SQLException ex) {
/* 1605 */               throw new Exception("Coordonnees invalides.");
/*      */             } 
/*      */           }
/* 1608 */           arrayOfPGgeometry = lpg;
/*      */         } 
/* 1610 */         Object object = e.getClass().getMethod(nomMethode, paramT).invoke(e, (Object[])arrayOfPGgeometry);
/*      */       }
/*      */     
/* 1613 */     } catch (NoSuchMethodException ex) {
/* 1614 */       Method[] list = e.getClass().getMethods();
/* 1615 */       for (int i = 0; i < list.length; i++) {
/*      */         
/* 1617 */         if (list[i].getName().compareToIgnoreCase(nomMethode) == 0) {
/* 1618 */           list[i].invoke(e, (Object[])arrayOfPGgeometry);
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/* 1623 */     } catch (InvocationTargetException x) {
/* 1624 */       throw new Exception(x.getTargetException().getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getValeurInsert(ClassMAPTable e, String nomChamp) throws Exception {
/* 1637 */     Object o = getMethod(e, nomChamp).invoke(e, new Object[0]);
/* 1638 */     String retour = null;
/* 1639 */     Object oret = null;
/* 1640 */     if (o != null) oret = getMethod(e, nomChamp).invoke(e, new Object[0]); 
/* 1641 */     if (oret != null) retour = oret.toString(); 
/* 1642 */     if (retour != null && retour.isEmpty()) retour = null; 
/* 1643 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Method getMethod(ClassMAPTable e, String nomChamp) throws Exception {
/* 1653 */     String nomMethode = "get" + Utilitaire.convertDebutMajuscule(nomChamp);
/* 1654 */     Method ret = null;
/*      */     try {
/* 1656 */       ret = e.getClass().getDeclaredMethod(nomMethode, null);
/* 1657 */       return ret;
/* 1658 */     } catch (NoSuchMethodException ex) {
/* 1659 */       Method[] list = ListeColonneTable.getMethodListeHeritage(e);
/* 1660 */       for (int i = 0; i < list.length; i++) {
/* 1661 */         if (list[i].getName().compareToIgnoreCase(nomMethode) == 0) {
/* 1662 */           ret = list[i];
/* 1663 */           return ret;
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1668 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object getValeurFieldByMethod(ClassMAPTable e, String nomChamp) throws Exception {
/* 1678 */     String nomMethode = "get" + Utilitaire.convertDebutMajuscule(nomChamp);
/* 1679 */     Object ret = null;
/*      */     try {
/* 1681 */       ret = e.getClass().getMethod(nomMethode, null).invoke(e, null);
/* 1682 */       return ret;
/* 1683 */     } catch (NoSuchMethodException ex) {
/* 1684 */       Method[] list = e.getClass().getMethods();
/* 1685 */       for (int i = 0; i < list.length; i++) {
/* 1686 */         if (list[i].getName().compareToIgnoreCase(nomMethode) == 0) {
/* 1687 */           ret = list[i].invoke(e, null);
/* 1688 */           return ret;
/*      */         } 
/*      */       } 
/* 1691 */       throw new Exception("Methode non trouve " + nomMethode);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object getMethodDynamiqueAvecConn(ClassMAPTable e, String user, String nomMethode, Connection c) throws Exception {
/* 1703 */     Object ret = null;
/* 1704 */     Class[] typ = { String.class, Connection.class };
/* 1705 */     Object[] args = { user, c };
/* 1706 */     Method m = null;
/*      */     try {
/* 1708 */       m = e.getClass().getMethod(nomMethode, typ);
/* 1709 */       ret = m.invoke(e, args);
/* 1710 */       return ret;
/*      */     }
/* 1712 */     catch (NoSuchMethodException ex) {
/* 1713 */       Method[] list = e.getClass().getMethods();
/* 1714 */       for (int i = 0; i < list.length; i++) {
/* 1715 */         if (list[i].getName().compareToIgnoreCase(nomMethode) == 0) {
/* 1716 */           m = list[i];
/*      */           break;
/*      */         } 
/*      */       } 
/* 1720 */       ret = m.invoke(e, args);
/* 1721 */       if (ret == null) throw new Exception("Methode non trouve " + nomMethode); 
/* 1722 */       return ret;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object getValeurFieldByMethod(ClassMAPTable e, Field g) throws Exception {
/* 1734 */     return getValeurFieldByMethod(e, g.getName());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeWhereIntervalle(String[] numChamp, String[] val) throws Exception {
/* 1744 */     String retour = "";
/* 1745 */     if (numChamp == null) return ""; 
/* 1746 */     for (int i = 0; i < numChamp.length; i++) {
/* 1747 */       String champ = numChamp[i];
/* 1748 */       String vMin = (val != null && val.length > 2 * i) ? val[2 * i] : null;
/* 1749 */       String vMax = (val != null && val.length > 2 * i + 1) ? val[2 * i + 1] : null;
/*      */       
/* 1751 */       boolean hasMin = (vMin != null && !vMin.trim().isEmpty());
/* 1752 */       boolean hasMax = (vMax != null && !vMax.trim().isEmpty());
/*      */       
/* 1754 */       String champUpper = (champ == null) ? "" : champ.toUpperCase();
/* 1755 */       boolean isChampDate = (champUpper.contains("DATE") || champUpper.contains("DATY"));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1761 */       boolean isChampHeure = (champUpper.contains("HEURE") || champUpper.contains("TIME") || champUpper.contains("HORA") || (hasMin && vMin.contains(":")) || (hasMax && vMax.contains(":")));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1767 */       boolean isChampNombre = (champUpper.contains("NOMBRE") || champUpper.contains("MONTANT") || champUpper.contains("CHIFFRE") || champUpper.contains("NOTE") || (hasMin && isStrictSqlNumber(normalizeNombreSql(vMin))) || (hasMax && isStrictSqlNumber(normalizeNombreSql(vMax))));
/* 1768 */       String vMinSql = vMin;
/* 1769 */       String vMaxSql = vMax;
/* 1770 */       boolean isValidMin = true;
/* 1771 */       boolean isValidMax = true;
/* 1772 */       if (hasMin) {
/* 1773 */         if (isChampHeure) {
/*      */           try {
/* 1775 */             vMinSql = Utilitaire.checkHeureFormat(vMin.trim());
/* 1776 */             isValidMin = true;
/* 1777 */           } catch (Exception ex) {
/* 1778 */             isValidMin = false;
/*      */           } 
/* 1780 */         } else if (isChampDate) {
/* 1781 */           isValidMin = Utilitaire.isValidDate(vMin.trim(), "dd/MM/yyyy");
/* 1782 */         } else if (isChampNombre) {
/* 1783 */           vMinSql = normalizeNombreSql(vMin);
/* 1784 */           isValidMin = isStrictSqlNumber(vMinSql);
/*      */         } else {
/* 1786 */           isValidMin = Utilitaire.isStringNumeric(vMin.trim());
/*      */         } 
/*      */       }
/* 1789 */       if (hasMax) {
/* 1790 */         if (isChampHeure) {
/*      */           try {
/* 1792 */             vMaxSql = Utilitaire.checkHeureFormat(vMax.trim());
/* 1793 */             isValidMax = true;
/* 1794 */           } catch (Exception ex) {
/* 1795 */             isValidMax = false;
/*      */           } 
/* 1797 */         } else if (isChampDate) {
/* 1798 */           isValidMax = Utilitaire.isValidDate(vMax.trim(), "dd/MM/yyyy");
/* 1799 */         } else if (isChampNombre) {
/* 1800 */           vMaxSql = normalizeNombreSql(vMax);
/* 1801 */           isValidMax = isStrictSqlNumber(vMaxSql);
/*      */         } else {
/* 1803 */           isValidMax = Utilitaire.isStringNumeric(vMax.trim());
/*      */         } 
/*      */       }
/* 1806 */       if ((hasMin && !isValidMin) || (hasMax && !isValidMax)) {
/* 1807 */         return " AND 1>2";
/*      */       }
/* 1809 */       String champSql = champ;
/*      */       
/* 1811 */       if (isChampHeure && (isChampDate || champUpper.contains("TIMESTAMP"))) {
/* 1812 */         champSql = "to_char(" + champ + ",'HH24:MI:SS')";
/*      */       }
/* 1814 */       if (hasMin) {
/* 1815 */         if (isChampNombre) {
/* 1816 */           retour = retour + " AND " + champSql + " >= " + vMinSql;
/*      */         } else {
/* 1818 */           retour = retour + " AND " + champSql + " >= '" + vMinSql + "'";
/*      */         } 
/*      */       }
/* 1821 */       if (hasMax) {
/* 1822 */         if (isChampNombre) {
/* 1823 */           retour = retour + " AND " + champSql + " <= " + vMaxSql;
/*      */         } else {
/* 1825 */           retour = retour + " AND " + champSql + " <= '" + vMaxSql + "'";
/*      */         } 
/*      */       }
/*      */     } 
/* 1829 */     return retour;
/*      */   }
/*      */   
/*      */   public static String makeWhereIntervalle(ClassMAPTable e, String[] numChamp, String[] val) throws Exception {
/* 1833 */     String retour = "";
/* 1834 */     if (numChamp == null) {
/* 1835 */       return "";
/*      */     }
/*      */     
/* 1838 */     for (int i = 0; i < numChamp.length; i++) {
/* 1839 */       String valSup, valInf; Champ c = ListeColonneTable.getChamp(e, numChamp[i]);
/* 1840 */       boolean estInfValide = (val[2 * i] != "");
/* 1841 */       boolean estSupValide = (val[2 * i + 1] != "");
/*      */       
/* 1843 */       String typeColonne = c.getTypeColonne().toUpperCase();
/* 1844 */       if (typeColonne.equals("DATE") || typeColonne.startsWith("TIMESTAMP")) {
/*      */         
/* 1846 */         valInf = "TO_DATE('" + val[2 * i] + "','DD-MM-YYYY')";
/* 1847 */         valSup = "TO_DATE('" + val[2 * i + 1] + "','DD-MM-YYYY')";
/*      */       }
/*      */       else {
/*      */         
/* 1851 */         valInf = "'" + val[2 * i] + "'";
/* 1852 */         valSup = "'" + val[2 * i + 1] + "'";
/*      */       } 
/* 1854 */       if (estInfValide == true && !estSupValide) {
/* 1855 */         retour = retour + " AND " + numChamp[i] + " >= " + valInf;
/*      */       }
/* 1857 */       if (!estInfValide && estSupValide == true) {
/* 1858 */         retour = retour + " AND " + numChamp[i] + " <= " + valSup;
/*      */       }
/* 1860 */       if (estInfValide == true && estSupValide == true) {
/* 1861 */         retour = retour + " AND " + numChamp[i] + " >= " + valInf + " AND " + numChamp[i] + " <= " + valSup;
/*      */       }
/*      */     } 
/* 1864 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String normalizeNombreSql(String nombre) {
/* 1875 */     if (nombre == null) return null; 
/* 1876 */     String t = nombre.trim();
/*      */     
/* 1878 */     t = t.replace(' ', ' ');
/* 1879 */     t = t.replace(" ", "");
/*      */     
/* 1881 */     if (t.indexOf(',') >= 0 && t.indexOf('.') >= 0) {
/* 1882 */       t = t.replace(".", "");
/* 1883 */       t = t.replace(',', '.');
/*      */     } else {
/* 1885 */       t = t.replace(',', '.');
/*      */     } 
/* 1887 */     return t;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean isStrictSqlNumber(String s) {
/* 1895 */     if (s == null) return false; 
/* 1896 */     String t = s.trim();
/* 1897 */     if (t.isEmpty()) return false; 
/* 1898 */     return t.matches("[-+]?\\d+(\\.\\d+)?");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Field getField(ClassMAPTable ec, String nomChamp) throws ClassMAPTableException {
/*      */     try {
/* 1910 */       Field[] fieldlist = ListeColonneTable.getFieldListeHeritage(ec);
/* 1911 */       for (int i = 0; i < fieldlist.length; i++) {
/* 1912 */         if (fieldlist[i].getName().compareToIgnoreCase(nomChamp) == 0) {
/* 1913 */           return fieldlist[i];
/*      */         }
/*      */       } 
/* 1916 */       return null;
/* 1917 */     } catch (Exception e) {
/* 1918 */       throw new ClassMAPTableException(e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Field[] getFieldList(ClassMAPTable ec) throws ClassMAPTableException {
/*      */     try {
/* 1929 */       Class<?> cls = ec.getClass();
/* 1930 */       Field[] retour = new Field[ec.getNombreChamp()];
/* 1931 */       Field[] fieldlist = cls.getDeclaredFields();
/* 1932 */       for (int i = 0; i < fieldlist.length; i++)
/*      */       {
/* 1934 */         retour[i] = fieldlist[i];
/*      */       }
/* 1936 */       return retour;
/* 1937 */     } catch (Exception e) {
/* 1938 */       throw new ClassMAPTableException(e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeOr(String[] ch, String[][] valOr) throws Exception {
/* 1949 */     String retour = " ";
/* 1950 */     if (ch == null || ch.length == 0 || valOr == null || valOr.length == 0) {
/* 1951 */       return " 1<2";
/*      */     }
/* 1953 */     String or = "";
/* 1954 */     for (int k = 0; k < ch.length; k++) {
/* 1955 */       for (int j = 0; j < (valOr[k]).length; j++) {
/* 1956 */         if (j > 0) {
/* 1957 */           or = " or ";
/*      */         }
/* 1959 */         retour = retour + or + " upper(" + ch[k] + ") like upper('" + Utilitaire.replaceChar(valOr[k][j]) + "')";
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1964 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String castLikeNumerique(ClassMAPTable e, String apresWhere, Connection c) throws Exception {
/* 1978 */     if (apresWhere == null || apresWhere.toLowerCase().indexOf("like") < 0) {
/* 1979 */       return apresWhere;
/*      */     }
/* 1981 */     Champ[] ch = ListeColonneTable.getFromListe(e, c);
/* 1982 */     for (int k = 0; k < ch.length; k++) {
/* 1983 */       String type = ch[k].getNomClasse().getType().getName();
/* 1984 */       boolean testNombre = (type.compareToIgnoreCase("double") == 0 || type.compareToIgnoreCase("int") == 0 || type.compareToIgnoreCase("short") == 0 || type.compareToIgnoreCase("float") == 0 || type.compareToIgnoreCase("long") == 0 || (type.startsWith("java.lang.") && (type.endsWith("Integer") || type.endsWith("Double") || type.endsWith("Float") || type.endsWith("Short") || type.endsWith("Long"))) || type.compareToIgnoreCase("java.math.BigDecimal") == 0);
/* 1985 */       if (testNombre) {
/* 1986 */         String nom = Pattern.quote(ch[k].getNomClasse().getName());
/* 1987 */         apresWhere = apresWhere.replaceAll("(?i)(?<![\\w:])(" + nom + ")(\\s+like\\b)", "$1::text$2");
/*      */       } 
/*      */     } 
/* 1990 */     return apresWhere;
/*      */   }
/*      */   
/*      */   private static String makeConditionRechercheExacte(String nomAttribut, Object valeur) {
/* 1994 */     String valeurSql = valeur.toString().replace("'", "''");
/* 1995 */     return " and upper(" + nomAttribut + ") like upper('" + valeurSql + "')";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeWhere(ClassMAPTable e) throws Exception {
/* 2005 */     String retour = "1<2";
/* 2006 */     Champ[] ch = ListeColonneTable.getFromListe(e, null);
/* 2007 */     for (int k = 0; k < ch.length; k++) {
/*      */ 
/*      */       
/* 2010 */       Object valeurk = getValeurFieldByMethod(e, ch[k].getNomClasse().getName());
/* 2011 */       boolean testDaty = (ch[k].getTypeColonne().compareToIgnoreCase("timestamp") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("DATE") == 0);
/*      */       
/* 2013 */       boolean testNombre = (ch[k].getNomClasse().getType().getName().compareToIgnoreCase("number") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("double") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("int") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("short") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("float") == 0);
/* 2014 */       if (!testNombre && !testDaty && valeurk != null && valeurk.toString().compareToIgnoreCase("") != 0 && valeurk.toString().compareToIgnoreCase("%") != 0)
/*      */       {
/*      */         
/* 2017 */         if (e.isRecherchePrecis(ch[k].getNomClasse().getName())) {
/* 2018 */           retour = retour + makeConditionRechercheExacte(ch[k].getNomClasse().getName(), valeurk);
/*      */         }
/* 2020 */         else if (ch[k].getNomColonne().compareToIgnoreCase("id") == 0) {
/* 2021 */           retour = retour + " and " + ch[k].getNomClasse().getName() + "::text like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */         } else {
/*      */           
/* 2024 */           retour = retour + " and upper(" + ch[k].getNomClasse().getName() + "::text) like upper('%" + Utilitaire.replaceChar(valeurk.toString()) + "%')";
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2031 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeWhereUpper(ClassMAPTable e) throws Exception {
/* 2040 */     String retour = "1<2";
/* 2041 */     Champ[] ch = ListeColonneTable.getFromListe(e, null);
/* 2042 */     for (int k = 0; k < ch.length; k++) {
/*      */       
/* 2044 */       Object valeurk = getValeurFieldByMethod(e, ch[k].getNomClasse().getName());
/* 2045 */       boolean testDaty = (ch[k].getTypeColonne().compareToIgnoreCase("timestamp") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("DATE") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("time without time zone") == 0);
/* 2046 */       boolean testNombre = (ch[k].getTypeColonne().compareToIgnoreCase("decimal") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("number") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("numeric") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("double") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("bigint") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("smallint") == 0);
/* 2047 */       if (!testNombre && !testDaty && valeurk != null && valeurk.toString().compareToIgnoreCase("") != 0 && valeurk.toString().compareToIgnoreCase("%") != 0)
/*      */       {
/* 2049 */         if (e.isRecherchePrecis(ch[k].getNomClasse().getName())) {
/* 2050 */           retour = retour + makeConditionRechercheExacte(ch[k].getNomClasse().getName(), valeurk);
/*      */         }
/* 2052 */         else if (ch[k].getNomColonne().compareToIgnoreCase("id") == 0) {
/* 2053 */           retour = retour + " and " + ch[k].getNomClasse().getName() + " like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */         } else {
/*      */           
/* 2056 */           retour = retour + " and " + ch[k].getNomClasse().getName() + " like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2063 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeWhere(ClassMAPTable e, Connection con) throws Exception {
/*      */     try {
/* 2076 */       String retour = "1<2";
/* 2077 */       Champ[] ch = ListeColonneTable.getFromListe(e, con);
/* 2078 */       for (int k = 0; k < ch.length; k++) {
/*      */         
/* 2080 */         Object valeurk = getValeurFieldByMethod(e, ch[k].getNomClasse().getName());
/* 2081 */         boolean testDaty = (ch[k].getTypeColonne().compareToIgnoreCase("timestamp") == 0 || ch[k].getTypeColonne().compareToIgnoreCase("DATE") == 0);
/* 2082 */         boolean testNombre = (ch[k].getNomClasse().getType().getName().compareToIgnoreCase("number") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("double") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("int") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("short") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("float") == 0);
/* 2083 */         if (!testNombre && !testDaty && valeurk != null && valeurk.toString().compareToIgnoreCase("") != 0 && valeurk.toString().compareToIgnoreCase("%") != 0)
/*      */         {
/* 2085 */           if (e.isRecherchePrecis(ch[k].getNomClasse().getName())) {
/* 2086 */             retour = retour + makeConditionRechercheExacte(ch[k].getNomClasse().getName(), valeurk);
/*      */           }
/* 2088 */           else if (e.getAttributIDName() != null && e.getAttributIDName().compareToIgnoreCase("") != 0 && ch[k].getNomColonne().compareToIgnoreCase(e.getAttributIDName()) == 0) {
/* 2089 */             retour = retour + " and " + ch[k].getNomClasse().getName() + "::text like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */           } else {
/*      */             
/* 2092 */             String val = Utilitaire.replaceChar(valeurk.toString()).replace("'", "''");
/* 2093 */             retour = retour + " and upper(" + ch[k].getNomClasse().getName() + "::text) like upper('%" + val + "%')";
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 2099 */       return retour;
/* 2100 */     } catch (Exception ex) {
/* 2101 */       ex.printStackTrace();
/* 2102 */       throw new Exception("Erreur makewhere : " + ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeWherePrecis(ClassMAPTable e, Connection con) throws Exception {
/*      */     try {
/* 2116 */       String retour = "1<2";
/* 2117 */       Champ[] ch = ListeColonneTable.getFromListe(e, con);
/* 2118 */       for (int k = 0; k < ch.length; k++) {
/*      */         
/* 2120 */         Object valeurk = getValeurFieldByMethod(e, ch[k].getNomClasse().getName());
/* 2121 */         boolean testDaty = (ch[k].getNomClasse().getType().toString() == "System.DateTime");
/* 2122 */         boolean testNombre = (ch[k].getNomClasse().getType().getName().compareToIgnoreCase("double") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("int") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("short") == 0);
/* 2123 */         if (!testNombre && !testDaty && valeurk != null && valeurk.toString().compareToIgnoreCase("") != 0 && valeurk.toString().compareToIgnoreCase("%") != 0)
/*      */         {
/* 2125 */           if (ch[k].getNomColonne().compareToIgnoreCase("id") == 0) {
/* 2126 */             retour = retour + " and " + ch[k].getNomClasse().getName() + " like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */           }
/*      */           else {
/*      */             
/* 2130 */             retour = retour + " and " + ch[k].getNomClasse().getName() + " like '" + Utilitaire.replaceChar(valeurk.toString()) + "'";
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2137 */       return retour;
/* 2138 */     } catch (Exception ex) {
/* 2139 */       ex.printStackTrace();
/* 2140 */       throw new Exception("Erreur makewhere : " + ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] transformeDataReader(ResultSet dr, ClassMAPTable e, Connection c, int iInf, int iSup) throws Exception {
/* 2154 */     Vector<ClassMAPTable> retour = new Vector();
/* 2155 */     String nomTable = e.getNomTableSelect();
/* 2156 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2157 */     int ii = 0;
/* 2158 */     while (dr.next()) {
/* 2159 */       if (ii >= iInf && ii <= iSup) {
/* 2160 */         Object o = Class.forName(e.getClassName()).newInstance();
/* 2161 */         ClassMAPTable ex = (ClassMAPTable)o;
/* 2162 */         ex.setMode("select");
/* 2163 */         for (int i = 0; i < listeChamp.length; i++) {
/*      */           try {
/* 2165 */             int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2166 */           } catch (SQLException sq) {}
/*      */ 
/*      */           
/* 2169 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/*      */         } 
/*      */         
/* 2172 */         if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2173 */         else { ex.setNomTable(e.getNomTable()); }
/* 2174 */          retour.add(ex);
/*      */       } 
/* 2176 */       ii++;
/*      */     } 
/* 2178 */     Object[] temp = (Object[])Array.newInstance(((ClassMAPTable)e.getClass().newInstance()).getClass(), retour.size());
/* 2179 */     retour.copyInto(temp);
/* 2180 */     return temp;
/*      */   }
/*      */   public static Object[] transformeDataReaderOracle(ResultSet dr, ClassMAPTable e, Connection c, int iInf, int iSup) throws Exception {
/* 2183 */     Vector<ClassMAPTable> retour = new Vector();
/* 2184 */     String nomTable = e.getNomTableSelect();
/* 2185 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2186 */     int ii = 0;
/* 2187 */     while (dr.next()) {
/* 2188 */       if (ii >= iInf && ii <= iSup) {
/* 2189 */         Object o = Class.forName(e.getClassName()).newInstance();
/* 2190 */         ClassMAPTable ex = (ClassMAPTable)o;
/* 2191 */         ex.setMode("select");
/* 2192 */         for (int i = 0; i < listeChamp.length; i++) {
/*      */           try {
/* 2194 */             int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2195 */           } catch (SQLException sq) {}
/*      */ 
/*      */           
/* 2198 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/*      */         } 
/*      */ 
/*      */         
/* 2202 */         if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2203 */         else { ex.setNomTable(e.getNomTable()); }
/* 2204 */          retour.add(ex);
/*      */       } 
/* 2206 */       ii++;
/*      */     } 
/* 2208 */     Object[] temp = (Object[])Array.newInstance(((ClassMAPTable)e.getClass().newInstance()).getClass(), retour.size());
/* 2209 */     retour.copyInto(temp);
/* 2210 */     return temp;
/*      */   }
/*      */   
/*      */   public static HashMap<String, Vector> transformeDataReader2D(ResultSet dr, ClassMAPTable e, String attr2D, Connection c) throws Exception {
/* 2214 */     Vector retour = new Vector();
/* 2215 */     Vector retour2D = new Vector();
/* 2216 */     String nomTable = e.getNomTableSelect();
/* 2217 */     String ancienneValeur = "tsy mitovy yyyyyyy yyy";
/* 2218 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2219 */     int compteur = 0;
/*      */     
/* 2221 */     HashMap<String, Vector> map = new HashMap<>();
/*      */     
/* 2223 */     while (dr.next()) {
/*      */       String key;
/* 2225 */       Object o = Class.forName(e.getClassName()).newInstance();
/* 2226 */       ClassMAPTable ex = (ClassMAPTable)o;
/* 2227 */       ex.setMode("select");
/* 2228 */       for (int i = 0; i < listeChamp.length; i++) {
/*      */         try {
/* 2230 */           int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2231 */         } catch (SQLException sq) {}
/*      */ 
/*      */ 
/*      */         
/* 2235 */         if ((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("integer") == 0) && listeChamp[i].getPrecision() == 32) {
/* 2236 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2238 */         if ((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("integer") == 0) && listeChamp[i].getPrecision() == 0 && listeChamp[i].getTypeJava().compareToIgnoreCase("org.postgis.PGgeometry") != 0) {
/* 2239 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2241 */         if (((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 && listeChamp[i].getPrecision() > 0 && listeChamp[i].getPrecision() != 32) || listeChamp[i].getTypeColonne().compareToIgnoreCase("FLOAT") == 0) && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0) {
/*      */           try {
/* 2243 */             setValChamp(ex, listeChamp[i].getNomClasse(), new Double(dr.getDouble(listeChamp[i].getNomColonne())));
/* 2244 */           } catch (Exception exxx) {
/* 2245 */             setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */           } 
/*      */         }
/*      */         
/* 2249 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("VARCHAR2") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("character varying") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("CHAR") == 0) {
/* 2250 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getString(listeChamp[i].getNomColonne()));
/*      */         }
/* 2252 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("DATE") == 0) {
/* 2253 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getDate(listeChamp[i].getNomColonne()));
/*      */         }
/* 2255 */         if (listeChamp[i].getTypeColonne().contains("Timestamp")) {
/* 2256 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getTimestamp(listeChamp[i].getNomColonne()));
/*      */         }
/*      */         
/* 2259 */         if (listeChamp[i].getTypeJava().contains("PGgeometry")) {
/* 2260 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/*      */         }
/*      */       } 
/*      */       
/* 2264 */       if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2265 */       else { ex.setNomTable(e.getNomTable()); }
/* 2266 */        Object valAttr2D = dr.getObject(attr2D);
/*      */       
/* 2268 */       if (valAttr2D instanceof Date) {
/* 2269 */         key = Utilitaire.formatterDaty((Date)valAttr2D);
/* 2270 */       } else if (valAttr2D instanceof Timestamp) {
/* 2271 */         key = Utilitaire.formatterDaty(new Date(((Timestamp)valAttr2D).getTime()));
/*      */       } else {
/* 2273 */         key = (valAttr2D != null) ? valAttr2D.toString() : "";
/*      */       } 
/* 2275 */       if (map.containsKey(key)) {
/* 2276 */         ((Vector<ClassMAPTable>)map.get(key)).add(ex); continue;
/*      */       } 
/* 2278 */       Vector<ClassMAPTable> v = new Vector();
/* 2279 */       v.add(ex);
/* 2280 */       map.put(key, v);
/*      */     } 
/*      */     
/* 2283 */     return map;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static HashMap<String, Vector> transformeDataReader2DOracle(ResultSet dr, ClassMAPTable e, String attr2D, Connection c) throws Exception {
/* 2296 */     Vector retour = new Vector();
/* 2297 */     Vector retour2D = new Vector();
/* 2298 */     String nomTable = e.getNomTableSelect();
/* 2299 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2300 */     int compteur = 0;
/*      */     
/* 2302 */     HashMap<String, Vector> map = new HashMap<>();
/*      */     
/* 2304 */     while (dr.next()) {
/*      */       
/* 2306 */       Object o = Class.forName(e.getClassName()).newInstance();
/* 2307 */       ClassMAPTable ex = (ClassMAPTable)o;
/* 2308 */       ex.setMode("select");
/* 2309 */       for (int i = 0; i < listeChamp.length; i++) {
/*      */         try {
/* 2311 */           int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2312 */         } catch (SQLException sq) {}
/*      */ 
/*      */         
/* 2315 */         setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/* 2316 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 && listeChamp[i].getPrecision() == 0 && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0)
/*      */         {
/* 2318 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2320 */         if (((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 && listeChamp[i].getPrecision() > 0) || listeChamp[i].getTypeColonne().compareToIgnoreCase("FLOAT") == 0) && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0) {
/* 2321 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Double(dr.getDouble(listeChamp[i].getNomColonne())));
/*      */         }
/* 2323 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("VARCHAR2") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("CHAR") == 0) {
/* 2324 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getString(listeChamp[i].getNomColonne()));
/*      */         }
/* 2326 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("DATE") == 0) {
/* 2327 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getDate(listeChamp[i].getNomColonne()));
/*      */         }
/* 2329 */         if (listeChamp[i].getTypeColonne().contains("Timestamp")) {
/* 2330 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getTimestamp(listeChamp[i].getNomColonne()));
/*      */         }
/*      */       } 
/*      */       
/* 2334 */       if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2335 */       else { ex.setNomTable(e.getNomTable()); }
/* 2336 */        if (map.containsKey(dr.getObject(attr2D).toString())) {
/* 2337 */         ((Vector<ClassMAPTable>)map.get(dr.getObject(attr2D).toString())).add(ex); continue;
/*      */       } 
/* 2339 */       Vector<ClassMAPTable> v = new Vector();
/* 2340 */       v.add(ex);
/* 2341 */       map.put(dr.getObject(attr2D).toString(), v);
/*      */     } 
/*      */     
/* 2344 */     return map;
/*      */   }
/*      */   
/*      */   public static Object[] transformeDataReader(ResultSet dr, ClassMAPTable e, Connection c) throws Exception {
/* 2348 */     Vector<ClassMAPTable> retour = new Vector();
/* 2349 */     String nomTable = e.getNomTableSelect();
/*      */     
/* 2351 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2352 */     while (dr.next()) {
/* 2353 */       Object o = Class.forName(e.getClassName()).newInstance();
/* 2354 */       ClassMAPTable ex = (ClassMAPTable)o;
/* 2355 */       ex.setMode("select");
/* 2356 */       for (int i = 0; i < listeChamp.length; i++) {
/*      */         try {
/* 2358 */           int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2359 */         } catch (SQLException sq) {}
/*      */ 
/*      */ 
/*      */         
/* 2363 */         if ((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("integer") == 0) && listeChamp[i].getPrecision() == 32) {
/* 2364 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2366 */         if ((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("integer") == 0) && listeChamp[i].getPrecision() == 0 && listeChamp[i].getTypeJava().compareToIgnoreCase("org.postgis.PGgeometry") != 0) {
/* 2367 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2369 */         if (((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 && listeChamp[i].getPrecision() > 0 && listeChamp[i].getPrecision() != 32) || listeChamp[i].getTypeColonne().compareToIgnoreCase("FLOAT") == 0) && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0) {
/*      */           try {
/* 2371 */             setValChamp(ex, listeChamp[i].getNomClasse(), new Double(dr.getDouble(listeChamp[i].getNomColonne())));
/* 2372 */           } catch (Exception exxx) {
/* 2373 */             setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */           } 
/*      */         }
/*      */         
/* 2377 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("VARCHAR2") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("character varying") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("CHAR") == 0) {
/* 2378 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getString(listeChamp[i].getNomColonne()));
/*      */         }
/* 2380 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("DATE") == 0) {
/* 2381 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getDate(listeChamp[i].getNomColonne()));
/*      */         }
/* 2383 */         if (listeChamp[i].getTypeColonne().contains("Timestamp")) {
/* 2384 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getTimestamp(listeChamp[i].getNomColonne()));
/*      */         }
/*      */         
/* 2387 */         if (listeChamp[i].getTypeJava().contains("PGgeometry")) {
/* 2388 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 2393 */       if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2394 */       else { ex.setNomTable(e.getNomTable()); }
/* 2395 */        retour.add(ex);
/*      */     } 
/* 2397 */     Object[] temp = (Object[])Array.newInstance(((ClassMAPTable)e.getClass().newInstance()).getClass(), retour.size());
/* 2398 */     retour.copyInto(temp);
/* 2399 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] transformeDataReaderOracle(ResultSet dr, ClassMAPTable e, Connection c) throws Exception {
/* 2410 */     Vector<ClassMAPTable> retour = new Vector();
/* 2411 */     String nomTable = e.getNomTableSelect();
/* 2412 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, c);
/* 2413 */     System.out.println("TABLE : " + nomTable);
/* 2414 */     while (dr.next()) {
/* 2415 */       Object o = Class.forName(e.getClassName()).newInstance();
/* 2416 */       ClassMAPTable ex = (ClassMAPTable)o;
/* 2417 */       ex.setMode("select");
/* 2418 */       for (int i = 0; i < listeChamp.length; i++) {
/*      */         try {
/* 2420 */           int j = dr.findColumn(listeChamp[i].getNomColonne());
/* 2421 */         } catch (SQLException sq) {}
/*      */ 
/*      */         
/* 2424 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("double precision") == 0) {
/* 2425 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Double(dr.getDouble(listeChamp[i].getNomColonne())));
/*      */         }
/*      */         
/* 2428 */         if ((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("integer") == 0) && listeChamp[i].getPrecision() == 32 && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0 && listeChamp[i].getTypeJava().compareToIgnoreCase("org.postgis.PGgeometry") != 0)
/*      */         {
/* 2430 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Integer(dr.getInt(listeChamp[i].getNomColonne())));
/*      */         }
/* 2432 */         if (((listeChamp[i].getTypeColonne().compareToIgnoreCase("NUMBER") == 0 && listeChamp[i].getPrecision() > 0 && listeChamp[i].getPrecision() != 32) || listeChamp[i].getTypeColonne().compareToIgnoreCase("FLOAT") == 0) && listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") != 0) {
/* 2433 */           setValChamp(ex, listeChamp[i].getNomClasse(), new Double(dr.getDouble(listeChamp[i].getNomColonne())));
/*      */         }
/* 2435 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("VARCHAR2") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("character varying") == 0 || listeChamp[i].getTypeColonne().compareToIgnoreCase("CHAR") == 0 || listeChamp[i].getTypeJava().compareToIgnoreCase("java.lang.String") == 0) {
/* 2436 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getString(listeChamp[i].getNomColonne()));
/*      */         }
/* 2438 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("DATE") == 0) {
/* 2439 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getDate(listeChamp[i].getNomColonne()));
/*      */         }
/* 2441 */         if (listeChamp[i].getTypeColonne().compareToIgnoreCase("time without time zone") == 0) {
/* 2442 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getTime(listeChamp[i].getNomColonne()));
/*      */         }
/* 2444 */         if (listeChamp[i].getTypeColonne().contains("Timestamp") || listeChamp[i].getTypeColonne().contains("timestamp without time zone")) {
/* 2445 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getTimestamp(listeChamp[i].getNomColonne()));
/*      */         }
/* 2447 */         if (listeChamp[i].getTypeJava().contains("PGgeometry")) {
/* 2448 */           setValChamp(ex, listeChamp[i].getNomClasse(), dr.getObject(listeChamp[i].getNomColonne()));
/*      */         }
/* 2450 */         System.out.println(listeChamp[i].getNomClasse() + " METY !!!!");
/*      */       } 
/*      */       
/* 2453 */       if (e.nomTableSelect != null && e.nomTableSelect.compareToIgnoreCase("") != 0) { ex.setNomTableSelect(e.getNomTableSelect()); }
/* 2454 */       else { ex.setNomTable(e.getNomTable()); }
/* 2455 */        retour.add(ex);
/*      */     } 
/*      */     
/* 2458 */     Object[] temp = (Object[])Array.newInstance(((ClassMAPTable)e.getClass().newInstance()).getClass(), retour.size());
/* 2459 */     retour.copyInto(temp);
/* 2460 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] saveWithoutPkRangHisto(ClassMAPTable e, ClassMAPTable histo, Connection c) throws Exception {
/* 2471 */     Connection cnx = null;
/* 2472 */     ClassMAPTable[] retour = new ClassMAPTable[2];
/*      */     try {
/* 2474 */       if (c == null) {
/* 2475 */         cnx = (new UtilDB()).GetConn();
/* 2476 */         cnx.setAutoCommit(false);
/* 2477 */         c = cnx;
/*      */       } 
/* 2479 */       retour[0] = saveWithoutPkRang(e, c);
/* 2480 */       retour[1] = saveWithoutPkRang(histo, c);
/* 2481 */       if (cnx != null) {
/* 2482 */         cnx.commit();
/*      */       }
/* 2484 */       return retour;
/* 2485 */     } catch (Exception ex) {
/* 2486 */       if (cnx != null) {
/* 2487 */         cnx.rollback();
/*      */       }
/* 2489 */       throw new Exception("ERREUR INSERT_TABLEtttttttttttttttttt " + ex.getMessage());
/*      */     } finally {
/* 2491 */       if (cnx != null) {
/* 2492 */         cnx.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] saveWithoutPkRangHisto(ClassMAPTable e, String refUser, Connection c) throws Exception {
/* 2505 */     MapHistorique histo = new MapHistorique(e.getNomTable(), "insert", refUser, e.getTuppleID());
/* 2506 */     return saveWithoutPkRangHisto(e, (ClassMAPTable)histo, c);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable saveWithoutPkRang(ClassMAPTable e, Connection c) throws Exception {
/* 2516 */     Connection cnx = null;
/*      */     try {
/* 2518 */       if (c == null) {
/* 2519 */         cnx = (new UtilDB()).GetConn();
/* 2520 */         c = cnx;
/*      */       } 
/* 2522 */       Champ[] listeC = ListeColonneTable.getFromListe(e, c);
/* 2523 */       String comande = "insert into " + e.getNomTable() + " values (";
/* 2524 */       comande = comande + "'" + getValeurInsert(e, listeC[0].getNomClasse().getName()) + "'";
/* 2525 */       for (int i = 1; i < listeC.length; i++) {
/* 2526 */         comande = comande + ",";
/* 2527 */         if (getValeurInsert(e, listeC[i].getNomClasse().getName()) == null) {
/* 2528 */           comande = comande + " null ";
/*      */         } else {
/* 2530 */           comande = comande + "'" + getValeurInsert(e, listeC[i].getNomClasse().getName()) + "'";
/*      */         } 
/*      */       } 
/* 2533 */       comande = comande + ")";
/* 2534 */       Statement st = c.createStatement();
/* 2535 */       st.executeUpdate(comande);
/* 2536 */       return e;
/* 2537 */     } catch (Exception ex) {
/* 2538 */       return null;
/*      */     } finally {
/* 2540 */       if (cnx != null) {
/* 2541 */         cnx.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherGroupe(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, String apresWhere, String[] nomColSomme, String ordre, Connection c) throws Exception {
/* 2561 */     e.setMode("select");
/* 2562 */     ResultSet dr = null;
/* 2563 */     Statement st = null;
/* 2564 */     boolean ouvertInterne = false;
/*      */     try {
/* 2566 */       if (c == null) {
/* 2567 */         c = (new UtilDB()).GetConn();
/* 2568 */         ouvertInterne = true;
/*      */       } 
/* 2570 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + " from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + ordre;
/* 2571 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + " from (" + selectInterne + "))";
/* 2572 */       st = c.createStatement(1004, 1007);
/* 2573 */       dr = st.executeQuery(comande);
/* 2574 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 2575 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 2576 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/* 2577 */       return rs;
/* 2578 */     } catch (Exception ex) {
/* 2579 */       ex.printStackTrace();
/* 2580 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 2582 */       if (ouvertInterne == true && c != null) {
/* 2583 */         c.close();
/*      */       }
/* 2585 */       if (dr != null) {
/* 2586 */         dr.close();
/*      */       }
/* 2588 */       if (st != null) {
/* 2589 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String makeWhereOr(ClassMAPTable e) throws Exception {
/* 2595 */     String retour = "1<2";
/* 2596 */     Champ[] ch = ListeColonneTable.getFromListe(e, null);
/* 2597 */     for (int k = 0; k < ch.length; k++) {
/* 2598 */       Object valeurk = getValeurFieldByMethod(e, ch[k].getNomClasse().getName());
/* 2599 */       boolean testDaty = (ch[k].getNomClasse().getType().toString() == "System.DateTime");
/* 2600 */       boolean testNombre = (ch[k].getNomClasse().getType().getName().compareToIgnoreCase("double") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("int") == 0 || ch[k].getNomClasse().getType().getName().compareToIgnoreCase("short") == 0);
/* 2601 */       if (!testNombre && !testDaty && valeurk != null && valeurk.toString().compareToIgnoreCase("") != 0 && valeurk.toString().compareToIgnoreCase("%") != 0) {
/* 2602 */         String temp = valeurk.toString();
/* 2603 */         if (e.isRecherchePrecis(ch[k].getNomClasse().getName())) {
/* 2604 */           retour = retour + makeConditionRechercheExacte(ch[k].getNomClasse().getName(), valeurk);
/*      */         } else {
/*      */           
/* 2607 */           String concat = "like ('";
/* 2608 */           String after = "')";
/* 2609 */           if (temp.lastIndexOf(",") != -1) {
/* 2610 */             concat = "in ('";
/* 2611 */             after = "')";
/*      */           } 
/* 2613 */           retour = retour + " and upper(" + ch[k].getNomClasse().getName() + ") " + concat + "" + valeurk.toString().toUpperCase() + "" + after;
/*      */         } 
/*      */       } 
/*      */     } 
/* 2617 */     return retour;
/*      */   }
/*      */   
/*      */   public static String getSelectNombreGroupe(ClassMAPTable e, String[] groupe, String groupby) {
/* 2621 */     String ret = "(select count(count(*)) from " + e.getNomTableSelect() + " where 1< 2";
/* 2622 */     for (String gr : groupe) {
/* 2623 */       ret = ret + " and upper(" + gr + ") like (p." + gr + ")";
/*      */     }
/* 2625 */     ret = ret + " group by " + groupby + ")";
/* 2626 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupeM(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa, String count) throws Exception {
/* 2648 */     ResultSet dr = null;
/* 2649 */     Statement st = null;
/* 2650 */     boolean ouvertInterne = false; try {
/*      */       int npp;
/* 2652 */       if (c == null) {
/* 2653 */         c = (new UtilDB()).GetConn();
/* 2654 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 2657 */       if (nppa <= 0) {
/* 2658 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 2660 */         npp = nppa;
/*      */       } 
/* 2662 */       int indiceInf = npp * (numPage - 1) + 1;
/* 2663 */       int indiceSup = npp * numPage;
/* 2664 */       String apresWR = "";
/* 2665 */       String orderby = "";
/* 2666 */       char[] ch = { ' ' };
/* 2667 */       String[] tabstr = Utilitaire.split(apresWhere, ch);
/* 2668 */       int tmp = 0;
/* 2669 */       for (int i = 0; i < tabstr.length; i++) {
/*      */         
/* 2671 */         if (tabstr[i].trim().compareToIgnoreCase("order") != 0 && tmp == 0) {
/* 2672 */           apresWR = apresWR + " " + tabstr[i].trim();
/*      */         } else {
/* 2674 */           tmp = 1;
/* 2675 */           orderby = orderby + " " + tabstr[i].trim();
/*      */         } 
/*      */       } 
/* 2678 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + ", " + getSelectNombreGroupe(e, groupe, count) + " as nombrepargroupe from " + e.getNomTableSelect() + " p where " + makeWhereOr(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + orderby;
/* 2679 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe,rowNum as r from (" + selectInterne + ")) where r between " + indiceInf + " and " + indiceSup;
/*      */       
/* 2681 */       st = c.createStatement(1004, 1007);
/* 2682 */       dr = st.executeQuery(comande);
/* 2683 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 2684 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 2685 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 2687 */       return rs;
/* 2688 */     } catch (Exception ex) {
/* 2689 */       ex.printStackTrace();
/* 2690 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 2692 */       if (ouvertInterne == true && c != null) {
/* 2693 */         c.close();
/*      */       }
/* 2695 */       if (dr != null) {
/* 2696 */         dr.close();
/*      */       }
/* 2698 */       if (st != null) {
/* 2699 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupeM(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c) throws Exception {
/* 2721 */     ResultSet dr = null;
/* 2722 */     Statement st = null;
/* 2723 */     boolean ouvertInterne = false;
/*      */     try {
/* 2725 */       if (c == null) {
/* 2726 */         c = (new UtilDB()).GetConn();
/* 2727 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 2730 */       int npp = 1;
/*      */       
/* 2732 */       int indiceInf = npp * (numPage - 1) + 1;
/* 2733 */       int indiceSup = npp * numPage;
/*      */       
/* 2735 */       String pagination = "";
/* 2736 */       if (numPage >= 0) {
/* 2737 */         pagination = "where r between " + indiceInf + " and " + indiceSup;
/*      */       }
/*      */       
/* 2740 */       String apresWR = "";
/* 2741 */       String orderby = "";
/* 2742 */       char[] ch = { ' ' };
/* 2743 */       String[] tabstr = Utilitaire.split(apresWhere, ch);
/* 2744 */       int tmp = 0;
/* 2745 */       for (int i = 0; i < tabstr.length; i++) {
/* 2746 */         if (tabstr[i].trim().compareToIgnoreCase("order") != 0 && tmp == 0) {
/* 2747 */           apresWR = apresWR + " " + tabstr[i].trim();
/*      */         } else {
/* 2749 */           tmp = 1;
/* 2750 */           orderby = orderby + " " + tabstr[i].trim();
/*      */         } 
/*      */       } 
/*      */       
/* 2754 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + ", COUNT(*) as nombrepargroupe from " + e.getNomTableSelect() + " where " + makeWhereOr(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + ordre;
/* 2755 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe,rowNum as r from (" + selectInterne + ")) where r between " + indiceInf + " and " + indiceSup;
/* 2756 */       st = c.createStatement(1004, 1007);
/* 2757 */       dr = st.executeQuery(comande);
/* 2758 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 2759 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 2760 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/* 2761 */       return rs;
/* 2762 */     } catch (Exception ex) {
/* 2763 */       ex.printStackTrace();
/* 2764 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 2766 */       if (ouvertInterne == true && c != null) {
/* 2767 */         c.close();
/*      */       }
/* 2769 */       if (dr != null) {
/* 2770 */         dr.close();
/*      */       }
/* 2772 */       if (st != null) {
/* 2773 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupeM(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa) throws Exception {
/* 2794 */     ResultSet dr = null;
/* 2795 */     Statement st = null;
/* 2796 */     boolean ouvertInterne = false;
/* 2797 */     String compteLigne = "count(*)";
/* 2798 */     if (e.getNomTable().contains("PAIE_EDITION"))
/*      */     {
/* 2800 */       compteLigne = "count(distinct idPersonnel)"; } 
/*      */     try {
/*      */       int npp;
/* 2803 */       if (c == null) {
/* 2804 */         c = (new UtilDB()).GetConn();
/* 2805 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 2808 */       if (nppa <= 0) {
/* 2809 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 2811 */         npp = nppa;
/*      */       } 
/* 2813 */       int indiceInf = npp * (numPage - 1) + 1;
/* 2814 */       int indiceSup = npp * numPage;
/* 2815 */       String apresWR = "";
/* 2816 */       String orderby = "";
/* 2817 */       char[] ch = { ' ' };
/* 2818 */       String[] tabstr = Utilitaire.split(apresWhere, ch);
/* 2819 */       int tmp = 0;
/* 2820 */       for (int i = 0; i < tabstr.length; i++) {
/* 2821 */         if (tabstr[i].trim().compareToIgnoreCase("order") != 0 && tmp == 0) {
/* 2822 */           apresWR = apresWR + " " + tabstr[i].trim();
/*      */         } else {
/* 2824 */           tmp = 1;
/* 2825 */           orderby = orderby + " " + tabstr[i].trim();
/*      */         } 
/*      */       } 
/* 2828 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + ", " + compteLigne + "as nombrepargroupe from " + e.getNomTableSelect() + " where " + makeWhereOr(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + " " + orderby;
/* 2829 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",nombrepargroupe,rowNum as r from (" + selectInterne + ")) where r between " + indiceInf + " and " + indiceSup;
/* 2830 */       st = c.createStatement(1004, 1007);
/* 2831 */       dr = st.executeQuery(comande);
/* 2832 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 2833 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 2834 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/* 2835 */       return rs;
/* 2836 */     } catch (Exception ex) {
/* 2837 */       ex.printStackTrace();
/* 2838 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 2840 */       if (ouvertInterne == true && c != null) {
/* 2841 */         c.close();
/*      */       }
/* 2843 */       if (dr != null) {
/* 2844 */         dr.close();
/*      */       }
/* 2846 */       if (st != null) {
/* 2847 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static String makeWhereMotsClesPropre(ClassMAPTable e, String motCleValeur) throws Exception {
/* 2854 */     String[] motCles = filtrerMotsCles(e, motCleValeur);
/* 2855 */     StringBuilder whereClause = new StringBuilder();
/*      */     
/* 2857 */     DateAutoComplete dateAutoComplete = (new DateAutoComplete()).parse(motCleValeur);
/*      */     
/* 2859 */     if (dateAutoComplete.isDate()) {
/* 2860 */       for (int i = 0; i < motCles.length; i++) {
/* 2861 */         if (DateAutoComplete.isDateColumn(motCles[i])) {
/*      */           
/* 2863 */           if (dateAutoComplete.isRange()) {
/* 2864 */             whereClause.append(motCles[i])
/* 2865 */               .append(" BETWEEN TO_DATE('")
/* 2866 */               .append(dateAutoComplete.getStartDate())
/* 2867 */               .append("', 'YYYY-MM-DD') AND TO_DATE('")
/* 2868 */               .append(dateAutoComplete.getEndDate())
/* 2869 */               .append("', 'YYYY-MM-DD')");
/*      */           } else {
/* 2871 */             whereClause.append(motCles[i])
/* 2872 */               .append(" = TO_DATE('")
/* 2873 */               .append(dateAutoComplete.getStartDate())
/* 2874 */               .append("', 'YYYY-MM-DD')");
/*      */           } 
/*      */         } else {
/*      */           
/* 2878 */           String motCleModifie = motCleValeur.replace(" ", "%").toUpperCase();
/*      */           
/* 2880 */           whereClause.append("UPPER(CAST(")
/* 2881 */             .append(motCles[i])
/* 2882 */             .append(" AS TEXT)) LIKE '")
/* 2883 */             .append(motCleModifie)
/* 2884 */             .append("%'");
/*      */         } 
/*      */         
/* 2887 */         if (i < motCles.length - 1) {
/* 2888 */           whereClause.append(" OR ");
/*      */         }
/*      */       } 
/*      */     } else {
/* 2892 */       String motCleModifie = motCleValeur.replace(" ", "%").toUpperCase();
/*      */       
/* 2894 */       for (int i = 0; i < motCles.length; i++) {
/* 2895 */         whereClause.append("UPPER(CAST(")
/* 2896 */           .append(motCles[i])
/* 2897 */           .append(" AS TEXT)) LIKE '")
/* 2898 */           .append(motCleModifie)
/* 2899 */           .append("%'");
/*      */         
/* 2901 */         if (i < motCles.length - 1) {
/* 2902 */           whereClause.append(" OR ");
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2907 */     return whereClause.toString();
/*      */   }
/*      */   
/*      */   public static String makeWhereMotsCles(ClassMAPTable e, String motCleValeur) throws Exception {
/* 2911 */     String motCleModifie = motCleValeur.replace(" ", "%").toUpperCase();
/* 2912 */     String[] motCles = filtrerMotsCles(e, motCleValeur);
/* 2913 */     String whereClause = "";
/* 2914 */     if (motCles.length > 0) {
/* 2915 */       for (int i = 0; i < motCles.length; i++) {
/* 2916 */         whereClause = whereClause + "UPPER(" + motCles[i] + "::text) LIKE '%" + motCleModifie + "%'";
/* 2917 */         if (i < motCles.length - 1) {
/* 2918 */           whereClause = whereClause + " OR ";
/*      */         }
/*      */       } 
/*      */     }
/* 2922 */     return whereClause;
/*      */   }
/*      */   public static String getValeurFieldByMotCle(ClassMAPTable e) throws Exception {
/* 2925 */     return getValeurFieldByMotCle(e, e.getValMotCles(), " - ");
/*      */   }
/*      */   public static String getValeurFieldByMotCle(ClassMAPTable e, String[] mts, String separator) throws Exception {
/* 2928 */     String valeurAffiche = "";
/* 2929 */     if (mts.length > 0) {
/* 2930 */       for (int j = 0; j < mts.length; j++) {
/* 2931 */         Object val = getValeurFieldByMethod(e, mts[j]);
/* 2932 */         if (val == null) {
/* 2933 */           valeurAffiche = valeurAffiche + "N/A";
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/* 2939 */         else if (val instanceof Number) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2944 */           valeurAffiche = valeurAffiche + Utilitaire.formaterAr(val.toString()).replace("\n", " ").replace(" ", "").replace(" ", "").replace(" ", "");
/*      */         } else {
/* 2946 */           valeurAffiche = valeurAffiche + val.toString().replace("\n", " ");
/*      */         } 
/*      */         
/* 2949 */         if (j < mts.length - 1) {
/* 2950 */           valeurAffiche = valeurAffiche + separator;
/*      */         }
/*      */       } 
/*      */     }
/* 2954 */     return valeurAffiche;
/*      */   }
/*      */ 
/*      */   
/*      */   public static double[] initialiserColSomme(String[] nomColSomme) throws Exception {
/* 2959 */     double[] retour = null;
/* 2960 */     if (nomColSomme != null) { retour = new double[nomColSomme.length + 1]; }
/*      */     else
/*      */     
/* 2963 */     { retour = new double[1];
/* 2964 */       retour[0] = 0.0D;
/* 2965 */       return retour; }
/*      */     
/* 2967 */     for (int i = 0; i < retour.length; ) { retour[i] = 0.0D; i++; }
/* 2968 */      return retour;
/*      */   }
/*      */   public static String makeWhereMotsClesPrecis(ClassMAPTable e, String motCleValeur) throws Exception {
/* 2971 */     String[] motCles = filtrerMotsCles(e, motCleValeur);
/* 2972 */     String whereClause = "";
/*      */     
/* 2974 */     DateAutoComplete dateAutoComplete = (new DateAutoComplete()).parse(motCleValeur);
/*      */     
/* 2976 */     if (dateAutoComplete.isDate()) {
/* 2977 */       for (int i = 0; i < motCles.length; i++) {
/* 2978 */         if (DateAutoComplete.isDateColumn(motCles[i])) {
/* 2979 */           if (dateAutoComplete.isRange()) {
/* 2980 */             whereClause = whereClause + motCles[i] + " BETWEEN TO_DATE('" + dateAutoComplete.getStartDate() + "', 'YYYY-MM-DD') AND TO_DATE('" + dateAutoComplete.getEndDate() + "', 'YYYY-MM-DD')";
/*      */           } else {
/* 2982 */             whereClause = whereClause + motCles[i] + " = TO_DATE('" + dateAutoComplete.getStartDate() + "', 'YYYY-MM-DD')";
/*      */           } 
/*      */         } else {
/* 2985 */           String motCleModifie = motCleValeur.replace(" ", "%").toUpperCase();
/* 2986 */           whereClause = whereClause + "UPPER(" + motCles[i] + ") LIKE '" + motCleModifie + "'";
/*      */         } 
/*      */         
/* 2989 */         if (i < motCles.length - 1) {
/* 2990 */           whereClause = whereClause + " OR ";
/*      */         }
/*      */       } 
/*      */     } else {
/* 2994 */       String motCleModifie = motCleValeur.replace(" ", "%").toUpperCase();
/* 2995 */       for (int i = 0; i < motCles.length; i++) {
/* 2996 */         whereClause = whereClause + "UPPER(" + motCles[i] + ") LIKE '" + motCleModifie + "'";
/* 2997 */         if (i < motCles.length - 1) {
/* 2998 */           whereClause = whereClause + " OR ";
/*      */         }
/*      */       } 
/*      */     } 
/* 3002 */     return whereClause;
/*      */   }
/*      */   
/*      */   public static ResultatEtSomme rechercherPage(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int nbPage, boolean avoirRecap) throws Exception {
/* 3006 */     ResultSet dr = null;
/* 3007 */     Statement st = null;
/*      */     try {
/* 3009 */       apresWhere = castLikeNumerique(e, apresWhere, c);
/* 3010 */       int npp = 0;
/* 3011 */       if (nbPage <= 0) {
/* 3012 */         if (nbPage == -2) {
/* 3013 */           double[] sommeNeg = { 0.0D };
/* 3014 */           Object[] valiny = rechercher(e, colInt, valInt, c, apresWhere);
/* 3015 */           return new ResultatEtSomme(valiny, sommeNeg);
/*      */         } 
/* 3017 */         npp = Parametre.getNbParPage();
/*      */       } else {
/*      */         
/* 3020 */         npp = nbPage;
/*      */       } 
/* 3022 */       if (apresWhere == null || apresWhere.compareToIgnoreCase("") == 0) {
/* 3023 */         String colOrdre = e.getAttributIDName();
/* 3024 */         String ordre = "DESC";
/* 3025 */         apresWhere = " order by " + colOrdre + " " + ordre;
/*      */       } 
/* 3027 */       int indiceInf = npp * (numPage - 1) + 1;
/* 3028 */       int indiceSup = npp * numPage;
/* 3029 */       String comande = "select * from (select " + getListeChampPage(e, c) + ",rowNum as r from (select * from " + e.getNomTableSelect() + " where " + makeWhere(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + ")) where r between " + indiceInf + " and " + indiceSup;
/* 3030 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 3031 */         System.out.println("Requete select rechercher Page : " + comande); 
/* 3032 */       st = c.createStatement(1004, 1007);
/* 3033 */       dr = st.executeQuery(comande);
/* 3034 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 3035 */       double[] somme = initialiserColSomme(nomColSomme);
/* 3036 */       somme = calculSommeNombre(e, apresWhere, colInt, valInt, nomColSomme, c);
/* 3037 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/* 3038 */       return rs;
/* 3039 */     } catch (Exception ex) {
/* 3040 */       ex.printStackTrace();
/* 3041 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 3043 */       if (dr != null) {
/* 3044 */         dr.close();
/*      */       }
/* 3046 */       if (st != null) {
/* 3047 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String miseajourDifferentTable(String nomTable, String valcritere, String cc, String colonneamodifier, String critere) throws Exception {
/* 3053 */     Connection c = null;
/* 3054 */     PreparedStatement pst = null;
/*      */     try {
/* 3056 */       c = (new UtilDB()).GetConn();
/* 3057 */       c.setAutoCommit(false);
/* 3058 */       String sql = "UPDATE " + nomTable + " SET " + colonneamodifier + "=? WHERE " + critere + "=?";
/* 3059 */       pst = c.prepareStatement(sql);
/* 3060 */       pst.setString(1, cc);
/* 3061 */       pst.setString(2, valcritere);
/* 3062 */       pst.executeUpdate();
/* 3063 */       c.commit();
/* 3064 */     } catch (Exception ex) {
/* 3065 */       ex.printStackTrace();
/* 3066 */       c.rollback();
/* 3067 */       throw ex;
/*      */     } finally {
/* 3069 */       pst.close();
/* 3070 */       if (c != null) {
/* 3071 */         c.close();
/*      */       }
/*      */     } 
/* 3074 */     return null;
/*      */   }
/*      */   
/*      */   public static String miseajourDifferentTable(Connection c, String nomTable, String valcritere, String cc, String colonneamodifier, String critere) throws Exception {
/* 3078 */     PreparedStatement pst = null;
/*      */     try {
/* 3080 */       String sql = "UPDATE " + nomTable + " SET " + colonneamodifier + "=? WHERE " + critere + "=?";
/* 3081 */       pst = c.prepareStatement(sql);
/* 3082 */       pst.setString(1, cc);
/* 3083 */       pst.setString(2, valcritere);
/* 3084 */       pst.executeUpdate();
/*      */     }
/* 3086 */     catch (Exception ex) {
/* 3087 */       ex.printStackTrace();
/* 3088 */       throw ex;
/*      */     } finally {
/* 3090 */       if (pst != null) {
/* 3091 */         pst.close();
/*      */       }
/*      */     } 
/* 3094 */     return null;
/*      */   }
/*      */   
/*      */   public static String modifClient(Connection c, String nomTable, String nom, String regime, String adr, String tel, String fax, String numstat, String nif, String rc, String tp, String quittance, String cc) throws Exception {
/* 3098 */     PreparedStatement pst = null;
/*      */     
/*      */     try {
/* 3101 */       String sql = "UPDATE " + nomTable + " SET nom=?, idregime=?, adresse=?, telephone=?,fax=?,numstat=?,nif=?,rc=?,tp=?,quittance=? WHERE idclient='" + cc + "'";
/* 3102 */       pst = c.prepareStatement(sql);
/* 3103 */       pst.setString(1, nom);
/* 3104 */       pst.setString(2, regime);
/* 3105 */       pst.setString(3, adr);
/* 3106 */       pst.setString(4, tel);
/* 3107 */       pst.setString(5, fax);
/* 3108 */       pst.setString(6, numstat);
/* 3109 */       pst.setString(7, nif);
/* 3110 */       pst.setString(8, rc);
/* 3111 */       pst.setString(9, tp);
/* 3112 */       pst.setString(10, quittance);
/* 3113 */       pst.executeUpdate();
/* 3114 */     } catch (Exception ex) {
/* 3115 */       ex.printStackTrace();
/* 3116 */       throw ex;
/*      */     } 
/* 3118 */     return null;
/*      */   }
/*      */   
/*      */   public static String modifClient(String nomTable, String nom, String regime, String adr, String tel, String fax, String numstat, String nif, String rc, String tp, String quittance, String cc) throws Exception {
/* 3122 */     Connection c = null;
/* 3123 */     PreparedStatement pst = null;
/*      */     try {
/* 3125 */       c = (new UtilDB()).GetConn();
/* 3126 */       c.setAutoCommit(false);
/* 3127 */       String sql = "UPDATE " + nomTable + " SET nom=?, idregime=?, adresse=?, telephone=?,fax=?,numstat=?,nif=?,rc=?,tp=?,quittance=? WHERE idclient='" + cc + "'";
/* 3128 */       pst = c.prepareStatement(sql);
/* 3129 */       pst.setString(1, nom);
/* 3130 */       pst.setString(2, regime);
/* 3131 */       pst.setString(3, adr);
/* 3132 */       pst.setString(4, tel);
/* 3133 */       pst.setString(5, fax);
/* 3134 */       pst.setString(6, numstat);
/* 3135 */       pst.setString(7, nif);
/* 3136 */       pst.setString(8, rc);
/* 3137 */       pst.setString(9, tp);
/* 3138 */       pst.setString(10, quittance);
/* 3139 */       pst.executeUpdate();
/* 3140 */       c.commit();
/* 3141 */     } catch (Exception ex) {
/* 3142 */       ex.printStackTrace();
/* 3143 */       c.rollback();
/* 3144 */       throw ex;
/*      */     } finally {
/* 3146 */       pst.close();
/* 3147 */       if (c != null) {
/* 3148 */         c.close();
/*      */       }
/*      */     } 
/* 3151 */     return null;
/*      */   }
/*      */   
/*      */   public static String getListeChampGroupeSommeMoyenne(String[] groupe, String[] somme, String[] moyenne) throws Exception {
/* 3155 */     if (groupe == null || groupe.length == 0) {
/* 3156 */       return "*";
/*      */     }
/* 3158 */     String retour = groupe[0];
/* 3159 */     for (int i = 1; i < groupe.length; i++) {
/* 3160 */       if (groupe[i] != null && groupe[i].compareToIgnoreCase("") != 0 && groupe[i].compareToIgnoreCase("-") != 0 && 
/* 3161 */         !groupeDejaPresent(retour, groupe[i])) {
/* 3162 */         retour = retour + "," + groupe[i];
/*      */       }
/*      */     } 
/* 3165 */     if (somme == null)
/* 3166 */       return retour; 
/*      */     int j;
/* 3168 */     for (j = 0; j < somme.length; j++) {
/* 3169 */       if (somme[j] != null && somme[j].compareToIgnoreCase("") != 0 && somme[j].compareToIgnoreCase("-") != 0) {
/* 3170 */         retour = retour + ", sum(" + somme[j] + ") as " + somme[j];
/*      */       }
/*      */     } 
/* 3173 */     if (moyenne == null) {
/* 3174 */       return retour;
/*      */     }
/* 3176 */     for (j = 0; j < moyenne.length; j++) {
/* 3177 */       if (moyenne[j] != null && moyenne[j].compareToIgnoreCase("") != 0 && moyenne[j].compareToIgnoreCase("-") != 0) {
/* 3178 */         retour = retour + ", avg(" + moyenne[j] + ") as " + moyenne[j];
/*      */       }
/*      */     } 
/* 3181 */     return retour;
/*      */   }
/*      */   
/*      */   public static String getListeChampGroupeSimple(String[] groupe, String[] somme, String[] moyenne) throws Exception {
/* 3185 */     if (groupe == null) {
/* 3186 */       return "*";
/*      */     }
/* 3188 */     String retour = groupe[0];
/* 3189 */     for (int i = 1; i < groupe.length; i++) {
/* 3190 */       if (groupe[i] != null && groupe[i].compareToIgnoreCase("") != 0 && groupe[i].compareToIgnoreCase("-") != 0 && 
/* 3191 */         !groupeDejaPresent(retour, groupe[i])) {
/* 3192 */         retour = retour + "," + groupe[i];
/*      */       }
/*      */     } 
/* 3195 */     if (somme == null)
/* 3196 */       return retour; 
/*      */     int j;
/* 3198 */     for (j = 0; j < somme.length; j++) {
/* 3199 */       if (somme[j] != null && somme[j].compareToIgnoreCase("") != 0 && somme[j].compareToIgnoreCase("-") != 0) {
/* 3200 */         retour = retour + ", " + somme[j];
/*      */       }
/*      */     } 
/* 3203 */     if (moyenne == null) {
/* 3204 */       return retour;
/*      */     }
/* 3206 */     for (j = 0; j < moyenne.length; j++) {
/* 3207 */       if (moyenne[j] != null && moyenne[j].compareToIgnoreCase("") != 0 && moyenne[j].compareToIgnoreCase("-") != 0) {
/* 3208 */         retour = retour + ", " + moyenne[j];
/*      */       }
/*      */     } 
/* 3211 */     return retour;
/*      */   }
/*      */   
/*      */   public static ResultatEtSomme rechercherPageGroupe(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] moyenneGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int nppa) throws Exception {
/* 3215 */     ResultSet dr = null;
/* 3216 */     Statement st = null;
/* 3217 */     boolean ouvertInterne = false; try {
/*      */       int npp;
/* 3219 */       if (c == null) {
/* 3220 */         c = (new UtilDB()).GetConn();
/* 3221 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 3224 */       if (nppa <= 0) {
/* 3225 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 3227 */         npp = nppa;
/*      */       } 
/* 3229 */       int indiceInf = npp * (numPage - 1) + 1;
/* 3230 */       int indiceSup = npp * numPage;
/*      */       
/* 3232 */       String selectInterne = "select " + getListeChampGroupeSommeMoyenne(groupe, sommeGroupe, moyenneGroupe) + " from " + e.getNomTableSelect() + " where " + makeWhere(e, c) + makeWhereIntervalle(colInt, valInt) + apresWhere + " group by " + getListeChampGroupeSomme(groupe, null) + "  " + ordre;
/* 3233 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe, moyenneGroupe) + ",rowNum as r from (" + selectInterne + ")) where r between " + indiceInf + " and " + indiceSup;
/* 3234 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 3235 */         System.out.println("Requete select rechercher Page Groupe : " + comande); 
/* 3236 */       st = c.createStatement(1004, 1007);
/* 3237 */       dr = st.executeQuery(comande);
/* 3238 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 3239 */       double[] somme = calculSommeNombreGroupe(selectInterne, nomColSomme, c);
/* 3240 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 3242 */       return rs;
/* 3243 */     } catch (Exception ex) {
/* 3244 */       ex.printStackTrace();
/* 3245 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 3247 */       if (ouvertInterne == true && c != null) {
/* 3248 */         c.close();
/*      */       }
/* 3250 */       if (dr != null) {
/* 3251 */         dr.close();
/*      */       }
/* 3253 */       if (st != null) {
/* 3254 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static double[] calculSommeNombreMultiple(ClassMAPTable e, String apresWhere, String[] numChampDaty, String[] daty, String[] nomColSomme, Connection c) throws Exception {
/* 3260 */     ResultSet dr = null;
/* 3261 */     Statement st = null;
/*      */     try {
/* 3263 */       String param = null;
/* 3264 */       if (nomColSomme == null) {
/* 3265 */         param = "SELECT COUNT(*) FROM " + e.getNomTableSelect() + " WHERE " + makeWhereOr(e) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/*      */       } else {
/* 3267 */         param = "SELECT " + getColonneSomme(nomColSomme) + ",COUNT(*) FROM " + e.getNomTableSelect() + " WHERE " + makeWhereOr(e) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/*      */       } 
/* 3269 */       st = c.createStatement(1004, 1007);
/*      */       
/* 3271 */       dr = st.executeQuery(param);
/* 3272 */       double[] retour = null;
/* 3273 */       if (nomColSomme == null) {
/* 3274 */         retour = new double[1];
/*      */       } else {
/* 3276 */         retour = new double[nomColSomme.length + 1];
/*      */       } 
/* 3278 */       dr.next();
/* 3279 */       int i = 0;
/* 3280 */       for (i = 0; i < retour.length - 1; i++) {
/* 3281 */         retour[i] = dr.getDouble(i + 1);
/*      */       }
/* 3283 */       retour[i] = dr.getDouble(i + 1);
/* 3284 */       return retour;
/* 3285 */     } catch (Exception s) {
/* 3286 */       s.printStackTrace();
/* 3287 */       throw new Exception(s.getMessage());
/*      */     } finally {
/* 3289 */       if (st != null) {
/* 3290 */         st.close();
/*      */       }
/* 3292 */       if (dr != null) {
/* 3293 */         dr.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static ResultatEtSomme rechercherPageMultiple(ClassMAPTable e, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int nbPage) throws Exception {
/* 3299 */     ResultSet dr = null;
/* 3300 */     Statement st = null;
/*      */     try {
/* 3302 */       int npp = 0;
/* 3303 */       if (nbPage <= 0) {
/* 3304 */         npp = Parametre.getNbParPage();
/*      */       } else {
/* 3306 */         npp = nbPage;
/*      */       } 
/* 3308 */       int indiceInf = npp * (numPage - 1) + 1;
/* 3309 */       int indiceSup = npp * numPage;
/*      */       
/* 3311 */       String comande = "select * from (select " + getListeChampPage(e, c) + ",rowNum as r from (select * from " + e.getNomTableSelect() + " where " + makeWhereOr(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWhere + ")) where r between " + indiceInf + " and " + indiceSup;
/*      */ 
/*      */       
/* 3314 */       st = c.createStatement(1004, 1007);
/* 3315 */       dr = st.executeQuery(comande);
/* 3316 */       Object[] resultat = transformeDataReader(dr, e, c);
/* 3317 */       double[] somme = calculSommeNombreMultiple(e, apresWhere, colInt, valInt, nomColSomme, c);
/* 3318 */       ResultatEtSomme rs = new ResultatEtSomme(resultat, somme);
/*      */       
/* 3320 */       return rs;
/* 3321 */     } catch (Exception ex) {
/* 3322 */       ex.printStackTrace();
/* 3323 */       throw new Exception("Erreur durant la recherche pagine de la table " + e.getNomTableSelect() + ex.getMessage());
/*      */     } finally {
/* 3325 */       if (dr != null) {
/* 3326 */         dr.close();
/*      */       }
/* 3328 */       if (st != null) {
/* 3329 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Object[] getAllDataNoPagination(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c) throws Exception {
/* 3335 */     ResultSet dr = null;
/* 3336 */     Statement st = null;
/* 3337 */     boolean ouvertInterne = false;
/*      */     try {
/* 3339 */       if (c == null) {
/* 3340 */         c = (new UtilDB()).GetConn();
/* 3341 */         ouvertInterne = true;
/*      */       } 
/*      */       
/* 3344 */       String apresWR = "";
/* 3345 */       String orderby = "";
/* 3346 */       char[] ch = { ' ' };
/* 3347 */       String[] tabstr = Utilitaire.split(apresWhere, ch);
/* 3348 */       int tmp = 0;
/* 3349 */       for (int i = 0; i < tabstr.length; i++) {
/*      */         
/* 3351 */         if (tabstr[i].trim().compareToIgnoreCase("order") != 0 && tmp == 0) {
/* 3352 */           apresWR = apresWR + " " + tabstr[i].trim();
/*      */         } else {
/* 3354 */           tmp = 1;
/* 3355 */           orderby = orderby + " " + tabstr[i].trim();
/*      */         } 
/*      */       } 
/*      */       
/* 3359 */       String selectInterne = "select " + getListeChampGroupeSomme(groupe, sommeGroupe) + " from " + e.getNomTableSelect() + " where " + makeWhereOr(e) + makeWhereIntervalle(colInt, valInt) + " " + apresWR + " group by " + getListeChampGroupeSomme(groupe, null) + " " + orderby + " " + ordre;
/* 3360 */       String comande = "select * from (select " + getListeChampGroupeSimple(groupe, sommeGroupe) + ",rowNum as r from (" + selectInterne + "))";
/*      */       
/* 3362 */       st = c.createStatement(1004, 1007);
/* 3363 */       dr = st.executeQuery(comande);
/* 3364 */       Object[] resultat = transformeDataReader(dr, e, c);
/*      */       
/* 3366 */       return resultat;
/* 3367 */     } catch (Exception ex) {
/* 3368 */       ex.printStackTrace();
/* 3369 */       throw new Exception("Erreur durant la recherche groupee " + ex.getMessage());
/*      */     } finally {
/* 3371 */       if (ouvertInterne == true && c != null) {
/* 3372 */         c.close();
/*      */       }
/* 3374 */       if (dr != null) {
/* 3375 */         dr.close();
/*      */       }
/* 3377 */       if (st != null) {
/* 3378 */         st.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String formatterDaty(String daty) {
/* 3384 */     String retour = null;
/* 3385 */     if (daty == null || daty == "") {
/* 3386 */       return "";
/*      */     }
/* 3388 */     return daty.substring(8, 10) + "/" + daty.substring(5, 7) + "/" + daty.substring(0, 4);
/*      */   }
/*      */   
/*      */   public static Object[] findreq(ClassMAPTable e, String req, Connection c) throws Exception {
/* 3392 */     ResultSet dr = null;
/* 3393 */     Statement cmd = null;
/* 3394 */     boolean ifconnnull = false;
/*      */     try {
/* 3396 */       if (c == null) {
/* 3397 */         c = (new UtilDB()).GetConn();
/* 3398 */         ifconnnull = true;
/*      */       } 
/* 3400 */       String comandeInterne = req;
/* 3401 */       cmd = c.createStatement(1004, 1008);
/* 3402 */       dr = cmd.executeQuery(comandeInterne);
/* 3403 */       Object[] ret = transformeDataReader(dr, e, c);
/* 3404 */       return ret;
/* 3405 */     } catch (Exception x) {
/* 3406 */       x.printStackTrace();
/* 3407 */       throw new Exception("Erreur durant la findreq " + x.getMessage());
/*      */     } finally {
/* 3409 */       if (dr != null) {
/* 3410 */         dr.close();
/*      */       }
/* 3412 */       if (cmd != null) {
/* 3413 */         cmd.close();
/*      */       }
/* 3415 */       if (ifconnnull && c != null) {
/* 3416 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void executeReq(String req, Connection c) throws Exception {
/*      */     try {
/* 3423 */       Statement st = c.createStatement();
/* 3424 */       st.execute(req);
/* 3425 */     } catch (Exception s) {
/* 3426 */       s.printStackTrace();
/* 3427 */       throw new Exception(s.getMessage());
/*      */     } finally {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] rechercherReq(ClassMAPTable e, String requete, Connection c, String aWHere) throws Exception {
/* 3441 */     ResultSet dr = null;
/* 3442 */     Statement cmd = null;
/* 3443 */     boolean ifconnnull = false;
/*      */     try {
/* 3445 */       if (c == null) {
/* 3446 */         c = (new UtilDB()).GetConn();
/* 3447 */         ifconnnull = true;
/*      */       } 
/* 3449 */       cmd = c.createStatement();
/* 3450 */       String apres = "";
/* 3451 */       if (aWHere != null) apres = aWHere; 
/* 3452 */       String req = "select * from (" + requete + ") as x where " + makeWhere(e, c) + " " + apres;
/* 3453 */       dr = cmd.executeQuery(req);
/* 3454 */       return transformeDataReader(dr, e, c);
/* 3455 */     } catch (Exception x) {
/* 3456 */       x.printStackTrace();
/* 3457 */       throw new Exception("Erreur durant la recherche " + x.getMessage());
/*      */     } finally {
/* 3459 */       if (dr != null) {
/* 3460 */         dr.close();
/*      */       }
/* 3462 */       if (cmd != null) {
/* 3463 */         cmd.close();
/*      */       }
/* 3465 */       if (ifconnnull && c != null) {
/* 3466 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static String[] filtrerMotsCles(ClassMAPTable e, String mc) throws Exception {
/* 3473 */     String[] motCles = e.getMotCles();
/* 3474 */     Champ[] listeChamp = ListeColonneTable.getFromListe(e, null);
/* 3475 */     String[] listeChampString = new String[listeChamp.length];
/* 3476 */     for (int i = 0; i < listeChamp.length; i++)
/*      */     {
/* 3478 */       listeChampString[i] = listeChamp[i].getNomColonne();
/*      */     }
/*      */     
/* 3481 */     return Utilitaire.intersectionIgnoreCasse(motCles, listeChampString);
/*      */   }
/*      */   
/*      */   public static ClassFille getFilleAvecMere(ClassFille crt, Connection c, String nTableMere) throws Exception {
/* 3485 */     boolean estOuvert = false;
/*      */     
/*      */     try {
/* 3488 */       if (c == null) {
/*      */         
/* 3490 */         c = (new UtilDB()).GetConn();
/* 3491 */         estOuvert = true;
/*      */       } 
/* 3493 */       ClassFille fi = (ClassFille)crt.getById(crt.getTuppleID(), null, c);
/* 3494 */       ClassMere mama = fi.findMere(nTableMere, c);
/* 3495 */       mama.ajouterFille(fi);
/* 3496 */       return fi;
/*      */     
/*      */     }
/* 3499 */     catch (Exception e) {
/*      */       
/* 3501 */       e.printStackTrace();
/* 3502 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/* 3506 */       if (estOuvert == true && c != null) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makeLikeOu(String colonne, String valeur, String debut, String fin) {
/* 3520 */     String[] termes = separerTermesOu(valeur);
/* 3521 */     if (termes.length == 1) {
/* 3522 */       return colonne + " like " + debut + termes[0] + fin;
/*      */     }
/* 3524 */     String retour = "(";
/* 3525 */     for (int i = 0; i < termes.length; i++) {
/* 3526 */       if (i > 0) {
/* 3527 */         retour = retour + " or ";
/*      */       }
/* 3529 */       retour = retour + "(" + colonne + " like " + debut + termes[i] + fin + ")";
/*      */     } 
/* 3531 */     return retour + ")";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] separerTermesOu(String valeur) {
/* 3540 */     if (valeur == null || !valeur.contains("||")) {
/* 3541 */       return new String[] { valeur };
/*      */     }
/* 3543 */     Vector<String> termes = new Vector();
/* 3544 */     String[] decoupe = valeur.split("\\|\\|");
/* 3545 */     for (int i = 0; i < decoupe.length; i++) {
/* 3546 */       String terme = decoupe[i].trim();
/* 3547 */       if (!terme.isEmpty()) {
/* 3548 */         termes.add(terme);
/*      */       }
/*      */     } 
/* 3551 */     if (termes.isEmpty()) {
/* 3552 */       return new String[] { valeur };
/*      */     }
/* 3554 */     String[] retour = new String[termes.size()];
/* 3555 */     termes.copyInto((Object[])retour);
/* 3556 */     return retour;
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\CGenUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */