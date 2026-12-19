/*    */ package utilitaire;
/*    */ 
/*    */ import java.sql.Date;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UtilitaireDate
/*    */ {
/*    */   public static int differenceEntreDeuxDate(Date debut, Date fin) {
/* 19 */     long MILLISECONDS_PER_DAY = 86400000L;
/* 20 */     long delta = 0L;
/* 21 */     if (debut.before(fin)) {
/* 22 */       delta = fin.getTime() - debut.getTime();
/*    */     } else {
/* 24 */       delta = debut.getTime() - fin.getTime();
/*    */     } 
/* 26 */     return (int)(delta / 86400000L);
/*    */   }
/*    */   
/*    */   public static Date stringToDate(String format, String daty) {
/* 30 */     Date retour = null;
/*    */     try {
/* 32 */       if (daty == null || daty == "") {
/* 33 */         return null;
/*    */       }
/* 35 */       SimpleDateFormat sdf = new SimpleDateFormat(format);
/* 36 */       Date convertedCurrentDate = sdf.parse(daty);
/* 37 */       retour = new Date(convertedCurrentDate.getTime());
/* 38 */       String date = sdf.format(convertedCurrentDate);
/* 39 */       System.out.println(date);
/* 40 */     } catch (Exception e) {
/* 41 */       e.printStackTrace();
/* 42 */       System.out.println("Error parsing date");
/*    */     } 
/* 44 */     return retour;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilitaireDate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */