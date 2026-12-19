/*    */ package chatbot.utils;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.FileWriter;
/*    */ import java.util.AbstractMap;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ public class CodeExtractor
/*    */ {
/*    */   public static void extractAndDeploy(String ant, String buildFile, String projectDir, String aiResp, String javaPath, String jspPath) throws Exception {
/* 16 */     Map.Entry<String, String> javaFile = extractJava(aiResp);
/* 17 */     if (javaFile != null) {
/* 18 */       saveFile(javaPath, javaFile.getKey(), javaFile.getValue());
/*    */     }
/*    */     
/* 21 */     List<Map.Entry<String, String>> jspFiles = extractJsps(aiResp, "aiGenerated_" + Utilitaire.getCurrentHeure() + "_" + Utilitaire.dateDuJour());
/* 22 */     for (Map.Entry<String, String> jspFile : jspFiles) {
/* 23 */       saveFile(jspPath, jspFile.getKey(), jspFile.getValue());
/*    */     }
/* 25 */     AntRunner antRunner = new AntRunner(ant);
/* 26 */     antRunner.runAnt(projectDir, null, buildFile);
/*    */   }
/*    */   
/*    */   public static void saveFile(String basePath, String fileName, String content) throws Exception {
/* 30 */     File file = new File(basePath, fileName);
/* 31 */     file.getParentFile().mkdirs();
/* 32 */     try (FileWriter writer = new FileWriter(file)) {
/* 33 */       writer.write(content);
/*    */     } 
/* 35 */     System.out.println("Saved: " + file.getAbsolutePath());
/*    */   }
/*    */   public static Map.Entry<String, String> extractJava(String aiResp) {
/* 38 */     String javaCode = null;
/*    */     
/* 40 */     Matcher javaBlock = Pattern.compile("java\\s+([\\s\\S]*?)(?=\\n(?:jsp|sql)\\b|\\Z)", 32).matcher(aiResp);
/*    */     
/* 42 */     if (javaBlock.find()) {
/* 43 */       javaCode = javaBlock.group(1).trim();
/*    */     }
/*    */     
/* 46 */     if (javaCode == null) return null;
/*    */ 
/*    */     
/* 49 */     String className = "Unknown";
/* 50 */     Matcher m = Pattern.compile("public\\s+class\\s+(\\w+)").matcher(javaCode);
/* 51 */     if (m.find()) {
/* 52 */       className = m.group(1);
/*    */     }
/*    */     
/* 55 */     return new AbstractMap.SimpleEntry<>(className + ".java", javaCode);
/*    */   }
/*    */   public static List<Map.Entry<String, String>> extractJsps(String aiResp, String fallbackBaseName) {
/* 58 */     List<Map.Entry<String, String>> jspFiles = new ArrayList<>();
/*    */     
/* 60 */     Matcher jspBlock = Pattern.compile("jsp\\s+([\\s\\S]*?)(?=\\n(?:java|sql)\\b|\\Z)", 32).matcher(aiResp);
/*    */     
/* 62 */     int counter = 1;
/* 63 */     while (jspBlock.find()) {
/* 64 */       String jspFileName, jspCode = jspBlock.group(1).trim();
/*    */ 
/*    */ 
/*    */       
/* 68 */       Matcher docMatch = Pattern.compile("Document\\s*:\\s*(\\S+)").matcher(jspCode);
/* 69 */       if (docMatch.find()) {
/* 70 */         jspFileName = docMatch.group(1);
/*    */       } else {
/* 72 */         jspFileName = fallbackBaseName.toLowerCase() + "-page" + counter + ".jsp";
/*    */       } 
/*    */       
/* 75 */       jspFiles.add(new AbstractMap.SimpleEntry<>(jspFileName, jspCode));
/* 76 */       counter++;
/*    */     } 
/* 78 */     return jspFiles;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbo\\utils\CodeExtractor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */