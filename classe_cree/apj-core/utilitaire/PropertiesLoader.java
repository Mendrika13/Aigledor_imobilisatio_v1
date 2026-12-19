/*    */ package utilitaire;
/*    */ 
/*    */ import java.util.Properties;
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
/*    */ public class PropertiesLoader
/*    */ {
/*    */   private static PropertiesLoader propertiesLoader;
/*    */   private Properties properties;
/*    */   
/*    */   private PropertiesLoader() {
/*    */     try {
/* 21 */       this.properties = new Properties();
/* 22 */       this.properties.load(Thread.currentThread().getContextClassLoader().getResourceAsStream("apj.properties"));
/* 23 */     } catch (Exception e) {
/* 24 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */   
/*    */   public static PropertiesLoader getInstance() {
/* 29 */     if (propertiesLoader == null) {
/* 30 */       propertiesLoader = new PropertiesLoader();
/*    */     }
/* 32 */     return propertiesLoader;
/*    */   }
/*    */   
/*    */   public Properties getProperties() {
/* 36 */     return this.properties;
/*    */   }
/*    */   
/*    */   public void setProperties(Properties properties) {
/* 40 */     this.properties = properties;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\PropertiesLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */