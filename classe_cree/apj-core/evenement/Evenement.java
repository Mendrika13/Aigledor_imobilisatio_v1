/*    */ package evenement;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import java.sql.Date;
/*    */ 
/*    */ public class Evenement extends ClassMAPTable {
/*    */   private String id;
/*    */   private String titre;
/*    */   private Date daty;
/*    */   private String heure;
/*    */   private double startHour;
/*    */   private String id_Theme;
/*    */   private String description;
/*    */   
/*    */   public String getId() {
/* 17 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(String id) {
/* 21 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getTitre() {
/* 25 */     return this.titre;
/*    */   }
/*    */   
/*    */   public void setTitre(String titre) {
/* 29 */     this.titre = titre;
/*    */   }
/*    */   
/*    */   public Date getDaty() {
/* 33 */     return this.daty;
/*    */   }
/*    */   
/*    */   public void setDaty(Date daty) {
/* 37 */     this.daty = daty;
/*    */   }
/*    */   
/*    */   public String getHeure() {
/* 41 */     return this.heure;
/*    */   }
/*    */   
/*    */   public void setHeure(String heure) {
/* 45 */     this.heure = heure;
/*    */   }
/*    */   
/*    */   public double getStartHour() {
/* 49 */     return this.startHour;
/*    */   }
/*    */   
/*    */   public void setStartHour(double start_Hour) {
/* 53 */     this.startHour = this.startHour;
/*    */   }
/*    */   
/*    */   public String getId_Theme() {
/* 57 */     return this.id_Theme;
/*    */   }
/*    */   
/*    */   public void setId_Theme(String id_Theme) {
/* 61 */     this.id_Theme = id_Theme;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 65 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 69 */     this.description = description;
/*    */   }
/*    */   
/*    */   public Evenement() {
/* 73 */     setNomTable("EVENEMENT_CALENDRIER");
/*    */   }
/*    */ 
/*    */   
/*    */   public void construirePK(Connection c) throws Exception {
/* 78 */     preparePk("EVT", "getseqEVENEMENT_CALENDRIER");
/* 79 */     setId(makePK(c));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 84 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 89 */     return "id";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\evenement\Evenement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */