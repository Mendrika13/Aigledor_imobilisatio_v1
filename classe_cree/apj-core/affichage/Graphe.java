/*     */ package affichage;
/*     */ import bean.AdminGen;
/*     */ import bean.ClassMAPTable;
/*     */ import com.google.gson.Gson;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ 
/*     */ public class Graphe {
/*     */   ClassMAPTable[] donnees;
/*     */   String colAbs;
/*     */   String[] colsOrd;
/*  18 */   String typeGraphe = "bar"; String[] colsOrdLib; String idGraphe; Map<String, Double>[] valeurs;
/*     */   String[] bgCouleurs;
/*     */   String nomColTri;
/*  21 */   String[] couleurs = new String[] { "#FFB3BA", "#FFDFBA", "#FFFFBA", "#BAFFC9", "#BAE1FF", "#E2C6FF", "#F8C8DC", "#F3E5AB", "#CCE2CB", "#D4F1F4", "#F7D1CD", "#E8E8A6", "#C6E2E9", "#D5CFE1", "#EAD5E6", "#FAE3D9", "#D6E2E9", "#E2F0CB", "#FDE2FF", "#D7E3FC", "#F6F0C4", "#C9E4DE", "#ECCBD9", "#D4BBDD", "#E3DFFD", "#F7F7F7", "#FFE5E5", "#FFF1E6", "#E8F6EF", "#E0F7FA" };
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Graphe() {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Graphe(ClassMAPTable[] donnees, String colAbs, String[] colsOrd, String[] colsOrdLib, String idGraphe, String nomColTri) throws Exception {
/*  65 */     setColAbs(colAbs);
/*  66 */     setNomColTri(nomColTri);
/*  67 */     setDonnees(donnees);
/*  68 */     setColsOrd(colsOrd);
/*  69 */     setColsOrdLib(colsOrdLib);
/*  70 */     setIdGraphe(idGraphe);
/*     */     
/*  72 */     genererValeurs();
/*  73 */     genererCouleursRandom();
/*     */   }
/*     */   public Graphe(Map<String, Double>[] donnees, String colAbs, String[] colsOrd, String[] colsOrdLib, String idGraphe, String nomColTri) throws Exception {
/*  76 */     setColAbs(colAbs);
/*  77 */     setNomColTri(nomColTri);
/*  78 */     setValeurs(donnees);
/*  79 */     setColsOrd(colsOrd);
/*  80 */     setColsOrdLib(colsOrdLib);
/*  81 */     setIdGraphe(idGraphe);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHtml() {
/*  86 */     return "<script>\n  (function() {\n    const ctx = document.getElementById('" + 
/*     */       
/*  88 */       getIdGraphe() + "');\n    new Chart(ctx, {\n      type: '" + 
/*     */       
/*  90 */       getTypeGraphe() + "',\n      data: {\n        labels: " + 
/*     */       
/*  92 */       getColsOrdJson() + ",\n        datasets: " + 
/*  93 */       getGrapheDataJson() + "\n      },\n      options: {\n        responsive: true,\n        maintainAspectRatio: false\n      }\n    });\n  })();\n</script>\n";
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
/*     */   public String getHtml(String var) {
/* 110 */     String script = "<script>const " + var + " = document.getElementById('" + getIdGraphe() + "');\nnew Chart(" + var + ", {\n type: '" + getTypeGraphe() + "',\n  data: {\n  labels: " + getColsOrdJson() + ",\n  datasets: " + getGrapheDataJson() + "\n},\n";
/*     */ 
/*     */ 
/*     */     
/* 114 */     if (getTypeGraphe().equalsIgnoreCase("pie"))
/*     */     {
/* 116 */       script = script + "plugins: [{\n  afterDatasetsDraw: function(chart) {\n    if (chart.config.type === 'pie') {\n      const ctx = chart.ctx;\n      const data = chart.data.datasets[0].data;\n      const total = data.reduce((a, b) => a + b, 0);\n      chart.data.datasets.forEach((dataset, i) => {\n        const meta = chart.getDatasetMeta(i);\n        meta.data.forEach((element, index) => {\n          const value = dataset.data[index];\n          const percentage = ((value / total) * 100).toFixed(1);\n          const position = element.tooltipPosition();\n          ctx.save();\n          ctx.font = 'bold 14px Arial';\n          ctx.textAlign = 'center';\n          ctx.textBaseline = 'middle';\n          const text = percentage + '%';\n          ctx.strokeStyle = '#fff';\n          ctx.lineWidth = 3;\n          ctx.strokeText(text, position.x, position.y);\n          ctx.fillStyle = '#000';\n          ctx.fillText(text, position.x, position.y);\n          ctx.restore();\n        });\n      });\n    }\n  }\n}],\n";
/*     */     }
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
/* 146 */     script = script + "options: {\n responsive : true";
/*     */     
/* 148 */     if (getTypeGraphe().equalsIgnoreCase("pie")) {
/* 149 */       script = script + ",plugins: {\n  legend: { display: true }\n}";
/*     */     }
/*     */     else {
/*     */       
/* 153 */       script = script + ",plugins: {legend: { display: true }}";
/*     */     } 
/* 155 */     script = script + "}\n});</script>\n";
/*     */ 
/*     */     
/* 158 */     return script;
/*     */   }
/*     */   public String getHtml(String var, boolean estHorizontal) {
/* 161 */     boolean cacherLegende = ((getColsOrd()).length == 1 && getColsOrd()[0].isEmpty());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 170 */     String script = "<script>const " + var + " = document.getElementById('" + getIdGraphe() + "');\nnew Chart(" + var + ", {\n  type: '" + getTypeGraphe() + "',\n  data: {\n    labels: " + getColsOrdJson() + ",\n    datasets: " + getGrapheDataJson() + "\n  },\n  options: {\n    responsive: true" + (estHorizontal ? ",\n    indexAxis: 'y'" : "") + (cacherLegende ? ",\n    plugins: { legend: { display: false } }" : "") + "\n  }\n});</script>\n";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     return script;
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
/*     */ 
/*     */   
/*     */   public String getGrapheDataJson() {
/* 230 */     Gson gson = new Gson();
/* 231 */     List<Map<String, Object>> datasets = new ArrayList<>();
/*     */     
/* 233 */     for (int i = 0; i < (getValeurs()).length; i++) {
/* 234 */       Map<String, Object> dataset = new HashMap<>();
/*     */ 
/*     */       
/* 237 */       dataset.put("label", getColOrdAff(i));
/*     */ 
/*     */       
/* 240 */       Map<String, Double> val = getValeurs()[i];
/* 241 */       dataset.put("data", val.values());
/*     */ 
/*     */       
/* 244 */       if (getTypeGraphe().equalsIgnoreCase("line")) {
/*     */         
/* 246 */         String color = getCouleurs()[i % (getCouleurs()).length];
/* 247 */         dataset.put("borderColor", color);
/* 248 */         dataset.put("backgroundColor", color);
/* 249 */         dataset.put("tension", Double.valueOf(0.1D));
/* 250 */         dataset.put("fill", Boolean.valueOf(false));
/*     */       }
/* 252 */       else if (getTypeGraphe().equalsIgnoreCase("doughnut") || getTypeGraphe().equalsIgnoreCase("pie")) {
/*     */         
/* 254 */         List<String> colorList = new ArrayList<>();
/* 255 */         int colorIndex = 0;
/* 256 */         for (int j = 0; j < val.size(); j++) {
/* 257 */           colorList.add(getCouleurs()[colorIndex % (getCouleurs()).length]);
/* 258 */           colorIndex++;
/*     */         } 
/* 260 */         dataset.put("backgroundColor", colorList);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 265 */         dataset.put("backgroundColor", getCouleurs()[i % (getCouleurs()).length]);
/*     */       } 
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
/* 277 */       datasets.add(dataset);
/*     */     } 
/*     */     
/* 280 */     return gson.toJson(datasets);
/*     */   }
/*     */   public String getColOrdAff(int i) {
/* 283 */     if (getColsOrdLib() != null && (getColsOrdLib()).length > 0) {
/* 284 */       return getColsOrdLib()[i];
/*     */     }
/* 286 */     return getColsOrd()[i];
/*     */   }
/*     */   public String getColsOrdJson() {
/* 289 */     Gson gson = new Gson();
/* 290 */     Set<String> keys = new LinkedHashSet<>(getValeurs()[0].keySet());
/* 291 */     return gson.toJson(keys);
/*     */   }
/*     */   
/*     */   public void genererValeurs() throws Exception {
/* 295 */     HashMap[] arrayOfHashMap = new HashMap[(getColsOrd()).length];
/* 296 */     AdminGen gen = new AdminGen();
/* 297 */     for (int i = 0; i < (getColsOrd()).length; i++) {
/* 298 */       String col = getColsOrd()[i];
/* 299 */       arrayOfHashMap[i] = (HashMap)gen.getValeurParColonne(getDonnees(), getColAbs(), col);
/*     */     } 
/*     */     
/* 302 */     setValeurs((Map<String, Double>[])arrayOfHashMap);
/*     */   }
/*     */   
/*     */   public void ajoutClicDroite(String texte, String page, boolean estModal) {}
/*     */   
/*     */   public void setClicGauche(String page, String id, boolean estModal, HttpServletResponse res) throws Exception {
/* 308 */     if (!estModal)
/*     */     {
/*     */       
/* 311 */       res.sendRedirect(page + "?id=" + id); } 
/*     */   }
/*     */   
/*     */   public static String[] genererCouleur() {
/* 315 */     String[] couleurs = new String[2];
/* 316 */     int r = (int)(Math.random() * 256.0D);
/* 317 */     int g = (int)(Math.random() * 256.0D);
/* 318 */     int b = (int)(Math.random() * 256.0D);
/* 319 */     couleurs[0] = String.format(Locale.US, "rgba(%d,%d,%d,%.1f)", new Object[] {
/*     */ 
/*     */           
/* 322 */           Integer.valueOf(r), Integer.valueOf(g), Integer.valueOf(b), Double.valueOf(0.2D)
/*     */         });
/* 324 */     couleurs[1] = String.format(Locale.US, "rgba(%d,%d,%d,%.1f)", new Object[] {
/*     */ 
/*     */           
/* 327 */           Integer.valueOf(r), Integer.valueOf(g), Integer.valueOf(b), Double.valueOf(1.0D)
/*     */         });
/* 329 */     return couleurs;
/*     */   }
/*     */   public void genererCouleursRandom() {
/* 332 */     String[] couleurs = new String[this.colsOrd.length];
/* 333 */     String[] bgCouleurs = new String[this.colsOrd.length];
/* 334 */     for (int i = 0; i < couleurs.length; i++) {
/* 335 */       String[] coul = genererCouleur();
/* 336 */       couleurs[i] = coul[0];
/* 337 */       bgCouleurs[i] = coul[1];
/*     */     } 
/* 339 */     setCouleurs(couleurs);
/* 340 */     setBgCouleurs(bgCouleurs);
/*     */   }
/*     */   
/*     */   public void genererCouleurs() {
/* 344 */     String[] couleurs = new String[this.colsOrd.length];
/* 345 */     String[] bgCouleurs = new String[this.colsOrd.length];
/*     */     
/* 347 */     String bg = "RGB(109, 70, 207,0.7)";
/* 348 */     String br = "RGB(109, 70, 207,1)";
/* 349 */     couleurs[0] = bg;
/* 350 */     bgCouleurs[0] = br;
/*     */     
/* 352 */     String bg2 = "RGBA(232, 151, 51,0.7)";
/* 353 */     String br2 = "RGBA(232, 151, 51,1)";
/* 354 */     couleurs[1] = bg2;
/* 355 */     bgCouleurs[1] = br2;
/*     */ 
/*     */     
/* 358 */     String bg3 = "RGBA(0, 153, 106,0.7)";
/* 359 */     String br3 = "RGBA(0, 153, 106,1)";
/* 360 */     couleurs[2] = bg3;
/* 361 */     bgCouleurs[2] = br3;
/*     */ 
/*     */ 
/*     */     
/* 365 */     for (int i = 3; i < couleurs.length; i++) {
/* 366 */       String[] coul = genererCouleur();
/* 367 */       couleurs[i] = coul[0];
/* 368 */       bgCouleurs[i] = coul[1];
/*     */     } 
/* 370 */     setCouleurs(couleurs);
/* 371 */     setBgCouleurs(bgCouleurs);
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getDonnees() {
/* 375 */     return this.donnees;
/*     */   }
/*     */   
/*     */   public void setDonnees(ClassMAPTable[] donnees) throws Exception {
/* 379 */     this.donnees = AdminGen.trier(donnees, new String[] { getNomColTri() }, new String[] { "asc" });
/*     */   }
/*     */   
/*     */   public String getColAbs() {
/* 383 */     return this.colAbs;
/*     */   }
/*     */   
/*     */   public void setColAbs(String colAbs) {
/* 387 */     this.colAbs = colAbs;
/*     */   }
/*     */   
/*     */   public String[] getColsOrd() {
/* 391 */     return this.colsOrd;
/*     */   }
/*     */   
/*     */   public void setColsOrd(String[] colsOrd) {
/* 395 */     this.colsOrd = colsOrd;
/*     */   }
/*     */   
/*     */   public String[] getColsOrdLib() {
/* 399 */     return this.colsOrdLib;
/*     */   }
/*     */   
/*     */   public void setColsOrdLib(String[] colsOrdLib) {
/* 403 */     this.colsOrdLib = colsOrdLib;
/*     */   }
/*     */   
/*     */   public String getIdGraphe() {
/* 407 */     return this.idGraphe;
/*     */   }
/*     */   
/*     */   public void setIdGraphe(String idGraphe) {
/* 411 */     this.idGraphe = idGraphe;
/*     */   }
/*     */   
/*     */   public Map<String, Double>[] getValeurs() {
/* 415 */     return this.valeurs;
/*     */   }
/*     */   
/*     */   public void setValeurs(Map<String, Double>[] valeurs) {
/* 419 */     this.valeurs = valeurs;
/*     */   }
/*     */   
/*     */   public String getTypeGraphe() {
/* 423 */     return this.typeGraphe;
/*     */   }
/*     */   
/*     */   public void setTypeGraphe(String typeGraphe) {
/* 427 */     this.typeGraphe = typeGraphe;
/*     */   }
/*     */   
/*     */   public String[] getCouleurs() {
/* 431 */     return this.couleurs;
/*     */   }
/*     */   
/*     */   public void setCouleurs(String[] couleurs) {
/* 435 */     this.couleurs = couleurs;
/*     */   }
/*     */   
/*     */   public String[] getBgCouleurs() {
/* 439 */     return this.bgCouleurs;
/*     */   }
/*     */   
/*     */   public void setBgCouleurs(String[] bgCouleurs) {
/* 443 */     this.bgCouleurs = bgCouleurs;
/*     */   }
/*     */   
/*     */   public String getNomColTri() {
/* 447 */     return this.nomColTri;
/*     */   }
/*     */   
/*     */   public void setNomColTri(String nomColTri) {
/* 451 */     this.nomColTri = nomColTri;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Graphe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */