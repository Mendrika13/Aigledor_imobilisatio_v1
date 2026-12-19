/*     */ package utilitaire;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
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
/*     */ public class Parametre
/*     */ {
/*     */   public static void getParametre() {
/*  34 */     Connection c = null;
/*  35 */     PreparedStatement st = null;
/*     */ 
/*     */     
/*     */     try {
/*  39 */       c = (new UtilDB()).GetConn();
/*  40 */       String param = "SELECT * FROM parametre WHERE ref LIKE ?";
/*  41 */       st = c.prepareStatement(param);
/*  42 */       st.setString(1, "1");
/*  43 */       ResultSet rs = st.executeQuery();
/*  44 */       rs.next();
/*  45 */       nbParPage = rs.getInt(3);
/*  46 */       exercice = rs.getInt(2);
/*     */     }
/*  48 */     catch (SQLException s) {
/*     */       
/*  50 */       System.out.println("Parametre non recu ".concat(String.valueOf(String.valueOf(s.getMessage()))));
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/*  56 */         if (st != null)
/*  57 */           st.close(); 
/*  58 */         if (c != null) {
/*  59 */           c.close();
/*     */         }
/*     */       }
/*  62 */       catch (SQLException e) {
/*     */         
/*  64 */         System.out.println("Erreur Fermeture SQL Parametre ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int updParametre() {
/*  75 */     Connection c = null;
/*  76 */     PreparedStatement st = null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  82 */       c = (new UtilDB()).GetConn();
/*  83 */       String param = "update parametre set reductionTrafic=?,nbPage=? ref LIKE ?";
/*  84 */       st = c.prepareStatement(param);
/*  85 */       st.setInt(1, reductionTrafic);
/*  86 */       st.setInt(2, nbParPage);
/*  87 */       st.setInt(4, 1);
/*  88 */       int i = st.executeUpdate();
/*  89 */       return i;
/*     */     }
/*  91 */     catch (SQLException s) {
/*     */       
/*  93 */       System.out.println("Parametre non recu ".concat(String.valueOf(String.valueOf(s.getMessage()))));
/*     */       
/*  95 */       int j = 0;
/*  96 */       return j;
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 102 */         if (st != null)
/* 103 */           st.close(); 
/* 104 */         if (c != null) {
/* 105 */           c.close();
/*     */         }
/*     */       }
/* 108 */       catch (SQLException e) {
/*     */         
/* 110 */         System.out.println("Erreur Fermeture SQL Parametre ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getNomJndiDB() {
/* 120 */     return nomJndiDB;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setNomJndiDB(String nomJnd) {
/* 125 */     nomJndiDB = nomJnd;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getPwd() {
/* 130 */     return pwd;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setPwd(String pwdd) {
/* 135 */     pwd = pwdd;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getServeurApp() {
/* 140 */     return serveurApp;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setServeurApp(String serveurAppl) {
/* 145 */     serveurApp = serveurAppl;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getUser() {
/* 150 */     return user;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setUser(String usere) {
/* 155 */     user = usere;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getMonographieJNDI() {
/* 160 */     return monographieJNDI;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setMonographieJNDI(String mono) {
/* 165 */     monographieJNDI = mono;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getEntrepriseJNDI() {
/* 170 */     return entrepriseJNDI;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setEntrepriseJNDI(String mono) {
/* 175 */     entrepriseJNDI = mono;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getTransportJNDI() {
/* 180 */     return transportJNDI;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setTransportJNDI(String mono) {
/* 185 */     transportJNDI = mono;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getSanteJNDI() {
/* 190 */     return santeJNDI;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setSanteJNDI(String mono) {
/* 195 */     santeJNDI = mono;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getTelecomJNDI() {
/* 200 */     return telecomJNDI;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setTelecomJNDI(String mono) {
/* 205 */     telecomJNDI = mono;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setReductionTrafic(int red) {
/* 210 */     reductionTrafic = red;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getReductionTrafic() {
/* 215 */     return reductionTrafic;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setNbParPage(int page) {
/* 220 */     nbParPage = page;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getNbParPage() {
/* 228 */     return nbParPage;
/*     */   }
/*     */   
/* 231 */   static String ref = "1";
/* 232 */   static String user = "haja";
/* 233 */   static String pwd = "haja";
/* 234 */   static String serveurApp = "localhost";
/* 235 */   static String nomJndiDB = "Port";
/* 236 */   static String monographieJNDI = "MonographieJNDI";
/* 237 */   static String entrepriseJNDI = "Entreprise";
/* 238 */   static String transportJNDI = "TransportRemote";
/* 239 */   static String santeJNDI = "CentresanteRemote";
/* 240 */   static String telecomJNDI = "Telecom";
/* 241 */   static String trasnportJNDI = "Transport";
/* 242 */   static String ministereJNDI = "Ministere";
/* 243 */   static String serviceadmJNDI = "Serviceadm";
/* 244 */   static String infoetcommunicJNDI = "Infoetcommunic";
/* 245 */   static int reductionTrafic = 20;
/* 246 */   static int nbParPage = 100;
/* 247 */   static int exercice = 2009;
/*     */   public static final int maxRecherche = 50;
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\Parametre.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */