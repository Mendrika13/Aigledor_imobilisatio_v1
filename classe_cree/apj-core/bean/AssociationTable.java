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
/*    */ public class AssociationTable
/*    */   extends ClassMAPTable
/*    */ {
/*    */   public String id;
/*    */   public String t1;
/*    */   public String t2;
/*    */   private String tUnion;
/*    */   public String vueSituation2;
/*    */   public String vueSituation1;
/*    */   
/*    */   public AssociationTable() {}
/*    */   
/*    */   public AssociationTable(String id, String t1, String t2, String tUnion, String v1, String v2) {
/* 24 */     setNomTable("AssociationTable");
/* 25 */     setId(id);
/* 26 */     setT1(t1);
/* 27 */     setT2(t2);
/* 28 */     setVueSituation1(v1);
/* 29 */     setVueSituation2(v2);
/* 30 */     setTUnion(tUnion);
/*    */   }
/*    */   public String getAttributIDName() {
/* 33 */     return "id";
/*    */   }
/*    */   public String getTuppleID() {
/* 36 */     return getId();
/*    */   }
/*    */   public String getId() {
/* 39 */     return this.id;
/*    */   }
/*    */   public String getT1() {
/* 42 */     return this.t1;
/*    */   }
/*    */   public String getT2() {
/* 45 */     return this.t2;
/*    */   }
/*    */   public String getVueSituation1() {
/* 48 */     return this.vueSituation1;
/*    */   }
/*    */   public String getVueSituation2() {
/* 51 */     return this.vueSituation2;
/*    */   }
/*    */   public void setId(String id) {
/* 54 */     this.id = id;
/*    */   }
/*    */   public void setT1(String t1) {
/* 57 */     this.t1 = t1;
/*    */   }
/*    */   public void setT2(String t2) {
/* 60 */     this.t2 = t2;
/*    */   }
/*    */   public void setVueSituation1(String vueSituation1) {
/* 63 */     this.vueSituation1 = vueSituation1;
/*    */   }
/*    */   public void setVueSituation2(String vueSituation2) {
/* 66 */     this.vueSituation2 = vueSituation2;
/*    */   }
/*    */   public void setTUnion(String tUnion) {
/* 69 */     this.tUnion = tUnion;
/*    */   }
/*    */   public String getTUnion() {
/* 72 */     return this.tUnion;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\AssociationTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */