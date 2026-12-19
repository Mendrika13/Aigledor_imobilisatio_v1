/*    */ package importUtils.fileItemParser;
/*    */ 
/*    */ import importUtils.inputStreamTranslater.InputStreamTranslater;
/*    */ import importUtils.inputStreamTranslater.imp.XlsTranslater;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ISTtranslaterEnum
/*    */ {
/* 22 */   XLS("xls", (InputStreamTranslater)new XlsTranslater()),
/*    */ 
/*    */ 
/*    */   
/* 26 */   XLSX("xlsx", (InputStreamTranslater)new XlsTranslater());
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final String type;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final InputStreamTranslater parser;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ISTtranslaterEnum(String type, InputStreamTranslater parser) {
/* 42 */     this.type = type;
/* 43 */     this.parser = parser;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InputStreamTranslater parser() {
/* 51 */     return this.parser;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String type() {
/* 59 */     return this.type;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\fileItemParser\ISTtranslaterEnum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */