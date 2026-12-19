/*     */ package chatbot;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import bean.Constante;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ @AiTabDesc("If the user wants to know about user metrics like token usage and cost and latency or even agent usage, this is the right table.")
/*     */ public class AiAgentCall
/*     */   extends ClassMAPTable
/*     */   implements ClassIA {
/*     */   private String id;
/*     */   private String userId;
/*     */   private String sessionId;
/*     */   @AiColDesc("The agent that executed the prompt")
/*     */   private String agent;
/*     */   @AiColDesc("The approximate number of tokens for the prompt sent")
/*     */   private int tokensIn;
/*     */   @AiColDesc("The approximate number of tokens for your response")
/*     */   private int tokensOut;
/*     */   @AiColDesc("The total cost of the call")
/*     */   private double costMga;
/*     */   private String success;
/*     */   @AiColDesc("The latency in Ms for the response")
/*     */   private int latencyMs;
/*     */   private Date createdAt;
/*     */   
/*     */   public String getNomTableIA() {
/*  30 */     return "ai_agent_call";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassIA getClassSaisie() {
/*  36 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassListe() {
/*  40 */     return this;
/*     */   }
/*     */   
/*     */   public ClassIA getClassAnalyse() {
/*  44 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getUrlSaisie() {
/*  49 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlListe() {
/*  53 */     return "";
/*     */   }
/*     */   
/*     */   public String getUrlAnalyse() {
/*  57 */     return "";
/*     */   }
/*     */   
/*     */   public AiAgentCall() {
/*  61 */     setNomTable("ai_agent_call");
/*     */   }
/*     */   public AiAgentCall(String userId, String sessionId, String agent, int tokensIn, int tokensOut, int latencyMs) {
/*  64 */     setNomTable("ai_agent_call");
/*  65 */     setUserId(userId);
/*  66 */     setSessionId(sessionId);
/*  67 */     setAgent(agent);
/*  68 */     setTokensIn(tokensIn);
/*  69 */     setTokensOut(tokensOut);
/*  70 */     setLatencyMs(latencyMs);
/*  71 */     setCreatedAt(Utilitaire.dateDuJourSql());
/*     */   }
/*     */   public static double calculateCostUSD(int tokensIn, int tokensOut) {
/*  74 */     double costIn = tokensIn * Constante.GeminicostIn;
/*  75 */     double costOut = tokensOut * Constante.GeminicostOut;
/*  76 */     return costIn + costOut;
/*     */   }
/*     */   
/*     */   public void calculateCostMGA(double usdToMgaRate) {
/*  80 */     double c = calculateCostUSD(getTokensIn(), getTokensOut()) * usdToMgaRate;
/*  81 */     setCostMga(c);
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  85 */     return this.id;
/*     */   }
/*     */   public String getAttributIDName() {
/*  88 */     return "id";
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  92 */     preparePk("AIC", "get_seq_ai_agent_call");
/*  93 */     setId(makePK(c));
/*     */   }
/*     */   
/*  96 */   public String getId() { return this.id; } public void setId(String id) {
/*  97 */     this.id = id;
/*     */   }
/*  99 */   public String getUserId() { return this.userId; } public void setUserId(String userId) {
/* 100 */     this.userId = userId;
/*     */   }
/* 102 */   public String getSessionId() { return this.sessionId; } public void setSessionId(String sessionId) {
/* 103 */     this.sessionId = sessionId;
/*     */   }
/* 105 */   public String getAgent() { return this.agent; } public void setAgent(String agent) {
/* 106 */     this.agent = agent;
/*     */   }
/* 108 */   public int getTokensIn() { return this.tokensIn; } public void setTokensIn(int tokensIn) {
/* 109 */     this.tokensIn = tokensIn;
/*     */   }
/* 111 */   public int getTokensOut() { return this.tokensOut; } public void setTokensOut(int tokensOut) {
/* 112 */     this.tokensOut = tokensOut;
/*     */   }
/* 114 */   public double getCostMga() { return this.costMga; } public void setCostMga(double costMga) {
/* 115 */     this.costMga = costMga;
/*     */   }
/* 117 */   public String getSuccess() { return this.success; } public void setSuccess(String success) {
/* 118 */     this.success = success;
/*     */   }
/* 120 */   public int getLatencyMs() { return this.latencyMs; } public void setLatencyMs(int latencyMs) {
/* 121 */     this.latencyMs = latencyMs;
/*     */   }
/* 123 */   public Date getCreatedAt() { return this.createdAt; } public void setCreatedAt(Date createdAt) {
/* 124 */     this.createdAt = createdAt;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\AiAgentCall.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */