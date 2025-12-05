<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<style>
body {
	font-family: 'Arial', sans-serif;
}

#AddNewLeadForm {
	background-color: #222222 .;
	padding: 20px;
	overflow: scroll;
}

.basic-grey input[type="text"], .basic-grey input[type="email"],
	.basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]
	{
	height: 40px;
	border: 1px solid #ccc;
	background-color: #fff;
	padding: 10px;
	box-sizing: border-box;
	margin-bottom: 10px;
}

.basic-grey label>span {
	font-size: 14px;
	font-weight: bold;
	color: #333;
}

.btn-submit {
	width: 100%;
	padding: 15px;
	background-color: #3498db;
	color: #fff;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	font-size: 16px;
}

.error {
	color: red;
	font-size: 12px;
}

#OtherCountry, #state_others, #OtherCity, #newInsuranceInput,
	#OtherTreatment, #EDD {
	margin-left: 192px; /* Adjust the margin value as needed */
}
</style>
<script type="text/javascript">
	$(document).ready(function() {
		$("#familyDiv").show();
	});
</script>
<div id="AddNewLeadForm" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" action="processUpdateForm" method="post"
				id="sbtform">

				<i id="close" onclick="closeFunction()"
					style="cursor: pointer; color: red; font-size: 15px; position: absolute; right: 200px; top: 70px;">&#x2716;</i>

				<h1 align="center" style="margin-bottom: 6px;">HCT Update Lead
					Form</h1>

				<div class="form-container"
					style="display: flex; justify-content: space-between; gap: 20px;">

					<!-- Left Section -->
					<div class="fieldgroup" style="display: none;">
						<label> <span>Record_id :</span> <input maxlength="100"
							type="text" placeholder="record id" name="recordid" id="recordid"
							tabindex="3">
						</label>
					</div>

					<div class="form-left" style="flex: 1;">
						<div class="fieldgroup">
							<label for="orgnizationName"> <span>Organization
									Name* :</span> <input maxlength="20" type="text"
								placeholder="Company Name" name="companyname"
								id="companyname_corpupdate" tabindex="1">
							</label>
						</div>

						<div class="fieldgroup">
							<label> <span>Email :</span> <input maxlength="100"
								type="text" placeholder="Email" name="email" id="email_b2b"
								tabindex="3">
							</label>
						</div>
						<div class="fieldgroup">
							<label> <span>Contact No :</span> <input maxlength="100"
								type="text" placeholder="record id" name="contact_no"
								id="contact_no" tabindex="3"  readonly="readonly">
							</label>
						</div>
						<div class="fieldgroup">
							<label><span>Patient First Name* :</span> <input
								maxlength="49" type="text" placeholder="First Name"
								name="clname" id="clname_b2b" tabindex="4" required="required"
								onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))">
							</label>
						</div>

						<div class="fieldgroup">
							<label><span>Middle Name:</span> <input maxlength="49"
								type="text" placeholder="Middle Name" name="Middle_Name"
								id="Middle_Name" tabindex="4"
								onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))">
							</label>
						</div>

						<div class="fieldgroup">
							<label><span>Last Name* :</span> <input maxlength="49"
								type="text" placeholder="Last Name" name="Last_Name"
								id="Last_Name" tabindex="4" required="required"
								onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))">
							</label>
						</div>
						<div class="fieldgroup">
							<label><span>Sub Status* :</span> <select id="s_status"
								name="listsustatus" tabindex="13">

									<option value="Assign To HCT">Assign To HCT</option>
							</select> </label>
						</div>
						<div class="fieldgroup">
							<label><span>Specialty* :</span> <select
								name="Treatment_Requirement" id="Treatment_Requirement"
								tabindex="5" required="required" onchange="treatement(this)">
									<option value="" selected>----Select------</option>
							</select> </label>
						</div>

						<div class="fieldgroup">
							<label><span>Country* :</span> <select name="Country"
								id="Country" tabindex="5" required="required"
								onchange="checkOtherCountry(this)">
									<option value="" selected>----Select------</option>
									<c:forEach items="${allcountry}" var="Country">
										<option value="${Country}">${Country}</option>
									</c:forEach>
									<option value="Other">Other</option>
							</select> <input type="text" placeholder="Enter Country"
								name="OtherCountry" id="OtherCountry" tabindex="6"
								style="display: none;"> </label>
						</div>
					</div>

					<!-- Right Section -->
					<div class="form-right" style="flex: 1;">
						<div class="fieldgroup">
							<label><span>State* :</span> <select name="State_Name"
								id="state_Name" tabindex="5" required="required">
									<option value="" selected>----Select------</option>
							</select> </label>
						</div>

						<div class="fieldgroup">
							<label><span>City* :</span> <select name="City" id="City"
								tabindex="5" required="required" onchange="checkOther(this)">
									<option value="" selected>----Select------</option>
							</select> <input type="text" placeholder="Enter City" name="OtherCity"
								id="OtherCity" tabindex="6" style="display: none;"> </label>
						</div>

						<div class="fieldgroup">
							<label><span>Query* :</span> <textarea maxlength="699"
									placeholder="Query" name="query" id="query" tabindex="6"></textarea>
							</label>
						</div>

						<div class="fieldgroup">
							<label><span>Create Lead Date* :</span> <input
								type="text" placeholder="Followup Date" name="lead_datename"
								id="followupDate" tabindex="20" required="required"> </label>
						</div>

						<div class="fieldgroup">
							<label><span>Insurance Name* :</span> <select
								name="Insurance_Name" id="Insurance_Name" tabindex="5"
								required="required" onchange="toggleInputBox()">
									<option value="" selected>----Select------</option>
									<c:forEach items="${InsuranceNames}" var="Insurance_Name">
										<option value="${Insurance_Name}">${Insurance_Name}</option>
									</c:forEach>
									<option value="new">Other</option>
							</select> </label>
							<div id="newInsuranceInput"
								style="margin-left: 87px; width: 100%; display: none;">
								<input type="text" name="NewInsurance" id="NewInsurance" />
							</div>
						</div>

						<!-- <div class="fieldgroup">
							<label><span>Specialty* :</span> <select name="Specialty"
								id="Specialty" tabindex="5" required="required">
									<option value="" selected>----Select------</option>
							</select> </label>
						</div> -->
						<div class="fieldgroup">
							<label for="approximateCost"><span>Approx. Cost
									Est. (AED) * :</span></label> <input type="number"
								placeholder="Approximate Cost (AED)" name="Approximate_Cost"
								id="Approximate_Cost" tabindex="20" required="required">
						</div>

						<div class="fieldgroup" style="position: relative;">
							<input type="button"
								style="width: 30%; height: 35px; position: absolute; right: 85px;"
								value="Submit" class="btn btn-primary" tabindex="24"
								id="btnsubmit">
						</div>


					</div>
				</div>
			</form>
		</div>
	</div>
</div>

</form>
<script>
	function closeFunction() {
		/*   var contentBox = document.getElementById("AddNewLeadForm");
		  if (contentBox) {
		      contentBox.style.display = "none"; // Hide the content box
		  } */
		document.getElementById('AddNewLeadForm').style.display = "none";
		$('#tableContainer').css('display', 'block');
		$(".pageheader").css('display', 'block');
		$(".leftpanel").css("display", "block");
		$(".mainwrapper").css('background-color', 'white');
		var styleElem = document.head.appendChild(document
				.createElement("style"));

		styleElem.innerHTML = ".mainwrapper:before {border-right: 1px solid #e7e7e7 !important;}";
	}
	function toggleInputBox() {
		var select = document.getElementById("Insurance_Name");
		var inputDiv = document.getElementById("newInsuranceInput");
		var input = document.getElementById("NewInsurance");

		if (select.value === "new") {
			inputDiv.style.display = "block";
			input.required = true; // If you want to make it required
		} else {
			inputDiv.style.display = "none";
			input.required = false; // If you want to make it optional
		}
	}
</script>
<script>
	function checkOther(select) {
		var otherCityInput = document.getElementById("OtherCity");
		if (select.value === "Other") {
			otherCityInput.style.display = "block";
			otherCityInput.required = true;
		} else {
			otherCityInput.style.display = "none";
		}
	}
</script>
<script>
	function treatement(select) {
		var TreatementInput = document.getElementById("EDD");
		if (select.value === "Maternity") {
			TreatementInput.style.display = "block";
			TreatementInput.required = true; // If you want to make it required

		} else {
			TreatementInput.style.display = "none";
		}
		var otherInput = document.getElementById("OtherTreatment");
		if (select.value === "Other") {
			otherInput.style.display = "block";
			otherInput.required = true; // If you want to make it required
		} else {
			otherInput.style.display = "none";
		}

	}
</script>
<script>
	$(function() {
		$("#EDD").datepicker({
			dateFormat : 'yy-mm-dd'
		});
		// Initialize the datepicker
		$("#EDD").datepicker();

		// Set the default date to today
		// $("#EDD").datepicker("setDate", new Date());
	});
</script>
<script>
	function checkOtherCountry(select) {
		var otherCountryInput = document.getElementById("OtherCountry");
		if (select.value === "Other") {
			otherCountryInput.style.display = "block";
			otherCountryInput.required = true
		} else {
			otherCountryInput.style.display = "none";
		}
	}
</script>
<script>
	$(document)
			.ready(
					function() {
						$("#sbtform").validate({
							errorClass : "error",
							rules : {
								Patient_Name : {
									required : true
								},
								Last_Name : {
									required : true
								},
								Specialty : {
									required : true
								},
								Treatment_Requirement : {
									required : true
								},
								Country : {
									required : true
								},
								State_Name : {
									required : true
								},
								City : {
									required : true
								},
								lead_datename : {
									required : true
								},
							},
							messages : {
								Patient_Name : {
									required : 'Please enter patient name.'
								},
								Last_Name : {
									required : "Please enter last name",
								},
								Specialty : {
									required : "Please select speciality",
								},
								Treatment_Requirement : {
									required : "Please enter treatment"
								},
								Country : {
									required : "Please select country",
								},
								State_Name : {
									required : "Please select state",
								},
								City : {
									required : "Please select city",
								},
								lead_datename : {
									required : "Please select lead"
								},
							},
						/*   submitHandler: function(form) {
						   	   form.submit();
						   }  */
						});
						$('#Country')
								.change(
										function() {
											var data = $(this).val();
											var formdata = {
												Id : data
											};
											$
													.ajax({
														type : 'get',
														url : 'getStates',
														data : formdata,
														datatype : 'json',
														success : function(data) {
															var arr = [];
															const set = new Set(
																	[ data ]);
															var data1 = Array
																	.from(set);
															var array_c = data1[0]
																	.split(",");
															$('#state_Name')
																	.empty();
															$('#state_Name')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "",
																						text : "----Select------"
																					}));

															for (var i = 0; i < array_c.length; i++) {
																if (array_c[i]
																		.replace(
																				/[^a-z0-9\s]/gi,
																				'')
																		.replace(
																				/[_\s]/g,
																				' ') != "") {
																	$(
																			'#state_Name')
																			.append(
																					$(
																							'<option>',
																							{

																								value : array_c[i]
																										.replace(
																												/[^a-z0-9\s]/gi,
																												'')
																										.replace(
																												/[_\s]/g,
																												' '),
																								text : array_c[i]
																										.replace(
																												/[^a-z0-9\s]/gi,
																												'')
																										.replace(
																												/[_\s]/g,
																												' ')

																							}));
																}
															}

															$('#state_Name')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "Other",
																						text : "Other"
																					}));

														},
														error : function(error) {
															alert(error);
														}
													});
										});

						$('#state_Name')
								.change(
										function() {
											var selectedState = $(this).val();
											if (selectedState === "Other") {
												$("#state_others").css(
														'display', 'block');
												$("#state_others").prop(
														"required", true);
											} else {
												$("#state_others").css(
														'display', 'none');
											}
											var formdata = {
												Id : selectedState
											};
											$
													.ajax({
														type : 'get',
														url : 'getCity',
														data : formdata,
														datatype : 'json',
														success : function(data) {

															var arr = [];
															const set = new Set(
																	[ data ]);
															var data1 = Array
																	.from(set);
															var array_c = data1[0]
																	.split(",");
															console
																	.log(array_c);
															$('#City').empty();
															$('#City')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "",
																						text : "----Select------"

																					}));

															for (var i = 0; i < array_c.length; i++) {
																if (array_c[i]
																		.replace(
																				/[^a-z0-9\s]/gi,
																				'')
																		.replace(
																				/[_\s]/g,
																				' ') != "") {
																	$('#City')
																			.append(
																					$(
																							'<option>',
																							{
																								value : array_c[i]
																										.replace(
																												/[^a-z0-9\s]/gi,
																												'')
																										.replace(
																												/[_\s]/g,
																												' '),
																								text : array_c[i]
																										.replace(
																												/[^a-z0-9\s]/gi,
																												'')
																										.replace(
																												/[_\s]/g,
																												' ')
																							}));
																}
															}

															$('#City')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "Other",
																						text : "Other"
																					}));
														},
														error : function(error) {
															alert(error);
														}
													});
										});

						$('#Specialty')
								.change(
										function() {
											var selectedState = $(this).val();
											if (selectedState === "Other") {
												//  $("#state_others").css('display','block');
												//$("#state_others").prop("required", true);
											} else {
												// $("#state_others").css('display','none');
											}
											var formdata = {
												Id : selectedState
											};
											$
													.ajax({
														type : 'get',
														url : 'getTreatment',
														data : formdata,
														datatype : 'json',
														success : function(data) {

															var arr = [];
															const set = new Set(
																	[ data ]);
															var data1 = Array
																	.from(set);
															var array_c = data1[0]
																	.split(",");
															console
																	.log(array_c);
															$(
																	'#Treatment_Requirement')
																	.empty();
															$(
																	'#Treatment_Requirement')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "",
																						text : "----Select------"

																					}));

															for (var i = 0; i < array_c.length; i++) {

																$(
																		'#Treatment_Requirement')
																		.append(
																				$(
																						'<option>',
																						{
																							value : array_c[i]
																									.replace(
																											/[^a-z0-9\s]/gi,
																											'')
																									.replace(
																											/[_\s]/g,
																											' '),
																							text : array_c[i]
																									.replace(
																											/[^a-z0-9\s]/gi,
																											'')
																									.replace(
																											/[_\s]/g,
																											' ')
																						}));
															}

															$(
																	'#Treatment_Requirement')
																	.append(
																			$(
																					'<option>',
																					{
																						value : "Other",
																						text : "Other"
																					}));
														},
														error : function(error) {
															alert(error);
														}
													});
										});

					});
</script>

<script>
	$('#btnsubmit').click(function(e) {
		var form = $('#sbtform');

		if (form.valid()) {
			/* e.preventDefault(); */

			$.ajax({
				url : "processUpdateForm",
				type : "POST",
				data : $('#sbtform').serialize(),
				success : function(data) {
					alert("Lead Submitted Successfully");
					$("#sbtform").trigger("reset");
					// Whatever you want to do after the form is successfully submitted
					location.reload();
				},
				error : function(data) {

					// Some error in ajax call	
					alert("some Error");
				}
			});
		} else {
			$('#sbtform').validate();
			// alert("Form not submitted");
		}

	});
</script>
<script>
	$('#corpleadformclose').click(function() {
		$('#sbtform').trigger("reset");
		$("#popupButtoncorp").prop("disabled", false);
		HideCreateCorpLeadForm();
		window.location.href = '/LMS/HomeCountryTreatment/HCTQuickLeads';

	});
	function HideCreateCorpLeadForm() {
		document.getElementById('AddNewLeadForm').style.display = "none";
	}
</script>

<script>
	document.getElementById('State_Name').addEventListener('change',
			function() {
				var stateId = this.value;
				fetchCities(stateId); // Call a function to send the state ID to the controller
			});

	function fetchCities(stateId) {
		$.ajax({
			url : 'getCity', // Replace with your controller URL
			method : 'GET', // Use the appropriate HTTP method (POST or GET)
			data : {
				stateId : stateId
			}, // Send the state ID as data
			success : function(response) {
				// Handle the response from the server (if any)
			},
			error : function(error) {
				console.error('Error:', error);
			}
		});
	}
</script>

</div>
</div>
</div>
</body>
</html>