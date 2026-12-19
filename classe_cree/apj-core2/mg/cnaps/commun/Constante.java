/*    */ package mg.cnaps.commun;
/*    */ 
/*    */ import bean.TypeObjet;
/*    */ 
/*    */ public class Constante
/*    */ {
/*    */   private static final String dr_siege = "DR42";
/*    */   private static final String dr_abrev = "42";
/*    */   private static final String id_classe = "CLS0016";
/*    */   public static final String idtype_carte_prepaye = "1";
/*    */   public static final String idtype_carte_postpaye = "2";
/*    */   public static final String idtype_carte_fille = "3";
/*    */   public static final String idtype_carte_mere = "4";
/*    */   public static final String ovModePaiementCheque = "MP12";
/*    */   public static final String ovModePaiementEspece = "MP1";
/* 16 */   public static String idJovenna = "1";
/*    */   public static final String idLiquidite = "1";
/*    */   public static final String idBesoinFormation = "FTD2";
/*    */   public static final String idDemandeIndividuelle = "FTD2";
/*    */   public static final String listeIdArticleVehicule = "'TP000056','TP000024','TP000034','TP000044'";
/*    */   public static final String idEntretienVehiculeInterne = "0";
/*    */   public static final String libelleEntretienVehiculeInterne = "Interne";
/*    */   public static final String idEntretienVehiculeExterne = "1";
/*    */   public static final String libelleEntretienVehiculeExterne = "Externe";
/*    */   public static final String CODE_SERVICE_FORMATION = "6030";
/*    */   public static final String CODE_SERVICE_FORMATION2 = "6050";
/*    */   public static final String CODE_SERVICE_PERSONNEL = "6000";
/*    */   public static final String CODE_SERVICE_PERSONNEL2 = "6010";
/*    */   public static final String ID_TYPE_MOUVEMENT_VEHICULE_CNAPS = "TYM001";
/*    */   public static final String ID_ETAT_VEHICULE_DISPONIBLE = "0";
/*    */   public static final String ID_ETAT_VEHICULE_EN_MAINTENANCE = "1";
/*    */   public static final String ID_ETAT_VEHICULE_EN_DEPLACEMENT = "2";
/*    */   public static final String ID_ETAT_VEHICULE_VENDU = "3";
/*    */   public static final String ID_ETAT_VEHICULE_NON_DISPONIBLE = "4";
/*    */   public static final String ID_IMMO_CATEGORIE_MATERIEL_ROULANT = "CAT000010";
/*    */   public static final int diffJourRelance = 9;
/*    */   public static final double fraisLivraison = 3000.0D;
/*    */   
/*    */   public static String getId_classe() {
/* 40 */     return "CLS0016";
/*    */   }
/*    */   
/*    */   public static String getDr_abrev() {
/* 44 */     return "42";
/*    */   }
/*    */   
/*    */   public static String getDr_siege() {
/* 48 */     return "DR42";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getIdJovenna() {
/* 55 */     return idJovenna;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setIdJovenna(String aIdJovenna) {
/* 62 */     idJovenna = aIdJovenna;
/*    */   }
/*    */   
/*    */   public static TypeObjet[] getMoisTous() {
/* 66 */     TypeObjet[] mois = new TypeObjet[12];
/* 67 */     mois[0] = new TypeObjet("1", "Janvier", "");
/* 68 */     mois[1] = new TypeObjet("2", "Fevrier", "");
/* 69 */     mois[2] = new TypeObjet("3", "Mars", "");
/* 70 */     mois[3] = new TypeObjet("4", "Avril", "");
/* 71 */     mois[4] = new TypeObjet("5", "Mai", "");
/* 72 */     mois[5] = new TypeObjet("6", "Juin", "");
/* 73 */     mois[6] = new TypeObjet("7", "Juillet", "");
/* 74 */     mois[7] = new TypeObjet("8", "Aout", "");
/* 75 */     mois[8] = new TypeObjet("9", "Septembre", "");
/* 76 */     mois[9] = new TypeObjet("10", "Octobre", "");
/* 77 */     mois[10] = new TypeObjet("11", "Novembre", "");
/* 78 */     mois[11] = new TypeObjet("12", "Decembre", "");
/* 79 */     return mois;
/*    */   }
/*    */   
/*    */   public static double getFraisLivraison() {
/* 83 */     return 3000.0D;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\mg\cnaps\commun\Constante.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */