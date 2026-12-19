/*    */ package web.upload;
/*    */ 
/*    */ import bean.AdminGen;
/*    */ import bean.ClassMAPTable;
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.annotation.MultipartConfig;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import javax.servlet.http.HttpSession;
/*    */ import javax.servlet.http.Part;
/*    */ 
/*    */ 
/*    */ @WebServlet(name = "UploadFile", urlPatterns = {"/upload_excel"})
/*    */ @MultipartConfig(fileSizeThreshold = 1048576, maxFileSize = 10485760L, maxRequestSize = 20971520L)
/*    */ public class UploadFile
/*    */   extends HttpServlet
/*    */ {
/*    */   private static final String UPLOAD_DIR = "uploads";
/*    */   
/*    */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 25 */     System.out.println(getServletContext().getRealPath(""));
/* 26 */     String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
/* 27 */     String previousUrl = request.getRequestURL().toString().replace("upload_excel", request.getParameter("previousUrl"));
/*    */     
/* 29 */     File uploadDir = new File(uploadPath);
/* 30 */     String deploymentsPath = getDeploymentsPath(uploadDir) + File.separator + "uploads";
/* 31 */     File realUploadDir = new File(deploymentsPath);
/* 32 */     if (!realUploadDir.exists()) {
/* 33 */       realUploadDir.mkdirs();
/*    */     }
/*    */ 
/*    */     
/* 37 */     Part part = request.getPart("file");
/* 38 */     String fileName = extractFileName(request.getPart("file"));
/* 39 */     if (fileName != null && !fileName.isEmpty()) {
/* 40 */       File targetFile = new File(deploymentsPath + File.separator + fileName);
/* 41 */       if (targetFile.exists()) {
/* 42 */         targetFile.delete();
/*    */       }
/* 44 */       part.write(targetFile.getAbsolutePath());
/*    */     } 
/*    */     
/* 47 */     String filePath = deploymentsPath + File.separator + extractFileName(request.getPart("file"));
/* 48 */     HttpSession session = request.getSession();
/*    */     try {
/* 50 */       ClassMAPTable[] result = AdminGen.fromExcel(filePath, (ClassMAPTable)Class.forName(request.getParameter("classeUpload")).newInstance());
/* 51 */       session.setAttribute("resultat", result);
/* 52 */     } catch (Exception e) {
/* 53 */       e.printStackTrace();
/*    */     } 
/* 55 */     response.sendRedirect(previousUrl);
/*    */   }
/*    */   
/*    */   private String extractFileName(Part part) {
/* 59 */     String contentDisp = part.getHeader("content-disposition");
/* 60 */     for (String token : contentDisp.split(";")) {
/* 61 */       if (token.trim().startsWith("filename")) {
/* 62 */         return token.substring(token.indexOf("=") + 2, token.length() - 1);
/*    */       }
/*    */     } 
/* 65 */     return null;
/*    */   }
/*    */   
/*    */   public static String getDeploymentsPath(File fullPath) {
/* 69 */     File current = fullPath;
/*    */     
/* 71 */     while (current != null) {
/* 72 */       if (current.getName().equals("deployments") || current.getName().equals("webapps")) {
/* 73 */         return current.getAbsolutePath();
/*    */       }
/* 75 */       current = current.getParentFile();
/*    */     } 
/*    */     
/* 78 */     throw new IllegalStateException("Le dossier 'deployments' ou 'webapps' n'a pas Ã©tÃ© trouvÃ© dans le chemin : " + fullPath.getAbsolutePath());
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\we\\upload\UploadFile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */