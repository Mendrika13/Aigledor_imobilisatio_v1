/*    */ package bean;
/*    */ 
/*    */ public class RoleValidation
/*    */   extends ClassMAPTable {
/*    */   private String id;
/*    */   private String role;
/*    */   private String personne;
/*    */   private String mapping;
/*    */   private String refObject;
/*    */   private int niveau;
/*    */   private int valeurEtat;
/*    */   
/*    */   public String getId() {
/* 14 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 18 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getRole() {
/* 22 */     return this.role;
/*    */   }
/*    */   
/*    */   public void setRole(String role) {
/* 26 */     this.role = role;
/*    */   }
/*    */   
/*    */   public String getPersonne() {
/* 30 */     return this.personne;
/*    */   }
/*    */   
/*    */   public void setPersonne(String personne) {
/* 34 */     this.personne = personne;
/*    */   }
/*    */   
/*    */   public String getMapping() {
/* 38 */     return this.mapping;
/*    */   }
/*    */   
/*    */   public void setMapping(String mapping) {
/* 42 */     this.mapping = mapping;
/*    */   }
/*    */   
/*    */   public String getRefObject() {
/* 46 */     return this.refObject;
/*    */   }
/*    */   
/*    */   public void setRefObject(String refObject) {
/* 50 */     this.refObject = refObject;
/*    */   }
/*    */   
/*    */   public int getNiveau() {
/* 54 */     return this.niveau;
/*    */   }
/*    */   
/*    */   public void setNiveau(int niveau) {
/* 58 */     this.niveau = niveau;
/*    */   }
/*    */   
/*    */   public int getValeurEtat() {
/* 62 */     return this.valeurEtat;
/*    */   }
/*    */   
/*    */   public void setValeurEtat(int valeurEtat) {
/* 66 */     this.valeurEtat = valeurEtat;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 71 */     return getId();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 76 */     return "id";
/*    */   }
/*    */   
/*    */   public RoleValidation() {
/* 80 */     setNomTable("VALIDATION_ROLE");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\RoleValidation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */