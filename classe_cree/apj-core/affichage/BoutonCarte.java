/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.lang.reflect.Method;
/*     */ import java.net.URLEncoder;
/*     */ import org.apache.commons.lang3.StringEscapeUtils;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BoutonCarte
/*     */ {
/*     */   private final String lien;
/*  16 */   private String[] colonnes = new String[] { "id" };
/*     */   private String[] nomsParam;
/*  18 */   private String libelle = "";
/*  19 */   private String classe = "btn btn-primary pull-left";
/*     */   private String nomFonctionCondition;
/*     */   
/*     */   public String getNomFonctionCondition() {
/*  23 */     return this.nomFonctionCondition;
/*     */   }
/*     */   
/*     */   public void setNomFonctionCondition(String nomFonctionCondition) {
/*  27 */     this.nomFonctionCondition = nomFonctionCondition;
/*     */   }
/*     */   
/*     */   public BoutonCarte(String lien) {
/*  31 */     this.lien = lien;
/*     */   }
/*     */   
/*     */   public String getLien() {
/*  35 */     return this.lien;
/*     */   }
/*     */   
/*     */   public String[] getColonnes() {
/*  39 */     return this.colonnes;
/*     */   }
/*     */   
/*     */   public void setColonnes(String[] colonnes) {
/*  43 */     this.colonnes = colonnes;
/*     */   }
/*     */   
/*     */   public String[] getNomsParam() {
/*  47 */     return this.nomsParam;
/*     */   }
/*     */   
/*     */   public void setNomsParam(String[] nomsParam) {
/*  51 */     this.nomsParam = nomsParam;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLibelle() {
/*  56 */     return this.libelle;
/*     */   }
/*     */   
/*     */   public void setLibelle(String libelle) {
/*  60 */     this.libelle = libelle;
/*     */   }
/*     */   
/*     */   public String getClasse() {
/*  64 */     return this.classe;
/*     */   }
/*     */   
/*     */   public void setClasse(String classe) {
/*  68 */     this.classe = classe;
/*     */   }
/*     */   
/*     */   public String construireUrl(ClassMAPTable objet) throws Exception {
/*  72 */     StringBuilder url = new StringBuilder(this.lien);
/*  73 */     char sep = this.lien.contains("?") ? '&' : '?';
/*  74 */     if (this.colonnes != null) {
/*  75 */       for (int i = 0; i < this.colonnes.length; i++) {
/*  76 */         Object v = CGenUtil.getValeurFieldByMethod(objet, this.colonnes[i]);
/*  77 */         String nom = (this.nomsParam != null && i < this.nomsParam.length) ? this.nomsParam[i] : this.colonnes[i];
/*  78 */         url.append(sep)
/*  79 */           .append(URLEncoder.encode(nom, "UTF-8")).append('=')
/*  80 */           .append(URLEncoder.encode((v == null) ? "" : String.valueOf(v), "UTF-8"));
/*  81 */         sep = '&';
/*     */       } 
/*     */     }
/*  84 */     return url.toString();
/*     */   }
/*     */   
/*     */   public String genererHtml(ClassMAPTable objet) throws Exception {
/*  88 */     String marge = "";
/*  89 */     if (this.classe.contains("pull-right")) {
/*  90 */       marge = "margin-left:8px;";
/*  91 */     } else if (this.classe.contains("pull-left")) {
/*  92 */       marge = "margin-right:8px;";
/*     */     } 
/*     */     
/*  95 */     String h = "<a href=\"" + StringEscapeUtils.escapeHtml4(construireUrl(objet)) + "\" class=\"" + this.classe + " btn-action-mobile\" style=\"width:auto;" + marge + "\">" + Utilitaire.champNull(this.libelle) + "</a>";
/*  96 */     return h;
/*     */   }
/*     */   
/*     */   public boolean visible(ClassMAPTable objet) {
/*     */     try {
/* 101 */       String nomFonction = Utilitaire.champNull(getNomFonctionCondition());
/* 102 */       if (nomFonction.isEmpty()) {
/* 103 */         return false;
/*     */       }
/* 105 */       Method m = objet.getClass().getMethod(nomFonction, new Class[0]);
/* 106 */       Object resultat = m.invoke(objet, new Object[0]);
/* 107 */       if (resultat instanceof Boolean) {
/* 108 */         return ((Boolean)resultat).booleanValue();
/*     */       }
/* 110 */       return false;
/* 111 */     } catch (Exception e) {
/* 112 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\BoutonCarte.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */