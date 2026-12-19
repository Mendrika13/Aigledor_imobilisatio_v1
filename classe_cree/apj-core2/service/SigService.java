/*     */ package service;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassGeom;
/*     */ import bean.ClassMAPTable;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.HashMap;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import org.postgis.LineString;
/*     */ import org.postgis.Point;
/*     */ import org.postgis.Polygon;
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
/*     */ public class SigService
/*     */ {
/*     */   public Object avoirInstance(String className) throws Exception {
/*  34 */     Object o = null;
/*     */     try {
/*  36 */       Class<?> clazz = Class.forName(className);
/*  37 */       Constructor<?> ctor = clazz.getConstructor(null);
/*  38 */       o = ctor.newInstance(null);
/*  39 */     } catch (Exception e) {
/*  40 */       throw e;
/*     */     } 
/*  42 */     return o;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getFieldName(ClassMAPTable c) throws Exception {
/*  52 */     String[] val = null;
/*     */     try {
/*  54 */       Field[] liste = c.getFieldList();
/*  55 */       if (liste != null) {
/*  56 */         val = new String[liste.length];
/*  57 */         for (int i = 0; i < liste.length; i++) {
/*  58 */           val[i] = liste[i].getName();
/*     */         }
/*     */       } 
/*  61 */     } catch (Exception e) {
/*  62 */       throw e;
/*     */     } 
/*  64 */     return val;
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
/*     */   public ClassGeom[] callfunction(String functionName, String couche1, String couche2) throws Exception {
/*  76 */     ClassGeom[] liste = null;
/*     */     try {
/*  78 */       Class<?> base = Class.forName("bean.ClassGeom");
/*     */       
/*  80 */       Class<?> clazz = Class.forName(couche1);
/*  81 */       Constructor<?> ctor = clazz.getConstructor(null);
/*  82 */       Object object = ctor.newInstance(null);
/*     */       
/*  84 */       Class<?> clazz1 = Class.forName(couche2);
/*  85 */       Constructor<?> ctor1 = clazz1.getConstructor(null);
/*  86 */       Object object1 = ctor1.newInstance(null);
/*     */       
/*  88 */       Class<?> clazz2 = Class.forName("java.lang.String");
/*     */       
/*  90 */       Class[] cArg = new Class[3];
/*  91 */       cArg[0] = base;
/*  92 */       cArg[1] = base;
/*  93 */       cArg[2] = clazz2;
/*     */       
/*  95 */       String aw = "";
/*  96 */       Object[] liste11 = { object, object1, aw };
/*  97 */       if (functionName.compareTo("around") == 0) {
/*  98 */         liste11 = new Object[4];
/*  99 */         liste11[0] = object;
/* 100 */         liste11[1] = object1;
/* 101 */         liste11[2] = "1";
/* 102 */         liste11[3] = aw;
/*     */         
/* 104 */         cArg = new Class[4];
/* 105 */         cArg[0] = base;
/* 106 */         cArg[1] = base;
/* 107 */         cArg[2] = clazz2;
/* 108 */         cArg[3] = Class.forName("java.lang.String");
/*     */       } 
/* 110 */       liste = (ClassGeom[])getClass().getMethod(functionName, cArg).invoke(this, liste11);
/* 111 */     } catch (Exception e) {
/* 112 */       throw e;
/*     */     } 
/* 114 */     return liste;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashMap<String, String> getFonction() {
/* 122 */     HashMap<String, String> liste = new HashMap<>();
/* 123 */     liste.put("Autour de", "around");
/* 124 */     liste.put("Est disjoint de", "isDisjoint");
/* 125 */     liste.put("Intersecte", "intersect");
/* 126 */     liste.put("Contient", "contains");
/* 127 */     liste.put("Coupe", "cut");
/* 128 */     liste.put("Touche", "touch");
/* 129 */     return liste;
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
/*     */   public ClassGeom[] around(ClassGeom surround, ClassGeom center, String distance, String aw, HttpServletRequest request) throws Exception {
/* 144 */     ClassGeom[] liste = null;
/*     */     try {
/* 146 */       String wr = "";
/* 147 */       Field[] critere = surround.getFieldList();
/* 148 */       for (int i = 0; i < critere.length; i++) {
/* 149 */         Object val = surround.getValField(critere[i]);
/* 150 */         if (val != null && request.getParameter(critere[i].getName()) != null) {
/* 151 */           if (val instanceof Integer || val instanceof Double) {
/* 152 */             wr = wr + " and b." + critere[i].getName() + " = '" + val + "'";
/*     */           } else {
/* 154 */             wr = wr + " and b." + critere[i].getName() + " like '%" + val + "%'";
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 159 */       String requete = "SELECT a.*,ST_Distance(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_DWithin(a.geom, b.geom, " + distance + ")\nwhere ST_Distance(a.geom, b.geom)>0 " + wr + " " + aw;
/*     */ 
/*     */       
/* 162 */       System.out.println(requete);
/* 163 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 164 */     } catch (Exception e) {
/* 165 */       throw e;
/*     */     } 
/* 167 */     return liste;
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
/*     */   public ClassGeom[] intersect(ClassGeom surround, ClassGeom center, String aw) throws Exception {
/* 180 */     ClassGeom[] liste = null;
/*     */ 
/*     */     
/*     */     try {
/* 184 */       String requete = "SELECT a.*,ST_Intersects(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_Intersects(a.geom, b.geom)\nwhere ST_Intersects(a.geom, b.geom) is not null " + aw;
/*     */ 
/*     */       
/* 187 */       System.out.println("requete=" + requete);
/* 188 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 189 */     } catch (Exception e) {
/* 190 */       throw e;
/*     */     } 
/* 192 */     return liste;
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
/*     */   public ClassGeom[] isDisjoint(ClassGeom surround, ClassGeom center, String aw) throws Exception {
/* 205 */     ClassGeom[] liste = null;
/*     */ 
/*     */     
/*     */     try {
/* 209 */       String requete = "SELECT a.*,ST_Disjoint(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_Disjoint(a.geom, b.geom)\nwhere ST_Disjoint(a.geom, b.geom) is not null " + aw;
/*     */ 
/*     */       
/* 212 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 213 */       System.out.println(requete);
/* 214 */     } catch (Exception e) {
/* 215 */       throw e;
/*     */     } 
/* 217 */     return liste;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassGeom[] contains(ClassGeom surround, ClassGeom center, String aw) throws Exception {
/* 228 */     ClassGeom[] liste = null;
/*     */ 
/*     */     
/*     */     try {
/* 232 */       String requete = "SELECT a.*,ST_Contains(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_Contains(a.geom, b.geom)\nwhere ST_Contains(a.geom, b.geom) is not null " + aw;
/*     */ 
/*     */       
/* 235 */       System.out.println(requete);
/* 236 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 237 */     } catch (Exception e) {
/* 238 */       throw e;
/*     */     } 
/* 240 */     return liste;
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
/*     */   public ClassGeom[] cut(ClassGeom surround, ClassGeom center, String aw) throws Exception {
/* 253 */     ClassGeom[] liste = null;
/*     */ 
/*     */     
/*     */     try {
/* 257 */       String requete = "SELECT a.*,ST_Crosses(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_Crosses(a.geom, b.geom)\nwhere ST_Crosses(a.geom, b.geom) is not null " + aw;
/*     */ 
/*     */       
/* 260 */       System.out.println(requete);
/* 261 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 262 */     } catch (Exception e) {
/* 263 */       throw e;
/*     */     } 
/* 265 */     return liste;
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
/*     */   public ClassGeom[] touch(ClassGeom surround, ClassGeom center, String aw) throws Exception {
/* 277 */     ClassGeom[] liste = null;
/*     */ 
/*     */     
/*     */     try {
/* 281 */       String requete = "SELECT a.*,ST_Touches(a.geom, b.geom)\nFROM " + surround.getNomTable() + " a\nLEFT JOIN " + center.getNomTable() + " b\nON ST_Touches(a.geom, b.geom)\nwhere ST_Touches(a.geom, b.geom) is not null " + aw;
/*     */ 
/*     */       
/* 284 */       System.out.println(requete);
/* 285 */       liste = (ClassGeom[])CGenUtil.rechercher((ClassMAPTable)surround, requete);
/* 286 */     } catch (Exception e) {
/* 287 */       throw e;
/*     */     } 
/* 289 */     return liste;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTypeGeom(ClassGeom geometry) throws Exception {
/* 299 */     int val = 0;
/*     */     try {
/* 301 */       if (CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, "geom") != null) {
/* 302 */         String value = CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, "geom").toString();
/* 303 */         if (value.contains("POINT"))
/* 304 */           return 1; 
/* 305 */         if (value.contains("POLYGON"))
/* 306 */           return 2; 
/* 307 */         if (value.contains("LINESTRING"))
/* 308 */           return 3; 
/* 309 */         if (value.contains("CIRCLE")) {
/* 310 */           return 4;
/*     */         }
/*     */       } 
/* 313 */     } catch (Exception e) {
/* 314 */       throw e;
/*     */     } 
/* 316 */     return val;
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
/*     */   public Point[] getAllPoints(ClassGeom geometry) throws Exception {
/* 328 */     Point[] liste = null; try {
/*     */       Polygon p; LineString l;
/* 330 */       int test = getTypeGeom(geometry);
/* 331 */       switch (test) {
/*     */         case 1:
/* 333 */           liste = new Point[1];
/* 334 */           liste[0] = new Point(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, "geom").toString());
/*     */           break;
/*     */         case 2:
/* 337 */           p = new Polygon(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, "geom").toString());
/* 338 */           liste = p.getRing(0).getPoints();
/*     */           break;
/*     */         case 3:
/* 341 */           l = new LineString(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, "geom").toString());
/* 342 */           liste = l.getPoints();
/*     */           break;
/*     */       } 
/* 345 */     } catch (Exception e) {
/* 346 */       throw e;
/*     */     } 
/* 348 */     return liste;
/*     */   }
/*     */   
/*     */   public int getTypeGeom(ClassGeom geometry, String champ) throws Exception {
/* 352 */     int val = 0;
/*     */     try {
/* 354 */       if (CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, champ) != null) {
/* 355 */         String value = CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, champ).toString();
/* 356 */         if (value.contains("POINT"))
/* 357 */           return 1; 
/* 358 */         if (value.contains("POLYGON"))
/* 359 */           return 2; 
/* 360 */         if (value.contains("LINESTRING"))
/* 361 */           return 3; 
/* 362 */         if (value.contains("CIRCLE")) {
/* 363 */           return 4;
/*     */         }
/*     */       } 
/* 366 */     } catch (Exception e) {
/* 367 */       throw e;
/*     */     } 
/* 369 */     return val;
/*     */   }
/*     */   
/*     */   public Point[] getAllPoints(ClassGeom geometry, String champ) throws Exception {
/* 373 */     Point[] liste = null; try {
/*     */       Polygon p; LineString l;
/* 375 */       int test = getTypeGeom(geometry, champ);
/* 376 */       switch (test) {
/*     */         case 1:
/* 378 */           liste = new Point[1];
/* 379 */           liste[0] = new Point(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, champ).toString());
/*     */           break;
/*     */         case 2:
/* 382 */           p = new Polygon(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, champ).toString());
/* 383 */           liste = p.getRing(0).getPoints();
/*     */           break;
/*     */         case 3:
/* 386 */           l = new LineString(CGenUtil.getValeurFieldByMethod((ClassMAPTable)geometry, champ).toString());
/* 387 */           liste = l.getPoints();
/*     */           break;
/*     */       } 
/* 390 */     } catch (Exception e) {
/* 391 */       throw e;
/*     */     } 
/* 393 */     return liste;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\service\SigService.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */