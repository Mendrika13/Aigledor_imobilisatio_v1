/*     */ package utilitaire;
/*     */ 
/*     */ import java.io.OutputStream;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.List;
/*     */ import javax.servlet.ServletOutputStream;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.poi.openxml4j.opc.OPCPackage;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFDocument;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFParagraph;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFRun;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFTable;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFTableCell;
/*     */ import org.apache.poi.xwpf.usermodel.XWPFTableRow;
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
/*     */ public class WordUtil
/*     */ {
/*     */   public void generateWordByTemplateTableTable(String docSource, Object[] o, String docName, HttpServletResponse response) throws Exception {
/*  53 */     XWPFDocument doc = new XWPFDocument(OPCPackage.open(docSource));
/*  54 */     for (int i = 0; i < o.length; i++) {
/*  55 */       generateWordByTemplateTable(doc, o[i]);
/*     */     }
/*  57 */     response.setContentType("text/plain");
/*  58 */     response.setContentType("application/ms-word");
/*  59 */     response.setHeader("Content-disposition", "attachment;fileName=" + docName + ".docx");
/*  60 */     ServletOutputStream servletOutputStream = response.getOutputStream();
/*  61 */     doc.write((OutputStream)servletOutputStream);
/*  62 */     servletOutputStream.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void generateWordByTemplate(XWPFDocument doc, Object o, String docName) throws Exception {
/*  73 */     String[] listColonne = Utilitaire.getNomColonne(o);
/*  74 */     String[] listColonneUpper = toUpperFirst(listColonne);
/*  75 */     for (XWPFParagraph p : doc.getParagraphs()) {
/*  76 */       List<XWPFRun> runs = p.getRuns();
/*  77 */       if (runs != null) {
/*  78 */         for (XWPFRun r : runs) {
/*  79 */           String text = r.getText(0);
/*  80 */           for (int i = 0; i < listColonne.length; i++) {
/*  81 */             if (text.contains(listColonne[i])) {
/*  82 */               Method methodGet = getMethodObject(o, listColonneUpper[i], "get");
/*  83 */               text = text.replace(listColonne[i], (String)methodGet.invoke(o, null));
/*  84 */               r.setText(text);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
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
/*     */   public void generateWordByTemplateTable(XWPFDocument doc, Object o) throws Exception {
/* 102 */     String[] listColonne = Utilitaire.getNomColonne(o);
/* 103 */     String[] listColonneUpper = toUpperFirst(listColonne);
/* 104 */     for (XWPFTable tbl : doc.getTables()) {
/* 105 */       for (XWPFTableRow row : tbl.getRows()) {
/* 106 */         for (XWPFTableCell cell : row.getTableCells()) {
/* 107 */           for (XWPFParagraph p : cell.getParagraphs()) {
/* 108 */             for (XWPFRun r : p.getRuns()) {
/* 109 */               String text = r.getText(0);
/* 110 */               for (int i = 0; i < listColonne.length; i++) {
/* 111 */                 if (text.contains(listColonne[i])) {
/* 112 */                   Method methodGet = getMethodObject(o, listColonneUpper[i], "get");
/* 113 */                   text = text.replace(listColonne[i], String.valueOf(methodGet.invoke(o, null)));
/* 114 */                   r.setText(text, 0);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] toUpperFirst(String[] list) {
/* 131 */     String[] listUpper = new String[list.length];
/* 132 */     for (int i = 0; i < list.length; i++) {
/* 133 */       char[] separe = list[i].toCharArray();
/* 134 */       String up = new String(list[i].toUpperCase());
/* 135 */       char[] upper = up.toCharArray();
/* 136 */       separe[0] = upper[0];
/* 137 */       listUpper[i] = new String(separe);
/*     */     } 
/* 139 */     return listUpper;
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
/*     */   public Method getMethodObject(Object o, String attribut, String fonction) throws Exception {
/*     */     try {
/* 153 */       Method[] listeMethods = o.getClass().getMethods();
/* 154 */       int nb = listeMethods.length;
/* 155 */       for (int a = 0; a < nb; a++) {
/* 156 */         if (listeMethods[a].getName().equals(fonction + attribut)) {
/* 157 */           return listeMethods[a];
/*     */         }
/*     */       } 
/* 160 */       return null;
/*     */     }
/* 162 */     catch (Exception e) {
/* 163 */       throw new Exception("Erreur dans WordUtil getMethodObject :" + e.getMessage());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\WordUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */