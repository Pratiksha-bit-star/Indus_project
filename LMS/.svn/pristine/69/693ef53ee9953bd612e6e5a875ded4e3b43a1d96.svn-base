
function checkVersion(value) 
{
  version_type=value.value;
}
function Closepopup()
{
  $("#BMIFORM").dialog('close');
}
function CalculateBMI()
{
	var weight = document.getElementById("weight").value;
	var height = document.getElementById("height").value;
	height=height*height/10000;
	bmi=weight/height;
	var bmiText = '';
	var bmiColor = '';
	  if (bmi < 18.5) {
	      bmiColor = '#f39c12';
	      bmiText = 'Underweight';
	          // Yellow
	  } else if (bmi >= 18.5 && bmi < 24.9) {
	      bmiText = 'Normal weight';
	      bmiColor = '#27ae60'; // Green
	  } else {
	      bmiText = 'Overweight';
	      bmiColor = '#e74c3c'; // Red
	  }
      document.getElementById('bmivalue').innerText = bmi.toFixed(2);
	  document.getElementById('showmessgae').style.display = 'inline';
	  document.getElementById('bmivalue').style.display = 'inline';
	  document.getElementById('bmiResult').style.display = 'block';
	  document.getElementById('bmiText').innerText = bmiText;
	  document.getElementById('bmiCircle').style.backgroundColor = bmiColor;
	  $('#weight_div').hide();
   	  $('#height_div').hide();
	  $('#showmessgae').show();
	  $('#bmivalue').show();
	  document.getElementById('bmivalue').innerHTML = bmi;
	  $('#cal_bmi').hide();
	  $('#submit_bmi').show();
	  $('#recal_bmi').show();
}
function RecalculateBMI()
{
		$('#showmessgae').hide();
		$('#bmivalue').hide();
		$('#weight_div').show();
		$('#height_div').show();
		$('#cal_bmi').show();
		$('#recal_bmi').hide();
		$('#submit_bmi').hide();
}
function SubmitBMI() {
    var beneficary_id = document.getElementById("beneficary_id").value.trim();
    var bmiresult = bmi.toFixed(1);
    var version_type = document.getElementById("version_type").value.trim(); 
    
    $("#BMIFORM").dialog('close');

    $.ajax({
        type: 'GET',
        url: 'UpdateBmiAgainstBeneficaryID',
        data: {
            bmiresult: bmiresult,
            beneficary_id: beneficary_id,
            version_type: version_type
        },
        async: false,
        cache: false,
        success: function(data) {
            getPersonalDetails(beneficary_id, version_type);
            getTargetObjectives();
            getBMIRecommendation(beneficary_id);
            getFitnessRiskPlan(beneficary_id);
          },
        error: function(response) {
            // Log the error response to the console
            console.log("AJAX error response:", response);
            
            alert("Something went wrong: " + response);
        }
    });
}

function addClinicalHistoryRow(event) {
  
    event.preventDefault();
    
    var tableBody = document.getElementById("clinical-history-body");
    var newRow = document.createElement("tr");
    newRow.style.backgroundColor = "#f2f2f2";  // Alternate row color

   
    var conditionCell = document.createElement("td");
    var ageOfOnsetCell = document.createElement("td");
    var treatmentDetailsCell = document.createElement("td");
    var statusCell = document.createElement("td");
    var actionsCell = document.createElement("td");

   
    var conditionInput = document.createElement("input");
    conditionInput.setAttribute("type", "text");
    conditionInput.setAttribute("name", "condition");
    conditionInput.setAttribute("class", "form-control");
    conditionInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");

    var ageOfOnsetInput = document.createElement("input");
    ageOfOnsetInput.setAttribute("type", "text");
    ageOfOnsetInput.setAttribute("name", "age_of_onset");
    ageOfOnsetInput.setAttribute("class", "form-control");
    ageOfOnsetInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");

    var treatmentDetailsInput = document.createElement("textarea");
    treatmentDetailsInput.setAttribute("name", "treatment_details");
    treatmentDetailsInput.setAttribute("class", "form-control");
    treatmentDetailsInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc; height: 50px;");

    var statusSelect = document.createElement("select");
    statusSelect.setAttribute("name", "status");
    statusSelect.setAttribute("class", "form-control");
    statusSelect.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");
    
 
    statusSelect.innerHTML = `
        <option value="">Select Status</option>
        <option value="Under Treatment">Under Treatment</option>
        <option value="Consulted but Not taking treatment">Consulted but Not taking treatment</option>
        <option value="Treatment taken">Treatment taken</option>
        <option value="Taking treatment as and when required">Taking treatment as and when required</option>
        <option value="Irregular with treatment">Irregular with treatment</option>
        
    `;

  
    var removeButton = document.createElement("button");
    removeButton.setAttribute("type", "button");
    removeButton.setAttribute("class", "btn btn-remove");
    removeButton.setAttribute("style", "padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;");
    removeButton.innerText = "Remove";
    removeButton.onclick = function () {
        tableBody.removeChild(newRow);
    };

  
    conditionCell.appendChild(conditionInput);
    ageOfOnsetCell.appendChild(ageOfOnsetInput);
    treatmentDetailsCell.appendChild(treatmentDetailsInput);
    statusCell.appendChild(statusSelect);
    actionsCell.appendChild(removeButton);

    newRow.appendChild(conditionCell);
    newRow.appendChild(ageOfOnsetCell);
    newRow.appendChild(treatmentDetailsCell);
    newRow.appendChild(statusCell);
    newRow.appendChild(actionsCell);

    tableBody.appendChild(newRow);
}

function addFamilyHistoryRow(event) {
    event.preventDefault();

    const tableBody = document.getElementById("family-history-body");
    const newRow = document.createElement("tr");
    newRow.style.backgroundColor = "#f2f2f2";  // Set alternate row color

    // Create table cells
    const relationshipCell = document.createElement("td");
    const conditionCell = document.createElement("td");
    const ageOfOnsetCell = document.createElement("td");
    const treatmentDetailsCell = document.createElement("td");
    const statusCell = document.createElement("td");
    const actionsCell = document.createElement("td");

    // Relationship dropdown with options populated via AJAX
    const relationshipSelect = document.createElement("select");
    relationshipSelect.setAttribute("name", "relationship");
    relationshipSelect.setAttribute("class", "form-control");
    relationshipSelect.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");

    const placeholderOption = document.createElement("option");
    placeholderOption.value = "";
    placeholderOption.text = "Select Relationship";
    relationshipSelect.appendChild(placeholderOption);

    const xhr = new XMLHttpRequest();
    xhr.open("GET", "/LMS/Genetics/getAllRelation", true);
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const data = JSON.parse(xhr.responseText);
            relationshipSelect.innerHTML = "";  // Clear existing options
            relationshipSelect.appendChild(placeholderOption);  // Add placeholder

            data.forEach(relation => {
                const option = document.createElement("option");
                option.value = relation;
                option.text = relation;
                relationshipSelect.appendChild(option);
            });
        } else if (xhr.readyState === 4) {
            console.error("Error fetching relations:", xhr.statusText);
        }
    };
    xhr.send();

    // Create input elements for each cell
    const conditionInput = document.createElement("input");
    conditionInput.setAttribute("type", "text");
    conditionInput.setAttribute("name", "condition");
    conditionInput.setAttribute("class", "form-control");
    conditionInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");

    const ageOfOnsetInput = document.createElement("input");
    ageOfOnsetInput.setAttribute("type", "text");
    ageOfOnsetInput.setAttribute("name", "age_of_onset");
    ageOfOnsetInput.setAttribute("class", "form-control");
    ageOfOnsetInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");

    const treatmentDetailsInput = document.createElement("textarea");
    treatmentDetailsInput.setAttribute("name", "treatment_details");
    treatmentDetailsInput.setAttribute("class", "form-control");
    treatmentDetailsInput.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc; height: 50px;");

    // Status dropdown
    const statusSelect = document.createElement("select");
    statusSelect.setAttribute("name", "status");
    statusSelect.setAttribute("class", "form-control");
    statusSelect.setAttribute("style", "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;");
    statusSelect.innerHTML = `
        <option value="">Select Status</option>
        <option value="Under Treatment">Under Treatment</option>
        <option value="Consulted but Not taking treatment">Consulted but Not taking treatment</option>
        <option value="Treatment taken">Treatment taken</option>
        <option value="Taking treatment as and when required">Taking treatment as and when required</option>
        <option value="Irregular with treatment">Irregular with treatment</option>
    `;

    // Remove button
    const removeButton = document.createElement("button");
    removeButton.setAttribute("type", "button");
    removeButton.setAttribute("class", "btn btn-remove");
    removeButton.setAttribute("style", "padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;");
    removeButton.innerText = "Remove";
    removeButton.onclick = function () {
        tableBody.removeChild(newRow);
    };

    // Append elements to their respective cells
    relationshipCell.appendChild(relationshipSelect);
    conditionCell.appendChild(conditionInput);
    ageOfOnsetCell.appendChild(ageOfOnsetInput);
    treatmentDetailsCell.appendChild(treatmentDetailsInput);
    statusCell.appendChild(statusSelect);
    actionsCell.appendChild(removeButton);

    // Append cells to the new row
    newRow.appendChild(relationshipCell);
    newRow.appendChild(conditionCell);
    newRow.appendChild(ageOfOnsetCell);
    newRow.appendChild(treatmentDetailsCell);
    newRow.appendChild(statusCell);
    newRow.appendChild(actionsCell);

    // Add the new row to the table body
    tableBody.appendChild(newRow);
}


function getRecommendation(beneficary_id,version_type)
{
	        document.getElementById("nutrition_and_fitness").value='';
			$.ajax({
			type : 'GET',
			url : 'getRecommendation',
			data : {
				beneficary_id : beneficary_id,
				version_type:version_type
			},
			async : false,
			cache : false,
			success : function(data) {
				var response = jQuery.parseJSON(data);
				var rec1=[];
				var rec2=[];
				for(i=0;i<response.length;i++){
					if(i<14){
					 rec1 = rec1.concat(response[i].recommendation);
					}else{
					 rec2 = rec2.concat(response[i].recommendation);
					}
				
			}
			document.getElementById("nutrition_and_fitness").value=rec1.join('\n');
			document.getElementById("nutrition_and_fitness2").value=rec2.join('\n');
		   },
		     error : function(response) {
				alert("Please check your Beneficary ID!!!");
			}
		}); 
}
function GetSummaryReportfilename(beneficary_id,version_type)
{
		      $('#loadingImage').show();
			      $.ajax({
			            type: 'GET',
			            url: 'GetSummaryReportfilename',
			            data: {
			                  beneficary_id: beneficary_id,
			                  version_type:version_type
			                  
			            },
			            async: false,
			            cache: false,
			            success: function (data) {
			              filename= data;
			              $('#SummarypdfFrame').show();
			                  $('#SummarypdfFrame').attr("src", "readSummaryPdf?pdfFileName="+filename);
			                  $('#loadingImage').hide();
			            },
			            error: function (response) {
			                  alert("Newtwork Issue: Please Try again");
			                  $('#loadingImage').hide();

			            }
	});
}
function getAlldataofSummaryReportNonAdult(beneficary_id,version_type)
{
			checkPhysicianSendStatus(beneficary_id,version_type);
			$('#insertRecord').show();
			$('#updateRecord').hide();
			$('#HealthHighRiskDiseasetable').show();
			if(version_type=="v1"){
			$('#HealthMediumRiskDiseasetable').show();
			}
			if(version_type=="v2.2"){
				$('#CovidRiskDiseasetable').show();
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
						
							$('#CovidRiskDiseasetable')
							.append(
									'<tr><th width="15%">Parameter</th><th width="30%">Possible Outcome</th><th width="30%">Recommendation</th><th width="15%">Code</th></tr>');
						
			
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
								 if ((typeof(obj['disease']) != 'undefined') && (obj['disease'] != null) && (typeof(obj['associated_risk_factors']) != 'undefined') && (obj['associated_risk_factors'] != null) && (typeof(obj['survelliance_strategey']) != 'undefined') && (obj['survelliance_strategey'] != null)&& (obj['risk_level'] =='High') &&  (obj['disease'] !='Susceptibility to COVID-19')){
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
								 if ((typeof(obj['disease']) != 'undefined') && (obj['disease'] != null) && (typeof(obj['associated_risk_factors']) != 'undefined') && (obj['associated_risk_factors'] != null) && (typeof(obj['survelliance_strategey']) != 'undefined') && (obj['survelliance_strategey'] != null)&& (obj['disease'] =='Susceptibility to COVID-19')){
									 $('#CovidRiskDiseasetable')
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

function getDataForSummaryReport() {
    const versionType = document.getElementById("version_type").value;
    const beneficiaryId = document.getElementById("beneficary_id").value.trim();
    
    if (versionType === "v1") {
        document.getElementById("HealthMediumRiskDiseasetable").contentEditable = "true";
    }

    $.ajax({
        type: 'GET',
        url: 'checkSummaryReportExistence',
        data: {
            beneficary_id: beneficiaryId,
            version_type: versionType
        },
        cache: false,
        success: function(data) {
            if (data === "True") {
                $("#updateRecord").show(); 
                $("#insertRecord").hide();  
            } else {
                $("#updateRecord").hide();  
                $("#insertRecord").show();   
            }
            fetchAgeCategoryAndDetails(beneficiaryId, versionType);
        },
        error: function(response) {
            alert("Oops, something went wrong while checking summary report existence!");
            console.error(response);
        }
    });
}

function fetchAgeCategoryAndDetails(beneficiaryId, versionType) {
    $.ajax({
        type: 'GET',
        url: 'checkAgeCategory',
        data: {
            beneficary_id: beneficiaryId,
            version_type: versionType
        },
        cache: false,
        success: function(ageCategory) {
            if (ageCategory === "adult") {
                $("#BMIFORM").dialog();
            }
            fetchAdditionalDetails(beneficiaryId, versionType);
        },
        error: function(response) {
            alert("Oops, something went wrong while checking age category!");
            console.error(response);
        }
    });
}

function fetchAdditionalDetails(beneficiaryId, versionType) {
    getPersonalDetails(beneficiaryId, versionType);
    fetchMacronutrientRiskOutcomes(beneficiaryId);
    getHabitData();
    getFitnessBenefitsDetails();
    getFitnessPowerDetails();
    getFitnessRiskDetails();
    getDiseaseDetails(beneficiaryId, versionType);  
    getAddtionalRemark(beneficiaryId, versionType);
    getGeneticReportOnBeneficaryID(beneficiaryId, versionType);
}


function getAddtionalRemark(beneficary_id,version_type) {
	
	$.ajax({
		type : 'GET',
		url : 'getAddtionalRemark',
		data : {
			beneficary_id : beneficary_id,
			version_type:version_type
		},
		async : false,
		cache : false,
		success : function(data) {
			var response = jQuery.parseJSON(data);
			
	
			document.getElementById("additional_remarks").innerHTML=response[0].addtional_remarks;
		},
		
		error : function(response) {
			alert("Please check your Beneficary ID!!!");
		}
	});
}

function sendAction(link, action) {
    var form = document.getElementById("SummaryReportPanel");
    if (!$("#SummaryReportPanel").valid()) {
        form.submit();
    } else {
       
        var beneficary_id = document.getElementById("beneficary_id").value.trim();
        var version_type = document.getElementById("version_type").value;
        var additional_remarks = document.getElementById("additional_remarks").value;

     
        var personalData = gatherPersonalDetails();
        var ClinicalHistoryObjects = GetAllRowsofClinicalHistoryObjects();
        var FamilyObjects = GetAllRowsofFamilyObjects();
        var NutritionObjects = GetAllRowsofMicronutrientObjects();
        var nutritionData = GetAllRowsofNutritionObjects();
        var habitData = GetAllRowsofHabitObjects();
        var fitnessData=GetAllRowsofFitnessObjects();
        var healthData = getHealthData();
     
        /*console.log("personalData=" + JSON.stringify(FamilyObjects));
        console.log("FamilyObjects=" + JSON.stringify(FamilyObjects));
        console.log("ClinicalHistoryObjects=" + JSON.stringify(ClinicalHistoryObjects));
        console.log("NutritionObjects=" + JSON.stringify(NutritionObjects));
        console.log("nutritionData=" + JSON.stringify(nutritionData));
        console.log("habitData=" + JSON.stringify(habitData));
        console.log("fitnessData=" + JSON.stringify(fitnessData));
        console.log("healthData=" + JSON.stringify(healthData));
        console.log("FamilyObjects JSON: " + JSON.stringify(FamilyObjects));
        console.log("ClinicalHistoryObjects JSON: " + JSON.stringify(ClinicalHistoryObjects));*/
       // console.log("HabitObjects=" + JSON.stringify(HabitObjects));
        var formData = {
            action: action,
            beneficary_id: beneficary_id,
            version_type: version_type,
            personalData :  JSON.stringify(personalData),
            ClinicalHistoryObjects: JSON.stringify(ClinicalHistoryObjects),
            FamilyObjects: JSON.stringify(FamilyObjects),
            NutritionObjects: JSON.stringify(NutritionObjects),
            nutritionData: JSON.stringify(nutritionData),
            habitData: JSON.stringify(habitData),
            fitnessData: JSON.stringify(fitnessData),
            healthData:JSON.stringify(healthData),
            
           
            additional_remarks: additional_remarks
            
        };
       
        $.ajax({
            type: "POST",
            url: "NewGeneSummaryReportData.htm",
            data: $.param(formData),
            dataType: "json",
            success: function(response) {
                $('#loadingImage').hide();
              
                if (action === "insert") {
                    $('#insertRecord').hide();
                } else {
                    $('#updateRecord').hide();
                }
                location.reload();
            },
            error: function(response) {
                $('#loadingImage').hide();
            
                reloadIfSessionTimeout(response);
                if (response.status === 500) {
                    $("#actionInfo").text("Action cannot be performed.");
                    alert("Action cannot be performed.");
                }
            }
        });
    }
}



function GetAllRowsofFamilyObjects() {
    var FamilyObjects = [];

    $('#family-history-body tr').each(function (index, value) {
        var row = GetFamilyRow(index);
        FamilyObjects.push(row);
    });

    return FamilyObjects;
}

function GetFamilyRow(rowNum) {
    var row = $('#family-history-body tr').eq(rowNum);

    var FamilyObject = {};

  
    FamilyObject.Relation = row.find('select[name="relationship"]').val();
    FamilyObject.Condition = row.find('input[name="condition"]').val();
    FamilyObject.AgeOfOnset = row.find('input[name="age_of_onset"]').val();
    FamilyObject.TreatmentDetails = row.find('input[name="treatment_details"]').val();
    FamilyObject.Status = row.find('select[name="status"]').val();

    return FamilyObject;
}

function GetAllRowsofClinicalHistoryObjects() {
    var ClinicalHistoryObjects = [];

    $('#clinical-history-body tr').each(function (index, value) {
        var row = GetClinicalHistoryRow(index);
        ClinicalHistoryObjects.push(row);
    });

    return ClinicalHistoryObjects;
}
function GetClinicalHistoryRow(rowNum) {
    var row = $('#clinical-history-body tr').eq(rowNum);

    var ClinicalHistoryObject = {};

   
    ClinicalHistoryObject.Condition = row.find('input[name="condition"]').val();
    ClinicalHistoryObject.AgeOfOnset = row.find('input[name="age_of_onset"]').val();
    ClinicalHistoryObject.TreatmentDetails = row.find('textarea[name="treatment_details"]').val();
    ClinicalHistoryObject.Status = row.find('select[name="status"]').val();

    return ClinicalHistoryObject;
}


function getPersonalDetails(beneficiary_id, version_type) {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getPersonalDetails',
        data: {
            beneficary_id: beneficiary_id,
            version_type: version_type
        },
        dataType: 'json', 
        success: function(response) {
            if (response && response.length > 0) {
                var data = response[0];      
                document.getElementById("name").value = data.name || '';
                document.getElementById("age").value = data.age || '';
                document.getElementById("gender").value = data.gender || '';
                document.getElementById("bmi").value = data.bmi || '';
            } else {
                console.error('No data returned or data is not in expected format.');
                alert("No personal details found for the given Beneficiary ID.");
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching personal details:', error);
            alert("An error occurred while fetching personal details. Please check your Beneficiary ID.");
        }
    });
}

function getFitnessDetails() {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getFitnessDetails',
        dataType: 'json',
        success: function(response) {
            const fitnessriskObjectives = response;
            const fitnessriskObjectiveTextarea = $('#fitness_risk');
            if (fitnessriskObjectives.length > 0) {   
                const objectivesText = fitnessriskObjectives.join('\n');
                fitnessriskObjectiveTextarea.val(objectivesText);
            } else {
            	fitnessriskObjectiveTextarea.val('No target objectives available.');
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching target objectives:', error);
            alert('An error occurred while fetching target objectives.');
        }
    });
}
function getTargetObjectives() {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getTargetObjective',
        dataType: 'json',
        success: function(response) {
            const targetObjectives = response;

            const targetObjectiveTextarea = $('#TargetObjective');

            if (targetObjectives.length > 0) {
                const objectivesText = targetObjectives.join('\n');
                targetObjectiveTextarea.val(objectivesText);
            } else {
                targetObjectiveTextarea.val('No target objectives available.');
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching target objectives:', error);
            alert('An error occurred while fetching target objectives.');
        }
    });
}
function getHabitData() {
    const api1 = $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getPossibleOutcomeByTraits1',
        dataType: 'json'
    });

    const api2 = $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getPossibleOutcomeByTraits2', 
        dataType: 'json'
    });

    const api3 = $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getPossibleOutcomeByTraits3', 
        dataType: 'json'
    });

    $.when(api1, api2, api3).done(function(response1, response2, response3) {
        

        populateHabitTable(response1[0], response2[0], response3[0]);
        
    }).fail(function(xhr, status, error) {
        console.error('Error in one of the API calls:', error);
        alert('An error occurred while fetching data.');
    });
}

function populateHabitTable(data1, data2, data3) {
    const habitTableBody = $('#habit-table-body');
    habitTableBody.empty(); 

    const allData = [...data1, ...data2, ...data3];

    if (allData && allData.length > 0) {
        allData.forEach(item => {
            const newRow = `
                <tr>
                    <td>${item.possible_outcome}</td>
                    <td>${item.bmi_normal}</td>
                </tr>
            `;
            habitTableBody.append(newRow);
        });
    } else {
        habitTableBody.append('<tr><td colspan="2">No data available.</td></tr>');
    }
}

function GetAllRowsofMicronutrientObjects() {
    var nutritionData = [];
    function gatherData() {
       
        var rows = $('table tbody tr');
        var sectionData = [];

        rows.each(function() {
          
            if ($(this).find('th').length > 0) return;

            
            var micronutrient = $(this).find('td:nth-child(1) b').text();
            
            if (["Carbohydrates", "Proteins", "Fats"].includes(micronutrient)) {
                var currentValue1 = $(this).find('input[name*="_current1"]').val() || ''; 
                var currentValue2 = $(this).find('input[name*="_current2"]').val() || ''; 
                var suggestedValue1 = $(this).find('input[name*="_suggested1"]').val() || ''; 
                var suggestedValue2 = $(this).find('input[name*="_suggested2"]').val() || ''; 

              
                sectionData.push({
                    "micronutrient": micronutrient,
                    "currentValues": {
                        "value1": currentValue1,
                        "value2": currentValue2
                    },
                    "suggestedValues": {
                        "value1": suggestedValue1,
                        "value2": suggestedValue2
                    }
                });
            }
        });
        return sectionData;
    }

    nutritionData = gatherData();
    return nutritionData;
}
document.addEventListener('DOMContentLoaded', function() {
    const getDataButton = document.getElementById('getData');
    if (getDataButton) {
        getDataButton.addEventListener('click', function() {
            var NutritionObjects = GetAllRowsofMicronutrientObjects();
        });
    }
});

function getDiseaseDetails(beneficiary_id, version_type) {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getDiseaseData',
        data: {
            beneficary_id: beneficiary_id,
            version_type: version_type
        },
        dataType: 'json', 
        success: function(response) {
           
            var tbody = document.getElementById("health-table-body");
            tbody.innerHTML = '';

            if (response && response.length > 0) {
                response.forEach(function(data) {
                  
                    var row = document.createElement("tr");

                
                    var diseaseCell = document.createElement("td");
                    var diseaseDiv = document.createElement("div");
                    diseaseDiv.className = "column-editable";
                    diseaseDiv.textContent = data.disease || '';
                    diseaseCell.appendChild(diseaseDiv);
                    row.appendChild(diseaseCell);

                    var recommendationsCell = document.createElement("td");
                    var arrowDiv = document.createElement("div");
                    arrowDiv.className = "arrow-up"; 
                    recommendationsCell.appendChild(arrowDiv);
                    row.appendChild(recommendationsCell);

                    tbody.appendChild(row);
                });
            } else {
                console.error('No data returned or data is not in expected format.');
                alert("No personal details found for the given Beneficiary ID.");
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching personal details:', error);
            alert("An error occurred while fetching personal details. Please check your Beneficiary ID.");
        }
    });
}

let combinedBenefitsResponse = '';

function getFitnessBenefitsDetails() {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getFitnessBenefitsDetails',
        dataType: 'json',
        success: function(response) {
            const benefitsWithExercise = response;
            const benefitsDiv = $('#benefits_with_exercise');

            if (benefitsWithExercise.length > 0) {
                const allBenefits = benefitsWithExercise.join(', ');
                benefitsDiv.html(allBenefits); 

                if (benefitsWithExercise.some(benefit => benefit.includes("Blood Pressure response to Exercise"))) {
                	callBenefitsApi('1');
                }

                if (benefitsWithExercise.some(benefit => benefit.includes("HDL cholesterol levels with exercise"))) {
                	callBenefitsApi('2');
                }

                if (benefitsWithExercise.some(benefit => benefit.includes("Insulin Sensitivity with exercise"))) {
                	callBenefitsApi('3');
                }

                if (benefitsWithExercise.some(benefit => benefit.includes("Weight loss or Gain with Exercise"))) {
                	callBenefitsApi('4');
                }
            } else {
                benefitsDiv.html('No target objectives available.');
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching benefits_with_exercise:', error);
            alert('An error occurred while fetching benefits with exercise.');
        }
    });
}

function callBenefitsApi(type) {
    $.ajax({
        type: 'GET',
        url: `/LMS/Genetics/getFitnessDetailsByBenefits?type=${type}`,
        dataType: 'json',
        success: function(data) {

            if (Array.isArray(data) && data.length > 0) {
                const firstValue = data[0]; 
                combinedBenefitsResponse += firstValue + '<br>'; 
                $("#benefits_with_exe_1").html(combinedBenefitsResponse); 
            } else {
                console.error("Unexpected data format or insufficient data length. Data received:", data);
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching fitness details by benefits:', error);
            alert('An error occurred while fetching fitness details by benefits.');
        }
    });
}

function getFitnessPowerDetails() {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getFitnessPowerDetails',
        dataType: 'json',
        success: function(response) {
            const power_vs_endurance = response;
            const benefitsDiv = $('#power_vs_endurance');

            if (power_vs_endurance.length > 0) {
                const allBenefits = power_vs_endurance.join(', ');
                benefitsDiv.html(allBenefits); // Display all benefits

                if (power_vs_endurance.some(benefit => benefit.includes("Achilles Tendenopathy"))) {
                    callPowerApi('1');
                }
                if (power_vs_endurance.some(benefit => benefit.includes("HandGrip Strength"))) {
                    callPowerApi('2');
                }
                if (power_vs_endurance.some(benefit => benefit.includes("Aerobic capacity"))) {
                    callPowerApi('3');
                }
                if (power_vs_endurance.some(benefit => benefit.includes("Endurance"))) { // Fixed typo
                    callPowerApi('4');
                }
                if (power_vs_endurance.some(benefit => benefit.includes("Power"))) {
                    callPowerApi('5');
                }
            } else {
                benefitsDiv.html('No target objectives available.');
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching benefits_with_exercise:', error);
            alert('An error occurred while fetching benefits with exercise.');
        }
    });
}

let combinedPowerResponse = '';


function callPowerApi(type) {
    $.ajax({
        type: 'GET',
        url: `/LMS/Genetics/getFitnessDetailsByPower_Vs_Endurance?type=${type}`,
        dataType: 'json',
        success: function(data) {

            if (Array.isArray(data) && data.length > 0) {
                const firstValue = data[0];
                combinedPowerResponse += firstValue + '<br>';
                $("#powervsendurance_1").html(combinedPowerResponse); 
            } else {
                console.error("Unexpected data format or insufficient data length. Data received:", data);
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching fitness details by benefits:', error);
            alert('An error occurred while fetching fitness details by benefits.');
        }
    });
}

function getFitnessRiskDetails() {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getFitnessRiskDetails',
        dataType: 'json',
        success: function(response) {
            
            const fitnessriskdetails = response;

          
            const fitnessriskdetailsDiv = $('#fitness_risk_2');

            if (fitnessriskdetails.length > 0) {
            
                const objectivesText = fitnessriskdetails.join('<br>'); 
                fitnessriskdetailsDiv.html(objectivesText);
            } else {
                fitnessriskdetailsDiv.html('No fitness risk available.');
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching fitness risk:', error);
            alert('An error occurred while fetching fitness risk.');
        }
    });
}

function gatherPersonalDetails() {
    const personalDetails = {
        name: document.getElementById('name').value.trim() || '',
        age: document.getElementById('age').value.trim() || '',
        gender: document.getElementById('gender').value.trim() || '',
        currentWeight: document.getElementById('c_weight').value.trim() || '',
        bmi: document.getElementById('bmi').value.trim() || '',
        targetObjective: document.getElementById('TargetObjective').value.trim() || ''
    };
    return personalDetails;
}
document.addEventListener('DOMContentLoaded', function() {
    const getPersonalDataButton = document.getElementById('getPersonalData');
    if (getPersonalDataButton) {
        getPersonalDataButton.addEventListener('click', function() {
            var personalData = gatherPersonalDetails();
        });
    }
});
function fetchMacronutrientRiskOutcomes(beneficary_id) {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/getTraitsAndOutcomes',
        data: { beneficary_id: beneficary_id },
        success: function(response) {
            if (typeof response === 'string') {
                response = JSON.parse(response);
            }
            $('#macronutrient-rIsk, #macronutrient_benefit, #micronutrient_risk, #habits_and_allergy, #nutritional_benefit, #food_items').empty();

            const nutritionData = {
                macronutrientRisk: [],
                macronutrientBenefit: [],
                micronutrientRisk: [],
                habitsAndAllergy: [],
                nutritionalBenefit: [],
                foodItems: []  
            };

            function createBulletList(outcomes, selector) {
                let listHtml = "<ul'>";
                outcomes.forEach(function(outcome) {
                    listHtml += `<li>${outcome}</li>`;
                });
                listHtml += "</ul>";
                $(selector).append(listHtml);
            }

            if (Array.isArray(response.possibleOutcomes1) && response.possibleOutcomes1.length > 0) {
                createBulletList(response.possibleOutcomes1, '#macronutrient-rIsk');
                nutritionData.macronutrientRisk.push(...response.possibleOutcomes1);
            } else {
                $('#macronutrient-rIsk').text("NA");
            }

            if (Array.isArray(response.possibleOutcomes2) && response.possibleOutcomes2.length > 0) {
                createBulletList(response.possibleOutcomes2, '#macronutrient_benefit');
                nutritionData.macronutrientBenefit.push(...response.possibleOutcomes2);
            } else {
                $('#macronutrient_benefit').text("NA");
            }

            if (Array.isArray(response.possibleOutcomes3) && response.possibleOutcomes3.length > 0) {
                createBulletList(response.possibleOutcomes3, '#micronutrient_risk');
                nutritionData.micronutrientRisk.push(...response.possibleOutcomes3);
            } else {
                $('#micronutrient_risk').text("NA");
            }

            if (Array.isArray(response.possibleOutcomes4) && response.possibleOutcomes4.length > 0) {
                createBulletList(response.possibleOutcomes4, '#habits_and_allergy');
                nutritionData.habitsAndAllergy.push(...response.possibleOutcomes4);
            } else {
                $('#habits_and_allergy').text("NA");
            }

            if (Array.isArray(response.possibleOutcomes5) && response.possibleOutcomes5.length > 0) {
                createBulletList(response.possibleOutcomes5, '#nutritional_benefit');
                nutritionData.nutritionalBenefit.push(...response.possibleOutcomes5);
            } else {
                $('#nutritional_benefit').text("NA");
            }
        },
        error: function(jqXHR, textStatus, errorThrown) {
            console.error('Error fetching data:', textStatus, errorThrown);
        }
    });
}

function GetAllRowsofNutritionObjects() {
    var nutritionData = [];

    $('#nutrition-table-body tr').each(function() {
        var rowData = {
            macronutrientRisk: $(this).find('#macronutrient-rIsk').text(),
            macronutrientBenefit: $(this).find('#macronutrient_benefit').text(),
            micronutrientRisk: $(this).find('#micronutrient_risk').text(),
            habitsAndAllergy: $(this).find('#habits_and_allergy').text(),
            nutritionalBenefit: $(this).find('#nutritional_benefit').text(),
            foodItems: $(this).find('#food_items').text()
        };
        nutritionData.push(rowData);
    });
    return nutritionData;
}
function GetAllRowsofHabitObjects() {
    const habitData = [];

    $('#habit-table-body tr').each(function() {
        const traits = $(this).find('td:nth-child(1)').text().trim(); // Get the traits from the first column
        const recommendation = $(this).find('td:nth-child(2)').text().trim(); // Get the recommendation from the second column

        if (traits && recommendation) {
            habitData.push({
                traits: traits,
                recommendation: recommendation
            });
        }
    });
    return habitData; 
}
function GetAllRowsofFitnessObjects() {
    const fitnessData = {
        benefitsWithExercise: '',
        powerVsEndurance: '',
        recommendations: '',
        fitnessRisk: '',
        fitnessRiskPlan: '',
        suggestedExercisePlan: '',
        physicalActivityProfile: '',
        numberOfDays: '',
        currentExercises: ''
    };

    const firstTableRow = $('#fitness-table-body-1 tr');
    if (firstTableRow.length) {
        fitnessData.benefitsWithExercise = firstTableRow.find('#benefits_with_exe_1').text().trim();
        fitnessData.powerVsEndurance = firstTableRow.find('#powervsendurance_1').text().trim();
        fitnessData.recommendations = firstTableRow.find('#recommendations_1').text().trim();
    }

    const secondTableRow = $('#fitness-table-body-2 tr');
    if (secondTableRow.length) {
        fitnessData.fitnessRisk = secondTableRow.find('#fitness_risk_2').text().trim();
        fitnessData.fitnessRiskPlan = secondTableRow.find('#fitness_risk_plan_2').text().trim();
        fitnessData.suggestedExercisePlan = secondTableRow.find('#suggested_exercise_plan_2').text().trim();
    }

    const currentRegimeRow = $('#current_regime_section tr');
    if (currentRegimeRow.length) {
        fitnessData.physicalActivityProfile = currentRegimeRow.find('#physical_activity_profile').val(); // Use .val() for select
        fitnessData.numberOfDays = currentRegimeRow.find('#number_of_days').text().trim();
        fitnessData.currentExercises = currentRegimeRow.find('#current_exercises').text().trim();
    }
    return fitnessData; 
}


function getHealthData() {
    const healthData = {
        diseases: [],
        recommendedTests: [],
        consultation: '',
        package: ''
    };

    $('#health-table-body tr').each(function() {
        const disease = $(this).find('td').first().text().trim();
        if (disease) {
            healthData.diseases.push(disease);
        }
    });

    $("input[name='recommended_tests']:checked").each(function() {
        const testValue = $(this).val();
        if (testValue !== "Others") { // Avoid adding "Others" label
            healthData.recommendedTests.push(testValue);
        }
    });

    if ($('#other-checkbox').is(':checked')) {
        const otherInput = $('#other-input').val().trim();
        if (otherInput) {
            healthData.recommendedTests.push(otherInput); // Save the actual input value
        }
    }
    healthData.consultation = $('#consultation').text().trim();
    healthData.package = $('#package').val() || ''; 
    return healthData; 
}


function toggleOtherInput() {
    const otherCheckbox = document.getElementById('other-checkbox');
    const otherInputContainer = document.getElementById('other-input-container');
    
    if (otherCheckbox.checked) {
        otherInputContainer.style.display = 'block';
    } else {
        otherInputContainer.style.display = 'none';
    }
}
function getBMIRecommendation(beneficary_id) {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/BMI_TYPE', 
        data: {
            beneficiary_id: beneficary_id 
        },
        dataType: 'json',
        success: function(response) {
            if (response && Object.keys(response).length > 0) {
                var recommendations = [
                    response.recommendation1 || 'NA',
                    response.recommendation2 || 'NA',
                    response.recommendation3 || 'NA',
                    response.recommendation4 || 'NA',
                    response.recommendation5 || 'NA',
                    response.recommendation6 || 'NA',
                    response.recommendation7 || 'NA',
                    response.recommendation8 || 'NA',
                    response.recommendation9 || 'NA'
                ];

                var allRecommendations = "<ul>";

                recommendations.forEach(function(recommendation) {
                    if (recommendation !== 'NA') {
                        allRecommendations += "<li>" + recommendation + "</li>";
                    }
                });

                allRecommendations += "</ul>";
                $('#recommendations_1').html(allRecommendations);

            } else {
                console.error('No data returned or data is not in the expected format.');
                alert("No recommendations found for the given Beneficiary ID.");
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching recommendations:', error);
            alert("An error occurred while fetching the recommendation. Please check your Beneficiary ID.");
        }
    });
}

function getFitnessRiskPlan(beneficary_id) {
    $.ajax({
        type: 'GET',
        url: '/LMS/Genetics/BMI_TYPE',
        data: {
        	beneficiary_id: beneficary_id 
        },
        dataType: 'json',
        success: function(response) {
            if (response && Object.keys(response).length > 0) {
                var fitnessriskplan = [
                    response.fitness_risk_plan1 || 'NA',
                    response.fitness_risk_plan2 || 'NA',
                    response.fitness_risk_plan3 || 'NA',
                    response.fitness_risk_plan4 || 'NA',
                    response.fitness_risk_plan5 || 'NA'
                ];

                var allfitnessriskplan = "<ul>";

                fitnessriskplan.forEach(function(recommendation) {
                    if (recommendation !== 'NA') {
                        allfitnessriskplan += "<li>" + recommendation + "</li>";
                    }
                });

                allfitnessriskplan += "</ul>";
                $('#fitness_risk_plan_2').html(allfitnessriskplan);

            } else {
                console.error('No data returned or data is not in the expected format.');
                alert("No fitness risk plan found for the given Beneficiary ID.");
            }
        },
        error: function(xhr, status, error) {
            console.error('Error fetching fitness risk plan:', error);
            alert("An error occurred while fetching the fitness risk plan. Please check your Beneficiary ID.");
        }
    });
}


