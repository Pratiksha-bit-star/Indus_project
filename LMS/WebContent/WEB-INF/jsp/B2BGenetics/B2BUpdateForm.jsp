<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<style>
#newform .fieldgroup label {
	font-size: 11px;
}

.basic-grey input[type="text"], .basic-grey input[type="email"],
	.basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]
	{
	height: 28px !important;
}

.basic-grey label>span {
	font-size: 12px;
}

label {
	width: 107% !important;
	max-width: none !important;
}

.modal-body.block-overflow {
	overflow: scroll;
	max-height: 500px;
}

.custom-model {
	background: #000c;
}
/* Table css*/
.CSSTableGenerator th {
	text-align: center;
	margin: 0px !important;
	color: #fff !important;
	background-color: #038ad3 !important;
	font-weight: bold
}

.CSSTableGenerator {
	margin: 0px;
	padding: 0px;
	border: 1px solid #ccc;
	margin: 0px 0px 0px;
	-moz-border-radius-bottomleft: 0px;
	-webkit-border-bottom-left-radius: 0px;
	border-bottom-left-radius: 0px;
	-moz-border-radius-bottomright: 0px;
	-webkit-border-bottom-right-radius: 0px;
	border-bottom-right-radius: 0px;
	-moz-border-radius-topright: 0px;
	-webkit-border-top-right-radius: 0px;
	border-top-right-radius: 0px;
	-moz-border-radius-topleft: 0px;
	-webkit-border-top-left-radius: 0px;
	border-top-left-radius: 0px;
}

.CSSTableGenerator table tbody {
	border-collapse: collapse;
	border-spacing: 0;
	width: 100%;
	height: 100%;
	margin: 0px;
	padding: 0px;
}

.CSSTableGenerator tr:last-child td:last-child {
	-moz-border-radius-bottomright: 0px;
	-webkit-border-bottom-right-radius: 0px;
	border-bottom-right-radius: 0px;
}

.CSSTableGenerator table tbody  tr:first-child td:first-child {
	-moz-border-radius-topleft: 0px;
	-webkit-border-top-left-radius: 0px;
	border-top-left-radius: 0px;
}

.CSSTableGenerator table tbody  tr:first-child td:last-child {
	-moz-border-radius-topright: 0px;
	-webkit-border-top-right-radius: 0px;
	border-top-right-radius: 0px;
}

.CSSTableGenerator tr:last-child td:first-child {
	-moz-border-radius-bottomleft: 0px;
	-webkit-border-bottom-left-radius: 0px;
	border-bottom-left-radius: 0px;
}

.CSSTableGenerator tr:hover td {
	
}

.CSSTableGenerator tr:nth-child(odd) {
	background-color: #f4f4f4;
}

.CSSTableGenerator tr:nth-child(even) {
	background-color: #c2dee9;
}

.CSSTableGenerator td {
	vertical-align: middle;
	width: 200px;
	border: 1px solid #ccc;
	border-width: 0px 1px 1px 0px;
	text-align: center;
	padding: 7px;
	font-size: 13px;
	font-weight: normal;
	color: #363636;
}

.CSSTableGenerator tr:last-child td {
	border-width: 0px 1px 0px 0px;
}

.CSSTableGenerator tr td:last-child {
	border-width: 0px 0px 1px 0px;
}

.CSSTableGenerator tr:last-child td:last-child {
	border-width: 0px 0px 0px 0px;
}

.CSSTableGenerator tr:first-child td {
	background: -o-linear-gradient(bottom, #089de3 5%, #089de3 100%);
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0.05, #089de3
		), color-stop(1, #089de3));
	background: -moz-linear-gradient(center top, #089de3 5%, #089de3 100%);
	filter: progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3",
		endColorstr="#089de3");
	background: -o-linear-gradient(top, #089de3, 089de3);
	background-color: #089de3;
	border: 0px solid #ccc;
	text-align: center;
	border-width: 0px 0px 1px 1px;
	font-size: 14px;
	font-weight: bold;
	color: #ffffff;
}

.CSSTableGenerator tr:first-child:hover td {
	background: -o-linear-gradient(bottom, #089de3 5%, #089de3 100%);
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0.05, #089de3
		), color-stop(1, #089de3));
	background: -moz-linear-gradient(center top, #089de3 5%, #089de3 100%);
	filter: progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3",
		endColorstr="#089de3");
	background: -o-linear-gradient(top, #089de3, 089de3);
	background-color: #089de3;
}

.CSSTableGenerator tr:first-child td:first-child {
	border-width: 0px 0px 1px 0px;
	text-align: center !important;
}

.CSSTableGenerator tr:first-child td:last-child {
	border-width: 0px 0px 1px 1px;
}
/*end table css */
table tr td {
	padding: 5px;
}

.custom-model .modal-header {
	min-height: 16.43px;
	padding: 15px;
	border-bottom: 1px solid #e5e5e5;
}

.custom-model .modal-title {
	font-size: 20px !important;
	color: #333;
}

.custom-model .modal-header .close {
	opacity: 1 !important;
	background: #ba2227 !important;
	padding: 3px 6px !important;
	color: #fff;
}

.fieldgroup {
	position: relative;
}

#userStatus {
	position: absolute;
	top: 8px;
	right: 15px;
}
.error {
        color: red;
    }
    .error-border {
       border: 1px solid red;
}
    }
    
    #close_corp {
    position: fixed; /* Fixed positioning */
    top: 10px; /* 10 pixels from the top */
    right: 10px; /* 10 pixels from the right */
    z-index: 9999; /* Ensure it's on top of other content */
    color: red; /* Set color to red */
    font-size: 32px; /* Increase size to 32 pixels */
    cursor: pointer; /* Show cursor as pointer on hover */
     display: inline-block; 
  }
  #otherCountryField {
        display: flex;
        align-items: center;
    }

    #otherCountryField label {
        margin-left: 30px;
    }
</style>
<script type="text/javascript">
function closeFunction() {
  /*   var contentBox = document.getElementById("AddNewLeadForm");
    if (contentBox) {
        contentBox.style.display = "none"; // Hide the content box
    } */
    document.getElementById('AddNewLeadForm').style.display = "none";
    $('#tableContainer').css('display','block');
	$(".pageheader").css('display','block');
	$(".leftpanel").css("display","block");
	$(".mainwrapper").css('background-color','white');
	var styleElem = document.head.appendChild(document.createElement("style"));

	styleElem.innerHTML = ".mainwrapper:before {border-right: 1px solid #e7e7e7 !important;}";
}

 $(document).ready(function() {
	 $("#validinvalid").change(function() {
		var validinvalid = $(this).val();
		 var status_openclose = "";
		if(validinvalid == "valid")
		{
			status_openclose = "V";
		}
		else{
			status_openclose = "NV";
		}
		var formdata = {
			V_NVCHECK: status_openclose
		};
		$.ajax({
			type: 'get',
			url: 'http://localhost:8081/LMS/getValidReason',
			data: formdata,
			datatype: 'json',
			success: function (data) {
				data_list = JSON.parse(data);
				console.log(data_list[0]);
				console.log(JSON.parse(data));
				$('#validinreason').empty();
				
				 $('#validinreason').append($('<option>', {
					value: "",
					text: "Select"
				})); 
				for (var i = 0; i < data_list.length; i++) {
					$('#validinreason').append($('<option>', {
						value: data_list[i],
						text: data_list[i]
					}));
				}
			},
			error: function (error) {
				//alert(error);
			}
		});
	 });
	    $("#newform_b2b").validate({
	        rules: {
	        	contact_b2b: {
	                required: true,
	                number: true,
	                maxlength: 15,
	                minlength: 10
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
	            email: {
	                email: true,
	                required: true
	            },
	           
	            query: {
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
	            followupDate: {
	                required: true,
	            },
	            fdatetime: {
	                required: true,
	            },
	            age:{
	            	required: true,
	            },
	            citylist: {
                    required: true,
                },
                clrname: {
                	required: true,
                },
                gender: {
                	required: true,
                }
	        },
	        messages: {
	        	contact_b2b: {
	                    required: 'Please Enter Mobile No.',
	                    number: 'Please Enter a valid Cell No.',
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
	                    required: "Please Enter a Comment",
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
	                followupDate: {
	                    required: "Please Enter a Follow-Up Date",
	                },
	                fdatetime: {
	                    required: "Please Enter a Follow-Up Time",
	                },
	                age: {
	                	required: "Please Enter a age",
	                },
	               
	                citylist: {
	                    required: "Please Select a City",
	                },
	                clrname: {
	                	required: "Please enter closure remark",
	                },
	                gender: {
	                	required: "please select gender",
	                }
	        },
	        errorPlacement: function(error, element) {
	            error.insertAfter(element); // Insert error message after the element
	            error.addClass("error"); // Add error class for styling
	            element.addClass("error-border"); // Add error class for border styling
	        },
	        success: function(label, element) {
	            $(element).removeClass("error-border"); // Remove error class when validation succeeds
	        },
	        submitHandler: function(form) {
	            alert("Submitting... Please wait.");

	            $.ajax({
	                url: "B2BUpdatefeedback",
	                type: "POST",
	                data: $(form).serialize(),
	                success: function() {
	                    $("#submit-message").text("");
	                    alert("Lead Submitted Successfully");
	                    window.location.href = "B2BQuickLeads.htm?status=pending";
	                    $(form).trigger("reset");
	                },
	                error: function() {
	                    alert("An error occurred during form submission.");
	                }
	            });
	            return false; // Prevent normal form submission
	        }
	    });

	    // Binding form submission to the click event of the button
	    $('#b2bsubmitButton').click(function(e) {
	        e.preventDefault();
	        $("#newform_b2b").submit(); // Trigger form submission when button is clicked
	    });

	    $("#familyDiv").show();
	});

function corpcheck(optionselect){

   var subst = optionselect.value; 
    
   if(subst == 'Assign To Corporate Sales' || subst == 'Assign To UaeCorporate')
   {
    	$("#corpid").show();
    	$("#familyDiv").hide();
    	$("#agegenderid").hide();
    	document.getElementById("listSourth").value=$this.parent().siblings('td').eq(3).text(); 
	 	if(document.getElementById("listSourth").value=="CORPORATE_UAE"){
	 		DistributeToUaeCorpoAdmin();
	 	}
	 	else{
	 		DistributeToCorpoAdmin();
	 	}
      
    	
   } else if(subst == 'Assign To Insurance'){
        $("#corpid").show();
        $("#familyDiv").hide();
        $("#familyDiv").hide();
    	$("#agegenderid").hide();
        DistributeToEmplAdmin();
   } else {  
	   $("#corpid").hide();
	   $("#familyDiv").show();
    	$("#agegenderid").show();
    	$("#automailerid").hide();
    	var uservalue= document.getElementById("user").value; 
    	document.getElementById("dislistemp").value= uservalue;
		loadAutoMailerData(subst);
   }
}
function validReasonCheck(optionselect){
	   var validInvalidReason = optionselect.value; 
	   if(validInvalidReason == 'Sale done')
	   {
		   var record_id= document.getElementById("id").value; 
		   getsaledonecount(record_id);
	    
	   }
		
	}
function familycheck(optionselect){
	   var pval = optionselect.value; 
	   if(pval == 'Yes'){
		  $("#famcountid").show();    	
	   } else {
		  $("#famcountid").hide();
	   }
}
function loadAutoMailerData(flag)
{
  $.ajax({
 	          type:'GET',
 	           dataType: 'json',
 	 	       url: 'getAutomailerSubStatus',
 	 	       dataType:'JSON',
 	 	       data: "Subsvalue="+flag,
 	 		   success: function(data) 
 	 		   { 
 	 			  
 	 			  	if(data == "false"){
 	 			  		$("#automailerid").hide();
 	 				 	$("#Mail_sub_type").hide();
 	 			   	} else if(data.length == 0) {
 	 			   		alert("This offer is already expired please select another offer.");
	 	 			   	$("#automailerid").hide();
 	 				 	$("#Mail_sub_type").hide();
 	 			   	} else {
 	 			     	$("#Mail_sub_type").empty();
	 	 			   	$.each(data, function (index, optiondata) {
 	 						$("#Mail_sub_type").append("<option value='" + data[index] + "'>" +data[index]+ "</option>");
 	 	        		});
	 	 				$("#closureRemark").val(flag +"-" + $("#Mail_sub_type").val());
	 	 				$("#automailerid").show();
 	 				 	$("#Mail_sub_type").show()
 	 			   	}
 	 		   },
	 	 	    error: function( response )
	 		    {
	 			  if(response.status==500) {
	 				  $("#actionInfo").text("Action cannot be performed.");
	 	         }
	 		  }
 	 	    
 	 	    }); 

}
function checkproduct(optionselect){
	   var pval = optionselect.value;
	   if(pval == 'Indus Sanitizer'){
	   $("#sanitizer_details").show(); 
	   }else{
	    $("#sanitizer_details").hide(); 
	    }
	    }

</script>

<div id="AddNewLeadForm" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" id="newform_b2b">
<%--         <img id="close_corp" src="<%= request.getContextPath()%>/images/3.png"/ onclick="closeFunction()">
 --%>          <!-- <div class="close_corp" onclick="closeFunction()">&#x2716;</div> -->
<i id="close_corp" onclick="closeFunction()" style="cursor: pointer; color: red; font-size: 15px; position: absolute; right: 200px; top: 70px;" >&#x2716;</i>
      

				<div class="col-4-12">
					<h1 style="margin-left: 50px; margin-bottom: 6px; margin-top: 20px; text-align: right;">User Query Form</h1>
					       <div style="height: 30px;"></div>

					<%
						String uri = request.getRequestURI();
						String pageName = uri.substring(uri.lastIndexOf("/") + 1);
						String getnamepage = pageName.split("\\.")[0];
					%>
					   <!-- <div class="close-icon" onclick="closeFunction()">&#x2716;</div> -->
					<div class="fieldgroup">
						<label> <span>Contact No* :</span> <input maxlength="20"
							type="text" placeholder="Contact No" name="contact"
							id="contact_b2b" value="" tabindex="1">
						</label>
					</div>
                    <div class="fieldgroup">
						<label> <span>organization Name* :</span> <input maxlength="20"
							type="text" placeholder="Company Name" name="companyname"
							id="companyname_corpupdate" value="" tabindex="1">
						</label>
					</div>
					<div class="fieldgroup" style="display: none;">
						<label> <span>Alternate Number :</span> <input
							maxlength="20" type="text" placeholder="Alternate Number"
							name="alternateno" id="alternateno" value="" tabindex="2">
						</label>
					</div>

					<div id="emailid">
						<div class="fieldgroup">
							<label> <span>Email :</span> <input maxlength="100"
								type="text" placeholder="Email" name="email" id="email_b2b"
								tabindex="3">
							</label>
						</div>
					</div>

					<div class="fieldgroup">
						<label> <span>Client Name* :</span> <input type="text"
							placeholder="Client Name" name="clname" id="clname_b2b"
							value="${fname}" maxlength="35" tabindex="4" readonly="readonly">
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
								style="display: none; margin-left: 140px; width: 260px;">
							</label>
						</div>
					
					<div class="fieldgroup" style="display: none;">
						<label><span>Address* :</span> <textarea maxlength="100"
								placeholder="Address" name="address" id="address" tabindex="6"></textarea></label>
					</div>

					<div class="fieldgroup" style="display:none;">
						<label><span>Query* :</span> <textarea maxlength="699"
								placeholder="Query" name="query" id="query" tabindex="6"></textarea></label>
					</div>
					
					<div class="fieldgroup">
						<label><span>Sub Status* :</span> <select id="s_status"
							name="listsustatus" tabindex="13">

								<option value="Assign To B2B">Assign To B2B</option>
						</select> </label>
					</div>

					<div class="fieldgroup">
						<label><span>Source :</span> <select name="source"
							id="source_b2b" tabindex="6">
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Source Through:</span> <select name="listSourth"
							id="sourth_b2b" tabindex="6">
						</select> </label>
					</div> 
					<div class="fieldgroup" style="display: none;">
						<label><span>Lead Date* :</span><input type="text"
							placeholder="Lead Date" name="ldate" readonly="readonly"
							id="datepickerLeadDate" tabindex="8" /></label>
					</div>

					
				
					

					<!-- --------Sanitizer------- -->
					<div class="fieldgroup" id="sanitizer_details"
						style="display: none; color: black">
						<label><span>Indus Sanitizer :</span> <input type="text"
							name="s_100_ML" id="s_100_ML" placeholder="100 ML( 100 Box Qty )" /><br />

							<input type="text" style="margin-left: 136px;" name="s_200_ML"
							id="s_200_ML" placeholder="200 ML( 500 Box Qty )" /> <br /> <input
							type="text" style="margin-left: 136px;" name="s_500_ML"
							id="s_500_ML" placeholder="500 ML( 20 Box Qty )" /> <br /> <input
							type="text" style="margin-left: 136px;" name="s_1_LTS"
							id="s_1_LTS" placeholder="1 LTS(10 Box Qty)" /> <br /> <input
							type="text" style="margin-left: 136px;" name="s_5_LTS"
							id="s_5_LTS" placeholder="5 LTS(2 Box Qty)" /> <br /> <input
							type="text" style="margin-left: 136px;" name="s_10_LTS"
							id="s_10_LTS" placeholder="10 LTS(1 Box Qty)" /> </label>
					</div>
					<div id="corpid" style="display: none;">

						<div class="fieldgroup" style="display: none;">
							<label><span>Corporate Email* :</span> <input type="text"
								placeholder="Corporate Email" name="corporate_email"
								id="corporate_email" tabindex="24"> </label>
						</div>
						<div class="fieldgroup">
							<label><span>organization name* :</span> <input type="text"
								placeholder="organization name" name="companyname" id="companyname"
								tabindex="24"> </label>
						</div>
						<div class="fieldgroup" style="display: none">
							<label><span>Record_id* :</span> <input type="text"
								placeholder="recordid" name="recordid" id="recordid"
								tabindex="24"> </label>
						</div>
						<div class="fieldgroup">
							<label><span>Number Of Employee* :</span> <input
								type="text" placeholder="Employee no" name="empno" id="empno"
								tabindex="25"> </label>
						</div>
						<div class="fieldgroup" style="display: none;">
							<label><span>Designation* :</span> <input type="text"
								placeholder="Designation" name="designation" id="designation"
								tabindex="25"> </label>
						</div>
						<div class="fieldgroup" style="margin-bottom: id="assigntoDiv">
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
					</div>

				</div>
				<div class="col-4-12">
					<div></div>
<h1 align="center" style="margin-top: 39.5px; margin-bottom: 10px;"></h1>
					<div class="fieldgroup" style="display: none;">
						<label><span>Status* :</span> <select id="status"
							name="status" tabindex="14">
								<option value="Contactable">Contactable</option>
								<option value="Non - Contactable">Non - Contactable</option>
						</select> </label>
					</div>

					
					<div id="automailerid" style="display: none;">
						<span class="fieldgroup"> <label> <span>Mail
									Sub Type :</span> <select id="Mail_sub_type" name="Mail_sub_type"
								tabindex="8">
									<option value="" selected>----Select------</option>
							</select>
						</label>
						</span>
					</div>
					 <div style="height: 30px;"></div>
                   <div class="fieldgroup">
						<label><span>How Can We Help* :</span><input type="text"
							placeholder="" name="query" id="How_Can_We_Help"
							tabindex="20"></label>
					</div>
                  <span class="fieldgroup"> 
                  <label> <span>Health_Care_Type :</span> 
                  <select id="HEALTH_CARE_TYPE" name="HEALTH_CARE_TYPE"
								tabindex="8">
									
									<option value="Hospital" >Hospital</option>
									<option value="Laboratory" >Laboratory</option>
									<option value="Physician" >Physician</option>
									<option value="Corporate" >Corporate</option>
									<option value="Pharmacy" >Pharmacy</option>
									
							</select>
						</label>
						</span>
						
					
					<div class="fieldgroup" style="display:none">
						<label><span>Closure Remark* :</span> <textarea
								type="text" placeholder="Closure Remark" name="clrname"
								id="closureRemark" tabindex="18"></textarea></label>
					</div>
					<!-- <div class="fieldgroup">
						<label><span>Booking Date* :</span><input maxlength="49"
							type="text" placeholder="Booking Date" name="bookingdate"
							id="bookingDate" tabindex="17"></input></label>
					</div> -->
					<div class="fieldgroup">
						<label><span>Close/Open* :</span> <select name="openclose"
							id="openclose" tabindex="19">
								<option value="open">Open</option>
								<option value="close">Close</option>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Follow up Date* :</span><input type="text"
							placeholder="Followup Date" name="fdatename" id="followupDate"
							tabindex="20"></label>
					</div>
					<div class="fieldgroup">
						<label> <span>Follow up Time* :</span> <input type="text"
							id="followupTime" name="fdatetime" class="timepicker"
							placeholder="hh:mm" readonly="readonly" tabindex="21">
						</label>
					</div>

					<!-- <label> <span>Valid/Invalid*:</span> <select
						name="validinvalid" id="validinvalid" tabindex="15">
							<option value="">select</option>
							<option value="valid">valid</option>
							<option value="invalid">Invalid</option>
					</select>style="display: none;
					</label> <span class="fieldgroup" id="hidevalidinreason"> <label>
							<span>Closure Reason* :</span> <select id="validinreason"
							name="validinreason" tabindex="1">
						</select>
					</label>
					</span> -->


                  <div class="fieldgroup" style="display:none;">
		          <label><span>Package Pitched* :</span>
		            <select name="pkg_pitched" id="pkg_pitched" tabindex="25" onchange="checkproduct(this)">
		              <option value="" selected="">----Select------</option>
		              <option value="NA">NA</option>
		                      
		       		    <option value="INDUS OPTIMA">INDUS OPTIMA</option>
		                      
		       		    <option value="INDUS SUPERIA">INDUS SUPERIA</option>
		                      
		       		    <option value="INDUS ESSENTIA">INDUS ESSENTIA</option>
		                      
		       		    <option value="Young Couple Checkup(Fitness Checkup + Essential Heart Checkup)">Young Couple Checkup(Fitness Checkup + Essential Heart Checkup)</option>
		                      
		       		    <option value="Diamond Couple Checkup">Diamond Couple Checkup</option>
		                      
		       		    <option value="Star Couple Checkup(Essential Heart Checkup + Full Body Checkup)">Star Couple Checkup(Essential Heart Checkup + Full Body Checkup)</option>
		                      
		       		    <option value="INDUS PRIMA">INDUS PRIMA</option>
		                      
		       		    <option value="Gold Couple Checkup">Gold Couple Checkup</option>
		                      
		       		    <option value="DNAwise">DNAwise</option>
		                      
		       		    <option value="UAE Indus Prima">UAE Indus Prima</option>
		                      
		       		    <option value="Pharmeasy lab Package ">Pharmeasy lab Package </option>
		                      
		       		    <option value="Thyrocare Lab Package">Thyrocare Lab Package</option>
		                      
		       		    <option value="UAE Indus Optima ">UAE Indus Optima </option>
		                      
		       		    <option value="UAE Indus Superia">UAE Indus Superia</option>
		                      
		       		    <option value="UAE Indus Essentia ">UAE Indus Essentia </option>
		                      
		       		    <option value="Indus Prime">Indus Prime</option>
		                      
		       		    <option value="Indus Ultra">Indus Ultra</option>
		                      
		       		    <option value="Indus Aide">Indus Aide</option>
		                      
		       		    <option value="Indus Dynamic">Indus Dynamic</option>
		                      
		       		    <option value="Indus Active">Indus Active</option>
		                      
		       		    <option value="DNAwise Premium">DNAwise Premium</option>
		                      
		       		    <option value="Indus Viba">Indus Viba</option>
		                      
		       		    <option value="Indus Exclusive">Indus Exclusive</option>
		                      
		       		    <option value="Indus Necessia">Indus Necessia</option>
		                      
		       		    <option value="Indus Preventia">Indus Preventia</option>
		                      
		       		    <option value="DNAwise Wellness">DNAwise Wellness</option>
		                      
		       		    <option value="Mednawise">Mednawise</option>
		                      
		       		    <option value="DNAwise Premium">DNAwise Premium</option>
		                      
		       		    <option value="Gold Couple Checkup">Gold Couple Checkup</option>
		                      
		       		    <option value="Indus Classic">Indus Classic</option>
		                      
		       		    <option value="Indus Zest">Indus Zest</option>
		                      
		       		    <option value="Indus Supreme">Indus Supreme</option>
		                      
		       		    <option value="Indus Vibrant">Indus Vibrant</option>
		                  
		            </select>
		          </label>
		     </div>
					
				
						<div class="fieldgroup"  style="display: none;">
							<label><span>Rate Customer* :</span> <select
								name="rateCust" id="rateCust" tabindex="26" required>
									<option value="" selected>----Select------</option>
									<option value="Not Interested">Not Interested</option>
									<option value="Not Sure">Not Sure</option>
									<option value="Interested">Interested</option>
									<option value="No Response">No Response</option>
							</select> </label>
						</div> <input type="hidden" name="PriorityLead" id="PriorityLead"
						value="" /> <input type="hidden" name="pageName" id="pageName"
						value="<%=getnamepage%>" /> <input type="hidden" name="user"
						id="user" value="${loginuser}" /> <input type="hidden" name="id"
						id="id" value="" /> <input type="hidden" name="record_id"
						id="record_id" value="" /> <input type="hidden" name="flag"
						id="flag">
						<div id="dtBox"></div> <span>&nbsp;</span><input
						id="b2bsubmitButton" type="button"
						style="width: 20%; height: 35px; margin-left: 142px;"
						value="Submit" class="btn btn-primary" tabindex="24"> <label
						id="submitButtonWait"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please
							wait...</label> <label id="submitButtonError"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error
							Occured while saving data, please check your input data . If
							issue persists, please contact your system administrator </label>
				</div>
			</form>
		</div>
	</div>
	function checkOtherCountry(select) {
        var otherCountryInput = document.getElementById("OtherCountry");
        if (select.value === "Other") {
        	otherCountryInput.style.display = "block";
        	otherCountryInput.required=true
        } else {
        	otherCountryInput.style.display = "none";
        }
    }
	<script>
	  function handleCountryChange() {
	        var selectedCountry = document.getElementById("Country").value;
	        var otherCountryField = document.getElementById("otherCountryField");

	        if (selectedCountry === "Other") {
	            otherCountryField.style.display = "block";
	        } else {
	            otherCountryField.style.display = "none";
	        }
	    }

	    // Attach event listener to the dropdown list once the DOM content is loaded
	    document.addEventListener("DOMContentLoaded", function() {
	        var countryDropdown = document.getElementById("Country");
	        countryDropdown.addEventListener("change", handleCountryChange);
	    });
	$("#newform").validate({
	            rules: {
	                contact: {
	                    required: true,
	                    number: true,
	                    maxlength: 15,
	                    minlength: 10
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
	                email: {
	                    email: true,
	                    required:true
	                },
	                
	                query: {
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
	                followupDate: {
	                    required: true,
	                },
	                fdatetime: {
	                    required: true,
	                },
	            },
	            messages: {
	                contact: {
	                    required: 'Please Enter Mobile No.',
	                    number: 'Please Enter a valid Cell No.',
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
	                    required: "Please Enter a Comment",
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
	                followupDate: {
	                    required: "Please Enter a Follow-Up Date",
	                },
	                fdatetime: {
	                    required: "Please Enter a Follow-Up Time",
	                },
	            },
	         /*   submitHandler: function(form) {
	            	   form.submit();
	            }  */
	        }); 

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
</div>
<div id="myModal1" class="modal custom-model" role="dialog"></div>
<div id="myModal2" class="modal custom-model" role="dialog"></div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->
</body>
</html>