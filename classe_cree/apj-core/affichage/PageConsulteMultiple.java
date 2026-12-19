/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.Champ;
/*     */ import bean.ClassEtat;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Field;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import user.UserEJB;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PageConsulteMultiple
/*     */   extends Page
/*     */ {
/*     */   private Champ[] listeChamp;
/*     */   private Champ[][] listeChampfle;
/*     */   private ClassMAPTable critere;
/*     */   private ClassMAPTable criterefille;
/*     */   private ClassMAPTable[] listeFille;
/*     */   private String[] libAffichage;
/*     */   private String[] libAffichagefille;
/*  27 */   private String cssTableau = "monographe";
/*     */   private String apres;
/*  29 */   private String apresLienPage = "";
/*     */   private String donnee;
/*  31 */   private String bute = "";
/*     */   private String titre;
/*     */   private boolean canUploadFile = true;
/*  34 */   private String fichier_table_cible = "ATTACHER_FICHIER";
/*  35 */   private String fichier_table_procedure = "getSeq_attacher_fichier";
/*  36 */   private String nomClasseFilleADuplique = "";
/*  37 */   private String nomColonneMere = "";
/*  38 */   private String nomTableBudget = "";
/*     */   
/*     */   public String getNomTableBudget() {
/*  41 */     return this.nomTableBudget;
/*     */   }
/*     */   
/*     */   public void setNomTableBudget(String nomTableBudget) {
/*  45 */     this.nomTableBudget = nomTableBudget;
/*     */   }
/*     */   
/*     */   public String getBute() {
/*  49 */     return this.bute;
/*     */   }
/*     */   
/*     */   public String[] getLibAffichagefille() {
/*  53 */     return this.libAffichagefille;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLibAffichagefille(String[] libAffichagefille) {
/*  58 */     if (getListeChampfle() != null && (getListeChampfle()).length > 0 && (getListeChampfle()[0]).length > 0) {
/*  59 */       for (int i = 0; i < (getListeChampfle()[0]).length; i++) {
/*     */         
/*  61 */         Champ c = getListeChampfle()[0][i];
/*     */         
/*  63 */         c.setLibelle(libAffichagefille[i]);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public void setBute(String bute) {
/*  69 */     this.bute = bute;
/*     */   }
/*     */   
/*     */   public Champ[][] getListeChampfle() {
/*  73 */     return this.listeChampfle;
/*     */   }
/*     */   
/*     */   public void setListeChampfle(Champ[][] listeChampfle) {
/*  77 */     this.listeChampfle = listeChampfle;
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getListeFille() {
/*  81 */     return this.listeFille;
/*     */   }
/*     */   
/*     */   public void setListeFille(ClassMAPTable[] listeFille) {
/*  85 */     this.listeFille = listeFille;
/*     */   }
/*     */   
/*     */   public Champ[] getListeChamp() {
/*  89 */     return this.listeChamp;
/*     */   }
/*     */   
/*     */   public void setListeChamp(Champ[] listeChamp) {
/*  93 */     this.listeChamp = listeChamp;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getCritere() {
/*  97 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 101 */     this.critere = critere;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getCriterefille() {
/* 105 */     return this.criterefille;
/*     */   }
/*     */   
/*     */   public void setCriterefille(ClassMAPTable criterefille) {
/* 109 */     this.criterefille = criterefille;
/*     */   }
/*     */   
/*     */   public String[] getLibAffichage() {
/* 113 */     return this.libAffichage;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLibAffichage(String[] libAffichage) {
/* 118 */     for (int i = 0; i < libAffichage.length; i++) {
/* 119 */       Champ c = getListeChamp()[i];
/* 120 */       c.setLibelle(libAffichage[i]);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getApresLienPage() {
/* 125 */     return this.apresLienPage;
/*     */   }
/*     */   
/*     */   public void setApresLienPage(String apresLienPage) {
/* 129 */     this.apresLienPage = apresLienPage;
/*     */   }
/*     */   
/*     */   public PageConsulteMultiple(ClassMAPTable o, ClassMAPTable fille, String nomColMere, HttpServletRequest req, UserEJB u) throws Exception {
/*     */     try {
/* 134 */       setCritere(o);
/*     */       
/* 136 */       setCriterefille(fille);
/* 137 */       setNomColonneMere(nomColMere);
/* 138 */       setReq(req);
/* 139 */       makeCritere();
/* 140 */       setUtilisateur(u);
/* 141 */       getData();
/* 142 */       makeChamp();
/*     */     }
/* 144 */     catch (Exception ex) {
/* 145 */       ex.printStackTrace();
/* 146 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void getData() throws Exception {
/* 151 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/*     */     
/* 153 */     ClassMAPTable[] resultfille = (ClassMAPTable[])getUtilisateur().getData(getCriterefille(), null, null, null, " and " + getNomColonneMere() + " = '" + getCritere().getTuppleID() + "'");
/* 154 */     if (result == null || result.length == 0) {
/* 155 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/* 157 */     setBase(result[0]);
/* 158 */     setListeFille(resultfille);
/*     */   }
/*     */   
/*     */   public void makeChamp() throws Exception {
/*     */     try {
/* 163 */       Champ[] listeChamp = null;
/* 164 */       Champ[][] listeChampfle = (Champ[][])null;
/*     */       
/* 166 */       Champ[] t = ListeColonneTable.getFromListe(getBase(), null);
/* 167 */       listeChamp = new Champ[t.length];
/*     */       
/* 169 */       for (int i = 0; i < t.length; i++) {
/* 170 */         listeChamp[i] = new Champ(t[i].getNomColonne());
/* 171 */         listeChamp[i].setLibelle(t[i].getNomColonne());
/* 172 */         Object tempVal = CGenUtil.getValeurFieldByMethod(getBase(), t[i].getNomColonne());
/* 173 */         String valeur = String.valueOf(tempVal);
/* 174 */         if (valeur != null && valeur.contains("'")) {
/* 175 */           valeur = valeur.replaceAll("'", "&apos;");
/*     */         }
/* 177 */         if (valeur != null && valeur.contains("\"")) {
/* 178 */           valeur = valeur.replaceAll("\"", " ");
/*     */         }
/* 180 */         if (tempVal == null) {
/* 181 */           valeur = "";
/* 182 */         } else if (t[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 183 */           valeur = Utilitaire.formatterDaty(valeur);
/* 184 */         } else if (t[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 185 */           valeur = Utilitaire.formaterAr(valeur);
/*     */         } 
/* 187 */         listeChamp[i].setValeur(valeur);
/*     */       } 
/* 189 */       setListeChamp(listeChamp);
/*     */       
/* 191 */       Champ[] tfle = ListeColonneTable.getFromListe(getCriterefille(), null);
/*     */ 
/*     */       
/* 194 */       int tmpIndice = 0;
/*     */       
/* 196 */       if (this.listeFille.length > 0) {
/* 197 */         listeChampfle = new Champ[this.listeFille.length][tfle.length];
/* 198 */         for (int j = 0; j < this.listeFille.length; j++) {
/* 199 */           listeChampfle[j] = new Champ[tfle.length];
/* 200 */           for (int k = 0; k < tfle.length; k++) {
/*     */             
/* 202 */             listeChampfle[j][k] = new Champ(tfle[k].getNomColonne());
/* 203 */             listeChampfle[j][k].setLibelle(tfle[k].getNomColonne());
/* 204 */             Object tempVal = CGenUtil.getValeurFieldByMethod(this.listeFille[j], tfle[k].getNomColonne());
/* 205 */             String valeur = String.valueOf(tempVal);
/*     */             
/* 207 */             if (valeur != null && valeur.contains("'")) {
/* 208 */               valeur = valeur.replaceAll("'", "&apos;");
/*     */             }
/* 210 */             if (valeur != null && valeur.contains("\"")) {
/* 211 */               valeur = valeur.replaceAll("\"", " ");
/*     */             }
/* 213 */             if (tempVal == null) {
/* 214 */               valeur = "";
/* 215 */             } else if (tfle[k].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 216 */               valeur = Utilitaire.formatterDaty(valeur);
/* 217 */             } else if (tfle[k].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 218 */               valeur = Utilitaire.formaterAr(valeur);
/*     */             } 
/* 220 */             listeChampfle[j][k].setValeur(valeur);
/* 221 */             tmpIndice++;
/*     */           } 
/*     */         } 
/*     */       } else {
/* 225 */         listeChampfle = new Champ[1][tfle.length];
/* 226 */         for (int j = 0; j < 1; j++) {
/* 227 */           listeChampfle[j] = new Champ[tfle.length];
/* 228 */           for (int k = 0; k < tfle.length; k++) {
/* 229 */             listeChampfle[j][k] = new Champ(tfle[k].getNomColonne());
/* 230 */             listeChampfle[j][k].setLibelle(tfle[k].getNomColonne());
/* 231 */             tmpIndice++;
/*     */           } 
/*     */         } 
/*     */       } 
/* 235 */       setListeChampfle(listeChampfle);
/* 236 */     } catch (Exception ex) {
/* 237 */       ex.printStackTrace();
/* 238 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void makeCritere() throws Exception {
/* 243 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 244 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/* 245 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */   
/*     */   public void makeHtml() {
/*     */     try {
/* 250 */       String temp = "";
/* 251 */       Class[] paramType = { int.class };
/*     */       
/* 253 */       if ((getListeChamp()).length < 13) {
/* 254 */         temp = temp + "<div class='row'>";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 260 */         temp = temp + "<div class='col-md-3'></div><div class='col-md-6'><div class='box'><div class='box-title with-border' style='margin-top:-100px;'><h1 class='box-title'><a onclick='history.back()'><i class='fa fa-arrow-circle-left'></i></a>" + getTitre() + " " + getCritere().getTuppleID() + "</h1></div><div class='box-body'>";
/* 261 */         temp = temp + "<table class='table table-bordered'>";
/*     */ 
/*     */         
/* 264 */         for (int i = 0; i < (getListeChamp()).length; i++) {
/* 265 */           Champ champ = getListeChamp()[i];
/* 266 */           String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/*     */           
/* 268 */           String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 269 */           if (getListeChamp()[i].getTypeData().compareToIgnoreCase("date") == 0);
/*     */           
/* 271 */           if (getListeChamp()[i].isPhoto()) {
/* 272 */             temp = temp + "<tr>";
/* 273 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/* 274 */             temp = temp + "</tr>";
/* 275 */           } else if (getListeChamp()[i].getVisible() == true) {
/* 276 */             temp = temp + "<tr>";
/* 277 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/*     */             
/* 279 */             if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 280 */               temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[i].getValeur())) + "</b>" + lienFin + "</td>";
/*     */             } else {
/* 282 */               temp = temp + "<td>" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</td>";
/*     */             } 
/* 284 */             temp = temp + "</tr>";
/*     */           } 
/*     */         } 
/* 287 */         temp = temp + "<input type='hidden' name='id' value='" + getListeChamp()[0].getValeur() + "'/>";
/*     */         
/* 289 */         temp = temp + "</table>";
/* 290 */         temp = temp + "<br/></div></div></div></div>";
/*     */       } else {
/* 292 */         int nb2 = (getListeChamp()).length / 2;
/*     */         
/* 294 */         temp = temp + "<div class='row'>";
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 299 */         temp = temp + "<div class='col-md-12'><div><div class='box'><div class='box-title with-border' style='margin-top:-100px;'><h1 class='box-title'><a onclick='history.back()'><i class='fa fa-arrow-circle-left'></i></a>" + getTitre() + " " + getCritere().getTuppleID() + "</h1></div><div class='box-body'>";
/* 300 */         temp = temp + "<div class='col-md-6'>";
/* 301 */         temp = temp + "<table class='table table-bordered'>";
/*     */         
/*     */         int i;
/* 304 */         for (i = 0; i < nb2; i++) {
/* 305 */           Champ champ = getListeChamp()[i];
/* 306 */           String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/*     */           
/* 308 */           String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 309 */           if (getListeChamp()[i].getTypeData().compareToIgnoreCase("date") == 0);
/*     */           
/* 311 */           if (getListeChamp()[i].isPhoto()) {
/* 312 */             temp = temp + "<tr>";
/* 313 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/* 314 */             temp = temp + "</tr>";
/* 315 */           } else if (getListeChamp()[i].getVisible() == true) {
/* 316 */             temp = temp + "<tr>";
/* 317 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/*     */             
/* 319 */             if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 320 */               temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[i].getValeur())) + "</b>" + lienFin + "</td>";
/*     */             } else {
/* 322 */               temp = temp + "<td>" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</td>";
/*     */             } 
/* 324 */             temp = temp + "</tr>";
/*     */           } 
/*     */         } 
/* 327 */         temp = temp + "<input type='hidden' name='id' value='" + getListeChamp()[0].getValeur() + "'/>";
/*     */         
/* 329 */         temp = temp + "</table>";
/* 330 */         temp = temp + "</div>";
/* 331 */         temp = temp + "<div class='col-md-6'>";
/* 332 */         temp = temp + "<table class='table table-bordered'>";
/* 333 */         for (i = nb2; i < (getListeChamp()).length; i++) {
/* 334 */           Champ champ = getListeChamp()[i];
/* 335 */           String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/*     */           
/* 337 */           String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 338 */           if (getListeChamp()[i].getTypeData().compareToIgnoreCase("date") == 0);
/*     */           
/* 340 */           if (getListeChamp()[i].isPhoto()) {
/* 341 */             temp = temp + "<tr>";
/* 342 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/* 343 */             temp = temp + "</tr>";
/* 344 */           } else if (getListeChamp()[i].getVisible() == true) {
/* 345 */             temp = temp + "<tr>";
/* 346 */             temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelle() + "</B></td>";
/*     */             
/* 348 */             if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 349 */               temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[i].getValeur())) + "</b>" + lienFin + "</td>";
/*     */             } else {
/* 351 */               temp = temp + "<td>" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</td>";
/*     */             } 
/* 353 */             temp = temp + "</tr>";
/*     */           } 
/*     */         } 
/* 356 */         temp = temp + "</table>";
/* 357 */         temp = temp + "</div>";
/*     */         
/* 359 */         temp = temp + "<br/></div></div></div></div></div>";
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
/* 371 */       if (getListeChampfle() != null && (getListeChampfle()).length > 0) {
/* 372 */         temp = temp + "<div class='row'>";
/* 373 */         temp = temp + "<div class='row col-md-12'>";
/* 374 */         temp = temp + "<div class='box'>";
/* 375 */         temp = temp + "<div class='box box-primary'>";
/* 376 */         temp = temp + "<div class='box-body'>";
/* 377 */         temp = temp + "<table class=\"table table-bordered\">";
/* 378 */         temp = temp + "<tr>";
/*     */         
/* 380 */         for (int i = 0; i < (getListeChampfle()[0]).length; i++) {
/* 381 */           Champ c = getListeChampfle()[0][i];
/* 382 */           if (c.getNom().compareToIgnoreCase("etat") != 0 || !(getCriterefille() instanceof ClassEtat))
/*     */           {
/* 384 */             if (c.getVisible() == true) {
/* 385 */               c.setAutre("tabindex='" + (i + 1) + "'" + c.getAutre());
/* 386 */               temp = temp + "<th style='background-color:#bed1dd' ><label for='" + getListeChampfle()[0][i].getLibelle() + "' " + c.getAutre() + ">" + getListeChampfle()[0][i].getLibelle() + "</label></th>";
/*     */             } 
/*     */           }
/*     */         } 
/* 390 */         temp = temp + "</tr>";
/*     */         
/* 392 */         for (int iLigne = 0; iLigne < (getListeFille()).length; iLigne++) {
/* 393 */           String troisiemeTd = "";
/* 394 */           temp = temp + "<tr>";
/* 395 */           for (int iCol = 0; iCol < (getListeChampfle()[iLigne]).length; iCol++) {
/* 396 */             Champ ch = getListeChampfle()[iLigne][iCol];
/* 397 */             String lienDebut = (ch.getLien() == null) ? "" : (" <a href='" + ch.getLien().getLien() + "&" + ch.getLien().getQueryString() + ch.getValeur() + "'>");
/*     */             
/* 399 */             String lienFin = (ch.getLien() == null) ? "" : "</a>";
/* 400 */             if (ch.getNom().compareToIgnoreCase("etat") != 0 || !(getCriterefille() instanceof ClassEtat))
/*     */             {
/* 402 */               if (getListeChampfle()[0][iCol].getVisible() == true) {
/* 403 */                 if (ch.getNom().compareToIgnoreCase("etat") == 0 && getCriterefille() instanceof ClassEtat) {
/* 404 */                   temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getCriterefille()).getEtatText(Utilitaire.stringToInt(ch.getValeur())) + "</b>" + lienFin + "</td>";
/*     */                 } else {
/* 406 */                   temp = temp + "<td>" + lienDebut + ch.getValeur() + lienFin + "</td>";
/*     */                 } 
/*     */               }
/*     */             }
/*     */           } 
/* 411 */           temp = temp + "<td><a href='" + getLien() + "?but=apresInsertMultiple.jsp&idmultiple=" + getListeFille()[iLigne].getTuppleID() + "&acte=deleteMultiple&classe=" + getCriterefille().getClass().getName() + "&idmere=" + getBase().getTuppleID() + "&bute=" + getBute() + "'><span class='glyphicon glyphicon-remove'></span></a></td>";
/* 412 */           temp = temp + "</tr>";
/*     */         } 
/* 414 */         temp = temp + "</table>";
/* 415 */         temp = temp + "</div>";
/* 416 */         temp = temp + "<div class='box-footer'>";
/*     */         
/* 418 */         temp = temp + "</div>";
/* 419 */         temp = temp + "</div>";
/* 420 */         temp = temp + "</div>";
/* 421 */         temp = temp + "</div>";
/* 422 */         temp = temp + "</div>";
/*     */       } 
/* 424 */       setHtml(temp);
/* 425 */     } catch (Exception ex) {
/* 426 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getNomColonneMere() {
/* 431 */     return this.nomColonneMere;
/*     */   }
/*     */   
/*     */   public void setNomColonneMere(String nomColonneMere) {
/* 435 */     this.nomColonneMere = nomColonneMere;
/*     */   }
/*     */   
/*     */   public String getNomClasseFilleADuplique() {
/* 439 */     return this.nomClasseFilleADuplique;
/*     */   }
/*     */   
/*     */   public void setNomClasseFilleADuplique(String nomClasseFilleADuplique) {
/* 443 */     this.nomClasseFilleADuplique = nomClasseFilleADuplique;
/*     */   }
/*     */   
/*     */   public String getTitre() {
/* 447 */     return this.titre;
/*     */   }
/*     */   
/*     */   public void setTitre(String titre) {
/* 451 */     this.titre = titre;
/*     */   }
/*     */ 
/*     */   
/*     */   public PageConsulteMultiple() {}
/*     */   
/*     */   public boolean isCanUploadFile() {
/* 458 */     return this.canUploadFile;
/*     */   }
/*     */   
/*     */   public void setCanUploadFile(boolean canUploadFile) {
/* 462 */     this.canUploadFile = canUploadFile;
/*     */   }
/*     */   
/*     */   public String getFichier_table_cible() {
/* 466 */     return this.fichier_table_cible;
/*     */   }
/*     */   
/*     */   public void setFichier_table_cible(String fichier_table_cible) {
/* 470 */     this.fichier_table_cible = fichier_table_cible;
/*     */   }
/*     */   
/*     */   public String getFichier_table_procedure() {
/* 474 */     return this.fichier_table_procedure;
/*     */   }
/*     */   
/*     */   public void setFichier_table_procedure(String fichier_table_procedure) {
/* 478 */     this.fichier_table_procedure = fichier_table_procedure;
/*     */   }
/*     */   
/*     */   public Champ getChampByName(String nomChamp) {
/* 482 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 483 */       if (getListeChamp()[i].getNom().compareToIgnoreCase(nomChamp) == 0) {
/* 484 */         return getListeChamp()[i];
/*     */       }
/*     */     } 
/* 487 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Champ getChampFilleByName(String nomChamp) {
/* 492 */     for (int i = 0; i < (getListeChampfle()[0]).length; i++) {
/*     */       
/* 494 */       if (getListeChampfle()[0][i].getNom().compareToIgnoreCase(nomChamp) == 0) {
/* 495 */         return getListeChampfle()[0][i];
/*     */       }
/*     */     } 
/*     */     
/* 499 */     return null;
/*     */   }
/*     */   
/*     */   public String getBasPagePask() {
/* 503 */     String uploadXhtml = isCanUploadFile() ? ("<td style=\"padding:5px;\"><a class=\"btn btn-success\" href=\"" + getReq().getSession().getAttribute("lien") + "?but=pageupload.jsp&id=" + getReq().getParameter("id") + "&nomtable=" + this.fichier_table_cible + "&procedure=" + this.fichier_table_procedure + "&bute=" + getReq().getParameter("but") + "\">Attacher fichier</a></td>") : "";
/* 504 */     String retour = "";
/*     */ 
/*     */ 
/*     */     
/* 508 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center style=\"text-align: center;\">";
/* 509 */     retour = retour + "<tr>" + uploadXhtml;
/*     */     
/* 511 */     retour = retour + "</tr>";
/* 512 */     retour = retour + "</table>";
/* 513 */     return retour;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageConsulteMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */