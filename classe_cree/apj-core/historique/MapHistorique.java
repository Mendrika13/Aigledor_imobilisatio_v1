/*     */ package historique;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import java.io.Serializable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ public class MapHistorique
/*     */   extends ClassMAPTable
/*     */   implements Serializable {
/*     */   private String idHistorique;
/*     */   private Date dateHistorique;
/*     */   private String heure;
/*     */   private String objet;
/*     */   private String action;
/*     */   private String idUtilisateur;
/*     */   private String refObjet;
/*     */   
/*     */   public boolean isSynchro() {
/*  21 */     return false;
/*     */   }
/*     */   public boolean getEstIndexable() {
/*  24 */     return false;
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
/*     */   public MapHistorique() {
/*  58 */     setNomTable("historique");
/*     */   }
/*     */   
/*     */   public MapHistorique(String refe, Date date, String lera, String refOrd, String action, String user, String refObje) {
/*  62 */     setNomTable("historique");
/*  63 */     setIdHistorique(refe);
/*  64 */     setDateHistorique(date);
/*  65 */     setHeure(lera);
/*  66 */     setObjet(refOrd);
/*  67 */     setAction(action);
/*  68 */     setIdUtilisateur(user);
/*  69 */     setRefObjet(refObje);
/*     */   }
/*     */   public MapHistorique(String obje, String action, String user, String refObje) {
/*  72 */     setNomTable("historique");
/*  73 */     setNomProcedureSequence("getSeqHistorique");
/*  74 */     setLonguerClePrimaire(10);
/*  75 */     setDateHistorique(Utilitaire.dateDuJourSql());
/*  76 */     setHeure(Utilitaire.heureCourante());
/*  77 */     setAction(action);
/*  78 */     setIdUtilisateur(user);
/*  79 */     setRefObjet(refObje);
/*  80 */     setObjet(this.objet);
/*     */   }
/*     */   
/*     */   public MapHistorique(String obje, String action, String user, String refObje, Connection c) throws Exception {
/*  84 */     setNomTable("historique");
/*  85 */     setNomProcedureSequence("getSeqHistorique");
/*  86 */     setLonguerClePrimaire(10);
/*  87 */     setIdHistorique(makePK(c));
/*  88 */     setDateHistorique(Utilitaire.dateDuJourSql());
/*  89 */     setHeure(Utilitaire.heureCourante());
/*  90 */     setAction(action);
/*  91 */     setIdUtilisateur(user);
/*  92 */     setRefObjet(refObje);
/*  93 */     setObjet(this.objet);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  98 */     return String.valueOf(getIdHistorique());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 106 */     return "idHistorique";
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 110 */     setNomTable("HISTORIQUE");
/* 111 */     preparePk("EX", "getSeqHistorique");
/* 112 */     setLonguerClePrimaire(8);
/* 113 */     setIdHistorique(makePK(c));
/*     */   }
/*     */   
/*     */   public MapUtilisateur getUtilisateurs() {
/* 117 */     return (MapUtilisateur)(new UtilisateurUtil()).rechercher(1, getIdUtilisateur())[0];
/*     */   }
/*     */   
/*     */   public void setDateHistorique(Date dateHistorique) {
/* 121 */     if (String.valueOf(dateHistorique).compareTo("") == 0 || dateHistorique == null) {
/* 122 */       this.dateHistorique = Utilitaire.dateDuJourSql();
/*     */     } else {
/* 124 */       this.dateHistorique = dateHistorique;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getObjet() {
/* 129 */     return this.objet;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur getUtilisateur() {
/* 135 */     return (MapUtilisateur)(new UtilisateurUtil()).rechercher(1, getIdUtilisateur())[0];
/*     */   }
/*     */   
/*     */   public String getIdHistorique() {
/* 139 */     return this.idHistorique;
/*     */   }
/*     */   
/*     */   public void setIdHistorique(String idHistorique) {
/* 143 */     this.idHistorique = idHistorique;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHeure() {
/* 150 */     return this.heure;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeure(String heure) {
/* 157 */     this.heure = heure;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAction() {
/* 164 */     return this.action;
/*     */   }
/*     */   
/*     */   public void setAction(String action) {
/* 168 */     this.action = action;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdUtilisateur() {
/* 175 */     return this.idUtilisateur;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIdUtilisateur(int idUtilisateur) {
/* 181 */     this.idUtilisateur = String.valueOf(idUtilisateur);
/*     */   }
/*     */   
/*     */   public void setIdUtilisateur(String idUtilisateur) {
/* 185 */     this.idUtilisateur = idUtilisateur;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRefObjet() {
/* 193 */     return this.refObjet;
/*     */   }
/*     */   
/*     */   public void setRefObjet(String refObjet) {
/* 197 */     this.refObjet = refObjet;
/*     */   }
/*     */   
/*     */   public void setObjet(String objet) {
/* 201 */     this.objet = objet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getDateHistorique() {
/* 208 */     return this.dateHistorique;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\MapHistorique.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */