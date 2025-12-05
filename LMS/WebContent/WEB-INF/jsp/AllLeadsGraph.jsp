   <%@ include file="HeaderWithLeftPanel.jsp" %>
   <script type="text/javascript" src="<%= context%>/js/graphjs/Chart.min.js"></script>
   <script src="<%= context%>/js/graphjs/Chart.js"></script>  
   <script src="<%= context%>/js/graphjs/graph.js"></script>  
   <link href="<%= context%>/css/tr-style.default.css" rel="stylesheet">
   <script>
    //---------------- This variable defines the table header for the page ------------------------------------------------------------
   var headers = ["Record ID","Source","Source Through","City","Transaction Date & Time","Name","Cell No.","Email","QUERY","Enquiry Type","Source Site","Lead Form"];
   var data    = ["RECORDID","source","sourceThrough","CITY","REQUESTDATETIME","FULL_NAME","CONTACT_NO","EMAIL_ID","QUERY","inquiryType","SOURCE_LANDINGPAGE","REFERER"];
   jQuery(document).ready(function()
   {
      $( "#LMS" ).removeClass( "active" );
      $( "#masters" ).removeClass( "active" );
      $( "#Quick_Leads" ).removeClass( "active" );
      $( "#Offline_Leads" ).removeClass( "active" );
      $( "#Transation_Report" ).addClass( "active" );
      showgraph();   	    		
  });
  
   
    </script>     
    <h4 class="pageHeader">Lead Report</h4>
    <div class="mainpanel">
    <form id="validateform" method="GET" action="./exportAllLeadsGraph.xls">
    <div id="pageheader1" class="pageheader-lr-ivr">
    <div class="media">
    <div class="media-body">
    <div class="col-1-6" id="radiodiv">Search View<div class="input-group">
    <input type="radio" id="table" name="dataorgraph" onclick="showHideReportFor(this,'LeadReport');" value="table" checked> Tabular
    
     <input type="radio" id="graph" name="dataorgraph" onclick="showHideReportFor(this,'LeadReport');" value="graph">  Graphical
    </div></div>
    <div class="col-1-6">Start Date <div class="input-group">
    <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" />
    <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
    </div></div>
    <div class="col-1-6">End Date<div class="input-group">
    <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"/>
    <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
    </div></div>      
      <div class="col-1-6" id="citydiv" style="display: none;">City<div class="input-group">
    <select class="form-control" name="city" id="city">
    <option value="">All</option>
    <option>---Centre List---</option>
	<option value="Ahmedabad">Ahmedabad</option>
    <option value="Ahmednagar">Ahmednagar</option>
    <option value="Akola">Akola</option>
    <option value="Amritsar">Amritsar</option>
    <option value="Aurangabad">Aurangabad</option>
    <option value="Bangalore">Bangalore</option>
    <option value="belgaum">Belgaum</option>
    <option value="Bhavnagar">Bhavnagar</option>
    <option value="Chandigarh">Chandigarh</option>
    <option value="Chennai">Chennai</option>
    <option value="Delhi">Delhi</option>
    <option value="dhule">Dhule</option>
    <option value="Faridabad">Faridabad</option>
    <option value="Gandhidham">Gandhidham</option>
    <option value="Gandhinagar">Gandhinagar</option>
    <option value="Ghaziabad">Ghaziabad</option>
    <option value="Goa">Goa</option>
    <option value="gurgaon">Gurgaon</option>
    <option value="Guwahati">Guwahati</option>
    <option value="Hyderabad">Hyderabad</option>
    <option value="Indore">Indore</option>
    <option value="Jalgaon">Jalgaon</option>
    <option value="Karad">Karad</option>
    <option value="latur">Latur</option>
    <option value="Mangalore">Mangalore</option>
    <option value="Mumbai">Mumbai</option>
    <option value="Nagpur">Nagpur</option>
    <option value="Nashik">Nashik</option>
    <option value="NOIDA">Noida</option>
    <option value="Pune">Pune</option>
    <option value="Rajkot">Rajkot</option>
    <option value="solapur">Solapur</option>
    <option value="Thiruvananthapuram">Thiruvananthapuram</option>
    <option value="Vadodara">Vadodara</option>
    <option value="Vapi">Vapi</option>
    <option>---City List---</option>    
    <c:forEach items="${CityList}" var="City">
	<option value="${City}">${City}</option>
	</c:forEach>
	</select><span class="input-group-addon"></span>
    </div></div>                
  <div class="col-1-6" id="graphFor" style="display: none;">Report For<div class="input-group">
    <select class="form-control" name="graphfor" id="graphfor">
	<option value="source" selected>Source</option>
	<option value="sourceThrough" >Source Through</option>
	<option value="CITY" >City</option>
	</select><span class="input-group-addon"></span>
    </div></div> 
       <div class="col-1-5" id="query">Query Type<div class="input-group" >
                    <select class="form-control" name="listEnquiryType" id="listEnquiryType">
		               <option value="all" selected>All</option>
		               <c:forEach items="${listEnquiryType}" var="listEnQry">
		                  <c:choose>
		                     <c:when test="${listEnQry == 'NORMAL'}">
		                        <option value="${listEnQry}" selected>${listEnQry}</option>
		                     </c:when> 
		                     <c:otherwise>
		                        <option value="${listEnQry}">${listEnQry}</option>
		                     </c:otherwise>
		                  </c:choose>    
		               </c:forEach>	              
		            </select><span class="input-group-addon"></span>
                   </div></div>
    
     <div class="col-1-10"><br><input type="button"  class="btn btn-primary" id="GetData1" value="Get Data" onclick="showDataOrGraph('LeadReport');"></div>
     &nbsp;<div class="col-1-7"><br><input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data"></div>   
    
   </div>
   </div>   
   <input type="hidden" name="status" value="processing"/>     
</div><!-- pageheader3 -->
       
     </form> 
      <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel" id="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->   
                <%@ include file="SendNotification.html" %>                          
           </div><!-- contentpanel -->
           <div id="graphcontentpanel" class="contentpanel" style="display:none;margin-top:100px;margin-left:240px">
          	
     <div id="barcanvascontainer"  style="width:45%;float:left;">
     <canvas id="barcanvas"></canvas>
	 </div>
	 <div id="piecanvascontainer" style="width:45%;float:left;margin-left:80px;">
	 <canvas id="piecanvas"></canvas>
	 </div> 
	 <div style="clear:both;"><ul class="doughnut-legend" id="pielegend"></ul></div>
	
           </div>	 
      <div id="graphcontentpanel" class="contentpanel" style="display:none;margin-top:100px;margin-left:240px">
          <!-- <div  style="padding-top:70px;padding-left:240px" >       -->	
     <div id="barcanvascontainer"  style="width:45%;float:left;">
     <canvas id="barcanvas"></canvas>
	 </div>
	 <div id="piecanvascontainer" style="width:45%;float:left;margin-left:80px;">
	 <canvas id="piecanvas"></canvas>
	 </div> 
	 <div style="clear:both;"><ul class="doughnut-legend" id="pielegend"></ul></div>
	 <!-- </div> -->
     </div>      
	 </div><!-- mainpanel -->
     <%@ include file="New_Form.jsp" %>
