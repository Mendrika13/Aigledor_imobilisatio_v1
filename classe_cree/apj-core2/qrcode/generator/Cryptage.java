/*    */ package qrcode.generator;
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
/*    */ public class Cryptage
/*    */ {
/*    */   public int M;
/*    */   public int E;
/*    */   public int N;
/*    */   
/*    */   public Cryptage(int m, int e, int n) {
/* 41 */     this.M = m;
/* 42 */     this.E = e;
/* 43 */     this.N = n;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int calculate() {
/* 52 */     int c = 1;
/* 53 */     String b = (new Binarizer(this.E)).toBin();
/* 54 */     int k = b.length();
/* 55 */     for (int i = 0; i < k; i++) {
/* 56 */       if (b.charAt(i) == '0') {
/* 57 */         c = puissance(c, 2) % this.N;
/*    */       } else {
/*    */         
/* 60 */         c = puissance(c, 2) * this.M % this.N;
/*    */       } 
/*    */     } 
/* 63 */     return c;
/*    */   }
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
/*    */   private int puissance(int x, int n) {
/* 78 */     int resPuis = 1;
/* 79 */     if (x == 0) return 0; 
/* 80 */     if (n == 0) return 1; 
/* 81 */     for (int i = 0; i < n; i++) {
/* 82 */       resPuis *= x;
/*    */     }
/* 84 */     return resPuis;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\Cryptage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */