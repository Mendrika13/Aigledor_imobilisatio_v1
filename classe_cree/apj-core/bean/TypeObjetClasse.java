/*    */ package bean;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TypeObjetClasse
/*    */   extends ClassMAPTable
/*    */ {
/*    */   public String val;
/*    */   public String desce;
/*    */   public String id;
/*    */   public String idParent;
/*    */   
/*    */   public TypeObjetClasse(String nomTable, String nomProcedure, String suff, String vale, String desc, String idParent) {
/* 15 */     setNomTable(nomTable);
/* 16 */     setNomProcedureSequence(nomProcedure);
/* 17 */     setIdParent(idParent);
/* 18 */     setIndicePk(suff);
/* 19 */     this.id = makePK();
/* 20 */     this.val = vale;
/* 21 */     setDesce(desc);
/*    */   }
/*    */   public TypeObjetClasse(String nomTable, String ide, String vale, String desc, String idParent) {
/* 24 */     setNomTable(nomTable);
/* 25 */     setId(ide);
/* 26 */     setVal(vale);
/* 27 */     setDesce(desc);
/* 28 */     setIdParent(idParent);
/*    */   }
/*    */   
/*    */   public TypeObjetClasse(String ide, String vale, String desc, String idParent) {
/* 32 */     this.id = ide;
/* 33 */     this.val = vale;
/* 34 */     setDesce(desc);
/* 35 */     setIdParent(idParent);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeObjetClasse() {}
/*    */ 
/*    */   
/*    */   public String getIdParent() {
/* 44 */     return this.idParent;
/*    */   }
/*    */   public void setIdParent(String idParent) {
/* 47 */     this.idParent = idParent;
/*    */   }
/*    */   public String getAttributIDName() {
/* 50 */     return "id";
/*    */   }
/*    */   public String getTuppleID() {
/* 53 */     return this.id;
/*    */   }
/*    */   public void setVal(String val) {
/* 56 */     this.val = val;
/*    */   }
/*    */   public String getVal() {
/* 59 */     return this.val;
/*    */   }
/*    */   public void setDesce(String desc) {
/* 62 */     if (desc == null || desc.compareTo("") == 0) {
/* 63 */       this.desce = "-";
/*    */     } else {
/* 65 */       this.desce = desc;
/*    */     } 
/*    */   }
/*    */   public String getDesce() {
/* 69 */     return this.desce;
/*    */   }
/*    */   public void setId(String id) {
/* 72 */     this.id = id;
/*    */   }
/*    */   public String getId() {
/* 75 */     return this.id;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjetClasse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */