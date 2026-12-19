/*     */ package affichage;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Charts
/*     */ {
/*     */   private boolean scaleShowGridLines = false;
/*  14 */   private int scaleGridLineWidth = 1;
/*  15 */   private String scaleGridLineColor = "rgba(0,0,0,.05)";
/*     */   private boolean scaleShowHorizontalLines = true;
/*     */   private boolean scaleShowVerticalLines = true;
/*  18 */   private int barValueSpacing = 5;
/*  19 */   private int barDatasetSpacing = 1;
/*     */   private boolean responsive = true;
/*     */   private boolean pointDot = false;
/*  22 */   private int pointDotRadius = 4;
/*     */   
/*  24 */   private String type = "barchart";
/*     */   
/*     */   private String lienOnClick;
/*     */   private String nomVariable;
/*     */   private String libelleOnClick;
/*     */   
/*     */   public String getChartOption() {
/*  31 */     String option = null;
/*  32 */     if (this.type.equalsIgnoreCase("barchart")) {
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
/*  59 */       option = "var barChartOptions                  = {\n      //Boolean - Whether the scale should start at zero, or an order of magnitude down from the lowest value\n      scaleBeginAtZero        : true,\n      //Boolean - Whether grid lines are shown across the chart\n      scaleShowGridLines      : " + this.scaleShowGridLines + ",\n      //String - Colour of the grid lines\n      scaleGridLineColor      : '" + this.scaleGridLineColor + "',\n      //Number - Width of the grid lines\n      scaleGridLineWidth      : " + this.scaleGridLineWidth + ",\n      //Boolean - Whether to show horizontal lines (except X axis)\n      scaleShowHorizontalLines: " + this.scaleShowHorizontalLines + ",\n      //Boolean - Whether to show vertical lines (except Y axis)\n      scaleShowVerticalLines  : " + this.scaleGridLineWidth + ",\n      //Boolean - If there is a stroke on each bar\n      barShowStroke           : true,\n      //Number - Pixel width of the bar stroke\n      barStrokeWidth          : 2,\n      //Number - Spacing between each of the X value sets\n      barValueSpacing         : " + this.barValueSpacing + ",\n      //Number - Spacing between data sets within X values\n      barDatasetSpacing       : " + this.barDatasetSpacing + ",\n      //String - A legend template\n      //Boolean - whether to make the chart responsive\n      responsive              : " + this.responsive + ",\n" + onClickOptions() + "      maintainAspectRatio     : true\n    }\n\n    barChartOptions.datasetFill = false;\nlet chart = new Chart(chartCanvas,{type:'bar',\ndata:data,options:barChartOptions})";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*  68 */     else if (this.type.equalsIgnoreCase("areachart")) {
/*  69 */       option = "    var areaChartOptions = {\n      //Boolean - If we should show the scale at all\n      showScale               : true,\n      //Boolean - Whether grid lines are shown across the chart\n      scaleShowGridLines      :  " + this.scaleShowGridLines + ",\n      //String - Colour of the grid lines\n      scaleGridLineColor      : ' " + this.scaleGridLineColor + "',\n      //Number - Width of the grid lines\n      scaleGridLineWidth      :  " + this.scaleGridLineWidth + ",\n      //Boolean - Whether to show horizontal lines (except X axis)\n      scaleShowHorizontalLines:  " + this.scaleShowHorizontalLines + ",\n      //Boolean - Whether to show vertical lines (except Y axis)\n      scaleShowVerticalLines  :  " + this.scaleShowVerticalLines + ",\n      //Boolean - Whether the line is curved between points\n      bezierCurve             : true,\n      //Number - Tension of the bezier curve between points\n      bezierCurveTension      : 0.3,\n      //Boolean - Whether to show a dot for each point\n      pointDot                : " + this.pointDot + ",\n      //Number - Radius of each point dot in pixels\n      pointDotRadius          : " + this.pointDotRadius + ",\n      //Number - Pixel width of point dot stroke\n      pointDotStrokeWidth     : 1,\n      //Number - amount extra to add to the radius to cater for hit detection outside the drawn point\n      pointHitDetectionRadius : 20,\n      //Boolean - Whether to show a stroke for datasets\n      datasetStroke           : true,\n      //Number - Pixel width of dataset stroke\n      datasetStrokeWidth      : 2,\n      //Boolean - Whether to fill the dataset with a color\n      datasetFill             : true,\n      //String - A legend template\n      //Boolean - whether to maintain the starting aspect ratio or not when responsive, if set to false, will take up entire container\n      maintainAspectRatio     : true,\n}";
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 107 */     else if (this.type.equalsIgnoreCase("donutchart")) {
/* 108 */       option = " var pieOptions     = {\n      //Boolean - Whether we should show a stroke on each segment\n      segmentShowStroke    : true,\n      //String - The colour of each segment stroke\n      segmentStrokeColor   : '#fff',\n      //Number - The width of each segment stroke\n      segmentStrokeWidth   : 2,\n      //Number - The percentage of the chart that we cut out of the middle\n      percentageInnerCutout: 50, // This is 0 for Pie charts\n      //Number - Amount of animation steps\n      animationSteps       : 100,\n      //String - Animation easing effect\n      animationEasing      : 'easeOutBounce',\n      //Boolean - Whether we animate the rotation of the Doughnut\n      animateRotate        : true,\n      //Boolean - Whether we animate scaling the Doughnut from the centre\n      animateScale         : false,\n      //Boolean - whether to make the chart responsive to window resizing\n      responsive           : " + this.responsive + ",\n      // Boolean - whether to maintain the starting aspect ratio or not when responsive, if set to false, will take up entire container\n      maintainAspectRatio  : true,\n      //String - A legend template\n    }\n    //Create pie or douhnut chart\n    // You can switch between pie and douhnut using the method below.\n    chart.Doughnut(data, pieOptions)";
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
/*     */     }
/* 137 */     else if (this.type.equalsIgnoreCase("linechart")) {
/* 138 */       option = "    var areaChartOptions = {\n      //Boolean - If we should show the scale at all\n      showScale               : true,\n      //Boolean - Whether grid lines are shown across the chart\n      scaleShowGridLines      : " + this.scaleShowGridLines + ",\n      //String - Colour of the grid lines\n      scaleGridLineColor      : '" + this.scaleGridLineColor + "',\n      //Number - Width of the grid lines\n      scaleGridLineWidth      : " + this.scaleGridLineWidth + ",\n      //Boolean - Whether to show horizontal lines (except X axis)\n      scaleShowHorizontalLines: " + this.scaleShowHorizontalLines + ",\n      //Boolean - Whether to show vertical lines (except Y axis)\n      scaleShowVerticalLines  : " + this.scaleShowVerticalLines + ",\n      //Boolean - Whether the line is curved between points\n      bezierCurve             : true,\n      //Number - Tension of the bezier curve between points\n      bezierCurveTension      : 0.3,\n      //Boolean - Whether to show a dot for each point\n      pointDot                : " + this.pointDot + ",\n      //Number - Radius of each point dot in pixels\n      pointDotRadius          : " + this.pointDotRadius + ",\n      //Number - Pixel width of point dot stroke\n      pointDotStrokeWidth     : 1,\n      //Number - amount extra to add to the radius to cater for hit detection outside the drawn point\n      pointHitDetectionRadius : 20,\n      //Boolean - Whether to show a stroke for datasets\n      datasetStroke           : true,\n      //Number - Pixel width of dataset stroke\n      datasetStrokeWidth      : 2,\n      //Boolean - Whether to fill the dataset with a color\n      datasetFill             : false,\n      //String - A legend template\n      //Boolean - whether to maintain the starting aspect ratio or not when responsive, if set to false, will take up entire container\n      maintainAspectRatio     : true,\n      //Boolean - whether to make the chart responsive to window resizing\n      responsive              : " + this.responsive + "\n    }\n\n    //Create the line chart\n    chart.Line(data, areaChartOptions)";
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
/*     */     }
/* 181 */     else if (this.type.equalsIgnoreCase("piechart")) {
/* 182 */       option = " var pieOptions     = {\n      //Boolean - Whether we should show a stroke on each segment\n      segmentShowStroke    : true,\n      //String - The colour of each segment stroke\n      segmentStrokeColor   : '#fff',\n      //Number - The width of each segment stroke\n      segmentStrokeWidth   : 2,\n      //Number - The percentage of the chart that we cut out of the middle\n      percentageInnerCutout: 0, // This is 0 for Pie charts\n      //Number - Amount of animation steps\n      animationSteps       : 100,\n      //String - Animation easing effect\n      animationEasing      : 'easeOutBounce',\n      //Boolean - Whether we animate the rotation of the Doughnut\n      animateRotate        : true,\n      //Boolean - Whether we animate scaling the Doughnut from the centre\n      animateScale         : false,\n      //Boolean - whether to make the chart responsive to window resizing\n      responsive           : " + this.responsive + ",\n      // Boolean - whether to maintain the starting aspect ratio or not when responsive, if set to false, will take up entire container\n      maintainAspectRatio  : true,\n      //String - A legend template\n    }\n    //Create pie or douhnut chart\n    // You can switch between pie and douhnut using the method below.\n    pieOptions.datasetFill = false;\nlet chart = new Chart(chartCanvas,{type:'pie',\ndata:data,options:pieOptions})";
/*     */     } 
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
/* 213 */     return option;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getChartOption(String chart) throws Exception {
/* 218 */     Charts charts = new Charts(chart);
/* 219 */     String option = charts.getChartOption();
/* 220 */     return option;
/*     */   }
/*     */   
/*     */   public static boolean isCercle(String chart) {
/* 224 */     boolean verifier = false;
/* 225 */     if (chart.equalsIgnoreCase("donutchart") || chart.equalsIgnoreCase("piechart")) {
/* 226 */       verifier = true;
/*     */     }
/* 228 */     return verifier;
/*     */   }
/*     */   public static boolean verifierChart(String chart) {
/* 231 */     boolean verifier = false;
/* 232 */     if (chart.equalsIgnoreCase("barchart") || chart.equalsIgnoreCase("areachart") || chart.equalsIgnoreCase("donutchart") || chart.equalsIgnoreCase("linechart") || chart.equalsIgnoreCase("piechart")) {
/* 233 */       verifier = true;
/*     */     }
/* 235 */     return verifier;
/*     */   }
/*     */   
/*     */   public Charts(String type) throws Exception {
/* 239 */     setType(type);
/*     */   }
/*     */ 
/*     */   
/*     */   public Charts() {}
/*     */ 
/*     */   
/*     */   public boolean isScaleShowGridLines() {
/* 247 */     return this.scaleShowGridLines;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleShowGridLines(boolean scaleShowGridLines) {
/* 255 */     this.scaleShowGridLines = scaleShowGridLines;
/*     */   }
/*     */   
/*     */   public int getScaleGridLineWidth() {
/* 259 */     return this.scaleGridLineWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleGridLineWidth(int scaleGridLineWidth) {
/* 267 */     this.scaleGridLineWidth = scaleGridLineWidth;
/*     */   }
/*     */   
/*     */   public String getScaleGridLineColor() {
/* 271 */     return this.scaleGridLineColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleGridLineColor(String scaleGridLineColor) {
/* 279 */     this.scaleGridLineColor = scaleGridLineColor;
/*     */   }
/*     */   
/*     */   public boolean isScaleShowHorizontalLines() {
/* 283 */     return this.scaleShowHorizontalLines;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleShowHorizontalLines(boolean scaleShowHorizontalLines) {
/* 290 */     this.scaleShowHorizontalLines = scaleShowHorizontalLines;
/*     */   }
/*     */   
/*     */   public boolean isScaleShowVerticalLines() {
/* 294 */     return this.scaleShowVerticalLines;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleShowVerticalLines(boolean scaleShowVerticalLines) {
/* 302 */     this.scaleShowVerticalLines = scaleShowVerticalLines;
/*     */   }
/*     */   
/*     */   public int getBarValueSpacing() {
/* 306 */     return this.barValueSpacing;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBarValueSpacing(int barValueSpacing) {
/* 314 */     this.barValueSpacing = barValueSpacing;
/*     */   }
/*     */   
/*     */   public int getBarDatasetSpacing() {
/* 318 */     return this.barDatasetSpacing;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBarDatasetSpacing(int barDatasetSpacing) {
/* 326 */     this.barDatasetSpacing = barDatasetSpacing;
/*     */   }
/*     */   
/*     */   public boolean isResponsive() {
/* 330 */     return this.responsive;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setResponsive(boolean responsive) {
/* 338 */     this.responsive = responsive;
/*     */   }
/*     */   
/*     */   public boolean isPointDot() {
/* 342 */     return this.pointDot;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPointDot(boolean pointDot) {
/* 351 */     this.pointDot = pointDot;
/*     */   }
/*     */   
/*     */   public int getPointDotRadius() {
/* 355 */     return this.pointDotRadius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPointDotRadius(int pointDotRadius) {
/* 364 */     this.pointDotRadius = pointDotRadius;
/*     */   }
/*     */   
/*     */   public String getType() {
/* 368 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setType(String type) throws Exception {
/* 378 */     if (!verifierChart(type)) {
/* 379 */       throw new Exception("Chart invalide");
/*     */     }
/* 381 */     this.type = type;
/*     */   }
/*     */   
/*     */   public String getLienOnClick() {
/* 385 */     return this.lienOnClick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLienOnClick(String lienOnClick) {
/* 390 */     this.lienOnClick = lienOnClick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNomVariable() {
/* 395 */     return this.nomVariable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNomVariable(String nomVariable) {
/* 400 */     this.nomVariable = nomVariable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLibelleOnClick() {
/* 405 */     return this.libelleOnClick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLibelleOnClick(String libelleOnClick) {
/* 410 */     this.libelleOnClick = libelleOnClick;
/*     */   }
/*     */   
/*     */   public String onClickOptions() {
/* 414 */     if (this.lienOnClick != null) {
/* 415 */       String option = "onClick: function(e) {\nvar bar = this.getElementAtEvent(e)[0];\nvar index = bar._index;\nwindow.location.href =`" + this.lienOnClick + "&" + this.libelleOnClick + "=${" + this.nomVariable + "[index]}`;},";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 421 */       return option;
/*     */     } 
/* 423 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\Charts.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */