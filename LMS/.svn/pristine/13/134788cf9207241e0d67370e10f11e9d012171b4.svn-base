<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script>
	var reportType = null;
	$(document)
			.ready(
					function() {
						$("#SummaryReportPanel")
								.validate(
										{
											errorClass : "error",
											rules : {
												beneficary_id : {
													required : true,
													maxlength : 15
												},
												present_medical_surgical_history : {
													required : true,
													isEndWithSpace : true,
													maxlength : 5000,
												//notAllowSpecialSymbutpercentageallow : true
												},
												genetic_counseling_notes : {
													required : true,
													isEndWithSpace : true,
													maxlength : 5000,
												//notAllowSpecialSymbutpercentageallow : true
												}
											},
											messages : {

												beneficary_id : {
													required : "Please Enter Beneficary ID",
													maxlength : "Beneficary ID should have maxlength 15 character"
												},
												present_medical_surgical_history : {
													required : "Please Enter Significant Clinical History",
													isEndWithSpace : "Significant Clinical History should not end with space",
													maxlength : "Significant Clinical History should have maxlength 5000 character"
												},
												genetic_counseling_notes : {
													required : "Please Enter Nutrition and Fitness",
													isEndWithSpace : "Nutrition and Fitness should not end with space",
													maxlength : "Nutrition and Fitness should have maxlength 5000 character"
												}
											}

										});
						$("#updateRecord")
								.click(
										function() {
											sendUpdateAction(
													'MedSummaryReportData.htm',
													'update');
											var beneficary_id = $(
													"#beneficary_id").val();
											var data = {
												'beneficiary_id' : beneficary_id
											}
											$
													.ajax({
														type : "POST",
														url : "getDataForMedSummaryReportSmsEmailData.htm",
														data : data,
														dataType : "json",
														success : function(
																response) {
															var barcode_id = response[0]['BARCODE_ID'];
															var contact_no = response[0]['CONTACT_NO'];
															var email_id = response[0]['EMAIL_ID'];
															SendSMSForSummaryReport(
																	barcode_id,
																	contact_no,
																	email_id,
																	beneficary_id);
															SendEmailForSummaryReport(
																	barcode_id,
																	email_id,
																	beneficary_id)

														},
														error : function(
																response) {

														}
													});

										});
					});

	function sendAction(link, action) {
		var form = document.getElementById("#SummaryReportPanel");
		if (!$("#SummaryReportPanel").valid()) {
			form.submit();
		} else {
			var prestr = $("#SummaryReportPanel").serialize();
			var beneficary_id = document.getElementById("beneficary_id").value
					.trim();
			var present_medical_surgical_history = document
					.getElementById("present_medical_surgical_history").value;
			var genetic_counseling_notes = document
					.getElementById("genetic_counseling_notes").value;
			var present_medications = GetAllRowsOfPresentMedications();
			present_medications_json = JSON.stringify(present_medications);

			str = encodeURI("action=" + action + "&beneficary_id="
					+ beneficary_id + "&present_medical_surgical_history="
					+ present_medical_surgical_history
					+ "&genetic_counseling_notes=" + genetic_counseling_notes
					+ "&present_medications=" + present_medications_json);
			$.ajax({
				type : "POST",
				url : "MedSummaryReportData.htm",
				data : str,
				dataType : "json",
				success : function(response) {
					$('#loadingImage').hide();
					$('#loadingImage').hide();
					if (action == "insert") {

						$('#insertRecord').hide();
					} else {

						$('#updateRecord').show();
						alert("Updated Successfully..")
					}
					genartePdfOfMEDSummary(beneficary_id);
					checkPhysicianSendStatus(beneficary_id);
				},
				error : function(response) {
					$('#loadingImage').hide();
					reloadIfSessionTimeout(response);
					if (response.status == 500) {
						$("#actionInfo").text("Action cannot be performed.");
						alert("Action cannot be performed.");
					}
				}
			});
		}
	}

	function sendUpdateAction(link, action) {
		var form = document.getElementById("#SummaryReportPanel");
		if (!$("#SummaryReportPanel").valid()) {
			form.submit();
		} else {
			var prestr = $("#SummaryReportPanel").serialize();
			var beneficary_id = document.getElementById("beneficary_id").value
					.trim();
			var present_medical_surgical_history = document
					.getElementById("present_medical_surgical_history").value;
			var genetic_counseling_notes = document
					.getElementById("genetic_counseling_notes").value;
			var present_medications = GetAllRowsOfPresentMedications();
			present_medications_json = JSON.stringify(present_medications);

			str = encodeURI("action=" + action + "&beneficary_id="
					+ beneficary_id + "&present_medical_surgical_history="
					+ present_medical_surgical_history
					+ "&genetic_counseling_notes=" + genetic_counseling_notes
					+ "&present_medications=" + present_medications_json);
			$.ajax({
				type : "POST",
				url : "MedSummaryReportData.htm",
				data : str,
				dataType : "json",
				success : function(response) {
					$('#loadingImage').hide();
					$('#loadingImage').hide();
					if (action == "insert") {
						$('#insertRecord').hide();
					} else {
						$('#updateRecord').hide();
						alert("Updated Successfully..")
					}
					genartePdfOfMEDSummary(beneficary_id);
					checkPhysicianSendStatus(beneficary_id);
				},
				error : function(response) {
					$('#loadingImage').hide();
					reloadIfSessionTimeout(response);
					if (response.status == 500) {
						$("#actionInfo").text("Action cannot be performed.");
						alert("Action cannot be performed.");
					}
				}
			});
		}
	}

	function GetAllRowsOfPresentMedications() {
		var present_medications = [];
		$('#present_medications tbody tr').each(function(index, value) {
			var row = GetRow(index);
			present_medications.push(row);
		});
		return present_medications;
	}

	function GetRow(rowNum) {
		var row = $('#present_medications tbody tr').eq(rowNum);
		var present_medications = {};
		present_medications.trade_name = row.find('td:eq(0)').text();
		present_medications.generic_name = row.find('td:eq(1)').text();
		return present_medications;
	}

	function Add() {
		var tradeName = $("#trade_name").val();
		var genericName = $("#generic_name").val();

		if (tradeName && genericName) {
			AddRow(tradeName, genericName);
			$("#trade_name").val("");
			$("#generic_name").val("");
		} else {
			alert("Please enter both the trade name and generic name.");
		}
	}

	function edit(button) {

		var $this = $(button);
		$this.closest('TR').find('td:eq(0)').prop('contenteditable', true);
		$this.closest('TR').find('td:eq(1)').prop('contenteditable', true);
		$this.closest('TR').find('td:eq(2)').prop('contenteditable', true);
		$this.closest('TR').find('td:eq(3)').prop('contenteditable', false);
		$this.closest('TR').find('td:eq(4)').prop('contenteditable', false);
	}

	$(function() {
		var present_medications = new Array();
		for (var i = 0; i < present_medications.length; i++) {
			if (typeof (present_medications[i][0]) != 'undefined'
					&& present_medications[i][0] != null
					&& typeof (present_medications[i][1] != 'undefined')
					&& present_medications[i][1] != null) {
				AddRow(present_medications[i][0], present_medications[i][1]);
			}
		}
	});

	function AddRow(trade_name, generic_name) {

		var tBody = $("#present_medications > TBODY")[0];
		row = tBody.insertRow(-1);
		var cell = $(row.insertCell(-1));
		cell.html(trade_name);
		cell = $(row.insertCell(-1));
		cell.html(generic_name);
		cell = $(row.insertCell(-1));

		var btnRemove = $("<input class='family-tbl-btn-remove'/>");
		btnRemove.attr("type", "button");
		btnRemove.attr("onclick", "Remove(this);");
		btnRemove.val("Remove");
		cell.append(btnRemove);
		cell = $(row.insertCell(-1));

		var btnedit = $("<input class='family-tbl-btn'/>");
		btnedit.attr("type", "button");
		btnedit.attr("onclick", "edit(this);");
		btnedit.val("Edit");
		cell.append(btnedit);

	};

	function Remove(button) {
		var row = $(button).closest("TR");
		var relation = $("TD", row).eq(0).html();
		if (confirm("Do you want to delete: " + trade_name + "Details")) {
			var table = $("#present_medications")[0];
			table.deleteRow(row[0].rowIndex);

		}

	};

	function getDataForMEDSummaryReport() {
		var beneficary_id = document.getElementById("beneficary_id").value
				.trim();
		reportType = document.getElementById("ReportStatustype").value;
		brand=document.getElementById("brand").value;
		console.log("brand="+brand);
		document.getElementById("genetic_counseling_notes").contentEditable = "true";
		document.getElementById("present_medical_surgical_history").contentEditable = "true";
		beneficary_id = beneficary_id.trim();
		$.ajax({
			type : 'GET',
			url : 'checkMEDSummaryReportExistence',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {
				var nowDate = new Date();
				var date = nowDate.getFullYear() + '/'
						+ (nowDate.getMonth() + 1) + '/' + nowDate.getDate();
				if (data == "True") {
					getAllsummaryData(beneficary_id);
					genartePdfOfMEDSummary(beneficary_id);
				} else {
					getStaticDataForBeneficiary(beneficary_id);
				}
				getMedReportOnBeneficaryID(beneficary_id);
			},
			error : function(response) {
				alert("OOps something went wrong!!!");
			}
		});
	}

	function checkPhysicianSendStatus(beneficary_id) {
		$.ajax({
			type : 'GET',
			url : 'checkMedPhysicianSendStatus',
			data : {
				beneficary_id : beneficary_id
			},
			async : false,
			cache : false,
			success : function(data) {

				if (data == 'Sent') {

					$('#sendToPhysician').hide();

				} else {

					$('#sendToPhysician').show();
				}

			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});
	}

	function genartePdfOfMEDSummary(beneficary_id) {
		beneficary_id = beneficary_id.trim();
		let printtype = "nonprintable";
		$.ajax({
			type : 'GET',
			url : 'getMedCustSummaryPdfReport',
			data : {
				beneficary_id : beneficary_id,
				printtype : printtype,
				brand : brand
			},
			async : false,
			cache : false,
			success : function(data) {
				$('#loadingImage').hide();
				GetMedSummaryReportfilename(beneficary_id);
			},
			error : function(response) {
				$('#loadingImage').hide();
				alert("Kindly Check your beneficary id");
			}
		});

	}

	function getStaticDataForBeneficiary(beneficary_id) {
		beneficary_id = beneficary_id.trim();
		$
				.ajax({
					type : 'GET',
					url : 'checkGenderForStaticData',
					data : {
						beneficary_id : beneficary_id
					},
					async : false,
					cache : false,
					success : function(response) {
						document.getElementById('genetic_counseling_notes').value = response;
					},
					error : function(response) {
						alert("OOps something went wrong!!!");
					}
				});
	}

	function getAllsummaryData(beneficary_id) {
		beneficary_id = beneficary_id.trim();
		checkPhysicianSendStatus(beneficary_id);
		$('#insertRecord').hide();
		$('#updateRecord').show();
		$
				.ajax({
					type : 'GET',
					url : 'GetMedSummaryAutoData',
					data : {
						beneficary_id : beneficary_id
					},
					async : false,
					cache : false,
					success : function(response) {
						var data = JSON.parse(response);
						var MedSummaryReportDetails = data[0];
						document.getElementById('genetic_counseling_notes').value = MedSummaryReportDetails.GENETIC_COUNSELING_NOTES;
						document
								.getElementById('present_medical_surgical_history').value = MedSummaryReportDetails.MEDICAL_SURGICAL_HISTORY;

						for (var i = 1; i < data.length; i++) {
							var obj = data[i];
							actionForTrade = "update";
							AddRow(obj['TRADE_NAME'], obj['GENERIC_NAME'],
									actionForTrade);
						}
					},
					error : function(response) {
						alert("OOps something went wrong!!!");
					}
				});
	}

	function UpdateSendToPhysician() {
		var beneficary_id = document.getElementById("beneficary_id").value
				.trim();
		$.ajax({
			type : 'GET',
			url : 'SendToPhysicianMedSummary',
			data : {
				beneficary_id : beneficary_id,
				status : "Sent"
			},
			async : false,
			cache : false,
			success : function(data) {
				$('#sendToPhysician').hide();
				alert("Report sucessfully send to Dr. Team next process");
			},
			error : function(response) {
				alert("Somethibg went wrong" + response);

			}
		});
	}
	function getMedReportOnBeneficaryID(beneficary_id) {
		$.ajax({
			type : "GET",
			url : 'getMednawsieSummaryReport',
			data : {
				beneficary_id : beneficary_id,
			},
			async : false,
			cache : false,
			success : function(data) {
				var response = jQuery.parseJSON(data);
				if (response[0].BARCODE_ID != null) {
					$.ajax({
						type : "GET",
						url : 'Reportencrypt',
						data : {
							value : response[0].BARCODE_ID
						},
						async : false,
						cache : false,
						success : function(data) {
							var urlval = "Md?path=" + data + "&reportType="
									+ reportType;
							window.open(urlval);
						},
						error : function(response) {
							alert("Check report path");
						}
					});
				}
			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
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

	function GetMedSummaryReportfilename(beneficary_id) {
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
				$('#MedSummarypdfFrame').show();
				$('#MedSummarypdfFrame').attr("src",
						"readMedSummaryPdf?pdfFileName=" + filename);
				$('#loadingImage').hide();
			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
				$('#loadingImage').hide();

			}
		});

	}

	function SendSMSForSummaryReport(barcodeno, contact_number, email_id,
			beneficary_id) {
		email_id = "NA";

		$.ajax({
			type : "GET",
			url : 'SendSMSForMedSummaryReport',
			data : {
				barcode : barcodeno,
				contact_number : contact_number
			},
			success : function(data) {

				updateStatusForEmailSms(beneficary_id, data, "sms");
				//alert("Sent sms successfully");
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});

	}
	function SendEmailForSummaryReport(barcode, email_id, beneficary_id) {
		/*var version_type = document.getElementById("version_type").value;*/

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

				if (data != " ") {
					data = "Sent";

					updateStatusForEmailSms(beneficary_id, data, "email");
					//alert("Sent email successfully");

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
	function updateStatusForEmailSms(beneficary_id, data, action) {
		$.ajax({
			type : 'GET',
			url : 'UpdateMedSummaryReportSmsEmailSendStatus',
			data : {
				beneficary_id : beneficary_id,
				data : data,
				action : action
			},
			success : function(data) {

			},
			error : function(response) {
				alert("some thing went wrong" + response);
			}
		});
	}
</script>
<style>
.error {
	color: red; /* red */
}

.media-body {
	margin-bottom: 5px
}

.btn.btn-primary.genbtn {
	width: 120px;
	padding: 4px;
	margin-top: 5px;
	margin-right: 5px;
}

#present_medications {
	border: 0;
	margin-top: 13px;
	border-collapse: separate;
}

#present_medications tr th, #HealthHighRiskDiseasetable tr th,
	#HealthMediumRiskDiseasetable tr th, #CovidRiskDiseasetable tr th {
	background: #428bca;
	padding: 5px;
	color: #fff;
	font-size: 14px;
}

#present_medications tr td, #HealthHighRiskDiseasetable tr td,
	#HealthMediumRiskDiseasetable tr td, #CovidRiskDiseasetable tr td {
	padding: 7px;
	border: 1px solid #ccc;
}

#present_medications input {
	width: 100%;
	height: 28px;
	display: inline-block;
	padding: 6px 12px;
	font-size: 14px;
	line-height: 1.428571429;
	color: #555;
	vertical-align: middle;
	background-color: #fff;
	background-image: none;
	border: 1px solid #ccc;
	border-radius: 4px;
	-webkit-box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075);
	box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075);
	-webkit-transition: border-color ease-in-out .15s, box-shadow
		ease-in-out .15s;
	transition: border-color ease-in-out .15s, box-shadow ease-in-out .15s;
}

#present_medications input.family-tbl-btn {
	background: transparent;
	border: 0;
	background-color: #428bca;
	border-color: #357ebd;
	color: #fff;
	padding: 6px 35px;
	border-radius: 5px;
}

#present_medications input:focus, #FamilyHistory select:focus {
	border-color: #66afe9;
	outline: 0;
	-webkit-box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075), 0 0 8px
		rgba(102, 175, 233, 0.6);
	box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075), 0 0 8px
		rgba(102, 175, 233, 0.6);
}

#present_medications input.family-tbl-btn-remove {
	background: #c00c;
	border: 0;
	color: #fff;
	border-radius: 5px;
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

#cal_bmi, #recal_bmi, #submit_bmi {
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
<h4 class="pageHeader">MEDNAWISE Summary Customization</h4>
<div class="mainpanel">

	<form id="SummaryReportPanel" method="GET"">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
				<div class="col-2-12">
					<label for="brand">Brand</label>
					<div class="input-group">
						<span class="input-group-addon"></span>
						<select id="brand" name="brand" class="form-control">
							<option value="">Select Brand</option>
							<option value="gsi">gsi</option>
							<option value="novo">novo</option>
							<option value="avisa">avisa</option>
							<!-- Add more options as needed -->
						</select>
					</div>
				</div>
					<div class="col-6-12 ">
						<label for="beneficary_id">Beneficiary_ID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="beneficary_id"
								type="text" class="form-control"
								placeholder="Enter Beneficiary ID" name="beneficary_id" />
							<!--  onchange="getDataForMEDSummaryReport()" -->
						</div>
					</div>
					<div class="col-2-12">
						<label for="ReportStatustype">Report Type</label>
						<div class="input-group select">
							<select id="ReportStatustype" class="form-control valid"
								name="ReportStatustype">
								<option value="v1">72 Parameter</option>
								<option value="v2" selected>117 Parameter</option>
							</select>
						</div>
					</div class="col-2-12">
					<input type="button" class="btn btn-primary spacing-btn"
						id="GetData" onclick="getDataForMEDSummaryReport();"
						value="Get Report Data">
					<div></div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="present_medical_surgical_history">Present
							Medical & Surgical History : </label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 150px; resize: none;"
								id="present_medical_surgical_history" class="form-control"
								placeholder="Enter present medical and surgical History"
								name="present_medical_surgical_history" maxlength="5000"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="genetic_counseling_notes_add">Genetic
							Counseling notes</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 150px; resize: none;"
								id="genetic_counseling_notes" class="form-control"
								placeholder="Enter Genetics Counseling Notes"
								name="genetic_counseling_notes" maxlength="5000"></textarea>
						</div>
					</div>
				</div>

				<div id="Medications">
					<table id="present_medications" width="95%" cellpadding="0"
						cellspacing="0" border="1">
						<thead>
							<tr>
								<th width="20%">Trade Name</th>
								<th width="20%">Generic Name</th>
								<th width="10%"></th>
								<th width="10%"></th>
							</tr>
						</thead>
						<tbody>
						</tbody>
						<tfoot>
							<tr>
								<td><input type="text" id="trade_name" /></td>
								<td><input type="text" id="generic_name" /></td>
								<td><input type="button" onclick="Add()" value="Add"
									class="family-tbl-btn" /></td>
							</tr>
						</tfoot>
					</table>
				</div>

				<div class="media-body">
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord"
							onclick="sendAction('MedSummaryReportData.htm','insert')"
							value="Save"> <input type="button"
							class="btn btn-primary genbtn" id="updateRecord" value="Update"
							style="display: none;"> <input type="button"
							class="btn btn-primary genbtn" id="sendToPhysician"
							onclick="UpdateSendToPhysician()"
							value="Send to consulting physician"
							style="display: none; width: 238px;">
					</div>
				</div>
			</div>
			<br>
		</div>
	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
	<iframe id="MedSummarypdfFrame" style="display: none" width="1000"
		height="600"></iframe>
</div>


