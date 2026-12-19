/*     */ package utilitaire;
/*     */ 
/*     */ public class Constante
/*     */ {
/*   5 */   public static double RATIO = 25.0D;
/*   6 */   private static String idTypeLCRecette = "TLC00001";
/*   7 */   private static String idTypeLCDepense = "TLC00002";
/*   8 */   public static String idRoleDirecteur = "directeur";
/*   9 */   public static String idRoleUtilisateur = "utilisateur";
/*  10 */   public static String idRoleAdmin = "admin";
/*  11 */   public static String idRoleAdminFacture = "adminFacture";
/*  12 */   public static String idRoleAdminCompta = "compta";
/*  13 */   public static String idRoleDg = "dg";
/*  14 */   public static String idRoleSaisie = "saisie";
/*  15 */   public static String tableOpFfLc = "OpFfLc";
/*  16 */   private static String[] mois = new String[] { "Janvier", "Fevrier", "Mars", "Avril", "Mai", "Juin", "Juillet", "Aout", "Septembre", "Octobre", "Novembre", "Decembre" };
/*  17 */   private static String[] moisRang = new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" };
/*  18 */   private static String objetDepense = "depense";
/*  19 */   private static String objetRecette = "recette";
/*  20 */   private static String objetFacture = "facture";
/*  21 */   private static String objetFactureF = "factureF";
/*  22 */   private static String tableRecetteLC = "recettesLC";
/*  23 */   private static String tableFactureLC = "factureLigneCredit";
/*  24 */   private static String tableFactureFLC = "FactureFournisseurLC";
/*  25 */   private static String tableDepenseLC = "sortieFF";
/*  26 */   private static String idFournAuto = "clt1";
/*  27 */   private static String objFactureProf = "FactureProfFournisseur";
/*  28 */   private static String objetBc = "BC";
/*  29 */   private static String objetCDetailFactProf = "detFactProf";
/*  30 */   private static String objetDetailBC = "detBC";
/*  31 */   private static String objetDetailFactFourn = "detFactF";
/*  32 */   private static String dedFactProfFourn = "DedFACTUREProfFOURNISSEUR";
/*  33 */   private static String DetailLcCree = "0";
/*  34 */   private static String DetailLcValide = "1";
/*  35 */   private static String objetDedBc = "DedBc";
/*  36 */   private static String objetLcDetMvt = "LcDetailMvtCaisse";
/*  37 */   private static String objetLcDetDed = "LcDetailDed";
/*  38 */   private static String objetLcDetOp = "LcDetailop";
/*  39 */   private static String objetOpFf = "OPFACTUREFOURNISSEUR";
/*  40 */   private static String objetDed = "ded";
/*  41 */   private static String objetOp = "ORDONNERPAYEMENT";
/*  42 */   private static String objetLcDetail = "LcDetails";
/*  43 */   private static String tableDetailBC = "detailBC";
/*  44 */   private static String objetMvtCaisse = "mvtCaisse";
/*  45 */   private static String objectDetailFPF = "detailFPF";
/*  46 */   public static String objetFactureFournisseur = "FactureFournisseur";
/*  47 */   private static String opFactureFournisseur = "OPFACTUREFOURNISSEUR";
/*  48 */   private static String objetLigneCredit = "LigneCredit";
/*  49 */   private static String objetLigneCreditRecette = "LigneCreditRecette";
/*  50 */   private static String visaOp = "VISAORDREPAYEMENT";
/*  51 */   private static String visaOr = "VISAOR";
/*  52 */   public static String typeOpFacture = "facture";
/*  53 */   public static String typeOpNormale = "normale";
/*  54 */   public static String tableVisaOp = "VISAORDREPAYEMENT";
/*  55 */   public static String objetFactureClient = "FACTURECLIENT";
/*  56 */   public static String tableOrFcLc = "ORFCLC";
/*  57 */   public static String tableFactureCLC = "FactureClientLC";
/*  58 */   public static String factureClient = "FACTURECLIENT";
/*     */   
/*     */   public static final String constanteTiersStock = "TIERS1";
/*     */   
/*     */   public static final String constantePeriode = "T";
/*     */   
/*     */   public static final String idDirectionTamatave = "DIR3";
/*     */   public static final String idDirectionMarovintsy = "DIR00001";
/*     */   public static final String idDirectionAntsirakambo = "DIR00002";
/*     */   public static final String roleadminarticle = "adminarticle";
/*     */   public static final String typeInventaire = "tpi1";
/*     */   public static final String constanteEntreeStock = "MVT000002";
/*     */   public static final String constanteSortieStock = "MVT000003";
/*     */   public static final String constanteReintegrStock = "MVT000001";
/*     */   public static final String conge = "CONGE";
/*     */   public static final String mouvement = "MOUVEMENT";
/*     */   public static final String depart = "DEPART";
/*     */   public static final String deplacement = "DEPLACEMENT";
/*     */   public static final String deces = "DECES";
/*     */   public static final String etatCreer = "1";
/*     */   public static final String DEFAULT_TYPE_MVT = "tpmvt2";
/*     */   public static final String DEFAULT_TYPE_MVT_ENTREE = "tpmvt1";
/*  80 */   public static final Double IndiceNonAgri = Double.valueOf(0.8681D);
/*  81 */   public static final Double HeureNonAgri = Double.valueOf(173.33D);
/*     */   
/*  83 */   public static int COMPTA_COMPTE_GEN_MAX_CHAR = 13;
/*  84 */   public static int COMPTA_COMPTE_ANAL_MAX_CHAR = 17;
/*  85 */   public static String COMPTA_TYPE_COMPTE_GENERAL = "1";
/*  86 */   public static String COMPTA_TYPE_COMPTE_AUTRE = "2";
/*  87 */   public static String COMPTA_TYPE_COMPTE_ANALYTIQUE = "3";
/*  88 */   public static String iddevise = "Ar";
/*  89 */   public static String modepaiement = "pay1";
/*     */   public static final String modePaiementEspece = "pay1";
/*  91 */   public static String adresseUniv = "Lot II B 220 Andoharanofotsy";
/*  92 */   public static String numeroUniv = "+261 33 03 300 32";
/*  93 */   public static String lienUniv = "www.ituniversity-mg.com<";
/*  94 */   public static String typeMvt = "1";
/*     */   public static final String ID_ECOLE_AUTRE = "ECO000101";
/*     */   public static final String ID_PAYS_DEFAULT = "PAYS1";
/*     */   public static final String ID_OPTIONNE_DEFAULT = "all";
/*     */   public static final String ID_OPTIONS_DEV = "OPT3";
/*     */   public static final String ID_OPTIONS_DEV_LIB = "dev";
/*     */   public static final String ID_PROM_16 = "PROMO000027";
/*     */   public static final String DEFAULT_AGENCE = "ag006";
/* 102 */   public static String regul = "TP1";
/* 103 */   public static String typeDepenseRegul = "TD14";
/* 104 */   public static int userValideRegul = 18;
/*     */   public static final String idEntite = "BE052";
/*     */   public static final String DEFAULTTYPEECOLE = "TPE1";
/* 107 */   public static String OPTION_GENERAL_ITC = "OPTGEN03";
/* 108 */   public static String OPTIONNE_ITC = "itc";
/* 109 */   private static String idEntiteITU = "BE052";
/* 110 */   private static String idEntiteITC = "BE000423";
/*     */   private static final String magasinDefaut = "STM000027";
/*     */   public static final String magasinDistribution = "STM00001";
/*     */   public static final String magasinDistributionPort = "STM000037";
/*     */   private static final int seuilValue = 4;
/*     */   public static final String journalVente = "8";
/*     */   public static final String idEntiteAutres = "ent4";
/* 117 */   private static final String[] branches = new String[] { "MEDBRA0025", "MEDBRA005", "MEDBRA002", "MEDBRA006" };
/* 118 */   public static String familleEnfant = "enfant";
/* 119 */   public static int ageMineur = 21;
/*     */   public static final String actionOrdonnance = "ACTEMP002";
/*     */   public static final String actionPrescription = "ACTEMP001";
/*     */   public static final String avoirNonPrise = "TYPEAV0002";
/* 123 */   public static String idRoleGestionnaire = "gestionnaire";
/*     */   public static final String idAvoir = "AV01";
/*     */   public static final String typeAvoir = "TYPEAV0001";
/*     */   public static final int prioriteUrgent = 3;
/* 127 */   public static String idoperateurInfirmier = "PRESD0002";
/* 128 */   public static String idoperateurDoceteur = "PRESD0001";
/*     */   public static final String financeTypeAnnulation = "3";
/*     */   public static final String journalCaisseRecette = "5";
/*     */   public static final String journalCaisseDepense = "4";
/*     */   public static final String idMvtSortie = "tpmvt2";
/*     */   public static final String idMvtEntree = "tpmvt1";
/*     */   public static final String compteReversement = "7777777";
/*     */   public static final String caisseReverser = "CAIS7777777";
/* 136 */   public static String idRoleInfirmiere = "infirmiere";
/*     */   public static final int prioriteNormal = 1;
/*     */   public static final String typeBesoinDefaut = "tpb2";
/* 139 */   public static String typeIntervalJour = "Journalier";
/* 140 */   public static String typeIntervalHebdo = "Hebdomadaire";
/* 141 */   public static String typeIntervalbimensuel = "Bi-mensuel";
/* 142 */   public static String typeIntervalMensuel = "Mensuel";
/*     */   public static String getCaisseReverser() {
/* 144 */     return "CAIS7777777";
/*     */   }
/*     */   public static String[] getBranches() {
/* 147 */     return branches;
/*     */   }
/*     */   public static int getSeuilValue() {
/* 150 */     return 4;
/*     */   }
/*     */   
/*     */   public static int getUserValideRegul() {
/* 154 */     return userValideRegul;
/*     */   }
/*     */   public static String getTypeDepenseRegul() {
/* 157 */     return typeDepenseRegul;
/*     */   }
/*     */   public static Double getHeureNonAgri() {
/* 160 */     return HeureNonAgri;
/*     */   }
/*     */   
/*     */   public static Double getIndiceNonAgri() {
/* 164 */     return IndiceNonAgri;
/*     */   }
/*     */   
/*     */   public static String getIdTypeLCDepense() {
/* 168 */     return idTypeLCDepense;
/*     */   }
/*     */   
/*     */   public static String getDetailLcCree() {
/* 172 */     return DetailLcCree;
/*     */   }
/*     */   
/*     */   public static String getDetailLcValide() {
/* 176 */     return DetailLcValide;
/*     */   }
/*     */   
/*     */   public static String getIdTypeLCRecette() {
/* 180 */     return idTypeLCRecette;
/*     */   }
/*     */   
/*     */   public static String getIdRoleDirecteur() {
/* 184 */     return idRoleDirecteur;
/*     */   }
/*     */   
/*     */   public static String[] getMois() {
/* 188 */     return mois;
/*     */   }
/*     */   
/*     */   public static String[] getMoisRang() {
/* 192 */     return moisRang;
/*     */   }
/*     */   
/*     */   public static String getObjetDepense() {
/* 196 */     return objetDepense;
/*     */   }
/*     */   
/*     */   public static String getObjetRecette() {
/* 200 */     return objetRecette;
/*     */   }
/*     */   
/*     */   public static String getObjetFacture() {
/* 204 */     return objetFacture;
/*     */   }
/*     */   
/*     */   public static String getObjetFactureF() {
/* 208 */     return objetFactureF;
/*     */   }
/*     */   
/*     */   public static String getTableRecetteLC() {
/* 212 */     return tableRecetteLC;
/*     */   }
/*     */   
/*     */   public static String getTableFactureLC() {
/* 216 */     return tableFactureLC;
/*     */   }
/*     */   
/*     */   public static String getTableFactureFLC() {
/* 220 */     return tableFactureFLC;
/*     */   }
/*     */   
/*     */   public static String getTableDepenseLC() {
/* 224 */     return tableDepenseLC;
/*     */   }
/*     */   
/*     */   public static String getIdFournAuto() {
/* 228 */     return idFournAuto;
/*     */   }
/*     */   
/*     */   public static String getObjFactureProf() {
/* 232 */     return objFactureProf;
/*     */   }
/*     */   
/*     */   public static String getObjetBc() {
/* 236 */     return objetBc;
/*     */   }
/*     */   
/*     */   public static String getObjetCDetailFactProf() {
/* 240 */     return objetCDetailFactProf;
/*     */   }
/*     */   
/*     */   public static String getObjetDetailBC() {
/* 244 */     return objetDetailBC;
/*     */   }
/*     */   
/*     */   public static String getObjetDetailFactFourn() {
/* 248 */     return objetDetailFactFourn;
/*     */   }
/*     */   
/*     */   public static String getDedFactProfFourn() {
/* 252 */     return dedFactProfFourn;
/*     */   }
/*     */   
/*     */   public static void setObjetDedBc(String objetDedBce) {
/* 256 */     objetDedBc = objetDedBce;
/*     */   }
/*     */   
/*     */   public static String getObjetDedBc() {
/* 260 */     return objetDedBc;
/*     */   }
/*     */   
/*     */   public static void setObjetLcDetMvt(String objetLcDetMvte) {
/* 264 */     objetLcDetMvt = objetLcDetMvte;
/*     */   }
/*     */   
/*     */   public static String getObjetLcDetMvt() {
/* 268 */     return objetLcDetMvt;
/*     */   }
/*     */   
/*     */   public static String getObjetLcDetDed() {
/* 272 */     return objetLcDetDed;
/*     */   }
/*     */   
/*     */   public static String getObjetLcDetOp() {
/* 276 */     return objetLcDetOp;
/*     */   }
/*     */   
/*     */   public static String getObjetOpFf() {
/* 280 */     return objetOpFf;
/*     */   }
/*     */   
/*     */   public static String getObjetDed() {
/* 284 */     return objetDed;
/*     */   }
/*     */   
/*     */   public static String getObjetOp() {
/* 288 */     return objetOp;
/*     */   }
/*     */   
/*     */   public static String getObjetLcDetail() {
/* 292 */     return objetLcDetail;
/*     */   }
/*     */   
/*     */   public static String getTableDetailBC() {
/* 296 */     return tableDetailBC;
/*     */   }
/*     */   
/*     */   public static String getObjetMvtCaisse() {
/* 300 */     return objetMvtCaisse;
/*     */   }
/*     */   
/*     */   public static String getObjectDetailFPF() {
/* 304 */     return objectDetailFPF;
/*     */   }
/*     */   
/*     */   public static String getObjetFactureFournisseur() {
/* 308 */     return objetFactureFournisseur;
/*     */   }
/*     */   
/*     */   public static String getOpFactureFournisseur() {
/* 312 */     return opFactureFournisseur;
/*     */   }
/*     */   
/*     */   public static String getObjetLigneCredit() {
/* 316 */     return objetLigneCredit;
/*     */   }
/*     */   
/*     */   public static String getObjetLigneCreditRecette() {
/* 320 */     return objetLigneCreditRecette;
/*     */   }
/*     */   
/*     */   public static String getVisaOp() {
/* 324 */     return visaOp;
/*     */   }
/*     */   
/*     */   public static String getVisaOr() {
/* 328 */     return visaOr;
/*     */   }
/*     */   
/*     */   public static String getIdEntiteITU() {
/* 332 */     return idEntiteITU;
/*     */   }
/*     */   
/*     */   public static void setIdEntiteITU(String idEntiteITU) {
/* 336 */     Constante.idEntiteITU = idEntiteITU;
/*     */   }
/*     */   
/*     */   public static String getIdEntiteITC() {
/* 340 */     return idEntiteITC;
/*     */   }
/*     */   
/*     */   public static void setIdEntiteITC(String idEntiteITC) {
/* 344 */     Constante.idEntiteITC = idEntiteITC;
/*     */   }
/*     */   
/*     */   public static String getMagasinDefaut() {
/* 348 */     return "STM000027";
/*     */   }
/*     */   public static String getIdEntiteAutres() {
/* 351 */     return "ent4";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\Constante.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */