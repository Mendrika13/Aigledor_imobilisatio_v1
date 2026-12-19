/*     */ package notification;
/*     */ 
/*     */ import bean.ClassEtat;
/*     */ import java.sql.Date;
/*     */ 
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
/*     */   private String iduser;
/*     */   private String direction;
/*     */   private String service;
/*     */   private String destinataire;
/*     */   
/*     */   public NotificationLibelle() {
/*  23 */     setNomTable("NOTIFICATION");
/*     */   }
/*     */   private String idobjet; private String lien; private String iduser_recevant; private String prestation; private String heure; private Date daty; private int priorite; private int classee;
/*     */   
/*     */   public String getTuppleID() {
/*  28 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  33 */     return "id";
/*     */   }
/*     */   
/*     */   public String getId() {
/*  37 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  41 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getObjet() {
/*  45 */     return this.objet;
/*     */   }
/*     */   
/*     */   public void setObjet(String objet) {
/*  49 */     this.objet = objet;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  53 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  57 */     this.message = message;
/*     */   }
/*     */   
/*     */   public String getPrestation() {
/*  61 */     return this.prestation;
/*     */   }
/*     */   
/*     */   public void setPrestation(String prestation) {
/*  65 */     this.prestation = prestation;
/*     */   }
/*     */   
/*     */   public String getIdobjet() {
/*  69 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) {
/*  73 */     this.idobjet = idobjet;
/*     */   }
/*     */   
/*     */   public String getIduser() {
/*  77 */     return this.iduser;
/*     */   }
/*     */   
/*     */   public void setIduser(String iduser) {
/*  81 */     this.iduser = iduser;
/*     */   }
/*     */   
/*     */   public String getService() {
/*  85 */     return this.service;
/*     */   }
/*     */   
/*     */   public void setService(String service) {
/*  89 */     this.service = service;
/*     */   }
/*     */   
/*     */   public String getDirection() {
/*  93 */     return this.direction;
/*     */   }
/*     */   
/*     */   public void setDirection(String direction) {
/*  97 */     this.direction = direction;
/*     */   }
/*     */   
/*     */   public int getPriorite() {
/* 101 */     return this.priorite;
/*     */   }
/*     */   
/*     */   public void setPriorite(int priorite) {
/* 105 */     this.priorite = priorite;
/*     */   }
/*     */   
/*     */   public int getClassee() {
/* 109 */     return this.classee;
/*     */   }
/*     */   
/*     */   public void setClassee(int classee) {
/* 113 */     this.classee = classee;
/*     */   }
/*     */   
/*     */   public String getLien() {
/* 117 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/* 121 */     this.lien = lien;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 125 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/* 129 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getIduser_recevant() {
/* 133 */     return this.iduser_recevant;
/*     */   }
/*     */   
/*     */   public void setIduser_recevant(String iduser_recevant) {
/* 137 */     this.iduser_recevant = iduser_recevant;
/*     */   }
/*     */   
/*     */   public String getDestinataire() {
/* 141 */     return this.destinataire;
/*     */   }
/*     */   
/*     */   public void setDestinataire(String destinataire) {
/* 145 */     this.destinataire = destinataire;
/*     */   }
/*     */   
/*     */   public String getHeure() {
/* 149 */     return this.heure;
/*     */   }
/*     */   
/*     */   public void setHeure(String heure) {
/* 153 */     this.heure = heure;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\notification\NotificationLibelle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */