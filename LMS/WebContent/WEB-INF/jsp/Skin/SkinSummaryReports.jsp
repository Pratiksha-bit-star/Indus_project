<%@ include file="../HeaderWithLeftPanel.jsp"%>

<script src="<%=context%>/js/genetics/skinsleep.js"></script>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>

<script>
	var reportType = "skin";
	var beneficiaryId = "";
	function checkReportType(value) {
		reportType = value.value;
	}

	function checkDataForSummary() {
		beneficiaryId = document.getElementById("beneficiary_id").value;
		reportType = document.getElementById("report_type").value;

		$.ajax({
			type : 'POST',
			url : 'checkSkinSleepSummaryData',
			data : {
				beneficiaryId : beneficiaryId,
				reportType : reportType
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data === "failure") {
					alert("Dnawise Skin report not generated!");
					window.location.reload();
				}
			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});

	}

	function SaveAndGenerateReport() {
		
		beneficiaryId = document.getElementById("beneficiary_id").value;
		var skinRecommedations = document.getElementById("skinRecommedations").value;
		var clinicalHistory = document.getElementById("clinicalHistory").value;
		var familyHistory = document.getElementById("familyHistory").value;
		var conditions = document.getElementById("conditions").value;
		var dietRecommendations = document
				.getElementById("dietRecommendations").value;
		var lifeStyleRecommendations = document
				.getElementById("lifeStyleRecommendations").value;
		var skinOrSleep = document.getElementById("skinOrSleep").value;
		var generalSkinCare = document.getElementById("generalSkinCare").value;
		var integratedActionPlans = document
				.getElementById("integratedActionPlans").value;
		var additionaRemarks = document.getElementById("additionaRemarks").value;

		$.ajax({
			type : 'POST',
			url : 'skinsleepSummaryData',
			data : {
				beneficiaryId : beneficiaryId,
				reportType : reportType,
				skinRecommedations : skinRecommedations,
				dietRecommendations : dietRecommendations,
				conditions : conditions,
				lifeStyleRecommendations : lifeStyleRecommendations,
				skinOrSleep : skinOrSleep,
				generalSkinCare : generalSkinCare,
				integratedActionPlans : integratedActionPlans,
				additionaRemarks : additionaRemarks,
				clinicalHistory :clinicalHistory,
				familyHistory : familyHistory
			},
			async : false,
			cache : false,
			success : function(data) {
				GetSkinSummaryReportfilename(beneficiaryId, reportType);
			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});
	}
	function GetSkinSummaryReportfilename(beneficaryId, reportType) {

		$.ajax({
			type : 'POST',
			url : 'GetSkinSummaryReportfilename',
			data : {
				beneficiaryId : beneficaryId,
				reportType : reportType
			},
			async : false,
			cache : false,
			success : function(data) {
				var filename = data;
				$('#SummarypdfFrame').show();
				$('#SummarypdfFrame').attr("src",
						"readSummaryPdf?pdfFileName=" + filename);
				$('#loadingImage').hide();
			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
				$('#loadingImage').hide();

			}
		});

	}
</script>



<style>
.close-sign {
	position: absolute;
	top: 10px;
	right: 10px;
	cursor: pointer;
	font-size: 20px;
	color: red; /* Default color for the right position */
}

.close-sign.left {
	right: auto; /* Resetting right position */
	left: 10px; /* Positioning on the left side */
	color: red; /* Red color for the left position */
}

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

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 20px;
}

th, td {
	border: 1px solid black;
	padding: 10px;
	text-align: left;
}

th {
	background-color: #f2f2f2;
	font-size: 15px; /* Increased font size */
	font-weight: bold; /* Make it bold */
	text-align: center; /* Center text */
}

td textarea {
	width: 100%;
	height: 120px;
	font-size: 16px;
	padding: 5px;
	border: 1px solid #ccc;
	border-radius: 5px;
	resize: none;
	box-sizing: border-box;
}
</style>

<h4 class="pageHeader">Genetics Skin Summary Report</h4>
<div class="mainpanel">
	<form id="SkinSleepSummaryReportPanel" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						<label for="beneficiary_id">Report Type</label>
						<div class="input-group">
							<select class="form-control" name="report_type" id="report_type"
								onchange="checkReportType(this)">
								<option value="skin" selected>DNAwise Skin</option>
							</select>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="beneficiary_id">Beneficiary ID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input
								id="beneficiary_id" type="text" class="form-control"
								placeholder="Enter Beneficiary ID" name="beneficiary_id"
								onchange="checkDataForSummary()" />

						</div>
					</div>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th>Skin Recommendations</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="skinRecommedations"
										placeholder="Enter here..."></textarea></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th class="col-3-12">Clinical History</th>
								<th class="col-3-12">Family History</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="clinicalHistory"
										placeholder="Enter here..."></textarea></td>
								<td><textarea id="familyHistory"
										placeholder="Enter here..."></textarea></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<div>
						<table class="col-12-12">
							<thead>
								<tr>
									<th class="col-3-12">Conditions / Chronotype</th>
									<th class="col-3-12">Diet Recommendations</th>
									<th class="col-3-12">Life Style / Consultations</th>
									<th class="col-3-12">Skin / Sleep</th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td><textarea id="conditions" placeholder="Enter here..."></textarea></td>
									<td><textarea id="dietRecommendations"
											placeholder="Enter here..."></textarea></td>
									<td><textarea id="lifeStyleRecommendations"
											placeholder="Enter here..."></textarea></td>
									<td><textarea id="skinOrSleep" placeholder="Enter here..."></textarea></td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th>Additional Remarks</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="additionaRemarks"
										placeholder="Enter here..."></textarea></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th class="col-3-12">General Skin Care</th>
								<th class="col-3-12">Integrated Action Plan for Risk
									Conditions</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="generalSkinCare"
										placeholder="Enter here..."></textarea></td>
								<td><textarea id="integratedActionPlans"
										placeholder="Enter here..."></textarea></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord" onclick="SaveAndGenerateReport()" value="Save">
					</div>
				</div>
			</div>
		</div>
	</form>
	<iframe id="SummarypdfFrame" style="display: none" width="1000"
		height="600"></iframe>
</div>


