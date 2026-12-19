/*     */ package chatbot;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonParser;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import org.json.JSONObject;
/*     */ 
/*     */ public class ChatBot {
/*     */   private String value;
/*     */   
/*     */   public ChatBot(String value, String url) {
/*  20 */     setValue(value);
/*  21 */     setUrl(url);
/*     */   }
/*     */   private String url;
/*     */   public String getValue() {
/*  25 */     return this.value;
/*     */   }
/*     */   
/*     */   public void setValue(String value) {
/*  29 */     this.value = value;
/*     */   }
/*     */   
/*     */   public String getUrl() {
/*  33 */     return this.url;
/*     */   }
/*     */   
/*     */   public void setUrl(String url) {
/*  37 */     this.url = url;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String extractRelevantResponseChatGPT(String jsonResponse) {
/*  44 */     int index = jsonResponse.indexOf("\"content\":");
/*  45 */     if (index != -1) {
/*  46 */       int start = jsonResponse.indexOf("\"", index + 10) + 1;
/*  47 */       int end = jsonResponse.indexOf("\"", start);
/*  48 */       return jsonResponse.substring(start, end);
/*     */     } 
/*  50 */     return jsonResponse;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String removeAllDoubleQuotes(String json) {
/*  55 */     return json.replace("\"", "");
/*     */   }
/*     */   public static void triggerSessionEndpoint(String apiUrl) throws IOException {
/*  58 */     String urlStr = apiUrl + "/apps/asyncAgent/users/u_123/sessions/s_123";
/*  59 */     URL url = new URL(urlStr);
/*  60 */     HttpURLConnection conn = (HttpURLConnection)url.openConnection();
/*     */     
/*  62 */     conn.setRequestMethod("POST");
/*  63 */     conn.setRequestProperty("Content-Type", "application/json");
/*  64 */     conn.setDoOutput(false);
/*     */     
/*  66 */     int responseCode = conn.getResponseCode();
/*  67 */     System.out.println("POST request sent. Response code: " + responseCode);
/*     */     
/*  69 */     conn.disconnect();
/*     */   } public static void sendMessage(String apiUrl, String message, String phone) throws IOException, JSONException {
/*     */     BufferedReader br;
/*  72 */     URL url = new URL(apiUrl);
/*  73 */     System.out.println("eto 1 " + apiUrl);
/*  74 */     HttpURLConnection conn = (HttpURLConnection)url.openConnection();
/*  75 */     System.out.println("eto 2 " + apiUrl);
/*  76 */     conn.setRequestMethod("POST");
/*  77 */     conn.setRequestProperty("Content-Type", "application/json");
/*  78 */     conn.setDoOutput(true);
/*     */     
/*  80 */     JSONObject json = new JSONObject();
/*  81 */     json.put("message", message);
/*  82 */     json.put("phone", phone);
/*     */     
/*  84 */     String jsonBody = json.toString();
/*     */     
/*  86 */     System.out.println("eto 3 " + apiUrl);
/*     */     
/*  88 */     try (OutputStream os = conn.getOutputStream()) {
/*  89 */       byte[] input = jsonBody.getBytes("utf-8");
/*  90 */       os.write(input, 0, input.length);
/*     */     } 
/*     */     
/*  93 */     System.out.println("eto 4 " + apiUrl);
/*  94 */     int responseCode = conn.getResponseCode();
/*  95 */     System.out.println("POST request sent. Response code: " + responseCode);
/*     */ 
/*     */     
/*  98 */     if (responseCode >= 200 && responseCode < 300) {
/*  99 */       br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
/*     */     } else {
/* 101 */       br = new BufferedReader(new InputStreamReader(conn.getErrorStream(), "utf-8"));
/*     */     } 
/*     */     
/* 104 */     StringBuilder response = new StringBuilder();
/*     */     String responseLine;
/* 106 */     while ((responseLine = br.readLine()) != null) {
/* 107 */       response.append(responseLine.trim());
/*     */     }
/*     */     
/* 110 */     System.out.println("Response: " + response.toString());
/*     */     
/* 112 */     conn.disconnect();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String sendMessageWithFile(String prompt, File file, String apiUrl) throws Exception {
/* 117 */     String base64Data = encodeFileToBase64(file);
/*     */ 
/*     */     
/* 120 */     String requestBody = String.format("{\n  \"app_name\": \"asyncAgent\",\n  \"user_id\": \"u_123\",\n  \"session_id\": \"s_123\",\n  \"new_message\": {\n    \"role\": \"user\",\n    \"parts\": [\n      {\"text\": \"%s\"},\n      {\n        \"inline_data\": {\n          \"mime_type\": \"image/png\",\n          \"data\": \"%s\"\n        }\n      }\n    ]\n  }\n}", new Object[] {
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
/* 136 */           escapeJson(prompt), base64Data
/*     */         });
/*     */     
/* 139 */     URL url = new URL(apiUrl);
/* 140 */     HttpURLConnection connection = (HttpURLConnection)url.openConnection();
/*     */ 
/*     */     
/* 143 */     connection.setRequestMethod("POST");
/* 144 */     connection.setRequestProperty("Content-Type", "application/json");
/* 145 */     connection.setDoOutput(true);
/*     */ 
/*     */     
/* 148 */     try (OutputStream os = connection.getOutputStream()) {
/* 149 */       byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
/* 150 */       os.write(input, 0, input.length);
/*     */     } 
/*     */     
/* 153 */     int responseCode = connection.getResponseCode();
/* 154 */     System.out.println("Response Code: " + responseCode);
/*     */ 
/*     */     
/* 157 */     try (BufferedReader br = new BufferedReader(new InputStreamReader((responseCode >= 200 && responseCode < 300) ? connection
/*     */ 
/*     */             
/* 160 */             .getInputStream() : connection
/* 161 */             .getErrorStream(), StandardCharsets.UTF_8))) {
/*     */ 
/*     */       
/* 164 */       StringBuilder response = new StringBuilder();
/*     */       String responseLine;
/* 166 */       while ((responseLine = br.readLine()) != null) {
/* 167 */         response.append(responseLine.trim());
/*     */       }
/*     */ 
/*     */       
/* 171 */       String jsonResponse = response.toString();
/* 172 */       System.out.println("Raw Response: " + jsonResponse);
/*     */       
/* 174 */       return jsonResponse;
/*     */     } finally {
/* 176 */       connection.disconnect();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String encodeFileToBase64(File file) throws IOException {
/* 181 */     ByteArrayOutputStream buffer = new ByteArrayOutputStream();
/* 182 */     try (InputStream is = new FileInputStream(file)) {
/* 183 */       byte[] data = new byte[8192];
/*     */       int nRead;
/* 185 */       while ((nRead = is.read(data, 0, data.length)) != -1) {
/* 186 */         buffer.write(data, 0, nRead);
/*     */       }
/*     */     } 
/* 189 */     byte[] fileBytes = buffer.toByteArray();
/* 190 */     return Base64.getEncoder().encodeToString(fileBytes);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String escapeJson(String text) {
/* 195 */     return text.replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
/*     */   }
/*     */   
/*     */   public static String callGenerativeAI(String prompt, String apiUrl, String apiKey) throws Exception {
/* 199 */     URL url = new URL(apiUrl);
/* 200 */     HttpURLConnection connection = (HttpURLConnection)url.openConnection();
/*     */ 
/*     */     
/* 203 */     connection.setRequestMethod("POST");
/* 204 */     connection.setRequestProperty("Content-Type", "application/json");
/* 205 */     connection.setRequestProperty("X-goog-api-key", apiKey);
/* 206 */     connection.setDoOutput(true);
/*     */ 
/*     */     
/* 209 */     String requestBody = String.format("{\n  \"contents\": [{\n    \"parts\":[{\"text\": \"%s\" }]\n  }]\n}", new Object[] { prompt });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     System.out.println("ay " + requestBody);
/* 216 */     try (OutputStream os = connection.getOutputStream()) {
/* 217 */       byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
/* 218 */       os.write(input, 0, input.length);
/*     */       
/* 220 */       int responseCode = connection.getResponseCode();
/* 221 */       System.out.println("Response Code: " + responseCode);
/*     */       
/* 223 */       if (responseCode == 200) {
/* 224 */         try (BufferedReader br = new BufferedReader(new InputStreamReader(connection
/* 225 */                 .getInputStream(), StandardCharsets.UTF_8))) {
/* 226 */           StringBuilder response = new StringBuilder();
/*     */           String responseLine;
/* 228 */           while ((responseLine = bufferedReader.readLine()) != null) {
/* 229 */             response.append(responseLine.trim());
/*     */           }
/*     */ 
/*     */           
/* 233 */           String jsonResponse = response.toString();
/*     */ 
/*     */           
/* 236 */           return extractRelevantResponse(jsonResponse);
/*     */         } 
/*     */       }
/*     */       
/* 240 */       System.out.println("Error: " + connection.getResponseMessage());
/* 241 */       try (BufferedReader br = new BufferedReader(new InputStreamReader(connection
/* 242 */               .getErrorStream(), StandardCharsets.UTF_8))) {
/*     */         String errorLine;
/* 244 */         while ((errorLine = br.readLine()) != null) {
/* 245 */           System.err.println("Error Details: " + errorLine);
/*     */         }
/*     */       }
/*     */     
/*     */     } finally {
/*     */       
/* 251 */       connection.disconnect();
/*     */     } 
/* 253 */     return null;
/*     */   }
/*     */   
/*     */   public static String callGenerativeAI(String prompt, String apiUrl) throws Exception {
/* 257 */     URL url = new URL(apiUrl);
/* 258 */     HttpURLConnection connection = (HttpURLConnection)url.openConnection();
/*     */ 
/*     */     
/* 261 */     connection.setRequestMethod("POST");
/* 262 */     connection.setRequestProperty("Content-Type", "application/json");
/* 263 */     connection.setDoOutput(true);
/*     */ 
/*     */     
/* 266 */     String requestBody = String.format("{\n  \"contents\": [{\n    \"parts\":[{\"text\": \"%s\" }]\n  }]\n}", new Object[] { prompt });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 272 */     System.out.println("ay " + requestBody);
/* 273 */     try (OutputStream os = connection.getOutputStream()) {
/* 274 */       byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
/* 275 */       os.write(input, 0, input.length);
/*     */       
/* 277 */       int responseCode = connection.getResponseCode();
/* 278 */       System.out.println("Response Code: " + responseCode);
/*     */       
/* 280 */       if (responseCode == 200) {
/* 281 */         try (BufferedReader br = new BufferedReader(new InputStreamReader(connection
/* 282 */                 .getInputStream(), StandardCharsets.UTF_8))) {
/* 283 */           StringBuilder response = new StringBuilder();
/*     */           String responseLine;
/* 285 */           while ((responseLine = bufferedReader.readLine()) != null) {
/* 286 */             response.append(responseLine.trim());
/*     */           }
/*     */ 
/*     */           
/* 290 */           String jsonResponse = response.toString();
/*     */ 
/*     */           
/* 293 */           return extractRelevantResponse(jsonResponse);
/*     */         } 
/*     */       }
/*     */       
/* 297 */       System.out.println("Error: " + connection.getResponseMessage());
/* 298 */       try (BufferedReader br = new BufferedReader(new InputStreamReader(connection
/* 299 */               .getErrorStream(), StandardCharsets.UTF_8))) {
/*     */         String errorLine;
/* 301 */         while ((errorLine = br.readLine()) != null) {
/* 302 */           System.err.println("Error Details: " + errorLine);
/*     */         }
/*     */       }
/*     */     
/*     */     } finally {
/*     */       
/* 308 */       connection.disconnect();
/*     */     } 
/* 310 */     return null;
/*     */   }
/*     */   
/*     */   public static String callGenerativeAILocal(String prompt, String apiUrl) throws Exception {
/* 314 */     String ollamaUrl = "http://localhost:11434/api/generate";
/*     */     
/*     */     try {
/* 317 */       HttpURLConnection con = (HttpURLConnection)(new URL(ollamaUrl)).openConnection();
/* 318 */       con.setRequestMethod("POST");
/* 319 */       con.setRequestProperty("Content-Type", "application/json");
/* 320 */       con.setDoOutput(true);
/*     */       
/* 322 */       String jsonInput = "{\"model\": \"phi3:3.8b\", \"prompt\": \"" + escapeJson(prompt) + "\", \"stream\": false}";
/* 323 */       try (OutputStream os = con.getOutputStream()) {
/* 324 */         os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
/*     */       } 
/*     */       
/* 327 */       int responseCode = con.getResponseCode();
/* 328 */       if (responseCode == 200) {
/* 329 */         try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8))) {
/* 330 */           StringBuilder response = new StringBuilder();
/*     */           String line;
/* 332 */           while ((line = br.readLine()) != null) {
/* 333 */             response.append(line.trim());
/*     */           }
/* 335 */           return extractRelevantResponse(response.toString());
/*     */         } 
/*     */       }
/* 338 */       System.out.println("Ollama error: " + responseCode);
/* 339 */       throw new Exception("Ollama failed");
/*     */     }
/* 341 */     catch (Exception e) {
/* 342 */       System.out.println("Fallback to Gemini: " + e.getMessage());
/*     */       
/* 344 */       URL url = new URL(apiUrl);
/* 345 */       HttpURLConnection connection = (HttpURLConnection)url.openConnection();
/* 346 */       connection.setRequestMethod("POST");
/* 347 */       connection.setRequestProperty("Content-Type", "application/json");
/* 348 */       connection.setDoOutput(true);
/*     */       
/* 350 */       String requestBody = String.format("{\"contents\": [{\"parts\": [{\"text\": \"%s\"}]}]}", new Object[] { escapeJson(prompt) });
/* 351 */       try (OutputStream os = connection.getOutputStream()) {
/* 352 */         os.write(requestBody.getBytes(StandardCharsets.UTF_8));
/*     */       } 
/*     */       
/* 355 */       int responseCode = connection.getResponseCode();
/* 356 */       if (responseCode == 200) {
/* 357 */         try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
/* 358 */           StringBuilder response = new StringBuilder();
/*     */           String line;
/* 360 */           while ((line = br.readLine()) != null) {
/* 361 */             response.append(line.trim());
/*     */           }
/* 363 */           return extractRelevantResponse(response.toString());
/*     */         } 
/*     */       }
/* 366 */       throw new Exception("Gemini error: " + responseCode);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String extractRelevantResponse(String jsonResponse) {
/*     */     try {
/* 437 */       JsonParser parser = new JsonParser();
/* 438 */       JsonObject jsonObject = parser.parse(jsonResponse).getAsJsonObject();
/* 439 */       JsonArray candidates = jsonObject.getAsJsonArray("candidates");
/*     */       
/* 441 */       if (candidates != null && candidates.size() > 0) {
/*     */         
/* 443 */         JsonObject firstCandidate = candidates.get(0).getAsJsonObject();
/* 444 */         JsonObject content = firstCandidate.getAsJsonObject("content");
/*     */ 
/*     */         
/* 447 */         JsonArray parts = content.getAsJsonArray("parts");
/* 448 */         if (parts != null && parts.size() > 0) {
/* 449 */           String text = parts.get(0).getAsJsonObject().get("text").getAsString();
/*     */ 
/*     */           
/* 452 */           String cleanedJson2 = text.replaceAll("```json", "").replaceAll("```", "").trim();
/*     */           
/* 454 */           String cleanedJson = cleanedJson2.replaceAll("dictionnaire = ", "").trim();
/*     */ 
/*     */           
/* 457 */           cleanedJson = cleanedJson.replaceAll("'(\\w+)':", "\"$1\":");
/* 458 */           cleanedJson = cleanedJson.replaceAll(": '(.*?)'", ": \"$1\"");
/*     */           
/* 460 */           return cleanedJson;
/*     */         } 
/*     */       } 
/* 463 */     } catch (Exception e) {
/* 464 */       System.err.println("Error parsing response JSON: " + e.getMessage());
/*     */     } 
/* 466 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\ChatBot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */