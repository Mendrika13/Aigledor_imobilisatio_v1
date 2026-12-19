/*    */ package qrcode.generator;
/*    */ 
/*    */ import com.google.zxing.BarcodeFormat;
/*    */ import com.google.zxing.WriterException;
/*    */ import com.google.zxing.common.BitMatrix;
/*    */ import com.google.zxing.qrcode.QRCodeWriter;
/*    */ import configuration.CynthiaConf;
/*    */ import java.awt.Color;
/*    */ import java.awt.Graphics;
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.io.File;
/*    */ import java.util.Properties;
/*    */ import javax.imageio.ImageIO;
/*    */ import javax.swing.JPanel;
/*    */ 
/*    */ public class SimpleGenerator
/*    */   extends JPanel {
/* 19 */   private String text = "";
/*    */   private BufferedImage image;
/* 21 */   Properties prop = CynthiaConf.load();
/* 22 */   private String qrcode = this.prop.getProperty("cdnQrCode");
/*    */   public String getQrcode() {
/* 24 */     return this.qrcode;
/*    */   }
/*    */   
/*    */   public void setQrcode(String qrcode) {
/* 28 */     this.qrcode = qrcode;
/*    */   }
/*    */   public SimpleGenerator(String text) throws Exception {
/* 31 */     this.text = text;
/* 32 */     setSize(300, 300);
/*    */     
/*    */     try {
/* 35 */       this.image = ImageIO.read(new File(this.qrcode + "logo.jpg"));
/* 36 */     } catch (Exception ex) {
/* 37 */       ex.printStackTrace();
/* 38 */       throw new Exception(ex.getMessage());
/*    */     } 
/*    */   }
/*    */   public BitMatrix generationQR(String data, int size) throws WriterException {
/* 42 */     BitMatrix b = (new QRCodeWriter()).encode(data, BarcodeFormat.QR_CODE, size, size);
/* 43 */     return b;
/*    */   }
/*    */   
/*    */   public void paint(Graphics g) {
/* 47 */     super.paint(g);
/* 48 */     BitMatrix bM = null;
/*    */     try {
/* 50 */       bM = generationQR(this.text, 300);
/* 51 */     } catch (WriterException e) {
/*    */       
/* 53 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 56 */     setBackground(Color.WHITE);
/* 57 */     g.setColor(Color.BLACK);
/* 58 */     for (int i = 0; i < bM.getWidth(); i++) {
/* 59 */       for (int j = 0; j < bM.getHeight(); j++) {
/* 60 */         if (bM.get(i, j))
/* 61 */           g.fillRect(j, i, 1, 1); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void createImage(String path) {
/* 67 */     BufferedImage bi = new BufferedImage(getWidth(), getHeight(), 1);
/* 68 */     Graphics2D g = bi.createGraphics();
/* 69 */     paint(g);
/* 70 */     File outputfile = new File(path);
/*    */     try {
/* 72 */       ImageIO.write(bi, "png", outputfile);
/* 73 */     } catch (Exception e) {
/*    */       
/* 75 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */   
/*    */   public BufferedImage createImages() {
/* 80 */     BufferedImage bi = new BufferedImage(getWidth(), getHeight(), 1);
/* 81 */     Graphics2D g = bi.createGraphics();
/* 82 */     paint(g);
/* 83 */     return bi;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\SimpleGenerator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */