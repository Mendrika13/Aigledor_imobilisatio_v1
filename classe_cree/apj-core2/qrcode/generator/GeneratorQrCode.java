/*     */ package qrcode.generator;
/*     */ 
/*     */ import com.google.zxing.BarcodeFormat;
/*     */ import com.google.zxing.WriterException;
/*     */ import com.google.zxing.common.BitMatrix;
/*     */ import com.google.zxing.qrcode.QRCodeWriter;
/*     */ import configuration.CynthiaConf;
/*     */ import java.awt.Color;
/*     */ import java.awt.Graphics;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.File;
/*     */ import java.util.Properties;
/*     */ import javax.imageio.ImageIO;
/*     */ import javax.swing.JPanel;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GeneratorQrCode
/*     */   extends JPanel
/*     */ {
/*  28 */   private String text = "";
/*     */   private BufferedImage image;
/*  30 */   Properties prop = CynthiaConf.load();
/*  31 */   private String qrcode = this.prop.getProperty("cdnQrCode");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getQrcode() {
/*  38 */     return this.qrcode;
/*     */   }
/*     */   
/*     */   public void setQrcode(String qrcode) {
/*  42 */     this.qrcode = qrcode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GeneratorQrCode() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GeneratorQrCode(String text) throws Exception {
/*  58 */     this.text = Cryptee(text);
/*  59 */     setSize(300, 300);
/*     */     try {
/*  61 */       this.image = ImageIO.read(new File(this.qrcode + "logo.jpg"));
/*  62 */     } catch (Exception ex) {
/*  63 */       ex.printStackTrace();
/*  64 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitMatrix generationQR(String data, int size) throws WriterException {
/*  77 */     BitMatrix b = (new QRCodeWriter()).encode(data, BarcodeFormat.QR_CODE, size, size);
/*  78 */     return b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String Cryptee(String txtClair) {
/*  87 */     String textCrypte = "";
/*  88 */     for (int i = 0; i < txtClair.length(); i++) {
/*     */       
/*  90 */       if (i == txtClair.length() - 1) {
/*  91 */         Cryptage s = new Cryptage(txtClair.charAt(i) - 65, 13, 899);
/*  92 */         textCrypte = textCrypte + "" + s.calculate();
/*     */       } else {
/*     */         
/*  95 */         Cryptage s = new Cryptage(txtClair.charAt(i) - 65, 13, 899);
/*  96 */         textCrypte = textCrypte + "" + s.calculate() + ",";
/*     */       } 
/*     */     } 
/*  99 */     return textCrypte;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void paint(Graphics g) {
/* 107 */     super.paint(g);
/*     */     
/* 109 */     BitMatrix bM = null;
/*     */     try {
/* 111 */       bM = generationQR(this.text, 300);
/* 112 */     } catch (WriterException e) {
/* 113 */       e.printStackTrace();
/*     */     } 
/* 115 */     setBackground(Color.WHITE);
/* 116 */     g.setColor(Color.BLACK);
/* 117 */     for (int i = 0; i < bM.getWidth(); i++) {
/* 118 */       for (int j = 0; j < bM.getHeight(); j++) {
/* 119 */         if (bM.get(i, j)) {
/* 120 */           g.fillRect(j, i, 1, 1);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createImage(String path) {
/* 132 */     BufferedImage bi = new BufferedImage(getWidth(), getHeight(), 1);
/* 133 */     Graphics2D g = bi.createGraphics();
/* 134 */     paint(g);
/* 135 */     File outputfile = new File(path);
/*     */     try {
/* 137 */       ImageIO.write(bi, "png", outputfile);
/* 138 */     } catch (Exception e) {
/*     */       
/* 140 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedImage createImages() {
/* 150 */     BufferedImage bi = new BufferedImage(getWidth(), getHeight(), 1);
/* 151 */     Graphics2D g = bi.createGraphics();
/* 152 */     paint(g);
/* 153 */     return bi;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\GeneratorQrCode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */