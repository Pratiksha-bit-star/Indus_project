var tableContent = [];
var currentTableName = '';
var str;
var actionValue;

function loadDataIntoMasterTable(link, tableName) {
	currentTableName = tableName;
	var datatableColumns = [];
	$('#loadingImage').show();
	$.ajax({
		type: "GET",
		dataType: 'json',
		url: link,
		success: function (response) {
			datatableColumns.push({
				"title": "Select",
				"data": null,
				"defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'
			});

			var headerIndex = 0;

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
			$('#loadingImage').hide();
			$('#loadingImage').hide()
		},
		error: function (response) {
			reloadIfSessionTimeout(response);
		}
	});
}

function genarateMasterTableView(datatableColumns, response) {
	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	jQuery('#exRowTable').DataTable({
		"columnDefs": [{
			"data": null,
			"defaultContent": "N/A",
			"targets": "_all"
		}],
		paging: true,
		responsive: false,
		"autoWidth": true,
		"scrollY": 355,
		"scrollX": true,
		"data": response,
		"columns": datatableColumns,
		order: [
			[2, 'asc']
		],
		stateSave: false,
		"aDataSort": null,
		"bDestroy": true,
		"pageLength": 100,
		"bProcessing": true,
		"deferRender": true,
		"aoColumnDefs": [{
			"sClass": "hide",
			"aTargets": [1]
		}]
	});
}

function sendAction(link, action) {
	actionValue = action;
	var form = document.getElementById("#HealthPanelForm");
	if (!$("#HealthPanelForm").valid()) {
		form.submit();
	}else{
	if (action == 'update') {
		if ($('#record_id').val().length == 0) {
			$("#actionInfo").text('Please select a record to update');
			return;
		} else {
			if (currentTableName == 'User' && action == 'update') {
				if (isUsernameChanged()) {
					$("#actionInfo").text('Username cannot be changed');
					return;
				}
			}
		}
	}
	if (currentTableName == 'LoggedUsers') {
		urlLink = "getLoggedUsers.htm";
	} else {
		urlLink = "updateMaster.htm";
	}
	var prestr = $("#HealthPanelForm").serialize();
	str = prestr + "&action=" + action + "&tableName=" + currentTableName;
	$.ajax({
		type: "POST",
		url: urlLink,
		data: str,
		success: function (response) {
			UpdateSecurityCall(prestr, currentTableName, link);

		},
		error: function (response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}
		}
	});
	}
}
$(document).on('click', '#buttonUpdate', function () {
	$("label.error").hide();
	$(".error").removeClass("error");
	$("[name=" + $(this).prop('name') + "]").prop("checked", false);
	$(this).prop("checked", true);

	var ID = '';
	$('#exRowTable tbody tr input:checked').each(function (i, element) {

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
		$.each(tableContent, function (index, obj) {
			if (obj.record_id == record_id) {
				returnObj = obj;

			}
		});

	} else {
		$.each(tableContent, function (index, obj) {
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
	} else if (currentTableName == 'IHP_GENE_FOOD_SOURCES') {
		setGenFoodSourcesPanelData(selectedObject);
	}else if (currentTableName == 'IHP_GENE_HINDI_REF') {
		setGenHindiRef(selectedObject);
	}else if (currentTableName == 'IHP_GENE_GLOSSARY') {
		setGenGlossaryMaster(selectedObject);
	}else if (currentTableName == 'IHP_GENE_COUNS_AUTO_SUM_MASTER') {
		setGenSumAutomationMaster(selectedObject);
	}else {
		console.log("something went wrong");
	}
}

function setGenHealthPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#disease').val(selectedObject.disease);
	$('#gene_tested').val(selectedObject.gene_tested);
	$('#description').val(selectedObject.description);
	$('#recommendation_high_risk').val(selectedObject.recommendation_high_risk);
	$('#recommendation_medium_risk').val(selectedObject.recommendation_medium_risk);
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
	$('#recommendation_medium_risk').val(selectedObject.recommendation_medium_risk);
	$('#recommendation_low_risk').val(selectedObject.recommendation_low_risk);
	$('#summary').val(selectedObject.summary);
	$('#type').val(selectedObject.type);
	$('#recommendation_typical_risk').val(selectedObject.recommendation_typical_risk);
	$('#priority').val(selectedObject.priority);
}
function setGenCounselingPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#REPORT_VERSION').val(selectedObject.REPORT_VERSION);
	$('#GENDER').val(selectedObject.GENDER);
	$('#disease').val(selectedObject.disease);
	$('#associated_risk_factors').val(selectedObject.associated_risk_factors);
	$('#survelliance_strategey').val(selectedObject.survelliance_strategey);
	$('#priority').val(selectedObject.priority);
}
function setGenSumAutomationMaster(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#trait').val(selectedObject.traits);
	$('#outcome').val(selectedObject.outcome);
	$('#result').val(selectedObject.result);
	$('#combination_code').val(selectedObject.combination_code);
	$('#comb_code_details').val(selectedObject.comb_code_details);
	$('#bmi_normal').val(selectedObject.bmi_normal);
	$('#bmi_overweight').val(selectedObject.bmi_overweight);
	$('#bmi_obese').val(selectedObject.bmi_obese);
	$('#bmi_underweight').val(selectedObject.bmi_obese);
	$('#children_group').val(selectedObject.children_group);
	$('#teenagers').val(selectedObject.teenagers);
	$('#priority').val(selectedObject.priority);
	$('#report_version').val(selectedObject.report_version);
	
}
function UpdateSecurityCall(prestr, currentTableName, link) {
	if (currentTableName == "IHP_GENE_HEALTH_PANEL_MASTER") {
		changecurrentTableName = "IHP_GENE_HEALTH_FOLLOWUP";
	} else if(currentTableName == "IHP_GENE_NUTRI_PANEL_MASTER"){
		changecurrentTableName = "IHP_GENE_NUTRI_FOLLOWUP";
	} else if(currentTableName == "IHP_GENE_COUNS_SUMMARY_MASTER"){
		changecurrentTableName = "IHP_GENE_COUNS_MASTER_FOLLOWUP";
	}
	else {
		changecurrentTableName = "IHP_GENE_COUNS_MASTER_FOLLOWUP";
	}
	var str1 = prestr + "&action=insert&tableName=" + changecurrentTableName;
	$.ajax({
		type: "POST",
		url: "updateMaster.htm",
		data: str1,
		async: false,
		success: function (response) {
			location.reload();
			loadDataIntoMasterTable(link, currentTableName);
			$('#record_id').val("");
			var form = document.getElementById("HealthPanelForm");
			form.reset();
		},
		error: function (response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}

		}
	});
}


function setGenFoodSourcesPanelData(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#sourcename').val(selectedObject.sourcename);
	$('#quantity').val(selectedObject.quantity);
	$('#category').val(selectedObject.category);
	$('#subpriority').val(selectedObject.subpriority);
	$('#src').val(selectedObject.src);
	$('#priority').val(selectedObject.priority);
	
	
}

function setGenHindiRef(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#term_in_report').val(selectedObject.term_in_report);
	$('#common_name').val(selectedObject.common_name);
	$('#priority').val(selectedObject.priority);
}

function setGenGlossaryMaster(selectedObject) {
	$('#record_id').val(selectedObject.record_id);
	$('#term').val(selectedObject.term);
	$('#term_desc').val(selectedObject.term_desc);
	$('#priority').val(selectedObject.priority);
}