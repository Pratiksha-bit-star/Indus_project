    <%@ include file="../HeaderWithLeftPanel.jsp" %>
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
    var contact_number = null;
    var email_id = null;
    var barcode = null;
    var beneficary_id = null;
    
    function loadMedSummaryReportData(link) {
    	var datatableColumns = [];
    	var str = $("#geneticsreports").serialize();
    	$('#loadingImage').show();
    	$
		.ajax({
			type : "GET",
			dataType : 'json',
			url : link,
			data : str,
			async : false,
			success : function(response) {
				var flag = 1;
				var sPageURL = window.location.pathname
						.substring(context.length + 1);
				for (i in response) {
					flag = i;
    						var headers = [ "ACTION", "BARCODE",
    								"BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME",
    								"AGE", "GENDER", "REPORT_STATUS", "RECORD_ID",
    								"REASON_FOR_STATUS", "CELL NO",
    								"EMAIL", "SMS STATUS", "EMAIL STATUS",
    								"DATE_OF_APPROVEDREJECT_REASON",
    								"CREATION_DATE" ];
    						var data = [ "ACTION", "BARCODE_ID",
    								"BENEFICIARY_ID", "EHR_ID", "VISIT_ID", "BENEFICIARY_NAME",
    								"AGE", "SEX", "REPORT_APPROVEDREJECT_REASON", "RECORD_ID",
    								"SUMMARY_REPORT_SEND_STATUS","CONTACT_NO",
    								"EMAIL_ID", "SMS_STATUS", "EMAIL_STATUS",
    								"DATE_OF_APPROVEDREJECT_REASON",
    								"CREATION_DATE" ];

    						for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
    							datatableColumns.push({
    								"title" : headers[headerIndex],
    								"data" : data[headerIndex]
    							});
    						}
    						getDatatable(datatableColumns, response);
    						break;
    					}
    					if (flag === 1)
    						$('#tableContainer')
    								.empty()
    								.append(
    										'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
    					$('#loadingImage').hide();
    				},
    				error : function(response) {
    					reloadIfSessionTimeout(response);
    					$('#loadingImage').hide();
    					showErrorText();
    				}
    			});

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
    									"defaultContent" : "NA",
    									"targets" : "_all"
    								},
    								{
    									"targets" : 0,
    									"render" : function(data, type, row) 
    									{
    										var CELL_NO_val, EMAIL_val;
    										if (row.CONTACT_NO == 'undefined'
    												|| row.CONTACT_NO == null) {
    											CELL_NO_val = "NA";
    										}
    										if (row.EMAIL_ID == 'undefined'
    												|| row.EMAIL_ID == null) {
    											EMAIL_val = "NA";
    										}
    										return '<div onclick=getDataforAction("'
    												+ row.CONTACT_NO
    												+ '","'
    												+ row.EMAIL_ID
    												+ '","'
    												+ row.BARCODE_ID
    												+ '","'
    												+ row.BENEFICARY_ID
    												+ '"); class="selectLead" id='
    												+ row.BARCODE_ID
    												+ '><input id=showpdf type=radio value="ACTION" name=checkbutton/></div>';

    									}
    								},
    								/* {
    									"targets" : 1,
    									"render" : function(data, type, row) 
    									{
    										var CELL_NO_val, EMAIL_val;
    										if (row.CONTACT_NO == 'undefined'
    												|| row.CONTACT_NO == null) {
    											CELL_NO_val = "NA";
    										}
    										if (row.EMAIL_ID == 'undefined'
    												|| row.EMAIL_ID == null) {
    											EMAIL_val = "NA";
    										}

    										return '<div onclick=ShowExistingReport("'
    												+ row.BENEFICARY_ID
    												+ '"); class="selectLead" id='
    												+ row.BENEFICARY_ID
    												+ '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
    									}
    								}, */ ],
    						paging : true,
    						responsive : false,
    						"autoWidth" : false,
    						"scrollY" : 500,
    						"scrollX" : true,
    						"data" : response,
    						"columns" : datatableColumns,
    						"bSort" : true,
    						"order" : [ [ 0, "asc" ] ],
    						stateSave : false,
    						// "aDataSort":null,
    						"bDestroy" : true,
    						"pageLength" : 100,
    						"bProcessing" : true,
    						"deferRender" : true
    					});
    }
    
    function getDataforAction(CONTACT_NO, EMAIL_ID, BARCODE_ID, BENEFICARY_ID) {
    	
    	barcode = BARCODE_ID;
    	beneficary_id = BENEFICARY_ID;
    	// version_type=document.getElementById("version_type").value;
    	$('#send_sms').hide();
    	$('#send_email').hide();
    	$('#send_both').hide();

    	if (CONTACT_NO == 'null') {

    		alert("Cell no is not exist");
    	}
    	if (CONTACT_NO != 'null') {
    		contact_number = CONTACT_NO;
    		$('#send_sms').show();
    	}
    	if (EMAIL_ID != 'null') {
    		email_id = EMAIL_ID;
    		$('#send_email').show();
    	}
    	if (EMAIL_ID != 'null' && CONTACT_NO != 'null') {
    		email_id = EMAIL_ID;
    		contact_number = CONTACT_NO;
    		$('#send_both').show();
    	}
    }
    
    function SendSms() {
    	SendSMSForSummaryReport(barcode, contact_number);
    	//SendSWhatsappMessageForSummaryReport(barcode, contact_number, version_type);
    }
    
    function SendEmail() {
    	SendEmailForSummaryReport(barcode, email_id);
    }
    function SendBoth() {
    	SendSMSForSummaryReport(barcode, contact_number);
    	SendEmailForSummaryReport(barcode, email_id);
    }
    
    function SendSMSForSummaryReport(barcodeno, contact_number) {
    	$.ajax({
    		type : "GET",
    		url : 'SendSMSForMedSummaryReport',
    		data : {
    			barcode : barcodeno,
    			contact_number : contact_number
    		},
    		async : false,
    		cache : false,
    		success : function(data) {
    			updateStatusForEmailSms(beneficary_id, data, "sms");
    			alert("Sent sms successfully");
    		},
    		error : function(response) {
    			alert("Please check your nework connection");
    		}
    	});

    }
    
    function SendEmailForSummaryReport(barcode, email_id) {
    	/*var version_type = document.getElementById("version_type").value;*/
    	$.ajax({
    		type : 'GET',
    		url : 'SendEmailForMedSummaryReport',
    		data : {
    			barcode : barcode,
    			email_id : email_id
    		},
    		async : false,
    		cache : false,
    		success : function(data) {
    			if (data == "true") {
    				data = "Sent";
    				updateStatusForEmailSms(beneficary_id, data, "email");
    				alert("Sent email successfully");
    			} else {
    				data = "Fail";
    				updateStatusForEmailSms(beneficary_id, data, "email");
    				alert("Unable to send email");
    			}
    		},
    		error : function(response) {
    			alert("Please check your nework connection");
    		}
    	});
    }
    function updateStatusForEmailSms(beneficary_id, data, action) {
		$.ajax({
			type : 'GET',
			url : 'UpdateMedSummaryReportSmsEmailSendStatus',
			data : {
				beneficary_id : beneficary_id,
				data : data,
				action : action
			},
			async : false,
			cache : false,
			success : function(data) {
			},
			error : function(response) {
				alert("some thing went wrong" + response);
			}
		});
	}
    
    </script> 
    <style>
    h3
{
  border:1px solid green;
}
.ui-dialog{
background:#fff;
border:1px solid #ccc;
}
#okay{
margin-top:5px;
}
.btn.btn-primary.spacing-btn {
    margin-top: 16px;
}
.input-group-addon.no_icon {
    background: transparent;
    border: 0;
}
.col-3-12.one-line-div {
    padding-right: 10px;
    width: 20%;
}
.col-3-12.one-line-div.select .input-group {
    width: 100%;
}
.input-group-addon.no_icon {
    display: none;
}
.col-3-12.one-line-div.last {
    width: 35%;
}
    </style>
<h4 class="pageHeader">MEDNAWISE Summary Reports SMS/Email</h4>
<div class="mainpanel">
	<form id="geneticsreports" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<!-- <div class="col-2-12">
							Report version
						<div class="input-group">
						<select class="form-control" name="version_type" id="version_type" onchange="checkVersion(this)">
                        <option value="v1">Version 1</option>
                        <option value="v2" selected>Version 2</option>
                        <option value="v2.2">Version 2.0 + 2.2</option>
                        <option value="v2.1">Version 2.1</option>
                     </select>
		                </div>
					</div> -->
					<div class="col-3-12 one-line-div">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" />
							 <span class="input-group-addon datepicker1">
								<a href="#"onclick="$('#datepicker').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
						     </span>
						</div>
					</div>
					<div class="col-3-12 one-line-div">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly" /> 
								<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
								</span>
						</div>
					</div>
					<div class="col-12 one-line-div last">
					<input type="button" class="btn btn-primary spacing-btn" id="GetData" onclick="loadMedSummaryReportData('getAllMedSummaryReportSmsEmailData.htm');" value="Get Report Data">
					<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="send_sms" name="send_sms" value="SEND SMS" onclick="SendSms()">
					<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="send_email" name="send_email" value="SEND EMAIL"  onclick="SendEmail()">
					<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="send_both" name="send_both" value="SEND BOTH"  onclick="SendBoth()">
				    </div>
				</div>
			</div>
		</div>
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="<%=context %>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<div id="pdfRenderer"></div>
</div>

