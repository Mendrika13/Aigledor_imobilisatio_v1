/*      */ package utilitaire;
/*      */ import bean.CGenUtil;
/*      */ import bean.Champ;
/*      */ import bean.ClassMAPTable;
/*      */ import bean.TypeObjet;
/*      */ import bean.ValeurEtiquette;
/*      */ import configuration.CynthiaConf;
/*      */ import java.io.InputStream;
/*      */ import java.lang.reflect.Field;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.RoundingMode;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.PreparedStatement;
/*      */ import java.sql.ResultSet;
/*      */ import java.sql.SQLException;
/*      */ import java.sql.Statement;
/*      */ import java.sql.Time;
/*      */ import java.sql.Timestamp;
/*      */ import java.text.DateFormat;
/*      */ import java.text.DecimalFormat;
/*      */ import java.text.DecimalFormatSymbols;
/*      */ import java.text.NumberFormat;
/*      */ import java.text.ParseException;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.time.DayOfWeek;
/*      */ import java.time.LocalDate;
/*      */ import java.time.LocalTime;
/*      */ import java.time.format.DateTimeFormatter;
/*      */ import java.time.temporal.TemporalAdjusters;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.GregorianCalendar;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Properties;
/*      */ import java.util.Random;
/*      */ import java.util.ResourceBundle;
/*      */ import java.util.Set;
/*      */ import java.util.StringTokenizer;
/*      */ import java.util.TimeZone;
/*      */ import java.util.TreeMap;
/*      */ import java.util.Vector;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import java.util.regex.Matcher;
/*      */ import java.util.regex.Pattern;
/*      */ import java.util.stream.Collectors;
/*      */ import org.apache.commons.lang3.StringEscapeUtils;
/*      */ import org.apache.http.HttpEntity;
/*      */ import org.apache.http.HttpResponse;
/*      */ import org.apache.http.HttpVersion;
/*      */ import org.apache.http.client.methods.HttpPost;
/*      */ import org.apache.http.client.methods.HttpUriRequest;
/*      */ import org.apache.http.entity.mime.MultipartEntity;
/*      */ import org.apache.http.entity.mime.content.ContentBody;
/*      */ import org.apache.http.entity.mime.content.InputStreamBody;
/*      */ import org.apache.http.entity.mime.content.StringBody;
/*      */ import org.apache.http.impl.client.DefaultHttpClient;
/*      */ 
/*      */ public class Utilitaire extends Parametre {
/*   67 */   private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   73 */   static final char[] listSeparator = new char[] { ' ', '-', '_', ',', '/', ';' };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String genererChampReturnMultiple(String champRet, int numeroLigne) {
/*   85 */     String[] retTab = champRet.split(";");
/*   86 */     String retour = "";
/*   87 */     for (int i = 0; i < retTab.length; i++) {
/*   88 */       retour = retour + retTab[i] + "_" + numeroLigne + ";";
/*      */     }
/*   90 */     return retour;
/*      */   }
/*      */   
/*      */   public static String heureCouranteHMSSansSeparateur() {
/*   94 */     Calendar a = Calendar.getInstance();
/*   95 */     String retour = null;
/*   96 */     retour = String.valueOf(String.valueOf(completerInt(2, a.get(11)))).concat("");
/*   97 */     retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour))))
/*   98 */           .append(completerInt(2, a.get(12))).append("")));
/*   99 */     retour = String.valueOf(String.valueOf((new StringBuffer(
/*  100 */             String.valueOf(String.valueOf(retour)))).append(completerInt(2, a.get(13)))));
/*  101 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int doubleToInt(String string) {
/*  111 */     Double d = new Double(string);
/*  112 */     int i = d.intValue();
/*  113 */     return i;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] formerTableauGroupe(String[] val) throws Exception {
/*  125 */     String[] retour = null;
/*  126 */     Vector<String> r = new Vector();
/*  127 */     for (int i = 0; i < val.length; i++) {
/*  128 */       if (val[i] != null && val[i].compareToIgnoreCase("") != 0 && val[i].compareToIgnoreCase("-") != 0) {
/*  129 */         r.add(val[i]);
/*      */       }
/*      */     } 
/*  132 */     if (r.size() > 0) {
/*  133 */       retour = new String[r.size()];
/*  134 */       r.copyInto((Object[])retour);
/*      */     } 
/*  136 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getRangMoisLettre(int rangMois) {
/*  146 */     String[] r = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };
/*      */     
/*  148 */     return r[rangMois - 1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String findSeparator(String text) {
/*  159 */     String ret = " ";
/*  160 */     for (int i = 0; i < text.length(); i++) {
/*  161 */       if (isSeparator(text.charAt(i))) {
/*  162 */         ret = text.charAt(i) + "";
/*      */       }
/*      */     } 
/*  165 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isSeparator(char caractere) {
/*  175 */     for (int k = 0; k < listSeparator.length; k++) {
/*  176 */       if (caractere == listSeparator[k]) {
/*  177 */         return true;
/*      */       }
/*      */     } 
/*  180 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int valeurCharEnChiffre(String caract) {
/*  191 */     String[] r = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", " ", "-", "\"" };
/*      */ 
/*      */     
/*  194 */     for (int i = 0; i < r.length; i++) {
/*  195 */       if (caract.compareToIgnoreCase(caract) == 0) {
/*  196 */         return i + 1;
/*      */       }
/*      */     } 
/*  199 */     return 30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getAnneeEnCours() {
/*  208 */     String daty = dateDuJour();
/*  209 */     String an = getAnnee(daty);
/*  210 */     return an;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String secondesToTime(int msecondes) {
/*  221 */     int secondes = 0;
/*  222 */     int minutes = 0;
/*  223 */     int heures = 0;
/*      */     
/*  225 */     secondes = msecondes % 60;
/*  226 */     msecondes /= 60;
/*  227 */     minutes = msecondes % 60;
/*  228 */     msecondes /= 60;
/*  229 */     heures = msecondes;
/*  230 */     return heures + ":" + minutes + ":" + secondes;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int timeToMillisecondes(String time) {
/*  241 */     int secondes = 0;
/*  242 */     int minutesMS = 0;
/*  243 */     int heuresMS = 0;
/*      */     
/*  245 */     int sec = 0;
/*  246 */     if (time != null || time.compareToIgnoreCase("") != 0) {
/*  247 */       String[] splt = time.split(":");
/*  248 */       if (splt.length > 2) {
/*  249 */         secondes = stringToInt(splt[2]);
/*  250 */         minutesMS = stringToInt(splt[1]) * 60;
/*  251 */         heuresMS = stringToInt(splt[0]) * 3600;
/*      */       } else {
/*  253 */         minutesMS = stringToInt(splt[1]) * 60;
/*  254 */         heuresMS = stringToInt(splt[0]) * 3600;
/*      */       } 
/*      */       
/*  257 */       sec = secondes + minutesMS + heuresMS;
/*      */     } 
/*  259 */     return sec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int diffDeuxheures(String heuredebut, int seconde) {
/*  271 */     int result = 0;
/*      */     
/*  273 */     String[] debut = split(heuredebut, ":");
/*      */     
/*  275 */     int hmsd = stringToInt(debut[0]) * 3600;
/*  276 */     int mmsd = stringToInt(debut[1]) * 60;
/*      */     
/*  278 */     result = hmsd + mmsd + seconde;
/*  279 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int diffDeuxheures(String heuredebut, String heurefin) {
/*  291 */     int result = 0;
/*      */     
/*  293 */     String[] debut = split(heuredebut, ":");
/*  294 */     String[] fin = split(heurefin, ":");
/*  295 */     int secondeDebut = 0;
/*  296 */     int secondeFin = 0;
/*  297 */     if (debut.length > 2) secondeDebut = stringToInt(debut[2]); 
/*  298 */     if (fin.length > 2) secondeFin = stringToInt(fin[2]);
/*      */     
/*  300 */     int hmsd = stringToInt(debut[0]) * 3600;
/*  301 */     int mmsd = stringToInt(debut[1]) * 60;
/*      */     
/*  303 */     int hmsf = stringToInt(fin[0]) * 3600;
/*  304 */     int mmsf = stringToInt(fin[1]) * 60;
/*      */     
/*  306 */     result = hmsf + mmsf + secondeFin - hmsd + mmsd + secondeDebut;
/*  307 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double dechiffrer(String caractere) {
/*  318 */     String var_car_act = "";
/*      */ 
/*      */     
/*  321 */     double var_total = 0.0D;
/*  322 */     String temp = caractere.trim();
/*  323 */     int var_long = temp.length();
/*      */     
/*  325 */     for (int i = 0; i < var_long; i++) {
/*  326 */       var_car_act = temp.substring(i, i + 1);
/*  327 */       int var_val_act = valeurCharEnChiffre(var_car_act);
/*  328 */       int var_coeff = var_long - i;
/*  329 */       var_total += (var_coeff * var_val_act);
/*      */     } 
/*      */     
/*  332 */     return var_total * var_long;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date convertFromSQLDateToUtilDate(Date sqlDate) {
/*  342 */     Date javaDate = null;
/*  343 */     if (sqlDate != null) {
/*  344 */       javaDate = new Date(sqlDate.getTime());
/*      */     }
/*  346 */     return javaDate;
/*      */   }
/*      */   
/*      */   public static String getLastDayOfDate(String daty) {
/*  350 */     String ret = "";
/*      */     try {
/*  352 */       Date dt = stringDate(daty);
/*  353 */       ret = getLastDayOfDate(dt);
/*  354 */     } catch (Exception ex) {
/*  355 */       ex.printStackTrace();
/*      */     } 
/*  357 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getTrimestre(Date d) {
/*  368 */     int month = d.getMonth();
/*  369 */     int reste = (month + 1) % 3;
/*  370 */     if (reste != 0) {
/*  371 */       return (month + 1) / 3 + 1;
/*      */     }
/*  373 */     if (reste == 0) {
/*  374 */       return (month + 1) / 3;
/*      */     }
/*  376 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDateFinAPartirTrimestre(int trimestre, int annee) {
/*  387 */     int mois = trimestre * 3;
/*  388 */     if (mois == 12) {
/*  389 */       return "31/" + mois + "/" + annee;
/*      */     }
/*  391 */     if (mois == 9) {
/*  392 */       return "30/" + mois + "/" + annee;
/*      */     }
/*  394 */     if (mois == 6) {
/*  395 */       return "30/" + mois + "/" + annee;
/*      */     }
/*  397 */     if (mois == 3) {
/*  398 */       return "31/" + mois + "/" + annee;
/*      */     }
/*  400 */     return "";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getLastDateInTrimestre(Date d) {
/*  410 */     if (d.after(stringDate("01/01/" + getAnnee(d))) && d.before(stringDate("31/03/" + getAnnee(d)))) {
/*  411 */       d = stringDate("31/03/" + getAnnee(d));
/*      */     }
/*  413 */     if (d.after(stringDate("01/04/" + getAnnee(d))) && d.before(stringDate("30/06/" + getAnnee(d)))) {
/*  414 */       d = stringDate("30/06/" + getAnnee(d));
/*      */     }
/*  416 */     if (d.after(stringDate("01/07/" + getAnnee(d))) && d.before(stringDate("30/09/" + getAnnee(d)))) {
/*  417 */       d = stringDate("30/09/" + getAnnee(d));
/*      */     }
/*  419 */     if (d.after(stringDate("01/10/" + getAnnee(d))) && d.before(stringDate("31/12/" + getAnnee(d)))) {
/*  420 */       d = stringDate("31/12/" + getAnnee(d));
/*      */     }
/*  422 */     return d;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getTrimestreAnnee(Date d, String separateur) {
/*  434 */     int trim = getTrimestre(d);
/*  435 */     int annee = getAnnee(d);
/*  436 */     return trim + separateur + annee;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getLastDateInTrimestre(String trimAnnee, String separateur) {
/*  447 */     String[] g = split(trimAnnee, separateur);
/*  448 */     return getDateFinAPartirTrimestre(stringToInt(g[0]), stringToInt(g[1]));
/*      */   }
/*      */   
/*      */   public static String moisEtAnneeToDate2(int month, int year, String minOuMax) {
/*  452 */     Calendar calendar = Calendar.getInstance();
/*  453 */     calendar.set(year, month, 1);
/*  454 */     switch (minOuMax) {
/*      */       case "min":
/*  456 */         calendar.set(5, calendar.getActualMinimum(5));
/*      */         break;
/*      */       case "max":
/*  459 */         calendar.set(5, calendar.getActualMaximum(5));
/*      */         break;
/*      */     } 
/*  462 */     Date date = calendar.getTime();
/*  463 */     DateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
/*  464 */     return DATE_FORMAT.format(date);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getLastJourInMonth(int year, int month, int day) {
/*  475 */     Calendar calendar = Calendar.getInstance();
/*  476 */     calendar.set(year, month, day);
/*  477 */     int maxDay = calendar.getActualMaximum(5);
/*  478 */     return maxDay;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getLastJourInMonth(Date d) {
/*  489 */     int year = d.getYear() + 1900;
/*  490 */     int month = d.getMonth();
/*  491 */     int day = d.getDate();
/*  492 */     return getLastJourInMonth(year, month, day);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int dayOfDate(Date daty) {
/*  504 */     Calendar cal = Calendar.getInstance();
/*  505 */     cal.setTime(daty);
/*  506 */     int day = cal.get(7);
/*      */     
/*  508 */     return day;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getJourDate(Date daty) {
/*  520 */     Calendar cal = Calendar.getInstance();
/*  521 */     cal.setTime(daty);
/*  522 */     int day = cal.get(7);
/*      */     
/*  524 */     switch (day) {
/*      */       case 1:
/*  526 */         return "Dimanche";
/*      */       case 2:
/*  528 */         return "Lundi";
/*      */       case 3:
/*  530 */         return "Mardi";
/*      */       case 4:
/*  532 */         return "Mercredi";
/*      */       case 5:
/*  534 */         return "Jeudi";
/*      */       case 6:
/*  536 */         return "Vendredi";
/*      */       case 7:
/*  538 */         return "Samedi";
/*      */     } 
/*  540 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getLastDayOfDate(Date daty) {
/*  551 */     String ret = "";
/*      */     try {
/*  553 */       Date dt = convertFromSQLDateToUtilDate(daty);
/*      */       
/*  555 */       Calendar calendar = Calendar.getInstance();
/*  556 */       calendar.setTime(dt);
/*      */       
/*  558 */       calendar.add(2, 1);
/*  559 */       calendar.set(5, 1);
/*  560 */       calendar.add(5, -1);
/*  561 */       Date lastDayOfMonth = calendar.getTime();
/*  562 */       DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*      */       
/*  564 */       return sdf.format(lastDayOfMonth);
/*  565 */     } catch (Exception ex) {
/*  566 */       ex.printStackTrace();
/*      */       
/*  568 */       return ret;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getLastDayOfDateSQL(Date daty) {
/*  579 */     Date ret = null;
/*      */     try {
/*  581 */       Date dt = convertFromSQLDateToUtilDate(daty);
/*      */       
/*  583 */       Calendar calendar = Calendar.getInstance();
/*  584 */       calendar.setTime(dt);
/*      */       
/*  586 */       calendar.add(2, 1);
/*  587 */       calendar.set(5, 1);
/*  588 */       calendar.add(5, -1);
/*  589 */       Date lastDayOfMonth = calendar.getTime();
/*  590 */       ret = new Date(lastDayOfMonth.getTime());
/*  591 */       return ret;
/*  592 */     } catch (Exception ex) {
/*  593 */       ex.printStackTrace();
/*      */       
/*  595 */       return ret;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String decimalToHexa(double number) {
/*  605 */     int puissance = 1;
/*  606 */     String petit_hexa = "";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  611 */     while (number / Math.pow(16.0D, puissance) >= 16.0D) {
/*  612 */       puissance++;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  618 */     double nombre_dec1 = number;
/*      */     
/*      */     do {
/*  621 */       double temp = nombre_dec1 / Math.pow(16.0D, puissance);
/*  622 */       String val_prov = String.valueOf(temp);
/*  623 */       nombre_dec1 = number % Math.pow(16.0D, puissance);
/*      */       
/*  625 */       if (val_prov.compareToIgnoreCase("10") == 0) {
/*  626 */         val_prov = "A";
/*  627 */       } else if (val_prov.compareToIgnoreCase("11") == 0) {
/*  628 */         val_prov = "B";
/*  629 */       } else if (val_prov.compareToIgnoreCase("12") == 0) {
/*  630 */         val_prov = "C";
/*  631 */       } else if (val_prov.compareToIgnoreCase("13") == 0) {
/*  632 */         val_prov = "D";
/*  633 */       } else if (val_prov.compareToIgnoreCase("14") == 0) {
/*  634 */         val_prov = "E";
/*      */       } else {
/*  636 */         val_prov = "F";
/*      */       } 
/*      */       
/*  639 */       petit_hexa = petit_hexa + val_prov;
/*  640 */       --puissance;
/*      */     }
/*  642 */     while (puissance >= 0);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  647 */     return petit_hexa;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isStringNumeric(String str) {
/*  657 */     if (str == null || str.compareTo("") == 0) {
/*  658 */       return false;
/*      */     }
/*  660 */     DecimalFormatSymbols currentLocaleSymbols = DecimalFormatSymbols.getInstance();
/*  661 */     char localeMinusSign = currentLocaleSymbols.getMinusSign();
/*      */     
/*  663 */     boolean isDecimalSeparatorFound = false;
/*  664 */     char localeDecimalSeparator = currentLocaleSymbols.getDecimalSeparator();
/*  665 */     for (char c : str.substring(1).toCharArray()) {
/*  666 */       if (!Character.isDigit(c))
/*  667 */         if (c == localeDecimalSeparator && !isDecimalSeparatorFound && c != ' ') {
/*  668 */           isDecimalSeparatorFound = true;
/*      */         } else {
/*      */           
/*  671 */           return false;
/*      */         }  
/*      */     } 
/*  674 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String convertDatyFormtoRealDatyFormat(String daty) {
/*  685 */     if (daty == null || daty.compareToIgnoreCase("") == 0) {
/*  686 */       return "";
/*      */     }
/*  688 */     String[] tableau = new String[3];
/*  689 */     tableau = split(daty, "-");
/*  690 */     String result = "";
/*  691 */     if (tableau.length == 3) {
/*  692 */       result = tableau[2] + "/" + tableau[1] + "/" + tableau[0];
/*      */     }
/*  694 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] ajouterTableauString(String[] s1, String[] s2) {
/*  705 */     String[] retour = new String[s1.length + s2.length];
/*  706 */     int i = 0;
/*  707 */     for (i = 0; i < s1.length; i++) {
/*  708 */       retour[i] = s1[i];
/*      */     }
/*  710 */     for (int j = 0; j < s2.length; j++) {
/*  711 */       retour[i + j] = s2[j];
/*      */     }
/*  713 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] concatener(String[] t1, String[] t2) {
/*  724 */     int taille = t1.length + t2.length;
/*  725 */     String[] retour = new String[taille];
/*  726 */     for (int i = 0; i < t1.length; i++) {
/*  727 */       retour[i] = t1[i];
/*      */     }
/*  729 */     for (int j = t1.length; j < taille; j++) {
/*  730 */       retour[j] = t2[j - t1.length];
/*      */     }
/*  732 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getGenre(String sexe) {
/*  742 */     if (sexe.compareTo("1") == 0) {
/*  743 */       return "Femme";
/*      */     }
/*  745 */     if (sexe.compareTo("0") == 0) {
/*  746 */       return "Homme";
/*      */     }
/*  748 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String champNull(String nul) {
/*  758 */     if (nul == null)
/*  759 */       return ""; 
/*  760 */     if (nul.compareToIgnoreCase("null") == 0)
/*  761 */       return ""; 
/*  762 */     if (nul.compareToIgnoreCase("") == 0) {
/*  763 */       return "";
/*      */     }
/*  765 */     return nul;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String enleverNonChiffre(String s) {
/*  777 */     String listevalide = "-0123456789.";
/*  778 */     char[] lc = listevalide.toCharArray();
/*  779 */     String ch = "";
/*  780 */     int l = s.length();
/*      */     
/*  782 */     for (int i = 0; i < l; i++) {
/*  783 */       char c = s.charAt(i);
/*  784 */       for (int j = 0; j < lc.length; j++) {
/*  785 */         if (c == lc[j]) {
/*  786 */           ch = ch + c;
/*      */         }
/*      */       } 
/*      */     } 
/*  790 */     return ch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String enleverEspace(String s) {
/*  800 */     StringBuilder resultat = new StringBuilder();
/*      */     
/*  802 */     if (!s.equalsIgnoreCase("-") || !s.isEmpty()) {
/*  803 */       for (int i = 0; i < s.length(); i++) {
/*  804 */         char c = s.charAt(i);
/*      */         
/*  806 */         if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
/*  807 */           resultat.append(c);
/*      */         }
/*      */       } 
/*      */     }
/*  811 */     return resultat.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replaceChar(String s) {
/*  821 */     s = s.replace('*', '%');
/*  822 */     s = s.replace(',', '%');
/*  823 */     return s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replaceChar(String text, String toReplace, String substitute) {
/*  834 */     String ret = text.replace(toReplace.charAt(0), substitute.charAt(0));
/*  835 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String diffDeuxheures(String[] heured, String[] heuref) {
/*      */     int minutes, hours;
/*  846 */     String h, mn, result = new String();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  851 */     if (stringToInt(heured[1]) > stringToInt(heuref[1])) {
/*  852 */       minutes = stringToInt(heured[1]) - stringToInt(heuref[1]);
/*  853 */       hours = stringToInt(heuref[0]) - stringToInt(heured[0]) - 1;
/*      */     } else {
/*  855 */       minutes = stringToInt(heuref[1]) - stringToInt(heured[1]);
/*  856 */       hours = stringToInt(heuref[0]) - stringToInt(heured[0]);
/*      */     } 
/*  858 */     if (hours < 10) {
/*  859 */       h = "0" + hours;
/*      */     } else {
/*  861 */       h = "" + hours;
/*      */     } 
/*  863 */     if (minutes < 10) {
/*  864 */       mn = "0" + minutes;
/*      */     } else {
/*  866 */       mn = "" + minutes;
/*      */     } 
/*  868 */     result = "" + h + ":" + mn + "";
/*  869 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String sommeHeures(String[] heure) {
/*  880 */     String result = new String();
/*  881 */     int sommeh = 0;
/*  882 */     int sommemn = 0;
/*      */     
/*  884 */     String hours = "";
/*  885 */     String mn = "";
/*  886 */     for (int i = 0; i < heure.length; i++) {
/*  887 */       String[] g = split(heure[i], ":");
/*  888 */       sommeh += stringToInt(g[0]);
/*  889 */       sommemn += stringToInt(g[1]);
/*      */     } 
/*  891 */     int x = sommemn / 60;
/*  892 */     if (x > 0) {
/*  893 */       sommeh += x;
/*  894 */       sommemn %= 60;
/*      */     } 
/*  896 */     if (sommeh < 10) {
/*  897 */       hours = "0" + sommeh;
/*      */     } else {
/*  899 */       hours = "" + sommeh;
/*      */     } 
/*  901 */     if (sommemn < 10) {
/*  902 */       mn = "0" + sommemn;
/*      */     } else {
/*  904 */       mn = "" + sommemn;
/*      */     } 
/*  906 */     result = "" + hours + ":" + mn + "";
/*  907 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDebutAnnee(String annee) {
/*  917 */     return "01/01/" + annee;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] split(String mot, String sep) {
/*  928 */     StringTokenizer tokenizer = new StringTokenizer(mot, sep);
/*  929 */     Vector<String> v = new Vector();
/*  930 */     while (tokenizer.hasMoreTokens()) {
/*  931 */       v.add(tokenizer.nextToken());
/*      */     }
/*  933 */     String[] retour = new String[v.size()];
/*  934 */     v.copyInto((Object[])retour);
/*  935 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getFinAnnee(String annee) {
/*  945 */     return "31/12/" + annee;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] getDebutFinAnnee() {
/*  954 */     Parametre.getParametre();
/*  955 */     String[] retour = new String[2];
/*  956 */     retour[0] = getDebutAnnee(String.valueOf(getAneeEnCours()));
/*  957 */     retour[1] = getFinAnnee(String.valueOf(getAneeEnCours()));
/*  958 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable extraire(ClassMAPTable[] c, int numCol, String val) {
/*      */     try {
/*  974 */       for (int i = 0; i < c.length; i++) {
/*  975 */         String valeur = String.valueOf(c[i].getValField(c[i].getFieldList()[numCol]));
/*  976 */         if (valeur.compareToIgnoreCase(val) == 0) {
/*  977 */           return c[i];
/*      */         }
/*      */       } 
/*  980 */       return null;
/*  981 */     } catch (Exception ex) {
/*  982 */       ex.printStackTrace();
/*      */       
/*  984 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] remplacerNullParBlanc(String[] val, String remplacant) {
/*  995 */     for (int i = 0; i < val.length; i++) {
/*  996 */       if (val[i] == null) {
/*  997 */         val[i] = remplacant;
/*      */       }
/*      */     } 
/* 1000 */     return val;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable extraire(Vector<ClassMAPTable> v, int numCol, String val) {
/*      */     try {
/* 1016 */       for (int i = 0; i < v.size(); i++) {
/* 1017 */         ClassMAPTable c = v.elementAt(i);
/* 1018 */         String valeur = (String)c.getValField(c.getFieldList()[numCol]);
/* 1019 */         if (valeur.compareToIgnoreCase(val) == 0) {
/* 1020 */           return c;
/*      */         }
/*      */       } 
/* 1023 */     } catch (Exception ex) {
/* 1024 */       ex.printStackTrace();
/*      */     } 
/* 1026 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ClassMAPTable extraireMultiple(Vector<ClassMAPTable> v, int numColVect, int[] numCol, String[] val) {
/*      */     try {
/* 1041 */       for (int i = 0; i < v.size(); i++) {
/* 1042 */         ClassMAPTable c = v.elementAt(i);
/* 1043 */         int test = 1;
/* 1044 */         String[] valeurT = (String[])c.getValField(c.getFieldList()[numColVect]);
/* 1045 */         for (int j = 0; j < numCol.length; j++) {
/* 1046 */           String valeur = valeurT[j];
/* 1047 */           if (valeur.compareToIgnoreCase(val[j]) != 0) {
/* 1048 */             test = 0;
/*      */             break;
/*      */           } 
/*      */         } 
/* 1052 */         if (test == 1) {
/* 1053 */           return c;
/*      */         }
/*      */       } 
/* 1056 */     } catch (Exception ex) {
/* 1057 */       ex.printStackTrace();
/*      */     } 
/* 1059 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int estIlDedans(ClassMAPTable[] c, int numCol, String val) {
/*      */     try {
/* 1074 */       for (int i = 0; i < c.length; i++) {
/* 1075 */         String valeur = (String)c[i].getValField(c[i].getFieldList()[numCol]);
/* 1076 */         if (valeur.compareToIgnoreCase(val) == 0) {
/* 1077 */           return 1;
/*      */         }
/*      */       } 
/* 1080 */     } catch (Exception ex) {
/* 1081 */       ex.printStackTrace();
/*      */     } 
/* 1083 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int estIlDedans(String test, String[] c) {
/*      */     try {
/* 1095 */       if (c == null) {
/* 1096 */         return -1;
/*      */       }
/* 1098 */       for (int i = 0; i < c.length; i++) {
/* 1099 */         if (c[i].compareToIgnoreCase(test) == 0) {
/* 1100 */           return i;
/*      */         }
/*      */       } 
/* 1103 */     } catch (Exception ex) {
/* 1104 */       ex.printStackTrace();
/*      */     } 
/* 1106 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String convertDebutMajuscule(String autre) {
/* 1116 */     char[] c = autre.toCharArray();
/* 1117 */     c[0] = Character.toUpperCase(c[0]);
/* 1118 */     return new String(c);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] getvalCol(String nomTable, String col) {
/* 1129 */     UtilDB util = new UtilDB();
/* 1130 */     Connection c = null;
/* 1131 */     PreparedStatement cs = null;
/* 1132 */     ResultSet rs = null;
/* 1133 */     String[] retour = null;
/*      */     
/*      */     try {
/* 1136 */       c = util.GetConn();
/* 1137 */       cs = c.prepareStatement("select distinct(" + col + ") from " + nomTable);
/* 1138 */       rs = cs.executeQuery();
/* 1139 */       Vector<String> v = new Vector();
/* 1140 */       while (rs.next()) {
/* 1141 */         v.add(rs.getString(1));
/*      */       }
/* 1143 */       retour = new String[v.size()];
/* 1144 */       v.copyInto((Object[])retour);
/* 1145 */       return retour;
/* 1146 */     } catch (SQLException e) {
/* 1147 */       e.printStackTrace();
/* 1148 */       return null;
/*      */     } finally {
/*      */       
/*      */       try {
/* 1152 */         if (c != null) {
/* 1153 */           c.close();
/*      */         }
/* 1155 */         if (cs != null) {
/* 1156 */           cs.close();
/*      */         }
/* 1158 */         if (rs != null) {
/* 1159 */           rs.close();
/*      */         }
/* 1161 */         util.close_connection();
/* 1162 */       } catch (SQLException sQLException) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int[] getBornePage(int page, Object[] list) {
/* 1175 */     int[] ret = new int[2];
/* 1176 */     ret[0] = (page - 1) * Parametre.getNbParPage();
/* 1177 */     if (ret[0] + Parametre.getNbParPage() - 1 < list.length) {
/* 1178 */       ret[1] = ret[0] + Parametre.getNbParPage();
/*      */     } else {
/* 1180 */       ret[1] = list.length;
/*      */     } 
/* 1182 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int[] getBornePage(String page, Object[] list) {
/* 1193 */     return getBornePage(stringToInt(page), list);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculNbPage(double tailleObjet) {
/* 1203 */     int ret = 0;
/* 1204 */     Double d = new Double(tailleObjet);
/* 1205 */     ret = d.intValue() / Parametre.getNbParPage();
/* 1206 */     if (d.intValue() % Parametre.getNbParPage() > 0) {
/* 1207 */       ret++;
/*      */     }
/* 1209 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculNbPage(double tailleObjet, int nbParPage) {
/* 1221 */     int ret = 0;
/* 1222 */     int nb = Parametre.getNbParPage();
/* 1223 */     if (nbParPage > 0) {
/* 1224 */       nb = nbParPage;
/*      */     }
/* 1226 */     Double d = new Double(tailleObjet);
/* 1227 */     ret = d.intValue() / nb;
/* 1228 */     if (d.intValue() % nb > 0) {
/* 1229 */       ret++;
/*      */     }
/* 1231 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculInitial(int i, int pageSize) {
/* 1242 */     int initial = 0;
/* 1243 */     if (i == 1) {
/* 1244 */       initial = 0;
/*      */     } else {
/* 1246 */       initial = pageSize * (i - 1);
/*      */     } 
/* 1248 */     return initial;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculNbPage(Object[] list) {
/* 1259 */     return calculNbPage(list.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double calculSomme(String[] val) throws Exception {
/* 1270 */     double retour = 0.0D;
/* 1271 */     for (int i = 0; i < val.length; i++) {
/* 1272 */       retour += stringToDouble(val[i]);
/*      */     }
/* 1274 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double calculSomme(double[] val) throws Exception {
/* 1285 */     double retour = 0.0D;
/* 1286 */     for (int i = 0; i < val.length; i++) {
/* 1287 */       retour += val[i];
/*      */     }
/* 1289 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int stringToInt(String s) {
/* 1300 */     if (s == null) return 0; 
/*      */     try {
/* 1302 */       String nso = enleverNonChiffre(s);
/* 1303 */       Double ger = new Double(nso);
/* 1304 */       return ger.intValue();
/* 1305 */     } catch (NumberFormatException ex) {
/* 1306 */       int j = 0;
/*      */       
/* 1308 */       return j;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String remplacerNull(String valNull) {
/* 1318 */     if (valNull == null || valNull.compareToIgnoreCase("null") == 0) {
/* 1319 */       return "";
/*      */     }
/* 1321 */     return valNull;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String remplacerUnderscore(String mot) {
/* 1331 */     String nouveau = new String(mot.toCharArray());
/* 1332 */     nouveau.replace('_', '-');
/* 1333 */     return nouveau;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String remplaceMot(String valeur, String mot1, String mot2) {
/* 1345 */     StringBuffer result = new StringBuffer();
/* 1346 */     int startIdx = 0;
/* 1347 */     int idxOld = 0;
/* 1348 */     while ((idxOld = valeur.indexOf(mot1, startIdx)) >= 0) {
/* 1349 */       result.append(valeur.substring(startIdx, idxOld));
/* 1350 */       result.append(mot2);
/* 1351 */       startIdx = idxOld + mot1.length();
/*      */     } 
/* 1353 */     result.append(valeur.substring(startIdx));
/* 1354 */     return result.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getRang(char[] liste, char c) {
/* 1365 */     for (int i = 0; i < liste.length; i++) {
/* 1366 */       if (Character.toLowerCase(liste[i]) == Character.toLowerCase(c)) {
/* 1367 */         return i;
/*      */       }
/*      */     } 
/* 1370 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String coderPwd(String entree) {
/* 1380 */     char[] listeMot = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
/*      */     
/* 1382 */     char[] chiffre = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
/* 1383 */     char[] retr = new char[entree.length() + 1];
/* 1384 */     retr[0] = listeMot[entree.length() % 5];
/* 1385 */     char[] entr = entree.toCharArray();
/* 1386 */     for (int i = 0; i < entr.length; i++) {
/* 1387 */       int rL = getRang(listeMot, entr[i]);
/* 1388 */       int rC = getRang(chiffre, entr[i]);
/* 1389 */       if (rL > -1) {
/* 1390 */         retr[i + 1] = listeMot[listeMot.length - rL - i];
/* 1391 */       } else if (rC > -1) {
/* 1392 */         retr[i + 1] = chiffre[chiffre.length + rC - i];
/*      */       } else {
/* 1394 */         retr[i + 1] = entr[i];
/*      */       } 
/*      */     } 
/* 1397 */     return new String(retr);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String decode(String entree) {
/* 1407 */     char[] listeMot = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
/*      */     
/* 1409 */     char[] chiffre = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
/* 1410 */     return null;
/*      */   }
/*      */   
/*      */   public static String getDebutmot(String mot) {
/* 1414 */     String retour = "";
/* 1415 */     char[] motChar = new char[mot.length()];
/* 1416 */     motChar = mot.toCharArray();
/* 1417 */     retour = retour.concat(String.valueOf(motChar[0]));
/* 1418 */     int i = 0;
/*      */     
/* 1420 */     while (i < mot.length()) {
/*      */ 
/*      */       
/* 1423 */       if (motChar[i] == ' ') {
/* 1424 */         retour = retour.concat(String.valueOf(motChar[i + 1]));
/*      */         break;
/*      */       } 
/* 1427 */       i++;
/*      */     } 
/* 1429 */     return retour.toUpperCase();
/*      */   }
/*      */   
/*      */   public static String getDebutmot(String mot, int nombre) {
/* 1433 */     if (mot == null) {
/* 1434 */       return "";
/*      */     }
/*      */     
/* 1437 */     if (nombre >= mot.length()) {
/* 1438 */       return mot.toUpperCase();
/*      */     }
/*      */     
/* 1441 */     String retour = "";
/* 1442 */     if (nombre <= 0) {
/* 1443 */       return retour;
/*      */     }
/*      */     
/* 1446 */     char[] motChar = new char[mot.length()];
/* 1447 */     motChar = mot.toCharArray();
/*      */ 
/*      */     
/* 1450 */     for (int n = 0; n < nombre; n++) {
/* 1451 */       if (motChar[n] == ' ') {
/* 1452 */         retour = retour;
/*      */       } else {
/* 1454 */         retour = retour.concat(String.valueOf(motChar[n]));
/*      */       } 
/*      */     } 
/* 1457 */     return retour.toUpperCase();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDebutMots(String mot) {
/* 1468 */     String retour = "";
/* 1469 */     if (mot.compareTo("-") == 0) {
/* 1470 */       return "NON";
/*      */     }
/* 1472 */     int multiple = 0;
/* 1473 */     int indice = 3;
/* 1474 */     if (mot.length() < 3) {
/* 1475 */       indice = 2;
/*      */     }
/* 1477 */     char[] motChar = new char[mot.length()];
/* 1478 */     motChar = mot.toCharArray();
/*      */     int i;
/* 1480 */     for (i = 0; i < mot.length(); i++) {
/* 1481 */       if (motChar[i] == ' ') {
/* 1482 */         multiple = 1;
/*      */         break;
/*      */       } 
/*      */     } 
/* 1486 */     if (multiple == 1) {
/* 1487 */       retour = getDebutmot(mot);
/*      */     } else {
/* 1489 */       for (i = 0; i < indice; i++) {
/* 1490 */         retour = retour.concat(String.valueOf(motChar[i]));
/*      */       }
/*      */     } 
/* 1493 */     return retour.toUpperCase();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double getPvente(int pu, int marge) {
/* 1504 */     return pu * (1.0D + marge / 100.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float stringToFloat(String s) {
/*      */     try {
/* 1516 */       String nso = enleverNonChiffre(s);
/* 1517 */       Float ger = new Float(nso);
/* 1518 */       float f = ger.floatValue();
/* 1519 */       return f;
/* 1520 */     } catch (NumberFormatException ex) {
/* 1521 */       float f1 = 0.0F;
/*      */       
/* 1523 */       return f1;
/*      */     } 
/*      */   }
/*      */   public static String[] getBorneDatyMoisAnnee(String mois, String an) {
/* 1527 */     String[] retour = new String[2];
/* 1528 */     GregorianCalendar eD = new GregorianCalendar();
/* 1529 */     GregorianCalendar eD2 = new GregorianCalendar();
/* 1530 */     String moisF = completerInt(2, mois);
/* 1531 */     retour[0] = "01/" + moisF + "/" + an;
/* 1532 */     Date daty1 = string_date("dd/MM/yyyy", retour[0]);
/* 1533 */     eD.setTime(daty1);
/* 1534 */     eD2.setTime(daty1);
/* 1535 */     eD2.add(5, 26);
/*      */     while (true) {
/* 1537 */       eD2.add(5, 1);
/* 1538 */       if (eD.get(2) != eD2.get(2)) {
/* 1539 */         eD2.add(5, -1);
/* 1540 */         retour[1] = String.valueOf(String.valueOf(completerInt(2, eD2.get(5)))).concat("/");
/* 1541 */         retour[1] = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour[1]))))
/* 1542 */               .append(completerInt(2, eD2.get(2) + 1)).append("/")));
/* 1543 */         retour[1] = String.valueOf(retour[1]) + String.valueOf(completerInt(4, eD2.get(1)));
/* 1544 */         return retour;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getAneeEnCours() {
/* 1553 */     Calendar a = Calendar.getInstance();
/* 1554 */     return a.get(1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compterCar(String lettre, char c) {
/* 1565 */     char[] mot = lettre.toCharArray();
/* 1566 */     int nb = 0;
/* 1567 */     for (int i = 0; i < mot.length; i++) {
/* 1568 */       if (mot[i] == c) {
/* 1569 */         nb++;
/*      */       }
/*      */     } 
/* 1572 */     return nb;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] split(String lettre, char sep) {
/* 1583 */     Vector<String> v = new Vector();
/* 1584 */     char[] mot = lettre.toCharArray();
/* 1585 */     char[] part = new char[mot.length];
/* 1586 */     int indicePart = 0;
/* 1587 */     for (int i = 0; i < mot.length; i++) {
/* 1588 */       if (mot[i] == sep) {
/* 1589 */         indicePart = 0;
/* 1590 */         v.add(String.valueOf(part).trim());
/* 1591 */         part = new char[mot.length];
/*      */       } else {
/* 1593 */         part[indicePart] = mot[i];
/* 1594 */         indicePart++;
/*      */       } 
/* 1596 */       if (i == mot.length - 1) {
/* 1597 */         v.add(String.valueOf(part).trim());
/*      */       }
/*      */     } 
/* 1600 */     String[] retour = new String[v.size()];
/* 1601 */     v.copyInto((Object[])retour);
/* 1602 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean estIlDedans(char[] liste, char car) {
/* 1613 */     for (int i = 0; i < liste.length; i++) {
/* 1614 */       if (liste[i] == car) {
/* 1615 */         return true;
/*      */       }
/*      */     } 
/* 1618 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] splitMultiple(String lettre) {
/* 1628 */     return split(lettre, listSeparator);
/*      */   }
/*      */   
/*      */   public static String[] split(String lettre, char[] sep) {
/* 1632 */     Vector<String> v = new Vector();
/* 1633 */     char[] mot = lettre.toCharArray();
/* 1634 */     char[] part = new char[100];
/* 1635 */     int indicePart = 0;
/* 1636 */     for (int i = 0; i < mot.length; i++) {
/* 1637 */       if (estIlDedans(sep, mot[i])) {
/* 1638 */         indicePart = 0;
/* 1639 */         v.add(String.valueOf(part).trim());
/* 1640 */         part = new char[100];
/*      */       } else {
/* 1642 */         part[indicePart] = mot[i];
/* 1643 */         indicePart++;
/*      */       } 
/* 1645 */       if (i == mot.length - 1) {
/* 1646 */         v.add(String.valueOf(part).trim());
/*      */       }
/*      */     } 
/* 1649 */     String[] retour = new String[v.size()];
/* 1650 */     v.copyInto((Object[])retour);
/* 1651 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getAnnee(String daty) {
/* 1665 */     return split(daty, "/")[2];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getAnnee(String daty, String separateur) {
/* 1673 */     return split(daty, separateur)[0];
/*      */   }
/*      */   
/*      */   public static int getAnnee(Date daty) {
/* 1677 */     GregorianCalendar eD = new GregorianCalendar();
/* 1678 */     eD.setTime(daty);
/* 1679 */     return eD.get(1);
/*      */   }
/*      */   
/*      */   public static int getMois(Date daty) {
/* 1683 */     GregorianCalendar eD = new GregorianCalendar();
/* 1684 */     eD.setTime(daty);
/* 1685 */     return eD.get(2) + 1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getMois(String daty) {
/* 1692 */     return completerInt(2, split(daty, "/")[1]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getJour(String daty) {
/* 1699 */     return completerInt(2, split(daty, "/")[0]);
/*      */   }
/*      */   
/*      */   public static int getMoisEnCours() {
/* 1703 */     Calendar a = Calendar.getInstance();
/* 1704 */     return a.get(2);
/*      */   }
/*      */   
/*      */   public static int getMoisEnCoursReel() {
/* 1708 */     Calendar a = Calendar.getInstance();
/* 1709 */     return a.get(2) + 1;
/*      */   }
/*      */   
/*      */   public static Timestamp transformer(Date d, String time) throws Exception {
/* 1713 */     String dateTimeString = d.toString() + " " + time;
/* 1714 */     SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
/* 1715 */     Date dt = format.parse(dateTimeString);
/* 1716 */     return new Timestamp(dt.getTime());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static double differenceEnHeure(Date d1, String time1, Date d2, String time2) throws Exception {
/* 1722 */     Timestamp ts1 = transformer(d1, time1);
/* 1723 */     Timestamp ts2 = transformer(d2, time2);
/*      */     
/* 1725 */     long diff = ts2.getTime() - ts1.getTime();
/*      */     
/* 1727 */     double diffMinutes = (diff / 3600000L);
/* 1728 */     return diffMinutes;
/*      */   }
/*      */   public static double differenceEnMinutes(Date d1, String time1, Date d2, String time2) throws Exception {
/* 1731 */     Timestamp ts1 = transformer(d1, time1);
/* 1732 */     Timestamp ts2 = transformer(d2, time2);
/*      */     
/* 1734 */     long diff = ts2.getTime() - ts1.getTime();
/*      */     
/* 1736 */     double diffMinutes = (diff / 60000L);
/* 1737 */     return diffMinutes;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compareDaty(Date supe, Date infe) {
/* 1749 */     GregorianCalendar eD = new GregorianCalendar();
/* 1750 */     GregorianCalendar eD2 = new GregorianCalendar();
/* 1751 */     Date sup = string_date("dd/MM/yyyy", formatterDaty(supe));
/* 1752 */     Date inf = string_date("dd/MM/yyyy", formatterDaty(infe));
/* 1753 */     eD.setTime(sup);
/* 1754 */     eD2.setTime(inf);
/* 1755 */     if (eD.getTime().getTime() > eD2.getTime().getTime()) {
/* 1756 */       return 1;
/*      */     }
/* 1758 */     if (eD.getTime().getTime() < eD2.getTime().getTime()) {
/* 1759 */       return -1;
/*      */     }
/* 1761 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int diffJourDaty(Date dMaxe, Date dMine) {
/* 1773 */     GregorianCalendar eD = new GregorianCalendar();
/* 1774 */     GregorianCalendar eD2 = new GregorianCalendar();
/* 1775 */     Date dMax = string_date("dd/MM/yyyy", formatterDaty(dMaxe));
/* 1776 */     Date dMin = string_date("dd/MM/yyyy", formatterDaty(dMine));
/*      */     
/* 1778 */     eD.setTime(dMax);
/* 1779 */     eD2.setTime(dMin);
/* 1780 */     if (dMaxe.equals(dMine)) {
/* 1781 */       return 0;
/*      */     }
/* 1783 */     double resultat = (eD.getTime().getTime() - eD2.getTime().getTime());
/* 1784 */     BigDecimal result = new BigDecimal(String.valueOf(eD.getTime().getTime() - eD2.getTime().getTime()));
/* 1785 */     BigDecimal retour = result.divide(new BigDecimal(String.valueOf(86400000)), 4);
/* 1786 */     return 1 + retour.intValue();
/*      */   }
/*      */   
/*      */   public static int diffJourDaty2(Date dMaxe, Date dMine) {
/* 1790 */     GregorianCalendar eD = new GregorianCalendar();
/* 1791 */     GregorianCalendar eD2 = new GregorianCalendar();
/* 1792 */     Date dMax = string_date("dd/MM/yyyy", formatterDaty(dMaxe));
/* 1793 */     Date dMin = string_date("dd/MM/yyyy", formatterDaty(dMine));
/* 1794 */     eD.setTime(dMax);
/* 1795 */     eD2.setTime(dMin);
/* 1796 */     if (dMaxe.equals(dMine)) {
/* 1797 */       return 1;
/*      */     }
/* 1799 */     double resultat = (eD.getTime().getTime() - eD2.getTime().getTime());
/* 1800 */     BigDecimal result = new BigDecimal(String.valueOf(eD.getTime().getTime() - eD2.getTime().getTime()));
/* 1801 */     BigDecimal retour = result.divide(new BigDecimal(String.valueOf(86400000)), 4);
/* 1802 */     return 1 + retour.intValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int diffMoisDaty(Date dMaxe, Date dMine) {
/* 1813 */     int result = 0, diffAnnee = 0, yMax = 0, yMin = 0, mMax = 0, mMin = 0;
/*      */     
/* 1815 */     if (dMaxe.getTime() < dMine.getTime()) {
/* 1816 */       Date temp = dMaxe;
/* 1817 */       dMaxe = dMine;
/* 1818 */       dMine = temp;
/*      */     } 
/* 1820 */     GregorianCalendar calMax = new GregorianCalendar();
/* 1821 */     GregorianCalendar calMin = new GregorianCalendar();
/* 1822 */     calMin.setTime(dMine);
/* 1823 */     calMax.setTime(dMaxe);
/* 1824 */     mMin = calMin.get(2);
/* 1825 */     mMax = calMax.get(2);
/* 1826 */     yMin = calMin.get(1);
/* 1827 */     yMax = calMax.get(1);
/* 1828 */     diffAnnee = yMax - yMin;
/* 1829 */     if (mMax < mMin) {
/* 1830 */       diffAnnee--;
/* 1831 */       result = 12 - mMin - mMax;
/*      */     } else {
/* 1833 */       result = mMax - mMin;
/*      */     } 
/* 1835 */     result += diffAnnee * 12;
/* 1836 */     return result;
/*      */   }
/*      */   
/*      */   public static int diffJourDaty(String dMax, String dMin) {
/* 1840 */     return diffJourDaty(string_date("dd/MM/yyyy", dMax), string_date("dd/MM/yyyy", dMin));
/*      */   }
/*      */   
/*      */   public static int diffMoisDaty(String dMax, String dMin) {
/* 1844 */     return diffMoisDaty(string_date("dd/MM/yyyy", dMax), string_date("dd/MM/yyyy", dMin));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replaceVirgule(String s) {
/* 1856 */     s = s.replace(',', '.');
/*      */     
/* 1858 */     return s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String supprimerEspace(String s) {
/* 1870 */     s = s.trim();
/*      */     
/* 1872 */     return s;
/*      */   }
/*      */   
/*      */   public static String[] splitPeriode(String periode) {
/* 1876 */     String[] ret = new String[2];
/* 1877 */     ret[0] = periode.substring(0, 4);
/* 1878 */     ret[1] = periode.substring(4);
/* 1879 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String enleverEspaceDoubleBase(String montantBase) {
/* 1889 */     String montant = "";
/* 1890 */     for (int i = 0; i < montantBase.length(); i++) {
/* 1891 */       char c = montantBase.charAt(i);
/* 1892 */       int j = c;
/* 1893 */       if (j != 160) {
/* 1894 */         montant = montant + c;
/*      */       }
/*      */     } 
/* 1897 */     return montant;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double stringToDouble(String s) {
/*      */     try {
/* 1909 */       String ns = replaceVirgule(s);
/*      */       
/* 1911 */       String nso = enleverNonChiffre(ns);
/* 1912 */       Double ger = new Double(nso);
/* 1913 */       double d = ger.doubleValue();
/* 1914 */       return d;
/* 1915 */     } catch (NumberFormatException ex) {
/* 1916 */       double d1 = 0.0D;
/*      */       
/* 1918 */       return d1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long stringToLong(String s) {
/*      */     try {
/* 1929 */       Long ger = new Long(s);
/* 1930 */       long l = ger.longValue();
/* 1931 */       return l;
/* 1932 */     } catch (NumberFormatException ex) {
/* 1933 */       ex.printStackTrace();
/*      */       
/* 1935 */       long l1 = 0L;
/* 1936 */       return l1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int[] findUniteDizaine(int nb) {
/*      */     try {
/* 1947 */       int[] ret = new int[2];
/* 1948 */       ret[0] = nb % 10;
/* 1949 */       ret[1] = nb - ret[0];
/* 1950 */       return ret;
/* 1951 */     } catch (NumberFormatException ex) {
/* 1952 */       ex.printStackTrace();
/*      */       
/* 1954 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formaterAr(String montant) {
/* 1964 */     if (montant.contains("E")) {
/* 1965 */       return formaterAr(Double.valueOf(montant).doubleValue());
/*      */     }
/* 1967 */     return formaterAr(stringToDouble(montant));
/*      */   }
/*      */ 
/*      */   
/*      */   public static String formaterAr(double montant, int minimumFractionDigit) {
/*      */     try {
/* 1973 */       if (montant == 0.0D) {
/* 1974 */         return "0";
/*      */       }
/* 1976 */       NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/*      */ 
/*      */       
/* 1979 */       nf.setMinimumFractionDigits(minimumFractionDigit);
/*      */       
/* 1981 */       String s = nf.format(montant);
/*      */       
/* 1983 */       String ret = s;
/* 1984 */       return ret;
/* 1985 */     } catch (Exception e) {
/* 1986 */       e.printStackTrace();
/*      */       
/* 1988 */       String s1 = null;
/* 1989 */       return s1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String doubleWithoutExponential(double val) {
/* 1999 */     String vals = String.format("%.2f", new Object[] { Double.valueOf(val) });
/* 2000 */     String[] temp = vals.split(",");
/* 2001 */     if (temp.length > 1 && temp[1].compareToIgnoreCase("00") == 0) {
/* 2002 */       vals = temp[0];
/* 2003 */     } else if (temp.length > 1 && temp[1].endsWith("0")) {
/* 2004 */       vals = temp[0] + "," + temp[1].substring(0, 1);
/*      */     } 
/* 2006 */     return replaceChar(vals, ",", ".");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String doubleWithoutExponential(double val, int decimals) {
/* 2017 */     StringBuilder pattern = new StringBuilder("0");
/* 2018 */     if (decimals > 0) {
/* 2019 */       pattern.append(".");
/* 2020 */       for (int i = 0; i < decimals; i++) {
/* 2021 */         pattern.append("#");
/*      */       }
/*      */     } 
/* 2024 */     DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
/* 2025 */     DecimalFormat df = new DecimalFormat(pattern.toString(), symbols);
/* 2026 */     return df.format(val);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String enleverExponentielleDouble(double montant) {
/* 2036 */     String ret = "0";
/* 2037 */     ret = (new DecimalFormat("#")).format(montant);
/* 2038 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formaterAr(double montant) {
/*      */     try {
/* 2049 */       if (montant == 0.0D) {
/* 2050 */         return "0";
/*      */       }
/* 2052 */       NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/*      */       
/* 2054 */       nf.setMaximumFractionDigits(10);
/*      */       
/* 2056 */       String s = nf.format(montant);
/* 2057 */       return s;
/* 2058 */     } catch (Exception e) {
/* 2059 */       e.printStackTrace();
/*      */       
/* 2061 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formaterSansVirgule(double montant) {
/*      */     try {
/* 2072 */       if (montant == 0.0D) {
/* 2073 */         return "0";
/*      */       }
/* 2075 */       NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/*      */ 
/*      */       
/* 2078 */       nf.setMinimumFractionDigits(0);
/* 2079 */       String s = nf.format(montant);
/* 2080 */       return s;
/* 2081 */     } catch (Exception e) {
/* 2082 */       e.printStackTrace();
/*      */       
/* 2084 */       String s1 = null;
/* 2085 */       return s1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formaterAr(long montant) {
/* 2095 */     return formaterAr(String.valueOf(montant));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formatterDaty(String daty) {
/* 2105 */     if (daty == null || daty.equalsIgnoreCase("null") || daty.isEmpty()) {
/* 2106 */       return "";
/*      */     }
/* 2108 */     daty = daty.replace("T", " ");
/*      */     
/* 2110 */     String[] parts = daty.split(" ");
/* 2111 */     String dateOrigin = parts[0];
/*      */     
/* 2113 */     if (dateOrigin.length() < 10) {
/* 2114 */       return "";
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 2119 */     String valiny = dateOrigin.substring(8, 10) + "/" + dateOrigin.substring(5, 7) + "/" + dateOrigin.substring(0, 4);
/*      */     
/* 2121 */     if (parts.length > 1) {
/* 2122 */       String dateSupll = parts[1];
/* 2123 */       if (dateSupll != null && !dateSupll.isEmpty() && dateSupll.length() >= 8)
/*      */       {
/*      */ 
/*      */         
/* 2127 */         valiny = valiny + " " + dateSupll.substring(0, 2) + ":" + dateSupll.substring(3, 5) + ":" + dateSupll.substring(6, 8);
/*      */       }
/*      */     } 
/*      */     
/* 2131 */     return valiny;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String ajouterDate(String date, int second) {
/* 2141 */     if (date == null || date.equalsIgnoreCase("null") || date.isEmpty()) {
/* 2142 */       return "";
/*      */     }
/*      */     
/*      */     try {
/* 2146 */       boolean hasTime = (date.trim().length() > 10);
/*      */       
/* 2148 */       String pattern = hasTime ? "yyyy-MM-dd HH:mm:ss" : "yyyy-MM-dd";
/* 2149 */       SimpleDateFormat sdf = new SimpleDateFormat(pattern);
/* 2150 */       sdf.setLenient(false);
/*      */       
/* 2152 */       Date parsed = sdf.parse(date.trim());
/* 2153 */       Date sqlDate = new Date(parsed.getTime());
/*      */ 
/*      */       
/* 2156 */       Date result = ajouterDate(sqlDate, second);
/*      */       
/* 2158 */       if (!hasTime) {
/* 2159 */         SimpleDateFormat sdfTime = new SimpleDateFormat("HH:mm:ss");
/* 2160 */         String timePart = sdfTime.format(result);
/*      */         
/* 2162 */         if (!timePart.equals("00:00:00")) {
/* 2163 */           return (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(result);
/*      */         }
/*      */       } 
/*      */       
/* 2167 */       return sdf.format(result);
/*      */     }
/* 2169 */     catch (ParseException e) {
/* 2170 */       return "";
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date ajouterDate(Date date, int second) {
/* 2182 */     if (date == null) {
/* 2183 */       return null;
/*      */     }
/*      */     
/* 2186 */     long newTime = date.getTime() + second * 1000L;
/* 2187 */     return new Date(newTime);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getDateRentreSemestre() throws Exception {
/* 2197 */     Connection c = null;
/* 2198 */     UtilDB util = new UtilDB();
/* 2199 */     Statement sta = null;
/* 2200 */     ResultSet rs = null;
/* 2201 */     Date max = null;
/*      */     try {
/* 2203 */       c = util.GetConn();
/* 2204 */       String param = "Select MAX(RENTRE) FROM RENTRESEMESTRE";
/* 2205 */       sta = c.createStatement();
/* 2206 */       rs = sta.executeQuery(param);
/* 2207 */       rs.next();
/* 2208 */       max = rs.getDate(1);
/* 2209 */     } catch (SQLException e) {
/* 2210 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 2212 */       if (sta != null) {
/* 2213 */         sta.close();
/*      */       }
/* 2215 */       if (rs != null) {
/* 2216 */         rs.close();
/*      */       }
/* 2218 */       util.close_connection();
/*      */     } 
/* 2220 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getTomorowDate() {
/* 2229 */     Calendar calendar = Calendar.getInstance();
/* 2230 */     calendar.add(5, 1);
/* 2231 */     return format(calendar.getTime());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String format(Date date) {
/* 2242 */     SimpleDateFormat fmt = new SimpleDateFormat("dd/MMM/yyyy");
/* 2243 */     String dateFormatted = fmt.format(date);
/*      */     
/* 2245 */     return dateFormatted;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double arrondir(double a, int apr) {
/*      */     try {
/* 2258 */       NumberFormat nf = NumberFormat.getInstance(Locale.GERMAN);
/* 2259 */       nf.setMaximumFractionDigits(apr);
/* 2260 */       Number retour = nf.parse(nf.format(a));
/* 2261 */       double d1 = retour.doubleValue();
/* 2262 */       return d1;
/* 2263 */     } catch (Exception e) {
/* 2264 */       double d = 1.0D;
/*      */       
/* 2266 */       return d;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String arrondirValeur(String valeur) {
/* 2275 */     if (valeur == null || valeur.isEmpty() || valeur.equalsIgnoreCase("-")) {
/* 2276 */       return valeur;
/*      */     }
/*      */ 
/*      */     
/* 2280 */     if (valeur.contains("<BR>")) {
/* 2281 */       String[] parties = valeur.split("<BR>");
/* 2282 */       String resultat = "";
/* 2283 */       for (int i = 0; i < parties.length; i++) {
/* 2284 */         if (i > 0) resultat = resultat + "<BR>"; 
/* 2285 */         resultat = resultat + arrondirValeurSimple(parties[i]);
/*      */       } 
/* 2287 */       return resultat;
/*      */     } 
/*      */     
/* 2290 */     return arrondirValeurSimple(valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String arrondirValeurSimple(String valeur) {
/* 2299 */     if (valeur == null || valeur.isEmpty() || valeur.equalsIgnoreCase("-")) {
/* 2300 */       return valeur;
/*      */     }
/*      */ 
/*      */     
/* 2304 */     double valeurDouble = stringToDouble(valeur);
/*      */ 
/*      */ 
/*      */     
/* 2308 */     String valeurNettoyee = replaceVirgule(enleverEspaceDoubleBase(valeur.trim()));
/* 2309 */     String valeurNettoyee2 = valeurNettoyee.replaceAll("\\s+", "");
/*      */ 
/*      */     
/* 2312 */     if (valeurDouble == 0.0D) {
/*      */       
/*      */       try {
/* 2315 */         double test = Double.parseDouble(valeurNettoyee2);
/* 2316 */         if (test == 0.0D)
/*      */         {
/* 2318 */           return formaterAr(0.0D);
/*      */         }
/* 2320 */       } catch (NumberFormatException e) {
/*      */         
/* 2322 */         return valeur;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 2327 */     long valeurArrondie = Math.round(valeurDouble);
/* 2328 */     return formaterAr(valeurArrondie);
/*      */   }
/*      */   
/*      */   public static String formatterDaty(Date daty) {
/* 2332 */     String retour = null;
/* 2333 */     return formatterDaty(String.valueOf(daty));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formatterDatySql(Date daty) {
/* 2343 */     String retour = null;
/* 2344 */     return formatterDaty(String.valueOf(daty));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date ajoutJourDateOuvrable(Date aDate, int nbDay) {
/*      */     try {
/* 2356 */       Date date = string_date("dd/MM/yyyy", ajoutJourDateStringOuvrable(aDate, nbDay));
/* 2357 */       return date;
/* 2358 */     } catch (Exception e) {
/* 2359 */       System.out.println("Error string_date :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/* 2360 */       e.printStackTrace();
/*      */       
/* 2362 */       Date date1 = null;
/* 2363 */       return date1;
/*      */     } 
/*      */   }
/*      */   public static String ajoutJourDateStringOuvrable(Date aDatee, int nbDay) {
/*      */     try {
/* 2368 */       GregorianCalendar eD = new GregorianCalendar();
/* 2369 */       Date aDate = string_date("dd/MM/yyyy", formatterDaty(aDatee));
/* 2370 */       eD.setTime(aDate);
/* 2371 */       int offset = 1;
/* 2372 */       int offsetSunday = 1;
/* 2373 */       int offsetSaturday = 2;
/* 2374 */       if (nbDay < 0) {
/* 2375 */         offset = -1;
/* 2376 */         offsetSunday = -2;
/* 2377 */         offsetSaturday = -1;
/*      */       } 
/* 2379 */       for (int i = 1; i <= Math.abs(nbDay); i++) {
/* 2380 */         eD.add(5, offset);
/* 2381 */         if (eD.get(7) == 7) {
/* 2382 */           eD.add(5, offsetSaturday);
/*      */         
/*      */         }
/* 2385 */         else if (eD.get(7) == 1) {
/* 2386 */           eD.add(5, offsetSunday);
/*      */         } 
/*      */       } 
/*      */       
/* 2390 */       String retour = null;
/* 2391 */       retour = String.valueOf(String.valueOf(completerInt(2, eD.get(5)))).concat("/");
/* 2392 */       retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour))))
/* 2393 */             .append(completerInt(2, eD.get(2) + 1)).append("/")));
/* 2394 */       retour = String.valueOf(retour) + String.valueOf(completerInt(4, eD.get(1)));
/* 2395 */       String s1 = retour;
/* 2396 */       return s1;
/* 2397 */     } catch (Exception e) {
/* 2398 */       System.out.println("Error string_date :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2400 */       String s = null;
/* 2401 */       return s;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String ajoutMoisDateString(Date aDatee, int nbMois) {
/*      */     try {
/* 2413 */       GregorianCalendar eD = new GregorianCalendar();
/* 2414 */       GregorianCalendar eD2 = new GregorianCalendar();
/* 2415 */       Date aDate = string_date("dd/MM/yyyy", formatterDaty(aDatee));
/* 2416 */       eD.setTime(aDate);
/* 2417 */       int offset = 1;
/* 2418 */       int offsetSunday = 1;
/* 2419 */       int offsetSaturday = 2;
/* 2420 */       if (nbMois < 0) {
/* 2421 */         offset = -1;
/* 2422 */         offsetSunday = -2;
/* 2423 */         offsetSaturday = -1;
/*      */       } 
/* 2425 */       for (int i = 1; i <= Math.abs(nbMois); i++) {
/* 2426 */         eD.add(2, offset);
/*      */       }
/*      */       
/* 2429 */       eD2.setTime(eD.getTime());
/* 2430 */       if (eD.get(2) == eD2.get(2) && testFinDuMois(aDate))
/*      */         while (true) {
/* 2432 */           eD2.add(5, 1);
/* 2433 */           if (eD.get(2) != eD2.get(2)) {
/* 2434 */             eD2.add(5, -1); break;
/*      */           } 
/* 2436 */         }   String retour = null;
/* 2437 */       retour = String.valueOf(String.valueOf(completerInt(2, eD2.get(5)))).concat("/");
/* 2438 */       retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour))))
/* 2439 */             .append(completerInt(2, eD2.get(2) + 1)).append("/")));
/* 2440 */       retour = String.valueOf(retour) + String.valueOf(completerInt(4, eD2.get(1)));
/* 2441 */       String s1 = retour;
/* 2442 */       return s1;
/* 2443 */     } catch (Exception e) {
/* 2444 */       System.out.println("Error string_date :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2446 */       String s = null;
/* 2447 */       return s;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean testFinDuMois(Date aDatee) {
/* 2457 */     GregorianCalendar eD = new GregorianCalendar();
/* 2458 */     Date aDate = string_date("dd/MM/yyyy", formatterDaty(aDatee));
/* 2459 */     eD.setTime(aDate);
/* 2460 */     GregorianCalendar eD2 = new GregorianCalendar();
/* 2461 */     eD2.setTime(eD.getTime());
/* 2462 */     eD2.add(5, 1);
/* 2463 */     return (eD.get(2) != eD2.get(2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double getMaxListeDouble(double[] liste) {
/* 2473 */     double max = liste[0];
/* 2474 */     for (int i = 1; i < liste.length; i++) {
/* 2475 */       if (liste[i] >= max) {
/* 2476 */         max = liste[i];
/*      */       }
/*      */     } 
/* 2479 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String ajoutJourDateString(Date aDatee, int nbDay) {
/*      */     try {
/* 2491 */       GregorianCalendar eD = new GregorianCalendar();
/* 2492 */       Date aDate = string_date("dd/MM/yyyy", formatterDaty(aDatee));
/* 2493 */       eD.setTime(aDate);
/* 2494 */       int offset = 1;
/* 2495 */       int offsetSunday = 1;
/* 2496 */       int offsetSaturday = 2;
/* 2497 */       if (nbDay < 0) {
/* 2498 */         offset = -1;
/* 2499 */         offsetSunday = -2;
/* 2500 */         offsetSaturday = -1;
/*      */       } 
/* 2502 */       for (int i = 1; i <= Math.abs(nbDay); i++) {
/* 2503 */         eD.add(5, offset);
/*      */       }
/*      */       
/* 2506 */       String retour = null;
/* 2507 */       retour = String.valueOf(String.valueOf(completerInt(2, eD.get(5)))).concat("/");
/* 2508 */       retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour))))
/* 2509 */             .append(completerInt(2, eD.get(2) + 1)).append("/")));
/* 2510 */       retour = String.valueOf(retour) + String.valueOf(completerInt(4, eD.get(1)));
/* 2511 */       String s1 = retour;
/* 2512 */       return s1;
/* 2513 */     } catch (Exception e) {
/* 2514 */       System.out.println("Error ajoutJourDateString :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2516 */       String s = null;
/* 2517 */       return s;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String soustraireJourDate(int nbDay) {
/*      */     try {
/* 2528 */       Calendar cal = Calendar.getInstance();
/* 2529 */       cal.add(5, -nbDay);
/* 2530 */       return datetostring(cal.getTime());
/* 2531 */     } catch (Exception e) {
/* 2532 */       System.out.println("Error ajoutJourDate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2534 */       String date1 = "";
/* 2535 */       return date1;
/*      */     } 
/*      */   }
/*      */   public static Date ajoutJourDate(Date aDate, int nbDay) {
/*      */     try {
/* 2540 */       Date date = string_date("dd/MM/yyyy", ajoutJourDateString(aDate, nbDay));
/* 2541 */       return date;
/* 2542 */     } catch (Exception e) {
/* 2543 */       System.out.println("Error ajoutJourDate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2545 */       Date date1 = null;
/* 2546 */       return date1;
/*      */     } 
/*      */   }
/*      */   public static Date ajoutMoisDate(Date aDate, int nbMois) {
/*      */     try {
/* 2551 */       Date date = string_date("dd/MM/yyyy", ajoutMoisDateString(aDate, nbMois));
/* 2552 */       return date;
/* 2553 */     } catch (Exception e) {
/* 2554 */       System.out.println("Error ajoutMoisDate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2556 */       Date date1 = null;
/* 2557 */       return date1;
/*      */     } 
/*      */   }
/*      */   public static Date ajoutJourDate(String daty, int jour) {
/*      */     try {
/* 2562 */       Date date = ajoutJourDate(string_date("dd/MM/yyyy", daty), jour);
/* 2563 */       return date;
/* 2564 */     } catch (Exception e) {
/* 2565 */       System.out.println("Error ajoutJourDate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2567 */       Date date1 = null;
/* 2568 */       return date1;
/*      */     } 
/*      */   }
/*      */   public static Date string_date(String patterne, String daty) {
/*      */     try {
/* 2573 */       if (daty == null || daty.compareTo("") == 0) {
/* 2574 */         return null;
/*      */       }
/* 2576 */       SimpleDateFormat formatter = new SimpleDateFormat(patterne);
/* 2577 */       formatter.applyPattern(patterne);
/* 2578 */       formatter.setTimeZone(TimeZone.getTimeZone("EUROPE"));
/* 2579 */       String annee = getAnnee(daty);
/* 2580 */       int anneecours = getAneeEnCours();
/* 2581 */       int siecl = anneecours / 100;
/* 2582 */       if ((annee.toCharArray()).length == 2) {
/* 2583 */         annee = String.valueOf(siecl) + annee;
/*      */       }
/* 2585 */       daty = getJour(daty) + "/" + getMois(daty) + "/" + annee;
/* 2586 */       Date hiredate = new Date(formatter.parse(daty).getTime());
/* 2587 */       Date date1 = hiredate;
/* 2588 */       return date1;
/* 2589 */     } catch (Exception e) {
/* 2590 */       System.out.println("Error string_date wawawawa :" + e.getMessage());
/*      */       
/* 2592 */       Date date = dateDuJourSql();
/* 2593 */       return date;
/*      */     } 
/*      */   }
/*      */   public static Date stringToDate(String pattern, String daty) {
/*      */     try {
/* 2598 */       SimpleDateFormat formatter = new SimpleDateFormat(pattern);
/* 2599 */       Date hiredate = formatter.parse(daty);
/* 2600 */       Date date1 = hiredate;
/* 2601 */       return date1;
/* 2602 */     } catch (Exception e) {
/* 2603 */       System.out.println("Error stringTodate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2605 */       Date date = null;
/* 2606 */       return date;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int randomizer(int max) {
/*      */     int retour;
/* 2617 */     for (retour = 0; retour <= 0; retour = r.nextInt(max));
/*      */     
/* 2619 */     return retour;
/*      */   }
/*      */   
/*      */   public String randomizer_daty(int annee) {
/* 2623 */     int mois = r.nextInt(13);
/* 2624 */     int jour = r.nextInt(31);
/* 2625 */     String retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(jour))))
/* 2626 */           .append("/").append(mois).append("/").append(annee)));
/* 2627 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getNbTuple(String nomTable) {
/* 2637 */     Connection c = null;
/* 2638 */     UtilDB util = new UtilDB();
/*      */     
/*      */     try {
/* 2641 */       c = util.GetConn();
/* 2642 */       String param = "select count(*) from ".concat(String.valueOf(String.valueOf(nomTable)));
/* 2643 */       Statement sta = c.createStatement();
/* 2644 */       ResultSet rs = sta.executeQuery(param);
/* 2645 */       rs.next();
/* 2646 */       int i = rs.getInt(1);
/* 2647 */       return i;
/* 2648 */     } catch (SQLException e) {
/* 2649 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2651 */       int j = 0;
/* 2652 */       return j;
/*      */     } finally {
/* 2654 */       util.close_connection();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getNbEliminatoire(String nomTable, String critere, String apwhere) {
/* 2667 */     Connection c = null;
/* 2668 */     UtilDB util = new UtilDB();
/*      */     
/*      */     try {
/* 2671 */       c = util.GetConn();
/* 2672 */       String param = String.valueOf(String.valueOf((new StringBuffer("select count(")).append(critere)
/* 2673 */             .append(") from ").append(nomTable).append(" where ").append(apwhere)));
/* 2674 */       Statement sta = c.createStatement();
/* 2675 */       ResultSet rs = sta.executeQuery(param);
/* 2676 */       rs.next();
/* 2677 */       int i = rs.getInt(1);
/* 2678 */       return i;
/* 2679 */     } catch (SQLException e) {
/* 2680 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2682 */       int j = 0;
/* 2683 */       return j;
/*      */     } finally {
/* 2685 */       util.close_connection();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxColonneFactFin(String daty) {
/* 2696 */     UtilDB util = new UtilDB();
/* 2697 */     Connection c = null;
/* 2698 */     PreparedStatement cs = null;
/* 2699 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 2702 */       String an = getAnnee(daty);
/* 2703 */       c = null;
/* 2704 */       c = util.GetConn();
/* 2705 */       cs = c.prepareStatement(
/* 2706 */           String.valueOf(String.valueOf((new StringBuffer("select * from  seqFact where daty<='31/12/"))
/* 2707 */               .append(an).append("' and daty>='01/01/").append(an).append("'"))));
/* 2708 */       rs = cs.executeQuery();
/* 2709 */       int i = 0;
/* 2710 */       if (rs.next()) {
/* 2711 */         i++;
/*      */       }
/* 2713 */       if (i == 0) {
/* 2714 */         int k = 0;
/* 2715 */         return k;
/*      */       } 
/* 2717 */       int l = (new Integer(rs.getString(1))).intValue();
/* 2718 */       return l;
/* 2719 */     } catch (SQLException e) {
/* 2720 */       System.out.println("getMaxSeq : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2722 */       int j = 0;
/* 2723 */       return j;
/*      */     } finally {
/*      */       try {
/* 2726 */         if (c != null) {
/* 2727 */           c.close();
/*      */         }
/* 2729 */         if (cs != null) {
/* 2730 */           cs.close();
/*      */         }
/* 2732 */         if (rs != null) {
/* 2733 */           rs.close();
/*      */         }
/* 2735 */         util.close_connection();
/* 2736 */       } catch (SQLException e) {
/* 2737 */         System.out.println("Erreur Fermeture SQL RechercheType "
/* 2738 */             .concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public static int getMaxSeqDirecte(String ns, Connection c) throws Exception {
/* 2743 */     Statement sta = null;
/* 2744 */     ResultSet rs = null;
/*      */     try {
/* 2746 */       sta = c.createStatement();
/* 2747 */       sta.executeQuery("select " + ns + ".nextval from dual");
/* 2748 */       rs = sta.getResultSet();
/* 2749 */       rs.next();
/* 2750 */       return rs.getInt(1);
/*      */     }
/* 2752 */     catch (Exception e) {
/* 2753 */       throw e;
/*      */     } finally {
/*      */       
/* 2756 */       if (rs != null) rs.close(); 
/* 2757 */       if (sta != null) sta.close();
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxSeq(String nomProcedure, Connection c) throws Exception {
/* 2771 */     CallableStatement cs = null;
/* 2772 */     ResultSet rs = null;
/*      */     try {
/* 2774 */       PropertiesLoader loader = PropertiesLoader.getInstance();
/* 2775 */       Properties properties = loader.getProperties();
/* 2776 */       if (properties.getProperty("apj.connection.driver") == null || properties.getProperty("apj.connection.driver").contains("oracle")) {
/*      */ 
/*      */         
/* 2779 */         cs = c.prepareCall("select " + nomProcedure + " from dual");
/*      */       }
/* 2781 */       else if (properties.getProperty("apj.connection.driver").contains("postgresql")) {
/*      */         
/* 2783 */         cs = c.prepareCall(String.valueOf(String.valueOf((new StringBuffer("select ")).append(nomProcedure).append("()"))));
/*      */       } 
/* 2785 */       rs = cs.executeQuery();
/* 2786 */       rs.next();
/* 2787 */       int i = rs.getInt(1);
/* 2788 */       return i;
/* 2789 */     } catch (Exception e) {
/* 2790 */       throw e;
/*      */     } finally {
/* 2792 */       if (rs != null) {
/* 2793 */         rs.close();
/*      */       }
/* 2795 */       if (cs != null) {
/* 2796 */         cs.close();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxSeq(String nomProcedure) {
/* 2808 */     UtilDB util = new UtilDB();
/* 2809 */     Connection c = null;
/*      */     try {
/* 2811 */       c = util.GetConn();
/* 2812 */       return getMaxSeq(nomProcedure, c);
/* 2813 */     } catch (Exception eu) {
/* 2814 */       eu.printStackTrace();
/*      */     } finally {
/*      */       try {
/* 2817 */         if (c != null) {
/* 2818 */           c.close();
/*      */         }
/* 2820 */       } catch (Exception e) {
/* 2821 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/* 2824 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMaxNum(String nomTable, String nomColonne, String where) throws Exception {
/* 2837 */     Connection c = null;
/* 2838 */     UtilDB util = new UtilDB();
/* 2839 */     Statement sta = null;
/* 2840 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 2843 */       c = util.GetConn();
/*      */       
/* 2845 */       String param = "select max(" + nomColonne + ") from " + nomTable + " where " + where;
/* 2846 */       sta = c.createStatement();
/* 2847 */       rs = sta.executeQuery(param);
/* 2848 */       int i = 0;
/* 2849 */       if (rs.next()) {
/* 2850 */         i = rs.getInt(1);
/*      */       }
/* 2852 */       return i;
/* 2853 */     } catch (SQLException e) {
/* 2854 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2856 */       int j = 0;
/* 2857 */       return j;
/*      */     } finally {
/* 2859 */       if (sta != null) {
/* 2860 */         sta.close();
/*      */       }
/* 2862 */       if (rs != null) {
/* 2863 */         rs.close();
/*      */       }
/* 2865 */       util.close_connection();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static int getMaxNum(String nomTable, String nomColonne) throws Exception {
/* 2870 */     Connection c = null;
/* 2871 */     UtilDB util = new UtilDB();
/* 2872 */     Statement sta = null;
/* 2873 */     ResultSet rs = null;
/*      */     
/*      */     try {
/* 2876 */       c = util.GetConn();
/* 2877 */       String param = String.valueOf(String.valueOf((new StringBuffer("select max("))
/* 2878 */             .append(nomColonne).append(") from ").append(nomTable)));
/* 2879 */       sta = c.createStatement();
/* 2880 */       rs = sta.executeQuery(param);
/* 2881 */       rs.next();
/* 2882 */       int i = 1 + rs.getInt(1);
/* 2883 */       return i;
/* 2884 */     } catch (SQLException e) {
/* 2885 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 2887 */       int j = 0;
/* 2888 */       return j;
/*      */     } finally {
/* 2890 */       if (sta != null) {
/* 2891 */         sta.close();
/*      */       }
/* 2893 */       if (rs != null) {
/* 2894 */         rs.close();
/*      */       }
/* 2896 */       util.close_connection();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getMaxColonne(String nomTable, String nomColonne, String nomCritere, String attributCritere) throws Exception {
/* 2912 */     Connection c = null;
/* 2913 */     UtilDB util = new UtilDB();
/* 2914 */     Statement sta = null;
/* 2915 */     ResultSet rs = null;
/* 2916 */     String max = "";
/*      */     try {
/* 2918 */       c = util.GetConn();
/* 2919 */       String param = String.valueOf(
/* 2920 */           String.valueOf((new StringBuffer("select max(")).append(nomColonne).append(") from ").append(nomTable)
/* 2921 */             .append(" where ").append(nomCritere).append("='").append(attributCritere).append("'")));
/* 2922 */       sta = c.createStatement();
/* 2923 */       rs = sta.executeQuery(param);
/* 2924 */       rs.next();
/* 2925 */       max = rs.getString(1);
/* 2926 */     } catch (SQLException e) {
/* 2927 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 2929 */       if (sta != null) {
/* 2930 */         sta.close();
/*      */       }
/* 2932 */       if (rs != null) {
/* 2933 */         rs.close();
/*      */       }
/* 2935 */       util.close_connection();
/*      */     } 
/* 2937 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getMaxColonneMultiCritere(String nomTable, String nomColonne, String whereCritereContact) throws Exception {
/* 2951 */     Connection c = null;
/* 2952 */     UtilDB util = new UtilDB();
/* 2953 */     Statement sta = null;
/* 2954 */     ResultSet rs = null;
/* 2955 */     String max = "";
/*      */     try {
/* 2957 */       c = util.GetConn();
/* 2958 */       String param = String.valueOf(String.valueOf((new StringBuffer("select max(")).append(nomColonne)
/* 2959 */             .append(") from ").append(nomTable).append(whereCritereContact)));
/* 2960 */       sta = c.createStatement();
/* 2961 */       rs = sta.executeQuery(param);
/* 2962 */       rs.next();
/* 2963 */       max = rs.getString(1);
/* 2964 */     } catch (SQLException e) {
/* 2965 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 2967 */       if (sta != null) {
/* 2968 */         sta.close();
/*      */       }
/* 2970 */       if (rs != null) {
/* 2971 */         rs.close();
/*      */       }
/* 2973 */       util.close_connection();
/*      */     } 
/* 2975 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String updateColonne(String nomTable, String nomColonne, String critere, String val, String valCritere) throws Exception {
/* 2991 */     Connection c = null;
/* 2992 */     UtilDB util = new UtilDB();
/* 2993 */     Statement sta = null;
/* 2994 */     int rs = 0;
/* 2995 */     String max = "";
/*      */     try {
/* 2997 */       c = util.GetConn();
/* 2998 */       c.setAutoCommit(false);
/* 2999 */       String param = String.valueOf(String.valueOf((new StringBuffer("update ")).append(nomTable).append(" set ")
/* 3000 */             .append(nomColonne).append("='").append(val).append("' where ").append(critere).append("='")
/* 3001 */             .append(valCritere).append("'")));
/* 3002 */       sta = c.createStatement();
/* 3003 */       rs = sta.executeUpdate(param);
/* 3004 */       c.commit();
/* 3005 */     } catch (SQLException e) {
/* 3006 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 3008 */       if (sta != null) {
/* 3009 */         sta.close();
/*      */       }
/* 3011 */       if (c != null) {
/* 3012 */         c.close();
/*      */       }
/*      */     } 
/* 3015 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getSommeColonneMultiCritere(String nomTable, String nomColonne, String whereCritereContact) throws Exception {
/* 3029 */     Connection c = null;
/* 3030 */     UtilDB util = new UtilDB();
/* 3031 */     Statement sta = null;
/* 3032 */     ResultSet rs = null;
/* 3033 */     int sum = 0;
/*      */     try {
/* 3035 */       c = util.GetConn();
/* 3036 */       String param = String.valueOf(String.valueOf((new StringBuffer("select sum(")).append(nomColonne)
/* 3037 */             .append(") from ").append(nomTable).append(" where ").append(whereCritereContact)));
/* 3038 */       sta = c.createStatement();
/* 3039 */       rs = sta.executeQuery(param);
/* 3040 */       rs.next();
/* 3041 */       sum = rs.getInt(1);
/* 3042 */     } catch (SQLException e) {
/* 3043 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 3045 */       if (sta != null) {
/* 3046 */         sta.close();
/*      */       }
/* 3048 */       if (rs != null) {
/* 3049 */         rs.close();
/*      */       }
/* 3051 */       util.close_connection();
/*      */     } 
/* 3053 */     return sum;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getNombreJourMois(String mois, String an) {
/*      */     try {
/* 3065 */       String datyInf = getBorneDatyMoisAnnee(mois, an)[0];
/* 3066 */       String datySup = getBorneDatyMoisAnnee(mois, an)[1];
/* 3067 */       int j = diffJourDaty(datySup, datyInf);
/* 3068 */       return j;
/* 3069 */     } catch (Exception e) {
/* 3070 */       System.out.println("getNombreJourMois : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 3072 */       int i = 0;
/* 3073 */       return i;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getNombreJourMois(String daty) {
/*      */     try {
/* 3085 */       String mois = getMois(daty);
/* 3086 */       String an = getAnnee(daty);
/* 3087 */       int j = getNombreJourMois(mois, an);
/* 3088 */       return j;
/* 3089 */     } catch (Exception e) {
/* 3090 */       System.out.println("getNombreJourMois : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 3092 */       int i = 0;
/* 3093 */       return i;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date stringDate(String daty) {
/* 3103 */     if (daty == null || daty.compareTo("") == 0) {
/* 3104 */       return null;
/*      */     }
/* 3106 */     Date sqlDate = null;
/*      */     try {
/* 3108 */       SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
/* 3109 */       Date date = sdf.parse(daty);
/* 3110 */       sqlDate = new Date(date.getTime());
/* 3111 */     } catch (Exception e) {
/* 3112 */       System.out.println("Error stringDate :" + e.getMessage());
/*      */     } 
/* 3114 */     return sqlDate;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String completerInt(int longuerChaine, int nombre) {
/* 3125 */     String zero = null;
/* 3126 */     zero = "";
/* 3127 */     for (int i = 0; i < longuerChaine - String.valueOf(nombre).length(); i++) {
/* 3128 */       zero = String.valueOf(String.valueOf(zero)).concat("0");
/*      */     }
/*      */     
/* 3131 */     return String.valueOf(zero) + String.valueOf(String.valueOf(nombre));
/*      */   }
/*      */   
/*      */   public static String completerInt(int longuerChaine, String nombre2) {
/* 3135 */     int nombre = stringToInt(nombre2);
/* 3136 */     return completerInt(longuerChaine, nombre);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String heureCourante() {
/* 3155 */     return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String heureCouranteHMS() {
/* 3172 */     return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String heureCouranteHM() {
/* 3181 */     Calendar a = Calendar.getInstance();
/* 3182 */     String retour = null;
/* 3183 */     retour = String.valueOf(String.valueOf(completerInt(2, a.get(11)))).concat(":");
/* 3184 */     retour = String.valueOf(String.valueOf((new StringBuffer(
/* 3185 */             String.valueOf(String.valueOf(retour)))).append(completerInt(2, a.get(12)))));
/* 3186 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String dateDuJour() {
/* 3195 */     Calendar a = Calendar.getInstance();
/* 3196 */     String retour = null;
/* 3197 */     retour = String.valueOf(String.valueOf(completerInt(2, a.get(5)))).concat("/");
/* 3198 */     retour = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(retour))))
/* 3199 */           .append(completerInt(2, a.get(2) + 1)).append("/")));
/* 3200 */     retour = String.valueOf(retour) + String.valueOf(completerInt(4, a.get(1)));
/* 3201 */     return retour;
/*      */   }
/*      */   
/*      */   public static Date dateDuJourSql() {
/* 3205 */     return string_date("dd/MM/yyyy", dateDuJour());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String annulerZero(int nombre) {
/* 3214 */     if (nombre == 0) {
/* 3215 */       return " ";
/*      */     }
/* 3217 */     return String.valueOf(nombre);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Vector intersecter(ClassMAPTable[] objet1, ClassMAPTable[] objet2) {
/* 3229 */     Vector<ClassMAPTable> retour = new Vector();
/* 3230 */     int dim1 = objet1.length;
/* 3231 */     int dim2 = objet2.length;
/* 3232 */     int nbEgaux = 0;
/* 3233 */     for (int i = 0; i < dim1; i++) {
/* 3234 */       String cle1 = objet1[i].getTuppleID();
/* 3235 */       for (int j = 0; j < dim2; j++) {
/* 3236 */         String cle2 = objet2[j].getTuppleID();
/* 3237 */         if (cle1.compareTo(cle2) == 0) {
/* 3238 */           retour.add(nbEgaux, objet2[j]);
/* 3239 */           nbEgaux++;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 3244 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] intersectionIgnoreCasse(String[] tableau1, String[] tableau2) {
/* 3255 */     if (tableau1 == null || tableau2 == null || tableau1.length == 0 || tableau2.length == 0) {
/* 3256 */       return new String[0];
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3263 */     Set<String> set2 = (Set<String>)Arrays.<String>stream(tableau2).filter(Objects::nonNull).map(String::toLowerCase).collect(Collectors.toSet());
/*      */ 
/*      */     
/* 3266 */     return (String[])Arrays.<String>stream(tableau1)
/* 3267 */       .filter(Objects::nonNull)
/* 3268 */       .map(String::trim)
/* 3269 */       .distinct()
/* 3270 */       .filter(element -> set2.contains(element.toLowerCase()))
/* 3271 */       .toArray(x$0 -> new String[x$0]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Vector intersecter(Vector<ClassMAPTable> objet1, Vector<ClassMAPTable> objet2) {
/* 3282 */     Vector<ClassMAPTable> retour = new Vector();
/* 3283 */     int dim1 = objet1.size();
/* 3284 */     int dim2 = objet2.size();
/* 3285 */     int nbEgaux = 0;
/* 3286 */     for (int i = 0; i < dim1; i++) {
/* 3287 */       ClassMAPTable temp = objet1.elementAt(i);
/* 3288 */       String cle1 = temp.getTuppleID();
/* 3289 */       for (int j = 0; j < dim2; j++) {
/* 3290 */         ClassMAPTable temp2 = objet2.elementAt(j);
/* 3291 */         String cle2 = temp2.getTuppleID();
/* 3292 */         if (cle1.compareTo(cle2) == 0) {
/* 3293 */           retour.add(nbEgaux, temp2);
/* 3294 */           nbEgaux++;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 3300 */     return retour;
/*      */   }
/*      */   
/*      */   public static boolean intersecterIgnoreCase(String ref, String valeur, ClassMAPTable[] objet1) {
/* 3304 */     int dim1 = objet1.length;
/* 3305 */     int nbEgaux = 0;
/* 3306 */     for (int i = 0; i < dim1; i++) {
/* 3307 */       String cle1 = objet1[i].getTuppleID();
/* 3308 */       if (ref.compareTo(cle1) == 0) {
/* 3309 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 3313 */     return false;
/*      */   }
/*      */   
/*      */   public static boolean intersecter(String ref, ClassMAPTable[] objet1) {
/* 3317 */     int dim1 = objet1.length;
/* 3318 */     int nbEgaux = 0;
/* 3319 */     for (int i = 0; i < dim1; i++) {
/* 3320 */       String cle1 = objet1[i].getTuppleID();
/* 3321 */       if (ref.compareTo(cle1) == 0) {
/* 3322 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 3326 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersecter(String ref, Vector<ClassMAPTable> objet1) {
/* 3337 */     int dim1 = objet1.size();
/* 3338 */     int nbEgaux = 0;
/* 3339 */     if (objet1 != null) {
/* 3340 */       for (int i = 0; i < dim1; i++) {
/* 3341 */         ClassMAPTable temp = objet1.elementAt(i);
/* 3342 */         String cle1 = temp.getTuppleID();
/* 3343 */         if (ref.compareTo(cle1) == 0) {
/* 3344 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 3349 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object[] toArray(Vector v) {
/* 3359 */     Object[] retour = new Object[v.size()];
/* 3360 */     for (int i = 0; i < v.size(); i++) {
/* 3361 */       retour[i] = v.elementAt(i);
/*      */     }
/*      */     
/* 3364 */     return retour;
/*      */   }
/*      */   
/*      */   public static String getRequest(String temp) {
/* 3368 */     if (temp == null || temp.compareTo("") == 0) {
/* 3369 */       return "";
/*      */     }
/* 3371 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getValeurNonNull(String temp) {
/* 3382 */     if (temp == null || temp.compareTo("") == 0) {
/* 3383 */       return "%";
/*      */     }
/* 3385 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String makePK(int longPK, String indPk, String nomProcedureSequence) throws Exception {
/* 3399 */     int maxSeq = getMaxSeq(nomProcedureSequence);
/* 3400 */     String nombre = completerInt(longPK, maxSeq);
/* 3401 */     return String.valueOf(indPk) + String.valueOf(nombre);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] getNomColonne(Object a) {
/* 3411 */     String[] retour = null;
/* 3412 */     Field[] f = a.getClass().getDeclaredFields();
/* 3413 */     retour = new String[f.length];
/* 3414 */     for (int i = 0; i < f.length; i++) {
/* 3415 */       retour[i] = f[i].getName();
/*      */     }
/*      */     
/* 3418 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] getNomColonne(Object a, String typ) {
/* 3429 */     String[] retour = null;
/* 3430 */     Field[] f = a.getClass().getFields();
/* 3431 */     Vector<String> v = new Vector();
/* 3432 */     for (int i = 0; i < f.length; i++) {
/* 3433 */       if (typ.compareToIgnoreCase("nombre") == 0 && (
/* 3434 */         f[i].getType().getName().compareToIgnoreCase("int") == 0 || f[i]
/* 3435 */         .getType().getName().compareToIgnoreCase("double") == 0 || f[i]
/* 3436 */         .getType().getName().compareToIgnoreCase("float") == 0 || f[i]
/* 3437 */         .getType().getName().compareToIgnoreCase("short") == 0)) {
/* 3438 */         v.add(f[i].getName());
/*      */       }
/*      */       
/* 3441 */       if (typ.compareToIgnoreCase("chaine") == 0 && 
/* 3442 */         f[i].getType().getName().compareToIgnoreCase("String") == 0) {
/* 3443 */         v.add(f[i].getName());
/*      */       }
/*      */     } 
/*      */     
/* 3447 */     retour = new String[v.size()];
/* 3448 */     v.copyInto((Object[])retour);
/* 3449 */     return retour;
/*      */   }
/*      */   
/*      */   public static String cryptWord(String mot) {
/* 3453 */     int niveau = (int)Math.round(Math.random() * 10.0D);
/* 3454 */     int sens = (int)Math.round(Math.random());
/* 3455 */     if (niveau == 0) {
/* 3456 */       niveau = -5;
/*      */     }
/* 3458 */     return cryptWord(mot, niveau, sens);
/*      */   }
/*      */   
/*      */   public static String cryptWord(String mot, int niveauCrypt, int croissante) {
/* 3462 */     if (croissante == 0) {
/* 3463 */       return cryptWord(mot, niveauCrypt, true);
/*      */     }
/* 3465 */     return cryptWord(mot, niveauCrypt, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public static String cryptWord(String mot, int niveauCrypt, boolean croissante) {
/* 3470 */     char[] ar = mot.toCharArray();
/* 3471 */     char[] retour = new char[ar.length];
/*      */     
/* 3473 */     if (croissante) {
/* 3474 */       for (int i = 0; i < ar.length; i++) {
/* 3475 */         int k = Character.getNumericValue(ar[i]);
/* 3476 */         if (k < 36 - niveauCrypt) {
/* 3477 */           retour[i] = Character.forDigit(k + niveauCrypt, 36);
/*      */         } else {
/* 3479 */           retour[i] = ar[i];
/*      */         } 
/*      */       } 
/*      */     } else {
/* 3483 */       for (int i = 0; i < ar.length; i++) {
/* 3484 */         int k = Character.getNumericValue(ar[i]);
/* 3485 */         if (k > niveauCrypt - 1) {
/* 3486 */           retour[i] = Character.forDigit(k - niveauCrypt, 36);
/*      */         } else {
/* 3488 */           retour[i] = ar[i];
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 3493 */     return new String(retour);
/*      */   }
/*      */   
/*      */   public static String unCryptWord(String mot, int niveauCrypt, boolean croissante) {
/* 3497 */     char[] ar = mot.toCharArray();
/* 3498 */     char[] retour = new char[ar.length];
/*      */     
/* 3500 */     if (croissante) {
/* 3501 */       for (int i = 0; i < ar.length; i++) {
/* 3502 */         int k = Character.getNumericValue(ar[i]);
/* 3503 */         if (k < 36 - niveauCrypt) {
/* 3504 */           retour[i] = Character.forDigit(k - niveauCrypt, 36);
/*      */         } else {
/* 3506 */           retour[i] = ar[i];
/*      */         } 
/*      */       } 
/*      */     } else {
/* 3510 */       for (int i = 0; i < ar.length; i++) {
/* 3511 */         int k = Character.getNumericValue(ar[i]);
/* 3512 */         if (k > niveauCrypt - 1) {
/* 3513 */           retour[i] = Character.forDigit(k + niveauCrypt, 36);
/*      */         } else {
/* 3515 */           retour[i] = ar[i];
/*      */         } 
/*      */       } 
/*      */     } 
/* 3519 */     return new String(retour);
/*      */   }
/*      */   
/*      */   public static int[] transformerMoisAnnee(int mois, int annee) {
/* 3523 */     int[] retour = new int[2];
/* 3524 */     retour[1] = annee + mois / 12;
/* 3525 */     retour[0] = mois % 12;
/* 3526 */     if (retour[0] == 0) {
/* 3527 */       retour[0] = 12;
/* 3528 */       retour[1] = retour[1] - 1;
/*      */     } 
/* 3530 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String nbToMois(int nombre) {
/* 3540 */     String mois = null;
/* 3541 */     switch (nombre)
/*      */     { case 1:
/* 3543 */         mois = "janvier";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3594 */         return mois;case 2: mois = "fevrier"; return mois;case 3: mois = "mars"; return mois;case 4: mois = "avril"; return mois;case 5: mois = "mai"; return mois;case 6: mois = "juin"; return mois;case 7: mois = "juillet"; return mois;case 8: mois = "ao&ucirc;t"; return mois;case 9: mois = "septembre"; return mois;case 10: mois = "octobre"; return mois;case 11: mois = "novembre"; return mois;case 12: mois = "decembre"; return mois; }  mois = null; return mois;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getDatePayementEcolage() throws Exception {
/* 3604 */     Connection c = null;
/* 3605 */     UtilDB util = new UtilDB();
/* 3606 */     Statement sta = null;
/* 3607 */     ResultSet rs = null;
/* 3608 */     Date max = null;
/*      */     try {
/* 3610 */       c = util.GetConn();
/* 3611 */       String param = "Select MAX(DATEFINPAYMENTECOLAGE2TRANCHE) FROM RENTRESEMESTRE";
/* 3612 */       sta = c.createStatement();
/* 3613 */       rs = sta.executeQuery(param);
/* 3614 */       rs.next();
/* 3615 */       max = rs.getDate(1);
/* 3616 */     } catch (SQLException e) {
/* 3617 */       System.out.println("getNbTuple : ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } finally {
/* 3619 */       if (sta != null) {
/* 3620 */         sta.close();
/*      */       }
/* 3622 */       if (rs != null) {
/* 3623 */         rs.close();
/*      */       }
/* 3625 */       util.close_connection();
/*      */     } 
/* 3627 */     return max;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String datetostring(Date d) {
/* 3636 */     String daty = null;
/* 3637 */     SimpleDateFormat dateJava = new SimpleDateFormat("dd/MM/yyyy");
/* 3638 */     daty = dateJava.format(d);
/* 3639 */     return daty;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String datetostring(Date d) {
/* 3648 */     String daty = null;
/* 3649 */     SimpleDateFormat dateJava = new SimpleDateFormat("dd/MM/yyyy");
/* 3650 */     daty = dateJava.format(d);
/* 3651 */     return daty;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String datedujourlettre(String dat) {
/* 3661 */     String jour = getJour(dat);
/* 3662 */     String mois = convertDebutMajuscule(nbToMois(stringToInt(getMois(dat))));
/* 3663 */     String annee = getAnnee(dat);
/* 3664 */     String daty = jour + " " + mois + " " + annee;
/* 3665 */     return daty;
/*      */   }
/*      */   
/*      */   public static String getIdByCb(String cb) {
/* 3669 */     char[] dd = cb.toCharArray();
/* 3670 */     char[] id = new char[9];
/* 3671 */     int j = 8;
/* 3672 */     for (int i = cb.length() - 1; i > cb.length() - 10; i--) {
/* 3673 */       id[j] = dd[i];
/* 3674 */       j--;
/*      */     } 
/* 3676 */     String idString = new String(id);
/* 3677 */     return idString;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getIdByCbEns(String cb) {
/* 3682 */     return cb.substring(5, cb.length());
/*      */   }
/*      */   
/* 3685 */   static Random r = new Random();
/*      */   
/*      */   public static String getAnneeParam(String param, String daty) {
/* 3688 */     String annee = daty.split(param)[0];
/* 3689 */     return annee;
/*      */   }
/*      */   
/*      */   public static String getJourParam(String param, String daty) {
/* 3693 */     return completerInt(2, split(daty, param)[2]);
/*      */   }
/*      */   
/*      */   public static String getMoisParam(String param, String daty) {
/* 3697 */     return completerInt(2, split(daty, param)[1]);
/*      */   }
/*      */   
/*      */   public static Date string_dateParam(String param, String patterne, String daty) {
/*      */     try {
/* 3702 */       SimpleDateFormat formatter = new SimpleDateFormat(patterne);
/* 3703 */       formatter.applyPattern(patterne);
/* 3704 */       formatter.setTimeZone(TimeZone.getTimeZone("EUROPE"));
/* 3705 */       String annee = getAnneeParam(param, daty);
/* 3706 */       int anneecours = getAneeEnCours();
/* 3707 */       int siecl = anneecours / 100;
/* 3708 */       if ((annee.toCharArray()).length == 2) {
/* 3709 */         annee = String.valueOf(siecl) + annee;
/*      */       }
/* 3711 */       daty = getJourParam(param, daty) + "/" + getMoisParam(param, daty) + "/" + annee;
/* 3712 */       Date hiredate = new Date(formatter.parse(daty).getTime());
/* 3713 */       Date date1 = hiredate;
/* 3714 */       return date1;
/* 3715 */     } catch (Exception e) {
/* 3716 */       System.out.println("Error string_date :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */       
/* 3718 */       Date date = dateDuJourSql();
/* 3719 */       return date;
/*      */     } 
/*      */   }
/*      */   public static String verifNumerique(String s) {
/* 3723 */     String res = s;
/* 3724 */     res = res.replace(',', '.');
/* 3725 */     String[] temp = split(res, ' ');
/* 3726 */     res = "";
/* 3727 */     for (int i = 0; i < temp.length; i++) {
/* 3728 */       res = res + temp[i];
/*      */     }
/*      */     try {
/* 3731 */       Float.valueOf(res);
/* 3732 */       return res;
/* 3733 */     } catch (Exception e) {
/* 3734 */       return s;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String cleanCsv(String s) {
/* 3747 */     if (s == null) {
/* 3748 */       return "";
/*      */     }
/* 3750 */     s = s.replace('\r', ' ').replace('\n', ' ').replace('\t', ' ');
/* 3751 */     s = s.trim();
/* 3752 */     if (s.isEmpty() || s.equalsIgnoreCase("null")) {
/* 3753 */       return "";
/*      */     }
/* 3755 */     String res = verifNumerique(s);
/* 3756 */     if (res == null || res.trim().isEmpty() || res.equalsIgnoreCase("null")) {
/* 3757 */       return "";
/*      */     }
/* 3759 */     res = res.replace('\r', ' ').replace('\n', ' ').replace('\t', ' ');
/* 3760 */     res = res.trim().replaceAll(" +", " ");
/* 3761 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getXmlTag(String[] libeEntete, String[] libelleAffiche, int j) {
/* 3774 */     if (libeEntete != null && j < libeEntete.length && libeEntete[j] != null && !libeEntete[j].trim().isEmpty()) {
/* 3775 */       return libeEntete[j].trim().replaceAll("\\s+", "_");
/*      */     }
/* 3777 */     if (libelleAffiche != null && j < libelleAffiche.length && libelleAffiche[j] != null && !libelleAffiche[j].trim().isEmpty()) {
/* 3778 */       return libelleAffiche[j].trim().replaceAll("\\s+", "_");
/*      */     }
/* 3780 */     return "col_" + j;
/*      */   }
/*      */   
/*      */   public static String getXmlTag(String tag, int fallbackIndex) {
/* 3784 */     if (tag != null && !tag.trim().isEmpty()) {
/* 3785 */       return tag.trim().replaceAll("\\s+", "_");
/*      */     }
/* 3787 */     return "col_" + fallbackIndex;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String escapeXml(String s) {
/* 3797 */     if (s == null || s.isEmpty()) {
/* 3798 */       return "";
/*      */     }
/* 3800 */     StringBuilder sb = new StringBuilder(s.length() + 16);
/* 3801 */     for (int i = 0; i < s.length(); i++) {
/* 3802 */       char c = s.charAt(i);
/* 3803 */       switch (c) {
/*      */         case '&':
/* 3805 */           sb.append("&amp;");
/*      */           break;
/*      */         case '<':
/* 3808 */           sb.append("&lt;");
/*      */           break;
/*      */         case '>':
/* 3811 */           sb.append("&gt;");
/*      */           break;
/*      */         case '"':
/* 3814 */           sb.append("&quot;");
/*      */           break;
/*      */         case '\'':
/* 3817 */           sb.append("&apos;");
/*      */           break;
/*      */         default:
/* 3820 */           sb.append(c);
/*      */           break;
/*      */       } 
/*      */     } 
/* 3824 */     return sb.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String cleanXmlValue(String s) {
/* 3835 */     String clean = champNull(s);
/* 3836 */     if (clean.isEmpty()) {
/* 3837 */       return "";
/*      */     }
/* 3839 */     String num = verifNumerique(clean);
/* 3840 */     return escapeXml(num);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void uploadFileToCdn(InputStream f, String filename) throws Exception {
/*      */     try {
/* 3853 */       DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
/* 3854 */       defaultHttpClient.getParams().setParameter("http.protocol.version", HttpVersion.HTTP_1_1);
/* 3855 */       Properties prop = CynthiaConf.load();
/* 3856 */       HttpPost httppost = new HttpPost(prop.getProperty("cdnUri"));
/*      */       
/* 3858 */       MultipartEntity entity = new MultipartEntity();
/* 3859 */       entity.addPart("nom", (ContentBody)new StringBody(filename));
/* 3860 */       entity.addPart("fichiers", (ContentBody)new InputStreamBody(f, filename));
/* 3861 */       httppost.setEntity((HttpEntity)entity);
/*      */       
/* 3863 */       System.out.println("EXECUTING REQUEST : " + httppost.getRequestLine());
/* 3864 */       HttpResponse response = defaultHttpClient.execute((HttpUriRequest)httppost);
/* 3865 */       HttpEntity resEntity = response.getEntity();
/*      */       
/* 3867 */       if (resEntity != null) {
/* 3868 */         resEntity.consumeContent();
/*      */       }
/*      */       
/* 3871 */       defaultHttpClient.getConnectionManager().shutdown();
/* 3872 */     } catch (Exception ex) {
/* 3873 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void deleteFileFromCdn(String filename) {
/*      */     try {
/* 3884 */       DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
/* 3885 */       defaultHttpClient.getParams().setParameter("http.protocol.version", HttpVersion.HTTP_1_1);
/* 3886 */       Properties prop = CynthiaConf.load();
/* 3887 */       HttpPost httppost = new HttpPost(prop.getProperty("cdnDeleteUri"));
/*      */       
/* 3889 */       MultipartEntity entity = new MultipartEntity();
/* 3890 */       entity.addPart("filename", (ContentBody)new StringBody(filename));
/* 3891 */       httppost.setEntity((HttpEntity)entity);
/* 3892 */       System.out.println("EXECUTING REQUEST : " + httppost.getRequestLine());
/* 3893 */       HttpResponse response = defaultHttpClient.execute((HttpUriRequest)httppost);
/* 3894 */       HttpEntity resEntity = response.getEntity();
/*      */       
/* 3896 */       if (resEntity != null) {
/* 3897 */         resEntity.consumeContent();
/*      */       }
/*      */       
/* 3900 */       defaultHttpClient.getConnectionManager().shutdown();
/* 3901 */     } catch (Exception ex) {
/* 3902 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getExtensionFichier(String nomfichier) {
/* 3913 */     String text = nomfichier;
/* 3914 */     String[] val = text.split("\\.");
/* 3915 */     return val[val.length - 1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String testHeureValide(String heure) throws Exception {
/* 3926 */     if (heure.contains(":")) {
/* 3927 */       return transformeHeure(heure);
/*      */     }
/* 3929 */     if (heure.contains("H")) {
/* 3930 */       String replace = heure.replace("H", ":");
/* 3931 */       if (replace.contains("M")) {
/* 3932 */         replace = replace.replace("M", "");
/*      */       }
/* 3934 */       return transformeHeure(replace);
/*      */     } 
/* 3936 */     if (heure.contains("h")) {
/* 3937 */       String replace = heure.replace("h", ":");
/* 3938 */       if (replace.contains("m")) {
/* 3939 */         replace = replace.replace("m", "");
/*      */       }
/* 3941 */       return transformeHeure(replace.toString());
/*      */     } 
/* 3943 */     throw new Exception("Heure non valide.");
/*      */   }
/*      */   
/*      */   public static String transformeHeure(String heure) throws Exception {
/* 3947 */     String[] str = heure.split(":");
/* 3948 */     if (str == null || str.length < 2) {
/* 3949 */       throw new Exception("Heure non valide.");
/*      */     }
/* 3951 */     int hr = -1;
/* 3952 */     int min = -1;
/*      */     try {
/* 3954 */       hr = Integer.parseInt(str[0]);
/* 3955 */       min = Integer.parseInt(str[1]);
/* 3956 */     } catch (Exception e) {
/* 3957 */       throw new Exception("Heure non valide.");
/*      */     } 
/* 3959 */     if (hr >= 24 || hr < 0 || min < 0 || min >= 60) {
/* 3960 */       throw new Exception("Heure non valide.");
/*      */     }
/*      */     
/* 3963 */     for (int i = 0; i < str.length; i++) {
/* 3964 */       if (str[i].length() < 2) {
/* 3965 */         str[i] = "0" + str[i];
/*      */       }
/*      */     } 
/* 3968 */     heure = str[0] + ":" + str[1];
/*      */     
/* 3970 */     return heure;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String tabToString(String[] s, String quote, String virgule) {
/* 3983 */     String res = "";
/*      */     try {
/* 3985 */       if (s == null || s.length == 0) return res; 
/* 3986 */       res = quote + s[0] + quote;
/* 3987 */       for (int i = 1; i < s.length; i++) {
/* 3988 */         res = res + virgule + quote + s[i] + quote;
/*      */       }
/* 3990 */     } catch (NumberFormatException ex) {
/* 3991 */       ex.printStackTrace();
/*      */     } 
/* 3993 */     return res;
/*      */   }
/*      */   
/*      */   public static String tabToString(ClassMAPTable[] s, String attr, String quote, String virg) {
/* 3997 */     String res = quote + quote;
/*      */     try {
/* 3999 */       if (s == null || s.length == 0) return null; 
/* 4000 */       if (attr == null || attr.compareToIgnoreCase("") == 0) attr = s[0].getAttributIDName(); 
/* 4001 */       Object obj = CGenUtil.getValeurFieldByMethod(s[0], attr);
/* 4002 */       if (obj != null) res = quote + obj.toString() + quote; 
/* 4003 */       for (int i = 1; i < s.length; i++) {
/* 4004 */         Object objet = CGenUtil.getValeurFieldByMethod(s[i], attr);
/* 4005 */         if (objet != null)
/* 4006 */           res = res + virg + quote + objet.toString() + quote; 
/*      */       } 
/* 4008 */     } catch (Exception ex) {
/* 4009 */       ex.printStackTrace();
/*      */     } 
/* 4011 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] stringToTab(String text, String separateur) {
/* 4021 */     String temps = text.trim();
/* 4022 */     String[] ret = split(temps, separateur.charAt(0));
/* 4023 */     return ret;
/*      */   }
/*      */   
/*      */   public static boolean isPeriodString(String value, String toReplace) {
/* 4027 */     boolean ret = false;
/*      */ 
/*      */     
/*      */     try {
/* 4031 */       String tempp = replaceChar(value, toReplace, "1");
/* 4032 */       int val = stringToInt(tempp.trim());
/* 4033 */       if (val > 0) {
/* 4034 */         ret = true;
/*      */       }
/* 4036 */     } catch (Exception ex) {
/* 4037 */       ret = false;
/* 4038 */       ex.printStackTrace();
/*      */     } 
/* 4040 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date dateMax(Date d1, Date d2) {
/* 4051 */     if (d1 == null && d2 == null) {
/* 4052 */       return null;
/*      */     }
/* 4054 */     if (d1 == null) {
/* 4055 */       return d2;
/*      */     }
/* 4057 */     if (d2 == null) {
/* 4058 */       return d1;
/*      */     }
/* 4060 */     return d1.after(d2) ? d1 : d2;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date dateMin(Date d1, Date d2) {
/* 4071 */     if (d1 == null && d2 == null) {
/* 4072 */       return null;
/*      */     }
/* 4074 */     if (d1 == null) {
/* 4075 */       return d2;
/*      */     }
/* 4077 */     if (d2 == null) {
/* 4078 */       return d1;
/*      */     }
/* 4080 */     return d1.before(d2) ? d1 : d2;
/*      */   }
/*      */   
/*      */   public static String dateMax(String d1, String d2) {
/* 4084 */     Date retour = dateMax(stringDate(d1), stringDate(d2));
/* 4085 */     return datetostring(retour);
/*      */   }
/*      */   
/*      */   public static String dateMin(String d1, String d2) {
/* 4089 */     Date retour = dateMin(stringDate(d1), stringDate(d2));
/* 4090 */     return datetostring(retour);
/*      */   }
/*      */   public static String splitAndMergeWithQuote(String str, String quote, String separatorInitial, String separatorFinal) {
/* 4093 */     if (str == null || str.trim().isEmpty()) {
/* 4094 */       return "";
/*      */     }
/* 4096 */     return Arrays.<String>asList(str.split(separatorInitial)).stream().map(v -> quote + v + quote).collect(Collectors.joining(separatorFinal));
/*      */   }
/*      */   public static String[] getMailcc() throws Exception {
/* 4099 */     String[] retour = null;
/*      */     
/*      */     try {
/* 4102 */       TypeObjet mail = new TypeObjet();
/* 4103 */       mail.setNomTable("mailcc");
/* 4104 */       TypeObjet[] tabMail = (TypeObjet[])CGenUtil.rechercher((ClassMAPTable)mail, null, null, "");
/* 4105 */       if (tabMail.length > 0) {
/* 4106 */         retour = new String[tabMail.length];
/* 4107 */         for (int i = 0; i < tabMail.length; i++) {
/* 4108 */           retour[i] = tabMail[i].getVal();
/*      */         }
/*      */       } 
/* 4111 */     } catch (Exception e) {
/* 4112 */       e.printStackTrace();
/* 4113 */       throw e;
/*      */     } 
/* 4115 */     return retour;
/*      */   }
/*      */   public static String getHeureFromTimestamp(Timestamp heure) {
/* 4118 */     String ora = completerInt(2, heure.getHours());
/* 4119 */     String min = completerInt(2, heure.getMinutes());
/* 4120 */     String sec = completerInt(2, heure.getSeconds());
/* 4121 */     return ora + ":" + min + ":" + sec;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getDiffYears(Date first, Date last) {
/* 4132 */     Calendar a = getCalendar(first);
/* 4133 */     Calendar b = getCalendar(last);
/* 4134 */     int diff = b.get(1) - a.get(1);
/* 4135 */     if (a.get(2) > b.get(2) || (a
/* 4136 */       .get(2) == b.get(2) && a.get(5) > b.get(5))) {
/* 4137 */       diff--;
/*      */     }
/* 4139 */     return diff;
/*      */   }
/*      */   
/*      */   public static Calendar getCalendar(Date date) {
/* 4143 */     Calendar cal = Calendar.getInstance(Locale.US);
/* 4144 */     cal.setTime(date);
/* 4145 */     return cal;
/*      */   }
/*      */   
/*      */   public static String getAnneePeriode(String periode) throws Exception {
/* 4149 */     if (periode.length() != 6) {
/* 4150 */       throw new Exception("Format periode invalide");
/*      */     }
/* 4152 */     return periode.substring(0, 4);
/*      */   }
/*      */   
/*      */   public static String getMoisPeriode(String periode) throws Exception {
/* 4156 */     if (periode.length() != 6) {
/* 4157 */       throw new Exception("Format periode invalide");
/*      */     }
/* 4159 */     return periode.substring(4, 6);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getPeriode(Date daty) {
/* 4169 */     int mois = getMois(daty);
/* 4170 */     String periode = "";
/* 4171 */     if (mois >= 1 && mois <= 3) {
/* 4172 */       periode = periode + getAnnee(daty) + "01";
/*      */     }
/* 4174 */     if (mois >= 4 && mois <= 6) {
/* 4175 */       periode = periode + getAnnee(daty) + "02";
/*      */     }
/* 4177 */     if (mois >= 7 && mois <= 9) {
/* 4178 */       periode = periode + getAnnee(daty) + "03";
/*      */     }
/* 4180 */     if (mois >= 10 && mois <= 12) {
/* 4181 */       periode = periode + getAnnee(daty) + "04";
/*      */     }
/* 4183 */     return periode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] getMoisPeriode2(String periode) {
/* 4193 */     String[] ret = new String[3];
/* 4194 */     String trimestre = periode.substring(4);
/* 4195 */     switch (trimestre) {
/*      */       case "01":
/* 4197 */         ret[0] = "01";
/* 4198 */         ret[1] = "02";
/* 4199 */         ret[2] = "03";
/*      */         break;
/*      */       case "02":
/* 4202 */         ret[0] = "04";
/* 4203 */         ret[1] = "05";
/* 4204 */         ret[2] = "06";
/*      */         break;
/*      */       case "03":
/* 4207 */         ret[0] = "07";
/* 4208 */         ret[1] = "08";
/* 4209 */         ret[2] = "09";
/*      */         break;
/*      */       case "04":
/* 4212 */         ret[0] = "10";
/* 4213 */         ret[1] = "11";
/* 4214 */         ret[2] = "12";
/*      */         break;
/*      */     } 
/* 4217 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int comparerHeure(String heureDebut, String heureFin) throws Exception {
/* 4232 */     testHeureValide(heureDebut);
/* 4233 */     testHeureValide(heureFin);
/* 4234 */     String[] HMDebut = heureDebut.split(":");
/* 4235 */     String[] HMFin = heureFin.split(":");
/* 4236 */     int h1 = Integer.valueOf(HMDebut[0]).intValue() * 3600 + 60 * Integer.valueOf(HMDebut[1]).intValue();
/* 4237 */     int h2 = Integer.valueOf(HMFin[0]).intValue() * 3600 + 60 * Integer.valueOf(HMFin[1]).intValue();
/* 4238 */     if (HMDebut.length > 2) h1 += Integer.valueOf(HMDebut[2]).intValue(); 
/* 4239 */     if (HMFin.length > 2) h2 += Integer.valueOf(HMFin[2]).intValue(); 
/* 4240 */     if (h1 < h2) {
/* 4241 */       return 1;
/*      */     }
/* 4243 */     if (h2 < h1) {
/* 4244 */       return -1;
/*      */     }
/* 4246 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int ajoutMoisPeriode(int periode, int diff) throws Exception {
/* 4257 */     String daty = "01/" + getMoisPeriode(String.valueOf(periode)) + "/" + getAnneePeriode(String.valueOf(periode));
/* 4258 */     Date datySql = stringDate(daty);
/* 4259 */     Date dt = ajoutMoisDate(datySql, diff);
/* 4260 */     String annee = getAnnee(datetostring(dt));
/* 4261 */     String mois = getMois(datetostring(dt));
/* 4262 */     int retour = stringToInt(annee + mois);
/* 4263 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String ajoutMoisPeriode(String periode, int diff) throws Exception {
/* 4274 */     int retour = ajoutMoisPeriode(stringToInt(periode), diff);
/* 4275 */     return String.valueOf(retour);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String incrementLettre(char[] lettreInit) {
/* 4284 */     char[] lettre = lettreInit;
/* 4285 */     for (int i = lettre.length - 1; i >= 0; i--) {
/* 4286 */       for (char j = 'a'; j <= 'z'; j = (char)(j + 1)) {
/* 4287 */         if (lettre[i] == j && j == 'z') {
/* 4288 */           lettre[i] = 'a';
/* 4289 */         } else if (lettre[i] == j && j < 'z') {
/* 4290 */           char tmp = j;
/* 4291 */           tmp = (char)(tmp + 1);
/* 4292 */           lettre[i] = tmp;
/* 4293 */           return new String(lettre);
/*      */         } 
/*      */       } 
/*      */     } 
/* 4297 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculeAge(Date naissance) {
/* 4307 */     int age = getAneeEnCours() - getAnnee(naissance);
/* 4308 */     Date temp = new Date(naissance.getYear(), naissance.getMonth(), naissance.getDay());
/* 4309 */     temp.setYear(getAneeEnCours() - 1900);
/* 4310 */     if (dateDuJourSql().compareTo(temp) < 0) {
/* 4311 */       age--;
/*      */     }
/* 4313 */     return age;
/*      */   }
/*      */   
/*      */   public static int calculeAge(String date) {
/* 4317 */     return calculeAge(stringDate(date));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean possedeDoublon(String[] input) {
/* 4327 */     for (int i = 0; i < input.length; i++) {
/* 4328 */       for (int j = 0; j < input.length; j++) {
/* 4329 */         if (input[i].equals(input[j]) && i != j) {
/* 4330 */           return true;
/*      */         }
/*      */       } 
/*      */     } 
/* 4334 */     return false;
/*      */   }
/*      */   
/*      */   public static int calculeAge(Date naissance, Date parrapport) {
/* 4338 */     int rapport = getAnnee(parrapport);
/* 4339 */     int age = rapport - getAnnee(naissance);
/* 4340 */     Date temp = new Date(naissance.getTime());
/* 4341 */     temp.setYear(rapport - 1900);
/*      */     
/* 4343 */     if (parrapport.compareTo(temp) < 0)
/*      */     {
/* 4345 */       age--;
/*      */     }
/* 4347 */     return age;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getTrimestreByMois(int mois) {
/* 4356 */     if (mois <= 3)
/* 4357 */       return 1; 
/* 4358 */     if (mois > 3 && mois <= 6)
/* 4359 */       return 2; 
/* 4360 */     if (mois > 6 && mois <= 9)
/* 4361 */       return 3; 
/* 4362 */     if (mois > 9 && mois <= 12) {
/* 4363 */       return 4;
/*      */     }
/* 4365 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] enleverNulouVide(String[] array) {
/* 4375 */     List<String> list = new ArrayList<>();
/* 4376 */     for (String s : array) {
/* 4377 */       if (s != null && s.length() > 0) {
/* 4378 */         list.add(s);
/*      */       }
/*      */     } 
/* 4381 */     array = list.<String>toArray(new String[list.size()]);
/* 4382 */     return array;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculNbreJourOuvrable(String mois, String annee) {
/* 4394 */     Date startDate = new Date(Integer.valueOf(annee).intValue() - 1900, Integer.valueOf(mois).intValue() - 1, 1);
/* 4395 */     String dates = getLastDayOfDate("01/" + mois + "/" + annee);
/* 4396 */     Date endDate = stringToDate("yyyy-MM-dd", dates);
/*      */     
/* 4398 */     Calendar startCal = Calendar.getInstance();
/* 4399 */     startCal.setTime(startDate);
/*      */     
/* 4401 */     Calendar endCal = Calendar.getInstance();
/* 4402 */     endCal.setTime(endDate);
/*      */     
/* 4404 */     int workDays = 0;
/*      */     
/* 4406 */     if (startCal.getTimeInMillis() > endCal.getTimeInMillis()) {
/* 4407 */       startCal.setTime(endDate);
/* 4408 */       endCal.setTime(startDate);
/*      */     } 
/*      */     
/*      */     do {
/* 4412 */       startCal.add(5, 1);
/* 4413 */       if (startCal.get(7) == 7 || startCal
/* 4414 */         .get(7) == 1)
/* 4415 */         continue;  workDays++;
/*      */     }
/* 4417 */     while (startCal.getTimeInMillis() <= endCal.getTimeInMillis());
/*      */     
/* 4419 */     return workDays;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getDateAvant(Date d, int ajout) {
/* 4430 */     GregorianCalendar c = new GregorianCalendar(d.getYear() + 1900, d.getMonth(), d.getDate());
/* 4431 */     c.set(5, c.get(5) + ajout);
/* 4432 */     Date dt = c.getTime();
/* 4433 */     return new Date(dt.getTime());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date[] convertIntervaleToListDate(Date dmin, Date dmax) {
/* 4443 */     Vector<Date> v = new Vector();
/* 4444 */     int i = 0;
/*      */     while (true) {
/* 4446 */       Date d1 = getDateAvant(dmin, i);
/* 4447 */       if (compareDaty(d1, dmax) != 0) {
/* 4448 */         v.add(d1);
/* 4449 */         i++; continue;
/*      */       }  break;
/* 4451 */     }  v.add(dmax);
/*      */ 
/*      */ 
/*      */     
/* 4455 */     Date[] res = new Date[v.size()];
/* 4456 */     v.copyInto((Object[])res);
/* 4457 */     return res;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getEcheance(int mois) {
/* 4467 */     int ret = 0;
/* 4468 */     if (mois == 1 || mois == 4 || mois == 7 || mois == 10) {
/* 4469 */       ret = 1;
/* 4470 */     } else if (mois == 2 || mois == 5 || mois == 8 || mois == 11) {
/* 4471 */       ret = 2;
/* 4472 */     } else if (mois == 3 || mois == 6 || mois == 9 || mois == 12) {
/* 4473 */       ret = 3;
/*      */     } 
/* 4475 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String dateEnFrancais(Date date) {
/* 4485 */     DateFormat format = DateFormat.getInstance();
/* 4486 */     DateFormat format_fr = DateFormat.getDateInstance(0, Locale.FRENCH);
/* 4487 */     return format_fr.format(date);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean comparerObjet(Object[] liste) {
/* 4498 */     boolean ret = true;
/* 4499 */     for (int i = 0; i < liste.length; i++) {
/* 4500 */       if (!liste[0].equals(liste[i])) {
/* 4501 */         ret = false;
/*      */         break;
/*      */       } 
/*      */     } 
/* 4505 */     return ret;
/*      */   }
/*      */   
/*      */   public static boolean validerHeureMinute(String timeString) {
/* 4509 */     if (timeString.length() != 5) {
/* 4510 */       return false;
/*      */     }
/* 4512 */     if (!timeString.substring(2, 3).equals(":")) {
/* 4513 */       return false;
/*      */     }
/* 4515 */     int hour = validateNumber(timeString.substring(0, 2));
/* 4516 */     int minute = validateNumber(timeString.substring(3, 5));
/* 4517 */     if (hour < 0 || hour >= 24) {
/* 4518 */       return false;
/*      */     }
/* 4520 */     if (minute < 0 || minute >= 60) {
/* 4521 */       return false;
/*      */     }
/* 4523 */     return true;
/*      */   }
/*      */   
/*      */   private static int validateNumber(String numberString) {
/*      */     try {
/* 4528 */       int number = Integer.valueOf(numberString).intValue();
/* 4529 */       return number;
/* 4530 */     } catch (NumberFormatException e) {
/* 4531 */       return -1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int calculeAgeDate(Date naissance, Date dateRepere) {
/* 4543 */     int age = getAneeEnCours() - getAnnee(naissance);
/* 4544 */     Date temp = new Date(naissance.getYear(), naissance.getMonth(), naissance.getDay());
/* 4545 */     temp.setYear(getAneeEnCours() - 1900);
/* 4546 */     if (dateRepere.compareTo(temp) < 0) {
/* 4547 */       age--;
/*      */     }
/* 4549 */     return age;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double truncateDouble(double number, int numDigits) {
/* 4560 */     double result = number;
/* 4561 */     String arg = "" + number;
/* 4562 */     int idx = arg.indexOf('.');
/* 4563 */     if (idx != -1 && 
/* 4564 */       arg.length() > idx + numDigits) {
/* 4565 */       arg = arg.substring(0, idx + numDigits + 1);
/* 4566 */       result = Double.parseDouble(arg);
/*      */     } 
/*      */     
/* 4569 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double arrondirDecimalWithMode(double a, String pattern, RoundingMode mode) {
/* 4583 */     DecimalFormat df = new DecimalFormat(pattern);
/* 4584 */     df.setRoundingMode(mode);
/* 4585 */     String format = df.format(a).replace(",", ".");
/* 4586 */     return Double.valueOf(format).doubleValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String convertJour8hEnJourHeureMinute(double jour) {
/* 4596 */     String result = "";
/* 4597 */     if (jour > 0.0D) {
/* 4598 */       int j_part_ent = (int)jour;
/* 4599 */       result = j_part_ent + "j";
/* 4600 */       double j_part_dec = jour - j_part_ent;
/* 4601 */       double heure = j_part_dec * 8.0D;
/* 4602 */       int h_part_ent = (int)heure;
/* 4603 */       result = result + " " + h_part_ent + "h";
/* 4604 */       double h_part_dec = heure - h_part_ent;
/* 4605 */       double minute = h_part_dec * 60.0D;
/* 4606 */       int m_part_ent = (int)minute;
/* 4607 */       result = result + " " + m_part_ent + "min";
/*      */     } 
/* 4609 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Timestamp convertStringToTimestampHour(String val, String separator) throws Exception {
/* 4621 */     String[] tab = val.split(separator);
/* 4622 */     if (tab.length < 3) {
/* 4623 */       throw new Exception("Format heure invalide");
/*      */     }
/* 4625 */     int hour = Integer.valueOf(tab[0]).intValue();
/* 4626 */     int min = Integer.valueOf(tab[1]).intValue();
/* 4627 */     int sec = Integer.valueOf(tab[2]).intValue();
/* 4628 */     return new Timestamp(0, 0, 0, hour, min, sec, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getCurrentHeure() {
/* 4637 */     Calendar cal = Calendar.getInstance();
/* 4638 */     SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
/* 4639 */     String ret = sdf.format(cal.getTime()).toString();
/* 4640 */     return ret;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean testMemeMois(Date d1, Date d2) {
/* 4651 */     return (getMois(d1) == getMois(d2) && getAnnee(d1) == getAnnee(d2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDateSansSeparateur(String daty) {
/* 4661 */     String jour = getJour(daty);
/* 4662 */     String mois = getMois(daty);
/* 4663 */     String annee = getAnnee(daty);
/* 4664 */     return jour + mois + annee;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDateEnLettre(String daty) {
/* 4674 */     String jour = getJour(daty);
/* 4675 */     jour = ChiffreLettre.convertIntToString(Integer.valueOf(jour).intValue()).toUpperCase();
/* 4676 */     String mois = nbToMois(Integer.valueOf(getMois(daty)).intValue()).toUpperCase();
/* 4677 */     String annee = getAnnee(daty);
/* 4678 */     return jour + " " + mois + " " + annee;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isValidDate(String input, String format) {
/* 4689 */     boolean valid = false;
/*      */     try {
/* 4691 */       if (!input.isEmpty()) {
/* 4692 */         SimpleDateFormat dateFormat = new SimpleDateFormat(format);
/* 4693 */         Date output = dateFormat.parse(input);
/* 4694 */         valid = dateFormat.format(output).equals(input);
/*      */       } 
/* 4696 */     } catch (Exception ex) {
/* 4697 */       valid = false;
/*      */     } 
/* 4699 */     return valid;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getHeureLettre(String heure) {
/* 4709 */     String[] heuresplit = heure.split(":");
/* 4710 */     if (heuresplit[0].compareToIgnoreCase("01") == 0 || heuresplit[0].compareToIgnoreCase("00") == 0) {
/* 4711 */       heuresplit[0] = ChiffreLettre.convertIntToString(Integer.valueOf(heuresplit[0]).intValue()).toUpperCase() + "E HEURE ";
/* 4712 */     } else if (heuresplit[0].compareToIgnoreCase("21") == 0) {
/* 4713 */       heuresplit[0] = ChiffreLettre.convertIntToString(Integer.valueOf(heuresplit[0]).intValue()).toUpperCase() + "E HEURES ";
/*      */     } else {
/*      */       
/* 4716 */       heuresplit[0] = ChiffreLettre.convertIntToString(Integer.valueOf(heuresplit[0]).intValue()).toUpperCase() + " HEURES ";
/*      */     } 
/* 4718 */     if (heuresplit[1].compareToIgnoreCase("00") == 0) {
/* 4719 */       heuresplit[1] = "";
/* 4720 */     } else if (heuresplit[1].compareToIgnoreCase("01") == 0) {
/* 4721 */       heuresplit[1] = "ET " + ChiffreLettre.convertIntToString(Integer.valueOf(heuresplit[1]).intValue()).toUpperCase() + "E MINUTE";
/*      */     } else {
/*      */       
/* 4724 */       heuresplit[1] = "ET " + ChiffreLettre.convertIntToString(Integer.valueOf(heuresplit[1]).intValue()).toUpperCase() + " MINUTES";
/*      */     } 
/*      */     
/* 4727 */     return heuresplit[0] + heuresplit[1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double arrondiInf(double k) {
/* 4737 */     return arrondirDecimalWithMode(k, "#", RoundingMode.DOWN);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int arrondiSupEntier(double k) {
/* 4746 */     return (int)Math.ceil(k);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getHeure(String heure) {
/* 4752 */     if (heure == null || heure.isEmpty()) return 0; 
/* 4753 */     String[] heuresplit = heure.split(":");
/* 4754 */     if (heuresplit.length > 1) return stringToInt(heuresplit[0]); 
/* 4755 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date castString2Date(String dateString) throws ParseException {
/* 4765 */     DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
/* 4766 */     Date date = formatter.parse(dateString);
/* 4767 */     return date;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
/* 4779 */     long diffInMillies = date2.getTime() - date1.getTime();
/* 4780 */     return timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date modifyDate(String inputDate) throws Exception {
/* 4791 */     Date date = (new SimpleDateFormat("yyyy-MM-dd")).parse(inputDate);
/* 4792 */     return date;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String splitDate(String date) {
/* 4802 */     String[] split = date.split("/");
/* 4803 */     return split[2] + "-" + split[1] + "-" + split[0];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ArrayList<String> getListDateBetween2Date(String date1, String date2) throws Exception {
/* 4815 */     ArrayList<String> result = new ArrayList<>();
/* 4816 */     Date fromDate = modifyDate(splitDate(date1));
/* 4817 */     Date toDate = modifyDate(splitDate(date2));
/*      */     
/* 4819 */     Calendar cal = Calendar.getInstance();
/* 4820 */     cal.setTime(fromDate);
/* 4821 */     result.add(date1);
/* 4822 */     while (cal.getTime().before(toDate)) {
/* 4823 */       cal.add(5, 1);
/* 4824 */       if (cal.get(7) != 7 && cal
/* 4825 */         .get(7) != 1) {
/* 4826 */         result.add((new SimpleDateFormat("dd/MM/yyyy")).format(cal.getTime()));
/*      */       }
/*      */     } 
/* 4829 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] listJours() {
/* 4838 */     return new String[] { "Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi", "Dimanche" };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String champNullToTiret(String nul) {
/* 4848 */     if (nul == null)
/* 4849 */       return "-"; 
/* 4850 */     if (nul.compareToIgnoreCase("null") == 0)
/* 4851 */       return "-"; 
/* 4852 */     if (nul.compareToIgnoreCase("") == 0) {
/* 4853 */       return "-";
/*      */     }
/* 4855 */     return nul;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String anneeSuivantDateDuJour() {
/* 4865 */     String daty = dateDuJour();
/* 4866 */     String[] split = daty.split("/");
/* 4867 */     int anneeSuiv = Integer.parseInt(split[2]) + 1;
/* 4868 */     String val = split[0] + "/" + split[1] + "/" + anneeSuiv;
/* 4869 */     return val;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double convertirM3enLitre(String q) {
/* 4879 */     if (q.contains("mc")) {
/* 4880 */       String[] val = split(q, "mc");
/* 4881 */       if (val.length >= 1) {
/* 4882 */         return stringToDouble(val[0]) * 1000.0D;
/*      */       }
/*      */     } 
/*      */     
/* 4886 */     return stringToDouble(q);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String escapeSQLString(String s) {
/* 4895 */     if (s == null) {
/* 4896 */       return null;
/*      */     }
/* 4898 */     StringBuilder escapedText = new StringBuilder();
/*      */     
/* 4900 */     for (int i = 0; i < s.length(); i++) {
/* 4901 */       char currentChar = s.charAt(i);
/* 4902 */       switch (currentChar) {
/*      */         case '\'':
/* 4904 */           escapedText.append("''");
/*      */           break;
/*      */         default:
/* 4907 */           escapedText.append(currentChar); break;
/*      */       } 
/*      */     } 
/* 4910 */     return escapedText.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String separateurMillier(String valeur) {
/* 4920 */     return separateurMillier(' ', valeur);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String separateurMillier(char separateur, String valeur) {
/* 4931 */     double val = 0.0D;
/* 4932 */     if (valeur.matches("\\p{Digit}+")) {
/* 4933 */       val = Double.valueOf(valeur).doubleValue();
/*      */     } else {
/* 4935 */       return valeur;
/*      */     } 
/* 4937 */     DecimalFormat format = new DecimalFormat("000,000");
/*      */     
/* 4939 */     DecimalFormatSymbols s = format.getDecimalFormatSymbols();
/* 4940 */     s.setGroupingSeparator(separateur);
/* 4941 */     format.setDecimalFormatSymbols(s);
/* 4942 */     return format.format(val);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getDiffMoisPrecis(Date dateMax, Date dateMin) throws Exception {
/*      */     try {
/* 4955 */       int moisdifference = diffMoisDaty(dateMax, dateMin);
/*      */ 
/*      */       
/* 4958 */       Calendar cal = Calendar.getInstance();
/* 4959 */       cal.setTime(dateMax);
/* 4960 */       int dayMax = cal.get(5);
/* 4961 */       cal.setTime(dateMin);
/* 4962 */       int dayMin = cal.get(5);
/* 4963 */       int jour = dayMax - dayMin;
/* 4964 */       if (jour <= 0);
/*      */ 
/*      */       
/* 4967 */       return moisdifference;
/* 4968 */     } catch (Exception e) {
/* 4969 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String splitClassName(String arg) throws Exception {
/*      */     try {
/* 4982 */       String[] res = arg.split("\\.");
/* 4983 */       return res[res.length - 1];
/* 4984 */     } catch (Exception e) {
/* 4985 */       throw e;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ArrayList<String> genererDatesEntre(String date1, String date2) throws Exception {
/* 4999 */     String[] jourFerie = new String[0];
/* 5000 */     Date startdate = new Date(stringToDate("dd/MM/yyyy", date1).getTime());
/* 5001 */     Date enddate = new Date(stringToDate("dd/MM/yyyy", date2).getTime());
/* 5002 */     Calendar enddateone = Calendar.getInstance();
/* 5003 */     enddateone.setTime(enddate);
/* 5004 */     enddateone.add(5, 1);
/*      */     
/* 5006 */     List<Date> jourFerieDate = new ArrayList<>();
/* 5007 */     for (int i = 0; i < jourFerie.length; i++) {
/* 5008 */       jourFerieDate.add(new Date(stringToDate("dd/MM/yyyy", jourFerie[i]).getTime()));
/*      */     }
/* 5010 */     List<Date> dates = new ArrayList<>();
/* 5011 */     Calendar calendar = new GregorianCalendar();
/* 5012 */     calendar.setTime(startdate);
/* 5013 */     while (calendar.getTime().before(enddateone.getTime())) {
/* 5014 */       Date result = calendar.getTime();
/* 5015 */       Date dateToAdd = new Date(result.getTime());
/* 5016 */       if (dayOfDate(dateToAdd) != 1 && dayOfDate(dateToAdd) != 7 && 
/* 5017 */         !jourFerieDate.contains(dateToAdd)) {
/* 5018 */         dates.add(dateToAdd);
/*      */       }
/* 5020 */       calendar.add(5, 1);
/*      */     } 
/* 5022 */     ArrayList<String> listResult = new ArrayList<>();
/* 5023 */     for (int j = 0; j < dates.size(); j++) {
/* 5024 */       listResult.add(formatterDaty(dates.get(j)));
/*      */     }
/* 5026 */     return listResult;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getAWhereIn(String[] val, String column) throws Exception {
/* 5038 */     String query = "";
/*      */     try {
/* 5040 */       if (val.length == 0) {
/* 5041 */         throw new Exception("La valeur de la selection multiple est vide.");
/*      */       }
/* 5043 */       query = query + " AND " + column + " IN (";
/*      */       
/* 5045 */       query = query + "'" + val[0] + "'";
/* 5046 */       for (int i = 1; i < val.length; i++) {
/* 5047 */         query = query + ",'" + val[i] + "'";
/*      */       }
/* 5049 */       query = query + ") ";
/* 5050 */     } catch (Exception exc) {
/* 5051 */       throw exc;
/*      */     } 
/* 5053 */     return query;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getAWhereIn(ClassMAPTable[] val, String column, String attributDansVal) throws Exception {
/* 5064 */     String query = "";
/*      */     try {
/* 5066 */       if (val.length == 0) {
/* 5067 */         throw new Exception("La valeur de la selection multiple est vide.");
/*      */       }
/* 5069 */       query = query + " AND " + column + " IN (";
/* 5070 */       query = query + "'" + CGenUtil.getValeurFieldByMethod(val[0], attributDansVal).toString() + "'";
/* 5071 */       for (int i = 1; i < val.length; i++) {
/* 5072 */         query = query + ",'" + CGenUtil.getValeurFieldByMethod(val[i], attributDansVal).toString() + "'";
/*      */       }
/* 5074 */       query = query + ") ";
/* 5075 */     } catch (Exception exc) {
/* 5076 */       throw exc;
/*      */     } 
/* 5078 */     return query;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean estJourOuvrable(Date daty) throws Exception {
/* 5089 */     boolean result = false;
/* 5090 */     if (dayOfDate(daty) != 1 && dayOfDate(daty) != 7) {
/* 5091 */       result = true;
/*      */     }
/* 5093 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Date getDebutSemaine(Date d) {
/* 5098 */     LocalDate aujourdHui = d.toLocalDate();
/*      */     
/* 5100 */     LocalDate debutSemaine = aujourdHui.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
/*      */     
/* 5102 */     return Date.valueOf(debutSemaine);
/*      */   }
/*      */   public static String getDebutSemaineString() {
/* 5105 */     return formatterDaty(getDebutSemaine(dateDuJourSql()));
/*      */   }
/*      */   public static String getFinSemaineString() {
/* 5108 */     return formatterDaty(ajoutJourDate(getDebutSemaine(dateDuJourSql()), 6));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getJourDeLaSemaineDate(String daty) throws Exception {
/*      */     try {
/* 5121 */       this; Date d = stringDate(daty);
/* 5122 */       int jourdelasemaine = d.getDay();
/* 5123 */       String result = "-";
/* 5124 */       switch (jourdelasemaine) {
/*      */         case 1:
/* 5126 */           result = "Lundi";
/*      */           break;
/*      */         case 2:
/* 5129 */           result = "Lundi";
/*      */           break;
/*      */         case 3:
/* 5132 */           result = "Lundi";
/*      */           break;
/*      */         case 4:
/* 5135 */           result = "Lundi";
/*      */           break;
/*      */         case 5:
/* 5138 */           result = "Lundi";
/*      */           break;
/*      */       } 
/* 5141 */       return result;
/* 5142 */     } catch (Exception exc) {
/* 5143 */       exc.printStackTrace();
/* 5144 */       throw exc;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getDateAnneeProchaine(Date arg) throws Exception {
/* 5154 */     Date result = null;
/*      */     try {
/* 5156 */       Calendar cal = Calendar.getInstance();
/* 5157 */       cal.setTime(arg);
/* 5158 */       int day = cal.get(5);
/* 5159 */       int year = cal.get(1);
/* 5160 */       int mois = getMoisEnCoursReel();
/* 5161 */       String date_s = (day - 1) + "/" + mois + "/" + (year + 1);
/* 5162 */       result = string_date("dd/MM/yyyy", date_s);
/* 5163 */     } catch (Exception exc) {
/* 5164 */       throw exc;
/*      */     } 
/* 5166 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String formatDateRecherche(String date) {
/* 5175 */     String result = "";
/* 5176 */     if ((date.contains("/") & ((stringDate(date) != null) ? 1 : 0)) != 0) {
/* 5177 */       String[] split = date.split("/");
/* 5178 */       result = split[2] + "-" + split[1] + "-" + split[0];
/* 5179 */       return result;
/*      */     } 
/* 5181 */     return date;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean estNumerique(String lettreChiffre) {
/* 5192 */     char[] lc = lettreChiffre.toCharArray();
/* 5193 */     for (char c : lc) {
/* 5194 */       if (!Character.isDigit(c)) {
/* 5195 */         return false;
/*      */       }
/*      */     } 
/* 5198 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date lastDayOfMonth(Date daty) throws Exception {
/* 5209 */     Calendar c = Calendar.getInstance();
/* 5210 */     c.setTime(daty);
/* 5211 */     c.set(5, c.getActualMaximum(5));
/* 5212 */     return new Date(c.getTimeInMillis());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String separerEnMillier(String nombre) {
/* 5222 */     String s = "";
/* 5223 */     char[] tab = nombre.toCharArray();
/*      */     
/* 5225 */     int k = 1;
/* 5226 */     for (int i = tab.length - 1; i >= 0; i--) {
/* 5227 */       char t = tab[i];
/* 5228 */       s = String.valueOf(t) + s;
/* 5229 */       if (k == 3) {
/* 5230 */         s = " " + s;
/* 5231 */         k = 1;
/*      */       } else {
/* 5233 */         k++;
/*      */       } 
/*      */     } 
/* 5236 */     return s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getNumeroPage(int indice, int n) {
/* 5246 */     int k = 1;
/* 5247 */     while (k > 0) {
/* 5248 */       if (indice < k * n) {
/* 5249 */         return k + 1;
/*      */       }
/* 5251 */       k++;
/*      */     } 
/* 5253 */     return 2;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int genererNouveauNumero(int indice, int n) {
/* 5263 */     int k = 1;
/* 5264 */     while (k > 0) {
/* 5265 */       if (indice < k * n) {
/* 5266 */         return k * n + 2;
/*      */       }
/* 5268 */       k++;
/*      */     } 
/* 5270 */     return 2;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getParametreAnnee() {
/* 5279 */     Connection conn = null;
/*      */     try {
/* 5281 */       conn = (new UtilDB()).GetConn();
/* 5282 */       TypeObjet o = new TypeObjet();
/* 5283 */       o.setNomTable("configuration");
/*      */       
/* 5285 */       TypeObjet[] list = (TypeObjet[])CGenUtil.rechercher((ClassMAPTable)o, null, null, conn, " AND ID = 'PRM00001'");
/* 5286 */       if (list != null && list.length != 0) {
/* 5287 */         return list[0].getVal();
/*      */       }
/* 5289 */     } catch (Exception ex) {
/* 5290 */       ex.printStackTrace();
/*      */     } finally {
/* 5292 */       if (conn != null) {
/*      */         try {
/* 5294 */           conn.close();
/* 5295 */         } catch (Exception e) {
/* 5296 */           e.printStackTrace();
/*      */         } 
/*      */       }
/*      */     } 
/* 5300 */     return getAnneeEnCours();
/*      */   }
/*      */   
/*      */   public static int getMillenismeAnnee(String annee) {
/* 5304 */     return stringToInt(annee.substring(2));
/*      */   }
/*      */   
/*      */   public static String[] formerTableauGroupe(String val1, String val2) throws Exception {
/* 5308 */     String[] retour = null;
/* 5309 */     if ((val1 == null || val1.compareToIgnoreCase("") == 0 || val1.compareToIgnoreCase("-") == 0) && val2 != null && val2
/* 5310 */       .compareToIgnoreCase("") != 0) {
/* 5311 */       retour = new String[1];
/* 5312 */       retour[0] = val2;
/* 5313 */       return retour;
/* 5314 */     }  if ((val2 == null || val2.compareToIgnoreCase("") == 0) && val1 != null && val1
/* 5315 */       .compareToIgnoreCase("") != 0) {
/* 5316 */       retour = new String[1];
/* 5317 */       retour[0] = val1;
/* 5318 */       return retour;
/* 5319 */     }  if ((val2 == null || val2.compareToIgnoreCase("") == 0) && (val1 == null || val1
/* 5320 */       .compareToIgnoreCase("") == 0)) {
/* 5321 */       return null;
/*      */     }
/* 5323 */     retour = new String[2];
/* 5324 */     retour[0] = val1;
/* 5325 */     retour[1] = val2;
/* 5326 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String TraitementMots(String mots) {
/* 5336 */     String motsApres = "";
/* 5337 */     int longueurMots = mots.length();
/* 5338 */     int resteDivision = longueurMots % 4;
/* 5339 */     int nbDivision = longueurMots / 4 + 1;
/* 5340 */     for (int i = 0; i < nbDivision; i++) {
/* 5341 */       if (resteDivision == 0 && i < nbDivision - 1)
/*      */       {
/* 5343 */         motsApres = (i == nbDivision - 2) ? (motsApres + "<div>" + mots.substring(i * 4, longueurMots) + "</div>") : (motsApres + "<div>" + mots.substring(i * 4, i * 4 + 4) + "-</div>");
/*      */       }
/* 5345 */       if (resteDivision > 0)
/*      */       {
/*      */         
/* 5348 */         motsApres = (i == nbDivision - 1) ? (motsApres + "<div>" + mots.substring(i * 4, i * 4 + resteDivision) + "</div>") : (motsApres + "<div>" + mots.substring(i * 4, i * 4 + 4) + "-</div>");
/*      */       }
/*      */     } 
/* 5351 */     return motsApres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String TraitementMotsVerticale(String mots) {
/* 5360 */     String motsApres = "";
/* 5361 */     int longueurMots = mots.length();
/* 5362 */     int nbDivision = longueurMots / 4 + 1;
/* 5363 */     for (int i = 0; i < nbDivision; i++) {
/* 5364 */       motsApres = motsApres + motsApres + "<div>" + mots.substring(i, i + 1) + "</div>";
/*      */     }
/* 5366 */     return motsApres;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double[] calculValeur(double na, double nc, double ma, double mc) {
/* 5378 */     double[] coef = new double[2]; while (true) {
/* 5379 */       if ((((na > ma) ? 1 : 0) & ((nc < mc) ? 1 : 0)) != 0) {
/* 5380 */         nc += 0.01D;
/* 5381 */         na -= 0.01D; continue;
/*      */       }  break;
/* 5383 */     }  coef[0] = na;
/* 5384 */     coef[1] = nc;
/* 5385 */     return coef;
/*      */   }
/*      */   
/*      */   public static String getValPourcentage(String valeur) {
/* 5389 */     return null;
/*      */   }
/*      */   
/*      */   public static String remplacePourcentage(String valeur) {
/* 5393 */     String retour = "";
/* 5394 */     if (valeur == null) {
/* 5395 */       return "";
/*      */     }
/* 5397 */     char[] val = new char[valeur.length()];
/* 5398 */     val = valeur.toCharArray();
/* 5399 */     int taille = val.length;
/* 5400 */     if (valeur.compareToIgnoreCase("") == 0) {
/* 5401 */       return "";
/*      */     }
/* 5403 */     if (valeur.compareToIgnoreCase("%") == 0 || valeur == null) {
/* 5404 */       return "%25";
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5424 */     retour = remplaceMot(valeur, "%", "%25");
/* 5425 */     retour = remplaceMot(retour, " ", "%20");
/* 5426 */     return retour;
/*      */   }
/*      */   
/*      */   public static String[] getBorneAnneeEnCours() {
/* 5430 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean checkNumber(String requested) throws Exception {
/* 5441 */     boolean numeric = true;
/*      */     try {
/* 5443 */       Double double_ = Double.valueOf(Double.parseDouble(requested));
/* 5444 */     } catch (NumberFormatException e) {
/* 5445 */       numeric = false;
/*      */     } 
/* 5447 */     return numeric;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getStringAC(String ac) {
/* 5457 */     String finals = "";
/* 5458 */     if (ac.indexOf("_") > 0) {
/* 5459 */       String[] tab = ac.split("_");
/* 5460 */       for (int i = 0; i < tab.length - 1; i++) {
/* 5461 */         finals = finals + tab[i] + "_";
/*      */       }
/*      */     } 
/* 5464 */     return finals;
/*      */   }
/*      */   
/*      */   public static String completerIntFin(int longuerChaine, int nombre) {
/* 5468 */     String zero = null;
/* 5469 */     zero = "";
/* 5470 */     for (int i = 0; i < longuerChaine - String.valueOf(nombre).length(); i++) {
/* 5471 */       zero = String.valueOf(String.valueOf(zero)).concat("0");
/*      */     }
/*      */     
/* 5474 */     return String.valueOf(String.valueOf(nombre)) + String.valueOf(zero);
/*      */   }
/*      */   
/*      */   public static String completerIntFin(int longuerChaine, String nombre2) {
/* 5478 */     String zero = null;
/* 5479 */     zero = "";
/* 5480 */     for (int i = 0; i < longuerChaine - nombre2.length(); i++) {
/* 5481 */       zero = String.valueOf(String.valueOf(zero)).concat("0");
/*      */     }
/*      */     
/* 5484 */     return nombre2 + String.valueOf(zero);
/*      */   }
/*      */   
/*      */   public static boolean isNumeric(String strNum) {
/*      */     try {
/* 5489 */       double d = Double.parseDouble(strNum);
/* 5490 */     } catch (NumberFormatException|NullPointerException nfe) {
/* 5491 */       return false;
/*      */     } 
/* 5493 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String escapeHtml(String value) {
/* 5504 */     if (value == null) return ""; 
/* 5505 */     return StringEscapeUtils.escapeHtml4(value).replace("'", "&#39;");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isChampNumerique(Champ c) {
/* 5520 */     if (c == null) return false; 
/* 5521 */     String typeJava = c.getTypeJava();
/* 5522 */     String typeSql = c.getTypeColonne();
/* 5523 */     if (typeJava != null) {
/* 5524 */       String t = typeJava.toLowerCase(Locale.ROOT);
/* 5525 */       if (t.equals("int") || t.equals("short") || t.equals("byte") || t.contains("integer") || t.contains("double") || t
/* 5526 */         .contains("float") || t.contains("long") || t.contains("bigdecimal") || t.contains("number")) {
/* 5527 */         return true;
/*      */       }
/*      */     } 
/* 5530 */     if (typeSql != null && typeSql.equalsIgnoreCase("Number")) {
/* 5531 */       return true;
/*      */     }
/* 5533 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isChampTexte(Champ c) {
/* 5548 */     if (c == null) return false; 
/* 5549 */     String typeJava = c.getTypeJava();
/* 5550 */     String typeSql = c.getTypeColonne();
/*      */     
/* 5552 */     if (typeJava != null) {
/* 5553 */       String t = typeJava.toLowerCase(Locale.ROOT);
/* 5554 */       if (t.contains("date") || t.contains("time") || t.contains("calendar")) {
/* 5555 */         return false;
/*      */       }
/*      */     } 
/* 5558 */     if (typeSql != null) {
/* 5559 */       String s = typeSql.toLowerCase(Locale.ROOT);
/* 5560 */       if (s.contains("date") || s.contains("time") || s.contains("timestamp")) {
/* 5561 */         return false;
/*      */       }
/*      */     } 
/* 5564 */     if (isChampNumerique(c)) {
/* 5565 */       return false;
/*      */     }
/* 5567 */     return true;
/*      */   }
/*      */   
/*      */   public static String[] transformerLangue(String[] mots, String lang) {
/* 5571 */     ResourceBundle RB = ResourceBundle.getBundle("text", new Locale(lang));
/* 5572 */     String[] ret = new String[mots.length];
/* 5573 */     for (int i = 0; i < mots.length; i++) {
/* 5574 */       ret[i] = RB.getString(mots[i]);
/*      */     }
/* 5576 */     return ret;
/*      */   }
/*      */   
/*      */   public static String completerIntFin(int longuerChaine, String nombre2, int nbr) {
/* 5580 */     String rpad = "";
/* 5581 */     for (int i = 0; i < longuerChaine - nombre2.length(); i++) {
/* 5582 */       rpad = rpad.concat(String.valueOf(nbr));
/*      */     }
/*      */     
/* 5585 */     return nombre2 + String.valueOf(rpad);
/*      */   }
/*      */   
/*      */   public static Date ajoutHeureDate(Date date, int nbheures) {
/* 5589 */     Calendar calendar = Calendar.getInstance();
/* 5590 */     calendar.setTime(date);
/* 5591 */     calendar.add(11, nbheures);
/*      */     
/* 5593 */     return new Date(calendar.getTime().getTime());
/*      */   }
/*      */   
/*      */   public static double string_to_double(String requested) throws Exception {
/* 5597 */     double res = 0.0D;
/* 5598 */     if (requested == null || requested.equals("")) {
/* 5599 */       throw new Exception("Au moin un champ est vide");
/*      */     }
/* 5601 */     res = Double.valueOf(requested).doubleValue();
/*      */     
/* 5603 */     return res;
/*      */   }
/*      */ 
/*      */   
/*      */   public static int getJourDateNombre(Date daty) {
/* 5608 */     Calendar cal = Calendar.getInstance();
/* 5609 */     cal.setTime(daty);
/* 5610 */     int day = cal.get(7);
/* 5611 */     return day;
/*      */   }
/*      */   
/*      */   public static int getWeekOfMonthFromDate(Date date) {
/* 5615 */     Calendar ca1 = Calendar.getInstance();
/* 5616 */     ca1.set(getAnnee(date), getMois(date) - 1, date.getDate());
/* 5617 */     ca1.setMinimalDaysInFirstWeek(1);
/* 5618 */     int wk = ca1.get(4);
/* 5619 */     return wk;
/*      */   }
/*      */   
/*      */   public static TreeMap<Integer, List<Date>> getListWeekWithDate(int mois, int annee) {
/* 5623 */     TreeMap<Integer, List<Date>> liste = new TreeMap<>();
/* 5624 */     Date dateDebut = string_date("dd/MM/yyyy", "01/" + mois + "/" + annee);
/* 5625 */     int lastDay = getLastDayOfDateSQL(dateDebut).getDate();
/* 5626 */     Date tmp = new Date(dateDebut.getTime());
/* 5627 */     for (int i = 1; i <= lastDay; i++) {
/* 5628 */       int wk = getWeekOfMonthFromDate(tmp);
/* 5629 */       if (!liste.containsKey(Integer.valueOf(wk))) {
/* 5630 */         liste.put(Integer.valueOf(wk), new ArrayList<>());
/* 5631 */         ((List<Date>)liste.get(Integer.valueOf(wk))).add(tmp);
/*      */       } else {
/* 5633 */         ((List<Date>)liste.get(Integer.valueOf(wk))).add(tmp);
/*      */       } 
/* 5635 */       tmp = ajoutJourDate(tmp, 1);
/*      */     } 
/* 5637 */     return liste;
/*      */   }
/*      */   
/*      */   private static double roundConge(double value) {
/*      */     double result;
/* 5642 */     if (value < 0.5D) {
/* 5643 */       result = 0.0D;
/* 5644 */     } else if (value >= 0.5D && value < 1.0D) {
/* 5645 */       result = 0.5D;
/* 5646 */     } else if (value >= 1.0D && value < 1.5D) {
/* 5647 */       result = 1.0D;
/* 5648 */     } else if (value >= 1.5D && value < 2.0D) {
/* 5649 */       result = 1.5D;
/* 5650 */     } else if (value >= 2.0D && value < 2.5D) {
/* 5651 */       result = 2.0D;
/*      */     } else {
/* 5653 */       result = 2.5D;
/*      */     } 
/* 5655 */     return result;
/*      */   }
/*      */   
/*      */   public static double calculerProrataCongeUp(Date daty) {
/* 5659 */     double prorata = 0.0D;
/* 5660 */     if (daty != null) {
/* 5661 */       Calendar cal = Calendar.getInstance();
/* 5662 */       cal.setTime(daty);
/* 5663 */       int jour = cal.get(5);
/* 5664 */       String lastDayString = getLastDayOfDate(daty);
/* 5665 */       Date lastDay = stringDate(formatterDaty(lastDayString));
/* 5666 */       cal.setTime(lastDay);
/* 5667 */       int lastjour = cal.get(5);
/* 5668 */       prorata = (lastjour - jour + 1) * 2.5D / lastjour;
/*      */     } 
/* 5670 */     return roundConge(prorata);
/*      */   }
/*      */   
/*      */   public static double calculerProrataCongeUp(Date daty1, Date daty2) {
/* 5674 */     double prorata = 0.0D;
/* 5675 */     if (daty1 != null && daty2 != null) {
/* 5676 */       Calendar cal = Calendar.getInstance();
/* 5677 */       cal.setTime(daty1);
/* 5678 */       int jour = cal.get(5);
/* 5679 */       cal.setTime(daty2);
/* 5680 */       int lastjour = cal.get(5);
/* 5681 */       prorata = (lastjour - jour + 1) * 2.5D / lastjour;
/*      */     } 
/* 5683 */     return roundConge(prorata);
/*      */   }
/*      */   
/*      */   public static double calculerProrataCongeDown(Date daty) {
/* 5687 */     double prorata = 0.0D;
/* 5688 */     if (daty != null) {
/* 5689 */       Calendar cal = Calendar.getInstance();
/* 5690 */       cal.setTime(daty);
/* 5691 */       double jour = cal.get(5);
/* 5692 */       String lastDayString = getLastDayOfDate(daty);
/* 5693 */       Date lastDay = stringDate(formatterDaty(lastDayString));
/* 5694 */       cal.setTime(lastDay);
/* 5695 */       double lastjour = cal.get(5);
/* 5696 */       prorata = jour * 2.5D / lastjour;
/*      */     } 
/* 5698 */     return roundConge(prorata);
/*      */   }
/*      */   
/*      */   public static Boolean isDouble(String arg) throws Exception {
/*      */     try {
/* 5703 */       Double.parseDouble(arg);
/* 5704 */     } catch (Exception e) {
/*      */       
/* 5706 */       return Boolean.valueOf(false);
/*      */     } 
/* 5708 */     return Boolean.valueOf(true);
/*      */   }
/*      */   
/*      */   public static boolean isNumber(String requested) throws Exception {
/* 5712 */     boolean numeric = true;
/*      */     try {
/* 5714 */       Double double_ = Double.valueOf(Double.parseDouble(requested));
/* 5715 */     } catch (NumberFormatException e) {
/* 5716 */       throw new Exception("Champ " + requested + " doit etre un nombre");
/*      */     } 
/* 5718 */     return numeric;
/*      */   }
/*      */   
/*      */   public static Date getDebutDuMoisByMoisAnnee(int mois, int annee) throws Exception {
/* 5722 */     return new Date(annee - 1900, mois - 1, 1);
/*      */   }
/*      */   
/*      */   public static Date getFinDuMoisByMoisAnnee(int mois, int annee) throws Exception {
/* 5726 */     return lastDayOfMonth(getDebutDuMoisByMoisAnnee(mois, annee));
/*      */   }
/*      */   public static Date getFinDuMoisByMoisAnnee(String mois, String annee) throws Exception {
/* 5729 */     return lastDayOfMonth(getDebutDuMoisByMoisAnnee(stringToInt(mois), stringToInt(annee)));
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean contientIgnoreCase(String valeurCible, String filtre) throws Exception {
/* 5734 */     String valCibleupper = valeurCible.toUpperCase();
/* 5735 */     if (filtre == null || filtre.compareToIgnoreCase("%") == 0) return true; 
/* 5736 */     String filtreUpper = filtre.toUpperCase();
/* 5737 */     if (filtreUpper.startsWith("%") && !filtreUpper.endsWith("%"))
/*      */     
/* 5739 */     { filtreUpper.substring(1);
/* 5740 */       if (valCibleupper.endsWith(filtre)) return true;
/*      */        }
/* 5742 */     else if (!filtreUpper.startsWith("%") && filtreUpper.endsWith("%") == true)
/*      */     
/* 5744 */     { filtreUpper.substring(0, filtreUpper.length());
/* 5745 */       if (valCibleupper.startsWith(filtreUpper)) return true;
/*      */        }
/* 5747 */     else if (filtreUpper.startsWith("%") == true && filtreUpper.endsWith("%") == true)
/*      */     
/* 5749 */     { filtreUpper.substring(0, filtreUpper.length());
/* 5750 */       filtreUpper.substring(1);
/* 5751 */       if (valCibleupper.contains(filtreUpper)) return true;
/*      */       
/*      */        }
/*      */     
/* 5755 */     else if (valCibleupper.compareToIgnoreCase(filtreUpper) == 0) { return true; }
/*      */     
/* 5757 */     return false;
/*      */   }
/*      */   
/*      */   public static String stringToTab(String[] s, String quote, String virgule) {
/* 5761 */     String res = "";
/*      */     try {
/* 5763 */       res = quote + s[0] + quote;
/* 5764 */       for (int i = 1; i < s.length; i++) {
/* 5765 */         res = res + virgule + quote + s[i] + quote;
/*      */       }
/* 5767 */     } catch (NumberFormatException ex) {
/* 5768 */       ex.printStackTrace();
/*      */     } 
/* 5770 */     return res;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getMaxId(String table) {
/* 5775 */     String retour = "---";
/* 5776 */     Connection c = null;
/*      */     try {
/* 5778 */       c = (new UtilDB()).GetConn();
/* 5779 */       Statement sta = c.createStatement();
/* 5780 */       ResultSet res = sta.executeQuery("select max(id) from " + table);
/* 5781 */       res.next();
/* 5782 */       retour = res.getString(1);
/* 5783 */     } catch (Exception ex) {
/* 5784 */       ex.printStackTrace();
/*      */     } finally {
/*      */       try {
/* 5787 */         c.close();
/* 5788 */       } catch (SQLException ex) {
/* 5789 */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */     
/* 5793 */     return retour;
/*      */   }
/*      */   
/*      */   public static Date stringDate(String daty, String format) {
/* 5797 */     Date sqlDate = dateDuJourSql();
/*      */     try {
/* 5799 */       SimpleDateFormat sdf = new SimpleDateFormat(format);
/* 5800 */       Date date = sdf.parse(daty);
/* 5801 */       sqlDate = new Date(date.getTime());
/* 5802 */     } catch (Exception e) {
/* 5803 */       System.out.println("Error stringDate :".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*      */     } 
/* 5805 */     return sqlDate;
/*      */   }
/*      */   
/*      */   public static List<Date> getDateInInterval(Date debut, Date fin, String type, int[] jours) throws Exception {
/* 5809 */     List<Date> result = new ArrayList<>();
/* 5810 */     Calendar calendar = Calendar.getInstance();
/*      */ 
/*      */ 
/*      */     
/* 5814 */     for (int i = 0;; i++) {
/* 5815 */       Date temp = addType(debut, type, i);
/* 5816 */       for (int j = 0, k = 0; k < jours.length; j++) {
/* 5817 */         Date temp1 = addDay(temp, j);
/* 5818 */         calendar.setTime(temp1);
/* 5819 */         if (fin.after(temp1) && calendar.get(7) == jours[k]) {
/* 5820 */           k++;
/* 5821 */           result.add(copyValue(temp1));
/*      */         } 
/* 5823 */         if (fin.before(temp1))
/*      */           break; 
/*      */       } 
/* 5826 */       if (fin.before(temp))
/*      */         break; 
/*      */     } 
/* 5829 */     return result;
/*      */   }
/*      */   
/*      */   public static Date copyValue(Date date) throws Exception {
/* 5833 */     return new Date(date.getTime());
/*      */   }
/*      */   
/*      */   public static Date addType(Date date, String type, int amount) throws Exception {
/* 5837 */     if (Constante.typeIntervalJour.compareToIgnoreCase(type) == 0) {
/* 5838 */       return addDay(date, amount);
/*      */     }
/* 5840 */     if (Constante.typeIntervalHebdo.compareToIgnoreCase(type) == 0) {
/* 5841 */       return addWeek(date, amount);
/*      */     }
/* 5843 */     if (Constante.typeIntervalbimensuel.compareToIgnoreCase(type) == 0) {
/* 5844 */       return addWeek(date, 2 * amount);
/*      */     }
/* 5846 */     if (Constante.typeIntervalMensuel.compareToIgnoreCase(type) == 0) {
/* 5847 */       return addMonth(date, amount);
/*      */     }
/*      */     
/* 5850 */     throw new Exception("Interval non valide !");
/*      */   }
/*      */ 
/*      */   
/*      */   public static Date addDay(Date date, int amount) throws Exception {
/* 5855 */     Calendar calendar = Calendar.getInstance();
/* 5856 */     calendar.setTime(date);
/* 5857 */     calendar.add(5, amount);
/* 5858 */     return new Date(calendar.getTime().getTime());
/*      */   }
/*      */   
/*      */   public static Date addMonth(Date date, int amount) throws Exception {
/* 5862 */     Calendar calendar = Calendar.getInstance();
/* 5863 */     calendar.setTime(date);
/* 5864 */     calendar.add(2, amount);
/* 5865 */     return new Date(calendar.getTime().getTime());
/*      */   }
/*      */   
/*      */   public static Date addWeek(Date date, int amount) throws Exception {
/* 5869 */     return addDay(date, 7 * amount);
/*      */   }
/*      */   
/*      */   public static int[] stringToInt(String[] value) {
/* 5873 */     int[] ret = new int[value.length];
/* 5874 */     for (int i = 0; i < value.length; i++) {
/* 5875 */       ret[i] = stringToInt(value[i]);
/*      */     }
/* 5877 */     return ret;
/*      */   }
/*      */   
/*      */   public static boolean isWeekEndSunday(Date date) throws Exception {
/* 5881 */     Calendar calendar = Calendar.getInstance();
/* 5882 */     calendar.setTime(date);
/* 5883 */     int dayOfWeek = calendar.get(7);
/* 5884 */     return (1 == dayOfWeek);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<Date> getIntervalleDateNonFerieParType(Date debut, Date fin, String type, String[] jours) throws Exception {
/* 5895 */     int[] joursint = stringToInt(jours);
/*      */ 
/*      */     
/* 5898 */     List<Date> dateinterval = getDateInInterval(debut, fin, type, joursint);
/* 5899 */     List<Date> result = new ArrayList<>();
/* 5900 */     int limit = dateinterval.size();
/* 5901 */     System.out.println("limit: " + limit);
/* 5902 */     for (int i = 0; i < limit; i++) {
/* 5903 */       Date temp = dateinterval.get(i);
/* 5904 */       if (!isWeekEndSunday(temp))
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 5912 */         result.add(temp);
/*      */       }
/*      */     } 
/* 5915 */     return result;
/*      */   }
/*      */   
/*      */   public static Date stringToSqlDate(String pattern, String daty) {
/* 5919 */     Date dateUtil = stringToDate(pattern, daty);
/* 5920 */     Date ret = new Date(dateUtil.getTime());
/* 5921 */     return ret;
/*      */   }
/*      */   
/*      */   public static Date getDateDebutDuplication(Date datyinf, int jour) {
/*      */     while (true) {
/* 5926 */       if (datyinf.getDay() == jour) {
/* 5927 */         return datyinf;
/*      */       }
/* 5929 */       datyinf = ajoutJourDate(datyinf, 1);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Date[] getListDateDebutDuplication(Date datyinf, int[] jours) {
/* 5934 */     Date[] list = new Date[jours.length];
/* 5935 */     for (int i = 0; i < jours.length; i++) {
/* 5936 */       list[i] = getDateDebutDuplication(datyinf, jours[i]);
/*      */     }
/* 5938 */     return list;
/*      */   }
/*      */   
/*      */   public static String incrementLastNumber(String id) {
/* 5942 */     int underscoreIndex = id.lastIndexOf("_");
/* 5943 */     if (underscoreIndex == -1) {
/* 5944 */       return id;
/*      */     }
/* 5946 */     String prefix = id.substring(0, underscoreIndex + 1);
/* 5947 */     String numberPart = id.substring(underscoreIndex + 1);
/*      */     try {
/* 5949 */       int number = Integer.parseInt(numberPart);
/* 5950 */       return prefix + (number + 1);
/* 5951 */     } catch (NumberFormatException e) {
/* 5952 */       return id;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String formatterDatyPerso(Date date, String pattern, Locale locale) {
/* 5957 */     if (date == null) return ""; 
/* 5958 */     if (locale == null) locale = Locale.FRENCH; 
/* 5959 */     if (pattern == null || pattern.isEmpty()) pattern = "dd/MMM/yyyy";
/*      */     
/*      */     try {
/* 5962 */       SimpleDateFormat fmt = new SimpleDateFormat(pattern, locale);
/* 5963 */       String result = fmt.format(date);
/*      */       
/* 5965 */       if (locale.equals(Locale.ENGLISH)) {
/* 5966 */         result = addEnglishDaySuffix(result, date, pattern);
/*      */       }
/*      */       
/* 5969 */       return result;
/* 5970 */     } catch (Exception e) {
/* 5971 */       return (new SimpleDateFormat("dd/MMM/yyyy", locale)).format(date);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static String addEnglishDaySuffix(String formattedDate, Date date, String pattern) {
/* 5976 */     if (!pattern.contains("d")) return formattedDate; 
/* 5977 */     int day = Integer.parseInt((new SimpleDateFormat("d")).format(date));
/* 5978 */     String suffix = getEnglishDaySuffix(day);
/* 5979 */     return formattedDate.replaceFirst("\\b" + day + "\\b", day + suffix);
/*      */   }
/*      */   
/*      */   private static String getEnglishDaySuffix(int day) {
/* 5983 */     if (day >= 11 && day <= 13) return "th"; 
/* 5984 */     switch (day % 10) { case 1:
/* 5985 */         return "st";
/* 5986 */       case 2: return "nd";
/* 5987 */       case 3: return "rd"; }
/* 5988 */      return "th";
/*      */   }
/*      */ 
/*      */   
/*      */   public static int getPreviousIndex(String[] roles, String current) {
/* 5993 */     int index = -1;
/* 5994 */     for (int i = 0; i < roles.length; i++) {
/* 5995 */       if (roles[i].equalsIgnoreCase(current)) {
/* 5996 */         index = i;
/*      */         break;
/*      */       } 
/*      */     } 
/* 6000 */     if (index > 0) {
/* 6001 */       return index - 1;
/*      */     }
/* 6003 */     return -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getPreviousRole(String[] roles, String current) {
/* 6008 */     int index = -1;
/* 6009 */     for (int i = 0; i < roles.length; i++) {
/* 6010 */       if (roles[i].equalsIgnoreCase(current)) {
/* 6011 */         index = i;
/*      */         break;
/*      */       } 
/*      */     } 
/* 6015 */     if (index > 0) {
/* 6016 */       return roles[index - 1];
/*      */     }
/* 6018 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private static void estValide(String format, String valeur) throws Exception {
/* 6023 */     Pattern p = Pattern.compile(format);
/* 6024 */     Matcher m = p.matcher(valeur);
/*      */     
/* 6026 */     if (!m.matches()) {
/* 6027 */       throw new Exception("Heure non valide");
/*      */     }
/*      */   }
/*      */   
/*      */   public static String checkHeureFormat(String heure) throws Exception {
/* 6032 */     String heureValide = heure;
/*      */     
/* 6034 */     if (heure != null && !heure.trim().isEmpty()) {
/* 6035 */       String[] timeSplit = heure.split(":");
/*      */       
/* 6037 */       String formatHeure = "([01]?[0-9]|2[0-3])";
/* 6038 */       String formatMinSec = "[0-5][0-9]";
/*      */       
/* 6040 */       estValide(formatHeure, timeSplit[0]);
/* 6041 */       estValide(formatMinSec, timeSplit[1]);
/*      */       
/* 6043 */       if (timeSplit.length > 2) {
/* 6044 */         estValide(formatMinSec, timeSplit[2]);
/*      */       } else {
/* 6046 */         if (!heure.endsWith(":")) {
/* 6047 */           heureValide = heureValide + ":";
/*      */         }
/*      */         
/* 6050 */         heureValide = heureValide + "00";
/*      */       } 
/*      */     } 
/*      */     
/* 6054 */     return heureValide;
/*      */   }
/*      */   
/*      */   public static double parseNombreFrancais(String valeur) {
/* 6058 */     if (valeur == null || valeur.trim().isEmpty()) {
/* 6059 */       return 0.0D;
/*      */     }
/* 6061 */     valeur = valeur.replace(" ", "").replace(" ", "");
/*      */     
/* 6063 */     valeur = valeur.replace(",", ".");
/*      */     
/* 6065 */     return Double.parseDouble(valeur);
/*      */   }
/*      */   
/*      */   public static Map<String, String[]> transformerEtiquetteToMapTotal(ValeurEtiquette[][] data) throws Exception {
/* 6069 */     Map<String, String[]> map = (Map)new LinkedHashMap<>();
/*      */     try {
/* 6071 */       ValeurEtiquette[][] val = data;
/* 6072 */       for (int i = 0; i < val.length; i++) {
/* 6073 */         String[] tabString = val[i][(val[i]).length - 1].getValeur().split("<BR>");
/*      */         
/* 6075 */         for (int k = 0; k < tabString.length; k++) {
/* 6076 */           tabString[k] = tabString[k].replace(" ", "");
/*      */         }
/*      */         
/* 6079 */         if (!val[i][0].getValeur().trim().isEmpty()) {
/* 6080 */           map.put(val[i][0].getValeur(), tabString);
/*      */         }
/*      */       }
/*      */     
/* 6084 */     } catch (Exception e) {
/* 6085 */       e.printStackTrace();
/* 6086 */       throw new Exception("Erreur lors de la transformation");
/*      */     } 
/* 6088 */     return map;
/*      */   }
/*      */   
/*      */   public static Map<String, String[]> transformerEtiquetteToMapTotalMerge(ValeurEtiquette[][] data) throws Exception {
/* 6092 */     Map<String, String[]> map = (Map)new LinkedHashMap<>();
/*      */     try {
/* 6094 */       ValeurEtiquette[][] val = data;
/* 6095 */       for (int i = 0; i < val.length; i++) {
/* 6096 */         String[] tabString = val[i][(val[i]).length - 1].getValeur().split("<BR>");
/*      */         
/* 6098 */         for (int k = 0; k < tabString.length; k++) {
/* 6099 */           tabString[k] = tabString[k].replace(" ", "");
/*      */         }
/*      */         
/* 6102 */         if (!val[i][0].getValeur().trim().isEmpty()) {
/*      */           
/* 6104 */           String key = val[i][0].getValeur();
/* 6105 */           String[] nouveau = tabString;
/*      */           
/* 6107 */           if (map.containsKey(key)) {
/*      */             
/* 6109 */             System.out.println("cle = " + key);
/* 6110 */             String[] ancien = map.get(key);
/*      */             
/* 6112 */             int taille = Math.max(ancien.length, nouveau.length);
/*      */             
/* 6114 */             System.out.println("taille = " + taille);
/* 6115 */             String[] fusion = new String[taille];
/*      */             
/* 6117 */             for (int l = 0; l < taille; l++) {
/*      */               
/* 6119 */               double vAncien = 0.0D;
/* 6120 */               double vNouveau = 0.0D;
/*      */               
/* 6122 */               if (l < ancien.length) {
/* 6123 */                 try { vAncien = parseNombreFrancais(ancien[l]); } catch (Exception exception) {}
/*      */               }
/*      */               
/* 6126 */               if (l < nouveau.length) {
/* 6127 */                 try { vNouveau = parseNombreFrancais(nouveau[l]); } catch (Exception exception) {}
/*      */               }
/*      */               
/* 6130 */               double resultat = vAncien + vNouveau;
/*      */               
/* 6132 */               System.out.println("ancien = " + vAncien);
/* 6133 */               System.out.println("nouveau = " + vNouveau);
/* 6134 */               fusion[l] = String.valueOf(resultat);
/*      */             } 
/*      */             
/* 6137 */             map.put(key, fusion);
/*      */           } else {
/*      */             
/* 6140 */             map.put(key, nouveau);
/*      */           }
/*      */         
/*      */         } 
/*      */       } 
/* 6145 */     } catch (Exception e) {
/* 6146 */       e.printStackTrace();
/* 6147 */       throw new Exception("Erreur lors de la transformation");
/*      */     } 
/* 6149 */     return map;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getDebutMois() {
/* 6156 */     LocalDate debut = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
/* 6157 */     return Date.valueOf(debut);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getDebutMoisString() {
/* 6164 */     LocalDate debut = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
/* 6165 */     return debut.format(FORMATTER);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getFinMois() {
/* 6172 */     LocalDate fin = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
/* 6173 */     return Date.valueOf(fin);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getFinMoisString() {
/* 6180 */     LocalDate fin = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
/* 6181 */     return fin.format(FORMATTER);
/*      */   }
/*      */   
/*      */   public static Map<String, String[]> transformerEtiquetteToMapLigne(ValeurEtiquette[][] data, boolean total) throws Exception {
/* 6185 */     Map<String, String[]> map = (Map)new LinkedHashMap<>();
/*      */     try {
/* 6187 */       ValeurEtiquette[][] val = data;
/* 6188 */       for (int i = 0; i < val.length; i++) {
/* 6189 */         int ln = (val[i]).length + (total ? 0 : -1);
/* 6190 */         String[] tabString = new String[(val[i]).length + (total ? -1 : -2)];
/* 6191 */         for (int j = 1; j < ln; j++) {
/* 6192 */           tabString[j - 1] = val[i][j].getValeur();
/* 6193 */           if (!val[i][0].getValeur().trim().isEmpty()) {
/* 6194 */             map.put(val[i][0].getValeur(), tabString);
/*      */           }
/*      */         }
/*      */       
/*      */       } 
/* 6199 */     } catch (Exception e) {
/* 6200 */       e.printStackTrace();
/* 6201 */       throw e;
/*      */     } 
/* 6203 */     return map;
/*      */   }
/*      */   
/*      */   public static Map<String, String[]> transformerEtiquetteToMapLigne(ValeurEtiquette[][] data) throws Exception {
/* 6207 */     return transformerEtiquetteToMapLigne(data, false);
/*      */   }
/*      */   
/*      */   public static String[] transformerEtiquetteToTab(ValeurEtiquette[][] data) throws Exception {
/* 6211 */     return transformerEtiquetteToTab(data, false);
/*      */   }
/*      */   public static String[] transformerEtiquetteToTab(ValeurEtiquette[][] data, boolean total) throws Exception {
/* 6214 */     int ln = (data[0]).length + (total ? -1 : -2);
/* 6215 */     String[] tab = new String[ln];
/*      */     try {
/* 6217 */       ValeurEtiquette[][] val = data;
/* 6218 */       for (int i = 1; i < (val[0]).length - 1; i++) {
/* 6219 */         String valeur = val[0][i].getValeur();
/* 6220 */         tab[i - 1] = valeur;
/*      */       } 
/* 6222 */       if (total) {
/* 6223 */         tab[ln - 1] = "Total";
/*      */       }
/*      */     }
/* 6226 */     catch (Exception e) {
/* 6227 */       e.printStackTrace();
/* 6228 */       throw e;
/*      */     } 
/* 6230 */     return tab;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String ajoutHeure(String heure, int aAjouterHeure, int aAjouterMin, int aAjouterSec) {
/* 6238 */     int result = 0;
/*      */     
/* 6240 */     String[] hms = split(heure, ":");
/*      */     
/* 6242 */     int heureEnSec = stringToInt(hms[0]);
/* 6243 */     int minEnSec = stringToInt(hms[1]);
/* 6244 */     int seconde = 0;
/* 6245 */     if (hms.length > 2) seconde = stringToInt(hms[2]);
/*      */     
/* 6247 */     int secondeFin = seconde + aAjouterSec;
/*      */     
/* 6249 */     int minFin = minEnSec + aAjouterMin;
/*      */     
/* 6251 */     int heureFin = aAjouterHeure + heureEnSec;
/*      */ 
/*      */     
/* 6254 */     minFin += secondeFin / 60;
/* 6255 */     secondeFin %= 60;
/*      */     
/* 6257 */     heureFin += minFin / 60;
/* 6258 */     minFin %= 60;
/* 6259 */     if (secondeFin < 0) {
/*      */       
/* 6261 */       int minNeg = secondeFin / 60 + 1;
/* 6262 */       minFin -= minNeg;
/* 6263 */       secondeFin += 60 * minNeg;
/*      */     } 
/*      */     
/* 6266 */     if (minFin < 0) {
/*      */       
/* 6268 */       int heureNeg = minFin / 60 + 1;
/* 6269 */       heureFin -= heureNeg;
/* 6270 */       minFin += 60 * heureNeg;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 6275 */     return completerInt(2, heureFin) + ":" + completerInt(2, minFin) + ":" + completerInt(2, secondeFin);
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean estTelephoneValide(String phone) {
/* 6280 */     boolean ret = true;
/* 6281 */     String[] telephones = phone.split(";");
/* 6282 */     if (telephones.length == 0) {
/*      */       
/* 6284 */       if (!phone.startsWith("0") || !estNumerique(phone.trim()) || phone.length() < 9) {
/* 6285 */         ret = false;
/*      */       }
/*      */     } else {
/* 6288 */       for (String s : telephones) {
/* 6289 */         if (!s.startsWith("0") || !estNumerique(s.trim()) || s.length() < 9) {
/* 6290 */           return false;
/*      */         }
/*      */       } 
/*      */     } 
/* 6294 */     return ret;
/*      */   }
/*      */   
/*      */   public static double modifPack(double quantiteparpack, double quantite) {
/* 6298 */     double qte = arrondir(quantite / quantiteparpack, 0);
/* 6299 */     qte *= quantiteparpack;
/* 6300 */     return qte;
/*      */   }
/*      */   
/*      */   public static String strCheck(String str) {
/* 6304 */     if (str == null) {
/* 6305 */       str = "";
/*      */     } else {
/* 6307 */       str = str.trim();
/*      */     } 
/* 6309 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean testHeureValideBool(String heure) {
/*      */     try {
/* 6316 */       String result = testHeureValide(heure);
/* 6317 */       return true;
/*      */     }
/* 6319 */     catch (Exception e) {
/*      */       
/* 6321 */       return false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static double extraireChiffres(String str) {
/* 6326 */     double resultats = 0.0D;
/* 6327 */     Pattern pattern = Pattern.compile("[0-9]+(?:[,.][0-9]+)?");
/* 6328 */     Matcher matcher = pattern.matcher(str);
/* 6329 */     StringBuilder chiffres = new StringBuilder();
/* 6330 */     while (matcher.find()) {
/* 6331 */       chiffres.append(matcher.group());
/*      */     }
/*      */     try {
/* 6334 */       resultats = Double.parseDouble(chiffres.toString().replace(',', '.'));
/* 6335 */     } catch (NumberFormatException e) {
/* 6336 */       resultats = 0.0D;
/* 6337 */       e.printStackTrace();
/*      */     } 
/* 6339 */     return resultats;
/*      */   }
/*      */   
/*      */   public static String testHeureValide2(String heure) throws Exception {
/* 6343 */     String replace = null;
/* 6344 */     if (heure.contains(":")) {
/* 6345 */       return transformeHeure(heure);
/*      */     }
/* 6347 */     if (heure.contains("H")) {
/* 6348 */       replace = heure.replace("H", ":");
/* 6349 */       if (replace.contains("MIN")) {
/* 6350 */         replace = replace.replace("MIN", "");
/* 6351 */         return transformeHeure(replace);
/* 6352 */       }  if (replace.contains("MN")) {
/* 6353 */         replace = replace.replace("MN", "");
/* 6354 */         return transformeHeure(replace);
/* 6355 */       }  if (replace.contains("M")) {
/* 6356 */         replace = replace.replace("M", "");
/* 6357 */         return transformeHeure(replace);
/* 6358 */       }  if ((replace.split(":")).length == 1) {
/* 6359 */         replace = replace + "00";
/*      */       }
/* 6361 */       return transformeHeure(replace.toString());
/*      */     } 
/* 6363 */     if (heure.contains("h")) {
/* 6364 */       replace = heure.replace("h", ":");
/* 6365 */       if (replace.contains("min")) {
/* 6366 */         replace = replace.replace("min", "");
/* 6367 */         return transformeHeure(replace);
/* 6368 */       }  if (replace.contains("mn")) {
/* 6369 */         replace = replace.replace("mn", "");
/* 6370 */         return transformeHeure(replace);
/* 6371 */       }  if (replace.contains("m")) {
/* 6372 */         replace = replace.replace("m", "");
/* 6373 */         return transformeHeure(replace);
/* 6374 */       }  if ((replace.split(":")).length == 1) {
/* 6375 */         replace = replace + "00";
/*      */       }
/* 6377 */       return transformeHeure(replace.toString());
/*      */     } 
/* 6379 */     throw new Exception("Heure non valide.");
/*      */   }
/*      */ 
/*      */   
/*      */   public static String replaceDateApresWhere(ClassMAPTable arg) throws Exception {
/* 6384 */     String result = "";
/* 6385 */     Field[] fields = arg.getFieldList();
/* 6386 */     for (Field column : fields) {
/* 6387 */       column.setAccessible(true);
/* 6388 */       if (column.getType().equals(Date.class)) {
/* 6389 */         if (column.get(arg) != null) {
/* 6390 */           result = result + " and " + column.getName() + " = '" + formatterDaty((Date)column.get(arg)) + "'";
/* 6391 */           column.set(arg, (Object)null);
/*      */         } 
/* 6393 */       } else if (column.getType().equals(Time.class) && 
/* 6394 */         column.get(arg) != null) {
/* 6395 */         result = result + " and " + column.getName() + " = '" + column.get(arg) + "'";
/* 6396 */         column.set(arg, (Object)null);
/*      */       } 
/*      */     } 
/*      */     
/* 6400 */     return result;
/*      */   }
/*      */   
/*      */   public static String[] getMailcc(Connection c) throws Exception {
/* 6404 */     String[] retour = null;
/*      */     try {
/* 6406 */       List<String> temp = new ArrayList<>();
/* 6407 */       TypeObjet mail = new TypeObjet();
/* 6408 */       mail.setNomTable("mailcc");
/* 6409 */       TypeObjet[] tabMail = (TypeObjet[])CGenUtil.rechercher((ClassMAPTable)mail, null, null, c, "");
/* 6410 */       if (tabMail.length > 0) {
/* 6411 */         int i; for (i = 0; i < tabMail.length; i++) {
/* 6412 */           temp.add(tabMail[i].getVal());
/*      */         }
/* 6414 */         retour = new String[temp.size()];
/* 6415 */         for (i = 0; i < temp.size(); i++) {
/* 6416 */           retour[i] = temp.get(i);
/*      */         }
/*      */       } 
/* 6419 */     } catch (Exception e) {
/* 6420 */       e.printStackTrace();
/* 6421 */       throw e;
/*      */     } 
/* 6423 */     return retour;
/*      */   }
/*      */   
/*      */   public static String dateCheck(String date1) {
/* 6427 */     if (date1 == null || date1.trim().isEmpty())
/* 6428 */       date1 = dateDuJour(); 
/* 6429 */     return date1;
/*      */   }
/*      */   
/*      */   public static String getMoisEnCoursReelString() {
/* 6433 */     return completerInt(2, getMoisEnCoursReel());
/*      */   }
/*      */   
/*      */   public static String ajouterParam(String[] param, String[] val) {
/* 6437 */     String retour = "";
/* 6438 */     for (int i = 0; i < param.length; i++) {
/* 6439 */       retour = retour + param[i] + "=" + val[i];
/*      */       
/* 6441 */       if (i < param.length - 1) {
/* 6442 */         retour = retour + "-";
/*      */       }
/*      */     } 
/* 6445 */     return retour;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String enleverSeparateurMillier(String valeur) {
/* 6454 */     if (valeur == null) {
/* 6455 */       return null;
/*      */     }
/* 6457 */     return valeur.replaceAll("[\\s\\u00A0\\u202F]", "");
/*      */   }
/*      */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\Utilitaire.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */