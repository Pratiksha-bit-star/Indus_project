<%@ include file="../HeaderWithLeftPanel.jsp"%>
//
<script src="<%=context%>/js/genetics/geneticssummaryreportauto.js"></script>
<script src="<%=context%>/js/genetics/summary_revamp.js"></script>

<style>

.checkbox-container {
	display: flex;
	align-items: center;
}

input[type="checkbox"] {
	margin-top: 10px;
	width: 20px;
	height: 20px;
	appearance: none;
	border: 2px solid #007BFF;
	border-radius: 4px;
	cursor: pointer;
	position: relative;
}
input[type="checkbox"]:checked {
	background-color: #007BFF;
}
input[type="checkbox"]:checked::after {
	content: '';
	position: absolute;
	left: 4px;
	top: 2px;
	width: 8px;
	height: 12px;
	border: solid white;
	border-width: 0 2px 2px 0;
	transform: rotate(45deg);
}
label {
	margin-left: 8px;
	font-size: 15px;
	font-family: Arial, sans-serif;
	color: #333;
	cursor: pointer;
}
 .column-health-editable {
    width: 400px;
    height: 150px; 
    border: 1px solid #ccc;
    padding: 15px;
    overflow-wrap: break-word;
    background-color: #f9f9f9;
    overflow-y: auto; 
    box-sizing: border-box; 
}
.arrow-up {
	width: 20px;
	height: 20px;
	background: url("../images/up_arrow.png") no-repeat center center;
	background-size: contain;
}
.uppercase {
	text-transform: uppercase;
}
.column-editable {
	border: 1px solid #ccc;
	padding: 10px;
	min-height: 40px;
    width: 220px; 
    background-color: #f9f9f9;
    overflow-y: auto;
    border: 1px solid #ccc;
    padding: 5px;
    box-sizing: border-box;
}
.regima_column-editable{
border: 1px solid #ccc;
	padding: 10px;
    width: 530px; 
   height: 50px; 
    background-color: #f9f9f9;
    overflow-y: auto;
    border: 1px solid #ccc;
    padding: 5px;
    box-sizing: border-box;
}
.fitness_column-editable {
   border: 1px solid #ccc;
   padding: 10px;
   min-height: 40px;
   width: 400px;
   background-color: #f9f9f9;
   overflow-y: auto; /* Enable vertical scroll */
   max-height: 100px; /* Set the maximum height before scrolling appears */
   padding: 5px;
   box-sizing: border-box;
}

.food-column-editable{
border: 1px solid #ccc;
	padding: 10px;
	min-height: 40px;
    width: 620px; 
    background-color: #f9f9f9;
    overflow-y: auto;
    border: 1px solid #ccc;
    padding: 5px;
    box-sizing: border-box;
}

 #other-input {
        width: 450px;
    }
ul {
  display: block;
  list-style-type: disc;
  margin-top: 1em;
  margin-bottom: 1 em;
  margin-left: 0;
  margin-right: 0;
  padding-left: 40px;
}
li {
	margin-bottom: 5px;
}
.container {
	max-width: 2000px;
	margin: 5px;
	padding: 0px;
}
#BMIFORM {
	background: #ffffff;
	border-radius: 15px;
	padding: 30px;
	box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
	width: 320px;
	font-family: Arial, sans-serif;
	position: relative;
}
h4 {
	text-align: left;
}
.pageheader .row {
	display: flex;
	align-items: center;
}
.col-4-12, .col-6-12, .col-2-12 {
	padding: 5px;
	box-sizing: border-box;
	flex: 1;
}
.col-2-12 {
	flex: 0 0 16.67%;
}
.personal-details {
	display: flex;
	flex-wrap: wrap;
	border: 1px solid #ccc;
	padding: 10px;
	border-radius: 4px;
	background-color: #f0f8ff;
	width: 1300px;
}
.form-group {
	width: 33.33%;
	padding: 5px;
	box-sizing: border-box;
}
label {
	display: block;
	font-weight: bold;
	margin-bottom: 5px;
	text-align: left;
}
input, select {
	width: 100%;
	padding: 8px;
	box-sizing: border-box;
	border: 1px solid #ccc;
	border-radius: 4px;
}
.clinical-history, .family-history, .nutrition-table, .fitness-table,
	.habit-table, .additional_remarks {
	width: 98%;
	border-collapse: collapse;
	margin-bottom: 20px;
	font-family: Arial, sans-serif;		
}
.clinical-history th, .family-history th, .nutrition-table th,
	.fitness-table th, .habit-table th, .additional_remarks th,
	.health-table th {
	background-color: #e085a3 !important;
	color: white !important;
	padding: 10px;
	text-align: left;
	border-bottom: 2px solid #ddd;
}
.family-history td, .nutrition-table td, .habit-table td, .fitness-table td,
	.clinical-history td, .health-table td {
	padding: 10px;
	border-bottom: 1px solid #ddd;
	background-color: #f0f8ff !important;
	
}
.form-control {
	width: 100%;
	padding: 8px;
	border: 1px solid #ccc;
	border-radius: 4px;
	box-sizing: border-box;
	font-size: 14px;
}
.btn-remove {
	padding: 8px 16px;
	background-color: #4CAF50;
	color: white;
	border: none;
	border-radius: 4px;
	cursor: pointer;
	transition: background-color 0.3s;
	font-size: 14px;
}
.btn-remove:hover {
	background-color: #e53935;
}
h4 {
	font-family: Arial, sans-serif;
	color: #333;
	margin-bottom: 15px;
}
.btn {
	padding: 5px 10px;
	margin: 2px;
	cursor: pointer;
}
.btn-add {
	color: white;
	margin-top: -10px;
	margin-left: 1170px;
	background-color: #4CAF50;
	padding: 8px 16px;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}
.btn-add1 {
	color: white;
	margin-top: -10px;
	margin-left: 1170px;
	background-color: #4CAF50;
	padding: 8px 16px;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}
.btn-remove {
	background-color: #f44336;
	color: white;
}
style>.close-sign {
	position: absolute;
	top: 10px;
	right: 10px;
	cursor: pointer;
	font-size: 20px;
	color: red;
}
.close-sign.left {
	right: auto;
	left: 10px;
	color: red;
}
.error {
	color: red;
}
.btn.btn-primary.genbtn {
	width: 120px;
	height: 40px;
	padding: 5px;
	margin-top: 20px;
	margin-right: 5px;
}
#FamilyHistory {
	border: 0;
	margin-top: 13px;
	border-collapse: separate;
}
#FamilyHistory tr th, #HealthHighRiskDiseasetable tr 
	#HealthMediumRiskDiseasetable tr th{
	background: #428bca;
	padding: 5px;
	color: #fff;
	font-size: 14px;
}
#FamilyHistory tr td, #HealthMediumRiskDiseasetable tr td,
	#CovidRiskDiseasetable tr td {
	padding: 7px;
	border: 1px solid #ccc;
}
#HealthHighRiskDiseasetable th {
	background-color: #e085a3 !important;
	color: white !important;
	padding: 5px;
	color: #fff;
	font-size: 14px;
}
#FamilyHistory input {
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
#FamilyHistory input.family-tbl-btn {
	background: transparent;
	border: 0;
	background-color: #428bca;
	border-color: #357ebd;
	color: #fff;
	padding: 6px 35px;
	border-radius: 5px;
}
#FamilyHistory input:focus, #FamilyHistory select:focus {
	border-color: #66afe9;
	outline: 0;
	-webkit-box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075), 0 0 8px
		rgba(102, 175, 233, 0.6);
	box-shadow: inset 0 1px 1px rgba(0, 0, 0, 0.075), 0 0 8px
		rgba(102, 175, 233, 0.6);
}
#FamilyHistory input.family-tbl-btn-remove {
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
	margin-bottom: 5px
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
.d-flex {
	display: flex;
}
.align-items-end {
	align-items: flex-end;
}
.column-textarea {
	width: 150%;
	height: 60px;
	resize: none;
	box-sizing: border-box; textarea { width : 250%;
	height: 150px;
	resize: both;
}
}
h5 {
	margin: 0;
	padding-bottom: 10px;
	font-weight: bold;
}
</style>

<h4 class="pageHeader">Summary Automation</h4>
<div class="mainpanel">
	<form id="SummaryReportPanel" method="GET"">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						<b> Report version</b>
						<div class="input-group">
							<select class="form-control" name="version_type"
								id="version_type" onchange="checkVersion(this)">
								<option value="v2" selected>Version 2</option>
								<option value="v2.2">Version 2.0 + 2.2</option>
								<option value="v2.3">Version 2.3</option>
							</select>
						</div>
					</div>
					<div class="row">
						<div class="col-md-8">
							<label for="beneficary_id">Beneficiary ID</label>
							<div class="input-group">
								<span class="input-group-addon"></span> <input
									id="beneficary_id" type="text" class="form-control"
									placeholder="Enter Beneficiary ID" name="beneficary_id" />
							</div>
						</div>
						<div class="col-md-4">
							<div class="d-flex align-items-end">
								<input type="button" class="btn btn-primary genbtn"
									id="GetDataButton" onclick="getDataForSummaryReport();"
									value="Get Data">
							</div>
						</div>
					</div>
					<br>
					<div class="container">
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
							<div class="form-group" style="display: none">
								<label for="weight">Current Weight (kg):</label> <input
									type="number" id="c_weight" class="form-control"
									placeholder="Enter current weight in KG">
							</div>
							<div class="form-group">
								<label for="bmi">BMI:</label> <input type="text" id="bmi"
									class="form-control" readonly>
							</div>
							<div class="form-group">
								<label for="TargetObjective">Target Objective:</label>
								<textarea id="TargetObjective" class="form-control"></textarea>
							</div>
						</div>
					</div>
					<br>
					<div class="media-body">
						<h4 style="font-family: Arial, sans-serif; color: #333;"
							class="uppercase">
							<b><U>Clinical History</b></U>
						</h4>
						<br>
						<table class="clinical-history"
							style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr style="text-align: left;">
									<th style="padding: 10px; border-bottom: 2px solid #ddd;">Condition</th>
									<th style="padding: 10px; border-bottom: 2px solid #ddd;">Age
										of Onset</th>
									<th style="padding: 10px; border-bottom: 2px solid #ddd;">Treatment
										Details</th>
									<th style="padding: 10px; border-bottom: 2px solid #ddd;">
										Status</th>
									<th style="padding: 10px; border-bottom: 2px solid #ddd;">Actions</th>
								</tr>
							</thead>
							<tbody id="clinical-history-body">
							</tbody>
						</table>
						<button class="btn btn-add" onclick="addClinicalHistoryRow(event)">Add
							New Record</button>
					</div>
					<br>
					<div class="media-body">
						<h4 style="font-family: Arial, sans-serif; color: #333;"
							class="uppercase">
							<b><U>Family History</b></U>
						</h4>
						<br>
						<div class="media-body">
							<table class="family-history"
								style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
								<thead>
									<tr>
										<th>Relationship</th>
										<th>Condition</th>
										<th>Age of Onset</th>
										<th>Treatment Details</th>
										<th>Status</th>
										<th>Actions</th>
									</tr>
								</thead>
								<tbody id="family-history-body">
								</tbody>
							</table>
							<button class="btn btn-add1" onclick="addFamilyHistoryRow(event)">Add
								New Record</button>
						</div>
						<br>
						<div class="media-body">
							<h4 style="font-family: Arial, sans-serif; color: #333;"
								class="uppercase">
								<b><U>Nutrition Section</b></U>
							</h4>
							<br>
							<table class="nutrition-table"
								style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
								<thead>
									<tr>
										<th>Macronutrient Risk</th>
										<th>Macronutrient Benefit</th>
										<th>Micronutrient Risk</th>
										<th>Habits and Allergy</th>
										<th>Nutritional Benefit</th>
									
									</tr>
								</thead>
								<tbody id="nutrition-table-body">
									<tr>
										<td><div class="column-editable" id="macronutrient-rIsk"
												contenteditable="true"></div></td>
										<td><div class="column-editable"
												id="macronutrient_benefit" contenteditable="true"></div></td>
										<td><div class="column-editable" id="micronutrient_risk"
												contenteditable="true"></div></td>
										<td><div class="column-editable" id="habits_and_allergy"
												contenteditable="true"></div></td>
										<td><div class="column-editable" id="nutritional_benefit"
												contenteditable="true"></div></td>
										
									</tr>
								</tbody>
									<table class="nutrition-table"
								style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
								<thead>
									<tr>
										<th> Food Items To consume </th>
										<th>Food Items To Avoid</th>
										
									
									</tr>
								</thead>
								<tbody id="nutrition-table-body">
									<tr>
										<td><div class="food-column-editable" id="food-consume"
												contenteditable="true"></div></td>
										<td><div class="food-column-editable"
												id="food-avoid" contenteditable="true"></div></td>
							</table>
						</div>
						<div class="media-body">
							<h4 style="font-family: Arial, sans-serif; color: #333;"
								class="uppercase">
								<u><b>Micronutrient Proportion</b></u>
							</h4>
							<br> <br>
							<div>
								<table
									style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
									<thead>
										<tr
											style="background-color: #e085a3 !important; color: white !important;">
											<th
												style="text-align: left; padding: 10px; border-bottom: 2px solid #ddd;">Micronutrient</th>
											<th
												style="text-align: left; padding: 10px; border-bottom: 2px solid #ddd;">Current
												Value 1</th>
											<th
												style="text-align: left; padding: 10px; border-bottom: 2px solid #ddd;">Current
												Value 2</th>
											<th
												style="text-align: left; padding: 10px; border-bottom: 2px solid #ddd;">Suggested
												Value 1</th>
											<th
												style="text-align: left; padding: 10px; border-bottom: 2px solid #ddd;">Suggested
												Value 2</th>
										</tr>
									</thead>
									<tbody style="background-color: #f0f8ff;">
										<tr>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;"><b>Carbohydrates</b></td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="carbohydrates_current1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="carbohydrates_current2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="carbohydrates_suggested1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="carbohydrates_suggested2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
										</tr>
										<tr>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;"><b>Proteins</b></td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="proteins_current1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="proteins_current2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="proteins_suggested1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="proteins_suggested2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
										</tr>
										<tr>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;"><b>Fats</b></td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="fats_current1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="fats_current2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="fats_suggested1"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 1">
											</td>
											<td style="padding: 10px; border-bottom: 1px solid #ddd;">
												<input type="text" name="fats_suggested2"
												style="width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;"
												placeholder="Value 2">
											</td>
										</tr>
									</tbody>
								</table>
							</div>
							<br>
							<div class="media-body">
								<h4 style="font-family: Arial, sans-serif; color: #333;"
									class="uppercase">
									<b><u>Current Regime Section</u></b>
								</h4>
								<br>
								<table class="fitness-table"
									style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
									<thead>
										<tr>
											<th>Physical activity profile</th>
											<th>Number of days a week you exercise</th>
											<th>Current Type of Exercises</th>
										</tr>
									</thead>
									<tbody id="current_regime_section">
										<tr>
											<td><select id="physical_activity_profile"
												class="select-dropdown">
													<option value="Sedentary">Sedentary</option>
													<option value="Lightly active">Lightly active</option>
													<option value="Moderately active">Moderately
														active</option>
													<option value="Very active">Very active</option>
													<option value="Super active">Athlete/Highly Active</option>
											</select></td>
											<td>
												<div class="regima_column-editable" id="number_of_days"
													contenteditable="true"></div>
											</td>
											<td>
												<div class="regima_column-editable" id="current_exercises"
													contenteditable="true"></div>
											</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
						<br> <br>
						<div class="media-body">
							<br>
							<h4 style="font-family: Arial, sans-serif; color: #333;"
								class="uppercase">
								<b><u>Fitness Section</u></b>
							</h4>
							<br>
							<table class="fitness-table"
								style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
								<thead>
									<tr>
										<th>Benefits with exercise</th>
										<th>Power vs Endurance</th>
										<th>Recommendations</th>
									</tr>
								</thead>
								<tbody id="fitness-table-body-1">
									<tr>
										<td>
											<div class="fitness_column-editable" id="benefits_with_exe_1"
												contenteditable="true"></div>
										</td>
										<td>
											<div class="fitness_column-editable" id="powervsendurance_1"
												contenteditable="true"></div>
										</td>
										<td>
											<div class="fitness_column-editable" id="recommendations_1"
												contenteditable="true"></div>
										</td>
									</tr>
								</tbody>
							</table>
						</div>
						<table class="fitness-table"
							style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr>
									<th>Fitness Risk</th>
									<th>Fitness Risk Plan</th>
									<th>Suggested Exercise Plan</th>
								</tr>
							</thead>
							<tbody id="fitness-table-body-2">
								<tr>
									<td>
										<div class="fitness_column-editable" id="fitness_risk_2"
											contenteditable="true"></div>
									</td>
									<td>
										<div class="fitness_column-editable" id="fitness_risk_plan_2"
											contenteditable="true"></div>
									</td>
									<td>
										<div class="fitness_column-editable" id="suggested_exercise_plan_2"
											contenteditable="true"></div>
									</td>
								</tr>
							</tbody>
						</table>
               </div>
               <div class="media-body">
						<h4 style="font-family: Arial, sans-serif; color: #333;"
							class="uppercase">
							<br> <b><u>Habit Section</u></b>
						</h4>
						<br>
						<table class="habit-table"
							style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr>
									<th>Traits</th>
									<th>recommendation</th>
								</tr>
							</thead>
							<tbody id="habit-table-body">
							</tbody>
						</table>
					</div>
					<div class="media-body">
						<h4 style="font-family: Arial, sans-serif; color: #333;"
							class="uppercase">
							<br> <b><u>Health Section</u></b>
						</h4>
						<br>
						<table class="health-table"
							style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr>
								<th style="width: 400px;">Disease</th>
									<th></th>
								</tr>
							</thead>
							<tbody id="health-table-body">
							</tbody>
						</table>
						<br>
						<table class="health-table"
							style="width: 98%; border-collapse: collapse; font-family: Arial, sans-serif;">
							<thead>
								<tr>
									<th>Recommended Test</th>
									<th>Consultation</th>
									<th>Package</th>
								</tr>
							</thead>
							<tbody id="health-table-body-2">
								<tr>
									<td class="column-editable">
										<div class="column-health-editable" id="recommended_test"
											contenteditable="false">
											<label class="checkbox-label"> <input type="checkbox"
												class="checkbox-input" name="recommended_tests"
												value="Serum Calcium Level"  onclick="event.stopPropagation()"> <span>Serum Calcium Level</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin D Level"> <span
												class="checkbox-text">Serum Vitamin D Level</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin B12 Level">
												<span class="checkbox-text">Serum Vitamin B12 Level</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin B6 Levels">
												<span class="checkbox-text">Serum Vitamin B6 Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin B9 Levels">
												<span class="checkbox-text">Serum Vitamin B9 Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin E Levels"> <span
												class="checkbox-text">Serum Vitamin E Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin A Levels"> <span
												class="checkbox-text">Serum Vitamin A Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Iron Study"> <span
												class="checkbox-text">Serum Iron Study</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin C Levels"> <span
												class="checkbox-text">Serum Vitamin C Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Vitamin K Levels"> <span
												class="checkbox-text">Serum Vitamin K Levels</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Lipid ProfileLipid Profile"> <span
												class="checkbox-text">Serum Lipid Profile</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Hemogram"> <span
												class="checkbox-text">Hemogram</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="HbA1C"> <span
												class="checkbox-text">HbA1C</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests"
												value="Serum Fasting Sugar and Post Prandial Sugar"> <span
												class="checkbox-text">Serum Fasting Sugar and Post Prandial Sugar</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Serum Thyroid Profile"> <span
												class="checkbox-text">Serum Thyroid Profile</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Omega 3/6 Index"> <span
												class="checkbox-text">Omega 3/6 Index</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input"
												name="recommended_tests" value="Urine R&M"> <span
												class="checkbox-text">Urine R&M</span>
											</label> <label class="checkbox-label"> <input
												type="checkbox" class="checkbox-input" id="other-checkbox"
												name="recommended_tests" value="Others"
												onclick="toggleOtherInput()"> <span
												class="checkbox-text">Others</span>
											</label>
										</div>
										<div id="other-input-container" style="display: none;">
											<input type="text" id="other-input" />
										</div>
									</td>
									<td class="column-health-editable">
										<div class="column-health-editable" id="consultation"
											contenteditable="true"></div>
									</td>
									<td class="column-editable">
    <div class="column-health-editable" id="package" contenteditable="false">
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Optima 2024" >
            <span>Indus Optima 2024</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Prima 2024">
            <span>Indus Prima 2024</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="DNAwise Premium" >
            <span>DNAwise Premium</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="DNAwise">
            <span>DNAwise</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="DNAwise Wellness" >
            <span>DNAwise Wellness</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="MEDNAwise">
            <span>MEDNAwise</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Superia 2024" >
            <span>Indus Superia 2024</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Essentia 2024">
            <span>Indus Essentia 2024</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Vitalia 2024" >
            <span>Indus Vitalia 2024</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Preventia">
            <span>Indus Preventia</span>
        </label>
        <label class="checkbox-label">
            <input type="checkbox" class="checkbox-input" name="package" value="Indus Necessia" >
            <span>Indus Necessia</span>
        </label>
    </div>
</td>
									
								
								</tr>
							</tbody>
						</table>
					</div>
					<div class="media-body">
						<h4 style="font-family: Arial, sans-serif; color: #333;"
							class="uppercase">
							<br> <b><u>Additional Remarks</u></b>
						</h4><br>
						<textarea style="width: 98%; height: 115px; padding-left: 20px;"
							id="additional_remarks" class="form-control"
							placeholder="Enter Additional Remarks" name="additional_remarks"
							maxlength="4000">
                    </textarea>
					</div>
					<div class="media-body">
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
								id="insertRecord"
								onclick="sendAction('NewGeneSummaryReportData.htm','insert'); location.reload();"
								value="Save"> <input type="button"
								class="btn btn-primary genbtn" id="updateRecord"
								onclick="sendAction('NewGeneSummaryReportData.htm','insert'); location.reload();"
								value="Update" style="display: none;">
							<!-- Initially hidden -->
 <!-- <input
							type="button" class="btn btn-primary genbtn" id="sendToPhysician"
							onclick="UpdateSendToPhysician()"
							value="Send to consulting physician"
							style="display: none; width: 238px;"> -->
						<!-- <input type="button"
							class="btn btn-primary genbtn" id="updateRecord"
							onclick="sendAction('GeneCounselingSummaryMaster.htm','update')"
							value="Update"> -->
					</div>
				</div>
			</div>
		</div>
		<br>
</div>
</form>
<!-- BMI FORM -->
<div class="container">
	<form id='BMIFORM'
		style='display: none; background: #ffffff; border-radius: 15px; padding: 30px; box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2); width: 320px; margin: auto; font-family: Arial, sans-serif;'>
		<div class="media">
			<div class="media-body">
				<span id="closeDialog" onclick="Closepopup();" class="close-sign"
					style="font-size: 30px; cursor: pointer; color: #e74c3c; transition: color 0.3s; position: absolute; top: 10px; right: 10px;">&times;</span>
				<h3
					style="text-align: center; margin-bottom: 20px; color: #333; font-size: 22px; font-weight: 600; padding-left: 7 0px;">
					<label style="display: block;"><b>BMI Calculator</b></label>
				</h3>
				<div class="form-group" id="weight_div" style="margin-bottom: 15px;">
					<label for="weight"
						style="font-size: 16px; font-weight: 500; color: #555; width: 100px; display: inline-block;">Weight
						(Kg)</label> <input type="text" class="form-control"
						placeholder="Enter Weight in Kg" name="weight" id="weight"
						style="border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1); padding: 10px; width: 300px; transition: box-shadow 0.3s ease-in-out;"
						onfocus="this.style.boxShadow='0 0 10px rgba(0,123,255,0.5)';"
						onblur="this.style.boxShadow='0 2px 4px rgba(0,0,0,0.1)';" />
				</div>
				<div class="form-group" id="height_div" style="margin-bottom: 25px;">
					<label for="height"
						style="font-size: 16px; font-weight: 500; color: #555; display: inline-block; width: 100px;">Height
						(cm)</label> <input type="text" class="form-control"
						placeholder="Enter Height in cm" name="height" id="height"
						style="border-radius: 8px; border: 1px solid #ddd; box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1); padding: 10px; width: 300px; transition: box-shadow 0.3s ease-in-out;"
						onfocus="this.style.boxShadow='0 0 10px rgba(0,123,255,0.5)';"
						onblur="this.style.boxShadow='0 2px 4px rgba(0,0,0,0.1)';" />
				</div>
				<h4 style="text-align: center; margin-top: 20px; color: #555;">
					<span id="showmessgae"
						style="display: none; font-weight: 500; font-size: 18px;">BMI
						is </span><span id='bmivalue'
						style="display: none; font-weight: 600; font-size: 18px;"></span>
				</h4>
				<div id="bmiResult"
					style="display: none; margin-top: 20px; text-align: center;">
					<span id="bmiText"
						style="font-size: 18px; font-weight: 600; color: #333;"></span>
					<div id="bmiCircle"
						style="width: 40px; height: 40px; border-radius: 50%; display: inline-block; vertical-align: middle; margin-left: 10px;"></div>
				</div>
				<div style="text-align: center; margin-top: 30px;">
					<input type="button" class="btn btn-primary" id="cal_bmi"
						name="cal_bmi" value="Calculate BMI" onclick="CalculateBMI();"
						style="background: linear-gradient(45deg, #007bff, #0056b3); border: none; border-radius: 8px; color: #fff; padding: 12px 25px; cursor: pointer; font-size: 16px; transition: background 0.3s, transform 0.3s;"
						onmouseover="this.style.transform='scale(1.05)';"
						onmouseout="this.style.transform='scale(1)';" /> <input
						type="button" style="display: none;" class="btn btn-primary"
						id="submit_bmi" name="submit_bmi" value="Submit BMI"
						onclick="SubmitBMI();"
						style="background: linear-gradient(45deg, #28a745, #218838); border: none; border-radius: 8px; color: #fff; padding: 12px 25px; cursor: pointer; font-size: 16px; transition: background 0.3s, transform 0.3s;"
						onmouseover="this.style.transform='scale(1.05)';"
						onmouseout="this.style.transform='scale(1)';" /> <input
						type="button" style="display: none;" class="btn btn-primary"
						id="recal_bmi" name="recal_bmi" value="Recalculate BMI"
						onclick="RecalculateBMI();"
						style="background: linear-gradient(45deg, #17a2b8, #138496); border: none; border-radius: 8px; color: #fff; padding: 12px 25px; cursor: pointer; font-size: 16px; transition: background 0.3s, transform 0.3s;"
						onmouseover="this.style.transform='scale(1.05)';"
						onmouseout="this.style.transform='scale(1)';" />
				</div>
			</div>
		</div>
	</form>
</div>
</div>



