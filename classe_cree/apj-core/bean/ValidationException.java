/*    */ package bean;
/*    */ 
/*    */ import java.util.List;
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
/*    */ public class ValidationException
/*    */   extends Exception
/*    */ {
/*    */   private String messageavalider;
/*    */   private boolean response = false;
/*    */   private ClassMAPTable objet;
/*    */   private String acte;
/*    */   private List<ClassMAPTable> liste_object;
/*    */   
/*    */   public ClassMAPTable getObjet() {
/* 24 */     return this.objet;
/*    */   }
/*    */   
/*    */   public void setObjet(ClassMAPTable objet) {
/* 28 */     this.objet = objet;
/*    */   }
/*    */   
/*    */   public String getActe() {
/* 32 */     return this.acte;
/*    */   }
/*    */   
/*    */   public void setActe(String acte) {
/* 36 */     this.acte = acte;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isResponse() {
/* 42 */     return this.response;
/*    */   }
/*    */   
/*    */   public void setResponse(boolean response) {
/* 46 */     this.response = response;
/*    */   }
/*    */   
/*    */   public String getMessageavalider() {
/* 50 */     return this.messageavalider;
/*    */   }
/*    */   
/*    */   public void setMessageavalider(String messageavalider) {
/* 54 */     this.messageavalider = messageavalider;
/*    */   }
/*    */ 
/*    */   
/*    */   public ValidationException(String messageavalider) {
/* 59 */     setMessageavalider(messageavalider);
/*    */   }
/*    */ 
/*    */   
/*    */   public ValidationException(String messageavalider, ClassMAPTable objet, String acte) {
/* 64 */     this.messageavalider = messageavalider;
/* 65 */     this.objet = objet;
/* 66 */     this.acte = acte;
/*    */   }
/*    */   
/*    */   public ValidationException(String messageavalider, String acte) {
/* 70 */     this.messageavalider = messageavalider;
/* 71 */     this.acte = acte;
/*    */   }
/*    */ 
/*    */   
/*    */   public ValidationException(String message, boolean response) {
/* 76 */     setMessageavalider(this.messageavalider);
/* 77 */     setResponse(response);
/*    */   }
/*    */   
/*    */   public List<ClassMAPTable> getListe_object() {
/* 81 */     return this.liste_object;
/*    */   }
/*    */   
/*    */   public void setListe_object(List<ClassMAPTable> liste_object) {
/* 85 */     this.liste_object = liste_object;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ValidationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */