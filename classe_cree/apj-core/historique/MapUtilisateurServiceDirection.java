/*    */ package historique;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapUtilisateurServiceDirection
/*    */   extends MapUtilisateur
/*    */ {
/*    */   String service;
/*    */   String direction;
/*    */   
/*    */   public MapUtilisateurServiceDirection(int refus, String loginus, String pwdus, String nomus, String adrus, String telus, String idrol, String service, String direction) throws Exception {
/* 13 */     super(refus, loginus, pwdus, nomus, adrus, telus, idrol);
/* 14 */     setService(service);
/* 15 */     setDirection(direction);
/*    */   }
/*    */   
/*    */   public MapUtilisateurServiceDirection() {
/* 19 */     setNomTable("utilisateurrole");
/*    */   }
/*    */   
/*    */   public String getService() {
/* 23 */     return this.service;
/*    */   }
/*    */   
/*    */   public void setService(String service) {
/* 27 */     this.service = service;
/*    */   }
/*    */   
/*    */   public String getDirection() {
/* 31 */     return this.direction;
/*    */   }
/*    */   
/*    */   public void setDirection(String direction) {
/* 35 */     this.direction = direction;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 40 */     return String.valueOf(getRefuser());
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\MapUtilisateurServiceDirection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */