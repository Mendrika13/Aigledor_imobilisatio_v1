/*     */ package mg.cnaps.notification;
/*     */ 
/*     */ import bean.ClassEtat;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class NotifRecu extends ClassEtat {
/*     */   private Date daty;
/*     */   private String objet;
/*     */   private String message;
/*     */   private String direction_initiale;
/*     */   private String service_initiale;
/*     */   private String destinataire;
/*     */   private String lien;
/*     */   private String id;
/*     */   private String idnotif;
/*     */   private String refuser;
/*     */   private String nom;
/*     */   private String prenom;
/*     */   private String iduser;
/*     */   private String idobjet;
/*     */   
/*     */   public NotifRecu(Date daty, String objet, String message, String direction_initiale, String service_initiale, String destinataire, String lien, String id, String idnotif, String refuser, String nom, String prenom, String iduser, String idobjet) {
/*  24 */     setDaty(daty);
/*  25 */     setObjet(objet);
/*  26 */     setMessage(message);
/*  27 */     setDirection_initiale(direction_initiale);
/*  28 */     setService_initiale(service_initiale);
/*  29 */     setDestinataire(destinataire);
/*  30 */     setLien(lien);
/*  31 */     setId(id);
/*  32 */     setIdnotif(idnotif);
/*  33 */     setRefuser(refuser);
/*  34 */     setNom(nom);
/*  35 */     setPrenom(prenom);
/*  36 */     setIduser(iduser);
/*  37 */     setIdobjet(idobjet);
/*     */   }
/*     */   
/*     */   public String getDirection_initiale() {
/*  41 */     return this.direction_initiale;
/*     */   }
/*     */   public void setDirection_initiale(String direction_initiale) {
/*  44 */     this.direction_initiale = direction_initiale;
/*     */   }
/*     */   public String getService_initiale() {
/*  47 */     return this.service_initiale;
/*     */   }
/*     */   public void setService_initiale(String service_initiale) {
/*  50 */     this.service_initiale = service_initiale;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/*  54 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/*  58 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getObjet() {
/*  62 */     return this.objet;
/*     */   }
/*     */   
/*     */   public void setObjet(String objet) {
/*  66 */     this.objet = objet;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  70 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  74 */     this.message = message;
/*     */   }
/*     */   
/*     */   public String getDestinataire() {
/*  78 */     return this.destinataire;
/*     */   }
/*     */   
/*     */   public void setDestinataire(String destinataire) {
/*  82 */     this.destinataire = destinataire;
/*     */   }
/*     */   
/*     */   public String getLien() {
/*  86 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/*  90 */     this.lien = lien;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  95 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 100 */     return "id";
/*     */   }
/*     */ 
/*     */   
/*     */   public NotifRecu() {
/* 105 */     setNomTable("NOTIF_COMPLET");
/*     */   }
/*     */   
/*     */   public String getId() {
/* 109 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 113 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getIdnotif() {
/* 117 */     return this.idnotif;
/*     */   }
/*     */   
/*     */   public void setIdnotif(String idnotif) {
/* 121 */     this.idnotif = idnotif;
/*     */   }
/*     */   
/*     */   public String getRefuser() {
/* 125 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(String refuser) {
/* 129 */     this.refuser = refuser;
/*     */   }
/*     */   
/*     */   public String getNom() {
/* 133 */     return this.nom;
/*     */   }
/*     */   
/*     */   public void setNom(String nom) {
/* 137 */     this.nom = nom;
/*     */   }
/*     */   
/*     */   public String getPrenom() {
/* 141 */     return this.prenom;
/*     */   }
/*     */   
/*     */   public void setPrenom(String prenom) {
/* 145 */     this.prenom = prenom;
/*     */   }
/*     */   
/*     */   public String getIduser() {
/* 149 */     return this.iduser;
/*     */   }
/*     */   
/*     */   public void setIduser(String iduser) {
/* 153 */     if (getMode().compareTo("modif") == 0 && iduser != null && iduser.contains("/")) {
/* 154 */       String[] g = Utilitaire.split(iduser, "/");
/* 155 */       String t = g[0];
/* 156 */       this.iduser = g[0];
/*     */       return;
/*     */     } 
/* 159 */     this.iduser = iduser;
/*     */   }
/*     */   
/*     */   public String getIdobjet() {
/* 163 */     return this.idobjet;
/*     */   }
/*     */   
/*     */   public void setIdobjet(String idobjet) {
/* 167 */     this.idobjet = idobjet;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotifRecu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */