/*     */ package chatbot;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ @AiTabDesc("These are the summaries for all conversations you've had, summaries you can learn from.")
/*     */ public class ChatSummary extends ClassMAPTable implements ClassIA {
/*     */   private String id;
/*     */   private String sessionId;
/*     */   private String userId;
/*     */   private String summaryText;
/*     */   private String keywords;
/*     */   private Date dateCreatedAt;
/*     */   private String timeCreatedAt;
/*     */   
/*     */   public String getNomTableIA() {
/*  20 */     return "chat_summary";
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassIA getClassSaisie() {
/*  25 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassListe() {
/*  29 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassAnalyse() {
/*  33 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getUrlSaisie() {
/*  38 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlListe() {
/*  42 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlAnalyse() {
/*  46 */     return "";
/*     */   }
/*     */   
/*     */   public ChatSummary() {
/*  50 */     setNomTable("chat_summary");
/*     */   }
/*     */   public ChatSummary(String sessionId, String userId, String summary, String keywords) {
/*  53 */     setNomTable("chat_summary");
/*  54 */     setSessionId(sessionId);
/*  55 */     setUserId(userId);
/*  56 */     setSummaryText(summary);
/*  57 */     setKeywords(keywords);
/*  58 */     setDateCreatedAt(Utilitaire.dateDuJourSql());
/*  59 */     setTimeCreatedAt(Utilitaire.heureCourante());
/*     */   }
/*     */   public static String summary() throws Exception {
/*  62 */     ChatSummary chatSummary = new ChatSummary();
/*  63 */     ChatSummary[] chatSummaries = (ChatSummary[])CGenUtil.rechercher(chatSummary, null, null, "");
/*  64 */     StringBuilder allText = new StringBuilder();
/*  65 */     for (ChatSummary chatSummary1 : chatSummaries) {
/*  66 */       allText.append(chatSummary1.getSummaryText()).append("\n");
/*     */     }
/*  68 */     return UtilChatbot.escapeQuotes(allText.toString());
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  72 */     return this.id;
/*     */   } public String getAttributIDName() {
/*  74 */     return "id";
/*     */   }
/*     */   public void construirePK(Connection c) throws Exception {
/*  77 */     preparePk("CHS", "get_seq_chat_summary");
/*  78 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getId() {
/*  82 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  86 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getSessionId() {
/*  90 */     return this.sessionId;
/*     */   }
/*     */   
/*     */   public void setSessionId(String sessionId) {
/*  94 */     this.sessionId = sessionId;
/*     */   }
/*     */   
/*     */   public String getUserId() {
/*  98 */     return this.userId;
/*     */   }
/*     */   
/*     */   public void setUserId(String userId) {
/* 102 */     this.userId = userId;
/*     */   }
/*     */   
/*     */   public String getSummaryText() {
/* 106 */     return this.summaryText;
/*     */   }
/*     */   
/*     */   public void setSummaryText(String summaryText) {
/* 110 */     this.summaryText = summaryText;
/*     */   }
/*     */   
/*     */   public String getKeywords() {
/* 114 */     return this.keywords;
/*     */   }
/*     */   
/*     */   public void setKeywords(String keywords) {
/* 118 */     this.keywords = keywords;
/*     */   }
/*     */   
/*     */   public Date getDateCreatedAt() {
/* 122 */     return this.dateCreatedAt;
/*     */   }
/*     */   
/*     */   public void setDateCreatedAt(Date dateCreatedAt) {
/* 126 */     this.dateCreatedAt = dateCreatedAt;
/*     */   }
/*     */   
/*     */   public String getTimeCreatedAt() {
/* 130 */     return this.timeCreatedAt;
/*     */   }
/*     */   
/*     */   public void setTimeCreatedAt(String timeCreatedAt) {
/* 134 */     this.timeCreatedAt = timeCreatedAt;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\ChatSummary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */