/*     */ package utilitaire;
/*     */ 
/*     */ import java.math.BigDecimal;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChiffreLettre
/*     */ {
/*     */   public static String convertIntToString(long intToString) {
/*  25 */     long valeur = intToString;
/*  26 */     String result = "";
/*  27 */     if (valeur < 0L) {
/*     */       
/*  29 */       result = "-";
/*  30 */       valeur = -1L * valeur;
/*     */     } 
/*  32 */     if (valeur > 1000000000L) {
/*     */       
/*  34 */       long valeurSupMilliard = valeur / 1000000000L;
/*  35 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurSupMilliard)).append(" milliard")));
/*  36 */       valeur -= valeurSupMilliard * 1000000000L;
/*     */     } 
/*  38 */     if (valeur < 1000000000L && valeur > 1000000L) {
/*     */       
/*  40 */       int valeurMillion = (int)valeur / 1000000;
/*  41 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurMillion)).append(" million(s)")));
/*  42 */       valeur -= (valeurMillion * 1000000);
/*     */     } 
/*  44 */     if (valeur < 1000000L && valeur > 1000L) {
/*     */       
/*  46 */       int valeurMille = (int)valeur / 1000;
/*  47 */       if (valeurMille > 1) {
/*  48 */         result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurMille)).append(" mille")));
/*     */       } else {
/*  50 */         result = String.valueOf(String.valueOf(result)).concat(" mille");
/*  51 */       }  valeur -= (valeurMille * 1000);
/*     */     } 
/*  53 */     if (valeur < 1000L && valeur > 100L) {
/*     */       
/*  55 */       int valeurCent = (int)valeur / 100;
/*  56 */       if (valeurCent > 1) {
/*  57 */         result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurCent)).append(" cent")));
/*     */       } else {
/*  59 */         result = String.valueOf(String.valueOf(result)).concat(" cent");
/*  60 */       }  valeur -= (valeurCent * 100);
/*     */     } 
/*  62 */     if (valeur == 100L) {
/*     */       
/*  64 */       result = String.valueOf(String.valueOf(result)).concat(" cent ");
/*  65 */       valeur -= 100L;
/*     */     } 
/*  67 */     if (valeur == 1000L) {
/*     */       
/*  69 */       result = String.valueOf(String.valueOf(result)).concat(" mille ");
/*  70 */       valeur -= 1000L;
/*     */     } 
/*  72 */     if (valeur == 1000000L) {
/*     */       
/*  74 */       result = String.valueOf(String.valueOf(result)).concat(" un million ");
/*  75 */       valeur -= 1000000L;
/*     */     } 
/*  77 */     if (valeur == 1000000000L) {
/*     */       
/*  79 */       result = String.valueOf(String.valueOf(result)).concat(" un milliard ");
/*  80 */       valeur -= 1000000000L;
/*     */     } 
/*  82 */     switch ((int)valeur)
/*     */     
/*     */     { case 0:
/*  85 */         if (result == "" || result == "-") {
/*  86 */           result = "zero";
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 291 */         return result.trim();case 1: result = String.valueOf(String.valueOf(result)).concat(" un"); return result.trim();case 2: result = String.valueOf(String.valueOf(result)).concat(" deux"); return result.trim();case 3: result = String.valueOf(String.valueOf(result)).concat(" trois"); return result.trim();case 4: result = String.valueOf(String.valueOf(result)).concat(" quatre"); return result.trim();case 5: result = String.valueOf(String.valueOf(result)).concat(" cinq"); return result.trim();case 6: result = String.valueOf(String.valueOf(result)).concat(" six"); return result.trim();case 7: result = String.valueOf(String.valueOf(result)).concat(" sept"); return result.trim();case 8: result = String.valueOf(String.valueOf(result)).concat(" huit"); return result.trim();case 9: result = String.valueOf(String.valueOf(result)).concat(" neuf"); return result.trim();case 10: result = String.valueOf(String.valueOf(result)).concat(" dix"); return result.trim();case 11: result = String.valueOf(String.valueOf(result)).concat(" onze"); return result.trim();case 12: result = String.valueOf(String.valueOf(result)).concat(" douze"); return result.trim();case 13: result = String.valueOf(String.valueOf(result)).concat(" treize"); return result.trim();case 14: result = String.valueOf(String.valueOf(result)).concat(" quatorze"); return result.trim();case 15: result = String.valueOf(String.valueOf(result)).concat(" quinze"); return result.trim();case 16: result = String.valueOf(String.valueOf(result)).concat(" seize"); return result.trim();case 17: result = String.valueOf(String.valueOf(result)).concat(" dix sept"); return result.trim();case 18: result = String.valueOf(String.valueOf(result)).concat(" dix huit"); return result.trim();case 19: result = String.valueOf(String.valueOf(result)).concat(" dix neuf"); return result.trim();case 20: result = String.valueOf(String.valueOf(result)).concat(" vingt"); return result.trim();case 30: result = String.valueOf(String.valueOf(result)).concat(" trente"); return result.trim();case 40: result = String.valueOf(String.valueOf(result)).concat(" quarante"); return result.trim();case 50: result = String.valueOf(String.valueOf(result)).concat(" cinquante"); return result.trim();case 60: result = String.valueOf(String.valueOf(result)).concat(" soixante"); return result.trim();case 70: result = String.valueOf(String.valueOf(result)).concat(" soixante dix"); return result.trim();case 80: result = String.valueOf(String.valueOf(result)).concat(" quatre vingts"); return result.trim();case 81: result = String.valueOf(String.valueOf(result)).concat(" quatre vingts un"); return result.trim();case 90: result = String.valueOf(String.valueOf(result)).concat(" quatre vingts-dix"); return result.trim();case 91: result = String.valueOf(String.valueOf(result)).concat(" quatre vingts onze"); return result.trim(); }  int valeurDizaine = (int)(valeur / 10L) * 10; int valeurUnite = (int)(valeur % 10L); if ((valeur > 16L && valeur < 20L) || (valeur > 70L && valeur < 80L) || (valeur > 90L && valeur < 100L)) { valeurDizaine -= 10; valeurUnite += 10; }  if (valeurDizaine == 0) { result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurUnite)))); } else if (valeurUnite == 0) { result = String.valueOf(String.valueOf(result)).concat(" "); } else if (valeurUnite == 1) { result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurDizaine)).append(" et ").append(convertIntToString(valeurUnite)))); } else { result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(result)))).append(" ").append(convertIntToString(valeurDizaine)).append("-").append(convertIntToString(valeurUnite)))); }  return result.trim();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String convertRealToString(double intToString) {
/* 300 */     double valeurApresVirgule = intToString - (long)intToString;
/* 301 */     long valeurAvantVirgule = (long)(intToString - valeurApresVirgule);
/* 302 */     String result = "";
/* 303 */     double arr = Utilitaire.arrondir(valeurApresVirgule, 2);
/* 304 */     BigDecimal cent = new BigDecimal("100");
/* 305 */     BigDecimal apr = cent.multiply(new BigDecimal(String.valueOf(arr)));
/* 306 */     long apres = apr.longValue();
/* 307 */     if (apres == 0L) {
/* 308 */       result = convertIntToString(valeurAvantVirgule);
/*     */     }
/* 310 */     else if (apres >= 10L) {
/* 311 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(convertIntToString(valeurAvantVirgule))))).append(" , ").append(convertIntToString(apres))));
/*     */     } else {
/* 313 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(convertIntToString(valeurAvantVirgule))))).append(", zero ").append(convertIntToString(apres))));
/* 314 */     }  return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] convertRealToStringSepare(double intToString) {
/* 324 */     double valeurApresVirgule = intToString - (long)intToString;
/* 325 */     long valeurAvantVirgule = (long)(intToString - valeurApresVirgule);
/* 326 */     String[] result = new String[2];
/* 327 */     double arr = Utilitaire.arrondir(valeurApresVirgule, 2);
/* 328 */     BigDecimal cent = new BigDecimal("100");
/* 329 */     BigDecimal apr = cent.multiply(new BigDecimal(String.valueOf(arr)));
/* 330 */     long apres = apr.longValue();
/* 331 */     if (apres == 0L) {
/*     */       
/* 333 */       result[0] = convertIntToString(valeurAvantVirgule);
/* 334 */       result[1] = "";
/*     */     }
/* 336 */     else if (apres >= 10L) {
/*     */       
/* 338 */       result[0] = convertIntToString(valeurAvantVirgule);
/* 339 */       result[1] = convertIntToString(apres);
/*     */     } else {
/*     */       
/* 342 */       result[0] = convertIntToString(valeurAvantVirgule);
/* 343 */       result[1] = "zero ".concat(String.valueOf(String.valueOf(convertIntToString(apres))));
/*     */     } 
/* 345 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String convertRealToStringDevise(double intToString, String devise) {
/* 355 */     double valeurApresVirgule = intToString - (long)intToString;
/* 356 */     long valeurAvantVirgule = (long)(intToString - valeurApresVirgule);
/* 357 */     String result = "";
/* 358 */     double arr = Utilitaire.arrondir(valeurApresVirgule, 2);
/* 359 */     BigDecimal cent = new BigDecimal("100");
/* 360 */     BigDecimal apr = cent.multiply(new BigDecimal(String.valueOf(arr)));
/* 361 */     long apres = apr.longValue();
/*     */     
/* 363 */     if (apres == 0L) {
/* 364 */       result = convertIntToString(valeurAvantVirgule) + "  " + devise + "  ";
/*     */     }
/* 366 */     else if (apres >= 10L) {
/* 367 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(convertIntToString(valeurAvantVirgule))))).append("  " + devise + "  ").append(convertIntToString(apres))));
/*     */     } else {
/* 369 */       result = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(convertIntToString(valeurAvantVirgule))))).append("  " + devise + "  zero ").append(convertIntToString(apres))));
/* 370 */     }  return result;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\ChiffreLettre.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */