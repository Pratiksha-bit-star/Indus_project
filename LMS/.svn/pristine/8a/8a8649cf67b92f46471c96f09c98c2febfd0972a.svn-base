<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%=context%>/js/graphjs/Chart.js"></script>
<script src="<%=context%>/js/graphjs/graph.js"></script>
<script src="<%=context%>/js/hims/himsreport.js"></script>
<%
	String userName = (String) request.getSession().getAttribute(
			"userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName",
				request.getUserPrincipal().getName());
	}
%>
<script>
	$(document).ready(function() {
		$('#hims_type')[0].selectedIndex = 0;
		$('#year')[0].selectedIndex = 0;
		$("#report_types").change(function() {
			var getReport_Type = $("#report_types").val();
			if (getReport_Type =='City Wise Monthly Report') {
				$("#city").show();
				$("#age_ranges").hide();
				$("#hims_types").hide();
				$("#start_date").hide();
				$("#end_date").hide();
				$("#years").show();
				
			} else if (getReport_Type == 'Age Wise Report') {
				$("#years").hide();
				$("#start_date").show();
				$("#end_date").show();
				$("#age_ranges").show();
				$("#hims_types").show();
				$("#city").show();
				$("#radiodiv").show();
			} else {
				$("#years").hide();
				
			}

		});

	});
</script>
<h4 class="pageHeader">HIMS Dashboard</h4>
<div class="mainpanel">
	<form id="himsDashbordform" method="POST" action="">
		<div class="pageheader" id="pageheader1" style="height: 370px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12" id="radiodiv" style="width: 15%">
						Search View
						<div class="input-group">
							<input type="radio" id="table" name="dataorgraph"
								onclick="showHideReportFor(this,'HimsDashboard');" value="table"
								checked> Tabular <input type="radio" id="graph"
								name="dataorgraph"
								onclick="showHideReportFor(this,'HimsDashboard');" value="graph">
							Graphical
						</div>
					</div>

					<div class="col-3-12 " style="width: 23%" id="start_date">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="HIMS_Start_Date" name="startdate" readonly="readonly" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#HIMS_Start_Date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 23%" id="end_date">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="HIMS_END_Date" name="enddate" readonly="readonly" /> <span
								class="input-group-addon"><a href="#"
								onclick="$('#HIMS_END_Date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 20%">
						Report
						<div class="input-group">
							<select class="form-control" name='report_types'
								id='report_types'>
								<option value="Age Wise Report">Age Wise Report</option>
								<option value="City Wise Monthly Report">City Wise Monthly Report</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12" style="width: 12%">
						<br>
						<sec:authorize url="/hims/GetData">&nbsp;
			                 	<input type="button" class="btn btn-primary"
								id="GetData1" onclick="showDataOrGraph('HimsDashboard');"
								value="Get Data">
						</sec:authorize>
					</div>
				</div>
				<br></br>
				<div class="media-body">
					<div class="col-4-12 " style="width: 20%" id="hims_types">
						Type
						<div class="input-group">
							<select class="form-control" name="hims_type" id="hims_type"
								multiple>

								<c:forEach items="${dashboardType}" var="dashboardType">
									<option value="${dashboardType}">${dashboardType}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>

					</div>
					<div class="col-4-12 " style="width: 20%" id="age_ranges">
						Age_Range
						<div class="input-group">
							<select class="form-control" name="age_range" id="age_range"
								multiple>
								<option value="all" selected>All</option>
								<c:forEach items="${dashboardage_range}"
									var="dashboardage_range">
									<option value="${dashboardage_range}">${dashboardage_range}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-4-12 " style="width: 20%">
						City
						<div class="input-group">
							<select class="form-control" name="city" id="city" multiple>
								<option value="all" selected>All</option>
								<c:forEach items="${dashboardcity}" var="dashboardcity">
									<option value="${dashboardcity}">${dashboardcity}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-4-12 " style="width: 20%; display: none;"
						id="graphtype" name="graphtype">
						Graph Type
						<div class="input-group">
							<select class="form-control" name="graph_type" id="graph_type"
								multiple>
								<option value="all" selected>All</option>
								<option value="Bar Graph">Bar Graph</option>
								<option value="Doughnut Graph">Doughnut Graph</option>
								<option value="Show Count">Show Count</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>

					<div class="col-4-12 " style="width: 20%; display: none;"
						id="years">
						Year
						<div class="input-group">
							<select class="form-control" name="year" id="year" multiple>
								<c:forEach items="${getHImsYearData}" var="getHImsYearData">
									<option value="${getHImsYearData}">${getHImsYearData}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- pageheader3 -->
	</form>
	<div class="col-3-12"
		style="width: 16%; margin-top: -33%; margin-left: 86%">
		<a target="_blank"
			href="<%=context%>/excel/Upcoming-Dashboad-HIMS.pdf"
			style="font-weight: bold; font-size: 14px;">Upcoming Dashboard</a>
	</div>
	<img id="loadingImage"
		style="position: fixed; top: 40%; left: 55%; display: none;"
		src="<%=context%>/images/loading2.gif">
	<div class="contentpanel" id="contentpanel" style="top: 74%; left: -1%">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
	<div id="graphcontentpanel" class="contentpanel"
		style="display: none; margin-top: 100px; margin-left: 240px">
		<div id="barcanvascontainer" style="width: 45%; float: left;">
			<canvas id="barcanvas"></canvas>
		</div>
		<div id="piecanvascontainer"
			style="width: 45%; float: left; margin-left: 80px;">
			<canvas id="piecanvas"></canvas>
		</div>
		<div style="width: 45%; float: left; padding-top: 10%">
			<ul class="doughnut-legend" id="pielegend"></ul>
		</div>
		<div id="perlegend" class="doughnut-legend"
			style="width: 33%; float: right; margin-left: 80px; color: green; font-size: 12px; display: block;">
			*All values are in percentage</div>
	</div>
</div>





