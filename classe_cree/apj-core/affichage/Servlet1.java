/*    */ package affichage;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.PrintWriter;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ 
/*    */ public class Servlet1
/*    */   extends HttpServlet {
/*    */   private static final String CONTENT_TYPE = "text/html";
/*    */   
/*    */   public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 15 */     response.setContentType("text/html");
/* 16 */     PrintWriter out = response.getWriter();
/* 17 */     out.println("<html>");
/* 18 */     out.println("<head><title>Servlet1</title></head>");
/* 19 */     out.println("<body>");
/* 20 */     out.println("<p>The servlet has received a GET. This is the reply.</p>");
/* 21 */     out.println("</body></html>");
/*    */   }
/*    */   public void init() throws ServletException {}
/*    */   
/*    */   public void destroy() {}
/*    */   
/*    */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 28 */     response.setContentType("text/html;charset=UTF-8");
/* 29 */     PrintWriter out = response.getWriter();
/* 30 */     out.println("oidzhodhazoihd " + request.getParameter("num1"));
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Servlet1.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */