<%@ include file="../HeaderWithLeftPanel.jsp"%>

<script src="<%=context%>/js/genetics/skinsleep.js"></script>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>

<script>
	var reportType = "sleep";
	var beneficiaryId = "null";
	var str;
	function checkReportType(value) {
		reportType = value.value;
	}

	function checkAndGetSleepSummaryData() {
		beneficiaryId = document.getElementById("beneficiary_id").value;
		reportType = document.getElementById("report_type").value;

		$.ajax({
			type : 'GET',
			url : 'checkSleepSummaryData',
			data : {
				beneficiaryId : beneficiaryId,
				reportType : reportType
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data === "failure") {
					alert("Dnawise Sleep report not generated!");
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
		var lifestylerecommendations = document
				.getElementById("lifestylerecommendations").value;
		var clinicalHistory = document.getElementById("clinicalHistory").value;
		var familyHistory = document.getElementById("familyHistory").value;
		var chronotype = document.getElementById("chronotype").value;
		var sleeprecommendations = document
				.getElementById("sleeprecommendations").value;
		var dietrecommendations = document
				.getElementById("dietrecommendations").value;
		var generalrecommendations = document
				.getElementById("generalrecommendations").value;
		var conditionsRecommendations = GetAllRowsofConditionsObjects();
		
		conditionsRecommendations_json = JSON
				.stringify(conditionsRecommendations);
		
		str = encodeURI("beneficiaryId=" + beneficiaryId
				+ "&lifestylerecommendations=" + lifestylerecommendations
				+ "&sleeprecommendations=" + sleeprecommendations
				+ "&dietrecommendations=" + dietrecommendations
				+ "&generalrecommendations=" + generalrecommendations
				+ "&conditionsRecommendations_json="
				+ conditionsRecommendations_json + "&chronotype=" + chronotype
				+ "&clinicalHistory=" + clinicalHistory + "&familyHistory="
				+ familyHistory);

		$.ajax({
			type : 'POST',
			url : 'sleepSummaryData',
			data : str,
			dataType : "json",
			async : false,
			cache : false,
			success : function(data) {
				GetSleepSummaryReportfilename(beneficiaryId);
			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});
	}

	function GetSleepSummaryReportfilename(beneficiaryId) {

		$.ajax({
			type : 'POST',
			url : 'GetSleepSummaryReportfilename',
			data : {
				beneficiaryId : beneficiaryId
			},
			async : false,
			cache : false,
			success : function(data) {
				var filename = data;
				$('#SummarypdfFrame').show();
				$('#SummarypdfFrame').attr("src",
						"readSleepSummaryPdf?pdfFileName=" + filename);
				$('#loadingImage').hide();
			},
			error : function(response) {
				alert("Newtwork Issue: Please Try again");
				$('#loadingImage').hide();
			}
		});
	}

	function Add() {
		AddRow($("#conditions").val(), $("#dos").val(), $("#donts").val());
		$("#conditions").val("");
		$("#dos").val("");
		$("#donts").val("");
	}

	function AddRow(conditions, dos, donts) {
		if (conditions.length > 1) {
			var tBody = $("#conditionRecommendations > TBODY")[0];
			row = tBody.insertRow(-1);
			var cell = $(row.insertCell(-1));
			cell.html(conditions);
			cell = $(row.insertCell(-1));
			cell.html(dos);
			cell = $(row.insertCell(-1));
			cell.html(donts);
			cell = $(row.insertCell(-1));
		} else {
			alert("Please select conditions");
		}
	}

	function GetAllRowsofConditionsObjects() {
		var ConditionsObjects = [];

		$('#conditionRecommendations tbody tr').each(function(index, value) {
			var row = GetRow(index);

			ConditionsObjects.push(row);
		});

		return ConditionsObjects;
	}

	function GetRow(rowNum) {
		var row = $('#conditionRecommendations tbody tr').eq(rowNum);

		var ConditionsObjects = {};

		ConditionsObjects.conditions = row.find('td:eq(0)').text();
		ConditionsObjects.dos = row.find('td:eq(1)').text();
		ConditionsObjects.donts = row.find('td:eq(2)').text();

		return ConditionsObjects;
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
	height: 80px;
	font-size: 16px;
	padding: 5px;
	border: 1px solid #ccc;
	border-radius: 5px;
	resize: none;
	box-sizing: border-box;
}
</style>

<h4 class="pageHeader">Genetics Sleep Summary Report</h4>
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
								<option value="sleep" selected>DNAwise Sleep</option>
							</select>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="beneficiary_id">Beneficiary ID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input
								id="beneficiary_id" type="text" class="form-control"
								placeholder="Enter Beneficiary ID" name="beneficiary_id"
								onchange="checkAndGetSleepSummaryData()" />
						</div>
					</div>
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
					<div class="col-3-12">
						<label for="chronotype">Chronotype</label>
						<div class="input-group">
							<select class="form-control" name="chronotype" id="chronotype">
								<option value="Morning">Morning</option>
								<option value="Intermediate">Intermediate</option>
								<option value="Evening">Evening</option>
							</select>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div>
						<table class="col-12-12">
							<thead>
								<tr>
									<th class="col-3-12">Lifestyle Recommendations</th>
									<th class="col-3-12">Sleep Recommendations</th>
									<th class="col-3-12">Diet Recommendations</th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td><textarea id="lifestylerecommendations"
											placeholder="Enter here..."></textarea></td>
									<td><textarea id="sleeprecommendations"
											placeholder="Enter here..."></textarea></td>
									<td><textarea id="dietrecommendations"
											placeholder="Enter here..."></textarea></td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
				<div class="media-body">
					<table class="col-12-12" id="conditionRecommendations">
						<thead>
							<tr>
								<th class="col-2-12">Conditions</th>
								<th class="col-4-12">DO's</th>
								<th class="col-4-12">DONT's</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><select class="form-control" name='conditions'
									id='conditions'>
										<option value="Caffeine Related Insomnia">Caffeine
											Related Insomnia</option>
										<option value="Chronic Obstructive Airway Disease">Chronic
											Obstructive Airway Disease</option>
										<option value="Narcolepsy (Excessive Daytime Sleepiness)">Narcolepsy
											(Excessive Daytime Sleepiness)</option>
										<option value="Nocturnal Sleep Episodes">Nocturnal
											Sleep Episodes</option>
										<option value="Quality of Sleep">Quality of Sleep</option>
										<option value="Restless Leg Syndrome">Restless Leg
											Syndrome</option>
										<option value="Sleep Apnea">Sleep Apnea</option>
										<option value="Snoring">Snoring</option>
										<option value="All Low Risk">All Low Risk</option>
										<option value="All Typical Risk">All Typical Risk</option>
										<option value="No High Risk">No High Risk</option>
										<%-- <c:forEach items="${getRelation}" var="getRelation">
											<option value="${getRelation.relation}">${getRelation.relation}</option>
										</c:forEach> --%>
								</select></td>
								<td><textarea id="dos" placeholder="Enter here..."></textarea>
								<td><textarea id="donts" placeholder="Enter here..."></textarea></td>
								<td><input type="button" onclick="Add()" value="Add" /></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th>General Recommendations</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="generalrecommendations"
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


