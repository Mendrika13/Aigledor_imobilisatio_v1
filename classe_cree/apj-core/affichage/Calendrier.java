/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import java.sql.Date;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.Map;
/*      */ import user.UserEJB;
/*      */ 
/*      */ public class Calendrier {
/*      */   private CalendrierElement[] elements;
/*   13 */   private LinkedHashMap<String, String> legendes = new LinkedHashMap<>(); private String mockEventsData; private String titre;
/*   14 */   private String contextPath = "";
/*      */   
/*      */   public LinkedHashMap<String, String> getLegendes() {
/*   17 */     return this.legendes;
/*      */   }
/*      */   
/*      */   public void setLegendes(LinkedHashMap<String, String> legendes) {
/*   21 */     this.legendes = legendes;
/*      */   }
/*      */   
/*      */   public String getContextPath() {
/*   25 */     return this.contextPath;
/*      */   }
/*      */   
/*      */   public void setContextPath(String contextPath) {
/*   29 */     this.contextPath = contextPath;
/*      */   }
/*      */   
/*      */   public String getTitre() {
/*   33 */     return this.titre;
/*      */   }
/*      */   
/*      */   public void setTitre(String titre) {
/*   37 */     this.titre = titre;
/*      */   }
/*      */   
/*      */   public Calendrier() {}
/*      */   
/*      */   public Calendrier(CalendrierElement[] elements) {
/*   43 */     this.elements = elements;
/*   44 */     if (elements.length != 0) {
/*   45 */       this.contextPath = elements[0].getReq().getContextPath();
/*      */     }
/*      */   }
/*      */   
/*      */   public String getMockEventsData() {
/*   50 */     return this.mockEventsData;
/*      */   }
/*      */   
/*      */   public void setMockEventsData(String mockEventsData) {
/*   54 */     this.mockEventsData = mockEventsData;
/*      */   }
/*      */   
/*      */   public CalendrierElement[] getElements() {
/*   58 */     return this.elements;
/*      */   }
/*      */   
/*      */   public void setElements(CalendrierElement[] elements) {
/*   62 */     this.elements = elements;
/*      */   }
/*      */   
/*      */   public void addLegende(String theme, String libelle) {
/*   66 */     this.legendes.put(theme, libelle);
/*      */   }
/*      */   
/*      */   public LinkedHashMap<String, String> getLegends() {
/*   70 */     return this.legendes;
/*      */   }
/*      */ 
/*      */   
/*      */   private String getLegendesJson() {
/*   75 */     if (this.legendes.isEmpty()) return "{}"; 
/*   76 */     StringBuilder sb = new StringBuilder();
/*   77 */     sb.append("{");
/*   78 */     boolean first = true;
/*   79 */     for (Map.Entry<String, String> entry : this.legendes.entrySet()) {
/*   80 */       if (!first) sb.append(", "); 
/*   81 */       String libelle = ((String)entry.getValue()).replace("\\", "\\\\").replace("\"", "\\\"");
/*   82 */       sb.append("\"").append(entry.getKey()).append("\": \"").append(libelle).append("\"");
/*   83 */       first = false;
/*      */     } 
/*   85 */     sb.append("}");
/*   86 */     return sb.toString();
/*      */   }
/*      */   
/*      */   private String getSousLegendesJson() {
/*   90 */     if (this.elements == null || this.elements.length == 0) return "{}"; 
/*   91 */     StringBuilder sb = new StringBuilder();
/*   92 */     sb.append("{");
/*   93 */     boolean firstGroup = true;
/*   94 */     for (CalendrierElement e : this.elements) {
/*   95 */       if (e.getColStatut() != null && e.getValStatut() != null && e.getAffStatut() != null && e.getCouleurStatut() != null) {
/*   96 */         String coul = e.getCouleur();
/*   97 */         if (coul != null && !coul.isEmpty())
/*   98 */         { if (!firstGroup) sb.append(", "); 
/*   99 */           sb.append("\"").append(coul).append("\": [");
/*  100 */           String[] affStatut = e.getAffStatut();
/*  101 */           String[] couleurStatut = e.getCouleurStatut();
/*  102 */           for (int i = 0; i < affStatut.length; i++) {
/*  103 */             if (i > 0) sb.append(", "); 
/*  104 */             String label = (affStatut[i] == null) ? "" : affStatut[i].replace("\\", "\\\\").replace("\"", "\\\"");
/*  105 */             String coulStatut = (i < couleurStatut.length && couleurStatut[i] != null) ? couleurStatut[i] : "#0284c7";
/*  106 */             sb.append("{\"label\": \"").append(label).append("\", \"couleur\": \"").append(coulStatut).append("\"}");
/*      */           } 
/*  108 */           sb.append("]");
/*  109 */           firstGroup = false; } 
/*      */       } 
/*  111 */     }  sb.append("}");
/*  112 */     return sb.toString();
/*      */   }
/*      */   
/*      */   public void setUtilisateur(UserEJB u) {
/*  116 */     for (CalendrierElement e : this.elements) {
/*  117 */       e.setUtilisateur(u);
/*  118 */       e.setNpp(2147483647);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void creerObjetPage() throws Exception {
/*  123 */     PageRecherche.creerObjetPage((PageRecherche[])this.elements);
/*  124 */     setMockEventsData();
/*      */   }
/*      */   
/*      */   public ClassMAPTable[] getData() {
/*  128 */     int taille = 0;
/*  129 */     for (CalendrierElement e : this.elements) taille += (e.getListe()).length; 
/*  130 */     ClassMAPTable[] data = new ClassMAPTable[taille];
/*  131 */     int index = 0;
/*  132 */     for (CalendrierElement e : this.elements) {
/*  133 */       ClassMAPTable[] liste = e.getListe();
/*  134 */       System.arraycopy(liste, 0, data, index, liste.length);
/*  135 */       index += liste.length;
/*      */     } 
/*  137 */     return data;
/*      */   }
/*      */   
/*      */   public static double heureEnDouble(String heure) {
/*      */     
/*  142 */     try { if (heure == null || !heure.matches("\\d{2}:\\d{2}")) return 0.0D; 
/*  143 */       String[] parties = heure.split(":");
/*  144 */       int heures = Integer.parseInt(parties[0]);
/*  145 */       int minutes = Integer.parseInt(parties[1]);
/*  146 */       if (heures > 23 || minutes > 59) return 0.0D; 
/*  147 */       return heures + minutes / 60.0D; }
/*  148 */     catch (Exception e) { return 0.0D; }
/*      */   
/*      */   }
/*      */   private static Object getValeurFieldByMethod(ClassMAPTable obj, String col) {
/*      */     
/*  153 */     try { Object val = CGenUtil.getValeurFieldByMethod(obj, col);
/*  154 */       return (val == null || "".equals(val.toString())) ? null : val; }
/*  155 */     catch (Exception e) { return null; }
/*      */   
/*      */   }
/*      */   public void setMockEventsData() throws Exception {
/*  159 */     ClassMAPTable[] data = getData();
/*  160 */     if (data == null || data.length == 0) { this.mockEventsData = "[]"; return; }
/*  161 */      StringBuilder json = new StringBuilder();
/*  162 */     json.append("[\n");
/*  163 */     int indice = 0;
/*  164 */     for (CalendrierElement e : this.elements) {
/*  165 */       String colDate = e.getColDate();
/*  166 */       String colTitre = e.getColTitre();
/*  167 */       String colHeure = e.getColHeure();
/*  168 */       String colHeureFin = e.getColHeureFin();
/*  169 */       String nomTable = e.getNomTable();
/*  170 */       String nomClasse = e.getNomClasse();
/*  171 */       if (nomTable == null) nomTable = e.getBase().getNomTable(); 
/*  172 */       if (nomClasse == null) nomClasse = e.getBase().getClassName();
/*      */       
/*  174 */       int taille = indice + (e.getListe()).length;
/*  175 */       for (; indice < taille; indice++) {
/*  176 */         ClassMAPTable obj = data[indice];
/*  177 */         Object idObj = getValeurFieldByMethod(obj, obj.getAttributIDName());
/*  178 */         Object titreObj = getValeurFieldByMethod(obj, colTitre);
/*  179 */         Object datyObj = getValeurFieldByMethod(obj, colDate);
/*  180 */         Object heureObj = (colHeure != null) ? getValeurFieldByMethod(obj, colHeure) : null;
/*  181 */         Object heurefinObj = (colHeureFin != null) ? getValeurFieldByMethod(obj, colHeureFin) : null;
/*      */         
/*  183 */         String id = (idObj != null) ? String.valueOf(idObj) : "";
/*  184 */         String titre = (titreObj != null) ? String.valueOf(titreObj) : "Sans titre";
/*      */         
/*  186 */         String statut = "";
/*  187 */         String statutLabel = "";
/*  188 */         if (e.getColStatut() != null && e.getValStatut() != null && e.getAffStatut() != null && e.getCouleurStatut() != null) {
/*  189 */           Object colStatutObj = getValeurFieldByMethod(obj, e.getColStatut());
/*  190 */           String valStatut = String.valueOf(colStatutObj);
/*  191 */           for (int i = 0; i < (e.getValStatut()).length; i++) {
/*  192 */             if (valStatut.equalsIgnoreCase(e.getValStatut()[i])) {
/*  193 */               statut = e.getCouleurStatut()[i];
/*  194 */               statutLabel = e.getAffStatut()[i].replace("\\", "\\\\").replace("\"", "\\\"");
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  200 */         boolean hasHeure = (heureObj != null && !heureObj.toString().isEmpty());
/*  201 */         String heure = hasHeure ? String.valueOf(heureObj) : "00:00";
/*  202 */         double startHourDouble = hasHeure ? heureEnDouble(heure) : -1.0D;
/*  203 */         boolean allDay = !hasHeure;
/*      */         
/*  205 */         String dateStr = "";
/*  206 */         if (datyObj != null) {
/*  207 */           dateStr = (new SimpleDateFormat("yyyy-MM-dd")).format((Date)datyObj);
/*      */         }
/*      */         
/*  210 */         boolean hasHeureFin = (heurefinObj != null && !heurefinObj.toString().isEmpty());
/*  211 */         String heureFin = hasHeureFin ? String.valueOf(heurefinObj) : "";
/*  212 */         double endHourDouble = -1.0D;
/*  213 */         if (hasHeureFin) {
/*  214 */           endHourDouble = heureEnDouble(heureFin);
/*  215 */         } else if (hasHeure) {
/*  216 */           endHourDouble = startHourDouble + 1.0D;
/*      */         } 
/*      */         
/*  219 */         String couleur = (e.getCouleur() != null && !e.getCouleur().isEmpty()) ? e.getCouleur() : "#0284c7";
/*  220 */         String lien = (e.getLienClick() != null) ? e.getLienClick() : "";
/*  221 */         String description = titre;
/*      */         
/*  223 */         titre = titre.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
/*  224 */         description = description.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
/*  225 */         lien = lien.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
/*      */         
/*  227 */         json.append("  {\n");
/*  228 */         json.append("    \"id\": \"").append(id).append("\",\n");
/*  229 */         json.append("    \"date\": \"").append(dateStr).append("\",\n");
/*  230 */         json.append("    \"title\": \"").append(titre).append("\",\n");
/*  231 */         json.append("    \"time\": \"").append(heure).append("\",\n");
/*  232 */         json.append("    \"endTime\": \"").append(heureFin).append("\",\n");
/*  233 */         json.append("    \"startHour\": ").append(startHourDouble).append(",\n");
/*  234 */         json.append("    \"endHour\": ").append(endHourDouble).append(",\n");
/*  235 */         json.append("    \"allDay\": ").append(allDay).append(",\n");
/*  236 */         json.append("    \"couleur\": \"").append(couleur).append("\",\n");
/*  237 */         json.append("    \"statut\": \"").append(statut).append("\",\n");
/*  238 */         json.append("    \"statutLabel\": \"").append(statutLabel).append("\",\n");
/*  239 */         json.append("    \"lien\": \"").append(lien).append("\",\n");
/*  240 */         json.append("    \"description\": \"").append(description).append("\",\n");
/*  241 */         json.append("    \"nomTable\": \"").append(nomTable).append("\",\n");
/*  242 */         json.append("    \"nomClasse\": \"").append(nomClasse).append("\",\n");
/*  243 */         json.append("    \"colDate\": \"").append(colDate).append("\",\n");
/*  244 */         json.append("    \"colHeure\": \"").append((colHeure != null) ? colHeure : "").append("\",\n");
/*  245 */         json.append("    \"colHeureFin\": \"").append((colHeureFin != null) ? colHeureFin : "").append("\",\n");
/*  246 */         json.append("    \"lienClick\": \"").append(lien).append("\"\n");
/*  247 */         json.append("  }");
/*  248 */         if (indice < data.length - 1) json.append(","); 
/*  249 */         json.append("\n");
/*      */       } 
/*      */     } 
/*  252 */     json.append("]");
/*  253 */     this.mockEventsData = json.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() {
/*  260 */     StringBuilder sb = new StringBuilder();
/*  261 */     sb.append("<div class=\"app-container\">\n");
/*  262 */     sb.append("    <header class=\"calendar-header\">\n");
/*  263 */     sb.append("        <div class=\"header-left\">\n");
/*  264 */     sb.append("            <h1 id=\"header-title\"></h1>\n");
/*  265 */     sb.append("            <p id=\"header-subtitle\"></p>\n");
/*  266 */     sb.append("        </div>\n");
/*  267 */     sb.append("        <div class=\"header-right\">\n");
/*  268 */     sb.append("            <div class=\"nav-arrows\">\n");
/*  269 */     sb.append("                <button class=\"icon-btn\" id=\"prevPeriodBtn\"><span class=\"material-symbols-rounded\">chevron_left</span></button>\n");
/*  270 */     sb.append("                <button class=\"icon-btn\" id=\"nextPeriodBtn\"><span class=\"material-symbols-rounded\">chevron_right</span></button>\n");
/*  271 */     sb.append("            </div>\n");
/*  272 */     sb.append("            <div class=\"view-toggles\">\n");
/*  273 */     sb.append("                <button class=\"toggle-btn\" data-view=\"day\">Jour</button>\n");
/*  274 */     sb.append("                <button class=\"toggle-btn active\" data-view=\"week\">Semaine</button>\n");
/*  275 */     sb.append("                <button class=\"toggle-btn\" data-view=\"month\">Mois</button>\n");
/*  276 */     sb.append("            </div>\n");
/*  277 */     sb.append("            <button class=\"today-btn\" id=\"goTodayBtn\">Aujourd'hui</button>\n");
/*  278 */     sb.append("            <div class=\"date-picker-wrapper\">\n");
/*  279 */     sb.append("                <button class=\"today-btn flex-btn\" id=\"datePickerBtn\">\n");
/*  280 */     sb.append("                    <span class=\"material-symbols-rounded\" style=\"font-size: 18px;\">calendar_month</span>\n");
/*  281 */     sb.append("                    <span id=\"datePickerText\"></span>\n");
/*  282 */     sb.append("                </button>\n");
/*  283 */     sb.append("                <div class=\"date-picker-popover\" id=\"datePickerPopover\">\n");
/*  284 */     sb.append("                    <div class=\"dp-header\">\n");
/*  285 */     sb.append("                        <button id=\"dpPrevMonth\"><span class=\"material-symbols-rounded\">chevron_left</span></button>\n");
/*  286 */     sb.append("                        <span id=\"dpMonthYear\"></span>\n");
/*  287 */     sb.append("                        <button id=\"dpNextMonth\"><span class=\"material-symbols-rounded\">chevron_right</span></button>\n");
/*  288 */     sb.append("                    </div>\n");
/*  289 */     sb.append("                    <div class=\"dp-weekdays\"><span>Lu</span><span>Ma</span><span>Me</span><span>Je</span><span>Ve</span><span>Sa</span><span>Di</span></div>\n");
/*  290 */     sb.append("                    <div class=\"dp-days-grid\" id=\"dpDaysGrid\"></div>\n");
/*  291 */     sb.append("                </div>\n");
/*  292 */     sb.append("            </div>\n");
/*  293 */     sb.append("        </div>\n");
/*  294 */     sb.append("    </header>\n");
/*  295 */     sb.append("    <div class=\"calendar-legend\" id=\"calendarLegend\"></div>\n");
/*  296 */     sb.append("    <div class=\"calendar-wrapper\" id=\"calendarWrapper\"></div>\n");
/*  297 */     sb.append("</div>\n");
/*      */ 
/*      */     
/*  300 */     sb.append("<div class=\"events-tooltip\" id=\"calendarEventsTooltip\" role=\"dialog\" aria-label=\"ÃvÃ©nements du jour\" hidden></div>\n");
/*      */     
/*  302 */     sb.append("<div class=\"modal-overlay\" id=\"eventModalOverlay\">\n");
/*  303 */     sb.append("    <div class=\"event-modal\">\n");
/*  304 */     sb.append("        <button class=\"modal-close-btn\" id=\"closeModalBtn\"><span class=\"material-symbols-rounded\">close</span></button>\n");
/*  305 */     sb.append("        <h2 class=\"modal-title\" id=\"modalTitle\"></h2>\n");
/*  306 */     sb.append("        <div class=\"modal-meta\">\n");
/*  307 */     sb.append("            <div class=\"meta-item\"><span class=\"meta-icon material-symbols-rounded\">event</span><span id=\"modalDate\"></span></div>\n");
/*  308 */     sb.append("            <div class=\"meta-item\"><span class=\"meta-icon material-symbols-rounded\">schedule</span><span id=\"modalTime\"></span></div>\n");
/*  309 */     sb.append("        </div>\n");
/*  310 */     sb.append("    </div>\n");
/*  311 */     sb.append("</div>\n");
/*      */     
/*  313 */     sb.append("<div class=\"dnd-toast\" id=\"dndToast\"></div>\n");
/*  314 */     sb.append("<div class=\"modal fade\" id=\"linkModal\" role=\"dialog\" aria-labelledby=\"linkModalLabel\" aria-hidden=\"true\">\n");
/*  315 */     sb.append("  <div style=\"width:60%;background:transparent;\" class=\"modal-dialog modal-dialog-centered\" role=\"dialog\">\n");
/*  316 */     sb.append("    <div style=\"border-radius: 16px;padding:15px;overflow-y:auto;height:80vh\" class=\"modal-content\">\n");
/*  317 */     sb.append("      <div class=\"modal-body\">\n");
/*  318 */     sb.append("       <div id=\"modalContent\"></div>\n");
/*  319 */     sb.append("    </div>\n");
/*  320 */     sb.append("   </div>\n");
/*  321 */     sb.append("  </div>\n");
/*  322 */     sb.append("</div>\n");
/*      */     
/*  324 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getJs() {
/*  331 */     StringBuilder sb = new StringBuilder();
/*      */ 
/*      */     
/*  334 */     sb.append("<style>\n");
/*  335 */     sb.append("  .allday-cell {\n");
/*  336 */     sb.append("      min-height: 38px;\n");
/*  337 */     sb.append("      border: 1px dashed transparent;\n");
/*  338 */     sb.append("      border-right: 1px solid var(--border-color);\n");
/*  339 */     sb.append("      transition: all 0.2s ease;\n");
/*  340 */     sb.append("  }\n");
/*  341 */     sb.append("  body.dnd-active .allday-cell {\n");
/*  342 */     sb.append("      border-color: #cbd5e1;\n");
/*  343 */     sb.append("      background-color: #f8fafc;\n");
/*  344 */     sb.append("  }\n");
/*  345 */     sb.append("  .allday-cell.dnd-over {\n");
/*  346 */     sb.append("      border-color: #0284c7 !important;\n");
/*  347 */     sb.append("      background-color: rgba(2, 132, 199, 0.1) !important;\n");
/*  348 */     sb.append("  }\n");
/*  349 */     sb.append("  #calendarEventsTooltip.events-tooltip {\n");
/*  350 */     sb.append("      position: fixed; bottom: auto; left: 0; transform: none;\n");
/*  351 */     sb.append("      visibility: visible; opacity: 1; z-index: 1040;\n");
/*  352 */     sb.append("      box-sizing: border-box; width: 340px; max-width: calc(100vw - 20px);\n");
/*  353 */     sb.append("      max-height: min(420px, calc(100vh - 20px)); overflow-y: auto;\n");
/*  354 */     sb.append("      margin: 0; padding: 12px; display: flex; flex-direction: column; gap: 6px;\n");
/*  355 */     sb.append("  }\n");
/*  356 */     sb.append("  #calendarEventsTooltip[hidden] { display: none; }\n");
/*  357 */     sb.append("  #calendarEventsTooltip.events-tooltip::after { display: none; }\n");
/*  358 */     sb.append("  #calendarEventsTooltip .month-event { flex: none; width: 100%; box-sizing: border-box; cursor: pointer; }\n");
/*  359 */     sb.append("  #calendarEventsTooltip .tooltip-heading { font-size: 12px; font-weight: 700; margin-bottom: 4px; }\n");
/*  360 */     sb.append("  .more-events-container button.more-events, .allday-cell button.more-events { border: 0; background: none; padding: 0; font-family: inherit; font-size: 11px; text-align: left; align-self: flex-start; }\n");
/*  361 */     sb.append("  .month-event .event-card-inner { min-width: 0; align-items: center; }\n");
/*  362 */     sb.append("  .month-event .event-card-body { min-width: 0; flex: 1; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }\n");
/*  363 */     sb.append("  .month-event .statut-tag { flex-shrink: 0; white-space: nowrap; }\n");
/*  364 */     sb.append("  .allday-label { border-top: 1px solid var(--border-color); border-bottom: 1px solid var(--border-color); border-right: 1px solid var(--border-color); padding: 6px 2px; }\n");
/*  365 */     sb.append("  .allday-cell { display: flex; flex-direction: column; gap: 4px; padding: 5px; min-width: 0; border: 1px solid var(--border-color); border-left: 0; }\n");
/*  366 */     sb.append("  .allday-cell .month-event { flex: none; min-width: 0; }\n");
/*  367 */     sb.append("  .day-view .allday-cell { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 6px; align-content: start; }\n");
/*  368 */     sb.append("  .day-view .allday-cell .month-event { width: 100%; box-sizing: border-box; }\n");
/*  369 */     sb.append("</style>\n\n");
/*      */     
/*  371 */     sb.append("<script>\n");
/*      */ 
/*      */     
/*  374 */     sb.append("const CalendarConfig = {\n");
/*  375 */     sb.append("    nomTable:  '',\n");
/*  376 */     sb.append("    nomClasse: '',\n");
/*  377 */     sb.append("    legendes: ").append(getLegendesJson()).append(",\n");
/*  378 */     sb.append("    sousLegendes: ").append(getSousLegendesJson()).append("\n");
/*  379 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  382 */     sb.append("const CalendarUtils = {\n");
/*  383 */     sb.append("    toYMD: (date) => `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`,\n");
/*  384 */     sb.append("    getMonday: (d) => { const date = new Date(d); const day = date.getDay(); const diff = date.getDate() - day + (day === 0 ? -6 : 1); return new Date(date.setDate(diff)); },\n");
/*  385 */     sb.append("    getWeekNumber: (d) => { const date = new Date(d.getTime()); date.setHours(0,0,0,0); date.setDate(date.getDate() + 3 - (date.getDay() + 6) % 7); const week1 = new Date(date.getFullYear(), 0, 4); return 1 + Math.round(((date.getTime() - week1.getTime()) / 86400000 - 3 + (week1.getDay() + 6) % 7) / 7); },\n");
/*  386 */     sb.append("    roundToHalfHour: (decimalHour) => Math.round(decimalHour * 2) / 2,\n");
/*  387 */     sb.append("    decimalToHHMM: (decimal) => {\n");
/*  388 */     sb.append("        const clamped = Math.max(0, Math.min(23.983, decimal));\n");
/*  389 */     sb.append("        const h = Math.floor(clamped);\n");
/*  390 */     sb.append("        const m = Math.round((clamped - h) * 60);\n");
/*  391 */     sb.append("        return `${String(h).padStart(2,'0')}:${String(m).padStart(2,'0')}`;\n");
/*  392 */     sb.append("    },\n");
/*  393 */     sb.append("    HHMMtoDecimal: (hhmm) => {\n");
/*  394 */     sb.append("        if (!hhmm || !hhmm.match(/^\\d{2}:\\d{2}$/)) return 0;\n");
/*  395 */     sb.append("        const [h, m] = hhmm.split(':').map(Number);\n");
/*  396 */     sb.append("        return h + m / 60;\n");
/*  397 */     sb.append("    }\n");
/*  398 */     sb.append("};\n\n");
/*      */     
/*  400 */     sb.append("function hexToRgba(hex, alpha) {\n");
/*  401 */     sb.append("    hex = hex.replace('#','');\n");
/*  402 */     sb.append("    if (hex.length === 3) hex = hex.split('').map(c=>c+c).join('');\n");
/*  403 */     sb.append("    const n = parseInt(hex,16);\n");
/*  404 */     sb.append("    return `rgba(${(n>>16)&255},${(n>>8)&255},${n&255},${alpha})`;\n");
/*  405 */     sb.append("}\n\n");
/*      */     
/*  407 */     sb.append("function isEventVisible(event) {\n");
/*  408 */     sb.append("    if (CalendarState.couleursDesactivees.has(event.couleur)) return false;\n");
/*  409 */     sb.append("    if (event.statut) {\n");
/*  410 */     sb.append("        const key = event.couleur + '::' + event.statut;\n");
/*  411 */     sb.append("        if (CalendarState.statutsDesactives.has(key)) return false;\n");
/*  412 */     sb.append("    }\n");
/*  413 */     sb.append("    return true;\n");
/*  414 */     sb.append("}\n\n");
/*      */ 
/*      */     
/*  417 */     sb.append("const CalendarState = {\n");
/*  418 */     sb.append("    events: ").append(getMockEventsData()).append(",\n");
/*  419 */     sb.append("    couleursDesactivees: new Set(),\n");
/*  420 */     sb.append("    statutsDesactives: new Set(),\n");
/*  421 */     sb.append("    currentView: 'month',\n");
/*  422 */     sb.append("    selectedDate: new Date(),\n");
/*  423 */     sb.append("    dpDate: new Date(),\n");
/*  424 */     sb.append("    isSaving: false,\n");
/*  425 */     sb.append("    monthNames:['Janvier','F\\u00e9vrier','Mars','Avril','Mai','Juin','Juillet','Ao\\u00fbt','Septembre','Octobre','Novembre','D\\u00e9cembre'],\n");
/*  426 */     sb.append("    monthNamesShort:['Jan','F\\u00e9v','Mar','Avr','Mai','Juin','Juil','Ao\\u00fbt','Sep','Oct','Nov','D\\u00e9c'],\n");
/*  427 */     sb.append("    daysOfWeek:['Lundi','Mardi','Mercredi','Jeudi','Vendredi','Samedi','Dimanche'],\n");
/*  428 */     sb.append("    navigate: function(direction) {\n");
/*  429 */     sb.append("        if (this.currentView === 'day') this.selectedDate.setDate(this.selectedDate.getDate() + direction);\n");
/*  430 */     sb.append("        else if (this.currentView === 'week') this.selectedDate.setDate(this.selectedDate.getDate() + (direction * 7));\n");
/*  431 */     sb.append("        else if (this.currentView === 'month') {\n");
/*  432 */     sb.append("            const targetMonth = this.selectedDate.getMonth() + direction;\n");
/*  433 */     sb.append("            const expectedMonth = (targetMonth % 12 + 12) % 12;\n");
/*  434 */     sb.append("            this.selectedDate.setMonth(targetMonth);\n");
/*  435 */     sb.append("            if (this.selectedDate.getMonth() !== expectedMonth) this.selectedDate.setDate(0);\n");
/*  436 */     sb.append("        }\n");
/*  437 */     sb.append("    }\n");
/*  438 */     sb.append("};\n\n");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  443 */     sb.append("const DragDropManager = {\n");
/*  444 */     sb.append("    dragging: null,\n");
/*  445 */     sb.append("    ghost: null,\n");
/*  446 */     sb.append("    offsetY: 0,\n");
/*  447 */     sb.append("    lastOverCol: null,\n");
/*  448 */     sb.append("    timeIndicator: null,\n");
/*  449 */     sb.append("    resizing: null,\n");
/*  450 */     sb.append("    justDragged: false,\n");
/*  451 */     sb.append("\n");
/*      */     
/*  453 */     sb.append("    showToast: function(message, type) {\n");
/*  454 */     sb.append("        const toast = document.getElementById('dndToast');\n");
/*  455 */     sb.append("        toast.textContent = message;\n");
/*  456 */     sb.append("        toast.className = 'dnd-toast ' + (type || '');\n");
/*  457 */     sb.append("        void toast.offsetWidth;\n");
/*  458 */     sb.append("        toast.classList.add('show');\n");
/*  459 */     sb.append("        clearTimeout(this._toastTimer);\n");
/*  460 */     sb.append("        this._toastTimer = setTimeout(() => toast.classList.remove('show'), 3000);\n");
/*  461 */     sb.append("    },\n");
/*  462 */     sb.append("\n");
/*      */     
/*  464 */     sb.append("    createGhost: function(title, couleur) {\n");
/*  465 */     sb.append("        const ghost = document.createElement('div');\n");
/*  466 */     sb.append("        ghost.className = 'dnd-ghost';\n");
/*  467 */     sb.append("        ghost.style.backgroundColor = hexToRgba(couleur, 0.07);\n");
/*  468 */     sb.append("        ghost.style.color = couleur;\n");
/*  469 */     sb.append("        ghost.style.borderLeft = '3px solid ' + couleur;\n");
/*  470 */     sb.append("        ghost.textContent = title;\n");
/*  471 */     sb.append("        document.body.appendChild(ghost);\n");
/*  472 */     sb.append("        this.ghost = ghost;\n");
/*  473 */     sb.append("    },\n");
/*      */     
/*  475 */     sb.append("    removeGhost: function() {\n");
/*  476 */     sb.append("        if (this.ghost) { this.ghost.remove(); this.ghost = null; }\n");
/*  477 */     sb.append("    },\n");
/*  478 */     sb.append("\n");
/*      */     
/*  480 */     sb.append("    moveGhost: function(clientX, clientY) {\n");
/*  481 */     sb.append("        if (!this.ghost) return;\n");
/*  482 */     sb.append("        this.ghost.style.left = (clientX + 14) + 'px';\n");
/*  483 */     sb.append("        this.ghost.style.top  = (clientY - 10) + 'px';\n");
/*  484 */     sb.append("    },\n");
/*  485 */     sb.append("\n");
/*      */     
/*  487 */     sb.append("    removeTimeIndicator: function() {\n");
/*  488 */     sb.append("        if (this.timeIndicator) { this.timeIndicator.remove(); this.timeIndicator = null; }\n");
/*  489 */     sb.append("    },\n");
/*  490 */     sb.append("\n");
/*      */     
/*  492 */     sb.append("    clearDndOver: function() {\n");
/*  493 */     sb.append("        document.querySelectorAll('.dnd-over').forEach(el => el.classList.remove('dnd-over'));\n");
/*  494 */     sb.append("    },\n");
/*  495 */     sb.append("\n");
/*      */ 
/*      */     
/*  498 */     sb.append("    saveToServer: function(eventObj, newDate, newHeure, newStartHour, onSuccess, onError) {\n");
/*  499 */     sb.append("        if (CalendarState.isSaving) return;\n");
/*  500 */     sb.append("        CalendarState.isSaving = true;\n");
/*  501 */     sb.append("        document.body.classList.add('calendar-loading');\n");
/*  502 */     sb.append("        const params = new URLSearchParams({\n");
/*  503 */     sb.append("            id:          eventObj.id,\n");
/*  504 */     sb.append("            nomTable:    eventObj.nomTable,\n");
/*  505 */     sb.append("            nomClasse:   eventObj.nomClasse,\n");
/*  506 */     sb.append("            colDate:     eventObj.colDate,\n");
/*  507 */     sb.append("            colHeure:    eventObj.colHeure,\n");
/*  508 */     sb.append("            daty:        newDate,\n");
/*  509 */     sb.append("            heure:       newHeure,\n");
/*  510 */     sb.append("            startHour:   String(newStartHour),\n");
/*  511 */     sb.append("            colHeureFin: eventObj.colHeureFin || '',\n");
/*  512 */     sb.append("            heureFin:    eventObj.endTime || ''\n");
/*  513 */     sb.append("        });\n");
/*  514 */     sb.append("        fetch('").append(this.contextPath).append("/calendrier', {\n");
/*  515 */     sb.append("            method: 'POST',\n");
/*  516 */     sb.append("            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },\n");
/*  517 */     sb.append("            body: params.toString()\n");
/*  518 */     sb.append("        })\n");
/*  519 */     sb.append("        .then(res => res.text().then(text => {\n");
/*  520 */     sb.append("            let data;\n");
/*  521 */     sb.append("            try {\n");
/*  522 */     sb.append("                data = JSON.parse(text);\n");
/*  523 */     sb.append("            } catch(parseErr) {\n");
/*  524 */     sb.append("                throw new Error('R\\u00e9ponse serveur invalide (HTTP ' + res.status + '): ' + text.substring(0, 200));\n");
/*  525 */     sb.append("            }\n");
/*  526 */     sb.append("            if (!res.ok) {\n");
/*  527 */     sb.append("                throw new Error(data.message || data.error || ('Erreur serveur HTTP ' + res.status));\n");
/*  528 */     sb.append("            }\n");
/*  529 */     sb.append("            return data;\n");
/*  530 */     sb.append("        }))\n");
/*  531 */     sb.append("        .then(data => {\n");
/*  532 */     sb.append("            CalendarState.isSaving = false;\n");
/*  533 */     sb.append("            document.body.classList.remove('calendar-loading');\n");
/*  534 */     sb.append("            onSuccess(data);\n");
/*  535 */     sb.append("        })\n");
/*  536 */     sb.append("        .catch(err => {\n");
/*  537 */     sb.append("            CalendarState.isSaving = false;\n");
/*  538 */     sb.append("            document.body.classList.remove('calendar-loading');\n");
/*  539 */     sb.append("            onError(err);\n");
/*  540 */     sb.append("        });\n");
/*  541 */     sb.append("    },\n");
/*  542 */     sb.append("\n");
/*      */ 
/*      */     
/*  545 */     sb.append("    applyEventUpdate: function(eventId, newDate, newHeure, newStartHour) {\n");
/*  546 */     sb.append("        const evt = CalendarState.events.find(e => e.id === eventId);\n");
/*  547 */     sb.append("        if (!evt) return null;\n");
/*  548 */     sb.append("        const oldStart = parseFloat(evt.startHour);\n");
/*  549 */     sb.append("        const oldEnd   = parseFloat(evt.endHour);\n");
/*  550 */     sb.append("        const duree    = (oldEnd > oldStart && oldStart >= 0) ? (oldEnd - oldStart) : 1.0;\n");
/*  551 */     sb.append("        const newEndHour = newStartHour + duree;\n");
/*  552 */     sb.append("        if (newEndHour > 24) {\n");
/*  553 */     sb.append("            throw new Error('Impossible : le d\\u00e9placement ferait d\\u00e9passer 23h59.');\n");
/*  554 */     sb.append("        }\n");
/*  555 */     sb.append("        evt.date = newDate;\n");
/*  556 */     sb.append("        evt.time = newHeure;\n");
/*  557 */     sb.append("        evt.startHour = newStartHour;\n");
/*  558 */     sb.append("        evt.endHour = newEndHour;\n");
/*  559 */     sb.append("        evt.endTime = CalendarUtils.decimalToHHMM(newEndHour);\n");
/*  560 */     sb.append("        evt.originalDate = newDate;\n");
/*  561 */     sb.append("        return evt;\n");
/*  562 */     sb.append("    },\n");
/*  563 */     sb.append("\n");
/*      */ 
/*      */     
/*  566 */     sb.append("    onDrop: function(newDate, newStartHour) {\n");
/*  567 */     sb.append("        const self = this;\n");
/*  568 */     sb.append("        const d = this.dragging;\n");
/*  569 */     sb.append("        if (!d) return;\n");
/*  570 */     sb.append("        \n");
/*  571 */     sb.append("        const evtCheck = CalendarState.events.find(e => e.id === d.eventId);\n");
/*  572 */     sb.append("        let roundedHour = CalendarUtils.roundToHalfHour(newStartHour);\n");
/*  573 */     sb.append("        \n");
/*  574 */     sb.append("        // Si l'Ã©vÃ©nement n'a pas de colonne heure, on force l'Ã©tat allDay (-1)\n");
/*  575 */     sb.append("        if (evtCheck && !evtCheck.colHeure) {\n");
/*  576 */     sb.append("            roundedHour = -1;\n");
/*  577 */     sb.append("        }\n");
/*  578 */     sb.append("        \n");
/*  579 */     sb.append("        const newHeure = CalendarUtils.decimalToHHMM(roundedHour);\n");
/*  580 */     sb.append("        if (newDate === d.originalDate && roundedHour === d.originalStartHour) {\n");
/*  581 */     sb.append("            d.element.classList.remove('dragging');\n");
/*  582 */     sb.append("            this.dragging = null;\n");
/*  583 */     sb.append("            return;\n");
/*  584 */     sb.append("        }\n");
/*  585 */     sb.append("        const confirmation = confirm('Confirmer le d\\u00e9placement de cet \\u00e9v\\u00e9nement au ' + newDate + ' \\u00e0 ' + newHeure + ' ?');\n");
/*  586 */     sb.append("        if (!confirmation) {\n");
/*  587 */     sb.append("            d.element.classList.remove('dragging');\n");
/*  588 */     sb.append("            this.dragging = null;\n");
/*  589 */     sb.append("            return;\n");
/*  590 */     sb.append("        }\n");
/*  591 */     sb.append("        let updatedEvent;\n");
/*  592 */     sb.append("        try {\n");
/*  593 */     sb.append("            updatedEvent = this.applyEventUpdate(d.eventId, newDate, newHeure, roundedHour);\n");
/*  594 */     sb.append("        } catch(ex) {\n");
/*  595 */     sb.append("            self.showToast(ex.message, 'error');\n");
/*  596 */     sb.append("            d.element.classList.remove('dragging');\n");
/*  597 */     sb.append("            this.dragging = null;\n");
/*  598 */     sb.append("            return;\n");
/*  599 */     sb.append("        }\n");
/*  600 */     sb.append("        if (!updatedEvent) {\n");
/*  601 */     sb.append("            d.element.classList.remove('dragging');\n");
/*  602 */     sb.append("            this.dragging = null;\n");
/*  603 */     sb.append("            return;\n");
/*  604 */     sb.append("        }\n");
/*  605 */     sb.append("        CalendarUI.renderView();\n");
/*  606 */     sb.append("        this.saveToServer(\n");
/*  607 */     sb.append("            updatedEvent, newDate, newHeure, roundedHour,\n");
/*  608 */     sb.append("            function(data) { self.showToast('\\u00c9v\\u00e8nement d\\u00e9plac\\u00e9 avec succ\\u00e8s', 'success'); },\n");
/*  609 */     sb.append("            function(err) {\n");
/*  610 */     sb.append("                console.error('DnD save error:', err);\n");
/*  611 */     sb.append("                var msg = (err && err.message) ? err.message : String(err);\n");
/*  612 */     sb.append("                self.applyEventUpdate(d.eventId, d.originalDate, d.originalHeure, d.originalStartHour);\n");
/*  613 */     sb.append("                CalendarUI.renderView();\n");
/*  614 */     sb.append("                self.showToast('\\u00c9chec: ' + msg, 'error');\n");
/*  615 */     sb.append("            }\n");
/*  616 */     sb.append("        );\n");
/*  617 */     sb.append("        this.dragging = null;\n");
/*  618 */     sb.append("    },\n");
/*  619 */     sb.append("\n");
/*      */ 
/*      */     
/*  622 */     sb.append("    makeEventDraggable: function(el, eventObj, hourHeight, startHourOffset) {\n");
/*  623 */     sb.append("        const self = this;\n");
/*  624 */     sb.append("        el.setAttribute('draggable', 'false');\n");
/*  625 */     sb.append("        el.addEventListener('mousedown', function(e) {\n");
/*  626 */     sb.append("            if (CalendarState.isSaving) return;\n");
/*  627 */     sb.append("            if (e.button !== 0) return;\n");
/*  628 */     sb.append("            if (e.target.classList.contains('resize-handle')) return;\n");
/*  629 */     sb.append("            \n");
/*  630 */     sb.append("            e.preventDefault();\n");
/*  631 */     sb.append("            e.stopPropagation();\n");
/*  632 */     sb.append("            \n");
/*  633 */     sb.append("            const startX = e.clientX;\n");
/*  634 */     sb.append("            const startY = e.clientY;\n");
/*  635 */     sb.append("            let dragStarted = false;\n");
/*  636 */     sb.append("            \n");
/*  637 */     sb.append("            function onMouseMove(moveEvent) {\n");
/*  638 */     sb.append("                if (!dragStarted) {\n");
/*  639 */     sb.append("                    const dx = moveEvent.clientX - startX;\n");
/*  640 */     sb.append("                    const dy = moveEvent.clientY - startY;\n");
/*  641 */     sb.append("                    if (Math.abs(dx) > 5 || Math.abs(dy) > 5) {\n");
/*  642 */     sb.append("                        dragStarted = true;\n");
/*  643 */     sb.append("                        self.dragging = {\n");
/*  644 */     sb.append("                            eventId:           eventObj.id,\n");
/*  645 */     sb.append("                            originalDate:      eventObj.date,\n");
/*  646 */     sb.append("                            originalHeure:     eventObj.time,\n");
/*  647 */     sb.append("                            originalStartHour: parseFloat(eventObj.startHour),\n");
/*  648 */     sb.append("                            element:           el,\n");
/*  649 */     sb.append("                            hourHeight:        hourHeight || 80,\n");
/*  650 */     sb.append("                            startHourOffset:   startHourOffset || 0\n");
/*  651 */     sb.append("                        };\n");
/*  652 */     sb.append("                        self.offsetY = startY - el.getBoundingClientRect().top;\n");
/*  653 */     sb.append("                        el.classList.add('dragging');\n");
/*  654 */     sb.append("                        document.body.classList.add('dnd-active');\n");
/*  655 */     sb.append("                        self.createGhost(eventObj.title, eventObj.couleur || '#0284c7');\n");
/*  656 */     sb.append("                        self.moveGhost(moveEvent.clientX, moveEvent.clientY);\n");
/*  657 */     sb.append("                    }\n");
/*  658 */     sb.append("                } else {\n");
/*  659 */     sb.append("                    self.moveGhost(moveEvent.clientX, moveEvent.clientY);\n");
/*  660 */     sb.append("                }\n");
/*  661 */     sb.append("            }\n");
/*  662 */     sb.append("            \n");
/*  663 */     sb.append("            function onMouseUp() {\n");
/*  664 */     sb.append("                document.removeEventListener('mousemove', onMouseMove);\n");
/*  665 */     sb.append("                document.removeEventListener('mouseup', onMouseUp);\n");
/*  666 */     sb.append("                \n");
/*  667 */     sb.append("                if (!dragStarted) {\n");
/*  668 */     sb.append("                    const clickEvent = new MouseEvent('click', {\n");
/*  669 */     sb.append("                        bubbles: true,\n");
/*  670 */     sb.append("                        cancelable: true\n");
/*  671 */     sb.append("                    });\n");
/*  672 */     sb.append("                    el.dispatchEvent(clickEvent);\n");
/*  673 */     sb.append("                }\n");
/*  674 */     sb.append("            }\n");
/*  675 */     sb.append("            \n");
/*  676 */     sb.append("            document.addEventListener('mousemove', onMouseMove);\n");
/*  677 */     sb.append("            document.addEventListener('mouseup', onMouseUp);\n");
/*  678 */     sb.append("        });\n");
/*  679 */     sb.append("    },\n");
/*      */ 
/*      */     
/*  682 */     sb.append("    makeEventResizable: function(el, eventObj, col, dateStr, startHourOffset, hourHeight) {\n");
/*  683 */     sb.append("        const self = this;\n");
/*  684 */     sb.append("        const handleTop = document.createElement('div');\n");
/*  685 */     sb.append("        handleTop.className = 'resize-handle resize-handle-top';\n");
/*  686 */     sb.append("        el.appendChild(handleTop);\n");
/*  687 */     sb.append("        const handleBottom = document.createElement('div');\n");
/*  688 */     sb.append("        handleBottom.className = 'resize-handle resize-handle-bottom';\n");
/*  689 */     sb.append("        el.appendChild(handleBottom);\n");
/*  690 */     sb.append("\n");
/*  691 */     sb.append("        function startResize(e, direction) {\n");
/*  692 */     sb.append("            if (CalendarState.isSaving) return;\n");
/*  693 */     sb.append("            if (e.button !== 0) return;\n");
/*  694 */     sb.append("            e.preventDefault();\n");
/*  695 */     sb.append("            e.stopPropagation();\n");
/*  696 */     sb.append("            const colRect = col.getBoundingClientRect();\n");
/*  697 */     sb.append("            self.resizing = {\n");
/*  698 */     sb.append("                eventId:       eventObj.id,\n");
/*  699 */     sb.append("                direction:     direction,\n");
/*  700 */     sb.append("                element:       el,\n");
/*  701 */     sb.append("                colEl:         col,\n");
/*  702 */     sb.append("                colRect:       colRect,\n");
/*  703 */     sb.append("                hourHeight:    hourHeight,\n");
/*  704 */     sb.append("                startHourOffset: startHourOffset,\n");
/*  705 */     sb.append("                origStartHour: parseFloat(eventObj.startHour),\n");
/*  706 */     sb.append("                origEndHour:   parseFloat(eventObj.endHour),\n");
/*  707 */     sb.append("                origTime:      eventObj.time,\n");
/*  708 */     sb.append("                origEndTime:   eventObj.endTime,\n");
/*  709 */     sb.append("                dateStr:       dateStr\n");
/*  710 */     sb.append("            };\n");
/*  711 */     sb.append("            document.body.style.cursor = 'ns-resize';\n");
/*  712 */     sb.append("            document.body.style.userSelect = 'none';\n");
/*  713 */     sb.append("        }\n");
/*  714 */     sb.append("        handleTop.addEventListener('mousedown', (e) => startResize(e, 'top'));\n");
/*  715 */     sb.append("        handleBottom.addEventListener('mousedown', (e) => startResize(e, 'bottom'));\n");
/*  716 */     sb.append("    },\n");
/*  717 */     sb.append("\n");
/*      */     
/*  719 */     sb.append("    bindMonthDrop: function(cell, dateStr) {\n");
/*  720 */     sb.append("        const self = this;\n");
/*  721 */     sb.append("        cell.addEventListener('dragover', function(e) { e.preventDefault(); });\n");
/*  722 */     sb.append("        cell.addEventListener('mouseover', function(e) {\n");
/*  723 */     sb.append("            if (!self.dragging) return;\n");
/*  724 */     sb.append("            self.clearDndOver();\n");
/*  725 */     sb.append("            cell.classList.add('dnd-over');\n");
/*  726 */     sb.append("        });\n");
/*  727 */     sb.append("    },\n");
/*  728 */     sb.append("\n");
/*      */ 
/*      */     
/*  731 */     sb.append("    bindAlldayDrop: function(cell, dateStr) {\n");
/*  732 */     sb.append("        const self = this;\n");
/*  733 */     sb.append("        cell.addEventListener('dragover', function(e) { e.preventDefault(); });\n");
/*  734 */     sb.append("        cell.addEventListener('mouseover', function(e) {\n");
/*  735 */     sb.append("            if (!self.dragging) return;\n");
/*  736 */     sb.append("            self.clearDndOver();\n");
/*  737 */     sb.append("            cell.classList.add('dnd-over');\n");
/*  738 */     sb.append("        });\n");
/*  739 */     sb.append("    },\n");
/*  740 */     sb.append("\n");
/*      */     
/*  742 */     sb.append("    bindTimedDrop: function(col, dateStr, startHour, hourHeight) {\n");
/*  743 */     sb.append("        const self = this;\n");
/*  744 */     sb.append("        col.addEventListener('mouseover', function(e) {\n");
/*  745 */     sb.append("            if (!self.dragging) return;\n");
/*  746 */     sb.append("            self.clearDndOver();\n");
/*  747 */     sb.append("            col.classList.add('dnd-over');\n");
/*  748 */     sb.append("            self.lastOverCol = { col, dateStr, startHour, hourHeight };\n");
/*  749 */     sb.append("        });\n");
/*  750 */     sb.append("        col.addEventListener('mousemove', function(e) {\n");
/*  751 */     sb.append("            if (!self.dragging) return;\n");
/*  752 */     sb.append("            const rect    = col.getBoundingClientRect();\n");
/*  753 */     sb.append("            const relY    = e.clientY - rect.top + col.scrollTop;\n");
/*  754 */     sb.append("            const rawHour = startHour + (relY / hourHeight);\n");
/*  755 */     sb.append("            const rounded = CalendarUtils.roundToHalfHour(rawHour);\n");
/*  756 */     sb.append("            self.removeTimeIndicator();\n");
/*  757 */     sb.append("            const indicator = document.createElement('div');\n");
/*  758 */     sb.append("            indicator.className = 'dnd-time-indicator';\n");
/*  759 */     sb.append("            indicator.style.top = ((rounded - startHour) * hourHeight) + 'px';\n");
/*  760 */     sb.append("            indicator.setAttribute('data-time', CalendarUtils.decimalToHHMM(rounded));\n");
/*  761 */     sb.append("            col.appendChild(indicator);\n");
/*  762 */     sb.append("            self.timeIndicator = indicator;\n");
/*  763 */     sb.append("        });\n");
/*  764 */     sb.append("    },\n");
/*  765 */     sb.append("\n");
/*      */ 
/*      */     
/*  768 */     sb.append("    init: function() {\n");
/*  769 */     sb.append("        const self = this;\n");
/*  770 */     sb.append("        document.addEventListener('mousemove', function(e) {\n");
/*  771 */     sb.append("            if (self.dragging) self.moveGhost(e.clientX, e.clientY);\n");
/*  772 */     sb.append("            if (self.resizing) {\n");
/*  773 */     sb.append("                const r = self.resizing;\n");
/*  774 */     sb.append("                const rect = r.colEl.getBoundingClientRect();\n");
/*  775 */     sb.append("                const relY = e.clientY - rect.top + r.colEl.scrollTop;\n");
/*  776 */     sb.append("                const rawHour = r.startHourOffset + (relY / r.hourHeight);\n");
/*  777 */     sb.append("                const rounded = CalendarUtils.roundToHalfHour(rawHour);\n");
/*  778 */     sb.append("                const evt = CalendarState.events.find(ev => ev.id === r.eventId);\n");
/*  779 */     sb.append("                if (!evt) return;\n");
/*  780 */     sb.append("                if (r.direction === 'bottom') {\n");
/*  781 */     sb.append("                    const newEnd = Math.min(24, Math.max(r.origStartHour + 0.25, rounded));\n");
/*  782 */     sb.append("                    const duration = newEnd - r.origStartHour;\n");
/*  783 */     sb.append("                    r.element.style.height = `${duration * r.hourHeight - 10}px`;\n");
/*  784 */     sb.append("                    const timeLabel = r.element.querySelector('.event-time');\n");
/*  785 */     sb.append("                    if (timeLabel) {\n");
/*  786 */     sb.append("                        timeLabel.textContent = `${evt.time} \\u2013 ${CalendarUtils.decimalToHHMM(newEnd)}`;\n");
/*  787 */     sb.append("                    }\n");
/*  788 */     sb.append("                    r.currentNewEndHour = newEnd;\n");
/*  789 */     sb.append("                } else {\n");
/*  790 */     sb.append("                    const newStart = Math.max(0, Math.min(r.origEndHour - 0.25, rounded));\n");
/*  791 */     sb.append("                    const duration = r.origEndHour - newStart;\n");
/*  792 */     sb.append("                    r.element.style.top = `${(newStart - r.startHourOffset) * r.hourHeight + 5}px`;\n");
/*  793 */     sb.append("                    r.element.style.height = `${duration * r.hourHeight - 10}px`;\n");
/*  794 */     sb.append("                    const timeLabel = r.element.querySelector('.event-time');\n");
/*  795 */     sb.append("                    if (timeLabel) {\n");
/*  796 */     sb.append("                        timeLabel.textContent = `${CalendarUtils.decimalToHHMM(newStart)} \\u2013 ${evt.endTime}`;\n");
/*  797 */     sb.append("                    }\n");
/*  798 */     sb.append("                    r.currentNewStartHour = newStart;\n");
/*  799 */     sb.append("                }\n");
/*  800 */     sb.append("            }\n");
/*  801 */     sb.append("        });\n");
/*      */     
/*  803 */     sb.append("        document.addEventListener('mouseup', function(e) {\n");
/*  804 */     sb.append("            if (self.resizing) {\n");
/*  805 */     sb.append("                const r = self.resizing;\n");
/*  806 */     sb.append("                const evt = CalendarState.events.find(ev => ev.id === r.eventId);\n");
/*  807 */     sb.append("                self.resizing = null;\n");
/*  808 */     sb.append("                document.body.style.cursor = '';\n");
/*  809 */     sb.append("                document.body.style.userSelect = '';\n");
/*  810 */     sb.append("                if (!evt) return;\n");
/*  811 */     sb.append("                \n");
/*  812 */     sb.append("                const finalStart = r.currentNewStartHour !== undefined ? r.currentNewStartHour : r.origStartHour;\n");
/*  813 */     sb.append("                const finalEnd   = r.currentNewEndHour !== undefined ? r.currentNewEndHour : r.origEndHour;\n");
/*  814 */     sb.append("                \n");
/*  815 */     sb.append("                if (finalStart === r.origStartHour && finalEnd === r.origEndHour) {\n");
/*  816 */     sb.append("                    const clickEvent = new MouseEvent('click', {\n");
/*  817 */     sb.append("                        bubbles: true,\n");
/*  818 */     sb.append("                        cancelable: true\n");
/*  819 */     sb.append("                    });\n");
/*  820 */     sb.append("                    r.element.dispatchEvent(clickEvent);\n");
/*  821 */     sb.append("                    return;\n");
/*  822 */     sb.append("                }\n");
/*  823 */     sb.append("                \n");
/*  824 */     sb.append("                const confirmation = confirm('Confirmer la modification des horaires de cet \\u00c9v\\u00e9nement ?');\n");
/*  825 */     sb.append("                if (!confirmation) {\n");
/*  826 */     sb.append("                    CalendarUI.renderView();\n");
/*  827 */     sb.append("                    return;\n");
/*  828 */     sb.append("                }\n");
/*  829 */     sb.append("                evt.startHour = finalStart;\n");
/*  830 */     sb.append("                evt.endHour   = finalEnd;\n");
/*  831 */     sb.append("                evt.time      = CalendarUtils.decimalToHHMM(finalStart);\n");
/*  832 */     sb.append("                evt.endTime   = CalendarUtils.decimalToHHMM(finalEnd);\n");
/*  833 */     sb.append("                CalendarUI.renderView();\n");
/*  834 */     sb.append("                self.saveToServer(\n");
/*  835 */     sb.append("                    evt, evt.date, evt.time, parseFloat(evt.startHour),\n");
/*  836 */     sb.append("                    function() { self.showToast('\\u00c9v\\u00e9nement mis \\u00e0 jour', 'success'); },\n");
/*  837 */     sb.append("                    function(err) {\n");
/*  838 */     sb.append("                        evt.startHour = r.origStartHour; evt.endHour = r.origEndHour;\n");
/*  839 */     sb.append("                        evt.time = r.origTime; evt.endTime = r.origEndTime;\n");
/*  840 */     sb.append("                        CalendarUI.renderView();\n");
/*  841 */     sb.append("                        self.showToast('\\u00c9chec: ' + (err.message || err), 'error');\n");
/*  842 */     sb.append("                    }\n");
/*  843 */     sb.append("                );\n");
/*  844 */     sb.append("                return;\n");
/*  845 */     sb.append("            }\n");
/*  846 */     sb.append("            if (!self.dragging) return;\n");
/*  847 */     sb.append("            \n");
/*  848 */     sb.append("            self.justDragged = true;\n");
/*  849 */     sb.append("            setTimeout(() => self.justDragged = false, 100);\n");
/*  850 */     sb.append("            \n");
/*  851 */     sb.append("            self.removeGhost();\n");
/*  852 */     sb.append("            document.body.classList.remove('dnd-active');\n");
/*  853 */     sb.append("            self.removeTimeIndicator();\n");
/*  854 */     sb.append("            const view = CalendarState.currentView;\n");
/*  855 */     sb.append("            if (view === 'month') {\n");
/*  856 */     sb.append("                const overCell = document.querySelector('.month-cell.dnd-over');\n");
/*  857 */     sb.append("                self.clearDndOver();\n");
/*  858 */     sb.append("                if (overCell && overCell.id && overCell.id.startsWith('month-day-')) {\n");
/*  859 */     sb.append("                    const newDate = overCell.id.replace('month-day-', '');\n");
/*  860 */     sb.append("                    self.onDrop(newDate, self.dragging.originalStartHour);\n");
/*  861 */     sb.append("                } else {\n");
/*  862 */     sb.append("                    self.dragging.element.classList.remove('dragging');\n");
/*  863 */     sb.append("                    self.dragging = null;\n");
/*  864 */     sb.append("                }\n");
/*  865 */     sb.append("            } else if (view === 'day' || view === 'week') {\n");
/*  866 */     sb.append("                const overInfo = self.lastOverCol;\n");
/*  867 */     sb.append("                const overAllDay = document.querySelector('.allday-cell.dnd-over');\n");
/*  868 */     sb.append("                self.clearDndOver();\n");
/*  869 */     sb.append("                if (overInfo) {\n");
/*  870 */     sb.append("                    const col  = overInfo.col;\n");
/*  871 */     sb.append("                    const rect = col.getBoundingClientRect();\n");
/*  872 */     sb.append("                    const relY = e.clientY - rect.top + col.scrollTop;\n");
/*  873 */     sb.append("                    const rawHour = overInfo.startHour + (relY / overInfo.hourHeight);\n");
/*  874 */     sb.append("                    self.lastOverCol = null;\n");
/*  875 */     sb.append("                    self.onDrop(overInfo.dateStr, rawHour);\n");
/*  876 */     sb.append("                } else if (overAllDay && overAllDay.dataset.date) {\n");
/*  877 */     sb.append("                    const newDate = overAllDay.dataset.date;\n");
/*  878 */     sb.append("                    self.onDrop(newDate, self.dragging.originalStartHour);\n");
/*  879 */     sb.append("                } else {\n");
/*  880 */     sb.append("                    self.dragging.element.classList.remove('dragging');\n");
/*  881 */     sb.append("                    self.dragging = null;\n");
/*  882 */     sb.append("                }\n");
/*  883 */     sb.append("            }\n");
/*  884 */     sb.append("        });\n");
/*      */     
/*  886 */     sb.append("        document.addEventListener('keydown', function(e) {\n");
/*  887 */     sb.append("            if (e.key === 'Escape') {\n");
/*  888 */     sb.append("                if (self.resizing) {\n");
/*  889 */     sb.append("                    const r = self.resizing;\n");
/*  890 */     sb.append("                    self.resizing = null;\n");
/*  891 */     sb.append("                    document.body.style.cursor = '';\n");
/*  892 */     sb.append("                    document.body.style.userSelect = '';\n");
/*  893 */     sb.append("                    const evt = CalendarState.events.find(ev => ev.id === r.eventId);\n");
/*  894 */     sb.append("                    if (evt) { evt.startHour = r.origStartHour; evt.endHour = r.origEndHour; evt.time = r.origTime; evt.endTime = r.origEndTime; }\n");
/*  895 */     sb.append("                    CalendarUI.renderView();\n");
/*  896 */     sb.append("                }\n");
/*  897 */     sb.append("                if (self.dragging) {\n");
/*  898 */     sb.append("                    self.removeGhost();\n");
/*  899 */     sb.append("                    document.body.classList.remove('dnd-active');\n");
/*  900 */     sb.append("                    self.removeTimeIndicator();\n");
/*  901 */     sb.append("                    self.clearDndOver();\n");
/*  902 */     sb.append("                    self.dragging.element.classList.remove('dragging');\n");
/*  903 */     sb.append("                    self.dragging = null;\n");
/*  904 */     sb.append("                    self.lastOverCol = null;\n");
/*  905 */     sb.append("                }\n");
/*  906 */     sb.append("            }\n");
/*  907 */     sb.append("        });\n");
/*  908 */     sb.append("    }\n");
/*  909 */     sb.append("};\n\n");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  914 */     sb.append("const ModalUI = {\n");
/*  915 */     sb.append("    openEvent: function(eventId) {\n");
/*  916 */     sb.append("        const event = CalendarState.events.find(e => e.id === eventId);\n");
/*  917 */     sb.append("        if (!event) return;\n");
/*  918 */     sb.append("        document.getElementById('modalTitle').innerText = event.title.replace('\\n', ' - ');\n");
/*  919 */     sb.append("        document.getElementById('modalDate').innerText = event.date;\n");
/*  920 */     sb.append("        document.getElementById('modalTime').innerText = event.time;\n");
/*  921 */     sb.append("        document.getElementById('eventModalOverlay').classList.add('active');\n");
/*  922 */     sb.append("    },\n");
/*  923 */     sb.append("    closeEvent: () => document.getElementById('eventModalOverlay').classList.remove('active')\n");
/*  924 */     sb.append("};\n\n");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  929 */     sb.append("const DatePickerUI = {\n");
/*  930 */     sb.append("    render: function() {\n");
/*  931 */     sb.append("        const year = CalendarState.dpDate.getFullYear();\n");
/*  932 */     sb.append("        const month = CalendarState.dpDate.getMonth();\n");
/*  933 */     sb.append("        document.getElementById('dpMonthYear').innerText = `${CalendarState.monthNames[month]} ${year}`;\n");
/*  934 */     sb.append("        const firstDay = new Date(year, month, 1);\n");
/*  935 */     sb.append("        const firstDayIndex = firstDay.getDay() === 0 ? 6 : firstDay.getDay() - 1;\n");
/*  936 */     sb.append("        const grid = document.getElementById('dpDaysGrid');\n");
/*  937 */     sb.append("        grid.innerHTML = '';\n");
/*  938 */     sb.append("        let startDate = new Date(firstDay); startDate.setDate(startDate.getDate() - firstDayIndex);\n");
/*  939 */     sb.append("        for (let i = 0; i < 42; i++) {\n");
/*  940 */     sb.append("            const currentDate = new Date(startDate); currentDate.setDate(startDate.getDate() + i);\n");
/*  941 */     sb.append("            const dayEl = document.createElement('div'); dayEl.className = 'dp-day'; dayEl.innerText = currentDate.getDate();\n");
/*  942 */     sb.append("            if (currentDate.getMonth() !== month) dayEl.classList.add('dp-other-month');\n");
/*  943 */     sb.append("            if (CalendarUtils.toYMD(currentDate) === CalendarUtils.toYMD(CalendarState.selectedDate)) dayEl.classList.add('dp-selected');\n");
/*  944 */     sb.append("            dayEl.addEventListener('click', () => {\n");
/*  945 */     sb.append("                CalendarState.selectedDate = new Date(currentDate);\n");
/*  946 */     sb.append("                document.getElementById('datePickerPopover').classList.remove('active');\n");
/*  947 */     sb.append("                CalendarUI.renderView();\n");
/*  948 */     sb.append("            });\n");
/*  949 */     sb.append("            grid.appendChild(dayEl);\n");
/*  950 */     sb.append("        }\n");
/*  951 */     sb.append("    }\n");
/*  952 */     sb.append("};\n\n");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  957 */     sb.append("const CalendarUI = {\n");
/*      */     
/*  959 */     sb.append("    updateHeader: function() {\n");
/*  960 */     sb.append("        const title = document.getElementById('header-title');\n");
/*  961 */     sb.append("        const subtitle = document.getElementById('header-subtitle');\n");
/*  962 */     sb.append("        const weekNum = CalendarUtils.getWeekNumber(CalendarState.selectedDate);\n");
/*  963 */     sb.append("        const month = CalendarState.monthNames[CalendarState.selectedDate.getMonth()];\n");
/*  964 */     sb.append("        const year = CalendarState.selectedDate.getFullYear();\n");
/*  965 */     sb.append("        if (CalendarState.currentView === 'day') {\n");
/*  966 */     sb.append("            title.innerHTML = `${String(CalendarState.selectedDate.getDate()).padStart(2,'0')} ${month} ${year} \\u2013 <span>Semaine ${weekNum}</span>`;\n");
/*  967 */     sb.append("            subtitle.innerText = `${CalendarState.daysOfWeek[(CalendarState.selectedDate.getDay() + 6) % 7]}`;\n");
/*  968 */     sb.append("        } else if (CalendarState.currentView === 'week') {\n");
/*  969 */     sb.append("            title.innerHTML = `${month} ${year} \\u2013 <span>Semaine ${weekNum}</span>`;\n");
/*  970 */     sb.append("            const monday = CalendarUtils.getMonday(CalendarState.selectedDate);\n");
/*  971 */     sb.append("            const sunday = new Date(monday); sunday.setDate(monday.getDate() + 6);\n");
/*  972 */     sb.append("            subtitle.innerText = `Lundi ${String(monday.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[monday.getMonth()]} \\u2013 Dimanche ${String(sunday.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[sunday.getMonth()]}.`;\n");
/*  973 */     sb.append("        } else if (CalendarState.currentView === 'month') {\n");
/*  974 */     sb.append("            title.innerHTML = `${month} ${year}`;\n");
/*  975 */     sb.append("            subtitle.innerText = `").append(getTitre()).append("`;\n");
/*  976 */     sb.append("        }\n");
/*  977 */     sb.append("        document.getElementById('datePickerText').innerText = `${String(CalendarState.selectedDate.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[CalendarState.selectedDate.getMonth()]} ${year}`;\n");
/*  978 */     sb.append("    },\n");
/*      */     
/*  980 */     sb.append("    renderLegend: function() {\n");
/*  981 */     sb.append("        const container = document.getElementById('calendarLegend');\n");
/*  982 */     sb.append("        if (!container) return;\n");
/*  983 */     sb.append("        container.innerHTML = '';\n");
/*  984 */     sb.append("        const legendes = CalendarConfig.legendes;\n");
/*  985 */     sb.append("        if (!legendes || Object.keys(legendes).length === 0) { container.style.display = 'none'; return; }\n");
/*  986 */     sb.append("        container.style.display = 'flex';\n");
/*  987 */     sb.append("        Object.entries(legendes).forEach(([couleur, libelle]) => {\n");
/*  988 */     sb.append("            const group = document.createElement('div');\n");
/*  989 */     sb.append("            group.className = 'legend-group';\n");
/*  990 */     sb.append("            const item = document.createElement('div');\n");
/*  991 */     sb.append("            item.className = 'legend-item legend-toggle';\n");
/*  992 */     sb.append("            item.dataset.couleur = couleur;\n");
/*  993 */     sb.append("            const desactive = CalendarState.couleursDesactivees.has(couleur);\n");
/*  994 */     sb.append("            if (desactive) item.classList.add('legend-off');\n");
/*  995 */     sb.append("            const dot = document.createElement('span');\n");
/*  996 */     sb.append("            dot.className = 'legend-dot';\n");
/*  997 */     sb.append("            dot.style.backgroundColor = desactive ? '#d1d5db' : couleur;\n");
/*  998 */     sb.append("            const label = document.createElement('span');\n");
/*  999 */     sb.append("            label.textContent = libelle;\n");
/* 1000 */     sb.append("            item.appendChild(dot);\n");
/* 1001 */     sb.append("            item.appendChild(label);\n");
/* 1002 */     sb.append("            item.addEventListener('click', () => {\n");
/* 1003 */     sb.append("                if (CalendarState.couleursDesactivees.has(couleur)) CalendarState.couleursDesactivees.delete(couleur);\n");
/* 1004 */     sb.append("                else CalendarState.couleursDesactivees.add(couleur);\n");
/* 1005 */     sb.append("                CalendarUI.renderView();\n");
/* 1006 */     sb.append("            });\n");
/* 1007 */     sb.append("            group.appendChild(item);\n");
/* 1008 */     sb.append("            const sousItems = CalendarConfig.sousLegendes[couleur];\n");
/* 1009 */     sb.append("            if (sousItems && sousItems.length > 0) {\n");
/* 1010 */     sb.append("                const subContainer = document.createElement('div');\n");
/* 1011 */     sb.append("                subContainer.className = 'legend-subitems';\n");
/* 1012 */     sb.append("                sousItems.forEach(sous => {\n");
/* 1013 */     sb.append("                    const subKey = couleur + '::' + sous.couleur;\n");
/* 1014 */     sb.append("                    const subItem = document.createElement('div');\n");
/* 1015 */     sb.append("                    subItem.className = 'legend-subitem legend-toggle';\n");
/* 1016 */     sb.append("                    const subDesactive = CalendarState.statutsDesactives.has(subKey);\n");
/* 1017 */     sb.append("                    if (subDesactive) subItem.classList.add('legend-off');\n");
/* 1018 */     sb.append("                    const subDot = document.createElement('span');\n");
/* 1019 */     sb.append("                    subDot.className = 'legend-dot legend-dot-sm';\n");
/* 1020 */     sb.append("                    subDot.style.backgroundColor = subDesactive ? '#d1d5db' : sous.couleur;\n");
/* 1021 */     sb.append("                    const subLabel = document.createElement('span');\n");
/* 1022 */     sb.append("                    subLabel.textContent = sous.label;\n");
/* 1023 */     sb.append("                    subItem.appendChild(subDot);\n");
/* 1024 */     sb.append("                    subItem.appendChild(subLabel);\n");
/* 1025 */     sb.append("                    subItem.addEventListener('click', () => {\n");
/* 1026 */     sb.append("                        if (CalendarState.statutsDesactives.has(subKey)) CalendarState.statutsDesactives.delete(subKey);\n");
/* 1027 */     sb.append("                        else CalendarState.statutsDesactives.add(subKey);\n");
/* 1028 */     sb.append("                        CalendarUI.renderView();\n");
/* 1029 */     sb.append("                    });\n");
/* 1030 */     sb.append("                    subContainer.appendChild(subItem);\n");
/* 1031 */     sb.append("                });\n");
/* 1032 */     sb.append("                group.appendChild(subContainer);\n");
/* 1033 */     sb.append("            }\n");
/* 1034 */     sb.append("            container.appendChild(group);\n");
/* 1035 */     sb.append("        });\n");
/* 1036 */     sb.append("    },\n");
/*      */     
/* 1038 */     sb.append("    drawCurrentTimeLine: function(container, targetDateStr, startHour, endHour, hourHeight) {\n");
/* 1039 */     sb.append("        const now = new Date();\n");
/* 1040 */     sb.append("        if (CalendarUtils.toYMD(now) === targetDateStr) {\n");
/* 1041 */     sb.append("            const timeInDecimal = now.getHours() + (now.getMinutes() / 60);\n");
/* 1042 */     sb.append("            if (timeInDecimal >= startHour && timeInDecimal <= endHour + 1) {\n");
/* 1043 */     sb.append("                const line = document.createElement('div');\n");
/* 1044 */     sb.append("                line.className = 'current-time-indicator';\n");
/* 1045 */     sb.append("                line.style.top = `${(timeInDecimal - startHour) * hourHeight}px`;\n");
/* 1046 */     sb.append("                line.setAttribute('data-time', `${String(now.getHours()).padStart(2,'0')}:${String(now.getMinutes()).padStart(2,'0')}`);\n");
/* 1047 */     sb.append("                container.appendChild(line);\n");
/* 1048 */     sb.append("            }\n");
/* 1049 */     sb.append("        }\n");
/* 1050 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1053 */     sb.append("    computeOverlapLayout: function(events) {\n");
/* 1054 */     sb.append("        const sorted = events.slice().sort((a, b) => parseFloat(a.startHour) - parseFloat(b.startHour));\n");
/* 1055 */     sb.append("        const groups = [];\n");
/* 1056 */     sb.append("        sorted.forEach(evt => {\n");
/* 1057 */     sb.append("            const s = parseFloat(evt.startHour);\n");
/* 1058 */     sb.append("            const e = parseFloat(evt.endHour) > s ? parseFloat(evt.endHour) : s + 1;\n");
/* 1059 */     sb.append("            let placed = false;\n");
/* 1060 */     sb.append("            for (const group of groups) {\n");
/* 1061 */     sb.append("                if (s < group.maxEnd && e > group.minStart) {\n");
/* 1062 */     sb.append("                    group.events.push(evt);\n");
/* 1063 */     sb.append("                    group.maxEnd = Math.max(group.maxEnd, e);\n");
/* 1064 */     sb.append("                    placed = true;\n");
/* 1065 */     sb.append("                    break;\n");
/* 1066 */     sb.append("                }\n");
/* 1067 */     sb.append("            }\n");
/* 1068 */     sb.append("            if (!placed) groups.push({ events: [evt], minStart: s, maxEnd: e });\n");
/* 1069 */     sb.append("        });\n");
/* 1070 */     sb.append("        const layout = {};\n");
/* 1071 */     sb.append("        groups.forEach(group => {\n");
/* 1072 */     sb.append("            const cols = [];\n");
/* 1073 */     sb.append("            group.events.forEach(evt => {\n");
/* 1074 */     sb.append("                const s = parseFloat(evt.startHour);\n");
/* 1075 */     sb.append("                const e = parseFloat(evt.endHour) > s ? parseFloat(evt.endHour) : s + 1;\n");
/* 1076 */     sb.append("                let colIdx = -1;\n");
/* 1077 */     sb.append("                for (let i = 0; i < cols.length; i++) {\n");
/* 1078 */     sb.append("                    if (s >= cols[i]) { colIdx = i; cols[i] = e; break; }\n");
/* 1079 */     sb.append("                }\n");
/* 1080 */     sb.append("                if (colIdx === -1) { colIdx = cols.length; cols.push(e); }\n");
/* 1081 */     sb.append("                layout[evt.id] = { col: colIdx, totalCols: 0 };\n");
/* 1082 */     sb.append("            });\n");
/* 1083 */     sb.append("            const total = cols.length;\n");
/* 1084 */     sb.append("            const colW = 100 / total;\n");
/* 1085 */     sb.append("            group.events.forEach(evt => {\n");
/* 1086 */     sb.append("                layout[evt.id].totalCols = total;\n");
/* 1087 */     sb.append("                layout[evt.id].left  = (layout[evt.id].col * colW) + '%';\n");
/* 1088 */     sb.append("                layout[evt.id].width = colW + '%';\n");
/* 1089 */     sb.append("            });\n");
/* 1090 */     sb.append("        });\n");
/* 1091 */     sb.append("        return layout;\n");
/* 1092 */     sb.append("    },\n\n");
/*      */ 
/*      */     
/* 1095 */     sb.append("    createEventCard: function(event, top, hourHeight, startHourOffset, col, dateStr, withResize) {\n");
/* 1096 */     sb.append("        const div = document.createElement('div');\n");
/* 1097 */     sb.append("        div.className = 'event-card';\n");
/* 1098 */     sb.append("        const c = event.couleur || '#0284c7';\n");
/* 1099 */     sb.append("        div.style.backgroundColor = hexToRgba(c, 0.07);\n");
/* 1100 */     sb.append("        div.style.color = c;\n");
/* 1101 */     sb.append("        div.style.borderLeft = '3px solid ' + c;\n");
/* 1102 */     sb.append("        div.style.top = `${top + 5}px`;\n");
/* 1103 */     sb.append("        if (event.endHour > 0 && event.startHour >= 0) {\n");
/* 1104 */     sb.append("            const durationH = event.endHour - event.startHour;\n");
/* 1105 */     sb.append("            if (durationH > 0) div.style.height = `${durationH * hourHeight - 10}px`;\n");
/* 1106 */     sb.append("        }\n");
/* 1107 */     sb.append("        const timeLabel = event.endTime ? `${event.time} \\u2013 ${event.endTime}` : event.time;\n");
/* 1108 */     sb.append("        const statutTag = event.statut ? `<span class=\"statut-tag\" style=\"color:${event.statut};background-color:${hexToRgba(event.statut,0.15)}\">${event.statutLabel || ''}</span>` : '';\n");
/* 1109 */     sb.append("        div.innerHTML = `<div class=\"event-card-inner\"><div class=\"event-card-body\"><span class=\"event-title\">${event.title.replace('\\n', '<br>')}</span><span class=\"event-time\">${timeLabel}</span></div>${statutTag}</div>`;\n");
/* 1110 */     sb.append("        div.addEventListener('click', (e) => {\n");
/* 1111 */     sb.append("            if (DragDropManager.dragging || DragDropManager.justDragged) return;\n");
/* 1112 */     sb.append("            e.stopPropagation();\n");
/* 1113 */     sb.append("            if (event.lienClick && event.lienClick !== '') {\n");
/* 1114 */     sb.append("                ouvrirModal(e, 'moduleLeger.jsp?but=' + event.lienClick + '&id=' + event.id, 'modalContent');\n");
/* 1115 */     sb.append("            } else {\n");
/* 1116 */     sb.append("                ModalUI.openEvent(event.id);\n");
/* 1117 */     sb.append("            }\n");
/* 1118 */     sb.append("        });\n");
/* 1119 */     sb.append("        DragDropManager.makeEventDraggable(div, event, hourHeight, startHourOffset);\n");
/* 1120 */     sb.append("        if (withResize && col) {\n");
/* 1121 */     sb.append("            DragDropManager.makeEventResizable(div, event, col, dateStr, startHourOffset, hourHeight);\n");
/* 1122 */     sb.append("        }\n");
/* 1123 */     sb.append("        return div;\n");
/* 1124 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1127 */     sb.append("    renderAllDayBanner: function(grid, dates) {\n");
/* 1128 */     sb.append("        const isDayView = grid.classList.contains('day-view');\n");
/* 1129 */     sb.append("        const allDayEvents = CalendarState.events.filter(e => {\n");
/* 1130 */     sb.append("            if (!isEventVisible(e)) return false;\n");
/* 1131 */     sb.append("            if (!e.allDay) return false;\n");
/* 1132 */     sb.append("            return dates.includes(e.date);\n");
/* 1133 */     sb.append("        });\n");
/*      */     
/* 1135 */     sb.append("        const emptyHdr = document.createElement('div');\n");
/* 1136 */     sb.append("        emptyHdr.className = 'allday-label';\n");
/* 1137 */     sb.append("        emptyHdr.textContent = 'Jour';\n");
/* 1138 */     sb.append("        grid.appendChild(emptyHdr);\n");
/* 1139 */     sb.append("        dates.forEach(dateStr => {\n");
/* 1140 */     sb.append("            const cell = document.createElement('div');\n");
/* 1141 */     sb.append("            cell.className = 'allday-cell';\n");
/* 1142 */     sb.append("            cell.dataset.date = dateStr;\n");
/* 1143 */     sb.append("            DragDropManager.bindAlldayDrop(cell, dateStr);\n");
/* 1144 */     sb.append("            const dayEvents = allDayEvents.filter(e => e.date === dateStr);\n");
/* 1145 */     sb.append("            (isDayView ? dayEvents : dayEvents.slice(0, 3)).forEach(ev => {\n");
/* 1146 */     sb.append("                const bar = this.createMonthCard(ev, true);\n");
/* 1147 */     sb.append("                bar.classList.add('allday-event');\n");
/* 1148 */     sb.append("                cell.appendChild(bar);\n");
/* 1149 */     sb.append("            });\n");
/* 1150 */     sb.append("            if (!isDayView && dayEvents.length > 3) {\n");
/* 1151 */     sb.append("                const moreBtn = document.createElement('button');\n");
/* 1152 */     sb.append("                moreBtn.type = 'button';\n");
/* 1153 */     sb.append("                moreBtn.className = 'more-events';\n");
/* 1154 */     sb.append("                moreBtn.innerText = `+${dayEvents.length - 3} de plus...`;\n");
/* 1155 */     sb.append("                moreBtn.addEventListener('click', (e) => { e.stopPropagation(); this.showEventsTooltip(moreBtn, dateStr, dayEvents.slice(3)); });\n");
/* 1156 */     sb.append("                cell.appendChild(moreBtn);\n");
/* 1157 */     sb.append("            }\n");
/* 1158 */     sb.append("            grid.appendChild(cell);\n");
/* 1159 */     sb.append("        });\n");
/* 1160 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1163 */     sb.append("    renderDay: function(wrapper) {\n");
/* 1164 */     sb.append("        const startHour = 0; const endHour = 23; const hourHeight = 80;\n");
/* 1165 */     sb.append("        const grid = document.createElement('div'); grid.className = 'calendar-grid day-view';\n");
/* 1166 */     sb.append("        grid.innerHTML += `<div class=\"grid-header\">Heure</div><div class=\"grid-header\">${CalendarState.daysOfWeek[(CalendarState.selectedDate.getDay() + 6) % 7]} <span>${String(CalendarState.selectedDate.getDate()).padStart(2,'0')}</span></div>`;\n");
/* 1167 */     sb.append("        const targetDateStr = CalendarUtils.toYMD(CalendarState.selectedDate);\n");
/* 1168 */     sb.append("        this.renderAllDayBanner(grid, [targetDateStr]);\n");
/* 1169 */     sb.append("        let timeCol = `<div class=\"time-column\">`;\n");
/* 1170 */     sb.append("        for (let i = startHour; i <= endHour; i++) timeCol += `<div class=\"time-slot\">${String(i).padStart(2,'0')}:00</div>`;\n");
/* 1171 */     sb.append("        timeCol += `</div><div class=\"day-column\" id=\"day-col\"></div>`;\n");
/* 1172 */     sb.append("        grid.insertAdjacentHTML('beforeend', timeCol);\n");
/* 1173 */     sb.append("        wrapper.appendChild(grid);\n");
/* 1174 */     sb.append("        const dayColEl = document.getElementById('day-col');\n");
/* 1175 */     sb.append("        this.drawCurrentTimeLine(dayColEl, targetDateStr, startHour, endHour, hourHeight);\n");
/* 1176 */     sb.append("        DragDropManager.bindTimedDrop(dayColEl, targetDateStr, startHour, hourHeight);\n");
/* 1177 */     sb.append("        const dayEvents = CalendarState.events.filter(e => e.date === targetDateStr && !e.allDay && isEventVisible(e));\n");
/* 1178 */     sb.append("        const layout = this.computeOverlapLayout(dayEvents);\n");
/* 1179 */     sb.append("        dayEvents.forEach(e => {\n");
/* 1180 */     sb.append("            let trueStartHour = parseFloat(e.startHour);\n");
/* 1181 */     sb.append("            if (trueStartHour < 0) {\n");
/* 1182 */     sb.append("                const parts = e.time ? e.time.split(':') : ['0','0'];\n");
/* 1183 */     sb.append("                trueStartHour = parseInt(parts[0]) + (parseInt(parts[1] || 0) / 60);\n");
/* 1184 */     sb.append("            }\n");
/* 1185 */     sb.append("            const card = this.createEventCard(e, (trueStartHour - startHour) * hourHeight, hourHeight, startHour, dayColEl, targetDateStr, true);\n");
/* 1186 */     sb.append("            const pos = layout[e.id];\n");
/* 1187 */     sb.append("            if (pos) { card.style.left = pos.left; card.style.width = `calc(${pos.width} - 8px)`; card.style.right = 'unset'; }\n");
/* 1188 */     sb.append("            dayColEl.appendChild(card);\n");
/* 1189 */     sb.append("        });\n");
/* 1190 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1193 */     sb.append("    renderWeek: function(wrapper) {\n");
/* 1194 */     sb.append("        const startHour = 0; const endHour = 23; const hourHeight = 80;\n");
/* 1195 */     sb.append("        const grid = document.createElement('div'); grid.className = 'calendar-grid week-view';\n");
/* 1196 */     sb.append("        let headerHTML = `<div class=\"grid-header\">Heure</div>`;\n");
/* 1197 */     sb.append("        const monday = CalendarUtils.getMonday(CalendarState.selectedDate); const weekDates = [];\n");
/* 1198 */     sb.append("        for (let i = 0; i < 7; i++) { const d = new Date(monday); d.setDate(monday.getDate() + i); weekDates.push(CalendarUtils.toYMD(d)); headerHTML += `<div class=\"grid-header\">${CalendarState.daysOfWeek[i]} <span>${String(d.getDate()).padStart(2,'0')}</span></div>`; }\n");
/* 1199 */     sb.append("        grid.innerHTML += headerHTML;\n");
/* 1200 */     sb.append("        this.renderAllDayBanner(grid, weekDates);\n");
/* 1201 */     sb.append("        let timeCol = `<div class=\"time-column\">`;\n");
/* 1202 */     sb.append("        for (let i = startHour; i <= endHour; i++) timeCol += `<div class=\"time-slot\">${String(i).padStart(2,'0')}:00</div>`;\n");
/* 1203 */     sb.append("        timeCol += `</div>`;\n");
/* 1204 */     sb.append("        let daysCol = ''; for (let i = 0; i < 7; i++) daysCol += `<div class=\"day-column\" id=\"week-day-${i}\"></div>`;\n");
/* 1205 */     sb.append("        grid.insertAdjacentHTML('beforeend', timeCol + daysCol);\n");
/* 1206 */     sb.append("        wrapper.appendChild(grid);\n");
/* 1207 */     sb.append("        for (let i = 0; i < 7; i++) {\n");
/* 1208 */     sb.append("            const col = document.getElementById(`week-day-${i}`);\n");
/* 1209 */     sb.append("            this.drawCurrentTimeLine(col, weekDates[i], startHour, endHour, hourHeight);\n");
/* 1210 */     sb.append("            DragDropManager.bindTimedDrop(col, weekDates[i], startHour, hourHeight);\n");
/* 1211 */     sb.append("        }\n");
/* 1212 */     sb.append("        for (let i = 0; i < 7; i++) {\n");
/* 1213 */     sb.append("            const col = document.getElementById(`week-day-${i}`);\n");
/* 1214 */     sb.append("            const dateStr = weekDates[i];\n");
/* 1215 */     sb.append("            const dayEvents = CalendarState.events.filter(event => {\n");
/* 1216 */     sb.append("                if (event.allDay) return false;\n");
/* 1217 */     sb.append("                if (event.date !== dateStr) return false;\n");
/* 1218 */     sb.append("                if (!isEventVisible(event)) return false;\n");
/* 1219 */     sb.append("                return true;\n");
/* 1220 */     sb.append("            });\n");
/* 1221 */     sb.append("            const layout = this.computeOverlapLayout(dayEvents);\n");
/* 1222 */     sb.append("            dayEvents.forEach(event => {\n");
/* 1223 */     sb.append("                let trueStartHour = parseFloat(event.startHour);\n");
/* 1224 */     sb.append("                if (trueStartHour < 0) {\n");
/* 1225 */     sb.append("                    const parts = event.time ? event.time.split(':') : ['0','0'];\n");
/* 1226 */     sb.append("                    trueStartHour = parseInt(parts[0]) + (parseInt(parts[1] || 0) / 60);\n");
/* 1227 */     sb.append("                }\n");
/* 1228 */     sb.append("                const card = this.createEventCard(event, (trueStartHour - startHour) * hourHeight, hourHeight, startHour, col, dateStr, true);\n");
/* 1229 */     sb.append("                const pos = layout[event.id];\n");
/* 1230 */     sb.append("                if (pos && pos.totalCols > 1) {\n");
/* 1231 */     sb.append("                    card.style.left = pos.left;\n");
/* 1232 */     sb.append("                    card.style.width = `calc(${pos.width} - 6px)`;\n");
/* 1233 */     sb.append("                    card.style.right = 'unset';\n");
/* 1234 */     sb.append("                } else {\n");
/* 1235 */     sb.append("                    card.style.left = '4px'; card.style.right = '4px';\n");
/* 1236 */     sb.append("                }\n");
/* 1237 */     sb.append("                col.appendChild(card);\n");
/* 1238 */     sb.append("            });\n");
/* 1239 */     sb.append("        }\n");
/* 1240 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1243 */     sb.append("    createMonthCard: function(event, draggable) {\n");
/* 1244 */     sb.append("        const div = document.createElement('div');\n");
/* 1245 */     sb.append("        div.className = 'month-event';\n");
/* 1246 */     sb.append("        const color = event.couleur || '#0284c7';\n");
/* 1247 */     sb.append("        div.style.backgroundColor = hexToRgba(color, 0.07);\n");
/* 1248 */     sb.append("        div.style.color = color;\n");
/* 1249 */     sb.append("        div.style.borderLeft = '3px solid ' + color;\n");
/* 1250 */     sb.append("        const time = event.allDay ? '' : (event.time || '');\n");
/* 1251 */     sb.append("        const status = event.statut ? `<span class=\"statut-tag\" style=\"color:${event.statut};background-color:${hexToRgba(event.statut,0.15)}\">${event.statutLabel || ''}</span>` : '';\n");
/* 1252 */     sb.append("        div.innerHTML = `<div class=\"event-card-inner\"><div class=\"event-card-body\"><span class=\"evt-title\">${event.title.replace('\\n',' ')}</span><span>${time}</span></div>${status}</div>`;\n");
/* 1253 */     sb.append("        div.addEventListener('click', (e) => {\n");
/* 1254 */     sb.append("            if (DragDropManager.dragging || DragDropManager.justDragged) return;\n");
/* 1255 */     sb.append("            e.stopPropagation();\n");
/* 1256 */     sb.append("            this.hideEventsTooltip();\n");
/* 1257 */     sb.append("            if (event.lienClick && event.lienClick !== '') {\n");
/* 1258 */     sb.append("                ouvrirModal(e, 'moduleLeger.jsp?but=' + event.lienClick + '&id=' + event.id, 'modalContent');\n");
/* 1259 */     sb.append("            } else { ModalUI.openEvent(event.id); }\n");
/* 1260 */     sb.append("        });\n");
/* 1261 */     sb.append("        if (draggable) DragDropManager.makeEventDraggable(div, event, 80, 0);\n");
/* 1262 */     sb.append("        return div;\n");
/* 1263 */     sb.append("    },\n");
/* 1264 */     sb.append("    hideEventsTooltip: function() {\n");
/* 1265 */     sb.append("        const tooltip = document.getElementById('calendarEventsTooltip');\n");
/* 1266 */     sb.append("        if (tooltip) { tooltip.hidden = true; tooltip.innerHTML = ''; }\n");
/* 1267 */     sb.append("    },\n");
/* 1268 */     sb.append("    showEventsTooltip: function(button, date, hiddenEvents) {\n");
/* 1269 */     sb.append("        const tooltip = document.getElementById('calendarEventsTooltip');\n");
/* 1270 */     sb.append("        tooltip.innerHTML = '';\n");
/* 1271 */     sb.append("        const heading = document.createElement('div');\n");
/* 1272 */     sb.append("        heading.className = 'tooltip-heading';\n");
/* 1273 */     sb.append("        heading.textContent = `${hiddenEvents.length} autres Ã©vÃ©nements Â· ${date.split('-').reverse().join('/')}`;\n");
/* 1274 */     sb.append("        tooltip.appendChild(heading);\n");
/* 1275 */     sb.append("        hiddenEvents.forEach(event => tooltip.appendChild(this.createMonthCard(event, false)));\n");
/* 1276 */     sb.append("        tooltip.hidden = false;\n");
/* 1277 */     sb.append("        const rect = button.getBoundingClientRect();\n");
/* 1278 */     sb.append("        const width = tooltip.offsetWidth;\n");
/* 1279 */     sb.append("        const height = tooltip.offsetHeight;\n");
/* 1280 */     sb.append("        tooltip.style.left = `${Math.max(10, Math.min(rect.left, window.innerWidth - width - 10))}px`;\n");
/* 1281 */     sb.append("        tooltip.style.top = `${rect.bottom + height + 10 <= window.innerHeight ? rect.bottom + 6 : Math.max(10, rect.top - height - 6)}px`;\n");
/* 1282 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1285 */     sb.append("    renderMonth: function(wrapper) {\n");
/* 1286 */     sb.append("        const grid = document.createElement('div'); grid.className = 'month-view';\n");
/* 1287 */     sb.append("        let headerHTML = `<div class=\"grid-header\">Semaine</div>`; CalendarState.daysOfWeek.forEach(d => headerHTML += `<div class=\"grid-header\">${d}</div>`); grid.innerHTML += headerHTML;\n");
/* 1288 */     sb.append("        const targetMonth = CalendarState.selectedDate.getMonth(); const firstDay = new Date(CalendarState.selectedDate.getFullYear(), targetMonth, 1);\n");
/* 1289 */     sb.append("        let currentGridDate = new Date(firstDay); currentGridDate.setDate(currentGridDate.getDate() - (firstDay.getDay() === 0 ? 6 : firstDay.getDay() - 1));\n");
/* 1290 */     sb.append("        for (let row = 0; row < 6; row++) {\n");
/* 1291 */     sb.append("            if (row === 5 && currentGridDate.getMonth() !== targetMonth) break;\n");
/* 1292 */     sb.append("            grid.innerHTML += `<div class=\"month-cell week-col\">Semaine ${CalendarUtils.getWeekNumber(currentGridDate)}</div>`;\n");
/* 1293 */     sb.append("            for (let col = 0; col < 7; col++) {\n");
/* 1294 */     sb.append("                const dateStr = CalendarUtils.toYMD(currentGridDate);\n");
/* 1295 */     sb.append("                grid.innerHTML += `<div class=\"month-cell ${currentGridDate.getMonth() !== targetMonth ? 'out-of-month' : ''} ${dateStr === CalendarUtils.toYMD(new Date()) ? 'is-today' : ''}\" id=\"month-day-${dateStr}\"><div class=\"date-number\">${currentGridDate.getDate()}</div></div>`;\n");
/* 1296 */     sb.append("                currentGridDate.setDate(currentGridDate.getDate() + 1);\n");
/* 1297 */     sb.append("            }\n");
/* 1298 */     sb.append("        }\n");
/* 1299 */     sb.append("        wrapper.appendChild(grid);\n");
/* 1300 */     sb.append("        document.querySelectorAll('.month-cell[id^=\"month-day-\"]').forEach(cell => {\n");
/* 1301 */     sb.append("            DragDropManager.bindMonthDrop(cell, cell.id.replace('month-day-', ''));\n");
/* 1302 */     sb.append("        });\n");
/* 1303 */     sb.append("        CalendarState.events.forEach(event => {\n");
/* 1304 */     sb.append("            if (!isEventVisible(event)) return;\n");
/* 1305 */     sb.append("            const cell = document.getElementById(`month-day-${event.date}`);\n");
/* 1306 */     sb.append("            if (!cell) return;\n");
/* 1307 */     sb.append("            const currentCount = cell.querySelectorAll('.month-event').length;\n");
/* 1308 */     sb.append("            if (currentCount < 3) {\n");
/* 1309 */     sb.append("                const div = this.createMonthCard(event, true);\n");
/* 1310 */     sb.append("                const moreContainer = cell.querySelector('.more-events-container');\n");
/* 1311 */     sb.append("                if (moreContainer) cell.insertBefore(div, moreContainer); else cell.appendChild(div);\n");
/* 1312 */     sb.append("            } else if (currentCount >= 3 && !cell.querySelector('.more-events-container')) {\n");
/* 1313 */     sb.append("                const hiddenEvents = CalendarState.events.filter(e => e.date === event.date && isEventVisible(e)).slice(3);\n");
/* 1314 */     sb.append("                const moreContainer = document.createElement('div'); moreContainer.className = 'more-events-container';\n");
/* 1315 */     sb.append("                const moreBtn = document.createElement('button'); moreBtn.type = 'button'; moreBtn.className = 'more-events';\n");
/* 1316 */     sb.append("                moreBtn.innerText = `+${hiddenEvents.length} de plus...`;\n");
/* 1317 */     sb.append("                moreBtn.addEventListener('click', (e) => { e.stopPropagation(); this.showEventsTooltip(moreBtn, event.date, hiddenEvents); });\n");
/* 1318 */     sb.append("                moreContainer.appendChild(moreBtn);\n");
/* 1319 */     sb.append("                cell.appendChild(moreContainer);\n");
/* 1320 */     sb.append("            }\n");
/* 1321 */     sb.append("        });\n");
/* 1322 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1325 */     sb.append("    renderView: function() {\n");
/* 1326 */     sb.append("        this.hideEventsTooltip();\n");
/* 1327 */     sb.append("        const wrapper = document.getElementById('calendarWrapper'); wrapper.innerHTML = '';\n");
/* 1328 */     sb.append("        this.updateHeader();\n");
/* 1329 */     sb.append("        this.renderLegend();\n");
/* 1330 */     sb.append("        DragDropManager.lastOverCol = null;\n");
/* 1331 */     sb.append("        if (CalendarState.currentView === 'day') this.renderDay(wrapper);\n");
/* 1332 */     sb.append("        else if (CalendarState.currentView === 'week') this.renderWeek(wrapper);\n");
/* 1333 */     sb.append("        else if (CalendarState.currentView === 'month') this.renderMonth(wrapper);\n");
/* 1334 */     sb.append("    }\n");
/* 1335 */     sb.append("};\n\n");
/*      */ 
/*      */     
/* 1338 */     sb.append("const CalendarController = {\n");
/* 1339 */     sb.append("    changeView: function(newView) {\n");
/* 1340 */     sb.append("        CalendarState.currentView = newView;\n");
/* 1341 */     sb.append("        document.querySelectorAll('.view-toggles .toggle-btn').forEach(b => b.classList.remove('active'));\n");
/* 1342 */     sb.append("        document.querySelector(`.view-toggles .toggle-btn[data-view=\"${newView}\"]`).classList.add('active');\n");
/* 1343 */     sb.append("        CalendarUI.renderView();\n");
/* 1344 */     sb.append("    },\n");
/* 1345 */     sb.append("    init: function() {\n");
/* 1346 */     sb.append("        document.getElementById('prevPeriodBtn').addEventListener('click', () => { CalendarState.navigate(-1); CalendarUI.renderView(); });\n");
/* 1347 */     sb.append("        document.getElementById('nextPeriodBtn').addEventListener('click', () => { CalendarState.navigate(1); CalendarUI.renderView(); });\n");
/* 1348 */     sb.append("        document.getElementById('goTodayBtn').addEventListener('click', () => { CalendarState.selectedDate = new Date(); this.changeView(CalendarState.currentView); });\n");
/* 1349 */     sb.append("        document.querySelectorAll('.view-toggles .toggle-btn').forEach(btn => btn.addEventListener('click', (e) => this.changeView(e.target.dataset.view)));\n");
/* 1350 */     sb.append("        document.getElementById('closeModalBtn').addEventListener('click', ModalUI.closeEvent);\n");
/* 1351 */     sb.append("        document.getElementById('eventModalOverlay').addEventListener('click', (e) => { if (e.target.id === 'eventModalOverlay') ModalUI.closeEvent(); });\n");
/* 1352 */     sb.append("        const dpBtn = document.getElementById('datePickerBtn'); const dpPopover = document.getElementById('datePickerPopover');\n");
/* 1353 */     sb.append("        dpBtn.addEventListener('click', (e) => { e.stopPropagation(); dpPopover.classList.toggle('active'); CalendarState.dpDate = new Date(CalendarState.selectedDate.getFullYear(), CalendarState.selectedDate.getMonth(), 1); DatePickerUI.render(); });\n");
/* 1354 */     sb.append("        dpPopover.addEventListener('click', (e) => e.stopPropagation());\n");
/* 1355 */     sb.append("        document.addEventListener('click', () => dpPopover.classList.remove('active'));\n");
/* 1356 */     sb.append("        document.addEventListener('click', (e) => {\n");
/* 1357 */     sb.append("            const tooltip = document.getElementById('calendarEventsTooltip');\n");
/* 1358 */     sb.append("            if (!tooltip.contains(e.target)) CalendarUI.hideEventsTooltip();\n");
/* 1359 */     sb.append("        });\n");
/* 1360 */     sb.append("        document.addEventListener('keydown', (e) => { if (e.key === 'Escape') CalendarUI.hideEventsTooltip(); });\n");
/* 1361 */     sb.append("        document.addEventListener('scroll', (e) => { if (e.target.id !== 'calendarEventsTooltip') CalendarUI.hideEventsTooltip(); }, true);\n");
/* 1362 */     sb.append("        window.addEventListener('resize', () => CalendarUI.hideEventsTooltip());\n");
/* 1363 */     sb.append("        document.getElementById('dpPrevMonth').addEventListener('click', () => { CalendarState.dpDate.setMonth(CalendarState.dpDate.getMonth() - 1); DatePickerUI.render(); });\n");
/* 1364 */     sb.append("        document.getElementById('dpNextMonth').addEventListener('click', () => { CalendarState.dpDate.setMonth(CalendarState.dpDate.getMonth() + 1); DatePickerUI.render(); });\n");
/* 1365 */     sb.append("        const daty1Initial = document.getElementById('daty1')?.value?.trim() || '';\n");
/* 1366 */     sb.append("        if (daty1Initial) {\n");
/* 1367 */     sb.append("            const parts = daty1Initial.split('/');\n");
/* 1368 */     sb.append("            if (parts.length === 3) {\n");
/* 1369 */     sb.append("                const d = new Date(parseInt(parts[2]), parseInt(parts[1]) - 1, parseInt(parts[0]));\n");
/* 1370 */     sb.append("                if (!isNaN(d.getTime())) CalendarState.selectedDate = d;\n");
/* 1371 */     sb.append("            }\n");
/* 1372 */     sb.append("        }\n");
/* 1373 */     sb.append("        DragDropManager.init();\n");
/* 1374 */     sb.append("        this.changeView(CalendarState.currentView);\n");
/* 1375 */     sb.append("    }\n");
/* 1376 */     sb.append("};\n\n");
/*      */     
/* 1378 */     sb.append("document.addEventListener('DOMContentLoaded', () => CalendarController.init());\n");
/* 1379 */     sb.append("</script>\n");
/* 1380 */     return sb.toString();
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Calendrier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */