<%@ include file="HeaderWithLeftPanel.jsp" %>
<link href="<%= context%>/css/tr-style.default.css" rel="stylesheet">
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = ["TRAN_ID", "NAME", "AMOUNT", "PAYMENT_MODE", "USER_REF", "MERCHANT_ID", "TXN_DATETIME", "CARD_NO", "REF_NO",
	               "CHARGE_SLIP", "TERMINAL_ID", "RECEIPT_NO", "CUSTOMER_CONTACT", "AUTH_CODE", "STATUS"];
	var data    = ["TRAN_ID", "NAME", "AMOUNT", "PAYMENT_MODE", "USER_REF", "MERCHANT_ID", "TXN_DATETIME", "CARD_NO", "REF_NO",
	               "CHARGE_SLIP", "TERMINAL_ID", "RECEIPT_NO", "CUSTOMER_CONTACT", "AUTH_CODE", "STATUS"];

	$( "#LMS" ).removeClass( "active" );
	$( "#masters" ).removeClass( "active" );
	$( "#Quick_Leads" ).removeClass( "active" );
	$( "#Offline_Leads" ).removeClass( "active" );
	$( "#Transation_Report" ).addClass( "active" );
</script>
<h4 class="pageHeader">Offline Transactions Report</h4>
<div class="mainpanel">
	<form id="validateform" method="GET" action="exportOfflineReport.xls">
		<div class="pageheader-lr-ivr" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" /> 
							<span class="input-group-addon datepicker1">
								<a href="#" onclick="$('#datepicker').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-2-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-2-12">
						Select Status
						<div class="input-group">
							<select class="form-control" name="status" id="status">
								<option value="all" selected>All</option>
								<option value="settled">Settled</option>
								<option value="settlement pending">Pending</option>
								<option value="failed">Failed</option>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-2-12 ">
						Select Pay Mode
						<div class="input-group">
							<select class="form-control" name="paymode" id="paymode">
								<option value="all" selected>All</option>
								<option value="CASH">Cash</option>
								<option value="CARD">Card</option>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>										
					<div class="col-3-12">
						<br> 
						<input type="button" class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getOffTxnReport.htm');" value="Get Data" /> &nbsp;
						<input type="submit" class="btn btn-primary" id="" value="Export Data" />
					</div>
				</div>
			</div>
		</div>
		<!-- pageheader3 -->
	</form>
	<img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif" />
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
		<!-- panel -->
		<br />
		<!-- panel -->
		<!-- panel -->
	</div>
	<!-- contentpanel -->
</div>
<!-- mainpanel -->
