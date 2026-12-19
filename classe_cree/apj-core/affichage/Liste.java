/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.Champ;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.LibelleAffichage;
/*      */ import constante.ConstanteAffichage;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.Method;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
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
/*      */ 
/*      */ 
/*      */ public class Liste
/*      */   extends Champ
/*      */ {
/*      */   private String colAffiche;
/*      */   private String colValeur;
/*      */   private ClassMAPTable singleton;
/*      */   private Object[] valeurBrute;
/*      */   private String[] colValeurBrute;
/*   44 */   private String apresW = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom) {
/*   56 */     super(nom);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(ClassMAPTable[] f) {
/*   63 */     setBase(f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, Object[] f, String defaut) {
/*   72 */     super(nom);
/*   73 */     setValeurBrute(f);
/*   74 */     setDefaultSelected(defaut);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, ClassMAPTable f) {
/*   82 */     super(nom);
/*   83 */     setSingleton(f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, Object[] f) {
/*   91 */     super(nom);
/*   92 */     setValeurBrute(f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, String lib, Object[] f) {
/*  101 */     super(nom);
/*  102 */     setLibelle(lib);
/*  103 */     setValeurBrute(f);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, ClassMAPTable f, String colAff) {
/*  112 */     super(nom);
/*  113 */     setSingleton(f);
/*  114 */     setColAffiche(colAff);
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
/*      */   public Liste(String nom, ClassMAPTable f, String colAff, String colV) throws Exception {
/*  126 */     super(nom);
/*  127 */     setSingleton(f);
/*  128 */     setColAffiche(colAff);
/*  129 */     setColValeur(colV);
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
/*      */   public Liste(String nom, ClassMAPTable f, String colAff, String colV, String awhere) throws Exception {
/*  142 */     super(nom);
/*  143 */     setSingleton(f);
/*  144 */     setColAffiche(colAff);
/*  145 */     setColValeur(colV);
/*  146 */     setApresW(awhere);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, Object[] f, String[] valeur) {
/*  155 */     super(nom);
/*  156 */     setValeurBrute(f);
/*  157 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeMois() {
/*  163 */     String[] affiche = { "Janvier", "Février", "Mars", "Avril", "Mai", "Juin", "Juillet", "Aout", "Septembre", "Octobre", "Novembre", "Décembre" };
/*  164 */     String[] valeur = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" };
/*  165 */     setValeurBrute((Object[])affiche);
/*  166 */     setColValeurBrute(valeur);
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
/*      */   public void makeListeAnnee() {
/*      */     int anneeReference;
/*  179 */     String anneeChoisie = getValeur();
/*  180 */     if (anneeChoisie == null || anneeChoisie.compareToIgnoreCase("") == 0) {
/*  181 */       anneeChoisie = getDefaultSelected();
/*      */     }
/*      */ 
/*      */     
/*  185 */     if (anneeChoisie != null && anneeChoisie.compareToIgnoreCase("") != 0) {
/*      */       try {
/*  187 */         anneeReference = Utilitaire.stringToInt(anneeChoisie);
/*  188 */       } catch (Exception e) {
/*  189 */         anneeReference = Utilitaire.getAneeEnCours();
/*      */       } 
/*      */     } else {
/*  192 */       anneeReference = Utilitaire.getAneeEnCours();
/*      */     } 
/*      */     
/*  195 */     int anneeDebut = anneeReference - 10;
/*  196 */     int anneeFin = anneeReference + 1;
/*  197 */     int nombreAnnees = anneeFin - anneeDebut + 1;
/*      */     
/*  199 */     String[] affiche = new String[nombreAnnees];
/*  200 */     String[] valeur = new String[nombreAnnees];
/*      */     
/*  202 */     for (int i = 0; i < nombreAnnees; i++) {
/*  203 */       int annee = anneeDebut + i;
/*  204 */       affiche[i] = String.valueOf(annee);
/*  205 */       valeur[i] = String.valueOf(annee);
/*      */     } 
/*      */     
/*  208 */     setValeurBrute((Object[])affiche);
/*  209 */     setColValeurBrute(valeur);
/*      */ 
/*      */     
/*  212 */     if (getDefaultSelected() == null || getDefaultSelected().compareToIgnoreCase("") == 0) {
/*  213 */       setDefaultSelected(String.valueOf(anneeReference));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeOuiNon() {
/*  220 */     String[] affiche = { "NON", "OUI" };
/*  221 */     String[] valeur = { "0", "1" };
/*  222 */     setValeurBrute((Object[])affiche);
/*  223 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeOuiNon2() {
/*  229 */     String[] affiche = { "NON", "OUI", "AVOIR" };
/*  230 */     String[] valeur = { "0", "1", "2" };
/*  231 */     setValeurBrute((Object[])affiche);
/*  232 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeChamp() {
/*  238 */     String[] affiche = { "SOLDE", "CUMUL" };
/*  239 */     String[] valeur = { "SOLDE", "CUMUL" };
/*  240 */     setValeurBrute((Object[])affiche);
/*  241 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeDbCr() {
/*  247 */     String[] affiche = { "DB", "CR" };
/*  248 */     String[] valeur = { "DB", "CR" };
/*  249 */     setValeurBrute((Object[])affiche);
/*  250 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Liste(String nom, ClassMAPTable[] f, String colAff, String colV) {
/*  260 */     super(nom);
/*  261 */     setBase(f);
/*  262 */     setColAffiche(colAff);
/*  263 */     setColValeur(colV);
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
/*      */   public Liste(String nom, ClassMAPTable f, String colAff, String colV, Connection c) throws Exception {
/*  276 */     super(nom);
/*  277 */     setSingleton(f);
/*  278 */     setColAffiche(colAff);
/*  279 */     setColValeur(colV);
/*  280 */     findData(c);
/*      */   }
/*      */   
/*      */   public Liste(String nom, ClassMAPTable f, String colAff, String colV, boolean multiple) {
/*  284 */     super(nom);
/*  285 */     setSingleton(f);
/*  286 */     setColAffiche(colAff);
/*  287 */     setColValeur(colV);
/*  288 */     setEstMultiple(multiple);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void findData(Connection c) throws Exception {
/*  298 */     if (getSingleton() != null) {
/*  299 */       String aW = " order by " + getColAffiche() + " ASC";
/*      */       
/*  301 */       ClassMAPTable[] ret = (ClassMAPTable[])CGenUtil.rechercher(getSingleton(), null, null, c, getApresW() + aW);
/*  302 */       setBase(ret);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String makeHtmlValeur(String temp) throws Exception {
/*  311 */     for (int i = 0; i < (getValeurBrute()).length; i++) {
/*  312 */       String champValeur = "";
/*  313 */       if (getColValeurBrute() == null) {
/*  314 */         champValeur = this.valeurBrute[i].toString();
/*      */       } else {
/*  316 */         champValeur = getColValeurBrute()[i];
/*      */       } 
/*  318 */       String champAffiche = getValeurBrute()[i].toString();
/*  319 */       if (getValeurBrute()[i] instanceof Champ) {
/*  320 */         Field f = ((Champ)getValeurBrute()[i]).getNomClasse();
/*  321 */         if (f != null) {
/*  322 */           LibelleAffichage la = f.<LibelleAffichage>getAnnotation(LibelleAffichage.class);
/*  323 */           if (la != null && la.value() != null && !la.value().isEmpty()) {
/*  324 */             champAffiche = la.value();
/*      */           }
/*      */         } 
/*      */       } 
/*  328 */       String selected = "";
/*  329 */       if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/*  330 */         selected = "selected";
/*  331 */       } else if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null && getDefaultSelected().compareToIgnoreCase("") != 0 && 
/*  332 */         champValeur.compareToIgnoreCase(getDefaultSelected()) == 0) {
/*  333 */         selected = "selected";
/*      */       } 
/*      */       
/*  336 */       temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*      */     } 
/*  338 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() throws Exception {
/*  346 */     String temp = "";
/*      */ 
/*      */     
/*  349 */     if (getEstRadio()) {
/*  350 */       boolean tousChecked; temp = temp + "<style>\n  .radio-chip-group {\n    display: flex;\n    flex-wrap: wrap;\n    gap: 8px;\n  }\n  .radio-chip-item {\n    position: relative;\n    display: inline-flex;\n    cursor: pointer;\n  }\n  .radio-chip-item .hidden-radio {\n    position: absolute;\n    opacity: 0;\n    width: 0;\n    height: 0;\n    margin: 0;\n  }\n  .radio-chip-item .chip-content {\n    display: flex;\n    align-items: center;\n    gap: 8px;\n    height: 36px;\n    box-sizing: border-box;\n    padding: var(--Bases-4-space-2, 8px) var(--Bases-4-space-3, 12px);\n    border: 1px solid var(--Border, #f3f4f4);\n    border-radius: var(--radius-r2, 8px);\n    background: #ffffff;\n    transition: border-color 0.15s ease, padding 0.15s ease;\n    user-select: none;\n  }\n  .radio-chip-item .chip-text {\n    font-family: 'DM Sans', sans-serif;\n    font-weight: 400;\n    font-size: 14px;\n    line-height: normal;\n    color: var(--Text-text-primary, #1c1f21);\n    white-space: nowrap;\n  }\n  .radio-chip-item .chip-check {\n    display: none;\n    align-items: center;\n    justify-content: center;\n    width: 16px;\n    height: 16px;\n    font-size: 16px;\n    color: var(--Primaire-blue-main-color, #2b68d9);\n    flex-shrink: 0;\n  }\n  /* SÃ©lectionnÃ© : bordure bleue 2px + icÃ´ne check.\n     On retire 1px de padding pour compenser le +1px de bordure\n     et garder la mÃªme taille de chip (pas de \"saut\" visuel). */\n  .radio-chip-item .hidden-radio:checked ~ .chip-content {\n    border: 2px solid var(--Primaire-blue-main-color, #2b68d9);\n    padding: calc(var(--Bases-4-space-2, 8px) - 1px) calc(var(--Bases-4-space-3, 12px) - 1px);\n  }\n  .radio-chip-item .hidden-radio:checked ~ .chip-content .chip-check {\n    display: flex;\n  }\n  .radio-chip-item .hidden-radio:focus-visible ~ .chip-content {\n    outline: 2px solid var(--Primaire-blue-main-color, #2b68d9);\n    outline-offset: 2px;\n  }\n</style>\n";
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
/*  415 */       List<String> selected = parseSelectedValues(getValeur());
/*  416 */       boolean hasSelection = !selected.isEmpty();
/*      */       
/*  418 */       temp = temp + "<div class='radio-chip-group' id='" + getNom() + "_radio'>\n";
/*      */ 
/*      */ 
/*      */       
/*  422 */       if (hasSelection) {
/*  423 */         tousChecked = selected.contains(ConstanteAffichage.asterisque);
/*      */       } else {
/*      */         
/*  426 */         tousChecked = (getDefaultSelected() == null || ConstanteAffichage.asterisque.equalsIgnoreCase(getDefaultSelected()));
/*      */       } 
/*  428 */       temp = temp + buildRadioChip(getNom(), ConstanteAffichage.asterisque, "Tous", tousChecked);
/*      */       
/*  430 */       if (getBase() != null && (getBase()).length > 0) {
/*  431 */         for (int i = 0; i < (getBase()).length; i++) {
/*  432 */           boolean checked; String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/*  433 */           String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*      */           
/*  435 */           if (hasSelection) {
/*  436 */             checked = selected.contains(champValeur);
/*      */           } else {
/*  438 */             checked = (getDefaultSelected() != null && champValeur.equalsIgnoreCase(getDefaultSelected()));
/*      */           } 
/*  440 */           temp = temp + buildRadioChip(getNom(), champValeur, champAffiche, checked);
/*      */         } 
/*  442 */       } else if (getValeurBrute() != null && (getValeurBrute()).length > 0) {
/*  443 */         for (int i = 0; i < (getValeurBrute()).length; i++) {
/*  444 */           boolean checked; String champAffiche = String.valueOf(getValeurBrute()[i]);
/*      */ 
/*      */           
/*  447 */           String champValeur = (getColValeurBrute() != null && i < (getColValeurBrute()).length) ? getColValeurBrute()[i] : champAffiche;
/*      */ 
/*      */           
/*  450 */           if (hasSelection) {
/*  451 */             checked = selected.contains(champValeur);
/*      */           } else {
/*  453 */             checked = (getDefaultSelected() != null && champValeur.equalsIgnoreCase(getDefaultSelected()));
/*      */           } 
/*  455 */           temp = temp + buildRadioChip(getNom(), champValeur, champAffiche, checked);
/*      */         } 
/*      */       } 
/*  458 */       temp = temp + "</div>\n";
/*  459 */       setHtml(temp);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  464 */     if (getEstMultiple()) {
/*  465 */       temp = temp + "<style>\n\n.filtre-nb.badge-count {\n  text-align: center;\n}\n  .dropdown.multiselect-checkbox {\n    margin: 0;\n    position: relative;\n    width: 100%;\n  }\n  .btn.btn-secondary.btn-small.dropdown-toggle {\n    padding: var(--Bases-4-space-2, 8px) var(--Bases-4-space-3, 12px);\n    height: 34px;\n    width: 100%;\n    display: flex;\n    align-items: center;\n    justify-content: space-between;\n  }\n  .dropdown-toggle .arrow-icon {\n    transition: transform 0.3s ease;\n  }\n  .multiselect-checkbox.open .dropdown-toggle .arrow-icon {\n    transform: rotate(180deg);\n  }\n  /* Menu flottant avec position FIXED pour sortir de la modale */\n  .custom-dropdown-menu {\n    display: none;\n    position: fixed; /* <-- LE SECRET EST LÃ */\n    background: #ffffff;\n    border: 1px solid var(--Border, #E5E7EB);\n    border-radius: 12px;\n    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);\n    z-index: 999999; /* Toujours au premier plan */\n    overflow: hidden;\n  }\n  .custom-dropdown-menu.show {\n    display: block;\n    animation: fadeInMenu 0.15s ease-out;\n  }\n  @keyframes fadeInMenu {\n    from { opacity: 0; transform: translateY(-5px); }\n    to { opacity: 1; transform: translateY(0); }\n  }\n  .checkbox-list-wrapper {\n    max-height: 220px;\n    overflow-y: auto;\n    display: flex;\n    flex-direction: column;\n    gap: 12px;\n    padding: 16px;\n  }\n  .custom-dropdown-item {\n    display: flex;\n    align-items: center;\n    gap: 12px;\n    cursor: pointer;\n    margin: 0;\n  }\n  .hidden-cb {\n    position: absolute;\n    opacity: 0;\n    cursor: pointer;\n    height: 0;\n    width: 0;\n  }\n  .custom-cb {\n    width: 22px;\n    height: 22px;\n    border-radius: 6px;\n    border: 1.5px solid var(--Onyx-200, #9b9ea0);\n    display: flex;\n    align-items: center;\n    justify-content: center;\n    transition: all 0.2s ease;\n    background: white;\n    flex-shrink: 0;\n  }\n  .cb-text {\n    font-size: 14px;\n    color: var(--Onyx-700, #1c1f21);\n    font-weight: 500;\n    user-select: none;\n  }\n  .custom-cb .check-icon {\n    font-size: 16px;\n    color: white;\n    opacity: 0;\n    transform: scale(0.5);\n    transition: all 0.2s cubic-bezier(0.4, 0, 0.2, 1);\n  }\n  .hidden-cb:checked ~ .custom-cb {\n    background-color: var(--Primaire-blue-main-color, #2b68d9);\n    border-color: var(--Primaire-blue-main-color, #2b68d9);\n  }\n  .hidden-cb:checked ~ .custom-cb .check-icon {\n    opacity: 1;\n    transform: scale(1);\n  }\n  .checkbox-list-wrapper::-webkit-scrollbar { width: 6px; }\n  .checkbox-list-wrapper::-webkit-scrollbar-thumb { background-color: var(--Onyx-100, #c3c5c6); border-radius: 4px; }\n</style>\n";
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  567 */       String idBloc = getNom() + "_ms";
/*  568 */       List<String> selected = parseSelectedValues(getValeur());
/*      */ 
/*      */       
/*  571 */       temp = temp + "<div class='dropdown multiselect-checkbox' id='" + idBloc + "'>\n";
/*  572 */       temp = temp + "  <button type='button' class='btn btn-secondary btn-small dropdown-toggle' aria-expanded='false'>\n";
/*  573 */       temp = temp + "    <span class='dropdown-label'>Choisir</span><i class='material-symbols-rounded arrow-icon'>expand_more</i>\n";
/*  574 */       temp = temp + "  </button>\n";
/*      */ 
/*      */       
/*  577 */       temp = temp + "  <div class='custom-dropdown-menu'>\n";
/*  578 */       temp = temp + "    <div class='checkbox-list-wrapper'>\n";
/*      */ 
/*      */       
/*  581 */       temp = temp + "      <label class='custom-dropdown-item'>\n";
/*  582 */       temp = temp + "        <input type='checkbox' name='" + getNom() + "' value='%' class='hidden-cb' " + (selected.contains("%") ? "checked" : "") + ">\n";
/*  583 */       temp = temp + "        <span class='custom-cb'><i class='material-symbols-rounded check-icon'>check</i></span>\n";
/*  584 */       temp = temp + "        <span class='cb-text'>Tous</span>\n";
/*  585 */       temp = temp + "      </label>\n";
/*      */       
/*  587 */       if (getBase() != null && (getBase()).length > 0) {
/*  588 */         for (int i = 0; i < (getBase()).length; i++) {
/*  589 */           String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/*  590 */           String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*  591 */           boolean checked = selected.contains(champValeur);
/*      */           
/*  593 */           temp = temp + "      <label class='custom-dropdown-item'>\n";
/*  594 */           temp = temp + "        <input type='checkbox' name='" + getNom() + "' value='" + escapeHtml(champValeur) + "' class='hidden-cb' " + (checked ? "checked" : "") + ">\n";
/*  595 */           temp = temp + "        <span class='custom-cb'><i class='material-symbols-rounded check-icon'>check</i></span>\n";
/*  596 */           temp = temp + "        <span class='cb-text'>" + escapeHtml(champAffiche) + "</span>\n";
/*  597 */           temp = temp + "      </label>\n";
/*      */         } 
/*      */       }
/*  600 */       temp = temp + "    </div>\n";
/*      */       
/*  602 */       temp = temp + "    <div class='dropdown-action-row' style='display:flex;align-items:center;justify-content:space-between;padding:12px 16px;border-top:1px solid var(--Onyx-050, #ebebec);'>\n";
/*  603 */       temp = temp + "      <span class='reset-link clear-multi' style='color:var(--Primaire-blue-main-color, #2b68d9);font-size:14px;font-weight:600;cursor:pointer;user-select:none;'>R&eacute;initialiser</span>\n";
/*  604 */       temp = temp + "      <span class='filtre-nb badge-count'>0</span>\n";
/*  605 */       temp = temp + "    </div>\n";
/*      */       
/*  607 */       temp = temp + "  </div>\n";
/*  608 */       temp = temp + "</div>\n";
/*      */ 
/*      */       
/*  611 */       temp = temp + "<script>\n(function () {\n    const rootId = '" + idBloc + "';\n    const root = document.getElementById(rootId);\n    if (!root) return;\n\n    // Nettoyage en cas de rechargement AJAX (Ã©vite les doublons de menus)\n    const menuId = 'menu_' + rootId;\n    const oldMenu = document.getElementById(menuId);\n    if (oldMenu && oldMenu.parentNode === document.body) {\n        oldMenu.remove();\n    }\n\n    const btn = root.querySelector('.dropdown-toggle');\n    const label = root.querySelector('.dropdown-label');\n    const menu = root.querySelector('.custom-dropdown-menu');\n    menu.id = menuId;\n\n    // DÃPLACEMENT STRATÃGIQUE : On sort le menu de la modale vers le body\n    document.body.appendChild(menu);\n\n    // CrÃ©ation d'un conteneur dans le formulaire pour envoyer les donnÃ©es au serveur\n    let hiddenContainer = document.createElement('div');\n    root.appendChild(hiddenContainer);\n\n    // On cherche maintenant les Ã©lÃ©ments DANS le menu dÃ©placÃ©\n    const boxes = Array.from(menu.querySelectorAll(\"input[type='checkbox']\"));\n    const clearBtn = menu.querySelector('.clear-multi');\n    const badge = menu.querySelector('.badge-count');\n\n    function updateUI() {\n        const selected = boxes.filter(cb => cb.checked);\n        const count = selected.length;\n\n        // 1. Synchronisation avec le formulaire (crÃ©ation d'inputs invisibles)\n        hiddenContainer.innerHTML = '';\n        selected.forEach(cb => {\n            const input = document.createElement('input');\n            input.type = 'hidden';\n            input.name = cb.name;\n            input.value = cb.value;\n            hiddenContainer.appendChild(input);\n        });\n\n        // 2. Mise Ã  jour de l'affichage\n        if (count === 0) {\n            label.textContent = 'Choisir';\n        } else if (count === 1) {\n            label.textContent = selected[0].closest('label').querySelector('.cb-text').textContent.trim();\n        } else {\n            label.innerHTML = count + ' s&eacute;lectionn&eacute;s';\n        }\n        if(badge) badge.textContent = count;\n    }\n\n    function positionMenu() {\n        const rect = btn.getBoundingClientRect();\n        menu.style.width = rect.width + 'px';\n        menu.style.left = rect.left + 'px';\n        \n        // S'il n'y a pas assez de place en bas, on l'ouvre vers le haut !\n        const spaceBelow = window.innerHeight - rect.bottom;\n        const menuHeight = menu.offsetHeight || 290;\n        if (spaceBelow < menuHeight && rect.top > menuHeight) {\n            menu.style.top = 'auto';\n            menu.style.bottom = (window.innerHeight - rect.top + 4) + 'px';\n        } else {\n            menu.style.bottom = 'auto';\n            menu.style.top = (rect.bottom + 4) + 'px';\n        }\n    }\n\n    btn.addEventListener('click', (e) => {\n        e.stopPropagation();\n        if(!menu.classList.contains('show')) {\n             menu.style.display = 'block'; // Necessaire pour mesurer la hauteur rÃ©elle avant affichage final\n             positionMenu();\n             menu.classList.add('show');\n             root.classList.add('open');\n        } else {\n             menu.classList.remove('show');\n             root.classList.remove('open');\n             setTimeout(() => menu.style.display = 'none', 150);\n        }\n    });\n\n    // Fermer le menu en cas de dÃ©filement (scroll) dans la modale ou la page\n    document.addEventListener('scroll', (e) => {\n        if (menu.contains(e.target)) return; // Autoriser le scroll Ã  l'intÃ©rieur du menu lui-mÃªme\n        if (menu.classList.contains('show')) {\n            menu.classList.remove('show');\n            root.classList.remove('open');\n            setTimeout(() => menu.style.display = 'none', 150);\n        }\n    }, true);\n\n    boxes.forEach(cb => {\n        cb.addEventListener('change', updateUI);\n    });\n\n    if (clearBtn) {\n        clearBtn.addEventListener('click', (e) => {\n            e.stopPropagation();\n            boxes.forEach(cb => cb.checked = false);\n            updateUI();\n        });\n    }\n\n    document.addEventListener('click', (e) => {\n        if (!root.contains(e.target) && !menu.contains(e.target)) {\n            menu.classList.remove('show');\n            root.classList.remove('open');\n            setTimeout(() => menu.style.display = 'none', 150);\n        }\n    });\n\n    updateUI();\n})();\n</script>\n";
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
/*  730 */       setHtml(temp);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  735 */     temp = "<select name='" + getNom() + "' class='" + getCss() + "' id='" + getNom() + "' " + getAutre() + ">";
/*  736 */     if (this.valeurBrute != null && this.valeurBrute.length > 0) {
/*  737 */       temp = makeHtmlValeur(temp);
/*      */     }
/*  739 */     if (isEstVide()) temp = temp + "<option value='' multi-lang>(Vide)</option>"; 
/*  740 */     if (getBase() != null && (getBase()).length > 0) {
/*  741 */       temp = temp + "<option value='" + ConstanteAffichage.asterisque + "'>Tous</option>";
/*  742 */       for (int i = 0; i < (getBase()).length; i++) {
/*  743 */         String champValeur = String.valueOf(
/*  744 */             CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*      */         
/*  746 */         String champAffiche = String.valueOf(
/*  747 */             CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/*      */         
/*  749 */         String selected = "";
/*  750 */         if ((getValeur() == null || getValeur().isEmpty()) && getDefaultSelected() != null) {
/*  751 */           if (champValeur.equalsIgnoreCase(getDefaultSelected())) {
/*  752 */             selected = "selected";
/*      */           }
/*  754 */         } else if (champValeur.equalsIgnoreCase(getValeur())) {
/*  755 */           selected = "selected";
/*      */         } 
/*  757 */         temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*      */       } 
/*      */     } 
/*      */     
/*  761 */     temp = temp + "</select>";
/*  762 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String buildRadioChip(String nom, String valeurBrute, String labelBrut, boolean checked) {
/*  770 */     String valeur = escapeHtml(valeurBrute);
/*  771 */     String label = escapeHtml(labelBrut);
/*  772 */     StringBuilder sb = new StringBuilder();
/*  773 */     sb.append("  <label class='radio-chip-item'>\n");
/*  774 */     sb.append("    <input type='radio' name='").append(nom).append("' value='").append(valeur)
/*  775 */       .append("' class='hidden-radio'").append(checked ? " checked" : "").append(">\n");
/*  776 */     sb.append("    <span class='chip-content'>\n");
/*  777 */     sb.append("      <span class='chip-text'>").append(label).append("</span>\n");
/*  778 */     sb.append("      <span class='chip-check'><i class='material-symbols-rounded'>check_circle</i></span>\n");
/*  779 */     sb.append("    </span>\n");
/*  780 */     sb.append("  </label>\n");
/*  781 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsert() throws Exception {
/*  792 */     String temp = "";
/*      */ 
/*      */     
/*  795 */     if (getEstRadio()) {
/*  796 */       temp = temp + "<style>\n  .radio-chip-group {\n    display: flex;\n    flex-wrap: wrap;\n    gap: 8px;\n  }\n  .radio-chip-item {\n    position: relative;\n    display: inline-flex;\n    cursor: pointer;\n  }\n  .radio-chip-item .hidden-radio {\n    position: absolute;\n    opacity: 0;\n    width: 0;\n    height: 0;\n    margin: 0;\n  }\n  .radio-chip-item .chip-content {\n    display: flex;\n    align-items: center;\n    gap: 8px;\n    height: 36px;\n    box-sizing: border-box;\n    padding: var(--Bases-4-space-2, 8px) var(--Bases-4-space-3, 12px);\n    border: 1px solid var(--Border, #f3f4f4);\n    border-radius: var(--radius-r2, 8px);\n    background: #ffffff;\n    transition: border-color 0.15s ease, padding 0.15s ease;\n    user-select: none;\n  }\n  .radio-chip-item .chip-text {\n    font-family: 'DM Sans', sans-serif;\n    font-weight: 400;\n    font-size: 14px;\n    line-height: normal;\n    color: var(--Text-text-primary, #1c1f21);\n    white-space: nowrap;\n  }\n  .radio-chip-item .chip-check {\n    display: none;\n    align-items: center;\n    justify-content: center;\n    width: 16px;\n    height: 16px;\n    font-size: 16px;\n    color: var(--Primaire-blue-main-color, #2b68d9);\n    flex-shrink: 0;\n  }\n  .radio-chip-item .hidden-radio:checked ~ .chip-content {\n    border: 2px solid var(--Primaire-blue-main-color, #2b68d9);\n    padding: calc(var(--Bases-4-space-2, 8px) - 1px) calc(var(--Bases-4-space-3, 12px) - 1px);\n  }\n  .radio-chip-item .hidden-radio:checked ~ .chip-content .chip-check {\n    display: flex;\n  }\n  .radio-chip-item .hidden-radio:focus-visible ~ .chip-content {\n    outline: 2px solid var(--Primaire-blue-main-color, #2b68d9);\n    outline-offset: 2px;\n  }\n</style>\n";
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
/*  858 */       List<String> selected = parseSelectedValues(getValeur());
/*  859 */       boolean hasSelection = !selected.isEmpty();
/*      */       
/*  861 */       temp = temp + "<div class='radio-chip-group' id='" + getNom() + "_radio'>\n";
/*      */       
/*  863 */       if (getBase() != null && (getBase()).length > 0) {
/*  864 */         for (int i = 0; i < (getBase()).length; i++) {
/*  865 */           boolean checked; String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/*  866 */           String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*      */           
/*  868 */           if (hasSelection) {
/*  869 */             checked = selected.contains(champValeur);
/*      */           } else {
/*  871 */             checked = (getDefaultSelected() != null && champValeur.equalsIgnoreCase(getDefaultSelected()));
/*      */           } 
/*  873 */           temp = temp + buildRadioChip(getNom(), champValeur, champAffiche, checked);
/*      */         } 
/*  875 */       } else if (getValeurBrute() != null && (getValeurBrute()).length > 0) {
/*  876 */         for (int i = 0; i < (getValeurBrute()).length; i++) {
/*  877 */           boolean checked; String champAffiche = String.valueOf(getValeurBrute()[i]);
/*      */ 
/*      */           
/*  880 */           String champValeur = (getColValeurBrute() != null && i < (getColValeurBrute()).length) ? getColValeurBrute()[i] : champAffiche;
/*      */ 
/*      */           
/*  883 */           if (hasSelection) {
/*  884 */             checked = selected.contains(champValeur);
/*      */           } else {
/*  886 */             checked = (getDefaultSelected() != null && champValeur.equalsIgnoreCase(getDefaultSelected()));
/*      */           } 
/*  888 */           temp = temp + buildRadioChip(getNom(), champValeur, champAffiche, checked);
/*      */         } 
/*      */       } 
/*  891 */       temp = temp + "</div>\n";
/*  892 */       setHtmlInsert(temp);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  897 */     if (getEstMultiple()) {
/*  898 */       temp = temp + "<style>\n\n.filtre-nb.badge-count {\n  text-align: center;\n}\n  .dropdown.multiselect-checkbox {\n    margin: 0;\n    position: relative;\n    width: 100%;\n  }\n  .btn.btn-secondary.btn-small.dropdown-toggle {\n    padding: var(--Bases-4-space-2, 8px) var(--Bases-4-space-3, 12px);\n    height: 34px;\n    width: 100%;\n    display: flex;\n    align-items: center;\n    justify-content: space-between;\n  }\n  .dropdown-toggle .arrow-icon {\n    transition: transform 0.3s ease;\n  }\n  .multiselect-checkbox.open .dropdown-toggle .arrow-icon {\n    transform: rotate(180deg);\n  }\n  /* Menu flottant avec position FIXED pour sortir de la modale */\n  .custom-dropdown-menu {\n    display: none;\n    position: fixed; /* <-- LE SECRET EST LÃ */\n    background: #ffffff;\n    border: 1px solid var(--Border, #E5E7EB);\n    border-radius: 12px;\n    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);\n    z-index: 999999; /* Toujours au premier plan */\n    overflow: hidden;\n  }\n  .custom-dropdown-menu.show {\n    display: block;\n    animation: fadeInMenu 0.15s ease-out;\n  }\n  @keyframes fadeInMenu {\n    from { opacity: 0; transform: translateY(-5px); }\n    to { opacity: 1; transform: translateY(0); }\n  }\n  .checkbox-list-wrapper {\n    max-height: 220px;\n    overflow-y: auto;\n    display: flex;\n    flex-direction: column;\n    gap: 12px;\n    padding: 16px;\n  }\n  .custom-dropdown-item {\n    display: flex;\n    align-items: center;\n    gap: 12px;\n    cursor: pointer;\n    margin: 0;\n  }\n  .hidden-cb {\n    position: absolute;\n    opacity: 0;\n    cursor: pointer;\n    height: 0;\n    width: 0;\n  }\n  .custom-cb {\n    width: 22px;\n    height: 22px;\n    border-radius: 6px;\n    border: 1.5px solid var(--Onyx-200, #9b9ea0);\n    display: flex;\n    align-items: center;\n    justify-content: center;\n    transition: all 0.2s ease;\n    background: white;\n    flex-shrink: 0;\n  }\n  .cb-text {\n    font-size: 14px;\n    color: var(--Onyx-700, #1c1f21);\n    font-weight: 500;\n    user-select: none;\n  }\n  .custom-cb .check-icon {\n    font-size: 16px;\n    color: white;\n    opacity: 0;\n    transform: scale(0.5);\n    transition: all 0.2s cubic-bezier(0.4, 0, 0.2, 1);\n  }\n  .hidden-cb:checked ~ .custom-cb {\n    background-color: var(--Primaire-blue-main-color, #2b68d9);\n    border-color: var(--Primaire-blue-main-color, #2b68d9);\n  }\n  .hidden-cb:checked ~ .custom-cb .check-icon {\n    opacity: 1;\n    transform: scale(1);\n  }\n  .checkbox-list-wrapper::-webkit-scrollbar { width: 6px; }\n  .checkbox-list-wrapper::-webkit-scrollbar-thumb { background-color: var(--Onyx-100, #c3c5c6); border-radius: 4px; }\n</style>\n";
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1000 */       String idBloc = getNom() + "_ms";
/* 1001 */       List<String> selected = parseSelectedValues(getValeur());
/*      */ 
/*      */       
/* 1004 */       temp = temp + "<div class='dropdown multiselect-checkbox' id='" + idBloc + "'>\n";
/* 1005 */       temp = temp + "  <button type='button' class='btn btn-secondary btn-small dropdown-toggle' aria-expanded='false'>\n";
/* 1006 */       temp = temp + "    <span class='dropdown-label'>Choisir</span><i class='material-symbols-rounded arrow-icon'>expand_more</i>\n";
/* 1007 */       temp = temp + "  </button>\n";
/*      */ 
/*      */       
/* 1010 */       temp = temp + "  <div class='custom-dropdown-menu'>\n";
/* 1011 */       temp = temp + "    <div class='checkbox-list-wrapper'>\n";
/*      */ 
/*      */       
/* 1014 */       if (isEstVide()) {
/* 1015 */         temp = temp + "      <label class='custom-dropdown-item'>\n";
/* 1016 */         temp = temp + "        <input type='checkbox' name='" + getNom() + "' value='' class='hidden-cb' " + (selected.contains("") ? "checked" : "") + ">\n";
/* 1017 */         temp = temp + "        <span class='custom-cb'><i class='material-symbols-rounded check-icon'>check</i></span>\n";
/* 1018 */         temp = temp + "        <span class='cb-text'>(Vide)</span>\n";
/* 1019 */         temp = temp + "      </label>\n";
/*      */       } 
/*      */ 
/*      */       
/* 1023 */       if (getBase() != null && (getBase()).length > 0) {
/* 1024 */         for (int i = 0; i < (getBase()).length; i++) {
/* 1025 */           String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/* 1026 */           String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/* 1027 */           boolean checked = selected.contains(champValeur);
/*      */           
/* 1029 */           temp = temp + "      <label class='custom-dropdown-item'>\n";
/* 1030 */           temp = temp + "        <input type='checkbox' name='" + getNom() + "' value='" + escapeHtml(champValeur) + "' class='hidden-cb' " + (checked ? "checked" : "") + ">\n";
/* 1031 */           temp = temp + "        <span class='custom-cb'><i class='material-symbols-rounded check-icon'>check</i></span>\n";
/* 1032 */           temp = temp + "        <span class='cb-text'>" + escapeHtml(champAffiche) + "</span>\n";
/* 1033 */           temp = temp + "      </label>\n";
/*      */         } 
/*      */       }
/* 1036 */       temp = temp + "    </div>\n";
/*      */       
/* 1038 */       temp = temp + "    <div class='dropdown-action-row' style='display:flex;align-items:center;justify-content:space-between;padding:12px 16px;border-top:1px solid var(--Onyx-050, #ebebec);'>\n";
/* 1039 */       temp = temp + "      <span class='reset-link clear-multi' style='color:var(--Primaire-blue-main-color, #2b68d9);font-size:14px;font-weight:600;cursor:pointer;user-select:none;'>R&eacute;initialiser</span>\n";
/* 1040 */       temp = temp + "      <span class='filtre-nb badge-count'>0</span>\n";
/* 1041 */       temp = temp + "    </div>\n";
/*      */       
/* 1043 */       temp = temp + "  </div>\n";
/* 1044 */       temp = temp + "</div>\n";
/*      */ 
/*      */       
/* 1047 */       temp = temp + "<script>\n(function () {\n    const rootId = '" + idBloc + "';\n    const root = document.getElementById(rootId);\n    if (!root) return;\n\n    // Nettoyage en cas de rechargement AJAX (Ã©vite les doublons de menus)\n    const menuId = 'menu_' + rootId;\n    const oldMenu = document.getElementById(menuId);\n    if (oldMenu && oldMenu.parentNode === document.body) {\n        oldMenu.remove();\n    }\n\n    const btn = root.querySelector('.dropdown-toggle');\n    const label = root.querySelector('.dropdown-label');\n    const menu = root.querySelector('.custom-dropdown-menu');\n    menu.id = menuId;\n\n    // DÃPLACEMENT STRATÃGIQUE : On sort le menu de la modale vers le body\n    document.body.appendChild(menu);\n\n    // CrÃ©ation d'un conteneur dans le formulaire pour envoyer les donnÃ©es au serveur\n    let hiddenContainer = document.createElement('div');\n    root.appendChild(hiddenContainer);\n\n    // On cherche maintenant les Ã©lÃ©ments DANS le menu dÃ©placÃ©\n    const boxes = Array.from(menu.querySelectorAll(\"input[type='checkbox']\"));\n    const clearBtn = menu.querySelector('.clear-multi');\n    const badge = menu.querySelector('.badge-count');\n\n    function updateUI() {\n        const selected = boxes.filter(cb => cb.checked);\n        const count = selected.length;\n\n        // 1. Synchronisation avec le formulaire (crÃ©ation d'inputs invisibles)\n        hiddenContainer.innerHTML = '';\n        selected.forEach(cb => {\n            const input = document.createElement('input');\n            input.type = 'hidden';\n            input.name = cb.name;\n            input.value = cb.value;\n            hiddenContainer.appendChild(input);\n        });\n\n        // 2. Mise Ã  jour de l'affichage\n        if (count === 0) {\n            label.textContent = 'Choisir';\n        } else if (count === 1) {\n            label.textContent = selected[0].closest('label').querySelector('.cb-text').textContent.trim();\n        } else {\n            label.innerHTML = count + ' s&eacute;lectionn&eacute;s';\n        }\n        if(badge) badge.textContent = count;\n    }\n\n    function positionMenu() {\n        const rect = btn.getBoundingClientRect();\n        menu.style.width = rect.width + 'px';\n        menu.style.left = rect.left + 'px';\n        \n        // S'il n'y a pas assez de place en bas, on l'ouvre vers le haut !\n        const spaceBelow = window.innerHeight - rect.bottom;\n        const menuHeight = menu.offsetHeight || 290;\n        if (spaceBelow < menuHeight && rect.top > menuHeight) {\n            menu.style.top = 'auto';\n            menu.style.bottom = (window.innerHeight - rect.top + 4) + 'px';\n        } else {\n            menu.style.bottom = 'auto';\n            menu.style.top = (rect.bottom + 4) + 'px';\n        }\n    }\n\n    btn.addEventListener('click', (e) => {\n        e.stopPropagation();\n        if(!menu.classList.contains('show')) {\n             menu.style.display = 'block'; // Necessaire pour mesurer la hauteur rÃ©elle avant affichage final\n             positionMenu();\n             menu.classList.add('show');\n             root.classList.add('open');\n        } else {\n             menu.classList.remove('show');\n             root.classList.remove('open');\n             setTimeout(() => menu.style.display = 'none', 150);\n        }\n    });\n\n    // Fermer le menu en cas de dÃ©filement (scroll) dans la modale ou la page\n    document.addEventListener('scroll', (e) => {\n        if (menu.contains(e.target)) return; // Autoriser le scroll Ã  l'intÃ©rieur du menu lui-mÃªme\n        if (menu.classList.contains('show')) {\n            menu.classList.remove('show');\n            root.classList.remove('open');\n            setTimeout(() => menu.style.display = 'none', 150);\n        }\n    }, true);\n\n    boxes.forEach(cb => {\n        cb.addEventListener('change', updateUI);\n    });\n\n    if (clearBtn) {\n        clearBtn.addEventListener('click', (e) => {\n            e.stopPropagation();\n            boxes.forEach(cb => cb.checked = false);\n            updateUI();\n        });\n    }\n\n    document.addEventListener('click', (e) => {\n        if (!root.contains(e.target) && !menu.contains(e.target)) {\n            menu.classList.remove('show');\n            root.classList.remove('open');\n            setTimeout(() => menu.style.display = 'none', 150);\n        }\n    });\n\n    updateUI();\n})();\n</script>\n";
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
/* 1166 */       setHtmlInsert(temp);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1171 */     temp = "<select name=" + getNom() + " class=" + getCss() + " id=" + getNom() + " " + getAutre() + " >";
/*      */     
/* 1173 */     if (this.valeurBrute != null && this.valeurBrute.length > 0) {
/* 1174 */       temp = makeHtmlValeur(temp);
/*      */     }
/*      */     
/* 1177 */     if (isEstVide()) temp = temp + "<option value='' multi-lang>(Vide)</option>"; 
/* 1178 */     if (getBase() != null && (getBase()).length > 0) {
/* 1179 */       for (int i = 0; i < (getBase()).length; i++) {
/* 1180 */         String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/* 1181 */         String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/* 1182 */         String selected = "";
/*      */         
/* 1184 */         if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null) {
/* 1185 */           if (champValeur.compareToIgnoreCase(getDefaultSelected()) == 0) {
/* 1186 */             selected = "selected";
/*      */           }
/* 1188 */         } else if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/* 1189 */           selected = "selected";
/*      */         } 
/* 1191 */         temp = temp + "<option value='" + champValeur + "' " + selected + " multi-lang>" + champAffiche + "</option>";
/*      */       } 
/*      */     }
/* 1194 */     temp = temp + "</select>";
/* 1195 */     setHtmlInsert(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void ajouterValeur(String[] valeur, String[] affiche) {
/* 1205 */     setColValeurBrute(valeur);
/* 1206 */     setValeurBrute((Object[])affiche);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColAffiche(String colAffiche) {
/* 1212 */     this.colAffiche = colAffiche;
/*      */   }
/*      */   
/*      */   public String getColAffiche() throws Exception {
/* 1216 */     if (this.colAffiche == null) {
/* 1217 */       if (getSingleton() != null) {
/* 1218 */         return getSingleton().getFieldList()[1].getName();
/*      */       }
/* 1220 */       return getColValeur();
/*      */     } 
/* 1222 */     return this.colAffiche;
/*      */   }
/*      */   
/*      */   public void setColValeur(String colValeur) {
/* 1226 */     this.colValeur = colValeur;
/*      */   }
/*      */   
/*      */   public String getColValeur() {
/* 1230 */     if (this.colValeur == null && 
/* 1231 */       getBase() != null && (getBase()).length > 0) {
/* 1232 */       return getBase()[0].getAttributIDName();
/*      */     }
/*      */     
/* 1235 */     return this.colValeur;
/*      */   }
/*      */   
/*      */   public void setSingleton(ClassMAPTable singleton) {
/* 1239 */     this.singleton = singleton;
/*      */   }
/*      */   
/*      */   public ClassMAPTable getSingleton() {
/* 1243 */     return this.singleton;
/*      */   }
/*      */   
/*      */   public void setValeurBrute(Object[] valeurBrute) {
/* 1247 */     this.valeurBrute = valeurBrute;
/*      */   }
/*      */   
/*      */   public Object[] getValeurBrute() {
/* 1251 */     return this.valeurBrute;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColValeurBrute(String[] colValeurBrute) {
/* 1259 */     this.colValeurBrute = colValeurBrute;
/*      */   }
/*      */   
/*      */   public String[] getColValeurBrute() {
/* 1263 */     return this.colValeurBrute;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDefaultSelected(String defaultSelected) {
/* 1271 */     setDefaut(defaultSelected);
/*      */   }
/*      */ 
/*      */   
/*      */   public String getDefaultSelected() {
/* 1276 */     return getDefaut();
/*      */   }
/*      */   
/*      */   public void setApresW(String apresW) {
/* 1280 */     this.apresW = apresW;
/*      */   }
/*      */   
/*      */   private static String escapeHtml(String value) {
/* 1284 */     if (value == null) return ""; 
/* 1285 */     return value.replace("&", "&amp;")
/* 1286 */       .replace("<", "&lt;")
/* 1287 */       .replace(">", "&gt;")
/* 1288 */       .replace("\"", "&quot;")
/* 1289 */       .replace("'", "&#39;");
/*      */   }
/*      */   
/*      */   private List<String> parseSelectedValues(String raw) {
/* 1293 */     List<String> res = new ArrayList<>();
/* 1294 */     if (raw == null || raw.trim().isEmpty()) {
/* 1295 */       return res;
/*      */     }
/* 1297 */     String cleaned = raw.replace("'", "");
/* 1298 */     String[] parts = cleaned.split("[,;]");
/* 1299 */     for (String p : parts) {
/* 1300 */       if (p != null && !p.trim().isEmpty()) {
/* 1301 */         res.add(p.trim());
/*      */       }
/*      */     } 
/* 1304 */     return res;
/*      */   }
/*      */   
/*      */   public String getApresW() {
/* 1308 */     return this.apresW;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeStatut() {
/* 1315 */     String[] affiche = { "ENC", "EFA", "ECD", "STG" };
/* 1316 */     String[] valeur = { "ENC", "EFA", "ECD", "STG" };
/* 1317 */     setValeurBrute((Object[])affiche);
/* 1318 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeTypeInterneExterne() {
/* 1324 */     String[] affiche = { "Interne", "Externe" };
/* 1325 */     String[] valeur = { "interne", "externe" };
/* 1326 */     setValeurBrute((Object[])affiche);
/* 1327 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeString(String[] aaffiche, String[] value) {
/* 1336 */     String[] affiche = aaffiche;
/* 1337 */     String[] valeur = value;
/* 1338 */     setValeurBrute((Object[])affiche);
/* 1339 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeTypeDeplacementArrive() {
/* 1346 */     String[] affiche = { "Final", "Intermediaire", "Retour" };
/* 1347 */     String[] valeur = { "Final", "Intermediaire", "Retour" };
/* 1348 */     setValeurBrute((Object[])affiche);
/* 1349 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeTypeRoute() {
/* 1356 */     String[] affiche = { "Ville", "Route" };
/* 1357 */     String[] valeur = { "0", "1" };
/* 1358 */     setValeurBrute((Object[])affiche);
/* 1359 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeEnquete() {
/* 1366 */     String[] affiche = { "Pris en charge", "Rejeter" };
/* 1367 */     String[] valeur = { "0", "1" };
/* 1368 */     setValeurBrute((Object[])affiche);
/* 1369 */     setColValeurBrute(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeListeFromArray(String afficher, String val, ClassMAPTable[] array) throws Exception {
/*      */     try {
/* 1381 */       Method valeurAffiche = array[0].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(afficher), null);
/* 1382 */       Method valeurVal = array[0].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(val), null);
/* 1383 */       String[] affiche = new String[array.length];
/* 1384 */       String[] valeur = new String[array.length];
/* 1385 */       for (int i = 0; i < array.length; i++) {
/* 1386 */         affiche[i] = (String)valeurAffiche.invoke(array[i], null);
/* 1387 */         valeur[i] = (String)valeurVal.invoke(array[i], null);
/*      */       } 
/* 1389 */       setValeurBrute((Object[])affiche);
/* 1390 */       setColValeurBrute(valeur);
/* 1391 */     } catch (Exception e) {
/* 1392 */       e.printStackTrace();
/* 1393 */       throw new Exception("method get" + Utilitaire.convertDebutMajuscule(afficher) + " get" + Utilitaire.convertDebutMajuscule(val) + " introuvable");
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setDeroulanteDependante(Liste autre, String nomColonneFiltreAutre, String event) throws Exception {
/* 1398 */     String evenement = "onblur";
/* 1399 */     if (event != null && event.compareToIgnoreCase("") != 0) evenement = event;
/*      */     
/* 1401 */     setAutre(" " + getAutre() + " " + evenement + "=\"dependante(this.value,'" + autre.getNom() + "','" + autre.getSingleton().getNomTable() + "','" + autre
/* 1402 */         .getSingleton().getClass().getName() + "','" + nomColonneFiltreAutre + "','" + autre.getColValeur() + "','" + autre.getColAffiche() + "')\"");
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDeroulanteDependante(Formulaire formu, String autre, String nomColonneFiltreAutre, String event) throws Exception {
/* 1407 */     Liste c = (Liste)formu.getChamp(autre);
/* 1408 */     setDeroulanteDependante(c, nomColonneFiltreAutre, event);
/*      */   }
/*      */   
/*      */   public void setDeroulanteDependanteAvecTiret(Liste autre, String nomColonneFiltreAutre, String event, boolean esttiret) throws Exception {
/* 1412 */     String evenement = "onblur";
/* 1413 */     if (event != null && event.compareToIgnoreCase("") != 0) evenement = event; 
/* 1414 */     setAutre(getAutre() + " " + evenement + "=\"dependantewithtiret(this.value,'" + autre.getNom() + "','" + autre.getSingleton().getNomTable() + "','" + autre
/* 1415 */         .getSingleton().getClass().getName() + "','" + nomColonneFiltreAutre + "','" + autre.getColValeur() + "','" + autre.getColAffiche() + "','" + esttiret + "')\"");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlInsertTableau(int indice) throws Exception {
/* 1423 */     String temp = "";
/* 1424 */     temp = "<select name=" + getNom() + " class=" + getCss() + " id=" + getNom() + " " + getAutre() + " >";
/*      */     
/* 1426 */     if (this.valeurBrute != null && this.valeurBrute.length > 0) {
/* 1427 */       temp = makeHtmlValeur(temp);
/*      */     }
/*      */     
/* 1430 */     if (getBase() != null && (getBase()).length > 0)
/*      */     {
/* 1432 */       for (int i = 0; i < (getBase()).length; i++) {
/* 1433 */         String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/* 1434 */         String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/* 1435 */         String selected = "";
/*      */         
/* 1437 */         if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null) {
/* 1438 */           if (champValeur.compareToIgnoreCase(getDefaultSelected()) == 0) {
/* 1439 */             selected = "selected";
/*      */           }
/* 1441 */         } else if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/* 1442 */           selected = "selected";
/*      */         } 
/* 1444 */         temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*      */       } 
/*      */     }
/* 1447 */     temp = temp + "</select>";
/* 1448 */     setHtmlTableauInsert(temp);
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
/*      */   
/*      */   public String makeHtmlTabInsert(int indice) throws Exception {
/* 1467 */     String temp = "";
/* 1468 */     temp = "<select name=" + getNom() + "_" + indice + " class=" + getCss() + " id=" + getNom() + "_" + indice + " " + getAutre() + " >";
/*      */     
/* 1470 */     if (this.valeurBrute != null && this.valeurBrute.length > 0) {
/* 1471 */       temp = makeHtmlValeur(temp);
/*      */     }
/*      */ 
/*      */     
/* 1475 */     if (getBase() != null && (getBase()).length > 0)
/*      */     {
/* 1477 */       for (int i = 0; i < (getBase()).length; i++) {
/*      */         
/* 1479 */         String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*      */         
/* 1481 */         String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/* 1482 */         String selected = "";
/*      */         
/* 1484 */         if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null) {
/*      */           
/* 1486 */           if (champValeur.compareToIgnoreCase(getDefaultSelected()) == 0)
/*      */           {
/* 1488 */             selected = "selected";
/*      */           }
/* 1490 */         } else if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/*      */           
/* 1492 */           selected = "selected";
/*      */         } 
/* 1494 */         temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*      */       } 
/*      */     }
/* 1497 */     temp = temp + "</select>";
/* 1498 */     setHtmlTableauInsert(temp);
/* 1499 */     return temp;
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
/*      */ 
/*      */   
/*      */   public String makeHtmlTabInsert(int indice, String valeur) throws Exception {
/* 1519 */     String temp = "";
/* 1520 */     setValeur(valeur);
/* 1521 */     temp = "<select name=" + getNom() + "_" + indice + " class=" + getCss() + " id=" + getNom() + "_" + indice + " " + getAutre() + " >";
/*      */     
/* 1523 */     if (this.valeurBrute != null && this.valeurBrute.length > 0) {
/* 1524 */       temp = makeHtmlValeur(temp);
/*      */     }
/*      */ 
/*      */     
/* 1528 */     if (getBase() != null && (getBase()).length > 0)
/*      */     {
/* 1530 */       for (int i = 0; i < (getBase()).length; i++) {
/*      */         
/* 1532 */         String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*      */         
/* 1534 */         String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/* 1535 */         String selected = "";
/*      */         
/* 1537 */         if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null) {
/*      */           
/* 1539 */           if (champValeur.compareToIgnoreCase(getDefaultSelected()) == 0)
/*      */           {
/* 1541 */             selected = "selected";
/*      */           }
/* 1543 */         } else if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/*      */           
/* 1545 */           selected = "selected";
/*      */         } 
/* 1547 */         temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*      */       } 
/*      */     }
/* 1550 */     temp = temp + "</select>";
/* 1551 */     setHtmlTableauInsert(temp);
/* 1552 */     return temp;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlTableauInsert(int i, String valeur) throws Exception {
/* 1557 */     return makeHtmlTabInsert(i, valeur);
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Liste.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */