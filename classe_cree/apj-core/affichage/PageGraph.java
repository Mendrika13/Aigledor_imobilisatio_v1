/*     */ package affichage;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.lang.reflect.Field;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ public class PageGraph
/*     */   extends PageRechercheGroupe
/*     */ {
/*  12 */   private String jsonx = "";
/*  13 */   private String jsony = "";
/*     */   
/*  15 */   private int height = 230;
/*     */   private ChartOption chartOption;
/*     */   private String[] couleur;
/*  18 */   private int x = -1;
/*  19 */   private int y = -1;
/*  20 */   private Charts chart = new Charts();
/*  21 */   private String nomBoutonImprimer = "Imprimer";
/*  22 */   private String entete = "Graphique";
/*  23 */   private String chartName = "barChart";
/*     */   
/*     */   public PageGraph(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] colGr, String[] sommGr, int nbCol, int somGr) throws Exception {
/*  26 */     super(o, req, vrt, listInterval, nbRange, colGr, sommGr, nbCol, somGr);
/*  27 */     this.couleur = new String[getNbColGroupe() + getNbSommeGrp()];
/*     */   }
/*     */   
/*     */   public String getJsonx() {
/*  31 */     return this.jsonx;
/*     */   }
/*     */   
/*     */   public void setJsonx(String jsonx) {
/*  35 */     this.jsonx = jsonx;
/*     */   }
/*     */   
/*     */   public String getJsony() {
/*  39 */     return this.jsony;
/*     */   }
/*     */   
/*     */   public void setJsony(String jsony) {
/*  43 */     this.jsony = jsony;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/*  47 */     return this.height;
/*     */   }
/*     */   
/*     */   public void setHeight(int height) {
/*  51 */     this.height = height;
/*     */   }
/*     */   
/*     */   public Charts getChart() {
/*  55 */     return this.chart;
/*     */   }
/*     */   
/*     */   public void setChart(Charts chart) {
/*  59 */     this.chart = chart;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage() throws Exception {
/*  69 */     System.out.println("order =============" + getOrdre());
/*  70 */     getValeurFormulaire();
/*     */     
/*  72 */     preparerData();
/*     */     
/*  74 */     makeTableauRecap();
/*     */     
/*  76 */     String[] enteteAuto = Utilitaire.ajouterTableauString(getColGroupe(), getSommeGroupe());
/*  77 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*     */     
/*  79 */     ClassMAPTable crt = getCritere();
/*  80 */     Field[] listF = crt.getClass().getDeclaredFields();
/*  81 */     setTableau(new TableauRecherche(getListe(), enteteAuto, critereLienTab, listF));
/*  82 */     verifierXY();
/*  83 */     this.chartOption = new ChartOption(getTableau(), getChart(), this.couleur, this.x, this.y, getNbSommeGrp());
/*  84 */     this.chartOption.setParentName(this.chartName);
/*  85 */     this.chartOption.setData();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {
/* 103 */     String text = " <!--BAR CHART--> \n          <div class=\"box box-success\">\n            <div class=\"box-header with-border\">\n              <h3 class=\"box-title\">" + getTitre() + "</h3>\n\n            </div>\n            <div class=\"box-body\">\n              <div class=\"chart\">\n                <canvas id=\"" + this.chartName + "\" style=\"height:" + getHeight() + "px\"></canvas>\n              </div>\n            </div>\n             <!--/.box-body--> \n          </div>" + this.chartOption.getScript() + "\n";
/*     */     
/* 105 */     setHtml(text);
/*     */     
/* 107 */     System.out.println("-------------------------------------------------------------------------");
/* 108 */     System.out.println(text);
/* 109 */     System.out.println("-------------------------------------------------------------------------");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ChartOption getChartOption() {
/* 115 */     return this.chartOption;
/*     */   }
/*     */   
/*     */   public void setChartOption(ChartOption chartOption) {
/* 119 */     this.chartOption = chartOption;
/*     */   }
/*     */   
/*     */   public int getIndiceColone(String colonneString) {
/* 123 */     int colonne = -1;
/* 124 */     String[] entete = Utilitaire.concatener(getColGroupe(), getColSomme());
/* 125 */     int taille = entete.length;
/* 126 */     for (int i = 0; i < taille; i++) {
/* 127 */       if (entete[i].equalsIgnoreCase(colonneString)) {
/* 128 */         colonne = i;
/*     */         break;
/*     */       } 
/*     */     } 
/* 132 */     return colonne;
/*     */   }
/*     */   
/*     */   public void setCouleur(String colonne, String color) throws Exception {
/* 136 */     int indice = getIndiceColone(colonne);
/* 137 */     if (indice < 0) {
/* 138 */       throw new Exception("Colonne introuvable");
/*     */     }
/*     */     
/* 141 */     this.couleur[indice] = color;
/*     */   }
/*     */ 
/*     */   
/*     */   private void verifierXY() {
/* 146 */     int difference = (getTableau().getLibeEntete()).length - getNbSommeGrp();
/*     */     
/* 148 */     if (getTableau() != null && 
/* 149 */       this.x > difference) {
/* 150 */       this.x = 0;
/* 151 */       this.y -= difference;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getX() {
/* 158 */     return this.x;
/*     */   }
/*     */   
/*     */   public void setX(String colonne) {
/* 162 */     this.x = getIndiceColone(colonne);
/*     */   }
/*     */   public void setY(int Y) {
/* 165 */     if (Y >= getNbSommeGrp() + getNbColGroupe()) {
/* 166 */       this.y = getNbColGroupe();
/*     */     } else {
/*     */       
/* 169 */       this.y = Y;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getY() {
/* 174 */     return this.y;
/*     */   }
/*     */   
/*     */   public void setX(int x) {
/* 178 */     if (x > getNbColGroupe()) {
/* 179 */       this.x = 0;
/*     */     } else {
/*     */       
/* 182 */       this.x = x;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setY(String colonne) {
/* 188 */     this.y = getIndiceColone(colonne);
/*     */   }
/*     */   
/*     */   public void setCouleur(String[] couleurs) {
/* 192 */     this.couleur = couleurs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBasPage() {
/* 206 */     String temp = "<form action=\"../ChartServlet\" methode=\"post\">\n  <input type=\"hidden\" name=\"data\" value=\"" + this.chartOption.getParametrePdf() + "\">\n  <input type=\"hidden\" name=\"chart\" value=\"" + getChart().getType() + "\">\n  <input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\">\n  <input type=\"hidden\" name=\"entete\" value=\"" + getEntete() + "\">\n  <input class=\"btn btn-default\" type=\"submit\" value=\"" + getNomBoutonImprimer() + "\">\n</form>";
/*     */ 
/*     */     
/* 209 */     return temp;
/*     */   }
/*     */   
/*     */   public String getNomBoutonImprimer() {
/* 213 */     return this.nomBoutonImprimer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNomBoutonImprimer(String nomBoutonImprimer) {
/* 221 */     this.nomBoutonImprimer = nomBoutonImprimer;
/*     */   }
/*     */   
/*     */   public String getEntete() {
/* 225 */     return this.entete;
/*     */   }
/*     */   
/*     */   public void setEntete(String entete) {
/* 229 */     this.entete = entete;
/*     */   }
/*     */   
/*     */   public String getChartName() {
/* 233 */     return this.chartName;
/*     */   }
/*     */   
/*     */   public void setChartName(String chartName) {
/* 237 */     this.chartName = chartName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 242 */     String ordreTempo = getOrdre();
/* 243 */     super.makeCritere();
/* 244 */     if (ordreTempo != null && ordreTempo.compareTo("") != 0) {
/* 245 */       setOrdre(ordreTempo);
/*     */     }
/* 247 */     if (getOrdre() == null)
/* 248 */       setOrdre(" order by " + Utilitaire.tabToString(getColGroupe(), "", ",") + " asc"); 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageGraph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */