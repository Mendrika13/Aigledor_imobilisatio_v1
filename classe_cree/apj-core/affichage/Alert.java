/*    */ package affichage;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Alert
/*    */ {
/*    */   private String html;
/*    */   
/*    */   public Alert(String message) {
/* 16 */     String header = " <script src=\"/cnaps-war/plugins/jQuery/jQuery-2.1.4.min.js\"></script>\n<script src=\"/cnaps-war/bootstrap/js/bootstrap.min.js\"></script>\n<link href=\"/cnaps-war/bootstrap/css/bootstrap.min.css\" rel=\"stylesheet\" /><script>\nfunction fermer(){\nhistory.back();\n};\n</script><div class=\"modal fade\" id=\"modalalert\">\n<div class=\"modal-dialog modal-sm\">\n<div class=\"modal-content\">\n<div class=\"modal-header\" style=\"color: red\">\n<h4 class=\"modal-title\"><span class=\"glyphicon glyphicon-alert\"></span> Attention :</h4>\n</div>\n<div class=\"modal-body\">\n<h4 id=\"erreurcontent\"></h4>\n</div>\n<div class=\"modal-footer\">\n<button class=\"btn btn-danger\" onclick=\"fermer()\">OK</button> \n</div>\n</div><!-- /.modal-content -->\n</div><!-- /.modal-dialog -->\n</div><!-- /.modal -->\n<script language=\"JavaScript\"> document.getElementById(\"erreurcontent\").innerHTML='" + message + "';$('#modalalert').modal('show');</script>";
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
/* 43 */     setHtml(header);
/*    */   }
/*    */   
/*    */   public Alert() {}
/*    */   
/*    */   public String getHtml() {
/* 49 */     return this.html;
/*    */   }
/*    */   public String getSuccesAlert(String message) {
/* 52 */     String header = " <script src=\"/cnaps-war/plugins/jQuery/jQuery-2.1.4.min.js\"></script>\n<script src=\"/cnaps-war/bootstrap/js/bootstrap.min.js\"></script>\n<link href=\"/cnaps-war/bootstrap/css/bootstrap.min.css\" rel=\"stylesheet\" /><script>\nfunction fermer(){\nhistory.back();\n};\n</script><div class=\"modal fade\" id=\"modalalert\">\n<div class=\"modal-dialog modal-sm\">\n<div class=\"modal-content\">\n<div class=\"modal-header\" style=\"color: red\">\n<h4 class=\"modal-title\"><span class=\"glyphicon glyphicon-succes\"></span> Merci :</h4>\n</div>\n<div class=\"modal-body\">\n<h4 id=\"erreurcontent\"></h4>\n</div>\n<div class=\"modal-footer\">\n<button class=\"btn btn-primary\" onclick=\"fermer()\">OK</button> \n</div>\n</div><!-- /.modal-content -->\n</div><!-- /.modal-dialog -->\n</div><!-- /.modal -->\n<script language=\"JavaScript\"> document.getElementById(\"erreurcontent\").innerHTML='" + message + "';$('#modalalert').modal('show');</script>";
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
/* 79 */     return header;
/*    */   }
/*    */   public void setHtml(String ht) {
/* 82 */     this.html = ht;
/*    */   }
/*    */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Alert.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */