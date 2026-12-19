/*      */ package bean;
/*      */ 
/*      */ import java.lang.reflect.Array;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.Statement;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Vector;
/*      */ import java.util.stream.Collectors;
/*      */ import utilitaire.UtilExcel;
/*      */ import utilitaire.Utilitaire;
/*      */ import utilitaire.XlsImport;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class AdminGen
/*      */ {
/*      */   public static LinkedHashMap<String, ClassMAPTable[]> toHashLinked(ClassMAPTable[] lo, String attrCle) throws Exception {
/*   26 */     LinkedHashMap<String, ClassMAPTable[]> result = (LinkedHashMap)new LinkedHashMap<>();
/*      */     
/*   28 */     for (ClassMAPTable obj : lo) {
/*   29 */       String key = CGenUtil.getValeurInsert(obj, attrCle);
/*   30 */       result.putIfAbsent(key, new ClassMAPTable[0]);
/*   31 */       ClassMAPTable[] currentArray = result.get(key);
/*   32 */       ClassMAPTable[] newArray = new ClassMAPTable[currentArray.length + 1];
/*   33 */       System.arraycopy(currentArray, 0, newArray, 0, currentArray.length);
/*   34 */       newArray[currentArray.length] = obj;
/*   35 */       result.put(key, newArray);
/*      */     } 
/*      */     
/*   38 */     return result;
/*      */   }
/*      */   
/*      */   public static Map<String, Double> getDataChart(ClassMAPTable[] data, String nomAttr, String nomColValeur) throws Exception {
/*   42 */     Map<String, Double> dataChart = new LinkedHashMap<>();
/*   43 */     LinkedHashMap<String, ClassMAPTable[]> hashe = toHashLinked(data, nomAttr);
/*   44 */     for (String key : hashe.keySet()) {
/*   45 */       ClassMAPTable[] groupe = hashe.get(key);
/*   46 */       double somme = calculSommeDouble(groupe, nomColValeur);
/*   47 */       dataChart.put(key, Double.valueOf(somme));
/*      */     } 
/*   49 */     return dataChart;
/*      */   }
/*      */   public static Map<String, Double> getDataChartAvecNombre(ClassMAPTable[] data, String nomAttr, String nomColValeur) throws Exception {
/*   52 */     Map<String, Double> dataChart = new LinkedHashMap<>();
/*   53 */     LinkedHashMap<String, ClassMAPTable[]> hashe = toHashLinked(data, nomAttr);
/*   54 */     for (String key : hashe.keySet()) {
/*   55 */       ClassMAPTable[] groupe = hashe.get(key);
/*   56 */       double somme = 0.0D;
/*   57 */       if (nomColValeur != null && nomColValeur.compareTo("nombrepargroupe") == 0) { somme = groupe.length; }
/*   58 */       else { somme = calculSommeDouble(groupe, nomColValeur); }
/*   59 */        dataChart.put(key, Double.valueOf(somme));
/*      */     } 
/*   61 */     return dataChart;
/*      */   }
/*      */   public static Map<String, Double[]> getDataChartAvecNombre(ClassMAPTable[] data, String nomAttr, String[] nomColValeurListe) throws Exception {
/*   64 */     if (nomColValeurListe == null) return null; 
/*   65 */     Map<String, Double[]> dataChart = (Map)new LinkedHashMap<>();
/*   66 */     LinkedHashMap<String, ClassMAPTable[]> hashe = toHashLinked(data, nomAttr);
/*   67 */     for (String key : hashe.keySet()) {
/*   68 */       ClassMAPTable[] groupe = hashe.get(key);
/*   69 */       Double[] somme = new Double[nomColValeurListe.length];
/*   70 */       for (int i = 0; i < nomColValeurListe.length; i++) {
/*      */         
/*   72 */         String nomColValeur = nomColValeurListe[i];
/*   73 */         if (nomColValeur != null && nomColValeur.compareTo("nombrepargroupe") == 0)
/*   74 */         { somme[i] = Double.valueOf(groupe.length); }
/*   75 */         else { somme[i] = Double.valueOf(calculSommeDouble(groupe, nomColValeur)); }
/*      */       
/*   77 */       }  dataChart.put(key, somme);
/*      */     } 
/*   79 */     return dataChart;
/*      */   }
/*      */   public static Map<String, String[]> getDataChartAvecNombreToString(ClassMAPTable[] data, String nomAttr, String[] nomColValeurListe) throws Exception {
/*   82 */     Map<String, Double[]> mapDouble = getDataChartAvecNombre(data, nomAttr, nomColValeurListe);
/*      */     
/*   84 */     Map<String, String[]> mapString = (Map<String, String[]>)mapDouble.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> (String[])Arrays.<Object>stream((Object[])entry.getValue()).map(String::valueOf).toArray(())));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   90 */     return mapString;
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
/*      */   public static String[] getDistinct(ClassMAPTable[] liste, String attr) throws Exception {
/*  102 */     List<String> ls = new ArrayList<>();
/*  103 */     for (ClassMAPTable c : liste) {
/*      */       
/*  105 */       String valeur = (String)CGenUtil.getValeurFieldByMethod(c, attr);
/*  106 */       if (!ls.contains(valeur)) ls.add(valeur); 
/*      */     } 
/*  108 */     return ls.<String>toArray(new String[ls.size()]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] copier(ClassMAPTable[] aCopier) throws Exception {
/*  117 */     ClassMAPTable[] retour = new ClassMAPTable[aCopier.length];
/*  118 */     for (int i = 0; i < aCopier.length; i++)
/*      */     {
/*  120 */       retour[i].genererPKInterne();
/*      */     }
/*  122 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void copierToTable(ClassMAPTable[] aCopier) throws Exception {
/*  130 */     for (int i = 0; i < aCopier.length; i++) {
/*  131 */       aCopier[i].genererPKInterne();
/*  132 */       aCopier[i].insertToTableWithHisto("6");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setRangExequo(ClassMAPTable[] liste, String attrVal, String attrRang) throws Exception {
/*  143 */     liste[0].setValChamp(attrRang, "1");
/*  144 */     int rangResultat = 1;
/*  145 */     int mitovy = 0;
/*  146 */     for (int i = 1; i < liste.length; i++) {
/*      */       
/*  148 */       if (liste[i].getValInsert(attrVal).equals(liste[i - 1].getValInsert(attrVal))) {
/*      */         
/*  150 */         mitovy++;
/*      */       }
/*      */       else {
/*      */         
/*  154 */         rangResultat = rangResultat + mitovy + 1;
/*  155 */         mitovy = 0;
/*      */       } 
/*  157 */       liste[i].setValChamp(attrRang, String.valueOf(rangResultat));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void insertGroupe(ClassMAPTable[] a) throws Exception {
/*  166 */     for (int i = 0; i < a.length; i++) {
/*  167 */       a[i].insertToTableWithHisto("6");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void updateGroupe(ClassMAPTable[] a) throws Exception {
/*  177 */     for (int i = 0; i < a.length; i++) {
/*  178 */       a[i].insertToTableWithHisto("6");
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
/*      */   public static ClassMAPTable[] findInList(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  196 */     ClassMAPTable[] retour = null;
/*  197 */     if (liste.length == 0) {
/*  198 */       return null;
/*      */     }
/*  200 */     Vector<ClassMAPTable> temp = new Vector();
/*  201 */     for (int i = 0; i < liste.length; i++) {
/*  202 */       Object[] valeurListe = new Object[attributET.length];
/*  203 */       int nbMitovy = 0;
/*  204 */       for (int iAtr = 0; iAtr < attributET.length; ) {
/*  205 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  206 */         if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  207 */           nbMitovy++;
/*      */           
/*      */           iAtr++;
/*      */         } 
/*      */       } 
/*  212 */       if (nbMitovy == attributET.length) {
/*  213 */         temp.add(liste[i]);
/*      */       }
/*      */     } 
/*  216 */     retour = (ClassMAPTable[])Array.newInstance(((ClassMAPTable)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  217 */     temp.copyInto((Object[])retour);
/*  218 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] findAvecOrder(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  229 */     ClassMAPTable[] retour = null;
/*  230 */     if (liste == null || liste.length == 0) {
/*  231 */       return null;
/*      */     }
/*  233 */     Vector<ClassMAPTable> temp = new Vector();
/*  234 */     for (int i = 0; i < liste.length; i++) {
/*  235 */       Object[] valeurListe = new Object[attributET.length];
/*  236 */       int nbMitovy = 0;
/*  237 */       for (int iAtr = 0; iAtr < attributET.length; ) {
/*  238 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*      */         
/*  240 */         if (valeurListe[iAtr] != null && valET[iAtr] != null && valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  241 */           nbMitovy++;
/*      */           
/*      */           iAtr++;
/*      */         } 
/*      */       } 
/*  246 */       if (nbMitovy == attributET.length) {
/*  247 */         temp.add(liste[i]);
/*  248 */       } else if (temp.size() > 0) {
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  253 */     retour = (ClassMAPTable[])Array.newInstance(((ClassMAPTable)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  254 */     temp.copyInto((Object[])retour);
/*  255 */     return retour;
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
/*      */   public static ClassMAPTable findUnique(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  267 */     for (int i = 0; i < liste.length; i++) {
/*  268 */       Object[] valeurListe = new Object[attributET.length];
/*  269 */       int nbMitovy = 0;
/*  270 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  271 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  272 */         if (valeurListe[iAtr] != null)
/*  273 */           if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  274 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           }  
/*      */       } 
/*  279 */       if (nbMitovy == attributET.length) {
/*  280 */         return liste[i];
/*      */       }
/*      */     } 
/*  283 */     return null;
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
/*      */   public static ClassMAPTable findUnique(Vector<ClassMAPTable> liste, String[] attributET, String[] valET) throws Exception {
/*  295 */     for (int i = 0; i < liste.size(); i++) {
/*  296 */       Object[] valeurListe = new Object[attributET.length];
/*  297 */       int nbMitovy = 0;
/*  298 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  299 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste.elementAt(i), attributET[iAtr]);
/*  300 */         if (valeurListe[iAtr] != null)
/*  301 */           if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  302 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           }  
/*      */       } 
/*  307 */       if (nbMitovy == attributET.length) {
/*  308 */         return liste.elementAt(i);
/*      */       }
/*      */     } 
/*  311 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static HashMap<String, ClassMAPTable[]> toHash(ClassMAPTable[] lo, String attrCle) throws Exception {
/*  322 */     HashMap<String, ClassMAPTable[]> result = (HashMap)new HashMap<>();
/*  323 */     for (ClassMAPTable obj : lo) {
/*      */       
/*  325 */       String key = CGenUtil.getValeurInsert(obj, attrCle);
/*  326 */       result.putIfAbsent(key, new ClassMAPTable[0]);
/*  327 */       ClassMAPTable[] currentArray = result.get(key);
/*  328 */       ClassMAPTable[] newArray = new ClassMAPTable[currentArray.length + 1];
/*  329 */       System.arraycopy(currentArray, 0, newArray, 0, currentArray.length);
/*  330 */       newArray[currentArray.length] = obj;
/*  331 */       result.put(key, newArray);
/*      */     } 
/*  333 */     return result;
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
/*      */   public static ClassMAPTable[] fromExcel(String pathUrl, ClassMAPTable o) throws Exception {
/*  345 */     return XlsImport.toObjectFlexible(pathUrl, o);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void toExcel(String pathUrl, ClassMAPTable[] o) throws Exception {
/*  354 */     UtilExcel.fromObjectToExcelFlexible(pathUrl, o);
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
/*      */   public static double[] findAvecSommeOrder(ClassMAPTable[] liste, String[] attributET, String[] valET, String[] asommer) throws Exception {
/*  366 */     ClassMAPTable[] retour = null;
/*  367 */     if (liste == null || liste.length == 0) {
/*  368 */       return null;
/*      */     }
/*  370 */     Vector<ClassMAPTable> temp = new Vector();
/*  371 */     double[] valiny = new double[asommer.length];
/*  372 */     for (int i = 0; i < liste.length; i++) {
/*  373 */       Object[] valeurListe = new Object[attributET.length];
/*  374 */       int nbMitovy = 0;
/*  375 */       for (int iAtr = 0; iAtr < attributET.length; ) {
/*  376 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  377 */         if (valeurListe[iAtr] != null && valeurListe[iAtr].toString() != null && valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  378 */           nbMitovy++;
/*      */           
/*      */           iAtr++;
/*      */         } 
/*      */       } 
/*  383 */       if (nbMitovy == attributET.length) {
/*  384 */         for (int isom = 0; isom < asommer.length; isom++) {
/*  385 */           valiny[isom] = valiny[isom] + (new Double(CGenUtil.getValeurFieldByMethod(liste[i], asommer[isom]).toString())).doubleValue();
/*      */         }
/*  387 */         temp.add(liste[i]);
/*  388 */       } else if (temp.size() > 0) {
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  393 */     return valiny;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] find(Vector<ClassMAPTable> liste, String[] attributET, String[] valET) throws Exception {
/*  404 */     if (liste == null || liste.size() == 0) return null; 
/*  405 */     Vector temp = new Vector();
/*  406 */     for (int i = 0; i < liste.size(); i++) {
/*  407 */       Object[] valeurListe = new Object[attributET.length];
/*  408 */       int nbMitovy = 0;
/*  409 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  410 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste.elementAt(i), attributET[iAtr]);
/*  411 */         if (valeurListe[iAtr] != null)
/*  412 */           if (valeurListe[iAtr].toString().compareToIgnoreCase(valET[iAtr]) == 0) {
/*  413 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           }  
/*      */       } 
/*  418 */       if (nbMitovy == attributET.length) {
/*  419 */         temp.add(liste.elementAt(i));
/*      */       }
/*      */     } 
/*  422 */     ClassMAPTable[] retour = (ClassMAPTable[])Array.newInstance(liste.elementAt(0).getClass().newInstance().getClass(), temp.size());
/*  423 */     temp.copyInto((Object[])retour);
/*  424 */     return retour;
/*      */   }
/*      */   public static ClassMAPTable findById(ClassMAPTable[] liste, String id) throws Exception {
/*  427 */     if (liste == null || liste.length == 0) return null; 
/*  428 */     String[] colEt = { liste[0].getAttributIDName() };
/*  429 */     String[] valEt = { id };
/*  430 */     ClassMAPTable[] retour = find(liste, colEt, valEt);
/*  431 */     if (retour == null) return null; 
/*  432 */     return retour[0];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] find(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  443 */     if (liste == null || liste.length == 0) return null; 
/*  444 */     Vector<ClassMAPTable> temp = new Vector();
/*  445 */     for (int i = 0; i < liste.length; i++) {
/*  446 */       Object[] valeurListe = new Object[attributET.length];
/*  447 */       int nbMitovy = 0;
/*  448 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  449 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  450 */         if (valeurListe[iAtr] != null)
/*  451 */           if (valeurListe[iAtr] instanceof Number) {
/*  452 */             double valgauche = ((Number)valeurListe[iAtr]).doubleValue();
/*  453 */             double valDroite = Utilitaire.string_to_double(valET[iAtr]);
/*  454 */             if (valgauche == valDroite) nbMitovy++;
/*      */           
/*  456 */           } else if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  457 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           }  
/*      */       } 
/*  462 */       if (nbMitovy == attributET.length) {
/*  463 */         temp.add(liste[i]);
/*      */       }
/*      */     } 
/*  466 */     if (temp.size() == 0) return null; 
/*  467 */     ClassMAPTable[] retour = (ClassMAPTable[])Array.newInstance(((ClassMAPTable)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  468 */     temp.copyInto((Object[])retour);
/*  469 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable[] find(ClassMAPTable[] liste, String[] attributET, String[] valET, String[] colInt, String[] valInt) throws Exception {
/*  480 */     if (liste == null || liste.length == 0) return null;
/*      */     
/*  482 */     Vector<ClassMAPTable> temp = new Vector();
/*  483 */     for (int i = 0; i < liste.length; i++) {
/*  484 */       int nbMitovy = 0;
/*  485 */       if (attributET != null) {
/*  486 */         Object[] valeurListe = new Object[attributET.length];
/*      */         
/*  488 */         for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  489 */           valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  490 */           if (valeurListe[iAtr] == null) {
/*      */             
/*  492 */             if (valET[iAtr] == null) nbMitovy++;
/*      */           
/*  494 */           } else if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  495 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  502 */       int nbMitovyInterv = 0;
/*  503 */       if (valInt != null) {
/*      */         
/*  505 */         Object[] valeurInterv = new Object[colInt.length];
/*  506 */         for (int j = 0; j < colInt.length; j++) {
/*      */           
/*  508 */           valeurInterv[j] = CGenUtil.getValeurFieldByMethod(liste[i], colInt[j]);
/*  509 */           if (valeurInterv[j] != null) {
/*  510 */             if (valeurInterv[j] instanceof Number)
/*      */             {
/*  512 */               if (((Number)valeurInterv[j]).doubleValue() >= Utilitaire.stringToDouble(valInt[2 * j]) && ((Number)valeurInterv[j]).doubleValue() <= Utilitaire.stringToDouble(valInt[2 * j + 1])) { nbMitovyInterv++; }
/*      */               else
/*      */               { break; }
/*  515 */                }  if (valeurInterv[j] instanceof Date)
/*      */             {
/*  517 */               if (Utilitaire.compareDaty((Date)valeurInterv[j], Utilitaire.stringDate(valInt[2 * j])) >= 0 && Utilitaire.compareDaty((Date)valeurInterv[j], Utilitaire.stringDate(valInt[2 * j + 1])) <= 0) { nbMitovyInterv++; }
/*      */               else { break; }
/*      */                } 
/*      */           } 
/*      */         } 
/*  522 */       }  if ((attributET == null || nbMitovy == attributET.length) && (colInt == null || nbMitovyInterv == colInt.length)) {
/*  523 */         temp.add(liste[i]);
/*      */       }
/*      */     } 
/*  526 */     ClassMAPTable[] retour = (ClassMAPTable[])Array.newInstance(((ClassMAPTable)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  527 */     temp.copyInto((Object[])retour);
/*  528 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ResultatGroupe[] findGroupe(ClassMAPTable[] e, int numColGroupe, int numColSomme) {
/*  538 */     ResultatGroupe[] rg = null;
/*  539 */     Vector<ResultatGroupe> rTemp = new Vector();
/*  540 */     if (e.length > 0) {
/*      */       
/*  542 */       Object o = e[0].getValeur(numColSomme);
/*  543 */       Double montD = (Double)o;
/*  544 */       double mont = montD.doubleValue();
/*  545 */       rTemp.add(new ResultatGroupe((String)e[0].getValeur(numColGroupe), mont, 1.0D));
/*      */     } 
/*  547 */     for (int i = 1; i < e.length; i++) {
/*  548 */       ResultatGroupe et = (ResultatGroupe)Utilitaire.extraire(rTemp, 0, (String)e[i].getValeur(numColGroupe));
/*  549 */       if (et == null) {
/*  550 */         Object o = e[i].getValeur(numColSomme);
/*  551 */         Double montD = (Double)o;
/*  552 */         double mont = montD.doubleValue();
/*  553 */         rTemp.add(new ResultatGroupe((String)e[i].getValeur(numColGroupe), mont, 1.0D));
/*      */       } else {
/*  555 */         Object o = e[i].getValeur(numColSomme);
/*  556 */         Double montD = (Double)o;
/*  557 */         double mont = montD.doubleValue();
/*  558 */         et.setSomme(et.getSomme() + mont);
/*  559 */         et.setNombre(et.getNombre() + 1.0D);
/*      */       } 
/*      */     } 
/*  562 */     rg = new ResultatGroupe[rTemp.size()];
/*  563 */     rTemp.copyInto((Object[])rg);
/*  564 */     return rg;
/*      */   }
/*      */   
/*      */   public static ClassEtat[] findObjet(ClassEtat[] liste, String[] attributET, String[] valET) throws Exception {
/*  568 */     ClassEtat[] retour = null;
/*  569 */     if (liste.length == 0) {
/*  570 */       return null;
/*      */     }
/*  572 */     Vector<ClassEtat> temp = new Vector();
/*  573 */     for (int i = 0; i < liste.length; i++) {
/*  574 */       Object[] valeurListe = new Object[attributET.length];
/*  575 */       int nbMitovy = 0;
/*  576 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  577 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*      */         
/*  579 */         if (valeurListe[iAtr] != null && valeurListe[iAtr].toString().compareToIgnoreCase(valET[iAtr]) == 0) {
/*  580 */           nbMitovy++;
/*      */         }
/*      */       } 
/*  583 */       if (nbMitovy == attributET.length) {
/*  584 */         temp.add(liste[i]);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  589 */     retour = (ClassEtat[])Array.newInstance(((ClassEtat)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  590 */     temp.copyInto((Object[])retour);
/*  591 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean testDedansIgnoreCase(ClassMAPTable[] e, int[] numColGroupe, int[] numColSomme) {
/*  601 */     return true;
/*      */   }
/*      */   public static boolean estDedans(ClassMAPTable[] e, String[] nomChamps, String[] val) throws Exception {
/*  604 */     if (nomChamps.length != val.length) throw new Exception("Longeur de champs et valeurs doivent etre egal"); 
/*  605 */     int equal = 0;
/*      */     
/*  607 */     for (int i = 0; i < e.length; i++) {
/*  608 */       ClassMAPTable cm = e[i];
/*      */       
/*  610 */       for (int j = 0; j < nomChamps.length; j++) {
/*  611 */         String nomChamp = nomChamps[j];
/*  612 */         String valChamp = val[j];
/*      */         
/*  614 */         String valy = (String)CGenUtil.getValeurFieldByMethod(cm, nomChamp);
/*  615 */         System.out.println("invoked :" + valy);
/*  616 */         System.out.println("vallll " + valChamp);
/*  617 */         if (valy.compareToIgnoreCase(valChamp) == 0) {
/*  618 */           equal++;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  623 */     if (equal == nomChamps.length) {
/*  624 */       return true;
/*      */     }
/*  626 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static RgMultiple[] findGroupeMultiple(ClassMAPTable[] e, int[] numColGroupe, int[] numColSomme) {
/*  637 */     RgMultiple[] rg = null;
/*  638 */     Vector<RgMultiple> rTemp = new Vector();
/*      */     try {
/*  640 */       if (e.length > 0) {
/*      */         
/*  642 */         double[] montD = new double[numColSomme.length];
/*  643 */         for (int j = 0; j < numColSomme.length; j++) {
/*  644 */           Object o = e[0].getValeur(numColSomme[j]);
/*  645 */           Double temp = (Double)o;
/*  646 */           montD[j] = temp.doubleValue();
/*      */         } 
/*  648 */         String[] colListe = new String[numColGroupe.length];
/*  649 */         for (int k = 0; k < numColGroupe.length; k++) {
/*  650 */           colListe[k] = (String)e[0].getValeur(numColGroupe[k]);
/*      */         }
/*  652 */         rTemp.add(new RgMultiple(colListe, montD, 1));
/*      */       } 
/*  654 */       for (int i = 1; i < e.length; i++) {
/*  655 */         String[] colVal = new String[numColGroupe.length];
/*  656 */         for (int k = 0; k < numColGroupe.length; k++) {
/*  657 */           colVal[k] = (String)e[i].getValeur(numColGroupe[k]);
/*      */         }
/*  659 */         RgMultiple et = (RgMultiple)Utilitaire.extraireMultiple(rTemp, 0, numColGroupe, colVal);
/*  660 */         if (et == null) {
/*  661 */           double[] montD = new double[numColSomme.length];
/*  662 */           for (int ik = 0; ik < numColSomme.length; ik++) {
/*  663 */             Object o = e[i].getValeur(numColSomme[ik]);
/*  664 */             Double temp = (Double)o;
/*  665 */             montD[ik] = temp.doubleValue();
/*      */           } 
/*  667 */           String[] colListe = new String[numColGroupe.length];
/*  668 */           for (int ij = 0; ij < numColGroupe.length; ij++) {
/*  669 */             colListe[ij] = (String)e[i].getValeur(numColGroupe[ij]);
/*      */           }
/*  671 */           rTemp.add(new RgMultiple(colListe, montD, 1));
/*      */         } else {
/*  673 */           double[] montD = new double[numColSomme.length];
/*  674 */           for (int ik = 0; ik < numColSomme.length; ik++) {
/*  675 */             Object o = e[i].getValeur(numColSomme[ik]);
/*  676 */             Double temp = (Double)o;
/*  677 */             montD[ik] = temp.doubleValue() + et.getSommeGroupe()[ik];
/*      */           } 
/*  679 */           et.setSommeGroupe(montD);
/*  680 */           et.setNombre(et.getNombre() + 1);
/*      */         } 
/*      */       } 
/*  683 */       rg = new RgMultiple[rTemp.size()];
/*  684 */       rTemp.copyInto((Object[])rg);
/*  685 */       return rg;
/*  686 */     } catch (Exception ex) {
/*  687 */       ex.printStackTrace();
/*  688 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double calculSommeDouble(ClassMAPTable[] c, int indice) {
/*  698 */     double somme = 0.0D;
/*      */     
/*      */     try {
/*  701 */       for (int i = 0; i < c.length; i++) {
/*  702 */         Object o = c[i].getValeur(indice);
/*  703 */         somme += ((Number)o).doubleValue();
/*      */       } 
/*  705 */       double f = somme;
/*  706 */       return f;
/*  707 */     } catch (Exception ex) {
/*  708 */       ex.printStackTrace();
/*  709 */       double f1 = 0.0D;
/*  710 */       return f1;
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
/*      */   public static double calculSommeDouble(ClassMAPTable[] c, String nomCol) {
/*  722 */     double somme = 0.0D;
/*      */     
/*      */     try {
/*  725 */       for (int i = 0; i < c.length; i++) {
/*      */         
/*  727 */         Object o = CGenUtil.getValeurFieldByMethod(c[i], nomCol);
/*  728 */         if (o instanceof Integer) {
/*  729 */           somme += ((Integer)o).doubleValue();
/*      */         } else {
/*  731 */           somme += Double.parseDouble(String.valueOf(o));
/*      */         } 
/*      */       } 
/*  734 */       return Math.round(somme * 100.0D) / 100.0D;
/*      */     
/*      */     }
/*  737 */     catch (Exception ex) {
/*      */       
/*  739 */       ex.printStackTrace();
/*  740 */       return 0.0D;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static double calculSommeDouble(ClassMAPTable[] c, String nomCol, int indInf, int indFinal) {
/*  746 */     double somme = 0.0D;
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  751 */       if (indFinal >= c.length) indFinal = c.length - 1; 
/*  752 */       for (int i = indInf; i <= indFinal; i++) {
/*      */         
/*  754 */         Object o = CGenUtil.getValeurFieldByMethod(c[i], nomCol);
/*  755 */         somme += ((Number)o).doubleValue();
/*      */       } 
/*  757 */       double f = somme;
/*  758 */       return f;
/*      */     }
/*  760 */     catch (Exception ex) {
/*      */       
/*  762 */       ex.printStackTrace();
/*  763 */       double f1 = 0.0D;
/*  764 */       return f1;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static double calculSommeDoubleSi(ClassMAPTable[] c, String nomCol, String nomColSi, Object valeurSi) throws Exception {
/*  770 */     double somme = 0.0D;
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  775 */       for (int i = 0; i < c.length; i++) {
/*      */         
/*  777 */         Object objSi = CGenUtil.getValeurFieldByMethod(c[i], nomColSi);
/*  778 */         if (objSi != null && objSi.equals(valeurSi)) {
/*  779 */           Object o = CGenUtil.getValeurFieldByMethod(c[i], nomCol);
/*  780 */           somme += ((Number)o).doubleValue();
/*      */         } 
/*      */       } 
/*  783 */       double f = somme;
/*  784 */       return f;
/*      */     }
/*  786 */     catch (Exception ex) {
/*      */       
/*  788 */       ex.printStackTrace();
/*  789 */       double f1 = 0.0D;
/*  790 */       return f1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[] calculSommeDouble(ClassMAPTable[] c, String[] indice) {
/*  800 */     double[] somme = new double[indice.length];
/*      */     try {
/*  802 */       for (int i = 0; i < c.length; i++) {
/*  803 */         for (int j = 0; j < indice.length; j++) {
/*      */           
/*  805 */           Object o = CGenUtil.getValeurFieldByMethod(c[i], indice[j]);
/*  806 */           somme[j] = somme[j] + ((Number)o).doubleValue();
/*      */         } 
/*      */       } 
/*  809 */       return somme;
/*  810 */     } catch (Exception ex) {
/*  811 */       ex.printStackTrace();
/*  812 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static ClassMAPTable[] trier(ClassMAPTable[] liste, String[] nomCol, String[] colOrdre) throws Exception {
/*  817 */     if (liste.length == 0) return null; 
/*  818 */     if (nomCol.length != colOrdre.length) throw new Exception("Taille de colonne de tri et de valeur differente"); 
/*  819 */     for (int k = 0; k < liste.length - 1; k++) {
/*  820 */       for (int i = 0; i < liste.length - 1; i++) {
/*      */         
/*  822 */         for (int iCol = 0; iCol < nomCol.length; iCol++) {
/*      */           
/*  824 */           int reponse = liste[i].compareTo(liste[i + 1], nomCol[iCol]);
/*  825 */           if (reponse != 0) {
/*      */ 
/*      */ 
/*      */             
/*  829 */             if (reponse > 0 && (colOrdre[iCol] == null || colOrdre[iCol].compareToIgnoreCase("") == 0 || colOrdre[iCol].compareToIgnoreCase("ASC") == 0)) {
/*      */               
/*  831 */               ClassMAPTable temp = liste[i];
/*  832 */               liste[i] = liste[i + 1];
/*  833 */               liste[i + 1] = temp;
/*      */             } 
/*  835 */             if (reponse < 0 && colOrdre[iCol].compareToIgnoreCase("DESC") == 0) {
/*      */               
/*  837 */               ClassMAPTable temp = liste[i];
/*  838 */               liste[i] = liste[i + 1];
/*  839 */               liste[i + 1] = temp;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*  844 */     }  return liste;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String calculSommeDoubleFormatte(ClassMAPTable[] c, int indice) {
/*  853 */     return Utilitaire.formaterAr(calculSommeDouble(c, indice));
/*      */   }
/*      */   
/*      */   public Map<String, Double> getValeurParColonne(ClassMAPTable[] liste, String nomCol, String nomColval) throws Exception {
/*  857 */     Map<String, Double> retour = new LinkedHashMap<>();
/*  858 */     for (ClassMAPTable c : liste) {
/*      */       
/*  860 */       String cle = (String)CGenUtil.getValeurFieldByMethod(c, nomCol);
/*  861 */       Double val = (Double)CGenUtil.getValeurFieldByMethod(c, nomColval);
/*  862 */       retour.put(cle, val);
/*      */     } 
/*  864 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float calculSomme(ClassMAPTable[] c, int indice) {
/*  873 */     float somme = 0.0F;
/*      */     
/*      */     try {
/*  876 */       for (int i = 0; i < c.length; i++) {
/*  877 */         Double d = new Double((String)c[i].getValeur(indice));
/*  878 */         somme = (float)(somme + d.doubleValue());
/*      */       } 
/*      */ 
/*      */       
/*  882 */       float f = somme;
/*  883 */       return f;
/*  884 */     } catch (Exception ex) {
/*  885 */       ex.printStackTrace();
/*      */       
/*  887 */       return 0.0F;
/*      */     } 
/*      */   }
/*      */   public static Object[] findCast(List liste, String[] attributET, String[] valET) throws Exception {
/*  891 */     ClassMAPTable[] listeTab = new ClassMAPTable[liste.size()];
/*  892 */     liste.toArray((Object[])listeTab);
/*  893 */     return findCast(listeTab, attributET, valET);
/*      */   }
/*      */   
/*      */   public static Object[] findCast(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  897 */     Vector<ClassMAPTable> temp = new Vector();
/*  898 */     for (int i = 0; i < liste.length; i++) {
/*  899 */       Object[] valeurListe = new Object[attributET.length];
/*  900 */       int nbMitovy = 0;
/*  901 */       for (int iAtr = 0; iAtr < attributET.length; ) {
/*  902 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  903 */         if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  904 */           nbMitovy++;
/*      */           
/*      */           iAtr++;
/*      */         } 
/*      */       } 
/*  909 */       if (nbMitovy == attributET.length) {
/*  910 */         temp.add(liste[i]);
/*      */       }
/*      */     } 
/*  913 */     Object[] retour = (Object[])Array.newInstance(((ClassMAPTable)liste[0].getClass().newInstance()).getClass(), temp.size());
/*  914 */     temp.copyInto(retour);
/*  915 */     return retour;
/*      */   }
/*      */   
/*      */   public static ClassMere fusionner(ClassMere cible, ClassMere[] hoFusion) throws Exception {
/*      */     try {
/*  920 */       List<ClassFille> filles = new ArrayList<>();
/*  921 */       filles.addAll(Arrays.asList(cible.getFille()));
/*  922 */       for (int i = 0; i < hoFusion.length; i++) {
/*  923 */         for (int j = 0; j < (hoFusion[i].getFille()).length; j++) {
/*  924 */           filles.add(hoFusion[i].getFille()[j]);
/*      */         }
/*      */       } 
/*      */       
/*  928 */       cible.setFille(filles.<ClassFille>toArray(new ClassFille[0]));
/*      */     }
/*  930 */     catch (Exception e) {
/*  931 */       e.printStackTrace();
/*      */     } 
/*  933 */     return cible;
/*      */   }
/*      */ 
/*      */   
/*      */   public static ClassMere[] fusionnerMultiple(ClassMere[] object, String attr) throws Exception {
/*      */     try {
/*  939 */       object = (ClassMere[])trier((ClassMAPTable[])object, new String[] { attr }, new String[] { "ASC" });
/*  940 */       List<ClassMere> meres = new ArrayList<>();
/*  941 */       meres.add(object[0]);
/*  942 */       int indice = 0;
/*  943 */       for (int i = 1; i < object.length; i++) {
/*      */         
/*  945 */         String last = object[i - 1].getClass().getDeclaredMethod("get" + Utilitaire.convertDebutMajuscule(attr), new Class[0]).invoke(object[i - 1], new Object[0]).toString();
/*  946 */         String temp = object[i].getClass().getDeclaredMethod("get" + Utilitaire.convertDebutMajuscule(attr), new Class[0]).invoke(object[i], new Object[0]).toString();
/*  947 */         if (temp.equalsIgnoreCase(last)) {
/*      */           
/*  949 */           ClassMere[] t = new ClassMere[1];
/*  950 */           t[0] = object[i];
/*  951 */           ClassMere classMere = fusionner(meres.get(indice), t);
/*      */         }
/*      */         else {
/*      */           
/*  955 */           meres.add(object[i]);
/*  956 */           indice++;
/*      */         } 
/*      */       } 
/*  959 */       return meres.<ClassMere>toArray(new ClassMere[0]);
/*      */     }
/*  961 */     catch (Exception e) {
/*  962 */       e.printStackTrace();
/*  963 */       throw new Exception("Erreur lors du fusion multiple : " + e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static ClassMere[] scinder(ClassMere[] object) throws Exception {
/*      */     try {
/*  970 */       List<ClassMere> meres = new ArrayList<>();
/*  971 */       for (int i = 0; i < object.length; i++) {
/*  972 */         ClassFille[] tempfille = object[i].getFille();
/*  973 */         for (int j = 0; j < tempfille.length; j++) {
/*  974 */           ClassMere me = (ClassMere)Class.forName(object[i].getClass().getName()).newInstance();
/*  975 */           ClassFille[] tf = new ClassFille[1];
/*  976 */           tf[0] = tempfille[j];
/*  977 */           me.setFille(tf);
/*  978 */           meres.add(me);
/*      */         } 
/*      */       } 
/*  981 */       return meres.<ClassMere>toArray(new ClassMere[0]);
/*      */     }
/*  983 */     catch (Exception e) {
/*  984 */       e.printStackTrace();
/*  985 */       throw new Exception("Erreur lors du scindage : " + e.getMessage());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean testExiste(ClassMAPTable[] liste, String[] attributET, String[] valET) throws Exception {
/*  991 */     for (int i = 0; i < liste.length; i++) {
/*  992 */       Object[] valeurListe = new Object[attributET.length];
/*  993 */       int nbMitovy = 0;
/*  994 */       for (int iAtr = 0; iAtr < attributET.length; iAtr++) {
/*  995 */         valeurListe[iAtr] = CGenUtil.getValeurFieldByMethod(liste[i], attributET[iAtr]);
/*  996 */         if (valeurListe[iAtr] != null)
/*  997 */           if (valeurListe[iAtr].toString().compareTo(valET[iAtr]) == 0) {
/*  998 */             nbMitovy++;
/*      */           } else {
/*      */             break;
/*      */           }  
/*      */       } 
/* 1003 */       if (nbMitovy == attributET.length) {
/* 1004 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1008 */     return false;
/*      */   }
/*      */   public static ClassMAPTable getById(ClassMAPTable[] liste, String id) throws Exception {
/* 1011 */     if (liste == null || liste.length == 0) return null; 
/* 1012 */     String[] col = { liste[0].getTuppleID() };
/* 1013 */     String[] val = { id };
/* 1014 */     ClassMAPTable[] retour = find(liste, col, val);
/* 1015 */     if (retour != null) return retour[0]; 
/* 1016 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] grouperDistinctString(ClassMAPTable[] liste, String nomAttr) throws Exception {
/* 1024 */     ArrayList<String> listeValiny = new ArrayList<>();
/* 1025 */     for (ClassMAPTable iter : liste)
/*      */     {
/* 1027 */       listeValiny.add((String)CGenUtil.getValeurFieldByMethod(iter, nomAttr));
/*      */     }
/* 1029 */     listeValiny = (ArrayList<String>)listeValiny.stream().distinct().collect(Collectors.toList());
/* 1030 */     return listeValiny.<String>toArray(new String[listeValiny.size()]);
/*      */   }
/*      */ 
/*      */   
/*      */   public static int updateBatch(ClassMAPTable[] liste, Connection c) throws Exception {
/* 1035 */     Statement cmd = null;
/*      */     
/*      */     try {
/* 1038 */       cmd = c.createStatement();
/* 1039 */       for (ClassMAPTable obj : liste) {
/*      */         
/* 1041 */         String req = obj.getComandeUpdate(c);
/* 1042 */         cmd.addBatch(req);
/* 1043 */         String recSync = obj.genererHistoSync("UPDATE", req);
/* 1044 */         if (recSync != null && recSync.compareToIgnoreCase("") != 0) cmd.addBatch(recSync); 
/*      */       } 
/* 1046 */       return (cmd.executeBatch()).length;
/*      */     }
/* 1048 */     catch (Exception e) {
/*      */       
/* 1050 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/* 1054 */       if (cmd != null) cmd.close();
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int insertBatch(ClassMAPTable[] liste, Connection c) throws Exception {
/* 1060 */     Statement cmd = null;
/*      */     
/*      */     try {
/* 1063 */       cmd = c.createStatement();
/* 1064 */       for (ClassMAPTable obj : liste) {
/*      */         
/* 1066 */         obj.construirePK(c);
/* 1067 */         String req = obj.getComandeInsert(c);
/* 1068 */         cmd.addBatch(req);
/* 1069 */         String recSync = obj.genererHistoSync("INSERT", req);
/* 1070 */         if (recSync != null && recSync.compareToIgnoreCase("") != 0) cmd.addBatch(recSync); 
/*      */       } 
/* 1072 */       return (cmd.executeBatch()).length;
/*      */     }
/* 1074 */     catch (Exception e) {
/*      */       
/* 1076 */       throw e;
/*      */     }
/*      */     finally {
/*      */       
/* 1080 */       if (cmd != null) cmd.close(); 
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\AdminGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */