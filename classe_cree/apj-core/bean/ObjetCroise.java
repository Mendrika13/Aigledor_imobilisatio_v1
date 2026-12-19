/*     */ package bean;
/*     */ 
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
/*     */ public class ObjetCroise
/*     */ {
/*  26 */   double[][] croise = (double[][])null;
/*     */   String nomCol;
/*     */   String nomLigne;
/*  29 */   String[] valCol = null;
/*  30 */   String[] valLigne = null;
/*     */   Object[] aCroise;
/*     */   String nomTable;
/*     */   String nomCentre;
/*  34 */   double[] sommeColonne = null;
/*  35 */   double[] sommeLigne = null;
/*  36 */   double sommeTotal = 0.0D;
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
/*     */   public ObjetCroise(Object[] obj, String nomCol, String nomLigne, String centre, String table) throws Exception {
/*  48 */     setACroise(obj);
/*  49 */     setNomCol(nomCol);
/*  50 */     setNomLigne(nomLigne);
/*  51 */     if (nomCol.compareToIgnoreCase(nomLigne) == 0)
/*  52 */       throw new Exception("Colonne et ligne identique"); 
/*  53 */     setNomTable(table);
/*  54 */     setNomCentre(centre);
/*  55 */     setValColBdd();
/*  56 */     calculCroise();
/*  57 */     calculSommeColonne();
/*  58 */     setValColBdd();
/*  59 */     calculSommeLigne();
/*     */     
/*  61 */     calculSommeTotal();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculSommeTotal() {
/*  68 */     for (int i = 0; i < this.sommeLigne.length; i++)
/*     */     {
/*  70 */       this.sommeTotal += this.sommeLigne[i];
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculSommeLigne() {
/*  79 */     this.sommeLigne = new double[this.valLigne.length];
/*  80 */     for (int i = 0; i < this.valLigne.length; i++) {
/*     */       
/*  82 */       this.sommeLigne[i] = 0.0D;
/*  83 */       for (int k = 0; k < this.valCol.length; k++)
/*     */       {
/*  85 */         this.sommeLigne[i] = this.sommeLigne[i] + this.croise[i][k];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculSommeColonne() {
/*  95 */     this.sommeColonne = new double[this.valCol.length];
/*  96 */     for (int i = 0; i < this.valCol.length; i++) {
/*     */       
/*  98 */       this.sommeColonne[i] = 0.0D;
/*  99 */       for (int k = 0; k < this.valLigne.length; k++)
/*     */       {
/* 101 */         this.sommeColonne[i] = this.sommeColonne[i] + this.croise[k][i];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculCroise() {
/* 111 */     this.croise = new double[this.valLigne.length][this.valCol.length];
/* 112 */     for (int i = 0; i < this.valLigne.length; i++) {
/*     */       
/* 114 */       for (int j = 0; j < this.valCol.length; j++)
/*     */       {
/* 116 */         this.croise[i][j] = getSommeUnique(this.valLigne[i], this.valCol[j]);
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
/*     */   public String getSortie() {
/* 128 */     String resultat = "";
/* 129 */     double retour = 0.0D;
/*     */     try {
/* 131 */       for (int i = 0; i < this.aCroise.length; i++) {
/*     */         
/* 133 */         String valColAi = (String)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomCol), null).invoke(this.aCroise[i], null);
/* 134 */         String valLigneAi = (String)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomLigne), null).invoke(this.aCroise[i], null);
/*     */ 
/*     */ 
/*     */         
/* 138 */         resultat = resultat + (String)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomCentre), null).invoke(this.aCroise[i], null);
/*     */       } 
/*     */ 
/*     */       
/* 142 */       return resultat;
/*     */     }
/* 144 */     catch (Exception ex) {
/* 145 */       ex.printStackTrace();
/* 146 */       return resultat;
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
/*     */   public double getSommeUnique(String valLi, String valCo) {
/* 158 */     double retour = 0.0D;
/*     */     try {
/* 160 */       for (int i = 0; i < this.aCroise.length; i++) {
/*     */         
/* 162 */         String valColAi = (String)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomCol), null).invoke(this.aCroise[i], null);
/* 163 */         String valLigneAi = (String)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomLigne), null).invoke(this.aCroise[i], null);
/* 164 */         if (valColAi.compareToIgnoreCase(valCo) == 0 && valLigneAi.compareToIgnoreCase(valLi) == 0) {
/*     */           
/* 166 */           Double temp = (Double)this.aCroise[i].getClass().getMethod("get" + Utilitaire.convertDebutMajuscule(this.nomCentre), null).invoke(this.aCroise[i], null);
/* 167 */           retour += temp.doubleValue();
/*     */         } 
/*     */       } 
/* 170 */       return retour;
/*     */     }
/* 172 */     catch (Exception ex) {
/* 173 */       ex.printStackTrace();
/* 174 */       return 0.0D;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValColBdd() {
/*     */     try {
/* 183 */       this.valCol = Utilitaire.getvalCol(this.nomTable, this.nomCol);
/* 184 */       this.valLigne = Utilitaire.getvalCol(this.nomTable, this.nomLigne);
/* 185 */     } catch (Exception ex) {
/* 186 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object[] getACroise() {
/* 194 */     return this.aCroise;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double[][] getCroise() {
/* 201 */     return this.croise;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomCol() {
/* 208 */     return this.nomCol;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomLigne() {
/* 215 */     return this.nomLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getValCol() {
/* 222 */     return this.valCol;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getValLigne() {
/* 229 */     return this.valLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNomLigne(String nomLigne) {
/* 236 */     this.nomLigne = nomLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNomCol(String nomCol) {
/* 243 */     this.nomCol = nomCol;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCroise(double[][] croise) {
/* 250 */     this.croise = croise;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setACroise(Object[] aCroise) {
/* 257 */     this.aCroise = aCroise;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomTable() {
/* 264 */     return this.nomTable;
/*     */   }
/*     */   public void setNomTable(String nomTable) {
/* 267 */     this.nomTable = nomTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomCentre() {
/* 274 */     return this.nomCentre;
/*     */   }
/*     */   public void setNomCentre(String nomCentre) {
/* 277 */     this.nomCentre = nomCentre;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double[] getSommeLigne() {
/* 284 */     return this.sommeLigne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double[] getSommeColonne() {
/* 291 */     return this.sommeColonne;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSommeTotal() {
/* 298 */     return this.sommeTotal;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ObjetCroise.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */