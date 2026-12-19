/*     */ package mg.cnaps.configuration;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class Configuration extends ClassMAPTable {
/*     */   String id;
/*     */   String valmin;
/*     */   String valmax;
/*     */   String desce;
/*     */   String remarque;
/*     */   Date daty;
/*     */   String typeconfig;
/*     */   String compte_credit;
/*     */   
/*     */   public String getCompte_credit() {
/*  19 */     return this.compte_credit;
/*     */   }
/*     */   
/*     */   public void setCompte_credit(String compte_credit) {
/*  23 */     this.compte_credit = compte_credit;
/*     */   }
/*     */   
/*     */   public Configuration() {
/*  27 */     setNomTable("configuration");
/*     */   }
/*     */   
/*     */   public Configuration(String valmin, String valmax, String desce, String remarque, Date daty, String typeconfig) throws Exception {
/*  31 */     setNomTable("configuration");
/*  32 */     setValmin(valmin);
/*  33 */     setValmax(valmax);
/*  34 */     setDesce(desce);
/*  35 */     setRemarque(remarque);
/*  36 */     setDaty(daty);
/*  37 */     setTypeconfig(typeconfig);
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  41 */     preparePk("CONF", "getSeqConfiguration");
/*  42 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  46 */     return getId();
/*     */   }
/*     */   
/*     */   public String getAttributIDName() {
/*  50 */     return "id";
/*     */   }
/*     */   
/*     */   public String getId() {
/*  54 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  58 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getValmin() {
/*  62 */     return Utilitaire.champNull(this.valmin);
/*     */   }
/*     */   
/*     */   public void setValmin(String valmin) throws Exception {
/*     */     try {
/*  67 */       if (getMode().compareTo("modif") != 0) {
/*  68 */         this.valmin = valmin;
/*     */         return;
/*     */       } 
/*  71 */       if (valmin == null || valmin.compareToIgnoreCase("") == 0) {
/*  72 */         throw new Exception("Valeur minimale vide");
/*     */       }
/*  74 */       this.valmin = valmin;
/*  75 */     } catch (Exception e) {
/*  76 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getValmax() {
/*  81 */     return Utilitaire.champNull(this.valmax);
/*     */   }
/*     */   
/*     */   public void setValmax(String valmax) throws Exception {
/*     */     try {
/*  86 */       if (getMode().compareTo("modif") != 0) {
/*  87 */         this.valmax = valmax;
/*     */         return;
/*     */       } 
/*  90 */       if (valmax == null || valmax.compareToIgnoreCase("") == 0) {
/*  91 */         throw new Exception("Valeur maximale vide");
/*     */       }
/*  93 */       this.valmax = valmax;
/*  94 */     } catch (Exception e) {
/*  95 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDesce() {
/* 102 */     return Utilitaire.champNull(this.desce);
/*     */   }
/*     */   
/*     */   public void setDesce(String desce) throws Exception {
/*     */     try {
/* 107 */       if (getMode().compareTo("modif") != 0) {
/* 108 */         this.desce = desce;
/*     */         return;
/*     */       } 
/* 111 */       if (desce == null || desce.compareToIgnoreCase("") == 0) {
/* 112 */         throw new Exception("Description vide");
/*     */       }
/* 114 */       this.desce = desce;
/* 115 */     } catch (Exception e) {
/* 116 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getRemarque() {
/* 121 */     return Utilitaire.champNull(this.remarque);
/*     */   }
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
/*     */   public void setRemarque(String remarque) throws Exception {
/* 136 */     this.remarque = remarque;
/*     */   }
/*     */   
/*     */   public Date getDaty() {
/* 140 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) throws Exception {
/*     */     try {
/* 145 */       if (getMode().compareTo("modif") != 0) {
/* 146 */         this.daty = daty;
/*     */         return;
/*     */       } 
/* 149 */       if (daty == null) {
/* 150 */         throw new Exception("Date vide");
/*     */       }
/* 152 */       this.daty = daty;
/* 153 */     } catch (Exception e) {
/* 154 */       throw e;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getTypeconfig() {
/* 159 */     return Utilitaire.champNull(this.typeconfig);
/*     */   }
/*     */   
/*     */   public void setTypeconfig(String typeconfig) {
/* 163 */     this.typeconfig = typeconfig;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\configuration\Configuration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */