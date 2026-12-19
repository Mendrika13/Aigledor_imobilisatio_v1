/*    */ package reporting.utilitaire;
/*    */ 
/*    */ public class ConstanteCR
/*    */ {
/*  5 */   public static final String[] mailRapport = new String[] { "noreplyasync@gmail.com", "lhcp apld qdgt tjqp" };
/*    */   public static final String PROJECT_NAME = "TeamTask.war";
/*    */   public static final String JAR_NAME = "teamTask-ejb.jar";
/*  8 */   public static String BASE_DIR = System.getProperty("jboss.server.base.dir") + "/deployments/dossier.war/";
/*    */   
/*    */   public static String[] getMailRapport() {
/* 11 */     return mailRapport;
/*    */   }
/*    */   
/* 14 */   public static String RAPPELECHEANCEFACTURETEMPLATE = "MRT00001";
/* 15 */   public static String RELANCECONCERNANTDEVISTEMPLATE = "MRT00002";
/* 16 */   public static String CONFIRMATIONBDCTEMPLATE = "MRT00003";
/* 17 */   public static String RELANCEFACTUREECHUETEMPLATE = "MRT00004";
/*    */   
/* 19 */   public static int CRJOURNALIER = 1;
/* 20 */   public static int CRHEBDOMADAIRE = 2;
/* 21 */   public static int CRMENSUEL = 3;
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reportin\\utilitaire\ConstanteCR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */