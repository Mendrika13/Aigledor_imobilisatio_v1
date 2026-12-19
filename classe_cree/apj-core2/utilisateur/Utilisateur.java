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
/*     */ public class Utilisateur
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String refuser;
/*     */   private String loginuser;
/*     */   private String pwduser;
/*     */   private String idrole;
/*     */   private String nomuser;
/*     */   private String teluser;
/*     */   private String adruser;
/*     */   
/*     */   public Utilisateur() {
/*  32 */     setNomTable("utilisateur");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Utilisateur(String loginuser, String pwduser, String idrole, String nomuser, String teluser) {
/*  43 */     setLoginuser(loginuser);
/*  44 */     setPwduser(pwduser);
/*  45 */     setIdrole(idrole);
/*  46 */     setNomuser(nomuser);
/*  47 */     setTeluser(teluser);
/*     */   }
/*     */   public Utilisateur(String loginuser, String pwduser, String idrole, String nomuser, String teluser, String adruser) {
/*  50 */     setLoginuser(loginuser);
/*  51 */     setPwduser(pwduser);
/*  52 */     setIdrole(idrole);
/*  53 */     setNomuser(nomuser);
/*  54 */     setTeluser(teluser);
/*  55 */     setAdruser(adruser);
/*     */   }
/*     */   
/*     */   public String getAdruser() {
/*  59 */     return this.adruser;
/*     */   }
/*     */   
/*     */   public void setAdruser(String adruser) {
/*  63 */     this.adruser = adruser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRefuser() {
/*  70 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(String refuser) {
/*  74 */     this.refuser = refuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLoginuser() {
/*  81 */     return this.loginuser;
/*     */   }
/*     */   
/*     */   public void setLoginuser(String loginuser) {
/*  85 */     this.loginuser = loginuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPwduser() {
/*  92 */     return this.pwduser;
/*     */   }
/*     */   
/*     */   public void setPwduser(String pwduser) {
/*  96 */     this.pwduser = pwduser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdRole() {
/* 103 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/* 107 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomuser() {
/* 114 */     return this.nomuser;
/*     */   }
/*     */   
/*     */   public void setNomuser(String nomuser) {
/* 118 */     this.nomuser = nomuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTeluser() {
/* 125 */     return this.teluser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTeluser(String teluser) {
/* 132 */     this.teluser = teluser;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 137 */     return this.refuser;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 142 */     return "refuser";
/*     */   }
/*     */   public void construirePK(Connection c) throws Exception {
/* 145 */     setNomTable("user_bo");
/* 146 */     preparePk("USER", "getSeqUtilisateur");
/* 147 */     setRefuser(makePK(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getMotCles() {
/* 152 */     return new String[] { "refuser", "loginuser", "nomuser" };
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getValMotCles() {
/* 157 */     return new String[] { "refuser", "loginuser", "nomuser" };
/*     */   }
/*     */ 
/*     */   
/*     */   public String getValColLibelle() {
/* 162 */     return "loginuser";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\Utilisateur.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */