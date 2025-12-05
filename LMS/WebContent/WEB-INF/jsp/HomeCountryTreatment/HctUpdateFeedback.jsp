<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
	<title>Update Feedback</title>
	<link href="<%= context%>/css/jquery.datetimepicker.css" rel="stylesheet">
	<link href="<%= context%>/css/style.default.css" rel="stylesheet">
	<link href="<%= context%>/css/select2.css" rel="stylesheet">		
	<link href="<%= context%>/css/simplegrid.css" rel="stylesheet" />
	<link href="<%= context%>/css/style.datatables.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.responsive.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.bootstrap.css" rel="stylesheet">
	<link rel="stylesheet" type="text/css" href="<%= context%>/css/form.css">	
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
 <style>
        .ui-autocomplete { 
            cursor:pointer; 
            height:120px; 
            overflow-y:scroll;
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
<script src="<%= context%>/js/empanelment/empanelmentleads.js"></script>
<script src="<%= context%>/js/functions.js"></script> 
<script type="text/javascript" src="<%= context%>/js/jquery-validate.js"></script>
<script>
var getval='${reason}';
var bb = '${clocation}';
jQuery(document).ready(function(){	
		 $("#followupDate_lead").datepicker({	 
	        dateFormat: "yy-mm-dd",
	        showOtherMonths: true,
	        selectOtherMonths: true,
	        showButtonPanel: false,
	        changeMonth: true,
	        changeYear: true,
	        gotoCurrent: true,
	        timepicker: false,
	        showTimepicker: false,
	        minTime: false,
	        setDate:new Date()
	    });
		
		
	 $("#followupDate_lead").each(function () {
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
			$("#followupDate_lead").val(today);
	       // $(this).datetimepicker();
	      }); 
	$('#closePopup').click( function () {	
		hideclosePopup();	
	});
	document.getElementById('divCheckboxId').style.display = 'none';
	document.getElementById('lcc').style.display = 'none';
    document.getElementById('lto').style.display = 'none';
    document.getElementById('lsubject').style.display = 'none';
    document.getElementById('lbody').style.display = 'none';
	$("#cloc").hide();
	$("#renewalDate").datepicker({
	      dateFormat: 'yy-mm-dd',
	      minDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#renewalDate').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	
	    var str = bb;
		var str_array = str.split(',');
		for(var i = 0; i < str_array.length; i++) {
			str_array[i] = str_array[i].replace(/^\s*/, "").replace(/\s*$/, "");
	$('#updateForm').find(':checkbox[name^="cityValue"]').each(function () {
         $(this).prop("checked", ($.inArray($(this).val(), str_array) != -1));
     });
	document.getElementById("coverage_location").value = str_array;
	}
		var City = document.getElementById("covera").value;
		$('#covera').autocomplete({
			source : function(request, response) {
				jQuery.ajax({
					url : 'getCityList.htm?city='+ City,
					dataType : 'json',
					type : 'GET',
					data : {
						City : request.term
					},
					beforeSend: function()
			         {
						$('#divCheckboxId').html('');
			         },
			         
					success : function(data) {
						if(data!=null)
							{
						 for (i = 0; i < data.length; i++) {
                             $("#divCheckboxId").append("<input type='checkbox' id='chk-" + i + "' name='" + data[i] + "' value="+data[i]+" onclick='callCity("+i+")' /> " + data[i]) ;
                             $("#divCheckboxId").append('</br>');
                         }
						  var checkboxes = document.getElementById("checkboxes");
						  var secondCheckbox = document.getElementById("divCheckboxId");
						  if (!expanded) {
						    checkboxes.style.display = "block";
						    secondCheckbox.style.display = "none";
						  }
						  else {
							    checkboxes.style.display = "none";
							    secondCheckbox.style.display = "block";
							  }
							}
						else{
							document.getElementById("covera").value="";
							$('#checkboxes').hide();
							$('#divCheckboxId').hide();
							alert("No Record Found...");
						    }
						 if(City=="")
							{
							$('#checkboxes').hide();
							}
						else
							{
							$('#divCheckboxId').show();
							} 
						 response(jQuery.map(data, function(item) {
							return {
								label : item.data,
								value : item.data,
								id : id
							};
						}));  

					},
				});
			},
			  minLength : 3,
		});

	
	$.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getEnquiryStatus.htm",
	     success: function(response)
	     {
	    	 var str = "";
		    	for(var i = 0; i<response.length; i++){
		    		str = str + "<option value='" + response[i] + "'>" + response[i][0] + "</option>" ;
		    	}
		    	$('#enquiryStatus').html(str);
		 },
	     error: function(response)
	     {
	     }
 });	
	$.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getEmpanelmentEmpList.htm",
	     success: function(response)
	     {
	    	 var str = "";
		    	for(var i = 0; i<response.length; i++){
		    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
		    	}
		    	$('#empanelment_Emp_List').html(str);
		 },
	     error: function(response)
	     {
	     }
});	
	jQuery.fn.multiselect = function() {
	    $(this).each(function() {
	        var checkboxes = $(this).find("input:checkbox");
	        checkboxes.each(function() {
	            var checkbox = $(this);
	            // Highlight pre-selected checkboxes
	            if (checkbox.prop("checked"))
	                checkbox.parent().addClass("multiselect-on");
	            // Highlight checkboxes that the user selects
	            checkbox.click(function() {
	                if (checkbox.prop("checked"))
	                    checkbox.parent().addClass("multiselect-on");
	                else
	                    checkbox.parent().removeClass("multiselect-on");
	            });
	        });
	    });
	};
	
	var subStatus = '${SubStatus}';
	var openclose = '${openclose}';
	var getfeedback = ${getmodeldata};
	
	if (getfeedback && getfeedback.length > 0) {
		var hospital_name = getfeedback[0][1];
		$("#Hospital_Name").val(hospital_name);
		
	    var status = getfeedback[0][2];  
	    if(status=="Prospect" || status=="Convert"||status=="Submitted")
		{
		    	$("#sub_status_div").css('display','block');	
		    	$("#reason_div").css('display','none');
		}
		else{
			$("#Sub_Status option").removeAttr("selected");
			$("#reason_div").css('display','block');
			$("#sub_status_div").css('display','block');	
		}
		 var subStatus = $("#Sub_Status");
		 var Sub_Status = getfeedback[0][3];
	  	  subStatus.empty();
	  	 var prospect_status = ['Lead Received','Lead Received ( WIP )','Quote Requested ( To Hospital )','Quote Received ( From Hospital )','Quote Given ( To Insurance )']; 
		 var convert_status = ['Approval From Insurance','Approval From Insurance ( WIP )','Admission done','Discharge done','GOP Followup ( With Insurance )','GOP Received ( From Insurance )'];
		 var NotValid_status = ['Lead Closed']; 
		 var submitted_status=['Invoice Submitted ( To Insurance )']; 
		 if (status == "Convert") {
	            // Append options for Prospect
	          
	        	for(var i=0;i < convert_status.length;i++)
	        	{
	        		if(convert_status[i] == Sub_Status)
	        		{
	        			subStatus.append("<option value='" + convert_status[i] + "' selected>"+ convert_status[i] +"</option>");
	        		}
	        		else{
	        			subStatus.append("<option value='" + convert_status[i] + "'>"+ convert_status[i] +"</option>");
	        		}
	 	           
	        	}
	           
	        } 
		 else if (status == "Prospect") {
	            // Append options for Prospect
	          
	        	for(var i=0;i < prospect_status.length;i++)
	        	{
	        		if(prospect_status[i] == Sub_Status)
	        		{
	        			subStatus.append("<option value='" + prospect_status[i] + "' selected>"+ prospect_status[i] +"</option>");
	        		}
	        		else{
	        			subStatus.append("<option value='" + prospect_status[i] + "'>"+ prospect_status[i] +"</option>");
	        		}
	 	           
	        	}
	           
	        } 
		 else if (status == "Submitted") {
	            // Append options for Prospect
	          
	        	for(var i=0;i < submitted_status.length;i++)
	        	{
	        		if(submitted_status[i] == Sub_Status)
	        		{
	        			subStatus.append("<option value='" + submitted_status[i] + "' selected>"+ submitted_status[i] +"</option>");
	        		}
	        		else{
	        			subStatus.append("<option value='" + submitted_status[i] + "'>"+ submitted_status[i] +"</option>");
	        		}
	 	           
	        	}
	           
	        } 
		 else if (status == "Not Valid"||status == "Non Convert") {
	            // Append options for Prospect
	          
	        	for(var i=0;i < NotValid_status.length;i++)
	        	{
	        		if(NotValid_status[i] == Sub_Status)
	        		{
	        			subStatus.append("<option value='" + NotValid_status[i] + "' selected>"+ NotValid_status[i] +"</option>");
	        		}
	        		else{
	        			subStatus.append("<option value='" + NotValid_status[i] + "'>"+ NotValid_status[i] +"</option>");
	        		}
	 	           
	        	}
	           
	        } 
		
				  
	    $("#Status option[value='"+ status +"']").attr("selected", "selected");
		  var myRadioBtn = $("#basicTable").html("<tr><td><input type='radio' id='' name=''></td></tr>");
		  
		 
		  

	}
	
	  var myRadioBtn = $("#basicTable").html("<tr><td><input type='radio' id='' name=''></td></tr>");
	if(getfeedback!="")
	{
		if(getfeedback[0][5]== null) {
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
			var foldate = new Date(getfeedback[0][5]);
		    var folday = foldate.getDate();
		    var folmonth = foldate.getMonth()+1;
		    var folyear = foldate.getFullYear();
		    var folh =foldate.getHours(); 
		    var folm=foldate.getMinutes(); 	
		    var foldate = folyear + '-' + folmonth + '-' + folday;
		    $('#followupDate').val(foldate);
		}
		 if(getfeedback!="")
		{
			 var input=document.getElementById("attachment");
			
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
		
	if(subStatus == 'sale done' && openclose == 'close')
	{
	  $("#updateForm :input").prop("disabled", true);
	} 
	
    var globalNo = 1;
   
    jQuery('#basicTable').DataTable(
    	    {       	   
    	       responsive: true,    	       
    	       "scrollY": "150px",
    	       "scrollX": true,
    	       scrollCollapse: true,
    	       "data": getfeedback,
    	       "columns": [
   	                    { "title": "Record_id"},
   	                    { "title": "Hospital Name", "class": "center","width": '10%',"defaultContent":"N/A" },
						{ "title": "Main Status", "class": "center", "width": '10%',"defaultContent":"N/A" },
						{ "title": "Sub Status", "class": "center","width": '10%',"defaultContent":"N/A" },
						{ "title": "Reason", "class": "center","width": '10%',"defaultContent":"N/A" },
	                    { "title": "Patient Interaction" ,"defaultContent":"N/A"},
	                    { "title": "Insurance Interaction", "class": "center","defaultContent":"N/A" },  
	                    { "title": "Hospital Interaction", "class": "center","defaultContent":"N/A" },
	                    { "title": "Followup Done On Date", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    { "title": "Next followup Date", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    { "title": "Followup Date", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    { "title": "Admission Count", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    { "title": "Approximate Cost", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    { "title": "Probability", "class": "center","width": '10%',"defaultContent":"N/A"},
	                    ],
   	                
   	                     	      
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
	        	company_name:"required",				
			//	fdatetime:"required",			
				clrname:"required",
				callerlist : "required",
			    clname:{
			    	required:true,
					stringWithspace:true,
					isEndWithSpace : true,
			    },
			    alternateno:{
		  			   number:true,
		  			   isEndWithSpace:true,
		  			   minlength:10,
		  			   maxlength:15,
		  		},
	            email: {
	            	isEndWithSpace:true,
	                email: true,
	                
	             },
			    fdatename:"required",
			    followup_type:"required",
			    statusreason:"required",
	            coverage_location:"required",
			    citylist:"required",
			    companyname:{
			    	required:true,
					stringWithspace:true,
			    },
			    empno:{
	         	   required:true,
	         	   isEndWithSpace : true,
		  		   digits:true,
		  		   maxlength:6,
	           },
	        
		       designation:{
			       required:true,
				   stringWithspace:true,
				   isEndWithSpace : true,
		       },
		       mo_corporate_id:{
			   digits:true,
			   maxlength:6,
		       },
		       product:{
		    	   required:true,
		    	   checkproduct:true,
		       },
		       subproduct :"required",
		       contract_value:{
		    	   required:true,
		    	   digits:true,
		    	   minlength:2,
		    	   maxlength:6,
		       },
		       next_followup_type :"required"
		   },
		   messages: {       	
			      // 	fdatetime:"Please Select Followup Time",       
			       	clrname:"Please Add Comment",
			       	callerlist:"Please Select Updated by",
			       	alternateno: {
			         	  number:'Please Enter valid Cell No.',
			         	  minlength:'Enter atleast Ten Digits',
			           },
			        empno : {
			        	 required:"Please Enter No. of Employees",
			        },
			       	email: {
			       		email: "Please Enter valid Email Id",
			       	},
			       	fdatename:"Please Select Followup Date",
			       	citylist:"Please Select a valid City",
			       	ben_contact_no:"Please Enter valid Contact No.",
			       	mo_corporate_id:"Please Enter No more than 6 digits.",
			        followup_type:"Please Select Followup Type",
			        statusreason:"Please Select Status Reason",
				    subproduct : "Please Select a Sub Product",
			        coverage_location:"Please Select Coverage Location",
			        next_followup_type : "Please Select Next Followup Type",
			        clname: {
			        	 required:"Please Enter Client Name",
			        },
			        designation:{
			        	required:"Please Enter Designation",
			        },
			        contract_value:{
			        	required:"Please Enter Designation",
			        }
			       }
				});
});
var myfeedbackVariable = ${getmodeldata};


jQuery.validator.addMethod("stringWithspace", function(value,element) {
	var flag = false;
	var str = /^[A-Za-z ]{0,500}$/;
	if (str.test(value)) {
		flag = true;
	}
	return flag;
}, "No Digit and special Symbol"); 
jQuery.validator.addMethod("checkproduct", function(value,
		element) {
	var flag = true;
	
	if (value == "No Product") {
		flag = false;
	}
	return flag;
}, "Please selcet Product"); 
function UpdateData(link)
{
	 var PdfFiles = "";
	 var input = document.getElementById('attachment');
	 for (var i = 0; i < input.files.length; ++i)  { 
			  PdfFiles =PdfFiles+input.files.item(i).name;
	 }
	  str =$("#updateForm").serialize();
	  str = str + "&attachment=" + PdfFiles;
	  var url= location.href;   
	  $.ajax(
	 	 	    {
	 	 	       type:'POST',
	 	 	      // dataType: 'json',
	 	 	       url: link,
	 	 	       data: str ,
	 	 		   success: function(response) {
	 	 			 $('#updateButton').hide();
 	 	        	 $('#waitText').show();	    
 	 	        	 window.close();
 	 	        	 window.opener.location.reload();	 	
	 	 		   if(response == error) 
	 	 		   {           	 	 		   
	 	 			$("#actionInfo").html(response);
	 	 		   }
	 	 		   }
	 	 	    });  	
    } 
  




function UpdateFormValidations(){
	var covLocation = document.getElementById("coverage_location").value;
	if(covLocation=="")
		{
		$("#cloc").show();
		}
	else{
		$("#cloc").hide();
		var form = $('#updateForm');
		if(!form.valid())
		{
			form.submit();
		}
		else {    
				var str2 = new FormData(document.getElementById('updateForm'));
				$.ajax({
					type : 'POST',
					url : 'EmplstoreAttachment.htm',
					data : str2,
					processData : false,
					contentType :false,
					success : function(response) {
						UpdateData('updateEmplFeedback');
					},
					error : function() {
						$('#loadingImage').hide();
					}
				 }); 	
		    }
		}
}
var expanded = false;
function showCheckboxes() {
  var checkboxes = document.getElementById("checkboxes");
  var divCheckbox = document.getElementById("divCheckboxId");
  if (!expanded) {
    checkboxes.style.display = "block";
    divCheckbox.style.display = "none";
    expanded = true;
  } else {
    checkboxes.style.display = "none";
    expanded = false;
  }
}

function callCity(cityId)
{
	$("#cloc").hide(); 
		var allCitiesId = document.getElementById("chk-"+cityId).value;
	        var values = [];
	        $('input:checked').each(function() {
	        	 values.push($(this).val());
	        });
	        $('[name="coverage_location"]').attr({value: values.join(', ')});
	}
function exportMyOwnList()
{
	var myValFdate;
	var myValUdate;
	var feedbackSpiltVal;
	for (var k = 0; k < myfeedbackVariable.length; k++) {
		if(myfeedbackVariable[k][5]!=null){
			myValFdate = myfeedbackVariable[k][5].replace(/\,/g,"");
			} else {
	    		   myValFdate =  " ";
	    	}
	    	myfeedbackVariable[k][5] = myValFdate;
	    	myfeedbackVariable[k][8] = "";
   } 
	var csvContent = "data:text/csv;charset=utf-8,";
	var header = ["Record ID","Enquiry Status","Feedback","Next Followup Type","Attachment","Followup Date","Update Date","Updated By"];
	   for(var p = 0; p <1; p++)
	    {
	     csvContent = csvContent + header + "\n" ;
	     for (var j = 0; j < myfeedbackVariable.length; j++) {
	    	if(myfeedbackVariable[j][6]!=null){
			  var myVal = myfeedbackVariable[j][6].replace(/\,/g,"");
			} else {
	    	  myVal =  " ";
	    	}
	    	var feedbackCommaSplit = myfeedbackVariable[j][2].replace(/\,/g," ");
	    	feedbackSpiltVal = feedbackCommaSplit.replace(/\s/g," ");
	    	myfeedbackVariable[j][2] = feedbackSpiltVal;
	    	if(myfeedbackVariable[j][1]==null){
	    		myfeedbackVariable[j][1]="N/A";
	    	}
	    	if(myfeedbackVariable[j][2]==null){
	    		myfeedbackVariable[j][2]="N/A";
	    	}
	    	if(myfeedbackVariable[j][3]==null){
	    		myfeedbackVariable[j][3]="N/A";
	    	}
	    	if(myfeedbackVariable[j][4]==null){
	    		myfeedbackVariable[j][4]="N/A";
	    	}
	    	if(myfeedbackVariable[j][5]==null){
	    		myfeedbackVariable[j][5]="N/A";
	    	}
	    	myfeedbackVariable[j][6] = myVal;
	    	if(myfeedbackVariable[j][6]==null){
	    		myfeedbackVariable[j][6]="N/A";
	    	}
	   		var dataString = myfeedbackVariable[j].join(",");
	   		csvContent += j <myfeedbackVariable.length ?dataString+ "\n" : dataString;
	     } 
	   }
		var encodedUri = encodeURI(csvContent);
		var link = document.createElement("a");
		link.setAttribute("href", encodedUri);
		link.setAttribute("download", "LeadData.csv");
		document.body.appendChild(link); // Required for FF
		link.click();
		document.body.removeChild(link);
}
function setEditable(stCount, event) {
	 $("#cloc").hide(); 
	$(function() {
		var aa = document.getElementById("id_"+stCount).value;
	        var values = [];
	        $('input:checked').each(function() {
	        	 values.push($(this).val());
	        });
	        $('[name="coverage_location"]').attr({value: values.join(', ')});
	    }); 
	} 
var paramid = ${param.Id};
</script>
<script>
	$(document).ready(function() {
		
		 $("#Status").on("change", function(){
			 var data_sel =  $(this).val();
			 //	alert(data_sel);
			  $("#Status option").removeAttr("selected");
			 var getfeedback = ${getmodeldata};
				if(getfeedback != "")
				{
					var status = getfeedback[0][2];
					  $("#Status option[value='"+ status +"']").removeAttr("selected");	
				}
			    
			   
			
			    //$("#Status option:selected").removeAttr("selected");
			  	 var subStatus = $("#Sub_Status");
			  	  subStatus.empty();
			  	subStatus.append("<option value=''>------Select------</option>");
				$("#Status option[value='"+ data_sel +"']").attr("selected", "selected");
				 if(data_sel=="Prospect" || data_sel=="Convert"||data_sel=="Submitted")
					{
					    	$("#sub_status_div").css('display','block');	
					    	$("#reason_div").css('display','none');
					}
					else{
						$("#Sub_Status option").removeAttr("selected");
						$("#reason_div").css('display','block');
						$("#sub_status_div").css('display','block');	
					}	 
				 var prospect_status = ['Lead Received','Lead Received ( WIP )','Quote Requested ( To Hospital )','Quote Received ( From Hospital )','Quote Given ( To Insurance )']; 
				 var convert_status = ['Approval From Insurance','Approval From Insurance ( WIP )','Admission done','Discharge done','GOP Followup ( With Insurance )','GOP Received ( From Insurance )'];
				 var NotValid_status = ['Lead Closed']; 
				 var submitted_status=['Invoice Submitted ( To Insurance )']; 
				 if (data_sel == "Prospect") {
					 for(var i=0;i < prospect_status.length;i++)
						 {
					 
					   subStatus.append("<option value='" + prospect_status[i] + "'>"+ prospect_status[i] +"</option>");
					 
			        } 
				 }
				
				 else if (data_sel == "Convert") {
					 for(var i=0;i < convert_status.length;i++)
			        	{
			        	
			        		subStatus.append("<option value='" + convert_status[i] + "'>"+ convert_status[i] +"</option>");
			 	           
			        	}
			           
			        } 
				 else if (data_sel == "Submitted") {
					 for(var i=0;i < submitted_status.length;i++)
			        	{
			        	
			        		subStatus.append("<option value='" + submitted_status[i] + "'>"+ submitted_status[i] +"</option>");
			 	           
			        	}
			           
			        } 
				 else if (data_sel == "Not Valid"||data_sel == "Non Convert") {
					 for(var i=0;i < NotValid_status.length;i++)
			        	{
			        	
			        		subStatus.append("<option value='" + NotValid_status[i] + "'>"+ NotValid_status[i] +"</option>");
			 	           
			        	}
			           
			        } 
		     
		    });
		
		 $("#interaction").on("change", function(){
			    var data_sel =  $(this).val();
			    //$("#Status option:selected").removeAttr("selected");
			    $("#patient_interaction").css('display','none');
			    $("#insurance_interaction").css('display','none');
			    $("#hospital_interaction").css('display','none');
			    $("#patient_interaction").val('');
			    $("#insurance_interaction").val('');
			    $("#hospital_interaction").val('');
			   	if(data_sel  == 0)
			   	{
			   	  $("#patient_interaction").css('display','block');
			   	}
			   	else if(data_sel  == 1)
			   	{
			   	  $("#insurance_interaction").css('display','block');
			   	}
			   	else{
			   		$("#hospital_interaction").css('display','block');
			   	}
		 });
		 $("#Sub_Status").on("change", function(){
			  
			    var getfeedback = ${getmodeldata};
			    var Sub_Status = "";
			    if(getfeedback !="")
			    {
			    	   Sub_Status = getfeedback[0][3];
			    }
			    
			    var data_sel =  $(this).val();
			  
			    $("#Sub_Status option").removeAttr("selected");
			    $("#Sub_Status option[value='"+ status +"']").prop("selected", false);
			    $("#Sub_Status option[value='"+ data_sel +"']").prop("selected", true);

			    if (data_sel == "Quote Requested ( To Hospital )" || data_sel == "Quote Received ( From Hospital )" || data_sel == "Quote Given ( To Insurance )"
			    		|| data_sel == "Admission done" || data_sel == "Discharge done" || data_sel == "GOP Received ( From Insurance )" || data_sel == "Invoice Submitted ( To Insurance )" || data_sel == "Lead Received ( WIP )"
			    		|| data_sel == "Approval From Insurance"|| data_sel == "Approval From Insurance ( WIP )"|| data_sel == "GOP Followup ( With Insurance )") {
			        $("#Admission_Date_div").show();
			    } else {
			        $("#Admission_Date_div").hide();
			    }	 
			    

				  if(data_sel == "Lead Received ( WIP )" || data_sel == "Quote Requested ( To Hospital )" || data_sel == "Quote Given ( To Insurance )"
		    		|| data_sel == "Approval From Insurance ( WIP )"|| data_sel == "GOP Followup ( With Insurance )"){
					  $("#NextFollowupDate").show();
				    } else {
				        $("#NextFollowupDate").hide();
				    }	
			});	 
		 
		 
	});
</script>
<style>
  .multiselect {
    width: 200px;
  }

  .selectBox {
    position: relative;
    display: inline-block;
  }

  .selectBox select {
    width: 100%;
    font-weight: bold;
    padding: 8px;
    border: 1px solid #ccc;
    border-radius: 4px;
    box-sizing: border-box;
    background-color: #fff;
    cursor: pointer;
  }

  .overSelect {
    position: absolute;
    left: 0;
    right: 0;
    top: 0;
    bottom: 0;
  }

  .ScrollStyle {
    max-height: 150px;
    overflow-y: scroll;
  }

  #checkboxes {
    display: none;
    border: 1px #dadada solid;
    border-radius: 4px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  }

  #checkboxes label {
    display: block;
    padding: 8px;
    cursor: pointer;
    transition: background-color 0.3s;
  }

  #checkboxes label:hover {
    background-color: #1e90ff;
    color: #fff;
  }

  .light-grey {
    background-color: #f2f2f2;
    border: 1px solid #ccc;
    padding: 8px;
    width: 100%;
    box-sizing: border-box;
    border-radius: 4px;
    margin-bottom: 10px;
  }
</style>

</head>
<body>
	<div class="col-1-1" style="margin-top:10px">
        <div class="contentpanel" style="margin-top:-30px !important;">
            <div class="panel panel-primary-head">                      
				<table id="basicTable" class="table table-striped table-bordered responsive">
				<%-- <sec:authorize access="hasCustomPermission('/corporate/CorporateExcelSheetExport')">						
                  	     <input type="button"  class="btn btn-primary" id="exportPopupData" value="Export Data" Style="margin-top:20px;margin-left:5px;" onclick="exportMyOwnList();">
                      </sec:authorize> --%>
				</table>
			</div>
        </div>
	</div>
	<!--UpdateForm  -->
	<div class="col-1-1" id="updateformdiv" >
	<div class="form">
       <form class="basic-grey" action="updateEmplFeedbackHtc" method="post" id="updateForm" enctype="multipart/form-data" style="margin-top:40px;"> 
        <div class="col-1-3" >
        <span class="fieldgroup">
          	<label><span>Contact No* :</span>
          	<input type="text" id="Contact_No" name="Contact_No" value="${Contact_No}" tabindex="24" readonly="readonly" class="light-grey" >
          	</label>
          </span>
         <span class="fieldgroup">
          	<label><span>First Name* :</span>
          	<input type="text" id="Patient_Name" name="Patient_Name" placeholder="Patient Name" value="${Patient_Name}" tabindex="24" readonly="readonly" class="light-grey" >
          	</label>
          </span>
           <span class="fieldgroup">
          	<label><span>Treatment Requirement* :</span>
          	<input type="text" id="Treatment_Requirement" name="Treatment_Requirement" placeholder="Treatment requirement" value="${Treatment_Requirement}" tabindex="24"  class="light-grey">
          	</label>
          </span>
          <span class="fieldgroup">
          	<label><span>City* :</span>
          	<input type="text" id="City" name="City" placeholder="City" value="${City}" tabindex="25" onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))" class="light-grey">
          	</label>
          </span>
          <div class="fieldgroup">
         	  	  <label><span>Main Status*:</span>
         	  	  	 <select name="Status" id="Status" tabindex="5" required="required">
	              <option value="" selected>----Select------</option>
	               <option value="Convert">Convert</option>
	               <option value="Prospect" selected>Prospect</option>
	                <option value="Submitted">Submitted</option>
	               <option value="Non Convert">Non Convert</option>
                   <option value="Not Valid">Not Valid</option>
	            </select>
         	  	  </label>
         	  </div>
            
               <div class="fieldgroup" id="sub_status_div">
         	  	  <label><span>Sub Status*:</span>
         	  	   <select name="Sub_Status" id="Sub_Status" tabindex="5" required="required">
         	  	   <option value="Lead Received">Lead Received</option>
	            </select>
         	  	  </label>
         	  </div>
         	    <span  class="fieldgroup" id="reason_div" style="display:none">
		     <label><span>Reason* :</span>
			  <textarea id="reason" name="reason" style="margin-left: 125px; width: 153px; Height:90px;" placeholder="Enter Reason" tabindex="26" required="required" ></textarea>
		      </label>
		    </span>
         	   
         
		    
        </div>
        
      
      
      
        
        <div class="col-1-3">
        <span class="fieldgroup">
          	<label><span>Middle Name* :</span>
          	<input type="text" id="Middle_Name" name="Middle_Name" placeholder="middle Name" value="${Middle_Name}" tabindex="24" readonly="readonly" class="light-grey" >
          	</label>
          </span>
             <span class="fieldgroup">
		          <label><span>Country * :</span>
			      <input type="text" id="Country" name="Country" placeholder="Country" value="${Country}" tabindex="25" onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))" class="light-grey">
		          </label>
		    </span>  
		      <span class="fieldgroup">
		          <label><span>Insurance Name*:</span>
			      <input type="text" id="Insurance_Name" name="Insurance_Name" placeholder="Insurance_Name" value="${Insurance_Name}" tabindex="26" readonly="readonly" class="light-grey">
		          </label>
		    </span>
					

					<span class="fieldgroup">
		     <label><span>Hospital Name* :</span>
			  <input type="text" id="Hospital_Name" name="Hospital_Name" value="${Hospital_Name}" placeholder="Enter Text" tabindex="26" required="required" >
		      </label>
		    </span>
		    
		      <span class="fieldgroup">
		     <label><span>Interaction* :</span>
		      <select name="interaction" id="interaction" tabindex="5" required="required" onchange="toggleTextBoxes()">
	               <option value="" selected>----Select------</option>
	               <option value="0">Patient Interaction</option>
	               <option value="1">Insurance Interaction</option>
                   <option value="2">Hospital Interaction</option>
	            </select>
			 
		      </label>
		  </span>
         <span class="fieldgroup" style="display:none" id="patient_interaction">
		     <label><span>Patient Interaction* :</span>
			  <textarea id="Patient" name="Patient" placeholder="Enter Text"  style="margin-left: 125px; width: 153px; Height:99px;" tabindex="26" required="required"></textarea>
		      </label>
		    </span>
        <span class="fieldgroup" style="display:none" id="insurance_interaction">
          	<label><span>Insurance Interaction*:</span>
		     <textarea id="Insurance" name="Insurance"  placeholder="Enter Text" tabindex="5" style="margin-left: 125px; width: 153px; Height:99px;" required="required"></textarea>
			</label>
          </span>
          <span class="fieldgroup" style="display:none" id="hospital_interaction">
		     <label><span>Hospital Interaction* :</span>
			  <textarea id="Hospital" name="Hospital" placeholder="Enter Text" tabindex="26"  style="margin-left: 125px; width: 153px; Height:99px;" required="required"></textarea>
		      </label>
		    </span>	
		    
		    
          <span class="fieldgroup">
          	<input type="hidden" id="EDD" name="EDD" placeholder="EDD" value="${EDD}" tabindex="24" readonly="readonly" class="light-grey">
          </span>
			  
			<span class="fieldgroup">
          	 <input type="hidden" id="Record_Id" name="Record_Id"  placeholder="Email" value="${Record_Id}" tabindex="3" readonly="readonly" class="light-grey">  
		    </span> 
		    
          </div>





          <div class="col-1-3" >
		       <span class="fieldgroup" >
          	<label><span>Last Name* :</span>
          	<input type="text" id="Last_Name" name="Last_Name" placeholder="last Name" value="${Last_Name}" tabindex="24" readonly="readonly" class="light-grey" >
          	</label>
          </span>
          <span class="fieldgroup">
			    <label> 
				<span>State * :</span>
					<input type="text" id="State_Name" name="State_Name" placeholder="State Name" value="${State_Name}" onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))" tabindex="2" class="light-grey">
				</label>
			</span>
	       <div class="fieldgroup">
						<label for="approximateCost"><span> Approx. Cost Est.
								(AED) * :</span>
						 <input type="number"
							placeholder="Approximate Cost (AED)" name="Approximate_Cost"
							id="Approximate_Cost" value="${Approximate_Cost}" tabindex="20" required="required">
							</label>
					</div>
		    <span class="fieldgroup">
		    <span class="fieldgroup">
		     <label><span>Probability* :</span>
		      <select name="Probability" id="Probability" tabindex="5" required="required">
	               <option value="" selected>----Select------</option>
	              
	               <option value="1- Only Enquiry">1- Only Enquiry</option>
                   <option value="2- Very less possibility to be converted">2- Very less possibility to be converted</option>
                   <option value="2- Very less possibility to be converted">3- Less Likely to be converted</option>
                   <option value="4- Most Likely to be converted">4- Most Likely to be converted</option>
                
	            </select>
			 
		      </label>
		  </span>
         
				<label><span>Create Lead Date*:</span>
		     <input type="text" id="followupDatee" name="lead_datename"  placeholder="lead date" value="${lead_datename}" tabindex="5" readonly="readonly" class="light-grey">
			</label>
			  </span>
		     <span class="fieldgroup">
    <label><span>Admission Count*:</span>
        <select name="Admission_Count" id="Admission_Count" tabindex="5" required="required">
            <option value="1st" selected>1st</option>
            <option value="2nd">2nd</option>
            <option value="3rd">3rd</option>
            <option value="4th">4th</option>
            <option value="5th">5th</option>
            <option value="6th">6th</option>
            <option value="7th">7th</option>
            <option value="8th">8th</option>
            <option value="9th">9th</option>
            <option value="10th">10th</option>
            <option value="11th">11th</option>
            <option value="12th">12th</option>
            <option value="13th">13th</option>
            <option value="14th">14th</option>
            <option value="15th">15th</option>
        </select>
    </label>
</span>
<span class="fieldgroup" style="display:none">
          <label> 
                 <span>No Of Followups :</span> 
                 <input type="text" id="no_of_followups" name="no_of_followups"  placeholder="no_of_followups"  tabindex="3" readonly="readonly">  
		  </label>
		</span>
		      <div class="fieldgroup" id="Admission_Date_div" style="display:none">
				<label>
					<span>Followup Done On Date* :</span>
					<input type="text" name="Admission_Date" id="Admission_Date" tabindex="16" required="required">
				</label>
			</span>
			</div>
          <span class="fieldgroup" id="NextFollowupDate" style="display:none">
				<label>
					<span>Next Followup Date*:</span>
					<input type="text" name="Next_Followup_Date" id="Next_Followup_Date" tabindex="16" required="required">
				</label>
			</span>
			 <span class="fieldgroup" id="NextFollowupDate">
				<label>
					
					<input type="hidden" name="Quotation_Given_Date" value="${Quotation_Given_Date}"id="Quotation_Given_Date" tabindex="16">
				</label>
			</span>
			
			<span class="fieldgroup" id="NextDischargeDate" style="display:none">
				<label>
					<input type="hidden" name="Discharge_Date" value="${Discharge_Date}" id="Discharge_Date" tabindex="16">
				</label>
			</span>
		
		<span class="fieldgroup">
		          <label id="lcc"><span>CC * </span>
			      <input type="text" id="cc" name="cc" placeholder="CC" value="${cc}" tabindex="26" >
		          </label>
		    </span>
		     <span class="fieldgroup">
		          <label id="lto"><span>To * </span>
			      <input type="text" id="sendTo" name="sendTo" placeholder="sendTo" value="${sendTo}" tabindex="26" >
		          </label>
		    </span>  
		     <span class="fieldgroup">
		          <label id="lsubject"><span>Subject * </span>
			      <input type="text" id="subject" name="subject" placeholder="subject" value="${subject}" tabindex="26" >
		          </label>
		    </span>
		     <span class="fieldgroup">
		          <label id="lbody"><span>Body * </span>
		          <textarea style="margin-right:40px;height:100px" id="body"  name="body" placeholder="body" tabindex="13" ></textarea>
		          </label>
		    </span>  	
			<div class="multiselect">
						     <div class="selectBox" style="margin-left: 33%;width: 178%;" onclick="showCheckboxes()">
						    		<span style="margin-left: -6%;"></span>
								      <input type="hidden" id="covera" name="covera"  autocomplete="on">
						    </div>
						    <%-- <div id="checkboxes" class="ScrollStyle" style="margin-left: 84%;width: 76%;">
						    	 <c:forEach items="${allcity}" var="City" varStatus="stCount" begin="0"  > 
								    <input type="checkbox" id="id_${stCount.count}" name="cityValue[${stCount.count}]" value="${City}" onclick="setEditable('${stCount.count}',this);" />${City}
									<option value="${City}" ></option>
								</c:forEach> 
						    </div>   --%> 
						      <div id="divCheckboxId" class="ScrollStyle" style="margin-left: 65%;width: 75%;">
						    </div>  
						    <input type="hidden" id="coverage_location" name="coverage_location"/> 
  			</div> <label for="cloc" id="cloc" style="color: red; margin-left: 44%;"> </label>
			
			
          <span class="fieldgroup">
        <span>&nbsp;</span>
         <span>&nbsp;</span><input  type="button" style="width:20%; height:32px; margin-left: 142px; margin-top:-15px;" value="Submit" id="btnsubmit" class="btn btn-primary" tabindex="24">
         </span>
         <span class="fieldgroup">
          <span id="waitText" style="display:none; color: black; margin-left: 112px;">Please wait...</span>
          </span>
          <input type="hidden" name="id" id="id" value="${param.Id}">
			<input type="hidden" name="areaname" id="areaname" value="${area}">
			 <input type="hidden" id="ledatypecorpo" name="ledatypecorpo" value="${ledatypecorpo}">
			<span style="clear:both"></span>
        </div>
        </form>
        </div>
        </div>
            
        
     <script>
    
    
     $(document).ready(function () {
    	 $("#updateForm").validate({
             rules: {
            	 Hospital_Name: {
                     required: true
                 },
                 Status: {
                     required: true
                 },
                 Sub_Status: {
                     required: true
                 },
                 Patient: {
                     required:true
                 },
                 Insurance: {
                     required: true
                 },
                 Hospital: {
                     required: true
                 },
                 Probability: {
                	 required: true
                 },
             },
             messages: {
            	 Hospital_Name: {
                     required: 'Please Enter Hospital Name.'
                 },
                 Status: {
                     required: "Please select Status",
                 },
                 Sub_Status: {
                     required: "Please select Sub Status",
                 },
                 Patient: {
                     required: "Please Enter Patient interaction"
                 },
                 Insurance: {
                     required: "Please Enter Insurance interaction",
                 },
                 Hospital: {
                     required: "Please Enter Hospital interaction",
                 },
                 Probability: {
                	 required: "Please select Probability",
                 }
               
             },
          /*   submitHandler: function(form) {
             	   form.submit();
             }  */
         });
    	    $("#btnsubmit").click(function (e) {
    	        e.preventDefault(); // Prevent the default form submission behavior
    	        var form = $('#updateForm');

    	  	  if(form.valid())
    	  	  {
    	  		 const formData = $("#updateForm").serialize();

 	            $.ajax({
 	                type: "POST",
 	                url: "updateEmplFeedbackHtc", // Replace with your server-side script URL
 	                data: formData,
 	                success: function (response) {
 	                	alert("Form submitted successfully!");
 	                	 $("#updateForm").trigger("reset");
 	                	 window.close();
 	 	 	        	 window.opener.location.reload();
 	                    $("#result").html("Form submitted successfully!");
 	                },
 	                error: function () {
 	                	alert("error");
 	           	         $("#result").html("Form submission failed. Please try again later.");
 	                }
 	            });
    	  	  }
    	  	  else{
    	  		 $('#updateForm').validate(); 
   			 // alert("Form not submitted");
    	  	  }
    	        // Check if the required fields are filled
    	            // Serialize the form data
    	           
    	       
    	    });
    	});
     function toggleTextBoxes() {
         var interaction = document.getElementById("interaction").value;

         // Clear all textareas
         document.getElementById("Patient").value = "";
         document.getElementById("Insurance").value = "";
         document.getElementById("Hospital").value = "";
         // Hide all textareas
         document.getElementById("patient_interaction").style.display = "none";
         document.getElementById("insurance_interaction").style.display = "none";
         document.getElementById("hospital_interaction").style.display = "none";

         // Show the selected textarea
         if (interaction === "0") {
             document.getElementById("patient_interaction").style.display = "block";
         } else if (interaction === "1") {
             document.getElementById("insurance_interaction").style.display = "block";
         } else if (interaction === "2") {
             document.getElementById("hospital_interaction").style.display = "block";
         }
     }
     </script>
     <script>
        $(function() {
        	  $("#Admission_Date").datepicker({
                  dateFormat: 'yy-mm-dd'
              });
            // Initialize the datepicker
            $("#Admission_Date").datepicker();

            // Set the default date to today
           // $("#Admission_Date").datepicker("setDate", new Date());
        });
    </script>
   <script>
    $(function() {
        $("#Next_Followup_Date").datepicker({
            dateFormat: 'yy-mm-dd',
            minDate: 0 // Set the minimum date to today
        });
    });
    $(document).ready(function() {
        $("#Admission_Count").change(function() {
            var currentAdmissionCount = $(this).val();
            console.log("Current Admission Count:", currentAdmissionCount);
            
       
        });
    });
  $(document).ready(function() {
        function getFollowupCount() {
            var record_Id = '${Record_Id}';      
            var admissionCount = $("#Admission_Count").val();

            // Make an AJAX call to the API
            $.ajax({
                url: "/LMS/HomeCountryTreatment/getHctFollowupCount",
                type: "GET",
                data: {
                    Record_id: record_Id,
                    Admission_Count: admissionCount
                },
                success: function(response) {
                	
                	var follow = JSON.parse(response);
             
                    
                         $("#no_of_followups").val(follow.followupCount);
                    
                },
              
                error: function(xhr, status, error) {
                    console.error("Error:", xhr.status, error);
                }
            });
        }

      
        $("#Admission_Count").change(function() {
            // Call the function to fetch follow-up count when the admission count changes
            getFollowupCount();
        });

        // Initial call to fetch follow-up count based on default admission count
        getFollowupCount();
    }); 
  
   
</script>
      </div>
  </div>
</body>
</html>
