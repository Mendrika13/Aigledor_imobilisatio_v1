/*     */ package historique;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.io.Serializable;
/*     */ import java.sql.Connection;
/*     */ import utilisateur.ActionRole;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapUtilisateur
/*     */   extends ClassMAPTable
/*     */   implements Serializable
/*     */ {
/*     */   private String loginuser;
/*     */   private String pwduser;
/*     */   private String idrole;
/*     */   private String nomuser;
/*     */   private String adruser;
/*     */   private String teluser;
/*     */   private int refuser;
/*     */   private int rang;
/*     */   MapRoles role;
/*     */   
/*     */   public void setRole(MapRoles role) {
/*  33 */     this.role = role;
/*     */   }
/*     */   public int getRang() {
/*  36 */     return this.rang;
/*     */   }
/*     */   
/*     */   public void setRang(int rang) {
/*  40 */     this.rang = rang;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur() {
/*  47 */     setNomTable("utilisateur");
/*     */   }
/*     */ 
/*     */   
/*     */   public MapUtilisateur(int refus, String loginus, String pwdus, String nomus, String adrus, String telus, String idrol) throws Exception {
/*  52 */     setRefuser(refus);
/*  53 */     setLoginuser(loginus);
/*  54 */     setPwduser(pwdus);
/*  55 */     setNomuser(nomus);
/*  56 */     setAdruser(adrus);
/*  57 */     setTeluser(telus);
/*  58 */     setIdrole(idrol);
/*  59 */     setNomTable("utilisateur");
/*     */   }
/*     */   
/*     */   public MapUtilisateur(String refus, String loginus, String pwdus, String nomus, String adrus, String telus, String idrol) throws Exception {
/*  63 */     setRefuser(Integer.valueOf(refus).intValue());
/*  64 */     setLoginuser(loginus);
/*  65 */     setPwduser(pwdus);
/*  66 */     setNomuser(nomus);
/*  67 */     setAdruser(adrus);
/*  68 */     setTeluser(telus);
/*  69 */     setIdrole(idrol);
/*  70 */     setNomTable("utilisateur");
/*     */   }
/*     */   
/*     */   public MapUtilisateur(String loginus, String pwdus, String nomus, String adrus, String telus, String idrol) throws Exception {
/*  74 */     setNomTable("utilisateur");
/*  75 */     setRefuser(Utilitaire.getMaxSeq("getsequtilisateur"));
/*  76 */     setLoginuser(loginus);
/*  77 */     setPwduser(pwdus);
/*  78 */     setNomuser(nomus);
/*  79 */     setAdruser(adrus);
/*  80 */     setTeluser(telus);
/*  81 */     setIdrole(idrol);
/*  82 */     setNomTable("utilisateur");
/*     */   }
/*     */   
/*     */   public String getAttributIDName() {
/*  86 */     return "refuser";
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  90 */     return String.valueOf(this.refuser);
/*     */   }
/*     */   
/*     */   public MapUtilisateur(String loginuser, String pwduser) {
/*  94 */     this.loginuser = loginuser;
/*  95 */     this.pwduser = pwduser;
/*  96 */     setNomTable("utilisateur");
/*  97 */     setNombreChamp(7);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapRoles getRole() {
/* 103 */     return this.role;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionRole[] getActionRoles(Connection c) throws Exception {
/* 108 */     String aWhere = " and utilisateur = '" + getTuppleID() + "' or (direction='" + getAdruser() + "' and utilisateur is null )";
/* 109 */     aWhere = aWhere + " or (roleminimum<='" + getRang() + "' and utilisateur is null and direction is null)";
/* 110 */     return (ActionRole[])CGenUtil.rechercher((ClassMAPTable)new ActionRole(), null, null, c, aWhere);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEtat() {
/* 117 */     AnnulationUtilisateurUtil au = new AnnulationUtilisateurUtil();
/* 118 */     if ((au.rechercher(2, getTuppleID())).length > 0)
/*     */     {
/* 120 */       return "activer";
/*     */     }
/* 122 */     return "desactiver";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSuperUser() {
/* 130 */     if (getIdrole().compareToIgnoreCase("dg") == 0 || getIdrole().compareToIgnoreCase("controle") == 0) {
/* 131 */       return true;
/*     */     }
/* 133 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLoginuser() {
/* 140 */     return this.loginuser;
/*     */   }
/*     */   
/*     */   public void setLoginuser(String loginuser) {
/* 144 */     this.loginuser = loginuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPwduser() {
/* 151 */     return this.pwduser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPwduser(String pwduser) throws Exception {
/* 159 */     if (getMode().equals("modif") && (
/* 160 */       pwduser == null || pwduser.compareToIgnoreCase("") == 0)) {
/* 161 */       throw new Exception("Mots de passe invalide");
/*     */     }
/*     */     
/* 164 */     this.pwduser = pwduser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdrole() {
/* 171 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/* 175 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomuser() {
/* 182 */     return this.nomuser;
/*     */   }
/*     */   
/*     */   public void setNomuser(String nomuser) {
/* 186 */     this.nomuser = nomuser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAdruser() {
/* 193 */     return this.adruser;
/*     */   }
/*     */   
/*     */   public void setAdruser(String adruser) {
/* 197 */     this.adruser = adruser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTeluser() {
/* 204 */     return this.teluser;
/*     */   }
/*     */   
/*     */   public void setTeluser(String teluser) {
/* 208 */     this.teluser = teluser;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRefuser() {
/* 215 */     return this.refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(int refuser) {
/* 219 */     this.refuser = refuser;
/*     */   }
/*     */   
/*     */   public void setRefuser(String refuser) {
/* 223 */     this.refuser = Integer.valueOf(refuser).intValue();
/*     */   }
/*     */   public String[] getMotCles() {
/* 226 */     String[] motCles = { "refuser", "loginuser" };
/* 227 */     return motCles;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\MapUtilisateur.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */