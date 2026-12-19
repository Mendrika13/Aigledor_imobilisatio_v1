/*    */ package configuration;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.util.Properties;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CynthiaConf
/*    */ {
/* 18 */   public static Properties properties = new Properties();
/* 19 */   public static ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
/*    */   
/*    */   public static Properties load() {
/*    */     try {
/* 23 */       if (properties.isEmpty())
/* 24 */         properties.load(classLoader.getResourceAsStream("apj.properties")); 
/* 25 */       return properties;
/* 26 */     } catch (IOException ex) {
/* 27 */       Logger.getLogger(CynthiaConf.class.getName()).log(Level.SEVERE, (String)null, ex);
/*    */       
/* 29 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\configuration\CynthiaConf.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */