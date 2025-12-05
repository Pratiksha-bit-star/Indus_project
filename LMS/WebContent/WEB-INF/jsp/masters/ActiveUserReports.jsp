<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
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
  		      minDate: 0,
  		      onSelect: function(datetext)
  		      {
  		    	 $('#datepicker02').val(datetext);
  		      }
  		   }).datepicker('setDate', new Date());
   	  	loadUsersData('getActiveuserData.htm');
	});
    </script> 
    <script>
function loadUsersData( link ){ 
    	var headerIndex = 0;   
     	var datatableColumns = [];
     	var userName;
     	var department;
     	var followupDate;
     	var feedBack;
     	var i = 0;
    	var str = $("#ActiveUserForm").serialize();	
    	var headers;
    	var data ;
        var report = "";
    	if(document.getElementById("work_status")) {
    		work_status = document.getElementById("work_status").value;
    		dept = document.getElementById("department").value;
    		if(work_status == "Lead Update"){
    			if(dept == "CORPORATE")
    				report = "LeadUpdateCORPORATE";
    			else
    				report = "LeadUpdatePHC";
    		}
    		else if(work_status == "Lead Insert"){
    			dept = document.getElementById("department").value;
    			if(dept == "CORPORATE")
    				report = "LeadInsertCORPORATE";
    			else
    				report = "LeadInsertPHC";
    		}
    }
	
    	$('#loadingImage').show();
    	   $.ajax(
    	   {
    	      type: "GET",
    	      dataType: 'json',
    	      url: link,
    	      data: str,
    		  success: function(response) {
    		   	for (var i in response){
    		   	var arrayLength = response.length;
    		   	
    		   	if(report == "LeadUpdateCORPORATE"){
    		   		headers = ["USER NAME","DEPARTMENT","FOLLOWUPDATE","FEEDBACK"];  
    		   		data = [userName,department,followupDate,feedBack]; 
      			 }
    		   	 if(report == "LeadUpdatePHC"){
        		   		headers = ["USER NAME","FOLLOWUP TYPE","FOLLOWUPDATE","FEEDBACK"];  
            		   	 data = [userName,department,followupDate,feedBack]; 
          	     }
    		   	 if(report == "LeadInsertCORPORATE"){
      			
      			headers = ["USER NAME","COMPANY NAME","CREATION_DATE","	LEAD NAME"];  
    		   	data = [userName,department,followupDate,feedBack]; 
      
          		}
    		   	if(report == "LeadInsertPHC"){
      			headers = ["USER NAME","ACTIVITY ATTEND","CREATION_DATE","	LEAD NAME"];  
    		   	data = [userName,department,followupDate,feedBack]; 
      			}
    		   	for (i = 0; i < arrayLength; i++) {
    		   		userName = response[i];
    		   		department = response[i];
    		   		followupDate = response[i];
    		   		feedBack = response[i];
    		   	 	}

    	          while(headerIndex < headers.length){
    	             datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
    	             headerIndex++;	             
    	          }   
    	          getDatatable(datatableColumns, response);
    	          break;
    		   	  }
    		   	
    	          $.each(response, function(idx,obj) 
    	          {
    	          	tableContent.push(obj);
    	          });
    	        
    	          if(response.length == 0)
    	         	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
    	            $('#loadingImage').hide();
    	        },
    	        error: function( response )
    	        {
    	        	reloadIfSessionTimeout( response );
    	        }
    	   });
       }
       function getDatatable(datatableColumns, response) {
    	   $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
    	      jQuery('#exRowTable').DataTable(
    	      {
    	         "columnDefs": [
    	      	                 {
    	      	                   "data": null,
    	      	                   "defaultContent": "N/A",
    	      	                   "targets": "_all"
    	      	                 }
    	      	              ],    	
    	         paging: true,
    	         responsive:false,
    	         "autoWidth": true,
    	         "scrollY": 355,
    	         "scrollX": true,
    	         "data": response,
    	         "columns" :datatableColumns,
    	         order: [[2, 'desc']],
    	         stateSave: false,
    	         "aDataSort":null,
    	         "bDestroy" : true,
    	         "pageLength": 100,
    	         "bProcessing": true,
    	         "deferRender": true,
    	          "aoColumnDefs": [ { "sClass": "hide", "aTargets": [  ] } ]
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
<h4 class="pageHeader">Active User Reports</h4>
<div class="mainpanel">
	<form id="ActiveUserForm" method="GET"
		action="./exportActiveUserReports.xls">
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
					<div class="col-3-12">
						User Name
						<div class="input-group">
							<select class="form-control" name='updatedBy' id='updatedBy'>
								<option value=All selected>All</option>
								<c:forEach items="${usernameList}" var="username">
									<option value="${username}">${username}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>

					<div class="col-3-12">
						Department
						<div class="input-group">
							<select class="form-control" name='department' id='department'>
								<option value="CORPORATE" selected>CORPORATE</option>
								<option value="PHC">PHC</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div>
						<input type="hidden" name="adminId" id="adminId"
							value="${pageContext.request.userPrincipal.name}">


						<div class="col-3-12">
							Report
							<div class="input-group">
								<select class="form-control" name='report_types'
									id='report_types'>
									<option value="Single Record">Single Record</option>
									<option value="Multiple Record">Multiple Record</option>
								</select><span class="input-group-addon"></span>
							</div>
						</div>

						<div class="col-3-12 ">
							Work Type
							<div class="input-group">
								<select class="form-control" name='work_status' id='work_status'>
									<option value="Lead Update">Lead Update</option>
									<option value="Lead Insert">Lead Insert</option>
								</select><span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12">
							<br> <input type="button" class="btn btn-primary"
								id="getdata" onclick="loadUsersData('getActiveuserData.htm')"
								value="Get Data">&nbsp;&nbsp; <input type="submit"
								class="btn btn-primary" id="exportdata" value="Export Data">
						</div>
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
	<div class="contentpanel"
		style="margin: 15px 0px ! important; padding: 0px !important;">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->

			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>

		</div>
		<br />
	</div>
	<div class="clearfix"></div>
</div>
