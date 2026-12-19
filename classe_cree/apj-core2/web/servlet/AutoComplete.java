/*     */ package web.servlet;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.annotation.WebServlet;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import user.UserEJB;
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
/*     */ @WebServlet(name = "autocomplete", urlPatterns = {"/autocomplete"})
/*     */ public class AutoComplete
/*     */   extends HttpServlet
/*     */ {
/*     */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/*  38 */     response.setContentType("text/html;charset=UTF-8");
/*  39 */     try (PrintWriter out = response.getWriter()) {
/*     */       
/*  41 */       out.println("<!DOCTYPE html>");
/*  42 */       out.println("<html>");
/*  43 */       out.println("<head>");
/*  44 */       out.println("<title>Servlet Autocomplete</title>");
/*  45 */       out.println("</head>");
/*  46 */       out.println("<body>");
/*  47 */       out.println("<h1>Servlet Autocomplete at " + request.getContextPath() + "</h1>");
/*  48 */       out.println("</body>");
/*  49 */       out.println("</html>");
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
/*     */   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/*  65 */     PrintWriter out = null;
/*  66 */     response.setContentType("application/json");
/*     */     
/*     */     try {
/*  69 */       out = response.getWriter();
/*  70 */       String libelle = request.getParameter("libelle");
/*  71 */       String nomTable = request.getParameter("nomTable");
/*  72 */       String classe = request.getParameter("classe");
/*  73 */       String colFiltre = request.getParameter("colFiltre");
/*  74 */       String valeur = request.getParameter("valeur");
/*  75 */       String affiche = request.getParameter("affiche");
/*  76 */       String isPrecisParam = request.getParameter("isPrecis");
/*  77 */       String isPropreParam = request.getParameter("isPropre");
/*  78 */       boolean useMotcle = Boolean.valueOf(request.getParameter("useMotcle")).booleanValue();
/*  79 */       boolean isPrecis = false;
/*  80 */       if (isPrecisParam != null) {
/*  81 */         isPrecis = Boolean.parseBoolean(isPrecisParam);
/*     */       }
/*  83 */       boolean isPropre = false;
/*  84 */       if (isPropreParam != null) {
/*  85 */         isPropre = Boolean.parseBoolean(isPropreParam);
/*     */       }
/*  87 */       String valeurRetour = request.getParameter("champRetour");
/*  88 */       UserEJB u = (UserEJB)request.getSession().getAttribute("u");
/*     */ 
/*     */       
/*  91 */       if (isPrecis) { out.println(getContenuPrecis(u, libelle, nomTable, classe, colFiltre, valeur, affiche, useMotcle, valeurRetour, request.getParameter("ac_Where"))); }
/*  92 */       else if (isPropre) { out.println(getContenuPropre(u, libelle, nomTable, classe, colFiltre, valeur, affiche, useMotcle, valeurRetour, request.getParameter("ac_Where"))); }
/*  93 */       else { out.println(getContenu(u, libelle, nomTable, classe, colFiltre, valeur, affiche, useMotcle, valeurRetour, request.getParameter("ac_Where"))); }
/*     */     
/*  95 */     } catch (Exception e) {
/*     */       
/*  97 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 101 */       if (out != null) out.close();
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String getContenu(UserEJB u, String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche, boolean useMotcle, String colRetour, String aWhere) throws Exception {
/* 107 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/* 108 */     filtre.setNomTable(nomTable);
/* 109 */     String rekety = "";
/*     */     
/* 111 */     String apresWhere = "";
/* 112 */     if (aWhere != null && aWhere.compareTo("") != 0 && aWhere.compareToIgnoreCase("null") != 0) apresWhere = " " + aWhere; 
/* 113 */     if (useMotcle) {
/* 114 */       rekety = "SELECT * FROM " + nomTable + " WHERE (" + CGenUtil.makeWhereMotsCles(filtre, valeurFiltre) + ")" + apresWhere;
/*     */     } else {
/* 116 */       rekety = "SELECT * FROM " + nomTable + " WHERE UPPER(" + nomColoneFiltre + ") LIKE '%" + valeurFiltre.toUpperCase() + "%'" + apresWhere;
/*     */     } 
/* 118 */     System.out.println("REQ AUTOCOMPLETE " + rekety);
/* 119 */     ClassMAPTable[] listee = (ClassMAPTable[])u.getData(filtre, rekety, null);
/* 120 */     String valeur = "[";
/* 121 */     for (int i = 0; i < listee.length; i++) {
/*     */       
/* 123 */       ClassMAPTable to = listee[i];
/* 124 */       String[] mts = to.getMotCles();
/* 125 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/* 126 */       String valeurAffiche = "";
/* 127 */       String valeurRetour = "";
/* 128 */       if (useMotcle) {
/*     */         
/* 130 */         valeurAffiche = CGenUtil.getValeurFieldByMotCle(to).replace("\n", " ").replace("'", "").replace("\"", "");
/* 131 */         if (colRetour != null && !colRetour.isEmpty())
/*     */         {
/* 133 */           valeurRetour = CGenUtil.getValeurFieldByMotCle(to, colRetour.split(";"), ";");
/* 134 */           valeurRetour.replace("\n", " ").replace("'", "").replace("\"", "");
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 140 */         Object val = CGenUtil.getValeurFieldByMethod(to, nomColAffiche);
/* 141 */         valeurAffiche = val.toString().replace("\n", " ").replace("'", "").replace("\"", "");
/*     */       } 
/*     */       
/* 144 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\",\"retour\":\"" + valeurRetour + "\"}";
/* 145 */       if (i < listee.length - 1) valeur = valeur + ","; 
/*     */     } 
/* 147 */     valeur = valeur + "]";
/* 148 */     return "{\"valeure\":" + valeur + "}";
/*     */   }
/*     */   
/*     */   public static String getContenuPrecis(UserEJB u, String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche, boolean useMotcle, String colRetour, String aWhere) throws Exception {
/* 152 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/* 153 */     filtre.setNomTable(nomTable);
/* 154 */     String rekety = "";
/*     */     
/* 156 */     String apresWhere = "";
/* 157 */     if (aWhere != null && aWhere.compareTo("") != 0 && aWhere.compareToIgnoreCase("null") != 0) apresWhere = " " + aWhere; 
/* 158 */     if (useMotcle) {
/* 159 */       rekety = "SELECT * FROM " + nomTable + " WHERE (" + CGenUtil.makeWhereMotsClesPrecis(filtre, valeurFiltre) + ")" + apresWhere;
/*     */     } else {
/*     */       
/* 162 */       rekety = "SELECT * FROM " + nomTable + " WHERE UPPER(" + nomColoneFiltre + ") = '" + valeurFiltre.toUpperCase() + "'" + apresWhere;
/*     */     } 
/* 164 */     System.out.println("REQ AUTOCOMPLETE " + rekety);
/* 165 */     ClassMAPTable[] listee = (ClassMAPTable[])u.getData(filtre, rekety, null);
/*     */     
/* 167 */     String valeur = "[";
/* 168 */     for (int i = 0; i < listee.length; i++) {
/*     */       
/* 170 */       ClassMAPTable to = listee[i];
/* 171 */       String[] mts = to.getMotCles();
/* 172 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/* 173 */       String valeurAffiche = "";
/* 174 */       String valeurRetour = "";
/* 175 */       if (useMotcle) {
/*     */         
/* 177 */         valeurAffiche = CGenUtil.getValeurFieldByMotCle(to).replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/* 178 */         if (colRetour != null && !colRetour.isEmpty())
/*     */         {
/*     */           
/* 181 */           valeurRetour = CGenUtil.getValeurFieldByMotCle(to, colRetour.split(";"), ";").replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/*     */         }
/*     */       } else {
/* 184 */         Object val = CGenUtil.getValeurFieldByMethod(to, nomColAffiche);
/*     */         
/* 186 */         valeurAffiche = val.toString().replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/*     */       } 
/*     */       
/* 189 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\",\"retour\":\"" + valeurRetour + "\"}";
/* 190 */       if (i < listee.length - 1) valeur = valeur + ","; 
/*     */     } 
/* 192 */     valeur = valeur + "]";
/* 193 */     return "{\"valeure\":" + valeur + "}";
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getContenuPropre(UserEJB u, String valeurFiltre, String nomTable, String nomClasse, String nomColoneFiltre, String nomColvaleur, String nomColAffiche, boolean useMotcle, String colRetour, String aWhere) throws Exception {
/* 214 */     ClassMAPTable filtre = (ClassMAPTable)Class.forName(nomClasse).newInstance();
/* 215 */     filtre.setNomTable(nomTable);
/* 216 */     String rekety = "";
/*     */     
/* 218 */     String apresWhere = "";
/* 219 */     if (aWhere != null && aWhere.compareTo("") != 0 && aWhere.compareToIgnoreCase("null") != 0) apresWhere = " " + aWhere; 
/* 220 */     if (useMotcle) {
/* 221 */       rekety = "SELECT * FROM " + nomTable + " WHERE (" + CGenUtil.makeWhereMotsClesPropre(filtre, valeurFiltre) + ")" + apresWhere;
/*     */     } else {
/* 223 */       rekety = "SELECT * FROM " + nomTable + " WHERE UPPER(" + nomColoneFiltre + ") LIKE '" + valeurFiltre.toUpperCase() + "%'" + apresWhere;
/*     */     } 
/* 225 */     System.out.println("REQ AUTOCOMPLETE " + rekety);
/* 226 */     ClassMAPTable[] listee = (ClassMAPTable[])u.getData(filtre, rekety, null);
/*     */     
/* 228 */     String valeur = "[";
/* 229 */     for (int i = 0; i < listee.length; i++) {
/*     */       
/* 231 */       ClassMAPTable to = listee[i];
/* 232 */       String[] mts = to.getMotCles();
/* 233 */       String valeurId = (String)CGenUtil.getValeurFieldByMethod(to, nomColvaleur);
/* 234 */       String valeurAffiche = "";
/* 235 */       String valeurRetour = "";
/* 236 */       if (useMotcle) {
/*     */         
/* 238 */         valeurAffiche = CGenUtil.getValeurFieldByMotCle(to).replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/* 239 */         if (colRetour != null && !colRetour.isEmpty())
/*     */         {
/*     */           
/* 242 */           valeurRetour = CGenUtil.getValeurFieldByMotCle(to, colRetour.split(";"), ";").replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/*     */         }
/*     */       } else {
/* 245 */         Object val = CGenUtil.getValeurFieldByMethod(to, nomColAffiche);
/*     */         
/* 247 */         valeurAffiche = val.toString().replace("\n", " ").replace("\r", " ").replace("'", "").replace("\"", "");
/*     */       } 
/*     */       
/* 250 */       valeur = valeur + "{\"id\":\"" + valeurId + "\",\"valeur\":\"" + valeurAffiche + "\",\"retour\":\"" + valeurRetour + "\"}";
/* 251 */       if (i < listee.length - 1) valeur = valeur + ","; 
/*     */     } 
/* 253 */     valeur = valeur + "]";
/* 254 */     return "{\"valeure\":" + valeur + "}";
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
/* 267 */     processRequest(request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServletInfo() {
/* 277 */     return "Short description";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\servlet\AutoComplete.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */