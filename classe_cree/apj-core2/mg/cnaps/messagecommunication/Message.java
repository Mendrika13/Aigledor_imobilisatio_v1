/*    */ package mg.cnaps.messagecommunication;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Timestamp;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Message
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String idconversation;
/*    */   private String sender;
/*    */   private String receiver;
/*    */   private String msg;
/*    */   private Timestamp dateheure;
/*    */   private String statut;
/*    */   
/*    */   public Message() {
/* 22 */     setNomTable("message");
/*    */   }
/*    */   
/*    */   public String getTuppleID() {
/* 26 */     return this.id;
/*    */   }
/*    */   
/*    */   public String getAttributIDName() {
/* 30 */     return "id";
/*    */   }
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 34 */     preparePk("MSG", "getSeqmessage");
/* 35 */     setId(makePK(c));
/*    */   }
/*    */   
/*    */   public String getId() {
/* 39 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 43 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getSender() {
/* 47 */     return Utilitaire.champNull(this.sender);
/*    */   }
/*    */   
/*    */   public void setSender(String sender) {
/* 51 */     this.sender = sender;
/*    */   }
/*    */   
/*    */   public String getMsg() {
/* 55 */     return Utilitaire.champNull(this.msg);
/*    */   }
/*    */   
/*    */   public void setMsg(String msg) {
/* 59 */     this.msg = msg;
/*    */   }
/*    */   
/*    */   public String getStatut() {
/* 63 */     return Utilitaire.champNull(this.statut);
/*    */   }
/*    */   
/*    */   public void setStatut(String statut) {
/* 67 */     this.statut = statut;
/*    */   }
/*    */   
/*    */   public Timestamp getDateheure() {
/* 71 */     return this.dateheure;
/*    */   }
/*    */   
/*    */   public void setDateheure(Timestamp dateheure) {
/* 75 */     this.dateheure = dateheure;
/*    */   }
/*    */   
/*    */   public String getIdconversation() {
/* 79 */     return Utilitaire.champNull(this.idconversation);
/*    */   }
/*    */   
/*    */   public void setIdconversation(String idconversation) {
/* 83 */     this.idconversation = idconversation;
/*    */   }
/*    */   
/*    */   public String getReceiver() {
/* 87 */     return Utilitaire.champNull(this.receiver);
/*    */   }
/*    */   
/*    */   public void setReceiver(String receiver) {
/* 91 */     this.receiver = receiver;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\messagecommunication\Message.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */