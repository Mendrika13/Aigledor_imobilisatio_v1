/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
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
/*     */ public class Process
/*     */   extends ClassMAPTable
/*     */ {
/*     */   String acteur;
/*     */   private String idHistorique;
/*     */   private Date dateHistorique;
/*     */   private String heure;
/*     */   private String objet;
/*     */   private String action;
/*  37 */   double dureeTravux = 0.0D;
/*  38 */   double dureeBlocage = 0.0D; double ecart;
/*     */   private String idUtilisateur;
/*     */   
/*     */   public double getEcart() {
/*  42 */     return this.ecart;
/*     */   }
/*     */   private String refObjet; String remarque;
/*     */   public void setEcart(double ecart) {
/*  46 */     this.ecart = ecart;
/*     */   }
/*     */   
/*     */   public double getDureeTravux() {
/*  50 */     return this.dureeTravux;
/*     */   }
/*     */   
/*     */   public void setDureeTravux(double dureeTravux) {
/*  54 */     this.dureeTravux = dureeTravux;
/*     */   }
/*     */   
/*     */   public double getDureeBlocage() {
/*  58 */     return this.dureeBlocage;
/*     */   }
/*     */   
/*     */   public void setDureeBlocage(double dureeBlocage) {
/*  62 */     this.dureeBlocage = dureeBlocage;
/*     */   }
/*     */   
/*     */   public String getIdHistorique() {
/*  66 */     return this.idHistorique;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIdHistorique(String idHistorique) {
/*  71 */     this.idHistorique = idHistorique;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getDateHistorique() {
/*  76 */     return this.dateHistorique;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDateHistorique(Date dateHistorique) {
/*  81 */     this.dateHistorique = dateHistorique;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHeure() {
/*  86 */     return this.heure;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeure(String heure) {
/*  91 */     this.heure = heure;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getObjet() {
/*  96 */     return this.objet;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setObjet(String objet) {
/* 101 */     this.objet = objet;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAction() {
/* 106 */     return this.action;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAction(String action) {
/* 111 */     this.action = action;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getIdUtilisateur() {
/* 116 */     return this.idUtilisateur;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIdUtilisateur(String idUtilisateur) {
/* 121 */     this.idUtilisateur = idUtilisateur;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRefObjet() {
/* 126 */     return this.refObjet;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRefObjet(String refObjet) {
/* 131 */     this.refObjet = refObjet;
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
/*     */   public String getRemarque() {
/* 144 */     return this.remarque;
/*     */   }
/*     */   
/*     */   public void setRemarque(String remarque) {
/* 148 */     this.remarque = remarque;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getActeur() {
/* 153 */     return this.acteur;
/*     */   }
/*     */   
/*     */   public void setActeur(String acteur) {
/* 157 */     this.acteur = acteur;
/*     */   }
/*     */ 
/*     */   
/*     */   public Process() {
/* 162 */     setNomTable("Process");
/* 163 */     setNomProcedureSequence("getSeqProcess");
/* 164 */     setINDICE_PK("PRO");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/* 169 */     return this.idHistorique;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 174 */     return "idHistorique";
/*     */   }
/*     */ 
/*     */   
/*     */   public ClassMAPTable createObject(String u, Connection c) throws Exception {
/* 179 */     boolean isOuvert = false;
/* 180 */     ClassMAPTable cmt = null;
/*     */     
/*     */     try {
/* 183 */       if (c == null) {
/*     */         
/* 185 */         c = (new UtilDB()).GetConn();
/* 186 */         isOuvert = true;
/*     */       } 
/* 188 */       ClassMAPTable crt = (ClassMAPTable)Class.forName(getObjet()).newInstance();
/* 189 */       ClassMAPTable objet = crt.getById(getRefObjet(), null, c);
/* 190 */       if (objet != null)
/*     */       {
/* 192 */         CGenUtil.getMethodDynamiqueAvecConn(objet, u, getAction() + "Object", c);
/*     */       }
/* 194 */       if (getAction().equalsIgnoreCase("bloquer") || getAction().equalsIgnoreCase("terminer")) {
/* 195 */         Process p = new Process();
/* 196 */         p.setRefObjet(getRefObjet());
/* 197 */         Process[] proc = (Process[])CGenUtil.rechercher(p, null, null, c, " order by DATEHISTORIQUE desc, heure desc, IDHISTORIQUE desc");
/* 198 */         if (proc != null && proc.length > 0) {
/* 199 */           double ecart = Utilitaire.differenceEnMinutes(proc[0].getDateHistorique(), proc[0].getHeure(), getDateHistorique(), getHeure()) * 60.0D;
/* 200 */           setEcart(ecart);
/*     */         } 
/*     */       } 
/* 203 */       cmt = super.createObject(u, c);
/*     */     }
/* 205 */     catch (Exception e) {
/*     */       
/* 207 */       e.printStackTrace();
/* 208 */       c.rollback();
/* 209 */       throw new Exception("Erreur lors de la creation du process");
/*     */     }
/*     */     finally {
/*     */       
/* 213 */       if (isOuvert)
/*     */       {
/* 215 */         c.close();
/*     */       }
/*     */     } 
/* 218 */     return cmt;
/*     */   }
/*     */   
/*     */   public double getHeureTravaux() throws Exception {
/* 222 */     double heure = 0.0D;
/* 223 */     Process p = new Process();
/* 224 */     p.setRefObjet(getRefObjet());
/* 225 */     Process[] proc = (Process[])CGenUtil.rechercher(p, (String[])null, (String[])null, "");
/* 226 */     double ecart = 0.0D;
/* 227 */     for (int i = 0; i < proc.length; i++) {
/* 228 */       ecart += proc[i].getEcart();
/*     */     }
/* 230 */     ecart /= 3600.0D;
/* 231 */     return ecart;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\Process.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */