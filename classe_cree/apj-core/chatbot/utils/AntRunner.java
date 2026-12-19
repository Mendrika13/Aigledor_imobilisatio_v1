/*    */ package chatbot.utils;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStreamReader;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ 
/*    */ public class AntRunner {
/* 10 */   private static final Logger logger = Logger.getLogger(AntRunner.class.getName());
/*    */   private final String antExecutable;
/*    */   
/*    */   public AntRunner(String antExecutable) {
/* 14 */     this.antExecutable = antExecutable;
/*    */   }
/*    */   
/*    */   public int runAnt(String projectDir, String target, String buildFile) {
/* 18 */     int exitCode = -1;
/*    */     
/*    */     try {
/*    */       ProcessBuilder pb;
/* 22 */       if (buildFile != null && !buildFile.isEmpty()) {
/* 23 */         if (target != null && !target.isEmpty()) {
/* 24 */           pb = new ProcessBuilder(new String[] { this.antExecutable, "-f", buildFile, target });
/*    */         } else {
/* 26 */           pb = new ProcessBuilder(new String[] { this.antExecutable, "-f", buildFile });
/*    */         }
/*    */       
/* 29 */       } else if (target != null && !target.isEmpty()) {
/* 30 */         pb = new ProcessBuilder(new String[] { this.antExecutable, target });
/*    */       } else {
/* 32 */         pb = new ProcessBuilder(new String[] { this.antExecutable });
/*    */       } 
/*    */ 
/*    */       
/* 36 */       pb.directory(new File(projectDir));
/* 37 */       pb.redirectErrorStream(true);
/*    */       
/* 39 */       logger.info("Running: " + String.join(" ", (Iterable)pb.command()) + " in " + projectDir);
/*    */       
/* 41 */       Process process = pb.start();
/*    */       
/* 43 */       try (BufferedReader reader = new BufferedReader(new InputStreamReader(process
/* 44 */               .getInputStream()))) {
/*    */         String line;
/* 46 */         while ((line = reader.readLine()) != null) {
/* 47 */           logger.fine("[ANT] " + line);
/*    */         }
/*    */       } 
/*    */       
/* 51 */       exitCode = process.waitFor();
/* 52 */       logger.info("Ant finished with exit code: " + exitCode);
/*    */     }
/* 54 */     catch (IOException e) {
/* 55 */       logger.log(Level.SEVERE, "Ant execution failed", e);
/* 56 */     } catch (InterruptedException e) {
/* 57 */       Thread.currentThread().interrupt();
/* 58 */       logger.log(Level.SEVERE, "Ant execution interrupted", e);
/*    */     } 
/*    */     
/* 61 */     return exitCode;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbo\\utils\AntRunner.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */