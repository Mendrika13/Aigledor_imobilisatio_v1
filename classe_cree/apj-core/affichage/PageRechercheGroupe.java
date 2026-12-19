/*      */ package affichage;
/*      */ 
/*      */ import bean.AnalyseLien;
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ListeColonneTable;
/*      */ import bean.ResultatEtSomme;
/*      */ import bean.ValeurEtiquette;
/*      */ import com.google.gson.Gson;
/*      */ import constante.ConstanteAffichage;
/*      */ import java.lang.reflect.Field;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Enumeration;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.Set;
/*      */ import java.util.TreeMap;
/*      */ import java.util.Vector;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import org.apache.commons.lang3.StringEscapeUtils;
/*      */ import utilitaire.UtilDB;
/*      */ import utilitaire.Utilitaire;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PageRechercheGroupe
/*      */   extends Page
/*      */ {
/*      */   private TableauRecherche listeTabDet;
/*      */   private ClassMAPTable[] liste;
/*      */   private ClassMAPTable critere;
/*      */   private String[] colInt;
/*      */   private String[] valInt;
/*      */   private ResultatEtSomme rs;
/*   59 */   private int numPage = 1;
/*      */   private String[] colSomme;
/*      */   private String apres;
/*   62 */   private String aWhere = "";
/*   63 */   private String apresLienPage = "";
/*      */   private String[] colGroupe;
/*      */   private String[] sommeGroupe;
/*   66 */   private String ordre = "";
/*   67 */   private int nbColGroupe = 2;
/*   68 */   private int nbLigneGroupe = 2;
/*   69 */   private int nbSommeGrp = 2;
/*      */   private String[] colGroupeDefaut;
/*      */   private String[] sommeGroupeDefaut;
/*   72 */   private int npp = 0;
/*      */   
/*      */   private String[] listeColonneMoyenne;
/*      */   private String[] pourcentage;
/*      */   private double[][] pourc;
/*      */   private boolean premier = false;
/*      */   private Liste count;
/*      */   private PageInsert insertLienAnalyse;
/*      */   private String[] ligneGroupe;
/*      */   private ClassMAPTable[] dataM1;
/*      */   String nbObject;
/*      */   private boolean tableauRecapDirecte = false;
/*      */   private LinkedHashMap<String, String[]> rubriquesAnalyse;
/*      */   private String[] colonnesSommeAutorisees;
/*      */   private String[] colonnesDnDVisibles;
/*   87 */   private String identifiantFormulaire = "analyse";
/*      */   private boolean afficherDnDAutomatique = true;
/*      */   
/*      */   public LinkedHashMap<String, String[]> getRubriquesAnalyse() {
/*   91 */     return this.rubriquesAnalyse;
/*      */   }
/*      */   
/*      */   public void setRubriquesAnalyse(LinkedHashMap<String, String[]> rubriquesAnalyse) {
/*   95 */     this.rubriquesAnalyse = rubriquesAnalyse;
/*      */   }
/*      */   
/*      */   public String[] getColonnesSommeAutorisees() {
/*   99 */     return this.colonnesSommeAutorisees;
/*      */   }
/*      */   
/*      */   public void setColonnesSommeAutorisees(String[] colonnesSommeAutorisees) {
/*  103 */     this.colonnesSommeAutorisees = colonnesSommeAutorisees;
/*      */   }
/*      */   
/*      */   public String[] getColonnesDnDVisibles() {
/*  107 */     return this.colonnesDnDVisibles;
/*      */   }
/*      */   
/*      */   public void setColonnesDnDVisibles(String[] colonnesDnDVisibles) {
/*  111 */     this.colonnesDnDVisibles = colonnesDnDVisibles;
/*      */   }
/*      */   
/*      */   public String getIdentifiantFormulaire() {
/*  115 */     return this.identifiantFormulaire;
/*      */   }
/*      */   
/*      */   public void setIdentifiantFormulaire(String identifiantFormulaire) {
/*  119 */     this.identifiantFormulaire = identifiantFormulaire;
/*      */   }
/*      */   
/*      */   public boolean isAfficherDnDAutomatique() {
/*  123 */     return this.afficherDnDAutomatique;
/*      */   }
/*      */   
/*      */   public void setAfficherDnDAutomatique(boolean afficherDnDAutomatique) {
/*  127 */     this.afficherDnDAutomatique = afficherDnDAutomatique;
/*      */   }
/*      */   
/*      */   public PageRechercheGroupe() {}
/*      */   
/*      */   public ClassMAPTable[] getDataM1() {
/*  133 */     return this.dataM1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDataM1(ClassMAPTable[] dataM1) {
/*  139 */     this.dataM1 = dataM1;
/*      */   }
/*      */   
/*      */   public PageInsert getInsertLienAnalyse() {
/*  143 */     return this.insertLienAnalyse;
/*      */   }
/*      */   
/*      */   public void setInsertLienAnalyse(PageInsert insertLienAnalyse) {
/*  147 */     this.insertLienAnalyse = insertLienAnalyse;
/*      */   }
/*      */   public String getNbObject() {
/*  150 */     return (this.nbObject == null) ? "" : this.nbObject;
/*      */   }
/*      */   
/*      */   public void setNbObject(String nbObject) {
/*  154 */     this.nbObject = nbObject;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataList(Connection c) throws Exception {
/*  164 */     this.critere.setNomTable(getBase().getNomTable());
/*  165 */     if (getSommeGroupe() != null) {
/*  166 */       bean.Champ[] champs = ListeColonneTable.getFromListe(getBase(), null);
/*  167 */       Map<String, bean.Champ> champMap = new HashMap<>();
/*  168 */       if (champs != null) {
/*  169 */         for (bean.Champ ch : champs) {
/*  170 */           if (ch != null && ch.getNomColonne() != null) {
/*  171 */             champMap.put(ch.getNomColonne().toLowerCase(Locale.ROOT), ch);
/*      */           }
/*      */         } 
/*      */       }
/*  175 */       for (String sCol : getSommeGroupe()) {
/*  176 */         if (sCol != null && !sCol.trim().isEmpty() && !sCol.equals("-")) {
/*  177 */           bean.Champ ch = champMap.get(sCol.trim().toLowerCase(Locale.ROOT));
/*  178 */           if (ch != null && !Utilitaire.isChampNumerique(ch)) {
/*  179 */             String libelle = ch.getLibelleAfficheAnnotation();
/*  180 */             throw new Exception("Erreur durant la recherche groupÃ©e : Impossible de sommer le champ non numÃ©rique '" + libelle + "'.");
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*  185 */     makeCritere();
/*  186 */     if (this.premier == true) {
/*  187 */       this.rs = new ResultatEtSomme();
/*  188 */       this.rs.initialise(getColSomme());
/*      */     } else {
/*      */       
/*  191 */       String req = getAWhere();
/*  192 */       String motsClesss = getReq().getParameter("motsclesss");
/*  193 */       if (ListeColonneTable.getChamp(getBase(), "motsClesss") != null && motsClesss != null && motsClesss.compareToIgnoreCase("") != 0 && motsClesss.compareToIgnoreCase("null") != 0) {
/*  194 */         req = " and upper(motsclesss) like upper('%" + motsClesss + "%')" + req;
/*  195 */         this.critere.setMotsClesss(motsClesss);
/*      */       } else {
/*  197 */         req = PageRecherche.construireClauseMotsCles(getBase(), null, motsClesss) + req;
/*  198 */         if (motsClesss != null && !motsClesss.trim().isEmpty()) {
/*  199 */           this.critere.setMotsClesss(motsClesss);
/*      */         }
/*      */       } 
/*  202 */       this.rs = getUtilisateur().getDataPageGroupe(this.critere, getColGroupe(), getSommeGroupe(), getColInt(), getValInt(), getNumPage(), req, getColSomme(), getOrdre(), c, this.npp);
/*      */     } 
/*      */     
/*  205 */     ClassMAPTable[] listeVal = (ClassMAPTable[])this.rs.getResultat();
/*  206 */     setRs(this.rs);
/*  207 */     setListe(listeVal);
/*      */   }
/*      */   
/*      */   public void calculPourcentage(ResultatEtSomme rs, ClassMAPTable[] listeVal, Connection c) throws Exception {
/*  211 */     ClassMAPTable[] liste = (ClassMAPTable[])CGenUtil.rechercher(getBase(), null, null, c, "");
/*  212 */     this.pourc = new double[(getPourcentage()).length][listeVal.length];
/*  213 */     for (int iCol = 0; iCol < (getPourcentage()).length; iCol++) {
/*  214 */       for (int iLigne = 0; iLigne < listeVal.length; iLigne++) {
/*  215 */         double valeur = Double.parseDouble(CGenUtil.getValeurFieldByMethod(listeVal[iLigne], getPourcentage()[iCol]).toString());
/*  216 */         if ((getSommeGroupe()).length != 0 && getPourcentage()[iCol].compareToIgnoreCase("nombrepargroupe") != 0) {
/*  217 */           int k = 0;
/*  218 */           for (k = 0; k < (getSommeGroupe()).length && 
/*  219 */             getSommeGroupe()[k].compareTo(getPourcentage()[iCol]) != 0; k++);
/*      */ 
/*      */ 
/*      */           
/*  223 */           this.pourc[iCol][iLigne] = valeur * 100.0D / rs.getSommeEtNombre()[k];
/*      */         } else {
/*  225 */           this.pourc[iCol][iLigne] = valeur * 100.0D / liste.length;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataFormu() throws Exception {
/*  235 */     Connection c = null;
/*      */     try {
/*  237 */       c = (new UtilDB()).GetConn();
/*  238 */       this.formu.getAllData(c);
/*  239 */     } catch (Exception ex) {
/*  240 */       throw ex;
/*      */     } finally {
/*  242 */       if (c != null) {
/*  243 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerData() throws Exception {
/*  253 */     preparerData((Connection)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerData(Connection con) throws Exception {
/*  261 */     boolean estOuvert = false;
/*  262 */     Connection c = null;
/*  263 */     if (con != null) {
/*      */       
/*  265 */       c = con;
/*  266 */       estOuvert = true;
/*      */     } 
/*      */     try {
/*  269 */       if (!estOuvert) c = (new UtilDB()).GetConn(); 
/*  270 */       preparerDataList(c);
/*  271 */       if (!getIsGraphe()) this.formu.getAllData(c); 
/*  272 */       getReq().getSession().setAttribute("critere", getCritere());
/*  273 */     } catch (Exception ex) {
/*  274 */       throw ex;
/*      */     } finally {
/*  276 */       if (c != null && !estOuvert) {
/*  277 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeCritere() throws Exception {
/*  287 */     Vector<String> colIntv = new Vector();
/*  288 */     Vector<String> valIntv = new Vector();
/*  289 */     Champ[] tempChamp = this.formu.getCrtFormu();
/*  290 */     for (int i = 0; i < tempChamp.length; i++) {
/*  291 */       Field f = CGenUtil.getField(getBase(), tempChamp[i].getNom());
/*  292 */       Champ champConfigure = this.formu.getChamp(tempChamp[i].getNom());
/*  293 */       boolean recherchePrecis = (champConfigure != null && champConfigure.isRecherchePrecis());
/*  294 */       if (tempChamp[i].getEstIntervalle() == 1) {
/*  295 */         colIntv.add(tempChamp[i].getNom());
/*      */         
/*  297 */         if ((getParamSansNull(tempChamp[i].getNom() + "1") == null || getParamSansNull(tempChamp[i].getNom() + "1").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "1") != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  299 */           valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut());
/*      */         } else {
/*  301 */           valIntv.add(getParamSansNull(tempChamp[i].getNom() + "1"));
/*  302 */         }  if ((getParamSansNull(tempChamp[i].getNom() + "2") == null || getParamSansNull(tempChamp[i].getNom() + "2").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "2") != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut().compareToIgnoreCase("") != 0)
/*      */         
/*  304 */         { valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut()); }
/*      */         else
/*  306 */         { valIntv.add(getParamSansNull(tempChamp[i].getNom() + "2")); } 
/*  307 */       } else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*      */         
/*  309 */         if ((getParamSansNull(tempChamp[i].getNom()) == null || getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  311 */           CGenUtil.setValChamp(getCritere(), f, getFormu().getChamp(tempChamp[i].getNom()).getValeur());
/*  312 */           if (recherchePrecis) {
/*  313 */             getCritere().addAttributRecherchePrecis(f.getName());
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/*  318 */           String valeurChamp = getReq().getParameter(Utilitaire.remplacerUnderscore(tempChamp[i].getNom()));
/*  319 */           if (valeurChamp != null && valeurChamp.compareTo("") != 0) {
/*  320 */             CGenUtil.setValChamp(getCritere(), f, getParamSansNull(tempChamp[i].getNom()));
/*  321 */             if (recherchePrecis) {
/*  322 */               getCritere().addAttributRecherchePrecis(f.getName());
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } else {
/*      */         
/*  328 */         String operateur = " like ";
/*  329 */         if (recherchePrecis) {
/*  330 */           operateur = " = ";
/*      */         }
/*  332 */         if ((getParamSansNull(tempChamp[i].getNom()) == null || getParamSansNull(tempChamp[i].getNom()).compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*  333 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getFormu().getChamp(tempChamp[i].getNom()).getValeur()) + "'";
/*      */         } else {
/*  335 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getParamSansNull(tempChamp[i].getNom())) + "'";
/*      */         } 
/*      */       } 
/*      */     } 
/*  339 */     this.colInt = new String[colIntv.size()];
/*  340 */     colIntv.copyInto((Object[])this.colInt);
/*  341 */     this.valInt = new String[valIntv.size()];
/*  342 */     valIntv.copyInto((Object[])this.valInt);
/*  343 */     if (getReq().getParameter("triCol") != null) {
/*  344 */       this.formu.getChamp("colonne").setValeur(getReq().getParameter("newcol"));
/*  345 */       if (getReq().getParameter("ordre").compareToIgnoreCase("") == 0) {
/*  346 */         this.formu.getChamp("ordre").setValeur("asc");
/*  347 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*  348 */       } else if (getReq().getParameter("ordre").compareToIgnoreCase("desc") == 0) {
/*  349 */         this.formu.getChamp("ordre").setValeur("asc");
/*  350 */         setOrdre(" order by " + getReq().getParameter("newcol") + " asc ");
/*      */       } else {
/*  352 */         this.formu.getChamp("ordre").setValeur("desc");
/*  353 */         setOrdre(" order by " + getReq().getParameter("newcol") + " desc ");
/*      */       } 
/*  355 */     } else if (this.formu.getChamp("colonne").getValeur() != null && this.formu.getChamp("ordre").getValeur().compareToIgnoreCase("-") != 0 && this.formu.getChamp("colonne").getValeur().compareToIgnoreCase("") != 0 && 
/*  356 */       Utilitaire.estIlDedans(this.formu.getChamp("colonne").getValeur(), Utilitaire.concatener(getColGroupe(), getColSomme())) != -1) {
/*  357 */       setOrdre(" order by " + this.formu.getChamp("colonne").getValeur() + " " + this.formu.getChamp("ordre").getValeur());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeCritereMultiple() throws Exception {
/*  367 */     Vector<String> colIntv = new Vector();
/*  368 */     Vector<String> valIntv = new Vector();
/*  369 */     Champ[] tempChamp = this.formu.getCrtFormu();
/*  370 */     for (int i = 0; i < tempChamp.length; i++) {
/*  371 */       Field f = CGenUtil.getField(getBase(), tempChamp[i].getNom());
/*  372 */       Champ champConfigure = this.formu.getChamp(tempChamp[i].getNom());
/*  373 */       boolean recherchePrecis = (champConfigure != null && champConfigure.isRecherchePrecis());
/*  374 */       if (tempChamp[i].getEstIntervalle() == 1) {
/*  375 */         colIntv.add(tempChamp[i].getNom());
/*      */         
/*  377 */         if ((getParamSansNull(tempChamp[i].getNom() + "1") == null || getParamSansNull(tempChamp[i].getNom() + "1").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "1") != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  379 */           valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "1").getDefaut());
/*      */         } else {
/*  381 */           valIntv.add(getParamSansNull(tempChamp[i].getNom() + "1"));
/*  382 */         }  if ((getParamSansNull(tempChamp[i].getNom() + "2") == null || getParamSansNull(tempChamp[i].getNom() + "2").compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom() + "2") != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut().compareToIgnoreCase("") != 0)
/*      */         
/*  384 */         { valIntv.add(getFormu().getChamp(tempChamp[i].getNom() + "2").getDefaut()); }
/*      */         else
/*  386 */         { valIntv.add(getParamSansNull(tempChamp[i].getNom() + "2")); } 
/*  387 */       } else if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  388 */         String temp = getReq().getParameter(Utilitaire.remplacerUnderscore(tempChamp[i].getNom()));
/*      */         
/*  390 */         if ((temp == null || temp.compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*      */           
/*  392 */           CGenUtil.setValChamp(getCritere(), f, getFormu().getChamp(tempChamp[i].getNom()).getValeur());
/*  393 */           if (recherchePrecis) {
/*  394 */             getCritere().addAttributRecherchePrecis(f.getName());
/*      */           }
/*      */         }
/*  397 */         else if (temp != null && temp.compareToIgnoreCase("") != 0) {
/*  398 */           CGenUtil.setValChamp(getCritere(), f, getParamSansNullMultiple(tempChamp[i].getNom()));
/*  399 */           if (recherchePrecis) {
/*  400 */             getCritere().addAttributRecherchePrecis(f.getName());
/*      */           }
/*      */         } 
/*      */       } else {
/*      */         
/*  405 */         String operateur = " like ";
/*  406 */         if (recherchePrecis) {
/*  407 */           operateur = " = ";
/*      */         }
/*  409 */         if ((getParamSansNullMultiple(tempChamp[i].getNom()) == null || getParamSansNullMultiple(tempChamp[i].getNom()).compareToIgnoreCase("") == 0) && getFormu().getChamp(tempChamp[i].getNom()) != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut() != null && getFormu().getChamp(tempChamp[i].getNom()).getDefaut().compareToIgnoreCase("") != 0) {
/*  410 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getFormu().getChamp(tempChamp[i].getNom()).getValeur()) + "'";
/*      */         } else {
/*  412 */           this.aWhere += " and " + f.getName() + operateur + "'" + Utilitaire.getValeurNonNull(getParamSansNullMultiple(tempChamp[i].getNom())) + "'";
/*      */         } 
/*      */       } 
/*  415 */     }  this.colInt = new String[colIntv.size()];
/*  416 */     colIntv.copyInto((Object[])this.colInt);
/*  417 */     this.valInt = new String[valIntv.size()];
/*  418 */     valIntv.copyInto((Object[])this.valInt);
/*  419 */     if (this.formu.getChamp("colonne").getValeur() != null && this.formu.getChamp("colonne").getValeur().compareToIgnoreCase("") != 0) {
/*  420 */       this.ordre += " order by " + this.formu.getChamp("colonne").getValeur() + " " + this.formu.getChamp("ordre").getValeur();
/*      */     }
/*      */   }
/*      */   
/*      */   private void setAnalyseLien() throws Exception {
/*  425 */     AnalyseLien crit = new AnalyseLien();
/*  426 */     crit.setNomTable("analyselien");
/*  427 */     int idUser = getUtilisateur().getUser().getRefuser();
/*  428 */     crit.setIdUtilisateur(idUser);
/*  429 */     crit.setPage(getPathPage());
/*  430 */     AnalyseLien[] liens = (AnalyseLien[])CGenUtil.rechercher((ClassMAPTable)crit, null, null, " and idutilisateur=" + idUser);
/*  431 */     getFormu().setLiens(liens);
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
/*      */   public void creerObjetPage() throws Exception {
/*  444 */     getValeurFormulaire();
/*      */     
/*  446 */     preparerData();
/*      */     
/*  448 */     makeTableauRecap();
/*      */     
/*  450 */     makeInsertLienModal();
/*      */     
/*  452 */     String[] enteteAuto = Utilitaire.ajouterTableauString(getColGroupe(), getSommeGroupe());
/*  453 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  455 */     ClassMAPTable crt = getCritere();
/*  456 */     Field[] listF = crt.getClass().getDeclaredFields();
/*  457 */     setTableau(new TableauRecherche(getListe(), enteteAuto, critereLienTab, listF));
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
/*  458 */     makePagination();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeInsertLienModal() throws Exception {
/*      */     try {
/*  467 */       AnalyseLien analyselien = new AnalyseLien();
/*  468 */       analyselien.setNomTable("analyselien");
/*  469 */       String lienAnalyse = getLien() + "?" + getReq().getQueryString();
/*      */       
/*  471 */       PageInsert pageinsertModal = new PageInsert((ClassMAPTable)analyselien, getReq(), getUtilisateur());
/*  472 */       pageinsertModal.setLien(getLien());
/*  473 */       pageinsertModal.getFormu().getChamp("lien").setDefaut(lienAnalyse);
/*  474 */       pageinsertModal.getFormu().getChamp("lien").setAutre("readonly");
/*  475 */       pageinsertModal.getFormu().getChamp("idUtilisateur").setDefaut("" + getUtilisateur().getUser().getRefuser());
/*  476 */       pageinsertModal.getFormu().getChamp("idUtilisateur").setAutre("readonly");
/*  477 */       pageinsertModal.getFormu().getChamp("idUtilisateur").setLibelle("Reference");
/*  478 */       pageinsertModal.getFormu().getChamp("page").setDefaut(getPathPage());
/*  479 */       pageinsertModal.getFormu().getChamp("page").setAutre("readonly");
/*  480 */       pageinsertModal.getFormu().getChamp("page").setLibelle("lien de la page");
/*      */       
/*  482 */       setInsertLienAnalyse(pageinsertModal);
/*      */     }
/*  484 */     catch (Exception e) {
/*      */       
/*  486 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String getInsertLienModal() throws Exception {
/*  492 */     PageInsert analyselien = getInsertLienAnalyse();
/*      */     
/*  494 */     String ret = "<div class='modal fade' id='saveLienModal' tabindex='-1' role='dialog' aria-labelledby='myModalLabel' aria-hidden='true'>";
/*  495 */     ret = ret + "<div class='modal-dialog'>";
/*  496 */     ret = ret + " <div class='modal-content'>";
/*  497 */     ret = ret + " <div class='modal-header'>";
/*  498 */     ret = ret + " <button type='button' class='close' data-dismiss='modal' aria-label='Close'><span aria-hidden='true'>&times;</span></button>";
/*  499 */     ret = ret + " <h4 class='modal-title' id='myModalLabel'>Analyse Lien insertion</h4>";
/*  500 */     ret = ret + "</div>";
/*  501 */     ret = ret + "<div class='modal-body'>";
/*  502 */     ret = ret + "<form action='" + analyselien.getLien() + "?but=apresTarif.jsp' method='post'  name='diplome' id='diplome'  data-parsley-validate>";
/*  503 */     analyselien.getFormu().makeHtmlInsertTabIndex();
/*  504 */     ret = ret + analyselien.getFormu().getHtmlInsert();
/*  505 */     ret = ret + "<input name='acte' type='hidden' id='nature' value='insert'>";
/*  506 */     ret = ret + "<input name='bute' type='hidden' id='bute' value='" + getPathPage() + "'>";
/*  507 */     ret = ret + "<input name='classe' type='hidden' id='classe' value='bean.AnalyseLien'>";
/*  508 */     ret = ret + "</form>";
/*  509 */     ret = ret + "</div>";
/*  510 */     ret = ret + "</div>";
/*  511 */     ret = ret + "</div>";
/*  512 */     ret = ret + "</div>";
/*  513 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void creerObjetPage(ClassMAPTable[] liste) throws Exception {
/*  522 */     setListe(liste);
/*  523 */     creerObjetPage();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void creerObjetPage(String[] colGroupe) throws Exception {
/*  531 */     creerObjetPage();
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
/*      */   public void creerObjetPagePourc() throws Exception {
/*  544 */     getValeurFormulaire();
/*      */     
/*  546 */     preparerData();
/*      */     
/*  548 */     makeTableauRecap();
/*  549 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  551 */     String[] enteteAuto = Utilitaire.ajouterTableauString(getColGroupe(), getSommeGroupe());
/*  552 */     String[] enteteNombre = { "nombrepargroupe" };
/*  553 */     enteteAuto = Utilitaire.ajouterTableauString(enteteAuto, enteteNombre);
/*  554 */     ClassMAPTable crt = getCritere();
/*  555 */     Field[] listF = crt.getClass().getDeclaredFields();
/*      */     
/*  557 */     setTableau(new TableauRecherche(getListe(), enteteAuto, getPourcentage(), getPourc(), critereLienTab, listF));
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataListMultiple(Connection c) throws Exception {
/*  567 */     this.critere.setNomTable(getBase().getNomTable());
/*  568 */     makeCritereMultiple();
/*  569 */     if (this.premier == true) {
/*  570 */       this.rs = new ResultatEtSomme();
/*  571 */       this.rs.initialise(getColSomme());
/*      */     } else {
/*  573 */       this.rs = getUtilisateur().getDataPageGroupeMultiple(this.critere, getColGroupe(), getSommeGroupe(), getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), getOrdre(), c, this.npp);
/*      */     } 
/*      */     
/*  576 */     setListe((ClassMAPTable[])this.rs.getResultat());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataListMultiple(String count, Connection c) throws Exception {
/*  585 */     this.critere.setNomTable(getBase().getNomTable());
/*  586 */     makeCritereMultiple();
/*  587 */     if (this.premier == true) {
/*  588 */       this.rs = new ResultatEtSomme();
/*  589 */       this.rs.initialise(getColSomme());
/*      */     } else {
/*  591 */       this.rs = getUtilisateur().getDataPageGroupeMultiple(this.critere, getColGroupe(), getSommeGroupe(), getColInt(), getValInt(), getNumPage(), getAWhere(), getColSomme(), getOrdre(), c, this.npp, count);
/*      */     } 
/*      */     
/*  594 */     setListe((ClassMAPTable[])this.rs.getResultat());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataMultiple() throws Exception {
/*  602 */     Connection c = null;
/*      */     try {
/*  604 */       c = (new UtilDB()).GetConn();
/*  605 */       preparerDataListMultiple(c);
/*  606 */       this.formu.getAllData(c);
/*  607 */       getReq().getSession().setAttribute("critere", getCritere());
/*  608 */     } catch (Exception ex) {
/*  609 */       throw ex;
/*      */     } finally {
/*  611 */       if (c != null) {
/*  612 */         c.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void preparerDataMultiple(String count) throws Exception {
/*  622 */     Connection c = null;
/*      */     try {
/*  624 */       c = (new UtilDB()).GetConn();
/*  625 */       preparerDataListMultiple(count, c);
/*  626 */       this.formu.getAllData(c);
/*  627 */       getReq().getSession().setAttribute("critere", getCritere());
/*  628 */     } catch (Exception ex) {
/*  629 */       throw ex;
/*      */     } finally {
/*  631 */       if (c != null) {
/*  632 */         c.close();
/*      */       }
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
/*      */   public void creerObjetPagePourcMultiple() throws Exception {
/*  648 */     getValeurFormulaireMultiple();
/*      */     
/*  650 */     preparerDataMultiple();
/*      */     
/*  652 */     makeTableauRecap();
/*  653 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  655 */     String[] enteteAuto = Utilitaire.ajouterTableauString(getColGroupe(), getSommeGroupe());
/*  656 */     String[] enteteNombre = { "nombrepargroupe" };
/*  657 */     enteteAuto = Utilitaire.ajouterTableauString(enteteAuto, enteteNombre);
/*  658 */     ClassMAPTable crt = getCritere();
/*  659 */     Field[] listF = crt.getClass().getDeclaredFields();
/*  660 */     setTableau(new TableauRecherche(getListe(), enteteAuto, getPourcentage(), getPourc(), critereLienTab, listF));
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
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
/*      */   public void creerObjetPagePourcMultiple(String count) throws Exception {
/*  675 */     getValeurFormulaireMultiple();
/*      */     
/*  677 */     preparerDataMultiple(count);
/*      */     
/*  679 */     makeTableauRecap();
/*  680 */     String critereLienTab = "<a href=" + getLien() + "?but=" + getApres() + "&numPag=1" + getApresLienPage() + this.formu.getListeCritereString();
/*      */     
/*  682 */     String[] enteteAuto = Utilitaire.ajouterTableauString(getColGroupe(), getSommeGroupe());
/*  683 */     String[] enteteNombre = { "nombrepargroupe" };
/*  684 */     enteteAuto = Utilitaire.ajouterTableauString(enteteAuto, enteteNombre);
/*  685 */     ClassMAPTable crt = getCritere();
/*  686 */     Field[] listF = crt.getClass().getDeclaredFields();
/*  687 */     setTableau(new TableauRecherche(getListe(), enteteAuto, getPourcentage(), getPourc(), critereLienTab, listF));
/*      */     PageRecherche.ajouterRecapSommePage(this, getListe(), getColSomme(), getNumPage(), getNpp(), getNombrePage(), null);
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
/*      */   public PageRechercheGroupe(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] colGr, String[] sommGr, int nbCol, int somGr) throws Exception {
/*  704 */     setBase(o);
/*  705 */     o.setMode("groupe");
/*  706 */     o.setGroupee(true);
/*      */     
/*  708 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/*  709 */     getCritere().setMode("groupe");
/*  710 */     setReq(req);
/*  711 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/*  712 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/*  714 */     this.formu = new Formulaire();
/*  715 */     this.formu.setGroupee(true);
/*  716 */     this.formu.setObjet(getBase());
/*  717 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*  718 */     setColGroupeDefaut(colGr);
/*  719 */     setSommeGroupeDefaut(sommGr);
/*  720 */     setNbColGroupe(nbCol);
/*  721 */     setNbLigneGroupe(nbCol);
/*  722 */     setNbSommeGrp(somGr);
/*  723 */     makeGroupe();
/*  724 */     ajusterNombreChampsGroupe();
/*  725 */     this.formu.makeChampGroupe(getNbColGroupe(), getNbLigneGroupe(), getNbSommeGrp());
/*  726 */     synchroniserChoixParDefaut(colGr, (String[])null, sommGr);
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
/*      */   public PageRechercheGroupe(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] colGr, String[] sommGr, String[] pourc, int nbCol, int somGr) throws Exception {
/*  743 */     setBase(o);
/*  744 */     o.setGroupee(true);
/*  745 */     o.setMode("groupe");
/*      */     
/*  747 */     setCritere((ClassMAPTable)Class.forName(o.getClassName()).newInstance());
/*  748 */     getCritere().setMode("groupe");
/*  749 */     setReq(req);
/*  750 */     if (getReq().getParameter("premier") != null && getReq().getParameter("premier").compareToIgnoreCase("") != 0) {
/*  751 */       setPremier(Boolean.valueOf(getReq().getParameter("premier")).booleanValue());
/*      */     }
/*  753 */     this.formu = new Formulaire();
/*  754 */     if (req != null && req.getParameter("motsclesss") != null && req.getParameter("motsclesss").compareToIgnoreCase("") != 0) {
/*  755 */       this.formu.setReqqq(req);
/*      */     }
/*  757 */     this.formu.setObjet(getBase());
/*  758 */     this.formu.setGroupee(true);
/*  759 */     setColGroupeDefaut(colGr);
/*  760 */     setSommeGroupeDefaut(sommGr);
/*  761 */     setNbColGroupe(nbCol);
/*  762 */     setNbLigneGroupe(nbCol);
/*  763 */     setNbSommeGrp(somGr);
/*  764 */     setPourcentage(pourc);
/*  765 */     this.formu.makeChampFormu(vrt, listInterval, nbRange);
/*      */     
/*  767 */     makeGroupe();
/*  768 */     ajusterNombreChampsGroupe();
/*  769 */     this.formu.makeChampGroupe(getNbColGroupe(), getNbLigneGroupe(), getNbSommeGrp());
/*  770 */     synchroniserChoixParDefaut(colGr, (String[])null, sommGr);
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
/*      */   
/*      */   public PageRechercheGroupe(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] colGr, String[] sommGr, String[] pourc, int nbCol, int somGr, Liste count) throws Exception {
/*  788 */     this(o, req, vrt, listInterval, nbRange, colGr, sommGr, pourc, nbCol, somGr);
/*  789 */     setCount(count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeGroupe() throws Exception {
/*  796 */     TreeMap<Integer, String> colGroupeParams = new TreeMap<>();
/*  797 */     TreeMap<Integer, String> ligneGroupeParams = new TreeMap<>();
/*  798 */     TreeMap<Integer, String> sommeParams = new TreeMap<>();
/*  799 */     Enumeration<String> nomsParams = getReq().getParameterNames();
/*  800 */     while (nomsParams.hasMoreElements()) {
/*  801 */       String nom = nomsParams.nextElement();
/*  802 */       if (nom == null) {
/*      */         continue;
/*      */       }
/*  805 */       if (nom.startsWith("colGroupe")) {
/*  806 */         ajouterParamGroupe(colGroupeParams, nom, "colGroupe"); continue;
/*  807 */       }  if (nom.startsWith("ligneGroupe")) {
/*  808 */         ajouterParamGroupe(ligneGroupeParams, nom, "ligneGroupe"); continue;
/*  809 */       }  if (nom.startsWith("colSomme")) {
/*  810 */         ajouterParamGroupe(sommeParams, nom, "colSomme");
/*      */       }
/*      */     } 
/*  813 */     boolean aucuneSommeValide = true;
/*  814 */     for (String valeurSomme : sommeParams.values()) {
/*  815 */       if (valeurSomme != null && !valeurSomme.trim().isEmpty() && !valeurSomme.trim().equals("-")) {
/*  816 */         aucuneSommeValide = false;
/*      */         break;
/*      */       } 
/*      */     } 
/*  820 */     if (sommeParams.isEmpty() || aucuneSommeValide) {
/*  821 */       sommeParams.clear();
/*  822 */       String[] sommesParDefaut = getSommeGroupeDefaut();
/*  823 */       if (sommesParDefaut != null) {
/*  824 */         for (int i = 0; i < sommesParDefaut.length; i++) {
/*  825 */           sommeParams.put(Integer.valueOf(i + 1), sommesParDefaut[i]);
/*      */         }
/*      */       }
/*      */     } 
/*  829 */     setColGroupe(nettoyerDoublonsTableau(Utilitaire.formerTableauGroupe(valeursGroupe(colGroupeParams))));
/*  830 */     setLigneGroupe(nettoyerDoublonsTableau(Utilitaire.formerTableauGroupe(valeursGroupe(ligneGroupeParams))));
/*  831 */     setSommeGroupe(nettoyerDoublonsTableau(Utilitaire.formerTableauGroupe(valeursGroupe(sommeParams))));
/*      */   }
/*      */   
/*      */   private String[] nettoyerDoublonsTableau(String[] tab) {
/*  835 */     if (tab == null || tab.length == 0) return tab; 
/*  836 */     List<String> result = new ArrayList<>();
/*  837 */     Set<String> vus = new HashSet<>();
/*  838 */     for (String s : tab) {
/*  839 */       if (s != null && !s.trim().isEmpty() && !s.trim().equals("-")) {
/*  840 */         String key = s.trim().toLowerCase(Locale.ROOT);
/*  841 */         if (vus.add(key)) {
/*  842 */           result.add(s.trim());
/*      */         }
/*      */       } 
/*      */     } 
/*  846 */     return result.<String>toArray(new String[0]);
/*      */   }
/*      */   
/*      */   private void ajusterNombreChampsGroupe() {
/*  850 */     if (getColGroupe() != null && (getColGroupe()).length > getNbColGroupe()) {
/*  851 */       setNbColGroupe((getColGroupe()).length);
/*      */     }
/*  853 */     if (getLigneGroupe() != null && (getLigneGroupe()).length > getNbLigneGroupe()) {
/*  854 */       setNbLigneGroupe((getLigneGroupe()).length);
/*      */     }
/*  856 */     if (getSommeGroupe() != null && (getSommeGroupe()).length > getNbSommeGrp()) {
/*  857 */       setNbSommeGrp((getSommeGroupe()).length);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void ajouterParamGroupe(TreeMap<Integer, String> destination, String nomParam, String prefixe) {
/*  867 */     Integer indice = null;
/*  868 */     String suffixe = nomParam.substring(prefixe.length()).trim();
/*      */     try {
/*  870 */       indice = Integer.valueOf(suffixe);
/*  871 */     } catch (NumberFormatException e) {
/*  872 */       indice = null;
/*      */     } 
/*  874 */     if (indice != null) {
/*  875 */       destination.put(indice, getReq().getParameter(nomParam));
/*      */     }
/*      */   }
/*      */   
/*      */   private String[] valeursGroupe(TreeMap<Integer, String> params) {
/*  880 */     if (params.isEmpty()) {
/*  881 */       return new String[0];
/*      */     }
/*  883 */     String[] valeurs = new String[params.size()];
/*  884 */     int i = 0;
/*  885 */     for (String valeur : params.values()) {
/*  886 */       valeurs[i] = valeur;
/*  887 */       i++;
/*      */     } 
/*  889 */     return valeurs;
/*      */   }
/*      */   
/*      */   private void synchroniserChoixParDefaut(String[] lignes, String[] colonnes, String[] sommes) {
/*  893 */     Champ[] champsGroupe = getFormu().getChampGroupe();
/*  894 */     if (champsGroupe == null) {
/*      */       return;
/*      */     }
/*  897 */     appliquerChoixParDefaut(champsGroupe, 0, lignes);
/*  898 */     appliquerChoixParDefaut(champsGroupe, getNbColGroupe(), colonnes);
/*  899 */     appliquerChoixParDefaut(champsGroupe, getNbColGroupe() + getNbLigneGroupe(), sommes);
/*      */   }
/*      */   
/*      */   private void appliquerChoixParDefaut(Champ[] champs, int debut, String[] valeurs) {
/*  903 */     if (valeurs == null) {
/*      */       return;
/*      */     }
/*  906 */     for (int i = 0; i < valeurs.length && debut + i < champs.length; i++) {
/*  907 */       if (champs[debut + i] instanceof Liste) {
/*  908 */         ((Liste)champs[debut + i]).setDefaultSelected(valeurs[i]);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void synchroniserValeursChampsGroupe() {
/*  914 */     Champ[] champsGroupe = getFormu().getChampGroupe();
/*  915 */     if (champsGroupe == null) {
/*      */       return;
/*      */     }
/*  918 */     appliquerValeursChamps(champsGroupe, 0, getColGroupe(), getNbColGroupe());
/*  919 */     appliquerValeursChamps(champsGroupe, getNbColGroupe(), getLigneGroupe(), getNbLigneGroupe());
/*  920 */     appliquerValeursChamps(champsGroupe, getNbColGroupe() + getNbLigneGroupe(), getSommeGroupe(), getNbSommeGrp());
/*      */   }
/*      */   
/*      */   private void appliquerValeursChamps(Champ[] champs, int debut, String[] valeurs, int limite) {
/*  924 */     if (valeurs == null) {
/*      */       return;
/*      */     }
/*  927 */     for (int i = 0; i < valeurs.length && i < limite && debut + i < champs.length; i++) {
/*  928 */       champs[debut + i].setValeur(valeurs[i]);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void getValeurFormulaire() throws Exception {
/*  934 */     super.getValeurFormulaire();
/*  935 */     synchroniserValeursChampsGroupe();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste getCount() {
/*  942 */     return this.count;
/*      */   }
/*      */   
/*      */   public void setCount(Liste count) {
/*  946 */     this.count = count;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getListe() {
/*  953 */     return this.liste;
/*      */   }
/*      */   
/*      */   public void setListe(ClassMAPTable[] liste) {
/*  957 */     this.liste = liste;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setListeTabDet(TableauRecherche listeTabDet) {
/*  964 */     this.listeTabDet = listeTabDet;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche getListeTabDet() {
/*  971 */     return this.listeTabDet;
/*      */   }
/*      */   
/*      */   public void setCritere(ClassMAPTable critere) {
/*  975 */     this.critere = critere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getCritere() {
/*  982 */     return this.critere;
/*      */   }
/*      */   
/*      */   public void setColInt(String[] colInt) {
/*  986 */     this.colInt = colInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColInt() {
/*  993 */     return this.colInt;
/*      */   }
/*      */   
/*      */   public void setValInt(String[] valInt) {
/*  997 */     this.valInt = valInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getValInt() {
/* 1004 */     return this.valInt;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRs(ResultatEtSomme rs) {
/* 1017 */     this.rs = rs;
/*      */   }
/*      */   
/*      */   public ResultatEtSomme getRs() {
/* 1021 */     return this.rs;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNumPage(int numPage) {
/* 1028 */     this.numPage = numPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNumPage() {
/* 1035 */     int temp = 1;
/* 1036 */     String tempS = getParamSansNull("numPag");
/* 1037 */     if (tempS == null || tempS.compareToIgnoreCase("") == 0) {
/* 1038 */       return this.numPage;
/*      */     }
/* 1040 */     temp = Utilitaire.stringToInt(tempS);
/* 1041 */     if (temp > 0) {
/* 1042 */       return temp;
/*      */     }
/* 1044 */     return this.numPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColSomme(String[] colSomme) {
/* 1051 */     this.colSomme = colSomme;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColSomme() {
/* 1058 */     return this.colSomme;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDataDirecte(String[] entete, double[] data) throws Exception {
/* 1069 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1070 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1071 */     String[][] d = new String[1][data.length];
/* 1072 */     for (int i = 0; i < data.length; i++) {
/* 1073 */       d[0][i] = Utilitaire.formaterAr(data[i]);
/*      */     }
/* 1075 */     TableauRecherche t = new TableauRecherche(d, entete);
/* 1076 */     t.setTitre(RB.getString("recapitulation"));
/* 1077 */     t.setIsRecap(true);
/* 1078 */     setTableauRecap(t);
/* 1079 */     this.tableauRecapDirecte = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeTableauRecap() throws Exception {
/* 1089 */     if (this.tableauRecapDirecte && getTableauRecap() != null) {
/*      */       return;
/*      */     }
/* 1092 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1093 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 1095 */     String[][] data = (String[][])null;
/* 1096 */     String[] entete = null;
/* 1097 */     int nbColSomme = 0;
/* 1098 */     if (getColSomme() != null) {
/* 1099 */       nbColSomme = (getColSomme()).length;
/*      */     }
/* 1101 */     entete = new String[nbColSomme + 2];
/* 1102 */     data = new String[1][entete.length];
/* 1103 */     entete[0] = "";
/* 1104 */     data[0][0] = RB.getString("total");
/* 1105 */     entete[1] = RB.getString("nombre");
/* 1106 */     data[0][1] = Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[nbColSomme]);
/* 1107 */     for (int i = 0; i < nbColSomme; i++) {
/* 1108 */       data[0][i + 2] = Utilitaire.formaterAr(String.valueOf(this.rs.getSommeEtNombre()[i]));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1113 */       entete[i + 2] = RB.getString("sommede") + " " + String.valueOf(getColSomme()[i]);
/*      */     } 
/* 1115 */     TableauRecherche t = new TableauRecherche(data, entete);
/* 1116 */     t.setTitre(RB.getString("recapitulation"));
/* 1117 */     t.setIsRecap(true);
/* 1118 */     setTableauRecap(t);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNombrePage() {
/* 1125 */     return Utilitaire.calculNbPage(this.rs.getSommeEtNombre()[getNombreColonneSomme()], getNpp());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNombreColonneSomme() {
/* 1132 */     int nbColSomme = 0;
/* 1133 */     if (getColSomme() != null) {
/* 1134 */       nbColSomme = (getColSomme()).length;
/*      */     }
/* 1136 */     return nbColSomme;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBasPage() throws Exception {
/* 1146 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1147 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1148 */     String contextPath = getReq().getContextPath();
/* 1149 */     String retour = "";
/* 1150 */     if ((getListe()).length == 0) {
/* 1151 */       return retour;
/*      */     }
/*      */ 
/*      */     
/* 1155 */     retour = retour + "<div class=\" pagination-bas-page \">";
/* 1156 */     retour = retour + "<h3 class=\"Body12pxRegular pagination-title m-0 \" multi-lang>" + getNbObject() + "</h3>";
/* 1157 */     retour = retour + getTableau().getPagination();
/* 1158 */     retour = retour + "</div>";
/*      */ 
/*      */ 
/*      */     
/* 1162 */     retour = retour + "<div class=\"modal fade\" id=\"exporter\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"filtreColonnneTitle\" aria-hidden=\"true\">\r\n  <div class=\"modal-dialog modal-dialog-centered\" role=\"document\">\r\n    <div style=\"border-radius: 16px;padding:15px;\" class=\"modal-content\">\r\n      <div class=\"modal-body\">\r\n";
/*      */ 
/*      */ 
/*      */     
/* 1166 */     retour = retour + "<form action=\"" + contextPath + "/download\" method=\"post\">";
/* 1167 */     retour = retour + "<div class='box cardsearch' id='pagerecherche'>   <div class=\"box-body\">\r\n";
/*      */     
/* 1169 */     retour = retour + "     <h3 class='h520pxSemibold m-0' multi-lang>Exportation des donn&eacute;es</h3>\r\n";
/* 1170 */     retour = retour + "     <h4 class='Body14pxRegular' multi-lang>S&eacute;lectionnez le type de fichier dans lequel vous souhaitez exporter vos donn&eacute;es.</h4>\r\n";
/*      */     
/* 1172 */     retour = retour + getDownloadFormTemplate();
/*      */     
/* 1174 */     retour = retour + "</div>\r\n<div class='box-footer borderless' ><input type='submit' value='T&eacute;l&eacute;charger le fichier' type='submit' class='btn btn-primary pull-right' style='margin-left:8px' /><input type='reset' value='Annuler' type='submit' class='btn btn-secondary pull-right' data-dismiss=\"modal\" /></div>    </div>\r\n <button class='btn-exit' data-dismiss=\"modal\" type='button'><i class='fa fa-close'></i></button>     </form>\r\n    </div>\r\n    </div>\r\n  </div>\r\n</div>";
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
/* 1189 */     retour = retour + "<script>";
/* 1190 */     retour = retour + "document.addEventListener('DOMContentLoaded', function() {\n    // SÃ©lection des diffÃ©rents groupes de toggle buttons\n    const formatButtons = Array.from(document.querySelectorAll('.export-card'));\n    const dataButtons = Array.from(document.querySelectorAll('.pages'));\n    const orientationButtons = Array.from(document.querySelectorAll('.orientation'));\n    const orientationSection = document.querySelector('#orientation-section'); // La section orientation\n\n    // Fonction pour activer un bouton dans un groupe\n    function activateButton(buttons, value) {\n        buttons.forEach(btn => {\n            const input = btn.querySelector('input');\n            if (input && input.value === value) {\n                btn.classList.add('active');\n                input.checked = true;\n            } else {\n                btn.classList.remove('active');\n                if (input) input.checked = false;\n            }\n        });\n    }\n\n    // Fonction pour gÃ©rer l'affichage de la section orientation\n    function updateOrientationVisibility() {\n        const activeFormat = formatButtons.find(b => b.classList.contains('active'));\n        if (activeFormat) {\n            const input = activeFormat.querySelector('input[name=\"ext\"]');\n            const isPDF = input && input.value === 'pdf';\n            \n            if (orientationSection) {\n                orientationSection.style.display = isPDF ? 'block' : 'none';\n            }\n        }\n    }\n\n    // Initialisation : activer les valeurs par dÃ©faut selon le design\n    activateButton(formatButtons, 'xml');  // Format XML par dÃ©faut\n    activateButton(dataButtons, '0');      // Page actuelle par dÃ©faut\n    activateButton(orientationButtons, '0'); // Portrait par dÃ©faut\n\n    // Gestion des clics sur les formats\n    formatButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"ext\"]');\n            if (input) {\n                formatButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"ext\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n                updateOrientationVisibility();\n            }\n        });\n    });\n\n    // Gestion des clics sur les donnÃ©es\n    dataButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"donnee\"]');\n            if (input) {\n                dataButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"donnee\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n            }\n        });\n    });\n\n    // Gestion des clics sur l'orientation\n    orientationButtons.forEach(btn => {\n        btn.addEventListener('click', function() {\n            const input = this.querySelector('input[name=\"landscape\"]');\n            if (input) {\n                orientationButtons.forEach(b => {\n                    b.classList.remove('active');\n                    const inp = b.querySelector('input[name=\"landscape\"]');\n                    if (inp) inp.checked = false;\n                });\n                \n                this.classList.add('active');\n                input.checked = true;\n            }\n        });\n    });\n\n    // Appel initial pour gÃ©rer la visibilitÃ© de l'orientation\n    updateOrientationVisibility();\n});";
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1284 */     retour = retour + "</script>";
/*      */ 
/*      */     
/* 1287 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDownloadFormTemplate() throws Exception {
/* 1296 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1297 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 1298 */     String contextPath = getReq().getContextPath();
/* 1299 */     String tab = "";
/* 1300 */     String tab1 = "";
/*      */     try {
/* 1302 */       tab = getTableau().getHtml();
/* 1303 */       tab1 = getTableau().getHtmlPDF();
/* 1304 */     } catch (Exception e) {
/* 1305 */       e.printStackTrace();
/*      */     } 
/* 1307 */     String awhere = " AND " + CGenUtil.makeWhere(getBase()) + CGenUtil.makeWhereIntervalle(this.colInt, this.valInt) + getAWhere().replace('"', '\'');
/* 1308 */     String temp = "";
/*      */     
/* 1310 */     temp = temp + "<div class='row'>";
/*      */     
/* 1312 */     temp = temp + "<div class='col-md-12 d-flex gap-2 toggle-button-export-container' style='margin-bottom: 25px;'>";
/*      */     
/* 1314 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"xls\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/excel file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .xls</h5>                 <p class='Body12pxRegular'>Compatible avec Microsoft Excel et autres tableurs.</p>             </div>\n      </label>";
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
/* 1326 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"csv\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/csv file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .csv</h5>                 <p class='Body12pxRegular'>Parfait pour l&#x27importation dans des bases de donn&eacute;es.</p>             </div>\n      </label>";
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
/* 1338 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"xml\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/xml file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .xml</h5>                 <p class='Body12pxRegular'>Recommand&eacute; pour les &eacute;changes de donn&eacute;es entre syst&egrave;mes.</p>             </div>\n      </label>";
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
/* 1350 */     temp = temp + "<label class=\"toggle-button-export export-card col-md-4\">\n         <input type=\"radio\" name=\"ext\" value=\"pdf\">\n            <div class=\"checkbox\">\n                <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n             </div>\n             <div class=\"d-flex\">\n                 <img  src='" + contextPath + "/assets/img/pdf file.png' alt='CSV'>                 <h5 class='Body14pxSemiBold'>Format .pdf</h5>                 <p class='Body12pxRegular'>Id&eacute;al pour l&#x27impression ou le partage de rapports. Contenu non modifiable.</p>             </div>\n      </label>";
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
/* 1361 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1364 */     temp = temp + "<div class='row m-0' >";
/*      */     
/* 1366 */     temp = temp + "<div class='col-md-8'>";
/* 1367 */     temp = temp + "<label class='Body14pxRegular' for='donnee'>S&eacute;lectionnez les donn&eacute;es &agrave; exporter : </label>";
/*      */     
/* 1369 */     temp = temp + "<div class='d-flex gap-2' >";
/*      */     
/* 1371 */     temp = temp + "<label class=\"toggle-button-export pages\">\n   <input type=\"radio\" name=\"donnee\" value=\"0\">\n   <div class=\"checkbox\">\n     <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n   </div>\n   <div class=\"d-flex\" style='flex-direction:column' >\n     <h6 class='Body14pxSemiBold'>Page actuelle</h6>   </div>\n</label>";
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
/* 1382 */     temp = temp + "<label class=\"toggle-button-export pages\">\n   <input type=\"radio\" name=\"donnee\" value=\"1\">\n   <div class=\"checkbox\">\n     <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n   </div>\n   <div class=\"d-flex\" style='flex-direction:column' >\n     <h6 class='Body14pxSemiBold'>Tous les donn&eacute;es</h6>   </div>\n</label>";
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
/* 1393 */     temp = temp + "</div>";
/*      */     
/* 1395 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1398 */     temp = temp + "<div class='col-md-4' id=\"orientation-section\">";
/*      */     
/* 1400 */     temp = temp + "<label class='Body14pxRegular' for='donnee'>Orientation (PDF uniquement) :</label>";
/* 1401 */     temp = temp + "<div class='d-flex gap-2' >";
/*      */     
/* 1403 */     temp = temp + "<label class=\"toggle-button-export orientation\">\n  <input type=\"radio\" name=\"landscape\" value=\"0\">\n     <div class=\"checkbox d-none\">\n       <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n     </div>\n     <div class=\"d-flex\">\n        <i class='material-symbols-rounded'>crop_portrait</i>\n        <p class='Body14pxSemiBold'>Portrait</p>\n     </div>\n</label>";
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
/* 1414 */     temp = temp + "<label class=\"toggle-button-export orientation\">\n  <input type=\"radio\" name=\"landscape\" value=\"1\">\n     <div class=\"checkbox d-none\">\n       <span class=\"checkmark\"><i class=\"material-symbols-rounded\">check</i></span></span>\n     </div>\n     <div class=\"d-flex\">\n        <i class='material-symbols-rounded'>crop_landscape</i>\n        <p class='Body14pxSemiBold'>Paysage</p>\n     </div>\n</label>";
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
/* 1425 */     temp = temp + "</div>";
/*      */     
/* 1427 */     temp = temp + "</div>";
/*      */     
/* 1429 */     temp = temp + "</div>";
/*      */     
/* 1431 */     if (getTableau().getExpxml() != null) {
/* 1432 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + getTableau().getExpxml().replace('"', '*') + "\" />";
/* 1433 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 1434 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + awhere + "\" />";
/* 1435 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*').replace("'", " ").replace("\"", " ") + "\" />";
/* 1436 */       if (getTableau().getLibeEntete() != null && (getTableau().getLibeEntete()).length > 0) {
/* 1437 */         temp = temp + "<input type=\"hidden\" name=\"entete\" value=\"" + Utilitaire.tabToString(getTableau().getLibeEntete(), "", ";") + "\" />";
/*      */       }
/* 1439 */       if (getTableau().getLibelleAffiche() != null && (getTableau().getLibelleAffiche()).length > 0) {
/* 1440 */         temp = temp + "<input type=\"hidden\" name=\"entetelibelle\" value=\"" + Utilitaire.tabToString(getTableau().getLibelleAffiche(), "", ";") + "\" />";
/*      */       }
/*      */     } 
/* 1443 */     int sommeId = Utilitaire.estIlDedans("montant", getColSomme());
/* 1444 */     if (sommeId > -1) {
/* 1445 */       temp = temp + "<input type=\"hidden\" name=\"nombreEncours\" value=\"" + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[(getColSomme()).length]) + "\" />";
/* 1446 */       double test = this.rs.getSommeEtNombre()[sommeId];
/* 1447 */       String testEnString = Utilitaire.enleverExponentielleDouble(test);
/* 1448 */       temp = temp + "<input type=\"hidden\" name=\"recap\" value=\"" + testEnString + "\" />";
/*      */     } 
/*      */ 
/*      */     
/* 1452 */     Gson gson = new Gson();
/* 1453 */     temp = temp + "<input type=\"hidden\" name=\"requete\" value=\"" + getCritere().getRequete() + "\" />";
/* 1454 */     temp = temp + "<input type=\"hidden\" name=\"nomTable\" value=\"" + getBase().getNomTable() + "\" />";
/* 1455 */     temp = temp + "<input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\" />";
/* 1456 */     temp = temp + "<input type=\"hidden\" name=\"className\" value=\"" + getBase().getClassName() + "\" />";
/*      */     
/* 1458 */     temp = temp + "<input type='hidden' name='libColonneExcel' value='" + gson.toJson(getTableau().getLibelleAffiche()) + "' />";
/* 1459 */     temp = temp + "<input type='hidden' name='titre' value='" + getTitre() + "' />";
/* 1460 */     temp = temp + "</div>";
/* 1461 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setApres(String apres) {
/* 1468 */     this.apres = apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApres() {
/* 1475 */     return this.apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAWhere() {
/* 1482 */     return this.aWhere;
/*      */   }
/*      */   
/*      */   public void setAWhere(String aWhere) {
/* 1486 */     this.aWhere = aWhere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setApresLienPage(String apresLienPage) {
/* 1493 */     this.apresLienPage = apresLienPage;
/*      */   }
/*      */   
/*      */   public String getApresLienPage() {
/* 1497 */     return this.apresLienPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColGroupe(String[] colGroupe) {
/* 1504 */     this.colGroupe = colGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getColGroupe() {
/* 1511 */     if (this.colGroupe == null || this.colGroupe.length == 0) {
/* 1512 */       return getColGroupeDefaut();
/*      */     }
/* 1514 */     return this.colGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSommeGroupe(String[] sommeGroupe) {
/* 1521 */     this.sommeGroupe = sommeGroupe;
/* 1522 */     setColSomme(getSommeGroupe());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getSommeGroupe() {
/* 1529 */     if (this.sommeGroupe == null || this.sommeGroupe.length == 0) {
/* 1530 */       return this.sommeGroupeDefaut;
/*      */     }
/* 1532 */     return this.sommeGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOrdre(String ordre) {
/* 1539 */     this.ordre = ordre;
/*      */   }
/*      */   
/*      */   public String getOrdre() {
/* 1543 */     return this.ordre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNbColGroupe(int nbColGroupe) {
/* 1550 */     this.nbColGroupe = nbColGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNbColGroupe() {
/* 1557 */     return this.nbColGroupe;
/*      */   }
/*      */   public void setNbLigneGroupe(int nbLigneGroupe) {
/* 1560 */     this.nbLigneGroupe = nbLigneGroupe;
/*      */   }
/*      */   
/*      */   public int getNbLigneGroupe() {
/* 1564 */     return this.nbLigneGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNbSommeGrp(int nbSommeGrp) {
/* 1571 */     this.nbSommeGrp = nbSommeGrp;
/*      */   }
/*      */   
/*      */   public int getNbSommeGrp() {
/* 1575 */     return this.nbSommeGrp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColGroupeDefaut(String[] colGroupeDefaut) {
/* 1583 */     this.colGroupeDefaut = colGroupeDefaut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTableau(TableauRecherche tableau) {
/* 1590 */     super.setTableau(tableau);
/* 1591 */     if (getTableau() != null) {
/* 1592 */       getTableau().setGroupe(true);
/* 1593 */       getTableau().setLienFormulaire(generateUrlFormulaire());
/*      */     } 
/* 1595 */     if (tableau instanceof TableauRechercheGroupe) {
/* 1596 */       ((TableauRechercheGroupe)tableau).setPageProprietaire(this);
/*      */     }
/*      */   }
/*      */   
/*      */   public String[] getColGroupeDefaut() {
/* 1601 */     return this.colGroupeDefaut;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSommeGroupeDefaut(String[] sommeGroupeDefaut) {
/* 1608 */     this.sommeGroupeDefaut = sommeGroupeDefaut;
/* 1609 */     setColSomme(sommeGroupeDefaut);
/*      */   }
/*      */   
/*      */   public String[] getSommeGroupeDefaut() {
/* 1613 */     return this.sommeGroupeDefaut;
/*      */   }
/*      */   
/*      */   public void setNpp(int npp) {
/* 1617 */     this.npp = npp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNpp() {
/* 1624 */     return this.npp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setListeColonneMoyenne(String[] listeColonneMoyenne) {
/* 1631 */     this.listeColonneMoyenne = listeColonneMoyenne;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getListeColonneMoyenne() {
/* 1638 */     return this.listeColonneMoyenne;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getDownloadForm() throws Exception {
/* 1646 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 1647 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 1649 */     String tab = "";
/* 1650 */     String tab1 = "";
/*      */     try {
/* 1652 */       tab = getTableau().getHtml();
/* 1653 */       tab1 = getTableau().getHtmlPDF();
/* 1654 */     } catch (Exception e) {
/* 1655 */       e.printStackTrace();
/*      */     } 
/* 1657 */     String awhere = " AND " + CGenUtil.makeWhere(getBase()) + CGenUtil.makeWhereIntervalle(this.colInt, this.valInt) + getAWhere().replace('"', '\'');
/* 1658 */     String temp = "";
/*      */     
/* 1660 */     temp = temp + "<div class='row'>";
/* 1661 */     temp = temp + "<form action=\"../download\" method=\"post\">";
/*      */     
/* 1663 */     temp = temp + "<div class='row col-md-12' style='margin-bottom: 25px;'>";
/* 1664 */     temp = temp + "<div class='col-md-3'>";
/* 1665 */     temp = temp + "<img style='width: 98px;height: 98px;' src='../dist/img/csv_text.png'>";
/* 1666 */     temp = temp + "<input type='radio' name='ext' value='csv' checked='checked' />";
/* 1667 */     temp = temp + "</div>";
/*      */     
/* 1669 */     temp = temp + "<div class='col-md-3'>";
/* 1670 */     temp = temp + "<img style='width: 98px;height: 98px;' src='../dist/img/file_xls.png'>";
/* 1671 */     temp = temp + "<input type='radio' name='ext' value='xls' />";
/* 1672 */     temp = temp + "</div>";
/*      */     
/* 1674 */     temp = temp + "<div class='col-md-3'>";
/* 1675 */     temp = temp + "<img style='width: 98px;height: 98px;' src='../dist/img/file_xml.png'>";
/* 1676 */     temp = temp + "<input type='radio' name='ext' value='xml' />";
/* 1677 */     temp = temp + "</div>";
/*      */     
/* 1679 */     temp = temp + "<div class='col-md-3'>";
/* 1680 */     temp = temp + "<img style='width: 98px;height: 98px;' src='../dist/img/file_pdf.png'>";
/* 1681 */     temp = temp + "<input type='radio' name='ext' value='pdf' />";
/* 1682 */     temp = temp + "</div>";
/* 1683 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1686 */     temp = temp + "<div class='row col-md-12' style=\"display: flex;flex-direction: row;flex-wrap: nowrap;justify-content: space-between;margin-bottom: 18px;\">";
/*      */     
/* 1688 */     temp = temp + "<div class='col-md-6 row'>";
/*      */     
/* 1690 */     temp = temp + "<div class='col-md-12' style=\"margin-bottom: 10px;padding:0;\">";
/* 1691 */     temp = temp + "<label class='fontinter' for='donnee'>" + RB.getString("donneeexport") + " </label>";
/* 1692 */     temp = temp + "</div>";
/*      */     
/* 1694 */     temp = temp + "<div class='col-md-6' style=\"display: flex;flex-direction: row-reverse;margin: 0;padding: 0;justify-content: flex-end;align-items: flex-start;\">";
/* 1695 */     temp = temp + "<label class='fontinter' for='donnee' style=\"margin-left: 6px;margin-top: 3px;font-size:12px;\">" + RB.getString("pageencours") + " </label>";
/* 1696 */     temp = temp + "<input type='radio' name='donnee' value=\"0\" checked='checked' />";
/* 1697 */     temp = temp + "</div>";
/*      */     
/* 1699 */     temp = temp + "<div class='col-md-6' style=\"display: flex;flex-direction: row-reverse;margin: 0;padding: 0;justify-content: flex-end;align-items: flex-start;\">";
/* 1700 */     temp = temp + "<label class='fontinter' for='donnee' style=\"margin-left: 6px;margin-top: 3px;font-size:12px;\">" + RB.getString("toutes") + " </label>";
/* 1701 */     temp = temp + "<input type='radio' name='donnee' value=\"1\" />";
/* 1702 */     temp = temp + "</div>";
/*      */     
/* 1704 */     temp = temp + "</div>";
/*      */ 
/*      */     
/* 1707 */     temp = temp + "<div class='col-md-6 row'>";
/*      */     
/* 1709 */     temp = temp + "<div class='col-md-12' style=\"margin-bottom: 10px;padding:0;\">";
/* 1710 */     temp = temp + "<label class='fontinter' for='donnee'><strong>LANDSCAPE</strong>(pour pdf)</label>";
/* 1711 */     temp = temp + "</div>";
/*      */     
/* 1713 */     temp = temp + "<div class='col-md-6' style=\"display: flex;flex-direction: row-reverse;margin: 0;padding: 0;justify-content: flex-end;align-items: flex-start;\">";
/* 1714 */     temp = temp + "<label class='fontinter' for='landscape' style=\"margin-left: 6px;margin-top: 3px;font-size:12px;\">Portrait</label>";
/* 1715 */     temp = temp + "<input type='radio' name='landscape' value=\"0\" checked='checked' />";
/* 1716 */     temp = temp + "</div>";
/*      */     
/* 1718 */     temp = temp + "<div class='col-md-6' style=\"display: flex;flex-direction: row-reverse;margin: 0;padding: 0;justify-content: flex-end;align-items: flex-start;\">";
/* 1719 */     temp = temp + "<label class='fontinter' for='landscape' style=\"margin-left: 6px;margin-top: 3px;font-size:12px;\">Paysage</label>";
/* 1720 */     temp = temp + "<input type='radio' name='landscape' value=\"1\" />";
/* 1721 */     temp = temp + "</div>";
/* 1722 */     temp = temp + "</div>";
/*      */     
/* 1724 */     temp = temp + "</div>";
/*      */     
/* 1726 */     temp = temp + "<div style=\"padding: 10px 30px;\">\r\n";
/*      */     
/* 1728 */     if (getTableau().getExpxml() != null) {
/* 1729 */       temp = temp + "<input type=\"hidden\" name=\"xml\" value=\"" + getTableau().getExpxml().replace('"', '*') + "\" />";
/* 1730 */       temp = temp + "<input type=\"hidden\" name=\"csv\" value=\"" + getTableau().getExpcsv().replace('"', '*') + "\" />";
/* 1731 */       temp = temp + "<input type=\"hidden\" name=\"awhere\" value=\"" + awhere + "\" />";
/* 1732 */       temp = temp + "<input type=\"hidden\" name=\"table\" value=\"" + tab1.replace('"', '*').replace("'", " ").replace("\"", " ") + "\" />";
/* 1733 */       temp = temp + "<input type=\"hidden\" name=\"entete\" value=\"" + Utilitaire.tabToString(getTableau().getLibeEntete(), "", ";") + "\" />";
/* 1734 */       temp = temp + "<input type=\"hidden\" name=\"entetelibelle\" value=\"" + Utilitaire.tabToString(getTableau().getLibelleAffiche(), "", ";") + "\" />";
/*      */     } 
/* 1736 */     int sommeId = Utilitaire.estIlDedans("montant", getColSomme());
/* 1737 */     if (sommeId > -1) {
/* 1738 */       temp = temp + "<input type=\"hidden\" name=\"nombreEncours\" value=\"" + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[(getColSomme()).length]) + "\" />";
/* 1739 */       double test = this.rs.getSommeEtNombre()[sommeId];
/* 1740 */       String testEnString = Utilitaire.enleverExponentielleDouble(test);
/* 1741 */       temp = temp + "<input type=\"hidden\" name=\"recap\" value=\"" + testEnString + "\" />";
/*      */     } 
/*      */ 
/*      */     
/* 1745 */     temp = temp + "<input type='submit' value='" + RB.getString("exporter") + "' type='submit' class='btn btnradius' style='background:" + ConstanteAffichage.couleurPrimaireTemplate + "; color:white;width:100%;height: 30px;padding: 0;' id='btnListe'/>";
/* 1746 */     temp = temp + "          </div>";
/*      */     
/* 1748 */     temp = temp + "<input type='hidden' name='titre' value='" + getTitre() + "' />";
/* 1749 */     temp = temp + "</form>";
/* 1750 */     temp = temp + "</div>";
/* 1751 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPourcentage(String[] pourcentage) {
/* 1758 */     this.pourcentage = pourcentage;
/*      */   }
/*      */   
/*      */   public String[] getPourcentage() {
/* 1762 */     return this.pourcentage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPourc(double[][] pourc) {
/* 1769 */     this.pourc = pourc;
/*      */   }
/*      */   
/*      */   public double[][] getPourc() {
/* 1773 */     return this.pourc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCamembertChart() {
/* 1780 */     String ret = "";
/* 1781 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPremier(boolean premier) {
/* 1788 */     this.premier = premier;
/*      */   }
/*      */   
/*      */   public boolean getPremier() {
/* 1792 */     return this.premier;
/*      */   }
/*      */   
/*      */   public boolean isPremier() {
/* 1796 */     return this.premier;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String generateUrlFormulaire() {
/* 1803 */     String retour = "";
/* 1804 */     Champ[] c = this.formu.getListeChamp();
/* 1805 */     for (int i = 0; i < c.length; i++) {
/* 1806 */       String valeurRecup = getParamSansNull(c[i].getNom());
/* 1807 */       if (valeurRecup != null && !valeurRecup.isEmpty() && !valeurRecup.equals("%")) {
/* 1808 */         retour = retour + c[i].getNom() + "=" + valeurRecup + "&";
/*      */       }
/*      */     } 
/* 1811 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[][] cumul(ResultatEtSomme rs, String[] col) throws Exception {
/* 1821 */     ClassMAPTable[] os = (ClassMAPTable[])rs.getResultat();
/* 1822 */     double[][] ret = new double[os.length][col.length];
/* 1823 */     for (int j = 0; j < col.length; j++) {
/* 1824 */       double cumul = 0.0D;
/* 1825 */       for (int i = 0; i < os.length; i++) {
/* 1826 */         cumul += ((Double)CGenUtil.getValeurFieldByMethod(os[i], col[j])).doubleValue();
/* 1827 */         ret[i][j] = ret[i][j] + cumul;
/*      */       } 
/* 1829 */       System.out.println("");
/*      */     } 
/* 1831 */     return ret;
/*      */   }
/*      */   
/*      */   public String[] getLigneGroupe() {
/* 1835 */     return this.ligneGroupe;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLigneGroupe(String[] ligneGroupe) {
/* 1842 */     this.ligneGroupe = ligneGroupe;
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
/*      */   public void creerObjetPageCroise(String lien) throws Exception {
/* 1857 */     getValeurFormulaire();
/*      */     
/* 1859 */     preparerData();
/*      */     
/* 1861 */     makeTableauRecap();
/*      */ 
/*      */     
/* 1864 */     setTableau(new TableauRechercheGroupe(getListe(), getColGroupe(), getSommeGroupeDefaut(), lien));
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
/*      */   public void creerObjetPageCroise(String[] colon, String lien) throws Exception {
/* 1878 */     synchroniserChoixParDefaut((String[])null, colon, (String[])null);
/* 1879 */     if (getLigneGroupe() != null && (getLigneGroupe()).length > 0) colon = getLigneGroupe(); 
/* 1880 */     setColGroupe(ajouterColonnesGroupeSansDoublon(getColGroupe(), colon));
/* 1881 */     getValeurFormulaire();
/*      */     
/* 1883 */     preparerData();
/*      */     
/* 1885 */     makeTableauRecap();
/*      */ 
/*      */     
/* 1888 */     setTableau(new TableauRechercheGroupe(getListe(), getColGroupe(), colon, getSommeGroupe(), lien));
/*      */   }
/*      */ 
/*      */   
/*      */   public void creerObjetPageCroise(String[] colon, String lien, Connection c) throws Exception {
/* 1893 */     synchroniserChoixParDefaut((String[])null, colon, (String[])null);
/* 1894 */     if (getLigneGroupe() != null && (getLigneGroupe()).length > 0) colon = getLigneGroupe(); 
/* 1895 */     setColGroupe(ajouterColonnesGroupeSansDoublon(getColGroupe(), colon));
/* 1896 */     getValeurFormulaire();
/*      */     
/* 1898 */     preparerData(c);
/*      */     
/* 1900 */     makeTableauRecap();
/*      */ 
/*      */     
/* 1903 */     setTableau(new TableauRechercheGroupe(getListe(), getColGroupe(), colon, getSommeGroupe(), lien));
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
/*      */   private String[] ajouterColonnesGroupeSansDoublon(String[] groupes, String[] colonnes) {
/* 1916 */     if (colonnes == null || colonnes.length == 0) {
/* 1917 */       return groupes;
/*      */     }
/* 1919 */     String[] fusion = Utilitaire.ajouterTableauString(groupes, colonnes);
/* 1920 */     String[] retenues = new String[fusion.length];
/* 1921 */     int nombreRetenues = 0;
/* 1922 */     for (String s : fusion) {
/* 1923 */       if (s != null) {
/*      */ 
/*      */         
/* 1926 */         boolean doublon = false;
/* 1927 */         for (int i = 0; i < nombreRetenues; i++) {
/* 1928 */           if (retenues[i].compareToIgnoreCase(s) == 0) {
/* 1929 */             doublon = true;
/*      */             break;
/*      */           } 
/*      */         } 
/* 1933 */         if (!doublon) {
/* 1934 */           retenues[nombreRetenues] = s;
/* 1935 */           nombreRetenues++;
/*      */         } 
/*      */       } 
/* 1938 */     }  String[] retour = new String[nombreRetenues];
/* 1939 */     for (int k = 0; k < nombreRetenues; k++) {
/* 1940 */       retour[k] = retenues[k];
/*      */     }
/* 1942 */     return retour;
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
/*      */   public String getDragAndDropColumnChangerHtml(String idForm) throws Exception {
/* 1957 */     bean.Champ[] colonnes = ListeColonneTable.getFromListe(getFormu().getObjet(), null);
/* 1958 */     String formId = (idForm == null) ? "" : idForm.trim();
/* 1959 */     String suffixeId = formId.replaceAll("[^A-Za-z0-9_-]", "-");
/* 1960 */     if (suffixeId.isEmpty()) {
/* 1961 */       suffixeId = "formulaire";
/*      */     }
/* 1963 */     String idComposant = "apj-analysis-dnd-" + suffixeId + "-" + Integer.toHexString(System.identityHashCode(this));
/* 1964 */     StringBuilder html = new StringBuilder();
/*      */     
/* 1966 */     html.append("<div class='col-md-12 mb-5' id='").append(idComposant)
/* 1967 */       .append("' data-apj-analysis-dnd='true' data-form-id='")
/* 1968 */       .append(Utilitaire.escapeHtml(formId))
/* 1969 */       .append("' style='padding:20px;color:#1f2937;background:#fff;border:1px solid var(--Border);border-radius:12px;font-family:inherit;'>");
/* 1970 */     html.append("<header style='display:flex;align-items:flex-start;justify-content:space-between;flex-wrap:wrap;gap:16px;margin-bottom:18px;'>")
/* 1971 */       .append("<div><h3 class=\"h520pxSemibold m-0\">Champs disponibles</h3>")
/* 1972 */       .append("<p class=\"Body14pxRegular\">Glissez un champ sur la premi&egrave;re colonne, la premi&egrave;re ligne ou une cellule du tableau.</p></div>")
/* 1973 */       .append("<span data-apj-analysis-loading aria-hidden='true' style='display:none;color:#2563eb;font-size:13px;font-weight:600;'>Actualisation...</span>")
/* 1974 */       .append("</header>");
/*      */     
/* 1976 */     html.append("<div data-apj-analysis-source style='padding:14px;background:var(--Onyx-035);border-radius:10px;'>");
/*      */     
/* 1978 */     Map<String, String[]> rubriquesEffectives = (Map<String, String[]>)getRubriquesAnalyse();
/* 1979 */     if (rubriquesEffectives == null) {
/* 1980 */       rubriquesEffectives = (Map)new LinkedHashMap<>();
/* 1981 */       String[] nomsToutesColonnes = new String[colonnes.length];
/* 1982 */       for (int i = 0; i < colonnes.length; i++) {
/* 1983 */         nomsToutesColonnes[i] = colonnes[i].getNomColonne();
/*      */       }
/* 1985 */       rubriquesEffectives.put("Tout les champs", nomsToutesColonnes);
/*      */     } 
/*      */     
/* 1988 */     Map<String, bean.Champ> colonnesParNom = new LinkedHashMap<>();
/* 1989 */     for (bean.Champ colonne : colonnes) {
/* 1990 */       colonnesParNom.put(colonne.getNomColonne().toLowerCase(Locale.ROOT), colonne);
/*      */     }
/*      */     
/* 1993 */     Set<String> sommesAutorisees = new HashSet<>();
/* 1994 */     if (getColonnesSommeAutorisees() == null) {
/* 1995 */       for (bean.Champ colonne : colonnes) {
/* 1996 */         if (Utilitaire.isChampNumerique(colonne)) {
/* 1997 */           sommesAutorisees.add(colonne.getNomColonne().toLowerCase(Locale.ROOT));
/*      */         }
/*      */       } 
/*      */     } else {
/* 2001 */       for (String colonneSomme : getColonnesSommeAutorisees()) {
/* 2002 */         if (colonneSomme != null) {
/* 2003 */           sommesAutorisees.add(colonneSomme.trim().toLowerCase(Locale.ROOT));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2008 */     Set<String> colonnesVisibles = null;
/* 2009 */     if (getColonnesDnDVisibles() != null) {
/* 2010 */       colonnesVisibles = new HashSet<>();
/* 2011 */       for (String colonneVisible : getColonnesDnDVisibles()) {
/* 2012 */         if (colonneVisible != null) {
/* 2013 */           colonnesVisibles.add(colonneVisible.trim().toLowerCase(Locale.ROOT));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2018 */     int nombreColonnesAffichees = 0;
/* 2019 */     Set<String> colonnesAjoutees = new HashSet<>();
/* 2020 */     StringBuilder rubriquesHtml = new StringBuilder();
/* 2021 */     for (Map.Entry<String, String[]> rubrique : rubriquesEffectives.entrySet()) {
/* 2022 */       StringBuilder chipsRubrique = new StringBuilder();
/* 2023 */       int nombreColonnesRubrique = 0;
/* 2024 */       String[] nomsColonnes = rubrique.getValue();
/*      */       
/* 2026 */       if (nomsColonnes != null)
/* 2027 */         for (String nomColonne : nomsColonnes) {
/* 2028 */           if (nomColonne != null) {
/*      */ 
/*      */             
/* 2031 */             String cle = nomColonne.trim().toLowerCase(Locale.ROOT);
/* 2032 */             if (colonnesVisibles == null || colonnesVisibles.contains(cle)) {
/*      */ 
/*      */               
/* 2035 */               bean.Champ colonne = colonnesParNom.get(cle);
/* 2036 */               if (colonne != null && colonnesAjoutees.add(cle)) {
/* 2037 */                 ajouterChipAnalyse(chipsRubrique, colonne, sommesAutorisees.contains(cle));
/* 2038 */                 nombreColonnesRubrique++;
/* 2039 */                 nombreColonnesAffichees++;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         }  
/* 2044 */       if (nombreColonnesRubrique > 0) {
/* 2045 */         rubriquesHtml.append("<section data-apj-analysis-category style='flex:1 1 220px;min-width:0;margin:0;padding:12px;background:#fff;border:1px solid var(--Border);border-radius:8px;'>")
/* 2046 */           .append("<h4 class=\"Body14pxSemiBold\">")
/* 2047 */           .append(Utilitaire.escapeHtml(rubrique.getKey()))
/* 2048 */           .append("</h4>")
/* 2049 */           .append("<ul style='display:flex;flex-wrap:wrap;gap:8px;margin:0;padding:0;list-style:none;'>")
/* 2050 */           .append(chipsRubrique)
/* 2051 */           .append("</ul></section>");
/*      */       }
/*      */     } 
/*      */     
/* 2055 */     if (nombreColonnesAffichees == 0) {
/* 2056 */       html.append("<p style='margin:0;color:#dc2626;'>Aucune colonne valide n&#39;est configur&eacute;e dans les rubriques.</p>");
/*      */     } else {
/* 2058 */       html.append("<div data-apj-analysis-categories style='display:flex;flex-wrap:wrap;gap:14px;align-items:stretch;'>")
/* 2059 */         .append(rubriquesHtml)
/* 2060 */         .append("</div>");
/*      */     } 
/* 2062 */     html.append("</div>");
/* 2063 */     html.append("<div data-apj-analysis-legend style='display:flex;flex-wrap:wrap;align-items:center;gap:10px 18px;margin-top:14px;padding:10px 12px;background:var(--Onyx-035);border-radius:8px;font-size:12px;'>")
/* 2064 */       .append("<strong style='color:#374151;'>L&eacute;gende</strong>")
/* 2065 */       .append("<span style='display:inline-flex;align-items:center;gap:6px;'><span aria-hidden='true' style='width:10px;height:10px;border-radius:50%;background:var(--Primaire-blue-main-color, #2B68D9);'></span>Colonne</span>")
/* 2066 */       .append("<span style='display:inline-flex;align-items:center;gap:6px;'><span aria-hidden='true' style='width:10px;height:10px;border-radius:50%;background:var(--Success-success-color, #22C55E);'></span>Ligne</span>")
/* 2067 */       .append("<span style='display:inline-flex;align-items:center;gap:6px;'><span aria-hidden='true' style='width:10px;height:10px;border-radius:50%;background:var(--Warning-warning-color, #F59E0B);'></span>Somme</span>")
/* 2068 */       .append("<span style='display:inline-flex;align-items:center;gap:6px;'><span aria-hidden='true' style='width:10px;height:10px;border:1px solid #d1d5db;border-radius:50%;background:#fff;'></span>Disponible</span>")
/* 2069 */       .append("</div>");
/* 2070 */     html.append("<p data-apj-analysis-status role='status' aria-live='polite' style='min-height:18px;margin:10px 0 0;color:#6b7280;font-size:12px;'></p>");
/* 2071 */     html.append("</section>");
/*      */     
/* 2073 */     html.append("<script>\n")
/* 2074 */       .append("(function () {\n")
/* 2075 */       .append("    var root = document.getElementById('").append(idComposant).append("');\n")
/* 2076 */       .append("    if (!root) return;\n")
/* 2077 */       .append("\n")
/* 2078 */       .append("    function init() {\n")
/* 2079 */       .append("        var form = null;\n")
/* 2080 */       .append("        var formId = root.getAttribute('data-form-id');\n")
/* 2081 */       .append("        var contentWrapper = document.querySelector('.content-wrapper');\n")
/* 2082 */       .append("        var wrapperForms = contentWrapper ? contentWrapper.querySelectorAll('form') : [];\n")
/* 2083 */       .append("        for (var wrapperIndex = 0; wrapperIndex < wrapperForms.length; wrapperIndex++) {\n")
/* 2084 */       .append("            if (formId && wrapperForms[wrapperIndex].id === formId) {\n")
/* 2085 */       .append("                form = wrapperForms[wrapperIndex];\n")
/* 2086 */       .append("                break;\n")
/* 2087 */       .append("            }\n")
/* 2088 */       .append("        }\n")
/* 2089 */       .append("        if (!form && wrapperForms.length) form = wrapperForms[0];\n")
/* 2090 */       .append("        if (!form && formId) form = document.getElementById(formId);\n")
/* 2091 */       .append("        var status = root.querySelector('[data-apj-analysis-status]');\n")
/* 2092 */       .append("        var loading = root.querySelector('[data-apj-analysis-loading]');\n")
/* 2093 */       .append("        var source = root.querySelector('[data-apj-analysis-source]');\n")
/* 2094 */       .append("        var chips = root.querySelectorAll('[data-apj-analysis-chip]');\n")
/* 2095 */       .append("        var tables = document.querySelectorAll('table[data-apj-analysis-table]');\n")
/* 2096 */       .append("        var table = null;\n")
/* 2097 */       .append("        var selectedColumn = '';\n")
/* 2098 */       .append("        var submitting = false;\n")
/* 2099 */       .append("        var i;\n")
/* 2100 */       .append("\n")
/* 2101 */       .append("        for (i = 0; i < tables.length; i++) {\n")
/* 2102 */       .append("            if ((root.compareDocumentPosition(tables[i]) & 4) !== 0) {\n")
/* 2103 */       .append("                table = tables[i];\n")
/* 2104 */       .append("                break;\n")
/* 2105 */       .append("            }\n")
/* 2106 */       .append("        }\n")
/* 2107 */       .append("        if (!table && tables.length) table = tables[0];\n")
/* 2108 */       .append("        var zones = table ? table.querySelectorAll('[data-apj-analysis-field]') : [];\n")
/* 2109 */       .append("\n")
/* 2110 */       .append("        function showStatus(message, isError) {\n")
/* 2111 */       .append("            status.textContent = message || '';\n")
/* 2112 */       .append("            status.style.color = isError ? '#dc2626' : '#6b7280';\n")
/* 2113 */       .append("        }\n")
/* 2114 */       .append("\n")
/* 2115 */       .append("        function getField(fieldName) {\n")
/* 2116 */       .append("            return form && form.elements ? form.elements.namedItem(fieldName) : null;\n")
/* 2117 */       .append("        }\n")
/* 2118 */       .append("\n")
/* 2119 */       .append("        function hasOption(select, value) {\n")
/* 2120 */       .append("            if (!select || !select.options) return false;\n")
/* 2121 */       .append("            for (var index = 0; index < select.options.length; index++) {\n")
/* 2122 */       .append("                if (select.options[index].value === value) return true;\n")
/* 2123 */       .append("            }\n")
/* 2124 */       .append("            return false;\n")
/* 2125 */       .append("        }\n")
/* 2126 */       .append("\n")
/* 2127 */       .append("        function getZoneAxis(zone) {\n")
/* 2128 */       .append("            var fieldName = zone.getAttribute('data-apj-analysis-field') || '';\n")
/* 2129 */       .append("            if (fieldName.indexOf('colGroupe') === 0) return 'ligne';\n")
/* 2130 */       .append("            if (fieldName.indexOf('ligneGroupe') === 0) return 'colonne';\n")
/* 2131 */       .append("            if (fieldName.indexOf('colSomme') === 0) return 'somme';\n")
/* 2132 */       .append("            return '';\n")
/* 2133 */       .append("        }\n")
/* 2134 */       .append("\n")
/* 2135 */       .append("        function isAllowedColumn(value, axis) {\n")
/* 2136 */       .append("            for (var chipIndex = 0; chipIndex < chips.length; chipIndex++) {\n")
/* 2137 */       .append("                if (chips[chipIndex].getAttribute('data-column') !== value) continue;\n")
/* 2138 */       .append("                return true;\n")
/* 2139 */       .append("            }\n")
/* 2140 */       .append("            return false;\n")
/* 2141 */       .append("        }\n")
/* 2142 */       .append("\n")
/* 2143 */       .append("        function isSumAllowed(value) {\n")
/* 2144 */       .append("            for (var chipIndex = 0; chipIndex < chips.length; chipIndex++) {\n")
/* 2145 */       .append("                if (chips[chipIndex].getAttribute('data-column') !== value) continue;\n")
/* 2146 */       .append("                return chips[chipIndex].getAttribute('data-sum-allowed') === 'true';\n")
/* 2147 */       .append("            }\n")
/* 2148 */       .append("            return false;\n")
/* 2149 */       .append("        }\n")
/* 2150 */       .append("\n")
/* 2151 */       .append("        function getChipLabel(value) {\n")
/* 2152 */       .append("            if (!value) return '';\n")
/* 2153 */       .append("            for (var chipIndex = 0; chipIndex < chips.length; chipIndex++) {\n")
/* 2154 */       .append("                if (chips[chipIndex].getAttribute('data-column') !== value) continue;\n")
/* 2155 */       .append("                return chips[chipIndex].getAttribute('data-label') || value;\n")
/* 2156 */       .append("            }\n")
/* 2157 */       .append("            return value;\n")
/* 2158 */       .append("        }\n")
/* 2159 */       .append("\n")
/* 2160 */       .append("        function paintChip(chip, usedInfo, selected) {\n")
/* 2161 */       .append("            var used = !!usedInfo;\n")
/* 2162 */       .append("            var famille = usedInfo ? usedInfo.famille : null;\n")
/* 2163 */       .append("            var num = usedInfo ? usedInfo.num : null;\n")
/* 2164 */       .append("            chip.disabled = false;\n")
/* 2165 */       .append("            chip.setAttribute('aria-disabled', used ? 'true' : 'false');\n")
/* 2166 */       .append("            chip.setAttribute('draggable', used ? 'false' : 'true');\n")
/* 2167 */       .append("            chip.title = used ? 'Déjà utilisé dans le tableau' : '';\n")
/* 2168 */       .append("            var couleur = couleurFamille(famille);\n")
/* 2169 */       .append("            chip.style.border = used ? '2px solid ' + couleur : '1px solid ' + (selected ? '#2563eb' : '#d1d5db');\n")
/* 2170 */       .append("            chip.style.background = used ? '#ffffff' : (selected ? '#2563eb' : '#fff');\n")
/* 2171 */       .append("            chip.style.color = used ? 'var(--Text-primary, #1f2937)' : (selected ? '#fff' : '#374151');\n")
/* 2172 */       .append("            chip.style.opacity = '1';\n")
/* 2173 */       .append("            chip.style.cursor = used ? 'not-allowed' : 'grab';\n")
/* 2174 */       .append("            var cancelChip = chip.querySelector('[data-apj-analysis-cancel]');\n")
/* 2175 */       .append("            if (cancelChip) {\n")
/* 2176 */       .append("                cancelChip.style.display = used ? 'inline-flex' : 'none';\n")
/* 2177 */       .append("                cancelChip.style.color = used ? couleur : '#dc2626';\n")
/* 2178 */       .append("            }\n")
/* 2179 */       .append("            var numSpan = chip.querySelector('[data-chip-num]');\n")
/* 2180 */       .append("            if (numSpan) {\n")
/* 2181 */       .append("                if (used && famille === 'colSomme' && num) {\n")
/* 2182 */       .append("                    numSpan.textContent = num;\n")
/* 2183 */       .append("                    numSpan.style.display = 'inline-flex';\n")
/* 2184 */       .append("                } else {\n")
/* 2185 */       .append("                    numSpan.textContent = '';\n")
/* 2186 */       .append("                    numSpan.style.display = 'none';\n")
/* 2187 */       .append("                }\n")
/* 2188 */       .append("            }\n")
/* 2189 */       .append("        }\n")
/* 2190 */       .append("\n")
/* 2191 */       .append("        function getUsedColumns() {\n")
/* 2192 */       .append("            var used = {};\n")
/* 2193 */       .append("            for (var zoneIndex = 0; zoneIndex < zones.length; zoneIndex++) {\n")
/* 2194 */       .append("                var fieldName = zones[zoneIndex].getAttribute('data-apj-analysis-field') || '';\n")
/* 2195 */       .append("                var select = getField(fieldName);\n")
/* 2196 */       .append("                if (select && select.value && select.value !== '-') {\n")
/* 2197 */       .append("                    var fam = familleZone(zones[zoneIndex]);\n")
/* 2198 */       .append("                    var num = null;\n")
/* 2199 */       .append("                    var numMatch = fieldName.match(/\\d+$/);\n")
/* 2200 */       .append("                    if (numMatch) num = parseInt(numMatch[0], 10);\n")
/* 2201 */       .append("                    used[select.value] = { famille: fam, num: num, fieldName: fieldName };\n")
/* 2202 */       .append("                }\n")
/* 2203 */       .append("            }\n")
/* 2204 */       .append("            return used;\n")
/* 2205 */       .append("        }\n")
/* 2206 */       .append("\n")
/* 2207 */       .append("        function isColumnUsed(value) {\n")
/* 2208 */       .append("            return !!getUsedColumns()[value];\n")
/* 2209 */       .append("        }\n")
/* 2210 */       .append("\n")
/* 2211 */       .append("        function getSortScore(chip, usedInfo) {\n")
/* 2212 */       .append("            if (!usedInfo) {\n")
/* 2213 */       .append("                var orig = parseInt(chip.getAttribute('data-original-index'), 10);\n")
/* 2214 */       .append("                return 10000 + (isNaN(orig) ? 0 : orig);\n")
/* 2215 */       .append("            }\n")
/* 2216 */       .append("            if (usedInfo.famille === 'colSomme') return 100 + (usedInfo.num || 0);\n")
/* 2217 */       .append("            if (usedInfo.famille === 'colGroupe') return 200 + (usedInfo.num || 0);\n")
/* 2218 */       .append("            if (usedInfo.famille === 'ligneGroupe') return 300 + (usedInfo.num || 0);\n")
/* 2219 */       .append("            return 5000;\n")
/* 2220 */       .append("        }\n")
/* 2221 */       .append("\n")
/* 2222 */       .append("        function refreshUsedChips() {\n")
/* 2223 */       .append("            var used = getUsedColumns();\n")
/* 2224 */       .append("            for (var chipIndex = 0; chipIndex < chips.length; chipIndex++) {\n")
/* 2225 */       .append("                var chip = chips[chipIndex];\n")
/* 2226 */       .append("                var value = chip.getAttribute('data-column');\n")
/* 2227 */       .append("                var usedInfo = used[value] || null;\n")
/* 2228 */       .append("                if (usedInfo) chip.setAttribute('aria-pressed', 'false');\n")
/* 2229 */       .append("                paintChip(chip, usedInfo, chip.getAttribute('aria-pressed') === 'true');\n")
/* 2230 */       .append("            }\n")
/* 2231 */       .append("            var categories = root.querySelectorAll('[data-apj-analysis-category]');\n")
/* 2232 */       .append("            for (var catIndex = 0; catIndex < categories.length; catIndex++) {\n")
/* 2233 */       .append("                var ul = categories[catIndex].querySelector('ul');\n")
/* 2234 */       .append("                if (!ul) continue;\n")
/* 2235 */       .append("                var liItems = Array.prototype.slice.call(ul.children);\n")
/* 2236 */       .append("                liItems.sort(function (a, b) {\n")
/* 2237 */       .append("                    var chipA = a.querySelector('[data-apj-analysis-chip]');\n")
/* 2238 */       .append("                    var chipB = b.querySelector('[data-apj-analysis-chip]');\n")
/* 2239 */       .append("                    if (!chipA || !chipB) return 0;\n")
/* 2240 */       .append("                    var valA = chipA.getAttribute('data-column');\n")
/* 2241 */       .append("                    var valB = chipB.getAttribute('data-column');\n")
/* 2242 */       .append("                    return getSortScore(chipA, used[valA] || null) - getSortScore(chipB, used[valB] || null);\n")
/* 2243 */       .append("                });\n")
/* 2244 */       .append("                for (var sortIdx = 0; sortIdx < liItems.length; sortIdx++) {\n")
/* 2245 */       .append("                    ul.appendChild(liItems[sortIdx]);\n")
/* 2246 */       .append("                }\n")
/* 2247 */       .append("            }\n")
/* 2248 */       .append("            if (selectedColumn && used[selectedColumn]) {\n")
/* 2249 */       .append("                selectedColumn = '';\n")
/* 2250 */       .append("            }\n")
/* 2251 */       .append("        }\n")
/* 2252 */       .append("\n")
/* 2253 */       .append("        function selectChip(chip) {\n")
/* 2254 */       .append("            var chipLabel = chip.getAttribute('data-label') || chip.getAttribute('data-column') || 'Cette colonne';\n")
/* 2255 */       .append("            if (chip.disabled || chip.getAttribute('aria-disabled') === 'true') {\n")
/* 2256 */       .append("                showStatus(chipLabel + ' est d\\u00e9j\\u00e0 utilis\\u00e9e dans le tableau.', true);\n")
/* 2257 */       .append("                return;\n")
/* 2258 */       .append("            }\n")
/* 2259 */       .append("            selectedColumn = chip.getAttribute('data-column') || '';\n")
/* 2260 */       .append("            for (var chipIndex = 0; chipIndex < chips.length; chipIndex++) {\n")
/* 2261 */       .append("                var selected = chips[chipIndex] === chip;\n")
/* 2262 */       .append("                chips[chipIndex].setAttribute('aria-pressed', selected ? 'true' : 'false');\n")
/* 2263 */       .append("            }\n")
/* 2264 */       .append("            refreshUsedChips();\n")
/* 2265 */       .append("            showStatus(chipLabel + ' s\\u00e9lectionn\\u00e9e : touchez sa cible dans le tableau.', false);\n")
/* 2266 */       .append("        }\n")
/* 2267 */       .append("\n")
/* 2268 */       .append("        function paintZone(zone, highlighted, isError) {\n")
/* 2269 */       .append("            var famille = familleZone(zone);\n")
/* 2270 */       .append("            var couleur = isError ? '#dc2626' : couleurFamille(famille);\n")
/* 2271 */       .append("            var bg = isError ? '#fef2f2' : '';\n")
/* 2272 */       .append("            var targets = zone.tagName === 'TR' ? zone.querySelectorAll('th,td') : [zone];\n")
/* 2273 */       .append("            for (var targetIndex = 0; targetIndex < targets.length; targetIndex++) {\n")
/* 2274 */       .append("                targets[targetIndex].style.backgroundColor = bg;\n")
/* 2275 */       .append("                if (highlighted) {\n")
/* 2276 */       .append("                    if (!targets[targetIndex].hasAttribute('data-apj-analysis-original-border')) {\n")
/* 2277 */       .append("                        targets[targetIndex].setAttribute('data-apj-analysis-original-border', targets[targetIndex].style.border || '');\n")
/* 2278 */       .append("                        targets[targetIndex].setAttribute('data-apj-analysis-original-border-color', targets[targetIndex].style.borderColor || '');\n")
/* 2279 */       .append("                    }\n")
/* 2280 */       .append("                    if (targets[targetIndex].tagName === 'SPAN') {\n")
/* 2281 */       .append("                        targets[targetIndex].style.border = '2px dashed ' + couleur;\n")
/* 2282 */       .append("                    } else {\n")
/* 2283 */       .append("                        targets[targetIndex].style.borderColor = couleur;\n")
/* 2284 */       .append("                    }\n")
/* 2285 */       .append("                } else if (targets[targetIndex].hasAttribute('data-apj-analysis-original-border')) {\n")
/* 2286 */       .append("                    targets[targetIndex].style.border = targets[targetIndex].getAttribute('data-apj-analysis-original-border');\n")
/* 2287 */       .append("                    targets[targetIndex].style.borderColor = targets[targetIndex].getAttribute('data-apj-analysis-original-border-color');\n")
/* 2288 */       .append("                    targets[targetIndex].removeAttribute('data-apj-analysis-original-border');\n")
/* 2289 */       .append("                    targets[targetIndex].removeAttribute('data-apj-analysis-original-border-color');\n")
/* 2290 */       .append("                }\n")
/* 2291 */       .append("            }\n")
/* 2292 */       .append("        }\n")
/* 2293 */       .append("\n")
/* 2294 */       .append("        function highlightField(fieldName, highlighted, isError) {\n")
/* 2295 */       .append("            for (var zoneIndex = 0; zoneIndex < zones.length; zoneIndex++) {\n")
/* 2296 */       .append("                if (zones[zoneIndex].getAttribute('data-apj-analysis-field') === fieldName) {\n")
/* 2297 */       .append("                    paintZone(zones[zoneIndex], highlighted, isError);\n")
/* 2298 */       .append("                }\n")
/* 2299 */       .append("            }\n")
/* 2300 */       .append("        }\n")
/* 2301 */       .append("\n")
/* 2302 */       .append("        function setBusy() {\n")
/* 2303 */       .append("            root.setAttribute('aria-busy', 'true');\n")
/* 2304 */       .append("            loading.style.display = 'inline';\n")
/* 2305 */       .append("            source.style.pointerEvents = 'none';\n")
/* 2306 */       .append("            source.style.opacity = '0.55';\n")
/* 2307 */       .append("            if (table) {\n")
/* 2308 */       .append("                table.style.pointerEvents = 'none';\n")
/* 2309 */       .append("                table.style.opacity = '0.6';\n")
/* 2310 */       .append("            }\n")
/* 2311 */       .append("        }\n")
/* 2312 */       .append("\n")
/* 2313 */       .append("        function dispatchChange(select) {\n")
/* 2314 */       .append("            var changeEvent;\n")
/* 2315 */       .append("            if (typeof Event === 'function') {\n")
/* 2316 */       .append("                changeEvent = new Event('change', { bubbles: true });\n")
/* 2317 */       .append("            } else {\n")
/* 2318 */       .append("                changeEvent = document.createEvent('Event');\n")
/* 2319 */       .append("                changeEvent.initEvent('change', true, true);\n")
/* 2320 */       .append("            }\n")
/* 2321 */       .append("            select.dispatchEvent(changeEvent);\n")
/* 2322 */       .append("        }\n")
/* 2323 */       .append("\n")
/* 2324 */       .append("        function isGroupField(nom) {\n")
/* 2325 */       .append("            return nom.indexOf('colGroupe') === 0 || nom.indexOf('ligneGroupe') === 0 || nom.indexOf('colSomme') === 0;\n")
/* 2326 */       .append("        }\n")
/* 2327 */       .append("\n")
/* 2328 */       .append("        function familleDeCle(cle) {\n")
/* 2329 */       .append("            if (cle.indexOf('colGroupe') === 0) return 'colGroupe';\n")
/* 2330 */       .append("            if (cle.indexOf('ligneGroupe') === 0) return 'ligneGroupe';\n")
/* 2331 */       .append("            if (cle.indexOf('colSomme') === 0) return 'colSomme';\n")
/* 2332 */       .append("            return null;\n")
/* 2333 */       .append("        }\n")
/* 2334 */       .append("\n")
/* 2335 */       .append("        function familleZone(zone) {\n")
/* 2336 */       .append("            return familleDeCle(zone.getAttribute('data-apj-analysis-field') || '');\n")
/* 2337 */       .append("        }\n")
/* 2338 */       .append("\n")
/* 2339 */       .append("        function couleurFamille(famille) {\n")
/* 2340 */       .append("            if (famille === 'colGroupe') return 'var(--Success-success-color, #22C55E)';\n")
/* 2341 */       .append("            if (famille === 'ligneGroupe') return 'var(--Primaire-blue-main-color, #2B68D9)';\n")
/* 2342 */       .append("            if (famille === 'colSomme') return 'var(--Warning-warning-color, #F59E0B)';\n")
/* 2343 */       .append("            return '#2563eb';\n")
/* 2344 */       .append("        }\n")
/* 2345 */       .append("\n")
/* 2346 */       .append("        function lireParametresUrl() {\n")
/* 2347 */       .append("            var params = {};\n")
/* 2348 */       .append("            var requete = window.location.search || '';\n")
/* 2349 */       .append("            requete = requete.charAt(0) === '?' ? requete.substring(1) : requete;\n")
/* 2350 */       .append("            var morceaux = requete.split('&');\n")
/* 2351 */       .append("            for (var m = 0; m < morceaux.length; m++) {\n")
/* 2352 */       .append("                if (!morceaux[m]) continue;\n")
/* 2353 */       .append("                var egal = morceaux[m].indexOf('=');\n")
/* 2354 */       .append("                var cle = egal === -1 ? morceaux[m] : morceaux[m].substring(0, egal);\n")
/* 2355 */       .append("                var valeur = egal === -1 ? '' : morceaux[m].substring(egal + 1);\n")
/* 2356 */       .append("                try { cle = decodeURIComponent(cle); } catch (e) {}\n")
/* 2357 */       .append("                try { valeur = decodeURIComponent(valeur); } catch (e) {}\n")
/* 2358 */       .append("                params[cle] = valeur;\n")
/* 2359 */       .append("            }\n")
/* 2360 */       .append("            return params;\n")
/* 2361 */       .append("        }\n")
/* 2362 */       .append("\n")
/* 2363 */       .append("        function criteresFormulaire() {\n")
/* 2364 */       .append("            var params = {};\n")
/* 2365 */       .append("            if (!form || !form.elements) return params;\n")
/* 2366 */       .append("            for (var c = 0; c < form.elements.length; c++) {\n")
/* 2367 */       .append("                var el = form.elements[c];\n")
/* 2368 */       .append("                if (!el || !el.name || el.disabled) continue;\n")
/* 2369 */       .append("                if (isGroupField(el.name)) continue;\n")
/* 2370 */       .append("                if ((el.type === 'checkbox' || el.type === 'radio') && !el.checked) continue;\n")
/* 2371 */       .append("                var valeur = el.value === undefined ? '' : el.value;\n")
/* 2372 */       .append("                if (valeur === null || valeur === '' || valeur === '-') continue;\n")
/* 2373 */       .append("                params[el.name] = valeur;\n")
/* 2374 */       .append("            }\n")
/* 2375 */       .append("            return params;\n")
/* 2376 */       .append("        }\n")
/* 2377 */       .append("\n")
/* 2378 */       .append("        function obtenirGroupesNettoyes(familleAjout, valeurAjout, valeurRetrait) {\n")
/* 2379 */       .append("            var url = lireParametresUrl();\n")
/* 2380 */       .append("            var parFamille = { 'colGroupe': [], 'ligneGroupe': [], 'colSomme': [] };\n")
/* 2381 */       .append("\n")
/* 2382 */       .append("            function ajouterValeur(fam, val) {\n")
/* 2383 */       .append("                if (!fam || !val || val === '' || val === '-') return;\n")
/* 2384 */       .append("                if (valeurRetrait && val.toLowerCase() === valeurRetrait.toLowerCase()) return;\n")
/* 2385 */       .append("                if (!parFamille[fam]) parFamille[fam] = [];\n")
/* 2386 */       .append("                for (var v = 0; v < parFamille[fam].length; v++) {\n")
/* 2387 */       .append("                    if (parFamille[fam][v].toLowerCase() === val.toLowerCase()) return;\n")
/* 2388 */       .append("                }\n")
/* 2389 */       .append("                parFamille[fam].push(val);\n")
/* 2390 */       .append("            }\n")
/* 2391 */       .append("\n")
/* 2392 */       .append("            var clesSorted = [];\n")
/* 2393 */       .append("            for (var keyUrl in url) {\n")
/* 2394 */       .append("                if (url.hasOwnProperty(keyUrl) && isGroupField(keyUrl)) {\n")
/* 2395 */       .append("                    var fUrl = familleDeCle(keyUrl);\n")
/* 2396 */       .append("                    var nUrl = parseInt(keyUrl.replace(/^[a-zA-Z]+/, ''), 10);\n")
/* 2397 */       .append("                    clesSorted.push({ key: keyUrl, fam: fUrl, num: isNaN(nUrl) ? 99 : nUrl, val: url[keyUrl] });\n")
/* 2398 */       .append("                }\n")
/* 2399 */       .append("            }\n")
/* 2400 */       .append("            clesSorted.sort(function (a, b) { return a.num - b.num; });\n")
/* 2401 */       .append("            for (var idx = 0; idx < clesSorted.length; idx++) {\n")
/* 2402 */       .append("                ajouterValeur(clesSorted[idx].fam, clesSorted[idx].val);\n")
/* 2403 */       .append("            }\n")
/* 2404 */       .append("\n")
/* 2405 */       .append("            if (form && form.elements) {\n")
/* 2406 */       .append("                for (var s = 0; s < form.elements.length; s++) {\n")
/* 2407 */       .append("                    var el = form.elements[s];\n")
/* 2408 */       .append("                    if (!el || !el.name || el.disabled || !isGroupField(el.name)) continue;\n")
/* 2409 */       .append("                    var famEl = familleDeCle(el.name);\n")
/* 2410 */       .append("                    if (parFamille[famEl]) {\n")
/* 2411 */       .append("                        var valEl = el.value === undefined ? '' : el.value;\n")
/* 2412 */       .append("                        ajouterValeur(famEl, valEl);\n")
/* 2413 */       .append("                    }\n")
/* 2414 */       .append("                }\n")
/* 2415 */       .append("            }\n")
/* 2416 */       .append("\n")
/* 2417 */       .append("            if (familleAjout && valeurAjout) {\n")
/* 2418 */       .append("                for (var fOther in parFamille) {\n")
/* 2419 */       .append("                    if (!parFamille.hasOwnProperty(fOther)) continue;\n")
/* 2420 */       .append("                    var idxVal = parFamille[fOther].indexOf(valeurAjout);\n")
/* 2421 */       .append("                    if (idxVal !== -1) parFamille[fOther].splice(idxVal, 1);\n")
/* 2422 */       .append("                }\n")
/* 2423 */       .append("                ajouterValeur(familleAjout, valeurAjout);\n")
/* 2424 */       .append("            }\n")
/* 2425 */       .append("\n")
/* 2426 */       .append("            var resultat = {};\n")
/* 2427 */       .append("            var familles = ['colGroupe', 'ligneGroupe', 'colSomme'];\n")
/* 2428 */       .append("            for (var fIdx = 0; fIdx < familles.length; fIdx++) {\n")
/* 2429 */       .append("                var famNom = familles[fIdx];\n")
/* 2430 */       .append("                var listeVals = parFamille[famNom];\n")
/* 2431 */       .append("                for (var lIdx = 0; lIdx < listeVals.length; lIdx++) {\n")
/* 2432 */       .append("                    resultat[famNom + (lIdx + 1)] = listeVals[lIdx];\n")
/* 2433 */       .append("                }\n")
/* 2434 */       .append("            }\n")
/* 2435 */       .append("            return resultat;\n")
/* 2436 */       .append("        }\n")
/* 2437 */       .append("\n")
/* 2438 */       .append("        function serialiser(params) {\n")
/* 2439 */       .append("            var ordre = { 'colGroupe': 0, 'ligneGroupe': 1, 'colSomme': 2 };\n")
/* 2440 */       .append("            var groupes = [];\n")
/* 2441 */       .append("            var autres = [];\n")
/* 2442 */       .append("            for (var cle in params) {\n")
/* 2443 */       .append("                if (!params.hasOwnProperty(cle)) continue;\n")
/* 2444 */       .append("                if (isGroupField(cle)) {\n")
/* 2445 */       .append("                    var fam = familleDeCle(cle);\n")
/* 2446 */       .append("                    var num = parseInt(cle.replace(/^[a-zA-Z]+/, ''), 10);\n")
/* 2447 */       .append("                    groupes.push({ cle: cle, valeur: params[cle], range: ordre[fam] === undefined ? 9 : ordre[fam], num: isNaN(num) ? 9999 : num });\n")
/* 2448 */       .append("                } else {\n")
/* 2449 */       .append("                    autres.push(cle);\n")
/* 2450 */       .append("                }\n")
/* 2451 */       .append("            }\n")
/* 2452 */       .append("            groupes.sort(function (a, b) {\n")
/* 2453 */       .append("                if (a.range !== b.range) return a.range - b.range;\n")
/* 2454 */       .append("                return a.num - b.num;\n")
/* 2455 */       .append("            });\n")
/* 2456 */       .append("            autres.sort();\n")
/* 2457 */       .append("            var partie = [];\n")
/* 2458 */       .append("            for (var g = 0; g < groupes.length; g++) {\n")
/* 2459 */       .append("                partie.push(encodeURIComponent(groupes[g].cle) + '=' + encodeURIComponent(groupes[g].valeur));\n")
/* 2460 */       .append("            }\n")
/* 2461 */       .append("            for (var a = 0; a < autres.length; a++) {\n")
/* 2462 */       .append("                var cleA = autres[a];\n")
/* 2463 */       .append("                partie.push(encodeURIComponent(cleA) + '=' + encodeURIComponent(params[cleA]));\n")
/* 2464 */       .append("            }\n")
/* 2465 */       .append("            return partie.join('&');\n")
/* 2466 */       .append("        }\n")
/* 2467 */       .append("\n")
/* 2468 */       .append("        function rechargerAnalyse(famille, valeurAjout, valeurRetrait) {\n")
/* 2469 */       .append("            var params = lireParametresUrl();\n")
/* 2470 */       .append("            var criteres = criteresFormulaire();\n")
/* 2471 */       .append("            var groupesNettoyes = obtenirGroupesNettoyes(famille, valeurAjout, valeurRetrait);\n")
/* 2472 */       .append("            var resultat = {};\n")
/* 2473 */       .append("            for (var c in criteres) if (criteres.hasOwnProperty(c)) resultat[c] = criteres[c];\n")
/* 2474 */       .append("            for (var p in params) {\n")
/* 2475 */       .append("                if (params.hasOwnProperty(p) && !isGroupField(p) && !resultat.hasOwnProperty(p)) {\n")
/* 2476 */       .append("                    resultat[p] = params[p];\n")
/* 2477 */       .append("                }\n")
/* 2478 */       .append("            }\n")
/* 2479 */       .append("            for (var g in groupesNettoyes) if (groupesNettoyes.hasOwnProperty(g)) resultat[g] = groupesNettoyes[g];\n")
/* 2480 */       .append("            submitting = true;\n")
/* 2481 */       .append("            setBusy();\n")
/* 2482 */       .append("            showStatus('Actualisation de l\\u2019analyse...', false);\n")
/* 2483 */       .append("            window.location.href = window.location.pathname + '?' + serialiser(resultat);\n")
/* 2484 */       .append("        }\n")
/* 2485 */       .append("\n")
/* 2486 */       .append("        function applyValue(zone, value) {\n")
/* 2487 */       .append("            if (submitting || !value) return;\n")
/* 2488 */       .append("            var targetAxis = getZoneAxis(zone);\n")
/* 2489 */       .append("            var label = getChipLabel(value);\n")
/* 2490 */       .append("            if (targetAxis === 'somme' && !isSumAllowed(value)) {\n")
/* 2491 */       .append("                var msg = 'Impossible de sommer la colonne non numerique ' + label + '.';\n")
/* 2492 */       .append("                showStatus(msg, true);\n")
/* 2493 */       .append("                alert('Erreur : Impossible de sommer la colonne non numerique \\'' + label + '\\'. Seuls les nombres peuvent etre sommes.');\n")
/* 2494 */       .append("                return;\n")
/* 2495 */       .append("            }\n")
/* 2496 */       .append("            if (!isAllowedColumn(value, targetAxis)) {\n")
/* 2497 */       .append("                showStatus('La colonne ' + label + ' n\\u2019est pas autoris\\u00e9e sur l\\u2019axe ' + targetAxis + '.', true);\n")
/* 2498 */       .append("                return;\n")
/* 2499 */       .append("            }\n")
/* 2500 */       .append("            if (isColumnUsed(value)) {\n")
/* 2501 */       .append("                showStatus(label + ' est d\\u00e9j\\u00e0 utilis\\u00e9e dans le tableau.', true);\n")
/* 2502 */       .append("                return;\n")
/* 2503 */       .append("            }\n")
/* 2504 */       .append("            var famille = familleZone(zone);\n")
/* 2505 */       .append("            rechargerAnalyse(famille, value, null);\n")
/* 2506 */       .append("        }\n")
/* 2507 */       .append("\n")
/* 2508 */       .append("        if (!form || !table || zones.length === 0) {\n")
/* 2509 */       .append("            source.style.pointerEvents = 'none';\n")
/* 2510 */       .append("            source.style.opacity = '0.55';\n")
/* 2511 */       .append("            showStatus(!form ? 'Formulaire d\\u2019analyse introuvable.' : 'Tableau d\\u2019analyse introuvable.', true);\n")
/* 2512 */       .append("            return;\n")
/* 2513 */       .append("        }\n")
/* 2514 */       .append("\n")
/* 2515 */       .append("        for (i = 0; i < chips.length; i++) {\n")
/* 2516 */       .append("            chips[i].setAttribute('data-original-index', i.toString());\n")
/* 2517 */       .append("            chips[i].addEventListener('click', function () { selectChip(this); });\n")
/* 2518 */       .append("            chips[i].addEventListener('dragstart', function (event) {\n")
/* 2519 */       .append("                if (this.disabled || this.getAttribute('aria-disabled') === 'true') {\n")
/* 2520 */       .append("                    event.preventDefault();\n")
/* 2521 */       .append("                    return;\n")
/* 2522 */       .append("                }\n")
/* 2523 */       .append("                selectChip(this);\n")
/* 2524 */       .append("                event.dataTransfer.effectAllowed = 'copy';\n")
/* 2525 */       .append("                event.dataTransfer.setData('text/plain', this.getAttribute('data-column'));\n")
/* 2526 */       .append("                this.style.opacity = '0.55';\n")
/* 2527 */       .append("            });\n")
/* 2528 */       .append("            chips[i].addEventListener('dragend', function () {\n")
/* 2529 */       .append("                this.style.opacity = '1';\n")
/* 2530 */       .append("                for (var zoneIndex = 0; zoneIndex < zones.length; zoneIndex++) paintZone(zones[zoneIndex], false, false);\n")
/* 2531 */       .append("            });\n")
/* 2532 */       .append("            var cancelChip = chips[i].querySelector('[data-apj-analysis-cancel]');\n")
/* 2533 */       .append("            if (cancelChip) cancelChip.addEventListener('click', function (event) {\n")
/* 2534 */       .append("                event.stopPropagation();\n")
/* 2535 */       .append("                event.preventDefault();\n")
/* 2536 */       .append("                var chip = this.closest('[data-apj-analysis-chip]');\n")
/* 2537 */       .append("                var value = chip ? chip.getAttribute('data-column') : '';\n")
/* 2538 */       .append("                if (!value) return;\n")
/* 2539 */       .append("                selectedColumn = '';\n")
/* 2540 */       .append("                rechargerAnalyse(null, null, value);\n")
/* 2541 */       .append("            });\n")
/* 2542 */       .append("        }\n")
/* 2543 */       .append("\n")
/* 2544 */       .append("        for (i = 0; i < zones.length; i++) {\n")
/* 2545 */       .append("            zones[i].addEventListener('dragover', function (event) {\n")
/* 2546 */       .append("                event.preventDefault();\n")
/* 2547 */       .append("                var axis = getZoneAxis(this);\n")
/* 2548 */       .append("                var isSumNotAllowed = axis === 'somme' && !!selectedColumn && !isSumAllowed(selectedColumn);\n")
/* 2549 */       .append("                var allowed = !!selectedColumn && !isColumnUsed(selectedColumn) && isAllowedColumn(selectedColumn, axis);\n")
/* 2550 */       .append("                event.dataTransfer.dropEffect = allowed ? 'copy' : 'none';\n")
/* 2551 */       .append("                if (isSumNotAllowed) {\n")
/* 2552 */       .append("                    highlightField(this.getAttribute('data-apj-analysis-field'), true, true);\n")
/* 2553 */       .append("                    showStatus('Impossible de sommer la colonne \\'' + getChipLabel(selectedColumn) + '\\' car ce n est pas un nombre.', true);\n")
/* 2554 */       .append("                } else {\n")
/* 2555 */       .append("                    highlightField(this.getAttribute('data-apj-analysis-field'), allowed, false);\n")
/* 2556 */       .append("                }\n")
/* 2557 */       .append("            });\n")
/* 2558 */       .append("            zones[i].addEventListener('dragleave', function (event) {\n")
/* 2559 */       .append("                if (!event.relatedTarget || !this.contains(event.relatedTarget)) {\n")
/* 2560 */       .append("                    highlightField(this.getAttribute('data-apj-analysis-field'), false, false);\n")
/* 2561 */       .append("                }\n")
/* 2562 */       .append("            });\n")
/* 2563 */       .append("            zones[i].addEventListener('drop', function (event) {\n")
/* 2564 */       .append("                event.preventDefault();\n")
/* 2565 */       .append("                event.stopPropagation();\n")
/* 2566 */       .append("                highlightField(this.getAttribute('data-apj-analysis-field'), false);\n")
/* 2567 */       .append("                applyValue(this, event.dataTransfer.getData('text/plain') || selectedColumn);\n")
/* 2568 */       .append("            });\n")
/* 2569 */       .append("            zones[i].addEventListener('click', function (event) {\n")
/* 2570 */       .append("                if (!selectedColumn) return;\n")
/* 2571 */       .append("                event.preventDefault();\n")
/* 2572 */       .append("                event.stopPropagation();\n")
/* 2573 */       .append("                applyValue(this, selectedColumn);\n")
/* 2574 */       .append("            });\n")
/* 2575 */       .append("            zones[i].addEventListener('keydown', function (event) {\n")
/* 2576 */       .append("                if ((event.key === 'Enter' || event.key === ' ') && selectedColumn) {\n")
/* 2577 */       .append("                    event.preventDefault();\n")
/* 2578 */       .append("                    applyValue(this, selectedColumn);\n")
/* 2579 */       .append("                }\n")
/* 2580 */       .append("            });\n")
/* 2581 */       .append("        }\n")
/* 2582 */       .append("\n")
/* 2583 */       .append("        form.addEventListener('submit', setBusy);\n")
/* 2584 */       .append("        for (var zoneIndex = 0; zoneIndex < zones.length; zoneIndex++) paintZone(zones[zoneIndex], false);\n")
/* 2585 */       .append("        refreshUsedChips();\n")
/* 2586 */       .append("    }\n")
/* 2587 */       .append("\n")
/* 2588 */       .append("    if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);\n")
/* 2589 */       .append("    else init();\n")
/* 2590 */       .append("})();\n")
/* 2591 */       .append("</script>");
/* 2592 */     return html.toString();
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
/*      */   public String getDragAndDropColumnChangerHtml(String idForm, LinkedHashMap<String, String[]> rubriques, String[] colonnesSomme) throws Exception {
/* 2606 */     setRubriquesAnalyse(rubriques);
/* 2607 */     setColonnesSommeAutorisees(colonnesSomme);
/* 2608 */     return getDragAndDropColumnChangerHtml(idForm);
/*      */   }
/*      */   
/*      */   private void ajouterChipAnalyse(StringBuilder html, bean.Champ colonne, boolean sommeAutorisee) {
/* 2612 */     String nomEchappe = Utilitaire.escapeHtml(colonne.getNomColonne());
/* 2613 */     String libelleEchappe = Utilitaire.escapeHtml(StringEscapeUtils.unescapeHtml4(colonne.getLibelleAfficheAnnotation()));
/* 2614 */     html.append("<li style='display:block;'><button type='button' data-apj-analysis-chip data-column='")
/* 2615 */       .append(nomEchappe)
/* 2616 */       .append("' data-label='").append(libelleEchappe)
/* 2617 */       .append("' data-sum-allowed='").append(sommeAutorisee)
/* 2618 */       .append("' draggable='true' aria-pressed='false' style='display:inline-flex;align-items:center;gap:4px;min-height:36px;padding:8px 10px;color:var(--Text-primary);background:var(--White,#fff);border:1px solid var(--Input-Border);border-radius:6px;cursor:grab;font:inherit;line-height:1;text-align:start'>")
/* 2619 */       .append("<span aria-hidden='true' style='color:#9ca3af;font-size:16px;line-height:1;'>&#8942;&#8942;</span>")
/* 2620 */       .append("<span data-chip-label>").append(libelleEchappe).append("</span>")
/* 2621 */       .append("<span data-chip-num style='display:none;align-items:center;justify-content:center;width:18px;height:18px;font-size:11px;font-weight:700;border-radius:4px;background:var(--Warning-warning-color, #F59E0B);color:#ffffff;margin-left:2px;'></span>")
/* 2622 */       .append("<span class='material-symbols-rounded' data-apj-analysis-cancel title='Retirer la colonne' aria-label='Retirer la colonne' style='display:none;color:#dc2626;font-size:20px;line-height:1;cursor:pointer;'>cancel</span>")
/* 2623 */       .append("</button></li>");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makePagination() throws Exception {
/* 2632 */     String lang = String.valueOf(getReq().getSession().getAttribute("lang"));
/* 2633 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/*      */     
/* 2635 */     int pageCutLow = getNumPage() - 1;
/* 2636 */     int pageCutHigh = getNumPage() + 1;
/*      */     
/* 2638 */     String retour = "";
/* 2639 */     retour = retour + "<nav aria-label=\"Page navigation\" >\r\n<ul class=\"pagination\">\r\n";
/*      */ 
/*      */     
/* 2642 */     retour = retour + "<li><span class='page-link btn btn-secondary btn-small' >Page: " + getNumPage() + " sur " + getNombrePage() + " </span></li>\r\n";
/* 2643 */     retour = retour + "<li class=\"page-item" + ((getNumPage() <= 1) ? " disabled" : "") + "\"><a class=\"page-link btn btn-secondary btn-small\" href=" + ((getNumPage() > 1) ? (getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() - 1) + getApresLienPage()) : "#") + "><i  class=\"material-symbols-rounded\">chevron_left</i></a></li>\r\n";
/*      */     
/* 2645 */     retour = retour + "<li class=\"page-item" + ((getNumPage() >= getNombrePage()) ? " disabled" : "") + "\"><a class=\"page-link btn btn-secondary btn-small\" href=" + ((getNumPage() < getNombrePage()) ? (getLien() + "?but=" + getApres() + "&recap=" + getFormu().getRecapcheck() + "&premier=" + getPremier() + "&numPag=" + String.valueOf(getNumPage() + 1) + getApresLienPage()) : "#") + "><i  class=\"material-symbols-rounded\">chevron_right</i></a></li>\r\n";
/* 2646 */     retour = retour + "<li><button type='button'  class=\"page-link btn btn-secondary btn-small\" href=\"#\" onclick='expandTable()' ><i  class=\"material-symbols-rounded\">unfold_more</i></button></li>\r\n";
/* 2647 */     retour = retour + "</ul>\r\n</nav>";
/*      */     
/* 2649 */     retour = retour + "<script>";
/* 2650 */     retour = retour + "function expandTable() {\n    // Toggle la classe .expand sur l'Ã©lÃ©ment .box.table-box\n    const tableBox = document.querySelector('.box.table-box');\n    if (tableBox) {\n        tableBox.classList.toggle('expand');\n    }\n\n    // Toggle entre unfold_more et unfold_less sur l'icÃ´ne Material Symbols\n    const expandIcon = document.querySelector('.expand-icon');\n    if (expandIcon) {\n        if (expandIcon.textContent.trim() === 'unfold_more') {\n            expandIcon.textContent = 'unfold_less';\n        } else {\n            expandIcon.textContent = 'unfold_more';\n        }\n    }\n}\n";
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
/*      */ 
/*      */     
/* 2667 */     retour = retour + "</script>";
/*      */ 
/*      */     
/* 2670 */     getTableau().setPagination(retour);
/*      */     
/* 2672 */     setNbObject((getListe()).length + " r&eacute;sultats sur " + Utilitaire.formaterSansVirgule(this.rs.getSommeEtNombre()[getNombreColonneSomme()]));
/*      */   }
/*      */   
/*      */   public Map<String, String[]> transformerEtiquetteToMap() throws Exception {
/* 2676 */     Map<String, String[]> map = (Map)new HashMap<>();
/*      */     try {
/* 2678 */       ValeurEtiquette[][] val = getTableau().getValeurEtiquette();
/* 2679 */       for (int i = 0; i < val.length; i++) {
/* 2680 */         for (int j = 0; j < (val[i]).length; j++) {
/* 2681 */           String[] tabString = val[i][1].getValeur().split("<BR>");
/* 2682 */           for (int k = 0; k < tabString.length; k++) {
/* 2683 */             tabString[k] = tabString[k].replace(" ", "");
/*      */           }
/* 2685 */           if (!val[i][0].getValeur().trim().isEmpty()) {
/* 2686 */             map.put(val[i][0].getValeur(), tabString);
/*      */           }
/*      */         }
/*      */       
/*      */       } 
/* 2691 */     } catch (Exception e) {
/* 2692 */       e.printStackTrace();
/* 2693 */       throw new Exception("Erreur lors de la transformation");
/*      */     } 
/* 2695 */     return map;
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageRechercheGroupe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */