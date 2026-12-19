/*    */ package historique;
/*    */ 
/*    */ import bean.ClassMAPTable;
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
/*    */ public class Objet
/*    */   extends ClassMAPTable
/*    */ {
/*    */   public String objet;
/*    */   public String desce;
/*    */   
/*    */   public Objet(String objete, String desc) {
/* 21 */     if (objete.compareTo("") == 0 || objete == null) {
/* 22 */       setObjet("-");
/*    */     } else {
/* 24 */       setObjet(objete);
/*    */     } 
/*    */     
/* 27 */     if (desc.compareTo("") == 0 || desc == null) {
/* 28 */       setDesc("-");
/*    */     } else {
/* 30 */       setDesc(desc);
/*    */     } 
/*    */   }
/*    */   public String getAttributIDName() {
/* 34 */     return "objet";
/*    */   }
/*    */   public String getTuppleID() {
/* 37 */     return this.objet;
/*    */   }
/*    */   public void setObjet(String objet) {
/* 40 */     this.objet = objet;
/*    */   }
/*    */   public String getObjet() {
/* 43 */     return this.objet;
/*    */   }
/*    */   public void setDesc(String desc) {
/* 46 */     if (desc.compareTo("") == 0 || desc == null) {
/* 47 */       this.desce = "-";
/*    */     } else {
/* 49 */       this.desce = desc;
/*    */     } 
/*    */   } public String getDesc() {
/* 52 */     return this.desce;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\Objet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */