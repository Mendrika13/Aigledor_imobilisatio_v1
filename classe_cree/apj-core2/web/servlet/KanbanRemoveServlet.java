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
/*    */ import utilitaire.UtilDB;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @WebServlet(name = "KanbanRemoveServlet", urlPatterns = {"/kanban/remove"})
/*    */ public class KanbanRemoveServlet
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
/* 24 */     resp.setContentType("application/json;charset=UTF-8");
/* 25 */     req.setCharacterEncoding("UTF-8");
/* 26 */     resp.setCharacterEncoding("UTF-8");
/*    */ 
/*    */ 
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
/* 56 */       cm.deleteToTable(c);
/*    */       
/* 58 */       JSONObject response = new JSONObject();
/* 59 */       response.put("success", true);
/* 60 */       response.put("message", cm.getTuppleID());
/*    */       
/* 62 */       resp.getWriter().write(response.toString());
/* 63 */     } catch (Exception e) {
/* 64 */       e.printStackTrace();
/*    */       
/* 66 */       JSONObject response = new JSONObject();
/*    */       try {
/* 68 */         response.put("success", false);
/* 69 */         response.put("message", e.getMessage());
/* 70 */       } catch (JSONException ex) {
/* 71 */         throw new RuntimeException(ex);
/*    */       } 
/*    */       
/* 74 */       resp.getWriter().write(response.toString());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\KanbanRemoveServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */