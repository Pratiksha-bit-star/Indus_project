<%@ include file="../HeaderWithLeftPanel.jsp"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script src="<%=context%>/js/b2bgenetics/b2bgenetics.js"></script>

<%
	if (request.getParameter("status") != null && request.getParameter("status").equals("processing")) {
%>

<link href="<%=context%>/css/qpro-style.default.css" rel="stylesheet">
<%
	} else {
%>
<link href="<%=context%>/css/qpen-style.default.css" rel="stylesheet">

<%
	}
%>

<script>
	window.onbeforeunload = function() {
		var id = document.getElementById('id').value;
		checkIfNotOpen(id, 'remove');
	};
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "Record ID", "Assignee Name", "Source", "Source Through",
			"City", "Transaction Date & Time", "Name", "Cell No.", "Email",
			"How Can We Help", "OTP Verified", "Enquiry Type", "Source Site",
			"Lead From",  "Organization Name","HEALTH_CARE_TYPE",
];
	var data = [ "RECORDID", "createdBy", "source", "sourceThrough", "CITY",
			"REQUESTDATETIME", "FULL_NAME", "CONTACT_NO", "EMAIL_ID", "QUERY",
			"otp", "inquiryType", "SOURCE_LANDINGPAGE", "REFERER", "companyname", "HEALTH_CARE_TYPE",];

	jQuery(document)
			.ready(
					function() {

						$("#new_form").hide();
						$("#LMS").removeClass("active");
						$("#masters").removeClass("active");
						$("#Quick_Leads").removeClass("active");
						$("#Corporate_Quick_Leads").addClass("active");
						$("#Offline_Leads").removeClass("active");
						$("#Transation_Report").removeClass("active");

						if (getUrlParameter("notify") == "notify=notification") {

							var start = $("#datepicker").val();
							var end = $("#datepicker0").val();

							var datae = new Date();
							datae.setDate(datae.getDate() - 5);

							var prevedate = (datae.getDate() < 10 ? ('0' + (datae
									.getDate()))
									: (datae.getDate()))
									+ '-'
									+ (datae.getMonth() < 9 ? ('0' + (datae
											.getMonth() + 1)) : (datae
											.getMonth() + 1))
									+ '-'
									+ datae.getFullYear();

							$("#datepicker").datepicker("setDate", prevedate);

						}

						loadDataIntoTableB2B('getB2BQuickLeads.htm');

					});
</script>

<h4 class="pageHeader">B2B Quick Leads - ${param.status == null ? "pending" : param.status}</h4>
<div class="mainpanel">
	<form id="validateform" method="GET"
		action="exportCorporateQuickLeadsProcessing.xls">
		<div class="pageheader" id="pageheader2">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker" name="startdate" readonly="readonly" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#datepicker').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker0" name="enddate" readonly="readonly" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#datepicker0').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>

					<div class="col-3-12" style="display: none;">
						Query Type
						<div class="input-group">
							<select class="form-control" name="listEnquiryType"
								id="listEnquiryType">
								<option value="all" selected>All</option>
								<c:forEach items="${listEnquiryType}" var="listEnQry">
									<option value="${listEnQry}">${listEnQry}</option>

								</c:forEach>

							</select><span class="input-group-addon"></span>
						</div>
					</div>

					<div class="col-3-12">
						<br> <input type="button" class="btn btn-primary"
							id="GetData1"
							onclick="loadDataIntoTableB2B('getB2BQuickLeads.htm');"
							value="Get Data">&nbsp;
						<c:choose>
							<c:when test="${param.status != 'pending'}">
								<input type="submit" class="btn btn-primary" id="exportdata"
									value="Export Data" />
							</c:when>
						</c:choose>
					</div>
				</div>

				<input type="hidden" name="status" value="${param.status}" />
			</div>
			<!-- pageheader3 -->
	</form>
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head leadspecial">
			<!-- panel-heading -->

			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>

		</div>
		<!-- panel -->
		<br />
		<!-- panel -->
		<!-- panel -->

	</div>
	<!-- contentpanel -->
</div>
<!-- mainpanel -->

<%@ include file="B2BUpdateForm.jsp"%>
<div id="Modal_ChatbotDetails" class="modal" role="dialog"
	data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>


