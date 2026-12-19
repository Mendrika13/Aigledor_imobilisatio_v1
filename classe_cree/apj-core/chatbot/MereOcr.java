/*     */ package chatbot;
/*     */ 
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonParser;
/*     */ import com.google.gson.JsonSyntaxException;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ public class MereOcr
/*     */ {
/*     */   String daty;
/*     */   String idOrigine;
/*     */   String idMagasin;
/*     */   String designation;
/*     */   
/*     */   public static MereOcr extractOcr(String jsonResponse) {
/*  21 */     Gson gson = new Gson();
/*  22 */     JsonParser parser = new JsonParser();
/*     */     
/*  24 */     JsonArray array = parser.parse(jsonResponse).getAsJsonArray();
/*     */     
/*  26 */     for (JsonElement element : array) {
/*  27 */       JsonObject obj = element.getAsJsonObject();
/*  28 */       JsonObject content = obj.getAsJsonObject("content");
/*  29 */       JsonArray parts = content.getAsJsonArray("parts");
/*     */       
/*  31 */       for (JsonElement part : parts) {
/*  32 */         JsonObject partObj = part.getAsJsonObject();
/*  33 */         if (partObj.has("text")) {
/*  34 */           String text = partObj.get("text").getAsString();
/*     */           
/*  36 */           String json = extractJsonFromMarkdown(text);
/*  37 */           if (json == null) json = text;
/*     */           
/*     */           try {
/*  40 */             return (MereOcr)gson.fromJson(json, MereOcr.class);
/*  41 */           } catch (JsonSyntaxException e) {
/*  42 */             System.err.println("Invalid JSON: " + json);
/*  43 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  49 */     throw new IllegalArgumentException("No valid JSON found in response.");
/*     */   }
/*     */   List<FilleOcr> details; String type; double montant; String beneficiaire; String typeDepense;
/*     */   
/*     */   private static String extractJsonFromMarkdown(String markdownText) {
/*  54 */     Pattern pattern = Pattern.compile("```json\\s*(\\{.*?})\\s*```", 32);
/*  55 */     Matcher matcher = pattern.matcher(markdownText);
/*  56 */     if (matcher.find()) {
/*  57 */       return matcher.group(1);
/*     */     }
/*  59 */     return null;
/*     */   }
/*     */   
/*     */   public String getDaty() {
/*  63 */     return this.daty;
/*     */   }
/*     */   
/*     */   public void setDaty(String daty) {
/*  67 */     this.daty = daty;
/*     */   }
/*     */   
/*     */   public String getIdOrigine() {
/*  71 */     return this.idOrigine;
/*     */   }
/*     */   
/*     */   public void setIdOrigine(String idOrigine) {
/*  75 */     this.idOrigine = idOrigine;
/*     */   }
/*     */   
/*     */   public String getIdMagasin() {
/*  79 */     return this.idMagasin;
/*     */   }
/*     */   
/*     */   public void setIdMagasin(String idMagasin) {
/*  83 */     this.idMagasin = idMagasin;
/*     */   }
/*     */   
/*     */   public String getDesignation() {
/*  87 */     return this.designation;
/*     */   }
/*     */   
/*     */   public void setDesignation(String designation) {
/*  91 */     this.designation = designation;
/*     */   }
/*     */   
/*     */   public List<FilleOcr> getDetails() {
/*  95 */     return this.details;
/*     */   }
/*     */   
/*     */   public void setDetails(List<FilleOcr> details) {
/*  99 */     this.details = details;
/*     */   }
/*     */   
/*     */   public String getType() {
/* 103 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(String type) {
/* 107 */     this.type = type;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getMontant() {
/* 112 */     return this.montant;
/*     */   }
/*     */   
/*     */   public void setMontant(double montant) {
/* 116 */     this.montant = montant;
/*     */   }
/*     */   
/*     */   public String getBeneficiaire() {
/* 120 */     return this.beneficiaire;
/*     */   }
/*     */   
/*     */   public void setBeneficiaire(String beneficiaire) {
/* 124 */     this.beneficiaire = beneficiaire;
/*     */   }
/*     */   
/*     */   public String getTypeDepense() {
/* 128 */     return this.typeDepense;
/*     */   }
/*     */   
/*     */   public void setTypeDepense(String typeDepense) {
/* 132 */     this.typeDepense = typeDepense;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\MereOcr.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */