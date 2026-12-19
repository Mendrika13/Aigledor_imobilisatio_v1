/*     */ package historique;
/*     */ 
/*     */ import bean.GenUtil;
/*     */ import java.io.Serializable;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class HistoriqueUtil
/*     */   extends GenUtil
/*     */   implements Serializable, Cloneable {
/*     */   public HistoriqueUtil() {
/*  13 */     super("Historique", "historique.MapHistorique");
/*  14 */     System.out.println("ca y ets");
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
/*     */   public int testException() throws Exception {
/*     */     try {
/*  27 */       throw new Exception("HistoriqueUtil");
/*     */     }
/*  29 */     catch (Exception ex) {
/*  30 */       throw new Exception("Exception aty @ " + ex.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapHistorique[] rechercheById(String ref) {
/*  38 */     MapHistorique[] retour = (MapHistorique[])rechercher(4, ref);
/*  39 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapHistorique[] rechercheActeur(String user) {
/*  46 */     MapHistorique[] retour = (MapHistorique[])rechercher(6, user);
/*  47 */     return retour;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapHistorique[] rechercheHeureAction(String action, String ref) {
/*     */     try {
/*  53 */       int[] a = { 4, 5 };
/*  54 */       String[] val = new String[a.length];
/*  55 */       val[0] = new String(ref);
/*  56 */       val[1] = new String(action);
/*  57 */       MapHistorique[] retour = (MapHistorique[])rechercher(a, (Object[])val);
/*  58 */       return retour;
/*     */     }
/*  60 */     catch (Exception ex) {
/*  61 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapHistorique[] rechercheByRefDate(String refUser, String daty) {
/*     */     try {
/*  70 */       int[] a = { 2, 6 };
/*  71 */       String[] val = new String[a.length];
/*  72 */       val[0] = daty;
/*  73 */       val[1] = refUser;
/*  74 */       MapHistorique[] retour = (MapHistorique[])rechercher(a, (Object[])val);
/*  75 */       return retour;
/*     */     }
/*  77 */     catch (Exception ex) {
/*  78 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MapHistorique[] rechercheHisto(String refUser, String objet, String action, String daty) {
/*     */     try {
/*  85 */       int[] a = { 2, 4, 5, 6 };
/*  86 */       String[] val = new String[a.length];
/*  87 */       val[0] = new String(daty);
/*  88 */       val[1] = new String(objet);
/*  89 */       val[2] = new String(action);
/*  90 */       val[3] = new String(refUser);
/*  91 */       MapHistorique[] retour = (MapHistorique[])rechercher(a, (Object[])val);
/*  92 */       return retour;
/*     */     }
/*  94 */     catch (Exception ex) {
/*  95 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MapHistorique[] recherche(int[] numChamp, Object[] valeur) {
/*     */     try {
/* 102 */       MapHistorique[] retour = (MapHistorique[])rechercher(numChamp, valeur);
/* 103 */       return retour;
/*     */     }
/* 105 */     catch (Exception ex) {
/* 106 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object[] resultatGen(ResultSet rs) {
/*     */     try {
/* 114 */       int i = 0, k = 0;
/* 115 */       MapHistorique temp = null;
/* 116 */       Vector<MapHistorique> vect = new Vector();
/*     */       
/* 118 */       while (rs.next()) {
/*     */         
/* 120 */         temp = new MapHistorique(rs.getString(1), rs.getDate(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
/* 121 */         vect.add(i, temp);
/* 122 */         i++;
/*     */       } 
/*     */       
/* 125 */       MapHistorique[] retour = new MapHistorique[i];
/*     */       
/* 127 */       while (k < i) {
/*     */         
/* 129 */         retour[k] = vect.elementAt(k);
/* 130 */         k++;
/*     */       } 
/* 132 */       return (Object[])retour;
/*     */     }
/* 134 */     catch (Exception s) {
/*     */       
/* 136 */       System.out.println("Resultat " + s.getMessage());
/* 137 */       return null;
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 143 */         if (rs != null) rs.close();
/*     */       
/* 145 */       } catch (SQLException e) {
/*     */         
/* 147 */         System.out.println("Erreur Fermeture SQL HistoriqueOrdUtil " + e.getMessage());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object[] resultatLimit(int numBloc, ResultSet rs) {
/* 153 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoriqueUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */