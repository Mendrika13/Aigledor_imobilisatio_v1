/*    */ package utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Log
/*    */ {
/* 15 */   int numero = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void log(String s) {
/* 20 */     if (afficherTemoin == 1) {
/* 21 */       System.out.println(" Log : ".concat(String.valueOf(String.valueOf(s))));
/*    */     }
/*    */   }
/*    */   
/*    */   public static void setLog(String log) {
/* 26 */     if (afficherTemoin != 1) {
/* 27 */       System.out.println(" - ".concat(String.valueOf(String.valueOf(log))));
/*    */     }
/*    */   }
/*    */   
/*    */   public static void afficher() {
/* 32 */     afficherTemoin = 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void masquer() {
/* 37 */     afficherTemoin = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void logFile(String s1) {}
/*    */ 
/*    */   
/* 45 */   public static byte afficherTemoin = 1;
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\Log.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */