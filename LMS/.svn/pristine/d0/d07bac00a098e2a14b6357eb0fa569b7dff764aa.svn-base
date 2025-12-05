<%@ include file="HeaderWithLeftPanel.jsp" %>

<script src="<%= context%>/js/charts/dashcustom-charts.js"></script>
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
<style>
.pageheaderforsearch
{
   height: 174px;
}
</style>

<link href="<%= context%>/css/charts/morris.css" rel="stylesheet" />
  
<script>
	//--------- ------ This variable defines the table header for the page ------------------------------------------------------------
	
	var headers = ["Source Through", "Group By","Blank", "Invalid", "Valid", "Total","Blank(%)","Invalid(%)","Valid(%)","Sale Count","Sale Count(%)"];
	var data    = ["sourth", "groupBy","blank", "invalid", "valid","total","Blank_Percent","Invalid_Percent","Valid_Percent","conversion","SaleDone_Percent"];               
	               
	$( "#LMS" ).removeClass( "active" );
	$( "#masters" ).removeClass( "active" );
	$( "#Quick_Leads" ).removeClass( "active" );
	$( "#Offline_Leads" ).removeClass( "active" );
	$( "#Transation_Report" ).addClass( "active" );
</script>
<h4 class="pageHeader">LMS Dashboard</h4>
<div class="mainpanel">
	<form id="validateform" method="GET" action="exportDashboardReport.xls">
		<div class="pageheaderforsearch" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						Search View
						<div class="input-group">
		                  	<input type="radio" id="table" name="dataorgraph" onclick="showHideButtons(this,'getDashboardReport');" value="table" checked> Tabular &nbsp;   
		                	<input type="radio" id="graph" name="dataorgraph" onclick="showHideButtons(this,'getDashboardReport');" value="graph"> Graphical
		                </div>
					</div>
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" /> 
							<span class="input-group-addon datepicker1">
								<a href="#" onclick="$('#datepicker').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-3-12">
						<br> 
						<input type="button" class="btn btn-primary" id="GetData1" onclick="showDataOrGraph('getDashboardReport');" value="Get Data" /> &nbsp;
					</div>
				</div>
				<div class="media-body">
                    <div class="col-4-12" style="width:32%">
						Source Through
						<div class="input-group">
							<select class="form-control" name="sourcethr" id="sourcethr" >  <!-- multiple -->
							   <option value="all" selected>All</option>
								<c:forEach items="${listSourth}" var="sourcethr">
									<option value="${sourcethr}">${sourcethr}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width:22%">
						Source Site
						<div class="input-group">
							<select class="form-control" name="sourcesite" id="sourcesite">
							   <option value="all" selected>All</option>
							   <option value="IHPJoining" >Direct_IHP_Joining </option>
							   <option value="IHP_AE_Joining">IHP_AE_Joining</option>
							   <option value="MVT">MVT</option>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width:22%">
						Group By
						<div class="input-group">
							<select class="form-control" name="groupBy" id="groupBy">
							    <option value="" selected>NONE</option>
								<option value="UTM_SOURCE">UTM_SOURCE</option>
								<option value="UTM_MEDIUM">UTM_MEDIUM</option>
								<option value="UTM_CAMPAIGN">UTM_CAMPAIGN</option>
								<option value="UTM_TERM">UTM_TERM</option>
								<option value="UTM_GROUP">UTM_GROUP</option>
								<option value="UTM_DEVICE">UTM_DEVICE</option>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width:22%">
						 Date Selection
						<div class="input-group">
							<select class="form-control" name="assignOrRequestedDate" id="assignOrRequestedDate">
							    <option value="ASSIGN_DATE" selected>Assign Date</option>
								
								<option value="LEAD_DATE">Lead Date</option>
							</select>
							<span class="input-group-addon"></span>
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
            <h4 class="panel-title">LMS Dashboard</h4>
        </div><!-- panel-heading -->
		<div class="panel-body">       
		    <div class="row">
	            <h5 class="lg-title mb10">campaignwise</h5>           
	            <div id="bar-chart" class="height300"></div>		        
		    </div>
	    </div><!-- panel-body -->
	</div><!-- panel -->
		
</div>
<!-- mainpanel -->
<%@ include file="New_Form.jsp" %>