/*    */ package historique;
/*    */ import java.util.Properties;
/*    */ import javax.naming.Context;
/*    */ import javax.naming.InitialContext;
/*    */ import javax.naming.NamingException;
/*    */ 
/*    */ public class HistoriqueEJBClient {
/*    */   public static HistoriqueRemote lookupHistoriqueEJBBeanRemote() {
/*    */     try {
/* 10 */       Properties properties = new Properties();
/* 11 */       properties.put("java.naming.factory.initial", "org.jboss.naming.remote.client.InitialContextFactory");
/* 12 */       properties.put("java.naming.provider.url", "remote://127.0.0.1:4447");
/* 13 */       properties.put("java.naming.security.principal", "cnaps");
/* 14 */       properties.put("java.naming.security.credentials", "cnaps123");
/* 15 */       properties.put("jboss.naming.client.ejb.context", Boolean.valueOf(true));
/* 16 */       Context context = new InitialContext(properties);
/* 17 */       return (HistoriqueRemote)context.lookup("cnaps/cnaps-ejb/UserEJBBean!user.UserEJBRemote");
/* 18 */     } catch (NamingException ne) {
/* 19 */       throw new RuntimeException(ne);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static HistoriqueLocal lookupHistoriqueEJBBeanLocal() {
/*    */     try {
/* 25 */       Context c = new InitialContext();
/* 26 */       return (HistoriqueLocal)c.lookup("java:module/HistoriqueBean!historique.HistoriqueLocal");
/* 27 */     } catch (NamingException ne) {
/* 28 */       throw new RuntimeException(ne);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoriqueEJBClient.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */