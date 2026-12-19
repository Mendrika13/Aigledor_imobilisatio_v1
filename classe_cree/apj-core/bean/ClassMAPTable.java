/*      */ package bean;
/*      */ import com.google.gson.Gson;
/*      */ import historique.HistoInsert;
/*      */ import historique.Historique_valeur;
/*      */ import historique.MapHistorique;
/*      */ import historique.MapUtilisateur;
/*      */ import java.io.File;
/*      */ import java.io.FileOutputStream;
/*      */ import java.io.FileWriter;
/*      */ import java.io.Serializable;
/*      */ import java.lang.reflect.Array;
/*      */ import java.lang.reflect.Field;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Time;
/*      */ import java.sql.Timestamp;
/*      */ import java.util.HashSet;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import java.util.Vector;
/*      */ import notification.Notification;
/*      */ import org.apache.commons.csv.CSVFormat;
/*      */ import org.apache.commons.csv.CSVPrinter;
/*      */ import user.UserEJB;
/*      */ import user.UserEJBBean;
/*      */ import utilitaire.ConstanteEtat;
/*      */ import utilitaire.Log;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Utilitaire;
/*      */ import utilitaire.UtilitaireFormule;
/*      */ 
/*      */ public abstract class ClassMAPTable implements Serializable {
/*      */   public static final String histoSync = "REQUETE_A_ENVOYER";
/*   39 */   String nomChampDatyDuplique = "daty";
/*   40 */   String nomChampTotalPrev = null;
/*   41 */   String sensPrev = "credit"; boolean estIndexable = false; String attrMere; String classMere;
/*      */   UserEJBBean userEJBBean;
/*      */   UserEJB userEJB;
/*      */   public static final boolean isMirroring = false;
/*      */   Date dateHistoriqueValeur;
/*      */   String idHistoriqueValeur;
/*      */   
/*      */   public boolean getIsMirroring() {
/*   49 */     return false;
/*      */   }
/*      */ 
/*      */   
/*   53 */   int nombreApresVirgule = 5;
/*      */   String requete;
/*      */   String actionValidation;
/*   56 */   String motsClesss = ""; Map<String, String[]> paramsMultiple; Set<String> attributsRecherchePrecis; String messageNotif; String notifAWhere; String fichierUploadInsert; String fichierUploadInsertData; String fichierUploadInsertName; String nomTableHistoriqueValeur; static final int TYPE_CLASS_MAP_BOOLEAN = 0; static final int TYPE_CLASS_MAP_BYTE = 1; static final int TYPE_CLASS_MAP_SHORT = 2; static final int TYPE_CLASS_MAP_INT = 3; static final int TYPE_CLASS_MAP_LONG = 4; static final int TYPE_CLASS_MAP_FLOAT = 5;
/*      */   static final int TYPE_CLASS_MAP_DOUBLE = 6;
/*      */   static final int TYPE_CLASS_MAP_STRING = 10;
/*      */   static final int TYPE_CLASS_MAP_WBYTE = 11;
/*      */   static final int TYPE_CLASS_MAP_WSHORT = 12;
/*      */   static final int TYPE_CLASS_MAP_WINT = 13;
/*      */   static final int TYPE_CLASS_MAP_WLONG = 14;
/*      */   static final int TYPE_CLASS_MAP_WFLOAT = 15;
/*      */   
/*      */   public String getFichierUploadInsertData() {
/*   66 */     return this.fichierUploadInsertData;
/*      */   }
/*      */   static final int TYPE_CLASS_MAP_WDOUBLE = 16; static final int TYPE_CLASS_MAP_DATE = 21; static final int TYPE_CLASS_MAP_TIME = 22; static final int TYPE_CLASS_MAP_BLOB = 31; static final int TYPE_CLASS_MAP_CLOB = 32; static final int TYPE_CLASS_MAP_INTEGER = 33; String nomTable; Vector champ; int nombreChamp; Class cls; String INDICE_PK; String nomProcedureSequence; int longuerClePrimaire; String nomTableSelect; private String mode; private String columnlibelle; private boolean groupee; private int nombrepargroupe; String nomSequenceDirecte; boolean estHistorise; String memo;
/*      */   public void setFichierUploadInsertData(String fichierUploadInsertData) {
/*   70 */     this.fichierUploadInsertData = fichierUploadInsertData;
/*      */   }
/*      */   
/*      */   public String getFichierUploadInsertName() {
/*   74 */     return this.fichierUploadInsertName;
/*      */   }
/*      */   
/*      */   public void setFichierUploadInsertName(String fichierUploadInsertName) {
/*   78 */     this.fichierUploadInsertName = fichierUploadInsertName;
/*      */   }
/*      */   
/*      */   public String getFichierUploadInsert() {
/*   82 */     return this.fichierUploadInsert;
/*      */   }
/*      */   
/*      */   public void setFichierUploadInsert(String fichierUploadInsert) {
/*   86 */     this.fichierUploadInsert = fichierUploadInsert;
/*      */   }
/*      */ 
/*      */   
/*      */   public UserEJB getUserEJB() {
/*   91 */     return this.userEJB;
/*      */   }
/*      */   
/*      */   public void setUserEJB(UserEJB userEJB) {
/*   95 */     this.userEJB = userEJB;
/*      */   }
/*      */   
/*      */   public String getMessageNotif() {
/*   99 */     return this.messageNotif;
/*      */   }
/*      */   
/*      */   public void setMessageNotif(String messageNotif) {
/*  103 */     this.messageNotif = messageNotif;
/*      */   }
/*      */   
/*      */   public String getNotifAWhere() {
/*  107 */     return this.notifAWhere;
/*      */   }
/*      */   
/*      */   public void setNotifAWhere(String notifAWhere) {
/*  111 */     this.notifAWhere = notifAWhere;
/*      */   }
/*      */   
/*      */   public Map<String, String[]> getParamsMultiple() {
/*  115 */     return this.paramsMultiple;
/*      */   }
/*      */   
/*      */   public void setParamsMultiple(Map<String, String[]> paramsMultiple) {
/*  119 */     this.paramsMultiple = paramsMultiple;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addAttributRecherchePrecis(String nomAttribut) {
/*  128 */     String nomNormalise = normaliserNomAttributRecherchePrecis(nomAttribut);
/*  129 */     if (nomNormalise == null) {
/*      */       return;
/*      */     }
/*  132 */     if (this.attributsRecherchePrecis == null) {
/*  133 */       this.attributsRecherchePrecis = new HashSet<>();
/*      */     }
/*  135 */     this.attributsRecherchePrecis.add(nomNormalise);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRecherchePrecis(String nomAttribut) {
/*  143 */     if (this.attributsRecherchePrecis == null) {
/*  144 */       return false;
/*      */     }
/*  146 */     String nomNormalise = normaliserNomAttributRecherchePrecis(nomAttribut);
/*  147 */     return (nomNormalise != null && this.attributsRecherchePrecis.contains(nomNormalise));
/*      */   }
/*      */   
/*      */   public Set<String> getAttributsRecherchePrecis() {
/*  151 */     return this.attributsRecherchePrecis;
/*      */   }
/*      */   
/*      */   private String normaliserNomAttributRecherchePrecis(String nomAttribut) {
/*  155 */     if (nomAttribut == null) {
/*  156 */       return null;
/*      */     }
/*  158 */     String nomNormalise = nomAttribut.trim().toLowerCase(Locale.ROOT);
/*  159 */     return nomNormalise.isEmpty() ? null : nomNormalise;
/*      */   }
/*      */   
/*      */   public String getMotsClesss() {
/*  163 */     return this.motsClesss;
/*      */   }
/*      */   
/*      */   public void setMotsClesss(String motsClesss) {
/*  167 */     this.motsClesss = motsClesss;
/*      */   }
/*      */   
/*      */   public String getActionValidation() {
/*  171 */     return this.actionValidation;
/*      */   }
/*      */   
/*      */   public void setActionValidation(String action) {
/*  175 */     this.actionValidation = action;
/*      */   }
/*      */   
/*      */   public String getRequete() {
/*  179 */     return this.requete;
/*      */   }
/*      */   
/*      */   public void setRequete(String requete) {
/*  183 */     this.requete = requete;
/*      */   }
/*      */   
/*      */   public int getNombreApresVirgule() {
/*  187 */     return this.nombreApresVirgule;
/*      */   }
/*      */   
/*      */   public void setNombreApresVirgule(int nombreApresVirgule) {
/*  191 */     this.nombreApresVirgule = nombreApresVirgule;
/*      */   }
/*      */   
/*      */   public boolean isEstIndexable() {
/*  195 */     return this.estIndexable;
/*      */   }
/*      */   
/*      */   public boolean isGroupee() {
/*  199 */     return this.groupee;
/*      */   }
/*      */   
/*      */   public boolean isEstHistorise() {
/*  203 */     return this.estHistorise;
/*      */   }
/*      */   
/*      */   public String getIdHistoriqueValeur() {
/*  207 */     return this.idHistoriqueValeur;
/*      */   }
/*      */   public void setHistoSync(String histoSync) {}
/*      */   
/*      */   public String getHistoSync() {
/*  212 */     return "REQUETE_A_ENVOYER";
/*      */   }
/*      */   public void setIdHistoriqueValeur(String idHistoriqueValeur) {
/*  215 */     this.idHistoriqueValeur = idHistoriqueValeur;
/*      */   }
/*      */   
/*      */   public UserEJBBean getUserEJBBean() {
/*  219 */     return this.userEJBBean;
/*      */   }
/*      */   
/*      */   public void setUserEJBBean(UserEJBBean userEJBBean) {
/*  223 */     this.userEJBBean = userEJBBean;
/*      */   }
/*      */   
/*      */   public String getNomChampTotalPrev() {
/*  227 */     return this.nomChampTotalPrev;
/*      */   }
/*      */   
/*      */   public boolean getEstIndexable() {
/*  231 */     return this.estIndexable;
/*      */   }
/*      */   
/*      */   public void setEstIndexable(boolean estIndexable) {
/*  235 */     this.estIndexable = estIndexable;
/*      */   }
/*      */   
/*      */   public Date getDateHistoriqueValeur() {
/*  239 */     return this.dateHistoriqueValeur;
/*      */   }
/*      */   
/*      */   public void setDateHistoriqueValeur(Date dateHistoriqueValeur) {
/*  243 */     this.dateHistoriqueValeur = dateHistoriqueValeur;
/*      */   }
/*      */   
/*      */   public void setNomChampTotalPrev(String nomChampTotalPrev) {
/*  247 */     this.nomChampTotalPrev = nomChampTotalPrev;
/*      */   }
/*      */   
/*      */   public String getSensPrev() {
/*  251 */     return this.sensPrev;
/*      */   }
/*      */   
/*      */   public void setSensPrev(String sensPrev) {
/*  255 */     this.sensPrev = sensPrev;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getNomChampDatyDuplique() {
/*  260 */     return this.nomChampDatyDuplique;
/*      */   }
/*      */   
/*      */   public void setNomChampDatyDuplique(String nomChampDatyDuplique) {
/*  264 */     this.nomChampDatyDuplique = nomChampDatyDuplique;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isSynchro() {
/*  269 */     return false;
/*      */   }
/*      */   
/*      */   public void appendCsv(CSVPrinter printer, String[] entete) throws Exception {
/*  273 */     printer.printRecord(CGenUtil.getValFromEntete(this, entete));
/*      */   }
/*      */   
/*      */   public void appendCsv(String filename, String[] entete) throws Exception {
/*  277 */     try(FileWriter fileWriter = new FileWriter(filename, true); 
/*  278 */         CSVPrinter csvPrinter = new CSVPrinter(fileWriter, CSVFormat.DEFAULT)) {
/*  279 */       appendCsv(csvPrinter, entete);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void saveCsv(CSVPrinter printer, String[] entetesAffiche, String[] entete) throws Exception {
/*  284 */     printer.printRecord((Object[])entetesAffiche);
/*  285 */     printer.printRecord(CGenUtil.getValFromEntete(this, entete));
/*      */   }
/*      */   
/*      */   public void saveCsv(String filename, String[] entetesAffiche, String[] entete) throws Exception {
/*  289 */     try(FileWriter fileWriter = new FileWriter(filename, false); 
/*  290 */         CSVPrinter csvPrinter = new CSVPrinter(fileWriter, CSVFormat.DEFAULT)) {
/*  291 */       saveCsv(csvPrinter, entetesAffiche, entete);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void appendCsv(ClassMAPTable[] objects, String filename, String[] entete) throws Exception {
/*  296 */     try(FileWriter fileWriter = new FileWriter(filename, true); 
/*  297 */         CSVPrinter csvPrinter = new CSVPrinter(fileWriter, CSVFormat.DEFAULT)) {
/*  298 */       for (int i = 0; i < objects.length; i++)
/*  299 */         objects[i].appendCsv(csvPrinter, entete); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void saveCsv(ClassMAPTable[] objects, String filename, String[] entetesAffiche, String[] entete) throws Exception {
/*  304 */     try(FileWriter fileWriter = new FileWriter(filename, false); 
/*  305 */         CSVPrinter csvPrinter = new CSVPrinter(fileWriter, CSVFormat.DEFAULT)) {
/*  306 */       for (int i = 0; i < objects.length; i++) {
/*  307 */         if (i == 0) {
/*  308 */           objects[i].saveCsv(csvPrinter, entetesAffiche, entete);
/*      */         } else {
/*  310 */           objects[i].appendCsv(csvPrinter, entete);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ClassMAPTable dupliquerSansBase() throws Exception {
/*  318 */     boolean estOuvert = false;
/*      */     
/*      */     try {
/*  321 */       ClassMAPTable retour = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/*  322 */       Field[] listeC = getFieldList();
/*  323 */       for (Field f : listeC) {
/*      */         
/*  325 */         if (CGenUtil.getValeurFieldByMethod(this, f) != null)
/*  326 */           CGenUtil.setValChamp(retour, f, CGenUtil.getValeurFieldByMethod(this, f)); 
/*      */       } 
/*  328 */       return retour;
/*      */     }
/*  330 */     catch (Exception e) {
/*      */       
/*  332 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ClassMAPTable dupliquer(String user, Connection c) throws Exception {
/*  338 */     boolean estOuvert = false;
/*      */     try {
/*  340 */       if (c == null) {
/*      */         
/*  342 */         estOuvert = true;
/*  343 */         c = (new UtilDB()).GetConn();
/*      */       } 
/*  345 */       ClassMAPTable retour = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/*  346 */       Field[] listeC = getFieldList();
/*  347 */       for (Field f : listeC)
/*      */       {
/*  349 */         CGenUtil.setValChamp(retour, f, CGenUtil.getValeurFieldByMethod(this, f));
/*      */       }
/*  351 */       retour.construirePK(c);
/*  352 */       return retour;
/*      */     }
/*  354 */     catch (Exception e) {
/*      */       
/*  356 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/*  360 */       if (c != null && estOuvert == true) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ClassMAPTable dupliquer(int freqMois, int qte, String user, Connection c) throws Exception {
/*  367 */     return null;
/*      */   }
/*      */   public String genererHistoSync(String acte, String req) throws Exception {
/*  370 */     if (!isSynchro()) return ""; 
/*  371 */     if (getNomTable().compareTo("REQUETE_A_ENVOYER") != 0 && getNomTable().compareToIgnoreCase("HISTORIQUE") != 0) {
/*  372 */       String query = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE,SERVEUR) VALUES";
/*  373 */       req = req.replace("'", "''");
/*  374 */       query = query + "('RQ'||getSeqRequeteAEnvoyer(),'" + acte + "','" + getNomTable() + "','" + req + "','" + Utilitaire.dateDuJour() + "','" + Utilitaire.heureCourante() + "',null)";
/*  375 */       return query;
/*      */     } 
/*  377 */     return "";
/*      */   }
/*      */   
/*      */   public ClassMAPTable createObjectBatch(String u, Statement st) throws Exception {
/*  381 */     controlerBatch(st);
/*  382 */     if (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0 || getTuppleID().compareToIgnoreCase("0") == 0) construirePK(st.getConnection()); 
/*  383 */     insertToTableWithHistoBatch(u, st);
/*  384 */     return this;
/*      */   }
/*      */   public void controlerBatch(Statement st) throws Exception {
/*  387 */     controler(st.getConnection());
/*      */   }
/*      */   public void controlerUpdateBatch(Statement st) throws Exception {
/*  390 */     controler(st.getConnection());
/*      */   }
/*      */   public void controlerClotureBatch(Statement st) throws Exception {
/*  393 */     controler(st.getConnection());
/*      */   }
/*      */ 
/*      */   
/*      */   public void insertToTableWithHistoBatch(String refUser, Statement st) throws Exception {
/*  398 */     if (refUser != null && refUser.contains("/")) {
/*  399 */       String[] g = Utilitaire.split(refUser, "/");
/*  400 */       refUser = g[0];
/*      */     } 
/*  402 */     MapHistorique histo = new MapHistorique(getNomTable(), "Insertion par " + refUser, refUser, getTuppleID());
/*  403 */     histo.setIdHistorique(histo.makePK(st.getConnection()));
/*  404 */     insertToTableBatch(st);
/*  405 */     histo.construirePK(st.getConnection());
/*  406 */     histo.insertToTableBatch(st);
/*  407 */     if (getEstIndexable()) {
/*  408 */       HistoInsert histoInsert = new HistoInsert(getClassName(), "Insertion par " + refUser, refUser, getTuppleID(), st.getConnection());
/*  409 */       histoInsert.setRemarque(findRemarque(st.getConnection()));
/*  410 */       histoInsert.setRemarque(histoInsert.getRemarque() + " " + rajoutRemarque(st.getConnection()));
/*  411 */       histoInsert.insertToTableBatch(st);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void insertToTableBatch(Statement st) throws Exception {
/*  417 */     String s = getComandeInsert(st.getConnection());
/*  418 */     st.addBatch(s);
/*  419 */     if (isSynchro() == true) {
/*      */       
/*  421 */       String recSync = genererHistoSync("INSERT", s);
/*  422 */       if (recSync != null && recSync.compareToIgnoreCase("") != 0) st.addBatch(recSync);
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   public void updateToTableWithHistoBatch(String refUser, Statement st) throws Exception {
/*  428 */     if (refUser != null && refUser.contains("/")) {
/*  429 */       String[] g = Utilitaire.split(refUser, "/");
/*  430 */       refUser = g[0];
/*      */     } 
/*  432 */     MapHistorique histo = new MapHistorique(getNomTable(), "update par " + refUser, refUser, getTuppleID());
/*  433 */     updateToTableBatch(st);
/*  434 */     histo.construirePK(st.getConnection());
/*  435 */     histo.insertToTableBatch(st);
/*      */   }
/*      */ 
/*      */   
/*      */   public void deleteToTableWithHistoBatch(String refUser, Statement st) throws Exception {
/*  440 */     if (refUser != null && refUser.contains("/")) {
/*  441 */       String[] g = Utilitaire.split(refUser, "/");
/*  442 */       refUser = g[0];
/*      */     } 
/*  444 */     MapHistorique histo = new MapHistorique(getNomTable(), "delete par " + refUser, refUser, getTuppleID());
/*  445 */     deleteToTableBatch(st);
/*  446 */     histo.insertToTableBatch(st);
/*      */   }
/*      */   
/*      */   public void updateToTableBatch(Statement st) throws Exception {
/*  450 */     String s = getComandeUpdate(st.getConnection());
/*  451 */     st.addBatch(s);
/*  452 */     if (isSynchro() == true) {
/*      */       
/*  454 */       String recSync = genererHistoSync("UPDATE", s);
/*  455 */       if (recSync != null && recSync.compareToIgnoreCase("") != 0) st.addBatch(recSync); 
/*      */     } 
/*      */   }
/*      */   public String getCommandeDelete() throws Exception {
/*  459 */     String sqlQry = "DELETE FROM " + getNomTable() + " WHERE " + getAttributIDName() + " = '" + getTuppleID() + "'";
/*  460 */     return sqlQry;
/*      */   }
/*      */   public void deleteToTableBatch(Statement stmt) throws Exception {
/*  463 */     String s = getCommandeDelete();
/*  464 */     stmt.addBatch(s);
/*  465 */     if (isSynchro()) {
/*      */       
/*  467 */       String recSync = genererHistoSync("INSERT", s);
/*  468 */       stmt.addBatch(recSync);
/*      */     } 
/*      */   }
/*      */   
/*      */   public ClassMAPTable createObject(String u, Connection c) throws Exception {
/*  473 */     controler(c);
/*  474 */     if (getMessageNotif() != null && !getMessageNotif().isEmpty()) creerNotification(u, c); 
/*  475 */     if (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0 || getTuppleID().compareToIgnoreCase("0") == 0) construirePK(c); 
/*  476 */     fichierUploadInsert(u, c);
/*  477 */     insertToTableWithHisto(u, c);
/*  478 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public ClassMAPTable createObject(MapUtilisateur u, Connection c) throws Exception {
/*  483 */     return createObject(u.getTuppleID(), c);
/*      */   }
/*      */   
/*      */   public int updateObject(String u, Connection c) throws Exception {
/*  487 */     return updateToTableWithHisto(u, c);
/*      */   }
/*      */   
/*      */   public ClassMAPTable getById(String id, String nTable, Connection c) throws Exception {
/*  491 */     boolean estOuvert = false;
/*      */     
/*      */     try {
/*  494 */       if (nTable != null) setNomTable(nTable); 
/*  495 */       if (c == null) {
/*      */         
/*  497 */         c = (new UtilDB()).GetConn();
/*  498 */         estOuvert = true;
/*      */       } 
/*  500 */       setTuppleId(id);
/*  501 */       ClassMAPTable[] valiny = (ClassMAPTable[])CGenUtil.rechercher(this, null, null, c, "");
/*      */       
/*  503 */       if (valiny.length > 0) return valiny[0]; 
/*  504 */       return null;
/*      */     }
/*  506 */     catch (Exception e) {
/*      */       
/*  508 */       e.printStackTrace();
/*  509 */       if (c != null && estOuvert == true) c.rollback(); 
/*  510 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/*  514 */       if (c != null && estOuvert == true) c.close();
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
/*      */   public String makePK(Connection c) throws Exception {
/*  527 */     int maxSeq = Utilitaire.getMaxSeq(this.nomProcedureSequence, c);
/*  528 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*  529 */     if (isSynchro()) {
/*  530 */       return String.valueOf(this.INDICE_PK) + String.valueOf(nombre) + Utilitaire.heureCouranteHMSSansSeparateur();
/*      */     }
/*  532 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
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
/*      */   public void construirePK(Connection c) throws Exception {
/*  545 */     setTuppleId(makePK(c));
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
/*      */   public void controler(Connection c) throws Exception {}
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
/*      */   public void controlerCloture(Connection c) throws Exception {}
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
/*      */   public void controlerUpdate(Connection c) throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTuppleId(String val) throws Exception {
/*  590 */     setValChamp(getAttributIDName(), val);
/*      */   }
/*      */   
/*      */   public String makePK() {
/*  594 */     int maxSeq = Utilitaire.getMaxSeq(this.nomProcedureSequence);
/*  595 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*  596 */     if (isSynchro()) {
/*  597 */       return String.valueOf(this.INDICE_PK) + String.valueOf(nombre) + Utilitaire.heureCouranteHMSSansSeparateur();
/*      */     }
/*  599 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String makePK(String indicePK, String fonct) throws Exception {
/*  605 */     preparePk(indicePK, fonct);
/*  606 */     return makePK();
/*      */   }
/*      */   
/*      */   public String makePKCFin(String daty) {
/*  610 */     int maxSeq = getMaxColonneFactFin(daty) + 1;
/*  611 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*  612 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
/*      */   }
/*      */   
/*      */   public String makePKCFinEntite(String daty, String entite) {
/*  616 */     int maxSeq = getMaxColonneFactFinEntite(daty, entite) + 1;
/*  617 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*  618 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
/*      */   }
/*      */   
/*      */   public void setIndicePk(String indice) {
/*  622 */     this.INDICE_PK = indice;
/*      */   }
/*      */   
/*      */   public void setNomProcedureSequence(String seq) {
/*  626 */     this.nomProcedureSequence = seq;
/*      */   }
/*      */   
/*      */   public void setLonguerClePrimaire(int longueur) {
/*  630 */     if (longueur > 0) {
/*  631 */       this.longuerClePrimaire = longueur;
/*      */     }
/*      */   }
/*      */   
/*      */   public String getNomTable() {
/*  636 */     if (this.nomTable == null) {
/*  637 */       if (this.nomTableSelect == null) {
/*  638 */         return getClassName();
/*      */       }
/*  640 */       return this.nomTableSelect.trim();
/*      */     } 
/*  642 */     return this.nomTable.trim();
/*      */   }
/*      */   
/*      */   public void setNomTable(String table) {
/*  646 */     if (table != null && table.compareTo("") != 0) {
/*  647 */       this.nomTable = table;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getClassName() {
/*  656 */     return getClass().getName();
/*      */   }
/*      */   
/*      */   public String getValColLibelle() {
/*  660 */     return this.columnlibelle;
/*      */   }
/*      */   
/*      */   public void setValColLibelle(String columnlib) {
/*  664 */     this.columnlibelle = columnlib;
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
/*      */   public Field[] getFieldList() throws Exception {
/*  698 */     return ListeColonneTable.getFieldListeHeritage(this);
/*      */   }
/*      */   
/*      */   public void setNombreChamp() {
/*  702 */     Class<?> cls = getClass();
/*  703 */     Field[] fieldlist = cls.getDeclaredFields();
/*  704 */     this.nombreChamp = fieldlist.length;
/*      */   }
/*      */   
/*      */   public void setNombreChamp(int nouveau) {
/*  708 */     this.nombreChamp = nouveau;
/*      */   }
/*      */   
/*      */   public void setFieldList() {
/*      */     try {
/*  713 */       this.cls = getClass();
/*  714 */       Field[] fieldlist = this.cls.getDeclaredFields();
/*  715 */       for (int i = 0; i < fieldlist.length; i++) {
/*  716 */         this.champ.add(i, fieldlist[i]);
/*      */       }
/*      */       
/*  719 */       this.nombreChamp = fieldlist.length;
/*  720 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFieldList(Field a) {
/*      */     try {
/*  727 */       this.champ.add(this.nombreChamp, a);
/*  728 */       this.nombreChamp++;
/*  729 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getTypeMAPField(Field fld) {
/*  735 */     String nomClasse = fld.getType().getName();
/*  736 */     if (nomClasse.equals("boolean")) {
/*  737 */       return 0;
/*      */     }
/*  739 */     if (nomClasse.equals("byte")) {
/*  740 */       return 1;
/*      */     }
/*  742 */     if (nomClasse.equals("short")) {
/*  743 */       return 2;
/*      */     }
/*  745 */     if (nomClasse.equals("int")) {
/*  746 */       return 3;
/*      */     }
/*  748 */     if (nomClasse.equals("long")) {
/*  749 */       return 4;
/*      */     }
/*  751 */     if (nomClasse.equals("float")) {
/*  752 */       return 5;
/*      */     }
/*  754 */     if (nomClasse.equals("Real")) {
/*  755 */       return 5;
/*      */     }
/*  757 */     if (nomClasse.equals("double")) {
/*  758 */       return 6;
/*      */     }
/*  760 */     if (nomClasse.equals("java.lang.String")) {
/*  761 */       return 10;
/*      */     }
/*  763 */     if (nomClasse.equals("java.sql.Date")) {
/*  764 */       return 21;
/*      */     }
/*  766 */     if (nomClasse.equals("java.sql.Time")) {
/*  767 */       return 22;
/*      */     }
/*  769 */     if (nomClasse.equals("java.sql.Blob")) {
/*  770 */       return 31;
/*      */     }
/*  772 */     if (nomClasse.equals("java.sql.Clob")) {
/*  773 */       return 32;
/*      */     }
/*  775 */     if (nomClasse.equals("java.lang.Number")) {
/*  776 */       return 34;
/*      */     }
/*  778 */     if (nomClasse.equals("java.sql.Timestamp")) {
/*  779 */       return 35;
/*      */     }
/*  781 */     return !nomClasse.equals("java.lang.Integer") ? -1 : 33;
/*      */   }
/*      */ 
/*      */   
/*      */   public int deleteToTableWithHisto(String refUser, Connection con) throws Exception {
/*      */     try {
/*  787 */       String temps = refUser;
/*  788 */       if (refUser != null && refUser.contains("/")) {
/*  789 */         String[] g = Utilitaire.split(refUser, "/");
/*  790 */         refUser = g[0];
/*      */       } 
/*  792 */       controlerDelete(con);
/*  793 */       MapHistorique histo = new MapHistorique(getNomTable(), "Suppression par " + temps, refUser, getTuppleID());
/*      */       
/*  795 */       histo.setObjet(getClassName());
/*      */       
/*  797 */       ClassMAPTable obj = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/*  798 */       obj.setNomTable(getNomTable());
/*  799 */       if (obj != null);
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
/*      */ 
/*      */       
/*  821 */       int r = deleteToTable(con);
/*  822 */       if (r >= 1) {
/*  823 */         histo.insertToTable(con);
/*  824 */         return r;
/*      */       }
/*      */     
/*  827 */     } catch (Exception ex) {
/*  828 */       if (con != null) con.rollback();
/*      */       
/*  830 */       throw new Exception(ex.getMessage());
/*      */     } 
/*  832 */     return 0;
/*      */   }
/*      */   
/*      */   public int deleteToTableWithHisto(String refUser) throws Exception {
/*  836 */     Connection con = null;
/*      */     try {
/*  838 */       con = (new UtilDB()).GetConn();
/*  839 */       con.setAutoCommit(false);
/*  840 */       deleteToTableWithHisto(refUser, con);
/*  841 */       con.commit();
/*  842 */       return 1;
/*  843 */     } catch (SQLException e) {
/*  844 */       throw e;
/*  845 */     } catch (Exception ex) {
/*  846 */       if (con != null) con.rollback(); 
/*  847 */       ex.printStackTrace();
/*  848 */       throw new Exception(ex.getMessage());
/*      */     } finally {
/*  850 */       if (con != null) {
/*  851 */         con.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public int deleteToTable(Connection cDb) throws Exception
/*      */   {
/*  858 */     PreparedStatement insertHistoSync = null;
/*      */ 
/*      */     
/*  861 */     String tableName = getNomTable();
/*  862 */     PreparedStatement stmt = null;
/*  863 */     Field fld = null;
/*  864 */     String sqlQry = "DELETE FROM " + tableName;
/*  865 */     int retoure = 0;
/*      */ 
/*      */     
/*  868 */     try { sqlQry = sqlQry + " WHERE " + getAttributIDName() + " = '" + getTuppleID() + "'";
/*  869 */       stmt = cDb.prepareStatement(sqlQry);
/*  870 */       retoure = stmt.executeUpdate();
/*  871 */       if ((isSynchro() & ((retoure == 1) ? 1 : 0)) != 0 && 
/*  872 */         tableName.compareTo("REQUETE_A_ENVOYER") != 0 && tableName.compareToIgnoreCase("HISTORIQUE") != 0) {
/*  873 */         String query = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE,SERVEUR) VALUES ('RQ'||getSeqRequeteAEnvoyer()),?,?,?,?,?,null)";
/*  874 */         insertHistoSync = cDb.prepareStatement(query);
/*  875 */         insertHistoSync.setString(1, "DELETE");
/*  876 */         insertHistoSync.setString(2, tableName);
/*  877 */         insertHistoSync.setString(3, sqlQry);
/*  878 */         insertHistoSync.setDate(4, Utilitaire.dateDuJourSql());
/*  879 */         insertHistoSync.setString(5, Utilitaire.heureCourante());
/*  880 */         insertHistoSync.executeUpdate();
/*      */       } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  909 */       return retoure; }
/*      */     catch (SQLException sqlex) { throw new Exception(sqlex.getMessage()); }
/*      */     catch (Exception e) {  }
/*      */     finally { Exception exception = null; try { if (stmt != null)
/*      */           stmt.close();  if (insertHistoSync != null)
/*      */           insertHistoSync.close();  }
/*      */       catch (Exception se) { Log.setLog(getClassName() + " - probleme de fermeture d'1 Statement "); }
/*      */        }
/*  917 */      } public int deleteToTable(String where, Connection cDb) throws Exception { String tableName = getNomTable();
/*  918 */     PreparedStatement stmt = null;
/*  919 */     Field fld = null;
/*  920 */     String sqlQry = "DELETE FROM " + tableName;
/*  921 */     int retoure = 0;
/*      */ 
/*      */     
/*  924 */     try { sqlQry = sqlQry + " WHERE " + where;
/*  925 */       stmt = cDb.prepareStatement(sqlQry);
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
/*  956 */       return retoure; }
/*      */     catch (SQLException sqlex) { throw new Exception(sqlex.getMessage()); }
/*      */     catch (Exception e) {  }
/*      */     finally { Exception exception = null; try {
/*      */         if (stmt != null)
/*      */           stmt.close(); 
/*      */       } catch (Exception se) {
/*      */         Log.setLog(getClassName() + " - probleme de fermeture d'1 Statement ");
/*      */       }  }
/*  965 */      } public int deleteToTableGroupe(Connection cDb) throws Exception { String tableName = getNomTable();
/*  966 */     Statement stmt = null;
/*  967 */     Field fld = null;
/*  968 */     String sqlQry = "DELETE FROM " + tableName;
/*  969 */     int retoure = 0;
/*      */ 
/*      */     
/*  972 */     try { sqlQry = sqlQry + " WHERE " + CGenUtil.makeWhere(this);
/*  973 */       stmt = cDb.createStatement();
/*      */       
/*  975 */       int retour = stmt.executeUpdate(sqlQry);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1000 */       return retoure; } catch (Exception e) {  }
/*      */     finally { Exception exception = null; try { if (stmt != null)
/*      */           stmt.close();  }
/*      */       catch (Exception se) { Log.setLog(getClassName() + " - probleme de fermeture d'1 Statement "); }
/*      */        }
/* 1005 */      } public int deleteToTable() { UtilDB util = new UtilDB();
/* 1006 */     Connection c = null;
/*      */     
/*      */     try {
/* 1009 */       c = util.GetConn();
/* 1010 */       c.setAutoCommit(false);
/* 1011 */       int i = deleteToTable(c);
/* 1012 */       return i;
/* 1013 */     } catch (Exception e) {
/* 1014 */       if (c != null) {
/*      */         try {
/* 1016 */           c.rollback();
/* 1017 */         } catch (SQLException e1) {
/* 1018 */           e1.printStackTrace();
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 1023 */       int j = 0;
/* 1024 */       return j;
/*      */     } finally {
/*      */       try {
/* 1027 */         if (c != null) {
/* 1028 */           c.close();
/*      */         }
/*      */       }
/* 1031 */       catch (Exception exception) {}
/*      */     }  }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int deleteToTable(ClassMAPTable histo) throws ErreurDAO {
/* 1038 */     UtilDB util = new UtilDB();
/* 1039 */     Connection c = null;
/*      */     try {
/* 1041 */       c = util.GetConn();
/* 1042 */       c.setAutoCommit(false);
/* 1043 */       histo.insertToTable(c);
/* 1044 */       int i = deleteToTable(c);
/* 1045 */       c.commit();
/* 1046 */       int j = 1;
/* 1047 */       return j;
/* 1048 */     } catch (Exception e) {
/*      */       try {
/* 1050 */         if (c != null) c.rollback(); 
/* 1051 */         throw new ErreurDAO(String.valueOf(String.valueOf((new StringBuffer("ERREUR deleteToTable ")).append(e.getMessage()).append(" ").append(e.getMessage()))));
/* 1052 */       } catch (Exception ee) {
/* 1053 */         throw new ErreurDAO(String.valueOf(String.valueOf((new StringBuffer("ERREUR SQL ")).append(e.getMessage()).append(" ").append(ee.getMessage()))));
/*      */       } 
/*      */     } finally {
/*      */       try {
/* 1057 */         if (c != null) {
/* 1058 */           c.close();
/*      */         }
/*      */       }
/* 1061 */       catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getComandeUpdate(Connection cDb) throws Exception {
/* 1066 */     String retour = "update " + getNomTable() + " set ";
/* 1067 */     Field[] fieldlist = ListeColonneTable.getChampBase(this, cDb);
/* 1068 */     for (int i = 0; i < fieldlist.length; i++) {
/* 1069 */       Field fld = fieldlist[i];
/* 1070 */       String valStr = "''";
/* 1071 */       Object valeurChamp = getValField(fld);
/* 1072 */       if (valeurChamp == null) {
/* 1073 */         valStr = "null";
/* 1074 */       } else if (valeurChamp != null) {
/* 1075 */         Integer it; Long lo; String valeurString; switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 1077 */             valStr = "'" + ((Boolean)getValField(fld)).booleanValue() + "'";
/*      */             break;
/*      */           
/*      */           case 1:
/* 1081 */             valStr = "'" + ((Byte)getValField(fld)).byteValue() + "'";
/*      */             break;
/*      */           
/*      */           case 2:
/* 1085 */             valStr = "'" + ((Byte)getValField(fld)).byteValue() + "'";
/*      */             break;
/*      */           
/*      */           case 3:
/* 1089 */             it = (Integer)getValField(fld);
/* 1090 */             valStr = "" + it.intValue() + "";
/*      */             break;
/*      */           
/*      */           case 4:
/* 1094 */             lo = (Long)getValField(fld);
/* 1095 */             valStr = "" + lo.longValue() + "";
/*      */             break;
/*      */           
/*      */           case 5:
/* 1099 */             valStr = "" + ((Float)getValField(fld)).floatValue() + "";
/*      */             break;
/*      */           
/*      */           case 6:
/* 1103 */             valStr = "" + ((Double)getValField(fld)).doubleValue() + "";
/*      */             break;
/*      */           
/*      */           case 10:
/* 1107 */             valeurString = (String)valeurChamp;
/* 1108 */             valStr = (valeurString.compareTo("") == 0) ? "null" : ("'" + valeurString.replace("'", "`") + "'");
/*      */             break;
/*      */           
/*      */           case 21:
/* 1112 */             if ((Date)getValField(fld) != null) {
/* 1113 */               valStr = "'" + Utilitaire.formatterDatySql((Date)getValField(fld)) + "'"; break;
/*      */             } 
/* 1115 */             valStr = "'null'";
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 35:
/* 1122 */             if ((Timestamp)getValField(fld) != null) {
/* 1123 */               valStr = "TO_TIMESTAMP('" + (Timestamp)getValField(fld) + "','YYYY-MM-DD HH24:MI:SS:FF')"; break;
/*      */             } 
/* 1125 */             valStr = "null";
/*      */             break;
/*      */         } 
/*      */       
/*      */       } 
/* 1130 */       retour = retour + fld.getName() + " = " + valStr + " ";
/* 1131 */       if (i + 1 < fieldlist.length) {
/* 1132 */         retour = retour + ", ";
/*      */       }
/*      */     } 
/* 1135 */     retour = retour + " where " + getAttributIDName() + "='" + getTuppleID() + "'";
/* 1136 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int updateToTable(Connection cDb) throws Exception {
/* 1142 */     String tableName = getNomTable();
/* 1143 */     PreparedStatement stmt = null, insertHistoSync = null;
/* 1144 */     Field fld = null;
/* 1145 */     String sqlQry = String.valueOf(String.valueOf((new StringBuffer("UPDATE ")).append(tableName).append(" SET ")));
/*      */     try {
/* 1147 */       Field[] fieldlist = ListeColonneTable.getChampBase(this, cDb);
/*      */       
/* 1149 */       for (int i = 0; i < fieldlist.length; i++) {
/* 1150 */         fld = fieldlist[i];
/* 1151 */         sqlQry = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(sqlQry)))).append(fld.getName()).append(" = ? ")));
/* 1152 */         if (i + 1 < fieldlist.length) {
/* 1153 */           sqlQry = String.valueOf(String.valueOf(sqlQry)).concat(", ");
/*      */         }
/*      */       } 
/*      */       
/* 1157 */       sqlQry = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(sqlQry)))).append(" WHERE ").append(getAttributIDName()).append(" = ? ")));
/*      */       
/* 1159 */       stmt = cDb.prepareStatement(sqlQry);
/* 1160 */       String enTete = "UPDATE " + tableName + " SET ";
/* 1161 */       for (int k = 0; k < fieldlist.length; k++) {
/* 1162 */         Integer it; Long lo; String valeurString; fld = fieldlist[k];
/*      */         
/* 1164 */         String valStr = "";
/* 1165 */         switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 1167 */             stmt.setBoolean(k + 1, ((Boolean)getValField(fld)).booleanValue());
/* 1168 */             valStr = "'" + ((Boolean)getValField(fld)).booleanValue() + "'";
/*      */             break;
/*      */           
/*      */           case 1:
/* 1172 */             stmt.setByte(k + 1, ((Byte)getValField(fld)).byteValue());
/* 1173 */             valStr = "'" + ((Byte)getValField(fld)).byteValue() + "'";
/*      */             break;
/*      */           
/*      */           case 2:
/* 1177 */             stmt.setShort(k + 1, ((Short)getValField(fld)).shortValue());
/* 1178 */             valStr = "'" + ((Byte)getValField(fld)).byteValue() + "'";
/*      */             break;
/*      */           
/*      */           case 3:
/* 1182 */             it = (Integer)getValField(fld);
/* 1183 */             stmt.setInt(k + 1, it.intValue());
/* 1184 */             valStr = "" + it.intValue() + "";
/*      */             break;
/*      */           
/*      */           case 4:
/* 1188 */             lo = (Long)getValField(fld);
/* 1189 */             stmt.setLong(k + 1, lo.longValue());
/* 1190 */             valStr = "" + lo.longValue() + "";
/*      */             break;
/*      */           
/*      */           case 5:
/* 1194 */             stmt.setFloat(k + 1, ((Float)getValField(fld)).floatValue());
/* 1195 */             valStr = "" + ((Float)getValField(fld)).floatValue() + "";
/*      */             break;
/*      */           
/*      */           case 6:
/* 1199 */             stmt.setDouble(k + 1, ((Double)getValField(fld)).doubleValue());
/* 1200 */             valStr = "" + ((Double)getValField(fld)).doubleValue() + "";
/*      */             break;
/*      */           
/*      */           case 10:
/* 1204 */             valeurString = (String)getValField(fld);
/* 1205 */             if (valeurString != null && valeurString.compareTo("") == 0) {
/* 1206 */               valeurString = null;
/*      */             }
/* 1208 */             stmt.setString(k + 1, valeurString);
/* 1209 */             valStr = (valeurString == null) ? "null" : ("'" + valeurString.replace("'", "`") + "'");
/*      */             break;
/*      */           
/*      */           case 21:
/* 1213 */             stmt.setDate(k + 1, (Date)getValField(fld));
/* 1214 */             if ((Date)getValField(fld) != null) {
/* 1215 */               valStr = "'" + Utilitaire.formatterDatySql((Date)getValField(fld)) + "'"; break;
/*      */             } 
/* 1217 */             valStr = "'null'";
/*      */             break;
/*      */           
/*      */           case 22:
/* 1221 */             stmt.setTime(k + 1, (Time)getValField(fld));
/*      */             break;
/*      */           
/*      */           case 33:
/* 1225 */             stmt.setInt(k + 1, ((Integer)getValField(fld)).intValue());
/*      */             break;
/*      */           case 35:
/* 1228 */             stmt.setTimestamp(k + 1, (Timestamp)getValField(fld));
/* 1229 */             if ((Timestamp)getValField(fld) != null) {
/* 1230 */               valStr = "TO_TIMESTAMP('" + (Timestamp)getValField(fld) + "','YYYY-MM-DD HH24:MI:SS:FF')"; break;
/*      */             } 
/* 1232 */             valStr = "null";
/*      */             break;
/*      */         } 
/*      */         
/* 1236 */         valStr = (valStr.compareToIgnoreCase("'null'") == 0) ? null : valStr;
/* 1237 */         if (k + 1 < fieldlist.length) {
/* 1238 */           enTete = enTete + fld.getName() + "=" + valStr + ", ";
/*      */         } else {
/* 1240 */           enTete = enTete + fld.getName() + "=" + valStr + " ";
/*      */         } 
/*      */       } 
/*      */       
/* 1244 */       stmt.setString(fieldlist.length + 1, getTuppleID());
/*      */       
/* 1246 */       int retour = stmt.executeUpdate();
/* 1247 */       if (retour == 0) {
/* 1248 */         throw new Exception("Erreur modification dans la table");
/*      */       }
/*      */       
/* 1251 */       enTete = enTete + " WHERE " + getAttributIDName() + " = '" + getTuppleID() + "'";
/* 1252 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1253 */         System.out.println("Requete update : " + enTete); 
/* 1254 */       if ((isSynchro() & ((retour == 1) ? 1 : 0)) != 0 && 
/* 1255 */         tableName.compareTo("REQUETE_A_ENVOYER") != 0 && tableName.compareToIgnoreCase("HISTORIQUE") != 0) {
/* 1256 */         String query = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE,SERVEUR) VALUES ('RQ'||getSeqRequeteAEnvoyer(),?,?,?,?,?,null)";
/* 1257 */         insertHistoSync = cDb.prepareCall(query);
/* 1258 */         insertHistoSync.setString(1, "INSERT");
/* 1259 */         insertHistoSync.setString(2, tableName);
/* 1260 */         insertHistoSync.setString(3, enTete);
/* 1261 */         insertHistoSync.setDate(4, Utilitaire.dateDuJourSql());
/* 1262 */         insertHistoSync.setString(5, Utilitaire.heureCourante());
/*      */         
/* 1264 */         insertHistoSync.executeUpdate();
/*      */       } 
/*      */       
/* 1267 */       int j = 1;
/* 1268 */       return j;
/* 1269 */     } catch (Exception e) {
/* 1270 */       e.printStackTrace();
/* 1271 */       if (cDb != null) {
/* 1272 */         cDb.rollback();
/*      */       }
/* 1274 */       throw new Exception("Erreur update dans la table " + getNomTable() + " message " + e.getMessage());
/*      */     } finally {
/*      */       try {
/* 1277 */         if (stmt != null) {
/* 1278 */           stmt.close();
/*      */         }
/* 1280 */       } catch (SQLException se) {
/* 1281 */         Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - probleme de fermeture d'1 Statement "));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public int updateToTableMultiple(String col, String valCol, String[] id, Connection c) throws Exception {
/* 1287 */     String apresSet = col + "='" + valCol + "'";
/* 1288 */     String aWhere = Utilitaire.tabToString(id, "'", ",");
/* 1289 */     aWhere = " where id in(" + aWhere + ")";
/* 1290 */     return updateToTable(apresSet + aWhere, c);
/*      */   }
/*      */   
/*      */   public int updateToTableMultiple(String col, String valCol, String[] id, String apresWhere, Connection c) throws Exception {
/* 1294 */     String apresSet = col + "='" + valCol + "'";
/* 1295 */     String aWhere = Utilitaire.tabToString(id, "'", ",");
/* 1296 */     aWhere = " where id in(" + aWhere + ")";
/* 1297 */     if (apresWhere == null) apresWhere = ""; 
/* 1298 */     return updateToTable(apresSet + aWhere + " " + apresWhere, c);
/*      */   }
/*      */   
/*      */   public int updateToTableMultiple(String col, Timestamp date, String[] id, Connection c) throws Exception {
/* 1302 */     String apresSet = col + "=TO_TIMESTAMP('" + date + "','YYYY-MM-DD HH24:MI:SS:FF')";
/* 1303 */     String aWhere = Utilitaire.tabToString(id, "'", ",");
/* 1304 */     aWhere = " where id in(" + aWhere + ")";
/* 1305 */     return updateToTable(apresSet + aWhere, c);
/*      */   }
/*      */   
/*      */   public int updateToTableMultiple(String col, Timestamp date, String[] id, String apresWhere, Connection c) throws Exception {
/* 1309 */     String apresSet = col + "=TO_TIMESTAMP('" + date + "','YYYY-MM-DD HH24:MI:SS:FF')";
/* 1310 */     String aWhere = Utilitaire.tabToString(id, "'", ",");
/* 1311 */     aWhere = " where id in(" + aWhere + ")";
/* 1312 */     if (apresWhere == null) apresWhere = ""; 
/* 1313 */     return updateToTable(apresSet + aWhere + " " + apresWhere, c);
/*      */   }
/*      */   
/*      */   public int updateToTable(String apresSet, Connection cDb) throws Exception {
/* 1317 */     String tableName = getNomTable();
/* 1318 */     Statement stmt = null;
/*      */     try {
/* 1320 */       String sqlQry = "UPDATE " + tableName + " SET " + apresSet;
/* 1321 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 1322 */         System.out.println("Requete update : " + sqlQry); 
/* 1323 */       stmt = cDb.createStatement();
/* 1324 */       int retour = stmt.executeUpdate(sqlQry);
/* 1325 */       if (retour == 0) {
/* 1326 */         throw new Exception("Erreur modification dans la table");
/*      */       }
/* 1328 */       saveSynchronisation(isSynchro(), cDb, retour, "UPDATE", sqlQry);
/* 1329 */       return retour;
/* 1330 */     } catch (Exception e) {
/* 1331 */       e.printStackTrace();
/* 1332 */       if (cDb != null) {
/* 1333 */         cDb.rollback();
/*      */       }
/* 1335 */       throw new Exception("Erreur update dans la table " + getNomTable() + " message " + e.getMessage());
/*      */     } finally {
/*      */       try {
/* 1338 */         if (stmt != null) {
/* 1339 */           stmt.close();
/*      */         }
/* 1341 */       } catch (SQLException se) {
/* 1342 */         Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - probleme de fermeture d'1 Statement "));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getListeChampAInserer(Connection c) throws Exception {
/* 1348 */     Champ[] listeC = ListeColonneTable.getFromListe(this, c);
/* 1349 */     String retour = "(";
/* 1350 */     for (int i = 0; i < listeC.length; i++) {
/*      */       
/* 1352 */       if (i < listeC.length - 1) {
/*      */         
/* 1354 */         retour = retour + listeC[i].getNomColonne() + ",";
/*      */       } else {
/* 1356 */         retour = retour + listeC[i].getNomColonne() + ")";
/*      */       } 
/* 1358 */     }  return retour;
/*      */   }
/*      */   
/*      */   public String getComandeInsert(Connection c) throws Exception {
/* 1362 */     Champ[] listeC = ListeColonneTable.getFromListe(this, c);
/* 1363 */     String comande = "insert into " + getNomTable() + " " + getListeChampAInserer(c) + " values (";
/*      */     
/* 1365 */     comande = comande + "'" + CGenUtil.getValeurFieldByMethod(this, listeC[0].getNomColonne()) + "'";
/* 1366 */     for (int i = 1; i < listeC.length; i++) {
/* 1367 */       comande = comande + ",";
/* 1368 */       Object valeurChamp = CGenUtil.getValeurFieldByMethod(this, listeC[i].getNomColonne());
/* 1369 */       if (valeurChamp == null || (listeC[i].getTypeColonne().contains("char") && valeurChamp.toString().compareTo("") == 0)) {
/* 1370 */         comande = comande + " null ";
/*      */       } else {
/*      */         
/* 1373 */         String valeurInsert = valeurChamp.toString();
/* 1374 */         if (listeC[i].getTypeColonne().compareToIgnoreCase("date") == 0)
/*      */         {
/* 1376 */           valeurInsert = "'" + Utilitaire.formatterDatySql((Date)CGenUtil.getValeurFieldByMethod(this, listeC[i].getNomColonne())) + "'";
/*      */         }
/* 1378 */         if (listeC[i].getTypeColonne().contains("char")) {
/* 1379 */           if (valeurInsert != null) {
/* 1380 */             valeurInsert = valeurInsert.replace("'", " ");
/*      */           }
/* 1382 */           valeurInsert = "'" + valeurInsert + "'";
/*      */         } 
/* 1384 */         if (listeC[i].getTypeColonne().compareToIgnoreCase("timestamp") == 0)
/*      */         {
/* 1386 */           valeurInsert = "TO_TIMESTAMP('" + (Timestamp)CGenUtil.getValeurFieldByMethod(this, listeC[i].getNomColonne()) + "','YYYY-MM-DD HH24:MI:SS:FF')";
/*      */         }
/* 1388 */         comande = comande + valeurInsert;
/*      */       } 
/*      */     } 
/* 1391 */     comande = comande + ")";
/* 1392 */     return comande;
/*      */   }
/*      */ 
/*      */   
/*      */   public int executeWithRequete(String requete, Connection cDb) throws Exception {
/* 1397 */     Statement stmt = null;
/*      */     try {
/* 1399 */       stmt = cDb.createStatement();
/* 1400 */       int retour = stmt.executeUpdate(requete);
/* 1401 */       if (retour == 0) {
/* 1402 */         throw new Exception("Erreur modification dans la table");
/*      */       }
/* 1404 */       return retour;
/* 1405 */     } catch (Exception e) {
/* 1406 */       e.printStackTrace();
/* 1407 */       if (cDb != null) {
/* 1408 */         cDb.rollback();
/*      */       }
/* 1410 */       throw new Exception("Erreur update dans la table " + getNomTable() + " message " + e.getMessage());
/*      */     } finally {
/*      */       try {
/* 1413 */         if (stmt != null) {
/* 1414 */           stmt.close();
/*      */         }
/* 1416 */       } catch (SQLException se) {
/* 1417 */         Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - probleme de fermeture d'1 Statement "));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int updateToTable(String nomAttributValeur, String valeur, String nomAttributFiltre, String[] valeurFiltre, Connection cDb) throws Exception {
/* 1424 */     String apresSet = nomAttributValeur + "=" + valeur + " where ";
/* 1425 */     if (nomAttributFiltre == null || valeurFiltre == null || valeurFiltre.length == 0) {
/* 1426 */       return updateToTable(apresSet + "1<2", cDb);
/*      */     }
/* 1428 */     apresSet = apresSet + nomAttributFiltre + " in (";
/* 1429 */     for (int i = 0; i < valeurFiltre.length; i++) {
/* 1430 */       apresSet = apresSet + "'" + valeurFiltre[i] + "'";
/* 1431 */       if (i < valeurFiltre.length - 1) {
/* 1432 */         apresSet = apresSet + ",";
/*      */       }
/*      */     } 
/* 1435 */     apresSet = apresSet + ")";
/* 1436 */     return updateToTable(apresSet, cDb);
/*      */   }
/*      */   
/*      */   public int upDateToTable() {
/* 1440 */     UtilDB util = new UtilDB();
/* 1441 */     Connection c = null;
/*      */     
/*      */     try {
/* 1444 */       c = util.GetConn();
/* 1445 */       c.setAutoCommit(false);
/* 1446 */       int i = updateToTable(c);
/* 1447 */       c.commit();
/* 1448 */       return i;
/* 1449 */     } catch (Exception e) {
/* 1450 */       if (c != null) {
/*      */         try {
/* 1452 */           c.rollback();
/* 1453 */         } catch (SQLException e1) {
/* 1454 */           e1.printStackTrace();
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 1459 */       int j = 0;
/* 1460 */       return j;
/*      */     } finally {
/*      */       try {
/* 1463 */         if (c != null) {
/* 1464 */           c.close();
/*      */         }
/* 1466 */         util.close_connection();
/* 1467 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private Historique_valeur genereHistorique(ClassMAPTable objet, MapHistorique histo, String idHistoriqueValeur, Connection c) throws Exception {
/* 1473 */     Historique_valeur valeur = new Historique_valeur();
/* 1474 */     Champ[] champs = ListeColonneTable.getFromListe(objet, c);
/* 1475 */     for (int i = 0; i < champs.length; i++) {
/* 1476 */       int temp = i + 1;
/* 1477 */       valeur.setValChamp("val" + temp, champs[i].getNomColonne() + ":" + objet.getValInsert(champs[i].getNomColonne()));
/*      */     } 
/* 1479 */     valeur.setIdhisto(histo.getIdHistorique());
/* 1480 */     valeur.setRefhisto(objet.getTuppleID());
/* 1481 */     valeur.setNom_table(objet.getValInsert("nomTable"));
/* 1482 */     valeur.setNom_classe(objet.getClassName());
/* 1483 */     valeur.setVal40(getMemo());
/* 1484 */     valeur.setIpuser(idHistoriqueValeur);
/* 1485 */     valeur.construirePK(c);
/* 1486 */     return valeur;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getNomTableHistoriqueValeur() {
/* 1491 */     if (this.nomTableHistoriqueValeur == null) return this.nomTable; 
/* 1492 */     return this.nomTableHistoriqueValeur;
/*      */   }
/*      */   
/*      */   public void setNomTableHistoriqueValeur(String nomTableHistoriqueValeur) {
/* 1496 */     this.nomTableHistoriqueValeur = nomTableHistoriqueValeur;
/*      */   }
/*      */   
/*      */   public int updateToTableWithHisto(String refUser, Connection c) throws Exception {
/* 1500 */     boolean estOuvert = false;
/*      */     try {
/* 1502 */       if (c == null) {
/*      */         
/* 1504 */         c = (new UtilDB()).GetConn();
/* 1505 */         estOuvert = true;
/*      */       } 
/* 1507 */       String temps = refUser;
/* 1508 */       if (refUser != null && refUser.contains("/")) {
/* 1509 */         String[] g = Utilitaire.split(refUser, "/");
/* 1510 */         refUser = g[0];
/*      */       } 
/* 1512 */       String action = "Modification";
/* 1513 */       if (this instanceof ClassEtat && getActionValidation() != null && !getActionValidation().equalsIgnoreCase("")) action = "Validation"; 
/* 1514 */       MapHistorique histo = new MapHistorique(getNomTable(), action + " par " + temps, refUser, getTuppleID(), c);
/* 1515 */       histo.setObjet(getClassName());
/* 1516 */       ClassMAPTable obj = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/* 1517 */       if (obj != null) {
/* 1518 */         ClassMAPTable[] tabObj = null;
/* 1519 */         if (getEstHistorise()) {
/* 1520 */           obj.setNomTableSelect(getNomTableHistoriqueValeur());
/* 1521 */           tabObj = (ClassMAPTable[])CGenUtil.rechercher(obj, null, null, c, " and " + obj.getAttributIDName() + " = '" + getTuppleID() + "'");
/*      */         } 
/*      */         
/* 1524 */         if (tabObj != null && tabObj.length != 0) {
/*      */           
/* 1526 */           Historique_valeur valeur = genereHistorique(tabObj[0], histo, null, c);
/* 1527 */           valeur.insertToTable(c);
/*      */           
/* 1529 */           if (this instanceof ClassMere) {
/* 1530 */             ClassMere mere = (ClassMere)this;
/* 1531 */             ClassFille classFille = (ClassFille)Class.forName(mere.getNomClasseFille()).newInstance();
/* 1532 */             ClassFille[] filles = mere.getFille(classFille.getNomTableHistoriqueValeur(), c, "");
/* 1533 */             for (int i = 0; i < filles.length; i++) {
/* 1534 */               Historique_valeur historiqueFille = genereHistorique(filles[i], histo, valeur.getId(), c);
/* 1535 */               historiqueFille.insertToTable(c);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1540 */       return updateToTableWithHisto((ClassMAPTable)histo, c);
/* 1541 */     } catch (Exception e) {
/* 1542 */       e.printStackTrace();
/* 1543 */       throw new Exception("ERREUR UPDATE 2" + e.getMessage() + " message erruer " + e.getMessage());
/*      */     }
/*      */     finally {
/*      */       
/* 1547 */       if (c != null && estOuvert)
/*      */       {
/* 1549 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int updateToTableWithHisto(String refUser) throws Exception {
/* 1557 */     UtilDB util = new UtilDB();
/* 1558 */     Connection c = null;
/*      */     try {
/* 1560 */       c = util.GetConn();
/* 1561 */       c.setAutoCommit(false);
/* 1562 */       int i = updateToTableWithHisto(refUser, c);
/* 1563 */       c.commit();
/* 1564 */       return i;
/* 1565 */     } catch (Exception e) {
/* 1566 */       if (c != null) {
/*      */         try {
/* 1568 */           c.rollback();
/* 1569 */         } catch (SQLException e1) {
/* 1570 */           e1.printStackTrace();
/*      */         } 
/*      */       }
/* 1573 */       throw new Exception("ERREUR Update 1 ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/*      */       try {
/* 1576 */         if (c != null) {
/* 1577 */           c.close();
/*      */         }
/* 1579 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int insertToTableWithHisto(String refUser) throws Exception {
/*      */     try {
/* 1587 */       String temps = refUser;
/* 1588 */       if (refUser != null && refUser.contains("/")) {
/* 1589 */         String[] g = Utilitaire.split(refUser, "/");
/* 1590 */         refUser = g[0];
/*      */       } 
/* 1592 */       MapHistorique histo = new MapHistorique(getNomTable(), "Insertion par " + temps, refUser, getTuppleID());
/* 1593 */       int i = insertToTable((ClassMAPTable)histo);
/* 1594 */       if (getEstIndexable()) {
/* 1595 */         HistoInsert histoInsert = new HistoInsert(getClassName(), "Insertion par " + temps, refUser, getTuppleID());
/* 1596 */         histoInsert.setRemarque(findRemarque());
/* 1597 */         histoInsert.insertToTable();
/*      */       } 
/* 1599 */       return i;
/* 1600 */     } catch (Exception e) {
/* 1601 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void saveSynchronisation(boolean isMirroring, Connection c, int retour, String action, String requette) throws Exception {
/* 1607 */     PreparedStatement insertHistoSync = null;
/*      */     try {
/* 1609 */       if (isSynchro())
/*      */       {
/*      */ 
/*      */         
/* 1613 */         if ((isSynchro() & ((retour == 1) ? 1 : 0)) != 0)
/*      */         {
/* 1615 */           if (getNomTable().compareTo("REQUETE_A_ENVOYER") != 0) {
/* 1616 */             String query = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE) VALUES ('RAE00'||getSeqRequeteAEnvoyer(),?,?,?,?,?)";
/* 1617 */             insertHistoSync = c.prepareCall(query);
/* 1618 */             insertHistoSync.setString(1, action);
/* 1619 */             insertHistoSync.setString(2, getNomTable());
/* 1620 */             insertHistoSync.setString(3, requette);
/* 1621 */             insertHistoSync.setDate(4, Utilitaire.dateDuJourSql());
/* 1622 */             insertHistoSync.setString(5, Utilitaire.heureCouranteHMS());
/* 1623 */             insertHistoSync.executeUpdate();
/*      */           } 
/*      */         }
/*      */       }
/* 1627 */     } catch (Exception e) {
/* 1628 */       c.rollback();
/* 1629 */       throw e;
/*      */     } finally {
/* 1631 */       if (insertHistoSync != null) {
/* 1632 */         insertHistoSync.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public int updateToTableDirecte(String req, Connection c) throws Exception {
/* 1638 */     boolean estOuvert = false;
/*      */     try {
/* 1640 */       if (c == null) {
/*      */         
/* 1642 */         c = (new UtilDB()).GetConn();
/* 1643 */         estOuvert = false;
/*      */       } 
/* 1645 */       Statement s = c.createStatement();
/* 1646 */       int valiny = s.executeUpdate(req);
/* 1647 */       saveSynchronisation(isSynchro(), c, valiny, "UPDATE", req);
/* 1648 */       return valiny;
/*      */     }
/* 1650 */     catch (Exception e) {
/*      */       
/* 1652 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/* 1656 */       if (c != null && estOuvert == true) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getFK(String attributName, ClassMAPTable classeFK, String nT, Connection c) throws Exception {
/* 1667 */     String valAttr = CGenUtil.getValeurInsert(this, attributName);
/* 1668 */     classeFK.setTuppleId(valAttr);
/* 1669 */     if (nT != null && nT.compareToIgnoreCase("") != 0) classeFK.setNomTable(nT); 
/* 1670 */     return classeFK.getById(classeFK.getTuppleID(), null, c);
/*      */   }
/*      */   
/*      */   public String findRemarque(Connection c) throws Exception {
/* 1674 */     String remarques = "";
/*      */     
/*      */     try {
/* 1677 */       Champ[] fields = ListeColonneTable.getFromListe(this, c);
/* 1678 */       for (int i = 0; i < fields.length; i++) {
/* 1679 */         if (fields[i].getNomColonne().compareToIgnoreCase("remarque") == 0) {
/* 1680 */           remarques = remarques + CGenUtil.getValeurInsert(this, "remarque");
/* 1681 */           remarques = remarques + " ";
/* 1682 */         } else if (fields[i].getNomColonne().compareToIgnoreCase("libelle") == 0) {
/* 1683 */           remarques = remarques + CGenUtil.getValeurInsert(this, "libelle");
/* 1684 */           remarques = remarques + " ";
/* 1685 */         } else if (fields[i].getNomColonne().compareToIgnoreCase("designation") == 0) {
/* 1686 */           remarques = remarques + CGenUtil.getValeurInsert(this, "designation");
/* 1687 */           remarques = remarques + " ";
/*      */         }
/* 1689 */         else if (fields[i].getNomColonne().compareToIgnoreCase("val") == 0) {
/* 1690 */           remarques = remarques + CGenUtil.getValeurInsert(this, "val");
/* 1691 */           remarques = remarques + " ";
/*      */         }
/* 1693 */         else if (fields[i].getNomColonne().compareToIgnoreCase("explication") == 0) {
/* 1694 */           remarques = remarques + CGenUtil.getValeurInsert(this, "explication");
/* 1695 */           remarques = remarques + " ";
/*      */         }
/* 1697 */         else if (fields[i].getNomColonne().compareToIgnoreCase("numero") == 0) {
/* 1698 */           remarques = remarques + CGenUtil.getValeurInsert(this, "numero");
/* 1699 */           remarques = remarques + " ";
/*      */         } 
/*      */       } 
/* 1702 */     } catch (Exception e) {
/* 1703 */       throw e;
/*      */     } 
/* 1705 */     return remarques;
/*      */   }
/*      */   
/*      */   public String findRemarque() throws Exception {
/* 1709 */     String remarques = "";
/*      */     
/*      */     try {
/* 1712 */       Champ[] fields = ListeColonneTable.getFromListe(this, null);
/* 1713 */       for (int i = 0; i < fields.length; i++) {
/* 1714 */         if (fields[i].getNomColonne().compareToIgnoreCase("remarque") == 0) {
/* 1715 */           remarques = remarques + CGenUtil.getValeurInsert(this, "remarque");
/* 1716 */           remarques = remarques + " ";
/* 1717 */         } else if (fields[i].getNomColonne().compareToIgnoreCase("libelle") == 0) {
/* 1718 */           remarques = remarques + CGenUtil.getValeurInsert(this, "libelle");
/* 1719 */           remarques = remarques + " ";
/* 1720 */         } else if (fields[i].getNomColonne().compareToIgnoreCase("designation") == 0) {
/* 1721 */           remarques = remarques + CGenUtil.getValeurInsert(this, "designation");
/* 1722 */           remarques = remarques + " ";
/*      */         }
/* 1724 */         else if (fields[i].getNomColonne().compareToIgnoreCase("val") == 0) {
/* 1725 */           remarques = remarques + CGenUtil.getValeurInsert(this, "val");
/* 1726 */           remarques = remarques + " ";
/*      */         }
/* 1728 */         else if (fields[i].getNomColonne().compareToIgnoreCase("explication") == 0) {
/* 1729 */           remarques = remarques + CGenUtil.getValeurInsert(this, "explication");
/* 1730 */           remarques = remarques + " ";
/*      */         }
/* 1732 */         else if (fields[i].getNomColonne().compareToIgnoreCase("numero") == 0) {
/* 1733 */           remarques = remarques + CGenUtil.getValeurInsert(this, "numero");
/* 1734 */           remarques = remarques + " ";
/*      */         } 
/*      */       } 
/* 1737 */     } catch (Exception e) {
/* 1738 */       throw e;
/*      */     } 
/* 1740 */     return remarques;
/*      */   }
/*      */   public ResultatEtSomme rechercherPage(String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, Connection c, int npp) throws Exception {
/* 1743 */     return CGenUtil.rechercherPage(this, colInt, valInt, numPage, apresWhere, nomColSomme, c, npp);
/*      */   }
/*      */   public ResultatEtSomme rechercherPageGroupe(ClassMAPTable e, String[] groupe, String[] sommeGroupe, String[] colInt, String[] valInt, int numPage, String apresWhere, String[] nomColSomme, String ordre, Connection c, int npp) throws Exception {
/* 1746 */     return CGenUtil.rechercherPageGroupe(e, groupe, sommeGroupe, colInt, valInt, numPage, apresWhere, nomColSomme, ordre, c, npp);
/*      */   }
/*      */   public String rajoutRemarque(Connection c) throws Exception {
/* 1749 */     return "";
/*      */   }
/*      */ 
/*      */   
/*      */   public int insertToTableWithHisto(String refUser, Connection c) throws Exception {
/*      */     try {
/* 1755 */       String temps = refUser;
/* 1756 */       if (refUser != null && refUser.contains("/")) {
/* 1757 */         String[] g = Utilitaire.split(refUser, "/");
/* 1758 */         refUser = g[0];
/*      */       } 
/* 1760 */       MapHistorique histo = new MapHistorique(getNomTable(), "Insertion par " + temps, refUser, getTuppleID(), c);
/* 1761 */       histo.setObjet(getClassName());
/* 1762 */       int i = insertToTable((ClassMAPTable)histo, c);
/* 1763 */       if (getEstIndexable()) {
/* 1764 */         HistoInsert histoInsert = new HistoInsert(getClassName(), "Insertion par " + temps, refUser, getTuppleID(), c);
/* 1765 */         histoInsert.setRemarque(findRemarque());
/* 1766 */         histoInsert.setRemarque(histoInsert.getRemarque() + " " + rajoutRemarque(c));
/* 1767 */         histoInsert.insertToTable(c);
/*      */       } 
/* 1769 */       return i;
/*      */ 
/*      */     
/*      */     }
/* 1773 */     catch (Exception e) {
/* 1774 */       e.printStackTrace();
/* 1775 */       c.rollback();
/* 1776 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int updateToTableWithHisto(ClassMAPTable histo, Connection c) throws Exception {
/* 1783 */     UtilDB util = new UtilDB();
/*      */     try {
/* 1785 */       histo.insertToTable(c);
/* 1786 */       int i = updateToTable(c);
/* 1787 */       if (getEstIndexable()) {
/* 1788 */         String refUser = histo.getClass().getDeclaredMethod("getIdUtilisateur", new Class[0]).invoke(histo, new Object[0]).toString();
/* 1789 */         HistoInsert histoInsert = new HistoInsert();
/* 1790 */         histoInsert.setRefObjet(getTuppleID());
/* 1791 */         HistoInsert[] histotable = (HistoInsert[])CGenUtil.rechercher((ClassMAPTable)histoInsert, null, null, c, "");
/* 1792 */         if (histotable == null || histotable.length == 0) {
/*      */           
/* 1794 */           System.out.println("HISTORIQUE INSERT DE CETTE OBJECT NULL");
/*      */         } else {
/*      */           
/* 1797 */           histotable[0].setRemarque(findRemarque());
/* 1798 */           histotable[0].updateToTable(c);
/*      */         } 
/*      */       } 
/* 1801 */       return i;
/* 1802 */     } catch (Exception e) {
/* 1803 */       e.printStackTrace();
/* 1804 */       throw new Exception("ERREUR Modification table 3 " + e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int updateToTableWithHisto(ClassMAPTable histo) throws ErreurDAO {
/* 1810 */     UtilDB util = new UtilDB();
/* 1811 */     Connection c = null;
/*      */     try {
/* 1813 */       c = util.GetConn();
/* 1814 */       c.setAutoCommit(false);
/* 1815 */       histo.insertToTable(c);
/* 1816 */       int i = updateToTable(c);
/* 1817 */       if (getEstIndexable()) {
/* 1818 */         String refUser = histo.getClass().getDeclaredMethod("getIdUtilisateur", new Class[0]).invoke(histo, new Object[0]).toString();
/* 1819 */         HistoInsert histoInsert = new HistoInsert();
/* 1820 */         histoInsert.setRefObjet(getTuppleID());
/* 1821 */         HistoInsert[] histotable = (HistoInsert[])CGenUtil.rechercher((ClassMAPTable)histoInsert, null, null, c, "");
/* 1822 */         if (histotable == null || histotable.length == 0) {
/*      */           
/* 1824 */           System.out.println("HISTORIQUE INSERT DE CETTE OBJECT NULL");
/*      */         } else {
/*      */           
/* 1827 */           histotable[0].setRemarque(findRemarque());
/* 1828 */           histotable[0].updateToTable(c);
/*      */         } 
/*      */       } 
/* 1831 */       c.commit();
/* 1832 */       int j = 1;
/* 1833 */       return j;
/* 1834 */     } catch (Exception e) {
/* 1835 */       if (c != null) {
/*      */         try {
/* 1837 */           c.rollback();
/* 1838 */         } catch (SQLException e1) {
/* 1839 */           e1.printStackTrace();
/*      */         } 
/*      */       }
/* 1842 */       throw new ErreurDAO(String.valueOf(String.valueOf((new StringBuffer("ERREUR UPDATE_TABLE ")).append(getNomTable()).append(" ").append(e.getMessage()))));
/*      */     } finally {
/*      */       try {
/* 1845 */         if (c != null) {
/* 1846 */           c.close();
/*      */         }
/* 1848 */         util.close_connection();
/* 1849 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int insertToTable(ClassMAPTable histo, Connection c) throws Exception {
/*      */     try {
/* 1857 */       int i = insertToTable(c);
/* 1858 */       return histo.insertToTable(c);
/* 1859 */     } catch (Exception e) {
/* 1860 */       if (c != null) c.rollback(); 
/* 1861 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int insertToTable(ClassMAPTable histo) throws Exception {
/* 1867 */     UtilDB util = new UtilDB();
/* 1868 */     Connection c = null;
/*      */     try {
/* 1870 */       c = util.GetConn();
/* 1871 */       c.setAutoCommit(false);
/* 1872 */       int i = insertToTable(histo, c);
/* 1873 */       c.commit();
/* 1874 */       return i;
/* 1875 */     } catch (Exception e) {
/* 1876 */       if (c != null) {
/*      */         try {
/* 1878 */           c.rollback();
/* 1879 */         } catch (SQLException e1) {
/* 1880 */           e1.printStackTrace();
/* 1881 */           throw new Exception(e.getMessage());
/*      */         } 
/*      */       }
/* 1884 */       throw new Exception("ERREUR INSERT_TABLE ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/*      */       try {
/* 1887 */         if (c != null) {
/* 1888 */           c.close();
/*      */         }
/* 1890 */         util.close_connection();
/* 1891 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int insertToTable() throws Exception {
/* 1897 */     UtilDB util = new UtilDB();
/* 1898 */     Connection c = null;
/* 1899 */     int retour = 0;
/*      */     
/*      */     try {
/* 1902 */       c = util.GetConn();
/* 1903 */       c.setAutoCommit(false);
/* 1904 */       retour = insertToTable(c);
/* 1905 */       c.commit();
/* 1906 */       int i = retour;
/* 1907 */       return i;
/* 1908 */     } catch (Exception e) {
/* 1909 */       if (c != null) {
/*      */         try {
/* 1911 */           c.rollback();
/* 1912 */         } catch (SQLException e1) {
/* 1913 */           e1.printStackTrace();
/*      */         } 
/*      */       }
/* 1916 */       throw e;
/*      */     } finally {
/*      */       
/*      */       try {
/* 1920 */         if (c != null) {
/* 1921 */           c.close();
/*      */         }
/* 1923 */         util.close_connection();
/* 1924 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int insertToTableWithId(Connection cDb) throws Exception {
/* 1933 */     String tableName = getNomTable();
/* 1934 */     PreparedStatement stmt = null;
/* 1935 */     Field fld = null;
/* 1936 */     String sqlQry = "INSERT INTO " + tableName + " ( ";
/* 1937 */     String sqlTmp = " ) VALUES ( ";
/* 1938 */     if (this instanceof ClassEtat) {
/* 1939 */       ClassEtat temp = (ClassEtat)this;
/* 1940 */       if (temp.getIduser() == null || temp.getIduser().compareTo("") == 0) {
/* 1941 */         temp.setIduser("0");
/*      */       }
/*      */     } 
/* 1944 */     if (this instanceof ClassUser) {
/* 1945 */       ClassUser temp = (ClassUser)this;
/* 1946 */       if (temp.getIduser() == null || temp.getIduser().compareTo("") == 0) {
/* 1947 */         temp.setIduser("0");
/*      */       }
/*      */     } 
/*      */     
/*      */     try {
/* 1952 */       Field[] fieldlist = ListeColonneTable.getChampBase(this, cDb);
/* 1953 */       for (int i = 0; i < fieldlist.length; i++) {
/* 1954 */         fld = fieldlist[i];
/* 1955 */         sqlQry = sqlQry + fld.getName() + " ";
/* 1956 */         if (fld.getName().compareToIgnoreCase(getAttributIDName()) == 0) {
/* 1957 */           sqlTmp = sqlTmp + "'" + getValInsert(getAttributIDName()) + "'";
/*      */         } else {
/* 1959 */           sqlTmp = sqlTmp + "? ";
/*      */         } 
/* 1961 */         if (i + 1 < fieldlist.length) {
/*      */           
/* 1963 */           sqlQry = sqlQry + ", ";
/* 1964 */           sqlTmp = sqlTmp + ", ";
/*      */         } 
/*      */       } 
/*      */       
/* 1968 */       sqlQry = sqlQry + sqlTmp + " ) ";
/*      */ 
/*      */ 
/*      */       
/* 1972 */       stmt = cDb.prepareStatement(sqlQry);
/* 1973 */       int indicePrepared = 0;
/* 1974 */       for (int k = 1; k < fieldlist.length; k++, indicePrepared++) {
/* 1975 */         Integer it; Long lo; String valeurString; fld = fieldlist[k];
/*      */         
/* 1977 */         switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 1979 */             stmt.setBoolean(indicePrepared + 1, ((Boolean)getValField(fld)).booleanValue());
/*      */             break;
/*      */           
/*      */           case 1:
/* 1983 */             stmt.setByte(indicePrepared + 1, ((Byte)getValField(fld)).byteValue());
/*      */             break;
/*      */           
/*      */           case 2:
/* 1987 */             stmt.setShort(indicePrepared + 1, ((Short)getValField(fld)).shortValue());
/*      */             break;
/*      */           
/*      */           case 3:
/* 1991 */             it = (Integer)getValField(fld);
/* 1992 */             stmt.setInt(indicePrepared + 1, it.intValue());
/*      */             break;
/*      */           
/*      */           case 4:
/* 1996 */             lo = (Long)getValField(fld);
/* 1997 */             stmt.setLong(indicePrepared + 1, lo.longValue());
/*      */             break;
/*      */           
/*      */           case 5:
/* 2001 */             stmt.setFloat(indicePrepared + 1, ((Float)getValField(fld)).floatValue());
/*      */             break;
/*      */           
/*      */           case 6:
/* 2005 */             stmt.setDouble(indicePrepared + 1, ((Double)getValField(fld)).doubleValue());
/*      */             break;
/*      */           
/*      */           case 10:
/* 2009 */             valeurString = (String)getValField(fld);
/* 2010 */             if (valeurString != null && valeurString.compareTo("") == 0) {
/* 2011 */               valeurString = null;
/*      */             }
/* 2013 */             if (fld.getName().compareToIgnoreCase(getAttributIDName()) != 0 || getNomSequenceDirecte() == null || getNomSequenceDirecte().compareToIgnoreCase("") == 0) {
/* 2014 */               stmt.setString(indicePrepared + 1, (valeurString == null) ? null : valeurString.replace("'", "`")); break;
/*      */             } 
/* 2016 */             indicePrepared--;
/*      */             break;
/*      */ 
/*      */           
/*      */           case 21:
/* 2021 */             stmt.setDate(indicePrepared + 1, (Date)getValField(fld));
/*      */             break;
/*      */           
/*      */           case 33:
/* 2025 */             stmt.setInt(indicePrepared + 1, ((Integer)getValField(fld)).intValue());
/*      */             break;
/*      */           
/*      */           case 34:
/* 2029 */             stmt.setInt(indicePrepared + 1, ((Integer)getValField(fld)).intValue());
/*      */             break;
/*      */           case 35:
/* 2032 */             stmt.setTimestamp(indicePrepared + 1, (Timestamp)getValField(fld));
/*      */             break;
/*      */         } 
/*      */       
/*      */       } 
/* 2037 */       int retour = stmt.executeUpdate();
/* 2038 */       if (retour == 0) {
/* 2039 */         throw new Exception("Erreur insertion dans la table ");
/*      */       }
/*      */       
/* 2042 */       int j = 1;
/* 2043 */       return j;
/* 2044 */     } catch (Exception e) {
/*      */       
/*      */       try {
/* 2047 */         if (cDb != null) cDb.rollback(); 
/* 2048 */         e.printStackTrace();
/*      */         
/* 2050 */         throw new Exception("Erreur insertion dans la table " + getNomTable() + " " + e.getMessage() + " ref= " + getTuppleID());
/* 2051 */       } catch (Exception ex) {
/* 2052 */         return 0;
/*      */       } 
/*      */     } finally {
/*      */       try {
/* 2056 */         if (stmt != null) {
/* 2057 */           stmt.close();
/*      */         }
/* 2059 */       } catch (SQLException se) {
/* 2060 */         Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - probleme de fermeture d'1 Statement "));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int insertIntoTablePaieEdition(String refUser, Connection cDb, String idpersonnel, String idelementpaie, int mois, int annee, Date datedebut, Date datefin, double gain, double retenue) throws Exception {
/* 2067 */     PreparedStatement stmt = null;
/*      */     try {
/* 2069 */       String sqlQry = "INSERT INTO PAIE_EDITION(ID, IDPERSONNEL , IDELEMENTPAIE, MOIS, ANNEE, GAIN, RETENUE, DATEDEBUT, DATEFIN) VALUES (";
/* 2070 */       String sqlTmp = "'ELP'||seq_paie_edition.nextval";
/* 2071 */       sqlTmp = sqlTmp + " , ? , ? , ? , ? , ? , ? , ? , ? ";
/* 2072 */       sqlQry = sqlQry + sqlTmp + ")";
/*      */       
/* 2074 */       stmt = cDb.prepareStatement(sqlQry);
/* 2075 */       if (idpersonnel != null && idpersonnel.compareTo("") == 0) {
/* 2076 */         idpersonnel = null;
/*      */       }
/* 2078 */       if (idelementpaie != null && idelementpaie.compareTo("") == 0) {
/* 2079 */         idelementpaie = null;
/*      */       }
/* 2081 */       stmt.setString(1, idpersonnel);
/* 2082 */       stmt.setString(2, idelementpaie);
/* 2083 */       stmt.setInt(3, mois);
/* 2084 */       stmt.setInt(4, annee);
/* 2085 */       stmt.setDouble(5, Double.valueOf(gain).doubleValue());
/* 2086 */       stmt.setDouble(6, Double.valueOf(retenue).doubleValue());
/* 2087 */       stmt.setDate(7, datedebut);
/* 2088 */       stmt.setDate(8, datefin);
/*      */       
/* 2090 */       int retour = stmt.executeUpdate();
/* 2091 */       if (retour == 0) {
/* 2092 */         throw new Exception("Erreur insertion dans la table paie_edition");
/*      */       }
/*      */       
/* 2095 */       return insertPaieEditionIntoHistorique(cDb, refUser);
/* 2096 */     } catch (Exception e) {
/*      */       try {
/* 2098 */         cDb.rollback();
/* 2099 */         throw new Exception("Erreur insertion dans la table paie_edition ref= " + getTuppleID());
/* 2100 */       } catch (Exception ex) {
/* 2101 */         return 0;
/*      */       } 
/*      */     } finally {
/*      */       try {
/* 2105 */         if (stmt != null) {
/* 2106 */           stmt.close();
/*      */         }
/* 2108 */       } catch (SQLException se) {
/* 2109 */         Log.setLog("paie_edition - probleme de fermeture d'1 Statement ");
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object getValeur(String nomChamp) throws Exception {
/* 2115 */     return CGenUtil.getValeurFieldByMethod(this, nomChamp);
/*      */   }
/*      */   public int insertPaieEditionIntoHistorique(Connection cDb, String refUser) throws Exception {
/* 2118 */     PreparedStatement stmt = null;
/*      */     try {
/* 2120 */       String temps = refUser;
/* 2121 */       if (refUser != null && refUser.contains("/")) {
/* 2122 */         String[] g = Utilitaire.split(refUser, "/");
/* 2123 */         refUser = g[0];
/*      */       } 
/* 2125 */       String sqlQry = "INSERT INTO HISTORIQUE(IDHISTORIQUE , DATEHISTORIQUE, HEURE, OBJET, ACTION, IDUTILISATEUR, REFOBJET) VALUES (";
/* 2126 */       String sqlTmp = "'ELP'||SEQ_HISTORIQUE.nextval";
/* 2127 */       sqlTmp = sqlTmp + " , ? , ? , ? , ? , ? , ? ";
/* 2128 */       sqlQry = sqlQry + sqlTmp + ")";
/*      */       
/* 2130 */       stmt = cDb.prepareStatement(sqlQry);
/* 2131 */       stmt.setDate(1, Utilitaire.dateDuJourSql());
/* 2132 */       stmt.setString(2, Utilitaire.heureCourante());
/* 2133 */       stmt.setString(3, getClassName());
/* 2134 */       stmt.setString(4, "Insertion par " + temps);
/* 2135 */       stmt.setString(5, refUser);
/* 2136 */       stmt.setString(6, getTuppleID());
/*      */       
/* 2138 */       int retour = stmt.executeUpdate();
/* 2139 */       if (retour == 0) {
/* 2140 */         throw new Exception("Erreur insertion dans la table historique");
/*      */       }
/*      */       
/* 2143 */       int j = 1;
/* 2144 */       return j;
/* 2145 */     } catch (Exception e) {
/*      */       try {
/* 2147 */         if (cDb != null) cDb.rollback(); 
/* 2148 */         throw new Exception("Erreur insertion dans la table HISTORIQUE ref= " + getTuppleID());
/* 2149 */       } catch (Exception ex) {
/* 2150 */         return 0;
/*      */       } 
/*      */     } finally {
/*      */       try {
/* 2154 */         if (stmt != null) {
/* 2155 */           stmt.close();
/*      */         }
/* 2157 */       } catch (SQLException se) {
/* 2158 */         Log.setLog("HISTORIQUE - probleme de fermeture d'1 Statement ");
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int insertToTable(Connection cDb) throws Exception {
/* 2167 */     String tableName = getNomTable();
/* 2168 */     PreparedStatement stmt = null, insertHistoSync = null;
/* 2169 */     Field fld = null;
/* 2170 */     String sqlQry = "INSERT INTO " + tableName + " ( ";
/* 2171 */     String sqlTmp = " ) VALUES ( ";
/* 2172 */     if (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0 || getTuppleID().equalsIgnoreCase("null")) construirePK(cDb); 
/* 2173 */     if (this instanceof ClassEtat || this instanceof ClassUser) {
/* 2174 */       ClassEtat temp = (ClassEtat)this;
/* 2175 */       if (temp.getIduser() == null || temp.getIduser().compareTo("") == 0) {
/* 2176 */         temp.setIduser("0");
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/* 2182 */       Field[] fieldlist = ListeColonneTable.getChampBase(this, cDb);
/* 2183 */       for (int i = 0; i < fieldlist.length; i++) {
/* 2184 */         fld = fieldlist[i];
/* 2185 */         sqlQry = sqlQry + fld.getName() + " ";
/* 2186 */         if (fld.getName().compareToIgnoreCase(getAttributIDName()) == 0 && getNomSequenceDirecte() != null && getNomSequenceDirecte().compareToIgnoreCase("") != 0 && (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0)) {
/* 2187 */           sqlTmp = sqlTmp + "'" + getINDICE_PK() + "'||" + getNomSequenceDirecte() + ".nextval";
/*      */         } else {
/* 2189 */           sqlTmp = sqlTmp + "? ";
/*      */         } 
/* 2191 */         if (i + 1 < fieldlist.length) {
/*      */           
/* 2193 */           sqlQry = sqlQry + ", ";
/* 2194 */           sqlTmp = sqlTmp + ", ";
/*      */         } 
/*      */       } 
/* 2197 */       String enTete = sqlQry + ") values ( ";
/* 2198 */       sqlQry = sqlQry + sqlTmp + " ) ";
/*      */ 
/*      */ 
/*      */       
/* 2202 */       stmt = cDb.prepareStatement(sqlQry);
/* 2203 */       int indicePrepared = 0;
/* 2204 */       for (int k = 0; k < fieldlist.length; k++, indicePrepared++) {
/* 2205 */         Integer it; Long lo; String val; fld = fieldlist[k];
/* 2206 */         String valStr = "";
/* 2207 */         Gson gson = new Gson();
/*      */         
/* 2209 */         Object obj = getValField(fld);
/*      */         
/* 2211 */         switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 2213 */             stmt.setBoolean(indicePrepared + 1, ((Boolean)getValField(fld)).booleanValue());
/* 2214 */             valStr = "'" + ((Boolean)getValField(fld)).booleanValue() + "'";
/*      */             break;
/*      */           
/*      */           case 1:
/* 2218 */             stmt.setByte(indicePrepared + 1, ((Byte)getValField(fld)).byteValue());
/* 2219 */             valStr = "'" + ((Byte)getValField(fld)).byteValue() + "'";
/*      */             break;
/*      */           
/*      */           case 2:
/* 2223 */             stmt.setShort(indicePrepared + 1, ((Short)getValField(fld)).shortValue());
/* 2224 */             valStr = "" + ((Short)getValField(fld)).shortValue() + "";
/*      */             break;
/*      */           
/*      */           case 3:
/* 2228 */             it = (Integer)getValField(fld);
/* 2229 */             stmt.setInt(indicePrepared + 1, it.intValue());
/* 2230 */             valStr = "" + it.intValue() + "";
/*      */             break;
/*      */           
/*      */           case 4:
/* 2234 */             lo = (Long)getValField(fld);
/* 2235 */             stmt.setLong(indicePrepared + 1, lo.longValue());
/* 2236 */             valStr = "" + lo.longValue() + "";
/*      */             break;
/*      */           
/*      */           case 5:
/* 2240 */             stmt.setFloat(indicePrepared + 1, ((Float)getValField(fld)).floatValue());
/* 2241 */             valStr = "" + ((Float)getValField(fld)).floatValue() + "";
/*      */             break;
/*      */           
/*      */           case 6:
/* 2245 */             stmt.setDouble(indicePrepared + 1, ((Double)getValField(fld)).doubleValue());
/* 2246 */             valStr = "" + ((Double)getValField(fld)).doubleValue() + "";
/*      */             break;
/*      */           
/*      */           case 10:
/* 2250 */             val = (String)getValField(fld);
/* 2251 */             if (val != null && val.compareTo("") == 0) {
/* 2252 */               val = null;
/* 2253 */             } else if (val != null) {
/* 2254 */               val = val.replace("'", "''");
/*      */             } 
/* 2256 */             if (fld.getName().compareToIgnoreCase(getAttributIDName()) != 0 || getNomSequenceDirecte() == null || getNomSequenceDirecte().compareToIgnoreCase("") == 0) {
/* 2257 */               stmt.setString(indicePrepared + 1, (val == null) ? null : (String)getValField(fld));
/*      */             } else {
/* 2259 */               indicePrepared--;
/*      */             } 
/* 2261 */             valStr = (val == null) ? "null" : ("'" + val + "'");
/*      */             break;
/*      */           
/*      */           case 21:
/* 2265 */             stmt.setDate(indicePrepared + 1, (Date)getValField(fld));
/* 2266 */             if ((Date)getValField(fld) != null) {
/* 2267 */               valStr = "'" + Utilitaire.formatterDatySql((Date)getValField(fld)) + "'"; break;
/*      */             } 
/* 2269 */             valStr = "'null'";
/*      */             break;
/*      */           
/*      */           case 22:
/* 2273 */             stmt.setTime(k + 1, (Time)getValField(fld));
/*      */             break;
/*      */           
/*      */           case 33:
/* 2277 */             stmt.setInt(indicePrepared + 1, ((Integer)getValField(fld)).intValue());
/* 2278 */             valStr = "'" + ((Integer)getValField(fld)).intValue() + "'";
/*      */             break;
/*      */           
/*      */           case 34:
/* 2282 */             stmt.setInt(indicePrepared + 1, ((Integer)getValField(fld)).intValue());
/*      */             break;
/*      */           case 35:
/* 2285 */             stmt.setTimestamp(indicePrepared + 1, (Timestamp)getValField(fld));
/* 2286 */             if ((Timestamp)getValField(fld) != null) {
/* 2287 */               valStr = "TO_TIMESTAMP('" + (Timestamp)getValField(fld) + "','YYYY-MM-DD HH24:MI:SS:FF')"; break;
/*      */             } 
/* 2289 */             valStr = "null";
/*      */             break;
/*      */         } 
/*      */         
/* 2293 */         valStr = (valStr.compareToIgnoreCase("'null'") == 0) ? null : valStr;
/* 2294 */         if (k + 1 < fieldlist.length) {
/* 2295 */           enTete = enTete + valStr + ",";
/*      */         } else {
/* 2297 */           enTete = enTete + valStr;
/*      */         } 
/*      */       } 
/* 2300 */       if (UtilDB.properties.getProperty("apj.debug") != null && UtilDB.properties.getProperty("apj.debug").equalsIgnoreCase("true"))
/* 2301 */         System.out.println("Requete d'insertion : " + enTete); 
/* 2302 */       int retour = stmt.executeUpdate();
/* 2303 */       if (retour == 0) {
/* 2304 */         throw new Exception("Erreur insertion dans la table ");
/*      */       }
/* 2306 */       enTete = enTete + ")";
/* 2307 */       if ((isSynchro() & ((retour == 1) ? 1 : 0)) != 0 && 
/* 2308 */         tableName.compareTo("REQUETE_A_ENVOYER") != 0 && tableName.compareToIgnoreCase("HISTORIQUE") != 0) {
/* 2309 */         String query = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE,SERVEUR) VALUES ('RQ'||getSeqRequeteAEnvoyer(),?,?,?,?,?,null)";
/* 2310 */         insertHistoSync = cDb.prepareCall(query);
/* 2311 */         insertHistoSync.setString(1, "INSERT");
/* 2312 */         insertHistoSync.setString(2, tableName);
/* 2313 */         insertHistoSync.setString(3, enTete);
/* 2314 */         insertHistoSync.setDate(4, Utilitaire.dateDuJourSql());
/* 2315 */         insertHistoSync.setString(5, Utilitaire.heureCourante());
/*      */         
/* 2317 */         insertHistoSync.executeUpdate();
/*      */       } 
/*      */       
/* 2320 */       int j = 1;
/* 2321 */       return j;
/* 2322 */     } catch (Exception e) {
/*      */       try {
/* 2324 */         e.printStackTrace();
/* 2325 */         if (cDb != null) cDb.rollback(); 
/* 2326 */         throw new Exception("Erreur insertion dans la table " + getNomTable() + " " + e.getMessage() + " ref= " + getTuppleID());
/* 2327 */       } catch (Exception ex) {
/* 2328 */         throw ex;
/*      */       } 
/*      */     } finally {
/*      */       try {
/* 2332 */         if (stmt != null) {
/* 2333 */           stmt.close();
/*      */         }
/* 2335 */       } catch (SQLException se) {
/* 2336 */         Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - probleme de fermeture d'1 Statement "));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void getInfoFromCursor(ResultSet rs) throws ClassMAPTableException {
/*      */     try {
/* 2344 */       Field[] fieldlist = getFieldList();
/* 2345 */       int typeClass = 0;
/* 2346 */       for (int i = 0; i < fieldlist.length; i++) {
/* 2347 */         Field fld = fieldlist[i];
/* 2348 */         typeClass = getTypeMAPField(fld);
/* 2349 */         switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 2351 */             fld.setBoolean(this, rs.getBoolean(fld.getName()));
/* 2352 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur boolean : ").append(fld.getBoolean(this)))));
/*      */             break;
/*      */           
/*      */           case 1:
/* 2356 */             fld.setByte(this, rs.getByte(fld.getName()));
/* 2357 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur byte : ").append(fld.getByte(this)))));
/*      */             break;
/*      */           
/*      */           case 2:
/* 2361 */             fld.setShort(this, rs.getShort(fld.getName()));
/* 2362 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur Short : ").append(fld.getShort(this)))));
/*      */             break;
/*      */           
/*      */           case 3:
/* 2366 */             fld.setInt(this, rs.getInt(fld.getName()));
/* 2367 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur int : ").append(fld.getInt(this)))));
/*      */             break;
/*      */           
/*      */           case 4:
/* 2371 */             fld.setLong(this, rs.getLong(fld.getName()));
/* 2372 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur long : ").append(fld.getLong(this)))));
/*      */             break;
/*      */           
/*      */           case 5:
/* 2376 */             fld.setFloat(this, rs.getFloat(fld.getName()));
/* 2377 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur Float : ").append(fld.getFloat(this)))));
/*      */             break;
/*      */           
/*      */           case 6:
/* 2381 */             fld.setDouble(this, rs.getDouble(fld.getName()));
/* 2382 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur double : ").append(fld.getDouble(this)))));
/*      */             break;
/*      */           
/*      */           case 10:
/* 2386 */             Log.setLog(String.valueOf(String.valueOf(getClassName())).concat(" - TYPE STRING "));
/* 2387 */             fld.set(this, rs.getString(fld.getName()));
/* 2388 */             Log.setLog(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getClassName())))).append(" - Valeur String : ").append((String)fld.get(this)))));
/*      */             break;
/*      */         } 
/*      */       
/*      */       } 
/* 2393 */     } catch (Exception e) {
/* 2394 */       throw new ClassMAPTableException(e.getMessage());
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int getMaxColonneFactFin(String daty) {
/* 2399 */     UtilDB util = new UtilDB();
/* 2400 */     Connection c = null;
/* 2401 */     PreparedStatement cs = null;
/* 2402 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 2405 */       String an = Utilitaire.getAnnee(daty);
/* 2406 */       c = null;
/* 2407 */       c = util.GetConn();
/* 2408 */       cs = c.prepareStatement(String.valueOf(String.valueOf((new StringBuffer("select * from  seqFact where daty<='31/12/")).append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 2409 */       rs = cs.executeQuery();
/* 2410 */       int i = 0;
/* 2411 */       if (rs.next()) {
/* 2412 */         i++;
/*      */       }
/*      */       
/* 2415 */       if (i == 0) {
/* 2416 */         int k = 0;
/* 2417 */         return k;
/*      */       } 
/* 2419 */       int l = (new Integer(rs.getString(1))).intValue();
/* 2420 */       return l;
/* 2421 */     } catch (SQLException sQLException) {
/*      */ 
/*      */       
/* 2424 */       int j = 0;
/* 2425 */       return j;
/*      */     } finally {
/*      */       try {
/* 2428 */         if (rs != null) {
/* 2429 */           rs.close();
/*      */         }
/* 2431 */         if (cs != null) {
/* 2432 */           cs.close();
/*      */         }
/* 2434 */         if (c != null) {
/* 2435 */           c.close();
/*      */         }
/* 2437 */         util.close_connection();
/* 2438 */       } catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxColonneFactFinEntite(String daty, String entite) {
/* 2445 */     UtilDB util = new UtilDB();
/* 2446 */     Connection c = null;
/* 2447 */     PreparedStatement cs = null;
/* 2448 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 2451 */       String an = Utilitaire.getAnnee(daty);
/* 2452 */       c = null;
/* 2453 */       c = util.GetConn();
/* 2454 */       cs = c.prepareStatement(String.valueOf(String.valueOf((new StringBuffer("select * from  seqFact where entite='" + entite + "' and daty<='31/12/")).append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 2455 */       rs = cs.executeQuery();
/* 2456 */       int i = 0;
/* 2457 */       if (rs.next()) {
/* 2458 */         i++;
/*      */       }
/* 2460 */       if (i == 0) {
/* 2461 */         int k = 0;
/* 2462 */         return k;
/*      */       } 
/* 2464 */       int l = (new Integer(rs.getString(1))).intValue();
/* 2465 */       return l;
/* 2466 */     } catch (SQLException sQLException) {
/*      */ 
/*      */       
/* 2469 */       int j = 0;
/* 2470 */       return j;
/*      */     } finally {
/*      */       try {
/* 2473 */         if (rs != null) {
/* 2474 */           rs.close();
/*      */         }
/* 2476 */         if (cs != null) {
/* 2477 */           cs.close();
/*      */         }
/* 2479 */         if (c != null) {
/* 2480 */           c.close();
/*      */         }
/*      */       }
/* 2483 */       catch (SQLException sQLException) {}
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
/*      */   public int compareTo(ClassMAPTable c, String nomChamp) throws Exception {
/* 2497 */     Object valeurArgument = CGenUtil.getValeurFieldByMethod(c, nomChamp);
/* 2498 */     Object valeur = CGenUtil.getValeurFieldByMethod(this, nomChamp);
/* 2499 */     if (valeur == null && valeurArgument == null) return 0; 
/* 2500 */     if (valeur != null && valeurArgument == null) return 1; 
/* 2501 */     if (valeur == null && valeurArgument != null) return -1; 
/* 2502 */     if (valeur instanceof String)
/*      */     {
/* 2504 */       return ((String)valeur).compareToIgnoreCase((String)valeurArgument);
/*      */     }
/* 2506 */     if (valeur instanceof Number) {
/*      */       
/* 2508 */       Double valDouble = Double.valueOf(((Number)valeur).doubleValue());
/* 2509 */       Double valDoubleArg = Double.valueOf(((Number)valeurArgument).doubleValue());
/* 2510 */       return (int)(valDouble.doubleValue() - valDoubleArg.doubleValue());
/*      */     } 
/* 2512 */     if (valeur instanceof Date)
/*      */     {
/* 2514 */       return Utilitaire.compareDaty((Date)valeur, (Date)valeurArgument);
/*      */     }
/* 2516 */     return 0;
/*      */   }
/*      */   
/*      */   public int getNombreChamp() {
/* 2520 */     return this.nombreChamp;
/*      */   }
/*      */   
/*      */   public void preparePk(String indicePK, String fonct) throws Exception {
/* 2524 */     setIndicePk(indicePK);
/* 2525 */     setNomProcedureSequence(fonct);
/*      */   }
/*      */ 
/*      */   
/*      */   public void genererPKInterne() throws Exception {
/* 2530 */     String nomMethode = "set" + Utilitaire.convertDebutMajuscule(getAttributIDName());
/* 2531 */     String[] args = { makePK() };
/* 2532 */     Class[] paramT = { (new String()).getClass() };
/* 2533 */     getClass().getMethod(nomMethode, paramT).invoke(this, (Object[])args);
/*      */   }
/*      */   
/*      */   public void setValChamp(String nomChamp, Object valeur) throws Exception {
/* 2537 */     Field f = getFieldByName(nomChamp);
/* 2538 */     String nomMethode = "set" + Utilitaire.convertDebutMajuscule(nomChamp);
/* 2539 */     Object[] args = { valeur };
/* 2540 */     Class[] paramT = { f.getType() };
/* 2541 */     if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*      */       
/* 2543 */       if (valeur == null) {
/* 2544 */         args[0] = null;
/*      */       } else {
/* 2546 */         String val = String.valueOf(valeur);
/* 2547 */         if (val.equalsIgnoreCase("null") || val.trim().isEmpty()) {
/* 2548 */           args[0] = null;
/*      */         } else {
/* 2550 */           args[0] = val;
/*      */         }
/*      */       
/*      */       } 
/* 2554 */     } else if (valeur != null && f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0 && valeur instanceof String && ((String)valeur).compareToIgnoreCase("") != 0) {
/*      */       
/* 2556 */       args[0] = Date.valueOf(String.valueOf(valeur));
/*      */     }
/* 2558 */     else if (f.getType().getName().compareToIgnoreCase("double") == 0 && valeur instanceof String) {
/* 2559 */       args[0] = new Double(Utilitaire.stringToDouble(String.valueOf(valeur)));
/*      */     }
/* 2561 */     else if (f.getType().getName().compareToIgnoreCase("int") == 0 && valeur instanceof String) {
/* 2562 */       if (valeur == null || String.valueOf(valeur).compareToIgnoreCase("") == 0) {
/* 2563 */         args[0] = new Integer(0);
/*      */       } else {
/* 2565 */         args[0] = new Integer(String.valueOf(valeur));
/*      */       }
/*      */     
/* 2568 */     } else if (f.getType().getName().compareToIgnoreCase("float") == 0 && valeur instanceof String) {
/* 2569 */       args[0] = new Float(Utilitaire.stringToFloat(String.valueOf(valeur)));
/*      */     }
/* 2571 */     else if (f.getType().getName().compareToIgnoreCase("java.sql.Timestamp") == 0 && valeur instanceof String) {
/* 2572 */       args[0] = Utilitaire.convertStringToTimestampHour(String.valueOf(valeur), ":");
/*      */     } 
/*      */     
/* 2575 */     getClass().getMethod(nomMethode, paramT).invoke(this, args);
/*      */   }
/*      */   
/*      */   public void setValChamp(Field f, Object valeur) throws Exception {
/* 2579 */     String nomMethode = "set" + Utilitaire.convertDebutMajuscule(f.getName());
/* 2580 */     Object[] args = { valeur };
/* 2581 */     Class[] paramT = { f.getType() };
/* 2582 */     if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0);
/*      */ 
/*      */     
/* 2585 */     if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0 && valeur instanceof String)
/*      */     {
/* 2587 */       if (valeur != null && !((String)valeur).equalsIgnoreCase("null")) {
/* 2588 */         args[0] = Utilitaire.stringToDate("yyyy-MM-dd", String.valueOf(valeur));
/*      */       } else {
/* 2590 */         args[0] = null;
/*      */       } 
/*      */     }
/* 2593 */     if (f.getType().getName().compareToIgnoreCase("double") == 0 && valeur == null) {
/* 2594 */       args[0] = new Double(0.0D);
/*      */     }
/* 2596 */     if (f.getType().getName().compareToIgnoreCase("double") == 0 && valeur instanceof String) {
/* 2597 */       if (valeur == null || String.valueOf(valeur).compareToIgnoreCase("") == 0) {
/* 2598 */         args[0] = new Double(0.0D);
/*      */       } else {
/* 2600 */         args[0] = new Double(Utilitaire.stringToDouble(String.valueOf(valeur)));
/*      */       } 
/*      */     }
/* 2603 */     if (f.getType().getName().compareToIgnoreCase("int") == 0 && valeur == null) {
/* 2604 */       args[0] = new Integer(0);
/*      */     }
/* 2606 */     if (f.getType().getName().compareToIgnoreCase("int") == 0 && valeur instanceof String) {
/* 2607 */       if (valeur == null || String.valueOf(valeur).compareToIgnoreCase("") == 0) {
/* 2608 */         args[0] = new Integer(0);
/*      */       } else {
/* 2610 */         args[0] = new Integer(String.valueOf(valeur));
/*      */       } 
/*      */     }
/* 2613 */     if (f.getType().getName().compareToIgnoreCase("float") == 0 && valeur == null) {
/* 2614 */       args[0] = new Float(0.0F);
/*      */     }
/* 2616 */     if (f.getType().getName().compareToIgnoreCase("float") == 0 && valeur instanceof String) {
/* 2617 */       args[0] = new Float(Utilitaire.stringToFloat(String.valueOf(valeur)));
/*      */     }
/* 2619 */     if (f.getType().getName().compareToIgnoreCase("java.sql.Timestamp") == 0 && valeur instanceof String) {
/* 2620 */       args[0] = Utilitaire.convertStringToTimestampHour(String.valueOf(valeur), ":");
/*      */     }
/* 2622 */     getClass().getMethod(nomMethode, paramT).invoke(this, args);
/*      */   }
/*      */   
/*      */   public Field getFieldByName(String name) throws Exception {
/* 2626 */     Field[] t = getFieldList();
/* 2627 */     for (int i = 0; i < t.length; i++) {
/* 2628 */       if (t[i].getName().compareTo(name) == 0) {
/* 2629 */         return t[i];
/*      */       }
/*      */     } 
/* 2632 */     return null;
/*      */   }
/*      */   
/*      */   public Object getValField(Field f) {
/*      */     try {
/* 2637 */       String nomMethode = "get" + Utilitaire.convertDebutMajuscule(f.getName());
/* 2638 */       Object o = getClass().getMethod(nomMethode, null).invoke(this, null);
/* 2639 */       return o;
/* 2640 */     } catch (Exception ex) {
/* 2641 */       ex.printStackTrace();
/* 2642 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String getValInsert(String nomCol) {
/* 2648 */     String o = null;
/*      */     try {
/* 2650 */       String nomMethode = "get" + Utilitaire.convertDebutMajuscule(nomCol);
/* 2651 */       if (getClass().getMethod(nomMethode, null).invoke(this, null) != null) {
/* 2652 */         o = getClass().getMethod(nomMethode, null).invoke(this, null).toString();
/*      */       }
/* 2654 */       return o;
/* 2655 */     } catch (Exception ex) {
/* 2656 */       ex.printStackTrace();
/* 2657 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object getValeur(int numColonne) {
/*      */     try {
/* 2663 */       Object o = getValField(getFieldList()[numColonne]);
/* 2664 */       return o;
/* 2665 */     } catch (Exception ex) {
/* 2666 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setNomTableSelect(String nomTableSelect) {
/* 2671 */     this.nomTableSelect = nomTableSelect;
/*      */   }
/*      */   
/*      */   public String getNomTableSelect() {
/* 2675 */     if (this.nomTableSelect == null || this.nomTableSelect == "") {
/* 2676 */       return getNomTable();
/*      */     }
/* 2678 */     return this.nomTableSelect;
/*      */   }
/*      */   
/*      */   public String getNomProcedureSequence() {
/* 2682 */     return this.nomProcedureSequence;
/*      */   }
/*      */   
/*      */   public int getLonguerClePrimaire() {
/* 2686 */     return this.longuerClePrimaire;
/*      */   }
/*      */   
/*      */   public String getINDICE_PK() {
/* 2690 */     return this.INDICE_PK;
/*      */   }
/*      */   
/*      */   public void setINDICE_PK(String INDICE_PK) {
/* 2694 */     this.INDICE_PK = INDICE_PK;
/*      */   }
/*      */   
/*      */   public void setMode(String mode) {
/* 2698 */     this.mode = mode;
/*      */   }
/*      */   
/*      */   public String getMode() {
/* 2702 */     return this.mode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_DOUBLE(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_FLOAT(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_BOOLEAN(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_BYTE(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_SHORT(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_INT(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTYPE_CLASS_MAP_LONG(int type) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable()
/*      */   {
/* 2755 */     this.mode = "modif";
/* 2756 */     this.columnlibelle = null;
/* 2757 */     this.groupee = false;
/*      */ 
/*      */     
/* 2760 */     this.estHistorise = false;
/* 2761 */     this.memo = ""; this.INDICE_PK = "EX";
/*      */     this.nomProcedureSequence = "GetSeqExecutions";
/*      */     this.longuerClePrimaire = 6;
/* 2764 */     setNombreChamp(); } public String getColumnlibelle() { return this.columnlibelle; }
/*      */ 
/*      */   
/*      */   public void setColumnlibelle(String columnlibelle) {
/* 2768 */     this.columnlibelle = columnlibelle;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector getChamp() {
/* 2774 */     return this.champ;
/*      */   }
/*      */   
/*      */   public void setChamp(Vector champ) {
/* 2778 */     this.champ = champ;
/*      */   }
/*      */   
/*      */   public String getMemo() {
/* 2782 */     return this.memo;
/*      */   }
/*      */   
/*      */   public void setMemo(String memo) {
/* 2786 */     this.memo = memo;
/*      */   }
/*      */   
/*      */   public boolean getEstHistorise() {
/* 2790 */     return this.estHistorise;
/*      */   }
/*      */   
/*      */   public void setEstHistorise(boolean estHistorise) {
/* 2794 */     this.estHistorise = estHistorise;
/*      */   }
/*      */   
/*      */   public String getNomSequenceDirecte() {
/* 2798 */     return this.nomSequenceDirecte;
/*      */   }
/*      */   
/*      */   public void setNomSequenceDirecte(String nomSequenceDirecte) {
/* 2802 */     this.nomSequenceDirecte = nomSequenceDirecte;
/*      */   }
/*      */   
/*      */   public void setNomSequenceDirecte(String nomSequenceDirecte, String indicePK) {
/* 2806 */     setNomSequenceDirecte(nomSequenceDirecte);
/* 2807 */     setIndicePk(indicePK);
/*      */   }
/*      */   
/*      */   public int getNombrepargroupe() {
/* 2811 */     return this.nombrepargroupe;
/*      */   }
/*      */   
/*      */   public void setNombrepargroupe(int nombrepargroupe) {
/* 2815 */     this.nombrepargroupe = nombrepargroupe;
/*      */   }
/*      */   
/*      */   public Class getCls() {
/* 2819 */     return this.cls;
/*      */   }
/*      */   
/*      */   public void setCls(Class cls) {
/* 2823 */     this.cls = cls;
/*      */   }
/*      */   
/*      */   public boolean getGroupee() {
/* 2827 */     return this.groupee;
/*      */   }
/*      */   
/*      */   public void setGroupee(boolean groupee) {
/* 2831 */     this.groupee = groupee;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void controlerDelete(Connection c) throws Exception {}
/*      */ 
/*      */   
/*      */   public String[] getMotCles() {
/* 2840 */     String[] t = new String[1];
/* 2841 */     t[0] = getAttributIDName();
/* 2842 */     return t;
/*      */   }
/*      */   
/*      */   public String[] getValMotCles() {
/* 2846 */     return getMotCles();
/*      */   }
/*      */   
/*      */   public static String toJsonStandard(ClassMAPTable[] mapTables) throws Exception {
/* 2850 */     StringBuilder retour = new StringBuilder("[");
/*      */     
/* 2852 */     for (int i = 0; i < mapTables.length; i++) {
/* 2853 */       retour.append(mapTables[i].toJson());
/* 2854 */       if (i < mapTables.length - 1) {
/* 2855 */         retour.append(",");
/*      */       }
/*      */     } 
/*      */     
/* 2859 */     retour.append("]");
/* 2860 */     return retour.toString();
/*      */   }
/*      */   public String toJson() throws Exception {
/* 2863 */     String retour = "{";
/* 2864 */     Champ[] listeChamp = ListeColonneTable.getFromListe(this, (Connection)null);
/* 2865 */     for (int i = 0; i < listeChamp.length; i++) {
/* 2866 */       retour = retour + "\"" + listeChamp[i].getNomColonne() + "\":\"" + CGenUtil.getValeurFieldByMethod(this, listeChamp[i].getNomColonne()) + "\"";
/* 2867 */       if (i < listeChamp.length - 1) {
/* 2868 */         retour = retour + ",";
/*      */       }
/*      */     } 
/*      */     
/* 2872 */     retour = retour + "}";
/* 2873 */     return retour;
/*      */   }
/*      */   public static String toJson(ClassMAPTable[] mapTables) throws Exception {
/* 2876 */     StringBuilder retour = new StringBuilder("[");
/*      */     
/* 2878 */     for (int i = 0; i < mapTables.length; i++) {
/* 2879 */       retour.append("\"").append(mapTables[i].toJson());
/* 2880 */       if (i < mapTables.length - 1) {
/* 2881 */         retour.append(",");
/*      */       }
/*      */     } 
/*      */     
/* 2885 */     retour.append("]");
/* 2886 */     return retour.toString();
/*      */   }
/*      */   
/*      */   public void controleAnnule(Connection c) throws Exception {}
/*      */   
/*      */   public String getAttrMere() {
/* 2892 */     return this.attrMere;
/*      */   }
/*      */   
/*      */   public void setAttrMere(String attrMere) {
/* 2896 */     this.attrMere = attrMere;
/*      */   }
/*      */   
/*      */   public String getClassMere() {
/* 2900 */     return this.classMere;
/*      */   }
/*      */   
/*      */   public void setClassMere(String classMere) {
/* 2904 */     this.classMere = classMere;
/*      */   }
/*      */   
/*      */   public String getSQLinsert(Connection cDb) throws Exception {
/* 2908 */     String ret = null;
/* 2909 */     setMode("modif");
/* 2910 */     String tableName = getNomTable();
/* 2911 */     Field fld = null;
/* 2912 */     if (getTuppleID() == null) {
/* 2913 */       construirePK(cDb);
/*      */     }
/* 2915 */     String sqlQry = "INSERT INTO " + tableName + " ( ";
/* 2916 */     String sqlTmp = " ) VALUES ( ";
/* 2917 */     if (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0 || getTuppleID().compareToIgnoreCase("null") == 0) {
/* 2918 */       construirePK(cDb);
/*      */     }
/*      */     try {
/* 2921 */       Field[] fieldlist = ListeColonneTable.getChampBase(this, cDb);
/* 2922 */       for (int i = 0; i < fieldlist.length; i++) {
/* 2923 */         Integer it; Long lo; String valeurString; fld = fieldlist[i];
/* 2924 */         sqlQry = sqlQry + fld.getName() + " ";
/*      */         
/* 2926 */         switch (getTypeMAPField(fld)) {
/*      */           case 0:
/* 2928 */             sqlTmp = sqlTmp + ((Boolean)getValField(fld)).booleanValue() + " ";
/*      */             break;
/*      */           
/*      */           case 1:
/* 2932 */             sqlTmp = sqlTmp + ((Byte)getValField(fld)).byteValue() + " ";
/*      */             break;
/*      */           
/*      */           case 2:
/* 2936 */             sqlTmp = sqlTmp + ((Short)getValField(fld)).shortValue() + " ";
/*      */             break;
/*      */           
/*      */           case 3:
/* 2940 */             it = (Integer)getValField(fld);
/* 2941 */             sqlTmp = sqlTmp + it.toString() + " ";
/*      */             break;
/*      */           
/*      */           case 4:
/* 2945 */             lo = (Long)getValField(fld);
/* 2946 */             sqlTmp = sqlTmp + lo.toString() + " ";
/*      */             break;
/*      */           
/*      */           case 5:
/* 2950 */             sqlTmp = sqlTmp + ((Float)getValField(fld)).toString() + " ";
/*      */             break;
/*      */           
/*      */           case 6:
/* 2954 */             sqlTmp = sqlTmp + ((Double)getValField(fld)).toString() + " ";
/*      */             break;
/*      */           
/*      */           case 10:
/* 2958 */             valeurString = (String)getValField(fld);
/* 2959 */             sqlTmp = sqlTmp + ((valeurString == null || valeurString.compareTo("") == 0) ? "null " : ("'" + valeurString + "' "));
/*      */             break;
/*      */           
/*      */           case 21:
/* 2963 */             sqlTmp = sqlTmp + "to_date('" + ((Date)getValField(fld)).toString() + "','yyyy-mm-dd') ";
/*      */             break;
/*      */           
/*      */           case 22:
/* 2967 */             sqlTmp = sqlTmp + "to_date('" + ((Time)getValField(fld)).toString() + "','hh24-mi-ss') ";
/*      */             break;
/*      */           
/*      */           case 35:
/* 2971 */             sqlTmp = sqlTmp + "to_timestamp('" + ((Timestamp)getValField(fld)).toString() + "','yyyy-mm-dd hh24:mi:ss.ff') ";
/*      */             break;
/*      */         } 
/* 2974 */         if (i + 1 < fieldlist.length) {
/* 2975 */           sqlQry = sqlQry + ", ";
/* 2976 */           sqlTmp = sqlTmp + ", ";
/*      */         } 
/*      */       } 
/* 2979 */       sqlQry = sqlQry + sqlTmp + " ) ";
/*      */ 
/*      */       
/* 2982 */       ret = sqlQry;
/* 2983 */     } catch (SQLException ex) {
/* 2984 */       throw ex;
/* 2985 */     } catch (Exception e) {
/*      */       try {
/* 2987 */         cDb.rollback();
/* 2988 */         e.printStackTrace();
/* 2989 */         throw new ErreurDAO(String.valueOf(String.valueOf((new StringBuffer("Erreur insertiooooooooooooooooooon dans la table ")).append(getNomTable()).append(" ").append(e.getMessage()).append(" ref= ").append(getTuppleID()))));
/* 2990 */       } catch (Exception ex) {
/*      */         
/* 2992 */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */     
/* 2996 */     return ret;
/*      */   }
/*      */ 
/*      */   
/*      */   public void executeBatchDirecte(String[] req, Statement st, String table, Connection c) throws Exception {
/* 3001 */     boolean estOuvert = false;
/*      */     try {
/* 3003 */       if (c == null) {
/*      */         
/* 3005 */         c = (new UtilDB()).GetConn();
/* 3006 */         estOuvert = true;
/* 3007 */         c.setAutoCommit(false);
/*      */       } 
/* 3009 */       String action = "";
/* 3010 */       if (req.length != 0) action = req[0].split(" ")[0]; 
/* 3011 */       for (int i = 0; i < req.length; i++) {
/* 3012 */         req[i].replace("'", "''");
/* 3013 */         st.addBatch(req[i]);
/* 3014 */         st.addBatch(sqlAenvoyer(action, req[i], table));
/*      */       } 
/* 3016 */       st.executeBatch();
/* 3017 */       if (c != null && estOuvert == true) c.commit();
/*      */     
/* 3019 */     } catch (Exception e) {
/*      */       
/* 3021 */       if (c != null && estOuvert == true) c.rollback(); 
/* 3022 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/* 3026 */       if (c != null && estOuvert == true) c.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public String sqlAenvoyer(String action, String requete, String table) {
/* 3031 */     String sql = null;
/* 3032 */     if (isSynchro()) {
/*      */       
/* 3034 */       sql = "INSERT INTO REQUETE_A_ENVOYER (ID,ACTION,TABLECONCERNE,REQUETE,DATY,HEURE) VALUES ('RAE00'||getSeqRequeteAEnvoyer,'%s','%s','%s',%s,'%s')";
/* 3035 */       sql = String.format(sql, new Object[] { action, table, requete.replace("'", "`"), "sysdate", Utilitaire.heureCouranteHMS() });
/*      */     } 
/* 3037 */     return sql;
/*      */   }
/*      */   
/*      */   public int insertUpdateWithHisto(String refuser, String nomcolonne, Connection c) throws Exception {
/* 3041 */     int retour = 0, verif = 0;
/*      */     try {
/* 3043 */       if (c == null) {
/* 3044 */         c = (new UtilDB()).GetConn();
/* 3045 */         c.setAutoCommit(false);
/* 3046 */         verif = 1;
/*      */       } 
/* 3048 */       ClassMAPTable obj = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/* 3049 */       obj.setNomTable(getNomTable());
/* 3050 */       if (nomcolonne == null || nomcolonne.compareToIgnoreCase("") == 0) {
/* 3051 */         nomcolonne = getAttributIDName();
/*      */       }
/* 3053 */       Object valeurcol = CGenUtil.getValeurFieldByMethod(this, nomcolonne);
/* 3054 */       ClassMAPTable[] ls = (ClassMAPTable[])CGenUtil.rechercher(obj, null, null, c, " and " + nomcolonne + "='" + valeurcol + "'");
/* 3055 */       if (ls == null || ls.length == 0) {
/* 3056 */         if (getTuppleID() == null || getTuppleID().compareToIgnoreCase("") == 0) {
/* 3057 */           construirePK(c);
/*      */         }
/* 3059 */         retour = insertToTableWithHisto(refuser, c);
/*      */       } else {
/* 3061 */         retour = updateToTableWithHisto(refuser, c);
/*      */       } 
/* 3063 */       if (verif == 1) {
/* 3064 */         c.commit();
/*      */       }
/* 3066 */     } catch (Exception e) {
/* 3067 */       if (c != null) {
/* 3068 */         c.rollback();
/*      */       }
/* 3070 */       e.printStackTrace();
/* 3071 */       throw new Exception("Erreur insertion update dans la table " + getNomTable() + " " + e.getMessage() + " ref= " + getTuppleID());
/*      */     } finally {
/* 3073 */       if (c != null && verif == 1) {
/* 3074 */         c.close();
/*      */       }
/*      */     } 
/* 3077 */     return retour;
/*      */   }
/*      */   
/*      */   public void testDelete(Connection c) throws Exception {
/*      */     try {
/* 3082 */       if (this instanceof ClassEtat) {
/* 3083 */         String id = getValInsert("id");
/* 3084 */         if (Utilitaire.stringToInt(getValInsert("etat")) >= ConstanteEtat.getEtatValider()) {
/* 3085 */           throw new Exception("IMPOSSIBLE DE SUPPRIMER. OBJET DEJA VISER");
/*      */         }
/*      */       } 
/*      */       
/* 3089 */       if (getAttrMere() != null && getClassMere() != null) {
/* 3090 */         ClassMAPTable crt = (ClassMAPTable)Class.forName(getClassMere()).newInstance();
/* 3091 */         crt.setTuppleId(getValInsert(getAttrMere()));
/* 3092 */         ClassMAPTable[] listeMere = (ClassMAPTable[])CGenUtil.rechercher(crt, null, null, c, "");
/* 3093 */         if (listeMere.length > 0) {
/* 3094 */           listeMere[0].testDelete(c);
/*      */         }
/*      */       }
/*      */     
/* 3098 */     } catch (Exception e) {
/* 3099 */       e.printStackTrace();
/* 3100 */       throw e;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void controleVisa(Connection c) throws Exception {}
/*      */   
/*      */   public MapUtilisateur[] getAll(Connection c) throws Exception {
/* 3107 */     int verif = 0;
/*      */     try {
/* 3109 */       if (c == null) {
/* 3110 */         c = (new UtilDB()).GetConn();
/* 3111 */         verif = 1;
/*      */       } 
/*      */       
/* 3114 */       MapUtilisateur[] utilisateurs = (MapUtilisateur[])CGenUtil.rechercher((ClassMAPTable)new MapUtilisateur(), (String[])null, (String[])null, "");
/*      */       
/* 3116 */       return utilisateurs;
/* 3117 */     } catch (Exception e) {
/* 3118 */       throw e;
/*      */     } finally {
/* 3120 */       if (c != null && verif == 1) {
/* 3121 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int getMaxColonneFactFinEntiteProforma(String daty, String entite) {
/* 3127 */     UtilDB util = new UtilDB();
/* 3128 */     Connection c = null;
/* 3129 */     PreparedStatement cs = null;
/* 3130 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 3133 */       String an = Utilitaire.getAnnee(daty);
/* 3134 */       c = null;
/* 3135 */       c = util.GetConn();
/* 3136 */       cs = c.prepareStatement(String.valueOf(String.valueOf((new StringBuffer("select * from  seqFactProforma where entite='" + entite + "' and daty<='31/12/")).append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 3137 */       rs = cs.executeQuery();
/* 3138 */       int i = 0;
/* 3139 */       if (rs.next()) {
/* 3140 */         i++;
/*      */       }
/* 3142 */       if (i == 0) {
/* 3143 */         int k = 0;
/* 3144 */         return k;
/*      */       } 
/* 3146 */       int l = (new Integer(rs.getString(1))).intValue();
/* 3147 */       return l;
/* 3148 */     } catch (SQLException sQLException) {
/*      */       
/* 3150 */       int j = 0;
/* 3151 */       return j;
/*      */     } finally {
/*      */       try {
/* 3154 */         if (rs != null) {
/* 3155 */           rs.close();
/*      */         }
/* 3157 */         if (cs != null) {
/* 3158 */           cs.close();
/*      */         }
/* 3160 */         if (c != null) {
/* 3161 */           c.close();
/*      */         }
/* 3163 */         util.close_connection();
/* 3164 */       } catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxColonneFactFinEntiteProforma(String daty, String entite, Connection c) {
/* 3171 */     PreparedStatement cs = null;
/* 3172 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 3175 */       String an = Utilitaire.getAnnee(daty);
/*      */       
/* 3177 */       cs = c.prepareStatement(String.valueOf(String.valueOf((new StringBuffer("select * from  seqFactProforma where entite='" + entite + "' and daty<='31/12/")).append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 3178 */       rs = cs.executeQuery();
/* 3179 */       int i = 0;
/* 3180 */       if (rs.next()) {
/* 3181 */         i++;
/*      */       }
/* 3183 */       if (i == 0) {
/* 3184 */         int k = 0;
/* 3185 */         return k;
/*      */       } 
/* 3187 */       int l = (new Integer(rs.getString(1))).intValue();
/* 3188 */       return l;
/* 3189 */     } catch (SQLException sQLException) {
/*      */       
/* 3191 */       int j = 0;
/* 3192 */       return j;
/*      */     } finally {
/*      */       try {
/* 3195 */         if (rs != null) {
/* 3196 */           rs.close();
/*      */         }
/* 3198 */         if (cs != null) {
/* 3199 */           cs.close();
/*      */         }
/*      */       }
/* 3202 */       catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxColonneFactFinEntite(String daty, String entite, Connection c) {
/* 3209 */     PreparedStatement cs = null;
/* 3210 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 3213 */       String an = Utilitaire.getAnnee(daty);
/*      */       
/* 3215 */       cs = c.prepareStatement(String.valueOf(String.valueOf((new StringBuffer("select * from  seqFact where entite='" + entite + "' and daty<='31/12/")).append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 3216 */       rs = cs.executeQuery();
/* 3217 */       int i = 0;
/* 3218 */       if (rs.next()) {
/* 3219 */         i++;
/*      */       }
/* 3221 */       if (i == 0) {
/* 3222 */         int k = 0;
/* 3223 */         return k;
/*      */       } 
/* 3225 */       int l = (new Integer(rs.getString(1))).intValue();
/* 3226 */       return l;
/* 3227 */     } catch (SQLException sQLException) {
/*      */       
/* 3229 */       int j = 0;
/* 3230 */       return j;
/*      */     } finally {
/*      */       try {
/* 3233 */         if (rs != null) {
/* 3234 */           rs.close();
/*      */         }
/* 3236 */         if (cs != null) {
/* 3237 */           cs.close();
/*      */         }
/* 3239 */       } catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String makePKCFinEntite(String daty, String entite, Connection c) {
/* 3245 */     int maxSeq = getMaxColonneFactFinEntite(daty, entite, c) + 1;
/* 3246 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3251 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
/*      */   }
/*      */ 
/*      */   
/*      */   public String makePKCFinEntiteProforma(String daty, String entite) {
/* 3256 */     int maxSeq = getMaxColonneFactFinEntiteProforma(daty, entite) + 1;
/* 3257 */     String nombre = Utilitaire.completerInt(this.longuerClePrimaire, maxSeq);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3262 */     return String.valueOf(this.INDICE_PK) + String.valueOf(nombre);
/*      */   }
/*      */ 
/*      */   
/*      */   public Historique_valeur[] getHistoriqueValeurs(String nomTable, Connection c) throws Exception {
/* 3267 */     boolean estOuvert = false;
/*      */     try {
/* 3269 */       if (c == null) {
/* 3270 */         estOuvert = true;
/* 3271 */         c = (new UtilDB()).GetConn();
/*      */       } 
/* 3273 */       Historique_valeur historiqueValeur = new Historique_valeur();
/* 3274 */       historiqueValeur.setRefhisto(getTuppleID());
/* 3275 */       historiqueValeur.setNomTable("HISTORIQUE_VALEUR_LIB");
/* 3276 */       if (nomTable != null && nomTable.compareToIgnoreCase("") != 0) historiqueValeur.setNomTable(nomTable); 
/* 3277 */       Historique_valeur[] retour = (Historique_valeur[])CGenUtil.rechercher((ClassMAPTable)historiqueValeur, null, null, c, " ORDER BY dateHistoriquevaleur ASC");
/* 3278 */       return retour;
/* 3279 */     } catch (Exception e) {
/* 3280 */       throw e;
/*      */     } finally {
/* 3282 */       if (c != null && estOuvert == true) c.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object[] restituerHistorique(String nomTable, Connection c) throws Exception {
/* 3287 */     boolean estOuvert = false;
/*      */     try {
/* 3289 */       if (c == null) {
/* 3290 */         estOuvert = true;
/* 3291 */         c = (new UtilDB()).GetConn();
/*      */       } 
/* 3293 */       Historique_valeur[] historiqueValeurs = getHistoriqueValeurs(nomTable, c);
/* 3294 */       ClassMAPTable[] retour = new ClassMAPTable[historiqueValeurs.length];
/* 3295 */       for (int i = 0; i < historiqueValeurs.length; i++) {
/* 3296 */         retour[i] = historiqueValeurs[i].toClassMAPtable();
/*      */       }
/* 3298 */       Object[] temp = (Object[])Array.newInstance(getClass(), retour.length);
/* 3299 */       for (int j = 0; j < retour.length; j++) {
/* 3300 */         temp[j] = retour[j];
/*      */       }
/* 3302 */       return temp;
/* 3303 */     } catch (Exception e) {
/* 3304 */       throw e;
/*      */     } finally {
/* 3306 */       if (c != null && estOuvert == true) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   public void remplacerChampFormule(ClassMAPTable[] listeConfig) throws Exception {
/* 3312 */     Field[] lc = getFieldList();
/* 3313 */     for (Field f : lc) {
/*      */       
/* 3315 */       String valIns = getValInsert(f.getName());
/* 3316 */       if (valIns != null && valIns.contains("[") && valIns.contains("]")) {
/*      */         
/* 3318 */         String valeur = UtilitaireFormule.remplacerRubriqueParChiffre(this, valIns, listeConfig);
/* 3319 */         if (valeur != null) CGenUtil.setValChamp(this, f, valeur); 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getIdLibelle() {
/* 3325 */     return getTuppleID();
/*      */   }
/*      */ 
/*      */   
/*      */   public void changerDyn(ClassMAPTable o, String colonne, String newValeur, String oldValeur, Connection c) throws Exception {
/*      */     try {
/* 3331 */       ClassMAPTable[] data = (ClassMAPTable[])CGenUtil.rechercherPrecis(o, null, null, c, "");
/* 3332 */       Class<?> clazz = o.getClass();
/* 3333 */       Field field = clazz.getDeclaredField(colonne);
/* 3334 */       data[0].setNomTable(o.getNomTable());
/* 3335 */       CGenUtil.setValChamp(data[0], field, newValeur);
/* 3336 */       data[0].updateToTable(c);
/*      */     }
/* 3338 */     catch (Exception e) {
/* 3339 */       e.printStackTrace();
/* 3340 */       throw new Exception("Erreur lors de l'action : " + e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void changerDyn(ClassMAPTable o, String colonne, String newValeur, String oldValeur) throws Exception {
/* 3346 */     Connection c = null;
/*      */     try {
/* 3348 */       c = (new UtilDB()).GetConn();
/* 3349 */       c.setAutoCommit(false);
/* 3350 */       changerDyn(o, colonne, newValeur, oldValeur, c);
/* 3351 */       c.commit();
/*      */     }
/* 3353 */     catch (Exception e) {
/* 3354 */       if (c != null) c.rollback(); 
/* 3355 */       throw new Exception("Erreur lors de l'action : " + e.getMessage());
/*      */     } finally {
/*      */       
/* 3358 */       if (c != null) c.close(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void creerNotification(String u, Connection c) throws Exception {
/* 3363 */     Notification notif = new Notification();
/* 3364 */     notif.setMessage(getMessageNotif());
/* 3365 */     MapUtilisateur[] users = (MapUtilisateur[])CGenUtil.rechercher((ClassMAPTable)new MapUtilisateur(), null, null, c, (getNotifAWhere() == null) ? "" : getNotifAWhere());
/* 3366 */     notif.creerNotificationMultiple(u, users, c);
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] dupliquerSansBase(Object[] valeurs, String col) throws Exception {
/*      */     try {
/* 3371 */       ClassMAPTable[] retour = (ClassMAPTable[])Array.newInstance(getClass(), valeurs.length);
/* 3372 */       for (int i = 0; i < valeurs.length; i++) {
/* 3373 */         ClassMAPTable classMAPTable = (ClassMAPTable)Class.forName(getClassName()).newInstance();
/* 3374 */         Field[] listeC = getFieldList();
/* 3375 */         for (Field f : listeC) {
/* 3376 */           CGenUtil.setValChamp(classMAPTable, f, CGenUtil.getValeurFieldByMethod(this, f));
/*      */         }
/* 3378 */         retour[i] = classMAPTable;
/* 3379 */         CGenUtil.setValChamp(retour[i], getFieldByName(col), valeurs[i]);
/*      */       } 
/* 3381 */       return retour;
/*      */     }
/* 3383 */     catch (Exception e) {
/* 3384 */       throw e;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void createObjectDupliquerBatch(String u, Connection c, ClassMAPTable[] duplications) throws Exception {
/* 3389 */     Statement st = c.createStatement();
/* 3390 */     for (int i = 0; i < duplications.length; i++) {
/* 3391 */       duplications[i].createObjectBatch(u, st);
/*      */     }
/* 3393 */     st.executeBatch();
/*      */   }
/*      */   
/*      */   public String getGroupeTable() throws Exception {
/* 3397 */     String retour = (String)ListeColonneTable.getClasseEtPackage().get(getClassName());
/* 3398 */     if ((retour == null || retour.compareToIgnoreCase("") == 0) && getClass().getPackage() != null) return getClass().getPackage().getName(); 
/* 3399 */     return retour;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean estDansleGroupeTable(String groupeTable) throws Exception {
/* 3404 */     String gp = getGroupeTable();
/* 3405 */     if (gp.toLowerCase().contains(groupeTable.toLowerCase())) return true; 
/* 3406 */     return false;
/*      */   }
/*      */   
/*      */   public void fichierUploadInsert(String u, Connection c) {
/*      */     try {
/* 3411 */       String fichierUploadInsertData = getFichierUploadInsertData();
/* 3412 */       String fichierUploadInsertName = getFichierUploadInsertName();
/* 3413 */       if (fichierUploadInsertData != null && !fichierUploadInsertData.trim().isEmpty()) {
/* 3414 */         String extension = "";
/* 3415 */         int posPoint = fichierUploadInsertName.lastIndexOf('.');
/* 3416 */         if (posPoint > 0) {
/* 3417 */           extension = fichierUploadInsertName.substring(posPoint + 1);
/*      */         }
/*      */         
/* 3420 */         String nomFichierFinal = fichierUploadInsertName.substring(0, (posPoint > 0) ? posPoint : fichierUploadInsertName.length()) + "-" + Utilitaire.heureCourante() + Utilitaire.dateDuJour() + "." + extension;
/*      */ 
/*      */ 
/*      */         
/* 3424 */         nomFichierFinal = nomFichierFinal.replace(":", "").replace("/", "-").replace(" ", "");
/*      */         
/* 3426 */         String baseDir = System.getProperty("jboss.server.base.dir");
/* 3427 */         if (baseDir == null) {
/* 3428 */           baseDir = System.getProperty("catalina.base");
/*      */         }
/* 3430 */         String path = baseDir + UtilDB.properties.getProperty("apj.upload.path");
/* 3431 */         String dossierUpload = path + File.separator + "async" + File.separator + getNomTable();
/* 3432 */         File dirFile = new File(dossierUpload);
/* 3433 */         if (!dirFile.exists()) {
/* 3434 */           dirFile.mkdirs();
/*      */         }
/* 3436 */         String cheminComplet = dossierUpload + File.separator + nomFichierFinal;
/* 3437 */         byte[] contenuFichier = Base64.getDecoder().decode(fichierUploadInsertData);
/* 3438 */         FileOutputStream fos = new FileOutputStream(cheminComplet);
/* 3439 */         fos.write(contenuFichier);
/* 3440 */         fos.close();
/*      */         
/* 3442 */         UploadPj fichier = new UploadPj("ATTACHER_FICHIER", "GETSEQ_ATTACHER_FICHIER", "FLE", "", nomFichierFinal, getTuppleID());
/* 3443 */         fichier.construirePK(c);
/* 3444 */         fichier.insertToTableWithHisto(u, c);
/*      */         try {
/* 3446 */           setValChamp("image", getNomTable() + "/" + nomFichierFinal);
/* 3447 */         } catch (Exception exception) {}
/*      */       }
/*      */     
/*      */     }
/* 3451 */     catch (Exception e) {
/* 3452 */       System.err.println("Erreur lors de l’enregistrement du fichier uploadé : " + e.getMessage());
/*      */     } 
/*      */   }
/*      */   
/*      */   public abstract String getTuppleID();
/*      */   
/*      */   public abstract String getAttributIDName();
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassMAPTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */