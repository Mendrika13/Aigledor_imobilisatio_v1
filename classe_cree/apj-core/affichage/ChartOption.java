/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.text.NumberFormat;
/*     */ import java.text.ParseException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import utilitaire.Utilitaire;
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
/*     */ public class ChartOption
/*     */ {
/*     */   private TableauRecherche tableau;
/*     */   private int x;
/*     */   private int y;
/*     */   private Charts chart;
/*     */   private String[] couleur;
/*     */   private String parametrePdf;
/*     */   private int tailleSomme;
/*     */   private String donneScript;
/*  33 */   private List<ObjectChart> liste = new ArrayList<>();
/*     */   
/*     */   private String colOnClick;
/*     */   private String parentName;
/*     */   
/*     */   public ChartOption(TableauRecherche tableau, Charts chart, String[] couleur, int x, int y, int colsome) throws Exception {
/*  39 */     setTableau(tableau);
/*  40 */     setTailleSomme(colsome);
/*  41 */     setChart(chart);
/*  42 */     setCouleur(couleur);
/*  43 */     setX(x);
/*  44 */     setY(y);
/*     */   }
/*     */   public void setData() throws Exception {
/*  47 */     if (Charts.isCercle(getChart().getType())) {
/*  48 */       setDataCercle();
/*     */     } else {
/*     */       
/*  51 */       setDataAutre();
/*     */     } 
/*  53 */     setparametrePdf();
/*     */   }
/*     */ 
/*     */   
/*     */   private void setDataCercle() throws ParseException {
/*  58 */     String donnerTemp = "";
/*  59 */     String dataTemp = "";
/*  60 */     String labelTemp = "";
/*  61 */     String colorTemp = "";
/*  62 */     int taille = (getTableau().getData()).length;
/*  63 */     int indice = 0;
/*  64 */     String[][] donne = getTableau().getDataDirecte();
/*  65 */     for (int i = 0; i < taille; i++, indice++) {
/*  66 */       this.liste = ObjectChart.getListe(donne, getX(), getY());
/*  67 */       if (indice == (getCouleur()).length) {
/*  68 */         indice = 0;
/*     */       }
/*  70 */       if (i != 0) {
/*  71 */         donnerTemp = donnerTemp + ",";
/*  72 */         dataTemp = dataTemp + ",";
/*  73 */         labelTemp = labelTemp + ",";
/*  74 */         colorTemp = colorTemp + ",";
/*     */       } 
/*     */       
/*  77 */       NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/*     */       
/*  79 */       dataTemp = dataTemp + nf.parse(donne[i][this.y]).doubleValue();
/*  80 */       labelTemp = labelTemp + "'" + donne[indice][this.x] + "'";
/*  81 */       colorTemp = colorTemp + "'" + this.couleur[indice] + "'";
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     this.donneScript = "{\ndatasets:[{data: [" + dataTemp + "],backgroundColor:[" + colorTemp + "]}],\nlabels:[" + labelTemp + "]}\n;";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void setparametrePdf() {
/*  96 */     this.parametrePdf = "";
/*  97 */     for (int i = 0; i < this.liste.size(); i++)
/*  98 */       this.parametrePdf += ((ObjectChart)this.liste.get(i)).getDataToString(); 
/*     */   }
/*     */   
/*     */   private void setDataAutre() throws Exception {
/* 102 */     int taille = (getTableau().getData()).length;
/* 103 */     System.out.println("------TAILLE " + taille);
/* 104 */     String[][] donne = getTableau().getDataDirecte();
/* 105 */     String[] entete = getTableau().getLibeEntete();
/* 106 */     String valeurChamp = null;
/* 107 */     String libelle = "";
/* 108 */     int tailleEntete = entete.length;
/* 109 */     String[] ordonne = new String[getTailleSomme()];
/* 110 */     String donneX = "";
/* 111 */     String couleurTemp = "#00a65a";
/*     */     
/* 113 */     for (int i = 0; i < taille; i++) {
/* 114 */       valeurChamp = donne[i][this.x];
/* 115 */       if (i != 0) {
/* 116 */         libelle = libelle + ",";
/*     */       }
/* 118 */       libelle = libelle + "'" + valeurChamp + "'";
/* 119 */       for (int j = tailleEntete - getTailleSomme(), index = 0; j < tailleEntete; j++, index++) {
/* 120 */         this.liste.add(new ObjectChart(getTableau().getLibeEntete()[j], getTableau().getDataDirecte()[i][j], getTableau().getDataDirecte()[i][getX()]));
/* 121 */         valeurChamp = donne[i][j];
/* 122 */         if (ordonne[index] == null) {
/* 123 */           ordonne[index] = "";
/*     */         }
/* 125 */         if (i != 0) {
/* 126 */           ordonne[index] = ordonne[index] + ",";
/*     */         }
/*     */         
/* 129 */         NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/* 130 */         ordonne[index] = ordonne[index] + nf.parse(valeurChamp).doubleValue();
/* 131 */         if (i == taille - 1) {
/* 132 */           if (index != 0) {
/* 133 */             donneX = donneX + ",";
/*     */           }
/*     */           
/* 136 */           if (this.couleur[index] != null) {
/* 137 */             couleurTemp = this.couleur[index];
/*     */           }
/*     */ 
/*     */           
/* 141 */           donneX = donneX + "        {\n          label: \"" + this.tableau.getLibelleAffiche()[j] + "\",\n          backgroundColor:  \"" + couleurTemp + "\",\n          borderColor: \"" + couleurTemp + "\",\n          pointColor: \"" + couleurTemp + "\",\n          pointStrokeColor: \"" + couleurTemp + "\",\n          pointHighlightFill: \"#fff\",\n          pointHighlightStroke: \"" + couleurTemp + "\",\n          data: [" + ordonne[index] + "]\n        }";
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     this.donneScript = "{\n      labels: [" + libelle + "],\n      datasets: [\n" + donneX + "        ]    }; \n";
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
/*     */   public String getScript() {
/* 170 */     String script = "<script>\n  $(function () {\nvar rectangleSet = false;" + getFunctionOnClick() + "    let data = " + this.donneScript + "    let chartCanvas = $(\"#" + this.parentName + "\").get(0).getContext(\"2d\");\n" + this.chart.getChartOption() + "  });\n</script>";
/*     */ 
/*     */     
/* 173 */     return script;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChartOption() {}
/*     */ 
/*     */   
/*     */   public TableauRecherche getTableau() {
/* 181 */     return this.tableau;
/*     */   }
/*     */   
/*     */   public String getParametrePdf() {
/* 185 */     return this.parametrePdf;
/*     */   }
/*     */   
/*     */   private void setParametrePdf(String parametrePdf) {
/* 189 */     this.parametrePdf = parametrePdf;
/*     */   }
/*     */   
/*     */   public int getTailleSomme() {
/* 193 */     return this.tailleSomme;
/*     */   }
/*     */   
/*     */   public void setTailleSomme(int tailleSomme) {
/* 197 */     this.tailleSomme = tailleSomme;
/*     */   }
/*     */   
/*     */   public void setTableau(TableauRecherche tableau) {
/* 201 */     this.tableau = tableau;
/*     */   }
/*     */   
/*     */   public int getX() {
/* 205 */     return this.x;
/*     */   }
/*     */   
/*     */   public void setX(int x) {
/* 209 */     if (x < 0 || (this.tableau != null && x > (getTableau().getLibeEntete()).length)) {
/* 210 */       x = 0;
/*     */     } else {
/*     */       
/* 213 */       this.x = x;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY() {
/* 219 */     return this.y;
/*     */   }
/*     */   
/*     */   public void setY(int y) {
/* 223 */     if (y < 0 || y < (this.tableau.getLibeEntete()).length - this.tailleSomme) {
/* 224 */       this.y = (this.tableau.getLibeEntete()).length - this.tailleSomme;
/*     */     } else {
/*     */       
/* 227 */       this.y = y;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Charts getChart() {
/* 233 */     return this.chart;
/*     */   }
/*     */   
/*     */   public void setChart(Charts chart) {
/* 237 */     this.chart = chart;
/*     */   }
/*     */   
/*     */   public String[] getCouleur() {
/* 241 */     return this.couleur;
/*     */   }
/*     */   
/*     */   public void setCouleur(String[] couleurs) throws Exception {
/* 245 */     int taille = 0;
/* 246 */     this.couleur = couleurs;
/* 247 */     if (getTableau() != null) {
/* 248 */       if (Charts.isCercle(this.chart.getType())) {
/* 249 */         taille = (this.tableau.getData()).length;
/*     */       } else {
/*     */         
/* 252 */         taille = (this.tableau.getLibeEntete()).length;
/*     */       } 
/* 254 */       if (couleurs == null || couleurs.length == 0) {
/* 255 */         Couleur color = new Couleur(0, 255, 0);
/* 256 */         Couleur[] colors = color.genererCouleur(100, taille);
/* 257 */         this.couleur = new String[taille];
/* 258 */         for (int i = 0; i < taille; i++) {
/* 259 */           this.couleur[i] = colors[i].getCouleur();
/*     */         }
/*     */       } else {
/*     */         
/* 263 */         this.couleur = new String[taille];
/* 264 */         Couleur color = new Couleur(50, 60, 50);
/* 265 */         Couleur[] colors = color.genererCouleur(50, taille);
/* 266 */         int j = 0;
/* 267 */         int i = 0;
/* 268 */         for (i = i; i < couleurs.length && i < taille; i++) {
/* 269 */           if (couleurs[i] != null) {
/* 270 */             this.couleur[i] = couleurs[i];
/*     */           } else {
/*     */             
/* 273 */             this.couleur[i] = colors[j].getCouleur();
/* 274 */             j++;
/*     */           } 
/*     */         } 
/* 277 */         for (j = j; i < taille; j++, i++) {
/* 278 */           this.couleur[i] = colors[j].getCouleur();
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getColOnClick() {
/* 286 */     return this.colOnClick;
/*     */   }
/*     */   public void setColOnClick(String colOnClick) {
/* 289 */     this.colOnClick = colOnClick;
/*     */   }
/*     */   
/*     */   public String getFunctionOnClick() {
/*     */     try {
/* 294 */       if (this.colOnClick != null) {
/* 295 */         String nomVariable = this.colOnClick;
/* 296 */         String toReturn = "let " + nomVariable + " = [";
/* 297 */         ClassMAPTable[] data = getTableau().getData();
/* 298 */         String[] values = new String[data.length];
/* 299 */         for (int i = 0; i < data.length; i++) {
/* 300 */           values[i] = CGenUtil.getValeurInsert(data[i], this.colOnClick);
/*     */         }
/* 302 */         toReturn = toReturn + Utilitaire.tabToString(values, "'", ",");
/* 303 */         toReturn = toReturn + "];";
/* 304 */         this.chart.setNomVariable(nomVariable);
/* 305 */         return toReturn;
/*     */       }
/*     */     
/* 308 */     } catch (Exception e) {
/* 309 */       e.printStackTrace();
/*     */     } 
/* 311 */     return "";
/*     */   }
/*     */   
/*     */   public String getParentName() {
/* 315 */     return this.parentName;
/*     */   }
/*     */   public void setParentName(String parentName) {
/* 318 */     this.parentName = parentName;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChartOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */