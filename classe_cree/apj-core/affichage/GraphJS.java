/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.TreeMap;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import utilitaire.UtilDB;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GraphJS
/*     */ {
/*     */   private Map<String, Map<String, Double>> datagraphe;
/*     */   private String[] dataOrdonnee;
/*     */   private String[] dataOrdonneeDessiner;
/*     */   private String dataAbscisse;
/*     */   private String[] abscisseValue;
/*     */   private Map<String, String> libelleOrdonnee;
/*     */   private Map<String, String> couleurOrdonnee;
/*     */   private String apresForm;
/*     */   
/*     */   public String[] getDataOrdonneeDessiner() {
/*  77 */     return this.dataOrdonneeDessiner;
/*     */   }
/*     */   
/*     */   public void setDataOrdonneeDessiner(String[] dataOrdonneeDessiner) {
/*  81 */     this.dataOrdonneeDessiner = dataOrdonneeDessiner;
/*     */   }
/*     */   
/*     */   public String getApresForm() {
/*  85 */     return this.apresForm;
/*     */   }
/*     */   
/*     */   public void setApresForm(String apresForm) {
/*  89 */     this.apresForm = apresForm;
/*     */   }
/*     */   
/*     */   public Map<String, String> getCouleurOrdonnee() {
/*  93 */     return this.couleurOrdonnee;
/*     */   }
/*     */   
/*     */   public void setCouleurOrdonnee(Map<String, String> couleurOrdonnee) {
/*  97 */     this.couleurOrdonnee = couleurOrdonnee;
/*     */   }
/*     */   
/*     */   public Map<String, String> getLibelleOrdonnee() {
/* 101 */     return this.libelleOrdonnee;
/*     */   }
/*     */   
/*     */   public void setLibelleOrdonnee(Map<String, String> libelleOrdonnee) {
/* 105 */     this.libelleOrdonnee = libelleOrdonnee;
/*     */   }
/*     */   
/*     */   public String[] getAbscisseValue() {
/* 109 */     return this.abscisseValue;
/*     */   }
/*     */   
/*     */   public void setAbscisseValue(String[] abscisseValue) {
/* 113 */     this.abscisseValue = abscisseValue;
/*     */   }
/*     */   
/*     */   public String[] getDataOrdonnee() {
/* 117 */     return this.dataOrdonnee;
/*     */   }
/*     */   
/*     */   public void setDataOrdonnee(String[] dataOrdonnee) {
/* 121 */     this.dataOrdonnee = dataOrdonnee;
/*     */   }
/*     */   
/*     */   public String getDataAbscisse() {
/* 125 */     return this.dataAbscisse;
/*     */   }
/*     */   
/*     */   public void setDataAbscisse(String dataAbscisse) {
/* 129 */     this.dataAbscisse = dataAbscisse;
/*     */   }
/*     */   
/*     */   public Map<String, Map<String, Double>> getDatagraphe() {
/* 133 */     return this.datagraphe;
/*     */   }
/*     */   
/*     */   public void setDatagraphe(Map<String, Map<String, Double>> datagraphe) {
/* 137 */     this.datagraphe = datagraphe;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GraphJS() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLibelleChamp(String nomCollone, String libelle) throws Exception {
/*     */     try {
/* 154 */       if (getLibelleOrdonnee() == null) {
/* 155 */         setLibelleOrdonnee(new ConcurrentHashMap<>());
/*     */       }
/* 157 */       if (isInside(nomCollone, getDataOrdonnee())) {
/* 158 */         getLibelleOrdonnee().put(nomCollone, libelle);
/*     */       } else {
/* 160 */         throw new Exception("Erreur nom de collone incorrect ou pas dans la liste");
/*     */       }
/*     */     
/* 163 */     } catch (Exception e) {
/* 164 */       e.printStackTrace();
/* 165 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCouleurp(String nomCollone, String couleur) throws Exception {
/*     */     try {
/* 177 */       if (getCouleurOrdonnee() == null) {
/* 178 */         setCouleurOrdonnee(new ConcurrentHashMap<>());
/*     */       }
/* 180 */       if (isInside(nomCollone, getDataOrdonnee())) {
/* 181 */         getCouleurOrdonnee().put(nomCollone, couleur);
/*     */       } else {
/* 183 */         throw new Exception("Erreur nom de collone incorrect ou pas dans la liste");
/*     */       }
/*     */     
/* 186 */     } catch (Exception e) {
/* 187 */       e.printStackTrace();
/* 188 */       throw e;
/*     */     } 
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
/*     */   public static boolean isInside(String key, String[] tab) throws Exception {
/* 201 */     boolean retour = false;
/*     */     try {
/* 203 */       for (int i = 0; i < tab.length; i++) {
/* 204 */         if (tab[i].equals(key)) {
/* 205 */           retour = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 209 */     } catch (Exception e) {
/* 210 */       e.printStackTrace();
/* 211 */       throw e;
/*     */     } 
/* 213 */     return retour;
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
/*     */   public GraphJS(String dataAbscisse, String[] dataOrdonnee, String collonefiltre, String ciolloneValue, String nomVue, String nomClasse, String apwhere) throws Exception {
/*     */     try {
/* 230 */       ClassMAPTable[] tab = findDatafonrJS(dataAbscisse, dataOrdonnee, collonefiltre, ciolloneValue, nomVue, nomClasse, apwhere);
/* 231 */       Map<String, Map<String, Double>> data = new ConcurrentHashMap<>();
/* 232 */       Map<Object, Object> dataTemp = new ConcurrentHashMap<>();
/* 233 */       setDataAbscisse(dataAbscisse);
/* 234 */       setDataOrdonnee(dataOrdonnee);
/* 235 */       setDataOrdonneeDessiner(dataOrdonnee);
/* 236 */       for (int j = 0; j < dataOrdonnee.length; j++) {
/* 237 */         for (int k = 0; k < tab.length; k++) {
/* 238 */           Object valeurk = CGenUtil.getValeurFieldByMethod(tab[k], dataOrdonnee[j]);
/* 239 */           Double temp_value = Double.valueOf(valeurk.toString());
/* 240 */           dataTemp.put(String.valueOf(CGenUtil.getValeurFieldByMethod(tab[k], dataAbscisse)), temp_value);
/*     */         } 
/*     */         
/* 243 */         Map<String, Double> treeMap = (Map)new TreeMap<>(dataTemp);
/* 244 */         data.put(dataOrdonnee[j], treeMap);
/* 245 */         dataTemp = new ConcurrentHashMap<>();
/*     */       } 
/*     */       
/* 248 */       setDatagraphe(data);
/* 249 */       setKeyAbscisse();
/* 250 */       for (int i = 0; i < (getDataOrdonnee()).length; i++) {
/* 251 */         setLibelleChamp(getDataOrdonnee()[i], getDataOrdonnee()[i]);
/* 252 */         setCouleurp(getDataOrdonnee()[i], "#3c8dbc");
/*     */       } 
/* 254 */     } catch (Exception e) {
/* 255 */       e.printStackTrace();
/* 256 */       throw e;
/*     */     } 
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
/*     */   public ClassMAPTable[] findDatafonrJS(String dataAbscisse, String[] dataOrdonnee, String collonefiltre, String ciolloneValue, String nomVue, String nomClasse, String apwhere) throws Exception {
/* 274 */     Connection c = null;
/*     */     
/*     */     try {
/* 277 */       String where = " and " + collonefiltre + " = '" + ciolloneValue + "' " + apwhere + " order by " + dataAbscisse + " asc ";
/* 278 */       c = (new UtilDB()).GetConn();
/* 279 */       ClassMAPTable t = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/* 280 */       t.setNomTable(nomVue);
/* 281 */       ClassMAPTable[] tab = (ClassMAPTable[])CGenUtil.rechercher(t, null, null, c, where);
/* 282 */       return tab;
/* 283 */     } catch (Exception e) {
/* 284 */       e.printStackTrace();
/* 285 */       throw e;
/*     */     } finally {
/* 287 */       if (c != null) {
/* 288 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKeyAbscisse() {
/* 297 */     String[] retour = null;
/*     */     try {
/* 299 */       List<String> list_temp = new ArrayList<>();
/* 300 */       if (getDatagraphe() != null && (getDataOrdonnee()).length > 0)
/*     */       {
/* 302 */         for (String key : ((Map)getDatagraphe().get(getDataOrdonnee()[0])).keySet()) {
/* 303 */           list_temp.add(key);
/*     */         }
/*     */       }
/* 306 */       if (list_temp.size() > 0) {
/* 307 */         retour = new String[list_temp.size()];
/* 308 */         for (int i = 0; i < list_temp.size(); i++) {
/* 309 */           retour[i] = list_temp.get(i);
/*     */         }
/*     */       } 
/* 312 */       setAbscisseValue(retour);
/* 313 */     } catch (Exception e) {
/* 314 */       e.printStackTrace();
/* 315 */       throw e;
/*     */     } 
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
/*     */   public static String convertTabStringToLabelJS(String[] tab) throws Exception {
/* 330 */     String retour = "[";
/*     */     try {
/* 332 */       for (int i = 0; i < tab.length; i++) {
/* 333 */         if (i == tab.length - 1) {
/* 334 */           retour = retour + "\"" + tab[i] + "\"";
/*     */         } else {
/* 336 */           retour = retour + "\"" + tab[i] + "\" ,";
/*     */         } 
/*     */       } 
/* 339 */       retour = retour + "]";
/* 340 */       System.out.println("retour = " + retour);
/* 341 */     } catch (Exception e) {
/* 342 */       e.printStackTrace();
/* 343 */       throw e;
/*     */     } 
/* 345 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String construireDatasets() throws Exception {
/* 356 */     String retour = "[";
/*     */     try {
/* 358 */       if ((getDataOrdonneeDessiner()).length > 0) {
/* 359 */         for (int i = 0; i < getDatagraphe().size(); i++) {
/* 360 */           String ordonnee_temp = getDataOrdonnee()[i];
/* 361 */           boolean testMandalo = false;
/* 362 */           if (isInside(ordonnee_temp, getDataOrdonneeDessiner())) {
/* 363 */             testMandalo = true;
/*     */           }
/* 365 */           if (testMandalo) {
/* 366 */             if (i == getDatagraphe().size() - 1) {
/* 367 */               retour = retour + " { label : \"" + (String)getLibelleOrdonnee().get(ordonnee_temp) + "\" , ";
/* 368 */               retour = retour + " data: [";
/* 369 */               for (int k = 0; k < (getAbscisseValue()).length; k++) {
/* 370 */                 Double temp = (Double)((Map)getDatagraphe().get(ordonnee_temp)).get(getAbscisseValue()[k]);
/* 371 */                 if (k == (getAbscisseValue()).length - 1) {
/* 372 */                   retour = retour + temp;
/*     */                 } else {
/* 374 */                   retour = retour + temp + ",";
/*     */                 } 
/*     */               } 
/*     */               
/* 378 */               retour = retour + " ],";
/*     */               
/* 380 */               retour = retour + "borderColor: ['" + (String)getCouleurOrdonnee().get(ordonnee_temp) + "'],";
/*     */               
/* 382 */               retour = retour + "borderWidth: 2 } ";
/*     */             } else {
/* 384 */               retour = retour + " { label : \"" + (String)getLibelleOrdonnee().get(ordonnee_temp) + "\" , ";
/* 385 */               retour = retour + " data: [";
/* 386 */               for (int k = 0; k < (getAbscisseValue()).length; k++) {
/* 387 */                 Double temp = (Double)((Map)getDatagraphe().get(ordonnee_temp)).get(getAbscisseValue()[k]);
/* 388 */                 if (k == (getAbscisseValue()).length - 1) {
/* 389 */                   retour = retour + temp;
/*     */                 } else {
/* 391 */                   retour = retour + temp + ",";
/*     */                 } 
/*     */               } 
/*     */               
/* 395 */               retour = retour + " ],";
/*     */               
/* 397 */               retour = retour + "borderColor: ['" + (String)getCouleurOrdonnee().get(ordonnee_temp) + "'],";
/*     */               
/* 399 */               retour = retour + "borderWidth: 2 } ,";
/*     */             } 
/*     */           }
/*     */         } 
/* 403 */         retour = retour + "]";
/*     */       } 
/* 405 */     } catch (Exception e) {
/* 406 */       e.printStackTrace();
/* 407 */       throw e;
/*     */     } 
/* 409 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHtmlJs(String idDuCanvas) throws Exception {
/* 420 */     String retour = "";
/*     */     try {
/* 422 */       if (getDatagraphe() != null)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 428 */         retour = retour + "var ctxL = document.getElementById(\"" + idDuCanvas + "\").getContext('2d');    var myLineChart = new Chart(ctxL, {        type: 'line',        data: {            labels: " + convertTabStringToLabelJS(getAbscisseValue()) + ",            datasets: " + construireDatasets() + "        },        options: {            responsive: true        }    });";
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 435 */     catch (Exception e) {
/* 436 */       e.printStackTrace();
/* 437 */       throw e;
/*     */     } 
/* 439 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String converTableauStrongTovirg(String[] tab) throws Exception {
/* 449 */     String retour = "";
/*     */     try {
/* 451 */       if (tab != null && 
/* 452 */         tab.length > 0) {
/* 453 */         for (int i = 0; i < tab.length; i++) {
/* 454 */           if (i == tab.length - 1) {
/* 455 */             retour = retour + tab[i];
/*     */           } else {
/* 457 */             retour = retour + tab[i] + ",";
/*     */           }
/*     */         
/*     */         } 
/*     */       }
/* 462 */     } catch (Exception e) {
/* 463 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 466 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String construireFiltreGraphe() throws Exception {
/* 475 */     String retour = "<form action=\"" + getApresForm() + "\" method=\"post\">";
/*     */     try {
/* 477 */       for (int i = 0; i < (getDataOrdonnee()).length; i++)
/*     */       {
/*     */         
/* 480 */         retour = retour + "<div class=\"custom-control custom-checkbox\">\n                          <label class=\"custom-control-label\" for=\"customCheck1\">" + (String)getLibelleOrdonnee().get(getDataOrdonnee()[i]) + "</label>\n                          <input type=\"checkbox\" class=\"custom-control-input\" name=\"" + getDataOrdonnee()[i] + "\" " + printchecked(getDataOrdonnee()[i], getDataOrdonneeDessiner()) + ">\n                         </div>";
/*     */       }
/*     */       
/* 483 */       retour = retour + "<button class=\"btn btn-success\">Dessiner</button>";
/* 484 */       retour = retour + "</form>";
/* 485 */     } catch (Exception e) {
/* 486 */       e.printStackTrace();
/* 487 */       throw e;
/*     */     } 
/* 489 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] convertListTotab(List<String> liste) throws Exception {
/* 499 */     String[] retour = null;
/*     */     
/*     */     try {
/* 502 */       if (liste.size() > 0) {
/* 503 */         retour = new String[liste.size()];
/* 504 */         for (int i = 0; i < liste.size(); i++) {
/* 505 */           retour[i] = liste.get(i);
/*     */         }
/*     */       } 
/* 508 */     } catch (Exception e) {
/* 509 */       e.printStackTrace();
/* 510 */       throw e;
/*     */     } 
/* 512 */     return retour;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String printchecked(String text, String[] tab) throws Exception {
/* 517 */     String retour = "";
/*     */     try {
/* 519 */       if (isInside(text, tab)) retour = "checked"; 
/* 520 */     } catch (Exception e) {
/* 521 */       e.printStackTrace();
/* 522 */       throw e;
/*     */     } 
/* 524 */     return retour;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\GraphJS.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */