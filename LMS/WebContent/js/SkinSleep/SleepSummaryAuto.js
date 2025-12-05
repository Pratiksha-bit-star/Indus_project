document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("GetDataButton").addEventListener("click", getDataForSleepSummaryReport);
});
function getDataForSleepSummaryReport() {
    const beneficiaryIdElem = document.getElementById("beneficiary_id");

    if (!beneficiaryIdElem) {
        console.error("Input element with ID 'beneficiary_id' not found.");
        return;
    }

    const beneficiary_id = (beneficiaryIdElem.value || "").trim();
    const versionType = "v1"; // Default version

    console.log("beneficiaryId=" + beneficiary_id);
    console.log("versionType=" + versionType);

    $.ajax({
        type: 'GET',
        url: 'checkSleepSummaryReportExistence',
        data: {
        	beneficiary_id: beneficiary_id,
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

            if (typeof fetchAdditionalDetails === "function") {
                fetchAdditionalDetails(beneficiary_id, versionType); // pass versionType if needed
            }
        },
        error: function(response) {
            alert("Oops, something went wrong while checking summary report existence!");
            console.error(response);
        }
    });
} 
function fetchAdditionalDetails(beneficiaryId, versionType) {
   // getPersonalDetails(beneficiaryId, versionType);
    loadAndProcessBenificiaryResults(beneficiaryId, versionType);

    getGeneralRecommendation();
    loadChronotypeByBeneficiary(beneficiaryId, versionType);
}
function getPersonalDetails(beneficiary_id, version_type) {
    console.log("getPersonalDetails called");
    console.log("beneficiary_id = " + beneficiary_id);
    console.log("version_type = " + version_type);

    $.ajax({
        type: 'GET',
        url: '/LMS/Sleep/getPersonalDetails',
        data: {
            beneficiary_id: beneficiary_id,
            version_type: version_type
        },
        dataType: 'json',
        success: function(response) {
            console.log("AJAX response:", response);

            // ✅ If your backend returns a single object instead of an array
            if (response && typeof response === 'object') {
                var data = response;

                console.log("Barcode: " + data.BARCODE);
                console.log("Beneficiary ID: " + data.BENEFICARY_ID);
                console.log("EHR ID: " + data.EHR_ID);
                console.log("Name: " + data.NAME);
                console.log("Contact No: " + data.CONTACT_NO);
                console.log("Email ID: " + data.EMAIL_ID);
                console.log("Gender: " + data.SEX);
                console.log("Age:"+data.AGE);

                // Populate form fields
                $('#beneficiary_id').val(data.BENEFICARY_ID || '');
                $('#name').val(data.NAME || '');
                $('#age').val(data.AGE || ''); // Make sure AGE is added to backend if needed
                $('#gender').val(data.SEX || '');
               

            } else {
                console.warn("No personal details found.");
                alert("No personal details found.");
            }
        },
        error: function(xhr, status, error) {
            console.error("AJAX error:", status, error);
            alert("Error fetching personal details.");
        }
    });
}
function loadAndProcessBenificiaryResults(beneficiaryId, versionType) {
    console.log("inside loadAndProcessBenificiaryResults");

    if (!beneficiaryId || !versionType) {
        console.warn("Missing beneficiaryId or versionType");
        return;
    }

    const url = "/LMS/Sleep/getBenificiaryResult?beneficiary_id=" + encodeURIComponent(beneficiaryId)
              + "&version_type=" + encodeURIComponent(versionType);

    fetch(url)
        .then(response => response.json())
        .then(data => {
            console.log("API Response:", data);

            const conditionRows = document.getElementById("conditionRows");
            conditionRows.innerHTML = "";

            let hasLow = false;
            let hasTypical = false;
            let hasHigh = false;

            data.forEach(item => {
            	 const result = (item.result || "").trim();
            	 const disease = (item.disease || "").trim();
            	    
                if (result === "Low") hasLow = true;
                else if (result === "Typical") hasTypical = true;
                else if (result === "High") hasHigh = true;
                else if (result === "Low AND High") {
                    hasLow = true;
                    hasHigh = true;
                }

                if (result === "High") {
                    addConditionRow(disease);
                }
            });

            if (hasLow && !hasTypical && !hasHigh) {
                console.log("All results are Low");
                addConditionRow("All Low Risk");
            } else if (!hasLow && hasTypical && !hasHigh) {
                console.log("All results are Typical");
                addConditionRow("All Typical Risk");
            } else if (hasLow && !hasHigh && hasTypical) {
                console.log("Combination of Low and Typical results");
                addConditionRow("Mix of Typical and Low Risk");
            } else {
                console.log("Mixed or unhandled result types");
            }
        })
        .catch(error => {
            console.error("Error fetching or processing beneficiary result:", error);
        });
}
function addConditionRow(selectedCondition) {
    const conditionRows = document.getElementById("conditionRows");

    const row = document.createElement("tr");

    // Condition dropdown
    const conditionCell = document.createElement("td");
    const conditionSelect = document.createElement("select");
    conditionSelect.className = "form-control";
    conditionSelect.name = "conditions[]";
    conditionSelect.setAttribute("onchange", "getConditionRecommendation(event)");

    const defaultOption = document.createElement("option");
    defaultOption.value = "";
    defaultOption.text = "-- Select --";
    conditionSelect.appendChild(defaultOption);

    allConditions.forEach(condition => {
        const option = document.createElement("option");
        option.value = condition;
        option.text = condition;
        if (condition === selectedCondition) {
            option.selected = true;
        }
        conditionSelect.appendChild(option);
    });

    conditionCell.appendChild(conditionSelect);

    // DO's textarea
    const dosCell = document.createElement("td");
    const dosTextarea = document.createElement("textarea");
    dosTextarea.name = "dos";
    dosTextarea.className = "form-control";
    dosTextarea.placeholder = "Enter DO's here...";
    dosCell.appendChild(dosTextarea);

    // DON'Ts textarea
    const dontsCell = document.createElement("td");
    const dontsTextarea = document.createElement("textarea");
    dontsTextarea.name = "donts";
    dontsTextarea.className = "form-control";
    dontsTextarea.placeholder = "Enter DON'Ts here...";
    dontsCell.appendChild(dontsTextarea);

    row.appendChild(conditionCell);
    row.appendChild(dosCell);
    row.appendChild(dontsCell);

    conditionRows.appendChild(row);

    // Trigger auto-fill
    getConditionRecommendation({ target: conditionSelect });
}
function getConditionRecommendation(event) {
	console.log("event="+event)
    const selectElement = event.target;
    const selectedCondition = selectElement.value;

    const row = selectElement.closest("tr");
    const dosTextarea = row.querySelector("textarea[name='dos']");
    const dontsTextarea = row.querySelector("textarea[name='donts']");

    if (!selectedCondition) {
        dosTextarea.value = "";
        dontsTextarea.value = "";
        return;
    }

    $.ajax({
        type: "GET",
        url: "/LMS/Sleep/getConditionRecommendations", // ✅ Your server must support this
        data: { conditions: selectedCondition },
        dataType: "json",
        success: function(response) {
            if (response.conditionsDetails.length >= 2) {
                const dos = response.conditionsDetails[0].replace(/^Do's:\s*/i, '').trim();
                const donts = response.conditionsDetails[1].replace(/^Don'ts:\s*/i, '').trim();

                dosTextarea.value = dos;
                dontsTextarea.value = donts;
            } else {
                dosTextarea.value = "No Do's available.";
                dontsTextarea.value = "No Don'ts available.";
            }
        },
        error: function(xhr, status, error) {
            console.error("AJAX error:", status, error);
            dosTextarea.value = "Error loading Do's.";
            dontsTextarea.value = "Error loading Don'ts.";
        }
    });
}
const allConditions = [
    "Caffeine Related Insomnia",
    "Chronic Obstructive Airway Disease",
    "Narcolepsy (Excessive Daytime Sleepiness)",
    "Nocturnal Sleep Episodes",
    "Quality of Sleep",
    "Restless Leg Syndrome",
    "Sleep Apnea",
    "Snoring",
    "All Low Risk",
    "All Typical Risk",
    "Mix of Typical and Low Risk"
];
function getMicronutrientByChronotype(callback) {
    const selectedChronotype = document.getElementById("chronotype").value;

    $.ajax({
        type: "GET",
        url: "/LMS/Sleep/getMicronutrient",
        data: { chronotype: selectedChronotype },
        dataType: "json",
        success: function(response) {
            console.log("Micronutrient response:", response);

            if (response && response.micronutrients && response.micronutrients.length === 3) {
                // Extract and clean up the recommendations
                const lifestyle = response.micronutrients[0].replace(/^Lifestyle:\s*/i, '').trim();
                const sleep = response.micronutrients[1].replace(/^Sleep:\s*/i, '').trim();
                const diet = response.micronutrients[2].replace(/^Diet:\s*/i, '').trim();

                // Set values into textareas inside your table
                document.getElementById("lifestylerecommendations").value = lifestyle;
                document.getElementById("sleeprecommendations").value = sleep;
                document.getElementById("dietrecommendations").value = diet;
            }

            if (callback) callback(); // Optional callback
        },
        error: function(xhr, status, error) {
            console.error("Error fetching micronutrient details:", error);
            if (callback) callback(); // Optional callback on error
        }
    });
}
function getGeneralRecommendation() {
	
    $.ajax({
        type: 'GET',
        url: '/LMS/Sleep/getSleepGeneralRecommendations',
        dataType: 'json',
        success: function(data) {
            console.log("General Recommendations:", data);
            if (Array.isArray(data) && data.length > 0) {
                const combinedRecommendations = data.join('\n\n');
                document.getElementById("generalrecommendations").value = combinedRecommendations;
            } else {
                document.getElementById("generalrecommendations").value = "No general recommendations found.";
            }
        },
        error: function(xhr, status, error) {
            console.error("Error fetching general recommendations:", error);
            document.getElementById("generalrecommendations").value = "Error loading recommendations.";
        }
    });
}
function loadChronotypeByBeneficiary(beneficiaryId, versionType) {
    if (!beneficiaryId || !versionType) {
        console.warn("Beneficiary ID or version type is missing.");
        return;
    }

    const url = "/LMS/Sleep/getResultByBenificiary?beneficiary_id=" + encodeURIComponent(beneficiaryId)
                + "&version_type=" + encodeURIComponent(versionType);

    fetch(url)
        .then(response => response.json())
        .then(data => {
            console.log("Sleep result:", data);
            if (Array.isArray(data) && data.length > 0) {
                const chronotypeValue = data[0]; // Use the first result
                const chronotypeSelect = document.getElementById("chronotype");

                // Ensure dropdown contains the option
                const optionExists = Array.from(chronotypeSelect.options)
                                          .some(option => option.value === chronotypeValue);

                if (optionExists) {
                    chronotypeSelect.value = chronotypeValue;
                    chronotypeSelect.dispatchEvent(new Event('change')); // Optional
                } else {
                    console.warn("Chronotype value not found in dropdown:", chronotypeValue);
                }
            } else {
                console.log("No chronotype result found for beneficiary.");
            }
        })
       
}
function gatherPersonalDetails() {
    const personalDetails = {
        name: document.getElementById('name').value.trim() || '',
        age: document.getElementById('age').value.trim() || '',
        gender: document.getElementById('gender').value.trim() || '',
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
function GetClinicalHistoryObject() {
    var ClinicalHistoryObject = {};

    var clinicalHistoryText = document.getElementById("clinicalHistory").value.trim();
    ClinicalHistoryObject.clinicalHistory = clinicalHistoryText;

    return ClinicalHistoryObject;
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

function GetGeneralRecommendationObject() {
    var generalRecommendationText = document.getElementById("generalrecommendations").value.trim();

    var GeneralRecommendationObject = {
        generalRecommendation: generalRecommendationText
    };

    return GeneralRecommendationObject;
}

function GetChronotypeRecommendationsObject() {
    var chronotype = document.getElementById("chronotype").value.trim();
    var lifestyle = document.getElementById("lifestylerecommendations").value.trim();
    var sleep = document.getElementById("sleeprecommendations").value.trim();
    var diet = document.getElementById("dietrecommendations").value.trim();

    var ChronotypeRecommendationsObject = {
        chronotype: chronotype,
        lifestyleRecommendations: lifestyle,
        sleepRecommendations: sleep,
        dietRecommendations: diet
    };

    return ChronotypeRecommendationsObject;
}
const ChronotypeRecommendationsObject = {
	    chronotype: chronotype,
	    lifestyleRecommendations: lifestyle,
	    sleepRecommendations: sleep,
	    dietRecommendations: diet
	};



function GetConditionRecommendationObject(row) {
    const conditions = row.querySelector("select[name='conditions[]']").value.trim();
    const dos = row.querySelector("textarea[name='dos']").value.trim();
    const donts = row.querySelector("textarea[name='donts']").value.trim();

    return {
        conditions: conditions,
        dos: dos,
        donts: donts
    };
}

// Collect and log all condition recommendations
function collectAllConditionRecommendations() {
const rows = document.querySelectorAll("#conditionRows tr");
const allData = [];

rows.forEach(row => {
    const conditionData = GetConditionRecommendationObject(row);
    if (conditionData) {
        allData.push(conditionData);
    }
});

console.log("Condition Recommendations:", allData);
return allData;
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




function GetClinicalHistoryValue() {
    var clinicalHistoryText = document.getElementById("clinicalHistory").value.trim();
    return clinicalHistoryText;
}
function GetGeneralRecommendationValue() {
	var generalRecommendationText=document.getElementById("generalrecommendations").value.trim();
    return generalRecommendationText;
}
function sendAction(link, action) {
  
    const form = document.getElementById("SkinSleepSummaryReportPanel");

    // Validate form using jQuery Validation Plugin
    if (!$("#SkinSleepSummaryReportPanel").valid()) {
        console.log("Form is not valid. Submitting normally.");
        form.submit(); // Optional fallback
        return;
    }

    const beneficiary_id = document.getElementById("beneficiary_id").value.trim();
    if (!beneficiary_id) {
        alert("Beneficiary ID is missing.");
        return;
    }
    console.log("beneficiary_id =", beneficiary_id);

    const version_type = 'v1';
    const reportType = 'sleep';
    console.log("version_type =", version_type);

    // Collect data
    const personalData = gatherPersonalDetails();
    const ClinicalHistoryObjects = GetClinicalHistoryObject();
    const FamilyObjects = GetAllRowsofFamilyObjects();
    console.log("FamilyObjects="+FamilyObjects)
    const GeneralRecommendationObject = GetGeneralRecommendationObject();
    const ChronotypeRecommendationsObject = GetChronotypeRecommendationsObject();
    const ConditionRecommendationObjects = collectAllConditionRecommendations();
    const chronotype = document.getElementById("chronotype").value.trim();
    const lifestyle = document.getElementById("lifestylerecommendations").value.trim();
    const sleep = document.getElementById("sleeprecommendations").value.trim();
    const diet = document.getElementById("dietrecommendations").value.trim();
    const clinicalHistoryText = GetClinicalHistoryValue();
    const generalRecommendationText=GetGeneralRecommendationValue();
    const brandName = document.getElementById("brand").value.trim();
    console.log("Collected data ready for submission...");

    const formData = {
        action: action,
        reportType:reportType,
        beneficiaryId: beneficiary_id,
        version_type: version_type,
        personalData: JSON.stringify(personalData),
        clinicalHistory: clinicalHistoryText, 
        familyHistory: JSON.stringify(FamilyObjects),
        generalrecommendations: generalRecommendationText,
        conditionsRecommendations_json: JSON.stringify(ConditionRecommendationObjects),
        chronotype: chronotype,
        lifestylerecommendations: lifestyle,
        sleeprecommendations: sleep,
        dietrecommendations: diet,
        brandName:brandName
        
    };

    $('#loadingImage').show();

    $.ajax({
        type: "POST",
        url: "/LMS/Sleep/saveSleepSummaryData",
        data: $.param(formData), // send as x-www-form-urlencoded
        dataType: "html", // ModelAndView will return HTML or PDF
        success: function(response) {
            $('#loadingImage').hide();
            console.log("Report successfully generated.");
            if (action === "insert") {
                $('#insertRecord').hide();
                $('#updateRecord').show();
                GetSleepSummaryReportfilename(beneficiary_id);
            } else {
                $('#updateRecord').hide();
                $('#insertRecord').show();
            }
        },
        error: function(xhr) {
            $('#loadingImage').hide();
            alert("Error occurred while saving data.");
            console.error(xhr.responseText);
        }
    });
}

// 🔽 Fetch generated PDF filename and display
function GetSleepSummaryReportfilename(beneficiaryId) {
    console.log("Fetching PDF filename for beneficiary:", beneficiaryId);

    $.ajax({
        type: 'POST',
        url: 'GetSleepSummaryReportfilename',
        data: {
            beneficiaryId: beneficiaryId
        },
        async: false,
        cache: false,
        success: function(data) {
            console.log("PDF filename received:", data);
            $('#SummarypdfFrame').show();
            $('#SummarypdfFrame').attr("src", "readSleepSummaryPdf?pdfFileName=" + data);
            $('#loadingImage').hide();
        },
        error: function(response) {
            alert("Network Issue: Please Try again");
            $('#loadingImage').hide();
        }
    });
}


