/*     */ package web.servlet;
/*     */ 
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DateAutoComplete
/*     */ {
/*     */   private boolean isDate = false;
/*     */   private boolean isRange = false;
/*  18 */   private String startDate = null;
/*  19 */   private String endDate = null;
/*  20 */   private String keywords = " and ";
/*     */ 
/*     */   
/*     */   public DateAutoComplete parse(String valeurFiltre) throws Exception {
/*  24 */     DateAutoComplete result = new DateAutoComplete();
/*     */     
/*  26 */     if (valeurFiltre == null || valeurFiltre.trim().isEmpty()) {
/*  27 */       return result;
/*     */     }
/*     */     
/*  30 */     String trimValeurFiltre = valeurFiltre.trim();
/*     */ 
/*     */     
/*  33 */     if (trimValeurFiltre.toLowerCase().contains(this.keywords)) {
/*  34 */       String[] dateSplit = trimValeurFiltre.split("(?i)\\s+and\\s+");
/*  35 */       if (dateSplit.length == 2) {
/*  36 */         String date1 = parseSingleDate(dateSplit[0].trim());
/*  37 */         String date2 = parseSingleDate(dateSplit[1].trim());
/*     */         
/*  39 */         if (date1 != null && date2 != null) {
/*  40 */           result.setDate(true);
/*  41 */           result.setRange(true);
/*  42 */           result.setStartDate(date1);
/*  43 */           result.setEndDate(date2);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/*  48 */       String singleDate = parseSingleDate(trimValeurFiltre);
/*  49 */       if (singleDate != null) {
/*  50 */         result.setDate(true);
/*  51 */         result.setRange(false);
/*  52 */         result.setStartDate(singleDate);
/*     */       } 
/*     */     } 
/*     */     
/*  56 */     return result;
/*     */   }
/*     */   
/*     */   private String parseSingleDate(String dateStr) throws Exception {
/*  60 */     if (dateStr == null || dateStr.trim().isEmpty()) {
/*  61 */       return null;
/*     */     }
/*     */     
/*  64 */     String trimmed = dateStr.trim();
/*  65 */     SimpleDateFormat inputFormat = null;
/*  66 */     SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
/*     */ 
/*     */     
/*     */     try {
/*  70 */       if (trimmed.matches("\\d{2}/\\d{2}/\\d{4}")) {
/*  71 */         inputFormat = new SimpleDateFormat("dd/MM/yyyy");
/*     */       
/*     */       }
/*  74 */       else if (trimmed.matches("\\d{4}-\\d{2}-\\d{2}")) {
/*  75 */         inputFormat = new SimpleDateFormat("yyyy-MM-dd");
/*     */       } 
/*     */       
/*  78 */       if (inputFormat != null) {
/*  79 */         inputFormat.setLenient(false);
/*  80 */         Date date = inputFormat.parse(trimmed);
/*  81 */         return outputFormat.format(date);
/*     */       } 
/*  83 */     } catch (Exception e) {
/*  84 */       throw new Exception("Erreur de parse pour valeur de filtre inserer: " + trimmed);
/*     */     } 
/*     */     
/*  87 */     return null;
/*     */   }
/*     */   
/*     */   public static boolean isDateColumn(String columnName) {
/*  91 */     if (columnName == null) return false; 
/*  92 */     String colName = columnName.toLowerCase();
/*  93 */     return (colName.contains("date") || colName
/*  94 */       .contains("daty") || colName
/*  95 */       .equals("dt") || colName
/*  96 */       .endsWith("_dt") || colName
/*  97 */       .endsWith("_date") || colName
/*  98 */       .startsWith("date_"));
/*     */   }
/*     */   
/*     */   public boolean isDate() {
/* 102 */     return this.isDate;
/*     */   }
/*     */   
/*     */   public void setDate(boolean date) {
/* 106 */     this.isDate = date;
/*     */   }
/*     */   
/*     */   public boolean isRange() {
/* 110 */     return this.isRange;
/*     */   }
/*     */   
/*     */   public void setRange(boolean range) {
/* 114 */     this.isRange = range;
/*     */   }
/*     */   
/*     */   public String getStartDate() {
/* 118 */     return this.startDate;
/*     */   }
/*     */   
/*     */   public void setStartDate(String startDate) {
/* 122 */     this.startDate = startDate;
/*     */   }
/*     */   
/*     */   public String getEndDate() {
/* 126 */     return this.endDate;
/*     */   }
/*     */   
/*     */   public void setEndDate(String endDate) {
/* 130 */     this.endDate = endDate;
/*     */   }
/*     */   
/*     */   public String getKeywords() {
/* 134 */     return this.keywords;
/*     */   }
/*     */   
/*     */   public void setKeywords(String keywords) {
/* 138 */     this.keywords = keywords;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\DateAutoComplete.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */