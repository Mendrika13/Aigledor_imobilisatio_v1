/*      */ package menu;
/*      */ 
/*      */ import bean.AdminGen;
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import historique.MapUtilisateur;
/*      */ import java.sql.Connection;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import mg.cnaps.utilisateur.CNAPSUser;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MenuDynamique
/*      */   extends ClassMAPTable
/*      */ {
/*      */   private String id;
/*      */   private String libelle;
/*      */   private String icone;
/*      */   private String href;
/*      */   private int rang;
/*      */   private int niveau;
/*      */   private String id_pere;
/*      */   private Object element;
/*   35 */   private ArrayList<MenuDynamique> fils = new ArrayList<>();
/*      */   
/*      */   private String description;
/*      */   
/*      */   public String getDescription() {
/*   40 */     return this.description;
/*      */   }
/*      */   
/*      */   public void setDescription(String description) {
/*   44 */     this.description = description;
/*      */   }
/*      */   
/*      */   public ArrayList<MenuDynamique> getFils() {
/*   48 */     return this.fils;
/*      */   }
/*      */   
/*      */   public void setFils(ArrayList<MenuDynamique> fils) {
/*   52 */     this.fils = fils;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setRang(int value) {
/*   57 */     this.rang = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getRang() {
/*   64 */     return this.rang;
/*      */   }
/*      */   
/*      */   public void setNiveau(int value) {
/*   68 */     this.niveau = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNiveau() {
/*   75 */     return this.niveau;
/*      */   }
/*      */   
/*      */   public void setId_pere(String value) {
/*   79 */     this.id_pere = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getId_pere() {
/*   86 */     return this.id_pere;
/*      */   }
/*      */   
/*      */   public void setIcone(String value) {
/*   90 */     this.icone = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getIcone() {
/*   97 */     return this.icone;
/*      */   }
/*      */   
/*      */   public void setId(String value) {
/*  101 */     this.id = value;
/*      */   }
/*      */   
/*      */   public String getId() {
/*  105 */     return this.id;
/*      */   }
/*      */   
/*      */   public void setLibelle(String value) {
/*  109 */     this.libelle = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLibelle() {
/*  116 */     return this.libelle;
/*      */   }
/*      */   
/*      */   public void setHref(String value) {
/*  120 */     this.href = value;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHref() {
/*  127 */     return this.href;
/*      */   }
/*      */   
/*      */   public boolean estFeuille() {
/*  131 */     return (getHref() != null || getHref().compareTo("") == 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MenuDynamique[] getElem_menu(int niveau) throws Exception {
/*  141 */     MenuDynamique[] elem = (MenuDynamique[])CGenUtil.rechercher(this, null, null, " AND NIVEAU='" + niveau + "' ORDER BY rang");
/*  142 */     if (elem != null && elem.length > 0)
/*      */     {
/*  144 */       return elem;
/*      */     }
/*  146 */     throw new Exception("ID NON VALIDE");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/*  156 */     return "[" + this.id + ", " + this.libelle + ", " + this.niveau + ", " + this.rang + ", " + this.icone + ", " + this.id_pere + ", " + this.href + "]";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public MenuDynamique() {
/*  162 */     setNomTable("MENUDYNAMIQUE");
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
/*      */   public MenuDynamique(String id, String libelle, String href, String icone, String pere, int niveau, int rang) {
/*  175 */     setId(id);
/*  176 */     setLibelle(libelle);
/*  177 */     setHref(href);
/*  178 */     setIcone(icone);
/*  179 */     setId_pere(pere);
/*  180 */     setNiveau(niveau);
/*  181 */     setRang(rang);
/*  182 */     setNomTable("MENUDYNAMIQUE");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MenuDynamique(String id) throws Exception {
/*  191 */     MenuDynamique[] elem = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), null, null, " AND id='" + id + "'");
/*  192 */     if (elem != null && elem.length > 0) {
/*  193 */       MenuDynamique el = elem[0];
/*  194 */       setId(el.getId());
/*  195 */       setLibelle(el.getLibelle());
/*  196 */       setHref(el.getHref());
/*  197 */       setIcone(el.getIcone());
/*  198 */       setId_pere(el.getId_pere());
/*  199 */       setNiveau(el.getNiveau());
/*  200 */       setRang(el.getRang());
/*  201 */       setNomTable("MENUDYNAMIQUE");
/*      */     } 
/*  203 */     throw new Exception("ID NON VALIDE");
/*      */   }
/*      */ 
/*      */   
/*      */   public String getTuppleID() {
/*  208 */     return this.id;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getAttributIDName() {
/*  213 */     return "id";
/*      */   }
/*      */   
/*      */   public void construirePK(Connection c) throws Exception {
/*  217 */     setNomTable("MENUDYNAMIQUE");
/*  218 */     preparePk("MENU", "getSeqmenud");
/*  219 */     setId(makePK(c));
/*      */   }
/*      */ 
/*      */   
/*      */   public int hashCode() {
/*  224 */     int hash = 7;
/*  225 */     hash = 59 * hash + Objects.hashCode(this.id);
/*  226 */     return hash;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean equals(Object obj) {
/*  231 */     if (obj == null) {
/*  232 */       return false;
/*      */     }
/*  234 */     if (getClass() != obj.getClass()) {
/*  235 */       return false;
/*      */     }
/*  237 */     MenuDynamique other = (MenuDynamique)obj;
/*  238 */     if (!Objects.equals(this.id, other.id)) {
/*  239 */       return false;
/*      */     }
/*  241 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ArrayList<ArrayList<MenuDynamique>> getElementMenu(HttpServletRequest request, MapUtilisateur user, CNAPSUser cnapsUser) {
/*  251 */     MenuDynamique[] interdit = null;
/*  252 */     MenuDynamique[] autorise = null;
/*  253 */     MenuDynamique[] tabMenu = null;
/*  254 */     ArrayList<ArrayList<MenuDynamique>> arbre = new ArrayList<>();
/*      */ 
/*      */     
/*      */     try {
/*  258 */       if (request.getServletContext().getAttribute("tabMenu") != null) {
/*  259 */         tabMenu = (MenuDynamique[])request.getServletContext().getAttribute("tabMenu");
/*      */       } else {
/*  261 */         tabMenu = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), null, null, " order by niveau,rang asc");
/*  262 */         request.getServletContext().setAttribute("tabMenu", tabMenu);
/*      */       } 
/*  264 */       String codeService = "%";
/*  265 */       String codeDr = "%";
/*  266 */       if (cnapsUser != null) {
/*  267 */         codeService = cnapsUser.getCode_service().trim();
/*  268 */         codeDr = cnapsUser.getCode_dr().trim();
/*      */       } 
/*  270 */       String reketyInterdit = "select MENUDYNAMIQUE.* from MENUDYNAMIQUE inner join usermenu on usermenu.IDMENU=MENUDYNAMIQUE.ID  where interdit=1 and (refuser='*' or refuser='" + user.getRefuser() + "' OR idrole='" + user.getIdrole() + "' OR CODESERVICE='" + codeService + "' OR CODEDIR='" + codeDr + "'  ) order by MENUDYNAMIQUE.niveau,MENUDYNAMIQUE.rang asc";
/*  271 */       String reketyAutorise = "select MENUDYNAMIQUE.* from MENUDYNAMIQUE inner join usermenu on ( usermenu.IDMENU=MENUDYNAMIQUE.ID)  where (interdit=0 OR interdit is null) and (  refuser='*' or refuser='" + user.getRefuser() + "' OR idrole='" + user.getIdrole() + "' OR CODESERVICE='" + codeService + "' OR CODEDIR='" + codeDr + "'  ) order by MENUDYNAMIQUE.niveau,MENUDYNAMIQUE.rang asc";
/*  272 */       interdit = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), reketyInterdit);
/*  273 */       autorise = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), reketyAutorise);
/*      */       
/*  275 */       List<MenuDynamique> listInterdit = Arrays.asList(interdit);
/*  276 */       HashSet<MenuDynamique> listAutorise = getParentsAndFils(autorise, tabMenu);
/*      */       
/*  278 */       ArrayList<MenuDynamique> arbreNiveau = new ArrayList<>();
/*  279 */       for (MenuDynamique elt : tabMenu) {
/*  280 */         if (!listInterdit.contains(elt) && listAutorise.contains(elt))
/*      */         {
/*      */           
/*  283 */           if (arbre.isEmpty()) {
/*  284 */             arbreNiveau.add(elt);
/*  285 */             arbre.add(arbreNiveau);
/*      */           }
/*  287 */           else if (arbre.size() >= elt.getNiveau()) {
/*  288 */             ((ArrayList<MenuDynamique>)arbre.get(elt.getNiveau() - 1)).add(elt);
/*      */           } else {
/*  290 */             arbreNiveau = new ArrayList<>();
/*  291 */             arbreNiveau.add(elt);
/*  292 */             arbre.add(arbreNiveau);
/*      */           } 
/*      */         }
/*      */       } 
/*  296 */     } catch (Exception ex) {
/*  297 */       Logger.getLogger(MenuDynamique.class.getName()).log(Level.SEVERE, (String)null, ex);
/*  298 */       return null;
/*      */     } 
/*  300 */     return arbre;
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
/*      */   public static MenuDynamique addFirstElement(ArrayList<ArrayList<MenuDynamique>> arbre, ArrayList<MenuDynamique> listAutorise, int niveau) throws Exception {
/*      */     try {
/*  313 */       MenuDynamique retour = null;
/*  314 */       if (arbre.size() != niveau) {
/*  315 */         retour = addFirstElement(arbre, listAutorise, niveau - 1);
/*      */       } else {
/*      */         
/*  318 */         for (MenuDynamique elt : listAutorise) {
/*  319 */           if (elt.getNiveau() == niveau + 1) {
/*  320 */             ArrayList<MenuDynamique> arbreNiveau = new ArrayList<>();
/*      */             
/*  322 */             arbreNiveau.add(elt);
/*  323 */             arbre.add(arbreNiveau);
/*  324 */             return elt;
/*      */           } 
/*      */         } 
/*      */       } 
/*  328 */       return retour;
/*  329 */     } catch (Exception ex) {
/*  330 */       throw ex;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void getParents(HashSet<MenuDynamique> set, MenuDynamique[] tab, MenuDynamique[] total) {
/*  341 */     for (MenuDynamique elt : tab) {
/*  342 */       set.add(elt);
/*  343 */       checkParent(set, elt, total);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkParent(HashSet<MenuDynamique> set, MenuDynamique elt, MenuDynamique[] total) {
/*  353 */     for (MenuDynamique em : total) {
/*  354 */       if (em.getId().equals(elt.getId_pere())) {
/*  355 */         set.add(em);
/*  356 */         checkParent(set, em, total);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void getFils(HashSet<MenuDynamique> set, MenuDynamique[] tab, MenuDynamique[] total) {
/*  367 */     for (MenuDynamique elt : tab) {
/*      */       
/*  369 */       set.add(elt);
/*  370 */       checkFils(set, elt, total);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void checkFils(HashSet<MenuDynamique> set, MenuDynamique elt, MenuDynamique[] total) {
/*  380 */     for (MenuDynamique em : total) {
/*  381 */       if (em.getId_pere() != null && em.getId_pere().equals(elt.getId())) {
/*      */         
/*  383 */         set.add(em);
/*  384 */         checkFils(set, em, total);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static HashSet<MenuDynamique> getParentsAndFils(MenuDynamique[] tab, MenuDynamique[] total) {
/*  395 */     HashSet<MenuDynamique> set = new HashSet<>();
/*  396 */     getParents(set, tab, total);
/*  397 */     getFils(set, tab, total);
/*      */     
/*  399 */     return set;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean containsParent(ArrayList<MenuDynamique> liste, String id) {
/*  409 */     boolean ret = false;
/*  410 */     for (MenuDynamique elt : liste) {
/*  411 */       if (elt.getId_pere() != null && elt.getId_pere().equals(id)) {
/*  412 */         ret = true;
/*      */         break;
/*      */       } 
/*      */     } 
/*  416 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String renderMenuHorizontal(ArrayList<ArrayList<MenuDynamique>> arbre, String currentMenu, MenuDynamique[] tabMenu, ResourceBundle RB) {
/*  427 */     String ret = "";
/*  428 */     if (arbre == null || arbre.size() == 0)
/*  429 */       return ret; 
/*  430 */     int index = 0;
/*      */     
/*  432 */     HashSet<MenuDynamique> set = new HashSet<>();
/*  433 */     if (currentMenu != null && !currentMenu.equalsIgnoreCase("")) {
/*      */       try {
/*  435 */         MenuDynamique m = new MenuDynamique();
/*  436 */         m.setId(currentMenu);
/*  437 */         String[] attr = { "id" };
/*  438 */         String[] val = { currentMenu };
/*  439 */         ClassMAPTable[] arrayOfClassMAPTable = AdminGen.find((ClassMAPTable[])tabMenu, attr, val);
/*  440 */         MenuDynamique[] tab = new MenuDynamique[1];
/*  441 */         if (arrayOfClassMAPTable.length > 0) {
/*  442 */           tab[0] = (MenuDynamique)arrayOfClassMAPTable[0];
/*  443 */           getParents(set, tab, tabMenu);
/*      */         } 
/*  445 */       } catch (Exception exception) {}
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  450 */     ArrayList<MenuDynamique> arbreNiveau = arbre.get(0);
/*  451 */     for (MenuDynamique elt : arbreNiveau) {
/*  452 */       ret = ret + renderMenuFilsHorizontal(elt, arbre, index, currentMenu, set, RB);
/*      */     }
/*      */     
/*  455 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String renderMenu(ArrayList<ArrayList<MenuDynamique>> arbre, String currentMenu, MenuDynamique[] tabMenu, ResourceBundle RB) {
/*  466 */     String ret = "";
/*  467 */     if (arbre == null || arbre.size() == 0)
/*  468 */       return ret; 
/*  469 */     int index = 0;
/*      */     
/*  471 */     HashSet<MenuDynamique> set = new HashSet<>();
/*  472 */     if (currentMenu != null && !currentMenu.equalsIgnoreCase("")) {
/*      */       try {
/*  474 */         MenuDynamique m = new MenuDynamique();
/*  475 */         m.setId(currentMenu);
/*  476 */         String[] attr = { "id" };
/*  477 */         String[] val = { currentMenu };
/*  478 */         ClassMAPTable[] arrayOfClassMAPTable = AdminGen.find((ClassMAPTable[])tabMenu, attr, val);
/*  479 */         MenuDynamique[] tab = new MenuDynamique[1];
/*  480 */         if (arrayOfClassMAPTable.length > 0) {
/*  481 */           tab[0] = (MenuDynamique)arrayOfClassMAPTable[0];
/*  482 */           getParents(set, tab, tabMenu);
/*      */         } 
/*  484 */       } catch (Exception exception) {}
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  489 */     ArrayList<MenuDynamique> arbreNiveau = arbre.get(0);
/*  490 */     ret = ret + "<div class=\"dropdown\">";
/*  491 */     for (MenuDynamique elt : arbreNiveau) {
/*  492 */       ret = ret + renderMenuFils(elt, arbre, index, currentMenu, set, RB);
/*      */     }
/*  494 */     ret = ret + "</div>";
/*  495 */     ret = ret + "<script>\n$(document).ready(function () {\n    // 1. RETIRER data-toggle=\"offcanvas\" via JS pour Ã©viter les comportements natifs doubles\n    $('.sidebar-toggle').removeAttr('data-toggle');\n\n    // 2. Forcer la fermeture du menu par dÃ©faut UNIQUEMENT sur mobile\n    if (window.innerWidth <= 768) {\n        localStorage.setItem('menuCollapse', 'true');\n    }\n\n    // 3. Restaurer l'Ã©tat du menu au chargement\n    var savedState = localStorage.getItem('menuCollapse');\n    if (savedState === 'true') {\n        $('body').addClass('sidebar-collapse');\n        $('.treeview-menu').hide();\n    } else if (savedState === null) {\n        // PremiÃ¨re visite (sur PC) : menu OUVERT par dÃ©faut\n        localStorage.setItem('menuCollapse', 'false');\n        $('body').removeClass('sidebar-collapse');\n    }\n\n    // 4. Nettoyer les Ã©vÃ©nements et gÃ©rer le clic sur le Toggle\n    $('.sidebar-toggle').off().on('click', function(e) {\n        e.preventDefault();\n        e.stopImmediatePropagation();\n        \n        var isCollapsed = $('body').hasClass('sidebar-collapse');\n        \n        if (isCollapsed) {\n            // OUVRIR la sidebar\n            localStorage.setItem('menuCollapse', 'false');\n            $('body').removeClass('sidebar-collapse');\n        } else {\n            // FERMER la sidebar\n            localStorage.setItem('menuCollapse', 'true');\n            $('body').addClass('sidebar-collapse');\n            $('.treeview-menu').slideUp(300);\n        }\n    });\n\n    // 5. GÃ©rer le clic sur un lien dans la sidebar\n    $('.sidebar a').on('click', function() {\n        if (window.innerWidth <= 768) {\n            // Sur mobile : refermer automatiquement le menu quand on clique sur un lien\n            localStorage.setItem('menuCollapse', 'true');\n            $('body').addClass('sidebar-collapse');\n        } else {\n            // Sur PC : ouvrir le menu complet s'il Ã©tait fermÃ© (mode icÃ´nes)\n            var isCollapsed = $('body').hasClass('sidebar-collapse');\n            if (isCollapsed) {\n                localStorage.setItem('menuCollapse', 'false');\n                $('body').removeClass('sidebar-collapse');\n            }\n        }\n    });\n});\n</script>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  553 */     return ret;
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
/*      */   public static String renderMenuFils(MenuDynamique elt, ArrayList<ArrayList<MenuDynamique>> arbre, int niveau, String currentMenu, HashSet<MenuDynamique> tabMenuParent, ResourceBundle RB) {
/*  567 */     String ret = "";
/*  568 */     ArrayList<MenuDynamique> fils = new ArrayList<>();
/*  569 */     String classCurrent = "";
/*  570 */     String classeMenu = "left-menu";
/*      */     
/*  572 */     if (currentMenu != null && currentMenu.equalsIgnoreCase(elt.getId())) {
/*  573 */       classCurrent = " currentMenu ";
/*      */     }
/*      */     
/*  576 */     if (arbre.size() > niveau + 1) {
/*      */       
/*  578 */       ArrayList<MenuDynamique> arbreNiveauPlusUn = arbre.get(niveau + 1);
/*  579 */       for (MenuDynamique em : arbreNiveauPlusUn) {
/*  580 */         if (em.getId_pere() != null && em.getId_pere().equals(elt.getId())) {
/*  581 */           fils.add(em);
/*      */         }
/*      */       } 
/*  584 */       if (containsParent(arbreNiveauPlusUn, elt.getId())) {
/*  585 */         String style = "";
/*  586 */         String classUl = "";
/*  587 */         if (tabMenuParent.contains(elt)) {
/*  588 */           style = " style=\"display: block;\" ";
/*  589 */           classUl = " menu-open  ";
/*      */         } 
/*      */         
/*  592 */         String libtemp1 = elt.getLibelle();
/*  593 */         if (RB.containsKey(libtemp1)) {
/*  594 */           libtemp1 = RB.getString(libtemp1);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  601 */         String redirection = "onclick=\"window.location.href='" + getHref(elt) + "'\"";
/*      */         
/*  603 */         ret = ret + "<li><a style='display: block;padding: 8px;' href='" + getHref(elt) + "' class='" + classCurrent + " " + classeMenu + "' " + redirection + " ><i style='margin-right: 3.6px;' class='material-symbols-rounded'>" + elt.getIcone() + "</i> <span>" + libtemp1 + "</span> <i class='material-symbols-rounded pull-right'>arrow_drop_down</i></a>\n<ul class=\"treeview-menu " + classUl + "\" " + style + "  >\n";
/*      */ 
/*      */         
/*  606 */         for (MenuDynamique ee : fils) {
/*  607 */           ret = ret + renderMenuFils(ee, arbre, niveau + 1, currentMenu, tabMenuParent, RB);
/*      */         }
/*  609 */         ret = ret + "</ul></li>";
/*      */       } else {
/*  611 */         String libtemp2 = elt.getLibelle();
/*  612 */         if (RB.containsKey(libtemp2)) {
/*  613 */           libtemp2 = RB.getString(libtemp2);
/*      */         }
/*  615 */         ret = ret + "<li><a href=\"" + getHref(elt) + "\" class='" + classCurrent + "' ><i class=\"material-symbols-rounded\">" + elt.getIcone() + "</i><span>" + libtemp2 + "</span></a></li>";
/*      */       } 
/*      */     } else {
/*  618 */       String libtemp3 = elt.getLibelle();
/*  619 */       if (RB.containsKey(libtemp3)) {
/*  620 */         libtemp3 = RB.getString(libtemp3);
/*      */       }
/*  622 */       ret = ret + "<li><a href=\"" + getHref(elt) + "\" class='" + classCurrent + "'><i class=\"material-symbols-rounded\">" + elt.getIcone() + "</i><span>" + libtemp3 + "</span></a></li>";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  627 */     return ret;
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
/*      */   public static String renderMenuFilsHorizontal(MenuDynamique elt, ArrayList<ArrayList<MenuDynamique>> arbre, int niveau, String currentMenu, HashSet<MenuDynamique> tabMenuParent, ResourceBundle RB) {
/*  642 */     String ret = "";
/*  643 */     ArrayList<MenuDynamique> fils = new ArrayList<>();
/*  644 */     String classCurrent = "";
/*  645 */     String dataToggle = "";
/*  646 */     String classParent = "";
/*  647 */     if (niveau == 0) {
/*  648 */       dataToggle = " type='button' data-toggle='dropdown' ";
/*  649 */       classParent = " btn btn-menu ";
/*      */     } 
/*      */     
/*  652 */     if (currentMenu != null && currentMenu.equalsIgnoreCase(elt.getId())) {
/*  653 */       classCurrent = " currentMenu ";
/*      */     }
/*      */     
/*  656 */     if (arbre.size() > niveau + 1) {
/*      */       
/*  658 */       ArrayList<MenuDynamique> arbreNiveauPlusUn = arbre.get(niveau + 1);
/*  659 */       for (MenuDynamique em : arbreNiveauPlusUn) {
/*  660 */         if (em.getId_pere() != null && em.getId_pere().equals(elt.getId())) {
/*  661 */           fils.add(em);
/*      */         }
/*      */       } 
/*  664 */       if (containsParent(arbreNiveauPlusUn, elt.getId())) {
/*  665 */         String style = "";
/*  666 */         String classUl = "";
/*  667 */         if (tabMenuParent.contains(elt)) {
/*  668 */           style = " style=\"display: block;\" ";
/*  669 */           classUl = " menu-open  ";
/*      */         } 
/*      */         
/*  672 */         String libtemp1 = elt.getLibelle();
/*  673 */         if (RB.containsKey(libtemp1)) {
/*  674 */           libtemp1 = RB.getString(libtemp1);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  681 */         String redirection = "onclick=\"window.location.href='" + getHref(elt) + "'\"";
/*      */         
/*  683 */         ret = ret + "<li class=\"dropdown-submenu\"><a href='" + getHref(elt) + "' class='apj-menu-nouveau " + classCurrent + classParent + " dropdown-toggle' " + dataToggle + " " + redirection + " > <span>" + libtemp1 + "</span></a>\n<ul class=\"dropdown-menu " + classUl + " \" " + style + "  >\n\n";
/*      */ 
/*      */ 
/*      */         
/*  687 */         for (MenuDynamique ee : fils) {
/*  688 */           ret = ret + renderMenuFilsHorizontal(ee, arbre, niveau + 1, currentMenu, tabMenuParent, RB);
/*      */         }
/*  690 */         ret = ret + "</ul></li>";
/*      */       } else {
/*  692 */         String libtemp2 = elt.getLibelle();
/*  693 */         if (RB.containsKey(libtemp2)) {
/*  694 */           libtemp2 = RB.getString(libtemp2);
/*      */         }
/*  696 */         ret = ret + "<li tabindex=\"-1\"><a href=\"" + getHref(elt) + "\" class='" + classCurrent + classParent + "' >" + libtemp2 + "</a></li>";
/*      */       } 
/*      */     } else {
/*  699 */       String libtemp3 = elt.getLibelle();
/*  700 */       if (RB.containsKey(libtemp3)) {
/*  701 */         libtemp3 = RB.getString(libtemp3);
/*      */       }
/*  703 */       ret = ret + "<li tabindex=\"-1\"><a href=\"" + getHref(elt) + "\" class='" + classCurrent + classParent + "'>" + libtemp3 + "</a></li>";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  708 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String getHref(MenuDynamique em) {
/*  716 */     String unificateur = "?";
/*  717 */     if (em.getHref() != null && !em.getHref().isEmpty() && em.getHref().indexOf("?") >= 0) {
/*  718 */       unificateur = "&";
/*      */     }
/*  720 */     String ret = (em.getHref() != null && !em.getHref().isEmpty()) ? (em.getHref() + unificateur + "currentMenu=" + em.getId()) : "#";
/*  721 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String renderMenuEdition(ArrayList<ArrayList<MenuDynamique>> arbre) {
/*  729 */     String ret = "";
/*  730 */     if (arbre == null || arbre.isEmpty()) {
/*  731 */       return ret;
/*      */     }
/*      */     
/*  734 */     ArrayList<MenuDynamique> arbreNiveauZero = arbre.get(0);
/*  735 */     for (MenuDynamique item : arbreNiveauZero) {
/*  736 */       ret = ret + renderMenuEditionFils(item, arbre, 0);
/*      */     }
/*      */     
/*  739 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String renderMenuEditionFils(MenuDynamique elt, ArrayList<ArrayList<MenuDynamique>> arbre, int niveau) {
/*  749 */     String ret = "";
/*      */     
/*  751 */     ArrayList<MenuDynamique> fils = new ArrayList<>();
/*  752 */     if (arbre.size() > niveau + 1) {
/*  753 */       ArrayList<MenuDynamique> arbreNiveauSuivant = arbre.get(niveau + 1);
/*  754 */       for (MenuDynamique item : arbreNiveauSuivant) {
/*  755 */         if (item.getId_pere() != null && item.getId_pere().equals(elt.getId())) {
/*  756 */           fils.add(item);
/*      */         }
/*      */       } 
/*  759 */       if (!fils.isEmpty()) {
/*  760 */         ret = ret + "<li>" + elt.getLibelle() + "<ul>";
/*  761 */         for (MenuDynamique itemFils : fils) {
/*  762 */           ret = ret + renderMenuEditionFils(itemFils, arbre, niveau + 1);
/*      */         }
/*  764 */         ret = ret + "</ul></li>";
/*      */       } else {
/*      */         
/*  767 */         ret = ret + "<li>" + elt.getLibelle() + "</li>";
/*      */       } 
/*      */     } else {
/*      */       
/*  771 */       ret = ret + "<li>" + elt.getLibelle() + "</li>";
/*      */     } 
/*      */     
/*  774 */     return ret;
/*      */   }
/*      */   
/*      */   public static MenuDynamique[] orderMenuRecurs(ArrayList<MenuDynamique> dynamMen, MenuDynamique[] di, MenuDynamique[] tabMenu, boolean follow) throws Exception {
/*  778 */     MenuDynamique[] rst = null;
/*  779 */     for (int i = 0; i < di.length; i++) {
/*  780 */       if (!dynamMen.contains(di[i])) dynamMen.add(di[i]); 
/*  781 */       String[] attr = { "id_pere" };
/*  782 */       String[] val = { di[i].getId() };
/*  783 */       ClassMAPTable[] cmta = AdminGen.find((ClassMAPTable[])tabMenu, attr, val);
/*  784 */       MenuDynamique[] tmpFils = new MenuDynamique[cmta.length];
/*  785 */       for (int co = 0; co < tmpFils.length; co++) {
/*  786 */         tmpFils[co] = (MenuDynamique)cmta[co];
/*      */       }
/*  788 */       if (tmpFils.length != 0)
/*  789 */         orderMenuRecurs(dynamMen, tmpFils, tabMenu, false); 
/*      */     } 
/*  791 */     if (follow) {
/*      */       
/*  793 */       rst = new MenuDynamique[dynamMen.size()];
/*  794 */       int co = 0;
/*      */       
/*  796 */       for (MenuDynamique tmp : dynamMen) {
/*  797 */         rst[co] = tmp;
/*  798 */         co++;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  805 */       return rst;
/*      */     } 
/*  807 */     return rst;
/*      */   }
/*      */   public static ArrayList<ArrayList<MenuDynamique>> getElementMenu(HttpServletRequest request, MapUtilisateur user) {
/*  810 */     MenuDynamique[] interdit = null;
/*  811 */     MenuDynamique[] autorise = null;
/*  812 */     MenuDynamique[] tabMenu = null;
/*  813 */     ArrayList<ArrayList<MenuDynamique>> arbre = new ArrayList<>();
/*      */ 
/*      */     
/*      */     try {
/*  817 */       if (request.getServletContext().getAttribute("tabMenu") != null) {
/*  818 */         tabMenu = (MenuDynamique[])request.getServletContext().getAttribute("tabMenu");
/*      */       } else {
/*  820 */         tabMenu = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), null, null, " order by rang");
/*  821 */         request.getServletContext().setAttribute("tabMenu", tabMenu);
/*      */       } 
/*  823 */       String reketyInterdit = "select MENUDYNAMIQUE.* from MENUDYNAMIQUE inner join usermenu on usermenu.IDMENU=MENUDYNAMIQUE.ID  where interdit=1 and (refuser='*' or refuser='" + user.getRefuser() + "' OR idrole='" + user.getIdrole() + "'  ) order by MENUDYNAMIQUE.niveau,MENUDYNAMIQUE.rang asc";
/*  824 */       String reketyAutorise = "select MENUDYNAMIQUE.* from MENUDYNAMIQUE inner join usermenu on ( usermenu.IDMENU=MENUDYNAMIQUE.ID)  where (interdit=0 OR interdit is null) and (  refuser='*' or refuser='" + user.getRefuser() + "' OR idrole='" + user.getIdrole() + "'  ) order by MENUDYNAMIQUE.niveau,MENUDYNAMIQUE.rang asc";
/*      */       
/*  826 */       interdit = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), reketyInterdit);
/*  827 */       autorise = (MenuDynamique[])CGenUtil.rechercher(new MenuDynamique(), reketyAutorise);
/*      */       
/*  829 */       List<MenuDynamique> listInterdit = Arrays.asList(interdit);
/*  830 */       HashSet<MenuDynamique> listAutorise = getParentsAndFils(autorise, tabMenu);
/*      */       
/*  832 */       ArrayList<MenuDynamique> arbreNiveau = new ArrayList<>();
/*  833 */       for (MenuDynamique elt : tabMenu) {
/*  834 */         if (!listInterdit.contains(elt) && listAutorise.contains(elt)) {
/*      */ 
/*      */ 
/*      */           
/*  838 */           if (arbre.isEmpty() && elt.getNiveau() != 1) {
/*  839 */             for (int i = 0; i < elt.getNiveau(); i++) {
/*  840 */               arbre.add(new ArrayList<>());
/*      */             }
/*      */           }
/*  843 */           if (arbre.isEmpty()) {
/*  844 */             arbreNiveau.add(elt);
/*  845 */             arbre.add(arbreNiveau);
/*      */           }
/*  847 */           else if (arbre.size() >= elt.getNiveau()) {
/*  848 */             ((ArrayList<MenuDynamique>)arbre.get(elt.getNiveau() - 1)).add(elt);
/*      */           } else {
/*  850 */             arbreNiveau = new ArrayList<>();
/*  851 */             arbreNiveau.add(elt);
/*  852 */             arbre.add(arbreNiveau);
/*      */           } 
/*      */         } 
/*      */       } 
/*  856 */     } catch (Exception ex) {
/*  857 */       Logger.getLogger(MenuDynamique.class.getName()).log(Level.SEVERE, (String)null, ex);
/*  858 */       return null;
/*      */     } 
/*  860 */     return arbre;
/*      */   }
/*      */   public static String renderMenu(ArrayList<ArrayList<MenuDynamique>> arbre, String currentMenu, MenuDynamique[] tabMenu) {
/*  863 */     String ret = "";
/*  864 */     if (arbre == null || arbre.size() == 0)
/*  865 */       return ret; 
/*  866 */     int index = 0;
/*      */     
/*  868 */     HashSet<MenuDynamique> set = new HashSet<>();
/*  869 */     if (currentMenu != null && !currentMenu.equalsIgnoreCase("")) {
/*      */       try {
/*  871 */         MenuDynamique m = new MenuDynamique();
/*  872 */         m.setId(currentMenu);
/*  873 */         String[] attr = { "id" };
/*  874 */         String[] val = { currentMenu };
/*  875 */         ClassMAPTable[] arrayOfClassMAPTable = AdminGen.find((ClassMAPTable[])tabMenu, attr, val);
/*  876 */         MenuDynamique[] tab = new MenuDynamique[1];
/*  877 */         if (arrayOfClassMAPTable.length > 0) {
/*  878 */           tab[0] = (MenuDynamique)arrayOfClassMAPTable[0];
/*  879 */           getParents(set, tab, tabMenu);
/*      */         } 
/*  881 */       } catch (Exception exception) {}
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  886 */     ArrayList<MenuDynamique> arbreNiveau = arbre.get(0);
/*  887 */     for (MenuDynamique elt : arbreNiveau) {
/*  888 */       ret = ret + renderMenuFils(elt, arbre, index, currentMenu, set);
/*      */     }
/*  890 */     return ret;
/*      */   }
/*      */   public static String renderMenuFils(MenuDynamique elt, ArrayList<ArrayList<MenuDynamique>> arbre, int niveau, String currentMenu, HashSet<MenuDynamique> tabMenuParent) {
/*  893 */     String ret = "";
/*  894 */     ArrayList<MenuDynamique> fils = new ArrayList<>();
/*  895 */     String classCurrent = "";
/*  896 */     if (currentMenu != null && currentMenu.equalsIgnoreCase(elt.getId())) {
/*  897 */       classCurrent = " currentMenu ";
/*      */     }
/*      */     
/*  900 */     if (arbre.size() > niveau + 1) {
/*      */       
/*  902 */       ArrayList<MenuDynamique> arbreNiveauPlusUn = arbre.get(niveau + 1);
/*  903 */       for (MenuDynamique em : arbreNiveauPlusUn) {
/*  904 */         if (em.getId_pere() != null && em.getId_pere().equals(elt.getId())) {
/*  905 */           fils.add(em);
/*      */         }
/*      */       } 
/*  908 */       if (containsParent(arbreNiveauPlusUn, elt.getId())) {
/*  909 */         String style = "";
/*  910 */         String classUl = "";
/*  911 */         if (tabMenuParent.contains(elt)) {
/*  912 */           style = " style=\"display: block;\" ";
/*  913 */           classUl = " menu-open  ";
/*      */         } 
/*      */         
/*  916 */         ret = ret + "<li><a href='" + getHref(elt) + "' class=' " + classCurrent + "' ><i class='material-symbols-rounded'>" + elt.getIcone() + "</i> <span>" + elt.getLibelle() + "</span> <i class='material-symbols-rounded pull-right'>arrow_drop_down</i></a>\n<ul class=\"treeview-menu " + classUl + " \" " + style + "  >\n\n";
/*      */ 
/*      */ 
/*      */         
/*  920 */         for (MenuDynamique ee : fils) {
/*  921 */           ret = ret + renderMenuFils(ee, arbre, niveau + 1, currentMenu, tabMenuParent);
/*      */         }
/*  923 */         ret = ret + "</ul></li>";
/*      */       } else {
/*  925 */         ret = ret + "<li><a href=\"" + getHref(elt) + "\" class='" + classCurrent + "' ><i style=\"display: block;\" class=\"material-symbols-rounded\">" + elt.getIcone() + "</i><span>" + elt.getLibelle() + "</span></a></li>";
/*      */       } 
/*      */     } else {
/*  928 */       ret = ret + "<li><a href=\"" + getHref(elt) + "\" class='" + classCurrent + "'><i style=\"display: block;\" class=\"material-symbols-rounded\">" + elt.getIcone() + "</i><span>" + elt.getLibelle() + "</span></a></li>";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  933 */     return ret;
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
/*      */   public static String renderMenuJson(ArrayList<ArrayList<MenuDynamique>> arbre, ResourceBundle RB) {
/*  946 */     if (arbre == null || arbre.isEmpty()) {
/*  947 */       return "[]";
/*      */     }
/*      */     
/*  950 */     StringBuilder sb = new StringBuilder();
/*  951 */     sb.append("[");
/*      */     
/*  953 */     ArrayList<MenuDynamique> niveau1 = arbre.get(0);
/*  954 */     for (int i = 0; i < niveau1.size(); i++) {
/*  955 */       if (i > 0) sb.append(","); 
/*  956 */       appendMenuJson(sb, niveau1.get(i), arbre, 0, RB);
/*      */     } 
/*      */     
/*  959 */     sb.append("]");
/*  960 */     return sb.toString();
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
/*      */   private static void appendMenuJson(StringBuilder sb, MenuDynamique elt, ArrayList<ArrayList<MenuDynamique>> arbre, int niveau, ResourceBundle RB) {
/*  973 */     String libelle = elt.getLibelle();
/*  974 */     if (RB != null && RB.containsKey(libelle)) {
/*  975 */       libelle = RB.getString(libelle);
/*      */     }
/*      */     
/*  978 */     sb.append("{");
/*  979 */     sb.append("\"id\":").append(jsonString(elt.getId())).append(",");
/*  980 */     sb.append("\"libelle\":").append(jsonString(libelle)).append(",");
/*  981 */     sb.append("\"icone\":").append(jsonString(elt.getIcone())).append(",");
/*  982 */     sb.append("\"href\":").append(jsonString(getHref(elt))).append(",");
/*  983 */     sb.append("\"description\":").append(jsonString(elt.getDescription())).append(",");
/*  984 */     sb.append("\"niveau\":").append(elt.getNiveau()).append(",");
/*  985 */     sb.append("\"fils\":[");
/*      */ 
/*      */     
/*  988 */     if (arbre.size() > niveau + 1) {
/*  989 */       ArrayList<MenuDynamique> niveauSuivant = arbre.get(niveau + 1);
/*  990 */       boolean premierFils = true;
/*  991 */       for (MenuDynamique enfant : niveauSuivant) {
/*  992 */         if (enfant.getId_pere() != null && enfant
/*  993 */           .getId_pere().equals(elt.getId())) {
/*  994 */           if (!premierFils) sb.append(","); 
/*  995 */           appendMenuJson(sb, enfant, arbre, niveau + 1, RB);
/*  996 */           premierFils = false;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1001 */     sb.append("]}");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String jsonString(String value) {
/* 1009 */     if (value == null) return "null"; 
/* 1010 */     return "\"" + value
/* 1011 */       .replace("\\", "\\\\")
/* 1012 */       .replace("\"", "\\\"")
/* 1013 */       .replace("\n", "\\n")
/* 1014 */       .replace("\r", "\\r")
/* 1015 */       .replace("\t", "\\t") + "\"";
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\menu\MenuDynamique.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */