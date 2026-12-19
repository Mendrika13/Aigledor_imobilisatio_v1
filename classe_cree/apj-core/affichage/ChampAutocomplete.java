/*    */ package affichage;
/*    */ 
/*    */ import constante.ConstanteAffichage;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChampAutocomplete
/*    */   extends Champ
/*    */ {
/*    */   private String idsuggestion;
/*    */   private String idliste;
/*    */   private String colonne;
/*    */   private String nomclasse;
/*    */   private String javascript;
/*    */   
/*    */   public ChampAutocomplete(String nom, String colonne, String nomclasse) {
/* 20 */     setNom(nom);
/* 21 */     setIdSuggestion("sugg" + nom);
/* 22 */     setIdListe("liste" + nom);
/* 23 */     setColonne(colonne);
/* 24 */     setNomClasse(nomclasse);
/* 25 */     String javascript = "onkeyup=\"showSuggestion(";
/* 26 */     javascript = javascript + "'" + nom + "', ";
/* 27 */     javascript = javascript + "'" + colonne + "',";
/* 28 */     javascript = javascript + "'" + nomclasse + "'";
/* 29 */     javascript = javascript + ")\"";
/* 30 */     javascript = javascript + " onkeypress=\"moveToList(event, 'liste" + nom + "')\"";
/* 31 */     setJavascript(javascript);
/*    */   }
/*    */   public ChampAutocomplete(String nom, String javascript, String idsuggestion, String idliste, String colonne, String nomclasse) {
/* 34 */     setNom(nom);
/* 35 */     setJavascript(javascript);
/* 36 */     setIdSuggestion(idsuggestion);
/* 37 */     setIdListe(idliste);
/* 38 */     setColonne(colonne);
/* 39 */     setNomClasse(nomclasse);
/*    */   }
/*    */   
/*    */   public String getIdSuggestion() {
/* 43 */     return this.idsuggestion;
/*    */   }
/*    */   public String getIdListe() {
/* 46 */     return this.idliste;
/*    */   }
/*    */   public String getColonne() {
/* 49 */     return this.colonne;
/*    */   }
/*    */   public String getNomClasse() {
/* 52 */     return this.nomclasse;
/*    */   }
/*    */   public String getJavascript() {
/* 55 */     return this.javascript;
/*    */   }
/*    */   
/*    */   public void setIdSuggestion(String idsuggestion) {
/* 59 */     this.idsuggestion = idsuggestion;
/*    */   }
/*    */   public void setIdListe(String idliste) {
/* 62 */     this.idliste = idliste;
/*    */   }
/*    */   public void setColonne(String colonne) {
/* 65 */     this.colonne = colonne;
/*    */   }
/*    */   public void setNomClasse(String nomclasse) {
/* 68 */     this.nomclasse = nomclasse;
/*    */   }
/*    */   public void setJavascript(String javascript) {
/* 71 */     this.javascript = javascript;
/*    */   }
/*    */   
/*    */   public void makeHtml() throws Exception {
/* 75 */     String temp = "";
/* 76 */     if (getType().compareTo(ConstanteAffichage.textarea) == 0) {
/*    */       
/* 78 */       temp = "<textarea data-type='String name=" + getNom() + " class=" + getCss() + "id=" + getNom() + "maxlength=" + getTaille() + " " + getJavascript() + " " + getAutre() + ">" + getValeur() + "</textarea>";
/*    */     }
/*    */     else {
/*    */       
/* 82 */       temp = "<input data-type='String name=" + getNom() + " type=" + getType() + " class=" + getCss() + "  id=" + getNom() + " value=\"" + getValeur() + "\" " + getJavascript() + " " + getAutre() + ">";
/*    */     } 
/* 84 */     temp = temp + "<div id=\"" + getIdSuggestion() + "\"></div>";
/* 85 */     setHtml(temp);
/*    */   }
/*    */   
/*    */   public static String makeSelectionEvent(String idchamp) {
/* 89 */     String javascript = "onclick=\"selection(";
/* 90 */     javascript = javascript + "'" + idchamp + "'";
/* 91 */     javascript = javascript + ")\"";
/* 92 */     javascript = javascript + "onkeydown=\"selectionEnter(event, '" + idchamp + "')\"";
/* 93 */     return javascript;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ChampAutocomplete.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */