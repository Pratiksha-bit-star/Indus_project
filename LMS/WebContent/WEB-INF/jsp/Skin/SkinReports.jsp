<%@ include file="../HeaderWithLeftPanel.jsp"%>


<%-- <script src="<%= context%>/js/Genetics/MEDNAwiseReports.js"></script>  --%>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	var contact_number = null;
	var email_id = null;
	var barcode = null;
	var path = null;
	var report = null;
	var urlval = null;
	var reportType = "v1";

	function loadSkinData() {
		console.log("insode loadSkinData")
		var barcodeno = document.getElementById("barcodeno").value;
		console.log("barcodeno",barcodeno)
		barcode = barcodeno.trim();
		console.log("barcode=",barcode)
		var language = document.getElementById("ReportStatusLanguage").value;
		console.log("language=",language)
		//reportType = document.getElementById("ReportStatustype").value;
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			dataType : 'json',
			url : 'getSkinReport.htm',
			data : {
				barcodeno : barcode,
				ReportLanguage : language
			},
			async : false,
			success : function(response) {
				
				if (response.length != 0) {
					if (response[0].CONTACT_NO != 'null') {
						contact_number = response[0].CONTACT_NO;
					}
					if (response[0].EMAIL_ID != 'null') {
						email_id = response[0].EMAIL_ID;
					}

					path = response[0].REPORT_LOC;
					//Md =  med report  method is in controller mapped with Md
					if (response[0].BARCODE != null) {
						barcode = response[0].BARCODE;
						Reportencrypt(barcode);
						var pdfFrame = document.getElementById("pdfFrame");
						console.log("pdfFrame="+pdfFrame)
						pdfFrame.style.display = "block";
						$('#pdfFrame').attr(
								"src",
								"Sd?path=" + report + "&reportType="
										+ reportType);
						$('#geneticsreport').hide();
						$('#loadingImage').hide();
					}
				} else {
					alert("Report is Not Generated")
				}
			},
			error : function(response) {
				//alert(response);
				reloadIfSessionTimeout(response);
				$('#loadingImage').hide();
				showErrorText();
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

	function UpdateReportStatus(status) {
		console.log("status="+status)
		var barcodeno = document.getElementById("barcodeno").value;
		var language = document.getElementById("ReportStatusLanguage").value;
		barcode = barcodeno.trim();
		var barcodenoval;
		if (typeof barcodeno !== "undefined") {
			barcode = barcodeno;
		} else {
			barcode = "null"
		}
		if (status == 'Reject') {
			console.log("Reject")
			comment = "New Changes!!!"
			updateStatus(comment, barcode);
			location.reload();
		} else {
			comment = "Okay good!!!";
			updateStatus(comment, barcode);

			if (contact_number) {
				SendSmsForSkinReport(barcode, language, contact_number);
			} else {
				alert("Cell number is not exist");
			}
			if (email_id) {
				SendEmailForSkinReport(barcode, language, email_id, urlval);
			} else {
				alert("Email id is not exist");
			}
		}
	}
	function sendComments() {
	    var comments = document.getElementById("comments").value;
	    var barcodeno = document.getElementById("barcodeno").value;

	    $.ajax({
	        type: "GET",
	        dataType: 'json', // Expect JSON response from backend
	        url: 'UpdateComments.htm', // Ensure the correct URL
	        data: {
	            comments: comments,
	            barcodeno: barcodeno
	        },
	        success: function(response) {
	            if(response === "Success") {
	                alert("Comments added successfully.");
	            } else {
	                alert("There was an issue while adding the comments.");
	            }
	        },
	        error: function(xhr, status, error) {
	            alert("Error: " + error);
	        }
	    });
	}


	function SendSmsForSkinReport(barcode, language, contact_number) {
		Reportencrypt(barcode);
		urlval = report + "&reportType=" + reportType;
		$.ajax({
			type : 'GET',
			url : 'SendSMSForSkinReport',
			data : {
				urlval : urlval,
				contact_number : contact_number
			},
			async : false,
			cache : false,
			success : function(data) {
				alert("SMS sent " + data);
				smsSentUpdate(barcode);
				location.reload();
			},
			error : function(response) {
				alert("Failed to sent SMS");
			}
		});
	}

	function SendEmailForSkinReport(barcodeno, language, email_id, urlval) {
	    urlval = urlval+"&reportType="+reportType;
		$.ajax({
			type : 'GET',
			url : 'sendEmailForSkinReport',
			data : {
				barcodeno : barcodeno,
				langSms : language,
				email_id : email_id,
				urlval : urlval,
				reportType : reportType
			},
			async : false,
			cache : false,
			success : function(data) {
				alert("Email sent " + data)
				emailSentUpdate(barcodeno);
				location.reload();
			},
			error : function(response) {
				alert("Failed to sent email");
			}
		});
	}

	function GetRevisedReports() {
		$.ajax({
			type : 'GET',
			url : 'getRevisedSkinReports',
			data : {
				barcodeno : "0000",
				langSms : "ENGLISH"
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data) {
					alert("Revised Report Barcode No are : " + data);
				} else {
					alert("Revised reports are not available");
				}
			},
			error : function(response) {
				alert("Revised reports are not available");

			}
		});
	}

	function updateStatus(comment, barcode) {
		console.log("comment=",comment)
		console.log("barcode=",barcode)
		$.ajax({
			type : 'GET',
			url : 'updateSkinReportStatus',
			data : {
				comment : comment,
				barcode : barcode
			},
			async : false,
			cache : false,
			success : function(data) {
				 alert("Status updated successfully!");
			},
			error : function(response) {
				alert("Status not updated");
			}
		});
	}

	function smsSentUpdate(barcode) {
		$.ajax({
			type : 'GET',
			url : 'updateSmsSentReportStatus',
			data : {
				barcode : barcode
			},
			async : false,
			cache : false,
			success : function(data) {
			},
			error : function(response) {
				alert("Status not updated");
			}
		});
	}
	function emailSentUpdate(barcode) {
		$.ajax({
			type : 'GET',
			url : 'updateEmailSentReportStatus',
			data : {
				barcode : barcode
			},
			async : false,
			cache : false,
			success : function(data) {
			},
			error : function(response) {
				alert("Status not updated");
			}
		});
	}

	//---------------- This variable defines the table header for the page ------------------------------------------------------------
</script>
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

#pdfRenderer {
	font-size: 5em;
	position: absolute;
	top: 20px;
	left: 20px;
	z-index: 2
}

#pdfFrame {
	margin-top: 65px;
}

.btn.btn-primary.spacing-btn {
	margin-top: 16px;
}

.input-group-addon.no_icon {
	background: transparent;
	border: 0;
}

.input-group.input-group-txt, .input-group.select {
	width: 100%;
}
</style>
<h4 class="pageHeader">Skin Reports</h4>
<div class="mainpanel">
	<form id="medgeneticsreports" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						Barcode Number
						<div class="input-group input-group-txt">
							<input type="text" class="form-control"
								placeholder="Enter Barcode No." name="barcodeno" id="barcodeno"
								maxlength="20" />
						</div>
					</div>
					<div class="col-2-12 ">
						Language
						<div class="input-group select">
							<select id="ReportStatusLanguage" class="form-control valid"
								name="ReportStatusLanguage">
								<option value="English" selected>English</option>
								
							</select>
						</div>
					</div>
					<!-- <div class="col-2-12 ">
						Report Type
						<div class="input-group select">
							<select id="ReportStatustype" class="form-control valid"
								name="ReportStatustype">
								<option value="v1">72 Parameter</option>
								<option value="v2" selected>116 Parameter</option>
							</select>
						</div>
					</div> -->
					<div class="col-4-12">
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="GetData" onclick="loadSkinData();" value="Open Report">
						</div>
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="approved_report" onclick="UpdateReportStatus('Accpet');"
								value="Approved">
						</div>
						<div class="col-12 one-line-div">
							<input type="button" class="btn btn-primary spacing-btn"
								id="rejected_report" onclick="UpdateReportStatus('Reject');"
								value="Rejected">
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>

	<form id="medgeneticsreportform" method="GET">
		<!-- action="./exportGeneticsReports.xls" -->
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12">
						Comments
						<div class="input-group input-group-txt">
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="comments" class="form-control"
								placeholder="Enter your Changes Here" name="comments"
								maxlength="4000"></textarea>
						</div>
					</div>
					<div class="col-6-12">
						<div class="col-3-6" id="showbtn">
							<input type="button" class="btn btn-primary spacing-btn"
								id="SendComments" onclick="sendComments();"
								value="Send Comments">
						</div>
						<div class="col-3-6" id="showbtn">
							<input type="button" class="btn btn-primary spacing-btn"
								id="revisedreport" onclick="GetRevisedReports();"
								value="Revised Report">
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>

	<%-- <img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="<%=context %>/images/loading2.gif"> --%>
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<div id="pdfRenderer"></div>
</div>
