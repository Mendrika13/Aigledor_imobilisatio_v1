/*     */ package utilitaire;
/*     */ import java.lang.reflect.InvocationHandler;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Proxy;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ 
/*     */ public class ConnectionProxy {
/*  15 */   private static final Set<Connection> openConnections = Collections.synchronizedSet(new HashSet<>());
/*     */ 
/*     */   
/*  18 */   private static final Map<Connection, Long> creationTime = new ConcurrentHashMap<>();
/*     */ 
/*     */   
/*  21 */   private static final Map<Connection, Exception> creationStackTraces = new ConcurrentHashMap<>();
/*     */ 
/*     */   
/*     */   private static final long MAX_OPEN_TIME_MS = 60000L;
/*     */ 
/*     */   
/*     */   private static boolean isReallyClosed(Connection conn) {
/*     */     try {
/*  29 */       return conn.isClosed();
/*  30 */     } catch (SQLException e) {
/*  31 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void removeConnection(Connection conn) {
/*  36 */     openConnections.remove(conn);
/*  37 */     creationTime.remove(conn);
/*  38 */     creationStackTraces.remove(conn);
/*     */   }
/*     */   
/*     */   private static void purgeClosedConnections() {
/*  42 */     synchronized (openConnections) {
/*  43 */       Iterator<Connection> iterator = openConnections.iterator();
/*  44 */       while (iterator.hasNext()) {
/*  45 */         Connection connection = iterator.next();
/*  46 */         if (isReallyClosed(connection)) {
/*  47 */           iterator.remove();
/*  48 */           creationTime.remove(connection);
/*  49 */           creationStackTraces.remove(connection);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getOpenConnectionCount() {
/*  59 */     purgeClosedConnections();
/*  60 */     return openConnections.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void printOpenConnections() {
/*  67 */     purgeClosedConnections();
/*  68 */     System.out.println("Connexions ouvertes : " + getOpenConnectionCount());
/*  69 */     synchronized (openConnections) {
/*  70 */       for (Connection connection : openConnections) {
/*  71 */         Exception creationStack = creationStackTraces.get(connection);
/*  72 */         System.out.println(" - " + getOpeningLocation(creationStack));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int closeAllOpenConnections() {
/*     */     List<Connection> connectionsToClose;
/*  83 */     purgeClosedConnections();
/*     */ 
/*     */     
/*  86 */     synchronized (openConnections) {
/*  87 */       connectionsToClose = new ArrayList<>(openConnections);
/*     */     } 
/*     */     
/*  90 */     int closedCount = 0;
/*  91 */     for (Connection connection : connectionsToClose) {
/*     */       try {
/*  93 */         if (!isReallyClosed(connection)) {
/*  94 */           connection.close();
/*  95 */           closedCount++;
/*     */         } 
/*  97 */       } catch (Exception e) {
/*  98 */         System.err.println("Erreur fermeture connexion : " + e.getMessage());
/*  99 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/* 103 */     purgeClosedConnections();
/* 104 */     return closedCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Connection wrap(final Connection realConnection) {
/* 112 */     purgeClosedConnections();
/*     */     
/* 114 */     if (!openConnections.isEmpty()) {
/* 115 */       synchronized (openConnections) {
/* 116 */         for (Connection c : openConnections) {
/* 117 */           if (!isReallyClosed(c)) {
/* 118 */             System.err.println("Connexion dÃ©jÃ  ouverte avant d'en ouvrir une autre !");
/* 119 */             Exception exception = creationStackTraces.get(c);
/* 120 */             if (exception != null) {
/* 121 */               System.err.println("Ouverture depuis : " + getOpeningLocation(exception));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 128 */     Exception creationStack = new Exception("CrÃ©Ã©e ici");
/* 129 */     Connection proxyConn = (Connection)Proxy.newProxyInstance(Connection.class
/* 130 */         .getClassLoader(), new Class[] { Connection.class }, new InvocationHandler()
/*     */         {
/*     */           private boolean closed = false;
/*     */ 
/*     */ 
/*     */           
/*     */           public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
/* 137 */             String methodName = method.getName();
/*     */             
/* 139 */             if (methodName.equals("close")) {
/* 140 */               if (!this.closed) {
/* 141 */                 realConnection.close();
/* 142 */                 this.closed = true;
/* 143 */                 ConnectionProxy.removeConnection((Connection)proxy);
/* 144 */                 System.out.println("Fermeture de la connexion");
/*     */               } else {
/* 146 */                 System.out.println("Connexion dÃ©jÃ  fermÃ©e");
/*     */               } 
/* 148 */               return null;
/*     */             } 
/*     */             
/* 151 */             if (methodName.equals("isClosed")) {
/* 152 */               return Boolean.valueOf(this.closed);
/*     */             }
/*     */             
/* 155 */             return method.invoke(realConnection, args);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 160 */     openConnections.add(proxyConn);
/* 161 */     creationTime.put(proxyConn, Long.valueOf(System.currentTimeMillis()));
/* 162 */     creationStackTraces.put(proxyConn, creationStack);
/*     */     
/* 164 */     System.out.println("Ouverture de la connexion depuis : " + getOpeningLocation(creationStack));
/*     */     
/* 166 */     return proxyConn;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getOpeningLocation(Exception creationStack) {
/* 171 */     if (creationStack == null) return "Lieu d'ouverture inconnu";
/*     */     
/* 173 */     for (StackTraceElement element : creationStack.getStackTrace()) {
/* 174 */       String className = element.getClassName();
/*     */       
/* 176 */       if (!className.startsWith("java.lang.reflect.") && 
/* 177 */         !className.startsWith("sun.reflect.") && 
/* 178 */         !className.startsWith("utilitaire.ConnectionProxy"))
/*     */       {
/*     */         
/* 181 */         if (!className.toLowerCase().contains("utildb") && !className.toLowerCase().contains("cgenutil"))
/*     */         {
/*     */           
/* 184 */           return element.getClassName() + "." + element
/* 185 */             .getMethodName() + "(" + element
/* 186 */             .getFileName() + ":" + element
/* 187 */             .getLineNumber() + ")"; } 
/*     */       }
/*     */     } 
/* 190 */     return "Lieu d'ouverture inconnu";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\ConnectionProxy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */