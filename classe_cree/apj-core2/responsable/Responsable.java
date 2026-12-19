/*    */ package responsable;
/*    */ 
/*    */ import bean.ClassMAPTable;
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
/*    */ public class Responsable
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String nom;
/*    */   
/*    */   public String getId() {
/* 22 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 26 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getNom() {
/* 30 */     return this.nom;
/*    */   }
/*    */   
/*    */   public void setNom(String nom) {
/* 34 */     this.nom = nom;
/*    */   }
/*    */   
/*    */   public Responsable() {
/* 38 */     setNomTable("RESPONSABLE");
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 43 */     setNomTable("RESPONSABLE");
/* 44 */     preparePk("RESP", "getseqresponsable");
/* 45 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 50 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 55 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\responsable\Responsable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */