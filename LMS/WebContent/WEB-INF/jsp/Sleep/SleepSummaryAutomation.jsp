<%@ include file="../HeaderWithLeftPanel.jsp"%>

<script src="<%=context%>/js/SkinSleep/SleepSummaryAuto.js"></script>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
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

/* .btn-add1 {
	color: white;
	margin-top: 15px;
	margin-left: 1170px;
	background-color: #4CAF50;
	padding: 8px 16px;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}
 */
 .btn-add1 {
    color: white;
    margin-top: 15px;
    background-color: #4CAF50;
    padding: 8px 16px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    float: right; /* 🔄 Use this instead of margin-left */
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
	background-color: #428BCA;
	font-size: 15px; /* Increased font size */
	font-weight: bold; /* Make it bold */
	text-align: center; /* Center text */
	color: white; /* Set font color to white */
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
.col-2-13 {
  margin-right: 20px; /* if you want to shift it left */
}
</style>

<h4 class="pageHeader">Genetics Sleep Summary Automation</h4>
<div class="mainpanel">
	<form id="SkinSleepSummaryReportPanel" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-2-13">
						<label for="beneficiary_id">Report Type</label>
						<div class="input-group">
							<select class="form-control" name="report_type" id="report_type"
								onchange="checkReportType(this)">
								<option value="sleep" selected>DNAwise Sleep</option>
							</select>
						</div>
					</div>
						<div class="col-2-13" >
						<label for="brand">Brand</label>
						<div class="input-group">
							<select class="form-control" name="brand" id="brand">
								<option value="">Select Brand</option>
								<option value="Aqua Medical Laboratories">Aqua Medical Laboratories</option>
								<option value="gsi">GSI</option>
								<option value="novo">NOVO</option>
								<option value="avisa">AVISA</option>
							</select>
						</div>
					</div>
					<div class="col-6-12">
						<label for="beneficiary_id">Beneficiary ID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input
								id="beneficiary_id" type="text" class="form-control"
								placeholder="Enter Beneficiary ID" name="beneficiary_id"
								 />
						</div>
					</div>
					<div class="col-6-13">
						<div class="d-flex align-items-end" style="padding-top: 17px;">
							<input type="button" class="btn btn-primary genbtn"
								id="GetDataButton" value="Get Data"
								onclick="getDataForSleepSummaryReport()" />
						</div>
					</div>




				</div>
				<div class="container" style="display: none;">
					<h4 class="uppercase">
						<b><U>Personal Details</b></U>
					</h4>
					<br>
					<div class="personal-details">
						<div class="form-group">
							<label for="name">Name:</label> <input type="text" id="name"
								class="form-control" readonly>
						</div>
						<div class="form-group">
							<label for="age">Age:</label> <input type="number" id="age"
								class="form-control" readonly>
						</div>
						<div class="form-group">
							<label for="gender">Gender:</label> <input type="text"
								id="gender" class="form-control" readonly>
						</div>


						<div class="form-group">
							<label for="TargetObjective">Target Objective:</label>
							<textarea id="TargetObjective" class="form-control"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<table class="col-12-12">
						<thead>
							<tr>
								<th class="col-3-12">Clinical History</th>
								<!-- <th class="col-3-12">Family History</th> -->
							</tr>
						</thead>
						<tbody>
							<tr>
								<td><textarea id="clinicalHistory"
										placeholder="Enter here..."></textarea></td>
								<!-- td><textarea id="familyHistory"
										placeholder="Enter here..."></textarea></td> -->
							</tr>
						</tbody>
					</table>
				</div>
				<div class="media-body">
					<h4 style="font-family: Arial, sans-serif; color: #333;"
						class="uppercase">
						<b><U>Family History</b></U>
					</h4>
					<br>
					<div class="media-body">
						<table class="family-history"
							style="width: 100%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr>
									<th>Relationship</th>
									<th>Disease</th>
									<th>Age of Onset</th>
									<th>Status</th>
									<th>Actions</th>
								</tr>
							</thead>
							<tbody id="family-history-body">
								<!-- Dynamic rows will be added here -->
							</tbody>
						</table>
						<button class="btn btn-add1" type="button"
							onclick="addFamilyHistoryRow(event)" style="margin-top: 10px;">
							Add New Record</button>
					</div>


					<div class="media-body">
						<div>
							<table class="col-12-12">
								<thead>
									<tr>
										<th class="col-3-12">Chronotype</th>
										<th class="col-3-12">Lifestyle Recommendations</th>
										<th class="col-3-12">Sleep Recommendations</th>
										<th class="col-3-12">Diet Recommendations</th>
									</tr>
								</thead>
								<tbody>
									<tr>
										<td><select class="form-control" name="chronotype"
											id="chronotype" onchange="getMicronutrientByChronotype()">
												<option value="Select">Select</option>
												<option value="Morning">Morning</option>
												<option value="Evening">Evening</option>
												<option value="Intermediate">Intermediate</option>
										</select></td>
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
						<table class="table">

							<thead>
								<tr>
									<th>Condition</th>
									<th>DO's</th>
									<th>DON'Ts</th>
								</tr>
							</thead>
							<tbody id="conditionRows"></tbody>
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
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord"
							onclick="sendAction('SleepSummaryReportData.htm','insert'); <!-- location.reload(); -->"
							value="Save"> <input type="button"
							class="btn btn-primary genbtn" id="updateRecord"
							onclick="sendAction('SleepSummaryReportData.htm','insert');<!--  location.reload(); -->"
							value="Update" style="display: none;">

					</div>
				</div>
				<!-- <div class="media-body">
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord" onclick="SaveAndGenerateReport()" value="Save">
					</div>
				</div> -->
			</div>
		</div>
	</form>
	<iframe id="SummarypdfFrame" style="display: none" width="1000"
		height="600"></iframe>
</div>



