/*    */ package chatbot;
/*    */ import java.util.Properties;
/*    */ import javax.mail.internet.MimeBodyPart;
/*    */ import javax.mail.internet.MimeMessage;
/*    */ import javax.mail.internet.MimeMultipart;
/*    */ 
/*    */ public class ReportMailer {
/*    */   public static void sendReportEmail(final String from, final String password, String to, String iaResp, String chartConfig) throws Exception {
/*  9 */     String host = "smtp.gmail.com";
/*    */     
/* 11 */     Properties props = new Properties();
/* 12 */     props.put("mail.smtp.auth", "true");
/* 13 */     props.put("mail.smtp.starttls.enable", "true");
/* 14 */     props.put("mail.smtp.host", host);
/* 15 */     props.put("mail.smtp.port", "587");
/*    */     
/* 17 */     Session session = Session.getInstance(props, new Authenticator() {
/*    */           protected PasswordAuthentication getPasswordAuthentication() {
/* 19 */             return new PasswordAuthentication(from, password);
/*    */           }
/*    */         });
/*    */ 
/*    */     
/* 24 */     String chartUrl = "https://quickchart.io/chart?c=" + URLEncoder.encode(chartConfig, "UTF-8");
/*    */ 
/*    */     
/* 27 */     String htmlContent = "<p>" + iaResp + "</p><p><b>Chart:</b></p><img src='" + chartUrl + "' alt='Chart'/>";
/*    */ 
/*    */ 
/*    */     
/* 31 */     MimeMessage mimeMessage = new MimeMessage(session);
/* 32 */     mimeMessage.setFrom((Address)new InternetAddress(from));
/* 33 */     mimeMessage.setRecipients(Message.RecipientType.TO, (Address[])InternetAddress.parse(to));
/* 34 */     mimeMessage.setSubject("Async Reports");
/*    */     
/* 36 */     MimeBodyPart htmlPart = new MimeBodyPart();
/* 37 */     htmlPart.setContent(htmlContent, "text/html; charset=utf-8");
/*    */     
/* 39 */     MimeMultipart mimeMultipart = new MimeMultipart();
/* 40 */     mimeMultipart.addBodyPart((BodyPart)htmlPart);
/*    */     
/* 42 */     mimeMessage.setContent((Multipart)mimeMultipart);
/*    */     
/* 44 */     Transport.send((Message)mimeMessage);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\ReportMailer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */