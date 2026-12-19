/*    */ package bean;
/*    */ 
/*    */ import org.postgis.PGgeometry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ClassGeom
/*    */   extends ClassEtat
/*    */ {
/*    */   private PGgeometry geom;
/*    */   
/*    */   public PGgeometry getGeom() {
/* 44 */     return this.geom;
/*    */   }
/*    */   
/*    */   public void setGeom(PGgeometry geom) {
/* 48 */     this.geom = geom;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\bean\ClassGeom.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */