/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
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
/*     */ public class RejetTable
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private Date daty;
/*     */   private String remarque;
/*     */   private String mere;
/*     */   private String motif;
/*     */   private String categorierejet;
/*     */   
/*     */   public RejetTable(String id, Date daty, String remarque, String mere, String motif, String categorierejet) {
/*  34 */     this.id = id;
/*  35 */     this.daty = daty;
/*  36 */     this.remarque = remarque;
/*  37 */     this.mere = mere;
/*  38 */     this.motif = motif;
/*  39 */     this.categorierejet = categorierejet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RejetTable() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RejetTable(Date daty, String remarque, String mere, String motif, String categorierejet) {
/*  54 */     this.daty = daty;
/*  55 */     this.remarque = remarque;
/*  56 */     this.mere = mere;
/*  57 */     this.motif = motif;
/*  58 */     this.categorierejet = categorierejet;
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  62 */     preparePk("REJ", "getSeqRejet");
/*  63 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public String getAttributIDName() {
/*  67 */     return "id";
/*     */   }
/*     */   
/*     */   public String getTuppleID() {
/*  71 */     return getId();
/*     */   }
/*     */   
/*     */   public String getId() {
/*  75 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  79 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDaty() {
/*  86 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(Date daty) {
/*  90 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getRemarque() {
/*  94 */     return this.remarque;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRemarque(String remarque) {
/* 101 */     this.remarque = remarque;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMere() {
/* 108 */     return this.mere;
/*     */   }
/*     */   
/*     */   public void setMere(String mere) {
/* 112 */     this.mere = mere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMotif() {
/* 119 */     return this.motif;
/*     */   }
/*     */   
/*     */   public void setMotif(String motif) {
/* 123 */     this.motif = motif;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCategorierejet() {
/* 130 */     return this.categorierejet;
/*     */   }
/*     */   
/*     */   public void setCategorierejet(String categorierejet) {
/* 134 */     this.categorierejet = categorierejet;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\RejetTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */