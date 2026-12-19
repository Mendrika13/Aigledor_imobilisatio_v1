/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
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
/*     */ public class ListeMultiple
/*     */   extends Liste
/*     */ {
/*     */   private String javascript;
/*     */   
/*     */   public ListeMultiple(String nom, ClassMAPTable type, String colAff, String colVal) {
/*  38 */     setNom(nom);
/*  39 */     setSingleton(type);
/*  40 */     setColAffiche(colAff);
/*  41 */     setColValeur(colVal);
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
/*     */   public ListeMultiple(String nom, String ajax, ClassMAPTable type, String colAff, String colVal) {
/*  53 */     setNom(nom);
/*  54 */     setSingleton(type);
/*  55 */     setColAffiche(colAff);
/*  56 */     setColValeur(colVal);
/*  57 */     setJavascript(ajax);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getJavascript() {
/*  62 */     return this.javascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJavascript(String javascript) {
/*  69 */     this.javascript = javascript;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() throws Exception {
/*  77 */     String temp = "";
/*  78 */     temp = "<select name=" + getNom() + " class=" + getCss() + " id=" + getNom() + " " + getJavascript() + " " + getAutre() + "multiple=\"multiple\">";
/*  79 */     if (getBase() == null || (getBase()).length == 0) {
/*     */       
/*  81 */       if (getValeurBrute() != null && (getValeurBrute()).length > 0) {
/*  82 */         temp = makeHtmlValeur(temp);
/*     */       }
/*     */     } else {
/*     */       
/*  86 */       for (int i = 0; i < (getBase()).length; i++) {
/*     */         
/*  88 */         String champValeur = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColValeur()));
/*  89 */         String champAffiche = String.valueOf(CGenUtil.getValeurFieldByMethod(getBase()[i], getColAffiche()));
/*  90 */         String selected = "";
/*  91 */         if ((getValeur() == null || getValeur().compareToIgnoreCase("") == 0) && getDefaultSelected() != null) {
/*     */           
/*  93 */           if (champValeur.compareToIgnoreCase(getDefaultSelected()) == 0) selected = "selected";
/*     */         
/*  95 */         } else if (champValeur.compareToIgnoreCase(getValeur()) == 0) {
/*     */           
/*  97 */           selected = "selected";
/*     */         } 
/*  99 */         temp = temp + "<option value='" + champValeur + "' " + selected + ">" + champAffiche + "</option>";
/*     */       } 
/*     */     } 
/* 102 */     temp = temp + "</select>";
/* 103 */     setHtml(temp);
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ListeMultiple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */