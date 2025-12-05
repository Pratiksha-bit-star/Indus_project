<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@page import="java.util.Calendar"%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
	<title>Update Feedback</title>
	<link href="css/jquery.datetimepicker.css" rel="stylesheet">
	<link href="css/style.default.css" rel="stylesheet">
	<link href="css/select2.css" rel="stylesheet">		
	<link href="css/simplegrid.css" rel="stylesheet" />
	<link href="css/style.datatables.css" rel="stylesheet">
	<link href="css/dataTables.responsive.css" rel="stylesheet">
	<link href="css/dataTables.bootstrap.css" rel="stylesheet">
	<link rel="stylesheet" type="text/css" href="css/form.css">	
	<link href="css/styles.css" rel="stylesheet"> 
	
<style type="text/css">
    input[type="number"]{width:30%}
	#updateForm .fieldgroup label { color: red; text-align: center;}
	.dataTables_scrollBody{height:150px !important;}
	.col-1-3{width:33.33% !important; border:0px solid red;}
	.form{margin:0px !important;  }
	.basic-grey select, .basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{width:43% !important}
	.basic-grey label > span{ width:35% !important; margin-top: 0 !important;}
	#mmiddiv input[type="text"],
	#mmiddiv input[type="email"],
	#example input[type="text"]
	{ width:100% !important; }
	
	
</style>

<script src="js/jquery-1.11.1.min.js"></script>
<script src="js/jquery-ui-1.10.3.min.js"></script>
<script src="js/jquery-migrate-1.2.1.min.js"></script>
<script src="js/jquery.datetimepicker.js"></script>
<script src="js/modernizr.min.js"></script>
<script src="js/pace.min.js"></script>
<script src="js/retina.min.js"></script>
<script src="js/jquery.dataTables.min.js"></script>
<script src="js/dataTables.bootstrap.js"></script>
<script src="js/select2.min.js"></script>
<script src="js/functions.js"></script>
<script src="js/custom.js"></script>
<script src="js/marketing.js"></script>
<script type="text/javascript" src="js/jquery-validate.js"></script>
<script type="text/javascript" src="js/midjavascript.js"></script>
<script type="text/javascript" src="js/jquery.date-dropdowns.js"></script>
<script src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/customValidation.js"></script>

<script type="text/JavaScript">
$(document).ready(function() {
    // Your JavaScript code here
    // For example, show/hide input box based on condition
    //var subStatus = "sale done"; // Example value, replace with your actual value
   // var openclose = "sale done"; // Example value, replace with your actual value
    var openclose = '${openclose}';
   
    var validinvalid_data = '${reason}';
  /*   console.log(validinvalid_data); */
    var status_openclose = "";
    if(openclose == "open")
	{
		status_openclose = "V";
	}
	if(openclose == "close")
	{
		status_openclose = "NV";
	}
	
    var formdata = {
			V_NVCHECK: status_openclose
	};
		$.ajax({
			type: 'get',
			url: 'getValidReason',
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
 
    $('#memberid').focusout(function() {
        var member_id = $("#memberid").val();
        $("#fname").val("");
        $("#lname").val("");
        $("#mname").val("");
        $("#fullname").val("");
        $("#whno").val("");
        $.ajax({
            url: 'https://induslink.indushealthplus.com/MobileAppAPI/MobileApp/GetMemberDetail',
            method: 'GET', // Adjust based on your API requirements
            data: {
                Id: member_id
                // Add other parameters if needed
            },
            success: function(response) {
                console.log(response.ListMemberDetail[0]['WhatsaapNo']);
                var whno = response.ListMemberDetail[0]['WhatsaapNo'];
                $("#whno").val(whno); 

                var fname = response.ListMemberDetail[0].FirstName;
                var lname = response.ListMemberDetail[0].LastName;
                var mname = response.ListMemberDetail[0].MiddleName; // Corrected variable name from 'mname'
                
                $("#fname").val(fname);
                $("#lname").val(lname);
                $("#mname").val(mname);
                
                var fullName = fname + " " + mname + " " + lname; // Include middle name
                $("#fullname").val(fullName);
                console.log(fullName); 
            },
            error: function(xhr, status, error) {
                console.error(xhr.responseText);
            }
        });
    });

    $("#openclose").change(function() {
    	
    	var dataopenclose = $(this).val();
    	var status = "";
    	$("#openclose option").removeAttr("selected");
    	$("#openclose option[value='"+ dataopenclose +"']").attr("selected", "selected");
    	if(dataopenclose == "sale done")
    	{
    		$("#inputBoxdiv").css({'display':'block','margin-left': '20px'});
    		 $('#validinreason').append($('<option>', {
					value: "",
					text: "Select valid in reason"
			})); 
    		$("#hidevalidinreason").css('display','none');
    	}
    	else{
    		$("#inputBoxdiv").css({'display':'none','margin-left': '20px'});
    		$("#hidevalidinreason").css('display','block');
    	}
    	if(dataopenclose == "Open")
    	{
    		status = "V";
    	}
    	if(dataopenclose == "Close")
    	{
    		status = "NV";
    	}
    	
    	var formdata = {
    			V_NVCHECK: status
		};
			$.ajax({
				type: 'get',
				url: 'getValidReason',
				data: formdata,
				datatype: 'json',
				success: function (data) {
					data_list = JSON.parse(data);
					console.log(data_list[0]);
					console.log(JSON.parse(data));
					$('#validinreason').empty();
					
					/* $('#validinreason').append($('<option>', {
						value: "",
						text: "Select valid in reason"
					})); */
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
});

function checkproduct(optionselect){
	   var pval = optionselect.value;
	    if(pval == 'Indus Sanitizer'){
	    $("#sanitizer_details").show(); 
	     }else{
	     $("#sanitizer_details").hide(); 
	     }
	      }

var getval='${getResonjason}';
function validCheck() {
	var selectionObject = document.getElementById("validinvalid");
	var select = document.getElementById("validinreason");

	if (selectionObject != null && select != null) {
		var selection = selectionObject.value;
		var obj = {};
		if (getval) {
			obj = JSON.parse(getval);
		}
		var valid = '';
		var optionsHTML = [];

		for ( var option in select) {
			select.remove(option);
		}
		optionsHTML.push("<option value=\"\">--Select--</option>");
		select.innerHTML = optionsHTML.join('\n');

		for (var i = 0; i < obj.length; i++) {
			if (selection == 'Interested') {
				valid = "V";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			} else if (selection == 'Not Interested') {
				valid = "NV";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			} else {
				valid = "B";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			}
		}
	}
}
$(document).ready(function() {

    // Event handler for the input field change
    $('#member_id').on('change', function() {
      // Get the member ID value from the input field
      var memberId = $(this).val();

      // Make the API call using jQuery AJAX (replace 'your_api_endpoint' with your actual API endpoint)
      $.ajax({
        url: 'your_api_endpoint',
        method: 'POST', // Adjust based on your API requirements
        data: {
          member_id: memberId
          // Add other parameters if needed
        },
        success: function(response) {
          // Handle the successful API response here
          console.log(response);
        },
        error: function(xhr, status, error) {
          // Handle the API call error here
          console.error(xhr.responseText);
        }
      });
    });
  });
jQuery(document).ready(function(){
	var subStatus = '${SubStatus}';
	//alert(subStatus);
	var openclose = '${openclose}';
	$("#openclose option[value='"+ openclose +"']").attr("selected", "selected");
	if(openclose == "sale done")
	{
		$("#inputBoxdiv").css({'display':'block','margin-left': '20px'});
	}
	var getfeedback = ${getmodeldata};
	
	if(getfeedback!="")
	{
		if(getfeedback[0][1]== null) {
			var today = new Date();
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!

			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd
			} 
			if(mm<10){
			    mm='0'+mm
			} 
			var today = yyyy+'-'+mm+'-'+dd;
			 $('#followupDate').val(today);
		} else {
			var foldate = new Date(getfeedback[0][1]);
		    var folday = foldate.getDate();
		    var folmonth = foldate.getMonth()+1;
		    var folyear = foldate.getFullYear();
		    var folh =foldate.getHours(); 
		    var folm=foldate.getMinutes(); 	
		    var foldate = folyear + '-' + folmonth + '-' + folday;
			$('#followupDate').val(foldate);
		    
		}
	
		if(getfeedback[0][1]== null) {
			var today = new Date();
			var dd = today.getDate();
			var mm = today.getMonth()+1; //January is 0!

			var yyyy = today.getFullYear();
			if(dd<10){
			    dd='0'+dd
			} 
			if(mm<10){
			    mm='0'+mm
			} 
			var today = yyyy+'-'+mm+'-'+dd;
			 //$('#Quote_send_date').val(today);
		} else {
			var foldate = new Date(getfeedback[0][1]);
		    var folday = foldate.getDate();
		    var folmonth = foldate.getMonth()+1;
		    var folyear = foldate.getFullYear();
		    var folh =foldate.getHours(); 
		    var folm=foldate.getMinutes(); 	
		    var foldate = folyear + '-' + folmonth + '-' + folday;
			//$('#Quote_send_date').val(foldate);
		    
		}
    function getCurrentDateAsString()
    {
    	
    	
    	var d =  new Date();
    	var m = (d.getMonth() + 1);
    	var month = m < 10 ? ("0" + m) : m;

    	var day = d.getDate() ;	
    	day = day < 10 ? ("0" + day) : day;	

    	
    	return d.getFullYear() + "-" + month + "-" + day ;
    }
    
		
	}
	if(subStatus == 'Assign To Corporate Sales' || subStatus == 'Assign To Insurance' || subStatus == 'assign to corporate sales')
	{
		$("#corpid").show();
		$("#quotesend").show();
    	$("#agegenderid").hide();
	}	
		
	/* if(openclose == 'sale done')
	{
	  $("#updateForm :input").prop("disabled", true);
	} */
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
	 	 			   		//alert("This offer is already expired please select another offer.");
		 	 			   	$("#automailerid").hide();
	 	 				 	$("#Mail_sub_type").hide();
	 	 			   	} else {
	 	 			     	$("#Mail_sub_type").empty();
		 	 			   	$.each(data, function (index, optiondata) {
	 	 						$("#Mail_sub_type").append("<option value='" + data[index] + "'>" +data[index]+ "</option>");
	 	 	        		});
		 	 				$("#clrname").val(flag +"-" + $("#Mail_sub_type").val());
		 	 				$("#automailerid").show();
	 	 				 	$("#Mail_sub_type").show();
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
	
	function corpcheck(optionselect){
		   var subst = optionselect.value;
		   if((subst == 'Feedback Mail')||(subst == 'Offer Mail'))
		   {
		         
		        $("#automailerid").show();
		        $("#listsustatusPR").on("change", putIt);
		    	$("#corpid").hide();
		    	$("#quotesend").hide();
		    	$("#agegenderid").hide();
		    	
		    		    	
		    	
		   } else if(subst == 'Assign To Corporate Sales' || subst == 'Assign To Insurance' || subst == 'assign to corporate sales'){
		    	$("#corpid").show();
		    	$("#quotesend").show();
		    	$("#agegenderid").hide();
		    	
		    	
		   }else
		   {    $("#corpid").hide();
		    	$("#agegenderid").show();
		   }
		}
    
    jQuery('#basicTable').DataTable(
    	    {        	   
    	       responsive: true,    	       
    	       "scrollY": "150px",
    	       "scrollX": true,
    	       scrollCollapse: true,
    	       "data": getfeedback,
    	       "columns": [
    	                    { "title": "Record_id" },
    	                    { "title": "Next Followupdate" },
    	                    { "title": "Open/Closed" },
    	                    { "title": "Comment", "class": "center", "width": '30%' },
    	                    { "title": "Source Through", "class": "center" },
    	                    { "title": "Status", "class": "center" },
    	                    { "title": "Substatus", "class": "center" },
    	                    { "title": "Validity", "class": "center" }, 
    	                    { "title": "CurrentDate", "class": "center" },    	                       	               
    	                    { "title": "Interested In", "class": "center" },
    	                    { "title": "Closure Reason", "class": "center" },
    	                    { "title": "Package Pitched", "class": "center" },
    	                    /*{ "title": "Rating", "class": "center" },
    	                    { "title": "Covid-19 Status", "class": "center" },
    	                    { "title": "100ML(100_Box_Qty)", "class": "center" },
    	                    { "title": "200ML(500_Box_Qty)", "class": "center" },
    	                    { "title": "500ML(20_Box_Qty)", "class": "center" },
    	                    { "title": "1LTS(10_Box_Qty)", "class": "center" },
    	                    { "title": "5LTS(2_Box_Qty)", "class": "center" },
    	                    { "title": "10LTS(1_Box_Qty)", "class": "center" },
    	                    { "title": "Total_Box_Qty", "class": "center" }, */
    	                    { "title": "Member_Id", "class": "center" },
    	                    { "title": "WhatsApp_No", "class": "center" },
    	                    { "title": "Leader_Name", "class": "center" }],
    	                
    	       order: [[0, 'asc']],
    	       stateSave: false,
    	       bFilter: false,
    	       iDisplayLength: 5,
    	       language : {    				
			    	    	"decimal": ",",
			    			"thousands": ".",
			    			"lengthMenu": "",
			    			"zeroRecords": "Nothing found - sorry",
			    			"info": "",
			    			"infoEmpty": "No records available",
			    			"infoFiltered": "(filtered from _MAX_ total records)"   				
    			},
    	       destroy : "true"
    	    });
	$("#updateForm").validate({
		 
        rules: {
			listsustatus : "required",				
		//	fdatetime:"required",			
			clrname:"required",
			callerlist : "required",
			trRecordID : "required",
			sale_type : "required",
			trMemberID : "required",
		    validinreason:"required",
		    rateCust:"required",
		    covid_19_result:"required",
		    clname:{
		    	required:true,
		    	stringWithspace:true,
		    },
		    age:{
	  			   digits:true,
	  			   range: [18, 100]
	  		   },
	  		alternateno:{
	  			   number:true,
	  			   maxlength:15
	  		},
            email:{
                email: true
             },
		    fdatename:"required",
		    qdatename:"required",
		    citylist:"required",
		    companyname:{
		    	required:true,
		    	stringWithspace:true,
		    },
		    empno:{
         	   required:true,
	  		   digits:true,
           },
           designation:{
         	   required:true,
         	   stringWithspace:true,
           },
           pkg_pitched: "required",
           s_100_ML:{
         	  digits:true,
         	  maxlength:10,
           },
           s_200_ML:{
         	  digits:true,
           	  maxlength:10,
           },
           s_500_ML:{
         	  digits:true,
         	  maxlength:10,
           },
           s_1_LTS:{
         	  digits:true,
         	  maxlength:10,
           },
           s_5_LTS:{
         	  digits:true,
         	  maxlength:10,
           },
           s_10_LTS:{
         	  digits:true,
         	  maxlength:10,
           },
           total_box_qty:{
         	  digits:true,
           },
           age:{
         	   required:true,
	  		   digits:true,
           },
           gender:{
         	   required:true
           },
           sale_done_amount:{
         	   required:true,
	  		   digits:true,
	  		 maxlength:10,
	  		minlength:2,
           }
		    
        },
        messages: {
        	clname: "Please Enter Client Name",
        	listsustatus :"Please Select Sub-Status",        	
        //	fdatetime:"Please Select Followup time",       
        	clrname:"Please Add Comment",
        	callerlist:"Please Select Updated by",
        	trRecordID : "Please Enter only Captured Order Id",
        	sale_type : "Please Select Sale Type",
        	trMemberID : "Please Enter Member Id",
        	validinreason: "Please Select a Reason",
        	gender : "Please Select gender",
        	age:{
            	 digit:"Please enter valid Age",
             	 range:"Age must be 18 years or above"
             },
            alternateno: {
          	  number:'Please enter valid Cell No.',
          	  minlength:'Please enter valid Cell No.'
            },
            sale_done_amount:{
           	 required:"Please Enter amount",
             digits:"Please Enter Digits Only",
       	     maxlength:"Amount enter more than 10 digits",
       	     minlength:"Amount atleast two digit value",
            },
        	email: "Please Enter valid email address",
        	fdatename:"Please Select Followup Date",
        	qdatename:"Please Select Quote_send_date",
        	citylist:"Please select a valid city",
        	pkg_pitched: "Please select Pkg Pitched",
        	 s_100_ML:{ 
        		  digits:"Please Enter valid Value",
        		  maxlength:"Please enter 10 digits only",
             },
             s_200_ML: {
            	  digits:"Please Enter valid Value",
            	  maxlength:"Please enter 10 digits only",
             },
             s_500_ML:{ 
            	 digits:"Please Enter valid Value",
           	     maxlength:"Please enter 10 digits only",
             },
             s_1_LTS:{
            	  digits:"Please Enter valid Value",
            	  maxlength:"Please enter 10 digits only",
             },
             s_5_LTS:{            	 
                  digits:"Please Enter valid Value",
                  maxlength:"Please enter 10 digits only",
             },
             s_10_LTS:{
            	  digits:"Please Enter valid Value",
            	  maxlength:"Please enter 10 digits only",
             },
            total_box_qty: "Please Enter valid Value",
        	designation: "Please Enter Designation",
        	empno: "Please Enter Employee No.",
        	companyname: "Please Enter Company Name",
        	rateCust: "Please Select Rating",
        	covid_19_result: "Please Select Covid-19 Status"
        },
       
        submitHandler: function(form) {
        	var url= location.href;       
        	  $.ajax(
      	 	 	    {
      	 	 	       type:'GET',
      	 	 	      // dataType: 'json',
      	 	 	     
      	 	 	       url: 'marketingUpdateFeddback.htm',
      	 	 	       data: $("#updateForm").serialize(),
      	 	 	      
      	 	 		   success: function(response) 
      	 	 		   {      	 		   
       	 	 		   var error='Enter only Captured order id!';	 	       	 	
       	 	 		   if(response == error) 
       	 	 		   {           	 	 		   
       	 	 			$("#actionInfo").html(response);
       	 	 		   }else
           	 	 	   {
       	 	 			  
	       	 	 		    $('#updateButton').hide();
	       	 	        	$('#waitText').show();	       	 	        	
       	 	 			    location.reload(url);
       	 	 			    remind();
               	 	 	}
      	 	 		   }
      	 	 	    }); 
            } 	 	    
	});	
	
	$('#listsustatus').change(function() {		 
		 
		 var getSubStatus = $( "#listsustatus" ).val();
         if ( getSubStatus === 'Payment Received')
	  	  {
	  		$("#trAdditional").show();
	  		$("#trRecordID").focus();
	  		$("#corpid").hide();
	  		 $("#automailerid").hide();
	  	  } else if (getSubStatus === 'Assign To Corporate Sales')
		  {
			  $("#agegenderid").hide();
			  $("#corpid").show();
			  $("#quotesend").show();
			  $("#automailerid").hide();
			   DistributeToCorpoAdmin();
		  } else if (getSubStatus === 'Assign To Insurance')
		  {
			  $("#agegenderid").hide();
			  $("#corpid").show();
			  $("#quotesend").show();
			  $("#automailerid").hide();
			   DistributeToEmplAdmin();
		  }else {
			   $("#corpid").hide();
			  $("#trAdditional").hide();
			  $("#agegenderid").show();
			  $("#automailerid").hide();
			  loadAutoMailerData(getSubStatus);
			  
			  
		  }
	  	});

	 $('#listsustatusPR').change(function() {	
		 
	 var flag = $( "#listsustatusPR" ).val();
	 
 	  if ( flag == 'Followup')
 	  {
 		$("#trMemberIdDiv").hide();
 		$("#trAdditional").hide();
 	  }
 	 else if(flag == 'Sale Done'){
 	  	$("#trMemberIdDiv").hide();
 	  	$("#trMemberID").focus();
 	   }
 	  else if(flag == 'Gmid'){
 		  
 		 callbeneficiaryform(); 		  
	   }	  
 	 $('#listsustatusPR').on("change", putIt);/* prop('selectedIndex',0); */
	 });	  	
	 
	 
	 $("#dob1").dateDropdowns({
			submitFieldName: 'dob1',
			submitFormat: "dd-MM-yyyy",
			displayFormat: 'dmy',
			minAge: 18
		});
});
function validReasonCheck(optionselect){
	   var validInvalidReason = optionselect.value; 
	    
	   if(validInvalidReason == 'Sale done')
	   {
		   var record_id= document.getElementById("id").value; 
		   getsaledonecount(record_id);
	    
	   }
		
	}
var paramid = ${param.Id};
function exportMyOwnList() {
    var myValFdate;
    var feedbackSpiltVal;
    
    for (var k = 0; k < myfeedbackVariable.length; k++) {
        if (myfeedbackVariable[k][5] != null) {
            myValFdate = myfeedbackVariable[k][5].replace(/\,/g, "");
        } else {
            myValFdate = " ";
        }
        myfeedbackVariable[k][5] = myValFdate;
        myfeedbackVariable[k][8] = "";
    }

    var csvContent = "data:text/csv;charset=utf-8,";
    var header = ["Record ID", "Followup Date", "Open/Closed", "Interested In", "Source Through", "Status", "Substatus", "Valid/Invalid", "CurrentDate",  "Valid/Invalid Reason", "Package Pitched"];

    csvContent += header.join(",") + "\n";

    for (var j = 0; j < myfeedbackVariable.length; j++) {
        if (myfeedbackVariable[j][6] != null) {
            var myVal = myfeedbackVariable[j][6].replace(/\,/g, "");
        } else {
            myVal = " ";
        }

        var feedbackCommaSplit = myfeedbackVariable[j][2].replace(/\,/g, " ");
        feedbackSpiltVal = feedbackCommaSplit.replace(/\s/g, " ");
        myfeedbackVariable[j][2] = feedbackSpiltVal;
        myfeedbackVariable[j][6] = myVal;

        var dataString = myfeedbackVariable[j].join(",");
        csvContent += j < myfeedbackVariable.length - 1 ? dataString + "\n" : dataString;
    }

    var encodedUri = encodeURI(csvContent);
    var link = document.createElement("a");
    link.setAttribute("href", encodedUri);
    link.setAttribute("download", "LeadData.csv");
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
}


</script>

</head>

<body>
	
		<div class="col-1-1" style="margin-top:10px">
        <div class="contentpanel" style="margin-top:-30px !important;">
            <div class="panel panel-primary-head">                      
				<table id="basicTable" class="table table-striped table-bordered responsive">
				<sec:authorize access="hasCustomPermission('/corporate/CorporateExcelSheetExport'')">						
<!--                   	     <input type="button"  class="btn btn-primary" id="exportPopupData" value="Export Data" Style="margin-top:30px;margin-left:560px;" onclick="exportMyOwnList();">
 -->                      </sec:authorize>
				</table>
			</div>
        </div>
	</div>
	<div class="col-1-1" id="updateformdiv" >
		<div class="form">
			<form class="basic-grey" id="updateForm">
						
			<div class="col-1-3">
			
			<span class="fieldgroup">
				<label>
					<span>City* :</span>
					<select name="citylist" id="citylist" tabindex="1">  
					  <c:choose>
					     <c:when test="${fn:toLowerCase(fcity) == 'other' || fn:toLowerCase(fcity)== 'na' || fn:toLowerCase(fcity)== 'n/a' || fcity== ''}">	
					       <c:forEach items="${CityList}" var="City">
					          <c:choose>
					             <c:when test="${fn:toLowerCase(City) == 'other'}"> 
				                    <option value="${City}" selected >${City}</option>
				                 </c:when>
				                 <c:otherwise>
				                    <option value="${City}">${City}</option>
				                 </c:otherwise>
				              </c:choose>
	                       </c:forEach>
					    </c:when>
					    <c:otherwise>         
	        	           <option value="${fcity}">${fcity}</option>         
		                </c:otherwise> 
		              </c:choose>
		            </select>
				</label>
			</span>
			<div id="pincode" style="display:none;">
			<span class="fieldgroup" style>
			    <label> 
				<span>Pincode* :</span>
					<input type="text" id="pincode" name="pincode" placeholder="Pincode" value="${PINCODE}" tabindex="2">
				</label>
			</span>	
			</div>
			<span class="fieldgroup">
			    <label> 
				<span>Address* :</span>
					<input type="text" id="address" name="address" placeholder="Address" value="Address" tabindex="2"><!-- ${address} -->
				</label>
			</span>
			<span class="fieldgroup">
			    <label> 
				<span>Client Name* :</span>
					<input type="text" id="clname" name="clname" placeholder="Name" value="${fname}" tabindex="2">
				</label>
			</span>	
			<span class="fieldgroup">
				<label>
					<span>Email :</span> 
					  <input type="text" id="email" name="email"  placeholder="Email" value="${femail}" tabindex="3">      		
				</label>
			</span>
			<%-- <span class="fieldgroup">
		          <label><span>Contact no * :</span>
			      <input type="text" id="contno" name="contno" placeholder="contact no" value="${contno}" tabindex="15">
		          </label>
		    </span> --%>
			<div id="agegenderid">
				<span class="fieldgroup">
				<label>
				    <span>Gender :</span> <select id="gender" name="gender"	tabindex="4">
									<option value="" selected="selected">Select</option>
									<c:choose>
										<c:when test="${fgender == 'M' || fgender == 'm'}">
											<option value="M" selected="selected">Male</option>
											<option value="F">Female</option>
										</c:when>
										<c:when test="${fgender == 'F' || fgender == 'f'}">
											<option value="F" selected="selected">Female</option>
											<option value="M">Male</option>
										</c:when>
										<c:otherwise>
											<option value="F">Female</option>
											<option value="M">Male</option>
											<option value="-">-</option>
										</c:otherwise>
									</c:choose>
							</select>
						</label>
			</span>
			<span class="fieldgroup">
				<label>
					<span>Age :</span>
					  <input type="text" id="age" name="age"  placeholder="Age" value="${fage}" tabindex="6">      
				</label>
			</span>
			
			
			
			<span class="fieldgroup">
			<label>
			    <span>Interested In :</span>
			    <select name="Interested_In" id="interested" tabindex="7">
			     <option value="">select</option>
				<option value="Business">Business</option>
				<option value="Package">Package</option>
				
			</label>
			</span>
			</div>
			
			<!-- --------Sanitizer------- -->
 <%--  <div class="fieldgroup" id="sanitizer_details" style="display:block;color:black">
			  <label><span>Indus Sanitizer :</span>
							
			  <input type="text"  name="s_100_ML" id="s_100_ML"  value="${s_100_ML}" placeholder="100 ML( 100 Box Qty )" /><br />
				
			  <input type="text" style=" margin-left: 125px;" name="s_200_ML" id="s_200_ML"  value="${s_200_ML}" placeholder="200 ML( 500 Box Qty )"/> <br />
				
			  <input type="text" style=" margin-left: 125px;"  name="s_500_ML" id="s_500_ML" value="${s_500_ML}" placeholder="500 ML( 20 Box Qty )"/> <br />
				
			  <input type="text" style=" margin-left: 125px;" name="s_1_LTS" id="s_1_LTS" value="${s_1_LTS}" placeholder="1 LTS(10 Box Qty)"/> <br />
				
			  <input type="text" style=" margin-left: 125px;" name="s_5_LTS" id="s_5_LTS" value="${s_5_LTS}" placeholder="5 LTS(2 Box Qty)"/> <br />
				
			  <input type="text" style=" margin-left: 125px;"  name="s_10_LTS" id="s_10_LTS"  value="${s_10_LTS}" placeholder="10 LTS(1 Box Qty)"/>
				
         	<!-- </div> -->	
         	
			  </label>
			</div>		 --%>
          
			<div id="corpid" style="display:none;">
		    <%-- <span class="fieldgroup">
		          <label><span>Company name* :</span>
			       <input type="text" placeholder="Company name" value="${companyname}" name="companyname" id="companyname" tabindex="24">
		          </label>
		    </span> --%>
		   <%--  <span class="fieldgroup" style="display:none">
		          <label><span>Employee no* :</span>
			       <input type="text" placeholder="Employee no" value="${empno}" name="empno" id="empno" tabindex="25">
		          </label>
		    </span> --%>
		    <span class="fieldgroup"style="display:none">
		          <label><span>Designation* :</span>
			       <input type="text" placeholder="Designation" value="${designation}" name="designation" id="designation" tabindex="26" style="display:none">
		          </label>
		    </span>
		    </div>

			</div>
			<div class="col-1-3">
				<span class="fieldgroup">
			<label>
				<span>Status* :</span>
				<select name="status" id="status" tabindex="7">
				   <c:choose>
				      <c:when test="${status == 'contactable'}">
				         <option value="Contactable">Contactable</option>
				         <option value="Non - Contactable">Non - Contactable</option>
				      </c:when>
				      <c:otherwise>
					     <option value="Contactable">Contactable</option>
					     <option value="Non - Contactable">Non - Contactable</option>
				      </c:otherwise>
				   </c:choose>
				</select>
			</label>
			</span>
			<span class="fieldgroup" style="margin-left: 20px;">
            <label>
                 <span>Assign To :</span>
            <input type="text" id="memberid" name="member_id" style="width: 200px;">
            </label>
            </span>
                  <span class="fieldgroup" style="margin-left: 20px;">
             <label>            
                 <span >Name :</span>
            <input type="text" id="fullname" name="Leader_Name" style="width: 200px; ">
            </label>
            </span>
            <span class="fieldgroup" style="margin-left: 20px;">
            <label>
                 <span>WhatsApp No :</span>
            <input type="text" id="whno" name="WhatsApp_No" style="width: 200px;">
            </label>
            </span>
          
			<span class="fieldgroup" style="display:none;>
			
				<label>
					<span>Sub Status* :</span>
				
					<c:if test="${SubStatus == 'assign to Marketing'}">
								<select name="listsustatus" id="listsustatusPR" tabindex="8" onchange="corpcheck(this)">
									<option value="" selected>----Select------</option>
									<c:forEach items="${listsustatus}" var="subStatus">
			                		<option value="${subStatus}">${subStatus}</option>
			              		</c:forEach>
			              		<option value="Assign To Marketing"selected>Assign To Marketing</option>
			              		
			              		
								</select>
							</c:if>  
							<c:if test="${SubStatus == 'Feedback Mail'||SubStatus == 'Offer Mail'}">
								<select name="listsustatus" id="listsustatusPR" tabindex="8" onchange="corpcheck(this)">
									<option value="${SubStatus}">${SubStatus}</option>
								</select>
							</c:if>  
						    <c:if test="${SubStatus == 'payment received' || SubStatus == 'sale done' || SubStatus == 'followup' || SubStatus == 'payment received offline'||SubStatus == 'Assign To Corporate Sales'}">
						 	<select name="listsustatus" id="listsustatusPR" tabindex="8"><!-- onchange="corpcheck(this)" -->
						 	            <option value="Followup">Followup</option>
						 		        <option value="Sale Done">Sale Done</option>
						 		        <option value="Gmid">Generate Member Id</option>
										<option value="RT PCR">RT PCR</option>
										<option value="Package related">Package related</option>
										<option value="Specific Test">Specific Test</option>
										<option value="Center Number">Center Number</option>
										<option value="Visa Related">Visa Related</option>
										<option value="MLM">MLM</option>
										<option value="DNA">DNA</option>
										<option value="Payment Received">Payment Received</option>
										<option value="Dubai Sale Done">Dubai Sale Done</option>
										<option value="Counseling">Counseling</option>
						 	</select>
						   </c:if> 
							<c:if test="${SubStatus != 'payment received' && SubStatus != 'sale done' && SubStatus != 'followup' && SubStatus != 'payment received offline'&&SubStatus != 'assign to Marketing'}">
						    <select name="listsustatus" id="listsustatus" tabindex="8" onchange="corpcheck(this)">
						 			<option value="" >----Select------</option>
						 			
			              		<c:forEach items="${listsustatus}" var="subStatus">
			              		
			                		<option value="${subStatus}" selected>${subStatus}</option>
			                		<option value="${subStatus}" <c:if test="${subStatus eq 'Assign To Marketing'}">selected</c:if>>${subStatus}</option>
			              		</c:forEach>
			              	</select>
						 </c:if>
				 </label>
			</span>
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
			<div style="display: none;" id="trMemberIdDiv">
				   <span class="fieldgroup">
					<label>
						<span>Member ID* :</span>
						<input type="text" name="trMemberID" id="trMemberID" tabindex="9"/>
					</label>
				</span>
			</div>
			
			<div style="display: none;" id="trAdditional">
				<span class="fieldgroup">
					<label>
						<span>Order ID* :</span>
						<input type="text" name="trRecordID" id="trRecordID" tabindex="10"/>
					</label>
			        <label style="color: red; margin-left: 52px;" id="actionInfo"></label>
				</span>
				<span class="fieldgroup">
					<label>
						<span>Sale Type :</span>
						<select id="sale_type" name="sale_type" tabindex="11">
							<option value="" selected>--Select--</option>
							<option value="Direct Sale">Direct Sale</option>
							<option value="Convinced">Convinced</option>
							<option value="Guided">Guided</option>
							<option value="Renewal">Renewal</option>
							<option value="New Join">New Join</option>
							<option value="NA">NA</option>
						</select>
					</label>
				</span>
			</div>
				<span class="fieldgroup"  style="display: none;">
				<label>
				<span>Validity :</span>
				<select name="validinvalid" id="validity" onchange="validCheck()" tabindex="12">
				 <option value="">select</option>
				<option value="Interested">Interested</option>
				<option value="Not Interested">Not Interested</option>
				<option value="blank">Blank</option>
				
				
				  
				</select>
			</label>
			</span>
			 <span class="fieldgroup"  style="display: none;">
		          <label><span>Closure Reason* :</span>
			        <select name="validinreason123" id="validinreason123" onchange="validReasonCheck(this)" tabindex="13">
			          <option value="">---Select---</option>
			          
			          <option value="Switched Off">Switched Off</option>
			          <option value="Out of Coverage">Out of Coverage</option>
			          <option value="Call Back">Call Back</option>
			          <option value="Details Via mail">Details Via mail</option>
			          <option value="Incoming Barred">Incoming Barred</option>
			          <option value="Language">Language</option>
			          <option value="Out of service">Out of service</option>
			          <option value="Busy, call back">Busy, call back</option>
			          <option value="Ringing">Ringing</option>
			          <option value="Noncontactable, tried multiple times">Noncontactable, tried multiple times</option>
			          <option value="Voice mail">Voice mail</option>
			          <option value="Do Not Call">Do Not Call</option>
		            </select>
		          </label>
		    </span>	
		    
		    <span class="fieldgroup" style="display: none;">
			    <label> 
				<span>Booking Date* :</span>
					<input type="text" id="bookingDate" name="bookingdate" placeholder="bookingDate" value="${bookingDate}" tabindex="2" >
				</label>
			</span>	
		    <div style="display: none;" id="SaleDoneAmt">
				   <span class="fieldgroup">
					<label>
						<span>Sale Done Amount* :</span>
						 <input type="text" placeholder="Sale Done Amount" maxlength="10" name="sale_done_amount" id="sale_done_amount" tabindex="25">
					</label>
				</span>
			</div>
			<span class="fieldgroup">
				<label>
					<span>Comment* :</span>
				<textarea style="margin-right:40px;" id="clrname"  name="clrname" placeholder="Comment" tabindex="14" ></textarea>
				</label>
			</span>

			</div>
			<div class="col-1-3">
			
			
			<span class="fieldgroup">
			
			            
			<label>
				<span>Package Pitched* :</span>
			<select name="pkg_pitched" id="pkg_pitched" tabindex="24" >
			<option selected value="${pkg_pitched}">${pkg_pitched}</option>
			<option value="NA">NA</option>
			<c:forEach items="${getProductMaster}" var="getProductMaster">        
		       		    <option value="${getProductMaster.product_name}">${getProductMaster.product_name}</option>
		              </c:forEach>
			 <%-- <c:choose>
				      <c:when test="${pkg_pitched == 'NA' || pkg_pitched == ''}">
				           <option value="" selected>----Select------</option>
		              <option value="NA">NA</option>
		              <c:forEach items="${getProductMaster}" var="getProductMaster">        
		       		    <option value="${getProductMaster.product_name}">${getProductMaster.product_name}</option>
		              </c:forEach>
				      </c:when>
				      <c:otherwise>
					     <option value="${pkg_pitched}">${pkg_pitched}</option>
					   
				      </c:otherwise>
				   </c:choose> --%>   
		            </select>
		      </label>      
			<label>
				<span>Open/Closed* :</span>
				<select name="openclose" id="openclose" tabindex="15">
					<option value="Open">Open</option>
					<option value="Close">Close</option>
					<option value="sale done">sale done</option>
				</select>
				
		
			</label>
			</span>
				<span class="fieldgroup" style="margin-left: 20px;display:none" id="inputBoxdiv">
            <label>
                 <span>Member_Id:</span>
            		<input type="text" id="inputBox" style="width: 200px;">
            </label>
            
            </span>
            <span class="fieldgroup" id="hidevalidinreason">
            <label> 
                 <span>Closure Reason* :</span> 
                 <select id="validinreason" name="validinreason" onchange="validReasonCheck(this)"  tabindex="1" >
					
				 </select>
		    </label>
		 	</span>
				<span class="fieldgroup">
				<label>
					<span> Next Followup Date* :</span>
					<input type="text" name="fdatename" id="followupDate" readonly="readonly" tabindex="16">
				</label>
			</span>
			<div id="followupTime" style="display:none;">
			<span class="fieldgroup">
				<label>
					<span>Followup Time* :</span>
					<input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" tabindex="17">
				</label>
			</span>	
			</div>
			<div id="quotesend" style="display:none;">			
			<span class="fieldgroup">
				<label>
					<span>Quote_Send_Date* :</span>
					<input type="text" name="qdatename" id="Quote_send_date" readonly="readonly" tabindex="20" >
				</label>
			</span>
			<span class="fieldgroup" >
				<label>
					<input type=hidden  id="Quote_send_time" name="qdatetime" class="timepicker"  value="00:00:00"placeholder="hh:mm" readonly="readonly" tabindex="21">
				</label>
			</span> </div>		
			<br>
			<span class="fieldgroup" style="display:none;">
			            <label>
					<span>Updated By :</span>
	            <select name="callerlist" id="callerlist" tabindex="18">
		        	    <option value="${loginuser1}">${loginuser1}</option>		             
		            </select>
				</label>
			</span>
			
			
			
			
			
			
			   <span class="fieldgroup" style="display: none;">
			       <input type="text" name="dislistemp" id="dislistemp" value="${dislistemp}">
			   </span>
				<div class="fieldgroup">
				<input id="updateButton" type="submit" style="width:auto; height:auto; margin-left:0%; margin-top: 10%;" value="Submit" class="button" tabindex="19">
			    </div>
			    
			<span class="fieldgroup">
			  <span id="waitText" style="display:none; color: black; margin-left: 112px;">Please wait...</span>
			</span>    
			<input type="hidden" name="id" id="id" value="${param.Id}">
			<input type="hidden" name="areaname" id="areaname" value="${area}">
			<div style="clear:both"></div>
            </div>
			</form>
		</div>
	</div>
	
<div class="box_info col-1-1" id="mmiddiv" style="display: none; width:50%; margin:0px auto; float:none;" >

<form class="basic-grey" id="mmidForm">
<div  class="col-1-2"style="width:50% !important; padding:0px 15px; margin:0px;" id="spanbenf"> 
<h3 style="margin-top:0;">Beneficiary Details</h3>
<hr style="margin:10px 0;">

    <div class="col-1-1 field">
    <input type="checkbox" id="checkself" onclick="getSelf()">
    Self
    </div>

    <div class="col-1-1 field">
    <input type="text" id="firstname" name="beneficiary_name"  placeholder="Full Name" value="" tabindex="1">
    </div>
    
    <div class="col-1-1 field">
    <span class="fieldgroup">
    <label> 
    <input type="text" id="ben_email" name="ben_email"  placeholder="Email ID" value="" tabindex="2">
    </label>
    </span>
    </div>
    
    
    <div class="col-1-1 field"> 
    <span class="fieldgroup">
    <label> 
    <input type="text" id="ben_contact_no" name="ben_contact_no" placeholder="Phone No" value="" tabindex="3">
    </label>
    </span>
     </div>
     
      <div class="col-1-1 field"> 
    <span class="fieldgroup">
    <label> 
    <input type="text" id="address" name="address" placeholder="Address" value="" tabindex="4">
    </label>
    </span>
     </div>
    
    
    <div class="col-1-1 field" style="margin-bottom: -15%;"> <!-- <span class="fieldgroup">
    <label>   					
    
    </label>        
    </span> -->
    <div class="example" >  
    	<input type="text" id="dob1" style="margin-left: -3%; width: 106% !important; background: #F2F2F2;" name="dateOfBirth" value=""  placeholder="Date of Birth" readonly="readonly">
    </div>
    
    </div> 
    
    
    <div class="col-1-1 field">
    <div class="fieldgroup" >
       <label style="margin-top: 5%;"> Gender </label>
    <table width="40%"  style="display:inline-block;vertical-align:middle;">
    <tr>
    <td width="20px"><input type="radio" name="gender" id="dc_male" align="left" value="M" checked="checked" /></td>
    <td width="67px" align="right" style="text-align:left;" colspan="1" >Male</td>
    <td width="10" align="left" colspan="1"><input type="radio"	name="gender" id="dc_female" value="F" /></td>
    <td align="left">Female</td>
    </tr>
    </table>
     
         
    <div class="col-1-2" style="width:50% !important; padding:0px 15px; margin:0px;">
<h3 style="margin-top:0;">Appointment Details</h3>

<hr style="margin-top: 10px; margin-bottom: 11%;">
    <div>
    <input type="text" name="productname" id="productname" value="" readonly>
    </div>
    
     <input type="hidden" name="product_code" id="product_code" value="">
     
    <div class="col-1-1 field">
    <select id="cityname" name="cityname" class="field select medium" tabindex="1" onchange="onCityChange()" style="width: 100% !important">
    <option value="">Select City</option>
    </select>
    </div>

    <div class="col-1-1 field">
    <select id="centrename" name="centrename" class="field select medium" tabindex="1" onchange="getAppList()" style="width: 100% !important">
    <option value="">Select Center Near You</option>
    </select>
    </div>
   
     <input type="hidden" name="centre_code" id="centre_code" value="">
     
    <div class="field col-1-1"> 
    <select id="appt_date" name="appt_date" class="field select medium" tabindex="1" style="width: 100% !important">
    <option value="">Select Appointment Date</option>
    </select>
    </div>
    <div align="left" class="field col-1-1">
    <input type="submit" id="mmidsubmit updateButton" class ="button" value="Submit" style="margin-top: 15%; width:49%">
    <input type="button" id="cancelApptSubmit" class ="button" value="Cancel" onclick="displayFollowUpForm()" style="margin-top: 15%; width:49%">
    </div>
</div>
</form>

</div>


<div id="bendetails" style="display:none">
<h4 align="center" >Beneficiary Details</h4>
	<div style="">
        <div class="contentpanel">
            <div class="panel panel-primary-head">                      	
				<table id="benDetailTable" class="table table-striped table-bordered responsive" style="width:1564px;">
				</table>
				<input type="button" id="hideApointmentDetailsTableButton" class ="btn btn-primary" value="ok" onclick="hideApointmentDetailsTable()" style="float:right; margin-right:10%">
			</div>
        </div>
	</div>
</div>

</body>
</html>