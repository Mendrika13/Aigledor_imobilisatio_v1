/*     */ package chatbot;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import org.json.JSONObject;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ @AiTabDesc("This table is your entire chat history with all users across multiple sessions.")
/*     */ public class AiTurn
/*     */   extends ClassMAPTable implements ClassIA {
/*     */   String id;
/*     */   @AiColDesc("The session that was used during this prompt")
/*     */   String sessionId;
/*     */   @AiColDesc("The role that sent the content, can either be bot aka you or user")
/*     */   String role;
/*     */   String content;
/*     */   int tokensPrompt;
/*     */   int tokensCompletion;
/*     */   @AiColDesc("The agent that executed the prompt")
/*     */   String agent;
/*     */   int latencyMs;
/*     */   Date dateCreatedAt;
/*     */   String timeCreatedAt;
/*     */   
/*     */   public String getNomTableIA() {
/*  28 */     return "ai_turn";
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassIA getClassSaisie() {
/*  33 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassListe() {
/*  37 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassAnalyse() {
/*  41 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getUrlSaisie() {
/*  46 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlListe() {
/*  50 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlAnalyse() {
/*  54 */     return "";
/*     */   }
/*     */   
/*     */   public AiTurn() {
/*  58 */     setNomTable("ai_turn");
/*     */   }
/*     */   public AiTurn(String sessionId, String role, String content, int tokensPrompt, int tokensCompletion, String agent, int latencyMs) {
/*  61 */     setNomTable("ai_turn");
/*  62 */     setSessionId(sessionId);
/*  63 */     setRole(role);
/*  64 */     setContent(content);
/*  65 */     setTokensPrompt(tokensPrompt);
/*  66 */     setTokensCompletion(tokensCompletion);
/*  67 */     setAgent(agent);
/*  68 */     setLatencyMs(latencyMs);
/*  69 */     setDateCreatedAt(Utilitaire.dateDuJourSql());
/*  70 */     setTimeCreatedAt(Utilitaire.heureCourante());
/*     */   }
/*     */   public static String context(String sessionId, int len) throws Exception {
/*  73 */     AiTurn turn = new AiTurn();
/*  74 */     turn.setSessionId(sessionId);
/*  75 */     AiTurn[] turns = (AiTurn[])CGenUtil.rechercher(turn, null, null, " order by dateCreatedAt,timeCreatedAt desc");
/*  76 */     StringBuilder allText = new StringBuilder();
/*  77 */     allText.append("Here is the context:").append("\n");
/*  78 */     if (turns.length > 0) {
/*  79 */       for (int i = 0; i < len; i++) {
/*  80 */         AiTurn turn1 = turns[i];
/*  81 */         allText.append(turn1.toString()).append("\n");
/*     */       } 
/*     */     }
/*  84 */     return allText.toString();
/*     */   }
/*     */   
/*     */   public static String history(String sessionId) throws Exception {
/*  88 */     AiTurn turn = new AiTurn();
/*  89 */     turn.setSessionId(sessionId);
/*  90 */     AiTurn[] turns = (AiTurn[])CGenUtil.rechercher(turn, null, null, " order by dateCreatedAt,timeCreatedAt");
/*  91 */     StringBuilder allText = new StringBuilder();
/*  92 */     for (AiTurn turn1 : turns) {
/*  93 */       allText.append(turn1.history()).append("\n");
/*     */     }
/*  95 */     return allText.toString();
/*     */   }
/*     */   
/*     */   public String toString() {
/*  99 */     return "Content=" + UtilChatbot.escapeQuotes(this.content) + " sent by " + this.role + ", using agent=" + this.agent + ", latency=" + this.latencyMs + "ms, tokensIn=" + this.tokensPrompt + ", tokensOut=" + this.tokensCompletion;
/*     */   }
/*     */   public String history() {
/* 102 */     return "Content=" + UtilChatbot.escapeQuotes(this.content) + " sent by " + this.role + ", using agent=" + this.agent;
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 106 */     preparePk("AIT", "get_seq_ai_turn");
/* 107 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/* 111 */     return this.id;
/*     */   } public String getAttributIDName() {
/* 113 */     return "id";
/*     */   }
/*     */   public String getId() {
/* 116 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 120 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getSessionId() {
/* 124 */     return this.sessionId;
/*     */   }
/*     */   
/*     */   public void setSessionId(String sessionId) {
/* 128 */     this.sessionId = sessionId;
/*     */   }
/*     */   
/*     */   public String getRole() {
/* 132 */     return this.role;
/*     */   }
/*     */   
/*     */   public void setRole(String role) {
/* 136 */     this.role = role;
/*     */   }
/*     */   
/*     */   public String getContent() {
/* 140 */     return this.content;
/*     */   }
/*     */   
/*     */   public void setContent(String content) {
/* 144 */     if (content != null && content.length() > 4000) {
/*     */       
/*     */       try {
/* 147 */         JSONObject json = new JSONObject(content);
/* 148 */         String iaResp = json.getString("iaResp");
/* 149 */         JSONObject reduced = new JSONObject();
/* 150 */         reduced.put("iaResp", iaResp);
/* 151 */         this.content = reduced.toString();
/* 152 */       } catch (Exception e) {
/*     */         
/* 154 */         this.content = content.substring(0, 3999);
/*     */       } 
/*     */     } else {
/* 157 */       this.content = content;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getTokensPrompt() {
/* 162 */     return this.tokensPrompt;
/*     */   }
/*     */   
/*     */   public void setTokensPrompt(int tokensPrompt) {
/* 166 */     this.tokensPrompt = tokensPrompt;
/*     */   }
/*     */   
/*     */   public int getTokensCompletion() {
/* 170 */     return this.tokensCompletion;
/*     */   }
/*     */   
/*     */   public void setTokensCompletion(int tokensCompletion) {
/* 174 */     this.tokensCompletion = tokensCompletion;
/*     */   }
/*     */   
/*     */   public String getAgent() {
/* 178 */     return this.agent;
/*     */   }
/*     */   
/*     */   public void setAgent(String agent) {
/* 182 */     this.agent = agent;
/*     */   }
/*     */   
/*     */   public int getLatencyMs() {
/* 186 */     return this.latencyMs;
/*     */   }
/*     */   
/*     */   public void setLatencyMs(int latencyMs) {
/* 190 */     this.latencyMs = latencyMs;
/*     */   }
/*     */   
/*     */   public Date getDateCreatedAt() {
/* 194 */     return this.dateCreatedAt;
/*     */   }
/*     */   
/*     */   public void setDateCreatedAt(Date dateCreatedAt) {
/* 198 */     this.dateCreatedAt = dateCreatedAt;
/*     */   }
/*     */   
/*     */   public String getTimeCreatedAt() {
/* 202 */     return this.timeCreatedAt;
/*     */   }
/*     */   
/*     */   public void setTimeCreatedAt(String timeCreatedAt) {
/* 206 */     this.timeCreatedAt = timeCreatedAt;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\AiTurn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */