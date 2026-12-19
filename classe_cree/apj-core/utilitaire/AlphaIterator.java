/*    */ package utilitaire;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AlphaIterator
/*    */   implements Iterator<String>
/*    */ {
/*    */   private int maxIndex;
/*    */   private int index;
/*    */   private char[] alphabet;
/*    */   
/*    */   public AlphaIterator() {
/* 21 */     this(2147483647);
/*    */   }
/*    */   
/*    */   public AlphaIterator(int maxIndex) {
/* 25 */     this(maxIndex, "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray());
/*    */   }
/*    */   
/*    */   public AlphaIterator(char[] alphabet) {
/* 29 */     this(2147483647, alphabet);
/*    */   }
/*    */   
/*    */   public AlphaIterator(int maxIndex, char[] alphabet) {
/* 33 */     this.maxIndex = maxIndex;
/* 34 */     this.alphabet = alphabet;
/* 35 */     this.index = 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasNext() {
/* 40 */     return (this.index < this.maxIndex);
/*    */   }
/*    */ 
/*    */   
/*    */   public String next() {
/* 45 */     return AlphaUtils.indexToColumnItr(this.index++, this.alphabet);
/*    */   }
/*    */ 
/*    */   
/*    */   public void remove() {
/* 50 */     throw new UnsupportedOperationException("Not supported yet.");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\AlphaIterator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */