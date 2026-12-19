/*     */ package historique;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.GenUtil;
/*     */ import java.io.Serializable;
/*     */ import java.sql.Connection;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Vector;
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
/*     */ public class UtilisateurUtil
/*     */   extends GenUtil
/*     */   implements Serializable, Cloneable
/*     */ {
/*     */   public UtilisateurUtil() {
/*  27 */     super("Utilisateur");
/*     */   }
/*     */   
/*     */   public UtilisateurUtil(Connection c) {
/*  31 */     super("Utilisateur", c);
/*  32 */     System.out.println("test");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateurServiceDirection testeValide(String user, String passe, Connection c) throws Exception {
/*     */     try {
/*  39 */       setNomTable("UtilisateurValide");
/*  40 */       MapUtilisateurServiceDirection[] temp = null;
/*  41 */       int[] a = { 1 };
/*  42 */       String[] valeur = new String[a.length];
/*  43 */       if (user.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("%") == 0) throw new Exception("Identifiants de connexion invalides "); 
/*  44 */       valeur[0] = user;
/*  45 */       MapUtilisateurServiceDirection rech = new MapUtilisateurServiceDirection();
/*  46 */       rech.setNomTable("UtilisateurValide");
/*  47 */       temp = (MapUtilisateurServiceDirection[])CGenUtil.rechercher(rech, null, null, c, String.format(" and loginuser like '%s'", new Object[] { user }));
/*  48 */       if (temp.length > 0) {
/*     */         
/*  50 */         ParamCrypt[] pc = (ParamCrypt[])(new ParamCryptUtil(c)).rechercher(4, temp[0].getTuppleID(), c);
/*     */         
/*  52 */         if (pc.length == 0) {
/*  53 */           throw new Exception("Pas de cryptage associe");
/*     */         }
/*     */         
/*  56 */         String passCrypt = Utilitaire.cryptWord(passe, pc[0].getNiveau(), pc[0].getCroissante());
/*     */         
/*  58 */         int u = temp[0].getPwduser().compareTo(passCrypt);
/*  59 */         if (u == 0) return temp[0]; 
/*  60 */         throw new Exception("Identifiant ou mot de passe invalide ");
/*     */       } 
/*     */       
/*  63 */       throw new Exception("Identifiant ou mot de passe invalide ");
/*     */     
/*     */     }
/*  66 */     catch (Exception ex) {
/*  67 */       ex.printStackTrace();
/*  68 */       throw new Exception(ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateurServiceDirection testeValide(String user, String passe) throws Exception {
/*  76 */     Connection c = null;
/*     */     try {
/*  78 */       c = (new UtilDB()).GetConn();
/*     */       
/*  80 */       return testeValide(user, passe, c);
/*     */     }
/*  82 */     catch (Exception ex) {
/*  83 */       ex.printStackTrace();
/*  84 */       throw new Exception(ex.getMessage());
/*     */     } finally {
/*     */       
/*  87 */       if (c != null) {
/*  88 */         c.close();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MapUtilisateur testeValide(String nomTable, String user, String passe, Connection c) throws Exception {
/*     */     try {
/*  96 */       setNomTable(nomTable);
/*  97 */       MapUtilisateur[] temp = null;
/*  98 */       int[] a = { 2 };
/*  99 */       String[] valeur = new String[a.length];
/* 100 */       if (user.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("%") == 0) throw new Exception("Identifiants de connexion invalides "); 
/* 101 */       valeur[0] = user;
/*     */       
/* 103 */       MapUtilisateur crt = new MapUtilisateur();
/* 104 */       crt.setNomTable(nomTable);
/* 105 */       temp = (MapUtilisateur[])CGenUtil.rechercher(crt, null, null, c, " and upper(loginuser) =upper('" + user + "')");
/* 106 */       if (temp.length > 0) {
/*     */ 
/*     */         
/* 109 */         ParamCrypt[] pc = (ParamCrypt[])(new ParamCryptUtil(c)).rechercher(4, temp[0].getTuppleID(), c);
/* 110 */         if (pc.length == 0) throw new Exception("Pas de cryptage associe"); 
/* 111 */         String passCrypt = Utilitaire.cryptWord(passe, pc[0].getNiveau(), pc[0].getCroissante());
/* 112 */         System.out.println(temp[0].getLoginuser() + " : " + passCrypt);
/* 113 */         if (temp[0].getPwduser().compareTo(passCrypt) == 0) {
/* 114 */           return temp[0];
/*     */         }
/* 116 */         throw new Exception("Identifiant ou mot de passe invalide ");
/*     */       } 
/*     */ 
/*     */       
/* 120 */       throw new Exception("Identifiant ou mot de passe invalide ");
/*     */     }
/* 122 */     catch (Exception ex) {
/* 123 */       ex.printStackTrace();
/* 124 */       throw new Exception(ex.getMessage());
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
/*     */   public MapUtilisateur testeValide(String nomTable, String user, String passe) throws Exception {
/* 137 */     Connection c = null;
/*     */     try {
/* 139 */       c = (new UtilDB()).GetConn();
/* 140 */       return testeValide(nomTable, user, passe, c);
/*     */     }
/* 142 */     catch (Exception ex) {
/* 143 */       ex.printStackTrace();
/* 144 */       throw new Exception(ex.getMessage());
/*     */     }
/*     */     finally {
/*     */       
/* 148 */       if (c != null) c.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur rechercheByRef(String refUser) {
/* 158 */     MapUtilisateur retour = ((MapUtilisateur[])rechercher(1, refUser))[0];
/* 159 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur[] recherche() {
/* 166 */     MapUtilisateur[] retour = (MapUtilisateur[])rechercher(1, "%");
/* 167 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapUtilisateur[] rechercheByRole(int role) {
/*     */     try {
/* 175 */       MapUtilisateur[] retour = null;
/* 176 */       int[] a = { 7 };
/* 177 */       Object[] valeur = new Object[a.length];
/* 178 */       if (role == 0) {
/*     */         
/* 180 */         retour = (MapUtilisateur[])rechercher(1, "%");
/*     */       }
/*     */       else {
/*     */         
/* 184 */         valeur[0] = String.valueOf(role);
/* 185 */         retour = (MapUtilisateur[])rechercher(a, valeur);
/*     */       } 
/* 187 */       return retour;
/*     */     }
/* 189 */     catch (Exception ex) {
/* 190 */       return null;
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
/*     */   public Object[] resultatGen(ResultSet rs) {
/*     */     try {
/* 203 */       int i = 0, k = 0;
/* 204 */       MapUtilisateur temp = null;
/* 205 */       Vector<MapUtilisateur> vect = new Vector();
/*     */       
/* 207 */       while (rs.next()) {
/*     */         
/* 209 */         temp = new MapUtilisateur(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
/* 210 */         vect.add(i, temp);
/* 211 */         i++;
/*     */       } 
/*     */       
/* 214 */       MapUtilisateur[] retour = new MapUtilisateur[i];
/*     */       
/* 216 */       while (k < i) {
/*     */         
/* 218 */         retour[k] = vect.elementAt(k);
/* 219 */         k++;
/*     */       } 
/* 221 */       return (Object[])retour;
/*     */     }
/* 223 */     catch (Exception s) {
/*     */       
/* 225 */       System.out.println("Resultat " + s.getMessage());
/* 226 */       return null;
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 232 */         if (rs != null) rs.close();
/*     */       
/* 234 */       } catch (SQLException e) {
/*     */         
/* 236 */         System.out.println("Erreur Fermeture SQL HistoriqueOrdUtil " + e.getMessage());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 242 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapUtilisateur testeValideCemedi(String nomTable, String user, String passe) throws Exception {
/* 247 */     Connection c = null;
/*     */     try {
/* 249 */       c = (new UtilDB()).GetConn();
/* 250 */       setNomTable(nomTable);
/* 251 */       MapUtilisateur[] temp = null;
/* 252 */       int[] a = { 2 };
/* 253 */       String[] valeur = new String[a.length];
/* 254 */       if (user.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("") == 0 || passe.compareToIgnoreCase("%") == 0) throw new Exception("Erreur de Login "); 
/* 255 */       valeur[0] = user;
/*     */       
/* 257 */       temp = (MapUtilisateur[])rechercher(a, (Object[])valeur);
/*     */       
/* 259 */       if (temp.length > 0) {
/*     */ 
/*     */         
/* 262 */         ParamCrypt crt = new ParamCrypt();
/* 263 */         crt.setIdUtilisateur(String.valueOf(temp[0].getRefuser()));
/* 264 */         ParamCrypt[] pc = (ParamCrypt[])CGenUtil.rechercher(crt, null, null, c, "");
/* 265 */         if (pc.length == 0) throw new Exception("Pas de cryptage associe"); 
/* 266 */         String passCrypt = Utilitaire.cryptWord(passe, pc[0].getNiveau(), pc[0].getCroissante());
/* 267 */         System.out.println("user == " + user + " == passCrypt == " + passCrypt);
/* 268 */         if (temp[0].getPwduser().compareTo(passCrypt) == 0)
/* 269 */           return temp[0]; 
/* 270 */         throw new Exception("Erreur de Login ");
/*     */       } 
/*     */ 
/*     */       
/* 274 */       throw new Exception("Erreur de Login ");
/*     */     }
/* 276 */     catch (Exception ex) {
/* 277 */       throw new Exception(ex.getMessage());
/*     */     }
/*     */     finally {
/*     */       
/* 281 */       if (c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\UtilisateurUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */