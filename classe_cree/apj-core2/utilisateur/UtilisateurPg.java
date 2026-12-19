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
/*     */ public class UtilisateurPg
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private int refuser;
/*     */   private String loginuser;
/*     */   private String pwduser;
/*     */   private String idrole;
/*     */   private String nomuser;
/*     */   private String teluser;
/*     */   private String adruser;
/*     */   
/*     */   public UtilisateurPg() {
/*  25 */     setNomTable("utilisateur");
/*     */   }
/*     */   
/*     */   public UtilisateurPg(String loginuser, String pwduser, String idrole, String nomuser, String teluser) {
/*  29 */     setLoginuser(loginuser);
/*  30 */     setPwduser(pwduser);
/*  31 */     setIdrole(idrole);
/*  32 */     setNomuser(nomuser);
/*  33 */     setTeluser(teluser);
/*     */   }
/*     */   
/*     */   public int getRefuser() {
/*  37 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(int refuser) {
/*  41 */     this.refuser = refuser;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLoginuser() {
/*  46 */     return this.loginuser;
/*     */   }
/*     */   
/*     */   public void setLoginuser(String loginuser) {
/*  50 */     this.loginuser = loginuser;
/*     */   }
/*     */   
/*     */   public String getPwduser() {
/*  54 */     return this.pwduser;
/*     */   }
/*     */   
/*     */   public void setPwduser(String pwduser) {
/*  58 */     this.pwduser = pwduser;
/*     */   }
/*     */   public String getIdrole() {
/*  61 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public String getIdRole() {
/*  65 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/*  69 */     this.idrole = idrole;
/*     */   }
/*     */   
/*     */   public String getNomuser() {
/*  73 */     return this.nomuser;
/*     */   }
/*     */   
/*     */   public void setNomuser(String nomuser) {
/*  77 */     this.nomuser = nomuser;
/*     */   }
/*     */   
/*     */   public String getTeluser() {
/*  81 */     return this.teluser;
/*     */   }
/*     */   
/*     */   public void setTeluser(String teluser) {
/*  85 */     this.teluser = teluser;
/*     */   }
/*     */   public String getAdruser() {
/*  88 */     return this.adruser;
/*     */   }
/*     */   
/*     */   public void setAdruser(String adruser) {
/*  92 */     this.adruser = adruser;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  98 */     return String.valueOf(this.refuser);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 103 */     return "refuser";
/*     */   }
/*     */   public String getAttribuLoguser() {
/* 106 */     return "loginuser";
/*     */   }
/*     */   public String getAttribumdp() {
/* 109 */     return "pwduser";
/*     */   }
/*     */   public void construirePK(Connection c) throws Exception {
/* 112 */     setNomTable("utilisateur");
/* 113 */     preparePk("", "getSeqUtilisateur");
/* 114 */     setRefuser(Integer.valueOf(makePK(c)).intValue());
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\UtilisateurPg.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */