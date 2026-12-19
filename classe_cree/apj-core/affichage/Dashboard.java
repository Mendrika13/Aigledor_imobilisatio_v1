/*     */ package affichage;
/*     */ 
/*     */ public class Dashboard extends Page {
/*     */   private DashCard[] cards;
/*     */   private String htmlCards;
/*     */   private String htmlCorps;
/*     */   private String apres;
/*   8 */   private int colSpanCards = -1;
/*     */   private boolean sansRecap;
/*     */   
/*     */   public boolean isSansRecap() {
/*  12 */     return this.sansRecap;
/*     */   }
/*     */   
/*     */   public void setSansRecap(boolean sansRecap) {
/*  16 */     this.sansRecap = sansRecap;
/*     */   }
/*     */   
/*     */   public int getColSpanCards() {
/*  20 */     return this.colSpanCards;
/*     */   }
/*     */   
/*     */   public void setColSpanCards(int colSpanCards) {
/*  24 */     this.colSpanCards = colSpanCards;
/*     */   }
/*     */   
/*     */   public String getApres() {
/*  28 */     return this.apres;
/*     */   }
/*     */   
/*     */   public void setApres(String apres) {
/*  32 */     this.apres = apres;
/*     */   }
/*     */   
/*     */   public String getHtmlCorps() {
/*  36 */     return this.htmlCorps;
/*     */   }
/*     */   
/*     */   public void setHtmlCorps(String htmlCorps) {
/*  40 */     this.htmlCorps = htmlCorps;
/*     */   }
/*     */   
/*     */   public String getHtmlCards() {
/*  44 */     return this.htmlCards;
/*     */   }
/*     */   
/*     */   public void setHtmlCards(String htmlCards) {
/*  48 */     this.htmlCards = htmlCards;
/*     */   }
/*     */   
/*     */   public DashCard[] getCards() {
/*  52 */     return this.cards;
/*     */   }
/*     */   
/*     */   public void setCards(DashCard[] cards) {
/*  56 */     this.cards = cards;
/*     */   }
/*     */   
/*     */   public void creerObjetDashCards() throws Exception {
/*  60 */     for (DashCard card : getCards()) {
/*  61 */       card.setUtilisateur(getUtilisateur());
/*  62 */       card.setLien(getLien());
/*  63 */       card.setApres(getApres());
/*  64 */       card.creerObjetDashCard();
/*  65 */       card.setLienPage(card.getLienPage() + card.getFormu().getListeCritereString());
/*  66 */       if (getColSpanCards() != -1) {
/*  67 */         card.setColSpan(getColSpanCards());
/*     */       }
/*  69 */       if (isSansRecap()) {
/*  70 */         card.setSansRecap(true);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void creerObjetPage() throws Exception {
/*  76 */     creerObjetDashCards();
/*  77 */     makeHtmlCards();
/*  78 */     setHtmlCorps("");
/*  79 */     makeHtml();
/*     */   }
/*     */   
/*     */   public Dashboard(DashCard[] cards) {
/*  83 */     this.cards = cards;
/*  84 */     Formulaire formu = null;
/*  85 */     for (DashCard card : cards) {
/*  86 */       if (formu == null && card.isAvecDate()) {
/*  87 */         formu = card.getFormu();
/*  88 */       } else if (formu != null && card.isAvecDate()) {
/*  89 */         card.setFormu(formu);
/*     */       } 
/*     */     } 
/*  92 */     setFormu(formu);
/*     */   }
/*     */   
/*     */   public void makeHtmlCards() throws Exception {
/*  96 */     StringBuilder html = new StringBuilder();
/*  97 */     for (DashCard card : getCards()) {
/*  98 */       html.append(card.getHtml());
/*     */     }
/* 100 */     setHtmlCards(html.toString());
/*     */   }
/*     */   
/*     */   public void makeHtml() {
/* 104 */     String html = getHtmlCards() + getHtmlCorps();
/* 105 */     setHtml(html);
/*     */   }
/*     */   
/*     */   public String getHtmlFormu() throws Exception {
/* 109 */     String html = getFormu().getHtmlEnsemble();
/* 110 */     return cacherMotsCles(html);
/*     */   }
/*     */   
/*     */   private String cacherMotsCles(String html) {
/* 114 */     return html.replaceFirst("(<div[^>]*class=\"mots-cless\"[^>]*)", "$1 style=\"display:none\"");
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Dashboard.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */