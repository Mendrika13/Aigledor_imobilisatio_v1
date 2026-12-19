/*    */ package web.servlet;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import user.UserEJB;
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
/*    */ @WebServlet(name = "DeletePj", urlPatterns = {"/DeletePj"})
/*    */ public class DeletePj
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 26 */     String idtodelete = request.getParameter("idpj");
/* 27 */     String nomtable = request.getParameter("nomtable");
/* 28 */     String procedure = request.getParameter("procedure");
/* 29 */     String but = request.getParameter("but");
/* 30 */     String bute = request.getParameter("bute");
/* 31 */     String id = request.getParameter("id");
/* 32 */     String enfant = request.getParameter("enfant");
/* 33 */     String dossier = request.getParameter("dossier");
/* 34 */     UserEJB u = null;
/*    */     try {
/* 36 */       u = (UserEJB)request.getSession().getAttribute("u");
/* 37 */       u.deleteUploadedPj(nomtable, idtodelete);
/* 38 */       String lien = request.getSession().getAttribute("lien").toString();
/* 39 */       response.sendRedirect(request.getContextPath() + "/pages/" + lien + "?but=" + but + "&bute=" + bute + "&id=" + id + "&nomtable=" + nomtable + "&procedure=" + procedure + "&enfant=" + enfant + "&dossier=" + dossier);
/* 40 */     } catch (Exception ex) {
/* 41 */       ex.printStackTrace();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 48 */     processRequest(request, response);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 54 */     processRequest(request, response);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getServletInfo() {
/* 59 */     return "Short description";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\DeletePj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */