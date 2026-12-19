/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ResultatEtSomme;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.util.Vector;
/*     */ import javax.servlet.http.HttpServletRequest;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PageRechercheChoix
/*     */   extends Page
/*     */ {
/*     */   private TableauRecherche listeTabDet;
/*     */   private ClassMAPTable[] liste;
/*     */   private ClassMAPTable critere;
/*     */   private String[] colInt;
/*     */   private String[] valInt;
/*     */   private ResultatEtSomme rs;
/*  76 */   private int numPage = 1;
/*     */   private String[] colSomme;
/*     */   private String apres;
/*  79 */   private String aWhere = "";
/*  80 */   private String ordre = "";
/*  81 */   private String apresLienPage = "";
/*  82 */   private int npp = 0;
/*     */   private String[] tableauAffiche;
/*     */   private String[] tableauAfficheDefaut;
/*     */   private int nbTableauAffiche;
/*     */   private String champReturn;
/*  87 */   private Boolean preciserChoix = Boolean.valueOf(false);
/*  88 */   private Boolean premier = Boolean.valueOf(false);
/*     */   
/*     */   public Boolean getPremier() {
/*  91 */     return this.premier;
/*     */   }
/*     */   
/*     */   public void setPremier(Boolean premier) {
/*  95 */     this.premier = premier;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean getPreciserChoix() {
/* 101 */     return this.preciserChoix;
/*     */   }
/*     */   public void setPreciserChoix(Boolean preciserChoix) {
/* 104 */     this.preciserChoix = preciserChoix;
/*     */   }
/*     */   public String getChampReturn() {
/* 107 */     return this.champReturn;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChampReturn(String champReturn) {
/* 118 */     this.champReturn = champReturn;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeTableauAffiche() throws Exception {
/* 125 */     String[] temp = new String[getNbTableauAffiche()];
/* 126 */     for (int i = 0; i < temp.length; i++) {
/* 127 */       temp[i] = getReq().getParameter("colAffiche" + (i + 1));
/*     */     }
/* 129 */     setTableauAffiche(Utilitaire.formerTableauGroupe(temp));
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
/*     */   public void preparerDataList(Connection c) throws Exception {
/* 142 */     String recap = getReq().getParameter("recap");
/* 143 */     this.critere.setNomTable(getBase().getNomTable());
/* 144 */     makeCritere();
/* 145 */     if (recap != null && recap.compareToIgnoreCase("checked") == 0) {
/*     */       
/* 147 */       recap = "checked";
/* 148 */       getFormu().setRecapcheck(recap);
/* 149 */       this.rs = getUtilisateur().getDataPageMax(this.critere, getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), c, this.npp);
/*     */     }
/*     */     else {
/*     */       
/* 153 */       recap = "";
/* 154 */       this.rs = getUtilisateur().getDataPageMaxSansRecap(this.critere, getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), c, this.npp);
/*     */     } 
/* 156 */     setListe((ClassMAPTable[])this.rs.getResultat());
/*     */   }
/*     */   
/*     */   public String getOrdre() {
/* 160 */     return this.ordre;
/*     */   }
/*     */   
/*     */   public void setOrdre(String ordre) {
/* 164 */     this.ordre = ordre;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataFormu() throws Exception {
/* 171 */     Connection c = null;
/*     */     try {
/* 173 */       c = (new UtilDB()).GetConn();
/* 174 */       this.formu.getAllData(c);
/* 175 */     } catch (Exception ex) {
/* 176 */       throw ex;
/*     */     } finally {
/* 178 */       if (c != null) {
/* 179 */         c.close();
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
/*     */   public void preparerData() throws Exception {
/* 191 */     Connection c = null;
/*     */     try {
/* 193 */       c = (new UtilDB()).GetConn();
/* 194 */       preparerDataList(c);
/* 195 */       this.formu.getAllData(c);
/* 196 */       getReq().getSession().setAttribute("critere", getCritere());
/* 197 */     } catch (Exception ex) {
/* 198 */       throw ex;
/*     */     } finally {
/* 200 */       if (c != null) {
/* 201 */         c.close();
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
/*     */   public void makeCritere() throws Exception {
/* 213 */     Vector<String> colIntv = new Vector();
/* 214 */     Vector<String> valIntv = new Vector();
/* 215 */     Champ[] tempChamp = this.formu.getCrtFormu();
/*     */     
/* 217 */     String temp = "";
/* 218 */     for (int i = 0; i < tempChamp.length; i++) {
/* 219 */       Field f = CGenUtil.getField(getBase(), tempChamp[i].getNom());
/* 220 */       Champ champConfigure = this.formu.getChamp(tempChamp[i].getNom());
/* 221 */       boolean recherchePrecis = (champConfigure != null && champConfigure.isRecherchePrecis());
/* 222 */       if (tempChamp[i].getEstIntervalle() == 1) {
/* 223 */         colIntv.add(tempChamp[i].getNom());
/* 224 */         valIntv.add(getParamSansNull(tempChamp[i].getNom() + "1"));
/* 225 */         valIntv.add(getParamSansNull(tempChamp[i].getNom() + "2"));
/* 226 */       } else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 227 */         String valeurChamp = getReq().getParameter(Utilitaire.remplacerUnderscore(tempChamp[i].getNom()));
/* 228 */         if (valeurChamp != null && valeurChamp.compareTo("") != 0) {
/* 229 */           CGenUtil.setValChamp(getCritere(), f, getParamSansNull(tempChamp[i].getNom()));
/* 230 */           if (recherchePrecis) {
/* 231 */             getCritere().addAttributRecherchePrecis(f.getName());
/*     */           }
/*     */         } 
/*     */       } else {
/* 235 */         String operateur = " like ";
/* 236 */         if (recherchePrecis) {
/* 237 */           operateur = " = ";
/*     */         }
/* 239 */         this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getParamSansNull(tempChamp[i].getNom())) + "'";
/*     */       } 
/*     */     } 
/* 242 */     if (getPreciserChoix().booleanValue() && !getPremier().booleanValue()) {
/* 243 */       System.out.println("choix==");
/* 244 */       getCritere().setMode("choix");
/*     */     } 
/* 246 */     System.out.println(getCritere().getMode());
/* 247 */     this.colInt = new String[colIntv.size()];
/* 248 */     colIntv.copyInto((Object[])this.colInt);
/* 249 */     this.valInt = new String[valIntv.size()];
/* 250 */     valIntv.copyInto((Object[])this.valInt);
/* 251 */     if (getReq().getParameter("triCol") != null) {
/* 252 */       this.formu.getChamp("colonne").setValeur(getReq().getParameter("newcol"));
/* 253 */       if (getReq().getParameter("ordre").compareToIgnoreCase("") == 0) {
/* 254 */         this.formu.getChamp("ordre").setValeur("asc");
/* 255 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/* 256 */       } else if (getReq().getParameter("ordre").compareToIgnoreCase("desc") == 0) {
/* 257 */         this.formu.getChamp("ordre").setValeur("asc");
/* 258 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*     */       } else {
/* 260 */         this.formu.getChamp("ordre").setValeur("desc");
/* 261 */         setOrdre(" order by " + getReq().getParameter("newcol") + " desc ");
/*     */       } 
/*     */     } 
/* 264 */     if (this.formu.getChamp("colonne").getValeur() != null && this.formu.getChamp("ordre").getValeur().compareToIgnoreCase("-") != 0 && this.formu.getChamp("ordre").getValeur().compareToIgnoreCase("") != 0) {
/* 265 */       setOrdre(" order by " + this.formu.getChamp("colonne").getValeur() + " " + this.formu.getChamp("ordre").getValeur());
/*     */     }
/* 267 */     this.aWhere += getOrdre();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage(String[] libEntete) throws Exception {
/* 277 */     getValeurFormulaire();
/* 278 */     preparerData();
/* 279 */     makeTableauRecap();
/* 280 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString() + "";
/*     */     
/* 282 */     ClassMAPTable crt = getCritere();
/* 283 */     Field[] listF = crt.getClass().getDeclaredFields();
/* 284 */     setTableau(new TableauRecherche(getListe(), libEntete, critereLienTab, listF));
/*     */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage(ClassMAPTable[] liste, String[] libEntete) throws Exception {
/* 295 */     setListe(liste);
/* 296 */     creerObjetPage(libEntete);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom) throws Exception {
/* 307 */     setColSomme(colSom);
/* 308 */     getValeurFormulaire();
/* 309 */     preparerData();
/* 310 */     makeTableauRecap();
/* 311 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*     */     
/* 313 */     ClassMAPTable crt = getCritere();
/* 314 */     Field[] listF = crt.getClass().getDeclaredFields();
/* 315 */     String[] enteteAuto = getTableauAffiche();
/* 316 */     if (getTableauAffiche() == null) {
/* 317 */       setTableau(new TableauRecherche(getListe(), libEnteteDefaut, critereLienTab, listF));
/*     */     } else {
/* 319 */       setTableau(new TableauRecherche(getListe(), enteteAuto, critereLienTab, listF));
/*     */     } 
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateBaseLien() {
/* 325 */     String temp = "../" + getLien();
/* 326 */     setLien(temp);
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
/*     */   public PageRechercheChoix(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, int nbAff) throws Exception {
/* 342 */     setBase(o);
/*     */     
/* 344 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 345 */     setReq(req);
/* 346 */     this.formu = new Formulaire();
/* 347 */     this.formu.setObjet(getBase());
/* 348 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/* 349 */     setNbTableauAffiche(nbAff);
/* 350 */     setTableauAfficheDefaut(tabAff);
/* 351 */     makeTableauAffiche();
/* 352 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
/*     */   }
/*     */ 
/*     */   
/*     */   public PageRechercheChoix(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, int nbAff, Boolean premier) throws Exception {
/* 357 */     setReq(req);
/* 358 */     setBase(o);
/*     */     
/* 360 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 361 */     this.formu = new Formulaire();
/* 362 */     this.formu.setObjet(getBase());
/* 363 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/* 364 */     setNbTableauAffiche(nbAff);
/* 365 */     setTableauAfficheDefaut(tabAff);
/* 366 */     setPremier(premier);
/* 367 */     System.out.println("premierr====" + getReq().getParameter("premier"));
/* 368 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/* 369 */       setPremier(Boolean.valueOf(Boolean.valueOf(getReq().getParameter("premier")).booleanValue()));
/*     */     }
/*     */     
/* 372 */     makeTableauAffiche();
/* 373 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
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
/*     */   public PageRechercheChoix(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange) throws Exception {
/* 386 */     setBase(o);
/*     */     
/* 388 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 389 */     setReq(req);
/* 390 */     this.formu = new Formulaire();
/* 391 */     this.formu.setObjet(getBase());
/* 392 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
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
/*     */   public PageRechercheChoix(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String champReturn) throws Exception {
/* 406 */     setBase(o);
/*     */     
/* 408 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 409 */     setReq(req);
/* 410 */     setChampReturn(champReturn);
/* 411 */     this.formu = new Formulaire();
/* 412 */     this.formu.setObjet(getBase());
/* 413 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getListe() {
/* 420 */     return this.liste;
/*     */   }
/*     */   
/*     */   public void setListe(ClassMAPTable[] liste) {
/* 424 */     this.liste = liste;
/*     */   }
/*     */   
/*     */   public void setListeTabDet(TableauRecherche listeTabDet) {
/* 428 */     this.listeTabDet = listeTabDet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TableauRecherche getListeTabDet() {
/* 435 */     return this.listeTabDet;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 439 */     this.critere = critere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 446 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setColInt(String[] colInt) {
/* 450 */     this.colInt = colInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getColInt() {
/* 457 */     return this.colInt;
/*     */   }
/*     */   
/*     */   public void setValInt(String[] valInt) {
/* 461 */     this.valInt = valInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getValInt() {
/* 468 */     return this.valInt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRs(ResultatEtSomme rs) {
/* 478 */     this.rs = rs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultatEtSomme getRs() {
/* 485 */     return this.rs;
/*     */   }
/*     */   
/*     */   public void setNumPage(int numPage) {
/* 489 */     this.numPage = numPage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumPage() {
/* 496 */     int temp = 1;
/* 497 */     String tempS = getParamSansNull("numPag");
/*     */     
/* 499 */     if (tempS == null || tempS.compareToIgnoreCase("") == 0) {
/* 500 */       return this.numPage;
/*     */     }
/* 502 */     temp = Utilitaire.stringToInt(tempS);
/* 503 */     if (temp > 0) {
/* 504 */       return temp;
/*     */     }
/* 506 */     return this.numPage;
/*     */   }
/*     */   
/*     */   public void setColSomme(String[] colSomme) {
/* 510 */     this.colSomme = colSomme;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getColSomme() {
/* 517 */     return this.colSomme;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeTableauRecap() throws Exception {
/* 524 */     String[][] data = (String[][])null;
/* 525 */     String[] entete = null;
/* 526 */     int nbColSomme = 0;
/* 527 */     if (getColSomme() != null) {
/* 528 */       nbColSomme = (getColSomme()).length;
/*     */     }
/* 530 */     entete = new String[nbColSomme + 2];
/* 531 */     data = new String[1][entete.length];
/* 532 */     entete[0] = "";
/* 533 */     data[0][0] = "Total";
/* 534 */     entete[1] = "Nombre";
/* 535 */     data[0][1] = Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[nbColSomme]);
/* 536 */     for (int i = 0; i < nbColSomme; i++) {
/* 537 */       data[0][i + 2] = Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[i]));
/* 538 */       entete[i + 2] = "Somme de " + String.valueOf(getColSomme()[i]);
/*     */     } 
/* 540 */     TableauRecherche t = new TableauRecherche(data, entete);
/* 541 */     t.setTitre("RECAPITULATION");
/* 542 */     setTableauRecap(t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNombrePage() {
/* 549 */     return Utilitaire.calculNbPage(this.rs.getSommeEtNombre()[getNombreColonneSomme()], getNpp());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNombreColonneSomme() {
/* 558 */     int nbColSomme = 0;
/* 559 */     if (getColSomme() != null) {
/* 560 */       nbColSomme = (getColSomme()).length;
/*     */     }
/* 562 */     return nbColSomme;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBasPage() {
/* 572 */     String retour = "";
/* 573 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center width='100%'>";
/* 574 */     retour = retour + "<tr><td height=25><b>Nombre de r&eacute;sultat :</b> " + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[getNombreColonneSomme()]) + "</td><td align='right'><strong>page</strong> " + getNumPage() + " <b>sur</b> " + getNombrePage() + "</td>";
/* 575 */     retour = retour + "</tr>";
/* 576 */     retour = retour + "<tr>";
/* 577 */     retour = retour + "<td width=50% valign='top' height=25>";
/* 578 */     if (getNumPage() > 1) {
/* 579 */       retour = retour + "<a href=" + getApres() + "?numPag=" + String.valueOf(getNumPage() - 1) + getApresLienPage() + this.formu.getListeCritereString() + "&recap=" + getFormu().getRecapcheck() + "&champReturn=" + getChampReturn() + ">&lt;&lt;Page pr&eacute;c&eacute;dente</a>";
/*     */     }
/* 581 */     retour = retour + "</td>";
/* 582 */     retour = retour + "<td width=50% align=right>";
/* 583 */     if (getNumPage() < getNombrePage()) {
/* 584 */       retour = retour + "<a href=" + getApres() + "?numPag=" + String.valueOf(getNumPage() + 1) + getApresLienPage() + this.formu.getListeCritereString() + "&recap=" + getFormu().getRecapcheck() + "&champReturn=" + getChampReturn() + ">Page suivante&gt;&gt;</a>";
/*     */     }
/* 586 */     retour = retour + "</td>";
/* 587 */     retour = retour + "</tr>";
/* 588 */     retour = retour + "</table>";
/* 589 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBasPagee() {
/* 599 */     String retour = "";
/* 600 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center width='100%'>";
/* 601 */     retour = retour + "<tr><td height=25><b>Nombre de r&eacute;sultat :</b> " + Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[getNombreColonneSomme()])) + "</td><td align='right'><strong>page</strong> " + getNumPage() + " <b>sur</b> " + getNombrePage() + "</td>";
/* 602 */     retour = retour + "</tr>";
/* 603 */     retour = retour + "<tr>";
/* 604 */     retour = retour + "<td width=50% valign='top' height=25>";
/* 605 */     if (getNumPage() > 1) {
/* 606 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&numPag=" + String.valueOf(getNumPage() - 1) + getApresLienPage() + "&champReturn=etudiant>&lt;&lt;Page pr&eacute;c&eacute;dente</a>";
/*     */     }
/* 608 */     retour = retour + "</td>";
/* 609 */     retour = retour + "<td width=50% align=right>";
/* 610 */     if (getNumPage() < getNombrePage()) {
/* 611 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&numPag=" + String.valueOf(getNumPage() + 1) + getApresLienPage() + "&champReturn=etudiant>Page suivante&gt;&gt;</a>";
/*     */     }
/* 613 */     retour = retour + "</td>";
/* 614 */     retour = retour + "</tr>";
/* 615 */     retour = retour + "</table>";
/* 616 */     return retour;
/*     */   }
/*     */   
/*     */   public void setApres(String apres) {
/* 620 */     this.apres = apres;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getApres() {
/* 627 */     return this.apres;
/*     */   }
/*     */   
/*     */   public String getAWhere() {
/* 631 */     return this.aWhere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAWhere(String aWhere) {
/* 638 */     this.aWhere = aWhere;
/*     */   }
/*     */   
/*     */   public void setApresLienPage(String apresLienPage) {
/* 642 */     this.apresLienPage = apresLienPage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getApresLienPage() {
/* 649 */     return this.apresLienPage;
/*     */   }
/*     */   
/*     */   public void setNpp(int npp) {
/* 653 */     this.npp = npp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNpp() {
/* 660 */     return this.npp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getTableauAffiche() {
/* 667 */     if (this.tableauAffiche == null || this.tableauAffiche.length == 0) {
/* 668 */       return this.tableauAfficheDefaut;
/*     */     }
/* 670 */     return this.tableauAffiche;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getTableauAfficheDefaut() {
/* 678 */     return this.tableauAfficheDefaut;
/*     */   }
/*     */   
/*     */   public void setTableauAfficheDefaut(String[] tableauAfficheDefaut) {
/* 682 */     this.tableauAfficheDefaut = tableauAfficheDefaut;
/*     */   }
/*     */   
/*     */   public void setTableauAffiche(String[] tableauAffiche) {
/* 686 */     this.tableauAffiche = tableauAffiche;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNbTableauAffiche() {
/* 693 */     return this.nbTableauAffiche;
/*     */   }
/*     */   
/*     */   public void setNbTableauAffiche(int nbTableauAffiche) {
/* 697 */     this.nbTableauAffiche = nbTableauAffiche;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageRechercheChoix.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */