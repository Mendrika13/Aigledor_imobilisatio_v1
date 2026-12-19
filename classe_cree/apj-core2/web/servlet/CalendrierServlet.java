/*     */ package web.servlet;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.lang.reflect.Field;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.text.SimpleDateFormat;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.annotation.WebServlet;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import user.UserEJB;
/*     */ import utilitaire.UtilDB;
/*     */ 
/*     */ @WebServlet(name = "CalendrierServlet", urlPatterns = {"/calendrier"})
/*     */ public class CalendrierServlet extends HttpServlet {
/*     */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/*  22 */     request.setCharacterEncoding("UTF-8");
/*  23 */     response.setContentType("application/json;charset=UTF-8");
/*  24 */     PrintWriter out = response.getWriter();
/*     */     try {
/*  26 */       UserEJB u = (UserEJB)request.getSession().getAttribute("u");
/*  27 */       if (u == null) {
/*  28 */         response.setStatus(401);
/*  29 */         out.write("{\"error\": \"Session expirÃ©e.\"}");
/*     */         return;
/*     */       } 
/*  32 */       String id = request.getParameter("id");
/*  33 */       String nomTable = request.getParameter("nomTable");
/*  34 */       String nomClasse = request.getParameter("nomClasse");
/*  35 */       String daty = request.getParameter("daty");
/*  36 */       String heure = request.getParameter("heure");
/*  37 */       String colDate = request.getParameter("colDate");
/*  38 */       String colHeure = request.getParameter("colHeure");
/*  39 */       String colHeureFin = request.getParameter("colHeureFin");
/*  40 */       String heureFin = request.getParameter("heureFin");
/*     */       
/*  42 */       ClassMAPTable classe = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/*  43 */       classe.setNomTable(nomTable);
/*  44 */       classe.setTuppleId(id);
/*  45 */       updateObject(u.getUser().getTuppleID(), classe, colDate, colHeure, colHeureFin, heure, daty, heureFin);
/*     */       
/*  47 */       out.write("{\"success\": true}");
/*  48 */     } catch (Exception e) {
/*  49 */       e.printStackTrace();
/*  50 */       response.setStatus(500);
/*  51 */       String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
/*  52 */       out.write("{\"success\": false, \"message\": " + escapeJson(msg) + "}");
/*     */     } finally {
/*  54 */       out.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateObject(String u, ClassMAPTable classe, String colDate, String colHeure, String colHeureFin, String heure, String daty, String heureFin) throws Exception {
/*  60 */     Connection c = null;
/*     */     try {
/*  62 */       c = (new UtilDB()).GetConn();
/*  63 */       classe = classe.getById(classe.getTuppleID(), classe.getNomTable(), c);
/*  64 */       if (classe != null) {
/*  65 */         boolean withHeure = false;
/*  66 */         if (colHeure != null && !colHeure.isEmpty() && !colHeure.equalsIgnoreCase("null")) {
/*  67 */           Field fieldHeure = classe.getFieldByName(colHeure);
/*  68 */           CGenUtil.setValChamp(classe, fieldHeure, heure);
/*  69 */           withHeure = true;
/*     */         } 
/*  71 */         if (colDate != null && !colDate.isEmpty() && !colDate.equalsIgnoreCase("null")) {
/*  72 */           if (!withHeure && !"00:00".equalsIgnoreCase(heure)) {
/*  73 */             throw new Exception("Cet événement n'a pas d'heure définie.");
/*     */           }
/*  75 */           Field fieldDate = classe.getFieldByName(colDate);
/*  76 */           CGenUtil.setValChamp(classe, fieldDate, convertDate(daty));
/*     */         } 
/*  78 */         if (colHeureFin != null && !colHeureFin.isEmpty() && !colHeureFin.equalsIgnoreCase("null") && heureFin != null && 
/*  79 */           !heureFin.isEmpty()) {
/*  80 */           Field fieldHeureFin = classe.getFieldByName(colHeureFin);
/*  81 */           CGenUtil.setValChamp(classe, fieldHeureFin, heureFin);
/*     */         } 
/*  83 */         classe.updateToTableWithHisto(u, c);
/*     */       } else {
/*  85 */         throw new Exception("Objet introuvable !");
/*     */       } 
/*  87 */     } catch (Exception e) {
/*  88 */       if (c != null) c.rollback(); 
/*  89 */       throw e;
/*     */     } finally {
/*  91 */       if (c != null) c.close(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private Date convertDate(String date) {
/*  96 */     if (date == null || date.isEmpty()) return null; 
/*     */     try {
/*  98 */       if (date.matches("\\d{2}/\\d{2}/\\d{4}")) {
/*  99 */         SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
/* 100 */         return new Date(sdf.parse(date).getTime());
/* 101 */       }  if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
/* 102 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 103 */         return new Date(sdf.parse(date).getTime());
/*     */       } 
/* 105 */       System.out.println("CALENDRIER WARNING : format de date inconnu : " + date);
/* 106 */       return null;
/*     */     }
/* 108 */     catch (Exception e) {
/* 109 */       System.out.println("CALENDRIER ERROR : impossible de convertir la date : " + date);
/* 110 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private String escapeJson(String s) {
/* 115 */     if (s == null) return "\"null\""; 
/* 116 */     return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\CalendrierServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */