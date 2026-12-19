/*     */ package importUtils.inputStreamTranslater.imp;
/*     */ 
/*     */ import importUtils.inputStreamTranslater.InputStreamTranslater;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.apache.poi.ss.usermodel.Row;
/*     */ import org.apache.poi.ss.usermodel.Sheet;
/*     */ import org.apache.poi.ss.usermodel.Workbook;
/*     */ import org.apache.poi.ss.usermodel.WorkbookFactory;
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
/*     */ public class XlsTranslater
/*     */   implements InputStreamTranslater
/*     */ {
/*     */   public List<HashMap<String, String>> translate(InputStream inputStream, String[] fields, boolean bool) throws Exception {
/*     */     try {
/*  37 */       Workbook book = WorkbookFactory.create(inputStream);
/*  38 */       Sheet sheet = book.getSheetAt(0);
/*  39 */       int[] numCell = populate(fields);
/*  40 */       int beginIndex = 0;
/*  41 */       List<String> columnValues = getColumnValues(sheet.getRow(0));
/*  42 */       if (isEntete(columnValues, fields) != bool) {
/*  43 */         if (bool) {
/*  44 */           throw new Exception("Il n y a pas d entÃªte");
/*     */         }
/*     */         
/*  47 */         throw new Exception("Il y a des/un entÃªte(s)");
/*     */       } 
/*     */       
/*  50 */       if (bool) {
/*  51 */         numCell = getCorrespondance(columnValues, fields);
/*  52 */         beginIndex = 1;
/*     */       } 
/*  54 */       int totalLigne = sheet.getLastRowNum();
/*  55 */       List<HashMap<String, String>> list = new ArrayList<>();
/*  56 */       for (int i = beginIndex; i <= totalLigne; i++) {
/*  57 */         HashMap<String, String> hash = translate(sheet.getRow(i), fields, numCell);
/*  58 */         list.add(hash);
/*     */       } 
/*  60 */       return list;
/*     */     }
/*  62 */     catch (Exception e) {
/*  63 */       throw e;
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
/*     */   protected HashMap<String, String> translate(Row row, String[] fields, int[] numCell) {
/*  75 */     HashMap<String, String> hash = new HashMap<>();
/*  76 */     for (int y = 0; y < fields.length; y++) {
/*  77 */       if (row.getCell(numCell[y]) != null && row.getCell(numCell[y]).getCellType() != 3) {
/*  78 */         row.getCell(numCell[y]).setCellType(1);
/*  79 */         hash.put(fields[y], row.getCell(numCell[y]).getStringCellValue());
/*     */       
/*     */       }
/*  82 */       else if (row.getCell(numCell[y]) != null && row.getCell(numCell[y]).getCellType() == 3) {
/*  83 */         hash.put(fields[y], "");
/*     */       } 
/*     */     } 
/*  86 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int[] populate(String[] fields) {
/*  95 */     int[] numCell = new int[fields.length];
/*  96 */     for (int i = 0; i < fields.length; i++) {
/*  97 */       numCell[i] = i;
/*     */     }
/*  99 */     return numCell;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isEntete(List<String> columnValues, String[] fields) {
/* 110 */     for (String field : fields) {
/* 111 */       int check = columnValues.indexOf(field.toLowerCase());
/* 112 */       if (check != -1) {
/* 113 */         return true;
/*     */       }
/*     */     } 
/* 116 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int[] getCorrespondance(List<String> columnValues, String[] fields) throws Exception {
/* 127 */     int[] numCell = new int[fields.length];
/* 128 */     for (int i = 0; i < fields.length; i++) {
/* 129 */       numCell[i] = columnValues.indexOf(fields[i].toLowerCase());
/* 130 */       if (numCell[i] < 0) {
/* 131 */         throw new Exception("La colonne " + fields[i] + " n existe pas dans l excel");
/*     */       }
/*     */     } 
/* 134 */     return numCell;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<String> getColumnValues(Row row) {
/* 143 */     List<String> list = new ArrayList<>();
/* 144 */     int column = 0;
/* 145 */     while (row != null && row.getCell(column) != null && row.getCell(column).getCellType() != 3) {
/* 146 */       row.getCell(column).setCellType(1);
/* 147 */       list.add(row.getCell(column).getStringCellValue().toLowerCase());
/* 148 */       column++;
/*     */     } 
/* 150 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\inputStreamTranslater\imp\XlsTranslater.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */