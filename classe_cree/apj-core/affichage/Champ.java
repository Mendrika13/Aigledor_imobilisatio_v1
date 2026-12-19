/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.LibelleAffichage;
/*      */ import constante.ConstanteAffichage;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.Method;
/*      */ import java.sql.Connection;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.Statement;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import java.util.regex.Matcher;
/*      */ import java.util.regex.Pattern;
/*      */ import java.util.stream.Collectors;
/*      */ import user.UserEJB;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Utilitaire;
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
/*      */ public class Champ
/*      */ {
/*      */   private String nom;
/*   44 */   private String defaut = "";
/*   45 */   private String css = "form-control";
/*   46 */   private String type = ConstanteAffichage.typeTextBox;
/*      */   private String libelle;
/*      */   private String pageAppel;
/*   49 */   private String cssLibelle = "left";
/*      */   private String html;
/*      */   private int taille;
/*      */   private String valeur;
/*      */   String valeurDirect;
/*   54 */   private String typeData = ConstanteAffichage.typeTexte;
/*      */   private transient Field attribut;
/*   56 */   private int estIntervalle = 0;
/*      */   private String autre;
/*      */   private String libelleAffiche;
/*      */   private String htmlInsert;
/*      */   private boolean visible = true;
/*      */   private boolean photo = false;
/*      */   private String htmlTableauInsert;
/*      */   private String htmlTableau;
/*      */   private String champReturn;
/*   65 */   private String apresLienPageappel = "";
/*   66 */   private String urlFiche = "";
/*      */   private boolean autoComplete = false;
/*      */   private String valeur_ac;
/*      */   private String[] colFiltre;
/*      */   private String[] valFiltre;
/*      */   private String pageAddnew;
/*      */   private String ac_affiche;
/*      */   private String ac_valeur;
/*      */   private String ac_nomTable;
/*      */   private String ac_aWhere;
/*      */   private boolean autocomplete = false;
/*      */   private Ac_object[] tab_ac;
/*      */   private ClassMAPTable[] base;
/*      */   private ClassMAPTable mine;
/*      */   private transient ClassMAPTable objet;
/*      */   private boolean estMultiple = false;
/*      */   private boolean estRadio = false;
/*      */   private String ac_classeMapping;
/*      */   private boolean autocompleteDynamique;
/*      */   private boolean useMotCle;
/*      */   private String champUrl;
/*      */   private String pageAppelInsert;
/*   88 */   private String rajoutLienPageAppelInsert = "";
/*   89 */   private String champRetour = "";
/*   90 */   private String champRetourMapping = "";
/*      */   private UserEJB userEJB;
/*   92 */   String tailleImage = "100";
/*   93 */   String autreHidden = ""; private boolean autocomplete2 = false;
/*      */   private ClassMAPTable classMAPTableToFind;
/*      */   private String nomColonneAutoComplete;
/*      */   private String nomColonneAutoCompleteToReturn;
/*   97 */   private String champDependant = "";
/*      */   
/*      */   private String jsonData;
/*      */   
/*      */   private boolean isPropre;
/*      */   private boolean isDateHeure = false;
/*      */   private boolean estMoitier = false;
/*      */   
/*      */   public boolean isEstVide() {
/*  106 */     return this.estVide;
/*      */   }
/*      */   private boolean estVide; private boolean recherchePrecis = false; transient Formulaire formulaire; private String valeurLibelle; PageConsulteLien lien;
/*      */   public void setEstVide(boolean estVide) {
/*  110 */     this.estVide = estVide;
/*      */   }
/*      */ 
/*      */   
/*      */   public void ajouterVide() {
/*  115 */     setEstVide(true);
/*      */   }
/*      */   
/*      */   public boolean getEstMoitier() {
/*  119 */     return this.estMoitier;
/*      */   }
/*      */   
/*      */   public void setEstMoitier(boolean estMoitier) {
/*  123 */     this.estMoitier = estMoitier;
/*      */   }
/*      */   
/*      */   public boolean getEstRadio() {
/*  127 */     return this.estRadio;
/*      */   }
/*      */   
/*      */   public void setEstRadio(boolean estRadio) {
/*  131 */     this.estRadio = estRadio;
/*      */   }
/*      */   
/*      */   public boolean getIsDateHeure() {
/*  135 */     return this.isDateHeure;
/*      */   }
/*      */   
/*      */   public void setIsDateHeure(boolean dateHeure) {
/*  139 */     this.isDateHeure = dateHeure;
/*      */   }
/*      */   
/*      */   public boolean isPropre() {
/*  143 */     return this.isPropre;
/*      */   }
/*      */   
/*      */   public void setPropre(boolean propre) {
/*  147 */     this.isPropre = propre;
/*      */   }
/*      */   
/*      */   public String getJsonData() {
/*  151 */     return this.jsonData;
/*      */   }
/*      */   
/*      */   public void setJsonData(String jsonData) {
/*  155 */     this.jsonData = jsonData;
/*      */   }
/*      */   
/*      */   public String getChampDependant() {
/*  159 */     return this.champDependant;
/*      */   }
/*      */   
/*      */   public void setChampDependant(String champDependant) {
/*  163 */     this.champDependant = champDependant;
/*      */   }
/*      */   
/*      */   public String getNomColonneAutoCompleteToReturn() {
/*  167 */     return this.nomColonneAutoCompleteToReturn;
/*      */   }
/*      */   
/*      */   public void setNomColonneAutoCompleteToReturn(String nomColonneAutoCompleteToReturn) {
/*  171 */     this.nomColonneAutoCompleteToReturn = nomColonneAutoCompleteToReturn;
/*      */   }
/*      */   
/*      */   public String getNomColonneAutoComplete() {
/*  175 */     return this.nomColonneAutoComplete;
/*      */   }
/*      */   
/*      */   public void setNomColonneAutoComplete(String nomColonneAutoComplete) {
/*  179 */     this.nomColonneAutoComplete = nomColonneAutoComplete;
/*      */   }
/*      */   
/*      */   public ClassMAPTable getClassMAPTableToFind() {
/*  183 */     return this.classMAPTableToFind;
/*      */   }
/*      */   
/*      */   public void setClassMAPTableToFind(ClassMAPTable classMAPTableToFind) {
/*  187 */     this.classMAPTableToFind = classMAPTableToFind;
/*      */   }
/*      */   
/*      */   public boolean isAutocomplete2() {
/*  191 */     return this.autocomplete2;
/*      */   }
/*      */   
/*      */   public void setAutocomplete2(boolean autocomplete2) {
/*  195 */     this.autocomplete2 = autocomplete2;
/*      */   }
/*      */   
/*      */   public String getPageAddnew() {
/*  199 */     return this.pageAddnew;
/*      */   }
/*      */   
/*      */   public void setPageAddnew(String pageAddnew) {
/*  203 */     this.pageAddnew = pageAddnew;
/*      */   }
/*      */   
/*      */   public String getAutreHidden() {
/*  207 */     return this.autreHidden;
/*      */   }
/*      */   
/*      */   public void setAutreHidden(String autreHidden) {
/*  211 */     this.autreHidden = autreHidden;
/*      */   }
/*      */   
/*      */   public String getTailleImage() {
/*  215 */     return this.tailleImage;
/*      */   }
/*      */   
/*      */   public void setTailleImage(String tailleImage) {
/*  219 */     this.tailleImage = tailleImage;
/*      */   }
/*      */ 
/*      */   
/*      */   public UserEJB getUserEJB() {
/*  224 */     return this.userEJB;
/*      */   }
/*      */   
/*      */   public void setUserEJB(UserEJB userEJB) {
/*  228 */     this.userEJB = userEJB;
/*      */   }
/*      */   
/*      */   public String getValeurDirect() {
/*  232 */     return this.valeurDirect;
/*      */   }
/*      */   
/*      */   public void setValeurDirect(String valeurDirect) {
/*  236 */     this.valeurDirect = valeurDirect;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getChampRetour() {
/*  243 */     return this.champRetour;
/*      */   }
/*      */   
/*      */   public void setPageAppel(String pageAppel, String champReturnn, String pageInsert) {
/*  247 */     this.pageAppel = pageAppel;
/*  248 */     this.champReturn = champReturnn;
/*  249 */     this.pageAddnew = pageInsert;
/*      */   }
/*      */   
/*      */   public void setChampRetour(String champRetour) {
/*  253 */     this.champRetour = champRetour;
/*      */   }
/*      */   
/*      */   public String getChampRetourMapping() {
/*  257 */     return this.champRetourMapping;
/*      */   }
/*      */   
/*      */   public void setChampRetourMapping(String champRetourMapping) {
/*  261 */     this.champRetourMapping = champRetourMapping;
/*      */   }
/*      */   
/*      */   public String getChampUrl() {
/*  265 */     return this.champUrl;
/*      */   }
/*      */   
/*      */   public void setChampUrl(String champUrl) {
/*  269 */     this.champUrl = champUrl;
/*      */   }
/*      */   
/*      */   public String getPageAppelInsert() {
/*  273 */     return this.pageAppelInsert;
/*      */   }
/*      */   
/*      */   public static void setPageAppelInsert(Champ[] tChamps, String pageAppelInsert) {
/*  277 */     for (Champ champ : tChamps)
/*  278 */       champ.setPageAppelInsert(pageAppelInsert); 
/*      */   }
/*      */   
/*      */   public static void setPageAppelInsert(Champ[] tChamps, String pageAppelInsert, String champUrl) {
/*  282 */     for (Champ champ : tChamps)
/*  283 */       champ.setPageAppelInsert(pageAppelInsert, champ.getNom() + ";" + champ.getNom() + "libelle", champUrl); 
/*      */   }
/*      */   
/*      */   public void setPageAppelInsert(String pageAppelInsert) {
/*  287 */     this.pageAppelInsert = pageAppelInsert;
/*  288 */     this.champReturn = getNom() + ";" + getNom() + "libelle";
/*  289 */     this.champUrl = "id;id";
/*      */   }
/*      */   
/*      */   public void setPageAppelInsert(String pageAppelInsert, String champUrl) {
/*  293 */     this.pageAppelInsert = pageAppelInsert;
/*  294 */     this.champReturn = getNom() + ";" + getNom() + "libelle";
/*  295 */     this.champUrl = champUrl;
/*      */   }
/*      */   
/*      */   public static void setPageAppelInsert(Champ[] tChamps, String pageAppelInsert, String champReturn, String champUrl) {
/*  299 */     for (Champ champ : tChamps) {
/*  300 */       champ.setPageAppelInsert(pageAppelInsert, champReturn, champUrl);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPageAppelInsert(String pageAppelInsert, String champReturn, String champUrl) {
/*  311 */     if (champUrl != null && champUrl.contains("=")) {
/*  312 */       setPageAppelInsert(pageAppelInsert, champReturn);
/*  313 */       setRajoutLienPageAppelInsert(champUrl);
/*      */       return;
/*      */     } 
/*  316 */     this.pageAppelInsert = pageAppelInsert;
/*  317 */     this.champReturn = champReturn;
/*  318 */     this.champUrl = champUrl;
/*      */   }
/*      */   
/*      */   public String getRajoutLienPageAppelInsert() {
/*  322 */     return this.rajoutLienPageAppelInsert;
/*      */   }
/*      */   
/*      */   public void setRajoutLienPageAppelInsert(String rajoutLien) {
/*  326 */     if (rajoutLien == null || rajoutLien.isEmpty()) {
/*  327 */       this.rajoutLienPageAppelInsert = "";
/*      */     } else {
/*  329 */       this.rajoutLienPageAppelInsert = rajoutLien.startsWith("&") ? rajoutLien : ("&" + rajoutLien);
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getHtmlPageAppelInsert() {
/*  334 */     String rep = "";
/*  335 */     if (this.pageAppelInsert != null)
/*      */     {
/*      */       
/*  338 */       rep = rep + "<button type='button' class='btn btn-secondary btn-small' onclick=pagePopUp('modulePopup.jsp?but=" + this.pageAppelInsert + "&champReturn=" + getChampReturn() + "&champUrl=" + this.champUrl + getRajoutLienPageAppelInsert() + getApresLienPageappel() + "')><i class=\"material-symbols-rounded\">add</i></button>";
/*      */     }
/*  340 */     return rep;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire getFormulaire() {
/*  349 */     return this.formulaire;
/*      */   }
/*      */   
/*      */   public void setFormulaire(Formulaire formulaire) {
/*  353 */     this.formulaire = formulaire;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getMine() {
/*  360 */     return this.mine;
/*      */   }
/*      */   
/*      */   public void setMine(ClassMAPTable mine) {
/*  364 */     this.mine = mine;
/*      */   }
/*      */   
/*      */   public boolean getEstMultiple() {
/*  368 */     return this.estMultiple;
/*      */   }
/*      */   
/*      */   public String getAc_classeMapping() {
/*  372 */     return this.ac_classeMapping;
/*      */   }
/*      */   
/*      */   public void setAc_classeMapping(String ac_classeMapping) {
/*  376 */     this.ac_classeMapping = ac_classeMapping;
/*      */   }
/*      */   
/*      */   public boolean isAutocompleteDynamique() {
/*  380 */     return this.autocompleteDynamique;
/*      */   }
/*      */   
/*      */   public void setAutocompleteDynamique(boolean autocompleteDynamique) {
/*  384 */     this.autocompleteDynamique = autocompleteDynamique;
/*      */   }
/*      */   
/*      */   public boolean isUseMotCle() {
/*  388 */     return this.useMotCle;
/*      */   }
/*      */   
/*      */   public void setUseMotCle(boolean useMotCle) {
/*  392 */     this.useMotCle = useMotCle;
/*      */   }
/*      */   
/*      */   public static void setPageAppelComplete(Champ[] tChamps, String ac_classeMapping, String ac_valeur, String ac_nomTable) {
/*  396 */     for (Champ champ : tChamps) {
/*  397 */       champ.setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void setPageAppelComplete(Champ[] tChamps, String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping) {
/*  402 */     for (int i = 0; i < tChamps.length; i++) {
/*  403 */       tChamps[i].setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  404 */       tChamps[i].setChampRetour(champRetour + ";" + champRetour);
/*  405 */       int nb_mappings = (champRetourMapping.split(";")).length;
/*  406 */       String[] tmappings = new String[nb_mappings + nb_mappings];
/*  407 */       String[] mappings = champRetourMapping.split(";");
/*  408 */       for (int a = 0; a < mappings.length; a++) {
/*  409 */         int num = a + nb_mappings;
/*  410 */         tmappings[a] = mappings[a] + "_" + i;
/*  411 */         tmappings[num] = mappings[a] + "_" + i + "libelle";
/*  412 */         if (mappings[a].contains("libelle")) {
/*  413 */           tmappings[a] = mappings[a].replace("libelle_" + i, "_" + i + "libelle");
/*      */         }
/*      */       } 
/*  416 */       tChamps[i].setChampRetourMapping(Arrays.<CharSequence>stream((CharSequence[])tmappings).collect(Collectors.joining(";")));
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void setPageAppelCompleteAWhere(Champ[] tChamps, String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String AWhere) {
/*  421 */     for (int i = 0; i < tChamps.length; i++) {
/*  422 */       tChamps[i].setPageAppelCompleteAWhere(ac_classeMapping, ac_valeur, ac_nomTable, champRetour, champRetourMapping, AWhere);
/*  423 */       tChamps[i].setChampRetour(champRetour + ";" + champRetour);
/*  424 */       int nb_mappings = (champRetourMapping.split(";")).length;
/*  425 */       String[] tmappings = new String[nb_mappings + nb_mappings];
/*  426 */       String[] mappings = champRetourMapping.split(";");
/*  427 */       for (int a = 0; a < mappings.length; a++) {
/*  428 */         int num = a + nb_mappings;
/*  429 */         tmappings[a] = mappings[a] + "_" + i;
/*  430 */         tmappings[num] = mappings[a] + "_" + i + "libelle";
/*  431 */         if (mappings[a].contains("libelle")) {
/*  432 */           tmappings[a] = mappings[a].replace("libelle_" + i, "_" + i + "libelle");
/*      */         }
/*      */       } 
/*  435 */       tChamps[i].setChampRetourMapping(Arrays.<CharSequence>stream((CharSequence[])tmappings).collect(Collectors.joining(";")));
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void setPageAppelCompletePropre(Champ[] tChamps, String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String AWhere) {
/*  440 */     for (int i = 0; i < tChamps.length; i++) {
/*  441 */       tChamps[i].setPageAppelCompleteAWhere(ac_classeMapping, ac_valeur, ac_nomTable, champRetour, champRetourMapping, AWhere);
/*  442 */       tChamps[i].setChampRetour(champRetour + ";" + champRetour);
/*  443 */       int nb_mappings = (champRetourMapping.split(";")).length;
/*  444 */       String[] tmappings = new String[nb_mappings + nb_mappings];
/*  445 */       String[] mappings = champRetourMapping.split(";");
/*  446 */       for (int a = 0; a < mappings.length; a++) {
/*  447 */         int num = a + nb_mappings;
/*  448 */         tmappings[a] = mappings[a] + "_" + i;
/*  449 */         tmappings[num] = mappings[a] + "_" + i + "libelle";
/*  450 */         if (mappings[a].contains("libelle")) {
/*  451 */           tmappings[a] = mappings[a].replace("libelle_" + i, "_" + i + "libelle");
/*      */         }
/*      */       } 
/*  454 */       tChamps[i].setChampRetourMapping(Arrays.<CharSequence>stream((CharSequence[])tmappings).collect(Collectors.joining(";")));
/*  455 */       tChamps[i].setPropre(true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setAutocompleteDynamique(String ac_classeMapping, String ac_affiche, String ac_valeur, String ac_nomTable) {
/*  460 */     setAc_classeMapping(ac_classeMapping);
/*  461 */     setAc_affiche(ac_affiche);
/*  462 */     setAc_valeur(ac_valeur);
/*  463 */     setAc_nomTable(ac_nomTable);
/*  464 */     setAutocompleteDynamique(true);
/*  465 */     setUseMotCle(false);
/*      */   }
/*      */   public void setPageAppelComplete(String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping) {
/*  468 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  469 */     setChampRetour(champRetour);
/*  470 */     setChampRetourMapping(champRetourMapping);
/*      */   }
/*      */   public void setPageAppelCompleteAWhere(String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String aWhere) {
/*  473 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  474 */     setChampRetour(champRetour);
/*  475 */     setChampRetourMapping(champRetourMapping);
/*  476 */     setAc_aWhere(aWhere);
/*      */   }
/*      */   public void setPageAppelComplete(String ac_classeMapping, String ac_valeur, String ac_nomTable) {
/*  479 */     setAc_classeMapping(ac_classeMapping);
/*  480 */     setAc_valeur(ac_valeur);
/*  481 */     setAc_nomTable(ac_nomTable);
/*  482 */     setUseMotCle(true);
/*  483 */     setAutocompleteDynamique(true);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPageAppelCompletePropre(String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String aWhere) {
/*  488 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  489 */     setChampRetour(champRetour);
/*  490 */     setChampRetourMapping(champRetourMapping);
/*  491 */     setAc_aWhere(aWhere);
/*  492 */     setPropre(true);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPageAppelCompleteInsert(String ac_classeMapping, String ac_valeur, String ac_nomTable, String pageAppelInsert, String champReturn, String champUrl) {
/*  497 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  498 */     setPageAppelInsert(pageAppelInsert, champReturn, champUrl);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPageAppelCompleteInsert(String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String pageAppelInsert, String champReturn, String champUrl) {
/*  503 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  504 */     setChampRetour(champRetour);
/*  505 */     setChampRetourMapping(champRetourMapping);
/*  506 */     setPageAppelInsert(pageAppelInsert, champReturn, champUrl);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPageAppelCompleteInsert(String ac_classeMapping, String ac_valeur, String ac_nomTable, String pageAppelInsert, String champUrl) {
/*  511 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  512 */     setPageAppelInsert(pageAppelInsert, champUrl);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPageAppelCompleteInsert(String ac_classeMapping, String ac_valeur, String ac_nomTable, String champRetour, String champRetourMapping, String pageAppelInsert, String champUrl) {
/*  517 */     setPageAppelComplete(ac_classeMapping, ac_valeur, ac_nomTable);
/*  518 */     setChampRetour(champRetour);
/*  519 */     setChampRetourMapping(champRetourMapping);
/*  520 */     setPageAppelInsert(pageAppelInsert, champUrl);
/*      */   }
/*      */   
/*      */   public void setEstMultiple(boolean estMultiple) {
/*  524 */     this.estMultiple = estMultiple;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getBase() {
/*  534 */     return this.base;
/*      */   }
/*      */   
/*      */   public void setBase(ClassMAPTable[] base) {
/*  538 */     this.base = base;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAutocomplete() {
/*  545 */     return this.autocomplete;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutocomplete(boolean autocomplete) {
/*  552 */     this.autocomplete = autocomplete;
/*      */   }
/*      */   
/*      */   public String getAc_affiche() {
/*  556 */     return this.ac_affiche;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAc_affiche(String ac_affiche) {
/*  563 */     this.ac_affiche = ac_affiche;
/*      */   }
/*      */   
/*      */   public String getAc_valeur() {
/*  567 */     return this.ac_valeur;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAc_valeur(String ac_valeur) {
/*  574 */     this.ac_valeur = ac_valeur;
/*      */   }
/*      */   
/*      */   public String getAc_nomTable() {
/*  578 */     return this.ac_nomTable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAc_nomTable(String ac_nomTable) {
/*  585 */     this.ac_nomTable = ac_nomTable;
/*      */   }
/*      */   
/*      */   public Ac_object[] getTab_ac() {
/*  589 */     return this.tab_ac;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTab_ac(Ac_object[] tab_ac) {
/*  596 */     this.tab_ac = tab_ac;
/*  597 */     transformToStringAc();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOptions(String[] valeurs, String[] libelles) {
/*  606 */     if (valeurs == null || libelles == null || valeurs.length != libelles.length) {
/*      */       return;
/*      */     }
/*  609 */     Ac_object[] opts = new Ac_object[valeurs.length];
/*  610 */     for (int i = 0; i < valeurs.length; i++) {
/*  611 */       opts[i] = new Ac_object(valeurs[i], libelles[i]);
/*      */     }
/*  613 */     setTab_ac(opts);
/*      */   }
/*      */   
/*      */   public String getAc_aWhere() {
/*  617 */     return this.ac_aWhere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAc_aWhere(String ac_aWhere) {
/*  626 */     this.ac_aWhere = ac_aWhere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColFiltre() {
/*  637 */     return this.colFiltre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColFiltre(String[] colFiltre) {
/*  645 */     this.colFiltre = colFiltre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getValFiltre() {
/*  652 */     return this.valFiltre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValFiltre(String[] valFiltre) {
/*  659 */     this.valFiltre = valFiltre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPageAppelAvecFiltre(String pageAppel, String champReturnn, String[] col, String[] val) {
/*  669 */     this.pageAppel = pageAppel;
/*  670 */     this.champReturn = champReturnn;
/*  671 */     setColFiltre(col);
/*  672 */     setValFiltre(val);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getValeur_ac() {
/*  680 */     return this.valeur_ac;
/*      */   }
/*      */   public void setValeur_ac(String valeur_ac) {
/*  683 */     this.valeur_ac = valeur_ac;
/*      */   }
/*      */   public String getUrlFiche() {
/*  686 */     return this.urlFiche;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setUrlFiche(String urlFiche) {
/*  693 */     this.urlFiche = urlFiche;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApresLienPageappel() {
/*  701 */     return this.apresLienPageappel;
/*      */   }
/*      */   
/*      */   public void setApresLienPageappel(String apresLienPageappel) {
/*  705 */     this.apresLienPageappel = apresLienPageappel;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PageConsulteLien getLien() {
/*  712 */     return this.lien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLien(PageConsulteLien lien) {
/*  721 */     this.lien = lien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLien(String lien, String queryString) {
/*  729 */     setLien(new PageConsulteLien(lien, queryString));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPhoto() {
/*  737 */     return this.photo;
/*      */   }
/*      */   
/*      */   public void setPhoto(boolean photo) {
/*  741 */     this.photo = photo;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ(String nom) {
/*  750 */     setNom(nom);
/*      */   }
/*      */   
/*      */   public Champ copierConfiguration(String nouveauNom) throws Exception {
/*  754 */     Champ copie = getClass().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
/*  755 */     Class<?> classe = getClass();
/*  756 */     while (classe != null && Champ.class.isAssignableFrom(classe)) {
/*  757 */       for (Field champ : classe.getDeclaredFields()) {
/*  758 */         String nomChamp = champ.getName();
/*  759 */         if (!nomChamp.equals("nom") && !nomChamp.equals("defaut") && !nomChamp.equals("valeur") && !nomChamp.equals("valeurDirect") && !nomChamp.equals("formulaire") && !nomChamp.startsWith("html")) {
/*      */ 
/*      */           
/*  762 */           champ.setAccessible(true);
/*  763 */           champ.set(copie, champ.get(this));
/*      */         } 
/*  765 */       }  classe = classe.getSuperclass();
/*      */     } 
/*  767 */     copie.setNom(nouveauNom);
/*  768 */     copie.setDefaut("");
/*  769 */     copie.setValeur("");
/*  770 */     return copie;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  776 */     return getNom();
/*      */   }
/*      */   
/*      */   public String getNom() {
/*  780 */     return this.nom;
/*      */   }
/*      */   
/*      */   public void setNom(String nom) {
/*  784 */     this.nom = nom;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDefaut(String defaut) {
/*  791 */     this.defaut = defaut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setDefaut(Champ[] tChamp, String defaut) {
/*  799 */     for (Champ c : tChamp) {
/*  800 */       c.setDefaut(defaut);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDefaut() {
/*  807 */     return this.defaut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCss(String css) {
/*  814 */     this.css = css;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setCss(Champ[] tChamp, String css) {
/*  823 */     for (Champ c : tChamp)
/*  824 */       c.setCss(css); 
/*      */   }
/*      */   
/*      */   public String getCss() {
/*  828 */     return this.css;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setType(String type) {
/*  835 */     this.type = type;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getType() {
/*  842 */     return this.type;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLibelle(String libelle) {
/*  850 */     this.libelle = libelle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLibelle() {
/*  857 */     if (getUserEJB() != null) {
/*  858 */       if (this.libelle == null || this.libelle.compareToIgnoreCase("") == 0) {
/*  859 */         return getUserEJB().getTraduction(this.nom);
/*      */       }
/*  861 */       return getUserEJB().getTraduction(this.libelle);
/*      */     } 
/*  863 */     if (this.libelle == null || this.libelle.compareToIgnoreCase("") == 0) {
/*  864 */       return this.nom;
/*      */     }
/*  866 */     return this.libelle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPageAppel(String pageAppel) {
/*  874 */     this.pageAppel = pageAppel;
/*  875 */     this.champReturn = getNom() + ";" + getNom() + "libelle";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setPageAppel(Champ[] tChamp, String pageAppel, String champReturn) throws Exception {
/*  885 */     for (Champ c : tChamp) {
/*  886 */       c.pageAppel = pageAppel;
/*  887 */       c.champReturn = champReturn;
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
/*      */   public static void setAutocomplete(Champ[] tChamp, String affiche, String valeur, String nomTable, String aWhere) throws Exception {
/*  900 */     for (Champ c : tChamp) {
/*  901 */       c.ac_affiche = affiche;
/*  902 */       c.ac_valeur = valeur;
/*  903 */       c.ac_nomTable = nomTable;
/*  904 */       c.autocomplete = true;
/*  905 */       c.ac_aWhere = aWhere;
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getChampReturn() {
/*  910 */     return this.champReturn;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setChampReturn(String champReturn) {
/*  918 */     this.champReturn = champReturn;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPageAppel(String pageAppel, String champReturnn) {
/*  927 */     this.pageAppel = pageAppel;
/*  928 */     this.champReturn = champReturnn;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPageAppel() {
/*  937 */     return this.pageAppel;
/*      */   }
/*      */   
/*      */   public void setCssLibelle(String cssLibelle) {
/*  941 */     this.cssLibelle = cssLibelle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCssLibelle() {
/*  948 */     return this.cssLibelle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHtml(String html) {
/*  955 */     this.html = html;
/*      */   }
/*      */   
/*      */   public void setHtmlTableau(String htmlTableau) {
/*  959 */     this.htmlTableau = htmlTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() throws Exception {
/*  967 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/*  968 */       makeHtml();
/*      */     }
/*  970 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTableau(int i) throws Exception {
/*  980 */     makeHtmlTableau(i);
/*  981 */     return this.htmlTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() throws Exception {
/*  988 */     String temp = "";
/*  989 */     if (getNom().contains("motsClesss"))
/*      */     {
/*  991 */       setVisible(false);
/*      */     }
/*  993 */     if (!getVisible()) {
/*      */       
/*  995 */       temp = "<input data-type='String' name='" + getNom() + "' type='hidden' class=" + getCss() + "  id=" + getNom() + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */     }
/*  997 */     else if (getNom().contains("image")) {
/*  998 */       String name = getNom() + "_img";
/*  999 */       temp = "<img name=" + name + " id=" + name + " src=\"/dossier/async/" + getValeur() + "\" style=\"width:" + getTailleImage() + "%;\">";
/* 1000 */       temp = temp + "<input name='" + getNom() + "' type='hidden' id=" + getNom() + " value='" + getValeur() + "'>";
/*      */     }
/* 1002 */     else if (this.type.compareTo(ConstanteAffichage.editor) == 0) {
/* 1003 */       String nb = "";
/* 1004 */       Pattern pattern = Pattern.compile(".*_(\\d+)$");
/* 1005 */       Matcher matcher = pattern.matcher(getNom());
/* 1006 */       if (matcher.matches()) {
/* 1007 */         String number = matcher.group(1);
/* 1008 */         nb = number;
/*      */       } 
/*      */       
/* 1011 */       temp = temp + "<div id=\"initial_" + getNom() + "\" style=\"display:none;\">" + getValeur() + "</div>";
/* 1012 */       temp = temp + "<input data-type=\"String\" type=\"hidden\" id=\"" + getNom() + "\" name=\"" + getNom() + "\" value=\"" + escapeHtml(getValeur()) + "\" class=\"" + getCss() + "\">";
/* 1013 */       temp = temp + toEditorFull(new String[] { getNom() });
/*      */     }
/* 1015 */     else if (this.type.compareTo(ConstanteAffichage.typeMdp) == 0) {
/* 1016 */       temp = temp + "<div class='d-flex gap-2 w-100'>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1022 */       temp = temp + "<input name=" + getNom() + " type=" + getType() + " class=" + getCss() + " id=" + getNom() + " value=\"" + getValeur() + "\" " + getAutre() + " data-text=\"SÃ©lectionnez votre fichier\" oninput=\"if(this.value !== '') { synchro(this,checkbox.id) }\">";
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1027 */       temp = temp + "<button class=\"btn btn-secondary btn-small\" type=\"button\" onclick=\"togglePassword_" + getNom() + "()\"><i id=\"toggleIcon_" + getNom() + "\" class=\"material-symbols-rounded\">visibility</i></button>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1033 */       temp = temp + "<script>function togglePassword_" + getNom() + "() {  const input = document.getElementById('" + getNom() + "');  const icon = document.getElementById('toggleIcon_" + getNom() + "');  if (input.type === 'password') {    input.type = 'text';    icon.textContent = 'visibility_off';  } else {    input.type = 'password';    icon.textContent = 'visibility';  }}</script>";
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
/* 1045 */       temp = temp + "</div>";
/*      */     }
/* 1047 */     else if (getEstMultiple() && getTab_ac() != null && (getTab_ac()).length > 0) {
/* 1048 */       List<String> selected = parseSelectedValues(getValeur());
/* 1049 */       String idBloc = getNom() + "_ms";
/* 1050 */       temp = temp + "<div class='dropdown multiselect-checkbox' id='" + idBloc + "' style='width:100%;'>";
/*      */       
/* 1052 */       temp = temp + "  <button type='button' class='dropdown-toggle'>";
/* 1053 */       temp = temp + "    <span class='dropdown-label'>Choisir</span><i class='material-symbols-rounded'>expand_more</i>";
/* 1054 */       temp = temp + "  </button>";
/*      */       
/* 1056 */       temp = temp + "  <div class='dropdown-menu'>";
/* 1057 */       for (Ac_object opt : getTab_ac()) {
/* 1058 */         String valOpt = (opt.getValeur() != null) ? opt.getValeur().toString() : "";
/* 1059 */         String libOpt = (opt.getAffiche() != null) ? opt.getAffiche().toString() : "";
/* 1060 */         boolean checked = selected.contains(valOpt);
/*      */         
/* 1062 */         temp = temp + "    <label class='dropdown-item'>";
/* 1063 */         temp = temp + "      <input type='checkbox' name='" + getNom() + "' value='" + escapeHtml(valOpt) + "' " + (checked ? "checked" : "") + ">";
/* 1064 */         temp = temp + "      <span>" + escapeHtml(libOpt) + "</span>";
/* 1065 */         temp = temp + "    </label>";
/*      */       } 
/* 1067 */       temp = temp + "    <div class='dropdown-item text-right'><button type='button' class='clear-multi'>R&eacute;initialiser</button></div>";
/* 1068 */       temp = temp + "  </div>";
/* 1069 */       temp = temp + "</div>";
/*      */       
/* 1071 */       temp = temp + "<script>\n(function () {\n    const root = document.getElementById('" + idBloc + "');\n    if (!root) return;\n\n    const btn = root.querySelector('.dropdown-toggle');\n    const menu = root.querySelector('.dropdown-menu');\n    const label = root.querySelector('.dropdown-label');\n    const boxes = [...root.querySelectorAll(\"input[type='checkbox']\")];\n    const clearBtn = root.querySelector('.clear-multi');\n\n    function updateLabel() {\n        const selected = boxes.filter(cb => cb.checked);\n\n        if (selected.length === 0) {\n            label.textContent = \"Choisir\";\n        } else if (selected.length === 1) {\n            label.textContent = selected[0].parentNode.textContent.trim();\n        } else {\n            label.textContent = selected.length + \" s&eacute;lectionn&eacute;s\";\n        }\n    }\n\n    btn.addEventListener('click', (e) => {\n        e.stopPropagation();\n        menu.classList.toggle('show');\n    });\n\n    boxes.forEach(cb => {\n        cb.addEventListener('change', updateLabel);\n    });\n\n    if (clearBtn) {\n        clearBtn.addEventListener('click', (e) => {\n            e.stopPropagation();\n            boxes.forEach(cb => cb.checked = false);\n            updateLabel();\n        });\n    }\n\n    document.addEventListener('click', (e) => {\n        if (!root.contains(e.target)) {\n            menu.classList.remove('show');\n        }\n    });\n\n    updateLabel();\n})();\n</script>";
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
/*      */     }
/* 1121 */     else if (this.type.compareTo(ConstanteAffichage.textarea) == 0) {
/*      */       
/* 1123 */       temp = "<textarea data-type='String' name='" + getNom() + "' class='" + getCss() + "' id='" + getNom() + "' style='resize: none;'>" + getValeur() + "</textarea>";
/*      */     }
/* 1125 */     else if (this.typeData.compareTo(ConstanteAffichage.typeDaty) == 0) {
/*      */       
/* 1127 */       if (getIsDateHeure()) {
/* 1128 */         temp = "<input data-type='date' name=" + getNom() + " type='datetime-local' class=" + getCss() + "  id=" + getNom() + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */       } else {
/* 1130 */         temp = "<input data-type='date' name=" + getNom() + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value='" + getValeur() + "' onmouseover=\"datepicker('" + getNom() + "')\" " + getAutre() + ">";
/*      */       }
/*      */     
/* 1133 */     } else if (isAutocompleteDynamique()) {
/* 1134 */       temp = temp + getInputHiddenAutoComplete();
/*      */     }
/* 1136 */     else if (!isPhoto()) {
/*      */       
/* 1138 */       String nb = "";
/* 1139 */       Pattern pattern = Pattern.compile(".*_(\\d+)$");
/* 1140 */       Matcher matcher = pattern.matcher(getNom());
/* 1141 */       if (matcher.matches()) {
/* 1142 */         String number = matcher.group(1);
/* 1143 */         nb = number;
/*      */       } 
/* 1145 */       temp = "<input data-type='String' name=" + getNom() + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value=\"" + getValeur() + "\" " + getAutre() + " data-text=\"SÃ©lectionnez votre fichier\" oninput=\"if(this.value !== '') { synchro(this,checkbox" + nb + ".id) }\">";
/* 1146 */       if (!isAutoComplete()) {
/* 1147 */         temp = temp + "<input data-type='String' type=hidden value='' name=" + getNom() + "auto>";
/*      */       }
/*      */     } else {
/*      */       
/* 1151 */       temp = "<input data-type='String' name=" + getNom() + " type=\"file\" class=" + getCss() + " id=" + getNom() + " " + getAutre() + " data-text=\"SÃ©lectionnez votre photo\">";
/* 1152 */       if (!getValeur().isEmpty()) {
/* 1153 */         temp = temp + "<input data-type='String' type=\"hidden\" value=\"" + getValeur() + "\" name=\"" + getNom() + "2\">";
/*      */       }
/*      */     } 
/* 1156 */     setHtml(temp);
/*      */   }
/*      */   private static String escapeHtml(String value) {
/* 1159 */     if (value == null) return ""; 
/* 1160 */     return value.replace("&", "&amp;")
/* 1161 */       .replace("<", "&lt;")
/* 1162 */       .replace(">", "&gt;")
/* 1163 */       .replace("\"", "&quot;")
/* 1164 */       .replace("'", "&#39;");
/*      */   }
/*      */   
/*      */   private List<String> parseSelectedValues(String raw) {
/* 1168 */     List<String> res = new ArrayList<>();
/* 1169 */     if (raw == null || raw.trim().isEmpty()) {
/* 1170 */       return res;
/*      */     }
/* 1172 */     String cleaned = raw.replace("'", "");
/* 1173 */     String[] parts = cleaned.split("[,;]");
/* 1174 */     for (String p : parts) {
/* 1175 */       if (p != null && !p.trim().isEmpty()) {
/* 1176 */         res.add(p.trim());
/*      */       }
/*      */     } 
/* 1179 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTableau(int i) throws Exception {
/* 1187 */     String temp = "";
/*      */     
/* 1189 */     if (!getVisible()) {
/*      */       
/* 1191 */       temp = "<input name='" + getNom() + "' type='hidden' class=" + getCss() + "  id=" + getNom() + " value=\"" + getValeur() + "\" " + getAutre() + ">";
/*      */     }
/* 1193 */     else if (this.type.compareTo(ConstanteAffichage.textarea) == 0) {
/*      */       
/* 1195 */       temp = "<textarea name='" + getNom() + "' class='" + getCss() + "' id='" + getNom() + "' style='resize: none;'>" + getValeur() + "</textarea>";
/*      */     }
/* 1197 */     else if (isAutocompleteDynamique()) {
/*      */       
/* 1199 */       temp = temp + getInputHiddenAutoCompleteAutoCheck(i);
/* 1200 */       temp = temp + getHtmlPageAppelInsert();
/*      */     }
/* 1202 */     else if (getTypeData().compareTo(ConstanteAffichage.typeDaty) == 0) {
/* 1203 */       if (getIsDateHeure()) {
/* 1204 */         temp = "<input name=" + getNom() + " type='datetime-local' class=" + getCss() + "  id=" + getNom() + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */       } else {
/* 1206 */         temp = "<input name=" + getNom() + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value='" + getValeur() + "' onmouseover=\"datepicker('" + getNom() + "')\" " + getAutre() + ">";
/*      */       }
/*      */     
/* 1209 */     } else if (!isPhoto()) {
/*      */       
/* 1211 */       temp = "<input name='" + getNom() + "' type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value=\"" + getValeur() + "\" " + getAutre() + " data-text=\"SÃ©lectionnez votre fichier\" oninput=\"if(this.value !== '') { synchro(this,checkbox" + i + ".id) }\">";
/*      */     }
/*      */     else {
/*      */       
/* 1215 */       temp = "<input name='" + getNom() + "' type=\"file\" class=" + getCss() + " id=" + getNom() + " " + getAutre() + "  data-text=\"SÃ©lectionnez votre fichier\">";
/* 1216 */       if (!getValeur().isEmpty())
/*      */       {
/* 1218 */         temp = temp + "<input type=\"hidden\" value=\"" + getValeur() + "\" name=\"" + getNom() + "2_" + i + "\">";
/*      */       }
/*      */     } 
/* 1221 */     setHtmlTableau(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsert() throws Exception {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTaille(int taille) {
/* 1231 */     this.taille = taille;
/*      */   }
/*      */   
/*      */   public static void setTaille(Champ[] tChamp, int taille) {
/* 1235 */     for (Champ c : tChamp)
/* 1236 */       c.setTaille(taille); 
/*      */   }
/*      */   
/*      */   public int getTaille() {
/* 1240 */     return this.taille;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValeur(String valeur) {
/* 1247 */     this.valeur = valeur;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setValeur(Champ[] tChamp, String valeur) {
/* 1255 */     for (Champ c : tChamp) {
/* 1256 */       c.setValeur(valeur);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getValeur() {
/* 1264 */     if (this.valeur == null || this.valeur.compareToIgnoreCase("null") == 0 || this.valeur.compareToIgnoreCase("") == 0) {
/* 1265 */       if (getDefaut() == null || getDefaut().compareToIgnoreCase("null") == 0) {
/* 1266 */         return "";
/*      */       }
/* 1268 */       return getDefaut();
/*      */     } 
/* 1270 */     if (getValeurDirect() != null) return getValeurDirect(); 
/* 1271 */     return this.valeur;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getValeurLibelle() {
/* 1282 */     if (this.valeurLibelle == null || this.valeurLibelle.compareToIgnoreCase("null") == 0 || this.valeurLibelle.compareToIgnoreCase("") == 0) {
/* 1283 */       if (getDefaut() == null || getDefaut().compareToIgnoreCase("null") == 0) {
/* 1284 */         return getValeur();
/*      */       }
/* 1286 */       return getValeur();
/*      */     } 
/* 1288 */     String valeur = this.valeurLibelle;
/* 1289 */     if (valeur != null && valeur.contains("'")) {
/* 1290 */       valeur = valeur.replaceAll("'", "&apos;");
/*      */     }
/* 1292 */     return valeur;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setValeurLibelle(String valeurLibelle) {
/* 1299 */     this.valeurLibelle = valeurLibelle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTypeData(String typeData) {
/* 1306 */     this.typeData = typeData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setTypeData(Champ[] tChamp, String typeData) {
/* 1314 */     for (Champ c : tChamp)
/* 1315 */       c.setTypeData(typeData); 
/*      */   }
/*      */   
/*      */   public String getTypeData() {
/* 1319 */     return this.typeData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAttribut(Field attribut) {
/* 1326 */     this.attribut = attribut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setObjet(ClassMAPTable objet) {
/* 1333 */     this.objet = objet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getObjet() {
/* 1340 */     return this.objet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Field getAttribut() {
/* 1347 */     return this.attribut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEstIntervalle(int estIntervalle) {
/* 1354 */     this.estIntervalle = estIntervalle;
/*      */   }
/*      */   
/*      */   public int getEstIntervalle() {
/* 1358 */     return this.estIntervalle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRecherchePrecis(boolean recherchePrecis) {
/* 1367 */     this.recherchePrecis = recherchePrecis;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRecherchePrecis() {
/* 1374 */     return this.recherchePrecis;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setRecherchePrecis(Champ[] tChamp, boolean recherchePrecis) {
/* 1383 */     if (tChamp == null) {
/*      */       return;
/*      */     }
/* 1386 */     for (Champ c : tChamp) {
/* 1387 */       if (c != null) {
/* 1388 */         c.setRecherchePrecis(recherchePrecis);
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
/*      */   public void findDataAutoComplete(Connection c) throws Exception {
/* 1400 */     if (isAutocomplete()) {
/*      */ 
/*      */       
/* 1403 */       Ac_object[] ac_objt = null;
/* 1404 */       ResultSet dr = null;
/* 1405 */       Statement st = null;
/*      */       try {
/* 1407 */         String req = "select " + getAc_affiche() + ", " + getAc_valeur() + " from " + getAc_nomTable() + " where 1<2 " + getAc_aWhere();
/* 1408 */         st = c.createStatement(1004, 1007);
/* 1409 */         dr = st.executeQuery(req);
/* 1410 */         List<Ac_object> liste = new ArrayList<>();
/* 1411 */         while (dr.next()) {
/* 1412 */           Ac_object aco = new Ac_object(dr.getObject(getAc_valeur()), dr.getObject(getAc_affiche()));
/* 1413 */           liste.add(aco);
/*      */         } 
/* 1415 */         if (liste.size() > 0) {
/* 1416 */           ac_objt = new Ac_object[liste.size()];
/* 1417 */           for (int k = 0; k < liste.size(); k++) {
/* 1418 */             ac_objt[k] = liste.get(k);
/*      */           }
/* 1420 */           setTab_ac(ac_objt);
/*      */         } 
/* 1422 */       } catch (SQLException e) {
/* 1423 */         throw e;
/*      */       } finally {
/* 1425 */         if (st != null) {
/* 1426 */           st.close();
/*      */         }
/* 1428 */         if (dr != null)
/* 1429 */           dr.close(); 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void findAutocompleteDisplayValue(Connection c) throws Exception {
/*      */     String displayValue;
/* 1436 */     if (!isAutocompleteDynamique() || c == null || getValeur() == null || 
/* 1437 */       getValeur().isEmpty() || getValeur().contains("---") || (this.valeurLibelle != null && 
/* 1438 */       !this.valeurLibelle.isEmpty()) || 
/* 1439 */       getAc_classeMapping() == null || getAc_classeMapping().isEmpty() || 
/* 1440 */       getAc_nomTable() == null || getAc_nomTable().isEmpty()) {
/*      */       return;
/*      */     }
/*      */     
/* 1444 */     ClassMAPTable mapping = (ClassMAPTable)Class.forName(getAc_classeMapping()).newInstance();
/* 1445 */     mapping.setValChamp(mapping.getAttributIDName(), getValeur());
/* 1446 */     ClassMAPTable result = findAutocompleteObject(c, mapping);
/* 1447 */     if (result == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1452 */     if (isUseMotCle()) {
/* 1453 */       displayValue = CGenUtil.getValeurFieldByMotCle(result);
/*      */     } else {
/* 1455 */       String displayColumn = getAutocompleteDisplayColumn();
/* 1456 */       if (displayColumn == null || displayColumn.isEmpty()) {
/*      */         return;
/*      */       }
/* 1459 */       Object value = CGenUtil.getValeurFieldByMethod(result, displayColumn);
/* 1460 */       displayValue = (value == null) ? "" : String.valueOf(value);
/*      */     } 
/* 1462 */     if (!displayValue.isEmpty()) {
/* 1463 */       setValeurLibelle(displayValue);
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
/*      */   private ClassMAPTable findAutocompleteObject(Connection c, ClassMAPTable mapping) throws Exception {
/*      */     try {
/* 1480 */       ClassMAPTable[] objects = (ClassMAPTable[])CGenUtil.rechercher(mapping, null, null, c, "");
/* 1481 */       if (objects.length > 0) return objects[0]; 
/* 1482 */     } catch (Exception e) {
/* 1483 */       return null;
/*      */     } 
/* 1485 */     return null;
/*      */   }
/*      */   
/*      */   private String getAutocompleteDisplayColumn() {
/* 1489 */     if (getAc_affiche() != null && !getAc_affiche().trim().isEmpty()) {
/* 1490 */       return getAc_affiche();
/*      */     }
/* 1492 */     if (getAc_classeMapping() == null || getAc_classeMapping().trim().isEmpty()) {
/* 1493 */       return null;
/*      */     }
/*      */     try {
/* 1496 */       ClassMAPTable mapping = (ClassMAPTable)Class.forName(getAc_classeMapping()).newInstance();
/* 1497 */       return mapping.getValColLibelle();
/* 1498 */     } catch (Exception e) {
/* 1499 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void findData(Connection c) throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutre(String autre) {
/* 1515 */     this.autre = autre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setAutre(Champ[] tChamp, String autre) {
/* 1523 */     for (Champ c : tChamp) {
/* 1524 */       c.setAutre(autre);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setAutreHidden(Champ[] tChamp, String autre) {
/* 1532 */     for (Champ c : tChamp) {
/* 1533 */       c.setAutreHidden(autre);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAutre() {
/* 1540 */     if (this.autre == null) {
/* 1541 */       return "";
/*      */     }
/* 1543 */     return this.autre;
/*      */   }
/*      */   
/*      */   public void setLibelleAffiche(String libelleAffiche) {
/* 1547 */     this.libelleAffiche = libelleAffiche;
/*      */   }
/*      */   
/*      */   public String getLibelleAffiche() {
/* 1551 */     if (getUserEJB() != null) {
/* 1552 */       if (this.libelleAffiche == null || this.libelleAffiche.compareToIgnoreCase("") == 0) {
/* 1553 */         return getLibelle();
/*      */       }
/* 1555 */       return getUserEJB().getTraduction(this.libelleAffiche);
/*      */     } 
/* 1557 */     if (this.libelleAffiche == null || this.libelleAffiche.compareToIgnoreCase("") == 0) {
/* 1558 */       return getLibelle();
/*      */     }
/* 1560 */     return this.libelleAffiche;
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
/*      */   public String getLibelleAfficheAnnotation() {
/* 1573 */     if (this.libelleAffiche != null && !this.libelleAffiche.trim().isEmpty()) {
/* 1574 */       return getLibelleAffiche();
/*      */     }
/* 1576 */     if (this.libelle != null && !this.libelle.trim().isEmpty()) {
/* 1577 */       return getLibelleAffiche();
/*      */     }
/*      */     try {
/* 1580 */       Field f = null;
/* 1581 */       if (getAttribut() != null) {
/* 1582 */         f = getAttribut();
/* 1583 */       } else if (getObjet() != null) {
/* 1584 */         f = CGenUtil.getField(getObjet(), getNom());
/* 1585 */         if (f == null) {
/* 1586 */           f = CGenUtil.getField(getObjet(), getNomSansIndiceLigne());
/*      */         }
/* 1588 */       } else if (getFormulaire() != null && getFormulaire().getObjet() != null) {
/* 1589 */         f = CGenUtil.getField(getFormulaire().getObjet(), getNom());
/* 1590 */         if (f == null) {
/* 1591 */           f = CGenUtil.getField(getFormulaire().getObjet(), getNomSansIndiceLigne());
/*      */         }
/*      */       } 
/* 1594 */       if (f != null) {
/* 1595 */         LibelleAffichage la = f.<LibelleAffichage>getAnnotation(LibelleAffichage.class);
/* 1596 */         if (la != null && la.value() != null && !la.value().trim().isEmpty()) {
/* 1597 */           if (getUserEJB() != null) {
/* 1598 */             return getUserEJB().getTraduction(la.value());
/*      */           }
/* 1600 */           return la.value();
/*      */         } 
/*      */       } 
/* 1603 */     } catch (Exception e) {
/* 1604 */       e.printStackTrace();
/*      */     } 
/* 1606 */     return getLibelleAffiche();
/*      */   }
/*      */   
/*      */   private String getNomSansIndiceLigne() {
/* 1610 */     String nom = getNom();
/* 1611 */     if (nom != null) {
/* 1612 */       nom = nom.replaceAll("_[0-9]+$", "");
/*      */     }
/* 1614 */     return nom;
/*      */   }
/*      */   
/*      */   public void setHtmlInsert(String htmlInsert) {
/* 1618 */     this.htmlInsert = htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlInsert() throws Exception {
/* 1626 */     if (this.htmlInsert == null || this.htmlInsert.compareToIgnoreCase("") == 0) {
/* 1627 */       makeHtmlInsert();
/*      */     }
/* 1629 */     if (this.htmlInsert == null || this.htmlInsert.compareToIgnoreCase("") == 0) {
/* 1630 */       this.htmlInsert = getHtml();
/*      */     }
/* 1632 */     return this.htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getInputHidden() throws Exception {
/* 1640 */     makeInputPopup();
/* 1641 */     return this.htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getInputHiddenAutoComplete() throws Exception {
/* 1649 */     String temp = "";
/* 1650 */     String nb = "";
/* 1651 */     Pattern pattern = Pattern.compile(".*_(\\d+)$");
/* 1652 */     Matcher matcher = pattern.matcher(getNom());
/* 1653 */     if (matcher.matches()) {
/* 1654 */       String number = matcher.group(1);
/* 1655 */       nb = number;
/*      */     } 
/* 1657 */     if (this.pageAppelInsert != null) {
/* 1658 */       temp = temp + "<div class='d-flex gap-2 col-md-12 nopadding'>";
/*      */     }
/* 1660 */     temp = temp + "<div class=\"d-flex input-with-addons\" style='display: inline-flex; align-items: baseline;'>";
/*      */     
/* 1662 */     if ((getValeur().split("---")).length > 1) {
/* 1663 */       temp = temp + "<input data-type='String' name='" + getNom() + "libelle' type='" + getType() + "' class='" + getCss() + "' id='" + getNom() + "libelle' value='" + getValeur().split("---")[1] + "' " + getAutre() + " oninput=\"if(this.value !== '') { synchro(this,checkbox" + nb + ".id) }\">";
/* 1664 */       temp = temp + "<input data-type='String' type='hidden' value='" + getValeur().split("---")[0] + "' name='" + getNom() + "' id='" + getNom() + "' " + getAutreHidden() + ">";
/*      */     } else {
/* 1666 */       temp = temp + "<input data-type='String' name='" + getNom() + "libelle' type='" + getType() + "' class='" + getCss() + "' id='" + getNom() + "libelle' value='" + getValeurLibelle() + "' " + getAutre() + " oninput=\"if(this.value !== '') { synchro(this,checkbox" + nb + ".id) }\">";
/* 1667 */       temp = temp + "<input data-type='String' type='hidden' value='" + getValeur() + "' name='" + getNom() + "' id='" + getNom() + "' " + getAutreHidden() + ">";
/*      */     } 
/* 1669 */     temp = temp + "<button type='button' class='btn btn-secondary btn-small' id='" + getNom() + "searchBtn'><i class=\"material-symbols-rounded\">search</i></button>";
/* 1670 */     temp = temp + "</div>";
/* 1671 */     if (this.pageAppelInsert != null) {
/* 1672 */       temp = temp + getHtmlPageAppelInsert();
/* 1673 */       temp = temp + "</div>";
/*      */     } 
/* 1675 */     return temp;
/*      */   }
/*      */   public String getInputHiddenAutoCompleteAutoCheck(int i) throws Exception {
/* 1678 */     String temp = "";
/* 1679 */     temp = temp + "<div class=\"d-flex input-with-addons\" style='display: inline-flex; align-items: center;'>";
/* 1680 */     temp = temp + "<input data-type='String' name='" + getNom() + "libelle' type='" + getType() + "' class='" + getCss() + "' id='" + getNom() + "libelle' value='" + getValeurLibelle() + "' ' " + getAutre() + "' onchange='synchro(this,checkbox" + i + ".id)'>";
/* 1681 */     temp = temp + "<input data-type='String' type='hidden' value='" + getValeur() + "' name='" + getNom() + "' id='" + getNom() + "'>";
/* 1682 */     temp = temp + "<button type='button' class='btn btn-secondary btn-small' id='" + getNom() + "searchBtn'><i class=\"material-symbols-rounded\">search</i></button>";
/* 1683 */     temp = temp + "</div>";
/* 1684 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeInputPopup() throws Exception {
/* 1693 */     String temp = "";
/* 1694 */     String[] val = getNom().split("_");
/* 1695 */     if (val.length > 1 && Utilitaire.checkNumber(val[1])) {
/* 1696 */       temp = "<input name=" + val[0] + "libelle_" + val[1] + " type=" + getType() + " class=" + getCss() + "  id=" + val[0] + "libelle_" + val[1] + " value='" + getValeurLibelle() + "' " + getAutre() + ">";
/* 1697 */       temp = temp + "<input type='hidden' value='" + getValeur() + "' name='" + getNom() + "' id='" + getNom() + "'>";
/*      */     } else {
/* 1699 */       temp = "<input name=" + getNom() + "libelle type=" + getType() + " class=" + getCss() + "  id=" + getNom() + "libelle value='" + getValeurLibelle() + "' " + getAutre() + ">";
/* 1700 */       temp = temp + "<input type='hidden' value='" + getValeur() + "' name='" + getNom() + "' id='" + getNom() + "'>";
/*      */     } 
/* 1702 */     setHtml(temp);
/* 1703 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHtmlTableauInsert(String htmlTableauInsert) {
/* 1711 */     this.htmlTableauInsert = htmlTableauInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTableauInsert(int i) throws Exception {
/* 1721 */     this.htmlTableauInsert = null;
/* 1722 */     makeHtmlInsertTableau(i);
/* 1723 */     if (this.htmlTableauInsert == null || this.htmlTableauInsert.compareToIgnoreCase("") == 0) {
/* 1724 */       this.htmlTableauInsert = getHtmlTableau(i);
/*      */     }
/* 1726 */     return this.htmlTableauInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1733 */     this.visible = visible;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setVisible(Champ[] tChamp, boolean visible) {
/* 1741 */     for (Champ c : tChamp) {
/* 1742 */       c.setVisible(visible);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getVisible() {
/* 1749 */     return this.visible;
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
/*      */   public void setAutocomplete(String affiche, String valeur, ClassMAPTable classMapTable, UserEJB u, Connection c) throws Exception {
/* 1762 */     int indice = 0;
/*      */     try {
/* 1764 */       if (c == null) {
/* 1765 */         c = (new UtilDB()).GetConn();
/* 1766 */         indice = 1;
/*      */       } 
/* 1768 */       this.autoComplete = true;
/* 1769 */       Object[] liste = CGenUtil.rechercher(classMapTable, null, null, c, "");
/* 1770 */       Class<?> clazz = Class.forName(classMapTable.getClassName());
/* 1771 */       StringBuilder sbA = new StringBuilder();
/* 1772 */       sbA = new StringBuilder();
/* 1773 */       sbA.append("get")
/* 1774 */         .append(affiche.substring(0, 1).toUpperCase())
/* 1775 */         .append(affiche.substring(1));
/* 1776 */       String getterAffiche = sbA.toString();
/* 1777 */       StringBuilder sbV = new StringBuilder();
/* 1778 */       sbV = new StringBuilder();
/* 1779 */       sbV.append("get")
/* 1780 */         .append(valeur.substring(0, 1).toUpperCase())
/* 1781 */         .append(valeur.substring(1));
/* 1782 */       String getterValeur = sbV.toString();
/* 1783 */       String jsons = "[{";
/* 1784 */       for (int i = 0; i < liste.length; i++) {
/* 1785 */         Method getter = clazz.getMethod(getterAffiche, new Class[0]);
/* 1786 */         Method getter2 = clazz.getMethod(getterValeur, new Class[0]);
/* 1787 */         jsons = jsons + "value : '" + getter.invoke(liste[i], new Object[0]) + "',";
/* 1788 */         jsons = jsons + "label:'" + getter.invoke(liste[i], new Object[0]) + "',";
/* 1789 */         jsons = jsons + "id:'" + getter2.invoke(liste[i], new Object[0]) + "'";
/* 1790 */         if (i < liste.length - 1) {
/* 1791 */           jsons = jsons + "},{ ";
/*      */         }
/*      */       } 
/* 1794 */       jsons = jsons + "}]";
/* 1795 */       u.getMapAutoComplete().put(getNom(), jsons);
/* 1796 */       System.out.println(jsons);
/* 1797 */       System.out.println(isAutoComplete());
/* 1798 */       if (indice == 1) c.commit(); 
/* 1799 */     } catch (Exception ex) {
/* 1800 */       ex.printStackTrace();
/* 1801 */       throw ex;
/*      */     } finally {
/* 1803 */       if (indice == 1 && c != null) c.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAutoComplete() {
/* 1813 */     return this.autoComplete;
/*      */   }
/*      */   
/*      */   public void setAutoComplete(boolean autoComplete) {
/* 1817 */     this.autoComplete = autoComplete;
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
/*      */   public String getChampReturn(int indexe) throws Exception {
/* 1829 */     String champ = "";
/* 1830 */     String[] tchampReturn = Utilitaire.split(this.champReturn, ";");
/* 1831 */     for (int i = 0; i < tchampReturn.length; i++) {
/* 1832 */       String[] champRet = tchampReturn[i].split("_");
/* 1833 */       if (champRet.length > 1 && Utilitaire.checkNumber(champRet[1])) {
/* 1834 */         champ = champ + tchampReturn[i];
/*      */       } else {
/* 1836 */         champ = champ + tchampReturn[i] + "_" + indexe;
/*      */       } 
/* 1838 */       if (i != tchampReturn.length - 1)
/* 1839 */         champ = champ + ";"; 
/*      */     } 
/* 1841 */     return champ;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTableau(int indice) throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTableauInsert(int i, String valeur) throws Exception {
/* 1858 */     this.htmlTableauInsert = null;
/* 1859 */     makeHtmlInsertTableau(i, valeur);
/* 1860 */     if (this.htmlTableauInsert == null || this.htmlTableauInsert.compareToIgnoreCase("") == 0) {
/* 1861 */       this.htmlTableauInsert = getHtmlTableau(i, valeur);
/*      */     }
/* 1863 */     return this.htmlTableauInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTableau(int indice, String valeur) throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTableau(int i, String valeur) throws Exception {
/* 1877 */     makeHtmlTableau(i, valeur);
/* 1878 */     return this.htmlTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTableau(int i, String valeur) throws Exception {
/* 1888 */     String temp = "";
/* 1889 */     setValeur(valeur);
/* 1890 */     if (this.type.compareTo(ConstanteAffichage.textarea) == 0) {
/* 1891 */       temp = "<textarea name='" + getNom() + "_" + i + "' class='" + getCss() + "' id='" + getNom() + "_" + i + "' style='resize: none;'>" + getValeur() + "</textarea>";
/* 1892 */     } else if (this.typeData.compareTo(ConstanteAffichage.typeDaty) == 0) {
/* 1893 */       if (getIsDateHeure()) {
/* 1894 */         temp = "<input name=" + getNom() + "_" + i + " type='datetime-local' class='" + getCss() + "'  id=" + getNom() + "_" + i + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */       } else {
/* 1896 */         temp = "<input name=" + getNom() + "_" + i + " type=" + getType() + " class='" + getCss() + " datepicker'  id=" + getNom() + "_" + i + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */       }
/*      */     
/*      */     }
/* 1900 */     else if (!isPhoto()) {
/* 1901 */       temp = "<input name=" + getNom() + "_" + i + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + "_" + i + " value='" + getValeur() + "' " + getAutre() + ">";
/*      */     } else {
/*      */       
/* 1904 */       temp = "<input name=" + getNom() + "_" + i + " type=\"file\" class=" + getCss() + " id=" + getNom() + "_" + i + " " + getAutre() + " data-text=\"SÃ©lectionnez votre fichier\">";
/* 1905 */       if (!getValeur().isEmpty()) {
/* 1906 */         temp = temp + "<input type=\"hidden\" value=\"" + getValeur() + "\" name=\"" + getNom() + "_" + i + "2\">";
/*      */       }
/*      */     } 
/* 1909 */     setHtmlTableau(temp);
/*      */   }
/*      */   public void setPageAppelIndice(String pageAppel, int i) {
/* 1912 */     this.pageAppel = pageAppel;
/* 1913 */     String[] tGetNom = getNom().split("_");
/* 1914 */     if (tGetNom.length > 0) {
/* 1915 */       this.champReturn = getNom() + ";" + tGetNom[0] + "libelle_" + tGetNom[1];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutocomplete(String affiche, String valeur, String nomTable, String aWhere) throws Exception {
/* 1926 */     this.ac_affiche = affiche;
/* 1927 */     this.ac_valeur = valeur;
/* 1928 */     this.ac_nomTable = nomTable;
/* 1929 */     this.autocomplete = true;
/* 1930 */     this.ac_aWhere = aWhere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void transformToStringAc() {
/* 1937 */     String jsons = "";
/* 1938 */     if (getTab_ac() != null && (getTab_ac()).length > 0) {
/* 1939 */       jsons = jsons + "[";
/* 1940 */       for (int i = 0; i < (getTab_ac()).length; i++) {
/* 1941 */         if (getTab_ac()[i].getAffiche() != null) {
/* 1942 */           jsons = jsons + "\"" + getTab_ac()[i].getAffiche().toString().replace("'", " ").replace("\"", " ") + " :: " + getTab_ac()[i].getValeur().toString().replace("'", " ").replace("\"", " ") + "\"";
/*      */ 
/*      */           
/* 1945 */           if (i < (getTab_ac()).length - 1) {
/* 1946 */             jsons = jsons + ", ";
/*      */           }
/*      */         } 
/*      */       } 
/* 1950 */       jsons = jsons + "]";
/*      */       
/* 1952 */       setValeur_ac(jsons);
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
/*      */   public static void setPageAppel(Champ[] tChamp, String pageAppel, String champReturn, boolean isautocomplete) throws Exception {
/* 1968 */     for (Champ c : tChamp) {
/*      */       
/* 1970 */       c.pageAppel = pageAppel;
/* 1971 */       c.champReturn = champReturn;
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getAutocompleteDynamiqueJs() {
/* 1976 */     if (isAutocompleteDynamique()) {
/* 1977 */       String nomlib = getNom() + "libelle";
/* 1978 */       String nomlibNext = Utilitaire.incrementLastNumber(getNom()) + "libelle";
/* 1979 */       String nom = getNom();
/* 1980 */       String acAffiche = getAutocompleteDisplayColumn();
/* 1981 */       String acValeur = getAc_valeur();
/* 1982 */       String apresW = getAc_aWhere();
/*      */       
/* 1984 */       String[] maps = getChampRetourMapping().split(";");
/* 1985 */       String rep = "if (!document.getElementById('moteur-autocomplete-style')) {\n    const style = document.createElement('style');\n    style.id = 'moteur-autocomplete-style';\n    style.textContent = `\n      .ui-autocomplete {\n        max-height: 25em !important;\n        overflow-y: auto !important;\n        overflow-x: hidden !important;\n        z-index: 999999 !important;\n      }\n    `;\n    document.head.appendChild(style);\n  }\n$(function() {\n    var autocompleteTriggered = false;\n    $(\"#" + nomlib + "\").autocomplete({\n        source: function(request, response) {\n            if (autocompleteTriggered) {\n";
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
/* 2015 */       if (!isPropre() && !isRecherchePrecis()) rep = rep + " fetchAutocomplete(request, response, \"" + acAffiche + "\", \"" + acValeur + "\", \"" + acAffiche + "\", \"" + getAc_nomTable() + "\", \"" + getAc_classeMapping() + "\", \"" + isUseMotCle() + "\", \"" + getChampRetour() + "\", \"" + apresW + "\");\n            }\n"; 
/* 2016 */       if (isPropre() && !isRecherchePrecis()) rep = rep + " fetchAutocomplete(request, response, \"" + acAffiche + "\", \"" + acValeur + "\", \"" + acAffiche + "\", \"" + getAc_nomTable() + "\", \"" + getAc_classeMapping() + "\", \"" + isUseMotCle() + "\", \"" + getChampRetour() + "\", \"" + apresW + "\", \"" + isPropre() + "\");\n            }\n"; 
/* 2017 */       if (isRecherchePrecis()) rep = rep + " fetchAutocomplete(request, response, \"" + acAffiche + "\", \"" + acValeur + "\", \"" + acAffiche + "\", \"" + getAc_nomTable() + "\", \"" + getAc_classeMapping() + "\", \"" + isUseMotCle() + "\", \"" + getChampRetour() + "\", \"" + apresW + "\", \"" + isPropre() + "\", \"" + isRecherchePrecis() + "\");\n            }\n";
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
/* 2067 */       rep = rep + "        },\n        open: function() {\n             var wrapper = $(this).closest('.d-flex.input-with-addons');\n             var width = wrapper.length ? wrapper.outerWidth() : $(this).outerWidth();\n             $(this).autocomplete('widget').width(width);\n        },\n        select: function(event, ui) {\n            $(\"#" + nomlib + "\").val(ui.item.label);\n            $(\"#" + nom + "\").val(ui.item.value);\n            var champsDependant = [" + (String)Arrays.<String>asList(this.champRetourMapping.split(";")).stream().map(v -> "'" + v + "'").collect(Collectors.joining(",")) + "            ];\n            if (ui.item.retour) {\n                var valeurs = ui.item.retour.split(';');\n                for (let i = 0; i < champsDependant.length; i++) {\n                    var champId = champsDependant[i];\n                    if ($('#' + champId).length) {\n                        $('#' + champId).val(valeurs[i]);\n                    }\n                }\n            }\n            setTimeout(function(){\n                $(\"#" + nom + "\").trigger('change');\n            }, 100);\n            autocompleteTriggered = false;\n            $(\"#" + nomlibNext + "\").focus();\n            return false;\n        }\n    }).autocomplete('disable');\n    $(\"#" + nomlib + "\").keydown(function(event) {\n        if (event.key === 'Tab') {\n            event.preventDefault();\n            var cursorPos = this.selectionStart;\n            autocompleteTriggered = true;\n            $(this).autocomplete('enable').autocomplete('search', $(this).val());\n            var el = this;\n            el.focus();\n            el.setSelectionRange(cursorPos, cursorPos);\n        }\n    });\n    $(\"#" + nomlib + "\").on('input', function() {\n        $(\"#" + nom + "\").val('');\n        autocompleteTriggered = false;\n        $(this).autocomplete('disable');\n    });\n    $(\"#" + getNom() + "searchBtn\").click(function() {\n        autocompleteTriggered = true;\n        $(\"#" + nomlib + "\").autocomplete('enable').autocomplete('search', $(\"#" + nomlib + "\").val());\n    });\n});\n";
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
/* 2081 */       return rep;
/*      */     } 
/* 2083 */     return "";
/*      */   }
/*      */ 
/*      */   
/*      */   public static String toEditor(String[] ids) {
/* 2088 */     StringBuilder script = new StringBuilder();
/* 2089 */     script.append("<script>\n");
/* 2090 */     for (String id : ids) {
/* 2091 */       script.append("makeRichEditor(\"").append(id).append("\");\n");
/*      */     }
/* 2093 */     script.append("</script>\n");
/* 2094 */     return script.toString();
/*      */   }
/*      */   
/*      */   public static String toEditorFull(String[] ids) {
/* 2098 */     StringBuilder script = new StringBuilder();
/* 2099 */     script.append("<script>\n");
/*      */ 
/*      */     
/* 2102 */     script.append("function makeRichEditor(id) {\n")
/* 2103 */       .append("    const original = document.getElementById(id);\n")
/* 2104 */       .append("    if (!original) return;\n")
/* 2105 */       .append("    if (original.contentEditable === 'true') return;\n")
/* 2106 */       .append("    const initialValue = original.value || '';\n")
/* 2107 */       .append("    if (!document.getElementById('rich-editor-style')) {\n")
/* 2108 */       .append("        const link = document.createElement('link');\n")
/* 2109 */       .append("        link.rel = 'stylesheet';\n")
/* 2110 */       .append("        link.href = 'https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css';\n")
/* 2111 */       .append("        document.head.appendChild(link);\n")
/* 2112 */       .append("        const style = document.createElement('style');\n")
/* 2113 */       .append("        style.id = 'rich-editor-style';\n")
/* 2114 */       .append("        style.textContent = `\n")
/* 2115 */       .append("            .toolbar { background:#f8f8f8; padding:5px; border:1px solid #ccc; display:flex; flex-wrap:wrap; gap:5px; align-items:center; margin-bottom:5px;border-radius:4px; }\n")
/* 2116 */       .append("            .toolbar button, .toolbar select { padding:5px 8px; border:1px solid #aaa; border-radius:5px; background:white; cursor:pointer; }\n")
/* 2117 */       .append("            .toolbar button:hover { background:#eee; }\n")
/* 2118 */       .append("            .color-palette { display:flex; gap:3px; margin-left:5px; }\n")
/* 2119 */       .append("            .color { width:18px; height:18px; border:1px solid #ccc; border-radius:3px; cursor:pointer; }\n")
/* 2120 */       .append("            .color:hover { border:2px solid #000; }\n")
/* 2121 */       .append("            .rich-editor { min-height:72px; border:1px solid #ccc; padding:8px; margin-top:5px; outline:none; overflow:auto; resize:both;border-radius:4px; }\n")
/* 2122 */       .append("            .rich-editor:empty:before { content:attr(data-placeholder); color:#888; }\n")
/* 2123 */       .append("            .rich-editor-wrapper { display:block; min-width:291px;width:100%;}\n")
/* 2124 */       .append("            .rich-editor table { border-collapse:collapse; margin:5px 0; }\n")
/* 2125 */       .append("            .rich-editor td, .rich-editor th { border:1px solid #999; padding:5px; }\n")
/* 2126 */       .append("        `;\n")
/* 2127 */       .append("        document.head.appendChild(style);\n")
/* 2128 */       .append("    }\n")
/* 2129 */       .append("    const wrapper = document.createElement('div');\n")
/* 2130 */       .append("    wrapper.className = 'rich-editor-wrapper';\n")
/* 2131 */       .append("    const toolbar = document.createElement('div');\n")
/* 2132 */       .append("    toolbar.className = 'toolbar';\n")
/* 2133 */       .append("    toolbar.innerHTML = `\n")
/* 2134 */       .append("        <button type='button' onclick=\"exec('bold')\" title='Gras'><i class='fas fa-bold'></i></button>\n")
/* 2135 */       .append("        <button type='button' onclick=\"exec('italic')\" title='Italique'><i class='fas fa-italic'></i></button>\n")
/* 2136 */       .append("        <button type='button' onclick=\"exec('underline')\" title='SoulignÃ©'><i class='fas fa-underline'></i></button>\n")
/* 2137 */       .append("        <button type='button' onclick=\"exec('insertUnorderedList')\" title='Liste Ã  puces'><i class='fas fa-list-ul'></i></button>\n")
/* 2138 */       .append("        <button type='button' onclick=\"exec('insertOrderedList')\" title='Liste numÃ©rotÃ©e'><i class='fas fa-list-ol'></i></button>\n")
/* 2139 */       .append("        <button type='button' onclick=\"indent()\" title='Indenter'><i class='fas fa-indent'></i></button>\n")
/* 2140 */       .append("        <button type='button' onclick=\"outdent()\" title='DÃ©sindenter'><i class='fas fa-outdent'></i></button>\n")
/* 2141 */       .append("        <button type='button' onclick=\"insertTable()\" title='InsÃ©rer tableau'><i class='fas fa-table'></i></button>\n")
/* 2142 */       .append("        <div class='color-palette'>\n")
/* 2143 */       .append("            <i class='fas fa-palette' style='margin-right:5px;color:#666;'></i>\n")
/* 2144 */       .append("            <div class='color' style='background:#000000' onclick=\"applyColor('#000000')\" title='Noir'></div>\n")
/* 2145 */       .append("            <div class='color' style='background:#ff0000' onclick=\"applyColor('#ff0000')\" title='Rouge'></div>\n")
/* 2146 */       .append("            <div class='color' style='background:#00aa00' onclick=\"applyColor('#00aa00')\" title='Vert'></div>\n")
/* 2147 */       .append("            <div class='color' style='background:#0000ff' onclick=\"applyColor('#0000ff')\" title='Bleu'></div>\n")
/* 2148 */       .append("            <div class='color' style='background:#ffa500' onclick=\"applyColor('#ffa500')\" title='Orange'></div>\n")
/* 2149 */       .append("            <div class='color' style='background:#800080' onclick=\"applyColor('#800080')\" title='Violet'></div>\n")
/* 2150 */       .append("        </div>\n")
/* 2151 */       .append("        <select onchange=\"exec('fontSize', this.value)\">\n")
/* 2152 */       .append("            <option value='2'>Texte</option>\n")
/* 2153 */       .append("            <option value='3' selected>Moyen</option>\n")
/* 2154 */       .append("            <option value='5'>Grand</option>\n")
/* 2155 */       .append("        </select>\n")
/* 2156 */       .append("    `;\n")
/* 2157 */       .append("    const editor = document.createElement('div');\n")
/* 2158 */       .append("    editor.className = 'rich-editor';\n")
/* 2159 */       .append("    editor.contentEditable = true;\n")
/* 2160 */       .append("    editor.id = id + '_editor';\n")
/* 2161 */       .append("    editor.dataset.placeholder = '';\n")
/* 2162 */       .append("    editor.innerHTML = initialValue;\n")
/* 2163 */       .append("    const hidden = original;\n")
/* 2164 */       .append("    hidden.style.display = 'none';\n")
/* 2165 */       .append("    hidden.parentNode.insertBefore(wrapper, hidden);\n")
/* 2166 */       .append("    wrapper.appendChild(toolbar);\n")
/* 2167 */       .append("    wrapper.appendChild(editor);\n")
/*      */ 
/*      */       
/* 2170 */       .append("    function syncHidden() {\n")
/* 2171 */       .append("        hidden.value = editor.innerHTML;\n")
/* 2172 */       .append("        if (hidden.oninput && typeof hidden.oninput === 'function') {\n")
/* 2173 */       .append("            hidden.oninput();\n")
/* 2174 */       .append("        }\n")
/* 2175 */       .append("        const event = new Event('input', { bubbles: true });\n")
/* 2176 */       .append("        hidden.dispatchEvent(event);\n")
/* 2177 */       .append("    }\n")
/* 2178 */       .append("    editor.addEventListener('input', syncHidden);\n")
/* 2179 */       .append("    editor.addEventListener('DOMSubtreeModified', syncHidden);\n")
/* 2180 */       .append("    const form = editor.closest('form');\n")
/* 2181 */       .append("    if (form) form.addEventListener('submit', syncHidden);\n")
/*      */ 
/*      */       
/* 2184 */       .append("    editor.addEventListener('keydown', function(e) {\n")
/* 2185 */       .append("        if (e.key === 'Enter') {\n")
/* 2186 */       .append("            const sel = window.getSelection();\n")
/* 2187 */       .append("            if (!sel.rangeCount) return;\n")
/* 2188 */       .append("            const range = sel.getRangeAt(0);\n")
/* 2189 */       .append("            let listItem = range.startContainer;\n")
/* 2190 */       .append("            while (listItem && listItem !== editor) {\n")
/* 2191 */       .append("                if (listItem.nodeName === 'LI') break;\n")
/* 2192 */       .append("                listItem = listItem.parentNode;\n")
/* 2193 */       .append("            }\n")
/* 2194 */       .append("            if (listItem && listItem.nodeName === 'LI') {\n")
/* 2195 */       .append("                e.preventDefault();\n")
/* 2196 */       .append("                const isEmpty = listItem.textContent.trim() === '';\n")
/* 2197 */       .append("                if (isEmpty) {\n")
/* 2198 */       .append("                    const parentList = listItem.parentNode;\n")
/* 2199 */       .append("                    const grandParentLi = parentList.parentNode;\n")
/* 2200 */       .append("                    if (grandParentLi && grandParentLi.nodeName === 'LI') {\n")
/* 2201 */       .append("                        const newLi = document.createElement('li');\n")
/* 2202 */       .append("                        newLi.innerHTML = '<br>';\n")
/* 2203 */       .append("                        grandParentLi.parentNode.insertBefore(newLi, grandParentLi.nextSibling);\n")
/* 2204 */       .append("                        listItem.remove();\n")
/* 2205 */       .append("                        range.setStart(newLi, 0);\n")
/* 2206 */       .append("                        range.collapse(true);\n")
/* 2207 */       .append("                        sel.removeAllRanges();\n")
/* 2208 */       .append("                        sel.addRange(range);\n")
/* 2209 */       .append("                    } else {\n")
/* 2210 */       .append("                        document.execCommand('outdent');\n")
/* 2211 */       .append("                        const br = document.createElement('br');\n")
/* 2212 */       .append("                        range.insertNode(br);\n")
/* 2213 */       .append("                        range.setStartAfter(br);\n")
/* 2214 */       .append("                        range.collapse(true);\n")
/* 2215 */       .append("                        sel.removeAllRanges();\n")
/* 2216 */       .append("                        sel.addRange(range);\n")
/* 2217 */       .append("                    }\n")
/* 2218 */       .append("                } else {\n")
/* 2219 */       .append("                    const newLi = document.createElement('li');\n")
/* 2220 */       .append("                    newLi.innerHTML = '<br>';\n")
/* 2221 */       .append("                    const nestedList = listItem.querySelector('ul, ol');\n")
/* 2222 */       .append("                    if (nestedList) {\n")
/* 2223 */       .append("                        nestedList.insertBefore(newLi, nestedList.firstChild);\n")
/* 2224 */       .append("                    } else {\n")
/* 2225 */       .append("                        listItem.parentNode.insertBefore(newLi, listItem.nextSibling);\n")
/* 2226 */       .append("                    }\n")
/* 2227 */       .append("                    range.setStart(newLi, 0);\n")
/* 2228 */       .append("                    range.collapse(true);\n")
/* 2229 */       .append("                    sel.removeAllRanges();\n")
/* 2230 */       .append("                    sel.addRange(range);\n")
/* 2231 */       .append("                }\n")
/* 2232 */       .append("            } else {\n")
/* 2233 */       .append("                e.preventDefault();\n")
/* 2234 */       .append("                const br = document.createElement('br');\n")
/* 2235 */       .append("                range.insertNode(br);\n")
/* 2236 */       .append("                range.setStartAfter(br);\n")
/* 2237 */       .append("                range.setEndAfter(br);\n")
/* 2238 */       .append("                sel.removeAllRanges();\n")
/* 2239 */       .append("                sel.addRange(range);\n")
/* 2240 */       .append("            }\n")
/* 2241 */       .append("        }\n")
/* 2242 */       .append("        if (e.key === 'Tab') {\n")
/* 2243 */       .append("            e.preventDefault();\n")
/* 2244 */       .append("            if(e.shiftKey) outdent(); else indent();\n")
/* 2245 */       .append("        }\n")
/* 2246 */       .append("    });\n")
/*      */ 
/*      */       
/* 2249 */       .append("    window.applyColor = function(color) {\n")
/* 2250 */       .append("        try { document.execCommand('styleWithCSS', false, true); } catch(e){}\n")
/* 2251 */       .append("        const sel = window.getSelection();\n")
/* 2252 */       .append("        if (sel.rangeCount && sel.getRangeAt) {\n")
/* 2253 */       .append("            sel.removeAllRanges();\n")
/* 2254 */       .append("            sel.addRange(sel.getRangeAt(0));\n")
/* 2255 */       .append("        }\n")
/* 2256 */       .append("        editor.focus();\n")
/* 2257 */       .append("        document.execCommand('foreColor', false, color);\n")
/* 2258 */       .append("    };\n")
/* 2259 */       .append("}\n\n")
/*      */ 
/*      */       
/* 2262 */       .append("function exec(cmd, value=null){ document.execCommand(cmd,false,value); }\n")
/* 2263 */       .append("function indent(){ document.execCommand('indent'); }\n")
/* 2264 */       .append("function outdent(){ document.execCommand('outdent'); }\n")
/* 2265 */       .append("function insertTable(rows=2,cols=2){\n")
/* 2266 */       .append("    let table='<table>'; for(let r=0;r<rows;r++){ table+='<tr>'; for(let c=0;c<cols;c++) table+='<td> </td>'; table+='</tr>'; } table+='</table>';\n")
/* 2267 */       .append("    document.execCommand('insertHTML', false, table);\n")
/* 2268 */       .append("}\n");
/*      */ 
/*      */     
/* 2271 */     for (String id : ids) {
/* 2272 */       script.append("makeRichEditor('").append(id).append("');\n");
/*      */     }
/*      */     
/* 2275 */     script.append("</script>\n");
/* 2276 */     return script.toString();
/*      */   }
/*      */   
/*      */   public static String richEditorScript(String[] ids) {
/* 2280 */     if (ids == null || ids.length == 0) return "";
/*      */     
/* 2282 */     StringBuilder sb = new StringBuilder();
/* 2283 */     sb.append("<script>\n");
/*      */     
/* 2285 */     sb.append("function exec(cmd, value=null){ document.execCommand(cmd,false,value); }\n");
/* 2286 */     sb.append("function indent(){ document.execCommand('indent'); }\n");
/* 2287 */     sb.append("function outdent(){ document.execCommand('outdent'); }\n");
/* 2288 */     sb.append("function insertTable(rows=2,cols=2){\n")
/* 2289 */       .append("  let table='<table style=\"border-collapse:collapse;width:100%\">';\n")
/* 2290 */       .append("  for(let r=0;r<rows;r++){ table+='<tr>'; for(let c=0;c<cols;c++) table+='<td style=\"border:1px solid #999;padding:5px;\"> </td>'; table+='</tr>'; }\n")
/* 2291 */       .append("  table+='</table>'; document.execCommand('insertHTML', false, table);\n")
/* 2292 */       .append("}\n");
/*      */     
/* 2294 */     sb.append("window.savedSelection=null;\n");
/* 2295 */     sb.append("window.saveSelection=function(){\n")
/* 2296 */       .append("  const sel=window.getSelection();\n")
/* 2297 */       .append("  if(sel.rangeCount>0){\n")
/* 2298 */       .append("    window.savedSelection=sel.getRangeAt(0);\n")
/* 2299 */       .append("  }\n")
/* 2300 */       .append("};\n");
/*      */     
/* 2302 */     sb.append("window.restoreSelection=function(){\n")
/* 2303 */       .append("  const sel=window.getSelection();\n")
/* 2304 */       .append("  if(window.savedSelection){\n")
/* 2305 */       .append("    sel.removeAllRanges();\n")
/* 2306 */       .append("    sel.addRange(window.savedSelection);\n")
/* 2307 */       .append("  }\n")
/* 2308 */       .append("};\n");
/*      */     
/* 2310 */     sb.append("window.applyColor=function(color){\n")
/* 2311 */       .append("  window.restoreSelection();\n")
/* 2312 */       .append("  try{ document.execCommand('styleWithCSS', false, true); }catch(e){}\n")
/* 2313 */       .append("  document.execCommand('foreColor', false, color);\n")
/* 2314 */       .append("};\n");
/*      */ 
/*      */     
/* 2317 */     sb.append("function findNextFocusableElement(currentElement){\n")
/* 2318 */       .append("  const focusableSelector='input:not([disabled]):not([type=\"hidden\"]),select:not([disabled]),textarea:not([disabled]),button:not([disabled]),[tabindex]:not([tabindex=\"-1\"]):not([disabled]),[contenteditable=true]';\n")
/* 2319 */       .append("  const focusableElements=Array.from(document.querySelectorAll(focusableSelector));\n")
/* 2320 */       .append("  const currentIndex=focusableElements.indexOf(currentElement);\n")
/* 2321 */       .append("  return focusableElements[currentIndex+1]||null;\n")
/* 2322 */       .append("}\n");
/*      */ 
/*      */     
/* 2325 */     sb.append("function handleListEnter(editor){\n")
/* 2326 */       .append("  const sel=window.getSelection();\n")
/* 2327 */       .append("  if(!sel.rangeCount) return false;\n")
/* 2328 */       .append("  const range=sel.getRangeAt(0);\n")
/* 2329 */       .append("  let currentElement=range.startContainer;\n")
/* 2330 */       .append("  if(currentElement.nodeType===Node.TEXT_NODE) currentElement=currentElement.parentNode;\n")
/* 2331 */       .append("  let listItem=currentElement;\n")
/* 2332 */       .append("  while(listItem && listItem!==editor){\n")
/* 2333 */       .append("    if(listItem.nodeName==='LI') break;\n")
/* 2334 */       .append("    listItem=listItem.parentNode;\n")
/* 2335 */       .append("  }\n")
/* 2336 */       .append("  if(!listItem || listItem.nodeName!=='LI') return false;\n")
/* 2337 */       .append("  const parentList=listItem.parentNode;\n")
/* 2338 */       .append("  const isOrderedList=parentList.nodeName==='OL';\n")
/* 2339 */       .append("  const isEmpty=listItem.textContent.trim()==='';\n")
/* 2340 */       .append("  if(isEmpty){\n")
/* 2341 */       .append("    document.execCommand('outdent');\n")
/* 2342 */       .append("    const br=document.createElement('br');\n")
/* 2343 */       .append("    range.insertNode(br);\n")
/* 2344 */       .append("    range.setStartAfter(br);\n")
/* 2345 */       .append("    range.collapse(true);\n")
/* 2346 */       .append("    sel.removeAllRanges();\n")
/* 2347 */       .append("    sel.addRange(range);\n")
/* 2348 */       .append("  } else {\n")
/* 2349 */       .append("    const newLi=document.createElement('li');\n")
/* 2350 */       .append("    newLi.innerHTML='<br>';\n")
/* 2351 */       .append("    listItem.parentNode.insertBefore(newLi,listItem.nextSibling);\n")
/* 2352 */       .append("    range.setStart(newLi,0);\n")
/* 2353 */       .append("    range.collapse(true);\n")
/* 2354 */       .append("    sel.removeAllRanges();\n")
/* 2355 */       .append("    sel.addRange(range);\n")
/* 2356 */       .append("  }\n")
/* 2357 */       .append("  return true;\n")
/* 2358 */       .append("}\n");
/*      */     
/* 2360 */     sb.append("function makeRichEditor(hiddenId){\n")
/* 2361 */       .append(" const hidden=document.getElementById(hiddenId);\n")
/* 2362 */       .append(" if(!hidden) return;\n")
/* 2363 */       .append(" const editorId=hiddenId+'_editor'; if(document.getElementById(editorId)) return;\n")
/*      */       
/* 2365 */       .append(" if(!document.getElementById('rich-editor-style')){\n")
/* 2366 */       .append("  const link=document.createElement('link'); link.rel='stylesheet'; link.href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'; document.head.appendChild(link);\n")
/* 2367 */       .append("  const style=document.createElement('style'); style.id='rich-editor-style'; style.textContent=`\n")
/* 2368 */       .append("  .toolbar{background:#f8f8f8;padding:5px;border:1px solid #ccc;display:flex;flex-wrap:wrap;gap:5px;align-items:center;margin-bottom:5px;}\n")
/* 2369 */       .append("  .toolbar button,.toolbar select{padding:5px 8px;border:1px solid #aaa;border-radius:5px;background:white;cursor:pointer;}\n")
/* 2370 */       .append("  .toolbar button:hover{background:#eee;}\n")
/* 2371 */       .append("  .color-palette{display:flex;gap:3px;margin-left:5px;align-items:center;}\n")
/* 2372 */       .append("  .color{width:18px;height:18px;border:1px solid #ccc;border-radius:3px;cursor:pointer;}\n")
/* 2373 */       .append("  .color:hover{border:2px solid #000;}\n")
/* 2374 */       .append("  .rich-editor{min-height:200px;border:1px solid #ccc;padding:8px;margin-top:5px;outline:none;overflow:auto;resize:vertical;background:white;}\n")
/* 2375 */       .append("  .rich-editor:empty:before{content:attr(data-placeholder);color:#888;}\n")
/* 2376 */       .append("  .rich-editor table{border-collapse:collapse;margin:5px 0;} .rich-editor td,.rich-editor th{border:1px solid #999;padding:5px;}`;\n")
/* 2377 */       .append("  document.head.appendChild(style);\n")
/* 2378 */       .append(" }\n")
/*      */       
/* 2380 */       .append(" const toolbar=document.createElement('div'); toolbar.className='toolbar';\n")
/* 2381 */       .append(" toolbar.innerHTML=`\n")
/* 2382 */       .append("  <button type='button' onclick=\"exec('bold')\" title='Gras'><i class='fas fa-bold'></i></button>\n")
/* 2383 */       .append("  <button type='button' onclick=\"exec('italic')\" title='Italique'><i class='fas fa-italic'></i></button>\n")
/* 2384 */       .append("  <button type='button' onclick=\"exec('underline')\" title='SoulignÃ©'><i class='fas fa-underline'></i></button>\n")
/* 2385 */       .append("  <button type='button' onclick=\"exec('insertUnorderedList')\" title='Liste Ã  puces'><i class='fas fa-list-ul'></i></button>\n")
/* 2386 */       .append("  <button type='button' onclick=\"exec('insertOrderedList')\" title='Liste numÃ©rotÃ©e'><i class='fas fa-list-ol'></i></button>\n")
/* 2387 */       .append("  <button type='button' onclick=\"indent()\" title='Indenter'><i class='fas fa-indent'></i></button>\n")
/* 2388 */       .append("  <button type='button' onclick=\"outdent()\" title='DÃ©sindenter'><i class='fas fa-outdent'></i></button>\n")
/* 2389 */       .append("  <button type='button' onclick=\"insertTable()\" title='InsÃ©rer tableau'><i class='fas fa-table'></i></button>\n")
/* 2390 */       .append("  <button type='button' onclick=\"exec('insertLineBreak')\" title='Aller Ã  la ligne'><i class='fas fa-level-down-alt'></i></button>\n")
/* 2391 */       .append("  <div class='color-palette'>\n")
/* 2392 */       .append("    <i class='fas fa-palette' style='margin-right:5px;color:#666;'></i>\n")
/* 2393 */       .append("    <div class='color' style='background:#000000' onclick=\"applyColor('#000000')\" title='Noir'></div>\n")
/* 2394 */       .append("    <div class='color' style='background:#ff0000' onclick=\"applyColor('#ff0000')\" title='Rouge'></div>\n")
/* 2395 */       .append("    <div class='color' style='background:#00aa00' onclick=\"applyColor('#00aa00')\" title='Vert'></div>\n")
/* 2396 */       .append("    <div class='color' style='background:#0000ff' onclick=\"applyColor('#0000ff')\" title='Bleu'></div>\n")
/* 2397 */       .append("    <div class='color' style='background:#ffa500' onclick=\"applyColor('#ffa500')\" title='Orange'></div>\n")
/* 2398 */       .append("    <div class='color' style='background:#800080' onclick=\"applyColor('#800080')\" title='Violet'></div>\n")
/* 2399 */       .append("  </div>\n")
/* 2400 */       .append("  <select onchange=\"exec('fontSize', this.value)\">\n")
/* 2401 */       .append("    <option value='2'>Texte</option>\n")
/* 2402 */       .append("    <option value='3' selected>Moyen</option>\n")
/* 2403 */       .append("    <option value='5'>Grand</option>\n")
/* 2404 */       .append("  </select>`;\n")
/*      */       
/* 2406 */       .append(" const editor=document.createElement('div'); editor.className='rich-editor'; editor.contentEditable=true; editor.id=editorId; editor.dataset.placeholder=hidden.getAttribute('data-placeholder')||'Ecris ici...';\n")
/* 2407 */       .append(" editor.innerHTML=hidden.value||'';\n")
/*      */       
/* 2409 */       .append(" hidden.style.display='none'; hidden.parentNode.insertBefore(toolbar,hidden); hidden.parentNode.insertBefore(editor,hidden);\n")
/*      */       
/* 2411 */       .append(" function syncHidden(){ hidden.value=editor.innerHTML; hidden.dispatchEvent(new Event('input',{bubbles:true})); }\n")
/* 2412 */       .append(" editor.addEventListener('input',syncHidden);\n")
/* 2413 */       .append(" editor.addEventListener('DOMSubtreeModified',syncHidden);\n")
/*      */       
/* 2415 */       .append(" editor.addEventListener('mouseup',saveSelection);\n")
/* 2416 */       .append(" editor.addEventListener('keyup',saveSelection);\n")
/* 2417 */       .append(" editor.addEventListener('focus',saveSelection);\n")
/*      */ 
/*      */       
/* 2420 */       .append(" editor.addEventListener('keydown',function(e){\n")
/* 2421 */       .append("   if(e.key==='Enter'){\n")
/* 2422 */       .append("     e.preventDefault();\n")
/* 2423 */       .append("     if(!handleListEnter(editor)){\n")
/* 2424 */       .append("       document.execCommand('insertHTML',false,'<div><br></div>');\n")
/* 2425 */       .append("     }\n")
/* 2426 */       .append("   }\n")
/* 2427 */       .append("   else if(e.key==='Tab'){\n")
/* 2428 */       .append("     e.preventDefault();\n")
/* 2429 */       .append("     if(e.shiftKey){\n")
/* 2430 */       .append("       document.execCommand('outdent');\n")
/* 2431 */       .append("     } else {\n")
/* 2432 */       .append("       const nextElement=findNextFocusableElement(editor);\n")
/* 2433 */       .append("       if(nextElement){\n")
/* 2434 */       .append("         nextElement.focus();\n")
/* 2435 */       .append("       } else {\n")
/* 2436 */       .append("         document.execCommand('indent');\n")
/* 2437 */       .append("       }\n")
/* 2438 */       .append("     }\n")
/* 2439 */       .append("   }\n")
/* 2440 */       .append(" });\n")
/*      */       
/* 2442 */       .append(" editor.addEventListener('paste',function(e){ e.preventDefault(); const text=(e.clipboardData||window.clipboardData).getData('text/plain'); document.execCommand('insertText',false,text); });\n")
/*      */       
/* 2444 */       .append(" const form=editor.closest('form'); if(form) form.addEventListener('submit',syncHidden);\n")
/* 2445 */       .append("}\n");
/*      */     
/* 2447 */     sb.append("(function(){\n");
/* 2448 */     for (String id : ids) {
/* 2449 */       sb.append("  var initial=document.getElementById('initial_").append(id).append("');\n");
/* 2450 */       sb.append("  var hidden=document.getElementById('").append(id).append("');\n");
/* 2451 */       sb.append("  if(initial && hidden){ hidden.value=initial.innerHTML; }\n");
/* 2452 */       sb.append("  makeRichEditor('").append(id).append("');\n");
/*      */     } 
/* 2454 */     sb.append("})();\n");
/*      */     
/* 2456 */     sb.append("</script>\n");
/*      */     
/* 2458 */     return sb.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAutoCompleteDependanteValeur(String champDependante, String mapping, String nomTable, String ac_valeur, String filtre, String champRetour, String champRetourMapping) throws Exception {
/* 2463 */     setAutre("onBlur=\"dynamicAutocompleteDependantOne(this, '" + filtre + "', 'LIKE', '" + champDependante + "', 'null', '" + ac_valeur + "', 'null', '" + nomTable + "', '" + mapping + "', 'true', '" + champRetour + "', '" + champRetourMapping + "')\"");
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAutoCompleteDependante(String champDependante, String mapping, String nomTable, String ac_valeur, String filtre, String champRetour, String champRetourMapping, String aWhere) throws Exception {
/* 2468 */     setAutre("onBlur=\"dynamicAutocompleteDependantOne(this, '" + filtre + "', 'LIKE', '" + champDependante + "', 'null', '" + ac_valeur + "', 'null', '" + nomTable + "', '" + mapping + "', 'true', '" + champRetour + "', '" + champRetourMapping + "', '" + aWhere + "')\"");
/*      */   }
/*      */   
/*      */   public static void setAutoCompleteDependanteValeur(Champ[] tChamp, Champ[] champDependante, String mapping, String ac_valeur, String nomTable, String filtre, String champRetour, String champRetourMapping) throws Exception {
/* 2472 */     int i = 0;
/* 2473 */     for (Champ c : tChamp) {
/* 2474 */       c.setAutoCompleteDependanteValeur(champDependante[i].getNom(), mapping, nomTable, ac_valeur, filtre, champRetour, champRetourMapping);
/* 2475 */       i++;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void setAutoCompleteDependante(Champ[] tChamp, Champ[] champDependante, String mapping, String ac_valeur, String nomTable, String filtre, String champRetour, String champRetourMapping, String aWhere) throws Exception {
/* 2480 */     int i = 0;
/* 2481 */     for (Champ c : tChamp) {
/* 2482 */       c.setAutoCompleteDependante(champDependante[i].getNom(), mapping, ac_valeur, nomTable, filtre, champRetour, champRetourMapping, aWhere);
/* 2483 */       i++;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAutoCompleteDependante(String champDependante, String mapping, String nomTable, String filtre, String champRetour, String champRetourMapping) throws Exception {
/* 2489 */     setAutre("onBlur=\"dynamicAutocompleteDependantOne(this, '" + filtre + "', 'LIKE', '" + champDependante + "', 'null', 'id', 'null', '" + nomTable + "', '" + mapping + "', 'true', '" + champRetour + "', '" + champRetourMapping + "')\"");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutoCompleteDependante(String champDependante, String mapping, String nomTable, String filtre, String champRetour, String champRetourMapping, String aWhere) throws Exception {
/* 2495 */     setAutre("onBlur=\"dynamicAutocompleteDependantOne(this, '" + filtre + "', 'LIKE', '" + champDependante + "', 'null', 'id', 'null', '" + nomTable + "', '" + mapping + "', 'true', '" + champRetour + "', '" + champRetourMapping + "', '" + aWhere + "')\"");
/*      */   }
/*      */ 
/*      */   
/*      */   public static void setAutoCompleteDependante(Champ[] tChamp, Champ[] champDependante, String mapping, String nomTable, String filtre, String champRetour, String champRetourMapping) throws Exception {
/* 2500 */     int i = 0;
/* 2501 */     for (Champ c : tChamp) {
/* 2502 */       c.setAutoCompleteDependante(champDependante[i].getNom(), mapping, nomTable, filtre, champRetour, champRetourMapping);
/* 2503 */       i++;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void setAutoCompleteDependante(Champ[] tChamp, Champ[] champDependante, String mapping, String nomTable, String filtre, String champRetour, String champRetourMapping, String aWhere) throws Exception {
/* 2508 */     int i = 0;
/* 2509 */     for (Champ c : tChamp) {
/* 2510 */       c.setAutoCompleteDependante(champDependante[i].getNom(), mapping, nomTable, filtre, champRetour, champRetourMapping, aWhere);
/* 2511 */       i++;
/*      */     } 
/*      */   }
/*      */   
/*      */   public Champ() {}
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Champ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */