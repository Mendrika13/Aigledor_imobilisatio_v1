/*    */ package chatbot;
/*    */ 
/*    */ import java.lang.reflect.Field;
/*    */ 
/*    */ public class UtilChatbot {
/*    */   public static Field getDeclaredFieldIgnoreCase(Class<?> clazz, String fieldName) {
/*  7 */     while (clazz != null) {
/*  8 */       for (Field field : clazz.getDeclaredFields()) {
/*  9 */         if (field.getName().equalsIgnoreCase(fieldName)) {
/* 10 */           field.setAccessible(true);
/* 11 */           return field;
/*    */         } 
/*    */       } 
/* 14 */       clazz = clazz.getSuperclass();
/*    */     } 
/* 16 */     return null;
/*    */   }
/*    */   public static int estimateTokens(String text) {
/* 19 */     if (text == null) return 0; 
/* 20 */     return (int)Math.ceil(text.length() / 4.0D);
/*    */   }
/*    */   public static String escapeQuotes(String input) {
/* 23 */     if (input == null) return null; 
/* 24 */     return input.replace("\"", "\\\"");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\UtilChatbot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */