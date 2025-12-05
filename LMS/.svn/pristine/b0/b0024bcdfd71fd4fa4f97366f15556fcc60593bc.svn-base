<%@ include file="../HeaderWithLeftPanel.jsp"%>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	var filename = null;
	var id = null;
	var checkwhetherpending = "na";
	var reportType = null;

	function loadGeneticsSummaryReportData(link) {
		$('#SummarypdfFrame').hide();
		$('#pdfFrame').hide();
		var datatableColumns = [];
		var str = $("#MednawiseSummaryDataReports").serialize();
		$('#loadingImage').show();
		$('#tableContainer').show();
		$('#exRowTable').show();
		$('#medreport').show();
		$
				.ajax({
					type : "GET",
					dataType : 'json',
					url : link,
					data : str,
					async : false,
					success : function(response) {
						$('#loadingImage').hide();
						var flag = 1;
						var sPageURL = window.location.pathname
								.substring(context.length + 1);

						for (i in response) {
							flag = i;

							var headers = [ "MED SUMMARY REPORT",
									"MEDNAWISE REPORT", "SENT SUMMARY REPORT",
									"NAME", "BARCODE", "BENEFICIARY_ID",
									"MEMBER_ID", "PHYSICIAN_COMMENT",
									"DATE_OF_SEND_TO_PHYSICIAN",
									"PHYSICIAN_COMMENT_DATE",
									"SUMMARY_REPORT_SEND_STATUS",
									"DATE_OF_FILE_SEND_STATUS",
									"REPORT APPROVED/REJECT REASON",
									"DATE_OF_APPROVED/REJECT_REASON",
									"EXAMINE_BY", "PHYSICIAN_STATUS",
									"SEND_TO_PHYSICIAN_STATUS",
									"COUNSELLOR NAME", "PHYSICIAN NAME",
									"RECORD ID" ];
							var data = [ "REPORT_PATH", "MEDREPORT_PATH",
									"REPORT_PATH", "BENEFICIARY_NAME",
									"BARCODE_ID", "BENEFICIARY_ID",
									"MEMBER_ID", "PHYSICIAN_COMMENT",
									"DATE_OF_SEND_TO_PHYSICIAN",
									"PHYSICIAN_COMMENT_DATE",
									"SUMMARY_REPORT_SEND_STATUS",
									"DATE_OF_FILE_SEND_STATUS",
									"REPORT_APPROVEDREJECT_REASON",
									"DATE_OF_APPROVEDREJECT_REASON",
									"EXAMINE_BY", "PHYSICIAN_STATUS",
									"SEND_TO_PHYSICIAN_STATUS", "CREATED_BY",
									"EXAMINE_BY", "RECORD_ID" ];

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
	function loadSummaryReportData(link) {
		$('#SummarypdfFrame').hide();
		var datatableColumns = [];

		var beneficary_id = document.getElementById("beneficary_id").value
				.replace(/\s/g, "");
		beneficary_id = beneficary_id.trim();
		$('#loadingImage').show();
		$('#tableContainer').show();
		$('#exRowTable').show();
		$('#medreport').show();
		$
				.ajax({
					type : "GET",
					dataType : 'json',
					url : link,
					data : {
						beneficary_id : beneficary_id
					},
					async : false,
					success : function(response) {
						$('#loadingImage').hide();
						var flag = 1;
						var sPageURL = window.location.pathname
								.substring(context.length + 1);
						for (i in response) {
							flag = i;
							var headers = [ "REPORT", "BARCODE", "NAME",
									"BENEFICARY_ID", "MEMBER ID", "AGE",
									"GENDER", "MEDICAL_SURGICAL_HISTORY",
									"GENETIC_COUNSELING_NOTES" ];
							var data = [ "REPORT_PATH", "BARCODE_ID",
									"BENEFICIARY_NAME", "BENEFICIARY_ID",
									"MEMBER_ID", "AGE", "SEX",
									"MEDICAL_SURGICAL_HISTORY",
									"GENETIC_COUNSELING_NOTES" ];

							for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
								datatableColumns.push({
									"title" : headers[headerIndex],
									"data" : data[headerIndex]
								});
							}
							getDatatable(datatableColumns, response);
							break;
						}
						if (flag === 1) {
							$('#tableContainer')
									.empty()
									.append(
											'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
						}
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
											var beneficary_id = row.BENEFICIARY_ID;
											return '<div onclick=lockOnLoad("'
													+ row.BENEFICIARY_ID
													+ '"); class="selectLead" id='
													+ row.BENEFICIARY_ID
													+ '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
										}
									},
									{
										"targets" : 1,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											var English = encodeURI(row.MEDREPORT_PATH);
											return '<div onclick=ShowExistingMainReport("'
													+ row.BARCODE_ID
													+ '");  class="selectLead" id='
													+ row.BARCODE_ID
													+ '><input type="radio" id="reporttypev2"  value="v2" name="reporttype" onclick="reporttypev2()"/>117 Param  </input><input type="radio" id="reporttypev1" value="v1" name="reporttype" onclick="reporttypev1()"/>72 Param</input></div';
										}
									},
									{
										"targets" : 2,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											var beneficary_id = row.BENEFICIARY_ID;
											return '<div onclick=ShowExistingReport("'
													+ row.BENEFICIARY_ID
													+ '"); class="selectLead" id='
													+ row.BENEFICIARY_ID
													+ '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
										}
									},
									{
										"data" : "beneficary_id",
										"targets" : 4,
										"render" : function(data, type, row) {
											var beneficary_id = row.BENEFICIARY_ID
													.replace(/\s/g, "");
											return '<a onclick=genartePdfOfGenetice("'
													+ row.BENEFICIARY_ID
													+ '","nonprintable");>'
													+ data + '</a>';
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
	function reporttypev2(){
		reportType = document.getElementById("reporttypev2").value;
	}
	function reporttypev1(){
		reportType = document.getElementById("reporttypev1").value;
	}
	function lockOnLoad(beneficary_id) {
		CheckSummaryReportStatus(beneficary_id);
		if (checkwhetherpending == "true") {
			$
					.ajax({
						type : 'GET',
						url : 'checkdept',
						async : false,
						cache : false,
						success : function(data) {
							if (data == "GENETICS_PHYSICIAN") {
								beneficary_id = beneficary_id.trim();
								document.getElementById("beneficary_id").value = beneficary_id;
								$
										.ajax({
											type : 'GET',
											url : 'getRecordIdOnBeneficaryId',
											data : {
												beneficary_id : beneficary_id
											},
											async : false,
											cache : false,
											success : function(data) {
												id = data;
												var returnVal = checkIfNotOpenSummay(
														data, 'add');
												if (!returnVal.result) {
													alert("returnVal.userName"
															+ returnVal.userName);
													if (returnVal.userName == 'invaliduser') {
														alert('Invalid session, please reload the page.');
														return;
													} else if (returnVal.userName == 'processed') {
														alert('Record already processed, please reload the page.');
														return;
													} else {
														alert('Record is being process by '
																+ returnVal.userName);
														return;
													}
												} else {
													document
															.getElementById("beneficary_id").value = beneficary_id
															.trim();
													genartePdfOfGenetice(
															beneficary_id,
															"nonprintable");
												}
											},
											error : function(response) {
												alert("2something went wrong"
														+ response);
											}
										});
							} else {
								document.getElementById("beneficary_id").value = beneficary_id
										.trim();
								genartePdfOfGenetice(beneficary_id,
										"nonprintable");
							}
						},
						error : function(response) {
							alert("Something went wrong");
						}
					});
		} else {
			document.getElementById("beneficary_id").value = beneficary_id
					.trim();
			genartePdfOfGenetice(beneficary_id, "nonprintable");
		}
	}

	function GenearteSummaryReport(printtype) {
		var beneficary_id = document.getElementById("beneficary_id").value
				.replace(/\s/g, "");
		beneficary_id = beneficary_id.trim();
		$('#loadingImage').show();
		genartePdfOfGenetice(beneficary_id, printtype);
	}

	function checkIfNotOpenSummay(id, purpose) {
		var open = {
			"result" : true,
			"userName" : ""
		};
		$.ajax({
			type : 'GET',
			url : "checkIfNotOpenMedSummary",
			data : {
				recordId : id,
				purpose : purpose
			},
			async : false,
			success : function(response) {
				var result = JSON.parse(response);
				if (result.returnValue == false) {
					open.result = false;
					open.userName = result.userName;
				}
			},
			error : function(response) {
				reloadIfSessionTimeout(response);
			}
		});
		return open;
	}
	function ShowExistingMainReport(barcodeno) {
		Reportencrypt(barcodeno);
	}

	function Reportencrypt(barcodeno) {
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			url : 'Reportencrypt',
			data : {
				value : barcodeno
			},
			async : false,
			cache : false,
			success : function(data) {
				$('#pdfFrame').show();
				$('#pdfFrame').attr("src", "Md?path=" + data +"&reportType="+reportType);
				$('#loadingImage').hide();
			},
			error : function(response) {
				alert("Check report path");
			}
		});
	}

	function ShowExistingReport(beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'GetReportPathOfMedSummary',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				data = data.replace('"', '');
				data = data.replace('.Pdf"', '.pdf');
				$('#SummarypdfFrame').show();
				$('#SummarypdfFrame')
						.attr("src", "readPdf?pdfFileName=" + data);
				$('#loadingImage').hide();
			},
			error : function(response) {
				alert("some thing went wrong" + response);
			}
		});
	}

	function genartePdfOfGenetice(beneficary_id, printtype) {
		var beneficary = document.getElementById("beneficary_id").value;
		beneficary = beneficary.trim();
		$.ajax({
			type : 'GET',
			url : 'getMedSummaryPdfReport',
			data : {
				beneficary_id : beneficary_id,
				printtype : printtype
			},
			async : false,
			cache : false,
			success : function(data) {
				$('#loadingImage').hide();
				GetSummaryReportfilename(beneficary_id);
			},
			error : function(response) {
				$('#loadingImage').hide();
				alert("Kindly Check your beneficary id");
			}
		});
	}

	function GetSummaryReportfilename(beneficary_id) {
		$('#loadingImage').show();
		$.ajax({
			type : 'GET',
			url : 'GetMedSummaryReportfilename',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				filename = data;
				$('#SummarypdfFrame').show();
				$('#SummarypdfFrame').attr("src",
						"readSummaryPdf?pdfFileName=" + filename);
				$('#loadingImage').hide();
				CheckSummaryReportStatus(beneficary_id);
			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
				$('#loadingImage').hide();
			}
		});
	}

	function CheckSummaryReportStatus(beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'CheckMedSummaryReportStatus',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				var RESULT = jQuery.parseJSON(data);
				/* alert(RESULT[0].PHYSICIAN_COMMENT + " and "
						+ RESULT[0].SUMMARY_REPORT_SEND_STATUS); */
				if (RESULT[0].PHYSICIAN_COMMENT == "Done"
						&& RESULT[0].SUMMARY_REPORT_SEND_STATUS == "Approved") {
					$('#approved_report').hide();
					$('#rejected_report').hide();
					$('#physician_approval').hide();
				}
				if (RESULT[0].PHYSICIAN_COMMENT == "Done"
						&& RESULT[0].SUMMARY_REPORT_SEND_STATUS == "Reject") {
					$('#approved_report').show();
					$('#rejected_report').hide();
					$('#physician_approval').hide();
				}
				if (RESULT[0].PHYSICIAN_COMMENT == "Done"
						&& RESULT[0].SUMMARY_REPORT_SEND_STATUS == null) {
					$('#approved_report').show();
					$('#rejected_report').show();
				}
				$('#physician_approval').hide();

				if (RESULT[0].PHYSICIAN_COMMENT == null
						&& RESULT[0].SUMMARY_REPORT_SEND_STATUS == null) {
					checkwhetherpending = "true";
					$('#approved_report').show();
					$('#rejected_report').show();
					$('#physician_approval').show();
				}
			},
			error : function(response) {
				alert("some thing went wrong" + response);
			}
		});
	}

	function UpdateSummaryReportStatus(status) {
		if (status == 'Reject') {
			$('#approved_report').hide();
			$("#Status_Reason_Form").dialog();
		} else {
			$('#rejected_report').hide();
			comment = "Okay good!!!";
			var beneficary_id = document.getElementById("beneficary_id").value;
			var today = new Date();
			var dd = today.getDate();
			var mm = today.getMonth() + 1; //January is 0!
			var yyyy = today.getFullYear();
			if (dd < 10) {
				dd = '0' + dd
			}
			if (mm < 10) {
				mm = '0' + mm
			}
			today = yyyy + '-' + mm + '-' + dd;
			$('#loadingImage').show();
			$.ajax({
				type : 'GET',
				url : 'GetMedSummaryReportfilename',
				data : {
					beneficary_id : beneficary_id
				},
				async : false,
				cache : false,
				success : function(data) {
					filename = data;
				},
				error : function(response) {	
					alert("something went wrong" + response);
				}
			});
			pdf_name=filename.replace("D://", "");
			var path;
			path="//172.16.1.252//Genetic_SFTP//MEDNAWISE_SUMMARY//"+today+"//"+pdf_name;
			$.ajax({
				type : 'GET',
				url : 'MedSummaryReportApproved',
				data : {
					beneficary_id : beneficary_id,
					status : "Approved",
					comment : comment,
					path : path
				},
				async : false,
				cache : false,
				success : function(data) {
					SaveMedSummaryPDFToHRA(filename, beneficary_id);
				},
				error : function(response) {
					alert("something went wrong" + response);
				}
			});
		}
	}

	function SaveMedSummaryPDFToHRA(filename, beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'SaveMedSummaryPDFToHRA',
			data : {
				filename : filename,
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data == "Sucess") {
					alert("File transfer sucessully");
					GetMedDataforSmsEmail(beneficary_id);
				}
			},
			error : function(response) {
				alert("Network Issue: Please Try again for save file transfer successfully");
			}
		});
	}

	function GetMedDataforSmsEmail(beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'GetMedDataforSmsEmail',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				var RESULT = jQuery.parseJSON(data);
				SendEmailSms(RESULT[0].BARCODE_ID, RESULT[0].EMAIL_ID,
						RESULT[0].CONTACT_NO, beneficary_id);
			},
			error : function(response) {
				alert("3" + response);
			}
		});
	}
	function SendEmailSms(barcode, email_id, contact_number, beneficary_id) {

		SendSMSForSummaryReport(barcode, contact_number, beneficary_id);
		//SendSWhatsappMessageForSummaryReport(barcode,contact_number,version_type,beneficary_id);
		SendEmailForSummaryReport(barcode, email_id, beneficary_id);
	}
	function SendSMSForSummaryReport(barcodeno, contact_number, beneficary_id) {
		$.ajax({
			type : "GET",
			url : 'SendSMSForMedSummaryReport',
			data : {
				barcode : barcodeno,
				contact_number : contact_number
			},
			async : false,
			cache : false,
			success : function(data) {
				updateStatusForEmailSms(beneficary_id, data, "sms");
				alert("Sent sms successfully");
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});
	}

	function SendEmailForSummaryReport(barcode, email_id, beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'SendEmailForMedSummaryReport',
			data : {
				barcode : barcode,
				email_id : email_id
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data == "true") {
					var dataval = "Sent";
					updateStatusForEmailSms(beneficary_id, dataval, "email");
					alert("Sent email successfully");

				} else {
					var dataval = "Fail";
					alert("Unable to send email");
					updateStatusForEmailSms(beneficary_id, dataval, "email");

				}
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});
	}

	function updateStatusForEmailSms(beneficary_id, data, action) {
		$.ajax({
			type : 'GET',
			url : 'UpdateMedSummaryReportSmsEmailSendStatus',
			data : {
				beneficary_id : beneficary_id,
				data : data,
				action : action
			},
			async : false,
			cache : false,
			success : function(data) {
			},
			error : function(response) {
				alert("some thing went wrong" + response);
			}
		});
	}

	function SendEhrReportRejectComment() {
		var comment = document.getElementById("comment").value;
		var beneficary_id = document.getElementById("beneficary_id").value;
		beneficary_id = beneficary_id.trim();
		var path = null;
		$("#Status_Reason_Form").dialog('close');
		$.ajax({
			type : 'GET',
			url : 'MedSummaryReportApproved',
			data : {
				beneficary_id : beneficary_id,
				status : "Reject",
				comment : comment,
				path : path
			},
			async : false,
			cache : false,
			success : function(data) {
			},
			error : function(response) {
				alert("someythibg went wrong" + response);
			}
		});
	}

	function UpdatePhysician_Status_final() {
		$("#Status_Physician").dialog();
	}

	function Closepopup() {
		checkIfNotOpenSummay(id, 'remove');
		$("#Status_Physician").dialog('close');
		window.location.reload();
	}

	function SendPhysicianComment() {
		checkIfNotOpenSummay(id, 'remove');
		var comment = document.getElementById("physician_comment").value;
		var beneficary_id = document.getElementById("beneficary_id").value;
		beneficary_id = beneficary_id.trim();
		$("#Status_Physician").dialog('close');
		$.ajax({
			type : 'GET',
			url : 'SendMedSummaryPhysicianComment',
			data : {
				beneficary_id : beneficary_id,
				phy_status : "Done",
				phy_comment : comment
			},
			async : false,
			cache : false,
			success : function(data) {
				alert("Comment saved successfully");
				$('#Status_Physician').trigger("reset");
				$('#physician_approval').hide();
			},
			error : function(response) {
				$('#Status_Physician').trigger("reset");
				alert("someythibg went wrong" + response);
			}
		});
	}
</script>
<style>
h3 {
	border: 1px solid green;
}

.ui-dialog {
	background: #fff;
	border: 1px solid #ccc;
	width: 400px !important;
	left: 500.5px !important;
}

.ui-dialog .ui-dialog-titlebar-close, .ui-draggable .ui-dialog-titlebar
	{
	display: none;
	right: 0;
	left: auto;
	top: 48%;
}

.media-body #closeSummary {
	float: right;
}

#okay {
	display: block;
	margin: 6px auto;
}

.btn.btn-primary.spacing-btn {
	margin-top: 16px;
}

.input-group-addon.no_icon {
	background: transparent;
	border: 0;
}
</style>

<h4 class="pageHeader">Mednawise Summary Reports</h4>
<div class="mainpanel">
	<form id="MednawiseSummaryDataReports" method="GET"
		action="./exportMednawiseSummaryReportsData.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						Report version
						<div class="input-group">
							<select class="form-control" name="version_type"
								id="version_type">
								<!-- onchange="checkVersion(this)" -->
								<option value="v2" selected>Version 2</option>
								<!-- <option value="v1">Version 1</option> -->
								<!-- <option value="v2.2">Version 2.0 + 2.2</option>
                                     <option value="v2.3" selected>Version 2.3</option> -->
							</select>
						</div>
					</div>
					<div class="col-3-12 ">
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
					<div class="col-3-12 ">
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
					<div class="col-2-12 ">
						Report Status
						<div class="input-group">
							<select id="reportStatus" class="form-control valid"
								name="reportStatus">
								<option value="All" selected>ALL</option>
								<option value="Pending">Pending</option>
								<option value="Completed">Completed</option>
							</select> <span class="input-group-addon no_icon"></span>
						</div>
					</div>
					<input type="button" class="btn btn-primary spacing-btn"
						id="GetData"
						onclick=" loadGeneticsSummaryReportData('getAllMednawiseSummaryReports.htm');"
						value="Get Report Data">
					<!-- <input type="submit" class="btn btn-primary spacing-btn"  id="geneticsSummarydata" value="Export All Data"> -->
				</div>
			</div>
		</div>
	</form>
	<form id="mednawiseSummaryreportform" method="GET"
		action="./exportMednawiseSummaryReports.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 " style="width: 260px">
						Beneficiary ID
						<div class="input-group">
							<input type="text" class="form-control"
								placeholder="Enter Beneficiary ID." name="beneficary_id"
								id="beneficary_id" maxlength="15" />
						</div>
					</div>
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary"
							id="GetData1"
							onclick="loadSummaryReportData('getMedSummaryReportData.htm');"
							value="Get Data">
						<!-- <input type="submit" class="btn btn-primary" id="geneticsSummaryExportdata" value="Export Data"> -->

						<input type="button" class="btn btn-primary" id="medreport"
							value="PDF Preview"
							onclick="GenearteSummaryReport('nonprintable');"> <input
							type="button" class="btn btn-primary" id="medreport"
							value="PDF Print" onclick="GenearteSummaryReport('printable');">


						<input type="button" style="display: none;"
							class="btn btn-primary" id="approved_report"
							name="approved_report" value="Approved"
							onclick="UpdateSummaryReportStatus('Accpet');"> <input
							type="button" style="display: none;" class="btn btn-primary"
							id="rejected_report" name="rejected_report" value="Rejected"
							onclick="UpdateSummaryReportStatus('Reject');"> <input
							type="button" style="display: none;" class="btn btn-primary"
							id="physician_approval" name="physician_approval"
							value="Physician Status"
							onclick="UpdatePhysician_Status_final();"> <input
							type="button" style="display: none;" class="btn btn-primary"
							id="Exp_pdf_report" name="Exp_pdf_report" value="Export PDF">
						<input type="hidden" name="version_type" id="version_type"
							value="v2" />
					</div>
				</div>
			</div>
		</div>
	</form>
	<form id='Status_Reason_Form' style='display: none'>
		<div class="media">
			<div class="media-body">
				<div class="col-3-12 " style="width: 100%; padding: 0">
					Reason Why Rejected
					<div class="input-group" style="display: inherit;">
						<textarea style="width: 100%; height: 115px; resize: none;"
							id="comment" class="form-control" placeholder="comment"
							name="comment" maxlength="100"></textarea>
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="okay" name="okay"
					value="Confirm" onclick="SendEhrReportRejectComment();">
			</div>
		</div>
	</form>
	<form id='Status_Physician' style='display: none'>
		<div class="media">
			<div class="media-body">
				<img id="closeSummary"
					src="<%=request.getContextPath()%>/images/3.png"
					onclick="Closepopup();" class="custom" />
				<div class="col-3-12 " style="width: 100%; padding: 0">
					Physician Comment
					<div class="input-group" style="display: inherit;">
						<textarea
							style="width: 100%; height: 180px;; resize: none; margin-bottom: 10px;"
							id="physician_comment" class="form-control"
							placeholder="physician comment" name="physician_comment"
							maxlength="1000"></textarea>
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="okay" name="okay"
					value="Confirm" onclick="SendPhysicianComment();">
			</div>
		</div>
	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context%>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="SummarypdfFrame" style="display: none" width="1000"
		height="600"></iframe>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<iframe id="addonpdfFrame" style="display: none" width="1000"
		height="600"></iframe>
</div>
