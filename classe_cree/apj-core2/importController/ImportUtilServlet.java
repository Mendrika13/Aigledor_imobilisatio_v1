/*     */ package importController;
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
/*     */ @WebServlet(name = "ImportUtilServlet", urlPatterns = {"/ImportUtilServlet"})
/*     */ public class ImportUtilServlet
/*     */   extends HttpServlet
/*     */ {
/*  37 */   DiskFileItemFactory factory = new DiskFileItemFactory();
/*  38 */   ServletFileUpload upload = new ServletFileUpload((FileItemFactory)this.factory);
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
/*     */   protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, ServletException, IOException, FileUploadException, Exception {
/*  52 */     Importer importer = new Importer();
/*  53 */     Importable importable = null;
/*  54 */     Connection c = null;
/*  55 */     HttpSession session = request.getSession(true);
/*  56 */     boolean connexionOuvert = false;
/*  57 */     PrintWriter out = response.getWriter();
/*     */     try {
/*  59 */       if (c == null) {
/*  60 */         c = (new UtilDB()).GetConn();
/*  61 */         c.setAutoCommit(false);
/*  62 */         connexionOuvert = true;
/*     */       } 
/*  64 */       UserEJB u = (UserEJB)session.getAttribute("u");
/*  65 */       String bute = "";
/*  66 */       String lien = (String)session.getValue("lien");
/*     */       
/*  68 */       List<FileItem> items = this.upload.parseRequest(request);
/*  69 */       DiskFileItem[] listeChamp = new DiskFileItem[items.size()];
/*  70 */       items.toArray(listeChamp);
/*     */       
/*  72 */       PageUpload p = new PageUpload(listeChamp);
/*     */       
/*  74 */       FileItem file = null;
/*     */       
/*  76 */       ClassMAPTable objet = p.getObjectAvecValeur();
/*  77 */       importable = (Importable)objet;
/*     */       
/*  79 */       bute = p.getValeur("bute");
/*  80 */       file = p.getFileItems().get(0);
/*     */       
/*  82 */       importer.importFile(importable, file, String.valueOf(u.getUser().getRefuser()), c);
/*  83 */       c.commit();
/*  84 */       response.sendRedirect(lien + "?but=" + bute);
/*     */     }
/*  86 */     catch (Exception e) {
/*  87 */       e.printStackTrace();
/*  88 */       if (connexionOuvert) {
/*     */         try {
/*  90 */           c.rollback();
/*  91 */         } catch (SQLException ex) {
/*  92 */           ex.printStackTrace();
/*  93 */           out.println("<script language='JavaScript'> alert('" + ex.getMessage() + "');history.back(); </script>");
/*     */         } 
/*     */       }
/*     */       
/*  97 */       out.println("<script language='JavaScript'> alert('" + e.getMessage() + "');history.back(); </script>");
/*  98 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/*     */     } finally {
/* 100 */       if (connexionOuvert) {
/*     */         try {
/* 102 */           c.close();
/* 103 */         } catch (SQLException ex) {
/* 104 */           out.println("<script language='JavaScript'> alert('" + ex.getMessage() + "');history.back(); </script>");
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
/* 133 */     PrintWriter out = response.getWriter();
/*     */     
/*     */     try {
/* 136 */       processRequest(request, response);
/* 137 */     } catch (FileUploadException ex) {
/* 138 */       out.println("<script language=\"JavaScript\">alert('" + ex.getMessage() + "')</script>");
/* 139 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/* 140 */     } catch (NoClassDefFoundError notf) {
/* 141 */       out.println("<script language=\"JavaScript\">alert('" + notf.getMessage() + "')</script>");
/* 142 */       out.println("<script language=\"JavaScript\">history.back()</script>");
/* 143 */     } catch (Exception ex) {
/* 144 */       System.out.println("OOOO");
/* 145 */       out.println("<script language=\"JavaScript\">alert('" + ex.getMessage() + "')</script>");
/* 146 */       out.println("<script language=\"JavaScript\">history.back()</script>");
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
/* 157 */     return "Short description";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importController\ImportUtilServlet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */