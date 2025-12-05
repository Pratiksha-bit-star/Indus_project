<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script type="text/javascript">

 var headers =  ["Record ID", "TREATMENT", "PROCEDURE_URL", "ENABLE","DEPARTMENT",
			    "PROCEDURE_DETAILS", "PRIORITY", "SHORT_PROCE_DESC"];
	var data = ["RECORD_ID","TREATMENT", "PROCEDURE_URL", "ENABLE","DEPARTMENT",
			    "PROCEDURE_DETAILS", "PRIORITY", "SHORT_PROCE_DESC"];


$(document).ready(function(){
//	document.getElementById('tableView').style.display = 'block';


$("#excelFormm").validate({
	errorClass : "error",
	rules : {
		TREATMENT : {
			required : true,
		},
		PROCEDURE_URL : {
			required : true,
		}
	
	},
	 messages: {
		 TREATMENT : "Please enter the name",
		 PROCEDURE_URL : "Please enter the Procedure Url"
				  }
});
		loadMVTDataIntoMasterTable('getCostMastersUpdate.htm', 'IHP_MT_COST_MASTER1');
});
function fileSubmit(){

	var objErrDiv = document.getElementById('divUploadCheckError');
	
	 objErrDiv.innerHTML=''; 
	if($('#excelFilee').val()=='' |  $('#sourcee').val()=='')
	{
        objErrDiv.innerHTML= 'Please select Excel file & Source!';
        objErrDiv.style.visibility='visible';
	}
	else
	{
		 $('#loadingImage').show();
		//objErrDiv.style.visibility='hidden';
		var form = new FormData(document.getElementById('excelFormm'));
	  	$.ajax({
	  	url: 'importMvtData.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    { 
	  	  $('#loadingImage').hide();
		  objErrDiv.innerHTML = response;
		  //removeFile.replaceWith(removeFile.val('').clone(true));
		  $("#excelFilee").val('');
		  $('#sourcee').prop('selectedIndex',0);
	    },
	    error: function() 
	    {
	       $('#loadingImage').hide();
	       objErrDiv.innerHTML= 'Error occured while importing excel please check excel format';
	       $("#excelFilee").val('');
		   $('#sourcee').prop('selectedIndex',0);
	    }
	  });
	}
}
function checkType(Type)
{
	if(Type.value=='Browse' || Type=='Browse')
	{
	document.getElementById("excelFormm").reset();
	
	javascript:location.reload(true);
	
	}
	else if(Type.value=='Import' || Type=='Import')
	{
	document.getElementById("excelFormm").reset();
	document.getElementById("import").checked = true;
	document.getElementById('importdiv').style.display = 'block';
	document.getElementById('browsediv').style.display = 'none';
	document.getElementById('tableContainer').style.display = 'none';
	}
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
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Upload MVT Data Record</h4>
	<div class="mainpanel">
	     <form id="excelFormm" method="GET" enctype="multipart/form-data">
	   
	        <div class="pageheader" id="pageheader2">
	        
	        <div class="col-3-12" id="radiodiv" style="width:30%;color:black">
	     Type of View
			<div class="input-group">
				<input type="radio" id="table" name="dataorgraph" onclick="checkType(this);" value="Browse" checked>&nbsp;Browse&nbsp;&nbsp;
				<input type="radio" id="import"	name="dataorgraph" onclick="checkType(this);" value="Import">&nbsp;Import&nbsp;							
			</div> 
			<br>
			</div>
	            <div class="media" style="display:none" id="importdiv">
	              <div class="media-body" style="margin-top: 1%;">
	                <div class="col-3-12 " style="width: 20%">Excel File<div class="input-group">
	                   <input id="excelFilee" type="file" class="form-control" name="excelFilee"/>
	                </div></div>
	                <div class="col-3-12" style="width:20% ; margin-top:-17px"><br>
	                	<label><span>Source :</span>
				            <select class="form-control" name="sourcee" id="sourcee">
				              <option value="">----Select------</option>
				              <option value="MvtDoctor">Doctor MVT</option>
				              <option value="MvtHospital">Hospital MVT</option>
				              <option value="MvtCost">Cost MVT</option>
				    	   </select>
	          			</label>
	                </div>	           
	               <div class="col-3-12" style="width:12%"><br> <input type="button" class="btn btn-primary" onclick="fileSubmit()" id="import" value="Upload">
	               </div>
	               <div class="col-3-12" style="width:18%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatDoctorMvt.xls" style="font-weight:bold;">Download Excel Format(Doctor MVT)</a>
				   </div>
				   <div class="col-3-12" style="width:21%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatHospitalMvt.xls" style="font-weight:bold;">Download Excel Format(Hospital MVT)</a>
				   </div>
	              <div class="col-3-12" style="width:21%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatCostMvt.xls" style="font-weight:bold;">Download Excel Format(Cost MVT)</a>
				   </div>
	               </div>
	              </div>
	              
	             <div class="media" style="display:block" id="browsediv">
				<div class="media-body">
				 <input type="hidden" id="RECORD_ID" name="RECORD_ID">
					<div class="col-3-12 ">
						TREATMENT
						<div class="input-group">
							<input id="TREATMENT" type="text" class="form-control" placeholder="Enter product name" name="TREATMENT" /><span class="input-group-addon"></span>
						</div>
					</div>
					
					<div class="col-3-12 ">
						PROCEDURE_URL
						<div class="input-group">
							<input id="PROCEDURE_URL" type="text" class="form-control" placeholder="Enter product name" name="PROCEDURE_URL" /><span class="input-group-addon"></span>
						</div>
					</div>
					
					<div class="col-3-12 ">
						PRIORITY
						<div class="input-group">
							<input id="PRIORITY" type="text" class="form-control" placeholder="Enter Priority in digits only" name="PRIORITY" maxlength="2" onkeypress="return isNumber(event)"  /><span class="input-group-addon"></span>
						</div>
					</div>
					
					<div class="media-body" style="margin-top: 70px;">  
	                <div class="col-3-12 " style="margin-top: 32px;margin-right: 2px;">PROCEDURE_DETAILS<div class="input-group">
							<textarea id="PROCEDURE_DETAILS" placeholder="Enter Short Description"
								name="PROCEDURE_DETAILS"
								style="width: 1046px; height: 160px; margin: 0px;"></textarea>
							<span class="input-group-addon"></span>
						</div></div>
	             	</div>
					
					 <div class="col-3-12 ">
						Enabled
						<div class="input-group">
							<select class="form-control" name="ENABLE" id="ENABLE">
								<option value="0" selected>0</option>
								<option value="1">1</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						DEPARTMENT
						<div class="input-group">
							<input id="DEPARTMENT" type="text" class="form-control" placeholder="Enter product name" name="DEPARTMENT" /><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						SHORT_PROCE_DESC
						<div class="input-group">
							<input id="SHORT_PROCE_DESC" type="text" class="form-control" placeholder="Enter product name" name="SHORT_PROCE_DESC" /><span class="input-group-addon"></span>
						</div>
					</div>
					
					<div class="col-3-12">
						<br> 
						<input type="button" class="btn btn-primary" id="updateRecord"  onclick="sendCostAction('getCostProcedure.htm','update')" value="Update">&nbsp 
						<input type="button" class="btn btn-primary" id="insertRecord" onclick="sendCostAction('getCostProcedure.htm','insert')" value="Insert">
					</div>
					<div class="col-3-12">
						<label style="margin-top:7px;color:green" id="actionInfo"></label>
					</div>
				</div>
			</div>
	       
	              <div class="media-body">
	              		 <div class="col-3-12" style="width: 55%;margin-top: 5px;margin-left: 45%;color: green;"><br><label  id="actionInfo"></label>
	               <div id="divUploadCheckError"></div>
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	       </form> 
	       <img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context %>/images/loading2.gif">
	        <div class="contentpanel" style="margin-top:340px;" >
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	          
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->

