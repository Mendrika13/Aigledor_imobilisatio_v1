/*     */ package utilitaire;
/*     */ 
/*     */ import bean.AdminGen;
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import mg.cnaps.configuration.Configuration;
/*     */ import net.sourceforge.jeval.EvaluationException;
/*     */ import net.sourceforge.jeval.Evaluator;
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
/*     */ public class UtilitaireFormule
/*     */ {
/*     */   public static double eval(String expression, HashMap<String, String> variables) throws EvaluationException {
/*  36 */     expression = expression.replace(",", ".");
/*  37 */     expression = expression.replace("[", "#{").replace("]", "}");
/*  38 */     return evalWithCurlyBrackets(expression, variables);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double evalWithCurlyBrackets(String expression, HashMap<String, String> variables) throws EvaluationException {
/*  49 */     Evaluator expr = new Evaluator();
/*  50 */     expr.setVariables(variables);
/*  51 */     String evaluate = expr.evaluate(expression);
/*  52 */     return Double.parseDouble(evaluate);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isFormuleWithBrackets(String expression) {
/*  60 */     return (expression.contains("[") && expression.contains("]"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] extractExpressionWithBrackets(String expression) throws Exception {
/*  69 */     Pattern p = Pattern.compile("\\[(.*?)\\]");
/*  70 */     Matcher m = p.matcher(expression);
/*  71 */     List<String> toRet = new ArrayList<>();
/*  72 */     int nb = 0;
/*  73 */     while (m.find()) {
/*  74 */       toRet.add(m.group(1));
/*  75 */       nb++;
/*     */     } 
/*  77 */     if (nb == 0) {
/*  78 */       throw new EvaluationException("Formula invalid, use Brackets []");
/*     */     }
/*  80 */     String[] ret = new String[toRet.size()];
/*  81 */     ret = toRet.<String>toArray(ret);
/*  82 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<String> getListeRubrique(String formule) throws Exception {
/*  87 */     List<String> retour = null;
/*     */     try {
/*  89 */       retour = new ArrayList<>();
/*     */       
/*  91 */       if (formule.contains("[") && formule.contains("]")) {
/*  92 */         String temp = "";
/*  93 */         boolean encours = false;
/*  94 */         for (int i = 0; i < formule.length(); i++) {
/*  95 */           if (formule.charAt(i) == '[' || encours) {
/*  96 */             if (formule.charAt(i + 1) == ']') {
/*  97 */               retour.add(temp);
/*  98 */               temp = new String("");
/*  99 */               encours = false;
/*     */             } else {
/* 101 */               encours = true;
/* 102 */               temp = temp + formule.charAt(i + 1);
/*     */             }
/*     */           
/*     */           }
/*     */         } 
/*     */       } 
/* 108 */     } catch (Exception e) {
/* 109 */       e.printStackTrace();
/* 110 */       throw e;
/*     */     } 
/* 112 */     return retour;
/*     */   }
/*     */   
/*     */   public static String[] getListeRubriqueTab(String formule) throws Exception {
/* 116 */     String[] retour = null;
/*     */     try {
/* 118 */       List<String> rep = getListeRubrique(formule);
/* 119 */       retour = new String[rep.size()];
/* 120 */       rep.toArray(retour);
/*     */     }
/* 122 */     catch (Exception e) {
/* 123 */       e.printStackTrace();
/* 124 */       throw e;
/*     */     } 
/* 126 */     return retour;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String remplacerRubriqueParChiffre(ClassMAPTable aCalc, String formule, ClassMAPTable[] lConfig) throws Exception {
/* 131 */     if (formule == null || formule.compareToIgnoreCase("") == 0) return ""; 
/* 132 */     String retour = formule;
/* 133 */     String valeur = "";
/*     */     
/*     */     try {
/* 136 */       String[] listeRub = getListeRubriqueTab(formule);
/*     */       
/* 138 */       for (String rub : listeRub)
/*     */       {
/* 140 */         valeur = rub;
/* 141 */         String[] sousRub = rub.split("::");
/*     */         
/* 143 */         if (sousRub.length > 1) {
/*     */ 
/*     */           
/* 146 */           if (sousRub[0].compareToIgnoreCase("Conf") == 0 || sousRub[0].compareToIgnoreCase("Configuration") == 0)
/*     */           {
/* 148 */             String[] splitPointPoint = sousRub[1].split("\\.\\.");
/* 149 */             String[] attrFiltre = { "id" };
/* 150 */             String[] attrValeur = { splitPointPoint[0] };
/* 151 */             Configuration conf = (Configuration)AdminGen.findUnique(lConfig, attrFiltre, attrValeur);
/* 152 */             if (conf == null) throw new Exception("Configuration inexistante"); 
/* 153 */             valeur = CGenUtil.getValeurFieldByMethod((ClassMAPTable)conf, "valmin").toString();
/* 154 */             if (splitPointPoint.length > 1 && splitPointPoint[1].compareToIgnoreCase("valmax") == 0) valeur = CGenUtil.getValeurFieldByMethod((ClassMAPTable)conf, "valmax").toString();
/*     */             
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 162 */           Object oval = CGenUtil.getValeurFieldByMethod(aCalc, rub);
/* 163 */           if (oval != null && oval instanceof Number) {
/* 164 */             valeur = oval.toString();
/*     */           }
/* 166 */           else if (oval != null) {
/* 167 */             valeur = "'" + oval.toString() + "'";
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 173 */         retour = retour.replace("[" + rub + "]", valeur);
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 178 */     catch (NoSuchMethodException nm) {
/*     */       
/* 180 */       return valeur;
/*     */     }
/* 182 */     catch (Exception e) {
/*     */       
/* 184 */       e.printStackTrace();
/* 185 */       return valeur;
/*     */     } 
/* 187 */     return retour;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilitaireFormule.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */