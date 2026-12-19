/*    */ package config;
/*    */ 
/*    */ import bean.ClassMAPTable;
/*    */ import java.sql.Connection;
/*    */ import java.sql.ResultSet;
/*    */ import java.sql.SQLException;
/*    */ import java.sql.Statement;
/*    */ import java.util.Vector;
/*    */ import utilitaire.UtilDB;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Table
/*    */   extends ClassMAPTable
/*    */ {
/*    */   private String table_name;
/*    */   
/*    */   public Table() {
/* 25 */     setNomTable("table");
/*    */   }
/*    */   
/*    */   public Table(String name) {
/* 29 */     setNomTable("table");
/* 30 */     this.table_name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTuppleID() {
/* 35 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAttributIDName() {
/* 40 */     return null;
/*    */   }
/*    */   
/*    */   public String getTable_name() {
/* 44 */     return this.table_name;
/*    */   }
/*    */   
/*    */   public void setTable_name(String table_name) {
/* 48 */     this.table_name = table_name;
/*    */   }
/*    */   
/*    */   public Table[] getListeTable(String role) throws SQLException, Exception {
/* 52 */     Connection con = (new UtilDB()).GetConn();
/*    */     try {
/* 54 */       String req = "SELECT * FROM matable where 1<2 and  table_name not in(select r.nomtable from restriction r where r.idrole='" + role + "')";
/* 55 */       System.out.print(req);
/* 56 */       Statement s = con.createStatement();
/* 57 */       ResultSet res = s.executeQuery(req);
/* 58 */       Vector<Table> v = new Vector();
/* 59 */       while (res.next()) {
/* 60 */         Table st = new Table();
/* 61 */         st.setTable_name(res.getString(1));
/* 62 */         v.add(st);
/*    */       } 
/* 64 */       Table[] valin = new Table[v.size()];
/* 65 */       v.copyInto((Object[])valin);
/* 66 */       return valin;
/* 67 */     } catch (Exception e) {
/* 68 */       throw e;
/*    */     } finally {
/*    */       
/* 71 */       if (con != null)
/* 72 */         con.close(); 
/*    */     } 
/*    */   }
/*    */   public Table[] getListeTable(String role, String adr) throws SQLException, Exception {
/* 76 */     Connection con = (new UtilDB()).GetConn();
/*    */     
/*    */     try {
/* 79 */       String req = "SELECT * FROM matable where 1<2 and  table_name not in(select r.tablename from restriction r where r.idrole='" + role + "' and r.iddirection='" + adr + ")";
/*    */       
/* 81 */       Statement s = con.createStatement();
/* 82 */       ResultSet res = s.executeQuery(req);
/* 83 */       Vector<Table> v = new Vector();
/* 84 */       while (res.next()) {
/* 85 */         Table st = new Table();
/* 86 */         st.setTable_name(res.getString(1));
/* 87 */         v.add(st);
/*    */       } 
/* 89 */       Table[] valin = new Table[v.size()];
/* 90 */       v.copyInto((Object[])valin);
/* 91 */       return valin;
/* 92 */     } catch (Exception e) {
/* 93 */       throw e;
/*    */     } finally {
/*    */       
/* 96 */       if (con != null) con.close(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\config\Table.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */