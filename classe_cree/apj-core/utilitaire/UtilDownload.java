/*    */ package utilitaire;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.Paths;
/*    */ import java.util.zip.ZipEntry;
/*    */ import java.util.zip.ZipOutputStream;
/*    */ 
/*    */ public class UtilDownload
/*    */ {
/*    */   public static String[] getFolderNameFromFoldersPath(String[] foldersList) {
/* 15 */     String[] foldersName = new String[foldersList.length];
/* 16 */     for (int i = 0; i < foldersList.length; i++) {
/* 17 */       Path path = Paths.get(foldersList[i], new String[0]);
/* 18 */       String pathRelativized = path.toString().replace("\\", "/");
/* 19 */       String[] splitBySeparator = pathRelativized.split("/");
/* 20 */       foldersName[i] = splitBySeparator[splitBySeparator.length - 1];
/*    */     } 
/* 22 */     return foldersName;
/*    */   }
/*    */   public static File zipDirectories(String[] foldersList) throws IOException {
/* 25 */     String[] foldersName = getFolderNameFromFoldersPath(foldersList);
/* 26 */     return zipDirectories(foldersList, foldersName);
/*    */   }
/*    */   public static File zipDirectories(String[] foldersList, String[] foldersName) throws IOException {
/* 29 */     File tempZipFile = File.createTempFile("tempZip", ".zip");
/* 30 */     try(FileOutputStream fos = new FileOutputStream(tempZipFile); 
/* 31 */         ZipOutputStream zos = new ZipOutputStream(fos)) {
/* 32 */       for (int i = 0; i < foldersList.length; i++) {
/* 33 */         String folderPath = foldersList[i];
/* 34 */         String folderName = foldersName[i];
/* 35 */         Path sourceDir = Paths.get(folderPath, new String[0]);
/* 36 */         addFolderToZip(sourceDir, sourceDir, zos, folderName);
/*    */       } 
/* 38 */       zos.finish();
/*    */     } 
/* 40 */     return tempZipFile;
/*    */   }
/*    */   
/*    */   public static void addFolderToZip(Path rootDir, Path sourceDir, ZipOutputStream zos, String folderName) throws IOException {
/* 44 */     if (sourceDir.toFile().exists())
/* 45 */       Files.walk(sourceDir, new java.nio.file.FileVisitOption[0])
/* 46 */         .filter(path -> !Files.isDirectory(path, new java.nio.file.LinkOption[0]))
/* 47 */         .forEach(path -> {
/*    */             try {
/*    */               Path relativePath = rootDir.relativize(path);
/*    */               ZipEntry zipEntry = new ZipEntry(folderName + "/" + relativePath.toString().replace("\\", "/"));
/*    */               zos.putNextEntry(zipEntry);
/*    */               Files.copy(path, zos);
/*    */               zos.closeEntry();
/* 54 */             } catch (IOException e) {
/*    */               e.printStackTrace();
/*    */             } 
/*    */           }); 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar\\utilitaire\UtilDownload.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */