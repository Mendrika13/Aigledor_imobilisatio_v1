/*     */ package bean;
/*     */ 
/*     */ import constante.ConstanteEtat;
/*     */ import java.lang.reflect.Array;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import utilitaire.ConstanteEtat;
/*     */ import utilitaire.UtilDB;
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
/*     */ public abstract class ClassMere
/*     */   extends ClassEtat
/*     */ {
/*     */   private ClassFille[] fille;
/*     */   private String liaisonFille;
/*     */   String nomClasseFille;
/*     */   
/*     */   public void ajouterFille(ClassFille[] filleNouveau) throws Exception {
/*  35 */     List<ClassFille> liste = new ArrayList<>();
/*  36 */     if (getFille() != null) liste = new ArrayList<>(Arrays.asList(getFille())); 
/*  37 */     liste.addAll(Arrays.asList(filleNouveau));
/*  38 */     this.fille = (ClassFille[])Array.newInstance(filleNouveau[0].getClass(), liste.size());
/*  39 */     liste.toArray(this.fille);
/*     */   }
/*     */   
/*     */   public void ajouterFille(ClassFille filleNouveau) throws Exception {
/*  43 */     List<ClassFille> liste = new ArrayList<>();
/*  44 */     if (getFille() != null) liste = new ArrayList<>(Arrays.asList(getFille())); 
/*  45 */     filleNouveau.setMere(this);
/*  46 */     liste.add(filleNouveau);
/*     */     
/*  48 */     this.fille = (ClassFille[])Array.newInstance(filleNouveau.getClass(), liste.size());
/*  49 */     liste.toArray(this.fille);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomClasseFille() {
/*  56 */     return this.nomClasseFille;
/*     */   }
/*     */   
/*     */   public void setNomClasseFille(String nomClasseFill) throws Exception {
/*  60 */     this.nomClasseFille = nomClasseFill;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassFille[] getFille() {
/*  69 */     return this.fille;
/*     */   }
/*     */   
/*     */   public void setFille(ClassFille[] fillee) throws Exception {
/*  73 */     this.fille = null;
/*  74 */     for (ClassFille f : fillee) {
/*     */       
/*  76 */       if (f != null) {
/*  77 */         f.setMere(this);
/*  78 */         ajouterFille(f);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void setFille(List<ClassFille> fille) throws Exception {
/*  83 */     ClassFille[] lf = new ClassFille[fille.size()];
/*  84 */     setFille(fille.<ClassFille>toArray(lf));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLiaisonFille() {
/*  92 */     return this.liaisonFille;
/*     */   }
/*     */   
/*     */   public void setLiaisonFille(String liaisonFille) {
/*  96 */     this.liaisonFille = liaisonFille;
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
/*     */   public ClassMAPTable createObject(String u, Connection c) throws Exception {
/* 109 */     ClassMAPTable ret = super.createObject(u, c);
/* 110 */     if (this.fille == null) return ret;
/*     */     
/* 112 */     Statement st = c.createStatement();
/*     */     try {
/* 114 */       createObjectFilleBatch(u, st);
/* 115 */       st.executeBatch();
/* 116 */       return ret;
/*     */     }
/* 118 */     catch (SQLException e) {
/* 119 */       System.err.println("Erreur principale : " + e.getMessage());
/*     */ 
/*     */       
/* 122 */       SQLException nextE = e.getNextException();
/* 123 */       while (nextE != null) {
/* 124 */         System.err.println("Vraie cause : " + nextE.getMessage());
/* 125 */         nextE = nextE.getNextException();
/*     */       } 
/* 127 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMAPTable createObjectBatch(String u, Statement st) throws Exception {
/* 133 */     construirePK(st.getConnection());
/* 134 */     ClassMAPTable ret = super.createObjectBatch(u, st);
/* 135 */     if (this.fille == null) return ret; 
/* 136 */     createObjectFilleBatch(u, st);
/* 137 */     return ret;
/*     */   }
/*     */   
/*     */   public ClassMAPTable createObjectBatchConnection(String u, Connection c) throws Exception {
/* 141 */     ClassMAPTable ret = super.createObject(u, c);
/* 142 */     Statement st = c.createStatement();
/* 143 */     if (this.fille == null) return ret; 
/* 144 */     createObjectFilleBatch(u, st);
/* 145 */     st.executeBatch();
/* 146 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createObjectFille(String u, Connection c) throws Exception {
/* 157 */     for (ClassFille f : getFille()) {
/*     */       
/* 159 */       String idMereF = f.getValInsert(getLiaisonFille());
/* 160 */       if (idMereF == null || getTuppleID().compareToIgnoreCase(idMereF) != 0) f.setValChamp(getLiaisonFille(), getTuppleID()); 
/* 161 */       f.createObject(u, c);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void createObjectFilleBatch(String u, Statement st) throws Exception {
/* 166 */     for (ClassFille f : getFille()) {
/*     */       
/* 168 */       String idMereF = f.getValInsert(getLiaisonFille());
/* 169 */       if (idMereF == null || getTuppleID().compareToIgnoreCase(idMereF) != 0) f.setValChamp(getLiaisonFille(), getTuppleID()); 
/* 170 */       f.createObjectBatch(u, st);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object validerObjectBatch(String u, Statement st) throws Exception {
/* 175 */     validerObjectFilleBatch(u, st);
/* 176 */     return super.validerObject(u, st.getConnection());
/*     */   }
/*     */   
/*     */   public Object validerObject(String u, Connection c) throws Exception {
/* 180 */     validerObjectFille(u, c);
/* 181 */     return super.validerObject(u, c);
/*     */   }
/*     */   
/*     */   public void validerObjectFille(String u, Connection c) throws Exception {
/* 185 */     if (getFille() == null || (getFille()).length == 0)
/* 186 */       return;  for (ClassFille f : getFille())
/*     */     {
/*     */ 
/*     */       
/* 190 */       f.validerObject(u, c);
/*     */     }
/*     */   }
/*     */   
/*     */   public void validerObjectFilleBatch(String u, Statement st) throws Exception {
/* 195 */     for (ClassFille f : getFille())
/*     */     {
/*     */ 
/*     */       
/* 199 */       f.validerObjectBatch(u, st);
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
/*     */   public ClassMAPTable createObjectMultiple(String u, Connection c) throws Exception {
/* 211 */     ClassMAPTable ret = super.createObject(u, c);
/* 212 */     if (this.fille == null) return ret; 
/* 213 */     createObjectFilleMultiple(u, c);
/* 214 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createObjectFilleMultiple(String u, Connection c) throws Exception {
/* 225 */     for (ClassFille f : getFille()) {
/*     */       
/* 227 */       String idMereF = f.getValInsert(getLiaisonFille());
/* 228 */       if (idMereF == null || getTuppleID().compareToIgnoreCase(idMereF) != 0) f.setValChamp(getLiaisonFille(), getTuppleID()); 
/* 229 */       f.createObject(u, c);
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
/*     */   
/*     */   public ClassFille[] getFille(String nomTable, Connection c, String apresWhere) throws Exception {
/* 244 */     ClassMAPTable filleOrigine = (ClassMAPTable)Class.forName(getNomClasseFille()).newInstance();
/* 245 */     String nomTableOrigine = filleOrigine.getNomTable();
/* 246 */     if (getFille() != null && (getFille()).length > 0 && (nomTable == null || nomTable.compareToIgnoreCase("") == 0 || nomTable.compareToIgnoreCase(nomTableOrigine) == 0) && (apresWhere == null || apresWhere.compareToIgnoreCase("") == 0)) {
/* 247 */       return getFille();
/*     */     }
/* 249 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 252 */       if (c == null) {
/*     */         
/* 254 */         c = (new UtilDB()).GetConn();
/* 255 */         estOuvert = true;
/*     */       } 
/* 257 */       ClassFille crt = (ClassFille)Class.forName(getNomClasseFille()).newInstance();
/* 258 */       crt.setValChamp(getLiaisonFille(), getTuppleID());
/* 259 */       if (nomTable != null && nomTable.compareToIgnoreCase("") != 0) crt.setNomTableSelect(nomTable); 
/* 260 */       ClassFille[] retour = (ClassFille[])CGenUtil.rechercher(crt, null, null, c, apresWhere);
/* 261 */       setFille(retour);
/* 262 */       return retour;
/*     */     }
/* 264 */     catch (Exception e) {
/*     */       
/* 266 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 270 */       if (estOuvert == true && c != null) c.close();
/*     */     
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
/*     */   public ClassMere getMereFille(String nomTableMere, String ntFille, Connection c) throws Exception {
/* 284 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 287 */       if (c == null) {
/*     */         
/* 289 */         c = (new UtilDB()).GetConn();
/* 290 */         estOuvert = true;
/*     */       } 
/* 292 */       ClassMere crtMere = (ClassMere)Class.forName(getClass().getName()).newInstance();
/* 293 */       crtMere.setTuppleId(getTuppleID());
/* 294 */       if (nomTableMere != null && nomTableMere.compareToIgnoreCase("") != 0) crtMere.setNomTable(nomTableMere); 
/* 295 */       ClassMere[] listeMere = (ClassMere[])CGenUtil.rechercher(crtMere, null, null, c, "");
/* 296 */       if (listeMere.length == 0) throw new Exception("Objet mere non existant"); 
/* 297 */       ClassMere obj = listeMere[0];
/* 298 */       ClassFille[] lf = obj.getFille(ntFille, c, "");
/* 299 */       obj.setFille(lf);
/* 300 */       return obj;
/*     */     }
/* 302 */     catch (Exception e) {
/*     */       
/* 304 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 308 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void afficher() throws Exception {
/* 313 */     System.out.println("MERE ==== " + toJson());
/* 314 */     for (int i = 0; i < (getFille()).length; i++)
/*     */     {
/* 316 */       System.out.println("-------- FILLEEEEEE " + getFille()[i].toJson());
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
/*     */   public ClassMAPTable dupliquer(String user, Connection c) throws Exception {
/* 329 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 332 */       if (c == null) {
/*     */         
/* 334 */         c = (new UtilDB()).GetConn();
/* 335 */         estOuvert = true;
/* 336 */         c.setAutoCommit(false);
/*     */       } 
/* 338 */       ClassMere cm = (ClassMere)super.dupliquer(user, c);
/* 339 */       cm.setEtat(ConstanteEtat.getEtatCreer());
/* 340 */       cm.insertToTableWithHisto(user, c);
/* 341 */       if (getFille() == null) setFille(getFille((String)null, c, "")); 
/* 342 */       cm.setFille(dupliquerFille(user, cm.getTuppleID(), c));
/* 343 */       if (estOuvert == true) c.commit(); 
/* 344 */       return cm;
/*     */     }
/* 346 */     catch (Exception e) {
/*     */       
/* 348 */       c.rollback();
/* 349 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 353 */       if (estOuvert == true && c != null) c.close();
/*     */     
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
/*     */   public ClassFille[] dupliquerFille(String user, String idMere, Connection c) throws Exception {
/* 367 */     ClassFille[] retour = new ClassFille[(getFille()).length];
/* 368 */     int i = 0;
/* 369 */     for (ClassFille f : getFille()) {
/*     */       
/* 371 */       ClassFille dupl = (ClassFille)f.dupliquer(user, c);
/* 372 */       dupl.setValChamp(getLiaisonFille(), idMere);
/* 373 */       dupl.insertToTableWithHisto(user, c);
/* 374 */       retour[i] = dupl;
/* 375 */       i++;
/*     */     } 
/* 377 */     return retour;
/*     */   }
/*     */   
/*     */   public ClassMere[] scinder(String nomAttributFille) throws Exception {
/* 381 */     ClassFille[] listeFille = (ClassFille[])AdminGen.trier((ClassMAPTable[])getFille(), new String[] { nomAttributFille }, new String[] { "ASC" });
/*     */     
/* 383 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMere fusionner(String[] hoFusion, Connection c) throws Exception {
/* 388 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 391 */       if (c == null) {
/*     */         
/* 393 */         c = (new UtilDB()).GetConn();
/* 394 */         estOuvert = true;
/*     */       } 
/* 396 */       ClassMAPTable fille = (ClassMAPTable)Class.forName(getNomClasseFille()).newInstance();
/* 397 */       for (int i = 0; i < hoFusion.length; i++) {
/*     */         
/* 399 */         if (!hoFusion[i].equalsIgnoreCase(getTuppleID())) {
/*     */           
/* 401 */           fille.setValChamp(getLiaisonFille(), hoFusion[i]);
/* 402 */           ClassFille[] filles = (ClassFille[])CGenUtil.rechercher(fille, null, null, c, "");
/* 403 */           for (int il = 0; il < filles.length; il++) {
/* 404 */             filles[il].setValChamp(getLiaisonFille(), getTuppleID());
/* 405 */             filles[il].updateToTable(c);
/*     */           } 
/* 407 */           ClassMere me = (ClassMere)Class.forName(getClassName()).newInstance();
/* 408 */           me.setTuppleId(hoFusion[i]);
/* 409 */           ClassMere[] meres = (ClassMere[])CGenUtil.rechercher(me, null, null, c, "");
/* 410 */           meres[0].setValChamp("etat", Integer.valueOf(ConstanteEtat.getEtatAnnuler()));
/* 411 */           meres[0].updateToTable(c);
/*     */         } 
/*     */       } 
/* 414 */       setFille(getFille(fille.getNomTable(), c, ""));
/* 415 */       return this;
/*     */     }
/* 417 */     catch (Exception e) {
/*     */       
/* 419 */       c.rollback();
/* 420 */       e.printStackTrace();
/* 421 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 425 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ClassMere fusionnerObjet(String[] hoFusion, Connection c) throws Exception {
/* 430 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/* 433 */       if (c == null) {
/*     */         
/* 435 */         c = (new UtilDB()).GetConn();
/* 436 */         estOuvert = true;
/*     */       } 
/* 438 */       ClassMAPTable fille = (ClassMAPTable)Class.forName(getNomClasseFille()).newInstance();
/* 439 */       List<ClassFille> filleList = new ArrayList<>();
/* 440 */       for (int i = 0; i < hoFusion.length; i++) {
/*     */         
/* 442 */         if (!hoFusion[i].equalsIgnoreCase(getTuppleID())) {
/*     */           
/* 444 */           fille.setValChamp(getLiaisonFille(), hoFusion[i]);
/* 445 */           ClassFille[] filles = (ClassFille[])CGenUtil.rechercher(fille, null, null, c, "");
/* 446 */           for (int il = 0; il < filles.length; il++) {
/* 447 */             filles[il].setValChamp(getLiaisonFille(), getTuppleID());
/* 448 */             filleList.add(filles[il]);
/*     */           } 
/*     */         } 
/*     */       } 
/* 452 */       ClassFille[] fillesTemp = getFille(fille.getNomTable(), c, "");
/* 453 */       filleList.addAll(Arrays.asList(fillesTemp));
/* 454 */       fillesTemp = filleList.<ClassFille>toArray(new ClassFille[0]);
/* 455 */       setFille(fillesTemp);
/* 456 */       return this;
/*     */     }
/* 458 */     catch (Exception e) {
/*     */       
/* 460 */       c.rollback();
/* 461 */       e.printStackTrace();
/* 462 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 466 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void deleteFille(ClassMAPTable[] fille, String user, Connection c) throws Exception {
/* 471 */     boolean estOuvert = false;
/*     */     try {
/* 473 */       if (c == null) {
/* 474 */         c = (new UtilDB()).GetConn();
/* 475 */         estOuvert = true;
/*     */       } 
/* 477 */       if (getEtat() >= ConstanteEtat.getEtatValider()) throw new Exception("Objet deja viser non modifiable"); 
/* 478 */       for (int i = 0; i < fille.length; i++) {
/* 479 */         fille[i].deleteToTableWithHisto(user, c);
/*     */       }
/*     */     }
/* 482 */     catch (Exception e) {
/*     */       
/* 484 */       c.rollback();
/* 485 */       throw e;
/*     */     } finally {
/*     */       
/* 488 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassMere.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */