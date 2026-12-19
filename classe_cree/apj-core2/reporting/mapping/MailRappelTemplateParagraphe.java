/*    */ package reporting.mapping;
/*    */ 
/*    */ import bean.ClassFille;
/*    */ 
/*    */ public class MailRappelTemplateParagraphe extends ClassFille {
/*    */   private String id;
/*    */   private String idMailRappelTemplate;
/*    */   private String paragraphe;
/*    */   private int ordre;
/*    */   
/*    */   public MailRappelTemplateParagraphe() {
/* 12 */     setNomTable("mailRappelTemplateParagraphe");
/*    */   }
/*    */   
/*    */   public String getId() {
/* 16 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 21 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 26 */     return "id";
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 30 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getIdMailRappelTemplate() {
/* 34 */     return this.idMailRappelTemplate;
/*    */   }
/*    */   
/*    */   public void setIdMailRappelTemplate(String idMailRappelTemplate) {
/* 38 */     this.idMailRappelTemplate = idMailRappelTemplate;
/*    */   }
/*    */   
/*    */   public String getParagraphe() {
/* 42 */     return this.paragraphe;
/*    */   }
/*    */   
/*    */   public void setParagraphe(String paragraphe) {
/* 46 */     this.paragraphe = paragraphe;
/*    */   }
/*    */   
/*    */   public int getOrdre() {
/* 50 */     return this.ordre;
/*    */   }
/*    */   
/*    */   public void setOrdre(int ordre) {
/* 54 */     this.ordre = ordre;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\MailRappelTemplateParagraphe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */