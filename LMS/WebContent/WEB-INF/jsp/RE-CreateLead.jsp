
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<%
	String context = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<title>LMS</title>
<link href="<%=context%>/css/jquery.datetimepicker.css" rel="stylesheet">
<link href="<%=context%>/css/style.default.css" rel="stylesheet">
<link href="<%=context%>/css/select2.css" rel="stylesheet">
<link href="<%=context%>/css/simplegrid.css" rel="stylesheet" />
<link href="<%=context%>/css/style.datatables.css" rel="stylesheet">
<link href="<%=context%>/css/dataTables.responsive.css" rel="stylesheet">
<link href="<%=context%>/css/dataTables.bootstrap.css" rel="stylesheet">
<link rel="stylesheet" type="text/css" href="<%=context%>/css/form.css">
<style type="text/css">
/* General styling */
body {
	font-family: 'Arial', sans-serif;
}

/* Form container */
#AddNewB2BLead {
	max-width: 1000px;
	margin: 50px auto;
	background-color: #f2f2f2;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.error {
	color: red; /* Change the color to red */
	font-size: 14px; /* Optional: adjust font size */
	margin-top: 5px; /* Optional: add spacing */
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

.basic-grey {
	margin-bottom: 60px;
	width: 1800px;
}

.basic-grey label {
	display: block;
	margin-bottom: 5px;
	color: #555;
}

*
/
/*  .basic-grey input[type="text"],
    .basic-grey input[type="email"],
    .basic-grey select,
    .basic-grey input[type="password"],
    .basic-grey input[type="number"] {
        width: calc(70% - 22px); /* Adjust as needed based on your layout */







        






padding












:






 






20
px












;
margin












:






 






15
px






 






0;
border












:






 






1
px






 






solid






 






#ccc












;
border-radius












:






 






4
px












;
box-sizing












:






 






border-box












;
font-size












:






 






16
px












;
display












:






 






inline-block












;
vertical-align












:






 






top












; /* Aligns input with label */
}
* /
	/* Button styling */
    .btn {
	padding: 12px 50px;
	background-color: #2980b9;
	color: white;
	border: none;
	cursor: pointer;
	border-radius: 4px;
	font-size: 16px;
	transition: background-color 0.3s ease;
}

.btn:hover {
	background-color: #3498db;
}

/* Responsive adjustments */
@media ( max-width : 1000px) {
	.basic-grey label, .basic-grey input[type="text"], .basic-grey input[type="email"],
		.basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]
		{
		width: 100%;
		display: block;
	}
}
#OtherCity
,
</style>




</head>
<body>
	</style>
</head>
<body>
	<div id="AddNewB2BLead" style="overflow: hidden;">
		<div>

			<div class="form">
				<form class="basic-grey" action="" method="POST" id="REleadform">
					<img id="REleadformclose"
						src="<%=request.getContextPath()%>/images/3.png" />
					<div class="col-4-12">

						<h1 align="center" style="margin-bottom: 8px; width: 104%;">
							<B>RE - Create Lead Form</B>
						</h1>
						<%
							String uri = request.getRequestURI();
							String pageName = uri.substring(uri.lastIndexOf("/") + 1);
							String getnamepage = pageName.split("\\.")[0];
						%>
						<div class="fieldgroup">
							<label><span>Client Name* :</span><input type="text"
								placeholder="Client Name" name="clientname" id="clientname"
								tabindex="7" value="${clientname}" maxlength="35"
								onkeypress="return /[A-Za-z\s]/.test(event.key)"></label>
						</div>
						<div class="fieldgroup">
							<label><span> Contact No* :</span><input type="text"
								placeholder="Contact No" name="contact"
								onkeypress="return /[0-9]/.test(event.key)" id="contact"
								value="${contno}" maxlength="15" tabindex="1"></label>
						</div>

						<div class="fieldgroup">
							<label><span> Alternate No :</span><input type="text"
								placeholder="Alternate No" name="alternate"
								onkeypress="return /[0-9]/.test(event.key)" id="alternate"
								value="${Alternate}" maxlength="15" tabindex="1"></label>
						</div>

						<div class="fieldgroup">
							<label><span>Query* :</span><input type="text"
								placeholder="Query" name="query" id="query" tabindex="7"
								value="${Query}" maxlength="10000000"
								onkeypress="return /[A-Za-z\s]/.test(event.key)"></label>
						</div>
						<div class="fieldgroup">
							<label> <span>Status* :</span> <select name="status"
								id="status" tabindex="7" onchange="toggleMemberId()">
									<option value="Indusite"
										${Status == 'Indusite' ? 'selected' : ''}>Indusite</option>
									<option value="Walkin" ${Status == 'Walkin' ? 'selected' : ''}>Walkin</option>
									<option value="Other" ${Status == 'Other' ? 'selected' : ''}>Other</option>
							</select>
							</label>
						</div>

						<div class="fieldgroup" id="memberIdField">
							<label> <span>Member Id / Indus Id* :</span> <input
								type="text" placeholder="Member Id / Indus Id" name="id"
								onkeypress="return /[0-9]/.test(event.key)" id="id"
								value="${Id}" maxlength="15" tabindex="1">
							</label>
						</div>


						<input type="hidden" name="pageName" id="pageName"
							value="<%=getnamepage%>" /> <input type="hidden" name="enabled"
							id="enabled" value="true" /> <input type="hidden" name="user"
							id="user" value="${loginuser}" />
						<div id="dtBox"></div>
						<BR> <span>&nbsp;</span><input type="submit"
							style="width: 20%; height: 35px; margin-left: 240px;"
							value="Submit" class="btn btn-primary" tabindex="11"
							id="btnsubmit"> <label id="submitButtonWait"
							style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please
							wait...</label> <label id="submitButtonError"
							style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error
							Occured while saving data, please check your input data . If
							issue persists, please contact your system administrator </label>
					</div>
				</form>

			</div>
		</div>

		<script src="<%=context%>/js/jquery-1.11.1.min.js"></script>
		<script src="<%=context%>/js/jquery-ui-1.10.3.min.js"></script>
		<script src="<%=context%>/js/jquery-migrate-1.2.1.min.js"></script>
		<script src="<%=context%>/js/jquery.datetimepicker.js"></script>
		<script src="<%=context%>/js/modernizr.min.js"></script>
		<script src="<%=context%>/js/pace.min.js"></script>
		<script src="<%=context%>/js/retina.min.js"></script>
		<script src="<%=context%>/js/jquery.dataTables.min.js"></script>
		<script src="<%=context%>/js/dataTables.bootstrap.js"></script>
		<script src="<%=context%>/js/select2.min.js"></script>
		<script type="text/javascript"
			src="<%=context%>/js/jquery-validate.js"></script>
		<script>
			$('#REleadformclose').click(function() {
				$('#REleadform').trigger("reset");
				$("#popupButtoncorp").prop("disabled", false);
				HideCreateCorpLeadForm();
				window.location.href = '/LMS/QuickLeads.htm?status=pending';
			});
			function HideCreateCorpLeadForm() {
				document.getElementById('AddNewB2BLead').style.display = "none";
			}

			$("#REleadform")
					.validate(
							{
								rules : {
									contact : {
										required : true,
										digits : true,
										maxlength : 15,
										minlength : 10
									},
									clientname : {
										required : true,
									},
									status : {
										required : true,
									},
									query : {
										required : true,
									},
								/* id : {
									required : true,
								},
								 */
								},
								messages : {
									contact : {
										required : 'Please Enter Mobile No.',
										digits : 'Please Enter a valid Cell No.',
										minlength : 'Please Enter at least 10 digits for Cell No.',
										maxlength : 'Please Enter no more than 15 digits for Cell No.',
									},
									clientname : {
										required : "Please Enter Client Name",
									},
									status : {
										required : "Please Enter Status",
									},
									query : {
										required : "Please Enter query",
									},
								/* id : {
									required : "Please Enter Member Id / Indus Id",
								}, */
								},

							});

			$('#btnsubmit').click(function(e) {
				e.preventDefault();
				var form = $('#REleadform');
				if (form.valid()) {
					// alert("Submitting... Please wait.");

					$.ajax({
						url : "submitRELead",
						type : "POST",
						data : $('#REleadform').serialize(),
						success : function() {
							$("#submit-message").text("");
							alert("Lead Submitted Successfully");
							$("#REleadform").trigger("reset");

						},
						error : function() {
							alert("An error occurred during form submission.");
						}
					});
				} else {
					alert("Please Fill All Details");
				}
			});

			function toggleMemberId() {
				var status = document.getElementById("status").value;
				var memberIdField = document.getElementById("memberIdField");

				if (status === "Indusite") {
					memberIdField.style.display = "block"; // Show the Member Id field
				} else {
					memberIdField.style.display = "none"; // Hide the Member Id field
				}
			}

			// Call the function on page load to check the initial state
			window.onload = function() {
				toggleMemberId();
			};
		</script>


		<!-- ------------------- End New Form ------------------------------------------------------------- -->
</body>
</html>