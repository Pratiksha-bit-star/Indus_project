
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<title>LMS</title>
<link href="<%= context%>/css/jquery.datetimepicker.css"
	rel="stylesheet">
<link href="<%= context%>/css/style.default.css" rel="stylesheet">
<link href="<%= context%>/css/select2.css" rel="stylesheet">
<link href="<%= context%>/css/simplegrid.css" rel="stylesheet" />
<link href="<%= context%>/css/style.datatables.css" rel="stylesheet">
<link href="<%= context%>/css/dataTables.responsive.css"
	rel="stylesheet">
<link href="<%= context%>/css/dataTables.bootstrap.css" rel="stylesheet">
<link rel="stylesheet" type="text/css" href="<%= context%>/css/form.css">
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
				<form class="basic-grey" action="" method="POST" id="newb2bleadform">
					<img id="corpleadformclose"
						src="<%= request.getContextPath()%>/images/3.png" />
					<div class="col-4-12">

						<h1 align="center" style="margin-bottom: 8px; width: 104%;">
							<B>B2B Create Lead Form</B>
						</h1>
						<% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];                             
         %>
        <div style="display: flex; margin-left: 174px; align-items: center; font-size: 16px;">
    <label><span><b>Location*:</b></span></label>
    <label style="margin-left: 10px;">
        <input type="radio" name="location" value="india" tabindex="1"> India
    </label>
    <label style="margin-left: 10px;">
        <input type="radio" name="location" value="other" tabindex="2"> Other
    </label>
    <div class="error" style="color: red; margin-top: 10px; display: none;"></div> <!-- Error message will be placed here -->
</div>



						<div class="fieldgroup">
							<label><span> Contact No* :</span><input type="text"
								placeholder="Contact No" name="contact"
								onkeypress="return /[0-9]/.test(event.key)" id="contact"
								value="${contno}" maxlength="15" tabindex="1"></label>
						</div>

						<div class="fieldgroup">
							<label><span>Email :</span><input type="text"
								placeholder="Email" name="email" id="email" tabindex="3"
								value="${femail}" maxlength="35"></label>
						</div>
						<div class="fieldgroup">
							<label><span>Contact Person* :</span><input type="text"
								placeholder="Contact Person" name="clname" id="clname"
								maxlength="35" tabindex="4"
								onkeypress="return /[A-Za-z\s]/.test(event.key)" required>
							</label>
						</div>

						<div class="fieldgroup">
							<label><span>Country* :</span> <select name="Country"
								id="Country" tabindex="5" required="required">
									<option value="" selected>----Select------</option>
									<c:forEach items="${allcountry}" var="Country">
										<option value="${Country}">${Country}</option>
									</c:forEach>
									
							</select> <%-- <input type="text" placeholder="Enter Country"
								name="OtherCountry" id="OtherCountry" tabindex="6"
								onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))"
								style="display: none;"> --%> </label>
						</div>
						<div class="fieldgroup">
							<label><span>City*:</span> <select name="citylist"
								id="city_b2b" tabindex="5" required="required"
								onchange="checkOther(this)">
									<option value="" selected>----Select------</option>
							</select> <input type="text" placeholder="Enter City" name="OtherCity"
								id="OtherCity" tabindex="6"
								onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))"
								style="display: none; margin-left: 240px; width: 435px;">
							</label>
						</div>
						<div class="fieldgroup">
							<label><span>Company Name* :</span><input type="text"
								placeholder="Company Name" name="companyname" id="companyname"
								tabindex="7" value="${companyname}" maxlength="35"
								onkeypress="return /[A-Za-z\s]/.test(event.key)"></label>
						</div>
						<div class="fieldgroup">
							<label><span>Sub Status* :</span> <select
								name="listsustatus" id="listsustatus" tabindex="15">
									<option value="Assign To B2B">Assign To B2B</option>

							</select> </label>
						</div>






						<div class="fieldgroup">
							<label for="How_Can_We_Help"><span>How Can We
									Help* :</span></label> <select name="query" id="query" tabindex="20">
								<option value="" selected>Select</option>
								<option value="End to End Genetic Testing Services">
									End to End Genetic Testing Services</option>
									<option value="Genetic Data Analysis and Reporting Solution">
									Genetic Data Analysis and Reporting Solution</option>
									<option value="Customizable Solution">Customizable
									Solution</option>
									<option value="Genetic Counselling Services">Genetic Counselling Services
									</option>
								<option value="Report API Integration/Web services">
									Report API Integration/Web services</option>
								<option value="Mobile App Development Services">Mobile App Development Services
									</option>
								<option value="Consultation Support">Consultation Support</option>
								<option value="Training & On-Boarding">
									Training & On-Boarding</option>
								<option value="Research Analysis/Services ">
									Research Analysis/Services </option>
								
								<!-- <option value="Report API integration/Web Services">Report
									API integration/Web Services</option>
								<option value="Research Analysis/Services">Research
									Analysis/Services</option> -->
							</select>
						</div>

						<div class="fieldgroup">
							<label for="HEALTH_CARE_TYPE"><span>Health Care
									Type :</span></label> <select id="HEALTH_CARE_TYPE" name="HEALTH_CARE_TYPE"
								tabindex="8">
								<option value="" selected>Select</option>
								<option value="Hospital">Hospital</option>
								<option value="Laboratory">Laboratory</option>
								<option value="Physician">Physician</option>
								<option value="Corporate">Corporate</option>
								<option value="Pharmacy">Pharmacy</option>
							</select>
						</div>

						<div class="fieldgroup">
							<label><span>create Lead Date* :</span><input type="text"
								placeholder="Followup Date" name="fdatename" id="followupDate1"
								tabindex="20"></label>
						</div>
						<div class="fieldgroup" style="display: none">
							<label> <span>FollowUp Time* :</span> <input type="text"
								id="followupTime" name="fdatetime" class="timepicker"
								placeholder="hh:mm" tabindex="21">
							</label>
						</div>



						<div class="fieldgroup" style="display: none;">
							<label><span>Lead Date* :</span><input type="text"
								placeholder="Lead Date" name="ldate" readonly="readonly"
								id="datepickerLeadDate" tabindex="8" /></label>
						</div>
						<div class="fieldgroup" style="display: none;">
							<label><span>Created By* :</span> <select
								name="createdBy" id="createdBy" tabindex="9">
									<option value="${loginuser1}">${loginuser1}</option>
							</select> </label>
						</div>
						<div class="fieldgroup" style="display: none;">
							<label><span>Caller Name* :</span> <select
								name="callerlist" id="callerlist" tabindex="9">
									<option value="${loginuser}">${loginuser}</option>
							</select> </label>
						</div>
						<div class="fieldgroup" style="display: none;">
							<label><span>Distributed To* :</span> <select
								name="dislistemp" id="dislistemp" tabindex="10">
									<c:forEach items="${distby}" var="caller">
										<c:choose>
											<c:when test="${caller eq loginuser}">
												<option selected value="${caller}">${caller}</option>
											</c:when>
											<c:otherwise>
												<option value="${caller}">${caller}</option>
											</c:otherwise>
										</c:choose>
									</c:forEach>
							</select> </label>
						</div>
						<div class="fieldgroup" id="disableid1" style="display: none;">
							<label><span>Disable :</span> <select id="disableid"
								name="disableid" tabindex="11">
									<option value="1" selected>Enable</option>
									<option value="0">Disable</option>
							</select> </label>
						</div>
						<div class="fieldgroup" style="margin-bottom: 20px; display: none"
							id="assigntoDiv">
							<label><span>Assign To* :</span> <select name="assignto"
								id="assignto" tabindex="10">
									<c:forEach items="${listEmp}" var="caller">
										<c:choose>
											<c:when test="${caller eq assignTo}">
												<option selected value="${caller}">${caller}</option>
											</c:when>
											<c:otherwise>
												<option value="${caller}">${caller}</option>
											</c:otherwise>
										</c:choose>
									</c:forEach>
							</select> </label>
						</div>


						<input type="hidden" name="pageName" id="pageName"
							value="<%=getnamepage%>" /> <input type="hidden" name="enabled"
							id="enabled" value="true" /> <input type="hidden" name="user"
							id="user" value="${loginuser}" />
						<div id="dtBox"></div>
						<BR> <span>&nbsp;</span><input type="submit"
							style="width: 20%; height: 35px; margin-left: 142px;"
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

		<script src="<%= context%>/js/jquery-1.11.1.min.js"></script>
		<script src="<%= context%>/js/jquery-ui-1.10.3.min.js"></script>
		<script src="<%= context%>/js/jquery-migrate-1.2.1.min.js"></script>
		<script src="<%= context%>/js/jquery.datetimepicker.js"></script>
		<script src="<%= context%>/js/modernizr.min.js"></script>
		<script src="<%= context%>/js/pace.min.js"></script>
		<script src="<%= context%>/js/retina.min.js"></script>
		<script src="<%= context%>/js/jquery.dataTables.min.js"></script>
		<script src="<%= context%>/js/dataTables.bootstrap.js"></script>
		<script src="<%= context%>/js/select2.min.js"></script>
		<script type="text/javascript"
			src="<%= context%>/js/jquery-validate.js"></script>
		<script>

     $(document).ready(function() {
    	 $("#followupDate1").datepicker({
    	        dateFormat: 'yy-mm-dd',
    	        minDate: 0 // Disables past dates
    	    });
    	 $("#followupDate1").datepicker("setDate", new Date());
    	
    	 $("#followupTime").focus(
					function() {
						var todayDate = new Date();
						var followUpDay = $('#followupDate1').val()
								.split('-');
						var month = todayDate.getMonth() + 1;
						var hours = todayDate.getHours();
						var minutes = todayDate.getMinutes();
						var currentTime = hours + ':' + minutes;
						if (followUpDay[2] == todayDate.getDate()
								&& followUpDay[1] == month
								&& followUpDay[0] == todayDate
										.getFullYear()) {
							$('#followupTime').datetimepicker({
								datepicker : false,
								format : 'H:i',
								step : 5,
								minTime : currentTime,
								maxTime : '20:35'
							});
						} else {
							todayDate.setHours(0, 0, 0, 0);
							$('#followupTime').datetimepicker({
								datepicker : false,
								format : 'H:i',
								step : 5,
								minTime : '8:00',
								maxTime : '20:35'
							});
						}
					});
    
    	 $('#corpleadformclose').click(function()
    	 {
    	  	   $('#newb2bleadform').trigger("reset");
    	       $("#popupButtoncorp").prop("disabled", false);
    	       HideCreateCorpLeadForm();
    	       window.location.href = '/LMS/B2BGenetics/B2BLeadFollowUp.htm';
    	});
    	function HideCreateCorpLeadForm() 
    	{
    	   document.getElementById('AddNewB2BLead').style.display = "none";
    	} 
    	

    	$("#newb2bleadform").validate({
    	    rules: {
    	    	contact : {
					required : function() {
						return $(
								"input[name='location']:checked")
								.val() === 'india';
					},
					digits : true,
					minlength : 10,
					maxlength : 15
				},
    	        alternateno: {
    	            number: true,
    	            maxlength: 15,
    	            minlength: 10
    	        },
    	        companyname: {
    	            required: true,
    	        },
    	        clname: {
    	            required: true,
    	        },
    	        email : {
					email : true,
					required : function() {
						return $(
								"input[name='location']:checked")
								.val() === 'other';
					}
				},
    	        query: {
    	            required: true,
    	        },
    	        HEALTH_CARE_TYPE: {
    	            required: true,
    	        },
    	        empno: {
    	            required: true,
    	            digits: true,
    	        },
    	        areaname: {
    	            required: true,
    	        },
    	        status: {
    	            required: true,
    	        },
    	        listsustatus: {
    	            required: true,
    	        },
    	        openclose: {
    	            required: true,
    	        },
    	        location: {
    	            required: function() {
    	                return !$("input[name='location']:checked").length || $("input[name='location']:checked").val() !== 'india';
    	            }
    	        }
    	       
    	    },
    	    messages: {
    	        contact: {
    	            required: 'Please Enter Mobile No.',
    	            digits: 'Please Enter a valid Cell No.',
    	            minlength: 'Please Enter at least 10 digits for Cell No.',
    	            maxlength: 'Please Enter no more than 15 digits for Cell No.',
    	        },
    	        alternateno: {
    	            number: 'Please Enter a valid Alternate Cell No.',
    	            minlength: 'Please Enter at least 10 digits for Alternate Cell No.',
    	            maxlength: 'Please Enter no more than 15 digits for Alternate Cell No.',
    	        },
    	        companyname: {
    	            required: "Please Enter Company Name",
    	        },
    	        clname: {
    	            required: "Please Enter Contact Person Name",
    	        },
    	        email: {
    	            email: "Please Enter a valid Email Address",
    	            required: "Please enter email"
    	        },
    	        query: {
    	            required: "Please Select How Can We Help",
    	        },
    	        HEALTH_CARE_TYPE: {
    	            required: "Please select HEALTH_CARE_TYPE"
    	        },
    	        empno: {
    	            required: "Please Enter No. of Employees",
    	            digits: "Please Enter only digits for No. of Employees.",
    	        },
    	        areaname: {
    	            required: "Please Enter Area",
    	        },
    	        status: {
    	            required: "Please Select a Status",
    	        },
    	        listsustatus: {
    	            required: "Please Select a Sub Status",
    	        },
    	        openclose: {
    	            required: "Please Select Open/Close Status",
    	        },
    	        City: {
    	            required: "Please Select City",
    	        },
    	        location: {
    	            required: "Please select a location"
    	        } 
    	    },
    	    errorPlacement: function(error, element) {
    	        if (element.attr("name") === "location") {
    	            // Insert a spacer before the error message
    	            const spacer = $("<div style='margin-top: 50px;'></div>");
    	            element.closest("div").before(spacer);
    	            error.appendTo(spacer);
    	        } else {
    	            error.insertAfter(element); // Default placement for other elements
    	        }
    	    }

    	});

 	    	$('#btnsubmit').click(function(e) {
 	    	    e.preventDefault();
 	    	    var form = $('#newb2bleadform');
 	    	    if (form.valid()) {
 	    	    	 alert("Submitting... Please wait.");

 	    	        $.ajax({
 	    	            url: "addB2BNewLead",
 	    	            type: "POST",
 	    	            data: $('#newb2bleadform').serialize(),
 	    	            success: function () 
 	    	            {
 	    	            	  $("#submit-message").text("");
 	    	                alert("Lead Submitted Successfully");
 	    	                $("#newb2bleadform").trigger("reset");
 	    	          
 	    	            },
 	    	            error: function () 
 	    	            {
 	    	            	 alert("An error occurred during form submission.");
 	    	            }
 	    	        });
 	    	    } else {
 	    	        alert("Please Fill All Details");
 	    	    }
 	    	});
    });
     
    
</script>
		<script>         			
   $.ajax({
        type: 'get',
        url: '/LMS/getAllCountry',
        dataType: 'json',
        success: function (data) {
             var array_c = data; // Assuming 'data' is an array of strings
             
             // Clear existing options and add default option
             $('#Country').empty().append($('<option>', {
                 value: "",
                 text: "----Select------"
             }));
             
             // Loop through the array to populate options
             for (var i = 0; i < array_c.length; i++) {
                 var value = array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "").trim();
                 if (value !== "") {
                     var option = $('<option>', {
                         value: value,
                         text: value
                     });
                     $('#Country').append(option);
                 }
             }
             
             // Now that dropdown is populated, select the option if 'source' is defined
             if (typeof source !== 'undefined' && source !== null) {
                 $('#Country').val(source); // Assuming 'source' is the value to be selected
             }
        },
        error: function (error) {
            alert("Error fetching data: " + error);
        }
    });
	 
  /*  $.ajax({
       type: 'get',
       url: '/LMS/getAllCity',
       dataType: 'json',
       success: function (data) {
            var array_c = data; // Assuming 'data' is an array of strings
            
            // Clear existing options and add default option
            $('#city_b2b').empty().append($('<option>', {
                value: "",
                text: "----Select------"
            }));
            
            // Loop through the array to populate options
            for (var i = 0; i < array_c.length; i++) {
                var value = array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "").trim();
                if (value !== "") {
                    var option = $('<option>', {
                        value: value,
                        text: value
                    });
                    $('#city_b2b').append(option);
                }
            }
            
            // Now that dropdown is populated, select the option if 'source' is defined
            if (typeof source !== 'undefined' && source !== null) {
                $('#city_b2b').val(source); // Assuming 'source' is the value to be selected
            }
       },
       error: function (error) {
           alert("Error fetching data: " + error);
       }
   }); */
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
    $('#Country').change(function () {
        var selectedCountry = $(this).val();
        
        // Handle the 'Other' option for country
        if (selectedCountry === "Other") {
            $("#OtherCountry").css('display', 'block').prop("required", true);
        } else {
            $("#OtherCountry").css('display', 'none');
        }
        
        // Call API to get cities based on selected country
        if (selectedCountry) {
            var apiUrl = '/LMS/B2BGenetics/getB2BCities?Id=' + selectedCountry;
            
            $.ajax({
                type: 'get',
                url: apiUrl,
                datatype: 'json',
                success: function (data) {
                    var array_c = data.split(",").map(function(city) {
                        return city.replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, ' ').trim();
                    }).filter(function(city) {
                        return city !== "";
                    });

                    // Clear and populate the city dropdown
                    $('#city_b2b').empty().append($('<option>', {
                        value: "",
                        text: "----Select------"
                    }));

                    // Add the "Other" option at the top
                    $('#city_b2b').append($('<option>', {
                        value: "Other",
                        text: "Other"
                    }));
                    
                    // Append the rest of the cities
                    array_c.forEach(function(city) {
                        $('#city_b2b').append($('<option>', {
                            value: city,
                            text: city
                        }));
                    });
                },
                error: function (error) {
                    alert('Error fetching cities: ' + error);
                }
            });
        }

    });
</script>
		<!-- ------------------- End New Form ------------------------------------------------------------- -->
</body>
</html>