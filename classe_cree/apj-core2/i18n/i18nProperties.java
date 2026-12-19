/*    */ package i18n;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import java.util.ResourceBundle;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class i18nProperties
/*    */ {
/*    */   private Locale locale;
/*    */   private ResourceBundle resourceBundle;
/*    */   
/*    */   public Locale getLocale() {
/* 18 */     return this.locale;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setLocale(String local) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceBundle getResourceBundle() {
/* 34 */     return this.resourceBundle;
/*    */   }
/*    */   public void setResourceBundle(String resourceBundle) {
/* 37 */     ResourceBundle rB = ResourceBundle.getBundle(resourceBundle, getLocale());
/* 38 */     this.resourceBundle = rB;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\i18n\i18nProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */