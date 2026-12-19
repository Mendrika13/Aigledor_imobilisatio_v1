/*     */ package reporting.utilitaire;
/*     */ import java.io.FileOutputStream;
/*     */ import org.apache.poi.ss.usermodel.Cell;
/*     */ import org.apache.poi.ss.usermodel.CellStyle;
/*     */ import org.apache.poi.ss.usermodel.Font;
/*     */ import org.apache.poi.ss.usermodel.Row;
/*     */ import org.apache.poi.ss.usermodel.Sheet;
/*     */ import org.apache.poi.xssf.usermodel.XSSFWorkbook;
/*     */ import org.jsoup.nodes.Document;
/*     */ import org.jsoup.nodes.Element;
/*     */ import org.jsoup.select.Elements;
/*     */ 
/*     */ public class ExcelGeneratorUtil {
/*     */   public static void convertHtmlToExcel(String html, String outputFilePath) throws IOException {
/*  15 */     Document doc = Jsoup.parse(html);
/*     */     
/*  17 */     XSSFWorkbook xSSFWorkbook = new XSSFWorkbook();
/*     */     
/*  19 */     CellStyle headerStyle = xSSFWorkbook.createCellStyle();
/*  20 */     Font headerFont = xSSFWorkbook.createFont();
/*  21 */     CellStyle infoStyle = xSSFWorkbook.createCellStyle();
/*  22 */     headerFont.setBold(true);
/*  23 */     headerStyle.setFont(headerFont);
/*     */     
/*  25 */     Elements sections = doc.select("div.crcontent");
/*     */     
/*  27 */     for (Element section : sections) {
/*  28 */       String sheetName = (section.selectFirst("h3") != null) ? section.selectFirst("h3").text() : "SansTitre";
/*  29 */       if (sheetName.length() > 31) sheetName = sheetName.substring(0, 31);
/*     */       
/*  31 */       String originalName = sheetName;
/*  32 */       int counter = 1;
/*  33 */       while (xSSFWorkbook.getSheet(sheetName) != null) {
/*  34 */         sheetName = originalName + "_" + counter++;
/*     */       }
/*     */       
/*  37 */       Sheet sheet = xSSFWorkbook.createSheet(sheetName);
/*  38 */       int rowIndex = 0;
/*     */       
/*  40 */       Element totalTable = section.selectFirst("table.total-table");
/*  41 */       if (totalTable != null) {
/*  42 */         Elements totalRows = totalTable.select("tr");
/*  43 */         for (Element row : totalRows) {
/*  44 */           Row excelRow = sheet.createRow(rowIndex++);
/*  45 */           Elements cols = row.select("td, th");
/*  46 */           for (int i = 0; i < cols.size(); i++) {
/*  47 */             Cell cell = excelRow.createCell(i);
/*  48 */             String value = ((Element)cols.get(i)).text();
/*  49 */             cell.setCellValue(value);
/*  50 */             if (row.select("th").size() > 0) cell.setCellStyle(headerStyle); 
/*     */           } 
/*     */         } 
/*  53 */         rowIndex++;
/*     */       } 
/*     */       
/*  56 */       Element mainTable = section.selectFirst("table.crcontentfille");
/*  57 */       if (mainTable != null) {
/*  58 */         Elements rows = mainTable.select("tr");
/*     */         
/*  60 */         if (rows.isEmpty() || mainTable.select("tbody tr").isEmpty()) {
/*  61 */           Row row = sheet.createRow(rowIndex++);
/*  62 */           Cell cell = row.createCell(0);
/*  63 */           cell.setCellValue("Aucune donnÃ©e disponible");
/*  64 */           cell.setCellStyle(infoStyle); continue;
/*     */         } 
/*  66 */         for (Element row : rows) {
/*  67 */           Row excelRow = sheet.createRow(rowIndex++);
/*  68 */           Elements cols = row.select("th, td");
/*     */           
/*  70 */           for (int i = 0; i < cols.size(); i++) {
/*  71 */             Cell cell = excelRow.createCell(i);
/*  72 */             String value = ((Element)cols.get(i)).text();
/*     */             
/*     */             try {
/*  75 */               double numericValue = Double.parseDouble(value.replace(",", "."));
/*  76 */               cell.setCellValue(numericValue);
/*  77 */             } catch (NumberFormatException e) {
/*  78 */               cell.setCellValue(value);
/*     */             } 
/*     */             
/*  81 */             if (row.select("th").size() > 0) {
/*  82 */               cell.setCellStyle(headerStyle);
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/*  87 */         if (!rows.isEmpty()) {
/*  88 */           int colCount = rows.first().select("th, td").size();
/*  89 */           for (int i = 0; i < colCount; i++) {
/*  90 */             sheet.autoSizeColumn(i);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  97 */     try (FileOutputStream out = new FileOutputStream(outputFilePath)) {
/*  98 */       xSSFWorkbook.write(out);
/*     */     } 
/*     */     
/* 101 */     xSSFWorkbook.close();
/* 102 */     System.out.println("Export HTML â Excel rÃ©ussi : " + outputFilePath);
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reportin\\utilitaire\ExcelGeneratorUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */