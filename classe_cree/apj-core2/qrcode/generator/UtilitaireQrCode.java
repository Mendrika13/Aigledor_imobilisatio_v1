/*     */ package qrcode.generator;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.sql.Blob;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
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
/*     */ 
/*     */ 
/*     */ public class UtilitaireQrCode
/*     */ {
/*     */   public enum TypeQrCode
/*     */   {
/*  28 */     CRYPTE, SIMPLE;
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
/*     */   public void insertQrCode(String id, String texte) throws Exception {
/*  40 */     insertQrCode(id, texte, TypeQrCode.CRYPTE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertQrCode(String id, String texte, TypeQrCode typeQrCode) throws Exception {
/*  51 */     Connection connection = null;
/*  52 */     PreparedStatement statement = null;
/*     */     try {
/*  54 */       if (testIfExist(id)) { updateQrCode(id, texte, typeQrCode); }
/*     */       else
/*  56 */       { String qrcode = texte;
/*  57 */         if (typeQrCode.equals(TypeQrCode.CRYPTE)) {
/*  58 */           GeneratorQrCode g = new GeneratorQrCode(qrcode);
/*  59 */           g.createImage(g.getQrcode() + "qrCodeAccuse.jpg");
/*  60 */           connection = (new UtilDB()).GetConn();
/*  61 */           connection.setAutoCommit(false);
/*  62 */           statement = connection.prepareStatement("INSERT INTO CNAPS_QR_CODE(ID, OBJET, QRCODE) VALUES(?, ?, ?)");
/*  63 */           File file = new File(g.getQrcode() + "qrCodeAccuse.jpg");
/*  64 */           FileInputStream fIn = new FileInputStream(file);
/*  65 */           statement.setString(1, id);
/*  66 */           statement.setString(2, texte);
/*  67 */           statement.setBlob(3, fIn);
/*  68 */           statement.executeQuery();
/*  69 */           connection.commit();
/*     */         } else {
/*     */           
/*  72 */           SimpleGenerator g = new SimpleGenerator(qrcode);
/*  73 */           g.createImage(g.getQrcode() + "qrCodeAccuse.jpg");
/*  74 */           connection = (new UtilDB()).GetConn();
/*  75 */           connection.setAutoCommit(false);
/*  76 */           statement = connection.prepareStatement("INSERT INTO CNAPS_QR_CODE(ID, OBJET, QRCODE) VALUES(?, ?, ?)");
/*  77 */           File file = new File(g.getQrcode() + "qrCodeAccuse.jpg");
/*  78 */           FileInputStream fIn = new FileInputStream(file);
/*  79 */           statement.setString(1, id);
/*  80 */           statement.setString(2, texte);
/*  81 */           statement.setBlob(3, fIn);
/*  82 */           statement.executeQuery();
/*  83 */           connection.commit();
/*     */         }
/*     */          }
/*     */     
/*  87 */     } catch (Exception e) {
/*  88 */       e.printStackTrace();
/*  89 */       throw e;
/*     */     } finally {
/*     */       
/*  92 */       if (connection != null) connection.close(); 
/*  93 */       if (statement != null) statement.close();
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
/*     */   private void updateQrCode(String id, String texte, TypeQrCode typeQrCode) throws Exception {
/* 105 */     Connection connection = null;
/* 106 */     PreparedStatement statement = null;
/*     */     try {
/* 108 */       String qrcode = texte;
/* 109 */       if (typeQrCode.equals(TypeQrCode.CRYPTE)) {
/* 110 */         GeneratorQrCode g = new GeneratorQrCode(qrcode);
/* 111 */         g.createImage(g.getQrcode() + "qrCodeAccuse.jpg");
/* 112 */         connection = (new UtilDB()).GetConn();
/* 113 */         connection.setAutoCommit(false);
/* 114 */         statement = connection.prepareStatement("UPDATE CNAPS_QR_CODE SET OBJET = ? , QRCODE = ? WHERE ID = ?");
/* 115 */         File file = new File(g.getQrcode() + "qrCodeAccuse.jpg");
/* 116 */         FileInputStream fIn = new FileInputStream(file);
/* 117 */         statement.setString(1, texte);
/* 118 */         statement.setBlob(2, fIn);
/* 119 */         statement.setString(3, id);
/* 120 */         statement.executeQuery();
/* 121 */         connection.commit();
/*     */       } else {
/*     */         
/* 124 */         SimpleGenerator g = new SimpleGenerator(qrcode);
/* 125 */         g.createImage(g.getQrcode() + "qrCodeAccuse.jpg");
/* 126 */         connection = (new UtilDB()).GetConn();
/* 127 */         connection.setAutoCommit(false);
/* 128 */         statement = connection.prepareStatement("UPDATE CNAPS_QR_CODE SET OBJET = ? , QRCODE = ? WHERE ID = ?");
/* 129 */         File file = new File(g.getQrcode() + "qrCodeAccuse.jpg");
/* 130 */         FileInputStream fIn = new FileInputStream(file);
/* 131 */         statement.setString(1, texte);
/* 132 */         statement.setBlob(2, fIn);
/* 133 */         statement.setString(3, id);
/* 134 */         statement.executeQuery();
/* 135 */         connection.commit();
/*     */       }
/*     */     
/*     */     }
/* 139 */     catch (Exception e) {
/* 140 */       e.printStackTrace();
/* 141 */       throw e;
/*     */     } finally {
/*     */       
/* 144 */       if (connection != null) connection.close(); 
/* 145 */       if (statement != null) statement.close();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean testIfExist(String id) throws Exception {
/* 156 */     Connection con = null;
/* 157 */     Statement s = null;
/* 158 */     ResultSet rs = null;
/*     */     try {
/* 160 */       con = (new UtilDB()).GetConn();
/* 161 */       String query = "SELECT QRCODE FROM CNAPS_QR_CODE WHERE ID = '" + id + "'";
/* 162 */       s = con.createStatement();
/* 163 */       rs = s.executeQuery(query);
/* 164 */       if (rs.next()) return true; 
/* 165 */       return false;
/* 166 */     } catch (Exception ex) {
/* 167 */       ex.printStackTrace();
/*     */     } finally {
/* 169 */       if (rs != null) rs.close(); 
/* 170 */       if (s != null) s.close(); 
/* 171 */       if (con != null) con.close(); 
/*     */     } 
/* 173 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getByte(String id) throws SQLException {
/* 184 */     Connection con = null;
/*     */     try {
/* 186 */       con = (new UtilDB()).GetConn();
/* 187 */       byte[] res = null;
/*     */       
/* 189 */       String query = "SELECT QRCODE FROM CNAPS_QR_CODE WHERE ID = '" + id + "'";
/*     */       
/* 191 */       Statement s = con.createStatement();
/* 192 */       ResultSet rs = s.executeQuery(query);
/* 193 */       if (rs.next()) {
/* 194 */         Blob signatureBlob = rs.getBlob("QRCODE");
/* 195 */         res = signatureBlob.getBytes(1L, (int)signatureBlob.length());
/*     */       } 
/* 197 */       s.close();
/* 198 */       return res;
/* 199 */     } catch (Exception ex) {
/* 200 */       ex.printStackTrace();
/*     */     } finally {
/* 202 */       if (con != null) {
/* 203 */         con.close();
/*     */       }
/*     */     } 
/* 206 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\qrcode\generator\UtilitaireQrCode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */