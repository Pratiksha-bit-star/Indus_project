<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      
     var headers = ["RECORD_ID","DEPARTMENT","SUB_DEPARTMENT","SUPERPROJECT","SPRINT-PROJECT","SPRINT-PROJECT-TYPE","SPRINT-TASK","SPRINT-DETAIL-DISCRIPTION","PRIORITY","STATUS","STATUS_PERCENTAGE","STARTDATE","ENDDATE","DELIVARYDATE","ESTIMATED_HRS","SPENT_HRS","USERNAME"];
     var data    = ["RECORD_ID","DEPARTMENT","SUB_DEPARTMENT","SUPERPROJECT","PROJECT","TYPE","TASK","SUB_TASK","PRIORITY","STATUS","STATUS_PERCENTAGE","STARTDATES","ENDDATES","DELIVARYDATES","ESTIMATED_HRS","SPENT_HRS","USERNAME"];
      $(document).ready(function() {
    	  
    	  $("#masterForm").validate({
    	        errorClass: "error",
    	        rules: {
    	        	subDepartment: {
    	                required: true,
    	            },
    	            project: {
    	                required: true,
    	            },
    	            type: {
    	                required: true,
    	            },
    	            task: {
    	                required: true,
    	                notAllowApostrophes:true
    	            },
    	            subTask : {
    			    	required: true,
    			    	minlength : 2,
    			    	maxlength :500,
    			    	isEndWithSpace : true,
    			        ckeckSpace : true
    				},
    	            priority:{
    	            		required: true,
    	            	},
    	            	estimatedHrs:{
    	            		required: true,
    	            	},
    	            	spentHrs:{
    	            		required: true,
    	            	},
    	            	status:{
    	            		required: true,
    	            	},
    	            	statusPercent:{
    	            		required: true,
    	            	}
    	            
    	        },
    	        messages: {
    	        	subDepartment: {
    	                required: "Please Select Sub Department"
    	            },
    	            project: {
    	                required: "Please Select Project"
    	            },
    	            type: {
    	                required: "Please Select Project Type"
    	            },
    	            task:{
     	                required: "Please Select Task",
     	                notAllowApostrophes: "Please Remove Apostrophes ex: Competitor's like Competitors"
     				},
    	            subTask: {
    	                required: "Please Enter Sub Task",
    	            },
    	            priority: {
    	                required: "Please Select Priority"
    	            },
    	            estimatedHrs: {
    	                required: "Please Select Estimated Hrs"
    	            },
    	            spentHrs: {
    	                required: "Please Select Spent Hrs"
    	            },
    	            status: {
    	                required: "Please Select Status"
    	            },
    	            statusPercent: {
    	                required: "Please Select Status% "
    	            }
    	        },
    	        highlight: function(element, errorClass) {}
    	    });
    	  
    	 var dateFormat = 'M dd,yy';
      	/*  $("#datepicker00").datepicker({
        	      maxDate: '0',
        	      minDate: '0',
        	      dateFormat: 'M dd,yy',
        	      onSelect: function(datetext)
        	      {
        	  	  	 	var date = $.datepicker.parseDate(dateFormat, datetext)
               	 		var today = date.setDate(date.getDate());
               	 		$datepicker01.prop('disabled', false).datepicker( "option", "minDate", new Date(today));
               	 		$datepicker02.prop('disabled', false).datepicker( "option", "minDate", new Date(today));

        	      }
        	   }).datepicker('setDate', new Date()); 
      	 var $datepicker01 = $("#datepicker01").datepicker({
      		      minDate: '0',
        	      dateFormat: 'M dd,yy',
        	      onSelect: function(datetext)
        	      {
        	    	  	 var date = $.datepicker.parseDate(dateFormat, datetext)
                    	 var today = date.setDate(date.getDate());
                    	 $datepicker02.prop('disabled', false).datepicker( "option", "minDate", new Date(today));
        	      }
        	   }).datepicker('setDate', new Date());
      	 
      	 var $datepicker02 = $("#datepicker02").datepicker({
      		 	  minDate: '0',
        	      dateFormat: 'M dd,yy',
        	      onSelect: function(datetext)
        	      {
        	    	 	 var date = $.datepicker.parseDate(dateFormat, datetext)
                    	 var today = date.setDate(date.getDate());
                    	 $datepicker01.prop('disabled', false).datepicker( "option", "minDate", new Date(today));
        	      }
        	   }).datepicker('setDate', new Date()); */
        	   
        	   jQuery('#datepicker00').datepicker({dateFormat: 'M dd,yy'});
          	  jQuery('#datepicker01').datepicker({dateFormat: 'M dd,yy'});
          	  jQuery('#datepicker02').datepicker({dateFormat: 'M dd,yy'});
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
    	 var flag = 0;
         $('#checkedValue').val(flag);
    	 loadDataIntoMasterTable('getOnloadEmployeeList','IHP_EMP_DSR_MST');
    	 
    	 $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getDsrSprintSchEndDate.htm",
		     success: function(response)
		     {
		    	    var sprintenddate= response;
		    	    var d = (new Date()).toString().split(' ').splice(1,3).join(' ');
		    	    var f = (new Date()).toString().split(' ').splice(1,1).join(' ');
		    	    var e = d.toString().split(' ').splice(1,3).join(', '); 
				    var g=f+ " ";
	    	    	var res = g.concat(e);
	    	    	
		    	    if (sprintenddate < res) {
		    	    	alert ("Sprint closed");
		    	    	$("#BtnId :input").prop("disabled", true);
		    	     }
		    	    if (sprintenddate > todaycheck) {
		    	    	$("#BtnId :submit").prop("disabled", false);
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
		 },
	     error: function(response)
	     {
	     }
       });
         
         $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getSprintProjectList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Project </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#project').html(str); 
 			 },
 		     error: function(response)
 		     {
 		     }
        });
         
         $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getSprintTaskList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Task </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#task').html(str); 
 			 },
 		     error: function(response)
 		     {
 		     }
        }); 
         
    
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getEmployeeDSRTypeList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Type </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#type').html(str); 
 			    //	$('#adhoctype').html(str); 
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
 			    	$('#statusPercent').html(str);
 			    //	$('#adhocstatusPercent').html(str);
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
  		     url: "getSubDeptList.htm",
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
  			    //	$('#adhocsubDepartment').html(str); 
  			 },
  		     error: function(response)
  		     {
  		     }
         }); 
     } 
     
      function getTaskFromSprint()
      {
    	  var e = document.getElementById("superproject");
        	var superproject = e.options[e.selectedIndex].value;
        	
    	var e = document.getElementById("project");
      	var project = e.options[e.selectedIndex].value;
      	 $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getProjectToSprintTask.htm",
    		     data: { project: project, superproject:superproject },
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select Task </option>" ;
    			    		}
    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
    			    	}
    			    	$('#task').html(str); 
    			 },
    		     error: function(response)
    		     {
    		     }
           });   
      }
      function getOpenProjects()
      {
    	    $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getAllOpenProjectList.htm",
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select Project </option>" ;
    			    		}
    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
    			    	}
    			    //	$('#adhocproject').html(str); 
    			 },
    		     error: function(response)
    		     {
    		     }
           });
      }
     
      
      function getProjectFromSprint()
      {
    	var e = document.getElementById("subDepartment");
      	var subDepartment = e.options[e.selectedIndex].value;
      	
      	var e = document.getElementById("superproject");
      	var superproject = e.options[e.selectedIndex].value;
      	$.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getProjectFromSprint.htm",
    		     data: { subDepartment: subDepartment ,
    		    	 superproject : superproject},
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select Project </option>" ;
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
      
      function getSuperProjectFromSprint()
      {
    	  var e = document.getElementById("subDepartment");
      	var subDepartment = e.options[e.selectedIndex].value;
      	 $.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getSuperProjectFromSprint.htm",
    		     data: { subDepartment: subDepartment },
    		     success: function(response)
    		     {
    		    	  var str = "";
    			    	for(var i = 0; i<response.length; i++){
    			    		if(i=='0'){
    			    			 str = str + "<option value=''> Select superproject </option>" ;
    			    		}
    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
    			    	}
    			    	$('#superproject').html(str); 
    			 },
    		     error: function(response)
    		     {
    		     }
           });   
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
<h4 class="pageHeader">DSR</h4>
<form id="masterForm" method="GET">
	<div class="mainpanel">
		<form id="masterForm" method="GET">
			<div class="pageheader" id="pageheader2" style="height: 580px;">
				<div class="media">
					<input type="hidden" name="checkedValue" id="checkedValue">
				<!-- 	<div align="right">
						<input type="checkbox" name="adhocTask" id="adhocTask"
							value="Adhoc Task" onclick="getAdhocValue();"> Adhoc Task<br>
					</div> -->
					<div id="uncheck">
						<div class="media-body">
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
										id='subDepartment' onchange="getSuperProjectFromSprint();" required>
										<option value="">Select Sub-Department</option>
										<c:forEach items="${subDepartment}" var="subDepartment">
											<option value="${subDepartment}">${subDepartment}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 ">
								Sprint-SuperProject
								<div class="input-group">
									<select class="form-control" name='superproject' id='superproject'
										onchange="getProjectFromSprint();" required>
										<option value="">--Select--</option>
										<c:forEach items="${superproject}" var="superproject">
											<option value="${superproject}">${superproject}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>
							
						</div>
						<div class="media-body">
							<div class="col-3-12 ">
								Start Date
								<div class="input-group">
									<input type="text" class="form-control"
										placeholder="mm/dd/yyyy" id="datepicker00" name="startdate"
										required /> <span class="input-group-addon"> <a
										href="#"
										onclick="$('#datepicker00').datepicker('show'); return false">
											<i class="glyphicon glyphicon-calendar"></i>
									</a>
									</span>
								</div>
							</div>
							<div class="col-3-12 ">
								End Date
								<div class="input-group">
									<input type="text" class="form-control"
										placeholder="mm/dd/yyyy" id="datepicker01" name="enddate"
										required /> <span class="input-group-addon"> <a
										href="#"
										onclick="$('#datepicker01').datepicker('show'); return false">
											<i class="glyphicon glyphicon-calendar"></i>
									</a>
									</span>
								</div>
							</div>
							<div class="col-3-12 ">
								Delivery Date
								<div class="input-group">
									<input type="text" class="form-control"
										placeholder="mm/dd/yyyy" id="datepicker02" name="deliveryDate"
										required /> <span class="input-group-addon"> <a
										href="#"
										onclick="$('#datepicker02').datepicker('show'); return false">
											<i class="glyphicon glyphicon-calendar"></i>
									</a>
									</span>
								</div>
							</div>
							<div class="col-3-12 ">
								Sprint-Project
								<div class="input-group">
									<select class="form-control" name='project' id='project'
										onchange="getTaskFromSprint();" required>
										<option value="">--Select--</option>
										<c:forEach items="${project}" var="project">
											<option value="${project}">${project}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>
						</div>
						<div class="media-body">

							<div class="col-3-12 ">
								Sprint-Project-Type
								<div class="input-group">
									<select class="form-control" name='type' id='type' required>
										<option value="">--Select--</option>
										<c:forEach items="${type}" var="type">
											<option value="${type}">${type}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 ">
								Sprint-Task
								<div class="input-group">
									<select class="form-control" name='task' id='task' required>
										<option value="" selected>Select Task</option>
										<c:forEach items="${task}" var="task">
											<option value="${task}">${task}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>

							<div class="col-3-12 ">
								Detail Sprint-Task Description
								<div class="input-group">
									<input id="subTask" type="text" class="form-control"
										placeholder="Enter Task" name="subTask" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 ">
								Priority
								<div class="input-group">
									<select class="form-control" name='priority' id='priority'
										required>
										<option value="">Select Priority</option>
										<option value="P0">P0</option>
										<option value="P1">P1</option>
										<option value="P2">P2</option>
										<option value="P3">P3</option>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>

						</div>
						<div class="media-body">
							<div class="col-3-12 ">
								Estimated Hrs
								<div class="input-group">
									<select class="form-control" name='estimatedHrs'
										id='estimatedHrs' required>
										<option value="">Select Estimates Hrs</option>
										<option value="0.15">00:15</option>
										<option value="0.30">00:30</option>
										<option value="0.45">00:45</option>
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
										<option value="5">5</option>
										<option value="6">6</option>
										<option value="7">7</option>
										<option value="8">8</option>
									</select><span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 ">
								Spent Hrs
								<div class="input-group">
									<select class="form-control" name='spentHrs' id='spentHrs'
										required>
										<option value="">Select Spent Hrs</option>
										<option value="0.15">00:15</option>
										<option value="0.30">00:30</option>
										<option value="0.45">00:45</option>
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
										<option value="5">5</option>
										<option value="6">6</option>
										<option value="7">7</option>
										<option value="8">8</option>
									</select><span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 " style="width: 25%">
								Status
								<div class="input-group">
									<select class="form-control" name='status' id='status' required>
										<option value="">Select Status</option>
										<option value="Completed">Completed</option>
										<option value="Pending">Pending</option>
										<option value="Hold">Hold</option>
										<option value="Park">Park</option>
									</select><span class="input-group-addon"></span>
								</div>
							</div>
							<div class="col-3-12 ">
								Status %
								<div class="input-group">
									<select class="form-control" name='statusPercent'
										id='statusPercent' required>
										<option value="">--Select--</option>
										<c:forEach items="${statusPercent}" var="statusPercent">
											<option value="${statusPercent}">${statusPercent}</option>
										</c:forEach>
									</select> <span class="input-group-addon"></span>
								</div>
							</div>
						</div>
					</div>
					<div class="media-body">
						<div class="col-3-12" style="margin-top: 2px" id= BtnId>
							<br> <input type="submit" class="btn btn-primary"
								id="updateRecord"
								onclick="sendAction('getOnloadEmployeeList.htm','update')"
								value="Update">&nbsp; <input style="margin-left: 13px;"
								type="submit" class="btn btn-primary" id="insertRecord"
								onclick="sendAction('getOnloadEmployeeList.htm','insert')"
								value="Insert"> <label
								style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
						</div>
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


