/*    */ package utilitaire;
/*    */ 
/*    */ import java.sql.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AlerteMessage
/*    */ {
/*    */   private String id;
/*    */   private Date daty;
/*    */   private String message;
/*    */   private String objet;
/*    */   private String lieu;
/*    */   private String remarque;
/*    */   private int etat;
/*    */   
/*    */   public String getId() {
/* 25 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 29 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Date getDaty() {
/* 33 */     return this.daty;
/*    */   }
/*    */   
/*    */   public void setDaty(Date daty) {
/* 37 */     this.daty = daty;
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 41 */     return this.message;
/*    */   }
/*    */   
/*    */   public void setMessage(String message) {
/* 45 */     this.message = message;
/*    */   }
/*    */   
/*    */   public String getObjet() {
/* 49 */     return this.objet;
/*    */   }
/*    */   
/*    */   public void setObjet(String objet) {
/* 53 */     this.objet = objet;
/*    */   }
/*    */   
/*    */   public String getLieu() {
/* 57 */     return this.lieu;
/*    */   }
/*    */   
/*    */   public void setLieu(String lieu) {
/* 61 */     this.lieu = lieu;
/*    */   }
/*    */   
/*    */   public String getRemarque() {
/* 65 */     return this.remarque;
/*    */   }
/*    */   
/*    */   public void setRemarque(String remarque) {
/* 69 */     this.remarque = remarque;
/*    */   }
/*    */   
/*    */   public int getEtat() {
/* 73 */     return this.etat;
/*    */   }
/*    */   
/*    */   public void setEtat(int etat) {
/* 77 */     this.etat = etat;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\AlerteMessage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */