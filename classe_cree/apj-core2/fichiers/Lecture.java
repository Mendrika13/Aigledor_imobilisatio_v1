/*    */ package fichiers;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.File;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.FileNotFoundException;
/*    */ import java.io.InputStreamReader;
/*    */ import java.io.PrintWriter;
/*    */ import java.io.UnsupportedEncodingException;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class Lecture {
/* 12 */   private static FileInputStream inputStream = null;
/* 13 */   private static InputStreamReader lecteur = null;
/* 14 */   private static BufferedReader buffer = null;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ArrayList<String> lireFichier(String cheminFichier) throws Exception {
/* 24 */     ArrayList<String> liste = null;
/* 25 */     String ligne = null;
/*    */     try {
/* 27 */       if (cheminFichier == null || cheminFichier.compareTo("") == 0) {
/* 28 */         throw new Exception("Chemin invalide");
/*    */       }
/* 30 */       liste = new ArrayList<>();
/* 31 */       inputStream = new FileInputStream(cheminFichier);
/* 32 */       lecteur = new InputStreamReader(inputStream, "ISO-8859-1");
/* 33 */       buffer = new BufferedReader(lecteur, 8192);
/*    */       
/* 35 */       while ((ligne = buffer.readLine()) != null) {
/* 36 */         liste.add(ligne);
/*    */       }
/* 38 */       return liste;
/* 39 */     } catch (Exception e) {
/* 40 */       throw e;
/*    */     } finally {
/* 42 */       if (buffer != null) buffer.close(); 
/* 43 */       if (lecteur != null) lecteur.close(); 
/* 44 */       if (inputStream != null) inputStream.close(); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void writetofile(String path, String element) {
/* 49 */     PrintWriter writer = null;
/*    */     try {
/* 51 */       writer = new PrintWriter(new File(path), "UTF-8");
/* 52 */       writer.write(element);
/*    */     }
/* 54 */     catch (FileNotFoundException e) {
/* 55 */       System.out.println(e.getMessage());
/* 56 */     } catch (UnsupportedEncodingException e) {
/*    */       
/* 58 */       e.printStackTrace();
/*    */     } finally {
/*    */       
/* 61 */       writer.close();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\fichiers\Lecture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */