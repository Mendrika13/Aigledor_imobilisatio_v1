/*     */ package web.servlet.etat;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.sf.jasperreports.engine.JasperPrint;
/*     */ import reporting.ReportingCdn;
/*     */ import reporting.ReportingUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Reporting
/*     */ {
/*     */   private String nomJasper;
/*     */   private ReportingCdn.Fonctionnalite fonctionnalite;
/*     */   private String reportPath;
/*     */   private Map param;
/*     */   private List dataSource;
/*     */   private ReportingUtils.ReportType reportType;
/*     */   private String idFiltre;
/*     */   private JasperPrint jp;
/*     */   private String fileName;
/*     */   private TypeImpression typeImpression;
/*     */   
/*     */   public enum TypeImpression
/*     */   {
/*  30 */     SERVEUR, SIMPLE, DEFAUT, MULTIPLE, MULTIPLESERVEUR;
/*     */   }
/*     */ 
/*     */   
/*     */   public Reporting() {}
/*     */   
/*     */   public String getNomJasper() {
/*  37 */     return this.nomJasper;
/*     */   }
/*     */   
/*     */   public void setNomJasper(String nomJasper) {
/*  41 */     this.nomJasper = nomJasper;
/*     */   }
/*     */   
/*     */   public ReportingCdn.Fonctionnalite getFonctionnalite() {
/*  45 */     return this.fonctionnalite;
/*     */   }
/*     */   
/*     */   public void setFonctionnalite(ReportingCdn.Fonctionnalite fonctionnalite) {
/*  49 */     this.fonctionnalite = fonctionnalite;
/*     */   }
/*     */   
/*     */   public String getReportPath() {
/*  53 */     return this.reportPath;
/*     */   }
/*     */   
/*     */   public void setReportPath(String reportPath) {
/*  57 */     this.reportPath = reportPath;
/*     */   }
/*     */   
/*     */   public Map getParam() {
/*  61 */     return this.param;
/*     */   }
/*     */   
/*     */   public void setParam(Map param) {
/*  65 */     this.param = param;
/*     */   }
/*     */   
/*     */   public List getDataSource() {
/*  69 */     return this.dataSource;
/*     */   }
/*     */   
/*     */   public void setDataSource(List dataSource) {
/*  73 */     this.dataSource = dataSource;
/*     */   }
/*     */   
/*     */   public ReportingUtils.ReportType getReportType() {
/*  77 */     return this.reportType;
/*     */   }
/*     */   
/*     */   public void setReportType(ReportingUtils.ReportType reportType) {
/*  81 */     this.reportType = reportType;
/*     */   }
/*     */   
/*     */   public String getIdFiltre() {
/*  85 */     return this.idFiltre;
/*     */   }
/*     */   
/*     */   public void setIdFiltre(String idFiltre) {
/*  89 */     this.idFiltre = idFiltre;
/*     */   }
/*     */   
/*     */   public JasperPrint getJp() {
/*  93 */     return this.jp;
/*     */   }
/*     */   
/*     */   public void setJp(JasperPrint jp) {
/*  97 */     this.jp = jp;
/*     */   }
/*     */   
/*     */   public String getFileName() {
/* 101 */     return this.fileName;
/*     */   }
/*     */   
/*     */   public void setFileName(String fileName) {
/* 105 */     this.fileName = fileName;
/*     */   }
/*     */   
/*     */   public Reporting(String nomJasper, ReportingCdn.Fonctionnalite fonctionnalite, String reportPath, Map param, List dataSource, ReportingUtils.ReportType reportType, String idFiltre, JasperPrint jp, String fileName) {
/* 109 */     this.nomJasper = nomJasper;
/* 110 */     this.fonctionnalite = fonctionnalite;
/* 111 */     this.reportPath = reportPath;
/* 112 */     this.param = param;
/* 113 */     this.dataSource = dataSource;
/* 114 */     this.reportType = reportType;
/* 115 */     this.idFiltre = idFiltre;
/* 116 */     this.jp = jp;
/* 117 */     this.fileName = fileName;
/*     */   }
/*     */   
/*     */   public void setParametreJasper(String nomJasper, String fileName, List dataSource, Map param, ReportingUtils.ReportType reportType, String idFiltre) {
/* 121 */     this.nomJasper = nomJasper;
/* 122 */     this.fileName = fileName;
/* 123 */     this.dataSource = dataSource;
/* 124 */     this.param = param;
/* 125 */     this.reportType = reportType;
/* 126 */     this.idFiltre = idFiltre;
/*     */   }
/*     */   
/*     */   public TypeImpression getTypeImpression() {
/* 130 */     return this.typeImpression;
/*     */   }
/*     */   
/*     */   public void setTypeImpression(TypeImpression typeImpression) {
/* 134 */     this.typeImpression = typeImpression;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\etat\Reporting.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */