/*    */ package mg.cnaps.notification;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NotificationLibelleS
/*    */   extends NotificationLibelle
/*    */ {
/*    */   private String sous_prestation_libelle;
/*    */   private String heure;
/*    */   
/*    */   public NotificationLibelleS() {
/* 18 */     setNomTable("NOTIFICATION_LIBELLE3");
/*    */   }
/*    */   
/*    */   public String getSous_prestation_libelle() {
/* 22 */     return this.sous_prestation_libelle;
/*    */   }
/*    */   
/*    */   public void setSous_prestation_libelle(String sous_prestation_libelle) {
/* 26 */     this.sous_prestation_libelle = sous_prestation_libelle;
/*    */   }
/*    */   
/*    */   public String getHeure() {
/* 30 */     return this.heure;
/*    */   }
/*    */   
/*    */   public void setHeure(String heure) {
/* 34 */     this.heure = heure;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationLibelleS.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */