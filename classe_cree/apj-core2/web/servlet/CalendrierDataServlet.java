/*     */ package web.servlet;
/*     */ 
/*     */ import affichage.PageCalendrier;
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import evenement.Evenement;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.sql.Date;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.annotation.WebServlet;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import user.UserEJB;
/*     */ 
/*     */ @WebServlet(name = "CalendrierData", urlPatterns = {"/calendrier-data"})
/*     */ public class CalendrierDataServlet
/*     */   extends HttpServlet
/*     */ {
/*     */   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
/*  25 */     request.setCharacterEncoding("UTF-8");
/*  26 */     response.setContentType("application/json; charset=UTF-8");
/*  27 */     PrintWriter out = null;
/*     */     try {
/*  29 */       out = response.getWriter();
/*     */       
/*  31 */       String periode = request.getParameter("periode");
/*     */ 
/*     */       
/*  34 */       if (periode == null || periode.isEmpty()) {
/*  35 */         response.setStatus(400);
/*  36 */         out.write("{\"error\": \"ParamÃ¨tres manquants : periode requis.\"}");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  41 */       UserEJB u = (UserEJB)request.getSession().getAttribute("u");
/*  42 */       if (u == null) {
/*  43 */         response.setStatus(401);
/*  44 */         out.write("{\"error\": \"Session expirÃ©e.\"}");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  49 */       String[] periodeParts = periode.split("-");
/*  50 */       if (periodeParts.length != 2) {
/*  51 */         response.setStatus(400);
/*  52 */         out.write("{\"error\": \"Format de pÃ©riode invalide. Attendu : YYYY-MM.\"}");
/*     */         return;
/*     */       } 
/*  55 */       String annee = periodeParts[0];
/*  56 */       String mois = periodeParts[1];
/*     */ 
/*     */       
/*  59 */       String premierJour = annee + "-" + mois + "-01";
/*  60 */       Calendar cal = Calendar.getInstance();
/*  61 */       cal.set(Integer.parseInt(annee), Integer.parseInt(mois) - 1, 1);
/*  62 */       int dernierJourInt = cal.getActualMaximum(5);
/*  63 */       String dernierJour = annee + "-" + mois + "-" + String.format("%02d", new Object[] { Integer.valueOf(dernierJourInt) });
/*     */ 
/*     */       
/*  66 */       String daty1 = request.getParameter("daty1");
/*  67 */       String daty2 = request.getParameter("daty2");
/*     */ 
/*     */       
/*  70 */       String dateDebut = premierJour;
/*  71 */       if (daty1 != null && !daty1.isEmpty()) {
/*  72 */         String daty1Converted = convertDate(daty1);
/*  73 */         if (daty1Converted.compareTo(premierJour) > 0) {
/*  74 */           dateDebut = daty1Converted;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  79 */       String dateFin = dernierJour;
/*  80 */       if (daty2 != null && !daty2.isEmpty()) {
/*  81 */         String daty2Converted = convertDate(daty2);
/*  82 */         if (daty2Converted.compareTo(dernierJour) < 0) {
/*  83 */           dateFin = daty2Converted;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  88 */       if (dateDebut.compareTo(dateFin) > 0) {
/*  89 */         response.setStatus(200);
/*  90 */         out.write("{\"events\": []}");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  95 */       String aWhere = request.getParameter("aWhere");
/*  96 */       String apresWhere = "";
/*  97 */       if (aWhere != null && !aWhere.isEmpty() && 
/*  98 */         !aWhere.equalsIgnoreCase("null")) {
/*  99 */         apresWhere = " AND " + aWhere;
/*     */       }
/*     */ 
/*     */       
/* 103 */       String[] colInt = { "daty" };
/* 104 */       String[] valInt = { dateDebut, dateFin };
/* 105 */       Evenement[] resultats = (Evenement[])CGenUtil.rechercher((ClassMAPTable)new Evenement(), colInt, valInt, apresWhere);
/*     */ 
/*     */       
/* 108 */       PageCalendrier pc = new PageCalendrier();
/* 109 */       pc.setMockEventsData((ClassMAPTable[])resultats);
/*     */ 
/*     */       
/* 112 */       response.setStatus(200);
/* 113 */       out.write("{\"events\": " + pc.getMockEventsData() + "}");
/*     */     }
/* 115 */     catch (Exception e) {
/* 116 */       e.printStackTrace();
/* 117 */       response.setStatus(500);
/* 118 */       if (out != null) {
/* 119 */         out.write("{\"error\": \"Erreur serveur : " + e.getMessage() + "\"}");
/*     */       }
/*     */     } finally {
/* 122 */       if (out != null) out.close();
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 140 */     request.setCharacterEncoding("UTF-8");
/* 141 */     response.setContentType("application/json; charset=UTF-8");
/*     */     
/* 143 */     PrintWriter out = null; try {
/*     */       Date nouvelleDate;
/* 145 */       out = response.getWriter();
/*     */ 
/*     */       
/* 148 */       UserEJB u = (UserEJB)request.getSession().getAttribute("u");
/* 149 */       if (u == null) {
/* 150 */         response.setStatus(401);
/* 151 */         out.write("{\"error\": \"Session expirÃ©e.\"}");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 156 */       String id = request.getParameter("id");
/* 157 */       String datyStr = request.getParameter("daty");
/* 158 */       String heure = request.getParameter("heure");
/* 159 */       String startHourStr = request.getParameter("startHour");
/* 160 */       datyStr = datyStr.replace("-", "/");
/*     */ 
/*     */       
/* 163 */       if (id == null || id.isEmpty() || datyStr == null || datyStr.isEmpty() || heure == null || heure
/* 164 */         .isEmpty()) {
/* 165 */         response.setStatus(400);
/* 166 */         out.write("{\"error\": \"ParamÃ¨tres manquants : id, daty, heure requis.\"}");
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 174 */         SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
/* 175 */         Date parsed = sdf.parse(datyStr);
/* 176 */         nouvelleDate = new Date(parsed.getTime());
/* 177 */       } catch (Exception e) {
/* 178 */         response.setStatus(400);
/* 179 */         out.write("{\"error\": \"Format de date invalide. Attendu : dd-MM-yyyy.\"}");
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 184 */       double startHour = 0.0D;
/* 185 */       if (startHourStr != null && !startHourStr.isEmpty()) {
/*     */         try {
/* 187 */           startHour = Double.parseDouble(startHourStr);
/* 188 */         } catch (NumberFormatException e) {
/*     */           
/* 190 */           System.out.println("CALENDRIER WARNING : startHour invalide : " + startHourStr);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 195 */       Evenement ev = new Evenement();
/* 196 */       ev.setId(id);
/* 197 */       Evenement[] resultats = (Evenement[])CGenUtil.rechercher((ClassMAPTable)ev, null, null, "");
/*     */       
/* 199 */       if (resultats == null || resultats.length == 0) {
/* 200 */         response.setStatus(404);
/* 201 */         out.write("{\"error\": \"ÃvÃ©nement introuvable : id=" + id + "\"}");
/*     */         
/*     */         return;
/*     */       } 
/* 205 */       Evenement evenement = resultats[0];
/* 206 */       evenement.setDaty(nouvelleDate);
/* 207 */       evenement.setHeure(heure);
/* 208 */       evenement.setStartHour(startHour);
/*     */ 
/*     */       
/* 211 */       u.updateObject((ClassMAPTable)evenement);
/*     */       
/* 213 */       System.out.println("CALENDRIER UPDATE OK : id=" + id + " daty=" + datyStr + " heure=" + heure + " startHour=" + startHour);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 219 */       response.setStatus(200);
/* 220 */       out.write("{\"success\": true, \"id\": \"" + id + "\",\"daty\": \"" + datyStr + "\",\"heure\": \"" + heure + "\",\"startHour\": " + startHour + "}");
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 225 */     catch (Exception e) {
/* 226 */       e.printStackTrace();
/* 227 */       response.setStatus(500);
/* 228 */       if (out != null) {
/* 229 */         out.write("{\"error\": \"Erreur serveur : " + e.getMessage() + "\"}");
/*     */       }
/*     */     } finally {
/* 232 */       if (out != null) out.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String convertDate(String date) {
/* 240 */     if (date == null || date.isEmpty()) return date; 
/*     */     try {
/* 242 */       if (date.matches("\\d{2}/\\d{2}/\\d{4}")) {
/* 243 */         SimpleDateFormat input = new SimpleDateFormat("dd/MM/yyyy");
/* 244 */         SimpleDateFormat output = new SimpleDateFormat("yyyy-MM-dd");
/* 245 */         return output.format(input.parse(date));
/* 246 */       }  if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
/* 247 */         return date;
/*     */       }
/* 249 */       System.out.println("CALENDRIER WARNING : format de date inconnu : " + date);
/* 250 */       return date;
/*     */     }
/* 252 */     catch (Exception e) {
/* 253 */       System.out.println("CALENDRIER ERROR : impossible de convertir la date : " + date);
/* 254 */       return date;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\CalendrierDataServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */