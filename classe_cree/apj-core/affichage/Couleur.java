/*     */ package affichage;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Couleur
/*     */ {
/*     */   private static final int couleurMax = 255;
/*     */   private static final int opaciteMax = 1;
/*     */   int r;
/*     */   int v;
/*     */   int b;
/*  17 */   double a = 1.0D;
/*     */   
/*     */   public Couleur(int r, int v, int b) throws Exception {
/*  20 */     setR(r);
/*  21 */     setV(v);
/*  22 */     setB(b);
/*     */   }
/*     */   
/*     */   public Couleur(int r, int v, int b, double a) throws Exception {
/*  26 */     setR(r);
/*  27 */     setV(v);
/*  28 */     setB(b);
/*  29 */     setA(a);
/*     */   }
/*     */   
/*     */   public Couleur[] genererCouleur(int pas, int taille) throws Exception {
/*  33 */     Couleur[] couleurs = new Couleur[taille];
/*  34 */     int[] rvb = new int[3];
/*  35 */     if (taille > 0)
/*  36 */       couleurs[0] = this; 
/*  37 */     int max = 2;
/*     */     
/*  39 */     if (getR() > getV() && getR() > getB()) {
/*  40 */       max = 0;
/*  41 */     } else if (getV() > getB() && getV() > getB()) {
/*  42 */       max = 1;
/*  43 */     } else if (getB() > getV() && getB() > getR()) {
/*  44 */       max = 2;
/*     */     } 
/*  46 */     rvb[0] = getR();
/*  47 */     rvb[1] = getV();
/*  48 */     rvb[2] = getB();
/*  49 */     for (int i = 1; i < taille; i++) {
/*  50 */       int temp = pas;
/*  51 */       int indice = max;
/*  52 */       for (rvb[indice] = rvb[indice] + temp; rvb[indice] + temp > 255; ) {
/*  53 */         rvb[indice] = rvb[indice] - 255 - 1;
/*  54 */         temp = 1;
/*  55 */         if (indice == 0) {
/*  56 */           indice = 2; continue;
/*     */         } 
/*  58 */         indice--;
/*     */       } 
/*     */       
/*  61 */       couleurs[i] = new Couleur(rvb[0], rvb[1], rvb[2]);
/*     */     } 
/*     */ 
/*     */     
/*  65 */     return couleurs;
/*     */   }
/*     */ 
/*     */   
/*     */   public Couleur() {}
/*     */ 
/*     */   
/*     */   public int getR() {
/*  73 */     return this.r;
/*     */   }
/*     */   
/*     */   public void setR(int r) throws Exception {
/*  77 */     if (r < 0 || r > 255) {
/*  78 */       throw new Exception("Erreur : r invalide");
/*     */     }
/*  80 */     this.r = r;
/*     */   }
/*     */   
/*     */   public int getV() {
/*  84 */     return this.v;
/*     */   }
/*     */   
/*     */   public void setV(int v) throws Exception {
/*  88 */     if (v < 0 || v > 255) {
/*  89 */       throw new Exception("Erreur : v invalide");
/*     */     }
/*  91 */     this.v = v;
/*     */   }
/*     */   
/*     */   public int getB() {
/*  95 */     return this.b;
/*     */   }
/*     */   
/*     */   public void setB(int b) throws Exception {
/*  99 */     if (b < 0 || b > 255) {
/* 100 */       throw new Exception("Erreur : b invalide");
/*     */     }
/* 102 */     this.b = b;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getA() {
/* 107 */     return this.a;
/*     */   }
/*     */   
/*     */   public void addR(int pas) {
/* 111 */     int temp = this.r + pas;
/*     */     
/* 113 */     if (temp > 255) {
/* 114 */       this.r = 255;
/* 115 */       temp -= 255;
/* 116 */       addV(temp);
/* 117 */     } else if (temp == 510) {
/* 118 */       this.r = 0;
/*     */     } else {
/* 120 */       this.r = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addV(int pas) {
/* 125 */     int temp = this.v + pas;
/*     */     
/* 127 */     if (temp > 255) {
/* 128 */       this.v = 255;
/* 129 */       temp -= 255;
/* 130 */       addB(temp);
/* 131 */     } else if (temp == 510) {
/* 132 */       this.v = 0;
/*     */     } else {
/* 134 */       this.v = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addB(int pas) {
/* 139 */     int temp = this.b + pas;
/*     */     
/* 141 */     if (temp > 255 && temp < 510) {
/* 142 */       this.b = 255;
/* 143 */       temp -= 255;
/* 144 */       addR(temp);
/* 145 */     } else if (temp == 510) {
/* 146 */       this.b = 0;
/*     */     } else {
/* 148 */       this.b = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setA(double a) throws Exception {
/* 153 */     if (a < 0.0D || a > 1.0D) {
/* 154 */       throw new Exception("Erreur : a invalide");
/*     */     }
/* 156 */     this.a = a;
/*     */   }
/*     */   
/*     */   public String getCouleur() {
/* 160 */     return String.format("rgba(%s,%s,%s,%s)", new Object[] { Integer.valueOf(this.r), Integer.valueOf(this.v), Integer.valueOf(this.b), Double.valueOf(this.a) });
/*     */   }
/*     */   
/*     */   public void addRVB(int pas) throws Exception {
/* 164 */     int tr = this.r, tv = this.v, tb = this.b;
/* 165 */     tr += pas;
/* 166 */     if (tr > 255) {
/* 167 */       tr = 255;
/* 168 */       tv += pas;
/* 169 */       if (tv > 255) {
/* 170 */         tv = 255;
/* 171 */         tb += pas;
/* 172 */         if (tb > 255) {
/* 173 */           tb = 255;
/*     */         }
/*     */       } 
/*     */     } 
/* 177 */     setR(tr);
/* 178 */     setV(tv);
/* 179 */     setB(tb);
/*     */   }
/*     */   
/*     */   public void addAll(int pas) throws Exception {
/* 183 */     int temp = this.r;
/* 184 */     temp += pas;
/* 185 */     if (temp > 255) {
/* 186 */       temp = 255;
/*     */     }
/* 188 */     setR(temp);
/* 189 */     temp = this.v;
/* 190 */     temp += pas;
/* 191 */     if (temp > 255) {
/* 192 */       temp = 255;
/*     */     }
/* 194 */     setV(temp);
/* 195 */     temp = this.b;
/* 196 */     temp += pas;
/* 197 */     if (temp > 255) {
/* 198 */       temp = 255;
/*     */     }
/* 200 */     setB(temp);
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
/*     */   public Couleur[] getCouleurs(int pas, int taille) throws Exception {
/* 215 */     Couleur[] couleurs = new Couleur[taille];
/* 216 */     couleurs[0] = this;
/* 217 */     boolean monter = true;
/* 218 */     int indice = 1;
/*     */     
/* 220 */     for (int i = 1; i < taille; i++) {
/* 221 */       couleurs[i] = new Couleur(couleurs[i - 1].getR(), couleurs[i - 1].getV(), couleurs[i - 1].getB());
/* 222 */       couleurs[i].addR(pas);
/*     */       
/* 224 */       if (couleurs[i].equals(couleurs[i - 1])) {
/* 225 */         indice++;
/* 226 */         if (indice % 3 == 0) {
/* 227 */           couleurs[i].setR(0);
/*     */         }
/* 229 */         if (indice % 3 == 1) {
/* 230 */           couleurs[i].setV(0);
/*     */         }
/* 232 */         if (indice % 3 == 2) {
/* 233 */           couleurs[i].setB(0);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 240 */     return couleurs;
/*     */   }
/*     */   
/*     */   public boolean equals(Couleur couleur) {
/* 244 */     boolean verifier = false;
/* 245 */     if (this.r == couleur.r && this.v == couleur.v && this.b == couleur.b && this.a == couleur.a) {
/* 246 */       verifier = true;
/*     */     }
/*     */     
/* 249 */     return verifier;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Couleur.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */