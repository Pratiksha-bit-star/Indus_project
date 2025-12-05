<%@ include file="../HeaderWithLeftPanel.jsp"%>


<script src="<%=context%>/js/genetics/report_gene.js"></script>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
</script>
<style>
h3 {
	border: 1px solid green;
}

.ui-dialog {
	background: #fff;
	border: 1px solid #ccc;
}

#okay {
	margin-top: 5px;
}

#pdfRenderer {
	font-size: 5em;
	position: absolute;
	top: 20px;
	left: 20px;
	z-index: 2
}

.btn.btn-primary.spacing-btn {
	margin-top: 16px;
}

.input-group-addon.no_icon {
	background: transparent;
	border: 0;
}

.input-group.input-group-txt, .input-group.select {
	width: 100%;
}
</style>
<h4 class="pageHeader">Genetics Reports</h4>
<div class="mainpanel">
	<form id="geneticsreports" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">			
			</div>
		</div>
	</form>
	<form id="geneticsreportform" method="GET"
		action="./exportGeneticsReports.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
				<div class="col-2-12">
						Report version
						<div class="input-group select">
							<select class="form-control" name="version_type"
								id="version_type" onchange="checkVersionValue(this)">
								<option value="v2" selected>Version 2</option>							
							</select>
						</div>
					</div>
					<div class="col-3-12">
						Barcode Number
						<div class="input-group input-group-txt">
							<input type="text" class="form-control"
								placeholder="Enter Barcode No." name="barcodeno" id="barcodeno"
								maxlength="20" />
						</div>
					</div>
					<div class="col-3-12">
						Language - Preview
						<div class="input-group select">
							<select id="ReportLanguage" class="form-control valid"
								name="ReportLanguage" onchange="LangChange(this)">
								<option value="English" selected>English</option>
								<option value="Hindi">Hindi</option>
								<option value="Marathi">Marathi</option>
							</select>
						</div>
						<input type="hidden" name=vervalexp id="vervalexp" value="v2" />
						<input type="hidden" name="Langval" id="Langval" value="English" />

					</div>
					<div class="col-3-6 ">
						Product Name
						<div class="input-group select">
							 <select class="form-control" name="product_name" id="product_name">
                               <option value="Health">Health</option>
                               <option value="Nutrition">Nutrition</option>
                               <option value="Fitness">Fitness</option>
                               <option value="Habit">Habit</option>
                               <option value="Health+Fitness">Health+Fitness</option>
                               <option value="Health+Nutrition+Fitness">Health+Nutrition+Fitness</option>
                               <option value="Health+Nutrition+Fitness+Habit">Health+Nutrition+Fitness+Habit</option>
                               <option value="Health+Nutrition">Health+Nutrition</option>
                               <option value="Nutrition+Fitness">Nutrition+Fitness</option>
                               <option value="Nutrition+Fitness+Habit">Nutrition+Fitness+Habit</option>
                               <option value="Fitness+Habit">Fitness+Habit</option>
                            </select>
						</div>
					</div>
					<div class="col-3-6 ">
						<div id="showbtn">
							<input type="button" class="btn btn-primary spacing-btn" id="GetData1" onclick="loadGeneticsData('getGeneticsReport.htm');" value="Get Data">
							<input type="button" class="btn btn-primary spacing-btn" id="geneticsreport" value="PDF Preview" onclick="GenearteReport('notprintable');">
							<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="geneticsreportprint" value="PDF Print" onclick="GenearteReport('printable');">
							<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="approved_report" name="approved_report" value="Approved" onclick="UpdateReportStatus('Accpet');">
							<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="rejected_report" name="rejected_report" value="Rejected" onclick="UpdateReportStatus('Reject');">
							<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="Exp_pdf_report" name="Exp_pdf_report" value="Export PDF">
						</div>
					</div>

					</div>
				</div>
			</div>
		</div>
	</form>

	<form id='Status_Reason_Form' style='display: none'>
		<div class="media">
			<div class="media-body">
				<div class="col-3-12 " style="width: 100%; padding: 0">
					Reason Why Rejected
					<div class="input-group" style="display: inherit;">
						<textarea style="width: 100%; height: 115px; resize: none;"
							id="comment" class="form-control" placeholder="comment"
							name="comment"></textarea>
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="okay" name="okay"
					value="Confirm" onclick="SendComment();">
			</div>
		</div>
	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context%>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
	<div id="pdfRenderer"></div>
</div>

