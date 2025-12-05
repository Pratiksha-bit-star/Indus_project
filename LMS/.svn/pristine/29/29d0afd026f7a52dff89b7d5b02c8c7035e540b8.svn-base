<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@page import="java.util.Calendar"%>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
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

multiselect {
  width: 200px;
}
.selectBox {
  position: relative;
}
.selectBox select {
  width: 100%;

}
.overSelect {
  position: absolute;
  left: 0;
  right: 0;
  top: 0;
  bottom: 0;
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
<script src="<%= context%>/js/phc/phcregister.js"></script>

<script>
var getval='${getResonjason}';

jQuery(document).ready(function(){ 
	$("#datepicker").datepicker({
	      dateFormat: 'dd-mm-yy',
	      minDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#followupTime').val('');
	    	  $('#datepicker').val(datetext);
	      }
	 }).datepicker('setDate', new Date());
	$("#followupTime").focus(function(){
		   var todayDate = new Date();
		   var followUpDay = $('#datepicker').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(followUpDay[0] == todayDate.getDate() && followUpDay[1] == month && followUpDay[2] == todayDate.getFullYear()){
			   $('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			   $('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		   }
		
		
		// $('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		});
	 $("#Attendeddatepicker").datepicker({
		    dateFormat: 'dd-mm-yy',
		    maxDate: 0,
		    onSelect: function(datetext)
		    {
		       $('#AttenedTime').val('');
		       $('#Attendeddatepicker').val(datetext);
		    }
		 }).datepicker('setDate', new Date());
	  $("#AttenedTime").focus(function(){
		  var todayDate = new Date();
		   var attendedDate = $('#Attendeddatepicker').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(attendedDate[0] == todayDate.getDate() && attendedDate[1] == month && attendedDate[2] == todayDate.getFullYear()){
			   $('#AttenedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			    $('#AttenedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		   }
		}); 
	//$('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date());
	var getfeedback = ${getmodeldata}; 
	var url=location.href; 
    if(url.substring(url.lastIndexOf("=") + 1)== 'activated')
   	{
    	$('#lead_status option[value="pending"]').remove();
        document.getElementById("addinfoforpending").style.display="none";
   		document.getElementById("addinfoforpendings").style.display="none";
   		document.getElementById("addinfostatus").style.display="block";
   		document.getElementById("addinfo").style.display="block";
   		
   	} else 
   	{
   		document.getElementById("addinfoforpending").style.display="block";
   		document.getElementById("addinfoforpendings").style.display="block";
   		//document.getElementById("addinfostatus").style.display="none";
   	} 
    function RefreshParent() {
        if (window.opener != null && !window.opener.closed) {
            window.opener.location.reload();
        }
    }
   //window.onbeforeunload = RefreshParent;
    jQuery('#basicTable').DataTable(
    	    {        	   
    	       responsive: true,    	       
    	       "scrollY": "150px",
    	       "scrollX": true,
    	       scrollCollapse: true,
    	       "data": getfeedback,
    	       "columns": [
    	                    { "title": "Record_id" ,"data" : "feedback_id"},   	                     	                 
    	                    { "title": "Comment", "class": "center", "width": '30%' ,"data" : "closerremark"},
    	                    { "title": "Status", "class": "center" ,"data" : "lead_status"},    
    	                    { "title": "Next followup type", "class": "center" ,"data" : "next_followup_type"}, 
    	                    { "title": "Attachments", "class": "center","data" : "attachment","render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
    			     	          {
    	                    	if(data != null) {
    								 '<sec:authorize access="hasCustomPermission(\'/phc/PhcDownload\')">'
    						             return '<a href="download.htm?filename='+data+'">'+data+'</a>';
    								 '</sec:authorize>';
    								 '<sec:authorize ifNotGranted="/phc/PhcDownload">'
    									 return  data;
    								 '</sec:authorize>';
    								 } else {
    									 return "N/A";
    								 }
    							   }
    							},
    	                    { "title": "CurrentDate", "class": "center" ,"data" : "currentdate"}, 
    	                    { "title": "Next Followup Date", "class": "center" ,"data" : "followdate"},
    	                    { "title": "Updated By", "class": "center" ,"data" : "created_by"},    	                      
    	                ],
    	                
    	       order: [[0, 'desc']],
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
    $('#updateButton').click( function () 
    	    {	 
    	       var idProofVal = document.getElementById('proofVal').value;
    	       var status = document.getElementById('lead_status').value;
    	       if(idProofVal == "" && status == "activated"){
    	       	 $("#pvalid").show(); 
    	       } else {
    	       	 $("#pvalid").hide(); 
    	       var form = $('#updateForm');
    		   if(!form.valid()){
    				form.submit();
    			}else { 
    				var str2 = new FormData(document.getElementById('updateForm'));
    				
    				$.ajax({
    					type : 'POST',
    					url : 'storeAttachment.htm',
    					data : str2,
    					processData : false,
    					contentType :false,
    					success : function(response) {
    						 var error='Enter only Captured order id!';	 	       	 	
    	       	 	 		   if(response == error) 
    	       	 	 		   {      	 	 		   
    	       	 	 			$("#actionInfo").html(response);
    	       	 	 		   }else
    	           	 	 	   {   	 	 
    	           	 	 	      if(document.getElementById("lead_status").value == 'activated') 
    	           	 	 	        {
    	           	 	 		    alert("Your PHC ID send Successfully on Registered Email Id.");
    	           	 	 	        }
    		       	 	 		    	
    						UpdateData('updatephcfeedback.htm');
    						window.close();
    	           	 	 }
    					},
    				 }); 	
    		    }
    	        }
    	   });
	$("#updateForm").validate({
		 
        rules: {							
			fdatetime:"required",			
			closerremark:"required",
			callerlist : "required",			   	   
		    fdate:"required",
		    followup_type:"required",
		    activity_source:"required",
		    packages:"required",
		    next_followup_type:"required",
		    attendedTime:"required",
		    nameofbusiness:{
		    	required: true,
		        minlength:2,
		        maxlength:25,
		        stringWithspace : true,
		        isEndWithSpace : true,
		        ckeckSpace : true
		    },
		    followupTime:{
		    	isCorrectTime : true
		    },
		    first_name: 
	  		   {
				required :true	  				
	  		   },		  		   
	  		   last_name: 
	  		   {
             	required :true
	            },
	  		 email: 
                {
	  			required :true,
                 email: true
                },
                mobile:
                {
                 required: true,
                 digits:true	
                }
		    
        },
        messages: {        	     	
        	fdatetime: "Please Select Followup Time",       
        	closerremark: "Please Enter Comment",             	  	     	
        	fdate: "Please Select Followup Date",
        	citylist: "Please Select a valid city",
        	followup_type: "Please Select a Followup Type",
        	activity_source:"Please Select a Activity Source",
  		    packages: "Please Select Package",
		    location: "Please Enter Location",
		    email: {
		    	required: "Please Enter Email Id",
		    	email:"Please Enter a valid Email Id",
		    },
		    next_followup_type: "Please Select  Next Followup Type",
		    attendedTime: "Please Select Time",
		    mobile :{
		    	required:"Please Enter Mobile No.",
		    	digits: "Please Enter Only Digits"
		    },
		    first_name: "Please Enter First Name",
		    last_name: "Please Enter Last Name",
		    nameofbusiness:{
		    	required: "Please Enter Name of Business",
		    },
		  
		},
       
        submitHandler: function(form) {
        	/* if(!isIDProofSelected())
           	{
              alert("Please select ID Proof");  
              return false;
           	} */
           
        	var url= location.href;    
            } 	 	    
	});		 
		var t = document.getElementById('basicTable');		
		var cellvalue = $(t.rows[1].cells[3]).text();  			
		var firstSelect = document.getElementById("activityid");
		
		if(cellvalue == 'activated'){
			
			$('#lead_status option[value="pending"]').remove();
			$('#lead_statusid').hide();
		}	
		
		var packages = document.getElementById("packages").value;
		if(packages == ""){
			$('#packages option[value=""]').remove();
		}
		
		var str_array = document.getElementById("idprooff").value;
		str_array = str_array.split(",");
		 for(var i = 0; i < str_array.length; i++) {
				str_array[i] = str_array[i].replace(/^\s*/, "").replace(/\s*$/, "");
		$('#updateForm').find(':checkbox[name^="idproof"]').each(function () {
	       $(this).prop("checked", ($.inArray($(this).val(), str_array) != -1));
	       $("#pvalid").hide();
	     });
		document.getElementById("proofVal").value = str_array;
		}
});
$.validator.addMethod("isNameSame", function(value, element) {
	if($('#last_name').val().toLowerCase() == $('#first_name').val().toLowerCase()){
		return false;
	}
	return true;
}, "First name and last name should not be same");

/* function isIDProofSelected()
{
	if($( "input[name='idproof']" ).is(":visible"))
    {
       return $( "input[name='idproof']" ).is(":checked");
    }
	else
    {
	   return true;
	}
} */

function setData(text){
	
	var source = text.value;
	optionsHTML = [];
	var firstSelect = document.getElementById("activityid");
	
	$.ajax({
		
		type:"GET",
		url:"activitytype.htm?activitytype="+source,
		success:function(response){	
			
			response = JSON.parse(response);
			
			for(var i in response){		
								
				optionsHTML.push("<option value=\"" + response[i] + "\">" + response[i] + "</option>");				
			}
			
			firstSelect.innerHTML = optionsHTML.join('\n');			
		}
	});	
}

function setFollowup(text){	
	
	var source = text.value;
	
	if(source && source.toLowerCase() == 'activity'){		
		
		document.getElementById("followupnone").style.display="block";
		
	}else{
		
		$("followupnone").val('');
		document.getElementById("followupnone").style.display="none";	
	}
}

function isCheckBoxSelect(){
	 checked = $("input[type=checkbox]:checked").length;
	 
}

function toUpper(){
	var value = $("#panno").val();
	$("#panno").val(value.toUpperCase());
}

function setStatus(text){	
	
	var source = text.value;
	
	if(source =='activated')
	{				
		document.getElementById("addinfostatus").style.display="block";
		document.getElementById("addinfo").style.display="block";
		document.getElementById("addinfoforpendingfornexttime").style.display="block";
		
	}else if(source == 'inactivated'){		
	
		$("followupnone").val('');
		document.getElementById("addinfostatus").style.display="none";
		document.getElementById("addinfo").style.display="none";
		document.getElementById("addinfoforpendingfornexttime").style.display="none";	
	}else {		
		
		$("followupnone").val('');
		document.getElementById("addinfostatus").style.display="none";
		document.getElementById("addinfo").style.display="none";
		document.getElementById("addinfoforpendingfornexttime").style.display="block";	
	}
}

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
	 	 			    location.reload(url);   	 	
	 	 		   if(response == error) 
	 	 		   {           	 	 		   
	 	 			$("#actionInfo").html(response);
	 	 		   }
	 	 		   }
	 	 	    }); 
	} 
function showCheckboxes() {
	  var expanded = false;
	  var checkboxes = document.getElementById("checkboxes");
	
	  checkboxes.style.display = "block";
	  if (!expanded) {
	    checkboxes.style.display = "block";
	    expanded = true;
	  } else {
	    checkboxes.style.display = "none";
	  }
}
function setVal(text){
	 $("#pvalid").hide(); 
	$(function() {
	        var values = [];
	        $('input:checked').each(function() {
	        	 values.push($(this).val());
	        });
	        $('[name="proofVal"]').attr({value: values.join(', ')});
	    }); 
}
var paramid = ${param.Id};
function setCount(text) {
    var followupOptionValue = document.getElementById('followup_type').selectedOptions[0].text;
    var phcRecordId = document.getElementById("phcRecordId").value;
    $.ajax({
        type: 'POST',
        dataType: 'json',
        url: 'getphcFollowupCount.htm?phcRecordId=' + phcRecordId + '&followuptype=' + text.value,
        success: function(response) {
            var errorMsg = "Already have " + response + " FollowUp with " + followupOptionValue;
            document.getElementById("count").textContent = errorMsg;
            document.getElementById("count").style.color = "black";
            if (document.getElementById("followup_type").value == "") {
                $("#count").hide();
            } else if (response == 0) {
                $("#count").hide();
            } else {
                $("#count").show();
            }
            if (response > 2) {
                document.getElementById("count").style.color = "red";
                document.getElementById("count").textContent = "Already have " + response + " FollowUp with " + followupOptionValue;
            } else {
                document.getElementById("count").style.color = "black";
            }
        }
    });
}
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}
</script>
</head>
<body>
	<div class="col-1-1" style="margin-top: 10px">
		<div class="contentpanel" style="margin-top: -30px !important;">
			<div class="panel panel-primary-head">
			   <table id="basicTable" class="table table-striped table-bordered responsive"></table>
			</div>
		</div>
	</div>
  <div class="col-1-1" id="updateformdiv">
		<div class="form">
			<form class="basic-grey" id="updateForm">
              <div class="col-1-2">
                <span class="fieldgroup"> <label> 
                 <span>Followup Type* :</span> 
                 <select id="followup_type" name="followup_type" tabindex="1" onchange="setFollowup(this);setCount(this)">
					<option value="" selected>----Select------</option>
					    <c:forEach items="${getfollowupstatus}" var="followup">
						           <option value="${followup.followup_code}">${followup.followup_desc}</option>
					    </c:forEach>
				 </select>
				  <div id="count" style="margin-left: 83%;margin-top: -8%; color:black; display:none;"></div>
				 </label>
				</span>
		            <div id="addinfoforpendings" style="display: none">
			          <span class="fieldgroup"> 
				        <label>
				          <span>First Name* :</span>
					       <input type="text" placeholder="first name" name="first_name" id="first_name" tabindex="1" value="${firstName}" readonly/>
				         </label>
                        </span> 
                         <span class="fieldgroup"> 
                       	    <label>
                              <span>Last name* :</span>
                        	     <input type="text" placeholder="last name" name="last_name" id="last_name" tabindex="2" value="${lastName}" readonly/>
                              </label>
                            </span>
                         <span class="fieldgroup"> 
                       	  <label>
                            <span>Contact No* :</span>
                              <input type="text" placeholder="mobile no" name="mobile" id="mobile" tabindex="3" value="${mobno}" />
                            </label>
                          </span>
                       <span class="fieldgroup"><label>
			             <span>Email* :</span>
			               <input type="text" placeholder="email" name="email" id="email" tabindex="4" value="${email}" />
			              </label>
		   	            </span> 
			         </div>	
			      <div id="followupnone" style="display: none">
			      <div class="fieldgroup">
				    <label>
				     <span>Activity Type* :</span>
                       <select id="activity_source" name="activity_source" tabindex="2" onchange="setData(this)">
				  	     <option value="" selected>----Select------</option>
					       <c:forEach items="${phcactivitymaster}" var="phcactivitymaster">
					        <option value="${phcactivitymaster}">${phcactivitymaster}</option>
					       </c:forEach>
					     </select> 
			   	       </label>
			        </div>
                 <div class="fieldgroup">
		          <label>
			       <span>Activity :</span> 
			         <select id="activityid" name="activityid" tabindex="3">
				      <option value="" selected>----Select------</option>
                    </select> 
                  </label>
		         </div>
	           </div>
		    <span class="fieldgroup" id="lead_statusid"> 
		      <label>
	      	     <span>Status :</span> 
	      	     <select name="lead_status" id="lead_status" tabindex="4" onchange="setStatus(this)">
				   <option value="pending">Pending</option>
				   <option value="activated">Activated</option>
				   <option value="inactivated">Inactivated</option>
			    </select>
			 </label>
			</span>
           <div id="addinfostatus" style="display: none">
		     <span class="fieldgroup"> 
		       <label> 
		   	     <span>Name of Business* :</span> 
		   	       <input type="text" id="nameofbusiness" placeholder="Name of Business" name="nameofbusiness" value="${namofbusiness}" tabindex="5">
			   </label>
	       	</span> 
		    <span class="fieldgroup"> 
		     <label> 
			   <span>Pan no :</span>
			    <input type="text" id="panno" name="panno" value="${panno}" tabindex="6" maxlength="10" onkeypress="toUpper();return AvoidSpace(event)">
		   	  </label>
			</span> 
	      <span class="fieldgroup"> 
			 <label> 
				<span>Location:</span>
				  <input type="text" id="location" name="location" value="${location}" tabindex="7">
				</label>
			 </span>
			</div>
		  <span class="fieldgroup"> 
			 <label> 
				<span>Comment*:</span>
				  <textarea style="margin-right: 40px;" id="closerremark" name="closerremark" placeholder="Comment" tabindex="8"></textarea>
			 </label>
			</span>
			<span class="fieldgroup">
				<label>
				   <span>Attachment :</span>
			 		 <input  style = "width: 47%;padding-left: 23px;" id="attachment" type="file" class="form-control" name="attachment" />
			  		</label>
				</span>
             </div>
				<div class="col-1-2">
                   <div id="addinfo" style="display: none;">
                     <span class="fieldgroup"> 
                      <label>
                        <span>Package Pitch to PHC* :</span> 
                           <select name="packages" id="packages" tabindex="9">
                           <option value="${packages}">${packages}</option>
									<option value="N/A">NO Package</option>
									<option value="INDUS_ESSENTIA">INDUS ESSENTIA</option>
									<option value="INDUS_OPTIMA">INDUS OPTIMA</option>
									<option value="INDUS_SUPERIA">INDUS SUPERIA</option>
									<option value="INDUS_PRIMA">INDUS PRIMA</option>
									<option value="DC_ESSENTIA">DC - ESSENTIA</option>
									<option value="DC_SUPERIA">DC - SUPERIA</option>
									<option value="DC_PRIMA">DC - PRIMA</option>
									<option value="DC_OPTIMA">DC - OPTIMA</option>
						   </select>
						</label>
						</span> 
						<!-- <span class="fieldgroup"> <label>
						<span>ID Proof* :</span></label> -->
		<div class="multiselect" style="margin-left: 223px;">
		<div class="selectBox" onclick="showCheckboxes()" style="margin-left:-190px;width: 165%;">
		<span class="fieldgroup"> 
		<label style="margin-right: 96px;">
			<span>ID Proof* : </span></label>
				<select tabindex="10" class="form-control"  style="margin-left: 190px;">
			
				<option>----Select------</option>
				</select>
				 <input type="hidden" id="proofVal" value="${idproof}" name="proofVal">
				<input type="hidden" id="idprooff" value="${idprooff}">
				</span>
			<div class="overSelect"></div>
		</div>
		<div id="checkboxes" style="overflow-y: auto;height: 73px;width: 244px">
			<label for="one">
			<input type="checkbox" id="idStatus" name="idproof" value="passport" tabindex="10" onclick="setVal(this);"> Passport</label>
			<label for="two">
			<input type="checkbox" id="idStatus" name="idproof" value="pancard" tabindex="11" onclick="setVal(this);"> Pan Card</label>
			<label for="three">
			<input type="checkbox" id="idStatus" name="idproof" value="voterid" tabindex="12" onclick="setVal(this);"> Voter Id</label>
			<label for="four">
			<input type="checkbox" id="idStatus" name="idproof" value="adharcard" tabindex="13" onclick="setVal(this);"> Adhar Card</label>
			<label for="five">
			<input type="checkbox" id="idStatus" name="idproof" value="rationcard" tabindex="14" onclick="setVal(this);"> Ration Card</label>
			<label for="six">
			<input type="checkbox" id="idStatus" name="idproof" value="electric/telephonbill" tabindex="15" onclick="setVal(this);"> Electric/Telephonbill</label>
			<label for="seven">
			<input type="checkbox" id="idStatus" name="idproof" value="drivinglicense" tabindex="16" onclick="setVal(this);"> Driving license</label>
		</div>
		 <!-- <p id="perror" style="color:red;"></p> -->
		  <label for="pvalid" id="pvalid" style="color: red;">Please Select ID Proof</label>
    </div>
					</div>
					<div id="addinfoforpending" style="display: none">
						<span class="fieldgroup" style="display:none;">
						 <label>
						    <span>PHC Team Location* :</span> 
							<input type="text" placeholder="Group Location" name="group_location" id="group_location" value="${location}"/>
						   </label>
						</span>
					</div>
					<div id="addinfoforpendingfornexttime">
					 <span class="fieldgroup"> <label> 
						<span>Attended Date* :</span> 
						   <input type="text" name="attendedDate" id="Attendeddatepicker" readonly="readonly" tabindex="17"placeholder="Attended Date">
						  </label>
						</span>
						<span class="fieldgroup"> <label> 
						<span>Attended Time* :</span> 
						   <input type="text" id="AttenedTime" name="attendedTime" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="18">
						  </label>
						</span>
						  <span class="fieldgroup"> <label> 
                 		<span>Next Followup Type* :</span> 
                		   <select id="next_followup_type" name="next_followup_type" tabindex="1" >
							<option value="" selected>----Select------</option>
					  		 <c:forEach items="${getfollowupstatus}" var="followup">
			           <option value="${followup.followup_code}">${followup.followup_desc}</option>
		             </c:forEach>
							</select>
				 		</label>
					</span>
						<span class="fieldgroup"> <label> 
						  <span>Next Followup Date* :</span> 
						    <input type="text" name="fdate" id="datepicker" readonly="readonly" tabindex="17">
						   </label>
						</span> 
						<span class="fieldgroup"> <label> 
						  <span>Next Followup Time* :</span> 
						    <input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="18">
						  </label>
						</span>
					</div>
					<span class="fieldgroup" style="display: none;">
					   <label>
						<span>Updated By :</span> 
						  <select name="created_by" id="updatedBy" tabindex="19">
							<option value="${loginuser}">${loginuser}</option>
						  </select>
					   </label>
					</span>
					<div id="phcidsdiv" style="display: none;">
						<span class="fieldgroup"> 
						  <label> 
						    <span>PHC ID :</span> 
						     <input type="text" id="referId" name="referId" placeholder="Reference Phc Id" value="" tabindex="21">
						  </label>
						</span>
					 </div>
					<span>&nbsp;</span>
					  <div class="fieldgroup">
						<input id="updateButton" type="submit" style="width: 21%; height: 35px; margin-left: 140px;" value="Submit" class="button" tabindex="20">
					  </div>
					<span class="fieldgroup"> 
					<span id="waitText" style="display: none; color: black; margin-left: 112px;">Please wait...</span>
					</span> <input type="hidden" name="id" id="id" value="${param.Id}">
					   <input type="text" placeholder="Phc Record Id" name="phcRecordId" id="phcRecordId"value="${phcRecordId}" tabindex="1" style="display:none" />
			    </div>
			</form>
		</div>
	</div>
  <div style="clear: both"></div>
</body>
</html>