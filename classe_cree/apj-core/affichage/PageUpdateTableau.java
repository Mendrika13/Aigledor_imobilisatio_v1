/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.Champ;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Field;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import user.UserEJB;
/*     */ import utilitaire.Utilitaire;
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
/*     */ public class PageUpdateTableau
/*     */   extends PageInsert
/*     */ {
/*     */   private ClassMAPTable critere;
/*     */   
/*     */   public PageUpdateTableau(ClassMAPTable o, HttpServletRequest req, UserEJB u, ClassMAPTable[] id) throws Exception {
/*  55 */     setCritere(o);
/*  56 */     setReq(req);
/*  57 */     setUtilisateur(u);
/*  58 */     makeCritere();
/*  59 */     getData(id);
/*  60 */     makeFormulaire();
/*  61 */     if (getFormu().getChamp("id") != null) {
/*  62 */       getFormu().getChamp("id").setAutre("readonly");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getData(ClassMAPTable[] id) throws Exception {
/*  72 */     if (id == null || id.length == 0) {
/*  73 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/*  75 */     setNombreLigne(id.length);
/*  76 */     setBase(id[0]);
/*  77 */     setBaseTableau(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeHtml() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeCritere() throws Exception {
/*  93 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/*  94 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/*  95 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaire() throws Exception {
/* 103 */     this.formu = new Formulaire();
/* 104 */     Champ[][] t = (Champ[][])null;
/* 105 */     Champ[] f = ListeColonneTable.getFromListe(getBase(), null);
/*     */     
/* 107 */     t = new Champ[(getBaseTableau()).length][f.length];
/* 108 */     for (int j = 0; j < (getBaseTableau()).length; j++) {
/* 109 */       ClassMAPTable liste = getBaseTableau()[j];
/* 110 */       for (int i = 0; i < f.length; i++) {
/*     */         
/* 112 */         t[j][i] = new Champ(f[i].getNomColonne());
/* 113 */         t[j][i].setLibelle(f[i].getNomColonne());
/* 114 */         if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) == 0)
/*     */         {
/* 116 */           t[j][i].setType("hidden");
/*     */         }
/* 118 */         if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) == 0) t[j][i].setType("hidden"); 
/* 119 */         if (f[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 120 */           Object ret = CGenUtil.getValeurFieldByMethod(getBaseTableau()[j], f[i].getNomColonne());
/* 121 */           String valDate = null; if (ret != null) valDate = ret.toString();
/*     */ 
/*     */ 
/*     */           
/* 125 */           t[j][i] = new ChampDate(f[i].getNomColonne(), "UPDATE");
/* 126 */           t[j][i].setLibelle(f[i].getNomColonne());
/*     */           
/* 128 */           t[j][i].setValeur(valDate);
/*     */         } 
/* 130 */         if (f[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 131 */           double val = ((Double)CGenUtil.getValeurFieldByMethod(getBaseTableau()[j], f[i].getNomColonne())).doubleValue();
/* 132 */           t[j][i].setValeur(Utilitaire.doubleWithoutExponential(val));
/*     */         }
/*     */         else {
/*     */           
/* 136 */           t[j][i].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBaseTableau()[j], f[i].getNomColonne())));
/*     */         } 
/* 138 */         this.formu.setListeChamp(t[j]);
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     this.formu.setListeChampTableau(t);
/* 143 */     this.formu.setObjet(this.critere);
/* 144 */     this.formu.setNbLigne(getNombreLigne());
/*     */   }
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 148 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 152 */     this.critere = critere;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageUpdateTableau.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */