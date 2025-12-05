<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["RECORD_ID","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","PRIORITY","STARTDATE","DELIVARYDATE","ENDDATE","ESTIMATED_HRS","SPENT_HRS","STATUS","STATUS_PERCENTAGE","ASSIGNTO","REMARK","DEPENDENCIES"];
     var data = ["RECORD_ID","SUPERPROJECT","SUB_DEPARTMENT","PROJECT","TASK","PRIORITY","STARTDATES","DELIVARYDATES","ENDDATES","ESTIMATED_HRS","SPENT_HRS","STATUS","STATUS_PERCENTAGE","ASSIGNTO","REMARK","DEPENDENCIES"];
      $(document).ready(function() {            	    
         	  jQuery('#datepicker00').datepicker({dateFormat: 'M dd,yy'});
             	  jQuery('#datepicker01').datepicker({dateFormat: 'M dd,yy'});
             	  jQuery('#datepicker02').datepicker({dateFormat: 'M dd,yy'}); 
    	 
    	  $("#masterForm").validate({
	  			
    		  errorClass: "error",
    		  rules: {
	  				    department : {
	    					 required: true,
	    			    },
	    			    subDepartment : {
	    			    	required: true,
	    			    },
	    			    assignTo : {
	    			    	required: true,
	    			    },
	    			    superproject : {
	    			    	required: true,
	    			    },
	    			    project : {
	    			    	required: true,
	    				},
	    				type : {
	    			    	required: true,
	    				},
	    				task : {
	    			    	required: true,
	    			    	minlength : 2,
	    			    	maxlength :300,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true,
	    			        notAllowApostrophes: true
	    				},
	    				subTask : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    				},
	    				priority : {
	    			    	required: true,
	    				},
	    				estimatedHrs : {
	    			    	required: true,
	    				}
	    			},
	    			messages: {
	    				department: "Please Enter Department",
	    				subDepartment: "Please Select Sub-Department",
	    				assignTo: "Please Select Assign To",
	    				superproject: "Please Select Super Project",
	    				project: "Please Select Project",
	    				type: "Please Enter Type",
	    				task:{ required: "Please Enter Task",
	     	                notAllowApostrophes: "Please Remove Apostrophes ex: Competitor's like Competitors"},
	    				subTask: { required: "Please Enter Sub Task"},
	    				priority:{required: "Please Select Priority"},
	    				estimatedHrs: "Please Enter Estimated Hrs",
	    			},
	    			 highlight: function(element, errorClass) {}
    	      });
    	  
    	 loadDataIntoMasterTable('getSprintDetailList','IHP_EMP_SPRINT_MST');
    	 
    	 $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getOnloadFreeze.htm",
		     success: function(response)
		     {
		    	 var myJSON = JSON.stringify(response);
		    	if(myJSON=='0')
		    		{
		    		 $("#masterForm :input").prop("disabled", false);
		    		 $("#tableContainer :input").prop("disabled", false);
		    		}
		    	else{
		    		 $("#masterForm :input").prop("disabled", true);
		    		 $("#tableContainer :input").prop("disabled", true);
		    	}
			 },
		     error: function(response)
		     {
		     }
   });
    	 
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getEmployeeDSRDeptList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	$("#department").val(response); 
 			    	changeSubDept(response);
 			    	getDeprEmpList(response);
 			 },
 		     error: function(response)
 		     {
 		     }
        });
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getSuperProjectList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Super-Project </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#superproject').html(str); 
 			 },
 		     error: function(response)
 		     {
 		     }
        });
        
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getEmployeeDSRStatusPerList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Status % </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	
 			    	$('#statusPercent1').attr('disabled', true);
 			        $('#status1').attr('disabled', true); 			        
 			 },
 		     error: function(response)
 		     {
 		     }
        });
    	 
    var datepicker00 =	 $.ajax({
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
   		    	$('#datepicker02').val(response);
   			 },
   		     error: function(response)
   		     {
   		     }
          });
 
});   
      function changeSubDept(dept)
      {
     	var department = dept;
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
   			    			 str = str + "<option value=''> Select Sub-Department </option>" ;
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
      
      function getDeprEmpList(dept)
      {
       	var department = dept;
       	 $.ajax({
     			 type: "GET",
     			 dataType: 'json',
     		     url: "getDeptToEmpList.htm",
     		     data: { department: department },
     		     success: function(response)
     		     {
     		    	  var str = "";
     			    	for(var i = 0; i<response.length; i++){
     			    		if(i=='0'){
     			    			 str = str + "<option value=''> Select AssignTo </option>" ;
     			    		}
     			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
     			    	}
     			    	$('#assignTo').html(str); 
     			 },
     		     error: function(response)
     		     {
     		     }
            });  
      }
     

      function statusChange() {
    	var estimatedHrs = document.getElementById("estimatedHrs").value;
        var spentHrs = document.getElementById("spentHrs").value;
       /*  $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getSprintStatusReport.htm",
		     success: function(response)
		     {
		    	  var str = "";
			    	for(var i = 0; i<response.length; i++){
			    		var status = response[i].STATUS;
			    		alert("status========"+status)
			    	}
			 },
		     error: function(response)
		     {
		     }
       });   */
        
        
       var status = estimatedHrs / spentHrs * 100;
       if(status>=100){
    	   $('#status').val("Completed");
    		 $('#statusPercent').val("100");
    			$("#hiddenStatus").val("Completed"); 
    			$("#hiddenStatusPercent").val("100");
       }
       else{
    	   var per = Math.floor(status);
    	   $('#status').val("Pending");
    	   $("#hiddenStatus").val("Pending"); 
    	   var str = "";
    		str = str + "<option value='" + per + "'>" + per + "</option>" ;
    	   $('#statusPercent').html(str);
    	   $("#hiddenStatusPercent").val(str);
       }
      }
      
      function getProjectList()
      {
    	  var e = document.getElementById("superproject");
      	var superproject = e.options[e.selectedIndex].value;
      	 $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getSuperProToProjectList.htm",
    		     data: { superproject: superproject },
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select Sprint-Project </option>" ;
    			    		}
    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
    			    	}
    			    	$('#project').html(str); 
    			 },
    		     error: function(response)
    		     {
    		     }
           });   
      }
      
      function getMemberList()
      {
    	  var e = document.getElementById("subDepartment");
      	var subDepartment = e.options[e.selectedIndex].value;
      	 $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getSubdeptToMemberList.htm",
    		     data: { subDepartment: subDepartment },
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select AssignTo </option>" ;
    			    		}
    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
    			    	}
    			    	$('#assignTo').html(str); 
    			 },
    		     error: function(response)
    		     {
    		     }
           });   
      }
      
      function isNumber(evt) {
    	    evt = (evt) ? evt : window.event;
    	    var charCode = (evt.which) ? evt.which : evt.keyCode;
    	    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
    	        return false;
    	    }
    	    return true;
    	}
      
    </script>
<style>
.error {
	color: red; /* red */
}
/* .valid {
    		color:#009900;
		} */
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
<h4 class="pageHeader">Sprint Master</h4>
<form id="masterForm" method="GET">
	<div class="mainpanel">
		<form id="masterForm" method="GET">
			<div class="pageheader" id="pageheader2" style="height: 510px;">
				<div class="media">
					<div class="media-body">
						<input type="hidden" name="hiddenStatus" id="hiddenStatus">
						<input type="hidden" name="hiddenStatusPercent"
							id="hiddenStatusPercent">
						<div class="col-3-12 " style="display: none;">
							Department
							<div class="input-group">
								<input id="department" type="text" class="form-control"
									placeholder="Enter department" name="department"
									maxlength="200" /><span class="input-group-addon"></span>
							</div>
						</div>

						<div class="col-3-12 ">
							Sub-Department
							<div class="input-group">
								<select class="form-control" name='subDepartment'
									id='subDepartment' onchange="getMemberList();" required>
									<option value="" selected>Select Sub-Department</option>
									<c:forEach items="${subDepartment}" var="subDepartment">
										<option value="${subDepartment}">${subDepartment}</option>
									</c:forEach>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							AssignTo
							<div class="input-group">
								<select class="form-control" name='assignTo' id='assignTo' required>
									<option value="" selected>Select AssignTo</option>
									<c:forEach items="${subDepartment}" var="assignTo">
										<option value="${subDepartment}">${subDepartment}</option>
									</c:forEach>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Super Project
							<div class="input-group">
								<select class="form-control" name='superproject'
									id='superproject' onchange="getProjectList();" required>
									<option value="" selected>Select Super-Project</option>
									<c:forEach items="${superproject}" var="superproject">
										<option value="${superproject}">${department}</option>
									</c:forEach>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
					</div>
					<div class="media-body">
						<div class="col-3-12 ">
							Start Date
							<div class="input-group">
								<input type="text" class="form-control" placeholder="mm/dd/yyyy"
									id="datepicker00" name="startdate" required readonly /> <span
									class="input-group-addon"> <a href="#"
									onclick="$('#datepicker00').datepicker('show'); return false">
										<i class="glyphicon glyphicon-calendar"></i>
								</a>
								</span>
							</div>
						</div>
						<div class="col-3-12 ">
							End Date
							<div class="input-group">
								<input type="text" class="form-control" placeholder="mm/dd/yyyy"
									id="datepicker01" name="enddate" required readonly/> <span
									class="input-group-addon"> <a href="#"
									onclick="$('#datepicker01').datepicker('show'); return false">
										<i class="glyphicon glyphicon-calendar"></i>
								</a>
								</span>
							</div>
						</div>
						<div class="col-3-12 ">
							Delivery Date
							<div class="input-group">
								<input type="text" class="form-control" placeholder="mm/dd/yyyy"
									id="datepicker02" name="deliveryDate" required /> <span
									class="input-group-addon"> <a href="#"
									onclick="$('#datepicker02').datepicker('show'); return false">
										<i class="glyphicon glyphicon-calendar"></i>
								</a>
								</span>
							</div>
						</div>
						<input type='hidden' id='txtDate' />
						<div class="col-3-12 ">
							Sprint-Project
							<div class="input-group">
								<select class="form-control" name='project' id='project' required>
									<option value="" selected>--Select--</option>
									<c:forEach items="${project}" var="project">
										<option value="${project}">${project}</option>
									</c:forEach>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
					</div>
					<div class="media-body">
						<div class="col-3-12 ">
							Task
							<div class="input-group">
								<input id="task" type="text" class="form-control"
									placeholder="Enter Task" name="task" maxlength="200" required /><span
									class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Priority
							<div class="input-group">
								<select class="form-control" name='priority' id='priority' required>
									<option value="">Select Priority</option>
									<option value="P0">P0</option>
									<option value="P1">P1</option>
									<option value="P2">P2</option>
									<option value="P3">P3</option>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Estimated Hrs
							<div class="input-group">
								<input id="estimatedHrs" type="text" class="form-control"
									placeholder="Enter Estimated Hrs" name="estimatedHrs"
									maxlength="3" onkeypress="return isNumber(event)" required /><span
									class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Spent Hrs
							<div class="input-group">
								<input id="spentHrs" type="text" class="form-control"
									placeholder="Enter Spent Hrs" name="spentHrs" maxlength="3"
									onBlur="statusChange();" readonly /><span
									class="input-group-addon"></span>
							</div>
						</div>

					</div>
					<div class="media-body">
						<div class="col-3-12 " style="width: 25%">
							Status
							<div class="input-group">
								<select class="form-control" name='status1' id='status1' disabled>
									<option value="Pending" selected>Select Status</option>
									<option value="Completed">Completed</option>
									<option value="Hold">Hold</option>
									<option value="Park">Park</option>
									<option value="Pending">Pending</option>
								</select><span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Status %
							<div class="input-group">
								<select class="form-control" name='statusPercent1'
									id='statusPercent1' disabled>
									<option value="" selected>--Select--</option>
									<c:forEach items="${statusPercent}" var="statusPercent">
										<option value="${statusPercent}">${statusPercent}</option>
									</c:forEach>
								</select> <span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Remark
							<div class="input-group">
								<input id="remark" type="text" class="form-control"
									placeholder="Enter Remark" name="remark" maxlength="200" /><span
									class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12 ">
							Dependencies
							<div class="input-group">
								<input id="dependencies" type="text" class="form-control"
									placeholder="Enter Dependencies" name="dependencies"
									maxlength="200" /><span class="input-group-addon"></span>
							</div>
						</div>

					</div>
					<div class="media-body">
						<br> <input type="button" class="btn btn-primary"
							id="updateRecord"
							onclick="sendAction('getSprintDetailList.htm','update')"
							value="Update">&nbsp; <input style="margin-left: 13px;"
							type="button" class="btn btn-primary" id="insertRecord"
							onclick="sendAction('getSprintDetailList.htm','insert')"
							value="Insert">&nbsp; <input style="margin-left: 13px;"
							type="button" class="btn btn-primary" id="deleteRecord"
							onclick="sendAction('getSprintDetailList.htm','delete')"
							value="Cancel">
						 <label
							style="width: 128px; margin-left: 169px;" id="actionInfo"></label>

					</div>
				</div>
			</div>
			<input type="hidden" name="recordID" id="recordID">
		</form>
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


