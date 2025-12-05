<%@ include file="HeaderWithLeftPanel.jsp"%>
<script type="text/javascript" src="<%= context%>/js/graphjs/Chart.min.js"></script>
<script src="<%= context%>/js/graphjs/Chart.js"></script>
<script src="<%= context%>/js/graphjs/graph.js"></script>
<script src="<%= context%>/js/transactionform.js"></script>
<link href="<%= context%>/css/tr-style.default.css" rel="stylesheet">

<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Source Site","Lead From","City","Status","Member ID","Appt Number","Appt Date","Transaction Date & Time","Name","Cell No.","Email","Age",
                     "Package","Total Sale Price(Rs.)","Referer","Payment Option","Bank Currency","Pay Mode","PG Transaction ID","OrderID(TrackID)","Remarks","Error No","Error Text","Sales Type","Product Type","PromoCode","User Appointment Date","Lead Record id","Source Through","Lead Arrival Date","Convinced By","Sourceth","Utm_Source","Utm_Medium","Utm_Campaign"];
      var data    = ["record_id","source_site","lead_from","city","result","member_id","appt_number","appt_date","transactionDateTime","udf1","udf2","udf3","udf4",
                     "udf5","amt","referer","payment_option","bank_currency","paymode","tranid","trackid","avr","errorno","errortext","salestype","product_type","promocode","appointment_date","mm_temp_id","tel_res","lead_arrival_date","relation","sourceth","utm_source","utm_medium","utm_campaign"];

	  $( "#LMS" ).removeClass( "active" );
	  $( "#masters" ).removeClass( "active" );
	  $( "#Quick_Leads" ).removeClass( "active" );
	  $( "#Offline_Leads" ).removeClass( "active" );
	  $( "#Transation_Report" ).addClass( "active" );
	  
    </script>
<h4 class="pageHeader">Online Transaction Reports</h4>
<div class="mainpanel">
	<form id="validateform" method="GET" action="./exportTransaction.xls">
		<div class="pageheaderforsearch" id="pageheader1"
			style="height: 210px;">

			<div class="media">
				<div class="media-body">
					<div class="col-1-6" id="radiodiv1" style="margin-right: 10%;">
						Transaction Type
						<div class="input-group" style="width: 174px;">
							<input type="radio" id="normalTr" name="transaction"
								onclick="showNormalData('NormalTransactionReport');"
								value="normal" checked> Normal <input type="radio"
								id="corpoTr" name="transaction"
								onclick="showCorporateData('CorpoTransactionReport');"
								value="corporate"> Corporate <input type="radio"
								id="uaeTr" name="transaction"
								onclick="showUAEData('UAETransactionReport');" value="uae">
							UAE
						</div>
					</div>
					<div class="col-1-6" style="width: 12%;" id="transactionForm">
						<sec:authorize url="/ ">
							<input type="button" class="btn btn-primary" id="transactionForm"
								value="Create Transaction">
						</sec:authorize>
					</div>
				</div>
			</div>
			<div class="media">
				<div class="media-body">
					<div class="col-1-6" id="radiodiv" style="margin-right: -4%;">
						Search View
						<div class="input-group">
							<input type="radio" id="table" name="dataorgraph"
								onclick="showHideReportFor(this,'TransactionReport');"
								value="table" checked> Tabular <input type="radio"
								id="graph" name="dataorgraph"
								onclick="showHideReportFor(this,'TransactionReport');"
								value="graph"> Graphical
						</div>
					</div>
					<div class="col-2-12">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker" name="startdate" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#datepicker').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-2-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepicker0" name="enddate" /> <span
								class="input-group-addon"><a href="#"
								onclick="$('#datepicker0').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>

					<div class="col-1-1" style="width: 9%;">
						<br> <input id="GetData1" class="btn btn-primary"
							type="button" value="Get Data"
							onclick="showDataOrGraph('TransactionReport');">
					</div>
					<div class="col-1-1" style="width: 10%;" id="exportdata"
						style="display:none;">
						<br> <input id="exportdata" class="btn btn-primary"
							type="submit" value="Export Data">
					</div>
					<div class="col-1-1" style="width: 11%;" id="sendmail">
						<br>
						<sec:authorize url="/SendMail.htm">
							<input id="sendMailButton" class="btn btn-primary" type="button"
								value="Capture Mail" onclick="sendMail('capture');">
						</sec:authorize>
					</div>
					<div class="col-1-1" style="width: 12%;" id="capsendmail">
						<br>
						<sec:authorize url="/paymentConfirmation.htm">
							<input id="sendMailButton" class="btn btn-primary" type="button"
								value="Payment Mail" onclick="sendMail('payment');">
						</sec:authorize>
					</div>
					<div class="col-1-1" style="width: 12%;" id="paysendmail">
						<br>
						<sec:authorize url="/appointmentConfirmation.htm">
							<input id="sendMailButtonAppt" class="btn btn-primary"
								type="button" value="Appointment Mail"
								onclick="sendMail('appointment');">
						</sec:authorize>
					</div>
				</div>
			</div>

			<div class="media">
				<div class="media-body">
					<div class="col-3-12 " style="width: 20%">
						Select Status
						<div class="input-group">
							<select class="form-control" name="status" id="status">
								<option value="all" selected>All-Status</option>
								<option value="CAPTURED">Captured</option>
								<option value="Pending">Pending</option>
								<option value="decline">Decline</option>
								<option value="NOT CAPTURED">Not Captured</option>
								<option value="NP">Not Processed</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 20%">
						Select Payment Option
						<div class="input-group">
							<select class="form-control" name="payOption" id="payOption">
								<option value="all" selected>All-Options</option>
								<option value="CreditCard">Credit Card</option>
								<option value="DebitCard">Debit Card</option>
								<option value="NetBanking">Net Banking</option>
								<option value="Paypal">Paypal</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 20%">
						Select Source Site
						<div class="input-group">
							<select class="form-control" name="sourceSite" id="sourceSite">
								<option value="all">All-SourceSites</option>
								<c:forEach items="${listjointype}" var="joiningType">
									<option value="${joiningType.key}">${joiningType.value}</option>
								</c:forEach>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 20%">
						Sales Type
						<div class="input-group">
							<select class="form-control" name="salestype" id="salestype">
								<option value="-Select-" selected>-Select-</option>
								<option value="Direct Sale">Direct Sale</option>
								<option value="Convinced">Convinced</option>
								<option value="Guided">Guided</option>
								<option value="Renewal">Renewal</option>
								<option value="New Join">New Join</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " style="width: 20%">
						Lead From
						<div class="input-group">
							<select class="form-control" name="leadtype" id="leadtype">
								<option value="-Select-" selected>-Select-</option>
								<option value="NA">NA</option>
								<c:forEach items="${listsour}" var="sources">
									<option value="${sources}">${sources}</option>
								</c:forEach>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
				</div>
			</div>
			<!-- media -->
		</div>
		<!-- pageheader3 -->

	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="images/loading2.gif">
	<div class="contentpanel" id="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->

			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
		<%@ include file="SendNotification.html"%>
		<%@ include file="sendPaymentConfirmationMail.html"%>
	
	</div>
	<div id="graphcontentpanel" class="contentpanel"
		style="display: none; margin-top: 100px; margin-left: 240px">
		<!-- <div  style="padding-top:70px;padding-left:240px" >       -->
		<div id="barcanvascontainer" style="width: 45%; float: left;">
			<canvas id="barcanvas"></canvas>
		</div>
		<div id="piecanvascontainer"
			style="width: 45%; float: left; margin-left: 80px;">
			<canvas id="piecanvas"></canvas>
		</div>
		<div style="clear: both;">
			<ul class="doughnut-legend" id="pielegend"></ul>
		</div>
		<%@ include file="NewTransactionForm.jsp"%>
	</div>

</div>
<!-- mainpanel -->
<%-- <%@ include file="New_Form.jsp" %> --%> 
