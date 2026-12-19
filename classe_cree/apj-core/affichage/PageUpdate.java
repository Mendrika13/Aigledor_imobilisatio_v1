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
/*     */ public class PageUpdate
/*     */   extends PageInsert
/*     */ {
/*     */   private ClassMAPTable critere;
/*     */   
/*     */   public PageUpdate(ClassMAPTable o, HttpServletRequest req, UserEJB u) throws Exception {
/*  54 */     if (req.getParameter("acte") != null && req.getParameter("acte").equalsIgnoreCase("dupliquer")) {
/*     */       
/*  56 */       setCritere(o);
/*  57 */       setReq(req);
/*  58 */       setUtilisateur(u);
/*  59 */       makeCritere();
/*  60 */       getData();
/*  61 */       getBase().setTuppleId(null);
/*  62 */       makeFormulaire();
/*  63 */       if (getFormu().getChamp(getBase().getAttributIDName()) != null) {
/*  64 */         getFormu().getChamp(getBase().getAttributIDName()).setDefaut(null);
/*  65 */         getFormu().getChamp(getBase().getAttributIDName()).setValeur(null);
/*     */       } 
/*     */     } else {
/*  68 */       setCritere(o);
/*  69 */       setReq(req);
/*  70 */       setUtilisateur(u);
/*  71 */       makeCritere();
/*  72 */       getData();
/*  73 */       makeFormulaire();
/*  74 */       if (getFormu().getChamp("id") != null) {
/*  75 */         getFormu().getChamp("id").setAutre("readonly");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getData() throws Exception {
/*  87 */     ClassMAPTable[] result = (ClassMAPTable[])getUtilisateur().getData(getCritere(), null, null, null, "");
/*  88 */     if (result == null || result.length == 0) {
/*  89 */       throw new Exception("Pas de resultat pour votre consultation");
/*     */     }
/*  91 */     setBase(result[0]);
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
/* 107 */     String valeur = getReq().getParameter(getCritere().getAttributIDName());
/* 108 */     Field f = CGenUtil.getField(getCritere(), getCritere().getAttributIDName());
/* 109 */     CGenUtil.setValChamp(getCritere(), f, valeur);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaire() throws Exception {
/* 117 */     this.formu = new Formulaire();
/* 118 */     Champ[] t = null;
/* 119 */     Champ[] f = ListeColonneTable.getFromListe(getBase(), null);
/*     */     
/* 121 */     t = new Champ[f.length];
/* 122 */     for (int i = 0; i < t.length; i++) {
/*     */       
/* 124 */       t[i] = new Champ(f[i].getNomColonne());
/* 125 */       t[i].setLibelle(f[i].getNomColonne());
/* 126 */       if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) == 0) {
/* 127 */         t[i].setAutre("readonly");
/*     */       }
/*     */ 
/*     */       
/* 131 */       if (f[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 132 */         Object ret = CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne());
/* 133 */         String valDate = null; if (ret != null) valDate = ret.toString();
/*     */ 
/*     */ 
/*     */         
/* 137 */         t[i] = new ChampDate(f[i].getNomColonne(), "UPDATE");
/* 138 */         t[i].setLibelle(f[i].getNomColonne());
/*     */         
/* 140 */         t[i].setValeur(valDate);
/*     */       } 
/* 142 */       if (f[i].getTypeJava().compareToIgnoreCase("double") == 0) {
/* 143 */         double val = ((Double)CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne())).doubleValue();
/* 144 */         t[i].setValeur(Utilitaire.doubleWithoutExponential(val));
/*     */       }
/*     */       else {
/*     */         
/* 148 */         t[i].setValeur(String.valueOf(CGenUtil.getValeurFieldByMethod(getBase(), f[i].getNomColonne())));
/*     */       } 
/* 150 */       t[i].setUserEJB(getUtilisateur());
/*     */     } 
/* 152 */     this.formu.setListeChamp(t);
/* 153 */     this.formu.setObjet(this.critere);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable getCritere() {
/* 162 */     return this.critere;
/*     */   }
/*     */   
/*     */   public void setCritere(ClassMAPTable critere) {
/* 166 */     this.critere = critere;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageUpdate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */