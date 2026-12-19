/*    */ package bean;
/*    */ 
/*    */ import java.sql.Connection;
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
/*    */ public class UploadCv
/*    */   extends UploadPj
/*    */ {
/*    */   public UploadCv() {
/* 19 */     setNomTable("CV_SCAN_UPLOAD");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 25 */     preparePk("CVSCAN", "getsequploadscancv");
/* 26 */     setId(makePK(c));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\UploadCv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */