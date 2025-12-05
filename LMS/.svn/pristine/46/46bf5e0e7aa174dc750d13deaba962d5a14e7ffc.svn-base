<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
 <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
  
	var headers = ["Update Remark","DSR","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","ASSIGNTO","STATUS","STATUS_PERCENTAGE","ESTIMATED_HRS","SPENT_HRS","REMARK","DEPENDENCIES","PRIORITY","STARTDATE","DELIVARYDATE","ENDDATE"];
    var data    = ["RECORD_ID","RECORD_ID","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","ASSIGNTO","STATUS","STATUS_PERCENTAGE","ESTIMATED_HRS","SPENT_HRS","REMARK","DEPENDENCIES","PRIORITY","STARTDATES","DELIVARYDATES","ENDDATES"];

   /*  var headersChild = ["DSR","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","PRIORITY","STARTDATE","DELIVARYDATE","ENDDATE","ESTIMATED_HRS","SPENT_HRS","STATUS","STATUS_PERCENTAGE","ASSIGNTO","REMARK","DEPENDENCIES"];
    var dataChild    = ["RECORD_ID","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","PRIORITY","STARTDATE","DELIVARYDATE","ENDDATE","ESTIMATED_HRS","SPENT_HRS","STATUS","STATUS_PERCENTAGE","ASSIGNTO","REMARK","DEPENDENCIES"];
    */
    
    var headersChild = ["DSR","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","ASSIGNTO","STATUS","STATUS_PERCENTAGE","ESTIMATED_HRS","SPENT_HRS","REMARK","DEPENDENCIES","PRIORITY","STARTDATE","DELIVARYDATE","ENDDATE"];
    var dataChild    = ["RECORD_ID","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","ASSIGNTO","STATUS","STATUS_PERCENTAGE","ESTIMATED_HRS","SPENT_HRS","REMARK","DEPENDENCIES","PRIORITY","STARTDATES","DELIVARYDATES","ENDDATES"];

    $(document).ready(function() {
    	 var dateFormat = 'M dd,yy';
    	 $("#datepicker00").datepicker({
      	      maxDate: '0',
      	      dateFormat: 'M dd,yy',
      	      onSelect: function(datetext)
      	      {
      	  	  	 var date = $.datepicker.parseDate(dateFormat, datetext)
             	 var tod = date.setDate(date.getDate());
             	 $datepicker01.prop('disabled', false).datepicker( "option", "minDate", new Date(tod ));
      	      }
      	   }).datepicker('setDate', new Date());
    	 
    	 var $datepicker01= $("#datepicker01").datepicker({
      	      dateFormat: 'M dd,yy',
      	      onSelect: function(datetext)
      	      {
      	    	  $('#datepicker01').val(datetext);
      	      }
      	   }).datepicker('setDate', new Date());
    	  
    	  $.ajax({
  			 type: "GET",
  			 dataType: 'json',
  		     url: "getSChedularDSRDeptList.htm",
  		     success: function(response)
  		     {
  		    	  var str = "";
  			    	for(var i = 0; i<response.length; i++){
  			    		if(i=='0'){
  			    			 str = str + "<option value='Select Department'> Select Department </option>" ;
  			    		}
  			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
  			    	}
  			    	$('#department').html(str); 
  			 },
  		     error: function(response)
  		     {
  		     }
         });
    	  
    	  $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getDsrSprintSchedularDates.htm",
    		     success: function(response)
    		     {
    		    	$('#datepicker00').val(response);
    			 },
    		     error: function(response)
    		     {
    		     }
           });
     	 $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getDsrSprintSchEndDate.htm",
    		     success: function(response)
    		     {
    		    	$('#datepicker01').val(response);
    			 },
    		     error: function(response)
    		     {
    		     }
           });
});   
     
      function changeSubDept()
     {
    	var e = document.getElementById("department");
    	var department = e.options[e.selectedIndex].value;
    	 $.ajax({
  			 type: "GET",
  			 dataType: 'json',
  		     url: "getDeptToSubDeptList.htm",
  		     data: { department: department },
  		     success: function(response)
  		     {
  		    	  var str = "";
  			    	for(var i = 0; i<response.length; i++){
  			    		if(i=='0'){
  			    			 str = str + "<option value='Select Sub-Department'> Select Sub-Department </option>" ;
  			    		}
  			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
  			    	}
  			    	$('#subDepartment').html(str); 
  			 },
  		     error: function(response)
  		     {
  		     }
         }); 
     } 
      function getEmpReportList()
      {
    	  var startdate = document.getElementById("datepicker00").value;
    	  var enddate = document.getElementById("datepicker01").value;
    	  var datatableColumns = [];
    	  var e = document.getElementById("department");
    	  var department = e.options[e.selectedIndex].value;
    	  var c = document.getElementById("subDepartment");
    	  var subdepartment = c.options[c.selectedIndex].value;
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 			 url : 'getDSRReportData.htm',
 			  data: { startdate: startdate , enddate: enddate , department: department , subdepartment: subdepartment },
 		     success: function(response)
 		     {
 		        var flag = 1;
	            for (i in response) {
	                flag = i;
	                for (var headerIndex = 0; headerIndex < headers.length-1; headerIndex++) {
	                    datatableColumns.push({
	                        "title": headersChild[headerIndex],
	                        "data": dataChild[headerIndex]
	                    });
	                }
	                getEmpDatatable(datatableColumns, response);
	                break;
	            }

	            if (flag === 1)
	                $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
	            $('#loadingImage').hide();
	        },
	        error: function(response) {
	            reloadIfSessionTimeout(response);
	            $('#loadingImage').hide();
	        }
 	    });  
      }

      /* function getAdhocTaskReport()
      {
    	  var startdate = document.getElementById("datepicker00").value;
    	  var enddate = document.getElementById("datepicker01").value;
    	  var datatableColumns = [];
    	  var e = document.getElementById("department");
    	  var department = e.options[e.selectedIndex].value;
    	  var c = document.getElementById("subDepartment");
    	  var subdepartment = c.options[c.selectedIndex].value;
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 			 url : 'getAdhocReportData.htm',
 			  data: { startdate: startdate , enddate: enddate , department: department , subdepartment: subdepartment },
 		     success: function(response)
 		     {
 		        var flag = 1;
	            for (i in response) {
	                flag = i;
	                for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
	                		 datatableColumns.push({
	 	                        "title": headers[headerIndex],
	 	                        "data": data[headerIndex]
	 	                    });
	                }
	                getEmpDatatable(datatableColumns, response);
	                break;
	            }

	            if (flag === 1)
	                $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
	            $('#loadingImage').hide();
	        },
	        error: function(response) {
	            reloadIfSessionTimeout(response);
	            $('#loadingImage').hide();
	        }
 	    });   
      } */
      
      function getEmpReportUpdateRemarkList()
      {
    	  var startdate = document.getElementById("datepicker00").value;
    	  var enddate = document.getElementById("datepicker01").value;
    	  var datatableColumns = [];
    	  var e = document.getElementById("department");
    	  var department = e.options[e.selectedIndex].value;
    	  var c = document.getElementById("subDepartment");
    	  var subdepartment = c.options[c.selectedIndex].value;
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 			 url : 'getDSRReportRemarkData.htm',
 			  data: { startdate: startdate , enddate: enddate , department: department , subdepartment: subdepartment },
 		     success: function(response)
 		     {
 		        var flag = 1;
	            for (i in response) {
	                flag = i;
	                for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
	                    datatableColumns.push({
	                        "title": headers[headerIndex],
	                        "data": data[headerIndex]
	                    });
	                }
	                getEmpUpdateRemakDatatable(datatableColumns, response);
	                break;
	            }

	            if (flag === 1)
	                $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
	            $('#loadingImage').hide();
	        },
	        error: function(response) {
	            reloadIfSessionTimeout(response);
	            $('#loadingImage').hide();
	        }
 	    });  
      }
      
      
      function getUsername(){
    	  
    	  $.ajax({
  			 type: "GET",
  			 dataType: 'text',
  		     url: "getUpdateRemarkAccess.htm",
  		     success: function(response)
  		     { 
				if(response==='Yes'){
  			    	getEmpReportUpdateRemarkList(); 
  			      }
					 else if(response==='No'){
  			    	 getEmpReportList();
  			      }
					 else{
						 getEmpReportList();
					 }
  			 },
  		     error: function(response)
  		     {
  		    	reloadIfSessionTimeout(response);
 	            $('#loadingImage').hide();
  		     }
  	 });	    
}
  
    </script> 
<style>
.error {
	color: red; /* red */
}
 .valid {
    		color:#009900;
		} 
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

#checkboxes {
	display: none;
	border: 1px #dadada solid;
	position: absolute;
	width: 250px;
	height: 108px;
	overflow-y: scroll;
	padding: 5px 8px;
}

#checkboxes input[type=checkbox] {
	width: 15px;
	height: 15px;
	margin-right: 3px;
	margin-top: 0px;
}

#checkboxes label {
	display: block;
}

#checkboxes label:hover, #checkboxes input[type=checkbox]:hover {
	background: transperent !important
}
</style>
<h4 class="pageHeader">Sprint Report</h4>
<form id="masterForm" method="GET" action="./exportSprintReportDataUrl.xls">
<div class="mainpanel">
		<div class="pageheader" id="pageheader2" style="height: 510px;">
			<div class="media">
			<div class="media-body">
			<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker00" name="startdate" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker00').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker01" name="enddate" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker01').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					 <div class="col-3-12 ">
                       Department
                        <div class="input-group">
                            <select class="form-control" name='department' id='department' onchange="changeSubDept();">
                                <option value="" selected>Select Department</option>
                                <c:forEach items="${department}" var="department">
                                    <option value="${department}">${department}</option>
                                </c:forEach>
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
                    
                    <div class="col-3-12 ">
                       Sub-Department
                        <div class="input-group">
                            <select class="form-control" name='subDepartment' id='subDepartment'>
                                <option value="" selected>Select Sub-Department</option>
                                  <c:forEach items="${subDepartment}" var="subDepartment">
                                    <option value="${subDepartment}">${subDepartment}</option>
                                </c:forEach>  
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
				</div>
			
				<div class="media-body">
					<div class="col-8-12" style="margin-top: 2px">
						<br> <input type="button" class="btn btn-primary"
							id="getData" onclick="getUsername();"
							value="GetData">&nbsp;
							  <input type="submit"
								class="btn btn-primary" id="exportdata" value="Export Data">
								<!--  <input type="button" class="btn btn-primary"
							id="getAdhocTask" onclick="getAdhocTaskReport();"
							value="Adhoc Report">&nbsp; -->
						<label style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
					</div>
                   </div>
					  
				</div>
			</div>
			</div>
			<input type="hidden" name="recordID" id="recordID">
			<input type="hidden" name="userName" id="userName">
</div>
	<!-- pageheader3 -->
	<input type="hidden" name="recordID" id="recordID">
</form>
<img id="loadingImage"
	style="position: fixed; top: 50%; left: 50%; display: none;"
	src="../images/loading2.gif">

<div class="contentpanel"
	style="margin-left: 233px; margin-top: -200px;">
	<div id="tableContainer" class="panel panel-primary-head">
		<!-- panel-heading -->
		<table id="exRowTable"
			class="table table-striped table-bordered responsive"></table>
	</div>
	<!-- panel -->
</div>
<!-- contentpanel -->
<div id="myModalSprint" class="modal" role="dialog" data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>	
<div id="myModalDSR" class="modal" role="dialog" data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>	
	
