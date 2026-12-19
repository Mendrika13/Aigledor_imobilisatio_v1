/*     */ package bean;
/*     */ 
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Vector;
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
/*     */ public class Table
/*     */ {
/*     */   String nomTable;
/*     */   int nombreCol;
/*     */   Champ[] champ;
/*     */   
/*     */   public Table() {}
/*     */   
/*     */   public Table(String nom) {
/*  27 */     this.nomTable = nom;
/*     */   }
/*     */   
/*     */   public Table(String nom, Connection c) {
/*  31 */     this.nomTable = nom;
/*     */   }
/*     */   
/*     */   public Champ[] getChamp() {
/*  35 */     findInfoTable();
/*  36 */     return this.champ;
/*     */   }
/*     */   public Champ[] getChamp(Connection c) {
/*  39 */     findInfoTable(c);
/*  40 */     return this.champ;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNomTable() {
/*  45 */     return this.nomTable;
/*     */   }
/*     */   
/*     */   public void findInfoTable() {
/*  49 */     UtilDB util = null;
/*  50 */     Connection c = null;
/*     */     try {
/*  52 */       util = new UtilDB();
/*  53 */       c = util.GetConn();
/*  54 */       findInfoTable(c);
/*  55 */     } catch (Exception s) {
/*  56 */       System.out.println(String.valueOf(String.valueOf((new StringBuffer("RechercheExecution44444 ")).append(getNomTable()).append(" par Reference ").append(s.getMessage()))));
/*     */     } finally {
/*     */       try {
/*  59 */         if (c != null) {
/*  60 */           c.close();
/*     */         }
/*     */       }
/*  63 */       catch (SQLException e) {
/*  64 */         System.out.println("Erreur Fermeture SQL RechercheExecution ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void findInfoTable(Connection c) {
/*  70 */     UtilDB util = null;
/*  71 */     PreparedStatement st = null;
/*  72 */     ResultSet rs = null;
/*     */     try {
/*  74 */       String param = "SELECT * FROM information_schema.columns WHERE table_name like lower(?) ORDER BY ordinal_position asc";
/*  75 */       st = c.prepareStatement(param);
/*  76 */       st.setString(1, this.nomTable);
/*  77 */       rs = st.executeQuery();
/*  78 */       Vector<Champ> v = new Vector();
/*  79 */       while (rs.next()) {
/*  80 */         v.add(new Champ(rs.getString("column_name"), rs.getString("data_type"), rs.getInt("character_maximum_length"), rs.getInt("numeric_precision")));
/*     */       }
/*  82 */       this.champ = new Champ[v.size()];
/*  83 */       v.copyInto((Object[])this.champ);
/*  84 */     } catch (Exception s) {
/*  85 */       s.printStackTrace();
/*  86 */       System.out.println("findInfoTable " + getNomTable() + " par Reference ");
/*     */     } finally {
/*     */       try {
/*  89 */         if (st != null) {
/*  90 */           st.close();
/*     */         }
/*  92 */         if (rs != null) {
/*  93 */           rs.close();
/*     */         }
/*  95 */       } catch (SQLException e) {
/*  96 */         System.out.println("Erreur Fermeture SQL RechercheExecution ".concat(String.valueOf(String.valueOf(e.getMessage()))));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setNomTable(String nomTable) {
/* 102 */     this.nomTable = nomTable;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\Table.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */