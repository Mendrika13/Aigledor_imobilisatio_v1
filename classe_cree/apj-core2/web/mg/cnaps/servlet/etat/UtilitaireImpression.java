/*     */ package web.mg.cnaps.servlet.etat;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.servlet.ServletOutputStream;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import net.sf.jasperreports.engine.JRDataSource;
/*     */ import net.sf.jasperreports.engine.JREmptyDataSource;
/*     */ import net.sf.jasperreports.engine.JRException;
/*     */ import net.sf.jasperreports.engine.JRPrintPage;
/*     */ import net.sf.jasperreports.engine.JasperFillManager;
/*     */ import net.sf.jasperreports.engine.JasperPrint;
/*     */ import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
/*     */ import reporting.ReportingCdn;
/*     */ import reporting.ReportingUtils;
/*     */ import web.servlet.etat.Reporting;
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
/*     */ public class UtilitaireImpression
/*     */ {
/*     */   public static void loadFileFromServeur(HttpServletRequest request, HttpServletResponse response, String filename, String id, ReportingCdn.Fonctionnalite fonctionnalite, ReportingUtils.ReportType typeFile) throws FileNotFoundException, IOException {
/*  38 */     String fileNameFinal = filename + "-" + id + ReportingCdn.getExtension(typeFile);
/*  39 */     File file = ReportingCdn.getFile(fileNameFinal, fonctionnalite);
/*  40 */     response.setHeader("Content-Disposition", "attachment;filename=" + fileNameFinal);
/*  41 */     FileInputStream fileIn = new FileInputStream(file);
/*  42 */     ServletOutputStream out = response.getOutputStream();
/*  43 */     byte[] outputByte = new byte[4096];
/*  44 */     while (fileIn.read(outputByte, 0, 4096) != -1) {
/*  45 */       out.write(outputByte, 0, 4096);
/*     */     }
/*  47 */     fileIn.close();
/*  48 */     out.flush();
/*  49 */     out.close();
/*     */   }
/*     */   public static void genererServeur(String path, String filename, Map param, List dataSource, String id, ReportingUtils.ReportType typeFile, String reportPath) throws Exception {
/*  52 */     ReportingUtils report = new ReportingUtils();
/*  53 */     File destination = new File(path);
/*  54 */     if (!destination.exists()) {
/*  55 */       destination.mkdirs();
/*     */     }
/*  57 */     try (OutputStream outputStream = new FileOutputStream(path + File.separator + filename + ReportingCdn.getExtension(typeFile))) {
/*  58 */       report.export(reportPath, dataSource, param, outputStream, typeFile);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadFileFromServeur(HttpServletRequest request, HttpServletResponse response, String filename, String id, ReportingCdn.Fonctionnalite fonctionnalite) throws FileNotFoundException, IOException {
/*  66 */     loadFileFromServeur(request, response, filename, id, fonctionnalite, ReportingUtils.ReportType.PDF);
/*     */   }
/*     */   public static void imprimerServeur(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String id, ReportingUtils.ReportType typeFile, String reportPath, ReportingCdn.Fonctionnalite fonctionnalite) throws IOException, JRException {
/*  69 */     ReportingUtils report = new ReportingUtils();
/*  70 */     String fileNameFinal = filename + "-" + id;
/*  71 */     JasperPrint print = report.fillReport(reportPath, dataSource, param);
/*  72 */     ReportingCdn.exportFile(print, fonctionnalite, fileNameFinal, typeFile);
/*  73 */     response.addHeader("Content-disposition", "attachment; filename=" + filename + ReportingCdn.getExtension(typeFile));
/*  74 */     loadFileFromServeur(request, response, filename, id, fonctionnalite, typeFile);
/*     */   }
/*     */   public static void imprimerServeur(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String id, String reportPath, ReportingCdn.Fonctionnalite fonctionnalite) throws IOException, JRException {
/*  77 */     imprimerServeur(request, response, filename, param, dataSource, id, ReportingUtils.ReportType.PDF, reportPath, fonctionnalite);
/*     */   }
/*     */   public static void imprimerServeurWithFileName(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String id, String reportPath, ReportingCdn.Fonctionnalite fonctionnalite, String fileNameFinal) throws IOException, JRException {
/*  80 */     imprimerServeur(request, response, filename, param, dataSource, id, ReportingUtils.ReportType.PDF, reportPath, fonctionnalite);
/*     */   }
/*     */   public static void imprimerEnUnServeur(HttpServletRequest request, HttpServletResponse response, JasperPrint print, String filename, String id, ReportingCdn.Fonctionnalite fonctionnalite, ReportingUtils.ReportType typeFile) throws IOException, JRException {
/*  83 */     ReportingCdn.exportFile(print, fonctionnalite, filename, typeFile);
/*  84 */     response.addHeader("Content-disposition", "attachment; filename=" + filename + ReportingCdn.getExtension(typeFile));
/*  85 */     loadFileFromServeur(request, response, filename, id, fonctionnalite, typeFile);
/*     */   }
/*     */   public static void imprimerEnUn(HttpServletRequest request, HttpServletResponse response, JasperPrint jp, String filename, ReportingUtils.ReportType typeFile) throws IOException, JRException {
/*  88 */     ReportingUtils reporting = new ReportingUtils();
/*  89 */     ServletOutputStream servletOutputStream = response.getOutputStream();
/*  90 */     response.addHeader("Content-disposition", "attachment; filename=" + filename + ReportingCdn.getExtension(typeFile));
/*  91 */     reporting.exportReport(jp, typeFile, (OutputStream)servletOutputStream);
/*     */   }
/*     */   public static void imprimerEnUn(HttpServletRequest request, HttpServletResponse response, JasperPrint jp, String filename) throws IOException, JRException {
/*  94 */     imprimerEnUn(request, response, jp, filename, ReportingUtils.ReportType.PDF);
/*     */   }
/*     */   
/*     */   public static void imprimerEnUn(HttpServletRequest request, HttpServletResponse response, JasperPrint jp, String filename, String type) throws IOException, JRException {
/*  98 */     if (type != null && type.equalsIgnoreCase("xls")) {
/*  99 */       imprimerEnUn(request, response, jp, filename, ReportingUtils.ReportType.XLSX);
/*     */     } else {
/* 101 */       imprimerEnUn(request, response, jp, filename, ReportingUtils.ReportType.PDF);
/*     */     } 
/*     */   }
/*     */   public static void imprimer(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String reportPath, ReportingUtils.ReportType typeFile) throws IOException, JRException {
/* 105 */     ReportingUtils report = new ReportingUtils();
/* 106 */     ServletOutputStream servletOutputStream = response.getOutputStream();
/* 107 */     response.addHeader("Content-disposition", "attachment; filename=" + filename + ReportingCdn.getExtension(typeFile));
/* 108 */     report.export(reportPath, dataSource, param, (OutputStream)servletOutputStream, typeFile);
/*     */   }
/*     */   
/*     */   public static void imprimerPageIndex(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String reportPath, ReportingUtils.ReportType typeFile, int index) throws IOException, JRException {
/* 112 */     ReportingUtils report = new ReportingUtils();
/* 113 */     ServletOutputStream servletOutputStream = response.getOutputStream();
/* 114 */     response.addHeader("Content-disposition", "attachment; filename=" + filename + ReportingCdn.getExtension(typeFile));
/* 115 */     report.export(reportPath, dataSource, param, (OutputStream)servletOutputStream, index);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void imprimer(HttpServletRequest request, HttpServletResponse response, String filename, Map param, List dataSource, String reportPath) throws IOException, JRException {
/* 120 */     imprimer(request, response, filename, param, dataSource, reportPath, ReportingUtils.ReportType.PDF);
/*     */   }
/*     */   public static JasperPrint multipageLink(JasperPrint jp1, JasperPrint jp2) throws IOException, JRException {
/* 123 */     List<JRPrintPage> pages = jp2.getPages();
/* 124 */     for (int count = 0; count < pages.size(); count++) {
/* 125 */       jp1.addPage(pages.get(count));
/*     */     }
/* 127 */     return jp1;
/*     */   }
/*     */   public static JasperPrint fillReport(HttpServletResponse response, List dataSource, Map param, String reportPath) throws IOException, JRException {
/* 130 */     if (dataSource == null || dataSource.isEmpty()) {
/* 131 */       return JasperFillManager.fillReport(reportPath, param, (JRDataSource)new JREmptyDataSource());
/*     */     }
/* 133 */     JRBeanCollectionDataSource beanCollectionDataSource = new JRBeanCollectionDataSource(dataSource);
/* 134 */     return JasperFillManager.fillReport(reportPath, param, (JRDataSource)beanCollectionDataSource);
/*     */   }
/*     */   
/*     */   public static void impressionDefault(HttpServletRequest request, HttpServletResponse response) throws IOException, JRException {
/* 138 */     loadFileFromServeur(request, response, "NO_RESULT", "", ReportingCdn.Fonctionnalite.DEFAUT, ReportingUtils.ReportType.PDF);
/*     */   }
/*     */   public static Map setParam(String[] key, Object[] values) throws Exception {
/* 141 */     if (key.length != values.length) throw new Exception("DonnÃ©e incohÃ©rent"); 
/* 142 */     Map<Object, Object> param = new HashMap<>();
/* 143 */     for (int i = 0; i < key.length; i++) {
/* 144 */       param.put(key[i], values[i]);
/*     */     }
/* 146 */     return param;
/*     */   }
/*     */   public static void imprimerFichier(HttpServletRequest request, HttpServletResponse response, Reporting reporting) throws IOException, JRException {
/* 149 */     switch (reporting.getTypeImpression()) {
/*     */       case DEFAUT:
/* 151 */         impressionDefault(request, response);
/*     */       case SERVEUR:
/* 153 */         imprimerServeur(request, response, reporting.getFileName(), reporting.getParam(), reporting.getDataSource(), reporting.getIdFiltre(), reporting.getReportPath(), reporting.getFonctionnalite());
/*     */       case MULTIPLE:
/* 155 */         imprimerEnUn(request, response, reporting.getJp(), reporting.getFileName(), reporting.getReportType());
/*     */       case SIMPLE:
/* 157 */         imprimer(request, response, reporting.getFileName(), reporting.getParam(), reporting.getDataSource(), reporting.getReportPath(), reporting.getReportType());
/*     */       case MULTIPLESERVEUR:
/* 159 */         imprimerEnUnServeur(request, response, reporting.getJp(), reporting.getFileName(), reporting.getIdFiltre(), reporting.getFonctionnalite(), reporting.getReportType());
/*     */         break;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\mg\cnaps\servlet\etat\UtilitaireImpression.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */