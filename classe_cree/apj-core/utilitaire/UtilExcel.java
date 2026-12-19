/*     */ package utilitaire;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import configuration.CynthiaConf;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Date;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Properties;
/*     */ import org.apache.poi.ss.usermodel.Cell;
/*     */ import org.apache.poi.ss.usermodel.Row;
/*     */ import org.apache.poi.ss.usermodel.Sheet;
/*     */ import org.apache.poi.xssf.usermodel.XSSFCell;
/*     */ import org.apache.poi.xssf.usermodel.XSSFRow;
/*     */ import org.apache.poi.xssf.usermodel.XSSFSheet;
/*     */ import org.apache.poi.xssf.usermodel.XSSFWorkbook;
/*     */ import reporting.ReportingCdn;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UtilExcel
/*     */ {
/*     */   static XSSFRow row;
/*  32 */   static Properties prop = CynthiaConf.load();
/*  33 */   static String chemin = prop.getProperty("cdnPDF") + prop.getProperty("cdnDN") + "/";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean checkExist(String fileName) {
/*  41 */     File f = new File(chemin + fileName);
/*     */     
/*  43 */     if (f.exists()) return true; 
/*  44 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int countRowExcel(String file) throws FileNotFoundException, IOException {
/*  54 */     FileInputStream fis = new FileInputStream(new File(chemin + file));
/*     */     
/*  56 */     XSSFWorkbook workbook = new XSSFWorkbook(fis);
/*  57 */     XSSFSheet spreadsheet = workbook.getSheetAt(0);
/*  58 */     Iterator<Row> rowIterator = spreadsheet.iterator();
/*  59 */     int a = 0;
/*  60 */     while (rowIterator.hasNext()) {
/*     */       
/*  62 */       row = (XSSFRow)rowIterator.next();
/*  63 */       a++;
/*     */     } 
/*  65 */     fis.close();
/*  66 */     return a;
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
/*     */   public static void createExcel(String nomfichier, String nomfeuille, String[] entete, ReportingCdn.Fonctionnalite fonctionnalite, List<E> donnee) throws Exception {
/*     */     try {
/*  80 */       XSSFWorkbook workbook = new XSSFWorkbook();
/*  81 */       XSSFSheet spreadsheet = workbook.createSheet(nomfeuille);
/*  82 */       FileOutputStream out = new FileOutputStream(new File(ReportingCdn.cheminReport(fonctionnalite) + nomfichier));
/*  83 */       spreadsheet = workbook.getSheetAt(0);
/*  84 */       int rowid = 0;
/*  85 */       row = spreadsheet.createRow(rowid++);
/*  86 */       int cellid = 0;
/*  87 */       int a = 0;
/*  88 */       while (a < entete.length) {
/*  89 */         XSSFCell xSSFCell = row.createCell(cellid++);
/*  90 */         xSSFCell.setCellValue(entete[a]);
/*  91 */         a++;
/*     */       } 
/*  93 */       for (int i = 0; i < donnee.size(); i++) {
/*  94 */         Field[] fields = donnee.get(i).getClass().getDeclaredFields();
/*  95 */         cellid = 0;
/*  96 */         row = spreadsheet.createRow(rowid++);
/*  97 */         for (int e = 0; e < fields.length; e++) {
/*  98 */           Object o = CGenUtil.getValeurFieldByMethod((ClassMAPTable)donnee.get(i), fields[e]);
/*  99 */           XSSFCell xSSFCell = row.createCell(cellid++);
/* 100 */           if (fields[e].getType().getName().equalsIgnoreCase("java.lang.String")) xSSFCell.setCellValue((String)o); 
/* 101 */           if (fields[e].getType().getName().equalsIgnoreCase("java.sql.Date") && o != null) xSSFCell.setCellValue((Date)o); 
/* 102 */           if (fields[e].getType().getName().equalsIgnoreCase("int")) xSSFCell.setCellValue(((Integer)o).intValue()); 
/* 103 */           if (fields[e].getType().getName().equalsIgnoreCase("double")) xSSFCell.setCellValue(((Double)o).doubleValue()); 
/*     */         } 
/*     */       } 
/* 106 */       workbook.write(out);
/*     */     }
/* 108 */     catch (FileNotFoundException e) {
/* 109 */       e.printStackTrace();
/* 110 */       throw e;
/*     */     } 
/*     */   }
/*     */   public static void createexcel(String nomfichier, String nomfeuille, String[] entete, List donnee) throws Exception {
/* 114 */     createExcel(nomfichier, nomfeuille, entete, ReportingCdn.Fonctionnalite.DN, donnee);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void fromObjectToExcelFlexible(String outputPath, ClassMAPTable[] data) throws Exception {
/* 124 */     if (data == null || data.length == 0)
/*     */       return; 
/* 126 */     Field[] fields = data[0].getFieldList();
/* 127 */     XSSFWorkbook xSSFWorkbook = new XSSFWorkbook();
/* 128 */     Sheet sheet = xSSFWorkbook.createSheet("Export");
/*     */     
/* 130 */     Row headerRow = sheet.createRow(0);
/* 131 */     int col = 0;
/* 132 */     for (Field field : fields) {
/* 133 */       Cell cell = headerRow.createCell(col++);
/* 134 */       cell.setCellValue(field.getName());
/*     */     } 
/*     */     
/* 137 */     SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
/*     */     int i;
/* 139 */     for (i = 0; i < data.length; i++) {
/* 140 */       Object obj = data[i];
/* 141 */       Row row = sheet.createRow(i + 1);
/* 142 */       col = 0;
/*     */       
/* 144 */       for (Field field : fields) {
/* 145 */         field.setAccessible(true);
/* 146 */         Object value = field.get(obj);
/* 147 */         Cell cell = row.createCell(col++);
/*     */         
/* 149 */         if (value == null) {
/* 150 */           cell.setCellValue("");
/* 151 */         } else if (value instanceof String) {
/* 152 */           cell.setCellValue((String)value);
/* 153 */         } else if (value instanceof Number) {
/* 154 */           cell.setCellValue(((Number)value).doubleValue());
/* 155 */         } else if (value instanceof Date) {
/* 156 */           String formatted = sdf.format((Date)value);
/* 157 */           cell.setCellValue(formatted);
/*     */         } else {
/* 159 */           cell.setCellValue(value.toString());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 164 */     for (i = 0; i < fields.length; i++) {
/* 165 */       sheet.autoSizeColumn(i);
/*     */     }
/*     */     
/* 168 */     try (FileOutputStream out = new FileOutputStream(outputPath)) {
/* 169 */       xSSFWorkbook.write(out);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean deleteDirectory(File path) {
/* 179 */     boolean resultat = true;
/* 180 */     if (path.exists()) {
/* 181 */       File[] files = path.listFiles();
/* 182 */       for (int i = 0; i < files.length; i++) {
/* 183 */         if (files[i].isDirectory()) {
/* 184 */           resultat &= deleteDirectory(files[i]);
/*     */         } else {
/*     */           
/* 187 */           resultat &= files[i].delete();
/*     */         } 
/*     */       } 
/*     */     } 
/* 191 */     return resultat;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addrowonexcel(String fichier, XSSFRow rowtoadd) throws Exception {
/*     */     try {
/* 202 */       File file = new File(chemin + fichier);
/* 203 */       FileInputStream fIP = new FileInputStream(file);
/*     */       
/* 205 */       XSSFWorkbook workbook = new XSSFWorkbook(fIP);
/*     */       
/* 207 */       XSSFSheet spreadsheet = workbook.getSheetAt(0);
/* 208 */       Iterator<Row> rowIterator = spreadsheet.iterator();
/* 209 */       int id = 0;
/* 210 */       while (rowIterator.hasNext()) {
/* 211 */         row = (XSSFRow)rowIterator.next();
/* 212 */         id++;
/*     */       } 
/* 214 */       row = spreadsheet.createRow(id);
/* 215 */       Iterator<Cell> cellIterator = rowtoadd.cellIterator();
/* 216 */       int cellid = 0;
/* 217 */       while (cellIterator.hasNext()) {
/* 218 */         Cell cell = cellIterator.next();
/* 219 */         XSSFCell xSSFCell = row.createCell(cellid++);
/* 220 */         switch (cell.getCellType()) {
/*     */           
/*     */           case 0:
/* 223 */             xSSFCell.setCellValue(cell.getNumericCellValue());
/*     */           
/*     */           case 1:
/* 226 */             xSSFCell.setCellValue(cell.getStringCellValue());
/*     */         } 
/*     */       
/*     */       } 
/* 230 */       FileOutputStream out = new FileOutputStream(new File(chemin + fichier));
/* 231 */       workbook.write(out);
/*     */     }
/* 233 */     catch (FileNotFoundException e) {
/* 234 */       e.printStackTrace();
/* 235 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilExcel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */