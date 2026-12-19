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
/*    */ @WebServlet(name = "KanbanUpdateServlet", urlPatterns = {"/kanban/update"})
/*    */ public class KanbanUpdateServlet
/*    */   extends HttpServlet
/*    */ {
/*    */   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
/* 24 */     resp.setContentType("application/json;charset=UTF-8");
/* 25 */     req.setCharacterEncoding("UTF-8");
/* 26 */     resp.setCharacterEncoding("UTF-8");
/*    */     
/* 28 */     StringBuilder jsonBody = new StringBuilder();
/* 29 */     try (BufferedReader reader = req.getReader()) {
/*    */       String line;
/* 31 */       while ((line = reader.readLine()) != null) {
/* 32 */         jsonBody.append(line);
/*    */       }
/*    */     } 
/*    */     
/* 36 */     try (Connection c = (new UtilDB()).GetConn()) {
/* 37 */       JSONObject json = new JSONObject(jsonBody.toString());
/*    */       
/* 39 */       String cardId = json.getString("cardId");
/* 40 */       String oldGroupId = json.optString("oldGroupId", null);
/* 41 */       String newGroupId = json.optString("newGroupId", null);
/* 42 */       String newGroupLabel = json.optString("newGroupLabel");
/* 43 */       String table = json.getString("table");
/* 44 */       String classe = json.getString("classe");
/* 45 */       String colonne = json.getString("colonne");
/*    */ 
/*    */       
/* 48 */       System.out.println("KANBAN MOVE:");
/* 49 */       System.out.println("cardId = " + cardId);
/* 50 */       System.out.println("oldGroupId = " + oldGroupId);
/* 51 */       System.out.println("newGroupId = " + newGroupId);
/* 52 */       System.out.println("table = " + table);
/* 53 */       System.out.println("classe = " + classe);
/* 54 */       System.out.println("colonne = " + colonne);
/*    */       
/* 56 */       ClassMAPTable cm = (ClassMAPTable)Class.forName(classe).newInstance();
/* 57 */       cm.setNomTable(table);
/* 58 */       cm.setTuppleId(cardId);
/*    */       
/* 60 */       cm.changerDyn(cm, colonne, newGroupId, oldGroupId);
/*    */       
/* 62 */       JSONObject response = new JSONObject();
/* 63 */       response.put("success", true);
/* 64 */       response.put("message", cardId + " est maintenant " + newGroupLabel);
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


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\KanbanUpdateServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */