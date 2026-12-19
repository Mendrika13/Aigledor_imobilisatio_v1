/*      */ package affichage;
/*      */ 
/*      */ import bean.AdminGen;
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ListeColonneTable;
/*      */ import bean.ResultatEtSomme;
/*      */ import change.TauxDeChange;
/*      */ import com.google.gson.Gson;
/*      */ import constante.ConstanteAffichage;
/*      */ import java.lang.reflect.Field;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.util.ArrayList;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.LinkedHashSet;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.Vector;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import org.apache.commons.lang3.StringEscapeUtils;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Parametre;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PageRecherche
/*      */   extends Page
/*      */ {
/*      */   public static final String NPP_PARAMETRE = "npp";
/*   81 */   private static final int[] NPP_CHOIX = new int[] { 25, 50, 100, 200 };
/*      */   
/*      */   private TableauRecherche listeTabDet;
/*      */   private String libelleMarker;
/*      */   private String[] libelleMarkerListe;
/*      */   private ClassMAPTable[] liste;
/*      */   private ClassMAPTable critere;
/*      */   private String[] colInt;
/*      */   private String[] valInt;
/*      */   private ResultatEtSomme rs;
/*   91 */   private int numPage = 1;
/*      */   private String[] colSomme;
/*      */   private String[] enteteRecapPage;
/*      */   private String apres;
/*   94 */   private String aWhere = "";
/*   95 */   private String ordre = "";
/*   96 */   private String apresLienPage = "";
/*   97 */   private int npp = 0;
/*   98 */   private int nppParDefautJsp = 0;
/*      */   private String[] tableauAffiche;
/*      */   private int nbTableauAffiche;
/*      */   private boolean premier = false;
/*      */   private String[] tableauAfficheDefaut;
/*  103 */   private String critereHttp = "";
/*  104 */   private String multipleAwhere = "";
/*      */   String nbObject;
/*      */   private boolean tableauRecapDirecte = false;
/*      */   private Carte carte;
/*      */   public static final int pageSuivante = 2;
/*  109 */   int pageEnRequest = 0;
/*      */   
/*      */   private static final String PLACEHOLDER_DEBUT_MOBILE = "{";
/*      */   
/*      */   private static final String PLACEHOLDER_FIN_MOBILE = "}";
/*      */   private String formatTitre;
/*      */   private String cssBoxExtraMobile;
/*      */   private String cssTitreExtraMobile;
/*      */   private String cssColExtraMobile;
/*      */   private String htmlMobile;
/*      */   private String imageDefaut;
/*      */   private boolean visibleColMobile = true;
/*      */   private String lienAjoutPanier;
/*  122 */   private Map<String, String> paramsFixesPanier = new LinkedHashMap<>();
/*      */   private String[] colInsertPanier;
/*  124 */   private String nomChampQte = "qteAjoutPanier";
/*  125 */   private String qteDefaut = "0";
/*      */   private String colonneQte;
/*      */   private boolean afficherQte = true;
/*  128 */   private String libelleAction = "Ajouter";
/*  129 */   private String iconeAction = "shopping_cart";
/*  130 */   private String classeAction = "btn btn-primary";
/*      */   private String colonneEtat;
/*  132 */   private List<BoutonCarte> boutonsCarte = new ArrayList<>();
/*      */   private String lienFleche;
/*      */   private String attFleche;
/*      */   private String colonneValeurFleche;
/*      */   
/*      */   public void setLienFleche(String lienFleche, String attFleche, String colonneValeurFleche) {
/*  138 */     this.lienFleche = lienFleche;
/*  139 */     this.attFleche = attFleche;
/*  140 */     this.colonneValeurFleche = colonneValeurFleche;
/*      */   }
/*      */   
/*      */   public String getLienFleche() {
/*  144 */     return this.lienFleche;
/*      */   }
/*      */   
/*      */   public void ajouterBoutonCarte(BoutonCarte b) {
/*  148 */     if (b != null) this.boutonsCarte.add(b); 
/*      */   }
/*      */   
/*      */   public String getColonneEtat() {
/*  152 */     return this.colonneEtat;
/*      */   }
/*      */   
/*      */   public void setColonneEtat(String colonneEtat) {
/*  156 */     this.colonneEtat = colonneEtat;
/*      */   }
/*      */   
/*  159 */   public void setNomChampQte(String nomChampQte) { this.nomChampQte = nomChampQte; }
/*  160 */   public void setQteDefaut(String qteDefaut) { this.qteDefaut = qteDefaut; }
/*  161 */   public void setColonneQte(String colonneQte) { this.colonneQte = colonneQte; }
/*  162 */   public void setAfficherQte(boolean afficherQte) { this.afficherQte = afficherQte; }
/*  163 */   public void setLibelleAction(String libelleAction) { this.libelleAction = libelleAction; }
/*  164 */   public void setIconeAction(String iconeAction) { this.iconeAction = iconeAction; } public void setClasseAction(String classeAction) {
/*  165 */     this.classeAction = classeAction;
/*      */   }
/*      */   public String[] getColInsertPanier() {
/*  168 */     return this.colInsertPanier;
/*      */   }
/*      */   
/*      */   public void setColInsertPanier(String[] colInsertPanier) {
/*  172 */     this.colInsertPanier = colInsertPanier;
/*      */   }
/*      */   
/*      */   public String getHtmlMobile() {
/*  176 */     return this.htmlMobile;
/*      */   }
/*      */   
/*      */   public void setHtmlMobile(String htmlMobile) {
/*  180 */     this.htmlMobile = htmlMobile;
/*      */   }
/*      */   
/*      */   public String getLienAjoutPanier() {
/*  184 */     return this.lienAjoutPanier;
/*      */   }
/*      */   
/*      */   public void setLienAjoutPanier(String lienAjoutPanier) {
/*  188 */     this.lienAjoutPanier = lienAjoutPanier;
/*      */   }
/*      */   
/*      */   private boolean apjSplitEnabled = true;
/*      */   private String cleExport;
/*      */   
/*      */   public boolean isApjSplitEnabled() {
/*  195 */     return this.apjSplitEnabled;
/*      */   }
/*      */   
/*      */   public void setApjSplitEnabled(boolean apjSplitEnabled) {
/*  199 */     this.apjSplitEnabled = apjSplitEnabled;
/*  200 */     if (getTableau() != null) {
/*  201 */       getTableau().setApjSplitEnabled(apjSplitEnabled);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTableau(TableauRecherche tableau) {
/*  207 */     super.setTableau(tableau);
/*  208 */     if (tableau != null) {
/*  209 */       tableau.setApjSplitEnabled(this.apjSplitEnabled);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApjSplitAttributes() {
/*  218 */     return this.apjSplitEnabled ? " data-apj-split-enabled=\"true\"" : "";
/*      */   }
/*      */   
/*      */   public String getApjSplitHtml() {
/*  222 */     return this.apjSplitEnabled ? ApjSplitView.render() : "";
/*      */   }
/*      */   
/*      */   public boolean isVisibleColMobile() {
/*  226 */     return this.visibleColMobile;
/*      */   }
/*      */   
/*      */   public String getCssColExtraMobile() {
/*  230 */     return this.cssColExtraMobile;
/*      */   }
/*      */   
/*      */   public void setCssColExtraMobile(String cssColExtraMobile) {
/*  234 */     this.cssColExtraMobile = cssColExtraMobile;
/*      */   }
/*      */   
/*      */   public String getCssTitreExtraMobile() {
/*  238 */     return this.cssTitreExtraMobile;
/*      */   }
/*      */   
/*      */   public void setCssTitreExtraMobile(String cssTitreExtraMobile) {
/*  242 */     this.cssTitreExtraMobile = cssTitreExtraMobile;
/*      */   }
/*      */   
/*      */   public void setVisibleColMobile(boolean visibleColMobile) {
/*  246 */     this.visibleColMobile = visibleColMobile;
/*      */   }
/*      */   
/*      */   public String getImageDefaut() {
/*  250 */     return this.imageDefaut;
/*      */   }
/*      */   
/*      */   public void setImageDefaut(String imageDefaut) {
/*  254 */     this.imageDefaut = imageDefaut;
/*      */   }
/*      */   
/*      */   public Carte getCarte() {
/*  258 */     return this.carte;
/*      */   }
/*      */   
/*      */   public void setCarte(Carte carte) {
/*  262 */     this.carte = carte;
/*      */   }
/*      */   
/*      */   public String getLibelleMarker() {
/*  266 */     return this.libelleMarker;
/*      */   }
/*      */   
/*      */   public void setLibelleMarker(String libelleMarker) {
/*  270 */     this.libelleMarker = libelleMarker;
/*      */   }
/*      */   
/*      */   public String[] getLibelleMarkerListe() {
/*  274 */     return this.libelleMarkerListe;
/*      */   }
/*      */   
/*      */   public void setLibelleMarkerListe(String[] libelleMarkerListe) {
/*  278 */     this.libelleMarkerListe = libelleMarkerListe;
/*      */   }
/*      */   
/*      */   public String getNbObject() {
/*  282 */     return (this.nbObject == null) ? "" : this.nbObject;
/*      */   }
/*      */   
/*      */   public void setNbObject(String nbObject) {
/*  286 */     this.nbObject = nbObject;
/*      */   }
/*      */ 
/*      */   
/*      */   public void rajoutLienBasPage(String var, String valeur) {
/*  291 */     setApresLienPage(getApresLienPage() + "&" + var + "=" + valeur);
/*      */   }
/*      */   
/*      */   public int getPageEnRequest() {
/*  295 */     return this.pageEnRequest;
/*      */   }
/*      */   
/*      */   public void setPageEnRequest(int pageEnRequest) {
/*  299 */     this.pageEnRequest = pageEnRequest;
/*      */   }
/*      */   public void setPageEnRequest(String pageEnRequest) {
/*  302 */     this.pageEnRequest = Utilitaire.stringToInt(pageEnRequest);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makePagination() throws Exception {
/*  311 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/*  312 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/*  314 */     int pageCutLow = getNumPage() - 1;
/*  315 */     int pageCutHigh = getNumPage() + 1;
/*      */     
/*  317 */     String retour = "";
/*  318 */     retour = retour + "<nav aria-label=\"Page navigation\" >\r\n<ul class=\"pagination\">\r\n";
/*      */ 
/*      */     
/*  321 */     retour = retour + "<li><span class='page-link btn btn-secondary btn-small' ><span class='apj-page-state-label'>Page: </span>" + getNumPage() + "<span class='apj-page-state-separator'> sur </span>" + getNombrePage() + " </span></li>\r\n";
/*  322 */     retour = retour + "<li class=\"page-item" + ((getNumPage() <= 1) ? " disabled" : "") + "\"><a class=\"page-link btn btn-secondary btn-small\" href=" + ((getNumPage() > 1) ? (getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getNppLien() + getApresLienPage() + this.formu.getListeCritereStringCheckbox(this)) : "#") + "><i  class=\"material-symbols-rounded\">chevron_left</i></a></li>\r\n";
/*      */     
/*  324 */     retour = retour + "<li class=\"page-item" + ((getNumPage() >= getNombrePage()) ? " disabled" : "") + "\"><a class=\"page-link btn btn-secondary btn-small\" href=" + ((getNumPage() < getNombrePage()) ? (getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getNppLien() + getApresLienPage() + this.formu.getListeCritereStringCheckbox(this)) : "#") + "><i  class=\"material-symbols-rounded\">chevron_right</i></a></li>\r\n";
/*      */     
/*  326 */     retour = retour + "<li class=\"apj-expand-page-item\"><button type='button' class=\"page-link btn btn-secondary btn-small\" href=\"#\" onclick='expandTable()' ><i class=\" expand-icon material-symbols-rounded\">unfold_more</i></button></li>\r\n";
/*  327 */     retour = retour + "</ul>\r\n</nav>";
/*      */     
/*  329 */     retour = retour + "<script>";
/*  330 */     retour = retour + "function expandTable() {\n    // Toggle la classe .expand sur l'Ã©lÃ©ment .box.table-box\n    const tableBox = document.querySelector('.box.table-box');\n    if (tableBox) {\n        tableBox.classList.toggle('expand');\n    }\n\n    // Toggle entre unfold_more et unfold_less sur l'icÃ´ne Material Symbols\n    const expandIcon = document.querySelector('.expand-icon');\n    if (expandIcon) {\n        if (expandIcon.textContent.trim() === 'unfold_more') {\n            expandIcon.textContent = 'unfold_less';\n        } else {\n            expandIcon.textContent = 'unfold_more';\n        }\n    }\n}\n";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  347 */     retour = retour + "</script>";
/*      */     
/*  349 */     getTableau().setPagination(retour);
/*      */     
/*  351 */     setNbObject((getListe()).length + " r&eacute;sultats sur " + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[getNombreColonneSomme()]));
/*      */   }
/*      */ 
/*      */   
/*      */   public String genererScrollInfinie() throws Exception {
/*  356 */     String retour = "";
/*  357 */     if (getPageEnRequest() >= 2) {
/*      */ 
/*      */ 
/*      */       
/*  361 */       getTableau().setHtml(getTableau().makeHtmlTemplateSansEntete());
/*  362 */       retour = retour + getTableau().getHtml();
/*      */     } 
/*      */ 
/*      */     
/*  366 */     return retour;
/*      */   }
/*      */   
/*      */   public String genererScrollInfinieWithCheckBox() throws Exception {
/*  370 */     String retour = "";
/*  371 */     if (getPageEnRequest() >= 2) {
/*      */ 
/*      */ 
/*      */       
/*  375 */       getTableau().setHtml(getTableau().makeHtmlWithCheckboxSansEntete());
/*  376 */       retour = retour + getTableau().getHtml();
/*      */     } 
/*      */ 
/*      */     
/*  380 */     return retour;
/*      */   }
/*      */   
/*      */   public String getScrollinfinieJS() {
/*  384 */     StringBuilder js = new StringBuilder();
/*  385 */     js.append("<script>\n");
/*  386 */     js.append("(function () {\n");
/*  387 */     js.append("    const script = document.currentScript;\n");
/*      */ 
/*      */     
/*  390 */     js.append("    const root = script && (script.closest('.tab-content') || script.closest('.content-wrapper')) || document;\n");
/*  391 */     js.append("    let offset = ").append(2).append(";\n");
/*  392 */     js.append("    const nombrePage = ").append(getNombrePage()).append(";\n");
/*  393 */     js.append("    let isThrottled = false;\n");
/*  394 */     js.append("    let hasMoreData = true;\n");
/*  395 */     js.append("\n");
/*  396 */     js.append("    function loadData() {\n");
/*  397 */     js.append("        if (isThrottled || !hasMoreData || offset > nombrePage) return;\n");
/*  398 */     js.append("        isThrottled = true;\n");
/*  399 */     js.append("        const lienAleha = \"").append(getApres()).append("\";\n");
/*  400 */     js.append("        const filtre = \"").append(getFormu().getListeCritereStringCheckbox(this)).append("\";\n");
/*  401 */     js.append("        fetch(\"").append(getReq().getContextPath()).append("/pages/\" + lienAleha + '?numPag=' + offset + '&limit=50&npp=").append(getValeurNppParametre()).append("' + filtre)\n");
/*  402 */     js.append("            .then(function (response) {\n");
/*  403 */     js.append("                if (!response.ok) throw new Error('HTTP ' + response.status);\n");
/*  404 */     js.append("                return response.text();\n");
/*  405 */     js.append("            })\n");
/*  406 */     js.append("            .then(function (html) {\n");
/*  407 */     js.append("                if (!html.trim()) {\n");
/*  408 */     js.append("                    hasMoreData = false;\n");
/*  409 */     js.append("                    return;\n");
/*  410 */     js.append("                }\n");
/*  411 */     js.append("                const tableBody = root.querySelector('#table-apj tbody');\n");
/*  412 */     js.append("                if (!tableBody) throw new Error('Corps du tableau introuvable');\n");
/*  413 */     js.append("                tableBody.insertAdjacentHTML('beforeend', html);\n");
/*  414 */     js.append("                offset += 1;\n");
/*  415 */     js.append("                hasMoreData = offset <= nombrePage;\n");
/*  416 */     js.append("            })\n");
/*  417 */     js.append("            .catch(function (error) {\n");
/*  418 */     js.append("                console.error('Erreur de chargement du tableau :', error);\n");
/*  419 */     js.append("            })\n");
/*  420 */     js.append("            .finally(function () { isThrottled = false; });\n");
/*  421 */     js.append("    }\n");
/*  422 */     js.append("\n");
/*  423 */     js.append("    function initScrollInfinie() {\n");
/*  424 */     js.append("        const table = root.querySelector('#table-apj');\n");
/*  425 */     js.append("        const container = table && table.closest('.scroll-table-container');\n");
/*  426 */     js.append("        if (!container) return;\n");
/*  427 */     js.append("        const pagination = root.querySelector('.pagination-bas-page nav .pagination');\n");
/*  428 */     js.append("        if (pagination) {\n");
/*  429 */     js.append("            const pageState = pagination.querySelector('.apj-page-state-label');\n");
/*  430 */     js.append("            if (pageState) pageState.parentElement.textContent = 'Page: 1 sur 1';\n");
/*  431 */     js.append("            const navigationItems = pagination.querySelectorAll('li.page-item');\n");
/*  432 */     js.append("            navigationItems.forEach(function (item) {\n");
/*  433 */     js.append("                item.classList.add('disabled');\n");
/*  434 */     js.append("                const link = item.querySelector('a');\n");
/*  435 */     js.append("                if (link) {\n");
/*  436 */     js.append("                    link.removeAttribute('href');\n");
/*  437 */     js.append("                    link.setAttribute('aria-disabled', 'true');\n");
/*  438 */     js.append("                    link.tabIndex = -1;\n");
/*  439 */     js.append("                    link.addEventListener('click', function (event) { event.preventDefault(); });\n");
/*  440 */     js.append("                }\n");
/*  441 */     js.append("            });\n");
/*  442 */     js.append("        }\n");
/*  443 */     js.append("        const parent = container.closest('.box.table-box > .box-body');\n");
/*  444 */     js.append("        container.addEventListener('scroll', loadData);\n");
/*  445 */     js.append("        if (parent) parent.addEventListener('scroll', loadData);\n");
/*      */ 
/*      */     
/*  448 */     js.append("        const splitContent = root.closest ? root.closest('#apj-split-fiche-content') : null;\n");
/*  449 */     js.append("        if (splitContent) {\n");
/*  450 */     js.append("            if (splitContent.apjInfiniteScrollHandler) {\n");
/*  451 */     js.append("                splitContent.removeEventListener('scroll', splitContent.apjInfiniteScrollHandler);\n");
/*  452 */     js.append("            }\n");
/*  453 */     js.append("            splitContent.apjInfiniteScrollHandler = function () {\n");
/*  454 */     js.append("                if (splitContent.scrollTop + splitContent.clientHeight >= splitContent.scrollHeight - 100) loadData();\n");
/*  455 */     js.append("            };\n");
/*  456 */     js.append("            splitContent.addEventListener('scroll', splitContent.apjInfiniteScrollHandler);\n");
/*  457 */     js.append("        } else {\n");
/*  458 */     js.append("            window.addEventListener('scroll', function () {\n");
/*  459 */     js.append("                if (window.innerHeight + window.pageYOffset >= document.body.offsetHeight - 100) loadData();\n");
/*  460 */     js.append("            });\n");
/*  461 */     js.append("        }\n");
/*  462 */     js.append("    }\n");
/*  463 */     js.append("\n");
/*  464 */     js.append("    if (document.readyState === 'loading') {\n");
/*  465 */     js.append("        document.addEventListener('DOMContentLoaded', initScrollInfinie, { once: true });\n");
/*  466 */     js.append("    } else {\n");
/*  467 */     js.append("        initScrollInfinie();\n");
/*  468 */     js.append("    }\n");
/*  469 */     js.append("})();\n");
/*  470 */     js.append("</script>");
/*  471 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeTableauAffiche() throws Exception {
/*  479 */     String[] temp = new String[getNbTableauAffiche()];
/*  480 */     for (int i = 0; i < temp.length; i++) {
/*  481 */       temp[i] = getReq().getParameter("colAffiche" + (i + 1));
/*      */     }
/*  483 */     setTableauAffiche(Utilitaire.formerTableauGroupe(temp));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataList(Connection c) throws Exception {
/*  493 */     this.critere.setNomTable(getBase().getNomTable());
/*  494 */     this.critere.setParamsMultiple(getBase().getParamsMultiple());
/*  495 */     makeCritere();
/*  496 */     if (this.premier == true) {
/*  497 */       this.rs = new ResultatEtSomme();
/*  498 */       this.rs.initialise(getColSomme());
/*      */     } else {
/*      */       
/*  501 */       String recap = getReq().getParameter("recap");
/*  502 */       recap = "checked";
/*  503 */       getFormu().setRecapcheck(recap);
/*  504 */       String req = getMultipleAwhere() + getAWhere();
/*  505 */       String motsClesss = getReq().getParameter("motsclesss");
/*      */       
/*  507 */       if (ListeColonneTable.getChamp(getBase(), "motsClesss") != null && motsClesss != null && motsClesss.compareToIgnoreCase("") != 0 && motsClesss.compareToIgnoreCase("null") != 0) {
/*      */         
/*  509 */         req = " and " + CGenUtil.makeLikeOu("upper(motsclesss)", motsClesss, "upper('%", "%')") + req;
/*      */       }
/*      */       else {
/*      */         
/*  513 */         req = construireClauseMotsCles(getBase(), getTableauAfficheDefaut(), motsClesss) + req;
/*      */       } 
/*      */       
/*  516 */       if (getColSomme() == null && getNpp() == 0) {
/*      */         
/*  518 */         Object[] donnes = getUtilisateur().getData(this.critere, getColInt(), getValInt(), c, req);
/*  519 */         this.rs = new ResultatEtSomme();
/*  520 */         this.rs.setResultat(donnes);
/*  521 */         double[] nbDonnes = { donnes.length };
/*  522 */         this.rs.setSommeEtNombre(nbDonnes);
/*      */       } else {
/*  524 */         this.rs = getUtilisateur().getDataPage(this.critere, getColInt(), getValInt(), getNumPage(), req, getColSomme(), c, this.npp);
/*      */       } 
/*  526 */     }  setListe((ClassMAPTable[])this.rs.getResultat());
/*  527 */     for (int i = 0; i < (getListe()).length; i++) {
/*  528 */       getListe()[i].setNomTable(this.critere.getNomTable());
/*      */     }
/*      */   }
/*      */   
/*      */   public static String construireClauseMotsCles(ClassMAPTable base, String[] libentete, String motsClesss) throws Exception {
/*  533 */     if (motsClesss == null || motsClesss.trim().isEmpty() || motsClesss.equalsIgnoreCase("null")) {
/*  534 */       return "";
/*      */     }
/*      */ 
/*      */     
/*  538 */     String[] colonnesCibles = libentete;
/*  539 */     if ((colonnesCibles == null || colonnesCibles.length == 0) && 
/*  540 */       base != null) {
/*  541 */       colonnesCibles = base.getMotCles();
/*      */     }
/*      */ 
/*      */     
/*  545 */     List<String> colsValides = new ArrayList<>();
/*  546 */     if (colonnesCibles != null && base != null) {
/*  547 */       for (String col : colonnesCibles) {
/*  548 */         if (col != null && !col.trim().isEmpty()) {
/*  549 */       bean.Champ ch = ListeColonneTable.getChamp(base, col.trim());
/*  550 */           if (ch != null) {
/*  551 */             colsValides.add(col.trim());
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*  557 */     if (colsValides.isEmpty()) {
/*  558 */       return "";
/*      */     }
/*      */     
/*  561 */     StringBuilder sql = new StringBuilder(" and (");
/*  562 */     boolean premierTerme = true;
/*      */     
/*  564 */     for (String colsValide : colsValides) {
/*  565 */       if (!premierTerme) {
/*  566 */         sql.append(" or ");
/*      */       }
/*  568 */       sql.append(CGenUtil.makeLikeOu("upper(" + colsValide + ")", motsClesss, "upper('%", "%')"));
/*  569 */       premierTerme = false;
/*      */     } 
/*  571 */     sql.append(")");
/*      */     
/*  573 */     return sql.toString();
/*      */   }
/*      */   
/*      */   public String getOrdre() {
/*  577 */     return this.ordre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOrdre(String ordre) {
/*  584 */     this.ordre = ordre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataFormu() throws Exception {
/*  592 */     Connection c = null;
/*      */     try {
/*  594 */       c = (new UtilDB()).GetConn();
/*  595 */       this.formu.getAllData(c);
/*  596 */     } catch (Exception ex) {
/*  597 */       throw ex;
/*      */     } finally {
/*  599 */       if (c != null) {
/*  600 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setPremier(boolean premier) {
/*  606 */     this.premier = premier;
/*      */   }
/*      */   
/*      */   public boolean getPremier() {
/*  610 */     return this.premier;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPremier() {
/*  618 */     return this.premier;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerData() throws Exception {
/*  626 */     preparerData((Connection)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerData(Connection con) throws Exception {
/*  634 */     Connection c = null;
/*  635 */     boolean estOuvert = false;
/*  636 */     if (con != null) {
/*      */       
/*  638 */       c = con;
/*  639 */       estOuvert = true;
/*      */     } 
/*      */     try {
/*  642 */       if (!estOuvert) c = (new UtilDB()).GetConn(); 
/*  643 */       appliquerNppDepuisRequete();
/*  644 */       setPageEnRequest(getReq().getParameter("numPag"));
/*  645 */       preparerDataList(c);
/*  646 */       if (!getIsGraphe()) this.formu.getAllData(c); 
/*  647 */       getReq().getSession().setAttribute("critere", getCritere());
/*  648 */     } catch (Exception ex) {
/*  649 */       throw ex;
/*      */     } finally {
/*  651 */       if (c != null && !estOuvert) {
/*  652 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeCritere() throws Exception {
/*  663 */     Vector<String> colIntv = new Vector();
/*  664 */     Vector<String> valIntv = new Vector();
/*  665 */     affichage.Champ[] tempChamp = this.formu.getCrtFormu();
/*  666 */     getCritere().setMode("select");
/*  667 */     String temp = "";
/*  668 */     for (int i = 0; i < tempChamp.length; i++) {
/*  669 */       Field f = CGenUtil.getField(getBase(), tempChamp[i].getNom());
/*  670 */       affichage.Champ champConfigure = this.formu.getChamp(tempChamp[i].getNom());
/*  671 */       boolean recherchePrecis = (champConfigure != null && champConfigure.isRecherchePrecis());
/*  672 */       boolean isMultiple = tempChamp[i].getEstMultiple();
/*      */ 
/*      */       
/*  675 */       if (isMultiple) {
/*  676 */         String[] valeurs = getReq().getParameterValues(tempChamp[i].getNom());
/*  677 */         if (valeurs != null && valeurs.length > 0 && !valeurs[0].isEmpty())
/*      */         {
/*  679 */           boolean containsAllWildcard = false;
/*  680 */           for (String val : valeurs) {
/*  681 */             if (val != null && val.trim().equals("%")) {
/*  682 */               containsAllWildcard = true;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*  687 */           if (containsAllWildcard) {
/*      */             
/*  689 */             this.multipleAwhere += " AND " + tempChamp[i].getNom() + " LIKE '%'";
/*      */           
/*      */           }
/*  692 */           else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  693 */             this.multipleAwhere += " AND " + tempChamp[i].getNom() + " IN (" + Utilitaire.tabToString(valeurs, "'", ",") + ")";
/*      */           } else {
/*      */             
/*  696 */             this.multipleAwhere += " AND " + tempChamp[i].getNom() + " IN (" + Utilitaire.tabToString(valeurs, "", ",") + ")";
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       }
/*  703 */       else if (tempChamp[i].getEstIntervalle() == 1) {
/*  704 */         colIntv.add(tempChamp[i].getNom());
/*  705 */         if ((getParamSansNull(tempChamp[i].getNom() + "1") == null || getParamSansNull(tempChamp[i].getNom() + "1").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "1") != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  707 */           valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut());
/*      */         } else {
/*  709 */           valIntv.add(getParamSansNull(tempChamp[i].getNom() + "1"));
/*  710 */         }  if ((getParamSansNull(tempChamp[i].getNom() + "2") == null || getParamSansNull(tempChamp[i].getNom() + "2").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "2") != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut().compareToIgnoreCase("") != 0)
/*      */         
/*  712 */         { valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut()); }
/*      */         else
/*  714 */         { valIntv.add(getParamSansNull(tempChamp[i].getNom() + "2")); } 
/*  715 */       } else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  716 */         if ((getParamSansNull(tempChamp[i].getNom()) == null || getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  718 */           CGenUtil.setValChamp(getCritere(), f, getFormu().getChamp(tempChamp[i].getNom()).getValeur());
/*  719 */           if (recherchePrecis) {
/*  720 */             getCritere().addAttributRecherchePrecis(f.getName());
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/*  725 */           String valeurChamp = getReq().getParameter(Utilitaire.remplacerUnderscore(tempChamp[i].getNom()));
/*  726 */           if (valeurChamp != null && valeurChamp.compareTo("") != 0) {
/*  727 */             CGenUtil.setValChamp(getCritere(), f, getParamSansNull(tempChamp[i].getNom()));
/*  728 */             if (recherchePrecis) {
/*  729 */               getCritere().addAttributRecherchePrecis(f.getName());
/*      */             }
/*      */           }
/*      */         
/*      */         } 
/*  734 */       } else if (!f.getType().getName().contains("Date") || (getParamSansNull(tempChamp[i].getNom()) != null && getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") != 0)) {
/*      */         
/*  736 */         String operateur = " like ";
/*  737 */         if (recherchePrecis) {
/*  738 */           operateur = " = ";
/*      */         }
/*  740 */         if ((getParamSansNull(tempChamp[i].getNom()) == null || getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*  741 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getFormu().getChamp(tempChamp[i].getNom()).getValeur()) + "'";
/*      */         } else {
/*  743 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getParamSansNull(tempChamp[i].getNom())) + "'";
/*      */         } 
/*      */       } 
/*      */       
/*  747 */       if (getParamSansNull(tempChamp[i].getNom()) != null && getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") != 0)
/*      */       {
/*  749 */         this.critereHttp += "&" + f.getName() + "=" + getParamSansNull(tempChamp[i].getNom());
/*      */       }
/*      */     } 
/*      */     
/*  753 */     this.colInt = new String[colIntv.size()];
/*  754 */     colIntv.copyInto((Object[])this.colInt);
/*  755 */     this.valInt = new String[valIntv.size()];
/*  756 */     valIntv.copyInto((Object[])this.valInt);
/*  757 */     if (getReq().getParameter("triCol") != null) {
/*  758 */       this.formu.getChamp("colonne").setValeur(getReq().getParameter("newcol"));
/*  759 */       if (getReq().getParameter("ordre").compareToIgnoreCase("") == 0) {
/*  760 */         this.formu.getChamp("ordre").setValeur("asc");
/*  761 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*  762 */       } else if (getReq().getParameter("ordre").compareToIgnoreCase("desc") == 0) {
/*  763 */         this.formu.getChamp("ordre").setValeur("asc");
/*  764 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*      */       } else {
/*  766 */         this.formu.getChamp("ordre").setValeur("desc");
/*  767 */         setOrdre(" order by " + getReq().getParameter("newcol") + " desc ");
/*      */       } 
/*      */     } 
/*  770 */     if (this.formu.getChamp("colonne").getValeur() != null && this.formu.getChamp("ordre").getValeur().compareToIgnoreCase("-") != 0 && this.formu.getChamp("colonne").getValeur().compareToIgnoreCase("") != 0) {
/*  771 */       setOrdre(" order by " + this.formu.getChamp("colonne").getValeur() + " " + this.formu.getChamp("ordre").getValeur());
/*      */     }
/*  773 */     this.aWhere += getOrdre();
/*      */     
/*  775 */     if (getReq().getParameter("etat_table") != null) {
/*  776 */       this.formu.setCurrentEtat(getReq().getParameter("etat_table"));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void creerObjetPage(String[] libEntete) throws Exception {
/*  785 */     getValeurFormulaire();
/*  786 */     preparerData();
/*  787 */     makeTableauRecap();
/*  788 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + "";
/*      */     
/*  790 */     ClassMAPTable crt = getCritere();
/*  791 */     Field[] listF = crt.getClass().getDeclaredFields();
/*  792 */     setTableau(new TableauRecherche(getListe(), libEntete, critereLienTab, listF));
/*      */     makeTableauRecapPage();
/*  793 */     makePagination();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void creerObjetPage(ClassMAPTable[] liste, String[] libEntete) throws Exception {
/*  803 */     setListe(liste);
/*  804 */     creerObjetPage(libEntete);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom) throws Exception {
/*  813 */     setColSomme(colSom);
/*  814 */     getValeurFormulaire();
/*  815 */     preparerData();
/*  816 */     makeTableauRecap();
/*  817 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getNppLien() + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  819 */     ClassMAPTable crt = getCritere();
/*  820 */     Field[] listF = crt.getClass().getDeclaredFields();
/*      */     
/*  822 */     String[] enteteAuto = getTableauAffiche();
/*  823 */     if (getTableauAffiche() == null) {
/*  824 */       setTableau(new TableauRecherche(getListe(), libEnteteDefaut, critereLienTab, listF));
/*      */     } else {
/*  826 */       setTableau(new TableauRecherche(getListe(), enteteAuto, critereLienTab, listF));
/*      */     } 
/*      */     
/*  829 */     getTableau().setUserEJB(getUtilisateur());
/*  830 */     makeTableauRecapPage();
/*  831 */     makePagination();
/*  831 */     Carte cr = Carte.newInstance(
/*  832 */         getListe(), 
/*  833 */         getLibelleMarker(), 
/*  834 */         getLibelleMarkerListe());
/*      */     
/*  836 */     setCarte(cr);
/*      */   }
/*      */   
/*      */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom, Connection c) throws Exception {
/*  840 */     setColSomme(colSom);
/*  841 */     getValeurFormulaire();
/*  842 */     preparerData(c);
/*  843 */     makeTableauRecap();
/*  844 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getNppLien() + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  846 */     ClassMAPTable crt = getCritere();
/*  847 */     Field[] listF = crt.getClass().getDeclaredFields();
/*      */     
/*  849 */     String[] enteteAuto = getTableauAffiche();
/*  850 */     if (getTableauAffiche() == null) {
/*  851 */       setTableau(new TableauRecherche(getListe(), libEnteteDefaut, critereLienTab, listF));
/*      */     } else {
/*      */       
/*  854 */       setTableau(new TableauRecherche(getListe(), libEnteteDefaut, critereLienTab, listF));
/*      */     } 
/*  856 */     getTableau().setUserEJB(getUtilisateur());
/*  857 */     makeTableauRecapPage();
/*  858 */     makePagination();
/*  858 */     Carte cr = Carte.newInstance(
/*  859 */         getListe(), 
/*  860 */         getLibelleMarker(), 
/*  861 */         getLibelleMarkerListe());
/*      */     
/*  863 */     setCarte(cr);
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
/*      */   public PageRecherche(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, int nbAff, Boolean premier) throws Exception {
/*  879 */     this.premier = premier.booleanValue();
/*  880 */     setBase(o);
/*      */     
/*  882 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/*  883 */     setReq(req);
/*  884 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/*  885 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/*  887 */     this.formu = new Formulaire();
/*  888 */     this.formu.setObjet(getBase());
/*  889 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*  890 */     setNbTableauAffiche(nbAff);
/*  891 */     setTableauAfficheDefaut(tabAff);
/*  892 */     makeTableauAffiche();
/*  893 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
/*  894 */     if (req != null && 
/*  895 */       req.getSession().getAttribute("lang") != null) {
/*  896 */       this.formu.lang = String.valueOf(req.getSession().getAttribute("lang"));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PageRecherche(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, int nbAff) throws Exception {
/*  903 */     setBase(o);
/*      */     
/*  905 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/*  906 */     setReq(req);
/*  907 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/*  908 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/*  910 */     this.formu = new Formulaire();
/*  911 */     if (req != null && req.getParameter("motsclesss") != null && req.getParameter("motsclesss").compareToIgnoreCase("") != 0) {
/*  912 */       this.formu.setReqqq(req);
/*      */     }
/*  914 */     this.formu.setObjet(getBase());
/*  915 */     this.formu.makeChampFormu(vrt, listInterval, 4);
/*  916 */     setNbTableauAffiche(nbAff);
/*  917 */     setTableauAfficheDefaut(tabAff);
/*  918 */     makeTableauAffiche();
/*  919 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
/*  920 */     if (req != null && 
/*  921 */       req.getSession().getAttribute("lang") != null) {
/*  922 */       this.formu.lang = String.valueOf(req.getSession().getAttribute("lang"));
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
/*      */   public PageRecherche() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PageRecherche(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange) throws Exception {
/*  943 */     setBase(o);
/*      */     
/*  945 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/*  946 */     setReq(req);
/*  947 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/*  948 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/*  950 */     this.formu = new Formulaire();
/*  951 */     this.formu.setObjet(getBase());
/*  952 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*      */   }
/*      */ 
/*      */
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getListe() {
/*  959 */     return this.liste;
/*      */   }
/*      */   
/*      */   public void setListe(ClassMAPTable[] liste) {
/*  963 */     this.liste = liste;
/*      */   }
/*      */   
/*      */   public void setListeTabDet(TableauRecherche listeTabDet) {
/*  967 */     this.listeTabDet = listeTabDet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche getListeTabDet() {
/*  974 */     return this.listeTabDet;
/*      */   }
/*      */   
/*      */   public void setCritere(ClassMAPTable critere) {
/*  978 */     this.critere = critere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getCritere() {
/*  985 */     return this.critere;
/*      */   }
/*      */   
/*      */   public void setColInt(String[] colInt) {
/*  989 */     this.colInt = colInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColInt() {
/*  996 */     return this.colInt;
/*      */   }
/*      */   
/*      */   public void setValInt(String[] valInt) {
/* 1000 */     this.valInt = valInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getValInt() {
/* 1007 */     return this.valInt;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRs(ResultatEtSomme rs) {
/* 1017 */     this.rs = rs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResultatEtSomme getRs() {
/* 1026 */     return this.rs;
/*      */   }
/*      */   
/*      */   public void setNumPage(int numPage) {
/* 1030 */     this.numPage = numPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNumPage() {
/* 1037 */     int temp = 1;
/* 1038 */     String tempS = getParamSansNull("numPag");
/*      */     
/* 1040 */     if (tempS == null || tempS.compareToIgnoreCase("") == 0) {
/* 1041 */       return this.numPage;
/*      */     }
/* 1043 */     temp = Utilitaire.stringToInt(tempS);
/* 1044 */     if (temp > 0) {
/* 1045 */       return temp;
/*      */     }
/* 1047 */     return this.numPage;
/*      */   }
/*      */   
/*      */   public void setColSomme(String[] colSomme) {
/* 1051 */     this.colSomme = colSomme;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColSomme() {
/* 1058 */     return this.colSomme;
/*      */   }
/*      */   
/*      */   public void setEnteteRecapPage(String[] enteteRecapPage) {
/*      */     this.enteteRecapPage = enteteRecapPage;
/*      */   }
/*      */   
/*      */   public String[] getEnteteRecapPage() {
/*      */     return this.enteteRecapPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDataDirecte(String[] entete, double[] data) throws Exception {
/* 1069 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1070 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1071 */     String[][] d = new String[1][data.length];
/* 1072 */     for (int i = 0; i < data.length; i++) {
/* 1073 */       d[0][i] = Utilitaire.formaterAr(data[i]);
/*      */     }
/* 1075 */     TableauRecherche t = new TableauRecherche(d, entete);
/* 1076 */     t.setTitre(RB.getString("recapitulation"));
/* 1077 */     t.setIsRecap(true);
/* 1078 */     setTableauRecap(t);
/* 1079 */     this.tableauRecapDirecte = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeTableauRecap() throws Exception {
/* 1086 */     if (this.tableauRecapDirecte && getTableauRecap() != null) {
/*      */       return;
/*      */     }
/* 1089 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1090 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 1092 */     String[][] data = (String[][])null;
/* 1093 */     String[] entete = null;
/* 1094 */     int nbColSomme = 0;
/* 1095 */     if (getColSomme() != null) {
/* 1096 */       nbColSomme = (getColSomme()).length;
/*      */     }
/* 1098 */     entete = new String[nbColSomme + 2];
/* 1099 */     data = new String[1][entete.length];
/* 1100 */     entete[0] = "";
/* 1101 */     data[0][0] = RB.getString("total");
/* 1102 */     entete[1] = RB.getString("nombre");
/* 1103 */     data[0][1] = Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[nbColSomme]);
/* 1104 */     for (int i = 0; i < nbColSomme; i++) {
/* 1105 */       data[0][i + 2] = Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[i]));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1110 */       entete[i + 2] = RB.getString("sommede") + " " + String.valueOf(getColSomme()[i]);
/*      */     } 
/* 1112 */     TableauRecherche t = new TableauRecherche(data, entete);
/* 1113 */     t.setTitre(RB.getString("recapitulation"));
/* 1114 */     t.setIsRecap(true);
/* 1115 */     setTableauRecap(t);
/*      */   }
/*      */ 
/*      */   
/*      */   public void makeTableauRecapPage() throws Exception {
/*      */     ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNppEffectif(), getNombrePage(), getEnteteRecapPage());
/*      */   }
/*      */ 
/*      */   public static double[] calculSommePage(ClassMAPTable[] lignes, String[] colonnes) {
/*      */     double[] sommes = AdminGen.calculSommeDouble(lignes, colonnes);
/*      */     if (sommes == null) {
/*      */       throw new IllegalStateException("Impossible de calculer le recapitulatif de la page");
/*      */     }
/*      */     return sommes;
/*      */   }
/*      */ 
/*      */   public static void ajouterRecapSommePage(Page page, ClassMAPTable[] lignes, String[] colonnes,
/*      */       int numPage, int nombreParPage, int nombrePage, String[] entetePersonnalisee) throws Exception {
/*      */     if (lignes == null) {
/*      */       return;
/*      */     }
/*      */     if (nombreParPage <= 0) {
/*      */       nombreParPage = Parametre.getNbParPage();
/*      */     }
/*      */     if (nombreParPage <= 0 || lignes.length < nombreParPage || numPage >= nombrePage) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     String[] colSommePage = (colonnes == null) ? new String[0] : colonnes;
/*      */     boolean[] colonnesMonetaires = new boolean[colSommePage.length];
/*      */     boolean aSommeMonetaire = false;
/*      */     for (int i = 0; i < colSommePage.length; i++) {
/*      */       colonnesMonetaires[i] = estColonneMonetaire(colSommePage[i]);
/*      */       aSommeMonetaire |= colonnesMonetaires[i];
/*      */     }
/*      */     String lang = String.valueOf(page.getReq().getSession().getAttribute("lang"));
/*      */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     int nbColSomme = colSommePage.length;
/*      */     String[] entete = (entetePersonnalisee == null) ? null : entetePersonnalisee.clone();
/*      */     if (entete == null) {
/*      */       entete = new String[nbColSomme + 2];
/*      */       entete[0] = "";
/*      */       entete[1] = RB.getString("nombre");
/*      */       for (int i = 0; i < nbColSomme; i++) {
/*      */         entete[i + 2] = RB.getString("sommede") + " " + colSommePage[i];
/*      */       }
/*      */     } else if (entete.length != nbColSomme + 2) {
/*      */       throw new IllegalArgumentException("La taille de l'entete du recapitulatif de page doit etre " + (nbColSomme + 2));
/*      */     }
/*      */ 
/*      */     double[] sommesPage = (nbColSomme == 0) ? new double[0] : calculSommePage(lignes, colSommePage);
/*      */     Map<String, List<ClassMAPTable>> lignesParDevise = new LinkedHashMap<>();
/*      */     Map<String, Double> tauxParDevise = new LinkedHashMap<>();
/*      */     Double tauxEuro = null;
/*      */     if (aSommeMonetaire) {
/*      */       boolean utiliseDeviseLigne = false;
/*      */       for (int i = 0; i < colSommePage.length; i++) {
/*      */         if (colonnesMonetaires[i] && !estColonneEnAriary(colSommePage[i])) {
/*      */           utiliseDeviseLigne = true;
/*      */           break;
/*      */         }
/*      */       }
/*      */       if (utiliseDeviseLigne) {
/*      */         for (ClassMAPTable ligne : lignes) {
/*      */           String devise = getDeviseLigne(ligne);
/*      */           List<ClassMAPTable> groupe = lignesParDevise.get(devise);
/*      */           if (groupe == null) {
/*      */             groupe = new ArrayList<>();
/*      */             lignesParDevise.put(devise, groupe);
/*      */           }
/*      */           groupe.add(ligne);
/*      */         }
/*      */       }
/*      */       Connection connexionTaux = (new UtilDB()).GetConn();
/*      */       try {
/*      */         tauxEuro = getTauxDeviseValide(connexionTaux, "EUR");
/*      */         if (tauxEuro != null) {
/*      */           tauxParDevise.put("AR", Double.valueOf(1.0D));
/*      */           tauxParDevise.put("MGA", Double.valueOf(1.0D));
/*      */           tauxParDevise.put("EUR", tauxEuro);
/*      */           for (String devise : lignesParDevise.keySet()) {
/*      */             if (!tauxParDevise.containsKey(devise)) {
/*      */               tauxParDevise.put(devise, getTauxDeviseValide(connexionTaux, devise));
/*      */             }
/*      */           }
/*      */         }
/*      */       } finally {
/*      */         connexionTaux.close();
/*      */       }
/*      */     }
/*      */     String[][] data = new String[1][entete.length];
/*      */     data[0][0] = "Page" + "<br>" + "ici";
/*      */     data[0][1] = Integer.toString(lignes.length);
/*      */     for (int i = 0; i < sommesPage.length; i++) {
/*      */       if (!colonnesMonetaires[i]) {
/*      */         data[0][i + 2] = Utilitaire.formaterAr(String.valueOf(sommesPage[i]));
/*      */       } else if (tauxEuro != null) {
/*      */         Double sommeEuro = calculSommeEuroPage(lignes, colSommePage[i], lignesParDevise, tauxParDevise, tauxEuro);
/*      */         if (sommeEuro != null) {
/*      */           data[0][i + 2] = Utilitaire.formaterAr(sommeEuro.doubleValue());
/*      */         } else {
/*      */           data[0][i + 2] = "";
/*      */         }
/*      */       } else {
/*      */         data[0][i + 2] = "";
/*      */       }
/*      */     }
/*      */ 
/*      */     TableauRecherche recapPage = new TableauRecherche(data, entete);
/*      */     recapPage.setTitre(aSommeMonetaire ? "Somme de la page (EUR)" : "Somme de la page");
/*      */     recapPage.setIsRecap(true);
/*      */     if (page.getTableauRecap() == null) {
/*      */       throw new IllegalStateException("Le tableau recapitulatif global doit etre initialise avant le recapitulatif de page");
/*      */     }
/*      */     page.getTableauRecap().setHtml(page.getTableauRecap().getHtml() + recapPage.getHtml());
/*      */   }
/*      */ 
/*      */   private static boolean estColonneMonetaire(String nomColonne) {
/*      */     if (nomColonne == null) {
/*      */       return false;
/*      */     }
/*      */     String nom = nomColonne.toLowerCase(Locale.ROOT).replace("_", "").replace("-", "");
/*      */     if (nom.contains("qte") || nom.contains("quantite") || nom.contains("poids") ||
/*      */         nom.contains("heure") || nom.contains("conge") || nom.contains("absence") ||
/*      */         nom.contains("pourcentage") || nom.contains("score") || nom.contains("nb") ||
/*      */         nom.contains("physique") || nom.contains("invquantite") || nom.contains("ecartminute") ||
/*      */         nom.equals("entree") || nom.equals("sortie") || nom.equals("envoye") ||
/*      */         nom.equals("recu") || nom.equals("afacturer") || nom.equals("engage") ||
/*      */         nom.equals("ecart") || nom.equals("reste")) {
/*      */       return false;
/*      */     }
/*      */     return nom.contains("montant") || nom.contains("credit") || nom.contains("debit") ||
/*      */         nom.contains("budget") || nom.contains("paiement") || nom.contains("payer") ||
/*      */         nom.contains("salaire") || nom.contains("cotisation") || nom.contains("cnaps") ||
/*      */         nom.contains("irsa") || nom.contains("frais") || nom.contains("depense") ||
/*      */         nom.contains("marge") || nom.contains("gain") || nom.contains("solde") ||
/*      */         nom.contains("imposable") || nom.contains("employeur") || nom.contains("travailleur") ||
/*      */         nom.contains("brut") || nom.contains("net") || nom.contains("reste") ||
/*      */         nom.equals("total") || nom.equals("juillet");
/*      */   }
/*      */ 
/*      */   private static boolean estColonneEnAriary(String nomColonne) {
/*      */     String nom = (nomColonne == null) ? "" : nomColonne.toLowerCase(Locale.ROOT);
/*      */     return nom.endsWith("ar") || nom.endsWith("ariary") || nom.endsWith("mga");
/*      */   }
/*      */ 
/*      */   private static String getDeviseLigne(ClassMAPTable ligne) throws Exception {
/*      */     for (Class<?> type = ligne.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
/*      */       for (Field champ : type.getDeclaredFields()) {
/*      */         if ("iddevise".equalsIgnoreCase(champ.getName())) {
/*      */           champ.setAccessible(true);
/*      */           Object valeur = champ.get(ligne);
/*      */           if (valeur != null && !String.valueOf(valeur).trim().isEmpty()) {
/*      */             String devise = String.valueOf(valeur).trim().toUpperCase(Locale.ROOT);
/*      */             return ("MGA".equals(devise) || "ARIARY".equals(devise)) ? "AR" : devise;
/*      */           }
/*      */         }
/*      */       }
/*      */     }
/*      */     return "AR";
/*      */   }
/*      */ 
/*      */   private static Double getTauxDeviseValide(Connection connexion, String devise) throws Exception {
/*      */     if ("AR".equals(devise) || "MGA".equals(devise)) {
/*      */       return Double.valueOf(1.0D);
/*      */     }
/*      */     if (devise == null || !devise.matches("[A-Z0-9_-]+")) {
/*      */       return null;
/*      */     }
/*      */     TauxDeChange critere = new TauxDeChange();
/*      */     critere.setIdDevise(devise);
/*      */     TauxDeChange[] taux = (TauxDeChange[])CGenUtil.rechercher(critere, null, null, connexion,
/*      */         " and daty <= CURRENT_DATE order by daty desc limit 1");
/*      */     if (taux == null || taux.length == 0) {
/*      */       return null;
/*      */     }
/*      */     double valeur = taux[0].getTaux();
/*      */     if (valeur <= 0.0D || Double.isNaN(valeur) || Double.isInfinite(valeur)) {
/*      */       return null;
/*      */     }
/*      */     return Double.valueOf(valeur);
/*      */   }
/*      */ 
/*      */   private static Double calculSommeEuroPage(ClassMAPTable[] lignes, String colonne,
/*      */       Map<String, List<ClassMAPTable>> lignesParDevise, Map<String, Double> tauxParDevise,
/*      */       Double tauxEuro) {
/*      */     if (estColonneEnAriary(colonne)) {
/*      */       return Double.valueOf(calculSommePage(lignes, new String[] { colonne })[0] / tauxEuro.doubleValue());
/*      */     }
/*      */     double sommeEuro = 0.0D;
/*      */     for (Map.Entry<String, List<ClassMAPTable>> entree : lignesParDevise.entrySet()) {
/*      */       Double tauxDevise = tauxParDevise.get(entree.getKey());
/*      */       if (tauxDevise == null) {
/*      */         return null;
/*      */       }
/*      */       ClassMAPTable[] lignesDevise = entree.getValue().toArray(new ClassMAPTable[entree.getValue().size()]);
/*      */       double sommeDevise = calculSommePage(lignesDevise, new String[] { colonne })[0];
/*      */       sommeEuro += sommeDevise * tauxDevise.doubleValue() / tauxEuro.doubleValue();
/*      */     }
/*      */     return Double.valueOf(sommeEuro);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNombrePage() {
/* 1123 */     return Utilitaire.calculNbPage(this.rs.getSommeEtNombre()[getNombreColonneSomme()], getNpp());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNombreColonneSomme() {
/* 1130 */     int nbColSomme = 0;
/* 1131 */     if (getColSomme() != null) {
/* 1132 */       nbColSomme = (getColSomme()).length;
/*      */     }
/* 1134 */     return nbColSomme;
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
/*      */   public String getInputCleExport() {
/* 1151 */     if (this.cleExport == null && !isPremier() && getListe() != null && getReq() != null) {
/* 1152 */       int nombreTotal = -1;
/* 1153 */       if (this.rs != null && this.rs.getSommeEtNombre() != null) {
/* 1154 */         int indiceNombre = (getColSomme() == null) ? 0 : (getColSomme()).length;
/* 1155 */         if ((this.rs.getSommeEtNombre()).length > indiceNombre) {
/* 1156 */           nombreTotal = (int)this.rs.getSommeEtNombre()[indiceNombre];
/*      */         }
/*      */       } 
/* 1159 */       boolean complet = (nombreTotal >= 0 && (getListe()).length >= nombreTotal);
/* 1160 */       this.cleExport = DonneesExport.stocker(getReq().getSession(), getListe(), complet);
/*      */     } 
/* 1162 */     if (this.cleExport == null) {
/* 1163 */       return "";
/*      */     }
/* 1165 */     return "<input type=\"hidden\" name=\"cleExport\" value=\"" + this.cleExport + "\" />";
/*      */   }
/*      */   
/*      */   public String getBasPage() throws Exception {
/* 1169 */     return getBasPageTemplate();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDownloadFormTemplate() throws Exception {
/* 1178 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1179 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1180 */     String contextPath = getReq().getContextPath();
/* 1181 */     String tab = "";
/* 1182 */     String tab1 = "";
/*      */     try {
/* 1184 */       tab = getTableau().getHtml();
/* 1185 */       tab1 = getTableau().getHtmlPDF();
/* 1186 */     } catch (Exception e) {
/* 1187 */       e.printStackTrace();
/*      */     } 
/* 1189 */     String awhere = " AND " + CGenUtil.makeWhere(getBase()) + CGenUtil.makeWhereIntervalle(this.colInt, this.valInt) + getAWhere().replace('"', '\'');
/* 1190 */     String temp = "";
/*      */     
/* 1192 */     temp = temp + "<div class='row'>";
/*      */     
/* 1194 */     temp = temp + "<div class='col-md-12 d-flex gap-2 toggle-button-export-container' style='margin-bottom: 25px;'>";
/*      */     
/* 1196 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"xls\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/excel file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .xls</h5>                 <p class='Body12pxRegular'>Compatible avec Microsoft Excel et autres tableurs.</p>             </div>\n      </label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1208 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"csv\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/csv file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .csv</h5>                 <p class='Body12pxRegular'>Parfait pour l&#x27importation dans des bases de donn&eacute;es.</p>             </div>\n      </label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1220 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"xml\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/xml file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .xml</h5>                 <p class='Body12pxRegular'>Recommand&eacute; pour les &eacute;changes de donn&eacute;es entre syst&egrave;mes.</p>             </div>\n      </label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1232 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"pdf\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/pdf file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .pdf</h5>                 <p class='Body12pxRegular'>Id&eacute;al pour l&#x27impression ou le partage de rapports. Contenu non modifiable.</p>             </div>\n      </label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1243 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1246 */     temp = temp + "<div class='row m-0' >";
/*      */     
/* 1248 */     temp = temp + "<div class='col-md-8'>";
/* 1249 */     temp = temp + "<label class='Body14pxRegular' for='donnee'>S&eacute;lectionnez les donn&eacute;es &agrave; exporter : </label>";
/*      */     
/* 1251 */     temp = temp + "<div class='d-flex gap-2' >";
/*      */     
/* 1253 */     temp = temp + "<label class=\"toggle-button-export pages\">\n   <input type=\"radio\" name=\"donnee\" value=\"0\">\n   <div class=\"checkbox\">\n     <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n   </div>\n   <div class=\"d-flex\" style='flex-direction:column' >\n     <h6 class='Body14pxSemiBold'>Page actuelle</h6>   </div>\n</label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1264 */     temp = temp + "<label class=\"toggle-button-export pages\">\n   <input type=\"radio\" name=\"donnee\" value=\"1\">\n   <div class=\"checkbox\">\n     <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n   </div>\n   <div class=\"d-flex\" style='flex-direction:column' >\n     <h6 class='Body14pxSemiBold'>Tous les donn&eacute;es</h6>   </div>\n</label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1275 */     temp = temp + "</div>";
/*      */     
/* 1277 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1280 */     temp = temp + "<div class='col-md-4 orientation-section' id=\"orientation-section\">";
/*      */     
/* 1282 */     temp = temp + "<label class='Body14pxRegular' for='donnee'>Orientation (PDF uniquement) :</label>";
/* 1283 */     temp = temp + "<div class='d-flex gap-2' >";
/*      */     
/* 1285 */     temp = temp + "<label class=\"toggle-button-export orientation\">\n  <input type=\"radio\" name=\"landscape\" value=\"0\">\n     <div class=\"checkbox d-none\">\n       <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n     </div>\n     <div class=\"d-flex\">\n        <i class='material-symbols-rounded'>crop_portrait</i>\n        <p class='Body14pxSemiBold'>Portrait</p>\n     </div>\n</label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1296 */     temp = temp + "<label class=\"toggle-button-export orientation\">\n  <input type=\"radio\" name=\"landscape\" value=\"1\">\n     <div class=\"checkbox d-none\">\n       <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n     </div>\n     <div class=\"d-flex\">\n        <i class='material-symbols-rounded'>crop_landscape</i>\n        <p class='Body14pxSemiBold'>Paysage</p>\n     </div>\n</label>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1307 */     temp = temp + "</div>";
/*      */     
/* 1309 */     temp = temp + "</div>";
/*      */     
/* 1311 */     temp = temp + "</div>";
/*      */     
/* 1313 */     if (getTableau().getExpxml() != null) {
/* 1314 */       String valXml = getTableau().getExpxml();
/* 1315 */       if (valXml.startsWith("null")) {
/* 1316 */         valXml = valXml.substring(4).trim();
/*      */       }
/*      */       
/* 1319 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + valXml.replace('"', '*') + "\" />";
/* 1320 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 1321 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + awhere + "\" />";
/* 1322 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*').replace("'", " ").replace("\"", " ") + "\" />";
/* 1323 */       temp = temp + "<input type=\"hidden\" name=\"entete\" value=\"" + Utilitaire.tabToString(getTableau().getLibeEntete(), "", ";") + "\" />";
/* 1324 */       temp = temp + "<input type=\"hidden\" name=\"entetelibelle\" value=\"" + Utilitaire.tabToString(getTableau().getLibelleAffiche(), "", ";") + "\" />";
/*      */     } 
/* 1326 */     int sommeId = Utilitaire.estIlDedans("montant", getColSomme());
/* 1327 */     if (sommeId > -1) {
/* 1328 */       temp = temp + "<input type=\"hidden\" name=\"nombreEncours\" value=\"" + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[(getColSomme()).length]) + "\" />";
/* 1329 */       double test = this.rs.getSommeEtNombre()[sommeId];
/* 1330 */       String testEnString = Utilitaire.enleverExponentielleDouble(test);
/* 1331 */       temp = temp + "<input type=\"hidden\" name=\"recap\" value=\"" + testEnString + "\" />";
/*      */     } 
/*      */ 
/*      */     
/* 1335 */     Gson gson = new Gson();
/* 1336 */     String rawRequete = (getCritere() != null) ? getCritere().getRequete() : null;
/* 1337 */     if (rawRequete == null || rawRequete.trim().isEmpty() || rawRequete.equalsIgnoreCase("null")) {
/* 1338 */       rawRequete = "SELECT * FROM " + getBase().getNomTable() + " WHERE 1=1 " + ((getAWhere() != null) ? getAWhere() : "");
/*      */     }
/* 1340 */     String requete = StringEscapeUtils.escapeHtml4(rawRequete);
/* 1341 */     temp = temp + "<input type=\"hidden\" name=\"requete\" value=\"" + requete + "\" />";
/* 1342 */     temp = temp + getInputCleExport();
/* 1343 */     temp = temp + "<input type=\"hidden\" name=\"nomTable\" value=\"" + getBase().getNomTable() + "\" />";
/*      */     
/* 1345 */     String titreExport = (getTitre() != null && !getTitre().trim().isEmpty() && !getTitre().equalsIgnoreCase("null")) ? getTitre().trim() : ((getBase() != null && getBase().getNomTable() != null) ? getBase().getNomTable() : "Export");
/* 1346 */     temp = temp + "<input type=\"hidden\" name=\"titre\" value=\"" + StringEscapeUtils.escapeHtml4(titreExport) + "\" />";
/* 1347 */     temp = temp + "<input type=\"hidden\" name=\"className\" value=\"" + getBase().getClassName() + "\" />";
/* 1348 */     String[] cols = (getTableauAfficheDefaut() != null) ? getTableauAfficheDefaut() : getTableauAffiche();
/* 1349 */     if (cols == null || cols.length == 0) {
/* 1350 */       cols = (getTableau() != null) ? getTableau().getLibeEntete() : null;
/*      */     }
/*      */     
/* 1353 */     temp = temp + "<input type='hidden' name='colonneExcel' value='" + gson.toJson(cols) + "' />";
/* 1354 */     temp = temp + "<input type='hidden' name='libColonneExcel' value='" + gson.toJson(getTableau().getLibelleAffiche()) + "' />";
/*      */     
/* 1356 */     temp = temp + "</div>";
/* 1357 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBasPageTemplate() throws Exception {
/* 1368 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1369 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1370 */     String contextPath = getReq().getContextPath();
/* 1371 */     String retour = "";
/* 1372 */     if ((getListe()).length == 0) {
/* 1373 */       return retour;
/*      */     }
/*      */ 
/*      */     
/* 1377 */     retour = retour + "<div class=\" pagination-bas-page \">";
/* 1378 */     retour = retour + getHtmlSelectNpp();
/* 1379 */     retour = retour + "<h3 class=\"Body12pxRegular pagination-title m-0 \" multi-lang>" + getNbObject() + "</h3>";
/* 1380 */     retour = retour + getTableau().getPagination();
/* 1381 */     retour = retour + "</div>";
/*      */ 
/*      */ 
/*      */     
/* 1385 */     retour = retour + "<div class=\"modal fade\" id=\"exporter\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"filtreColonnneTitle\" aria-hidden=\"true\">\r\n  <div class=\"modal-dialog modal-dialog-centered\" role=\"document\">\r\n    <div style=\"border-radius: 16px;padding:15px;\" class=\"modal-content\">\r\n      <div class=\"modal-body\">\r\n";
/*      */ 
/*      */ 
/*      */     
/* 1389 */     retour = retour + "<form action=\"" + contextPath + "/download\" method=\"post\">";
/* 1390 */     retour = retour + "<div class='box cardsearch' id='pagerecherche'>   <div class=\"box-body\">\r\n";
/*      */     
/* 1392 */     retour = retour + "     <h3 class='h520pxSemibold m-0' multi-lang>Exportation des donn&eacute;es</h3>\r\n";
/* 1393 */     retour = retour + "     <h4 class='Body14pxRegular' multi-lang>S&eacute;lectionnez le type de fichier dans lequel vous souhaitez exporter vos donn&eacute;es.</h4>\r\n";
/*      */     
/* 1395 */     retour = retour + getDownloadFormTemplate();
/*      */     
/* 1397 */     retour = retour + "</div>\r\n<div class='box-footer borderless' ><input type='submit' value='T&eacute;l&eacute;charger le fichier' type='submit' class='btn btn-primary pull-right' style='margin-left:8px' /><input type='reset' value='Annuler' type='submit' class='btn btn-secondary pull-right' data-dismiss=\"modal\" /></div>    </div>\r\n <button class='btn-exit' data-dismiss=\"modal\" type='button'><i class='fa fa-close'></i></button>     </form>\r\n    </div>\r\n    </div>\r\n  </div>\r\n</div>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1412 */     retour = retour + "<script>";
/* 1413 */     retour = retour + "document.addEventListener('DOMContentLoaded', function() {\n    // SÃ©lection des diffÃ©rents groupes de toggle buttons\n    const formatButtons = Array.from(document.querySelectorAll('.export-card'));\n    const dataButtons = Array.from(document.querySelectorAll('.pages'));\n    const orientationButtons = Array.from(document.querySelectorAll('.orientation'));\n    const orientationSection = document.querySelector('#orientation-section'); // La section orientation\n\n    // Fonction pour activer un bouton dans un groupe\n    function activateButton(buttons, value) {\n        buttons.forEach(btn => {\n            const input = btn.querySelector('input');\n            if (input && input.value === value) {\n                btn.classList.add('active');\n                input.checked = true;\n            } else {\n                btn.classList.remove('active');\n                if (input) input.checked = false;\n            }\n        });\n    }\n\n    // Fonction pour gÃ©rer l'affichage de la section orientation\n    function updateOrientationVisibility() {\n        const activeFormat = formatButtons.find(b => b.classList.contains('active'));\n        if (activeFormat) {\n            const input = activeFormat.querySelector('input[name=\"ext\"]');\n            const isPDF = input && input.value === 'pdf';\n            \n            if (orientationSection) {\n                orientationSection.style.display = isPDF ? 'block' : 'none';\n            }\n        }\n    }\n\n    // Initialisation : activer les valeurs par dÃ©faut selon le design\n    activateButton(formatButtons, 'xml');  // Format XML par dÃ©faut\n    activateButton(dataButtons, '0');      // Page actuelle par dÃ©faut\n    activateButton(orientationButtons, '0'); // Portrait par dÃ©faut\n\n    // Gestion des clics sur les formats\n    formatButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"ext\"]');\n            if (input) {\n                formatButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"ext\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n                updateOrientationVisibility();\n            }\n        });\n    });\n\n    // Gestion des clics sur les donnÃ©es\n    dataButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"donnee\"]');\n            if (input) {\n                dataButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"donnee\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n            }\n        });\n    });\n\n    // Gestion des clics sur l'orientation\n    orientationButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"landscape\"]');\n            if (input) {\n                orientationButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"landscape\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n            }\n        });\n    });\n\n    // Appel initial pour gÃ©rer la visibilitÃ© de l'orientation\n    updateOrientationVisibility();\n});";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1507 */     retour = retour + "</script>";
/*      */ 
/*      */     
/* 1510 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBasPageOnglet() throws Exception {
/* 1520 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1521 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 1523 */     String retour = "";
/* 1524 */     retour = retour + "<div style=\"padding: 5px 0px 10px 0px;\">";
/* 1525 */     retour = retour + "<div class=\"col-md-12 page-page-container onglet \">";
/*      */     
/* 1527 */     retour = retour + "<div class=\" pagination-bas-page col-offset-md-6 \">";
/* 1528 */     retour = retour + "<h3 class=\"box-title cardtitle fontinter\" align=\"left\"> <span style=\"color: #686868;font-size: 18px;font-weight: 400;font-family: 'Inter', sans-serif;display:flex;align-items:center;\">" + getNbObject() + "</span></h3>";
/* 1529 */     retour = retour + getTableau().getPagination();
/* 1530 */     retour = retour + "</div>";
/*      */     
/* 1532 */     retour = retour + "</div>";
/* 1533 */     retour = retour + "</div>";
/*      */ 
/*      */     
/* 1536 */     return retour;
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
/*      */   public String getBasPagee() {
/* 1548 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1549 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 1551 */     String retour = "";
/* 1552 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center width='100%'>";
/* 1553 */     retour = retour + "<tr><td height=25><b>" + RB.getString("nbresultat") + " :</b> " + Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[getNombreColonneSomme()])) + "</td><td align='right'><strong>page</strong> " + getNumPage() + " <b>sur</b> " + getNombrePage() + "</td>";
/* 1554 */     retour = retour + "</tr>";
/* 1555 */     retour = retour + "<tr>";
/* 1556 */     retour = retour + "<td width=50% valign='top' height=25>";
/* 1557 */     if (getNumPage() > 1) {
/* 1558 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getNppLien() + getApresLienPage() + "&champReturn=" + getReq().getParameter("champReturn") + ">&lt;&lt;" + RB.getString("pageprecedente") + "</a>";
/*      */     }
/* 1560 */     retour = retour + "</td>";
/* 1561 */     retour = retour + "<td width=50% align=right>";
/* 1562 */     if (getNumPage() < getNombrePage()) {
/* 1563 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getNppLien() + getApresLienPage() + "&champReturn=" + getReq().getParameter("champReturn") + ">" + RB.getString("pagesuivante") + "&gt;&gt;</a>";
/*      */     }
/* 1565 */     retour = retour + "</td>";
/* 1566 */     retour = retour + "</tr>";
/* 1567 */     retour = retour + "</table>";
/* 1568 */     return retour;
/*      */   }
/*      */   
/*      */   public void setApres(String apres) {
/* 1572 */     this.apres = apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApres() {
/* 1580 */     if (this.apres == null || this.apres.isEmpty()) {
/* 1581 */       this.apres = getReq().getQueryString().split("&")[0].split("=")[1];
/*      */     }
/* 1583 */     return this.apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAWhere() {
/* 1590 */     return this.aWhere;
/*      */   }
/*      */   
/*      */   public void setAWhere(String aWhere) {
/* 1594 */     this.aWhere = aWhere;
/*      */   }
/*      */   
/*      */   public String getMultipleAwhere() {
/* 1598 */     return this.multipleAwhere;
/*      */   }
/*      */   
/*      */   public void setMultipleAwhere(String multipleAwhere) {
/* 1602 */     this.multipleAwhere = multipleAwhere;
/*      */   }
/*      */   
/*      */   public void setApresLienPage(String apresLienPage) {
/* 1606 */     this.apresLienPage = apresLienPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApresLienPage() {
/* 1613 */     return this.apresLienPage;
/*      */   }
/*      */   
/*      */   public void setNpp(int npp) {
/* 1617 */     this.nppParDefautJsp = Math.max(npp, 0);
/*      */     
/* 1619 */     synchroniserNppDansFormulaire();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNpp() {
/* 1626 */     return this.npp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void appliquerNppDepuisRequete() {
/* 1636 */     this.npp = getNppParDefaut();
/* 1637 */     if (getReq() != null) {
/* 1638 */       String valeurDemandee = getReq().getParameter("npp");
/* 1639 */       if (valeurDemandee != null && !valeurDemandee.trim().isEmpty()) {
/*      */         try {
/* 1641 */           int valeur = Integer.parseInt(valeurDemandee.trim());
/* 1642 */           if (estChoixNppStandard(valeur) || valeur == getNppParDefaut()) {
/* 1643 */             this.npp = valeur;
/*      */           }
/* 1645 */         } catch (NumberFormatException e) {
/* 1646 */           e.printStackTrace();
/* 1647 */           throw new RuntimeException("Erreur appliquerNppDepuisRequete: " + e.getMessage());
/*      */         } 
/*      */       }
/*      */     } 
/* 1651 */     synchroniserNppDansFormulaire();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void synchroniserNppDansFormulaire() {
/* 1658 */     if (this.formu != null) {
/* 1659 */       this.formu.setHtmlChampCacheSupplementaire("<input type=\"hidden\" name=\"npp\" value=\"" + 
/* 1660 */           getValeurNppParametre() + "\" data-apj-npp-hidden>");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean estChoixNppStandard(int valeur) {
/* 1668 */     for (int choix : NPP_CHOIX) {
/* 1669 */       if (choix == valeur) {
/* 1670 */         return true;
/*      */       }
/*      */     } 
/* 1673 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int getNppParDefaut() {
/* 1684 */     return this.nppParDefautJsp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   int getNppEffectif() {
/* 1691 */     return (this.npp > 0) ? this.npp : getNppParDefaut();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getValeurNppParametre() {
/* 1698 */     return String.valueOf(getNppEffectif());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getNppLien() {
/* 1705 */     return "&npp=" + getValeurNppParametre();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getLienChangementNpp() {
/* 1712 */     return getLien() + "?but=" + getApres() + "&recap=" + 
/* 1713 */       getFormu().getRecapcheck() + "&premier=" + 
/* 1714 */       getPremier() + "&numPag=1" + 
/*      */       
/* 1716 */       getApresLienPage() + this.formu
/* 1717 */       .getListeCritereStringCheckbox(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   String getHtmlSelectNpp() {
/* 1724 */     LinkedHashSet<Integer> choix = new LinkedHashSet<>();
/* 1725 */     int nppParDefaut = getNppParDefaut();
/* 1726 */     if (!estChoixNppStandard(nppParDefaut)) {
/* 1727 */       choix.add(Integer.valueOf(nppParDefaut));
/*      */     }
/* 1729 */     for (int valeur : NPP_CHOIX) {
/* 1730 */       choix.add(Integer.valueOf(valeur));
/*      */     }
/*      */     
/* 1733 */     String valeurSelectionnee = getValeurNppParametre();
/* 1734 */     String lien = StringEscapeUtils.escapeHtml4(getLienChangementNpp());
/* 1735 */     StringBuilder html = new StringBuilder();
/* 1736 */     html.append("<label class=\"apj-npp-control\" data-apj-npp-control>")
/* 1737 */       .append("<span class=\"apj-npp-label\" multi-lang>R&eacute;sultats par page</span>")
/* 1738 */       .append("<select class=\"apj-npp-select\" name=\"npp\" aria-label=\"Nombre de r&eacute;sultats par page\" data-apj-npp-url=\"")
/* 1739 */       .append(lien)
/* 1740 */       .append("\" onchange=\"window.location.href=this.getAttribute('data-apj-npp-url')+'&amp;npp='+encodeURIComponent(this.value)\">");
/*      */     
/* 1742 */     for (Integer valeur : choix) {
/* 1743 */       String valeurTexte = String.valueOf(valeur);
/* 1744 */       html.append("<option value=\"").append(valeurTexte).append("\"");
/* 1745 */       if (valeurTexte.equals(valeurSelectionnee)) {
/* 1746 */         html.append(" selected=\"selected\"");
/*      */       }
/* 1748 */       html.append(">").append(valeurTexte).append("</option>");
/*      */     } 
/*      */     
/* 1751 */     html.append("</select></label>");
/* 1752 */     return html.toString();
/*      */   }
/*      */   
/*      */   public void setTableauAffiche(String[] tableauAffiche) {
/* 1756 */     this.tableauAffiche = tableauAffiche;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNbTableauAffiche() {
/* 1763 */     return this.nbTableauAffiche;
/*      */   }
/*      */   
/*      */   public void setNbTableauAffiche(int nbTableauAffiche) {
/* 1767 */     this.nbTableauAffiche = nbTableauAffiche;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDownloadForm() throws Exception {
/* 1775 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1776 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1777 */     String contextPath = getReq().getContextPath();
/* 1778 */     String tab = "";
/* 1779 */     String tab1 = "";
/*      */     try {
/* 1781 */       tab = getTableau().getHtml();
/* 1782 */       tab1 = getTableau().getHtmlPDF();
/* 1783 */     } catch (Exception e) {
/* 1784 */       e.printStackTrace();
/*      */     } 
/* 1786 */     String awhere = " AND " + CGenUtil.makeWhere(getBase()) + CGenUtil.makeWhereIntervalle(this.colInt, this.valInt) + getAWhere().replace('"', '\'');
/* 1787 */     String temp = "";
/* 1788 */     temp = temp + "<div class='row'>";
/* 1789 */     temp = temp + "<div class='row col-md-12'>";
/*      */     
/* 1791 */     temp = temp + "<div class='box box-solid '>";
/* 1792 */     temp = temp + "<div style='background-color:" + ConstanteAffichage.couleurPrimaire + "; color:white;'class='box-header with-border'>";
/* 1793 */     temp = temp + "<h3 class='box-title'>" + RB.getString("exporter") + "</h3>";
/* 1794 */     temp = temp + "<div class='box-tools pull-right'><button data-original-title='Collapse' class='btn btn-box-tool' data-widget='collapse' data-toggle='tooltip' title=''><i class='fa fa-plus'></i></button> </div>";
/* 1795 */     temp = temp + "</div>";
/* 1796 */     temp = temp + "<div class='box-body'>";
/* 1797 */     temp = temp + "<form action=\"" + contextPath + "/download\" method=\"post\">";
/* 1798 */     temp = temp + "<table id='export'>";
/* 1799 */     temp = temp + "<tr>";
/* 1800 */     temp = temp + "<th colspan='4'><h3 class='box-title'>" + RB.getString("format") + "</h3></th>";
/* 1801 */     temp = temp + "<th colspan='2'><h3 class='box-title'>" + RB.getString("donneeexport") + "</h3></th>";
/* 1802 */     temp = temp + "<th colspan='2'><h3 class='box-title'><strong>LANDSCAPE</strong>(pour pdf)</h3></th>";
/* 1803 */     temp = temp + "<th></th>";
/* 1804 */     temp = temp + "</tr>";
/* 1805 */     temp = temp + "<tr>";
/* 1806 */     temp = temp + "<td>";
/* 1807 */     temp = temp + "<img src='" + contextPath + "/dist/img/csv_text.png'>";
/* 1808 */     temp = temp + "<input type='radio' name='ext' value='csv' checked='checked' />";
/* 1809 */     temp = temp + "</td>";
/* 1810 */     temp = temp + "<td>";
/* 1811 */     temp = temp + "<img src='" + contextPath + "/dist/img/file_xls.png'>";
/* 1812 */     temp = temp + "<input type='radio' name='ext' value='xls' />";
/* 1813 */     temp = temp + "</td>";
/* 1814 */     temp = temp + "<td>";
/* 1815 */     temp = temp + "<img src='" + contextPath + "/dist/img/file_xml.png'>";
/* 1816 */     temp = temp + "<input type='radio' name='ext' value='xml' />";
/* 1817 */     temp = temp + "</td>";
/* 1818 */     temp = temp + "<td>";
/* 1819 */     temp = temp + "<img src='" + contextPath + "/dist/img/file_pdf.png'>";
/* 1820 */     temp = temp + "<input type='radio' name='ext' value='pdf' />";
/* 1821 */     temp = temp + "</td>";
/* 1822 */     temp = temp + "<td>";
/* 1823 */     temp = temp + "<label for='donnee'>" + RB.getString("pageencours") + " </label>";
/* 1824 */     temp = temp + "<input type='radio' name='donnee' value=\"0\" checked='checked' />";
/* 1825 */     temp = temp + "</td>";
/* 1826 */     temp = temp + "<td>";
/* 1827 */     temp = temp + "<label for='donnee'>" + RB.getString("toutes") + " </label>";
/* 1828 */     temp = temp + "<input type='radio' name='donnee' value=\"1\" />";
/* 1829 */     temp = temp + "</td>";
/* 1830 */     temp = temp + "<td>";
/* 1831 */     temp = temp + "<label for='landscape'>Portrait</label>";
/* 1832 */     temp = temp + "<input type='radio' name='landscape' value=\"0\" checked='checked' />";
/* 1833 */     temp = temp + "</td>";
/* 1834 */     temp = temp + "<td>";
/* 1835 */     temp = temp + "<label for='landscape'>Paysage</label>";
/* 1836 */     temp = temp + "<input type='radio' name='landscape' value=\"1\" />";
/* 1837 */     temp = temp + "</td>";
/* 1838 */     temp = temp + "<td>";
/* 1839 */     if (getTableau().getExpxml() != null) {
/* 1840 */       String valXml = getTableau().getExpxml();
/* 1841 */       if (valXml.startsWith("null")) {
/* 1842 */         valXml = valXml.substring(4).trim();
/*      */       }
/*      */       
/* 1845 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + valXml.replace('"', '*') + "\" />";
/* 1846 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 1847 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + awhere + "\" />";
/* 1848 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*').replace("'", " ").replace("\"", " ") + "\" />";
/* 1849 */       temp = temp + "<input type=\"hidden\" name=\"entete\" value=\"" + Utilitaire.tabToString(getTableau().getLibeEntete(), "", ";") + "\" />";
/* 1850 */       temp = temp + "<input type=\"hidden\" name=\"entetelibelle\" value=\"" + Utilitaire.tabToString(getTableau().getLibelleAffiche(), "", ";") + "\" />";
/*      */     } 
/* 1852 */     int sommeId = Utilitaire.estIlDedans("montant", getColSomme());
/* 1853 */     if (sommeId > -1) {
/* 1854 */       temp = temp + "<input type=\"hidden\" name=\"nombreEncours\" value=\"" + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[(getColSomme()).length]) + "\" />";
/* 1855 */       double test = this.rs.getSommeEtNombre()[sommeId];
/* 1856 */       String testEnString = Utilitaire.enleverExponentielleDouble(test);
/* 1857 */       temp = temp + "<input type=\"hidden\" name=\"recap\" value=\"" + testEnString + "\" />";
/*      */     } 
/* 1859 */     Gson gson = new Gson();
/* 1860 */     String requete = StringEscapeUtils.escapeHtml4(getCritere().getRequete());
/* 1861 */     temp = temp + "<input type=\"hidden\" name=\"requete\" value=\"" + requete + "\" />";
/* 1862 */     temp = temp + getInputCleExport();
/* 1863 */     temp = temp + "<input type=\"hidden\" name=\"nomTable\" value=\"" + getBase().getNomTable() + "\" />";
/* 1864 */     temp = temp + "<input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\" />";
/* 1865 */     temp = temp + "<input type=\"hidden\" name=\"className\" value=\"" + getBase().getClassName() + "\" />";
/* 1866 */     temp = temp + "<input type='hidden' name='colonneExcel' value='" + gson.toJson(getTableauAfficheDefaut()) + "' />";
/* 1867 */     temp = temp + "<input type='hidden' name='libColonneExcel' value='" + gson.toJson(getTableau().getLibelleAffiche()) + "' />";
/* 1868 */     temp = temp + "<input type='submit' value='" + RB.getString("exporter") + "' class='btn btn-default' />";
/* 1869 */     temp = temp + "<input type='hidden' name='titre' value='" + getTitre() + "' />";
/* 1870 */     temp = temp + "</td>";
/* 1871 */     temp = temp + "</tr>";
/* 1872 */     temp = temp + "</table>";
/* 1873 */     temp = temp + "</form>";
/* 1874 */     temp = temp + "</div>";
/* 1875 */     temp = temp + "</div>";
/* 1876 */     temp = temp + "</div>";
/* 1877 */     temp = temp + "</div>";
/* 1878 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getTableauAffiche() {
/* 1889 */     return this.tableauAfficheDefaut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getTableauAfficheDefaut() {
/* 1897 */     return this.tableauAfficheDefaut;
/*      */   }
/*      */   
/*      */   public void setTableauAfficheDefaut(String[] tableauAfficheDefaut) {
/* 1901 */     this.tableauAfficheDefaut = tableauAfficheDefaut;
/*      */   }
/*      */   
/*      */   public String getCritereHttp() {
/* 1905 */     return this.critereHttp;
/*      */   }
/*      */   
/*      */   public void setCritereHttp(String critereHttp) {
/* 1909 */     this.critereHttp = critereHttp;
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
/*      */   public PageRecherche(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff) throws Exception {
/* 1923 */     setBase(o);
/*      */     
/* 1925 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 1926 */     setReq(req);
/* 1927 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/* 1928 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/* 1930 */     this.formu = new Formulaire();
/* 1931 */     this.formu.setObjet(getBase());
/* 1932 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/* 1933 */     setNbTableauAffiche(tabAff.length);
/* 1934 */     setTableauAfficheDefaut(tabAff);
/* 1935 */     makeTableauAffiche();
/* 1936 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
/*      */   }
/*      */   
/*      */   public String getPagination() throws Exception {
/* 1940 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1941 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1942 */     String formLien = getApres() + getCritereHttp();
/*      */     
/* 1944 */     String retour = "";
/*      */     
/* 1946 */     int maxPageAffiche = 2;
/* 1947 */     int startPage = Math.max(1, getNumPage() - maxPageAffiche);
/* 1948 */     int endPage = Math.min(getNombrePage(), getNumPage() + maxPageAffiche);
/*      */ 
/*      */ 
/*      */     
/* 1952 */     retour = retour + "<div class=\"pagination d-flex justify-content-between align-items-center \">\n                <div class=\"number \" multi-lang>\n                    " + (getListe()).length + " r&eacute;sultats sur " + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[getNombreColonneSomme()]) + "\n                </div>\n                <div class=\"page d-flex justify-content-around \">\n";
/*      */ 
/*      */     
/* 1955 */     if (getNumPage() > 1) {
/* 1956 */       retour = retour + "<div class=\"btn pagination-apj nav-btn \"><a href=" + getLien() + "?but=" + formLien + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + "><i class=\"fas fa-chevron-left\"></i></a></div>\n";
/*      */     }
/* 1958 */     if (startPage > 1) {
/* 1959 */       retour = retour + "<div class=\"btn pagination-apj\"><a href=" + getLien() + "?but=" + formLien + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf("1") + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + ">1</a></div>\n";
/* 1960 */       retour = retour + "<div class=\"btn pagination-apj \">...</div>\n";
/*      */     } 
/*      */     
/* 1963 */     for (int i = startPage; i <= endPage; i++) {
/* 1964 */       String current = (getNumPage() == i) ? "current-page" : "";
/* 1965 */       retour = retour + "<div class=\"btn pagination-apj " + current + "\"><a href=" + getLien() + "?but=" + formLien + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(i) + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + ">" + i + "</a></div>\n";
/*      */     } 
/* 1967 */     if (endPage < getNombrePage()) {
/* 1968 */       retour = retour + "<div class=\"btn pagination-apj \">...</div>\n";
/* 1969 */       retour = retour + "<div class=\"btn pagination-apj \"><a href=" + getLien() + "?but=" + formLien + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNombrePage()) + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + ">" + getNombrePage() + "</a></div>\n";
/*      */     } 
/* 1971 */     if (getNumPage() < getNombrePage()) {
/* 1972 */       retour = retour + "<div class=\"btn pagination-apj nav-btn \"><a href=" + getLien() + "?but=" + formLien + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getNppLien() + getApresLienPage() + this.formu.getListeCritereString() + "><i class=\"fas fa-chevron-right\"></i></a></div>\n";
/*      */     }
/* 1974 */     retour = retour + "</div></div>";
/* 1975 */     return retour;
/*      */   }
/*      */   
/*      */   public String getBouttonExport() throws Exception {
/* 1979 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1980 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1981 */     String contextPath = getReq().getContextPath();
/* 1982 */     String tab = "";
/* 1983 */     String tab1 = "";
/*      */     try {
/* 1985 */       tab1 = getTableau().getHtmlPDF();
/* 1986 */     } catch (Exception e) {
/* 1987 */       e.printStackTrace();
/*      */     } 
/* 1989 */     String awhere = " AND " + CGenUtil.makeWhere(getBase()) + CGenUtil.makeWhereIntervalle(this.colInt, this.valInt) + getAWhere().replace('"', '\'');
/* 1990 */     String temp = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2008 */     temp = temp + "<div id='sourceDiv' class=\"export-block inactive\">\n                    <h4 multi-lang>Exporter les donn&eacute;es</h4>\n                    <hr>\n                       <form action=\"" + contextPath + "/download\" method=\"post\">                    <div class=\"form-group\">\n                        <label for=\"\" multi-lang>Format</label>\n                        <select name='ext' id='ext' class=\"form-control\">\n                           <option value='csv' style=\"background-image: url('" + contextPath + "/dist/img/csv_text.png')\" selected><img src='" + contextPath + "/dist/img/csv_text.png' alt=\"logo\">CSV</option>\n                           <option value='xls' style=\"background-image: url('" + contextPath + "/dist/img/file_xls.png')\"><img src='" + contextPath + "/dist/img/file_xls.png' alt=\"logo\">XLS</option>\n                           <option value='xml' style=\"background-image: url('" + contextPath + "/dist/img/file_xml.png')\"><img src='" + contextPath + "/dist/img/file_xml.png' alt=\"logo\">XML</option>\n                           <option value='pdf' style=\"background-image: url('" + contextPath + "/dist/img/file_pdf.png')\"><img src='" + contextPath + "/dist/img/file_pdf.png' alt=\"logo\">PDF</option>\n                        </select>\n                    </div>\n                    <div class=\"form-group\">\n                        <label for=\"\" multi-lang>Donn&eacute;es &agrave; exporter</label>\n                        <select name='donnee' id='donnee' class=\"form-control\">\n                           <option value='0' selected multi-lang>" + RB.getString("pageencours") + "</option>\n                           <option value='1' multi-lang>" + RB.getString("toutes") + "</option>\n                       </select>\n                    </div>\n                    <div class=\"form-group\">\n                        <label for=\"\" multi-lang>Orientation</label>\n                    </div>\n                    <select name='landscape' id='landscape' class=\"form-control\">\n                        <option value='0' multi-lang>Portrait</option>\n                        <option value='1' multi-lang>Paysage</option>\n                    </select>\n";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2019 */     if (getTableau().getExpxml() != null) {
/* 2020 */       String valXml = getTableau().getExpxml();
/* 2021 */       if (valXml.startsWith("null")) {
/* 2022 */         valXml = valXml.substring(4).trim();
/*      */       }
/*      */       
/* 2025 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + valXml.replace('"', '*') + "\" />";
/* 2026 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 2027 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + awhere + "\" />";
/* 2028 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*').replace("'", " ").replace("\"", " ") + "\" />";
/* 2029 */       temp = temp + "<input type=\"hidden\" name=\"entete\" value=\"" + Utilitaire.tabToString(getTableau().getLibeEntete(), "", ";") + "\" />";
/* 2030 */       temp = temp + "<input type=\"hidden\" name=\"entetelibelle\" value=\"" + Utilitaire.tabToString(getTableau().getLibelleAffiche(), "", ";") + "\" />";
/*      */     } 
/* 2032 */     int sommeId = Utilitaire.estIlDedans("montant", getColSomme());
/* 2033 */     if (sommeId > -1) {
/* 2034 */       temp = temp + "<input type=\"hidden\" name=\"nombreEncours\" value=\"" + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[(getColSomme()).length]) + "\" />";
/* 2035 */       double test = this.rs.getSommeEtNombre()[sommeId];
/* 2036 */       String testEnString = Utilitaire.enleverExponentielleDouble(test);
/* 2037 */       temp = temp + "<input type=\"hidden\" name=\"recap\" value=\"" + testEnString + "\" />";
/*      */     } 
/* 2039 */     Gson gson = new Gson();
/* 2040 */     String requete = StringEscapeUtils.escapeHtml4(getCritere().getRequete());
/* 2041 */     temp = temp + "<input type=\"hidden\" name=\"requete\" value=\"" + requete + "\" />";
/* 2042 */     temp = temp + getInputCleExport();
/* 2043 */     temp = temp + "<input type=\"hidden\" name=\"nomTable\" value=\"" + getBase().getNomTable() + "\" />";
/* 2044 */     temp = temp + "<input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\" />";
/* 2045 */     temp = temp + "<input type=\"hidden\" name=\"className\" value=\"" + getBase().getClassName() + "\" />";
/* 2046 */     temp = temp + "<input type='hidden' name='colonneExcel' value='" + gson.toJson(getTableauAfficheDefaut()) + "' />";
/* 2047 */     temp = temp + "<input type='hidden' name='libColonneExcel' value='" + gson.toJson(getTableau().getLibelleAffiche()) + "' />";
/* 2048 */     temp = temp + "<div class=\"form-group d-flex mt-2 justify-content-center justify-items-center\">";
/* 2049 */     temp = temp + "<input type='submit' value='" + RB.getString("exporter") + "' class='btn btn-search' />";
/* 2050 */     temp = temp + "<input type='hidden' name='titre' value='" + getTitre() + "' />";
/* 2051 */     temp = temp + "</div></form></div>";
/* 2052 */     return temp;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlEnsemble() throws Exception {
/* 2057 */     String temp = "";
/* 2058 */     temp = temp + "<div class=\"result mt-5 \">";
/* 2059 */     temp = temp + "<div class=\"export-container mb-1\"><div class=\"btn btn-export \" onclick=\"exprt()\">\n                    <i class=\"fas fa-file-export\"></i> <span multi-lang>Exporter</span>\n                </div>";
/*      */ 
/*      */ 
/*      */     
/* 2063 */     temp = temp + "<div id='destinationDiv'></div></div>";
/* 2064 */     temp = temp + getTableau().getHtmlAvecOrdre();
/* 2065 */     temp = temp + getPagination();
/* 2066 */     temp = temp + getBouttonExport();
/* 2067 */     temp = temp + "</div>";
/*      */     
/* 2069 */     return temp;
/*      */   }
/*      */   
/*      */   public static void creerObjetPage(PageRecherche[] pr) throws Exception {
/* 2073 */     try (Connection con = (new UtilDB()).GetConn()) {
/* 2074 */       for (PageRecherche p : pr) {
/* 2075 */         p.creerObjetPage(new String[0], (String[])null, con);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setFormatTitre(String formatTitre) {
/* 2081 */     this.formatTitre = formatTitre;
/*      */   }
/*      */   
/*      */   public String getFormatTitre() {
/* 2085 */     return this.formatTitre;
/*      */   }
/*      */   
/*      */   public void setCssBoxExtraMobile(String cssBoxExtraMobile) {
/* 2089 */     this.cssBoxExtraMobile = cssBoxExtraMobile;
/*      */   }
/*      */   
/*      */   public String getCssBoxExtraMobile() {
/* 2093 */     return this.cssBoxExtraMobile;
/*      */   }
/*      */   
/*      */   public String getHtmlSearchMobile() {
/* 2097 */     return "    <div class=\"mobile__search-container mb-5\">\n        <div class=\"input-with-addons with-btn-left\">\n            <div class=\"btn btn-left\">\n                <i class=\"material-symbols-rounded\">search</i>\n            </div>\n            <input type=\"text\" class=\"form-control mobile__search-box\" />\n        </div>\n    </div>\n";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlInterfaceMobile() throws Exception {
/* 2108 */     if (Utilitaire.champNull(this.htmlMobile).isEmpty()) {
/* 2109 */       makeHtmlInterfaceMobile();
/*      */     }
/* 2111 */     return Utilitaire.champNull(this.htmlMobile).isEmpty() ? "<h2 class='no-data-msg' style='margin-left:0'>Aucune donnée disponible</h2>" : this.htmlMobile;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeHtmlInterfaceMobile() throws Exception {
/* 2117 */     ClassMAPTable[] liste = getListe();
/* 2118 */     if (liste == null || liste.length == 0) {
/* 2119 */       this.htmlMobile = "";
/*      */       return;
/*      */     } 
/* 2122 */     StringBuilder temp = new StringBuilder();
/* 2123 */     temp.append("<div class=\"search-result-container\">");
/* 2124 */     for (ClassMAPTable objet : liste) {
/* 2125 */       String classeBox = "search-result__box" + (Utilitaire.champNull(getCssBoxExtraMobile()).isEmpty() ? " client-box" : (" " + getCssBoxExtraMobile()));
/* 2126 */       String titreMobile = construireTitreMobile(objet);
/*      */       
/* 2128 */       StringBuilder recherche = new StringBuilder(Utilitaire.champNull(titreMobile));
/* 2129 */       String[] valeursAffichees = null;
/* 2130 */       if (getTableauAfficheDefaut() != null) {
/* 2131 */         valeursAffichees = new String[(getTableauAfficheDefaut()).length];
/* 2132 */         for (int j = 0; j < (getTableauAfficheDefaut()).length; j++) {
/* 2133 */           valeursAffichees[j] = formaterValeurChampMobile(objet, getTableauAfficheDefaut()[j]);
/* 2134 */           recherche.append(" ").append(Utilitaire.champNull(valeursAffichees[j]));
/*      */         } 
/*      */       } 
/*      */       
/* 2138 */       String valeurEtat = "";
/* 2139 */       if (!Utilitaire.champNull(getColonneEtat()).isEmpty()) {
/* 2140 */         valeurEtat = Utilitaire.champNull(formaterValeurChampMobile(objet, getColonneEtat()));
/* 2141 */         String texteEtat = valeurEtat.replaceAll("<[^>]*>", " ").trim();
/* 2142 */         recherche.append(" ").append(texteEtat);
/*      */       } 
/*      */       
/* 2145 */       boolean avecActions = actionsCarteVisibles(objet);
/* 2146 */       temp.append("<div class=\"").append(classeBox)
/* 2147 */         .append("\" data-search-value=\"")
/* 2148 */         .append(Utilitaire.champNull(recherche.toString()).replace("\"", "&quot;"))
/* 2149 */         .append("\"")
/* 2150 */         .append(avecActions ? " style=\"flex-wrap:wrap\"" : "")
/* 2151 */         .append(">");
/* 2152 */       if (getImageDefaut() != null) {
/* 2153 */         String valeurImage = formaterValeurChampMobile(objet, "image");
/* 2154 */         if (!Utilitaire.champNull(valeurImage).isEmpty()) {
/* 2155 */           valeurImage = "/dossier/async/" + valeurImage;
/*      */         } else {
/* 2157 */           valeurImage = getImageDefaut();
/*      */         } 
/* 2159 */         temp.append("<img src=\"").append(valeurImage)
/* 2160 */           .append("\" alt=\"item\" class=\"search-result__image\" onerror=\"this.onerror=null;this.src='")
/* 2161 */           .append(getImageDefaut())
/* 2162 */           .append("';\" />");
/*      */       } 
/* 2164 */       temp.append("<div class=\"search-result__details\">");
/*      */       
/* 2166 */       String classTitre = Utilitaire.champNull(getCssTitreExtraMobile()).isEmpty() ? "h617pxSemibold search-result__title m-0" : (" " + getCssTitreExtraMobile());
/* 2167 */       String classCol = Utilitaire.champNull(getCssColExtraMobile()).isEmpty() ? "Body14pxRegular m-0" : (" " + getCssColExtraMobile());
/* 2168 */       temp.append("<h3 class=\"").append(classTitre).append("\">").append(construireTitreMobile(objet)).append("</h3>");
/*      */       
/* 2170 */       if (getTableauAfficheDefaut() != null) {
/* 2171 */         for (int j = 0; j < (getTableauAfficheDefaut()).length; j++) {
/* 2172 */           String valeur = formaterValeurChampMobile(objet, getTableauAfficheDefaut()[j]);
/* 2173 */           String urlColonne = construireLienColonneMobile(objet, getTableauAfficheDefaut()[j]);
/* 2174 */           temp.append("<p class=\"").append(classCol).append("\">");
/* 2175 */           if (isVisibleColMobile()) {
/* 2176 */             temp.append(getTableau().getLibelleAffiche()[j]);
/* 2177 */             temp.append(": ");
/*      */           } 
/* 2179 */           temp.append("<span>");
/* 2180 */           if (urlColonne != null) {
/* 2181 */             temp.append("<a href=\"").append(StringEscapeUtils.escapeHtml4(urlColonne)).append("\">")
/* 2182 */               .append(Utilitaire.champNull(valeur)).append("</a>");
/*      */           } else {
/* 2184 */             temp.append(Utilitaire.champNull(valeur));
/*      */           } 
/* 2186 */           temp.append("</span></p>");
/*      */         } 
/* 2188 */         if (!Utilitaire.champNull(getColonneEtat()).isEmpty()) {
/* 2189 */           temp.append(valeurEtat);
/*      */         }
/*      */       } 
/* 2192 */       temp.append("</div>");
/* 2193 */       String lienFlecheCarte = construireLienFlecheMobile(objet);
/* 2194 */       if (lienFlecheCarte != null) {
/* 2195 */         temp.append("<a href=\"").append(StringEscapeUtils.escapeHtml4(lienFlecheCarte)).append("\" class=\"search-result__link\">");
/* 2196 */         temp.append("<i class=\"material-symbols-rounded\">arrow_forward_ios</i>");
/* 2197 */         temp.append("</a>");
/*      */       } 
/* 2199 */       temp.append(constuireBlocAjouterPanier(objet));
/* 2200 */       temp.append(construireBlocActionsCarte(objet));
/* 2201 */       temp.append("</div>");
/*      */     } 
/* 2203 */     temp.append("</div>");
/* 2204 */     this.htmlMobile = temp.toString();
/*      */   }
/*      */   
/*      */   private static String inputCache(String nom, Object valeur) {
/* 2208 */     return "<input type=\"hidden\" name=\"" + StringEscapeUtils.escapeHtml4(nom) + "\" value=\"" + ((valeur == null) ? "" : 
/* 2209 */       StringEscapeUtils.escapeHtml4(String.valueOf(valeur))) + "\">\n";
/*      */   }
/*      */ 
/*      */   
/*      */   private String construireInputsCachesPanier(ClassMAPTable objet) throws Exception {
/* 2214 */     StringBuilder html = new StringBuilder();
/* 2215 */     for (Map.Entry<String, String> e : this.paramsFixesPanier.entrySet()) {
/* 2216 */       html.append(inputCache(e.getKey(), e.getValue()));
/*      */     }
/* 2218 */     PageInsert pi = new PageInsert();
/* 2219 */     pi.setBase(objet);
/* 2220 */     pi.setReq(getReq());
/* 2221 */     pi.makeFormulaireUpt();
/* 2222 */     pi.getFormu().setDefaut(objet);
/*      */     
/* 2224 */     if (pi.getFormu() != null && pi.getFormu().getListeChamp() != null) {
/* 2225 */       if (getColInsertPanier() != null) {
/* 2226 */         for (String nomChamp : getColInsertPanier()) {
/* 2227 */           affichage.Champ c = pi.getFormu().getChamp(nomChamp);
/* 2228 */           html.append(inputCache(c.getNom(), c.getDefaut()));
/*      */         } 
/*      */       } else {
/* 2231 */         for (affichage.Champ c : pi.getFormu().getListeChamp()) {
/* 2232 */           html.append(inputCache(c.getNom(), c.getDefaut()));
/*      */         }
/*      */       } 
/*      */     }
/* 2236 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String constuireBlocAjouterPanier(ClassMAPTable objet) throws Exception {
/* 2240 */     String lien = getLienAjoutPanier();
/* 2241 */     if (Utilitaire.champNull(lien).isEmpty()) {
/* 2242 */       return "";
/*      */     }
/* 2244 */     StringBuilder h = new StringBuilder();
/* 2245 */     h.append("<form method=\"post\" class=\"d-flex w-100\" action=\"")
/* 2246 */       .append(StringEscapeUtils.escapeHtml4(lien)).append("\" ")
/* 2247 */       .append("onsubmit=\"var b=this.querySelector('.btn-action-mobile');if(b)b.disabled=true\">\n");
/* 2248 */     h.append(construireInputsCachesPanier(objet));
/*      */     
/* 2250 */     if (this.afficherQte) {
/* 2251 */       String valeur = this.qteDefaut;
/* 2252 */       if (!Utilitaire.champNull(this.colonneQte).isEmpty()) {
/* 2253 */         Object v = CGenUtil.getValeurFieldByMethod(objet, this.colonneQte);
/* 2254 */         if (v != null) valeur = String.valueOf(v); 
/*      */       } 
/* 2256 */       h.append("  <div class=\"input-with-addons with-btn-right with-btn-left\">\n")
/* 2257 */         .append("    <button type=\"button\" class=\"btn btn-secondary btn-left\"><i class=\"material-symbols-rounded\">remove</i></button>\n")
/* 2258 */         .append("    <input type=\"text\" name=\"").append(StringEscapeUtils.escapeHtml4(this.nomChampQte))
/* 2259 */         .append("\" class=\"form-control\" value=\"").append(StringEscapeUtils.escapeHtml4(valeur))
/* 2260 */         .append("\" inputmode=\"numeric\">\n")
/* 2261 */         .append("    <button type=\"button\" class=\"btn btn-secondary btn-right\"><i class=\"material-symbols-rounded\">add</i></button>\n")
/* 2262 */         .append("  </div>\n");
/*      */     } 
/*      */     
/* 2265 */     h.append("  <button type=\"submit\" class=\"").append(this.classeAction).append(" btn-action-mobile\">")
/* 2266 */       .append("<i class=\"material-symbols-rounded\">").append(this.iconeAction).append("</i>");
/* 2267 */     if (!Utilitaire.champNull(this.libelleAction).isEmpty()) {
/* 2268 */       h.append(" ").append(this.libelleAction);
/*      */     }
/* 2270 */     h.append("</button>\n</form>");
/* 2271 */     return h.toString();
/*      */   }
/*      */   
/*      */   private boolean actionsCarteVisibles(ClassMAPTable objet) {
/* 2275 */     if (this.boutonsCarte == null || this.boutonsCarte.isEmpty()) return false; 
/* 2276 */     for (BoutonCarte bouton : this.boutonsCarte) {
/* 2277 */       if (bouton.visible(objet)) {
/* 2278 */         return true;
/*      */       }
/*      */     } 
/* 2281 */     return false;
/*      */   }
/*      */   
/*      */   public String construireBlocActionsCarte(ClassMAPTable objet) throws Exception {
/* 2285 */     if (this.boutonsCarte == null || this.boutonsCarte.isEmpty()) return ""; 
/* 2286 */     if (!actionsCarteVisibles(objet)) return ""; 
/* 2287 */     StringBuilder h = new StringBuilder();
/* 2288 */     h.append("<div class=\"search-result__actions\" style=\"flex:0 0 100%;width:100%;")
/* 2289 */       .append("margin-top:-4px;padding-top:8px;border-top:1px solid var(--Border);overflow:hidden\">");
/* 2290 */     for (BoutonCarte b : this.boutonsCarte) {
/* 2291 */       if (b.visible(objet)) {
/* 2292 */         h.append(b.genererHtml(objet));
/*      */       }
/*      */     } 
/* 2295 */     h.append("</div>");
/* 2296 */     return h.toString();
/*      */   }
/*      */   
/*      */   private String construireTitreMobile(ClassMAPTable objet) throws Exception {
/* 2300 */     if (getFormatTitre() == null) {
/* 2301 */       return "";
/*      */     }
/* 2303 */     StringBuilder titre = new StringBuilder();
/* 2304 */     String format = getFormatTitre();
/* 2305 */     int i = 0;
/* 2306 */     while (i < format.length()) {
/* 2307 */       int debut = format.indexOf("{", i);
/* 2308 */       if (debut == -1) {
/* 2309 */         titre.append(format.substring(i));
/*      */         break;
/*      */       } 
/* 2312 */       titre.append(format.substring(i, debut));
/* 2313 */       int fin = format.indexOf("}", debut);
/* 2314 */       if (fin == -1) {
/* 2315 */         titre.append(format.substring(debut));
/*      */         break;
/*      */       } 
/* 2318 */       String nomChamp = format.substring(debut + 1, fin);
/* 2319 */       Object valeur = CGenUtil.getValeurFieldByMethod(objet, nomChamp);
/* 2320 */       titre.append((valeur == null) ? "" : String.valueOf(valeur));
/* 2321 */       i = fin + 1;
/*      */     } 
/* 2323 */     return titre.toString();
/*      */   }
/*      */   
/*      */   private String formaterValeurChampMobile(ClassMAPTable objet, String nomChamp) throws Exception {
/* 2327 */     bean.Champ c = ListeColonneTable.getChamp(objet, nomChamp);
/* 2328 */     Object valeurC = CGenUtil.getValeurFieldByMethod(objet, nomChamp);
/*      */     
/* 2330 */     if (valeurC == null && c == null)
/* 2331 */       return ""; 
/* 2332 */     if (valeurC != null && c == null) {
/* 2333 */       if (valeurC instanceof Number) {
/* 2334 */         return Utilitaire.formaterAr(String.valueOf(valeurC));
/*      */       }
/* 2336 */       return String.valueOf(valeurC);
/* 2337 */     }  if (c.getTypeJava().compareToIgnoreCase("double") == 0)
/* 2338 */       return Utilitaire.formaterAr(String.valueOf(valeurC)); 
/* 2339 */     if (c.getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 2340 */       return Utilitaire.formatterDaty((Date)valeurC);
/*      */     }
/* 2342 */     return String.valueOf(valeurC);
/*      */   }
/*      */ 
/*      */   
/*      */   private String construireUrlLienMobile(ClassMAPTable objet, String lien, String att, String colonneValeur) throws Exception {
/* 2347 */     if (Utilitaire.champNull(lien).isEmpty()) {
/* 2348 */       return null;
/*      */     }
/* 2350 */     Object valeur = CGenUtil.getValeurFieldByMethod(objet, colonneValeur);
/* 2351 */     if (valeur == null || String.valueOf(valeur).isEmpty()) {
/* 2352 */       return null;
/*      */     }
/* 2354 */     return lien + "&" + att + "=" + String.valueOf(valeur);
/*      */   }
/*      */   
/*      */   private String construireLienColonneMobile(ClassMAPTable objet, String nomColonne) throws Exception {
/* 2358 */     if (nomColonne == null || getTableau() == null) {
/* 2359 */       return null;
/*      */     }
/* 2361 */     String[] lien = getTableau().getLien();
/* 2362 */     String[] colonneLien = getTableau().getColonneLien();
/* 2363 */     String[] attLien = getTableau().getAttLien();
/* 2364 */     String[] valeurLien = getTableau().getValeurLien();
/* 2365 */     if (lien == null || colonneLien == null) {
/* 2366 */       return null;
/*      */     }
/* 2368 */     for (int k = 0; k < colonneLien.length; ) {
/* 2369 */       if (!nomColonne.equalsIgnoreCase(colonneLien[k])) {
/*      */         k++; continue;
/*      */       } 
/* 2372 */       if (k >= lien.length) {
/* 2373 */         return null;
/*      */       }
/* 2375 */       String att = colonneLien[k];
/* 2376 */       if (attLien != null && k < attLien.length && !Utilitaire.champNull(attLien[k]).isEmpty()) {
/* 2377 */         att = attLien[k];
/*      */       }
/* 2379 */       String colonneValeur = colonneLien[k];
/* 2380 */       if (valeurLien != null && k < valeurLien.length && !Utilitaire.champNull(valeurLien[k]).isEmpty()) {
/* 2381 */         colonneValeur = valeurLien[k];
/*      */       }
/* 2383 */       return construireUrlLienMobile(objet, lien[k], att, colonneValeur);
/*      */     } 
/* 2385 */     return null;
/*      */   }
/*      */   
/*      */   private String construireLienFlecheMobile(ClassMAPTable objet) throws Exception {
/* 2389 */     if (Utilitaire.champNull(this.lienFleche).isEmpty()) {
/* 2390 */       return null;
/*      */     }
/* 2392 */     if (Utilitaire.champNull(this.colonneValeurFleche).isEmpty()) {
/* 2393 */       return this.lienFleche;
/*      */     }
/* 2395 */     String att = this.attFleche;
/* 2396 */     if (Utilitaire.champNull(att).isEmpty()) {
/* 2397 */       att = this.colonneValeurFleche;
/*      */     }
/* 2399 */     return construireUrlLienMobile(objet, this.lienFleche, att, this.colonneValeurFleche);
/*      */   }
/*      */   
/*      */   public void ajouterParamPanier(String nom, String valeur) {
/* 2403 */     this.paramsFixesPanier.put(nom, valeur);
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageRecherche.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */