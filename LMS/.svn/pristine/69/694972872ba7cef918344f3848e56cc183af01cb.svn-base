<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
 <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      
     var headers = ["RECORD_ID","DEPARTMENT","STARTDATE","ENDDATE"];
     var data    = ["RECORD_ID","DEPARTMENT","STARTDATES","ENDDATES"];
      $(document).ready(function() {
    	  jQuery('#datepicker00').datepicker({dateFormat: 'M dd,yy'});
    	  jQuery('#datepicker01').datepicker({dateFormat: 'M dd,yy'});
    	  
    	  $("#masterForm").validate({
    		  errorClass: "error",
	  			rules: {
	  				 errorClass: "error",
	  				    department : {
	    					 required: true,
	    			    },
	    			    datepicker00: {
	    			    	required: true,
	    			    },
	    			    datepicker01: {
	    			    	required: true,
	    			    }
	    			},
	    			messages: {
	    				department: "Please Select department",
	    				datepicker00: "Please Select start date",
	    				datepicker01: "Please Select end date"
	    			},
	    			 highlight: function(element, errorClass) {}

    	      });
    	 loadDataIntoMasterTable('getSprintSchedular','IHP_EMP_SPRINT_SCHEDULAR');
    	 
    	   $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getOnloadFreeze.htm",
		     success: function(response)
		     {
		    	 var myJSON = JSON.stringify(response);
		    	if(myJSON=='0')
		    		{
		    		 $( "#freeze").prop('checked', false);
		    		 $("#labelId :input").prop("disabled", false);
			    	 $("#insertBtnId :input").prop("disabled", false);
			    	 $("#updateBtnId :input").prop("disabled", false);
			    	 $("#tableContainer :input").prop("disabled", false);
		    		}
		    	else{
		    		 $( "#freeze").prop('checked', true);
		    		 $("#labelId :input").prop("disabled", true);
			    	 $("#insertBtnId :input").prop("disabled", true);
			    	 $("#updateBtnId :input").prop("disabled", true);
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
		     url: "getOnloadClose.htm",
		     success: function(response)
		     {
		    	 var myJSON = JSON.stringify(response);
		    	if(myJSON=='0')
		    		{
		    		 $( "#closeDsr").prop('checked', false);
		    		 $("#labelId :input").prop("disabled", false);
			    	 $("#insertBtnId :input").prop("disabled", false);
			    	 $("#updateBtnId :input").prop("disabled", false);
			    	 $("#tableContainer :input").prop("disabled", false);
		    		}
		    	else{
		    		 document.getElementById("freeze").disabled = true;
		    		 $( "#closeDsr").prop('checked', true);
		    		 $("#labelId :input").prop("disabled", true);
			    	 $("#insertBtnId :input").prop("disabled", true);
			    	 $("#updateBtnId :input").prop("disabled", true);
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
 		     url: "getSChedularDSRDeptList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value=''> Select Department </option>" ;
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#department').html(str); 
 			 },
 		     error: function(response)
 		     {
 		     }
        });
});   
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
input.largerCheckbox {
    height: 20px;
    width: 20px;
    margin-left: 16px;
}
label.largerLabel {
    font-size: 16px;
}
</style>
<h4 class="pageHeader">Sprint Schedular</h4>
<form id="masterForm" method="GET" action="./exporthistory.xls">
<div class="mainpanel">
	<form id="masterForm" method="GET" action="./exporthistory.xls">
		<div class="pageheader" id="pageheader2" style="height: 510px;">
			<div class="media" id="dsrOpenClose">
				<div class="media-body" id="labelId">
				<div class="col-3-12 ">
                       Department
                       <div class="input-group">
                            <select class="form-control" name='department' id='department' required>
                                <option value="" selected>Select Department</option>
                                <c:forEach items="${department}" var="department">
                                    <option value="${department}">${department}</option>
                                </c:forEach>
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker00" name="startdate" required /> 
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
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker01" name="enddate" required /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker01').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
				</div><br />
				<div class="media-body">
					<div class="col-1-12 " id="insertBtnId">
                    	<input type="button" class="btn btn-primary"
							id="updateRecord" onclick="sendAction('getSprintSchedular.htm','update')"
							value="Update">
					</div>
					<div class="col-1-12 " id="updateBtnId">
						 <input style="margin-left: 13px;"
							type="button" class="btn btn-primary" id="insertRecord"
							onclick="sendAction('getSprintSchedular.htm','insert')" value="Insert">
					</div>
					<div class="col-1-12 ">
						<input type="checkbox" id="freeze" name="freeze" value="Freeze" class="largerCheckbox" onclick="freezeOnclick();"> <label class="largerLabel">Freeze</label>
					</div>
					<div class="col-1-12 closeBtn">
						<input type="checkbox" id="closeDsr" name="closeDsr" value="Close" class="largerCheckbox" onclick="closeOnclick();"> <label class="largerLabel">Close</label>
					</div>		
						<label style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
				</div>
			</div>
			</div>
			<input type="hidden" name="recordID" id="recordID">
			<input type="hidden" name="freezeCount" id="freezeCount">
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


