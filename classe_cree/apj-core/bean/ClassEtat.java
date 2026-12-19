/*     */ package bean;
/*     */ 
/*     */ import constante.ConstanteEtat;
/*     */ import historique.MapHistorique;
/*     */ import historique.MapUtilisateur;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Statement;
/*     */ import user.UserEJB;
/*     */ import user.UserEJBBean;
/*     */ import utilisateur.Utilisateur;
/*     */ import utilitaire.ConstanteEtat;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ClassEtat
/*     */   extends ClassUser
/*     */ {
/*  41 */   int etat = 1;
/*  42 */   String[] roleValidation = null;
/*     */   private boolean isHierarchique = false;
/*     */   
/*     */   public boolean getIsHierarchique() {
/*  46 */     return this.isHierarchique;
/*     */   }
/*     */   
/*     */   public void setIsHierarchique(boolean hierarchique) {
/*  50 */     this.isHierarchique = hierarchique;
/*     */   }
/*     */   
/*     */   public String[] getRoleValidation() {
/*  54 */     return this.roleValidation;
/*     */   }
/*     */   
/*     */   public void setRoleValidation(String[] roleValidation) {
/*  58 */     this.roleValidation = roleValidation;
/*     */   }
/*     */   
/*     */   public int getEtat() {
/*  62 */     return this.etat;
/*     */   }
/*     */ 
/*     */   
/*     */   public int updateObject(String u, Connection c) throws Exception {
/*  67 */     if (getEtat() >= ConstanteEtat.getEtatValider()) throw new Exception("Impossible de modifier un objet deja valide"); 
/*  68 */     return updateToTableWithHisto(u, c);
/*     */   }
/*     */   
/*     */   public int updateEtat(String u, Connection c, int eta) throws Exception {
/*  72 */     setEtat(eta);
/*  73 */     return updateToTableWithHisto(u, c);
/*     */   }
/*     */   
/*     */   public void setEtat(int etat) {
/*  77 */     this.etat = etat;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEtatText(int value) {
/*  85 */     return chaineEtat(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void annulerVisa(String u, Connection c) throws Exception {
/*  95 */     int ouvert = 0;
/*     */     try {
/*  97 */       if (c == null) {
/*  98 */         c = (new UtilDB()).GetConn();
/*  99 */         c.setAutoCommit(false);
/* 100 */         ouvert = 1;
/*     */       } 
/* 102 */       setMode("modif");
/* 103 */       controlerAnnulationVisa(c);
/* 104 */       setEtat(1);
/* 105 */       updateToTableWithHisto(u, c);
/* 106 */       if (c != null && ouvert == 1) {
/* 107 */         c.commit();
/*     */       }
/*     */     }
/* 110 */     catch (Exception e) {
/* 111 */       if (c != null && ouvert == 1) {
/* 112 */         c.rollback();
/*     */       }
/* 114 */       e.printStackTrace();
/* 115 */       throw e;
/*     */     } finally {
/*     */       
/* 118 */       if (c != null && ouvert == 1) {
/* 119 */         c.close();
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
/*     */   public int updateEtat(int valeurEtat, String id, Connection c) throws Exception {
/* 134 */     Statement cmd = null;
/*     */     try {
/* 136 */       String req = "update " + getNomTable() + " set etat=" + valeurEtat + " where " + getAttributIDName() + " = '" + id + "'";
/* 137 */       cmd = c.createStatement();
/* 138 */       return cmd.executeUpdate(req);
/*     */     }
/* 140 */     catch (Exception ex) {
/* 141 */       if (c != null) c.rollback(); 
/* 142 */       throw ex;
/*     */     } finally {
/* 144 */       cmd.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String chaineEtat(int value) {
/* 154 */     if (value == ConstanteEtat.getEtatCreer()) return "<b style='color:lightskyblue' multi-lang>CR&Eacute;&Eacute;(E)</b>"; 
/* 155 */     if (value == ConstanteEtat.getEtatValider()) return "<b style='color:green' multi-lang>TRAIT&Eacute;(E)</b>"; 
/* 156 */     if (value == ConstanteEtat.getEtatAnnuler()) return "<b style='color:orange' multi-lang>ANNUL&Eacute;(E)</b>"; 
/* 157 */     if (value == ConstanteEtat.getEtatCloture()) return "<b style='color:orange' multi-lang>CLOTUR&Eacute;(E)</b>"; 
/* 158 */     if (value == ConstanteEtat.getEtatPlanifie()) return "<b style='color:lightskyblue' multi-lang>PLANIFI&Eacute;(E)</b>"; 
/* 159 */     if (value == ConstanteEtat.getEtatInterviewe()) return "<b style='color:lightskyblue' multi-lang>INTERVIEW&Eacute;(E)</b>"; 
/* 160 */     return "<b style='color:lightskyblue' multi-lang>AUTRE</b>";
/*     */   }
/*     */   public String chaineEtat() {
/* 163 */     if (getEtat() == ConstanteEtat.getEtatCreer()) return "<b style='color:lightskyblue' multi-lang>CR&Eacute;&Eacute;(E)</b>"; 
/* 164 */     if (getEtat() == ConstanteEtat.getEtatValider()) return "<b style='color:green' multi-lang>TRAIT&Eacute;(E)</b>"; 
/* 165 */     if (getEtat() == ConstanteEtat.getEtatAnnuler()) return "<b style='color:orange' multi-lang>ANNUL&Eacute;(E)</b>"; 
/* 166 */     if (getEtat() == ConstanteEtat.getEtatCloture()) return "<b style='color:orange' multi-lang>CLOTUR&Eacute;(E)</b>"; 
/* 167 */     if (getEtat() == ConstanteEtat.getEtatPlanifie()) return "<b style='color:lightskyblue' multi-lang>PLANIFI&Eacute;(E)</b>"; 
/* 168 */     if (getEtat() == ConstanteEtat.getEtatInterviewe()) return "<b style='color:lightskyblue' multi-lang>INTERVIEW&Eacute;(E)</b>"; 
/* 169 */     return "<b style='color:lightskyblue' multi-lang>AUTRE</b>";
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
/*     */   public Object validerObject(String u, Connection c) throws Exception {
/* 181 */     setMode("modif");
/* 182 */     controlerUpdate(c);
/* 183 */     if (getMessageNotif() != null && !getMessageNotif().isEmpty()) creerNotification(u, c); 
/* 184 */     boolean estHierarchique = (getIsHierarchique() || getRoleValidation() != null);
/* 185 */     if (getEtat() > 0 && getEtat() < ConstanteEtat.getEtatValider() && !estHierarchique) {
/* 186 */       setEtat(ConstanteEtat.getEtatValider());
/*     */     }
/* 188 */     setActionValidation("Validation");
/* 189 */     updateToTableWithHisto(u, c);
/* 190 */     return this;
/*     */   }
/*     */   
/*     */   public Object validerObject(MapUtilisateur u, Connection c) throws Exception {
/* 194 */     return validerObject(u.getTuppleID(), c);
/*     */   }
/*     */   
/*     */   public void viser(UserEJB user, Connection c) throws Exception {
/* 198 */     RoleValidation rl = new RoleValidation();
/* 199 */     rl.setMapping(getClass().getName());
/* 200 */     RoleValidation[] rltab = null;
/*     */     try {
/* 202 */       rltab = (RoleValidation[])CGenUtil.rechercher(rl, null, null, null, "");
/* 203 */     } catch (Exception e) {
/* 204 */       c.rollback();
/* 205 */       System.err.println("(ClassEtat.java:186) : " + e.getMessage());
/*     */     } 
/* 207 */     if (rltab != null && rltab.length > 0) {
/* 208 */       setIsHierarchique(true);
/* 209 */       int indexe = 0;
/* 210 */       int mitovy = 0;
/* 211 */       for (int i = 0; i < rltab.length; i++) {
/* 212 */         if (rltab[i].getRole().equalsIgnoreCase(user.getUser().getIdrole())) {
/* 213 */           mitovy++;
/* 214 */           indexe = i;
/*     */         } 
/*     */       } 
/* 217 */       if (mitovy == 0) throw new Exception("Cet utilisateur ne peut pas valider cet objet.");
/*     */       
/* 219 */       ClassMAPTable temp = (ClassMAPTable)Class.forName(getClass().getName()).newInstance();
/* 220 */       temp.setNomTable(getNomTable());
/* 221 */       temp.setTuppleId(getTuppleID());
/* 222 */       ClassEtat obj = (ClassEtat)temp.getById(temp.getTuppleID(), temp.getNomTable(), c);
/* 223 */       if (obj.getEtat() >= rltab[indexe].getValeurEtat()) throw new Exception("Objet deja vise."); 
/* 224 */       if (rltab[indexe].getPersonne().equalsIgnoreCase("*")) {
/* 225 */         setEtat(rltab[indexe].getValeurEtat());
/* 226 */         validerObject(user.getUser(), c);
/*     */         
/*     */         return;
/*     */       } 
/* 230 */       if (rltab[indexe].getPersonne().contains(user.getUser().getLoginuser())) {
/* 231 */         setEtat(rltab[indexe].getValeurEtat());
/* 232 */         validerObject(user.getUser(), c);
/*     */         
/*     */         return;
/*     */       } 
/* 236 */       String[] parts = rltab[indexe].getPersonne().split(";");
/* 237 */       String result = String.join(" ou ", (CharSequence[])parts);
/* 238 */       throw new Exception("Seul l'utilisateur " + result + " peut valider cet objet.");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 243 */     if (getRoleValidation() != null && (getRoleValidation()).length > 0)
/*     */     
/* 245 */     { String previousRole = Utilitaire.getPreviousRole(getRoleValidation(), user.getUser().getIdrole());
/* 246 */       if ((previousRole == null || previousRole.equalsIgnoreCase("") || previousRole.equalsIgnoreCase("null")) && user.getUser().getIdrole().equalsIgnoreCase(getRoleValidation()[0])) {
/*     */         
/* 248 */         validerObject(user.getUser(), c);
/*     */         return;
/*     */       } 
/* 251 */       Utilisateur u1 = new Utilisateur();
/* 252 */       u1.setIdrole(previousRole);
/* 253 */       Utilisateur[] allPreviousUser = (Utilisateur[])CGenUtil.rechercher((ClassMAPTable)u1, null, null, c, "");
/* 254 */       MapHistorique h1 = new MapHistorique();
/* 255 */       h1.setRefObjet(getTuppleID());
/* 256 */       MapHistorique[] histo = (MapHistorique[])CGenUtil.rechercher((ClassMAPTable)h1, null, null, c, " and ACTION like '%Validation%' order by DATEHISTORIQUE desc, HEURE desc");
/* 257 */       if (histo.length > 0) {
/*     */         
/* 259 */         String erreur = "";
/* 260 */         for (int i = 0; i < allPreviousUser.length; i++) {
/*     */           
/* 262 */           if (allPreviousUser[i].getRefuser().equalsIgnoreCase(histo[0].getIdUtilisateur())) {
/*     */             
/* 264 */             validerObject(user.getUser(), c);
/*     */             return;
/*     */           } 
/* 267 */           erreur = previousRole;
/*     */         } 
/* 269 */         if (!erreur.equalsIgnoreCase("")) {
/* 270 */           throw new Exception("L'utilisateur avec le rôle " + erreur + " doit encore valider cet objet");
/*     */         }
/*     */       } else {
/* 273 */         throw new Exception("L'utilisateur avec le rôle " + previousRole + " doit encore valider cet objet");
/*     */       }  }
/* 275 */     else { validerObject(user.getUser(), c); }
/*     */   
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
/*     */   public void viser(UserEJBBean user, Connection c) throws Exception {
/* 363 */     validerObject(user.getUser(), c);
/*     */   }
/*     */ 
/*     */   
/*     */   public void controleAnnuler(Connection c) throws Exception {
/* 368 */     if (getEtat() >= ConstanteEtat.getEtatValider()) throw new Exception("Impossible Ã  annuler, deja valide"); 
/*     */   }
/*     */   
/*     */   public void controleAnnulerVisa(Connection c) throws Exception {
/* 372 */     if (getEtat() > ConstanteEtat.getEtatValider()) throw new Exception("Impossible d annuler le Visa, superieur valide"); 
/*     */   }
/*     */   
/*     */   public void annulerVisaBatch(String user, Statement st) throws Exception {
/* 376 */     if (getEtat() > ConstanteEtat.getEtatValider()) throw new Exception("Impossible ï¿½ annuler, superieur valide"); 
/* 377 */     setMode("modif");
/* 378 */     setEtat(ConstanteEtat.getEtatCreer());
/* 379 */     updateToTableWithHistoBatch(user, st);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object validerObjectBatch(String u, Statement st) throws Exception {
/* 384 */     setMode("modif");
/* 385 */     controlerBatch(st);
/* 386 */     setEtat(ConstanteEtat.getEtatValider());
/* 387 */     updateToTableWithHistoBatch(u, st);
/* 388 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object cloturerObjectBatch(String u, Statement st) throws Exception {
/* 393 */     setMode("modif");
/* 394 */     controlerClotureBatch(st);
/* 395 */     setEtat(ConstanteEtat.getEtatCloture());
/* 396 */     updateToTableWithHistoBatch(u, st);
/* 397 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public int annuler(String user, Connection c) throws Exception {
/* 402 */     controleAnnuler(c);
/* 403 */     setMode("modif");
/* 404 */     setEtat(ConstanteEtat.getEtatAnnuler());
/* 405 */     return updateToTableWithHisto(user, c);
/*     */   }
/*     */   
/*     */   public int annuler(Connection c) throws Exception {
/* 409 */     if (getEtat() >= ConstanteEtat.getEtatValider()) throw new Exception("Impossible ï¿½ annuler, deja valide"); 
/* 410 */     setMode("modif");
/* 411 */     return updateEtat(ConstanteEtat.getEtatAnnuler(), CGenUtil.getValeurInsert(this, "id"), c);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object annulerValidation(String u, Connection c) throws Exception {
/* 416 */     annulerVisa(u, c);
/* 417 */     return this;
/*     */   }
/*     */   
/*     */   public Object cloturerObject(String u, Connection c) throws Exception {
/* 421 */     setMode("modif");
/* 422 */     setEtat(ConstanteEtat.getEtatCloture());
/* 423 */     controler(c);
/* 424 */     updateToTableWithHisto(u, c);
/* 425 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object payerObject(String u, Connection c) throws Exception {
/* 430 */     setMode("modif");
/* 431 */     setEtat(ConstanteEtat.getEtatPayer());
/* 432 */     controler(c);
/* 433 */     updateToTableWithHisto(u, c);
/* 434 */     return this;
/*     */   }
/*     */   public Object payerObjectCarte(String u, Connection c) throws Exception {
/* 437 */     setMode("modif");
/* 438 */     setEtat(21);
/* 439 */     controler(c);
/* 440 */     updateToTableWithHisto(u, c);
/* 441 */     return this;
/*     */   }
/*     */   
/*     */   public void controleVisa(Connection c) throws Exception {
/* 445 */     if (getEtat() > ConstanteEtat.getEtatValider()) throw new Exception("Impossible d annuler le Visa, superieur valide");
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void controlerAnnulationVisa(Connection c) throws Exception {}
/*     */ 
/*     */   
/*     */   public void changeState(String acte, String u, Connection con) throws Exception {}
/*     */   
/*     */   public Object cloturer(UserEJBBean user, Connection c, int etat) throws Exception {
/* 456 */     boolean estOuvert = false;
/*     */     try {
/* 458 */       if (c == null) {
/*     */         
/* 460 */         c = (new UtilDB()).GetConn();
/* 461 */         estOuvert = true;
/*     */       } 
/* 463 */       int etatClot = 9;
/* 464 */       if (etat >= 0) etatClot = etat; 
/* 465 */       if (getEtat() > etat) throw new Exception("Objet non cloturable, deja visÃ©"); 
/* 466 */       setEtat(etat);
/* 467 */       updateToTableWithHisto(user.getUser().getTuppleID(), c);
/* 468 */       if (estOuvert == true) c.commit(); 
/* 469 */       return this;
/*     */     }
/* 471 */     catch (Exception e) {
/*     */       
/* 473 */       c.rollback();
/* 474 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 478 */       if (estOuvert == true && c != null) c.close(); 
/*     */     } 
/* 480 */     return this;
/*     */   }
/*     */   
/*     */   public Object annulerObject(String u, Connection c) throws Exception {
/* 484 */     setMode("modif");
/* 485 */     controleAnnule(c);
/* 486 */     setEtat(ConstanteEtat.getEtatAnnuler());
/* 487 */     updateToTableWithHisto(u, c);
/* 488 */     return this;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */