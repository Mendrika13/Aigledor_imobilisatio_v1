/*    */ package web.servlet;
/*    */ 
/*    */ import java.io.File;
/*    */ import utilitaire.ChiffreLettre;
/*    */ import utilitaire.Utilitaire;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UtilitaireFormat
/*    */ {
/*    */   public static String generateEntete(String titre, String logo, String width, String height) {
/* 36 */     String htmlStringEntete = "<html><head><title></title></head><body>";
/* 37 */     htmlStringEntete = htmlStringEntete + "<table width='100%' border='0' cellpadding='0' cellspacing='0' style='margin-bottom:15px;'>";
/* 38 */     htmlStringEntete = htmlStringEntete + "<tr>";
/* 39 */     htmlStringEntete = htmlStringEntete + "<td width='25%' align='left' valign='middle'>";
/* 40 */     if (logo != null && !logo.trim().isEmpty() && (new File(logo)).exists()) {
/* 41 */       htmlStringEntete = htmlStringEntete + "<img width='" + width + "' height='" + height + "' src='" + logo + "'/>";
/*    */     }
/* 43 */     htmlStringEntete = htmlStringEntete + "</td>";
/* 44 */     htmlStringEntete = htmlStringEntete + "<td width='75%' align='center' valign='middle'>";
/* 45 */     if (titre != null && !titre.trim().isEmpty() && !"null".equalsIgnoreCase(titre.trim())) {
/* 46 */       htmlStringEntete = htmlStringEntete + "<h3><b>" + titre.trim() + "</b></h3>";
/*    */     }
/* 48 */     htmlStringEntete = htmlStringEntete + "</td>";
/* 49 */     htmlStringEntete = htmlStringEntete + "</tr>";
/* 50 */     htmlStringEntete = htmlStringEntete + "</table>";
/* 51 */     htmlStringEntete = htmlStringEntete + "<br/>";
/* 52 */     return htmlStringEntete;
/*    */   }
/*    */   
/*    */   public static String generateEntete(String titre, String logo) {
/* 56 */     return generateEntete(titre, logo, "124px", "42px");
/*    */   }
/*    */   
/*    */   public static String generateBasPage(int nombre, double montant) {
/* 60 */     String htmlStringBasPage = "<div align='left'><h5>Arr&ecirc;t&eacute; le nombre &agrave; " + Utilitaire.formaterSansVirgule(nombre) + "</h5>";
/* 61 */     if (montant > 0.0D) {
/* 62 */       htmlStringBasPage = htmlStringBasPage + "<h5>Arr&ecirc;t&eacute; le pr&eacute;sent &eacute;tat &agrave; la somme de " + ChiffreLettre.convertRealToString(montant) + " Ariary</h5>";
/*    */     }
/* 64 */     htmlStringBasPage = htmlStringBasPage + "</div>";
/* 65 */     return htmlStringBasPage;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\UtilitaireFormat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */