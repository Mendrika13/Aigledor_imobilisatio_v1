/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.Champ;
/*      */ import bean.ClassEtat;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ListeColonneTable;
/*      */ import configuration.CynthiaConf;
/*      */ import java.lang.reflect.Field;
/*      */ import java.util.AbstractMap;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collection;
/*      */ import java.util.HashSet;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Properties;
/*      */ import java.util.Set;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ import mg.spat.AttacherFichier;
/*      */ import service.UploadService;
/*      */ import user.UserEJB;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PageConsulte
/*      */   extends Page
/*      */ {
/*      */   private Champ[] listeChamp;
/*      */   private ClassMAPTable critere;
/*      */   private String[] libAffichage;
/*   64 */   private String cssTableau = "monographe";
/*      */   private String apres;
/*   66 */   private String apresLienPage = "";
/*      */   private String donnee;
/*      */   private String titre;
/*      */   private boolean canUploadFile = true;
/*   70 */   private String fichier_table_cible = "ATTACHER_FICHIER";
/*   71 */   private String fichier_table_procedure = "getSeq_attacher_fichier";
/*   72 */   private String nomClasseFilleADuplique = "";
/*   73 */   private String nomColonneMere = "";
/*   74 */   private String nomtable = "";
/*   75 */   String[] ordre = null;
/*   76 */   Button[] buttons = null;
/*   77 */   OngletOP[] onglets = null;
/*   78 */   String[] listeCritere = new String[0];
/*      */   
/*      */   private String dossier;
/*      */   
/*      */   private String pageSaisie;
/*      */   
/*      */   private String pagePdf;
/*      */   
/*      */   private String pdfApercu;
/*      */   
/*      */   private String pdfName;
/*      */   private LinkedHashMap<String, String[]> rubrique;
/*      */   
/*      */   public String getPagePdf() {
/*   92 */     return this.pagePdf;
/*      */   }
/*      */   
/*      */   public void setPagePdf(String pagePdf) {
/*   96 */     this.pagePdf = pagePdf;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPdfApercu() {
/*  103 */     return this.pdfApercu;
/*      */   }
/*      */   
/*      */   public void setPdfApercu(String pdfApercu) {
/*  107 */     this.pdfApercu = pdfApercu;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPdfName() {
/*  114 */     return this.pdfName;
/*      */   }
/*      */   
/*      */   public void setPdfName(String pdfName) {
/*  118 */     this.pdfName = pdfName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getPageSaisie() {
/*  128 */     return this.pageSaisie;
/*      */   }
/*      */   
/*      */   public void setPageSaisie(String pageSaisie) {
/*  132 */     this.pageSaisie = pageSaisie;
/*      */   }
/*      */   
/*      */   public String getDossier() {
/*  136 */     return this.dossier;
/*      */   }
/*      */   
/*      */   public void setDossier(String dossier) {
/*  140 */     if (dossier != null) {
/*  141 */       dossier = dossier.toUpperCase();
/*      */     }
/*  143 */     this.dossier = dossier;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LinkedHashMap<String, String[]> getRubrique() {
/*  149 */     return this.rubrique;
/*      */   }
/*      */   
/*      */   public void setRubrique(LinkedHashMap<String, String[]> rubrique) {
/*  153 */     this.rubrique = rubrique;
/*      */   }
/*      */   
/*      */   public String[] getListeCritere() {
/*  157 */     return this.listeCritere;
/*      */   }
/*      */   
/*      */   public void setListeCritere(String[] listeCritere) throws Exception {
/*  161 */     this.listeCritere = listeCritere;
/*  162 */     this.formu = new Formulaire();
/*  163 */     this.formu.setObjet(getCritere());
/*  164 */     this.formu.makeChampFormu(listeCritere, new String[0], 4);
/*  165 */     if (getReq().getParameter(listeCritere[0]) != null) {
/*      */       
/*  167 */       makeCriterePlus();
/*  168 */       getData();
/*  169 */       makeChamp();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setButtons(Button[] buttons) {
/*  174 */     if (buttons != null && buttons.length > 0) {
/*  175 */       List<Button> buttonList = new ArrayList<>(Arrays.asList(buttons));
/*  176 */       buttonList.add(new Button(getLien() + "?but=pageupload.jsp", "&id=" + getBase().getTuppleID() + "&dossier=" + getBase().getClass().getSimpleName() + "&nomtable=ATTACHER_FICHIER&procedure=GETSEQ_ATTACHER_FICHIER&bute=" + getReq().getQueryString().split("&")[0].split("=")[1] + "&nomprj=" + getBase().getClass().getSimpleName(), "Attacher Fichier", "btn btn-info", null, null));
/*  177 */       this.buttons = buttonList.<Button>toArray(new Button[0]);
/*      */     } else {
/*  179 */       this.buttons = buttons;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setButtons(List<Button> buttons) {
/*  184 */     if (buttons != null && !buttons.isEmpty()) {
/*  185 */       buttons.add(new Button(getLien() + "?but=pageupload.jsp", "&id=" + getBase().getTuppleID() + "&dossier=" + getBase().getClass().getSimpleName() + "&nomtable=ATTACHER_FICHIER&procedure=GETSEQ_ATTACHER_FICHIER&bute=" + getReq().getQueryString().split("&")[0].split("=")[1] + "&nomprj=" + getBase().getClass().getSimpleName(), "Attacher Fichier", "btn btn-info", null, null));
/*  186 */       this.buttons = buttons.<Button>toArray(new Button[0]);
/*      */     } else {
/*  188 */       this.buttons = buttons.<Button>toArray(new Button[0]);
/*      */     } 
/*      */   }
/*      */   
/*      */   public Button[] getButtons() {
/*  193 */     return this.buttons;
/*      */   }
/*      */   
/*      */   public void setOnglets(OngletOP[] onglets) {
/*  197 */     this.onglets = onglets;
/*  198 */     if (onglets != null && onglets.length > 0) {
/*  199 */       for (int i = 0; i < onglets.length; i++) {
/*  200 */         onglets[i].setOnePage(isOnePage());
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public void setOnglets(List<OngletOP> onglets) {
/*  206 */     setOnglets(onglets.<OngletOP>toArray(new OngletOP[0]));
/*      */   }
/*      */   
/*      */   public OngletOP[] getOnglets() {
/*  210 */     return this.onglets;
/*      */   }
/*      */   
/*      */   public String[] getOrdre() {
/*  214 */     return this.ordre;
/*      */   }
/*      */   
/*      */   public Button getButton(String nom) {
/*  218 */     for (int i = 0; i < this.buttons.length; i++) {
/*  219 */       if (this.buttons[i].getNom() != null && this.buttons[i].getNom().compareToIgnoreCase(nom) == 0) {
/*  220 */         return this.buttons[i];
/*      */       }
/*      */     } 
/*  223 */     return null;
/*      */   }
/*      */   
/*      */   public String getOngletsHtml() {
/*  227 */     String retour = "";
/*  228 */     if (this.onglets != null && this.onglets.length > 0) {
/*  229 */       for (int i = 0; i < this.onglets.length; i++) {
/*  230 */         retour = retour + this.onglets[i].getHtml();
/*      */       }
/*      */     }
/*  233 */     return retour;
/*      */   }
/*      */   
/*      */   public String getButtonsHtml() {
/*  237 */     String retour = "";
/*  238 */     if (this.buttons != null && this.buttons.length > 0) {
/*  239 */       for (int i = 0; i < this.buttons.length; i++) {
/*  240 */         retour = retour + this.buttons[i].getHtml();
/*      */       }
/*      */     }
/*  243 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String escapeHtmlAttribute(String value) {
/*  250 */     if (value == null) {
/*  251 */       return "";
/*      */     }
/*  253 */     return value.replace("&", "&amp;")
/*  254 */       .replace("\"", "&quot;")
/*  255 */       .replace("'", "&#39;")
/*  256 */       .replace("<", "&lt;")
/*  257 */       .replace(">", "&gt;");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getFicheActionsCss() {
/*  264 */     StringBuilder css = new StringBuilder();
/*  265 */     css.append("<style>\n");
/*  266 */     css.append(".apj-fiche-actions-pending > .box-footer {\n");
/*  267 */     css.append("    visibility: hidden !important;\n");
/*  268 */     css.append("}\n");
/*  269 */     css.append(".apj-fiche-generic-actions {\n");
/*  270 */     css.append("    display: flex;\n");
/*  271 */     css.append("    flex-wrap: wrap;\n");
/*  272 */     css.append("    align-items: center;\n");
/*  273 */     css.append("    justify-content: flex-end;\n");
/*  274 */     css.append("    gap: 8px;\n");
/*  275 */     css.append("    margin: 0 0 20px 0;\n");
/*  276 */     css.append("}\n");
/*  277 */     css.append(".apj-fiche-generic-actions .btn i {\n");
/*  278 */     css.append("    font-size: 20px;\n");
/*  279 */     css.append("}\n");
/*  280 */     css.append(".apj-fiche-generic-actions .btn:hover {\n");
/*  281 */     css.append("    background-color: var(--Onyx-035);\n");
/*  282 */     css.append("}\n");
/*  283 */     css.append(".apj-fiche-more {\n");
/*  284 */     css.append("    display: inline-block;\n");
/*  285 */     css.append("    position: relative;\n");
/*  286 */     css.append("}\n");
/*  287 */     css.append(".dropup.apj-fiche-more.pull-right {\n");
/*  288 */     css.append("    margin-top: 0;\n");
/*  289 */     css.append("    margin-right: 8px;\n");
/*  290 */     css.append("    margin-left: 0;\n");
/*  291 */     css.append("}\n");
/*  292 */     css.append(".apj-fiche-more .dropdown-menu {\n");
/*  293 */     css.append("    left: 0;\n");
/*  294 */     css.append("    right: auto;\n");
/*  295 */     css.append("    min-width: 220px;\n");
/*  296 */     css.append("    padding: 4px 0;\n");
/*  297 */     css.append("}\n");
/*  298 */     css.append(".apj-fiche-more.open > .dropdown-menu {\n");
/*  299 */     css.append("    display: block;\n");
/*  300 */     css.append("}\n");
/*  301 */     css.append(".apj-fiche-more .dropdown-menu > li > a,\n");
/*  302 */     css.append(".apj-fiche-more .dropdown-menu > li > button,\n");
/*  303 */     css.append(".apj-fiche-more .dropdown-menu > li > form {\n");
/*  304 */     css.append("    display: block;\n");
/*  305 */     css.append("    width: 100%;\n");
/*  306 */     css.append("    margin: 0 !important;\n");
/*  307 */     css.append("    float: none !important;\n");
/*  308 */     css.append("    text-align: left;\n");
/*  309 */     css.append("}\n");
/*  310 */     css.append(".apj-fiche-more .dropdown-menu .btn {\n");
/*  311 */     css.append("    display: block;\n");
/*  312 */     css.append("    width: 100%;\n");
/*  313 */     css.append("    margin: 0 !important;\n");
/*  314 */     css.append("    padding: 8px 16px;\n");
/*  315 */     css.append("    border: 0;\n");
/*  316 */     css.append("    float: none !important;\n");
/*  317 */     css.append("    background: transparent;\n");
/*  318 */     css.append("    text-align: left;\n");
/*  319 */     css.append("    color: var(--Text-primary, #333);\n");
/*  320 */     css.append("}\n");
/*  321 */     css.append(".apj-fiche-more .dropdown-menu .btn:hover {\n");
/*  322 */     css.append("    background: var(--Onyx-025, #f5f5f5);\n");
/*  323 */     css.append("}\n");
/*  324 */     css.append(".apj-fiche-more .dropdown-menu .btn-danger {\n");
/*  325 */     css.append("    color: var(--Error-base, #E22424);\n");
/*  326 */     css.append("}\n");
/*  327 */     css.append(".apj-fiche-more .dropdown-menu .divider {\n");
/*  328 */     css.append("    margin: 4px 0;\n");
/*  329 */     css.append("}\n");
/*  330 */     css.append("</style>\n");
/*  331 */     return css.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private String getFicheActionsJs() {
/*  338 */     StringBuilder js = new StringBuilder();
/*  339 */     js.append("<script>\n");
/*  340 */     js.append("(function (window, document) {\n");
/*  341 */     js.append("    'use strict';\n\n");
/*  342 */     js.append("    function boot() {\n");
/*  343 */     js.append("        if (window.ApjFicheActions) {\n");
/*  344 */     js.append("            window.ApjFicheActions.initAll();\n");
/*  345 */     js.append("            return;\n");
/*  346 */     js.append("        }\n\n");
/*  347 */     js.append("        var api = {};\n");
/*  348 */     js.append("        var scheduled = false;\n\n");
/*      */     
/*  350 */     js.append("        function textOf(node) {\n");
/*  351 */     js.append("            if (!node) { return ''; }\n");
/*  352 */     js.append("            var clone = node.cloneNode(true);\n");
/*  353 */     js.append("            var icons = clone.querySelectorAll ? clone.querySelectorAll('i, svg, .material-symbols-rounded, .glyphicon, .fa') : [];\n");
/*  354 */     js.append("            for (var i = 0; i < icons.length; i++) {\n");
/*  355 */     js.append("                if (icons[i].parentNode) { icons[i].parentNode.removeChild(icons[i]); }\n");
/*  356 */     js.append("            }\n");
/*  357 */     js.append("            return (clone.textContent || '').replace(/\\s+/g, ' ').trim().toLowerCase();\n");
/*  358 */     js.append("        }\n\n");
/*      */     
/*  360 */     js.append("        function isGenericLabel(label) {\n");
/*  361 */     js.append("            return label === 'modifier' || label === 'dupliquer' || label === 'nouveau' ||\n");
/*  362 */     js.append("                label === 'imprimer' || label === 'imprimer en pdf' ||\n");
/*  363 */     js.append("                label === 'attacher fichier' || label === 'attacher un fichier';\n");
/*  364 */     js.append("        }\n\n");
/*      */     
/*  366 */     js.append("        function actionButton(root) {\n");
/*  367 */     js.append("            if (!root) { return null; }\n");
/*  368 */     js.append("            if (root.classList && root.classList.contains('btn')) { return root; }\n");
/*  369 */     js.append("            return root.querySelector ? root.querySelector('.btn') : null;\n");
/*  370 */     js.append("        }\n\n");
/*      */     
/*  372 */     js.append("        function addQuery(url, key, value) {\n");
/*  373 */     js.append("            if (!url) { return ''; }\n");
/*  374 */     js.append("            return url + (url.indexOf('?') >= 0 ? '&' : '?') + key + '=' + encodeURIComponent(value == null ? '' : value);\n");
/*  375 */     js.append("        }\n\n");
/*      */     
/*  377 */     js.append("        function saisieUrl(marker, configuredPage) {\n");
/*  378 */     js.append("            var page = configuredPage || '';\n");
/*  379 */     js.append("            if (!page) { return ''; }\n");
/*  380 */     js.append("            if (/^https?:\\/\\//i.test(page) || page.charAt(0) === '/' || page.indexOf('?but=') >= 0 || page.indexOf('module.jsp?') >= 0) {\n");
/*  381 */     js.append("                return page;\n");
/*  382 */     js.append("            }\n");
/*  383 */     js.append("            var moduleUrl = marker.getAttribute('data-module-url') || 'module.jsp';\n");
/*  384 */     js.append("            var query = '';\n");
/*  385 */     js.append("            var queryIndex = page.indexOf('?');\n");
/*  386 */     js.append("            if (queryIndex >= 0) {\n");
/*  387 */     js.append("                query = page.substring(queryIndex + 1);\n");
/*  388 */     js.append("                page = page.substring(0, queryIndex);\n");
/*  389 */     js.append("            }\n");
/*  390 */     js.append("            var result = moduleUrl + (moduleUrl.indexOf('?') >= 0 ? '&' : '?') + 'but=' + page;\n");
/*  391 */     js.append("            return query ? result + '&' + query : result;\n");
/*  392 */     js.append("        }\n\n");
/*      */     
/*  394 */     js.append("        function hrefOf(action) {\n");
/*  395 */     js.append("            return action && action.button ? action.button.getAttribute('href') || '' : '';\n");
/*  396 */     js.append("        }\n\n");
/*      */     
/*  398 */     js.append("        function deriveSaisieUrl(href, mode, id) {\n");
/*  399 */     js.append("            if (!href) { return ''; }\n");
/*  400 */     js.append("            try {\n");
/*  401 */     js.append("                var url = new window.URL(href, document.baseURI);\n");
/*  402 */     js.append("                if (mode === 'nouveau') {\n");
/*  403 */     js.append("                    url.searchParams.delete('id');\n");
/*  404 */     js.append("                    url.searchParams.delete('acte');\n");
/*  405 */     js.append("                } else {\n");
/*  406 */     js.append("                    url.searchParams.set('id', id || '');\n");
/*  407 */     js.append("                    url.searchParams.set('acte', mode);\n");
/*  408 */     js.append("                }\n");
/*  409 */     js.append("                return url.href;\n");
/*  410 */     js.append("            } catch (error) {\n");
/*  411 */     js.append("                return '';\n");
/*  412 */     js.append("            }\n");
/*  413 */     js.append("        }\n\n");
/*      */     
/*  415 */     js.append("        function makeLink(label, href, icon) {\n");
/*  416 */     js.append("            var link = document.createElement('a');\n");
/*  417 */     js.append("            link.className = 'btn btn-tertiary pull-right';\n");
/*  418 */     js.append("            link.href = href;\n");
/*  419 */     js.append("            link.innerHTML = '<i class=\"material-symbols-rounded\">' + icon + '</i><span>' + label + '</span>';\n");
/*  420 */     js.append("            return link;\n");
/*  421 */     js.append("        }\n\n");
/*      */     
/*  423 */     js.append("        function decorateExisting(action, label, icon) {\n");
/*  424 */     js.append("            if (!action || !action.button) { return null; }\n");
/*  425 */     js.append("            action.button.classList.remove('btn-primary', 'btn-secondary', 'btn-danger', 'btn-default', 'btn-info', 'btn-success', 'btn-warning');\n");
/*  426 */     js.append("            action.button.classList.remove('pull-left', 'pull-right');\n");
/*  427 */     js.append("            if (action.root !== action.button && action.root.classList) { action.root.classList.remove('pull-left', 'pull-right'); }\n");
/*  428 */     js.append("            action.button.classList.add('btn-tertiary', 'pull-right');\n");
/*  429 */     js.append("            action.button.innerHTML = '<i class=\"material-symbols-rounded\">' + icon + '</i><span>' + label + '</span>';\n");
/*  430 */     js.append("            return action.root;\n");
/*  431 */     js.append("        }\n\n");
/*      */     
/*  433 */     js.append("        function makePdfButton(downloadUrl, previewUrl, name) {\n");
/*  434 */     js.append("            var button = document.createElement('button');\n");
/*  435 */     js.append("            button.type = 'button';\n");
/*  436 */     js.append("            button.className = 'btn btn-tertiary pull-right';\n");
/*  437 */     js.append("            button.setAttribute('data-url', previewUrl);\n");
/*  438 */     js.append("            button.setAttribute('data-dl', downloadUrl);\n");
/*  439 */     js.append("            button.setAttribute('data-kind', 'pdf');\n");
/*  440 */     js.append("            button.setAttribute('data-name', name || 'PDF');\n");
/*  441 */     js.append("            button.innerHTML = '<i class=\"material-symbols-rounded\">print</i><span>Imprimer</span>';\n");
/*  442 */     js.append("            button.addEventListener('click', function () {\n");
/*  443 */     js.append("                if (typeof window.openPreview === 'function') {\n");
/*  444 */     js.append("                    window.openPreview(button.dataset.url, button.dataset.kind, button.dataset.name, button.dataset.dl);\n");
/*  445 */     js.append("                } else {\n");
/*  446 */     js.append("                    window.open(button.dataset.url, '_blank');\n");
/*  447 */     js.append("                }\n");
/*  448 */     js.append("            });\n");
/*  449 */     js.append("            return button;\n");
/*  450 */     js.append("        }\n\n");
/*      */     
/*  452 */     js.append("        function findTitle(root) {\n");
/*  453 */     js.append("            if (!root) { return null; }\n");
/*  454 */     js.append("            var children = root.children;\n");
/*  455 */     js.append("            for (var i = 0; i < children.length; i++) {\n");
/*  456 */     js.append("                if (children[i].classList && children[i].classList.contains('box-title')) { return children[i]; }\n");
/*  457 */     js.append("            }\n");
/*  458 */     js.append("            return root.querySelector('.box-title');\n");
/*  459 */     js.append("        }\n\n");
/*      */     
/*  461 */     js.append("        function directFooter(body) {\n");
/*  462 */     js.append("            if (!body) { return null; }\n");
/*  463 */     js.append("            for (var i = 0; i < body.children.length; i++) {\n");
/*  464 */     js.append("                if (body.children[i].classList && body.children[i].classList.contains('box-footer')) { return body.children[i]; }\n");
/*  465 */     js.append("            }\n");
/*  466 */     js.append("            return body.querySelector('.box-footer');\n");
/*  467 */     js.append("        }\n\n");
/*      */     
/*  469 */     js.append("        function normalizeType(button) {\n");
/*  470 */     js.append("            var supported = ['btn-danger', 'btn-primary', 'btn-secondary', 'btn-tertiary'];\n");
/*  471 */     js.append("            for (var i = 0; i < supported.length; i++) {\n");
/*  472 */     js.append("                if (button.classList.contains(supported[i])) { return supported[i]; }\n");
/*  473 */     js.append("            }\n");
/*  474 */     js.append("            var legacy = ['btn-default', 'btn-info', 'btn-success', 'btn-warning'];\n");
/*  475 */     js.append("            for (var j = 0; j < legacy.length; j++) { button.classList.remove(legacy[j]); }\n");
/*  476 */     js.append("            button.classList.add('btn-secondary');\n");
/*  477 */     js.append("            return 'btn-secondary';\n");
/*  478 */     js.append("        }\n\n");
/*      */     
/*  480 */     js.append("        function collectFooter(footer) {\n");
/*  481 */     js.append("            var result = [];\n");
/*  482 */     js.append("            var group = 0;\n");
/*  483 */     js.append("            var primarySeen = false;\n");
/*  484 */     js.append("            var children = Array.prototype.slice.call(footer.children);\n");
/*  485 */     js.append("            for (var i = 0; i < children.length; i++) {\n");
/*  486 */     js.append("                var root = children[i];\n");
/*  487 */     js.append("                if (root.classList && root.classList.contains('separator')) { group++; continue; }\n");
/*  488 */     js.append("                var button = actionButton(root);\n");
/*  489 */     js.append("                if (!button) { continue; }\n");
/*  490 */     js.append("                var type = normalizeType(button);\n");
/*  491 */     js.append("                if (type === 'btn-primary') {\n");
/*  492 */     js.append("                    if (primarySeen) { button.classList.remove('btn-primary'); button.classList.add('btn-secondary'); type = 'btn-secondary'; }\n");
/*  493 */     js.append("                    else { primarySeen = true; }\n");
/*  494 */     js.append("                }\n");
/*  495 */     js.append("                result.push({ root: root, button: button, label: textOf(button), type: type, group: group, index: i });\n");
/*  496 */     js.append("            }\n");
/*  497 */     js.append("            return result;\n");
/*  498 */     js.append("        }\n\n");
/*      */     
/*  500 */     js.append("        function priority(action) {\n");
/*  501 */     js.append("            if (action.type === 'btn-primary') { return 0; }\n");
/*  502 */     js.append("            if (action.type === 'btn-secondary') { return 1; }\n");
/*  503 */     js.append("            if (action.type === 'btn-tertiary') { return 2; }\n");
/*  504 */     js.append("            return 3;\n");
/*  505 */     js.append("        }\n\n");
/*  506 */     js.append("        function sortActions(actions) {\n");
/*  507 */     js.append("            return actions.sort(function (a, b) {\n");
/*  508 */     js.append("                var difference = priority(a) - priority(b);\n");
/*  509 */     js.append("                return difference === 0 ? a.index - b.index : difference;\n");
/*  510 */     js.append("            });\n");
/*  511 */     js.append("        }\n\n");
/*      */     
/*  513 */     js.append("        function removeRoot(action) {\n");
/*  514 */     js.append("            if (action && action.root && action.root.parentNode) { action.root.parentNode.removeChild(action.root); }\n");
/*  515 */     js.append("        }\n\n");
/*      */     
/*  517 */     js.append("        function menuItem(menu, action, lastGroup) {\n");
/*  518 */     js.append("            if (lastGroup.value !== null && action.group !== lastGroup.value) {\n");
/*  519 */     js.append("                var divider = document.createElement('li');\n");
/*  520 */     js.append("                divider.className = 'divider';\n");
/*  521 */     js.append("                divider.setAttribute('role', 'separator');\n");
/*  522 */     js.append("                menu.appendChild(divider);\n");
/*  523 */     js.append("            }\n");
/*  524 */     js.append("            var item = document.createElement('li');\n");
/*  525 */     js.append("            item.appendChild(action.root);\n");
/*  526 */     js.append("            menu.appendChild(item);\n");
/*  527 */     js.append("            lastGroup.value = action.group;\n");
/*  528 */     js.append("        }\n\n");
/*      */     
/*  530 */     js.append("        function closeDropdowns(except) {\n");
/*  531 */     js.append("            var opened = document.querySelectorAll('.apj-fiche-more.open');\n");
/*  532 */     js.append("            for (var i = 0; i < opened.length; i++) {\n");
/*  533 */     js.append("                if (opened[i] === except) { continue; }\n");
/*  534 */     js.append("                opened[i].classList.remove('open');\n");
/*  535 */     js.append("                var button = opened[i].querySelector('.dropdown-toggle');\n");
/*  536 */     js.append("                if (button) { button.setAttribute('aria-expanded', 'false'); }\n");
/*  537 */     js.append("            }\n");
/*  538 */     js.append("        }\n\n");
/*      */     
/*  540 */     js.append("        function makeDropdown(actions) {\n");
/*  541 */     js.append("            var wrapper = document.createElement('div');\n");
/*  542 */     js.append("            wrapper.className = 'dropup apj-fiche-more pull-right';\n");
/*  543 */     js.append("            var toggle = document.createElement('button');\n");
/*  544 */     js.append("            toggle.type = 'button';\n");
/*  545 */     js.append("            toggle.className = 'btn btn-secondary dropdown-toggle';\n");
/*  546 */     js.append("            toggle.setAttribute('aria-haspopup', 'true');\n");
/*  547 */     js.append("            toggle.setAttribute('aria-expanded', 'false');\n");
/*  548 */     js.append("            toggle.setAttribute('aria-label', 'Autres actions');\n");
/*  549 */     js.append("            toggle.innerHTML = '<span>Autres actions</span><i class=\"material-symbols-rounded\">more_horiz</i>';\n");
/*  550 */     js.append("            var menu = document.createElement('ul');\n");
/*  551 */     js.append("            menu.className = 'dropdown-menu dropdown-menu-right';\n");
/*  552 */     js.append("            var lastGroup = { value: null };\n");
/*  553 */     js.append("            for (var i = 0; i < actions.length; i++) { menuItem(menu, actions[i], lastGroup); }\n");
/*  554 */     js.append("            toggle.addEventListener('click', function (event) {\n");
/*  555 */     js.append("                event.preventDefault();\n");
/*  556 */     js.append("                event.stopPropagation();\n");
/*  557 */     js.append("                var opening = !wrapper.classList.contains('open');\n");
/*  558 */     js.append("                closeDropdowns(wrapper);\n");
/*  559 */     js.append("                wrapper.classList.toggle('open', opening);\n");
/*  560 */     js.append("                toggle.setAttribute('aria-expanded', opening ? 'true' : 'false');\n");
/*  561 */     js.append("            });\n");
/*  562 */     js.append("            wrapper.appendChild(toggle);\n");
/*  563 */     js.append("            wrapper.appendChild(menu);\n");
/*  564 */     js.append("            return wrapper;\n");
/*  565 */     js.append("        }\n\n");
/*      */     
/*  567 */     js.append("        function appendPrintAction(bar, marker, generic) {\n");
/*  568 */     js.append("            var existing = generic.imprimer || generic['imprimer en pdf'];\n");
/*  569 */     js.append("            var explicitlyConfigured = marker.hasAttribute('data-page-pdf') || marker.hasAttribute('data-pdf-apercu');\n");
/*  570 */     js.append("            if (!explicitlyConfigured) {\n");
/*  571 */     js.append("                var existingRoot = decorateExisting(existing, 'Imprimer', 'print');\n");
/*  572 */     js.append("                if (existingRoot) { bar.appendChild(existingRoot); }\n");
/*  573 */     js.append("                return;\n");
/*  574 */     js.append("            }\n");
/*  575 */     js.append("            removeRoot(existing);\n");
/*  576 */     js.append("            var downloadUrl = marker.getAttribute('data-page-pdf') || '';\n");
/*  577 */     js.append("            var previewUrl = marker.getAttribute('data-pdf-apercu') || '';\n");
/*  578 */     js.append("            if (downloadUrl && previewUrl) {\n");
/*  579 */     js.append("                bar.appendChild(makePdfButton(downloadUrl, previewUrl, marker.getAttribute('data-pdf-name') || 'PDF'));\n");
/*  580 */     js.append("            }\n");
/*  581 */     js.append("        }\n\n");
/*      */     
/*  583 */     js.append("        function appendUploadAction(bar, generic) {\n");
/*  584 */     js.append("            var upload = generic['attacher fichier'] || generic['attacher un fichier'];\n");
/*  585 */     js.append("            var root = decorateExisting(upload, 'Attacher un fichier', 'attach_file');\n");
/*  586 */     js.append("            if (root) { bar.appendChild(root); }\n");
/*  587 */     js.append("        }\n\n");
/*      */     
/*  589 */     js.append("        function appendSaisieActions(bar, marker, generic, id) {\n");
/*  590 */     js.append("            var modifier = generic.modifier;\n");
/*  591 */     js.append("            var duplicate = generic.dupliquer;\n");
/*  592 */     js.append("            var nouveau = generic.nouveau;\n");
/*  593 */     js.append("            if (marker.hasAttribute('data-page-saisie')) {\n");
/*  594 */     js.append("                removeRoot(modifier); removeRoot(duplicate); removeRoot(nouveau);\n");
/*  595 */     js.append("                var configuredPage = marker.getAttribute('data-page-saisie') || '';\n");
/*  596 */     js.append("                var base = saisieUrl(marker, configuredPage);\n");
/*  597 */     js.append("                if (!base) { return; }\n");
/*  598 */     js.append("                bar.appendChild(makeLink('Dupliquer', addQuery(addQuery(base, 'id', id), 'acte', 'dupliquer'), 'content_copy'));\n");
/*  599 */     js.append("                bar.appendChild(makeLink('Modifier', addQuery(addQuery(base, 'id', id), 'acte', 'update'), 'edit'));\n");
/*  600 */     js.append("                bar.appendChild(makeLink('Nouveau', base, 'add'));\n");
/*  601 */     js.append("                return;\n");
/*  602 */     js.append("            }\n");
/*  603 */     js.append("            var modifierHref = hrefOf(modifier);\n");
/*  604 */     js.append("            var duplicateRoot = decorateExisting(duplicate, 'Dupliquer', 'content_copy');\n");
/*  605 */     js.append("            if (duplicateRoot) { bar.appendChild(duplicateRoot); }\n");
/*  606 */     js.append("            else {\n");
/*  607 */     js.append("                var duplicateHref = deriveSaisieUrl(modifierHref, 'dupliquer', id);\n");
/*  608 */     js.append("                if (duplicateHref) { bar.appendChild(makeLink('Dupliquer', duplicateHref, 'content_copy')); }\n");
/*  609 */     js.append("            }\n");
/*  610 */     js.append("            var modifierRoot = decorateExisting(modifier, 'Modifier', 'edit');\n");
/*  611 */     js.append("            if (modifierRoot) { bar.appendChild(modifierRoot); }\n");
/*  612 */     js.append("            var nouveauRoot = decorateExisting(nouveau, 'Nouveau', 'add');\n");
/*  613 */     js.append("            if (nouveauRoot) { bar.appendChild(nouveauRoot); }\n");
/*  614 */     js.append("            else {\n");
/*  615 */     js.append("                var nouveauHref = deriveSaisieUrl(modifierHref, 'nouveau', id);\n");
/*  616 */     js.append("                if (nouveauHref) { bar.appendChild(makeLink('Nouveau', nouveauHref, 'add')); }\n");
/*  617 */     js.append("            }\n");
/*  618 */     js.append("        }\n\n");
/*      */     
/*  620 */     js.append("        function insertGenericBar(body, title, bar) {\n");
/*  621 */     js.append("            if (!bar.children.length) { return; }\n");
/*  622 */     js.append("            if (title) { title.parentNode.insertBefore(bar, title.nextSibling); return; }\n");
/*  623 */     js.append("            var fiche = body.closest ? body.closest('.box-fiche') : null;\n");
/*  624 */     js.append("            if (fiche && fiche.parentNode) { fiche.parentNode.insertBefore(bar, fiche); }\n");
/*  625 */     js.append("            else { body.insertBefore(bar, body.firstChild); }\n");
/*  626 */     js.append("        }\n\n");
/*      */     
/*  628 */     js.append("        function process(marker) {\n");
/*  629 */     js.append("            if (!marker || marker.getAttribute('data-apj-actions-ready') === 'true') { return; }\n");
/*  630 */     js.append("            var body = marker.closest ? marker.closest('.box-body') : null;\n");
/*  631 */     js.append("            var footer = directFooter(body);\n");
/*  632 */     js.append("            if (!body || !footer) { return; }\n");
/*  633 */     js.append("            marker.setAttribute('data-apj-actions-ready', 'true');\n");
/*  634 */     js.append("            var pageRoot = marker.closest ? marker.closest('.content-wrapper') : null;\n");
/*  635 */     js.append("            var title = findTitle(pageRoot);\n");
/*  636 */     js.append("            var actions = collectFooter(footer);\n");
/*  637 */     js.append("            var generic = {};\n");
/*  638 */     js.append("            var specifics = [];\n");
/*  639 */     js.append("            for (var i = 0; i < actions.length; i++) {\n");
/*  640 */     js.append("                var action = actions[i];\n");
/*  641 */     js.append("                if (isGenericLabel(action.label)) {\n");
/*  642 */     js.append("                    if (!generic[action.label]) { generic[action.label] = action; }\n");
/*  643 */     js.append("                    else { removeRoot(action); }\n");
/*  644 */     js.append("                } else { specifics.push(action); }\n");
/*  645 */     js.append("            }\n");
/*  646 */     js.append("            var bar = document.createElement('div');\n");
/*  647 */     js.append("            bar.className = 'apj-fiche-generic-actions';\n");
/*  648 */     js.append("            var id = marker.getAttribute('data-object-id') || '';\n");
/*  649 */     js.append("            appendPrintAction(bar, marker, generic);\n");
/*  650 */     js.append("            appendUploadAction(bar, generic);\n");
/*  651 */     js.append("            appendSaisieActions(bar, marker, generic, id);\n");
/*  652 */     js.append("            insertGenericBar(body, title, bar);\n\n");
/*  653 */     js.append("            var candidates = [];\n");
/*  654 */     js.append("            for (var s = 0; s < specifics.length; s++) {\n");
/*  655 */     js.append("                var specific = specifics[s];\n");
/*  656 */     js.append("                var isPullLeft = specific.root.classList.contains('pull-left') || specific.button.classList.contains('pull-left');\n");
/*  657 */     js.append("                if (specific.label !== 'supprimer' && !isPullLeft) { candidates.push(specific); }\n");
/*  658 */     js.append("            }\n");
/*  659 */     js.append("            sortActions(candidates);\n");
/*  660 */     js.append("            var visibleCount = 0;\n");
/*  661 */     js.append("            var overflow = [];\n");
/*  662 */     js.append("            for (var c = 0; c < candidates.length; c++) {\n");
/*  663 */     js.append("                if (candidates[c].type !== 'btn-danger' && visibleCount < 3) { visibleCount++; }\n");
/*  664 */     js.append("                else { overflow.push(candidates[c]); }\n");
/*  665 */     js.append("            }\n");
/*  666 */     js.append("            if (overflow.length >= 2) {\n");
/*  667 */     js.append("                sortActions(overflow);\n");
/*  668 */     js.append("                footer.appendChild(makeDropdown(overflow));\n");
/*  669 */     js.append("            }\n");
/*  670 */     js.append("            body.classList.remove('apj-fiche-actions-pending');\n");
/*  671 */     js.append("        }\n\n");
/*      */     
/*  673 */     js.append("        api.markPending = function () {\n");
/*  674 */     js.append("            var markers = document.querySelectorAll('.apj-fiche-actions-config:not([data-apj-actions-ready=\"true\"])');\n");
/*  675 */     js.append("            for (var i = 0; i < markers.length; i++) {\n");
/*  676 */     js.append("                var body = markers[i].closest ? markers[i].closest('.box-body') : null;\n");
/*  677 */     js.append("                if (body) { body.classList.add('apj-fiche-actions-pending'); }\n");
/*  678 */     js.append("            }\n");
/*  679 */     js.append("        };\n\n");
/*  680 */     js.append("        api.initAll = function () {\n");
/*  681 */     js.append("            api.markPending();\n");
/*  682 */     js.append("            var markers = document.querySelectorAll('.apj-fiche-actions-config:not([data-apj-actions-ready=\"true\"])');\n");
/*  683 */     js.append("            for (var i = 0; i < markers.length; i++) { process(markers[i]); }\n");
/*  684 */     js.append("        };\n\n");
/*  685 */     js.append("        api.schedule = function () {\n");
/*  686 */     js.append("            if (scheduled) { return; }\n");
/*  687 */     js.append("            scheduled = true;\n");
/*  688 */     js.append("            window.setTimeout(function () { scheduled = false; api.initAll(); }, 0);\n");
/*  689 */     js.append("        };\n\n");
/*  690 */     js.append("        window.ApjFicheActions = api;\n");
/*  691 */     js.append("        document.addEventListener('click', function () { closeDropdowns(null); });\n");
/*  692 */     js.append("        document.addEventListener('keydown', function (event) {\n");
/*  693 */     js.append("            if (event.key === 'Escape' || event.keyCode === 27) { closeDropdowns(null); }\n");
/*  694 */     js.append("        });\n");
/*  695 */     js.append("        document.addEventListener('DOMContentLoaded', api.schedule);\n");
/*  696 */     js.append("        document.addEventListener('dynamicContentLoaded', api.schedule);\n");
/*  697 */     js.append("        api.markPending();\n");
/*  698 */     js.append("        api.schedule();\n");
/*  699 */     js.append("    }\n\n");
/*  700 */     js.append("    boot();\n");
/*  701 */     js.append("})(window, document);\n");
/*  702 */     js.append("</script>\n");
/*  703 */     return js.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getFicheActionsHtml() {
/*  714 */     String id = (getBase() == null) ? "" : getBase().getTuppleID();
/*  715 */     Object sessionLink = (getReq() == null) ? null : getReq().getSession().getAttribute("lien");
/*  716 */     String moduleUrl = (sessionLink == null) ? "module.jsp" : sessionLink.toString();
/*  717 */     String resolvedPdfName = getPdfName();
/*  718 */     if (resolvedPdfName == null || resolvedPdfName.trim().length() == 0) {
/*  719 */       resolvedPdfName = (getTitre() == null || getTitre().trim().length() == 0) ? "PDF" : getTitre();
/*  720 */       if (id.length() > 0) {
/*  721 */         resolvedPdfName = resolvedPdfName + " " + id;
/*      */       }
/*      */     } 
/*  724 */     StringBuilder html = new StringBuilder();
/*      */     
/*  726 */     html.append("<span class=\"apj-fiche-actions-config\" hidden");
/*  727 */     if (getPageSaisie() != null) {
/*  728 */       html.append(" data-page-saisie=\"").append(escapeHtmlAttribute(getPageSaisie())).append("\"");
/*      */     }
/*  730 */     if (getPagePdf() != null) {
/*  731 */       html.append(" data-page-pdf=\"").append(escapeHtmlAttribute(getPagePdf())).append("\"");
/*      */     }
/*  733 */     if (getPdfApercu() != null) {
/*  734 */       html.append(" data-pdf-apercu=\"").append(escapeHtmlAttribute(getPdfApercu())).append("\"");
/*      */     }
/*  736 */     html.append(" data-pdf-name=\"").append(escapeHtmlAttribute(resolvedPdfName)).append("\"")
/*  737 */       .append(" data-object-id=\"").append(escapeHtmlAttribute(id)).append("\"")
/*  738 */       .append(" data-module-url=\"").append(escapeHtmlAttribute(moduleUrl)).append("\"></span>\n");
/*      */     
/*  740 */     html.append(getFicheActionsCss());
/*  741 */     html.append(getFicheActionsJs());
/*  742 */     return html.toString();
/*      */   }
/*      */   
/*      */   public OngletOP getOnglet(String name) {
/*  746 */     for (int i = 0; i < this.onglets.length; i++) {
/*  747 */       if (this.onglets[i].getNom().compareToIgnoreCase(name) == 0) {
/*  748 */         return this.onglets[i];
/*      */       }
/*      */     } 
/*  751 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOrdre(String[] ordre) {
/*  759 */     this.ordre = ordre;
/*  760 */     Champ[] listeChamp = getListeChamp();
/*  761 */     Champ[] listeVaovao = new Champ[listeChamp.length];
/*      */     
/*  763 */     int index = 0;
/*  764 */     for (String nomOrdre : ordre) {
/*  765 */       for (Champ champ : listeChamp) {
/*  766 */         if (champ.getNom().equalsIgnoreCase(nomOrdre)) {
/*  767 */           listeVaovao[index++] = champ;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  774 */     for (Champ champ : listeChamp) {
/*  775 */       boolean dejaPris = false;
/*  776 */       for (String nomOrdre : ordre) {
/*  777 */         if (champ.getNom().equalsIgnoreCase(nomOrdre)) {
/*  778 */           dejaPris = true;
/*      */           break;
/*      */         } 
/*      */       } 
/*  782 */       if (!dejaPris && index < listeVaovao.length) {
/*  783 */         listeVaovao[index++] = champ;
/*      */       }
/*      */     } 
/*      */     
/*  787 */     setListeChamp(listeVaovao);
/*      */   }
/*      */   
/*      */   public String getNomColonneMere() {
/*  791 */     return this.nomColonneMere;
/*      */   }
/*      */   
/*      */   public void setNomColonneMere(String nomColonneMere) {
/*  795 */     this.nomColonneMere = nomColonneMere;
/*      */   }
/*      */   
/*      */   public String getNomClasseFilleADuplique() {
/*  799 */     return this.nomClasseFilleADuplique;
/*      */   }
/*      */   
/*      */   public void setNomClasseFilleADuplique(String nomClasseFilleADuplique) {
/*  803 */     this.nomClasseFilleADuplique = nomClasseFilleADuplique;
/*      */   }
/*      */   
/*      */   public String getTitre() {
/*  807 */     return this.titre;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTitre(String titre) {
/*  813 */     this.titre = titre;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PageConsulte() {}
/*      */ 
/*      */   
/*      */   public boolean isCanUploadFile() {
/*  822 */     return this.canUploadFile;
/*      */   }
/*      */   
/*      */   public void setCanUploadFile(boolean canUploadFile) {
/*  826 */     this.canUploadFile = canUploadFile;
/*      */   }
/*      */   
/*      */   public String getFichier_table_cible() {
/*  830 */     return this.fichier_table_cible;
/*      */   }
/*      */   
/*      */   public void setFichier_table_cible(String fichier_table_cible) {
/*  834 */     this.fichier_table_cible = fichier_table_cible;
/*      */   }
/*      */   
/*      */   public String getFichier_table_procedure() {
/*  838 */     return this.fichier_table_procedure;
/*      */   }
/*      */   
/*      */   public void setFichier_table_procedure(String fichier_table_procedure) {
/*  842 */     this.fichier_table_procedure = fichier_table_procedure;
/*      */   }
/*      */   
/*      */   public PageConsulte(ClassMAPTable o, HttpServletRequest req, UserEJB u) throws Exception {
/*  846 */     setCritere(o);
/*  847 */     if (req != null && (req.getParameter(o.getAttributIDName()) == null || req.getParameter(o.getAttributIDName()).equalsIgnoreCase(""))) throw new Exception("Pas d identifiant"); 
/*  848 */     setReq(req);
/*  849 */     makeCritere();
/*  850 */     setUtilisateur(u);
/*  851 */     getData();
/*  852 */     makeChamp();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getData() throws Exception {
/*  862 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/*  863 */     if (result == null || result.length == 0) {
/*  864 */       throw new Exception("Pas de resultat pour votre consultation");
/*      */     }
/*  866 */     result[0].setNomTable(getCritere().getNomTable());
/*  867 */     setBase(result[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeChamp() throws Exception {
/*  875 */     Champ[] listeChamp = null;
/*      */     
/*  877 */     Champ[] t = ListeColonneTable.getFromListe(getBase(), null);
/*  878 */     listeChamp = new Champ[t.length];
/*      */     
/*  880 */     for (int i = 0; i < t.length; i++) {
/*  881 */       listeChamp[i] = new Champ(t[i].getNomColonne());
/*  882 */       listeChamp[i].setObjet(getBase());
/*  883 */       listeChamp[i].setLibelle(t[i].getLibelleAfficheAnnotation());
/*  884 */       Object tempVal = CGenUtil.getValeurFieldByMethod(getBase(), t[i].getNomColonne());
/*  885 */       String valeur = String.valueOf(tempVal);
/*  886 */       if (valeur != null && valeur.contains("'")) {
/*  887 */         valeur = valeur.replaceAll("'", "&apos;");
/*      */       }
/*  889 */       if (valeur != null && valeur.contains("\"")) {
/*  890 */         valeur = valeur.replaceAll("\"", " ");
/*      */       }
/*  892 */       if (tempVal == null) {
/*  893 */         valeur = "";
/*  894 */       } else if (t[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/*  895 */         valeur = Utilitaire.formatterDaty(valeur);
/*  896 */       } else if (t[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/*  897 */         valeur = Utilitaire.formaterAr(valeur);
/*      */       } 
/*  899 */       listeChamp[i].setValeur(valeur);
/*  900 */       listeChamp[i].setUserEJB(getUtilisateur());
/*      */     } 
/*  902 */     setListeChamp(listeChamp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeCritere() throws Exception {
/*  910 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/*  911 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/*  912 */     if ((f.getName().compareToIgnoreCase("refuser") == 0 && f.getType().equals("int")) || f.getType().equals("Integer")) {
/*  913 */       CGenUtil.setValChamp(getCritere(), f, Integer.valueOf(Integer.parseInt(valeur)));
/*      */     } else {
/*  915 */       CGenUtil.setValChamp(getCritere(), f, valeur);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeCriterePlus() throws Exception {
/*  924 */     Field id = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/*  925 */     if ((id.getName().compareToIgnoreCase("refuser") == 0 && id.getType().equals("int")) || id.getType().equals("Integer")) {
/*  926 */       CGenUtil.setValChamp(getCritere(), id, Integer.valueOf(Integer.parseInt("")));
/*      */     } else {
/*  928 */       CGenUtil.setValChamp(getCritere(), id, "");
/*      */     } 
/*  930 */     for (int i = 0; i < (getListeCritere()).length; i++) {
/*  931 */       String valeur = getReq().getParameter(getListeCritere()[i]);
/*  932 */       Field f = CGenUtil.getField(getCritere(), getListeCritere()[i]);
/*  933 */       CGenUtil.setValChamp(getCritere(), f, valeur);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ[] getListeChamp() {
/*  942 */     return this.listeChamp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setListeChamp(Champ[] listeChamp) {
/*  949 */     this.listeChamp = listeChamp;
/*      */   }
/*      */   
/*      */   public String getDuplicateButtonJS(String pageModif, String id) {
/*  953 */     pageModif = pageModif.split("&")[0];
/*  954 */     return "<script>document.addEventListener('DOMContentLoaded', function () {\n    // CrÃ©ation du lien\n    const btnLink = document.createElement('a');\n\n    // Classes Bootstrap (Ã  adapter selon tes besoins)\n    btnLink.classList.add('btn', 'btn-secondary', 'pull-right');\n    btnLink.style.marginRight = '10px';\n\n    // Attributs de base\n    btnLink.href = '" + 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  964 */       getReq().getSession().getValue("lien") + "?but=" + pageModif + "&acte=dupliquer&id=" + id + "';\n    btnLink.textContent = 'Dupliquer';\n\n    // Endroit oÃ¹ l'insÃ©rer\n    const container = document.querySelector('.box-footer');\n    if (container) {\n        // On cherche tous les .btn-secondary du container\n        const secondaryBtns = container.querySelectorAll('.btn-secondary');\n        if (secondaryBtns.length > 0) {\n            // On l'insÃ¨re aprÃ¨s le DERNIER btn-secondary\n            const lastSecondary = secondaryBtns[secondaryBtns.length - 1];\n            lastSecondary.insertAdjacentElement('afterend', btnLink);\n        } else {\n            const primaryBtns = container.querySelectorAll('.btn-primary');\n            if (primaryBtns.length > 0) {\n                // Aucun secondary, on l'insÃ¨re aprÃ¨s le DERNIER btn-primary\n                const lastPrimary = primaryBtns[primaryBtns.length - 1];\n                lastPrimary.insertAdjacentElement('afterend', btnLink);\n            } else {\n                // Ni secondary ni primary, on ajoute normalement\n                container.appendChild(btnLink);\n            }\n        }\n    }\n});</script>";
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtml() {
/*  998 */     Properties prop = CynthiaConf.load();
/*  999 */     String temp = "";
/* 1000 */     Class[] paramType = { int.class };
/* 1001 */     if ((getListeChamp()).length < 13) {
/* 1002 */       temp = temp + "<div class='row'>";
/*      */       
/* 1004 */       temp = temp + "<div class='col-md-12'>";
/* 1005 */       temp = temp + "<table class='table table-bordered'>";
/* 1006 */       int nbChampAdditionel = 0;
/* 1007 */       if (getChampAdditionnel() != null) nbChampAdditionel = (getChampAdditionnel()).length; 
/* 1008 */       for (int i = 0; i < (getListeChamp()).length + nbChampAdditionel; i++) {
/*      */         Champ champ;
/* 1010 */         if (i < (getListeChamp()).length) { champ = getListeChamp()[i]; }
/* 1011 */         else { champ = getListeChamp()[i - (getListeChamp()).length]; }
/* 1012 */          String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + champ.getValeur() + "'>");
/*      */         
/* 1014 */         String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 1015 */         if (champ.getTypeData().compareToIgnoreCase("date") == 0);
/*      */         
/* 1017 */         if (champ.isPhoto()) {
/* 1018 */           temp = temp + "<tr>";
/* 1019 */           temp = temp + "<td class='" + champ.getCssLibelle() + "'><B>" + champ.getLibelleAfficheAnnotation() + "</B></td>";
/* 1020 */           temp = temp + "<td>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + champ.getValeur() + "' alt='" + champ.getValeur() + "' style='width:100%;'/>" + lienFin + " </td>";
/* 1021 */           temp = temp + "</tr>";
/* 1022 */         } else if (champ.getVisible() == true) {
/* 1023 */           temp = temp + "<tr>";
/* 1024 */           temp = temp + "<td class='" + champ.getCssLibelle() + "'><B>" + champ.getLibelleAfficheAnnotation() + "</B></td>";
/*      */           
/* 1026 */           if (champ.getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1027 */             temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).chaineEtat() + "</b>" + lienFin + "</td>";
/*      */           } else {
/*      */             
/* 1030 */             String css = "";
/* 1031 */             if (champ.getLibelleAfficheAnnotation().contains("mail")) {
/* 1032 */               css = "style='text-transform: lowercase;'";
/*      */             }
/* 1034 */             temp = temp + "<td " + css + ">" + lienDebut + champ.getValeur() + lienFin + "</td>";
/*      */           } 
/* 1036 */           temp = temp + "</tr>";
/*      */         } 
/*      */       } 
/* 1039 */       temp = temp + "<input type='hidden' name='id' value='" + getListeChamp()[0].getValeur() + "'/>";
/*      */       
/* 1041 */       temp = temp + "</table>";
/* 1042 */       temp = temp + "</div></div>";
/*      */     } else {
/*      */       
/* 1045 */       int nb2 = (getListeChamp()).length / 2;
/*      */       
/* 1047 */       temp = temp + "<div class='row'>";
/* 1048 */       temp = temp + "<div class='col-md-6'>";
/* 1049 */       temp = temp + "<table class='table table-bordered'>"; int i;
/* 1050 */       for (i = 0; i < nb2; i++) {
/* 1051 */         Champ champ = getListeChamp()[i];
/* 1052 */         String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/*      */         
/* 1054 */         String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 1055 */         if (getListeChamp()[i].getTypeData().compareToIgnoreCase("date") == 0);
/*      */         
/* 1057 */         if (getListeChamp()[i].isPhoto()) {
/* 1058 */           temp = temp + "<tr>";
/* 1059 */           temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</B></td>";
/* 1060 */           temp = temp + "<td>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + getListeChamp()[i].getValeur() + "' alt='" + getListeChamp()[i].getValeur() + "' style='width:100%;'/>" + lienFin + " </td>";
/* 1061 */           temp = temp + "</tr>";
/* 1062 */         } else if (getListeChamp()[i].getVisible() == true) {
/* 1063 */           temp = temp + "<tr>";
/* 1064 */           temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</B></td>";
/*      */           
/* 1066 */           if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1067 */             temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).chaineEtat() + "</b>" + lienFin + "</td>";
/*      */           } else {
/*      */             
/* 1070 */             String css = "";
/* 1071 */             if (getListeChamp()[i].getLibelleAfficheAnnotation().contains("mail")) {
/* 1072 */               css = "style='text-transform: lowercase;'";
/*      */             }
/* 1074 */             temp = temp + "<td " + css + ">" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</td>";
/*      */           } 
/* 1076 */           temp = temp + "</tr>";
/*      */         } 
/*      */       } 
/* 1079 */       temp = temp + "</table>";
/* 1080 */       temp = temp + "</div>";
/*      */       
/* 1082 */       temp = temp + "<div class='col-md-6'>";
/* 1083 */       temp = temp + "<table class='table table-bordered'>";
/* 1084 */       for (i = nb2; i < (getListeChamp()).length; i++) {
/* 1085 */         Champ champ = getListeChamp()[i];
/* 1086 */         String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/*      */         
/* 1088 */         String lienFin = (champ.getLien() == null) ? "" : "</a>";
/* 1089 */         if (getListeChamp()[i].getTypeData().compareToIgnoreCase("date") == 0);
/*      */         
/* 1091 */         if (getListeChamp()[i].isPhoto()) {
/* 1092 */           temp = temp + "<tr>";
/* 1093 */           temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</B></td>";
/* 1094 */           temp = temp + "<td>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + getListeChamp()[i].getValeur() + "' alt='" + getListeChamp()[i].getValeur() + "' style='width:100%;'/>" + lienFin + " </td>";
/* 1095 */           temp = temp + "</tr>";
/* 1096 */         } else if (getListeChamp()[i].getVisible() == true) {
/* 1097 */           temp = temp + "<tr>";
/* 1098 */           temp = temp + "<td class='" + getListeChamp()[i].getCssLibelle() + "'><B>" + getListeChamp()[i].getLibelleAfficheAnnotation() + "</B></td>";
/*      */           
/* 1100 */           if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1101 */             temp = temp + "<td>" + lienDebut + "<b>" + ((ClassEtat)getBase()).chaineEtat() + "</b>" + lienFin + "</td>";
/*      */           } else {
/*      */             
/* 1104 */             temp = temp + "<td>" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</td>";
/*      */           } 
/* 1106 */           temp = temp + "</tr>";
/*      */         } 
/*      */       } 
/* 1109 */       temp = temp + "</table>";
/* 1110 */       temp = temp + "</div>";
/* 1111 */       temp = temp + "</div>";
/*      */     } 
/* 1113 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void makeHtmlTemplate() throws Exception {
/* 1123 */     Properties prop = CynthiaConf.load();
/* 1124 */     String temp = "";
/* 1125 */     Class[] paramType = { int.class };
/*      */     
/* 1127 */     if (getRubrique() == null) {
/* 1128 */       temp = temp + "<div class='fiche-details-container'>";
/*      */       
/* 1130 */       for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1131 */         if (getListeChamp()[i].getNom().equalsIgnoreCase("id")) {
/* 1132 */           getListeChamp()[i].setVisible(false);
/*      */         }
/* 1134 */         if (getListeChamp()[i].getNom().equalsIgnoreCase("motsClesss")) {
/* 1135 */           getListeChamp()[i].setVisible(false);
/*      */         }
/* 1137 */         Champ champ = getListeChamp()[i];
/* 1138 */         String lien = (champ.getLien() == null) ? "" : champ.getLien().getLien();
/* 1139 */         String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/* 1140 */         String lienFin = (champ.getLien() == null) ? "" : "</a>";
/*      */         
/* 1142 */         if (getListeChamp()[i].isPhoto()) {
/* 1143 */           temp = temp + "<div class='fiche-details' style='margin: 0px 0px 20px 0;'>";
/* 1144 */           temp = temp + "<div class='" + getListeChamp()[i].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\">" + Character.toUpperCase(getListeChamp()[i].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[i].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1145 */           temp = temp + "<div>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + getListeChamp()[i].getValeur() + "' alt='" + getListeChamp()[i].getValeur() + "' style='width:100%;'/>" + lienFin + " </div>";
/* 1146 */           temp = temp + "</div>";
/* 1147 */         } else if (getListeChamp()[i].getVisible() == true) {
/* 1148 */           temp = temp + "<div class='fiche-details' style='margin-bottom: 15px;'>";
/* 1149 */           temp = temp + "<div class='" + getListeChamp()[i].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\" multi-lang>" + Character.toUpperCase(getListeChamp()[i].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[i].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1150 */           temp = temp + "<div>";
/*      */           
/* 1152 */           if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1153 */             temp = temp + lienDebut + "<span style=\"font-size: 14px;\" class=\"fiche-label Body14pxRegular\">" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[i].getValeur())) + "</span>" + lienFin;
/*      */           } else {
/* 1155 */             String css = "class='h617pxSemibold fiche-details'";
/* 1156 */             if (getListeChamp()[i].getLibelleAfficheAnnotation().contains("mail")) {
/* 1157 */               css = "class='h617pxSemibold fiche-details lower-case'";
/*      */             }
/*      */             
/* 1160 */             if (getListeChamp()[i].getValeur().equals("")) {
/* 1161 */               temp = temp + "<span " + css + ">-</span>";
/*      */             }
/* 1163 */             else if (!isModalOnClick()) {
/* 1164 */               temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</span>";
/*      */             }
/* 1166 */             else if (!lien.equalsIgnoreCase("")) {
/* 1167 */               String lienLeger = lien.replace("module.jsp", "moduleLeger.jsp");
/* 1168 */               String lienModal = lienLeger + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur();
/* 1169 */               lienDebut = "<a href='#' onclick=\"ouvrirModal(event, '" + lienModal + "&ismodal=true','modalContent')\">";
/* 1170 */               temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</span>";
/*      */             } else {
/* 1172 */               temp = temp + "<span " + css + ">" + getListeChamp()[i].getValeur() + "</span>";
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/* 1177 */           temp = temp + "</div>";
/* 1178 */           temp = temp + "</div>";
/*      */         } 
/*      */       } 
/*      */       
/* 1182 */       temp = temp + "</div>";
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1188 */       Set<String> champsAssignes = new HashSet<>();
/* 1189 */       for (Map.Entry<String, String[]> entry : getRubrique().entrySet()) {
/* 1190 */         for (String nomChamp : (String[])entry.getValue()) {
/* 1191 */           champsAssignes.add(nomChamp.toLowerCase());
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1197 */       List<Map.Entry<String, String[]>> sections = new ArrayList<>();
/* 1198 */       if (this.ordre == null) {
/* 1199 */         sections.addAll((Collection)getRubrique().entrySet());
/*      */       } else {
/* 1201 */         LinkedHashMap<String, List<String>> champsParRubrique = new LinkedHashMap<>();
/* 1202 */         for (Champ champOrdonne : getListeChamp()) {
/* 1203 */           if (champOrdonne.getVisible() && !champOrdonne.getNom().equalsIgnoreCase("id") && 
/* 1204 */             !champOrdonne.getNom().equalsIgnoreCase("motsClesss")) {
/*      */ 
/*      */ 
/*      */             
/* 1208 */             String titre = "Autres";
/* 1209 */             boolean trouve = false;
/* 1210 */             for (Map.Entry<String, String[]> rubriqueEntry : getRubrique().entrySet()) {
/* 1211 */               for (String nomChamp : (String[])rubriqueEntry.getValue()) {
/* 1212 */                 if (champOrdonne.getNom().equalsIgnoreCase(nomChamp)) {
/* 1213 */                   titre = rubriqueEntry.getKey();
/* 1214 */                   trouve = true;
/*      */                   break;
/*      */                 } 
/*      */               } 
/* 1218 */               if (trouve) {
/*      */                 break;
/*      */               }
/*      */             } 
/*      */             
/* 1223 */             if (!champsParRubrique.containsKey(titre)) {
/* 1224 */               champsParRubrique.put(titre, new ArrayList<>());
/*      */             }
/* 1226 */             ((List<String>)champsParRubrique.get(titre)).add(champOrdonne.getNom());
/*      */           } 
/* 1228 */         }  for (Map.Entry<String, List<String>> rubriqueEntry : champsParRubrique.entrySet()) {
/* 1229 */           List<String> noms = rubriqueEntry.getValue();
/* 1230 */           sections.add((Map.Entry)new AbstractMap.SimpleEntry<>(rubriqueEntry.getKey(), noms
/* 1231 */                 .toArray(new String[noms.size()])));
/*      */         } 
/*      */       } 
/*      */       
/* 1235 */       for (Map.Entry<String, String[]> entry : sections) {
/* 1236 */         String titreRubrique = entry.getKey();
/* 1237 */         String[] nomsChamps = entry.getValue();
/*      */         
/* 1239 */         temp = temp + "<div class='rubrique-section' style='margin-bottom: 25px;'>";
/* 1240 */         temp = temp + "<div class='rubrique-header' style='border-bottom: 0.5px solid #e0e0e0; padding-bottom: 8px; margin-bottom: 15px;'>";
/* 1241 */         temp = temp + "<h5 class='Body14pxSemiBold' >" + titreRubrique + "</h5>";
/* 1242 */         temp = temp + "</div>";
/* 1243 */         temp = temp + "<div class='fiche-details-container'>";
/*      */ 
/*      */         
/* 1246 */         for (int j = 0; j < (getListeChamp()).length; j++) {
/* 1247 */           if (getListeChamp()[j].getNom().equalsIgnoreCase("id")) {
/* 1248 */             getListeChamp()[j].setVisible(false);
/*      */           }
/* 1250 */           if (getListeChamp()[j].getNom().equalsIgnoreCase("motsClesss")) {
/* 1251 */             getListeChamp()[j].setVisible(false);
/*      */           }
/* 1253 */           Champ champ = getListeChamp()[j];
/*      */ 
/*      */           
/* 1256 */           boolean appartientRubrique = false;
/* 1257 */           for (String nomChamp : nomsChamps) {
/* 1258 */             if (champ.getNom().equalsIgnoreCase(nomChamp)) {
/* 1259 */               appartientRubrique = true;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/* 1264 */           if (appartientRubrique) {
/* 1265 */             String lien = (champ.getLien() == null) ? "" : champ.getLien().getLien();
/* 1266 */             String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[j].getValeur() + "'>");
/* 1267 */             String lienFin = (champ.getLien() == null) ? "" : "</a>";
/*      */             
/* 1269 */             if (getListeChamp()[j].isPhoto()) {
/* 1270 */               temp = temp + "<div class='fiche-details' style='margin: 0px 0px 20px 0;'>";
/* 1271 */               temp = temp + "<div class='" + getListeChamp()[j].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\">" + Character.toUpperCase(getListeChamp()[j].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[j].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1272 */               temp = temp + "<div>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + getListeChamp()[j].getValeur() + "' alt='" + getListeChamp()[j].getValeur() + "' style='width:100%;'/>" + lienFin + " </div>";
/* 1273 */               temp = temp + "</div>";
/* 1274 */             } else if (getListeChamp()[j].getVisible() == true) {
/* 1275 */               temp = temp + "<div class='fiche-details' style='margin-bottom: 15px;'>";
/* 1276 */               temp = temp + "<div class='" + getListeChamp()[j].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\" multi-lang>" + Character.toUpperCase(getListeChamp()[j].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[j].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1277 */               temp = temp + "<div>";
/*      */               
/* 1279 */               if (getListeChamp()[j].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1280 */                 temp = temp + lienDebut + "<span style=\"font-size: 14px;\" class=\"fiche-label Body14pxRegular\">" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[j].getValeur())) + "</span>" + lienFin;
/*      */               } else {
/* 1282 */                 String css = "class='h617pxSemibold fiche-details'";
/* 1283 */                 if (getListeChamp()[j].getLibelleAfficheAnnotation().contains("mail")) {
/* 1284 */                   css = "class='h617pxSemibold fiche-details lower-case'";
/*      */                 }
/*      */                 
/* 1287 */                 if (getListeChamp()[j].getValeur().equals("")) {
/* 1288 */                   temp = temp + "<span " + css + ">-</span>";
/*      */                 }
/* 1290 */                 else if (!isModalOnClick()) {
/* 1291 */                   temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[j].getValeur() + lienFin + "</span>";
/*      */                 }
/* 1293 */                 else if (!lien.equalsIgnoreCase("")) {
/* 1294 */                   String lienLeger = lien.replace("module.jsp", "moduleLeger.jsp");
/* 1295 */                   String lienModal = lienLeger + "&" + champ.getLien().getQueryString() + getListeChamp()[j].getValeur();
/* 1296 */                   lienDebut = "<a href='#' onclick=\"ouvrirModal(event, '" + lienModal + "&ismodal=true','modalContent')\">";
/* 1297 */                   temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[j].getValeur() + lienFin + "</span>";
/*      */                 } else {
/* 1299 */                   temp = temp + "<span " + css + ">" + getListeChamp()[j].getValeur() + "</span>";
/*      */                 } 
/*      */               } 
/*      */ 
/*      */               
/* 1304 */               temp = temp + "</div>";
/* 1305 */               temp = temp + "</div>";
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 1310 */         temp = temp + "</div>";
/* 1311 */         temp = temp + "</div>";
/*      */       } 
/*      */ 
/*      */       
/* 1315 */       boolean hasAutres = false; int i;
/* 1316 */       for (i = 0; i < (getListeChamp()).length; i++) {
/* 1317 */         Champ champ = getListeChamp()[i];
/* 1318 */         if (!champsAssignes.contains(champ.getNom().toLowerCase()) && champ.getVisible()) {
/* 1319 */           hasAutres = true;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1324 */       if (hasAutres && this.ordre == null) {
/* 1325 */         temp = temp + "<div class='rubrique-section' style='margin-bottom: 25px;'>";
/* 1326 */         temp = temp + "<div class='rubrique-header' style='border-bottom: 0.5px solid #e0e0e0; padding-bottom: 8px; margin-bottom: 15px;'>";
/* 1327 */         temp = temp + "<h5 class='Body14pxSemiBold' >Autres</h5>";
/* 1328 */         temp = temp + "</div>";
/* 1329 */         temp = temp + "<div class='fiche-details-container'>";
/*      */ 
/*      */         
/* 1332 */         for (i = 0; i < (getListeChamp()).length; i++) {
/* 1333 */           Champ champ = getListeChamp()[i];
/*      */           
/* 1335 */           if (!champsAssignes.contains(champ.getNom().toLowerCase()) && champ.getVisible()) {
/* 1336 */             String lien = (champ.getLien() == null) ? "" : champ.getLien().getLien();
/* 1337 */             String lienDebut = (champ.getLien() == null) ? "" : (" <a href='" + champ.getLien().getLien() + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur() + "'>");
/* 1338 */             String lienFin = (champ.getLien() == null) ? "" : "</a>";
/*      */             
/* 1340 */             if (getListeChamp()[i].isPhoto()) {
/* 1341 */               temp = temp + "<div class='fiche-details' style='margin: 0px 0px 20px 0;'>";
/* 1342 */               temp = temp + "<div class='" + getListeChamp()[i].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\">" + Character.toUpperCase(getListeChamp()[i].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[i].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1343 */               temp = temp + "<div>" + lienDebut + "<img src='" + prop.getProperty("cdnReadUri") + getListeChamp()[i].getValeur() + "' alt='" + getListeChamp()[i].getValeur() + "' style='width:100%;'/>" + lienFin + " </div>";
/* 1344 */               temp = temp + "</div>";
/* 1345 */             } else if (getListeChamp()[i].getVisible() == true) {
/* 1346 */               temp = temp + "<div class='fiche-details' style='margin-bottom: 15px;'>";
/* 1347 */               temp = temp + "<div class='" + getListeChamp()[i].getCssLibelle() + "'><span class=\"fiche-label Body14pxRegular\" multi-lang>" + Character.toUpperCase(getListeChamp()[i].getLibelleAfficheAnnotation().charAt(0)) + getListeChamp()[i].getLibelleAfficheAnnotation().substring(1) + "</span></div>";
/* 1348 */               temp = temp + "<div>";
/*      */               
/* 1350 */               if (getListeChamp()[i].getNom().compareToIgnoreCase("etat") == 0 && getBase() instanceof ClassEtat) {
/* 1351 */                 temp = temp + lienDebut + "<span style=\"font-size: 14px;\" class=\"fiche-label Body14pxRegular\">" + ((ClassEtat)getBase()).getEtatText(Utilitaire.stringToInt(getListeChamp()[i].getValeur())) + "</span>" + lienFin;
/*      */               } else {
/* 1353 */                 String css = "class='h617pxSemibold fiche-details'";
/* 1354 */                 if (getListeChamp()[i].getLibelleAfficheAnnotation().contains("mail")) {
/* 1355 */                   css = "class='h617pxSemibold fiche-details lower-case'";
/*      */                 }
/*      */                 
/* 1358 */                 if (getListeChamp()[i].getValeur().equals("")) {
/* 1359 */                   temp = temp + "<span " + css + ">-</span>";
/*      */                 }
/* 1361 */                 else if (!isModalOnClick()) {
/* 1362 */                   temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</span>";
/*      */                 }
/* 1364 */                 else if (!lien.equalsIgnoreCase("")) {
/* 1365 */                   String lienLeger = lien.replace("module.jsp", "moduleLeger.jsp");
/* 1366 */                   String lienModal = lienLeger + "&" + champ.getLien().getQueryString() + getListeChamp()[i].getValeur();
/* 1367 */                   lienDebut = "<a href='#' onclick=\"ouvrirModal(event, '" + lienModal + "&ismodal=true','modalContent')\">";
/* 1368 */                   temp = temp + "<span " + css + ">" + lienDebut + getListeChamp()[i].getValeur() + lienFin + "</span>";
/*      */                 } else {
/* 1370 */                   temp = temp + "<span " + css + ">" + getListeChamp()[i].getValeur() + "</span>";
/*      */                 } 
/*      */               } 
/*      */ 
/*      */               
/* 1375 */               temp = temp + "</div>";
/* 1376 */               temp = temp + "</div>";
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 1381 */         temp = temp + "</div>";
/* 1382 */         temp = temp + "</div>";
/*      */       } 
/*      */     } 
/*      */     
/* 1386 */     temp = temp + "<input type='hidden' name='id' value='" + getListeChamp()[0].getValeur() + "'/>";
/*      */     
/* 1388 */     if (isOnePage())
/*      */     {
/*      */       
/* 1391 */       temp = temp + "\n<div class=\"box-footer\">\n" + getButtonsHtml() + "</div>\n";
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1396 */     temp = temp + getFicheActionsHtml();
/* 1397 */     setHtml(temp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getValeurByNom(String nomChamp) throws Exception {
/* 1408 */     return CGenUtil.getValeurFieldByMethod(getBase(), nomChamp).toString();
/*      */   }
/*      */   
/*      */   public void setCritere(ClassMAPTable critere) {
/* 1412 */     this.critere = critere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getCritere() {
/* 1419 */     return this.critere;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLibAffichage(String[] libAffichag) throws Exception {
/* 1427 */     for (int i = 0; i < libAffichag.length; i++) {
/* 1428 */       Champ c = getListeChamp()[i];
/* 1429 */       c.setLibelle(libAffichag[i]);
/*      */     } 
/*      */   }
/*      */   
/*      */   public String[] getLibAffichage() {
/* 1434 */     return this.libAffichage;
/*      */   }
/*      */   
/*      */   public void setCssTableau(String cssTableau) {
/* 1438 */     this.cssTableau = cssTableau;
/*      */   }
/*      */   
/*      */   public String getCssTableau() {
/* 1442 */     return this.cssTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBasPage() throws Exception {
/* 1452 */     String uploadXhtml = isCanUploadFile() ? ("<td style=\"padding:5px;\"><a class=\"btn btn-success\" href=\"" + getReq().getSession().getAttribute("lien") + "?but=pageupload.jsp&id=" + getReq().getParameter("id") + "&nomtable=" + this.fichier_table_cible + "&procedure=" + this.fichier_table_procedure + "&bute=" + getReq().getParameter("but") + "\">Attacher fichier</a></td>") : "";
/* 1453 */     String retour = "";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1458 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center style=\"text-align: center;\">";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1473 */     retour = retour + "<tr>" + uploadXhtml + "<td style=\"padding:5px;\"><form action=\"" + getReq().getSession().getAttribute("lien") + "?but=apresTarif.jsp\" method=\"POST\"><input type=\"hidden\" name=\"nomClasseFille\" value=\"" + getNomClasseFilleADuplique() + "\"><input type=\"hidden\" name=\"nomColonneMere\" value=\"" + getNomColonneMere() + "\"><input type=\"hidden\" name=\"bute\" value=\"" + getReq().getParameter("but") + "\"><input type=\"hidden\" name=\"id\" value=\"" + getReq().getParameter("id") + "\"><input type=\"hidden\" name=\"rajoutLien\" value=\"id\"><input type=\"hidden\" name=\"acte\" value=\"dupliquer\"><input type=\"hidden\" name=\"nomtable\" value=\"" + getNomtable() + "\"><input type=\"hidden\" name=\"classe\" value=\"" + getCritere().getClassName() + "\"><td style=\"padding:5px;\"><form action=\"../ExportServlet\" method=\"POST\"><input type=\"hidden\" name=\"but\" value=\"" + getReq().getParameter("but") + "\"><input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\"><input type=\"hidden\" name=\"htmlcontent\" value=\"" + getHtml() + "\"></form></td>";
/*      */ 
/*      */     
/* 1476 */     if (getBase().getClass().getSuperclass().getSimpleName() != null && getBase().getClass().getSuperclass().getSimpleName().compareToIgnoreCase("ClassEtat") == 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1483 */       retour = retour + "<td style=\"padding:5px;\"><form action=\"" + getReq().getSession().getAttribute("lien") + "?but=apresTarif.jsp\" method=\"POST\"><input type=\"hidden\" name=\"bute\" value=\"" + getReq().getParameter("but") + "\"><input type=\"hidden\" name=\"id\" value=\"" + getReq().getParameter("id") + "\"><input type=\"hidden\" name=\"rajoutLien\" value=\"id\"><input type=\"hidden\" name=\"acte\" value=\"annulerVisa\"><input type=\"hidden\" name=\"nomtable\" value=\"" + getNomtable() + "\"><input type=\"hidden\" name=\"classe\" value=\"" + getCritere().getClassName() + "\">";
/* 1484 */       retour = retour + "</form></td>";
/*      */     } 
/* 1486 */     retour = retour + "</tr>";
/* 1487 */     retour = retour + "</table>";
/* 1488 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getBasPageSansUpload() throws Exception {
/* 1496 */     String retour = "";
/* 1497 */     retour = retour + "<table border=0 cellpadding=0 cellspacing=0 align=center style=\"text-align: center;\">";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1502 */     retour = retour + "<tr><td style=\"padding:5px;\"><form action=\"../ExportServlet\" method=\"POST\"><input type=\"hidden\" name=\"but\" value=\"" + getReq().getParameter("but") + "\"><input type=\"hidden\" name=\"titre\" value=\"" + getTitre() + "\"><input type=\"hidden\" name=\"htmlcontent\" value=\"" + getHtml() + "\"><button type=\"submit\" class=\"btn btn-warning\">Export PDF</button></form></td>";
/*      */     
/* 1504 */     retour = retour + "</tr>";
/* 1505 */     retour = retour + "</table>";
/* 1506 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setApres(String apres) {
/* 1514 */     this.apres = apres;
/*      */   }
/*      */   
/*      */   public String getApres() {
/* 1518 */     return this.apres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setApresLienPage(String apresLienPage) {
/* 1525 */     this.apresLienPage = apresLienPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getApresLienPage() {
/* 1532 */     return this.apresLienPage;
/*      */   }
/*      */   
/*      */   public void setDonnee(String d) {
/* 1536 */     getReq().getSession().setAttribute("donnee", d);
/*      */   }
/*      */   
/*      */   public String getDonnee() {
/* 1540 */     return this.donnee;
/*      */   }
/*      */   
/*      */   public String getNomtable() {
/* 1544 */     return this.nomtable;
/*      */   }
/*      */   
/*      */   public void setNomtable(String nomtable) {
/* 1548 */     this.nomtable = nomtable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Champ getChampByName(String nomChamp) {
/* 1556 */     for (int i = 0; i < (getListeChamp()).length; i++) {
/* 1557 */       if (getListeChamp()[i].getNom().compareToIgnoreCase(nomChamp) == 0) {
/* 1558 */         return getListeChamp()[i];
/*      */       }
/*      */     } 
/* 1561 */     return null;
/*      */   }
/*      */   
/*      */   private String getExtension(String nom) {
/* 1565 */     if (nom == null) return ""; 
/* 1566 */     int i = nom.lastIndexOf('.');
/* 1567 */     return (i < 0) ? "" : nom.substring(i + 1).toLowerCase();
/*      */   }
/*      */   
/*      */   private String getApercuHtml(String dossier, String chemin) {
/* 1571 */     String ext = getExtension(chemin);
/* 1572 */     String url = escapeHtmlAttribute("/dossier/async/" + dossier + "/" + chemin);
/* 1573 */     switch (ext) { case "jpg": case "jpeg": case "png": case "gif": case "bmp": case "webp":
/*      */       case "svg":
/* 1575 */         return "<img class='preview-img' src=\"" + url + "\" data-src=\"" + url + "\" onclick=\"openFilePreview(this.dataset.src,'image')\">";
/*      */       
/*      */       case "pdf":
/* 1578 */         return "<canvas class='preview-img pdf-thumb' data-pdf=\"" + url + "\" data-src=\"" + url + "\" onclick=\"ouvrirModalPDF(event, this.dataset.src)\"></canvas>";
/*      */       case "xls": case "xlsx":
/*      */       case "csv":
/* 1581 */         return "<div class='file-badge badge-excel'>" + ext.toUpperCase() + "</div>";
/*      */       case "doc": case "docx":
/* 1583 */         return "<div class='file-badge badge-word'>" + ext.toUpperCase() + "</div>";
/*      */       case "ppt": case "pptx":
/* 1585 */         return "<div class='file-badge badge-ppt'>" + ext.toUpperCase() + "</div>";
/*      */       case "zip": case "rar": case "7z":
/* 1587 */         return "<div class='file-badge badge-zip'>" + ext.toUpperCase() + "</div>"; }
/*      */     
/* 1589 */     return "<div class='file-badge badge-autre'>" + (ext.isEmpty() ? "FICHIER" : escapeHtmlAttribute(ext.toUpperCase())) + "</div>";
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlAttacherFichier() throws Exception {
/* 1594 */     return getHtmlAttacherFichier("");
/*      */   }
/*      */ 
/*      */   
/*      */   public String getHtmlAttacherFichier(String footerHtml) throws Exception {
/* 1599 */     String html = "";
/* 1600 */     String dossier = getBase().getClass().getSimpleName();
/* 1601 */     if (getDossier() != null) {
/* 1602 */       dossier = getDossier();
/*      */     }
/* 1604 */     AttacherFichier[] fichiers = UploadService.getUploadFile(getReq().getParameter("id"));
/* 1605 */     html = html + "<style>\n#imageModal {\n    display: none;\n    position: fixed;\n    inset: 0;\n    background: rgba(0,0,0,0.4);\n    justify-content: center;\n    align-items: center;\n}\n.attache-fichier .preview-img {\n    width: 100px;\n    height: 100px;\n    object-fit: cover;\n    display: block;\n    margin: 0 auto;\n    cursor: pointer;\n}\n.attache-fichier .pdf-thumb {\n    object-position: top;\n    background: #fff;\n    border: 1px solid #ccc;\n}\n.attache-fichier .file-badge {\n    width: 100px;\n    height: 100px;\n    margin: 0 auto;\n    display: flex;\n    align-items: center;\n    justify-content: center;\n    border-radius: 6px;\n    color: #fff;\n    font-weight: bold;\n    font-size: 18px;\n}\n.badge-pdf { background: #d9534f; cursor: pointer; }\n.badge-excel { background: #1d7044; }\n.badge-word { background: #2b579a; }\n.badge-ppt { background: #d24726; }\n.badge-zip { background: #f0ad4e; }\n.badge-autre { background: #777; }\n.attache-fichier td { vertical-align: middle !important; }\n</style>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1650 */     html = html + "<div class=\"row m-0 attache-fichier\">\n<div class=\"col-md-12 nopadding bottom-vente-fiche\">\n    <div class=\"box\">\n" + (Utilitaire.champNull(footerHtml).trim().isEmpty() ? "<h2 class=\"box-title\">Les fichiers attach&eacute;s</h2>\n" : "") + "        <div class=\"box-body\">\n            <table class=\"table table-striped table-bordered table-condensed tree\" style=\"color: #4e4e4e;\">\n                <thead>\n                    <tr>\n                        <th class='contenuetable '></th>\n                        <th class='contenuetable ' style='width:20%'>Aper&ccedil;u</th>\n                        <th class='contenuetable '>Libell&eacute;</th>\n                        <th class='contenuetable '>Fichier</th>\n                        <th class='contenuetable '>Date d`upload</th>\n                        <th class='contenuetable '>T&eacute;l&eacute;charger</th>\n                     </tr>\n                </thead>\n                <tbody>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1664 */     if (fichiers == null || fichiers.length == 0) {
/* 1665 */       html = html + "<tr>\n    <td colspan=\"6\" style=\"text-align: center;\"><strong>Aucun fichier</strong></td>\n</tr>";
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1670 */       for (AttacherFichier fichier : fichiers)
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1678 */         html = html + "<tr class=\"treegrid-1 treegrid-expanded\">\n    <td><span class=\"treegrid-expander glyphicon glyphicon-minus\"></span></td>\n    <td>" + getApercuHtml(dossier, fichier.getChemin()) + "</td>\n    <td>" + fichier.getChemin() + "</td>\n    <td>" + Utilitaire.champNull(fichier.getLibelle()) + "</td>\n    <td>" + fichier.getDaty() + "</td>\n    <td>\n        <a href=\"" + getReq().getContextPath() + "/FileManager2?parent=/" + dossier + "/" + fichier.getChemin() + "\" class=\"btn btn-success\" >T&eacute;l&eacute;charger</a>\n    </td>\n</tr>";
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1725 */     html = html + "</tbody>\n                </table>\n" + (!Utilitaire.champNull(footerHtml).trim().isEmpty() ? ("<div class=\"box-footer\">\n" + footerHtml + "\n</div>\n") : "") + "            </div>\n        </div>\n    </div>\n</div>\n<div id=\"imageModal\" class=\"modal\">\n    <span class=\"close\" onclick=\"closeFilePreview()\">&times;</span>\n    <img class=\"modal-content\" id=\"modalImage\">\n    <iframe id=\"modalPdf\" class=\"modal-content\" style=\"display:none; width:80%; height:90%; background:#fff; border:0;\"></iframe>\n</div>\n<script>\nfunction openFilePreview(src, type) {\n    var modal = document.getElementById('imageModal');\n    var img = document.getElementById('modalImage');\n    var pdf = document.getElementById('modalPdf');\n    if (type === 'pdf') {\n        pdf.src = src; pdf.style.display = 'block'; img.style.display = 'none';\n    } else {\n        img.src = src; img.style.display = 'block'; pdf.style.display = 'none';\n    }\n    modal.style.display = 'flex';\n}\nfunction closeFilePreview() {\n    document.getElementById('imageModal').style.display = 'none';\n    document.getElementById('modalPdf').src = 'about:blank';\n}\ndocument.getElementById('imageModal').onclick = function (e) {\n    if (e.target === this) closeFilePreview();\n};\nfunction initPdfThumbs() {\n    var canvases = document.querySelectorAll('.attache-fichier .pdf-thumb');\n    function fallback(c) {\n        var d = document.createElement('div');\n        d.className = 'file-badge badge-pdf';\n        d.textContent = 'PDF';\n        d.setAttribute('data-src', c.getAttribute('data-src'));\n        d.onclick = c.onclick;\n        c.parentNode.replaceChild(d, c);\n    }\n    if (!window.pdfjsLib) { Array.prototype.forEach.call(canvases, fallback); return; }\n    pdfjsLib.GlobalWorkerOptions.workerSrc = '" + getReq().getContextPath() + "/assets/js/pdfjs/pdf.worker.min.js';\n    Array.prototype.forEach.call(canvases, function (c) {\n        pdfjsLib.getDocument(c.getAttribute('data-pdf')).promise\n            .then(function (pdf) { return pdf.getPage(1); })\n            .then(function (page) {\n                var v1 = page.getViewport({ scale: 1 });\n                var vp = page.getViewport({ scale: 200 / v1.width });\n                c.width = vp.width;\n                c.height = vp.height;\n                page.render({ canvasContext: c.getContext('2d'), viewport: vp });\n            })\n            .catch(function () { fallback(c); });\n    });\n}\nif (document.readyState === 'loading') {\n    document.addEventListener('DOMContentLoaded', initPdfThumbs);\n} else {\n    initPdfThumbs();\n}\n</script>\n";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1745 */     return html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlAvatarImg(String classe, String imageDefaut, String pageActuel, boolean withUpdate) {
/* 1752 */     String html = "<div class=\"avatar-wrapper\">\n      <div class=\"avatar-frame\">\n          <div class=\"avatar-photo-container\">\n              <img id=\"clientAvatarImg\" class=\"avatar-img\" src=\"/dossier/async/" + getChampByName("image").getValeur() + "\"\n                   alt=\"photo client\" onerror=\"this.onerror=null; this.src='" + getReq().getContextPath() + imageDefaut + "'\">\n";
/* 1753 */     if (withUpdate) {
/* 1754 */       html = html + "<button type=\"button\" class=\"avatar-edit-btn\" onclick=\"document.getElementById('avatarFileInput').click();\" title=\"Changer la photo\">\n   <i class=\"material-symbols-rounded\">photo_camera</i>\n</button>\n";
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1773 */     html = html + "   </div>\n       </div>\n   </div>\n\n  <form id=\"avatarUploadForm\"\n        action=\"" + getReq().getContextPath() + "/UploadDownloadFileServlet?dossier=" + getDossier() + "\"\n        method=\"POST\" enctype=\"multipart/form-data\" style=\"display:none;\">\n      <input type=\"text\" name=\"libelle1\" value=\"image\">\n      <input type=\"file\" id=\"avatarFileInput\" name=\"fichiers1\" accept=\"image/*\">\n      <input type=\"hidden\" name=\"classe\" value=\"" + classe + "\">\n      <input type=\"hidden\" name=\"nomtable\" value=\"ATTACHER_FICHIER\">\n      <input type=\"hidden\" name=\"procedure\" value=\"GETSEQ_ATTACHER_FICHIER\">\n      <input type=\"hidden\" name=\"bute\" value=\"" + pageActuel + "\">\n      <input type=\"hidden\" name=\"id\" value=\"" + getBase().getTuppleID() + "\">\n      <input type=\"hidden\" name=\"idDir\" value=\"" + getBase().getTuppleID() + "\">\n  </form>\n  <script>\n      document.getElementById('avatarFileInput').addEventListener('change', function () {\n          if (this.files && this.files.length > 0) {\n              document.getElementById('avatarUploadForm').submit();\n          }\n      });\n  </script>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1782 */     return html;
/*      */   }
/*      */   
/*      */   public Champ[] getChampMultipleByName(String[] nomChamp) {
/* 1786 */     Champ[] champs = new Champ[nomChamp.length];
/* 1787 */     for (int i = 0; i < nomChamp.length; i++) {
/* 1788 */       champs[i] = getChampByName(nomChamp[i]);
/*      */     }
/* 1790 */     return champs;
/*      */   }
/*      */   
/*      */   public void setVisibleChampMultiple(Champ[] champs) {
/* 1794 */     for (Champ champ : champs)
/* 1795 */       champ.setVisible(false); 
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageConsulte.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */