/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.EtiquetteLigneCol;
/*     */ import bean.ValeurCroises;
/*     */ import bean.ValeurEtiquette;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ public class TableauRechercheGroupe
/*     */   extends TableauRecherche
/*     */ {
/*  29 */   ArrayList<String> ligne = new ArrayList<>();
/*  30 */   ArrayList<String> colonne = new ArrayList<>();
/*  31 */   HashMap<String, ValeurCroises> valeur = new HashMap<>();
/*  32 */   HashMap<String, ValeurCroises> somme = new HashMap<>();
/*     */   
/*     */   private ValeurCroises sommeGenerale;
/*     */   
/*     */   String[] attrLig;
/*     */   String[] attrColonne;
/*     */   
/*     */   public void setPageProprietaire(PageRechercheGroupe pageProprietaire) {
/*  40 */     this.pageProprietaire = pageProprietaire;
/*     */   }
/*     */   int nombreMesures; private PageRechercheGroupe pageProprietaire; private boolean dndAffiche;
/*     */   public void setAttrLig(String[] a) {
/*  44 */     this.attrLig = a;
/*     */   }
/*     */   
/*     */   public void setAttrColonne(String[] c) {
/*  48 */     this.attrColonne = c;
/*     */   }
/*     */   
/*     */   public void setAttrLigneColonne(String[] lign, String[] colonne) {
/*  52 */     ArrayList<String> ligne = new ArrayList<>();
/*  53 */     for (int i = 0; i < lign.length; i++) {
/*     */ 
/*     */       
/*  56 */       if (Utilitaire.estIlDedans(lign[i], colonne) == -1)
/*     */       {
/*  58 */         ligne.add(lign[i]);
/*     */       }
/*     */     } 
/*  61 */     setAttrLig(getAttr(ligne));
/*  62 */     setAttrColonne(colonne);
/*     */   }
/*     */   
/*     */   public void setAttrLigneColonne(String[] c) {
/*  66 */     ArrayList<String> col = new ArrayList<>();
/*  67 */     ArrayList<String> ligne = new ArrayList<>();
/*  68 */     for (int i = 0; i < c.length; i++) {
/*     */       
/*  70 */       if (i % 2 == 0) {
/*     */         
/*  72 */         ligne.add(c[i]);
/*     */       }
/*     */       else {
/*     */         
/*  76 */         col.add(c[i]);
/*     */       } 
/*     */     } 
/*  79 */     setAttrLig(getAttr(ligne));
/*  80 */     setAttrColonne(getAttr(col));
/*     */   }
/*     */   
/*     */   public static String[] getAttr(ArrayList<String> c) {
/*  84 */     String[] attr = new String[c.size()];
/*  85 */     c.toArray(attr);
/*  86 */     return attr;
/*     */   }
/*     */ 
/*     */   
/*     */   public TableauRechercheGroupe(ClassMAPTable[] liste, String[] attrLigneC, String[] attrCentre, String lien) throws Exception {
/*  91 */     this.nombreMesures = (attrCentre == null) ? 0 : attrCentre.length;
/*  92 */     setAttrLigneColonne(attrLigneC);
/*  93 */     transformer(liste, attrCentre, lien);
/*  94 */     setValeurEtiquette(getValeur());
/*     */   }
/*     */   
/*     */   public String getHtml() throws Exception {
/*  98 */     StringBuilder sortie = new StringBuilder();
/*  99 */     if (this.pageProprietaire != null && this.pageProprietaire
/* 100 */       .isAfficherDnDAutomatique() && !this.dndAffiche) {
/*     */       
/* 102 */       this.dndAffiche = true;
/* 103 */       sortie.append(this.pageProprietaire.getDragAndDropColumnChangerHtml(this.pageProprietaire.getIdentifiantFormulaire()));
/*     */     } 
/* 105 */     sortie.append(super.getHtml());
/* 106 */     return sortie.toString();
/*     */   }
/*     */   
/*     */   public void afficher(String[] aAfficher) {
/* 110 */     for (int i = 0; i < aAfficher.length; i++)
/*     */     {
/* 112 */       System.out.println("a Afficher " + aAfficher[i]);
/*     */     }
/*     */   }
/*     */   
/*     */   public TableauRechercheGroupe(ClassMAPTable[] liste, String[] attrLigne, String[] attrCol, String[] attrCentre, String lien) throws Exception {
/* 117 */     this.nombreMesures = (attrCentre == null) ? 0 : attrCentre.length;
/* 118 */     setAttrLigneColonne(attrLigne, attrCol);
/* 119 */     transformer(liste, attrCentre, lien);
/* 120 */     setValeurEtiquette(getValeur());
/*     */   }
/*     */   
/*     */   public void transformer(ClassMAPTable[] liste, String[] attrCentre, String lie) throws Exception {
/* 124 */     if (liste.length == 0)
/* 125 */       return;  String lien = lie;
/* 126 */     double[] totalGeneral = new double[attrCentre.length];
/* 127 */     for (int i = 0; i < liste.length; i++) {
/*     */       
/* 129 */       double[] valeurCentre = new double[attrCentre.length];
/* 130 */       for (int iCentre = 0; iCentre < attrCentre.length; iCentre++) {
/*     */         
/* 132 */         valeurCentre[iCentre] = Double.valueOf(String.valueOf(CGenUtil.getValeurFieldByMethod(liste[i], attrCentre[iCentre]))).doubleValue();
/* 133 */         totalGeneral[iCentre] = totalGeneral[iCentre] + valeurCentre[iCentre];
/*     */       } 
/*     */       
/* 136 */       String lig = transformer(liste[i], this.attrLig);
/* 137 */       String col = transformer(liste[i], this.attrColonne);
/* 138 */       if (!estDejaDansListe(this.ligne, lig))
/*     */       {
/* 140 */         this.ligne.add(lig);
/*     */       }
/*     */       
/* 143 */       if (!estDejaDansListe(this.colonne, col))
/*     */       {
/* 145 */         this.colonne.add(col);
/*     */       }
/* 147 */       ValeurCroises valCroise = new ValeurCroises(valeurCentre, lien + makeLien(lig, col));
/* 148 */       this.valeur.put(lig + "::" + col, valCroise);
/* 149 */       getSomme(lig, valeurCentre, lien + makeLien(lig, ""));
/* 150 */       getSomme(col, valeurCentre, lien + makeLien("", col));
/*     */     } 
/* 152 */     this.sommeGenerale = new ValeurCroises(totalGeneral, lien);
/*     */   }
/*     */   
/*     */   public void getSomme(String ligCol, double[] valeur, String lien) {
/* 156 */     ValeurCroises efaAo = this.somme.get(ligCol);
/* 157 */     if (efaAo != null) {
/*     */       
/* 159 */       double[] nouvelleVal = new double[valeur.length];
/* 160 */       for (int i = 0; i < valeur.length; i++)
/*     */       {
/* 162 */         nouvelleVal[i] = efaAo.getListeVal()[i] + valeur[i];
/*     */       }
/* 164 */       efaAo.setListeVal(nouvelleVal);
/*     */     }
/*     */     else {
/*     */       
/* 168 */       this.somme.put(ligCol, new ValeurCroises(valeur, lien));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void getSomme(String ligCol, double valeur, String lien) {
/* 174 */     ValeurCroises efaAo = this.somme.get(ligCol);
/* 175 */     if (efaAo != null) {
/*     */ 
/*     */       
/* 178 */       efaAo.setValeur(efaAo.getValeur() + valeur);
/*     */     }
/*     */     else {
/*     */       
/* 182 */       this.somme.put(ligCol, new ValeurCroises(valeur, lien));
/*     */     } 
/*     */   }
/*     */   
/*     */   public String makeLien(String ligne, String colonne) {
/* 187 */     String[] listeL = getAttrSansSep(ligne);
/*     */     
/* 189 */     String[] listeC = getAttrSansSep(colonne);
/* 190 */     String retour = "";
/* 191 */     if (ligne != null && ligne.compareToIgnoreCase("") != 0)
/*     */     {
/* 193 */       for (int l = 0; l < this.attrLig.length && l < listeL.length; l++)
/*     */       {
/* 195 */         retour = retour + "&" + this.attrLig[l] + "=" + ValeurEtiquette.formatter(listeL[l]);
/*     */       }
/*     */     }
/* 198 */     if (colonne != null && colonne.compareToIgnoreCase("") != 0)
/*     */     {
/* 200 */       for (int c = 0; c < this.attrColonne.length && c < listeC.length; c++)
/*     */       {
/* 202 */         retour = retour + "&" + this.attrColonne[c] + "=" + ValeurEtiquette.formatter(listeC[c]);
/*     */       }
/*     */     }
/* 205 */     return retour;
/*     */   }
/*     */   
/*     */   public static void init(ValeurEtiquette[][] retour) {
/* 209 */     for (int i = 0; i < retour.length; i++) {
/*     */       
/* 211 */       for (int j = 0; j < (retour[i]).length; j++)
/*     */       {
/* 213 */         retour[i][j] = new ValeurEtiquette("", "");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public ValeurEtiquette[][] getValeur() throws Exception {
/* 219 */     int nbLigne = this.attrLig.length;
/* 220 */     int nbColonne = this.attrColonne.length;
/* 221 */     ValeurEtiquette[][] retour = new ValeurEtiquette[this.ligne.size() + nbColonne + 1][this.colonne.size() + nbLigne + 1];
/* 222 */     init(retour); int i;
/* 223 */     for (i = this.attrColonne.length; i < this.ligne.size() + this.attrColonne.length; i++) {
/*     */       
/* 225 */       String[] listeLigne = getAttrSansSep(this.ligne.get(i - this.attrColonne.length));
/* 226 */       for (int c = 0; c < listeLigne.length; c++) {
/*     */         
/* 228 */         String libelle = listeLigne[c];
/* 229 */         if (c < this.attrLig.length && (libelle == null || libelle.trim().isEmpty())) libelle = "Autre"; 
/* 230 */         retour[i][c] = new ValeurEtiquette(libelle, "");
/*     */       } 
/*     */     } 
/*     */     
/* 234 */     for (i = this.attrLig.length; i < this.colonne.size() + this.attrLig.length; i++) {
/*     */       
/* 236 */       String[] listeColonne = getAttrSansSep(this.colonne.get(i - this.attrLig.length));
/* 237 */       for (int c = 0; c < listeColonne.length; c++) {
/*     */         
/* 239 */         String libelle = listeColonne[c];
/* 240 */         if (c < this.attrColonne.length && (libelle == null || libelle.trim().isEmpty())) libelle = "Autre"; 
/* 241 */         retour[c][i] = new ValeurEtiquette(libelle, "");
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 246 */     for (int iLigne = nbColonne; iLigne < this.ligne.size() + nbColonne + 1; iLigne++) {
/*     */       
/* 248 */       for (int iColonne = nbLigne; iColonne < this.colonne.size() + nbLigne + 1; iColonne++) {
/*     */         
/* 250 */         ValeurCroises val = null;
/* 251 */         if (iLigne == this.ligne.size() + nbColonne && iColonne < this.colonne.size() + nbLigne) { val = this.somme.get(this.colonne.get(iColonne - nbLigne)); }
/* 252 */         else if (iColonne == this.colonne.size() + nbLigne && iLigne < this.ligne.size() + nbColonne) { val = this.somme.get(this.ligne.get(iLigne - nbColonne)); }
/* 253 */         else if (iLigne < this.ligne.size() + nbColonne && iColonne < this.colonne.size() + nbLigne) { val = this.valeur.get((String)this.ligne.get(iLigne - nbColonne) + "::" + (String)this.colonne.get(iColonne - nbLigne)); }
/* 254 */         else { val = this.sommeGenerale; }
/* 255 */          if (val != null)
/*     */         {
/* 257 */           retour[iLigne][iColonne] = new ValeurEtiquette(val);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 262 */     return retour;
/*     */   }
/*     */   
/*     */   public static String[] getAttrSansSep(String valeur) {
/* 266 */     String[] retour = valeur.split("\\.\\.");
/* 267 */     if (retour.length <= 1) {
/*     */       
/* 269 */       String[] ret = { valeur, "" };
/* 270 */       return ret;
/*     */     } 
/* 272 */     return retour;
/*     */   }
/*     */   
/*     */   public static String transformer(ClassMAPTable e, String[] attr) throws Exception {
/* 276 */     String retour = "";
/*     */     
/* 278 */     for (int iLigne = 0; iLigne < attr.length; iLigne++) {
/*     */       
/* 280 */       String valeurLigne = "";
/* 281 */       Object o = CGenUtil.getValeurFieldByMethod(e, attr[iLigne]);
/*     */       
/* 283 */       if (o != null)
/*     */       {
/* 285 */         valeurLigne = o.toString();
/*     */       }
/* 287 */       retour = retour + valeurLigne;
/* 288 */       if (iLigne < attr.length - 1)
/*     */       {
/* 290 */         retour = retour + "..";
/*     */       }
/*     */     } 
/* 293 */     return retour;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean estDejaDansListe(ArrayList<String> liste, String valeur) throws Exception {
/* 298 */     for (String val : liste) {
/*     */       
/* 300 */       if (val.compareToIgnoreCase(valeur) == 0) return true; 
/*     */     } 
/* 302 */     return false;
/*     */   }
/*     */   
/*     */   public boolean estDejaDansEtiquette(ArrayList<EtiquetteLigneCol> liste, EtiquetteLigneCol valeur) throws Exception {
/* 306 */     Iterator<EtiquetteLigneCol> iterator = liste.iterator(); if (iterator.hasNext()) { EtiquetteLigneCol lc = iterator.next();
/*     */       
/* 308 */       return lc.comparer(valeur); }
/*     */     
/* 310 */     return false;
/*     */   }
/*     */   
/*     */   public int[] getPropEntet() {
/* 314 */     int[] ret = new int[this.colonne.size() + this.attrLig.length + 1];
/* 315 */     for (int i = 0; i < ret.length; i++) {
/* 316 */       ret[i] = 100 / ret.length;
/*     */     }
/* 318 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public void makeHtml() throws Exception {
/* 323 */     if (getValeurEtiquette() == null || (getValeurEtiquette()).length == 0) {
/*     */       return;
/*     */     }
/* 326 */     String temp = "";
/* 327 */     String tempcsv = "";
/* 328 */     String tempxml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>";
/* 329 */     temp = temp + "<div >";
/* 330 */     temp = temp + "<div class=\"row m-0 nopadding col-md-12\">";
/* 331 */     temp = temp + "<div class=\"box\">";
/* 332 */     temp = temp + "<div class=\"contenuetable\">";
/* 333 */     temp = temp + "<h3 class=\"h520pxSemibold\" align=\"center\">" + getTitre() + "</h3>";
/* 334 */     temp = temp + "</div>";
/* 335 */     temp = temp + "<div class=\"box-body table-responsive no-padding\">";
/* 336 */     temp = temp + "<div id=\"selectnonee\">";
/* 337 */     temp = temp + "<table width=\"" + getTailleTableau() + "\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table  table-bordered table-striped \">";
/* 338 */     int nombreLigne = 0, nombreColonne = 0;
/* 339 */     nombreLigne = (getValeurEtiquette()).length;
/*     */ 
/*     */     
/* 342 */     nombreColonne = (getValeurEtiquette()[0]).length;
/*     */     
/* 344 */     temp = temp + "<tbody>";
/* 345 */     for (int i = 0; i < nombreLigne; i++) {
/*     */ 
/*     */       
/* 348 */       temp = temp + "<tr>";
/* 349 */       tempxml = tempxml + "<row>";
/* 350 */       int j = 0, l = 0;
/* 351 */       for (j = 0; j < nombreColonne; j++) {
/*     */         
/* 353 */         String lien = "";
/* 354 */         String apresLien = "";
/* 355 */         if (getValeurEtiquette()[i][j].getLien() != null && getValeurEtiquette()[i][j].getLien().compareTo("") != 0) {
/*     */           
/* 357 */           lien = "<a href='" + getValeurEtiquette()[i][j].getLien() + "'>";
/* 358 */           apresLien = "</a>";
/*     */         } 
/* 360 */         temp = temp + "<td width=\"" + getPropEntet()[j] + "%\" align=\"" + getValeurEtiquette()[i][j].getAlign() + "\" >" + lien + Utilitaire.champNull(getValeurEtiquette()[i][j].getValeur()) + apresLien + "</td>";
/* 361 */         if (i > 0 && j > 0)
/*     */         {
/* 363 */           tempcsv = tempcsv + cleanCsv(getValeurEtiquette()[i][j].getValeur());
/*     */         }
/*     */         
/* 366 */         if (j != nombreColonne - 1) {
/* 367 */           tempcsv = tempcsv + ";";
/*     */         }
/*     */       } 
/* 370 */       temp = temp + "</tr>";
/* 371 */       tempcsv = tempcsv + "\r\n";
/* 372 */       tempxml = tempxml + "</row>\r\n";
/*     */     } 
/* 374 */     temp = temp + "</tbody>";
/* 375 */     tempxml = tempxml + "</tableau>\r\n";
/* 376 */     temp = temp + "</table>";
/* 377 */     temp = temp + "</div>";
/* 378 */     temp = temp + "</div>";
/* 379 */     temp = temp + "</div>";
/* 380 */     temp = temp + "</div>";
/* 381 */     temp = temp + "</div>";
/* 382 */     setHtml(temp);
/* 383 */     setExpcsv(tempcsv);
/* 384 */     setExpxml(tempxml);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtmlTemplate() throws Exception {
/* 471 */     ValeurEtiquette[][] valeurEtiquette = getValeurEtiquette();
/* 472 */     if (valeurEtiquette == null || valeurEtiquette.length == 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 477 */     StringBuilder temp = new StringBuilder(4096);
/* 478 */     StringBuilder tempcsv = new StringBuilder(2048);
/* 479 */     StringBuilder tempxml = new StringBuilder(2048);
/*     */ 
/*     */     
/* 482 */     int nombreLigne = valeurEtiquette.length;
/* 483 */     int nombreColonne = (valeurEtiquette[0]).length;
/* 484 */     int lastIndex = nombreLigne - 1;
/* 485 */     int[] propEntet = getPropEntet();
/* 486 */     String tailleTableau = getTailleTableau();
/* 487 */     String titre = getTitre();
/*     */ 
/*     */     
/* 490 */     tempxml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau>");
/* 491 */     temp.append("<div >")
/* 492 */       .append("<div class=\"row m-0 nopadding col-md-12\">")
/* 493 */       .append("<div class=\"box mb-5\">")
/* 494 */       .append("<div class=\"contenuetable\">")
/* 495 */       .append("<h3 style=\"text-align:center;\">").append(titre).append("</h3>")
/* 496 */       .append("</div>")
/* 497 */       .append("<div class=\"box-body table-responsive no-padding\">")
/* 498 */       .append("<div id=\"selectnonee\">")
/* 499 */       .append("<table width=\"").append(tailleTableau).append("\" border=\"0\" align=\"center\" cellpadding=\"3\" cellspacing=\"3\" class=\"table table-hover table-stripped table-bordered\" data-apj-analysis-table=\"true\">")
/* 500 */       .append("<tbody>");
/*     */ 
/*     */     
/* 503 */     boolean totalRowAdded = false;
/* 504 */     for (int i = 0; i < lastIndex; i++) {
/* 505 */       ValeurEtiquette[] ligne = valeurEtiquette[i];
/* 506 */       if (i < this.attrColonne.length) {
/* 507 */         temp.append("<tr data-apj-analysis-field=\"ligneGroupe")
/* 508 */           .append(i + 1)
/* 509 */           .append("\" role=\"button\" tabindex=\"0\" aria-label=\"Modifier la colonne group&eacute;e\" style=\"cursor:pointer;\">");
/*     */       } else {
/* 511 */         temp.append("<tr>");
/*     */       } 
/* 513 */       tempxml.append("<row>");
/*     */       
/* 515 */       for (int j = 0; j < nombreColonne; j++) {
/* 516 */         ValeurEtiquette cellule = ligne[j];
/* 517 */         String valeurCellule = Utilitaire.champNull(cellule.getValeur());
/* 518 */         String align = cellule.getAlign();
/*     */         
/* 520 */         if (valeurCellule.isEmpty()) {
/* 521 */           valeurCellule = "-";
/* 522 */           align = "right";
/* 523 */         } else if (i <= 0 || j > 0) {
/*     */         
/*     */         } 
/*     */         
/* 527 */         String lien = "";
/* 528 */         String apresLien = "";
/* 529 */         String lienUrl = cellule.getLien();
/* 530 */         if (lienUrl != null && !lienUrl.isEmpty()) {
/* 531 */           lien = "<a href='" + lienUrl + "'>";
/* 532 */           apresLien = "</a>";
/*     */         } 
/*     */         
/* 535 */         boolean celluleAxeLigne = (i >= this.attrColonne.length && j < this.attrLig.length);
/* 536 */         boolean celluleMesure = (i >= this.attrColonne.length && j >= this.attrLig.length);
/* 537 */         String contenuCellule = celluleMesure ? getHtmlValeursMesures(valeurCellule) : valeurCellule;
/*     */         
/* 539 */         temp.append("<td");
/* 540 */         if (celluleAxeLigne) {
/* 541 */           temp.append(" data-apj-analysis-field=\"colGroupe")
/* 542 */             .append(j + 1)
/* 543 */             .append("\" role=\"button\" tabindex=\"0\" aria-label=\"Modifier la ligne group&eacute;e\"");
/*     */         }
/* 545 */         temp.append(" width=\"").append(propEntet[j]).append("%\" style=\"border:1px solid #eeeeee;text-align:").append(align).append(";");
/* 546 */         if (celluleAxeLigne) {
/* 547 */           temp.append("cursor:pointer;");
/*     */         }
/* 549 */         temp.append("\"><span>")
/* 550 */           .append(lien).append(contenuCellule).append(apresLien).append("</span></td>");
/*     */         
/* 552 */         tempcsv.append(cleanCsv(cellule.getValeur()));
/* 553 */         if (j < nombreColonne - 1) {
/* 554 */           tempcsv.append(";");
/*     */         }
/*     */       } 
/*     */       
/* 558 */       temp.append("</tr>");
/* 559 */       tempcsv.append("\r\n");
/* 560 */       tempxml.append("</row>\r\n");
/*     */ 
/*     */       
/* 563 */       if (i == this.attrColonne.length - 1 && nombreLigne > 1 && !totalRowAdded) {
/* 564 */         ValeurEtiquette[] ligneTotal = valeurEtiquette[lastIndex];
/* 565 */         temp.append("<tr>");
/* 566 */         tempxml.append("<row>");
/*     */         
/* 568 */         for (int k = 0; k < nombreColonne; k++) {
/* 569 */           String valeurCellule; ValeurEtiquette cellule = ligneTotal[k];
/*     */           
/* 571 */           if (k == 0) {
/* 572 */             valeurCellule = "Total";
/*     */           } else {
/* 574 */             valeurCellule = Utilitaire.champNull(cellule.getValeur());
/* 575 */             if (!valeurCellule.isEmpty() && !valeurCellule.equals("-")) {
/* 576 */               valeurCellule = Utilitaire.arrondirValeur(valeurCellule);
/*     */             }
/*     */           } 
/*     */           
/* 580 */           String lien = "";
/* 581 */           String apresLien = "";
/* 582 */           String lienUrl = cellule.getLien();
/* 583 */           if (lienUrl != null && !lienUrl.isEmpty()) {
/* 584 */             lien = "<a href='" + lienUrl + "'>";
/* 585 */             apresLien = "</a>";
/*     */           } 
/*     */           
/* 588 */           boolean celluleAxeLigne = (k < this.attrLig.length);
/* 589 */           String contenuCellule = celluleAxeLigne ? valeurCellule : getHtmlValeursMesures(valeurCellule);
/*     */           
/* 591 */           temp.append("<td");
/* 592 */           if (celluleAxeLigne) {
/* 593 */             temp.append(" data-apj-analysis-field=\"colGroupe")
/* 594 */               .append(k + 1)
/* 595 */               .append("\" role=\"button\" tabindex=\"0\" aria-label=\"Modifier la ligne group&eacute;e\"");
/*     */           }
/* 597 */           temp.append(" width=\"").append(propEntet[k]).append("%\" style=\"text-align:").append(cellule.getAlign()).append(";");
/* 598 */           if (k == nombreColonne - 1) {
/* 599 */             temp.append("font-weight:bold;");
/*     */           }
/* 601 */           if (celluleAxeLigne) {
/* 602 */             temp.append("cursor:pointer;");
/*     */           }
/* 604 */           temp.append("\">")
/* 605 */             .append(lien).append(contenuCellule).append(apresLien).append("</td>");
/*     */           
/* 607 */           tempcsv.append(cleanCsv(cellule.getValeur()));
/* 608 */           if (k < nombreColonne - 1) {
/* 609 */             tempcsv.append(";");
/*     */           }
/*     */         } 
/*     */         
/* 613 */         temp.append("</tr>");
/* 614 */         tempcsv.append("\r\n");
/* 615 */         tempxml.append("</row>\r\n");
/* 616 */         totalRowAdded = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 621 */     temp.append("</tbody>")
/* 622 */       .append("</table>")
/* 623 */       .append("</div>")
/* 624 */       .append("</div>")
/* 625 */       .append("</div>")
/* 626 */       .append("</div>")
/* 627 */       .append("</div>");
/* 628 */     tempxml.append("</tableau>\r\n");
/*     */     
/* 630 */     setHtml(temp.toString());
/* 631 */     setExpcsv(tempcsv.toString());
/* 632 */     setExpxml(tempxml.toString());
/*     */   }
/*     */   
/*     */   private String getHtmlValeursMesures(String valeurCellule) {
/* 636 */     String valeur = (valeurCellule == null || valeurCellule.isEmpty()) ? "-" : valeurCellule;
/* 637 */     String[] lignes = valeur.split("(?i)<br\\s*/?>", -1);
/* 638 */     int nombreLignes = Math.max(this.nombreMesures, lignes.length);
/* 639 */     StringBuilder html = new StringBuilder(Math.max(1, nombreLignes) * 96);
/*     */     
/* 641 */     for (int i = 0; i < nombreLignes; i++) {
/* 642 */       String valeurLigne = (i < lignes.length && !lignes[i].isEmpty()) ? lignes[i] : "-";
/* 643 */       String valeurTemp = "";
/* 644 */       if (!valeurLigne.equalsIgnoreCase("-")) {
/* 645 */         String vt = Utilitaire.enleverEspace(valeurLigne).replace(",", ".");
/* 646 */         valeurTemp = Utilitaire.formaterAr(Utilitaire.arrondir(Double.parseDouble(vt), 2));
/*     */       } else {
/* 648 */         valeurTemp = valeurLigne;
/* 649 */       }  html.append("<span data-apj-analysis-field=\"colSomme")
/* 650 */         .append(i + 1)
/* 651 */         .append("\" role=\"button\" tabindex=\"0\" aria-label=\"Modifier cette valeur\" style=\"display:block;min-height:22px;padding:1px 3px;text-align:right;cursor:pointer;\">")
/* 652 */         .append(valeurTemp)
/* 653 */         .append("</span>");
/*     */     } 
/* 655 */     return html.toString();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\TableauRechercheGroupe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */