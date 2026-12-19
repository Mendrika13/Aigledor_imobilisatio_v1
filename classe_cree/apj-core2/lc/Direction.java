/*    */ package lc;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class Direction extends ClassMAPTable {
/*    */   public String idDir;
/*    */   public String libelledir;
/*    */   public String descdir;
/*    */   public double idDirecteur;
/*    */   public String abbrevDir;
/*    */   
/*    */   public Direction() {
/* 14 */     setNomTable("direction");
/*    */   }
/*    */ 
/*    */   
/*    */   public Direction(String libelledir, String descdir, double idDirecteur, String abbrevDir) throws Exception {
/* 19 */     this.libelledir = libelledir;
/* 20 */     this.descdir = descdir;
/* 21 */     this.idDirecteur = idDirecteur;
/* 22 */     this.abbrevDir = abbrevDir;
/*    */     
/* 24 */     setNomTable("direction");
/*    */   }
/*    */ 
/*    */   
/*    */   public Direction(String idDir, String libelledir, String descdir, double idDirecteur, String abbrevDir) throws Exception {
/* 29 */     this.idDir = idDir;
/* 30 */     this.libelledir = libelledir;
/* 31 */     this.descdir = descdir;
/* 32 */     this.idDirecteur = idDirecteur;
/* 33 */     this.abbrevDir = abbrevDir;
/* 34 */     setNomTable("direction");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 40 */     return "idDir";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 45 */     return String.valueOf(this.idDir);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAbbrevDir() {
/* 50 */     return this.abbrevDir;
/*    */   }
/*    */   
/*    */   public void setAbbrevDir(String abbrevDir) {
/* 54 */     this.abbrevDir = abbrevDir;
/*    */   }
/*    */   
/*    */   public String getDescdir() {
/* 58 */     return this.descdir;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setDescdir(String descdi) {
/* 63 */     this.descdir = descdi;
/*    */   }
/*    */   
/*    */   public String getIdDir() {
/* 67 */     return this.idDir;
/*    */   }
/*    */   
/*    */   public void setIdDir(String id) {
/* 71 */     this.idDir = id;
/*    */   }
/*    */   
/*    */   public double getIdDirecteur() {
/* 75 */     return this.idDirecteur;
/*    */   }
/*    */   
/*    */   public void setIdDirecteur(double idDirecteur) {
/* 79 */     this.idDirecteur = idDirecteur;
/*    */   }
/*    */   
/*    */   public String getLibelledir() {
/* 83 */     return this.libelledir;
/*    */   }
/*    */   
/*    */   public void setLibelledir(String libelledir) {
/* 87 */     this.libelledir = libelledir;
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 92 */     setNomTable("direction");
/* 93 */     preparePk("DIR", "getSeqDirection");
/* 94 */     setIdDir(makePK(c));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\lc\Direction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */