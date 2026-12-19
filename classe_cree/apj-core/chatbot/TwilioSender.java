/*    */ package chatbot;
/*    */ 
/*    */ import java.io.OutputStream;
/*    */ import java.net.HttpURLConnection;
/*    */ import java.net.URL;
/*    */ import java.net.URLEncoder;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.Base64;
/*    */ 
/*    */ public class TwilioSender
/*    */ {
/*    */   public static void sendSms(String ACCOUNT_SID, String AUTH_TOKEN, String to, String body) throws Exception {
/* 13 */     String urlStr = "https://api.twilio.com/2010-04-01/Accounts/" + ACCOUNT_SID + "/Messages.json";
/* 14 */     URL url = new URL(urlStr);
/*    */ 
/*    */     
/* 17 */     String authStr = ACCOUNT_SID + ":" + AUTH_TOKEN;
/* 18 */     String base64Auth = Base64.getEncoder().encodeToString(authStr.getBytes(StandardCharsets.UTF_8));
/*    */ 
/*    */     
/* 21 */     HttpURLConnection conn = (HttpURLConnection)url.openConnection();
/* 22 */     conn.setDoOutput(true);
/* 23 */     conn.setRequestMethod("POST");
/* 24 */     conn.setRequestProperty("Authorization", "Basic " + base64Auth);
/* 25 */     conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 30 */     String data = "To=" + URLEncoder.encode("whatsapp:+261340530020", "UTF-8") + "&From=" + URLEncoder.encode("whatsapp:+14155238886", "UTF-8") + "&Body=" + URLEncoder.encode(body, "UTF-8");
/*    */ 
/*    */     
/* 33 */     try (OutputStream os = conn.getOutputStream()) {
/* 34 */       os.write(data.getBytes(StandardCharsets.UTF_8));
/*    */     } 
/*    */ 
/*    */     
/* 38 */     int responseCode = conn.getResponseCode();
/* 39 */     System.out.println("Twilio API Response Code: " + responseCode);
/* 40 */     if (responseCode >= 200 && responseCode < 300) {
/* 41 */       System.out.println("Message sent successfully!");
/*    */     } else {
/* 43 */       System.out.println("Error response from Twilio API.");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\TwilioSender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */