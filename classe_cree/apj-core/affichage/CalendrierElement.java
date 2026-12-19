/*     */ package affichage;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ 
/*     */ public class CalendrierElement
/*     */   extends PageRecherche {
/*     */   private String colDate;
/*     */   private String colTitre;
/*     */   private String colHeure;
/*     */   private String lienClick;
/*     */   private String nomTable;
/*     */   private String nomClasse;
/*     */   private String couleur;
/*     */   private String colHeureFin;
/*     */   private String colStatut;
/*     */   private String[] valStatut;
/*     */   private String[] affStatut;
/*     */   private String[] couleurStatut;
/*     */   
/*     */   public String[] getCouleurStatut() {
/*  22 */     return this.couleurStatut;
/*     */   }
/*     */   
/*     */   public void setCouleurStatut(String[] couleurStatut) {
/*  26 */     this.couleurStatut = couleurStatut;
/*     */   }
/*     */   
/*     */   public String getColStatut() {
/*  30 */     return this.colStatut;
/*     */   }
/*     */   
/*     */   public void setColStatut(String colStatut) {
/*  34 */     this.colStatut = colStatut;
/*     */   }
/*     */   
/*     */   public String[] getValStatut() {
/*  38 */     return this.valStatut;
/*     */   }
/*     */   
/*     */   public void setValStatut(String[] valStatut) {
/*  42 */     this.valStatut = valStatut;
/*     */   }
/*     */   
/*     */   public String[] getAffStatut() {
/*  46 */     return this.affStatut;
/*     */   }
/*     */   
/*     */   public void setAffStatut(String[] affStatut) {
/*  50 */     this.affStatut = affStatut;
/*     */   }
/*     */   
/*     */   public void setStatut(String colStatut, String[] valStatut, String[] affStatut, String[] couleurStatut) {
/*  54 */     this.colStatut = colStatut;
/*  55 */     this.valStatut = valStatut;
/*  56 */     this.affStatut = affStatut;
/*  57 */     this.couleurStatut = couleurStatut;
/*     */   }
/*     */   
/*     */   public String getColHeureFin() {
/*  61 */     return this.colHeureFin;
/*     */   }
/*     */   
/*     */   public void setColHeureFin(String colHeureFin) {
/*  65 */     this.colHeureFin = colHeureFin;
/*     */   }
/*     */   
/*     */   public String getCouleur() {
/*  69 */     return this.couleur;
/*     */   }
/*     */   
/*     */   public void setCouleur(String couleur) {
/*  73 */     this.couleur = couleur;
/*     */   }
/*     */   
/*     */   public String getLienClick() {
/*  77 */     return this.lienClick;
/*     */   }
/*     */   
/*     */   public void setLienClick(String lienClick) {
/*  81 */     this.lienClick = lienClick;
/*     */   }
/*     */   
/*     */   public String getNomClasse() {
/*  85 */     return this.nomClasse;
/*     */   }
/*     */   
/*     */   public void setNomClasse(String nomClasse) {
/*  89 */     this.nomClasse = nomClasse;
/*     */   }
/*     */   
/*     */   public String getNomTable() {
/*  93 */     return this.nomTable;
/*     */   }
/*     */   
/*     */   public void setNomTable(String nomTable) {
/*  97 */     this.nomTable = nomTable;
/*     */   }
/*     */   
/*     */   public String getColHeure() {
/* 101 */     return this.colHeure;
/*     */   }
/*     */   
/*     */   public void setColHeure(String colHeure) {
/* 105 */     this.colHeure = colHeure;
/*     */   }
/*     */   
/*     */   public String getColDate() {
/* 109 */     return this.colDate;
/*     */   }
/*     */   
/*     */   public void setColDate(String colDate) {
/* 113 */     this.colDate = colDate;
/*     */   }
/*     */   
/*     */   public String getColTitre() {
/* 117 */     return this.colTitre;
/*     */   }
/*     */   
/*     */   public void setColTitre(String colTitre) {
/* 121 */     this.colTitre = colTitre;
/*     */   }
/*     */   
/*     */   public CalendrierElement(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval) throws Exception {
/* 125 */     super(o, req, vrt, listInterval, 4, new String[0], 0);
/*     */   }
/*     */   
/*     */   public CalendrierElement(ClassMAPTable o, HttpServletRequest req) throws Exception {
/* 129 */     super(o, req, new String[0], new String[0], 4, new String[0], 0);
/*     */   }
/*     */   
/*     */   public CalendrierElement(ClassMAPTable o, HttpServletRequest req, String colDate, String nomTable, String nomClasse, String colTitre) throws Exception {
/* 133 */     super(o, req, new String[0], new String[0], 4, new String[0], 0);
/* 134 */     this.colDate = colDate;
/* 135 */     this.nomClasse = nomClasse;
/* 136 */     this.colTitre = colTitre;
/* 137 */     this.nomTable = nomTable;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\CalendrierElement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */