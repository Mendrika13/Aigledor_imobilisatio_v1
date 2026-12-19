/*     */ package affichage;
/*     */ 
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ListeChamp
/*     */ {
/*     */   Champ[] listeChamp;
/*     */   Formulaire formu;
/*     */   
/*     */   public Formulaire getFormu() {
/*  19 */     return this.formu;
/*     */   }
/*     */   
/*     */   public void setFormu(Formulaire formu) {
/*  23 */     this.formu = formu;
/*     */   }
/*     */ 
/*     */   
/*     */   public ListeChamp(Champ[] ls) throws Exception {
/*  28 */     setListeChamp(ls);
/*     */   }
/*     */   
/*     */   public ListeChamp(List<Champ> ls) throws Exception {
/*  32 */     setListeChamp(ls);
/*     */   }
/*     */   
/*     */   public ListeChamp(Formulaire f, List<Champ> ls) throws Exception {
/*  36 */     setListeChamp(ls);
/*  37 */     setFormu(f);
/*     */   }
/*     */   public Champ[] getListeChamp() {
/*  40 */     return this.listeChamp;
/*     */   }
/*     */   
/*     */   public void setListeChamp(Champ[] listeChamp) {
/*  44 */     this.listeChamp = listeChamp;
/*     */   }
/*     */   public void setListeChamp(List<Champ> listeCham) {
/*  47 */     int i = 0;
/*  48 */     this.listeChamp = new Champ[listeCham.size()];
/*  49 */     for (Champ c : listeCham) {
/*     */       
/*  51 */       this.listeChamp[i] = c;
/*  52 */       i++;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean sv) throws Exception {
/*  63 */     for (Champ e : getListeChamp())
/*     */     {
/*  65 */       e.setVisible(sv);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValeur(Object val) throws Exception {
/*  77 */     for (Champ e : getListeChamp())
/*     */     {
/*  79 */       e.setValeur(val.toString());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAutre(String autre) throws Exception {
/*  90 */     for (Champ e : getListeChamp())
/*     */     {
/*  92 */       e.setAutre(autre);
/*     */     }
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
/*     */   public void setAutocomplete(String aff, String val, String nomT, String aW) throws Exception {
/* 106 */     for (Champ e : getListeChamp())
/*     */     {
/* 108 */       e.setAutocomplete(aff, val, nomT, aW);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDeroulanteDependante(String autre, String nomColonneFiltreAutre, String event) throws Exception {
/* 115 */     int i = 0;
/* 116 */     for (Champ e : getListeChamp()) {
/*     */       
/* 118 */       Liste mere = (Liste)e;
/* 119 */       mere.setDeroulanteDependante(getFormu(), autre + "_" + i, nomColonneFiltreAutre, event);
/* 120 */       i++;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ListeChamp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */