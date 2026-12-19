/*      */ package affichage;
/*      */ 
/*      */ import bean.CGenUtil;
/*      */ import bean.ClassMAPTable;
/*      */ import evenement.Evenement;
/*      */ import java.sql.Date;
/*      */ import java.text.SimpleDateFormat;
/*      */ import javax.servlet.http.HttpServletRequest;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PageCalendrier
/*      */   extends PageRecherche
/*      */ {
/*   18 */   String lienPageDetail = "#";
/*   19 */   String mockEventsData = "";
/*   20 */   private String nomTable = "";
/*   21 */   private String nomClasse = "";
/*      */   
/*   23 */   public void setNomTable(String nomTable) { this.nomTable = nomTable; }
/*   24 */   public void setNomClasse(String nomClasse) { this.nomClasse = nomClasse; }
/*   25 */   public String getNomTable() { return this.nomTable; } public String getNomClasse() {
/*   26 */     return this.nomClasse;
/*      */   }
/*      */   public String getLienPageDetail() {
/*   29 */     return this.lienPageDetail;
/*      */   }
/*      */   
/*      */   public void setLienPageDetail(String lienPageDetail) {
/*   33 */     this.lienPageDetail = lienPageDetail;
/*      */   }
/*      */   
/*      */   public PageCalendrier() {}
/*      */   
/*      */   public PageCalendrier(HttpServletRequest req, String[] vrt, String[] listInterval, String[] tabAff) throws Exception {
/*   39 */     super((ClassMAPTable)new Evenement(), req, vrt, listInterval, 4, tabAff, tabAff.length);
/*      */   }
/*      */   
/*      */   public void setMockEventsData(String mockEventsData) {
/*   43 */     this.mockEventsData = mockEventsData;
/*      */   }
/*      */   
/*      */   public String getMockEventsData() {
/*   47 */     return this.mockEventsData;
/*      */   }
/*      */   
/*      */   public void creerObjetPage() throws Exception {
/*   51 */     creerObjetPage(getTableauAfficheDefaut(), (String[])null);
/*   52 */     setMockEventsData();
/*      */   }
/*      */   
/*      */   public void setMockEventsData() throws Exception {
/*   56 */     setMockEventsData(getTableau().getData());
/*      */   }
/*      */   
/*      */   public void setMockEventsData(ClassMAPTable[] tab) throws Exception {
/*   60 */     if (tab == null || tab.length == 0) {
/*   61 */       this.mockEventsData = "[]";
/*      */     }
/*   63 */     StringBuilder json = new StringBuilder();
/*   64 */     json.append("[\n");
/*   65 */     for (int i = 0; i < tab.length; i++) {
/*   66 */       ClassMAPTable obj = tab[i];
/*   67 */       Object idObj = CGenUtil.getValeurFieldByMethod(obj, "id");
/*   68 */       Object titreObj = CGenUtil.getValeurFieldByMethod(obj, "titre");
/*   69 */       Object datyObj = CGenUtil.getValeurFieldByMethod(obj, "daty");
/*   70 */       Object heureObj = CGenUtil.getValeurFieldByMethod(obj, "heure");
/*   71 */       Object startHourObj = CGenUtil.getValeurFieldByMethod(obj, "startHour");
/*   72 */       Object themeObj = CGenUtil.getValeurFieldByMethod(obj, "id_Theme");
/*   73 */       Object descObj = CGenUtil.getValeurFieldByMethod(obj, "description");
/*   74 */       Object lienObj = CGenUtil.getValeurFieldByMethod(obj, "lien");
/*   75 */       Object idObjetObj = CGenUtil.getValeurFieldByMethod(obj, "idObjet");
/*   76 */       Object paramSupObj = CGenUtil.getValeurFieldByMethod(obj, "idObjet");
/*      */       
/*   78 */       String id = (idObj != null) ? String.valueOf(idObj) : "";
/*   79 */       String titre = (titreObj != null) ? String.valueOf(titreObj) : "Sans titre";
/*   80 */       String heure = (heureObj != null) ? String.valueOf(heureObj) : "00:00";
/*   81 */       String startHour = (startHourObj != null) ? String.valueOf(startHourObj) : "0";
/*   82 */       String theme = convertTheme((themeObj != null) ? String.valueOf(themeObj) : null);
/*   83 */       String description = (descObj != null) ? String.valueOf(descObj) : "";
/*   84 */       String lien = (descObj != null) ? String.valueOf(lienObj) : "";
/*   85 */       String idObjet = (descObj != null) ? String.valueOf(idObjetObj) : "";
/*   86 */       String paramSup = (descObj != null) ? String.valueOf(paramSupObj) : "";
/*      */       
/*   88 */       String dateStr = "";
/*   89 */       if (datyObj instanceof Date) {
/*   90 */         dateStr = (new SimpleDateFormat("yyyy-MM-dd")).format((Date)datyObj);
/*   91 */       } else if (datyObj != null) {
/*   92 */         dateStr = String.valueOf(datyObj);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*   98 */       titre = titre.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
/*      */ 
/*      */ 
/*      */       
/*  102 */       description = description.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
/*      */       
/*  104 */       json.append("  {\n");
/*  105 */       json.append("    \"id\": \"").append(id).append("\",\n");
/*  106 */       json.append("    \"date\": \"").append(dateStr).append("\",\n");
/*  107 */       json.append("    \"title\": \"").append(titre).append("\",\n");
/*  108 */       json.append("    \"time\": \"").append(heure).append("\",\n");
/*  109 */       json.append("    \"startHour\": ").append(startHour).append(",\n");
/*  110 */       json.append("    \"theme\": \"").append(theme).append("\",\n");
/*  111 */       json.append("    \"lien\": \"").append(lien).append("\",\n");
/*  112 */       json.append("    \"idObjet\": \"").append(idObjet).append("\",\n");
/*  113 */       json.append("    \"paramSup\": \"").append(paramSup).append("\",\n");
/*  114 */       json.append("    \"description\": \"").append(description).append("\"\n");
/*  115 */       json.append("  }");
/*      */       
/*  117 */       if (i < tab.length - 1) json.append(","); 
/*  118 */       json.append("\n");
/*      */     } 
/*  120 */     json.append("]");
/*  121 */     this.mockEventsData = json.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getHtml() {
/*  128 */     StringBuilder sb = new StringBuilder();
/*  129 */     sb.append("<div class=\"app-container\">\n");
/*  130 */     sb.append("    <header class=\"calendar-header\">\n");
/*  131 */     sb.append("        <div class=\"header-left\">\n");
/*  132 */     sb.append("            <h1 id=\"header-title\"></h1>\n");
/*  133 */     sb.append("            <p id=\"header-subtitle\"></p>\n");
/*  134 */     sb.append("        </div>\n");
/*  135 */     sb.append("        <div class=\"header-right\">\n");
/*  136 */     sb.append("            <div class=\"nav-arrows\">\n");
/*  137 */     sb.append("                <button class=\"icon-btn\" id=\"prevPeriodBtn\"><span class=\"material-symbols-rounded\">chevron_left</span></button>\n");
/*  138 */     sb.append("                <button class=\"icon-btn\" id=\"nextPeriodBtn\"><span class=\"material-symbols-rounded\">chevron_right</span></button>\n");
/*  139 */     sb.append("            </div>\n");
/*  140 */     sb.append("            <div class=\"view-toggles\">\n");
/*  141 */     sb.append("                <button class=\"toggle-btn\" data-view=\"day\">Jour</button>\n");
/*  142 */     sb.append("                <button class=\"toggle-btn active\" data-view=\"week\">Semaine</button>\n");
/*  143 */     sb.append("                <button class=\"toggle-btn\" data-view=\"month\">Mois</button>\n");
/*  144 */     sb.append("            </div>\n");
/*  145 */     sb.append("            <button class=\"today-btn\" id=\"goTodayBtn\">Aujourd'hui</button>\n");
/*  146 */     sb.append("            <div class=\"date-picker-wrapper\">\n");
/*  147 */     sb.append("                <button class=\"today-btn flex-btn\" id=\"datePickerBtn\">\n");
/*  148 */     sb.append("                    <span class=\"material-symbols-rounded\" style=\"font-size: 18px;\">calendar_month</span>\n");
/*  149 */     sb.append("                    <span id=\"datePickerText\"></span>\n");
/*  150 */     sb.append("                </button>\n");
/*  151 */     sb.append("                <div class=\"date-picker-popover\" id=\"datePickerPopover\">\n");
/*  152 */     sb.append("                    <div class=\"dp-header\">\n");
/*  153 */     sb.append("                        <button id=\"dpPrevMonth\"><span class=\"material-symbols-rounded\">chevron_left</span></button>\n");
/*  154 */     sb.append("                        <span id=\"dpMonthYear\"></span>\n");
/*  155 */     sb.append("                        <button id=\"dpNextMonth\"><span class=\"material-symbols-rounded\">chevron_right</span></button>\n");
/*  156 */     sb.append("                    </div>\n");
/*  157 */     sb.append("                    <div class=\"dp-weekdays\"><span>Lu</span><span>Ma</span><span>Me</span><span>Je</span><span>Ve</span><span>Sa</span><span>Di</span></div>\n");
/*  158 */     sb.append("                    <div class=\"dp-days-grid\" id=\"dpDaysGrid\"></div>\n");
/*  159 */     sb.append("                </div>\n");
/*  160 */     sb.append("            </div>\n");
/*  161 */     sb.append("        </div>\n");
/*  162 */     sb.append("    </header>\n");
/*  163 */     sb.append("    <div class=\"calendar-wrapper\" id=\"calendarWrapper\"></div>\n");
/*  164 */     sb.append("</div>\n");
/*      */ 
/*      */     
/*  167 */     sb.append("<div class=\"modal-overlay\" id=\"eventModalOverlay\">\n");
/*  168 */     sb.append("    <div class=\"event-modal\">\n");
/*  169 */     sb.append("        <button class=\"modal-close-btn\" id=\"closeModalBtn\"><span class=\"material-symbols-rounded\">close</span></button>\n");
/*  170 */     sb.append("        <h2 class=\"modal-title\" id=\"modalTitle\"></h2>\n");
/*  171 */     sb.append("        <div class=\"modal-meta\">\n");
/*  172 */     sb.append("            <div class=\"meta-item\"><span class=\"meta-icon material-symbols-rounded\">event</span><span id=\"modalDate\"></span></div>\n");
/*  173 */     sb.append("            <div class=\"meta-item\"><span class=\"meta-icon material-symbols-rounded\">schedule</span><span id=\"modalTime\"></span></div>\n");
/*  174 */     sb.append("        </div>\n");
/*  175 */     sb.append("        <div class=\"modal-description-container\">\n");
/*  176 */     sb.append("            <h3>Description</h3>\n");
/*  177 */     sb.append("            <p id=\"modalDescription\"></p>\n");
/*  178 */     sb.append("        </div>\n");
/*  179 */     sb.append("        <div class=\"modal-actions\"><a href='" + getLienPageDetail() + "' class=\"btn-primary\">Voir d&eacute;tails</a></div>\n");
/*  180 */     sb.append("    </div>\n");
/*  181 */     sb.append("</div>\n");
/*      */ 
/*      */     
/*  184 */     sb.append("<div class=\"dnd-toast\" id=\"dndToast\"></div>\n");
/*      */     
/*  186 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getCss() {
/*  193 */     StringBuilder sb = new StringBuilder();
/*  194 */     sb.append("<style>\n");
/*      */     
/*  196 */     sb.append(":root {\n");
/*  197 */     sb.append("    --primary-color: #2563eb;\n");
/*  198 */     sb.append("    --border-color: #e5e7eb;\n");
/*  199 */     sb.append("    --text-main: #111827;\n");
/*  200 */     sb.append("    --text-muted: #6b7280;\n");
/*  201 */     sb.append("    --bg-main: #ffffff;\n");
/*  202 */     sb.append("    --bg-hover: #f9fafb;\n");
/*  203 */     sb.append("    --hour-height: 80px;\n");
/*  204 */     sb.append("}\n");
/*      */     
/*  206 */     sb.append(".app-container {\n");
/*  207 */     sb.append("    background-color: var(--bg-main);\n");
/*  208 */     sb.append("    width: 100%;\n");
/*  209 */     sb.append("    border-radius: 12px;\n");
/*  210 */     sb.append("    border: 1px solid var(--border-color);\n");
/*  211 */     sb.append("    box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05);\n");
/*  212 */     sb.append("    display: flex;\n");
/*  213 */     sb.append("    flex-direction: column;\n");
/*  214 */     sb.append("}\n\n");
/*      */     
/*  216 */     sb.append(".calendar-header {\n");
/*  217 */     sb.append("    display: flex;\n");
/*  218 */     sb.append("    justify-content: space-between;\n");
/*  219 */     sb.append("    align-items: center;\n");
/*  220 */     sb.append("    padding: 20px 24px;\n");
/*  221 */     sb.append("    border-bottom: 1px solid var(--border-color);\n");
/*  222 */     sb.append("    flex-wrap: wrap;\n");
/*  223 */     sb.append("    gap: 16px;\n");
/*  224 */     sb.append("}\n");
/*  225 */     sb.append(".header-left h1 { font-size: 24px; font-weight: 600;font-family: DM Sans;margin:0; }\n");
/*  226 */     sb.append(".header-left h1 span { font-weight: 400; }\n");
/*  227 */     sb.append(".header-left p { font-size: 14px; color: var(--text-muted); margin-top: 4px; margin:0;}\n");
/*  228 */     sb.append(".header-right { display: flex; align-items: center; gap: 16px; }\n\n");
/*      */     
/*  230 */     sb.append("button {\n");
/*  231 */     sb.append("    font-family: 'DM Sans', sans-serif; cursor: pointer;\n");
/*  232 */     sb.append("    background: #fff; border: 1px solid var(--border-color);\n");
/*  233 */     sb.append("    border-radius: 6px; font-size: 14px; font-weight: 500;\n");
/*  234 */     sb.append("    color: var(--text-main); padding: 8px 16px; transition: all 0.2s;\n");
/*  235 */     sb.append("}\n");
/*  236 */     sb.append("button:hover { background: var(--bg-hover); }\n\n");
/*      */     
/*  238 */     sb.append(".nav-arrows { display: flex; }\n");
/*  239 */     sb.append(".nav-arrows .icon-btn { padding: 8px 12px; }\n");
/*  240 */     sb.append(".nav-arrows .icon-btn:first-child { border-radius: 6px 0 0 6px; }\n");
/*  241 */     sb.append(".nav-arrows .icon-btn:last-child { border-radius: 0 6px 6px 0; border-left: none; }\n\n");
/*      */     
/*  243 */     sb.append(".view-toggles { display: flex; }\n");
/*  244 */     sb.append(".view-toggles .toggle-btn { border-radius: 0; border-right: none; }\n");
/*  245 */     sb.append(".view-toggles .toggle-btn:first-child { border-radius: 6px 0 0 6px; }\n");
/*  246 */     sb.append(".view-toggles .toggle-btn:last-child { border-radius: 0 6px 6px 0; border-right: 1px solid var(--border-color); }\n");
/*  247 */     sb.append(".view-toggles .toggle-btn.active { background-color: var(--primary-color); color: white; border-color: var(--primary-color); }\n\n");
/*      */     
/*  249 */     sb.append(".calendar-wrapper {\n");
/*  250 */     sb.append("    overflow: auto;\n");
/*  251 */     sb.append("    flex-grow: 1;\n");
/*  252 */     sb.append("}\n\n");
/*      */     
/*  254 */     sb.append(".calendar-grid { display: grid; }\n");
/*  255 */     sb.append(".calendar-grid.week-view { grid-template-columns: 80px repeat(7, 1fr); min-width: 900px; }\n");
/*  256 */     sb.append(".calendar-grid.day-view { grid-template-columns: 80px 1fr; min-width: 500px; }\n\n");
/*      */     
/*  258 */     sb.append(".grid-header {\n");
/*  259 */     sb.append("    padding: 16px 8px; font-size: 14px; font-weight: 500; text-align: left;\n");
/*  260 */     sb.append("    border-bottom: 1px solid var(--border-color); border-right: 1px solid var(--border-color);\n");
/*  261 */     sb.append("    background-color: var(--bg-main); position: sticky; top: 0; z-index: 10;\n");
/*  262 */     sb.append("}\n");
/*  263 */     sb.append(".grid-header span { font-weight: 700; }\n\n");
/*      */     
/*  265 */     sb.append(".time-column { border-right: 1px solid var(--border-color); }\n");
/*  266 */     sb.append(".time-slot { height: var(--hour-height); padding-top: 8px; text-align: center; font-size: 13px; color: var(--text-muted); border-bottom: 1px solid var(--border-color); }\n\n");
/*      */     
/*  268 */     sb.append(".day-column {\n");
/*  269 */     sb.append("    border-right: 1px solid var(--border-color); position: relative;\n");
/*  270 */     sb.append("    background-image: linear-gradient(to bottom, transparent calc(var(--hour-height) - 1px), var(--border-color) calc(var(--hour-height) - 1px));\n");
/*  271 */     sb.append("    background-size: 100% var(--hour-height);\n");
/*  272 */     sb.append("}\n");
/*  273 */     sb.append(".day-column:last-child { border-right: none; }\n\n");
/*      */     
/*  275 */     sb.append(".event-card {\n");
/*  276 */     sb.append("    position: absolute; left: 8px; right: 8px; border-radius: 6px; padding: 8px;\n");
/*  277 */     sb.append("    font-size: 12px; display: flex; flex-direction: column; gap: 4px;\n");
/*  278 */     sb.append("    box-shadow: 0 1px 2px rgba(0,0,0,0.05); cursor: grab; transition: transform 0.1s, opacity 0.2s;\n");
/*  279 */     sb.append("}\n");
/*  280 */     sb.append(".event-card:hover { transform: scale(1.02); z-index: 5; }\n");
/*  281 */     sb.append(".event-card.dragging { opacity: 0.4; cursor: grabbing; z-index: 20; }\n");
/*  282 */     sb.append(".event-title { font-weight: 700; line-height: 1.2; }\n");
/*  283 */     sb.append(".event-time { font-weight: 500; align-self: flex-end; }\n\n");
/*      */     
/*  285 */     sb.append(".month-view {\n");
/*  286 */     sb.append("    display: grid;\n");
/*  287 */     sb.append("    grid-template-columns: 60px repeat(7, minmax(0, 1fr));\n");
/*  288 */     sb.append("    min-width: 0;\n");
/*  289 */     sb.append("    width: 100%;\n");
/*  290 */     sb.append("    table-layout: fixed;\n");
/*  291 */     sb.append("}\n\n");
/*      */     
/*  293 */     sb.append(".month-cell {\n");
/*  294 */     sb.append("    border-right: 1px solid var(--border-color);\n");
/*  295 */     sb.append("    border-bottom: 1px solid var(--border-color);\n");
/*  296 */     sb.append("    min-height: 120px;\n");
/*  297 */     sb.append("    padding: 8px;\n");
/*  298 */     sb.append("    display: flex;\n");
/*  299 */     sb.append("    flex-direction: column;\n");
/*  300 */     sb.append("    gap: 4px;\n");
/*  301 */     sb.append("    overflow: visible;\n");
/*  302 */     sb.append("    position: relative;\n");
/*  303 */     sb.append("    min-width: 0;\n");
/*  304 */     sb.append("    word-break: break-word;\n");
/*  305 */     sb.append("}\n");
/*      */     
/*  307 */     sb.append(".month-cell.week-col {\n");
/*  308 */     sb.append("    font-weight: 700; font-size: 12px; padding-top: 16px; text-align: center; background-color: #fafafa;\n");
/*  309 */     sb.append("}\n");
/*  310 */     sb.append(".month-cell .date-number { font-weight: 700; font-size: 14px; text-align: right; margin-bottom: 4px; }\n\n");
/*      */     
/*  312 */     sb.append(".month-event {\n");
/*  313 */     sb.append("    border-radius: 4px; padding: 4px 6px; font-size: 11px;\n");
/*  314 */     sb.append("    cursor: grab; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;\n");
/*  315 */     sb.append("    display: flex; justify-content: space-between; gap: 4px;\n");
/*  316 */     sb.append("    transition: opacity 0.2s;\n");
/*  317 */     sb.append("}\n");
/*  318 */     sb.append(".month-event.dragging { opacity: 0.4; cursor: grabbing; }\n");
/*  319 */     sb.append(".month-event .evt-title { font-weight: 700; overflow: hidden; text-overflow: ellipsis; }\n\n");
/*      */     
/*  321 */     sb.append(".theme-red { background-color: #fee2e2; color: #dc2626; border-left: 3px solid #dc2626; }\n");
/*  322 */     sb.append(".theme-yellow { background-color: #fef3c7; color: #d97706; border-left: 3px solid #d97706; }\n");
/*  323 */     sb.append(".theme-green { background-color: #dcfce7; color: #16a34a; border-left: 3px solid #16a34a; }\n");
/*  324 */     sb.append(".theme-purple { background-color: #f3e8ff; color: #9333ea; border-left: 3px solid #9333ea; }\n");
/*  325 */     sb.append(".theme-blue { background-color: #e0f2fe; color: #0284c7; border-left: 3px solid #0284c7; }\n\n");
/*      */     
/*  327 */     sb.append(".more-events-container { position: relative; margin-top: auto; padding-top: 4px; }\n");
/*  328 */     sb.append(".more-events { font-size: 11px; color: var(--primary-color); cursor: pointer; font-weight: 500; display: inline-block; }\n");
/*  329 */     sb.append(".more-events:hover { text-decoration: underline; }\n\n");
/*      */     
/*  331 */     sb.append(".events-tooltip {\n");
/*  332 */     sb.append("    visibility: hidden; opacity: 0; position: absolute; bottom: 100%; left: 50%; transform: translateX(-50%);\n");
/*  333 */     sb.append("    background-color: #ffffff; border: 1px solid var(--border-color);\n");
/*  334 */     sb.append("    box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);\n");
/*  335 */     sb.append("    border-radius: 8px; padding: 12px; width: max-content; max-width: 220px;\n");
/*  336 */     sb.append("    z-index: 100; transition: opacity 0.2s ease, visibility 0.2s ease;\n");
/*  337 */     sb.append("    display: flex; flex-direction: column; gap: 6px; margin-bottom: 8px;\n");
/*  338 */     sb.append("}\n");
/*  339 */     sb.append(".events-tooltip::after {\n");
/*  340 */     sb.append("    content: ''; position: absolute; top: 100%; left: 50%; margin-left: -6px;\n");
/*  341 */     sb.append("    border-width: 6px; border-style: solid; border-color: #ffffff transparent transparent transparent;\n");
/*  342 */     sb.append("}\n");
/*  343 */     sb.append(".more-events-container:hover .events-tooltip { visibility: visible; opacity: 1; }\n");
/*  344 */     sb.append(".tooltip-event { font-size: 11px; padding: 6px; border-radius: 4px; white-space: normal; text-align: left; cursor: pointer; }\n");
/*  345 */     sb.append(".tooltip-event:hover { filter: brightness(0.95); transform: scale(1.02); transition: all 0.1s; }\n\n");
/*      */     
/*  347 */     sb.append(".month-cell.out-of-month { background-color: #f9fafb; }\n");
/*  348 */     sb.append(".month-cell.out-of-month .date-number { color: #9ca3af; }\n");
/*  349 */     sb.append(".month-cell.is-today .date-number { background: var(--primary-color); color: white; display: inline-block; padding: 2px 6px; border-radius: 12px; }\n\n");
/*      */ 
/*      */     
/*  352 */     sb.append("/* --- DRAG & DROP --- */\n");
/*      */     
/*  354 */     sb.append(".month-cell.dnd-over {\n");
/*  355 */     sb.append("    background-color: #eff6ff;\n");
/*  356 */     sb.append("    outline: 2px dashed var(--primary-color);\n");
/*  357 */     sb.append("    outline-offset: -2px;\n");
/*  358 */     sb.append("}\n");
/*      */     
/*  360 */     sb.append(".day-column.dnd-over {\n");
/*  361 */     sb.append("    background-color: rgba(37, 99, 235, 0.05);\n");
/*  362 */     sb.append("}\n");
/*      */     
/*  364 */     sb.append(".dnd-ghost {\n");
/*  365 */     sb.append("    position: fixed;\n");
/*  366 */     sb.append("    pointer-events: none;\n");
/*  367 */     sb.append("    z-index: 9999;\n");
/*  368 */     sb.append("    border-radius: 6px;\n");
/*  369 */     sb.append("    padding: 8px 12px;\n");
/*  370 */     sb.append("    font-size: 12px;\n");
/*  371 */     sb.append("    font-weight: 700;\n");
/*  372 */     sb.append("    font-family: 'DM Sans', sans-serif;\n");
/*  373 */     sb.append("    box-shadow: 0 8px 24px rgba(0,0,0,0.18);\n");
/*  374 */     sb.append("    opacity: 0.92;\n");
/*  375 */     sb.append("    transform: rotate(2deg) scale(1.04);\n");
/*  376 */     sb.append("    transition: transform 0.1s;\n");
/*  377 */     sb.append("    white-space: nowrap;\n");
/*  378 */     sb.append("    max-width: 200px;\n");
/*  379 */     sb.append("    overflow: hidden;\n");
/*  380 */     sb.append("    text-overflow: ellipsis;\n");
/*  381 */     sb.append("}\n");
/*      */     
/*  383 */     sb.append(".dnd-time-indicator {\n");
/*  384 */     sb.append("    position: absolute;\n");
/*  385 */     sb.append("    left: 0; right: 0;\n");
/*  386 */     sb.append("    height: 2px;\n");
/*  387 */     sb.append("    background: var(--primary-color);\n");
/*  388 */     sb.append("    pointer-events: none;\n");
/*  389 */     sb.append("    z-index: 30;\n");
/*  390 */     sb.append("}\n");
/*  391 */     sb.append(".dnd-time-indicator::before {\n");
/*  392 */     sb.append("    content: attr(data-time);\n");
/*  393 */     sb.append("    position: absolute;\n");
/*  394 */     sb.append("    left: 4px; top: -10px;\n");
/*  395 */     sb.append("    background: var(--primary-color);\n");
/*  396 */     sb.append("    color: white;\n");
/*  397 */     sb.append("    font-size: 10px;\n");
/*  398 */     sb.append("    font-weight: 700;\n");
/*  399 */     sb.append("    padding: 1px 5px;\n");
/*  400 */     sb.append("    border-radius: 8px;\n");
/*  401 */     sb.append("}\n");
/*      */     
/*  403 */     sb.append("@keyframes dnd-shake {\n");
/*  404 */     sb.append("    0%,100% { transform: translateX(0); }\n");
/*  405 */     sb.append("    20%     { transform: translateX(-6px); }\n");
/*  406 */     sb.append("    40%     { transform: translateX(6px); }\n");
/*  407 */     sb.append("    60%     { transform: translateX(-4px); }\n");
/*  408 */     sb.append("    80%     { transform: translateX(4px); }\n");
/*  409 */     sb.append("}\n");
/*  410 */     sb.append(".dnd-rollback { animation: dnd-shake 0.4s ease; }\n\n");
/*      */     
/*  412 */     sb.append(".dnd-toast {\n");
/*  413 */     sb.append("    position: fixed; bottom: 24px; left: 50%; transform: translateX(-50%) translateY(20px);\n");
/*  414 */     sb.append("    background: #1f2937; color: white;\n");
/*  415 */     sb.append("    padding: 10px 20px; border-radius: 8px; font-size: 13px; font-weight: 500;\n");
/*  416 */     sb.append("    font-family: 'DM Sans', sans-serif;\n");
/*  417 */     sb.append("    box-shadow: 0 4px 12px rgba(0,0,0,0.2);\n");
/*  418 */     sb.append("    opacity: 0; transition: opacity 0.3s, transform 0.3s; z-index: 9998;\n");
/*  419 */     sb.append("    pointer-events: none;\n");
/*  420 */     sb.append("}\n");
/*  421 */     sb.append(".dnd-toast.show { opacity: 1; transform: translateX(-50%) translateY(0); }\n");
/*  422 */     sb.append(".dnd-toast.error { background: #dc2626; }\n");
/*  423 */     sb.append(".dnd-toast.success { background: #16a34a; }\n\n");
/*      */     
/*  425 */     sb.append(".modal-overlay {\n");
/*  426 */     sb.append("    position: fixed; top: 0; left: 0; right: 0; bottom: 0; background-color: rgba(0, 0, 0, 0.4);\n");
/*  427 */     sb.append("    display: flex; justify-content: center; align-items: center; z-index: 1000;\n");
/*  428 */     sb.append("    opacity: 0; visibility: hidden; transition: opacity 0.2s ease, visibility 0.2s ease; backdrop-filter: blur(2px);\n");
/*  429 */     sb.append("}\n");
/*  430 */     sb.append(".modal-overlay.active { opacity: 1; visibility: visible; }\n");
/*  431 */     sb.append(".event-modal {\n");
/*  432 */     sb.append("    background-color: #ffffff; border-radius: 12px; width: 90%; max-width: 420px; padding: 24px; position: relative;\n");
/*  433 */     sb.append("    box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);\n");
/*  434 */     sb.append("    transform: translateY(20px) scale(0.95); transition: transform 0.2s ease;\n");
/*  435 */     sb.append("}\n");
/*  436 */     sb.append(".modal-overlay.active .event-modal { transform: translateY(0) scale(1); }\n");
/*  437 */     sb.append(".modal-close-btn {\n");
/*  438 */     sb.append("    position: absolute; top: 16px; right: 16px; background: #f3f4f6; border: none; border-radius: 50%;\n");
/*  439 */     sb.append("    width: 32px; height: 32px; display: flex; align-items: center; justify-content: center; font-size: 20px;\n");
/*  440 */     sb.append("    cursor: pointer; color: var(--text-muted); padding: 0;\n");
/*  441 */     sb.append("}\n");
/*  442 */     sb.append(".modal-close-btn:hover { background: #e5e7eb; color: var(--text-main); }\n");
/*  443 */     sb.append(".modal-title { font-size: 20px; font-weight: 600; margin-bottom: 16px; padding-right: 32px; line-height: 1.3;font-family: DM Sans; }\n");
/*  444 */     sb.append(".modal-meta { display: flex; gap: 16px; margin-bottom: 24px; }\n");
/*  445 */     sb.append(".meta-item { display: flex; align-items: center; gap: 6px; font-size: 13px; font-weight: 500; color: var(--text-muted); }\n");
/*  446 */     sb.append(".modal-description-container h3 { font-size: 14px; font-weight: 700; margin-bottom: 8px; color: var(--text-main);font-family: DM Sans; }\n");
/*  447 */     sb.append(".modal-description-container p { font-size: 13px; color: var(--text-muted); line-height: 1.6; margin-bottom: 24px; }\n");
/*  448 */     sb.append(".modal-actions { display: flex; justify-content: flex-start; }\n");
/*  449 */     sb.append(".btn-primary {\n");
/*  450 */     sb.append("    background-color: #2b68d9; color: white; border: none; padding: 10px 24px;\n");
/*  451 */     sb.append("    border-radius: 8px; font-size: 14px; font-weight: 500; cursor: pointer; transition: background-color 0.2s;\n");
/*  452 */     sb.append("    font-family: 'DM Sans', sans-serif;\n");
/*  453 */     sb.append("}\n");
/*  454 */     sb.append(".btn-primary:hover { background-color: #1661ed; }\n\n");
/*      */     
/*  456 */     sb.append(".date-picker-wrapper { position: relative; }\n");
/*  457 */     sb.append(".date-picker-popover {\n");
/*  458 */     sb.append("    position: absolute; top: calc(100% + 8px); right: 0; width: 260px; background: #ffffff;\n");
/*  459 */     sb.append("    border: 1px solid var(--border-color); border-radius: 8px;\n");
/*  460 */     sb.append("    box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);\n");
/*  461 */     sb.append("    z-index: 2000; padding: 12px; opacity: 0; visibility: hidden; transform: translateY(-10px); transition: all 0.2s ease;\n");
/*  462 */     sb.append("}\n");
/*  463 */     sb.append(".date-picker-popover.active { opacity: 1; visibility: visible; transform: translateY(0); }\n");
/*  464 */     sb.append(".dp-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px; font-weight: 700; font-size: 14px; }\n");
/*  465 */     sb.append(".dp-header button { padding: 4px 8px; border: none; background: transparent; border-radius: 4px; }\n");
/*  466 */     sb.append(".dp-header button:hover { background: #f3f4f6; }\n");
/*  467 */     sb.append(".dp-weekdays { display: grid; grid-template-columns: repeat(7, 1fr); text-align: center; font-size: 11px; font-weight: 700; color: var(--text-muted); margin-bottom: 8px; }\n");
/*  468 */     sb.append(".dp-days-grid { display: grid; grid-template-columns: repeat(7, 1fr); gap: 2px; }\n");
/*  469 */     sb.append(".dp-day { padding: 6px 0; text-align: center; font-size: 12px; border-radius: 4px; cursor: pointer; color: var(--text-main); transition: background 0.1s; }\n");
/*  470 */     sb.append(".dp-day:hover { background: #f3f4f6; }\n");
/*  471 */     sb.append(".dp-day.dp-other-month { color: #d1d5db; }\n");
/*  472 */     sb.append(".dp-day.dp-selected { background: var(--primary-color); color: white; font-weight: 700; }\n\n");
/*      */     
/*  474 */     sb.append(".icon-btn, .dp-header button, .modal-close-btn { display: flex; align-items: center; justify-content: center; }\n");
/*  475 */     sb.append(".material-symbols-rounded { font-size: 20px; }\n");
/*  476 */     sb.append(".meta-icon.material-symbols-rounded { font-size: 18px; }\n");
/*  477 */     sb.append(".flex-btn { display: flex; align-items: center; justify-content: center; gap: 6px; }\n\n");
/*      */     
/*  479 */     sb.append(".current-time-indicator {\n");
/*  480 */     sb.append("    position: absolute; left: 0; right: 0; height: 2px; background-color: #ea4335; z-index: 50; pointer-events: none;\n");
/*  481 */     sb.append("}\n");
/*  482 */     sb.append(".current-time-indicator::before {\n");
/*  483 */     sb.append("    content: attr(data-time); position: absolute; left: -54px; top: -9px; background: #ea4335; color: white;\n");
/*  484 */     sb.append("    font-size: 11px; font-weight: 700; padding: 2px 6px; border-radius: 10px;\n");
/*  485 */     sb.append("}\n");
/*  486 */     sb.append(".current-time-indicator::after {\n");
/*  487 */     sb.append("    content: ''; position: absolute; left: -5px; top: -4px; width: 10px; height: 10px; background: #ea4335; border-radius: 50%;\n");
/*  488 */     sb.append("}\n");
/*      */     
/*  490 */     sb.append("@keyframes spin {\n");
/*  491 */     sb.append("    to { transform: rotate(360deg); }\n");
/*  492 */     sb.append("}\n");
/*      */     
/*  494 */     sb.append("</style>\n");
/*  495 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getJs() {
/*  502 */     StringBuilder sb = new StringBuilder();
/*  503 */     sb.append("<script>\n");
/*      */ 
/*      */     
/*  506 */     sb.append("const CalendarConfig = {\n");
/*  507 */     sb.append("    nomTable:  '").append(this.nomTable).append("',\n");
/*  508 */     sb.append("    nomClasse: '").append(this.nomClasse).append("'\n");
/*  509 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  512 */     sb.append("const FilterBuilder = {\n");
/*  513 */     sb.append("    build: function() {\n");
/*  514 */     sb.append("        const conditions = [];\n");
/*  515 */     sb.append("        const id = document.getElementById('id')?.value?.trim();\n");
/*  516 */     sb.append("        const titre = document.getElementById('titre')?.value?.trim();\n");
/*  517 */     sb.append("        const description = document.getElementById('description')?.value?.trim();\n");
/*  518 */     sb.append("        const theme = document.getElementById('id_Theme')?.value?.trim();\n");
/*  519 */     sb.append("        if (id)          conditions.push(`id = '${id}'`);\n");
/*  520 */     sb.append("        if (titre)       conditions.push(`titre LIKE '%${titre}%'`);\n");
/*  521 */     sb.append("        if (description) conditions.push(`description LIKE '%${description}%'`);\n");
/*  522 */     sb.append("        if (theme && theme !== '%') conditions.push(`id_Theme = '${theme}'`);\n");
/*  523 */     sb.append("        return conditions.join(' AND ');\n");
/*  524 */     sb.append("    }\n");
/*  525 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  528 */     sb.append("const CalendarCache = {\n");
/*  529 */     sb.append("    data: {},\n");
/*  530 */     sb.append("    hasKey: function(key) { return !!this.data[key]; },\n");
/*  531 */     sb.append("    getKey: function(key) { return this.data[key]; },\n");
/*  532 */     sb.append("    setKey: function(key, events) { this.data[key] = events; },\n");
/*  533 */     sb.append("    invalidateAll: function() { this.data = {}; }\n");
/*  534 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  537 */     sb.append("const CalendarLoader = {\n");
/*  538 */     sb.append("    showLoader: function() {\n");
/*  539 */     sb.append("        const wrapper = document.getElementById('calendarWrapper');\n");
/*  540 */     sb.append("        wrapper.innerHTML = '<div style=\"display:flex;justify-content:center;align-items:center;height:300px;flex-direction:column;gap:12px;\">'\n");
/*  541 */     sb.append("            + '<div style=\"width:40px;height:40px;border:4px solid #e5e7eb;border-top-color:#2563eb;border-radius:50%;animation:spin 0.8s linear infinite;\"></div>'\n");
/*  542 */     sb.append("            + '<span style=\"color:#6b7280;font-size:14px;\">Chargement...</span>'\n");
/*  543 */     sb.append("            + '</div>';\n");
/*  544 */     sb.append("    },\n");
/*  545 */     sb.append("    load: function(periode, onSuccess) {\n");
/*  546 */     sb.append("        const aWhere = FilterBuilder.build();\n");
/*  547 */     sb.append("        const daty1 = document.getElementById('daty1')?.value?.trim() || '';\n");
/*  548 */     sb.append("        const daty2 = document.getElementById('daty2')?.value?.trim() || '';\n");
/*  549 */     sb.append("        const cacheKey = `${periode}__${aWhere}__${daty1}__${daty2}`;\n");
/*  550 */     sb.append("        if (CalendarCache.hasKey(cacheKey)) {\n");
/*  551 */     sb.append("            CalendarState.events = CalendarCache.getKey(cacheKey);\n");
/*  552 */     sb.append("            onSuccess();\n");
/*  553 */     sb.append("            return;\n");
/*  554 */     sb.append("        }\n");
/*  555 */     sb.append("        if (!CalendarConfig.nomTable || !CalendarConfig.nomClasse) {\n");
/*  556 */     sb.append("            onSuccess();\n");
/*  557 */     sb.append("            return;\n");
/*  558 */     sb.append("        }\n");
/*  559 */     sb.append("        this.showLoader();\n");
/*  560 */     sb.append("        const params = new URLSearchParams({\n");
/*  561 */     sb.append("            nomTable:  CalendarConfig.nomTable,\n");
/*  562 */     sb.append("            nomClasse: CalendarConfig.nomClasse,\n");
/*  563 */     sb.append("            periode:   periode,\n");
/*  564 */     sb.append("            aWhere:    aWhere,\n");
/*  565 */     sb.append("            daty1:     daty1,\n");
/*  566 */     sb.append("            daty2:     daty2\n");
/*  567 */     sb.append("        });\n");
/*  568 */     sb.append("        fetch(`/asynclocation/calendrier-data?${params}`)\n");
/*  569 */     sb.append("            .then(res => {\n");
/*  570 */     sb.append("                if (!res.ok) return res.text().then(txt => { throw new Error(`HTTP ${res.status} : ${txt}`); });\n");
/*  571 */     sb.append("                return res.json();\n");
/*  572 */     sb.append("            })\n");
/*  573 */     sb.append("            .then(data => {\n");
/*  574 */     sb.append("                CalendarCache.setKey(cacheKey, data.events);\n");
/*  575 */     sb.append("                CalendarState.events = data.events;\n");
/*  576 */     sb.append("                onSuccess();\n");
/*  577 */     sb.append("            })\n");
/*  578 */     sb.append("            .catch(err => {\n");
/*  579 */     sb.append("                console.error('Erreur chargement calendrier:', err);\n");
/*  580 */     sb.append("                const wrapper = document.getElementById('calendarWrapper');\n");
/*  581 */     sb.append("                wrapper.innerHTML = `<div style=\"display:flex;justify-content:center;align-items:center;height:200px;flex-direction:column;gap:8px;\">`\n");
/*  582 */     sb.append("                    + `<span style=\"font-size:24px;\">&#9888;</span>`\n");
/*  583 */     sb.append("                    + `<span style=\"color:#dc2626;font-size:14px;font-weight:600;\">Erreur de chargement</span>`\n");
/*  584 */     sb.append("                    + `<span style=\"color:#6b7280;font-size:12px;\">${err.message}</span>`\n");
/*  585 */     sb.append("                    + `</div>`;\n");
/*  586 */     sb.append("            });\n");
/*  587 */     sb.append("    },\n");
/*  588 */     sb.append("    getPeriode: function(date) {\n");
/*  589 */     sb.append("        return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}`;\n");
/*  590 */     sb.append("    }\n");
/*  591 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  594 */     sb.append("const CalendarUtils = {\n");
/*  595 */     sb.append("    toYMD: (date) => `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`,\n");
/*  596 */     sb.append("    getMonday: (d) => { const date = new Date(d); const day = date.getDay(); const diff = date.getDate() - day + (day === 0 ? -6 : 1); return new Date(date.setDate(diff)); },\n");
/*  597 */     sb.append("    getWeekNumber: (d) => { const date = new Date(d.getTime()); date.setHours(0, 0, 0, 0); date.setDate(date.getDate() + 3 - (date.getDay() + 6) % 7); const week1 = new Date(date.getFullYear(), 0, 4); return 1 + Math.round(((date.getTime() - week1.getTime()) / 86400000 - 3 + (week1.getDay() + 6) % 7) / 7); },\n");
/*      */     
/*  599 */     sb.append("    roundToHalfHour: (decimalHour) => Math.round(decimalHour * 2) / 2,\n");
/*      */     
/*  601 */     sb.append("    decimalToHHMM: (decimal) => {\n");
/*  602 */     sb.append("        const h = Math.floor(decimal);\n");
/*  603 */     sb.append("        const m = Math.round((decimal - h) * 60);\n");
/*  604 */     sb.append("        return `${String(h).padStart(2,'0')}:${String(m).padStart(2,'0')}`;\n");
/*  605 */     sb.append("    }\n");
/*  606 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  609 */     sb.append("const CalendarState = {\n");
/*  610 */     sb.append("    events: ").append(getMockEventsData()).append(",\n");
/*  611 */     sb.append("    currentView: 'month',\n");
/*  612 */     sb.append("    selectedDate: new Date(),\n");
/*  613 */     sb.append("    dpDate: new Date(),\n");
/*  614 */     sb.append("    monthNames:['Janvier', 'F\\u00e9vrier', 'Mars', 'Avril', 'Mai', 'Juin', 'Juillet', 'Ao\\u00fbt', 'Septembre', 'Octobre', 'Novembre', 'D\\u00e9cembre'],\n");
/*  615 */     sb.append("    monthNamesShort:['Jan', 'F\\u00e9v', 'Mar', 'Avr', 'Mai', 'Juin', 'Juil', 'Ao\\u00fbt', 'Sep', 'Oct', 'Nov', 'D\\u00e9c'],\n");
/*  616 */     sb.append("    daysOfWeek:['Lundi', 'Mardi', 'Mercredi', 'Jeudi', 'Vendredi', 'Samedi', 'Dimanche'],\n");
/*  617 */     sb.append("    navigate: function(direction) {\n");
/*  618 */     sb.append("        if (this.currentView === 'day') this.selectedDate.setDate(this.selectedDate.getDate() + direction);\n");
/*  619 */     sb.append("        else if (this.currentView === 'week') this.selectedDate.setDate(this.selectedDate.getDate() + (direction * 7));\n");
/*  620 */     sb.append("        else if (this.currentView === 'month') {\n");
/*  621 */     sb.append("            const targetMonth = this.selectedDate.getMonth() + direction;\n");
/*  622 */     sb.append("            const expectedMonth = (targetMonth % 12 + 12) % 12;\n");
/*  623 */     sb.append("            this.selectedDate.setMonth(targetMonth);\n");
/*  624 */     sb.append("            if (this.selectedDate.getMonth() !== expectedMonth) this.selectedDate.setDate(0);\n");
/*  625 */     sb.append("        }\n");
/*  626 */     sb.append("    }\n");
/*  627 */     sb.append("};\n\n");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  632 */     sb.append("const DragDropManager = {\n");
/*  633 */     sb.append("    dragging: null,      // { eventId, originalDate, originalHeure, originalStartHour, element }\n");
/*  634 */     sb.append("    ghost: null,\n");
/*  635 */     sb.append("    offsetY: 0,\n");
/*  636 */     sb.append("    lastOverCol: null,\n");
/*  637 */     sb.append("    timeIndicator: null,\n");
/*  638 */     sb.append("\n");
/*      */ 
/*      */     
/*  641 */     sb.append("    showToast: function(message, type) {\n");
/*  642 */     sb.append("        const toast = document.getElementById('dndToast');\n");
/*  643 */     sb.append("        toast.textContent = message;\n");
/*  644 */     sb.append("        toast.className = 'dnd-toast ' + (type || '');\n");
/*  645 */     sb.append("        void toast.offsetWidth;\n");
/*  646 */     sb.append("        toast.classList.add('show');\n");
/*  647 */     sb.append("        clearTimeout(this._toastTimer);\n");
/*  648 */     sb.append("        this._toastTimer = setTimeout(() => toast.classList.remove('show'), 3000);\n");
/*  649 */     sb.append("    },\n");
/*  650 */     sb.append("\n");
/*      */ 
/*      */     
/*  653 */     sb.append("    createGhost: function(title, themeClass) {\n");
/*  654 */     sb.append("        const ghost = document.createElement('div');\n");
/*  655 */     sb.append("        ghost.className = `dnd-ghost ${themeClass}`;\n");
/*  656 */     sb.append("        ghost.textContent = title;\n");
/*  657 */     sb.append("        document.body.appendChild(ghost);\n");
/*  658 */     sb.append("        this.ghost = ghost;\n");
/*  659 */     sb.append("    },\n");
/*  660 */     sb.append("\n");
/*      */ 
/*      */     
/*  663 */     sb.append("    removeGhost: function() {\n");
/*  664 */     sb.append("        if (this.ghost) { this.ghost.remove(); this.ghost = null; }\n");
/*  665 */     sb.append("    },\n");
/*  666 */     sb.append("\n");
/*      */ 
/*      */     
/*  669 */     sb.append("    moveGhost: function(clientX, clientY) {\n");
/*  670 */     sb.append("        if (!this.ghost) return;\n");
/*  671 */     sb.append("        this.ghost.style.left = (clientX + 14) + 'px';\n");
/*  672 */     sb.append("        this.ghost.style.top  = (clientY - 10) + 'px';\n");
/*  673 */     sb.append("    },\n");
/*  674 */     sb.append("\n");
/*      */ 
/*      */     
/*  677 */     sb.append("    removeTimeIndicator: function() {\n");
/*  678 */     sb.append("        if (this.timeIndicator) { this.timeIndicator.remove(); this.timeIndicator = null; }\n");
/*  679 */     sb.append("    },\n");
/*  680 */     sb.append("\n");
/*      */ 
/*      */     
/*  683 */     sb.append("    clearDndOver: function() {\n");
/*  684 */     sb.append("        document.querySelectorAll('.dnd-over').forEach(el => el.classList.remove('dnd-over'));\n");
/*  685 */     sb.append("    },\n");
/*  686 */     sb.append("\n");
/*      */ 
/*      */     
/*  689 */     sb.append("    rollback: function() {\n");
/*  690 */     sb.append("        const el = this.dragging ? this.dragging.element : null;\n");
/*  691 */     sb.append("        if (el) {\n");
/*  692 */     sb.append("            el.classList.remove('dragging');\n");
/*  693 */     sb.append("            el.classList.add('dnd-rollback');\n");
/*  694 */     sb.append("            setTimeout(() => el.classList.remove('dnd-rollback'), 500);\n");
/*  695 */     sb.append("        }\n");
/*  696 */     sb.append("        this.showToast('\\u00c9chec du d\\u00e9placement \\u2014 annul\\u00e9', 'error');\n");
/*  697 */     sb.append("    },\n");
/*  698 */     sb.append("\n");
/*      */ 
/*      */     
/*  701 */     sb.append("    saveToServer: function(eventId, newDate, newHeure, newStartHour, onSuccess, onError) {\n");
/*  702 */     sb.append("        const params = new URLSearchParams({\n");
/*  703 */     sb.append("            id:         eventId,\n");
/*  704 */     sb.append("            nomTable:   CalendarConfig.nomTable,\n");
/*  705 */     sb.append("            nomClasse:  CalendarConfig.nomClasse,\n");
/*  706 */     sb.append("            daty:       newDate,\n");
/*  707 */     sb.append("            heure:      newHeure,\n");
/*  708 */     sb.append("            startHour:  String(newStartHour)\n");
/*  709 */     sb.append("        });\n");
/*  710 */     sb.append("        fetch('/asynclocation/calendrier-data', {\n");
/*  711 */     sb.append("            method: 'POST',\n");
/*  712 */     sb.append("            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },\n");
/*  713 */     sb.append("            body: params.toString()\n");
/*  714 */     sb.append("        })\n");
/*  715 */     sb.append("        .then(res => {\n");
/*  716 */     sb.append("            if (!res.ok) return res.json().then(d => { throw new Error(d.error || 'Erreur serveur'); });\n");
/*  717 */     sb.append("            return res.json();\n");
/*  718 */     sb.append("        })\n");
/*  719 */     sb.append("        .then(data => onSuccess(data))\n");
/*  720 */     sb.append("        .catch(err => onError(err));\n");
/*  721 */     sb.append("    },\n");
/*  722 */     sb.append("\n");
/*      */ 
/*      */     
/*  725 */     sb.append("    applyEventUpdate: function(eventId, newDate, newHeure, newStartHour) {\n");
/*  726 */     sb.append("        const evt = CalendarState.events.find(e => e.id === eventId);\n");
/*  727 */     sb.append("        if (!evt) return;\n");
/*  728 */     sb.append("        evt.date      = newDate;\n");
/*  729 */     sb.append("        evt.time      = newHeure;\n");
/*  730 */     sb.append("        evt.startHour = newStartHour;\n");
/*  731 */     sb.append("        // Invalide le cache pour forcer le rechargement depuis le serveur lors du prochain changement de pÃ©riode\n");
/*  732 */     sb.append("        CalendarCache.invalidateAll();\n");
/*  733 */     sb.append("    },\n");
/*  734 */     sb.append("\n");
/*      */ 
/*      */     
/*  737 */     sb.append("    onDrop: function(newDate, newStartHour) {\n");
/*  738 */     sb.append("        const self = this;\n");
/*  739 */     sb.append("        const d = this.dragging;\n");
/*  740 */     sb.append("        if (!d) return;\n");
/*  741 */     sb.append("\n");
/*  742 */     sb.append("        const roundedHour = CalendarUtils.roundToHalfHour(newStartHour);\n");
/*  743 */     sb.append("        const newHeure    = CalendarUtils.decimalToHHMM(roundedHour);\n");
/*  744 */     sb.append("\n");
/*      */     
/*  746 */     sb.append("        if (newDate === d.originalDate && roundedHour === d.originalStartHour) {\n");
/*  747 */     sb.append("            d.element.classList.remove('dragging');\n");
/*  748 */     sb.append("            this.dragging = null;\n");
/*  749 */     sb.append("            return;\n");
/*  750 */     sb.append("        }\n");
/*  751 */     sb.append("\n");
/*      */     
/*  753 */     sb.append("        this.applyEventUpdate(d.eventId, newDate, newHeure, roundedHour);\n");
/*  754 */     sb.append("        CalendarUI.renderView();\n");
/*  755 */     sb.append("\n");
/*      */     
/*  757 */     sb.append("        this.saveToServer(\n");
/*  758 */     sb.append("            d.eventId, newDate, newHeure, roundedHour,\n");
/*  759 */     sb.append("            function(data) {\n");
/*  760 */     sb.append("                self.showToast('\\u00c9v\\u00e8nement d\\u00e9plac\\u00e9 avec succ\\u00e8s', 'success');\n");
/*  761 */     sb.append("            },\n");
/*  762 */     sb.append("            function(err) {\n");
/*  763 */     sb.append("                console.error('DnD save error:', err);\n");
/*      */     
/*  765 */     sb.append("                self.applyEventUpdate(d.eventId, d.originalDate, d.originalHeure, d.originalStartHour);\n");
/*  766 */     sb.append("                CalendarUI.renderView();\n");
/*  767 */     sb.append("                self.showToast('\\u00c9chec du d\\u00e9placement \\u2014 annul\\u00e9', 'error');\n");
/*  768 */     sb.append("            }\n");
/*  769 */     sb.append("        );\n");
/*  770 */     sb.append("        this.dragging = null;\n");
/*  771 */     sb.append("    },\n");
/*  772 */     sb.append("\n");
/*      */ 
/*      */ 
/*      */     
/*  776 */     sb.append("    makeEventDraggable: function(el, eventObj, hourHeight, startHourOffset) {\n");
/*  777 */     sb.append("        const self = this;\n");
/*  778 */     sb.append("        el.setAttribute('draggable', 'false'); // on gÃ¨re manuellement\n");
/*  779 */     sb.append("        el.addEventListener('mousedown', function(e) {\n");
/*  780 */     sb.append("            if (e.button !== 0) return; // bouton gauche uniquement\n");
/*  781 */     sb.append("            e.preventDefault();\n");
/*  782 */     sb.append("            e.stopPropagation();\n");
/*  783 */     sb.append("\n");
/*  784 */     sb.append("            self.dragging = {\n");
/*  785 */     sb.append("                eventId:           eventObj.id,\n");
/*  786 */     sb.append("                originalDate:      eventObj.date,\n");
/*  787 */     sb.append("                originalHeure:     eventObj.time,\n");
/*  788 */     sb.append("                originalStartHour: parseFloat(eventObj.startHour),\n");
/*  789 */     sb.append("                element:           el,\n");
/*  790 */     sb.append("                hourHeight:        hourHeight || 80,\n");
/*  791 */     sb.append("                startHourOffset:   startHourOffset || 0\n");
/*  792 */     sb.append("            };\n");
/*  793 */     sb.append("            self.offsetY = e.clientY - el.getBoundingClientRect().top;\n");
/*  794 */     sb.append("            el.classList.add('dragging');\n");
/*  795 */     sb.append("            self.createGhost(eventObj.title, `theme-${eventObj.theme}`);\n");
/*  796 */     sb.append("            self.moveGhost(e.clientX, e.clientY);\n");
/*  797 */     sb.append("        });\n");
/*  798 */     sb.append("    },\n");
/*  799 */     sb.append("\n");
/*      */ 
/*      */     
/*  802 */     sb.append("    bindMonthDrop: function(cell, dateStr) {\n");
/*  803 */     sb.append("        const self = this;\n");
/*  804 */     sb.append("        cell.addEventListener('dragover', function(e) { e.preventDefault(); }); // pour compatibilitÃ©\n");
/*  805 */     sb.append("        cell.addEventListener('mouseover', function(e) {\n");
/*  806 */     sb.append("            if (!self.dragging) return;\n");
/*  807 */     sb.append("            self.clearDndOver();\n");
/*  808 */     sb.append("            cell.classList.add('dnd-over');\n");
/*  809 */     sb.append("        });\n");
/*  810 */     sb.append("    },\n");
/*  811 */     sb.append("\n");
/*      */ 
/*      */     
/*  814 */     sb.append("    bindTimedDrop: function(col, dateStr, startHour, hourHeight) {\n");
/*  815 */     sb.append("        const self = this;\n");
/*  816 */     sb.append("        col.addEventListener('mouseover', function(e) {\n");
/*  817 */     sb.append("            if (!self.dragging) return;\n");
/*  818 */     sb.append("            self.clearDndOver();\n");
/*  819 */     sb.append("            col.classList.add('dnd-over');\n");
/*  820 */     sb.append("            self.lastOverCol = { col, dateStr, startHour, hourHeight };\n");
/*  821 */     sb.append("        });\n");
/*  822 */     sb.append("        col.addEventListener('mousemove', function(e) {\n");
/*  823 */     sb.append("            if (!self.dragging) return;\n");
/*  824 */     sb.append("            // Calcul de l'heure cible depuis la position de la souris dans la colonne\n");
/*  825 */     sb.append("            const rect  = col.getBoundingClientRect();\n");
/*  826 */     sb.append("            const relY  = e.clientY - rect.top + col.scrollTop;\n");
/*  827 */     sb.append("            const rawHour = startHour + (relY / hourHeight);\n");
/*  828 */     sb.append("            const rounded = CalendarUtils.roundToHalfHour(rawHour);\n");
/*  829 */     sb.append("            // Affichage de l'indicateur de temps\n");
/*  830 */     sb.append("            self.removeTimeIndicator();\n");
/*  831 */     sb.append("            const indicator = document.createElement('div');\n");
/*  832 */     sb.append("            indicator.className = 'dnd-time-indicator';\n");
/*  833 */     sb.append("            indicator.style.top = ((rounded - startHour) * hourHeight) + 'px';\n");
/*  834 */     sb.append("            indicator.setAttribute('data-time', CalendarUtils.decimalToHHMM(rounded));\n");
/*  835 */     sb.append("            col.appendChild(indicator);\n");
/*  836 */     sb.append("            self.timeIndicator = indicator;\n");
/*  837 */     sb.append("        });\n");
/*  838 */     sb.append("    },\n");
/*  839 */     sb.append("\n");
/*      */ 
/*      */     
/*  842 */     sb.append("    init: function() {\n");
/*  843 */     sb.append("        const self = this;\n");
/*  844 */     sb.append("        document.addEventListener('mousemove', function(e) {\n");
/*  845 */     sb.append("            if (!self.dragging) return;\n");
/*  846 */     sb.append("            self.moveGhost(e.clientX, e.clientY);\n");
/*  847 */     sb.append("        });\n");
/*  848 */     sb.append("        document.addEventListener('mouseup', function(e) {\n");
/*  849 */     sb.append("            if (!self.dragging) return;\n");
/*  850 */     sb.append("            self.removeGhost();\n");
/*  851 */     sb.append("            self.removeTimeIndicator();\n");
/*  852 */     sb.append("\n");
/*  853 */     sb.append("            const view = CalendarState.currentView;\n");
/*  854 */     sb.append("\n");
/*      */     
/*  856 */     sb.append("            if (view === 'month') {\n");
/*  857 */     sb.append("                const overCell = document.querySelector('.month-cell.dnd-over');\n");
/*  858 */     sb.append("                self.clearDndOver();\n");
/*  859 */     sb.append("                if (overCell && overCell.id && overCell.id.startsWith('month-day-')) {\n");
/*  860 */     sb.append("                    const newDate = overCell.id.replace('month-day-', '');\n");
/*  861 */     sb.append("                    // En vue mois, on conserve l'heure existante\n");
/*  862 */     sb.append("                    self.onDrop(newDate, self.dragging.originalStartHour);\n");
/*  863 */     sb.append("                } else {\n");
/*  864 */     sb.append("                    self.dragging.element.classList.remove('dragging');\n");
/*  865 */     sb.append("                    self.dragging = null;\n");
/*  866 */     sb.append("                }\n");
/*  867 */     sb.append("            }\n");
/*      */     
/*  869 */     sb.append("            else if (view === 'day' || view === 'week') {\n");
/*  870 */     sb.append("                const overInfo = self.lastOverCol;\n");
/*  871 */     sb.append("                self.clearDndOver();\n");
/*  872 */     sb.append("                if (overInfo) {\n");
/*  873 */     sb.append("                    const col  = overInfo.col;\n");
/*  874 */     sb.append("                    const rect = col.getBoundingClientRect();\n");
/*  875 */     sb.append("                    const relY = e.clientY - rect.top + col.scrollTop;\n");
/*  876 */     sb.append("                    const rawHour = overInfo.startHour + (relY / overInfo.hourHeight);\n");
/*  877 */     sb.append("                    self.lastOverCol = null;\n");
/*  878 */     sb.append("                    self.onDrop(overInfo.dateStr, rawHour);\n");
/*  879 */     sb.append("                } else {\n");
/*  880 */     sb.append("                    self.dragging.element.classList.remove('dragging');\n");
/*  881 */     sb.append("                    self.dragging = null;\n");
/*  882 */     sb.append("                }\n");
/*  883 */     sb.append("            }\n");
/*  884 */     sb.append("        });\n");
/*      */     
/*  886 */     sb.append("        document.addEventListener('keydown', function(e) {\n");
/*  887 */     sb.append("            if (e.key === 'Escape' && self.dragging) {\n");
/*  888 */     sb.append("                self.removeGhost();\n");
/*  889 */     sb.append("                self.removeTimeIndicator();\n");
/*  890 */     sb.append("                self.clearDndOver();\n");
/*  891 */     sb.append("                self.dragging.element.classList.remove('dragging');\n");
/*  892 */     sb.append("                self.dragging = null;\n");
/*  893 */     sb.append("                self.lastOverCol = null;\n");
/*  894 */     sb.append("            }\n");
/*  895 */     sb.append("        });\n");
/*  896 */     sb.append("    }\n");
/*  897 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  900 */     sb.append("const ModalUI = {\n");
/*  901 */     sb.append("    openEvent: function(eventId) {\n");
/*  902 */     sb.append("        const event = CalendarState.events.find(e => e.id === eventId);\n");
/*  903 */     sb.append("        if (!event) return;\n");
/*  904 */     sb.append("        document.getElementById('modalTitle').innerText = event.title.replace('\\n', ' - ');\n");
/*  905 */     sb.append("        document.getElementById('modalDate').innerText = event.date;\n");
/*  906 */     sb.append("        document.getElementById('modalTime').innerText = event.time;\n");
/*  907 */     sb.append("        document.getElementById('modalDescription').innerText = event.description || 'Aucune description.';\n");
/*  908 */     sb.append("        document.getElementById('eventModalOverlay').classList.add('active');\n");
/*  909 */     sb.append("    },\n");
/*  910 */     sb.append("    closeEvent: () => document.getElementById('eventModalOverlay').classList.remove('active')\n");
/*  911 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  914 */     sb.append("const DatePickerUI = {\n");
/*  915 */     sb.append("    render: function() {\n");
/*  916 */     sb.append("        const year = CalendarState.dpDate.getFullYear();\n");
/*  917 */     sb.append("        const month = CalendarState.dpDate.getMonth();\n");
/*  918 */     sb.append("        document.getElementById('dpMonthYear').innerText = `${CalendarState.monthNames[month]} ${year}`;\n");
/*  919 */     sb.append("        const firstDay = new Date(year, month, 1);\n");
/*  920 */     sb.append("        const firstDayIndex = firstDay.getDay() === 0 ? 6 : firstDay.getDay() - 1;\n");
/*  921 */     sb.append("        const grid = document.getElementById('dpDaysGrid');\n");
/*  922 */     sb.append("        grid.innerHTML = '';\n");
/*  923 */     sb.append("        let startDate = new Date(firstDay); startDate.setDate(startDate.getDate() - firstDayIndex);\n");
/*  924 */     sb.append("        for (let i = 0; i < 42; i++) {\n");
/*  925 */     sb.append("            const currentDate = new Date(startDate); currentDate.setDate(startDate.getDate() + i);\n");
/*  926 */     sb.append("            const dayEl = document.createElement('div'); dayEl.className = 'dp-day'; dayEl.innerText = currentDate.getDate();\n");
/*  927 */     sb.append("            if (currentDate.getMonth() !== month) dayEl.classList.add('dp-other-month');\n");
/*  928 */     sb.append("            if (CalendarUtils.toYMD(currentDate) === CalendarUtils.toYMD(CalendarState.selectedDate)) dayEl.classList.add('dp-selected');\n");
/*  929 */     sb.append("            dayEl.addEventListener('click', () => {\n");
/*  930 */     sb.append("                CalendarState.selectedDate = new Date(currentDate);\n");
/*  931 */     sb.append("                document.getElementById('datePickerPopover').classList.remove('active');\n");
/*  932 */     sb.append("                const periode = CalendarLoader.getPeriode(CalendarState.selectedDate);\n");
/*  933 */     sb.append("                CalendarLoader.load(periode, () => CalendarUI.renderView());\n");
/*  934 */     sb.append("            });\n");
/*  935 */     sb.append("            grid.appendChild(dayEl);\n");
/*  936 */     sb.append("        }\n");
/*  937 */     sb.append("    }\n");
/*  938 */     sb.append("};\n\n");
/*      */ 
/*      */     
/*  941 */     sb.append("const CalendarUI = {\n");
/*  942 */     sb.append("    updateHeader: function() {\n");
/*  943 */     sb.append("        const title = document.getElementById('header-title'); const subtitle = document.getElementById('header-subtitle');\n");
/*  944 */     sb.append("        const weekNum = CalendarUtils.getWeekNumber(CalendarState.selectedDate);\n");
/*  945 */     sb.append("        const month = CalendarState.monthNames[CalendarState.selectedDate.getMonth()];\n");
/*  946 */     sb.append("        const year = CalendarState.selectedDate.getFullYear();\n");
/*  947 */     sb.append("        if (CalendarState.currentView === 'day') { title.innerHTML = `${String(CalendarState.selectedDate.getDate()).padStart(2,'0')} ${month} ${year} \\u2013 <span>Semaine ${weekNum}</span>`; subtitle.innerText = `${CalendarState.daysOfWeek[(CalendarState.selectedDate.getDay() + 6) % 7]}`; }\n");
/*  948 */     sb.append("        else if (CalendarState.currentView === 'week') { title.innerHTML = `${month} ${year} \\u2013 <span>Semaine ${weekNum}</span>`; const monday = CalendarUtils.getMonday(CalendarState.selectedDate); const sunday = new Date(monday); sunday.setDate(monday.getDate() + 6); subtitle.innerText = `Lundi ${String(monday.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[monday.getMonth()]} \\u2013 Dimanche ${String(sunday.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[sunday.getMonth()]}.`; }\n");
/*  949 */     sb.append("        else if (CalendarState.currentView === 'month') { title.innerHTML = `${month} ${year}`; subtitle.innerText = `").append(getTitre()).append("`; }\n");
/*  950 */     sb.append("        document.getElementById('datePickerText').innerText = `${String(CalendarState.selectedDate.getDate()).padStart(2,'0')} ${CalendarState.monthNamesShort[CalendarState.selectedDate.getMonth()]} ${year}`;\n");
/*  951 */     sb.append("    },\n");
/*      */     
/*  953 */     sb.append("    drawCurrentTimeLine: function(container, targetDateStr, startHour, endHour, hourHeight) {\n");
/*  954 */     sb.append("        const now = new Date();\n");
/*  955 */     sb.append("        if (CalendarUtils.toYMD(now) === targetDateStr) {\n");
/*  956 */     sb.append("            const timeInDecimal = now.getHours() + (now.getMinutes() / 60);\n");
/*  957 */     sb.append("            if (timeInDecimal >= startHour && timeInDecimal <= endHour + 1) {\n");
/*  958 */     sb.append("                const line = document.createElement('div'); line.className = 'current-time-indicator'; line.style.top = `${(timeInDecimal - startHour) * hourHeight}px`; line.setAttribute('data-time', `${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}`); container.appendChild(line);\n");
/*  959 */     sb.append("            }\n");
/*  960 */     sb.append("        }\n");
/*  961 */     sb.append("    },\n");
/*      */ 
/*      */     
/*  964 */     sb.append("    createEventCard: function(event, top, hourHeight, startHourOffset) {\n");
/*  965 */     sb.append("        const div = document.createElement('div');\n");
/*  966 */     sb.append("        div.className = `event-card theme-${event.theme}`;\n");
/*  967 */     sb.append("        div.style.top = `${top + 5}px`;\n");
/*  968 */     sb.append("        div.innerHTML = `<span class=\"event-title\">${event.title.replace('\\n', '<br>')}</span><span class=\"event-time\">${event.time}</span>`;\n");
/*  969 */     sb.append("        // Clic â modal (seulement si pas en train de dragger)\n");
/*  970 */     sb.append("        div.addEventListener('click', (e) => {\n");
/*  971 */     sb.append("            if (DragDropManager.dragging) return;\n");
/*  972 */     sb.append("            e.stopPropagation();\n");
/*  973 */     sb.append("            ModalUI.openEvent(event.id);\n");
/*  974 */     sb.append("        });\n");
/*  975 */     sb.append("        DragDropManager.makeEventDraggable(div, event, hourHeight, startHourOffset);\n");
/*  976 */     sb.append("        return div;\n");
/*  977 */     sb.append("    },\n");
/*      */ 
/*      */     
/*  980 */     sb.append("    renderDay: function(wrapper) {\n");
/*  981 */     sb.append("        const startHour = 4; const endHour = 19; const hourHeight = 80;\n");
/*  982 */     sb.append("        const grid = document.createElement('div'); grid.className = 'calendar-grid day-view';\n");
/*  983 */     sb.append("        grid.innerHTML += `<div class=\"grid-header\">Heure</div><div class=\"grid-header\">${CalendarState.daysOfWeek[(CalendarState.selectedDate.getDay() + 6) % 7]} <span>${String(CalendarState.selectedDate.getDate()).padStart(2,'0')}</span></div>`;\n");
/*  984 */     sb.append("        let timeCol = `<div class=\"time-column\">`; for(let i=startHour; i<=endHour; i++) timeCol += `<div class=\"time-slot\">${i.toString().padStart(2,'0')}:00</div>`; timeCol += `</div><div class=\"day-column\" id=\"day-col\"></div>`;\n");
/*  985 */     sb.append("        grid.innerHTML += timeCol; wrapper.appendChild(grid);\n");
/*  986 */     sb.append("        const dayColEl = document.getElementById('day-col');\n");
/*  987 */     sb.append("        const targetDateStr = CalendarUtils.toYMD(CalendarState.selectedDate);\n");
/*  988 */     sb.append("        this.drawCurrentTimeLine(dayColEl, targetDateStr, startHour, endHour, hourHeight);\n");
/*      */     
/*  990 */     sb.append("        DragDropManager.bindTimedDrop(dayColEl, targetDateStr, startHour, hourHeight);\n");
/*  991 */     sb.append("        CalendarState.events.filter(e => e.date === targetDateStr).forEach(e => {\n");
/*  992 */     sb.append("            let trueStartHour = parseFloat(e.startHour);\n");
/*  993 */     sb.append("            if (!trueStartHour || trueStartHour === 0) {\n");
/*  994 */     sb.append("                let parts = e.time ? e.time.split(':') : ['0', '0'];\n");
/*  995 */     sb.append("                trueStartHour = parseInt(parts[0]) + (parseInt(parts[1] || 0) / 60);\n");
/*  996 */     sb.append("            }\n");
/*  997 */     sb.append("            dayColEl.appendChild(this.createEventCard(e, (trueStartHour - startHour) * hourHeight, hourHeight, startHour));\n");
/*  998 */     sb.append("        });\n");
/*  999 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1002 */     sb.append("    renderWeek: function(wrapper) {\n");
/* 1003 */     sb.append("        const startHour = 7; const endHour = 22; const hourHeight = 80;\n");
/* 1004 */     sb.append("        const grid = document.createElement('div'); grid.className = 'calendar-grid week-view';\n");
/* 1005 */     sb.append("        let headerHTML = `<div class=\"grid-header\">Heure</div>`;\n");
/* 1006 */     sb.append("        const monday = CalendarUtils.getMonday(CalendarState.selectedDate); const weekDates = [];\n");
/* 1007 */     sb.append("        for(let i=0; i<7; i++) { const d = new Date(monday); d.setDate(monday.getDate() + i); weekDates.push(CalendarUtils.toYMD(d)); headerHTML += `<div class=\"grid-header\">${CalendarState.daysOfWeek[i]} <span>${String(d.getDate()).padStart(2,'0')}</span></div>`; }\n");
/* 1008 */     sb.append("        grid.innerHTML += headerHTML;\n");
/* 1009 */     sb.append("        let timeCol = `<div class=\"time-column\">`; for(let i=startHour; i<=endHour; i++) timeCol += `<div class=\"time-slot\">${i.toString().padStart(2,'0')}:00</div>`; timeCol += `</div>`;\n");
/* 1010 */     sb.append("        let daysCol = ''; for(let i=0; i<7; i++) daysCol += `<div class=\"day-column\" id=\"week-day-${i}\"></div>`;\n");
/* 1011 */     sb.append("        grid.innerHTML += timeCol + daysCol; wrapper.appendChild(grid);\n");
/*      */     
/* 1013 */     sb.append("        for(let i=0; i<7; i++) {\n");
/* 1014 */     sb.append("            const col = document.getElementById(`week-day-${i}`);\n");
/* 1015 */     sb.append("            this.drawCurrentTimeLine(col, weekDates[i], startHour, endHour, hourHeight);\n");
/* 1016 */     sb.append("            DragDropManager.bindTimedDrop(col, weekDates[i], startHour, hourHeight);\n");
/* 1017 */     sb.append("        }\n");
/* 1018 */     sb.append("        CalendarState.events.forEach(event => {\n");
/* 1019 */     sb.append("            const colIndex = weekDates.indexOf(event.date);\n");
/* 1020 */     sb.append("            if (colIndex === -1 || event.isMonthOnly) return;\n");
/* 1021 */     sb.append("            let trueStartHour = parseFloat(event.startHour);\n");
/* 1022 */     sb.append("            if (!trueStartHour || trueStartHour === 0) {\n");
/* 1023 */     sb.append("                let parts = event.time ? event.time.split(':') : ['0', '0'];\n");
/* 1024 */     sb.append("                trueStartHour = parseInt(parts[0]) + (parseInt(parts[1] || 0) / 60);\n");
/* 1025 */     sb.append("            }\n");
/* 1026 */     sb.append("            document.getElementById(`week-day-${colIndex}`).appendChild(\n");
/* 1027 */     sb.append("                this.createEventCard(event, (trueStartHour - startHour) * hourHeight, hourHeight, startHour)\n");
/* 1028 */     sb.append("            );\n");
/* 1029 */     sb.append("        });\n");
/* 1030 */     sb.append("    },\n");
/*      */ 
/*      */     
/* 1033 */     sb.append("    renderMonth: function(wrapper) {\n");
/* 1034 */     sb.append("        const grid = document.createElement('div'); grid.className = 'month-view';\n");
/* 1035 */     sb.append("        let headerHTML = `<div class=\"grid-header\">Semaine</div>`; CalendarState.daysOfWeek.forEach(d => headerHTML += `<div class=\"grid-header\">${d}</div>`); grid.innerHTML += headerHTML;\n");
/* 1036 */     sb.append("        const targetMonth = CalendarState.selectedDate.getMonth(); const firstDay = new Date(CalendarState.selectedDate.getFullYear(), targetMonth, 1);\n");
/* 1037 */     sb.append("        let currentGridDate = new Date(firstDay); currentGridDate.setDate(currentGridDate.getDate() - (firstDay.getDay() === 0 ? 6 : firstDay.getDay() - 1));\n");
/* 1038 */     sb.append("        for (let row = 0; row < 6; row++) {\n");
/* 1039 */     sb.append("            if (row === 5 && currentGridDate.getMonth() !== targetMonth) break;\n");
/* 1040 */     sb.append("            grid.innerHTML += `<div class=\"month-cell week-col\">Semaine ${CalendarUtils.getWeekNumber(currentGridDate)}</div>`;\n");
/* 1041 */     sb.append("            for (let col = 0; col < 7; col++) {\n");
/* 1042 */     sb.append("                const dateStr = CalendarUtils.toYMD(currentGridDate);\n");
/* 1043 */     sb.append("                grid.innerHTML += `<div class=\"month-cell ${currentGridDate.getMonth() !== targetMonth ? 'out-of-month' : ''} ${dateStr === CalendarUtils.toYMD(new Date()) ? 'is-today' : ''}\" id=\"month-day-${dateStr}\"><div class=\"date-number\">${currentGridDate.getDate()}</div></div>`;\n");
/* 1044 */     sb.append("                currentGridDate.setDate(currentGridDate.getDate() + 1);\n");
/* 1045 */     sb.append("            }\n");
/* 1046 */     sb.append("        }\n");
/* 1047 */     sb.append("        wrapper.appendChild(grid);\n");
/*      */     
/* 1049 */     sb.append("        document.querySelectorAll('.month-cell[id^=\"month-day-\"]').forEach(cell => {\n");
/* 1050 */     sb.append("            const dateStr = cell.id.replace('month-day-', '');\n");
/* 1051 */     sb.append("            DragDropManager.bindMonthDrop(cell, dateStr);\n");
/* 1052 */     sb.append("        });\n");
/*      */     
/* 1054 */     sb.append("        CalendarState.events.forEach(event => {\n");
/* 1055 */     sb.append("            const cell = document.getElementById(`month-day-${event.date}`); if (!cell) return;\n");
/* 1056 */     sb.append("            const currentEventsInCell = cell.querySelectorAll('.month-event').length;\n");
/* 1057 */     sb.append("            if (currentEventsInCell < 3) {\n");
/* 1058 */     sb.append("                const div = document.createElement('div');\n");
/* 1059 */     sb.append("                div.className = `month-event theme-${event.theme}`;\n");
/* 1060 */     sb.append("                div.innerHTML = `<span class=\"evt-title\">${event.title.replace('\\n', ' ')}</span><span>${event.time}</span>`;\n");
/* 1061 */     sb.append("                div.addEventListener('click', (e) => {\n");
/* 1062 */     sb.append("                    if (DragDropManager.dragging) return;\n");
/* 1063 */     sb.append("                    e.stopPropagation();\n");
/* 1064 */     sb.append("                    ModalUI.openEvent(event.id);\n");
/* 1065 */     sb.append("                });\n");
/* 1066 */     sb.append("                DragDropManager.makeEventDraggable(div, event, 80, 0);\n");
/* 1067 */     sb.append("                const moreContainer = cell.querySelector('.more-events-container');\n");
/* 1068 */     sb.append("                if (moreContainer) cell.insertBefore(div, moreContainer); else cell.appendChild(div);\n");
/* 1069 */     sb.append("            } else if (currentEventsInCell >= 3 && !cell.querySelector('.more-events-container')) {\n");
/* 1070 */     sb.append("                const allDayEvents = CalendarState.events.filter(e => e.date === event.date);\n");
/* 1071 */     sb.append("                const hiddenEvents = allDayEvents.slice(3);\n");
/* 1072 */     sb.append("                const targetDate = event.date;\n");
/* 1073 */     sb.append("                const moreContainer = document.createElement('div'); moreContainer.className = 'more-events-container';\n");
/* 1074 */     sb.append("                const tooltip = document.createElement('div'); tooltip.className = 'events-tooltip';\n");
/* 1075 */     sb.append("                hiddenEvents.forEach(he => {\n");
/* 1076 */     sb.append("                    const tipItem = document.createElement('div'); tipItem.className = `tooltip-event theme-${he.theme}`;\n");
/* 1077 */     sb.append("                    tipItem.innerHTML = `<strong>${he.title.replace('\\n', ' ')}</strong><br><span style='color:var(--text-muted)'>${he.time}</span>`;\n");
/* 1078 */     sb.append("                    tipItem.addEventListener('click', (e) => {\n");
/* 1079 */     sb.append("                        if (DragDropManager.dragging) return;\n");
/* 1080 */     sb.append("                        e.stopPropagation();\n");
/* 1081 */     sb.append("                        ModalUI.openEvent(he.id);\n");
/* 1082 */     sb.append("                    });\n");
/* 1083 */     sb.append("                    tooltip.appendChild(tipItem);\n");
/* 1084 */     sb.append("                });\n");
/* 1085 */     sb.append("                const moreBtn = document.createElement('div'); moreBtn.className = 'more-events';\n");
/* 1086 */     sb.append("                moreBtn.innerText = `+${hiddenEvents.length} de plus...`;\n");
/* 1087 */     sb.append("                moreBtn.addEventListener('click', (e) => {\n");
/* 1088 */     sb.append("                    e.stopPropagation();\n");
/* 1089 */     sb.append("                    CalendarState.selectedDate = new Date(targetDate);\n");
/* 1090 */     sb.append("                    CalendarController.changeView('day');\n");
/* 1091 */     sb.append("                });\n");
/* 1092 */     sb.append("                moreContainer.appendChild(tooltip); moreContainer.appendChild(moreBtn);\n");
/* 1093 */     sb.append("                cell.appendChild(moreContainer);\n");
/* 1094 */     sb.append("            }\n");
/* 1095 */     sb.append("        });\n");
/* 1096 */     sb.append("    },\n");
/*      */     
/* 1098 */     sb.append("    renderView: function() {\n");
/* 1099 */     sb.append("        const wrapper = document.getElementById('calendarWrapper'); wrapper.innerHTML = ''; this.updateHeader();\n");
/* 1100 */     sb.append("        // RÃ©initialise l'Ã©tat de survol entre les rendus\n");
/* 1101 */     sb.append("        DragDropManager.lastOverCol = null;\n");
/* 1102 */     sb.append("        if (CalendarState.currentView === 'day') this.renderDay(wrapper);\n");
/* 1103 */     sb.append("        else if (CalendarState.currentView === 'week') this.renderWeek(wrapper);\n");
/* 1104 */     sb.append("        else if (CalendarState.currentView === 'month') this.renderMonth(wrapper);\n");
/* 1105 */     sb.append("    }\n");
/* 1106 */     sb.append("};\n\n");
/*      */ 
/*      */     
/* 1109 */     sb.append("const CalendarController = {\n");
/* 1110 */     sb.append("    changeView: function(newView) {\n");
/* 1111 */     sb.append("        CalendarState.currentView = newView;\n");
/* 1112 */     sb.append("        document.querySelectorAll('.view-toggles .toggle-btn').forEach(b => b.classList.remove('active'));\n");
/* 1113 */     sb.append("        document.querySelector(`.view-toggles .toggle-btn[data-view=\"${newView}\"]`).classList.add('active');\n");
/* 1114 */     sb.append("        CalendarUI.renderView();\n");
/* 1115 */     sb.append("    },\n");
/* 1116 */     sb.append("    init: function() {\n");
/*      */     
/* 1118 */     sb.append("        document.getElementById('prevPeriodBtn').addEventListener('click', () => {\n");
/* 1119 */     sb.append("            CalendarState.navigate(-1);\n");
/* 1120 */     sb.append("            const periode = CalendarLoader.getPeriode(CalendarState.selectedDate);\n");
/* 1121 */     sb.append("            CalendarLoader.load(periode, () => CalendarUI.renderView());\n");
/* 1122 */     sb.append("        });\n");
/*      */     
/* 1124 */     sb.append("        document.getElementById('nextPeriodBtn').addEventListener('click', () => {\n");
/* 1125 */     sb.append("            CalendarState.navigate(1);\n");
/* 1126 */     sb.append("            const periode = CalendarLoader.getPeriode(CalendarState.selectedDate);\n");
/* 1127 */     sb.append("            CalendarLoader.load(periode, () => CalendarUI.renderView());\n");
/* 1128 */     sb.append("        });\n");
/*      */     
/* 1130 */     sb.append("        document.getElementById('goTodayBtn').addEventListener('click', () => {\n");
/* 1131 */     sb.append("            CalendarState.selectedDate = new Date();\n");
/* 1132 */     sb.append("            const periode = CalendarLoader.getPeriode(CalendarState.selectedDate);\n");
/* 1133 */     sb.append("            CalendarLoader.load(periode, () => this.changeView(CalendarState.currentView));\n");
/* 1134 */     sb.append("        });\n");
/*      */     
/* 1136 */     sb.append("        document.querySelectorAll('.view-toggles .toggle-btn').forEach(btn => btn.addEventListener('click', (e) => this.changeView(e.target.dataset.view)));\n");
/*      */     
/* 1138 */     sb.append("        document.getElementById('closeModalBtn').addEventListener('click', ModalUI.closeEvent);\n");
/* 1139 */     sb.append("        document.getElementById('eventModalOverlay').addEventListener('click', (e) => { if(e.target.id === 'eventModalOverlay') ModalUI.closeEvent(); });\n");
/*      */     
/* 1141 */     sb.append("        const dpBtn = document.getElementById('datePickerBtn'); const dpPopover = document.getElementById('datePickerPopover');\n");
/* 1142 */     sb.append("        dpBtn.addEventListener('click', (e) => { e.stopPropagation(); dpPopover.classList.toggle('active'); CalendarState.dpDate = new Date(CalendarState.selectedDate.getFullYear(), CalendarState.selectedDate.getMonth(), 1); DatePickerUI.render(); });\n");
/* 1143 */     sb.append("        dpPopover.addEventListener('click', (e) => e.stopPropagation());\n");
/* 1144 */     sb.append("        document.addEventListener('click', () => dpPopover.classList.remove('active'));\n");
/* 1145 */     sb.append("        document.getElementById('dpPrevMonth').addEventListener('click', () => { CalendarState.dpDate.setMonth(CalendarState.dpDate.getMonth() - 1); DatePickerUI.render(); });\n");
/* 1146 */     sb.append("        document.getElementById('dpNextMonth').addEventListener('click', () => { CalendarState.dpDate.setMonth(CalendarState.dpDate.getMonth() + 1); DatePickerUI.render(); });\n");
/*      */     
/* 1148 */     sb.append("        const daty1Initial = document.getElementById('daty1')?.value?.trim() || '';\n");
/* 1149 */     sb.append("        if (daty1Initial) {\n");
/* 1150 */     sb.append("            const parts = daty1Initial.split('/');\n");
/* 1151 */     sb.append("            if (parts.length === 3) {\n");
/* 1152 */     sb.append("                const d = new Date(parseInt(parts[2]), parseInt(parts[1]) - 1, parseInt(parts[0]));\n");
/* 1153 */     sb.append("                if (!isNaN(d.getTime())) CalendarState.selectedDate = d;\n");
/* 1154 */     sb.append("            }\n");
/* 1155 */     sb.append("        }\n");
/*      */ 
/*      */     
/* 1158 */     sb.append("        DragDropManager.init();\n");
/*      */     
/* 1160 */     sb.append("        const periodeInitiale = CalendarLoader.getPeriode(CalendarState.selectedDate);\n");
/* 1161 */     sb.append("        const self = this;\n");
/* 1162 */     sb.append("        CalendarLoader.load(periodeInitiale, () => self.changeView(CalendarState.currentView));\n");
/*      */     
/* 1164 */     sb.append("    }\n");
/* 1165 */     sb.append("};\n\n");
/*      */     
/* 1167 */     sb.append("document.addEventListener('DOMContentLoaded', () => CalendarController.init());\n");
/* 1168 */     sb.append("</script>\n");
/* 1169 */     return sb.toString();
/*      */   }
/*      */   
/*      */   private String convertTheme(String idTheme) {
/* 1173 */     if (idTheme == null) return "blue"; 
/* 1174 */     switch (idTheme.trim()) { case "THM0001":
/* 1175 */         return "blue";
/* 1176 */       case "THM0002": return "red";
/* 1177 */       case "THM0003": return "yellow";
/* 1178 */       case "THM0004": return "green";
/* 1179 */       case "THM0005": return "purple"; }
/* 1180 */      return "blue";
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageCalendrier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */