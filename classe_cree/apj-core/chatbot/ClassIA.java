/*    */ package chatbot;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public interface ClassIA {
/*    */   default String getNomTableIA() {
/*  7 */     return "";
/*    */   }
/*    */   default String getUrlSaisie() {
/* 10 */     return "";
/*    */   }
/*    */   default String getUrlListe() {
/* 13 */     return "";
/*    */   }
/*    */   default String getUrlAnalyse() {
/* 16 */     return "";
/*    */   }
/*    */   default ClassIA getClassSaisie() {
/* 19 */     return null;
/*    */   }
/*    */   default ClassIA getClassListe() {
/* 22 */     return null;
/*    */   }
/*    */   default ClassIA getClassAnalyse() {
/* 25 */     return null;
/*    */   } default String getSaisiePromptCompletion(Connection c) {
/* 27 */     return "";
/*    */   }
/*    */   static Class<? extends ClassIA> getCorrespondingClass(Class<? extends ClassIA>[] classes, String nomTable) throws Exception {
/* 30 */     for (Class<? extends ClassIA> classIA : classes) {
/* 31 */       ClassIA instance = classIA.newInstance();
/* 32 */       if (instance.getNomTableIA().equals(nomTable)) {
/* 33 */         return (Class)instance.getClass();
/*    */       }
/*    */     } 
/* 36 */     throw new Exception("Class linked to table " + nomTable + " not found");
/*    */   }
/*    */   static ClassIA getCorrespondingClass(Class<? extends ClassIA>[] classes, String nomTable, String type) throws Exception {
/* 39 */     for (Class<? extends ClassIA> classIA : classes) {
/* 40 */       ClassIA instance = classIA.newInstance();
/* 41 */       if (instance.getNomTableIA().equals(nomTable)) {
/* 42 */         switch (type) {
/*    */           case "saisie":
/* 44 */             return instance.getClassSaisie();
/*    */           case "liste":
/*    */           case "lister":
/* 47 */             return instance.getClassListe();
/*    */           case "analyse":
/* 49 */             return instance.getClassAnalyse();
/*    */         } 
/*    */       }
/*    */     } 
/* 53 */     throw new Exception("Class linked to table " + nomTable + " not found");
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\ClassIA.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */