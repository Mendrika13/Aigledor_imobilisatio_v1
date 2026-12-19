/*     */ package reporting.mail;
/*     */ import java.util.Properties;
/*     */ import javax.mail.Address;
/*     */ import javax.mail.Authenticator;
/*     */ import javax.mail.BodyPart;
/*     */ import javax.mail.Message;
/*     */ import javax.mail.MessagingException;
/*     */ import javax.mail.PasswordAuthentication;
/*     */ import javax.mail.Session;
/*     */ import javax.mail.internet.InternetAddress;
/*     */ import javax.mail.internet.MimeBodyPart;
/*     */ import javax.mail.internet.MimeMessage;
/*     */ import javax.mail.internet.MimeMultipart;
/*     */ 
/*     */ public class Mail {
/*     */   String sender;
/*     */   String password;
/*     */   String to;
/*     */   
/*     */   public void setSender(String from) throws Exception {
/*  21 */     if (from == null || from.isEmpty() == true) throw new Exception("Sender obligatoire"); 
/*  22 */     this.sender = from;
/*     */   } String[] cc; String subject; String message; String[] files;
/*     */   public String getSender() {
/*  25 */     return this.sender;
/*     */   }
/*     */   
/*     */   public void setPassword(String password) throws Exception {
/*  29 */     if (password == null || password.isEmpty() == true) throw new Exception("Mot de passe obligatoire"); 
/*  30 */     this.password = password;
/*     */   }
/*     */   public String getPassword() {
/*  33 */     return this.password;
/*     */   }
/*     */   
/*     */   public void setTo(String to) throws Exception {
/*  37 */     if (to == null || to.isEmpty() == true) throw new Exception("Destinataire obligatoire"); 
/*  38 */     this.to = to;
/*     */   }
/*     */   public String getTo() {
/*  41 */     return this.to;
/*     */   }
/*     */   
/*     */   public void setCc(String[] cc) throws Exception {
/*  45 */     this.cc = cc;
/*     */   }
/*     */   public String[] getCc() {
/*  48 */     return this.cc;
/*     */   }
/*     */   
/*     */   public void setSubject(String subject) {
/*  52 */     this.subject = subject;
/*     */   }
/*     */   public String getSubject() {
/*  55 */     return this.subject;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/*  59 */     this.message = message;
/*     */   }
/*     */   public String getMessage() {
/*  62 */     return this.message;
/*     */   }
/*     */   
/*     */   public String[] getFiles() {
/*  66 */     return this.files;
/*     */   }
/*     */   
/*     */   public void setFiles(String[] files) {
/*  70 */     this.files = files;
/*     */   }
/*     */ 
/*     */   
/*     */   public Mail() {}
/*     */   
/*     */   public Mail(String sender, String password, String subject, String message) throws Exception {
/*  77 */     setSender(sender);
/*  78 */     setPassword(password);
/*  79 */     setSubject(subject);
/*  80 */     setMessage(message);
/*     */   }
/*     */   
/*     */   public Mail(String sender, String password, String to, String[] cc, String subject, String message) throws Exception {
/*  84 */     setSender(sender);
/*  85 */     setPassword(password);
/*  86 */     setTo(to);
/*  87 */     setCc(cc);
/*  88 */     setSubject(subject);
/*  89 */     setMessage(message);
/*     */   }
/*     */   
/*     */   public Mail(String sender, String password, String to, String subject, String message) throws Exception {
/*  93 */     setSender(sender);
/*  94 */     setPassword(password);
/*  95 */     setTo(to);
/*  96 */     setSubject(subject);
/*  97 */     setMessage(message);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cleanMessage(String message) {
/* 104 */     String htmlContent = message.replace("Ã©", "&eacute;").replace("Ã¨", "&egrave;").replace("Ã ", "&agrave;").replace("Â°", "&ordm;");
/* 105 */     return htmlContent;
/*     */   }
/*     */   
/*     */   public void send() throws Exception {
/* 109 */     Properties props = new Properties();
/* 110 */     props.put("mail.smtp.host", "smtp.googlemail.com");
/* 111 */     props.put("mail.smtp.socketFactory.port", "465");
/* 112 */     props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
/* 113 */     props.put("mail.smtp.auth", "true");
/* 114 */     props.put("mail.smtp.port", "465");
/* 115 */     props.put("mail.smtp.ssl.enable", "true");
/* 116 */     props.put("mail.smtp.ssl.protocols", "TLSv1.2");
/*     */     
/* 118 */     final String from = getSender();
/* 119 */     final String mdp = getPassword();
/*     */     
/* 121 */     Session session = Session.getInstance(props, new Authenticator()
/*     */         {
/*     */           protected PasswordAuthentication getPasswordAuthentication() {
/* 124 */             return new PasswordAuthentication(from, mdp);
/*     */           }
/*     */         });
/*     */     
/*     */     try {
/* 129 */       MimeMessage message = new MimeMessage(session);
/* 130 */       message.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(getTo()));
/*     */       
/* 132 */       if (getCc() != null) {
/* 133 */         InternetAddress[] tabCC = new InternetAddress[(getCc()).length];
/* 134 */         for (int i = 0; i < tabCC.length; i++) {
/* 135 */           tabCC[i] = new InternetAddress(getCc()[i]);
/*     */         }
/* 137 */         message.addRecipients(Message.RecipientType.CC, (Address[])tabCC);
/*     */       } 
/*     */       
/* 140 */       message.setSubject(getSubject());
/*     */       
/* 142 */       MimeMultipart mimeMultipart = new MimeMultipart();
/*     */       
/* 144 */       MimeBodyPart messageBodyPart = new MimeBodyPart();
/* 145 */       setMessage(cleanMessage(getMessage()));
/* 146 */       messageBodyPart.setContent(getMessage(), "text/html; charset=UTF-8");
/* 147 */       mimeMultipart.addBodyPart((BodyPart)messageBodyPart);
/*     */       
/* 149 */       if (getFiles() != null && (getFiles()).length != 0) {
/* 150 */         for (int i = 0; i < (getFiles()).length; i++) {
/* 151 */           MimeBodyPart attachPart = new MimeBodyPart();
/* 152 */           attachPart.attachFile(new File(getFiles()[i]));
/* 153 */           mimeMultipart.addBodyPart((BodyPart)attachPart);
/*     */         } 
/*     */       }
/*     */       
/* 157 */       message.setContent((Multipart)mimeMultipart);
/*     */       
/* 159 */       Transport.send((Message)message);
/* 160 */     } catch (MessagingException e) {
/* 161 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\Mail.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */