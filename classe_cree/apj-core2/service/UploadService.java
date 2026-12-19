/*     */ package service;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.UploadPj;
/*     */ import java.sql.Connection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import mg.spat.AttacherFichier;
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
/*     */ public class UploadService
/*     */ {
/*     */   public static AttacherFichier[] getUploadFile(String idmere) throws Exception {
/*  24 */     Connection c = null;
/*     */     try {
/*  26 */       c = (new UtilDB()).GetConn();
/*  27 */       c.setAutoCommit(false);
/*  28 */       AttacherFichier criteriaConsultation = new AttacherFichier();
/*  29 */       AttacherFichier[] fichierConsultation = (AttacherFichier[])CGenUtil.rechercher((ClassMAPTable)criteriaConsultation, null, null, c, " and mere ='" + idmere + "'");
/*  30 */       return fichierConsultation;
/*  31 */     } catch (Exception e) {
/*  32 */       e.printStackTrace();
/*  33 */       throw e;
/*     */     } finally {
/*  35 */       if (c != null) {
/*  36 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void createUploadedPj(String iddossier, String iduser, HashMap<String, String> listeVal, Iterator<Map.Entry> it, String nomtable, String nomprocedure, String mere) throws Exception {
/*  43 */     Connection c = null;
/*     */     try {
/*  45 */       c = (new UtilDB()).GetConn();
/*  46 */       c.setAutoCommit(false);
/*  47 */       while (it.hasNext()) {
/*  48 */         Map.Entry item = it.next();
/*  49 */         String key = item.getKey().toString();
/*  50 */         String value = item.getValue().toString();
/*  51 */         String valI = value.substring(8, value.length());
/*  52 */         String libelle = listeVal.get("libelle" + valI);
/*  53 */         UploadPj fichier = new UploadPj(nomtable, nomprocedure, "FLE", libelle, key, mere);
/*  54 */         System.out.println("FIHCIER ============= " + key);
/*  55 */         fichier.construirePK(c);
/*  56 */         fichier.insertToTableWithHisto(iduser, c);
/*     */       } 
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
/*  76 */       c.commit();
/*  77 */     } catch (Exception e) {
/*  78 */       e.printStackTrace();
/*  79 */       throw e;
/*     */     } finally {
/*  81 */       if (c != null) {
/*  82 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void createUploadedPj(String iddossier, String iduser, HashMap<String, String> listeVal, Iterator<Map.Entry> it, String nomtable, String nomprocedure, String mere, String Smapping, String id) throws Exception {
/*  89 */     Connection c = null;
/*     */     try {
/*  91 */       c = (new UtilDB()).GetConn();
/*  92 */       c.setAutoCommit(false);
/*  93 */       while (it.hasNext()) {
/*  94 */         Map.Entry item = it.next();
/*  95 */         String key = item.getKey().toString();
/*  96 */         String value = item.getValue().toString();
/*  97 */         String valI = value.substring(8, value.length());
/*  98 */         String libelle = listeVal.get("libelle" + valI);
/*  99 */         UploadPj fichier = new UploadPj(nomtable, nomprocedure, "FLE", libelle, key, mere);
/* 100 */         fichier.construirePK(c);
/* 101 */         fichier.insertToTableWithHisto(iduser, c);
/* 102 */         ClassMAPTable mapping = (ClassMAPTable)Class.forName(Smapping).newInstance();
/* 103 */         mapping.setTuppleId(id);
/* 104 */         mapping = mapping.getById(id, mapping.getNomTable(), c);
/* 105 */         mapping.setValChamp("image", iddossier + "/" + key);
/* 106 */         mapping.updateToTableWithHisto(iduser, c);
/*     */       } 
/* 108 */       c.commit();
/* 109 */     } catch (Exception e) {
/* 110 */       e.printStackTrace();
/* 111 */       c.rollback();
/* 112 */       throw e;
/*     */     } finally {
/* 114 */       if (c != null) {
/* 115 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static UploadPj createUploadedPjRetour(String iddossier, String iduser, HashMap<String, String> listeVal, Iterator<Map.Entry> it, String nomtable, String nomprocedure, String mere) throws Exception {
/* 121 */     Connection c = null;
/*     */     try {
/* 123 */       c = (new UtilDB()).GetConn();
/* 124 */       c.setAutoCommit(false);
/* 125 */       UploadPj fichier = null;
/* 126 */       while (it.hasNext()) {
/* 127 */         Map.Entry item = it.next();
/* 128 */         String key = item.getKey().toString();
/* 129 */         String value = item.getValue().toString();
/* 130 */         String valI = value.substring(8, value.length());
/* 131 */         String libelle = listeVal.get("libelle" + valI);
/* 132 */         fichier = new UploadPj(nomtable, nomprocedure, "FLE", libelle, key, mere);
/* 133 */         fichier.construirePK(c);
/* 134 */         fichier.insertToTableWithHisto(iduser, c);
/*     */       } 
/* 136 */       c.commit();
/* 137 */       return fichier;
/* 138 */     } catch (Exception e) {
/* 139 */       e.printStackTrace();
/* 140 */       throw e;
/*     */     } finally {
/* 142 */       if (c != null)
/* 143 */         c.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\service\UploadService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */