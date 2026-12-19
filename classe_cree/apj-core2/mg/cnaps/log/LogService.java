/*     */ package mg.cnaps.log;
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
/*     */ public class LogService
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String libelle;
/*     */   private String code_dr;
/*     */   private String dr_rattache;
/*     */   private String code_service;
/*     */   
/*     */   public void setCode_service(String code_service) {
/*  22 */     this.code_service = code_service;
/*     */   }
/*     */   
/*     */   public String getCode_service() {
/*  26 */     return this.code_service;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  31 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  36 */     return "id";
/*     */   }
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  41 */     preparePk("SERV", "GETSEQLOGSERVICE");
/*  42 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LogService() {
/*  48 */     setNomTable("log_service");
/*     */   }
/*     */ 
/*     */   
/*     */   public LogService(String libelle, String code_dr, String dr_rattache) throws Exception {
/*  53 */     setNomTable("log_service");
/*  54 */     setLibelle(libelle);
/*  55 */     setCode_dr(code_dr);
/*  56 */     setDr_rattache(dr_rattache);
/*     */   }
/*     */   
/*     */   public LogService(String id, String libelle, String code_dr, String dr_rattache) throws Exception {
/*  60 */     setNomTable("log_service");
/*  61 */     setId(id);
/*  62 */     setLibelle(libelle);
/*  63 */     setCode_dr(code_dr);
/*  64 */     setDr_rattache(dr_rattache);
/*     */   }
/*     */   
/*     */   public LogService(String id, String libelle, String code_dr, String dr_rattache, String code_service) throws Exception {
/*  68 */     setNomTable("log_service");
/*  69 */     setId(id);
/*  70 */     setLibelle(libelle);
/*  71 */     setCode_dr(code_dr);
/*  72 */     setDr_rattache(dr_rattache);
/*  73 */     setCode_service(code_service);
/*     */   }
/*     */   
/*     */   public String getId() {
/*  77 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  81 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getLibelle() {
/*  85 */     return Utilitaire.champNull(this.libelle);
/*     */   }
/*     */   
/*     */   public void setLibelle(String libelle) {
/*  89 */     this.libelle = libelle;
/*     */   }
/*     */   
/*     */   public String getCode_dr() {
/*  93 */     return Utilitaire.champNull(this.code_dr);
/*     */   }
/*     */   
/*     */   public void setCode_dr(String code_dr) throws Exception {
/*  97 */     if (getMode().compareTo("modif") != 0) {
/*     */       
/*  99 */       this.code_dr = code_dr;
/*     */       return;
/*     */     } 
/* 102 */     if (code_dr == "") throw new Exception("Champ Code Direction Regionale manquant"); 
/* 103 */     this.code_dr = code_dr;
/*     */   }
/*     */   
/*     */   public String getDr_rattache() {
/* 107 */     return Utilitaire.champNull(this.dr_rattache);
/*     */   }
/*     */   
/*     */   public void setDr_rattache(String dr_rattache) {
/* 111 */     this.dr_rattache = dr_rattache;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getValColLibelle() {
/* 116 */     return this.libelle;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\log\LogService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */