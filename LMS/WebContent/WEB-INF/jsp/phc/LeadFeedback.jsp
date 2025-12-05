<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<% String context = request.getContextPath();%>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<title>Lead Feedback</title>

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
#updateleadfollowup .fieldgroup label {
	color: red;
	text-align: center;
}

.dataTables_scrollBody {
	height: 137px !important;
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

<script>
$(document).ready(function(){

	$("#FollowupDate").datepicker({
	      dateFormat: 'dd-mm-yy',
	      minDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#followupTime').val('');
	    	  $('#FollowupDate').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	   $("#followupTime").focus(function(){
 		   $('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		});	
	
	 $("#attendedDate").datepicker({
		    dateFormat: 'dd-mm-yy',
		    maxDate: 0,
		    onSelect: function(datetext)
		    {
		       $('#attendedTime').val('');
		       $('#attendedDate').val(datetext);
		    }
		 }).datepicker('setDate', new Date());
	  $("#attendedTime").focus(function(){
		  var todayDate = new Date();
		   var attendedDate = $('#attendedDate').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(attendedDate[0] == todayDate.getDate() && attendedDate[1] == month && attendedDate[2] == todayDate.getFullYear()){
			   $('#attendedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			    $('#attendedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		   }
		}); 
	
	
	   //$('#FollowupDate').datepicker({dateFormat: 'dd-mm-yy'}).datepicker('setDate', new Date());
	//$('#followupTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date()); 
	var getfeedback = ${feedbackList};
	var url= document.referrer; 
   if(url.substring(url.lastIndexOf("=") + 1) == 'PENDING')
   	{
    	document.getElementById("divforpending").style.display="block";
    	
   	} else if(url.indexOf("PhcFollowUpDataReports")>0)
   	{
   	document.getElementById("divforpending").style.display="block";
	} 
   else 
   	{
	$('#leadstatus option[value="open"]').remove();
	$('#followupDiv').show();
	$("#closedetails").show();
   	    document.getElementById("divforpending").style.display="none";
   	} 

    jQuery('#basicTable').DataTable(
    	    {        	   
    	       responsive: true,    	       
    	       "scrollY": "150px",
    	       "scrollX": true,
    	       scrollCollapse: true,
    	       "data": getfeedback,
    	       "columns": [
    	                    { "title": "Record_id","data":"record_id"},
    	                    { "title": "FollowUp Status","data":"leadstatus"},
    	                    { "title": "Next FollowUp Type","data":"next_followup_type"},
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
    	                    { "title": "Creation Date","data":"creationDate","class":"center","width": '30%'},
    	                    { "title": "Comments","data":"comments","class": "center" },
    	                    { "title": "Activity Type","data":"activityType","class":"center" },
    	                    { "title": "Followup Date","data":"FollowupDate","class":"center" },
    	                    { "title": "Updated By","data":"createdBy","class":"center" }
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
			    			"infoFiltered": "(filtered from _MAX_ total records)" ,  				
    			},
    		    "columnDefs": [
    		    	              {
    		    	                "data": null,
    		    	                "defaultContent": "NA",
    		    	                "targets": "_all"
    		    	              }
    		    	          ],
    	        destroy : "true"    	   
    	    });
    
    $('#updateButton').click( function () 
    	    {	 
    			var form = $('#updateleadfollowup');
    			if(!form.valid())
    			{
    				form.submit();
    			}else {    
    				var str2 = new FormData(document.getElementById('updateleadfollowup'));
    				$.ajax({
    					type : 'POST',
    					url : 'storeAttachment.htm',
    					data : str2,
    					processData : false,
    					contentType :false,
    					success : function(response) {
    						UpdateData('UpdateLeadfeedback.htm');
    						window.close();
    					},
    				 }); 	
    		    }
    	   });
    $("#updateleadfollowup").validate({
    	
   	 rules: {			
         lead_name:{
    	       required:true,
    	        minlength : 2,
    	        maxlength : 25,
    	        stringWithspace:true,
    	        isEndWithSpace:true
    	 },
       	mobile:{
       		required: true,
            digits:true	,
	        maxlength:10,
	  	    minlength:9
    		},
        email:{
                email: true
    		  },
   		followupType : "required",				
    	comments:"required",			
    	activityId:"required",
    	createdBy : "required",
    	leadstatus: "required",
    	FollowupDate : "required",	
    	activityType: "required",
    	createdBy : "required",
    	FollowupDate : "required",	
    	fdatetime :{
    		isCorrectTime : true
    	},
    	attendedTime :"required",
    	next_followup_type :"required",	
    	member_id :"required",
    	receiptNo:{
    		required: true,
            digits:true	,
    	},
   	    },
   	    messages: {
                 lead_name:{
                	 required :'Please Enter client name',
                	 stringWithspace:'No Digit and special Symbol'
                     },
       	    	 mobile:{
       	    	      required:'Please Enter Contact No.',
       	    	      digits:'Enter only digits.',
       	    	      maxlength:'Please enter no more than 10 digits',
	           	      minlength:'Please enter valid Cell No.'
       	    	     },
       	    	email:"Please Enter Email Id",
   	    	    followupType: "Please Enter Followup Type", 
   	    	    comments: "Please Enter Comments", 
   	    	    activityId: "Please Enter Activity Id",
   	    	    createdBy: "Please Select Created By",
   	    	    leadstatus: "Please Select Lead Status",
   	    	    FollowupDate: "Please Select Followup Date",
   	    	    activityType: "Please Select Actvity Type",
   	    	    next_followup_type :"Please Select Next Followup Type",
   	    	    attendedTime :"Please Select Time",
   	    	    member_id: "Please verify the Receipt No.",
   	    	 receiptNo:{
   	    		required:'Please Enter Receipt No.',
 	    	      digits:'Enter only digits.',
   	    	 }
   	            },
   	            
   	    
   	  submitHandler: function(form) {
   		var flag = $( "#leadstatus" ).val();
	  	if ( flag === 'converted')
	  	{
   		  if(isPackageSelected())
	       	{
	          alert("Please select Package");  
	          return;
	       	}
   		}
    } 
   });
    
    $('#leadstatus').change(function() {		 
		 
		 var flag = $( "#leadstatus" ).val();
	  	  if ( flag === 'converted')
	  	  {
	  		
	  		$("#closedetails").show();
	  		//$("#fdate").html("Converted Date");
	  		
	  	  }
		  else 
		  {
			 // $("#fdate").html("Followup Date");  
			$("#closedetails").hide();
		  }
	});
    
    $.validator.addMethod("isCorrectTime", function(value, element) {
		if(value == null || value == ""){
				return false;
			}
			return true;
		}, "Please Select Time");
    $('#followupType').change( function () {		
		document.getElementById('activitydiv').style.display="none";
		var sourcevalue=$('#followupType').val();
		if(sourcevalue && sourcevalue.toLowerCase() == "aa")
		{
			  document.getElementById('activitydiv').style.display="block";			
		}			
		else
		{			
			document.getElementById('activitydiv').style.display="none";
			  $('#activityType').val('');
			  $('#activityId').val('');
		}	
	}); 
});

function isPackageSelected(){
	if($('#packagename').val() == null || $('#packagename').val() == "")
		return true;
	else
		return false;
}

function closeFollowup(val){
	if(val == 'close'){
		$('#followupDiv').hide();
		
	} else {
		$('#followupDiv').show();
	}
}

function setData(text){
	
	var source = text.value;
	optionsHTML = [];
	
	var firstSelect = document.getElementById("activityId");
	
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

function RefreshParent() {
    if (window.opener != null && !window.opener.closed) {
        window.opener.location.reload();
    }
}
//window.onbeforeunload = RefreshParent;
jQuery.validator.addMethod("stringWithspace", function(value, element) {
	var flag = false;
		var str =  /^[A-Za-z ]{0,500}$/;
    	if(str.test( value)){
    		flag = true;
    	}
    	return flag;
}, "No Digit and special Symbol");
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
	
function UpdateData(link)
{
	 var PdfFiles = "";
	 var input = document.getElementById('attachment');
	 for (var i = 0; i < input.files.length; ++i)  { 
			  PdfFiles =PdfFiles+input.files.item(i).name;
	 }
	  str =$("#updateleadfollowup").serialize();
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
	
function receiptno(text){
	
	var receiptNo = text.value;
	
	
$.ajax({
		
		type:"GET",
		url:"getMemberId.htm?receiptNo="+receiptNo,
		success:function(response){
			response = response.replace(/\]/g, '').replace(/\[/g, '').replace(/\"/g, '');
			
			document.getElementById('member_id').value= response;
			$('aaa').html('');
			
		}
	});
	
	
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
  <br>
	<div class="form">
		<form class="basic-grey" id="updateleadfollowup">
		  <div class="col-1-2">
			 <div id="divforpending" style="display: none">
			    <div class="fieldgroup"> <label>
				   <span>Lead Name* :</span>
					   <input maxlength="49" type="text" placeholder="Lead Name" id="lead_name" name="lead_name" value="${lead_name}" tabindex="1" readOnly>
					 </label>
					</div>
					<div class="fieldgroup">
					  <label><span>Contact No* :</span>
					    <input type="text"  placeholder="Mobile No" name="mobile" id="mobile" tabindex="2" value="${mobile}" maxlength="15">
					   </label>
					</div>
					<div class="fieldgroup">
					   <label><span>Email :</span>
					     <input maxlength="100" type="text" placeholder="Email" name="email" id="email" value="${email}" tabindex="3"></label>
			  	        </div>
			       	</div>
				<span class="fieldgroup"> 
				<label> 
				 <span>FollowUp Type* :</span>
				   <select name="followupType" id="followupType" tabindex="1" placeholder="Select FeedBack Type">
			       	  <option value="" selected>----Select------</option>
						 <c:forEach items="${getfollowupstatus}" var="followup">
				           <option value="${followup.followup_code}">${followup.followup_desc}</option>
				         </c:forEach>
				   </select>
				</label>
			</span>
			<div id="activitydiv" style="display: none">
				<div class="fieldgroup">
					<label>
				      <span>Activity Type* :</span> 
						<select id="activityType" name="activityType" tabindex="2" onchange="setData(this)">
					        <option value="" selected>----Select------</option>
						       <c:forEach items="${phcactivitymaster}" var="phcactivitymaster">
							     <option value="${phcactivitymaster}">${phcactivitymaster}</option>
						       </c:forEach>
						   </select> 
					   </label>
					</div>
				<div class="fieldgroup">
				    <label>
				        <span>Activity* :</span> 
					     <select id="activityId" name="activityId" tabindex="3">
					        <option value="" selected>----Select------</option>
                          </select> 
				  	    </label>
				      </div>
				</div>
				<span class="fieldgroup"><label>
				  <span>Comment*:</span>  
                   	 <textarea tabindex="4" name="comments" id="comments" style="margin-right: 40px;" placeholder="Enter Comments"></textarea>
				       </label>
				      </span>
			       	<span class="fieldgroup">
				      <label><span>Attachment :</span>
			 	        <input  style = "width: 47%;padding-left: 23px;" id="attachment" type="file" class="form-control" name="attachment" />
			  	     </label>
				  </span>
       		  </div>
				<div class="col-1-2">
				  <span class="fieldgroup"> <label> 
					<span id="fdate">Attended Date* :</span> 
					   <input type="text" name="attendedDate" id="attendedDate" readonly="readonly" tabindex="6" placeholder="Select Followup Date">
					   </label>
					</span> 
					<span class="fieldgroup"> <label> 
					   <span>Attended Time* :</span> 
						  <input type="text" id="attendedTime" name="attendedTime" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="7">
					   </label>
					</span>
                 <span class="fieldgroup"> <label> 
                 	 <span>Lead Status* :</span> 
                       <select name="leadstatus" id="leadstatus" tabindex="5" placeholder="Select Status" onchange="closeFollowup(this.value)">
					     <option value="open">Open</option>
					     <option value="converted">Convert</option>
					     <option value="close">Close</option>
             	       </select>
				       </label>
				     </span>
				<div id="followupDiv">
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
						<span id="fdate">Next Followup Date* :</span> 
							<input type="text" name="FollowupDate" id="FollowupDate" readonly="readonly" tabindex="6" placeholder="Select Followup Date">
							</label>
						</span> 
					<span class="fieldgroup"> <label> 
						<span>Next Followup Time* :</span> 
						<input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="7">
						</label>
					</span>
				</div>
				<span class="fieldgroup" style="display: none;"> 
				<label><span>Updated By *:</span> 
				   <select name="createdBy" id="createdBy" tabindex="8">
				    <option value="${loginuser}">${loginuser}</option>
					</select>
				</label>
				</span>
				<div id="closedetails" style="display: none;">
                     <span class="fieldgroup"> <label> 
                        <span> Package*:</span> 
                            <select name="packagename" id="packagename" tabindex="9" placeholder="Select Package">
								<option value="" selected>----Select------</option>
								 <c:forEach items="${listihpProduct}" var="listihpproduct">
								  <option value="${listihpproduct}">${listihpproduct}</option>
						   	     </c:forEach>
                            </select>
					  </label>
				</span>
				 <span class="fieldgroup"> <label> 
                        <span> Receipt Id*:</span> 
						  <input maxlength="49" type="text" placeholder="Receipt Id" name="receiptNo" id="receipt_id" tabindex="1"  onKeyUp="receiptno(this)">
						  <div id="aaa"></div>
					  </label>
				</span>
				 <span class="fieldgroup"> <label> 
                        <span> Member Id*:</span> 
						  <input maxlength="49" type="text" placeholder="Member Id" name="member_id" id="member_id" tabindex="1" onchange="memId();" readOnly>
					  </label>
				</span>
             </div>
          <div class="fieldgroup" style="display: none;">
					<label>
					<span>Sale type*:</span> 
					    <select id="saletype" name="saletype" tabindex="12">
							<option value="Renewal">Renewal</option>
							<option value="New" selected>New</option>
					    </select> 
					</label>
				</div>
              <span>&nbsp;</span>
				<div class="fieldgroup">
					<input id="updateButton" type="submit" style="width: 21%; height: 35px; margin-left: 140px;" value="Submit" class="button" tabindex="10">
				 </div>
				 <span class="fieldgroup">
				 <span id="waitText" style="display: none; color: black; margin-left: 112px;">Please wait...</span>
				 </span> <input type="hidden" name="leadId" id="leadId" value="${LeadId}">
			</div>
			<input type="hidden" name="flag" id="flag" value="${val}">
		</div>
	<div style="clear: both"></div>
</body>
</html>