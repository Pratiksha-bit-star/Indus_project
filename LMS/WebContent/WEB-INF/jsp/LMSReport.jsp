<%@ include file="HeaderWithLeftPanel.jsp" %>
<link href="<%= context%>/css/tr-style.default.css" rel="stylesheet" />
<script src="<%= context%>/js/charts/custom-charts.js"></script>
<script src="<%= context%>/js/charts/jquery.cookies.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.min.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.resize.min.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.symbol.min.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.crosshair.min.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.categories.min.js"></script>
<script src="<%= context%>/js/charts/flot/jquery.flot.pie.min.js"></script>
<script src="<%= context%>/js/charts/morris.min.js"></script>
<script src="<%= context%>/js/charts/raphael-2.1.0.min.js"></script>
<script src="<%= context%>/js/charts/jquery.sparkline.min.js"></script>
<script src="<%= context%>/js/LmsReport.js"></script>
<link href="<%= context%>/css/charts/morris.css" rel="stylesheet" />

<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	  
	var headers = ["LMS Record ID","Record ID","Name","Age","Gender","Cell No.","Email","Query","Source","Source Through","City",
                      "Created By","Updated By","Sources Site","Page Type","Lead From","UTM Source","UTM Medium",
                      "UTM Campaign","UTM Term","UTM Group","UTM Device","OTP Verified","Lead Creation Date","Lead Assigned Date","Lead FollowUp Date","Duration for First FollowUp","Sub Status","Status","Lead Status",
                      "Valid/Invalid","Closure Reason","Package Pitched", "Lead Priority" ,"Covid-19 Status","Pincode","Slot","Booking Date","Address"];
      
    var data = ["lmsRecordId","recordId","fullName","age","gender","contactNo","emailId","query","source","sourceThrough","city",
                     "createdBy","updatedBy","sourceSite","page_type","referer","utm_source","utm_medium",
                     "utm_campaign","utm_term","utm_group","utm_device","otpv","leadDate","assignDate","followupDate","followCreDate","substatus","Status","leadStatus",
                     "ValidInvalid","ValidInvalidReason","Pkg_pitched","leadpriority","covid_19_result","PINCODE","SLOT","BOOKING_DATE","ADDRESS"];	
	
	$( "#LMS" ).removeClass( "active" );
	$( "#masters" ).removeClass( "active" );
	$( "#Quick_Leads" ).removeClass( "active" );
	$( "#Offline_Leads" ).removeClass( "active" );
	$( "#Transation_Report" ).addClass( "active" );
</script>
<h4 class="pageHeader">LMS Report</h4>
<div class="mainpanel">
	<form id="validateform" method="GET" action="exportLMSReport.xls">
		<div class="pageheader-lr-ivr" id="pageheader1" style = "height:180px;">
			<div class="media">
				<div class="media-body" >
					<div class="col-2-12" style="display:none">
						Search View
						<div class="input-group">
		                  	<input type="radio" id="table" name="dataorgraph" onclick="showHideButtons(this,'getLMSReport');" value="table" checked> Tabular &nbsp;   
		                	<input type="radio" id="graph" name="dataorgraph" onclick="showHideButtons(this,'getLMSReport');" value="graph"> Graphical
		                </div>
					</div>
					<div class="col-2-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" /> 
							<span class="input-group-addon datepicker1">
								<a href="#" onclick="$('#datepicker').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-2-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"  readonly="readonly"/> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>					
					<div class="col-2-12 " div id = "barValue" style="display:none">Bar Status<div class="input-group">
                              <select class="form-control" name="checkBarvalue" id="checkBarvalue">   
                              <option value="10" selected>----Select------</option>
                              <option value="10">10</option> 	      
                              <option value="15">15</option>
                              <option value="20">20</option>
                              </select><span class="input-group-addon"></span>
                     </div></div>				
					 <div class="col-1-12">
					     <br><input type="button" class="btn btn-primary" id="GetData1" onclick="showDataOrGraph('getLMSReport');" value="Get Data" />&nbsp;
						  </div>
					  <div class="col-2-12" id="exportdata" style="margin-left: 20px">
						<br>
						<input type="submit" class="btn btn-primary" id="" value="Export Data" />
					</div>
				</div>
			</div>
			<div class="media">
				 <div class="media-body">
				  <div class="col-3-12">
						Source Through
						<div class="input-group">
							<select class="form-control" name="sourcethro" id="sourcethro" > <!-- multiple -->
							   <option value="all" selected >All</option>
								<c:forEach items="${listSourth}" var="sourcethr">
									<option value="${sourcethr}">${sourcethr}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
                  <!-- <div class="col-4-12" id="sourcethrough" style="width:20%; display:none;">
					Search Source Through:
					 <div class="input-group">
					  <input type ="search" class="form-control" name="sourcethr" id="sourcethr">
					 </div>
			      </div>  -->
                  <div class="col-3-12 " id="validity" style="width: 20%; display:none;">
                       Search Validity: 
                        <div class="input-group" >
                         <input type="search" class="form-control" name="validInvalid" id="validInvalid" >
                        </div>
                      </div>                
                    <div class="col-3-12 " id="reasons" style="width: 20%; display:none;">
                      Search Reasons:
                        <div class="input-group">
                         <input type="search" class="form-control" name="reasonslist" id="reasonslist"> 
                       </div>
                     </div> 
                   </div>
               </div>
		</div>
		
		<!-- pageheader3 -->
	</form>
	<img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif" />
	<div class="contentpanel" id="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>		
		<br />
	</div>
	<!-- contentpanel -->
	
	<div class="panel panel-default" id="panel" style="visibility: hidden;">
		<div class="panel-heading">
            <h4 class="panel-title">LMS Report Analysis</h4>
        </div><!-- panel-heading -->
		<div class="panel-body">       
		    <div class="row">
	            <h5 class="lg-title mb10">citywise</h5>           
	            <div id="barchart" class="flotGraph"></div>		        
		    </div>
	    </div><!-- panel-body -->
	    <div class="panel-body">       
		    <div class="row">
		        <div class="col-md-6">
		            <h5 class="lg-title mb10">Sourcewise</h5>
		            <div id="donut-chart2" class="height300"></div>	            		            
		        </div>
		    </div>
	    </div><!-- panel-body -->
	</div><!-- panel -->
		
</div>
<!-- mainpanel -->
