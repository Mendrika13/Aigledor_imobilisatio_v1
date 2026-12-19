/*    */ package web.servlet;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.IOException;
/*    */ import java.sql.Connection;
/*    */ import javax.servlet.ServletException;
/*    */ import javax.servlet.annotation.WebServlet;
/*    */ import javax.servlet.http.HttpServlet;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import org.json.JSONException;
/*    */ import org.json.JSONObject;
/*    */ import user.UserEJB;
/*    */ import utilitaire.UtilDB;
/*    */ 
/*    */ 
/*    */ 
/*    */ @WebServlet(name = "KanbanDupliqueCardServlet", urlPatterns = {"/kanban/duplique"})
/*    */ public class KanbanDupliqueCardServlet
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
/* 24 */     resp.setContentType("application/json;charset=UTF-8");
/* 25 */     req.setCharacterEncoding("UTF-8");
/* 26 */     resp.setCharacterEncoding("UTF-8");
/*    */     
/* 28 */     UserEJB u = (UserEJB)req.getSession().getAttribute("u");
/*    */     
/* 30 */     StringBuilder jsonBody = new StringBuilder();
/* 31 */     try (BufferedReader reader = req.getReader()) {
/*    */       String line;
/* 33 */       while ((line = reader.readLine()) != null) {
/* 34 */         jsonBody.append(line);
/*    */       }
/*    */     } 
/*    */     
/* 38 */     try (Connection c = (new UtilDB()).GetConn()) {
/* 39 */       JSONObject json = new JSONObject(jsonBody.toString());
/*    */       
/* 41 */       String cardId = json.getString("cardId");
/* 42 */       String table = json.getString("table");
/* 43 */       String classe = json.getString("classe");
/*    */ 
/*    */       
/* 46 */       System.out.println("KANBAN DUPLIQUE:");
/* 47 */       System.out.println("cardId = " + cardId);
/* 48 */       System.out.println("table = " + table);
/* 49 */       System.out.println("classe = " + classe);
/*    */       
/* 51 */       ClassMAPTable cm = (ClassMAPTable)Class.forName(classe).newInstance();
/* 52 */       cm.setNomTable(table);
/* 53 */       cm.setTuppleId(cardId);
/* 54 */       cm = cm.getById(cardId, table, c);
/*    */       
/* 56 */       cm.dupliquerSansBase();
/* 57 */       cm.setTuppleId(null);
/* 58 */       cm = cm.createObject(String.valueOf(u.getUser().getRefuser()), c);
/*    */       
/* 60 */       System.out.println("NEW IDD = " + cm.getTuppleID());
/*    */       
/* 62 */       JSONObject response = new JSONObject();
/* 63 */       response.put("success", true);
/* 64 */       response.put("message", cm.getTuppleID());
/*    */       
/* 66 */       resp.getWriter().write(response.toString());
/* 67 */     } catch (Exception e) {
/* 68 */       e.printStackTrace();
/*    */       
/* 70 */       JSONObject response = new JSONObject();
/*    */       try {
/* 72 */         response.put("success", false);
/* 73 */         response.put("message", e.getMessage());
/* 74 */       } catch (JSONException ex) {
/* 75 */         throw new RuntimeException(ex);
/*    */       } 
/*    */       
/* 78 */       resp.getWriter().write(response.toString());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\KanbanDupliqueCardServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */