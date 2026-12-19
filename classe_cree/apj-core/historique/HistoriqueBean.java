/*     */ package historique;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ErreurDAO;
/*     */ import java.sql.Connection;
/*     */ import javax.ejb.CreateException;
/*     */ import javax.ejb.SessionBean;
/*     */ import javax.ejb.SessionContext;
/*     */ import javax.ejb.Stateless;
/*     */ import mg.cnaps.utilisateur.CNAPSUser;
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
/*     */ @Stateless
/*     */ public class HistoriqueBean
/*     */   implements HistoriqueRemote, HistoriqueLocal, SessionBean
/*     */ {
/*     */   SessionContext sessionContext;
/*     */   
/*     */   public void ejbCreate() throws CreateException {}
/*     */   
/*     */   public void ejbRemove() {}
/*     */   
/*     */   public void ejbActivate() {}
/*     */   
/*     */   public void ejbPassivate() {}
/*     */   
/*     */   public void setSessionContext(SessionContext sessionContext) {
/*  40 */     this.sessionContext = sessionContext;
/*     */   }
/*     */   
/*     */   public MapHistorique[] findHistorique(String refuser, String refObjet, String objet, String action, String daty1, String daty2) throws Exception {
/*     */     try {
/*  45 */       HistoriqueUtil hu = new HistoriqueUtil();
/*  46 */       int[] a = { 4, 5, 6, 7 };
/*  47 */       String[] val = new String[a.length];
/*  48 */       val[3] = new String(refObjet);
/*  49 */       val[0] = new String(objet);
/*  50 */       val[1] = new String(action);
/*  51 */       val[2] = new String(refuser);
/*  52 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/*  53 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " order by idHistorique desc");
/*     */       }
/*  55 */       if ((((daty1.compareTo("") > 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/*  56 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique>='" + daty1 + "' order by idHistorique desc");
/*     */       }
/*  58 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") > 0) ? 1 : 0)) != 0) {
/*  59 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique<='" + daty2 + "' order by idHistorique desc");
/*     */       }
/*  61 */       if ((((daty1.compareTo("") != 0) ? 1 : 0) & ((daty2.compareTo("") != 0) ? 1 : 0)) != 0) {
/*  62 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique>='" + daty1 + "' and datehistorique<='" + daty2 + "'  order by idHistorique desc");
/*     */       }
/*  64 */       return null;
/*  65 */     } catch (Exception ex) {
/*  66 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public MapHistorique[] findHistoriquePage(String refuser, String refObjet, String objet, String action, String daty1, String daty2, int numPage) throws Exception {
/*     */     try {
/*  72 */       HistoriqueUtil hu = new HistoriqueUtil();
/*  73 */       int[] a = { 4, 5, 6, 7 };
/*  74 */       String[] val = new String[a.length];
/*  75 */       val[3] = new String(refObjet);
/*  76 */       val[0] = new String(objet);
/*  77 */       val[1] = new String(action);
/*  78 */       val[2] = new String(refuser);
/*  79 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/*  80 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " order by idHistorique desc", numPage);
/*     */       }
/*  82 */       if ((((daty1.compareTo("") > 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/*  83 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique>='" + daty1 + "' order by idHistorique desc", numPage);
/*     */       }
/*  85 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") > 0) ? 1 : 0)) != 0) {
/*  86 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique<='" + daty2 + "' order by idHistorique desc", numPage);
/*     */       }
/*  88 */       if ((((daty1.compareTo("") != 0) ? 1 : 0) & ((daty2.compareTo("") != 0) ? 1 : 0)) != 0) {
/*  89 */         return (MapHistorique[])hu.rechercher(a, (Object[])val, " and datehistorique>='" + daty1 + "' and datehistorique<='" + daty2 + "'  order by idHistorique desc", numPage);
/*     */       }
/*  91 */       return null;
/*  92 */     } catch (Exception ex) {
/*  93 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public int calculHistoriquePage(String refuser, String refObjet, String objet, String action, String daty1, String daty2) throws Exception {
/*     */     try {
/*  99 */       HistoriqueUtil hu = new HistoriqueUtil();
/* 100 */       int[] a = { 4, 5, 6, 7 };
/* 101 */       String[] val = new String[a.length];
/* 102 */       val[3] = new String(refObjet);
/* 103 */       val[0] = new String(objet);
/* 104 */       val[1] = new String(action);
/* 105 */       val[2] = new String(refuser);
/* 106 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/* 107 */         return hu.calculNombreLigne(a, (Object[])val, " order by idHistorique desc");
/*     */       }
/* 109 */       if ((((daty1.compareTo("") > 0) ? 1 : 0) & ((daty2.compareTo("") == 0) ? 1 : 0)) != 0) {
/* 110 */         return hu.calculNombreLigne(a, (Object[])val, " and datehistorique>='" + daty1 + "' order by idHistorique desc");
/*     */       }
/* 112 */       if ((((daty1.compareTo("") == 0) ? 1 : 0) & ((daty2.compareTo("") > 0) ? 1 : 0)) != 0) {
/* 113 */         return hu.calculNombreLigne(a, (Object[])val, " and datehistorique<='" + daty2 + "' order by idHistorique desc");
/*     */       }
/* 115 */       if ((((daty1.compareTo("") != 0) ? 1 : 0) & ((daty2.compareTo("") != 0) ? 1 : 0)) != 0) {
/* 116 */         return hu.calculNombreLigne(a, (Object[])val, " and datehistorique>='" + daty1 + "' and datehistorique<='" + daty2 + "'  order by idHistorique desc");
/*     */       }
/* 118 */       return 0;
/* 119 */     } catch (Exception ex) {
/* 120 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public Objet[] findObjet(String obj, String des) throws Exception {
/*     */     try {
/* 126 */       ObjetUtil ou = new ObjetUtil();
/* 127 */       int[] a = { 1, 2 };
/* 128 */       String[] val = new String[a.length];
/* 129 */       val[0] = obj;
/* 130 */       val[1] = des;
/* 131 */       return (Objet[])ou.rechercher(a, (Object[])val);
/* 132 */     } catch (CreateException ex) {
/* 133 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public MapRoles[] findRole(String rol) {
/* 138 */     return (MapRoles[])(new RoleUtil()).rechercher(1, rol);
/*     */   }
/*     */   
/*     */   public String createUtilisateurs(String loginuser, String pwduser, String nomuser, String adruser, String teluser, String idrole, String refUser) throws Exception {
/* 142 */     Connection c = null;
/*     */     try {
/* 144 */       c = (new UtilDB()).GetConn();
/* 145 */       c.setAutoCommit(false);
/* 146 */       MapUtilisateur[] uT = findUtilisateurs("%", loginuser, "%", "%", "%", "%", "%");
/* 147 */       if (uT.length > 0) {
/* 148 */         throw new Exception("Login dejaï¿½ utilise!");
/*     */       }
/*     */       
/* 151 */       String passCrypt = null;
/* 152 */       int niveau = (int)Math.round(Math.random() * 10.0D);
/* 153 */       int sens = (int)Math.round(Math.random());
/* 154 */       if (niveau == 0) {
/* 155 */         niveau = -5;
/*     */       }
/* 157 */       if (sens == 0) {
/* 158 */         passCrypt = Utilitaire.cryptWord(pwduser.toLowerCase(), niveau, true);
/*     */       } else {
/* 160 */         passCrypt = Utilitaire.cryptWord(pwduser.toLowerCase(), niveau, false);
/*     */       } 
/*     */       
/* 163 */       MapUtilisateur u = new MapUtilisateur(loginuser, passCrypt, nomuser, adruser, teluser, idrole);
/* 164 */       u.insertToTableWithHisto(refUser, c);
/*     */       
/* 166 */       CNAPSUser cnapsUser = new CNAPSUser(idrole, "1", "1", "1", loginuser, "1", u.getTuppleID());
/* 167 */       cnapsUser.insertToTableWithHisto(refUser, c);
/*     */       
/* 169 */       ParamCrypt pc = new ParamCrypt(niveau, sens, u.getTuppleID());
/* 170 */       pc.insertToTable(c);
/* 171 */       c.commit();
/* 172 */       return u.getTuppleID();
/* 173 */     } catch (CreateException ex) {
/* 174 */       ex.printStackTrace();
/* 175 */       c.rollback();
/* 176 */       throw new Exception(ex.getMessage());
/*     */     } finally {
/* 178 */       if (c != null) {
/* 179 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String updateUtilisateurs(String iduser, String loginuser, String pwduser, String nomuser, String adruser, String teluser, String idrole, String refUser) throws Exception {
/*     */     try {
/* 187 */       ParamCrypt[] pc = (ParamCrypt[])(new ParamCryptUtil()).rechercher(4, iduser);
/* 188 */       if (pc.length == 0) {
/* 189 */         throw new Exception("Pas de cryptage associe");
/*     */       }
/* 191 */       String passCrypt = Utilitaire.cryptWord(pwduser, pc[0].getNiveau(), pc[0].getCroissante());
/* 192 */       MapUtilisateur u = new MapUtilisateur(iduser, loginuser, passCrypt, nomuser, adruser, teluser, idrole);
/* 193 */       MapHistorique h = new MapHistorique("Utilisateurs", "update", refUser, u.getTuppleID());
/* 194 */       u.updateToTableWithHisto(h);
/* 195 */       return u.getTuppleID();
/* 196 */     } catch (Exception ex) {
/* 197 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int deleteUtilisateurs(String iduser, String refUser) {
/* 205 */     return 0;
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
/*     */   public MapUtilisateur[] findUtilisateurs(String refuser, String loginuser, String pwduser, String nomuser, String adruser, String teluser, String idrole) throws Exception {
/*     */     try {
/* 223 */       MapUtilisateur mapUtilisateur = new MapUtilisateur();
/* 224 */       mapUtilisateur.setNomTable("utilisateur");
/* 225 */       mapUtilisateur.setLoginuser(loginuser);
/* 226 */       return (MapUtilisateur[])CGenUtil.rechercher(mapUtilisateur, null, null, "");
/* 227 */     } catch (Exception ex) {
/* 228 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createHistorique(String dateHistorique, String heure, String objet, String action, String refuser, String refObjet) {
/* 236 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String updateHistorique(String idHistorique, String dateHistorique, String heure, String objet, String action, String refuser, String refObjet) {
/* 243 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int deleteHistorique(String idHistorique, String refUser) {
/* 250 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String createHistoriqueEtat(String idMere, String idUser, String idEtat, String dateModification) {
/* 257 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String updateHistoriqueEtat(String idHistoriqueEtat, String idMere, String idUser, String idEtat, String dateModification) {
/* 264 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int deleteHistoriqueEtat(String idHistoriqueEtat, String refUser) {
/* 271 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HistoriqueEtat[] findHistoriqueEtat(String idHistoriqueEtat, String idMere, String idUser, String idEtat, String dateModification) {
/* 278 */     return null;
/*     */   }
/*     */   
/*     */   public int desactiveUtilisateur(String ref, String refUser) throws Exception {
/*     */     try {
/* 283 */       AnnulationUtilisateur au = new AnnulationUtilisateur(ref);
/* 284 */       MapHistorique h = new MapHistorique("Utilisateurs", "annule", refUser, ref);
/* 285 */       au.insertToTable(h);
/* 286 */       return 1;
/* 287 */     } catch (ErreurDAO ex) {
/* 288 */       throw new ErreurDAO(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public int activeUtilisateur(String ref, String refUser) throws ErreurDAO {
/*     */     try {
/* 294 */       AnnulationUtilisateur[] au = (AnnulationUtilisateur[])(new AnnulationUtilisateurUtil()).rechercher(2, ref);
/* 295 */       MapHistorique h = new MapHistorique("Utilisateurs", "active", refUser, ref);
/* 296 */       for (int i = 0; i < au.length; i++) {
/* 297 */         au[i].deleteToTable(h);
/*     */       }
/* 299 */       return 1;
/* 300 */     } catch (ErreurDAO ex) {
/* 301 */       throw new ErreurDAO(ex.getMessage());
/*     */     } 
/*     */   }
/*     */   
/*     */   public MapUtilisateur testeValide(String user, String pass) throws Exception {
/*     */     try {
/* 307 */       UtilisateurUtil uI = new UtilisateurUtil();
/* 308 */       return uI.testeValide(user, pass);
/* 309 */     } catch (Exception ex) {
/* 310 */       ex.printStackTrace();
/* 311 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int annulerSortie(String idSortie) {
/* 319 */     return 0;
/*     */   }
/*     */   
/*     */   public int testException() throws ErreurDAO {
/* 323 */     HistoriqueUtil hl = new HistoriqueUtil();
/*     */     try {
/* 325 */       hl.testException();
/*     */       
/* 327 */       return 0;
/*     */     }
/* 329 */     catch (Exception ex) {
/* 330 */       throw new ErreurDAO(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int create(ClassMAPTable value1, MapUtilisateur value2) throws Exception {
/* 336 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int update(ClassMAPTable value1, MapUtilisateur value2) throws Exception {
/* 341 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int delete(ClassMAPTable value1, MapUtilisateur value2) throws Exception {
/* 346 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur testeValide(String user, String pass, String interim, String service) throws Exception {
/* 352 */     throw new UnsupportedOperationException("Unimplemented method 'testeValide'");
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoriqueBean.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */