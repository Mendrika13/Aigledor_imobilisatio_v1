/*    */ package bean;
/*    */ 
/*    */ import files.Log;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ErreurDAO
/*    */   extends Exception
/*    */ {
/*    */   public ErreurDAO(String msgErreur) {
/* 28 */     super(msgErreur);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ErreurDAO(Connection c, String msgErreur) {
/* 38 */     super(msgErreur);
/*    */     
/*    */     try {
/* 41 */       c.rollback();
/*    */     }
/* 43 */     catch (Exception e) {
/*    */       
/* 45 */       Log.log("Erreur annulation dans ErrerDAO.java ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ErreurDAO.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */