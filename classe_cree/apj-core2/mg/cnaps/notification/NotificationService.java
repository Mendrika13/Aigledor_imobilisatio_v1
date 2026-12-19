/*     */ package mg.cnaps.notification;
/*     */ 
/*     */ import constante.ConstanteEtat;
/*     */ import historique.MapUtilisateur;
/*     */ import historique.MapUtilisateurServiceDirection;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.Time;
/*     */ import java.util.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NotificationService
/*     */ {
/*     */   public static void createNotification(String currentUser, String objet, String message, String userDest, String serviceDest, String directionDest, String idObjet, String lien, int priorite, int classee, Connection c) throws Exception {
/*  22 */     Date daty = new Date();
/*  23 */     Date dateZao = new Date(daty.getTime());
/*  24 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/*  26 */     NotificationMessage notification = new NotificationMessage();
/*  27 */     notification.setDaty(dateZao);
/*  28 */     notification.setHeure("" + timeZao);
/*  29 */     notification.setIduser(currentUser);
/*  30 */     notification.setObjet(objet);
/*  31 */     notification.setMessage(message);
/*  32 */     notification.setDestinataire(userDest);
/*  33 */     notification.setService(serviceDest);
/*  34 */     notification.setDirection(directionDest);
/*  35 */     notification.setIdobjet(idObjet);
/*  36 */     notification.setLien(lien);
/*  37 */     notification.setPriorite(priorite);
/*  38 */     notification.setClassee(classee);
/*  39 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/*  40 */     notification.construirePK(c);
/*  41 */     notification.insertToTable(c);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String createNotification(String currentUser, String objet, String message, String userDest, String serviceDest, String directionDest, String idObjet, String lien, Connection c) throws Exception {
/*  46 */     Date daty = new Date();
/*  47 */     Date dateZao = new Date(daty.getTime());
/*  48 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/*  50 */     NotificationMessage notification = new NotificationMessage();
/*  51 */     notification.setDaty(dateZao);
/*  52 */     notification.setHeure("" + timeZao);
/*  53 */     notification.setIduser(currentUser);
/*  54 */     notification.setObjet(objet);
/*  55 */     notification.setMessage(message);
/*  56 */     notification.setDestinataire(userDest);
/*  57 */     notification.setIduser_recevant(userDest);
/*  58 */     notification.setService(serviceDest);
/*  59 */     notification.setDirection(directionDest);
/*  60 */     notification.setIdobjet(idObjet);
/*  61 */     notification.setLien(lien);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/*  69 */     notification.construirePK(c);
/*  70 */     notification.insertToTable(c);
/*  71 */     return notification.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void createNotification(Date daty, String objetDeLaNotification, String message, String destinataire, String idobjet, String lien, MapUtilisateur u, String service, String direction, Connection c) throws Exception {
/*  76 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/*  78 */     NotificationMessage notification = new NotificationMessage();
/*  79 */     notification.setDaty(daty);
/*  80 */     notification.setHeure("" + timeZao);
/*  81 */     notification.setObjet(objetDeLaNotification);
/*  82 */     notification.setMessage(message);
/*  83 */     notification.setIdobjet(idobjet);
/*  84 */     notification.setLien(lien);
/*  85 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/*  86 */     notification.setIduser(u.getTuppleID());
/*  87 */     notification.setService(service);
/*  88 */     notification.setDirection(direction);
/*  89 */     notification.setDestinataire(destinataire);
/*  90 */     notification.construirePK(c);
/*  91 */     notification.insertToTable(c);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String createNotification(Date daty, String objetDeLaNotification, String message, String destinataire, String idobjet, String lien, MapUtilisateur u, Connection c) throws Exception {
/*  96 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/*  98 */     NotificationMessage notification = new NotificationMessage();
/*  99 */     notification.setDaty(daty);
/* 100 */     notification.setHeure("" + timeZao);
/* 101 */     notification.setObjet(objetDeLaNotification);
/* 102 */     notification.setMessage(message);
/* 103 */     notification.setDestinataire(destinataire);
/* 104 */     notification.setIdobjet(idobjet);
/* 105 */     notification.setLien(lien);
/* 106 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/* 107 */     notification.setIduser(u.getTuppleID());
/* 108 */     notification.construirePK(c);
/* 109 */     notification.insertToTable(c);
/* 110 */     return notification.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String createNotification(Date daty, String objetDeLaNotification, String message, String destinataire, String idobjet, String lien, int priorite, MapUtilisateur u, Connection c) throws Exception {
/* 115 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/* 117 */     NotificationMessage notification = new NotificationMessage();
/* 118 */     notification.setDaty(daty);
/* 119 */     notification.setHeure("" + timeZao);
/* 120 */     notification.setObjet(objetDeLaNotification);
/* 121 */     notification.setMessage(message);
/* 122 */     notification.setDestinataire(destinataire);
/* 123 */     notification.setIdobjet(idobjet);
/* 124 */     notification.setLien(lien);
/* 125 */     notification.setPriorite(priorite);
/* 126 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/* 127 */     notification.setIduser(u.getTuppleID());
/* 128 */     notification.construirePK(c);
/* 129 */     notification.insertToTable(c);
/* 130 */     return notification.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String createNotification(Date daty, String objetDeLaNotification, String message, String destinataire, String idobjet, String lien, int priorite, String iduser, String direction, String service, MapUtilisateur u, Connection c) throws Exception {
/* 135 */     Time timeZao = new Time(daty.getHours(), daty.getMinutes(), daty.getSeconds());
/*     */     
/* 137 */     NotificationMessage notification = new NotificationMessage();
/* 138 */     notification.setDaty(daty);
/* 139 */     notification.setHeure("" + timeZao);
/* 140 */     notification.setObjet(objetDeLaNotification);
/* 141 */     notification.setMessage(message);
/* 142 */     notification.setDestinataire(destinataire);
/* 143 */     notification.setIdobjet(idobjet);
/* 144 */     notification.setLien(lien);
/* 145 */     notification.setPriorite(priorite);
/* 146 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/* 147 */     notification.setIduser(u.getTuppleID());
/* 148 */     notification.setIduser(iduser);
/* 149 */     notification.setDirection(direction);
/* 150 */     notification.setService(service);
/* 151 */     notification.construirePK(c);
/* 152 */     notification.insertToTable(c);
/* 153 */     return notification.getId();
/*     */   }
/*     */   
/*     */   public static void updateNotif(String idnotif, String serviceDest, String directionDest, String userDest, Connection c) throws Exception {
/* 157 */     String apresSet = " daty ='" + Utilitaire.dateDuJour() + "'";
/* 158 */     if (serviceDest != null && serviceDest.compareToIgnoreCase("") != 0) {
/* 159 */       apresSet = apresSet + " , service = '" + serviceDest + "'";
/*     */     }
/* 161 */     if (directionDest != null && directionDest.compareToIgnoreCase("") != 0) {
/* 162 */       apresSet = apresSet + " , direction = '" + directionDest + "'";
/*     */     }
/* 164 */     if (userDest != null && userDest.compareToIgnoreCase("") != 0) {
/* 165 */       apresSet = apresSet + " , destinataire = '" + userDest + "'";
/*     */     }
/* 167 */     NotificationMessage notif = new NotificationMessage();
/* 168 */     apresSet = apresSet + " where id = '" + idnotif + "'";
/* 169 */     notif.updateToTable(apresSet, c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String conditionLectureNotification(MapUtilisateurServiceDirection currentUser) {
/* 177 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String createNotificationAccueil(String prestation, String currentUser, String objet, String message, String userDest, String serviceDest, String directionDest, String idObjet, String lien, Connection c) throws Exception {
/* 183 */     NotificationMessage notification = new NotificationMessage();
/* 184 */     notification.setDaty(Utilitaire.dateDuJourSql());
/* 185 */     notification.setIduser(currentUser);
/* 186 */     notification.setObjet(objet);
/* 187 */     notification.setMessage(message);
/* 188 */     notification.setDestinataire(userDest);
/* 189 */     notification.setService(serviceDest);
/* 190 */     notification.setDirection(directionDest);
/* 191 */     notification.setIdobjet(idObjet);
/* 192 */     notification.setLien(lien);
/* 193 */     notification.setPrestation(prestation);
/*     */ 
/*     */     
/* 196 */     notification.setEtat(ConstanteEtat.getEtatCreer());
/* 197 */     notification.construirePK(c);
/* 198 */     notification.insertToTable(c);
/* 199 */     return notification.getId();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\notification\NotificationService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */