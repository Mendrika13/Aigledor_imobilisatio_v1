/*      */ package affichage;
/*      */ 
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ValeurEtiquette;
/*      */ import constante.ConstanteDashboard;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collection;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import javax.servlet.http.HttpServletRequest;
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
/*      */ public class DashboardGraph
/*      */ {
/*      */   private String icon;
/*      */   private String[] couleurs;
/*      */   private String backgroundColor;
/*      */   private PageRecherche pageRecherche;
/*      */   private PageRechercheGroupe pageRechercheGroupe;
/*      */   private DashboardGraphType type;
/*      */   private String html;
/*      */   private boolean avecDate;
/*      */   private String lienPage;
/*      */   private String canvasId;
/*      */   private int colSpan;
/*      */   private String[] colValeur;
/*      */   private String[] colAffiche;
/*      */   private String[] colCroisee;
/*      */   private boolean sansRecap;
/*      */   private String recap;
/*      */   private String dateColonne;
/*      */   private String titre;
/*      */   
/*      */   public Map<String, String> getCouleursMapping() {
/*   51 */     return this.couleursMapping;
/*      */   }
/*      */   private String lien; private String[] legendes; private boolean afficherLegende; private String positionLegende; private String orientation; private String ordre; private int limite; private String[] unite; private String[] typesDataset; private boolean multiAxes; private Map<String, String[]> dataChart; private int dynamicChartHeight; private int dynamicChartWidth; private int barHeightPx; private int chartPaddingPx; private int etat; private Map<String, String> couleursMapping; ClassMAPTable[] dataDirecteLigne; private DashboardPeriod periodeParDefaut;
/*      */   public void setCouleursMapping(Map<String, String> couleursMapping) {
/*   55 */     this.couleursMapping = couleursMapping;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public DashboardPeriod getPeriodeParDefaut() {
/*   61 */     return this.periodeParDefaut;
/*      */   }
/*      */   
/*      */   public void setPeriodeParDefaut(DashboardPeriod periodeParDefaut) {
/*   65 */     this.periodeParDefaut = periodeParDefaut;
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] getDataDirecteLigne() {
/*   69 */     if (this.dataDirecteLigne == null) {
/*   70 */       return getPageRecherche().getListe();
/*      */     }
/*   72 */     return this.dataDirecteLigne;
/*      */   }
/*      */   
/*      */   public void setDataDirecteLigne(ClassMAPTable[] dataDirecteLigne) {
/*   76 */     this.dataDirecteLigne = dataDirecteLigne;
/*      */   }
/*      */   
/*      */   public DashboardGraph() {
/*   80 */     setBackgroundColor(ConstanteDashboard.DEFAULT_GRAPH_BACKGROUND_COLOR);
/*   81 */     setType(DashboardGraphType.UNDEFINED);
/*   82 */     setCouleurs(ConstanteDashboard.DEFAULT_COLORS);
/*   83 */     setColSpan(4);
/*   84 */     setSansRecap(true);
/*   85 */     setAvecDate(true);
/*   86 */     setIcon("");
/*   87 */     setLienPage("#");
/*   88 */     setDateColonne("daty");
/*   89 */     setDynamicChartWidth(0);
/*   90 */     setDynamicChartHeight(300);
/*   91 */     setOrdre("");
/*   92 */     setOrientation("vertical");
/*   93 */     setPositionLegende("bottom");
/*   94 */     setAfficherLegende(true);
/*   95 */     setLimite(0);
/*   96 */     setMultiAxes(false);
/*   97 */     setBarHeightPx(28);
/*   98 */     setChartPaddingPx(80);
/*   99 */     setColCroisee(new String[0]);
/*  100 */     setPeriodeParDefaut(DashboardPeriod.MOIS);
/*      */   }
/*      */   
/*      */   public DashboardGraph(PageRecherche pageRecherche, String[] colValeur, String[] colAffiche, String[] legendes, DashboardGraphType type) {
/*  104 */     this();
/*  105 */     setColValeur(colValeur);
/*  106 */     setColAffiche(colAffiche);
/*  107 */     setPageRecherche(pageRecherche);
/*  108 */     setType(type);
/*  109 */     setLegendes(legendes);
/*      */   }
/*      */   
/*      */   public DashboardGraph(PageRechercheGroupe pageRecherche, String[] legendes, DashboardGraphType type) {
/*  113 */     this();
/*  114 */     setPageRechercheGroupe(pageRecherche);
/*  115 */     setType(type);
/*  116 */     setColAffiche(pageRecherche.getColGroupe());
/*  117 */     setLegendes(legendes);
/*  118 */     setColValeur(pageRecherche.getColSomme());
/*      */   }
/*      */   
/*      */   public DashboardGraph(ClassMAPTable base, HttpServletRequest request, String[] colValeur, String[] colAffiche, String[] legendes, int npp, String[] pourcentage, String dateColonne, DashboardGraphType type) throws Exception {
/*  122 */     this();
/*  123 */     String[] critere = new String[0];
/*  124 */     if (dateColonne != null && !dateColonne.isEmpty()) {
/*  125 */       critere = new String[] { dateColonne };
/*  126 */       setDateColonne(dateColonne);
/*  127 */       setAvecDate(true);
/*      */     } 
/*  129 */     PageRechercheGroupe pageRechercheGroupe = new PageRechercheGroupe(base, request, critere, critere, 4, colAffiche, colValeur, pourcentage, colAffiche.length, colValeur.length);
/*  130 */     pageRechercheGroupe.setNpp(npp);
/*  131 */     setPageRechercheGroupe(pageRechercheGroupe);
/*  132 */     setColValeur(colValeur);
/*  133 */     setLegendes(legendes);
/*  134 */     setColAffiche(colAffiche);
/*  135 */     setType(type);
/*      */   }
/*      */   
/*      */   public DashboardGraph(ClassMAPTable base, HttpServletRequest req, String[] colValeur, String[] colAffiche, String[] legendes, String dateColonne, DashboardGraphType type) throws Exception {
/*  139 */     this();
/*  140 */     String[] critere = new String[0];
/*  141 */     if (dateColonne != null && !dateColonne.isEmpty()) {
/*  142 */       critere = new String[] { dateColonne };
/*  143 */       setDateColonne(dateColonne);
/*  144 */       setAvecDate(true);
/*      */     } 
/*  146 */     PageRecherche pageRecherche = new PageRecherche(base, req, critere, critere, 4, critere, critere.length);
/*  147 */     setColValeur(colValeur);
/*  148 */     setColAffiche(colAffiche);
/*  149 */     setPageRecherche(pageRecherche);
/*  150 */     setType(type);
/*  151 */     setLegendes(legendes);
/*      */   }
/*      */   
/*      */   public DashboardGraph(DashboardGraph sourceGraphe, DashboardGraphType type) {
/*  155 */     this();
/*  156 */     setPageRecherche(sourceGraphe.getPageRecherche());
/*  157 */     setPageRechercheGroupe(sourceGraphe.getPageRechercheGroupe());
/*  158 */     setDataChart(sourceGraphe.getDataChart());
/*  159 */     setType(type);
/*  160 */     setColValeur(sourceGraphe.getColValeur());
/*  161 */     setColSpan(sourceGraphe.getColSpan());
/*  162 */     setLegendes(sourceGraphe.getLegendes());
/*  163 */     setCouleurs(sourceGraphe.getCouleurs());
/*  164 */     setBackgroundColor(ConstanteDashboard.DEFAULT_GRAPH_BACKGROUND_COLOR);
/*  165 */     setTitre(sourceGraphe.getTitre());
/*  166 */     setUnite((sourceGraphe.getUnite() != null) ? (String[])sourceGraphe.getUnite().clone() : null);
/*  167 */     setTypesDataset((sourceGraphe.getTypesDataset() != null) ? (String[])sourceGraphe.getTypesDataset().clone() : null);
/*  168 */     setMultiAxes(sourceGraphe.isMultiAxes());
/*      */   }
/*      */   
/*      */   public DashboardGraph transformer(DashboardGraphType type) {
/*  172 */     return new DashboardGraph(this, type);
/*      */   }
/*      */   
/*      */   public void setPageRechercheGroupe(PageRechercheGroupe pageRechercheGroupe) {
/*  176 */     this.pageRechercheGroupe = pageRechercheGroupe;
/*      */   }
/*      */   
/*      */   public PageRechercheGroupe getPageRechercheGroupe() {
/*  180 */     return this.pageRechercheGroupe;
/*      */   }
/*      */   
/*      */   public String getIcon() {
/*  184 */     return this.icon;
/*      */   }
/*      */   
/*      */   public void setIcon(String icon) {
/*  188 */     this.icon = icon;
/*      */   }
/*      */   
/*      */   public String[] getCouleurs() {
/*  192 */     return this.couleurs;
/*      */   }
/*      */   
/*      */   public void setCouleurs(String[] couleurs) {
/*  196 */     this.couleurs = couleurs;
/*      */   }
/*      */   
/*      */   public String getBackgroundColor() {
/*  200 */     return this.backgroundColor;
/*      */   }
/*      */   
/*      */   public void setBackgroundColor(String backgroundColor) {
/*  204 */     this.backgroundColor = backgroundColor;
/*      */   }
/*      */   
/*      */   public PageRecherche getPageRecherche() {
/*  208 */     return this.pageRecherche;
/*      */   }
/*      */   
/*      */   public void setPageRecherche(PageRecherche pageRecherche) {
/*  212 */     this.pageRecherche = pageRecherche;
/*      */   }
/*      */   
/*      */   public DashboardGraphType getType() {
/*  216 */     return this.type;
/*      */   }
/*      */   
/*      */   public void setType(DashboardGraphType type) {
/*  220 */     this.type = type;
/*      */   }
/*      */   
/*      */   public void makeHtml() throws Exception {
/*  224 */     String html = "";
/*  225 */     switch (this.type) {
/*      */       case CARD:
/*  227 */         html = makeCardHtml();
/*      */         break;
/*      */       case PIE:
/*  230 */         html = makePieHtml();
/*  231 */         html = html + getPieJavaScript();
/*      */         break;
/*      */       
/*      */       case DOUGHNUT:
/*  235 */         html = makePieHtml();
/*  236 */         html = html + getDoughnutJavaScript();
/*      */         break;
/*      */       case BAR:
/*  239 */         html = makeBarHtml();
/*  240 */         html = html + getBarJavaScript(false);
/*      */         break;
/*      */       case STACKED_BAR:
/*  243 */         html = makeStackedBarHtml();
/*  244 */         html = html + getBarJavaScript(true);
/*      */         break;
/*      */       case LINE:
/*  247 */         html = makeLineHtml();
/*  248 */         html = html + getLineJavaScript();
/*      */         break;
/*      */       
/*      */       default:
/*  252 */         if (this.pageRecherche != null) {
/*  253 */           html = this.pageRecherche.getTableau().getHtml();
/*      */         }
/*  255 */         if (this.pageRechercheGroupe != null) {
/*  256 */           html = this.pageRechercheGroupe.getTableau().getHtml();
/*      */         }
/*      */         break;
/*      */     } 
/*  260 */     setHtml(html);
/*      */   }
/*      */   
/*      */   public void creerObjetGraph() throws Exception {
/*  264 */     if (getPageRechercheGroupe() != null) {
/*  265 */       preparerDataGroupe();
/*      */     }
/*  267 */     if (!isSansRecap() && getPageRecherche() != null) {
/*  268 */       setRecap(getPageRecherche().getTableauRecap().getDataDirecte()[0][1]);
/*      */     }
/*  270 */     if (getTitre() == null || getTitre().isEmpty()) {
/*  271 */       if (getPageRecherche() != null) {
/*  272 */         setTitre(getPageRecherche().getTitre());
/*  273 */       } else if (getPageRechercheGroupe() != null) {
/*  274 */         setTitre(getPageRechercheGroupe().getTitre());
/*      */       } 
/*      */     }
/*  277 */     setLienPage(getLien() + "?but=" + getLienPage());
/*  278 */     setEtat(ConstanteDashboard.ETAT_GRAPH_CREE);
/*      */   }
/*      */   
/*      */   public boolean isAvecDate() {
/*  282 */     return this.avecDate;
/*      */   }
/*      */   
/*      */   public void setAvecDate(boolean avecDate) {
/*  286 */     this.avecDate = avecDate;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getLienPage() {
/*  291 */     return this.lienPage;
/*      */   }
/*      */   
/*      */   public void setLienPage(String lienPage) {
/*  295 */     this.lienPage = lienPage;
/*      */   }
/*      */   
/*      */   public void setCanvasId(String canvasId) {
/*  299 */     this.canvasId = canvasId;
/*      */   }
/*      */   
/*      */   public String getCanvasId() {
/*  303 */     if (this.canvasId == null) {
/*  304 */       return "canvas_" + getType().getVal() + "_" + System.currentTimeMillis();
/*      */     }
/*  306 */     return this.canvasId;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/*  310 */     this.titre = titre;
/*      */   }
/*      */   
/*      */   public void setColSpan(int colSpan) {
/*  314 */     this.colSpan = colSpan;
/*      */   }
/*      */   
/*      */   public int getColSpan() {
/*  318 */     return this.colSpan;
/*      */   }
/*      */   
/*      */   public void setColValeur(String[] colValeur) {
/*  322 */     this.colValeur = colValeur;
/*      */   }
/*      */   
/*      */   public String[] getColValeur() {
/*  326 */     return this.colValeur;
/*      */   }
/*      */   
/*      */   public void setSansRecap(boolean sansRecap) {
/*  330 */     this.sansRecap = sansRecap;
/*      */   }
/*      */   
/*      */   public boolean isSansRecap() {
/*  334 */     return this.sansRecap;
/*      */   }
/*      */   
/*      */   public String getRecap() {
/*  338 */     return this.recap;
/*      */   }
/*      */   
/*      */   public void setRecap(String recap) {
/*  342 */     this.recap = recap;
/*      */   }
/*      */   
/*      */   public Formulaire getFormu() {
/*  346 */     if (this.pageRecherche != null) {
/*  347 */       return getPageRecherche().getFormu();
/*      */     }
/*  349 */     if (this.pageRechercheGroupe != null) {
/*  350 */       return getPageRechercheGroupe().getFormu();
/*      */     }
/*  352 */     return null;
/*      */   }
/*      */   
/*      */   public void setFormu(Formulaire formu) {
/*  356 */     if (this.pageRecherche != null) {
/*  357 */       this.pageRecherche.setFormu(formu);
/*      */     }
/*  359 */     if (this.pageRechercheGroupe != null) {
/*  360 */       this.pageRechercheGroupe.setFormu(formu);
/*      */     }
/*      */   }
/*      */   
/*      */   public String getDateColonne() {
/*  365 */     return this.dateColonne;
/*      */   }
/*      */   
/*      */   public void setDateColonne(String dateColonne) {
/*  369 */     this.dateColonne = dateColonne;
/*      */   }
/*      */   
/*      */   public String getTitre() {
/*  373 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setHtml(String html) {
/*  377 */     this.html = html;
/*      */   }
/*      */   
/*      */   public String getHtml() {
/*  381 */     return this.html;
/*      */   }
/*      */   
/*      */   public String getLien() {
/*  385 */     return this.lien;
/*      */   }
/*      */   
/*      */   public void setLien(String lien) {
/*  389 */     this.lien = lien;
/*      */   }
/*      */   
/*      */   public void setUtilisateur(UserEJB utilisateur) {
/*  393 */     if (this.pageRecherche != null) {
/*  394 */       this.pageRecherche.setUtilisateur(utilisateur);
/*      */     }
/*  396 */     if (this.pageRechercheGroupe != null) {
/*  397 */       this.pageRechercheGroupe.setUtilisateur(utilisateur);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public int getDynamicChartHeight() {
/*  403 */     return this.dynamicChartHeight;
/*      */   }
/*      */   
/*      */   public void setDynamicChartHeight(int height) {
/*  407 */     this.dynamicChartHeight = height;
/*      */   }
/*      */   
/*      */   public int getDynamicChartWidth() {
/*  411 */     return this.dynamicChartWidth;
/*      */   }
/*      */   
/*      */   public void setDynamicChartWidth(int width) {
/*  415 */     this.dynamicChartWidth = width;
/*      */   }
/*      */   
/*      */   public int getBarHeightPx() {
/*  419 */     return this.barHeightPx;
/*      */   }
/*      */   
/*      */   public void setBarHeightPx(int barHeightPx) {
/*  423 */     this.barHeightPx = barHeightPx;
/*      */   }
/*      */   
/*      */   public int getChartPaddingPx() {
/*  427 */     return this.chartPaddingPx;
/*      */   }
/*      */   
/*      */   public void setChartPaddingPx(int chartPaddingPx) {
/*  431 */     this.chartPaddingPx = chartPaddingPx;
/*      */   }
/*      */   
/*      */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom) throws Exception {
/*  435 */     if (this.pageRecherche != null) {
/*  436 */       this.pageRecherche.creerObjetPage(libEnteteDefaut, colSom);
/*  437 */       setEtat(ConstanteDashboard.ETAT_PAGE_CREE);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void creerObjetPage() throws Exception {
/*  442 */     creerObjetPageCroise(getColCroisee(), getLienPage());
/*  443 */     creerObjetPage(getColValeur(), getColValeur());
/*      */   }
/*      */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom, Connection con) throws Exception {
/*  446 */     if (this.pageRecherche != null) {
/*  447 */       this.pageRecherche.creerObjetPage(libEnteteDefaut, colSom, con);
/*  448 */       setEtat(ConstanteDashboard.ETAT_PAGE_CREE);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void creerObjetPage(Connection con) throws Exception {
/*  453 */     creerObjetPageCroise(getColCroisee(), getLienPage(), con);
/*  454 */     creerObjetPage(getColValeur(), getColValeur(), con);
/*      */   }
/*      */   
/*      */   public void creerObjetPageCroise(String[] colon, String lien) throws Exception {
/*  458 */     if (this.pageRechercheGroupe != null) {
/*  459 */       this.pageRechercheGroupe.creerObjetPageCroise(colon, lien);
/*  460 */       setEtat(ConstanteDashboard.ETAT_PAGE_CREE);
/*      */     } 
/*      */   }
/*      */   public void creerObjetPageCroise(String[] colon, String lien, Connection c) throws Exception {
/*  464 */     if (this.pageRechercheGroupe != null) {
/*  465 */       this.pageRechercheGroupe.creerObjetPageCroise(colon, lien, c);
/*  466 */       setEtat(ConstanteDashboard.ETAT_PAGE_CREE);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String makeUnitCardFooter(String libelle, String somme, int index) {
/*  472 */     return "<div class=\"dashboard-card-row\"><span class=\"Label12pxRegular dashboard-card-label\">" + libelle + "</span><span class=\"Body12pxRegular dashboard-card-value\">" + somme + getUniteAt(index) + "</span></div>";
/*      */   }
/*      */   
/*      */   public String makeCardFooter(String key, String[] values) {
/*  476 */     StringBuilder html = new StringBuilder("<div class=\"dashboard-card-footer\">");
/*  477 */     if (key == null && values == null && this.pageRecherche != null && this.colValeur.length > 1) {
/*  478 */       TableauRecherche recap = this.pageRecherche.getTableauRecap();
/*  479 */       for (int i = 0; i < (this.pageRecherche.getColSomme()).length; i++) {
/*  480 */         html.append(makeUnitCardFooter(getLegendes()[i], recap.getDataDirecte()[0][i + 2], i));
/*      */       }
/*      */     }
/*  483 */     else if (key != null && values != null) {
/*  484 */       for (int i = 0; i < values.length; i++) {
/*  485 */         html.append(makeUnitCardFooter(this.legendes[i], values[i], i));
/*      */       }
/*      */     } else {
/*      */       
/*  489 */       return "";
/*      */     } 
/*  491 */     html.append("</div>");
/*  492 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String makeCardTitle(String libelle, String somme) {
/*  496 */     StringBuilder html = new StringBuilder();
/*      */     
/*  498 */     html.append("<div class=\"dashboard-card-info\">");
/*  499 */     if (!isSansRecap()) {
/*  500 */       html.append("<div class=\"h520pxSemibold dashboard-card-title\">").append(getRecap()).append("</div>");
/*      */     }
/*  502 */     html.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(libelle).append("</div>");
/*  503 */     if (somme != null && !somme.isEmpty()) {
/*  504 */       html.append("<div class=\"dashboard-card-row Body14pxSemiBold\"><span class=\"dashboard-card-value\">").append(somme).append(getUniteAt(0)).append("</span></div>");
/*      */     }
/*  506 */     html.append("</div>");
/*  507 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String makeCardHtml() {
/*  511 */     if (this.pageRecherche != null) {
/*  512 */       return makeCardHtml(null, null);
/*      */     }
/*  514 */     StringBuilder html = new StringBuilder();
/*  515 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/*  516 */       html.append(makeCardHtml(entry.getKey(), entry.getValue()));
/*      */     }
/*  518 */     return html.toString();
/*      */   }
/*      */   public String makeCardHtml(String key, String[] values) {
/*  521 */     String html = "<div id='" + getCanvasId() + "' class=\"col-md-" + getColSpan() + " col-sm-6\"><div class=\"dashboard-card-wrapper\"><a href=\"" + getLienPage() + "\" class=\"dashboard-card-link\"><div class=\"box dashboard-card clickable\" style=\"background-color: " + getBackgroundColor() + ";\"><div class=\"box-body\"><div class=\" dashboard-card-header\"><div class=\"dashboard-card-content\">";
/*  522 */     if (getIcon() != null && !getIcon().trim().isEmpty()) {
/*  523 */       html = html + "<div class=\"dashboard-card-avatar\"><span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">" + getIcon() + "</span></div>";
/*      */     }
/*  525 */     String somme = null;
/*  526 */     String libelle = getTitre();
/*  527 */     if (key == null && values == null && this.pageRecherche != null && this.colValeur.length == 1) {
/*  528 */       TableauRecherche recap = this.pageRecherche.getTableauRecap();
/*  529 */       somme = recap.getDataDirecte()[0][2];
/*      */     } else {
/*  531 */       libelle = key;
/*  532 */       if (values != null && values.length == 1) {
/*  533 */         somme = values[0];
/*      */       }
/*      */     } 
/*  536 */     if (libelle == null) {
/*  537 */       libelle = getTitre();
/*      */     }
/*  539 */     html = html + makeCardTitle(libelle, somme) + "</div></div></div>";
/*  540 */     html = html + makeCardFooter(key, values) + "</div></a></div></div>";
/*  541 */     return html;
/*      */   }
/*      */ 
/*      */   
/*      */   public String makePieHtml() {
/*  546 */     StringBuilder h = new StringBuilder();
/*  547 */     h.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12\">");
/*  548 */     h.append("<div class=\"dashboard-card-wrapper\">");
/*  549 */     h.append("<div class=\"box dashboard-card dashboard-chart-box\" style=\"background-color: ").append(getBackgroundColor()).append(";\">");
/*  550 */     h.append("<div class=\"box-body\">");
/*      */     
/*  552 */     h.append("<div class=\"dashboard-card-header\">");
/*  553 */     h.append("<div class=\"dashboard-card-content\">");
/*  554 */     h.append("<div class=\"dashboard-card-avatar\">");
/*  555 */     h.append("<span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">").append(getIcon()).append("</span>");
/*  556 */     h.append("</div>");
/*  557 */     h.append("<div class=\"dashboard-card-info\">");
/*  558 */     h.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(getTitre()).append("</div>");
/*  559 */     h.append("</div>");
/*  560 */     h.append("</div>");
/*  561 */     h.append("</div>");
/*      */     
/*  563 */     String chartContainerId = "chartContainer_" + getCanvasId();
/*  564 */     h.append("<div id=\"").append(chartContainerId).append("\" class=\"chart-container\" style=\"position: relative; width: ").append((this.dynamicChartWidth > 0) ? (this.dynamicChartWidth + "px") : "100%").append("; height: ").append((this.dynamicChartHeight > 0) ? (this.dynamicChartHeight + "px") : "auto").append(";\">");
/*  565 */     h.append("<canvas id=\"").append(getCanvasId()).append("\"></canvas>");
/*  566 */     h.append("</div>");
/*  567 */     h.append("</div>");
/*  568 */     h.append("</div>");
/*  569 */     h.append("</div>");
/*  570 */     h.append("</div>");
/*  571 */     return h.toString();
/*      */   }
/*      */   
/*      */   public String getPieJavaScript() throws Exception {
/*  575 */     if ((getColValeur()).length < 1) {
/*  576 */       throw new Exception("Pour un pie chart, il faut 1 colonne");
/*      */     }
/*  578 */     if (this.pageRechercheGroupe != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/*  579 */       return getPieJavaScriptGroupe();
/*      */     }
/*  581 */     if (this.pageRecherche != null) {
/*  582 */       return getPieJavaScriptSimple();
/*      */     }
/*  584 */     return "<!-- Aucune source de donnÃ©es disponible pour le pie chart -->";
/*      */   }
/*      */ 
/*      */   
/*      */   private String getPieJavaScriptGroupe() throws Exception {
/*  589 */     return getCircularChartJavaScriptGroupe("pie");
/*      */   }
/*      */ 
/*      */   
/*      */   private String getPieJavaScriptSimple() throws Exception {
/*  594 */     return getCircularChartJavaScriptSimple("pie");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDoughnutJavaScript() throws Exception {
/*  601 */     if ((getColValeur()).length < 1) {
/*  602 */       throw new Exception("Pour un doughnut chart, il faut 1 colonne");
/*      */     }
/*  604 */     if (this.pageRechercheGroupe != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/*  605 */       return getCircularChartJavaScriptGroupe("doughnut");
/*      */     }
/*  607 */     if (this.pageRecherche != null) {
/*  608 */       return getCircularChartJavaScriptSimple("doughnut");
/*      */     }
/*  610 */     return "<!-- Aucune source de donnÃ©es disponible pour le doughnut chart -->";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getCircularChartJavaScriptGroupe(String chartType) throws Exception {
/*  617 */     String id = getCanvasId();
/*      */     
/*  619 */     StringBuilder labels = new StringBuilder("[");
/*  620 */     StringBuilder values = new StringBuilder("[");
/*  621 */     StringBuilder colors = new StringBuilder("[");
/*  622 */     int idx = 0;
/*  623 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/*  624 */       String key = entry.getKey();
/*  625 */       if (key == null || key.trim().isEmpty())
/*  626 */         continue;  String[] vals = entry.getValue();
/*  627 */       if (idx > 0) {
/*  628 */         labels.append(", ");
/*  629 */         values.append(", ");
/*  630 */         colors.append(", ");
/*      */       } 
/*  632 */       labels.append("\"").append(escapeJson(key)).append("\"");
/*  633 */       double num = 0.0D;
/*      */       try {
/*  635 */         if (vals != null && vals.length > 0) {
/*  636 */           boolean isCrossed = false;
/*  637 */           if (getColCroisee() != null && (getColCroisee()).length > 0) {
/*  638 */             isCrossed = true;
/*      */           }
/*  640 */           if (isCrossed) {
/*  641 */             for (String valStr : vals) {
/*  642 */               if (valStr != null && !valStr.trim().isEmpty()) {
/*  643 */                 num += Utilitaire.parseNombreFrancais(valStr);
/*      */               }
/*      */             }
/*      */           
/*  647 */           } else if (vals[0] != null && !vals[0].trim().isEmpty()) {
/*  648 */             num = Utilitaire.parseNombreFrancais(vals[0]);
/*      */           }
/*      */         
/*      */         } 
/*  652 */       } catch (Exception exception) {}
/*  653 */       values.append(num);
/*  654 */       if (this.couleursMapping != null && this.couleursMapping.containsKey(key)) {
/*  655 */         colors.append("\"").append(this.couleursMapping.get(key)).append("\"");
/*      */       } else {
/*  657 */         colors.append("\"").append(this.couleurs[idx % this.couleurs.length]).append("\"");
/*      */       } 
/*  659 */       idx++;
/*      */     } 
/*  661 */     labels.append("]");
/*  662 */     values.append("]");
/*  663 */     colors.append("]");
/*      */     
/*  665 */     StringBuilder js = new StringBuilder();
/*  666 */     js.append("<script>\n");
/*  667 */     js.append("(function() {\n");
/*  668 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/*  671 */     js.append("    // Calcul dynamique de la hauteur pour graphiques circulaires\n");
/*  672 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/*  673 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/*  674 */     js.append("    if (chartContainer) {\n");
/*  675 */     js.append("        var numLabels = ").append(this.dataChart.size()).append(";\n");
/*  676 */     js.append("        if (numLabels > 10) {\n");
/*  677 */     js.append("            var dynamicHeight = Math.min(600, 200 + numLabels * 20);\n");
/*  678 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/*  679 */     js.append("        }\n");
/*  680 */     js.append("    }\n");
/*  681 */     js.append("\n");
/*  682 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*  683 */     js.append("        type: \"").append(chartType).append("\",\n");
/*  684 */     js.append("        data: {\n");
/*  685 */     js.append("            labels: ").append(labels).append(",\n");
/*  686 */     js.append("            datasets: [{\n");
/*  687 */     js.append("                data: ").append(values).append(",\n");
/*  688 */     js.append("                backgroundColor: ").append(colors).append(",\n");
/*  689 */     js.append("                borderWidth: 1\n");
/*  690 */     js.append("            }]\n");
/*  691 */     js.append("        },\n");
/*  692 */     appendPieOptions(js);
/*  693 */     js.append("    });\n");
/*  694 */     js.append("})();\n");
/*  695 */     js.append("</script>\n");
/*  696 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getCircularChartJavaScriptSimple(String chartType) throws Exception {
/*  703 */     ClassMAPTable[] data = this.pageRecherche.getTableau().getData();
/*      */     
/*  705 */     if (data == null || data.length == 0) {
/*  706 */       return "<!-- Aucune donnÃ©e disponible pour le pie chart -->";
/*      */     }
/*      */     
/*  709 */     StringBuilder labels = new StringBuilder("[");
/*  710 */     StringBuilder values = new StringBuilder("[");
/*  711 */     StringBuilder colors = new StringBuilder("[");
/*  712 */     for (int i = 0; i < data.length; i++) {
/*  713 */       if (i > 0) {
/*  714 */         labels.append(", ");
/*  715 */         values.append(", ");
/*  716 */         colors.append(", ");
/*      */       } 
/*  718 */       Object lbl = data[i].getValeur(getColAffiche()[0]);
/*  719 */       Object val = data[i].getValeur(getColValeur()[0]);
/*  720 */       labels.append("\"").append(escapeJson((lbl != null) ? lbl.toString() : "")).append("\"");
/*  721 */       values.append((val != null) ? val : Integer.valueOf(0));
/*  722 */       String keySimple = (lbl != null) ? lbl.toString() : "";
/*  723 */       if (this.couleursMapping != null && this.couleursMapping.containsKey(keySimple)) {
/*  724 */         colors.append("\"").append(this.couleursMapping.get(keySimple)).append("\"");
/*      */       } else {
/*  726 */         colors.append("\"").append(this.couleurs[i % this.couleurs.length]).append("\"");
/*      */       } 
/*      */     } 
/*  729 */     labels.append("]");
/*  730 */     values.append("]");
/*  731 */     colors.append("]");
/*      */     
/*  733 */     String id = getCanvasId();
/*  734 */     StringBuilder js = new StringBuilder();
/*  735 */     js.append("<script>\n");
/*  736 */     js.append("(function() {\n");
/*  737 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/*  740 */     js.append("    // Calcul dynamique de la hauteur pour graphiques circulaires\n");
/*  741 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/*  742 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/*  743 */     js.append("    if (chartContainer) {\n");
/*  744 */     js.append("        var numLabels = ").append(data.length).append(";\n");
/*  745 */     js.append("        if (numLabels > 10) {\n");
/*  746 */     js.append("            var dynamicHeight = Math.min(600, 200 + numLabels * 20);\n");
/*  747 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/*  748 */     js.append("        }\n");
/*  749 */     js.append("    }\n");
/*  750 */     js.append("\n");
/*  751 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*  752 */     js.append("        type: \"").append(chartType).append("\",\n");
/*  753 */     js.append("        data: {\n");
/*  754 */     js.append("            labels: ").append(labels).append(",\n");
/*  755 */     js.append("            datasets: [{\n");
/*  756 */     js.append("                data: ").append(values).append(",\n");
/*  757 */     js.append("                backgroundColor: ").append(colors).append(",\n");
/*  758 */     js.append("                borderWidth: 1\n");
/*  759 */     js.append("            }]\n");
/*  760 */     js.append("        },\n");
/*  761 */     appendPieOptions(js);
/*  762 */     js.append("    });\n");
/*  763 */     js.append("})();\n");
/*  764 */     js.append("</script>\n");
/*  765 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void appendPieOptions(StringBuilder js) {
/*  772 */     js.append("        options: {\n");
/*  773 */     js.append("            responsive: true,\n");
/*  774 */     js.append("            maintainAspectRatio: false,\n");
/*  775 */     js.append("            legend: {\n");
/*  776 */     js.append("                display: ").append(this.afficherLegende).append(",\n");
/*  777 */     js.append("                position: \"").append(this.positionLegende).append("\",\n");
/*  778 */     js.append("                labels: { boxWidth: 12, padding: 10 }\n");
/*  779 */     js.append("            },\n");
/*  780 */     js.append("            tooltips: {\n");
/*  781 */     js.append("                callbacks: {\n");
/*  782 */     js.append("                    label: function(tooltipItem, d) {\n");
/*  783 */     js.append("                        var label = d.labels[tooltipItem.index] || '';\n");
/*  784 */     js.append("                        var value = d.datasets[0].data[tooltipItem.index];\n");
/*  785 */     js.append("                        return label + ': ' + value.toLocaleString('fr-FR') + \"").append(escapeJson(getUniteAt(0))).append("\";\n");
/*  786 */     js.append("                    }\n");
/*  787 */     js.append("                }\n");
/*  788 */     js.append("            }\n");
/*  789 */     js.append("        }\n");
/*      */   }
/*      */   
/*      */   protected String escapeJson(String str) {
/*  793 */     if (str == null) return ""; 
/*  794 */     return str.replace("\\", "\\\\")
/*  795 */       .replace("\"", "\\\"")
/*  796 */       .replace("\n", "\\n")
/*  797 */       .replace("\r", "\\r")
/*  798 */       .replace("\t", "\\t");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataGroupe() throws Exception {
/*  804 */     if (this.pageRechercheGroupe == null)
/*  805 */       return;  ValeurEtiquette[][] tabEtiquette = this.pageRechercheGroupe.getTableau().getValeurEtiquette();
/*  806 */     if (this.dataChart == null && getColCroisee() != null && (getColCroisee()).length > 0) {
/*  807 */       setDataChart(Utilitaire.transformerEtiquetteToMapLigne(tabEtiquette));
/*  808 */       setLegendes(Utilitaire.transformerEtiquetteToTab(tabEtiquette));
/*  809 */     } else if (this.dataChart == null) {
/*  810 */       this.dataChart = Utilitaire.transformerEtiquetteToMapTotal(tabEtiquette);
/*      */     } 
/*  812 */     applyOrderAndLimit();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void applyOrderAndLimit() {
/*  819 */     if (this.dataChart == null || this.dataChart.isEmpty()) {
/*      */       return;
/*      */     }
/*  822 */     List<Map.Entry<String, String[]>> entries = new ArrayList<>((Collection)this.dataChart.entrySet());
/*      */ 
/*      */     
/*  825 */     if ("asc".equals(this.ordre)) {
/*  826 */       entries.sort((a, b) -> {
/*      */             double valA = parseFirstValue((String[])a.getValue());
/*      */             double valB = parseFirstValue((String[])b.getValue());
/*      */             return Double.compare(valA, valB);
/*      */           });
/*  831 */     } else if ("desc".equals(this.ordre)) {
/*  832 */       entries.sort((a, b) -> {
/*      */             double valA = parseFirstValue((String[])a.getValue());
/*      */             double valB = parseFirstValue((String[])b.getValue());
/*      */             return Double.compare(valB, valA);
/*      */           });
/*  837 */     } else if ("none".equals(this.ordre)) {
/*      */       
/*  839 */       entries.sort((a, b) -> {
/*      */             String keyA = (a.getKey() != null) ? (String)a.getKey() : "";
/*      */             
/*      */             String keyB = (b.getKey() != null) ? (String)b.getKey() : "";
/*      */             
/*      */             return compareDateLabels(keyA, keyB);
/*      */           });
/*      */     } 
/*  847 */     if (this.limite > 0 && entries.size() > this.limite) {
/*  848 */       entries = entries.subList(0, this.limite);
/*      */     }
/*      */ 
/*      */     
/*  852 */     LinkedHashMap<String, String[]> sortedData = (LinkedHashMap)new LinkedHashMap<>();
/*  853 */     for (Map.Entry<String, String[]> entry : entries) {
/*  854 */       sortedData.put(entry.getKey(), entry.getValue());
/*      */     }
/*  856 */     this.dataChart = (Map<String, String[]>)sortedData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private double parseFirstValue(String[] values) {
/*  863 */     if (values == null || values.length == 0) return 0.0D; 
/*      */     try {
/*  865 */       if (values[0] != null && !values[0].trim().isEmpty()) {
/*  866 */         return Utilitaire.parseNombreFrancais(values[0]);
/*      */       }
/*  868 */     } catch (Exception e) {
/*  869 */       return 0.0D;
/*      */     } 
/*  871 */     return 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int compareDateLabels(String a, String b) {
/*  879 */     long keyA = parseDateLabelToSortKey(a);
/*  880 */     long keyB = parseDateLabelToSortKey(b);
/*  881 */     if (keyA != Long.MAX_VALUE && keyB != Long.MAX_VALUE) {
/*  882 */       return Long.compare(keyA, keyB);
/*      */     }
/*      */     
/*  885 */     return a.compareTo(b);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long parseDateLabelToSortKey(String label) {
/*  893 */     if (label == null || label.trim().isEmpty()) return Long.MAX_VALUE; 
/*  894 */     label = label.trim();
/*      */     
/*      */     try {
/*  897 */       String[] parts = label.split("/");
/*  898 */       if (parts.length == 3) {
/*  899 */         int day = Integer.parseInt(parts[0].trim());
/*  900 */         int month = Integer.parseInt(parts[1].trim());
/*  901 */         int year = Integer.parseInt(parts[2].trim());
/*  902 */         return year * 10000L + month * 100L + day;
/*      */       } 
/*      */       
/*  905 */       if (parts.length == 2) {
/*  906 */         int month = Integer.parseInt(parts[0].trim());
/*  907 */         int year = Integer.parseInt(parts[1].trim());
/*  908 */         return year * 10000L + month * 100L;
/*      */       } 
/*      */       
/*  911 */       if (label.contains("-S")) {
/*  912 */         String[] weekParts = label.split("-S");
/*  913 */         int year = Integer.parseInt(weekParts[0].trim());
/*  914 */         int week = Integer.parseInt(weekParts[1].trim());
/*  915 */         return year * 10000L + week;
/*      */       } 
/*      */       
/*  918 */       if (label.matches("\\d{4}")) {
/*  919 */         return Long.parseLong(label) * 10000L;
/*      */       }
/*  921 */     } catch (Exception exception) {}
/*  922 */     return Long.MAX_VALUE;
/*      */   }
/*      */   
/*      */   public String makeBarHtml() {
/*  926 */     return makeChartHtml("bar");
/*      */   }
/*      */   
/*      */   public String makeStackedBarHtml() {
/*  930 */     return makeChartHtml("bar");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBarJavaScript(boolean stacked) throws Exception {
/*  938 */     if (this.pageRechercheGroupe != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/*  939 */       return getChartJavaScriptGroupe("bar", stacked);
/*      */     }
/*  941 */     if (this.pageRecherche != null) {
/*  942 */       return getChartJavaScriptSimple("bar", stacked);
/*      */     }
/*  944 */     return "<!-- Aucune source de donnÃ©es disponible pour le stacked bar chart -->";
/*      */   }
/*      */   public String getStackedBarJavaScript() throws Exception {
/*  947 */     return getBarJavaScript(true);
/*      */   }
/*      */   
/*      */   private void appendChartOptions(StringBuilder js, String chartType) {
/*  951 */     appendChartOptions(js, chartType, false);
/*      */   }
/*      */   
/*      */   private void appendChartOptions(StringBuilder js, String chartType, boolean isStacked) {
/*  955 */     js.append("        options: {\n");
/*  956 */     js.append("            responsive: true,\n");
/*  957 */     js.append("            maintainAspectRatio: false,\n");
/*      */ 
/*      */     
/*  960 */     if (isStacked && "bar".equals(chartType)) {
/*  961 */       js.append("            scales: {\n");
/*  962 */       js.append("                xAxes: [{ stacked: true }],\n");
/*  963 */       js.append("                yAxes: [{ stacked: true }]\n");
/*  964 */       js.append("            },\n");
/*      */     } else {
/*      */       
/*  967 */       js.append("            scales: {\n");
/*  968 */       if ("horizontal".equalsIgnoreCase(this.orientation)) {
/*  969 */         js.append("                xAxes: [{\n");
/*  970 */         js.append("                    ticks: {\n");
/*  971 */         js.append("                        beginAtZero: true,\n");
/*  972 */         js.append("                        callback: function(value) {\n");
/*  973 */         js.append("                            return value.toLocaleString('fr-FR');\n");
/*  974 */         js.append("                        }\n");
/*  975 */         js.append("                    }\n");
/*  976 */         js.append("                }]\n");
/*  977 */       } else if (this.multiAxes && this.colValeur != null && this.colValeur.length > 1) {
/*      */         
/*  979 */         appendMultiAxesScales(js);
/*      */       } else {
/*  981 */         js.append("                yAxes: [{\n");
/*  982 */         js.append("                    ticks: {\n");
/*  983 */         js.append("                        beginAtZero: true,\n");
/*  984 */         js.append("                        callback: function(value) {\n");
/*  985 */         js.append("                            return value.toLocaleString('fr-FR');\n");
/*  986 */         js.append("                        }\n");
/*  987 */         js.append("                    }\n");
/*  988 */         js.append("                }]\n");
/*      */       } 
/*  990 */       js.append("            },\n");
/*      */     } 
/*      */ 
/*      */     
/*  994 */     js.append("            legend: {\n");
/*  995 */     js.append("                display: ").append(this.afficherLegende).append(",\n");
/*  996 */     js.append("                position: \"").append(this.positionLegende).append("\"\n");
/*  997 */     js.append("            },\n");
/*      */ 
/*      */     
/* 1000 */     js.append("            tooltips: {\n");
/* 1001 */     js.append("                mode: 'index',\n");
/* 1002 */     js.append("                intersect: false,\n");
/* 1003 */     js.append("                callbacks: {\n");
/* 1004 */     js.append("                    label: function(tooltipItem, data) {\n");
/* 1005 */     js.append("                        var dsLabel = data.datasets[tooltipItem.datasetIndex].label || '';\n");
/* 1006 */     js.append("                        var unites = [");
/* 1007 */     if (this.unite != null) {
/* 1008 */       for (int i = 0; i < this.unite.length; i++) {
/* 1009 */         if (i > 0) js.append(", "); 
/* 1010 */         js.append("\"").append(escapeJson((this.unite[i] != null) ? this.unite[i] : "")).append("\"");
/*      */       } 
/*      */     }
/* 1013 */     js.append("];\n");
/* 1014 */     js.append("                        var u = tooltipItem.datasetIndex < unites.length ? unites[tooltipItem.datasetIndex] : '';\n");
/* 1015 */     js.append("if(unites.length === 1) { u = unites[0]; }\n");
/* 1016 */     js.append("                        var value = (tooltipItem.xLabel !== undefined && tooltipItem.xLabel !== null && !isNaN(Number(tooltipItem.xLabel))) ? tooltipItem.xLabel : tooltipItem.yLabel;\n");
/* 1017 */     js.append("                        return dsLabel + ': ' + Number(value).toLocaleString('fr-FR') + u;\n");
/* 1018 */     js.append("                    }\n");
/* 1019 */     js.append("                }\n");
/* 1020 */     js.append("            }\n");
/* 1021 */     js.append("        }\n");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void appendMultiAxesScales(StringBuilder js) {
/* 1029 */     int nbAxes = this.colValeur.length;
/* 1030 */     String[] legendesLabels = getLegendes();
/*      */ 
/*      */     
/* 1033 */     js.append("                xAxes: [{\n");
/* 1034 */     js.append("                    ticks: {\n");
/* 1035 */     js.append("                        autoSkip: false,\n");
/* 1036 */     js.append("                        maxRotation: 60,\n");
/* 1037 */     js.append("                        minRotation: 45,\n");
/* 1038 */     js.append("                        fontSize: 10\n");
/* 1039 */     js.append("                    },\n");
/* 1040 */     js.append("                    gridLines: { color: 'rgba(255,255,255,0.04)' }\n");
/* 1041 */     js.append("                }],\n");
/*      */ 
/*      */     
/* 1044 */     js.append("                yAxes: [\n");
/* 1045 */     for (int i = 0; i < nbAxes; i++) {
/* 1046 */       String axisId = "y-axis-" + i;
/* 1047 */       String position = (i == 0) ? "left" : "right";
/* 1048 */       String labelString = (legendesLabels != null && i < legendesLabels.length) ? legendesLabels[i] : ("SÃ©rie " + (i + 1));
/* 1049 */       String color = this.couleurs[i % this.couleurs.length];
/* 1050 */       String uniteStr = getUniteAt(i);
/*      */       
/* 1052 */       if (i > 0) js.append(",\n"); 
/* 1053 */       js.append("                    {\n");
/* 1054 */       js.append("                        id: \"").append(axisId).append("\",\n");
/* 1055 */       js.append("                        position: \"").append(position).append("\",\n");
/* 1056 */       js.append("                        scaleLabel: {\n");
/* 1057 */       js.append("                            display: true,\n");
/* 1058 */       js.append("                            labelString: \"").append(escapeJson(labelString)).append("\",\n");
/* 1059 */       js.append("                            fontColor: \"").append(color).append("\",\n");
/* 1060 */       js.append("                            fontSize: 11\n");
/* 1061 */       js.append("                        },\n");
/* 1062 */       js.append("                        ticks: {\n");
/* 1063 */       js.append("                            beginAtZero: true,\n");
/* 1064 */       js.append("                            fontColor: \"").append(color).append("\",\n");
/* 1065 */       js.append("                            callback: function(value) {\n");
/* 1066 */       js.append("                                return value.toLocaleString('fr-FR')").append(uniteStr.isEmpty() ? "" : (" + \"" + escapeJson(uniteStr) + "\"")).append(";\n");
/* 1067 */       js.append("                            }\n");
/* 1068 */       js.append("                        },\n");
/*      */       
/* 1070 */       if (i == 0) {
/* 1071 */         js.append("                        gridLines: { color: 'rgba(").append(hexToRgb(color)).append(",0.08)' }\n");
/*      */       } else {
/* 1073 */         js.append("                        gridLines: { drawOnChartArea: false }\n");
/*      */       } 
/* 1075 */       js.append("                    }");
/*      */     } 
/* 1077 */     js.append("\n                ]\n");
/*      */   }
/*      */   
/*      */   private String hexToRgb(String hex) {
/* 1081 */     if (hex == null || hex.isEmpty()) return "0,0,0"; 
/* 1082 */     hex = hex.replace("#", "");
/*      */     try {
/* 1084 */       int r = Integer.parseInt(hex.substring(0, 2), 16);
/* 1085 */       int g = Integer.parseInt(hex.substring(2, 4), 16);
/* 1086 */       int b = Integer.parseInt(hex.substring(4, 6), 16);
/* 1087 */       return r + "," + g + "," + b;
/* 1088 */     } catch (Exception e) {
/* 1089 */       return "0,0,0";
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeLineHtml() {
/* 1096 */     return makeChartHtml("line");
/*      */   }
/*      */   
/*      */   private String makeChartHtml(String chartType) {
/* 1100 */     StringBuilder h = new StringBuilder();
/* 1101 */     h.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12\">");
/* 1102 */     h.append("<div class=\"dashboard-card-wrapper\">");
/* 1103 */     h.append("<div class=\"box dashboard-card dashboard-chart-box\" style=\"background-color: ").append(getBackgroundColor()).append(";\">");
/* 1104 */     h.append("<div class=\"box-body\">");
/*      */     
/* 1106 */     h.append("<div class=\"dashboard-card-header\">");
/* 1107 */     h.append("<div class=\"dashboard-card-content\">");
/* 1108 */     h.append("<div class=\"dashboard-card-avatar\">");
/* 1109 */     h.append("<span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">").append(getIcon()).append("</span>");
/* 1110 */     h.append("</div>");
/* 1111 */     h.append("<div class=\"dashboard-card-info\">");
/* 1112 */     h.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(getTitre()).append("</div>");
/* 1113 */     h.append("</div>");
/* 1114 */     h.append("</div>");
/*      */ 
/*      */     
/* 1117 */     for (String col : getColAffiche()) {
/* 1118 */       if (col.equalsIgnoreCase(getDateColonne()) && (this.type == DashboardGraphType.BAR || this.type == DashboardGraphType.LINE)) {
/* 1119 */         h.append(makePeriodSelector());
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1124 */     h.append("</div>");
/*      */     
/* 1126 */     String chartContainerId = "chartContainer_" + getCanvasId();
/* 1127 */     h.append("<div id=\"").append(chartContainerId).append("\" class=\"chart-container\" style=\"position: relative; width: ").append((this.dynamicChartWidth > 0) ? (this.dynamicChartWidth + "px") : "100%").append(";\" height: ").append(";\">");
/* 1128 */     h.append("<canvas id=\"").append(getCanvasId()).append("\"></canvas>");
/* 1129 */     h.append("</div>");
/* 1130 */     h.append("</div>");
/* 1131 */     h.append("</div>");
/* 1132 */     h.append("</div>");
/* 1133 */     h.append("</div>");
/* 1134 */     return h.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String makePeriodSelector() {
/* 1141 */     String selectId = "period_" + getCanvasId();
/* 1142 */     String def = (this.periodeParDefaut != null) ? this.periodeParDefaut.getValue() : "mois";
/* 1143 */     StringBuilder html = new StringBuilder();
/* 1144 */     html.append("<div class=\"dashboard-period-selector\" style=\"margin-left: auto;\">");
/* 1145 */     html.append("<select id=\"").append(selectId).append("\" class=\"form-control form-control-sm\" style=\"width: auto; display: inline-block;\">");
/* 1146 */     html.append("<option value=\"jour\"").append("jour".equals(def) ? " selected" : "").append(">Par jour</option>");
/* 1147 */     html.append("<option value=\"semaine\"").append("semaine".equals(def) ? " selected" : "").append(">Par semaine</option>");
/* 1148 */     html.append("<option value=\"mois\"").append("mois".equals(def) ? " selected" : "").append(">Par mois</option>");
/* 1149 */     html.append("<option value=\"annee\"").append("annee".equals(def) ? " selected" : "").append(">Par ann&eacute;e</option>");
/* 1150 */     html.append("</select>");
/* 1151 */     html.append("</div>");
/* 1152 */     return html.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLineJavaScript() throws Exception {
/* 1160 */     if (this.pageRechercheGroupe != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/* 1161 */       return getChartJavaScriptGroupe("line");
/*      */     }
/* 1163 */     if (this.pageRecherche != null) {
/* 1164 */       return getChartJavaScriptSimple("line");
/*      */     }
/* 1166 */     return "<!-- Aucune source de donnÃ©es disponible pour le line chart -->";
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptGroupe(String chartType) throws Exception {
/* 1170 */     return getChartJavaScriptGroupe(chartType, false);
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptGroupe(String chartType, boolean isStacked) throws Exception {
/* 1174 */     String id = getCanvasId();
/* 1175 */     String selectId = "period_" + id;
/* 1176 */     StringBuilder js = new StringBuilder();
/* 1177 */     js.append("<script>\n");
/* 1178 */     js.append("(function() {\n");
/*      */ 
/*      */     
/* 1181 */     js.append("    var rawData_").append(id).append(" = {\n");
/* 1182 */     js.append("        labels: [],\n");
/* 1183 */     js.append("        datasets: []\n");
/* 1184 */     js.append("    };\n\n");
/*      */ 
/*      */     
/* 1187 */     int nbDatasets = 0;
/* 1188 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/* 1189 */       if (entry.getValue() != null && ((String[])entry.getValue()).length > 0) {
/* 1190 */         nbDatasets = ((String[])entry.getValue()).length;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/* 1196 */     for (int i = 0; i < nbDatasets; i++) {
/* 1197 */       js.append("    rawData_").append(id).append(".datasets[").append(i).append("] = [];\n");
/*      */     }
/*      */ 
/*      */     
/* 1201 */     js.append("\n");
/* 1202 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/* 1203 */       String key = entry.getKey();
/* 1204 */       if (key == null || key.trim().isEmpty())
/* 1205 */         continue;  String[] values = entry.getValue();
/*      */       
/* 1207 */       js.append("    rawData_").append(id).append(".labels.push(\"").append(escapeJson(key)).append("\");\n");
/* 1208 */       if (values != null) {
/* 1209 */         for (int k = 0; k < values.length && k < nbDatasets; k++) {
/* 1210 */           double value = 0.0D;
/*      */           try {
/* 1212 */             if (values[k] != null && !values[k].trim().isEmpty()) {
/* 1213 */               value = Utilitaire.parseNombreFrancais(values[k]);
/*      */             }
/* 1215 */           } catch (Exception e) {
/* 1216 */             value = 0.0D;
/*      */           } 
/* 1218 */           js.append("    rawData_").append(id).append(".datasets[").append(k).append("].push(").append(value).append(");\n");
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1224 */     js.append("\n    // Fonction pour regrouper les donnÃ©es par pÃ©riode\n");
/* 1225 */     js.append("    function groupByPeriod_").append(id).append("(period) {\n");
/* 1226 */     js.append("        var grouped = {};\n");
/* 1227 */     js.append("        var labels = rawData_").append(id).append(".labels;\n");
/* 1228 */     js.append("        \n");
/* 1229 */     js.append("        for (var i = 0; i < labels.length; i++) {\n");
/* 1230 */     js.append("            var date = labels[i];\n");
/* 1231 */     js.append("            var key = formatDateByPeriod(date, period);\n");
/* 1232 */     js.append("            \n");
/* 1233 */     js.append("            if (!grouped[key]) {\n");
/* 1234 */     js.append("                grouped[key] = [];\n");
/* 1235 */     js.append("                for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1236 */     js.append("                    grouped[key].push(0);\n");
/* 1237 */     js.append("                }\n");
/* 1238 */     js.append("            }\n");
/* 1239 */     js.append("            \n");
/* 1240 */     js.append("            for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1241 */     js.append("                grouped[key][d] += rawData_").append(id).append(".datasets[d][i];\n");
/* 1242 */     js.append("            }\n");
/* 1243 */     js.append("        }\n");
/* 1244 */     js.append("        \n");
/* 1245 */     js.append("        // Construire un tableau de paires [label, valeurs] pour pouvoir trier\n");
/* 1246 */     js.append("        var keys = Object.keys(grouped);\n");
/* 1247 */     js.append("        var pairs = [];\n");
/* 1248 */     js.append("        for (var i = 0; i < keys.length; i++) {\n");
/* 1249 */     js.append("            pairs.push({ label: keys[i], values: grouped[keys[i]] });\n");
/* 1250 */     js.append("        }\n");
/* 1251 */     js.append("        \n");
/* 1252 */     js.append("        // Tri des donnÃ©es selon l'ordre spÃ©cifiÃ©\n");
/* 1253 */     js.append("        var sortOrder = \"").append(this.ordre).append("\";\n");
/* 1254 */     js.append("        if (sortOrder === 'asc') {\n");
/* 1255 */     js.append("            pairs.sort(function(a, b) { return a.values[0] - b.values[0]; });\n");
/* 1256 */     js.append("        } else if (sortOrder === 'desc') {\n");
/* 1257 */     js.append("            pairs.sort(function(a, b) { return b.values[0] - a.values[0]; });\n");
/* 1258 */     js.append("        } else {\n");
/* 1259 */     js.append("            // Par dÃ©faut, trier par le label (date/clÃ©) en ordre chronologique\n");
/* 1260 */     js.append("            pairs.sort(function(a, b) { return compareDateLabels(a.label, b.label); });\n");
/* 1261 */     js.append("        }\n");
/* 1262 */     js.append("        \n");
/* 1263 */     js.append("        // Limiter les donnÃ©es si nÃ©cessaire (top N)\n");
/* 1264 */     js.append("        var limit = ").append(this.limite).append(";\n");
/* 1265 */     js.append("        if (limit > 0 && pairs.length > limit) {\n");
/* 1266 */     js.append("            pairs = pairs.slice(0, limit);\n");
/* 1267 */     js.append("        }\n");
/* 1268 */     js.append("        \n");
/* 1269 */     js.append("        // Construire le rÃ©sultat final\n");
/* 1270 */     js.append("        var result = { labels: [], datasets: [] };\n");
/* 1271 */     js.append("        for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1272 */     js.append("            result.datasets.push([]);\n");
/* 1273 */     js.append("        }\n");
/* 1274 */     js.append("        \n");
/* 1275 */     js.append("        for (var i = 0; i < pairs.length; i++) {\n");
/* 1276 */     js.append("            result.labels.push(pairs[i].label);\n");
/* 1277 */     js.append("            for (var d = 0; d < pairs[i].values.length; d++) {\n");
/* 1278 */     js.append("                result.datasets[d].push(pairs[i].values[d]);\n");
/* 1279 */     js.append("            }\n");
/* 1280 */     js.append("        }\n");
/* 1281 */     js.append("        \n");
/* 1282 */     js.append("        return result;\n");
/* 1283 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1286 */     js.append("    function formatDateByPeriod(dateStr, period) {\n");
/* 1287 */     js.append("        try {\n");
/* 1288 */     js.append("            var parts = dateStr.split('/');\n");
/* 1289 */     js.append("            if (parts.length !== 3) return dateStr;\n");
/* 1290 */     js.append("            \n");
/* 1291 */     js.append("            var day = parseInt(parts[0]);\n");
/* 1292 */     js.append("            var month = parseInt(parts[1]);\n");
/* 1293 */     js.append("            var year = parseInt(parts[2]);\n");
/* 1294 */     js.append("            var date = new Date(year, month - 1, day);\n");
/* 1295 */     js.append("            \n");
/* 1296 */     js.append("            if (period === 'jour') {\n");
/* 1297 */     js.append("                return dateStr;\n");
/* 1298 */     js.append("            } else if (period === 'semaine') {\n");
/* 1299 */     js.append("                var week = getWeekNumber(date);\n");
/* 1300 */     js.append("                return year + '-S' + (week < 10 ? '0' + week : week);\n");
/* 1301 */     js.append("            } else if (period === 'mois') {\n");
/* 1302 */     js.append("                return (month < 10 ? '0' + month : month) + '/' + year;\n");
/* 1303 */     js.append("            } else if (period === 'annee') {\n");
/* 1304 */     js.append("                return year.toString();\n");
/* 1305 */     js.append("            } else {\n");
/* 1306 */     js.append("                return dateStr;\n");
/* 1307 */     js.append("            }\n");
/* 1308 */     js.append("        } catch(e) {\n");
/* 1309 */     js.append("            return dateStr;\n");
/* 1310 */     js.append("        }\n");
/* 1311 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1314 */     js.append("    function getWeekNumber(date) {\n");
/* 1315 */     js.append("        var d = new Date(Date.UTC(date.getFullYear(), date.getMonth(), date.getDate()));\n");
/* 1316 */     js.append("        var dayNum = d.getUTCDay() || 7;\n");
/* 1317 */     js.append("        d.setUTCDate(d.getUTCDate() + 4 - dayNum);\n");
/* 1318 */     js.append("        var yearStart = new Date(Date.UTC(d.getUTCFullYear(),0,1));\n");
/* 1319 */     js.append("        return Math.ceil((((d - yearStart) / 86400000) + 1)/7);\n");
/* 1320 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1323 */     js.append("    function parseDateLabelToSortKey(label) {\n");
/* 1324 */     js.append("        if (!label || !label.trim()) return Number.MAX_SAFE_INTEGER;\n");
/* 1325 */     js.append("        label = label.trim();\n");
/* 1326 */     js.append("        try {\n");
/* 1327 */     js.append("            var parts = label.split('/');\n");
/* 1328 */     js.append("            if (parts.length === 3) {\n");
/* 1329 */     js.append("                var day = parseInt(parts[0], 10);\n");
/* 1330 */     js.append("                var month = parseInt(parts[1], 10);\n");
/* 1331 */     js.append("                var year = parseInt(parts[2], 10);\n");
/* 1332 */     js.append("                return year * 10000 + month * 100 + day;\n");
/* 1333 */     js.append("            }\n");
/* 1334 */     js.append("            if (parts.length === 2) {\n");
/* 1335 */     js.append("                var m = parseInt(parts[0], 10);\n");
/* 1336 */     js.append("                var y = parseInt(parts[1], 10);\n");
/* 1337 */     js.append("                return y * 10000 + m * 100;\n");
/* 1338 */     js.append("            }\n");
/* 1339 */     js.append("            if (label.indexOf('-S') !== -1) {\n");
/* 1340 */     js.append("                var wp = label.split('-S');\n");
/* 1341 */     js.append("                return parseInt(wp[0], 10) * 10000 + parseInt(wp[1], 10);\n");
/* 1342 */     js.append("            }\n");
/* 1343 */     js.append("            if (/^\\d{4}$/.test(label)) {\n");
/* 1344 */     js.append("                return parseInt(label, 10) * 10000;\n");
/* 1345 */     js.append("            }\n");
/* 1346 */     js.append("        } catch(e) {}\n");
/* 1347 */     js.append("        return Number.MAX_SAFE_INTEGER;\n");
/* 1348 */     js.append("    }\n\n");
/*      */     
/* 1350 */     js.append("    function compareDateLabels(a, b) {\n");
/* 1351 */     js.append("        var keyA = parseDateLabelToSortKey(a);\n");
/* 1352 */     js.append("        var keyB = parseDateLabelToSortKey(b);\n");
/* 1353 */     js.append("        if (keyA !== Number.MAX_SAFE_INTEGER && keyB !== Number.MAX_SAFE_INTEGER) return keyA - keyB;\n");
/* 1354 */     js.append("        return a < b ? -1 : a > b ? 1 : 0;\n");
/* 1355 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1358 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/* 1359 */     String def = (this.periodeParDefaut != null) ? this.periodeParDefaut.getValue() : "mois";
/* 1360 */     js.append("    var chartData = groupByPeriod_").append(id).append("('").append(def).append("');\n");
/* 1361 */     js.append("    var datasets = [];\n");
/*      */ 
/*      */     
/* 1364 */     js.append("\n    // Calcul dynamique de la hauteur pour les graphiques horizontaux\n");
/* 1365 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/* 1366 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/* 1367 */     js.append("    if (chartContainer && chartData.labels.length > 0) {\n");
/* 1368 */     js.append("        var barHeight = ").append(this.barHeightPx).append("; // hauteur par barre en pixels\n");
/* 1369 */     js.append("        var padding = ").append(this.chartPaddingPx).append("; // padding pour axes et lÃ©gende\n");
/* 1370 */     js.append("        var minHeight = 300; // hauteur minimale en pixels\n");
/* 1371 */     js.append("        var numLabels = chartData.labels.length;\n");
/* 1372 */     js.append("        var orientation = \"").append(this.orientation).append("\";\n");
/* 1373 */     js.append("        // Appliquer la hauteur dynamique uniquement pour les graphiques horizontaux\n");
/* 1374 */     js.append("        if (orientation === 'horizontal') {\n");
/* 1375 */     js.append("            var dynamicHeight = Math.max(minHeight, (numLabels * barHeight) + padding);\n");
/* 1376 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/* 1377 */     js.append("        } else {\n");
/* 1378 */     js.append("            // Pour graphiques verticaux, pas de hauteur spÃ©cifique (utilise le responsive)\n");
/* 1379 */     js.append("            chartContainer.style.height = '").append((this.dynamicChartHeight > 0) ? (this.dynamicChartHeight + "px") : "auto").append("';\n");
/* 1380 */     js.append("        }\n");
/* 1381 */     js.append("    }\n");
/*      */     
/* 1383 */     String[] legendesLabels = getLegendes();
/* 1384 */     for (int j = 0; j < nbDatasets; j++) {
/* 1385 */       String label = (legendesLabels != null && j < legendesLabels.length) ? legendesLabels[j] : ("SÃ©rie " + (j + 1));
/* 1386 */       String color = this.couleurs[j % this.couleurs.length];
/* 1387 */       String datasetType = getTypeDatasetAt(j);
/* 1388 */       boolean isLine = "line".equals(datasetType);
/*      */       
/* 1390 */       js.append("    datasets.push({\n");
/* 1391 */       js.append("        label: \"").append(escapeJson(label)).append("\",\n");
/* 1392 */       js.append("        data: chartData.datasets[").append(j).append("],\n");
/*      */ 
/*      */       
/* 1395 */       if (this.multiAxes || (this.typesDataset != null && this.typesDataset.length > 0)) {
/* 1396 */         js.append("        type: \"").append(datasetType).append("\",\n");
/*      */       }
/*      */ 
/*      */       
/* 1400 */       if (this.multiAxes && this.colValeur != null && this.colValeur.length > 1) {
/* 1401 */         js.append("        yAxisID: 'y-axis-").append(j).append("\",\n");
/*      */       }
/*      */       
/* 1404 */       if (isLine) {
/*      */         
/* 1406 */         js.append("        backgroundColor: 'rgba(0,0,0,0)',\n");
/* 1407 */         js.append("        borderColor: \"").append(color).append("\",\n");
/* 1408 */         js.append("        borderWidth: 2,\n");
/* 1409 */         js.append("        pointRadius: 3,\n");
/* 1410 */         js.append("        pointBackgroundColor: \"").append(color).append("\",\n");
/* 1411 */         js.append("        fill: false,\n");
/* 1412 */         js.append("        tension: 0.3\n");
/*      */       } else {
/*      */         
/* 1415 */         js.append("        backgroundColor: \"").append(color).append("\",\n");
/* 1416 */         js.append("        borderColor: \"").append(color).append("\",\n");
/* 1417 */         js.append("        borderWidth: 1\n");
/*      */       } 
/* 1419 */       js.append("    });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1423 */     String effectiveChartType = chartType;
/* 1424 */     if ("bar".equals(chartType) && "horizontal".equalsIgnoreCase(this.orientation)) {
/* 1425 */       effectiveChartType = "horizontalBar";
/*      */     }
/*      */     
/* 1428 */     js.append("\n    var chart_").append(id).append(" = new Chart(ctx").append(id).append(", {\n");
/* 1429 */     js.append("        type: \"").append(effectiveChartType).append("\",\n");
/* 1430 */     js.append("        data: {\n");
/* 1431 */     js.append("            labels: chartData.labels,\n");
/* 1432 */     js.append("            datasets: datasets\n");
/* 1433 */     js.append("        },\n");
/* 1434 */     appendChartOptions(js, chartType, isStacked);
/* 1435 */     js.append("    });\n\n");
/*      */ 
/*      */     
/* 1438 */     js.append("    var selector = document.getElementById(\"").append(selectId).append("\");\n");
/* 1439 */     js.append("    if (selector) {\n");
/* 1440 */     js.append("        selector.addEventListener('change', function() {\n");
/* 1441 */     js.append("            var newData = groupByPeriod_").append(id).append("(this.value);\n");
/* 1442 */     js.append("            chart_").append(id).append(".data.labels = newData.labels;\n");
/* 1443 */     js.append("            for (var i = 0; i < newData.datasets.length; i++) {\n");
/* 1444 */     js.append("                chart_").append(id).append(".data.datasets[i].data = newData.datasets[i];\n");
/* 1445 */     js.append("            }\n");
/* 1446 */     js.append("            chart_").append(id).append(".update();\n");
/* 1447 */     js.append("        });\n");
/* 1448 */     js.append("    }\n");
/*      */     
/* 1450 */     js.append("})();\n");
/* 1451 */     js.append("</script>\n");
/* 1452 */     return js.toString();
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptSimple(String chartType) throws Exception {
/* 1456 */     return getChartJavaScriptSimple(chartType, false);
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptSimple(String chartType, boolean isStacked) throws Exception {
/* 1460 */     ClassMAPTable[] data = this.pageRecherche.getTableau().getData();
/* 1461 */     String[] sommeAffiche = getColValeur();
/*      */     
/* 1463 */     if (data == null || data.length == 0 || sommeAffiche == null || sommeAffiche.length == 0) {
/* 1464 */       return "<!-- Aucune donnÃ©e disponible pour le " + chartType + " chart -->";
/*      */     }
/*      */     
/* 1467 */     String id = getCanvasId();
/* 1468 */     StringBuilder js = new StringBuilder();
/* 1469 */     js.append("<script>\n");
/* 1470 */     js.append("(function() {\n");
/*      */ 
/*      */     
/* 1473 */     js.append("    var pairs = [];\n");
/* 1474 */     for (int r = 0; r < data.length; r++) {
/* 1475 */       Object lbl = data[r].getValeur(getColAffiche()[0]);
/* 1476 */       js.append("    pairs.push({ label: \"").append(escapeJson((lbl != null) ? lbl.toString() : "")).append("\", values: [");
/*      */       
/* 1478 */       for (int j = 0; j < sommeAffiche.length; j++) {
/* 1479 */         if (j > 0) js.append(", "); 
/* 1480 */         Object val = data[r].getValeur(sommeAffiche[j]);
/* 1481 */         double num = 0.0D;
/*      */         try {
/* 1483 */           if (val != null && !val.toString().trim().isEmpty()) {
/* 1484 */             num = Double.parseDouble(val.toString().trim().replace(",", ".").replaceAll("[^\\d.]", ""));
/*      */           }
/* 1486 */         } catch (Exception exception) {}
/* 1487 */         js.append(num);
/*      */       } 
/* 1489 */       js.append("] });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1493 */     js.append("\n    // Tri des donnÃ©es\n");
/*      */     
/* 1495 */     js.append("    function parseDateLabelToSortKey(label) {\n");
/* 1496 */     js.append("        if (!label || !label.trim()) return Number.MAX_SAFE_INTEGER;\n");
/* 1497 */     js.append("        label = label.trim();\n");
/* 1498 */     js.append("        try {\n");
/* 1499 */     js.append("            var parts = label.split('/');\n");
/* 1500 */     js.append("            if (parts.length === 3) {\n");
/* 1501 */     js.append("                return parseInt(parts[2],10)*10000 + parseInt(parts[1],10)*100 + parseInt(parts[0],10);\n");
/* 1502 */     js.append("            }\n");
/* 1503 */     js.append("            if (parts.length === 2) {\n");
/* 1504 */     js.append("                return parseInt(parts[1],10)*10000 + parseInt(parts[0],10)*100;\n");
/* 1505 */     js.append("            }\n");
/* 1506 */     js.append("            if (label.indexOf('-S') !== -1) {\n");
/* 1507 */     js.append("                var wp = label.split('-S');\n");
/* 1508 */     js.append("                return parseInt(wp[0],10)*10000 + parseInt(wp[1],10);\n");
/* 1509 */     js.append("            }\n");
/* 1510 */     js.append("            if (/^\\d{4}$/.test(label)) return parseInt(label,10)*10000;\n");
/* 1511 */     js.append("        } catch(e) {}\n");
/* 1512 */     js.append("        return Number.MAX_SAFE_INTEGER;\n");
/* 1513 */     js.append("    }\n");
/* 1514 */     js.append("    function compareDateLabels(a, b) {\n");
/* 1515 */     js.append("        var kA = parseDateLabelToSortKey(a), kB = parseDateLabelToSortKey(b);\n");
/* 1516 */     js.append("        if (kA !== Number.MAX_SAFE_INTEGER && kB !== Number.MAX_SAFE_INTEGER) return kA - kB;\n");
/* 1517 */     js.append("        return a < b ? -1 : a > b ? 1 : 0;\n");
/* 1518 */     js.append("    }\n");
/* 1519 */     if ("asc".equals(this.ordre)) {
/* 1520 */       js.append("    pairs.sort(function(a, b) { return a.values[0] - b.values[0]; });\n");
/* 1521 */     } else if ("desc".equals(this.ordre)) {
/* 1522 */       js.append("    pairs.sort(function(a, b) { return b.values[0] - a.values[0]; });\n");
/*      */     } else {
/*      */       
/* 1525 */       js.append("    pairs.sort(function(a, b) { return compareDateLabels(a.label, b.label); });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1529 */     if (this.limite > 0) {
/* 1530 */       js.append("    // Limiter au top ").append(this.limite).append("\n");
/* 1531 */       js.append("    if (pairs.length > ").append(this.limite).append(") {\n");
/* 1532 */       js.append("        pairs = pairs.slice(0, ").append(this.limite).append(");\n");
/* 1533 */       js.append("    }\n");
/*      */     } 
/*      */ 
/*      */     
/* 1537 */     js.append("\n    var labels = [];\n"); int c;
/* 1538 */     for (c = 0; c < sommeAffiche.length; c++) {
/* 1539 */       js.append("    var data").append(c).append(" = [];\n");
/*      */     }
/* 1541 */     js.append("    for (var i = 0; i < pairs.length; i++) {\n");
/* 1542 */     js.append("        labels.push(pairs[i].label);\n");
/* 1543 */     for (c = 0; c < sommeAffiche.length; c++) {
/* 1544 */       js.append("        data").append(c).append(".push(pairs[i].values[").append(c).append("]);\n");
/*      */     }
/* 1546 */     js.append("    }\n");
/*      */     
/* 1548 */     js.append("\n");
/* 1549 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/* 1552 */     js.append("    // Calcul dynamique de la hauteur pour les graphiques horizontaux\n");
/* 1553 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/* 1554 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/* 1555 */     js.append("    if (chartContainer && labels.length > 0) {\n");
/* 1556 */     js.append("        var barHeight = ").append(this.barHeightPx).append("; // hauteur par barre en pixels\n");
/* 1557 */     js.append("        var padding = ").append(this.chartPaddingPx).append("; // padding pour axes et lÃ©gende\n");
/* 1558 */     js.append("        var minHeight = 300; // hauteur minimale en pixels\n");
/* 1559 */     js.append("        var numLabels = labels.length;\n");
/* 1560 */     js.append("        var orientation = \"").append(this.orientation).append("\";\n");
/* 1561 */     js.append("        // Appliquer la hauteur dynamique uniquement pour les graphiques horizontaux\n");
/* 1562 */     js.append("        if (orientation === 'horizontal') {\n");
/* 1563 */     js.append("            var dynamicHeight = Math.max(minHeight, (numLabels * barHeight) + padding);\n");
/* 1564 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/* 1565 */     js.append("        } else {\n");
/* 1566 */     js.append("            // Pour graphiques verticaux, pas de hauteur spÃ©cifique (utilise le responsive)\n");
/* 1567 */     js.append("            chartContainer.style.height = 'auto';\n");
/* 1568 */     js.append("        }\n");
/* 1569 */     js.append("    }\n");
/* 1570 */     js.append("\n");
/* 1571 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*      */ 
/*      */     
/* 1574 */     String effectiveChartType = chartType;
/* 1575 */     if ("bar".equals(chartType) && "horizontal".equalsIgnoreCase(this.orientation)) {
/* 1576 */       effectiveChartType = "horizontalBar";
/*      */     }
/*      */     
/* 1579 */     js.append("        type: \"").append(effectiveChartType).append("\",\n");
/* 1580 */     js.append("        data: {\n");
/* 1581 */     js.append("            labels: labels,\n");
/* 1582 */     js.append("            datasets: [\n");
/*      */     
/* 1584 */     String[] legendesLabels = getLegendes();
/* 1585 */     for (int i = 0; i < sommeAffiche.length; i++) {
/* 1586 */       String dsLabel = (legendesLabels != null && i < legendesLabels.length) ? legendesLabels[i] : sommeAffiche[i];
/* 1587 */       String color = this.couleurs[i % this.couleurs.length];
/* 1588 */       String datasetType = getTypeDatasetAt(i);
/* 1589 */       boolean isLine = "line".equals(datasetType);
/*      */       
/* 1591 */       js.append("                {\n");
/* 1592 */       js.append("                    label: \"").append(escapeJson(dsLabel)).append("\",\n");
/* 1593 */       js.append("                    data: data").append(i).append(",\n");
/*      */ 
/*      */       
/* 1596 */       if (this.multiAxes || (this.typesDataset != null && this.typesDataset.length > 0)) {
/* 1597 */         js.append("                    type: \"").append(datasetType).append("\",\n");
/*      */       }
/*      */ 
/*      */       
/* 1601 */       if (this.multiAxes && sommeAffiche.length > 1) {
/* 1602 */         js.append("                    yAxisID: 'y-axis-").append(i).append("\",\n");
/*      */       }
/*      */       
/* 1605 */       if (isLine) {
/*      */         
/* 1607 */         js.append("                    backgroundColor: 'rgba(0,0,0,0)',\n");
/* 1608 */         js.append("                    borderColor: \"").append(color).append("\",\n");
/* 1609 */         js.append("                    borderWidth: 2,\n");
/* 1610 */         js.append("                    pointRadius: 3,\n");
/* 1611 */         js.append("                    pointBackgroundColor: \"").append(color).append("\",\n");
/* 1612 */         js.append("                    fill: false,\n");
/* 1613 */         js.append("                    tension: 0.3\n");
/*      */       } else {
/*      */         
/* 1616 */         js.append("                    backgroundColor: \"").append(color).append("\",\n");
/* 1617 */         js.append("                    borderColor: \"").append(color).append("\",\n");
/* 1618 */         js.append("                    borderWidth: 1\n");
/*      */       } 
/* 1620 */       js.append("                }");
/* 1621 */       if (i < sommeAffiche.length - 1) js.append(","); 
/* 1622 */       js.append("\n");
/*      */     } 
/*      */     
/* 1625 */     js.append("            ]\n");
/* 1626 */     js.append("        },\n");
/* 1627 */     appendChartOptions(js, chartType, isStacked);
/* 1628 */     js.append("    });\n");
/* 1629 */     js.append("})();\n");
/* 1630 */     js.append("</script>\n");
/* 1631 */     return js.toString();
/*      */   }
/*      */   
/*      */   public String getOrientation() {
/* 1635 */     return this.orientation;
/*      */   }
/*      */   
/*      */   public void setOrientation(String orientation) {
/* 1639 */     this.orientation = orientation;
/*      */   }
/*      */   
/*      */   public Map<String, String[]> getDataChart() {
/* 1643 */     return this.dataChart;
/*      */   }
/*      */   
/*      */   public void setDataChart(Map<String, String[]> dataChart) {
/* 1647 */     this.dataChart = dataChart;
/*      */   }
/*      */   
/*      */   public String[] getLegendes() {
/* 1651 */     return this.legendes;
/*      */   }
/*      */   
/*      */   public void setLegendes(String[] legendes) {
/* 1655 */     this.legendes = legendes;
/*      */   }
/*      */   
/*      */   public boolean isAfficherLegende() {
/* 1659 */     return this.afficherLegende;
/*      */   }
/*      */   
/*      */   public void setAfficherLegende(boolean afficherLegende) {
/* 1663 */     this.afficherLegende = afficherLegende;
/*      */   }
/*      */   
/*      */   public String getPositionLegende() {
/* 1667 */     return this.positionLegende;
/*      */   }
/*      */   
/*      */   public void setPositionLegende(String positionLegende) {
/* 1671 */     this.positionLegende = positionLegende;
/*      */   }
/*      */   
/*      */   public String[] getColAffiche() {
/* 1675 */     return this.colAffiche;
/*      */   }
/*      */   
/*      */   public void setColAffiche(String[] colAffiche) {
/* 1679 */     this.colAffiche = colAffiche;
/*      */   }
/*      */   
/*      */   public String[] getColCroisee() {
/* 1683 */     return this.colCroisee;
/*      */   }
/*      */   
/*      */   public void setColCroisee(String[] colCroisee) {
/* 1687 */     this.colCroisee = colCroisee;
/*      */   }
/*      */   
/*      */   public String getOrdre() {
/* 1691 */     return this.ordre;
/*      */   }
/*      */   
/*      */   public void setOrdre(String ordre) {
/* 1695 */     this.ordre = ordre;
/*      */   }
/*      */   
/*      */   public int getLimite() {
/* 1699 */     return this.limite;
/*      */   }
/*      */   
/*      */   public void setLimite(int limite) {
/* 1703 */     this.limite = limite;
/*      */   }
/*      */   
/*      */   public String[] getUnite() {
/* 1707 */     return this.unite;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUniteAt(int index) {
/* 1715 */     if (this.unite == null || index < 0 || this.unite.length == 0) {
/* 1716 */       return "";
/*      */     }
/* 1718 */     if (index >= this.unite.length) {
/* 1719 */       index %= this.unite.length;
/*      */     }
/* 1721 */     if (this.unite[index] == null) {
/* 1722 */       return "";
/*      */     }
/* 1724 */     return this.unite[index];
/*      */   }
/*      */   
/*      */   public void setUnite(String[] unite) {
/* 1728 */     this.unite = unite;
/*      */   }
/*      */   
/*      */   public void setUnite(String unite) {
/* 1732 */     if (unite != null) {
/* 1733 */       this.unite = new String[] { unite };
/*      */     } else {
/* 1735 */       this.unite = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setAWhere(String where) {
/* 1740 */     if (getPageRecherche() != null) {
/* 1741 */       getPageRecherche().setAWhere(where);
/*      */     }
/*      */     
/* 1744 */     if (getPageRechercheGroupe() != null) {
/* 1745 */       getPageRechercheGroupe().setAWhere(where);
/*      */     }
/*      */   }
/*      */   
/*      */   public String[] getTypesDataset() {
/* 1750 */     return this.typesDataset;
/*      */   }
/*      */   
/*      */   public void setTypesDataset(String[] typesDataset) {
/* 1754 */     this.typesDataset = typesDataset;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTypeDatasetAt(int index) {
/* 1762 */     if (this.typesDataset == null || index < 0 || index >= this.typesDataset.length || this.typesDataset[index] == null) {
/* 1763 */       return getType().getVal();
/*      */     }
/* 1765 */     return this.typesDataset[index];
/*      */   }
/*      */   
/*      */   public boolean isMultiAxes() {
/* 1769 */     return this.multiAxes;
/*      */   }
/*      */   
/*      */   public void setMultiAxes(boolean multiAxes) {
/* 1773 */     this.multiAxes = multiAxes;
/*      */   }
/*      */   
/*      */   public int getEtat() {
/* 1777 */     return this.etat;
/*      */   }
/*      */   
/*      */   public void setEtat(int etat) {
/* 1781 */     this.etat = etat;
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardGraph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */