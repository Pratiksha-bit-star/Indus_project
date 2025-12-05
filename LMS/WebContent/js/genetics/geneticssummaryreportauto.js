var tableContent = [];
var currentTableName = '';
var str;
var actionValue;
var datatableColumns = [];

function genarateMasterTableView(datatableColumns, response) {
	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	jQuery('#exRowTable').DataTable({
		"columnDefs" : [ {
			"data" : null,
			"defaultContent" : "N/A",
			"targets" : "_all"
		} ],
		paging : true,
		responsive : false,
		"autoWidth" : true,
		"scrollY" : 355,
		"scrollX" : true,
		"data" : response,
		"columns" : datatableColumns,
		stateSave : false,
		"aDataSort" : null,
		"bDestroy" : true,
		"pageLength" : 100,
		"bProcessing" : true,
		"deferRender" : true
	});
}
function UpdateSendToPhysician() {
	var beneficary_id = document.getElementById("beneficary_id").value;

	$.ajax({
		type : 'GET',
		url : 'SendToPhysician',
		data : {
			beneficary_id : beneficary_id,
			status : "Sent"
		},
		async : false,
		cache : false,
		success : function(data) {
			$('#sendToPhysician').hide();
		},
		error : function(response) {
			alert("Something went wrong" + response);

		}
	});
}
function sendAction(link, action) {

	var form = document.getElementById("#SummaryReportPanel");
	if (!$("#SummaryReportPanel").valid()) {
		form.submit();
	} else {

		var prestr = $("#SummaryReportPanel").serialize();
		var beneficary_id = document.getElementById("beneficary_id").value
				.trim();
		var significant_clinical_history = document
				.getElementById("significant_clinical_history").value;
		var nutrition_and_fitness = document
				.getElementById("nutrition_and_fitness").value;
		//var additional_remarks ="1. The high and medium risks in health section of DNAwise report along with the disease description and surveillance strategies were discussed during genetic counseling and are also summarized in this report.2. It is advised that you consult your physician before doing the recommended tests suggested in this report.3. A detailed description of food sources and recommendations has been provided in the DNAwise report and it is advised that you go through the same.";
		var additional_remarks = document.getElementById("additional_remarks").value;
		var version_type = document.getElementById("version_type").value;
		var FamilyObjects = GetAllRowsofFamilyObjects();
		var HealthHighRiskDiseaseObjects = null;
		//some zhole is here
		if (FamilyObjects.length > 0) {

			if (version_type == "v1") {
				HealthHighRiskDiseaseObjects = GetAllRowsofCounselingSummaryObjects();
			} else if (version_type == "v2" || version_type == "v2.2") {
				HealthHighRiskDiseaseObjects = GetAllRowsofCounselingSummaryObjectsHighOnly(version_type);
			} else if (version_type == "v2.3" && action == "insert") {
				HealthHighRiskDiseaseObjects = GetAllRowsofCounselingSummaryObjectsHighOnly(version_type);

			}

			HealthHighRiskDiseaseObjects_json = JSON
					.stringify(HealthHighRiskDiseaseObjects);

			FamilyObjects_json = JSON.stringify(FamilyObjects);
			var nutrition_and_fitness_add = document
					.getElementById("nutrition_and_fitness2").value;
			str = encodeURI("action=" + action + "&beneficary_id="
					+ beneficary_id + "&significant_clinical_history="
					+ significant_clinical_history + "&nutrition_and_fitness="
					+ nutrition_and_fitness + "&additional_remarks="
					+ additional_remarks + "&FamilyObjects="
					+ FamilyObjects_json + "&version_type=" + version_type
					+ "&nutrition_and_fitness_add=" + nutrition_and_fitness_add
					+ "&HealthHighRiskDiseaseObjects="
					+ HealthHighRiskDiseaseObjects_json);

			$.ajax({
				type : "POST",
				url : "GeneSummaryReportData.htm",
				data : str,
				dataType : "json",
				success : function(response) {

					$('#loadingImage').hide();
					/*var headerIndex = 0;

					while (headerIndex < headers.length) {
						datatableColumns.push({
							"title": headers[headerIndex],
							"data": data[headerIndex]
						});
						headerIndex++;
					}


					genarateMasterTableView(datatableColumns, response);
					$.each(response, function (idx, obj) {
						tableContent.push(obj);
					});
					if (response.length == 0)
						$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
					 */
					$('#loadingImage').hide();
					if (action == "insert") {
						$('#insertRecord').hide();
					} else {
						$('#updateRecord').hide();
					}
					genartePdfOfSummary(beneficary_id, version_type);

					checkPhysicianSendStatus(beneficary_id, version_type);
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
		} else {
			alert("Please chek Family Disese Details");
		}
	}
}
function GetAllRowsofFamilyObjects() {
	var FamilyObjects = [];

	$('#FamilyHistory tbody tr').each(function(index, value) {
		var row = GetRow(index);

		FamilyObjects.push(row);
	});

	return FamilyObjects;
}
function GetRow(rowNum) {
	var row = $('#FamilyHistory tbody tr').eq(rowNum);

	var FamilyObject = {};

	FamilyObject.Relation = row.find('td:eq(0)').text();
	FamilyObject.Disease = row.find('td:eq(1)').text();
	FamilyObject.age = row.find('td:eq(2)').text();

	return FamilyObject;
}
function GetAllRowsofCounselingSummaryObjectsHighOnly(version_type) {
	var HealthHighRiskDiseaseObjects = [];
	if (version_type == "v2.2") {
		$('#HealthHighRiskDiseasetable tbody tr ').each(function(index, value) {
			if (index != 0) {
				var rows = GetRowofCounSummary(index);
				HealthHighRiskDiseaseObjects.push(rows);
			}
		});
		$('#CovidRiskDiseasetable tbody tr ').each(function(index, value) {
			if (index != 0) {
				var rows = GetRowofCovidSummary(index);
				HealthHighRiskDiseaseObjects.push(rows);
			}
		});
	} else {
		$('#HealthHighRiskDiseasetable tbody tr ').each(function(index, value) {
			if (index != 0) {
				var rows = GetRowofCounSummary(index);
				HealthHighRiskDiseaseObjects.push(rows);
			}
		});
	}

	return HealthHighRiskDiseaseObjects;
}
function GetAllRowsofCounselingSummaryObjects() {
	var HealthHighRiskDiseaseObjects = [];

	$('#HealthHighRiskDiseasetable tbody tr ').each(function(index, value) {
		if (index != 0) {
			var row = GetRowofCounSummary(index);
			HealthHighRiskDiseaseObjects.push(row);
		}
	});

	$('#HealthMediumRiskDiseasetable tbody tr ').each(function(index, value) {
		if (index != 0) {
			var row = GetRowofMeidumCounSummary(index);
			HealthHighRiskDiseaseObjects.push(row);
		}
	});

	return HealthHighRiskDiseaseObjects;
}
function GetRowofCounSummary(rowNum) {
	var rowno = $('#HealthHighRiskDiseasetable tbody tr').eq(rowNum);
	var rownoofMedium = $('#HealthMediumRiskDiseasetable tbody tr').eq(rowNum);
	var HealthHighRiskDiseaseObject = {};

	HealthHighRiskDiseaseObject.disease = rowno.find('td:eq(0)').text();
	HealthHighRiskDiseaseObject.associated_risk_factors = rowno
			.find('td:eq(1)').text();
	HealthHighRiskDiseaseObject.survelliance_strategey = rowno.find('td:eq(2)')
			.text();
	HealthHighRiskDiseaseObject.risk_level = rowno.find('td:eq(3)').text();

	return HealthHighRiskDiseaseObject;
}
function GetRowofMeidumCounSummary(rowNum) {

	var rownoofMedium = $('#HealthMediumRiskDiseasetable tbody tr').eq(rowNum);
	var HealthHighRiskDiseaseObject = {};

	HealthHighRiskDiseaseObject.disease = rownoofMedium.find('td:eq(0)').text();
	HealthHighRiskDiseaseObject.associated_risk_factors = rownoofMedium.find(
			'td:eq(1)').text();
	HealthHighRiskDiseaseObject.survelliance_strategey = rownoofMedium.find(
			'td:eq(2)').text();
	HealthHighRiskDiseaseObject.risk_level = rownoofMedium.find('td:eq(3)')
			.text();

	return HealthHighRiskDiseaseObject;
}
$(document).on('click', '#buttonUpdate', function() {
	$("label.error").hide();
	$(".error").removeClass("error");
	$("[name=" + $(this).prop('name') + "]").prop("checked", false);
	$(this).prop("checked", true);

	var ID = '';
	$('#exRowTable tbody tr input:checked').each(function(i, element) {

		var el = $(element);
		ID = el.parent().siblings(':eq(0)').html();
	});
	var selectedObject = getObject(ID);
	setObjectOnForm(selectedObject);
	$('#recordID').val(ID);
	$('#actionInfo').empty();
});

function getObject(record_id) {
	var returnObj = null;

	if (currentTableName == 'IHP_GENE_HEALTH_PANEL_MASTER') {
		$.each(tableContent, function(index, obj) {
			if (obj.record_id == record_id) {
				returnObj = obj;

			}
		});

	} else {
		$.each(tableContent, function(index, obj) {
			if (obj.record_id == record_id) {
				returnObj = obj;
			}
		});
	}

	return returnObj;
}

function setObjectOnForm(selectedObject) {
	if (currentTableName == 'IHP_GENE_HEALTH_PANEL_MASTER') {
		setGenHealthPanelData(selectedObject);
	} else if (currentTableName == 'IHP_GENE_NUTRI_PANEL_MASTER') {
		setGenNutriPanelData(selectedObject);
	} else if (currentTableName == 'IHP_GENE_COUNS_SUMMARY_MASTER') {
		setGenCounselingPanelData(selectedObject);
	} else {
		console.log("something went wrong");
	}
}

function setGenHealthPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#disease').val(selectedObject.disease);
	$('#gene_tested').val(selectedObject.gene_tested);
	$('#description').val(selectedObject.description);
	$('#recommendation_high_risk').val(selectedObject.recommendation_high_risk);
	$('#recommendation_medium_risk').val(
			selectedObject.recommendation_medium_risk);
	$('#recommendation_low_risk').val(selectedObject.recommendation_low_risk);
	$('#gene_env').val(selectedObject.gene_env);
	$('#summary').val(selectedObject.summary);
	$('#type').val(selectedObject.type);
	$('#priority').val(selectedObject.priority);

}

function setGenNutriPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#trait').val(selectedObject.trait);
	$('#gene_tested').val(selectedObject.gene_tested);
	$('#description').val(selectedObject.description);
	$('#recommendation_high_risk').val(selectedObject.recommendation_high_risk);
	$('#recommendation_medium_risk').val(
			selectedObject.recommendation_medium_risk);
	$('#recommendation_low_risk').val(selectedObject.recommendation_low_risk);
	$('#summary').val(selectedObject.summary);
	$('#type').val(selectedObject.type);
	$('#recommendation_typical_risk').val(
			selectedObject.recommendation_typical_risk);
	$('#priority').val(selectedObject.priority);
}
function setGenCounselingPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#disease').val(selectedObject.disease);
	$('#associated_risk_factors').val(selectedObject.associated_risk_factors);
	$('#survelliance_strategey').val(selectedObject.survelliance_strategey);
	$('#priority').val(selectedObject.priority);
}

function UpdateSecurityCall(prestr, currentTableName, link) {
	if (currentTableName == "IHP_GENE_HEALTH_PANEL_MASTER") {
		changecurrentTableName = "IHP_GENE_HEALTH_FOLLOWUP";
	} else if (currentTableName == "IHP_GENE_NUTRI_PANEL_MASTER") {
		changecurrentTableName = "IHP_GENE_NUTRI_FOLLOWUP";
	} else if (currentTableName == "IHP_GENE_COUNS_SUMMARY_MASTER") {
		changecurrentTableName = "IHP_GENE_COUNS_MASTER_FOLLOWUP";
	} else {
		changecurrentTableName = "IHP_GENE_COUNS_MASTER_FOLLOWUP";
	}
	var str1 = prestr + "&action=insert&tableName=" + changecurrentTableName;
	$.ajax({
		type : "POST",
		url : "updateMaster.htm",
		data : str1,
		async : false,
		success : function(response) {
			location.reload();
			loadDataIntoMasterTable(link, currentTableName);
			$('#record_id').val("");
			var form = document.getElementById("HealthPanelForm");
			form.reset();
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}

		}
	});
}
function SendEhrReportRejectComment() {
	var comment = document.getElementById("comment").value;
	var beneficary_id = document.getElementById("beneficary_id").value;
	$("#Status_Reason_Form").dialog('close');
	$.ajax({
		type : 'GET',
		url : 'SummaryReportApproved',
		data : {
			beneficary_id : beneficary_id,
			status : "Reject",
			comment : comment
		},
		async : false,
		cache : false,
		success : function(data) {
		},
		error : function(response) {
			alert("Something went wrong" + response);

		}
	});
}
function GetAllRowsofCovid() {
	var CovidDiseaseObjects = [];

	$('#CovidRiskDiseasetable tbody tr ').each(function(index, value) {
		if (index != 0) {
			var rows = GetRowofCounSummary(index);
			CovidDiseaseObjects.push(rows);
		}
	});

	return HealthHighRiskDiseaseObjects;
}
function GetRowofCovidSummary(rowNum) {
	var rowno = $('#CovidRiskDiseasetable tbody tr').eq(rowNum);
	var CovidRiskDiseaseObject = {};

	CovidRiskDiseaseObject.disease = rowno.find('td:eq(0)').text();
	CovidRiskDiseaseObject.associated_risk_factors = rowno.find('td:eq(1)')
			.text();
	CovidRiskDiseaseObject.survelliance_strategey = rowno.find('td:eq(2)')
			.text();
	CovidRiskDiseaseObject.risk_level = rowno.find('td:eq(3)').text();

	return CovidRiskDiseaseObject;
}
