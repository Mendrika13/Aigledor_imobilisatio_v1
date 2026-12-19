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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UtilitaireString
/*    */ {
/*    */   public static boolean testMotDansUnePhrase(String phrase, int indice, String mot) {
/* 22 */     char[] ph = phrase.toCharArray();
/* 23 */     char[] mo = mot.toCharArray();
/* 24 */     for (int i = 0; i < mo.length; i++) {
/* 25 */       if (i + indice > ph.length - 1 || Character.toLowerCase(mo[i]) != Character.toLowerCase(ph[indice + i])) {
/* 26 */         return false;
/*    */       }
/*    */     } 
/* 29 */     return true;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilitaireString.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */