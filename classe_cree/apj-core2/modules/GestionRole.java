/*     */ package modules;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassMAPTable;
/*     */ import config.Table;
/*     */ import java.sql.Connection;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.Vector;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import utilisateur.Restriction;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GestionRole
/*     */ {
/*     */   public int testRestriction(String idrole, String permission, String table, String direc, Connection c) throws Exception {
/*     */     try {
/*  35 */       Restriction r = new Restriction();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  41 */       r.setTablename(table);
/*  42 */       String aw = " AND idaction='" + permission + "' and IDDIRECTION='" + direc + "'";
/*     */       
/*  44 */       Restriction[] res = (Restriction[])CGenUtil.rechercher((ClassMAPTable)r, null, null, c, aw);
/*     */       
/*  46 */       if (res != null && res.length != 0) {
/*  47 */         return 1;
/*     */       }
/*  49 */       return 0;
/*  50 */     } catch (Exception ex) {
/*  51 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getAllTAble(Connection con) throws Exception {
/*     */     try {
/*  63 */       String req = "SELECT table_name FROM matable";
/*  64 */       Statement s = con.createStatement();
/*  65 */       ResultSet res = s.executeQuery(req);
/*  66 */       Vector<String> v = new Vector();
/*  67 */       while (res.next()) {
/*  68 */         String st = res.getString(1);
/*  69 */         v.add(st);
/*     */       } 
/*  71 */       String[] valin = new String[v.size()];
/*  72 */       v.copyInto((Object[])valin);
/*  73 */       return valin;
/*  74 */     } catch (Exception e) {
/*  75 */       throw e;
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
/*     */   public void ajoutrestriction(String[] valtab, String idrole, String act, Connection c) throws Exception {
/*     */     try {
/*  89 */       for (int i = 0; i < valtab.length; i++) {
/*  90 */         Restriction r = new Restriction(idrole, act, valtab[i]);
/*     */         
/*  92 */         r.construirePK(c);
/*  93 */         r.insertToTableWithHisto("1060", c);
/*     */       } 
/*  95 */     } catch (Exception ex) {
/*  96 */       ex.printStackTrace();
/*  97 */       throw ex;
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
/*     */   public void ajoutrestriction(String[] valtab, String idrole, String act, String depart, Connection c) throws Exception {
/*     */     try {
/* 113 */       for (int i = 0; i < valtab.length; i++) {
/* 114 */         Restriction r = new Restriction(idrole, act, valtab[i], null, null, depart);
/* 115 */         r.construirePK(c);
/* 116 */         r.insertToTableWithHisto("1060", c);
/*     */       } 
/* 118 */     } catch (Exception ex) {
/* 119 */       ex.printStackTrace();
/* 120 */       throw ex;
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
/*     */   public void modifRestriction(String[] valtab, String idrole, String ajout, String modif, String suppr, String read, HttpServletRequest req, Connection c) throws Exception {}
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
/*     */   public void updateRestriction(String tab, String rest, String role, String act, HttpServletRequest req, Connection c) throws Exception {
/*     */     try {
/* 151 */       Restriction r = new Restriction();
/* 152 */       r.setId(rest);
/* 153 */       r.deleteToTable();
/* 154 */       if (act != null) {
/* 155 */         r = new Restriction(role, act, tab);
/* 156 */         r.insertToTableWithHisto("UPDATE RESTRICTION");
/*     */       } 
/* 158 */     } catch (Exception e) {
/* 159 */       e.printStackTrace();
/* 160 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Table[] getListeTable(String role, String adr) throws Exception {
/* 171 */     Connection con = null;
/*     */     try {
/* 173 */       con = (new UtilDB()).GetConn();
/* 174 */       String req = "SELECT * FROM matable where 1<2 and  table_name not in(select r.tablename from restriction r where r.idrole='" + role + "' and r.iddirection='" + adr + "')";
/*     */       
/* 176 */       Statement s = con.createStatement();
/* 177 */       ResultSet res = s.executeQuery(req);
/* 178 */       Vector<Table> v = new Vector();
/* 179 */       while (res.next()) {
/* 180 */         Table st = new Table();
/* 181 */         st.setTable_name(res.getString(1));
/* 182 */         v.add(st);
/*     */       } 
/* 184 */       Table[] valin = new Table[v.size()];
/* 185 */       v.copyInto((Object[])valin);
/* 186 */       return valin;
/* 187 */     } catch (SQLException e) {
/* 188 */       throw e;
/*     */     } finally {
/*     */       
/* 191 */       if (con != null) con.close(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\modules\GestionRole.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */