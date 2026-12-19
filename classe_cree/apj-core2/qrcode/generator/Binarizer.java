/*    */ package qrcode.generator;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.BitSet;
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
/*    */ public class Binarizer
/*    */ {
/*    */   public int E;
/*    */   
/*    */   public Binarizer(int e) {
/* 21 */     this.E = e;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toBin() {
/* 29 */     String Resultat = "";
/* 30 */     int i = 0;
/*    */     
/* 32 */     ArrayList<Boolean> res = new ArrayList<>();
/* 33 */     if (this.E == 1) {
/* 34 */       boolean b = true;
/* 35 */       res.add(Boolean.valueOf(b));
/*    */     }
/* 37 */     else if (this.E == 0) {
/* 38 */       boolean b = false;
/* 39 */       res.add(Boolean.valueOf(b));
/*    */     }  int q;
/* 41 */     while ((q = this.E / 2) != 0) {
/* 42 */       if (q != 1) {
/* 43 */         int r = this.E % 2;
/* 44 */         if (r == 1) {
/* 45 */           boolean b = true;
/* 46 */           res.add(Boolean.valueOf(b));
/*    */         } else {
/*    */           
/* 49 */           boolean b = false;
/* 50 */           res.add(Boolean.valueOf(b));
/*    */         } 
/* 52 */         this.E = q;
/* 53 */         i++; continue;
/*    */       } 
/* 55 */       if (q == 1) {
/* 56 */         int r = this.E % 2;
/* 57 */         if (r == 1) {
/* 58 */           boolean b = true;
/* 59 */           res.add(Boolean.valueOf(b));
/*    */         } else {
/*    */           
/* 62 */           boolean b = false;
/* 63 */           res.add(Boolean.valueOf(b));
/*    */         } 
/* 65 */         boolean bol = true;
/* 66 */         res.add(Boolean.valueOf(bol));
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 71 */     BitSet bt = new BitSet(res.size());
/* 72 */     int k = 0; int j;
/* 73 */     for (j = res.size() - 1; j >= 0; j--) {
/* 74 */       bt.set(j, ((Boolean)res.get(k)).booleanValue());
/* 75 */       k++;
/*    */     } 
/* 77 */     for (j = 0; j < bt.length(); j++) {
/* 78 */       if (bt.get(j))
/* 79 */       { Resultat = Resultat + "1"; }
/* 80 */       else { Resultat = Resultat + "0"; }
/*    */     
/*    */     } 
/* 83 */     return Resultat;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\Binarizer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */