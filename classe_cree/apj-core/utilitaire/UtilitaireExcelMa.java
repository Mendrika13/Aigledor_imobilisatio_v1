/*     */ package utilitaire;
/*     */ 
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UtilitaireExcelMa
/*     */ {
/*  22 */   public static String[] caractereSpeciaux = new String[] { "Â°", "^", "Â¨" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] getAllStringBetween(String s, String start, String end) {
/*     */     try {
/*  34 */       ArrayList<String> ret = new ArrayList<>();
/*  35 */       String[] ret1 = null;
/*  36 */       String pattern1 = start;
/*  37 */       String pattern2 = end;
/*  38 */       String text = s.trim();
/*  39 */       System.out.println("avant____" + text);
/*  40 */       text = text.replace("\n", "").trim();
/*  41 */       text = text.replace("\t", "").trim();
/*  42 */       Pattern p = Pattern.compile(Pattern.quote(pattern1) + "(.*?)" + Pattern.quote(pattern2));
/*  43 */       Matcher m = p.matcher(text);
/*  44 */       while (m.find()) {
/*  45 */         ret.add(m.group(1));
/*     */       }
/*  47 */       ret1 = new String[ret.size()];
/*  48 */       for (int i = 0; i < ret.size(); i++) {
/*  49 */         System.out.println("ret.get(i) = " + (String)ret.get(i));
/*  50 */         ret1[i] = ret.get(i);
/*     */       } 
/*  52 */       return ret1;
/*  53 */     } catch (Exception exc) {
/*  54 */       exc.printStackTrace();
/*     */       
/*  56 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String convertirEnTete(String html, String aChercher) {
/*  67 */     html = html.substring(html.indexOf("<" + aChercher) + 1);
/*     */ 
/*     */ 
/*     */     
/*  71 */     String ret = html.substring(html.indexOf(">") + 1);
/*     */ 
/*     */     
/*  74 */     ret = "<" + aChercher + ">" + ret.substring(0, ret.indexOf("</" + aChercher + ">")) + "</" + aChercher + ">";
/*  75 */     return ret;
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
/*     */   public static ArrayList<String> getAllStringBetweenToArray(String s, String start, String end) {
/*  87 */     ArrayList<String> ret = new ArrayList<>();
/*  88 */     String[] ret1 = null;
/*  89 */     String pattern1 = start;
/*  90 */     String pattern2 = end;
/*  91 */     String text = s.replace("\t", "").replace("\n", "");
/*  92 */     Pattern p = Pattern.compile(Pattern.quote(pattern1) + "(.*?)" + Pattern.quote(pattern2));
/*  93 */     Matcher m = p.matcher(text);
/*  94 */     while (m.find()) {
/*  95 */       ret.add(m.group(1));
/*     */     }
/*     */     
/*  98 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArrayList<ArrayList> convertHTMLTableIntoArrayList(String html) throws UnsupportedEncodingException {
/*     */     try {
/* 109 */       if (html == null || html.compareTo("") == 0) {
/* 110 */         return null;
/*     */       }
/* 112 */       html = convertirEnTete(html, "table");
/* 113 */       ArrayList<String> ret = new ArrayList<>();
/* 114 */       ArrayList<ArrayList> retFinal = new ArrayList<>();
/* 115 */       String headerStr = "";
/* 116 */       if (html.contains("thead")) {
/* 117 */         headerStr = convertirEnTete(html, "thead");
/* 118 */         if (headerStr.contains("tr")) {
/* 119 */           headerStr = convertirEnTete(headerStr, "tr");
/*     */         } else {
/* 121 */           return retFinal;
/*     */         } 
/*     */       } else {
/* 124 */         headerStr = "<tr>" + html.substring(html.indexOf("<tr"), html.indexOf("</tr>")) + "</tr>";
/*     */       } 
/* 126 */       if (headerStr.length() > 0) {
/* 127 */         ret.add(headerStr);
/*     */       }
/* 129 */       if (html.contains("tbody") || html.indexOf("tr") != html.lastIndexOf("tr")) {
/* 130 */         if (html.contains("tbody")) {
/* 131 */           if (html.contains("thead")) {
/* 132 */             html = html.substring(html.indexOf("</thead>") + 8);
/*     */           }
/* 134 */           String tbody = convertirEnTete(html, "tbody");
/* 135 */           while (tbody.indexOf("tr") != -1) {
/* 136 */             String tmp = convertirEnTete(tbody, "tr");
/* 137 */             ret.add(tmp);
/* 138 */             String tmpNouveau = tbody.substring(tbody.indexOf("</tr>") + 4);
/* 139 */             tbody = tmpNouveau;
/*     */           } 
/*     */         } else {
/* 142 */           String tbody = convertirEnTete(html, "tbody");
/* 143 */           tbody = html.substring(html.indexOf("</tr>") + 3);
/* 144 */           while (tbody.indexOf("tr") != -1) {
/* 145 */             ret.add(convertirEnTete(tbody, "tr"));
/* 146 */             tbody = tbody.substring(0, tbody.indexOf("</tr>"));
/*     */           } 
/*     */         } 
/*     */       }
/* 150 */       retFinal = convertTRToArray(ret);
/* 151 */       return retFinal;
/* 152 */     } catch (Exception exc) {
/* 153 */       exc.printStackTrace();
/*     */       
/* 155 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArrayList<ArrayList> convertTRToArray(ArrayList<String> tr) throws UnsupportedEncodingException {
/*     */     try {
/* 167 */       ArrayList<ArrayList> retFinal = new ArrayList<>();
/* 168 */       for (int i = 0; i < tr.size(); i++) {
/* 169 */         String[] between = getAllStringBetween(tr.get(i), "<tr>", "</tr>");
/* 170 */         String tmp = convertirEnTete(tr.get(i), "tr");
/* 171 */         ArrayList<String> ret = new ArrayList<>();
/* 172 */         if (tmp.contains("<th")) {
/* 173 */           while (tmp.indexOf("th") != -1) {
/* 174 */             String tmp2 = convertirEnTete(tmp, "th");
/* 175 */             for (String caractere : caractereSpeciaux) {
/* 176 */               if (caractere.length() > 1) {
/* 177 */                 tmp2 = Utilitaire.replaceChar(tmp2, String.valueOf(caractere.charAt(1)), " ");
/*     */               }
/*     */             } 
/* 180 */             String valeur = getAllStringBetween(tmp2, "<th>", "</th>")[0];
/* 181 */             if (valeur.length() > 0) {
/* 182 */               String[] temp = getAllStringBetween(valeur, ">", "</");
/* 183 */               if (temp != null && temp.length > 0) {
/* 184 */                 valeur = temp[0];
/*     */               }
/*     */             } 
/* 187 */             ret.add(valeur.replace("&nbsp;", " "));
/* 188 */             String tmpNouveau = tmp.substring(tmp.indexOf("</th>") + 5);
/* 189 */             tmp = tmpNouveau;
/*     */           } 
/*     */         } else {
/* 192 */           while (tmp.indexOf("<td") != -1) {
/* 193 */             String tmp2 = convertirEnTete(tmp, "td");
/*     */             
/* 195 */             for (String caractere : caractereSpeciaux) {
/* 196 */               if (caractere.length() > 1) {
/* 197 */                 tmp2 = Utilitaire.replaceChar(tmp2, String.valueOf(caractere.charAt(1)), " ");
/*     */               }
/*     */             } 
/* 200 */             byte[] utf8 = tmp2.getBytes("UTF-8");
/* 201 */             tmp2 = (new String(utf8)).replace("\n", "").replace("\t", "");
/* 202 */             if (!tmp2.endsWith("</td>")) {
/* 203 */               tmp2 = tmp2 + "</td>";
/*     */             }
/* 205 */             System.out.println("tmp2 " + tmp2);
/* 206 */             String valeur = getAllStringBetween(tmp2, "<td>", "</td>")[0];
/* 207 */             if (valeur.length() > 0) {
/* 208 */               String[] temp = getAllStringBetween(valeur, ">", "</");
/* 209 */               if (temp != null && temp.length > 0) {
/* 210 */                 valeur = temp[0];
/*     */               }
/*     */             } 
/*     */             
/* 214 */             ret.add(valeur.replace("&nbsp;", " "));
/* 215 */             String tmpNouveau = tmp.substring(tmp.indexOf("</td>") + 5);
/* 216 */             tmp = tmpNouveau;
/*     */           } 
/*     */         } 
/*     */         
/* 220 */         retFinal.add(ret);
/*     */       } 
/* 222 */       return retFinal;
/* 223 */     } catch (Exception exc) {
/* 224 */       exc.printStackTrace();
/*     */       
/* 226 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilitaireExcelMa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */