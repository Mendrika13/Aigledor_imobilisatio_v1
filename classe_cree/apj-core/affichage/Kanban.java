/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import com.google.gson.Gson;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Kanban
/*     */ {
/*     */   public static final int KANBAN_DARK = 1;
/*     */   public static final int KANBAN_LIGHT = 0;
/*     */   public static final String KANBAN_DEFAULT_BG = "#e7f3fe";
/*     */   public static final String BADGE_DEFAULT_BG = "#007bff";
/*     */   private String titre;
/*     */   private ClassMAPTable entite;
/*     */   private ClassMAPTable entete;
/*     */   private String colonneEntete;
/*     */   private String tablePrincipal;
/*     */   private String classe;
/*     */   private String aWhere;
/*     */   private String colonneGrouper;
/*     */   private String colonneGrouperLib;
/*     */   private boolean showCount;
/*     */   private String colonneTitre;
/*     */   private String colonneDescription;
/*     */   private String colonneDescriptionLib;
/*     */   private String hauteurSection;
/*     */   private String largeurSection;
/*     */   private String linkClick;
/*     */   private String contentHtml;
/*     */   private String contentHtmlGraph;
/*     */   private Connection connection;
/*     */   private int theme;
/*     */   private boolean showKanbanCardContent = true;
/*     */   private boolean avtiveDifferentColor = true;
/*     */   private boolean activeBtnDuplicate;
/*     */   private boolean activeBtnRemove;
/*     */   private String duplicateClasse;
/*     */   private String colonnePk;
/*     */   private String bgKanbanCard;
/*     */   private String bgKanbanBadge;
/*     */   private Object[] data;
/*     */   private boolean showDateFilter;
/*     */   private String debut;
/*     */   private String fin;
/*  56 */   private static String[] KANBAN_COLORS = new String[] { "#27C475", "#3498DB", "#9B59B6", "#F39C12", "#1ABC9C", "#E67E22", "#E84393", "#2ECC71", "#34495E", "#16A085" };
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
/*     */   public Kanban(ClassMAPTable entite, String titre, String tablePrincipal, String aWhere, String colonneGrouper, String colonneGrouperLib, String colonneTitre, String colonneDescription, String colonneDescriptionLib, String hauteurSection, boolean showCount) {
/*  71 */     setEntite(entite);
/*  72 */     setTitre(titre);
/*  73 */     setTablePrincipal(tablePrincipal);
/*  74 */     setaWhere(aWhere);
/*  75 */     setColonneGrouper(colonneGrouper);
/*  76 */     setColonneGrouperLib(colonneGrouperLib);
/*  77 */     setColonneTitre(colonneTitre);
/*  78 */     setColonneDescription(colonneDescription);
/*  79 */     setColonneDescriptionLib(colonneDescriptionLib);
/*  80 */     setHauteurSection(hauteurSection);
/*  81 */     setShowCount(showCount);
/*  82 */     setColonnePk(entite.getAttributIDName());
/*     */     
/*  84 */     this.classe = entite.getClass().getName();
/*     */   }
/*     */   
/*     */   private static Field getFieldRecursive(Class<?> clazz, String fieldName) {
/*  88 */     while (clazz != null) {
/*     */       try {
/*  90 */         Field field = clazz.getDeclaredField(fieldName);
/*  91 */         field.setAccessible(true);
/*  92 */         return field;
/*  93 */       } catch (NoSuchFieldException e) {
/*  94 */         clazz = clazz.getSuperclass();
/*     */       } 
/*     */     } 
/*  97 */     return null;
/*     */   }
/*     */   
/*     */   private static Map<String, Integer> extractGroupedItemCounts(List<?> items, String groupField) throws Exception {
/* 101 */     Map<String, Integer> groupCounts = new LinkedHashMap<>();
/*     */     
/* 103 */     for (Object item : items) {
/* 104 */       Field groupF = getFieldRecursive(item.getClass(), groupField);
/* 105 */       if (groupF == null)
/* 106 */         continue;  groupF.setAccessible(true);
/* 107 */       String groupValue = String.valueOf(groupF.get(item));
/*     */       
/* 109 */       groupCounts.put(groupValue, Integer.valueOf(((Integer)groupCounts.getOrDefault(groupValue, Integer.valueOf(0))).intValue() + 1));
/*     */     } 
/*     */     
/* 112 */     return groupCounts;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Map<String, List<Object>> extractGroupedItems(List<?> items, Map<String, List<Object>> groupedItems, String groupField, String groupFieldLib) throws Exception {
/* 117 */     for (Object item : items) {
/* 118 */       Field groupF = getFieldRecursive(item.getClass(), groupField);
/* 119 */       Field groupFL = getFieldRecursive(item.getClass(), groupFieldLib);
/*     */       
/* 121 */       if (groupF == null)
/* 122 */         continue;  groupF.setAccessible(true);
/* 123 */       groupFL.setAccessible(true);
/*     */       
/* 125 */       String groupValue = String.valueOf(groupF.get(item));
/* 126 */       String groupValueLib = String.valueOf(groupFL.get(item));
/*     */       
/* 128 */       String realKey = groupValue + "__" + groupValueLib;
/*     */       
/* 130 */       ((List<Object>)groupedItems.computeIfAbsent(realKey, k -> new ArrayList())).add(item);
/*     */     } 
/*     */     
/* 133 */     return groupedItems;
/*     */   }
/*     */   
/*     */   private static String getMessageFiltre(String debut, String fin) {
/* 137 */     StringBuilder html = new StringBuilder("RÃ©sultats filtrÃ©s ");
/* 138 */     if (debut != null && !debut.isEmpty() && fin != null && !fin.isEmpty()) {
/* 139 */       html.append("entre le <strong>").append(debut).append("</strong> et le <strong>").append(fin).append("</strong>.");
/* 140 */     } else if (debut != null && !debut.isEmpty()) {
/* 141 */       html.append("Ã  partir du <strong>").append(debut).append("</strong>.");
/* 142 */     } else if (fin != null && !fin.isEmpty()) {
/* 143 */       html.append("jusqu'au <strong>").append(fin).append("</strong>.");
/*     */     } 
/* 145 */     return html.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String generateKanbanHTML(List<?> items, Map<String, List<Object>> groupedItemsGen, String tablePrincipal, String classePrincipal, String classe, String titre, String groupField, String groupFieldLib, String titleField, String descriptionField, String descriptionFieldLib, String linkClick, String colonnePk, String bgColor, String bgColorBadge, String hauteur, String largeur, boolean showCount, boolean showKanbanCardContent, boolean showDateFilter, boolean activeDifferentColor, boolean activeBtnDuplicate, boolean activeBtnRemove, String debut, String fin, Connection c) throws Exception {
/* 152 */     if (items == null || items.isEmpty()) return "<div class='kanban-container'></div>";
/*     */     
/* 154 */     Map<String, List<Object>> groupedItems = extractGroupedItems(items, groupedItemsGen, groupField, groupFieldLib);
/*     */     
/* 156 */     StringBuilder html = new StringBuilder();
/* 157 */     html.append("<div class=\"kanban-wrapper\" onmouseover=\"showScrollButtons(this)\" onmouseout=\"hideScrollButtons(this)\">\n");
/*     */     
/* 159 */     titre = (titre != null && !titre.trim().isEmpty()) ? titre : "Tableau Kanban";
/*     */     
/* 161 */     html.append("  <div class=\"kanban-big-title-card\">\n");
/* 162 */     html.append("    <div class=\"kanban-title-card\">\n");
/* 163 */     html.append("      <h1 class=\"kanban-big-title\">")
/* 164 */       .append(titre)
/* 165 */       .append("</h1>\n");
/*     */     
/* 167 */     if (showDateFilter) {
/* 168 */       html.append("      <form method=\"get\" id=\"date-filter-form\" class=\"date-filter-form d-flex\" style=\"gap: 5px;\">\n");
/* 169 */       html.append("        <input type=\"date\" id=\"dateDebut\" name=\"dateDebut\" class=\"form-control form-control-sm\" value=\"")
/* 170 */         .append((debut != null) ? debut : "").append("\" />\n");
/* 171 */       html.append("        <input type=\"date\" id=\"dateFin\" name=\"dateFin\" class=\"form-control form-control-sm\" value=\"")
/* 172 */         .append((fin != null) ? fin : "").append("\" />\n");
/* 173 */       html.append("        <button type=\"submit\" class=\"btn btn-sm btn-primary\">Filtrer</button>\n");
/* 174 */       html.append("      </form>\n");
/*     */     } 
/*     */     
/* 177 */     html.append("    </div>\n");
/*     */     
/* 179 */     if ((debut != null && !debut.isEmpty()) || (fin != null && !fin.isEmpty())) {
/* 180 */       html.append("    <div style=\"margin-top:10px;\">\n");
/* 181 */       html.append("      <div class=\"alert alert-secondary mb-0\" style=\"background-color: #c7c8c9; font-size: 0.9rem;\">\n");
/* 182 */       html.append("        <p style=\"font-size:large;\">\n");
/* 183 */       html.append(getMessageFiltre(debut, fin));
/* 184 */       html.append("        </p>\n");
/* 185 */       html.append("      </div>\n");
/* 186 */       html.append("    </div>\n");
/*     */     } 
/*     */     
/* 189 */     html.append("  </div>\n");
/*     */ 
/*     */     
/* 192 */     html.append("<button class=\"scroll-btn left\" onclick=\"scrollKanban(this, -1)\">&#9664;</button>\n");
/* 193 */     html.append("<button class=\"scroll-btn right\" onclick=\"scrollKanban(this, 1)\">&#9654;</button>\n");
/* 194 */     html.append("<div id=\"kanban-container\" class=\"kanban-container\" data-mapping=\"").append(classePrincipal).append("\" data-colonne=\"").append(groupField).append("\" data-classe=\"").append(classe).append("\" data-table=\"").append(tablePrincipal).append("\">\n");
/*     */     
/* 196 */     int colorIndex = 0;
/* 197 */     for (Map.Entry<String, List<Object>> group : groupedItems.entrySet()) {
/* 198 */       String bgColorTitle, realKey = group.getKey();
/* 199 */       String idGroupe = realKey.split("__")[0];
/* 200 */       String groupeLib = realKey.split("__")[1];
/*     */       
/* 202 */       String sectionId = "kanban_" + ((String)group.getKey()).replaceAll("[^a-zA-Z0-9]", "_");
/* 203 */       String data = idGroupe;
/*     */       
/* 205 */       String largeurCss = "";
/* 206 */       if (largeur != null && !largeur.trim().isEmpty()) {
/* 207 */         largeurCss = "style=\"width:" + largeur + " !important;\"";
/*     */       }
/*     */       
/* 210 */       html.append("<div class=\"kanban-section\" " + largeurCss + " data-id=\"").append(data).append("\" id=\"").append(sectionId).append("\">\n");
/*     */       
/* 212 */       html.append("<div style=\"display: flex; align-items: center; justify-content: space-between; margin-bottom: 10px;\">\n");
/*     */ 
/*     */ 
/*     */       
/* 216 */       if (activeDifferentColor) {
/* 217 */         bgColorTitle = KANBAN_COLORS[colorIndex % KANBAN_COLORS.length];
/* 218 */         colorIndex++;
/*     */       } else {
/* 220 */         bgColorTitle = "#27C475";
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 226 */       html.append("  <div class=\"cardTitle\" style=\"background:linear-gradient(0deg, rgba(255,255,255,0.30), rgba(255,255,255,0.30)), ")
/* 227 */         .append(bgColorTitle)
/* 228 */         .append("; display: flex; align-items: center; justify-content: space-between; padding: 10px; border-radius: 10px;\">\n");
/*     */       
/* 230 */       html.append("    <h2 class=\"title\">").append(groupeLib).append("</h2>\n");
/* 231 */       html.append("  </div>\n");
/*     */       
/* 233 */       html.append("  <button class=\"toggle-section-btn\" onclick=\"toggleSection('")
/* 234 */         .append(sectionId)
/* 235 */         .append("')\">&#9660;</button>\n");
/*     */ 
/*     */ 
/*     */       
/* 239 */       html.append("  <div style=\"display: flex; align-items: center; gap: 8px; margin-left: 12px;\">\n");
/*     */ 
/*     */       
/* 242 */       if (showCount) {
/* 243 */         String badgeStyle = "background-color:" + bgColorBadge + ";";
/* 244 */         html.append("    <span id=\"count_").append(idGroupe).append("\" style=\"").append(badgeStyle).append(" padding: 6px 12px; border-radius: 999px; font-size: 13px; font-weight: bold; color: white;\">")
/* 245 */           .append(((List)group.getValue()).size())
/* 246 */           .append("</span>\n");
/*     */       } 
/*     */ 
/*     */       
/* 250 */       html.append("    <div class=\"menu-wrapper\" style=\"position: relative;\">\n");
/* 251 */       html.append("      <button onclick=\"toggleMenu(this)\" style=\"background: none; border: none; font-size: 18px; cursor: pointer;\">&#8942;</button>\n");
/* 252 */       html.append("      <div class=\"export-menu\" style=\"position: absolute; top: 24px; right: 0; background: white; border: 1px solid #ddd; border-radius: 4px; box-shadow: 0 2px 6px rgba(0,0,0,0.1); display: none; z-index: 100; min-width: 120px;\">\n");
/* 253 */       html.append("        <div onclick=\"exportSectionToPDF('" + sectionId + "')\" style=\"padding: 8px 12px; cursor: pointer; font-size: 14px; color: #333;\">Exporter</div>\n");
/* 254 */       html.append("      </div>\n");
/* 255 */       html.append("    </div>\n");
/*     */       
/* 257 */       html.append("  </div>\n");
/*     */       
/* 259 */       html.append("</div>\n");
/*     */       
/* 261 */       html.append("<hr style=\"border-top: 4px solid #eee !important;\">\n");
/*     */       
/* 263 */       html.append("<div class=\"kanban-data-container\"");
/* 264 */       if (hauteur != null && !hauteur.trim().isEmpty()) {
/* 265 */         html.append(" style=\"height:").append(hauteur).append("; overflow-y:auto;\"");
/*     */       }
/* 267 */       html.append(">\n");
/*     */       
/* 269 */       for (Object task : group.getValue()) {
/* 270 */         Field titleF = getFieldRecursive(task.getClass(), titleField);
/* 271 */         Field descF = getFieldRecursive(task.getClass(), descriptionField);
/* 272 */         titleF.setAccessible(true);
/* 273 */         descF.setAccessible(true);
/* 274 */         String title = String.valueOf(titleF.get(task));
/* 275 */         String desc = String.valueOf(descF.get(task));
/*     */         
/* 277 */         Field pkF = getFieldRecursive(task.getClass(), colonnePk);
/* 278 */         pkF.setAccessible(true);
/* 279 */         Object pkValue = pkF.get(task);
/*     */         
/* 281 */         String descriptionValue = (descriptionFieldLib != null && !descriptionFieldLib.trim().isEmpty()) ? descriptionFieldLib : descriptionField;
/*     */ 
/*     */ 
/*     */         
/* 285 */         if (linkClick != null && !linkClick.trim().isEmpty() && pkValue != null) {
/* 286 */           String fullLink = linkClick.contains("?") ? (linkClick + "&" + colonnePk + "=" + pkValue) : (linkClick + "?" + colonnePk + "=" + pkValue);
/*     */ 
/*     */ 
/*     */           
/* 290 */           title = "<a href=\"#\" onclick=\"window.open('" + fullLink + "', '_blank').focus(); return false;\">" + title + "</a>";
/*     */         } 
/*     */ 
/*     */         
/* 294 */         String kanbanCardStyle = "style=\"background-color:" + bgColor + " !important;\"";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 300 */         html.append("<div class=\"kanban-card\" ")
/* 301 */           .append(kanbanCardStyle)
/* 302 */           .append(" data-group=\"").append(group.getKey()).append("\" ")
/* 303 */           .append(" data-id=\"").append(pkValue).append("\">\n");
/*     */ 
/*     */         
/* 306 */         html.append("  <div style=\"display:flex; align-items:center; position:relative;\">\n");
/* 307 */         html.append("    <h3 class=\"kanban-card-title\" style=\"margin:0; flex-grow:1;\">")
/* 308 */           .append(title)
/* 309 */           .append("</h3>\n");
/*     */         
/* 311 */         html.append("    <div style=\"display:flex; gap:5px;\">\n");
/* 312 */         if (activeBtnDuplicate) {
/* 313 */           html.append("      <button class=\"duplicate-btn\" onclick=\"dupliquerCard('")
/* 314 */             .append(pkValue)
/* 315 */             .append("')\">+</button>\n");
/*     */         }
/* 317 */         if (activeBtnRemove) {
/* 318 */           html.append("      <button class=\"remove-btn\" onclick=\"removeCard('")
/* 319 */             .append(pkValue)
/* 320 */             .append("')\">-</button>\n");
/*     */         }
/* 322 */         html.append("    </div>\n");
/* 323 */         html.append("  </div>\n");
/*     */ 
/*     */         
/* 326 */         if (showKanbanCardContent) {
/* 327 */           html.append("<div class=\"kanban-card-content\">\n");
/* 328 */           html.append("<div class=\"kanban-card-data\">\n");
/*     */           
/* 330 */           if (task instanceof IKanban) {
/* 331 */             String customContent = ((IKanban)task).getKanbanCardDataContent(c);
/* 332 */             if (customContent != null && !customContent.trim().isEmpty()) {
/* 333 */               html.append(customContent).append("\n");
/*     */             } else {
/* 335 */               html.append("<h4>").append(descriptionValue).append("</h4>\n");
/* 336 */               html.append("<p>").append(desc).append("</p>\n");
/*     */             } 
/*     */           } else {
/* 339 */             html.append("<h4>").append(descriptionValue).append("</h4>\n");
/* 340 */             html.append("<p>").append(desc).append("</p>\n");
/*     */           } 
/*     */           
/* 343 */           html.append("</div></div>\n");
/*     */         } 
/*     */         
/* 346 */         html.append("</div>\n");
/*     */       } 
/*     */       
/* 349 */       html.append("</div>\n");
/* 350 */       html.append("</div>\n");
/*     */     } 
/*     */     
/* 353 */     html.append("</div>\n");
/* 354 */     html.append("</div>\n");
/* 355 */     return html.toString();
/*     */   }
/*     */   
/*     */   public void setClasse(String classe) {
/* 359 */     this.classe = classe;
/*     */   }
/*     */   
/*     */   public String getContentHtml() throws Exception {
/* 363 */     if (this.contentHtml == null) {
/* 364 */       makeContentHtml();
/*     */     }
/*     */     
/* 367 */     return this.contentHtml;
/*     */   }
/*     */   
/*     */   private void makeContentHtml() throws Exception {
/* 371 */     Connection c = this.connection;
/* 372 */     boolean open = false;
/*     */     
/* 374 */     if (c == null) {
/* 375 */       c = (new UtilDB()).GetConn();
/* 376 */       c.setAutoCommit(false);
/* 377 */       open = true;
/*     */     } 
/*     */     
/* 380 */     Map<String, List<Object>> groupedItems = new LinkedHashMap<>();
/* 381 */     if (this.entete != null) {
/* 382 */       Object[] dataEntete = CGenUtil.rechercher(this.entete, null, null, c, "");
/* 383 */       for (Object data : dataEntete) {
/* 384 */         String key = CGenUtil.getValeurFieldByMethod((ClassMAPTable)data, this.entete.getAttributIDName()) + "__" + CGenUtil.getValeurFieldByMethod((ClassMAPTable)data, getColonneEntete());
/* 385 */         groupedItems.put(key, new ArrayList());
/*     */       } 
/*     */     } 
/*     */     
/* 389 */     String condition = (this.aWhere != null) ? this.aWhere : "";
/* 390 */     if (condition.isEmpty() && (getDebut() != null || getFin() != null) && 
/* 391 */       this.entite instanceof IKanban) {
/* 392 */       condition = ((IKanban)this.entite).getConditionDateFilter(getDebut(), getFin());
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 397 */       if (this.data == null) {
/* 398 */         this.data = CGenUtil.rechercher(this.entite, null, null, c, condition);
/*     */       }
/*     */       
/* 401 */       String html = generateKanbanHTML(Arrays.asList(this.data), groupedItems, getTablePrincipal(), getDuplicateClasse(), getClasse(), getTitre(), getColonneGrouper(), getColonneGrouperLib(), getColonneTitre(), getColonneDescription(), getColonneDescriptionLib(), getLinkClick(), getColonnePk(), getBgKanbanCard(), getBgKanbanBadge(), getHauteurSection(), getLargeurSection(), isShowCount(), isShowKanbanCardContent(), isShowDateFilter(), isAvtiveDifferentColor(), isActiveBtnDuplicate(), isActiveBtnRemove(), getDebut(), getFin(), getConnection());
/* 402 */       setContentHtml(html);
/* 403 */     } catch (Exception ex) {
/* 404 */       if (open) {
/*     */         try {
/* 406 */           c.rollback();
/* 407 */         } catch (Exception rollbackEx) {
/* 408 */           rollbackEx.printStackTrace();
/*     */         } 
/*     */       }
/* 411 */       throw ex;
/*     */     } finally {
/* 413 */       if (open) {
/*     */         try {
/* 415 */           c.close();
/* 416 */         } catch (Exception e) {
/* 417 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getDuplicateClasse() {
/* 424 */     return this.duplicateClasse;
/*     */   }
/*     */   
/*     */   public void setDuplicateClasse(String duplicateClasse) {
/* 428 */     this.duplicateClasse = duplicateClasse;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getEntite() {
/* 432 */     return this.entite;
/*     */   }
/*     */   
/*     */   public void setEntite(ClassMAPTable entite) {
/* 436 */     this.entite = entite;
/*     */   }
/*     */   
/*     */   public String getaWhere() {
/* 440 */     return this.aWhere;
/*     */   }
/*     */   
/*     */   public void setaWhere(String aWhere) {
/* 444 */     this.aWhere = aWhere;
/*     */   }
/*     */   
/*     */   public String getColonneGrouper() {
/* 448 */     return this.colonneGrouper;
/*     */   }
/*     */   
/*     */   public void setColonneGrouper(String colonneGrouper) {
/* 452 */     this.colonneGrouper = colonneGrouper;
/*     */   }
/*     */   
/*     */   public String getClasse() {
/* 456 */     return this.classe;
/*     */   }
/*     */   
/*     */   public String getColonneGrouperLib() {
/* 460 */     return this.colonneGrouperLib;
/*     */   }
/*     */   
/*     */   public void setColonneGrouperLib(String colonneGrouperLib) {
/* 464 */     this.colonneGrouperLib = colonneGrouperLib;
/*     */   }
/*     */   
/*     */   public String getTablePrincipal() {
/* 468 */     return this.tablePrincipal;
/*     */   }
/*     */   
/*     */   public void setTablePrincipal(String tablePrincipal) {
/* 472 */     this.tablePrincipal = tablePrincipal;
/*     */   }
/*     */   
/*     */   public boolean isAvtiveDifferentColor() {
/* 476 */     return this.avtiveDifferentColor;
/*     */   }
/*     */   
/*     */   public void setAvtiveDifferentColor(boolean avtiveDifferentColor) {
/* 480 */     this.avtiveDifferentColor = avtiveDifferentColor;
/*     */   }
/*     */   
/*     */   public boolean isShowCount() {
/* 484 */     return this.showCount;
/*     */   }
/*     */   
/*     */   public void setShowCount(boolean showCount) {
/* 488 */     this.showCount = showCount;
/*     */   }
/*     */   
/*     */   public String getColonneTitre() {
/* 492 */     return this.colonneTitre;
/*     */   }
/*     */   
/*     */   public void setColonneTitre(String colonneTitre) {
/* 496 */     this.colonneTitre = colonneTitre;
/*     */   }
/*     */   
/*     */   public String getColonneDescription() {
/* 500 */     return this.colonneDescription;
/*     */   }
/*     */   
/*     */   public void setColonneDescription(String colonneDescription) {
/* 504 */     this.colonneDescription = colonneDescription;
/*     */   }
/*     */   
/*     */   public String getColonneDescriptionLib() {
/* 508 */     return this.colonneDescriptionLib;
/*     */   }
/*     */   
/*     */   public void setColonneDescriptionLib(String colonneDescriptionLib) {
/* 512 */     this.colonneDescriptionLib = colonneDescriptionLib;
/*     */   }
/*     */   
/*     */   public String getHauteurSection() {
/* 516 */     return this.hauteurSection;
/*     */   }
/*     */   
/*     */   public void setHauteurSection(String hauteurSection) {
/* 520 */     this.hauteurSection = hauteurSection;
/*     */   }
/*     */   
/*     */   private void setContentHtml(String contentHtml) {
/* 524 */     this.contentHtml = contentHtml;
/*     */   }
/*     */   
/*     */   public Connection getConnection() {
/* 528 */     return this.connection;
/*     */   }
/*     */   
/*     */   public void setConnection(Connection connection) {
/* 532 */     this.connection = connection;
/*     */   }
/*     */   
/*     */   public int getTheme() {
/* 536 */     return this.theme;
/*     */   }
/*     */   
/*     */   public void setTheme(int theme) throws Exception {
/* 540 */     if (theme != 0 && theme != 1) {
/* 541 */       throw new Exception("Valeur theme non valide (choisi 1 si dark ou 0 si light)");
/*     */     }
/* 543 */     this.theme = theme;
/*     */   }
/*     */   
/*     */   public boolean isShowKanbanCardContent() {
/* 547 */     return this.showKanbanCardContent;
/*     */   }
/*     */   
/*     */   public void setShowKanbanCardContent(boolean showKanbanCardContent) {
/* 551 */     this.showKanbanCardContent = showKanbanCardContent;
/*     */   }
/*     */   
/*     */   public String getLinkClick() {
/* 555 */     return this.linkClick;
/*     */   }
/*     */   
/*     */   public void setLinkClick(String linkClick) {
/* 559 */     this.linkClick = linkClick;
/*     */   }
/*     */   
/*     */   public String getColonnePk() {
/* 563 */     return this.colonnePk;
/*     */   }
/*     */   
/*     */   public void setColonnePk(String colonnePk) {
/* 567 */     this.colonnePk = colonnePk;
/*     */   }
/*     */   
/*     */   public String getBgKanbanCard() {
/* 571 */     if (this.bgKanbanCard == null || this.bgKanbanCard.trim().isEmpty()) {
/* 572 */       setBgKanbanCard("#e7f3fe");
/*     */     }
/* 574 */     return this.bgKanbanCard;
/*     */   }
/*     */   
/*     */   public void setBgKanbanCard(String bgKanbanCard) {
/* 578 */     this.bgKanbanCard = bgKanbanCard;
/*     */   }
/*     */   
/*     */   public String getBgKanbanBadge() {
/* 582 */     if (this.bgKanbanBadge == null || this.bgKanbanBadge.trim().isEmpty()) {
/* 583 */       setBgKanbanBadge("#007bff");
/*     */     }
/*     */     
/* 586 */     return this.bgKanbanBadge;
/*     */   }
/*     */   
/*     */   public void setBgKanbanBadge(String bgKanbanBadge) {
/* 590 */     this.bgKanbanBadge = bgKanbanBadge;
/*     */   }
/*     */   
/*     */   public String getTitre() {
/* 594 */     return this.titre;
/*     */   }
/*     */   
/*     */   public void setTitre(String titre) {
/* 598 */     this.titre = titre;
/*     */   }
/*     */   
/*     */   public String getContentHtmlGraph() throws Exception {
/* 602 */     if (this.contentHtmlGraph == null) {
/* 603 */       makeContentHtmlGraph();
/*     */     }
/* 605 */     return this.contentHtmlGraph;
/*     */   }
/*     */   
/*     */   private void setContentHtmlGraph(String contentHtmlGraph) {
/* 609 */     this.contentHtmlGraph = contentHtmlGraph;
/*     */   }
/*     */   
/*     */   private void makeContentHtmlGraph() throws Exception {
/* 613 */     Connection c = this.connection;
/* 614 */     boolean open = false;
/*     */     
/* 616 */     if (c == null) {
/* 617 */       c = (new UtilDB()).GetConn();
/* 618 */       c.setAutoCommit(false);
/* 619 */       open = true;
/*     */     } 
/*     */     
/* 622 */     String condition = (this.aWhere != null) ? this.aWhere : "";
/*     */     
/*     */     try {
/* 625 */       if (this.data == null) {
/* 626 */         this.data = CGenUtil.rechercher(this.entite, null, null, c, condition);
/*     */       }
/*     */       
/* 629 */       String html = generateGraphHTML(Arrays.asList(this.data), getTitre(), getColonneGrouper());
/* 630 */       setContentHtmlGraph(html);
/* 631 */     } catch (Exception ex) {
/* 632 */       if (open) {
/*     */         try {
/* 634 */           c.rollback();
/* 635 */         } catch (Exception rollbackEx) {
/* 636 */           rollbackEx.printStackTrace();
/*     */         } 
/*     */       }
/* 639 */       throw ex;
/*     */     } finally {
/* 641 */       if (open) {
/*     */         try {
/* 643 */           c.close();
/* 644 */         } catch (Exception e) {
/* 645 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String generateGraphHTML(List<?> items, String titre, String colonneGrouper) throws Exception {
/* 654 */     Map<String, Integer> groupedItems = extractGroupedItemCounts(items, colonneGrouper);
/*     */     
/* 656 */     Gson gson = new Gson();
/* 657 */     String json = gson.toJson(groupedItems);
/*     */     
/* 659 */     return "<div id=\"chart\"></div>\n<script>\n    const kanbanData = " + json + ";\n\n    const categories = Object.keys(kanbanData);\n    const values = Object.values(kanbanData);\n\n    const options = {\n        chart: {\n            type: 'bar',\n            height: 350,\n            width: '100%',\n        },\n        series: [{\n            name: 'Nombre',\n            data: values\n        }],\n        xaxis: {\n            categories: categories\n        },\n        title: {\n            text: '" + titre + "',\n            align: 'center'\n        },\n        responsive: [{\n            breakpoint: 700,\n            options: {\n                chart: {\n                    height: 300\n                }\n            }\n        }]\n    };\n\n    const chart = new ApexCharts(document.querySelector(\"#chart\"), options);\n    chart.render();\n</script>\n";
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
/*     */   public String getDebut() {
/* 696 */     return this.debut;
/*     */   }
/*     */   
/*     */   public void setDebut(String debut) {
/* 700 */     this.debut = debut;
/*     */   }
/*     */   
/*     */   public String getFin() {
/* 704 */     return this.fin;
/*     */   }
/*     */   
/*     */   public void setFin(String fin) {
/* 708 */     this.fin = fin;
/*     */   }
/*     */   
/*     */   public boolean isShowDateFilter() {
/* 712 */     return this.showDateFilter;
/*     */   }
/*     */   
/*     */   public void setShowDateFilter(boolean showDateFilter) {
/* 716 */     this.showDateFilter = showDateFilter;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getEntete() {
/* 720 */     return this.entete;
/*     */   }
/*     */   
/*     */   public void setEntete(ClassMAPTable entete) {
/* 724 */     this.entete = entete;
/*     */   }
/*     */   
/*     */   public String getColonneEntete() {
/* 728 */     return this.colonneEntete;
/*     */   }
/*     */   
/*     */   public void setColonneEntete(String colonneEntete) {
/* 732 */     this.colonneEntete = colonneEntete;
/*     */   }
/*     */   
/*     */   public boolean isActiveBtnDuplicate() {
/* 736 */     return this.activeBtnDuplicate;
/*     */   }
/*     */   
/*     */   public void setActiveBtnDuplicate(boolean activeBtnDuplicate) {
/* 740 */     this.activeBtnDuplicate = activeBtnDuplicate;
/*     */   }
/*     */   
/*     */   public String getLargeurSection() {
/* 744 */     return this.largeurSection;
/*     */   }
/*     */   
/*     */   public void setLargeurSection(String largeurSection) {
/* 748 */     this.largeurSection = largeurSection;
/*     */   }
/*     */   
/*     */   public boolean isActiveBtnRemove() {
/* 752 */     return this.activeBtnRemove;
/*     */   }
/*     */   
/*     */   public void setActiveBtnRemove(boolean activeBtnRemove) {
/* 756 */     this.activeBtnRemove = activeBtnRemove;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Kanban.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */