/*    */ package files;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Log
/*    */ {
/* 18 */   int numero = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void log(String s) {
/* 23 */     if (afficherTemoin == 1) {
/* 24 */       System.out.println(" Log : ".concat(String.valueOf(String.valueOf(s))));
/*    */     }
/*    */   }
/*    */   
/*    */   public static void setLog(String log) {
/* 29 */     if (afficherTemoin != 1) {
/* 30 */       System.out.println(" - ".concat(String.valueOf(String.valueOf(log))));
/*    */     }
/*    */   }
/*    */   
/*    */   public static void afficher() {
/* 35 */     afficherTemoin = 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void masquer() {
/* 40 */     afficherTemoin = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void logFile(String s1) {}
/*    */ 
/*    */   
/* 48 */   public static byte afficherTemoin = 1;
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\files\Log.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */