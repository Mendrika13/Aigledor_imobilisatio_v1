/*     */ package affichage;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import javax.servlet.http.HttpServletRequest;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PageRechercheUpdate
/*     */   extends PageRecherche
/*     */ {
/*     */   Formulaire formuLigne;
/*     */   String id;
/*     */   
/*     */   public String getId() {
/*  44 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  48 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Formulaire getFormuLigne() {
/*  52 */     return this.formuLigne;
/*     */   }
/*     */   
/*     */   public void setFormuLigne(Formulaire formuLigne) {
/*  56 */     this.formuLigne = formuLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void creerFormuLigne(String[] tabAffiche) throws Exception {
/*  67 */     this.formuLigne = new Formulaire();
/*  68 */     this.formuLigne.setObjet(getBase());
/*  69 */     this.formuLigne.makeChampFormuLigne(tabAffiche);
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
/*     */   public PageRechercheUpdate(ClassMAPTable o, HttpServletRequest req, String[] vrt, String[] listInterval, int nbRange, String[] tabAff, String ids) throws Exception {
/*  84 */     super(o, req, vrt, listInterval, nbRange, tabAff);
/*  85 */     creerFormuLigne(tabAff);
/*  86 */     setId(ids);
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
/*     */   public void creerObjetPage(String[] libEnteteDefaut, String[] colSom) throws Exception {
/*  98 */     super.creerObjetPage(libEnteteDefaut, colSom);
/*  99 */     getTableau().setIds(getId());
/* 100 */     getTableau().setFormu(getFormuLigne());
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageRechercheUpdate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */