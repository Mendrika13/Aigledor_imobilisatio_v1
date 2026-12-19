/*    */ package affichage;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.UUID;
/*    */ import javax.servlet.http.HttpSession;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DonneesExport
/*    */ {
/*    */   public static final String PARAMETRE = "cleExport";
/*    */   private static final String ATTRIBUT_SESSION = "apj.donneesExport";
/*    */   private static final int NOMBRE_MAX_PAGES = 5;
/*    */   private final ClassMAPTable[] liste;
/*    */   private final boolean complet;
/*    */   
/*    */   private DonneesExport(ClassMAPTable[] liste, boolean complet) {
/* 27 */     this.liste = liste;
/* 28 */     this.complet = complet;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ClassMAPTable[] getListe() {
/* 35 */     return this.liste;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isComplet() {
/* 43 */     return this.complet;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String stocker(HttpSession session, ClassMAPTable[] liste, boolean complet) {
/* 54 */     if (session == null || liste == null) {
/* 55 */       return null;
/*    */     }
/* 57 */     String cle = UUID.randomUUID().toString();
/* 58 */     synchronized (session) {
/* 59 */       getCache(session).put(cle, new DonneesExport(liste, complet));
/*    */     } 
/* 61 */     return cle;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DonneesExport recuperer(HttpSession session, String cle) {
/* 70 */     if (session == null || cle == null || cle.trim().isEmpty()) {
/* 71 */       return null;
/*    */     }
/* 73 */     synchronized (session) {
/* 74 */       Object cache = session.getAttribute("apj.donneesExport");
/* 75 */       if (cache instanceof Map) {
/* 76 */         return (DonneesExport)((Map)cache).get(cle);
/*    */       }
/*    */     } 
/* 79 */     return null;
/*    */   }
/*    */   
/*    */   private static Map<String, DonneesExport> getCache(HttpSession session) {
/* 83 */     Object cache = session.getAttribute("apj.donneesExport");
/* 84 */     if (cache instanceof Map) {
/* 85 */       return (Map<String, DonneesExport>)cache;
/*    */     }
/* 87 */     Map<String, DonneesExport> nouveau = new LinkedHashMap<String, DonneesExport>()
/*    */       {
/*    */         protected boolean removeEldestEntry(Map.Entry<String, DonneesExport> eldest) {
/* 90 */           return (size() > 5);
/*    */         }
/*    */       };
/* 93 */     session.setAttribute("apj.donneesExport", nouveau);
/* 94 */     return nouveau;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\DonneesExport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */