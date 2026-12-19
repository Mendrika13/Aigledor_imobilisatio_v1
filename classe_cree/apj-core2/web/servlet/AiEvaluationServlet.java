/*    */ package web.servlet;
/*    */ 
/*    */ import affichage.Page;
/*    */ import java.io.IOException;
/*    */ import java.io.PrintWriter;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @WebServlet(name = "Evaluation", urlPatterns = {"/ai-evaluation"})
/*    */ public class AiEvaluationServlet
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 20 */     request.setCharacterEncoding("UTF-8");
/* 21 */     response.setContentType("text/plain; charset=UTF-8");
/*    */ 
/*    */     
/* 24 */     String prompt = request.getParameter("prompt");
/*    */     
/* 26 */     if (prompt == null || prompt.trim().isEmpty()) {
/* 27 */       response.setStatus(400);
/* 28 */       response.getWriter().write("Erreur : Aucun paramÃ¨tre 'prompt' reÃ§u.");
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/*    */     try {
/* 34 */       String apiUrl = request.getParameter("apiUrl");
/* 35 */       String apiKey = request.getParameter("apiKey");
/*    */ 
/*    */ 
/*    */       
/* 39 */       Page p = new Page();
/* 40 */       String evaluation = p.getEvaluation(apiUrl, apiKey, prompt);
/*    */ 
/*    */       
/* 43 */       PrintWriter out = response.getWriter();
/* 44 */       if (evaluation != null && !evaluation.isEmpty()) {
/* 45 */         response.setStatus(200);
/* 46 */         out.write(evaluation);
/*    */       } else {
/* 48 */         response.setStatus(500);
/* 49 */         out.write("Erreur : L'Ã©valuation est vide.");
/*    */       }
/*    */     
/* 52 */     } catch (Exception e) {
/* 53 */       e.printStackTrace();
/* 54 */       response.setStatus(500);
/* 55 */       response.getWriter().write("Erreur serveur : " + e.getMessage());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\AiEvaluationServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */