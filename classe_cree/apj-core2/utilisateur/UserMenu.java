/*     */ package utilisateur;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UserMenu
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String idrole;
/*     */   private String idmenu;
/*     */   private String codeservice;
/*     */   private String codedir;
/*     */   private int interdit;
/*     */   private String refuser;
/*     */   
/*     */   public UserMenu(String idrole, String idmenu, String codeservice, String codedir, int interdit, String refuser) {
/*  38 */     this.idrole = idrole;
/*  39 */     this.idmenu = idmenu;
/*  40 */     this.codeservice = codeservice;
/*  41 */     this.codedir = codedir;
/*  42 */     this.interdit = interdit;
/*  43 */     this.refuser = refuser;
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  47 */     setNomTable("usermenu");
/*  48 */     preparePk("MEN", "getSeqUserMenu");
/*  49 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UserMenu() {
/*  55 */     setNomTable("usermenu");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/*  62 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  66 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdrole() {
/*  73 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/*  77 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdmenu() {
/*  84 */     return this.idmenu;
/*     */   }
/*     */   
/*     */   public void setIdmenu(String idmenu) {
/*  88 */     this.idmenu = idmenu;
/*     */   }
/*     */   
/*     */   public String getCodeservice() {
/*  92 */     return this.codeservice;
/*     */   }
/*     */   
/*     */   public void setCodeservice(String codeservice) {
/*  96 */     this.codeservice = codeservice;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCodedir() {
/* 103 */     return this.codedir;
/*     */   }
/*     */   
/*     */   public void setCodedir(String codedir) {
/* 107 */     this.codedir = codedir;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRefuser() {
/* 114 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(String refuser) {
/* 118 */     this.refuser = refuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInterdit() {
/* 127 */     return this.interdit;
/*     */   }
/*     */   
/*     */   public void setInterdit(int interdit) {
/* 131 */     this.interdit = interdit;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 136 */     return getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 141 */     return "id";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\UserMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */