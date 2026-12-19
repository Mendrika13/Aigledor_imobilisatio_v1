/*    */ package affichage;
/*    */ 
/*    */ public class ChampCompteRecherchePrecis
/*    */   extends Champ {
/*    */   public ChampCompteRecherchePrecis() {
/*  6 */     setRecherchePrecis(true);
/*    */   }
/*    */   
/*    */   public ChampCompteRecherchePrecis(String nomChamp, Formulaire f) {
/* 10 */     super(nomChamp);
/* 11 */     setFormulaire(f);
/* 12 */     if (f != null) {
/* 13 */       Champ c = f.getChamp(nomChamp);
/* 14 */       if (c != null)
/* 15 */         c.setRecherchePrecis(true); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChampCompteRecherchePrecis.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */