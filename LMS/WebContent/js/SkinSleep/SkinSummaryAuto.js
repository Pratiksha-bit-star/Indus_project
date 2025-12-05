document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("GetDataButton").addEventListener("click", getDataForSkinSummaryReport);
});

function getDataForSkinSummaryReport() {
    const beneficiaryIdElem = document.getElementById("beneficiary_id");
    const beneficiary_id = (beneficiaryIdElem.value || "").trim();
    const versionType = "v1";
 
    $.ajax({
        type: 'GET',
        url: 'checkSkinSummaryReportExistence',
        data: {
            beneficiary_id: beneficiary_id,
            version_type: versionType,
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

            if (typeof fetchAdditionalDetails === "function") {
                fetchAdditionalDetails(beneficiary_id, versionType); // Optional: pass brand
            }
        },
        error: function(response) {
            alert("Oops, something went wrong while checking summary report existence!");
            console.error(response);
        }
    });
}

function fetchAdditionalDetails(beneficiaryId, versionType) {
	  
	  getSkinRecommendations();
	  getDietRecommendations();
	  getSkinAdditionalRemark();
	  getGeneralSkincare();
	  getIntegratedActionPlanforRiskConditions();
	  getSkinConditions(beneficiaryId, versionType);
	  getClinicalHistory(beneficiaryId);
	  getFamilyHistory(beneficiaryId);
	  getSkinConsultation();
	  getSkinCareBased();	
	}

function getSkinAdditionalRemark() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getSkinAdditionalRemark',
        dataType: 'json',
        success: function(data) {
            console.log("Additioanl Remarks:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedAdditionalRemark = data.join('\n\n');
                document.getElementById("additionaRemarks").value = combinedAdditionalRemark;
            } else {
                document.getElementById("additionaRemarks").value = "No general recommendations found.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching general recommendations:", error);
            document.getElementById("additionaRemarks").value = "Error loading recommendations.";
        }
    });
}
function getGeneralSkincare() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getGeneralSkincare',
        dataType: 'json',
        success: function(data) {
            console.log("General Skin Care:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedGeneralSkinCare = data.join('\n\n');
                document.getElementById("generalSkinCare").value = combinedGeneralSkinCare;
            } else {
                document.getElementById("generalSkinCare").value = "No general SkinCare found.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching general SkinCare:", error);
            document.getElementById("generalSkinCare").value = "Error loading general SkinCare.";
        }
    });
}

function getIntegratedActionPlanforRiskConditions() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getIntegratedActionPlanforRiskConditions',
        dataType: 'json',
        success: function(data) {
            console.log("IntegratedActionPlan:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedIntegratedActionPlan = data.join('\n\n');
                document.getElementById("integratedActionPlans").value = combinedIntegratedActionPlan;
            } else {
                document.getElementById("integratedActionPlans").value = "No IntegratedActionPlan.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching IntegratedActionPlan:", error);
            document.getElementById("integratedActionPlans").value = "Error loading IntegratedActionPlan.";
        }
    });
}
function getSkinConditions(beneficiaryId, versionType) {
    const url = `/LMS/Skin/getSkinConditions?beneficiary_id=${encodeURIComponent(beneficiaryId)}&version_type=${encodeURIComponent(versionType)}`;

    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error("Network response was not ok");
            }
            return response.json();
        })
        .then(data => {
            const conditionsTextarea = document.getElementById("conditions");

            if (Array.isArray(data) && data.length > 0) {
                // Join conditions with newline
                conditionsTextarea.value = data.join("\n");
            } else {
                conditionsTextarea.value = "No skin conditions found.";
            }
        })
        .catch(error => {
            console.error("Error fetching skin conditions:", error);
            document.getElementById("conditions").value = "Error loading conditions.";
        });
}


function getSkinConsultation() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getSkinConsultation',
        dataType: 'json',
        success: function(data) {
            console.log("Skin Consultation:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedlifeStyleRecommendations = data.join('\n\n');
                document.getElementById("lifeStyleRecommendations").value = combinedlifeStyleRecommendations;
            } else {
                document.getElementById("lifeStyleRecommendations").value = "No lifeStyleRecommendations.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching IntegratedActionPlan:", error);
            document.getElementById("lifeStyleRecommendations").value = "Error loading lifeStyleRecommendations.";
        }
    });
}
function getIntegratedActionPlanforRiskConditions() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getIntegratedActionPlanforRiskConditions',
        dataType: 'json',
        success: function(data) {
            console.log("IntegratedActionPlan:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedIntegratedActionPlan = data.join('\n\n');
                document.getElementById("integratedActionPlans").value = combinedIntegratedActionPlan;
            } else {
                document.getElementById("integratedActionPlans").value = "No IntegratedActionPlan.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching IntegratedActionPlan:", error);
            document.getElementById("integratedActionPlans").value = "Error loading IntegratedActionPlan.";
        }
    });
}

function getSkinCareBased() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getSkinCareBased',
        dataType: 'json',
        success: function(data) {
            console.log("SkinCareBased:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedSkinCareBased = data.join('\n\n');
                document.getElementById("skinOrSleep").value = combinedSkinCareBased;
            } else {
                document.getElementById("skinOrSleep").value = "No skinOrSleep.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching IntegratedActionPlan:", error);
            document.getElementById("skinOrSleep").value = "Error loading skinOrSleep.";
        }
    });
}

function getSkinRecommendations() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getSkinRecommendations',
        dataType: 'json',
        success: function(data) {
            console.log("SkinRecommendations:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedSkinRecommedations = data.join('\n\n');
                document.getElementById("skinRecommedations").value = combinedSkinRecommedations;
            } else {
                document.getElementById("skinRecommedations").value = "No skinRecommedations.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching skinRecommedations:", error);
            document.getElementById("skinRecommedations").value = "Error loading skinRecommedations.";
        }
    });
}
function getDietRecommendations() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Skin/getDietRecommendations',
        dataType: 'json',
        success: function(data) {
            console.log("dietRecommendations:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedDietRecommendations = data.join('\n\n');
                document.getElementById("dietRecommendations").value = combinedDietRecommendations;
            } else {
                document.getElementById("dietRecommendations").value = "No dietRecommendations.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching dietRecommendations:", error);
            document.getElementById("dietRecommendations").value = "Error loading dietRecommendations.";
        }
    });
}
function addFamilyHistoryRow(event) {
    event.preventDefault();

    const tableBody = document.getElementById("family-history-body");
    const newRow = document.createElement("tr");
    newRow.style.backgroundColor = "#f2f2f2"; // Optional styling for new row

    // Helper to apply common styles to inputs
    function applyInputStyles(el) {
        el.className = "form-control";
        el.style.cssText = "width: 100%; padding: 5px; border-radius: 4px; border: 1px solid #ccc;";
    }

    // Create cells for the row
    const relationshipCell = document.createElement("td");
    const diseaseCell = document.createElement("td");
    const ageOfOnsetCell = document.createElement("td");
    const statusCell = document.createElement("td");
    const actionsCell = document.createElement("td");

    // Create Relationship dropdown
    const relationshipSelect = document.createElement("select");
    applyInputStyles(relationshipSelect);
    relationshipSelect.name = "relationship";

    const placeholderOption = document.createElement("option");
    placeholderOption.value = "";
    placeholderOption.textContent = "Select Relationship";
    relationshipSelect.appendChild(placeholderOption);

    // Populate the dropdown with relationship data from the server
    const xhr = new XMLHttpRequest();
    xhr.open("GET", "/LMS/Genetics/getAllRelation", true);
    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const data = JSON.parse(xhr.responseText);
            relationshipSelect.innerHTML = ""; // Clear the options first
            const newPlaceholder = document.createElement("option");
            newPlaceholder.value = "";
            newPlaceholder.textContent = "Select Relationship";
            relationshipSelect.appendChild(newPlaceholder);

            data.forEach(relation => {
                const option = document.createElement("option");
                option.value = relation;
                option.textContent = relation;
                relationshipSelect.appendChild(option);
            });
        }
    };
    xhr.send();

    // Create input fields for Disease and Age of Onset
    const diseaseInput = document.createElement("input");
    diseaseInput.type = "text";
    diseaseInput.name = "condition";
    applyInputStyles(diseaseInput);

    const ageOfOnsetInput = document.createElement("input");
    ageOfOnsetInput.type = "text";
    ageOfOnsetInput.name = "age_of_onset";
    applyInputStyles(ageOfOnsetInput);

    // Create Status dropdown
    const statusSelect = document.createElement("select");
    applyInputStyles(statusSelect);
    statusSelect.name = "status";
    statusSelect.innerHTML = `
        <option value="">Select Status</option>
        <option value="Consulted">Consulted</option>
    `;

    // Create Remove button
    const removeButton = document.createElement("button");
    removeButton.type = "button";
    removeButton.className = "btn btn-remove";
    removeButton.style.cssText = "padding: 5px 10px; background-color: #f44336; color: white; border: none; border-radius: 4px; cursor: pointer;";
    removeButton.textContent = "Remove";
    removeButton.onclick = () => {
        tableBody.removeChild(newRow); // Remove the row when the button is clicked
    };

    // Append inputs to cells
    relationshipCell.appendChild(relationshipSelect);
    diseaseCell.appendChild(diseaseInput);
    ageOfOnsetCell.appendChild(ageOfOnsetInput);
    statusCell.appendChild(statusSelect);
    actionsCell.appendChild(removeButton);

    // Append cells to row
    newRow.appendChild(relationshipCell);
    newRow.appendChild(diseaseCell);
    newRow.appendChild(ageOfOnsetCell);
    newRow.appendChild(statusCell);
    newRow.appendChild(actionsCell);

    // Append row to table body
    tableBody.appendChild(newRow);
}
function GetFamilyRow(rowNum) {
    var row = $('#family-history-body tr').eq(rowNum);

    if (!row || row.length === 0) {
        console.warn('Row not found at index:', rowNum);
        return null;
    }

    // Use a single consistent object
   
    var familyObject = {
    	    relation: row.find('select[name="relationship"]').val() || '',
    	    disease: row.find('input[name="condition"]').val() || '',
    	    age_of_onset: row.find('input[name="age_of_onset"]').val() || '',
    	    status: row.find('select[name="status"]').val() || ''
    	}; 

    return familyObject;
}

function GetAllRowsofFamilyObjects() {
    var familyObjects = [];

    $('#family-history-body tr').each(function (index) {
        var rowData = GetFamilyRow(index);
        if (rowData !== null) {
            familyObjects.push(rowData);
        }
    });

    return familyObjects;
}
function GetSkinRecommendationsValue() {
	var skinRecommedationsText=document.getElementById("skinRecommedations").value.trim();
    return skinRecommedationsText;
}
function GetDietRecommendationsValue() {
	var dietRecommendationsText=document.getElementById("dietRecommendations").value.trim();
    return dietRecommendationsText;
}
function GetAdditionaRemarksValue() {
	var additionaRemarksText=document.getElementById("additionaRemarks").value.trim();
    return additionaRemarksText;
}
function GetGeneralSkincareValue() {
	var skinGeneralSkincareText = document.getElementById("generalSkinCare").value.trim();
    return skinGeneralSkincareText;
}
function GetIntegratedActionPlanforRiskConditionsValue() {
	var skinIntegratedActionPlanText = document.getElementById("integratedActionPlans").value.trim();
    return skinIntegratedActionPlanText;
}
function GetSkinConditionsValue() {
    var skinConditionsText = document.getElementById("conditions").value.trim();
    return skinConditionsText;
}  
function GetSkinConsultationValue() {
	 var skinConsultationText = document.getElementById("lifeStyleRecommendations").value.trim();    
	 return skinConsultationText;
}  

function GetClinicalHistoryValue() {
    var clinicalHistoryText = document.getElementById("clinicalHistory").value.trim();
    return clinicalHistoryText;
}
function SetClinicalHistoryValue(value) {
	
    var textarea = document.getElementById("clinicalHistory");
    if (!textarea) {
        console.error("Textarea not found!");
        return;
    }
    console.log("Setting value:", value);  // Debug
    textarea.value = value;
}

function getSkinCareBasedValue() {
    var skinCareBasedText = document.getElementById("skinOrSleep").value.trim();
    return skinCareBasedText;
}


function sendAction(link, action) {
    console.log("Inside sendAction");
    console.log("link =", link);
    console.log("action =", action);

    const form = document.getElementById("SkinSleepSummaryReportPanel");

    if (!$("#SkinSleepSummaryReportPanel").valid()) {
        console.log("Form is not valid. Submitting normally.");
        form.submit();
        return;
    }

    const beneficiary_id = document.getElementById("beneficiary_id").value.trim();
    /*const brandName = document.getElementById("brand");*/
    if (!beneficiary_id) {
        alert("Beneficiary ID is missing.");
        return;
    }

    const version_type = 'v1';
    const reportType = 'skin';

    // Collect form data
    const clinicalHistoryText = GetClinicalHistoryValue();
    const FamilyObjects = GetAllRowsofFamilyObjects();
    const SkinRecommendationsText = GetSkinRecommendationsValue();
    const SkinAdditionaRemarksText = GetAdditionaRemarksValue();
    const GeneralSkincareText = GetGeneralSkincareValue();
    const IntegratedActionPlanText = GetIntegratedActionPlanforRiskConditionsValue();
    const SkinConditionsText = GetSkinConditionsValue();
    const DietRecommendationsText=GetDietRecommendationsValue();
    const skinOrSleepText = getSkinCareBasedValue();
    const SkinConsultationText = GetSkinConsultationValue();
    const brandName = document.getElementById("brand").value.trim();
    
    const formData = {
    action: action,
    beneficiaryId: beneficiary_id,
    version_type: version_type,
    reportType: reportType,
    clinicalHistory: clinicalHistoryText,
    familyHistory: JSON.stringify(FamilyObjects),
    skinRecommedations: SkinRecommendationsText,
    dietRecommendations: DietRecommendationsText,
    additionaRemarks: SkinAdditionaRemarksText, // spelling fixed to match Spring
    generalSkinCare: GeneralSkincareText,
    integratedActionPlans: IntegratedActionPlanText,
    conditions: SkinConditionsText,
    lifeStyleRecommendations: SkinConsultationText,
    skinOrSleep: skinOrSleepText,
   brandName: brandName
};

    $('#loadingImage').show();

    $.ajax({
        type: "POST",
        url: "saveSkinSummaryData.htm",
        data: $.param(formData),
        dataType: "json", 
        success: function(response) {
            console.log("Data submitted successfully:", response);
            $('#loadingImage').hide();

            if (action === "insert") {
                $('#insertRecord').hide();
                $('#updateRecord').show();

                GetSkinSummaryReportfilename(beneficiary_id, reportType);
            } else {
                $('#updateRecord').hide();
                $('#insertRecord').show();
                GetSkinSummaryReportfilename(beneficiary_id, reportType);
                
            }

            // Optionally: don't reload the page now, as PDF is shown
            // location.reload();
        },
        error: function(response) {
            $('#loadingImage').hide();
            console.error("Submission failed:", response);
            alert("Action cannot be performed. Please try again.");
        }
    });
}


function GetSkinSummaryReportfilename(beneficiary_id, reportType) {
	console.log("beneficiaryId="+beneficiary_id)

	$.ajax({
		type : 'POST',
		url : 'GetSkinSummaryReportfilename',
		data : {
			beneficiaryId : beneficiary_id,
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
function getClinicalHistory(beneficiaryId) {
    $.ajax({
        url: "/LMS/Skin/getClinicalHistory",
        type: "GET",
        data: {
            action: "update",
            beneficiaryId: beneficiaryId
        },
        dataType: "text",   // API returns plain text
        success: function(response) {
            console.log("Raw Response:", response);

            var cleaned = response.replace(/^"(.*)"$/, '$1');

            cleaned = cleaned.replace(/\\n/g, "\n");

            $("#clinicalHistory").val(cleaned || "");
        },
        error: function(xhr, status, error) {
            console.error("Error fetching clinical history:", error);
        }
    });
}
function getFamilyHistory(beneficiaryId) {
    $.ajax({
        url: "/LMS/Skin/getFamilyHistory",
        type: "GET",
        data: {  action: "update",
            beneficiaryId: beneficiaryId
        },
        dataType: "text",  // ❌ not json because backend gives string
        success: function(response) {
            console.log("Raw Response:", response);

            // Parse  twice
            let parsed = JSON.parse(response);  

            console.log("Parsed JSON:", parsed);

            const tableBody = document.getElementById("family-history-body");
            tableBody.innerHTML = "";

            if (parsed && parsed.length > 0) {
                parsed.forEach(item => {
                    let row = `
                        <tr>
                            <td><input type="text" value="${item.relation}" class="form-control" /></td>
                            <td><input type="text" value="${item.disease}" class="form-control" /></td>
                            <td><input type="text" value="${item.age_of_onset}" class="form-control" /></td>
                            <td><input type="text" value="${item.status}" class="form-control" /></td>
                            <td>
                                <button type="button" class="btn btn-sm btn-danger" onclick="removeFamilyHistoryRow(this)">Remove</button>
                            </td>
                        </tr>
                    `;
                    tableBody.insertAdjacentHTML("beforeend", row);
                });
            } else {
                tableBody.innerHTML = `<tr><td colspan="5">No family history found.</td></tr>`;
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching family history:", error);
        }
    });
}

