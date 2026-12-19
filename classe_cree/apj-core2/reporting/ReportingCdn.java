/*     */ package reporting;
/*     */ 
/*     */ import configuration.CynthiaConf;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.util.Properties;
/*     */ import net.sf.jasperreports.engine.JRException;
/*     */ import net.sf.jasperreports.engine.JasperExportManager;
/*     */ import net.sf.jasperreports.engine.JasperPrint;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReportingCdn
/*     */ {
/*  26 */   static Properties prop = CynthiaConf.load();
/*  27 */   static String chemin = prop.getProperty("cdnPDF");
/*     */   
/*     */   public enum Fonctionnalite {
/*  30 */     TRESORERIE, DN, PAIE, RECETTE, DEFAUT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getExtension(ReportingUtils.ReportType reportType) {
/*  39 */     switch (reportType) {
/*     */       case TRESORERIE:
/*  41 */         return ".pdf";
/*     */       case DN:
/*  43 */         return ".xlsx";
/*     */       case PAIE:
/*  45 */         return ".xls";
/*     */     } 
/*  47 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String cheminFonct(Fonctionnalite fonctionnalite) {
/*  57 */     Properties prop = CynthiaConf.load();
/*  58 */     switch (fonctionnalite) {
/*     */       case TRESORERIE:
/*  60 */         return prop.getProperty("cdnTresorerie");
/*     */       case DN:
/*  62 */         return prop.getProperty("cdnDN");
/*     */       case PAIE:
/*  64 */         return prop.getProperty("cdnPaie");
/*     */       case RECETTE:
/*  66 */         return prop.getProperty("cdnRecette");
/*     */       case DEFAUT:
/*  68 */         return "/";
/*     */     } 
/*  70 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String cheminReport(Fonctionnalite fonctionnalite) {
/*  79 */     return chemin + cheminFonct(fonctionnalite) + "/";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static File getFile(String filename, Fonctionnalite fonctionnalite) {
/*  89 */     File file = new File(cheminReport(fonctionnalite) + "/" + filename);
/*  90 */     return file;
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
/*     */   private static void exportFileServeurXLS(JasperPrint print, Fonctionnalite fonctionnalite, String fileName) throws FileNotFoundException, JRException {
/* 102 */     String fonct = cheminFonct(fonctionnalite);
/* 103 */     OutputStream output = new FileOutputStream(new File(chemin + fonct + "/" + fileName + ".xlsx"));
/* 104 */     ReportingUtils reporting = new ReportingUtils();
/* 105 */     reporting.exportReport(print, ReportingUtils.ReportType.XLSX, output);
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
/*     */   private static void exportFileServeurPDF(JasperPrint print, Fonctionnalite fonctionnalite, String fileName) throws FileNotFoundException, JRException {
/* 117 */     String fonct = cheminFonct(fonctionnalite);
/* 118 */     OutputStream output = new FileOutputStream(new File(chemin + fonct + "/" + fileName + ".pdf"));
/* 119 */     JasperExportManager.exportReportToPdfStream(print, output);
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
/*     */   
/*     */   public static void exportFile(JasperPrint print, Fonctionnalite fonctionnalite, String fileName, ReportingUtils.ReportType typeFile) throws FileNotFoundException, JRException {
/* 132 */     switch (typeFile) {
/*     */       case DN:
/* 134 */         exportFileServeurXLS(print, fonctionnalite, fileName);
/*     */       case TRESORERIE:
/* 136 */         exportFileServeurPDF(print, fonctionnalite, fileName);
/*     */         break;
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
/*     */   public static void exportFile(JasperPrint print, Fonctionnalite fonctionnalite, String fileName) throws FileNotFoundException, JRException {
/* 150 */     exportFile(print, fonctionnalite, fileName, ReportingUtils.ReportType.PDF);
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
/*     */   
/*     */   public static void exportFileXLS(JasperPrint print, Fonctionnalite fonctionnalite, String fileName) throws FileNotFoundException, JRException {
/* 163 */     exportFile(print, fonctionnalite, fileName, ReportingUtils.ReportType.XLSX);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean checkExistingFile(Fonctionnalite fonctionnalite, String fileName) throws FileNotFoundException {
/* 174 */     File file = getFile(fileName, fonctionnalite);
/* 175 */     if (file.exists()) return true; 
/* 176 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deleteFiles(File path, String id) throws Exception {
/* 186 */     if (path.exists()) {
/* 187 */       path.delete();
/* 188 */       UtilitaireServeurPDF.deleteFromServeur(id);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\ReportingCdn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */