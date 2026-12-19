/*    */ package reporting.mapping;
/*    */ 
/*    */ import bean.ClassMere;
/*    */ 
/*    */ public class MailRappelTemplate
/*    */   extends ClassMere {
/*    */   private String id;
/*    */   private String lienLogo;
/*    */   private String nom;
/*    */   private String titre;
/*    */   
/*    */   public MailRappelTemplate() {
/* 13 */     setNomTable("mailRappelTemplate");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 18 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 23 */     return "id";
/*    */   }
/*    */   
/*    */   public String getId() {
/* 27 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 31 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getLienLogo() {
/* 35 */     return this.lienLogo;
/*    */   }
/*    */   
/*    */   public void setLienLogo(String lienLogo) {
/* 39 */     this.lienLogo = lienLogo;
/*    */   }
/*    */   
/*    */   public String getNom() {
/* 43 */     return this.nom;
/*    */   }
/*    */   
/*    */   public void setNom(String nom) {
/* 47 */     this.nom = nom;
/*    */   }
/*    */   
/*    */   public String getTitre() {
/* 51 */     return this.titre;
/*    */   }
/*    */   
/*    */   public void setTitre(String titre) {
/* 55 */     this.titre = titre;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\MailRappelTemplate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */