/*      */ package affichage;
/*      */ 
/*      */ import bean.AdminGen;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ResultatEtSomme;
/*      */ import constante.ConstanteDashboard;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collection;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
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
/*      */ public class DashboardGraphOpt
/*      */ {
/*      */   private String icon;
/*      */   private String[] couleurs;
/*      */   private String backgroundColor;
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
/*      */   private String lien;
/*      */   private String[] legendes;
/*      */   private boolean afficherLegende;
/*      */   
/*      */   public DashboardChartData getChartData() {
/*   51 */     return this.chartData;
/*      */   }
/*      */   private String positionLegende; private String orientation; private String ordre; private int limite; private String[] unite; private String[] typesDataset; private boolean multiAxes; private Map<String, String[]> dataChart; private int dynamicChartHeight; private int dynamicChartWidth; private int barHeightPx; private int chartPaddingPx; private int etat; ClassMAPTable[] dataDirecteLigne; private ResultatEtSomme rs; private boolean kpiLibre; private String valeur; private DashboardKpiData kpiData; private DashboardChartData chartData;
/*      */   public void setChartData(DashboardChartData chartData) {
/*   55 */     this.chartData = chartData;
/*      */   }
/*      */   
/*      */   public DashboardKpiData getKpiData() {
/*   59 */     return this.kpiData;
/*      */   }
/*      */   
/*      */   public void setKpiData(DashboardKpiData kpiData) {
/*   63 */     this.kpiData = kpiData;
/*      */   }
/*      */   
/*      */   public String getValeur() {
/*   67 */     return this.valeur;
/*      */   }
/*      */   
/*      */   public void setValeur(String valeur) {
/*   71 */     this.valeur = valeur;
/*      */   }
/*      */   
/*      */   public boolean isKpiLibre() {
/*   75 */     return this.kpiLibre;
/*      */   }
/*      */   
/*      */   public void setKpiLibre(boolean kpiLibre) {
/*   79 */     this.kpiLibre = kpiLibre;
/*      */   }
/*      */   
/*      */   public ResultatEtSomme getRs() {
/*   83 */     return this.rs;
/*      */   }
/*      */   
/*      */   public void setRs(ResultatEtSomme rs) {
/*   87 */     this.rs = rs;
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] getDataDirecteLigne() {
/*   91 */     if (this.dataDirecteLigne == null) {
/*   92 */       return (ClassMAPTable[])getRs().getResultat();
/*      */     }
/*   94 */     return this.dataDirecteLigne;
/*      */   }
/*      */   
/*      */   public void setDataDirecteLigne(ClassMAPTable[] dataDirecteLigne) {
/*   98 */     this.dataDirecteLigne = dataDirecteLigne;
/*      */   }
/*      */   
/*      */   public DashboardGraphOpt(ResultatEtSomme rs, String[] colCroisee, String[] legendes, DashboardGraphType type) {
/*  102 */     this();
/*  103 */     setRs(rs);
/*  104 */     setColCroisee(colCroisee);
/*  105 */     setType(type);
/*  106 */     setLegendes(legendes);
/*  107 */     setOrdre("");
/*      */   }
/*      */   
/*      */   public void creerGraph() throws Exception {
/*  111 */     setEtat(ConstanteDashboard.ETAT_PAGE_CREE);
/*  112 */     if (this.type != DashboardGraphType.kpiComparatif && this.type != DashboardGraphType.funnel && this.type != DashboardGraphType.barChart && this.colCroisee != null)
/*      */     {
/*  114 */       preparerDataGroupeRS();
/*      */     }
/*  116 */     makeHtml();
/*      */   }
/*      */   
/*      */   public DashboardGraphOpt() {
/*  120 */     setBackgroundColor(ConstanteDashboard.DEFAULT_GRAPH_BACKGROUND_COLOR);
/*  121 */     setType(DashboardGraphType.UNDEFINED);
/*  122 */     setCouleurs(ConstanteDashboard.DEFAULT_COLORS);
/*  123 */     setColSpan(4);
/*  124 */     setSansRecap(true);
/*  125 */     setAvecDate(true);
/*  126 */     setIcon("");
/*  127 */     setLienPage("#");
/*  128 */     setDateColonne("daty");
/*  129 */     setDynamicChartWidth(0);
/*  130 */     setDynamicChartHeight(300);
/*  131 */     setOrdre("");
/*  132 */     setOrientation("vertical");
/*  133 */     setPositionLegende("bottom");
/*  134 */     setAfficherLegende(true);
/*  135 */     setLimite(0);
/*  136 */     setMultiAxes(false);
/*  137 */     setBarHeightPx(28);
/*  138 */     setChartPaddingPx(80);
/*  139 */     setColCroisee(new String[0]);
/*      */   }
/*      */   
/*      */   public DashboardGraphOpt(DashboardGraphOpt sourceGraphe, DashboardGraphType type) {
/*  143 */     this();
/*  144 */     setRs(sourceGraphe.getRs());
/*  145 */     setColCroisee(sourceGraphe.getColCroisee());
/*  146 */     setDataChart(sourceGraphe.getDataChart());
/*  147 */     setChartData(sourceGraphe.getChartData());
/*  148 */     setType(type);
/*  149 */     setColValeur(sourceGraphe.getColValeur());
/*  150 */     setColSpan(sourceGraphe.getColSpan());
/*  151 */     setLegendes(sourceGraphe.getLegendes());
/*  152 */     setCouleurs(sourceGraphe.getCouleurs());
/*  153 */     setBackgroundColor(ConstanteDashboard.DEFAULT_GRAPH_BACKGROUND_COLOR);
/*  154 */     setTitre(sourceGraphe.getTitre());
/*  155 */     setUnite((sourceGraphe.getUnite() != null) ? (String[])sourceGraphe.getUnite().clone() : null);
/*  156 */     setTypesDataset((sourceGraphe.getTypesDataset() != null) ? (String[])sourceGraphe.getTypesDataset().clone() : null);
/*  157 */     setMultiAxes(sourceGraphe.isMultiAxes());
/*      */   }
/*      */   
/*      */   public DashboardGraphOpt transformer(DashboardGraphType type) {
/*  161 */     return new DashboardGraphOpt(this, type);
/*      */   }
/*      */ 
/*      */   
/*      */   public String getIcon() {
/*  166 */     return this.icon;
/*      */   }
/*      */   
/*      */   public void setIcon(String icon) {
/*  170 */     this.icon = icon;
/*      */   }
/*      */   
/*      */   public String[] getCouleurs() {
/*  174 */     return this.couleurs;
/*      */   }
/*      */   
/*      */   public void setCouleurs(String[] couleurs) {
/*  178 */     this.couleurs = couleurs;
/*      */   }
/*      */   
/*      */   public String getBackgroundColor() {
/*  182 */     return this.backgroundColor;
/*      */   }
/*      */   
/*      */   public void setBackgroundColor(String backgroundColor) {
/*  186 */     this.backgroundColor = backgroundColor;
/*      */   }
/*      */   
/*      */   public DashboardGraphType getType() {
/*  190 */     return this.type;
/*      */   }
/*      */   
/*      */   public void setType(DashboardGraphType type) {
/*  194 */     this.type = type;
/*      */   }
/*      */   
/*      */   public void makeHtml() throws Exception {
/*  198 */     String html = "";
/*  199 */     switch (this.type) {
/*      */       case KPI:
/*  201 */         html = makeKpiCaHtml();
/*      */         break;
/*      */       case kpiComparatif:
/*  204 */         html = makeKpiComparatifHtml();
/*      */         break;
/*      */       case CARD:
/*  207 */         html = makeCardHtml();
/*      */         break;
/*      */       case PIE:
/*  210 */         html = makePieHtml();
/*  211 */         html = html + getPieJavaScript();
/*      */         break;
/*      */       
/*      */       case DOUGHNUT:
/*  215 */         html = makePieHtml();
/*  216 */         html = html + getDoughnutJavaScript();
/*      */         break;
/*      */       case funnel:
/*  219 */         html = makeFunnelHtml();
/*  220 */         html = html + getFunnelJavaScript();
/*      */         break;
/*      */       case barChart:
/*  223 */         html = makeBarChartHtml();
/*      */         break;
/*      */       case BAR:
/*  226 */         html = makeBarHtml();
/*  227 */         html = html + getBarJavaScript(false);
/*      */         break;
/*      */       case STACKED_BAR:
/*  230 */         html = makeStackedBarHtml();
/*  231 */         html = html + getBarJavaScript(true);
/*      */         break;
/*      */       case LINE:
/*  234 */         html = makeLineHtml();
/*  235 */         html = html + getLineJavaScript();
/*      */         break;
/*      */     } 
/*      */     
/*  239 */     setHtml(html);
/*      */   }
/*      */   
/*      */   public boolean isAvecDate() {
/*  243 */     return this.avecDate;
/*      */   }
/*      */   
/*      */   public void setAvecDate(boolean avecDate) {
/*  247 */     this.avecDate = avecDate;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getLienPage() {
/*  252 */     return this.lienPage;
/*      */   }
/*      */   
/*      */   public void setLienPage(String lienPage) {
/*  256 */     this.lienPage = lienPage;
/*      */   }
/*      */   
/*      */   public void setCanvasId(String canvasId) {
/*  260 */     this.canvasId = canvasId;
/*      */   }
/*      */   
/*      */   public String getCanvasId() {
/*  264 */     if (this.canvasId == null) {
/*  265 */       return "canvas_" + getType().getVal() + "_" + System.currentTimeMillis();
/*      */     }
/*  267 */     return this.canvasId;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/*  271 */     this.titre = titre;
/*      */   }
/*      */   
/*      */   public void setColSpan(int colSpan) {
/*  275 */     this.colSpan = colSpan;
/*      */   }
/*      */   
/*      */   public int getColSpan() {
/*  279 */     return this.colSpan;
/*      */   }
/*      */   
/*      */   public void setColValeur(String[] colValeur) {
/*  283 */     this.colValeur = colValeur;
/*      */   }
/*      */   
/*      */   public String[] getColValeur() {
/*  287 */     return this.colValeur;
/*      */   }
/*      */   
/*      */   public void setSansRecap(boolean sansRecap) {
/*  291 */     this.sansRecap = sansRecap;
/*      */   }
/*      */   
/*      */   public boolean isSansRecap() {
/*  295 */     return this.sansRecap;
/*      */   }
/*      */   
/*      */   public String getRecap() {
/*  299 */     return this.recap;
/*      */   }
/*      */   
/*      */   public void setRecap(String recap) {
/*  303 */     this.recap = recap;
/*      */   }
/*      */   
/*      */   public String getDateColonne() {
/*  307 */     return this.dateColonne;
/*      */   }
/*      */   
/*      */   public void setDateColonne(String dateColonne) {
/*  311 */     this.dateColonne = dateColonne;
/*      */   }
/*      */   
/*      */   public String getTitre() {
/*  315 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setHtml(String html) {
/*  319 */     this.html = html;
/*      */   }
/*      */   
/*      */   public String getHtml() {
/*  323 */     return this.html;
/*      */   }
/*      */   
/*      */   public String getLien() {
/*  327 */     return this.lien;
/*      */   }
/*      */   
/*      */   public void setLien(String lien) {
/*  331 */     this.lien = lien;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDynamicChartHeight() {
/*  337 */     return this.dynamicChartHeight;
/*      */   }
/*      */   
/*      */   public void setDynamicChartHeight(int height) {
/*  341 */     this.dynamicChartHeight = height;
/*      */   }
/*      */   
/*      */   public int getDynamicChartWidth() {
/*  345 */     return this.dynamicChartWidth;
/*      */   }
/*      */   
/*      */   public void setDynamicChartWidth(int width) {
/*  349 */     this.dynamicChartWidth = width;
/*      */   }
/*      */   
/*      */   public int getBarHeightPx() {
/*  353 */     return this.barHeightPx;
/*      */   }
/*      */   
/*      */   public void setBarHeightPx(int barHeightPx) {
/*  357 */     this.barHeightPx = barHeightPx;
/*      */   }
/*      */   
/*      */   public int getChartPaddingPx() {
/*  361 */     return this.chartPaddingPx;
/*      */   }
/*      */   
/*      */   public void setChartPaddingPx(int chartPaddingPx) {
/*  365 */     this.chartPaddingPx = chartPaddingPx;
/*      */   }
/*      */ 
/*      */   
/*      */   public String makeUnitCardFooter(String libelle, String somme, int index) {
/*  370 */     return "<div class=\"dashboard-card-row\"><span class=\"Label12pxRegular dashboard-card-label\">" + libelle + "</span><span class=\"Body12pxRegular dashboard-card-value\">" + somme + getUniteAt(index) + "</span></div>";
/*      */   }
/*      */   
/*      */   public String makeCardFooter(String key, String[] values) {
/*  374 */     StringBuilder html = new StringBuilder("<div class=\"dashboard-card-footer\">");
/*  375 */     if (key == null && values == null && this.colCroisee == null && this.colValeur.length > 1) {
/*  376 */       ClassMAPTable[] data = (ClassMAPTable[])this.rs.getResultat();
/*  377 */       for (int i = 0; i < this.colValeur.length; i++) {
/*  378 */         String somme = Utilitaire.formaterAr(AdminGen.calculSommeDouble(data, this.colValeur[i]));
/*  379 */         html.append(makeUnitCardFooter(getLegendes()[i], somme, i));
/*      */       }
/*      */     
/*  382 */     } else if (key != null && values != null) {
/*  383 */       for (int i = 0; i < values.length; i++) {
/*  384 */         html.append(makeUnitCardFooter(this.legendes[i], Utilitaire.formaterAr(Double.valueOf(values[i]).doubleValue()), i));
/*      */       }
/*      */     } else {
/*      */       
/*  388 */       return "";
/*      */     } 
/*  390 */     html.append("</div>");
/*  391 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String makeCardTitle(String libelle, String somme) {
/*  395 */     StringBuilder html = new StringBuilder();
/*      */     
/*  397 */     html.append("<div class=\"dashboard-card-info\">");
/*  398 */     if (!isSansRecap()) {
/*  399 */       html.append("<div class=\"h520pxSemibold dashboard-card-title\">").append(getRecap()).append("</div>");
/*      */     }
/*  401 */     html.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(libelle).append("</div>");
/*  402 */     if (somme != null && !somme.isEmpty()) {
/*  403 */       html.append("<div class=\"dashboard-card-row Body14pxSemiBold\"><span class=\"dashboard-card-value\">").append(somme).append(getUniteAt(0)).append("</span></div>");
/*      */     }
/*  405 */     html.append("</div>");
/*  406 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String makeCardHtml() {
/*  410 */     if (this.colCroisee == null) {
/*  411 */       return makeCardHtml(null, null);
/*      */     }
/*  413 */     StringBuilder html = new StringBuilder();
/*  414 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/*  415 */       html.append(makeCardHtml(entry.getKey(), entry.getValue()));
/*      */     }
/*  417 */     return html.toString();
/*      */   }
/*      */   public String makeCardHtml(String key, String[] values) {
/*  420 */     String html = "<div id='" + getCanvasId() + "' class=\"col-md-" + getColSpan() + " col-sm-6\"><div class=\"dashboard-card-wrapper\"><a href=\"" + getLienPage() + "\" class=\"dashboard-card-link\"><div class=\"box dashboard-card clickable\" style=\"background-color: " + getBackgroundColor() + ";\"><div class=\"box-body\"><div class=\" dashboard-card-header\"><div class=\"dashboard-card-content\">";
/*  421 */     if (getIcon() != null && !getIcon().trim().isEmpty()) {
/*  422 */       html = html + "<div class=\"dashboard-card-avatar\"><span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">" + getIcon() + "</span></div>";
/*      */     }
/*  424 */     String somme = null;
/*  425 */     String libelle = getTitre();
/*  426 */     if (key == null && values == null && this.colCroisee == null && this.colValeur.length == 1) {
/*  427 */       ClassMAPTable[] data = (ClassMAPTable[])this.rs.getResultat();
/*  428 */       somme = Utilitaire.formaterAr(AdminGen.calculSommeDouble(data, this.colValeur[0]));
/*      */     } else {
/*  430 */       libelle = key;
/*  431 */       if (libelle == null) {
/*  432 */         return "";
/*      */       }
/*  434 */       if (values != null && values.length == 1) {
/*  435 */         somme = values[0];
/*      */       }
/*      */     } 
/*  438 */     if (libelle == null) {
/*  439 */       libelle = getTitre();
/*      */     }
/*  441 */     html = html + makeCardTitle(libelle, somme) + "</div></div></div>";
/*  442 */     html = html + makeCardFooter(key, values) + "</div></a></div></div>";
/*  443 */     return html;
/*      */   }
/*      */   
/*      */   public String makeKpiCaHtml() {
/*  447 */     ClassMAPTable[] data = (ClassMAPTable[])this.rs.getResultat();
/*  448 */     String value = "";
/*  449 */     if (isKpiLibre()) {
/*  450 */       value = this.valeur;
/*      */     } else {
/*  452 */       value = Utilitaire.formaterAr(AdminGen.calculSommeDouble(data, this.colValeur[0]));
/*      */     } 
/*  454 */     String unite = getUnite()[0];
/*  455 */     if (unite == null) {
/*  456 */       unite = "";
/*      */     }
/*  458 */     String couleur = "";
/*  459 */     if (this.couleurs.length != 0) {
/*  460 */       couleur = " style=\"background-color: " + this.couleurs[0] + " !important;\"";
/*      */     }
/*  462 */     return "<div class=\"col-md-12\" style=\"margin-bottom: 20px;\">\n<a  href=\"#\" class=\"kpi-card-modern kpi-blue-theme\" " + couleur + " >\n<h3 class=\"kpi-title\">" + 
/*      */       
/*  464 */       getTitre() + "</h3>\n<div class=\"kpi-main-val\">" + value + " " + unite + "</div> \n</a>\n</div>";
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
/*      */   public String makeFunnelHtml() {
/*  479 */     requireChartData();
/*  480 */     String id = getCanvasId();
/*  481 */     StringBuilder html = new StringBuilder();
/*  482 */     html.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12 apj-data-chart-column\">\n");
/*  483 */     html.append("  <section class=\"apj-data-chart-card\">\n");
/*  484 */     html.append("    <h2>").append(escapeKpiHtml(this.titre)).append("</h2>\n");
/*  485 */     html.append("    <div class=\"apj-funnel-canvas\"><canvas id=\"").append(escapeKpiHtml(id)).append("\"></canvas></div>\n");
/*  486 */     html.append("    <div class=\"apj-funnel-legend\">\n");
/*  487 */     for (DashboardChartData.Item item : this.chartData.getItems()) {
/*  488 */       html.append("      <div><i style=\"background:").append(safeChartColor(item.getColor())).append("\"></i>");
/*  489 */       html.append("<span>").append(escapeKpiHtml(item.getLabel())).append("</span>");
/*  490 */       html.append("<em>").append(escapeKpiHtml(chartDisplayValue(item))).append("</em></div>\n");
/*      */     } 
/*  492 */     html.append("    </div>\n");
/*  493 */     html.append("  </section>\n");
/*  494 */     html.append("</div>\n");
/*  495 */     return html.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public String makeBarChartHtml() {
/*  500 */     requireChartData();
/*  501 */     double max = 0.0D;
/*  502 */     for (DashboardChartData.Item item : this.chartData.getItems()) {
/*  503 */       max = Math.max(max, item.getValue());
/*      */     }
/*  505 */     StringBuilder html = new StringBuilder();
/*  506 */     html.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12 apj-data-chart-column\">\n");
/*  507 */     html.append("  <section class=\"apj-data-chart-card\">\n");
/*  508 */     html.append("    <h2>").append(escapeKpiHtml(this.titre)).append("</h2>\n");
/*  509 */     html.append("    <div class=\"apj-bar-chart-list\">\n");
/*  510 */     for (DashboardChartData.Item item : this.chartData.getItems()) {
/*  511 */       double percent = (max == 0.0D || item.getValue() == 0.0D) ? 0.0D : (60.0D + item.getValue() * 40.0D / max);
/*  512 */       html.append("      <div class=\"apj-bar-chart-row\">");
/*  513 */       html.append("<div class=\"apj-bar-chart-fill\" style=\"width:").append(percent).append("%; background:linear-gradient(90deg, ");
/*  514 */       html.append(safeChartColor(item.getColor())).append(", #e5ecfc)\"></div>");
/*  515 */       html.append("<span>").append(escapeKpiHtml(item.getLabel())).append("</span>");
/*  516 */       html.append("<strong>").append(escapeKpiHtml(chartDisplayValue(item))).append("</strong>");
/*  517 */       html.append("</div>\n");
/*      */     } 
/*  519 */     html.append("    </div>\n");
/*  520 */     html.append("  </section>\n");
/*  521 */     html.append("</div>\n");
/*  522 */     return html.toString();
/*      */   }
/*      */   
/*      */   public String getFunnelJavaScript() {
/*  526 */     requireChartData();
/*  527 */     StringBuilder js = new StringBuilder();
/*  528 */     js.append("<script>\n");
/*  529 */     js.append("(function () {\n");
/*  530 */     js.append("    var canvas = document.getElementById(\"").append(escapeChartJson(getCanvasId())).append("\");\n");
/*  531 */     js.append("    if (!canvas) { return; }\n");
/*  532 */     js.append("    if (!window.Chart || !Chart.controllers || !Chart.controllers.funnel) {\n");
/*  533 */     js.append("        canvas.parentNode.textContent = \"Plugin funnel indisponible\";\n");
/*  534 */     js.append("        return;\n");
/*  535 */     js.append("    }\n");
/*  536 */     js.append("    new Chart(canvas.getContext(\"2d\"), {\n");
/*  537 */     js.append("        type: \"funnel\",\n");
/*  538 */     js.append("        data: {\n");
/*  539 */     js.append("            labels: ["); int i;
/*  540 */     for (i = 0; i < this.chartData.getItems().size(); i++) {
/*  541 */       if (i > 0) js.append(", "); 
/*  542 */       js.append("\"").append(escapeChartJson(((DashboardChartData.Item)this.chartData.getItems().get(i)).getLabel())).append("\"");
/*      */     } 
/*  544 */     js.append("],\n");
/*  545 */     js.append("            datasets: [{\n");
/*  546 */     js.append("                data: [");
/*  547 */     for (i = 0; i < this.chartData.getItems().size(); i++) {
/*  548 */       if (i > 0) js.append(", "); 
/*  549 */       js.append(((DashboardChartData.Item)this.chartData.getItems().get(i)).getValue());
/*      */     } 
/*  551 */     js.append("],\n");
/*  552 */     js.append("                backgroundColor: [");
/*  553 */     for (i = 0; i < this.chartData.getItems().size(); i++) {
/*  554 */       if (i > 0) js.append(", "); 
/*  555 */       js.append("\"").append(safeChartColor(((DashboardChartData.Item)this.chartData.getItems().get(i)).getColor())).append("\"");
/*      */     } 
/*  557 */     js.append("],\n");
/*  558 */     js.append("                borderColor: \"#ffffff\",\n");
/*  559 */     js.append("                borderWidth: 1\n");
/*  560 */     js.append("            }]\n");
/*  561 */     js.append("        },\n");
/*  562 */     js.append("        options: {\n");
/*  563 */     js.append("            responsive: true,\n");
/*  564 */     js.append("            maintainAspectRatio: false,\n");
/*  565 */     js.append("            sort: \"data-desc\",\n");
/*  566 */     js.append("            gap: 2,\n");
/*  567 */     js.append("            legend: { display: false },\n");
/*  568 */     js.append("            tooltips: { callbacks: { label: function (item, data) {\n");
/*  569 */     js.append("                return data.labels[item.index] + \" : \" +\n");
/*  570 */     js.append("                    data.datasets[item.datasetIndex].data[item.index].toLocaleString(\"fr-FR\");\n");
/*  571 */     js.append("            } } }\n");
/*  572 */     js.append("        }\n");
/*  573 */     js.append("    });\n");
/*  574 */     js.append("})();\n");
/*  575 */     js.append("</script>\n");
/*  576 */     return js.toString();
/*      */   }
/*      */   
/*      */   private void requireChartData() {
/*  580 */     if (this.chartData == null || this.chartData.getItems().isEmpty()) {
/*  581 */       throw new IllegalStateException("Des donnees directes sont requises pour ce graphique");
/*      */     }
/*      */   }
/*      */   
/*      */   private String chartDisplayValue(DashboardChartData.Item item) {
/*  586 */     return (item.getDisplayValue() != null) ? item.getDisplayValue() : 
/*  587 */       NumberFormat.getNumberInstance(Locale.FRANCE).format(item.getValue());
/*      */   }
/*      */   
/*      */   private static String safeChartColor(String value) {
/*  591 */     return (value != null && value.matches("#[0-9a-fA-F]{3}([0-9a-fA-F]{3})?")) ? value : "#2d66d8";
/*      */   }
/*      */   
/*      */   private String escapeChartJson(String value) {
/*  595 */     return escapeJson(value).replace("<", "\\u003c").replace(">", "\\u003e").replace("&", "\\u0026");
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getChartDataCss() {
/*  600 */     StringBuilder css = new StringBuilder();
/*  601 */     css.append("<style>\n");
/*  602 */     css.append(".apj-data-chart-column { margin-bottom: 20px; }\n");
/*  603 */     css.append(".apj-data-chart-card { min-height: 430px; padding: 22px 24px; border-radius: 20px; background: #fff; }\n");
/*  604 */     css.append(".apj-data-chart-card h2 { margin: 0 0 20px; font-size: 23px; font-weight: 600; }\n");
/*  605 */     css.append(".apj-funnel-canvas { position: relative; height: 260px; }\n");
/*  606 */     css.append(".apj-funnel-legend { display: grid; grid-template-columns: 1fr 1fr; gap: 8px 20px; margin-top: 12px; }\n");
/*  607 */     css.append(".apj-funnel-legend div { display: flex; align-items: center; gap: 8px; font-size: 13px; }\n");
/*  608 */     css.append(".apj-funnel-legend i { width: 22px; height: 16px; border-radius: 3px; flex: none; }\n");
/*  609 */     css.append(".apj-funnel-legend em { color: #999; font-style: normal; }\n");
/*  610 */     css.append(".apj-bar-chart-list { display: grid; gap: 10px; }\n");
/*  611 */     css.append(".apj-bar-chart-row { position: relative; display: flex; align-items: center; justify-content: space-between; min-height: 48px; padding: 0 12px; border-radius: 5px; overflow: hidden; background: #e6edfb; color: #fff; font-weight: 600; }\n");
/*  612 */     css.append(".apj-bar-chart-fill { position: absolute; inset: 0 auto 0 0; opacity: .9; }\n");
/*  613 */     css.append(".apj-bar-chart-row strong { color: #2d66d8; }\n");
/*  614 */     css.append(".apj-bar-chart-row span, .apj-bar-chart-row strong { position: relative; z-index: 1; }\n");
/*  615 */     css.append("@media (max-width: 600px) { .apj-funnel-legend { grid-template-columns: 1fr; } }\n");
/*  616 */     css.append("</style>");
/*  617 */     return css.toString();
/*      */   }
/*      */   
/*      */   public String makeKpiComparatifHtml() {
/*  621 */     if (this.kpiData == null) {
/*  622 */       throw new IllegalStateException("Les donnees du KPI comparatif sont requises");
/*      */     }
/*      */ 
/*      */     
/*  626 */     String tendance = (this.kpiData.getTendance() == DashboardKpiData.Tendance.hausse) ? "&#8593;" : ((this.kpiData.getTendance() == DashboardKpiData.Tendance.baisse) ? "&#8595;" : "&#8594;");
/*  627 */     StringBuilder html = new StringBuilder();
/*  628 */     html.append("<div class=\"col-md-").append(getColSpan()).append(" col-sm-6 apj-kpi-column\">\n");
/*  629 */     html.append("  <article class=\"apj-kpi-comparatif");
/*  630 */     if (this.kpiData.isPrincipal()) {
/*  631 */       html.append(" apj-kpi-comparatif-principal");
/*      */     }
/*  633 */     html.append("\">\n");
/*  634 */     html.append("    <h3 class=\"apj-kpi-comparatif-titre h520pxSemibold\">").append(escapeKpiHtml(this.kpiData.getTitre())).append("</h3>\n");
/*  635 */     html.append("    <div class=\"apj-kpi-comparatif-bas\">\n");
/*  636 */     html.append("      <div class=\"apj-kpi-comparatif-mesure\">\n");
/*  637 */     html.append("        <strong class=\"apj-kpi-comparatif-valeur h424pxBold\">").append(escapeKpiHtml(this.kpiData.getValeur())).append("</strong>\n");
/*  638 */     if (this.kpiData.getVariation() != null && !this.kpiData.getVariation().isEmpty()) {
/*  639 */       html.append("        <span class=\"apj-kpi-comparatif-variation h617pxSemibold ");
/*  640 */       html.append(this.kpiData.isAlerte() ? "apj-kpi-comparatif-alerte" : "apj-kpi-comparatif-favorable");
/*  641 */       html.append("\"><span aria-hidden=\"true\">").append(tendance).append("</span> ");
/*  642 */       html.append(escapeKpiHtml(this.kpiData.getVariation())).append("</span>\n");
/*      */     } 
/*  644 */     html.append("      </div>\n");
/*  645 */     html.append("      <div class=\"apj-kpi-comparatif-reference\">");
/*  646 */     html.append("<span class='Body14pxRegular' >").append(escapeKpiHtml(this.kpiData.getLibelleStandard())).append("</span> ");
/*  647 */     html.append("<strong class='Body14pxSemiBold' >").append(escapeKpiHtml(this.kpiData.getStandard())).append("</strong>");
/*  648 */     html.append("</div>\n");
/*  649 */     html.append("    </div>\n");
/*  650 */     html.append("  </article>\n");
/*  651 */     html.append("</div>");
/*  652 */     return html.toString();
/*      */   }
/*      */   
/*      */   private static String escapeKpiHtml(String value) {
/*  656 */     if (value == null) {
/*  657 */       return "";
/*      */     }
/*  659 */     return value.replace("&", "&amp;").replace("<", "&lt;")
/*  660 */       .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getKpiComparatifCss() {
/*  665 */     StringBuilder css = new StringBuilder();
/*  666 */     css.append("<style>\n");
/*  667 */     css.append(".apj-kpi-column {\n");
/*  668 */     css.append("    margin-bottom: 20px;\n");
/*  669 */     css.append("}\n");
/*  670 */     css.append(".apj-kpi-comparatif {\n");
/*  671 */     css.append("    box-sizing: border-box;\n");
/*  672 */     css.append("    min-height: 240px;\n");
/*  673 */     css.append("    padding: 22px 24px;\n");
/*  674 */     css.append("    border-radius: 20px;\n");
/*  675 */     css.append("    background: #fff;\n");
/*  676 */     css.append("    color: #222;\n");
/*  677 */     css.append("    display: flex;\n");
/*  678 */     css.append("    flex-direction: column;\n");
/*  679 */     css.append("    justify-content: space-between;\n");
/*  680 */     css.append("}\n");
/*  681 */     css.append(".apj-kpi-comparatif-principal {\n");
/*  682 */     css.append("    background: #2d66d8;\n");
/*  683 */     css.append("    color: #fff;\n");
/*  684 */     css.append("}\n");
/*  685 */     css.append(".apj-kpi-comparatif-titre {\n");
/*  686 */     css.append("    margin: 0;\n");
/*  687 */     css.append("    color: inherit;\n");
/*  688 */     css.append("    font-size: 22px;\n");
/*  689 */     css.append("    font-weight: 600;\n");
/*  690 */     css.append("    line-height: 1.3;\n");
/*  691 */     css.append("}\n");
/*  692 */     css.append(".apj-kpi-comparatif-mesure {\n");
/*  693 */     css.append("    display: flex;\n");
/*  694 */     css.append("    align-items: baseline;\n");
/*  695 */     css.append("    flex-wrap: wrap;\n");
/*  696 */     css.append("    gap: 14px;\n");
/*  697 */     css.append("}\n");
/*  698 */     css.append(".apj-kpi-comparatif-valeur {\n");
/*  699 */     css.append("    font-size: 32px;\n");
/*  700 */     css.append("    font-weight: 700;\n");
/*  701 */     css.append("    line-height: 1.2;\n");
/*  702 */     css.append("}\n");
/*  703 */     css.append(".apj-kpi-comparatif-variation {\n");
/*  704 */     css.append("    font-size: 18px;\n");
/*  705 */     css.append("    font-weight: 600;\n");
/*  706 */     css.append("    white-space: nowrap;\n");
/*  707 */     css.append("}\n");
/*  708 */     css.append(".apj-kpi-comparatif-alerte {\n");
/*  709 */     css.append("    color: #eb2727;\n");
/*  710 */     css.append("}\n");
/*  711 */     css.append(".apj-kpi-comparatif-favorable {\n");
/*  712 */     css.append("    color: #158548;\n");
/*  713 */     css.append("}\n");
/*  714 */     css.append(".apj-kpi-comparatif-principal .apj-kpi-comparatif-alerte {\n");
/*  715 */     css.append("    color: #ff7373;\n");
/*  716 */     css.append("}\n");
/*  717 */     css.append(".apj-kpi-comparatif-principal .apj-kpi-comparatif-favorable {\n");
/*  718 */     css.append("    color: #c6ffd8;\n");
/*  719 */     css.append("}\n");
/*  720 */     css.append(".apj-kpi-comparatif-reference {\n");
/*  721 */     css.append("    margin-top: 8px;\n");
/*  722 */     css.append("    font-size: 16px;\n");
/*  723 */     css.append("}\n");
/*  724 */     css.append(".apj-kpi-comparatif-reference span {\n");
/*  725 */     css.append("    color: #999;\n");
/*  726 */     css.append("    margin-right: 8px;\n");
/*  727 */     css.append("}\n");
/*  728 */     css.append(".apj-kpi-comparatif-principal .apj-kpi-comparatif-reference span {\n");
/*  729 */     css.append("    color: #e4ebff;\n");
/*  730 */     css.append("}\n");
/*  731 */     css.append(".apj-kpi-comparatif-reference strong {\n");
/*  732 */     css.append("    font-weight: 600;\n");
/*  733 */     css.append("}\n");
/*  734 */     css.append("</style>");
/*  735 */     return css.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public String makePieHtml() {
/*  740 */     StringBuilder h = new StringBuilder();
/*  741 */     h.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12\">");
/*  742 */     h.append("<div class=\"dashboard-card-wrapper\">");
/*  743 */     h.append("<div class=\"box dashboard-card dashboard-chart-box\" style=\"background-color: ").append(getBackgroundColor()).append(";\">");
/*  744 */     h.append("<div class=\"box-body\">");
/*      */     
/*  746 */     h.append("<div class=\"dashboard-card-header\">");
/*  747 */     h.append("<div class=\"dashboard-card-content\">");
/*  748 */     h.append("<div class=\"dashboard-card-avatar\">");
/*  749 */     h.append("<span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">").append(getIcon()).append("</span>");
/*  750 */     h.append("</div>");
/*  751 */     h.append("<div class=\"dashboard-card-info\">");
/*  752 */     h.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(getTitre()).append("</div>");
/*  753 */     h.append("</div>");
/*  754 */     h.append("</div>");
/*  755 */     h.append("</div>");
/*      */     
/*  757 */     String chartContainerId = "chartContainer_" + getCanvasId();
/*  758 */     h.append("<div id=\"").append(chartContainerId).append("\" class=\"chart-container\" style=\"position: relative; width: ").append((this.dynamicChartWidth > 0) ? (this.dynamicChartWidth + "px") : "100%").append("; height: ").append((this.dynamicChartHeight > 0) ? (this.dynamicChartHeight + "px") : "auto").append(";\">");
/*  759 */     h.append("<canvas id=\"").append(getCanvasId()).append("\"></canvas>");
/*  760 */     h.append("</div>");
/*  761 */     h.append("</div>");
/*  762 */     h.append("</div>");
/*  763 */     h.append("</div>");
/*  764 */     h.append("</div>");
/*  765 */     return h.toString();
/*      */   }
/*      */   
/*      */   public String getPieJavaScript() throws Exception {
/*  769 */     if ((getColValeur()).length < 1) {
/*  770 */       throw new Exception("Pour un pie chart, il faut 1 colonne");
/*      */     }
/*  772 */     if (this.colCroisee != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/*  773 */       return getPieJavaScriptGroupe();
/*      */     }
/*  775 */     if (this.colCroisee == null) {
/*  776 */       return getPieJavaScriptSimple();
/*      */     }
/*  778 */     return "<!-- Aucune source de donnÃ©es disponible pour le pie chart -->";
/*      */   }
/*      */ 
/*      */   
/*      */   private String getPieJavaScriptGroupe() throws Exception {
/*  783 */     return getCircularChartJavaScriptGroupe("pie");
/*      */   }
/*      */ 
/*      */   
/*      */   private String getPieJavaScriptSimple() throws Exception {
/*  788 */     return getCircularChartJavaScriptSimple("pie");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDoughnutJavaScript() throws Exception {
/*  795 */     if ((getColValeur()).length < 1) {
/*  796 */       throw new Exception("Pour un doughnut chart, il faut 1 colonne");
/*      */     }
/*  798 */     if (this.colCroisee != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/*  799 */       return getCircularChartJavaScriptGroupe("doughnut");
/*      */     }
/*  801 */     if (this.colCroisee == null) {
/*  802 */       return getCircularChartJavaScriptSimple("doughnut");
/*      */     }
/*  804 */     return "<!-- Aucune source de donnÃ©es disponible pour le doughnut chart -->";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getCircularChartJavaScriptGroupe(String chartType) throws Exception {
/*  811 */     String id = getCanvasId();
/*      */     
/*  813 */     StringBuilder labels = new StringBuilder("[");
/*  814 */     StringBuilder values = new StringBuilder("[");
/*  815 */     StringBuilder colors = new StringBuilder("[");
/*  816 */     int idx = 0;
/*  817 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/*  818 */       String key = entry.getKey();
/*  819 */       if (key == null || key.trim().isEmpty())
/*  820 */         continue;  String[] vals = entry.getValue();
/*  821 */       if (idx > 0) {
/*  822 */         labels.append(", ");
/*  823 */         values.append(", ");
/*  824 */         colors.append(", ");
/*      */       } 
/*  826 */       labels.append("\"").append(escapeJson(key)).append("\"");
/*  827 */       double num = 0.0D;
/*      */       try {
/*  829 */         if (vals != null && vals.length > 0 && vals[0] != null && !vals[0].trim().isEmpty()) {
/*  830 */           num = Utilitaire.parseNombreFrancais(vals[0]);
/*      */         }
/*  832 */       } catch (Exception exception) {}
/*  833 */       values.append(num);
/*  834 */       colors.append("\"").append(this.couleurs[idx % this.couleurs.length]).append("\"");
/*  835 */       idx++;
/*      */     } 
/*  837 */     labels.append("]");
/*  838 */     values.append("]");
/*  839 */     colors.append("]");
/*      */     
/*  841 */     StringBuilder js = new StringBuilder();
/*  842 */     js.append("<script>\n");
/*  843 */     js.append("(function() {\n");
/*  844 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/*  847 */     js.append("    // Calcul dynamique de la hauteur pour graphiques circulaires\n");
/*  848 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/*  849 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/*  850 */     js.append("    if (chartContainer) {\n");
/*  851 */     js.append("        var numLabels = ").append(this.dataChart.size()).append(";\n");
/*  852 */     js.append("        if (numLabels > 10) {\n");
/*  853 */     js.append("            var dynamicHeight = Math.min(600, 200 + numLabels * 20);\n");
/*  854 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/*  855 */     js.append("        }\n");
/*  856 */     js.append("    }\n");
/*  857 */     js.append("\n");
/*  858 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*  859 */     js.append("        type: \"").append(chartType).append("\",\n");
/*  860 */     js.append("        data: {\n");
/*  861 */     js.append("            labels: ").append(labels).append(",\n");
/*  862 */     js.append("            datasets: [{\n");
/*  863 */     js.append("                data: ").append(values).append(",\n");
/*  864 */     js.append("                backgroundColor: ").append(colors).append(",\n");
/*  865 */     js.append("                borderWidth: 1\n");
/*  866 */     js.append("            }]\n");
/*  867 */     js.append("        },\n");
/*  868 */     appendPieOptions(js);
/*  869 */     js.append("    });\n");
/*  870 */     js.append("})();\n");
/*  871 */     js.append("</script>\n");
/*  872 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getCircularChartJavaScriptSimple(String chartType) throws Exception {
/*  879 */     ClassMAPTable[] data = (ClassMAPTable[])this.rs.getResultat();
/*      */     
/*  881 */     if (data == null || data.length == 0) {
/*  882 */       return "<!-- Aucune donnÃ©e disponible pour le pie chart -->";
/*      */     }
/*      */     
/*  885 */     StringBuilder labels = new StringBuilder("[");
/*  886 */     StringBuilder values = new StringBuilder("[");
/*  887 */     StringBuilder colors = new StringBuilder("[");
/*  888 */     for (int i = 0; i < data.length; i++) {
/*  889 */       if (i > 0) {
/*  890 */         labels.append(", ");
/*  891 */         values.append(", ");
/*  892 */         colors.append(", ");
/*      */       } 
/*  894 */       Object lbl = data[i].getValeur(getColAffiche()[0]);
/*  895 */       Object val = data[i].getValeur(getColValeur()[0]);
/*  896 */       labels.append("\"").append(escapeJson((lbl != null) ? lbl.toString() : "")).append("\"");
/*  897 */       values.append((val != null) ? val : Integer.valueOf(0));
/*  898 */       colors.append("\"").append(this.couleurs[i % this.couleurs.length]).append("\"");
/*      */     } 
/*  900 */     labels.append("]");
/*  901 */     values.append("]");
/*  902 */     colors.append("]");
/*      */     
/*  904 */     String id = getCanvasId();
/*  905 */     StringBuilder js = new StringBuilder();
/*  906 */     js.append("<script>\n");
/*  907 */     js.append("(function() {\n");
/*  908 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/*  911 */     js.append("    // Calcul dynamique de la hauteur pour graphiques circulaires\n");
/*  912 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/*  913 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/*  914 */     js.append("    if (chartContainer) {\n");
/*  915 */     js.append("        var numLabels = ").append(data.length).append(";\n");
/*  916 */     js.append("        if (numLabels > 10) {\n");
/*  917 */     js.append("            var dynamicHeight = Math.min(600, 200 + numLabels * 20);\n");
/*  918 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/*  919 */     js.append("        }\n");
/*  920 */     js.append("    }\n");
/*  921 */     js.append("\n");
/*  922 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*  923 */     js.append("        type: \"").append(chartType).append("\",\n");
/*  924 */     js.append("        data: {\n");
/*  925 */     js.append("            labels: ").append(labels).append(",\n");
/*  926 */     js.append("            datasets: [{\n");
/*  927 */     js.append("                data: ").append(values).append(",\n");
/*  928 */     js.append("                backgroundColor: ").append(colors).append(",\n");
/*  929 */     js.append("                borderWidth: 1\n");
/*  930 */     js.append("            }]\n");
/*  931 */     js.append("        },\n");
/*  932 */     appendPieOptions(js);
/*  933 */     js.append("    });\n");
/*  934 */     js.append("})();\n");
/*  935 */     js.append("</script>\n");
/*  936 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void appendPieOptions(StringBuilder js) {
/*  943 */     js.append("        options: {\n");
/*  944 */     js.append("            responsive: true,\n");
/*  945 */     js.append("            maintainAspectRatio: false,\n");
/*  946 */     js.append("            legend: {\n");
/*  947 */     js.append("                display: ").append(this.afficherLegende).append(",\n");
/*  948 */     js.append("                position: \"").append(this.positionLegende).append("\",\n");
/*  949 */     js.append("                labels: { boxWidth: 12, padding: 10 }\n");
/*  950 */     js.append("            },\n");
/*  951 */     js.append("            tooltips: {\n");
/*  952 */     js.append("                callbacks: {\n");
/*  953 */     js.append("                    label: function(tooltipItem, d) {\n");
/*  954 */     js.append("                        var label = d.labels[tooltipItem.index] || '';\n");
/*  955 */     js.append("                        var value = d.datasets[0].data[tooltipItem.index];\n");
/*  956 */     js.append("                        return label + ': ' + value.toLocaleString('fr-FR') + \"").append(escapeJson(getUniteAt(0))).append("\";\n");
/*  957 */     js.append("                    }\n");
/*  958 */     js.append("                }\n");
/*  959 */     js.append("            }\n");
/*  960 */     js.append("        }\n");
/*      */   }
/*      */   
/*      */   protected String escapeJson(String str) {
/*  964 */     if (str == null) return ""; 
/*  965 */     return str.replace("\\", "\\\\")
/*  966 */       .replace("\"", "\\\"")
/*  967 */       .replace("\n", "\\n")
/*  968 */       .replace("\r", "\\r")
/*  969 */       .replace("\t", "\\t");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataGroupeRS() throws Exception {
/*  975 */     ClassMAPTable[] data = (ClassMAPTable[])getRs().getResultat();
/*  976 */     this.dataChart = AdminGen.getDataChartAvecNombreToString(data, getColCroisee()[0], getColValeur());
/*  977 */     applyOrderAndLimit();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void applyOrderAndLimit() {
/*  984 */     if (this.dataChart == null || this.dataChart.isEmpty()) {
/*      */       return;
/*      */     }
/*  987 */     List<Map.Entry<String, String[]>> entries = new ArrayList<>((Collection)this.dataChart.entrySet());
/*      */ 
/*      */     
/*  990 */     if ("asc".equals(this.ordre)) {
/*  991 */       entries.sort((a, b) -> {
/*      */             double valA = parseFirstValue((String[])a.getValue());
/*      */             double valB = parseFirstValue((String[])b.getValue());
/*      */             return Double.compare(valA, valB);
/*      */           });
/*  996 */     } else if ("desc".equals(this.ordre)) {
/*  997 */       entries.sort((a, b) -> {
/*      */             double valA = parseFirstValue((String[])a.getValue());
/*      */             double valB = parseFirstValue((String[])b.getValue());
/*      */             return Double.compare(valB, valA);
/*      */           });
/* 1002 */     } else if ("none".equals(this.ordre)) {
/*      */       
/* 1004 */       entries.sort((a, b) -> {
/*      */             String keyA = (a.getKey() != null) ? (String)a.getKey() : "";
/*      */             
/*      */             String keyB = (b.getKey() != null) ? (String)b.getKey() : "";
/*      */             
/*      */             return compareDateLabels(keyA, keyB);
/*      */           });
/*      */     } 
/* 1012 */     if (this.limite > 0 && entries.size() > this.limite) {
/* 1013 */       entries = entries.subList(0, this.limite);
/*      */     }
/*      */ 
/*      */     
/* 1017 */     LinkedHashMap<String, String[]> sortedData = (LinkedHashMap)new LinkedHashMap<>();
/* 1018 */     for (Map.Entry<String, String[]> entry : entries) {
/* 1019 */       sortedData.put(entry.getKey(), entry.getValue());
/*      */     }
/* 1021 */     this.dataChart = (Map<String, String[]>)sortedData;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private double parseFirstValue(String[] values) {
/* 1028 */     if (values == null || values.length == 0) return 0.0D; 
/*      */     try {
/* 1030 */       if (values[0] != null && !values[0].trim().isEmpty()) {
/* 1031 */         return Utilitaire.parseNombreFrancais(values[0]);
/*      */       }
/* 1033 */     } catch (Exception e) {
/* 1034 */       return 0.0D;
/*      */     } 
/* 1036 */     return 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int compareDateLabels(String a, String b) {
/* 1044 */     long keyA = parseDateLabelToSortKey(a);
/* 1045 */     long keyB = parseDateLabelToSortKey(b);
/* 1046 */     if (keyA != Long.MAX_VALUE && keyB != Long.MAX_VALUE) {
/* 1047 */       return Long.compare(keyA, keyB);
/*      */     }
/*      */     
/* 1050 */     return a.compareTo(b);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long parseDateLabelToSortKey(String label) {
/* 1058 */     if (label == null || label.trim().isEmpty()) return Long.MAX_VALUE; 
/* 1059 */     label = label.trim();
/*      */     
/*      */     try {
/* 1062 */       String[] parts = label.split("/");
/* 1063 */       if (parts.length == 3) {
/* 1064 */         int day = Integer.parseInt(parts[0].trim());
/* 1065 */         int month = Integer.parseInt(parts[1].trim());
/* 1066 */         int year = Integer.parseInt(parts[2].trim());
/* 1067 */         return year * 10000L + month * 100L + day;
/*      */       } 
/*      */       
/* 1070 */       if (parts.length == 2) {
/* 1071 */         int month = Integer.parseInt(parts[0].trim());
/* 1072 */         int year = Integer.parseInt(parts[1].trim());
/* 1073 */         return year * 10000L + month * 100L;
/*      */       } 
/*      */       
/* 1076 */       if (label.contains("-S")) {
/* 1077 */         String[] weekParts = label.split("-S");
/* 1078 */         int year = Integer.parseInt(weekParts[0].trim());
/* 1079 */         int week = Integer.parseInt(weekParts[1].trim());
/* 1080 */         return year * 10000L + week;
/*      */       } 
/*      */       
/* 1083 */       if (label.matches("\\d{4}")) {
/* 1084 */         return Long.parseLong(label) * 10000L;
/*      */       }
/* 1086 */     } catch (Exception exception) {}
/* 1087 */     return Long.MAX_VALUE;
/*      */   }
/*      */   
/*      */   public String makeBarHtml() {
/* 1091 */     return makeChartHtml("bar");
/*      */   }
/*      */   
/*      */   public String makeStackedBarHtml() {
/* 1095 */     return makeChartHtml("bar");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBarJavaScript(boolean stacked) throws Exception {
/* 1103 */     if (this.colCroisee != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/* 1104 */       return getChartJavaScriptGroupe("bar", stacked);
/*      */     }
/* 1106 */     if (this.colCroisee == null) {
/* 1107 */       return getChartJavaScriptSimple("bar", stacked);
/*      */     }
/* 1109 */     return "<!-- Aucune source de donnÃ©es disponible pour le stacked bar chart -->";
/*      */   }
/*      */   public String getStackedBarJavaScript() throws Exception {
/* 1112 */     return getBarJavaScript(true);
/*      */   }
/*      */   
/*      */   private void appendChartOptions(StringBuilder js, String chartType) {
/* 1116 */     appendChartOptions(js, chartType, false);
/*      */   }
/*      */   
/*      */   private void appendChartOptions(StringBuilder js, String chartType, boolean isStacked) {
/* 1120 */     js.append("        options: {\n");
/* 1121 */     js.append("            responsive: true,\n");
/* 1122 */     js.append("            maintainAspectRatio: false,\n");
/*      */ 
/*      */     
/* 1125 */     if (isStacked && "bar".equals(chartType)) {
/* 1126 */       js.append("            scales: {\n");
/* 1127 */       js.append("                xAxes: [{ stacked: true }],\n");
/* 1128 */       js.append("                yAxes: [{ stacked: true }]\n");
/* 1129 */       js.append("            },\n");
/*      */     } else {
/*      */       
/* 1132 */       js.append("            scales: {\n");
/* 1133 */       if ("horizontal".equalsIgnoreCase(this.orientation)) {
/* 1134 */         js.append("                xAxes: [{\n");
/* 1135 */         js.append("                    ticks: {\n");
/* 1136 */         js.append("                        beginAtZero: true,\n");
/* 1137 */         js.append("                        callback: function(value) {\n");
/* 1138 */         js.append("                            return value.toLocaleString('fr-FR');\n");
/* 1139 */         js.append("                        }\n");
/* 1140 */         js.append("                    }\n");
/* 1141 */         js.append("                }]\n");
/* 1142 */       } else if (this.multiAxes && this.colValeur != null && this.colValeur.length > 1) {
/*      */         
/* 1144 */         appendMultiAxesScales(js);
/*      */       } else {
/* 1146 */         js.append("                yAxes: [{\n");
/* 1147 */         js.append("                    ticks: {\n");
/* 1148 */         js.append("                        beginAtZero: true,\n");
/* 1149 */         js.append("                        callback: function(value) {\n");
/* 1150 */         js.append("                            return value.toLocaleString('fr-FR');\n");
/* 1151 */         js.append("                        }\n");
/* 1152 */         js.append("                    }\n");
/* 1153 */         js.append("                }]\n");
/*      */       } 
/* 1155 */       js.append("            },\n");
/*      */     } 
/*      */ 
/*      */     
/* 1159 */     js.append("            legend: {\n");
/* 1160 */     js.append("                display: ").append(this.afficherLegende).append(",\n");
/* 1161 */     js.append("                position: \"").append(this.positionLegende).append("\"\n");
/* 1162 */     js.append("            },\n");
/*      */ 
/*      */     
/* 1165 */     js.append("            tooltips: {\n");
/* 1166 */     js.append("                mode: 'index',\n");
/* 1167 */     js.append("                intersect: false,\n");
/* 1168 */     js.append("                callbacks: {\n");
/* 1169 */     js.append("                    label: function(tooltipItem, data) {\n");
/* 1170 */     js.append("                        var dsLabel = data.datasets[tooltipItem.datasetIndex].label || '';\n");
/* 1171 */     js.append("                        var unites = [");
/* 1172 */     if (this.unite != null) {
/* 1173 */       for (int i = 0; i < this.unite.length; i++) {
/* 1174 */         if (i > 0) js.append(", "); 
/* 1175 */         js.append("\"").append(escapeJson((this.unite[i] != null) ? this.unite[i] : "")).append("\"");
/*      */       } 
/*      */     }
/* 1178 */     js.append("];\n");
/* 1179 */     js.append("                        var u = tooltipItem.datasetIndex < unites.length ? unites[tooltipItem.datasetIndex] : '';\n");
/* 1180 */     js.append("if(unites.length === 1) { u = unites[0]; }\n");
/* 1181 */     js.append("                        var value = (tooltipItem.xLabel !== undefined && tooltipItem.xLabel !== null && !isNaN(Number(tooltipItem.xLabel))) ? tooltipItem.xLabel : tooltipItem.yLabel;\n");
/* 1182 */     js.append("                        return dsLabel + ': ' + Number(value).toLocaleString('fr-FR') + u;\n");
/* 1183 */     js.append("                    }\n");
/* 1184 */     js.append("                }\n");
/* 1185 */     js.append("            }\n");
/* 1186 */     js.append("        }\n");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void appendMultiAxesScales(StringBuilder js) {
/* 1194 */     int nbAxes = this.colValeur.length;
/* 1195 */     String[] legendesLabels = getLegendes();
/*      */ 
/*      */     
/* 1198 */     js.append("                xAxes: [{\n");
/* 1199 */     js.append("                    ticks: {\n");
/* 1200 */     js.append("                        autoSkip: false,\n");
/* 1201 */     js.append("                        maxRotation: 60,\n");
/* 1202 */     js.append("                        minRotation: 45,\n");
/* 1203 */     js.append("                        fontSize: 10\n");
/* 1204 */     js.append("                    },\n");
/* 1205 */     js.append("                    gridLines: { color: 'rgba(255,255,255,0.04)' }\n");
/* 1206 */     js.append("                }],\n");
/*      */ 
/*      */     
/* 1209 */     js.append("                yAxes: [\n");
/* 1210 */     for (int i = 0; i < nbAxes; i++) {
/* 1211 */       String axisId = "y-axis-" + i;
/* 1212 */       String position = (i == 0) ? "left" : "right";
/* 1213 */       String labelString = (legendesLabels != null && i < legendesLabels.length) ? legendesLabels[i] : ("SÃ©rie " + (i + 1));
/* 1214 */       String color = this.couleurs[i % this.couleurs.length];
/* 1215 */       String uniteStr = getUniteAt(i);
/*      */       
/* 1217 */       if (i > 0) js.append(",\n"); 
/* 1218 */       js.append("                    {\n");
/* 1219 */       js.append("                        id: \"").append(axisId).append("\",\n");
/* 1220 */       js.append("                        position: \"").append(position).append("\",\n");
/* 1221 */       js.append("                        scaleLabel: {\n");
/* 1222 */       js.append("                            display: true,\n");
/* 1223 */       js.append("                            labelString: \"").append(escapeJson(labelString)).append("\",\n");
/* 1224 */       js.append("                            fontColor: \"").append(color).append("\",\n");
/* 1225 */       js.append("                            fontSize: 11\n");
/* 1226 */       js.append("                        },\n");
/* 1227 */       js.append("                        ticks: {\n");
/* 1228 */       js.append("                            beginAtZero: true,\n");
/* 1229 */       js.append("                            fontColor: \"").append(color).append("\",\n");
/* 1230 */       js.append("                            callback: function(value) {\n");
/* 1231 */       js.append("                                return value.toLocaleString('fr-FR')").append(uniteStr.isEmpty() ? "" : (" + \"" + escapeJson(uniteStr) + "\"")).append(";\n");
/* 1232 */       js.append("                            }\n");
/* 1233 */       js.append("                        },\n");
/*      */       
/* 1235 */       if (i == 0) {
/* 1236 */         js.append("                        gridLines: { color: 'rgba(").append(hexToRgb(color)).append(",0.08)' }\n");
/*      */       } else {
/* 1238 */         js.append("                        gridLines: { drawOnChartArea: false }\n");
/*      */       } 
/* 1240 */       js.append("                    }");
/*      */     } 
/* 1242 */     js.append("\n                ]\n");
/*      */   }
/*      */   
/*      */   private String hexToRgb(String hex) {
/* 1246 */     if (hex == null || hex.isEmpty()) return "0,0,0"; 
/* 1247 */     hex = hex.replace("#", "");
/*      */     try {
/* 1249 */       int r = Integer.parseInt(hex.substring(0, 2), 16);
/* 1250 */       int g = Integer.parseInt(hex.substring(2, 4), 16);
/* 1251 */       int b = Integer.parseInt(hex.substring(4, 6), 16);
/* 1252 */       return r + "," + g + "," + b;
/* 1253 */     } catch (Exception e) {
/* 1254 */       return "0,0,0";
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeLineHtml() {
/* 1261 */     return makeChartHtml("line");
/*      */   }
/*      */   
/*      */   private String makeChartHtml(String chartType) {
/* 1265 */     StringBuilder h = new StringBuilder();
/* 1266 */     h.append("<div class=\"col-md-").append(this.colSpan).append(" col-sm-12\">");
/* 1267 */     h.append("<div class=\"dashboard-card-wrapper\">");
/* 1268 */     h.append("<div class=\"box dashboard-card dashboard-chart-box\" style=\"background-color: ").append(getBackgroundColor()).append(";\">");
/* 1269 */     h.append("<div class=\"box-body\">");
/*      */     
/* 1271 */     h.append("<div class=\"dashboard-card-header\">");
/* 1272 */     h.append("<div class=\"dashboard-card-content\">");
/* 1273 */     h.append("<div class=\"dashboard-card-avatar\">");
/* 1274 */     h.append("<span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">").append(getIcon()).append("</span>");
/* 1275 */     h.append("</div>");
/* 1276 */     h.append("<div class=\"dashboard-card-info\">");
/* 1277 */     h.append("<div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">").append(getTitre()).append("</div>");
/* 1278 */     h.append("</div>");
/* 1279 */     h.append("</div>");
/*      */ 
/*      */     
/* 1282 */     for (String col : getColAffiche()) {
/* 1283 */       if (col.equalsIgnoreCase(getDateColonne()) && (this.type == DashboardGraphType.BAR || this.type == DashboardGraphType.LINE)) {
/* 1284 */         h.append(makePeriodSelector());
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1289 */     h.append("</div>");
/*      */     
/* 1291 */     String chartContainerId = "chartContainer_" + getCanvasId();
/* 1292 */     h.append("<div id=\"").append(chartContainerId).append("\" class=\"chart-container\" style=\"position: relative; width: ").append((this.dynamicChartWidth > 0) ? (this.dynamicChartWidth + "px") : "100%").append(";\" height: ").append(";\">");
/* 1293 */     h.append("<canvas id=\"").append(getCanvasId()).append("\"></canvas>");
/* 1294 */     h.append("</div>");
/* 1295 */     h.append("</div>");
/* 1296 */     h.append("</div>");
/* 1297 */     h.append("</div>");
/* 1298 */     h.append("</div>");
/* 1299 */     return h.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String makePeriodSelector() {
/* 1306 */     String selectId = "period_" + getCanvasId();
/* 1307 */     StringBuilder html = new StringBuilder();
/* 1308 */     html.append("<div class=\"dashboard-period-selector\" style=\"margin-left: auto;\">");
/* 1309 */     html.append("<select id=\"").append(selectId).append("\" class=\"form-control form-control-sm\" style=\"width: auto; display: inline-block;\">");
/* 1310 */     html.append("<option value=\"jour\">Par jour</option>");
/* 1311 */     html.append("<option value=\"semaine\">Par semaine</option>");
/* 1312 */     html.append("<option value=\"mois\" selected>Par mois</option>");
/* 1313 */     html.append("<option value=\"annee\">Par ann&eacute;e</option>");
/* 1314 */     html.append("</select>");
/* 1315 */     html.append("</div>");
/* 1316 */     return html.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLineJavaScript() throws Exception {
/* 1324 */     if (this.colCroisee != null && this.dataChart != null && !this.dataChart.isEmpty()) {
/* 1325 */       return getChartJavaScriptGroupe("line");
/*      */     }
/* 1327 */     if (this.colCroisee == null) {
/* 1328 */       return getChartJavaScriptSimple("line");
/*      */     }
/* 1330 */     return "<!-- Aucune source de donnÃ©es disponible pour le line chart -->";
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptGroupe(String chartType) throws Exception {
/* 1334 */     return getChartJavaScriptGroupe(chartType, false);
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptGroupe(String chartType, boolean isStacked) throws Exception {
/* 1338 */     String id = getCanvasId();
/* 1339 */     String selectId = "period_" + id;
/* 1340 */     StringBuilder js = new StringBuilder();
/* 1341 */     js.append("<script>\n");
/* 1342 */     js.append("(function() {\n");
/*      */ 
/*      */     
/* 1345 */     js.append("    var rawData_").append(id).append(" = {\n");
/* 1346 */     js.append("        labels: [],\n");
/* 1347 */     js.append("        datasets: []\n");
/* 1348 */     js.append("    };\n\n");
/*      */ 
/*      */     
/* 1351 */     int nbDatasets = 0;
/* 1352 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/* 1353 */       if (entry.getValue() != null && ((String[])entry.getValue()).length > 0) {
/* 1354 */         nbDatasets = ((String[])entry.getValue()).length;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/* 1360 */     for (int i = 0; i < nbDatasets; i++) {
/* 1361 */       js.append("    rawData_").append(id).append(".datasets[").append(i).append("] = [];\n");
/*      */     }
/*      */ 
/*      */     
/* 1365 */     js.append("\n");
/* 1366 */     for (Map.Entry<String, String[]> entry : this.dataChart.entrySet()) {
/* 1367 */       String key = entry.getKey();
/* 1368 */       if (key == null || key.trim().isEmpty())
/* 1369 */         continue;  String[] values = entry.getValue();
/*      */       
/* 1371 */       js.append("    rawData_").append(id).append(".labels.push(\"").append(escapeJson(key)).append("\");\n");
/* 1372 */       if (values != null) {
/* 1373 */         for (int k = 0; k < values.length && k < nbDatasets; k++) {
/* 1374 */           double value = 0.0D;
/*      */           try {
/* 1376 */             if (values[k] != null && !values[k].trim().isEmpty()) {
/* 1377 */               value = Utilitaire.parseNombreFrancais(values[k]);
/*      */             }
/* 1379 */           } catch (Exception e) {
/* 1380 */             value = 0.0D;
/*      */           } 
/* 1382 */           js.append("    rawData_").append(id).append(".datasets[").append(k).append("].push(").append(value).append(");\n");
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1388 */     js.append("\n    // Fonction pour regrouper les donnÃ©es par pÃ©riode\n");
/* 1389 */     js.append("    function groupByPeriod_").append(id).append("(period) {\n");
/* 1390 */     js.append("        var grouped = {};\n");
/* 1391 */     js.append("        var labels = rawData_").append(id).append(".labels;\n");
/* 1392 */     js.append("        \n");
/* 1393 */     js.append("        for (var i = 0; i < labels.length; i++) {\n");
/* 1394 */     js.append("            var date = labels[i];\n");
/* 1395 */     js.append("            var key = formatDateByPeriod(date, period);\n");
/* 1396 */     js.append("            \n");
/* 1397 */     js.append("            if (!grouped[key]) {\n");
/* 1398 */     js.append("                grouped[key] = [];\n");
/* 1399 */     js.append("                for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1400 */     js.append("                    grouped[key].push(0);\n");
/* 1401 */     js.append("                }\n");
/* 1402 */     js.append("            }\n");
/* 1403 */     js.append("            \n");
/* 1404 */     js.append("            for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1405 */     js.append("                grouped[key][d] += rawData_").append(id).append(".datasets[d][i];\n");
/* 1406 */     js.append("            }\n");
/* 1407 */     js.append("        }\n");
/* 1408 */     js.append("        \n");
/* 1409 */     js.append("        // Construire un tableau de paires [label, valeurs] pour pouvoir trier\n");
/* 1410 */     js.append("        var keys = Object.keys(grouped);\n");
/* 1411 */     js.append("        var pairs = [];\n");
/* 1412 */     js.append("        for (var i = 0; i < keys.length; i++) {\n");
/* 1413 */     js.append("            pairs.push({ label: keys[i], values: grouped[keys[i]] });\n");
/* 1414 */     js.append("        }\n");
/* 1415 */     js.append("        \n");
/* 1416 */     js.append("        // Tri des donnÃ©es selon l'ordre spÃ©cifiÃ©\n");
/* 1417 */     js.append("        var sortOrder = \"").append(this.ordre).append("\";\n");
/* 1418 */     js.append("        if (sortOrder === 'asc') {\n");
/* 1419 */     js.append("            pairs.sort(function(a, b) { return a.values[0] - b.values[0]; });\n");
/* 1420 */     js.append("        } else if (sortOrder === 'desc') {\n");
/* 1421 */     js.append("            pairs.sort(function(a, b) { return b.values[0] - a.values[0]; });\n");
/* 1422 */     js.append("        } else {\n");
/* 1423 */     js.append("            // Par dÃ©faut, trier par le label (date/clÃ©) en ordre chronologique\n");
/* 1424 */     js.append("            pairs.sort(function(a, b) { return compareDateLabels(a.label, b.label); });\n");
/* 1425 */     js.append("        }\n");
/* 1426 */     js.append("        \n");
/* 1427 */     js.append("        // Limiter les donnÃ©es si nÃ©cessaire (top N)\n");
/* 1428 */     js.append("        var limit = ").append(this.limite).append(";\n");
/* 1429 */     js.append("        if (limit > 0 && pairs.length > limit) {\n");
/* 1430 */     js.append("            pairs = pairs.slice(0, limit);\n");
/* 1431 */     js.append("        }\n");
/* 1432 */     js.append("        \n");
/* 1433 */     js.append("        // Construire le rÃ©sultat final\n");
/* 1434 */     js.append("        var result = { labels: [], datasets: [] };\n");
/* 1435 */     js.append("        for (var d = 0; d < rawData_").append(id).append(".datasets.length; d++) {\n");
/* 1436 */     js.append("            result.datasets.push([]);\n");
/* 1437 */     js.append("        }\n");
/* 1438 */     js.append("        \n");
/* 1439 */     js.append("        for (var i = 0; i < pairs.length; i++) {\n");
/* 1440 */     js.append("            result.labels.push(pairs[i].label);\n");
/* 1441 */     js.append("            for (var d = 0; d < pairs[i].values.length; d++) {\n");
/* 1442 */     js.append("                result.datasets[d].push(pairs[i].values[d]);\n");
/* 1443 */     js.append("            }\n");
/* 1444 */     js.append("        }\n");
/* 1445 */     js.append("        \n");
/* 1446 */     js.append("        return result;\n");
/* 1447 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1450 */     js.append("    function formatDateByPeriod(dateStr, period) {\n");
/* 1451 */     js.append("        try {\n");
/* 1452 */     js.append("            var day, month, year;\n");
/* 1453 */     js.append("            var partsSlash = dateStr.split('/');\n");
/* 1454 */     js.append("            var partsDash = dateStr.split('-');\n");
/* 1455 */     js.append("            if (partsSlash.length === 3) {\n");
/* 1456 */     js.append("                day = parseInt(partsSlash[0]);\n");
/* 1457 */     js.append("                month = parseInt(partsSlash[1]);\n");
/* 1458 */     js.append("                year = parseInt(partsSlash[2]);\n");
/* 1459 */     js.append("            } else if (partsDash.length === 3) {\n");
/* 1460 */     js.append("                year = parseInt(partsDash[0]);\n");
/* 1461 */     js.append("                month = parseInt(partsDash[1]);\n");
/* 1462 */     js.append("                day = parseInt(partsDash[2]);\n");
/* 1463 */     js.append("            } else {\n");
/* 1464 */     js.append("                return dateStr;\n");
/* 1465 */     js.append("            }\n");
/* 1466 */     js.append("            var date = new Date(year, month - 1, day);\n");
/* 1467 */     js.append("            if (period === 'jour') {\n");
/* 1468 */     js.append("                return dateStr;\n");
/* 1469 */     js.append("            } else if (period === 'semaine') {\n");
/* 1470 */     js.append("                var week = getWeekNumber(date);\n");
/* 1471 */     js.append("                return year + '-S' + (week < 10 ? '0' + week : week);\n");
/* 1472 */     js.append("            } else if (period === 'mois') {\n");
/* 1473 */     js.append("                return (month < 10 ? '0' + month : month) + '/' + year;\n");
/* 1474 */     js.append("            } else if (period === 'annee') {\n");
/* 1475 */     js.append("                return year.toString();\n");
/* 1476 */     js.append("            } else {\n");
/* 1477 */     js.append("                return dateStr;\n");
/* 1478 */     js.append("            }\n");
/* 1479 */     js.append("        } catch(e) {\n");
/* 1480 */     js.append("            return dateStr;\n");
/* 1481 */     js.append("        }\n");
/* 1482 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1485 */     js.append("    function getWeekNumber(date) {\n");
/* 1486 */     js.append("        var d = new Date(Date.UTC(date.getFullYear(), date.getMonth(), date.getDate()));\n");
/* 1487 */     js.append("        var dayNum = d.getUTCDay() || 7;\n");
/* 1488 */     js.append("        d.setUTCDate(d.getUTCDate() + 4 - dayNum);\n");
/* 1489 */     js.append("        var yearStart = new Date(Date.UTC(d.getUTCFullYear(),0,1));\n");
/* 1490 */     js.append("        return Math.ceil((((d - yearStart) / 86400000) + 1)/7);\n");
/* 1491 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1494 */     js.append("    function parseDateLabelToSortKey(label) {\n");
/* 1495 */     js.append("        if (!label || !label.trim()) return Number.MAX_SAFE_INTEGER;\n");
/* 1496 */     js.append("        label = label.trim();\n");
/* 1497 */     js.append("        try {\n");
/* 1498 */     js.append("            var parts = label.split('/');\n");
/* 1499 */     js.append("            if (parts.length === 3) {\n");
/* 1500 */     js.append("                var day = parseInt(parts[0], 10);\n");
/* 1501 */     js.append("                var month = parseInt(parts[1], 10);\n");
/* 1502 */     js.append("                var year = parseInt(parts[2], 10);\n");
/* 1503 */     js.append("                return year * 10000 + month * 100 + day;\n");
/* 1504 */     js.append("            }\n");
/* 1505 */     js.append("            if (parts.length === 2) {\n");
/* 1506 */     js.append("                var m = parseInt(parts[0], 10);\n");
/* 1507 */     js.append("                var y = parseInt(parts[1], 10);\n");
/* 1508 */     js.append("                return y * 10000 + m * 100;\n");
/* 1509 */     js.append("            }\n");
/* 1510 */     js.append("            if (label.indexOf('-S') !== -1) {\n");
/* 1511 */     js.append("                var wp = label.split('-S');\n");
/* 1512 */     js.append("                return parseInt(wp[0], 10) * 10000 + parseInt(wp[1], 10);\n");
/* 1513 */     js.append("            }\n");
/* 1514 */     js.append("            if (/^\\d{4}$/.test(label)) {\n");
/* 1515 */     js.append("                return parseInt(label, 10) * 10000;\n");
/* 1516 */     js.append("            }\n");
/* 1517 */     js.append("        } catch(e) {}\n");
/* 1518 */     js.append("        return Number.MAX_SAFE_INTEGER;\n");
/* 1519 */     js.append("    }\n\n");
/*      */     
/* 1521 */     js.append("    function compareDateLabels(a, b) {\n");
/* 1522 */     js.append("        var keyA = parseDateLabelToSortKey(a);\n");
/* 1523 */     js.append("        var keyB = parseDateLabelToSortKey(b);\n");
/* 1524 */     js.append("        if (keyA !== Number.MAX_SAFE_INTEGER && keyB !== Number.MAX_SAFE_INTEGER) return keyA - keyB;\n");
/* 1525 */     js.append("        return a < b ? -1 : a > b ? 1 : 0;\n");
/* 1526 */     js.append("    }\n\n");
/*      */ 
/*      */     
/* 1529 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/* 1530 */     js.append("    var chartData = groupByPeriod_").append(id).append("('mois');\n");
/* 1531 */     js.append("    var datasets = [];\n");
/*      */ 
/*      */     
/* 1534 */     js.append("\n    // Calcul dynamique de la hauteur pour les graphiques horizontaux\n");
/* 1535 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/* 1536 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/* 1537 */     js.append("    if (chartContainer && chartData.labels.length > 0) {\n");
/* 1538 */     js.append("        var barHeight = ").append(this.barHeightPx).append("; // hauteur par barre en pixels\n");
/* 1539 */     js.append("        var padding = ").append(this.chartPaddingPx).append("; // padding pour axes et lÃ©gende\n");
/* 1540 */     js.append("        var minHeight = 300; // hauteur minimale en pixels\n");
/* 1541 */     js.append("        var numLabels = chartData.labels.length;\n");
/* 1542 */     js.append("        var orientation = \"").append(this.orientation).append("\";\n");
/* 1543 */     js.append("        // Appliquer la hauteur dynamique uniquement pour les graphiques horizontaux\n");
/* 1544 */     js.append("        if (orientation === 'horizontal') {\n");
/* 1545 */     js.append("            var dynamicHeight = Math.max(minHeight, (numLabels * barHeight) + padding);\n");
/* 1546 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/* 1547 */     js.append("        } else {\n");
/* 1548 */     js.append("            // Pour graphiques verticaux, pas de hauteur spÃ©cifique (utilise le responsive)\n");
/* 1549 */     js.append("            chartContainer.style.height = '").append((this.dynamicChartHeight > 0) ? (this.dynamicChartHeight + "px") : "auto").append("';\n");
/* 1550 */     js.append("        }\n");
/* 1551 */     js.append("    }\n");
/*      */     
/* 1553 */     String[] legendesLabels = getLegendes();
/* 1554 */     for (int j = 0; j < nbDatasets; j++) {
/* 1555 */       String label = (legendesLabels != null && j < legendesLabels.length) ? legendesLabels[j] : ("SÃ©rie " + (j + 1));
/* 1556 */       String color = this.couleurs[j % this.couleurs.length];
/* 1557 */       String datasetType = getTypeDatasetAt(j);
/* 1558 */       boolean isLine = "line".equals(datasetType);
/*      */       
/* 1560 */       js.append("    datasets.push({\n");
/* 1561 */       js.append("        label: \"").append(escapeJson(label)).append("\",\n");
/* 1562 */       js.append("        data: chartData.datasets[").append(j).append("],\n");
/*      */ 
/*      */       
/* 1565 */       if (this.multiAxes || (this.typesDataset != null && this.typesDataset.length > 0)) {
/* 1566 */         js.append("        type: \"").append(datasetType).append("\",\n");
/*      */       }
/*      */ 
/*      */       
/* 1570 */       if (this.multiAxes && this.colValeur != null && this.colValeur.length > 1) {
/* 1571 */         js.append("        yAxisID: \"y-axis-").append(j).append("\",\n");
/*      */       }
/*      */       
/* 1574 */       if (isLine) {
/*      */         
/* 1576 */         js.append("        backgroundColor: 'rgba(0,0,0,0)',\n");
/* 1577 */         js.append("        borderColor: \"").append(color).append("\",\n");
/* 1578 */         js.append("        borderWidth: 2,\n");
/* 1579 */         js.append("        pointRadius: 3,\n");
/* 1580 */         js.append("        pointBackgroundColor: \"").append(color).append("\",\n");
/* 1581 */         js.append("        fill: false,\n");
/* 1582 */         js.append("        tension: 0.3\n");
/*      */       } else {
/*      */         
/* 1585 */         js.append("        backgroundColor: \"").append(color).append("\",\n");
/* 1586 */         js.append("        borderColor: \"").append(color).append("\",\n");
/* 1587 */         js.append("        borderWidth: 1\n");
/*      */       } 
/* 1589 */       js.append("    });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1593 */     String effectiveChartType = chartType;
/* 1594 */     if ("bar".equals(chartType) && "horizontal".equalsIgnoreCase(this.orientation)) {
/* 1595 */       effectiveChartType = "horizontalBar";
/*      */     }
/*      */     
/* 1598 */     js.append("\n    var chart_").append(id).append(" = new Chart(ctx").append(id).append(", {\n");
/* 1599 */     js.append("        type: \"").append(effectiveChartType).append("\",\n");
/* 1600 */     js.append("        data: {\n");
/* 1601 */     js.append("            labels: chartData.labels,\n");
/* 1602 */     js.append("            datasets: datasets\n");
/* 1603 */     js.append("        },\n");
/* 1604 */     appendChartOptions(js, chartType, isStacked);
/* 1605 */     js.append("    });\n\n");
/*      */ 
/*      */     
/* 1608 */     js.append("    var selector = document.getElementById(\"").append(selectId).append("\");\n");
/* 1609 */     js.append("    if (selector) {\n");
/* 1610 */     js.append("        selector.addEventListener('change', function() {\n");
/* 1611 */     js.append("            var newData = groupByPeriod_").append(id).append("(this.value);\n");
/* 1612 */     js.append("            chart_").append(id).append(".data.labels = newData.labels;\n");
/* 1613 */     js.append("            for (var i = 0; i < newData.datasets.length; i++) {\n");
/* 1614 */     js.append("                chart_").append(id).append(".data.datasets[i].data = newData.datasets[i];\n");
/* 1615 */     js.append("            }\n");
/* 1616 */     js.append("            chart_").append(id).append(".update();\n");
/* 1617 */     js.append("        });\n");
/* 1618 */     js.append("    }\n");
/*      */     
/* 1620 */     js.append("})();\n");
/* 1621 */     js.append("</script>\n");
/* 1622 */     return js.toString();
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptSimple(String chartType) throws Exception {
/* 1626 */     return getChartJavaScriptSimple(chartType, false);
/*      */   }
/*      */   
/*      */   private String getChartJavaScriptSimple(String chartType, boolean isStacked) throws Exception {
/* 1630 */     ClassMAPTable[] data = (ClassMAPTable[])this.rs.getResultat();
/* 1631 */     String[] sommeAffiche = getColValeur();
/*      */     
/* 1633 */     if (data == null || data.length == 0 || sommeAffiche == null || sommeAffiche.length == 0) {
/* 1634 */       return "<!-- Aucune donnÃ©e disponible pour le " + chartType + " chart -->";
/*      */     }
/*      */     
/* 1637 */     String id = getCanvasId();
/* 1638 */     StringBuilder js = new StringBuilder();
/* 1639 */     js.append("<script>\n");
/* 1640 */     js.append("(function() {\n");
/*      */ 
/*      */     
/* 1643 */     js.append("    var pairs = [];\n");
/* 1644 */     for (int r = 0; r < data.length; r++) {
/* 1645 */       Object lbl = data[r].getValeur(getColAffiche()[0]);
/* 1646 */       js.append("    pairs.push({ label: \"").append(escapeJson((lbl != null) ? lbl.toString() : "")).append("\", values: [");
/*      */       
/* 1648 */       for (int j = 0; j < sommeAffiche.length; j++) {
/* 1649 */         if (j > 0) js.append(", "); 
/* 1650 */         Object val = data[r].getValeur(sommeAffiche[j]);
/* 1651 */         double num = 0.0D;
/*      */         try {
/* 1653 */           if (val != null && !val.toString().trim().isEmpty()) {
/* 1654 */             num = Double.parseDouble(val.toString().trim().replace(",", ".").replaceAll("[^\\d.]", ""));
/*      */           }
/* 1656 */         } catch (Exception exception) {}
/* 1657 */         js.append(num);
/*      */       } 
/* 1659 */       js.append("] });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1663 */     js.append("\n    // Tri des donnÃ©es\n");
/*      */     
/* 1665 */     js.append("    function parseDateLabelToSortKey(label) {\n");
/* 1666 */     js.append("        if (!label || !label.trim()) return Number.MAX_SAFE_INTEGER;\n");
/* 1667 */     js.append("        label = label.trim();\n");
/* 1668 */     js.append("        try {\n");
/* 1669 */     js.append("            var parts = label.split('/');\n");
/* 1670 */     js.append("            if (parts.length === 3) {\n");
/* 1671 */     js.append("                return parseInt(parts[2],10)*10000 + parseInt(parts[1],10)*100 + parseInt(parts[0],10);\n");
/* 1672 */     js.append("            }\n");
/* 1673 */     js.append("            if (parts.length === 2) {\n");
/* 1674 */     js.append("                return parseInt(parts[1],10)*10000 + parseInt(parts[0],10)*100;\n");
/* 1675 */     js.append("            }\n");
/* 1676 */     js.append("            if (label.indexOf('-S') !== -1) {\n");
/* 1677 */     js.append("                var wp = label.split('-S');\n");
/* 1678 */     js.append("                return parseInt(wp[0],10)*10000 + parseInt(wp[1],10);\n");
/* 1679 */     js.append("            }\n");
/* 1680 */     js.append("            if (/^\\d{4}$/.test(label)) return parseInt(label,10)*10000;\n");
/* 1681 */     js.append("        } catch(e) {}\n");
/* 1682 */     js.append("        return Number.MAX_SAFE_INTEGER;\n");
/* 1683 */     js.append("    }\n");
/* 1684 */     js.append("    function compareDateLabels(a, b) {\n");
/* 1685 */     js.append("        var kA = parseDateLabelToSortKey(a), kB = parseDateLabelToSortKey(b);\n");
/* 1686 */     js.append("        if (kA !== Number.MAX_SAFE_INTEGER && kB !== Number.MAX_SAFE_INTEGER) return kA - kB;\n");
/* 1687 */     js.append("        return a < b ? -1 : a > b ? 1 : 0;\n");
/* 1688 */     js.append("    }\n");
/* 1689 */     if ("asc".equals(this.ordre)) {
/* 1690 */       js.append("    pairs.sort(function(a, b) { return a.values[0] - b.values[0]; });\n");
/* 1691 */     } else if ("desc".equals(this.ordre)) {
/* 1692 */       js.append("    pairs.sort(function(a, b) { return b.values[0] - a.values[0]; });\n");
/*      */     } else {
/*      */       
/* 1695 */       js.append("    pairs.sort(function(a, b) { return compareDateLabels(a.label, b.label); });\n");
/*      */     } 
/*      */ 
/*      */     
/* 1699 */     if (this.limite > 0) {
/* 1700 */       js.append("    // Limiter au top ").append(this.limite).append("\n");
/* 1701 */       js.append("    if (pairs.length > ").append(this.limite).append(") {\n");
/* 1702 */       js.append("        pairs = pairs.slice(0, ").append(this.limite).append(");\n");
/* 1703 */       js.append("    }\n");
/*      */     } 
/*      */ 
/*      */     
/* 1707 */     js.append("\n    var labels = [];\n"); int c;
/* 1708 */     for (c = 0; c < sommeAffiche.length; c++) {
/* 1709 */       js.append("    var data").append(c).append(" = [];\n");
/*      */     }
/* 1711 */     js.append("    for (var i = 0; i < pairs.length; i++) {\n");
/* 1712 */     js.append("        labels.push(pairs[i].label);\n");
/* 1713 */     for (c = 0; c < sommeAffiche.length; c++) {
/* 1714 */       js.append("        data").append(c).append(".push(pairs[i].values[").append(c).append("]);\n");
/*      */     }
/* 1716 */     js.append("    }\n");
/*      */     
/* 1718 */     js.append("\n");
/* 1719 */     js.append("    var ctx").append(id).append(" = document.getElementById(\"").append(id).append("\").getContext('2d');\n");
/*      */ 
/*      */     
/* 1722 */     js.append("    // Calcul dynamique de la hauteur pour les graphiques horizontaux\n");
/* 1723 */     js.append("    var chartContainerId = \"chartContainer_").append(id).append("\";\n");
/* 1724 */     js.append("    var chartContainer = document.getElementById(chartContainerId);\n");
/* 1725 */     js.append("    if (chartContainer && labels.length > 0) {\n");
/* 1726 */     js.append("        var barHeight = ").append(this.barHeightPx).append("; // hauteur par barre en pixels\n");
/* 1727 */     js.append("        var padding = ").append(this.chartPaddingPx).append("; // padding pour axes et lÃ©gende\n");
/* 1728 */     js.append("        var minHeight = 300; // hauteur minimale en pixels\n");
/* 1729 */     js.append("        var numLabels = labels.length;\n");
/* 1730 */     js.append("        var orientation = \"").append(this.orientation).append("\";\n");
/* 1731 */     js.append("        // Appliquer la hauteur dynamique uniquement pour les graphiques horizontaux\n");
/* 1732 */     js.append("        if (orientation === 'horizontal') {\n");
/* 1733 */     js.append("            var dynamicHeight = Math.max(minHeight, (numLabels * barHeight) + padding);\n");
/* 1734 */     js.append("            chartContainer.style.height = dynamicHeight + 'px';\n");
/* 1735 */     js.append("        } else {\n");
/* 1736 */     js.append("            // Pour graphiques verticaux, pas de hauteur spÃ©cifique (utilise le responsive)\n");
/* 1737 */     js.append("            chartContainer.style.height = 'auto';\n");
/* 1738 */     js.append("        }\n");
/* 1739 */     js.append("    }\n");
/* 1740 */     js.append("\n");
/* 1741 */     js.append("    new Chart(ctx").append(id).append(", {\n");
/*      */ 
/*      */     
/* 1744 */     String effectiveChartType = chartType;
/* 1745 */     if ("bar".equals(chartType) && "horizontal".equalsIgnoreCase(this.orientation)) {
/* 1746 */       effectiveChartType = "horizontalBar";
/*      */     }
/*      */     
/* 1749 */     js.append("        type: \"").append(effectiveChartType).append("\",\n");
/* 1750 */     js.append("        data: {\n");
/* 1751 */     js.append("            labels: labels,\n");
/* 1752 */     js.append("            datasets: [\n");
/*      */     
/* 1754 */     String[] legendesLabels = getLegendes();
/* 1755 */     for (int i = 0; i < sommeAffiche.length; i++) {
/* 1756 */       String dsLabel = (legendesLabels != null && i < legendesLabels.length) ? legendesLabels[i] : sommeAffiche[i];
/* 1757 */       String color = this.couleurs[i % this.couleurs.length];
/* 1758 */       String datasetType = getTypeDatasetAt(i);
/* 1759 */       boolean isLine = "line".equals(datasetType);
/*      */       
/* 1761 */       js.append("                {\n");
/* 1762 */       js.append("                    label: \"").append(escapeJson(dsLabel)).append("\",\n");
/* 1763 */       js.append("                    data: data").append(i).append(",\n");
/*      */ 
/*      */       
/* 1766 */       if (this.multiAxes || (this.typesDataset != null && this.typesDataset.length > 0)) {
/* 1767 */         js.append("                    type: \"").append(datasetType).append("\",\n");
/*      */       }
/*      */ 
/*      */       
/* 1771 */       if (this.multiAxes && sommeAffiche.length > 1) {
/* 1772 */         js.append("                    yAxisID: 'y-axis-").append(i).append("\",\n");
/*      */       }
/*      */       
/* 1775 */       if (isLine) {
/*      */         
/* 1777 */         js.append("                    backgroundColor: 'rgba(0,0,0,0)',\n");
/* 1778 */         js.append("                    borderColor: \"").append(color).append("\",\n");
/* 1779 */         js.append("                    borderWidth: 2,\n");
/* 1780 */         js.append("                    pointRadius: 3,\n");
/* 1781 */         js.append("                    pointBackgroundColor: \"").append(color).append("\",\n");
/* 1782 */         js.append("                    fill: false,\n");
/* 1783 */         js.append("                    tension: 0.3\n");
/*      */       } else {
/*      */         
/* 1786 */         js.append("                    backgroundColor: \"").append(color).append("\",\n");
/* 1787 */         js.append("                    borderColor: \"").append(color).append("\",\n");
/* 1788 */         js.append("                    borderWidth: 1\n");
/*      */       } 
/* 1790 */       js.append("                }");
/* 1791 */       if (i < sommeAffiche.length - 1) js.append(","); 
/* 1792 */       js.append("\n");
/*      */     } 
/*      */     
/* 1795 */     js.append("            ]\n");
/* 1796 */     js.append("        },\n");
/* 1797 */     appendChartOptions(js, chartType, isStacked);
/* 1798 */     js.append("    });\n");
/* 1799 */     js.append("})();\n");
/* 1800 */     js.append("</script>\n");
/* 1801 */     return js.toString();
/*      */   }
/*      */   
/*      */   public String getOrientation() {
/* 1805 */     return this.orientation;
/*      */   }
/*      */   
/*      */   public void setOrientation(String orientation) {
/* 1809 */     this.orientation = orientation;
/*      */   }
/*      */   
/*      */   public Map<String, String[]> getDataChart() {
/* 1813 */     return this.dataChart;
/*      */   }
/*      */   
/*      */   public void setDataChart(Map<String, String[]> dataChart) {
/* 1817 */     this.dataChart = dataChart;
/*      */   }
/*      */   
/*      */   public String[] getLegendes() {
/* 1821 */     return this.legendes;
/*      */   }
/*      */   
/*      */   public void setLegendes(String[] legendes) {
/* 1825 */     this.legendes = legendes;
/*      */   }
/*      */   
/*      */   public boolean isAfficherLegende() {
/* 1829 */     return this.afficherLegende;
/*      */   }
/*      */   
/*      */   public void setAfficherLegende(boolean afficherLegende) {
/* 1833 */     this.afficherLegende = afficherLegende;
/*      */   }
/*      */   
/*      */   public String getPositionLegende() {
/* 1837 */     return this.positionLegende;
/*      */   }
/*      */   
/*      */   public void setPositionLegende(String positionLegende) {
/* 1841 */     this.positionLegende = positionLegende;
/*      */   }
/*      */   
/*      */   public String[] getColAffiche() {
/* 1845 */     return this.colAffiche;
/*      */   }
/*      */   
/*      */   public void setColAffiche(String[] colAffiche) {
/* 1849 */     this.colAffiche = colAffiche;
/*      */   }
/*      */   
/*      */   public String[] getColCroisee() {
/* 1853 */     return this.colCroisee;
/*      */   }
/*      */   
/*      */   public void setColCroisee(String[] colCroisee) {
/* 1857 */     this.colCroisee = colCroisee;
/*      */   }
/*      */   
/*      */   public String getOrdre() {
/* 1861 */     return this.ordre;
/*      */   }
/*      */   
/*      */   public void setOrdre(String ordre) {
/* 1865 */     this.ordre = ordre;
/*      */   }
/*      */   
/*      */   public int getLimite() {
/* 1869 */     return this.limite;
/*      */   }
/*      */   
/*      */   public void setLimite(int limite) {
/* 1873 */     this.limite = limite;
/*      */   }
/*      */   
/*      */   public String[] getUnite() {
/* 1877 */     return this.unite;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUniteAt(int index) {
/* 1885 */     if (this.unite == null || index < 0 || this.unite.length == 0) {
/* 1886 */       return "";
/*      */     }
/* 1888 */     if (index >= this.unite.length) {
/* 1889 */       index %= this.unite.length;
/*      */     }
/* 1891 */     if (this.unite[index] == null) {
/* 1892 */       return "";
/*      */     }
/* 1894 */     return this.unite[index];
/*      */   }
/*      */   
/*      */   public void setUnite(String[] unite) {
/* 1898 */     this.unite = unite;
/*      */   }
/*      */   
/*      */   public void setUnite(String unite) {
/* 1902 */     if (unite != null) {
/* 1903 */       this.unite = new String[] { unite };
/*      */     } else {
/* 1905 */       this.unite = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public String[] getTypesDataset() {
/* 1910 */     return this.typesDataset;
/*      */   }
/*      */   
/*      */   public void setTypesDataset(String[] typesDataset) {
/* 1914 */     this.typesDataset = typesDataset;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTypeDatasetAt(int index) {
/* 1922 */     if (this.typesDataset == null || index < 0 || index >= this.typesDataset.length || this.typesDataset[index] == null) {
/* 1923 */       return getType().getVal();
/*      */     }
/* 1925 */     return this.typesDataset[index];
/*      */   }
/*      */   
/*      */   public boolean isMultiAxes() {
/* 1929 */     return this.multiAxes;
/*      */   }
/*      */   
/*      */   public void setMultiAxes(boolean multiAxes) {
/* 1933 */     this.multiAxes = multiAxes;
/*      */   }
/*      */   
/*      */   public int getEtat() {
/* 1937 */     return this.etat;
/*      */   }
/*      */   
/*      */   public void setEtat(int etat) {
/* 1941 */     this.etat = etat;
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardGraphOpt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */