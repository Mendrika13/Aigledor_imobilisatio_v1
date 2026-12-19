/*    */ package affichage;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DashboardChartData
/*    */ {
/* 12 */   private final List<Item> items = new ArrayList<>();
/*    */   
/*    */   public DashboardChartData addItem(String label, double value, String color) {
/* 15 */     return addItem(label, value, color, null);
/*    */   }
/*    */   
/*    */   public DashboardChartData addItem(String label, double value, String color, String displayValue) {
/* 19 */     if (Double.isNaN(value) || Double.isInfinite(value) || value < 0.0D) {
/* 20 */       throw new IllegalArgumentException("La valeur du graphique doit etre positive et finie");
/*    */     }
/* 22 */     this.items.add(new Item(label, value, color, displayValue));
/* 23 */     return this;
/*    */   }
/*    */   
/*    */   public List<Item> getItems() {
/* 27 */     return Collections.unmodifiableList(this.items);
/*    */   }
/*    */   
/*    */   public static final class Item {
/*    */     private final String label;
/*    */     private final double value;
/*    */     private final String color;
/*    */     private final String displayValue;
/*    */     
/*    */     private Item(String label, double value, String color, String displayValue) {
/* 37 */       this.label = label;
/* 38 */       this.value = value;
/* 39 */       this.color = color;
/* 40 */       this.displayValue = displayValue;
/*    */     }
/*    */     
/* 43 */     public String getLabel() { return this.label; }
/* 44 */     public double getValue() { return this.value; }
/* 45 */     public String getColor() { return this.color; } public String getDisplayValue() {
/* 46 */       return this.displayValue;
/*    */     }
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardChartData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */