/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.Champ;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.util.HashMap;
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
/*     */ public class PageInsert
/*     */   extends Page
/*     */ {
/*     */   protected String champReturn;
/*     */   protected String champUrl;
/*     */   private ClassMAPTable critere;
/*     */   
/*     */   public ClassMAPTable getCritere() {
/*  46 */     return this.critere;
/*     */   }
/*     */   public void setCritere(ClassMAPTable critere) {
/*  49 */     this.critere = critere;
/*     */   }
/*     */   public String getChampReturn() {
/*  52 */     return this.champReturn;
/*     */   }
/*     */   public void setChampReturn(String champReturn) {
/*  55 */     this.champReturn = champReturn;
/*     */   }
/*     */   public String getChampUrl() {
/*  58 */     return this.champUrl;
/*     */   }
/*     */   public void setChampUrl(String champUrl) {
/*  61 */     this.champUrl = champUrl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageInsert() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageInsert(ClassMAPTable o, HttpServletRequest req, UserEJB u) throws Exception {
/*  78 */     setUtilisateur(u);
/*  79 */     setReq(req);
/*  80 */     if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("update")) {
/*     */       
/*  82 */       setCritere(o);
/*  83 */       makeCritere();
/*  84 */       getData();
/*  85 */       makeFormulaireUpt();
/*  86 */       if (getFormu().getChamp("id") != null) {
/*  87 */         getFormu().getChamp("id").setAutre("readonly");
/*     */       }
/*     */     }
/*  90 */     else if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("dupliquer")) {
/*     */       
/*  92 */       setCritere(o);
/*  93 */       makeCritere();
/*  94 */       getData();
/*  95 */       getBase().setTuppleId(null);
/*  96 */       makeFormulaireUpt();
/*  97 */       if (getFormu().getChamp(getBase().getAttributIDName()) != null) {
/*  98 */         getFormu().getChamp(getBase().getAttributIDName()).setDefaut(null);
/*  99 */         getFormu().getChamp(getBase().getAttributIDName()).setValeur(null);
/*     */       } 
/*     */     } else {
/*     */       
/* 103 */       setBase(o);
/* 104 */       makeFormulaire();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageInsert(ClassMAPTable o, HttpServletRequest req) throws Exception {
/* 115 */     setBase(o);
/* 116 */     setReq(req);
/* 117 */     makeFormulaire();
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
/*     */   public void makeFormulaireFF() throws Exception {}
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
/* 139 */     setChampReturn(getReq().getParameter("champReturn"));
/* 140 */     setChampUrl(getReq().getParameter("champUrl"));
/* 141 */     this.formu = new Formulaire();
/* 142 */     Champ[] t = null;
/*     */     
/* 144 */     Champ[] f = ListeColonneTable.getFromListe(getBase(), null);
/*     */     
/* 146 */     t = new Champ[f.length - 1];
/* 147 */     int nbElement = 0;
/* 148 */     for (int i = 0; i < t.length + 1; i++) {
/* 149 */       if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) != 0) {
/* 150 */         if (f[i].getTypeJava().compareToIgnoreCase("double") == 0 || f[i].getTypeJava().compareToIgnoreCase("int") == 0 || f[i].getTypeJava().compareToIgnoreCase("float") == 0) {
/* 151 */           t[nbElement] = new ChampCalcul(f[i].getNomColonne());
/* 152 */         } else if (f[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 153 */           t[nbElement] = new ChampDate(f[i].getNomColonne());
/*     */         } else {
/* 155 */           t[nbElement] = new Champ(f[i].getNomColonne());
/* 156 */           t[nbElement].setLibelle(f[i].getNomColonne());
/* 157 */           t[nbElement].setValeur("");
/*     */         } 
/* 159 */         t[nbElement].setUserEJB(getUtilisateur());
/* 160 */         t[nbElement].setAttribut(f[i].getNomClasse());
/* 161 */         nbElement++;
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     this.formu.setListeChamp(t);
/* 166 */     this.formu.setObjet(getBase());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaireUpt() throws Exception {
/* 174 */     this.formu = new Formulaire();
/* 175 */     Champ[] t = null;
/* 176 */     Champ[] f = ListeColonneTable.getFromListe(getBase(), null);
/*     */     
/* 178 */     t = new Champ[f.length];
/* 179 */     for (int i = 0; i < t.length; i++) {
/*     */       
/* 181 */       t[i] = new Champ(f[i].getNomColonne());
/* 182 */       t[i].setLibelle(f[i].getNomColonne());
/* 183 */       t[i].setUserEJB(getUtilisateur());
/* 184 */       if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) == 0) {
/* 185 */         t[i].setAutre("readonly");
/*     */       }
/*     */ 
/*     */       
/* 189 */       if (f[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 190 */         Object ret = CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne());
/* 191 */         String valDate = null; if (ret != null) valDate = ret.toString();
/*     */ 
/*     */ 
/*     */         
/* 195 */         t[i] = new ChampDate(f[i].getNomColonne(), "UPDATE");
/* 196 */         t[i].setLibelle(f[i].getNomColonne());
/*     */         
/* 198 */         t[i].setValeur(valDate);
/*     */       } 
/* 200 */       if (f[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 201 */         double val = ((Double)CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne())).doubleValue();
/* 202 */         t[i].setValeur(Utilitaire.doubleWithoutExponential(val));
/*     */       }
/*     */       else {
/*     */         
/* 206 */         t[i].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne())));
/*     */       } 
/* 208 */       t[i].setAttribut(f[i].getNomClasse());
/*     */     } 
/* 210 */     this.formu.setListeChamp(t);
/* 211 */     this.formu.setObjet(this.critere);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataFormu() throws Exception {
/* 220 */     Connection c = null;
/*     */     try {
/* 222 */       c = (new UtilDB()).GetConn();
/* 223 */       this.formu.getAllData(c);
/* 224 */     } catch (Exception ex) {
/* 225 */       throw ex;
/*     */     } finally {
/* 227 */       if (c != null) {
/* 228 */         c.close();
/*     */       }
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
/*     */   public void setFichierUpload() {
/* 241 */     getBase().setFichierUploadInsert(getParamSansNull("fichierUploadInsert"));
/* 242 */     getBase().setFichierUploadInsertData(getParamSansNull("fichierUploadInsertData"));
/* 243 */     getBase().setFichierUploadInsertName(getParamSansNull("fichierUploadInsertName"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable getObjectAvecValeur() throws Exception {
/*     */     try {
/* 254 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/* 255 */       setFichierUpload();
/* 256 */       for (int i = 0; i < tempChamp.length; i++) {
/* 257 */         Field f = tempChamp[i];
/* 258 */         String valeur = getParamSansNull(f.getName());
/* 259 */         getBase().setMode("modif");
/* 260 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 261 */           if (valeur == null || (valeur != null && valeur.compareTo("") == 0))
/*     */           {
/* 263 */             valeur = getParamSansNull(f.getName() + "libelle");
/*     */           }
/* 265 */           CGenUtil.setValChamp(getBase(), f, valeur);
/*     */         } 
/* 267 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*     */         {
/* 269 */           CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */         }
/* 271 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 272 */           CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */         }
/* 274 */         if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 275 */           valeur = Utilitaire.enleverSeparateurMillier(valeur);
/* 276 */           if (valeur == null || valeur.compareToIgnoreCase("") == 0 || valeur.startsWith("0.")) {
/* 277 */             CGenUtil.setValChamp(getBase(), f, new Integer(0));
/*     */           }
/* 279 */           else if (valeur.contains(".")) {
/*     */             
/* 281 */             String[] split = valeur.split("\\.");
/* 282 */             int valeurSplit = 0;
/* 283 */             if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 284 */             CGenUtil.setValChamp(getBase(), f, new Integer(valeurSplit));
/*     */           }
/* 286 */           else if (valeur.contains(",")) {
/*     */             
/* 288 */             String[] split = valeur.split(",");
/* 289 */             int valeurSplit = 0;
/* 290 */             if (split.length >= 1) valeurSplit = Utilitaire.stringToInt(split[0]); 
/* 291 */             CGenUtil.setValChamp(getBase(), f, new Integer(valeurSplit));
/*     */           } else {
/*     */             
/* 294 */             CGenUtil.setValChamp(getBase(), f, new Integer(valeur));
/*     */           } 
/*     */         } 
/* 297 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 298 */           CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 303 */       return getBase();
/* 304 */     } catch (NumberFormatException n) {
/* 305 */       n.printStackTrace();
/* 306 */       throw new Exception("format de nombre invalide");
/* 307 */     } catch (Exception e) {
/*     */       
/* 309 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getHtmlAddOnPopup() {
/* 314 */     String rep = "";
/* 315 */     if (this.champUrl != null && this.champReturn != null) {
/* 316 */       rep = rep + "<input type=\"hidden\" name=\"champReturn\" value=\"" + this.champReturn + "\" />";
/* 317 */       rep = rep + "<input type=\"hidden\" name=\"champUrl\" value=\"" + this.champUrl + "\" />";
/* 318 */       rep = rep + "<input type=\"hidden\" name=\"rajoutLien\" value=\"champReturn-champUrl" + getRajoutLienAPartirChampUrl() + "\" />";
/*     */     } 
/* 320 */     return rep;
/*     */   }
/*     */   
/*     */   private String getRajoutLienAPartirChampUrl() {
/* 324 */     String[] champs = this.champUrl.split(";");
/* 325 */     if (champs[0].compareToIgnoreCase(champs[1]) != 0) {
/* 326 */       return "-" + champs[1];
/*     */     }
/* 328 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable getObjectAvecValeur(HashMap<String, String> listeValeur) throws Exception {
/*     */     try {
/* 339 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/* 340 */       for (int i = 0; i < tempChamp.length; i++) {
/* 341 */         Field f = tempChamp[i];
/* 342 */         String valeur = getParamSansNull(f.getName(), listeValeur);
/* 343 */         getBase().setMode("modif");
/* 344 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 345 */           CGenUtil.setValChamp(getBase(), f, valeur);
/*     */         }
/* 347 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/* 348 */           CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */         }
/* 350 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 351 */           CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */         }
/* 353 */         if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 354 */           if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 355 */             CGenUtil.setValChamp(getBase(), f, new Integer(0));
/*     */           } else {
/* 357 */             CGenUtil.setValChamp(getBase(), f, new Integer(Utilitaire.enleverSeparateurMillier(valeur)));
/*     */           } 
/*     */         }
/* 360 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 361 */           CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */         }
/*     */       } 
/* 364 */       return getBase();
/* 365 */     } catch (NumberFormatException n) {
/* 366 */       throw new Exception("format de nombre invalide");
/* 367 */     } catch (Exception e) {
/* 368 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getData() throws Exception {
/* 378 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/* 379 */     if (result == null || result.length == 0) {
/* 380 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/* 382 */     setBase(result[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 392 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 393 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/* 394 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageInsert.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */