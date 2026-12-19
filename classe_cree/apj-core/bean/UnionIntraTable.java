/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.Statement;
/*     */ import utilitaire.UtilDB;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnionIntraTable
/*     */   extends ClassMAPTable
/*     */ {
/*     */   String id;
/*     */   String id1;
/*     */   String id2;
/*     */   String remarque;
/*  22 */   double montantMere = 0.0D;
/*     */   
/*     */   int etat;
/*     */   
/*     */   String nomClasse1;
/*     */   String nomClasse2;
/*     */   ClassMAPTable[] liste1;
/*     */   ClassMAPTable[] liste2;
/*     */   
/*     */   public ClassMAPTable getObjet1(String nomTable, Connection c, String aW) throws Exception {
/*  32 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/*  35 */       if (c == null) {
/*     */         
/*  37 */         c = (new UtilDB()).GetConn();
/*  38 */         estOuvert = true;
/*     */       } 
/*  40 */       ClassMAPTable crt = (ClassMAPTable)Class.forName(getNomClasse1()).newInstance();
/*  41 */       crt.setValChamp(crt.getAttributIDName(), getTuppleID());
/*  42 */       if (nomTable != null && nomTable.compareToIgnoreCase("") != 0) crt.setNomTable(nomTable); 
/*  43 */       ClassMAPTable[] retour = (ClassMAPTable[])CGenUtil.rechercher(crt, null, null, c, aW);
/*  44 */       if (retour.length > 0) return retour[0]; 
/*  45 */       return null;
/*     */     }
/*  47 */     catch (Exception e) {
/*     */       
/*  49 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/*  53 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ClassMAPTable getObjet2(String nomTable, Connection c, String aW) throws Exception {
/*  58 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/*  61 */       if (c == null) {
/*     */         
/*  63 */         c = (new UtilDB()).GetConn();
/*  64 */         estOuvert = true;
/*     */       } 
/*  66 */       ClassMAPTable crt = (ClassMAPTable)Class.forName(getNomClasse2()).newInstance();
/*  67 */       crt.setValChamp(crt.getAttributIDName(), getTuppleID());
/*  68 */       if (nomTable != null && nomTable.compareToIgnoreCase("") != 0) crt.setNomTable(nomTable); 
/*  69 */       ClassMAPTable[] retour = (ClassMAPTable[])CGenUtil.rechercher(crt, null, null, c, aW);
/*  70 */       if (retour.length > 0) return retour[0]; 
/*  71 */       return null;
/*     */     }
/*  73 */     catch (Exception e) {
/*     */       
/*  75 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/*  79 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getLiaisonMeme1(String nomtable, Connection c, String aW) throws Exception {
/*  84 */     UnionIntraTable[] listeMeme1 = getMemeId1((String)null, c);
/*  85 */     ClassMAPTable crt = (ClassMAPTable)Class.forName(getNomClasse2()).newInstance();
/*  86 */     if (this.nomTable != null && this.nomTable.compareToIgnoreCase("") != 0) crt.setNomTable(this.nomTable); 
/*  87 */     String apresW = Utilitaire.getAWhereIn((ClassMAPTable[])listeMeme1, crt.getAttributIDName(), this.id2) + " " + aW;
/*  88 */     ClassMAPTable[] retour = (ClassMAPTable[])CGenUtil.rechercher(crt, null, null, c, apresW);
/*  89 */     return retour;
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getLiaisonMeme2(String nomtable, Connection c, String aW) throws Exception {
/*  93 */     UnionIntraTable[] listeMeme2 = getMemeId2((String)null, c);
/*  94 */     ClassMAPTable crt = (ClassMAPTable)Class.forName(getNomClasse1()).newInstance();
/*  95 */     if (this.nomTable != null && this.nomTable.compareToIgnoreCase("") != 0) crt.setNomTable(this.nomTable); 
/*  96 */     String apresW = Utilitaire.getAWhereIn((ClassMAPTable[])listeMeme2, crt.getAttributIDName(), this.id1) + " " + aW;
/*  97 */     ClassMAPTable[] retour = (ClassMAPTable[])CGenUtil.rechercher(crt, null, null, c, apresW);
/*  98 */     return retour;
/*     */   }
/*     */   public ClassMAPTable[] getListe1() {
/* 101 */     return this.liste1;
/*     */   }
/*     */   
/*     */   public void setListe1(ClassMAPTable[] liste1) {
/* 105 */     this.liste1 = liste1;
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getListe2() {
/* 109 */     return this.liste2;
/*     */   }
/*     */   
/*     */   public void setListe2(ClassMAPTable[] liste2) {
/* 113 */     this.liste2 = liste2;
/*     */   }
/*     */   
/*     */   public String getNomClasse1() {
/* 117 */     return this.nomClasse1;
/*     */   }
/*     */   
/*     */   public void setNomClasse1(String nomClasse1) {
/* 121 */     this.nomClasse1 = nomClasse1;
/*     */   }
/*     */   
/*     */   public String getNomClasse2() {
/* 125 */     return this.nomClasse2;
/*     */   }
/*     */   
/*     */   public void setNomClasse2(String nomClasse2) {
/* 129 */     this.nomClasse2 = nomClasse2;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEtatLettre() {
/* 134 */     if (this.etat == 0)
/* 135 */       return "cree"; 
/* 136 */     if (this.etat == 1)
/* 137 */       return "valide"; 
/* 138 */     return "-";
/*     */   }
/*     */   public UnionIntraTable() {}
/*     */   
/*     */   public UnionIntraTable(String nomTable, String ide, String id1e, String id2e, String remarqueE, double montantE, int eta) {
/* 143 */     setNomTable(nomTable);
/* 144 */     setId(ide);
/* 145 */     setId1(id1e);
/* 146 */     setId2(id2e);
/* 147 */     setRemarque(remarqueE);
/* 148 */     setMontantMere(montantE);
/* 149 */     setEtat(eta);
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String id1e, String id2e, String remarqueE, String montantE) {
/* 152 */     setNomTable(nomTable);
/* 153 */     setId1(id1e);
/* 154 */     setId2(id2e);
/* 155 */     setRemarque(remarqueE);
/* 156 */     setMontantMere(montantE);
/* 157 */     setEtat(0);
/* 158 */     CaractTable ct = (CaractTable)(new CaractTableUtil()).rechercher(2, nomTable)[0];
/* 159 */     setIndicePk(ct.getNomSeq());
/* 160 */     setNomProcedureSequence(ct.getNomProc());
/* 161 */     setId(makePK());
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String id1e, String id2e, String remarqueE, String montantE, Connection c) throws Exception {
/* 164 */     setNomTable(nomTable);
/* 165 */     setId1(id1e);
/* 166 */     setId2(id2e);
/* 167 */     setRemarque(remarqueE);
/* 168 */     setMontantMere(montantE);
/* 169 */     setEtat(0);
/* 170 */     CaractTable ct = (CaractTable)(new CaractTableUtil()).rechercher(2, nomTable, c)[0];
/* 171 */     setIndicePk(ct.getNomSeq());
/* 172 */     setNomProcedureSequence(ct.getNomProc());
/* 173 */     setId(makePK());
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String id) {
/* 176 */     setNomTable(nomTable);
/* 177 */     setId(id);
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String ide, String id1e, String id2e, String remarqueE, String montantE, String eta) {
/* 180 */     setNomTable(nomTable);
/* 181 */     setId(ide);
/* 182 */     setId1(id1e);
/* 183 */     setId2(id2e);
/* 184 */     setRemarque(remarqueE);
/* 185 */     setMontantMere(Utilitaire.stringToDouble(montantE));
/* 186 */     setEtat(Utilitaire.stringToInt(eta));
/*     */   }
/*     */   public UnionIntraTable(String ide, String id1e, String id2e, String remarqueE, double montantE, int eta) {
/* 189 */     setId(ide);
/* 190 */     setId1(id1e);
/* 191 */     setId2(id2e);
/* 192 */     setRemarque(remarqueE);
/* 193 */     setMontantMere(montantE);
/* 194 */     setEtat(eta);
/*     */   }
/*     */   public UnionIntraTable(String ide, String id1e, String id2e, String remarqueE, double montantE, String eta) {
/* 197 */     setId(ide);
/* 198 */     setId1(id1e);
/* 199 */     setId2(id2e);
/* 200 */     setRemarque(remarqueE);
/* 201 */     setMontantMere(montantE);
/* 202 */     setEtat(Utilitaire.stringToInt(eta));
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String nomProcedure, String suff, String id1e, String id2e, String remarqueE, double montantE, int eta) {
/* 205 */     setNomTable(nomTable);
/* 206 */     setNomProcedureSequence(nomProcedure);
/* 207 */     setIndicePk(suff);
/* 208 */     this.id = makePK();
/* 209 */     setId1(id1e);
/* 210 */     setId2(id2e);
/* 211 */     setRemarque(remarqueE);
/* 212 */     setMontantMere(montantE);
/* 213 */     setEtat(eta);
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String nomProcedure, String suff, String id1e, String id2e, String remarqueE, String montantE, String eta) {
/* 216 */     setNomTable(nomTable);
/* 217 */     setNomProcedureSequence(nomProcedure);
/* 218 */     setIndicePk(suff);
/* 219 */     this.id = makePK();
/* 220 */     setId1(id1e);
/* 221 */     setId2(id2e);
/* 222 */     setRemarque(remarqueE);
/* 223 */     setMontantMere(Utilitaire.stringToDouble(montantE));
/* 224 */     setEtat(Utilitaire.stringToInt(eta));
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String nomProcedure, String suff, String id1e, String id2e, String remarqueE, double montantE, int eta, Connection c) throws Exception {
/* 227 */     setNomTable(nomTable);
/* 228 */     setNomProcedureSequence(nomProcedure);
/* 229 */     setIndicePk(suff);
/* 230 */     this.id = makePK(c);
/* 231 */     setId1(id1e);
/* 232 */     setId2(id2e);
/* 233 */     setRemarque(remarqueE);
/* 234 */     setMontantMere(montantE);
/* 235 */     setEtat(eta);
/*     */   }
/*     */   public UnionIntraTable(String nomTable, String id1e, String id2e, String remarqueE, String montantE, String seq) {
/* 238 */     setNomTable(nomTable);
/* 239 */     setId1(id1e);
/* 240 */     setId2(id2e);
/* 241 */     setRemarque(remarqueE);
/* 242 */     setMontantMere(montantE);
/* 243 */     setEtat(1);
/* 244 */     setIndicePk(seq);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 249 */     return "id";
/*     */   }
/*     */   public String getTuppleID() {
/* 252 */     return getId();
/*     */   }
/*     */   public void setId(String id) {
/* 255 */     this.id = id;
/*     */   }
/*     */   public String getId() {
/* 258 */     return this.id;
/*     */   }
/*     */   public void setId1(String id1) {
/* 261 */     this.id1 = id1;
/*     */   }
/*     */   public String getId1() {
/* 264 */     return this.id1;
/*     */   }
/*     */   public void setId2(String id2) {
/* 267 */     this.id2 = id2;
/*     */   }
/*     */   public String getId2() {
/* 270 */     return this.id2;
/*     */   }
/*     */   public void setRemarque(String remarque) {
/* 273 */     this.remarque = remarque;
/*     */   }
/*     */   public String getRemarque() {
/* 276 */     return this.remarque;
/*     */   }
/*     */   public void setMontantMere(double montantMere) {
/* 279 */     this.montantMere = montantMere;
/*     */   }
/*     */   public void setMontantMere(String montantMere) {
/* 282 */     if (montantMere != null && montantMere.compareToIgnoreCase("") != 0)
/* 283 */       this.montantMere = Utilitaire.stringToDouble(montantMere); 
/*     */   }
/*     */   public double getMontantMere() {
/* 286 */     return this.montantMere;
/*     */   }
/*     */   
/*     */   public String getMontantMereLettre() {
/* 290 */     return Utilitaire.formaterAr(getMontantMere());
/*     */   }
/*     */   public void setEtat(int etat) {
/* 293 */     this.etat = etat;
/*     */   }
/*     */   public int getEtat() {
/* 296 */     return this.etat;
/*     */   }
/*     */   
/*     */   public boolean estIlModifiable() {
/* 300 */     if (getEtat() >= 9)
/* 301 */       return false; 
/* 302 */     return true;
/*     */   }
/*     */   
/*     */   public static String updateMontantMere(String nomTable, String id1, String id2, String montant, Connection c) throws Exception {
/* 306 */     Statement st = null;
/*     */     try {
/* 308 */       UnionIntraTableUtil uti = new UnionIntraTableUtil();
/* 309 */       uti.setNomTable(nomTable);
/* 310 */       UnionIntraTable[] ui = (UnionIntraTable[])uti.rechercher(2, id1);
/* 311 */       if (ui.length > 0 && !ui[0].estIlModifiable()) throw new Exception("Mappage deja valide"); 
/* 312 */       String rek = "update " + nomTable + "  set montantMere=" + montant + " where id1='" + id1 + "' and id2='" + id2 + "'";
/* 313 */       st = c.createStatement();
/* 314 */       st.executeUpdate(rek);
/* 315 */       return id1;
/*     */     }
/* 317 */     catch (Exception ex) {
/* 318 */       throw new Exception(ex.getMessage());
/*     */     } finally {
/*     */       
/* 321 */       if (st != null)
/* 322 */         st.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String updateMontantMere(String nomTable, String id1, String id2, String montant) throws Exception {
/* 327 */     Connection c = null;
/* 328 */     Statement st = null;
/*     */     try {
/* 330 */       c = (new UtilDB()).GetConn();
/* 331 */       return updateMontantMere(nomTable, id1, id2, montant, c);
/*     */     }
/* 333 */     catch (Exception ex) {
/* 334 */       throw new Exception(ex.getMessage());
/*     */     } finally {
/*     */       
/* 337 */       if (c != null)
/* 338 */         c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public UnionIntraTable[] getMemeId2(String nomTable, Connection c) throws Exception {
/* 343 */     if (getId2() == null) return null; 
/* 344 */     return getMemeId2(getId2(), nomTable, c);
/*     */   }
/*     */   
/*     */   public UnionIntraTable[] getMemeId1(String nomTable, Connection c) throws Exception {
/* 348 */     if (getId1() == null) return null; 
/* 349 */     return getMemeId1(getId1(), nomTable, c);
/*     */   }
/*     */   
/*     */   public static UnionIntraTable[] getMemeId2(String i2, String nomTable, Connection c) throws Exception {
/* 353 */     UnionIntraTable crt = new UnionIntraTable();
/* 354 */     crt.setNomTable(nomTable);
/* 355 */     crt.setId2(i2);
/* 356 */     return (UnionIntraTable[])CGenUtil.rechercher(crt, null, null, c, "");
/*     */   }
/*     */   
/*     */   public static UnionIntraTable[] getMemeId1(String i1, String nomTable, Connection c) throws Exception {
/* 360 */     UnionIntraTable crt = new UnionIntraTable();
/* 361 */     crt.setNomTable(nomTable);
/* 362 */     crt.setId1(i1);
/* 363 */     return (UnionIntraTable[])CGenUtil.rechercher(crt, null, null, c, "");
/*     */   }
/*     */   
/*     */   public static String updateMontantMerePrev(String nomTable, String id1, String id2, String montant, Connection c) throws Exception {
/* 367 */     Statement st = null;
/*     */     try {
/* 369 */       UnionIntraTableUtil uti = new UnionIntraTableUtil();
/* 370 */       uti.setNomTable(nomTable);
/* 371 */       UnionIntraTable[] ui = (UnionIntraTable[])uti.rechercher(2, id1, c);
/*     */       
/* 373 */       String rek = "update " + nomTable + "  set montantMere=" + montant + " where id1='" + id1 + "' and id='" + id2 + "'";
/* 374 */       st = c.createStatement();
/* 375 */       st.executeUpdate(rek);
/* 376 */       return id1;
/*     */     }
/* 378 */     catch (Exception ex) {
/* 379 */       throw new Exception(ex.getMessage());
/*     */     } finally {
/*     */       
/* 382 */       if (st != null)
/* 383 */         st.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\UnionIntraTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */