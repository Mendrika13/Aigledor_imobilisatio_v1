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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Restriction
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String idrole;
/*     */   private String idaction;
/*     */   private String tablename;
/*     */   private String autorisation;
/*     */   private String description;
/*     */   private String iddirection;
/*     */   
/*     */   public Restriction(String idrole, String idaction, String tablename, String autorisation, String description, String iddirection) {
/*  41 */     setIdrole(idrole);
/*  42 */     setIdaction(idaction);
/*  43 */     setTablename(tablename);
/*  44 */     setAutorisation("false");
/*  45 */     setDescription(description);
/*  46 */     setIddirection(iddirection);
/*  47 */     setNomTable("restriction");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIddirection() {
/*  54 */     return this.iddirection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIddirection(String iddirection) {
/*  61 */     this.iddirection = iddirection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Restriction(String idrole, String idpermission, String nt) {
/*  70 */     setNomTable("restriction");
/*  71 */     setIdrole(idrole);
/*  72 */     setIdaction(idpermission);
/*  73 */     setTablename(nt);
/*  74 */     setAutorisation("false");
/*  75 */     setDescription("");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Restriction(String idrole, String action, String nt, String direction) {
/*  85 */     setNomTable("restriction");
/*  86 */     setIdrole(idrole);
/*  87 */     setIdaction(action);
/*  88 */     setTablename(nt);
/*  89 */     setAutorisation("non");
/*  90 */     setIddirection(direction);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Restriction() {
/*  96 */     setNomTable("restriction");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 101 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 106 */     return "id";
/*     */   }
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 111 */     setNomTable("restriction");
/* 112 */     preparePk("RES", "getSeqRestriction");
/* 113 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getId() {
/* 117 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/* 121 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdrole() {
/* 128 */     return this.idrole;
/*     */   }
/*     */   
/*     */   public void setIdrole(String idrole) {
/* 132 */     this.idrole = idrole;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdaction() {
/* 139 */     return this.idaction;
/*     */   }
/*     */   
/*     */   public void setIdaction(String idaction) {
/* 143 */     this.idaction = idaction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTablename() {
/* 150 */     return this.tablename;
/*     */   }
/*     */   
/*     */   public void setTablename(String idelement) {
/* 154 */     this.tablename = idelement;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAutorisation() {
/* 161 */     return this.autorisation;
/*     */   }
/*     */   
/*     */   public void setAutorisation(String autorisation) {
/* 165 */     this.autorisation = autorisation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescription() {
/* 172 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String description) {
/* 176 */     this.description = description;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\Restriction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */