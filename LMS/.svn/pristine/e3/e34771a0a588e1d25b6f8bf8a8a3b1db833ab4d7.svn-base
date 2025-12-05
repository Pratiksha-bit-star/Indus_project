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
	#UaeupdateForm .fieldgroup label { color: red; text-align: center;}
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
<script src="<%= context%>/js/custom.js"></script>
<script src="<%= context%>/js/UaeCorporate/UaeCorporate.js"></script>
<script src="<%= context%>/js/functions.js"></script> 
<script type="text/javascript" src="<%= context%>/js/jquery-validate.js"></script>
<script>
var getval='${reason}';
var bb = '${clocation}';
jQuery(document).ready(function(){
	 $("#uaeupdateButton").prop("disabled", false);
	$('#closePopup').click( function () {
		$("#uaeupdateButton").prop("disabled", false);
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
	$('#UaeupdateForm').find(':checkbox[name^="cityValue"]').each(function () {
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
	  $("#UaeupdateForm :input").prop("disabled", true);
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
   	                    { "title": "Record_id","render": function ( data, type, row ) 
		     	          {
   	                    	globalNo = globalNo + 1;
   	                           return data + '<input type=radio name=myRadioButon id=rid-'+globalNo+' value=<a href="javascript:changeEventCall('+globalNo+');" onclick=changeEventCall('+globalNo+')>';
						   } },
   	                    { "title": "Enquiry Status", "class": "center","defaultContent":"N/A" },
						{ "title": "Feedback", "class": "center", "width": '30%',"defaultContent":"N/A" },
						{ "title": "Next Followup Type", "class": "center", "defaultContent":"N/A" },
						{ "title": "Attachment", "class": "center","render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
		     	          {
							if(data != null) {
					             return '<a href="uaeCorpodownload.htm?filename='+data+'">'+data+'</a>';
							 } else {
								 return "N/A";
							 }
						   }
						},
   	                    { "title": "FollowUp Date" ,"defaultContent":"N/A"},
   	                    { "title": "Updated Date", "class": "center","defaultContent":"N/A" },  
   	                    { "title": "Updated By", "class": "center","defaultContent":"N/A" },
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
	$("#UaeupdateForm").validate({
		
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
             sendTo: {
             	isEndWithSpace:true,
                 email: true,
                 
              },
              cc: {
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
       	sendTo: {
       		email: "Please Enter valid Email Id",
       	},
       	cc: {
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
function changeEventCall(recordId)
{
	recordId = recordId - 2;
	document.getElementById('viewStatusPopup').style.display = "block";
	for(var k=0;k<myfeedbackVariable.length;k++)
		{
		   if(k==recordId)
			{
			if(myfeedbackVariable[k][0] !=null ){
				document.getElementById('recordIdNew').value=myfeedbackVariable[k][0];
			} else {
				document.getElementById('recordIdNew').value="N/A";
			}
			if(myfeedbackVariable[k][1] !=null ){
				document.getElementById('enquiryStatusNew').value=myfeedbackVariable[k][1];
			} else {
				document.getElementById('enquiryStatusNew').value="N/A";
			}
			if(myfeedbackVariable[k][2] !=null ){
				document.getElementById('feedbackNew').value=myfeedbackVariable[k][2];
			} else {
				document.getElementById('feedbackNew').value="N/A";
			}
			if(myfeedbackVariable[k][3] !=null ){
				document.getElementById('nextFollowupTypeNew').value=myfeedbackVariable[k][3];
			} else {
				document.getElementById('nextFollowupTypeNew').value="N/A";
			}
			if(myfeedbackVariable[k][4] !=null ){
				document.getElementById('attachmentNew').value=myfeedbackVariable[k][4];
			} else {
				document.getElementById('attachmentNew').value="N/A";
			}
			if(myfeedbackVariable[k][5] !=null ){
				document.getElementById('followupDateNew').value=myfeedbackVariable[k][5];
			} else {
				document.getElementById('followupDateNew').value="N/A";
			}
			if(myfeedbackVariable[k][6] !=null ){
				document.getElementById('updateDateNew').value=myfeedbackVariable[k][6];
			} else {
				document.getElementById('updateDateNew').value="N/A";
			}
			if(myfeedbackVariable[k][7] !=null ){
				document.getElementById('updateByNew').value=myfeedbackVariable[k][7];
			} else {
				document.getElementById('updateByNew').value="N/A";
			}
			}
		}
}
function EqustatusCheck()
{
	var selectionObject = document.getElementById("enquiryStatus");
	var select = document.getElementById("statusreason");
	
	if(selectionObject != null)
	{
	   var selection = selectionObject.value;
	   var obj = {};
	   var selValue = selection.split(",");
	   var j = 0;
	   var result = "";
	   for (j = 0;j<selValue.length-1;j++)
	   {
		   result = selValue[j+1];
	   }
	   if(result=='R'){

		     document.getElementById('statusReasonId').style.display = 'block';
		     document.getElementById('renewalId').style.display = 'none';
		     document.getElementById('contractId').style.display = 'none';
		     document.getElementById('mo_corporate_id').style.display = 'none';
		     document.getElementById('NextFollowupType').style.display = 'block';
	    	 document.getElementById('NextFollowupDate').style.display = 'block';
	    	 document.getElementById('NextFollowupTime').style.display = 'block';
		   
	   } else if(result=='D'){
	    
		     document.getElementById('statusReasonId').style.display = 'none';
		     document.getElementById('renewalId').style.display = 'block';
		     document.getElementById('contractId').style.display = 'block';
		     document.getElementById('mo_corporate_id').style.display = 'block';
		     document.getElementById('NextFollowupType').style.display = 'block';
	    	 document.getElementById('NextFollowupDate').style.display = 'block';
	    	 document.getElementById('NextFollowupTime').style.display = 'block';
		   
	   } else if(result=='NR'){
	    	 
	         document.getElementById('statusReasonId').style.display = 'none';
		     document.getElementById('renewalId').style.display = 'none';
		     document.getElementById('contractId').style.display = 'none';
		     document.getElementById('mo_corporate_id').style.display = 'none';
		     document.getElementById('NextFollowupType').style.display = 'block';
	    	 document.getElementById('NextFollowupDate').style.display = 'block';
	    	 document.getElementById('NextFollowupTime').style.display = 'block';
		   
	   }
	   if(getval)
	   {  
		   obj = JSON.parse(getval);
	   } 
	   var valid='';
	   var optionsHTML = []; 	      
	    
	   for (var option in select)
	   {
 	      select.remove(option);
 	   }
	   optionsHTML.push("<option value=\"\">--Select--</option>");	
       select.innerHTML = optionsHTML.join('\n');
    	
	   for (var i = 0; i < obj.length; i++) 
	   {    	  
	      if(result=='R')
	      {	    
		         valid ="O";    
		         if(obj[i].validity==valid)
		         {	 
		        	 select.options[select.options.length] = new Option(obj[i].reason, obj[i].reason);
		         } 	    
		   }
	   }    
	}
}
function ReasonCheckForStop()
{
	 var  reason_of_lost = document.getElementById('statusreason').value;
     var  enquiryStatusValue = document.getElementById('enquiryStatus').value;
     if(enquiryStatusValue == "closed- lost,R" && (reason_of_lost=="Three time contacted but not interested" || reason_of_lost=="Duplicate Lead")){
    	 document.getElementById('NextFollowupType').style.display = 'none';
    	 document.getElementById('NextFollowupDate').style.display = 'none';
    	 document.getElementById('NextFollowupTime').style.display = 'none';
     }else{
    	 document.getElementById('NextFollowupType').style.display = 'block';
    	 document.getElementById('NextFollowupDate').style.display = 'block';
    	 document.getElementById('NextFollowupTime').style.display = 'block'; 
     }
}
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
	  str =$("#UaeupdateForm").serialize();
	  str = str + "&attachment=" + PdfFiles;
	  var url= location.href;   
	  $.ajax(
	 	 	    {
	 	 	       type:'POST',
	 	 	       url: link,
	 	 	       data: str ,
	 	 		   success: function(response) {
	 	 			 $('#uaeupdateButton').hide();
 	 	        	 $('#waitText').show();	    
 	 	        	 window.close();
 	 	        	 $("#uaeupdateButton").prop("disabled", false);
 	 	        	 window.opener.location.reload();	 	
	 	 		   if(response == error) 
	 	 		   { 
	 	 			$("#actionInfo").html(response);
	 	 			$("#uaeupdateButton").prop("disabled", false);
	 	 		   }
	 	 		   }
	 	 	    });  	
    } 
  
function reasonCheck()
{
	var select = $("#validinreason").val();
	var res = select.substring(0, 5);
	if(res=='Close')
	{
		$("#corporateId").show();
	}
	else
	{
		$("#corporateId").hide();
	}
}

function hideclosePopup(){
	$('#closePopup').trigger("reset");
	document.getElementById('viewStatusPopup').style.display = "none";
}

function UpdateFormValidations(){
	var covLocation = document.getElementById("coverage_location").value;
	if(covLocation=="")
		{
		$("#cloc").show();
		}
	else{
		$("#cloc").hide();
		var form = $('#UaeupdateForm');
		if(!form.valid())
		{
			form.submit();
		}
		else {    
			
				var str2 = new FormData(document.getElementById('UaeupdateForm'));
				$.ajax({
					type : 'POST',
				url : 'UaeCorpostoreAttachment.htm',
					data : str2,
					processData : false,
					contentType :false,
					success : function(response) {
					  $("#uaeupdateButton").prop("disabled", true);
						UpdateData('UaeCorpoLeadUpdateFeedback');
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
<style>
.multiselect {
  width: 200px;
}
.selectBox {
  position: relative;
}
.selectBox select {
  width: 100%;
  font-weight: bold;
}
.overSelect {
  position: absolute;
  left: 0;
  right: 0;
  top: 0;
  bottom: 0;
}
.ScrollStyle
{
    max-height: 150px;
    overflow-y: scroll;
}
#checkboxes {
  display: none;
  border: 1px #dadada solid;
}
#checkboxes label {
  display: block;
}
#checkboxes label:hover {
  background-color: #1e90ff;
}
</style>
</head>
<body>
   <div class="col-1-1" style="margin-top:10px">
      <div class="contentpanel" style="margin-top:-30px !important;">
         <div class="panel panel-primary-head">
            <table id="basicTable" class="table table-striped table-bordered responsive">
               <sec:authorize access="hasCustomPermission('/corporate/CorporateExcelSheetExport')">						
                  <input type="button"  class="btn btn-primary" id="exportPopupData" value="Export Data" Style="margin-top:30px;margin-left:560px;" onclick="exportMyOwnList();">
               </sec:authorize>
            </table>
         </div>
      </div>
   </div>
   <!--UpdateForm  -->
   <div class="col-1-1" id="updateformdiv" >
      <div class="form">
         <form class="basic-grey" id="UaeupdateForm" enctype="multipart/form-data">
            <div class="col-1-3" >
               <span class="fieldgroup">
               <label><span>Company Name* :</span>
               <input type="text" id="companyname" name="companyname" placeholder="Company name" value="${companyname}" tabindex="24" maxlength="30" readonly="readonly">
               </label>
               </span>
               <span class="fieldgroup">
                  <label>
                     <span>City* :</span>
                     <select name="citylist" id="citylist" tabindex="1">
                        <c:choose>
                           <c:when test="${fn:toLowerCase(fcity) == 'other' || fn:toLowerCase(fcity)== 'na' || fn:toLowerCase(fcity)== 'n/a' || fcity== ''}">
                              <c:forEach items="${allcity}" var="City">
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
               <span class="fieldgroup">
               <label><span>No of Employees * :</span>
               <input type="text" id="empno" name="empno" placeholder="employee no" value="${empno}" maxlength="6" tabindex="25">
               </label>
               </span>   
               <!--  <label for="cloc" id="cloc" style="color: red; margin-left: 265%;"> Please Select Coverage Location</label> -->
               <span class="fieldgroup">
               <label> 
               <span>Contact Person* :</span>
               <input type="text" id="clname" name="clname" placeholder="Contact Person" value="${fname}" maxlength="30" tabindex="2">
               </label>
               </span>
               <span class="fieldgroup">
               <label><span>Designation* :</span>
               <input type="text" id="designation" name="designation" placeholder="Designation" value="${designation}"  maxlength="20" tabindex="25" >
               </label>
               </span>
               <span class="fieldgroup">
               <label><span>Contact no * :</span>
               <input type="text" id="contno" name="contno" placeholder="contact no" value="${contno}" tabindex="26"  maxlength="15" readonly="readonly">
               </label>
               </span> 
               <span class="fieldgroup">
               <label><span>Alternate Number :</span>
               <input type="text" id="alternateno" name="alternateno"  placeholder="Alternate Number" value="${falternateno}" maxlength="10" tabindex="5">
               </label>
               </span>
               <span class="fieldgroup">
               <label><span>Email :</span>
               <input type="text" id="email" name="email"  placeholder="Email" value="${femail}" maxlength="30" tabindex="3">  
               </label>
               </span>
            </div>
            <div class="col-1-3">
               <span class="fieldgroup">
                  <label>
                     <span>Product* :</span>
                     <select name="product" id="product" onchange="productCheck()">
                        <c:choose>
                           <c:when test="${productdata == null}">
                              <option selected value = "No Product">No Product</option>
                           </c:when>
                           <c:otherwise>
                              <option value="${productdata}" selected>${productdata}</option>
                           </c:otherwise>
                        </c:choose>
                        <c:forEach items="${product}" var="dependIndependent">
                           <option value="${dependIndependent}">${dependIndependent}</option>
                        </c:forEach>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup" style="display:none" id="subproduct" >
                  <label>
                     <span>Sub Product: </span>
                     <select name = "subproduct">
                        <option value="" selected>---Select---</option>
                        <c:forEach items="${subproduct}" var="dependvalue">
                           <option value="${dependvalue}">${dependvalue}</option>
                        </c:forEach>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup">
                  <label>
                     <span>Sub Status :</span> 
                     <select id="listsustatus" name="listsustatus" tabindex="1" >
                        <option value="Assign To UaeCorporate" selected>Assign To UaeCorporate</option>
                        <option value="Assign To Insurance">Assign To Insurance</option>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup">
                  <label>
                     <span>Status Of Enquiry *</span>
                     <select name="enquiryStatus" id="enquiryStatus" onchange="EqustatusCheck()" tabindex="13">
                        <c:forEach items="${statusList}" var="enquiryStatus">
                           <option value="${enquiryStatus}">${enquiryStatus}</option>
                        </c:forEach>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup">
                  <label>
                     <span>Followup Type* :</span> 
                     <select id="followup_type" name="followup_type" tabindex="1" >
                        <option value="" selected>----Select------</option>
                        <c:forEach items="${getfollowupTypes}" var="followup">
                           <option value="${followup.followup_code}">${followup.followup_desc}</option>
                        </c:forEach>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup">
               <label><span>Feedback* :</span>
               <textarea style="margin-right:40px;height:100px" id="clrname" maxlength="190" name="clrname" placeholder="Feedback" tabindex="13" ></textarea>
               </label>
               </span>
               <span class="fieldgroup">
               <label><span>Attachment :</span>
               <input  style = "width: 53%;" id="attachment" type="file" class="form-control" onclick="downloadAttach()" name="attachment" multiple />
               </label>
               </span>
               <span class="fieldgroup"  style="display:none">
                  <label>
                     <span>Status* :</span>
                     <select name="status" id="status" tabindex="7">
                        <c:choose>
                           <c:when test="${status == 'contactable'}">
                              <option value="Contactable">Contactable</option>
                           </c:when>
                           <c:otherwise>
                              <option value="Contactable">Contactable</option>
                              <option value="Non - Contactable">Non - Contactable</option>
                           </c:otherwise>
                        </c:choose>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup"  style="display:none">
                  <label>
                     <span>Validity :</span>
                     <select name="validinvalid" id="validinvalid" onchange="validCheck()" tabindex="12">
                        <c:choose>
                           <c:when test="${Validity == 'valid'}">
                              <option value="valid">Valid</option>
                           </c:when>
                           <c:otherwise>
                              <option value="blank">Blank</option>
                              <option value="valid">Valid</option>
                              <option value="invalid">Invalid</option>
                           </c:otherwise>
                        </c:choose>
                     </select>
                  </label>
               </span>
            </div>
            <div class="col-1-3" >
               <span class="fieldgroup" id="NextFollowupType">
                  <label>
                     <span>Next Followup Type* :</span> 
                     <select id="next_followup_type" name="next_followup_type" tabindex="1" onchange="navigationMail()">
                        <option value="" selected>----Select------</option>
                        <c:forEach items="${getfollowupTypes}" var="followup">
                           <option value="${followup.followup_code}">${followup.followup_desc}</option>
                        </c:forEach>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup" id="no_of_followups">
               <label> 
               <span>No Of Followups :</span> 
               <input type="text" id="no_of_followups" name="no_of_followups"  placeholder="no_of_followups" value="${no_of_followups}" tabindex="3" readonly="readonly">  
               </label>
               </span>
               <span class="fieldgroup">
               <label id="lcc"><span>CC * :</span>
               <input type="text" id="cc" name="cc" maxlength="30" placeholder="CC" value="${cc}" tabindex="26" >
               </label>
               </span>
               <span class="fieldgroup">
               <label id="lto"><span>To * :</span>
               <input type="text" id="sendTo" name="sendTo"  maxlength="30" placeholder="sendTo" value="${sendTo}" tabindex="26" >
               </label>
               </span>  
               <span class="fieldgroup">
               <label id="lsubject"><span>Subject * :</span>
               <input type="text" id="subject" name="subject" maxlength="20" placeholder="subject" value="${subject}" tabindex="26" >
               </label>
               </span>
               <span class="fieldgroup">
               <label id="lbody"><span>Body * :</span>
               <textarea style="margin-right:40px;height:100px" id="body"  name="body" placeholder="body" tabindex="13" ></textarea>
               </label>
               </span>  
               <span class="fieldgroup" id="NextFollowupDate">
               <label>
               <span>Next Followup Date* :</span>
               <input type="text" name="fdatename" id="followupDate" readonly="readonly" tabindex="16">
               </label>
               </span>
               <span class="fieldgroup" id="NextFollowupTime">
               <label>
               <span> Next Followup Time* :</span>
               <input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" tabindex="17">
               </label>
               </span>	
               <div id="corporateId" style="display:none;">
                  <span class="fieldgroup">
                  <label>
                  <span>MO Corporate Id :</span>
                  <input type="text" id="mo_corporate_id" name="mo_corporate_id" placeholder="Corporate Id" maxlength="8" tabindex="13">
                  </label>
                  </span>
               </div>
            </div>
            <div class="col-1-3" >
               <span class="fieldgroup" id="statusReasonId" style="display:none;">
                  <label>
                     <span> Reason For Status of Enquiry *</span>
                     <select name="statusreason" id="statusreason" tabindex="13" onchange="ReasonCheckForStop()">
                        <option value="" selected>----Select------</option>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup" id="renewalId" style="display:none;">          
               <label><span>Renewal Date* :</span>
               <input type="text" placeholder="dd-mm-yyyy" name="renewaldate" id="renewalDate" readonly="readonly" tabindex="16">
               </label>    
               </span>
               <span class="fieldgroup" style="display:none;">
                  <label>
                     <span>Valid/Invalid Reason *</span>
                     <select name="validinreason" id="validinreason" tabindex="13" onchange="reasonCheck()">
                        <option value="" selected>----Select------</option>
                        <%-- <c:forEach items="${reason}" var="reasonvalues">
                           <option value="${reasonvalues}">
                               ${reasonvalues}
                           </option>
                           </c:forEach> --%>
                     </select>
                  </label>
                  <label>
                     <span  style="display:none">Open/Closed* :</span>
                     <select name="openclose" id="openclose" tabindex="15">
                        <option value="open">Open</option>
                        <option value="close">Close</option>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup" style="display:none;">
                  <label>
                     <span>Updated By :</span>
                     <select name="callerlist" id="callerlist" tabindex="18">
                        <option value="${loginuser1}">${loginuser1}</option>
                     </select>
                  </label>
               </span>
               <span class="fieldgroup" id="contractId" style="display:none;">          
               <label><span>Contract Value* :</span>
               <input type="text" placeholder="Contract Value" name="contract_value" id="contract_value"  tabindex="17">
               </label>    
               </span>
               <div class="multiselect">
                  <div class="selectBox" style="margin-left: 33%;width: 178%;" onclick="showCheckboxes()">
                     <span style="margin-left: -6%;">Coverage Locations* :</span>
                     <input type="text" id="covera" name="covera" placeholder="Coverage_Location" autocomplete="on">
                  </div>
                  <div id="checkboxes" class="ScrollStyle" style="margin-left: 84%;width: 76%;">
                     <c:forEach items="${allcity}" var="City" varStatus="stCount" begin="0"  >
                        <input type="checkbox" id="id_${stCount.count}" name="cityValue[${stCount.count}]" value="${City}" onclick="setEditable('${stCount.count}',this);" />${City}
                        <option value="${City}" ></option>
                     </c:forEach>
                  </div>
                  <div id="divCheckboxId" class="ScrollStyle" style="margin-left: 65%;width: 75%;">
                  </div>
                  <input type="hidden" id="coverage_location" name="coverage_location"/> 
               </div>
               <label for="cloc" id="cloc" style="color: red; margin-left: 44%;"> Please Select Coverage Location</label>
               <span class="fieldgroup">
               <span>&nbsp;</span>
               <input onclick="UpdateFormValidations()" id="uaeupdateButton" type="button" style="width:20%; height:35px; margin-left: 40px; margin-top: 10px;" value="Submit" class="btn btn-primary" tabindex="19">
               </span>
               <span class="fieldgroup">
               <span id="waitText" style="display:none; color: black; margin-left: 112px;">Please wait...</span>
               </span>
               <input type="hidden" name="id" id="id" value="${param.Id}">
               <input type="hidden" name="areaname" id="areaname" value="${area}">
               <span style="clear:both"></span>
            </div>
         </form>
      </div>
   </div>
</body>
<%@ include file="../corporate/CorporateViewStatusPopup.jsp" %>
</html>