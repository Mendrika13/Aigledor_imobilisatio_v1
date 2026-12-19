/*    */ package affichage;
/*    */ 
/*    */ import java.text.NumberFormat;
/*    */ import java.text.ParseException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Locale;
/*    */ import utilitaire.Utilitaire;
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
/*    */ public class ObjectChart
/*    */ {
/*    */   String x;
/*    */   double y;
/*    */   String key;
/*    */   
/*    */   public ObjectChart(String x, String y, String key) throws ParseException {
/* 26 */     setX(x);
/* 27 */     setY(y);
/* 28 */     setKey(key);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getDataToString() {
/* 33 */     return String.format("%s;%s;%s;", new Object[] { Utilitaire.champNull(this.x), Double.valueOf(this.y), Utilitaire.champNull(this.key) });
/*    */   }
/*    */   
/*    */   public ObjectChart(String x, String y) throws ParseException {
/* 37 */     setX(x);
/* 38 */     setY(y);
/*    */   }
/*    */   
/*    */   public ObjectChart(String x, double[] liste) {
/* 42 */     setX(x);
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectChart() {}
/*    */   
/*    */   public String getX() {
/* 49 */     return this.x;
/*    */   }
/*    */   
/*    */   public void setY(String y) throws ParseException {
/* 53 */     if (y != null) {
/*    */       
/* 55 */       NumberFormat nf = NumberFormat.getInstance(Locale.FRENCH);
/* 56 */       this.y = nf.parse(y).doubleValue();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void setY(double Y) {
/* 62 */     this.y = this.y;
/*    */   }
/*    */   
/*    */   public double getY() {
/* 66 */     return this.y;
/*    */   }
/*    */   
/*    */   public void setX(String x) {
/* 70 */     this.x = x;
/*    */   }
/*    */   
/*    */   public static List<ObjectChart> getListe(String[][] data, int x, int y) throws ParseException {
/* 74 */     int taille = 0;
/* 75 */     if (data != null) {
/* 76 */       taille = data.length;
/*    */     }
/* 78 */     List<ObjectChart> liste = new ArrayList<>(taille);
/* 79 */     for (int i = 0; i < taille; i++) {
/* 80 */       liste.add(new ObjectChart(data[i][x], data[i][y]));
/*    */     }
/* 82 */     return liste;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getKey() {
/* 87 */     return this.key;
/*    */   }
/*    */   
/*    */   public void setKey(String key) {
/* 91 */     this.key = key;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ObjectChart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */