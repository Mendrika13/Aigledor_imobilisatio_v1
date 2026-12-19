/*     */ package bean;
/*     */ 
/*     */ import constante.ConstanteEtat;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Statement;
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
/*     */ public abstract class ClassFille
/*     */   extends ClassEtat
/*     */ {
/*     */   private String liaisonMere;
/*     */   private ClassMere mere;
/*     */   static String nomClasseMere;
/*     */   
/*     */   public Object validerObjectBatch(String u, Statement st) throws Exception {
/*  29 */     return null;
/*     */   }
/*     */   
/*     */   public Object validerObject(String u, Connection c) throws Exception {
/*  33 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNomClasseMere() {
/*  41 */     return nomClasseMere;
/*     */   }
/*     */   
/*     */   public void setNomClasseMere(String nomClasseMer) throws Exception {
/*  45 */     nomClasseMere = nomClasseMer;
/*     */   }
/*     */   
/*     */   public boolean getEstIndexable() {
/*  49 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLiaisonMere() {
/*  57 */     return this.liaisonMere;
/*     */   }
/*     */   
/*     */   public void setLiaisonMere(String liaisonMere) {
/*  61 */     this.liaisonMere = liaisonMere;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassMere getMere() {
/*  69 */     return this.mere;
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
/*     */   public ClassMere findMere(String nomTable, Connection c) throws Exception {
/*  81 */     boolean estOuvert = false;
/*     */     
/*     */     try {
/*  84 */       if (c == null) {
/*     */         
/*  86 */         c = (new UtilDB()).GetConn();
/*  87 */         estOuvert = true;
/*     */       } 
/*  89 */       ClassMere crt = (ClassMere)Class.forName(getNomClasseMere()).newInstance();
/*  90 */       if (nomTable != null && nomTable.compareToIgnoreCase("") != 0) crt.setNomTable(nomTable); 
/*  91 */       crt.setValChamp(getAttributIDName(), getValInsert(getLiaisonMere()));
/*  92 */       ClassMere[] valiny = (ClassMere[])CGenUtil.rechercher(crt, null, null, c, "");
/*  93 */       if (valiny.length > 0) {
/*     */         
/*  95 */         setMere(valiny[0]);
/*  96 */         return valiny[0];
/*     */       } 
/*  98 */       return null;
/*     */     }
/* 100 */     catch (Exception e) {
/*     */       
/* 102 */       throw e;
/*     */     }
/*     */     finally {
/*     */       
/* 106 */       if (estOuvert == true && c != null) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void controlerDelete(Connection c) throws Exception {
/* 116 */     controlerUpdate(c);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void controlerUpdate(Connection c) throws Exception {
/* 124 */     ClassMere m = findMere((String)null, c);
/* 125 */     if (m.getEtat() >= ConstanteEtat.getEtatValider()) throw new Exception("Objet mere deja valide"); 
/*     */   }
/*     */   public void setMere(ClassMere mere) {
/* 128 */     this.mere = mere;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassFille.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */