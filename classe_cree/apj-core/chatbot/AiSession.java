/*     */ package chatbot;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class AiSession
/*     */   extends ClassMAPTable {
/*     */   String id;
/*     */   String userId;
/*     */   String status;
/*     */   Date dateStartedAt;
/*     */   String timeStartedAt;
/*     */   String lastSeenAt;
/*     */   int ttlMinutes;
/*     */   String metadataJson;
/*     */   
/*     */   public AiSession() {
/*  20 */     setNomTable("ai_session");
/*     */   }
/*     */   public AiSession(String userId, int ttlMinutes) {
/*  23 */     setNomTable("ai_session");
/*  24 */     setUserId(userId);
/*  25 */     setStatus("ACTIVE");
/*  26 */     setDateStartedAt(Utilitaire.dateDuJourSql());
/*  27 */     setTimeStartedAt(Utilitaire.heureCourante());
/*  28 */     setTtlMinutes(ttlMinutes);
/*     */   }
/*     */   public int updateLastSeenAt(String userId, String lastSeenAt) throws Exception {
/*  31 */     setLastSeenAt(lastSeenAt);
/*  32 */     return updateToTableWithHisto(userId);
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  36 */     return this.id;
/*     */   } public String getAttributIDName() {
/*  38 */     return "id";
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  42 */     preparePk("AIS", "get_seq_ai_session");
/*  43 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getId() {
/*  47 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  51 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getUserId() {
/*  55 */     return this.userId;
/*     */   }
/*     */   
/*     */   public void setUserId(String userId) {
/*  59 */     this.userId = userId;
/*     */   }
/*     */   
/*     */   public String getStatus() {
/*  63 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(String status) {
/*  67 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Date getDateStartedAt() {
/*  71 */     return this.dateStartedAt;
/*     */   }
/*     */   
/*     */   public void setDateStartedAt(Date dateStartedAt) {
/*  75 */     this.dateStartedAt = dateStartedAt;
/*     */   }
/*     */   
/*     */   public String getTimeStartedAt() {
/*  79 */     return this.timeStartedAt;
/*     */   }
/*     */   
/*     */   public void setTimeStartedAt(String timeStartedAt) {
/*  83 */     this.timeStartedAt = timeStartedAt;
/*     */   }
/*     */   
/*     */   public String getLastSeenAt() {
/*  87 */     return this.lastSeenAt;
/*     */   }
/*     */   
/*     */   public void setLastSeenAt(String lastSeenAt) {
/*  91 */     this.lastSeenAt = lastSeenAt;
/*     */   }
/*     */   
/*     */   public int getTtlMinutes() {
/*  95 */     return this.ttlMinutes;
/*     */   }
/*     */   
/*     */   public void setTtlMinutes(int ttlMinutes) {
/*  99 */     this.ttlMinutes = ttlMinutes;
/*     */   }
/*     */   
/*     */   public String getMetadataJson() {
/* 103 */     return this.metadataJson;
/*     */   }
/*     */   
/*     */   public void setMetadataJson(String metadataJson) {
/* 107 */     this.metadataJson = metadataJson;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\AiSession.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */