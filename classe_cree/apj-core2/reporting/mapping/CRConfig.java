/*    */ package reporting.mapping;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CRConfig
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String id;
/*    */   private String heureEnvoi;
/*    */   private String jourEnvoi;
/*    */   private int dateEnvoi;
/*    */   private int finMois;
/*    */   private int journaliere;
/*    */   private int hebdomadaire;
/*    */   private int mensuel;
/*    */   
/*    */   public CRConfig() {
/* 24 */     setNomTable("CRCONFIG");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 29 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 34 */     return "id";
/*    */   }
/*    */   
/*    */   public String getId() {
/* 38 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 42 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getHeureEnvoi() {
/* 46 */     return this.heureEnvoi;
/*    */   }
/*    */   
/*    */   public void setHeureEnvoi(String heureEnvoi) {
/* 50 */     this.heureEnvoi = heureEnvoi;
/*    */   }
/*    */   
/*    */   public String getJourEnvoi() {
/* 54 */     return this.jourEnvoi;
/*    */   }
/*    */   
/*    */   public void setJourEnvoi(String jourEnvoi) {
/* 58 */     this.jourEnvoi = jourEnvoi;
/*    */   }
/*    */   
/*    */   public int getDateEnvoi() {
/* 62 */     return this.dateEnvoi;
/*    */   }
/*    */   
/*    */   public void setDateEnvoi(int dateEnvoi) {
/* 66 */     this.dateEnvoi = dateEnvoi;
/*    */   }
/*    */   
/*    */   public int getJournaliere() {
/* 70 */     return this.journaliere;
/*    */   }
/*    */   
/*    */   public void setJournaliere(int journaliere) {
/* 74 */     this.journaliere = journaliere;
/*    */   }
/*    */   
/*    */   public int getHebdomadaire() {
/* 78 */     return this.hebdomadaire;
/*    */   }
/*    */   
/*    */   public void setHebdomadaire(int hebdomadaire) {
/* 82 */     this.hebdomadaire = hebdomadaire;
/*    */   }
/*    */   
/*    */   public int getMensuel() {
/* 86 */     return this.mensuel;
/*    */   }
/*    */   
/*    */   public void setMensuel(int mensuel) {
/* 90 */     this.mensuel = mensuel;
/*    */   }
/*    */   
/*    */   public int getFinMois() {
/* 94 */     return this.finMois;
/*    */   }
/*    */   
/*    */   public void setFinMois(int finMois) {
/* 98 */     this.finMois = finMois;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reporting\mapping\CRConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */