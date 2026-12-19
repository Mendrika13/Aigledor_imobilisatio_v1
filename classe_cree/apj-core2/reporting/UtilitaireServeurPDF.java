/*     */ package reporting;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import historique.MapUtilisateur;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.sql.Connection;
/*     */ import user.UserEJB;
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
/*     */ public class UtilitaireServeurPDF
/*     */ {
/*     */   public static boolean testIfExist(String nom_objet, String idobjet, int etat) throws Exception {
/*  46 */     ServeurPDF spdf = new ServeurPDF();
/*  47 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' AND IDOBJET = '" + idobjet + "' and etat=" + etat + "");
/*  48 */     if (spdfs.length > 0) return true; 
/*  49 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean testIfExist(String nom_objet, String idobjet) throws Exception {
/*  60 */     ServeurPDF spdf = new ServeurPDF();
/*  61 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' AND IDOBJET = '" + idobjet + "'");
/*  62 */     if (spdfs.length > 0) return true; 
/*  63 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateWhenNotAnneeEnCours(String nom_objet, int etat) throws Exception {
/*  73 */     Connection c = (new UtilDB()).GetConn();
/*     */     try {
/*  75 */       ServeurPDF spdf = new ServeurPDF();
/*  76 */       ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "'");
/*  77 */       if (spdfs.length > 0)
/*  78 */         return;  spdfs[0].setEtat(etat);
/*  79 */       spdfs[0].setNom_objet("");
/*  80 */       spdfs[0].setRemarque("0");
/*  81 */       spdfs[0].upDateToTable();
/*  82 */       c.commit();
/*     */     }
/*  84 */     catch (Exception e) {
/*  85 */       throw e;
/*     */     } finally {
/*     */       
/*  88 */       if (c != null) c.close();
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
/*     */ 
/*     */   
/*     */   public static boolean checkEtatServeur(String fileName, ReportingCdn.Fonctionnalite fonctionnalite, ReportingUtils.ReportType typeFile, String id, int etat) throws FileNotFoundException, Exception {
/* 104 */     if (ReportingCdn.checkExistingFile(fonctionnalite, fileName + "-" + id + ReportingCdn.getExtension(typeFile)) && etat == getEtatServeur(fileName, id)) return true; 
/* 105 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatServeur(String nom_objet, String idobjet) throws Exception {
/* 116 */     ServeurPDF spdf = new ServeurPDF();
/* 117 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' AND IDOBJET = '" + idobjet + "'");
/* 118 */     if (spdfs.length > 0) spdf = spdfs[0]; 
/* 119 */     return spdf.getEtat();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deleteFromServeur(String idobjet) throws Exception {
/* 128 */     ServeurPDF spdf = new ServeurPDF();
/* 129 */     spdf.setIdobjet(idobjet);
/* 130 */     spdf.deleteToTable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void updateEtatServeur(String nom_objet, String idobjet, int etat) throws Exception {
/* 141 */     ServeurPDF spdf = new ServeurPDF();
/* 142 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' AND IDOBJET = '" + idobjet + "'");
/* 143 */     if (spdfs.length > 0) spdf = spdfs[0]; 
/* 144 */     spdf.setEtat(etat);
/* 145 */     spdf.upDateToTable();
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
/*     */   private static void updateEtatServeurWithRemarque(String nom_objet, String idobjet, int etat, String remarque) throws Exception {
/* 157 */     ServeurPDF spdf = new ServeurPDF();
/* 158 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' AND IDOBJET = '" + idobjet + "'");
/* 159 */     if (spdfs.length > 0) spdf = spdfs[0]; 
/* 160 */     spdf.setEtat(etat);
/* 161 */     spdf.setRemarque(remarque);
/* 162 */     spdf.upDateToTable();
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
/*     */   public static int getNumerosequentiel(String nom_objet, String idObjet) throws Exception {
/* 175 */     Connection c = null;
/*     */     try {
/* 177 */       c = (new UtilDB()).GetConn();
/* 178 */       c.setAutoCommit(false);
/* 179 */       int toReturn = getNumerosequentiel(c, nom_objet, idObjet);
/* 180 */       c.commit();
/* 181 */       return toReturn;
/*     */     }
/* 183 */     catch (Exception e) {
/* 184 */       throw e;
/*     */     } finally {
/*     */       
/* 187 */       if (c != null) c.close();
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
/*     */   public static int getNumerosequentiel(Connection c, String nom_objet, String idObjet) throws Exception {
/* 200 */     ServeurPDF spdf = new ServeurPDF();
/* 201 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "' ORDER BY id DESC");
/* 202 */     if (spdfs.length > 0 && spdfs[0].getIdobjet().equals(idObjet)) {
/* 203 */       spdfs[0].updateToTable(c);
/* 204 */       return Integer.valueOf(spdfs[0].getRemarque()).intValue();
/*     */     } 
/* 206 */     spdf.construirePK(c);
/* 207 */     spdf.setNom_objet(nom_objet);
/* 208 */     spdf.setIdobjet(idObjet);
/* 209 */     if (spdfs.length > 0) {
/* 210 */       spdf.setRemarque(String.valueOf(Integer.valueOf(spdfs[0].getRemarque()).intValue() + 1));
/* 211 */       spdf.insertToTable(c);
/* 212 */       return Integer.valueOf(spdfs[0].getRemarque()).intValue() + 1;
/*     */     } 
/*     */     
/* 215 */     spdf.setRemarque(String.valueOf(1));
/* 216 */     spdf.insertToTable(c);
/* 217 */     return 1;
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
/*     */   public static void updateServeurPDF(String nom_objet, String idObjet) throws Exception {
/* 230 */     Connection c = null;
/*     */     try {
/* 232 */       c = (new UtilDB()).GetConn();
/* 233 */       c.setAutoCommit(false);
/* 234 */       ServeurPDF spdf = new ServeurPDF();
/* 235 */       ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, c, " AND nom_objet = '" + nom_objet + "' and idobjet='" + idObjet + "'");
/* 236 */       if (spdfs.length == 0) throw new Exception("Exception lors de la generation du numero sequentiel"); 
/* 237 */       spdf = spdfs[0];
/* 238 */       spdf.setRemarque(String.valueOf(Integer.valueOf(spdf.getRemarque()).intValue() + 1));
/* 239 */       spdf.updateToTable(c);
/* 240 */       c.commit();
/*     */     }
/* 242 */     catch (Exception e) {
/* 243 */       e.printStackTrace();
/* 244 */       throw e;
/*     */     } finally {
/*     */       
/* 247 */       if (c != null) c.close();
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
/*     */   public static void insertHistoPDF(String nom_objet, String idObjet, int etat) throws Exception {
/* 259 */     Connection c = null;
/*     */     try {
/* 261 */       c = (new UtilDB()).GetConn();
/* 262 */       c.setAutoCommit(false);
/* 263 */       if (testIfExist(nom_objet, idObjet, etat)) {
/* 264 */         updateEtatServeur(nom_objet, idObjet, etat);
/* 265 */         c.commit();
/*     */         return;
/*     */       } 
/* 268 */       ServeurPDF spdf = new ServeurPDF();
/* 269 */       spdf.construirePK(c);
/* 270 */       spdf.setNom_objet(nom_objet);
/* 271 */       spdf.setIdobjet(idObjet);
/* 272 */       spdf.setEtat(etat);
/* 273 */       spdf.insertToTable(c);
/* 274 */       c.commit();
/*     */     }
/* 276 */     catch (Exception e) {
/* 277 */       e.printStackTrace();
/* 278 */       throw e;
/*     */     } finally {
/*     */       
/* 281 */       if (c != null) c.close();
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
/*     */   public static void insertHistoPDFWithRemarque(String nom_objet, String idObjet, int etat, String remarque) throws Exception {
/* 295 */     Connection c = null;
/*     */     try {
/* 297 */       c = (new UtilDB()).GetConn();
/* 298 */       c.setAutoCommit(false);
/* 299 */       if (testIfExist(nom_objet, idObjet, etat)) {
/* 300 */         updateEtatServeurWithRemarque(nom_objet, idObjet, etat, remarque);
/* 301 */         c.commit();
/*     */         return;
/*     */       } 
/* 304 */       ServeurPDF spdf = new ServeurPDF();
/* 305 */       spdf.construirePK(c);
/* 306 */       spdf.setNom_objet(nom_objet);
/* 307 */       spdf.setIdobjet(idObjet);
/* 308 */       spdf.setEtat(etat);
/* 309 */       spdf.setRemarque(remarque);
/* 310 */       spdf.insertToTable(c);
/* 311 */       c.commit();
/*     */     }
/* 313 */     catch (Exception e) {
/* 314 */       e.printStackTrace();
/* 315 */       throw e;
/*     */     } finally {
/*     */       
/* 318 */       if (c != null) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateNumeroNotificationAt(String nom_objet, String idObjet) throws Exception {
/* 329 */     Connection c = null;
/*     */     try {
/* 331 */       c = (new UtilDB()).GetConn();
/* 332 */       c.setAutoCommit(false);
/* 333 */       ServeurPDF spdf = new ServeurPDF();
/* 334 */       ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)spdf, null, null, null, " AND NOM_OBJET ='" + nom_objet + "'");
/* 335 */       if (spdfs.length > 0) spdf = spdfs[0]; 
/* 336 */       spdf.setIdobjet(idObjet);
/* 337 */       spdf.setRemarque(String.valueOf(Integer.valueOf(spdf.getRemarque()).intValue() + 1));
/* 338 */       spdf.upDateToTable();
/* 339 */       c.commit();
/*     */     }
/* 341 */     catch (Exception e) {
/* 342 */       e.printStackTrace();
/* 343 */       throw e;
/*     */     } finally {
/*     */       
/* 346 */       if (c != null) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean testNullEtVide(String value) {
/* 356 */     if (value == null || value.equalsIgnoreCase("") || value.equalsIgnoreCase("null")) return false; 
/* 357 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String makeCritereStringWithTestNull(String attribut, String value, String critere) {
/* 368 */     if (!testNullEtVide(value)) return ""; 
/* 369 */     return " AND " + attribut.toUpperCase() + critere + "'" + value + "'";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String champNullZero(String valeur) {
/* 378 */     if (!testNullEtVide(valeur)) return "0"; 
/* 379 */     return valeur;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String remplirParZero(int nombre, int isany) {
/* 389 */     String nombreString = String.valueOf(nombre);
/* 390 */     for (int i = nombreString.length(); i < isany; i++) {
/* 391 */       nombreString = "0" + nombreString;
/*     */     }
/* 393 */     return nombreString;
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
/*     */   public static String getNumeroIdentificationPDF(UserEJB u, String nomObjet, String identification, Connection c) throws Exception {
/* 406 */     boolean test = false;
/*     */     try {
/* 408 */       if (c == null) {
/* 409 */         c = (new UtilDB()).GetConn();
/* 410 */         test = true;
/*     */       } 
/* 412 */       String retour = "";
/* 413 */       MapUtilisateur pers = u.getUser();
/* 414 */       String initiale = pers.getTuppleID();
/* 415 */       if (initiale == null || initiale.isEmpty()) initiale = creerInitiale(pers.getNomuser(), ""); 
/* 416 */       retour = retour + getNumeroIdentificationPDF(nomObjet, c) + identification + initiale + "/" + Utilitaire.getAnneeEnCours();
/* 417 */       return retour;
/*     */     }
/* 419 */     catch (Exception e) {
/* 420 */       throw e;
/*     */     } finally {
/*     */       
/* 423 */       if (test && c != null) c.close();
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
/*     */   public static String getNumeroIdentificationPDF(String nomObjet, Connection c) throws Exception {
/* 435 */     ServeurPDF[] spdfs = (ServeurPDF[])CGenUtil.rechercher((ClassMAPTable)new ServeurPDF(), null, null, c, " AND NOM_OBJET ='" + nomObjet + "'");
/* 436 */     String numero = "";
/* 437 */     if (spdfs.length > 0) {
/* 438 */       boolean test = testWithUpdateNumeroChrono(nomObjet, spdfs[0].getEtat());
/* 439 */       updateNumeroNotificationAt(nomObjet, "");
/* 440 */       if (test) { numero = "1"; }
/*     */       else
/* 442 */       { numero = String.valueOf(Integer.valueOf(spdfs[0].getRemarque()).intValue() + 1); }
/*     */     
/*     */     } else {
/*     */       
/* 446 */       insertHistoPDFWithRemarque(nomObjet, nomObjet, Utilitaire.getAneeEnCours() - 2000, "1");
/* 447 */       numero = "1";
/*     */     } 
/* 449 */     return numero;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String creerInitiale(String nom, String prenom) throws Exception {
/* 460 */     String ret = "";
/* 461 */     String[] n = Utilitaire.champNull(nom).split(" ");
/* 462 */     String[] p = Utilitaire.champNull(prenom).split(" ");
/* 463 */     if (n.length > 0) {
/* 464 */       for (int i = 0; i < n.length; i++) {
/* 465 */         if (n[i] != null && !n[i].isEmpty()) {
/* 466 */           ret = ret + n[i].charAt(0);
/*     */         }
/*     */       } 
/*     */     }
/* 470 */     if (p.length > 0) {
/* 471 */       for (int i = 0; i < p.length; i++) {
/* 472 */         if (p[i] != null && !p[i].isEmpty()) {
/* 473 */           ret = ret + p[i].charAt(0);
/*     */         }
/*     */       } 
/*     */     }
/* 477 */     return ret.toUpperCase();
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
/*     */   public static boolean testWithUpdateNumeroChrono(String nomObjet, int annee) throws Exception {
/* 489 */     boolean test = false;
/* 490 */     if (annee + 2000 == Utilitaire.getAneeEnCours()) { test = false; }
/*     */     else
/* 492 */     { updateWhenNotAnneeEnCours(nomObjet, annee);
/* 493 */       test = true; }
/*     */     
/* 495 */     return test;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\UtilitaireServeurPDF.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */