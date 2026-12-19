/*     */ package reporting.utilitaire;
/*     */ 
/*     */ import bean.AdminGen;
/*     */ import bean.ClassMAPTable;
/*     */ import java.io.File;
/*     */ import java.lang.reflect.Method;
/*     */ import java.sql.Date;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.DecimalFormatSymbols;
/*     */ import java.time.LocalDate;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Collectors;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class UtilitaireCR
/*     */ {
/*     */   private static final String asyncLogoUrl = "https://i.ibb.co/xq63bfvD/2-Logo-Async-Footer.png";
/*     */   private static final String biciLogoUrl = "https://i.ibb.co/ZRwF8Xqs/logo-bici.png";
/*     */   
/*     */   public static String pageEntete() {
/*  24 */     String entete = "<!DOCTYPE html>\n<html>\n<head>\n  <meta charset=\"UTF-8\">\n  <style>\n    body {\n        font-family: Arial, sans-serif;\n        margin: 20px;\n        color: #333;\n        background-color: #f9f9f9;\n    }\n\n    h2 {\n        text-align: center;\n        text-transform: uppercase;\n        letter-spacing: 2px;\n        color: #004080;\n        border-bottom: 2px solid #004080;\n        padding-bottom: 8px;\n        margin-bottom: 16px;\n    }\n\n    h3 {\n        color: #004080;\n        font-size: 13px;\n        text-transform: uppercase;\n        letter-spacing: 1px;\n        border-left: 4px solid #2c7fb8;\n        padding-left: 8px;\n        margin-top: 24px;\n        margin-bottom: 8px;\n    }\n\n    p {\n        font-size: 11px;\n        color: #555;\n        margin-bottom: 10px;\n    }\n\n    table {\n        border-collapse: collapse;\n        width: 100%;\n        font-family: Arial, sans-serif;\n        font-size: 11px;\n        margin-bottom: 20px;\n        background-color: #ffffff;\n        box-shadow: 0 1px 3px rgba(0,0,0,0.08);\n    }\n\n    th {\n        background-color: #004080;\n        color: white;\n        padding: 8px 6px;\n        border: 1px solid #003060;\n        font-weight: normal;\n        letter-spacing: 0.5px;\n        vertical-align: top;\n        min-width: 80px;\n    }\n\n    td {\n        padding: 6px;\n        border: 1px solid #dde4ed;\n        text-align: center;\n        line-height: 1.4;\n        color: #333;\n    }\n\n    tr:nth-child(even) {\n        background-color: #f4f8fd;\n    }\n\n    tr:hover {\n        background-color: #e8f0fa;\n    }\n\n    .col-libelle {\n        text-align: left;\n        padding-left: 10px;\n        color: #333;\n        font-weight: bold;\n        width: 150px;\n    }\n\n    .row-total {\n        font-weight: bold;\n        background-color: #e8f0fa;\n    }\n\n    .row-total td {\n        color: #004080;\n        font-weight: bold;\n    }\n\n    table.total-table {\n        width: 50%;\n        margin-top: 10px;\n        border: 1px solid #dde4ed;\n        box-shadow: 0 1px 3px rgba(0,0,0,0.06);\n    }\n\n    table.total-table td {\n        padding: 6px 10px;\n        border: 1px solid #dde4ed;\n        font-size: 11px;\n        color: #333;\n    }\n\n    table.total-table td:last-child {\n        font-weight: bold;\n        color: #004080;\n        text-align: right;\n    }\n  </style>\n</head>\n<body>";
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
/* 140 */     return entete;
/*     */   }
/*     */   public static String basPage() {
/* 143 */     return "</body></html>";
/*     */   }
/*     */   public static String tableHeader(String[] headers) {
/* 146 */     String tableHeader = "<table class=\"crcontentfille\"><thead>";
/*     */     
/* 148 */     if (headers != null) {
/* 149 */       tableHeader = tableHeader + "<tr>";
/* 150 */       for (int i = 0; i < headers.length; i++) {
/* 151 */         tableHeader = tableHeader + "<th>" + headers[i] + "</th>";
/*     */       }
/* 153 */       tableHeader = tableHeader + "</tr>";
/*     */     } 
/* 155 */     tableHeader = tableHeader + "</thead><tbody>";
/* 156 */     return tableHeader;
/*     */   }
/*     */   
/*     */   public static String tableFooter() {
/* 160 */     return "</tbody></table><br></br>";
/*     */   }
/*     */   
/*     */   public static String sommeTable(ClassMAPTable[] data, String[] colSomme) throws Exception {
/* 164 */     String somme = "<table class=\"total-table\" align=\"center\">\n";
/* 165 */     for (int i = 0; i < colSomme.length; i++)
/*     */     {
/*     */       
/* 168 */       somme = somme + "<tr>\n      <td><b>Total " + colSomme[i] + " :</b></td>\n      <td><b>" + AdminGen.calculSommeDouble(data, colSomme[i]) + "</b></td>\n    </tr>\n";
/*     */     }
/*     */ 
/*     */     
/* 172 */     somme = somme + "  </table><br></br>";
/*     */     
/* 174 */     return somme;
/*     */   }
/*     */   
/*     */   public static String mappingContent(ClassMAPTable data, String[] libEntete) throws Exception {
/* 178 */     String content = "";
/*     */ 
/*     */ 
/*     */     
/* 182 */     for (int i = 0; i < libEntete.length; i++) {
/* 183 */       String maj = Utilitaire.convertDebutMajuscule(libEntete[i]);
/* 184 */       Object obj = mappingAttributContent(data, maj);
/*     */       
/* 186 */       if (obj instanceof Number) {
/* 187 */         obj = formatNombre(obj);
/*     */       }
/*     */       
/* 190 */       content = content + "<td>" + obj + "</td>";
/*     */     } 
/*     */     
/* 193 */     return content;
/*     */   }
/*     */   
/*     */   public static List<Object> mappingContentList(ClassMAPTable[] data, String libEntete) throws Exception {
/* 197 */     List<Object> content = new ArrayList();
/*     */ 
/*     */     
/* 200 */     String maj = Utilitaire.convertDebutMajuscule(libEntete);
/* 201 */     for (int i = 0; i < data.length; i++) {
/* 202 */       Object obj = mappingAttributContent(data[i], maj);
/* 203 */       content.add(obj);
/*     */     } 
/*     */     
/* 206 */     return content;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Object mappingAttributContent(ClassMAPTable data, String libEntete) throws Exception {
/* 212 */     String maj = Utilitaire.convertDebutMajuscule(libEntete);
/* 213 */     Method method = data.getClass().getMethod("get" + maj, null);
/* 214 */     Object obj = method.invoke(data, null);
/* 215 */     return obj;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<String> castListString(List<Object> list) {
/* 221 */     List<String> strings = (List<String>)list.stream().map(o -> (String)o).collect(Collectors.toList());
/*     */     
/* 223 */     return strings;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<Double> castListDouble(List<Object> list) {
/* 229 */     List<Double> doubles = (List<Double>)list.stream().map(o -> Double.valueOf(((Number)o).doubleValue())).collect(Collectors.toList());
/*     */     
/* 231 */     return doubles;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String tableContent(ClassMAPTable[] mappings, String[] libEntete) throws Exception {
/* 236 */     String content = "";
/*     */     
/* 238 */     if (mappings.length == 0) {
/* 239 */       content = content + tableFooter();
/* 240 */       content = content + "<p>Aucune donnees disponible</p>";
/* 241 */       return content;
/*     */     } 
/*     */     
/* 244 */     for (int i = 0; i < mappings.length; i++) {
/* 245 */       content = content + "<tr>";
/* 246 */       content = content + mappingContent(mappings[i], libEntete);
/* 247 */       content = content + "</tr>";
/*     */     } 
/*     */     
/* 250 */     content = content + tableFooter();
/* 251 */     return content;
/*     */   }
/*     */   
/*     */   public static Date dateSemaineDerniere(Date daty) throws Exception {
/* 255 */     LocalDate localDate = daty.toLocalDate();
/* 256 */     LocalDate semaineDerniere = localDate.minusWeeks(1L);
/* 257 */     return Date.valueOf(semaineDerniere);
/*     */   }
/*     */   
/*     */   public static Date dateMoisDernier(Date daty) throws Exception {
/* 261 */     LocalDate localDate = daty.toLocalDate();
/* 262 */     LocalDate moisDernier = localDate.minusMonths(1L);
/* 263 */     return Date.valueOf(moisDernier);
/*     */   }
/*     */   
/*     */   public static String dateRequeteOracle(Date daty) {
/* 267 */     return "TO_DATE('" + daty + "', 'yyyy-MM-dd')";
/*     */   }
/*     */   
/*     */   public static String dateRequete(Date daty) {
/* 271 */     return "'" + daty + "'";
/*     */   }
/*     */   
/*     */   public static boolean isNumericType(String typeName) {
/* 275 */     return (typeName.equals("int") || typeName.equals("float") || typeName.equals("double"));
/*     */   }
/*     */   
/*     */   public static void createDirectory(String url) throws Exception {
/* 279 */     File file = new File(url);
/* 280 */     if (!file.exists()) {
/* 281 */       file.mkdirs();
/*     */     }
/*     */   }
/*     */   
/*     */   public static String formatNombre(Object valeur) {
/* 286 */     if (valeur instanceof Number) {
/* 287 */       double num = ((Number)valeur).doubleValue();
/*     */       
/* 289 */       DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.FRANCE);
/* 290 */       symbols.setGroupingSeparator(' ');
/* 291 */       symbols.setDecimalSeparator(',');
/*     */       
/* 293 */       DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
/* 294 */       return df.format(num);
/*     */     } 
/* 296 */     return valeur.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String pageRappelEntete() {
/* 301 */     return "<!DOCTYPE html>\n<html lang=\"fr\">\n<head>\n  <meta charset=\"UTF-8\">\n  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n  <title>Rappel Ã©chÃ©ance de facture</title>\n</head>\n<body style=\"margin: 0; padding: 0; background-color: #dde8f0; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Helvetica, Arial, sans-serif;\">\n\n  <table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\" style=\"background-color: #dde8f0; padding: 40px 20px;\">\n    <tr>\n      <td align=\"center\">\n\n        <table width=\"600\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\" style=\"background-color: #ffffff; border-radius: 12px; overflow: hidden; max-width: 600px; width: 100%;\">\n          <tr>\n            <td style=\"padding: 40px 48px 36px 48px;\">";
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
/*     */   public static String pageRappelLogoTitre(String lienLogo, String nom, String titre) {
/* 320 */     String lienLogoHtml = "                          <span style=\"display: inline-block; width: 18px; height: 18px; background-color: #111111; border-radius: 2px; margin-right: 4px; vertical-align: middle;\"></span>\n                          <span style=\"display: inline-block; width: 18px; height: 18px; background-color: #111111; border-radius: 50%; margin-right: 4px; vertical-align: middle;\"></span>\n                          <span style=\"display: inline-block; width: 18px; height: 18px; background-color: #111111; border-radius: 50%; vertical-align: middle;\"></span>\n";
/*     */ 
/*     */     
/* 323 */     if (lienLogo != null && !lienLogo.equals("")) {
/* 324 */       lienLogoHtml = "<img src=\"" + lienLogo + "\" style=\"height: 64px; width: auto\" alt=\"logo\" border=\"0\">";
/*     */     }
/* 326 */     String content = "   <table cellpadding=\"0\" cellspacing=\"0\" border=\"0\" style=\"margin-bottom: 36px;\">\n                <tr>\n                  <td>\n                    <table cellpadding=\"0\" cellspacing=\"0\" border=\"0\">\n                      <tr>\n                        <td style=\"padding-bottom: 4px;\">\n" + lienLogoHtml + "                        </td>\n                      </tr>\n                      <tr>\n                        <td>\n                          <span style=\"font-size: 15px; font-weight: 700; color: #111111; letter-spacing: -0.3px;\">" + nom + "</span>\n                        </td>\n                      </tr>\n                    </table>\n                  </td>\n                </tr>\n              </table>\n              <table cellpadding=\"0\" cellspacing=\"0\" border=\"0\" style=\"margin-bottom: 28px;\">\n                <tr>\n                  <td>\n                    <h1 style=\"margin: 0; font-size: 20px; font-weight: 700; color: #111111; line-height: 1.3;\">" + titre + "</h1>\n                  </td>\n                </tr>\n              </table>";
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
/* 350 */     return content;
/*     */   }
/*     */   
/*     */   public static String pageRappelCorpsMessage(String[] paragraphes, String[] contacts) {
/* 354 */     String paragraphesHtml = "";
/* 355 */     if (paragraphes != null) {
/* 356 */       for (int i = 0; i < paragraphes.length; i++) {
/* 357 */         paragraphesHtml = paragraphesHtml + "<p style=\"margin: 0 0 18px 0; font-size: 15px; color: #222222; line-height: 1.6;\">\n" + paragraphes[i] + "\n</p>\n";
/*     */       }
/*     */     }
/*     */ 
/*     */     
/* 362 */     String contactsHtml = "";
/* 363 */     if (contacts != null) {
/* 364 */       for (int i = 0; i < contacts.length; i++) {
/* 365 */         contactsHtml = contactsHtml + "<p style=\"margin: 0; font-size: 14px; color: #aaaaaa; line-height: 1.7;\">" + contacts[i] + "</p>\n";
/*     */       }
/*     */     }
/* 368 */     String content = "<table cellpadding=\"0\" cellspacing=\"0\" border=\"0\" style=\"margin-bottom: 28px;\">\n                <tr>\n                  <td>\n                    <p style=\"margin: 0 0 18px 0; font-size: 15px; color: #222222; line-height: 1.6;\">Bonjour,</p>\n" + paragraphesHtml + "                    <p style=\"margin: 0 0 8px 0; font-size: 15px; color: #222222; line-height: 1.6;\">Cordialement,</p>\n                  </td>\n                </tr>\n              </table>\n              <table cellpadding=\"0\" cellspacing=\"0\" border=\"0\">\n                <tr>\n                  <td>\n" + contactsHtml + "                  </td>\n                </tr>\n              </table>\n            </td>\n          </tr>";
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
/* 386 */     return content;
/*     */   }
/*     */   
/*     */   public static String pageRappelFooter() {
/* 390 */     return "<tr>\n            <td style=\"background-color: #f7f9fb; padding: 16px 48px; border-top: 1px solid #eeeeee;\">\n              <table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\" border=\"0\">\n                <tr>\n                  <td style=\"font-size: 12px; color: #888888; vertical-align: middle;\">\n                    Powered by\n                    <img src=\"https://i.ibb.co/xq63bfvD/2-Logo-Async-Footer.png\" style=\"height: 25px; width: auto; vertical-align: middle;\" alt=\"Logo Async Footer\" border=\"0\">\n                  </td>\n                  <td align=\"right\" style=\"font-size: 12px; color: #888888; vertical-align: middle;\">\n                    Created by\n                    <img src=\"https://i.ibb.co/ZRwF8Xqs/logo-bici.png\" style=\"height: 25px; width: auto; vertical-align: middle;\" alt=\"Logo BICI\" border=\"0\">\n                  </td>\n                </tr>\n              </table>\n            </td>\n          </tr>\n\n        </table>\n\n      </td>\n    </tr>\n  </table>\n\n</body>\n</html>";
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
/*     */   public static String bindDynamicData(String message, Map<String, Object> data) {
/* 418 */     if (data == null) {
/* 419 */       return message;
/*     */     }
/* 421 */     for (Map.Entry<String, Object> entry : data.entrySet()) {
/* 422 */       String placeholder = "[" + (String)entry.getKey() + "]";
/* 423 */       message = message.replace(placeholder, entry.getValue().toString());
/*     */     } 
/* 425 */     return message;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String pageGroupeEntete() {
/* 430 */     String entete = "<!DOCTYPE html>\n<html>\n<head>\n    <meta charset=\"UTF-8\">\n    <style>\n        body {\n            font-family: Arial, sans-serif;\n            margin: 20px;\n            color: #333;\n        }\n\n        h2 {\n            text-align: center;\n            text-transform: uppercase;\n            padding-bottom: 10px;\n            letter-spacing: 2px;\n        }\n\n        h3 {\n            color: #004080;\n            font-size: 13px;\n            text-transform: uppercase;\n            letter-spacing: 1px;\n            border-left: 4px solid #2c7fb8;\n            padding-left: 8px;\n            margin-top: 24px;\n            margin-bottom: 8px;\n        }\n\n        p, ul {\n            font-size: 11px;\n            color: #555;\n            margin-bottom: 10px;\n        }\n\n        table {\n            width: 100%;\n            border-collapse: collapse;\n            font-size: 11px;\n        }\n\n        th {\n            border: 1px solid #ccc;\n            padding: 8px 4px;\n            font-weight: normal;\n            vertical-align: top;\n            min-width: 80px;\n        }\n\n        td {\n            border: 1px solid #ccc;\n            padding: 6px;\n            text-align: center;\n            line-height: 1.4;\n            color: #2c7fb8;\n        }\n\n        .col-libelle {\n            text-align: left;\n            padding-left: 10px;\n            color: #333 !important;\n            width: 150px;\n        }\n\n        .row-total {\n            font-weight: bold;\n            background-color: #ffffff;\n        }\n\n        .row-total td {\n            color: #2c7fb8;\n        }\n        table.total-table {\n            width: 50%;\n            margin-top: 10px;\n            border: 1px solid #f2f8ff;\n        }\n    </style>\n</head>\n<body>";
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
/*     */ 
/*     */     
/* 510 */     return entete;
/*     */   }
/*     */   
/*     */   public static Double[] emptyDoubleTable(int length) {
/* 514 */     Double[] valeurs = new Double[length];
/* 515 */     for (int i = 0; i < length; i++) {
/* 516 */       valeurs[i] = Double.valueOf(0.0D);
/*     */     }
/* 518 */     return valeurs;
/*     */   }
/*     */   
/*     */   public static String totalContent(Double[] tables) {
/* 522 */     String colonneTotalVal = "";
/* 523 */     for (int i = 0; i < tables.length; i++) {
/* 524 */       DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.FRANCE);
/* 525 */       symbols.setGroupingSeparator(' ');
/* 526 */       symbols.setDecimalSeparator(',');
/* 527 */       DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
/* 528 */       colonneTotalVal = colonneTotalVal + df.format(tables[i]);
/* 529 */       colonneTotalVal = colonneTotalVal + "<br>";
/*     */     } 
/* 531 */     return colonneTotalVal;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reportin\\utilitaire\UtilitaireCR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */