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
			if(currentTableName=='IHP_GEN_HEALTH_CURATION'){
	        	datatableColumns.push({"title":"UPDATE", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});
	        	//datatableColumns.push({"title":"VIEW", "data": null, "defaultContent": '<input id=buttonView type=radio name=radio  />'});
	          }else{
			datatableColumns.push({
				"title": "Select",
				"data": null,
				"defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'
			});
	          }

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
			/*"sClass": "hide",*/
			"aTargets": [1]
		}]
	});
}

function sendAction(link, action) {
	actionValue = action;
	var form = document.getElementById("HealthCurationForm");
	if (!$("#HealthCurationForm").valid()) {
		form.submit();
	}
	if (action == 'update') {
		if ($('#record_id').val().length == 0) {
			$("#actionInfo").text('Please select a record to update');
			return;
		} 
	}
	if (currentTableName == 'LoggedUsers') {
		urlLink = "getLoggedUsers.htm";
	} else {
		urlLink = "updateMaster.htm";
	}
	var prestr = $("#HealthCurationForm").serialize();
	str = prestr + "&action=" + action + "&tableName=" + currentTableName;
	$.ajax({
		type: "POST",
		url: urlLink,
		data: str,
		/*success: function (response) {
			UpdateSecurityCall(prestr, currentTableName, link);

		},
		error: function (response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}
		}*/
		
		success: function (response) {
			loadDataIntoMasterTable(link, currentTableName);
			$('#record_id').val("");
			var form = document.getElementById("HealthCurationForm");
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
	$('#record_id').val(ID);
	$('#actionInfo').empty();
});

function getObject(record_id) {
	var returnObj = null;
	if (currentTableName == 'IHP_GEN_HEALTH_CURATION') {
		$.each(tableContent, function (index, obj) {
			if (obj.record_id == record_id) {
				returnObj = obj;
			}
		});

	}
	else {
		$.each(tableContent, function (index, obj) {
			if (obj.record_id == record_id) {
				returnObj = obj;
			}
		});
	}

	return returnObj;
}

function setObjectOnForm(selectedObject) {
	if (currentTableName == 'IHP_GEN_HEALTH_CURATION') {
		setIhpGenHealthCurationMaster(selectedObject);
	} 
	else if(currentTableName=='IHP_GEN_HEALTH_CURATION'){
		 setIhpGenHealthCurationMaster(selectedObject);
	}else {
		console.log("something went wrong");
	}
}

/*function UpdateSecurityCall(prestr, currentTableName, link) {
	alert("currentTableName===="+currentTableName);
	if (currentTableName == "IHP_GENE_HEALTH_PANEL_MASTER") {
		changecurrentTableName = "IHP_GENE_HEALTH_FOLLOWUP";
	} else {
		changecurrentTableName = "IHP_GEN_HEALTH_CURATION_DUMI";
	}
	var str1 = prestr + "&action=insert&tableName=" + changecurrentTableName;
	$.ajax({
		type: "POST",
		url: "updateMaster.htm",
		data: str1,
		async: false,
		success: function (response) {
			loadDataIntoMasterTable(link, currentTableName);
			$('#record_id').val("");
			var form = document.getElementById("HealthCurationForm");
			form.reset();
		},
		error: function (response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}

		}
	});
}*/
var globalselectedObject ;
function setIhpGenHealthCurationMaster(selectedObject) 
{
	globalselectedObject = selectedObject;
	$('#rsid').val(selectedObject.rsid);
	$('#phenotype').val(selectedObject.phenotype);
	$('#genotype').val(selectedObject.genotype);
	$('#gene').val(selectedObject.gene);
	$('#p_value').val(selectedObject.p_value);
	$('#risk_allele_maf').val(selectedObject.risk_allele_maf);
	$('#ci_interval').val(selectedObject.ci_interval);
	$('#gene_synonyms').val(selectedObject.gene_synonyms);
	$('#chromosome_position').val(selectedObject.chromosome_position);
	$('#cases').val(selectedObject.cases);
	$('#controls').val(selectedObject.controls);
	$('#population_ethencity').val(selectedObject.population_ethencity);
	$('#geno_type_cases').val(selectedObject.geno_type_cases);
	$('#pmid').val(selectedObject.pmid);
	$('#ref_citation').val(selectedObject.ref_citation);
	$('#inference').val(selectedObject.inference);
	$('#journal').val(selectedObject.journal);
	$('#comments').val(selectedObject.comments);
	$('#curated_by').val(selectedObject.curated_by);
	jQuery('#current_date').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.current_date)); 
	$('#qc_one').val(selectedObject.qc_one);
	$('#first_comment').val(selectedObject.first_comment);
	$('#qc_two').val(selectedObject.qc_two);
	$('#second_comment').val(selectedObject.second_comment);
	$('#approved_by').val(selectedObject.approved_by);
	jQuery('#approved_date').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.approved_date)); 
}

function viewHistory()
{
    	var record_id = document.getElementById("record_id").value;
    	if(record_id==""){
    		 alert("Please select checkbox for view updates");
    		 return false;
    	}else{
    	document.getElementById('record_idNew').value=globalselectedObject.record_id;
		document.getElementById('phenotypeNew').value=globalselectedObject.phenotype;
		document.getElementById('genotypeNew').value=globalselectedObject.genotype;
		document.getElementById('geneNew').value=globalselectedObject.gene;
		document.getElementById('p_valueNew').value=globalselectedObject.p_value;
		document.getElementById('risk_allele_mafNew').value=globalselectedObject.risk_allele_maf;
		document.getElementById('ci_intervalNew').value=globalselectedObject.ci_interval;
		document.getElementById('gene_synonymsNew').value=globalselectedObject.gene_synonyms;
    	document.getElementById('viewStatusPopup').style.display = "block";
        } 
}


