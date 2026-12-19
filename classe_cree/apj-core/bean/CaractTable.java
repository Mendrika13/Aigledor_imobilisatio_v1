/*    */ package bean;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CaractTable
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String nomTable;
/*    */   private String nomSeq;
/*    */   private String nomProc;
/*    */   private String nomFille;
/*    */   
/*    */   public CaractTable() {}
/*    */   
/*    */   public String getAttributIDName() {
/* 23 */     return "id";
/*    */   }
/*    */   public CaractTable(String i, String nomT, String nomS, String nomProc) {}
/*    */   public String getTuppleID() {
/* 27 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setId(String id) {
/* 32 */     this.id = id;
/*    */   }
/*    */   public String getId() {
/* 35 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setNomTable(String nomTable) {
/* 39 */     this.nomTable = nomTable;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNomTable() {
/* 45 */     return this.nomTable;
/*    */   }
/*    */   
/*    */   public void setNomSeq(String nomSeq) {
/* 49 */     this.nomSeq = nomSeq;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNomSeq() {
/* 56 */     return this.nomSeq;
/*    */   }
/*    */   public void setNomProc(String nomProc) {
/* 59 */     this.nomProc = nomProc;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNomProc() {
/* 66 */     return this.nomProc;
/*    */   }
/*    */   public void setNomFille(String nomFille) {
/* 69 */     this.nomFille = nomFille;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getNomFille() {
/* 76 */     return this.nomFille;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\CaractTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */