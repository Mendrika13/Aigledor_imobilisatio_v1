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
/*     */ public class PageRechercheMultiple
/*     */   extends Page
/*     */ {
/*     */   private TableauRecherche listeTabDet;
/*     */   private ClassMAPTable[] liste;
/*     */   private ClassMAPTable critere;
/*     */   private String[] colInt;
/*     */   private String[] valInt;
/*     */   private ResultatEtSomme rs;
/*  26 */   private int numPage = 1;
/*     */   private String[] colSomme;
/*     */   private String apres;
/*  29 */   private String aWhere = "";
/*  30 */   private String ordre = "";
/*  31 */   private String apresLienPage = "";
/*  32 */   private int npp = 0;
/*     */   
/*     */   private String[] tableauAffiche;
/*     */   
/*     */   private String[] tableauAfficheDefaut;
/*     */   
/*     */   private int nbTableauAffiche;
/*     */   private boolean premier = false;
/*     */   
/*     */   public void makeTableauAffiche() throws Exception {
/*  42 */     String[] temp = new String[getNbTableauAffiche()];
/*  43 */     for (int i = 0; i < temp.length; i++) {
/*  44 */       temp[i] = getReq().getParameter("colAffiche" + (i + 1));
/*     */     }
/*  46 */     setTableauAffiche(Utilitaire.formerTableauGroupe(temp));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataList(Connection c) throws Exception {
/*  57 */     String recap = getReq().getParameter("recap");
/*  58 */     this.critere.setNomTable(getBase().getNomTable());
/*  59 */     makeCritere();
/*  60 */     if (recap != null && recap.compareToIgnoreCase("checked") == 0) {
/*     */       
/*  62 */       recap = "checked";
/*  63 */       getFormu().setRecapcheck(recap);
/*  64 */       this.rs = getUtilisateur().getDataPage(this.critere, getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), c, this.npp);
/*     */     }
/*     */     else {
/*     */       
/*  68 */       recap = "";
/*  69 */       this.rs = getUtilisateur().getDataPageMaxSansRecap(this.critere, getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), c, this.npp);
/*     */     } 
/*  71 */     setListe((ClassMAPTable[])this.rs.getResultat());
/*     */   }
/*     */   
/*     */   public String getOrdre() {
/*  75 */     return this.ordre;
/*     */   }
/*     */   
/*     */   public void setOrdre(String ordre) {
/*  79 */     this.ordre = ordre;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerDataFormu() throws Exception {
/*  86 */     Connection c = null;
/*     */     try {
/*  88 */       c = (new UtilDB()).GetConn();
/*  89 */       this.formu.getAllData(c);
/*  90 */     } catch (Exception ex) {
/*  91 */       throw ex;
/*     */     } finally {
/*  93 */       if (c != null) {
/*  94 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparerData() throws Exception {
/* 104 */     Connection c = null;
/*     */     try {
/* 106 */       c = (new UtilDB()).GetConn();
/* 107 */       preparerDataList(c);
/* 108 */       this.formu.getAllData(c);
/* 109 */     } catch (Exception ex) {
/* 110 */       throw ex;
/*     */     } finally {
/* 112 */       if (c != null) {
/* 113 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 123 */     Vector<String> colIntv = new Vector();
/* 124 */     Vector<String> valIntv = new Vector();
/* 125 */     Champ[] tempChamp = this.formu.getCrtFormu();
/*     */     
/* 127 */     String temp = "";
/* 128 */     for (int i = 0; i < tempChamp.length; i++) {
/* 129 */       Field f = CGenUtil.getField(getBase(), tempChamp[i].getNom());
/* 130 */       Champ champConfigure = this.formu.getChamp(tempChamp[i].getNom());
/* 131 */       boolean recherchePrecis = (champConfigure != null && champConfigure.isRecherchePrecis());
/* 132 */       if (tempChamp[i].getEstIntervalle() == 1) {
/* 133 */         colIntv.add(tempChamp[i].getNom());
/* 134 */         valIntv.add(getParamSansNull(tempChamp[i].getNom() + "1"));
/* 135 */         valIntv.add(getParamSansNull(tempChamp[i].getNom() + "2"));
/* 136 */       } else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 137 */         String valeurChamp = getReq().getParameter(Utilitaire.remplacerUnderscore(tempChamp[i].getNom()));
/* 138 */         if (valeurChamp != null && valeurChamp.compareTo("") != 0) {
/*     */           
/* 140 */           CGenUtil.setValChamp(getCritere(), f, getParamSansNull(tempChamp[i].getNom()));
/* 141 */           if (recherchePrecis) {
/* 142 */             getCritere().addAttributRecherchePrecis(f.getName());
/*     */           }
/*     */         } 
/*     */       } else {
/* 146 */         String operateur = " like ";
/* 147 */         if (recherchePrecis) {
/* 148 */           operateur = " = ";
/*     */         }
/* 150 */         this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getParamSansNull(tempChamp[i].getNom())) + "'";
/*     */       } 
/*     */     } 
/* 153 */     this.colInt = new String[colIntv.size()];
/* 154 */     colIntv.copyInto((Object[])this.colInt);
/* 155 */     this.valInt = new String[valIntv.size()];
/* 156 */     valIntv.copyInto((Object[])this.valInt);
/* 157 */     if (getReq().getParameter("triCol") != null) {
/* 158 */       this.formu.getChamp("colonne").setValeur(getReq().getParameter("newcol"));
/* 159 */       if (getReq().getParameter("ordre").compareToIgnoreCase("") == 0) {
/* 160 */         this.formu.getChamp("ordre").setValeur("asc");
/* 161 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/* 162 */       } else if (getReq().getParameter("ordre").compareToIgnoreCase("desc") == 0) {
/* 163 */         this.formu.getChamp("ordre").setValeur("asc");
/* 164 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*     */       } else {
/* 166 */         this.formu.getChamp("ordre").setValeur("desc");
/* 167 */         setOrdre(" order by " + getReq().getParameter("newcol") + " desc ");
/*     */       } 
/*     */     } 
/* 170 */     if (this.formu.getChamp("colonne").getValeur() != null && this.formu.getChamp("colonne").getValeur().compareToIgnoreCase("") != 0) {
/* 171 */       setOrdre(" order by " + this.formu.getChamp("colonne").getValeur() + " " + this.formu.getChamp("ordre").getValeur());
/*     */     }
/* 173 */     this.aWhere += getOrdre();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage(String[] libEntete) throws Exception {
/* 181 */     getValeurFormulaire();
/* 182 */     preparerData();
/* 183 */     makeTableauRecap();
/* 184 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString() + "";
/*     */     
/* 186 */     setTableau(new TableauRecherche(getListe(), libEntete, critereLienTab));
/*     */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerObjetPage(ClassMAPTable[] liste, String[] libEntete) throws Exception {
/* 196 */     setListe(liste);
/* 197 */     creerObjetPage(libEntete);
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
/* 208 */     setColSomme(colSom);
/* 209 */     getValeurFormulaire();
/* 210 */     preparerData();
/* 211 */     makeTableauRecap();
/* 212 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*     */     
/* 214 */     String[] enteteAuto = getTableauAffiche();
/* 215 */     if (getTableauAffiche() == null) {
/* 216 */       setTableau(new TableauRecherche(getListe(), libEnteteDefaut, critereLienTab));
/*     */     } else {
/* 218 */       setTableau(new TableauRecherche(getListe(), enteteAuto, critereLienTab));
/*     */     } 
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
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
/*     */   public PageRechercheMultiple(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, int nbAff) throws Exception {
/* 233 */     setBase(o);
/*     */     
/* 235 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 236 */     setReq(req);
/* 237 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/* 238 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*     */     }
/* 240 */     this.formu = new Formulaire();
/* 241 */     this.formu.setObjet(getBase());
/* 242 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/* 243 */     setNbTableauAffiche(nbAff);
/* 244 */     setTableauAfficheDefaut(tabAff);
/* 245 */     makeTableauAffiche();
/* 246 */     this.formu.makeChampTableauAffiche(getNbTableauAffiche(), tabAff);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageRechercheMultiple(ClassMAPTable o, String[] vrt, String[] listInterval, int nbRange) throws Exception {
/* 257 */     setBase(o);
/*     */     
/* 259 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 260 */     this.formu = new Formulaire();
/* 261 */     this.formu.setObjet(getBase());
/* 262 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageRechercheMultiple() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageRechercheMultiple(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange) throws Exception {
/* 280 */     setBase(o);
/*     */     
/* 282 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/* 283 */     setReq(req);
/* 284 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/* 285 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*     */     }
/* 287 */     this.formu = new Formulaire();
/* 288 */     this.formu.setObjet(getBase());
/* 289 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getListe() {
/* 296 */     return this.liste;
/*     */   }
/*     */   
/*     */   public void setListe(ClassMAPTable[] liste) {
/* 300 */     this.liste = liste;
/*     */   }
/*     */   
/*     */   public void setListeTabDet(TableauRecherche listeTabDet) {
/* 304 */     this.listeTabDet = listeTabDet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TableauRecherche getListeTabDet() {
/* 311 */     return this.listeTabDet;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 315 */     this.critere = critere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 322 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setColInt(String[] colInt) {
/* 326 */     this.colInt = colInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getColInt() {
/* 333 */     return this.colInt;
/*     */   }
/*     */   
/*     */   public void setValInt(String[] valInt) {
/* 337 */     this.valInt = valInt;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getValInt() {
/* 344 */     return this.valInt;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRs(ResultatEtSomme rs) {
/* 354 */     this.rs = rs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResultatEtSomme getRs() {
/* 361 */     return this.rs;
/*     */   }
/*     */   
/*     */   public void setNumPage(int numPage) {
/* 365 */     this.numPage = numPage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumPage() {
/* 372 */     int temp = 1;
/* 373 */     String tempS = getParamSansNull("numPag");
/*     */     
/* 375 */     if (tempS == null || tempS.compareToIgnoreCase("") == 0) {
/* 376 */       return this.numPage;
/*     */     }
/* 378 */     temp = Utilitaire.stringToInt(tempS);
/* 379 */     if (temp > 0) {
/* 380 */       return temp;
/*     */     }
/* 382 */     return this.numPage;
/*     */   }
/*     */   
/*     */   public void setColSomme(String[] colSomme) {
/* 386 */     this.colSomme = colSomme;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getColSomme() {
/* 393 */     return this.colSomme;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeTableauRecap() throws Exception {
/* 400 */     String[][] data = (String[][])null;
/* 401 */     String[] entete = null;
/* 402 */     int nbColSomme = 0;
/* 403 */     if (getColSomme() != null) {
/* 404 */       nbColSomme = (getColSomme()).length;
/*     */     }
/* 406 */     entete = new String[nbColSomme + 2];
/* 407 */     data = new String[1][entete.length];
/* 408 */     entete[0] = "";
/* 409 */     data[0][0] = "Total";
/* 410 */     entete[1] = "Nombre";
/* 411 */     data[0][1] = Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[nbColSomme]);
/* 412 */     for (int i = 0; i < nbColSomme; i++) {
/* 413 */       data[0][i + 2] = Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[i]));
/* 414 */       entete[i + 2] = "Somme de " + String.valueOf(getColSomme()[i]);
/*     */     } 
/* 416 */     TableauRecherche t = new TableauRecherche(data, entete);
/* 417 */     t.setTitre("RECAPITULATION");
/* 418 */     setTableauRecap(t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNombrePage() {
/* 425 */     return Utilitaire.calculNbPage(this.rs.getSommeEtNombre()[getNombreColonneSomme()], getNpp());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNombreColonneSomme() {
/* 432 */     int nbColSomme = 0;
/* 433 */     if (getColSomme() != null) {
/* 434 */       nbColSomme = (getColSomme()).length;
/*     */     }
/* 436 */     return nbColSomme;
/*     */   }
/*     */   
/*     */   public boolean getPremier() {
/* 440 */     return this.premier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBasPage() {
/* 450 */     String retour = "";
/* 451 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center width='100%'>";
/* 452 */     retour = retour + "<tr><td height=25><b>Nombre de r&eacute;sultat :</b> " + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[getNombreColonneSomme()]) + "</td><td align='right'><strong>page</strong> " + getNumPage() + " <b>sur</b> " + getNombrePage() + "</td>";
/* 453 */     retour = retour + "</tr>";
/* 454 */     retour = retour + "<tr>";
/* 455 */     retour = retour + "<td width=50% valign='top' height=25>";
/* 456 */     if (getNumPage() > 1) {
/* 457 */       retour = retour + "<a href=" + getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getApresLienPage() + this.formu.getListeCritereString() + ">&lt;&lt;Page pr&eacute;c&eacute;dente</a>";
/*     */     }
/* 459 */     retour = retour + "</td>";
/* 460 */     retour = retour + "<td width=50% align=right>";
/* 461 */     if (getNumPage() < getNombrePage()) {
/* 462 */       retour = retour + "<a href=" + getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getApresLienPage() + this.formu.getListeCritereString() + ">Page suivante&gt;&gt;</a>";
/*     */     }
/* 464 */     retour = retour + "</td>";
/* 465 */     retour = retour + "</tr>";
/* 466 */     retour = retour + "</table>";
/* 467 */     retour = retour + getDownloadForm();
/* 468 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBasPagee() {
/* 478 */     String retour = "";
/* 479 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center width='100%'>";
/* 480 */     retour = retour + "<tr><td height=25><b>Nombre de r&eacute;sultat :</b> " + Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[getNombreColonneSomme()])) + "</td><td align='right'><strong>page</strong> " + getNumPage() + " <b>sur</b> " + getNombrePage() + "</td>";
/* 481 */     retour = retour + "</tr>";
/* 482 */     retour = retour + "<tr>";
/* 483 */     retour = retour + "<td width=50% valign='top' height=25>";
/* 484 */     if (getNumPage() > 1) {
/* 485 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getApresLienPage() + "&champReturn=etudiant>&lt;&lt;Page pr&eacute;c&eacute;dente</a>";
/*     */     }
/* 487 */     retour = retour + "</td>";
/* 488 */     retour = retour + "<td width=50% align=right>";
/* 489 */     if (getNumPage() < getNombrePage()) {
/* 490 */       retour = retour + "<a href=" + getApres() + "?a=1" + this.formu.getListeCritereString() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getApresLienPage() + "&champReturn=etudiant>Page suivante&gt;&gt;</a>";
/*     */     }
/* 492 */     retour = retour + "</td>";
/* 493 */     retour = retour + "</tr>";
/* 494 */     retour = retour + "</table>";
/* 495 */     return retour;
/*     */   }
/*     */   
/*     */   public void setApres(String apres) {
/* 499 */     this.apres = apres;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getApres() {
/* 506 */     return this.apres;
/*     */   }
/*     */   
/*     */   public String getAWhere() {
/* 510 */     return this.aWhere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAWhere(String aWhere) {
/* 517 */     this.aWhere = aWhere;
/*     */   }
/*     */   
/*     */   public void setApresLienPage(String apresLienPage) {
/* 521 */     this.apresLienPage = apresLienPage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getApresLienPage() {
/* 528 */     return this.apresLienPage;
/*     */   }
/*     */   
/*     */   public void setNpp(int npp) {
/* 532 */     this.npp = npp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNpp() {
/* 539 */     return this.npp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getTableauAffiche() {
/* 546 */     if (this.tableauAffiche == null || this.tableauAffiche.length == 0) {
/* 547 */       return this.tableauAfficheDefaut;
/*     */     }
/* 549 */     return this.tableauAffiche;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getTableauAfficheDefaut() {
/* 557 */     return this.tableauAfficheDefaut;
/*     */   }
/*     */   
/*     */   public void setTableauAfficheDefaut(String[] tableauAfficheDefaut) {
/* 561 */     this.tableauAfficheDefaut = tableauAfficheDefaut;
/*     */   }
/*     */   
/*     */   public void setTableauAffiche(String[] tableauAffiche) {
/* 565 */     this.tableauAffiche = tableauAffiche;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNbTableauAffiche() {
/* 572 */     return this.nbTableauAffiche;
/*     */   }
/*     */   
/*     */   public void setNbTableauAffiche(int nbTableauAffiche) {
/* 576 */     this.nbTableauAffiche = nbTableauAffiche;
/*     */   }
/*     */   public void setPremier(boolean premier) {
/* 579 */     this.premier = premier;
/*     */   }
/*     */   
/*     */   public boolean isPremier() {
/* 583 */     return this.premier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDownloadForm() {
/* 591 */     String tab = "";
/* 592 */     String tab1 = "";
/*     */     try {
/* 594 */       tab = getTableau().getHtml();
/* 595 */       tab1 = getTableau().getHtmlPDF();
/* 596 */     } catch (Exception e) {
/* 597 */       e.printStackTrace();
/*     */     } 
/* 599 */     String temp = "";
/* 600 */     temp = temp + "<div class='row'>";
/* 601 */     temp = temp + "<div class='row col-md-12'>";
/* 602 */     temp = temp + "<div class='box box-primary box-solid collapsed-box'>";
/* 603 */     temp = temp + "<div class='box-header with-border'>";
/* 604 */     temp = temp + "<h3 class='box-title'>Exporter</h3>";
/* 605 */     temp = temp + "<div class='box-tools pull-right'><button data-original-title='Collapse' class='btn btn-box-tool' data-widget='collapse' data-toggle='tooltip' title=''><i class='fa fa-plus'></i></button> </div>";
/* 606 */     temp = temp + "</div>";
/* 607 */     temp = temp + "<div class='box-body'>";
/* 608 */     temp = temp + "<form action=\"../download\" method=\"post\">";
/* 609 */     temp = temp + "<table id='export'>";
/* 610 */     temp = temp + "<tr>";
/* 611 */     temp = temp + "<th colspan='4'><h3 class='box-title'>Format</h3></th>";
/* 612 */     temp = temp + "<th colspan='2'><h3 class='box-title'>Donn&eacute;es &agrave; exporter</h3></th>";
/* 613 */     temp = temp + "<th></th>";
/* 614 */     temp = temp + "</tr>";
/* 615 */     temp = temp + "<tr>";
/* 616 */     temp = temp + "<td>";
/* 617 */     temp = temp + "<img src='../dist/img/csv_text.png'>";
/* 618 */     temp = temp + "<input type='radio' name='ext' value='csv' checked='checked' />";
/* 619 */     temp = temp + "</td>";
/* 620 */     temp = temp + "<td>";
/* 621 */     temp = temp + "<img src='../dist/img/file_xls.png'>";
/* 622 */     temp = temp + "<input type='radio' name='ext' value='xls' />";
/* 623 */     temp = temp + "</td>";
/* 624 */     temp = temp + "<td>";
/* 625 */     temp = temp + "<img src='../dist/img/file_xml.png'>";
/* 626 */     temp = temp + "<input type='radio' name='ext' value='xml' />";
/* 627 */     temp = temp + "</td>";
/* 628 */     temp = temp + "<td>";
/* 629 */     temp = temp + "<img src='../dist/img/file_pdf.png'>";
/* 630 */     temp = temp + "<input type='radio' name='ext' value='pdf' />";
/* 631 */     temp = temp + "</td>";
/* 632 */     temp = temp + "<td>";
/* 633 */     temp = temp + "<label for='donnee'>Page En Cours </label>";
/* 634 */     temp = temp + "<input type='radio' name='donnee' value=\"0\" checked='checked' />";
/* 635 */     temp = temp + "</td>";
/* 636 */     temp = temp + "<td>";
/* 637 */     temp = temp + "<label for='donnee'>Toutes </label>";
/* 638 */     temp = temp + "<input type='radio' name='donnee' value=\"1\" />";
/* 639 */     temp = temp + "</td>";
/* 640 */     temp = temp + "<td>";
/* 641 */     if (getTableau().getExpxml() != null) {
/* 642 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + getTableau().getExpxml().replace('"', '*') + "\" />";
/* 643 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 644 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + getAWhere().replace('"', '\'') + "\" />";
/* 645 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*') + "\" />";
/*     */     } 
/* 647 */     temp = temp + "<input type='submit' value='Exporter' class='btn btn-default' />";
/* 648 */     temp = temp + "</td>";
/* 649 */     temp = temp + "</tr>";
/* 650 */     temp = temp + "</table>";
/* 651 */     temp = temp + "</form>";
/* 652 */     temp = temp + "</div>";
/* 653 */     temp = temp + "</div>";
/* 654 */     temp = temp + "</div>";
/* 655 */     temp = temp + "</div>";
/* 656 */     return temp;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageRechercheMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */