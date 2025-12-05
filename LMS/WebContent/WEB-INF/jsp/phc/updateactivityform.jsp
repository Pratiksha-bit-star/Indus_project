<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@page import="java.util.Calendar"%>
<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<title>Update Feedback</title>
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
<link href="<%= context%>/css/styles.css" rel="stylesheet">

<style type="text/css">
input[type="number"] {
	width: 30%
}

#updateForm .fieldgroup label {
	color: red;
	text-align: center;
}

.dataTables_scrollBody {
	height: 150px !important;
}

.col-1-3 {
	width: 33.33% !important;
	border: 0px solid red;
}

.form {
	margin: 0px !important;
}

.basic-grey select,.basic-grey input[type="text"],.basic-grey input[type="email"],.basic-grey select,.basic-grey input[type="password"],.basic-grey input[type="number"]
	{
	width: 43% !important
}

.basic-grey label>span {
	width: 35% !important;
	margin-top: 0 !important;
}

#mmiddiv input[type="text"],#mmiddiv input[type="email"],#mmiddiv input[type="number"]
	{
	width: 100% !important;
	margin-top: 0 !important;
}
</style>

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
<script type="text/javascript"
	src="<%= context%>/js/jquery.date-dropdowns.js"></script>
<script src="<%= context%>/js/jquery.blockUI.js"></script>
<script src="<%= context%>/js/customValidation.js"></script>


<script>
jQuery(document).ready(function(){
	 $('#activity_time').datetimepicker({
	      datepicker:false,
	      format:'H:i',
	      step:15}); 
	 $( "#datepickerLeadDatephc" ).datepicker({
		 dateFormat: 'yy-mm-dd',
		 minDate: 0,
		 onSelect: function(datetext){
			$('#datepickerLeadDatephc').val(datetext);
		 }
    });
	 jQuery.validator.addMethod("Onlystring", function(value, element) {
			var flag = false;
				var str =  /^[A-Za-z]{2,500}$/;
		    	if(str.test( value)){
		    		flag = true;
		    	}
		    	return flag;
		}, "No Digit and special Symbol and Space are allowed");
	 jQuery.validator.addMethod("isEndWithSpace", function(value, element) {
 		 var CharArray = value.split('');
 		 var len = CharArray.length;
 		 for(var i=0;i < len; i++)
   		   {
  			   if(CharArray[len-1]== " "){
  				   return false;
  			   }
   		   }
 		   
 		   return true;
		}, "Should not end with space.");  
	 
	 jQuery.validator.addMethod("maxGuestsLimit", function(value, element) {
			if(value >500){
				return false;
			}	
			return true;
		}, "Guest not more than 500");
	 jQuery.validator.addMethod("minGuestsLimit", function(value, element) {
		    if(value <1){
				return false;
			}	
			return true;
		}, "Guest count more than zero");

	$('#updateformButton').click( function () 
	    {	
			var form = $('#updateForm');
			
			if(!form.valid())
			{
				form.submit();
				
			}
			else
	        {   
		    	  $.ajax({
		  	 	 	       type:'POST',      	 	 	    
		  	 	 	      // dataType: 'json',
		  	 	 	       url: 'addphcactivity.htm',
		  	 	 	       data: $("#updateForm").serialize(),
		  	 	 		   success: function(response) 
		  	 	 		   {   
		  	 	 		    window.close();
		  	 	 		    window.opener.location.reload();
		  	 	 		   },
		  	 	 	       error:function()
		  	 	 	       {
		  	 	 	    	   $("#popupButtonagl").show();
		  		 		       $("#submitButtonWaitdp").hide();
		  	 	 	    	   $('#submitButtonErrordp').show();	 	 	    	
		  	 	 	       }
		  	 	 	    }); 
			}
	    });
 	    $("#updateForm").validate({
	 		
	 	    rules: {	
	 	    	activity_name:
	 	    	  {
	       	       required: true,      	      
	 			   minlength:6,
	 			   isEndWithSpace : true,
	 			   Onlystring :true
	             },
	             location :
	             {
	             	maxlength:25,
	 		        stringWithspace : true,
	 		        isEndWithSpace : true,
	 		        ckeckSpace : true
	             },
	             activitytype:
	             {
	          	     required: true,	                 
	             },
	             group_location:  
	             {
	             	     required: true,	                 
	              },
	             activity_date :
	             {
	             	 required: true	  
	             },
	             activity_time :
	             {
	             	 required: true	  
	             },
	 	    	guestscount: 
	 		  	 {
	 		  			   required:true,
	 		  			   digits:true,
	 		  			   minGuestsLimit : true,
	 		  			   maxGuestsLimit : true
	 		  			  
	 		       }		  		   
	 	       },
	 	     messages: {  
	 	    	 activity_name: 
	              {
	 	    		  required:'Please enter activity name.',
	 	    		  minlength:'Please enter min 6 length activity name.',
	 	    		  
	 	           	           
	              },
	              activitytype: 
	              {
	 	    		  required:'Please enter activity type.'
	 	           	           
	              },
	              group_location: 
	              {
	 	    		  required:'Please enter group location.'
	 	           	           
	              },
	              activity_time: 
	              {
	 	    		  required:'Please Select Followup time.'
	 	           	           
	              },
	 	    	 guestscount: 
	 	    	 {
	 		           	  required:'Please enter guest count.'
	 		     }                  
	 	     },
	   
	 	 });

	});


</script>

</head>

<body>
	<div class="col-1-1" id="userquery">
		<div class="form">
			<form class="basic-grey" id="updateForm">
				<div class="col-4-12"><br>
					<h1 align="center" style="margin-bottom: 23px;">Update Business opportunity Activity</h1>
                      <div class="fieldgroup">
						<label>
						<span>Activity Type* :</span>
						 <select id="activitytype" name="activitytype" tabindex="3">
								<option value="${activitytype}" selected>${activitytype}</option>
						</select> 
						</label>
					</div>
					
					<div class="fieldgroup">
						<label>
						<span>Activity Name* :</span> 
						<input type="text" placeholder="activity name" name="activity_name" id="activity_name" tabindex="1" value="${activityName}"readonly="readonly" />
						</label>
					</div>

					<div class="fieldgroup">
						<label> 
						<span id="fdate">Activity Date* :</span> 
						<input type="text" name="activity_date" id="datepickerLeadDatephc" readonly="readonly" tabindex="13" placeholder="Activity Date" value="${activityDate}">
						</label>
					</div>
					<div class="fieldgroup">
						<label> <span>Activity Time :</span> 
						<input type="text" name="activity_time" id="activity_time" class="timepicker" placeholder="hh:mm" value="${activityTime}" readonly="readonly" tabindex="14">
						</label>
					</div>
					<div class="fieldgroup">
						<label>
						  <span>Venue :</span>
						   <input type="text" placeholder="location" name="location" id="location" tabindex="4" value="${location}" />
						 </label>
					</div>
					<div class="fieldgroup">
						<label>
						<span>City :</span> 
						<select name="cityname" id="cityname" tabindex="6">
						<option value="${city}" selected>${city}</option>
								<c:forEach items="${CityList}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> 
						</label>
					</div>

					<div class="fieldgroup"  style="display:none;">
						<label><span>Group Location* :</span> 
							<input type="text" placeholder="Group Location" name="group_location" id="group_location" value="${location}"/>
						</label>
					</div>
				  <div class="fieldgroup" style="display: none;">
						<label><span>ORGANISER BDE* :</span> 
						<select name="organiser_bde" id="organiser_bde" tabindex="7">
								<option value="${loginuser}">${loginuser}</option>
						</select> 
						</label>
					</div>
					
					<div class="fieldgroup">
						<label><span>Guest Count* :</span>
						<input type="text" placeholder="No of Guests" name="guestscount" id="guestscount" tabindex="8" value="${guestcount}" /></label>
					</div>

					<div class="fieldgroup" style="display: none;">
						<label>
						<span>Created By* :</span> 
						<select name="created_by" id="created_by" tabindex="9">
								<option value="${loginuser}">${loginuser}</option>
						</select> 
						</label>
					</div>

					<input type="hidden" name="enabled" id="enabled" value="true" /> 
					<input type="hidden" name="record_id" id="record_id" value="${record_id}" />
					<div id="dtBox"></div>
					<BR> <span>&nbsp;</span>
					<input id="updateformButton" type="button" style="width: 20%; height: 35px; margin-left: 35%;" value="Update" class="btn btn-primary" tabindex="10"> 
					<label id="waitText" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please wait...</label> 
					<label id="submitButtonError" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
					<div style="clear: both"></div>
				</div>
			</form>
		</div>
	</div>
</body>
</html>