/*     */ package notification;
/*     */ import bean.ClassEtat;
/*     */ import bean.ClassMAPTable;
/*     */ import historique.MapUtilisateur;
/*     */ import java.awt.AWTException;
/*     */ import java.awt.Image;
/*     */ import java.awt.SystemTray;
/*     */ import java.awt.Toolkit;
/*     */ import java.awt.TrayIcon;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import user.UserEJB;
/*     */ import utilitaire.UtilDB;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class Notification extends ClassEtat {
/*     */   private String id;
/*     */   private String message;
/*     */   private String receiverlib;
/*     */   private String etatlib;
/*     */   
/*     */   public String getEcartdate() {
/*  23 */     return this.ecartdate;
/*     */   }
/*     */   private int receiver; private Date daty; private String heure; private String ecartdate;
/*     */   public void setEcartdate(String ecartdate) {
/*  27 */     this.ecartdate = ecartdate;
/*     */   }
/*     */   
/*     */   public Notification() {
/*  31 */     setNomTable("notification2");
/*     */   }
/*     */   
/*     */   public String getEtatlib() {
/*  35 */     return this.etatlib;
/*     */   }
/*     */   
/*     */   public void setEtatlib(String etatlib) {
/*  39 */     this.etatlib = etatlib;
/*     */   }
/*     */   
/*     */   public String getReceiverlib() {
/*  43 */     return this.receiverlib;
/*     */   }
/*     */   
/*     */   public void setReceiverlib(String receiverlib) {
/*  47 */     this.receiverlib = receiverlib;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/*  52 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  56 */     this.id = id;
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
/*     */   public String getHeure() {
/*  68 */     return this.heure;
/*     */   }
/*     */   
/*     */   public void setHeure(String heure) {
/*  72 */     this.heure = heure;
/*     */   }
/*     */   
/*     */   public int getReceiver() {
/*  76 */     return this.receiver;
/*     */   }
/*     */   
/*     */   public void setReceiver(int receiver) {
/*  80 */     this.receiver = receiver;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/*  84 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/*  88 */     this.daty = daty;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  94 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  99 */     return "id";
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 103 */     preparePk("NT", "getseq_notification");
/* 104 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public void vu(UserEJB u, Connection c) throws Exception {
/* 108 */     boolean canClose = false;
/*     */     try {
/* 110 */       if (c == null) {
/* 111 */         c = (new UtilDB()).GetConn();
/* 112 */         c.setAutoCommit(false);
/* 113 */         canClose = true;
/*     */       } 
/* 115 */       u.validerObject((ClassMAPTable)this);
/* 116 */     } catch (Exception e) {
/* 117 */       if (c != null && canClose) c.rollback(); 
/* 118 */       throw e;
/*     */     } finally {
/* 120 */       if (c != null && canClose) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void vu(UserEJB u, Connection c, Notification[] notifs) throws Exception {
/* 125 */     boolean canClose = false;
/*     */     try {
/* 127 */       if (c == null) {
/* 128 */         c = (new UtilDB()).GetConn();
/* 129 */         canClose = true;
/*     */       } 
/* 131 */       for (Notification notif : notifs) {
/* 132 */         notif.vu(u, c);
/*     */       }
/* 134 */     } catch (Exception ex) {
/* 135 */       if (c != null) {
/* 136 */         c.rollback();
/*     */       }
/* 138 */       throw ex;
/*     */     } finally {
/* 140 */       if (c != null && canClose) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void creerNotification(String u, Connection c) throws Exception {
/* 145 */     boolean canClose = false;
/*     */     try {
/* 147 */       if (c == null) {
/* 148 */         c = (new UtilDB()).GetConn();
/* 149 */         canClose = true;
/*     */       } 
/* 151 */       setDaty(Utilitaire.dateDuJourSql());
/* 152 */       setHeure(Utilitaire.heureCouranteHMS());
/* 153 */       createObject(u, c);
/* 154 */     } catch (Exception ex) {
/* 155 */       if (c != null) {
/* 156 */         c.rollback();
/*     */       }
/* 158 */       throw ex;
/*     */     } finally {
/* 160 */       if (c != null && canClose) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void creerNotificationMultiple(String u, MapUtilisateur[] receiver, Connection c) throws Exception {
/* 165 */     boolean canClose = false;
/*     */     try {
/* 167 */       if (c == null) {
/* 168 */         c = (new UtilDB()).GetConn();
/* 169 */         canClose = true;
/*     */       } 
/* 171 */       for (MapUtilisateur r : receiver) {
/* 172 */         Notification n = new Notification();
/* 173 */         n.setReceiver(r.getRefuser());
/* 174 */         n.setMessage(getMessage());
/* 175 */         n.creerNotification(u, c);
/*     */       } 
/* 177 */     } catch (Exception e) {
/* 178 */       e.printStackTrace();
/* 179 */       if (c != null) {
/* 180 */         c.rollback();
/*     */       }
/* 182 */       throw e;
/*     */     } finally {
/* 184 */       if (c != null && canClose) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void notifSys(String message) throws AWTException {
/* 190 */     SystemTray tray = SystemTray.getSystemTray();
/* 191 */     Image image = Toolkit.getDefaultToolkit().createImage("icon.png");
/* 192 */     TrayIcon trayIcon = new TrayIcon(image, "Tray Demo");
/* 193 */     trayIcon.setImageAutoSize(true);
/* 194 */     trayIcon.setToolTip("System tray icon demo");
/* 195 */     tray.add(trayIcon);
/* 196 */     trayIcon.displayMessage(" ", message, TrayIcon.MessageType.INFO);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 201 */     return "Notification [ message=" + this.message + ", receiver=" + this.receiver + "]";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\notification\Notification.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */