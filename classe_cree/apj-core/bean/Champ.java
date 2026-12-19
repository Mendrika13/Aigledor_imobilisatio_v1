/*     */ package bean;
/*     */ 
/*     */ import java.lang.reflect.Field;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Champ
/*     */ {
/*     */   String nomColonne;
/*     */   String type;
/*     */   String typeJava;
/*     */   int size;
/*     */   int precision;
/*     */   Field nomClasse;
/*     */   
/*     */   public Champ(Field f) {
/*  17 */     this.nomClasse = f;
/*  18 */     this.nomColonne = f.getName();
/*  19 */     this.typeJava = f.getType().getName();
/*  20 */     this.size = 10;
/*  21 */     javaToSql();
/*     */   }
/*     */   
/*     */   public Champ(Field f, int precision) {
/*  25 */     this.nomClasse = f;
/*  26 */     this.nomColonne = f.getName();
/*  27 */     this.typeJava = f.getType().getName();
/*  28 */     this.size = 10;
/*  29 */     setPrecision(precision);
/*  30 */     javaToSql();
/*     */   }
/*     */ 
/*     */   
/*     */   public Field getField() {
/*  35 */     return null;
/*     */   }
/*     */   
/*     */   public Champ(String nomCol, String typ, int val) {
/*  39 */     this.nomColonne = nomCol;
/*  40 */     this.type = typ;
/*  41 */     this.size = val;
/*  42 */     sqlToJava();
/*     */   }
/*     */   
/*     */   public Champ(String nomCol, String typ, int val, int precis) {
/*  46 */     this.nomColonne = nomCol;
/*  47 */     this.type = typ;
/*  48 */     this.size = val;
/*  49 */     setPrecision(precis);
/*  50 */     sqlToJava();
/*     */   }
/*     */   
/*     */   public Champ(String nomCol, String typ) {
/*  54 */     this.nomColonne = nomCol;
/*  55 */     this.type = typ;
/*     */   }
/*     */   
/*     */   public Field toField() throws Exception {
/*  59 */     return this.nomClasse;
/*     */   }
/*     */   
/*     */   public static Field[] toField(Champ[] lchamp) throws Exception {
/*  63 */     Field[] retour = new Field[lchamp.length];
/*  64 */     for (int i = 0; i < lchamp.length; i++)
/*     */     {
/*  66 */       retour[i] = lchamp[i].toField();
/*     */     }
/*  68 */     return retour;
/*     */   }
/*     */   
/*     */   public String getNomColonne() {
/*  72 */     return this.nomColonne;
/*     */   }
/*     */   
/*     */   public String getTypeColonne() {
/*  76 */     return this.type;
/*     */   }
/*     */   
/*     */   public String getTypeJava() {
/*  80 */     return this.typeJava;
/*     */   }
/*     */   
/*     */   public int getSize() {
/*  84 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sqlToJava() {
/*  90 */     if (this.type.compareToIgnoreCase("character varying") == 0 || this.type.compareToIgnoreCase("char") == 0 || this.type.compareToIgnoreCase("varchar2") == 0) {
/*  91 */       this.typeJava = "java.lang.String";
/*     */     }
/*  93 */     if (this.type.compareToIgnoreCase("geometry") == 0) {
/*  94 */       this.typeJava = "org.postgis.PGgeometry";
/*     */     }
/*  96 */     if (this.type.compareToIgnoreCase("Number") == 0 && this.precision == 0 && this.size < 10) {
/*  97 */       this.typeJava = "int";
/*     */     }
/*  99 */     if (this.type.compareToIgnoreCase("Number") == 0 && this.precision >= 0 && this.size >= 10) {
/* 100 */       this.typeJava = "double";
/*     */     }
/* 102 */     if (this.type.compareToIgnoreCase("Number") == 0 && (this.precision >= 0 || this.size >= 10)) {
/* 103 */       this.typeJava = "double";
/*     */     }
/* 105 */     if (this.type.compareToIgnoreCase("Long") == 0) {
/* 106 */       this.typeJava = "double";
/*     */     }
/* 108 */     if (this.type.compareToIgnoreCase("Date") == 0) {
/* 109 */       this.typeJava = "java.sql.Date";
/*     */     }
/* 111 */     if (this.type.compareToIgnoreCase("blob") == 0) {
/* 112 */       this.typeJava = "java.io.InputStream";
/*     */     }
/* 114 */     if (this.type.contains("timestamp")) {
/* 115 */       this.typeJava = "java.sql.Timestamp";
/*     */     }
/* 117 */     if (this.type.contains("Time")) {
/* 118 */       this.typeJava = "java.sql.Time";
/*     */     }
/* 120 */     if (this.type.compareToIgnoreCase("Number") == 0 && (this.precision >= 0 || this.size >= 10)) {
/* 121 */       this.typeJava = "double";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void javaToSql() {
/* 129 */     if (this.typeJava.compareToIgnoreCase("java.lang.String") == 0 || this.typeJava.compareToIgnoreCase("char") == 0) {
/* 130 */       this.type = "Varchar2";
/*     */     }
/* 132 */     if (this.typeJava.compareToIgnoreCase("int") == 0 || this.typeJava.compareToIgnoreCase("float") == 0 || this.typeJava.compareToIgnoreCase("Double") == 0) {
/* 133 */       this.type = "Number";
/*     */     }
/* 135 */     if (this.typeJava.compareToIgnoreCase("java.sql.Date") == 0) {
/* 136 */       this.type = "Date";
/*     */     }
/* 138 */     if (this.typeJava.compareToIgnoreCase("java.sql.Time") == 0) {
/* 139 */       this.type = "Time";
/*     */     }
/* 141 */     if (this.typeJava.compareToIgnoreCase("java.io.InputStream") == 0) {
/* 142 */       this.type = "blob";
/*     */     }
/* 144 */     if (this.typeJava.compareToIgnoreCase("java.sql.Timestamp") == 0) {
/* 145 */       this.type = "Timestamp(6)";
/*     */     }
/* 147 */     if (this.typeJava.compareToIgnoreCase("org.postgis.PGgeometry") == 0) {
/* 148 */       this.type = "geometry";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPrecision() {
/* 155 */     return this.precision;
/*     */   }
/*     */   
/*     */   public void setPrecision(int precision) {
/* 159 */     this.precision = precision;
/*     */   }
/*     */   
/*     */   public Field getNomClasse() {
/* 163 */     return this.nomClasse;
/*     */   }
/*     */   
/*     */   public void setNomClasse(Field nomClasse) {
/* 167 */     this.nomClasse = nomClasse;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 171 */     return getNomColonne();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLibelleAfficheAnnotation() {
/* 182 */     if (getNomClasse() != null) {
/* 183 */       LibelleAffichage annotation = getNomClasse().<LibelleAffichage>getAnnotation(LibelleAffichage.class);
/* 184 */       if (annotation != null && annotation.value() != null && !annotation.value().trim().isEmpty()) {
/* 185 */         return annotation.value();
/*     */       }
/*     */     } 
/* 188 */     return getNomColonne();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\Champ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */