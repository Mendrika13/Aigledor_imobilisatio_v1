/*    */ package utilitaire;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.FileNotFoundException;
/*    */ import java.io.FileReader;
/*    */ import java.io.IOException;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ public class MultiLangue {
/*    */   public static Map<String, String> fileToHash(FileReader fileReader) {
/* 11 */     Map<String, String> result = new HashMap<>();
/*    */     
/* 13 */     try (BufferedReader br = new BufferedReader(fileReader)) {
/*    */       String ligne;
/* 15 */       while ((ligne = br.readLine()) != null) {
/*    */         
/* 17 */         String[] paires = ligne.split(";;");
/* 18 */         for (String paire : paires) {
/*    */           
/* 20 */           String[] kv = paire.split("::", 2);
/* 21 */           if (kv.length == 2) {
/* 22 */             result.put(kv[0].trim(), kv[1].trim());
/*    */           }
/*    */         } 
/*    */       } 
/* 26 */     } catch (FileNotFoundException e) {
/* 27 */       throw new RuntimeException(e);
/* 28 */     } catch (IOException e) {
/* 29 */       throw new RuntimeException(e);
/*    */     } 
/* 31 */     return result;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\MultiLangue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */