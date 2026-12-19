/*     */ package mg.cnaps.notification;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ public class NotificationMessageLibelle
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String objet_message;
/*     */   private String message;
/*     */   private String expediteur;
/*     */   private String direction_expediteur;
/*     */   private String service;
/*     */   private String service_destinataire;
/*     */   private String idobjet;
/*     */   private int etat;
/*     */   private int priorite;
/*     */   private int classee;
/*     */   private String lien;
/*     */   private Date daty;
/*     */   private String IDUSER_RECEVANT;
/*     */   private String iduser;
/*     */   
/*     */   public String getIduser() {
/*  28 */     return this.iduser;
/*     */   }
/*     */   
/*     */   public void setIduser(String iduser) {
/*  32 */     if (getMode().compareTo("modif") == 0 && iduser != null && iduser.contains("/")) {
/*  33 */       String[] g = Utilitaire.split(iduser, "/");
/*  34 */       String t = g[0];
/*  35 */       this.iduser = g[0];
/*     */       return;
/*     */     } 
/*  38 */     this.iduser = iduser;
/*     */   }
/*     */   
/*     */   public int getPriorite() {
/*  42 */     return this.priorite;
/*     */   }
/*     */   
/*     */   public void setPriorite(int priorite) {
/*  46 */     this.priorite = priorite;
/*     */   }
/*     */   
/*     */   public int getClassee() {
/*  50 */     return this.classee;
/*     */   }
/*     */   
/*     */   public void setClassee(int classee) {
/*  54 */     this.classee = classee;
/*     */   }
/*     */   
/*     */   public String getIDUSER_RECEVANT() {
/*  58 */     return this.IDUSER_RECEVANT;
/*     */   }
/*     */   
/*     */   public void setIDUSER_RECEVANT(String IDUSER_RECEVANT) {
/*  62 */     if (getMode().compareTo("modif") == 0 && IDUSER_RECEVANT != null && IDUSER_RECEVANT.contains("/")) {
/*  63 */       String[] g = Utilitaire.split(IDUSER_RECEVANT, "/");
/*  64 */       String t = g[0];
/*  65 */       this.IDUSER_RECEVANT = g[0];
/*     */       return;
/*     */     } 
/*  68 */     this.IDUSER_RECEVANT = IDUSER_RECEVANT;
/*     */   }
/*     */   
/*     */   public String getId() {
/*  72 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  76 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getObjet_message() {
/*  80 */     return this.objet_message;
/*     */   }
/*     */   
/*     */   public void setObjet_message(String objet_message) {
/*  84 */     this.objet_message = objet_message;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  88 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  92 */     this.message = message;
/*     */   }
/*     */   
/*     */   public String getExpediteur() {
/*  96 */     return this.expediteur;
/*     */   }
/*     */   
/*     */   public void setExpediteur(String expediteur) {
/* 100 */     this.expediteur = expediteur;
/*     */   }
/*     */   
/*     */   public String getDirection_expediteur() {
/* 104 */     return this.direction_expediteur;
/*     */   }
/*     */   
/*     */   public void setDirection_expediteur(String direction_expediteur) {
/* 108 */     this.direction_expediteur = direction_expediteur;
/*     */   }
/*     */   
/*     */   public String getService() {
/* 112 */     return this.service;
/*     */   }
/*     */   
/*     */   public void setService(String service) {
/* 116 */     this.service = service;
/*     */   }
/*     */   
/*     */   public String getService_destinataire() {
/* 120 */     return this.service_destinataire;
/*     */   }
/*     */   
/*     */   public void setService_destinataire(String service_destinataire) {
/* 124 */     this.service_destinataire = service_destinataire;
/*     */   }
/*     */   
/*     */   public String getIdobjet() {
/* 128 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) {
/* 132 */     this.idobjet = idobjet;
/*     */   }
/*     */   
/*     */   public int getEtat() {
/* 136 */     return this.etat;
/*     */   }
/*     */   
/*     */   public void setEtat(int etat) {
/* 140 */     this.etat = etat;
/*     */   }
/*     */   
/*     */   public String getLien() {
/* 144 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/* 148 */     this.lien = lien;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 152 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/* 156 */     this.daty = daty;
/*     */   }
/*     */ 
/*     */   
/*     */   public NotificationMessageLibelle() {
/* 161 */     setNomTable("notification_libelle");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 166 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 171 */     return "id";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationMessageLibelle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */