/*     */ package reporting.utilitaire;
/*     */ import com.fasterxml.jackson.databind.ObjectMapper;
/*     */ import java.lang.reflect.Field;
/*     */ import java.net.URL;
/*     */ import java.net.URLDecoder;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Paths;
/*     */ import java.security.CodeSource;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.jar.JarEntry;
/*     */ import java.util.jar.JarFile;
/*     */ import org.json.JSONArray;
/*     */ import org.json.JSONObject;
/*     */ 
/*     */ public class ExportJarClassesToJson {
/*     */   public String[] classNames;
/*     */   
/*     */   public String[] getClassNames() {
/*  24 */     return this.classNames;
/*     */   }
/*     */   
/*     */   public void setClassNames(String[] classNames) {
/*  28 */     this.classNames = classNames;
/*     */   }
/*     */   
/*     */   public List<String> exportProjectEjbClasses() {
/*  32 */     List<String> classes = new ArrayList<>();
/*     */     try {
/*  34 */       CodeSource src = ExportJarClassesToJson.class.getProtectionDomain().getCodeSource();
/*  35 */       if (src == null) {
/*  36 */         throw new RuntimeException("Impossible de localiser le code source pour obtenir le chemin du JAR.");
/*     */       }
/*  38 */       URL jarUrl = src.getLocation();
/*  39 */       String decodedPath = URLDecoder.decode(jarUrl.getPath(), "UTF-8");
/*  40 */       if (!decodedPath.endsWith("teamTask-ejb.jar")) {
/*  41 */         decodedPath = decodedPath.replace("TeamTask.war/WEB-INF/classes/", "teamTask-ejb.jar");
/*     */       }
/*     */       
/*  44 */       JarFile jarFile = new JarFile(decodedPath);
/*  45 */       Enumeration<JarEntry> entries = jarFile.entries();
/*     */       
/*  47 */       List<Map<String, Object>> classesInfo = new ArrayList<>();
/*     */       
/*  49 */       while (entries.hasMoreElements()) {
/*  50 */         JarEntry entry = entries.nextElement();
/*  51 */         if (entry.isDirectory() || !entry.getName().endsWith(".class")) {
/*     */           continue;
/*     */         }
/*     */         
/*  55 */         String className = entry.getName().replace('/', '.').replace(".class", "");
/*     */         
/*     */         try {
/*  58 */           Map<String, Object> classInfo = new HashMap<>();
/*  59 */           Class<?> cls = Class.forName(className);
/*     */           
/*  61 */           classInfo.put("className", cls.getName());
/*  62 */           classInfo.put("package", (cls.getPackage() != null) ? cls.getPackage().getName() : "");
/*     */           
/*  64 */           classes.add((String)classInfo.get("className"));
/*     */           
/*  66 */           mapAttributes(classInfo, cls);
/*     */           
/*  68 */           classesInfo.add(classInfo);
/*  69 */         } catch (Throwable ex) {
/*  70 */           System.out.println("Impossible de charger : " + className + " --> " + ex.getMessage());
/*     */         } 
/*     */       } 
/*  73 */       jarFile.close();
/*     */       
/*  75 */       ObjectMapper mapper = new ObjectMapper();
/*     */       
/*  77 */       String dir = ConstanteCR.BASE_DIR + "/" + "TeamTask.war" + "/Json/";
/*  78 */       UtilitaireCR.createDirectory(dir);
/*  79 */       dir = dir + "all_classes.json";
/*  80 */       mapper.writerWithDefaultPrettyPrinter().writeValue(new File(dir), classesInfo);
/*     */     }
/*  82 */     catch (Exception e) {
/*  83 */       e.printStackTrace();
/*     */     } 
/*  85 */     return classes;
/*     */   }
/*     */ 
/*     */   
/*     */   public void mapAttributes(Map<String, Object> classInfo, Class<?> cls) throws Exception {
/*  90 */     List<String> attributes = new ArrayList<>();
/*     */     
/*  92 */     Class<?> currentClass = cls;
/*     */     
/*  94 */     while (currentClass != null && currentClass != Object.class) {
/*  95 */       for (Field field : currentClass.getDeclaredFields()) {
/*  96 */         if (!attributes.contains(field.getName())) {
/*  97 */           attributes.add(field.getName());
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 102 */       try { CodeSource parentSrc = currentClass.getSuperclass().getProtectionDomain().getCodeSource();
/* 103 */         if (parentSrc != null)
/*     */         
/* 105 */         { URL url = parentSrc.getLocation();
/* 106 */           if (url == null) {
/*     */             break;
/*     */           }
/* 109 */           String location = url.toString();
/*     */           
/* 111 */           String[] licationSplitted = location.split("/");
/*     */           
/* 113 */           String jarName = licationSplitted[licationSplitted.length - 1];
/*     */           
/* 115 */           if (!jarName.equals("teamTask-ejb.jar")) {
/*     */             break;
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 126 */           currentClass = currentClass.getSuperclass(); }  } catch (Exception e) { System.out.println("Erreur: " + e.getMessage()); }
/*     */     
/* 128 */     }  classInfo.put("attributes", attributes);
/*     */   }
/*     */   
/*     */   public String castJsonToString() throws Exception {
/* 132 */     String dir = ConstanteCR.BASE_DIR + "/" + "TeamTask.war" + "/Json/";
/* 133 */     dir = dir + "all_classes.json";
/* 134 */     String jsonPath = dir;
/* 135 */     String jsonContent = new String(Files.readAllBytes(Paths.get(jsonPath, new String[0])), StandardCharsets.UTF_8);
/* 136 */     JSONArray jsonArray = new JSONArray(jsonContent);
/* 137 */     List<String> classNames = new ArrayList<>();
/* 138 */     StringBuilder jsMap = new StringBuilder();
/* 139 */     jsMap.append("classesMap = {\n");
/*     */     
/* 141 */     for (int i = 0; i < jsonArray.length(); i++) {
/* 142 */       JSONObject obj = jsonArray.getJSONObject(i);
/* 143 */       String str = obj.getString("className");
/* 144 */       JSONArray attrs = obj.getJSONArray("attributes");
/* 145 */       classNames.add(str);
/*     */       
/* 147 */       jsMap.append("\"").append(str).append("\": [");
/* 148 */       for (int j = 0; j < attrs.length(); j++) {
/* 149 */         jsMap.append("\"").append(attrs.getString(j).replace("\"", "\\\"")).append("\"");
/* 150 */         if (j < attrs.length() - 1) jsMap.append(", "); 
/*     */       } 
/* 152 */       jsMap.append("]");
/* 153 */       if (i < jsonArray.length() - 1) jsMap.append(",\n"); 
/*     */     } 
/* 155 */     jsMap.append("\n};");
/*     */     
/* 157 */     String[] className = classNames.<String>toArray(new String[0]);
/* 158 */     setClassNames(className);
/*     */     
/* 160 */     return jsMap.toString();
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\reportin\\utilitaire\ExportJarClassesToJson.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */