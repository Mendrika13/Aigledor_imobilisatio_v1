/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.Champ;
/*      */ import bean.ClassEtat;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.LibelleAffichage;
/*      */ import bean.ListeColonneTable;
/*      */ import bean.ValeurEtiquette;
/*      */ import constante.ConstanteAffichage;
/*      */ import constante.ConstanteEtat;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.Method;
/*      */ import java.lang.reflect.Modifier;
/*      */ import java.sql.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import user.UserEJB;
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
/*      */ public class TableauRecherche
/*      */ {
/*      */   private String[] libeEntete;
/*      */   private ClassMAPTable[] data;
/*   44 */   private String cssEntete = "head";
/*   45 */   private String cssTableau = "table table-striped table-hover";
/*      */   private String html;
/*   47 */   private String titre = "LISTE"; private String htmlRecap;
/*      */   private int[] propEntet;
/*   49 */   private String tailleTableau = "100%";
/*      */   private String[] libelleAffiche;
/*      */   private String[][] dataDirecte;
/*      */   private String[] lien;
/*      */   private String[] colonneLien;
/*      */   private String modelePage;
/*   55 */   private String[] attLien = null;
/*      */   
/*      */   private String[] valeurLien;
/*   58 */   private String expxml = "";
/*      */   private String expcsv;
/*      */   private String exppdf;
/*      */   private double[][] pourc;
/*      */   private String[] pourcentage;
/*   63 */   private String critereLienString = "";
/*      */   private boolean afficheBouttondevalider = false;
/*      */   private String ids;
/*   66 */   private String[] apresLienTab = null;
/*   67 */   Field[] listeField = null;
/*      */   private String[] urlLien;
/*      */   private String[] urlLienAffiche;
/*   70 */   private String nameBoutton = "Valider";
/*   71 */   private String nameActe = "attacher";
/*   72 */   private String nameBoutton2 = "";
/*   73 */   private String nameActe2 = "";
/*   74 */   private Map libelleEnteteAAffiche = new HashMap<>();
/*      */   
/*      */   private boolean libelleEnteteAAfficheAnnotationFait = false;
/*      */   private ClassMAPTable[] dataM1;
/*   78 */   private List<String> colGroupe = null;
/*      */   private String colMoisMoins1;
/*   80 */   private String nomTable = "";
/*   81 */   private String objectClass = "";
/*   82 */   private String buteApres = "";
/*   83 */   private String pageModif = "";
/*   84 */   private String sessionLien = "";
/*      */   
/*      */   private boolean groupe = false;
/*   87 */   private String lienFormulaire = "";
/*      */   
/*   89 */   private String[] colonneCacher = null;
/*   90 */   private String[] colonneModal = null;
/*   91 */   String lienFille = null;
/*      */   boolean isModalOnClick = false;
/*      */   private boolean apjSplitEnabled = false;
/*      */   private UserEJB userEJB;
/*   95 */   String tailleImage = "50";
/*      */   boolean valdierMultiple = true;
/*      */   private String[] boutons;
/*      */   private String[] boutonsActe;
/*      */   private String[] boutonsClass;
/*      */   
/*      */   public String[] getBoutons() {
/*  102 */     return this.boutons;
/*      */   }
/*      */   
/*      */   public void setBoutons(String[] boutons) {
/*  106 */     this.boutons = boutons;
/*      */   }
/*      */   
/*      */   public String[] getBoutonsActe() {
/*  110 */     return this.boutonsActe;
/*      */   }
/*      */   
/*      */   public void setBoutonsActe(String[] boutonsActe) {
/*  114 */     this.boutonsActe = boutonsActe;
/*      */   }
/*      */   
/*      */   public String[] getBoutonsClass() {
/*  118 */     return this.boutonsClass;
/*      */   }
/*      */   
/*      */   public void setBoutonsClass(String[] boutonsClass) {
/*  122 */     this.boutonsClass = boutonsClass;
/*      */   }
/*      */   
/*      */   public boolean isValdierMultiple() {
/*  126 */     return this.valdierMultiple;
/*      */   }
/*      */   
/*      */   public void setValdierMultiple(boolean valdierMultiple) {
/*  130 */     this.valdierMultiple = valdierMultiple;
/*      */   }
/*      */   
/*      */   public String getTailleImage() {
/*  134 */     return this.tailleImage;
/*      */   }
/*      */   
/*      */   public void setTailleImage(String tailleImage) {
/*  138 */     this.tailleImage = tailleImage;
/*      */   }
/*      */   
/*      */   public UserEJB getUserEJB() {
/*  142 */     return this.userEJB;
/*      */   }
/*      */   
/*      */   public void setUserEJB(UserEJB userEJB) {
/*  146 */     this.userEJB = userEJB;
/*      */   }
/*      */   
/*      */   public boolean isModalOnClick() {
/*  150 */     return this.isModalOnClick;
/*      */   }
/*      */   
/*      */   public String getLienFille() {
/*  154 */     return this.lienFille;
/*      */   }
/*      */   
/*      */   public void setLienFille(String lienFille) {
/*  158 */     this.lienFille = lienFille;
/*      */   }
/*      */   
/*      */   public void setModalOnClick(boolean modalOnClick) {
/*  162 */     this.isModalOnClick = modalOnClick;
/*      */   }
/*      */   
/*      */   public void setModalOnClick(boolean modalOnClick, String[] colonneModal) {
/*  166 */     this.isModalOnClick = modalOnClick;
/*  167 */     this.colonneModal = colonneModal;
/*      */   }
/*      */   
/*      */   public boolean isApjSplitEnabled() {
/*  171 */     return this.apjSplitEnabled;
/*      */   }
/*      */   
/*      */   public void setApjSplitEnabled(boolean apjSplitEnabled) {
/*  175 */     this.apjSplitEnabled = apjSplitEnabled;
/*      */   }
/*      */   
/*      */   private String appendApjSplitActivation(String tableHtml) {
/*  179 */     if (tableHtml == null || !this.apjSplitEnabled) {
/*  180 */       return tableHtml;
/*      */     }
/*  182 */     return tableHtml + ApjSplitView.getActivationScript();
/*      */   }
/*      */   
/*      */   public String[] getColonneModal() {
/*  186 */     return this.colonneModal;
/*      */   }
/*      */   
/*      */   public void setColonneModal(String[] colonneModal) {
/*  190 */     this.colonneModal = colonneModal;
/*      */   }
/*      */   
/*  193 */   private Map<String, String> libelle_champ = new HashMap<>();
/*      */   
/*      */   public Map<String, String> getLienClicDroite() {
/*  196 */     return this.lienClicDroite;
/*      */   }
/*      */   
/*      */   public void setLienClicDroite(Map<String, String> lienClicDroite) {
/*  200 */     this.lienClicDroite = lienClicDroite;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasLienClicDroite() {
/*  207 */     return (getLienClicDroite() != null && getLienClicDroite().size() > 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlLienClicDroite(ClassMAPTable obj, String idLigne) throws Exception {
/*  218 */     String actionLinksHtml = "";
/*  219 */     if (getLienClicDroite() == null) return actionLinksHtml; 
/*  220 */     for (Map.Entry<String, String> lienClic : getLienClicDroite().entrySet()) {
/*  221 */       if (!isActionAllowed(obj, lienClic.getKey(), lienClic.getValue()))
/*  222 */         continue;  boolean isModal = ((String)lienClic.getKey()).endsWith("#");
/*  223 */       String cle = ((String)lienClic.getKey()).replace("#", "");
/*  224 */       String lien = (String)lienClic.getValue() + "&" + getColonneLienId(cle) + "=" + idLigne;
/*  225 */       if (isModal) {
/*  226 */         actionLinksHtml = actionLinksHtml + "        <p><a href=\"#\" onclick=\"ouvrirModalSaisie(event,'" + lien + "')\"><i class=\"fa fa-pencil-square-o\"></i> " + getCleLien(cle) + " </a></p>\n"; continue;
/*      */       } 
/*  228 */       actionLinksHtml = actionLinksHtml + "        <p><a href=" + lien + "><i class=\"fa fa-pencil-square-o\"></i> " + getCleLien(cle) + " </a></p>\n";
/*      */     } 
/*      */     
/*  231 */     return actionLinksHtml;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean isActionAllowed(ClassMAPTable obj, String key, String value) {
/*  240 */     if (obj == null) return true; 
/*  241 */     int etat = -1;
/*  242 */     if (obj instanceof ClassEtat) {
/*  243 */       etat = ((ClassEtat)obj).getEtat();
/*      */     } else {
/*      */       try {
/*  246 */         Method m = obj.getClass().getMethod("getEtat", new Class[0]);
/*  247 */         Object res = m.invoke(obj, new Object[0]);
/*  248 */         if (res instanceof Number) {
/*  249 */           etat = ((Number)res).intValue();
/*      */         }
/*  251 */       } catch (NoSuchMethodException noSuchMethodException) {
/*      */       
/*  253 */       } catch (Exception ex) {
/*  254 */         System.err.println("[TableauRecherche] Erreur lors de la rÃ©cupÃ©ration de l'Ã©tat via rÃ©flexion sur " + obj.getClass().getName() + " : " + ex.getMessage());
/*  255 */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*  258 */     if (etat >= ConstanteEtat.getEtatValider()) {
/*  259 */       String k = (key != null) ? key.toLowerCase() : "";
/*  260 */       String v = (value != null) ? value.toLowerCase() : "";
/*  261 */       if (k.contains("modifier") || k.contains("modif") || v.contains("-modif.jsp")) {
/*  262 */         return false;
/*      */       }
/*      */     } 
/*  265 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getColonneLienId(String cle) throws Exception {
/*  276 */     String[] valSplit = cle.split("-");
/*  277 */     if (valSplit.length == 1) return "id"; 
/*  278 */     return valSplit[1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCleLien(String cle) throws Exception {
/*  288 */     String[] valSplit = cle.split("-");
/*  289 */     return valSplit[0];
/*      */   }
/*  291 */   Map<String, String> lienClicDroite = new HashMap<>();
/*      */ 
/*      */   
/*      */   ValeurEtiquette[][] valeurEtiquette;
/*      */ 
/*      */   
/*      */   String pagination;
/*      */ 
/*      */   
/*      */   String nbObject;
/*      */ 
/*      */   
/*      */   boolean isTab = false;
/*      */ 
/*      */   
/*      */   boolean isRecap = false;
/*      */   
/*      */   private boolean dataTableApjEnabled = true;
/*      */   
/*      */   private Formulaire formu;
/*      */ 
/*      */   
/*      */   public boolean isDataTableApjEnabled() {
/*  314 */     return this.dataTableApjEnabled;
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
/*      */   public void setDataTableApjEnabled(boolean dataTableApjEnabled) {
/*  330 */     this.dataTableApjEnabled = dataTableApjEnabled;
/*      */   }
/*      */   
/*      */   public boolean getIsRecap() {
/*  334 */     return this.isRecap;
/*      */   }
/*      */   
/*      */   public void setIsRecap(boolean isRecap) {
/*  338 */     this.isRecap = isRecap;
/*      */   }
/*      */   
/*      */   public boolean getIsTab() {
/*  342 */     return this.isTab;
/*      */   }
/*      */   
/*      */   public void setIsTab(boolean isTab) {
/*  346 */     this.isTab = isTab;
/*      */   }
/*      */   
/*      */   public String getPagination() {
/*  350 */     return (this.pagination == null) ? "" : this.pagination;
/*      */   }
/*      */   
/*      */   public void setPagination(String pagination) {
/*  354 */     this.pagination = pagination;
/*      */   }
/*      */   
/*      */   public String getNbObject() {
/*  358 */     return (this.nbObject == null) ? "" : this.nbObject;
/*      */   }
/*      */   
/*      */   public void setNbObject(String nbObject) {
/*  362 */     this.nbObject = nbObject;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getSessionLien() {
/*  368 */     return this.sessionLien;
/*      */   }
/*      */   
/*      */   public void setSessionLien(String sessionLien) {
/*  372 */     this.sessionLien = sessionLien;
/*      */   }
/*      */   
/*      */   public String getNomTable() {
/*  376 */     return this.nomTable;
/*      */   }
/*      */   
/*      */   public void setNomTable(String nomTable) {
/*  380 */     this.nomTable = nomTable;
/*      */   }
/*      */   
/*      */   public String getObjectClass() {
/*  384 */     return this.objectClass;
/*      */   }
/*      */   
/*      */   public void setObjectClass(String objectClass) {
/*  388 */     this.objectClass = objectClass;
/*      */   }
/*      */   
/*      */   public String getButeApres() {
/*  392 */     return this.buteApres;
/*      */   }
/*      */   
/*      */   public void setButeApres(String buteApres) {
/*  396 */     this.buteApres = buteApres;
/*      */   }
/*      */   
/*      */   public String getPageModif() {
/*  400 */     return this.pageModif;
/*      */   }
/*      */   
/*      */   public void setPageModif(String pageModif) {
/*  404 */     this.pageModif = pageModif;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire getFormu() {
/*  413 */     return this.formu;
/*      */   }
/*      */   
/*      */   public void setFormu(Formulaire formu) {
/*  417 */     this.formu = formu;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void construire_libelle(String[] champ, String[] libelle) {
/*  425 */     for (int i = 0; i < champ.length; i++) {
/*  426 */       this.libelle_champ.put(champ[i], libelle[i]);
/*      */     }
/*      */   }
/*      */   
/*      */   public Map<String, String> getLibelle_champ() {
/*  431 */     return this.libelle_champ;
/*      */   }
/*      */   
/*      */   public void setLibelle_champ(Map<String, String> libelle_champ) {
/*  435 */     this.libelle_champ = libelle_champ;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColonneCacher() {
/*  443 */     return this.colonneCacher;
/*      */   }
/*      */   
/*      */   public void setColonneCacher(String[] colonneCacher) {
/*  447 */     this.colonneCacher = colonneCacher;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isColumnToHide(String colName) {
/*  457 */     if (getColonneCacher() != null && (getColonneCacher()).length > 0)
/*      */     {
/*      */       
/*  460 */       for (int i = 0; i < (getColonneCacher()).length; i++) {
/*  461 */         String col = "Somme de " + getColonneCacher()[i];
/*  462 */         if (getColonneCacher()[i].compareToIgnoreCase(colName) == 0 || col.compareToIgnoreCase(colName) == 0) {
/*  463 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*  467 */     return false;
/*      */   }
/*      */   
/*      */   public String getLienFormulaire() {
/*  471 */     return this.lienFormulaire;
/*      */   }
/*      */   
/*      */   public void setLienFormulaire(String lienFormulaire) {
/*  475 */     this.lienFormulaire = lienFormulaire;
/*      */   }
/*      */   
/*      */   public boolean isGroupe() {
/*  479 */     return this.groupe;
/*      */   }
/*      */   
/*      */   public void setGroupe(boolean groupe) {
/*  483 */     this.groupe = groupe;
/*      */   }
/*      */   
/*      */   public List<String> getColGroupe() {
/*  487 */     return this.colGroupe;
/*      */   }
/*      */   
/*      */   public void setColGroupe(List<String> colGroupe) {
/*  491 */     this.colGroupe = colGroupe;
/*      */   }
/*      */   
/*      */   public String getColMoisMoins1() {
/*  495 */     return this.colMoisMoins1;
/*      */   }
/*      */   
/*      */   public void setColMoisMoins1(String colMoisMoins1) {
/*  499 */     this.colMoisMoins1 = colMoisMoins1;
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] getDataM1() {
/*  503 */     return this.dataM1;
/*      */   }
/*      */   
/*      */   public void setDataM1(ClassMAPTable[] dataM1) {
/*  507 */     this.dataM1 = dataM1;
/*      */   }
/*      */   
/*      */   public String getNameBoutton2() {
/*  511 */     return this.nameBoutton2;
/*      */   }
/*      */   
/*      */   public void setNameBoutton2(String nameBoutton2) {
/*  515 */     this.nameBoutton2 = nameBoutton2;
/*      */   }
/*      */   
/*      */   public String getNameActe2() {
/*  519 */     return this.nameActe2;
/*      */   }
/*      */   
/*      */   public void setNameActe2(String nameActe2) {
/*  523 */     this.nameActe2 = nameActe2;
/*      */   }
/*      */   
/*      */   public void setNameBoutton(String nameBoutton) {
/*  527 */     this.nameBoutton = nameBoutton;
/*      */   }
/*      */   
/*      */   public void setNameActe(String nameActe) {
/*  531 */     this.nameActe = nameActe;
/*      */   }
/*      */   
/*      */   public String[] getUrlLienAffiche() {
/*  535 */     return this.urlLienAffiche;
/*      */   }
/*      */   
/*      */   public void setUrlLienAffiche(String[] urlLienAffiche) {
/*  539 */     this.urlLienAffiche = urlLienAffiche;
/*      */   }
/*      */   
/*      */   public Field[] getListeField() {
/*  543 */     return this.listeField;
/*      */   }
/*      */   
/*      */   public void setListeField(Field[] listeField) {
/*  547 */     this.listeField = listeField;
/*      */   }
/*      */   
/*      */   public String[] getApresLienTab() {
/*  551 */     return this.apresLienTab;
/*      */   }
/*      */   
/*      */   public void setApresLienTab(String[] apresLienTab) {
/*  555 */     this.apresLienTab = apresLienTab;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAfficheBouttondevalider() {
/*  561 */     return this.afficheBouttondevalider;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAfficheBouttondevalider(boolean afficheBouttondevalider) {
/*  568 */     this.afficheBouttondevalider = afficheBouttondevalider;
/*      */   }
/*      */   
/*      */   public String getHtmlRecap() throws Exception {
/*  572 */     if (this.htmlRecap == null || this.htmlRecap.compareToIgnoreCase("") == 0) {
/*  573 */       makeHtmlRecap();
/*      */     }
/*  575 */     return this.htmlRecap;
/*      */   }
/*      */   
/*      */   public void setHtmlRecap(String htmlRecap) {
/*  579 */     this.htmlRecap = htmlRecap;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCritereLienString() {
/*  588 */     return this.critereLienString;
/*      */   }
/*      */   
/*      */   public void setCritereLienString(String critereLienString) {
/*  592 */     this.critereLienString = critereLienString;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] lib, int[] prop) throws Exception {
/*  602 */     setData(donne);
/*  603 */     setLibeEntete(lib);
/*  604 */     setPropEntet(prop);
/*  605 */     transformerDataString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte) throws Exception {
/*  614 */     setData(donne);
/*  615 */     setLibeEntete(libEnte);
/*  616 */     transformerDataString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(String[][] donne, String[] libEnte) throws Exception {
/*  625 */     setLibeEntete(libEnte);
/*  626 */     setDataDirecte(donne);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte, String critereLienTab, Field[] listFields) throws Exception {
/*  637 */     setData(donne);
/*  638 */     setListeField(listFields);
/*  639 */     setCritereLienString(critereLienTab);
/*  640 */     setLibeEntete(libEnte);
/*  641 */     transformerDataString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte, String critereLienTab) throws Exception {
/*  651 */     setData(donne);
/*  652 */     setCritereLienString(critereLienTab);
/*  653 */     setLibeEntete(libEnte);
/*  654 */     transformerDataString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte, String critereLienTab, String ids) throws Exception {
/*  665 */     setData(donne);
/*  666 */     setCritereLienString(critereLienTab);
/*  667 */     setLibeEntete(libEnte);
/*  668 */     setIds(ids);
/*  669 */     transformerDataString();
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
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte, String[] pourcentage, double[][] pourc, String critereLienTab) throws Exception {
/*  681 */     setData(donne);
/*  682 */     setPourc(pourc);
/*      */     
/*  684 */     setLibeEntete(libEnte);
/*  685 */     setCritereLienString(critereLienTab);
/*  686 */     transformerDataString();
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
/*      */   public TableauRecherche(ClassMAPTable[] donne, String[] libEnte, String[] pourcentage, double[][] pourc, String critereLienTab, Field[] listFields) throws Exception {
/*  699 */     setData(donne);
/*  700 */     setPourc(pourc);
/*  701 */     setListeField(listFields);
/*      */     
/*  703 */     setLibeEntete(libEnte);
/*  704 */     setCritereLienString(critereLienTab);
/*  705 */     transformerDataString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlTemplate() throws Exception {
/*  714 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/*  715 */       makeHtmlTemplate();
/*      */     }
/*  717 */     return appendApjSplitActivation(this.html);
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
/*      */   public String getHtmlDataTableApj() {
/*  737 */     return "<p class=\"apj-table-column-filter-empty\" data-apj-filter-empty hidden>Aucune ligne ne correspond Ã  tous les filtres actifs.</p>";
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
/*      */   public String getJsDataTableApj() {
/*  758 */     StringBuilder js = new StringBuilder();
/*  759 */     js.append("<script>\n");
/*  760 */     js.append("(function (window, document) {\n");
/*  761 */     js.append("      \"use strict\";\n");
/*  762 */     js.append("\n");
/*  763 */     js.append("      // Le module et ses styles ne sont installÃ©s qu'une fois, mÃªme avec plusieurs tableaux.\n");
/*  764 */     js.append("      if (window.ApjDataTableFilter) {\n");
/*  765 */     js.append("        window.ApjDataTableFilter.initAll(document);\n");
/*  766 */     js.append("        return;\n");
/*  767 */     js.append("      }\n");
/*  768 */     js.append("\n");
/*  769 */     js.append("      const STYLE_ID = \"apj-data-table-filter-styles\";\n");
/*  770 */     js.append("      if (!document.getElementById(STYLE_ID)) {\n");
/*  771 */     js.append("        const style = document.createElement(\"style\");\n");
/*  772 */     js.append("        style.id = STYLE_ID;\n");
/*  773 */     js.append("        style.textContent =\n");
/*  774 */     js.append("          \"[data-apj-filter-root] { isolation: isolate; }\\n\" +\n");
/*  775 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter,\\n\" +\n");
/*  776 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter * { box-sizing: border-box; }\\n\" +\n");
/*  777 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter { display: block; width: 100%; min-width: 0; }\\n\" +\n");
/*  778 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-summary {\\n\" +\n");
/*  779 */     js.append("          \"  display: flex; min-width: 0; min-height: 30px; align-items: center; gap: 6px;\\n\" +\n");
/*  780 */     js.append("          \"}\\n\" +\n");
/*  781 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-label {\\n\" +\n");
/*  782 */     js.append("          \"  display: block; min-width: 0; flex: 1; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;align-items:center\\n\" +\n");
/*  783 */     js.append("          \"}\\n\" +\n");
/*  784 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-label > a {\\n\" +\n");
/*  785 */     js.append("          \"  min-width: 0; overflow: hidden; text-overflow: ellipsis; color: var(--Text-primary);display:flex;\\n\" +\n");
/*  786 */     js.append("          \"}\\n\" +\n");
/*  787 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-toggle {\\n\" +\n");
/*  788 */     js.append("          \"  position: relative; display: inline-grid; width: 28px; height: 28px; flex: 0 0 auto;\\n\" +\n");
/*  789 */     js.append("          \"  place-items: center; padding: 0; border: 0; border-radius: 7px; background: transparent;\\n\" +\n");
/*  790 */     js.append("          \"  color: var(--Text-secondary, #94a3b8); cursor: pointer;\\n\" +\n");
/*  791 */     js.append("          \"}\\n\" +\n");
/*  792 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-toggle:hover,\\n\" +\n");
/*  793 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-toggle:focus-visible {\\n\" +\n");
/*  794 */     js.append("          \"  background: var(--Background-tertiaire, #eef2f7); color: var(--Text-primary, #1e293b); outline: 0;\\n\" +\n");
/*  795 */     js.append("          \"}\\n\" +\n");
/*  796 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter.is-active .apj-table-column-filter-toggle {\\n\" +\n");
/*  797 */     js.append("          \"  background: var(--Primaire-blue-main-color, white); color: var(--White, black);\\n\" +\n");
/*  798 */     js.append("          \"  box-shadow: inset 0 0 0 1px rgba(79, 70, 229, .2);\\n\" +\n");
/*  799 */     js.append("          \"}\\n\" +\n");
/*  800 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter.is-active .apj-table-column-filter-toggle::after {\\n\" +\n");
/*  801 */     js.append("          \"  position: absolute; top: 4px; right: 4px; width: 5px; height: 5px;\\n\" +\n");
/*  802 */     js.append("          \"  border: 1px solid #fff; border-radius: 50%; background: var(--White, blue); content: \\\"\\\";\\n\" +\n");
/*  803 */     js.append("          \"}\\n\" +\n");
/*  804 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-toggle .icon {\\n\" +\n");
/*  805 */     js.append("          \"  width: 15px; height: 15px; flex: 0 0 auto; fill: none; stroke: currentColor;\\n\" +\n");
/*  806 */     js.append("          \"  stroke-linecap: round; stroke-linejoin: round; stroke-width: 1.8;\\n\" +\n");
/*  807 */     js.append("          \"}\\n\" +\n");
/*  808 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-editor {\\n\" +\n");
/*  809 */     js.append("          \"  position: relative; display: none; width: 100%; align-items: center;\\n\" +\n");
/*  810 */     js.append("          \"}\\n\" +\n");
/*  811 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter.is-editing .apj-table-column-filter-summary { display: none; }\\n\" +\n");
/*  812 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter.is-editing .apj-table-column-filter-editor { display: flex; }\\n\" +\n");
/*  813 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-input {\\n\" +\n");
/*  814 */     js.append("          \"  width: 100%; min-width: 76px; height: 30px; padding: 0 30px 0 9px;\\n\" +\n");
/*  815 */     js.append("          \"  border: 1px solid var(--Border, #cbd5e1); border-radius: 7px;\\n\" +\n");
/*  816 */     js.append("          \"  background: var(--Background-primaire, #fff); color: var(--Text-primary, #1e293b);\\n\" +\n");
/*  817 */     js.append("          \"  font: inherit; font-size: 12.5px; font-weight: 500; outline: 0;\\n\" +\n");
/*  818 */     js.append("          \"}\\n\" +\n");
/*  819 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-input::placeholder {\\n\" +\n");
/*  820 */     js.append("          \"  color: var(--Text-secondary, #94a3b8);\\n\" +\n");
/*  821 */     js.append("          \"}\\n\" +\n");
/*  822 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-input:focus {\\n\" +\n");
/*  823 */     js.append("          \"  border-color: var(--Primaire-blue-main-color, #818cf8); box-shadow: 0 0 0 3px rgba(129, 140, 248, .2);\\n\" +\n");
/*  824 */     js.append("          \"}\\n\" +\n");
/*  825 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-cancel {\\n\" +\n");
/*  826 */     js.append("          \"  position: absolute; right: 3px; display: inline-grid; width: 25px; height: 25px;\\n\" +\n");
/*  827 */     js.append("          \"  place-items: center; padding: 0; border: 0; border-radius: 50%; background: transparent;\\n\" +\n");
/*  828 */     js.append("          \"  color: var(--Text-secondary, #64748b); cursor: pointer; font-size: 17px; line-height: 1;\\n\" +\n");
/*  829 */     js.append("          \"}\\n\" +\n");
/*  830 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-cancel:hover,\\n\" +\n");
/*  831 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-cancel:focus-visible {\\n\" +\n");
/*  832 */     js.append("          \"  background: var(--Background-tertiaire, #eef2f7); color: var(--Text-primary, #1e293b); outline: 0;\\n\" +\n");
/*  833 */     js.append("          \"}\\n\" +\n");
/*  834 */     js.append("          \"[data-apj-filter-root] tbody tr.apj-table-filter-row-hidden { display: none !important; }\\n\" +\n");
/*  835 */     js.append("          \"[data-apj-filter-root] .apj-table-column-filter-empty {\\n\" +\n");
/*  836 */     js.append("          \"  margin: 10px 12px; color: var(--Text-secondary, #64748b); font-size: 13px;\\n\" +\n");
/*  837 */     js.append("          \"}\\n\" +\n");
/*  838 */     js.append("          \"[data-apj-filter-root] [data-apj-filter-empty][hidden] { display: none !important; }\";\n");
/*  839 */     js.append("        document.head.appendChild(style);\n");
/*  840 */     js.append("      }\n");
/*  841 */     js.append("\n");
/*  842 */     js.append("      const SEARCH_ICON = '<svg viewBox=\"0 0 24 24\" class=\"icon\" aria-hidden=\"true\"><circle cx=\"11\" cy=\"11\" r=\"6.5\"/><line x1=\"16\" y1=\"16\" x2=\"21\" y2=\"21\"/></svg>';\n");
/*  843 */     js.append("      let instanceSequence = 0;\n");
/*  844 */     js.append("\n");
/*  845 */     js.append("      class CumulativeTableFilter {\n");
/*  846 */     js.append("        constructor(root, table) {\n");
/*  847 */     js.append("          this.root = root;\n");
/*  848 */     js.append("          this.table = table;\n");
/*  849 */     js.append("          this.instanceId = ++instanceSequence;\n");
/*  850 */     js.append("          this.filters = new Map();\n");
/*  851 */     js.append("          this.openColumnKey = null;\n");
/*  852 */     js.append("          this.cellValueCache = new WeakMap();\n");
/*  853 */     js.append("          this.refreshScheduled = false;\n");
/*  854 */     js.append("          this.emptyState = root.querySelector(\"[data-apj-filter-empty]\");\n");
/*  855 */     js.append("          this.checkAll = table.querySelector(\"[data-check-all]\");\n");
/*  856 */     js.append("\n");
/*  857 */     js.append("          // Seuls les en-tÃªtes mÃ©tier marquÃ©s par APJ deviennent filtrables.\n");
/*  858 */     js.append("          this.columns = Array.from(table.tHead.rows[0].cells)\n");
/*  859 */     js.append("            .map((header, cellIndex) => {\n");
/*  860 */     js.append("              if (!header.hasAttribute(\"data-apj-filter-column\")) return null;\n");
/*  861 */     js.append("              return {\n");
/*  862 */     js.append("                key: \"column-\" + cellIndex,\n");
/*  863 */     js.append("                label: header.textContent.replace(/\\s+/g, \" \").trim(),\n");
/*  864 */     js.append("                cellIndex: cellIndex,\n");
/*  865 */     js.append("                header: header\n");
/*  866 */     js.append("              };\n");
/*  867 */     js.append("            })\n");
/*  868 */     js.append("            .filter(Boolean);\n");
/*  869 */     js.append("\n");
/*  870 */     js.append("          this.installHeaderFilters();\n");
/*  871 */     js.append("          this.bindEvents();\n");
/*  872 */     js.append("          this.observeTable();\n");
/*  873 */     js.append("          this.applyFilters();\n");
/*  874 */     js.append("        }\n");
/*  875 */     js.append("\n");
/*  876 */     js.append("        installHeaderFilters() {\n");
/*  877 */     js.append("          this.columns.forEach((column, index) => {\n");
/*  878 */     js.append("            const header = column.header;\n");
/*  879 */     js.append("            const originalContent = Array.from(header.childNodes);\n");
/*  880 */     js.append("            const control = document.createElement(\"div\");\n");
/*  881 */     js.append("            const summary = document.createElement(\"div\");\n");
/*  882 */     js.append("            const label = document.createElement(\"span\");\n");
/*  883 */     js.append("            const toggle = document.createElement(\"button\");\n");
/*  884 */     js.append("            const editor = document.createElement(\"div\");\n");
/*  885 */     js.append("            const input = document.createElement(\"input\");\n");
/*  886 */     js.append("            const cancel = document.createElement(\"button\");\n");
/*  887 */     js.append("            const inputId = \"apj-table-column-filter-\" + this.instanceId + \"-\" + index;\n");
/*  888 */     js.append("\n");
/*  889 */     js.append("            control.className = \"apj-table-column-filter\";\n");
/*  890 */     js.append("            control.dataset.apjColumnFilter = column.key;\n");
/*  891 */     js.append("\n");
/*  892 */     js.append("            summary.className = \"apj-table-column-filter-summary\";\n");
/*  893 */     js.append("            label.className = \"apj-table-column-filter-label\";\n");
/*  894 */     js.append("            originalContent.forEach((node) => label.appendChild(node));\n");
/*  895 */     js.append("\n");
/*  896 */     js.append("            toggle.type = \"button\";\n");
/*  897 */     js.append("            toggle.className = \"apj-table-column-filter-toggle\";\n");
/*  898 */     js.append("            toggle.dataset.apjColumnFilterToggle = column.key;\n");
/*  899 */     js.append("            toggle.setAttribute(\"aria-label\", \"Filtrer \" + column.label);\n");
/*  900 */     js.append("            toggle.setAttribute(\"aria-controls\", inputId);\n");
/*  901 */     js.append("            toggle.setAttribute(\"aria-expanded\", \"false\");\n");
/*  902 */     js.append("            toggle.setAttribute(\"aria-pressed\", \"false\");\n");
/*  903 */     js.append("            toggle.insertAdjacentHTML(\"beforeend\", SEARCH_ICON);\n");
/*  904 */     js.append("            summary.append(label, toggle);\n");
/*  905 */     js.append("\n");
/*  906 */     js.append("            editor.className = \"apj-table-column-filter-editor\";\n");
/*  907 */     js.append("            editor.hidden = true;\n");
/*  908 */     js.append("\n");
/*  909 */     js.append("            input.id = inputId;\n");
/*  910 */     js.append("            input.type = \"text\";\n");
/*  911 */     js.append("            input.className = \"apj-table-column-filter-input\";\n");
/*  912 */     js.append("            input.dataset.apjColumnFilterInput = column.key;\n");
/*  913 */     js.append("            input.placeholder = column.label;\n");
/*  914 */     js.append("            input.autocomplete = \"off\";\n");
/*  915 */     js.append("            input.spellcheck = false;\n");
/*  916 */     js.append("            input.setAttribute(\"aria-label\", \"Filtrer \" + column.label);\n");
/*  917 */     js.append("\n");
/*  918 */     js.append("            cancel.type = \"button\";\n");
/*  919 */     js.append("            cancel.className = \"apj-table-column-filter-cancel\";\n");
/*  920 */     js.append("            cancel.dataset.apjColumnFilterCancel = column.key;\n");
/*  921 */     js.append("            cancel.setAttribute(\"aria-label\", \"Fermer le filtre \" + column.label);\n");
/*  922 */     js.append("            cancel.textContent = \"\\u00d7\";\n");
/*  923 */     js.append("\n");
/*  924 */     js.append("            editor.append(input, cancel);\n");
/*  925 */     js.append("            control.append(summary, editor);\n");
/*  926 */     js.append("            header.replaceChildren(control);\n");
/*  927 */     js.append("\n");
/*  928 */     js.append("            column.control = control;\n");
/*  929 */     js.append("            column.toggle = toggle;\n");
/*  930 */     js.append("            column.editor = editor;\n");
/*  931 */     js.append("            column.input = input;\n");
/*  932 */     js.append("            column.cancel = cancel;\n");
/*  933 */     js.append("          });\n");
/*  934 */     js.append("        }\n");
/*  935 */     js.append("\n");
/*  936 */     js.append("        bindEvents() {\n");
/*  937 */     js.append("          this.columns.forEach((column) => {\n");
/*  938 */     js.append("            column.toggle.addEventListener(\"click\", (event) => {\n");
/*  939 */     js.append("              event.preventDefault();\n");
/*  940 */     js.append("              event.stopPropagation();\n");
/*  941 */     js.append("              if (this.openColumnKey === column.key) {\n");
/*  942 */     js.append("                this.closeEditor(column.key, false);\n");
/*  943 */     js.append("              } else {\n");
/*  944 */     js.append("                this.openEditor(column.key);\n");
/*  945 */     js.append("              }\n");
/*  946 */     js.append("            });\n");
/*  947 */     js.append("\n");
/*  948 */     js.append("            // L'Ã©vÃ©nement input applique le filtre Ã  chaque caractÃ¨re saisi.\n");
/*  949 */     js.append("            column.input.addEventListener(\"input\", () => {\n");
/*  950 */     js.append("              this.updateFilter(column);\n");
/*  951 */     js.append("            });\n");
/*  952 */     js.append("\n");
/*  953 */     js.append("            column.input.addEventListener(\"keydown\", (event) => {\n");
/*  954 */     js.append("              if (event.key !== \"Escape\") return;\n");
/*  955 */     js.append("              event.preventDefault();\n");
/*  956 */     js.append("              this.closeEditor(column.key, true);\n");
/*  957 */     js.append("            });\n");
/*  958 */     js.append("\n");
/*  959 */     js.append("            column.cancel.addEventListener(\"click\", (event) => {\n");
/*  960 */     js.append("              event.preventDefault();\n");
/*  961 */     js.append("              event.stopPropagation();\n");
/*  962 */     js.append("              if (this.normalize(column.input.value) === \"\") {\n");
/*  963 */     js.append("                this.closeEditor(column.key, true);\n");
/*  964 */     js.append("                return;\n");
/*  965 */     js.append("              }\n");
/*  966 */     js.append("              column.input.value = \"\";\n");
/*  967 */     js.append("              this.updateFilter(column);\n");
/*  968 */     js.append("              column.input.focus();\n");
/*  969 */     js.append("            });\n");
/*  970 */     js.append("          });\n");
/*  971 */     js.append("\n");
/*  972 */     js.append("          this.handleDocumentClick = (event) => {\n");
/*  973 */     js.append("            const column = this.getColumn(this.openColumnKey);\n");
/*  974 */     js.append("            if (column && !column.control.contains(event.target)) {\n");
/*  975 */     js.append("              this.closeEditor(column.key, false);\n");
/*  976 */     js.append("            }\n");
/*  977 */     js.append("          };\n");
/*  978 */     js.append("\n");
/*  979 */     js.append("          this.handleDocumentKeydown = (event) => {\n");
/*  980 */     js.append("            if (event.key === \"Escape\" && this.openColumnKey) {\n");
/*  981 */     js.append("              this.closeEditor(this.openColumnKey, true);\n");
/*  982 */     js.append("            }\n");
/*  983 */     js.append("          };\n");
/*  984 */     js.append("\n");
/*  985 */     js.append("          document.addEventListener(\"click\", this.handleDocumentClick);\n");
/*  986 */     js.append("          document.addEventListener(\"keydown\", this.handleDocumentKeydown);\n");
/*  987 */     js.append("\n");
/*  988 */     js.append("          if (this.checkAll) {\n");
/*  989 */     js.append("            this.checkAll.addEventListener(\"change\", () => {\n");
/*  990 */     js.append("              this.getVisibleRows().forEach((row) => {\n");
/*  991 */     js.append("                const checkbox = row.querySelector('input[type=\"checkbox\"]');\n");
/*  992 */     js.append("                if (checkbox) checkbox.checked = this.checkAll.checked;\n");
/*  993 */     js.append("              });\n");
/*  994 */     js.append("              this.syncCheckAll();\n");
/*  995 */     js.append("            });\n");
/*  996 */     js.append("\n");
/*  997 */     js.append("            this.table.addEventListener(\"change\", (event) => {\n");
/*  998 */     js.append("              if (event.target.matches('input[type=\"checkbox\"]')) this.syncCheckAll();\n");
/*  999 */     js.append("            });\n");
/* 1000 */     js.append("          }\n");
/* 1001 */     js.append("        }\n");
/* 1002 */     js.append("\n");
/* 1003 */     js.append("        openEditor(columnKey) {\n");
/* 1004 */     js.append("          const column = this.getColumn(columnKey);\n");
/* 1005 */     js.append("          if (!column) return;\n");
/* 1006 */     js.append("\n");
/* 1007 */     js.append("          if (this.openColumnKey && this.openColumnKey !== columnKey) {\n");
/* 1008 */     js.append("            this.closeEditor(this.openColumnKey, false);\n");
/* 1009 */     js.append("          }\n");
/* 1010 */     js.append("\n");
/* 1011 */     js.append("          this.openColumnKey = columnKey;\n");
/* 1012 */     js.append("          column.editor.hidden = false;\n");
/* 1013 */     js.append("          column.control.classList.add(\"is-editing\");\n");
/* 1014 */     js.append("          column.toggle.setAttribute(\"aria-expanded\", \"true\");\n");
/* 1015 */     js.append("          column.input.focus();\n");
/* 1016 */     js.append("          column.input.select();\n");
/* 1017 */     js.append("        }\n");
/* 1018 */     js.append("\n");
/* 1019 */     js.append("        closeEditor(columnKey, restoreFocus) {\n");
/* 1020 */     js.append("          const column = this.getColumn(columnKey);\n");
/* 1021 */     js.append("          if (!column) return;\n");
/* 1022 */     js.append("\n");
/* 1023 */     js.append("          column.editor.hidden = true;\n");
/* 1024 */     js.append("          column.control.classList.remove(\"is-editing\");\n");
/* 1025 */     js.append("          column.toggle.setAttribute(\"aria-expanded\", \"false\");\n");
/* 1026 */     js.append("          if (this.openColumnKey === columnKey) this.openColumnKey = null;\n");
/* 1027 */     js.append("          if (restoreFocus) column.toggle.focus();\n");
/* 1028 */     js.append("        }\n");
/* 1029 */     js.append("\n");
/* 1030 */     js.append("        updateFilter(column) {\n");
/* 1031 */     js.append("          const value = column.input.value;\n");
/* 1032 */     js.append("          const active = this.normalize(value) !== \"\";\n");
/* 1033 */     js.append("\n");
/* 1034 */     js.append("          if (active) this.filters.set(column.key, { value: value });\n");
/* 1035 */     js.append("          else this.filters.delete(column.key);\n");
/* 1036 */     js.append("\n");
/* 1037 */     js.append("          column.control.classList.toggle(\"is-active\", active);\n");
/* 1038 */     js.append("          column.header.classList.toggle(\"is-filter-active\", active);\n");
/* 1039 */     js.append("          column.toggle.setAttribute(\"aria-pressed\", String(active));\n");
/* 1040 */     js.append("          column.cancel.setAttribute(\"aria-label\", (active ? \"Effacer\" : \"Fermer\") + \" le filtre \" + column.label);\n");
/* 1041 */     js.append("          this.applyFilters();\n");
/* 1042 */     js.append("        }\n");
/* 1043 */     js.append("\n");
/* 1044 */     js.append("        observeTable() {\n");
/* 1045 */     js.append("          // Les lignes ajoutÃ©es aprÃ¨s une rÃ©ponse AJAX hÃ©ritent des filtres actifs.\n");
/* 1046 */     js.append("          this.observer = new MutationObserver(() => {\n");
/* 1047 */     js.append("            this.cellValueCache = new WeakMap();\n");
/* 1048 */     js.append("            if (this.refreshScheduled) return;\n");
/* 1049 */     js.append("            this.refreshScheduled = true;\n");
/* 1050 */     js.append("            requestAnimationFrame(() => {\n");
/* 1051 */     js.append("              this.refreshScheduled = false;\n");
/* 1052 */     js.append("              this.applyFilters();\n");
/* 1053 */     js.append("            });\n");
/* 1054 */     js.append("          });\n");
/* 1055 */     js.append("\n");
/* 1056 */     js.append("          this.observer.observe(this.table, {\n");
/* 1057 */     js.append("            attributes: true,\n");
/* 1058 */     js.append("            attributeFilter: [\"data-filter-value\", \"data-filter-ignore\"],\n");
/* 1059 */     js.append("            childList: true,\n");
/* 1060 */     js.append("            characterData: true,\n");
/* 1061 */     js.append("            subtree: true\n");
/* 1062 */     js.append("          });\n");
/* 1063 */     js.append("        }\n");
/* 1064 */     js.append("\n");
/* 1065 */     js.append("        applyFilters() {\n");
/* 1066 */     js.append("          // Chaque ligne doit satisfaire tous les filtres actifs (AND).\n");
/* 1067 */     js.append("          const activeFilters = Array.from(this.filters.entries())\n");
/* 1068 */     js.append("            .map(([columnKey, filter]) => ({\n");
/* 1069 */     js.append("              column: this.getColumn(columnKey),\n");
/* 1070 */     js.append("              normalizedValue: this.normalize(filter.value)\n");
/* 1071 */     js.append("            }))\n");
/* 1072 */     js.append("            .filter((filter) => filter.column && filter.normalizedValue);\n");
/* 1073 */     js.append("\n");
/* 1074 */     js.append("          let visibleCount = 0;\n");
/* 1075 */     js.append("          this.getDataRows().forEach((row) => {\n");
/* 1076 */     js.append("            const matches = activeFilters.every((filter) => {\n");
/* 1077 */     js.append("              return this.normalize(this.getCellValue(row, filter.column)).includes(filter.normalizedValue);\n");
/* 1078 */     js.append("            });\n");
/* 1079 */     js.append("            this.setRowVisibility(row, matches);\n");
/* 1080 */     js.append("            if (matches) visibleCount += 1;\n");
/* 1081 */     js.append("          });\n");
/* 1082 */     js.append("\n");
/* 1083 */     js.append("          if (this.emptyState) this.emptyState.hidden = visibleCount !== 0;\n");
/* 1084 */     js.append("          this.syncCheckAll();\n");
/* 1085 */     js.append("        }\n");
/* 1086 */     js.append("\n");
/* 1087 */     js.append("        setRowVisibility(row, visible) {\n");
/* 1088 */     js.append("          row.classList.toggle(\"apj-table-filter-row-hidden\", !visible);\n");
/* 1089 */     js.append("          // Une fille suit sa mÃ¨re et conserve exactement la mÃªme visibilitÃ© de filtre.\n");
/* 1090 */     js.append("          let detailRow = row.nextElementSibling;\n");
/* 1091 */     js.append("          while (this.isDetailRow(detailRow)) {\n");
/* 1092 */     js.append("            detailRow.classList.toggle(\"apj-table-filter-row-hidden\", !visible);\n");
/* 1093 */     js.append("            detailRow = detailRow.nextElementSibling;\n");
/* 1094 */     js.append("          }\n");
/* 1095 */     js.append("        }\n");
/* 1096 */     js.append("\n");
/* 1097 */     js.append("        isDetailRow(row) {\n");
/*      */ 
/*      */     
/* 1100 */     js.append("          if (!row || row.tagName !== \"TR\" || !row.cells) return false;\n");
/* 1101 */     js.append("          if (row.hasAttribute(\"data-apj-filter-detail-row\") || row.classList.contains(\"collapse\")) return true;\n");
/* 1102 */     js.append("          const firstCell = row.cells[0];\n");
/* 1103 */     js.append("          return row.cells.length === 1 && firstCell && firstCell.classList.contains(\"collapse-container\");\n");
/* 1104 */     js.append("        }\n");
/* 1105 */     js.append("\n");
/* 1106 */     js.append("        getDataRows() {\n");
/* 1107 */     js.append("          const rows = [];\n");
/* 1108 */     js.append("          Array.from(this.table.tBodies).forEach((tbody) => {\n");
/* 1109 */     js.append("            Array.from(tbody.rows).forEach((row) => {\n");
/* 1110 */     js.append("              if (!this.isDetailRow(row)) rows.push(row);\n");
/* 1111 */     js.append("            });\n");
/* 1112 */     js.append("          });\n");
/* 1113 */     js.append("          return rows;\n");
/* 1114 */     js.append("        }\n");
/* 1115 */     js.append("\n");
/* 1116 */     js.append("        getCellValue(row, column) {\n");
/* 1117 */     js.append("          let rowCache = this.cellValueCache.get(row);\n");
/* 1118 */     js.append("          if (!rowCache) {\n");
/* 1119 */     js.append("            rowCache = new Map();\n");
/* 1120 */     js.append("            this.cellValueCache.set(row, rowCache);\n");
/* 1121 */     js.append("          }\n");
/* 1122 */     js.append("          if (rowCache.has(column.key)) return rowCache.get(column.key);\n");
/* 1123 */     js.append("\n");
/* 1124 */     js.append("          const cell = row.cells[column.cellIndex];\n");
/* 1125 */     js.append("          const value = cell ? this.extractBusinessText(cell) : \"\";\n");
/* 1126 */     js.append("          rowCache.set(column.key, value);\n");
/* 1127 */     js.append("          return value;\n");
/* 1128 */     js.append("        }\n");
/* 1129 */     js.append("\n");
/* 1130 */     js.append("        extractBusinessText(cell) {\n");
/* 1131 */     js.append("          // Une valeur explicite prime; sinon on retient le dernier texte mÃ©tier non vide.\n");
/* 1132 */     js.append("          const explicitElement = cell.hasAttribute(\"data-filter-value\")\n");
/* 1133 */     js.append("            ? cell\n");
/* 1134 */     js.append("            : cell.querySelector(\"[data-filter-value]\");\n");
/* 1135 */     js.append("\n");
/* 1136 */     js.append("          if (explicitElement) {\n");
/* 1137 */     js.append("            const explicitValue = explicitElement.getAttribute(\"data-filter-value\");\n");
/* 1138 */     js.append("            if (explicitValue && explicitValue.trim()) return explicitValue.trim();\n");
/* 1139 */     js.append("            return explicitElement.textContent.replace(/\\s+/g, \" \").trim();\n");
/* 1140 */     js.append("          }\n");
/* 1141 */     js.append("\n");
/* 1142 */     js.append("          const clone = cell.cloneNode(true);\n");
/* 1143 */     js.append("          clone\n");
/* 1144 */     js.append("            .querySelectorAll(\"[data-filter-ignore], script, style, svg, button, input, select, textarea\")\n");
/* 1145 */     js.append("            .forEach((element) => element.remove());\n");
/* 1146 */     js.append("\n");
/* 1147 */     js.append("          const walker = document.createTreeWalker(clone, NodeFilter.SHOW_TEXT);\n");
/* 1148 */     js.append("          let deepestText = \"\";\n");
/* 1149 */     js.append("          let currentNode = walker.nextNode();\n");
/* 1150 */     js.append("          while (currentNode) {\n");
/* 1151 */     js.append("            const candidate = currentNode.nodeValue.replace(/\\s+/g, \" \").trim();\n");
/* 1152 */     js.append("            if (candidate) deepestText = candidate;\n");
/* 1153 */     js.append("            currentNode = walker.nextNode();\n");
/* 1154 */     js.append("          }\n");
/* 1155 */     js.append("          return deepestText;\n");
/* 1156 */     js.append("        }\n");
/* 1157 */     js.append("\n");
/* 1158 */     js.append("        normalize(value) {\n");
/* 1159 */     js.append("          return String(value || \"\")\n");
/* 1160 */     js.append("            .normalize(\"NFD\")\n");
/* 1161 */     js.append("            .replace(/[\\u0300-\\u036f]/g, \"\")\n");
/* 1162 */     js.append("            .toLocaleLowerCase(\"fr\")\n");
/* 1163 */     js.append("            .replace(/\\s+/g, \" \")\n");
/* 1164 */     js.append("            .trim();\n");
/* 1165 */     js.append("        }\n");
/* 1166 */     js.append("\n");
/* 1167 */     js.append("        getColumn(columnKey) {\n");
/* 1168 */     js.append("          return this.columns.find((column) => column.key === columnKey);\n");
/* 1169 */     js.append("        }\n");
/* 1170 */     js.append("\n");
/* 1171 */     js.append("        getVisibleRows() {\n");
/* 1172 */     js.append("          return this.getDataRows()\n");
/* 1173 */     js.append("            .filter((row) => !row.classList.contains(\"apj-table-filter-row-hidden\"));\n");
/* 1174 */     js.append("        }\n");
/* 1175 */     js.append("\n");
/* 1176 */     js.append("        syncCheckAll() {\n");
/* 1177 */     js.append("          if (!this.checkAll) return;\n");
/* 1178 */     js.append("          const visibleCheckboxes = this.getVisibleRows()\n");
/* 1179 */     js.append("            .map((row) => row.querySelector('input[type=\"checkbox\"]'))\n");
/* 1180 */     js.append("            .filter(Boolean);\n");
/* 1181 */     js.append("          const checkedCount = visibleCheckboxes.filter((checkbox) => checkbox.checked).length;\n");
/* 1182 */     js.append("          this.checkAll.checked = visibleCheckboxes.length > 0 && checkedCount === visibleCheckboxes.length;\n");
/* 1183 */     js.append("          this.checkAll.indeterminate = checkedCount > 0 && checkedCount < visibleCheckboxes.length;\n");
/* 1184 */     js.append("        }\n");
/* 1185 */     js.append("\n");
/* 1186 */     js.append("        getFilters() {\n");
/* 1187 */     js.append("          return Array.from(this.filters.entries()).map(([columnKey, filter]) => ({\n");
/* 1188 */     js.append("            column: columnKey,\n");
/* 1189 */     js.append("            value: filter.value\n");
/* 1190 */     js.append("          }));\n");
/* 1191 */     js.append("        }\n");
/* 1192 */     js.append("\n");
/* 1193 */     js.append("        refresh() {\n");
/* 1194 */     js.append("          this.cellValueCache = new WeakMap();\n");
/* 1195 */     js.append("          this.applyFilters();\n");
/* 1196 */     js.append("        }\n");
/* 1197 */     js.append("\n");
/* 1198 */     js.append("        destroy() {\n");
/* 1199 */     js.append("          this.observer.disconnect();\n");
/* 1200 */     js.append("          document.removeEventListener(\"click\", this.handleDocumentClick);\n");
/* 1201 */     js.append("          document.removeEventListener(\"keydown\", this.handleDocumentKeydown);\n");
/* 1202 */     js.append("          if (this.openColumnKey) this.closeEditor(this.openColumnKey, false);\n");
/* 1203 */     js.append("          this.getDataRows().forEach((row) => {\n");
/* 1204 */     js.append("            row.classList.remove(\"apj-table-filter-row-hidden\");\n");
/* 1205 */     js.append("          });\n");
/* 1206 */     js.append("        }\n");
/* 1207 */     js.append("      }\n");
/* 1208 */     js.append("\n");
/* 1209 */     js.append("      const instances = new WeakMap();\n");
/* 1210 */     js.append("      const api = {\n");
/* 1211 */     js.append("        initAll: function (scope) {\n");
/* 1212 */     js.append("          const roots = [];\n");
/* 1213 */     js.append("          if (scope.matches && scope.matches(\"[data-apj-filter-root]\")) roots.push(scope);\n");
/* 1214 */     js.append("          if (scope.querySelectorAll) roots.push(...scope.querySelectorAll(\"[data-apj-filter-root]\"));\n");
/* 1215 */     js.append("          roots.forEach((root) => {\n");
/* 1216 */     js.append("            if (instances.has(root)) return;\n");
/* 1217 */     js.append("            const table = root.querySelector(\"table[data-apj-filter-table]\");\n");
/* 1218 */     js.append("            if (!table || !table.tHead || !table.tHead.rows.length || !table.tBodies.length) return;\n");
/* 1219 */     js.append("            instances.set(root, new CumulativeTableFilter(root, table));\n");
/* 1220 */     js.append("          });\n");
/* 1221 */     js.append("        },\n");
/* 1222 */     js.append("        getInstance: function (root) {\n");
/* 1223 */     js.append("          return instances.get(root) || null;\n");
/* 1224 */     js.append("        }\n");
/* 1225 */     js.append("      };\n");
/* 1226 */     js.append("\n");
/* 1227 */     js.append("      window.ApjDataTableFilter = api;\n");
/* 1228 */     js.append("      api.initAll(document);\n");
/* 1229 */     js.append("\n");
/* 1230 */     js.append("      const documentObserver = new MutationObserver((mutations) => {\n");
/* 1231 */     js.append("        if (mutations.some((mutation) => mutation.addedNodes.length > 0)) api.initAll(document);\n");
/* 1232 */     js.append("      });\n");
/* 1233 */     js.append("      documentObserver.observe(document.documentElement, { childList: true, subtree: true });\n");
/* 1234 */     js.append("    })(window, document);\n");
/* 1235 */     js.append("</script>\n");
/* 1236 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTemplate() throws Exception {
/* 1244 */     String recapClass = "";
/*      */     
/* 1246 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 1247 */       setExpxml("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n");
/*      */       return;
/*      */     } 
/* 1250 */     boolean dataTableApjActive = (isDataTableApjEnabled() && !getIsRecap());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1257 */     String temp = "";
/* 1258 */     String tempcsv = "";
/* 1259 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 1260 */     temp = temp + "<div class=\"col-md-12 nopadding \"" + (dataTableApjActive ? " data-apj-filter-root" : "") + ">";
/*      */     
/* 1262 */     String boxClass = "box table-box";
/* 1263 */     if (this.isRecap) {
/* 1264 */       boxClass = "box-solid table-container recap-table";
/*      */     }
/* 1266 */     temp = temp + "<div class=\" " + boxClass + " \">";
/*      */ 
/*      */     
/* 1269 */     if (getIsRecap() == true) {
/* 1270 */       temp = temp + "<div>";
/* 1271 */       temp = temp + "<h3 class=\"box-title cardtitle h520pxSemibold\" align=\"left\"><span multi-lang>" + getTitre() + "</span><span style=\"color: #686868;font-size: 18px;font-weight: 400;font-family: 'Inter', sans-serif;\">" + getNbObject() + "</span></h3>";
/* 1272 */       temp = temp + "</div>";
/*      */     } 
/*      */     
/* 1275 */     temp = temp + "<div class=\"box-body table-responsive no-padding\">";
/* 1276 */     temp = temp + "<div id=\"selectnonee\" " + (!getIsRecap() ? " class='scroll-table-container' " : "") + " >";
/* 1277 */     temp = temp + "<table style='margin-bottom:0;' width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class='table table-hover table-striped' " + (!getIsRecap() ? "id='table-apj'" : "") + (dataTableApjActive ? " data-apj-filter-table" : "") + " >";
/* 1278 */     temp = temp + "<thead>";
/* 1279 */     temp = temp + "<tr class=\"" + getCssEntete() + "\">";
/* 1280 */     int nombreLigne = 0, nombreColonne = 0;
/* 1281 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 1283 */     Field[] listeFields = getListeField();
/*      */     
/* 1285 */     nombreColonne = (getDataDirecte()[0]).length;
/*      */     
/* 1287 */     String filterColumnAttribute = dataTableApjActive ? " data-apj-filter-column" : "";
/* 1288 */     for (int i = 0; i < nombreColonne; i++) {
/* 1289 */       String alignement = "center";
/*      */       
/* 1291 */       String libelle = getLibelleAffiche()[i];
/* 1292 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 1293 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1294 */           temp = temp + "<th" + filterColumnAttribute + " width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" class='contenuetable' style=\"" + ((getLibeEntete()[i].compareToIgnoreCase("etatlib") == 0) ? ";text-align:center" : "") + "\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " style=''><span multi-lang>" + libelle + "</span> m-1<i class='material-symbols-rounded' style='font-size: 16px;color: var(--Text-primary);font-weight: 400;margin-left:var(--Bases-4-space-1,4px)' >expand_all</i></a></th>";
/*      */         }
/* 1296 */         temp = temp + "<th" + filterColumnAttribute + " width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" class='contenuetable' style=\"" + ((getLibeEntete()[i].compareToIgnoreCase("etatlib") == 0) ? ";text-align:center" : "") + "\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " style=''><span multi-lang>" + libelle + "</span><i class='material-symbols-rounded' style='font-size: 16px;color: var(--Text-primary);font-weight: 400;margin-left:var(--Bases-4-space-1,4px)' >expand_all</i></a></th>";
/*      */       } else {
/* 1298 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1299 */           temp = temp + "<th" + filterColumnAttribute + " width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" class='contenuetable' style=\"background-color:#ffffff\" multi-lang>" + libelle + " m-1</th>";
/*      */         }
/* 1301 */         temp = temp + "<th" + filterColumnAttribute + " width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" class='contenuetable' style=\"background-color:#ffffff\" multi-lang>" + libelle + "</th>";
/*      */       } 
/*      */       
/* 1304 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 1305 */       if (i != nombreColonne - 1) {
/* 1306 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/*      */     
/* 1310 */     tempcsv = tempcsv + "\r\n";
/*      */     
/* 1312 */     if (!getPageModif().equalsIgnoreCase("") || (!getButeApres().equalsIgnoreCase("") && !getObjectClass().equalsIgnoreCase("") && !getNomTable().equalsIgnoreCase("")))
/*      */     {
/* 1314 */       temp = temp + "<th align=\"center\" valign=\"top\" style=\"background-color:#ffffff\"></th>";
/*      */     }
/* 1316 */     if (hasLienClicDroite() && !this.isRecap)
/* 1317 */       temp = temp + "<th class='contenuetable'></th>"; 
/* 1318 */     temp = temp + "</tr>";
/* 1319 */     temp = temp + "</thead>";
/* 1320 */     temp = temp + makeHtmlTemplateSansEntete();
/* 1321 */     tempxml = tempxml + "</tableau>\r\n";
/* 1322 */     temp = temp + "</table>";
/*      */     
/* 1324 */     temp = temp + "</div>";
/*      */     
/* 1326 */     temp = temp + "</div>";
/* 1327 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1330 */     if (dataTableApjActive) {
/* 1331 */       temp = temp + getHtmlDataTableApj();
/*      */     }
/* 1333 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1336 */     if (dataTableApjActive) {
/* 1337 */       temp = temp + getJsDataTableApj();
/*      */     }
/*      */     
/* 1340 */     setHtml(temp);
/* 1341 */     setExpcsv(tempcsv + Utilitaire.champNull(getExpcsv()));
/*      */ 
/*      */     
/* 1344 */     String contenuXml = Utilitaire.champNull(getExpxml());
/* 1345 */     if (contenuXml.contains("<row>")) {
/* 1346 */       if (!contenuXml.contains("<?xml")) {
/* 1347 */         setExpxml("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>\r\n" + contenuXml + "</tableau>\r\n");
/*      */       } else {
/* 1349 */         if (!contenuXml.contains("</tableau>")) {
/* 1350 */           contenuXml = contenuXml + "</tableau>\r\n";
/*      */         }
/* 1352 */         setExpxml(contenuXml);
/*      */       } 
/*      */     } else {
/* 1355 */       setExpxml(tempxml);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlTemplateSansEntete() throws Exception {
/* 1366 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 1367 */       return "";
/*      */     }
/* 1369 */     String temp = "";
/* 1370 */     String tempcsv = "";
/* 1371 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/*      */ 
/*      */     
/* 1374 */     int nombreLigne = 0, nombreColonne = 0;
/* 1375 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 1377 */     Field[] listeFields = getListeField();
/*      */     
/* 1379 */     nombreColonne = (getDataDirecte()[0]).length;
/*      */     
/* 1381 */     temp = temp + "<tbody>";
/* 1382 */     String objectId = "";
/* 1383 */     for (int i = 0; i < nombreLigne; i++) {
/*      */       
/* 1385 */       temp = temp + "<tr style=\"height:45px;\" onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 1386 */       tempxml = tempxml + "<row>";
/* 1387 */       int nombreLien = 0, j = 0, l = 0;
/* 1388 */       String actionLinksHtml = "";
/* 1389 */       if (hasLienClicDroite()) {
/* 1390 */         actionLinksHtml = makeHtmlLienClicDroite(this.data[i], this.data[i].getTuppleID());
/*      */       }
/* 1392 */       for (j = 0; j < nombreColonne; j++) {
/* 1393 */         String alignement = "left";
/* 1394 */         if (listeFields != null) {
/* 1395 */           for (int k = 0; k < listeFields.length; k++) {
/* 1396 */             if (listeFields[k].getName().compareToIgnoreCase(getLibeEntete()[j]) == 0) {
/* 1397 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 1398 */                 alignement = "left"; break;
/*      */               } 
/* 1400 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 1401 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 1404 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 1410 */         String lien = "";
/* 1411 */         if (getLienFille() != null && j == 0)
/*      */         {
/* 1413 */           lien = "<button type='button' class='toggle-button line-661' onclick='toggleRow(this)' id='" + getLienFille() + "' >+</button>";
/*      */         }
/* 1415 */         String apresLien = "";
/* 1416 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/*      */         
/* 1418 */         if (numeroColonne != -1) {
/* 1419 */           String colLien = getLibeEntete()[j];
/* 1420 */           String valL = getDataDirecte()[i][j];
/* 1421 */           if (getAttLien() != null) {
/* 1422 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 1424 */           if (getValeurLien() != null) {
/* 1425 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 1426 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 1428 */           nombreLien++;
/* 1429 */           String rajoutLien = "";
/* 1430 */           if (getUrlLien() != null) {
/* 1431 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 1433 */           l++;
/* 1434 */           String lienAutre = "";
/* 1435 */           if (isGroupe()) {
/* 1436 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 1437 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[i][g] + "&";
/*      */             }
/* 1439 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[i][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 1441 */             lienAutre = colLien + "=" + valL;
/* 1442 */             objectId = valL;
/*      */           } 
/*      */ 
/*      */           
/* 1446 */           if (!this.isModalOnClick) { lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>"; }
/*      */           else
/* 1448 */           { String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 1449 */             String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 1450 */             lien = lien + "<a href='#'  onclick=ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')>"; }
/*      */           
/* 1452 */           if (this.isModalOnClick && getColonneModal() != null && (getColonneModal()).length > 0) {
/* 1453 */             boolean estModal = false;
/* 1454 */             for (int k = 0; k < (getColonneModal()).length; k++) {
/* 1455 */               if (getColonneModal()[k].equalsIgnoreCase(getLibeEntete()[j])) {
/* 1456 */                 estModal = true;
/*      */                 break;
/*      */               } 
/*      */             } 
/* 1460 */             if (estModal) {
/* 1461 */               String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 1462 */               String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 1463 */               lien = lien + "<a href='#' onclick=\"ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')\">";
/*      */             } else {
/* 1465 */               lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/*      */             } 
/*      */           } 
/*      */           
/* 1469 */           apresLien = "</a>";
/*      */         } 
/* 1471 */         boolean test = false;
/* 1472 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 1473 */           alignement = "left";
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1482 */         if (getColGroupe() == null || getColGroupe().contains(getLibeEntete()[j]));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1499 */         if (getPourcentage() != null) {
/* 1500 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 1501 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 1502 */               test = true;
/* 1503 */               temp = temp + "<td style=\"vertical-align: middle;\" width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 1508 */         if (!test) {
/* 1509 */           if (getLibeEntete()[j].compareToIgnoreCase("etatLib") == 0) {
/* 1510 */             if (isColumnToHide(getLibeEntete()[j])) {
/* 1511 */               temp = temp + "<td class='contenuetable' style=\"text-align: center;\" width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */             } else {
/*      */               
/* 1514 */               temp = temp + "<td class='contenuetable' style=\"text-align: center;\" width=\"" + getPropEntet()[j] + "%\" align=\"center\" >" + getDataDirecte()[i][j] + "</td>";
/*      */             } 
/* 1516 */           } else if (getLibeEntete()[j].compareToIgnoreCase("image") == 0) {
/* 1517 */             if (isColumnToHide(getLibeEntete()[j])) {
/* 1518 */               temp = temp + "<td class='contenuetable' width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */             } else {
/* 1520 */               temp = temp + "<td class='contenuetable' width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" ><img src=\"/dossier/async/" + Utilitaire.champNull(getDataDirecte()[i][j]) + "\" style=\"width:" + getTailleImage() + "%;\"> </td>";
/*      */             }
/*      */           
/*      */           }
/* 1524 */           else if (isColumnToHide(getLibeEntete()[j])) {
/* 1525 */             temp = temp + "<td class='contenuetable' width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */           } else {
/* 1527 */             temp = temp + "<td class='contenuetable' width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" " + ((getLienFille() != null && j == 0) ? "style=\"display:flex;align-items:baseline;gap:4px;\"" : "") + ">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " " + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1538 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 1540 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 1541 */         if (j != nombreColonne - 1) {
/* 1542 */           tempcsv = tempcsv + ";";
/*      */         }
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
/* 1560 */       if (hasLienClicDroite()) {
/* 1561 */         if (!actionLinksHtml.isEmpty()) {
/* 1562 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\">\n    <button type=\"button\" class=\"more_info\" id=\"ellipsis1\" style=\"border: none; background: none;\">\n       <i class=\"material-symbols-rounded\" >more_vert</i>\n    </button>    <div id=\"more_action1\" class=\"mode_action\" style=\"display: none;margin-left:unset\">\n" + actionLinksHtml + "    </div>\n</td>";
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1572 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\"></td>";
/*      */         } 
/*      */       }
/*      */       
/* 1576 */       temp = temp + "</tr>";
/*      */       
/* 1578 */       if (getLienFille() != null)
/*      */       {
/* 1580 */         temp = temp + "<tr class='collapse' data-apj-filter-detail-row><td class='collapse-container' colspan=12><div id=" + getDataDirecte()[i][0] + "></td>\n            </tr>";
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1587 */       tempcsv = tempcsv + "\r\n";
/* 1588 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 1590 */     temp = temp + "</tbody>";
/* 1591 */     tempxml = tempxml + "</tableau>\r\n";
/*      */ 
/*      */     
/* 1594 */     setExpcsv(Utilitaire.champNull(getExpcsv()) + tempcsv);
/*      */     
/* 1596 */     setExpxml(tempxml);
/* 1597 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() throws Exception {
/* 1605 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 1606 */       setExpxml("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n");
/*      */ 
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1615 */     String temp = "";
/* 1616 */     String tempcsv = "";
/* 1617 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 1618 */     temp = temp + "<div class=\"row\">";
/* 1619 */     temp = temp + "<div class=\"row col-md-12\">";
/* 1620 */     temp = temp + "<div class=\"box box-solid\">";
/* 1621 */     temp = temp + "<div class=\"box-body table-responsive no-padding\">";
/* 1622 */     temp = temp + "<div id=\"selectnonee\">";
/* 1623 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-hover table-bordered\">";
/* 1624 */     temp = temp + "<thead>";
/* 1625 */     temp = temp + "<tr class=\"" + getCssEntete() + "\">";
/* 1626 */     int nombreLigne = 0, nombreColonne = 0;
/* 1627 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 1629 */     Field[] listeFields = getListeField();
/*      */     
/* 1631 */     nombreColonne = (getDataDirecte()[0]).length;
/* 1632 */     for (int i = 0; i < nombreColonne; i++) {
/* 1633 */       String alignement = "center";
/*      */       
/* 1635 */       String libelle = getLibelleAffiche()[i];
/* 1636 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 1637 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1638 */           temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#103a8e\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " style=''>" + libelle + " m-1</a></th>";
/*      */         }
/* 1640 */         temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#103a8e\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " style=''>" + libelle + "</a></th>";
/*      */       } else {
/* 1642 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1643 */           temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#ffffff\">" + libelle + " m-1</th>";
/*      */         }
/* 1645 */         temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#ffffff\">" + libelle + "</th>";
/*      */       } 
/*      */       
/* 1648 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 1649 */       if (i != nombreColonne - 1) {
/* 1650 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/*      */     
/* 1654 */     tempcsv = tempcsv + "\r\n";
/*      */     
/* 1656 */     if (!getPageModif().equalsIgnoreCase("") || (!getButeApres().equalsIgnoreCase("") && !getObjectClass().equalsIgnoreCase("") && !getNomTable().equalsIgnoreCase("")))
/*      */     {
/* 1658 */       temp = temp + "<th align=\"center\" valign=\"top\" style=\"background-color:#ffffff\"></th>";
/*      */     }
/* 1660 */     temp = temp + "</tr>";
/* 1661 */     temp = temp + "</thead>";
/* 1662 */     temp = temp + "<tbody>";
/* 1663 */     String objectId = "";
/* 1664 */     for (int j = 0; j < nombreLigne; j++) {
/*      */       
/* 1666 */       temp = temp + "<tr onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 1667 */       tempxml = tempxml + "<row>";
/* 1668 */       int nombreLien = 0, k = 0, l = 0;
/* 1669 */       for (k = 0; k < nombreColonne; k++) {
/* 1670 */         String alignement = "left";
/* 1671 */         if (listeFields != null) {
/* 1672 */           for (int m = 0; m < listeFields.length; m++) {
/* 1673 */             if (listeFields[m].getName().compareToIgnoreCase(getLibeEntete()[k]) == 0) {
/* 1674 */               if (listeFields[m].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 1675 */                 alignement = "left"; break;
/*      */               } 
/* 1677 */               if (listeFields[m].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 1678 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 1681 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 1687 */         String lien = "";
/* 1688 */         if (getLienFille() != null && k == 0)
/*      */         {
/* 1690 */           lien = "<button class='toggle-button' type='button' onclick='toggleRow(this)' id='" + getLienFille() + "' >+</button>";
/*      */         }
/* 1692 */         String apresLien = "";
/* 1693 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[k], getColonneLien());
/*      */         
/* 1695 */         if (numeroColonne != -1) {
/* 1696 */           String colLien = getLibeEntete()[k];
/* 1697 */           String valL = getDataDirecte()[j][k];
/* 1698 */           if (getAttLien() != null) {
/* 1699 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 1701 */           if (getValeurLien() != null) {
/* 1702 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[j], getValeurLien()[nombreLien]);
/* 1703 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 1705 */           nombreLien++;
/* 1706 */           String rajoutLien = "";
/* 1707 */           if (getUrlLien() != null) {
/* 1708 */             rajoutLien = getRajoutLienMultiple(getData()[j], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 1710 */           l++;
/* 1711 */           String lienAutre = "";
/* 1712 */           if (isGroupe()) {
/* 1713 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 1714 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[j][g] + "&";
/*      */             }
/* 1716 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[j][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 1718 */             lienAutre = colLien + "=" + valL;
/* 1719 */             objectId = valL;
/*      */           } 
/* 1721 */           if (!this.isModalOnClick) { lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>"; }
/*      */           else
/* 1723 */           { String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 1724 */             String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 1725 */             lien = lien + "<a href='#'  onclick=ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')>"; }
/*      */           
/* 1727 */           if (this.isModalOnClick && getColonneModal() != null && (getColonneModal()).length > 0) {
/* 1728 */             for (int m = 0; m < (getColonneModal()).length; m++) {
/* 1729 */               if (!getColonneModal()[m].equalsIgnoreCase(getLibeEntete()[k])) {
/* 1730 */                 lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/*      */               }
/*      */               else {
/*      */                 
/* 1734 */                 String rep = "";
/* 1735 */                 if (!isGroupe()) rep = lienAutre.split("=")[0]; 
/* 1736 */                 String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 1737 */                 String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 1738 */                 lien = lien + "<a href='#'  onclick=ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')>";
/*      */               } 
/*      */             } 
/*      */           }
/* 1742 */           apresLien = "</a>";
/*      */         } 
/* 1744 */         boolean test = false;
/* 1745 */         if (getDataDirecte()[j][k].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 1746 */           alignement = "left";
/*      */         }
/* 1748 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[j][k]);
/* 1749 */         if (testsplit.contains(",")) {
/* 1750 */           String[] testsplits = testsplit.split(",");
/* 1751 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 1752 */             alignement = "right";
/*      */           }
/*      */         } 
/* 1755 */         if (getColGroupe() == null || getColGroupe().contains(getLibeEntete()[k]));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1772 */         if (getPourcentage() != null) {
/* 1773 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 1774 */             if (this.libeEntete[k].equals(getPourcentage()[element])) {
/* 1775 */               test = true;
/* 1776 */               temp = temp + "<td width=\"" + getPropEntet()[k] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[j][k]) + " (" + Utilitaire.formaterAr(getPourc()[element][j]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 1781 */         if (!test)
/*      */         {
/*      */           
/* 1784 */           if (isColumnToHide(getLibeEntete()[k])) {
/* 1785 */             temp = temp + "<td width=\"" + getPropEntet()[k] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */           } else {
/* 1787 */             temp = temp + "<td width=\"" + getPropEntet()[k] + "%\" align=\"" + alignement + "\" >" + lien + Utilitaire.champNull(getDataDirecte()[j][k]) + " " + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1794 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[j][k]);
/*      */         
/* 1796 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), k) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[j][k]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), k) + ">\r\n";
/* 1797 */         if (k != nombreColonne - 1) {
/* 1798 */           tempcsv = tempcsv + ";";
/*      */         }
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
/* 1817 */       if (hasLienClicDroite()) {
/* 1818 */         String actionLinksHtml = makeHtmlLienClicDroite(this.data[j], this.data[j].getTuppleID());
/* 1819 */         if (!actionLinksHtml.isEmpty()) {
/* 1820 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\">\n    <button type=\"button\" class=\"more_info\" style=\"border: none; background: none;\">\n       <i class=\"material-symbols-rounded\">more_vert</i>\n    </button>    <div class=\"mode_action\" style=\"display: none;\">\n" + actionLinksHtml + "    </div>\n</td>";
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1830 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\"></td>";
/*      */         } 
/*      */       } 
/* 1833 */       temp = temp + "</tr>";
/* 1834 */       if (getLienFille() != null)
/*      */       {
/* 1836 */         temp = temp + "<tr class='collapse' data-apj-filter-detail-row><td class='collapse-container' colspan=12><div id=" + getDataDirecte()[j][0] + "></td>\n            </tr>";
/*      */       }
/*      */       
/* 1839 */       tempcsv = tempcsv + "\r\n";
/* 1840 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 1842 */     temp = temp + "</tbody>";
/* 1843 */     tempxml = tempxml + "</tableau>\r\n";
/* 1844 */     temp = temp + "</table>";
/* 1845 */     temp = temp + "</div>";
/* 1846 */     temp = temp + "</div>";
/* 1847 */     temp = temp + "</div>";
/* 1848 */     temp = temp + "</div>";
/* 1849 */     temp = temp + "</div>";
/* 1850 */     setHtml(temp);
/* 1851 */     setExpcsv(tempcsv);
/* 1852 */     setExpxml(tempxml);
/*      */   }
/*      */   
/*      */   public void makeHtmlAvecOrdre() throws Exception {
/* 1856 */     String temp = "";
/*      */     
/* 1858 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 1861 */     String tempcsv = "";
/* 1862 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 1863 */     temp = temp + "<div class=\"table-result\">";
/* 1864 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-sortable \">";
/* 1865 */     temp = temp + "<thead>";
/* 1866 */     temp = temp + "<tr class=\"table-header\">";
/* 1867 */     int nombreLigne = 0, nombreColonne = 0;
/* 1868 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 1870 */     Field[] listeFields = getListeField();
/*      */     
/* 1872 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 1873 */     for (i = 0; i < nombreColonne; i++) {
/* 1874 */       String ordre = "";
/* 1875 */       String colonneOrdre = "";
/* 1876 */       String[] params = getCritereLienString().split("&");
/* 1877 */       if (params.length > 0) {
/* 1878 */         for (int j = 0; j < params.length; j++) {
/* 1879 */           if (params[j].contains("ordre"))
/* 1880 */             ordre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : ""; 
/* 1881 */           if (params[j].contains("colonne")) {
/* 1882 */             colonneOrdre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : "";
/*      */           }
/*      */         } 
/*      */       }
/* 1886 */       String alignement = "center";
/*      */       
/* 1888 */       String libelle = getLibelleAffiche()[i];
/* 1889 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/*      */         
/* 1891 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1892 */           String str = "";
/* 1893 */           if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 1894 */             str = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span> m-1</a></th>";
/*      */           }
/* 1896 */           else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 1897 */             str = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr; m-1</a></th>";
/*      */           } else {
/*      */             
/* 1900 */             str = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr; m-1</a></th>";
/*      */           } 
/* 1902 */           temp = temp + str;
/*      */         } 
/* 1904 */         String entete = "";
/* 1905 */         if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 1906 */           entete = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span></a></th>";
/*      */         }
/* 1908 */         else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 1909 */           entete = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr;</a></th>";
/*      */         } else {
/*      */           
/* 1912 */           entete = "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr;</a></th>";
/*      */         } 
/* 1914 */         temp = temp + entete;
/*      */       } else {
/* 1916 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 1917 */           temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + libelle + " m-1</th>";
/*      */         }
/* 1919 */         temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\">" + libelle + "</th>";
/*      */       } 
/*      */       
/* 1922 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 1923 */       if (i != nombreColonne - 1) {
/* 1924 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/* 1927 */     tempcsv = tempcsv + "\r\n";
/* 1928 */     temp = temp + "</tr>";
/* 1929 */     temp = temp + "</thead>";
/* 1930 */     temp = temp + "<tbody>\n";
/*      */     
/* 1932 */     for (i = 0; i < nombreLigne; i++) {
/*      */       
/* 1934 */       temp = temp + "<tr onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 1935 */       tempxml = tempxml + "<row>";
/* 1936 */       int nombreLien = 0, j = 0, l = 0;
/* 1937 */       for (j = 0; j < nombreColonne; j++) {
/* 1938 */         String alignement = "left";
/* 1939 */         if (listeFields != null) {
/* 1940 */           for (int k = 0; k < listeFields.length; k++) {
/* 1941 */             if (listeFields[k].getName().compareToIgnoreCase(getLibeEntete()[j]) == 0) {
/* 1942 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 1943 */                 alignement = "left"; break;
/*      */               } 
/* 1945 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 1946 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 1949 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 1955 */         String lien = "";
/* 1956 */         String apresLien = "";
/* 1957 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/*      */         
/* 1959 */         if (numeroColonne != -1) {
/* 1960 */           String colLien = getLibeEntete()[j];
/* 1961 */           String valL = getDataDirecte()[i][j];
/* 1962 */           if (getAttLien() != null) {
/* 1963 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 1965 */           if (getValeurLien() != null) {
/* 1966 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 1967 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 1969 */           nombreLien++;
/* 1970 */           String rajoutLien = "";
/* 1971 */           if (getUrlLien() != null) {
/* 1972 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 1974 */           l++;
/* 1975 */           String lienAutre = "";
/* 1976 */           if (isGroupe()) {
/* 1977 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 1978 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[i][g] + "&";
/*      */             }
/* 1980 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[i][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 1982 */             lienAutre = colLien + "=" + valL;
/*      */           } 
/*      */           
/* 1985 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/* 1986 */           apresLien = "</a>";
/*      */         } 
/* 1988 */         boolean test = false;
/* 1989 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 1990 */           alignement = "left";
/*      */         }
/* 1992 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 1993 */         if (testsplit.contains(",")) {
/* 1994 */           String[] testsplits = testsplit.split(",");
/* 1995 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 1996 */             alignement = "right";
/*      */           }
/*      */         } 
/*      */         
/* 2000 */         if (getPourcentage() != null) {
/* 2001 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 2002 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 2003 */               test = true;
/* 2004 */               temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 2009 */         if (!test) {
/* 2010 */           if (isColumnToHide(getLibeEntete()[j])) {
/* 2011 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */           } else {
/* 2013 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" >" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " " + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 2019 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 2021 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 2022 */         if (j != nombreColonne - 1) {
/* 2023 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 2026 */       temp = temp + "</tr>";
/* 2027 */       tempcsv = tempcsv + "\r\n";
/* 2028 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/*      */     
/* 2031 */     temp = temp + "</tbody>\n</table>\n</div>";
/*      */ 
/*      */     
/* 2034 */     setHtml(temp);
/* 2035 */     setExpcsv(tempcsv);
/* 2036 */     setExpxml(tempxml);
/*      */   }
/*      */   
/*      */   public void makeHtmlRecap() throws Exception {
/* 2040 */     String temp = "";
/*      */     
/* 2042 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2045 */     temp = temp + "<div class=\"recap-container d-flex\">";
/* 2046 */     int nombreLigne = 0, nombreColonne = 0;
/* 2047 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 2049 */     nombreColonne = (getDataDirecte()[0]).length;
/* 2050 */     for (int p = 0; p < nombreLigne; p++) {
/* 2051 */       for (int j = 0; j < nombreColonne; j++) {
/* 2052 */         int nbrColMd = 12 / (nombreColonne - 1);
/* 2053 */         if (nbrColMd <= 1) nbrColMd = 1; 
/* 2054 */         if (nbrColMd >= 12) nbrColMd = 10; 
/* 2055 */         String classe = "'col-md-" + nbrColMd + " recap p-3'";
/* 2056 */         if (getLibeEntete()[j].compareToIgnoreCase("") != 0 && getDataDirecte()[p][j].compareToIgnoreCase("Total") != 0) {
/* 2057 */           temp = temp + "<div class=" + classe + ">";
/* 2058 */           temp = temp + "<div class=\"recap-header\">" + getLibelleAffiche()[j] + "</div>";
/* 2059 */           temp = temp + "<div class='recap-data'>" + Utilitaire.champNull(getDataDirecte()[p][j]) + "</div>";
/* 2060 */           temp = temp + "</div>";
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2066 */     temp = temp + "</div>";
/* 2067 */     setHtmlRecap(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml(boolean recap, String recap1, String recap2) throws Exception {
/* 2077 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2080 */     String temp = "";
/* 2081 */     String tempcsv = "";
/* 2082 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 2083 */     temp = temp + "<div class=\"row\">";
/* 2084 */     temp = temp + "<div class=\"row col-md-12\">";
/* 2085 */     temp = temp + "<div class=\"box\">";
/* 2086 */     temp = temp + "<div class=\"box-header\">";
/* 2087 */     temp = temp + "<h3 class=\"box-title\" align=\"center\">" + getTitre() + "</h3>";
/* 2088 */     temp = temp + "</div>";
/* 2089 */     temp = temp + "<div class=\"box-body table-responsive no-padding\">";
/* 2090 */     temp = temp + "<div id=\"selectnonee\">";
/* 2091 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"1\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-hover table-bordered\">";
/* 2092 */     temp = temp + "<thead>";
/*      */     
/* 2094 */     if (recap) {
/*      */       
/* 2096 */       temp = temp + "<tr class=\"" + getCssEntete() + "\">";
/* 2097 */       temp = temp + "<th></th>";
/* 2098 */       temp = temp + "<th></th>";
/* 2099 */       temp = temp + "<th></th>";
/* 2100 */       temp = temp + "<th></th>";
/* 2101 */       temp = temp + "<th></th>";
/* 2102 */       temp = temp + "<th>Somme montant</th>";
/* 2103 */       temp = temp + "<th>" + recap2 + "</th>";
/* 2104 */       temp = temp + "<th>Somme credit</th>";
/* 2105 */       temp = temp + "<th>" + recap2 + "</th>";
/* 2106 */       temp = temp + "</tr>";
/*      */     } 
/*      */     
/* 2109 */     temp = temp + "<tr class=\"" + getCssEntete() + "\">";
/* 2110 */     int nombreLigne = 0, nombreColonne = 0;
/* 2111 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 2113 */     Field[] listeFields = getListeField();
/*      */     
/* 2115 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 2116 */     for (i = 0; i < nombreColonne; i++) {
/* 2117 */       String alignement = "center";
/*      */       
/* 2119 */       String libelle = getLibelleAffiche()[i];
/* 2120 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 2121 */         temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#103a8e\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " style=''>" + libelle + "</a></th>";
/*      */       } else {
/* 2123 */         temp = temp + "<th width=\"" + getPropEntet()[i] + "%\" align=\"" + alignement + "\" valign=\"top\" style=\"background-color:#103a8e\">" + libelle + "</th>";
/*      */       } 
/*      */       
/* 2126 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 2127 */       if (i != nombreColonne - 1) {
/* 2128 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/* 2131 */     tempcsv = tempcsv + "\r\n";
/* 2132 */     temp = temp + "</tr>";
/* 2133 */     temp = temp + "</thead>";
/* 2134 */     temp = temp + "<tbody>";
/* 2135 */     for (i = 0; i < nombreLigne; i++) {
/*      */       
/* 2137 */       temp = temp + "<tr onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 2138 */       tempxml = tempxml + "<row>";
/* 2139 */       int nombreLien = 0, j = 0, l = 0;
/* 2140 */       for (j = 0; j < nombreColonne; j++) {
/* 2141 */         String alignement = "left";
/* 2142 */         if (listeFields != null) {
/* 2143 */           for (int k = 0; k < listeFields.length; k++) {
/* 2144 */             if (listeFields[k].getName().compareToIgnoreCase(getLibeEntete()[j]) == 0) {
/* 2145 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 2146 */                 alignement = "left"; break;
/*      */               } 
/* 2148 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 2149 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 2152 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 2158 */         String lien = "";
/* 2159 */         String apresLien = "";
/* 2160 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/*      */         
/* 2162 */         if (numeroColonne != -1) {
/* 2163 */           String colLien = getLibeEntete()[j];
/* 2164 */           String valL = getDataDirecte()[i][j];
/* 2165 */           if (getAttLien() != null) {
/* 2166 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 2168 */           if (getValeurLien() != null) {
/* 2169 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 2170 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 2172 */           nombreLien++;
/* 2173 */           String rajoutLien = "";
/* 2174 */           if (getUrlLien() != null) {
/* 2175 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 2177 */           l++;
/* 2178 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + rajoutLien + "'>";
/* 2179 */           apresLien = "</a>";
/*      */         } 
/* 2181 */         boolean test = false;
/* 2182 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 2183 */           alignement = "left";
/*      */         }
/* 2185 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 2186 */         if (testsplit.contains(",")) {
/* 2187 */           String[] testsplits = testsplit.split(",");
/* 2188 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 2189 */             alignement = "right";
/*      */           }
/*      */         } 
/* 2192 */         if (getPourcentage() != null) {
/* 2193 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 2194 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 2195 */               test = true;
/* 2196 */               temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 2201 */         if (!test)
/*      */         {
/* 2203 */           if (isColumnToHide(getLibeEntete()[j])) {
/* 2204 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "-" + apresLien + " </td>";
/*      */           } else {
/* 2206 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" >" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */         
/* 2211 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 2213 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 2214 */         if (j != nombreColonne - 1) {
/* 2215 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 2218 */       temp = temp + "</tr>";
/* 2219 */       tempcsv = tempcsv + "\r\n";
/* 2220 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 2222 */     temp = temp + "</tbody>";
/* 2223 */     tempxml = tempxml + "</tableau>\r\n";
/* 2224 */     temp = temp + "</table>";
/* 2225 */     temp = temp + "</div>";
/* 2226 */     temp = temp + "</div>";
/* 2227 */     temp = temp + "</div>";
/* 2228 */     temp = temp + "</div>";
/* 2229 */     temp = temp + "</div>";
/* 2230 */     setHtml(temp);
/* 2231 */     setExpcsv(tempcsv);
/* 2232 */     setExpxml(tempxml);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeCsvExport() {
/* 2243 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 2244 */       return null;
/*      */     }
/* 2246 */     String[][] donnees = getDataDirecte();
/* 2247 */     int nombreColonne = (donnees[0]).length;
/* 2248 */     StringBuilder csv = new StringBuilder(donnees.length * nombreColonne * 16); int i;
/* 2249 */     for (i = 0; i < nombreColonne; i++) {
/* 2250 */       csv.append(Utilitaire.cleanCsv(getLibelleAffiche()[i]));
/* 2251 */       if (i != nombreColonne - 1) csv.append(';'); 
/*      */     } 
/* 2253 */     csv.append("\r\n");
/* 2254 */     for (i = 0; i < donnees.length; i++) {
/* 2255 */       for (int j = 0; j < nombreColonne; j++) {
/* 2256 */         csv.append(Utilitaire.cleanCsv(donnees[i][j]));
/* 2257 */         if (j != nombreColonne - 1) csv.append(';'); 
/*      */       } 
/* 2259 */       csv.append("\r\n");
/*      */     } 
/* 2261 */     return csv.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeXmlExport() {
/* 2268 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 2269 */       return "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n";
/*      */     }
/* 2271 */     String[][] donnees = getDataDirecte();
/* 2272 */     int nombreColonne = (donnees[0]).length;
/* 2273 */     String[] balises = new String[nombreColonne];
/* 2274 */     for (int j = 0; j < nombreColonne; j++) {
/* 2275 */       balises[j] = Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j);
/*      */     }
/* 2277 */     StringBuilder xml = new StringBuilder(donnees.length * nombreColonne * 32);
/* 2278 */     xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>");
/* 2279 */     for (int i = 0; i < donnees.length; i++) {
/* 2280 */       xml.append("<row>");
/* 2281 */       for (int k = 0; k < nombreColonne; k++) {
/* 2282 */         xml.append('<').append(balises[k]).append('>').append(Utilitaire.cleanXmlValue(donnees[i][k])).append("</").append(balises[k]).append(">\r\n");
/*      */       }
/* 2284 */       xml.append("</row>\r\n");
/*      */     } 
/* 2286 */     xml.append("</tableau>\r\n");
/* 2287 */     return xml.toString();
/*      */   }
/*      */   
/*      */   public void makeHtmlPDF() throws Exception {
/* 2291 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2294 */     StringBuilder temp = new StringBuilder();
/*      */     
/* 2296 */     temp.append("<table align='center' border='1'>");
/* 2297 */     temp.append("<thead>");
/* 2298 */     temp.append("<tr>");
/* 2299 */     int nombreLigne = 0, nombreColonne = 0;
/* 2300 */     nombreLigne = (getDataDirecte()).length;
/* 2301 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 2302 */     for (i = 0; i < nombreColonne; i++) {
/* 2303 */       temp.append("<th style=\"font-size:9px\">" + getLibelleAffiche()[i] + "</th>");
/*      */     }
/* 2305 */     temp.append("</tr>");
/*      */     
/* 2307 */     temp.append("</thead>");
/* 2308 */     temp.append("<tbody>");
/* 2309 */     for (i = 0; i < nombreLigne; i++) {
/* 2310 */       temp.append("<tr>");
/* 2311 */       int nombreLien = 0, j = 0;
/* 2312 */       for (j = 0; j < nombreColonne; j++) {
/* 2313 */         String lien = "";
/* 2314 */         String apresLien = "";
/* 2315 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 2316 */         if (numeroColonne != -1) {
/* 2317 */           String colLien = getLibeEntete()[j];
/* 2318 */           String valL = getDataDirecte()[i][j];
/* 2319 */           if (getAttLien() != null) {
/* 2320 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 2322 */           if (getValeurLien() != null) {
/* 2323 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 2324 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 2326 */           nombreLien++;
/* 2327 */           lien = "";
/* 2328 */           apresLien = "";
/*      */         } 
/* 2330 */         boolean test = false;
/* 2331 */         if (getPourcentage() != null) {
/* 2332 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 2333 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 2334 */               test = true;
/* 2335 */               temp.append("<td align='center' style=\"font-size:9px\">" + lien + getDataDirecte()[i][j] + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>");
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 2340 */         if (!test)
/*      */         {
/* 2342 */           temp.append("<td align='center' style=\"font-size:9px\">" + lien + getDataDirecte()[i][j] + apresLien + " </td>");
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2348 */       temp.append("</tr>");
/*      */     } 
/* 2350 */     temp.append("</tbody>");
/* 2351 */     temp.append("</table>");
/*      */     
/* 2353 */     setHtml(temp.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlPDF(boolean recap, String v1, String v2) throws Exception {
/* 2364 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2367 */     String temp = "";
/*      */     
/* 2369 */     temp = temp + "<table align='center' border='1'>";
/* 2370 */     temp = temp + "<thead>";
/* 2371 */     if (recap) {
/* 2372 */       System.out.println("******** MISY RECAP");
/* 2373 */       temp = temp + "<tr>";
/* 2374 */       temp = temp + "<th></th>";
/* 2375 */       temp = temp + "<th></th>";
/* 2376 */       temp = temp + "<th></th>";
/* 2377 */       temp = temp + "<th></th>";
/* 2378 */       temp = temp + "<th></th>";
/* 2379 */       temp = temp + "<th>Somme montant</th>";
/* 2380 */       temp = temp + "<th>" + v1 + "</th>";
/* 2381 */       temp = temp + "<th>Somme credit</th>";
/* 2382 */       temp = temp + "<th>" + v2 + "</th>";
/* 2383 */       temp = temp + "</tr>";
/*      */     } 
/* 2385 */     temp = temp + "<tr>";
/* 2386 */     int nombreLigne = 0, nombreColonne = 0;
/* 2387 */     nombreLigne = (getDataDirecte()).length;
/* 2388 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 2389 */     for (i = 0; i < nombreColonne; i++) {
/* 2390 */       temp = temp + "<th style=\"font-size:9px\">" + getLibelleAffiche()[i] + "</th>";
/*      */     }
/* 2392 */     temp = temp + "</tr>";
/*      */     
/* 2394 */     temp = temp + "</thead>";
/* 2395 */     temp = temp + "<tbody>";
/* 2396 */     for (i = 0; i < nombreLigne; i++) {
/* 2397 */       temp = temp + "<tr>";
/* 2398 */       int nombreLien = 0, j = 0;
/* 2399 */       for (j = 0; j < nombreColonne; j++) {
/* 2400 */         String lien = "";
/* 2401 */         String apresLien = "";
/* 2402 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 2403 */         if (numeroColonne != -1) {
/* 2404 */           String colLien = getLibeEntete()[j];
/* 2405 */           String valL = getDataDirecte()[i][j];
/* 2406 */           if (getAttLien() != null) {
/* 2407 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 2409 */           if (getValeurLien() != null) {
/* 2410 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 2411 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 2413 */           nombreLien++;
/* 2414 */           lien = "";
/* 2415 */           apresLien = "";
/*      */         } 
/* 2417 */         boolean test = false;
/* 2418 */         if (getPourcentage() != null) {
/* 2419 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 2420 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 2421 */               test = true;
/* 2422 */               temp = temp + "<td align='center' style=\"font-size:9px\">" + lien + getDataDirecte()[i][j] + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 2427 */         if (!test)
/*      */         {
/* 2429 */           temp = temp + "<td align='center' style=\"font-size:9px\">" + lien + getDataDirecte()[i][j] + apresLien + " </td>";
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2435 */       temp = temp + "</tr>";
/*      */     } 
/* 2437 */     temp = temp + "</tbody>";
/* 2438 */     temp = temp + "</table>";
/*      */     
/* 2440 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getRajoutLienMultiple(ClassMAPTable e, String lien, String lienAffiche) {
/* 2451 */     String retour = "";
/* 2452 */     if (lien != null || lien.compareTo("") != 0) {
/* 2453 */       String[] g = Utilitaire.split(lien, "-");
/* 2454 */       String[] affiche = Utilitaire.split(lienAffiche, "-");
/* 2455 */       Field[] lf = getListeField();
/* 2456 */       for (int i = 0; i < g.length; i++) {
/* 2457 */         String valeur = e.getValInsert(g[i]);
/* 2458 */         for (int k = 0; k < lf.length; k++) {
/* 2459 */           if (lf[k].getName().compareTo(g[i]) == 0) {
/* 2460 */             if (lf[k].getType().getSimpleName().compareToIgnoreCase("Date") == 0) {
/* 2461 */               valeur = Utilitaire.convertDatyFormtoRealDatyFormat(valeur);
/*      */             }
/*      */             break;
/*      */           } 
/*      */         } 
/* 2466 */         if (lienAffiche != null) {
/* 2467 */           retour = retour + "&" + affiche[i] + "=" + valeur;
/*      */         } else {
/* 2469 */           retour = retour + "&" + g[i] + "=" + valeur;
/*      */         } 
/*      */       } 
/*      */     } 
/* 2473 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void transformerDataString() throws Exception {
/* 2481 */     Object valeurC = null;
/* 2482 */     int nombreColonne = (getLibeEntete()).length;
/* 2483 */     this.dataDirecte = new String[(getData()).length][nombreColonne];
/*      */ 
/*      */     
/* 2486 */     String cleCourante = null;
/* 2487 */     Champ[] champs = new Champ[nombreColonne];
/* 2488 */     Method[] getters = new Method[nombreColonne];
/* 2489 */     for (int i = 0; i < (getData()).length; i++) {
/* 2490 */       String cle = this.data[i].getClass().getName() + "|" + this.data[i].getNomTable() + "|" + this.data[i].getNomTableSelect();
/* 2491 */       if (!cle.equals(cleCourante)) {
/* 2492 */         for (int k = 0; k < nombreColonne; k++) {
/* 2493 */           champs[k] = ListeColonneTable.getChamp(this.data[i], getLibeEntete()[k]);
/* 2494 */           getters[k] = CGenUtil.getMethod(this.data[i], getLibeEntete()[k]);
/*      */         } 
/* 2496 */         cleCourante = cle;
/*      */       } 
/* 2498 */       int j = 0;
/* 2499 */       for (j = 0; j < nombreColonne; j++) {
/*      */         
/* 2501 */         Champ c = champs[j];
/* 2502 */         valeurC = (getters[j] == null) ? null : getters[j].invoke(this.data[i], new Object[0]);
/* 2503 */         if (valeurC == null && c == null) {
/* 2504 */           this.dataDirecte[i][j] = "";
/*      */         
/*      */         }
/* 2507 */         else if (valeurC != null && c == null) {
/*      */           
/* 2509 */           this.dataDirecte[i][j] = String.valueOf(valeurC);
/* 2510 */           if (valeurC instanceof Number) this.dataDirecte[i][j] = Utilitaire.formaterAr(String.valueOf(valeurC));
/*      */         
/* 2512 */         } else if (c.getTypeJava().compareToIgnoreCase("double") == 0) {
/* 2513 */           this.dataDirecte[i][j] = Utilitaire.formaterAr(String.valueOf(valeurC));
/* 2514 */         } else if (c.getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 2515 */           this.dataDirecte[i][j] = Utilitaire.formatterDaty((Date)valeurC);
/*      */         } else {
/* 2517 */           this.dataDirecte[i][j] = String.valueOf(valeurC);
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
/*      */   public String[] getLibeEntete() {
/* 2531 */     return this.libeEntete;
/*      */   }
/*      */   
/*      */   public String getXmlTag(int j) {
/* 2535 */     return Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j);
/*      */   }
/*      */   
/*      */   public static String getXmlTag(String[] libeEntete, String[] libelleAffiche, int j) {
/* 2539 */     return Utilitaire.getXmlTag(libeEntete, libelleAffiche, j);
/*      */   }
/*      */   
/*      */   public static String cleanXmlValue(String s) {
/* 2543 */     return Utilitaire.cleanXmlValue(s);
/*      */   }
/*      */   
/*      */   public void setLibeEntete(String[] libeEntete) {
/* 2547 */     this.libeEntete = libeEntete;
/*      */   }
/*      */   
/*      */   public void setData(ClassMAPTable[] data) {
/* 2551 */     this.data = data;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getData() {
/* 2558 */     return this.data;
/*      */   }
/*      */   
/*      */   public void setCssEntete(String cssEntete) {
/* 2562 */     this.cssEntete = cssEntete;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getCssEntete() {
/* 2567 */     return this.cssEntete;
/*      */   }
/*      */   
/*      */   public void setCssTableau(String cssTableau) {
/* 2571 */     this.cssTableau = cssTableau;
/*      */   }
/*      */   
/*      */   public String getCssTableau() {
/* 2575 */     return this.cssTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHtml(String html) {
/* 2582 */     this.html = html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() throws Exception {
/* 2590 */     return (getHtmlTemplate() == null) ? "<h2 class='no-data-msg' style='margin-left:0' >Aucune donn&eacute;e disponible</h2>" : getHtmlTemplate();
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
/*      */   public String getHtmlAvecOrdre() throws Exception {
/* 2605 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 2606 */       makeHtmlAvecOrdre();
/*      */     }
/* 2608 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlPDF() throws Exception {
/* 2618 */     makeHtmlPDF();
/* 2619 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlPDF(boolean recap, String v1, String v2) throws Exception {
/* 2627 */     makeHtml(recap, v1, v2);
/* 2628 */     return this.html;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/* 2632 */     this.titre = titre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTitre() {
/* 2640 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setPropEntet(int[] propEntet) {
/* 2644 */     this.propEntet = propEntet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int[] getPropEntet() {
/* 2651 */     if (this.propEntet == null) {
/* 2652 */       int[] ret = new int[(getLibeEntete()).length];
/* 2653 */       for (int i = 0; i < ret.length; i++) {
/* 2654 */         ret[i] = 100 / ret.length;
/*      */       }
/* 2656 */       return ret;
/*      */     } 
/* 2658 */     return this.propEntet;
/*      */   }
/*      */   
/*      */   public void setTailleTableau(String tailleTableau) {
/* 2662 */     this.tailleTableau = tailleTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTailleTableau() {
/* 2669 */     return this.tailleTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLibelleAffiche(String[] libelleAffiche) {
/* 2677 */     this.libelleAffiche = libelleAffiche;
/*      */   }
/*      */   
/*      */   public String[] getLibelleAffiche() {
/* 2681 */     if (getLibeEntete() == null) {
/* 2682 */       return (this.libelleAffiche == null) ? new String[0] : this.libelleAffiche;
/*      */     }
/* 2684 */     int len = (getLibeEntete()).length;
/* 2685 */     String[] result = new String[len];
/* 2686 */     Map enteteAnnotation = getLibelleEnteteAAffiche();
/* 2687 */     for (int i = 0; i < len; i++) {
/* 2688 */       String col = getLibeEntete()[i];
/* 2689 */       String lib = null;
/*      */       
/* 2691 */       if (this.libelleAffiche != null && i < this.libelleAffiche.length && this.libelleAffiche[i] != null && !this.libelleAffiche[i].trim().isEmpty()) {
/* 2692 */         lib = this.libelleAffiche[i];
/*      */       
/*      */       }
/* 2695 */       else if (getLibelle_champ() != null && col != null && getValFromMapIgnoreCase(getLibelle_champ(), col) != null) {
/* 2696 */         lib = getValFromMapIgnoreCase(getLibelle_champ(), col);
/*      */       
/*      */       }
/* 2699 */       else if (enteteAnnotation != null && col != null && getValFromMapIgnoreCase(enteteAnnotation, col) != null) {
/* 2700 */         lib = getValFromMapIgnoreCase(enteteAnnotation, col);
/*      */       }
/*      */       else {
/*      */         
/* 2704 */         lib = col;
/*      */       } 
/*      */       
/* 2707 */       if (lib != null && getUserEJB() != null) {
/* 2708 */         result[i] = getUserEJB().getTraduction(lib);
/*      */       } else {
/* 2710 */         result[i] = lib;
/*      */       } 
/*      */     } 
/* 2713 */     return result;
/*      */   }
/*      */   
/*      */   private String getValFromMapIgnoreCase(Map map, String key) {
/* 2717 */     if (map == null || key == null) return null; 
/* 2718 */     Object val = map.get(key);
/* 2719 */     if (val != null) {
/* 2720 */       String s = String.valueOf(val);
/* 2721 */       if (!s.trim().isEmpty()) return s; 
/*      */     } 
/* 2723 */     for (Object k : map.keySet()) {
/* 2724 */       if (k != null && key.equalsIgnoreCase(String.valueOf(k))) {
/* 2725 */         Object v = map.get(k);
/* 2726 */         if (v != null) {
/* 2727 */           String s = String.valueOf(v);
/* 2728 */           if (!s.trim().isEmpty()) return s; 
/*      */         } 
/*      */       } 
/*      */     } 
/* 2732 */     return null;
/*      */   }
/*      */   
/*      */   public void setDataDirecte(String[][] dataDirecte) {
/* 2736 */     this.dataDirecte = dataDirecte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[][] getDataDirecte() {
/* 2743 */     return this.dataDirecte;
/*      */   }
/*      */   
/*      */   public void setLien(String[] lien) {
/* 2747 */     this.lien = lien;
/*      */   }
/*      */   
/*      */   public String[] getLien() {
/* 2751 */     return this.lien;
/*      */   }
/*      */   
/*      */   public String[] getUrlLien() {
/* 2755 */     return this.urlLien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setUrlLien(String[] listeLien) {
/* 2762 */     this.urlLien = listeLien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColonneLien(String[] colonneLien) {
/* 2769 */     this.colonneLien = colonneLien;
/*      */   }
/*      */   
/*      */   public String[] getColonneLien() {
/* 2773 */     return this.colonneLien;
/*      */   }
/*      */   
/*      */   public void setModelePage(String modelePage) {
/* 2777 */     this.modelePage = modelePage;
/*      */   }
/*      */   
/*      */   public String getModelePage() {
/* 2781 */     return this.modelePage;
/*      */   }
/*      */   
/*      */   public void setAttLien(String[] attLien) {
/* 2785 */     this.attLien = attLien;
/*      */   }
/*      */   
/*      */   public String[] getAttLien() {
/* 2789 */     return this.attLien;
/*      */   }
/*      */   
/*      */   public void setValeurLien(String[] valeurLien) {
/* 2793 */     this.valeurLien = valeurLien;
/*      */   }
/*      */   
/*      */   public String[] getValeurLien() {
/* 2797 */     return this.valeurLien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getExpxml() {
/* 2804 */     if (this.expxml == null) {
/* 2805 */       return "";
/*      */     }
/* 2807 */     if (this.expxml.startsWith("null")) {
/* 2808 */       return this.expxml.substring(4).trim();
/*      */     }
/* 2810 */     return this.expxml;
/*      */   }
/*      */   
/*      */   public void setExpxml(String s) {
/* 2814 */     this.expxml = s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getExpcsv() {
/* 2823 */     return this.expcsv;
/*      */   }
/*      */   
/*      */   public void setExpcsv(String s) {
/* 2827 */     this.expcsv = s;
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
/*      */   public static String cleanCsv(String s) {
/* 2841 */     return Utilitaire.cleanCsv(s);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getExppdf() {
/* 2849 */     return this.exppdf;
/*      */   }
/*      */   
/*      */   public void setExppdf(String s) {
/* 2853 */     this.exppdf = s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithRadioButton() throws Exception {
/* 2860 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2863 */     String temp = "";
/* 2864 */     temp = temp + "<div class=\"col-md-12 nopadding \"><div class=\" box table-box mb-5 \" style=\"border-bottom-left-radius: 8px !important;border-bottom-right-radius: 8px !important;\"><div class=\"box-body table-responsive no-padding\">";
/*      */ 
/*      */     
/* 2867 */     temp = temp + "<div id=\"divchck\">";
/* 2868 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=" + getCssTableau() + ">";
/* 2869 */     temp = temp + "<thead>";
/* 2870 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 2871 */     int nombreLigne = 0, nombreColonne = 0;
/* 2872 */     nombreLigne = (getDataDirecte()).length;
/* 2873 */     nombreColonne = (getDataDirecte()[0]).length;
/* 2874 */     temp = temp + "<th class='contenuetable' align=center valign=top></th>"; int i;
/* 2875 */     for (i = 0; i < nombreColonne; i++) {
/* 2876 */       temp = temp + "<th class='contenuetable' width=" + getPropEntet()[i] + "% align=center valign=top>" + getLibelleAffiche()[i] + "</th>";
/*      */     }
/* 2878 */     temp = temp + "</tr>";
/* 2879 */     temp = temp + "</thead>";
/* 2880 */     temp = temp + "<tbody>";
/* 2881 */     for (i = 0; i < nombreLigne; i++) {
/* 2882 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */       
/* 2884 */       temp = temp + "<td align=center>";
/*      */       
/* 2886 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/* 2887 */         String temps = this.data[i].getValColLibelle();
/* 2888 */         if (temps != null && temps.contains("'")) {
/* 2889 */           temps = temps.replaceAll("'", "&apos;");
/*      */         }
/* 2891 */         if (temps != null && temps.contains("\"")) {
/* 2892 */           temps = temps.replaceAll("\"", " ");
/*      */         }
/* 2894 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + temps + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } else {
/*      */         
/* 2897 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } 
/* 2899 */       temp = temp + "</td>";
/*      */       
/* 2901 */       int nombreLien = 0;
/* 2902 */       for (int j = 0; j < nombreColonne; j++) {
/* 2903 */         String lien = "";
/* 2904 */         String apresLien = "";
/* 2905 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 2906 */         if (numeroColonne != -1) {
/*      */           
/* 2908 */           String colLien = getLibeEntete()[j];
/* 2909 */           String valL = getDataDirecte()[i][j];
/* 2910 */           if (getAttLien() != null) {
/* 2911 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 2913 */           if (getValeurLien() != null) {
/* 2914 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 2915 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 2917 */           nombreLien++;
/* 2918 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 2919 */           apresLien = "</a>";
/*      */         } 
/* 2921 */         String alignement = "left";
/* 2922 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 2923 */           alignement = "left";
/*      */         }
/* 2925 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 2926 */         if (testsplit.contains(",")) {
/* 2927 */           String[] testsplits = testsplit.split(",");
/* 2928 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 2929 */             alignement = "right";
/*      */           }
/*      */         } 
/* 2932 */         if (j == 1) {
/* 2933 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + ">" + getDataDirecte()[i][j] + "</td>";
/*      */         } else {
/* 2935 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 2939 */       temp = temp + "</tr>";
/*      */     } 
/* 2941 */     temp = temp + "</tbody>";
/* 2942 */     temp = temp + "</table>";
/* 2943 */     temp = temp + "</div>";
/* 2944 */     temp = temp + "</div>";
/* 2945 */     temp = temp + "</div>";
/* 2946 */     temp = temp + "</div>";
/*      */     
/* 2948 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithRadioButtonTemplate() throws Exception {
/* 2956 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 2959 */     String temp = "";
/*      */ 
/*      */     
/* 2962 */     temp = temp + "<div class=\"\">";
/* 2963 */     temp = temp + "<div class=\"row col-md-12\">";
/* 2964 */     temp = temp + "<div class=\"box box-solid\" style=\";\">";
/* 2965 */     temp = temp + "<div>";
/*      */     
/* 2967 */     temp = temp + "<div class=\"row\">";
/*      */     
/* 2969 */     temp = temp + "<div class=\"col-md-6\">";
/* 2970 */     temp = temp + "<h3 class=\"box-title cardtitle fontinter\" align=\"left\">" + getTitre() + " <span style=\"color: #686868;font-size: 18px;font-weight: 400;font-family: 'Inter', sans-serif;\"></span></h3>";
/* 2971 */     temp = temp + "</div>";
/*      */     
/* 2973 */     temp = temp + "</div>";
/*      */     
/* 2975 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 2978 */     temp = temp + "<div id=\"divchck\">";
/* 2979 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=\"table table-hover table-striped\">";
/* 2980 */     temp = temp + "<tr class=\"" + getCssEntete() + "\">";
/* 2981 */     int nombreLigne = 0, nombreColonne = 0;
/* 2982 */     nombreLigne = (getDataDirecte()).length;
/* 2983 */     nombreColonne = (getDataDirecte()[0]).length;
/* 2984 */     temp = temp + "<td valign=top class='contenuetable' style=\"background-color:" + ConstanteAffichage.couleurPrimaireTemplate + "\"></td>"; int i;
/* 2985 */     for (i = 0; i < nombreColonne; i++) {
/* 2986 */       temp = temp + "<td width=" + getPropEntet()[i] + "% valign=top class='contenuetable' style=\"background-color:" + ConstanteAffichage.couleurPrimaireTemplate + ((getLibeEntete()[i].compareToIgnoreCase("etatlib") == 0) ? ";text-align:center" : "") + "\">" + getLibelleAffiche()[i] + "</td>";
/*      */     }
/*      */     
/* 2989 */     temp = temp + "</tr>";
/* 2990 */     for (i = 0; i < nombreLigne; i++) {
/* 2991 */       temp = temp + "<tr style=\"height:45px;background-color:#ffffff\" onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */       
/* 2993 */       temp = temp + "<td style=\"vertical-align: middle;\" align=center>";
/*      */       
/* 2995 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/* 2996 */         String temps = this.data[i].getValColLibelle();
/* 2997 */         if (temps != null && temps.contains("'")) {
/* 2998 */           temps = temps.replaceAll("'", "&apos;");
/*      */         }
/* 3000 */         if (temps != null && temps.contains("\"")) {
/* 3001 */           temps = temps.replaceAll("\"", " ");
/*      */         }
/* 3003 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + temps + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } else {
/*      */         
/* 3006 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } 
/* 3008 */       temp = temp + "</td>";
/*      */       
/* 3010 */       int nombreLien = 0;
/* 3011 */       for (int j = 0; j < nombreColonne; j++) {
/* 3012 */         String lien = "";
/* 3013 */         String apresLien = "";
/* 3014 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3015 */         if (numeroColonne != -1) {
/*      */           
/* 3017 */           String colLien = getLibeEntete()[j];
/* 3018 */           String valL = getDataDirecte()[i][j];
/* 3019 */           if (getAttLien() != null) {
/* 3020 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3022 */           if (getValeurLien() != null) {
/* 3023 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3024 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3026 */           nombreLien++;
/* 3027 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 3028 */           apresLien = "</a>";
/*      */         } 
/* 3030 */         String alignement = "left";
/* 3031 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3032 */           alignement = "left";
/*      */         }
/* 3034 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3035 */         if (testsplit.contains(",")) {
/* 3036 */           String[] testsplits = testsplit.split(",");
/* 3037 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3038 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3041 */         if (j == 1) {
/* 3042 */           temp = temp + "<td class='contenuetable' style=\"vertical-align: middle;\" width=" + getPropEntet()[j] + "% align=" + alignement + ">" + getDataDirecte()[i][j] + "</td>";
/*      */         } else {
/* 3044 */           temp = temp + "<td class='contenuetable' style=\"vertical-align: middle;\" width=" + getPropEntet()[j] + "% align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3048 */       temp = temp + "</tr>";
/*      */     } 
/* 3050 */     temp = temp + "</table>";
/* 3051 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 3054 */     temp = temp + "</div>";
/* 3055 */     temp = temp + "</div>";
/* 3056 */     temp = temp + "</div>";
/*      */     
/* 3058 */     setHtml(temp);
/*      */   }
/*      */   
/*      */   public void makeHtmlWithRadioButtonNew() throws Exception {
/* 3062 */     String temp = "";
/*      */     
/* 3064 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3067 */     temp = temp + "<div class=\"result p-3 mt-3 \">";
/*      */     
/* 3069 */     String tempcsv = "";
/* 3070 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 3071 */     temp = temp + "<div class=\"export-container mb-1\"><div class=\"btn btn-export \" onclick=\"exprt()\">\n                    <i class=\"fas fa-file-export\"></i> Exporter\n                </div>";
/*      */ 
/*      */ 
/*      */     
/* 3075 */     temp = temp + "<div id='destinationDiv'></div></div>";
/*      */     
/* 3077 */     temp = temp + "<div class=\"table-result\">";
/* 3078 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-sortable \">";
/* 3079 */     temp = temp + "<thead>";
/* 3080 */     temp = temp + "<tr class=\"table-header\">";
/* 3081 */     int nombreLigne = 0, nombreColonne = 0;
/* 3082 */     nombreLigne = (getDataDirecte()).length;
/* 3083 */     temp = temp + "<th align=center></td>";
/* 3084 */     Field[] listeFields = getListeField();
/*      */     
/* 3086 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 3087 */     for (i = 0; i < nombreColonne; i++) {
/* 3088 */       String ordre = "";
/* 3089 */       String colonneOrdre = "";
/* 3090 */       String[] params = getCritereLienString().split("&");
/* 3091 */       if (params.length > 0) {
/* 3092 */         for (int j = 0; j < params.length; j++) {
/* 3093 */           if (params[j].contains("ordre"))
/* 3094 */             ordre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : ""; 
/* 3095 */           if (params[j].contains("colonne")) {
/* 3096 */             colonneOrdre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : "";
/*      */           }
/*      */         } 
/*      */       }
/* 3100 */       String alignement = "";
/*      */       
/* 3102 */       String libelle = getLibelleAffiche()[i];
/* 3103 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 3104 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 3105 */           String str = "";
/* 3106 */           if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 3107 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span> m-1</a></th>";
/*      */           }
/* 3109 */           else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 3110 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr; m-1</a></th>";
/*      */           } else {
/*      */             
/* 3113 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr; m-1</a></th>";
/*      */           } 
/* 3115 */           temp = temp + str;
/*      */         } 
/* 3117 */         String entete = "";
/* 3118 */         if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 3119 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span></a></th>";
/*      */         }
/* 3121 */         else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 3122 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr;</a></th>";
/*      */         } else {
/*      */           
/* 3125 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr;</a></th>";
/*      */         } 
/* 3127 */         temp = temp + entete;
/*      */       } else {
/* 3129 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 3130 */           temp = temp + "<th align=\"" + alignement + "\" valign=\"top\">" + libelle + " m-1</th>";
/*      */         }
/* 3132 */         temp = temp + "<th  align=\"" + alignement + "\" valign=\"top\">" + libelle + "</th>";
/*      */       } 
/*      */       
/* 3135 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 3136 */       if (i != nombreColonne - 1) {
/* 3137 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/* 3140 */     tempcsv = tempcsv + "\r\n";
/*      */     
/* 3142 */     temp = temp + "</tr>";
/* 3143 */     temp = temp + "</thead>";
/* 3144 */     temp = temp + "<tbody>\n";
/*      */     
/* 3146 */     for (i = 0; i < nombreLigne; i++) {
/*      */       
/* 3148 */       temp = temp + "<tr onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 3149 */       temp = temp + "<td align=center>";
/*      */       
/* 3151 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/* 3152 */         String temps = this.data[i].getValColLibelle();
/* 3153 */         if (temps != null && temps.contains("'")) {
/* 3154 */           temps = temps.replaceAll("'", "&apos;");
/*      */         }
/* 3156 */         if (temps != null && temps.contains("\"")) {
/* 3157 */           temps = temps.replaceAll("\"", " ");
/*      */         }
/* 3159 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + temps + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } else {
/*      */         
/* 3162 */         temp = temp + "<input type='radio' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' onMouseDown='getChoix()' id='choix' class='radio'/>";
/*      */       } 
/* 3164 */       temp = temp + "</td>";
/* 3165 */       tempxml = tempxml + "<row>";
/* 3166 */       int nombreLien = 0, j = 0, l = 0;
/* 3167 */       for (j = 0; j < nombreColonne; j++) {
/* 3168 */         String alignement = "left";
/* 3169 */         if (listeFields != null) {
/* 3170 */           for (int k = 0; k < listeFields.length; k++) {
/* 3171 */             if (listeFields[k].getName().compareToIgnoreCase(getLibeEntete()[j]) == 0) {
/* 3172 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 3173 */                 alignement = "left"; break;
/*      */               } 
/* 3175 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 3176 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 3179 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 3185 */         String lien = "";
/* 3186 */         String apresLien = "";
/* 3187 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/*      */         
/* 3189 */         if (numeroColonne != -1) {
/* 3190 */           String colLien = getLibeEntete()[j];
/* 3191 */           String valL = getDataDirecte()[i][j];
/* 3192 */           if (getAttLien() != null) {
/* 3193 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3195 */           if (getValeurLien() != null) {
/* 3196 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3197 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3199 */           nombreLien++;
/* 3200 */           String rajoutLien = "";
/* 3201 */           if (getUrlLien() != null) {
/* 3202 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 3204 */           l++;
/* 3205 */           String lienAutre = "";
/* 3206 */           if (isGroupe()) {
/* 3207 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 3208 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[i][g] + "&";
/*      */             }
/* 3210 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[i][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 3212 */             lienAutre = colLien + "=" + valL;
/*      */           } 
/*      */           
/* 3215 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/* 3216 */           apresLien = "</a>";
/*      */         } 
/* 3218 */         boolean test = false;
/* 3219 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3220 */           alignement = "left";
/*      */         }
/* 3222 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3223 */         if (testsplit.contains(",")) {
/* 3224 */           String[] testsplits = testsplit.split(",");
/* 3225 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3226 */             alignement = "right";
/*      */           }
/*      */         } 
/*      */         
/* 3230 */         if (getPourcentage() != null) {
/* 3231 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 3232 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 3233 */               test = true;
/* 3234 */               temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 3239 */         if (!test) {
/* 3240 */           if (isColumnToHide(getLibeEntete()[j])) {
/* 3241 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */           } else {
/* 3243 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" >" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " " + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 3249 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 3251 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 3252 */         if (j != nombreColonne - 1) {
/* 3253 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 3256 */       temp = temp + "</tr>";
/* 3257 */       tempcsv = tempcsv + "\r\n";
/* 3258 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/*      */     
/* 3261 */     temp = temp + "</tbody>\n</table>\n</div></div>";
/*      */ 
/*      */     
/* 3264 */     setHtml(temp);
/* 3265 */     setExpcsv(tempcsv);
/* 3266 */     setExpxml(tempxml);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithMultipleCheckbox() throws Exception {
/* 3274 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3277 */     String temp = "";
/* 3278 */     temp = temp + "<p align=center><strong><u>" + getTitre() + "</u></strong></p>";
/* 3279 */     temp = temp + "<div id=\"divchck\" class='table-responsive'>";
/* 3280 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=" + getCssTableau() + ">";
/* 3281 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 3282 */     int nombreLigne = 0, nombreColonne = 0;
/* 3283 */     nombreLigne = (getDataDirecte()).length;
/* 3284 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3285 */     temp = temp + "<td align=center valign=top></td>"; int i;
/* 3286 */     for (i = 0; i < nombreColonne; i++) {
/* 3287 */       temp = temp + "<td align=center valign=top>" + getLibelleAffiche()[i] + "</td>";
/*      */     }
/* 3289 */     temp = temp + "</tr>";
/* 3290 */     for (i = 0; i < nombreLigne; i++) {
/* 3291 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */ 
/*      */       
/* 3294 */       temp = temp + "<td align=center>";
/*      */       
/* 3296 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/*      */         
/* 3298 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } else {
/*      */         
/* 3301 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } 
/* 3303 */       temp = temp + "</td>";
/*      */       
/* 3305 */       int nombreLien = 0;
/* 3306 */       for (int j = 0; j < nombreColonne; j++) {
/* 3307 */         String lien = "";
/* 3308 */         String apresLien = "";
/* 3309 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3310 */         if (numeroColonne != -1) {
/*      */           
/* 3312 */           String colLien = getLibeEntete()[j];
/* 3313 */           String valL = getDataDirecte()[i][j];
/* 3314 */           if (getAttLien() != null) {
/* 3315 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3317 */           if (getValeurLien() != null) {
/* 3318 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3319 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3321 */           nombreLien++;
/* 3322 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 3323 */           apresLien = "</a>";
/*      */         } 
/* 3325 */         String alignement = "left";
/* 3326 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3327 */           alignement = "left";
/*      */         }
/* 3329 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3330 */         if (testsplit.contains(",")) {
/* 3331 */           String[] testsplits = testsplit.split(",");
/* 3332 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3333 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3336 */         if (j == 1) {
/* 3337 */           temp = temp + "<td align=" + alignement + ">" + getDataDirecte()[i][j] + "</td>";
/*      */         } else {
/* 3339 */           temp = temp + "<td align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3343 */       temp = temp + "</tr>";
/*      */     } 
/* 3345 */     temp = temp + "</table>";
/* 3346 */     temp = temp + "</div>";
/* 3347 */     temp = temp + "<input class=\"btn btn-success\" type=\"submit\" value=\"Valider\" />";
/* 3348 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithMultipleCheckboxTous() throws Exception {
/* 3356 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3359 */     String temp = "";
/* 3360 */     temp = temp + "<p align=center><strong><u>" + getTitre() + "</u></strong></p>";
/* 3361 */     temp = temp + "<div id=\"divchck\">";
/* 3362 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=" + getCssTableau() + ">";
/* 3363 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 3364 */     int nombreLigne = 0, nombreColonne = 0;
/* 3365 */     nombreLigne = (getDataDirecte()).length;
/* 3366 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3367 */     temp = temp + "<td align=center valign=top></td>"; int i;
/* 3368 */     for (i = 0; i < nombreColonne; i++) {
/* 3369 */       temp = temp + "<td width=" + getPropEntet()[i] + "% align=center valign=top>" + getLibelleAffiche()[i] + "</td>";
/*      */     }
/* 3371 */     temp = temp + "</tr>";
/* 3372 */     temp = temp + "<th align=center valign=top class='contenuetable'><input onclick=\"CocheToutCheckbox(this, 'choix')\" type=\"checkbox\"></th>";
/* 3373 */     for (i = 0; i < nombreLigne; i++) {
/* 3374 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */ 
/*      */       
/* 3377 */       temp = temp + "<td align=center>";
/*      */       
/* 3379 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/*      */         
/* 3381 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } else {
/*      */         
/* 3384 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } 
/* 3386 */       temp = temp + "</td>";
/*      */       
/* 3388 */       int nombreLien = 0;
/* 3389 */       for (int j = 0; j < nombreColonne; j++) {
/* 3390 */         String lien = "";
/* 3391 */         String apresLien = "";
/* 3392 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3393 */         if (numeroColonne != -1) {
/*      */           
/* 3395 */           String colLien = getLibeEntete()[j];
/* 3396 */           String valL = getDataDirecte()[i][j];
/* 3397 */           if (getAttLien() != null) {
/* 3398 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3400 */           if (getValeurLien() != null) {
/* 3401 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3402 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3404 */           nombreLien++;
/* 3405 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 3406 */           apresLien = "</a>";
/*      */         } 
/* 3408 */         String alignement = "left";
/* 3409 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3410 */           alignement = "left";
/*      */         }
/* 3412 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3413 */         if (testsplit.contains(",")) {
/* 3414 */           String[] testsplits = testsplit.split(",");
/* 3415 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3416 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3419 */         if (j == 1) {
/* 3420 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + "><input type='text' readonly=true style='border:none;text-align:center;' name='idEmp" + i + "' value='" + getDataDirecte()[i][j] + "'></td>";
/*      */         } else {
/* 3422 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3426 */       temp = temp + "</tr>";
/*      */     } 
/* 3428 */     temp = temp + "</table>";
/* 3429 */     temp = temp + "<input class=\"btn btn-success\" type=\"submit\" value=\"Valider\" />";
/* 3430 */     temp = temp + "</div>";
/* 3431 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithMultipleCheckboxRetientChoix(String[] choix) throws Exception {
/* 3440 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3443 */     String temp = "";
/* 3444 */     temp = temp + "<p align=center><strong><u>" + getTitre() + "</u></strong></p>";
/* 3445 */     temp = temp + "<div id=\"divchck\">";
/* 3446 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=" + getCssTableau() + ">";
/* 3447 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 3448 */     int nombreLigne = 0, nombreColonne = 0;
/* 3449 */     nombreLigne = (getDataDirecte()).length;
/* 3450 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3451 */     temp = temp + "<td align=center valign=top></td>"; int i;
/* 3452 */     for (i = 0; i < nombreColonne; i++) {
/* 3453 */       temp = temp + "<td width=" + getPropEntet()[i] + "% align=center valign=top>" + getLibelleAffiche()[i] + "</td>";
/*      */     }
/* 3455 */     temp = temp + "</tr>";
/*      */     
/* 3457 */     for (i = 0; i < nombreLigne; i++) {
/* 3458 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */ 
/*      */       
/* 3461 */       temp = temp + "<td align=center>";
/*      */       
/* 3463 */       int dansChoix = Utilitaire.estIlDedans(getDataDirecte()[i][0], choix);
/* 3464 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/* 3465 */         if (dansChoix != -1) {
/* 3466 */           temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox' checked/>";
/*      */         } else {
/* 3468 */           temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox'/>";
/*      */         }
/*      */       
/* 3471 */       } else if (dansChoix != -1) {
/* 3472 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox' checked/>";
/*      */       } else {
/* 3474 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } 
/*      */       
/* 3477 */       temp = temp + "</td>";
/*      */       
/* 3479 */       int nombreLien = 0;
/* 3480 */       for (int j = 0; j < nombreColonne; j++) {
/* 3481 */         String lien = "";
/* 3482 */         String apresLien = "";
/* 3483 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3484 */         if (numeroColonne != -1) {
/*      */           
/* 3486 */           String colLien = getLibeEntete()[j];
/* 3487 */           String valL = getDataDirecte()[i][j];
/* 3488 */           if (getAttLien() != null) {
/* 3489 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3491 */           if (getValeurLien() != null) {
/* 3492 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3493 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3495 */           nombreLien++;
/* 3496 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 3497 */           apresLien = "</a>";
/*      */         } 
/* 3499 */         String alignement = "left";
/* 3500 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3501 */           alignement = "left";
/*      */         }
/* 3503 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3504 */         if (testsplit.contains(",")) {
/* 3505 */           String[] testsplits = testsplit.split(",");
/* 3506 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3507 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3510 */         if (j == 1) {
/* 3511 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + "><input type='text' readonly=true style='border:none;text-align:center;' name='idEmp" + i + "' value='" + getDataDirecte()[i][j] + "'></td>";
/*      */         } else {
/* 3513 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3517 */       temp = temp + "</tr>";
/*      */     } 
/* 3519 */     temp = temp + "</table>";
/* 3520 */     temp = temp + "<input class=\"btn btn-success\" type=\"submit\" value=\"Valider\" />";
/* 3521 */     temp = temp + "</div>";
/* 3522 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithMultipleCheckboxRetientChoixTous(String[] choix) throws Exception {
/* 3531 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3534 */     String temp = "";
/* 3535 */     temp = temp + "<p align=center><strong><u>" + getTitre() + "</u></strong></p>";
/* 3536 */     temp = temp + "<div id=\"divchck\">";
/* 3537 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class=" + getCssTableau() + ">";
/* 3538 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 3539 */     int nombreLigne = 0, nombreColonne = 0;
/* 3540 */     nombreLigne = (getDataDirecte()).length;
/* 3541 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3542 */     temp = temp + "<td align=center valign=top></td>"; int i;
/* 3543 */     for (i = 0; i < nombreColonne; i++) {
/* 3544 */       temp = temp + "<td width=" + getPropEntet()[i] + "% align=center valign=top>" + getLibelleAffiche()[i] + "</td>";
/*      */     }
/* 3546 */     temp = temp + "</tr>";
/* 3547 */     temp = temp + "<th align=center valign=top class='contenuetable'><input onclick=\"CocheToutCheckbox(this, 'id')\" type=\"checkbox\"></th>";
/* 3548 */     for (i = 0; i < nombreLigne; i++) {
/* 3549 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/*      */ 
/*      */       
/* 3552 */       temp = temp + "<td align=center>";
/*      */       
/* 3554 */       int dansChoix = Utilitaire.estIlDedans(getDataDirecte()[i][0], choix);
/* 3555 */       if (this.data[i].getValColLibelle() != null && this.data[i].getValColLibelle().compareToIgnoreCase("") != 0) {
/* 3556 */         if (dansChoix != -1) {
/* 3557 */           temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox' checked/>";
/*      */         } else {
/* 3559 */           temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + this.data[i].getValColLibelle() + "' name='choix' id='choix' class='checkbox'/>";
/*      */         }
/*      */       
/* 3562 */       } else if (dansChoix != -1) {
/* 3563 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox' checked/>";
/*      */       } else {
/* 3565 */         temp = temp + "<input type='checkbox' value='" + getDataDirecte()[i][0] + ";" + getDataDirecte()[i][0] + "' name='choix' id='choix' class='checkbox'/>";
/*      */       } 
/*      */       
/* 3568 */       temp = temp + "</td>";
/*      */       
/* 3570 */       int nombreLien = 0;
/* 3571 */       for (int j = 0; j < nombreColonne; j++) {
/* 3572 */         String lien = "";
/* 3573 */         String apresLien = "";
/* 3574 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3575 */         if (numeroColonne != -1) {
/*      */           
/* 3577 */           String colLien = getLibeEntete()[j];
/* 3578 */           String valL = getDataDirecte()[i][j];
/* 3579 */           if (getAttLien() != null) {
/* 3580 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3582 */           if (getValeurLien() != null) {
/* 3583 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3584 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3586 */           nombreLien++;
/* 3587 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 3588 */           apresLien = "</a>";
/*      */         } 
/* 3590 */         String alignement = "left";
/* 3591 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3592 */           alignement = "left";
/*      */         }
/* 3594 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3595 */         if (testsplit.contains(",")) {
/* 3596 */           String[] testsplits = testsplit.split(",");
/* 3597 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3598 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3601 */         if (j == 1) {
/* 3602 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + "><input type='text' readonly=true style='border:none;text-align:center;' name='idEmp" + i + "' value='" + getDataDirecte()[i][j] + "'></td>";
/*      */         } else {
/* 3604 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + ">" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3608 */       temp = temp + "</tr>";
/*      */     } 
/* 3610 */     temp = temp + "</table>";
/* 3611 */     temp = temp + "<input class=\"btn btn-success\" type=\"submit\" value=\"Valider\" />";
/* 3612 */     temp = temp + "</div>";
/* 3613 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithRadioButton() throws Exception {
/* 3621 */     makeHtmlWithRadioButton();
/* 3622 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithRadioButtonTemplate() throws Exception {
/* 3631 */     makeHtmlWithRadioButtonTemplate();
/* 3632 */     return this.html;
/*      */   }
/*      */   
/*      */   public String getHtmlWithRadioButtonNew() throws Exception {
/* 3636 */     makeHtmlWithRadioButtonNew();
/* 3637 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithMultipleCheckbox() throws Exception {
/* 3647 */     makeHtmlWithMultipleCheckbox();
/* 3648 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithMultipleCheckboxRetientChoix(String choix) throws Exception {
/* 3658 */     if (choix != null && choix.compareTo("") != 0) {
/* 3659 */       String[] listeChoix = choix.split(";");
/* 3660 */       makeHtmlWithMultipleCheckboxRetientChoix(listeChoix);
/*      */     } else {
/* 3662 */       makeHtmlWithMultipleCheckbox();
/*      */     } 
/* 3664 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithMultipleCheckboxRetientChoixTous(String choix) throws Exception {
/* 3674 */     if (choix != null && choix.compareTo("") != 0) {
/* 3675 */       String[] listeChoix = choix.split(";");
/* 3676 */       makeHtmlWithMultipleCheckboxRetientChoixTous(listeChoix);
/*      */     } else {
/*      */       
/* 3679 */       makeHtmlWithMultipleCheckboxTous();
/*      */     } 
/* 3681 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPourc(double[][] pourc) {
/* 3689 */     this.pourc = pourc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double[][] getPourc() {
/* 3696 */     return this.pourc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPourcentage(String[] pourcentage) {
/* 3703 */     this.pourcentage = pourcentage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getPourcentage() {
/* 3712 */     return this.pourcentage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithCheckbox() throws Exception {
/* 3719 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 3720 */       setExpxml("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n");
/*      */       return;
/*      */     } 
/* 3723 */     String temp = "";
/* 3724 */     String tempcsv = "";
/* 3725 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 3726 */     boolean dataTableApjActive = (isDataTableApjEnabled() && !getIsRecap());
/* 3727 */     temp = temp + "<div class='col-md-12 nopadding'" + (dataTableApjActive ? " data-apj-filter-root" : "") + ">";
/* 3728 */     temp = temp + "<div class='box table-box' >";
/* 3729 */     temp = temp + "<div class='box-body table-responsive no-padding'>";
/* 3730 */     temp = temp + "<div class='scroll-table-container' id=\"selectnonee\">";
/* 3731 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class='table table-hover table-striped' style='font-size: 14px;'" + (!getIsRecap() ? "id='table-apj'" : "") + (dataTableApjActive ? " data-apj-filter-table" : "") + ">";
/* 3732 */     temp = temp + "<thead>";
/* 3733 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 3734 */     int nombreLigne = 0, nombreColonne = 0;
/* 3735 */     nombreLigne = (getDataDirecte()).length;
/* 3736 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3737 */     temp = temp + "<th align=center valign=top class='contenuetable'><input onclick=\"CocheToutCheckbox(this, 'ids')\" type=\"checkbox\"></th>";
/* 3738 */     String filterColumnAttribute = dataTableApjActive ? " data-apj-filter-column" : "";
/* 3739 */     for (int i = 0; i < nombreColonne; i++) {
/*      */       
/* 3741 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 3742 */         temp = temp + "<th" + filterColumnAttribute + " width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + ">" + getLibelleAffiche()[i] + "</a></th>";
/*      */       } else {
/* 3744 */         temp = temp + "<th" + filterColumnAttribute + " width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getLibelleAffiche()[i] + "</th>";
/*      */       } 
/*      */       
/* 3747 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 3748 */       if (i != nombreColonne - 1) {
/* 3749 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/*      */     
/* 3753 */     temp = temp + "</tr>";
/* 3754 */     tempcsv = tempcsv + "\r\n";
/* 3755 */     tempxml = tempxml + "\r\n";
/* 3756 */     temp = temp + "</thead>";
/* 3757 */     temp = temp + makeHtmlWithCheckboxSansEntete();
/* 3758 */     tempxml = tempxml + "</tableau>\r\n";
/* 3759 */     temp = temp + "</table>";
/* 3760 */     temp = temp + "</div>";
/* 3761 */     temp = temp + "</div>";
/* 3762 */     temp = temp + "<div class='box-footer'>";
/* 3763 */     if (isAfficheBouttondevalider()) {
/* 3764 */       temp = temp + "<input id='acte' type='hidden' name='acte' value='update'/> ";
/* 3765 */       temp = temp + "<button type='button' name='Submit2' class='btn btn-apj-secondary pull-left' style='margin-left: 25px;' onClick=\"document.getElementById('acte').value='detacher'; document.getElementById('formmultiple').submit();\">D&eacute;tacher</button> ";
/* 3766 */       temp = temp + "<button type='button' name='Submit2' class='btn btn-apj-secondary pull-left' style='margin-left: 25px;' onClick=\"document.getElementById('acte').value='valider'; document.getElementById('formmultiple').submit();\">Viser</button> ";
/*      */     } else {
/* 3768 */       if (getNameBoutton2().compareTo("") != 0) {
/* 3769 */         temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 8px;' onClick=\"acte.value='" + getNameActe2() + "'\">" + getNameBoutton2() + "</button> ";
/*      */       }
/* 3771 */       if (isValdierMultiple() && getNameActe().equalsIgnoreCase("attacher")) temp = temp + "<button type='submit' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 8px;' onClick=\"acte.value='validerMultiple'\">" + getNameBoutton() + "</button> "; 
/* 3772 */       if (isValdierMultiple() && !getNameActe().equalsIgnoreCase("attacher")) temp = temp + "<button type='submit' name='Submit2' class='btn btn-secondary pull-right' style='margin-right: 8px;' onClick=\"acte.value='" + getNameActe() + "'\">" + getNameBoutton() + "</button> ";
/*      */     
/*      */     } 
/*      */     
/* 3776 */     if (getBoutons() != null) {
/* 3777 */       String[] boutons = getBoutons();
/* 3778 */       String[] boutonsActe = getBoutonsActe();
/* 3779 */       String[] boutonsClass = getBoutonsClass();
/* 3780 */       for (int j = 0; j < boutons.length; j++) {
/* 3781 */         String name = (boutons[j] != null) ? boutons[j] : "";
/* 3782 */         String acte = "";
/* 3783 */         String classBtn = "btn btn-secondary pull-right";
/* 3784 */         if (boutonsActe != null && j < boutonsActe.length && boutonsActe[j] != null) {
/* 3785 */           acte = boutonsActe[j];
/*      */         }
/* 3787 */         if (boutonsClass != null && j < boutonsClass.length && boutonsClass[j] != null) {
/* 3788 */           classBtn = boutonsClass[j];
/*      */         }
/* 3790 */         temp = temp + "<button type='submit' name='Submit2' class='" + classBtn + "' style='margin-right: 8px;' onClick=\"acte.value='" + acte + "'\">" + name + "</button> ";
/*      */       } 
/*      */     } 
/*      */     
/* 3794 */     temp = temp + "</div>";
/* 3795 */     temp = temp + "</div>";
/* 3796 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 3799 */     if (dataTableApjActive) {
/* 3800 */       temp = temp + getHtmlDataTableApj();
/* 3801 */       temp = temp + getJsDataTableApj();
/*      */     } 
/* 3803 */     temp = temp + "<div class='col-xs-12'>";
/*      */     
/* 3805 */     temp = temp + "</div>";
/*      */     
/* 3807 */     setHtml(temp);
/* 3808 */     setExpcsv(tempcsv);
/*      */     
/* 3810 */     String contenuXml = Utilitaire.champNull(getExpxml());
/* 3811 */     if (contenuXml.contains("<row>")) {
/* 3812 */       if (!contenuXml.contains("<?xml")) {
/* 3813 */         setExpxml("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>\r\n" + contenuXml + "</tableau>\r\n");
/*      */       } else {
/* 3815 */         if (!contenuXml.contains("</tableau>")) {
/* 3816 */           contenuXml = contenuXml + "</tableau>\r\n";
/*      */         }
/* 3818 */         setExpxml(contenuXml);
/*      */       } 
/*      */     } else {
/* 3821 */       setExpxml(tempxml);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlWithCheckboxSansEntete() throws Exception {
/* 3832 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/* 3833 */       return "";
/*      */     }
/* 3835 */     String temp = "";
/* 3836 */     String tempcsv = "";
/* 3837 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/*      */     
/* 3839 */     int nombreLigne = 0, nombreColonne = 0;
/* 3840 */     nombreLigne = (getDataDirecte()).length;
/*      */     
/* 3842 */     Field[] listeFields = getListeField();
/*      */     
/* 3844 */     nombreColonne = (getDataDirecte()[0]).length;
/* 3845 */     temp = temp + "<tbody>";
/* 3846 */     String objectId = "";
/* 3847 */     for (int i = 0; i < nombreLigne; i++) {
/* 3848 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/* 3849 */       tempxml = tempxml + "<row>\r\n";
/* 3850 */       int nombreLien = 0, j = 0, l = 0;
/* 3851 */       temp = temp + "<td align=center><input type='checkbox' value='" + getDataDirecte()[i][0] + "' name='ids' id='checkbox" + i + "'/></td>";
/* 3852 */       for (j = 0; j < nombreColonne; j++) {
/* 3853 */         String lien = "";
/* 3854 */         if (getLienFille() != null && j == 0)
/*      */         {
/* 3856 */           lien = "<button type='button' class='toggle-button line-661' onclick='toggleRow(this)' id='" + getLienFille() + "' >+</button>";
/*      */         }
/* 3858 */         String apresLien = "";
/* 3859 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 3860 */         if (numeroColonne != -1) {
/* 3861 */           String colLien = getLibeEntete()[j];
/* 3862 */           String valL = getDataDirecte()[i][j];
/* 3863 */           if (getAttLien() != null) {
/* 3864 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 3866 */           if (getValeurLien() != null) {
/* 3867 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 3868 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 3870 */           nombreLien++;
/* 3871 */           String rajoutLien = "";
/* 3872 */           if (getUrlLien() != null) {
/* 3873 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 3875 */           l++;
/* 3876 */           String lienAutre = "";
/* 3877 */           if (isGroupe()) {
/* 3878 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 3879 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[i][g] + "&";
/*      */             }
/* 3881 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[i][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 3883 */             lienAutre = colLien + "=" + valL;
/* 3884 */             objectId = valL;
/*      */           } 
/*      */ 
/*      */           
/* 3888 */           if (!this.isModalOnClick) { lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>"; }
/*      */           else
/* 3890 */           { String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 3891 */             String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 3892 */             lien = lien + "<a href='#'  onclick=ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')>"; }
/*      */           
/* 3894 */           if (this.isModalOnClick && getColonneModal() != null && (getColonneModal()).length > 0) {
/* 3895 */             for (int k = 0; k < (getColonneModal()).length; k++) {
/* 3896 */               if (!getColonneModal()[k].equalsIgnoreCase(getLibeEntete()[j])) {
/* 3897 */                 lien = lien + "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/*      */               }
/*      */               else {
/*      */                 
/* 3901 */                 String rep = "";
/* 3902 */                 if (!isGroupe()) rep = lienAutre.split("=")[0]; 
/* 3903 */                 String lienLeger = getLien()[numeroColonne].replace("module.jsp", "moduleLeger.jsp");
/* 3904 */                 String lienModal = lienLeger + "&" + lienAutre + rajoutLien;
/* 3905 */                 lien = lien + "<a href='#'  onclick=ouvrirModal(event,'" + lienModal + "&ismodal=true','modalContent')>";
/*      */               } 
/*      */             } 
/*      */           }
/*      */           
/* 3910 */           apresLien = "</a>";
/*      */         } 
/*      */ 
/*      */         
/* 3914 */         String alignement = "left";
/* 3915 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 3916 */           alignement = "left";
/*      */         }
/* 3918 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 3919 */         if (testsplit.contains(",")) {
/* 3920 */           String[] testsplits = testsplit.split(",");
/* 3921 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 3922 */             alignement = "right";
/*      */           }
/*      */         } 
/* 3925 */         if (getLibeEntete()[j].compareToIgnoreCase("image") == 0) {
/* 3926 */           temp = temp + "<td class='contenuetable' width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" ><img src=\"/dossier/async/" + Utilitaire.champNull(getDataDirecte()[i][j]) + "\" style=\"width:" + getTailleImage() + "%;\"> </td>";
/*      */         } else {
/* 3928 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + " " + ((getLienFille() != null && j == 0) ? "style=\"display:flex;align-items:baseline;gap:4px;\"" : "") + ">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + apresLien + " </td>";
/*      */         } 
/*      */ 
/*      */         
/* 3932 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 3934 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 3935 */         if (j != nombreColonne - 1) {
/* 3936 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/*      */       
/* 3940 */       if (hasLienClicDroite()) {
/* 3941 */         ClassMAPTable objCurrent = (getData() != null && i < (getData()).length) ? getData()[i] : null;
/* 3942 */         String actionLinksHtml = makeHtmlLienClicDroite(objCurrent, objectId);
/* 3943 */         if (!actionLinksHtml.isEmpty()) {
/* 3944 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\">\n    <button type=\"button\" class=\"more_info\" id=\"ellipsis1\" style=\"border: none; background: none;\">\n       <i class=\"material-symbols-rounded\" >more_vert</i>\n    </button>    <div id=\"more_action1\" class=\"mode_action\" style=\"display: none;\">\n" + actionLinksHtml + "    </div>\n</td>";
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 3954 */           temp = temp + "<td style=\"padding: 4px 15px;position: relative;\"></td>";
/*      */         } 
/*      */       } 
/*      */       
/* 3958 */       temp = temp + "</tr>";
/*      */       
/* 3960 */       if (getLienFille() != null)
/*      */       {
/* 3962 */         temp = temp + "<tr class='collapse' data-apj-filter-detail-row><td class='collapse-container' colspan=12><div id=" + getDataDirecte()[i][0] + "></td>\n            </tr>";
/*      */       }
/*      */ 
/*      */       
/* 3966 */       tempcsv = tempcsv + "\r\n";
/* 3967 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 3969 */     temp = temp + "<input type=\"hidden\" name=\"id\" value=\"" + getIds() + "\">";
/* 3970 */     temp = temp + "</tbody>";
/* 3971 */     tempxml = tempxml + "</tableau>\r\n";
/*      */     
/* 3973 */     setExpcsv(getExpcsv() + tempcsv);
/*      */     
/* 3975 */     setExpxml(tempxml);
/* 3976 */     return temp;
/*      */   }
/*      */   
/*      */   public void makeHtmlWithCheckboxNew() throws Exception {
/* 3980 */     String temp = "";
/*      */     
/* 3982 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 3985 */     temp = temp + "<div class=\"result p-3 mt-3 \">";
/*      */     
/* 3987 */     String tempcsv = "";
/* 3988 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 3989 */     temp = temp + "<div class=\"export-container mb-1\"><div class=\"btn btn-export \" onclick=\"exprt()\">\n                    <i class=\"fas fa-file-export\"></i> Exporter\n                </div>";
/*      */ 
/*      */ 
/*      */     
/* 3993 */     temp = temp + "<div id='destinationDiv'></div></div>";
/*      */     
/* 3995 */     temp = temp + "<div class=\"table-result\">";
/* 3996 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-sortable \">";
/* 3997 */     temp = temp + "<thead>";
/* 3998 */     temp = temp + "<tr class=\"table-header\">";
/* 3999 */     int nombreLigne = 0, nombreColonne = 0;
/* 4000 */     nombreLigne = (getDataDirecte()).length;
/* 4001 */     temp = temp + "<th align=center valign=top><input onclick=\"CocheToutCheckbox(this, 'id')\" type=\"checkbox\"></th>";
/* 4002 */     Field[] listeFields = getListeField();
/*      */     
/* 4004 */     nombreColonne = (getDataDirecte()[0]).length; int i;
/* 4005 */     for (i = 0; i < nombreColonne; i++) {
/* 4006 */       String ordre = "";
/* 4007 */       String colonneOrdre = "";
/* 4008 */       String[] params = getCritereLienString().split("&");
/* 4009 */       if (params.length > 0) {
/* 4010 */         for (int j = 0; j < params.length; j++) {
/*      */           
/* 4012 */           if (params[j].contains("ordre"))
/* 4013 */             ordre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : ""; 
/* 4014 */           if (params[j].contains("colonne")) {
/* 4015 */             colonneOrdre = ((params[j].split("=")).length > 1) ? params[j].split("=")[1] : "";
/*      */           }
/*      */         } 
/*      */       }
/* 4019 */       String alignement = "";
/*      */       
/* 4021 */       String libelle = getLibelleAffiche()[i];
/* 4022 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 4023 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 4024 */           String str = "";
/* 4025 */           if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 4026 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span> m-1</a></th>";
/*      */           }
/* 4028 */           else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 4029 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr; m-1</a></th>";
/*      */           } else {
/*      */             
/* 4032 */             str = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr; m-1</a></th>";
/*      */           } 
/* 4034 */           temp = temp + str;
/*      */         } 
/* 4036 */         String entete = "";
/* 4037 */         if (ordre.compareToIgnoreCase("asc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 4038 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;<span class=\"fleche-asc-desc\">&uarr;</span></a></th>";
/*      */         }
/* 4040 */         else if (ordre.compareToIgnoreCase("desc") == 0 && colonneOrdre.compareToIgnoreCase(getLibeEntete()[i]) == 0) {
/* 4041 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "<span class=\"fleche-asc-desc\">&darr;</span>&uarr;</a></th>";
/*      */         } else {
/*      */           
/* 4044 */           entete = "<th  align=\"" + alignement + "\" valign=\"top\">" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + " >" + libelle + "&darr;&uarr;</a></th>";
/*      */         } 
/* 4046 */         temp = temp + entete;
/*      */       } else {
/* 4048 */         if (getColGroupe() != null && getColGroupe().contains(getLibeEntete()[i])) {
/* 4049 */           temp = temp + "<th align=\"" + alignement + "\" valign=\"top\">" + libelle + " m-1</th>";
/*      */         }
/* 4051 */         temp = temp + "<th  align=\"" + alignement + "\" valign=\"top\">" + libelle + "</th>";
/*      */       } 
/*      */       
/* 4054 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 4055 */       if (i != nombreColonne - 1) {
/* 4056 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/* 4059 */     tempcsv = tempcsv + "\r\n";
/* 4060 */     temp = temp + "</tr>";
/* 4061 */     temp = temp + "</thead>";
/* 4062 */     temp = temp + "<tbody>\n";
/*      */     
/* 4064 */     for (i = 0; i < nombreLigne; i++) {
/*      */       
/* 4066 */       temp = temp + "<tr onmouseover=\"this.style.backgroundColor='#EAEAEA'\" onmouseout=\"this.style.backgroundColor=''\">";
/* 4067 */       temp = temp + "<td align=center><input type='checkbox' value='" + getDataDirecte()[i][0] + "' name='id' id='checkbox" + i + "'/></td>";
/* 4068 */       tempxml = tempxml + "<row>";
/* 4069 */       int nombreLien = 0, j = 0, l = 0;
/* 4070 */       for (j = 0; j < nombreColonne; j++) {
/* 4071 */         String alignement = "left";
/* 4072 */         if (listeFields != null) {
/* 4073 */           for (int k = 0; k < listeFields.length; k++) {
/* 4074 */             if (listeFields[k].getName().compareToIgnoreCase(getLibeEntete()[j]) == 0) {
/* 4075 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("String") == 0) {
/* 4076 */                 alignement = "left"; break;
/*      */               } 
/* 4078 */               if (listeFields[k].getType().getSimpleName().compareToIgnoreCase("Double") == 0) {
/* 4079 */                 alignement = "right";
/*      */                 break;
/*      */               } 
/* 4082 */               alignement = "center";
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 4088 */         String lien = "";
/* 4089 */         String apresLien = "";
/* 4090 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/*      */         
/* 4092 */         if (numeroColonne != -1) {
/* 4093 */           String colLien = getLibeEntete()[j];
/* 4094 */           String valL = getDataDirecte()[i][j];
/* 4095 */           if (getAttLien() != null) {
/* 4096 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 4098 */           if (getValeurLien() != null) {
/* 4099 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 4100 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 4102 */           nombreLien++;
/* 4103 */           String rajoutLien = "";
/* 4104 */           if (getUrlLien() != null) {
/* 4105 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 4107 */           l++;
/* 4108 */           String lienAutre = "";
/* 4109 */           if (isGroupe()) {
/* 4110 */             for (int g = 0; g < (getLibeEntete()).length - 1; g++) {
/* 4111 */               lienAutre = lienAutre + getLibeEntete()[g] + "=" + getDataDirecte()[i][g] + "&";
/*      */             }
/* 4113 */             lienAutre = lienAutre + getLibeEntete()[(getLibeEntete()).length - 1] + "=" + getDataDirecte()[i][(getLibeEntete()).length - 1] + "&" + getLienFormulaire();
/*      */           } else {
/* 4115 */             lienAutre = colLien + "=" + valL;
/*      */           } 
/*      */           
/* 4118 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + lienAutre + rajoutLien + "'>";
/* 4119 */           apresLien = "</a>";
/*      */         } 
/* 4121 */         boolean test = false;
/* 4122 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 4123 */           alignement = "left";
/*      */         }
/* 4125 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 4126 */         if (testsplit.contains(",")) {
/* 4127 */           String[] testsplits = testsplit.split(",");
/* 4128 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 4129 */             alignement = "right";
/*      */           }
/*      */         } 
/*      */         
/* 4133 */         if (getPourcentage() != null) {
/* 4134 */           for (int element = 0; element < (getPourcentage()).length; element++) {
/* 4135 */             if (this.libeEntete[j].equals(getPourcentage()[element])) {
/* 4136 */               test = true;
/* 4137 */               temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\">" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " (" + Utilitaire.formaterAr(getPourc()[element][i]) + " %)" + apresLien + " </td>";
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         }
/* 4142 */         if (!test) {
/* 4143 */           if (isColumnToHide(getLibeEntete()[j])) {
/* 4144 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align='center' >" + lien + "- " + apresLien + " </td>";
/*      */           } else {
/* 4146 */             temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + alignement + "\" >" + lien + Utilitaire.champNull(getDataDirecte()[i][j]) + " " + apresLien + " </td>";
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 4152 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 4154 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 4155 */         if (j != nombreColonne - 1) {
/* 4156 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 4159 */       temp = temp + "</tr>";
/* 4160 */       tempcsv = tempcsv + "\r\n";
/* 4161 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/*      */ 
/*      */     
/* 4165 */     temp = temp + "</tbody>\n</table>\n";
/*      */ 
/*      */     
/* 4168 */     if (isAfficheBouttondevalider()) {
/* 4169 */       temp = temp + "<input id='acte' type='hidden' name='acte' value='update'/> ";
/* 4170 */       temp = temp + "<button type='button' name='Submit2' class='btn btn-success pull-left' style='margin-left: 25px;' onClick=\"document.getElementById('acte').value='detacher'; document.getElementById('formmultiple').submit();\">D&eacute;tacher</button> ";
/* 4171 */       temp = temp + "<button type='button' name='Submit2' class='btn btn-success pull-left' style='margin-left: 25px;' onClick=\"document.getElementById('acte').value='valider'; document.getElementById('formmultiple').submit();\">Viser</button> ";
/*      */     } else {
/* 4173 */       if (getNameBoutton2().compareTo("") != 0) {
/* 4174 */         temp = temp + "<button type='submit' name='Submit2' class='btn btn-danger pull-right' style='margin-right: 25px;' onClick=\"acte.value='" + getNameActe2() + "'\">" + getNameBoutton2() + "</button> ";
/*      */       }
/* 4176 */       temp = temp + "<button type='submit' name='Submit2' class='btn btn-success pull-right' style='margin-right: 25px;' onClick=\"acte.value='" + getNameActe() + "'\">" + getNameBoutton() + "</button> ";
/*      */     } 
/*      */     
/* 4179 */     temp = temp + "</div></div>";
/* 4180 */     setHtml(temp);
/* 4181 */     setExpcsv(tempcsv);
/* 4182 */     setExpxml(tempxml);
/*      */   }
/*      */   
/*      */   public void makeHtmlCorrection() throws Exception {
/* 4186 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 4189 */     String temp = "";
/* 4190 */     String tempcsv = "";
/* 4191 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 4192 */     temp = temp + "<div class='row'>";
/* 4193 */     temp = temp + "<div class='row col-md-12'>";
/* 4194 */     temp = temp + "<div class='box box-warning'>";
/* 4195 */     temp = temp + "<div class='box-header'>";
/* 4196 */     temp = temp + "<h3 class='box-title' align=center>" + getTitre() + "</h3>";
/* 4197 */     temp = temp + "</div>";
/* 4198 */     temp = temp + "<div class='box-body table-responsive no-padding'>";
/* 4199 */     temp = temp + "<div id=\"selectnonee\">";
/* 4200 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class='table table-hover table-striped'>";
/* 4201 */     temp = temp + "<thead>";
/* 4202 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 4203 */     int nombreLigne = 0, nombreColonne = 0;
/* 4204 */     nombreLigne = (getDataDirecte()).length;
/* 4205 */     nombreColonne = (getDataDirecte()[0]).length;
/* 4206 */     temp = temp + "<th align=center valign=top class='contenuetable'></th>"; int i;
/* 4207 */     for (i = 0; i < nombreColonne; i++) {
/*      */       
/* 4209 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 4210 */         temp = temp + "<th width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + ">" + getLibelleAffiche()[i] + "</a></th>";
/*      */       } else {
/* 4212 */         temp = temp + "<th width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getLibelleAffiche()[i] + "</th>";
/*      */       } 
/*      */       
/* 4215 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 4216 */       if (i != nombreColonne - 1) {
/* 4217 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/*      */     
/* 4221 */     temp = temp + "</tr>";
/* 4222 */     tempcsv = tempcsv + "\r\n";
/* 4223 */     tempxml = tempxml + "\r\n";
/* 4224 */     temp = temp + "</thead>";
/* 4225 */     temp = temp + "<tbody>";
/* 4226 */     for (i = 0; i < nombreLigne; i++) {
/* 4227 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/* 4228 */       tempxml = tempxml + "<row>\r\n";
/* 4229 */       int nombreLien = 0, j = 0;
/* 4230 */       temp = temp + "<td align=center><input type='checkbox' value='" + getDataDirecte()[i][0] + "' name='id' id='checkbox" + i + "'/></td>";
/* 4231 */       for (j = 0; j < nombreColonne; j++) {
/* 4232 */         String lien = "";
/* 4233 */         String apresLien = "";
/* 4234 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 4235 */         if (numeroColonne != -1) {
/* 4236 */           String colLien = getLibeEntete()[j];
/* 4237 */           String valL = getDataDirecte()[i][j];
/* 4238 */           if (getAttLien() != null) {
/* 4239 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 4241 */           if (getValeurLien() != null) {
/* 4242 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 4243 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 4245 */           nombreLien++;
/* 4246 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + "'>";
/* 4247 */           apresLien = "</a>";
/*      */         } 
/*      */ 
/*      */         
/* 4251 */         String alignement = "left";
/* 4252 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 4253 */           alignement = "left";
/*      */         }
/* 4255 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 4256 */         if (testsplit.contains(",")) {
/* 4257 */           String[] testsplits = testsplit.split(",");
/* 4258 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) {
/* 4259 */             alignement = "right";
/*      */           }
/*      */         } 
/* 4262 */         temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + " >" + lien + getDataDirecte()[i][j] + apresLien + " </td>";
/*      */ 
/*      */ 
/*      */         
/* 4266 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 4268 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 4269 */         if (j != nombreColonne - 1) {
/* 4270 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 4273 */       temp = temp + "</tr>";
/* 4274 */       tempcsv = tempcsv + "\r\n";
/* 4275 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 4277 */     temp = temp + "<input type=\"hidden\" name=\"id\" value=\"" + getIds() + "\">";
/* 4278 */     temp = temp + "</tbody>";
/* 4279 */     tempxml = tempxml + "</tableau>\r\n";
/* 4280 */     temp = temp + "</table>";
/* 4281 */     temp = temp + "</div>";
/* 4282 */     temp = temp + "</div>";
/* 4283 */     temp = temp + "<div class='box-footer'>";
/* 4284 */     temp = temp + "<input type='hidden' name='acte' value='update'/> ";
/* 4285 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-success pull-right' style='margin-left: 25px;' onClick=\"acte.value='corriger'\">Corriger</button> ";
/*      */     
/* 4287 */     temp = temp + "</div>";
/* 4288 */     temp = temp + "</div>";
/* 4289 */     temp = temp + "</div>";
/* 4290 */     temp = temp + "</div>";
/* 4291 */     temp = temp + "<div class='col-xs-12'>";
/*      */     
/* 4293 */     temp = temp + "</div>";
/* 4294 */     setHtml(temp);
/* 4295 */     setExpcsv(tempcsv);
/* 4296 */     setExpxml(tempxml);
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlWithCheckbox() throws Exception {
/* 4301 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 4302 */       makeHtmlWithCheckbox();
/*      */     }
/* 4304 */     return appendApjSplitActivation(this.html);
/*      */   }
/*      */   
/*      */   public String getHtmlWithCheckboxNew() throws Exception {
/* 4308 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 4309 */       makeHtmlWithCheckboxNew();
/*      */     }
/* 4311 */     return this.html;
/*      */   }
/*      */   
/*      */   public String getHtmlCorrection() throws Exception {
/* 4315 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 4316 */       makeHtmlCorrection();
/*      */     }
/* 4318 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithCheckboxSelected() throws Exception {
/* 4328 */     setAfficheBouttondevalider(true);
/* 4329 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 4330 */       makeHtmlWithCheckbox();
/*      */     }
/* 4332 */     return this.html;
/*      */   }
/*      */   
/*      */   public void setIds(String ids) {
/* 4336 */     this.ids = ids;
/*      */   }
/*      */   
/*      */   public String getIds() {
/* 4340 */     return this.ids;
/*      */   }
/*      */   
/*      */   private String getNameBoutton() {
/* 4344 */     return this.nameBoutton;
/*      */   }
/*      */   
/*      */   private String getNameActe() {
/* 4348 */     return this.nameActe;
/*      */   }
/*      */   
/*      */   public Map getLibelleEnteteAAffiche() {
/* 4352 */     construireLibelleEnteteAnnotation();
/* 4353 */     return this.libelleEnteteAAffiche;
/*      */   }
/*      */   
/*      */   public void setLibelleEnteteAAffiche(Map libelleEnteteAAffiche) {
/* 4357 */     this.libelleEnteteAAffiche = libelleEnteteAAffiche;
/* 4358 */     this.libelleEnteteAAfficheAnnotationFait = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void construireLibelleEnteteAnnotation() {
/* 4368 */     if (this.libelleEnteteAAfficheAnnotationFait) {
/*      */       return;
/*      */     }
/* 4371 */     this.libelleEnteteAAfficheAnnotationFait = true;
/*      */     try {
/* 4373 */       if (getLibeEntete() == null) {
/*      */         return;
/*      */       }
/* 4376 */       if (this.libelleEnteteAAffiche == null) {
/* 4377 */         this.libelleEnteteAAffiche = new HashMap<>();
/*      */       }
/* 4379 */       ClassMAPTable modele = (getData() != null && (getData()).length > 0) ? getData()[0] : null;
/* 4380 */       Field[] listF = getListeField();
/* 4381 */       if (modele == null && listF != null && listF.length > 0) {
/*      */         try {
/* 4383 */           modele = (ClassMAPTable)listF[0].getDeclaringClass().newInstance();
/* 4384 */         } catch (Exception e) {
/* 4385 */           modele = null;
/*      */         } 
/*      */       }
/* 4388 */       if (modele == null && getData() != null && getData().getClass().getComponentType() != null && ClassMAPTable.class.isAssignableFrom(getData().getClass().getComponentType())) {
/*      */         try {
/* 4390 */           Class<?> compClass = getData().getClass().getComponentType();
/* 4391 */           if (!Modifier.isAbstract(compClass.getModifiers())) {
/* 4392 */             modele = (ClassMAPTable)compClass.newInstance();
/*      */           }
/* 4394 */         } catch (Exception e) {
/* 4395 */           modele = null;
/*      */         } 
/*      */       }
/* 4398 */       if (modele == null && (listF == null || listF.length == 0) && (getData() == null || getData().getClass().getComponentType() == null)) {
/*      */         return;
/*      */       }
/*      */       
/* 4402 */       for (int i = 0; i < (getLibeEntete()).length; i++) {
/* 4403 */         String col = getLibeEntete()[i];
/* 4404 */         if (col != null && getValFromMapIgnoreCase(this.libelleEnteteAAffiche, col) == null) {
/*      */ 
/*      */           
/* 4407 */           Field f = null;
/* 4408 */           if (modele != null) {
/*      */             try {
/* 4410 */               f = CGenUtil.getField(modele, col);
/* 4411 */             } catch (Exception e) {
/* 4412 */               f = null;
/*      */             } 
/*      */           }
/* 4415 */           if (f == null && listF != null) {
/* 4416 */             for (int j = 0; j < listF.length; j++) {
/* 4417 */               if (listF[j] != null && listF[j].getName().equalsIgnoreCase(col)) {
/* 4418 */                 f = listF[j];
/*      */                 break;
/*      */               } 
/*      */             } 
/*      */           }
/* 4423 */           if (f == null && getData() != null && getData().getClass().getComponentType() != null) {
/*      */             try {
/* 4425 */               Class<?> c = getData().getClass().getComponentType();
/* 4426 */               while (c != null && c != Object.class) {
/* 4427 */                 for (Field field : c.getDeclaredFields()) {
/* 4428 */                   if (field.getName().equalsIgnoreCase(col)) {
/* 4429 */                     f = field;
/*      */                     break;
/*      */                   } 
/*      */                 } 
/* 4433 */                 if (f != null)
/* 4434 */                   break;  c = c.getSuperclass();
/*      */               } 
/* 4436 */             } catch (Exception exception) {}
/*      */           }
/*      */           
/* 4439 */           if (f != null) {
/* 4440 */             LibelleAffichage la = f.<LibelleAffichage>getAnnotation(LibelleAffichage.class);
/* 4441 */             if (la != null && la.value() != null && !la.value().trim().isEmpty())
/* 4442 */               this.libelleEnteteAAffiche.put(col, la.value()); 
/*      */           } 
/*      */         } 
/*      */       } 
/* 4446 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithCheckboxUpdateMultiple() throws Exception {
/* 4456 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/* 4457 */       makeHtmlWithCheckboxUpdateMultiple();
/*      */     }
/* 4459 */     return this.html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlWithCheckboxUpdateMultiple() throws Exception {
/* 4466 */     if (getDataDirecte() == null || (getDataDirecte()).length == 0) {
/*      */       return;
/*      */     }
/* 4469 */     String temp = "";
/* 4470 */     String tempcsv = "";
/* 4471 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 4472 */     temp = temp + "<div class='row m-0'>";
/* 4473 */     temp = temp + "<div class='col-md-12 nopadding '>";
/* 4474 */     temp = temp + "<div class='box'>";
/* 4475 */     temp = temp + "<div class='box-body table-responsive no-padding'>";
/* 4476 */     temp = temp + "<div id=\"selectnonee\">";
/* 4477 */     temp = temp + "<table width=" + getTailleTableau() + " border=0 align=center cellpadding=3 cellspacing=3 class='table table-hover table-striped'>";
/* 4478 */     temp = temp + "<thead>";
/* 4479 */     temp = temp + "<tr class=" + getCssEntete() + ">";
/* 4480 */     int nombreLigne = 0, nombreColonne = 0;
/* 4481 */     nombreLigne = (getDataDirecte()).length;
/* 4482 */     nombreColonne = (getDataDirecte()[0]).length;
/* 4483 */     temp = temp + "<th align=center valign=top class='contenuetable'><input onclick=\"CocheToutCheckbox(this, 'id')\" type=\"checkbox\"></th>"; int i;
/* 4484 */     for (i = 0; i < nombreColonne; i++) {
/* 4485 */       if (getCritereLienString().compareToIgnoreCase("") != 0) {
/* 4486 */         temp = temp + "<th width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getCritereLienString() + "&triCol=yes&newcol=" + getLibeEntete()[i] + ">" + getLibelleAffiche()[i] + "</a></th>";
/*      */       } else {
/* 4488 */         temp = temp + "<th width=" + getPropEntet()[i] + "% align=center valign=top class='contenuetable'>" + getLibelleAffiche()[i] + "</th>";
/*      */       } 
/*      */       
/* 4491 */       tempcsv = tempcsv + Utilitaire.cleanCsv(getLibelleAffiche()[i]);
/* 4492 */       if (i != nombreColonne - 1) {
/* 4493 */         tempcsv = tempcsv + ";";
/*      */       }
/*      */     } 
/* 4496 */     temp = temp + "</tr>";
/* 4497 */     tempcsv = tempcsv + "\r\n";
/* 4498 */     tempxml = tempxml + "\r\n";
/* 4499 */     temp = temp + "</thead>";
/* 4500 */     temp = temp + "<tbody>";
/* 4501 */     for (i = 0; i < nombreLigne; i++) {
/* 4502 */       temp = temp + "<tr onmouseover=this.style.backgroundColor='#EAEAEA' onmouseout=\"this.style.backgroundColor=''\">";
/* 4503 */       tempxml = tempxml + "<row>\r\n";
/* 4504 */       int nombreLien = 0, j = 0, l = 0;
/* 4505 */       temp = temp + "<td align=center><input type='checkbox' value='" + i + "' name='ids' id='checkbox" + i + "'/></td>";
/*      */       
/* 4507 */       for (j = 0; j < nombreColonne; j++) {
/* 4508 */         String lien = "";
/* 4509 */         String apresLien = "";
/* 4510 */         int numeroColonne = Utilitaire.estIlDedans(getLibeEntete()[j], getColonneLien());
/* 4511 */         if (numeroColonne != -1) {
/* 4512 */           String colLien = getLibeEntete()[j];
/* 4513 */           String valL = getDataDirecte()[i][j];
/* 4514 */           if (getAttLien() != null) {
/* 4515 */             colLien = getAttLien()[nombreLien];
/*      */           }
/* 4517 */           if (getValeurLien() != null) {
/* 4518 */             Object valeurC = CGenUtil.getValeurFieldByMethod(this.data[i], getValeurLien()[nombreLien]);
/* 4519 */             valL = String.valueOf(valeurC);
/*      */           } 
/* 4521 */           nombreLien++;
/* 4522 */           String rajoutLien = "";
/* 4523 */           if (getUrlLien() != null) {
/* 4524 */             rajoutLien = getRajoutLienMultiple(getData()[i], getUrlLien()[l], getUrlLienAffiche()[l]);
/*      */           }
/* 4526 */           l++;
/* 4527 */           lien = "<a href='" + getLien()[numeroColonne] + "&" + colLien + "=" + valL + rajoutLien + "'>";
/* 4528 */           apresLien = "</a>";
/*      */         } 
/*      */ 
/*      */         
/* 4532 */         String alignement = "left";
/* 4533 */         if (getDataDirecte()[i][j].getClass().getName().compareToIgnoreCase("java.lang.String") == 0) alignement = "left"; 
/* 4534 */         String testsplit = Utilitaire.enleverEspaceDoubleBase(getDataDirecte()[i][j]);
/* 4535 */         if (testsplit.contains(",")) {
/* 4536 */           String[] testsplits = testsplit.split(",");
/* 4537 */           if (Utilitaire.isStringNumeric(testsplits[0]) && Utilitaire.isStringNumeric(testsplits[1])) alignement = "right"; 
/*      */         } 
/* 4539 */         String val = lien + getDataDirecte()[i][j] + apresLien;
/*      */         
/* 4541 */         if (!getIds().equals(getLibeEntete()[j])) {
/* 4542 */           temp = temp + getFormu().makeHtmlUpdateTableau(getLibeEntete()[j], val, i);
/*      */         } else {
/* 4544 */           temp = temp + "<td width=" + getPropEntet()[j] + "% align=" + alignement + " ><input type='hidden' id='" + getLibeEntete()[j] + "_" + i + "' name='" + getLibeEntete()[j] + "_" + i + "' value='" + lien + getDataDirecte()[i][j] + apresLien + "'>" + lien + getDataDirecte()[i][j] + apresLien + "</td>";
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4550 */         tempcsv = tempcsv + Utilitaire.cleanCsv(getDataDirecte()[i][j]);
/*      */         
/* 4552 */         tempxml = tempxml + "<" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">" + Utilitaire.cleanXmlValue(getDataDirecte()[i][j]) + "</" + Utilitaire.getXmlTag(getLibeEntete(), getLibelleAffiche(), j) + ">\r\n";
/* 4553 */         if (j != nombreColonne - 1) {
/* 4554 */           tempcsv = tempcsv + ";";
/*      */         }
/*      */       } 
/* 4557 */       temp = temp + "</tr>";
/* 4558 */       tempcsv = tempcsv + "\r\n";
/* 4559 */       tempxml = tempxml + "</row>\r\n";
/*      */     } 
/* 4561 */     temp = temp + "<input type=\"hidden\" name=\"id\" value=\"" + getIds() + "\">";
/* 4562 */     temp = temp + "</tbody>";
/* 4563 */     tempxml = tempxml + "</tableau>\r\n";
/* 4564 */     temp = temp + "</table>";
/* 4565 */     temp = temp + "</div>";
/* 4566 */     temp = temp + "</div>";
/*      */     
/* 4568 */     temp = temp + "<div class='box-footer' style='padding:12px'>";
/* 4569 */     temp = temp + "<button type='submit' name='Submit2' class='btn btn-primary pull-right' style='margin-right: 25px;'>Enregistrer</button> ";
/* 4570 */     temp = temp + "</div>";
/*      */     
/* 4572 */     temp = temp + "</div>";
/* 4573 */     temp = temp + "</div>";
/* 4574 */     temp = temp + "</div>";
/*      */     
/* 4576 */     setHtml(temp);
/* 4577 */     setExpcsv(tempcsv);
/* 4578 */     setExpxml(tempxml);
/*      */   }
/*      */ 
/*      */   
/*      */   public ValeurEtiquette[][] getValeurEtiquette() {
/* 4583 */     return this.valeurEtiquette;
/*      */   }
/*      */   
/*      */   public void setValeurEtiquette(ValeurEtiquette[][] valeurEtiquette) {
/* 4587 */     this.valeurEtiquette = valeurEtiquette;
/*      */   }
/*      */   
/*      */   public TableauRecherche() {}
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\TableauRecherche.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */