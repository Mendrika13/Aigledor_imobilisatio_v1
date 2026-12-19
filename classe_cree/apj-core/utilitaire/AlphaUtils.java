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
/*    */ public class AlphaUtils
/*    */ {
/*    */   public static String indexToColumnItr(int index, char[] alphabet) {
/* 14 */     if (index <= 0) throw new IndexOutOfBoundsException("index must be a positive number"); 
/* 15 */     if (index <= alphabet.length) return Character.toString(alphabet[index - 1]); 
/* 16 */     StringBuffer sb = new StringBuffer();
/* 17 */     while (index > 0) {
/* 18 */       sb.insert(0, alphabet[--index % alphabet.length]);
/* 19 */       index /= alphabet.length;
/*    */     } 
/* 21 */     return sb.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public static String indexToColumnRec(int index, char[] alphabet) {
/* 26 */     if (index <= 0) throw new IndexOutOfBoundsException("index must be a positive number"); 
/* 27 */     if (index <= alphabet.length) return Character.toString(alphabet[index - 1]); 
/* 28 */     return indexToColumnRec(--index / alphabet.length, alphabet) + alphabet[index % alphabet.length];
/*    */   }
/*    */   
/*    */   public static String[] generateSequence(int size) {
/* 32 */     String[] sequence = new String[size];
/* 33 */     int i = 0;
/* 34 */     for (AlphaIterator it = new AlphaIterator(size); it.hasNext(); ) {
/*    */       
/* 36 */       sequence[i] = it.next();
/* 37 */       i++;
/*    */     } 
/* 39 */     return sequence;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\AlphaUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */