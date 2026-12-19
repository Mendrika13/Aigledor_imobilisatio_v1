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
/*     */ public class PageInsertTableau
/*     */   extends PageInsert
/*     */ {
/*  46 */   private int nombreLigne = 0;
/*     */   
/*     */   public int getNombreLigne() {
/*  49 */     return this.nombreLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNombreLigne(int nombreLigne) {
/*  58 */     if (nombreLigne <= 0) {
/*  59 */       this.nombreLigne = 10;
/*     */     }
/*  61 */     this.nombreLigne = nombreLigne;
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
/*     */   public PageInsertTableau(ClassMAPTable o, HttpServletRequest req, UserEJB u, int nbLigne) throws Exception {
/*  74 */     setBase(o);
/*  75 */     setReq(req);
/*  76 */     setUtilisateur(u);
/*  77 */     setNombreLigne(nbLigne);
/*  78 */     makeFormulaire();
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
/*     */   public PageInsertTableau(ClassMAPTable o, HttpServletRequest req, int nombreLigne) throws Exception {
/*  90 */     setBase(o);
/*  91 */     setReq(req);
/*  92 */     setNombreLigne(nombreLigne);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void makeFormulaire() throws Exception {
/* 102 */     this.formu = new Formulaire();
/* 103 */     Champ[] t = null;
/*     */     
/* 105 */     Champ[] f = ListeColonneTable.getFromListe(getBase(), null);
/*     */     
/* 107 */     t = new Champ[f.length - 1];
/* 108 */     int nbElement = 0;
/* 109 */     for (int i = 0; i < t.length + 1; i++) {
/* 110 */       if (f[i].getNomColonne().compareToIgnoreCase(getBase().getAttributIDName()) != 0) {
/* 111 */         if (f[i].getTypeJava().compareToIgnoreCase("double") == 0 || f[i].getTypeJava().compareToIgnoreCase("int") == 0 || f[i].getTypeJava().compareToIgnoreCase("float") == 0) {
/* 112 */           t[nbElement] = new ChampCalcul(f[i].getNomColonne());
/* 113 */         } else if (f[i].getTypeJava().compareToIgnoreCase("java.sql.Date") == 0) {
/* 114 */           t[nbElement] = new ChampDate(f[i].getNomColonne());
/*     */         } else {
/* 116 */           t[nbElement] = new Champ(f[i].getNomColonne());
/* 117 */           t[nbElement].setLibelle(f[i].getNomColonne());
/* 118 */           t[nbElement].setValeur("");
/*     */         } 
/* 120 */         t[nbElement].setAttribut(f[i].getNomClasse());
/* 121 */         nbElement++;
/*     */       } 
/*     */     } 
/* 124 */     this.formu.setListeChamp(t);
/* 125 */     this.formu.setObjet(getBase());
/* 126 */     this.formu.setNbLigne(getNombreLigne());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMAPTable[] getObjectAvecValeurTableau() throws Exception {
/* 136 */     int nombreLigne = getNombreLigne();
/* 137 */     ClassMAPTable[] liste = new ClassMAPTable[nombreLigne];
/*     */     try {
/* 139 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/* 140 */       int x = 0;
/* 141 */       for (int iLigne = 0; iLigne < nombreLigne; iLigne++) {
/* 142 */         ClassMAPTable ex = (ClassMAPTable)Class.forName(getBase().getClassName()).newInstance();
/* 143 */         for (int i = 0; i < tempChamp.length; i++) {
/* 144 */           Field f = tempChamp[i];
/* 145 */           String nomChamp = f.getName() + "_" + iLigne;
/* 146 */           String valeur = getParamSansNull(nomChamp);
/* 147 */           if (i == 1 && (valeur == null || valeur.compareTo("") == 0))
/* 148 */             break;  if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/* 149 */             CGenUtil.setValChamp(ex, f, valeur);
/*     */           }
/* 151 */           if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0)
/*     */           {
/* 153 */             CGenUtil.setValChamp(ex, f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */           }
/* 155 */           if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 156 */             CGenUtil.setValChamp(ex, f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */           }
/* 158 */           if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 159 */             if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 160 */               CGenUtil.setValChamp(ex, f, new Integer(0));
/*     */             } else {
/* 162 */               CGenUtil.setValChamp(ex, f, new Integer(valeur));
/*     */             } 
/*     */           }
/* 165 */           if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 166 */             CGenUtil.setValChamp(ex, f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */           }
/* 168 */           if (i == 1) x++; 
/*     */         } 
/* 170 */         liste[iLigne] = ex;
/*     */       } 
/* 172 */       ClassMAPTable[] ret = new ClassMAPTable[x];
/* 173 */       for (int j = 0; j < x; j++) {
/* 174 */         ret[j] = liste[j];
/*     */       }
/* 176 */       return ret;
/* 177 */     } catch (NumberFormatException n) {
/* 178 */       throw new Exception("format de nombre invalide");
/* 179 */     } catch (Exception e) {
/*     */       
/* 181 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageInsertTableau.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */