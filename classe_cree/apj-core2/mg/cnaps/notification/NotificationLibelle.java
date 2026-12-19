/*     */ package mg.cnaps.notification;
/*     */ 
/*     */ import bean.ClassEtat;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NotificationLibelle
/*     */   extends ClassEtat
/*     */ {
/*     */   private String id;
/*     */   private String objet;
/*     */   private String message;
/*     */   private String expediteur;
/*     */   private String idobjet;
/*     */   private String idpers;
/*     */   private String idservice;
/*     */   private String iddirection;
/*     */   private int priorite;
/*     */   private int classee;
/*     */   private String lien;
/*     */   private Date daty;
/*     */   private String iduser_recevant;
/*     */   private String destinataire;
/*     */   
/*     */   public NotificationLibelle() {
/*  30 */     setNomTable("NOTIFICATION_LIBELLE2");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  35 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  40 */     return "id";
/*     */   }
/*     */   
/*     */   public String getId() {
/*  44 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  48 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getObjet() {
/*  52 */     return this.objet;
/*     */   }
/*     */   
/*     */   public void setObjet(String objet) {
/*  56 */     this.objet = objet;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  60 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  64 */     this.message = message;
/*     */   }
/*     */   
/*     */   public String getIdobjet() {
/*  68 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) {
/*  72 */     this.idobjet = idobjet;
/*     */   }
/*     */   
/*     */   public int getPriorite() {
/*  76 */     return this.priorite;
/*     */   }
/*     */   
/*     */   public void setPriorite(int priorite) {
/*  80 */     this.priorite = priorite;
/*     */   }
/*     */   
/*     */   public int getClassee() {
/*  84 */     return this.classee;
/*     */   }
/*     */   
/*     */   public void setClassee(int classee) {
/*  88 */     this.classee = classee;
/*     */   }
/*     */   
/*     */   public String getLien() {
/*  92 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/*  96 */     this.lien = lien;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 100 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/* 104 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getIduser_recevant() {
/* 108 */     return this.iduser_recevant;
/*     */   }
/*     */   
/*     */   public void setIduser_recevant(String iduser_recevant) {
/* 112 */     if (getMode().compareTo("modif") == 0 && iduser_recevant != null && iduser_recevant.contains("/")) {
/* 113 */       String[] g = Utilitaire.split(iduser_recevant, "/");
/* 114 */       String t = g[0];
/* 115 */       this.iduser_recevant = g[0];
/*     */       return;
/*     */     } 
/* 118 */     this.iduser_recevant = iduser_recevant;
/*     */   }
/*     */   
/*     */   public String getExpediteur() {
/* 122 */     return this.expediteur;
/*     */   }
/*     */   
/*     */   public void setExpediteur(String expediteur) {
/* 126 */     this.expediteur = expediteur;
/*     */   }
/*     */   
/*     */   public String getDestinataire() {
/* 130 */     return this.destinataire;
/*     */   }
/*     */   
/*     */   public void setDestinataire(String destinataire) {
/* 134 */     this.destinataire = destinataire;
/*     */   }
/*     */   
/*     */   public String getIdpers() {
/* 138 */     return this.idpers;
/*     */   }
/*     */   
/*     */   public void setIdpers(String idpers) {
/* 142 */     this.idpers = idpers;
/*     */   }
/*     */   
/*     */   public String getIdservice() {
/* 146 */     return this.idservice;
/*     */   }
/*     */   
/*     */   public void setIdservice(String idservice) {
/* 150 */     this.idservice = idservice;
/*     */   }
/*     */   
/*     */   public String getIddirection() {
/* 154 */     return this.iddirection;
/*     */   }
/*     */   
/*     */   public void setIddirection(String iddirection) {
/* 158 */     this.iddirection = iddirection;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationLibelle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */