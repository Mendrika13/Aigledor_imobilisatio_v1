/*     */ package web.servlet;
/*     */ import affichage.DonneesExport;
/*     */ import affichage.TableauRecherche;
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import com.google.gson.Gson;
/*     */ import com.itextpdf.text.DocListener;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.PageSize;
/*     */ import com.itextpdf.text.html.simpleparser.HTMLWorker;
/*     */ import com.itextpdf.text.pdf.PdfWriter;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.io.StringReader;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.Connection;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.regex.Pattern;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletOutputStream;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.commons.lang3.StringEscapeUtils;
/*     */ import org.apache.poi.ss.usermodel.Cell;
/*     */ import org.apache.poi.ss.usermodel.CellStyle;
/*     */ import org.apache.poi.ss.usermodel.Font;
/*     */ import org.apache.poi.ss.usermodel.Row;
/*     */ import org.apache.poi.ss.usermodel.Sheet;
/*     */ import org.apache.poi.ss.usermodel.Workbook;
/*     */ import org.apache.poi.xssf.streaming.SXSSFWorkbook;
/*     */ import org.apache.poi.xssf.usermodel.XSSFSheet;
/*     */ import org.apache.poi.xssf.usermodel.XSSFWorkbook;
/*     */ import utilitaire.UtilDB;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ @WebServlet(name = "ServletDownload", urlPatterns = {"/download"})
/*     */ public class ServletDownload extends HttpServlet {
/*  42 */   private static final Pattern FORMAT_DATE_TEXTE = Pattern.compile("\\d{2}/\\d{2}/\\d{4}");
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int LIGNES_EN_MEMOIRE = 200;
/*     */ 
/*     */   
/*     */   private static final int PREFETCH_EXPORT = 1000;
/*     */ 
/*     */ 
/*     */   
/*     */   private static int changerPrefetch(Connection connexion, int valeur) {
/*     */     try {
/*  55 */       Class<?> classeOracle = Class.forName("oracle.jdbc.OracleConnection");
/*  56 */       if (connexion != null && connexion.isWrapperFor(classeOracle)) {
/*  57 */         Object oracle = connexion.unwrap(classeOracle);
/*  58 */         int ancienne = ((Integer)classeOracle.getMethod("getDefaultRowPrefetch", new Class[0]).invoke(oracle, new Object[0])).intValue();
/*  59 */         classeOracle.getMethod("setDefaultRowPrefetch", new Class[] { int.class }).invoke(oracle, new Object[] { Integer.valueOf(valeur) });
/*  60 */         return ancienne;
/*     */       } 
/*  62 */     } catch (Throwable throwable) {}
/*     */ 
/*     */     
/*  65 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void fermerConnexion(Connection connexion, int prefetchOrigine) throws SQLException {
/*  72 */     if (connexion == null) {
/*     */       return;
/*     */     }
/*  75 */     if (prefetchOrigine > 0) {
/*  76 */       changerPrefetch(connexion, prefetchOrigine);
/*     */     }
/*  78 */     connexion.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String normalizeDateStringForExcel(String value) {
/*  86 */     if (value == null) return null;
/*     */     
/*  88 */     String trimmed = value.trim();
/*     */     
/*  90 */     if (!FORMAT_DATE_TEXTE.matcher(trimmed).matches()) {
/*  91 */       return value;
/*     */     }
/*     */ 
/*     */     
/*  95 */     SimpleDateFormat in = new SimpleDateFormat("dd/MM/yyyy");
/*  96 */     in.setLenient(false);
/*  97 */     SimpleDateFormat out = new SimpleDateFormat("yyyy-MM-dd");
/*     */     
/*     */     try {
/* 100 */       Date parsed = in.parse(trimmed);
/* 101 */       return out.format(parsed);
/* 102 */     } catch (Exception e) {
/* 103 */       return value;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void doPost(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
/* 109 */     ServletOutputStream servletOutputStream = arg1.getOutputStream();
/* 110 */     processRequest(arg0, arg1);
/*     */     try {
/* 112 */       String ext = arg0.getParameter("ext");
/* 113 */       if (ext == null || ext.trim().isEmpty()) {
/* 114 */         ext = "csv";
/*     */       }
/* 116 */       if ("xls".equalsIgnoreCase(ext)) {
/*     */         return;
/*     */       }
/* 119 */       System.out.println("****** ext " + ext);
/* 120 */       String awhere = arg0.getParameter("awhere");
/* 121 */       if (awhere == null) {
/* 122 */         awhere = "";
/*     */       } else {
/* 124 */         System.out.println("================Tonga ato ilay awhere");
/* 125 */         System.out.println("awhere = " + awhere);
/*     */       } 
/* 127 */       arg1.setContentType("text/plain");
/* 128 */       SimpleDateFormat fd = new SimpleDateFormat("yyyy-MM-dd");
/* 129 */       String d = fd.format(new Date());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       String titre = arg0.getParameter("titre");
/* 138 */       if (titre == null || titre.trim().isEmpty() || "null".equalsIgnoreCase(titre.trim())) {
/* 139 */         titre = arg0.getParameter("nomTable");
/* 140 */         if (titre == null || titre.trim().isEmpty() || "null".equalsIgnoreCase(titre.trim())) {
/* 141 */           titre = "export";
/*     */         }
/*     */       } 
/* 144 */       titre = titre.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
/* 145 */       String fileName = titre + "-" + d + "." + ext;
/* 146 */       arg1.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
/* 147 */       servletOutputStream = arg1.getOutputStream();
/* 148 */       System.out.println("" + fileName);
/*     */       
/* 150 */       String type = arg0.getParameter("donnee");
/* 151 */       if (type == null) {
/* 152 */         type = arg0.getParameter("type");
/*     */       }
/* 154 */       if (type == null) {
/* 155 */         type = "0";
/*     */       }
/*     */       
/* 158 */       String logo = getServletContext().getRealPath(File.separator + "assets" + File.separator + "img" + File.separator + "logo.png");
/*     */ 
/*     */       
/* 161 */       if (type.compareTo("0") == 0) {
/* 162 */         System.out.println("0 : ");
/* 163 */         String htmlStringBasPage = "";
/*     */         
/* 165 */         if (arg0.getParameter("recap") != null && arg0.getParameter("nombreEncours") != null) {
/* 166 */           int nombre = Utilitaire.stringToInt(arg0.getParameter("nombreEncours"));
/* 167 */           double montant = Utilitaire.stringToDouble(arg0.getParameter("recap"));
/* 168 */           htmlStringBasPage = UtilitaireFormat.generateBasPage(nombre, montant);
/*     */         } 
/*     */         
/* 171 */         if (ext.compareToIgnoreCase("pdf") == 0) {
/* 172 */           int estPaysage = 0;
/* 173 */           if ("1".equals(arg0.getParameter("landscape"))) {
/* 174 */             estPaysage = 1;
/*     */           }
/* 176 */           arg1.setContentType("application/pdf");
/* 177 */           arg1.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
/*     */           
/* 179 */           String htmlStringEntete = UtilitaireFormat.generateEntete(titre, logo);
/* 180 */           String tableContent = arg0.getParameter("table");
/* 181 */           if (tableContent != null) {
/* 182 */             htmlStringEntete = htmlStringEntete + tableContent.replace('*', '"').replaceAll(" ", " ");
/*     */           }
/* 184 */           String fullHtml = htmlStringEntete + htmlStringBasPage + "</body></html>";
/* 185 */           fullHtml = fullHtml.replaceAll("(?is)<style.*?>.*?</style>", "");
/*     */           
/* 187 */           Document document = null;
/* 188 */           if (estPaysage == 1) {
/* 189 */             document = new Document(PageSize.A4.rotate(), 20.0F, 20.0F, 20.0F, 20.0F);
/*     */           } else {
/* 191 */             document = new Document(PageSize.A4, 20.0F, 20.0F, 20.0F, 20.0F);
/*     */           } 
/*     */           
/* 194 */           ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */           try {
/* 196 */             PdfWriter.getInstance(document, baos);
/* 197 */             document.open();
/* 198 */             HTMLWorker htmlWorker = new HTMLWorker((DocListener)document);
/* 199 */             htmlWorker.parse(new StringReader(fullHtml));
/* 200 */             document.close();
/* 201 */           } catch (Exception e) {
/* 202 */             e.printStackTrace();
/*     */           } 
/*     */           
/* 205 */           System.out.println("PDF Created!");
/* 206 */           arg1.setContentLength(baos.size());
/* 207 */           baos.writeTo((OutputStream)servletOutputStream);
/* 208 */           servletOutputStream.flush();
/* 209 */         } else if (ext.compareToIgnoreCase("csv") == 0) {
/* 210 */           arg1.setContentType("text/csv; charset=UTF-8");
/* 211 */           String donnee = arg0.getParameter(ext);
/* 212 */           if (donnee != null) {
/* 213 */             servletOutputStream.write(donnee.replace('*', '"').replaceAll(" ", " ").getBytes());
/*     */           }
/* 215 */         } else if (ext.compareToIgnoreCase("xml") == 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 223 */           arg1.setContentType("text/xml; charset=UTF-8");
/* 224 */           String donnee = arg0.getParameter(ext);
/* 225 */           if (donnee != null) {
/* 226 */             donnee = donnee.replace('*', '"').replaceAll(" ", " ");
/* 227 */             if (donnee.startsWith("null")) {
/* 228 */               donnee = donnee.substring(4).trim();
/*     */             }
/* 230 */             if (donnee.trim().isEmpty()) {
/* 231 */               donnee = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n";
/*     */             }
/* 233 */             servletOutputStream.write(donnee.getBytes("UTF-8"));
/*     */           } 
/*     */         } else {
/* 236 */           String donnee = arg0.getParameter(ext);
/* 237 */           if (donnee != null) {
/* 238 */             servletOutputStream.write(donnee.replace('*', '"').replaceAll(" ", " ").getBytes());
/*     */           }
/*     */         } 
/* 241 */         servletOutputStream.flush();
/*     */       }
/* 243 */       else if (type.compareTo("1") == 0) {
/* 244 */         ClassMAPTable[] c; System.out.println("1 : ");
/*     */         
/* 246 */         String enteteParam = arg0.getParameter("entete");
/* 247 */         String enteteLibelleParam = arg0.getParameter("entetelibelle");
/* 248 */         String[] entete = null;
/* 249 */         String[] entetelibelle = null;
/*     */         
/* 251 */         if (enteteParam != null && !enteteParam.trim().isEmpty()) {
/* 252 */           entete = Utilitaire.split(enteteParam, ";");
/*     */         }
/* 254 */         if (enteteLibelleParam != null && !enteteLibelleParam.trim().isEmpty()) {
/* 255 */           entetelibelle = Utilitaire.split(enteteLibelleParam, ";");
/*     */         }
/*     */ 
/*     */         
/* 259 */         if (entete == null || entete.length == 0) {
/* 260 */           String colExcelParam = arg0.getParameter("colonneExcel");
/* 261 */           if (colExcelParam != null && !colExcelParam.trim().isEmpty()) {
/*     */             try {
/* 263 */               Gson gson = new Gson();
/* 264 */               entete = (String[])gson.fromJson(colExcelParam, String[].class);
/* 265 */             } catch (Exception exception) {}
/*     */           }
/*     */         } 
/* 268 */         if (entetelibelle == null || entetelibelle.length == 0) {
/* 269 */           String libColExcelParam = arg0.getParameter("libColonneExcel");
/* 270 */           if (libColExcelParam != null && !libColExcelParam.trim().isEmpty()) {
/*     */             try {
/* 272 */               Gson gson = new Gson();
/* 273 */               entetelibelle = (String[])gson.fromJson(libColExcelParam, String[].class);
/* 274 */             } catch (Exception exception) {}
/*     */           }
/*     */         } 
/*     */         
/* 278 */         ClassMAPTable o = (ClassMAPTable)arg0.getSession().getAttribute("critere");
/* 279 */         if (o == null && arg0.getParameter("className") != null) {
/* 280 */           String className = arg0.getParameter("className");
/* 281 */           o = (ClassMAPTable)Class.forName(className).newInstance();
/*     */         } 
/* 283 */         if (o != null && arg0.getParameter("nomTable") != null && !arg0.getParameter("nomTable").trim().isEmpty()) {
/* 284 */           o.setNomTable(arg0.getParameter("nomTable"));
/*     */         }
/*     */ 
/*     */         
/* 288 */         if ((entete == null || entete.length == 0) && o != null) {
/* 289 */           Field[] fields = ListeColonneTable.getFieldListeHeritage(o);
/* 290 */           if (fields != null && fields.length > 0) {
/* 291 */             entete = new String[fields.length];
/* 292 */             for (int i = 0; i < fields.length; i++) {
/* 293 */               entete[i] = fields[i].getName();
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 299 */         if (entete != null && (entetelibelle == null || entetelibelle.length != entete.length)) {
/* 300 */           entetelibelle = entete;
/*     */         }
/*     */ 
/*     */         
/* 304 */         DonneesExport donneesPage = DonneesExport.recuperer(arg0.getSession(false), arg0.getParameter("cleExport"));
/*     */         
/* 306 */         if (donneesPage != null && donneesPage.isComplet()) {
/* 307 */           c = donneesPage.getListe();
/*     */         } else {
/* 309 */           Connection connexion = null;
/* 310 */           int prefetchOrigine = -1;
/*     */           try {
/* 312 */             connexion = (new UtilDB()).GetConn();
/* 313 */             prefetchOrigine = changerPrefetch(connexion, 1000);
/* 314 */             c = (ClassMAPTable[])CGenUtil.rechercher(o, null, null, connexion, awhere);
/*     */           } finally {
/* 316 */             fermerConnexion(connexion, prefetchOrigine);
/*     */           } 
/*     */         } 
/* 319 */         if (c == null) {
/* 320 */           c = new ClassMAPTable[0];
/*     */         }
/*     */         
/* 323 */         TableauRecherche tr = new TableauRecherche(c, entete);
/* 324 */         if (entetelibelle != null && entetelibelle.length > 0) {
/* 325 */           tr.setLibelleAffiche(entetelibelle);
/*     */         }
/*     */ 
/*     */         
/* 329 */         String htmlStringBasPage = "";
/* 330 */         if (arg0.getParameter("recap") != null && !arg0.getParameter("recap").trim().isEmpty()) {
/* 331 */           int nombre = (tr.getData() != null) ? (tr.getData()).length : c.length;
/* 332 */           double montant = Utilitaire.stringToDouble(arg0.getParameter("recap"));
/* 333 */           htmlStringBasPage = UtilitaireFormat.generateBasPage(nombre, montant);
/*     */         } 
/*     */         
/* 336 */         if (ext.compareToIgnoreCase("xml") == 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 343 */           arg1.setContentType("text/xml; charset=UTF-8");
/* 344 */           String donnee = tr.makeXmlExport();
/* 345 */           if (donnee == null || donnee.trim().isEmpty()) {
/* 346 */             donnee = "<?xml version=\"1.0\" encoding=\"UTF-8\"?> \r\n <tableau></tableau>\r\n";
/* 347 */           } else if (donnee.startsWith("null")) {
/* 348 */             donnee = donnee.substring(4).trim();
/*     */           } 
/* 350 */           servletOutputStream.write(donnee.getBytes("UTF-8"));
/* 351 */         } else if (ext.compareToIgnoreCase("pdf") == 0) {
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
/* 398 */           int estPaysage = 0;
/* 399 */           if ("1".equals(arg0.getParameter("landscape"))) {
/* 400 */             estPaysage = 1;
/*     */           }
/* 402 */           arg1.setContentType("application/pdf");
/* 403 */           arg1.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
/*     */           
/* 405 */           Document document = null;
/* 406 */           if (estPaysage == 1) {
/* 407 */             document = new Document(PageSize.A4.rotate(), 20.0F, 20.0F, 20.0F, 20.0F);
/*     */           } else {
/* 409 */             document = new Document(PageSize.A4, 20.0F, 20.0F, 20.0F, 20.0F);
/*     */           } 
/*     */           
/* 412 */           ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */           try {
/* 414 */             PdfWriter.getInstance(document, baos);
/* 415 */             document.open();
/*     */             
/* 417 */             String htmlStringEntete = UtilitaireFormat.generateEntete(titre, logo);
/* 418 */             String tableHtml = tr.getHtmlPDF();
/* 419 */             String fullHtml = htmlStringEntete + ((tableHtml != null) ? tableHtml : "") + htmlStringBasPage + "</body></html>";
/* 420 */             fullHtml = fullHtml.replaceAll("(?is)<style.*?>.*?</style>", "");
/*     */             
/* 422 */             HTMLWorker htmlWorker = new HTMLWorker((DocListener)document);
/* 423 */             htmlWorker.parse(new StringReader(fullHtml));
/*     */             
/* 425 */             document.close();
/* 426 */           } catch (Exception e) {
/* 427 */             e.printStackTrace();
/*     */           } 
/*     */           
/* 430 */           System.out.println("PDF Created!");
/* 431 */           arg1.setContentLength(baos.size());
/* 432 */           baos.writeTo((OutputStream)servletOutputStream);
/* 433 */           servletOutputStream.flush();
/* 434 */         } else if (ext.compareToIgnoreCase("csv") == 0) {
/* 435 */           arg1.setContentType("text/csv; charset=UTF-8");
/* 436 */           String csv = tr.makeCsvExport();
/* 437 */           if (csv != null) {
/* 438 */             servletOutputStream.write(csv.getBytes());
/*     */           }
/*     */         } 
/* 441 */         servletOutputStream.flush();
/*     */       } 
/* 443 */     } catch (Exception e) {
/* 444 */       e.printStackTrace();
/*     */     } finally {
/* 446 */       servletOutputStream.close();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void doGet(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
/* 468 */     doPost(arg0, arg1);
/*     */   }
/*     */   
/*     */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) {
/*     */     try {
/* 473 */       String ext = request.getParameter("ext");
/* 474 */       if (ext.equalsIgnoreCase("xls")) {
/* 475 */         exporterExcel(request, response);
/*     */       }
/* 477 */     } catch (Exception var4) {
/* 478 */       var4.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private CellStyle getHeaderStyle(Workbook workbook) {
/* 484 */     CellStyle headerStyle = workbook.createCellStyle();
/* 485 */     Font boldFont = workbook.createFont();
/*     */     
/* 487 */     boldFont.setBoldweight((short)700);
/* 488 */     headerStyle.setFont(boldFont);
/* 489 */     headerStyle.setBorderTop((short)1);
/* 490 */     headerStyle.setBorderBottom((short)1);
/* 491 */     headerStyle.setBorderLeft((short)1);
/* 492 */     headerStyle.setBorderRight((short)1);
/* 493 */     return headerStyle;
/*     */   }
/*     */   
/*     */   public CellStyle getDataStyle(Workbook workbook) {
/* 497 */     CellStyle dataStyle = workbook.createCellStyle();
/* 498 */     dataStyle.setBorderTop((short)1);
/* 499 */     dataStyle.setBorderBottom((short)1);
/* 500 */     dataStyle.setBorderLeft((short)1);
/* 501 */     dataStyle.setBorderRight((short)1);
/* 502 */     return dataStyle;
/*     */   }
/*     */   
/*     */   public CellStyle getTitleStyle(Workbook workbook) {
/* 506 */     CellStyle titleStyle = workbook.createCellStyle();
/* 507 */     Font titleFont = workbook.createFont();
/*     */     
/* 509 */     titleFont.setBoldweight((short)700);
/* 510 */     titleFont.setFontHeightInPoints((short)12);
/* 511 */     titleStyle.setFont(titleFont);
/* 512 */     return titleStyle;
/*     */   }
/*     */   
/*     */   public void exporterExcel(HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 516 */     ServletOutputStream out = null;
/* 517 */     SXSSFWorkbook workbook = null; try {
/*     */       ClassMAPTable[] c;
/* 519 */       if ("1".equals(request.getParameter("template"))) {
/* 520 */         out = response.getOutputStream();
/* 521 */         exporterCanevasExcel(request, response, out);
/*     */         
/*     */         return;
/*     */       } 
/* 525 */       String type = request.getParameter("donnee");
/* 526 */       boolean toutesLesDonnees = (type != null && type.equalsIgnoreCase("1"));
/* 527 */       String nomTable = request.getParameter("nomTable");
/*     */       
/* 529 */       Gson gson = new Gson();
/* 530 */       String[] colonneExcel = (String[])gson.fromJson(request.getParameter("colonneExcel"), String[].class);
/* 531 */       String[] libColonneExcel = (String[])gson.fromJson(request.getParameter("libColonneExcel"), String[].class);
/* 532 */       if ((colonneExcel == null || colonneExcel.length == 0) && request.getParameter("entete") != null && !request.getParameter("entete").trim().isEmpty()) {
/* 533 */         colonneExcel = Utilitaire.split(request.getParameter("entete"), ";");
/*     */       }
/* 535 */       if ((libColonneExcel == null || libColonneExcel.length == 0) && request.getParameter("entetelibelle") != null && !request.getParameter("entetelibelle").trim().isEmpty()) {
/* 536 */         libColonneExcel = Utilitaire.split(request.getParameter("entetelibelle"), ";");
/*     */       }
/* 538 */       if (colonneExcel == null || colonneExcel.length == 0) colonneExcel = libColonneExcel; 
/* 539 */       if (libColonneExcel == null || libColonneExcel.length == 0) libColonneExcel = colonneExcel; 
/* 540 */       if (colonneExcel == null) colonneExcel = new String[0]; 
/* 541 */       if (libColonneExcel == null) libColonneExcel = new String[0];
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 546 */       DonneesExport donneesPage = DonneesExport.recuperer(request.getSession(false), request.getParameter("cleExport"));
/* 547 */       if (donneesPage != null && (!toutesLesDonnees || donneesPage.isComplet())) {
/* 548 */         c = donneesPage.getListe();
/*     */       } else {
/* 550 */         String requete = request.getParameter("requete");
/* 551 */         if (requete != null) requete = StringEscapeUtils.unescapeHtml4(requete); 
/* 552 */         if (requete == null || requete.trim().isEmpty() || requete.equalsIgnoreCase("null")) {
/* 553 */           requete = "SELECT * FROM " + nomTable + " WHERE 1=1 " + ((request.getParameter("awhere") != null) ? request.getParameter("awhere") : "");
/*     */         }
/* 555 */         if (toutesLesDonnees) {
/* 556 */           requete = requete.replaceAll("(?i)\\s*where\\s+r\\s+between\\s+\\d+\\s+and\\s+\\d+", "");
/* 557 */           requete = requete.replaceAll("(?i)\\s*where\\s+rownum\\s*<=\\s*\\d+", "");
/*     */         } 
/* 559 */         String className = request.getParameter("className");
/* 560 */         ClassMAPTable o = (ClassMAPTable)Class.forName(className).newInstance();
/* 561 */         o.setNomTable(nomTable);
/* 562 */         Connection connexion = null;
/* 563 */         int prefetchOrigine = -1;
/*     */         try {
/* 565 */           connexion = (new UtilDB()).GetConn();
/* 566 */           prefetchOrigine = changerPrefetch(connexion, 1000);
/* 567 */           c = (ClassMAPTable[])CGenUtil.rechercher(o, requete, connexion);
/*     */         } finally {
/* 569 */           fermerConnexion(connexion, prefetchOrigine);
/*     */         } 
/*     */       } 
/* 572 */       if (c == null) c = new ClassMAPTable[0];
/*     */       
/* 574 */       String titre = request.getParameter("titre");
/* 575 */       if (titre == null || titre.trim().isEmpty() || "null".equalsIgnoreCase(titre.trim())) {
/* 576 */         titre = request.getParameter("nomTable");
/* 577 */         if (titre == null || titre.trim().isEmpty() || "null".equalsIgnoreCase(titre.trim())) {
/* 578 */           titre = "Liste";
/*     */         }
/*     */       } 
/* 581 */       titre = titre.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
/*     */       
/* 583 */       SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
/* 584 */       String fileName = titre + "-" + formatDate.format(new Date()) + ".xlsx";
/*     */ 
/*     */       
/* 587 */       workbook = new SXSSFWorkbook(200);
/* 588 */       Sheet sheet = workbook.createSheet(WorkbookUtil.createSafeSheetName(titre));
/* 589 */       CellStyle headerStyle = getHeaderStyle((Workbook)workbook);
/* 590 */       CellStyle dataStyle = getDataStyle((Workbook)workbook);
/*     */ 
/*     */       
/* 593 */       int[] largeurs = new int[libColonneExcel.length];
/* 594 */       Row headerRow = sheet.createRow(0);
/* 595 */       for (int i = 0; i < libColonneExcel.length; i++) {
/* 596 */         String libelle = StringEscapeUtils.unescapeHtml4(libColonneExcel[i]);
/* 597 */         Cell cell = headerRow.createCell(i);
/* 598 */         cell.setCellValue(libelle);
/* 599 */         cell.setCellStyle(headerStyle);
/* 600 */         largeurs[i] = (libelle == null) ? 0 : libelle.length();
/*     */       } 
/*     */ 
/*     */       
/* 604 */       Method[] getters = new Method[colonneExcel.length];
/* 605 */       if (c.length > 0) {
/* 606 */         for (int k = 0; k < colonneExcel.length; k++) {
/* 607 */           getters[k] = CGenUtil.getMethod(c[0], colonneExcel[k]);
/*     */         }
/*     */       }
/*     */       
/* 611 */       int rowNum = 1;
/* 612 */       for (ClassMAPTable cm : c) {
/* 613 */         Row row = sheet.createRow(rowNum++);
/* 614 */         for (int k = 0; k < colonneExcel.length; k++) {
/* 615 */           Object value = (getters[k] != null) ? getters[k].invoke(cm, new Object[0]) : null;
/* 616 */           Cell cell = row.createCell(k);
/* 617 */           cell.setCellStyle(dataStyle);
/* 618 */           int longueur = remplirCellule(cell, value, formatDate);
/* 619 */           if (k < largeurs.length && longueur > largeurs[k]) {
/* 620 */             largeurs[k] = longueur;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 625 */       for (int j = 0; j < largeurs.length; j++) {
/* 626 */         sheet.setColumnWidth(j, Math.min(Math.max(largeurs[j], 8) + 2, 255) * 256);
/*     */       }
/*     */       
/* 629 */       response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
/* 630 */       response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
/* 631 */       out = response.getOutputStream();
/* 632 */       workbook.write((OutputStream)out);
/*     */     }
/* 634 */     catch (Exception e) {
/* 635 */       e.printStackTrace();
/* 636 */       throw new Exception("Erreur lors de l'import : " + e.getMessage());
/*     */     } finally {
/*     */       
/* 639 */       if (workbook != null)
/*     */       {
/* 641 */         workbook.dispose();
/*     */       }
/* 643 */       if (out != null) {
/* 644 */         out.flush();
/* 645 */         out.close();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int remplirCellule(Cell cell, Object value, SimpleDateFormat formatDate) {
/* 655 */     if (value == null) {
/* 656 */       cell.setCellValue("");
/* 657 */       return 0;
/*     */     } 
/* 659 */     if (value instanceof Date) {
/*     */       
/* 661 */       String str = formatDate.format((Date)value);
/* 662 */       cell.setCellValue(str);
/* 663 */       return str.length();
/*     */     } 
/* 665 */     if (value instanceof Number) {
/* 666 */       cell.setCellValue(((Number)value).doubleValue());
/* 667 */       return Utilitaire.doubleWithoutExponential(((Number)value).doubleValue()).length();
/*     */     } 
/* 669 */     if (value instanceof Boolean) {
/* 670 */       cell.setCellValue(((Boolean)value).booleanValue());
/* 671 */       return 5;
/*     */     } 
/* 673 */     String texte = value.toString();
/* 674 */     if (texte.indexOf('&') >= 0) {
/* 675 */       texte = StringEscapeUtils.unescapeHtml4(texte);
/*     */     }
/*     */     
/* 678 */     texte = normalizeDateStringForExcel(texte);
/* 679 */     cell.setCellValue(texte);
/* 680 */     return texte.length();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void exporterCanevasExcel(HttpServletRequest request, HttpServletResponse response, ServletOutputStream out) throws Exception {
/* 690 */     String colonnesParam = request.getParameter("colonnes");
/* 691 */     if (colonnesParam == null || colonnesParam.trim().isEmpty()) {
/* 692 */       response.sendError(400, "Aucune colonne n'a ete fournie");
/*     */       
/*     */       return;
/*     */     } 
/* 696 */     String nom = request.getParameter("nom");
/* 697 */     if (nom == null || nom.trim().isEmpty()) {
/* 698 */       nom = "canevas-import-multiple";
/*     */     }
/* 700 */     nom = nom.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
/* 701 */     if (nom.isEmpty()) {
/* 702 */       nom = "canevas-import-multiple";
/*     */     }
/*     */     
/* 705 */     String[] colonnes = colonnesParam.split(";");
/* 706 */     XSSFWorkbook workbook = new XSSFWorkbook();
/*     */     try {
/* 708 */       XSSFSheet xSSFSheet = workbook.createSheet("Import");
/* 709 */       Row ligneEntete = xSSFSheet.createRow(0);
/* 710 */       CellStyle styleEntete = getHeaderStyle((Workbook)workbook);
/*     */       
/* 712 */       for (int i = 0; i < colonnes.length; i++) {
/* 713 */         Cell cellule = ligneEntete.createCell(i);
/* 714 */         cellule.setCellValue(colonnes[i].trim());
/* 715 */         cellule.setCellStyle(styleEntete);
/* 716 */         xSSFSheet.autoSizeColumn(i);
/* 717 */         if (xSSFSheet.getColumnWidth(i) < 4000) {
/* 718 */           xSSFSheet.setColumnWidth(i, 4000);
/*     */         }
/*     */       } 
/*     */       
/* 722 */       response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
/* 723 */       response.setHeader("Content-Disposition", "attachment; filename=\"" + nom + ".xlsx\"");
/* 724 */       workbook.write((OutputStream)out);
/*     */     } finally {
/* 726 */       workbook.close();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\ServletDownload.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */