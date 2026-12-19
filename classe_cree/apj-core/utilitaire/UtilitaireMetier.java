/*     */ package utilitaire;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.UnionIntraTable;
/*     */ import java.sql.Connection;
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
/*     */ public class UtilitaireMetier
/*     */ {
/*     */   public static String mapperMereToFille(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, Connection c) throws Exception {
/*  33 */     return mapperMereToFille(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, "0", c);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static String mapperMereToFille(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, String etat, Connection c) throws Exception {
/*     */     try {
/*  52 */       int[] tab = { 2, 3 };
/*  53 */       String[] val = { idMere, idFille };
/*  54 */       UnionIntraTable uit = new UnionIntraTable();
/*  55 */       uit.setNomTable(nomtableMappage);
/*  56 */       uit.setId1(idMere);
/*  57 */       uit.setId2(idFille);
/*  58 */       UnionIntraTable[] uu = (UnionIntraTable[])CGenUtil.rechercher((ClassMAPTable)uit, null, null, c, "");
/*  59 */       if (uu.length > 0) {
/*  60 */         throw new Exception("Objet dï¿½jï¿½ attribuï¿½");
/*     */       }
/*  62 */       UnionIntraTable u = null;
/*  63 */       u = new UnionIntraTable(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, Utilitaire.stringToDouble(montant), Utilitaire.stringToInt(etat));
/*  64 */       u.insertToTableWithHisto(refU, c);
/*  65 */       return u.getId();
/*  66 */     } catch (Exception ex) {
/*  67 */       ex.printStackTrace();
/*  68 */       c.rollback();
/*  69 */       return null;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static String mapperMereToFille(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, String etat) throws Exception {
/*  87 */     Connection c = null;
/*     */     try {
/*  89 */       c = (new UtilDB()).GetConn();
/*  90 */       c.setAutoCommit(false);
/*  91 */       String g = mapperMereToFille(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, etat, c);
/*  92 */       c.commit();
/*  93 */       return g;
/*  94 */     } catch (Exception ex) {
/*  95 */       c.rollback();
/*  96 */       return null;
/*     */     } finally {
/*  98 */       if (c != null) {
/*  99 */         c.close();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String mapperMereToFille(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU) throws Exception {
/* 119 */     return mapperMereToFille(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, "0");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void deleteMereToFille(String nomtable, String idMere, String idFille, String refU, Connection c) throws Exception {
/*     */     try {
/* 131 */       UnionIntraTable uti = new UnionIntraTable();
/* 132 */       uti.setNomTable(nomtable);
/* 133 */       uti.setId1(idMere);
/* 134 */       uti.setId2(idFille);
/*     */       
/* 136 */       UnionIntraTable[] ui = (UnionIntraTable[])CGenUtil.rechercher((ClassMAPTable)uti, null, null, c, "");
/*     */       
/* 138 */       if (ui != null && ui.length > 0) {
/* 139 */         ui[0].setNomTable(nomtable);
/* 140 */         ui[0].deleteToTableWithHisto(refU, c);
/*     */       } 
/* 142 */     } catch (Exception ex) {
/* 143 */       ex.printStackTrace();
/* 144 */       throw new Exception(ex.getMessage());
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
/*     */   
/*     */   public static String mapperMereToFilleMetier(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU) throws Exception {
/* 160 */     return mapperMereToFilleMetier(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, "0");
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
/*     */   
/*     */   public static String mapperMereToFilleMetier(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, String etat) throws Exception {
/* 176 */     Connection c = null;
/*     */     try {
/* 178 */       c = (new UtilDB()).GetConn();
/* 179 */       c.setAutoCommit(false);
/* 180 */       String g = mapperMereToFilleMetier(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, etat, c);
/* 181 */       c.commit();
/* 182 */       return g;
/* 183 */     } catch (Exception ex) {
/* 184 */       c.rollback();
/* 185 */       return null;
/*     */     } finally {
/* 187 */       if (c != null) {
/* 188 */         c.close();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String mapperMereToFilleMetier(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, Connection c) throws Exception {
/* 207 */     return mapperMereToFilleMetier(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, montant, refU, "0", c);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static String mapperMereToFilleMetier(String nomtableMappage, String nomFonctMap, String suffixeMap, String idMere, String idFille, String rem, String montant, String refU, String etat, Connection c) throws Exception {
/*     */     try {
/* 226 */       int[] tab = { 2, 3 };
/* 227 */       String[] val = { idMere, idFille };
/* 228 */       UnionIntraTable uit = new UnionIntraTable();
/* 229 */       uit.setNomTable(nomtableMappage);
/* 230 */       uit.setId1(idMere);
/* 231 */       uit.setId2(idFille);
/* 232 */       UnionIntraTable[] uu = (UnionIntraTable[])CGenUtil.rechercher((ClassMAPTable)uit, null, null, c, "");
/* 233 */       UnionIntraTable u = null;
/* 234 */       u = new UnionIntraTable(nomtableMappage, nomFonctMap, suffixeMap, idMere, idFille, rem, Utilitaire.stringToDouble(montant), Utilitaire.stringToInt(etat));
/* 235 */       if (uu.length > 0) {
/* 236 */         throw new Exception("Objet dï¿½jï¿½ attribuï¿½");
/*     */       }
/* 238 */       u.insertToTableWithHisto(refU, c);
/*     */       
/* 240 */       return u.getId();
/* 241 */     } catch (Exception ex) {
/* 242 */       ex.printStackTrace();
/* 243 */       c.rollback();
/* 244 */       throw ex;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilitaireMetier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */