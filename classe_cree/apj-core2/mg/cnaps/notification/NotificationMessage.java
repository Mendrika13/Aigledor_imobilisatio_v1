/*     */ package mg.cnaps.notification;
/*     */ 
/*     */ import bean.Annotation;
/*     */ import bean.ClassEtat;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NotificationMessage
/*     */   extends ClassEtat
/*     */ {
/*     */   private String id;
/*     */   private String message;
/*     */   private Date daty;
/*     */   private String objet;
/*     */   private String destinataire;
/*     */   private String idobjet;
/*     */   private String lien;
/*     */   private String service;
/*     */   private int priorite;
/*     */   private int classee;
/*     */   private String heure;
/*     */   @Annotation(libelle = "Utilisateur")
/*     */   private String iduser_recevant;
/*     */   private String prestation;
/*     */   
/*     */   public String getPrestation() {
/*  32 */     return this.prestation;
/*     */   }
/*     */   
/*     */   public void setPrestation(String prestation) {
/*  36 */     this.prestation = prestation;
/*     */   }
/*     */   
/*     */   public int getPriorite() {
/*  40 */     return this.priorite;
/*     */   }
/*     */   public String getService() {
/*  43 */     return this.service;
/*     */   }
/*     */   public void setService(String service) {
/*  46 */     this.service = service;
/*     */   }
/*     */   public void setPriorite(int priorite) {
/*  49 */     this.priorite = priorite;
/*     */   }
/*     */   
/*     */   public int getClassee() {
/*  53 */     return this.classee;
/*     */   }
/*     */   
/*     */   public void setClassee(int classee) {
/*  57 */     this.classee = classee;
/*     */   }
/*     */   
/*     */   public String getIduser_recevant() {
/*  61 */     return this.iduser_recevant;
/*     */   }
/*     */   
/*     */   public void setIduser_recevant(String iduser_recevant) {
/*  65 */     if (getMode().compareTo("modif") == 0 && iduser_recevant != null && iduser_recevant.contains("/")) {
/*  66 */       String[] g = Utilitaire.split(iduser_recevant, "/");
/*  67 */       this.iduser_recevant = g[0];
/*     */       return;
/*     */     } 
/*  70 */     this.iduser_recevant = iduser_recevant;
/*     */   }
/*     */   
/*     */   public String getIdobjet() {
/*  74 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) throws Exception {
/*  78 */     if ((getMode().compareTo("modif") == 0 && idobjet == null) || (idobjet != null && idobjet.compareToIgnoreCase("") == 0)) {
/*  79 */       throw new Exception("Le champ id objet ne doit pas etre vide");
/*     */     }
/*  81 */     this.idobjet = idobjet;
/*     */   }
/*     */   
/*     */   public String getLien() {
/*  85 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/*  89 */     this.lien = lien;
/*     */   }
/*     */   
/*     */   public String getDestinataire() {
/*  93 */     return this.destinataire;
/*     */   }
/*     */   
/*     */   public void setDestinataire(String destinataire) {
/*  97 */     this.destinataire = destinataire;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 101 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/* 105 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getObjet() {
/* 109 */     return this.objet;
/*     */   }
/*     */   
/*     */   public void setObjet(String objet) {
/* 113 */     this.objet = objet;
/*     */   }
/*     */   
/*     */   public NotificationMessage() {
/* 117 */     setNomTable("NOTIFICATION");
/*     */   }
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 122 */     preparePk("NOTIF", "getSeqNotification");
/* 123 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getId() {
/* 127 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 131 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/* 135 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/* 139 */     this.message = message;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 144 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 149 */     return "id";
/*     */   }
/*     */   
/*     */   public String getHeure() {
/* 153 */     return this.heure;
/*     */   }
/*     */   
/*     */   public void setHeure(String heure) {
/* 157 */     this.heure = heure;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationMessage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */