/*     */ package chatbot;
/*     */ 
/*     */ import bean.Champ;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.time.LocalDateTime;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ public class AgentHandler
/*     */ {
/*  15 */   public static String dateToday = "Aujourd'hui on est le " + LocalDateTime.now();
/*     */   
/*     */   public static String dispatchAgent(String query, String type, String bdd, Class<? extends ClassIA>[] tables, Connection c, String context, String summary) throws Exception {
/*  18 */     switch (type) {
/*     */       case "liste":
/*  20 */         return dateToday + ",context: " + context + "\n" + generateQueryDB(query, bdd, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */       case "analyse":
/*  22 */         return dateToday + ",context: " + context + "\n" + generateQueryDB(query, bdd, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */       case "saisie":
/*  24 */         return dateToday + ",context: " + context + "\n" + generateQuerySaisie(query, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */       case "lister":
/*  26 */         return dateToday + ",context: " + context + "\n" + generateQueryLister(query, bdd, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */       case "prevision":
/*  28 */         return dateToday + ",context: " + context + "\n" + generateQueryPrevi(query) + "\n what you've learnt in the past:" + summary;
/*     */       case "dev":
/*  30 */         return dateToday + ",context: " + context + "\n" + generateQueryDeveloppeur(query, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */       case "compta":
/*  32 */         return dateToday + ",context: " + context + "\n" + generateQueryCompta(query, bdd) + "\n what you've learnt in the past:" + summary;
/*     */       case "decisionnel":
/*  34 */         return dateToday + ",context: " + context + "\n" + generateQueryDecisionnel(query, bdd) + "\n what you've learnt in the past:" + summary;
/*     */       case "analytics":
/*  36 */         return dateToday + ",context: " + context + "\n" + generateQueryAnalytics(query, tables, c) + "\n what you've learnt in the past:" + summary;
/*     */     } 
/*  38 */     return null;
/*     */   }
/*     */   
/*     */   public static String dispatchAgentResponse(String type, String data, String prompt, String query, String context, String summary) throws Exception {
/*  42 */     switch (type) {
/*     */       case "compta":
/*  44 */         return dateToday + ",context: " + context + "\n" + generateComptaResponse(data, prompt, query) + "\n what you've learnt in the past:" + summary;
/*     */       case "decisionnel":
/*  46 */         return dateToday + ",context: " + context + "\n" + generateDecisionnelResponse(data, prompt, query) + "\n what you've learnt in the past:" + summary;
/*     */       case "analyse":
/*  48 */         return "Context: " + context + "\n" + generateAnalytics(data, prompt, query) + "\n what you've learnt in the past:" + summary;
/*     */       case "liste":
/*  50 */         return "Context: " + context + "\n" + generateAnalytics(data, prompt, query) + "\n what you've learnt in the past:" + summary;
/*     */     } 
/*  52 */     return dateToday + ",context: " + context + "\n" + generateDefaultResponse(data, prompt, query) + "\n what you've learnt in the past:" + summary;
/*     */   }
/*     */   
/*     */   public static String generateDefaultResponse(String data, String prompt, String query) throws Exception {
/*  56 */     Map<String, String> params = new HashMap<>();
/*  57 */     params.put("prompt", prompt);
/*  58 */     params.put("data", data);
/*  59 */     params.put("query", query);
/*     */     
/*  61 */     return PromptLoader.format("default_response", params);
/*     */   }
/*     */   public static String generateComptaResponse(String data, String prompt, String query) throws Exception {
/*  64 */     Map<String, String> params = new HashMap<>();
/*  65 */     params.put("prompt", prompt);
/*  66 */     params.put("data", data);
/*  67 */     params.put("query", query);
/*     */     
/*  69 */     return PromptLoader.format("compta_response", params);
/*     */   }
/*     */   public static String generateDecisionnelResponse(String data, String prompt, String query) throws Exception {
/*  72 */     Map<String, String> params = new HashMap<>();
/*  73 */     params.put("prompt", prompt);
/*  74 */     params.put("data", data);
/*  75 */     params.put("query", query);
/*     */     
/*  77 */     return PromptLoader.format("decisionnel_response", params);
/*     */   }
/*     */   public static String generateAnalytics(String data, String prompt, String query) throws Exception {
/*  80 */     Map<String, String> params = new HashMap<>();
/*  81 */     params.put("prompt", prompt);
/*  82 */     params.put("data", data);
/*  83 */     params.put("query", query);
/*     */     
/*  85 */     return PromptLoader.format("analytics", params);
/*     */   }
/*     */   public static String generateQueryType(String prompt, String appContext, String definitions) {
/*  88 */     Map<String, String> params = new HashMap<>();
/*  89 */     params.put("prompt", prompt);
/*  90 */     params.put("appContext", appContext);
/*  91 */     params.put("definitions", definitions);
/*     */     
/*  93 */     return PromptLoader.format("query_type", params);
/*     */   }
/*     */   
/*     */   public static String generateQueryLog(String prompt) {
/*  97 */     Map<String, String> params = new HashMap<>();
/*  98 */     params.put("prompt", prompt);
/*     */     
/* 100 */     return PromptLoader.format("query_log", params);
/*     */   }
/*     */   public static String summarize(String history) {
/* 103 */     Map<String, String> params = new HashMap<>();
/* 104 */     params.put("history", history);
/*     */     
/* 106 */     return PromptLoader.format("summary", params);
/*     */   }
/*     */   
/*     */   public static String generateQueryPrevi(String prompt) {
/* 110 */     Map<String, String> params = new HashMap<>();
/* 111 */     params.put("prompt", prompt);
/*     */     
/* 113 */     return PromptLoader.format("query_previ", params);
/*     */   }
/*     */   
/*     */   public static String generateQueryDeveloppeur(String query, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 117 */     return generateJavaCode(query) + " " + generateJSPPage(query);
/*     */   }
/*     */   public static String generateQueryCompta(String prompt, String bdd) throws Exception {
/* 120 */     Map<String, String> params = new HashMap<>();
/* 121 */     params.put("prompt", prompt);
/* 122 */     params.put("bdd", bdd);
/*     */     
/* 124 */     return PromptLoader.format("query_compta", params);
/*     */   }
/*     */   public static String generateQueryDecisionnel(String prompt, String bdd) throws Exception {
/* 127 */     Map<String, String> params = new HashMap<>();
/* 128 */     params.put("prompt", prompt);
/* 129 */     params.put("bdd", bdd);
/*     */     
/* 131 */     return PromptLoader.format("query_decisionnel", params);
/*     */   }
/*     */   public static String generateQueryAnalytics(String query, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 134 */     return "";
/*     */   }
/*     */   public static String generateJavaCode(String prompt) {
/* 137 */     Map<String, String> params = new HashMap<>();
/* 138 */     params.put("besoin", prompt);
/*     */     
/* 140 */     return PromptLoader.format("java_code", params);
/*     */   }
/*     */   
/*     */   public static String generateJSPPage(String besoin) {
/* 144 */     Map<String, String> params = new HashMap<>();
/* 145 */     params.put("besoin", besoin);
/*     */     
/* 147 */     return PromptLoader.format("jsp_page", params);
/*     */   }
/*     */   
/*     */   public static String generateQueryDB(String prompt, String bdd, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 151 */     String tableString = getTables(bdd, tables, c);
/* 152 */     Map<String, String> params = new HashMap<>();
/* 153 */     params.put("prompt", prompt);
/* 154 */     params.put("bdd", bdd);
/* 155 */     params.put("tables", tableString);
/*     */     
/* 157 */     return PromptLoader.format("query_db", params);
/*     */   }
/*     */   public static String generateQuerySaisie(String prompt, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 160 */     String tableString = getTablesSaisie(tables, c);
/* 161 */     Map<String, String> params = new HashMap<>();
/* 162 */     params.put("prompt", prompt);
/* 163 */     params.put("tables", tableString);
/*     */     
/* 165 */     return PromptLoader.format("query_saisie", params);
/*     */   }
/*     */   
/*     */   public static String generateQueryLister(String prompt, String bdd, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 169 */     String tableString = getTables(bdd, tables, c);
/* 170 */     Map<String, String> params = new HashMap<>();
/* 171 */     params.put("prompt", prompt);
/* 172 */     params.put("tables", tableString);
/*     */     
/* 174 */     return PromptLoader.format("query_lister", params);
/*     */   }
/*     */   private static String getTables(String bdd, Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 177 */     StringBuilder tablesString = new StringBuilder();
/*     */     
/* 179 */     for (Class<? extends ClassIA> tableClass : tables) {
/* 180 */       ClassIA table = tableClass.newInstance();
/* 181 */       Vector<Champ> champs = ListeColonneTable.getChampFromTable(table.getNomTableIA(), c);
/*     */ 
/*     */       
/* 184 */       tablesString.append("Nom table: ").append(table.getNomTableIA()).append(" => ");
/* 185 */       if (table.getClass().isAnnotationPresent((Class)AiTabDesc.class)) {
/* 186 */         String description = ((AiTabDesc)table.getClass().<AiTabDesc>getAnnotation(AiTabDesc.class)).value();
/* 187 */         tablesString.append(description);
/*     */       } 
/* 189 */       for (Champ champ : champs) {
/* 190 */         Field field = UtilChatbot.getDeclaredFieldIgnoreCase(table.getClass(), champ.getNomColonne());
/* 191 */         if (field != null) {
/* 192 */           field.setAccessible(true);
/* 193 */           tablesString.append(" ");
/* 194 */           tablesString.append(champ.getNomColonne()).append(" ").append(champ.getTypeColonne().toLowerCase());
/* 195 */           if (field.isAnnotationPresent((Class)AiColDesc.class)) {
/* 196 */             String description = ((AiColDesc)field.<AiColDesc>getAnnotation(AiColDesc.class)).value();
/* 197 */             tablesString.append(": ");
/* 198 */             tablesString.append(description);
/*     */           } 
/*     */         } 
/*     */       } 
/* 202 */       tablesString.append("Utilise les id_lib si tu veux chercher les noms, par example noms de produits : idproduitlib, noms des magasins : idmagasinlib, etc etc.\nTu ne peux pas utiliser d'autres colonnes que ce que je t'ai donner car je vais mapper la requete a un objet deja defini donc pas d'alias mais met dans les colonnes existant sauf ID la reponse des sommes, groupes, counts, etc.\nPas de FETCH FIRST ROWS ONLY, tu ne peux en aucun cas l'utiliser\nBase de donnee: " + bdd + ";");
/*     */ 
/*     */ 
/*     */       
/* 206 */       tablesString.append("\n");
/*     */     } 
/*     */     
/* 209 */     System.out.println(tablesString.toString());
/* 210 */     return tablesString.toString();
/*     */   }
/*     */   private static String getTablesSaisie(Class<? extends ClassIA>[] tables, Connection c) throws Exception {
/* 213 */     StringBuilder tablesString = new StringBuilder();
/*     */     
/* 215 */     for (Class<? extends ClassIA> tableClass : tables) {
/* 216 */       ClassIA table = tableClass.newInstance();
/* 217 */       Vector<Champ> champs = ListeColonneTable.getChampFromTable(table.getNomTableIA(), c);
/*     */       
/* 219 */       tablesString.append("Nom table: ").append(table.getNomTableIA()).append(" => ");
/* 220 */       if (table.getClass().isAnnotationPresent((Class)AiTabDesc.class)) {
/* 221 */         String description = ((AiTabDesc)table.getClass().<AiTabDesc>getAnnotation(AiTabDesc.class)).value();
/* 222 */         tablesString.append(description);
/*     */       } 
/*     */       
/* 225 */       for (Champ champ : champs) {
/* 226 */         Field field = UtilChatbot.getDeclaredFieldIgnoreCase(table.getClass(), champ.getNomColonne());
/* 227 */         if (field != null) {
/* 228 */           field.setAccessible(true);
/* 229 */           tablesString.append(" ");
/* 230 */           tablesString.append(champ.getNomColonne()).append(" ").append(champ.getTypeColonne().toLowerCase());
/* 231 */           if (field.isAnnotationPresent((Class)AiColDesc.class)) {
/* 232 */             String description = ((AiColDesc)field.<AiColDesc>getAnnotation(AiColDesc.class)).value();
/* 233 */             tablesString.append(": ");
/* 234 */             tablesString.append(description);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 239 */       tablesString.append(table.getSaisiePromptCompletion(c));
/* 240 */       tablesString.append(" | ");
/*     */     } 
/* 242 */     tablesString.append("\nTu ne peux pas utiliser d'autres colonnes que ce que je t'ai donner car je vais mapper la requete a un objet deja defini donc pas d'alias mais met dans les colonnes existant sauf ID la reponse des sommes, groupes, counts, etc.\n");
/*     */     
/* 244 */     System.out.println(tablesString.toString());
/* 245 */     return tablesString.toString();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\AgentHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */