/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.ListeColonneTable;
/*      */ import chatbot.ChatBot;
/*      */ import java.lang.reflect.Field;
/*      */ import java.util.HashMap;
/*      */ import javax.servlet.http.HttpServletRequest;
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
/*      */ public class Page
/*      */ {
/*      */   Formulaire formu;
/*      */   private TableauRecherche tableau;
/*      */   private TableauRecherche tableauRecap;
/*      */   private String lien;
/*      */   private TableauRecherche tableauRegroup;
/*      */   private ClassMAPTable base;
/*      */   private ClassMAPTable[] baseTableau;
/*      */   private String titre;
/*      */   private UserEJB utilisateur;
/*      */   private String html;
/*      */   private HttpServletRequest req;
/*      */   private boolean testRecap = false;
/*   43 */   private int nombreLigne = 0;
/*      */   
/*      */   private String pathPage;
/*      */   
/*      */   private String[] tabIndexe;
/*      */   Champ[] champAdditionnel;
/*      */   private boolean isModalOnClick = false;
/*      */   private boolean isOnePage = false;
/*      */   boolean isGraphe = false;
/*      */   boolean estScrollable = false;
/*      */   
/*      */   public boolean getEstScrollable() {
/*   55 */     return this.estScrollable;
/*      */   }
/*      */   
/*      */   public void setEstScrollable(boolean estScrollable) {
/*   59 */     this.estScrollable = estScrollable;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getIsGraphe() {
/*   64 */     return this.isGraphe;
/*      */   }
/*      */   
/*      */   public void setIsGraphe(boolean graphe) {
/*   68 */     this.isGraphe = graphe;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isModalOnClick() {
/*   73 */     return this.isModalOnClick;
/*      */   }
/*      */   
/*      */   public void setModalOnClick(boolean modalOnClick) {
/*   77 */     this.isModalOnClick = modalOnClick;
/*      */   }
/*      */   
/*      */   public boolean isOnePage() {
/*   81 */     return this.isOnePage;
/*      */   }
/*      */   
/*      */   public void setOnePage(boolean isOnePage) {
/*   85 */     this.isOnePage = isOnePage;
/*      */   }
/*      */   
/*      */   public Champ[] getChampAdditionnel() {
/*   89 */     return this.champAdditionnel;
/*      */   }
/*      */   
/*      */   public void setChampAdditionnel(Champ[] additionnel) {
/*   93 */     this.champAdditionnel = additionnel;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getTabIndexe() {
/*  101 */     return this.tabIndexe;
/*      */   }
/*      */   
/*      */   public void setTabIndexe(String[] tabIndexe) {
/*  105 */     this.tabIndexe = tabIndexe;
/*      */   }
/*      */   
/*      */   public int getNombreLigne() {
/*  109 */     return this.nombreLigne;
/*      */   }
/*      */   public String getPathPage() {
/*  112 */     return this.pathPage;
/*      */   }
/*      */   
/*      */   public void setPathPage(String pathPage) {
/*  116 */     this.pathPage = pathPage;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNombreLigne(int nombreLigne) {
/*  123 */     if (nombreLigne <= 0) {
/*  124 */       this.nombreLigne = 10;
/*      */     }
/*  126 */     this.nombreLigne = nombreLigne;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Page() {}
/*      */ 
/*      */   
/*      */   public Page(ClassMAPTable p, HttpServletRequest r) {
/*  135 */     setBase(p);
/*  136 */     setReq(r);
/*      */   }
/*      */   
/*      */   public Page(ClassMAPTable p, HttpServletRequest r, int nombreligne) {
/*  140 */     setBase(p);
/*  141 */     setReq(r);
/*  142 */     setNombreLigne(nombreligne);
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
/*      */   
/*      */   public void makeHtmlTemplate() throws Exception {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Formulaire getFormu() {
/*  161 */     return this.formu;
/*      */   }
/*      */   
/*      */   public void setFormu(Formulaire formu) {
/*  165 */     this.formu = formu;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTableau(TableauRecherche tableau) {
/*  174 */     this.tableau = tableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche getTableau() {
/*  181 */     return this.tableau;
/*      */   }
/*      */   
/*      */   public void setBase(ClassMAPTable base) {
/*  185 */     this.base = base;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBaseTableau(ClassMAPTable[] baseT) {
/*  192 */     this.baseTableau = baseT;
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] getBaseTableau() {
/*  196 */     return this.baseTableau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getBase() {
/*  203 */     return this.base;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLien(String lien) {
/*  210 */     this.lien = lien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getLien() {
/*  217 */     return this.lien;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TableauRecherche getTableauRecap() {
/*  224 */     return this.tableauRecap;
/*      */   }
/*      */   
/*      */   public void setTableauRecap(TableauRecherche tableauRecap) {
/*  228 */     this.testRecap = true;
/*  229 */     this.tableauRecap = tableauRecap;
/*      */   }
/*      */   
/*      */   public void setTableauRegroup(TableauRecherche tableauRegroup) {
/*  233 */     this.tableauRegroup = tableauRegroup;
/*      */   }
/*      */   
/*      */   public TableauRecherche getTableauRegroup() {
/*  237 */     return this.tableauRegroup;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/*  241 */     this.titre = titre;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getTitre() {
/*  248 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setUtilisateur(UserEJB utilisateur) {
/*  252 */     this.utilisateur = utilisateur;
/*      */   }
/*      */   
/*      */   public boolean getTestRecap() {
/*  256 */     return this.testRecap;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public UserEJB getUtilisateur() {
/*  263 */     return this.utilisateur;
/*      */   }
/*      */   
/*      */   public void setHtml(String html) {
/*  267 */     this.html = html;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() throws Exception {
/*  274 */     return getHtmlTemplate();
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
/*      */   public String getHtmlTemplate() throws Exception {
/*  292 */     if (this.html == null || this.html.compareToIgnoreCase("") == 0) {
/*  293 */       makeHtmlTemplate();
/*      */     }
/*  295 */     return this.html;
/*      */   }
/*      */   
/*      */   public String getEvaluation(String apiUrl, String apiKey, String contexte) {
/*      */     try {
/*  300 */       String prompt = "Tu es un analyste stratÃ©gique expert. Analyse les donnÃ©es du tableau ci-dessous et fournis une analyse stratÃ©gique destinÃ©e aux dirigeants. ";
/*  301 */       prompt = prompt + "Identifie les insights pertinents, les opportunitÃ©s, les risques et propose des recommandations actionnables. ";
/*  302 */       prompt = prompt + "Sois bref, clair et complet. Retourne uniquement l'analyse, sans mentionner de titre ni d'en-tÃªte.";
/*  303 */       prompt = prompt + contexte;
/*  304 */       String reponse = ChatBot.callGenerativeAI(prompt, apiUrl, apiKey);
/*  305 */       return reponse;
/*  306 */     } catch (Exception e) {
/*      */       
/*  308 */       e.printStackTrace();
/*      */       
/*  310 */       return "";
/*      */     } 
/*      */   } public static String reformatPageContent(String pageContent) {
/*  313 */     return pageContent.replaceAll("\"", "").replaceAll("'", "").replaceAll("\\n", " ").replaceAll("\\t", " ").replaceAll("\\r", " ");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtmlWithEvaluation(String apiUrl, String apiKey, String title, String contexte) {
/*      */     try {
/*  321 */       String safeTitle = ((getTitre() != null) ? getTitre() : title).replace("`", "\\`");
/*  322 */       String safeContexte = (contexte != null) ? contexte.replace("`", "\\`") : "";
/*  323 */       String safeApiUrl = (apiUrl != null) ? apiUrl : "";
/*      */       
/*  325 */       StringBuilder html = new StringBuilder();
/*      */ 
/*      */       
/*  328 */       html.append("<style>");
/*  329 */       html.append(".ai-card-interpretation { background-color: var(--Primaire-blue-050); border-radius: 12px; padding: 20px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); margin-top: 15px; margin-bottom: 25px; border: 1px solid #e0e0e0; display: none; opacity: 0; transition: opacity 0.5s ease-in-out; }");
/*  330 */       html.append(".ai-header-toggle { display: flex; justify-content: space-between; align-items: center; cursor: pointer; user-select: none; }");
/*  331 */       html.append(".ai-header-toggle:hover .ai-title-text { color: #3b71ca; }");
/*  332 */       html.append(".skeleton-line { height: 14px; background: linear-gradient(90deg, #f0f0f0 25%, #e0e0e0 50%, #f0f0f0 75%); background-size: 200% 100%; animation: shimmer 1.5s infinite; border-radius: 4px; margin-bottom: 12px; }");
/*  333 */       html.append("@keyframes shimmer { 0% { background-position: 200% 0; } 100% { background-position: -200% 0; } }");
/*  334 */       html.append(".btn-ai-action { display: inline-flex; align-items: center; gap: 8px; font-family: inherit; font-size: 14px; font-weight: 500; border: none; cursor: pointer; transition: all 0.3s ease;}");
/*  335 */       html.append(".btn-ai-solid { background-color: #3b71ca; color: white; padding: 10px 24px; border-radius: 50px; }");
/*  336 */       html.append(".btn-ai-solid:hover { background-color: #2b5bad; }");
/*  337 */       html.append(".btn-ai-ghost { background-color: transparent; color: #333; }");
/*  338 */       html.append(".ai-icon-circle { display: inline-flex; align-items: center; justify-content: center; width: 32px; height: 32px; background-color: #3b71ca; color: white; border-radius: 50%; }");
/*  339 */       html.append("@keyframes spin-slow { 100% { transform: rotate(360deg); } }");
/*      */ 
/*      */ 
/*      */       
/*  343 */       html.append(".text-shimmer-black-white { background: linear-gradient(90deg, #000000 20%, #ffffff 50%, #000000 80%); background-size: 200% auto; color: transparent; -webkit-background-clip: text; background-clip: text; animation: shimmer-text 2s linear infinite; font-weight: 600; }");
/*  344 */       html.append("@keyframes shimmer-text { to { background-position: 200% center; } }");
/*  345 */       html.append("</style>");
/*      */ 
/*      */       
/*  348 */       html.append("<div id=\"aiButtonContainer\">");
/*  349 */       html.append("  <button id=\"aiTriggerBtn\" class=\"btn-ai-action btn-ai-solid btn btn-primary btn-small\" type=\"button\" data-state=\"ready\">");
/*  350 */       html.append("    <i class=\"material-symbols-rounded\">auto_awesome</i> <span>Analyser la page</span>");
/*  351 */       html.append("  </button>");
/*  352 */       html.append("</div>");
/*      */ 
/*      */       
/*  355 */       html.append("<div id=\"aiContainer\" class=\"ai-card-interpretation\">");
/*  356 */       html.append("  <div class=\"ai-header-toggle\" onclick=\"toggleAiContent()\">");
/*  357 */       html.append("    <div style=\"font-weight:600; font-size: 18px; color: #202124; display: flex; align-items: center; gap: 8px;\" class=\"ai-title-text\">");
/*  358 */       html.append("      <i class=\"material-symbols-rounded\" style=\"color: #3b71ca; font-size: 24px;\">auto_awesome</i>");
/*  359 */       html.append("    </div>");
/*  360 */       html.append("  </div>");
/*  361 */       html.append("  <div id=\"aiBody\" style=\"margin-top: 20px; overflow: hidden; display: block;\">");
/*  362 */       html.append("    <div id=\"aiPlaceholder\">");
/*  363 */       html.append("      <div class=\"skeleton-line\" style=\"width: 90%;\"></div>");
/*  364 */       html.append("      <div class=\"skeleton-line\" style=\"width: 75%;\"></div>");
/*  365 */       html.append("      <div class=\"skeleton-line\" style=\"width: 95%;\"></div>");
/*  366 */       html.append("    </div>");
/*  367 */       html.append("    <div id=\"aiContent\" style=\"display: none; line-height: 1.6; color: var(--Text-primary);\"></div>");
/*  368 */       html.append("  </div>");
/*  369 */       html.append("</div>");
/*      */ 
/*      */       
/*  372 */       html.append("<script>");
/*  373 */       html.append("document.addEventListener('DOMContentLoaded', function() {");
/*  374 */       html.append("    const btn = document.getElementById('aiTriggerBtn');");
/*  375 */       html.append("    const aiCard = document.getElementById('aiContainer');");
/*  376 */       html.append("    const placeholder = document.getElementById('aiPlaceholder');");
/*  377 */       html.append("    const contentBox = document.getElementById('aiContent');");
/*      */ 
/*      */       
/*  380 */       html.append("    const jsTitle = `").append(safeTitle).append("`;");
/*  381 */       html.append("    const jsContexte = `").append(safeContexte).append("`;");
/*  382 */       html.append("    const jsApiUrl = `").append(safeApiUrl).append("`;");
/*  383 */       html.append("    const jsApiKey = `").append(apiKey).append("`;");
/*      */ 
/*      */       
/*  386 */       html.append("    const targetBtn = document.querySelector('.btn-secondary.btn-bg-white.btn.btn-small.filtre-btn');");
/*  387 */       html.append("    if(targetBtn) {");
/*  388 */       html.append("        document.getElementById('aiButtonContainer').style.display = 'flex';");
/*  389 */       html.append("        document.getElementById('aiButtonContainer').style.marginLeft = '8px';");
/*  390 */       html.append("        document.getElementById('aiButtonContainer').style.alignItems = 'center';");
/*  391 */       html.append("        targetBtn.insertAdjacentElement('afterend', document.getElementById('aiButtonContainer'));");
/*  392 */       html.append("    }");
/*      */ 
/*      */       
/*  395 */       html.append("    const selectnonee = document.querySelector('.box #selectnonee');");
/*  396 */       html.append("    if(selectnonee) {");
/*  397 */       html.append("        const boxDiv = selectnonee.closest('.box');");
/*  398 */       html.append("        if(boxDiv && boxDiv.parentNode) {");
/*  399 */       html.append("            boxDiv.parentNode.insertBefore(aiCard, boxDiv);");
/*  400 */       html.append("        }");
/*  401 */       html.append("    }");
/*      */ 
/*      */       
/*  404 */       html.append("    function typeWriterHTML(htmlString, elementId, speed) {");
/*  405 */       html.append("        const el = document.getElementById(elementId); el.innerHTML = '';");
/*  406 */       html.append("        let i = 0; let isTag = false; let textToDisplay = '';");
/*  407 */       html.append("        function type() {");
/*  408 */       html.append("            if (i < htmlString.length) {");
/*  409 */       html.append("                let char = htmlString.charAt(i);");
/*  410 */       html.append("                if (char === '<') isTag = true;");
/*  411 */       html.append("                textToDisplay += char; el.innerHTML = textToDisplay;");
/*  412 */       html.append("                i++;");
/*  413 */       html.append("                if (isTag) { if (char === '>') isTag = false; type(); } ");
/*  414 */       html.append("                else { setTimeout(type, speed); }");
/*  415 */       html.append("            }");
/*  416 */       html.append("        }");
/*  417 */       html.append("        type();");
/*  418 */       html.append("    }");
/*      */ 
/*      */       
/*  421 */       html.append("    btn.addEventListener('click', async function() {");
/*  422 */       html.append("        const state = this.getAttribute('data-state');");
/*      */       
/*  424 */       html.append("        if (state === 'ready') {");
/*      */ 
/*      */       
/*  427 */       html.append("            this.className = 'btn-ai-action btn-ai-ghost';");
/*      */       
/*  429 */       html.append("            this.innerHTML = '<span class=\"ai-icon-circle\" style=\"width: 40px; height: 40px;\"><i class=\"material-symbols-rounded\" >auto_awesome</i></span> <span class=\"text-shimmer-black-white\">Analyse de la page en cours...</span>';");
/*  430 */       html.append("            this.setAttribute('data-state', 'loading');");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  436 */       html.append("const mainTables = document.querySelectorAll('.box #selectnonee');");
/*  437 */       html.append("let tableContent = '';");
/*  438 */       html.append("mainTables.forEach(function(mainTable) {");
/*  439 */       html.append("    tableContent += mainTable.innerText + '\\n';");
/*  440 */       html.append("});");
/*      */       
/*  442 */       html.append("            const promptStr = `Titre: ${jsTitle}\\nContexte: ${jsContexte}\\nDonnÃ©es:\\n${tableContent}`;");
/*      */ 
/*      */       
/*  445 */       html.append("            try {");
/*  446 */       html.append("                const formData = new URLSearchParams();");
/*  447 */       html.append("                formData.append('prompt', promptStr);");
/*  448 */       html.append("                formData.append('apiUrl', jsApiUrl);");
/*  449 */       html.append("                formData.append('apiKey', jsApiKey);");
/*      */ 
/*      */ 
/*      */       
/*  453 */       html.append("                const contextPath = '/' + window.location.pathname.split('/')[1];");
/*  454 */       html.append("                const response = await fetch(contextPath + '/ai-evaluation', {");
/*  455 */       html.append("                    method: 'POST',");
/*  456 */       html.append("                    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },");
/*  457 */       html.append("                    body: formData");
/*  458 */       html.append("                });");
/*      */       
/*  460 */       html.append("                if (!response.ok) throw new Error('Erreur rÃ©seau');");
/*  461 */       html.append("                const responseText = await response.text();");
/*      */ 
/*      */       
/*  464 */       html.append("                btn.innerHTML = '<span class=\"ai-icon-circle\"><i class=\"material-symbols-rounded\">check</i></span> <span>Analyse termin&eacute;e</span>';");
/*      */ 
/*      */       
/*  467 */       html.append("                setTimeout(() => {");
/*  468 */       html.append("                    btn.innerHTML = '<i class=\"material-symbols-rounded\" style=\"color:#3b71ca;\">auto_awesome</i> <span style=\"color:#3b71ca; font-weight:600;\">Masquer analyse IA</span>';");
/*  469 */       html.append("                    btn.setAttribute('data-state', 'show');");
/*      */       
/*  471 */       html.append("                    aiCard.style.display = 'block';");
/*  472 */       html.append("                    setTimeout(() => { aiCard.style.opacity = '1'; }, 10);");
/*  473 */       html.append("                    setTimeout(() => {");
/*  474 */       html.append("                        placeholder.style.display = 'none';");
/*  475 */       html.append("                        contentBox.style.display = 'block';");
/*  476 */       html.append("                        let parsedHTML = responseText;");
/*  477 */       html.append("                        if (typeof marked !== 'undefined') { parsedHTML = marked.parse(responseText); }");
/*  478 */       html.append("                        typeWriterHTML(parsedHTML, 'aiContent', 10);");
/*  479 */       html.append("                    }, 800);");
/*  480 */       html.append("                }, 1000);");
/*      */       
/*  482 */       html.append("            } catch (error) {");
/*  483 */       html.append("                console.error(error);");
/*  484 */       html.append("                btn.className = 'btn-ai-action btn-ai-ghost btn btn-primary btn-small';");
/*  485 */       html.append("                btn.innerHTML = '<i class=\"material-symbols-rounded\" style=\"color:red;\">error</i> <span style=\"color:red;\">Ãchec de l\\'analyse. RÃ©essayer.</span>';");
/*  486 */       html.append("                btn.setAttribute('data-state', 'ready');");
/*  487 */       html.append("            }");
/*      */       
/*  489 */       html.append("        } else if (state === 'show' || state === 'hide') {");
/*  490 */       html.append("            toggleAiContent();");
/*  491 */       html.append("        }");
/*  492 */       html.append("    });");
/*      */ 
/*      */ 
/*      */       
/*  496 */       html.append("    window.toggleAiContent = function() {");
/*  497 */       html.append("        if (aiCard.style.display === 'none' || aiCard.style.opacity === '0') {");
/*  498 */       html.append("            aiCard.style.display = 'block';");
/*  499 */       html.append("            setTimeout(() => { aiCard.style.opacity = '1'; }, 10);");
/*  500 */       html.append("            btn.innerHTML = '<i class=\"material-symbols-rounded\" style=\"color:#3b71ca;\">auto_awesome</i> <span style=\"color:#3b71ca; font-weight:600;\">Afficher analyse IA</span>';");
/*  501 */       html.append("            btn.setAttribute('data-state', 'hide');");
/*  502 */       html.append("        } else {");
/*  503 */       html.append("            aiCard.style.opacity = '0';");
/*  504 */       html.append("            setTimeout(() => { aiCard.style.display = 'none'; }, 500);");
/*  505 */       html.append("            btn.innerHTML = '<i class=\"material-symbols-rounded\" style=\"color:#3b71ca;\">auto_awesome</i> <span style=\"color:#3b71ca; font-weight:600;\">Masquer analyse IA</span>';");
/*  506 */       html.append("            btn.setAttribute('data-state', 'show');");
/*  507 */       html.append("        }");
/*  508 */       html.append("    };");
/*      */       
/*  510 */       html.append("});");
/*  511 */       html.append("</script>");
/*      */       
/*  513 */       return html.toString();
/*      */     }
/*  515 */     catch (Exception e) {
/*  516 */       e.printStackTrace();
/*  517 */       return "<div class=\"alert alert-danger\">Erreur de gÃ©nÃ©ration du composant IA.</div>";
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReq(HttpServletRequest req) {
/*  526 */     this.req = req;
/*  527 */     if (getReq() != null) {
/*  528 */       setPathPage(getReq().getParameter("but"));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public HttpServletRequest getReq() {
/*  536 */     return this.req;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getParamSansNull(String nomP) {
/*  544 */     String temp = getReq().getParameter(Utilitaire.remplacerUnderscore(nomP));
/*  545 */     if (temp != null && temp.compareToIgnoreCase("") != 0) {
/*  546 */       temp = temp.replace("'", "'");
/*  547 */       return temp;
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
/*  564 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getParamSansNull(String nomP, HashMap<String, String> valeurs) {
/*  573 */     String temp = valeurs.get(Utilitaire.remplacerUnderscore(nomP));
/*  574 */     if (temp != null && temp.compareToIgnoreCase("") != 0) {
/*  575 */       return temp;
/*      */     }
/*  577 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getValeurFormulaire() throws Exception {
/*  585 */     Champ[] c = this.formu.getListeChamp();
/*  586 */     for (int i = 0; i < c.length; i++) {
/*      */       String valeurRecup;
/*  588 */       if (c[i].getEstMultiple()) {
/*  589 */         valeurRecup = getParamSansNullMultiple(c[i].getNom());
/*      */       } else {
/*  591 */         valeurRecup = getParamSansNull(c[i].getNom());
/*      */       } 
/*  593 */       c[i].setValeur(valeurRecup);
/*      */     } 
/*  595 */     Champ[] f = this.formu.getChampGroupe();
/*  596 */     if (f != null) {
/*  597 */       for (int j = 0; j < f.length; j++) {
/*  598 */         f[j].setValeur(getParamSansNull(f[j].getNom()));
/*      */       }
/*      */     }
/*  601 */     Champ[] af = this.formu.getChampTableauAff();
/*  602 */     if (af != null) {
/*  603 */       for (int j = 0; j < af.length; j++) {
/*  604 */         af[j].setValeur(getParamSansNull(af[j].getNom()));
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getObjectAvecValeur() throws Exception {
/*  615 */     Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/*  616 */     for (int i = 0; i < tempChamp.length; i++) {
/*  617 */       Field f = tempChamp[i];
/*  618 */       String valeur = getParamSansNull(f.getName());
/*  619 */       if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  620 */         CGenUtil.setValChamp(getBase(), f, valeur);
/*      */       }
/*  622 */       if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*      */       {
/*  624 */         CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*      */       }
/*  626 */       if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/*  627 */         CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*      */       }
/*  629 */       if (f.getType().getName().compareToIgnoreCase("int") == 0 && 
/*  630 */         valeur != null && valeur.compareToIgnoreCase("") != 0) {
/*  631 */         CGenUtil.setValChamp(getBase(), f, new Integer(valeur));
/*      */       }
/*      */       
/*  634 */       if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/*  635 */         CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*      */       }
/*      */     } 
/*  638 */     if (getBase().getEstHistorise()) {
/*  639 */       getBase().setMemo(getParamSansNull("memo"));
/*      */     }
/*  641 */     return getBase();
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getContenuServletWithTiret(String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche, boolean esttiret) throws Exception {
/*  646 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/*  647 */     filtre.setNomTable(nomTable);
/*  648 */     String rekety = "select * from " + nomTable + " where " + nomColoneFiltre + "='" + valeurFiltre + "'";
/*  649 */     ClassMAPTable[] listee = (ClassMAPTable[])CGenUtil.rechercher(filtre, rekety);
/*  650 */     String valeur = "[";
/*  651 */     if (esttiret) {
/*  652 */       valeur = valeur + "{\"id\":\"\",\"valeur\":\"-\"}";
/*  653 */       if (listee.length > 0) valeur = valeur + ","; 
/*      */     } 
/*  655 */     for (int i = 0; i < listee.length; i++) {
/*      */       
/*  657 */       ClassMAPTable to = listee[i];
/*  658 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/*  659 */       String valeurAffiche = (String)CGenUtil.getValeurFieldByMethod(to, nomColAffiche);
/*  660 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\"}";
/*  661 */       if (i < listee.length - 1) valeur = valeur + ","; 
/*      */     } 
/*  663 */     valeur = valeur + "]";
/*  664 */     return "{\"valeure\":" + valeur + "}";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable getObjectAvecValeur(HashMap<String, String> listeValeur) throws Exception {
/*      */     try {
/*  674 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/*  675 */       for (int i = 0; i < tempChamp.length; i++) {
/*  676 */         Field f = tempChamp[i];
/*  677 */         String valeur = getParamSansNull(f.getName(), listeValeur);
/*  678 */         if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  679 */           CGenUtil.setValChamp(getBase(), f, valeur);
/*      */         }
/*  681 */         if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/*  682 */           CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*      */         }
/*  684 */         if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/*  685 */           CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*      */         }
/*  687 */         if (f.getType().getName().compareToIgnoreCase("int") == 0 && 
/*  688 */           valeur != null && valeur.compareToIgnoreCase("") != 0) {
/*  689 */           CGenUtil.setValChamp(getBase(), f, new Integer(valeur));
/*      */         }
/*      */         
/*  692 */         if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/*  693 */           CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*      */         }
/*      */       } 
/*  696 */       return getBase();
/*  697 */     } catch (NumberFormatException n) {
/*  698 */       throw new Exception("format de nombre invalide");
/*  699 */     } catch (Exception e) {
/*  700 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getObjectAvecValeurTableau() throws Exception {
/*  710 */     int nombreLigne = getNombreLigne();
/*  711 */     ClassMAPTable[] liste = new ClassMAPTable[nombreLigne];
/*      */     try {
/*  713 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/*  714 */       int x = 0;
/*  715 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/*  716 */         ClassMAPTable ex = (ClassMAPTable)Class.forName(getBase().getClassName()).newInstance();
/*  717 */         for (int i = 0; i < tempChamp.length; i++) {
/*  718 */           Field f = tempChamp[i];
/*  719 */           String nomChamp = f.getName() + "_" + iLigne;
/*  720 */           String valeur = getParamSansNull(nomChamp);
/*  721 */           if (i == 1 && (valeur == null || valeur.compareTo("") == 0))
/*  722 */             break;  if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  723 */             CGenUtil.setValChamp(ex, f, valeur);
/*      */           }
/*  725 */           if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*      */           {
/*  727 */             CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*      */           }
/*  729 */           if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/*  730 */             CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*      */           }
/*  732 */           if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/*  733 */             if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/*  734 */               CGenUtil.setValChamp(ex, f, new Integer(0));
/*      */             } else {
/*  736 */               CGenUtil.setValChamp(ex, f, new Integer(valeur));
/*      */             } 
/*      */           }
/*  739 */           if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/*  740 */             CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*      */           }
/*  742 */           if (i == 1) x++; 
/*      */         } 
/*  744 */         liste[iLigne] = ex;
/*      */       } 
/*  746 */       ClassMAPTable[] ret = new ClassMAPTable[x];
/*  747 */       for (int j = 0; j < x; j++) {
/*  748 */         ret[j] = liste[j];
/*      */       }
/*  750 */       return ret;
/*  751 */     } catch (NumberFormatException n) {
/*  752 */       throw new Exception("format de nombre invalide");
/*  753 */     } catch (Exception e) {
/*      */       
/*  755 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getValeurFormulaireMultiple() throws Exception {
/*  763 */     Champ[] c = this.formu.getListeChamp();
/*  764 */     for (int i = 0; i < c.length; i++) {
/*  765 */       String valeurRecup = getParamSansNullMultiple(c[i].getNom());
/*  766 */       c[i].setValeur(valeurRecup);
/*      */     } 
/*  768 */     Champ[] f = this.formu.getChampGroupe();
/*  769 */     if (f != null) {
/*  770 */       for (int j = 0; j < f.length; j++) {
/*  771 */         f[j].setValeur(getParamSansNullMultiple(f[j].getNom()));
/*      */       }
/*      */     }
/*  774 */     Champ[] af = this.formu.getChampTableauAff();
/*  775 */     if (af != null) {
/*  776 */       for (int j = 0; j < af.length; j++) {
/*  777 */         af[j].setValeur(getParamSansNullMultiple(af[j].getNom()));
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getParamSansNullMultiple(String nomP) {
/*  788 */     String[] listetemp = getReq().getParameterValues(Utilitaire.remplacerUnderscore(nomP));
/*  789 */     String temp = "";
/*  790 */     if (listetemp != null) {
/*  791 */       temp = listetemp[0];
/*  792 */       for (int i = 1; i < listetemp.length; i++) {
/*  793 */         if (listetemp[i].compareToIgnoreCase("") != 0) {
/*  794 */           temp = temp + "','" + listetemp[i];
/*      */         }
/*      */       } 
/*      */     } 
/*  798 */     if (nomP.compareTo("colonne") == 0 || nomP.compareTo("ordre") == 0) {
/*  799 */       temp = getReq().getParameter(Utilitaire.remplacerUnderscore(nomP));
/*      */     }
/*  801 */     if (temp != null && temp.compareToIgnoreCase("") != 0) {
/*  802 */       return temp;
/*      */     }
/*  804 */     return "";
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
/*      */   public static String getContenuServlet(String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche) throws Exception {
/*  828 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/*  829 */     filtre.setNomTable(nomTable);
/*  830 */     String rekety = "select * from " + nomTable + " where " + nomColoneFiltre + "='" + valeurFiltre + "'";
/*  831 */     ClassMAPTable[] listee = (ClassMAPTable[])CGenUtil.rechercher(filtre, rekety);
/*  832 */     String valeur = "[";
/*  833 */     for (int i = 0; i < listee.length; i++) {
/*      */       
/*  835 */       ClassMAPTable to = listee[i];
/*  836 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/*  837 */       Object val = CGenUtil.getValeurFieldByMethod(to, nomColAffiche);
/*  838 */       String valeurAffiche = val.toString();
/*  839 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\"}";
/*  840 */       if (i < listee.length - 1) valeur = valeur + ","; 
/*      */     } 
/*  842 */     valeur = valeur + "]";
/*  843 */     return "{\"valeure\":" + valeur + "}";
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
/*      */   public static String getContenuServlet(String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche, String nomOrderby, String sensOrderBy, boolean liste) throws Exception {
/*  871 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/*  872 */     filtre.setNomTable(nomTable);
/*  873 */     String rekety = "select * from " + nomTable + " where " + nomColoneFiltre + "='" + valeurFiltre + "' order by " + nomOrderby + " " + sensOrderBy;
/*  874 */     ClassMAPTable[] listee = (ClassMAPTable[])CGenUtil.rechercher(filtre, rekety);
/*  875 */     int taille = listee.length;
/*  876 */     if (!liste) taille = 1; 
/*  877 */     String valeur = "[";
/*  878 */     for (int i = 0; i < taille; i++) {
/*      */       
/*  880 */       ClassMAPTable to = listee[i];
/*  881 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/*  882 */       String valeurAffiche = CGenUtil.getValeurFieldByMethod(to, nomColAffiche).toString();
/*  883 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\"}";
/*  884 */       if (i < taille - 1) valeur = valeur + ","; 
/*      */     } 
/*  886 */     valeur = valeur + "]";
/*  887 */     return "{\"valeure\":" + valeur + "}";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ClassMAPTable[] getObjectAvecValeurTableauUpdate() throws Exception {
/*  897 */     int nombreLigne = getNombreLigne();
/*  898 */     String[] tabIndexe = getTabIndexe();
/*  899 */     if (tabIndexe == null)
/*  900 */       throw new Exception("Vous devez cocher"); 
/*  901 */     ClassMAPTable[] liste = new ClassMAPTable[tabIndexe.length];
/*      */     try {
/*  903 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/*  904 */       int x = 0;
/*  905 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/*  906 */         ClassMAPTable ex = (ClassMAPTable)Class.forName(getBase().getClassName()).newInstance();
/*  907 */         for (int indice = 0; indice < tabIndexe.length; indice++) {
/*  908 */           String ligne = "" + iLigne;
/*  909 */           if (ligne.equals(tabIndexe[indice])) {
/*  910 */             for (int i = 0; i < tempChamp.length; i++) {
/*  911 */               Field f = tempChamp[i];
/*  912 */               String nomChamp = f.getName() + "_" + iLigne;
/*  913 */               String valeur = getParamSansNull(nomChamp);
/*  914 */               if (valeur != null && valeur.compareTo("") != 0) {
/*  915 */                 if (i == 1 && (valeur == null || valeur.compareTo("") == 0))
/*  916 */                   break;  if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  917 */                   CGenUtil.setValChamp(ex, f, valeur);
/*      */                 }
/*  919 */                 if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*      */                 {
/*  921 */                   CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*      */                 }
/*  923 */                 if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/*  924 */                   CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*      */                 }
/*  926 */                 if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/*  927 */                   if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/*  928 */                     CGenUtil.setValChamp(ex, f, new Integer(0));
/*      */                   } else {
/*  930 */                     CGenUtil.setValChamp(ex, f, new Integer(valeur));
/*      */                   } 
/*      */                 }
/*  933 */                 if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/*  934 */                   CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*      */                 }
/*  936 */                 if (i == 1) x++; 
/*      */               } 
/*      */             } 
/*  939 */             liste[indice] = ex;
/*      */           } 
/*      */         } 
/*      */       } 
/*  943 */       ClassMAPTable[] ret = new ClassMAPTable[liste.length];
/*  944 */       for (int j = 0; j < liste.length; j++) {
/*  945 */         ret[j] = liste[j];
/*      */       }
/*  947 */       return ret;
/*  948 */     } catch (NumberFormatException n) {
/*  949 */       throw new Exception("format de nombre invalide");
/*  950 */     } catch (Exception e) {
/*      */       
/*  952 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Page(ClassMAPTable p, HttpServletRequest r, int nombreligne, String[] tabIndexe) {
/*  963 */     setBase(p);
/*  964 */     setReq(r);
/*  965 */     setNombreLigne(nombreligne);
/*  966 */     setTabIndexe(tabIndexe);
/*      */   }
/*      */   
/*      */   public String getModalHtml(String nomDiv) throws Exception {
/*  970 */     String temp = "";
/*  971 */     temp = temp + "<div class=\"modal fade\" id=\"linkModal\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"linkModalLabel\" aria-hidden=\"true\">\r\n  <div style='width:60%;' class=\"modal-dialog modal-dialog-centered\" role=\"dialog\">\r\n    <div style=\"border-radius: 16px;padding:15px;\" class=\"modal-content\">\r\n      <div class=\"modal-body\">\r\n        <div id=\"" + nomDiv + "\">\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </div>\r\n</div>";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  981 */     return temp;
/*      */   }
/*      */   
/*      */   public String getHtmlClavierVisuel() {
/*  985 */     StringBuilder sb = new StringBuilder();
/*  986 */     sb.append("    <div class=\"clavier-container vente-direct-box\" >\n");
/*  987 */     sb.append("        <div class=\"numbers col-md-10 nopadding\">\n");
/*  988 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"7\" >7</button>\n");
/*  989 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"8\" >8</button>\n");
/*  990 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"9\" >9</button>\n");
/*  991 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"4\" >4</button>\n");
/*  992 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"5\" >5</button>\n");
/*  993 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"6\" >6</button>\n");
/*  994 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"1\" >1</button>\n");
/*  995 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"2\" >2</button>\n");
/*  996 */     sb.append("            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"3\" >3</button>\n");
/*  997 */     sb.append("            <button class=\"btn-clavier btn col-md-12 h142pxRegular\" type=\"button\" data-key=\"0\" >0</button>\n");
/*  998 */     sb.append("        </div>\n");
/*  999 */     sb.append("        <div class=\"actions-container col-md-4 nopadding\">\n");
/* 1000 */     sb.append("            <button class=\"btn-clavier btn col-md-12 h142pxRegular delete\" type=\"button\" id=\"deleteBtn2\" ><i class='material-symbols-rounded'>arrow_back_ios</i></button>\n");
/* 1001 */     sb.append("            <button class=\"btn-clavier btn col-md-12 h520pxRegular\" id=\"btnClavierABC\" data-toggle=\"modal\" data-target=\"#clavier-abc\" type=\"button\" >ABC</button>\n");
/* 1002 */     sb.append("        </div>\n");
/* 1003 */     sb.append("    </div>\n");
/* 1004 */     sb.append("    <div class=\"modal fade\" id=\"clavier-abc\" tabindex=\"-1\" role=\"dialog\" aria-labelledby=\"clavier-abc\" aria-hidden=\"true\">\n");
/* 1005 */     sb.append("        <div class=\"modal-dialog clavier\" role=\"document\">\n");
/* 1006 */     sb.append("            <div class=\"modal-content\">\n");
/* 1007 */     sb.append("                <div class=\"modal-body\">\n");
/* 1008 */     sb.append("                    <div class=\"w-100 clavier-abc-container\">\n");
/* 1009 */     sb.append("                        <div class=\"clavier-range\">\n");
/* 1010 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"a\" >A</button>\n");
/* 1011 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"z\" >Z</button>\n");
/* 1012 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"e\" >E</button>\n");
/* 1013 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"r\" >R</button>\n");
/* 1014 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"t\" >T</button>\n");
/* 1015 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"y\" >Y</button>\n");
/* 1016 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"u\" >U</button>\n");
/* 1017 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"i\" >I</button>\n");
/* 1018 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"o\" >O</button>\n");
/* 1019 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"p\" >P</button>\n");
/* 1020 */     sb.append("                        </div>\n");
/* 1021 */     sb.append("                        <div class=\"clavier-range\">\n");
/* 1022 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"q\" >Q</button>\n");
/* 1023 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"s\" >S</button>\n");
/* 1024 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"d\" >D</button>\n");
/* 1025 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"f\" >F</button>\n");
/* 1026 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"g\" >G</button>\n");
/* 1027 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"h\" >H</button>\n");
/* 1028 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"j\" >J</button>\n");
/* 1029 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"k\" >K</button>\n");
/* 1030 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"l\" >L</button>\n");
/* 1031 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"m\" >M</button>\n");
/* 1032 */     sb.append("                        </div>\n");
/* 1033 */     sb.append("                        <div class=\"clavier-range\">\n");
/* 1034 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 btn-primary h235pxBold maj\" type=\"button\" id=\"shiftBtn\" ><i class='material-symbols-rounded'>keyboard_arrow_up</i> </button>\n");
/* 1035 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"w\" >W</button>\n");
/* 1036 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"x\" >X</button>\n");
/* 1037 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"c\" >C</button>\n");
/* 1038 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"v\" >V</button>\n");
/* 1039 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"b\" >B</button>\n");
/* 1040 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular\" type=\"button\" data-key=\"n\" >N</button>\n");
/* 1041 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 h142pxRegular delete\" type=\"button\" id=\"deleteBtn\" ><i class=\"material-symbols-rounded\">arrow_back_ios</i> </button>\n");
/* 1042 */     sb.append("                        </div>\n");
/* 1043 */     sb.append("                        <div class=\"clavier-range\">\n");
/* 1044 */     sb.append("                            <button class=\"btn-clavier btn col-md-3 change-clavier\" data-dismiss=\"modal\" type=\"button\">123</button>\n");
/* 1045 */     sb.append("                            <button class=\"btn-clavier btn w-100 space-touch\" type=\"button\" >Espace</button>\n");
/* 1046 */     sb.append("                        </div>\n");
/* 1047 */     sb.append("                    </div>\n");
/* 1048 */     sb.append("                </div>\n");
/* 1049 */     sb.append("            </div>\n");
/* 1050 */     sb.append("        </div>\n");
/* 1051 */     sb.append("    </div>");
/* 1052 */     return sb.toString();
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Page.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */