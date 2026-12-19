/*    */ package config;
/*    */ import bean.ClassMAPTable;
/*    */ 
/*    */ public class ClasseEtFiche extends ClassMAPTable {
/*    */   String id;
/*    */   String classe;
/*    */   
/*    */   public String getId() {
/*  9 */     return this.id;
/*    */   }
/*    */   String fiche; String libelle;
/*    */   public void setId(String id) {
/* 13 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getClasse() {
/* 17 */     return this.classe;
/*    */   }
/*    */   
/*    */   public void setClasse(String classe) {
/* 21 */     this.classe = classe;
/*    */   }
/*    */   
/*    */   public String getFiche() {
/* 25 */     return this.fiche;
/*    */   }
/*    */   
/*    */   public void setFiche(String fiche) {
/* 29 */     this.fiche = fiche;
/*    */   }
/*    */   
/*    */   public String getLibelle() {
/* 33 */     return this.libelle;
/*    */   }
/*    */   
/*    */   public void setLibelle(String libelle) {
/* 37 */     this.libelle = libelle;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 42 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 47 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\config\ClasseEtFiche.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */