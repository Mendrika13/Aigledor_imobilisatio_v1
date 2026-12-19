/*    */ package chatbot;
/*    */ 
/*    */ import java.io.BufferedReader;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Collectors;
/*    */ 
/*    */ public class PromptLoader {
/* 12 */   private static final Map<String, String> cache = new HashMap<>();
/*    */   
/*    */   public static String load(String name) {
/* 15 */     if (cache.containsKey(name)) {
/* 16 */       return cache.get(name);
/*    */     }
/*    */     try {
/* 19 */       String content, resourcePath = "/src/resources/prompts/" + name + ".txt";
/* 20 */       InputStream in = PromptLoader.class.getResourceAsStream(resourcePath);
/* 21 */       if (in == null) {
/* 22 */         throw new RuntimeException("Prompt file not found in classpath: " + resourcePath);
/*    */       }
/*    */ 
/*    */       
/* 26 */       try (BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
/* 27 */         content = reader.lines().collect(Collectors.joining("\n"));
/*    */       } 
/*    */       
/* 30 */       cache.put(name, content);
/* 31 */       return content;
/* 32 */     } catch (IOException e) {
/* 33 */       throw new RuntimeException("Prompt file not found: " + name, e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static String format(String name, Map<String, String> params) {
/* 38 */     String template = load(name);
/* 39 */     if (params != null) {
/* 40 */       for (Map.Entry<String, String> entry : params.entrySet()) {
/* 41 */         template = template.replace("{" + (String)entry.getKey() + "}", entry.getValue());
/*    */       }
/*    */     }
/* 44 */     return template;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\PromptLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */