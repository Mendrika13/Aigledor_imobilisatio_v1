/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassFille;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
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
/*     */ 
/*     */ 
/*     */ public class PageUpdateMultiple
/*     */   extends PageInsert
/*     */ {
/*     */   private ClassMAPTable critere;
/*     */   Formulaire formufle;
/*     */   private ClassMAPTable fille;
/*  54 */   private int nombreLigne = 0;
/*  55 */   private int tailleFille = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String[] tabIndice;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageUpdateMultiple(ClassMAPTable bse, ClassMAPTable fle, HttpServletRequest req, int nbLine, String[] tabIndice) throws Exception {
/*  68 */     setBase(bse);
/*  69 */     setFille(fle);
/*  70 */     setReq(req);
/*  71 */     setNombreLigne(nbLine);
/*  72 */     setTabIndice(tabIndice);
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
/*     */   public PageUpdateMultiple(ClassMAPTable o, ClassMAPTable fle, ClassMAPTable[] fille, HttpServletRequest req, UserEJB u, int nombreLigne) throws Exception {
/*  86 */     if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("dupliquer")) {
/*     */       
/*  88 */       setCritere(o);
/*  89 */       setBase(o);
/*  90 */       setReq(req);
/*  91 */       setUtilisateur(u);
/*  92 */       makeCritere();
/*  93 */       getData();
/*  94 */       getBase().setTuppleId(null);
/*  95 */       setFille(fle);
/*  96 */       setDataFille(fille);
/*  97 */       for (ClassMAPTable c : getDataFille()) {
/*     */         
/*  99 */         c.setTuppleId(null);
/* 100 */         if (c instanceof ClassFille) {
/* 101 */           c.setValChamp(((ClassFille)c).getLiaisonMere(), null);
/*     */         }
/*     */       } 
/* 104 */       setTailleFille(fille.length);
/* 105 */       setNombreLigne(getTailleFille() + nombreLigne);
/*     */       
/* 107 */       makeFormulaire();
/*     */ 
/*     */       
/* 110 */       if (getFormu().getChamp(getBase().getAttributIDName()) != null) {
/* 111 */         getFormu().getChamp(getBase().getAttributIDName()).setDefaut(null);
/* 112 */         getFormu().getChamp(getBase().getAttributIDName()).setValeur(null);
/*     */       } 
/* 114 */       this.formufle.setDataFille(fille);
/* 115 */       this.formufle.setEstFille(true);
/*     */     } else {
/* 117 */       setCritere(o);
/* 118 */       setBase(o);
/* 119 */       setReq(req);
/* 120 */       setUtilisateur(u);
/* 121 */       makeCritere();
/* 122 */       getData();
/* 123 */       setFille(fle);
/* 124 */       setDataFille(fille);
/* 125 */       setTailleFille(fille.length);
/* 126 */       setNombreLigne(getTailleFille() + nombreLigne);
/*     */       
/* 128 */       makeFormulaire();
/*     */ 
/*     */       
/* 131 */       if (getFormu().getChamp("id") != null) {
/* 132 */         getFormu().getChamp("id").setAutre("readonly");
/*     */       }
/* 134 */       this.formufle.setDataFille(fille);
/* 135 */       this.formufle.setEstFille(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getData() throws Exception {
/* 145 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/* 146 */     if (result == null || result.length == 0) {
/* 147 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/* 149 */     setBase(result[0]);
/*     */   }
/*     */   
/*     */   public void setDataFille(ClassMAPTable[] fille) throws Exception {
/* 153 */     setBaseTableau(fille);
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getDataFille() throws Exception {
/* 158 */     return getBaseTableau();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 171 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 172 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/* 173 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaire() throws Exception {
/* 181 */     this.formu = new Formulaire();
/* 182 */     this.formufle = new FormulaireSommePage();
/* 183 */     Champ[] tbse = null;
/* 184 */     Champ[] tfle = null;
/*     */     
/* 186 */     bean.Champ[] champbse = ListeColonneTable.getFromListe(getBase(), null);
/* 187 */     bean.Champ[] champfle = ListeColonneTable.getFromListe(getFille(), null);
/*     */     
/* 189 */     tbse = new Champ[champbse.length - 1];
/* 190 */     tfle = new Champ[champfle.length * getNombreLigne()];
/*     */     
/* 192 */     int nbElement = 0;
/* 193 */     for (int i = 0; i < tbse.length + 1; i++) {
/* 194 */       tbse[nbElement] = new Champ(champbse[i].getNomColonne());
/* 195 */       tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 196 */       if (champbse[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) != 0) {
/* 197 */         if (champbse[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 198 */           double val = ((Double)CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne())).doubleValue();
/* 199 */           tbse[nbElement].setValeur(Utilitaire.doubleWithoutExponential(val));
/* 200 */         } else if (champbse[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 201 */           Object ret = CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne());
/* 202 */           String valDate = null;
/* 203 */           if (ret != null) {
/* 204 */             valDate = ret.toString();
/*     */           }
/* 206 */           tbse[nbElement] = new ChampDate(champbse[i].getNomColonne(), "UPDATE");
/* 207 */           tbse[nbElement].setLibelle(champbse[i].getNomColonne());
/* 208 */           tbse[nbElement].setValeur(valDate);
/*     */         } else {
/* 210 */           tbse[nbElement].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBase(), champbse[i].getNomColonne())));
/*     */         } 
/* 212 */         nbElement++;
/*     */       } 
/*     */     } 
/* 215 */     this.formu.setListeChamp(tbse);
/* 216 */     this.formu.setObjet(this.critere);
/*     */     
/* 218 */     int nbElementfle = 0;
/*     */     
/* 220 */     for (int ligne = 0; ligne < getNombreLigne(); ligne++) {
/* 221 */       for (int j = 0; j < champfle.length; j++) {
/* 222 */         tfle[nbElementfle] = new Champ(champfle[j].getNomColonne() + "_" + ligne);
/* 223 */         tfle[nbElementfle].setLibelle(champfle[j].getNomColonne() + "_" + ligne);
/* 224 */         if (champfle[j].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 225 */           if (ligne < getTailleFille()) {
/* 226 */             double val = ((Double)CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne())).doubleValue();
/* 227 */             tfle[nbElementfle].setValeur(Utilitaire.doubleWithoutExponential(val));
/*     */           } else {
/* 229 */             tfle[nbElementfle] = new ChampCalcul(champfle[j].getNomColonne() + "_" + ligne);
/*     */           } 
/* 231 */         } else if (champfle[j].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 232 */           if (ligne < getTailleFille()) {
/* 233 */             Object ret = CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne());
/* 234 */             String valDate = null;
/* 235 */             if (ret != null) {
/* 236 */               valDate = ret.toString();
/*     */             }
/* 238 */             tfle[nbElementfle] = new ChampDate(champfle[j].getNomColonne() + "_" + ligne, "UPDATE");
/* 239 */             tfle[nbElementfle].setLibelle(champfle[j].getNomColonne());
/* 240 */             tfle[nbElementfle].setValeur(valDate);
/*     */           } else {
/* 242 */             tfle[nbElementfle] = new ChampDate(champfle[j].getNomColonne() + "_" + ligne);
/*     */           }
/*     */         
/* 245 */         } else if (ligne < getTailleFille()) {
/* 246 */           tfle[nbElementfle].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBaseTableau()[ligne], champfle[j].getNomColonne())));
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 252 */         nbElementfle++;
/*     */       } 
/*     */     } 
/* 255 */     this.formufle.setListeChamp(tfle);
/* 256 */     this.formufle.setObjet(getFille());
/* 257 */     this.formufle.setNbLigne(getNombreLigne());
/*     */   }
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 261 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 265 */     this.critere = critere;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getFille() {
/* 269 */     return this.fille;
/*     */   }
/*     */   
/*     */   public void setFille(ClassMAPTable fille) {
/* 273 */     this.fille = fille;
/*     */   }
/*     */   
/*     */   public Formulaire getFormufle() {
/* 277 */     return this.formufle;
/*     */   }
/*     */   
/*     */   public void setFormufle(Formulaire formufle) {
/* 281 */     this.formufle = formufle;
/*     */   }
/*     */   
/*     */   public void setDefautFille(ClassMAPTable[] fille) throws Exception {
/* 285 */     if (fille.length == 0)
/* 286 */       return;  if (fille.length < 10)
/* 287 */     { setNombreLigne(fille.length + 10); }
/*     */     
/* 289 */     else if (getNombreLigne() < fille.length) { setNombreLigne(fille.length + 3); }
/*     */     
/* 291 */     bean.Champ[] listeChamp = ListeColonneTable.getFromListe(getFille(), (Connection)null);
/* 292 */     for (int ligne = 0; ligne < fille.length; ligne++) {
/* 293 */       for (bean.Champ c : listeChamp) {
/*     */         
/*     */         try {
/* 296 */           getFormufle().getChamp(c.getNomClasse().getName() + "_" + ligne).setDefaut(CGenUtil.getValeurInsert(fille[ligne], c.getNomClasse().getName()));
/*     */         }
/* 298 */         catch (Exception e) {
/* 299 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataFormu() throws Exception {
/* 311 */     Connection c = null;
/*     */     try {
/* 313 */       c = (new UtilDB()).GetConn();
/* 314 */       this.formu.getAllData(c);
/* 315 */       this.formufle.getAllDataFille(c);
/* 316 */     } catch (Exception ex) {
/* 317 */       ex.printStackTrace();
/* 318 */       throw ex;
/*     */     } finally {
/* 320 */       if (c != null) {
/* 321 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getNombreLigne() {
/* 327 */     return this.nombreLigne;
/*     */   }
/*     */   
/*     */   public void setNombreLigne(int nombreLigne) {
/* 331 */     this.nombreLigne = nombreLigne;
/*     */   }
/*     */   
/*     */   public int getTailleFille() {
/* 335 */     return this.tailleFille;
/*     */   }
/*     */   
/*     */   public void setTailleFille(int tailleFille) {
/* 339 */     this.tailleFille = tailleFille;
/*     */   }
/*     */   
/*     */   public String[] getTabIndice() {
/* 343 */     return this.tabIndice;
/*     */   }
/*     */   
/*     */   public void setTabIndice(String[] tabIndice) {
/* 347 */     this.tabIndice = tabIndice;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getObjectFilleAvecValeur() throws Exception {
/* 357 */     String[] tIndice = getReq().getParameterValues("ids");
/* 358 */     if (tIndice == null || tIndice.length < 1) {
/* 359 */       throw new Exception("Vous devez cocher");
/*     */     }
/* 361 */     Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getFille());
/* 362 */     Class<?> targetClass = Class.forName(getFille().getClassName());
/* 363 */     ClassMAPTable[] liste = (ClassMAPTable[])Array.newInstance(targetClass, tIndice.length);
/*     */     try {
/* 365 */       for (int k = 0; k < tIndice.length; k++) {
/* 366 */         int iLigne = Integer.parseInt(tIndice[k]);
/* 367 */         ClassMAPTable ex = (ClassMAPTable)Class.forName(getFille().getClassName()).newInstance();
/* 368 */         for (int i = 0; i < tempChamp.length; i++) {
/* 369 */           Field f = tempChamp[i];
/* 370 */           String nomChamp = f.getName() + "_" + iLigne;
/* 371 */           String valeur = getParamSansNull(nomChamp);
/* 372 */           if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 373 */             CGenUtil.setValChamp(ex, f, valeur);
/*     */           }
/* 375 */           if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/* 376 */             CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */           }
/* 378 */           if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 379 */             CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */           }
/* 381 */           if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 382 */             if (valeur == null || valeur.compareToIgnoreCase("") == 0 || valeur.startsWith("0.")) {
/* 383 */               CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */             }
/* 385 */             else if (valeur.contains(".")) {
/*     */               
/* 387 */               String[] split = valeur.split(".");
/* 388 */               int valeurSplit = 0;
/* 389 */               if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 390 */               CGenUtil.setValChamp(ex, f, new Integer(valeurSplit));
/*     */             }
/* 392 */             else if (valeur.contains(",")) {
/*     */               
/* 394 */               String[] split = valeur.split(",");
/* 395 */               int valeurSplit = 0;
/* 396 */               if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 397 */               CGenUtil.setValChamp(ex, f, new Integer(valeurSplit));
/*     */             } else {
/*     */               
/* 400 */               CGenUtil.setValChamp(ex, f, new Integer(valeur));
/*     */             } 
/*     */           }
/* 403 */           if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 404 */             CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */           }
/*     */         } 
/* 407 */         liste[k] = ex;
/*     */       } 
/* 409 */       return liste;
/* 410 */     } catch (NumberFormatException n) {
/* 411 */       n.printStackTrace();
/* 412 */       throw new Exception("format de nombre invalide");
/* 413 */     } catch (Exception e) {
/* 414 */       e.printStackTrace();
/* 415 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getObjectFilleAvecValeurSansControle() throws Exception {
/* 426 */     int nombreLigne = getNombreLigne();
/*     */     
/* 428 */     String[] tIndice = getReq().getParameterValues("ids");
/* 429 */     ClassMAPTable[] liste = new ClassMAPTable[tIndice.length];
/*     */     try {
/* 431 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getFille());
/* 432 */       int x = 0;
/* 433 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/* 434 */         ClassMAPTable ex = (ClassMAPTable)Class.forName(getFille().getClassName()).newInstance();
/* 435 */         for (int indice = 0; indice < tIndice.length; indice++) {
/* 436 */           String ligne = "" + iLigne;
/* 437 */           if (ligne.equals(tIndice[indice])) {
/* 438 */             for (int i = 0; i < tempChamp.length; i++) {
/* 439 */               Field f = tempChamp[i];
/* 440 */               String nomChamp = f.getName() + "_" + iLigne;
/* 441 */               String valeur = getParamSansNull(nomChamp);
/* 442 */               if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 443 */                 CGenUtil.setValChamp(ex, f, valeur);
/*     */               }
/* 445 */               if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*     */               {
/* 447 */                 CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */               }
/* 449 */               if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 450 */                 CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */               }
/* 452 */               if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 453 */                 if (valeur == null || valeur.compareToIgnoreCase("") == 0 || valeur.startsWith("0.")) {
/* 454 */                   CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */                 }
/* 456 */                 else if (valeur.contains(".")) {
/*     */                   
/* 458 */                   String[] split = valeur.split(".");
/* 459 */                   int valeurSplit = 0;
/* 460 */                   if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 461 */                   CGenUtil.setValChamp(ex, f, new Integer(valeurSplit));
/*     */                 }
/* 463 */                 else if (valeur.contains(",")) {
/*     */                   
/* 465 */                   String[] split = valeur.split(",");
/* 466 */                   int valeurSplit = 0;
/* 467 */                   if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 468 */                   CGenUtil.setValChamp(ex, f, new Integer(valeurSplit));
/*     */                 } else {
/*     */                   
/* 471 */                   CGenUtil.setValChamp(ex, f, new Integer(valeur));
/*     */                 } 
/*     */               }
/* 474 */               if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 475 */                 CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */               }
/* 477 */               if (i == 0) x++; 
/*     */             } 
/* 479 */             liste[indice] = ex;
/*     */           } 
/*     */         } 
/*     */       } 
/* 483 */       ClassMAPTable[] ret = new ClassMAPTable[x];
/*     */       
/* 485 */       int countOk = 0;
/* 486 */       for (int j = 0; j < tIndice.length; j++) {
/* 487 */         if (liste[j] != null) {
/* 488 */           ret[countOk] = liste[j];
/* 489 */           countOk++;
/*     */         } 
/*     */       } 
/* 492 */       return ret;
/* 493 */     } catch (NumberFormatException n) {
/* 494 */       n.printStackTrace();
/* 495 */       throw new Exception("format de nombre invalide");
/* 496 */     } catch (Exception e) {
/* 497 */       e.printStackTrace();
/* 498 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageUpdateMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */