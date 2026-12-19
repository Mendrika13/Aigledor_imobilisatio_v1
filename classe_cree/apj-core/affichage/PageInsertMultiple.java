/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.Champ;
/*     */ import bean.ClassFille;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import constante.ConstanteAffichage;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import user.UserEJB;
/*     */ import utilitaire.UtilDB;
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
/*     */ public class PageInsertMultiple
/*     */   extends Page
/*     */ {
/*     */   Formulaire formufle;
/*  55 */   private int nombreLigne = 0;
/*     */   private ClassMAPTable fille;
/*     */   private String[] tabIndice;
/*     */   private ClassMAPTable critere;
/*  59 */   private int tailleFille = 0;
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
/*     */   public PageInsertMultiple(ClassMAPTable bse, ClassMAPTable fle, HttpServletRequest req, int nbLine, UserEJB u) throws Exception {
/*  73 */     if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("update")) {
/*     */       
/*  75 */       setCritere(bse);
/*  76 */       setReq(req);
/*  77 */       setUtilisateur(u);
/*  78 */       makeCritere();
/*  79 */       getData();
/*  80 */       setFille(fle);
/*  81 */       makeCritereFle();
/*  82 */       getDataFle();
/*  83 */       setTailleFille((getDataFille()).length);
/*  84 */       setNombreLigne(getTailleFille() + 10);
/*  85 */       makeFormulaireUpt();
/*     */ 
/*     */ 
/*     */       
/*  89 */       this.formufle.setDataFille(getDataFille());
/*  90 */       this.formufle.setEstFille(true);
/*     */     }
/*  92 */     else if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("dupliquer")) {
/*     */       
/*  94 */       setCritere(bse);
/*  95 */       setReq(req);
/*  96 */       setUtilisateur(u);
/*  97 */       makeCritere();
/*  98 */       getData();
/*  99 */       getBase().setTuppleId(null);
/* 100 */       setFille(fle);
/* 101 */       makeCritereFle();
/* 102 */       getDataFle();
/* 103 */       for (ClassMAPTable c : getDataFille()) {
/*     */         
/* 105 */         c.setTuppleId(null);
/* 106 */         if (c instanceof ClassFille) {
/* 107 */           c.setValChamp(((ClassFille)c).getLiaisonMere(), null);
/*     */         }
/*     */       } 
/* 110 */       setTailleFille((getDataFille()).length);
/* 111 */       setNombreLigne(getTailleFille() + 10);
/* 112 */       makeFormulaireUpt();
/* 113 */       if (getFormu().getChamp(getBase().getAttributIDName()) != null) {
/* 114 */         getFormu().getChamp(getBase().getAttributIDName()).setDefaut(null);
/* 115 */         getFormu().getChamp(getBase().getAttributIDName()).setValeur(null);
/*     */       } 
/* 117 */       this.formufle.setDataFille(getDataFille());
/* 118 */       this.formufle.setCheckAuto(true, getTailleFille());
/* 119 */       this.formufle.setEstFille(true);
/*     */     } else {
/*     */       
/* 122 */       setBase(bse);
/* 123 */       setFille(fle);
/* 124 */       setReq(req);
/* 125 */       setUtilisateur(u);
/* 126 */       setNombreLigne(nbLine);
/* 127 */       makeFormulaire();
/* 128 */       this.formufle.setEstFille(true);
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
/*     */   public PageInsertMultiple(ClassMAPTable bse, ClassMAPTable fle, HttpServletRequest req, int nbLine) throws Exception {
/* 142 */     setBase(bse);
/* 143 */     setFille(fle);
/* 144 */     setReq(req);
/* 145 */     setNombreLigne(nbLine);
/*     */   }
/*     */   
/*     */   public PageInsertMultiple(ClassMAPTable bse, ClassMAPTable fle, HttpServletRequest req, int nbLine, String[] tabIndice) throws Exception {
/* 149 */     setBase(bse);
/* 150 */     setFille(fle);
/* 151 */     setReq(req);
/* 152 */     setNombreLigne(nbLine);
/* 153 */     setTabIndice(tabIndice);
/* 154 */     makeFormulaire();
/*     */   }
/*     */   
/*     */   public void preparerDataFormu() throws Exception {
/* 158 */     Connection c = null;
/*     */     try {
/* 160 */       c = (new UtilDB()).GetConn();
/* 161 */       this.formu.getAllData(c);
/* 162 */       this.formufle.getAllDataFille(c);
/* 163 */     } catch (Exception ex) {
/* 164 */       ex.printStackTrace();
/* 165 */       throw ex;
/*     */     } finally {
/* 167 */       if (c != null) {
/* 168 */         c.close();
/*     */       }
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
/*     */   public void makeFormulaire() throws Exception {
/* 182 */     this.formu = new Formulaire();
/* 183 */     this.formufle = new Formulaire();
/* 184 */     Champ[] tbse = null;
/* 185 */     Champ[] tfle = null;
/*     */     
/* 187 */     Champ[] champbse = ListeColonneTable.getFromListe(getBase(), null);
/* 188 */     Champ[] champfle = ListeColonneTable.getFromListe(getFille(), null);
/*     */     
/* 190 */     tbse = new Champ[champbse.length - 1];
/* 191 */     tfle = new Champ[champfle.length * getNombreLigne()];
/*     */     
/* 193 */     int nbElement = 0;
/* 194 */     for (int i = 0; i < tbse.length + 1; i++) {
/* 195 */       if (champbse[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) != 0) {
/* 196 */         if (champbse[i].getTypeJava().compareToIgnoreCase("double") == 0 || champbse[i].getTypeJava().compareToIgnoreCase("int") == 0 || champbse[i].getTypeJava().compareToIgnoreCase("float") == 0) {
/* 197 */           tbse[nbElement] = new ChampCalcul(champbse[i].getNomColonne());
/* 198 */         } else if (champbse[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 199 */           tbse[nbElement] = new ChampDate(champbse[i].getNomColonne());
/*     */         } else {
/* 201 */           tbse[nbElement] = new Champ(champbse[i].getNomColonne());
/* 202 */           tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 203 */           tbse[nbElement].setValeur("");
/*     */         } 
/* 205 */         tbse[nbElement].setAttribut(champbse[i].getNomClasse());
/* 206 */         nbElement++;
/*     */       } 
/*     */     } 
/* 209 */     this.formu.setListeChamp(tbse);
/* 210 */     this.formu.setObjet(getBase());
/*     */     
/* 212 */     int nbElementfle = 0;
/* 213 */     for (int ligne = 0; ligne < getNombreLigne(); ligne++) {
/* 214 */       for (int j = 0; j < champfle.length; j++) {
/*     */ 
/*     */         
/* 217 */         if (champfle[j].getTypeJava().compareToIgnoreCase("double") == 0 || champfle[j].getTypeJava().compareToIgnoreCase("int") == 0 || champfle[j].getTypeJava().compareToIgnoreCase("float") == 0) {
/* 218 */           tfle[nbElementfle] = new ChampCalcul(champfle[j].getNomColonne() + "_" + ligne);
/* 219 */         } else if (champfle[j].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 220 */           tfle[nbElementfle] = new ChampDate(champfle[j].getNomColonne() + "_" + ligne);
/* 221 */           tfle[nbElementfle].setTypeData(ConstanteAffichage.typeDaty);
/*     */         } else {
/* 223 */           tfle[nbElementfle] = new Champ(champfle[j].getNomColonne() + "_" + ligne);
/* 224 */           tfle[nbElementfle].setLibelle(champfle[j].getNomColonne() + "_" + ligne);
/* 225 */           tfle[nbElementfle].setValeur("");
/*     */         } 
/* 227 */         tfle[nbElementfle].setAttribut(champfle[j].getNomClasse());
/* 228 */         nbElementfle++;
/*     */       } 
/*     */     } 
/*     */     
/* 232 */     this.formufle.setListeChamp(tfle);
/* 233 */     this.formufle.setObjet(getFille());
/* 234 */     this.formufle.setNbLigne(getNombreLigne());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaireUpt() throws Exception {
/* 244 */     this.formu = new Formulaire();
/* 245 */     this.formufle = new Formulaire();
/* 246 */     Champ[] tbse = null;
/* 247 */     Champ[] tfle = null;
/*     */     
/* 249 */     Champ[] champbse = ListeColonneTable.getFromListe(getBase(), null);
/* 250 */     Champ[] champfle = ListeColonneTable.getFromListe(getFille(), null);
/*     */     
/* 252 */     tbse = new Champ[champbse.length - 1];
/* 253 */     tfle = new Champ[champfle.length * getNombreLigne()];
/*     */     
/* 255 */     int nbElement = 0;
/* 256 */     for (int i = 0; i < tbse.length + 1; i++) {
/* 257 */       tbse[nbElement] = new Champ(champbse[i].getNomColonne());
/* 258 */       tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 259 */       if (champbse[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) != 0) {
/* 260 */         if (estTypeNombre(champbse[i])) {
/* 261 */           tbse[nbElement] = new ChampCalcul(champbse[i].getNomColonne());
/* 262 */           tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 263 */           Number val = (Number)CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne());
/* 264 */           tbse[nbElement].setValeur(Utilitaire.doubleWithoutExponential((val == null) ? 0.0D : val.doubleValue()));
/* 265 */         } else if (champbse[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 266 */           Object ret = CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne());
/* 267 */           String valDate = null;
/* 268 */           if (ret != null) {
/* 269 */             valDate = ret.toString();
/*     */           }
/* 271 */           tbse[nbElement] = new ChampDate(champbse[i].getNomColonne(), "UPDATE");
/* 272 */           tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 273 */           tbse[nbElement].setValeur(valDate);
/*     */         } else {
/* 275 */           tbse[nbElement].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne())));
/*     */         } 
/* 277 */         tbse[nbElement].setAttribut(champbse[i].getNomClasse());
/* 278 */         nbElement++;
/*     */       } 
/*     */     } 
/* 281 */     Champ ctemp = new Champ(getBase().getAttributIDName());
/* 282 */     ctemp.setVisible(false);
/* 283 */     if (getReq() != null && getReq().getParameter("acte") != null && getReq().getParameter("acte").equalsIgnoreCase("dupliquer")) {
/* 284 */       ctemp.setDefaut(null);
/* 285 */       ctemp.setValeur(null);
/*     */     } else {
/* 287 */       ctemp.setDefaut(getReq().getParameter(getBase().getAttributIDName()));
/*     */     } 
/* 289 */     List<Champ> temp = new ArrayList<>(Arrays.asList(tbse));
/* 290 */     temp.add(ctemp);
/* 291 */     this.formu.setListeChamp(temp.<Champ>toArray(new Champ[temp.size()]));
/* 292 */     this.formu.setObjet(this.critere);
/*     */     
/* 294 */     int nbElementfle = 0;
/*     */     
/* 296 */     for (int ligne = 0; ligne < getNombreLigne(); ligne++) {
/* 297 */       for (int j = 0; j < champfle.length; j++) {
/* 298 */         tfle[nbElementfle] = new Champ(champfle[j].getNomColonne() + "_" + ligne);
/* 299 */         tfle[nbElementfle].setLibelle(champfle[j].getNomColonne() + "_" + ligne);
/* 300 */         if (estTypeNombre(champfle[j])) {
/* 301 */           tfle[nbElementfle] = new ChampCalcul(champfle[j].getNomColonne() + "_" + ligne);
/* 302 */           if (ligne < getTailleFille()) {
/* 303 */             tfle[nbElementfle].setLibelle(champfle[j].getNomColonne() + "_" + ligne);
/* 304 */             Number val = (Number)CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne());
/* 305 */             tfle[nbElementfle].setValeur(Utilitaire.doubleWithoutExponential((val == null) ? 0.0D : val.doubleValue(), getBase().getNombreApresVirgule()));
/*     */           } 
/* 307 */         } else if (champfle[j].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 308 */           if (ligne < getTailleFille()) {
/* 309 */             Object ret = CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne());
/* 310 */             String valDate = null;
/* 311 */             if (ret != null) {
/* 312 */               valDate = ret.toString();
/*     */             }
/* 314 */             tfle[nbElementfle] = new ChampDate(champfle[j].getNomColonne() + "_" + ligne, "UPDATE");
/* 315 */             tfle[nbElementfle].setLibelle(champfle[j].getNomColonne());
/* 316 */             tfle[nbElementfle].setValeur(valDate);
/*     */           } else {
/* 318 */             tfle[nbElementfle] = new ChampDate(champfle[j].getNomColonne() + "_" + ligne);
/*     */           }
/*     */         
/* 321 */         } else if (ligne < getTailleFille()) {
/* 322 */           tfle[nbElementfle].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne())));
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 328 */         tfle[nbElementfle].setAttribut(champfle[j].getNomClasse());
/* 329 */         nbElementfle++;
/*     */       } 
/*     */     } 
/* 332 */     this.formufle.setListeChamp(tfle);
/* 333 */     this.formufle.setObjet(getFille());
/* 334 */     this.formufle.setNbLigne(getNombreLigne());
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
/*     */   private static boolean estTypeNombre(Champ c) {
/* 348 */     return (c.getTypeJava().compareToIgnoreCase("double") == 0 || c.getTypeJava().compareToIgnoreCase("int") == 0 || c.getTypeJava().compareToIgnoreCase("float") == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMAPTable getObjectAvecValeur() throws Exception {
/*     */     try {
/* 354 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/* 355 */       for (int i = 0; i < tempChamp.length; i++) {
/* 356 */         Field f = tempChamp[i];
/* 357 */         String valeur = getParamSansNull(f.getName());
/* 358 */         getBase().setMode("modif");
/* 359 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0 && f.getName().compareToIgnoreCase("liaisonMere") != 0 && f.getName().compareToIgnoreCase("liaisonFille") != 0)
/*     */         {
/*     */ 
/*     */           
/* 363 */           CGenUtil.setValChamp(getBase(), f, valeur);
/*     */         }
/* 365 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/* 366 */           CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */         }
/* 368 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 369 */           CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */         }
/* 371 */         if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 372 */           if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 373 */             CGenUtil.setValChamp(getBase(), f, new Integer(0));
/*     */           } else {
/* 375 */             CGenUtil.setValChamp(getBase(), f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */           } 
/*     */         }
/* 378 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 379 */           CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */         }
/*     */       } 
/* 382 */       return getBase();
/* 383 */     } catch (NumberFormatException n) {
/* 384 */       n.printStackTrace();
/* 385 */       throw new Exception("format de nombre invalide");
/* 386 */     } catch (Exception e) {
/* 387 */       e.printStackTrace();
/* 388 */       throw e;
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
/*     */   public ClassMAPTable[] getObjectFilleAvecValeurSansControle() throws Exception {
/* 437 */     int nombreLigne = getNombreLigne();
/* 438 */     String[] tIndice = getTabIndice();
/* 439 */     if (tIndice == null) return new ClassMAPTable[0]; 
/* 440 */     ClassMAPTable[] liste = new ClassMAPTable[tIndice.length];
/*     */     try {
/* 442 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getFille());
/* 443 */       int x = 0;
/* 444 */       ClassMAPTable ex = null;
/* 445 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/* 446 */         ex = (ClassMAPTable)Class.forName(getFille().getClassName()).newInstance();
/* 447 */         for (int indice = 0; indice < tIndice.length; indice++) {
/* 448 */           String ligne = "" + iLigne;
/* 449 */           if (ligne.equals(tIndice[indice])) {
/* 450 */             for (int k = 0; k < tempChamp.length; k++) {
/* 451 */               Field f = tempChamp[k];
/* 452 */               String nomChamp = f.getName() + "_" + iLigne;
/* 453 */               String valeur = getParamSansNull(nomChamp);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 458 */               if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0 && f.getName().compareToIgnoreCase("liaisonMere") != 0 && f.getName().compareToIgnoreCase("liaisonFille") != 0) {
/* 459 */                 CGenUtil.setValChamp(ex, f, valeur);
/*     */               }
/* 461 */               if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*     */               {
/* 463 */                 CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */               }
/* 465 */               if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 466 */                 CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */               }
/* 468 */               if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 469 */                 if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 470 */                   CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */                 } else {
/* 472 */                   CGenUtil.setValChamp(ex, f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */                 } 
/*     */               }
/* 475 */               if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 476 */                 CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */               }
/* 478 */               if (k == 0) x++; 
/*     */             } 
/* 480 */             liste[indice] = ex;
/*     */           } 
/*     */         } 
/*     */       } 
/* 484 */       Class<?> targetClass = (ex != null) ? ex.getClass() : getFille().getClass();
/* 485 */       int countOk = 0;
/* 486 */       for (int j = 0; j < tIndice.length; j++) {
/* 487 */         if (liste[j] != null) {
/* 488 */           countOk++;
/*     */         }
/*     */       } 
/* 491 */       ClassMAPTable[] ret = (ClassMAPTable[])Array.newInstance(targetClass, countOk);
/* 492 */       int idx = 0;
/* 493 */       for (int i = 0; i < tIndice.length; i++) {
/* 494 */         if (liste[i] != null) {
/* 495 */           ret[idx++] = liste[i];
/*     */         }
/*     */       } 
/* 498 */       return ret;
/* 499 */     } catch (NumberFormatException n) {
/* 500 */       n.printStackTrace();
/* 501 */       throw new Exception("format de nombre invalide");
/* 502 */     } catch (Exception e) {
/* 503 */       e.printStackTrace();
/* 504 */       throw e;
/*     */     } 
/*     */   }
/*     */   public ClassMAPTable[] getObjectFilleAvecValeur() throws Exception {
/* 508 */     int nombreLigne = getNombreLigne();
/* 509 */     String[] tIndice = getTabIndice();
/* 510 */     if (tIndice != null) {
/* 511 */       for (String sInd : tIndice) {
/* 512 */         int valInd = Utilitaire.stringToInt(sInd);
/* 513 */         if (valInd >= nombreLigne) {
/* 514 */           nombreLigne = valInd + 1;
/*     */         }
/*     */       } 
/*     */     }
/* 518 */     if (tIndice == null)
/* 519 */       throw new Exception("Vous devez cocher"); 
/* 520 */     ClassMAPTable[] liste = new ClassMAPTable[tIndice.length];
/*     */     try {
/* 522 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getFille());
/* 523 */       int x = 0;
/* 524 */       ClassMAPTable ex = null;
/* 525 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/* 526 */         ex = (ClassMAPTable)Class.forName(getFille().getClassName()).newInstance();
/* 527 */         for (int indice = 0; indice < tIndice.length; indice++) {
/* 528 */           String ligne = "" + iLigne;
/* 529 */           if (ligne.equals(tIndice[indice])) {
/* 530 */             for (int k = 0; k < tempChamp.length; k++) {
/* 531 */               Field f = tempChamp[k];
/* 532 */               String nomChamp = f.getName() + "_" + iLigne;
/* 533 */               String valeur = getParamSansNull(nomChamp);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 539 */               if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0 && f.getName().compareToIgnoreCase("liaisonMere") != 0 && f.getName().compareToIgnoreCase("liaisonFille") != 0) {
/* 540 */                 CGenUtil.setValChamp(ex, f, valeur);
/*     */               }
/* 542 */               if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*     */               {
/* 544 */                 CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */               }
/* 546 */               if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 547 */                 CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */               }
/* 549 */               if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 550 */                 if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 551 */                   CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */                 }
/*     */                 else {
/*     */                   
/* 555 */                   CGenUtil.setValChamp(ex, f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */                 } 
/*     */               }
/* 558 */               if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 559 */                 CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */               }
/* 561 */               if (k == 0) x++; 
/*     */             } 
/* 563 */             liste[indice] = ex;
/*     */           } 
/*     */         } 
/*     */       } 
/* 567 */       Class<?> targetClass = (ex != null) ? ex.getClass() : getFille().getClass();
/* 568 */       int countOk = 0;
/* 569 */       for (int j = 0; j < tIndice.length; j++) {
/* 570 */         if (liste[j] != null) {
/* 571 */           countOk++;
/*     */         }
/*     */       } 
/* 574 */       ClassMAPTable[] ret = (ClassMAPTable[])Array.newInstance(targetClass, countOk);
/* 575 */       int idx = 0;
/* 576 */       for (int i = 0; i < tIndice.length; i++) {
/* 577 */         if (liste[i] != null) {
/* 578 */           ret[idx++] = liste[i];
/*     */         }
/*     */       } 
/* 581 */       return ret;
/*     */     }
/* 583 */     catch (NumberFormatException n) {
/* 584 */       n.printStackTrace();
/* 585 */       throw new Exception("format de nombre invalide");
/* 586 */     } catch (Exception e) {
/*     */ 
/*     */       
/* 589 */       e.printStackTrace();
/* 590 */       throw e;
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
/*     */   public ClassMAPTable getObjectAvecValeur(HashMap<String, String> listeValeur) throws Exception {
/*     */     try {
/* 606 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/* 607 */       for (int i = 0; i < tempChamp.length; i++) {
/* 608 */         Field f = tempChamp[i];
/* 609 */         String valeur = getParamSansNull(f.getName(), listeValeur);
/* 610 */         getBase().setMode("insert");
/* 611 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 612 */           CGenUtil.setValChamp(getBase(), f, valeur);
/*     */         }
/* 614 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/* 615 */           CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */         }
/* 617 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 618 */           CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */         }
/* 620 */         if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 621 */           if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 622 */             CGenUtil.setValChamp(getBase(), f, new Integer(0));
/*     */           } else {
/* 624 */             CGenUtil.setValChamp(getBase(), f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */           } 
/*     */         }
/* 627 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 628 */           CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */         }
/*     */       } 
/* 631 */       return getBase();
/* 632 */     } catch (NumberFormatException n) {
/* 633 */       n.printStackTrace();
/* 634 */       throw new Exception("format de nombre invalide");
/* 635 */     } catch (Exception e) {
/* 636 */       e.printStackTrace();
/* 637 */       throw e;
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
/*     */   public ClassMAPTable getObjectFilleAvecValeur(HashMap<String, String> listeValeur) throws Exception {
/*     */     try {
/* 651 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getFille());
/* 652 */       ClassMAPTable ex = null;
/* 653 */       for (int i = 0; i < tempChamp.length; i++) {
/* 654 */         Field f = tempChamp[i];
/* 655 */         String valeur = getParamSansNull(f.getName(), listeValeur);
/* 656 */         getFille().setMode("modif");
/* 657 */         ex = (ClassMAPTable)Class.forName(getFille().getClassName()).newInstance();
/* 658 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0 && f.getName().compareToIgnoreCase("liaisonMere") != 0 && f.getName().compareToIgnoreCase("liaisonFille") != 0) {
/* 659 */           CGenUtil.setValChamp(ex, f, valeur);
/*     */         }
/* 661 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/* 662 */           CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */         }
/* 664 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 665 */           CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */         }
/* 667 */         if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 668 */           if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 669 */             CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */           } else {
/* 671 */             CGenUtil.setValChamp(ex, f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */           } 
/*     */         }
/* 674 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 675 */           CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */         }
/*     */       } 
/* 678 */       return getFille();
/* 679 */     } catch (NumberFormatException n) {
/* 680 */       n.printStackTrace();
/* 681 */       throw new Exception("format de nombre invalide");
/* 682 */     } catch (Exception e) {
/* 683 */       e.printStackTrace();
/* 684 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNombreLigne() {
/* 696 */     return this.nombreLigne;
/*     */   }
/*     */   
/*     */   public void setNombreLigne(int nombreLigne) {
/* 700 */     this.nombreLigne = nombreLigne;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getFille() {
/* 704 */     return this.fille;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFille(ClassMAPTable fille) {
/* 714 */     this.fille = fille;
/*     */   }
/*     */   
/*     */   public Formulaire getFormufle() {
/* 718 */     return this.formufle;
/*     */   }
/*     */   public void setDefautFille(ClassMAPTable[] fille) throws Exception {
/* 721 */     setNombreLigne(fille.length + 3);
/* 722 */     if (fille.length == 0)
/*     */       return; 
/* 724 */     if (fille.length < 10)
/* 725 */     { setNombreLigne(fille.length + 10); }
/*     */     
/* 727 */     else if (getNombreLigne() < fille.length) { setNombreLigne(fille.length + 3); }
/* 728 */      int nombreLigneExistante = getFormufle().getNbLigne();
/* 729 */     if (nombreLigneExistante < getNombreLigne()) {
/* 730 */       getFormufle().ajouterLignes(getNombreLigne() - nombreLigneExistante);
/*     */     }
/* 732 */     Champ[] listeChamp = ListeColonneTable.getFromListe(getFille(), (Connection)null);
/* 733 */     getFormufle().setCheckAuto(true, fille.length);
/* 734 */     for (int ligne = 0; ligne < fille.length; ligne++) {
/* 735 */       if (fille[ligne] != null) {
/* 736 */         for (Champ c : listeChamp) {
/*     */           try {
/* 738 */             if (c.getNomClasse().getName().compareToIgnoreCase(fille[ligne].getAttributIDName()) != 0) {
/* 739 */               if (c.getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 740 */                 String formattedDate = Utilitaire.formatterDaty(CGenUtil.getValeurInsert(fille[ligne], c.getNomClasse().getName()));
/* 741 */                 getFormufle().getChamp(c.getNomClasse().getName() + "_" + ligne).setDefaut(formattedDate);
/*     */               } 
/* 743 */               if (c.getTypeJava().compareToIgnoreCase("double") == 0) {
/* 744 */                 String formattedAr = Utilitaire.formaterAr(CGenUtil.getValeurInsert(fille[ligne], c.getNomClasse().getName()));
/* 745 */                 getFormufle().getChamp(c.getNomClasse().getName() + "_" + ligne).setDefaut(formattedAr);
/*     */               } else {
/* 747 */                 getFormufle().getChamp(c.getNomClasse().getName() + "_" + ligne).setDefaut(CGenUtil.getValeurInsert(fille[ligne], c.getNomClasse().getName()));
/*     */               } 
/*     */             } 
/* 750 */           } catch (Exception e) {
/* 751 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setFormufle(Formulaire formufle) {
/* 759 */     this.formufle = formufle;
/*     */   }
/*     */   
/*     */   public String[] getTabIndice() {
/* 763 */     return this.tabIndice;
/*     */   }
/*     */   
/*     */   public void setTabIndice(String[] tabIndice) {
/* 767 */     this.tabIndice = tabIndice;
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
/*     */   public PageInsertMultiple(ClassMAPTable fle, HttpServletRequest req, int nbLine, UserEJB u) throws Exception {
/* 779 */     setFille(fle);
/* 780 */     setReq(req);
/* 781 */     setUtilisateur(u);
/* 782 */     setNombreLigne(nbLine);
/* 783 */     makeFormulaireFille();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaireFille() throws Exception {
/* 794 */     this.formu = new Formulaire();
/* 795 */     this.formufle = new Formulaire();
/* 796 */     Champ[] tfle = null;
/*     */     
/* 798 */     Champ[] champfle = ListeColonneTable.getFromListe(getFille(), null);
/*     */     
/* 800 */     tfle = new Champ[champfle.length - 1];
/*     */     
/* 802 */     int nbElementfle = 0;
/* 803 */     for (int i = 0; i < tfle.length + 1; i++) {
/* 804 */       if (champfle[i].getNomColonne().compareToIgnoreCase(getFille().getAttributIDName()) != 0) {
/* 805 */         if (champfle[i].getTypeJava().compareToIgnoreCase("double") == 0 || champfle[i].getTypeJava().compareToIgnoreCase("int") == 0 || champfle[i].getTypeJava().compareToIgnoreCase("float") == 0) {
/* 806 */           tfle[nbElementfle] = new ChampCalcul(champfle[i].getNomColonne());
/* 807 */         } else if (champfle[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 808 */           tfle[nbElementfle] = new ChampDate(champfle[i].getNomColonne());
/*     */         } else {
/* 810 */           tfle[nbElementfle] = new Champ(champfle[i].getNomColonne());
/* 811 */           tfle[nbElementfle].setLibelle(champfle[i].getNomColonne());
/* 812 */           tfle[nbElementfle].setValeur("");
/*     */         } 
/* 814 */         nbElementfle++;
/*     */       } 
/*     */     } 
/* 817 */     this.formufle.setListeChamp(tfle);
/* 818 */     this.formufle.setNbLigne(getNombreLigne());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataFormuFille() throws Exception {
/* 826 */     Connection c = null;
/*     */     try {
/* 828 */       c = (new UtilDB()).GetConn();
/* 829 */       this.formufle.getAllData(c);
/* 830 */     } catch (Exception ex) {
/* 831 */       ex.printStackTrace();
/* 832 */       throw ex;
/*     */     } finally {
/* 834 */       if (c != null) {
/* 835 */         c.close();
/*     */       }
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
/*     */   public PageInsertMultiple(ClassMAPTable fle, HttpServletRequest req, int nbLine, String[] tabIndice) throws Exception {
/* 849 */     setFille(fle);
/* 850 */     setReq(req);
/* 851 */     setNombreLigne(nbLine);
/* 852 */     setTabIndice(tabIndice);
/*     */   }
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 856 */     return this.critere;
/*     */   }
/*     */   public void setCritere(ClassMAPTable critere) {
/* 859 */     this.critere = critere;
/*     */   }
/*     */   public int getTailleFille() {
/* 862 */     return this.tailleFille;
/*     */   }
/*     */   public void setTailleFille(int tailleFille) {
/* 865 */     this.tailleFille = tailleFille;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 875 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 876 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/* 877 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getData() throws Exception {
/* 886 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/* 887 */     if (result == null || result.length == 0) {
/* 888 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/* 890 */     setBase(result[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getDataFle() throws Exception {
/* 899 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getFille(), null, null, null, "");
/* 900 */     if (result == null || result.length == 0) {
/* 901 */       result = new ClassMAPTable[0];
/*     */     }
/* 903 */     setDataFille(result);
/*     */   }
/*     */   
/*     */   public void setDataFille(ClassMAPTable[] fille) throws Exception {
/* 907 */     setBaseTableau(fille);
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getDataFille() throws Exception {
/* 912 */     return getBaseTableau();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritereFle() throws Exception {
/* 922 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 923 */     if (getFille() instanceof ClassFille) {
/*     */       
/* 925 */       Field f = CGenUtil.getField(getFille(), ((ClassFille)getFille()).getLiaisonMere());
/* 926 */       CGenUtil.setValChamp(getFille(), f, valeur);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageInsertMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */