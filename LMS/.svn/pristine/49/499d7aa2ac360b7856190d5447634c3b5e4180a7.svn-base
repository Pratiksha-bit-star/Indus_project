var filename = null;
var version_type = "v2";
var language = "English";
var Name = null;
function getDatatable(datatableColumns, response, version_type) {

	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	// if(version_type=="v2" || version_type=="v2.1"){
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
										var barcode = row.BARCODE;
										return '<div onclick=lockOnLoad("'
												+ row.BARCODE
												+ '"); class="selectLead" id='
												+ row.BARCODE
												+ '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';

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
										var English;
										var Marathi;
										var Hindi;
										var Ui = null;
										// alert(row.ENG_REPORT_LOC);

										if (row.ENG_REPORT_LOC != null
												&& !(row.ENG_REPORT_LOC === undefined)) {
											English = encodeURI(row.ENG_REPORT_LOC);
											Ui = '<div onclick=ShowExistingReport("'
													+ English
													+ '"); class="selectLead" id='
													+ row.BARCODE
													+ '><input id=showpdf type=radio value="Report" name=checkbutton/>Report</div>';
										}
										if (row.MAR_REPORT_LOC != null) {
											Marathi = encodeURI(row.MAR_REPORT_LOC);
											if (Ui == null) {
												Ui = '<div onclick=ShowExistingReport("'
														+ Marathi
														+ '"); class="selectLead" id='
														+ row.BARCODE
														+ '><input id=showpdf type=radio value="Report" name=checkbutton/>Report</div>';
											} else {
												Ui += '<div onclick=ShowExistingReport("'
														+ Marathi
														+ '"); class="selectLead" id='
														+ row.BARCODE
														+ '><input id=showpdf type=radio value="Report" name=checkbutton/>Report</div>';
											}
										}
										if (row.HIN_REPORT_LOC != null) {
											Hindi = encodeURI(row.HIN_REPORT_LOC);
											if (Ui == null) {
												Ui = '<div onclick=ShowExistingReport("'
														+ Hindi
														+ '"); class="selectLead" id='
														+ row.BARCODE
														+ '><input id=showpdf type=radio value="Report" name=checkbutton/>Report</div>';

											} else {
												Ui += '<div onclick=ShowExistingReport("'
														+ Hindi
														+ '"); class="selectLead" id='
														+ row.BARCODE
														+ '><input id=showpdf type=radio value="Report" name=checkbutton/>Report</div>';

											}

										}

										return Ui;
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
						"pageLength" : 1000,
						"bProcessing" : true,
						"deferRender" : true
					});

	// }else{
	/*
	 * var table = jQuery('#exRowTable').DataTable({
	 * 
	 * 
	 * "columnDefs": [{ "data": null, "defaultContent": "NA", "targets": "_all"
	 * }], paging: true, responsive: false, "autoWidth": false, "scrollY": 500,
	 * "scrollX": true, "data": response, "columns": datatableColumns, "bSort":
	 * true, "order": [ [0, "asc"] ], stateSave: false, //"aDataSort":null,
	 * "bDestroy": true, "pageLength": 100, "bProcessing": true, "deferRender":
	 * true });
	 */
	// }
}

function getDatatablefordis(datatableColumns, response, version_type) {

	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');

	var table = jQuery('#exRowTable').DataTable({

		"columnDefs" : [ {
			"data" : null,
			"defaultContent" : "NA",
			"targets" : "_all"
		} ],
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
function loadGeneticsData(link) {
	var datatableColumns = [];
	// var str = $("#geneticsreportform").serialize();
	var barcodeno = document.getElementById("barcodeno").value;
	barcodeno = barcodeno.trim();
	var language = document.getElementById("ReportLanguage").value;
	// var version_type = $("input[name='version_type']:checked").val();

	$('#loadingImage').show();
	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : link,
				data : {
					barcodeno : barcodeno,
					ReportLanguage : language,
					version_type : version_type
				},
				async : false,
				success : function(response) {
					var flag = 1;
					var sPageURL = window.location.pathname
							.substring(context.length + 1);

					for (i in response) {
						flag = i;
						if (version_type == "v1") {
							var headers = [ "BARCODE", "NAME", "AGE", "GENDER",
									"PHENOTYPE", "RISK CATEGORY", "YOUR_RISK",
									"AVG_POPULATION_RISK", "GENE TESTED",
									"PRIORITY", "DESCRIPTION",
									"GENE ENVIROMENT", "SUMMARY", "TYPE",
									"RECOMMENDATION", "POSSIBLE_OUTCOME",
									"MEMBER_ID", "STATUS CHANGE BY" ];
							var data = [ "BARCODE", "NAME", "AGE", "GENDER",
									"PHENOTYPE", "RISK_CATEGORY", "YOUR_RISK",
									"AVG_POPULATION_RISK", "GENE_TESTED",
									"PRIORITY", "DESCRIPTION",
									"GENE_VS_ENVIROMENT", "SUMMARY", "TYPE",
									"RECOMMENDATION_HIGH_RISK",
									"POSSIBLE_OUTCOME", "MEMBER_ID",
									"UPDATED_BY" ];
						}
						{
							var headers = [ "BARCODE", "NAME", "AGE", "GENDER",
									"PHENOTYPE", "YOUR_RISK", "GENE TESTED",
									"PRIORITY", "GENE ENVIROMENT", "SUMMARY",
									"TYPE", "MEMBER_ID", "STATUS CHANGE BY" ];
							var data = [ "BARCODE", "NAME", "AGE", "GENDER",
									"PHENOTYPE", "YOUR_RISK", "GENE_TESTED",
									"PRIORITY", "GENE_VS_ENVIROMENT",
									"SUMMARY", "TYPE", "MEMBER_ID",
									"UPDATED_BY" ];

						}
						for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
							datatableColumns.push({
								"title" : headers[headerIndex],
								"data" : data[headerIndex]
							});
						}

						getDatatablefordis(datatableColumns, response,
								version_type);
						break;
					}

					if (flag === 1)
						$('#tableContainer')
								.empty()
								.append(
										'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
					$('#loadingImage').hide();
					$('#pdfFrame').hide();

				},
				error : function(response) {
					reloadIfSessionTimeout(response);
					$('#loadingImage').hide();
					showErrorText();
				}
			});

}
function ExportData() {

	var barcodeno = document.getElementById("barcodeno").value;
	barcodeno = barcodeno.trim();
	var language = document.getElementById("ReportLanguage").value;
	var version_type = $("input[name='version_type']:checked").val();
	// document.getElementById("#vervalexp").value=version_type;

}

function loadGeneticsReportData(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();
	$('#loadingImage').show();
	$('#tableContainer').show();
	$('#exRowTable').show();
	$('#geneticsreport').show();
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

						var headers = [ "REPORT", "SENT REPORT", "BARCODE",
								"BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME",
								"AGE", "GENDER", "REPORT_STATUS",
								"REASON_FOR_STATUS", "RECORD_ID", "MEMBER_ID",
								"STATUS CHANGE BY" ];
						var data = [ "REPORT", "ENG_REPORT_LOC", "BARCODE",
								"BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME",
								"AGE", "GENDER", "REPORT_STATUS",
								"REASON_FOR_STATUS", "RECORD_ID", "MEMBER_ID",
								"UPDATED_BY" ];

						for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
							datatableColumns.push({
								"title" : headers[headerIndex],
								"data" : data[headerIndex]
							});
						}

						// var version_type =
						// $("input[name='version_type']:checked").val();
						getDatatable(datatableColumns, response, version_type);
						break;
					}

					if (flag === 1)
						$('#tableContainer')
								.empty()
								.append(
										'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
					$('#pdfFrame').hide();
					$('#loadingImage').hide();

				},
				error : function(response) {
					reloadIfSessionTimeout(response);
					$('#loadingImage').hide();
					showErrorText();
				}
			});

}
function lockOnLoad(barcode) {
    // Set the barcode value
    document.getElementById("barcodeno").value = barcode.trim();
    
    // Get the selected language
    var language = document.getElementById("ReportLanguage").value;
    
    // Get the selected product name
    var product_name = document.getElementById("product_name").value;
    
    var version_type = document.getElementById("version_type").value;
    
    // Call the function to generate the PDF or whatever action you're performing
    genartePdfOfGenetice(barcode, language, product_name, version_type);
}

function GenearteReport(reportpurpose) {
    $('#loadingImage').show();

    // Get the barcode value
    var barcodeno = document.getElementById("barcodeno").value;
    barcodeno = barcodeno.trim();
    console.log("barcodeno=" + barcodeno);

    // Get the selected language
    var language = document.getElementById("ReportLanguage").value;
    console.log("language=" + language);

    // Get the selected product name
    var product_name = document.getElementById("product_name").value;
    console.log("product_name=" + product_name); 
    
    var version_type = document.getElementById("version_type").value;
    console.log("version_type=" + version_type); 

    genartePdfOfGenetice(barcodeno, language, product_name,version_type,reportpurpose);
}
function bulkGenartePdfOfGenetice(barcodeno, language, reportpurpose,
		version_type) {
    
	$.ajax({
		type : 'GET',
		url : 'getGneticsB2BPdfReport',
		data : {
			barcodeno : barcodeno,
			language : 'English',
			reportpurpose : reportpurpose,
			version_type : version_type
		},
		async : false,
		cache : false,
		success : function(data) {
		},
		error : function(response) {
			//alert("Check your barcode with version you selected");
			//$('#loadingImage').hide();
		}
	});

}

function genartePdfOfGenetice(barcodeno, language, product_name,version_type,reportpurpose) {
	console.log("genartePdfOfGenetice")
	$.ajax({
		type : 'GET',
		url : 'getGneticsB2BPdfReport',
		data : {
			barcodeno : barcodeno,
			language : language,
			product_name : product_name,
			version_type : version_type,
			reportpurpose : reportpurpose
			
		},
		async : false,
		cache : false,
		success : function(data) {
			$('#tableContainer').hide();
			$('#exRowTable').hide();
			$('#table1Container').hide();
			$('#ex1RowTable').hide();
			// $('#loadingImage').hide();
			var pdfFrame = document.getElementById("pdfFrame");
			pdfFrame.style.display = "block";
			Getfilename(barcodeno, language, reportpurpose, version_type);

		},
		error : function(response) {
			alert("Check your barcode with version you selected");
			$('#loadingImage').hide();
		}
	});

}
function Getfilename(barcodeno, language, reportpurpose, version_type) {
	console.log("inside Getfilename")
	$('#loadingImage').show();
	$
			.ajax({
				type : 'GET',
				url : 'Getfilename',
				data : {
					barcodeno : barcodeno,
					language : language,
					version_type : version_type
				},
				async : false,
				cache : false,
				success : function(data) {

					var afterDot = data.substr(data.lastIndexOf('_') + 1);
					Name = afterDot.replace(".Pdf", "");

					filename = data;
					$('#pdfFrame').attr("src", "readPdf?pdfFileName=" + data);
					// $('#pdfFrame').attr("src",
					// "https://indusites.com/member-login-indusite.html");
					$('#geneticsreport').hide();
					$('#loadingImage').hide();
					CheckReportStatus(barcodeno, language, reportpurpose,
							version_type);
				},
				error : function(response) {
					alert("Newtwork Issue: Please Try again");
					$('#loadingImage').hide();
					// alert("Kindly check your barcode or contact to LMS
					// admin");

				}
			});

}


function SavePDFToHRA(filename, barcodeno, language, version_type) {
	$.ajax({
		type : 'GET',
		url : 'sharePdfReportToHRA',
		data : {
			filename : filename,
			version_type : version_type,
			language : language
		},
		async : false,
		cache : false,
		success : function(data) {
			if (data == "Sucess") {
				alert("File transfer sucessully");
				UpdateFileSendStatus(barcodeno, language, version_type);
				// ApiCallToEhr();
			}
		},
		error : function(response) {
			alert("Newtwork Issue: Please Try again");
			// alert("Kindly check your barcode or contact to LMS admin");

		}
	});

}

function UpdateReportStatus(status) {
	var barcodeno = document.getElementById("barcodeno").value;
	barcodeno = barcodeno.trim();
	// var language = document.getElementById("ReportStatusLanguage").value;
	// var version_type = document.getElementById("version_type").value;

	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1; // January is 0!
	var yyyy = today.getFullYear();

	if (dd < 10) {
		dd = '0' + dd
	}

	if (mm < 10) {
		mm = '0' + mm
	}
	var barcodenoval;
	today = yyyy + '-' + mm + '-' + dd;
	if (typeof barcodeno !== "undefined") {
		barcodenoval = barcodeno;
	} else {
		barcodenoval = "null"
	}
	pdf_name = barcodenoval + '_' + Name + '.pdf';
	if (version_type == "v2") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2//ENGLISH//" + today + "//"
					+ pdf_name;
		} else if (language == "Hindi") {
			path = "//172.16.1.252//Genetic_SFTP//V2//HINDI//" + today + "//"
					+ pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2//MARATHI//" + today + "//"
					+ pdf_name;
		}
	} else if (version_type == "v2.1") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2.1//ENGLISH//" + today
					+ "//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2.1//MARATHI//" + today
					+ "//" + pdf_name;
		}
	} else if (version_type == "v2.2") {
		path = "//172.16.1.252//Genetic_SFTP//V2.2//ENGLISH//" + today + "//"
				+ pdf_name;
	} else if (version_type == "v2.3") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2.3//ENGLISH//" + today
					+ "//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2.3//MARATHI//" + today
					+ "//" + pdf_name;

		}
	} else if (version_type == "v2.4") {
		path = "//172.16.1.252//Genetic_SFTP//V2.4//ENGLISH//" + today + "//"
				+ pdf_name;
	} else {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_ENGLISH//" + pdf_name;
		} else if (language == "Marathi") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_MARATHI//" + pdf_name;
		} else if (language == "HINDI") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_HINDI//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_ENGLISH//" + pdf_name;
		}

	}

	// In case of language other than english then after approval english report will generate for DR team to counselling
	if (language == "HINDI" || language == "Marathi") {
		bulkGenartePdfOfGenetice(barcodeno, language, 'notprintable',
				version_type);
	}

	if (status == 'Reject') {
		$('#approved_report').hide();
		$("#Status_Reason_Form").dialog();
	} else {
		$('#rejected_report').hide();
		comment = "Okay good!!!";

		$.ajax({
			type : 'GET',
			url : 'ReportApproved',
			data : {
				barcodeno : barcodeno,
				status : "Approved",
				comment : comment,
				language : language,
				version_type : version_type,
				path : path
			},
			async : false,
			cache : false,
			success : function(data) {

				SavePDFToHRA(filename, barcodeno, language, version_type);

			},
			error : function(response) {
				alert("SavePDFToHRA went wrong" + response);

			}
		});
	}
}

function SendComment() {
	var comment = document.getElementById("comment").value;
	var barcodeno = document.getElementById("barcodeno").value;
	barcodeno = barcodeno.trim();
	// var language = document.getElementById("ReportLanguage").value;

	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1; // January is 0!
	var yyyy = today.getFullYear();

	if (dd < 10) {
		dd = '0' + dd
	}

	if (mm < 10) {
		mm = '0' + mm
	}
	var barcodenoval;
	today = yyyy + '-' + mm + '-' + dd;
	if (typeof barcodeno !== "undefined") {
		barcodenoval = barcodeno;
	} else {
		barcodenoval = "null"
	}

	pdf_name = barcodenoval + '_' + Name + '.pdf';
	if (version_type == "v2") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2//ENGLISH//" + today + "//"
					+ pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2//MARATHI//" + today + "//"
					+ pdf_name;
		}
	} else if (version_type == "v2.1") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2.1//ENGLISH//" + today
					+ "//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2.1//MARATHI//" + today
					+ "//" + pdf_name;
		}
	} else if (version_type == "v2.2") {
		path = "//172.16.1.252//Genetic_SFTP//V2.2//ENGLISH//" + today + "//"
				+ pdf_name;
	} else if (version_type == "v2.3") {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//V2.3//ENGLISH//" + today
					+ "//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//V2.3//Marathi//" + today
					+ "//" + pdf_name;
		}
	} else {
		if (language == "English") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_ENGLISH//" + pdf_name;
		} else if (language == "Marathi") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_MARATHI//" + pdf_name;
		} else if (language == "HINDI") {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_HINDI//" + pdf_name;
		} else {
			path = "//172.16.1.252//Genetic_SFTP//GENETIC_ENGLISH//" + pdf_name;
		}

	}
	$("#Status_Reason_Form").dialog('close');
	$.ajax({
		type : 'GET',
		url : 'ReportApproved',
		data : {
			barcodeno : barcodeno,
			status : "Reject",
			comment : comment,
			language : language,
			version_type : version_type,
			path : path
		},
		async : false,
		cache : false,
		success : function(data) {
		},
		error : function(response) {
			alert("ReportApproved went wrong" + response);

		}
	});
}

function CheckReportStatus(barcodeno, language, reportpurpose, version_type) {
	$.ajax({
		type : 'GET',
		url : 'CheckReportStatus',
		data : {
			barcodeno : barcodeno,
			language : language,
			version_type : version_type,
		},
		async : false,
		cache : false,
		success : function(data) {

			if (reportpurpose == "printable") {
				$('#approved_report').hide("geneticsreportprint");
			} else {
				if (data == "Pending") {
					$('#approved_report').show();
					$('#rejected_report').show();
				} else if (data == "Reject") {
					$('#approved_report').show();
					$('#rejected_report').show();
				} else if (data == "Approved") {
					$('#approved_report').hide();
					$('#rejected_report').hide();
				} else {
					$('#approved_report').show();
					$('#rejected_report').show();
				}
			}
		},
		error : function(response) {
			alert("some thing went wrong in CheckReportStatus" + response);

		}
	});
}
function UpdateFileSendStatus(barcodeno, language, version_type) {

	var path
	$.ajax({
		type : 'GET',
		url : 'UpdateFileSendStatus',
		data : {
			barcodeno : barcodeno,
			language : language,
			version_type : version_type

		},
		async : false,
		cache : false,
		success : function(data) {
			var RESULT = jQuery.parseJSON(data);
			// send sms & email
			GetDataforSmsEmailForGenetic(barcodeno, version_type, language);
			// ApiCallToEhr(RESULT[0].BARCODE,RESULT[0].EHR_ID,RESULT[0].VISIT_ID,RESULT[0].NAME);
			//
		},
		error : function(response) {
			alert("UpdateFileSendStatus error response" + response);

		}
	});

}
function GetDataforSmsEmailForGenetic(barcodeno, version_type, language) {
	$.ajax({
		type : 'GET',
		url : 'GetDataforSmsEmailForGenetic',
		data : {
			barcodeno : barcodeno,
			version_type : version_type,
			language : language
		},
		async : false,
		cache : false,
		success : function(data) {
			var RESULT = jQuery.parseJSON(data);
			// ApiCallToEhr(RESULT[0].BARCODE,RESULT[0].EHR_ID,RESULT[0].VISIT_ID,RESULT[0].NAME);
			SendGeneticEmailSms(RESULT[0].barcode, RESULT[0].email_id,
					RESULT[0].contact_no, version_type);
		},
		error : function(response) {
			alert("3" + response);

		}
	});

}
function SendGeneticEmailSms(barcode, email_id, contact_number, version_type) {

	SendSMSForGeneticsReport(barcode, contact_number, version_type);
	SendSWhatsappMessageForGeneticReport(barcode, contact_number, version_type);
	SendEmailForGeneticsReport(barcode, email_id, version_type);
}
function SendSMSForGeneticsReport(barcodeno, contact_number, version_type) {
	var langSms = document.getElementById("ReportLanguage").value;
	$.ajax({
		type : "GET",
		url : 'SendSMSForGeneticsReport',
		data : {
			barcode : barcodeno,
			contact_number : contact_number,
			version_type : version_type,
			langSms : langSms
		},
		async : false,
		cache : false,
		success : function(data) {

			if (data.includes("Failure")) {
				alert("Please check your nework connection with data ");
			} else {
				updateStatusForEmailSms(barcodeno, data, "sms", langSms);
				alert("Sent sms successfully");
			}
		},
		error : function(response) {
			alert("Please check your nework connection");
		}
	});

}
function updateStatusForEmailSms(barcode, data, action, language) {
	$.ajax({
		type : 'GET',
		url : 'UpdateReportTransferAction',
		data : {
			barcode : barcode,
			data : data,
			action : action,
			version_type : version_type,
			language : language
		},
		async : false,
		cache : false,
		success : function(data) {
			// alert("Process done");
		},
		error : function(response) {
			alert("SavePDFToHRA went wrong" + response);

		}
	});
}
function SendSWhatsappMessageForGeneticReport(barcodeno, contact_number,
		version_type) {
	var langmsg = document.getElementById("ReportLanguage").value;
	$.ajax({
		type : "GET",
		url : 'SendSWhatsappMessageForGeneticReport',
		data : {
			barcode : barcodeno,
			contact_number : contact_number,
			version_type : version_type,
			langSms : langmsg
		},
		async : false,
		cache : false,
		success : function(data) {
			updateStatusForEmailSms(barcodeno, data, "whatsapp", langmsg);
			alert("Sent whatsappmessage successfully");
		},
		error : function(response) {
			alert("Please check your nework connection");
		}
	});

}
function SendEmailForGeneticsReport(barcode, email_id, version_type) {
	var langEmail = document.getElementById("ReportLanguage").value;
	$.ajax({
		type : 'GET',
		url : 'SendEmailForGeneticsReport',
		data : {
			barcode : barcode,
			email_id : email_id,
			version_type : version_type,
			langEmail : langEmail
		},
		async : false,
		cache : false,
		success : function(data) {
			if (data == "true") {
				data = "Sent";
				updateStatusForEmailSms(barcode, data, "email", langEmail);
				alert("Sent email successfully");
			} else {
				data = "Fail";
				updateStatusForEmailSms(barcode, data, "email", langEmail);
				alert("Unable to send email");
			}
		},
		error : function(response) {
			alert("Please check your nework connection");
		}
	});

}
function ApiCallToEhr(BARCODE, EHR_ID, VISIT_ID, NAME) {
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1; // January is 0!
	var yyyy = today.getFullYear();

	if (dd < 10) {
		dd = '0' + dd
	}

	if (mm < 10) {
		mm = '0' + mm
	}
	var EHR_val;
	today = mm + '-' + dd + '-' + yyyy;
	if (typeof EHR_ID !== "undefined" && EHR_ID) {
		EHR_val = EHR_ID;
	} else {
		EHR_val = "null"
	}
	pdf_name = EHR_val + '_' + today + '_' + NAME + '.pdf';
	var parametereReportDetails = [];
	var parametereReportDetail = {
		"addedBy" : "Alaknanda",
		"ehrId" : 1441610,
		"visitId" : 2093985,
		"packageId" : 75,
		"testId" : 0,
		"centerId" : 3,
		"fileName" : pdf_name,
		"reportDescription" : "Indus Optima Health Check-up package"
	};
	parametereReportDetails.push(parametereReportDetail);

	var language = document.getElementById("ReportLanguage").value;

	$
			.ajax({
				type : "POST",
				contentType : 'application/json; charset=utf-8',
				url : "http://172.16.3.10/IndusHealth/api/saveClientReports",
				data : JSON.stringify(parametereReportDetails),
				async : false,
				cache : false,
				success : function(data) {
					alert("Processing strat of sending details to EHR");

					updateEhrStatus(BARCODE, data.data[0].ehrId,
							data.data[0].visitId, data.data[0].reportId,
							data.msg, language);
				},
				error : function(response) {
					alert("Processing strat of sending details to EHR Wrong"
							+ response);

				}
			});
}
function updateEhrStatus(barcodeno, ehrId, visitId, reportId, msg, language) {
	$.ajax({
		type : 'GET',
		url : 'updateEhrStatus',
		data : {
			barcodeno : barcodeno,
			ehrId : ehrId,
			visitId : visitId,
			reportId : reportId,
			msg : msg,
			language : language
		},
		async : false,
		cache : false,
		success : function(data) {
			alert("Process done");
			location.reload();
		},
		error : function(response) {
			alert("Process not done");

		}
	});

}
function DoEmailBatchProcessing(link) {
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : link,
		data : str,
		async : false,
		success : function(response) {

		},
		error : function(response) {
			$('#loadingImage').hide();
		}
	});

}

function checkVersionValue(value) {

	var ver_value = value.value;
	version_type = "v2";
	// $("#ReportLanguage option[value='Hindi']").hide();
	$('#geneticsreportprint').hide();
	$('#ReportLanguage').attr('disabled', false);
	if (ver_value == "v1") {
		$("#ReportLanguage option[value='Hindi']").show();
		$('#ReportLanguage').attr('disabled', false);
		$('#geneticsreportprint').show();
		version_type = "v1";

	} else if (ver_value == "v2.1" || ver_value == "v2.2"
			|| ver_value == "v2.4") {
		$('#ReportLanguage').attr('disabled', true);
		version_type = ver_value;
		$('#geneticsreportprint').hide();
	} else if (ver_value == "v2.3") {
		$("#ReportLanguage option[value='Hindi']").hide();
		$('#ReportLanguage').attr('disabled', false);
		version_type = ver_value;
		$('#geneticsreportprint').hide();
	} else {
		// $("#ReportLanguage option[value='Hindi']").hide();
		$('#ReportLanguage').attr('disabled', false);
		version_type = "v2";
		$('#geneticsreportprint').hide();
	}

}
jQuery(document).ready(function() {
	// $("#ReportLanguage option[value='Hindi']").hide();
	$('#ReportLanguage').attr('disabled', false);
});
function LangChange(optionselect) {
	var langval = optionselect.value;
	language = langval;
}
function ProductChange(optionselect) {
	var productval = optionselect.value;
	productName = productval;
}
function ShowExistingReport(report) {
	var data;
	if (report != "NA") {
		data = report;
	}
	data = data.replace('"', '');
	data = data.replace('.Pdf"', '.pdf');
	$('#pdfFrame').show();
	$('#pdfFrame').attr("src", "readPdf?pdfFileName=" + data);
	$('#geneticsreport').hide();
	$('#loadingImage').hide();
}
