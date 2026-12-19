/*     */ package bean;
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
/*     */ public class TypeObjet
/*     */   extends ClassMAPTable
/*     */ {
/*     */   public String val;
/*     */   public String desce;
/*     */   public String id;
/*     */   
/*     */   public static TypeObjet[] filtrer(String id, String val, String desce, TypeObjet[] parametre) throws Exception {
/*  26 */     String[] col = { "id", "val", "desce" };
/*  27 */     String[] valeur = { id, val, desce };
/*  28 */     TypeObjet[] paramCompta = (TypeObjet[])AdminGen.find((ClassMAPTable[])parametre, col, valeur);
/*  29 */     return paramCompta;
/*     */   }
/*     */   
/*     */   public static TypeObjet getById(String id, TypeObjet[] parametre) throws Exception {
/*  33 */     String[] col = { "id" };
/*  34 */     String[] valeur = { id };
/*     */     
/*  36 */     TypeObjet[] retour = (TypeObjet[])AdminGen.find((ClassMAPTable[])parametre, col, valeur);
/*  37 */     if (retour != null) return retour[0]; 
/*  38 */     return null;
/*     */   }
/*     */   
/*     */   public TypeObjet(String nomTable, String nomProcedure, String suff, String vale, String desc) {
/*  42 */     setNomTable(nomTable);
/*  43 */     setNomProcedureSequence(nomProcedure);
/*  44 */     setIndicePk(suff);
/*  45 */     this.id = makePK();
/*  46 */     this.val = vale;
/*  47 */     setDesce(desc);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeObjet(String nomTable, String ide, String vale, String desc) {
/*  52 */     setNomTable(nomTable);
/*  53 */     this.id = ide;
/*  54 */     this.val = vale;
/*  55 */     setDesce(desc);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeObjet(String ide, String vale, String desc) {
/*  60 */     this.id = ide;
/*  61 */     this.val = vale;
/*  62 */     setDesce(desc);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TypeObjet(String nt) {
/*  70 */     setNomTable(nt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TypeObjet() {}
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  79 */     return "id";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  84 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVal(String val) {
/*  89 */     this.val = val;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal() {
/*  96 */     return this.val;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDesce(String desc) {
/* 101 */     if (desc == null) {
/* 102 */       this.desce = "-";
/*     */     } else {
/* 104 */       this.desce = desc;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getDesce() {
/* 109 */     return this.desce;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setId(String id) {
/* 114 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/* 122 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getValColLibelle() {
/* 133 */     return this.val;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TypeObjet[] get(String nom_Table) {
/*     */     try {
/* 142 */       TypeObjet to = new TypeObjet();
/* 143 */       to.setNomTable(nom_Table);
/* 144 */       TypeObjet[] liste = (TypeObjet[])CGenUtil.rechercher(to, (String[])null, (String[])null, "");
/* 145 */       return liste;
/* 146 */     } catch (Exception ex) {
/* 147 */       ex.printStackTrace();
/*     */       
/* 149 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String[] getMotCles() {
/* 154 */     return new String[] { "id", "val", "desce" };
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getValMotCles() {
/* 159 */     return new String[] { "id", "val", "desce" };
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\TypeObjet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */