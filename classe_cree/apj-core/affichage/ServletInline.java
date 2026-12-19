/*    */ package affichage;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.ServletOutputStream;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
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
/*    */ @WebServlet(name = "ServletInline", urlPatterns = {"/pdfInline"})
/*    */ public class ServletInline
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void doPost(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
/* 31 */     ServletOutputStream servletOutputStream = arg1.getOutputStream();
/*    */     try {
/* 33 */       String id = arg0.getParameter("id");
/* 34 */       String str1 = arg0.getParameter("classe");
/*    */     }
/* 36 */     catch (Exception e) {
/* 37 */       e.printStackTrace();
/*    */     } finally {
/*    */       
/* 40 */       servletOutputStream.close();
/*    */     } 
/*    */   }
/*    */   
/*    */   protected void doGet(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {}
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\ServletInline.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */