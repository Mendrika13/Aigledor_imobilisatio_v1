/*      */ package affichage;
/*      */ 
/*      */ import bean.AnalyseLien;
/*      */ import bean.CGenUtil;
/*      */ import bean.Champ;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ListeColonneTable;
/*      */ import com.google.gson.Gson;
/*      */ import constante.ConstanteAffichage;
/*      */ import java.net.URLEncoder;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.Set;
/*      */ import java.util.Vector;
/*      */ import javax.servlet.http.HttpServletRequest;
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
/*      */ public class Formulaire
/*      */ {
/*      */   private Champ[] listeChamp;
/*      */   private Champ[][] listeChampTableau;
/*      */   private String id;
/*   50 */   private int nbRangee = 2;
/*      */   private String html;
/*   52 */   private String tailleTableau = "100%"; private String htmlNew;
/*   53 */   private String cssTableau = "monographe";
/*      */   private String cssClass;
/*      */   private ClassMAPTable objet;
/*      */   private Champ[] crtFormu;
/*   57 */   private int nbIntervalle = 0; private String htmlTri;
/*      */   private String htmlButton;
/*      */   private String htmlInsert;
/*      */   private String htmlAutoComplete;
/*      */   private Champ[] champGroupe;
/*      */   private Champ[] champTableauAff;
/*      */   private String htmlGroupe;
/*      */   private String htmlTableauAff;
/*      */   private String htmlTableauAffNew;
/*      */   private String htmlTableauInsert;
/*   67 */   private int nbLigne = 0;
/*   68 */   String recapcheck = "";
/*   69 */   public String lang = "fr";
/*      */   boolean estFille = false;
/*   71 */   String[] colOrdre = null;
/*      */   private ClassMAPTable[] dataFille;
/*      */   private AnalyseLien[] liens;
/*      */   private String currentEtat;
/*      */   private String[] etatAff;
/*      */   private String[] etatVal;
/*      */   String classeFille;
/*      */   String pageActuelle;
/*      */   boolean checkAuto;
/*   80 */   int nbrCheck = 0;
/*   81 */   String checkBoxName = "ids";
/*      */   HttpServletRequest reqqq;
/*      */   boolean groupee = false;
/*      */   
/*      */   public boolean isGroupee() {
/*   86 */     return this.groupee;
/*      */   }
/*      */   
/*      */   public void setGroupee(boolean groupee) {
/*   90 */     this.groupee = groupee;
/*      */   }
/*      */   
/*      */   public HttpServletRequest getReqqq() {
/*   94 */     return this.reqqq;
/*      */   }
/*      */   
/*      */   public void setReqqq(HttpServletRequest reqqq) {
/*   98 */     this.reqqq = reqqq;
/*      */   }
/*      */   
/*  101 */   private String titre = "Saisie";
/*  102 */   int nbColonne = 2;
/*  103 */   int nbChemin = 0;
/*  104 */   HashMap<String, String> valeurs = new LinkedHashMap<>();
/*      */   
/*      */   private LinkedHashMap<String, String[]> rubrique;
/*      */   
/*  108 */   String anotherButton = "";
/*  109 */   private String htmlChampCacheSupplementaire = "";
/*      */   String[] ordre;
/*      */   private String apres;
/*      */   private String rajoutLien;
/*      */   
/*      */   public String getHtmlChampCacheSupplementaire() {
/*  115 */     return this.htmlChampCacheSupplementaire;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHtmlChampCacheSupplementaire(String htmlChampCacheSupplementaire) {
/*  122 */     this.htmlChampCacheSupplementaire = (htmlChampCacheSupplementaire == null) ? "" : htmlChampCacheSupplementaire;
/*      */   }
/*      */   
/*      */   public String getAnotherButton() {
/*  126 */     return this.anotherButton;
/*      */   }
/*      */   
/*      */   public void setAnotherButton(String anotherButton) {
/*  130 */     this.anotherButton = anotherButton;
/*      */   }
/*      */   
/*      */   public HashMap<String, String> getValeurs() {
/*  134 */     return this.valeurs;
/*      */   }
/*      */   
/*      */   public void setValeurs(HashMap<String, String> valeurs) {
/*  138 */     this.valeurs = (valeurs == null) ? new LinkedHashMap<>() : new LinkedHashMap<>(valeurs);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNomChampUnic(String libelle) {
/*  149 */     if (libelle == null) {
/*  150 */       return null;
/*      */     }
/*  152 */     String trouve = null;
/*  153 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/*  154 */       Champ c = getListeChamp()[i];
/*  155 */       if (c.getLibelleAfficheAnnotation() != null && c
/*  156 */         .getLibelleAfficheAnnotation().equals(libelle) && 
/*  157 */         !c.getValeur().equals("") && 
/*  158 */         !c.getValeur().equals("%") && c
/*  159 */         .getNom().compareToIgnoreCase("colonne") > 0 && 
/*  160 */         !c.getNom().equals("ordre")) {
/*  161 */         if (trouve != null) {
/*  162 */           return null;
/*      */         }
/*  164 */         trouve = c.getNom();
/*      */       } 
/*      */     } 
/*  167 */     return trouve;
/*      */   }
/*      */   
/*      */   public LinkedHashMap<String, String[]> getRubrique() {
/*  171 */     return this.rubrique;
/*      */   }
/*      */   
/*      */   public void setRubrique(LinkedHashMap<String, String[]> rubrique) {
/*  175 */     this.rubrique = rubrique;
/*      */   }
/*      */   
/*      */   public boolean isCheckAuto() {
/*  179 */     return this.checkAuto;
/*      */   }
/*      */   
/*      */   public void setCheckAuto(boolean checkAuto) {
/*  183 */     this.checkAuto = checkAuto;
/*      */   }
/*      */   
/*      */   public void setCheckAuto(boolean checkAuto, int nbrLigne) {
/*  187 */     this.checkAuto = checkAuto;
/*  188 */     setNbrCheck(nbrLigne);
/*      */   }
/*      */   
/*      */   public int getNbrCheck() {
/*  192 */     return this.nbrCheck;
/*      */   }
/*      */   
/*      */   public void setNbrCheck(int nbrCheck) {
/*  196 */     this.nbrCheck = nbrCheck;
/*      */   }
/*      */   
/*      */   public String getClasseFille() {
/*  200 */     return this.classeFille;
/*      */   }
/*      */   
/*      */   public void setClasseFille(String classeFille) {
/*  204 */     this.classeFille = classeFille;
/*      */   }
/*      */   
/*      */   public String getPageActuelle() {
/*  208 */     return this.pageActuelle;
/*      */   }
/*      */   
/*      */   public void setPageActuelle(String pageActuelle) {
/*  212 */     this.pageActuelle = pageActuelle;
/*      */   }
/*      */   
/*      */   public String getCheckBoxName() {
/*  216 */     return this.checkBoxName;
/*      */   }
/*      */   
/*      */   public void setCheckBoxName(String checkBoxName) {
/*  220 */     this.checkBoxName = checkBoxName;
/*      */   }
/*      */   
/*      */   public int getNbChemin() {
/*  224 */     return this.nbChemin;
/*      */   }
/*      */   
/*      */   public void setNbChemin(int nbChemin) {
/*  228 */     this.nbChemin = nbChemin;
/*      */   }
/*      */   
/*      */   public int getNbColonne() {
/*  232 */     return this.nbColonne;
/*      */   }
/*      */   
/*      */   public void setNbColonne(int nbColonne) {
/*  236 */     this.nbColonne = nbColonne;
/*      */   }
/*      */   
/*      */   public String getTitre() {
/*  240 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/*  244 */     this.titre = titre;
/*      */   }
/*      */   
/*      */   public String getCurrentEtat() {
/*  248 */     return this.currentEtat;
/*      */   }
/*      */   
/*      */   public void setCurrentEtat(String currentEtat) {
/*  252 */     this.currentEtat = currentEtat;
/*      */   }
/*      */   
/*      */   public String[] getEtatAff() {
/*  256 */     return this.etatAff;
/*      */   }
/*      */   
/*      */   public void setEtatAff(String[] etatAff) {
/*  260 */     this.etatAff = etatAff;
/*      */   }
/*      */   
/*      */   public String[] getEtatVal() {
/*  264 */     return this.etatVal;
/*      */   }
/*      */   
/*      */   public void setEtatVal(String[] etatVal) {
/*  268 */     this.etatVal = etatVal;
/*      */   }
/*      */   
/*      */   public AnalyseLien[] getLiens() {
/*  272 */     return this.liens;
/*      */   }
/*      */   
/*      */   public void setLiens(AnalyseLien[] liens) {
/*  276 */     this.liens = liens;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getDataFille() {
/*  285 */     return this.dataFille;
/*      */   }
/*      */   
/*      */   public void setDataFille(ClassMAPTable[] dataFille) {
/*  289 */     this.dataFille = dataFille;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColOrdre() {
/*  299 */     return this.colOrdre;
/*      */   }
/*      */   
/*      */   public void setColOrdre(String[] colOrdre) {
/*  303 */     this.colOrdre = colOrdre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEstFille() {
/*  311 */     return this.estFille;
/*      */   }
/*      */   
/*      */   public void setEstFille(boolean estFille) {
/*  315 */     this.estFille = estFille;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLang() {
/*  321 */     return this.lang;
/*      */   }
/*      */   
/*      */   public void setLang(String lang) {
/*  325 */     this.lang = lang;
/*      */   }
/*      */   
/*      */   public String[] getOrdre() {
/*  329 */     return this.ordre;
/*      */   }
/*      */   
/*      */   public String getHtmlNew() throws Exception {
/*  333 */     if (this.htmlNew == null || this.htmlNew.compareToIgnoreCase("") == 0) {
/*  334 */       makeHtmlNew();
/*      */     }
/*  336 */     return this.htmlNew + getHtmlChampCacheSupplementaire();
/*      */   }
/*      */   
/*      */   public void setHtmlNew(String htmlNew) {
/*  340 */     this.htmlNew = htmlNew;
/*      */   }
/*      */   
/*      */   public String getHtmlTableauAffNew() {
/*  344 */     return this.htmlTableauAffNew;
/*      */   }
/*      */   
/*      */   public void setHtmlTableauAffNew(String htmlTableauAffNew) {
/*  348 */     this.htmlTableauAffNew = htmlTableauAffNew;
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
/*      */   public ListeChamp getChampMulitple(String nom) throws Exception {
/*  360 */     List<Champ> lc = new ArrayList<>();
/*  361 */     for (Champ ch : getListeChamp()) {
/*      */       
/*  363 */       String[] split = Utilitaire.split(ch.getNom(), "_");
/*  364 */       String gauche = "";
/*  365 */       for (int i = 0; i < split.length - 1; i++)
/*      */       {
/*  367 */         gauche = gauche + split[i];
/*      */       }
/*  369 */       if (split.length >= 2 && gauche.compareToIgnoreCase(nom) == 0)
/*      */       {
/*  371 */         lc.add(ch);
/*      */       }
/*      */     } 
/*  374 */     ListeChamp lca = new ListeChamp(this, lc);
/*  375 */     return lca;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOrdre(String[] ordre) {
/*  383 */     this.ordre = ordre;
/*  384 */     Champ[] listeVaovao = new Champ[(getListeChamp()).length];
/*  385 */     int iVao = 0;
/*  386 */     for (int i = 0; i < ordre.length; i++) {
/*  387 */       for (int j = 0; j < this.listeChamp.length; j++) {
/*  388 */         if (this.listeChamp[j].getNom().equalsIgnoreCase(ordre[i])) {
/*  389 */           listeVaovao[iVao++] = this.listeChamp[j];
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*  394 */     for (int iListe = 0; iListe < this.listeChamp.length; iListe++) {
/*  395 */       boolean dejaAjoute = false;
/*  396 */       for (int j = 0; j < iVao; j++) {
/*  397 */         if (listeVaovao[j] == this.listeChamp[iListe]) {
/*  398 */           dejaAjoute = true;
/*      */           break;
/*      */         } 
/*      */       } 
/*  402 */       if (!dejaAjoute) {
/*  403 */         listeVaovao[iVao++] = this.listeChamp[iListe];
/*      */       }
/*      */     } 
/*  406 */     setListeChamp(listeVaovao);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void insererChamp(String nom, int rang) {
/*  415 */     List<Champ> liste = new ArrayList<>();
/*  416 */     liste.addAll(Arrays.asList(this.listeChamp));
/*  417 */     int i = 1;
/*  418 */     for (Champ c : liste) {
/*      */       
/*  420 */       if (c.getNom().compareToIgnoreCase(nom) == 0) {
/*      */         
/*  422 */         liste.add(rang, c);
/*  423 */         liste.remove(i);
/*      */         break;
/*      */       } 
/*  426 */       i++;
/*      */     } 
/*  428 */     liste.toArray(this.listeChamp);
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlAutoComplete() {
/*  433 */     return this.htmlAutoComplete;
/*      */   }
/*      */   
/*      */   public void setHtmlAutoComplete(String htmlAutoComplete) {
/*  437 */     this.htmlAutoComplete = htmlAutoComplete;
/*      */   }
/*      */   
/*      */   public String getRecapcheck() {
/*  441 */     return this.recapcheck;
/*      */   }
/*      */   
/*      */   public void setRecapcheck(String recapcheck) {
/*  445 */     this.recapcheck = recapcheck;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNbLigne() {
/*  453 */     return this.nbLigne;
/*      */   }
/*      */   
/*      */   public void setNbLigne(int nbLigne) {
/*  457 */     this.nbLigne = nbLigne;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public static Champ[] transformerEnChamp(String[] list) {
/*  468 */     Champ[] ret = new Champ[list.length];
/*  469 */     for (int i = 0; i < list.length; i++) {
/*  470 */       ret[i] = new Champ(list[i]);
/*      */     }
/*  472 */     return ret;
/*      */   }
/*      */   
/*      */   public void mergeCritereFormu(Champ[] list) throws Exception {
/*  476 */     System.out.println("Changer en champs");
/*  477 */     int nombre = list.length;
/*  478 */     for (int i = 0; i < nombre; i++) {
/*  479 */       for (int j = 0; j < this.crtFormu.length; j++) {
/*  480 */         boolean condition = (this.crtFormu[j].getNom().compareToIgnoreCase(list[i].getNom()) == 0);
/*  481 */         if (condition == true) {
/*  482 */           this.crtFormu[j].setEstMultiple(list[i].getEstMultiple());
/*      */         }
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
/*      */   public void changerEnChamp(Champ[] list) throws Exception {
/*  502 */     int nombre = list.length;
/*  503 */     boolean chargerAutocomplete = false;
/*  504 */     for (Champ champ : list) {
/*  505 */       if (champ != null && champ.isAutocompleteDynamique()) {
/*  506 */         chargerAutocomplete = true;
/*      */         break;
/*      */       } 
/*      */     } 
/*  510 */     Connection connexion = null;
/*      */     try {
/*  512 */       if (chargerAutocomplete) {
/*  513 */         connexion = (new UtilDB()).GetConn();
/*      */       }
/*  515 */       for (int i = 0; i < nombre; i++) {
/*  516 */         for (int j = 0; j < this.listeChamp.length; j++) {
/*  517 */           boolean condition = (this.listeChamp[j].getNom().compareToIgnoreCase(list[i].getNom()) == 0);
/*  518 */           if (isEstFille() == true) condition = this.listeChamp[j].getNom().startsWith(list[i].getNom() + "_"); 
/*  519 */           String valeurChamp = this.listeChamp[j].getValeur();
/*      */           
/*  521 */           if (condition == true) {
/*      */             
/*  523 */             list[i].setValeur(this.listeChamp[j].getValeur());
/*      */             
/*  525 */             if (list[i].getNom().compareToIgnoreCase("mois2") == 0) {
/*  526 */               ((Liste)list[i]).setDefaultSelected("12");
/*      */             }
/*      */             
/*  529 */             if (!isEstFille()) {
/*  530 */               Champ ancien = this.listeChamp[j];
/*  531 */               this.listeChamp[j] = list[i];
/*  532 */               if (connexion != null) {
/*  533 */                 this.listeChamp[j].findAutocompleteDisplayValue(connexion);
/*      */               }
/*  535 */               if (this.listeChamp[j].getAttribut() == null) {
/*  536 */                 this.listeChamp[j].setAttribut(ancien.getAttribut());
/*      */               }
/*  538 */               if (getCrtFormu() != null) {
/*  539 */                 for (int k = 0; k < (getCrtFormu()).length; k++) {
/*  540 */                   if (getCrtFormu()[k].getNom().compareToIgnoreCase(list[i].getNom()) == 0) {
/*  541 */                     getCrtFormu()[k] = list[i];
/*      */                   }
/*      */                 } 
/*      */               }
/*      */               break;
/*      */             } 
/*  547 */             if (list[i] instanceof Liste) {
/*  548 */               Champ ancien = this.listeChamp[j];
/*  549 */               Liste lis = (Liste)list[i];
/*  550 */               if (lis.getValeurBrute() != null && (lis.getValeurBrute()).length > 0) {
/*  551 */                 this.listeChamp[j] = new Liste(this.listeChamp[j].getNom(), lis.getValeurBrute(), lis.getColValeurBrute());
/*      */               } else {
/*  553 */                 this.listeChamp[j] = new Liste(this.listeChamp[j].getNom(), lis.getSingleton(), lis.getColAffiche(), lis.getColValeur(), lis.getApresW());
/*  554 */                 this.listeChamp[j].setValeur(valeurChamp);
/*      */               } 
/*  556 */               if (lis.isAutocompleteDynamique()) {
/*  557 */                 this.listeChamp[j].setAutocompleteDynamique(lis.getAc_classeMapping(), lis.getAc_affiche(), lis.getAc_valeur(), lis.getAc_nomTable());
/*  558 */                 this.listeChamp[j].setUseMotCle(lis.isUseMotCle());
/*  559 */                 this.listeChamp[j].setAc_aWhere(lis.getAc_aWhere());
/*  560 */                 this.listeChamp[j].setChampRetour(lis.getChampRetour());
/*  561 */                 this.listeChamp[j].setChampRetourMapping(lis.getChampRetourMapping());
/*  562 */                 this.listeChamp[j].setPropre(lis.isPropre());
/*      */               } 
/*  564 */               if (connexion != null) {
/*  565 */                 this.listeChamp[j].findAutocompleteDisplayValue(connexion);
/*      */               }
/*  567 */               this.listeChamp[j].setAutre(lis.getAutre());
/*  568 */               this.listeChamp[j].setEstMultiple(list[i].getEstMultiple());
/*  569 */               this.listeChamp[j].setEstVide(lis.isEstVide());
/*  570 */               this.listeChamp[j].setAttribut(ancien.getAttribut());
/*      */             }
/*      */             else {
/*      */               
/*  574 */               Champ ancien = this.listeChamp[j];
/*  575 */               String ancienNom = this.listeChamp[j].getNom();
/*  576 */               this.listeChamp[j] = list[i];
/*  577 */               if (this.listeChamp[j].getAttribut() == null) {
/*  578 */                 this.listeChamp[j].setAttribut(ancien.getAttribut());
/*      */               }
/*  580 */               if (this.estFille == true)
/*      */               {
/*      */                 
/*  583 */                 this.listeChamp[j].setNom(ancienNom);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } finally {
/*      */       
/*  591 */       if (connexion != null) {
/*  592 */         connexion.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire(Champ[] listeC, int range) {
/*  602 */     setListeChamp(listeC);
/*  603 */     setNbRangee(range);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire(String[] listeC, int range) {
/*  611 */     setListeChamp(transformerEnChamp(listeC));
/*  612 */     setNbRangee(range);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlForm() throws Exception {
/*  618 */     String retour = "";
/*      */     
/*  620 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTri() throws Exception {
/*  628 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/*  630 */     String temp = "";
/*  631 */     temp = temp + "<div class='triecolonne'>";
/*  632 */     temp = temp + "<h3 class='box-title h520pxSemibold m-0' color='#103a8e'><span color='#103a8e' multi-lang>" + RB.getString("tri") + "</span></h3>";
/*      */     
/*  634 */     temp = temp + "<div class='input-container'>";
/*      */     
/*  636 */     temp = temp + "<div class='form-input'>";
/*  637 */     temp = temp + "<label for='Colonne' multi-lang>Colonne</label>";
/*  638 */     temp = temp + getListeChamp()[(getListeChamp()).length - 2].getHtml();
/*  639 */     temp = temp + "</div>";
/*      */     
/*  641 */     temp = temp + "<div class='form-input'>";
/*  642 */     temp = temp + "<label for='Ordre' multi-lang>Ordre</label>";
/*  643 */     temp = temp + getListeChamp()[(getListeChamp()).length - 1].getHtml();
/*  644 */     temp = temp + "</div>";
/*      */     
/*  646 */     temp = temp + "</div>";
/*  647 */     temp = temp + "</div>";
/*  648 */     setHtmlTri(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlButton() {
/*  658 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */ 
/*      */     
/*  661 */     String temp = "";
/*      */ 
/*      */     
/*  664 */     temp = temp + "<div class='col-xs-4' align='center'>";
/*  665 */     temp = temp + "<button type='reset' class='btn btn-default'>" + RB.getString("reinitialiser") + "</button>";
/*  666 */     temp = temp + "</div>";
/*  667 */     temp = temp + "<div class='col-xs-4' align='center'>";
/*  668 */     temp = temp + "<input name='afficher' value='" + RB.getString("afficher") + "' type='submit' class='btn' style='background:" + ConstanteAffichage.couleurPrimaire + "; color:white' id='btnListe'/>";
/*  669 */     temp = temp + "</div>";
/*  670 */     return temp;
/*      */   }
/*      */   public void setDefaut(ClassMAPTable def) throws Exception {
/*  673 */     Champ[] listeChamp = getListeChamp();
/*  674 */     Connection connexion = null;
/*      */     try {
/*  676 */       for (Champ c : listeChamp) {
/*  677 */         if (c.isAutocompleteDynamique()) {
/*  678 */           connexion = (new UtilDB()).GetConn();
/*      */           break;
/*      */         } 
/*      */       } 
/*  682 */       for (Champ c : listeChamp)
/*      */       {
/*      */         try {
/*  685 */           c.setDefaut(CGenUtil.getValeurInsert(def, c.getNom()));
/*  686 */           if (connexion != null) {
/*  687 */             c.findAutocompleteDisplayValue(connexion);
/*      */           }
/*      */         }
/*  690 */         catch (Exception e) {}
/*      */       }
/*      */     
/*      */     }
/*      */     finally {
/*      */       
/*  696 */       if (connexion != null) {
/*  697 */         connexion.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getListeIntervalle() {
/*  706 */     Vector<Champ> ret = new Vector();
/*  707 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/*  708 */       if (getListeChamp()[i].getEstIntervalle() == 1) {
/*  709 */         ret.add(getListeChamp()[i]);
/*      */       }
/*      */     } 
/*  712 */     Champ[] retour = new Champ[ret.size()];
/*  713 */     ret.copyInto((Object[])retour);
/*  714 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlEnsemble() throws Exception {
/*  723 */     return getHtmlEnsembleTemplate();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTemplate() throws Exception {
/*  765 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/*  766 */       makeHtmlTemplate();
/*      */     }
/*  768 */     return this.html + getHtmlChampCacheSupplementaire();
/*      */   }
/*      */   
/*      */   public void ajouterChampAttacherFichier() {
/*  772 */     ajouterChamp(new String[] { "fichierUploadInsert", "fichierUploadInsertName", "fichierUploadInsertData" });
/*  773 */     getChamp("fichierUploadInsert").setLibelle("Attacher Fichier");
/*  774 */     getChamp("fichierUploadInsert").setType("file");
/*  775 */     getChamp("fichierUploadInsertName").setVisible(false);
/*  776 */     getChamp("fichierUploadInsertData").setVisible(false);
/*      */   }
/*      */   
/*      */   public void ajouterChamp(String[] champs) {
/*  780 */     Champ[] champSup = new Champ[champs.length];
/*  781 */     for (int i = 0; i < champs.length; i++) {
/*  782 */       champSup[i] = new Champ(champs[i]);
/*      */     }
/*  784 */     Champ[] ancienListeChamp = getListeChamp();
/*  785 */     int taille = ancienListeChamp.length;
/*  786 */     int nbAvantDerniers = taille - 2;
/*      */     
/*  788 */     Champ[] listeChampNouveau = new Champ[taille + champSup.length];
/*  789 */     System.arraycopy(ancienListeChamp, 0, listeChampNouveau, 0, nbAvantDerniers);
/*  790 */     System.arraycopy(champSup, 0, listeChampNouveau, nbAvantDerniers, champSup.length);
/*  791 */     System.arraycopy(ancienListeChamp, nbAvantDerniers, listeChampNouveau, nbAvantDerniers + champSup.length, 2);
/*      */     
/*  793 */     setListeChamp(listeChampNouveau);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTemplate() throws Exception {
/*  800 */     updateEstMoitier();
/*  801 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/*  803 */     String temp = "";
/*      */ 
/*      */     
/*  806 */     temp = temp + "<div class=\"modal fade\" id=\"filtre-modal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"filtre-modal\" aria-hidden=\"true\">\n  <div class=\"modal-dialog clavier\" role=\"document\">\n    <div class=\"modal-content\">\n       <div class=\"modal-body\">";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  812 */     temp = temp + "<div class='box cardsearch' id='pagerecherche'>";
/*      */     
/*  814 */     temp = temp + "<div class='box-body'>";
/*      */     
/*  816 */     temp = temp + "<h3 class=\"h520pxSemibold m-0\" multi-lang=\"\">Filtre</h3>";
/*      */     
/*  818 */     temp = temp + "<div class='input-container'>";
/*  819 */     for (int j = 0; j < (getListeChamp()).length; j++) {
/*  820 */       Champ c = this.listeChamp[j];
/*  821 */       String nomLower = c.getNom().toLowerCase();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  826 */       if (c.getVisible()) {
/*  827 */         if (!c.getValeur().equals("") && !c.getValeur().equals("%") && c.getNom().compareToIgnoreCase("colonne") > 0 && !c.getNom().equals("ordre")) {
/*  828 */           if (getValeurs() == null) {
/*  829 */             setValeurs(new LinkedHashMap<>());
/*      */           }
/*  831 */           String valeurAffiche = c.getValeur();
/*  832 */           if (c.getEstMultiple() && valeurAffiche != null) {
/*  833 */             valeurAffiche = valeurAffiche.replace("','", ", ");
/*      */           }
/*  835 */           getValeurs().put(c.getLibelleAfficheAnnotation(), valeurAffiche);
/*      */         } 
/*      */         
/*  838 */         String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/*  839 */         temp = temp + "<div class='" + classCssInputContainer + "'>";
/*      */         
/*  841 */         c.setAutre(c.getAutre() + " onkeydown='return searchKeyPress(event)'");
/*  842 */         String troisiemeTd = "";
/*      */         
/*  844 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/*  845 */           String autre = "";
/*  846 */           if (c.getColFiltre() != null && c.getValFiltre() != null) {
/*  847 */             for (int i = 0; i < (c.getColFiltre()).length; i++) {
/*  848 */               autre = autre + "&" + c.getColFiltre()[i] + "=" + c.getValFiltre()[i];
/*      */             }
/*      */           }
/*  851 */           temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/*  852 */           temp = temp + "<span class='input-span'>" + getListeChamp()[j].getInputHidden() + "</span>";
/*  853 */           troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/*  854 */           temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/*  855 */           temp = temp + "</div>";
/*      */         } 
/*      */         
/*  858 */         temp = temp + "<label class=' input-label' for=" + c.getLibelleAfficheAnnotation() + " multi-lang>" + c.getLibelleAfficheAnnotation() + "</label>";
/*  859 */         temp = temp + c.getHtml();
/*  860 */         temp = temp + troisiemeTd;
/*  861 */         temp = temp + "</div>";
/*      */       } else {
/*  863 */         temp = temp + c.getHtml();
/*      */       } 
/*      */     } 
/*      */     
/*  867 */     temp = temp + "</div>";
/*      */     
/*  869 */     temp = temp + "</div><div class='box-footer borderless'>";
/*      */ 
/*      */ 
/*      */     
/*  873 */     temp = temp + "<input name='afficher' multi-lang value='Filtrer' style='min-width:92px' type='submit' class='btn btn-primary pull-right' id='btnListe'/>";
/*  874 */     temp = temp + "<button class='btn btn-secondary pull-right' style='margin-right:8px' type=\"reset\">R&eacute;initialiser</button>";
/*      */     
/*  876 */     temp = temp + "</div>";
/*  877 */     temp = temp + "</div>";
/*  878 */     temp = temp + "<button class='btn-exit' data-dismiss=\"modal\" type='button'><i class='fa fa-close'></i></button>";
/*      */     
/*  880 */     temp = temp + "</div>";
/*  881 */     temp = temp + "</div>";
/*  882 */     temp = temp + "</div>";
/*  883 */     temp = temp + "</div>";
/*      */ 
/*      */ 
/*      */     
/*  887 */     temp = temp + "<button class=\"btn-secondary btn-bg-white btn btn-small btn-filtre\" data-toggle=\"modal\" data-target=\"#filtre-modal\" type=\"button\" ><i class='material-symbols-rounded'>filter_alt</i> Filtre <span class='filtre-nb' >" + getValeurs().size() + "</span></button>";
/*      */ 
/*      */     
/*  890 */     temp = temp + getHtmlAutocomplete();
/*  891 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTableauAffTemplate() throws Exception {
/*  899 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/*  901 */     if (getChampTableauAff() == null) {
/*  902 */       setHtmlTableauAff("");
/*      */       return;
/*      */     } 
/*  905 */     String temp = "";
/*  906 */     temp = temp + "<div class=\"modal fade\" id=\"filtreColonnne\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"filtreColonnneTitle\" aria-hidden=\"true\">\r\n  <div style='width:480px;' class=\"modal-dialog modal-dialog-centered\" role=\"document\">\r\n    <div style=\"border-radius: 16px;padding:15px;\" class=\"modal-content\">\r\n      <div style=\"padding: 0 30px 0 30px;\" class=\"modal-body\">\r\n      <h3 class='filtretitle h520pxSemibold '>Choix des colonnes &agrave; afficher</h3>\r\n";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  911 */     temp = temp + "<div class='box-body row' id='pagerecherche'>";
/*  912 */     int reste = (getChampTableauAff()).length % getNbRangee();
/*  913 */     int nombreLigne = 0;
/*  914 */     setNbRangee(1);
/*  915 */     if (reste != 0) {
/*  916 */       nombreLigne = (getChampTableauAff()).length / getNbRangee() + 1;
/*      */     } else {
/*  918 */       nombreLigne = (getChampTableauAff()).length / getNbRangee();
/*      */     } 
/*  920 */     for (int i = 0; i < nombreLigne; i++) {
/*  921 */       temp = temp + "<div class='col-md-6'>";
/*  922 */       temp = temp + "<div class='form-group'>";
/*  923 */       for (int j = 0; j < getNbRangee() && 
/*  924 */         i * getNbRangee() + j != (getChampTableauAff()).length; j++) {
/*      */ 
/*      */         
/*  927 */         Champ c = getChampTableauAff()[i * getNbRangee() + j];
/*  928 */         temp = temp + "<label class=' labelinput' for=" + c.getNom() + ">" + c.getLibelleAfficheAnnotation() + "</label>";
/*  929 */         temp = temp + c.getHtml();
/*      */       } 
/*  931 */       temp = temp + "</div>";
/*  932 */       temp = temp + "</div>";
/*      */     } 
/*  934 */     temp = temp + "</div>";
/*  935 */     temp = temp + "<div class=\"row\" style=\"padding: 15px;\">\r\n";
/*  936 */     temp = temp + "<input name='afficher' value='" + RB.getString("afficher") + "' type='submit' class='btn btnradius' style='background:" + ConstanteAffichage.couleurPrimaireTemplate + "; color:white;width:100%;height: 30px;padding: 0;' id='btnListe'/>";
/*  937 */     temp = temp + "          </div>";
/*      */     
/*  939 */     temp = temp + "</div>\r\n    </div>\r\n  </div>\r\n</div>";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  944 */     setHtmlTableauAff(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlGroupeTemplate() throws Exception {
/*  952 */     if (getChampGroupe() == null) {
/*  953 */       setHtmlGroupe("");
/*      */       
/*      */       return;
/*      */     } 
/*  957 */     String temp = "";
/*  958 */     temp = temp + "<div class=\"modal fade\" id=\"exampleModalCenter\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"exampleModalCenterTitle\" aria-hidden=\"true\">\r\n  <div class=\"modal-dialog modal-dialog-centered\" role=\"document\">\r\n    <div class=\"modal-content\">\r\n      <div class=\"modal-body row\">\r\n      <h3 class='filtretitle h520pxSemibold ' multi-lang>Choix des colonnes Ã  afficher</h3>\r\n";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  963 */     temp = temp + "<div class='box-body' id='pagerecherche'>";
/*  964 */     int reste = (getChampGroupe()).length % getNbRangee();
/*  965 */     int nombreLigne = 0;
/*  966 */     if (reste != 0) {
/*  967 */       nombreLigne = (getChampGroupe()).length / getNbRangee() + 1;
/*      */     } else {
/*  969 */       nombreLigne = (getChampGroupe()).length / getNbRangee();
/*      */     } 
/*  971 */     for (int i = 0; i < nombreLigne; i++) {
/*  972 */       temp = temp + "<div class='col-md-4'>";
/*  973 */       temp = temp + "<div class='form-group'>";
/*  974 */       for (int j = 0; j < getNbRangee() && 
/*  975 */         i * getNbRangee() + j != (getChampGroupe()).length; j++) {
/*      */ 
/*      */         
/*  978 */         Champ c = getChampGroupe()[i * getNbRangee() + j];
/*  979 */         temp = temp + "<label for=" + c.getNom() + ">" + c.getLibelleAfficheAnnotation() + "</label>";
/*  980 */         temp = temp + c.getHtml();
/*      */       } 
/*  982 */       temp = temp + "</div>";
/*  983 */       temp = temp + "</div>";
/*      */     } 
/*  985 */     temp = temp + "</div>";
/*  986 */     temp = temp + "</div>\r\n    </div>\r\n  </div>\r\n</div>";
/*      */ 
/*      */ 
/*      */     
/*  990 */     setHtmlGroupe(temp);
/*      */   }
/*      */   
/*      */   public String getHtmlFiltre() throws Exception {
/*  994 */     String temp = "";
/*  995 */     temp = temp + "<div class='row m-0'>";
/*  996 */     temp = temp + "<div class='col-md-12 nopadding'>";
/*  997 */     temp = temp + getHtmlTemplate();
/*  998 */     temp = temp + "</div>";
/*  999 */     temp = temp + "</div>";
/* 1000 */     temp = temp + "</div>";
/* 1001 */     return temp;
/*      */   }
/*      */   
/*      */   public String getHtmlEnsembleTemplate() throws Exception {
/* 1005 */     String temp = "";
/*      */     
/* 1007 */     temp = temp + "<div class='d-flex gap-2 w-100' style='justify-content:space-between;flex-wrap:wrap'>";
/*      */     
/* 1009 */     temp = temp + "<div class='d-flex'>";
/* 1010 */     temp = temp + getHtmlTemplate();
/* 1011 */     makeHtmlGroupe();
/* 1012 */     temp = temp + getHtmlGroupe();
/* 1013 */     makeHtmlTableauAff();
/* 1014 */     temp = temp + getHtmlTableauAff();
/* 1015 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1018 */     temp = temp + "<div class='d-flex gap-2' style='flex-wrap:wrap' >";
/* 1019 */     if (isGroupee()) {
/* 1020 */       temp = temp + "<button class=\"btn-secondary btn-bg-white btn btn-small filtre-btn \" data-toggle=\"modal\" data-target=\"#exporter\" type=\"button\" style='display:none;'><i class='material-symbols-rounded'>file_export</i> Exporter</button>";
/*      */     }
/*      */     else {
/*      */       
/* 1024 */       temp = temp + "<button class=\"btn-secondary btn-bg-white btn btn-small filtre-btn \" data-toggle=\"modal\" data-target=\"#exporter\" type=\"button\" ><i class='material-symbols-rounded'>file_export</i> Exporter</button>";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1029 */     temp = temp + getAnotherButton();
/* 1030 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1033 */     temp = temp + "</div>";
/*      */     
/* 1035 */     if (getValeurs() != null && getValeurs().size() > 0) {
/* 1036 */       temp = temp + "<div class='value-container d-flex'>";
/* 1037 */       for (Map.Entry<String, String> valeur : getValeurs().entrySet()) {
/* 1038 */         String libelle = valeur.getKey();
/* 1039 */         String nomChamp = getNomChampUnic(libelle);
/* 1040 */         temp = temp + "<div style='align-items:center' class='form-value'>";
/* 1041 */         temp = temp + "<strong>" + libelle + "</strong>: " + (String)valeur.getValue();
/* 1042 */         if (nomChamp != null) {
/* 1043 */           temp = temp + "<i class='material-symbols-rounded form-value-cancel'  onclick=\"removeCriteres('" + nomChamp + "')\" title=\"Retirer ce critère\" style='font-size:20px;cursor:pointer;align-tems:center' >cancel</i>";
/*      */         }
/* 1045 */         temp = temp + "</div>";
/*      */       } 
/* 1047 */       temp = temp + "</div>";
/* 1048 */       temp = temp + "<script>\r\nfunction removeCriteres(nom){\r\n    if(!nom){ return; }\r\n    var champs = document.querySelectorAll('[name=\"'+nom+'\"]');\r\n    for(var i=0;i<champs.length;i++){\r\n        if(champs[i].type === 'checkbox' || champs[i].type === 'radio'){ champs[i].checked = false; }\r\n        else { champs[i].value = ''; }\r\n    }\r\n    var libelleEls = document.querySelectorAll('[name=\"'+nom+'libelle\"]');\r\n    for(var j=0;j<libelleEls.length;j++){ libelleEls[j].value = ''; }\r\n    var input = document.getElementById(nom);\r\n    var form = input ? input.closest('form') : document.querySelector('form');\r\n    if(form){ form.submit(); }\r\n}\r\n</script>";
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1064 */     temp = temp + getRechercheMotsClesss();
/* 1065 */     return temp;
/*      */   }
/*      */   
/*      */   public String getHtmlEnsembleNew() throws Exception {
/* 1069 */     String temp = "";
/* 1070 */     temp = temp + "<div class='row m-0'>";
/* 1071 */     temp = temp + "<div class=\"filter p-3 mt-3 mb-3\">";
/* 1072 */     temp = temp + getHtmlNew();
/* 1073 */     makeHtmlGroupe();
/* 1074 */     temp = temp + getHtmlGroupe();
/* 1075 */     makeHtmlTableauAffNew();
/* 1076 */     temp = temp + getHtmlTableauAffNew();
/* 1077 */     temp = temp + "</div>";
/* 1078 */     temp = temp + "</div>";
/* 1079 */     return temp;
/*      */   }
/*      */   
/*      */   public String getHtmlSimple() throws Exception {
/* 1083 */     String temp = "";
/* 1084 */     temp = temp + "<div class='row'>";
/*      */     
/* 1086 */     temp = temp + "<div class='row col-md-12'>";
/* 1087 */     temp = temp + getHtml();
/* 1088 */     temp = temp + "<div class='box-footer'>";
/*      */ 
/*      */     
/* 1091 */     temp = temp + "</div>";
/* 1092 */     temp = temp + "</div>";
/* 1093 */     temp = temp + "<div class='row col-md-12'>";
/* 1094 */     temp = temp + makeHtmlButton();
/* 1095 */     temp = temp + "</div>";
/* 1096 */     temp = temp + "</div>";
/* 1097 */     temp = temp + "</div>";
/*      */     
/* 1099 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ getChamp(String nomChamp) {
/* 1108 */     if (getListeChamp() == null) {
/* 1109 */       return null;
/*      */     }
/* 1111 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1112 */       if (getListeChamp()[i] != null && getListeChamp()[i].getNom().compareToIgnoreCase(nomChamp) == 0) {
/* 1113 */         return getListeChamp()[i];
/*      */       }
/*      */     } 
/* 1116 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateEstMoitier() {
/* 1126 */     if (getCrtFormu() == null || getListeChamp() == null) {
/*      */       return;
/*      */     }
/* 1129 */     for (Champ c : getCrtFormu()) {
/* 1130 */       if (c != null && c.getEstIntervalle() == 1) {
/* 1131 */         String t1 = c.getNom() + "1";
/* 1132 */         String t2 = c.getNom() + "2";
/* 1133 */         Champ champ1 = getChamp(t1);
/* 1134 */         Champ champ2 = getChamp(t2);
/* 1135 */         if (champ1 != null && champ2 != null && 
/* 1136 */           champ1.getVisible() && champ2.getVisible()) {
/* 1137 */           champ1.setEstMoitier(true);
/* 1138 */           champ2.setEstMoitier(true);
/*      */         } 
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
/*      */   public void changerLibelle(String[] libelle) throws Exception {
/* 1151 */     if (libelle.length != (getListeChamp()).length) {
/* 1152 */       throw new Exception("nombre de champ different de linitial");
/*      */     }
/* 1154 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1155 */       getListeChamp()[i].setLibelle(libelle[i]);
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
/*      */   public void makeChampFormu(String[] crt, String[] listeInterval, int nbRange) throws Exception {
/* 1167 */     setCrtFormu(transformerEnChamp(crt));
/* 1168 */     Vector<Champ> liste = new Vector();
/* 1169 */     for (int i = 0; i < crt.length; i++) {
/*      */       
/* 1171 */       String type = ListeColonneTable.getChamp(getObjet(), crt[i]).getTypeColonne();
/*      */       
/* 1173 */       if (Utilitaire.estIlDedans(crt[i], listeInterval) != -1) {
/*      */         
/* 1175 */         getCrtFormu()[i].setEstIntervalle(1);
/* 1176 */         setNbIntervalle(getNbIntervalle() + 1);
/* 1177 */         String t1 = crt[i] + "1";
/* 1178 */         String t2 = crt[i] + "2";
/*      */ 
/*      */         
/* 1181 */         Champ champ1 = new Champ(t1);
/* 1182 */         Champ champ2 = new Champ(t2);
/*      */         
/* 1184 */         if (type.compareToIgnoreCase("Date") == 0) {
/* 1185 */           getCrtFormu()[i].setType(ConstanteAffichage.typeDaty);
/*      */           
/* 1187 */           champ1.setType(ConstanteAffichage.typeDaty);
/* 1188 */           champ1.setTypeData(ConstanteAffichage.typeDaty);
/* 1189 */           champ2.setType(ConstanteAffichage.typeDaty);
/* 1190 */           champ2.setTypeData(ConstanteAffichage.typeDaty);
/* 1191 */           champ1.setType("text");
/* 1192 */           champ2.setType("text");
/*      */         } 
/*      */ 
/*      */         
/* 1196 */         liste.add(champ1);
/* 1197 */         liste.add(champ2);
/*      */       } else {
/*      */         
/* 1200 */         liste.add(new Champ(crt[i]));
/*      */       } 
/*      */     } 
/* 1203 */     Champ[] nomCol = ListeColonneTable.getFromListe(getObjet(), null);
/* 1204 */     Champ col = new Liste("colonne", (Object[])nomCol);
/* 1205 */     String[] val = { "-", "DESC", "ASC" };
/* 1206 */     Champ ord = new Liste("ordre", (Object[])val);
/* 1207 */     liste.add(col);
/* 1208 */     liste.add(ord);
/* 1209 */     Champ[] listeForm = new Champ[liste.size()];
/* 1210 */     liste.copyInto((Object[])listeForm);
/* 1211 */     setListeChamp(listeForm);
/* 1212 */     setNbRangee(nbRange);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeChampFormuInsert() throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlAutoComplete(UserEJB u) throws Exception {
/* 1226 */     String html = "";
/* 1227 */     html = html + "$(document).ready(function () {";
/* 1228 */     Champ[] champListe = getListeChamp();
/* 1229 */     int count = 1;
/* 1230 */     for (int i = 0; i < champListe.length; i++) {
/*      */       
/* 1232 */       String[] valColonne = champListe[i].getNom().split("_");
/* 1233 */       String nameInput = "";
/* 1234 */       if (valColonne.length > 1 && Utilitaire.checkNumber(valColonne[1])) {
/* 1235 */         nameInput = valColonne[0] + "libelle_" + valColonne[1];
/*      */       } else {
/* 1237 */         nameInput = champListe[i].getNom() + "libelle";
/*      */       } 
/*      */       
/* 1240 */       if (champListe[i].isAutoComplete() && champListe[i].getPageAppel() != null && champListe[i].getPageAppel().compareToIgnoreCase("") != 0) {
/* 1241 */         String liste = (String)u.getMapAutoComplete().get(champListe[i].getNom());
/* 1242 */         html = html + "var liste" + count + " = " + liste + "; ";
/* 1243 */         html = html + "$('#" + nameInput + "').autocomplete({";
/* 1244 */         html = html + "source: liste" + count + ",";
/* 1245 */         html = html + "minLength: 2,";
/* 1246 */         html = html + "select : function(event,ui){";
/* 1247 */         html = html + "$('#" + nameInput + "').val(ui.item.id);";
/* 1248 */         html = html + "}";
/* 1249 */         html = html + "});";
/* 1250 */       } else if (champListe[i].isAutoComplete()) {
/* 1251 */         String liste = (String)u.getMapAutoComplete().get(champListe[i].getNom());
/* 1252 */         html = html + "var liste" + count + " = " + liste + "; ";
/* 1253 */         html = html + "$('#" + champListe[i].getNom() + "libelle').autocomplete({";
/* 1254 */         html = html + "source: liste" + count + ",";
/* 1255 */         html = html + "minLength: 2,";
/* 1256 */         html = html + "select : function(event,ui){";
/* 1257 */         html = html + "$('#" + champListe[i].getNom() + "').val(ui.item.id);";
/* 1258 */         html = html + "}";
/* 1259 */         html = html + "});";
/*      */       } 
/* 1261 */       count++;
/*      */     } 
/* 1263 */     html = html + "});";
/* 1264 */     setHtmlAutoComplete(html);
/* 1265 */     return html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() throws Exception {
/* 1272 */     updateEstMoitier();
/* 1273 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/* 1275 */     String temp = "";
/*      */ 
/*      */     
/* 1278 */     temp = temp + "<div style='border-top-right-radius: 10px;border-top-left-radius: 16px;border-bottom-right-radius: 16px;border-bottom-left-radius: 16px;' class='box collapsed collapsed-box'>";
/* 1279 */     temp = temp + "<div style='padding: 16px;' class='box-header'>";
/* 1280 */     temp = temp + "<h3 class='box-title' color='#103a8e'><span color='#103a8e' class=' filtretitle h520pxSemibold'>" + RB.getString("Recherche_avance") + "</span></h3>";
/* 1281 */     temp = temp + "<div class='box-tools pull-right'><button data-original-title='Collapse' class='btn btn-box-tool' data-widget='collapse' data-toggle='tooltip' title=''><i class='fa fa-plus'></i></button> </div>";
/* 1282 */     temp = temp + "</div>";
/* 1283 */     temp = temp + "<div class='box-body' id='pagerecherche'>";
/* 1284 */     int reste = this.listeChamp.length % getNbRangee();
/* 1285 */     int nombreLigne = 0;
/* 1286 */     if (reste != 0) {
/* 1287 */       nombreLigne = this.listeChamp.length / getNbRangee();
/*      */     } else {
/* 1289 */       nombreLigne = this.listeChamp.length / getNbRangee() + 1;
/*      */     } 
/* 1291 */     for (int i = 0; i < nombreLigne; i++) {
/* 1292 */       temp = temp + "<div class='form-group'>";
/* 1293 */       for (int j = 0; j < getNbRangee(); j++) {
/* 1294 */         temp = temp + "<div class='col-md-4'>";
/* 1295 */         if (i * getNbRangee() + j >= this.listeChamp.length - 2) {
/* 1296 */           temp = temp + "</div>";
/*      */           break;
/*      */         } 
/* 1299 */         Champ c = this.listeChamp[i * getNbRangee() + j];
/* 1300 */         c.setAutre(c.getAutre() + " onkeydown='return searchKeyPress(event)'");
/* 1301 */         String troisiemeTd = "";
/*      */ 
/*      */ 
/*      */         
/* 1305 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 1306 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getNom() + "&apresLienPageAppel=" + c.getApresLienPageappel() + "') value=... />";
/*      */         }
/* 1308 */         temp = temp + "<label for=" + c.getLibelleAfficheAnnotation() + ">" + c.getLibelleAfficheAnnotation() + "</label>";
/* 1309 */         temp = temp + c.getHtml();
/* 1310 */         temp = temp + troisiemeTd;
/* 1311 */         temp = temp + "</div>";
/*      */       } 
/* 1313 */       temp = temp + "</div>";
/*      */     } 
/* 1315 */     temp = temp + "</div>";
/* 1316 */     setHtml(temp);
/*      */   }
/*      */   
/*      */   private String getFiltreEtat() {
/* 1320 */     String temp = "";
/* 1321 */     if (this.etatVal != null) {
/* 1322 */       temp = "<div class=\"filter-header d-flex flex-row\">\n";
/* 1323 */       for (int i = 0; i < this.etatVal.length; i++) {
/* 1324 */         String selected = "";
/* 1325 */         if ((this.currentEtat == null && i == 0) || this.etatVal[i].equals(this.currentEtat)) {
/* 1326 */           selected = "checked";
/*      */         }
/* 1328 */         temp = temp + "          <div class=\"type text-center etat " + selected + "\" onclick=\"changeEtat('" + this.etatVal[i] + "')\" value=\"" + this.etatVal[i] + "\">" + this.etatAff[i] + "</div>\n";
/*      */       } 
/* 1330 */       temp = temp + "</div>";
/* 1331 */       temp = temp + "<input type=\"hidden\" id=\"etat_table\" name=\"etat_table\" />";
/*      */     } 
/* 1333 */     return temp;
/*      */   }
/*      */   private String getHtmlRechercheButton() {
/* 1336 */     String temp = "";
/* 1337 */     temp = temp + "<div class=\"form-group p-3 col-md-3 col-sm-6 d-flex align-items-center justify-content-start filter-option \">\n                    <img src='../assets/img/Show-filter.svg' alt=\" \" srcset=\" \" class=\"show-btn\">\n";
/*      */     
/* 1339 */     temp = temp + "<input name='afficher' value='Rechercher' type='submit' class='btn btn-search' style='background:" + ConstanteAffichage.couleurPrimaire + "; color:white' id='btnListe'/>";
/* 1340 */     temp = temp + "<button type='reset' class='btn btn-reset'>reinitialiser</button></div>";
/*      */     
/* 1342 */     return temp;
/*      */   }
/*      */   public void makeHtmlNew() throws Exception {
/* 1345 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/* 1346 */     String temp = "";
/* 1347 */     temp = temp + "<div class='row'>";
/* 1348 */     temp = temp + "<div class=\"filter p-3 mt-3 mb-3\">";
/* 1349 */     temp = temp + getFiltreEtat();
/* 1350 */     temp = temp + "<div class=\"filter-body d-flex flex-wrap align-items-end p-1 \">";
/* 1351 */     int nombreLigne = this.listeChamp.length - 2;
/* 1352 */     for (int i = 0; i < nombreLigne; i++) {
/* 1353 */       for (int j = 0; j < 1; j++) {
/* 1354 */         String hideChamp = (i > 2) ? "hidden-input" : "";
/* 1355 */         temp = temp + "<div class='form-group p-3 col-md-3 col-sm-6 " + hideChamp + "'>";
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1360 */         Champ c = this.listeChamp[i];
/* 1361 */         c.setAutre(c.getAutre() + " onkeydown='return searchKeyPress(event)'");
/* 1362 */         String troisiemeTd = "";
/*      */         
/* 1364 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 1365 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getNom() + "&apresLienPageAppel=" + c.getApresLienPageappel() + "') value=... />";
/*      */         }
/* 1367 */         temp = temp + "<label for=" + c.getLibelleAfficheAnnotation() + ">" + c.getLibelleAfficheAnnotation() + "</label>";
/* 1368 */         temp = temp + c.getHtml();
/* 1369 */         temp = temp + troisiemeTd;
/* 1370 */         temp = temp + "</div>";
/*      */       } 
/* 1372 */       if (i == 2) {
/* 1373 */         temp = temp + getHtmlRechercheButton();
/*      */       }
/*      */     } 
/*      */     
/* 1377 */     if (nombreLigne <= 2) {
/* 1378 */       temp = temp + getHtmlRechercheButton();
/*      */     }
/* 1380 */     temp = temp + "</div>";
/* 1381 */     temp = temp + "</div>";
/* 1382 */     setHtmlNew(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeChampTableauAffiche(int nbTabAffiche, String[] defaut) throws Exception {
/* 1393 */     Champ[] listeAff = new Champ[nbTabAffiche];
/* 1394 */     Champ[] nomCol = ListeColonneTable.getFromListe(getObjet(), null);
/* 1395 */     Object[] valeur = new Object[nomCol.length + 1];
/* 1396 */     valeur[0] = "-";
/* 1397 */     for (int k = 0; k < nomCol.length; k++) {
/* 1398 */       valeur[k + 1] = nomCol[k];
/*      */     }
/* 1400 */     for (int i = 0; i < nbTabAffiche; i++) {
/* 1401 */       listeAff[i] = new Liste("colAffiche" + (i + 1), "Colonne " + (i + 1), valeur);
/*      */       
/* 1403 */       ((Liste)listeAff[i]).setDefaultSelected(defaut[i]);
/*      */     } 
/* 1405 */     setChampTableauAff(listeAff);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeChampGroupe(int nombreChamp, int nbsomme) throws Exception {
/* 1414 */     makeChampGroupe(nombreChamp, nombreChamp, nbsomme);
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
/*      */   public void makeChampGroupe(int nombreLigne, int nombreColonne, int nbsomme) throws Exception {
/* 1427 */     Champ[] listeGroupe = new Champ[nombreLigne + nombreColonne + nbsomme];
/* 1428 */     Champ[] nomCol = ListeColonneTable.getFromListe(getObjet(), null);
/* 1429 */     Object[] valeur = new Object[nomCol.length + 1];
/* 1430 */     valeur[0] = "-";
/* 1431 */     for (int k = 0; k < nomCol.length; k++) {
/* 1432 */       valeur[k + 1] = nomCol[k];
/*      */     }
/*      */ 
/*      */     
/* 1436 */     for (int i = 0; i < nombreLigne + nombreColonne + nbsomme; i++) {
/* 1437 */       if (i < nombreLigne) {
/*      */         
/* 1439 */         int numeroLigne = i + 1;
/* 1440 */         listeGroupe[i] = new Liste("colGroupe" + numeroLigne, "Ligne Group&eacute;e " + numeroLigne, valeur);
/*      */       
/*      */       }
/* 1443 */       else if (i < nombreLigne + nombreColonne) {
/*      */         
/* 1445 */         int numeroColonne = i - nombreLigne + 1;
/* 1446 */         listeGroupe[i] = new Liste("ligneGroupe" + numeroColonne, "Colonne Group&eacute;e " + numeroColonne, valeur);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/* 1451 */         int numeroSomme = i - nombreLigne - nombreColonne + 1;
/* 1452 */         listeGroupe[i] = new Liste("colSomme" + numeroSomme, "ColSomme " + numeroSomme, valeur);
/*      */       } 
/*      */     } 
/* 1455 */     setChampGroupe(listeGroupe);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTableauAff() throws Exception {
/* 1463 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/* 1465 */     if (getChampTableauAff() == null) {
/* 1466 */       setHtmlTableauAff("");
/*      */       return;
/*      */     } 
/* 1469 */     String temp = "";
/* 1470 */     temp = temp + "<span class=\"separator\"></span>";
/*      */ 
/*      */     
/* 1473 */     temp = temp + "<button class=\"btn-secondary btn-bg-white btn btn-small\" data-toggle=\"modal\" data-target=\"#colonne-modal\" type=\"button\" ><i class='material-symbols-rounded'>view_column</i> R&eacute;organiser</button>";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1478 */     temp = temp + "<div class=\"modal fade\" id=\"colonne-modal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"colonne-modal\" aria-hidden=\"true\">\n  <div class=\"modal-dialog clavier\" role=\"document\">\n    <div class=\"modal-content\">\n       <div class=\"modal-body\">";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1483 */     temp = temp + "<div class='box' id=\"pagerecherche\">";
/* 1484 */     temp = temp + "<div class='box-body'>";
/*      */     
/* 1486 */     temp = temp + "<div class='tableauaffiche'>";
/* 1487 */     temp = temp + "<h3 class='h520pxSemibold m-0' multi-lang>" + RB.getString("Choix_col") + "</h3>";
/* 1488 */     int reste = (getChampTableauAff()).length % getNbRangee();
/* 1489 */     int nombreLigne = 0;
/* 1490 */     if (reste != 0) {
/* 1491 */       nombreLigne = (getChampTableauAff()).length / getNbRangee() + 1;
/*      */     } else {
/* 1493 */       nombreLigne = (getChampTableauAff()).length / getNbRangee();
/*      */     } 
/* 1495 */     for (int i = 0; i < nombreLigne; i++) {
/* 1496 */       temp = temp + "<div class='input-container'>";
/* 1497 */       for (int j = 0; j < getNbRangee() && 
/* 1498 */         i * getNbRangee() + j != (getChampTableauAff()).length; j++) {
/*      */ 
/*      */         
/* 1501 */         Champ c = getChampTableauAff()[i * getNbRangee() + j];
/*      */ 
/*      */         
/* 1504 */         String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 1505 */         temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 1506 */         temp = temp + "<label class='input-label' for=" + c.getNom() + " multi-lang>" + c.getLibelleAfficheAnnotation() + "</label>";
/* 1507 */         temp = temp + c.getHtml();
/* 1508 */         temp = temp + "</div>";
/*      */       } 
/* 1510 */       temp = temp + "</div>";
/*      */     } 
/* 1512 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1515 */     temp = temp + getHtmlTri();
/*      */     
/* 1517 */     temp = temp + "<div class='box-footer borderless'>";
/*      */     
/* 1519 */     temp = temp + "<input name='afficher' multi-lang value='" + RB.getString("afficher") + "' type='submit' class='btn btn-primary pull-right' id='btnListe'/>";
/* 1520 */     temp = temp + "<button class='btn btn-secondary pull-right' style='margin-right:8px' type=\"reset\">R&eacute;initialiser</button>";
/*      */     
/* 1522 */     temp = temp + "</div>";
/*      */     
/* 1524 */     temp = temp + "</div>";
/* 1525 */     temp = temp + "</div>";
/* 1526 */     temp = temp + "<button class='btn-exit' data-dismiss=\"modal\" type='button'><i class='fa fa-close'></i></button>";
/*      */     
/* 1528 */     temp = temp + "</div>";
/* 1529 */     temp = temp + "</div>";
/* 1530 */     temp = temp + "</div>";
/* 1531 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1534 */     setHtmlTableauAff(temp);
/*      */   }
/*      */   
/*      */   public void makeHtmlTableauAffNew() throws Exception {
/* 1538 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(this.lang));
/*      */     
/* 1540 */     if (getChampTableauAff() == null) {
/* 1541 */       setHtmlTableauAff("");
/*      */       return;
/*      */     } 
/* 1544 */     String temp = "";
/* 1545 */     temp = temp + "<span class=\"separator\"></span>";
/*      */ 
/*      */     
/* 1548 */     int reste = (getChampTableauAff()).length % getNbRangee();
/* 1549 */     int nombreLigne = 0;
/* 1550 */     if (reste != 0) {
/* 1551 */       nombreLigne = (getChampTableauAff()).length / getNbRangee() + 1;
/*      */     } else {
/* 1553 */       nombreLigne = (getChampTableauAff()).length / getNbRangee();
/*      */     } 
/* 1555 */     for (int i = 0; i < nombreLigne; i++) {
/* 1556 */       for (int j = 0; j < getNbRangee() && 
/* 1557 */         i * getNbRangee() + j != (getChampTableauAff()).length; j++) {
/*      */ 
/*      */         
/* 1560 */         temp = temp + "<div class='form-group p-3 col-md-4 col-sm-6 hidden-input'>";
/* 1561 */         Champ c = getChampTableauAff()[i * getNbRangee() + j];
/* 1562 */         temp = temp + "<label for=" + c.getNom() + ">" + c.getLibelleAfficheAnnotation() + "</label>";
/* 1563 */         temp = temp + c.getHtml();
/* 1564 */         temp = temp + "</div>";
/*      */       } 
/*      */     } 
/*      */     
/* 1568 */     setHtmlTableauAffNew(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlGroupe() throws Exception {
/* 1575 */     if (getChampGroupe() == null) {
/* 1576 */       setHtmlGroupe("");
/*      */       
/*      */       return;
/*      */     } 
/* 1580 */     String temp = "";
/* 1581 */     temp = temp + "<span class=\"separator\"></span>";
/*      */ 
/*      */     
/* 1584 */     temp = temp + "<button class=\"btn-secondary btn-bg-white btn btn-small\" data-toggle=\"modal\" data-target=\"#colonne-groupe-modal\" type=\"button\" ><i class='material-symbols-rounded'>view_column</i> Colonne</button>";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1589 */     temp = temp + "<div class=\"modal fade\" id=\"colonne-groupe-modal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"colonne-modal\" aria-hidden=\"true\">\n  <div class=\"modal-dialog clavier\" role=\"document\">\n    <div class=\"modal-content\">\n       <div class=\"modal-body\">";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1594 */     temp = temp + "<div class='box' id=\"pagerecherche\">";
/* 1595 */     temp = temp + "<div class='box-body'>";
/*      */     
/* 1597 */     temp = temp + "<div class='tableauaffiche'>";
/* 1598 */     temp = temp + "<h3 class='h520pxSemibold m-0' multi-lang>Choix des colonnes group&eacute;es &agrave; afficher</h3>";
/* 1599 */     setNbRangee(2);
/* 1600 */     int reste = (getChampGroupe()).length % getNbRangee();
/* 1601 */     int nombreLigne = 0;
/* 1602 */     if (reste != 0) {
/* 1603 */       nombreLigne = (getChampGroupe()).length / getNbRangee() + 1;
/*      */     } else {
/* 1605 */       nombreLigne = (getChampGroupe()).length / getNbRangee();
/*      */     } 
/* 1607 */     for (int i = 0; i < nombreLigne; i++) {
/* 1608 */       temp = temp + "<div class='input-container'>";
/* 1609 */       for (int j = 0; j < getNbRangee() && 
/* 1610 */         i * getNbRangee() + j != (getChampGroupe()).length; j++) {
/*      */ 
/*      */         
/* 1613 */         Champ c = getChampGroupe()[i * getNbRangee() + j];
/*      */ 
/*      */         
/* 1616 */         String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 1617 */         temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 1618 */         temp = temp + "<label class='input-label' for=" + c.getNom() + " multi-lang>" + c.getLibelleAfficheAnnotation() + "</label>";
/* 1619 */         temp = temp + c.getHtml();
/* 1620 */         temp = temp + "</div>";
/*      */       } 
/* 1622 */       temp = temp + "</div>";
/*      */     } 
/* 1624 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1627 */     temp = temp + getHtmlTri();
/*      */     
/* 1629 */     temp = temp + "<div class='box-footer borderless'>";
/*      */     
/* 1631 */     temp = temp + "<input name='afficher' multi-lang value='Afficher' type='submit' class='btn btn-primary pull-right' id='btnListe'/>";
/* 1632 */     temp = temp + "<button class='btn btn-secondary pull-right' style='margin-right:8px' type=\"reset\">R&eacute;initialiser</button>";
/*      */     
/* 1634 */     temp = temp + "</div>";
/*      */     
/* 1636 */     temp = temp + "</div>";
/* 1637 */     temp = temp + "</div>";
/* 1638 */     temp = temp + "<button class='btn-exit' data-dismiss=\"modal\" type='button'><i class='fa fa-close'></i></button>";
/*      */     
/* 1640 */     temp = temp + "</div>";
/* 1641 */     temp = temp + "</div>";
/* 1642 */     temp = temp + "</div>";
/* 1643 */     temp = temp + "</div>";
/*      */     
/* 1645 */     setHtmlGroupe(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void gsetLibelleAffiche(String[] liste) {
/* 1653 */     for (int i = 0; i < liste.length; i++) {
/* 1654 */       this.listeChamp[i].setLibelleAffiche(liste[i]);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLibelleAffiche(String libelle, int numeroLib) {
/* 1665 */     this.listeChamp[numeroLib].setLibelleAffiche(libelle);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTemplate() throws Exception {
/* 1675 */     String temp = "";
/* 1676 */     temp = temp + getUploadForm();
/* 1677 */     temp = temp + "<div class='col-md-12 cardradius input-container' >";
/* 1678 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1679 */       Champ c = getListeChamp()[i];
/*      */       
/* 1681 */       String troisiemeTd = "";
/* 1682 */       if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 1683 */         c.setVisible(false);
/*      */       }
/* 1685 */       if (c.getVisible() == true) {
/*      */         
/* 1687 */         String labelAutre = c.getAutre();
/* 1688 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/*      */         
/* 1690 */         String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 1691 */         temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 1692 */         temp = temp + "<label multi-lang class='input-label' for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + labelAutre + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label>";
/*      */         
/* 1694 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 1695 */           String autre = "";
/* 1696 */           if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 1697 */             for (int j = 0; j < (c.getColFiltre()).length; j++) {
/* 1698 */               autre = autre + "&" + c.getColFiltre()[j] + "=" + c.getValFiltre()[j];
/*      */             }
/*      */           }
/* 1701 */           temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/* 1702 */           temp = temp + "<span class='input-span'>" + getListeChamp()[i].getInputHidden() + "</span>";
/* 1703 */           troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/* 1704 */           temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/* 1705 */           temp = temp + "</div>";
/*      */         }
/*      */         else {
/*      */           
/* 1709 */           temp = temp + "<span class='col-md-12 nopadding'>" + getListeChamp()[i].getHtmlInsert() + "</span>";
/*      */         } 
/* 1711 */         if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */           
/* 1713 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 1714 */           temp = temp + "<span>" + troisiemeTd + "</span>";
/*      */         } 
/* 1716 */         temp = temp + "</div>";
/*      */       } 
/*      */     } 
/* 1719 */     temp = temp + "</div>";
/* 1720 */     temp = temp + getHtmlAutocomplete();
/* 1721 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsert() throws Exception {
/* 1731 */     makeHtmlInsertTemplate();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlAddTabIndex() throws Exception {
/* 1865 */     String temp = "";
/* 1866 */     temp = temp + "<div class='row'>";
/* 1867 */     temp = temp + "<div class='col-md-3'></div>";
/* 1868 */     temp = temp + "<div class='col-md-6'>";
/* 1869 */     temp = temp + "<div class='box-insert-amadia'>";
/* 1870 */     temp = temp + "<div class='box box-primary'>";
/* 1871 */     temp = temp + "<div class='box-body'>";
/* 1872 */     temp = temp + "<table class='table '>";
/* 1873 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1874 */       Champ c = getListeChamp()[i];
/* 1875 */       String troisiemeTd = "";
/* 1876 */       if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 1877 */         c.setVisible(false);
/*      */       }
/* 1879 */       if (c.getVisible() == true) {
/*      */         
/* 1881 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 1882 */         temp = temp + "<tr>";
/* 1883 */         temp = temp + "<th><label for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + c.getAutre() + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label></th>";
/*      */         
/* 1885 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 1886 */           temp = temp + "<td>" + getListeChamp()[i].getInputHidden() + "</td>";
/* 1887 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + "') value=... />";
/* 1888 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } else {
/* 1890 */           temp = temp + "<td>" + getListeChamp()[i].getHtmlInsert() + "</td>";
/*      */         } 
/*      */         
/* 1893 */         if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/* 1894 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 1895 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } 
/* 1897 */         temp = temp + "</tr>";
/*      */       } 
/*      */     } 
/*      */     
/* 1901 */     temp = temp + "</table>";
/* 1902 */     temp = temp + "</div>";
/* 1903 */     temp = temp + "<div class='box-footer'>";
/* 1904 */     temp = temp + "<div class='box-footer borderless nopadding'>";
/* 1905 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 25px;' tabIndex='" + (getListeChamp()).length + '\001' + "'>Ajouter</button> ";
/* 1906 */     temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "'>R&eacute;initialiser</button>";
/* 1907 */     temp = temp + "</div></div></div></div></div>";
/* 1908 */     temp = temp + "<div class='col-md-3'></div>";
/* 1909 */     temp = temp + "</div>";
/* 1910 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTabIndex() throws Exception {
/* 1918 */     makeHtmlInsertTabIndexTemplate();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTabIndexTemplate() throws Exception {
/* 2088 */     String temp = "";
/*      */ 
/*      */     
/* 2091 */     if (getRubrique() == null) {
/* 2092 */       if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2093 */         List<Champ> listeChampInvisible = new ArrayList<>();
/* 2094 */         temp = temp + "<div class='row'>";
/* 2095 */         temp = temp + "<div class='col-md-4'></div>";
/* 2096 */         temp = temp + "<div class='col-md-4 cardradius'>";
/*      */ 
/*      */         
/* 2099 */         temp = temp + "<h1 class=\"box-title cardtitle \" align=\"left\">" + getTitre() + "</h1>";
/*      */         
/* 2101 */         temp = temp + "<div class='row' >"; int i;
/* 2102 */         for (i = 0; i < (getListeChamp()).length; i++) {
/* 2103 */           Champ c = getListeChamp()[i];
/*      */           
/* 2105 */           String troisiemeTd = "";
/* 2106 */           if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 2107 */             c.setVisible(false);
/*      */           }
/* 2109 */           if (c.getNom().compareToIgnoreCase("motsClesss") == 0) {
/* 2110 */             c.setVisible(false);
/*      */           }
/* 2112 */           if (c.getVisible() == true) {
/*      */             
/* 2114 */             String labelAutre = c.getAutre();
/* 2115 */             c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/*      */             
/* 2117 */             String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 2118 */             temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 2119 */             temp = temp + "<label class='input-label' for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + labelAutre + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label>";
/*      */             
/* 2121 */             if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2122 */               String autre = "";
/* 2123 */               if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 2124 */                 for (int j = 0; j < (c.getColFiltre()).length; j++) {
/* 2125 */                   autre = autre + "&" + c.getColFiltre()[j] + "=" + c.getValFiltre()[j];
/*      */                 }
/*      */               }
/* 2128 */               temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/* 2129 */               temp = temp + "<span class='input-span'>" + getListeChamp()[i].getInputHidden() + "</span>";
/* 2130 */               troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/* 2131 */               temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/* 2132 */               temp = temp + "</div>";
/*      */             }
/*      */             else {
/*      */               
/* 2136 */               temp = temp + "<span class='col-md-12 nopadding'>" + getListeChamp()[i].getHtmlInsert() + "</span>";
/*      */             } 
/* 2138 */             if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */               
/* 2140 */               troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 2141 */               temp = temp + "<span>" + troisiemeTd + "</span>";
/*      */             } 
/* 2143 */             temp = temp + "</div>";
/*      */           } 
/* 2145 */           if (!c.getVisible())
/*      */           {
/* 2147 */             listeChampInvisible.add(c);
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2153 */         temp = temp + "<div class='box-footer borderless nopadding'>";
/* 2154 */         temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2155 */         temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2156 */         temp = temp + "</div>";
/*      */         
/* 2158 */         temp = temp + "</div>";
/*      */         
/* 2160 */         temp = temp + "</div>";
/* 2161 */         temp = temp + "<div class='col-md-4'></div>";
/* 2162 */         temp = temp + "</div>";
/* 2163 */         for (i = 0; i < listeChampInvisible.size(); i++) {
/* 2164 */           temp = temp + "<input name='" + ((Champ)listeChampInvisible.get(i)).getNom() + "' type='hidden' class=" + ((Champ)listeChampInvisible.get(i)).getCss() + "  id=" + ((Champ)listeChampInvisible.get(i)).getNom() + " value='" + ((Champ)listeChampInvisible.get(i)).getValeur() + "' " + ((Champ)listeChampInvisible.get(i)).getAutre() + ">";
/*      */         }
/*      */       } else {
/*      */         
/* 2168 */         temp = temp + "<div class='col-md-12 cardradius' >";
/* 2169 */         temp = temp + "<div class='input-container' >";
/* 2170 */         List<Champ> listeChampInvisible = new ArrayList<>(); int i;
/* 2171 */         for (i = 0; i < (getListeChamp()).length; i++) {
/* 2172 */           Champ c = getListeChamp()[i];
/*      */           
/* 2174 */           String troisiemeTd = "";
/* 2175 */           if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 2176 */             c.setVisible(false);
/*      */           }
/* 2178 */           if (c.getNom().compareToIgnoreCase("motsClesss") == 0) {
/* 2179 */             c.setVisible(false);
/*      */           }
/* 2181 */           if (c.getVisible() == true) {
/*      */             
/* 2183 */             String labelAutre = c.getAutre();
/* 2184 */             c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/*      */             
/* 2186 */             String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 2187 */             temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 2188 */             temp = temp + "<label multi-lang class='input-label' for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + labelAutre + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label>";
/*      */             
/* 2190 */             if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2191 */               String autre = "";
/* 2192 */               if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 2193 */                 for (int j = 0; j < (c.getColFiltre()).length; j++) {
/* 2194 */                   autre = autre + "&" + c.getColFiltre()[j] + "=" + c.getValFiltre()[j];
/*      */                 }
/*      */               }
/* 2197 */               temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/* 2198 */               temp = temp + "<span class='input-span'>" + getListeChamp()[i].getInputHidden() + "</span>";
/* 2199 */               troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/* 2200 */               temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/* 2201 */               temp = temp + "</div>";
/*      */             }
/*      */             else {
/*      */               
/* 2205 */               temp = temp + "<span class='d-flex gap-2'>" + getListeChamp()[i].getHtmlInsert() + "</span>";
/*      */             } 
/* 2207 */             if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */               
/* 2209 */               troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 2210 */               temp = temp + "<span>" + troisiemeTd + "</span>";
/*      */             } 
/* 2212 */             temp = temp + "</div>";
/*      */           } 
/* 2214 */           if (!c.getVisible())
/*      */           {
/* 2216 */             listeChampInvisible.add(c);
/*      */           }
/*      */         } 
/* 2219 */         temp = temp + "</div>";
/*      */         
/* 2221 */         temp = temp + "<div class='box-footer borderless nopadding' style='margin-top: 1rem;'>";
/* 2222 */         temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2223 */         temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2224 */         temp = temp + "</div>";
/*      */         
/* 2226 */         temp = temp + "</div>";
/*      */         
/* 2228 */         for (i = 0; i < listeChampInvisible.size(); i++) {
/* 2229 */           temp = temp + "<input name='" + ((Champ)listeChampInvisible.get(i)).getNom() + "' type='hidden' class=" + ((Champ)listeChampInvisible.get(i)).getCss() + "  id=" + ((Champ)listeChampInvisible.get(i)).getNom() + " value='" + ((Champ)listeChampInvisible.get(i)).getValeur() + "' " + ((Champ)listeChampInvisible.get(i)).getAutre() + ">";
/*      */         }
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 2236 */       Set<String> champsAssignes = new HashSet<>();
/* 2237 */       for (Map.Entry<String, String[]> entry : getRubrique().entrySet()) {
/* 2238 */         for (String nomChamp : (String[])entry.getValue()) {
/* 2239 */           champsAssignes.add(nomChamp.toLowerCase());
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 2244 */       boolean hasAutres = false;
/* 2245 */       for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2246 */         Champ champ = getListeChamp()[i];
/* 2247 */         if (!champsAssignes.contains(champ.getNom().toLowerCase()) && champ.getVisible()) {
/* 2248 */           hasAutres = true;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */       
/* 2254 */       int nombreRubriques = getRubrique().size();
/* 2255 */       if (hasAutres) {
/* 2256 */         nombreRubriques++;
/*      */       }
/*      */ 
/*      */       
/* 2260 */       int indexRubrique = 0;
/* 2261 */       for (Map.Entry<String, String[]> entry : getRubrique().entrySet()) {
/* 2262 */         indexRubrique++;
/* 2263 */         String titreRubrique = entry.getKey();
/* 2264 */         String[] nomsChamps = entry.getValue();
/* 2265 */         boolean estDerniereRubrique = (indexRubrique == nombreRubriques);
/*      */         
/* 2267 */         temp = temp + "<div class='rubrique-section' style='margin-bottom: 25px;'>";
/* 2268 */         temp = temp + "<div class='rubrique-header' style='padding-top: 8px;'>";
/* 2269 */         temp = temp + "<h5 class='Body14pxSemiBold' >" + titreRubrique + "</h5>";
/* 2270 */         temp = temp + "</div>";
/*      */         
/* 2272 */         if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2273 */           temp = temp + "<div class='row'>";
/* 2274 */           temp = temp + "<div class='col-md-4'></div>";
/* 2275 */           temp = temp + "<div class='col-md-4 cardradius'>";
/* 2276 */           temp = temp + "<h1 class=\"box-title cardtitle \" align=\"left\">" + getTitre() + "</h1>";
/* 2277 */           temp = temp + "<div class='row' >";
/*      */         } else {
/* 2279 */           temp = temp + "<div class='col-md-12 cardradius' style='margin-bottom: 2em;'>";
/* 2280 */           temp = temp + "<div class='input-container' >";
/*      */         } 
/*      */ 
/*      */         
/* 2284 */         for (int j = 0; j < (getListeChamp()).length; j++) {
/* 2285 */           Champ c = getListeChamp()[j];
/*      */ 
/*      */           
/* 2288 */           boolean appartientRubrique = false;
/* 2289 */           for (String nomChamp : nomsChamps) {
/* 2290 */             if (c.getNom().equalsIgnoreCase(nomChamp)) {
/* 2291 */               appartientRubrique = true;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/* 2296 */           if (appartientRubrique) {
/* 2297 */             String troisiemeTd = "";
/* 2298 */             if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 2299 */               c.setVisible(false);
/*      */             }
/* 2301 */             if (c.getVisible() == true) {
/*      */               
/* 2303 */               String labelAutre = c.getAutre();
/* 2304 */               c.setAutre("tabindex='" + (j + 1) + "'" + c.getAutre());
/*      */               
/* 2306 */               String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 2307 */               temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 2308 */               temp = temp + "<label class='input-label' for='" + getListeChamp()[j].getLibelleAfficheAnnotation() + "' " + labelAutre + ">" + getListeChamp()[j].getLibelleAfficheAnnotation() + "</label>";
/*      */               
/* 2310 */               if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2311 */                 String autre = "";
/* 2312 */                 if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 2313 */                   for (int k = 0; k < (c.getColFiltre()).length; k++) {
/* 2314 */                     autre = autre + "&" + c.getColFiltre()[k] + "=" + c.getValFiltre()[k];
/*      */                   }
/*      */                 }
/* 2317 */                 temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/* 2318 */                 temp = temp + "<span class='input-span'>" + getListeChamp()[j].getInputHidden() + "</span>";
/* 2319 */                 troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/* 2320 */                 temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/* 2321 */                 temp = temp + "</div>";
/*      */               
/*      */               }
/* 2324 */               else if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2325 */                 temp = temp + "<span class='col-md-12 nopadding'>" + getListeChamp()[j].getHtmlInsert() + "</span>";
/*      */               } else {
/* 2327 */                 temp = temp + "<span class='d-flex gap-2'>" + getListeChamp()[j].getHtmlInsert() + "</span>";
/*      */               } 
/*      */               
/* 2330 */               if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/* 2331 */                 troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 2332 */                 temp = temp + "<span>" + troisiemeTd + "</span>";
/*      */               } 
/* 2334 */               temp = temp + "</div>";
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 2340 */         if (estDerniereRubrique) {
/* 2341 */           if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2342 */             temp = temp + "<div class='box-footer borderless nopadding'>";
/* 2343 */             temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2344 */             temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2345 */             temp = temp + "</div>";
/* 2346 */             temp = temp + "</div>";
/* 2347 */             temp = temp + "</div>";
/* 2348 */             temp = temp + "<div class='col-md-4'></div>";
/* 2349 */             temp = temp + "</div>";
/*      */           } else {
/* 2351 */             temp = temp + "</div>";
/* 2352 */             temp = temp + "<div class='box-footer borderless nopadding' style='margin-top: 1rem;'>";
/* 2353 */             temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2354 */             temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2355 */             temp = temp + "</div>";
/* 2356 */             temp = temp + "</div>";
/*      */           }
/*      */         
/*      */         }
/* 2360 */         else if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2361 */           temp = temp + "</div>";
/* 2362 */           temp = temp + "</div>";
/* 2363 */           temp = temp + "<div class='col-md-4'></div>";
/* 2364 */           temp = temp + "</div>";
/*      */         } else {
/* 2366 */           temp = temp + "</div>";
/* 2367 */           temp = temp + "</div>";
/*      */         } 
/*      */ 
/*      */         
/* 2371 */         temp = temp + "</div>";
/*      */       } 
/*      */ 
/*      */       
/* 2375 */       if (hasAutres) {
/* 2376 */         temp = temp + "<div class='rubrique-section' style='margin-bottom: 25px;'>";
/* 2377 */         temp = temp + "<div class='rubrique-header' style='padding-top: 8px;'>";
/* 2378 */         temp = temp + "<h5 class='Body14pxSemiBold' >Autres</h5>";
/* 2379 */         temp = temp + "</div>";
/*      */         
/* 2381 */         if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2382 */           temp = temp + "<div class='row'>";
/* 2383 */           temp = temp + "<div class='col-md-4'></div>";
/* 2384 */           temp = temp + "<div class='col-md-4 cardradius'>";
/* 2385 */           temp = temp + "<h1 class=\"box-title cardtitle \" align=\"left\">" + getTitre() + "</h1>";
/* 2386 */           temp = temp + "<div class='row' >";
/*      */         } else {
/* 2388 */           temp = temp + "<div class='col-md-12 cardradius' >";
/* 2389 */           temp = temp + "<div class='input-container' >";
/*      */         } 
/*      */ 
/*      */         
/* 2393 */         for (int j = 0; j < (getListeChamp()).length; j++) {
/* 2394 */           Champ c = getListeChamp()[j];
/*      */           
/* 2396 */           if (!champsAssignes.contains(c.getNom().toLowerCase()) && c.getVisible()) {
/* 2397 */             String troisiemeTd = "";
/* 2398 */             if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 2399 */               c.setVisible(false);
/*      */             }
/* 2401 */             if (c.getVisible() == true) {
/*      */               
/* 2403 */               String labelAutre = c.getAutre();
/* 2404 */               c.setAutre("tabindex='" + (j + 1) + "'" + c.getAutre());
/*      */               
/* 2406 */               String classCssInputContainer = c.getEstMoitier() ? "form-input w-25" : "form-input";
/* 2407 */               temp = temp + "<div class='" + classCssInputContainer + "'>";
/* 2408 */               temp = temp + "<label class='input-label' for='" + getListeChamp()[j].getLibelleAfficheAnnotation() + "' " + labelAutre + ">" + getListeChamp()[j].getLibelleAfficheAnnotation() + "</label>";
/*      */               
/* 2410 */               if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2411 */                 String autre = "";
/* 2412 */                 if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 2413 */                   for (int k = 0; k < (c.getColFiltre()).length; k++) {
/* 2414 */                     autre = autre + "&" + c.getColFiltre()[k] + "=" + c.getValFiltre()[k];
/*      */                   }
/*      */                 }
/* 2417 */                 temp = temp + "<div class='d-flex gp-2 col-md-12 nopadding'>";
/* 2418 */                 temp = temp + "<span class='input-span'>" + getListeChamp()[j].getInputHidden() + "</span>";
/* 2419 */                 troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=... />";
/* 2420 */                 temp = temp + "<span style='text-align:right;' class=''>" + troisiemeTd + "</span>";
/* 2421 */                 temp = temp + "</div>";
/*      */               
/*      */               }
/* 2424 */               else if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2425 */                 temp = temp + "<span class='col-md-12 nopadding'>" + getListeChamp()[j].getHtmlInsert() + "</span>";
/*      */               } else {
/* 2427 */                 temp = temp + "<span class='d-flex gap-2'>" + getListeChamp()[j].getHtmlInsert() + "</span>";
/*      */               } 
/*      */               
/* 2430 */               if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/* 2431 */                 troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 2432 */                 temp = temp + "<span>" + troisiemeTd + "</span>";
/*      */               } 
/* 2434 */               temp = temp + "</div>";
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 2439 */         if ((getListeChamp()).length < 10 && getNbColonne() < 2) {
/* 2440 */           temp = temp + "<div class='box-footer borderless nopadding'>";
/* 2441 */           temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2442 */           temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;margin-top: 1rem;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2443 */           temp = temp + "</div>";
/* 2444 */           temp = temp + "</div>";
/* 2445 */           temp = temp + "</div>";
/* 2446 */           temp = temp + "<div class='col-md-4'></div>";
/* 2447 */           temp = temp + "</div>";
/*      */         } else {
/* 2449 */           temp = temp + "</div>";
/* 2450 */           temp = temp + "<div class='box-footer borderless nopadding' style='margin-top: 1rem;'>";
/* 2451 */           temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 0;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2452 */           temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2453 */           temp = temp + "</div>";
/* 2454 */           temp = temp + "</div>";
/*      */         } 
/*      */         
/* 2457 */         temp = temp + "</div>";
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2462 */     temp = temp + getHtmlAutocomplete();
/*      */     
/* 2464 */     temp = temp + getHtmlChampInvisible();
/* 2465 */     setHtmlInsert(temp);
/*      */   }
/*      */   
/*      */   public void makeHtmlInsertSimple() throws Exception {
/* 2469 */     String temp = "";
/* 2470 */     int nb2 = (getListeChamp()).length / 2;
/* 2471 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2472 */       Champ c = getListeChamp()[i];
/* 2473 */       String troisiemeTd = "";
/* 2474 */       if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 2475 */         c.setVisible(false);
/*      */       }
/* 2477 */       if (c.getVisible() == true) {
/*      */         
/* 2479 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 2480 */         temp = temp + "<div class=\"form-group col-lg-4 col-md-6 col-sm-6 btn-group-container p-1\">";
/*      */         
/* 2482 */         temp = temp + "<label class='apj-label' for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + c.getAutre() + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label>";
/*      */         
/* 2484 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2485 */           String autre = "";
/* 2486 */           if (c.getColFiltre() != null && c.getValFiltre() != null) {
/* 2487 */             for (int j = 0; j < (c.getColFiltre()).length; j++) {
/* 2488 */               autre = autre + "&" + c.getColFiltre()[j] + "=" + c.getValFiltre()[j];
/*      */             }
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 2494 */           troisiemeTd = "<div class=\"apj-pop-up-container\">";
/* 2495 */           troisiemeTd = troisiemeTd + getListeChamp()[i].getInputHidden();
/*      */ 
/*      */           
/* 2498 */           troisiemeTd = troisiemeTd + "<input name='choix' type='button' class='apj-pop-up btn btn-apj-primary' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + autre + "') value=\"...\" />";
/* 2499 */           troisiemeTd = troisiemeTd + "</div>";
/* 2500 */           temp = temp + troisiemeTd;
/*      */         } else {
/* 2502 */           temp = temp + getListeChamp()[i].getHtmlInsert();
/*      */         } 
/* 2504 */         if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */           
/* 2506 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 2507 */           temp = temp + troisiemeTd;
/*      */         } 
/* 2509 */         temp = temp + "</div>";
/*      */       } 
/*      */     } 
/*      */     
/* 2513 */     temp = temp + "<div class=\"form-group p-1 col-lg-12 col-md-12 col-sm-12 d-flex justify-content-end align-items-center filter-option \">";
/* 2514 */     temp = temp + "<button type='reset' name='Submit2' class='btn btn-apj-primary' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 2515 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-apj-secondary' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 2516 */     temp = temp + "</div>";
/*      */     
/* 2518 */     temp = temp + getHtmlAutocomplete();
/*      */     
/* 2520 */     temp = temp + getHtmlChampInvisible();
/* 2521 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArrayList<Champ> getChampInvisible() {
/* 2531 */     ArrayList<Champ> lc = new ArrayList<>();
/* 2532 */     for (Champ c : getListeChamp()) {
/*      */       
/* 2534 */       if (!c.getVisible()) lc.add(c); 
/*      */     } 
/* 2536 */     return lc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlChampInvisible() throws Exception {
/* 2545 */     String retour = "";
/* 2546 */     ArrayList<Champ> lc = getChampInvisible();
/* 2547 */     for (Champ c : lc)
/*      */     {
/* 2549 */       retour = retour + c.getHtml();
/*      */     }
/* 2551 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlAutocomplete() throws Exception {
/* 2559 */     String retour = "<script>";
/* 2560 */     if ((getListeChamp()).length > 0) {
/* 2561 */       Map<String, String> map = new HashMap<>();
/* 2562 */       for (int j = 0; j < (getListeChamp()).length; j++) {
/* 2563 */         Champ cTemp = getListeChamp()[j];
/* 2564 */         if (cTemp.getValeur_ac() != null) {
/* 2565 */           map.put("data_" + cTemp.getNom(), cTemp.getValeur_ac());
/*      */         }
/*      */       } 
/*      */       
/* 2569 */       for (Map.Entry<String, String> me : map.entrySet()) {
/* 2570 */         retour = retour + "var " + me.getKey() + " = " + me.getValue() + "; \n";
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2575 */     retour = retour + " jQuery(document).ready(function () {";
/*      */     
/* 2577 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2578 */       Champ c = getListeChamp()[i];
/*      */       
/* 2580 */       if (c.getValeur_ac() != null && c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2581 */         String nameInput = "";
/* 2582 */         String[] valColonne = c.getNom().split("_");
/* 2583 */         if (valColonne.length > 1 && Utilitaire.checkNumber(valColonne[1])) {
/* 2584 */           nameInput = valColonne[0] + "libelle_" + valColonne[1];
/*      */         } else {
/* 2586 */           nameInput = c.getNom() + "libelle";
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2602 */         retour = retour + "$(document).on('keydown', '#" + nameInput + "', function (e) {\n            var keyCode = e.keyCode || e.which;\n            if ((keyCode == 9 || keyCode == 13)) {\n                var prest = $('#" + nameInput + "').val();\n                if (prest != null && prest.trim() != \"\") {\n                    var temp = prest.split(\"::\");\n                    $('#" + nameInput + "').val(temp[0].trim());\n                }\n\n            } else {\n                $('#" + nameInput + "').autocomplete({\n                    source: function (request, response) {\n                         var matches = $.map(data_" + c.getNom() + ", function (acItem) {\n                            if (acItem.toUpperCase().indexOf(request.term.toUpperCase()) === 0) {\n                                return acItem;\n                            }\n                        });\n                        response(matches);\n                    },\n                    minLength: 0,\n                    select: function (e, ui) {\n                        var selectedObj = ui.item;\n                        var prest = selectedObj.value;\n                        var temp = prest.split(\"::\");\n                        var compte = temp[1].trim();\n$('#" + nameInput + "').focusout(function() {                         $('#" + nameInput + "').val(compte);\n                        console.log(compte);\n                        console.log(selectedObj);\n                        console.log(prest);\n                        console.log(temp);\n                        document.querySelector('input[name=\"" + nameInput + "auto\"]').value = compte;\n});                    }\n                });\n            }\n        });";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/* 2627 */       else if (c.getValeur_ac() != null) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2661 */         retour = retour + "$(document).on('keydown', '#" + c.getNom() + "', function (e) {\n            var keyCode = e.keyCode || e.which;\n            if ((keyCode == 9 || keyCode == 13)) {\n                var prest = $('#" + c.getNom() + "').val();\n                if (prest != null && prest.trim() != \"\") {\n                    var temp = prest.split(\"::\");\n                    $('#" + c.getNom() + "').val(temp[0].trim());\n                }\n\n            } else {\n                $('#" + c.getNom() + "').autocomplete({\n                    source: function (request, response) {\n                        var matches = $.map(data_" + c.getNom() + ", function (acItem) {\n                            if (acItem.toUpperCase().indexOf(request.term.toUpperCase()) === 0) {\n                                return acItem;\n                            }\n                        });\n                        response(matches);\n                    },\n                    minLength: 0,\n                    select: function (e, ui) {\n                        var selectedObj = ui.item;\n                        var prest = selectedObj.value;\n                        var temp = prest.split(\"::\");\n                        var compte = temp[1].trim();\n$('#" + c.getNom() + "').focusout(function() {                         $('#" + c.getNom() + "').val(compte);\n                        console.log(compte);\n                        console.log(selectedObj);\n                        console.log(prest);\n                        console.log(temp);\n                        document.querySelector('input[name=\"" + c.getNom() + "auto\"]').value = compte;\n});                    }\n                });\n            }\n        });";
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2667 */       retour = retour + c.getAutocompleteDynamiqueJs();
/*      */     } 
/* 2669 */     retour = retour + "}); </script>";
/*      */ 
/*      */     
/* 2672 */     return retour;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlUpdateTableauIndex() throws Exception {
/* 2756 */     String temp = "";
/* 2757 */     temp = temp + "<div class='row'>";
/* 2758 */     temp = temp + "<div class='row col-md-12'>";
/* 2759 */     temp = temp + "<div class='box'>";
/* 2760 */     temp = temp + "<div class='box box-primary'>";
/* 2761 */     temp = temp + "<div class='box-body'>";
/* 2762 */     temp = temp + "<table class=\"table \">";
/* 2763 */     temp = temp + "<tr>";
/* 2764 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2765 */       Champ c = getListeChamp()[i];
/* 2766 */       if (c.getVisible() == true) {
/*      */         
/* 2768 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 2769 */         temp = temp + "<th style='background-color:#103a8e'><label for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + c.getAutre() + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label></th>";
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2778 */     temp = temp + "</tr>";
/* 2779 */     for (int iLigne = 0; iLigne < getNbLigne(); iLigne++) {
/* 2780 */       String troisiemeTd = "";
/* 2781 */       temp = temp + "<tr>";
/*      */ 
/*      */       
/* 2784 */       for (int iCol = 0; iCol < (getListeChamp()).length; iCol++) {
/* 2785 */         Champ ch = getListeChamp()[iCol];
/*      */         
/* 2787 */         temp = temp + "<td>" + getListeChampTableau()[iLigne][iCol].getHtmlTableauInsert(iLigne) + "</td>";
/* 2788 */         if (ch.getPageAppel() != null && ch.getPageAppel().compareToIgnoreCase("") != 0) {
/* 2789 */           troisiemeTd = "<input name='choix' type='button' class='submit btnheight' onclick=pagePopUp('" + ch.getPageAppel() + "?champReturn=" + ch.getNom() + "_" + iLigne + "') value=... />";
/* 2790 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } 
/* 2792 */         if (ch.getTypeData() != null && ch.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */           
/* 2794 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/*      */ 
/*      */           
/* 2797 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } 
/*      */       } 
/* 2800 */       temp = temp + "</tr>";
/*      */     } 
/* 2802 */     temp = temp + "</table>";
/* 2803 */     temp = temp + "</div>";
/* 2804 */     temp = temp + "<div class='box-footer'>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2820 */     temp = temp + "<div class='box-footer borderless nopadding'>";
/* 2821 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-success pull-right' style='margin-right: 25px;' tabIndex='" + (getListeChamp()).length + '\001' + "'>Modifier</button> ";
/* 2822 */     temp = temp + "</div>";
/* 2823 */     temp = temp + "</div>";
/* 2824 */     temp = temp + "</div>";
/* 2825 */     temp = temp + "</div>";
/* 2826 */     temp = temp + "</div>";
/* 2827 */     temp = temp + "</div>";
/* 2828 */     setHtmlTableauInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBoutonsValiderAnnulerTabIndex() {
/* 2835 */     String temp = "";
/* 2836 */     temp = temp + "<input type='submit' name='Submit2' value='valider' class='submit' tabIndex='" + (getListeChamp()).length + '\001' + "'>";
/* 2837 */     temp = temp + "<input type='reset' name='Submit2' value='Annuler' class='submit' tabIndex='" + (getListeChamp()).length + '\002' + "'>";
/* 2838 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getListeCritereString() {
/* 2845 */     String retour = "";
/* 2846 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2847 */       Champ temp = getListeChamp()[i];
/* 2848 */       String valeur = temp.getValeur();
/* 2849 */       if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2850 */         valeur = Utilitaire.remplacePourcentage(valeur);
/*      */       }
/* 2852 */       retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */     } 
/* 2854 */     if (getChampGroupe() != null) {
/* 2855 */       for (int j = 0; j < (getChampGroupe()).length; j++) {
/* 2856 */         Champ temp = getChampGroupe()[j];
/* 2857 */         String valeur = temp.getValeur();
/* 2858 */         if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2859 */           valeur = Utilitaire.remplacePourcentage(valeur);
/*      */         }
/* 2861 */         retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */       } 
/*      */     }
/* 2864 */     if (getChampTableauAff() != null) {
/* 2865 */       for (int j = 0; j < (getChampTableauAff()).length; j++) {
/* 2866 */         Champ temp = getChampTableauAff()[j];
/* 2867 */         String valeur = temp.getValeur();
/* 2868 */         if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2869 */           valeur = Utilitaire.remplacePourcentage(valeur);
/*      */         }
/* 2871 */         retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */       } 
/*      */     }
/* 2874 */     return retour;
/*      */   }
/*      */   
/*      */   public String getListeCritereStringCheckbox(PageRecherche pr) {
/* 2878 */     String retour = "";
/* 2879 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 2880 */       Champ temp = getListeChamp()[i];
/* 2881 */       if (temp.getEstMultiple()) {
/* 2882 */         String[] valeurs = pr.getReq().getParameterValues(temp.getNom());
/* 2883 */         if (valeurs != null && valeurs.length > 0 && !valeurs[0].isEmpty()) {
/* 2884 */           for (int j = 0; j < valeurs.length; j++) {
/* 2885 */             retour = retour + "&" + temp.getNom() + "=" + valeurs[j];
/*      */           }
/*      */         }
/*      */       } else {
/*      */         
/* 2890 */         String valeur = temp.getValeur();
/* 2891 */         if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2892 */           valeur = Utilitaire.remplacePourcentage(valeur);
/*      */         }
/* 2894 */         retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */       } 
/*      */     } 
/* 2897 */     if (getChampGroupe() != null) {
/* 2898 */       for (int j = 0; j < (getChampGroupe()).length; j++) {
/* 2899 */         Champ temp = getChampGroupe()[j];
/* 2900 */         String valeur = temp.getValeur();
/* 2901 */         if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2902 */           valeur = Utilitaire.remplacePourcentage(valeur);
/*      */         }
/* 2904 */         retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */       } 
/*      */     }
/* 2907 */     if (getChampTableauAff() != null) {
/* 2908 */       for (int j = 0; j < (getChampTableauAff()).length; j++) {
/* 2909 */         Champ temp = getChampTableauAff()[j];
/* 2910 */         String valeur = temp.getValeur();
/* 2911 */         if (temp.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeTexte) == 0) {
/* 2912 */           valeur = Utilitaire.remplacePourcentage(valeur);
/*      */         }
/* 2914 */         retour = retour + "&" + temp.getNom() + "=" + valeur;
/*      */       } 
/*      */     }
/* 2917 */     return retour;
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
/*      */   public void getAllDataFille(Connection c) throws Exception {
/* 2929 */     Champ[] champfle = ListeColonneTable.getFromListe(getObjet(), c);
/* 2930 */     int nbChampFille = champfle.length;
/* 2931 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/*      */       
/* 2933 */       if (i < nbChampFille) {
/*      */         
/* 2935 */         getListeChamp()[i].findData(c);
/* 2936 */         getListeChamp()[i].findDataAutoComplete(c);
/* 2937 */         getListeChamp()[i].findAutocompleteDisplayValue(c);
/*      */       }
/*      */       else {
/*      */         
/* 2941 */         getListeChamp()[i].setBase(getListeChamp()[i % nbChampFille].getBase());
/* 2942 */         getListeChamp()[i].setTab_ac(getListeChamp()[i % nbChampFille].getTab_ac());
/* 2943 */         getListeChamp()[i].findAutocompleteDisplayValue(c);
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
/*      */   public void getAllData(Connection c) throws Exception {
/* 2955 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/*      */       
/* 2957 */       if (!isEstFille()) {
/*      */         
/* 2959 */         getListeChamp()[i].findData(c);
/* 2960 */         getListeChamp()[i].findDataAutoComplete(c);
/* 2961 */         getListeChamp()[i].findAutocompleteDisplayValue(c);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getListeChamp() {
/* 3006 */     return this.listeChamp;
/*      */   }
/*      */   
/*      */   public void setListeChamp(Champ[] listeChamp) {
/* 3010 */     this.listeChamp = listeChamp;
/* 3011 */     for (Champ c : listeChamp) {
/* 3012 */       c.setFormulaire(this);
/*      */     }
/*      */   }
/*      */   
/*      */   public void ajouterLignes(int nombreLigne) throws Exception {
/* 3017 */     if (this.listeChamp == null || this.listeChamp.length == 0 || getNbLigne() <= 0 || nombreLigne <= 0) {
/*      */       return;
/*      */     }
/* 3020 */     int nombreChampsParLigne = getNombreChampsParLigne();
/* 3021 */     Champ[] champs = new Champ[this.listeChamp.length + nombreLigne * nombreChampsParLigne];
/* 3022 */     System.arraycopy(this.listeChamp, 0, champs, 0, this.listeChamp.length);
/* 3023 */     int premiereLigne = getNbLigne();
/* 3024 */     for (int ligne = premiereLigne; ligne < premiereLigne + nombreLigne; ligne++) {
/* 3025 */       int ligneSource = ligne % premiereLigne;
/* 3026 */       for (int colonne = 0; colonne < nombreChampsParLigne; colonne++) {
/* 3027 */         Champ source = this.listeChamp[ligneSource * nombreChampsParLigne + colonne];
/* 3028 */         String nom = source.getNom().substring(0, source.getNom().lastIndexOf('_')) + "_" + ligne;
/* 3029 */         champs[this.listeChamp.length + (ligne - premiereLigne) * nombreChampsParLigne + colonne] = source.copierConfiguration(nom);
/*      */       } 
/*      */     } 
/* 3032 */     setListeChamp(champs);
/* 3033 */     setNbLigne(premiereLigne + nombreLigne);
/*      */   }
/*      */   
/*      */   private int getNombreChampsParLigne() {
/* 3037 */     return this.listeChamp.length / getNbLigne();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[][] getListeChampTableau() {
/* 3044 */     return this.listeChampTableau;
/*      */   }
/*      */   
/*      */   public void setListeChampTableau(Champ[][] listeChamp) {
/* 3048 */     this.listeChampTableau = listeChamp;
/*      */   }
/*      */   
/*      */   public void setId(String id) {
/* 3052 */     this.id = id;
/*      */   }
/*      */   
/*      */   public String getId() {
/* 3056 */     return this.id;
/*      */   }
/*      */   
/*      */   public void setNbRangee(int nbRangee) {
/* 3060 */     this.nbRangee = nbRangee;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNbRangee() {
/* 3066 */     return this.nbRangee;
/*      */   }
/*      */   
/*      */   public void setHtml(String html) {
/* 3070 */     this.html = html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() throws Exception {
/* 3079 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 3080 */       makeHtml();
/*      */     }
/* 3082 */     return this.html + getHtmlChampCacheSupplementaire();
/*      */   }
/*      */   
/*      */   public void setTailleTableau(String tailleTableau) {
/* 3086 */     this.tailleTableau = tailleTableau;
/*      */   }
/*      */   
/*      */   public String getTailleTableau() {
/* 3090 */     return this.tailleTableau;
/*      */   }
/*      */   
/*      */   public void setCssTableau(String cssTableau) {
/* 3094 */     this.cssTableau = cssTableau;
/*      */   }
/*      */   
/*      */   public String getCssTableau() {
/* 3098 */     return this.cssTableau;
/*      */   }
/*      */   
/*      */   public void setObjet(ClassMAPTable objet) {
/* 3102 */     this.objet = objet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getObjet() {
/* 3109 */     return this.objet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCrtFormu(Champ[] crtFormu) {
/* 3116 */     this.crtFormu = crtFormu;
/* 3117 */     if (crtFormu != null) {
/* 3118 */       for (Champ c : crtFormu) {
/* 3119 */         c.setFormulaire(this);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getCrtFormu() {
/* 3128 */     return this.crtFormu;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNbIntervalle(int nbIntervalle) {
/* 3136 */     this.nbIntervalle = nbIntervalle;
/*      */   }
/*      */   
/*      */   public int getNbIntervalle() {
/* 3140 */     return this.nbIntervalle;
/*      */   }
/*      */   
/*      */   public void setHtmlTri(String htmlTri) {
/* 3144 */     this.htmlTri = htmlTri;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTri() throws Exception {
/* 3153 */     if (this.htmlTri == null || this.htmlTri.compareToIgnoreCase("") == 0) {
/* 3154 */       makeHtmlTri();
/*      */     }
/* 3156 */     return this.htmlTri;
/*      */   }
/*      */   
/*      */   public void setHtmlButton(String htmlButton) {
/* 3160 */     this.htmlButton = htmlButton;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlButton() {
/* 3168 */     return this.htmlButton;
/*      */   }
/*      */   
/*      */   public void setHtmlInsert(String htmlInsert) {
/* 3172 */     this.htmlInsert = htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlInsertTemplate() throws Exception {
/* 3182 */     if (this.htmlInsert == null || this.htmlInsert.compareToIgnoreCase("") == 0) {
/* 3183 */       makeHtmlInsertTemplate();
/*      */     }
/* 3185 */     return this.htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlInsert() throws Exception {
/* 3195 */     return getHtmlInsertTemplate();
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
/*      */   public String getHtmlAdd() throws Exception {
/* 3216 */     if (this.htmlInsert == null || this.htmlInsert.compareToIgnoreCase("") == 0) {
/* 3217 */       makeHtmlInsert();
/*      */     }
/* 3219 */     return this.htmlInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTableauInsert() throws Exception {
/* 3228 */     return getHtmlTableauInsertTemplate();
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
/*      */   public String getHtmlTableauInsertTemplate() throws Exception {
/* 3250 */     if (this.htmlTableauInsert == null || this.htmlTableauInsert.compareToIgnoreCase("") == 0) {
/* 3251 */       makeHtmlInsertTemplate();
/*      */     }
/* 3253 */     return this.htmlTableauInsert;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHtmlTableauInsert(String htmlTableauInsert) {
/* 3261 */     this.htmlTableauInsert = htmlTableauInsert;
/*      */   }
/*      */   
/*      */   public void setChampGroupe(Champ[] champGroupe) {
/* 3265 */     this.champGroupe = champGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getChampGroupe() {
/* 3273 */     return this.champGroupe;
/*      */   }
/*      */   
/*      */   public void setHtmlGroupe(String htmlGroupe) {
/* 3277 */     this.htmlGroupe = htmlGroupe;
/*      */   }
/*      */   
/*      */   public String getHtmlGroupe() {
/* 3281 */     return this.htmlGroupe;
/*      */   }
/*      */   
/*      */   public Champ[] getChampTableauAff() {
/* 3285 */     return this.champTableauAff;
/*      */   }
/*      */   
/*      */   public void setChampTableauAff(Champ[] champTableauAff) {
/* 3289 */     this.champTableauAff = champTableauAff;
/*      */   }
/*      */   
/*      */   public String getHtmlTableauAff() {
/* 3293 */     return this.htmlTableauAff;
/*      */   }
/*      */   
/*      */   public void setHtmlTableauAff(String htmlTableauAff) {
/* 3297 */     this.htmlTableauAff = htmlTableauAff;
/*      */   }
/*      */   
/*      */   public void setCssClass(String cssClass) {
/* 3301 */     this.cssClass = cssClass;
/*      */   }
/*      */   
/*      */   public String getCssClass() {
/* 3305 */     return this.cssClass;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertCommande() throws Exception {
/* 3313 */     String temp = "";
/* 3314 */     temp = temp + "<div class='row'>";
/* 3315 */     temp = temp + "<div class='insertFormulaire'>";
/* 3316 */     temp = temp + "<div>";
/* 3317 */     temp = temp + "<div class='box box-primary'>";
/* 3318 */     temp = temp + "<div class='box-body'>";
/* 3319 */     temp = temp + "<table class=\"table \">";
/*      */ 
/*      */     
/* 3322 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 3323 */       Champ c = getListeChamp()[i];
/*      */       
/* 3325 */       String troisiemeTd = "";
/* 3326 */       if (c.getNom().compareToIgnoreCase("iduser") == 0) {
/* 3327 */         c.setVisible(false);
/*      */       }
/* 3329 */       if (c.getVisible() == true) {
/*      */         
/* 3331 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 3332 */         temp = temp + "<tr>";
/* 3333 */         temp = temp + "<th><label for='" + getListeChamp()[i].getLibelleAfficheAnnotation() + "' " + c.getAutre() + ">" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</label></th>";
/*      */         
/* 3335 */         if (c.getPageAppel() != null && c.getPageAppel().compareToIgnoreCase("") != 0) {
/* 3336 */           temp = temp + "<td>" + getListeChamp()[i].getInputHidden() + "</td>";
/* 3337 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + c.getPageAppel() + "?champReturn=" + c.getChampReturn() + "&apresLienPageAppel=" + c.getApresLienPageappel() + "') value=... />";
/* 3338 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } else {
/* 3340 */           temp = temp + "<td>" + getListeChamp()[i].getHtmlInsert() + "</td>";
/*      */         } 
/* 3342 */         if (c.getTypeData() != null && c.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/*      */           
/* 3344 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 3345 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/*      */         } 
/* 3347 */         temp = temp + "</tr>";
/*      */       } 
/*      */     } 
/*      */     
/* 3351 */     temp = temp + "</table>";
/* 3352 */     temp = temp + "</div>";
/* 3353 */     temp = temp + "<div class='box-footer'>";
/* 3354 */     temp = temp + "<div class='box-footer borderless nopadding'>";
/* 3355 */     temp = temp + "</div>";
/* 3356 */     temp = temp + "</div>";
/* 3357 */     temp = temp + "</div>";
/* 3358 */     temp = temp + "</div>";
/* 3359 */     temp = temp + "</div>";
/* 3360 */     temp = temp + "</div>";
/* 3361 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTableauIndex() throws Exception {
/* 3368 */     makeHtmlInsertTableauIndexTemplate();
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTableauIndexTemplate() throws Exception {
/* 3510 */     String temp = "";
/* 3511 */     String acstring = "";
/* 3512 */     temp = temp + "<div id='butfillejsp'>";
/*      */     
/* 3514 */     temp = temp + "<div class='col-md-12 cardradius' style='background: white;padding: 15px;margin-top: 20px;'>";
/* 3515 */     temp = temp + getUploadForm();
/* 3516 */     temp = temp + "<h1 class=\"box-title cardtitle \" align=\"left\">" + getTitre() + "</h1>";
/*      */     
/* 3518 */     temp = temp + "<input id='nbrLigne' name='nbrLigne' type='hidden' value='" + getNbLigne() + "'/>";
/* 3519 */     temp = temp + "<input name='indexMultiple' id='indexMultiple' type='hidden' value='" + getNbLigne() + "'/>";
/* 3520 */     temp = temp + "<div class='table-container nopadding borderless'>";
/* 3521 */     temp = temp + "<table class='table ' style=\"margin-top: 15px;\">";
/* 3522 */     temp = temp + "<thead>";
/* 3523 */     temp = temp + "<tr>";
/*      */     
/* 3525 */     String[] colonne = null;
/* 3526 */     if (getColOrdre() != null) { colonne = getColOrdre(); }
/*      */     
/*      */     else
/*      */     
/* 3530 */     { Champ[] champfle = ListeColonneTable.getFromListe(getObjet(), null);
/* 3531 */       colonne = new String[champfle.length];
/* 3532 */       for (int j = 0; j < champfle.length; j++)
/*      */       {
/* 3534 */         colonne[j] = champfle[j].getNomColonne();
/*      */       } }
/*      */     
/* 3537 */     for (int i = 0; i < colonne.length; i++) {
/*      */       
/* 3539 */       Champ c = getChamp(colonne[i] + "_" + Character.MIN_VALUE);
/* 3540 */       if (i == 0)
/* 3541 */         temp = temp + "<th class='contenuetable ' style=' text-align: center' colspan='1'><input onclick=\"CocheToutCheckbox(this, '" + getCheckBoxName() + "')\" type=\"checkbox\"></th>"; 
/* 3542 */       if (c.getVisible() == true) {
/* 3543 */         String labelAutre = c.getAutre();
/* 3544 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 3545 */         if (c.getLibelleAfficheAnnotation().equalsIgnoreCase("image")) c.setTaille(10); 
/* 3546 */         if (c.getTaille() > 0) temp = temp + "<th class='contenuetable ' style=' width: " + c.getTaille() + "%;' colspan='1'><label for='" + c.getNom() + "' " + labelAutre + " multi-lang >" + c.getLibelleAfficheAnnotation() + "</label></th>"; 
/* 3547 */         if (!c.getNom().contains("motsClesss")) temp = temp + "<th class='contenuetable ' style='color:white;' colspan='1'><label for='" + c.getNom() + "' " + labelAutre + " multi-lang >" + c.getLibelleAfficheAnnotation() + "</label></th>"; 
/*      */       } 
/* 3549 */       if (i == colonne.length - 1) {
/* 3550 */         temp = temp + "<th style='color:white;' colspan='1'></th>";
/*      */       }
/*      */     } 
/* 3553 */     temp = temp + "</tr>";
/* 3554 */     temp = temp + "</thead>";
/* 3555 */     temp = temp + "<tbody id='ajout_multiple_ligne'>";
/*      */     
/* 3557 */     for (int iLigne = 0; iLigne < getNbLigne(); iLigne++) {
/* 3558 */       String idFille = "";
/* 3559 */       String liendelete = "#";
/* 3560 */       acstring = acstring + getHtmlAutocomplete(iLigne);
/* 3561 */       String troisiemeTd = "";
/* 3562 */       temp = temp + "<tr id='ligne-multiple-" + iLigne + "'>";
/* 3563 */       temp = temp + "<td style=\"text-align: center;vertical-align: middle;\" align=center>";
/* 3564 */       if (isCheckAuto() && iLigne <= getNbrCheck() - 1) {
/* 3565 */         temp = temp + "<input type='checkbox' value='" + iLigne + "' name='" + getCheckBoxName() + "' id='checkbox" + iLigne + "' checked/>";
/*      */       } else {
/*      */         
/* 3568 */         temp = temp + "<input type='checkbox' value='" + iLigne + "' name='" + getCheckBoxName() + "' id='checkbox" + iLigne + "'/>";
/*      */       } 
/* 3570 */       temp = temp + "</td>";
/* 3571 */       if (isEstFille() && 
/* 3572 */         getDataFille() != null && iLigne < (getDataFille()).length) {
/* 3573 */         ClassMAPTable t = getDataFille()[iLigne];
/* 3574 */         if (t != null)
/* 3575 */           idFille = t.getTuppleID(); 
/* 3576 */         liendelete = "module.jsp?but=apresTarif.jsp&amp;id=" + idFille + "&amp;acte=delete&amp;bute=" + getApres() + "&rajoutLienFormu=" + getRajoutLien() + "&amp;classe=" + getObjet().getClassName();
/*      */       } 
/*      */ 
/*      */       
/* 3580 */       for (int iCol = 0; iCol < colonne.length; iCol++) {
/*      */         
/* 3582 */         Champ ch = getChamp(colonne[iCol] + "_" + iLigne);
/*      */         
/* 3584 */         if (ch.getPageAppel() != null && ch.getPageAppel().compareToIgnoreCase("") != 0)
/* 3585 */         { String autre = "";
/* 3586 */           if (ch.getColFiltre() != null && ch.getValFiltre() != null) {
/* 3587 */             for (int j = 0; j < (ch.getColFiltre()).length; j++) {
/* 3588 */               autre = autre + "&" + ch.getColFiltre()[j] + "=" + ch.getValFiltre()[j];
/*      */             }
/*      */           }
/* 3591 */           temp = temp + "<td style=\"display: inline-flex;width: 100%;\">" + ch.getInputHidden();
/* 3592 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + ch.getPageAppel() + "?champReturn=" + ch.getChampReturn(iLigne) + "&apresLienPageAppel=" + ch.getApresLienPageappel() + autre + "') value=... />";
/* 3593 */           temp = temp + troisiemeTd + "</td>";
/*      */ 
/*      */           
/*      */            }
/*      */         
/* 3598 */         else if (ch.getVisible() == true) { temp = temp + "<td>" + ch.getHtmlInsert() + "</td>"; }
/* 3599 */         else { temp = temp + ch.getHtmlTableauInsert(iLigne); }
/*      */       
/*      */       } 
/*      */ 
/*      */       
/* 3604 */       temp = temp + "<td style=\"text-align: center;vertical-align: middle;\"><a href='javascript:void(0)' onclick='delete_line(" + iLigne + ")'><span class='glyphicon glyphicon-remove'></span></a></td>";
/* 3605 */       temp = temp + "<td style=\"text-align: center;vertical-align: middle;\"><a href='javascript:void(0)' onclick='duplicateSingleRow(" + iLigne + ")'><span class='glyphicon glyphicon-duplicate'></span></a></td>";
/* 3606 */       temp = temp + "</tr>";
/*      */     } 
/*      */     
/* 3609 */     temp = temp + "</tbody>";
/* 3610 */     temp = temp + "</table>";
/* 3611 */     temp = temp + "</div>";
/* 3612 */     temp = temp + "<div class='box-footer borderless nopadding'>";
/* 3613 */     Gson gson = new Gson();
/* 3614 */     String json = gson.toJson(getListeChamp());
/* 3615 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary btnradius pull-right ' style='margin-right: 25px;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 3616 */     temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary btnradius pull-right ' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/* 3617 */     temp = temp + "<button type='submit' name='acte' value='deleteFille' class='btn btn-danger btnradius pull-left' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Supprimer</button>";
/* 3618 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right ' onclick='add_line_tab(JSON.stringify(" + json + "))' style='margin-right: 25px;min-width: fit-content;' id='addLines' multi-lang>Ajouter une ligne</button>";
/* 3619 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right ' onclick='add_line_tabs(JSON.stringify(" + json + "))' style='margin-right: 15px;min-width: fit-content;' id='addLine' multi-lang>Ajouter dix lignes</button>";
/*      */     
/* 3621 */     temp = temp + "</div>";
/*      */     
/* 3623 */     temp = temp + "</div>";
/* 3624 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 3627 */     temp = temp + acstring;
/*      */     
/* 3629 */     temp = temp + getHtmlAutocomplete();
/*      */     
/* 3631 */     temp = temp + getHtmlChampInvisible();
/*      */ 
/*      */     
/* 3634 */     temp = temp + "<script>\n(function(){\n  var tbody = document.getElementById('ajout_multiple_ligne');\n  if(!tbody) return;\n  function buildGrid(){\n    var rows = Array.from(tbody.querySelectorAll('tr'));\n    var grid = [];\n    rows.forEach(function(r){\n      var focusables = Array.from(r.querySelectorAll('input:not([type=hidden]):not([disabled]), select:not([disabled]), textarea:not([disabled]), button:not([disabled])')).filter(function(el){ return el.offsetParent !== null; });\n      if(focusables.length>0) grid.push(focusables);\n    });\n    return grid;\n  }\n  document.addEventListener('keydown', function(e){\n    if(e.key !== 'Tab') return;\n    var active = document.activeElement;\n    if(!tbody.contains(active)) return;\n    e.preventDefault();\n    var grid = buildGrid();\n    var found = null;\n    for(var r=0;r<grid.length;r++){\n      for(var c=0;c<grid[r].length;c++){\n        if(grid[r][c]===active){ found={r:r,c:c}; break; }\n      }\n      if(found) break;\n    }\n    if(!found) return;\n    var r = found.r; var c = found.c;\n    if(e.shiftKey){\n      // previous: move left in row, else to end of previous row\n      if(c>0) c = c-1; else { r = (r-1+grid.length)%grid.length; c = grid[r].length-1; }\n    } else {\n      // next: move right in row, else to first of next row\n      if(c < grid[r].length-1) c = c+1; else { r = (r+1)%grid.length; c = 0; }\n    }\n    try{\n      var target = grid[r] && grid[r][c];\n      if(target) target.focus();\n    }catch(err){}\n  }, true);\n})();\n</script>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3677 */     setHtmlTableauInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertMultiple() throws Exception {
/* 3686 */     String temp = "";
/* 3687 */     String acstring = "";
/* 3688 */     temp = temp + "<div class='row' >";
/* 3689 */     temp = temp + "<div class='col-md-12 cardradius' style='background: white;padding: 15px;margin-top: 20px;'>";
/*      */     
/* 3691 */     temp = temp + "<h1 class=\"box-title cardtitle \" align=\"left\">" + getTitre() + "</h1>";
/*      */     
/* 3693 */     temp = temp + "<input id='nbrLigne' name='nbrLigne' type='hidden' value='" + getNbLigne() + "'/>";
/* 3694 */     temp = temp + "<input name='indexMultiple' id='indexMultiple' type='hidden' value='" + getNbLigne() + "'/>";
/* 3695 */     temp = temp + "<table class='table ' style=\"margin-top: 15px;\">";
/* 3696 */     temp = temp + "<tr>";
/* 3697 */     String[] colonne = null;
/* 3698 */     Champ[] champfle = getListeChamp();
/* 3699 */     if (getColOrdre() != null) { colonne = getColOrdre(); }
/*      */     
/*      */     else
/*      */     
/* 3703 */     { colonne = new String[champfle.length]; }
/*      */     
/* 3705 */     for (int i = 0; i < champfle.length; i++) {
/*      */       
/* 3707 */       Champ c = champfle[i];
/* 3708 */       if (i == 0)
/* 3709 */         temp = temp + "<th class='contenuetable ' style=' text-align: center' colspan='1'><input onclick=\"CocheToutCheckbox(this, 'ids')\" type=\"checkbox\"></th>"; 
/* 3710 */       if (c.getVisible() == true) {
/* 3711 */         c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 3712 */         temp = temp + "<th class='contenuetable ' style='color:white;' colspan='1'><label for='" + c.getNom() + "' " + c.getAutre() + ">" + c.getLibelleAfficheAnnotation() + "</label></th>";
/*      */       } 
/* 3714 */       if (i == colonne.length - 1) {
/* 3715 */         temp = temp + "<th style='color:white;' colspan='1'></th>";
/*      */       }
/*      */     } 
/* 3718 */     temp = temp + "</tr>";
/* 3719 */     temp = temp + "<tbody id='ajout_multiple_ligne'>";
/* 3720 */     Champ[] nouvelleListeChamp = new Champ[this.nbLigne * (getListeChamp()).length];
/* 3721 */     int iNvLC = 0;
/*      */     
/* 3723 */     for (int iLigne = 0; iLigne < getNbLigne(); iLigne++) {
/* 3724 */       String idFille = "";
/* 3725 */       String liendelete = "#";
/* 3726 */       acstring = acstring + getHtmlAutocomplete(iLigne);
/* 3727 */       String troisiemeTd = "";
/* 3728 */       temp = temp + "<tr id='ligne-multiple-" + iLigne + "'>";
/* 3729 */       temp = temp + "<td style=\"text-align: center;vertical-align: middle;\" align=center><input type='checkbox' value='" + iLigne + "' name='ids' id='checkbox" + iLigne + "'/></td>";
/* 3730 */       for (int iCol = 0; iCol < champfle.length; iCol++) {
/*      */         
/* 3732 */         Champ ch = champfle[iCol];
/* 3733 */         ch.setNom(ch.getNom().split("_")[0]);
/* 3734 */         ch.setNom(ch.getNom() + "_" + iLigne);
/* 3735 */         if (ch.getPageAppel() != null && ch.getPageAppel().compareToIgnoreCase("") != 0) {
/* 3736 */           String autre = "";
/* 3737 */           if (ch.getColFiltre() != null && ch.getValFiltre() != null) {
/* 3738 */             for (int j = 0; j < (ch.getColFiltre()).length; j++) {
/* 3739 */               autre = autre + "&" + ch.getColFiltre()[j] + "=" + ch.getValFiltre()[j];
/*      */             }
/*      */           }
/* 3742 */           ch.makeHtml();
/* 3743 */           temp = temp + "<td style=\"display: inline-flex;width: 100%;\">" + ch.getInputHidden();
/* 3744 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + ch.getPageAppel() + "?champReturn=" + ch.getChampReturn(iLigne) + "&apresLienPageAppel=" + ch.getApresLienPageappel() + autre + "') value=... />";
/* 3745 */           temp = temp + troisiemeTd + "</td>";
/*      */         }
/*      */         else {
/*      */           
/* 3749 */           ch.makeHtml();
/* 3750 */           if (ch.getVisible() == true) { temp = temp + "<td>" + ch.getHtml() + "</td>"; }
/* 3751 */           else { temp = temp + ch.getHtml(); }
/*      */         
/* 3753 */         }  Champ nch = new Champ(ch.getNom());
/* 3754 */         nch.setType(ch.getType());
/* 3755 */         nch.setHtml(ch.getHtml());
/* 3756 */         nouvelleListeChamp[iNvLC] = ch;
/* 3757 */         iNvLC++;
/*      */       } 
/*      */       
/* 3760 */       temp = temp + "<td style=\"text-align: center;vertical-align: middle;\"><a href='javascript:void(0)' onclick='delete_line(" + iLigne + ")'><span class='glyphicon glyphicon-remove'></span></a></td>";
/* 3761 */       temp = temp + "</tr>";
/*      */     } 
/*      */     
/* 3764 */     setListeChamp(nouvelleListeChamp);
/* 3765 */     temp = temp + "</tbody>";
/* 3766 */     temp = temp + "</table>";
/* 3767 */     temp = temp + "<div class='box-footer borderless nopadding'>";
/* 3768 */     Gson gson = new Gson();
/* 3769 */     String json = gson.toJson(getListeChamp());
/* 3770 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary btnradius pull-right ' style='margin-right: 25px;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 3771 */     temp = temp + "<button type='reset' name='Submit2' class='btn btn-secondary btnradius pull-right ' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/*      */     
/* 3773 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right ' onclick='add_line_tab(JSON.stringify(" + json + "))' style='margin-right: 25px;min-width: fit-content;'>Ajouter une ligne</button>";
/* 3774 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right ' onclick='add_line_tabs(JSON.stringify(" + json + "))' style='margin-right: 15px;min-width: fit-content;'>Ajouter dix lignes</button>";
/*      */     
/* 3776 */     temp = temp + "</div>";
/*      */     
/* 3778 */     temp = temp + "</div>";
/* 3779 */     temp = temp + "</div>";
/*      */     
/* 3781 */     temp = temp + acstring;
/*      */     
/* 3783 */     temp = temp + getHtmlAutocomplete();
/*      */     
/* 3785 */     temp = temp + getHtmlChampInvisible();
/* 3786 */     setHtmlTableauInsert(temp);
/*      */   }
/*      */   
/*      */   public void makeHtmlInsertTableauSimple() throws Exception {
/* 3790 */     String temp = "";
/* 3791 */     String acstring = "";
/* 3792 */     temp = temp + "<input id='nbrLigne' name='nbrLigne' type='hidden' value='" + getNbLigne() + "'/>";
/* 3793 */     temp = temp + "<input name='indexMultiple' id='indexMultiple' type='hidden' value='" + getNbLigne() + "'/>";
/* 3794 */     temp = temp + "<table class='table table-insert'>";
/* 3795 */     temp = temp + "<tr class=\"table-header\">";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3808 */     String[] colonne = null;
/* 3809 */     if (getColOrdre() != null) { colonne = getColOrdre(); }
/*      */     else
/*      */     
/* 3812 */     { Champ[] champfle = ListeColonneTable.getFromListe(getObjet(), null);
/* 3813 */       colonne = new String[champfle.length];
/* 3814 */       for (int j = 0; j < champfle.length; j++)
/*      */       {
/* 3816 */         colonne[j] = champfle[j].getNomColonne();
/*      */       } }
/*      */     
/* 3819 */     for (int i = 0; i < colonne.length; i++) {
/*      */       
/* 3821 */       Champ c = getChamp(colonne[i] + "_" + Character.MIN_VALUE);
/* 3822 */       if (i == 0)
/* 3823 */         temp = temp + "<th style='background-color:#bed1dd; text-align: center' colspan='1'><input onclick=\"CocheToutCheckbox(this, 'ids')\" type=\"checkbox\" class=\"form-check-input search-check\"></th>"; 
/* 3824 */       if (c.getVisible() == true)
/*      */       {
/* 3826 */         temp = temp + "<th class='apj-label' " + c.getAutre() + ">" + c.getLibelleAfficheAnnotation() + "</th>";
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 3831 */     temp = temp + "<th></th>";
/* 3832 */     temp = temp + "</tr>";
/*      */ 
/*      */ 
/*      */     
/* 3836 */     for (int iLigne = 0; iLigne < getNbLigne(); iLigne++) {
/* 3837 */       String idFille = "";
/* 3838 */       String liendelete = "#";
/* 3839 */       acstring = acstring + getHtmlAutocomplete(iLigne);
/* 3840 */       String troisiemeTd = "";
/* 3841 */       temp = temp + "<tr id='ligne-multiple-" + iLigne + "'>";
/* 3842 */       temp = temp + "<td align=center><input type='checkbox' value='" + iLigne + "' name='id' id='checkbox" + iLigne + "' class=\"form-check-input search-check\"/></td>";
/* 3843 */       if (isEstFille() && 
/* 3844 */         getDataFille() != null && iLigne < (getDataFille()).length) {
/* 3845 */         ClassMAPTable t = getDataFille()[iLigne];
/* 3846 */         if (t != null)
/* 3847 */           idFille = t.getTuppleID(); 
/* 3848 */         liendelete = "module.jsp?but=apresTarif.jsp&amp;id=" + idFille + "&amp;acte=delete&amp;bute=" + getApres() + "&rajoutLienFormu=" + getRajoutLien() + "&amp;classe=" + getObjet().getClassName();
/*      */       } 
/*      */ 
/*      */       
/* 3852 */       for (int iCol = 0; iCol < colonne.length; iCol++) {
/*      */         
/* 3854 */         Champ ch = getChamp(colonne[iCol] + "_" + iLigne);
/*      */         
/* 3856 */         if (ch.getPageAppel() != null && ch.getPageAppel().compareToIgnoreCase("") != 0)
/* 3857 */         { String autre = "";
/* 3858 */           if (ch.getColFiltre() != null && ch.getValFiltre() != null) {
/* 3859 */             for (int j = 0; j < (ch.getColFiltre()).length; j++) {
/* 3860 */               autre = autre + "&" + ch.getColFiltre()[j] + "=" + ch.getValFiltre()[j];
/*      */             }
/*      */           }
/* 3863 */           temp = temp + "<td style=\"display: inline-flex;\">" + ch.getInputHidden();
/* 3864 */           troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + ch.getPageAppel() + "?champReturn=" + ch.getChampReturn(iLigne) + "&apresLienPageAppel=" + ch.getApresLienPageappel() + autre + "') value=... />";
/* 3865 */           temp = temp + troisiemeTd + "</td>";
/*      */ 
/*      */           
/*      */            }
/*      */         
/* 3870 */         else if (ch.getVisible() == true) { temp = temp + "<td>" + ch.getHtmlTableauInsert(iLigne) + "</td>"; }
/* 3871 */         else { temp = temp + ch.getHtmlTableauInsert(iLigne); }
/*      */         
/* 3873 */         if (ch.getTypeData() != null && ch.getTypeData().compareToIgnoreCase(ConstanteAffichage.typeDaty) == 0) {
/* 3874 */           troisiemeTd = "<a href='javascript:cal.popup()'><img src='calendar/img/cal.gif' alt='Cliquez ici pour choisir une date' width=16 height=16 border=0 align='absmiddle' /></a>";
/* 3875 */           temp = temp + "<td>" + troisiemeTd + "</td>";
/* 3876 */           temp = temp + "<td></td>";
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 3881 */       temp = temp + "<td class='cancel'><a href='" + liendelete + "'><span class=\"\">&times;</span></a></td>";
/* 3882 */       temp = temp + "</tr>";
/*      */     } 
/*      */ 
/*      */     
/* 3886 */     temp = temp + "<tr>";
/*      */     
/* 3888 */     temp = temp + "<td colspan='100%'>";
/* 3889 */     Gson gson = new Gson();
/* 3890 */     String json = gson.toJson(getListeChamp());
/* 3891 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-apj-secondary pull-right' style='margin-right: 25px;' tabIndex='" + (getListeChamp()).length + '\001' + "' multi-lang>Enregistrer</button> ";
/* 3892 */     temp = temp + "<button type='reset' name='Submit2' class='btn btn-apj-primary pull-right' style='margin-right: 15px;' tabIndex='" + (getListeChamp()).length + '\002' + "' multi-lang>R&eacute;initialiser</button>";
/*      */     
/* 3894 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right' onclick='add_line_tab(JSON.stringify(" + json + "))' style='margin-right: 15px;min-width: fit-content;' multi-lang>Ajouter une ligne</button>";
/* 3895 */     temp = temp + "<button type='button' class='btn btn-tertiary pull-right' onclick='add_line_tabs(JSON.stringify(" + json + "))' style='margin-right: 15px;min-width: fit-content;' multi-lang>Ajouter dix lignes</button>";
/*      */ 
/*      */     
/* 3898 */     temp = temp + "</td>";
/* 3899 */     temp = temp + "</table>";
/* 3900 */     temp = temp + acstring;
/*      */     
/* 3902 */     temp = temp + getHtmlAutocomplete();
/*      */     
/* 3904 */     temp = temp + getHtmlChampInvisible();
/* 3905 */     setHtmlTableauInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlAutocomplete(int k) throws Exception {
/* 3914 */     String retour = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3964 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getChampFille(String colonne) throws Exception {
/* 3973 */     Champ[] tChamp = new Champ[getNbLigne()];
/* 3974 */     int iV = 0;
/* 3975 */     Champ[] champfle = ListeColonneTable.getFromListe(getObjet(), null);
/* 3976 */     for (int ligne = 0; ligne < getNbLigne(); ligne++) {
/* 3977 */       for (int i = 0; i < champfle.length; i++) {
/* 3978 */         if (colonne.compareToIgnoreCase(champfle[i].getNomColonne()) == 0) {
/* 3979 */           tChamp[iV] = getChamp(colonne + "_" + ligne);
/* 3980 */           iV++;
/*      */         } 
/*      */       } 
/*      */     } 
/* 3984 */     return tChamp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeChampFormuLigne(String[] aAff) throws Exception {
/* 3992 */     Vector<Champ> liste = new Vector();
/* 3993 */     for (int i = 0; i < aAff.length; i++) {
/*      */       
/* 3995 */       String type = ListeColonneTable.getChamp(getObjet(), aAff[i]).getTypeColonne();
/*      */       
/* 3997 */       liste.add(new Champ(aAff[i]));
/*      */     } 
/*      */     
/* 4000 */     Champ[] nomCol = ListeColonneTable.getFromListe(getObjet(), null);
/* 4001 */     Champ[] listeForm = new Champ[liste.size()];
/* 4002 */     liste.copyInto((Object[])listeForm);
/* 4003 */     setListeChamp(listeForm);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlUpdateTableau(String libEntete, String valeur, int iLigne) throws Exception {
/* 4014 */     String temp = "";
/* 4015 */     String troisiemeTd = "";
/*      */ 
/*      */ 
/*      */     
/* 4019 */     Champ ch = getChamp(libEntete);
/*      */     
/* 4021 */     if (ch != null && ch.getVisible() == true) {
/*      */ 
/*      */ 
/*      */       
/* 4025 */       temp = temp + "<td><div class='d-flex gap-2'>" + ch.getHtmlTableauInsert(iLigne, valeur);
/* 4026 */       if (ch.getPageAppel() != null && ch.getPageAppel().compareToIgnoreCase("") != 0) {
/* 4027 */         troisiemeTd = "<input name='choix' type='button' class='submit' onclick=pagePopUp('" + ch.getPageAppel() + "?champReturn=" + ch.getNom() + "_" + iLigne + "') value=... />";
/* 4028 */         temp = temp + troisiemeTd;
/*      */       } 
/* 4030 */       temp = temp + "</div></td>";
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4045 */     return temp;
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
/*      */   public String getApres() {
/* 4057 */     return this.apres;
/*      */   }
/*      */   
/*      */   public void setApres(String apres) {
/* 4061 */     this.apres = apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getRajoutLien() {
/* 4070 */     return this.rajoutLien;
/*      */   }
/*      */   
/*      */   public void setRajoutLien(String rajoutLien) {
/* 4074 */     this.rajoutLien = rajoutLien;
/*      */   }
/*      */   
/*      */   public Champ[] getChampsAvecPrefix(String prefix) {
/* 4078 */     Vector<Champ> v = new Vector<>();
/* 4079 */     Champ[] initial = getListeChamp();
/* 4080 */     for (int i = 0; i < initial.length; i++) {
/* 4081 */       if (initial[i].getNom().startsWith(prefix)) {
/* 4082 */         v.add(initial[i]);
/* 4083 */         System.out.println("Champ :" + initial[i].getNom());
/*      */       } 
/*      */     } 
/* 4086 */     Champ[] retour = new Champ[v.size()];
/* 4087 */     v.copyInto((Object[])retour);
/* 4088 */     return retour;
/*      */   }
/*      */   public String getUploadForm() {
/* 4091 */     StringBuilder ret = new StringBuilder();
/* 4092 */     String colonnesCanevas = getColonnesCanevasImport();
/* 4093 */     String nomCanevas = getNomCanevasImport();
/*      */     
/* 4095 */     ret.append("<div id=\"uploadBox\">");
/* 4096 */     ret.append("<div style=\"margin-bottom: 1rem;padding: 0;\" class=\"col-md-12 mb-5 import-input\">\n");
/* 4097 */     ret.append("<input name=\"classeUpload\" type=\"hidden\" id=\"classeUpload\" value=\"")
/* 4098 */       .append(Utilitaire.escapeHtml(getClasseFille()))
/* 4099 */       .append("\">");
/* 4100 */     ret.append("<input name=\"previousUrl\" type=\"hidden\" id=\"previousUrl\" value=\"")
/* 4101 */       .append(Utilitaire.escapeHtml(getPageActuelle()))
/* 4102 */       .append("\">");
/* 4103 */     ret.append("  <div class=\"form-input\" style='margin-right:8px' >\n");
/* 4104 */     ret.append("    <label class=\"input-label\" for=\"upload\" multi-lang>Entrez le chemin de votre fichier Excel</label>\n");
/* 4105 */     ret.append("    <span class=\"col-md-12 nopadding\">\n");
/* 4106 */     ret.append("      <input name=\"file\" type=\"file\" class=\"form-control\" id=\"fileInput\" value=\"\" accept=\".xls,.xlsx\">\n");
/* 4107 */     ret.append("    </span>\n");
/* 4108 */     ret.append("  </div>\n");
/* 4109 */     ret.append("  <button type=\"button\" class=\"btn btn-secondary\" style=\"min-height: 34px;height:34px;\" onclick=\"uploadFormWS(event, 'uploadBox')\" multi-lang>Importer</button>");
/*      */     
/* 4111 */     if (getNbLigne() > 0 && !colonnesCanevas.isEmpty()) {
/* 4112 */       ret.append("  <div class=\"separator\"></div>");
/* 4113 */       ret.append("  <a class=\"btn btn-tertiary\" style=\"min-height:34px;height:34px;\" href=\"../download?ext=xls&amp;template=1&amp;colonnes=")
/* 4114 */         .append(encodeUrlParameter(colonnesCanevas))
/* 4115 */         .append("&amp;nom=")
/* 4116 */         .append(encodeUrlParameter(nomCanevas))
/* 4117 */         .append("\"><i class=\"material-symbols-rounded\">download</i><span multi-lang>T&eacute;l&eacute;charger le Canva</span></a>");
/*      */     } 
/*      */     
/* 4120 */     ret.append("</div>");
/* 4121 */     ret.append("</div>");
/* 4122 */     return ret.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getColonnesCanevasImport() {
/* 4132 */     LinkedHashMap<String, String> colonnes = new LinkedHashMap<>();
/*      */     
/* 4134 */     if (getColOrdre() != null && (getColOrdre()).length > 0) {
/* 4135 */       for (int i = 0; i < (getColOrdre()).length; i++) {
/* 4136 */         String nom = normaliserNomChampMultiple(getColOrdre()[i]);
/* 4137 */         if (nom != null && !nom.isEmpty()) {
/* 4138 */           colonnes.put(nom.toLowerCase(Locale.ROOT), nom);
/*      */         }
/*      */       } 
/* 4141 */     } else if (getListeChamp() != null) {
/* 4142 */       for (int i = 0; i < (getListeChamp()).length; i++) {
/* 4143 */         Champ champ = getListeChamp()[i];
/* 4144 */         if (champ != null && champ.getVisible()) {
/* 4145 */           String nom = normaliserNomChampMultiple(champ.getNom());
/* 4146 */           if (nom != null && !nom.isEmpty()) {
/* 4147 */             colonnes.put(nom.toLowerCase(Locale.ROOT), nom);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 4153 */     StringBuilder resultat = new StringBuilder();
/* 4154 */     for (String nom : colonnes.values()) {
/* 4155 */       if (resultat.length() > 0) {
/* 4156 */         resultat.append(';');
/*      */       }
/* 4158 */       resultat.append(nom);
/*      */     } 
/* 4160 */     return resultat.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String normaliserNomChampMultiple(String nom) {
/* 4168 */     if (nom == null) {
/* 4169 */       return null;
/*      */     }
/* 4171 */     return nom.replaceFirst("_\\d+$", "");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getNomCanevasImport() {
/* 4178 */     String nom = getClasseFille();
/* 4179 */     if (nom == null || nom.trim().isEmpty()) {
/* 4180 */       return "canevas-import-multiple";
/*      */     }
/* 4182 */     int dernierPoint = nom.lastIndexOf('.');
/* 4183 */     if (dernierPoint >= 0 && dernierPoint < nom.length() - 1) {
/* 4184 */       nom = nom.substring(dernierPoint + 1);
/*      */     }
/* 4186 */     return "canevas-" + nom;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String encodeUrlParameter(String valeur) {
/*      */     try {
/* 4194 */       return URLEncoder.encode(valeur, "UTF-8");
/* 4195 */     } catch (Exception e) {
/* 4196 */       return valeur;
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getRechercheMotsClesss() {
/* 4201 */     String val = "";
/* 4202 */     if (getReqqq() != null && getReqqq().getParameter("motsclesss") != null) {
/* 4203 */       val = Utilitaire.escapeHtml(getReqqq().getParameter("motsclesss"));
/*      */     }
/* 4205 */     String motsClesss = "            <br>\n            <div class=\"mots-cless\">\n                <div class=\"label-motsclesss\">\n                    <label class=\"input-label\" for=\"motsclesss\">Recherche par mots-cl&eacute;s</label>\n                </div>\n                <div class=\"input-motsclesss\" style=\"display: -webkit-inline-box\">\n                    <input style=\"height: 100%; margin-right: 8px;\" class=\"form-control\" id=\"motsclesss\" type=\"text\" name=\"motsclesss\" value='" + val + "' onkeydown=\"if(event.key==='Enter'||event.keyCode===13){event.preventDefault();var f=this.form||this.closest('form');if(f){if(typeof f.onsubmit==='function'){var r=f.onsubmit();if(r===false)return;}f.submit();}}\">\n                    <button class=\"btn btn-secondary btn-small btn-bg-white\" type=\"submit\"><i class='material-symbols-rounded'>search</i></button>\n                </div>\n            </div>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4215 */     return motsClesss;
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Formulaire.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */