/*     */ package constante;
/*     */ 
/*     */ import utilitaire.Utilitaire;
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
/*     */ public class ConstanteEtat
/*     */ {
/*     */   public static final int etatNotificationLue = 2;
/*     */   public static final int etatNotificationNonLue = 1;
/*     */   private static final int etatLivraison = 20;
/*     */   private static final int etatPayer = 19;
/*     */   private static final int etatAnnuler = 0;
/*     */   private static final int etatCreer = 1;
/*     */   private static final int etatCloture = 9;
/*     */   private static final int etatRejeter = 10;
/*     */   private static final int etatValider = 11;
/*     */   public static final int etatProforma = 8;
/*     */   private static final int etatInterviewe = 7;
/*     */   public static final String ETAT_PAYE = "PAYE";
/*     */   public static final String ETAT_NON_PAYE = "NON PAYE";
/*     */   public static final String ETAT_LIVRE = "LIVRE";
/*     */   public static final int paiePersonnelDebauche = 12;
/*     */   public static final int paiePersonnelDeces = 13;
/*     */   public static final int paiePersonnelDemission = 14;
/*     */   public static final int paiePersonnelRenvoi = 15;
/*     */   public static final int paiePersonnelRetraite = 16;
/*     */   public static final int paiePersonnelSuspension = 17;
/*     */   public static final int paieRubriqueCreer = 1;
/*     */   public static final int paieRubriqueValider = 11;
/*     */   public static final int paieRubriqueAnnuler = 0;
/*     */   private static final int etatRejetSupOv = 10;
/*     */   public static final int etatPlanifie = 17;
/*     */   
/*     */   public static String getSignificationSituationDroit(int situation) {
/*  44 */     if (situation == 28 || situation == 38 || situation == 48) {
/*  45 */       return "Suspension automatique";
/*     */     }
/*  47 */     if (situation == 11) {
/*  48 */       return "Situation ok";
/*     */     }
/*  50 */     if (situation == 8) {
/*  51 */       return "Suspendue";
/*     */     }
/*  53 */     if (situation == 9) {
/*  54 */       return "BloquÃ¯Â¿Â½e";
/*     */     }
/*  56 */     if (situation == 18) {
/*  57 */       return "Rappel";
/*     */     }
/*  59 */     return "";
/*     */   }
/*     */   
/*     */   public static int getEtatCreer() {
/*  63 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getEtatRejeter() {
/*  67 */     return 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatAnnuler() {
/*  72 */     return 0;
/*     */   }
/*     */   
/*     */   public static int getEtatCloture() {
/*  76 */     return 9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatRejetSupOv() {
/*  83 */     return 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatValider() {
/*  88 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatInterviewe() {
/*  92 */     return 7;
/*     */   }
/*     */   
/*     */   public static String etatToChaine(String valeur) {
/*  96 */     int val = Utilitaire.stringToInt(valeur);
/*  97 */     if (val == getEtatAnnuler()) {
/*  98 */       return "<b style='color:orange'>ANNUL&Eacute;(E)</b>";
/*     */     }
/* 100 */     if (val == getEtatCloture()) {
/* 101 */       return "<b style='color:blue'>CLOTUR&Eacute;(E)</b>";
/*     */     }
/* 103 */     if (val >= getEtatValider()) {
/* 104 */       return "<b style='color:green'>VIS&Eacute;(E)</b>";
/*     */     }
/*     */     
/* 107 */     if (val == getEtatRejeter()) {
/* 108 */       return "<b style='color:red'>REJET&Eacute;(E)</b>";
/*     */     }
/* 110 */     if (val == getEtatCreer()) {
/* 111 */       return "<b style='color:lightskyblue'>CR&Eacute;&Eacute;(E)</b>";
/*     */     }
/* 113 */     if (val == getEtatInterviewe()) {
/* 114 */       return "<b style='color:lightskyblue'>INTERVIEW&Eacute;(E)</b>";
/*     */     }
/* 116 */     return "<b>AUTRE</b>";
/*     */   }
/*     */   
/*     */   public static int getEtatProforma() {
/* 120 */     return 8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatNotificationLue() {
/* 127 */     return 2;
/*     */   }
/*     */   public static int getEtatNotificationNonLue() {
/* 130 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatPlanifie() {
/* 137 */     return 17;
/*     */   }
/*     */   
/*     */   public static int getEtatPayer() {
/* 141 */     return 19;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\constante\ConstanteEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */