/*     */ package utilitaire;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConstanteEtat
/*     */ {
/*     */   public static final String journalConstatation = "46";
/*     */   public static final int etatNotificationLue = 2;
/*     */   public static final int etatNotificationNonLue = 1;
/*     */   public static final int etatTVAPaye = 8;
/*     */   private static final int etatPrivilegerRetourRelance = 2;
/*     */   private static final int etatRadie = 2;
/*     */   private static final int etatDossierAnnuler = -1;
/*     */   private static final int etatAnnuler = 0;
/*     */   private static final int etatEnAttente = 7;
/*     */   private static final int etatCreer = 1;
/*     */   private static final int etatMedicamentNonLivre = 1;
/*     */   private static final int etatMedicamentLivre = 2;
/*     */   private static final int etatDossierRecue = 2;
/*     */   public static final int constanteEtatFinaliser = 4;
/*     */   private static final int etatSituationdroitSuspendue = 8;
/*     */   private static final int etatSituationdroitBloquer = 9;
/*     */   private static final int etatCloture = 9;
/*     */   private static final int etatOvCloture = 9;
/*     */   private static final int etatTefCloture = 9;
/*     */   private static final int etatTefRejeter = 10;
/*     */   private static final int etatRejeter = 10;
/*     */   private static final int etatObjetRejeter = 10;
/*     */   private static final int etatRejetSupOp = 10;
/*     */   private static final int etatObjetValider = 11;
/*     */   private static final int etatImmoCondamne = 20;
/*     */   private static final int etatImmoCede = 30;
/*     */   private static final int etatValider = 11;
/*     */   private static final int etatValiderSupOp = 11;
/*     */   private static final int etatValiderSupOv = 11;
/*     */   private static final int etatValiderSupTef = 11;
/*     */   private static final int etatEcritureValider = 11;
/*     */   private static final int etatSituationdroitOK = 11;
/*     */   private static final int etatOpInclusOvCree = 12;
/*     */   private static final int etatEcritureGenerer = 15;
/*     */   private static final int etatEcritureCessionGenerer = 16;
/*     */   private static final int etatDemandePriseEnChargeDejaPrise = 17;
/*     */   private static final int etatDemandeConsultationDejaConsulte = 17;
/*     */   private static final int etatSituationdroitRappel = 18;
/*     */   private static final int etatOpInclusOvCloture = 19;
/*     */   private static final int etatTefEnCasOvCloturer = 19;
/*     */   private static final int etatOpInclusOvRejeter = 20;
/*     */   private static final int etatTefEnCasOpRejeter = 20;
/*     */   private static final int etatDnok = 21;
/*     */   private static final int etatOpInclusOvValide = 21;
/*     */   public static final int etatExpedition = 21;
/*     */   private static final int etatTefEnCasOpValider = 21;
/*     */   private static final int etatFinPlacement = 22;
/*     */   private static final int etatSituationdroitSuspensionAutoPMD = 28;
/*     */   private static final int etatTefEnCasOvRejeter = 30;
/*     */   private static final int etatTefEnCasOvValider = 31;
/*     */   private static final int etatSituationdroitSuspensionAutoBAF = 38;
/*     */   private static final int etatTalonDNOk = 41;
/*     */   private static final int etatTalonVentillationValider = 21;
/*     */   private static final int etatSituationdroitSuspensionAutoCIE = 48;
/*     */   private static final int etatPaye = 51;
/*     */   private static final int etatTefFictif = 61;
/*     */   private static final int etatEcritureContre = 100;
/*     */   private static final int etatPensSusp = 8;
/*     */   private static final int etatDemandeEnvoye = 3;
/*     */   private static final int etatDemandeRecue = 5;
/*     */   private static final int etatDemandeVise = 7;
/*     */   private static final int etatDemandeLivre = 9;
/*     */   private static final int etatDemandeAccepte = 11;
/*     */   private static final int etatDemandeLivraisonPrepare = 3;
/*     */   private static final int etatDemandeLivraisonEnvoye = 5;
/*     */   private static final int etatDemandeLivraisonRecue = 11;
/*     */   public static final int etatProforma = 8;
/*     */   public static final int etatBCTefCreer = 17;
/*     */   private static final int etatOvInclusTitreValider = 21;
/*     */   private static final int etatOvInclusTitreRejeter = 20;
/*     */   private static final int etatOvInclusTitreCree = 12;
/*     */   private static final int etatOpInclusTitreRejeter = 30;
/*     */   private static final int etatOpInclusTitreValider = 31;
/*     */   private static final int etatOpRecuParLeBeneficiaire = 31;
/*     */   private static final int etatOpMdpEspeceVerifier = 13;
/*     */   private static final int etatOpMdpEspeceValiderService = 23;
/*     */   private static final int etatEditionRecalculee = 15;
/*     */   private static final int etatEditionCloturee = 19;
/*     */   private static final String changement_indice = "TYD000005";
/*     */   private static final int etatSTCCreer = 24;
/*     */   private static final int etatSTCPayer = 34;
/*     */   private static final int etatRappelGenerer = 44;
/*     */   private static final int etatDebauche = -2;
/*     */   private static final String compteTva = "4456100";
/*     */   public static final int etatValideNonApprouve = 5;
/*     */   public static final String JournalReportNouveau = "COMP000015";
/*     */   private static final int etatconsulte = 21;
/*     */   public static final int etatterminerdocteur = 12;
/*     */   public static final int niveauinfirmiere = 2;
/*     */   public static final int niveaudocteur = 3;
/*     */   private static final int etatReverser = 15;
/*     */   private static final int etatOpMdpEspeceValiderSup = 33;
/*     */   
/*     */   public static int getEtatReverser() {
/* 112 */     return 15;
/*     */   }
/*     */   public static int getNiveaudocteur() {
/* 115 */     return 3;
/*     */   }
/*     */   
/*     */   public static int getNiveauinfirmiere() {
/* 119 */     return 2;
/*     */   }
/*     */   public static int getEtatterminerdocteur() {
/* 122 */     return 12;
/*     */   }
/*     */   public static int getEtatconsulte() {
/* 125 */     return 21;
/*     */   }
/*     */   
/*     */   public static String getJournalReportNouveau() {
/* 129 */     return "COMP000015";
/*     */   }
/*     */   public static String getCompteTVA() {
/* 132 */     return "4456100";
/*     */   }
/*     */   
/*     */   public static int getEtatDebauche() {
/* 136 */     return -2;
/*     */   }
/*     */   
/*     */   public static int getEtatEditionCloturee() {
/* 140 */     return 19;
/*     */   }
/*     */   
/*     */   public static String getChangement_indice() {
/* 144 */     return "TYD000005";
/*     */   }
/*     */   
/*     */   public static int getEtatSTCCreer() {
/* 148 */     return 24;
/*     */   }
/*     */   
/*     */   public static int getEtatSTCPayer() {
/* 152 */     return 34;
/*     */   }
/*     */   
/*     */   public static int getEtatOpMdpEspeceVerifier() {
/* 156 */     return 13;
/*     */   }
/*     */   
/*     */   public static int getEtatOpMdpEspeceValiderService() {
/* 160 */     return 23;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatOpMdpEspeceValiderSup() {
/* 165 */     return 33;
/*     */   }
/* 167 */   private static final int etatOpInclusTitreCreer = 32; private static final int etatOpRetournee = 41; public static final int etatOvValideSmsEnvoye = 61; private static final int etatTefInclusTitreValider = 41; private static final int etatTefInclusTitreRejeter = 40; private static final int etatVehiculeDisponible = 0; private static final int etatVehiculeMaintenance = 1; private static final int etatVehiculeEnDeplacement = 2; private static final int etatPlanningEntretienNonRealise = 0; private static final int etatPlanningEntretienRealise = 1; private static final int etatImmoRemiseMagasin = 16; public static final int paiePersonnelDebauche = 12; public static final int paiePersonnelDeces = 13; public static final int paiePersonnelDemission = 14; public static final int paiePersonnelRenvoi = 15; public static final int paiePersonnelRetraite = 16; public static final int paiePersonnelSuspension = 17; public static final int paieRubriqueCreer = 1; public static final int paieRubriqueValider = 11; private static int etatPretretour = 100; public static final int paieRubriqueAnnuler = 0; private static final int etatretourner = 16; private static final int etatReleveConstater = 20; private static final int etatRDeclarationConstater = 20; private static final int etatORPaye = 20; private static final int etatCmViseParDg = 9; private static final int etatCmViseParDc = 11; private static final int etatCmEnregistre = 15; private static final int etatJournalFermer = 15; private static final int etatGrandLivreDejaRepporte = 15; private static final int etatDossierRetourne = 8; private static final int etatTVACloturee = 9; private static final int etatArchiveDetruiser = 0; private static final int Etatdispatcher = 12; private static final int etatNonRecue = -1; private static final int etatEvalue = 9; private static final int etatCourrierRetourner = 30; private static final int etatCourrierRecu = 31; private static final int etatCourrierEntrant = 21;
/*     */   
/*     */   public static int getEtatOpRecuParLeBeneficiaire() {
/* 170 */     return 31;
/*     */   }
/*     */   private static final int etatCourrierSortant = 20; public static final int etatOpRepayer = -1; public static final int etatFormationRealise = 12; public static final int etatDossierValider = 9; public static final int etatRenteRadier = 3; private static final int etatLivreDisponible = 11; private static final int etatLivreIndisponible = 12; private static final int etatSupprimer = -11; private static final int etatCongeDemandeApprouve = 9; private static final int etatMissionTermine = 21; private static final int etatMissionApprouve = 9; public static final int etatChequeVerse = 6; public static final int etatVerse = 31; private static final int etatOrdoFait = 12; private static final int etatFait = 10; private static final int etatLivraison = 20; private static final int etatEncoursPayement = 30; private static final int cloture = 9; private static final int fait = 10; private static final int valider = 11; private static final int payer = 40; private static final int livrer = 20; private static final int effectuer = 12; private static final int etatRembourser = 5; private static final int etatAnnulerPayer = 6; private static final int etatACloturer = 8; private static final int etatALivrer = 12; public static final String etatreport = "5"; private static final int etatVoarayCuisinier = 10; private static final int ingdisponible = 11; private static final int ingindisponible = 1; private static final int updateEtat = -1; private static final int enCours = 3; private static final int payerAvance = 30; public static final int etatDemandeRechargeCarteValiderSup = 110; private static final int etatImmoAttribuer = 17; private static final int etatRejetSupOv = 10;
/*     */   public static final int etatEnvoye = 21;
/*     */   public static final int etatRecu = 31;
/*     */   
/*     */   public static int getEtatOpRetournee() {
/* 177 */     return 41;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatOrdoFait() {
/* 262 */     return 12;
/*     */   }
/*     */   public static int getEtatChequeVerse() {
/* 265 */     return 6;
/*     */   }
/*     */   
/*     */   public static int getEtatCourrierRetourner() {
/* 269 */     return 30;
/*     */   }
/*     */   
/*     */   public static int getEtatTVACloturee() {
/* 273 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatCongeDemandeApprouve() {
/* 277 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatMissionApprouve() {
/* 281 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatDossierValider() {
/* 285 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatCourrierRecu() {
/* 289 */     return 31;
/*     */   }
/*     */   
/*     */   public static int getEtatOpRepayer() {
/* 293 */     return -1;
/*     */   }
/*     */   
/*     */   public static int getEtatPrivilegerRetourRelance() {
/* 297 */     return 2;
/*     */   }
/*     */   
/*     */   public static int getEtatEvalue() {
/* 301 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatGrandLivreDejaRepporte() {
/* 305 */     return 15;
/*     */   }
/*     */   
/*     */   public static int getEtatJournalFermer() {
/* 309 */     return 15;
/*     */   }
/*     */   
/*     */   public static int getEtatCmViseParDg() {
/* 313 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatCmViseParDc() {
/* 317 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatCmEnregistre() {
/* 321 */     return 15;
/*     */   }
/*     */   
/*     */   public static int getEtatReleveConstater() {
/* 325 */     return 20;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatImmoRemiseMagasin() {
/* 330 */     return 16;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeLivre() {
/* 334 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeAccepte() {
/* 338 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeLivraisonPrepare() {
/* 342 */     return 3;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeLivraisonEnvoye() {
/* 346 */     return 5;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeLivraisonRecue() {
/* 350 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeEnvoye() {
/* 354 */     return 3;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeRecue() {
/* 358 */     return 5;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeVise() {
/* 362 */     return 7;
/*     */   }
/*     */   
/*     */   public static int getEtatTefInclusTitreValider() {
/* 366 */     return 41;
/*     */   }
/*     */   
/*     */   public static int getEtatTefInclusTitreRejeter() {
/* 370 */     return 40;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusTitreRejeter() {
/* 374 */     return 30;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusTitreValider() {
/* 378 */     return 31;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusTitreCreer() {
/* 382 */     return 32;
/*     */   }
/*     */   
/*     */   public static int getEtatOvInclusTitreValider() {
/* 386 */     return 21;
/*     */   }
/*     */   
/*     */   public static int getEtatOvInclusTitreRejeter() {
/* 390 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatOvInclusTitreCree() {
/* 394 */     return 12;
/*     */   }
/*     */   
/*     */   public static int getEtatPensSusp() {
/* 398 */     return 8;
/*     */   }
/*     */   
/*     */   public static int getEtatImmoCondamne() {
/* 402 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatImmoCede() {
/* 406 */     return 30;
/*     */   }
/*     */   
/*     */   public static int getEtatMedicamentLivre() {
/* 410 */     return 2;
/*     */   }
/*     */   
/*     */   public static int getEtatMedicamentNonLivre() {
/* 414 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getEtatDossierAnnuler() {
/* 418 */     return -1;
/*     */   }
/*     */   
/*     */   public static int getEtatEcritureContre() {
/* 422 */     return 100;
/*     */   }
/*     */   
/*     */   public static int getEtatDossierRecue() {
/* 426 */     return 2;
/*     */   }
/*     */   
/*     */   public static int getEtatPaye() {
/* 430 */     return 51;
/*     */   }
/*     */   
/*     */   public static int getEtatTalonDNOk() {
/* 434 */     return 41;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatEcritureCessionGenerer() {
/* 440 */     return 16;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandePriseEnChargeDejaPrise() {
/* 444 */     return 17;
/*     */   }
/*     */   
/*     */   public static int getEtatDemandeConsultationDejaConsulte() {
/* 448 */     return 17;
/*     */   }
/*     */   
/*     */   public static int getEtatImmoAttribuer() {
/* 452 */     return 17;
/*     */   }
/*     */   
/*     */   public static int getEtatDnok() {
/* 456 */     return 21;
/*     */   }
/*     */   
/*     */   public static String getSignificationSituationDroit(int situation) {
/* 460 */     if (situation == 28 || situation == 38 || situation == 48) {
/* 461 */       return "Suspension automatique";
/*     */     }
/* 463 */     if (situation == 11) {
/* 464 */       return "Situation ok";
/*     */     }
/* 466 */     if (situation == 8) {
/* 467 */       return "Suspendue";
/*     */     }
/* 469 */     if (situation == 9) {
/* 470 */       return "Bloquï¿½e";
/*     */     }
/* 472 */     if (situation == 18) {
/* 473 */       return "Rappel";
/*     */     }
/* 475 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatEcritureGenerer() {
/* 480 */     return 15;
/*     */   }
/*     */   
/*     */   public static int getEtatCreer() {
/* 484 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getEtatRejeter() {
/* 488 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatObjetRejeter() {
/* 492 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatEcritureValider() {
/* 496 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatSituationdroitOK() {
/* 500 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatSituationdroitSuspendue() {
/* 504 */     return 8;
/*     */   }
/*     */   
/*     */   public static int getEtatSituationdroitBloquer() {
/* 508 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatSituationdroitRappel() {
/* 512 */     return 18;
/*     */   }
/*     */   
/*     */   public static int getEtatTefEnCasOvCloturer() {
/* 516 */     return 19;
/*     */   }
/*     */   
/*     */   public static int getEtatTefEnCasOvValider() {
/* 520 */     return 31;
/*     */   }
/*     */   
/*     */   public static int getEtatTefRejeter() {
/* 524 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatObjetValider() {
/* 528 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatTefEnCasOvRejeter() {
/* 532 */     return 30;
/*     */   }
/*     */   
/*     */   public static int getEtatAnnuler() {
/* 536 */     return 0;
/*     */   }
/*     */   
/*     */   public static int getEtatTefEnCasOpValider() {
/* 540 */     return 21;
/*     */   }
/*     */   
/*     */   public static int getEtatValiderSupOp() {
/* 544 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatCloture() {
/* 548 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatTefCloture() {
/* 552 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatTefEnCasOpRejeter() {
/* 556 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusOvCree() {
/* 560 */     return 12;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusOvCloture() {
/* 564 */     return 19;
/*     */   }
/*     */   
/*     */   public static int getEtatOvCloture() {
/* 568 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusOvRejeter() {
/* 572 */     return 20;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getEtatRejetSupOv() {
/* 577 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatOpInclusOvValide() {
/* 581 */     return 21;
/*     */   }
/*     */   
/*     */   public static int getEtatValiderSupOv() {
/* 585 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatValiderSupTef() {
/* 589 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatRejetSupOp() {
/* 593 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatValider() {
/* 597 */     return 11;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatSituationdroitSuspensionAutoPMD() {
/* 607 */     return 28;
/*     */   }
/*     */   
/*     */   public static int getEtatFinPlacement() {
/* 611 */     return 22;
/*     */   }
/*     */   
/*     */   public static int getEtatTefFictif() {
/* 615 */     return 61;
/*     */   }
/*     */   
/*     */   public static String etatToChaine(String valeur) {
/* 619 */     int val = Utilitaire.stringToInt(valeur);
/* 620 */     if (val == getEtatAnnuler()) {
/* 621 */       return "<b style='color:orange'>ANNUL&Eacute;(E)</b>";
/*     */     }
/* 623 */     if (val == getEtatCloture()) {
/* 624 */       return "<b style='color:blue'>CLOTUR&Eacute;(E)</b>";
/*     */     }
/* 626 */     if (val == getEtatDebauche()) {
/* 627 */       return "<b style='color:grey'>DEBAUCH&Eacute;(E)</b>";
/*     */     }
/* 629 */     if (val == getEtatEditionCloturee()) {
/* 630 */       return "<b style='color:blue'>CL&Ocirc;TUR&Eacute;E</b>";
/*     */     }
/* 632 */     if (val == getEtatEditionRecalculee()) {
/* 633 */       return "<b style='color:grey'>RECALCUL&Eacute;E</b>";
/*     */     }
/* 635 */     if (val >= getEtatValider()) {
/* 636 */       return "<b style='color:green'>VIS&Eacute;(E)</b>";
/*     */     }
/* 638 */     if (val >= getEtatEnAttente()) {
/* 639 */       return "<b style='color:red'>VIS&Eacute;(E)</b>";
/*     */     }
/* 641 */     if (val >= getEtatPaye()) {
/* 642 */       return "<b style='color:red'>PAY&Eacute;(E)</b>";
/*     */     }
/* 644 */     if (val == getEtatRejeter()) {
/* 645 */       return "<b style='color:red'>REJET&Eacute;(E)</b>";
/*     */     }
/* 647 */     if (val == getEtatCreer()) {
/* 648 */       return "<b style='color:lightskyblue'>CR&Eacute;&Eacute;(E)</b>";
/*     */     }
/*     */ 
/*     */     
/* 652 */     if (val == getEtatEcritureGenerer()) {
/* 653 */       return "<b>ECRITURE ACQUISITION GENER&Eacute;(E)</b>";
/*     */     }
/* 655 */     if (val == getEtatEcritureCessionGenerer()) {
/* 656 */       return "<b>ECRITURE CESSION GENER&Eacute;(E)</b>";
/*     */     }
/*     */     
/* 659 */     if (val == getEtatDemandeConsultationDejaConsulte()) {
/* 660 */       return "<b>CONSULTATION GENER&Eacute;E POUR CETTE DEMANDE</b>";
/*     */     }
/* 662 */     if (val == getEtatMedicamentLivre()) {
/* 663 */       return "<b>Livr&eacute;</b>";
/*     */     }
/* 665 */     if (val == getEtatMedicamentNonLivre()) {
/* 666 */       return "<b>Non Livr&eacute;</b>";
/*     */     }
/* 668 */     if (val == getEtatFinPlacement()) {
/* 669 */       return "<b>Cl&ocirc;tur&eacute;</b>";
/*     */     }
/* 671 */     if (val == getEtatRappelGenerer()) {
/* 672 */       return "<b style='color:blue'>RAPPEL GENER&Eacute;</b>";
/*     */     }
/*     */     
/* 675 */     if (val == getEtatretourner()) {
/* 676 */       return "<b style='color:blue'>Retournï¿½/Rendu</b>";
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 709 */     if (val == getEtatTalonDNOk()) {
/* 710 */       return "<b style='color:blue'>TALON DN OK</b>";
/*     */     }
/* 712 */     return "<b>AUTRE</b>";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatSituationdroitSuspensionAutoBAF() {
/* 719 */     return 38;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatSituationdroitSuspensionAutoCIE() {
/* 726 */     return 48;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatEnAttente() {
/* 733 */     return 7;
/*     */   }
/*     */   
/*     */   public static int getEtatProforma() {
/* 737 */     return 8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatVehiculeDisponible() {
/* 744 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatVehiculeMaintenance() {
/* 751 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatVehiculeEnDeplacement() {
/* 758 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatTalonVentillationValider() {
/* 765 */     return 21;
/*     */   }
/*     */   
/*     */   public static int getConstanteEtatFinaliser() {
/* 769 */     return 4;
/*     */   }
/*     */   
/*     */   public static int getEtatBCTefCreer() {
/* 773 */     return 17;
/*     */   }
/*     */   
/*     */   public static int getEtatPlanningEntretienNonRealise() {
/* 777 */     return 0;
/*     */   }
/*     */   
/*     */   public static int getEtatPlanningEntretienRealise() {
/* 781 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getEtatretourner() {
/* 785 */     return 16;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatRadie() {
/* 792 */     return 2;
/*     */   }
/*     */   
/*     */   public static int getEtatDossierRetourne() {
/* 796 */     return 8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatArchiveDetruiser() {
/* 803 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatdispatcher() {
/* 810 */     return 12;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatNonRecue() {
/* 817 */     return -1;
/*     */   }
/*     */   
/*     */   public static int getEtatLivreDisponible() {
/* 821 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getEtatLivreIndisponible() {
/* 825 */     return 12;
/*     */   }
/*     */   
/*     */   public static int getEtatSupprimer() {
/* 829 */     return -11;
/*     */   }
/*     */   
/*     */   public static int getEtatPretRetour() {
/* 833 */     return etatPretretour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatRDeclarationConstater() {
/* 840 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatMissionTermine() {
/* 844 */     return 21;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatCourrierEntrant() {
/* 851 */     return 21;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatCourrierSortant() {
/* 858 */     return 20;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getEtatORPaye() {
/* 865 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatNotificationLue() {
/* 869 */     return 2;
/*     */   }
/*     */   
/*     */   public static int getEtatNotificationNonLue() {
/* 873 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getEtatRappelGenerer() {
/* 877 */     return 44;
/*     */   }
/*     */   
/*     */   public static int getEtatEditionRecalculee() {
/* 881 */     return 15;
/*     */   }
/*     */   
/*     */   public static int getEtatValideNonApprouve() {
/* 885 */     return 5;
/*     */   }
/*     */   
/*     */   public static int getPayerAvance() {
/* 889 */     return 30;
/*     */   }
/*     */   
/*     */   public static int getEnCours() {
/* 893 */     return 3;
/*     */   }
/*     */   
/*     */   public static int getIngdisponible() {
/* 897 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getIngindisponible() {
/* 901 */     return 1;
/*     */   }
/*     */   
/*     */   public static int getUpdateEtat() {
/* 905 */     return -1;
/*     */   }
/*     */   
/*     */   public static int getEtatVoarayCuisinier() {
/* 909 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatRembourser() {
/* 913 */     return 5;
/*     */   }
/*     */   
/*     */   public static int getEtatAnnulerPayer() {
/* 917 */     return 6;
/*     */   }
/*     */   
/*     */   public static int getEtatACloturer() {
/* 921 */     return 8;
/*     */   }
/*     */   
/*     */   public static int getEtatALivrer() {
/* 925 */     return 12;
/*     */   }
/*     */   
/*     */   public static String getEtatreport() {
/* 929 */     return "5";
/*     */   }
/*     */   
/*     */   public static int getEffectuer() {
/* 933 */     return 12;
/*     */   }
/*     */   
/*     */   public static int getCloture() {
/* 937 */     return 9;
/*     */   }
/*     */   
/*     */   public static int getFait() {
/* 941 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getValider() {
/* 945 */     return 11;
/*     */   }
/*     */   
/*     */   public static int getPayer() {
/* 949 */     return 40;
/*     */   }
/*     */   
/*     */   public static int getLivrer() {
/* 953 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatFait() {
/* 957 */     return 10;
/*     */   }
/*     */   
/*     */   public static int getEtatLivraison() {
/* 961 */     return 20;
/*     */   }
/*     */   
/*     */   public static int getEtatEncoursPayement() {
/* 965 */     return 30;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String etatToChaineLivraison(int valeur) {
/* 970 */     return etatToChaineLivraison(String.valueOf(valeur));
/*     */   }
/*     */   
/*     */   public static String etatToChaineLivraison(String valeur) {
/* 974 */     int val = Utilitaire.stringToInt(valeur);
/* 975 */     if (val == getEtatCreer()) return "Cr&eacute;e"; 
/* 976 */     if (val == getEtatValider()) return "Valid&eacute;"; 
/* 977 */     if (val == getEtatAnnuler()) return "Annul&eacute;"; 
/* 978 */     if (val == getEtatCloture()) return "Cl&ocirc;tur&eacute;"; 
/* 979 */     if (val == getEtatLivraison() || val == getEtatPaye()) return "Livr&eacute;e";
/*     */     
/* 981 */     if (val == getEtatFait()) return "Fait"; 
/* 982 */     if (val == getEtatRembourser()) return "Rembours&eacute;"; 
/* 983 */     if (val == getEtatACloturer()) return "A Cloturer"; 
/* 984 */     if (val == getEtatALivrer()) return "A Livrer"; 
/* 985 */     if (val == getEtatEncoursPayement()) return "<b style='color:yellow'>EN COURS DE PAIEMENT</b>"; 
/* 986 */     if (val == getPayerAvance()) return "Avance Pay&eacute;e"; 
/* 987 */     return "AUTRE";
/*     */   }
/*     */   
/*     */   public static int chaineToEtat(String chaine) {
/* 991 */     if (chaine.compareToIgnoreCase("cree") == 0) return getEtatCreer(); 
/* 992 */     if (chaine.compareToIgnoreCase("valide") == 0 || chaine.compareToIgnoreCase("cloture") == 0) return getEtatValider(); 
/* 993 */     int val = Utilitaire.stringToInt(chaine);
/* 994 */     if (val > 0) return val; 
/* 995 */     return 0;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\ConstanteEtat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */