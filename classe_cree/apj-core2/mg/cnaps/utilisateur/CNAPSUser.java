/*     */ package mg.cnaps.utilisateur;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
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
/*     */ public class CNAPSUser
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String code_dr;
/*     */   private String user_init;
/*     */   private String agent_mo;
/*     */   private String agent_disponible;
/*     */   private String username;
/*     */   private String code_service;
/*     */   private String id_utilisateur;
/*     */   
/*     */   public CNAPSUser(String code_dr, String user_init, String agent_mo, String agent_disponible, String username, String code_service, String id_utilisateur) {
/*  28 */     this.code_dr = code_dr;
/*  29 */     this.user_init = user_init;
/*  30 */     this.agent_mo = agent_mo;
/*  31 */     this.agent_disponible = agent_disponible;
/*  32 */     this.username = username;
/*  33 */     this.code_service = code_service;
/*  34 */     this.id_utilisateur = id_utilisateur;
/*  35 */     setNomTable("cnaps_user");
/*     */   }
/*     */   
/*     */   public CNAPSUser(String id1, String code_dr, String user_init, String agent_mo, String agent_disponible, String username, String code_service, String id_utilisateur) {
/*  39 */     setNomTable("cnaps_user");
/*  40 */     setId(id1);
/*  41 */     this.code_dr = code_dr;
/*  42 */     this.user_init = user_init;
/*  43 */     this.agent_mo = agent_mo;
/*  44 */     this.agent_disponible = agent_disponible;
/*  45 */     this.username = username;
/*  46 */     this.code_service = code_service;
/*  47 */     this.id_utilisateur = id_utilisateur;
/*     */   }
/*     */   
/*     */   public CNAPSUser() {
/*  51 */     setNomTable("cnaps_user");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  56 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  61 */     return "id";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  67 */     preparePk("CNP", "getSeqcnapsuser");
/*  68 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/*  73 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  77 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getCode_dr() {
/*  81 */     return Utilitaire.champNull(this.code_dr);
/*     */   }
/*     */   
/*     */   public void setCode_dr(String code_dr) {
/*  85 */     this.code_dr = code_dr;
/*     */   }
/*     */   
/*     */   public String getUser_init() {
/*  89 */     return Utilitaire.champNull(this.user_init);
/*     */   }
/*     */   
/*     */   public void setUser_init(String user_init) {
/*  93 */     this.user_init = user_init;
/*     */   }
/*     */   
/*     */   public String getAgent_mo() {
/*  97 */     return Utilitaire.champNull(this.agent_mo);
/*     */   }
/*     */   
/*     */   public void setAgent_mo(String agent_mo) {
/* 101 */     this.agent_mo = agent_mo;
/*     */   }
/*     */   
/*     */   public String getAgent_disponible() {
/* 105 */     return Utilitaire.champNull(this.agent_disponible);
/*     */   }
/*     */   
/*     */   public void setAgent_disponible(String agent_disponible) {
/* 109 */     this.agent_disponible = agent_disponible;
/*     */   }
/*     */   
/*     */   public String getUsername() {
/* 113 */     return Utilitaire.champNull(this.username);
/*     */   }
/*     */   
/*     */   public void setUsername(String username) {
/* 117 */     this.username = username;
/*     */   }
/*     */   
/*     */   public String getCode_service() {
/* 121 */     return Utilitaire.champNull(this.code_service);
/*     */   }
/*     */   
/*     */   public void setCode_service(String code_service) {
/* 125 */     this.code_service = code_service;
/*     */   }
/*     */   
/*     */   public String getId_utilisateur() {
/* 129 */     return Utilitaire.champNull(this.id_utilisateur);
/*     */   }
/*     */   
/*     */   public void setId_utilisateur(String id_utilisateur) {
/* 133 */     this.id_utilisateur = id_utilisateur;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnap\\utilisateur\CNAPSUser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */