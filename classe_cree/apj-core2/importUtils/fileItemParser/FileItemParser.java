/*    */ package importUtils.fileItemParser;
/*    */ 
/*    */ import importUtils.inputStreamTranslater.InputStreamTranslater;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import org.apache.commons.fileupload.FileItem;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FileItemParser
/*    */ {
/* 30 */   private static final HashMap<String, InputStreamTranslater> CONTEXT = new HashMap<>(); static {
/* 31 */     ISTtranslaterEnum[] map = ISTtranslaterEnum.values();
/* 32 */     for (ISTtranslaterEnum state : map) CONTEXT.put(state.type(), state.parser());
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HashMap<String, String>> parse(FileItem fileItem, String[] fields, boolean bool) throws Exception {
/*    */     try {
/* 45 */       String fileName = fileItem.getName();
/* 46 */       System.out.println("filename " + fileName);
/* 47 */       String extension = fileName.split("\\.")[(fileName.split("\\.")).length - 1];
/* 48 */       System.out.println("extension " + extension);
/* 49 */       InputStreamTranslater translater = CONTEXT.get(extension);
/* 50 */       return translater.translate(fileItem.getInputStream(), fields, bool);
/*    */     }
/* 52 */     catch (Exception e) {
/* 53 */       throw e;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\fileItemParser\FileItemParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */