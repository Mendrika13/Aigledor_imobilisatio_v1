/*     */ package utilitaire;
/*     */ 
/*     */ import java.util.Properties;
/*     */ import javax.activation.DataHandler;
/*     */ import javax.activation.DataSource;
/*     */ import javax.activation.FileDataSource;
/*     */ import javax.mail.Address;
/*     */ import javax.mail.Authenticator;
/*     */ import javax.mail.BodyPart;
/*     */ import javax.mail.Message;
/*     */ import javax.mail.Multipart;
/*     */ import javax.mail.PasswordAuthentication;
/*     */ import javax.mail.Session;
/*     */ import javax.mail.Transport;
/*     */ import javax.mail.internet.InternetAddress;
/*     */ import javax.mail.internet.MimeBodyPart;
/*     */ import javax.mail.internet.MimeMessage;
/*     */ import javax.mail.internet.MimeMultipart;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnvoiMailService
/*     */ {
/*     */   public static void envoiMail(String destinataire, String envoyeur, String objetMail, String textMail, String utilisateur, String mdp) throws Exception {
/*     */     try {
/*  43 */       String smtpHost = "192.168.1.104";
/*  44 */       String from = envoyeur;
/*  45 */       String to = destinataire;
/*  46 */       String username = utilisateur;
/*  47 */       String password = mdp;
/*     */       
/*  49 */       Properties props = new Properties();
/*  50 */       props.put("mail.smtp.host", smtpHost);
/*  51 */       props.put("mail.smtp.auth", "true");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  57 */       Session session = Session.getDefaultInstance(props);
/*  58 */       session.setDebug(true);
/*     */       
/*  60 */       MimeMessage message = new MimeMessage(session);
/*  61 */       message.setFrom((Address)new InternetAddress(from));
/*  62 */       message.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*  63 */       message.setSubject(objetMail);
/*  64 */       message.setText(textMail);
/*     */       
/*  66 */       Transport tr = session.getTransport("smtp");
/*  67 */       tr.connect(smtpHost, 25, username, password);
/*  68 */       message.saveChanges();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  73 */       tr.sendMessage((Message)message, message.getAllRecipients());
/*  74 */       tr.close();
/*  75 */     } catch (Exception ex) {
/*  76 */       ex.printStackTrace();
/*  77 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void envoiMailAvecPieceJointe(String destinataire, String envoyeur, String objetMail, String textMail, String[] pieces, String cheminServeur, String utilisateur, String mdp) throws Exception {
/*     */     try {
/* 102 */       String smtpHost = "192.168.1.104";
/* 103 */       String from = envoyeur;
/* 104 */       String to = destinataire;
/* 105 */       final String username = utilisateur;
/* 106 */       final String password = mdp;
/*     */       
/* 108 */       Properties props = new Properties();
/* 109 */       props.put("mail.smtp.host", smtpHost);
/* 110 */       props.put("mail.smtp.auth", "true");
/*     */       
/* 112 */       Session session = Session.getInstance(props, new Authenticator()
/*     */           {
/*     */             protected PasswordAuthentication getPasswordAuthentication()
/*     */             {
/* 116 */               return new PasswordAuthentication(username, password);
/*     */             }
/*     */           });
/* 119 */       session.setDebug(true);
/*     */       
/* 121 */       MimeMessage message = new MimeMessage(session);
/* 122 */       message.setFrom((Address)new InternetAddress(from));
/* 123 */       message.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*     */ 
/*     */       
/* 126 */       MimeMultipart mimeMultipart = new MimeMultipart();
/* 127 */       MimeBodyPart mimeBodyPart = new MimeBodyPart();
/* 128 */       mimeBodyPart.setText(textMail);
/*     */       
/* 130 */       mimeMultipart.addBodyPart((BodyPart)mimeBodyPart);
/*     */ 
/*     */       
/* 133 */       if (pieces != null && pieces.length > 0) {
/* 134 */         for (int i = 0; i < pieces.length; i++) {
/* 135 */           mimeBodyPart = new MimeBodyPart();
/* 136 */           DataSource source = new FileDataSource(cheminServeur + "/" + pieces[i]);
/* 137 */           mimeBodyPart.setDataHandler(new DataHandler(source));
/* 138 */           mimeBodyPart.setFileName(pieces[i].replaceAll(".*/", ""));
/* 139 */           mimeMultipart.addBodyPart((BodyPart)mimeBodyPart);
/*     */         } 
/*     */       }
/*     */       
/* 143 */       message.setSubject(objetMail);
/* 144 */       message.setContent((Multipart)mimeMultipart);
/* 145 */       Transport.send((Message)message);
/* 146 */       message.saveChanges();
/* 147 */     } catch (Exception ex) {
/* 148 */       ex.printStackTrace();
/* 149 */       throw ex;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\EnvoiMailService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */