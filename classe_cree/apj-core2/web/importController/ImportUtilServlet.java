/*     */ package web.importController;
/*     */ 
/*     */ import affichage.PageUpload;
/*     */ import bean.ClassMAPTable;
/*     */ import importUtils.Importer;
/*     */ import importUtils.importable.Importable;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.annotation.WebServlet;
/*     */ import javax.servlet.http.HttpServlet;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import org.apache.commons.fileupload.FileItem;
/*     */ import org.apache.commons.fileupload.FileItemFactory;
/*     */ import org.apache.commons.fileupload.FileUploadException;
/*     */ import org.apache.commons.fileupload.disk.DiskFileItem;
/*     */ import org.apache.commons.fileupload.disk.DiskFileItemFactory;
/*     */ import org.apache.commons.fileupload.servlet.ServletFileUpload;
/*     */ import user.UserEJB;
/*     */ import utilitaire.UtilDB;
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
/*     */ @WebServlet(name = "ImportUtilServlet", urlPatterns = {"/ImportUtilServlet"})
/*     */ public class ImportUtilServlet
/*     */   extends HttpServlet
/*     */ {
/*  40 */   DiskFileItemFactory factory = new DiskFileItemFactory();
/*  41 */   ServletFileUpload upload = new ServletFileUpload((FileItemFactory)this.factory);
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
/*     */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, ServletException, IOException, FileUploadException, Exception {
/*  54 */     Importer importer = new Importer();
/*  55 */     Importable importable = null;
/*  56 */     Connection c = null;
/*  57 */     HttpSession session = request.getSession(true);
/*  58 */     boolean connexionOuvert = false;
/*  59 */     PrintWriter out = response.getWriter();
/*     */     try {
/*  61 */       if (c == null) {
/*  62 */         c = (new UtilDB()).GetConn();
/*  63 */         c.setAutoCommit(false);
/*  64 */         connexionOuvert = true;
/*     */       } 
/*  66 */       UserEJB u = (UserEJB)session.getAttribute("u");
/*  67 */       String bute = "";
/*  68 */       String lien = (String)session.getValue("lien");
/*     */       
/*  70 */       List<FileItem> items = this.upload.parseRequest(request);
/*  71 */       DiskFileItem[] listeChamp = new DiskFileItem[items.size()];
/*  72 */       items.toArray(listeChamp);
/*     */       
/*  74 */       PageUpload p = new PageUpload(listeChamp);
/*     */       
/*  76 */       FileItem file = null;
/*     */       
/*  78 */       ClassMAPTable objet = p.getObjectAvecValeur();
/*  79 */       importable = (Importable)objet;
/*     */       
/*  81 */       bute = p.getValeur("bute");
/*  82 */       file = p.getFileItems().get(0);
/*     */       
/*  84 */       importer.importFile(importable, file, String.valueOf(u.getUser().getRefuser()), c);
/*  85 */       c.commit();
/*  86 */       response.sendRedirect("pages/" + lien + "?but=" + bute);
/*     */     
/*     */     }
/*  89 */     catch (Exception e) {
/*  90 */       if (connexionOuvert) {
/*     */         try {
/*  92 */           c.rollback();
/*  93 */         } catch (SQLException ex) {
/*  94 */           ex.printStackTrace();
/*  95 */           out.println("<script language='JavaScript'> alert('" + ex.getMessage() + "');history.back(); </script>");
/*     */         } 
/*     */       }
/*  98 */       e.printStackTrace();
/*  99 */       out.println("<script language='JavaScript'> alert('" + e.getMessage() + "');history.back(); </script>");
/* 100 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/*     */     } finally {
/*     */       
/* 103 */       if (connexionOuvert) {
/*     */         try {
/* 105 */           c.close();
/* 106 */         } catch (SQLException ex) {
/* 107 */           out.println("<script language='JavaScript'> alert('" + ex.getMessage() + "');history.back(); </script>");
/*     */         } 
/*     */       }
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
/*     */   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
/* 124 */     PrintWriter out = response.getWriter();
/*     */     
/*     */     try {
/* 127 */       processRequest(request, response);
/* 128 */     } catch (FileUploadException ex) {
/* 129 */       out.println("<script language=\"JavaScript\">alert('" + ex.getMessage() + "')</script>");
/* 130 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/* 131 */     } catch (NoClassDefFoundError notf) {
/* 132 */       out.println("<script language=\"JavaScript\">alert('" + notf.getMessage() + "')</script>");
/* 133 */       out.println("<script language=\"JavaScript\">history.back()</scr    ipt>");
/* 134 */     } catch (Exception ex) {
/* 135 */       System.out.println("OOOO");
/* 136 */       out.println("<script language=\"JavaScript\">alert('" + ex.getMessage() + "')</script>");
/* 137 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServletInfo() {
/* 148 */     return "Short description";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\web\importController\ImportUtilServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */