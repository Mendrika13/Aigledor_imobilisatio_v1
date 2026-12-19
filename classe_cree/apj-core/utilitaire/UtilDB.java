/*     */ package utilitaire;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.Properties;
/*     */ import java.util.TimeZone;
/*     */ import javax.naming.Context;
/*     */ import javax.naming.InitialContext;
/*     */ import javax.naming.NamingException;
/*     */ import javax.sql.DataSource;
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
/*     */ public class UtilDB
/*     */ {
/*     */   Connection conn;
/*  35 */   public static PropertiesLoader loader = PropertiesLoader.getInstance();
/*  36 */   public static Properties properties = loader.getProperties();
/*  37 */   static int COUNT_CONN = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String INITIAL_CONTEXT_FACTORY = "org.jnp.interfaces.NamingContextFactory";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String PROVIDER_URL = "localhost:1099";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InitialContext getContext() throws NamingException {
/*  54 */     Properties env = new Properties();
/*  55 */     env.put("java.naming.factory.initial", "org.jnp.interfaces.NamingContextFactory");
/*  56 */     env.put("java.naming.provider.url", "localhost:1099");
/*  57 */     env.put("java.naming.rmi.security.manager", "yes");
/*  58 */     env.put("java.naming.factory.url.pkgs", "org.jboss.naming");
/*  59 */     return new InitialContext(env);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UtilDB(String user, String passWOracle) {
/*  68 */     this.conn = null;
/*     */     try {
/*  70 */       InitialContext jndiContext = getContext();
/*  71 */       DataSource ds = (DataSource)jndiContext.lookup("java:VVFinances");
/*  72 */       this.conn = ds.getConnection(user, passWOracle);
/*     */     }
/*  74 */     catch (NamingException ne) {
/*  75 */       System.out.println("UtilDB Erreur Naming : ".concat(String.valueOf(String.valueOf(ne.getMessage()))));
/*  76 */     } catch (SQLException se) {
/*  77 */       System.out.println("UtilDB Erreur Connexion : ".concat(String.valueOf(String.valueOf(se.getMessage()))));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UtilDB() {
/*  85 */     this.conn = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getOpenConnectionCount() {
/*  92 */     return ConnectionProxy.getOpenConnectionCount();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void printOpenConnections() {
/*  99 */     ConnectionProxy.printOpenConnections();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int closeAllOpenConnections() {
/* 108 */     return ConnectionProxy.closeAllOpenConnections();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setDefaulteDateFormat(Connection con) throws Exception {
/* 117 */     if (con == null)
/* 118 */       return;  Statement stmt = null;
/*     */     try {
/* 120 */       stmt = con.createStatement();
/* 121 */       PropertiesLoader loader = PropertiesLoader.getInstance();
/* 122 */       Properties properties = loader.getProperties();
/* 123 */       String req = "";
/* 124 */       if (properties.getProperty("apj.connection.driver") == null || properties.getProperty("apj.connection.driver").contains("oracle")) {
/* 125 */         req = "ALTER SESSION SET NLS_DATE_FORMAT = 'dd/mm/yyyy'";
/*     */       }
/* 127 */       else if (properties.getProperty("apj.connection.driver").contains("postgresql")) {
/* 128 */         req = "SET datestyle TO DMY";
/*     */       } 
/* 130 */       stmt.executeUpdate(req);
/* 131 */     } catch (Exception e) {
/* 132 */       e.printStackTrace();
/* 133 */       throw e;
/*     */     } finally {
/* 135 */       if (stmt != null) {
/* 136 */         stmt.close();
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
/*     */   public Connection GetConn() {
/* 148 */     Connection conn = null;
/*     */     try {
/* 150 */       String datasource = properties.getProperty("apj.datasource");
/* 151 */       if (datasource == null || datasource.isEmpty()) {
/* 152 */         TimeZone timeZone = TimeZone.getTimeZone("Asia/Baghdad");
/* 153 */         TimeZone.setDefault(timeZone);
/* 154 */         String driver = "oracle.jdbc.driver.OracleDriver";
/* 155 */         if (properties.getProperty("apj.connection.driver") != null)
/*     */         {
/* 157 */           driver = properties.getProperty("apj.connection.driver");
/*     */         }
/* 159 */         Class.forName(driver);
/* 160 */         String url = properties.getProperty("apj.connection.url");
/* 161 */         String user = properties.getProperty("apj.connection.user");
/* 162 */         String password = properties.getProperty("apj.connection.password");
/* 163 */         conn = DriverManager.getConnection(url, user, password);
/* 164 */         setDefaulteDateFormat(conn);
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 171 */         Context jndiContext = new InitialContext();
/* 172 */         DataSource ds = (DataSource)jndiContext.lookup("java:/" + datasource);
/* 173 */         conn = ds.getConnection();
/*     */       }
/*     */     
/* 176 */     } catch (Exception ne) {
/* 177 */       System.out.println("Erreur etablissement connection : " + ne.getMessage());
/*     */     } 
/* 179 */     return conn;
/*     */   }
/*     */   
/*     */   public Connection GetConnFinance() {
/* 183 */     Connection conn = null;
/*     */     
/*     */     try {
/* 186 */       Class.forName("oracle.jdbc.driver.OracleDriver");
/* 187 */       conn = DriverManager.getConnection("jdbc:oracle:thin:@192.168.88.18:1521:orcl", "financemax", "financemax");
/* 188 */       Connection connection2 = conn;
/* 189 */       return connection2;
/* 190 */     } catch (ClassNotFoundException var3) {
/* 191 */       ClassNotFoundException ex = var3;
/* 192 */       ex.printStackTrace();
/* 193 */     } catch (SQLException var4) {
/* 194 */       SQLException ex = var4;
/* 195 */       System.out.println("UtilDB Erreur Connexion : ".concat(String.valueOf(String.valueOf(ex.getMessage()))));
/*     */     } 
/*     */     
/* 198 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void commitON() {
/*     */     try {
/* 206 */       this.conn.setAutoCommit(true);
/* 207 */     } catch (Exception e) {
/* 208 */       System.out.println(" ** Erreur commit on: ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void commitOFF() {
/*     */     try {
/* 217 */       this.conn.setAutoCommit(false);
/* 218 */     } catch (Exception e) {
/* 219 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close_connection() {
/*     */     try {
/* 228 */       if (this.conn != null) {
/* 229 */         this.conn.close();
/*     */       }
/* 231 */     } catch (Exception e) {
/* 232 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void valider() {
/*     */     try {
/* 241 */       this.conn.commit();
/* 242 */     } catch (Exception e) {
/* 243 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void annuler() {
/*     */     try {
/* 252 */       this.conn.rollback();
/* 253 */     } catch (Exception e) {
/* 254 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilDB.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */