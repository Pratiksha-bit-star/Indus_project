<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%=context%>/js/genetics/geneticssummaryreport.js"></script>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "BARCODE", "BENEFICARY_ID", "NAME",
			"AGE", "GENDER", "Counselling Recommendations 1","Counselling Recommendations 2","ADDITIONAL REMARKS" ,"SIGNIFICANT CLINICAL HISTORY"  ];
	var data = [ "barcode", "beneficary_id", "name", "age",
			"gender", "nutrition_and_fitness" ,"nutrition_and_fitness_add","addtional_remarks","significant_clinical_history"];
	var version_type="v2";
	     $(document).ready(function()
	 {
	    	 
	 $("#SummaryReportPanel").validate({
	 errorClass: "error",
	 rules: {
		 beneficary_id : {
	 required: true,
	 maxlength: 15
	 },
	 significant_clinical_history : {
	 required: true,
	 isEndWithSpace:true,
	 maxlength: 3000,
	 notAllowSpecialSymbutpercentageallow : true
	 },
	 nutrition_and_fitness : {
	 required: true,
	 isEndWithSpace:true,
	 maxlength: 4000,
	 notAllowSpecialSymbutpercentageallow : true
	 },
	 nutrition_and_fitness2 : {
		 isEndWithSpace:true,
		 maxlength: 4000,
		 notAllowSpecialSymbutpercentageallow : true
		 },
		 additional_remarks : {
			 required: true,
			 isEndWithSpace:true,
			 maxlength: 4000,
			 notAllowSpecialSymbutpercentageallow : true
			 }
	 },
	 messages: {
	
		 beneficary_id : {
	 required : "Please Enter Beneficary ID",
	 maxlength : "Beneficary ID should have maxlength 15 character"
	 },
	 significant_clinical_history : {
	 required : "Please Enter Significant Clinical History",
	 isEndWithSpace : "Significant Clinical History should not end with space",
	 maxlength : "Significant Clinical History should have maxlength 3000 character"
	 },
	 nutrition_and_fitness : {
	 required : "Please Enter Nutrition and Fitness",
	 isEndWithSpace : "Nutrition and Fitness should not end with space",
	 maxlength : "Nutrition and Fitness should have maxlength 4000 character"
	 },
	 nutrition_and_fitness2 : {
		 isEndWithSpace : "Nutrition and Fitness should not end with space",
		 maxlength : "Nutrition and Fitness should have maxlength 4000 character"
		 },
		 additional_remarks : {
			 required : "Please Enter Nutrition and Fitness",
			 isEndWithSpace : "Nutrition and Fitness should not end with space",
			 maxlength : "Nutrition and Fitness should have maxlength 4000 character"
			 }
	 }
	
	 });
	// loadDataIntoMasterTable('GeneCounselingSummaryData','IHP_GENE_COUNS_SUMMARY_MASTER');

	 }); 
	 	function checkPhysicianSendStatus(beneficary_id,version_type){
			var version_type = document.getElementById("version_type").value;
			$.ajax({
				type: 'GET',
				url: 'checkPhysicianSendStatus',
				data: {
					beneficary_id: beneficary_id,
					version_type:version_type
				},
				async: false,
				cache: false,
				success: function (data) {
				
					if(data=='"Sent"'){
						
						$('#sendToPhysician').hide();
					}else{
						$('#sendToPhysician').show();
					}
				},
				error: function (response) {
					alert("some thing went wrong" + response);

				}
			});
		}
	$(function() {
		var familyData = new Array();
		for ( var i = 0; i < familyData.length; i++) {
			if(typeof(familyData[i][0]) != 'undefined' && familyData[i][0] != null && typeof(familyData[i][1] != 'undefined') && familyData[i][1] != null && typeof(familyData[i][2] != 'undefined') && familyData[i][2] != null){
			AddRow(familyData[i][0], familyData[i][1], familyData[i][2]);
			}
		}
	});

	function Add() {
		
		AddRow($("#Relation").val(), $("#Disease").val(),
				$("#Age_at_diagnosis").val());
		$("#Relation").val("");
		$("#Disease").val("");
		$("#Age_at_diagnosis").val("");
			};

	
	 function edit(button){

		var $this = $(button);
		$this.closest('TR').find('td:eq(0)').prop('contenteditable', false);
		$this.closest('TR').find('td:eq(1)').prop('contenteditable', true);
		$this.closest('TR').find('td:eq(2)').prop('contenteditable', true);
		$this.closest('TR').find('td:eq(3)').prop('contenteditable', false);
		$this.closest('TR').find('td:eq(4)').prop('contenteditable', false);
        }
	function AddRow(Relation, Disease, Age_at_diagnosis) {
		if(Relation==='No significant family history'){
			Disease=null;
			Age_at_diagnosis=null;
		}
		if((Relation==='No significant family history')||(Disease.length > 1 && Disease.length<50 && Age_at_diagnosis < 150 )){
			
		var tBody = $("#FamilyHistory > TBODY")[0];
		row = tBody.insertRow(-1);
		var cell = $(row.insertCell(-1));
		cell.html(Relation);
		cell = $(row.insertCell(-1));
		cell.html(Disease);
		cell = $(row.insertCell(-1));
		cell.html(Age_at_diagnosis);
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
		
		}else{
			var errormsg="Please check";
			
			if(Relation.length < 1 || Relation.length > 15){
				errormsg= errormsg +" Relation value";
				alert(errormsg);
			} 
			if(Disease.length <= 1 || Disease.length > 50){
				errormsg= errormsg +" Disease list value";
				alert(errormsg);
			}if(Age_at_diagnosis.length==0 ||Age_at_diagnosis>=150 ){
				
				errormsg= errormsg +" age value";
				alert(errormsg);
			}
		
			
		}
		 
		
	};

	function Remove(button) {
		var row = $(button).closest("TR");
		var relation = $("TD", row).eq(0).html();
		if (confirm("Do you want to delete: " + relation + "Details")) {
			var table = $("#FamilyHistory")[0];
			table.deleteRow(row[0].rowIndex);
		}
	};
	function getDiseaseData(beneficary_id,version_type) {
		$('#HealthHighRiskDiseasetable').show();
		if(version_type=="v1"){
		$('#HealthMediumRiskDiseasetable').show();
		}
		$.ajax({
					type : 'GET',
					url : 'getDiseaseData',
					data : {
						beneficary_id : beneficary_id,
						version_type:version_type
					},
					async : false,
					cache : false,
					success : function(data) {
						var response = jQuery.parseJSON(data);
						if(response.length==0){
							if(version_type!='v2.3'){
							alert("Please check your barcode which is not exist");
							}
							$('#HealthHighRiskDiseasetable').hide();
							$('#HealthMediumRiskDiseasetable').hide();
						}else{
							if(version_type!='v2.3'){
							if(version_type=='v1'){
						$('#HealthHighRiskDiseasetable')
								.append(
										'<tr><th width="15%">Disease</th><th width="30%">Associated Risk Factors</th><th width="30%">Recommended Tests</th><th width="15%">Risk Level</th></tr>');
						$('#HealthMediumRiskDiseasetable')
						.append(
								'<tr><th width="15%">Disease</th><th width="30%">Associated Risk Factors</th><th width="30%">Recommended Tests</th><th width="15%">Risk Level</th></tr>');
							}
							else{
								$('#HealthHighRiskDiseasetable')
								.append(
										'<tr><th width="15%">Disease</th><th width="30%">Associated Risk Factors</th><th width="30%">Recommended Tests</th><th width="15%">Risk Level</th></tr>');
							}
							}
						for ( var i in response) {
							if(version_type=='v1'){
							if(response[i].created_by =='High Risk'){
							$('#HealthHighRiskDiseasetable')
									.append(
											'<tr><td width="30%">'
													+ response[i].disease
													+ '</td><td>'
													+ response[i].associated_risk_factors
													+ '</td><td>'
													+ response[i].survelliance_strategey
													+ '</td><td>'
													+ response[i].created_by
													+ '</td></tr>');
							} 
							if(response[i].created_by =='Medium Risk'){
								$('#HealthMediumRiskDiseasetable')
								.append(
										'<tr><td width="30%">'
												+ response[i].disease
												+ '</td><td>'
												+ response[i].associated_risk_factors
												+ '</td><td>'
												+ response[i].survelliance_strategey
												+ '</td><td>'
												+ response[i].created_by
												+ '</td></tr>');
							}
							}else{
							
								if(response[i].created_by =='High'){
									$('#HealthHighRiskDiseasetable')
											.append(
													'<tr><td width="30%">'
															+ response[i].disease
															+ '</td><td>'
															+ response[i].associated_risk_factors
															+ '</td><td>'
															+ response[i].survelliance_strategey
															+ '</td><td>'
															+ response[i].created_by
															+ '</td></tr>');
									}
								$('#HealthMediumRiskDiseasetable').hide();
							}
						}
						}
					},
					
					error : function(response) {
						alert("Please check your Beneficary ID!!!");
					}
				});
		
	}
	function getDataForSummaryReport() {
		//document.getElementById("FamilyHistory").contentEditable = "true";
		var version_type = document.getElementById("version_type").value;
		var beneficary_id = document.getElementById("beneficary_id").value.trim();
		document.getElementById("HealthHighRiskDiseasetable").contentEditable = "true";
		if(version_type=="v1"){
		document.getElementById("HealthMediumRiskDiseasetable").contentEditable = "true";
		}
		//var beneficary_id = document.getElementById("beneficary_id").value;
		beneficary_id=beneficary_id.trim();
	
	
		
	
		$.ajax({
					type : 'GET',
					url : 'checkSummaryReportExistence',
					data : {
						beneficary_id : beneficary_id,
						version_type : version_type
					},
					async : false,
					cache : false,
					success : function(data) {
					if(data=="True"){
						getAlldataofSummaryReport(beneficary_id,version_type);
					}else{
						getDiseaseData(beneficary_id,version_type);
					}
					getGeneticReportOnBeneficaryID(beneficary_id,version_type);
					},
					error : function(response) {
						alert("OOps something went wrong!!!");

					}
				});
	}
	function getAlldataofSummaryReport(beneficary_id,version_type) {
		checkPhysicianSendStatus(beneficary_id,version_type);
		$('#insertRecord').hide();
		$('#updateRecord').show();
		
		
		if(version_type=="v1"){
		$('#HealthHighRiskDiseasetable').show();
		$('#HealthMediumRiskDiseasetable').show();
		} else if(version_type=="v2"){
			$('#HealthHighRiskDiseasetable').show();
		}else{
			$('#HealthHighRiskDiseasetable').hide();
			$('#HealthMediumRiskDiseasetable').hide();
		}
	
		$.ajax({
					type : 'GET',
					url : 'getAlldataofSummaryReport',
					data : {
						beneficary_id : beneficary_id,
						version_type:version_type
					},
					async : false,
					cache : false,
					success : function(response) {
						var data=JSON.parse(response);
						$('#HealthHighRiskDiseasetable')
						.append(
								'<tr><th width="15%">Disease</th><th width="30%">Associated Risk Factors</th><th width="30%">Recommended Tests</th><th width="15%">Risk Level</th></tr>');
						$('#HealthMediumRiskDiseasetable')
						.append(
								'<tr><th width="15%">Disease</th><th width="30%">Associated Risk Factors</th><th width="30%">Recommended Tests</th><th width="15%">Risk Level</th></tr>');
					

		
	 var objofbasicdata = data[0];
	    for (var key in objofbasicdata){
	    	document.getElementById('significant_clinical_history').value = objofbasicdata['significant_clinical_history'];
	    	document.getElementById('nutrition_and_fitness').value = objofbasicdata['nutrition_and_fitness'];
	    	document.getElementById('additional_remarks').value = objofbasicdata['addtional_remarks'];
	    	document.getElementById('nutrition_and_fitness2').value = objofbasicdata['nutrition_and_fitness_add'];
		  }

	        for (var i = 1; i < data.length; i++){
					  
						  var obj = data[i];
						  if (((typeof(obj['Diseaselist']) != 'undefined') && (obj['Diseaselist'] != null) && (typeof(obj['age_of_relative']) != 'undefined') && (obj['age_of_relative'] != null) && (typeof(obj['Relation']) != 'undefined') && (obj['Relation'] != null))||(obj['Relation']=='No significant family history')){ 
					
							  AddRow(obj['Relation'],obj['Diseaselist'],
									  obj['age_of_relative']);
							 
						  }
						if(version_type=="v1"){
						  if ((typeof(obj['disease']) != 'undefined') && (obj['disease'] != null) && (typeof(obj['associated_risk_factors']) != 'undefined') && (obj['associated_risk_factors'] != null) && (typeof(obj['survelliance_strategey']) != 'undefined') && (obj['survelliance_strategey'] != null)&& (obj['risk_level'] =='High Risk')){
								 $('#HealthHighRiskDiseasetable')
									.append(
											'<tr><td width="30%">'
													+  obj['disease']
													+ '</td><td>'
													+ obj['associated_risk_factors']
													+ '</td><td>'
													+ obj['survelliance_strategey']
													+ '</td><td>'
													+obj['risk_level']
													+ '</td></tr>');
							 } 
				
						   if ((typeof(obj['disease']) != 'undefined') && (obj['disease'] != null) && (typeof(obj['associated_risk_factors']) != 'undefined') && (obj['associated_risk_factors'] != null) && (typeof(obj['survelliance_strategey']) != 'undefined') && (obj['survelliance_strategey'] != null)&& (obj['risk_level'] =='Medium Risk')){
								 $('#HealthMediumRiskDiseasetable')
									.append(
											'<tr><td width="30%">'
													+  obj['disease']
													+ '</td><td>'
													+ obj['associated_risk_factors']
													+ '</td><td>'
													+ obj['survelliance_strategey']
													+ '</td><td>'
													+obj['risk_level']
													+ '</td></tr>');
							 }  
						}else{
							 if ((typeof(obj['disease']) != 'undefined') && (obj['disease'] != null) && (typeof(obj['associated_risk_factors']) != 'undefined') && (obj['associated_risk_factors'] != null) && (typeof(obj['survelliance_strategey']) != 'undefined') && (obj['survelliance_strategey'] != null)&& (obj['risk_level'] =='High')){
								 $('#HealthHighRiskDiseasetable')
									.append(
											'<tr><td width="30%">'
													+  obj['disease']
													+ '</td><td>'
													+ obj['associated_risk_factors']
													+ '</td><td>'
													+ obj['survelliance_strategey']
													+ '</td><td>'
													+obj['risk_level']
													+ '</td></tr>');
							 } 
							 $('#HealthMediumRiskDiseasetable').hide();
						}
	        }
							 
						   
						 
					
					},
					error : function(response) {
						alert("Something went wrong");

					}
				});
	}
	function checkVersion(value) {
		version_type=value.value;
		/* if(value.value=="v1"){
			 $('#nutrition_and_fitness_add').hide();
		}else{
			 $('#nutrition_and_fitness_add').show();
		} */
		
	}
	function UpdateSendToPhysician(){
		var beneficary_id = document.getElementById("beneficary_id").value.trim();
		var version_type = document.getElementById("version_type").value.trim(); 
		$.ajax({
			type: 'GET',
			url: 'SendToPhysician',
			data: {
				beneficary_id: beneficary_id,
				status: "Sent",
				version_type:version_type
			},
			async: false,
			cache: false,
			success: function (data) {
				$('#sendToPhysician').hide();
				alert("Report sucessfully send to Dr. Team next process");
			},
			error: function (response) {
				alert("3someythibg went wrong" + response);

			}
		});
	}
	function getGeneticReportOnBeneficaryID(beneficary_id,version_type) {
             $.ajax({
			type: "GET",
			url: 'getGeneticReportOnBeneficaryID',
			data: {
			
				beneficary_id: beneficary_id,
				version_type:version_type
			},
			async: false,
			cache: false,
			success: function (data) {
				var response = jQuery.parseJSON(data);
				var lang;
				var addon="na";
			if(response[0].ENG_REPORT_LOC!=null){
				lang="E";
			}else if(response[0].MAR_REPORT_LOC!=null){
				lang="M";
			}else{
				lang="H";
			}
			if(response[0].ENG_REPORT_LOC!=null && version_type=="v1" ){
				addon="v2.1";	
			}else if(response[0].ENG_REPORT_LOC!=null && version_type=="v2" ){
				addon="v2.2";	
			}else{
				addon="na";
			}	
			if(response[0].BARCODE!=null){
					$.ajax({
					type: "GET",
					url: 'Reportencrypt',
					data: {
				     value: response[0].BARCODE
					},
					async: false,
					cache: false,
					success: function (data) {
						var urlval="Op?g="+data+"&v="+version_type+"&l="+lang;
						window.open(urlval);
						if(addon!="na"){
							var url="Op?g="+data+"&v="+addon+"&l=E";
							window.open(url);
						}
				        },
					error: function (response) {
						alert("Check report path");
					}
				});
			}
		        },
			error: function (response) {
				alert("Newtwork Issue: Please Try again");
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

#FamilyHistory {
	border: 0;
	margin-top: 13px;
	border-collapse: separate;
}

#FamilyHistory tr th,#HealthHighRiskDiseasetable tr th,#HealthMediumRiskDiseasetable tr th {
	background: #428bca;
	padding: 5px;
	color: #fff;
	font-size: 14px;
}

#FamilyHistory tr td,#HealthHighRiskDiseasetable tr td,#HealthMediumRiskDiseasetable tr td {
	padding: 7px;
	border: 1px solid #ccc;
}

#FamilyHistory input {
    width:100%;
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

#FamilyHistory input:focus,#FamilyHistory select:focus {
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
</style>
<h4 class="pageHeader">Genetics Summary Report Master</h4>
<div class="mainpanel">

	<form id="SummaryReportPanel" method="GET"">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
						<div class="col-2-12">
						Report version
						<div class="input-group">
						<select class="form-control" name="version_type" id="version_type" onchange="checkVersion(this)">
                        <option value="v1">Version 1</option>
                        <option value="v2" >Version 2</option>
                        <option value="v2.3" selected>Version 2.3</option>
                     </select>
		                </div>
					</div>
					<div class="col-6-12 ">
						<label for="beneficary_id">Beneficiary_ID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="beneficary_id"
								type="text" class="form-control"
								placeholder="Enter Beneficiary ID" name="beneficary_id" 
								onchange="getDataForSummaryReport()" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="significant_clinical_history">Significant
							Clinical History</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="significant_clinical_history" class="form-control"
								placeholder="Enter Significant Clinical History"
								name="significant_clinical_history"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="nutrition_and_fitness">Counselling Recommendations 1</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="nutrition_and_fitness" class="form-control"
								placeholder="Enter Nutrition and Fitness"
								name="nutrition_and_fitness"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 " id="nutrition_and_fitness_add">
						<label for="nutrition_and_fitness">Counselling Recommendations 2</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="nutrition_and_fitness2" class="form-control"
								placeholder="Enter Nutrition and Fitness 2"
								name="nutrition_and_fitness2"></textarea>
						</div>
					</div>
					<div class="col-6-12 " >
						<label for="additional_remarks">Additional Remarks</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="additional_remarks" class="form-control"
								placeholder="Enter Additional Remarks" name="additional_remarks"></textarea>
						</div>
					</div>
				</div>
				<div id="Family">
					<table id="FamilyHistory"  width="95%" cellpadding="0" cellspacing="0"
						border="1">
						<thead>
							<tr>
								<th width="15%">Relation</th>
								<th width="45%">Disease</th>
								<th width="10%">Age at Diagnosis yrs</th>
								<th width="10%"></th>
								<th width="10%"></th>
							</tr>
						</thead>
						<tbody>
						</tbody>
						<tfoot>
							<tr>
								<td>
								<select class="form-control" name='Relation' id='Relation'>
								<c:forEach items="${getRelation}" var="getRelation">
									<option  value="${getRelation.relation}">${getRelation.relation}</option>
								</c:forEach>
							</select></td>
								<td><input type="text" id="Disease" /></td>
								<td><input type="text" id="Age_at_diagnosis"/></td>
								<td><input type="button" onclick="Add()" value="Add"
									class="family-tbl-btn" /></td>
										
									
									
							</tr>
						</tfoot>
					</table>
				</div>
				</br>
				</br>
				<div id="HealthHighRiskDisease">
				<table width="95%" border="0" cellspacing="5" cellpadding="5"
						id="HealthHighRiskDiseasetable"
						style="float: center; padding: 5px 5px 5px 5px; display: none;margin-bottom:10px"></table>
				</div>
				<div id="HealthMediumRiskDisease">
				<table width="95%" border="0" cellspacing="5" cellpadding="5"
						id="HealthMediumRiskDiseasetable"
						style="float: center; padding: 5px 5px 5px 5px; display: none;"></table>
				</div>
				<div class="media-body">
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord"
							onclick="sendAction('GeneSummaryReportData.htm','insert')"
							value="Save" >
							<input type="button" class="btn btn-primary genbtn"
							id="updateRecord"
							onclick="sendAction('GeneSummaryReportData.htm','update')"
							value="Update" style="display: none;">
							 <input type="button" class="btn btn-primary genbtn"
							id="sendToPhysician"
							onclick="UpdateSendToPhysician()"
							value="Send to consulting physician" style="display: none;width: 238px;"><!-- <input type="button"
							class="btn btn-primary genbtn" id="updateRecord"
							onclick="sendAction('GeneCounselingSummaryMaster.htm','update')"
							value="Update"> -->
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
</div>


