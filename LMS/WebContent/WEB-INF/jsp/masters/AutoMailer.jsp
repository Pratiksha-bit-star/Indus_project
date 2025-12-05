<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/customValidation.js"></script>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Mail Type","Sub Type","Subject","Enabled","Mail Content"];
	      var data    = ["recordID","MAIL_TYPE","MAIL_SUB_TYPE","MAIL_SUBJECT","ENABLED","MAIL_CONTENT"];
	      
	      $(document).ready(function()
	      {
	    		document.getElementById('enable').style.display = 'block';
	    		document.getElementById('enddate').style.display = 'block';
	    		document.getElementById('startdate').style.display = 'block';
	    		document.getElementById('subtype').style.display = 'block';
	    		document.getElementById('mailtype').style.display = 'block';
	    		document.getElementById('buttons').style.display = 'block';
	    		document.getElementById('mailSumbit').style.display = "none";
	    		document.getElementById('MailIdDiv').style.display = "none";
	    		document.getElementById('loadedData').style.display = "block";
	    		document.getElementById('subject').style.display = 'block';
	    		document.getElementById('downloadFile').style.display = 'none';
	    		
	    	  $('#autoMailerEmailContentId').click( function () {
	    		  var mailvalue  = $('#MAIL_CONTENT').val();
	    		  document.getElementById('Content').value=mailvalue;
	    		  document.getElementById('autoMailerEmailContentMessage').style.display = "block";
	    		
	    		});
	    	  $('#autoMailerMessageFormClose').click( function () {	
	    		  hideNewBroadcatMessageForm11();	
	    		});
	    		$("#datepicker01").datepicker({
	    		      dateFormat: 'dd-mm-yy',
	    		      minDate: 0,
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
	    		  	
                
	    	   
             $( "#MAIL_TYPE").focus(function() {    		 
	    		  $('#actionInfo').empty();
	    		});
	    	  
	    	  $("#masterForm").validate({
	    		  errorClass: "error",
	    	        rules: {
	    	        	    MAIL_TYPE : 
	    	        		{
	    	        		required: true,
	    	        		minlength:2,
	    	        		maxlength:25,
	    	        		isEndWithSpace:true
	    	        		},
	    	        		MAIL_SUB_TYPE :
	    	        		{
	    	        			required: true,
		    	        		minlength:2,
		    	        		maxlength:25,
		    	        		isEndWithSpace:true
	    	        		},
	    	        		MAIL_SUBJECT :
	    	        		{
	    	        		required: true,
	    	        		isEndWithSpace:true
	    	        		}, 
	    	        		MAIL_CONTENT:
	    	        			{
	    	        			required: true,
	    	        			}
	    	        },
	    	        messages: {
	    	        	MAIL_TYPE :"Please Enter Mail Type",
	    	        	MAIL_SUB_TYPE : "Please Enter Mail Sub Type",
	    	        	MAIL_SUBJECT : "Please Enter Subject",
	    	        	MAIL_CONTENT : "Please Enter Mail Content"
	    	  	        }
	    	      });
	    	  loadDataIntoMasterTable('getAutoMailer.htm', 'TEMPLATE_MAILER');
	      });
	    
    </script> 
    <script>
function hideNewBroadcatMessageForm11(){
	document.getElementById('autoMailerEmailContentMessage').style.display = "none";
}
function showVal()
{
	var kk = document.getElementById('Content').value;
	
	if(kk=="")
		{
		document.getElementById("Content").focus();
		$('#Content').val('');
		$('#Content').attr('placeholder','Enter Message Content');
		}
	document.getElementById('MAIL_CONTENT').value = kk;
}

function checkMailType(Type)
{
	if(Type.value=='create')
		{
		$('#masterForm').trigger("reset");
		$("#datepicker01").datepicker({
		      dateFormat: 'dd-mm-yy',
		      minDate: 0,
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
		  
		document.getElementById('divUploadCheckError').innerHTML = "";
		document.getElementById('enable').style.display = 'block';
		document.getElementById('enddate').style.display = 'block';
		document.getElementById('startdate').style.display = 'block';
		document.getElementById('subtype').style.display = 'block';
		document.getElementById('mailtype').style.display = 'block';
		document.getElementById('buttons').style.display = 'block';
		document.getElementById('mailSumbit').style.display = "none";
		document.getElementById('MailIdDiv').style.display = "none";
		document.getElementById('loadedData').style.display = "block";
		document.getElementById('importFileId').style.display = "none";
		document.getElementById('mContent').style.display = 'block';
		document.getElementById('subject').style.display = 'block';
		document.getElementById('downloadFile').style.display = 'none';
		}
	else if(Type.value=='send')
		{
		loadGroupIds();  //Load the Group Id's from DataBase..
		document.getElementById('divUploadCheckError').innerHTML = "";
		document.getElementById('MAIL_SUBJECT').value = "";
		document.getElementById('MAIL_CONTENT').value = "";
		hideNewBroadcatMessageForm11();	
		document.getElementById('mContent').style.display = 'block';
		document.getElementById('enable').style.display = 'none';
		document.getElementById('enddate').style.display = 'none';
		document.getElementById('startdate').style.display = 'none';
		document.getElementById('subtype').style.display = 'none';
		document.getElementById('mailtype').style.display = 'none';
		document.getElementById('buttons').style.display = 'none';
		document.getElementById('mailSumbit').style.display = "block";
		document.getElementById('MailIdDiv').style.display = "block";
		document.getElementById('autoMailerEmailContentMessage').style.display = "none";
		document.getElementById('autoMailerPopupDivId').style.display = "none";
		document.getElementById('loadedData').style.display = "none";
		document.getElementById('importFileId').style.display = "none";
		document.getElementById('subject').style.display = 'block';
		document.getElementById('downloadFile').style.display = 'none';
		
		}
	else
		{
		document.getElementById('enable').style.display = 'none';
		document.getElementById('enddate').style.display = 'none';
		document.getElementById('startdate').style.display = 'none';
		document.getElementById('subtype').style.display = 'none';
		document.getElementById('mailtype').style.display = 'none';
		document.getElementById('buttons').style.display = 'none';
		document.getElementById('mailSumbit').style.display = "none";
		document.getElementById('MailIdDiv').style.display = "none";
		document.getElementById('autoMailerEmailContentMessage').style.display = "none";
		document.getElementById('autoMailerPopupDivId').style.display = "none";
		document.getElementById('loadedData').style.display = "none";
		document.getElementById('importFileId').style.display = "block";
		document.getElementById('mContent').style.display = 'none';
		document.getElementById('mailSumbit').style.display = 'none';
		document.getElementById('subject').style.display = 'none';
		document.getElementById('downloadFile').style.display = 'block';
		}
}
//**********************excel file import function*********************//
function fileSubmit(){
	
	var objErrDiv = document.getElementById('divUploadCheckError');
	 objErrDiv.innerHTML=''; 
	if($('#importFile').val()=='')
	{
        objErrDiv.innerHTML= 'Please select Excel file!';
        objErrDiv.style.visibility='visible';
	}
	else
	{
		$('#loadingImage').show();
		var form = new FormData(document.getElementById('masterForm'));
	  	$.ajax({
	  	url: 'importMailExcelFile.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    {  
	  	  $('#importFile').val(''); 
	  	  $('#loadingImage').hide();
		  objErrDiv.innerHTML = response;
		  $("#excelFile").val('');
		  $('#source').prop('selectedIndex',0);
	    },
	    error: function() 
	    {
	       $('#loadingImage').hide();
	       objErrDiv.innerHTML= 'Error occured while importing excel please check excel format';
	       $("#excelFile").val('');
		   $('#source').prop('selectedIndex',0);
	    }
	  });
	} 
   
}

 function loadGroupIds()
 {
	$.ajax({
	 	   type:'POST',
	       dataType: 'json',
	       url: "getGroupIdsFromDB.htm",
		   success: function(response) { 	
			   var result = response["data"];
			   $('#loadingImage').hide();
			   document.getElementById("mailId").options.length=0;
			   var memberIdList =  document.getElementById('mailId');
			    for (var i=0;i<result.length;i++)
				{
				var opt = result[i];
			    var el = document.createElement("option");
			    el.textContent = opt;
			    el.value = opt;
			    memberIdList.appendChild(el); 
				}
		   }, error:function() {
			  	 	 	    	
	       }
	  });
} 

    </script>
    <style>
    .error{color:red;}
    </style>
   <h4 class="pageHeader">Auto Mailer</h4>
	<div class="mainpanel">
	     <form id="masterForm" method="POST" enctype="multipart/form-data" action="./exportMailerReports.xls">
	     <div class="col-3-12" id="radiodiv" style="width: 30%;padding-left: 16px;">
	     Type of Mail
			<div class="input-group">
				<input type="radio" id="table" name="dataorgraph"
								onclick="checkMailType(this);" value="create"
								checked>&nbsp;Mail Creation&nbsp;&nbsp;
								<input type="radio" id="import"
								name="dataorgraph"
								onclick="checkMailType(this);" value="Import">
							    Import Mail&nbsp;
								<input type="radio" id="create"
								name="dataorgraph"
								onclick="checkMailType(this);" value="send">
							    Send Mail&nbsp;
							
			</div> 
			</div>
			<div class="col-3-12" style="width:20%;display:none;" id="importFileId">
			           Please Select Excel File<input type="file"  class="form-control" id="importFile" name="importFile" value="excelFile"><br>
	       <input type="button"  class="btn btn-primary" onclick="fileSubmit()" id="insertRecord" value="Upload">       
	        </div> 
	        <div class="col-3-12" style="width:18%; margin-top: 24px;" id="downloadFile"><a href="<%= context%>/excel/ImportExcelFormat.xls" style="font-weight:bold;">Download Excel Format</a>
	        </div>  
	        <div class="pageheader" id="pageheader2"  style="padding: 5px;padding-left: 15px;border-bottom: 1px solid #eee;padding-bottom: 20px;height:426px;">
	            <div class="media" >
	              <div class="media-body" style="margin-top: 1%;">
	                <div class="col-3-12 " style="display:none" id="mailtype">Mail Type<div class="input-group">
	                   <input id="MAIL_TYPE" type="text" class="form-control" placeholder="Enter Mail Type" name="MAIL_TYPE" maxlength="100" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 " style="display:none" id="subtype">Sub Type<div class="input-group">
	                   <input id="MAIL_SUB_TYPE" type="text" class="form-control" placeholder="Enter Mail Sub Type" name="MAIL_SUB_TYPE" maxlength="100" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 " style="display:none" id="startdate">Start Date<div class="input-group">
                        	<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker01" name="START_DATE"/>
	                       	<span class="input-group-addon">
	                       		<a href="#" onclick="$('#datepicker01').datepicker('show'); return false">
	                       			<i class="glyphicon glyphicon-calendar"></i>
	                       		</a>
	                       	</span>
                   		</div></div>                  		 
	               <div class="col-3-12 " style="display:none" id="enddate">End Date<div class="input-group">
                        	<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker02" name="END_DATE"/>
	                       	<span class="input-group-addon">
	                       		<a href="#" onclick="$('#datepicker02').datepicker('show'); return false">
	                       			<i class="glyphicon glyphicon-calendar"></i>
	                       		</a>
	                       	</span>
                   		</div></div>   		  
	                <div class="col-3-12" style="display:none" id="subject">Subject<div class="input-group">
	                   <input id="MAIL_SUBJECT" type="text" class="form-control" placeholder="Enter Subject" name="MAIL_SUBJECT" maxlength="255" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12" style="display:none" id="enable">Enabled<div class="input-group">
	                   <select class="form-control" name="ENABLED" id="ENABLED">   
	                      <option value="0" selected>False</option> 	      
	                      <option value="1">True</option>
	                   </select><span class="input-group-addon"></span>
	                </div></div>	                 
	               <div class="col-3-12" style="display:none" id="buttons"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getAutoMailer.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getAutoMailer.htm','insert')" value="Insert"> 
	                </div>
	            	<div class="col-3-12"><br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
	                <div id="divUploadCheckError"></div>
					<div class="col-3-12 "
						style="width: 24%; margin-left: -248px; display: none;"
						id="MailIdDiv">
						Group Id's
						<div class="input-group">
							<select class="form-control" name="mailId" id="mailId">
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12" style="width:100%;margin-top: 18px;" id="mContent">Mail Content
	               <div id="autoMailerPopupDivId" style="padding-left: 7%;margin-top: -18px;"><input type=checkbox  class="btn btn-primary" id="autoMailerEmailContentId" value="Edit Email Content"></div>   
					<div class="input-group">
						 <textarea id="MAIL_CONTENT" name="MAIL_CONTENT"  style="width: 1048px;height: 150px;margin: 0px;"></textarea>					 
			          	<span class="input-group-addon"></span>
		             </div>
		            </div>
		            <div class="col-3-12" style="width:100%;display:none;" id="mailSumbit">
			           <input type="submit"  class="btn btn-primary" id="Submit" value="Submit">
	               </div> 	               
	              </div>
	            </div>
	        </div><!-- pageheader3 --> 		           	        
	        <input type="hidden" name="recordID" id="recordID">
	       </form> 
	       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
	        <div class="contentpanel" style="display:none;" id="loadedData">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	                
	            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
	
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->
<%@ include file="../masters/MailContentPopup.jsp" %>
