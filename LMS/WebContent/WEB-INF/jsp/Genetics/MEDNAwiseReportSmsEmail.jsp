<%@ include file="../HeaderWithLeftPanel.jsp"%>
<%-- <script src="<%= context%>/js/genetics/geneticsreportSmsEmail.js"></script> --%>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------

	var contact_number = null;
	var email_id = null;
	var barcode = null;
	var path = null;
	var report = null;
	var urlval = null;
	var reportType = null;

	function loadMedSummaryReportData(link) {
		var datatableColumns = [];
		var str = $("#geneticsreports").serialize();
		$('#loadingImage').show();
		$
				.ajax({
					type : "GET",
					dataType : 'json',
					url : link,
					data : str,
					async : false,
					success : function(response) {
						var flag = 1;
						var sPageURL = window.location.pathname
								.substring(context.length + 1);
						for (i in response) {
							flag = i;
							var headers = [ "ACTION", "REPORT TYPE", "PREVIEW",
									"BARCODE", "BENEFICARY_ID", "EHR_ID",
									"VISIT_ID", "NAME", "AGE", "GENDER",
									"REPORT_STATUS", "CELL NO", "EMAIL",
									"SMS STATUS", "EMAIL STATUS" ];
							var data = [ "ACTION", "REPORTTYPE", "PREVIEW",
									"BARCODE", "BENEFICARY_ID", "EHR_ID",
									"VISIT_ID", "NAME", "AGE", "GENDER",
									"REPORT_STATUS", "CELL_NO", "EMAIL",
									"SMS_STATUS", "EMAIL_STATUS" ];

							for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
								datatableColumns.push({
									"title" : headers[headerIndex],
									"data" : data[headerIndex]
								});
							}
							getDatatable(datatableColumns, response);
							break;
						}
						if (flag === 1)
							$('#tableContainer')
									.empty()
									.append(
											'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
						$('#loadingImage').hide();
					},
					error : function(response) {
						reloadIfSessionTimeout(response);
						$('#loadingImage').hide();
						showErrorText();
					}
				});
	}

	function getDatatable(datatableColumns, response) {
		$('#tableContainer')
				.empty()
				.append(
						'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
		var table = jQuery('#exRowTable')
				.DataTable(
						{

							"columnDefs" : [
									{
										"data" : null,
										"defaultContent" : "NA",
										"targets" : "_all"
									},
									{
										"targets" : 0,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											var CELL_NO_val, EMAIL_val;
											if (row.CELL_NO == 'undefined'
													|| row.CELL_NO == null) {
												CELL_NO_val = "NA";
											}
											if (row.EMAIL == 'undefined'
													|| row.EMAIL == null) {
												EMAIL_val = "NA";
											}
											//var barcode=row.BARCODE.replace(/\s/g, "");
											return '<div onclick=getDataforAction("'
													+ row.CELL_NO
													+ '","'
													+ row.EMAIL
													+ '","'
													+ row.BARCODE
													+ '"); class="selectLead" id='
													+ row.BARCODE
													+ '><input id=showpdf type=radio value="ACTION" name=checkbutton/></div>';
										}
									},
									{
										"targets" : 1,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											return '<div onchange=changeReportType("'
													+ document
															.getElementById("reporttype")
													+ '");> <select name="reporttype" id="reporttype"><option selected >SELECT</option><option value="v2">117-PARAM</option><option value="v1">72-PARAM</option></select></div>';
										}
									},
									{
										"targets" : 2,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											//alert(row);
											var CELL_NO_val, EMAIL_val;
											if (row.CELL_NO == 'undefined'
													|| row.CELL_NO == null) {
												CELL_NO_val = "NA";
											}
											if (row.EMAIL == 'undefined'
													|| row.EMAIL == null) {
												EMAIL_val = "NA";
											}
											//var barcode=row.BARCODE.replace(/\s/g, "");
											return '<div onclick=lockOnLoad("'
													+ row.BARCODE
													+ '"); class="selectLead" id='
													+ row.BARCODE
													+ '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';

										}
									}, ],
							paging : true,
							responsive : false,
							"autoWidth" : false,
							"scrollY" : 500,
							"scrollX" : true,
							"data" : response,
							"columns" : datatableColumns,
							"bSort" : true,
							"order" : [ [ 0, "asc" ] ],
							stateSave : false,
							//"aDataSort":null,
							"bDestroy" : true,
							"pageLength" : 100,
							"bProcessing" : true,
							"deferRender" : true
						});
	}

	function getDataforAction(CELL_NO, EMAIL, BARCODE_VALUE) {

		barcode = BARCODE_VALUE;

		$('#send_sms').hide();
		$('#send_email').hide();
		$('#send_both').hide();
		if (CELL_NO == 'null') {
			alert("Cell no is not exist");
		}
		if (CELL_NO != 'null') {
			contact_number = CELL_NO;
			$('#send_sms').show();
		}
		if (EMAIL != 'null') {
			email_id = EMAIL;
			$('#send_email').show();
		}
		if (EMAIL != 'null' && CELL_NO != 'null') {
			email_id = EMAIL;
			contact_number = CELL_NO;
			$('#send_both').show();
		}
	}

	function changeReportType(reporttype) {
		reportType=document.getElementById("reporttype").value;
	}

	function lockOnLoad(barcodeno) {
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			dataType : 'json',
			url : 'getMednawiseReport.htm',
			data : {
				barcodeno : barcodeno,
				ReportLanguage : "English"
			},
			async : false,
			cache : false,
			success : function(data) {
				barcode = data[0].BARCODE;
				Reportencrypt(barcode);
				filename = data[0].REPORT_LOC.trim();
				var pdfFrame = document.getElementById("pdfFrame");
				pdfFrame.style.display = "block";

				$('#pdfFrame').attr("src", "Md?path=" + report+"&reportType="+reportType);
				$('#geneticsreport').hide();
				$('#loadingImage').hide();

			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
				$('#loadingImage').hide();

			}
		});
	}

	function SendSms() {
		SendSmsForMedReport(barcode, contact_number);
	}

	/*  function sendSMS(){
	  var barcodeno = document.getElementById("barcodeno").value;
		barcode = barcodeno.trim();
		var language = document.getElementById("ReportStatusLanguage").value;
		$.ajax({
		type : "GET",
		dataType : 'json',
		url : 'getMednawiseReport.htm',
		data : {
			barcodeno : barcode,
			ReportLanguage : language
		},
		async : false,
		success : function(response) {
			if ( response[0].CONTACT_NO!= 'null') {
				contact_number = response[0].CONTACT_NO;
			}
			if (response[0].REPORT_LOC != 'null') {
				path = response[0].REPORT_LOC;
				//Md =  med report  method is in controller mapped with Md
				if (response[0].BARCODE != null) {
					barcode = response[0].BARCODE;
					Reportencrypt(barcode);
				    urlval = "Md?path=" + report;
				}
				SendSmsForMedReport(barcode, contact_number);
			} else {
				alert("Report is Not Generated")
			}
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			$('#loadingImage').hide();
			showErrorText();
		}
	});
	 } */

	function SendEmail() {
		SendEmailForMedReport(barcode, email_id);
	}

	/* function SendEmail(){
	  var barcodeno = document.getElementById("barcodeno").value;
		barcode = barcodeno.trim();
		var language = document.getElementById("ReportStatusLanguage").value;
		$
	.ajax({
		type : "GET",
		dataType : 'json',
		url : 'getMednawiseReport.htm',
		data : {
			barcodeno : barcode,
			ReportLanguage : language
		},
		async : false,
		success : function(response) {
			if (response[0].EMAIL_ID != 'null') {
				email_id = response[0].EMAIL_ID;
			}
			if (response[0].REPORT_LOC != 'null') {
				path = response[0].REPORT_LOC;
				//Md =  med report  method is in controller mapped with Md
				if (response[0].BARCODE != null) {
					barcode = response[0].BARCODE;
					Reportencrypt(barcode);
				    urlval = "Md?path=" + report;
				}
				SendEmailForMedReport(barcodeno,email_id);
			} else {
				alert("Report is Not Generated")
			}
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			$('#loadingImage').hide();
			showErrorText();
		}
	});
	} */

	function SendBoth() {
		SendSmsForMedReport(barcode, contact_number);
		SendEmailForMedReport(barcode, email_id);
	}

	function SendSmsForMedReport(barcode, contact_number) {
		Reportencrypt(barcode);
		var urlval = report+"&reportType="+reportType;
		if (contact_number) {
			$.ajax({
				type : 'GET',
				url : 'SendSMSForMedReport',
				data : {
					urlval : urlval,
					contact_number : contact_number
				},
				async : false,
				cache : false,
				success : function(data) {
					alert("SMS sent " + data);
					smsSentUpdate(barcode);
				},
				error : function(response) {
					alert("Failed to sent SMS");
				}
			});
		} else {
			alert("Contact No is not available");
		}
	}

	function SendEmailForMedReport(barcodeno, email_id) {
		Reportencrypt(barcodeno);
		var urlval = report;
		urlval =urlval+"&reportType="+reportType;
		$.ajax({
			type : 'GET',
			url : 'sendEmailForMedReport',
			data : {
				barcodeno : barcodeno,
				langSms : "English",
				email_id : email_id,
				urlval : urlval,
				reportType : reportType
			},
			async : false,
			cache : false,
			success : function(data) {
				alert("Email sent " + data);
				emailSentUpdate(barcodeno);
			},
			error : function(response) {
				alert("Failed to sent email");
			}
		});
	}
	function Reportencrypt(barcode) {
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			url : 'Reportencrypt',
			data : {
				value : barcode
			},
			async : false,
			cache : false,
			success : function(data) {
				report = data;
			},
			error : function(response) {
				alert("Check report path");
			}
		});
	}
</script>
<!-- <style>
h3 {
	border: 1px solid green;
}

.ui-dialog {
	background: #fff;
	border: 1px solid #ccc;
}

#okay {
	margin-top: 5px;
}

.btn.btn-primary.spacing-btn {
	margin-top: 16px;
}

.input-group-addon.no_icon {
	background: transparent;
	border: 0;
}

.col-3-12.one-line-div {
	padding-right: 10px;
	width: 20%;
}

.col-3-12.one-line-div.select .input-group {
	width: 100%;
}

.input-group-addon.no_icon {
	display: none;
}

.col-3-12.one-line-div.last {
	width: 35%;
}

.pageheader .media .media-body .input-group {
	display: flex;
}
</style>
<h4 class="pageHeader">Mednawise Reports SMS/EMAIL UI</h4>
<div class="mainpanel">
	<form id="medgeneticsreports" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12">
						Barcode Number
						<div class="input-group input-group-txt">
							<input type="text" class="form-control"
								placeholder="Enter Barcode No." name="barcodeno" id="barcodeno"
								maxlength="20" />
						</div>
					</div>
					<div class="col-3-12 ">
						Language
						<div class="input-group select">
							<select id="ReportStatusLanguage" class="form-control valid"
								name="ReportStatusLanguage">
								<option value="English" selected>English</option>
							</select>
						</div>
					</div>
					<div class="col-4-12">
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="sendsms" onclick="sendSMS();" value="Send SMS">
						</div>
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="sendemail" onclick="sendEmail();" value="Send Email">
						</div>
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="sendboth" onclick="sendBoth();" value="Send Both">
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<div id="pdfRenderer"></div>
</div>
 -->


<style>
h3 {
	border: 1px solid green;
}

.ui-dialog {
	background: #fff;
	border: 1px solid #ccc;
}

#okay {
	margin-top: 5px;
}

.btn.btn-primary.spacing-btn {
	margin-top: 16px;
}

.input-group-addon.no_icon {
	background: transparent;
	border: 0;
}

.col-3-12.one-line-div {
	padding-right: 10px;
	width: 20%;
}

.col-3-12.one-line-div.select .input-group {
	width: 100%;
}

.input-group-addon.no_icon {
	display: none;
}

.col-3-12.one-line-div.last {
	width: 35%;
}
</style>
<h4 class="pageHeader">MEDNAWISE Reports SMS/Email</h4>
<div class="mainpanel">
	<form id="geneticsreports" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 one-line-div">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker" name="startdate" readonly="readonly" /> <span
								class="input-group-addon datepicker1"> <a href="#"
								onclick="$('#datepicker').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-3-12 one-line-div">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker0" name="enddate" readonly="readonly" /> <span
								class="input-group-addon"> <a href="#"
								onclick="$('#datepicker0').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-12 one-line-div last">
						<input type="button" class="btn btn-primary spacing-btn"
							id="GetData"
							onclick="loadMedSummaryReportData('getAllMedReportSmsEmailData.htm');"
							value="Get Report Data"> <input type="button"
							style="display: none;" class="btn btn-primary spacing-btn"
							id="send_sms" name="send_sms" value="SEND SMS"
							onclick="SendSms()"> <input type="button"
							style="display: none;" class="btn btn-primary spacing-btn"
							id="send_email" name="send_email" value="SEND EMAIL"
							onclick="SendEmail()"> <input type="button"
							style="display: none;" class="btn btn-primary spacing-btn"
							id="send_both" name="send_both" value="SEND BOTH"
							onclick="SendBoth()">
					</div>
				</div>
			</div>
		</div>
	</form>
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<div id="pdfRenderer"></div>
</div>

