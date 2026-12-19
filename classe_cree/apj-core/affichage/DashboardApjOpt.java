/*     */ package affichage;
/*     */ 
/*     */ import constante.ConstanteDashboard;
/*     */ import java.sql.Connection;
/*     */ import user.UserEJB;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ public class DashboardApjOpt
/*     */   extends Page
/*     */ {
/*     */   private DashboardGraph[] graphs;
/*     */   private String apres;
/*     */   private Page[] dataPages;
/*     */   
/*     */   public DashboardApjOpt(DashboardGraph[] graphs, UserEJB u) {
/*  16 */     setUtilisateur(u);
/*  17 */     setGraphs(graphs);
/*     */   }
/*     */   
/*     */   public void creerObjetPage() throws Exception {
/*  21 */     creerObjetPage(true);
/*     */   }
/*     */   public void creerObjetPage(boolean autoGraph) throws Exception {
/*  24 */     Connection con = null;
/*     */     try {
/*  26 */       con = (new UtilDB()).GetConn();
/*  27 */       for (DashboardGraph graph : getGraphs()) {
/*  28 */         if (graph != null) {
/*     */ 
/*     */           
/*  31 */           if (graph.getPageRecherche() != null) graph.getPageRecherche().setIsGraphe(true); 
/*  32 */           if (graph.getPageRechercheGroupe() != null) graph.getPageRechercheGroupe().setIsGraphe(true); 
/*  33 */           if (autoGraph && graph.getEtat() < ConstanteDashboard.ETAT_PAGE_CREE) {
/*  34 */             graph.creerObjetPage(con);
/*     */           }
/*     */           
/*  37 */           graph.setLien(getLien());
/*  38 */           graph.creerObjetGraph();
/*  39 */           graph.setLienPage(graph.getLienPage() + graph.getFormu().getListeCritereString());
/*  40 */           graph.makeHtml();
/*     */         } 
/*     */       } 
/*     */       
/*  44 */       DashboardGraphType[] ordre = { DashboardGraphType.CARD, DashboardGraphType.PIE, DashboardGraphType.DOUGHNUT, DashboardGraphType.BAR, DashboardGraphType.LINE, DashboardGraphType.UNDEFINED };
/*  45 */       StringBuilder html = new StringBuilder();
/*  46 */       for (DashboardGraphType type : ordre) {
/*  47 */         StringBuilder rowContent = new StringBuilder();
/*  48 */         for (DashboardGraph graph : getGraphs()) {
/*  49 */           if (graph != null && graph.getType() == type) {
/*  50 */             rowContent.append(graph.getHtml());
/*     */           }
/*     */         } 
/*  53 */         if (rowContent.length() > 0) {
/*  54 */           html.append("<div class=\"row dashboard-row dashboard-row-").append(type.getVal()).append("\">").append(rowContent).append("</div>");
/*     */         }
/*     */       } 
/*  57 */       setHtml(html.toString());
/*     */     }
/*  59 */     catch (Exception e) {
/*  60 */       throw e;
/*     */     } finally {
/*     */       
/*  63 */       if (con != null) {
/*  64 */         con.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getHtmlFormu() throws Exception {
/*  70 */     String html = getFormu().getHtmlEnsemble();
/*  71 */     return cacherMotsCles(html);
/*     */   }
/*     */   
/*     */   private String cacherMotsCles(String html) {
/*  75 */     return html.replaceFirst("(<div[^>]*class=\"mots-cless\"[^>]*)", "$1 style=\"display:none\"");
/*     */   }
/*     */   
/*     */   public DashboardGraph[] getGraphs() {
/*  79 */     return this.graphs;
/*     */   }
/*     */   
/*     */   public void setGraphs(DashboardGraph[] graphs) {
/*  83 */     Formulaire formu = null;
/*  84 */     for (DashboardGraph graph : graphs) {
/*  85 */       if (graph != null) {
/*     */ 
/*     */         
/*  88 */         if (formu == null && graph.isAvecDate()) {
/*  89 */           formu = graph.getFormu();
/*  90 */         } else if (formu != null && graph.isAvecDate()) {
/*  91 */           graph.setFormu(formu);
/*     */         } 
/*  93 */         graph.setUtilisateur(getUtilisateur());
/*     */       } 
/*  95 */     }  setFormu(formu);
/*  96 */     this.graphs = graphs;
/*     */   }
/*     */   
/*     */   public String getApres() {
/* 100 */     return this.apres;
/*     */   }
/*     */   
/*     */   public void setApres(String apres) {
/* 104 */     this.apres = apres;
/*     */   }
/*     */   
/*     */   public void setDataPages(Page[] dataPages) {
/* 108 */     this.dataPages = dataPages;
/*     */   }
/*     */   
/*     */   public Page[] getDataPages() {
/* 112 */     return this.dataPages;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DashboardApjOpt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */