/*     */ package affichage;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Onglet
/*     */ {
/*     */   private String defaut;
/*  49 */   private Map<String, String> listeNumero = new HashMap<>();
/*  50 */   private Map<String, String> listePage = new HashMap<>();
/*  51 */   private String dossier = "inc";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCurrentPage(String param) {
/*  61 */     String tab = "";
/*  62 */     if (this.listePage.get(param) != null) {
/*  63 */       tab = param;
/*     */     }
/*  65 */     else if (this.listeNumero.get(param) != null) {
/*  66 */       tab = this.listeNumero.get(param);
/*     */     } else {
/*  68 */       tab = getDefaut();
/*     */     } 
/*  70 */     this.listePage.put(tab, "active");
/*  71 */     return getDossier() + "/" + tab + ".jsp";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Onglet(String defaut) {
/*  78 */     setDefaut(defaut);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDefaut() {
/*  85 */     return this.defaut;
/*     */   }
/*     */   
/*     */   public void setDefaut(String defaut) {
/*  89 */     this.defaut = defaut;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, String> getListeNumero() {
/*  97 */     return this.listeNumero;
/*     */   }
/*     */   
/*     */   public void setListeNumero(Map<String, String> listeNumero) {
/* 101 */     this.listeNumero = listeNumero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, String> getListePage() {
/* 108 */     return this.listePage;
/*     */   }
/*     */   
/*     */   public void setListePage(Map<String, String> listePage) {
/* 112 */     this.listePage = listePage;
/*     */   }
/*     */   
/*     */   public String getDossier() {
/* 116 */     return this.dossier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDossier(String dossier) {
/* 123 */     this.dossier = dossier;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Onglet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */