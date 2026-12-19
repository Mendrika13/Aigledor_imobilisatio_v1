/*    */ package web.servlet;
/*    */ 
/*    */ import bean.CGenUtil;
/*    */ import bean.ClassMAPTable;
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.GsonBuilder;
/*    */ import java.awt.AWTException;
/*    */ import java.io.IOException;
/*    */ import java.io.PrintWriter;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import notification.Notification;
/*    */ import user.UserEJB;
/*    */ 
/*    */ @WebServlet(name = "Notification", urlPatterns = {"/Notification"})
/*    */ public class NotificationServlet
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 25 */     response.setContentType("text/html;charset=UTF-8");
/* 26 */     try (PrintWriter out = response.getWriter()) {
/* 27 */       out.println("<!DOCTYPE html>");
/* 28 */       out.println("<html>");
/* 29 */       out.println("<head>");
/* 30 */       out.println("<title>Servlet Notification</title>");
/* 31 */       out.println("</head>");
/* 32 */       out.println("<body>");
/* 33 */       out.println("<h1>Servlet Notification at " + request.getContextPath() + "</h1>");
/* 34 */       out.println("</body>");
/* 35 */       out.println("</html>");
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 42 */     if (request.getParameter("notifSys") != null) {
/*    */       try {
/* 44 */         Notification.notifSys(request.getParameter("notifSys"));
/* 45 */       } catch (AWTException ex) {
/* 46 */         ex.printStackTrace();
/*    */       } 
/*    */       
/*    */       return;
/*    */     } 
/* 51 */     UserEJB u = (UserEJB)request.getSession().getAttribute("u");
/* 52 */     if (u == null) {
/*    */       return;
/*    */     }
/* 55 */     PrintWriter out = response.getWriter();
/* 56 */     response.setContentType("text/html");
/* 57 */     response.setHeader("Cache-control", "no-cache, no-store");
/* 58 */     response.setHeader("Pragma", "no-cache");
/* 59 */     response.setHeader("Expires", "-1");
/* 60 */     response.setHeader("Access-Control-Allow-Origin", "*");
/* 61 */     response.setHeader("Access-Control-Allow-Methods", "GET");
/* 62 */     response.setHeader("Access-Control-Allow-Headers", "Content-Type");
/* 63 */     response.setHeader("Access-Control-Max-Age", "86400");
/*    */     
/* 65 */     Gson gson = (new GsonBuilder()).create();
/* 66 */     Notification[] top5 = null;
/*    */     try {
/* 68 */       Notification notif = new Notification();
/* 69 */       notif.setNomTable("notificationlibnonlu");
/* 70 */       String where = " and receiver = '%s' order by etat asc, daty desc, heure desc";
/* 71 */       where = String.format(where, new Object[] { Integer.valueOf(u.getUser().getRefuser()) });
/* 72 */       Notification[] mesnotifs = (Notification[])CGenUtil.rechercher((ClassMAPTable)notif, null, null, where);
/* 73 */       int n = Math.min(mesnotifs.length, 5);
/* 74 */       top5 = new Notification[n];
/* 75 */       for (int i = 0; i < n; i++) {
/* 76 */         top5[i] = mesnotifs[i];
/*    */       }
/* 78 */     } catch (Exception ex) {
/* 79 */       ex.printStackTrace();
/*    */       try {
/* 81 */         throw ex;
/* 82 */       } catch (Exception ex1) {
/* 83 */         Logger.getLogger(NotificationServlet.class.getName()).log(Level.SEVERE, (String)null, ex1);
/*    */       } 
/*    */     } 
/* 86 */     String countryObj = gson.toJson(top5);
/* 87 */     out.println(countryObj);
/* 88 */     out.close();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 94 */     processRequest(request, response);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getServletInfo() {
/* 99 */     return "Short description";
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\NotificationServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */