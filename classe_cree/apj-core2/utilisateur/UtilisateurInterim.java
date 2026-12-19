/*     */ package utilisateur;
/*     */ 
/*     */ import bean.ClassEtat;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UtilisateurInterim
/*     */   extends ClassEtat
/*     */ {
/*     */   private String id;
/*     */   private String iduser_interim;
/*     */   private String iduser_a_remplacer;
/*     */   private Date daty;
/*     */   private Date date_debut;
/*     */   private Date date_fin;
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  23 */     preparePk("UI", "getSeqUtilisateurInterim");
/*  24 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public UtilisateurInterim() {
/*  28 */     setNomTable("UTILISATEUR_INTERIM");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/*  33 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  37 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getIduser_interim() {
/*  41 */     return this.iduser_interim;
/*     */   }
/*     */   
/*     */   public void setIduser_interim(String iduser_interim) throws Exception {
/*     */     try {
/*  46 */       if (getMode().compareTo("modif") != 0) {
/*  47 */         this.iduser_interim = iduser_interim;
/*     */         return;
/*     */       } 
/*  50 */       if (iduser_interim == null || iduser_interim.compareToIgnoreCase("") == 0) {
/*  51 */         throw new Exception("Le Champs interim est obligatoire");
/*     */       }
/*     */       
/*  54 */       if (getMode().compareTo("modif") == 0 && iduser_interim != null && iduser_interim.contains("/")) {
/*  55 */         String[] g = Utilitaire.split(iduser_interim, "/");
/*  56 */         String t = g[0];
/*  57 */         this.iduser_interim = g[0];
/*     */         
/*     */         return;
/*     */       } 
/*  61 */       this.iduser_interim = iduser_interim;
/*  62 */     } catch (Exception e) {
/*  63 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getIduser_a_remplacer() {
/*  68 */     return this.iduser_a_remplacer;
/*     */   }
/*     */   
/*     */   public void setIduser_a_remplacer(String iduser_a_remplacer) throws Exception {
/*     */     try {
/*  73 */       if (getMode().compareTo("modif") != 0) {
/*  74 */         this.iduser_a_remplacer = iduser_a_remplacer;
/*     */         return;
/*     */       } 
/*  77 */       if (iduser_a_remplacer == null || iduser_a_remplacer.compareToIgnoreCase("") == 0) {
/*  78 */         throw new Exception("Le Champ a remplacer est obligatoire");
/*     */       }
/*  80 */       if (getMode().compareTo("modif") == 0 && iduser_a_remplacer != null && iduser_a_remplacer.contains("/")) {
/*     */         
/*  82 */         String[] g = Utilitaire.split(iduser_a_remplacer, "/");
/*  83 */         String t = g[0];
/*  84 */         this.iduser_a_remplacer = g[0];
/*     */         return;
/*     */       } 
/*  87 */       this.iduser_a_remplacer = iduser_a_remplacer;
/*  88 */     } catch (Exception e) {
/*  89 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/*  94 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) throws Exception {
/*     */     try {
/*  99 */       if (getMode().compareTo("modif") != 0) {
/* 100 */         this.daty = daty;
/*     */         return;
/*     */       } 
/* 103 */       if (daty == null) {
/* 104 */         throw new Exception("Le Champs date est obligatoire");
/*     */       }
/* 106 */       this.daty = daty;
/* 107 */     } catch (Exception e) {
/* 108 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Date getDate_debut() {
/* 113 */     return this.date_debut;
/*     */   }
/*     */   
/*     */   public void setDate_debut(Date date_debut) throws Exception {
/*     */     try {
/* 118 */       if (getMode().compareTo("modif") != 0) {
/* 119 */         this.date_debut = date_debut;
/*     */         return;
/*     */       } 
/* 122 */       if (date_debut == null) {
/* 123 */         throw new Exception("Le Champs date debut est obligatoire");
/*     */       }
/* 125 */       this.date_debut = date_debut;
/* 126 */     } catch (Exception e) {
/* 127 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Date getDate_fin() {
/* 132 */     return this.date_fin;
/*     */   }
/*     */   
/*     */   public void setDate_fin(Date date_fin) {
/* 136 */     this.date_fin = date_fin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 143 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 148 */     return "id";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\UtilisateurInterim.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */