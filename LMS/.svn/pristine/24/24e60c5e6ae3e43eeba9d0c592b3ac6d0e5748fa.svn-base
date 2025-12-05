<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
 <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      
   var headers = ["RECORD_ID","SUPER_PROJECT","PROJECT","PROJECT_TYPE","DEPARTMENT","SUB_DEPARTMENT","UPDATED_BY","ENABLE"];
     var data    = ["recordID","SUPER_PROJECT","PROJECT","PROJECT_TYPE","DEPARTMENT","SUB_DEPARTMENT","UPDATED_BY","ENABLE"];
      $(document).ready(function() {
    	  
    	  $("#masterForm").validate({
    	        errorClass: "error",
    	        rules: {
    	        	SUPER_PROJECT: {
    	                required: true,
    	                minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    	            },
    	            PROJECT: {
    	                required: true,
    	                minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    	            },
    	            PROJECT_TYPE: {
    	                required: true,
    	                minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    	            },
    	            DEPARTMENT: {
    	                required: true, 
    	                minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    	            },
    	            SUB_DEPARTMENT : {
    			    	required: true,
    			    	minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    				}
    	          /*   UPDATED_BY : {
    	                required: true,
    	                minlength: 2,
			             maxlength: 25,
			             stringWithspace: true,
			             isEndWithSpace: true,
			             ckeckSpace: true
    	            } */
    	            
    	        },
    	        messages: {
    	        	SUPER_PROJECT: {
    	                required: "Please Select Super Project"
    	            },
    	            PROJECT: {
    	                required: "Please Select Project"
    	            },
    	            PROJECT_TYPE: {
    	                required: "Please Select Project Type"
    	            },
    	            DEPARTMENT:{
     	                required: "Please Select Department",
     	                },
     				SUB_DEPARTMENT: {
    	                required: "Please Enter Sub Department",
    	            }
     	            /* UPDATED_BY: {
       	                required: "Please Enter Updated By",
       	            } */
    	        },
    	        highlight: function(element, errorClass) {}
    	    });

    		 loadDataIntoMasterTable('getSuperProjectAndProjectTab','IHP_EMP_DSR_PROJECT_MST');
        	 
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
<h4 class="pageHeader">DSR SuperProject and Project</h4>
<form id="masterForm" method="GET" action="./exporthistory.xls">
<div class="mainpanel">
	<form id="masterForm" method="GET" action="./exporthistory.xls">
		<div class="pageheader" id="pageheader2" style="height: 510px;">
			<div class="media" id="dsrOpenClose">
				<div class="media-body">
						
							<div class="col-3-12 ">
								SUPER PROJECT
								<div class="input-group">
									<input id="SUPER_PROJECT" type="text" class="form-control"
										placeholder="Enter Super Project" name="SUPER_PROJECT" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>	
						
							<div class="col-3-12 ">
								PROJECT
								<div class="input-group">
									<input id="PROJECT" type="text" class="form-control"
										placeholder="Enter Project" name="PROJECT" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>
							
								<div class="col-3-12 ">
								PROJECT TYPE
								<div class="input-group">
									<input id="PROJECT_TYPE" type="text" class="form-control"
										placeholder="Enter Project Type" name="PROJECT_TYPE" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>		
							
							<!-- <div class="col-3-12 ">
								UPDATED_BY
								<div class="input-group">
									<input id="UPDATED_BY" type="text" class="form-control"
										placeholder="Enter Updated By" name="UPDATED_BY" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div> -->
																							
						</div><br />						
						
						<div class="media-body">
							<div class="col-3-12 ">
								DEPARTMENT
								<div class="input-group">
									<input id="DEPARTMENT" type="text" class="form-control"
										placeholder="Enter Department" name="DEPARTMENT" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>					
																		                    
                    <div class="col-3-12 ">
								SUB DEPARTMENT
								<div class="input-group">
									<input id="SUB_DEPARTMENT" type="text" class="form-control"
										placeholder="Enter Sub Department" name="SUB_DEPARTMENT" maxlength="500"
										required /><span class="input-group-addon"></span>
								</div>
							</div>
							
							<div class="col-3-12 ">ENABLE<div class="input-group">
                  				 <select class="form-control" name="ENABLE" id="ENABLE">   
                    				  <option value="0" selected>false</option> 	      
                     				  <option value="1">true</option>
                 				 </select><span class="input-group-addon"></span>
                			</div></div>		                 													
						</div>
					</div><br />
				<div class="media-body">
					<div class="col-1-12 " id="insertBtnId">
                    	<input type="button" class="btn btn-primary"
							id="updateRecord" onclick="sendAction('getSuperProjectAndProjectTab.htm','update')"
							value="Update">
					</div>
					<div class="col-1-12 " id="updateBtnId">
						 <input style="margin-left: 13px;"
							type="button" class="btn btn-primary" id="insertRecord"
							onclick="sendAction('getSuperProjectAndProjectTab.htm','insert')" value="Insert">
					</div>		
						<label style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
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


