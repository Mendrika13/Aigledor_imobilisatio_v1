/*     */ package utilisateur;
/*     */ 
/*     */ import bean.ClassMAPTable;
/*     */ import historique.MapUtilisateur;
/*     */ import java.sql.Connection;
/*     */ import utilitaire.ConstanteUser;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ActionRole
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String nomTableObjet;
/*     */   private String action;
/*     */   private int roleminimum;
/*     */   private String direction;
/*     */   String utilisateur;
/*     */   String groupeTable;
/*     */   
/*     */   public String getGroupeTable() {
/*  23 */     return this.groupeTable;
/*     */   }
/*     */   
/*     */   public void setGroupeTable(String groupeTable) {
/*  27 */     this.groupeTable = groupeTable;
/*     */   }
/*     */   
/*     */   public String getUtilisateur() {
/*  31 */     return this.utilisateur;
/*     */   }
/*     */   
/*     */   public void setUtilisateur(String utilisateur) {
/*  35 */     this.utilisateur = utilisateur;
/*     */   }
/*     */   
/*     */   public ActionRole() {
/*  39 */     setNomTable("ACTIONROLE");
/*     */   }
/*     */   
/*     */   public String getId() {
/*  43 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String id) {
/*  47 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/*  52 */     preparePk("ACT", "getSeqactionrole");
/*  53 */     setId(makePK(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  58 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/*  63 */     return "id";
/*     */   }
/*     */   
/*     */   public String getAction() {
/*  67 */     return this.action;
/*     */   }
/*     */   
/*     */   public void setAction(String action) {
/*  71 */     this.action = action;
/*     */   }
/*     */   
/*     */   public int getRoleminimum() {
/*  75 */     return this.roleminimum;
/*     */   }
/*     */   
/*     */   public void setRoleminimum(int roleminimum) {
/*  79 */     this.roleminimum = roleminimum;
/*     */   }
/*     */   
/*     */   public String getDirection() {
/*  83 */     return this.direction;
/*     */   }
/*     */   
/*     */   public void setDirection(String direction) {
/*  87 */     this.direction = direction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean estAutorise(MapUtilisateur user, String action, ClassMAPTable objet) throws Exception {
/*  94 */     boolean directionAutorisee = false;
/*  95 */     if (getDirection() == null || getDirection().compareToIgnoreCase("") == 0 || "%".equalsIgnoreCase(getDirection())) {
/*  96 */       directionAutorisee = true;
/*  97 */     } else if (getDirection() != null && !getDirection().trim().isEmpty()) {
/*  98 */       String[] dir = getDirection().split(";");
/*  99 */       for (String d : dir) {
/* 100 */         if (user.getAdruser().equalsIgnoreCase(d.trim())) {
/* 101 */           directionAutorisee = true;
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     if (getGroupeTable() != null && !objet.estDansleGroupeTable(getGroupeTable())) return false; 
/* 115 */     if (getNomTableObjet() != null && getNomTableObjet().compareToIgnoreCase(objet.getNomTable()) != 0) return false; 
/* 116 */     if (getRoleminimum() > user.getRang()) return false; 
/* 117 */     if (getAction() != null && getAction().compareToIgnoreCase("") != 0 && getAction().compareToIgnoreCase(action) != 0) return false; 
/* 118 */     return directionAutorisee;
/*     */   }
/*     */   public static boolean estAutorise(ActionRole[] listeRole, MapUtilisateur user, String action, ClassMAPTable objet) throws Exception {
/* 121 */     if ("HISTORIQUE".equalsIgnoreCase(objet.getNomTable()) || user.getRang() >= ConstanteUser.getRangDG()) {
/* 122 */       return true;
/*     */     }
/*     */     
/* 125 */     if (listeRole == null || listeRole.length == 0) return true; 
/* 126 */     for (ActionRole rol : listeRole) {
/*     */       
/* 128 */       if (rol.estAutorise(user, action, objet) == true) return true; 
/*     */     } 
/* 130 */     return false;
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
/*     */   public static boolean estAutorise(String action, ClassMAPTable objet) throws Exception {
/* 161 */     return true;
/*     */   }
/*     */   
/*     */   public String getNomTableObjet() {
/* 165 */     return this.nomTableObjet;
/*     */   }
/*     */   
/*     */   public void setNomTableObjet(String nomTableObjet) {
/* 169 */     this.nomTableObjet = nomTableObjet;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar\\utilisateur\ActionRole.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */