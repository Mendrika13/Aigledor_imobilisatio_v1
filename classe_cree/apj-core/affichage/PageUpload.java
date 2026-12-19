/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import bean.ListeColonneTable;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Time;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.apache.commons.fileupload.FileItem;
/*     */ import org.apache.commons.fileupload.disk.DiskFileItem;
/*     */ import user.UserEJB;
/*     */ import utilitaire.Utilitaire;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PageUpload
/*     */   extends PageInsert
/*     */ {
/*     */   protected HashMap<String, String> valeurFromFileUpload;
/*     */   protected List<FileItem> fileItems;
/*     */   
/*     */   public PageUpload() {}
/*     */   
/*     */   public PageUpload(ClassMAPTable o, HttpServletRequest req, UserEJB u) throws Exception {
/*  31 */     setBase(o);
/*  32 */     setReq(req);
/*  33 */     setUtilisateur(u);
/*  34 */     makeFormulaire();
/*     */   }
/*     */   
/*     */   public PageUpload(ClassMAPTable o, HttpServletRequest req) throws Exception {
/*  38 */     setBase(o);
/*  39 */     setReq(req);
/*     */   }
/*     */   
/*     */   public PageUpload(DiskFileItem[] items) throws Exception {
/*  43 */     init(items);
/*  44 */     setBase(getInitiale());
/*     */   }
/*     */   
/*     */   public HashMap<String, String> getValeurFromFileUpload() {
/*  48 */     return this.valeurFromFileUpload;
/*     */   }
/*     */   
/*     */   public List<FileItem> getFileItems() {
/*  52 */     return this.fileItems;
/*     */   }
/*     */   
/*     */   protected ClassMAPTable getInitiale() throws Exception {
/*  56 */     String classe = getValeur("classe");
/*  57 */     return (ClassMAPTable)Class.forName(classe).newInstance();
/*     */   }
/*     */   
/*     */   public String getValeur(String nom) throws Exception {
/*  61 */     return this.valeurFromFileUpload.get(nom);
/*     */   }
/*     */   
/*     */   private void init(DiskFileItem[] items) throws Exception {
/*  65 */     this.valeurFromFileUpload = new HashMap<>();
/*  66 */     this.fileItems = new ArrayList<>();
/*  67 */     for (DiskFileItem diskFileItem : items) {
/*  68 */       if (diskFileItem.isFormField()) {
/*  69 */         this.valeurFromFileUpload.put(diskFileItem.getFieldName(), diskFileItem.getString("UTF-8"));
/*     */       } else {
/*  71 */         this.fileItems.add(diskFileItem);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ClassMAPTable getObjectAvecValeur() throws Exception {
/*     */     try {
/*  78 */       if (this.valeurFromFileUpload == null) {
/*  79 */         return super.getObjectAvecValeur();
/*     */       }
/*  81 */       Field[] tempChamp = ListeColonneTable.getFieldListeHeritage(getBase());
/*  82 */       for (int i = 0; i < tempChamp.length; i++) {
/*  83 */         Field f = tempChamp[i];
/*  84 */         String valeur = getValeur(f.getName());
/*  85 */         if (valeur != null) {
/*     */ 
/*     */           
/*  88 */           getBase().setMode("modif");
/*  89 */           if (f.getType().getName().compareToIgnoreCase("java.lang.String") == 0) {
/*  90 */             CGenUtil.setValChamp(getBase(), f, valeur);
/*     */           }
/*  92 */           if (f.getType().getName().compareToIgnoreCase("java.sql.Date") == 0) {
/*  93 */             CGenUtil.setValChamp(getBase(), f, Utilitaire.string_date("dd/MM/yyyy", valeur));
/*     */           }
/*  95 */           if (f.getType().getName().compareToIgnoreCase("java.lang.Double") == 0) {
/*  96 */             CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */           }
/*     */           
/*  99 */           if (f.getType().getName().compareToIgnoreCase("java.lang.Integer") == 0) {
/* 100 */             if (valeur == null || valeur.compareToIgnoreCase("") == 0) {
/* 101 */               CGenUtil.setValChamp(getBase(), f, new Integer(0));
/*     */             } else {
/* 103 */               CGenUtil.setValChamp(getBase(), f, new Integer(valeur));
/*     */             } 
/*     */           }
/* 106 */           if (f.getType().getName().compareToIgnoreCase("float") == 0) {
/* 107 */             CGenUtil.setValChamp(getBase(), f, new Float(Utilitaire.stringToFloat(valeur)));
/*     */           }
/* 109 */           if (f.getType().getName().compareToIgnoreCase("double") == 0) {
/* 110 */             CGenUtil.setValChamp(getBase(), f, new Double(Utilitaire.stringToDouble(valeur)));
/*     */           }
/* 112 */           if (f.getType().getName().compareToIgnoreCase("int") == 0) {
/* 113 */             CGenUtil.setValChamp(getBase(), f, new Integer(Utilitaire.stringToInt(valeur)));
/*     */           }
/* 115 */           if (f.getType().getName().compareToIgnoreCase("java.sql.Time") == 0) {
/* 116 */             String[] val = valeur.split(":");
/* 117 */             CGenUtil.setValChamp(getBase(), f, new Time(
/* 118 */                   Integer.parseInt(val[0]), Integer.parseInt(val[1]), Integer.parseInt(val[2])));
/*     */           } 
/*     */         } 
/*     */       } 
/* 122 */       String nomTable = getValeur("nomtable");
/* 123 */       if (nomTable != null) {
/* 124 */         getBase().setNomTable(nomTable);
/*     */       }
/* 126 */       return getBase();
/* 127 */     } catch (NumberFormatException n) {
/* 128 */       throw new Exception("format de nombre invalide");
/* 129 */     } catch (Exception e) {
/* 130 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\PageUpload.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */