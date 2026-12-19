/*      */ package bean;
/*      */ import java.lang.reflect.Field;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.ResultSetMetaData;
/*      */ import java.sql.SQLException;
/*      */ import java.util.Vector;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Utilitaire;
/*      */ 
/*      */ public abstract class GenUtil implements Serializable {
/*   14 */   String nomTable = null;
/*   15 */   String nomCle = null;
/*   16 */   int nbTuple = 0;
/*   17 */   Vector vect = null;
/*   18 */   String msgErreur = null;
/*   19 */   int nbChampaMapper = 0;
/*      */   
/*   21 */   Champ[] champ = null;
/*   22 */   private String nomClasse = "";
/*      */   
/*      */   public void utiliserChampBase() {
/*   25 */     Table t = new Table(getNomTable());
/*   26 */     this.champ = t.getChamp();
/*      */   }
/*      */ 
/*      */   
/*      */   public void utiliserChampBase(Connection c) {
/*   31 */     Table t = new Table(getNomTable(), c);
/*   32 */     this.champ = t.getChamp();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object findByPk(ClassMAPTable c) {
/*   38 */     return null;
/*      */   }
/*      */   
/*      */   public Object[] findByPk(String[] pk, ClassMAPTable c) {
/*   42 */     return null;
/*      */   }
/*      */   
/*      */   public void modifNomTable(String n) {
/*   46 */     this.nomTable = n;
/*      */   }
/*      */   
/*      */   public void utiliserChampClasse() {
/*   50 */     getChampFromClass();
/*      */   }
/*      */   
/*      */   public GenUtil(String nomtable, String nomClasse) {
/*   54 */     setNomClasse(nomClasse);
/*   55 */     setNomTable(nomtable);
/*   56 */     utiliserChampBase();
/*      */   }
/*      */   
/*      */   public GenUtil(String nomtable, String nomClasse, Connection c) {
/*   60 */     setNomClasse(nomClasse);
/*   61 */     setNomTable(nomtable);
/*   62 */     utiliserChampBase(c);
/*      */   }
/*      */   
/*      */   public GenUtil(String nomtable, String nomClasse, int nbCM) {
/*   66 */     setNomClasse(nomClasse);
/*   67 */     setNomTable(nomtable);
/*   68 */     setNbChampaMapper(nbCM);
/*      */ 
/*      */     
/*   71 */     utiliserChampBase();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public GenUtil(String table) {
/*   77 */     Table t = new Table(table);
/*   78 */     this.nomTable = t.getNomTable();
/*   79 */     this.champ = t.getChamp();
/*      */   }
/*      */ 
/*      */   
/*      */   public GenUtil(String table, Connection c) {
/*   84 */     Table t = new Table(table, c);
/*   85 */     this.nomTable = t.getNomTable();
/*   86 */     this.champ = t.getChamp(c);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void getChampFromClass() {
/*      */     try {
/*   93 */       Class<?> f = Class.forName(getNomClasse());
/*      */       
/*   95 */       ClassMAPTable cmp = (ClassMAPTable)f.newInstance();
/*      */       
/*   97 */       this.champ = new Champ[cmp.getNombreChamp()];
/*   98 */       int nb = 0;
/*   99 */       if (getNbChampaMapper() == 0) {
/*  100 */         nb = cmp.getNombreChamp();
/*      */       } else {
/*  102 */         nb = getNbChampaMapper();
/*      */       } 
/*  104 */       for (int j = 0; j < nb; j++)
/*      */       {
/*  106 */         this.champ[j] = new Champ(cmp.getFieldList()[j]);
/*      */       
/*      */       }
/*      */     }
/*  110 */     catch (Exception ex) {
/*  111 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setChamp(Champ[] cham) {
/*  116 */     this.champ = cham;
/*      */   }
/*      */   
/*      */   public Champ[] getChamp() {
/*  120 */     return this.champ;
/*      */   }
/*      */ 
/*      */   
/*      */   public GenUtil() {}
/*      */   
/*      */   public void setNomTable(String obj) {
/*  127 */     Table t = new Table(obj);
/*  128 */     modifNomTable(t.getNomTable());
/*  129 */     if (this.champ == null)
/*      */     {
/*  131 */       if (getNomClasse().compareToIgnoreCase("") == 0 || getNomClasse() == null) {
/*      */         
/*  133 */         this.champ = t.getChamp();
/*      */       }
/*      */       else {
/*      */         
/*  137 */         getChampFromClass();
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public void setNomTable(String obj, Connection c) {
/*  143 */     Table t = new Table(obj, c);
/*  144 */     this.nomTable = t.getNomTable();
/*  145 */     if (this.champ == null)
/*      */     {
/*  147 */       if (getNomClasse().compareToIgnoreCase("") == 0 || getNomClasse() == null) {
/*      */         
/*  149 */         this.champ = t.getChamp();
/*      */       }
/*      */       else {
/*      */         
/*  153 */         getChampFromClass();
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNomCle(String cle) {
/*  160 */     this.nomCle = cle;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getNomTable() {
/*  165 */     return this.nomTable;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getNomCle() {
/*  170 */     return this.nomCle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(String ref) {
/*  180 */     return rechercher(1, ref);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercherAll() {
/*  187 */     return rechercher(1, "%");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(String nomColonne, String type, Object valeur) {
/*  195 */     UtilDB util = null;
/*  196 */     PreparedStatement st = null;
/*  197 */     ResultSet rs = null;
/*  198 */     Connection c = null;
/*      */     
/*      */     try {
/*  201 */       util = new UtilDB();
/*  202 */       c = util.GetConn();
/*  203 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + nomColonne + " like ?";
/*      */       
/*  205 */       st = c.prepareStatement(param, 1004, 1008);
/*      */ 
/*      */       
/*  208 */       if (type.compareToIgnoreCase("Varchar2") == 0 || type.compareToIgnoreCase("char") == 0) {
/*      */         
/*  210 */         String temp = (String)valeur;
/*  211 */         if (temp.compareTo("") == 0)
/*  212 */           valeur = "%"; 
/*  213 */         st.setString(1, (String)valeur);
/*      */       } 
/*      */ 
/*      */       
/*  217 */       if (type.compareToIgnoreCase("Number") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*  218 */         st.setInt(1, Utilitaire.stringToInt((String)valeur)); 
/*  219 */       if (type.compareToIgnoreCase("Date") == 0)
/*  220 */         st.setDate(1, (Date)valeur); 
/*  221 */       rs = st.executeQuery();
/*  222 */       return resultatGen(rs);
/*      */     }
/*  224 */     catch (SQLException s) {
/*      */       
/*  226 */       System.out.println("RechercheExecution11 par Reference " + s.getMessage());
/*  227 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  233 */         if (rs != null) rs.close(); 
/*  234 */         if (st != null) st.close(); 
/*  235 */         if (c != null) c.close(); 
/*  236 */         util.close_connection();
/*      */       }
/*  238 */       catch (SQLException e) {
/*      */         
/*  240 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int numChamp, Object valeur, Connection c) throws Exception {
/*  249 */     UtilDB util = null;
/*  250 */     PreparedStatement st = null;
/*  251 */     ResultSet rs = null;
/*  252 */     String nomColonne = this.champ[numChamp - 1].getNomColonne();
/*  253 */     String type = this.champ[numChamp - 1].getTypeColonne();
/*      */     
/*      */     try {
/*  256 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + nomColonne + " like ?";
/*      */       
/*  258 */       st = c.prepareStatement(param, 1004, 1008);
/*      */ 
/*      */       
/*  261 */       if (type.compareToIgnoreCase("Varchar2") == 0 || type.compareToIgnoreCase("char") == 0) {
/*      */         
/*  263 */         String temp = (String)valeur;
/*  264 */         if (temp.compareTo("") == 0)
/*  265 */           valeur = "%"; 
/*  266 */         st.setString(1, (String)valeur);
/*      */       } 
/*  268 */       if (type.compareToIgnoreCase("character varying") == 0 || type.compareToIgnoreCase("char") == 0) {
/*      */         
/*  270 */         String temp = (String)valeur;
/*  271 */         if (temp.compareTo("") == 0)
/*  272 */           valeur = "%"; 
/*  273 */         st.setString(1, (String)valeur);
/*      */       } 
/*      */ 
/*      */       
/*  277 */       if (type.compareToIgnoreCase("Number") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*      */       {
/*  279 */         if (Utilitaire.stringToInt((String)valeur) != 0) {
/*      */           
/*  281 */           st.setInt(1, Utilitaire.stringToInt((String)valeur));
/*      */         } else {
/*      */           
/*  284 */           st.setString(1, "%");
/*      */         }  } 
/*  286 */       if (type.compareToIgnoreCase("integer") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*      */       {
/*  288 */         if (Utilitaire.stringToInt((String)valeur) != 0) {
/*      */           
/*  290 */           st.setInt(1, Utilitaire.stringToInt((String)valeur));
/*      */         } else {
/*      */           
/*  293 */           st.setString(1, "%");
/*      */         }  } 
/*  295 */       if (type.compareToIgnoreCase("double") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*      */       {
/*  297 */         if (Utilitaire.stringToInt((String)valeur) != 0) {
/*      */           
/*  299 */           st.setInt(1, Utilitaire.stringToInt((String)valeur));
/*      */         } else {
/*      */           
/*  302 */           st.setString(1, "%");
/*      */         } 
/*      */       }
/*      */       
/*  306 */       if (type.compareToIgnoreCase("Date") == 0) {
/*      */         
/*  308 */         Date date1 = Utilitaire.string_date("dd/MM/yyyy", (String)valeur);
/*  309 */         st.setDate(1, date1);
/*      */       } 
/*  311 */       rs = st.executeQuery();
/*  312 */       return resultatGen(rs);
/*      */     }
/*  314 */     catch (SQLException s) {
/*      */       
/*  316 */       s.printStackTrace();
/*  317 */       System.out.println("RechercheExecution2222 par Reference " + s.getMessage());
/*  318 */       throw new Exception(s.getMessage());
/*      */     }
/*      */     finally {
/*      */       
/*  322 */       if (rs != null) rs.close(); 
/*  323 */       if (st != null) st.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object[] rechercher(int numChamp, Object valeur) {
/*  328 */     UtilDB util = null;
/*  329 */     Connection c = null;
/*      */     
/*      */     try {
/*  332 */       c = (new UtilDB()).GetConn();
/*  333 */       return rechercher(numChamp, valeur, c);
/*      */     }
/*  335 */     catch (Exception s) {
/*      */       
/*  337 */       s.printStackTrace();
/*  338 */       System.out.println("RechercheExecution2222 par Reference " + s.getMessage());
/*  339 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  345 */         if (c != null) c.close();
/*      */       
/*  347 */       } catch (SQLException e) {
/*      */         
/*  349 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int numChamp, Object valeur, Object valeurSup) {
/*  358 */     UtilDB util = null;
/*  359 */     PreparedStatement st = null;
/*  360 */     ResultSet rs = null;
/*  361 */     Connection c = null;
/*  362 */     String nomColonne = this.champ[numChamp - 1].getNomColonne();
/*  363 */     String type = this.champ[numChamp - 1].getTypeColonne();
/*      */     
/*      */     try {
/*  366 */       util = new UtilDB();
/*  367 */       c = util.GetConn();
/*  368 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + nomColonne + " <= ? and " + nomColonne + " >=?";
/*      */       
/*  370 */       st = c.prepareStatement(param, 1004, 1008);
/*      */ 
/*      */ 
/*      */       
/*  374 */       if (type.compareToIgnoreCase("Number") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*      */       {
/*  376 */         if (Utilitaire.stringToInt((String)valeur) != 0) {
/*      */           
/*  378 */           st.setInt(1, Utilitaire.stringToInt((String)valeur));
/*  379 */           st.setInt(2, Utilitaire.stringToInt((String)valeurSup));
/*      */         } else {
/*      */           
/*  382 */           st.setString(1, "%");
/*      */         } 
/*      */       }
/*      */       
/*  386 */       if (type.compareToIgnoreCase("Date") == 0) {
/*      */         
/*  388 */         Date date1 = Utilitaire.string_date("dd/MM/yyyy", (String)valeur);
/*  389 */         Date date2 = Utilitaire.string_date("dd/MM/yyyy", (String)valeurSup);
/*  390 */         st.setDate(1, date1);
/*  391 */         st.setDate(2, date2);
/*      */       } 
/*  393 */       rs = st.executeQuery();
/*  394 */       return resultatGen(rs);
/*      */     }
/*  396 */     catch (SQLException s) {
/*      */       
/*  398 */       System.out.println("RechercheExecution333 par Reference " + s.getMessage());
/*  399 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  405 */         if (rs != null) rs.close(); 
/*  406 */         if (st != null) st.close(); 
/*  407 */         if (c != null) c.close(); 
/*  408 */         util.close_connection();
/*      */       }
/*  410 */       catch (SQLException e) {
/*      */         
/*  412 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, int numPage) {
/*  421 */     return rechercher(numChamp, valeur, apresWhere, (int[])null, (String[])null, numPage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, Connection c, int[] numChampDaty, String[] daty, int numPage) {
/*  429 */     UtilDB util = null;
/*  430 */     PreparedStatement st = null;
/*  431 */     ResultSet rs = null;
/*  432 */     int indiceInf = 0;
/*  433 */     int indiceSup = 0;
/*  434 */     int nbParPage = Parametre.getNbParPage();
/*      */ 
/*      */     
/*      */     try {
/*  438 */       int[] num = { 1 }; String[] val = { "1" };
/*  439 */       indiceInf = nbParPage * (numPage - 1) + 1;
/*  440 */       indiceSup = nbParPage * numPage;
/*  441 */       String param = "select * from (select " + getListeChampPage() + ",rowNum as r from (select * from " + getNomTable() + " where " + makeWhere(numChamp, valeur) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere + ")) where r between " + indiceInf + " and " + indiceSup;
/*  442 */       st = preparerStatement(param, numChamp, valeur, c);
/*  443 */       rs = st.executeQuery();
/*  444 */       return resultatGen(rs);
/*      */     }
/*  446 */     catch (Exception s) {
/*      */       
/*  448 */       System.out.println("Erreur dans Recherche multicritere rechercher(int[] numChamp,Object[] valeur,String apresWhere,Connection c,int numChampDaty[],String daty[],int numPage " + s.getMessage());
/*  449 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  455 */         if (rs != null) rs.close(); 
/*  456 */         if (st != null) st.close();
/*      */       
/*  458 */       } catch (SQLException e) {
/*      */         
/*  460 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, int[] numChampDaty, String[] daty, int numPage) {
/*  470 */     UtilDB util = null;
/*  471 */     Connection c = null;
/*  472 */     int indiceInf = 0;
/*  473 */     int indiceSup = 0;
/*      */ 
/*      */     
/*      */     try {
/*  477 */       util = new UtilDB();
/*  478 */       c = util.GetConn();
/*  479 */       return rechercher(numChamp, valeur, apresWhere, c, numChampDaty, daty, numPage);
/*      */     }
/*  481 */     catch (Exception s) {
/*      */       
/*  483 */       s.printStackTrace();
/*  484 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  490 */         if (c != null) c.close();
/*      */       
/*  492 */       } catch (SQLException e) {
/*      */         
/*  494 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, int numPage) {
/*  503 */     return rechercher(numChamp, valeur, "", numPage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur) throws Exception {
/*      */     try {
/*  513 */       return rechercher(numChamp, valeur, "");
/*      */     }
/*  515 */     catch (Exception ex) {
/*  516 */       throw new Exception(ex.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere) throws Exception {
/*  527 */     UtilDB util = null;
/*  528 */     Connection c = null;
/*      */     
/*      */     try {
/*  531 */       util = new UtilDB();
/*  532 */       c = util.GetConn();
/*  533 */       return rechercher(numChamp, valeur, apresWhere, c);
/*      */     }
/*  535 */     catch (Exception s) {
/*      */       
/*  537 */       s.printStackTrace();
/*  538 */       throw s;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  544 */         if (c != null) c.close();
/*      */       
/*  546 */       } catch (SQLException e) {
/*      */         
/*  548 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object[] rechercherVect(int[] numChamp, Object[] valeur, String apresWhere) throws Exception {
/*  554 */     UtilDB util = null;
/*  555 */     Connection c = null;
/*      */     
/*      */     try {
/*  558 */       util = new UtilDB();
/*  559 */       c = util.GetConn();
/*  560 */       return rechercherVect(numChamp, valeur, apresWhere, c);
/*      */     }
/*  562 */     catch (Exception s) {
/*      */       
/*  564 */       System.out.println("Erreur dans Recherche multicritere 2" + s.getMessage());
/*  565 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  571 */         if (c != null) c.close();
/*      */       
/*  573 */       } catch (SQLException e) {
/*      */         
/*  575 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Object[] rechercherVect(int[] numChamp, Object[] valeur, String apresWhere, Connection c) throws Exception {
/*  582 */     ResultSet rs = null;
/*  583 */     Vector v = null;
/*      */     try {
/*  585 */       rs = rechercherResult(numChamp, valeur, apresWhere, c);
/*  586 */       v = resultToVect(rs);
/*      */     }
/*  588 */     catch (Exception ex) {
/*  589 */       throw new Exception();
/*      */     }
/*      */     finally {
/*      */       
/*  593 */       if (rs != null) rs.close(); 
/*      */     } 
/*  595 */     return resultatGen(v);
/*      */   }
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, Connection c) throws Exception {
/*  599 */     PreparedStatement st = null;
/*  600 */     ResultSet rs = null;
/*      */     
/*      */     try {
/*  603 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + makeWhere(numChamp, valeur) + " " + apresWhere;
/*  604 */       System.out.println("param = " + param);
/*  605 */       st = preparerStatement(param, numChamp, valeur, c);
/*  606 */       rs = st.executeQuery();
/*  607 */       return resultatGen(rs);
/*      */     }
/*  609 */     catch (SQLException s) {
/*      */       
/*  611 */       System.out.println("Erreur dans Recherche multicritere 1" + s.getMessage());
/*  612 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  618 */         if (rs != null) rs.close(); 
/*  619 */         if (st != null) st.close();
/*      */       
/*  621 */       } catch (SQLException e) {
/*      */         
/*  623 */         e.printStackTrace();
/*  624 */         throw e;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public ResultSet rechercherResult(int[] numChamp, Object[] valeur, String apresWhere, Connection c) throws Exception {
/*  630 */     PreparedStatement st = null;
/*  631 */     ResultSet rs = null;
/*      */     
/*      */     try {
/*  634 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + makeWhere(numChamp) + " " + apresWhere;
/*      */ 
/*      */       
/*  637 */       st = c.prepareStatement(param);
/*  638 */       for (int j = 0; j < valeur.length; j++) {
/*      */ 
/*      */         
/*  641 */         String type = this.champ[numChamp[j] - 1].getTypeColonne();
/*      */         
/*  643 */         if (type.compareToIgnoreCase("Varchar2") == 0 || type.compareToIgnoreCase("char") == 0) {
/*      */ 
/*      */           
/*  646 */           String temp = (String)valeur[j];
/*  647 */           if (temp.compareTo("") == 0 || temp == null)
/*  648 */             valeur[j] = "%"; 
/*  649 */           st.setString(j + 1, (String)valeur[j]);
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  654 */         if (type.compareToIgnoreCase("Number") == 0 || type.compareToIgnoreCase("Counter") == 0)
/*      */         {
/*  656 */           if (((String)valeur[j]).compareTo("%") == 0 || ((String)valeur[j]).compareTo("") == 0 || valeur[j] == null) {
/*  657 */             st.setString(j + 1, "%");
/*      */           } else {
/*      */             
/*  660 */             st.setInt(j + 1, Utilitaire.stringToInt((String)valeur[j]));
/*      */           } 
/*      */         }
/*      */ 
/*      */         
/*  665 */         if (type.compareToIgnoreCase("Date") == 0) {
/*      */           
/*  667 */           Date date1 = Utilitaire.string_date("dd/MM/yyyy", (String)valeur[j]);
/*  668 */           st.setDate(j + 1, date1);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  673 */       rs = st.executeQuery();
/*  674 */       return rs;
/*      */     }
/*  676 */     catch (SQLException s) {
/*      */       
/*  678 */       System.out.println("Erreur dans Recherche multicritere 1" + s.getMessage());
/*  679 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  685 */         if (rs != null) rs.close(); 
/*  686 */         if (st != null) st.close();
/*      */       
/*  688 */       } catch (SQLException e) {
/*      */         
/*  690 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int calculNombreLigne(int[] numChamp, Object[] valeur, String apresWhere) throws Exception {
/*  697 */     Connection c = null;
/*      */     
/*      */     try {
/*  700 */       UtilDB util = new UtilDB();
/*  701 */       c = util.GetConn();
/*  702 */       c.setAutoCommit(true);
/*  703 */       return calculNombreLigne(numChamp, valeur, apresWhere, c);
/*      */     }
/*  705 */     catch (Exception s) {
/*      */       
/*  707 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  713 */         if (c != null) c.close();
/*      */       
/*  715 */       } catch (SQLException e) {
/*      */         
/*  717 */         System.out.println("Erreur Fermeture SQL Calcul Nombre" + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int calculNombreLigne(int[] numChamp, Object[] valeur, String apresWhere, Connection c) throws Exception {
/*  725 */     PreparedStatement st = null;
/*  726 */     ResultSet rs = null;
/*      */     
/*      */     try {
/*  729 */       String param = "SELECT count(*) FROM " + getNomTable() + " WHERE " + makeWhere(numChamp) + " " + apresWhere;
/*  730 */       st = preparerStatement(param, numChamp, valeur, c);
/*  731 */       rs = st.executeQuery();
/*  732 */       rs.next();
/*  733 */       return rs.getInt(1);
/*      */     }
/*  735 */     catch (SQLException s) {
/*      */       
/*  737 */       System.out.println("Erreur dans Recherche multicritere " + s.getMessage());
/*  738 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  744 */         if (rs != null) rs.close(); 
/*  745 */         if (st != null) st.close();
/*      */       
/*  747 */       } catch (SQLException e) {
/*      */         
/*  749 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getListeChampPage() {
/*  755 */     String retour = null;
/*  756 */     retour = getChamp()[0].getNomColonne();
/*  757 */     for (int i = 1; i < (getChamp()).length; i++)
/*      */     {
/*  759 */       retour = retour + "," + getChamp()[i].getNomColonne();
/*      */     }
/*  761 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeWhere(int[] numChamp, Object[] val) {
/*  768 */     String retour = null;
/*  769 */     retour = "UPPER(" + this.champ[numChamp[0] - 1].getNomColonne() + ") like UPPER(?)";
/*  770 */     for (int i = 1; i < numChamp.length; i++) {
/*      */       
/*  772 */       String mot = (String)val[i];
/*  773 */       if (val[i] != null && mot.compareTo("%") != 0 && mot.compareTo("") != 0)
/*      */       {
/*      */ 
/*      */ 
/*      */         
/*  778 */         retour = retour + " AND UPPER(" + this.champ[numChamp[i] - 1].getNomColonne() + ") like UPPER(?)";
/*      */       }
/*      */     } 
/*  781 */     if (retour == null) return "1<2"; 
/*  782 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeWhereIntervalle(int[] numChamp, String[] val) {
/*  789 */     String retour = "";
/*  790 */     if (numChamp == null || val == null) return ""; 
/*  791 */     val = Utilitaire.remplacerNullParBlanc(val, "");
/*  792 */     for (int i = 0; i < numChamp.length; i++) {
/*      */       
/*  794 */       if ((((val[2 * i].compareTo("") > 0) ? 1 : 0) & ((val[2 * i + 1].compareTo("") == 0) ? 1 : 0)) != 0)
/*  795 */         retour = retour + " AND " + this.champ[numChamp[i] - 1].getNomColonne() + " >= '" + val[2 * i] + "'"; 
/*  796 */       if ((((val[2 * i].compareTo("") == 0) ? 1 : 0) & ((val[2 * i + 1].compareTo("") > 0) ? 1 : 0)) != 0)
/*  797 */         retour = retour + " AND " + this.champ[numChamp[i] - 1].getNomColonne() + " <= '" + val[2 * i + 1] + "'"; 
/*  798 */       if ((((val[2 * i].compareTo("") > 0) ? 1 : 0) & ((val[2 * i + 1].compareTo("") > 0) ? 1 : 0)) != 0)
/*  799 */         retour = retour + " AND " + this.champ[numChamp[i] - 1].getNomColonne() + " >= '" + val[2 * i] + "' AND " + this.champ[numChamp[i] - 1].getNomColonne() + " <= '" + val[2 * i + 1] + "'"; 
/*      */     } 
/*  801 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeWhere(int[] numChamp) {
/*  808 */     String retour = null;
/*  809 */     retour = "UPPER(" + this.champ[numChamp[0] - 1].getNomColonne() + ") like UPPER(?)";
/*  810 */     for (int i = 1; i < numChamp.length; i++)
/*      */     {
/*  812 */       retour = retour + " AND UPPER(" + this.champ[numChamp[i] - 1].getNomColonne() + ") like UPPER(?)";
/*      */     }
/*  814 */     return retour;
/*      */   }
/*      */   
/*      */   public Vector resultToVect(ResultSet rs) throws Exception {
/*      */     try {
/*  819 */       Vector<String> obj = new Vector();
/*  820 */       Vector<Vector<String>> result = new Vector();
/*  821 */       ResultSetMetaData md = rs.getMetaData();
/*  822 */       int nbColonne = md.getColumnCount();
/*  823 */       while (rs.next()) {
/*      */         
/*  825 */         for (int i = 0; i < nbColonne; i++)
/*      */         {
/*  827 */           obj.add(rs.getString(i));
/*      */         }
/*  829 */         result.add(obj);
/*      */       } 
/*  831 */       return result;
/*      */     }
/*  833 */     catch (SQLException ex) {
/*  834 */       throw new Exception();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Object[] resultatGen(Vector v) {
/*  840 */     return null;
/*      */   }
/*      */   public abstract Object[] resultatLimit(int paramInt, ResultSet paramResultSet);
/*      */   
/*      */   public void setNomClasse(String nomClasse) {
/*  845 */     this.nomClasse = nomClasse;
/*      */   }
/*      */   public String getNomClasse() {
/*  848 */     return this.nomClasse;
/*      */   }
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, int[] numChampDaty, String[] daty) throws Exception {
/*      */     try {
/*  853 */       return rechercher(numChamp, valeur, "", numChampDaty, daty);
/*      */     }
/*  855 */     catch (Exception ex) {
/*  856 */       ex.printStackTrace();
/*  857 */       throw new Exception(ex.getMessage());
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getColonneSomme(String[] listeCol) {
/*  862 */     if (listeCol == null || listeCol.length == 0)
/*  863 */       return "0"; 
/*  864 */     String retour = "sum(" + listeCol[0] + ")";
/*  865 */     for (int i = 1; i < listeCol.length; i++)
/*      */     {
/*  867 */       retour = retour + ",sum(" + listeCol[i] + ")";
/*      */     }
/*  869 */     return retour;
/*      */   }
/*      */   
/*      */   public double[] calculSommeNombre(int[] numChamp, Object[] valeur, String apresWhere, int[] numChampDaty, String[] daty, String[] nomColSomme) throws Exception {
/*  873 */     PreparedStatement st = null;
/*  874 */     ResultSet rs = null;
/*  875 */     Connection c = null;
/*      */     
/*      */     try {
/*  878 */       c = (new UtilDB()).GetConn();
/*  879 */       return calculSommeNombre(numChamp, valeur, apresWhere, c, numChampDaty, daty, nomColSomme);
/*      */     }
/*  881 */     catch (SQLException s) {
/*      */       
/*  883 */       System.out.println("Erreur dans calculSommeNombre multicritere 1" + s.getMessage());
/*  884 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  890 */         if (c != null) c.close();
/*      */       
/*  892 */       } catch (SQLException e) {
/*      */         
/*  894 */         System.out.println("Erreur Fermeture SQL calculSommeNombre " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double[] calculSommeNombre(int[] numChamp, Object[] valeur, String apresWhere, Connection c, int[] numChampDaty, String[] daty, String[] nomColSomme) throws Exception {
/*  903 */     PreparedStatement st = null;
/*  904 */     ResultSet rs = null;
/*      */ 
/*      */     
/*      */     try {
/*  908 */       String param = "SELECT " + getColonneSomme(nomColSomme) + ",COUNT(*) FROM " + getNomTable() + " WHERE " + makeWhere(numChamp, valeur) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/*      */       
/*  910 */       st = preparerStatement(param, numChamp, valeur, c);
/*  911 */       rs = st.executeQuery();
/*  912 */       double[] retour = null;
/*  913 */       if (nomColSomme == null) {
/*  914 */         retour = new double[2];
/*      */       } else {
/*  916 */         retour = new double[nomColSomme.length + 1];
/*  917 */       }  rs.next();
/*  918 */       int i = 0;
/*  919 */       for (i = 0; i < retour.length - 1; i++)
/*      */       {
/*  921 */         retour[i] = rs.getDouble(i + 1);
/*      */       }
/*  923 */       retour[i] = rs.getDouble(i + 1);
/*  924 */       return retour;
/*      */     }
/*  926 */     catch (SQLException s) {
/*      */       
/*  928 */       s.printStackTrace();
/*  929 */       System.out.println("Erreur dans Recherche multicritere 1" + s.getMessage());
/*  930 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  936 */         if (rs != null) rs.close(); 
/*  937 */         if (st != null) st.close();
/*      */       
/*  939 */       } catch (SQLException e) {
/*      */         
/*  941 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public PreparedStatement preparerStatement(String param, int[] numChamp, Object[] valeur, Connection c) throws Exception {
/*  947 */     PreparedStatement st = c.prepareStatement(param, 1004, 1008);
/*  948 */     for (int j = 0, k = 0; j < valeur.length; j++) {
/*      */       
/*  950 */       String type = this.champ[numChamp[j] - 1].getTypeColonne();
/*      */       
/*  952 */       if (type.compareToIgnoreCase("Varchar2") == 0 || type.compareToIgnoreCase("char") == 0 || type.compareToIgnoreCase("character varying") == 0 || type.compareToIgnoreCase("varchar") == 0 || type.compareToIgnoreCase("text") == 0)
/*      */       {
/*  954 */         if (valeur[j] == null || ((String)valeur[j]).compareTo("%") == 0 || ((String)valeur[j]).compareTo("") == 0) {
/*      */           
/*  956 */           if (j == 0)
/*      */           {
/*  958 */             st.setString(k + 1, "%");
/*  959 */             k++;
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/*  964 */           st.setString(k + 1, (String)valeur[j]);
/*  965 */           k++;
/*      */         } 
/*      */       }
/*  968 */       if (type.compareToIgnoreCase("Number") == 0 || type.compareToIgnoreCase("Counter") == 0 || type.compareToIgnoreCase("integer") == 0 || type.compareToIgnoreCase("smallint") == 0 || type.compareToIgnoreCase("bigint") == 0 || type.compareToIgnoreCase("bigint") == 0)
/*      */       {
/*  970 */         if (((String)valeur[j]).compareTo("%") == 0 || ((String)valeur[j]).compareTo("") == 0 || valeur[j] == null) {
/*  971 */           if (j == 0) {
/*      */             
/*  973 */             st.setString(k + 1, "%");
/*  974 */             k++;
/*      */           } 
/*      */         } else {
/*      */           
/*  978 */           st.setInt(k + 1, Utilitaire.stringToInt((String)valeur[j]));
/*  979 */           k++;
/*      */         } 
/*      */       }
/*  982 */       if (type.compareToIgnoreCase("Float") == 0 || type.compareToIgnoreCase("real") == 0 || type.compareToIgnoreCase("double precision") == 0 || type.compareToIgnoreCase("decimal") == 0 || type.compareToIgnoreCase("numeric") == 0)
/*      */       {
/*  984 */         if (((String)valeur[j]).compareTo("%") == 0 || ((String)valeur[j]).compareTo("") == 0 || valeur[j] == null) {
/*  985 */           if (j == 0) {
/*      */             
/*  987 */             st.setString(k + 1, "%");
/*  988 */             k++;
/*      */           } 
/*      */         } else {
/*      */           
/*  992 */           st.setDouble(k + 1, Utilitaire.stringToDouble((String)valeur[j]));
/*  993 */           k++;
/*      */         } 
/*      */       }
/*  996 */       if (type.compareToIgnoreCase("Date") == 0 || type.compareToIgnoreCase("date") == 0)
/*      */       {
/*  998 */         if (((String)valeur[j]).compareTo("%") == 0 || ((String)valeur[j]).compareTo("") == 0 || valeur[j] == null) {
/*  999 */           if (j == 0)
/*      */           {
/* 1001 */             st.setString(k + 1, "%");
/* 1002 */             k++;
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/* 1007 */           Date date1 = Utilitaire.string_date("dd/MM/yyyy", (String)valeur[j]);
/* 1008 */           st.setDate(k + 1, date1);
/* 1009 */           k++;
/*      */         } 
/*      */       }
/*      */     } 
/* 1013 */     return st;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, Connection c, int[] numChampDaty, String[] daty) throws Exception {
/* 1019 */     PreparedStatement st = null;
/* 1020 */     ResultSet rs = null;
/*      */ 
/*      */     
/*      */     try {
/* 1024 */       String param = "SELECT * FROM " + getNomTable() + " WHERE " + makeWhere(numChamp, valeur) + " " + makeWhereIntervalle(numChampDaty, daty) + " " + apresWhere;
/* 1025 */       st = preparerStatement(param, numChamp, valeur, c);
/* 1026 */       rs = st.executeQuery();
/* 1027 */       return resultatGen(rs);
/*      */     }
/* 1029 */     catch (SQLException s) {
/*      */       
/* 1031 */       System.out.println("Erreur dans Recherche multicritere 1" + s.getMessage());
/* 1032 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/* 1038 */         if (rs != null) rs.close(); 
/* 1039 */         if (st != null) st.close();
/*      */       
/* 1041 */       } catch (SQLException e) {
/*      */         
/* 1043 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, int[] numChampDaty, String[] daty) throws Exception {
/* 1051 */     UtilDB util = null;
/* 1052 */     Connection c = null;
/*      */     
/*      */     try {
/* 1055 */       util = new UtilDB();
/* 1056 */       c = util.GetConn();
/* 1057 */       return rechercher(numChamp, valeur, apresWhere, c, numChampDaty, daty);
/*      */     }
/* 1059 */     catch (Exception s) {
/*      */       
/* 1061 */       System.out.println("Erreur dans Recherche multicritere 2" + s.getMessage());
/* 1062 */       s.printStackTrace();
/* 1063 */       throw new Exception(s.getMessage());
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/* 1069 */         if (c != null) c.close();
/*      */       
/* 1071 */       } catch (SQLException e) {
/*      */         
/* 1073 */         System.out.println("Erreur Fermeture SQL RechercheExecution " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public Object[] resultatGen(ResultSet rs) {
/* 1078 */     List list = new ArrayList();
/* 1079 */     Vector<ClassMAPTable> v = new Vector();
/* 1080 */     Class<?> cls = null;
/*      */     try {
/* 1082 */       cls = Class.forName(getNomClasse());
/* 1083 */     } catch (ClassNotFoundException e) {
/*      */       
/* 1085 */       e.printStackTrace();
/*      */     } 
/* 1087 */     Object[] aret = null;
/*      */     
/* 1089 */     try { ClassMAPTable temp = (ClassMAPTable)cls.newInstance();
/* 1090 */       Field[] fields = temp.getFieldList();
/* 1091 */       while (rs.next()) {
/*      */         
/* 1093 */         ClassMAPTable obj = (ClassMAPTable)cls.newInstance();
/* 1094 */         obj.setNomTable(getNomTable());
/* 1095 */         for (int i = 0; i < fields.length; i++) {
/* 1096 */           Field fld = fields[i];
/* 1097 */           switch (obj.getTypeMAPField(fld)) {
/*      */             
/*      */             case 0:
/* 1100 */               setValField(obj, fld, new Boolean(rs.getBoolean(fld.getName())));
/*      */               break;
/*      */             
/*      */             case 1:
/* 1104 */               setValField(obj, fld, new Byte(rs.getByte(fld.getName())));
/*      */               break;
/*      */             
/*      */             case 2:
/* 1108 */               setValField(obj, fld, new Short(rs.getShort(fld.getName())));
/*      */               break;
/*      */             case 3:
/* 1111 */               setValField(obj, fld, new Integer(rs.getInt(fld.getName())));
/*      */               break;
/*      */             
/*      */             case 4:
/* 1115 */               setValField(obj, fld, new Long(rs.getLong(fld.getName())));
/*      */               break;
/*      */             
/*      */             case 5:
/* 1119 */               setValField(obj, fld, new Float(rs.getFloat(fld.getName())));
/*      */               break;
/*      */             
/*      */             case 6:
/* 1123 */               setValField(obj, fld, new Double(rs.getDouble(fld.getName())));
/*      */               break;
/*      */             case 10:
/* 1126 */               setValField(obj, fld, rs.getString(fld.getName()));
/*      */               break;
/*      */             
/*      */             case 21:
/* 1130 */               setValField(obj, fld, rs.getDate(fld.getName()));
/*      */               break;
/*      */             
/*      */             case 33:
/* 1134 */               setValField(obj, fld, new Integer(rs.getInt(fld.getName())));
/*      */               break;
/*      */           } 
/*      */         
/*      */         } 
/* 1139 */         v.add(obj);
/*      */       } 
/*      */ 
/*      */       
/* 1143 */       aret = (Object[])Array.newInstance(cls.newInstance().getClass(), v.size());
/* 1144 */       v.copyInto(aret);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1151 */       return aret; } catch (Exception ex) { return aret; } finally { Exception exception = null; }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public Object setValField(Object obj, Field f, Object value) {
/*      */     try {
/* 1158 */       String nomMethode = "set" + Utilitaire.convertDebutMajuscule(f.getName());
/* 1159 */       Class[] paramT = { f.getType() };
/* 1160 */       Object[] args = { value };
/* 1161 */       Object o = obj.getClass().getMethod(nomMethode, paramT).invoke(obj, args);
/* 1162 */       return o;
/*      */     }
/* 1164 */     catch (Exception ex) {
/* 1165 */       ex.printStackTrace();
/* 1166 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNbChampaMapper() {
/* 1173 */     return this.nbChampaMapper;
/*      */   }
/*      */   public void setNbChampaMapper(int nbChampaMapper) {
/* 1176 */     this.nbChampaMapper = nbChampaMapper;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultatEtSomme rechercherPage(int[] numChamp, Object[] valeur, String apresWhere, Connection c, int[] numChampDaty, String[] daty, int numPage, String[] nomColSom) throws Exception {
/* 1183 */     Object[] ret = rechercher(numChamp, valeur, apresWhere, c, numChampDaty, daty, numPage);
/*      */     
/* 1185 */     double[] sommeNombre = calculSommeNombre(numChamp, valeur, apresWhere, c, numChampDaty, daty, nomColSom);
/*      */     
/* 1187 */     return new ResultatEtSomme(ret, sommeNombre);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultatEtSomme rechercherPage(int[] numChamp, Object[] valeur, String apresWhere, int[] numChampDaty, String[] daty, int numPage, String[] nomColSom) throws Exception {
/* 1193 */     Connection c = null;
/*      */     try {
/* 1195 */       c = (new UtilDB()).GetConn();
/* 1196 */       return rechercherPage(numChamp, valeur, apresWhere, c, numChampDaty, daty, numPage, nomColSom);
/*      */     }
/* 1198 */     catch (Exception ex) {
/* 1199 */       return null;
/*      */     
/*      */     }
/*      */     finally {
/*      */       
/* 1204 */       if (c != null) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, Connection c) throws Exception {
/*      */     try {
/* 1212 */       return rechercher(numChamp, valeur, "", c);
/* 1213 */     } catch (Exception ex) {
/* 1214 */       throw new Exception(ex.getMessage());
/*      */     } 
/*      */   }
/*      */   public Object[] rechercher(int[] numChamp, Object[] valeur, String apresWhere, int[] numChampDaty, String[] daty, Connection c) throws Exception {
/* 1218 */     UtilDB util = null;
/*      */     try {
/* 1220 */       util = new UtilDB();
/* 1221 */       return rechercher(numChamp, valeur, apresWhere, c, numChampDaty, daty);
/* 1222 */     } catch (Exception s) {
/* 1223 */       s.printStackTrace();
/* 1224 */       throw new Exception(s.getMessage());
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\GenUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */