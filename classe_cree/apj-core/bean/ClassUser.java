/*    */ package bean;
/*    */ 
/*    */ import java.sql.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ClassUser
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String iduser;
/*    */   private String idverif;
/*    */   private String idrempli;
/*    */   private Date dateverif;
/*    */   private Date daterempli;
/*    */   private Date datesaisie;
/*    */   private String direction;
/*    */   String service;
/*    */   
/*    */   public String getDirection() {
/* 23 */     return this.direction;
/*    */   }
/*    */   
/*    */   public Date getDatesaisie() {
/* 27 */     return this.datesaisie;
/*    */   }
/*    */   
/*    */   public void setDatesaisie(Date datesaisie) {
/* 31 */     this.datesaisie = datesaisie;
/*    */   }
/*    */   
/*    */   public void setDirection(String direction) {
/* 35 */     this.direction = direction;
/*    */   }
/*    */   
/*    */   public String getService() {
/* 39 */     return this.service;
/*    */   }
/*    */   
/*    */   public void setService(String service) {
/* 43 */     this.service = service;
/*    */   }
/*    */   
/*    */   public String getIduser() {
/* 47 */     return this.iduser;
/*    */   }
/*    */   
/*    */   public void setIduser(String iduser) {
/* 51 */     this.iduser = iduser;
/*    */   }
/*    */   
/*    */   public String getIdverif() {
/* 55 */     return this.idverif;
/*    */   }
/*    */   
/*    */   public void setIdverif(String idverif) throws Exception {
/* 59 */     this.idverif = idverif;
/*    */   }
/*    */   
/*    */   public String getIdrempli() {
/* 63 */     return this.idrempli;
/*    */   }
/*    */   
/*    */   public void setIdrempli(String idrempli) throws Exception {
/* 67 */     this.idrempli = idrempli;
/*    */   }
/*    */   
/*    */   public Date getDateverif() {
/* 71 */     return this.dateverif;
/*    */   }
/*    */   
/*    */   public void setDateverif(Date dateverification) throws Exception {
/* 75 */     this.dateverif = dateverification;
/*    */   }
/*    */   
/*    */   public Date getDaterempli() {
/* 79 */     return this.daterempli;
/*    */   }
/*    */   
/*    */   public void setDaterempli(Date dateremplissage) throws Exception {
/* 83 */     this.daterempli = dateremplissage;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassUser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */