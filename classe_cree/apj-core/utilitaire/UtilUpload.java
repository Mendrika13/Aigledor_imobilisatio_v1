/*     */ package utilitaire;
/*     */ 
/*     */ import bean.Constante;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.http.Part;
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
/*     */ public class UtilUpload
/*     */ {
/*     */   public String fileUploadWithDesiredFilePathAndName(HttpServletRequest request, HttpServletResponse response, String fileName_p, String redir) throws IOException, ServletException {
/*  36 */     InputStream inputStream = null;
/*  37 */     FileOutputStream outputStream = null;
/*  38 */     String fullName = "";
/*  39 */     String newFileName = "";
/*  40 */     boolean efaNandalo = false;
/*     */     
/*     */     try {
/*  43 */       for (Part part : request.getParts())
/*     */       {
/*  45 */         if (!efaNandalo) {
/*  46 */           inputStream = request.getPart(part.getName()).getInputStream();
/*  47 */           int i = inputStream.available();
/*  48 */           byte[] b = new byte[i];
/*  49 */           inputStream.read(b);
/*  50 */           String fileName = "";
/*  51 */           String partHeader = part.getHeader("content-disposition");
/*  52 */           for (String temp : part.getHeader("content-disposition").split(";")) {
/*     */             
/*  54 */             if (temp.trim().startsWith("filename"))
/*     */             {
/*  56 */               fileName = temp.substring(temp.indexOf('=') + 1).trim().replace("", "");
/*     */             }
/*     */           } 
/*  59 */           if (fileName_p != null && !fileName_p.isEmpty()) {
/*  60 */             String extension = fileName.substring(fileName.indexOf(".")).replace("\"", "");
/*  61 */             newFileName = (fileName_p + extension).replace("\"", "");
/*     */           } else {
/*  63 */             newFileName = fileName.replace("\"", "");
/*     */           } 
/*  65 */           String uploadDir = Constante.uploadDirLocation;
/*  66 */           fullName = uploadDir + "/" + newFileName;
/*  67 */           outputStream = new FileOutputStream(fullName);
/*  68 */           outputStream.write(b);
/*  69 */           inputStream.close();
/*     */         } 
/*  71 */         efaNandalo = true;
/*  72 */         System.out.println("File Uploaded successfully in " + fullName);
/*     */       }
/*     */     
/*     */     }
/*  76 */     catch (Exception e) {
/*     */       
/*  78 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/*  82 */       if (inputStream != null)
/*     */         
/*  84 */         try { inputStream.close(); } catch (Exception e) { e.printStackTrace(); }
/*     */          
/*  86 */       if (outputStream != null)
/*     */         
/*  88 */         try { outputStream.close(); } catch (Exception e) { e.printStackTrace(); }
/*     */          
/*  90 */       if (redir != null && !redir.isEmpty()) {
/*  91 */         response.sendRedirect(redir);
/*     */       }
/*     */     } 
/*     */     
/*  95 */     return newFileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getImagePathServ(String urlImage) {
/* 104 */     return Constante.uploadedDir + "/" + urlImage;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilUpload.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */