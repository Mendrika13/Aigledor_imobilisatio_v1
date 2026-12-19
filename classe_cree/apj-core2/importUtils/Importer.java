/*    */ package importUtils;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import importUtils.fileItemParser.FileItemParser;
/*    */ import importUtils.importable.Importable;
/*    */ import java.sql.Connection;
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
/*    */ public class Importer
/*    */ {
/*    */   public void importFile(Importable importable, FileItem fileItem, String refUser, Connection connection) throws Exception {
/*    */     try {
/* 29 */       FileItemParser parser = new FileItemParser();
/* 30 */       String[] fields = importable.importedFields();
/* 31 */       List<HashMap<String, String>> list = parser.parse(fileItem, fields, importable.withHeader());
/* 32 */       for (int i = 0; i < list.size(); i++) {
/* 33 */         Importable imp = importable.duplicate();
/* 34 */         imp.buildSelf(list.get(i), connection);
/* 35 */         ClassMAPTable cmt = (ClassMAPTable)imp;
/* 36 */         cmt.createObject(refUser, connection);
/*    */       }
/*    */     
/* 39 */     } catch (Exception e) {
/* 40 */       throw e;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\Importer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */