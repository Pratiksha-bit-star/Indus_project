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
			if(currentTableName=='IHP_GEN_NUTRI_CURATION'){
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
	var form = document.getElementById("NutritionCurationForm");
	if (!$("#NutritionCurationForm").valid()) {
		form.submit();
		location.reload();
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

	var prestr = $("#NutritionCurationForm").serialize();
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
			var form = document.getElementById("NutritionCurationForm");
			form.reset();
			location.reload();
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
	$('#recordID').val(ID);
	$('#record_id').val(ID);
	$('#actionInfo').empty();
});

function getObject(record_id) {
	var returnObj = null;
	if(currentTableName == 'IHP_GEN_NUTRI_CURATION') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.record_id == record_id ) {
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
	
    if(currentTableName=='IHP_GEN_NUTRI_CURATION'){
		 setIhpGenNutriCurationMaster(selectedObject);
	}
	else {
		console.log("something went wrong");
	}
}


/*function UpdateSecurityCall(prestr, currentTableName, link) {
	if (currentTableName == "IHP_GEN_NUTRI_CURATION") {
		changecurrentTableName = "IHP_GEN_NUTRI_CURATION";
	} else {
		changecurrentTableName = "IHP_GEN_NUTRI_CURATION";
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
			var form = document.getElementById("NutritionCurationForm");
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
function setIhpGenNutriCurationMaster(selectedObject)
{
	globalselectedObject = selectedObject;
	$('#rsid').val(selectedObject.rsid);
	$('#phenotype').val(selectedObject.phenotype);
	$('#genotype').val(selectedObject.genotype);
	$('#gene').val(selectedObject.gene);
	$('#outcome').val(selectedObject.outcome);
	$('#your_results').val(selectedObject.your_results);
	$('#category').val(selectedObject.category);
	$('#inference').val(selectedObject.inference);
	$('#reference').val(selectedObject.reference);
	$('#journal').val(selectedObject.journal);
	$('#comments').val(selectedObject.comments);
	$('#curated_by').val(selectedObject.curated_by);
	$('#curated_date').val(selectedObject.curated_date);
	$('#qc_one').val(selectedObject.qc_one);
	$('#coment_one').val(selectedObject.coment_one);
	$('#qc_two').val(selectedObject.qc_two);
	$('#coment_two').val(selectedObject.coment_two);
	$('#approved_by').val(selectedObject.approved_by);
	$('#curated_by').val(selectedObject.curated_by);
	jQuery('#curated_date').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.curated_date)); 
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
		document.getElementById('outcomeNew').value=globalselectedObject.outcome;
		document.getElementById('your_resultsNew').value=globalselectedObject.your_results;
		document.getElementById('categoryNew').value=globalselectedObject.category;
		document.getElementById('inferenceNew').value=globalselectedObject.inference;
    	document.getElementById('viewStatusPopup').style.display = "block";
    } 
}

function closePopup(){
	$('#closePopup').trigger("reset");
	document.getElementById('viewStatusPopup').style.display = "none";
}


