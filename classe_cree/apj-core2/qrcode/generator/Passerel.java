/*    */ package qrcode.generator;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class Passerel
/*    */ {
/*    */   private boolean isCrypt = false;
/* 18 */   private String texte = "";
/*    */ 
/*    */ 
/*    */   
/*    */   private GeneratorQrCode g;
/*    */ 
/*    */   
/*    */   private SimpleGenerator sg;
/*    */ 
/*    */ 
/*    */   
/*    */   public Passerel() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTexte() {
/* 34 */     return this.texte;
/*    */   }
/*    */   public void setTexte(String txt) {
/* 37 */     this.texte = txt;
/*    */   }
/*    */   public boolean getCrypt() {
/* 40 */     return this.isCrypt;
/*    */   }
/*    */   public void setCrypt(boolean crypt) {
/* 43 */     this.isCrypt = crypt;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Passerel(String text, boolean iscrypt) {
/* 52 */     this.texte = text;
/* 53 */     this.isCrypt = iscrypt;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BufferedImage Generate() throws Exception {
/* 62 */     if (!this.texte.equals("")) {
/* 63 */       if (!this.isCrypt) {
/* 64 */         this.sg = new SimpleGenerator(this.texte);
/* 65 */         return this.sg.createImages();
/*    */       } 
/*    */       
/* 68 */       this.g = new GeneratorQrCode(this.texte);
/* 69 */       return this.g.createImages();
/*    */     } 
/*    */     
/* 72 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\Passerel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */