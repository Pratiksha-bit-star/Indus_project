
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
	<title>LMS</title>
	<link href="<%= context%>/css/jquery.datetimepicker.css" rel="stylesheet">
	<link href="<%= context%>/css/style.default.css" rel="stylesheet">
	<link href="<%= context%>/css/select2.css" rel="stylesheet">		
	<link href="<%= context%>/css/simplegrid.css" rel="stylesheet" />
	<link href="<%= context%>/css/style.datatables.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.responsive.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.bootstrap.css" rel="stylesheet">
	<link rel="stylesheet" type="text/css" href="<%= context%>/css/form.css">	
<style type="text/css">
#newformpa .fieldgroup label {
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

.basic-grey label {
	display: block;
	margin: 9px 0 0 30px;
}

.error {
	color: red;
}

.basic-grey label .error {
	display: block;
	margin-left: 120px;
}

.col-1-1 {
	height: 640px;
	margin-top: 5%
}

.col-1-2, .col-6-12 {
	width: 43%;
}

#AddNewCorporateLead {
	/* background-color: #313131; */
	height: 100%;
	left: 0;
	opacity: 0.98;
	overflow: scroll;
	position: fixed;
	top: 0;
	width: 100%;
}
</style>

</head>
 <body>  
<div id="AddNewCorporateLead" style="overflow: scroll;">
	<div >

		<div class="form">
			<form class="basic-grey"  action="" method="POST" id="newcorporateleadform">
				<img id="corpleadformclose"
					src="<%= request.getContextPath()%>/images/3.png" />
				<div class="col-4-12">
					<h1 align="center" style="margin-bottom: 6px;">Corporate Form</h1>
					<% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];                             
         %> <div class="fieldgroup">
	          	<label><span>Corporate Lead Type* :</span>
			    <select id="corpoleadtype" name="corpoleadtype" tabindex="1">    
				  <option value="NormalCorporate">Normal Corporate</option>
				  <option value="ColdCorporate">Cold Corporate</option>
				</select>
	          </label>
	      </div>
					<div class="fieldgroup">
						<label><span> Contact No* :</span><input 
							type="text" placeholder="Contact No" name="contact"
							id="contact" value="${contno}" maxlength="15" tabindex="1"></label>
					</div>
					  <div class="fieldgroup">
          	           <label><span>Alternate Number :</span>
          	           <input maxlength="10" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	         </label>
                    </div>
					<div class="fieldgroup">
						<label><span>Email :</span><input
							type="text" placeholder="Email" name="email" id="email" 
							tabindex="3" value="${femail}" maxlength="35"></label>
					</div>
					<div class="fieldgroup">
						<label><span>Contact Person* :</span><input 
							type="text" placeholder="Contact Person"name="clname" id="clname" value="${fname}"  maxlength="35" tabindex="4"></label>
					</div>
					<div class="fieldgroup">
						<label><span>City* :</span> <select name="city" id="city"
							tabindex="5">
								<option value="" selected>----Select------</option>
								<c:forEach items="${allcity}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Source :</span> <select name="source"
							id="source" tabindex="6">
								<c:forEach items="${listsour}" var="sources">
									<option value="${sources}">${sources}</option>
								</c:forEach>
						</select> </label>
					</div>
						<div class="fieldgroup">
						<label><span>Company Name* :</span><input 
							type="text" placeholder="Company Name" name="companyname"
							id="companyname" tabindex="7" value="${companyname}" maxlength="35"></label>
					</div>
					<div class="fieldgroup" style="padding: 3px;">
						<label><span>Number of Employees* :</span> <input
							maxlength="10" type="text" placeholder="total number of employee"
							name="empno" value="${empno}"id="empno" tabindex="8"> </label>
					</div>
							<div class="fieldgroup">
						<label><span>Designation :</span><input 
							type="text" placeholder="Designation" name="designation"
							id="designation"  tabindex="9" value="${designation}" maxlength="25"></label>
					</div>
								     <div class="fieldgroup">
	          	<label><span>Status* :</span>
			    <select id="status" name="status" tabindex="14">    
				  <option value="Contactable">Contactable</option>
				  <option value="Non - Contactable">Non - Contactable</option>
				</select>
	          </label>
	      </div>
				</div>
				<div class="col-4-12">
					<div></div>
					<h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
		
	      <div class="fieldgroup">
		          <label><span>Sub Status* :</span>
		            <select name="listsustatus" id="listsustatus" tabindex="15">
		              <option value="Assign To Corporate Sales">Assign To Corporate Sales</option>
		             <!--  <option value="Assign To Empanelment">Assign To Empanelment</option>  
					  <option value="Assign To Empanelment">Assign To Telesels</option>  -->   
		            </select>
		          </label>
		   </div>
					<div class="fieldgroup">
						<label><span>Source Thr :</span> <select
							name="listSourth" id="listSourth" tabindex="8">
								<option value="" selected>----Select------</option>
								<c:forEach items="${listSourth}" var="sourceThr">
									<option value="${sourceThr}">${sourceThr}</option>
								</c:forEach>
						</select> </label>
					</div>
					   <div class="fieldgroup">
          		  <label><span>Area* : </span><input maxlength="49" type="text" placeholder="Area" name="areaname" id="areaname" maxlength="15" tabindex="17"></label>
           </div>
          <div class="fieldgroup">
          		  <label><span>Closure Remark* :</span><textarea type = "text" placeholder="Closure Remark" name="query" id="query" maxlength="190" tabindex="18"></textarea></label>
          </div>
          <div class="fieldgroup">
		          <label><span>Close/Open* :</span>
		            <select name="openclose" id="openclose" tabindex="19">
		              <option value="open">Open</option>
		              <option value="close">Close</option>
		            </select>
		          </label>
		  </div>
          <div class="fieldgroup">
          		  <label><span>FollowUp Date* :</span><input type="text" placeholder="Followup Date" name="fdatename" id="followupDate1" tabindex="20"></label>
          </div>
          <div class="fieldgroup">
				<label>
					<span>FollowUp Time* :</span>
					<input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm"  tabindex="21" >
				</label>
			</div>	
		   <div class="fieldgroup" style="display:none;">
		          <label><span>Valid/Invalid* :</span>
			        <select name="validinvalid" id="validinvalid" onchange="validCheck()" tabindex="22">
			        <option value="valid" selected>valid</option>
			        <c:forEach items="${validinvalid}" var="getvalidinvalid">        
		       		     <option value="${getvalidinvalid.key}">${getvalidinvalid.value}</option>
		              </c:forEach> 
		            </select>
		          </label>
		    </div>		   
		    <div class="fieldgroup" style="margin-bottom: 20px;display:none;">
		          <label><span>Valid/Invalid Reason* :</span>
			        <select name="validinreason" id="validinreason" tabindex="23">
			          <option value="">---Select---</option>
		            </select>
		          </label>
		    </div>		    
          	     <div class="fieldgroup" style="display:none;">
		          <label><span>Package Pitched* :</span>
		            <select name="pkg_pitched" id="pkg_pitched" tabindex="24">
		              <option value="" selected>----Select------</option>
		              <option value="NA">NA</option>
		              <c:forEach items="${getProductMaster}" var="getProductMaster">        
		       		    <option value="${getProductMaster.product_name}">${getProductMaster.product_name}</option>
		              </c:forEach>    
		            </select>
		          </label>
		   </div>  
				
					 <div class="fieldgroup" style="display:none;">
          	        <label><span>Lead Date* :</span><input type="text" placeholder="Lead Date" name="ldate" readonly="readonly" id="datepickerLeadDate" tabindex="8" /></label>
                   </div>
					<div class="fieldgroup" style="display: none;">
						<label><span>Created By* :</span> <select name="createdBy"
							id="createdBy" tabindex="9">
								<option value="${loginuser1}">${loginuser1}</option>
						</select> </label>
					</div>
					<div class="fieldgroup" style="display:none;">
	          <label><span>Caller Name* :</span>
	            <select name="callerlist" id="callerlist" tabindex="9">
	           <option value="${loginuser}">${loginuser}</option>    
	            </select>
	          </label>
	      </div>	      
          <div class="fieldgroup" style="display:none;">
	          <label><span>Distributed To* :</span>
	            <select name="dislistemp" id="dislistemp" tabindex="10">
	              <c:forEach items="${distby}" var="caller">
	              <c:choose>
                         <c:when test ="${caller eq loginuser}">
                             <option selected value="${caller}">${caller}</option>
                         </c:when>
                         <c:otherwise>
                             <option value="${caller}" >${caller}</option>
                         </c:otherwise>
                     </c:choose>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	       <div class="fieldgroup" id="disableid1" style="display:none;">
          	<label><span>Disable :</span>          	
          	<select id="disableid" name="disableid" tabindex="11">
            <option value="1" selected>Enable</option>
            <option value="0">Disable</option>
            </select>          	
          	</label>
          </div>    
              <div class="fieldgroup" style="margin-bottom: 20px;display:none" id="assigntoDiv">
		          <label><span>Assign To* :</span>
			      <select name="assignto" id="assignto" tabindex="10">
                 <c:forEach items="${listEmp}" var="caller">
	             <c:choose>
                         <c:when test ="${caller eq assignTo}">
                             <option selected value="${caller}">${caller}</option>
                         </c:when>
                         <c:otherwise>
                             <option value="${caller}" >${caller}</option>
                         </c:otherwise>
                     </c:choose>
	              </c:forEach>
	            </select>
		          </label>
		    </div> 
		
		   <div id="automailerid" style="display:none;">
		    <span class="fieldgroup">
		          <label>
		          <span>Mail Sub Type :</span>
					<select id="Mail_sub_type"  name="Mail_sub_type" tabindex="8">
					 <option value="" selected>----Select------</option>
			        </select>
		          </label>
		    </span>
		    </div>  
		  	<input type="hidden" name="pageName" id="pageName"
						value="<%=getnamepage%>" /> <input type="hidden" name="enabled"
						id="enabled" value="true" />
						  <input type="hidden" name="user" id="user" value="${loginuser}"/>
					<div id="dtBox"></div>
					<BR> <span>&nbsp;</span><input 
						type="submit"
						style="width: 20%; height: 35px; margin-left: 142px;"
						value="Submit" class="btn btn-primary" tabindex="11" id="btnsubmit"> <label
						id="submitButtonWait"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please
						wait...</label> <label id="submitButtonError"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error
						Occured while saving data, please check your input data . If issue
						persists, please contact your system administrator </label>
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
<script type="text/javascript" src="<%= context%>/js/jquery-validate.js"></script>
<script>
     $(document).ready(function() {
    	 $("#followupDate1").datepicker({	 
             dateFormat: 'yy-mm-dd'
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
    	  	   $('#newcorporateleadform').trigger("reset");
    	       $("#popupButtoncorp").prop("disabled", false);
    	       HideCreateCorpLeadForm();
    	       window.location.href = '/LMS/corporate/CorporateLeadFollowUp.htm';
    	});
    	function HideCreateCorpLeadForm() 
    	{
    	   document.getElementById('AddNewCorporateLead').style.display = "none";
    	} 
    	

    	$("#newcorporateleadform").validate({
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
 	                city: {
 	                    required: true,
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
 	                city: {
 	                    required: "Please Select a City",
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
 
 	    	$('#btnsubmit').click(function(e) {
 	    	    e.preventDefault();
 	    	    var form = $('#newcorporateleadform');
 	    	    if (form.valid()) {
 	    	    	 alert("Submitting... Please wait.");

 	    	        $.ajax({
 	    	            url: "addCorpNewLead",
 	    	            type: "POST",
 	    	            data: $('#newcorporateleadform').serialize(),
 	    	            success: function () 
 	    	            {
 	    	            	  $("#submit-message").text("");
 	    	                alert("Lead Submitted Successfully");
 	    	                $("#newcorporateleadform").trigger("reset");
 	    	          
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
         
      
<!-- ------------------- End New Form ------------------------------------------------------------- -->
</body>
</html>