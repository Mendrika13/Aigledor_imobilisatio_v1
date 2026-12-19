/*     */ package historique;
/*     */ 
/*     */ import bean.Champ;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.sql.Connection;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Historique_valeur
/*     */   extends ClassMAPTable
/*     */ {
/*     */   private String id;
/*     */   private String idhisto;
/*     */   private String refhisto;
/*     */   private String nom_table;
/*     */   private String nom_classe;
/*     */   private String val1;
/*     */   private String val2;
/*     */   private String val3;
/*     */   private String val4;
/*     */   private String val5;
/*     */   private String val6;
/*     */   private String val7;
/*     */   private String val8;
/*     */   private String val9;
/*     */   private String val10;
/*     */   private String val11;
/*     */   private String val12;
/*     */   private String val13;
/*     */   private String val14;
/*     */   private String val15;
/*     */   private String val16;
/*     */   private String val17;
/*     */   private String val18;
/*     */   
/*     */   private String[] getValeursArray() {
/*  41 */     return (String[])Arrays.<String>stream(new String[] { this.val1, this.val2, this.val3, this.val4, this.val5, this.val6, this.val7, this.val8, this.val9, this.val10, this.val11, this.val12, this.val13, this.val14, this.val15, this.val16, this.val17, this.val18, this.val19, this.val20, this.val21, this.val22, this.val23, this.val24, this.val25, this.val26, this.val27, this.val28, this.val29, this.val30, this.val31, this.val32, this.val33, this.val34, this.val35, this.val36, this.val37, this.val38, this.val39, this.val40
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  47 */         }).filter(v -> (v != null && !v.trim().isEmpty()))
/*  48 */       .toArray(x$0 -> new String[x$0]);
/*     */   }
/*     */   private String val19; private String val20; private String val21; private String val22; private String val23; private String val24; private String val25; private String val26; private String val27; private String val28; private String val29; private String val30; private String val31; private String val32; private String val33; private String val34; private String val35; private String val36; private String val37; private String val38; private String val39; private String val40; private String ipuser;
/*     */   
/*     */   public ClassMAPTable toClassMAPtable() throws Exception {
/*  53 */     ClassMAPTable retour = (ClassMAPTable)Class.forName(getNom_classe()).newInstance();
/*  54 */     Champ[] champs = ListeColonneTable.getFromListe(retour, null);
/*  55 */     String[] valeurs = getValeursArray();
/*  56 */     for (int i = 0; i < champs.length; i++) {
/*  57 */       if (valeurs[i] != null && !valeurs[i].trim().isEmpty()) {
/*  58 */         String[] parts = valeurs[i].split(":", 3);
/*  59 */         String fieldName = parts[0];
/*  60 */         String fieldValue = (parts.length > 1) ? parts[1] : null;
/*  61 */         String fieldLibValue = (parts.length > 2) ? parts[2] : null;
/*     */         try {
/*  63 */           if (fieldValue != null && fieldValue.trim().compareToIgnoreCase("null") != 0)
/*     */           {
/*  65 */             if (fieldLibValue != null) {
/*  66 */               retour.setValChamp(fieldName, fieldLibValue);
/*     */             } else {
/*  68 */               retour.setValChamp(fieldName, fieldValue);
/*     */             } 
/*     */           }
/*  71 */           retour.setIdHistoriqueValeur(getTuppleID());
/*  72 */           retour.setDateHistoriqueValeur(getDateHistoriqueValeur());
/*  73 */         } catch (Exception e) {
/*  74 */           System.err.println("Erreur lors de l'affectation du champ " + fieldName + " avec la valeur " + fieldValue + ": " + e
/*     */               
/*  76 */               .getMessage());
/*  77 */           e.printStackTrace();
/*  78 */           throw e;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTuppleID() {
/*  93 */     return getId();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAttributIDName() {
/* 101 */     return "id";
/*     */   }
/*     */   
/*     */   public void construirePK(Connection c) throws Exception {
/* 105 */     preparePk("VAL", "getSeqhistovaleur");
/* 106 */     setId(makePK(c));
/*     */   }
/*     */   
/*     */   public Historique_valeur() {
/* 110 */     setNomTable("historique_valeur");
/*     */   }
/*     */   
/*     */   public Historique_valeur(String idhisto, String refhisto, String nom_table, String nom_classe) {
/* 114 */     setNomTable("historique_valeur");
/* 115 */     setIdhisto(idhisto);
/* 116 */     setRefhisto(refhisto);
/* 117 */     setNom_table(nom_table);
/* 118 */     setNom_classe(nom_classe);
/*     */   }
/*     */   
/*     */   public Historique_valeur(String idhisto, String refhisto, String nom_table, String nom_classe, String val, String val1, String val2, String val3, String val4, String val5, String val6, String val7, String val8, String val9, String val10, String val11, String val12, String val13, String val14, String val15, String val16, String val17, String val18, String val19, String val20, String val21, String val22, String val23, String val24, String val25, String val26, String val27, String val28, String val29, String val30, String val31, String val32, String val33, String val34, String val35, String val36, String val37, String val38, String val39, String val40) {
/* 122 */     setNomTable("historique_valeur");
/* 123 */     setIdhisto(idhisto);
/* 124 */     setRefhisto(refhisto);
/* 125 */     setNom_table(nom_table);
/* 126 */     setNom_classe(nom_classe);
/* 127 */     setVal1(val1);
/* 128 */     setVal2(val2);
/* 129 */     setVal3(val3);
/* 130 */     setVal4(val4);
/* 131 */     setVal5(val5);
/* 132 */     setVal6(val6);
/* 133 */     setVal7(val7);
/* 134 */     setVal8(val8);
/* 135 */     setVal9(val9);
/* 136 */     setVal10(val10);
/* 137 */     setVal11(val11);
/* 138 */     setVal12(val12);
/* 139 */     setVal13(val13);
/* 140 */     setVal14(val14);
/* 141 */     setVal15(val15);
/* 142 */     setVal16(val16);
/* 143 */     setVal17(val17);
/* 144 */     setVal18(val18);
/* 145 */     setVal19(val19);
/* 146 */     setVal20(val20);
/* 147 */     setVal21(val21);
/* 148 */     setVal22(val22);
/* 149 */     setVal23(val23);
/* 150 */     setVal24(val24);
/* 151 */     setVal25(val25);
/* 152 */     setVal26(val26);
/* 153 */     setVal27(val27);
/* 154 */     setVal28(val28);
/* 155 */     setVal29(val29);
/* 156 */     setVal30(val30);
/* 157 */     setVal31(val31);
/* 158 */     setVal32(val32);
/* 159 */     setVal33(val33);
/* 160 */     setVal34(val34);
/* 161 */     setVal35(val35);
/* 162 */     setVal36(val36);
/* 163 */     setVal37(val37);
/* 164 */     setVal38(val38);
/* 165 */     setVal39(val39);
/* 166 */     setVal40(val40);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getId() {
/* 173 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setId(String id) {
/* 180 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIdhisto() {
/* 187 */     return this.idhisto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIdhisto(String idhisto) {
/* 194 */     this.idhisto = idhisto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRefhisto() {
/* 201 */     return this.refhisto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRefhisto(String refhisto) {
/* 208 */     this.refhisto = refhisto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNom_table() {
/* 215 */     return this.nom_table;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNom_table(String nom_table) {
/* 222 */     this.nom_table = nom_table;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNom_classe() {
/* 229 */     return this.nom_classe;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNom_classe(String nom_classe) {
/* 236 */     this.nom_classe = nom_classe;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal1() {
/* 243 */     return this.val1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal1(String val1) {
/* 250 */     this.val1 = val1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal2() {
/* 257 */     return this.val2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal2(String val2) {
/* 264 */     this.val2 = val2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal3() {
/* 271 */     return this.val3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal3(String val3) {
/* 278 */     this.val3 = val3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal4() {
/* 285 */     return this.val4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal4(String val4) {
/* 292 */     this.val4 = val4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal5() {
/* 299 */     return this.val5;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal5(String val5) {
/* 306 */     this.val5 = val5;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal6() {
/* 313 */     return this.val6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal6(String val6) {
/* 320 */     this.val6 = val6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal7() {
/* 327 */     return this.val7;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal7(String val7) {
/* 334 */     this.val7 = val7;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal8() {
/* 341 */     return this.val8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal8(String val8) {
/* 348 */     this.val8 = val8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal9() {
/* 355 */     return this.val9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal9(String val9) {
/* 362 */     this.val9 = val9;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal10() {
/* 369 */     return this.val10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal10(String val10) {
/* 376 */     this.val10 = val10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal11() {
/* 383 */     return this.val11;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal11(String val11) {
/* 390 */     this.val11 = val11;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal12() {
/* 397 */     return this.val12;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal12(String val12) {
/* 404 */     this.val12 = val12;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal13() {
/* 411 */     return this.val13;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal13(String val13) {
/* 418 */     this.val13 = val13;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal14() {
/* 425 */     return this.val14;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal14(String val14) {
/* 432 */     this.val14 = val14;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal15() {
/* 439 */     return this.val15;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal15(String val15) {
/* 446 */     this.val15 = val15;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal16() {
/* 453 */     return this.val16;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal16(String val16) {
/* 460 */     this.val16 = val16;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal17() {
/* 467 */     return this.val17;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal17(String val17) {
/* 474 */     this.val17 = val17;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal18() {
/* 481 */     return this.val18;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal18(String val18) {
/* 488 */     this.val18 = val18;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal19() {
/* 495 */     return this.val19;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal19(String val19) {
/* 502 */     this.val19 = val19;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal20() {
/* 509 */     return this.val20;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal20(String val20) {
/* 516 */     this.val20 = val20;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal21() {
/* 523 */     return this.val21;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal21(String val21) {
/* 530 */     this.val21 = val21;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal22() {
/* 537 */     return this.val22;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal22(String val22) {
/* 544 */     this.val22 = val22;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal23() {
/* 551 */     return this.val23;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal23(String val23) {
/* 558 */     this.val23 = val23;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal24() {
/* 565 */     return this.val24;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal24(String val24) {
/* 572 */     this.val24 = val24;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal25() {
/* 579 */     return this.val25;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal25(String val25) {
/* 586 */     this.val25 = val25;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal26() {
/* 593 */     return this.val26;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal26(String val26) {
/* 600 */     this.val26 = val26;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal27() {
/* 607 */     return this.val27;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal27(String val27) {
/* 614 */     this.val27 = val27;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal28() {
/* 621 */     return this.val28;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal28(String val28) {
/* 628 */     this.val28 = val28;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal29() {
/* 635 */     return this.val29;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal29(String val29) {
/* 642 */     this.val29 = val29;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal30() {
/* 649 */     return this.val30;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal30(String val30) {
/* 656 */     this.val30 = val30;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal31() {
/* 663 */     return this.val31;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal31(String val31) {
/* 670 */     this.val31 = val31;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal32() {
/* 677 */     return this.val32;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal32(String val32) {
/* 684 */     this.val32 = val32;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal33() {
/* 691 */     return this.val33;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal33(String val33) {
/* 698 */     this.val33 = val33;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal34() {
/* 705 */     return this.val34;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal34(String val34) {
/* 712 */     this.val34 = val34;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal35() {
/* 719 */     return this.val35;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal35(String val35) {
/* 726 */     this.val35 = val35;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal36() {
/* 733 */     return this.val36;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal36(String val36) {
/* 740 */     this.val36 = val36;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal37() {
/* 747 */     return this.val37;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal37(String val37) {
/* 754 */     this.val37 = val37;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal38() {
/* 761 */     return this.val38;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal38(String val38) {
/* 768 */     this.val38 = val38;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal39() {
/* 775 */     return this.val39;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal39(String val39) {
/* 782 */     this.val39 = val39;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getVal40() {
/* 789 */     return this.val40;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVal40(String val40) {
/* 796 */     this.val40 = val40;
/*     */   }
/*     */   
/*     */   public String getIpuser() {
/* 800 */     return this.ipuser;
/*     */   }
/*     */   
/*     */   public void setIpuser(String ipuser) {
/* 804 */     this.ipuser = ipuser;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\Historique_valeur.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */