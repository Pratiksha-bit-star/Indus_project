var contact_number = null;
var email_id = null;
var barcode = null;
var beneficary_id = null;
var version_type = v2;

function getDatatable(datatableColumns, response){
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
									"render" : function(data, type, row) // This
																			// function
																			// adds
																			// view
																			// radio
																			// button
																			// in
																			// status
																			// column
																			// if
																			// record
																			// id
																			// is
																			// present
									{
										// alert(row);
										var CELL_NO_val, EMAIL_val;
										if (row.CELL_NO == 'undefined'
												|| row.CELL_NO == null) {
											CELL_NO_val = "NA";
										}
										if (row.EMAIL == 'undefined'
												|| row.EMAIL == null) {
											EMAIL_val = "NA";
										}
										// var
										// barcode=row.BARCODE.replace(/\s/g,
										// "");

										return '<div onclick=getDataforAction("'
												+ row.CELL_NO
												+ '","'
												+ row.EMAIL
												+ '","'
												+ row.BARCODE
												+ '","'
												+ row.BENEFICARY_ID
												+ '"); class="selectLead" id='
												+ row.BARCODE
												+ '><input id=showpdf type=radio value="ACTION" name=checkbutton/></div>';

									}
								},
								{
									"targets" : 1,
									"render" : function(data, type, row) // This
																			// function
																			// adds
																			// view
																			// radio
																			// button
																			// in
																			// status
																			// column
																			// if
																			// record
																			// id
																			// is
																			// present
									{
										// alert(row);
										var CELL_NO_val, EMAIL_val;
										if (row.CELL_NO == 'undefined'
												|| row.CELL_NO == null) {
											CELL_NO_val = "NA";
										}
										if (row.EMAIL == 'undefined'
												|| row.EMAIL == null) {
											EMAIL_val = "NA";
										}

										var version = row.REPORT_VERSION;

										return '<div onclick=ShowExistingReport("'
												+ row.BENEFICARY_ID
												+ '","'
												+ version
												+ '"); class="selectLead" id='
												+ row.beneficary_id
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
						// "aDataSort":null,
						"bDestroy" : true,
						"pageLength" : 100,
						"bProcessing" : true,
						"deferRender" : true
					});

}

// ------------------------------------ONCLICK GetData Button function call here
// ------------------
function loadSummaryReportData(link) {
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

						var headers = [ "ACTION", "PREVIEW", "BARCODE",
								"BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME",
								"AGE", "GENDER", "REPORT_STATUS", "RECORD_ID",
								"REASON_FOR_STATUS", "STATUS", "CELL NO",
								"EMAIL", "SMS STATUS", "EMAIL STATUS",
								"REPORT_VERSION",
								"DATE_OF_APPROVEDREJECT_REASON",
								"CREATION_DATE" ];
						var data = [ "ACTION", "PREVIEW", "BARCODE",
								"BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME",
								"AGE", "GENDER", "REPORT_STATUS", "RECORD_ID",
								"REASON_FOR_STATUS", "STATUS", "CELL_NO",
								"EMAIL", "SMS_STATUS", "EMAIL_STATUS",
								"REPORT_VERSION",
								"DATE_OF_APPROVEDREJECT_REASON",
								"CREATION_DATE" ];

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

function getDataforAction(CELL_NO, EMAIL, BARCODE_VALUE, BENEFICARY_ID) {

	barcode = BARCODE_VALUE;
	beneficary_id = BENEFICARY_ID;
	// version_type=document.getElementById("version_type").value;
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
function SendSms() {
	var version_type = document.getElementById("version_type").value;
	SendSMSForSummaryReport(barcode, contact_number, version_type);
	SendSWhatsappMessageForSummaryReport(barcode, contact_number, version_type);

}
function SendSWhatsappMessageForSummaryReport(barcodeno, contact_number,
		version_type) {
	/*var version_type = document.getElementById("version_type").value;*/
	$.ajax({
		type : "GET",
		url : 'SendSWhatsappMessageForSummaryReport',
		data : {
			barcode : barcodeno,
			contact_number : contact_number,
			version_type : version_type
		},
		async : false,
		cache : false,
		success : function(data) {
			updateStatusForEmailSms(beneficary_id, data, "whatsapp");
			alert("Sent whatsapp message successfully");
		},
		error : function(response) {
			alert("Please check your nework connection");
		}
	});

}
function SendSMSForSummaryReport(barcodeno, contact_number, version_type) {
	/*var version_type = document.getElementById("version_type").value;*/
	$.ajax({
		type : "GET",
		url : 'SendSMSForSummaryReport',
		data : {
			barcode : barcodeno,
			contact_number : contact_number,
			version_type : version_type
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
function SendEmail() {
	var version_type = document.getElementById("version_type").value;
	SendEmailForSummaryReport(barcode, email_id, version_type);
}
function SendBoth() {
	var version_type = document.getElementById("version_type").value;
	SendSMSForSummaryReport(barcode, contact_number, version_type);
	SendEmailForSummaryReport(barcode, email_id, version_type);
}
function updateStatusForEmailSms(beneficary_id, data, action) {
	var version_type = document.getElementById("version_type").value;
	$.ajax({
		type : 'GET',
		url : 'UpdateSummaryReportSmsEmailSendStatus',
		data : {
			beneficary_id : beneficary_id,
			data : data,
			action : action,
			version_type : version_type
		},
		async : false,
		cache : false,
		success : function(data) {

			// alert("Process done");

		},
		error : function(response) {
			alert("some thing went wrong" + response);

		}
	});
}
function SendEmailForSummaryReport(barcode, email_id, version_type) {
	/*var version_type = document.getElementById("version_type").value;*/
	$.ajax({
		type : 'GET',
		url : 'SendEmailForSummaryReport',
		data : {
			barcode : barcode,
			email_id : email_id,
			version_type : version_type
		},
		async : false,
		cache : false,
		success : function(data) {
			if (data == "true") {
				data = "Sent";
				updateStatusForEmailSms(beneficary_id, data, "email");
				alert("Sent email successfully");
			} else {
				data = "Fail";
				updateStatusForEmailSms(beneficary_id, data, "email");
				alert("Unable to send email");
			}

		},
		error : function(response) {
			alert("Please check your nework connection");
		}
	});

}

function DoSmsBatchProcessing(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();
	$('#loadingImage').show();
	$.ajax({
		type : 'GET',
		url : link,
		data : str,
		async : false,
		cache : false,
		success : function(data) {
			var response = jQuery.parseJSON(data);

			for ( var i in response) {
				SendSMSForGeneticsReport(response[i].BARCODE,
						response[i].CELL_NO, version_type);
			}

		},
		error : function(response) {
			$('#loadingImage').hide();
		}
	});

}

function DoEmailBatchProcessing(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();
	$('#loadingImage').show();
	$.ajax({
		type : 'GET',
		url : link,
		data : str,
		async : false,
		cache : false,
		success : function(data) {
			$('#loadingImage').hide();
			var response = jQuery.parseJSON(data);
			for ( var i in response) {
				SendEmailForGeneticsReport(response[i].BARCODE,
						response[i].EMAIL, version_type);
			}

		},
		error : function(response) {
			$('#loadingImage').hide();
		}
	});

}

function ShowExistingReport(beneficary_id, version) {
	var version = document.getElementById("version_type").value;
	$('#loadingImage').show();
	$.ajax({
		type : 'GET',
		url : 'GetReportPathOfSummary',
		data : {
			beneficary_id : beneficary_id,
			version_type : version
		},
		async : false,
		cache : false,
		success : function(data) {
			data = data.replace('"', '');
			data = data.replace('.Pdf"', '.pdf');
			$('#pdfFrame').show();
			$('#pdfFrame').attr("src", "readPdf?pdfFileName=" + data);
			$('#geneticsreport').hide();
			$('#loadingImage').hide();
		},
		error : function(response) {
			alert("Newtwork Issue: Please Try again");
			$('#loadingImage').hide();

		}
	});
}
function checkVersion(value) {
	if (value.value == "v1") {
		version_type = "v1";
		$('#BatchSms').hide();
		$('#BatchEmail').hide();

	} else {
		$('#BatchSms').show();
		$('#BatchEmail').show();
		if (value.value == "v2") {
			version_type = "v2"
		} else if (value.value == "v2.1") {
			version_type = "v2.1";
		} else {
			version_type = "v2";
		}
	}
};