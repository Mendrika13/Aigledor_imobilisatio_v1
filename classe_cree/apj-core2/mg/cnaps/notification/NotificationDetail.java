/*    */ package mg.cnaps.notification;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NotificationDetail
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String idnotif;
/*    */   private String refuser;
/*    */   private String nom;
/*    */   private String prenom;
/*    */   private String iduser;
/*    */   private String idobjet;
/*    */   
/*    */   public String getTuppleID() {
/* 22 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 27 */     return "id";
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 32 */     preparePk("NFD", "getSeqNOTIFDETAIL");
/* 33 */     setId(makePK(c));
/*    */   }
/*    */   public NotificationDetail() {
/* 36 */     setNomTable("notif_detail");
/*    */   }
/*    */   
/*    */   public String getId() {
/* 40 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 44 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getIdnotif() {
/* 48 */     return this.idnotif;
/*    */   }
/*    */   
/*    */   public void setIdnotif(String idnotif) {
/* 52 */     this.idnotif = idnotif;
/*    */   }
/*    */   
/*    */   public String getRefuser() {
/* 56 */     return this.refuser;
/*    */   }
/*    */   
/*    */   public void setRefuser(String refuser) {
/* 60 */     this.refuser = refuser;
/*    */   }
/*    */   
/*    */   public String getNom() {
/* 64 */     return this.nom;
/*    */   }
/*    */   
/*    */   public void setNom(String nom) {
/* 68 */     this.nom = nom;
/*    */   }
/*    */   
/*    */   public String getPrenom() {
/* 72 */     return this.prenom;
/*    */   }
/*    */   
/*    */   public void setPrenom(String prenom) {
/* 76 */     this.prenom = prenom;
/*    */   }
/*    */   
/*    */   public String getIduser() {
/* 80 */     return this.iduser;
/*    */   }
/*    */   
/*    */   public void setIduser(String iduser) {
/* 84 */     if (getMode().compareTo("modif") == 0 && iduser != null && iduser.contains("/")) {
/* 85 */       String[] g = Utilitaire.split(iduser, "/");
/* 86 */       String t = g[0];
/* 87 */       this.iduser = g[0];
/*    */       return;
/*    */     } 
/* 90 */     this.iduser = iduser;
/*    */   }
/*    */   
/*    */   public String getIdobjet() {
/* 94 */     return this.idobjet;
/*    */   }
/*    */   
/*    */   public void setIdobjet(String idobjet) {
/* 98 */     this.idobjet = idobjet;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationDetail.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */