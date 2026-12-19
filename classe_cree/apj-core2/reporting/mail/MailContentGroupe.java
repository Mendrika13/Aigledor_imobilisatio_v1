/*     */ package reporting.mail;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Map;
/*     */ import java.util.TreeSet;
/*     */ import reporting.utilitaire.UtilitaireCR;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MailContentGroupe
/*     */   extends MailContent
/*     */ {
/*     */   private String[] sommeDefaut;
/*     */   private String[] colDefaut;
/*     */   private String[] colGrCol;
/*     */   private String[] explications;
/*  23 */   private LinkedHashSet<String> colDefautSet = new LinkedHashSet<>();
/*  24 */   private TreeSet<String> colGrColSet = new TreeSet<>();
/*  25 */   private Map<String, Map<String, Double[]>> map = new LinkedHashMap<>();
/*  26 */   private Map<String, Double[]> totauxColonnes = (Map)new LinkedHashMap<>();
/*     */ 
/*     */   
/*     */   private ClassMAPTable[] data;
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getSommeDefaut() {
/*  34 */     return this.sommeDefaut;
/*     */   }
/*     */   
/*     */   public void setSommeDefaut(String[] sommeDefaut) {
/*  38 */     this.sommeDefaut = sommeDefaut;
/*     */   }
/*     */   
/*     */   public String[] getColDefaut() {
/*  42 */     return this.colDefaut;
/*     */   }
/*     */   
/*     */   public void setColDefaut(String[] colDefaut) {
/*  46 */     this.colDefaut = colDefaut;
/*     */   }
/*     */   
/*     */   public String[] getColGrCol() {
/*  50 */     return this.colGrCol;
/*     */   }
/*     */   
/*     */   public void setColGrCol(String[] colGrCol) {
/*  54 */     this.colGrCol = colGrCol;
/*     */   }
/*     */   
/*     */   public String[] getExplications() {
/*  58 */     return this.explications;
/*     */   }
/*     */   
/*     */   public void setExplications(String[] explications) {
/*  62 */     this.explications = explications;
/*     */   }
/*     */   
/*     */   public void cleanAttributes() {
/*  66 */     this.colDefautSet.clear();
/*  67 */     this.colGrColSet.clear();
/*  68 */     this.map.clear();
/*  69 */     this.totauxColonnes.clear();
/*  70 */     this.data = new ClassMAPTable[0];
/*     */   }
/*     */   
/*     */   public void genererMailContentData(Connection c, String aWhere) throws Exception {
/*  74 */     cleanAttributes();
/*     */     
/*  76 */     ClassMAPTable mapping = getMapping();
/*  77 */     if (getRequeteSql() != null && !getRequeteSql().equals("")) {
/*  78 */       String requete = getRequeteSql().replace("{filtre date}", aWhere);
/*  79 */       setRequeteSql(requete);
/*  80 */       this.data = (ClassMAPTable[])CGenUtil.rechercher(mapping, getRequeteSql(), c);
/*     */     } else {
/*  82 */       this.data = (ClassMAPTable[])CGenUtil.rechercher(mapping, null, null, c, aWhere);
/*     */     } 
/*     */     
/*  85 */     if (this.data == null || this.data.length == 0)
/*     */       return; 
/*  87 */     boolean hasColDefaut = (this.colDefaut != null && this.colDefaut.length > 0);
/*  88 */     boolean hasColGrCol = (this.colGrCol != null && this.colGrCol.length > 0);
/*     */     
/*  90 */     if (!hasColDefaut) this.colDefautSet.add("Total");
/*     */     
/*  92 */     for (ClassMAPTable h : this.data) {
/*  93 */       Object colDefautVal = hasColDefaut ? UtilitaireCR.mappingAttributContent(h, this.colDefaut[0]) : "Total";
/*  94 */       Object colGrColVal = hasColGrCol ? UtilitaireCR.mappingAttributContent(h, this.colGrCol[0]) : "Total";
/*     */       
/*  96 */       if (colDefautVal != null) this.colDefautSet.add((String)colDefautVal); 
/*  97 */       if (colGrColVal != null) this.colGrColSet.add((String)colGrColVal);
/*     */     
/*     */     } 
/* 100 */     for (String grCol : this.colGrColSet) {
/* 101 */       this.map.put(grCol, (Map)new LinkedHashMap<>());
/*     */     }
/* 103 */     for (String defaut : this.colDefautSet) {
/* 104 */       this.totauxColonnes.put(defaut, UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/*     */     }
/*     */     
/* 107 */     for (ClassMAPTable h : this.data) {
/* 108 */       Object colDefautVal = hasColDefaut ? UtilitaireCR.mappingAttributContent(h, this.colDefaut[0]) : "Total";
/* 109 */       Object colGrColVal = hasColGrCol ? UtilitaireCR.mappingAttributContent(h, this.colGrCol[0]) : "Total";
/*     */       
/* 111 */       if (colDefautVal != null && colGrColVal != null) {
/* 112 */         String colDefaut = (String)colDefautVal;
/* 113 */         String colGrCol = (String)colGrColVal;
/*     */         
/* 115 */         Double[] cellule = ((Map<String, Double[]>)this.map.get(colGrCol)).computeIfAbsent(colDefaut, k -> UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/* 116 */         Double[] totCol = this.totauxColonnes.get(colDefaut);
/*     */         
/* 118 */         for (int i = 0; i < this.sommeDefaut.length; i++) {
/* 119 */           double valeur = ((Number)UtilitaireCR.mappingAttributContent(h, this.sommeDefaut[i])).doubleValue();
/* 120 */           Double[] arrayOfDouble = cellule; int j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + valeur); Double.valueOf(arrayOfDouble[j].doubleValue() + valeur);
/* 121 */           arrayOfDouble = totCol; j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + valeur); Double.valueOf(arrayOfDouble[j].doubleValue() + valeur);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void genererMailContentData(int nature, Date daty, Connection c) throws Exception {
/* 127 */     cleanAttributes();
/*     */     
/* 129 */     String aWhere = "";
/* 130 */     aWhere = aWhere + genererAWhere(nature, daty);
/* 131 */     ClassMAPTable mapping = getMapping();
/* 132 */     if (getRequeteSql() != null && !getRequeteSql().equals("")) {
/* 133 */       String requete = getRequeteSql().replace("{filtre date}", aWhere);
/* 134 */       setRequeteSql(requete);
/* 135 */       this.data = (ClassMAPTable[])CGenUtil.rechercher(mapping, getRequeteSql(), c);
/*     */     } else {
/* 137 */       this.data = (ClassMAPTable[])CGenUtil.rechercher(mapping, null, null, c, aWhere);
/*     */     } 
/*     */     
/* 140 */     if (this.data == null || this.data.length == 0)
/*     */       return; 
/* 142 */     boolean hasColDefaut = (this.colDefaut != null && this.colDefaut.length > 0);
/* 143 */     boolean hasColGrCol = (this.colGrCol != null && this.colGrCol.length > 0);
/*     */     
/* 145 */     if (!hasColDefaut) this.colDefautSet.add("Total");
/*     */     
/* 147 */     for (ClassMAPTable h : this.data) {
/* 148 */       Object colDefautVal = hasColDefaut ? UtilitaireCR.mappingAttributContent(h, this.colDefaut[0]) : "Total";
/* 149 */       Object colGrColVal = hasColGrCol ? UtilitaireCR.mappingAttributContent(h, this.colGrCol[0]) : "Total";
/*     */       
/* 151 */       if (colDefautVal != null) this.colDefautSet.add((String)colDefautVal); 
/* 152 */       if (colGrColVal != null) this.colGrColSet.add((String)colGrColVal);
/*     */     
/*     */     } 
/* 155 */     for (String grCol : this.colGrColSet) {
/* 156 */       this.map.put(grCol, (Map)new LinkedHashMap<>());
/*     */     }
/* 158 */     for (String defaut : this.colDefautSet) {
/* 159 */       this.totauxColonnes.put(defaut, UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/*     */     }
/*     */     
/* 162 */     for (ClassMAPTable h : this.data) {
/* 163 */       Object colDefautVal = hasColDefaut ? UtilitaireCR.mappingAttributContent(h, this.colDefaut[0]) : "Total";
/* 164 */       Object colGrColVal = hasColGrCol ? UtilitaireCR.mappingAttributContent(h, this.colGrCol[0]) : "Total";
/*     */       
/* 166 */       if (colDefautVal != null && colGrColVal != null) {
/* 167 */         String colDefaut = (String)colDefautVal;
/* 168 */         String colGrCol = (String)colGrColVal;
/*     */         
/* 170 */         Double[] cellule = ((Map<String, Double[]>)this.map.get(colGrCol)).computeIfAbsent(colDefaut, k -> UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/* 171 */         Double[] totCol = this.totauxColonnes.get(colDefaut);
/*     */         
/* 173 */         for (int i = 0; i < this.sommeDefaut.length; i++) {
/* 174 */           double valeur = ((Number)UtilitaireCR.mappingAttributContent(h, this.sommeDefaut[i])).doubleValue();
/* 175 */           Double[] arrayOfDouble = cellule; int j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + valeur); Double.valueOf(arrayOfDouble[j].doubleValue() + valeur);
/* 176 */           arrayOfDouble = totCol; j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + valeur); Double.valueOf(arrayOfDouble[j].doubleValue() + valeur);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public String genererMailContentHtml() throws Exception {
/* 182 */     StringBuilder sb = new StringBuilder();
/* 183 */     sb.append("<h3>").append(getTitre()).append("</h3>");
/*     */     
/* 185 */     if (getParagraphe() != null && !getParagraphe().equals("")) {
/* 186 */       sb.append("<p>").append(getParagraphe()).append("</p>");
/*     */     }
/*     */     
/* 189 */     if (getExplications() != null && (getExplications()).length > 0) {
/* 190 */       sb.append("<ul>\n");
/* 191 */       for (String explication : getExplications()) {
/* 192 */         sb.append("  <li>").append(explication).append("</li>\n");
/*     */       }
/* 194 */       sb.append("</ul>\n");
/*     */     } 
/*     */     
/* 197 */     if (this.colGrColSet.isEmpty() && this.colDefautSet.isEmpty()) {
/* 198 */       sb.append("<p>Aucune donnees disponible</p>");
/* 199 */       return sb.toString();
/*     */     } 
/*     */     
/* 202 */     if (getColSomme() != null) {
/* 203 */       sb.append(UtilitaireCR.sommeTable(this.data, getColSomme()));
/*     */     }
/*     */     
/* 206 */     boolean hasColDefaut = (this.colDefaut != null && this.colDefaut.length > 0);
/* 207 */     boolean hasColGrCol = (this.colGrCol != null && this.colGrCol.length > 0);
/*     */     
/* 209 */     sb.append("<table>\n");
/* 210 */     sb.append("  <thead><tr>\n");
/*     */     
/* 212 */     if (hasColGrCol) sb.append("    <th>-</th>\n");
/*     */     
/* 214 */     if (hasColDefaut) {
/* 215 */       for (String colDefaut : this.colDefautSet) {
/* 216 */         sb.append("    <th>").append(colDefaut).append("</th>\n");
/*     */       }
/*     */     }
/* 219 */     sb.append("    <th>Total</th>\n");
/*     */     
/* 221 */     sb.append("  </tr></thead>\n");
/* 222 */     sb.append("  <tbody>\n");
/*     */     
/* 224 */     Double[] totalGeneral = UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length);
/*     */     
/* 226 */     if (hasColGrCol) {
/* 227 */       for (String grCol : this.colGrColSet) {
/* 228 */         sb.append("  <tr>\n");
/* 229 */         sb.append("    <td class=\"col-libelle\"><b>").append(grCol).append("</b></td>\n");
/* 230 */         Double[] totalLigne = UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length);
/*     */         
/* 232 */         if (hasColDefaut) {
/* 233 */           for (String defaut : this.colDefautSet) {
/* 234 */             Double[] val = (Double[])((Map)this.map.get(grCol)).getOrDefault(defaut, UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/* 235 */             boolean vide = true;
/* 236 */             for (int i = 0; i < val.length; i++) {
/* 237 */               Double[] arrayOfDouble = totalLigne; int j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue());
/* 238 */               arrayOfDouble = totalGeneral; j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue());
/* 239 */               if (val[i].doubleValue() != 0.0D) vide = false; 
/*     */             } 
/* 241 */             sb.append("    <td>").append(vide ? "-" : UtilitaireCR.totalContent(val)).append("</td>\n");
/*     */           } 
/*     */         } else {
/* 244 */           Double[] val = (Double[])((Map)this.map.get(grCol)).getOrDefault("Total", UtilitaireCR.emptyDoubleTable(this.sommeDefaut.length));
/* 245 */           for (int i = 0; i < val.length; i++) {
/* 246 */             Double[] arrayOfDouble = totalLigne; int j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue());
/* 247 */             arrayOfDouble = totalGeneral; j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue());
/*     */           } 
/*     */         } 
/*     */         
/* 251 */         sb.append("    <td>").append(UtilitaireCR.totalContent(totalLigne)).append("</td>\n");
/* 252 */         sb.append("  </tr>\n");
/*     */       } 
/*     */       
/* 255 */       sb.append("  <tr>\n");
/* 256 */       sb.append("    <td class=\"col-libelle\">Total</td>\n");
/* 257 */       if (hasColDefaut) {
/* 258 */         for (String defaut : this.colDefautSet) {
/* 259 */           sb.append("    <td>").append(UtilitaireCR.totalContent(this.totauxColonnes.get(defaut))).append("</td>\n");
/*     */         }
/*     */       }
/* 262 */       sb.append("    <td>").append(UtilitaireCR.totalContent(totalGeneral)).append("</td>\n");
/* 263 */       sb.append("  </tr>\n");
/*     */     } else {
/*     */       
/* 266 */       sb.append("  <tr>\n");
/* 267 */       if (hasColDefaut) {
/* 268 */         for (String defaut : this.colDefautSet) {
/* 269 */           Double[] val = this.totauxColonnes.get(defaut);
/* 270 */           for (int i = 0; i < val.length; ) { Double[] arrayOfDouble = totalGeneral; int j = i; arrayOfDouble[j] = Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); Double.valueOf(arrayOfDouble[j].doubleValue() + val[i].doubleValue()); i++; }
/* 271 */            sb.append("    <td>").append(UtilitaireCR.totalContent(val)).append("</td>\n");
/*     */         } 
/*     */       }
/* 274 */       sb.append("    <td>").append(UtilitaireCR.totalContent(totalGeneral)).append("</td>\n");
/* 275 */       sb.append("  </tr>\n");
/*     */     } 
/*     */     
/* 278 */     sb.append("  </tbody>\n</table>");
/* 279 */     return sb.toString();
/*     */   }
/*     */   
/*     */   public String genererMailContentGroupe(int nature, Date daty, Connection c) throws Exception {
/* 283 */     if (c == null) {
/* 284 */       c = (new UtilDB()).GetConn();
/*     */     }
/* 286 */     genererMailContentData(nature, daty, c);
/* 287 */     String message = genererMailContentHtml();
/* 288 */     return message;
/*     */   }
/*     */   
/*     */   public String genererMailContentGroupeAWhere(Connection c, String aWhere) throws Exception {
/* 292 */     if (c == null) {
/* 293 */       c = (new UtilDB()).GetConn();
/*     */     }
/* 295 */     genererMailContentData(c, aWhere);
/* 296 */     String message = genererMailContentHtml();
/* 297 */     return message;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\MailContentGroupe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */