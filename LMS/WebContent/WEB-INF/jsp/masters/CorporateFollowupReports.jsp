<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script>
    var headers = ["Record ID","Feedback ID", "Updated Date", "Updated By","Feedback", "FollowUp Type", "Next Followup Type","FollowUp Date","Status", "Sub Status", "Source Through", "Area", "Open/Close", "Valid/Invalid Reason", "Package Pitched", "Department", "Enquiry Status","Status Reason", "Renewal Date", "Completion Percent", "Product", "Sub Product", "Contract Value"];
    var data = [ "recordid","feedbackid","creationdate","updatedBy_list", "feedback","followup_type","next_followup_type","followdate","status", "substatus","sourth", "area","openclosed","validinreason","pkg_pitched","department","enquiryStatus","statusreason","renewaldate","completion_percent","product","subproduct","contract_value"];
      $(document).ready(function(){
  		$("#datepicker01").datepicker({
  		      dateFormat: 'dd-mm-yy',
  		    maxDate: 0,
  		      onSelect: function(datetext)
  		      {
  		    	 
  		    	  $('#datepicker01').val(datetext);
  		      }
  		   }).datepicker('setDate', new Date());
  		  $("#datepicker02").datepicker({
  		      dateFormat: 'dd-mm-yy',
  		     // minDate: 0,
  		      onSelect: function(datetext)
  		      {
  		    	 $('#datepicker02').val(datetext);
  		      }
  		   }).datepicker('setDate', new Date());
  		  
  		 $("#CorporateFollowup").validate({	
   		  errorClass: "error",
   	        rules: {
   	        	recordId : 
   	        		{
   	        		required: true,
	        		digits:true
   	        		}
   	        },
   	        messages: {
   	        	recordId :{
   	        		required : "Please Enter Record Id",
   	        		digits: "Please enter only digits"
   	        	}
   	         }
   	      });
   	  	loadFollowupData('getCorporateFollowupData.htm');
	});
      
function typeOfSearch(text){
	if(text.value == 'r' || text.value == 'mr'){
		 document.getElementById("recordId").value = "";
		 $('#recTextBox').show();
	 } else {
		 $('#recTextBox').hide();
	 }	 	 
}
</script> 
<script>
function loadFollowupData( link ){ 
	var form = $('#CorporateFollowup');
	if(!form.valid())
	{
		form.submit();
	}
	else {
	var datatableColumns = [];
	var str = $("#CorporateFollowup").serialize();
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       data: str,
	   success: function(response) 
	   {
		  var flag = 1;  
      	  for(i in response) 
      	  {	
      		 //If the response contains any data the flag will be set to 0, which means get will handle it.
      		 flag = i;
      		 datatableColumns.push();	 
			
      		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.       		 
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
   }
       function getDatatable(datatableColumns, response) {
    	   $('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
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
    </script>
     <style>
    	.error {
		    color:red;  /* red */
		}
    	/* .valid {
    		color:#009900;
		} */
    </style>
<h4 class="pageHeader">Corporate Followup Reports</h4>
<div class="mainpanel">
	<form id="CorporateFollowup" method="GET"
		action="./exportCorporateFollowupReports.xls">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 " id="startdate">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy"
								id="datepicker01" name="START_DATE" />
								<span class="input-group-addon">
								 <a href="#"onclick="$('#datepicker01').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-3-12 " id="enddate">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy"
								id="datepicker02" name="END_DATE" /> 
								<span class="input-group-addon"> 
								<a href="#" onclick="$('#datepicker02').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
                      <div class="col-3-12 " style="margin-left: 1px;">
						Search By
						<div class="input-group">
							<select class="form-control" name="searchBy" id="searchBy" onchange="typeOfSearch(this);">
								<option value="m" selected>Month Wise</option>
								<option value="r">Record Id Wise</option>
								<option value="mr">Both</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div><br>
					<div class="col-3-12 " id="recTextBox" style="display:none;margin-left: -821px;margin-top: 36px;">
					     Record ID 
					     <div class="input-group">
                          <input type="text" class="form-control" placeholder="Please Enter Record Id" name="recordId"  id="recordId" maxlength="7"  style="width: 245px;"/>                     
                         </div>
                    </div>
                    <div class="col-3-12" style="margin-left: -7px;margin-top: -19px;">
							<br> <input type="button" class="btn btn-primary" style="margin-left: 2px;"
								id="getdata" onclick="loadFollowupData('getCorporateFollowupData.htm')"
								value="Get Data">&nbsp;&nbsp; <input type="submit"
								class="btn btn-primary" id="exportdata" value="Export Data">
				    </div> 
					<div>
						<br>
						<div>
							<br>
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>
	<img id="loadingImage"
		style="position: fixed; top: 30%; left: 50%; display: none; z-index: 10;"
		src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
	<div class="clearfix"></div>
</div>