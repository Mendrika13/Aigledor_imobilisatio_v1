/*    */ package reporting.utilitaire;
/*    */ 
/*    */ import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.OutputStream;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Paths;
/*    */ import java.sql.Date;
/*    */ import java.util.Base64;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PdfGeneratorUtil
/*    */ {
/*    */   public static void generatePdfFromHtml(String htmlContent, String outputPdfPath) throws Exception {
/* 21 */     htmlContent = htmlContent.replace("&eacute;", "e").replace("&egrave;", "e").replace("&agrave;", "a").replace("&nbsp;", " ");
/*    */ 
/*    */     
/* 24 */     htmlContent = htmlContent.replace("<!--", "").replace("-->", "");
/*    */     
/* 26 */     try (OutputStream os = new FileOutputStream(outputPdfPath)) {
/* 27 */       PdfRendererBuilder builder = new PdfRendererBuilder();
/* 28 */       builder.withHtmlContent(htmlContent, null);
/* 29 */       builder.toStream(os);
/* 30 */       builder.run();
/*    */     } 
/*    */   }
/*    */   
/*    */   public static String pdfUrl(int nature, Date daty) throws Exception {
/* 35 */     String[] natures = { "rapport-journalier", "rapport-hebdomadaire", "rapport-mensuel" };
/* 36 */     String dir = ConstanteCR.BASE_DIR + "/" + "TeamTask.war" + "/Compte Rendus/pdf/";
/* 37 */     String xlsx = dir.replace("pdf", "xlsx");
/*    */     
/* 39 */     UtilitaireCR.createDirectory(dir);
/* 40 */     UtilitaireCR.createDirectory(xlsx);
/*    */     
/* 42 */     String heure = Utilitaire.heureCourante();
/* 43 */     String[] heures = heure.split(":");
/* 44 */     heure = heures[0] + "" + heures[1];
/*    */     
/* 46 */     String fileId = daty.toString().replace("-", "");
/* 47 */     dir = dir + natures[nature - 1] + "-" + fileId + "-" + heure + ".pdf";
/*    */     
/* 49 */     return dir;
/*    */   }
/*    */   
/*    */   public static String imgHtmlPdf(String url) {
/* 53 */     url = url.replace("\\", "/");
/* 54 */     String imgHtml = "<!-- <img src=\"file:///" + url + "\" alt=\"Image\" /> -->";
/* 55 */     return imgHtml;
/*    */   }
/*    */   
/*    */   public static void base64() throws Exception {
/* 59 */     String url = ConstanteCR.BASE_DIR + "" + "TeamTask.war" + "/Json/test.png";
/* 60 */     byte[] fileContent = Files.readAllBytes(Paths.get(url, new String[0]));
/*    */     
/* 62 */     String base64Image = Base64.getEncoder().encodeToString(fileContent);
/*    */     
/* 64 */     System.out.println(base64Image);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reportin\\utilitaire\PdfGeneratorUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */