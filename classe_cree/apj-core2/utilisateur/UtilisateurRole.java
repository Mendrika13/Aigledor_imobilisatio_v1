/*     */ package utilisateur;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UtilisateurRole
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private int rang;
/*     */   private int refuser;
/*     */   private String loginuser;
/*     */   private String pwduser;
/*     */   private String direction;
/*     */   private String service;
/*     */   private String codeEtablissement;
/*     */   private String idrole;
/*     */   private String nomuser;
/*     */   private String teluser;
/*     */   private String adruser;
/*     */   
/*     */   public String getDirection() {
/*  26 */     return this.direction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDirection(String direction) {
/*  33 */     this.direction = direction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCodeEtablissement() {
/*  40 */     return this.codeEtablissement;
/*     */   }
/*     */   
/*     */   public void setCodeEtablissement(String codeEtablissement) {
/*  44 */     this.codeEtablissement = codeEtablissement;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getService() {
/*  51 */     return this.service;
/*     */   }
/*     */   
/*     */   public void setService(String service) {
/*  55 */     this.service = service;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRefuser() {
/*  62 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(int refuser) {
/*  66 */     this.refuser = refuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLoginuser() {
/*  73 */     return this.loginuser;
/*     */   }
/*     */   
/*     */   public void setLoginuser(String loginuser) {
/*  77 */     this.loginuser = loginuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPwduser() {
/*  84 */     return this.pwduser;
/*     */   }
/*     */   
/*     */   public void setPwduser(String pwduser) {
/*  88 */     this.pwduser = pwduser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdrole() {
/*  95 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/*  99 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomuser() {
/* 106 */     return this.nomuser;
/*     */   }
/*     */   
/*     */   public void setNomuser(String nomuser) {
/* 110 */     this.nomuser = nomuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTeluser() {
/* 117 */     return this.teluser;
/*     */   }
/*     */   
/*     */   public void setTeluser(String teluser) {
/* 121 */     this.teluser = teluser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAdruser() {
/* 129 */     return this.adruser;
/*     */   }
/*     */   
/*     */   public void setAdruser(String adruser) {
/* 133 */     this.adruser = adruser;
/*     */   }
/*     */   
/*     */   public UtilisateurRole() {
/* 137 */     setNomTable("utilisateurrole");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRang() {
/* 144 */     return this.rang;
/*     */   }
/*     */   
/*     */   public void setRang(int rang) {
/* 148 */     this.rang = rang;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 153 */     return this.refuser + "";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 158 */     return "refuser";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\UtilisateurRole.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */