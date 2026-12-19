/*     */ package reporting.mail;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import reporting.mapping.CRContent;
/*     */ import reporting.mapping.CRContentFille;
/*     */ import reporting.utilitaire.UtilitaireCR;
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
/*     */ public class MailContent
/*     */ {
/*     */   private String titre;
/*     */   private String paragraphe;
/*     */   private ClassMAPTable mapping;
/*     */   private String[] libEntete;
/*     */   private String[] libEnteteAffiche;
/*     */   private String[] colSomme;
/*     */   private String colDate;
/*     */   private int graphe;
/*     */   private int ordre;
/*     */   private String requeteSql;
/*     */   private ClassMAPTable[] dataDirect;
/*     */   
/*     */   public ClassMAPTable[] getDataDirect() {
/*  38 */     return this.dataDirect;
/*     */   }
/*     */   
/*     */   public void setDataDirect(ClassMAPTable[] dataDirect) {
/*  42 */     this.dataDirect = dataDirect;
/*     */   }
/*     */   
/*     */   public MailContent() {}
/*     */   
/*     */   public MailContent(ClassMAPTable mapping, String titre, String paragraphe, String colDate) {
/*  48 */     this.titre = titre;
/*  49 */     this.paragraphe = paragraphe;
/*  50 */     this.mapping = mapping;
/*  51 */     this.colDate = colDate;
/*     */   }
/*     */   
/*     */   public MailContent(ClassMAPTable mapping, String titre, String[] libEntete) {
/*  55 */     this.titre = titre;
/*  56 */     this.mapping = mapping;
/*  57 */     this.libEntete = libEntete;
/*     */   }
/*     */   
/*     */   public MailContent(ClassMAPTable mapping, String titre, String[] libEntete, String[] libEnteteAffiche) {
/*  61 */     this.titre = titre;
/*  62 */     this.mapping = mapping;
/*  63 */     this.libEntete = libEntete;
/*  64 */     this.libEnteteAffiche = libEnteteAffiche;
/*     */   }
/*     */   
/*     */   public String getTitre() {
/*  68 */     return this.titre;
/*     */   }
/*     */   
/*     */   public void setTitre(String titre) {
/*  72 */     this.titre = titre;
/*     */   }
/*     */   
/*     */   public String getParagraphe() {
/*  76 */     return this.paragraphe;
/*     */   }
/*     */   
/*     */   public void setParagraphe(String paragraphe) {
/*  80 */     this.paragraphe = paragraphe;
/*     */   }
/*     */   
/*     */   public ClassMAPTable getMapping() {
/*  84 */     return this.mapping;
/*     */   }
/*     */   
/*     */   public void setMapping(ClassMAPTable mapping) {
/*  88 */     this.mapping = mapping;
/*     */   }
/*     */   
/*     */   public String[] getLibEntete() {
/*  92 */     return this.libEntete;
/*     */   }
/*     */   
/*     */   public void setLibEntete(String[] libEntete) {
/*  96 */     this.libEntete = libEntete;
/*     */   }
/*     */   
/*     */   public String[] getLibEnteteAffiche() {
/* 100 */     return this.libEnteteAffiche;
/*     */   }
/*     */   
/*     */   public void setLibEnteteAffiche(String[] libEnteteAffiche) {
/* 104 */     this.libEnteteAffiche = libEnteteAffiche;
/*     */   }
/*     */   
/*     */   public String[] getColSomme() {
/* 108 */     return this.colSomme;
/*     */   }
/*     */   
/*     */   public void setColSomme(String[] colSomme) {
/* 112 */     this.colSomme = colSomme;
/*     */   }
/*     */   
/*     */   public String getColDate() {
/* 116 */     return this.colDate;
/*     */   }
/*     */   
/*     */   public void setColDate(String colDate) {
/* 120 */     this.colDate = colDate;
/*     */   }
/*     */   
/*     */   public int getGraphe() {
/* 124 */     return this.graphe;
/*     */   }
/*     */   
/*     */   public void setGraphe(int graphe) {
/* 128 */     this.graphe = graphe;
/*     */   }
/*     */   
/*     */   public int getOrdre() {
/* 132 */     return this.ordre;
/*     */   }
/*     */   
/*     */   public void setOrdre(int ordre) {
/* 136 */     this.ordre = ordre;
/*     */   }
/*     */   
/*     */   public String getRequeteSql() {
/* 140 */     return this.requeteSql;
/*     */   }
/*     */   
/*     */   public void setRequeteSql(String requeteSql) {
/* 144 */     this.requeteSql = requeteSql;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MailContent transformerCRtoMail(CRContent crContent, Connection c) throws Exception {
/* 149 */     if (c == null) {
/* 150 */       c = (new UtilDB()).GetConn();
/*     */     }
/*     */     
/* 153 */     MailContent mailContent = new MailContent();
/*     */     
/* 155 */     mailContent.setTitre(crContent.getTitre());
/*     */     
/* 157 */     mailContent.setParagraphe(crContent.getParagraphe());
/*     */ 
/*     */     
/* 160 */     String classe = crContent.getMapping();
/* 161 */     ClassMAPTable map = (ClassMAPTable)Class.forName(classe).newInstance();
/* 162 */     map.setNomTable(crContent.getVue());
/*     */     
/* 164 */     mailContent.setMapping(map);
/*     */     
/* 166 */     transformerFilleToMail(mailContent, crContent, c);
/*     */     
/* 168 */     mailContent.setGraphe(crContent.getGraphe());
/* 169 */     mailContent.setOrdre(crContent.getOrdre());
/* 170 */     mailContent.setRequeteSql(crContent.getRequeteSql());
/*     */     
/* 172 */     return mailContent;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void transformerFilleToMail(MailContent mailContent, CRContent crContent, Connection c) throws Exception {
/* 177 */     if (c == null) {
/* 178 */       c = (new UtilDB()).GetConn();
/*     */     }
/*     */     
/* 181 */     CRContentFille[] crContentFilles = (CRContentFille[])crContent.getFille("CRCONTENTFILLE", c, "");
/*     */     
/* 183 */     List<String> libEnteteList = new ArrayList<>();
/* 184 */     List<String> libEnteteAfficherList = new ArrayList<>();
/* 185 */     List<String> colSommeList = new ArrayList<>();
/* 186 */     String colDate = "";
/*     */     
/* 188 */     String temp = "";
/* 189 */     for (int i = 0; i < crContentFilles.length; i++) {
/* 190 */       if (!crContentFilles[i].getLibEntete().equals("")) {
/* 191 */         temp = crContentFilles[i].getLibEntete();
/*     */         
/* 193 */         libEnteteList.add(temp);
/*     */         
/* 195 */         if (crContentFilles[i].getColSomme() == 1) {
/* 196 */           colSommeList.add(crContentFilles[i].getLibEntete());
/*     */         }
/*     */         
/* 199 */         if (crContentFilles[i].getColDate() == 1) {
/* 200 */           colDate = temp;
/*     */         }
/*     */         
/* 203 */         if (crContentFilles[i].getLibEnteteAfficher() != null && !crContentFilles[i].getLibEnteteAfficher().equals("")) {
/* 204 */           temp = crContentFilles[i].getLibEnteteAfficher();
/*     */         }
/* 206 */         libEnteteAfficherList.add(temp);
/*     */       } 
/*     */     } 
/*     */     
/* 210 */     String[] libEntete = libEnteteList.<String>toArray(new String[0]);
/* 211 */     String[] libEnteteAffiche = libEnteteAfficherList.<String>toArray(new String[0]);
/* 212 */     String[] colSomme = colSommeList.<String>toArray(new String[0]);
/*     */     
/* 214 */     mailContent.setLibEntete(libEntete);
/* 215 */     mailContent.setLibEnteteAffiche(libEnteteAffiche);
/* 216 */     mailContent.setColSomme(colSomme);
/* 217 */     mailContent.setColDate(colDate);
/*     */   }
/*     */   
/*     */   public String genererAWhere(int nature, Date daty) throws Exception {
/* 221 */     if (getColDate() == null || getColDate().equals("")) {
/* 222 */       return "";
/*     */     }
/*     */     
/* 225 */     String aWhere = " and " + getColDate();
/* 226 */     if (nature == 1) {
/* 227 */       aWhere = aWhere + " = " + UtilitaireCR.dateRequete(daty);
/* 228 */     } else if (nature == 2) {
/* 229 */       Date semaineDerniere = UtilitaireCR.dateSemaineDerniere(daty);
/* 230 */       aWhere = aWhere + " > " + UtilitaireCR.dateRequete(semaineDerniere) + "" + aWhere + " <= " + UtilitaireCR.dateRequete(daty);
/*     */     } else {
/* 232 */       Date moisDernier = UtilitaireCR.dateMoisDernier(daty);
/* 233 */       aWhere = aWhere + " > " + UtilitaireCR.dateRequete(moisDernier) + "" + aWhere + " <= " + UtilitaireCR.dateRequete(daty);
/*     */     } 
/*     */     
/* 236 */     aWhere = aWhere + " order by " + getColDate() + " asc";
/* 237 */     return aWhere;
/*     */   }
/*     */   
/*     */   public String genererMailContent(int nature, Date daty, Connection c) throws Exception {
/*     */     ClassMAPTable[] mappings;
/* 242 */     if (c == null) {
/* 243 */       c = (new UtilDB()).GetConn();
/*     */     }
/*     */     
/* 246 */     String aWhere = "";
/* 247 */     aWhere = aWhere + genererAWhere(nature, daty);
/*     */     
/* 249 */     ClassMAPTable mapping = getMapping();
/*     */     
/* 251 */     if (getDataDirect() != null) {
/* 252 */       mappings = getDataDirect();
/*     */     }
/* 254 */     else if (getRequeteSql() != null && !getRequeteSql().equals("")) {
/* 255 */       String requete = getRequeteSql().replace("{filtre date}", aWhere);
/* 256 */       setRequeteSql(requete);
/* 257 */       mappings = (ClassMAPTable[])CGenUtil.rechercher(mapping, getRequeteSql(), c);
/*     */     } else {
/* 259 */       mappings = (ClassMAPTable[])CGenUtil.rechercher(mapping, null, null, c, aWhere);
/*     */     } 
/*     */ 
/*     */     
/* 263 */     String contenus = "<div class=\"crcontent\">";
/* 264 */     contenus = contenus + "<h3>" + getTitre() + "</h3>";
/*     */ 
/*     */     
/* 267 */     if (getParagraphe() != null && !getParagraphe().equals("")) {
/* 268 */       contenus = contenus + "<p>" + getParagraphe() + "</p>";
/*     */     }
/*     */     
/* 271 */     if (getColSomme() != null) {
/* 272 */       contenus = contenus + UtilitaireCR.sommeTable(mappings, getColSomme());
/*     */     }
/*     */     
/* 275 */     String header = UtilitaireCR.tableHeader(getLibEntete());
/* 276 */     if (getLibEnteteAffiche() != null && (getLibEnteteAffiche()).length != 0) {
/* 277 */       header = UtilitaireCR.tableHeader(getLibEnteteAffiche());
/*     */     }
/*     */     
/* 280 */     contenus = contenus + header;
/*     */     
/* 282 */     contenus = contenus + UtilitaireCR.tableContent(mappings, getLibEntete());
/*     */     
/* 284 */     contenus = contenus + "</div>";
/* 285 */     contenus = contenus + "<br></br>";
/*     */     
/* 287 */     return contenus;
/*     */   }
/*     */   
/*     */   public String genererMailContent(Connection c, String aWhere) throws Exception {
/*     */     ClassMAPTable[] mappings;
/* 292 */     if (c == null) {
/* 293 */       c = (new UtilDB()).GetConn();
/*     */     }
/*     */     
/* 296 */     ClassMAPTable mapping = getMapping();
/*     */ 
/*     */     
/* 299 */     if (getDataDirect() != null) {
/* 300 */       mappings = getDataDirect();
/*     */     }
/* 302 */     else if (getRequeteSql() != null && !getRequeteSql().equals("")) {
/* 303 */       String requete = getRequeteSql().replace("{filtre date}", aWhere);
/* 304 */       setRequeteSql(requete);
/* 305 */       mappings = (ClassMAPTable[])CGenUtil.rechercher(mapping, getRequeteSql(), c);
/*     */     } else {
/* 307 */       mappings = (ClassMAPTable[])CGenUtil.rechercher(mapping, null, null, c, aWhere);
/*     */     } 
/*     */ 
/*     */     
/* 311 */     String contenus = "<div class=\"crcontent\">";
/* 312 */     contenus = contenus + "<h3>" + getTitre() + "</h3>";
/*     */ 
/*     */     
/* 315 */     if (getParagraphe() != null && !getParagraphe().equals("")) {
/* 316 */       contenus = contenus + "<p>" + getParagraphe() + "</p>";
/*     */     }
/*     */     
/* 319 */     if (getColSomme() != null) {
/* 320 */       contenus = contenus + UtilitaireCR.sommeTable(mappings, getColSomme());
/*     */     }
/*     */     
/* 323 */     String header = UtilitaireCR.tableHeader(getLibEntete());
/* 324 */     if (getLibEnteteAffiche() != null && (getLibEnteteAffiche()).length != 0) {
/* 325 */       header = UtilitaireCR.tableHeader(getLibEnteteAffiche());
/*     */     }
/*     */     
/* 328 */     contenus = contenus + header;
/*     */     
/* 330 */     contenus = contenus + UtilitaireCR.tableContent(mappings, getLibEntete());
/*     */     
/* 332 */     contenus = contenus + "</div>";
/* 333 */     contenus = contenus + "<br></br>";
/*     */     
/* 335 */     return contenus;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mail\MailContent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */