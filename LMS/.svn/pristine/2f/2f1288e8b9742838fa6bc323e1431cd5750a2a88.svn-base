<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","Device Platform","TITLE","DETAIL","SEND TO","EHR ID","NOTIFY DATE","NOTIFICATION REDIRECTION"];
     var data    = ["recordId","device_platform","title","detail","sendTo","ehr_id","notifyDate","redirect_to"];
      $(document).ready(function() {
    	  $("#indusbuddynotificationForm").validate({
	  			rules: {
	  				 errorClass: "error",
	  				    ehr_id : {
	    					 required: true,
	    					 digits:true,
	    					 isEndWithSpace : true,
	    					 ckeckSpace : true,
	    					 minlength:1,
	    					 maxlength:7
	    			    },
	    			    title : {
	    			    	required: true,
	    			    	isEndWithSpace : true,
	    				},
	    				detail : {
	    					required: true,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    				},
	    				redirect_to : {
	    					required: true,
	    				}
	    			},
	    			messages: {
	    				ehr_id: {
	    					required:"Please Enter EHR Id"
	    				},
	    				title:{
	    					required:"Please Enter Notification Title"
	    				}, 
	    				detail: {
	    					required:"Please Enter Notification Detail",
	    				},
	    				redirect_to: "Please Select Mobile Redirection"
	    			},
	    			 highlight: function(element, errorClass) {}
    	      });
    	 loadDataNotification('getAllIndusBuddyNotificationList');
   });
  function loadDataNotification( link ){
    		var datatableColumns = [];
    	    $('#loadingImage').show();
    	    $.ajax(
    	    {
    	       type: "GET",
    	       dataType: 'json',
    	       url: link,
    		   success: function(response) 
    		   {
    			  var flag = 1;  
    	      	  for(i in response) 
    	      	  {
    	      		 flag = i;
    	      		 datatableColumns.push();	
    	             for(var headerIndex = 0 ; headerIndex < headers.length; headerIndex++)
    	             {
    	                datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
    	             }             	                   
    	             getDatatable(datatableColumns, response);
    	         	 break;
    	          }
    	      	  if(flag === 1)
    	             $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
    	      	  $('#loadingImage').hide();		
    	       },
    	       error: function ( response ) 
    	       { 
    	          reloadIfSessionTimeout( response );
    	          $('#loadingImage').hide(); 
    	          showErrorText();
    	       }
    	     });
    	   }
      function getDatatable(datatableColumns, response) {
    	    	   $('#tableContainer')
    				.empty()
    				.append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
    		     var table = jQuery('#exRowTable')
    				.DataTable(
    						{
    							"columnDefs" : [
    									{
    										"data" : null,
    										"defaultContent" : "N/A",
    										"targets" : "_all"
    									},
    									{
    										"visible" : false
    									} ],
    							paging : true,
    							responsive : false,
    							"autoWidth" : false,
    							"scrollY" : 500,
    							"scrollX" : true,
    							"data" : response,
    							"columns" : datatableColumns,
    							"bSort" : true,
    							order : [ [ 0, 'desc' ] ],
    							stateSave : false,
    							// "aDataSort":null,
    							"bDestroy" : true,
    							"pageLength" : 100,
    							"bProcessing" : true,
    							"deferRender" : true
    		          });
    	       }

function sendAction(){
	     var form = $('#indusbuddynotificationForm');
	     if(!form.valid())
	     {
		  form.submit();
	      }else{
	    	  
    	     var str = $("#indusbuddynotificationForm").serialize();
    	     $('#loadingImage').show();
    	     $.ajax({
    	    		type: "POST",
    	    		dataType: 'json',
    	    		url: "insertIntoIndusBuddynotificationTable",
    	    		data: str,
    	    		success: function(response) 
    	    		{
    	    		 alert('Notification Sent Successfully');    
        	    	 location.reload();
    	    		 $('#loadingImage').hide();
    	    		 var forms = document.getElementById("indusbuddynotificationForm");
    	    		 forms.reset();
    	    		},
    	    		error: function ( response ) 
    	    		{ 
    	    		$("#actionInfo").text("Action cannot be performed.");    
    	    		}
    	    	});
    	  } 	
	} 
function checkvalueNotificationType(){
	 if($('input[name="sendTo"]:checked').val() =="Single"){
		 showLoadingImage();
		 document.getElementById('memberIdDiv').style.display = 'none'
	 }else{
		 document.getElementById('memberIdDiv').style.display = 'block';
	 }
	  
	  if($('input[name="sendTo"]:checked').val() =="Bulk"){
		  showLoadingImage();
		  document.getElementById('memberIdDiv').style.display = 'none';
		  document.getElementById("ehr_id").value=0;
		 
	  }
  }
function showLoadingImage()
{
    document.getElementById('loadingImage').style.display = 'block';
}
</script>
<style>
.error {
	color: red; /* red */
}
</style>
<h4 class="pageHeader">IndusBuddy - Notification Console</h4>
<form id="indusbuddynotificationForm" method="POST"
	action="./exporthistory.xls">
	<div class="mainpanel">
		<div class="pageheader" id="pageheader2" style="height: 370px;">
			<div class="media">
				<div class="media-body">
					<div class="col-1-6" id="radioDevice" style="margin-right: -4%;">
						Device Type
						<div class="input-group" style="width: 174px;">
							<input type="radio" id="android" name="device_platform"
								onclick="showNormalData('NormalTransactionReport');"
								value="Android" checked> Android <input type="radio"
								id="ios" name="device_platform"
								onclick="showCorporateData('CorpoTransactionReport');"
								value="IOS"> IOS
						</div>
					</div>

					<div class="col-3-12" Style="margin-left: 10px;">
						Redirection
						<div class="input-group">
							<select class="form-control" name='redirect_to' id='redirect_to'>
								<option value="">--Select--</option>
								<!-- <option value="inboxMsg">Inbox</option> -->
								<option value="notificationView">Notification</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>


				</div>
			</div>
			<div class="media">
				<div class="media-body">
					<div class="col-1-6" id="radioNotification"
						style="margin-right: -4%;">
						Notification Type
						<div class="input-group" style="width: 174px;"
							onclick="checkvalueNotificationType();">
							<input type="radio" id="single" name="sendTo" value="Single"
								checked> Single <input type="radio" id="Bulk"
								name="sendTo" value="Bulk"> Bulk
						</div>
					</div>
				</div>
			</div>
			<div class="media">
				<div class="media-body">
					<div class="col-3-12" id="memberIdDiv" style="display: block">
						EHR Id:
						<div class="input-group">
							<input id="ehr_id" type="text" class="form-control"
								placeholder="Enter EHR Id" name="ehr_id" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12">
						Title:
						<div class="input-group">
							<!-- <input id="title" type="text" class="form-control" placeholder="Enter Title" name="title" /><span class="input-group-addon"></span> -->
							<select class="form-control" name='title' id='title'>
								<option value="">--Select--</option>
								<option value="GENETICS">GENETICS</option>
								<option value="GENETICS REPORT">GENETICS REPORT</option>
								<option value="ARTICLES">ARTICLES</option>
								<option value="MY PACKAGES">MY PACKAGES</option>
								<option value="AVAILED PACKAGES">AVAILED PACKAGES</option>
								<option value="MY APPOINTMENTS">MY APPOINTMENTST</option>
								<option value="STATUS">STATUS</option>
								<option value="TRACK PARAMETER">TRACK PARAMETER</option>
								<option value="HEALTH RISK ASSESSMENT">HEALTH RISK
									ASSESSMENT</option>
								<option value="HRA">HRA</option>
								<option value="HEALTH REPORT">HEALTH REPORT</option>
								<option value="DOCTOR COMMENTS">DOCTOR COMMENTS</option>
								<option value="HEALTH TIPS">HEALTH TIPS</option>
								<option value="OFFERS">OFFERS</option>
								<option value="UPDATES">UPDATES</option>
								<option value="INDUS UPDATES">INDUS UPDATES</option>
								<option value="NEWS">NEWS</option>
								<option value="NOTIFICATIONS">NOTIFICATIONS</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>

					<div class="col-3-12">
						Detail:
						<div class="input-group">
							<input id="detail" type="text" class="form-control"
								placeholder="Enter Detail" name="detail" /><span
								class="input-group-addon"></span>
						</div>
					</div>
				</div>
			</div>
			<div class="media">
				<div class="media-body">
					<input id="sendNotification" onclick="sendAction()"
						style="width: 20%; height: 35px; margin-left: 37%;"
						value="Send Notification" class="btn btn-primary" tabindex="11"
						type="button">
				</div>
			</div>
			<br>
			<div>
				<br>
				<label style="margin-top: 5px;" id="actionInfo"></label>
			</div>
		</div>
	</div>
	<!-- pageheader3 -->
	<input type="hidden" name="recordID" id="recordID">
</form>
<img id="loadingImage"
	style="position: fixed; top: 50%; left: 50%; display: none;"
	src="../images/loading2.gif">
<div class="contentpanel"
	style="margin-left: 233px; margin-top: -125px;">
	<div id="tableContainer" class="panel panel-primary-head">
		<!-- panel-heading -->
		<table id="exRowTable"
			class="table table-striped table-bordered responsive"></table>
	</div>
	<!-- panel -->
</div>