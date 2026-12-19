/*    */ package mg.spat;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Timestamp;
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
/*    */ public class AttacherFichier
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String chemin;
/*    */   private String libelle;
/*    */   private String mere;
/*    */   private Timestamp daty;
/*    */   
/*    */   public String getChemin() {
/* 26 */     return this.chemin;
/*    */   }
/*    */   
/*    */   public void setChemin(String chemin) {
/* 30 */     this.chemin = chemin;
/*    */   }
/*    */   
/*    */   public String getLibelle() {
/* 34 */     return this.libelle;
/*    */   }
/*    */   
/*    */   public void setLibelle(String libelle) {
/* 38 */     this.libelle = libelle;
/*    */   }
/*    */   
/*    */   public String getMere() {
/* 42 */     return this.mere;
/*    */   }
/*    */   
/*    */   public void setMere(String mere) {
/* 46 */     this.mere = mere;
/*    */   }
/*    */   
/*    */   public Timestamp getDaty() {
/* 50 */     return this.daty;
/*    */   }
/*    */   
/*    */   public void setDaty(Timestamp daty) {
/* 54 */     this.daty = daty;
/*    */   }
/*    */   
/*    */   public AttacherFichier() {
/* 58 */     setNomTable("ATTACHER_FICHIER");
/*    */   }
/*    */   public void construirePK(Connection c) throws Exception {
/* 61 */     preparePk("ATT", "GETSEQ_ATTACHER_FICHIER");
/* 62 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getId() {
/* 67 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 71 */     this.id = id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 78 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 83 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\spat\AttacherFichier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */