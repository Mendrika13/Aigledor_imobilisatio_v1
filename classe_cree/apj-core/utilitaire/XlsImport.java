/*     */ package utilitaire;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.Champ;
/*     */ import bean.ClassEtat;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.io.File;
/*     */ import java.io.InputStream;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.text.NumberFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import org.apache.poi.ss.usermodel.Cell;
/*     */ import org.apache.poi.ss.usermodel.DataFormatter;
/*     */ import org.apache.poi.ss.usermodel.Row;
/*     */ import org.apache.poi.ss.usermodel.Sheet;
/*     */ import org.apache.poi.ss.usermodel.Workbook;
/*     */ import org.apache.poi.ss.usermodel.WorkbookFactory;
/*     */ import user.UserEJBBean;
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
/*     */ public class XlsImport
/*     */ {
/*     */   private static Workbook workbook;
/*     */   private static Sheet sheet;
/*     */   
/*     */   public static void importerAvecId(String fileUrl, ClassMAPTable o) throws Exception {
/*  56 */     Connection conn = null;
/*     */     try {
/*  58 */       conn = (new UtilDB()).GetConn();
/*  59 */       workbook = WorkbookFactory.create(new File(fileUrl));
/*  60 */       sheet = workbook.getSheetAt(0);
/*  61 */       int indice = 1;
/*  62 */       Row row = sheet.getRow(indice);
/*  63 */       while (row != null) {
/*  64 */         int cellNumber = row.getPhysicalNumberOfCells();
/*  65 */         Champ[] listeChamps = ListeColonneTable.getFromListe(o, null);
/*  66 */         if (cellNumber != listeChamps.length - 1) {
/*  67 */           throw new Exception("erreur");
/*     */         }
/*  69 */         for (int co = 0; co < cellNumber; co++) {
/*  70 */           Cell c = row.getCell(co);
/*  71 */           if (listeChamps[co + 1].getTypeJava().equals("java.lang.String")) {
/*  72 */             String valeur = "";
/*     */             try {
/*  74 */               valeur = c.getStringCellValue();
/*  75 */             } catch (Exception ex) {
/*     */               try {
/*  77 */                 valeur = String.valueOf((int)c.getNumericCellValue());
/*  78 */               } catch (Exception e) {
/*  79 */                 valeur = Utilitaire.format(c.getDateCellValue());
/*     */               } 
/*     */             } 
/*  82 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), valeur);
/*  83 */           } else if (listeChamps[co + 1].getTypeJava().equals("int")) {
/*  84 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Integer((int)c.getNumericCellValue()));
/*  85 */           } else if (listeChamps[co + 1].getTypeJava().equals("double")) {
/*  86 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Double(c.getNumericCellValue()));
/*  87 */           } else if (listeChamps[co + 1].getTypeJava().equals("java.sql.Date")) {
/*  88 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Date(c.getDateCellValue().getTime()));
/*     */           } 
/*     */         } 
/*  91 */         o.construirePK(conn);
/*  92 */         o.insertToTable();
/*  93 */         indice++;
/*  94 */         row = sheet.getRow(indice);
/*     */       } 
/*  96 */     } catch (Exception ex) {
/*  97 */       ex.printStackTrace();
/*  98 */       throw new Exception("Erreur lors de l'import du fichier Excel");
/*     */     } finally {
/* 100 */       if (conn != null) {
/* 101 */         conn.close();
/*     */       }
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
/*     */   public static void importerTous(String fileUrl, ClassMAPTable o) throws Exception {
/*     */     try {
/* 115 */       workbook = WorkbookFactory.create(new File(fileUrl));
/* 116 */       sheet = workbook.getSheetAt(0);
/* 117 */       int indice = 1;
/* 118 */       Row row = sheet.getRow(indice);
/* 119 */       while (row != null) {
/* 120 */         int cellNumber = row.getPhysicalNumberOfCells();
/* 121 */         Champ[] listeChamps = ListeColonneTable.getFromListe(o, null);
/* 122 */         if (cellNumber != listeChamps.length) {
/* 123 */           throw new Exception("erreur");
/*     */         }
/* 125 */         for (int co = 0; co < cellNumber; co++) {
/* 126 */           Cell c = row.getCell(co);
/* 127 */           if (listeChamps[co].getTypeJava().equals("java.lang.String")) {
/* 128 */             String valeur = "";
/*     */             try {
/* 130 */               valeur = c.getStringCellValue();
/* 131 */             } catch (Exception ex) {
/*     */               try {
/* 133 */                 valeur = String.valueOf((int)c.getNumericCellValue());
/* 134 */               } catch (Exception e) {
/* 135 */                 valeur = Utilitaire.format(c.getDateCellValue());
/*     */               } 
/*     */             } 
/* 138 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), valeur);
/* 139 */           } else if (listeChamps[co].getTypeJava().equals("int")) {
/* 140 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Integer((int)c.getNumericCellValue()));
/* 141 */           } else if (listeChamps[co].getTypeJava().equals("double")) {
/* 142 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Double(c.getNumericCellValue()));
/* 143 */           } else if (listeChamps[co].getTypeJava().equals("java.sql.Date")) {
/* 144 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Date(c.getDateCellValue().getTime()));
/*     */           } 
/*     */         } 
/* 147 */         o.insertToTable();
/* 148 */         indice++;
/* 149 */         row = sheet.getRow(indice);
/*     */       } 
/* 151 */     } catch (Exception ex) {
/* 152 */       ex.printStackTrace();
/* 153 */       throw new Exception("Erreur lors de l'import du fichier Excel");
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
/*     */   public static void importerAvecId(String fileUrl, ClassMAPTable o, String sheetAt) throws Exception {
/*     */     try {
/* 166 */       Connection conn = (new UtilDB()).GetConn();
/* 167 */       workbook = WorkbookFactory.create(new File(fileUrl));
/* 168 */       sheet = workbook.getSheet(sheetAt);
/* 169 */       int indice = 1;
/* 170 */       Row row = sheet.getRow(indice);
/* 171 */       while (row != null) {
/* 172 */         int cellNumber = row.getPhysicalNumberOfCells();
/* 173 */         Champ[] listeChamps = ListeColonneTable.getFromListe(o, null);
/* 174 */         if (cellNumber != listeChamps.length - 1) {
/* 175 */           throw new Exception("erreur");
/*     */         }
/* 177 */         for (int co = 0; co < cellNumber; co++) {
/* 178 */           Cell c = row.getCell(co);
/* 179 */           if (listeChamps[co + 1].getTypeJava().equals("java.lang.String")) {
/* 180 */             String valeur = "";
/*     */             try {
/* 182 */               valeur = c.getStringCellValue();
/* 183 */             } catch (Exception ex) {
/*     */               try {
/* 185 */                 valeur = String.valueOf((int)c.getNumericCellValue());
/* 186 */               } catch (Exception e) {
/* 187 */                 valeur = Utilitaire.format(c.getDateCellValue());
/*     */               } 
/*     */             } 
/* 190 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), valeur);
/* 191 */           } else if (listeChamps[co + 1].getTypeJava().equals("int")) {
/* 192 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Integer((int)c.getNumericCellValue()));
/* 193 */           } else if (listeChamps[co + 1].getTypeJava().equals("double")) {
/* 194 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Double(c.getNumericCellValue()));
/* 195 */           } else if (listeChamps[co + 1].getTypeJava().equals("java.sql.Date")) {
/* 196 */             CGenUtil.setValChamp(o, listeChamps[co + 1].getNomClasse(), new Date(c.getDateCellValue().getTime()));
/*     */           } 
/*     */         } 
/* 199 */         o.construirePK(conn);
/* 200 */         o.insertToTable();
/* 201 */         indice++;
/* 202 */         row = sheet.getRow(indice);
/*     */       } 
/* 204 */     } catch (Exception ex) {
/* 205 */       ex.printStackTrace();
/* 206 */       throw new Exception("Erreur lors de l'import du fichier Excel");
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
/*     */   public static void importerTous(String fileUrl, ClassMAPTable o, String sheetAt) throws Exception {
/*     */     try {
/* 219 */       workbook = WorkbookFactory.create(new File(fileUrl));
/* 220 */       sheet = workbook.getSheet(sheetAt);
/* 221 */       int indice = 1;
/* 222 */       Row row = sheet.getRow(indice);
/* 223 */       while (row != null) {
/* 224 */         int cellNumber = row.getPhysicalNumberOfCells();
/* 225 */         Champ[] listeChamps = ListeColonneTable.getFromListe(o, null);
/* 226 */         if (cellNumber != listeChamps.length) {
/* 227 */           throw new Exception("erreur");
/*     */         }
/* 229 */         for (int co = 0; co < cellNumber; co++) {
/* 230 */           Cell c = row.getCell(co);
/* 231 */           if (listeChamps[co].getTypeJava().equals("java.lang.String")) {
/* 232 */             String valeur = "";
/*     */             try {
/* 234 */               valeur = c.getStringCellValue();
/* 235 */             } catch (Exception ex) {
/*     */               try {
/* 237 */                 valeur = String.valueOf((int)c.getNumericCellValue());
/* 238 */               } catch (Exception e) {
/* 239 */                 valeur = Utilitaire.format(c.getDateCellValue());
/*     */               } 
/*     */             } 
/* 242 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), valeur);
/* 243 */           } else if (listeChamps[co].getTypeJava().equals("int")) {
/* 244 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Integer((int)c.getNumericCellValue()));
/* 245 */           } else if (listeChamps[co].getTypeJava().equals("double")) {
/* 246 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Double(c.getNumericCellValue()));
/* 247 */           } else if (listeChamps[co].getTypeJava().equals("java.sql.Date")) {
/* 248 */             CGenUtil.setValChamp(o, listeChamps[co].getNomClasse(), new Date(c.getDateCellValue().getTime()));
/*     */           } 
/*     */         } 
/* 251 */         o.insertToTable();
/* 252 */         indice++;
/* 253 */         row = sheet.getRow(indice);
/*     */       } 
/* 255 */     } catch (Exception ex) {
/* 256 */       ex.printStackTrace();
/* 257 */       throw new Exception("Erreur lors de l'import du fichier Excel");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isRowEmpty(Row row) {
/* 263 */     if (row == null) return true; 
/* 264 */     for (Cell cell : row) {
/* 265 */       if (cell != null) {
/* 266 */         String value = (new DataFormatter()).formatCellValue(cell).trim();
/* 267 */         if (!value.isEmpty()) {
/* 268 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/* 272 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ClassMAPTable[] toObjectFlexible(String fileUrl, ClassMAPTable o) throws Exception {
/* 283 */     ArrayList<ClassMAPTable> ob = new ArrayList<>();
/* 284 */     Field[] fields = o.getFieldList();
/*     */     
/* 286 */     Workbook workbook = WorkbookFactory.create(new File(fileUrl));
/* 287 */     Sheet sheet = workbook.getSheetAt(0);
/*     */     
/* 289 */     Row headerRow = sheet.getRow(0);
/* 290 */     Map<String, Integer> columnIndexByFieldName = new HashMap<>();
/*     */     
/* 292 */     for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
/* 293 */       Cell cell = headerRow.getCell(i);
/* 294 */       if (cell != null) {
/* 295 */         String header = cell.getStringCellValue().trim();
/* 296 */         columnIndexByFieldName.put(header.toLowerCase(), Integer.valueOf(i));
/*     */       } 
/*     */     } 
/*     */     
/* 300 */     DataFormatter formatter = new DataFormatter();
/* 301 */     NumberFormat nf = NumberFormat.getInstance(Locale.FRANCE);
/*     */     
/* 303 */     for (int rowIndex = 1; rowIndex < sheet.getLastRowNum(); rowIndex++) {
/* 304 */       Row row = sheet.getRow(rowIndex);
/* 305 */       if (!isRowEmpty(row)) {
/*     */         
/* 307 */         ClassMAPTable obj = o.getClass().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
/*     */         
/* 309 */         for (Field field : fields) {
/* 310 */           String fieldName = field.getName();
/* 311 */           Integer colIndex = columnIndexByFieldName.get(fieldName.toLowerCase());
/*     */           
/* 313 */           if (colIndex != null) {
/*     */             
/* 315 */             Cell cell = row.getCell(colIndex.intValue());
/* 316 */             if (cell != null)
/*     */               
/*     */               try {
/*     */                 
/* 320 */                 DataFormatter formatterr = new DataFormatter();
/* 321 */                 String stringValue = formatterr.formatCellValue(cell).trim();
/*     */ 
/*     */                 
/* 324 */                 Object finalValue = null;
/*     */                 
/* 326 */                 if (field.getType().equals(String.class)) {
/* 327 */                   finalValue = stringValue;
/*     */                 }
/* 329 */                 else if (field.getType().equals(int.class) || field.getType().equals(Integer.class)) {
/*     */                   
/* 331 */                   String cleaned = stringValue.replace(",", ".").replaceAll("[^0-9.-]", "").replace("-", "");
/* 332 */                   finalValue = cleaned.isEmpty() ? null : Integer.valueOf(Integer.parseInt(cleaned.split("\\.")[0]));
/*     */                 }
/* 334 */                 else if (field.getType().equals(double.class) || field.getType().equals(Double.class)) {
/*     */                   
/* 336 */                   String cleaned = stringValue.replace(",", ".").replaceAll("[^0-9.-]", "").replace("-", "");
/* 337 */                   finalValue = cleaned.isEmpty() ? null : Double.valueOf(Double.parseDouble(cleaned));
/*     */                 }
/* 339 */                 else if (field.getType().equals(Date.class)) {
/* 340 */                   if (!stringValue.isEmpty()) {
/* 341 */                     Date daty = Date.valueOf(stringValue);
/* 342 */                     finalValue = daty;
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 346 */                   finalValue = stringValue;
/*     */                 } 
/*     */ 
/*     */                 
/* 350 */                 if (finalValue != null) {
/* 351 */                   CGenUtil.setValChamp(obj, field, finalValue);
/*     */                 }
/*     */               }
/* 354 */               catch (Exception e) {
/* 355 */                 e.printStackTrace();
/* 356 */                 throw new Exception("Error processing field: " + fieldName + " - " + e.getMessage());
/*     */               }  
/*     */           } 
/*     */         } 
/* 360 */         ob.add(obj);
/*     */       } 
/* 362 */     }  return ob.<ClassMAPTable>toArray(new ClassMAPTable[0]);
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
/*     */   public static ClassMAPTable[] toObject(String fileUrl, ClassMAPTable o) throws Exception {
/* 442 */     ClassMAPTable[] rst = null;
/* 443 */     ArrayList<Object> ob = new ArrayList();
/* 444 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 446 */     Field[] champs = c.getDeclaredFields();
/*     */     
/* 448 */     workbook = WorkbookFactory.create(new File(fileUrl));
/* 449 */     sheet = workbook.getSheetAt(0);
/* 450 */     int indice = 1;
/* 451 */     Row row = sheet.getRow(indice);
/* 452 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 453 */     int ind = 0;
/* 454 */     while (row != null) {
/* 455 */       Object obj = c.newInstance();
/* 456 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 457 */       Object value = null;
/* 458 */       if (cellNumber != champs.length) {
/* 459 */         throw new Exception("erreur import, colonnes non synchronisï¿½s");
/*     */       }
/* 461 */       for (int co = 0; co < champs.length; co++) {
/* 462 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 463 */         if (champs[co].getType().getName().contains("String")) {
/*     */           try {
/* 465 */             method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 466 */           } catch (Exception e) {
/*     */             try {
/* 468 */               method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getNumericCellValue()) });
/* 469 */             } catch (Exception exp) {
/*     */               try {
/* 471 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 472 */               } catch (Exception excep) {
/* 473 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */               }
/*     */             
/*     */             } 
/*     */           } 
/* 478 */         } else if (champs[co].getType().getName().contains("int")) {
/* 479 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 480 */         } else if (champs[co].getType().getName().contains("double")) {
/* 481 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 482 */         } else if (champs[co].getType().getName().contains("Date")) {
/* 483 */           method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */         } 
/*     */       } 
/* 486 */       ob.add(obj);
/* 487 */       ind++;
/* 488 */       indice++;
/* 489 */       row = sheet.getRow(indice);
/*     */     } 
/* 491 */     rst = (ClassMAPTable[])ob.toArray();
/* 492 */     return rst;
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
/*     */   public static Object[] toObject(InputStream is, ClassMAPTable o) throws Exception {
/* 504 */     ClassMAPTable[] rst = null;
/* 505 */     ArrayList<Object> ob = new ArrayList();
/* 506 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 508 */     Field[] champs = c.getDeclaredFields();
/*     */     
/* 510 */     workbook = WorkbookFactory.create(is);
/* 511 */     sheet = workbook.getSheetAt(0);
/* 512 */     int indice = 0;
/* 513 */     Row row = sheet.getRow(indice);
/* 514 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 515 */     int ind = 0;
/* 516 */     while (row != null) {
/* 517 */       Object obj = c.newInstance();
/* 518 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 519 */       Object value = null;
/* 520 */       System.out.println("CELL : " + cellNumber + " et CHAMPS : " + champs.length);
/* 521 */       for (int co = 0; co < cellNumber; co++) {
/* 522 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 523 */         System.out.println("value : " + row.getCell(co));
/* 524 */         if (champs[co].getType().getName().contains("String")) {
/*     */           try {
/* 526 */             method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 527 */           } catch (Exception e) {
/*     */             try {
/* 529 */               String stringToPut = String.valueOf(row.getCell(co).getNumericCellValue());
/* 530 */               if ((stringToPut.split(".")).length > 1 && Double.valueOf(stringToPut.split(".")[1]).doubleValue() > 0.0D) {
/* 531 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getNumericCellValue()) });
/*     */               } else {
/* 533 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/*     */               } 
/* 535 */             } catch (Exception exp) {
/*     */               try {
/* 537 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 538 */               } catch (Exception excep) {
/* 539 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */               }
/*     */             
/*     */             } 
/*     */           } 
/* 544 */         } else if (champs[co].getType().getName().contains("int")) {
/* 545 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 546 */         } else if (champs[co].getType().getName().contains("double")) {
/*     */           try {
/* 548 */             if (row.getCell(co).getStringCellValue() != null && !row.getCell(co).getStringCellValue().equals("") && row.getCell(co).getStringCellValue().contains(".")) {
/* 549 */               String valeur = row.getCell(co).getStringCellValue();
/* 550 */               if ("".equals(valeur)) {
/* 551 */                 valeur = "0.0";
/*     */               }
/* 553 */               System.out.println("valeur = " + valeur);
/* 554 */               method.invoke(obj, new Object[] { Double.valueOf(valeur) });
/*     */             } 
/* 556 */           } catch (Exception e) {
/* 557 */             method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/*     */           } 
/* 559 */         } else if (champs[co].getType().getName().contains("Date")) {
/* 560 */           method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */         } 
/*     */       } 
/* 563 */       ob.add(obj);
/* 564 */       ind++;
/* 565 */       indice++;
/* 566 */       row = sheet.getRow(indice);
/*     */     } 
/* 568 */     return ob.toArray();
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
/*     */   public static Object[] toObject(InputStream is, ClassMAPTable o, int ligneDebut) throws Exception {
/* 581 */     ClassMAPTable[] rst = null;
/* 582 */     ArrayList<Object> ob = new ArrayList();
/* 583 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 585 */     Field[] champs = c.getDeclaredFields();
/*     */     
/* 587 */     workbook = WorkbookFactory.create(is);
/* 588 */     sheet = workbook.getSheetAt(0);
/* 589 */     int indice = 0;
/* 590 */     Row row = sheet.getRow(indice);
/* 591 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 592 */     int ind = 0;
/* 593 */     while (row != null) {
/* 594 */       Object obj = c.newInstance();
/* 595 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 596 */       Object value = null;
/* 597 */       if (cellNumber != champs.length) {
/* 598 */         throw new Exception("erreur import, colonnes non synchronisï¿½s");
/*     */       }
/* 600 */       for (int co = 0; co < champs.length; co++) {
/* 601 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 602 */         if (champs[co].getType().getName().contains("String")) {
/*     */           try {
/* 604 */             method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 605 */           } catch (Exception e) {
/*     */             try {
/* 607 */               method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 608 */             } catch (Exception exp) {
/* 609 */               method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */             } 
/*     */           } 
/* 612 */         } else if (champs[co].getType().getName().contains("nteger")) {
/* 613 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 614 */         } else if (champs[co].getType().getName().contains("double")) {
/* 615 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 616 */         } else if (champs[co].getType().getName().contains("Date")) {
/* 617 */           method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */         } 
/*     */       } 
/* 620 */       ob.add(obj);
/* 621 */       ind++;
/* 622 */       indice++;
/* 623 */       row = sheet.getRow(indice);
/*     */     } 
/* 625 */     return ob.toArray();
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
/*     */   public static ClassEtat[] importClassEtatUser(InputStream is, ClassEtat o) throws Exception {
/* 638 */     ClassEtat[] rst = null;
/* 639 */     UserEJBBean u = new UserEJBBean();
/* 640 */     String user = u.getUser().getTuppleID();
/* 641 */     int etat = 1;
/* 642 */     ArrayList<ClassEtat> ob = new ArrayList<>();
/* 643 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 645 */     Field[] champs = c.getDeclaredFields();
/* 646 */     workbook = WorkbookFactory.create(is);
/* 647 */     sheet = workbook.getSheetAt(0);
/* 648 */     int indice = 0;
/* 649 */     Row row = sheet.getRow(indice);
/* 650 */     rst = new ClassEtat[sheet.getPhysicalNumberOfRows() - 1];
/* 651 */     int ind = 0;
/* 652 */     while (row != null) {
/* 653 */       Object obj = c.newInstance();
/* 654 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 655 */       Object value = null;
/* 656 */       if (cellNumber != champs.length || cellNumber + 2 != champs.length) {
/* 657 */         throw new Exception("erreur import, colonnes non synchronisï¿½s");
/*     */       }
/* 659 */       for (int co = 0; co < champs.length; co++) {
/* 660 */         if (champs[co].getName().compareToIgnoreCase("etat") != 0 && champs[co].getName().compareToIgnoreCase("iduser") != 0) {
/*     */ 
/*     */           
/* 663 */           Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 664 */           if (champs[co].getType().getName().contains("String")) {
/*     */             try {
/* 666 */               method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 667 */             } catch (Exception e) {
/*     */               try {
/* 669 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 670 */               } catch (Exception exp) {
/* 671 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */               } 
/*     */             } 
/* 674 */           } else if (champs[co].getType().getName().contains("Integer")) {
/* 675 */             method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 676 */           } else if (champs[co].getType().getName().contains("Double")) {
/* 677 */             method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 678 */           } else if (champs[co].getType().getName().contains("Date")) {
/* 679 */             method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */           } 
/*     */         } 
/* 682 */       }  ClassEtat cEtat = (ClassEtat)obj;
/* 683 */       cEtat.setEtat(etat);
/* 684 */       cEtat.setIduser(user);
/* 685 */       ob.add(cEtat);
/* 686 */       ind++;
/* 687 */       indice++;
/* 688 */       row = sheet.getRow(indice);
/*     */     } 
/* 690 */     return rst;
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
/*     */   
/*     */   public static Object[] toObjectChamp(InputStream is, ClassMAPTable o) throws Exception {
/* 705 */     ClassMAPTable[] rst = null;
/* 706 */     ArrayList<Object> ob = new ArrayList();
/* 707 */     Class<?> c = Class.forName(o.getClassName());
/*     */ 
/*     */     
/* 710 */     workbook = WorkbookFactory.create(is);
/* 711 */     sheet = workbook.getSheetAt(0);
/* 712 */     int indice = 1;
/* 713 */     Row row = sheet.getRow(indice);
/* 714 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 715 */     int ind = 0;
/*     */     
/* 717 */     Row tmp = sheet.getRow(0);
/* 718 */     int dim = tmp.getPhysicalNumberOfCells();
/* 719 */     String[] lsName = new String[dim];
/* 720 */     Field[] champs = new Field[dim];
/*     */     
/* 722 */     for (int i = 0; i < dim; i++) {
/* 723 */       System.out.println("Champ ---->" + tmp.getCell(i).getStringCellValue());
/* 724 */       lsName[i] = tmp.getCell(i).getStringCellValue() + "";
/* 725 */       champs[i] = c.getDeclaredField(tmp.getCell(i).getStringCellValue());
/*     */     } 
/* 727 */     while (row != null) {
/* 728 */       System.out.println("indice ------>" + indice);
/* 729 */       Object obj = c.newInstance();
/* 730 */       Object value = null;
/* 731 */       for (int co = 0; co < dim; co++) {
/* 732 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 733 */         if (champs[co].getType().getName().contains("String")) {
/*     */           try {
/* 735 */             method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 736 */           } catch (Exception e) {
/*     */             try {
/* 738 */               method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 739 */             } catch (Exception exp) {
/* 740 */               method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */             } 
/*     */           } 
/* 743 */         } else if (champs[co].getType().getName().contains("nteger")) {
/* 744 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 745 */         } else if (champs[co].getType().getName().contains("double")) {
/* 746 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 747 */         } else if (champs[co].getType().getName().contains("Date")) {
/* 748 */           method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */         } 
/*     */       } 
/* 751 */       ob.add(obj);
/* 752 */       ind++;
/* 753 */       indice++;
/* 754 */       row = sheet.getRow(indice);
/*     */     } 
/* 756 */     return ob.toArray();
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
/*     */   public static Object[] toObjectChampAnnonce(InputStream is, ClassMAPTable o) throws Exception {
/* 768 */     ClassMAPTable[] rst = null;
/* 769 */     ArrayList<Object> ob = new ArrayList();
/* 770 */     Class<?> c = Class.forName(o.getClassName());
/*     */ 
/*     */     
/* 773 */     workbook = WorkbookFactory.create(is);
/* 774 */     sheet = workbook.getSheetAt(0);
/* 775 */     int indice = 1;
/* 776 */     Row row = sheet.getRow(indice);
/* 777 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 778 */     int ind = 0;
/*     */     
/* 780 */     Row tmp = sheet.getRow(0);
/* 781 */     int dim = tmp.getPhysicalNumberOfCells();
/* 782 */     String[] lsName = new String[dim];
/* 783 */     Field[] champs = new Field[dim];
/*     */     
/* 785 */     for (int i = 0; i < dim; i++) {
/* 786 */       lsName[i] = tmp.getCell(i).getStringCellValue() + "";
/* 787 */       champs[i] = c.getDeclaredField(tmp.getCell(i).getStringCellValue());
/*     */     } 
/* 789 */     while (row != null) {
/* 790 */       Object obj = c.newInstance();
/* 791 */       Object value = null;
/* 792 */       for (int co = 0; co < dim; co++) {
/* 793 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 794 */         if (row.getCell(co) != null && row.getCell(co).getCellType() != 3)
/*     */         {
/* 796 */           if (champs[co].getType().getName().contains("String")) {
/*     */             try {
/* 798 */               if (!row.getCell(co).getStringCellValue().isEmpty()) {
/* 799 */                 method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/*     */               } else {
/*     */                 
/* 802 */                 System.out.println(" stringgg : " + champs[co].getName());
/*     */               } 
/* 804 */             } catch (Exception e) {
/*     */               try {
/* 806 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 807 */               } catch (Exception exp) {
/* 808 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */               } 
/*     */             } 
/* 811 */           } else if (champs[co].getType().getName().contains("nt")) {
/* 812 */             int val = 0;
/* 813 */             if (row.getCell(co).getCellType() == 0) { val = (int)row.getCell(co).getNumericCellValue(); }
/* 814 */             else { val = Utilitaire.stringToInt(row.getCell(co).getStringCellValue()); }
/* 815 */              method.invoke(obj, new Object[] { Integer.valueOf(val) });
/* 816 */           } else if (champs[co].getType().getName().contains("ouble")) {
/* 817 */             double val = 0.0D;
/* 818 */             if (row.getCell(co).getCellType() == 0) { val = row.getCell(co).getNumericCellValue(); }
/* 819 */             else { val = Utilitaire.stringToDouble(row.getCell(co).getStringCellValue()); }
/* 820 */              method.invoke(obj, new Object[] { Double.valueOf(val) });
/* 821 */           } else if (champs[co].getType().getName().contains("ate")) {
/*     */             
/* 823 */             method.invoke(obj, new Object[] { Utilitaire.stringDate(row.getCell(co).getStringCellValue()) });
/*     */           } 
/*     */         }
/*     */       } 
/* 827 */       ob.add(obj);
/* 828 */       ind++;
/* 829 */       indice++;
/* 830 */       row = sheet.getRow(indice);
/*     */     } 
/* 832 */     return ob.toArray();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object[] toObject2(InputStream is, ClassMAPTable o) throws Exception {
/* 843 */     ClassMAPTable[] rst = null;
/* 844 */     ArrayList<Object> ob = new ArrayList();
/* 845 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 847 */     Field[] champs = c.getDeclaredFields();
/*     */     
/* 849 */     workbook = WorkbookFactory.create(is);
/* 850 */     sheet = workbook.getSheetAt(0);
/* 851 */     int indice = 0;
/* 852 */     Row row = sheet.getRow(indice);
/* 853 */     rst = new ClassMAPTable[sheet.getPhysicalNumberOfRows() - 1];
/* 854 */     int ind = 1;
/* 855 */     indice++;
/* 856 */     row = sheet.getRow(indice);
/* 857 */     while (row != null) {
/* 858 */       Object obj = c.newInstance();
/* 859 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 860 */       Object value = null;
/* 861 */       int nbRowInvalid = 0; int co;
/* 862 */       for (co = 0; co < cellNumber; co++) {
/* 863 */         if (row.getCell(co) == null || row.getCell(co).getCellType() == 3 || row.getCell(co).toString().trim().compareTo("") == 0) {
/* 864 */           nbRowInvalid++;
/*     */         }
/*     */       } 
/* 867 */       if (nbRowInvalid >= cellNumber) {
/*     */         break;
/*     */       }
/* 870 */       for (co = 0; co < champs.length; co++) {
/* 871 */         System.out.println("------------------" + co);
/* 872 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/*     */         
/* 874 */         if (champs[co].getType().getName().contains("String")) {
/*     */           try {
/* 876 */             method.invoke(obj, new Object[] { row.getCell(co, Row.CREATE_NULL_AS_BLANK).getStringCellValue() });
/* 877 */           } catch (Exception e) {
/*     */             try {
/* 879 */               String stringToPut = String.valueOf(row.getCell(co).getNumericCellValue());
/* 880 */               if ((stringToPut.split(".")).length > 1 && Double.valueOf(stringToPut.split(".")[1]).doubleValue() > 0.0D) {
/* 881 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getNumericCellValue()) });
/*     */               } else {
/*     */                 
/* 884 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/*     */               } 
/* 886 */             } catch (Exception exp) {
/*     */               try {
/* 888 */                 method.invoke(obj, new Object[] { String.valueOf((int)row.getCell(co).getNumericCellValue()) });
/*     */               }
/* 890 */               catch (Exception excep) {
/* 891 */                 method.invoke(obj, new Object[] { String.valueOf(row.getCell(co).getDateCellValue()) });
/*     */               }
/*     */             
/*     */             } 
/*     */           } 
/* 896 */         } else if (champs[co].getType().getName().contains("int")) {
/* 897 */           String valeur = row.getCell(co).toString();
/* 898 */           method.invoke(obj, new Object[] { Integer.valueOf((int)Double.parseDouble(valeur)) });
/* 899 */         } else if (champs[co].getType().getName().contains("double")) {
/*     */           try {
/* 901 */             if (row.getCell(co).getStringCellValue() != null && !row.getCell(co).getStringCellValue().equals("") && row.getCell(co).getStringCellValue().contains(".")) {
/* 902 */               String valeur = row.getCell(co).getStringCellValue();
/* 903 */               if ("".equals(valeur)) valeur = "0.0"; 
/* 904 */               System.out.println("valeur = " + valeur);
/* 905 */               method.invoke(obj, new Object[] { Double.valueOf(valeur) });
/*     */             }
/*     */           
/* 908 */           } catch (Exception e) {
/* 909 */             method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/*     */           } 
/* 911 */         } else if (champs[co].getType().getName().contains("Date")) {
/* 912 */           SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
/* 913 */           if (row.getCell(co).getCellType() == 0) {
/* 914 */             format = new SimpleDateFormat("MM/dd/yy");
/*     */           }
/* 916 */           DataFormatter formatter = new DataFormatter();
/* 917 */           String dateString = formatter.formatCellValue(row.getCell(co));
/* 918 */           Date parsed = format.parse(dateString);
/* 919 */           Date sql = new Date(parsed.getTime());
/* 920 */           method.invoke(obj, new Object[] { sql });
/*     */         } 
/*     */       } 
/* 923 */       ob.add(obj);
/* 924 */       ind++;
/* 925 */       indice++;
/* 926 */       row = sheet.getRow(indice);
/*     */     } 
/* 928 */     return ob.toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Object[] genToObject(InputStream is, ClassMAPTable o) throws Exception {
/* 933 */     ArrayList<Object> ob = new ArrayList();
/* 934 */     Class<?> c = Class.forName(o.getClassName());
/*     */     
/* 936 */     Field[] champs = c.getDeclaredFields();
/* 937 */     workbook = WorkbookFactory.create(is);
/* 938 */     sheet = workbook.getSheetAt(0);
/* 939 */     int indice = 1;
/* 940 */     Row row = sheet.getRow(indice);
/*     */     
/* 942 */     int ind = 0;
/* 943 */     while (row != null) {
/* 944 */       Object obj = c.newInstance();
/* 945 */       int cellNumber = row.getPhysicalNumberOfCells();
/* 946 */       Object value = null;
/*     */       
/* 948 */       if (cellNumber != champs.length) {
/* 949 */         if (ind == 0) {
/* 950 */           throw new Exception("erreur import, colonnes non synchronises");
/*     */         }
/* 952 */         ind++;
/* 953 */         indice++;
/*     */         
/* 955 */         row = sheet.getRow(indice);
/*     */         
/*     */         continue;
/*     */       } 
/* 959 */       for (int co = 0; co < champs.length; co++) {
/* 960 */         Method method = obj.getClass().getMethod("set" + Utilitaire.convertDebutMajuscule(champs[co].getName()), new Class[] { champs[co].getType() });
/* 961 */         if (champs[co].getType().getSimpleName().contains("String")) {
/* 962 */           method.invoke(obj, new Object[] { row.getCell(co).getStringCellValue() });
/* 963 */         } else if (champs[co].getType().getSimpleName().compareToIgnoreCase("int") == 0) {
/* 964 */           method.invoke(obj, new Object[] { Integer.valueOf((int)row.getCell(co).getNumericCellValue()) });
/* 965 */         } else if (champs[co].getType().getSimpleName().contains("double")) {
/* 966 */           method.invoke(obj, new Object[] { Double.valueOf(row.getCell(co).getNumericCellValue()) });
/* 967 */         } else if (champs[co].getType().getSimpleName().contains("Date")) {
/* 968 */           method.invoke(obj, new Object[] { new Date(row.getCell(co).getDateCellValue().getTime()) });
/*     */         } 
/*     */       } 
/* 971 */       ob.add(obj);
/* 972 */       ind++;
/* 973 */       indice++;
/* 974 */       row = sheet.getRow(indice);
/*     */     } 
/* 976 */     System.out.println("indice = " + indice);
/* 977 */     return ob.toArray();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\XlsImport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */