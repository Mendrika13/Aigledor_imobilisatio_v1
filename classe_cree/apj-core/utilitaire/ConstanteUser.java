/*    */ package utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ConstanteUser
/*    */ {
/*    */   private static final int rangChefDeService = 4;
/*    */   private static final int rangDG = 9;
/*    */   public static final int rangDir = 5;
/*    */   public static final int rangMedecin = 1;
/* 13 */   public static final String[] actionParRole = new String[] { "insert", "update", "delete", "validate" };
/* 14 */   public static final String[] listePacquet = new String[] { "tous", "vente", "achat", "paie", "compta", "stock" };
/* 15 */   public static final String[] listePacquetID = new String[] { "", "vente", "achat", "paie", "compta", "stock" };
/*    */   
/*    */   public static int getRangDG() {
/* 18 */     return 9;
/*    */   }
/*    */   
/*    */   public static int getRangChefDeService() {
/* 22 */     return 4;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\ConstanteUser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */