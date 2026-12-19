/*     */ package web.servlet;
/*     */ 
/*     */ import affichage.Page;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.annotation.WebServlet;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @WebServlet(name = "Deroulante", urlPatterns = {"/Deroulante"})
/*     */ public class Deroulante
/*     */   extends HttpServlet
/*     */ {
/*     */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/*  38 */     response.setContentType("text/html;charset=UTF-8");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/*  53 */     PrintWriter out = null;
/*     */     
/*     */     try {
/*  56 */       processRequest(request, response);
/*  57 */       out = response.getWriter();
/*     */       
/*  59 */       String nomClasse = request.getParameter("nomClasse");
/*  60 */       if (nomClasse == null || nomClasse.compareToIgnoreCase("") == 0) nomClasse = "bean.TypeObjet";
/*     */       
/*  62 */       String nomTable = request.getParameter("nomTable");
/*  63 */       if (nomTable == null || nomTable.compareToIgnoreCase("") == 0) nomTable = "place";
/*     */       
/*  65 */       String nomColoneFiltre = request.getParameter("nomColoneFiltre");
/*  66 */       if (nomColoneFiltre == null || nomColoneFiltre.compareToIgnoreCase("") == 0) nomColoneFiltre = "desce";
/*     */       
/*  68 */       String valeurFiltre = request.getParameter("valeurFiltre");
/*  69 */       if (valeurFiltre == null || valeurFiltre.compareToIgnoreCase("") == 0) valeurFiltre = request.getParameter("desce");
/*     */       
/*  71 */       String nomColvaleur = request.getParameter("nomColvaleur");
/*  72 */       if (nomColvaleur == null || nomColvaleur.compareToIgnoreCase("") == 0) nomColvaleur = "id";
/*     */       
/*  74 */       String nomColAffiche = request.getParameter("nomColAffiche");
/*  75 */       if (nomColAffiche == null || nomColAffiche.compareToIgnoreCase("") == 0) nomColAffiche = "val";
/*     */       
/*  77 */       String action = request.getParameter("action");
/*     */       
/*  79 */       if (action != null && action.equalsIgnoreCase("wittiret")) {
/*  80 */         out.println(Page.getContenuServletWithTiret(valeurFiltre, nomTable, nomClasse, nomColoneFiltre, nomColvaleur, nomColAffiche, true));
/*     */       } else {
/*  82 */         out.println(Page.getContenuServlet(valeurFiltre, nomTable, nomClasse, nomColoneFiltre, nomColvaleur, nomColAffiche));
/*     */       }
/*     */     
/*  85 */     } catch (Exception e) {
/*     */       
/*  87 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/*  91 */       if (out != null) out.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 106 */     processRequest(request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServletInfo() {
/* 116 */     return "Short description";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\Deroulante.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */