/*    */ package affichage;
/*    */ 
/*    */ 
/*    */ public class ChampCompte
/*    */   extends Champ
/*    */ {
/*    */   public ChampCompte() {
/*  8 */     setPageAppelComplete(getAc_classeMapping(), getAc_valeur(), getAc_nomTable());
/*    */   }
/*    */ 
/*    */   
/*    */   public ChampCompte(String nomChamp, Formulaire f) throws Exception {
/* 13 */     super(nomChamp);
/* 14 */     setFormulaire(f);
/* 15 */     if (f.isEstFille() == true) {
/*    */ 
/*    */       
/* 18 */       Champ.setPageAppelCompletePropre(f.getChampFille(nomChamp), "mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", "");
/*    */     
/*    */     }
/*    */     else {
/*    */       
/* 23 */       Champ c = f.getChamp(nomChamp);
/* 24 */       if (c != null)
/*    */       {
/* 26 */         c.setPageAppelCompletePropre("mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", "");
/*    */       }
/* 28 */       setPageAppelCompletePropre("mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", "");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public ChampCompte(String nomChamp, Formulaire f, String aWhere) throws Exception {
/* 34 */     super(nomChamp);
/* 35 */     setFormulaire(f);
/* 36 */     if (f.isEstFille() == true) {
/*    */ 
/*    */       
/* 39 */       Champ.setPageAppelCompletePropre(f.getChampFille(nomChamp), "mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", aWhere);
/*    */     
/*    */     }
/*    */     else {
/*    */       
/* 44 */       Champ c = f.getChamp(nomChamp);
/* 45 */       if (c != null)
/*    */       {
/* 47 */         c.setPageAppelCompletePropre("mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", aWhere);
/*    */       }
/* 49 */       setPageAppelCompletePropre("mg.cnaps.compta.ComptaCompte", "compte", "compta_compte", "", "", aWhere);
/*    */     } 
/*    */   }
/*    */   
/*    */   public ChampCompte(String nomChamp, String ac_classeMapping, String ac_valeur, String ac_nomTable) {
/* 54 */     super(nomChamp);
/* 55 */     setAc_classeMapping(ac_classeMapping);
/* 56 */     setAc_valeur(ac_valeur);
/* 57 */     setAc_nomTable(ac_nomTable);
/* 58 */     setPageAppelCompletePropre(getAc_classeMapping(), getAc_valeur(), getAc_nomTable(), "", "", "");
/*    */   }
/*    */ 
/*    */   
/*    */   public ChampCompte(String nomChamp, String ac_classeMapping, String ac_valeur, String ac_nomTable, String aWhere) {
/* 63 */     super(nomChamp);
/* 64 */     setAc_classeMapping(ac_classeMapping);
/* 65 */     setAc_valeur(ac_valeur);
/* 66 */     setAc_nomTable(ac_nomTable);
/* 67 */     setPageAppelCompletePropre(getAc_classeMapping(), getAc_valeur(), getAc_nomTable(), "", "", aWhere);
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChampCompte.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */