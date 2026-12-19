/*     */ package affichage;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class DashCard
/*     */   extends PageRecherche {
/*   9 */   private String icon = "broken_image";
/*     */   private String progress;
/*     */   private String recap;
/*     */   private String[] colSommeAffiche;
/*     */   private String aWhere;
/*     */   private ClassMAPTable[] data;
/*     */   private String lienPage;
/*     */   private boolean avecDate;
/*  17 */   private int colSpan = 4;
/*     */   private boolean sansRecap;
/*     */   
/*     */   public boolean isSansRecap() {
/*  21 */     return this.sansRecap;
/*     */   }
/*     */   
/*     */   public void setSansRecap(boolean sansRecap) {
/*  25 */     this.sansRecap = sansRecap;
/*     */   }
/*     */   
/*     */   public int getColSpan() {
/*  29 */     return this.colSpan;
/*     */   }
/*     */   
/*     */   public void setColSpan(int colSpan) {
/*  33 */     this.colSpan = colSpan;
/*     */   }
/*     */   
/*     */   public boolean isAvecDate() {
/*  37 */     return this.avecDate;
/*     */   }
/*     */   
/*     */   public void setAvecDate(boolean avecDate) {
/*  41 */     this.avecDate = avecDate;
/*     */   }
/*     */   
/*     */   public String getLienPage() {
/*  45 */     return this.lienPage;
/*     */   }
/*     */   
/*     */   public void setLienPage(String lienPage) {
/*  49 */     this.lienPage = lienPage;
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getData() {
/*  53 */     return this.data;
/*     */   }
/*     */   
/*     */   public void setData(ClassMAPTable[] data) {
/*  57 */     this.data = data;
/*     */   }
/*     */   
/*     */   public String getaWhere() {
/*  61 */     return this.aWhere;
/*     */   }
/*     */   
/*     */   public void setaWhere(String aWhere) {
/*  65 */     this.aWhere = aWhere;
/*     */   }
/*     */   
/*     */   public String[] getColSommeAffiche() {
/*  69 */     return this.colSommeAffiche;
/*     */   }
/*     */   
/*     */   public void setColSommeAffiche(String[] colSommeAffiche) {
/*  73 */     this.colSommeAffiche = colSommeAffiche;
/*     */   }
/*     */   
/*     */   public String getRecap() {
/*  77 */     return this.recap;
/*     */   }
/*     */   
/*     */   public void setRecap(String recap) {
/*  81 */     this.recap = recap;
/*     */   }
/*     */   
/*     */   public String getIcon() {
/*  85 */     return this.icon;
/*     */   }
/*     */   
/*     */   public void setIcon(String icon) {
/*  89 */     this.icon = icon;
/*     */   }
/*     */   
/*     */   public String getProgress() {
/*  93 */     return this.progress;
/*     */   }
/*     */   
/*     */   public void setProgress(String progress) {
/*  97 */     this.progress = progress;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHtml() throws Exception {
/* 102 */     makeDashCard();
/* 103 */     return super.getHtml();
/*     */   }
/*     */   
/*     */   public String makeUnitCardFooter(String libelle, String somme) {
/* 107 */     return "<div class=\"dashboard-card-row\"><span class=\"Label12pxRegular dashboard-card-label\">" + libelle + "</span><span class=\"Body12pxRegular dashboard-card-value\">" + somme + "</span></div>";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String makeDashCardFooter() {
/* 114 */     StringBuilder html = new StringBuilder("<div class=\"dashboard-card-footer\">");
/* 115 */     TableauRecherche recap = getTableauRecap();
/* 116 */     for (int i = 0; i < (getColSomme()).length; i++) {
/* 117 */       html.append(makeUnitCardFooter(getColSommeAffiche()[i], recap.getDataDirecte()[0][i + 2]));
/*     */     }
/* 119 */     html.append("</div>");
/* 120 */     return html.toString();
/*     */   }
/*     */   
/*     */   public String makeDashCardTitle() {
/* 124 */     if (!isSansRecap()) {
/* 125 */       return "<div class=\"dashboard-card-info\"><div class=\"h520pxSemibold dashboard-card-title\">" + 
/* 126 */         getRecap() + "</div><div class=\"Body14pxSemiBold dashboard-card-subtitle\">" + 
/* 127 */         getTitre() + "</div></div>";
/*     */     }
/*     */     
/* 130 */     return "<div class=\"dashboard-card-info\"><div class=\"Body14pxSemiBold dashboard-card-subtitle-second\">" + 
/* 131 */       getTitre() + "</div></div>";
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeDashCard() {
/* 150 */     String html = "<div class=\"col-md-" + getColSpan() + " col-sm-6\"><div class=\"dashboard-card-wrapper\"><a href=\"" + getLienPage() + "\" class=\"dashboard-card-link\"><div class=\"box dashboard-card clickable\"><div class=\"box-body\"><div class=\"dashboard-card-header\"><div class=\"dashboard-card-content\"><div class=\"dashboard-card-avatar\"><span class=\"material-symbols-rounded\" style=\"font-size: 24px; color: var(--Text-primary);\">" + getIcon() + "</span></div>" + makeDashCardTitle() + "</div></div>" + makeDashCardFooter() + "</div></div></a></div></div>";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     setHtml(html);
/*     */   }
/*     */   
/*     */   public void creerObjetDashCard() throws Exception {
/* 160 */     creerObjetPage(getColSomme(), getColSomme());
/* 161 */     setLienPage(getLien() + "?but=" + getLienPage());
/* 162 */     setRecap(getTableauRecap().getDataDirecte()[0][1]);
/* 163 */     setData(getListe());
/*     */   }
/*     */   
/*     */   public void configFormulaire() {
/* 167 */     getFormu().getChamp("daty1").setLibelle("Date Min");
/* 168 */     getFormu().getChamp("daty1").setDefaut(Utilitaire.dateDuJour());
/* 169 */     getFormu().getChamp("daty2").setLibelle("Date Max");
/* 170 */     getFormu().getChamp("daty2").setDefaut(Utilitaire.dateDuJour());
/*     */   }
/*     */ 
/*     */   
/*     */   public DashCard() {}
/*     */   
/*     */   public DashCard(ClassMAPTable base, HttpServletRequest req, String[] colSomme, String[] colSommeAffiche, boolean avecDate) throws Exception {
/* 177 */     this(base, req, avecDate ? new String[1] : new String[0], colSomme, colSommeAffiche);
/* 178 */     setAvecDate(avecDate);
/*     */   }
/*     */   
/*     */   public DashCard(ClassMAPTable base, HttpServletRequest req, String[] critere, String[] colSomme, String[] colSommeAffiche) throws Exception {
/* 182 */     super(base, req, critere, critere, 4, critere, critere.length);
/* 183 */     if (critere.length != 0) {
/* 184 */       configFormulaire();
/*     */     }
/* 186 */     setLienPage("#");
/* 187 */     setColSomme(colSomme);
/* 188 */     this.colSommeAffiche = colSommeAffiche;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashCard.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */