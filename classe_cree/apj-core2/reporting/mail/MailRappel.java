/*     */ package reporting.mail;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.util.Map;
/*     */ import reporting.mapping.MailRappelTemplate;
/*     */ import reporting.mapping.MailRappelTemplateParagraphe;
/*     */ import reporting.utilitaire.UtilitaireCR;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ public class MailRappel
/*     */ {
/*     */   private String lienLogo;
/*     */   private String nom;
/*     */   private String titre;
/*     */   private String template;
/*     */   private String[] paragraphe;
/*     */   private String[] contacts;
/*     */   private Map<String, Object> data;
/*     */   
/*     */   public String getLienLogo() {
/*  23 */     return this.lienLogo;
/*     */   }
/*     */   
/*     */   public void setLienLogo(String lienLogo) {
/*  27 */     this.lienLogo = lienLogo;
/*     */   }
/*     */   
/*     */   public String getNom() {
/*  31 */     return this.nom;
/*     */   }
/*     */   
/*     */   public void setNom(String nom) {
/*  35 */     this.nom = nom;
/*     */   }
/*     */   
/*     */   public String getTitre() {
/*  39 */     return this.titre;
/*     */   }
/*     */   
/*     */   public void setTitre(String titre) {
/*  43 */     this.titre = titre;
/*     */   }
/*     */   
/*     */   public String[] getParagraphe() {
/*  47 */     return this.paragraphe;
/*     */   }
/*     */   
/*     */   public void setParagraphe(String[] paragraphe) {
/*  51 */     this.paragraphe = paragraphe;
/*     */   }
/*     */   
/*     */   public String[] getContacts() {
/*  55 */     return this.contacts;
/*     */   }
/*     */   
/*     */   public void setContacts(String[] contacts) {
/*  59 */     this.contacts = contacts;
/*     */   }
/*     */   
/*     */   public String getTemplate() {
/*  63 */     return this.template;
/*     */   }
/*     */   
/*     */   public void setTemplate(String template) {
/*  67 */     this.template = template;
/*     */   }
/*     */   
/*     */   public Map<String, Object> getData() {
/*  71 */     return this.data;
/*     */   }
/*     */   
/*     */   public void setData(Map<String, Object> data) {
/*  75 */     this.data = data;
/*     */   }
/*     */   
/*     */   public void loadTemplate() throws Exception {
/*  79 */     loadTemplate(getTemplate(), null);
/*     */   }
/*     */   
/*     */   public void loadTemplate(String template) throws Exception {
/*  83 */     loadTemplate(template, null);
/*     */   }
/*     */   
/*     */   public void loadTemplate(String template, Connection c) throws Exception {
/*  87 */     setTemplate(template);
/*  88 */     loadTemplate(c);
/*     */   }
/*     */   
/*     */   public void loadTemplate(Connection c) throws Exception {
/*  92 */     if (getTemplate() != null && !getTemplate().equals("")) {
/*  93 */       if (c == null) {
/*  94 */         c = (new UtilDB()).GetConn();
/*     */       }
/*  96 */       String aWhere = " and id = '" + getTemplate() + "'";
/*  97 */       MailRappelTemplate[] mailRappelTemplates = (MailRappelTemplate[])CGenUtil.rechercher((ClassMAPTable)new MailRappelTemplate(), null, null, c, aWhere);
/*  98 */       if (mailRappelTemplates.length == 0) {
/*  99 */         throw new Exception("Template introuvable");
/*     */       }
/* 101 */       setLienLogo(mailRappelTemplates[0].getLienLogo());
/* 102 */       setNom(mailRappelTemplates[0].getNom());
/* 103 */       setTitre(mailRappelTemplates[0].getTitre());
/*     */       
/* 105 */       String apresWhere = " and idMailRappelTemplate = '" + mailRappelTemplates[0].getId() + "' order by ordre";
/* 106 */       MailRappelTemplateParagraphe[] mailRappelTemplateParagraphes = (MailRappelTemplateParagraphe[])CGenUtil.rechercher((ClassMAPTable)new MailRappelTemplateParagraphe(), null, null, c, apresWhere);
/* 107 */       String[] paragraphes = new String[mailRappelTemplateParagraphes.length];
/* 108 */       for (int i = 0; i < mailRappelTemplateParagraphes.length; i++) {
/* 109 */         paragraphes[i] = mailRappelTemplateParagraphes[i].getParagraphe();
/*     */       }
/* 111 */       setParagraphe(paragraphes);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String genererMailRappelTemplateHtml() {
/* 116 */     String mail = "";
/* 117 */     mail = mail + UtilitaireCR.pageRappelEntete();
/* 118 */     mail = mail + UtilitaireCR.pageRappelLogoTitre(getLienLogo(), getNom(), getTitre());
/* 119 */     mail = mail + UtilitaireCR.pageRappelCorpsMessage(getParagraphe(), getContacts());
/* 120 */     mail = mail + UtilitaireCR.pageRappelFooter();
/* 121 */     return mail;
/*     */   }
/*     */   
/*     */   public String genererMailRappel() {
/* 125 */     String mail = genererMailRappelTemplateHtml();
/* 126 */     if (getData() != null) {
/* 127 */       mail = UtilitaireCR.bindDynamicData(mail, getData());
/*     */     }
/* 129 */     return mail;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\MailRappel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */