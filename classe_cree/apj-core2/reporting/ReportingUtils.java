/*     */ package reporting;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.sf.jasperreports.engine.JRDataSource;
/*     */ import net.sf.jasperreports.engine.JREmptyDataSource;
/*     */ import net.sf.jasperreports.engine.JRException;
/*     */ import net.sf.jasperreports.engine.JasperFillManager;
/*     */ import net.sf.jasperreports.engine.JasperPrint;
/*     */ import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
/*     */ import net.sf.jasperreports.engine.export.JRPdfExporter;
/*     */ import net.sf.jasperreports.engine.export.oasis.JROdtExporter;
/*     */ import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
/*     */ import net.sf.jasperreports.engine.export.ooxml.JRPptxExporter;
/*     */ import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
/*     */ import net.sf.jasperreports.export.Exporter;
/*     */ import net.sf.jasperreports.export.ExporterInput;
/*     */ import net.sf.jasperreports.export.ExporterOutput;
/*     */ import net.sf.jasperreports.export.ReportExportConfiguration;
/*     */ import net.sf.jasperreports.export.SimpleDocxReportConfiguration;
/*     */ import net.sf.jasperreports.export.SimpleExporterInput;
/*     */ import net.sf.jasperreports.export.SimpleOdtReportConfiguration;
/*     */ import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
/*     */ import net.sf.jasperreports.export.SimplePdfReportConfiguration;
/*     */ import net.sf.jasperreports.export.SimplePptxReportConfiguration;
/*     */ import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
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
/*     */ public class ReportingUtils
/*     */ {
/*  55 */   private JasperPrint jasperPrint = null;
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
/*     */   public void PDF(String reportPath, List dataSource, Map param, OutputStream out) throws JRException, IOException {
/*  68 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/*  69 */     exportReport(this.jasperPrint, ReportType.PDF, out);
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
/*     */   public void DOCX(String reportPath, List dataSource, Map param, OutputStream out) throws JRException, IOException {
/*  82 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/*  83 */     exportReport(this.jasperPrint, ReportType.DOCX, out);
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
/*     */   public void XLSX(String reportPath, List dataSource, Map param, OutputStream out) throws JRException, IOException {
/*  96 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/*  97 */     exportReport(this.jasperPrint, ReportType.XLSX, out);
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
/*     */   
/*     */   public void ODT(String reportPath, List dataSource, Map param, OutputStream out) throws JRException, IOException {
/* 111 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/* 112 */     exportReport(this.jasperPrint, ReportType.ODT, out);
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
/*     */   public void PPT(String reportPath, List dataSource, Map param, OutputStream out) throws JRException, IOException {
/* 125 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/* 126 */     exportReport(this.jasperPrint, ReportType.PPT, out);
/*     */   }
/*     */ 
/*     */   
/*     */   public void export(String reportPath, List dataSource, Map param, OutputStream out, ReportType reportType) throws JRException {
/* 131 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/* 132 */     exportReport(this.jasperPrint, reportType, out);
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
/*     */   
/*     */   public void export(String reportPath, List dataSource, Map param, OutputStream out, int pageIndex) throws JRException {
/* 146 */     this.jasperPrint = fillReport(reportPath, dataSource, param);
/* 147 */     exportReportSpecPageStart(this.jasperPrint, out, pageIndex);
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
/*     */   public JasperPrint fillReport(String reportPath, List dataSource, Map param) throws JRException {
/* 159 */     if (dataSource == null || dataSource.isEmpty()) {
/* 160 */       return JasperFillManager.fillReport(reportPath, param, (JRDataSource)new JREmptyDataSource());
/*     */     }
/* 162 */     JRBeanCollectionDataSource beanCollectionDataSource = new JRBeanCollectionDataSource(dataSource);
/* 163 */     return JasperFillManager.fillReport(reportPath, param, (JRDataSource)beanCollectionDataSource);
/*     */   }
/*     */   public void exportReport(JasperPrint jasperPrint, ReportType reporType, OutputStream out) throws JRException {
/*     */     try {
/*     */       JRPdfExporter jRPdfExporter;
/*     */       JRDocxExporter jRDocxExporter;
/*     */       JRXlsxExporter jRXlsxExporter;
/*     */       JRPptxExporter jRPptxExporter;
/*     */       JROdtExporter jROdtExporter;
/*     */       SimplePdfReportConfiguration simplePdfReportConfiguration;
/*     */       SimpleDocxReportConfiguration configurationDocx;
/*     */       SimpleXlsxReportConfiguration configurationXLS;
/*     */       SimplePptxReportConfiguration configurationPpt;
/*     */       SimpleOdtReportConfiguration simpleOdtReportConfiguration;
/* 177 */       Exporter jRExporter = null;
/* 178 */       switch (reporType) {
/*     */         case PDF:
/* 180 */           jRPdfExporter = new JRPdfExporter();
/* 181 */           simplePdfReportConfiguration = new SimplePdfReportConfiguration();
/* 182 */           jRPdfExporter.setConfiguration((ReportExportConfiguration)simplePdfReportConfiguration);
/*     */           break;
/*     */         
/*     */         case DOCX:
/* 186 */           jRDocxExporter = new JRDocxExporter();
/* 187 */           configurationDocx = new SimpleDocxReportConfiguration();
/*     */           break;
/*     */         
/*     */         case XLSX:
/* 191 */           jRXlsxExporter = new JRXlsxExporter();
/* 192 */           configurationXLS = new SimpleXlsxReportConfiguration();
/* 193 */           configurationXLS.setDetectCellType(Boolean.valueOf(true));
/* 194 */           configurationXLS.setCollapseRowSpan(Boolean.valueOf(false));
/* 195 */           jRXlsxExporter.setConfiguration((ReportExportConfiguration)configurationXLS);
/*     */           break;
/*     */         
/*     */         case PPT:
/* 199 */           jRPptxExporter = new JRPptxExporter();
/* 200 */           configurationPpt = new SimplePptxReportConfiguration();
/*     */           break;
/*     */         
/*     */         case ODT:
/* 204 */           jROdtExporter = new JROdtExporter();
/* 205 */           simpleOdtReportConfiguration = new SimpleOdtReportConfiguration();
/*     */           break;
/*     */       } 
/*     */       
/* 209 */       jROdtExporter.setExporterInput((ExporterInput)new SimpleExporterInput(jasperPrint));
/* 210 */       jROdtExporter.setExporterOutput((ExporterOutput)new SimpleOutputStreamExporterOutput(out));
/* 211 */       jROdtExporter.exportReport();
/*     */     }
/* 213 */     catch (JRException jreException) {
/* 214 */       jreException.printStackTrace();
/* 215 */       throw jreException;
/*     */     }
/* 217 */     catch (Exception e) {
/* 218 */       e.printStackTrace();
/* 219 */       throw e;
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
/*     */   
/*     */   public void exportReportSpecPageStart(JasperPrint jasperPrint, OutputStream out, int pageStart) throws JRException {
/*     */     try {
/* 234 */       JRPdfExporter jRPdfExporter = new JRPdfExporter();
/* 235 */       SimplePdfReportConfiguration configuration = new SimplePdfReportConfiguration();
/* 236 */       configuration.setStartPageIndex(Integer.valueOf(pageStart));
/* 237 */       jRPdfExporter.setConfiguration((ReportExportConfiguration)configuration);
/* 238 */       jRPdfExporter.setExporterInput((ExporterInput)new SimpleExporterInput(jasperPrint));
/* 239 */       jRPdfExporter.setExporterOutput((ExporterOutput)new SimpleOutputStreamExporterOutput(out));
/* 240 */       jRPdfExporter.exportReport();
/* 241 */     } catch (JRException jreException) {
/* 242 */       jreException.printStackTrace();
/* 243 */       throw jreException;
/*     */     }
/* 245 */     catch (Exception e) {
/* 246 */       e.printStackTrace();
/* 247 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/* 251 */   public enum ReportType { PDF, DOCX, XLSX, ODT, PPT, XLS; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String setName(ReportType reportType) {
/* 260 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\ReportingUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */