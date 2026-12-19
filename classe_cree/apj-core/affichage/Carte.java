/*     */ package affichage;
/*     */ 
/*     */ import bean.CGenUtil;
/*     */ import bean.ClassGeom;
/*     */ import bean.ClassMAPTable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.postgis.Point;
/*     */ import service.SigService;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Carte
/*     */ {
/*     */   private ClassMAPTable[] data;
/*  44 */   private String libelleMarker = "id";
/*     */   
/*     */   private boolean isCreate = false;
/*     */   
/*     */   private String legende;
/*     */   private String[] libelleMarkerlist;
/*     */   private String lien;
/*     */   
/*     */   public boolean isIsCreate() {
/*  53 */     return this.isCreate;
/*     */   }
/*     */   
/*     */   public void setIsCreate(boolean isCreate) {
/*  57 */     this.isCreate = isCreate;
/*     */   }
/*     */   
/*     */   public String[] getLibelleMarkerlist() {
/*  61 */     return this.libelleMarkerlist;
/*     */   }
/*     */   
/*     */   public void setLibelleMarkerlist(String[] libelleMarkerlist) {
/*  65 */     this.libelleMarkerlist = libelleMarkerlist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Carte() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Carte(ClassMAPTable[] data) {
/*  80 */     setData(data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Carte(ClassMAPTable[] data, String libelleMarker) {
/*  89 */     this.data = data;
/*  90 */     this.libelleMarker = libelleMarker;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Carte(ClassMAPTable[] data, String libelleMarker, String[] libelleMarkerlist) {
/* 100 */     this.data = data;
/* 101 */     this.libelleMarker = libelleMarker;
/* 102 */     this.libelleMarkerlist = libelleMarkerlist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Carte newInstance(ClassMAPTable[] data, String libelleMarker, String[] libelleMarkerlist) {
/*     */     try {
/* 113 */       String impl = System.getProperty("carte.impl");
/* 114 */       if (impl != null && !impl.isEmpty()) {
/* 115 */         Class<?> clazz = Class.forName(impl);
/* 116 */         return clazz
/* 117 */           .getConstructor(new Class[] { ClassMAPTable[].class, String.class, String[].class
/* 118 */             }).newInstance(new Object[] { data, libelleMarker, libelleMarkerlist });
/*     */       } 
/* 120 */     } catch (Exception e) {
/* 121 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 125 */     return new Carte(data, libelleMarker, libelleMarkerlist);
/*     */   }
/*     */   
/*     */   public ClassMAPTable[] getData() {
/* 129 */     return this.data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setData(ClassMAPTable[] data) {
/* 136 */     this.data = data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addData(ClassMAPTable[] data2) {
/* 143 */     ArrayList<ClassMAPTable> taloha = new ArrayList<>();
/* 144 */     for (ClassMAPTable avant : this.data) {
/* 145 */       taloha.add(avant);
/*     */     }
/* 147 */     for (ClassMAPTable nouveau : data2) {
/* 148 */       taloha.add(nouveau);
/*     */     }
/* 150 */     this.data = (ClassMAPTable[])new ClassGeom[taloha.size()];
/* 151 */     for (int i = 0; i < taloha.size(); i++) {
/* 152 */       this.data[i] = taloha.get(i);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLIbelleMarker() {
/* 161 */     return this.libelleMarker;
/*     */   }
/*     */   
/*     */   public void setLibelleMarker(String libelle) {
/* 165 */     this.libelleMarker = libelle;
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
/*     */   public String getMarkers() throws Exception {
/* 179 */     String retour = "";
/* 180 */     ClassMAPTable[] liste = this.data;
/*     */     try {
/* 182 */       if (liste != null && liste.length > 0) {
/* 183 */         retour = retour + "<script>";
/* 184 */         for (int i = 0; i < liste.length; i++)
/*     */         {
/* 186 */           retour = retour + "var marker=L.marker([" + CGenUtil.getValeurFieldByMethod(liste[i], "lattitude") + ", " + CGenUtil.getValeurFieldByMethod(liste[i], "longitude") + "]).addTo(map);\n        marker.bindPopup(\"<b>" + CGenUtil.getValeurFieldByMethod(liste[i], this.libelleMarker) + "</b>\");";
/*     */         }
/* 188 */         retour = retour + "</script>";
/*     */       } 
/* 190 */     } catch (Exception e) {
/* 191 */       throw e;
/*     */     } 
/* 193 */     return retour;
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
/*     */   public String getMarkers2() throws Exception {
/* 206 */     String retour = "";
/* 207 */     ClassMAPTable[] liste = this.data;
/*     */     try {
/* 209 */       if (liste != null && liste.length > 0) {
/* 210 */         retour = retour + "<script>";
/* 211 */         Point p = null;
/* 212 */         for (int i = 0; i < liste.length; i++) {
/* 213 */           p = new Point(CGenUtil.getValeurFieldByMethod(liste[i], "geom").toString());
/*     */           
/* 215 */           retour = retour + "var marker=L.marker([" + p.getX() + ", " + p.getY() + "]).addTo(map);\n        marker.bindPopup(\"<b>" + CGenUtil.getValeurFieldByMethod(liste[i], this.libelleMarker) + "</b>\");";
/*     */         } 
/* 217 */         retour = retour + "</script>";
/*     */       } 
/* 219 */     } catch (Exception e) {
/* 220 */       throw e;
/*     */     } 
/* 222 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCircles2() throws Exception {
/* 233 */     String retour = "";
/* 234 */     ClassMAPTable[] liste = this.data;
/*     */     try {
/* 236 */       if (liste != null && liste.length > 0) {
/* 237 */         retour = retour + "<script>";
/* 238 */         Point p = null;
/* 239 */         for (int i = 0; i < liste.length; i++) {
/* 240 */           p = new Point(CGenUtil.getValeurFieldByMethod(liste[i], "geom").toString());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 247 */           retour = retour + "var circle = L.circle([" + p.getX() + ", " + p.getY() + "], {\n                color: 'red',\n                fillColor: '#f03',\n                fillOpacity: 1,\n                radius: 5\n        }).addTo(map);\n        circle.bindPopup(\"<b>" + CGenUtil.getValeurFieldByMethod(liste[i], this.libelleMarker) + "</b>\");";
/*     */         } 
/* 249 */         retour = retour + "</script>";
/*     */       } 
/* 251 */     } catch (Exception e) {
/* 252 */       throw e;
/*     */     } 
/* 254 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCircles() throws Exception {
/* 265 */     String retour = "";
/* 266 */     ClassMAPTable[] liste = this.data;
/*     */     try {
/* 268 */       if (liste != null && liste.length > 0) {
/* 269 */         retour = retour + "<script>";
/* 270 */         for (int i = 0; i < liste.length; i++) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 277 */           retour = retour + "var circle = L.circle([" + CGenUtil.getValeurFieldByMethod(liste[i], "lattitude") + ", " + CGenUtil.getValeurFieldByMethod(liste[i], "longitude") + "], {\n                color: 'red',\n                fillColor: '#f03',\n                fillOpacity: 1,\n                radius: 5\n        }).addTo(map);\n        circle.bindPopup(\" " + CGenUtil.getValeurFieldByMethod(liste[i], this.libelleMarker) + " \").openPopup();";
/* 278 */           if (this.libelleMarker != null) {
/* 279 */             retour = retour + "circle.bindPopup(\" " + CGenUtil.getValeurFieldByMethod(liste[i], this.libelleMarker) + " \").openPopup();";
/*     */           }
/*     */         } 
/* 282 */         retour = retour + "</script>";
/*     */       } 
/* 284 */     } catch (Exception e) {
/* 285 */       throw e;
/*     */     } 
/* 287 */     return retour;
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
/*     */   public String drawPolygon(Point[] liste, String legende) {
/* 299 */     String retour = "<script>";
/* 300 */     if (liste != null && liste.length > 0) {
/* 301 */       retour = retour + "var polygon = L.polygon([";
/* 302 */       for (int i = 0; i < liste.length; i++) {
/* 303 */         retour = retour + "[" + liste[i].getX() + "," + liste[i].getY() + "]";
/* 304 */         if (i != liste.length - 1) {
/* 305 */           retour = retour + ",";
/*     */         }
/*     */       } 
/* 308 */       retour = retour + "]).addTo(map);";
/* 309 */       retour = retour + "polygon.bindPopup(\" " + legende + " \").openPopup();";
/*     */     } 
/* 311 */     retour = retour + "</script>";
/* 312 */     return retour;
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
/*     */   public String drawCircleMarker(Point[] liste, String legende, String couleur) {
/* 326 */     String retour = "";
/* 327 */     if (liste != null && liste.length > 0) {
/* 328 */       retour = retour + "<script> var alavany=circle.length;";
/* 329 */       if (couleur == null || couleur.compareTo("") == 0) couleur = "red"; 
/* 330 */       for (int i = 0; i < liste.length; i++) {
/* 331 */         retour = retour + "circle[alavany] = L.circle([" + liste[i].getX() + ", " + liste[i].getY() + "], {\n                color: '" + couleur + "',\n                fillColor: '" + couleur + "',\n                fillOpacity: 1,\n                radius: 5\n        }).addTo(map);\n        circle[alavany].bindPopup(\" " + legende + " \").openPopup();";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 339 */       retour = retour + "</script>";
/*     */     } 
/* 341 */     return retour;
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
/*     */   public String drawMarker(Point[] liste, String legende) {
/* 353 */     String retour = "";
/* 354 */     if (liste != null && liste.length > 0) {
/* 355 */       retour = retour + "<script>var longueur=marker.length;";
/* 356 */       for (int i = 0; i < liste.length; i++) {
/* 357 */         retour = retour + "var greenIcon = L.icon({\n    iconUrl: 'https://img.icons8.com/plasticine/344/bridge.png',\n    iconSize:     [20, 20] \n});";
/*     */ 
/*     */ 
/*     */         
/* 361 */         retour = retour + "marker[longueur]=L.marker([" + liste[i].getX() + ", " + liste[i].getY() + "], {icon: greenIcon}).addTo(map);";
/* 362 */         retour = retour + "marker[longueur].bindPopup(\" " + legende + " \").openPopup();";
/*     */       } 
/* 364 */       retour = retour + "</script>";
/*     */     } 
/* 366 */     return retour;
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
/*     */   public String drawImage(Point[] liste, String legende, String image) {
/* 379 */     String retour = "";
/* 380 */     if (liste != null && liste.length > 0) {
/* 381 */       retour = retour + "<script>";
/* 382 */       for (int i = 0; i < liste.length; i++) {
/* 383 */         retour = retour + "var greenIcon = L.icon({\n    iconUrl: '" + image + "',\n    iconSize:     [20, 20] \n});";
/*     */ 
/*     */ 
/*     */         
/* 387 */         retour = retour + "var marker=L.marker([" + liste[i].getX() + ", " + liste[i].getY() + "], {icon: greenIcon}).addTo(map);";
/* 388 */         retour = retour + "marker.bindPopup(\" " + legende + " \").openPopup();";
/*     */       } 
/* 390 */       retour = retour + "</script>";
/*     */     } 
/* 392 */     return retour;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String drawStyledPolyline(Point[] liste, String color) {
/* 403 */     String retour = "";
/* 404 */     if (liste != null && liste.length > 0) {
/* 405 */       retour = "<script>var longueur1=polyline.length;polyline[longueur1] = L.polyline([";
/*     */       
/* 407 */       for (int i = 0; i < liste.length; i++) {
/* 408 */         retour = retour + "[" + liste[i].getX() + "," + liste[i].getY() + "]";
/* 409 */         if (i != liste.length - 1) {
/* 410 */           retour = retour + ",";
/*     */         }
/*     */       } 
/* 413 */       retour = retour + "]).addTo(map);";
/* 414 */       if (color != null && color.compareTo("") != 0) {
/* 415 */         retour = retour + "polyline[longueur1].setStyle({\n    color: '" + color + "'\n});";
/*     */       }
/*     */ 
/*     */       
/* 419 */       retour = retour + "</script>";
/*     */     } 
/* 421 */     return retour;
/*     */   }
/*     */   public String getCouleur(ClassGeom geom) {
/* 424 */     String color = "red";
/* 425 */     return color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String showGeometry(Boolean circles, String color) throws Exception {
/* 436 */     String retour = "";
/* 437 */     SigService sig = new SigService();
/* 438 */     ClassGeom[] liste = (ClassGeom[])this.data;
/* 439 */     String sousCat = null;
/* 440 */     String lienImage = null, coul = null;
/*     */     try {
/* 442 */       if (liste != null && liste.length > 0) {
/* 443 */         Point[] p = null;
/* 444 */         int test = 0;
/* 445 */         for (int i = 0; i < liste.length; i++) {
/* 446 */           p = sig.getAllPoints(liste[i]);
/* 447 */           if (p != null && p.length > 0) {
/* 448 */             test = sig.getTypeGeom(liste[i]);
/* 449 */             String after = "";
/* 450 */             if (getLien() != null && !getLien().isEmpty())
/* 451 */               after = "<br/><center><a href='" + getLien() + "&" + liste[i].getAttributIDName() + "=" + liste[i].getTuppleID() + "'><i class='glyphicon glyphicon-info-sign'></i> Voir Fiche</a></center>"; 
/* 452 */             String markernom = "";
/* 453 */             if (this.libelleMarkerlist != null && this.libelleMarkerlist.length != 0) {
/*     */               
/* 455 */               for (int j = 0; j < this.libelleMarkerlist.length; j++) {
/* 456 */                 String valeur = "" + CGenUtil.getValeurFieldByMethod((ClassMAPTable)liste[i], this.libelleMarkerlist[j]);
/* 457 */                 if (valeur != null && valeur.compareToIgnoreCase("null") != 0) {
/* 458 */                   markernom = markernom + "" + valeur + "<br/>";
/*     */                 }
/*     */               } 
/*     */             } else {
/*     */               
/* 463 */               markernom = this.libelleMarker;
/*     */             } 
/* 465 */             switch (test) {
/*     */               case 1:
/* 467 */                 color = getCouleur(liste[i]);
/* 468 */                 retour = retour + drawCircleMarker(p, markernom + after, color);
/*     */                 break;
/*     */               case 2:
/* 471 */                 retour = retour + drawPolygon(p, (String)CGenUtil.getValeurFieldByMethod((ClassMAPTable)liste[i], this.libelleMarker) + after);
/*     */                 break;
/*     */               case 3:
/* 474 */                 retour = retour + drawStyledPolyline(p, null);
/*     */                 break;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 480 */     } catch (Exception e) {
/* 481 */       e.printStackTrace();
/* 482 */       throw e;
/*     */     } 
/* 484 */     return retour;
/*     */   }
/*     */   public String showGeometry(Boolean circles, String color, String champ) throws Exception {
/* 487 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createLegend(String legendeMarker, HashMap<String, String> couleurNom) {
/* 495 */     this.legende = "<script>var legend = L.control({ position: \"bottomright\" });\n\t\t\tlegend.onAdd = function(mymap) {\n                       var div = L.DomUtil.create(\"div\", \"legend\");\n                       div.innerHTML += \"<h4>L&eacute;gendes</h4>\";\n";
/*     */ 
/*     */ 
/*     */     
/* 499 */     if (legendeMarker != null && legendeMarker.compareTo("") != 0)
/* 500 */       this.legende += "div.innerHTML += '<i class=\"icon\" style=\"background-image: url(https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.5.1/images/marker-icon.png);background-repeat: no-repeat;\"></i><span>" + legendeMarker + "</span><br>';\n"; 
/* 501 */     if (couleurNom != null && !couleurNom.isEmpty()) {
/* 502 */       for (Map.Entry<String, String> mapentry : couleurNom.entrySet()) {
/* 503 */         if (mapentry.getKey().toString().startsWith("https") && !mapentry.getKey().toString().endsWith(" "))
/* 504 */           this.legende += "div.innerHTML += '<img src=" + mapentry.getKey() + "><span>" + mapentry.getValue() + "</span><br>';\n"; 
/* 505 */         if (mapentry.getKey().toString().startsWith("https") && mapentry.getKey().toString().endsWith(" ")) {
/* 506 */           String[] liste = mapentry.getKey().toString().split("!");
/* 507 */           this.legende += "div.innerHTML += '<img src=" + liste[0] + "><i style=\"background: " + liste[1] + ";\"></i><span>" + mapentry.getValue() + "</span><br>';\n";
/* 508 */         }  if (!mapentry.getKey().toString().startsWith("https") && !mapentry.getKey().toString().endsWith(" ")) {
/* 509 */           this.legende += "div.innerHTML += '<i style=\"background: " + mapentry.getKey() + ";\"></i><span>" + mapentry.getValue() + "</span><br>';\n";
/*     */         }
/*     */       } 
/*     */     }
/* 513 */     this.legende += "return div;\n}\n\nlegend.addTo(map);</script>";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHtml() {
/* 519 */     String retour = ElementCarte.getElementBase();
/* 520 */     if (isIsCreate()) {
/* 521 */       return retour + ElementCarte.getElementCreate() + ElementCarte.getPosition;
/*     */     }
/* 523 */     return retour + this.legende + ElementCarte.printable;
/*     */   }
/*     */   
/*     */   public String getLien() {
/* 527 */     return this.lien;
/*     */   }
/*     */   
/*     */   public void setLien(String lien) {
/* 531 */     this.lien = lien;
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Carte.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */