<%@ include file="../HeaderWithLeftPanel.jsp" %>


 <script src="<%= context%>/js/genetics/geneticsSummary.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------

    
    </script> 
    <style>
    h3
{
  border:1px solid green;
}
.ui-dialog{
background:#fff;
border:1px solid #ccc;
width: 400px!important;
left: 500.5px!important;
}
.ui-dialog .ui-dialog-titlebar-close, .ui-draggable .ui-dialog-titlebar{
display:none;
right: 0;
left:auto;
top: 48%;
}
.media-body #closeSummary {
    float: right;
}
#okay{
display: block;
margin: 6px auto;
}
.btn.btn-primary.spacing-btn {
    margin-top: 16px;
}
.input-group-addon.no_icon {
    background: transparent;
    border: 0;
}
    </style>
<h4 class="pageHeader">Genetics Summary Reports</h4>
<div class="mainpanel">
	<form id="GeneticsSummaryDataReports" method="GET" action="./exportGeneticsSummaryReportsData.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
				<div class="col-2-12">
						Report version
						<div class="input-group">
						<select class="form-control" name="version_type" id="version_type" onchange="checkVersion(this)">
                                                 <option value="v1">Version 1</option>
                                                  <option value="v2">Version 2</option>
                                                   <option value="v2.2">Version 2.0 + 2.2</option>
                                                  <option value="v2.3" selected>Version 2.3</option>
                                                </select>
		                               </div>
		                           </div>
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" />
							 <span class="input-group-addon datepicker1">
								<a href="#"onclick="$('#datepicker').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
						     </span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly" /> 
								<span class="input-group-addon">
								<a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
								</span>
						</div>
					</div>
					<div class="col-3-12 ">
						Report Status
						<div class="input-group">
							<select id="reportStatus" class="form-control valid" name="reportStatus">
							<option value="All" selected>ALL</option>
								<option value="Pending">Pending</option>
								<option value="Completed">Completed</option>
							</select> <span class="input-group-addon no_icon"></span>
						</div>
					</div> 
					<input type="button" class="btn btn-primary spacing-btn" id="GetData" onclick=" loadGeneticsSummaryReportData('getAllGeneticsSummaryReport.htm');" value="Get Report Data">
						<input type="submit" class="btn btn-primary spacing-btn"  id="geneticsSummarydata" value="Export All Data">
				</div>
			</div>
		</div>
	</form> 
	<form id="geneticsSummaryreportform" method="GET"
		action="./exportGeneticsSummaryReports.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 " style="width: 260px">Beneficiary ID
						<div class="input-group">
							<input type="text" class="form-control"placeholder="Enter Beneficiary ID." name="beneficary_id" id="beneficary_id" maxlength="15" />
						</div>
					</div>
					<div class="col-6-12">
						<br>
						
			                 	<input type="button" class="btn btn-primary" id="GetData1" onclick="loadSummaryReportData('getGeneticsSummaryReportData.htm');" value="Get Data">
						
					
			                 	<input type="submit" class="btn btn-primary" id="geneticsSummaryExportdata" value="Export Data">
					
						
			                 	<input type="button" class="btn btn-primary" id="geneticsreport" value="PDF Preview" onclick="GenearteSummaryReport('nonprintable');">
			                 	  <input type="button"  class="btn btn-primary" id="geneticsreportprint" value="PDF Print" onclick="GenearteSummaryReport('printable');">
						
					
			                 	<input type="button" style="display: none;" class="btn btn-primary" id="approved_report" name="approved_report" value="Approved" onclick="UpdateSummaryReportStatus('Accpet');">
				
					
			                 	<input type="button" style="display: none;" class="btn btn-primary" id="rejected_report" name="rejected_report" value="Rejected" onclick="UpdateSummaryReportStatus('Reject');">
					            <input type="button" style="display: none;" class="btn btn-primary" id="physician_approval" name="physician_approval" value="Physician Status" onclick="UpdatePhysician_Status_final();">
					
			                 	<input type="button" style="display: none;" class="btn btn-primary" id="Exp_pdf_report" name="Exp_pdf_report" value="Export PDF">
					             <input type="hidden" name="version_type" id="version_type" value="v2" />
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
						<textarea style="width: 100%; height: 115px; resize: none;" id="comment" class="form-control" placeholder="comment" name="comment" maxlength="100"></textarea>
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="okay" name="okay" value="Confirm" onclick="SendEhrReportRejectComment();">
			</div>
		</div>
	</form>
		<form id='Status_Physician' style='display: none'>
		<div class="media">
			<div class="media-body">
			 <img id="closeSummary" src="<%= request.getContextPath()%>/images/3.png"  onclick="Closepopup();"class="custom"/>
				<div class="col-3-12 " style="width: 100%; padding: 0">
					Physician Comment
					<div class="input-group" style="display: inherit;">
						<textarea style="width: 100%; height: 180px;; resize: none;margin-bottom: 10px;" id="physician_comment" class="form-control" placeholder="physician comment" name="physician_comment" maxlength="1000"></textarea>
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="okay" name="okay" value="Confirm" onclick="SendPhysicianComment();">
			</div>
		</div>
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="<%=context %>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
	</div>
	<iframe id="SummarypdfFrame" style="display: none" width="1000" height="600"></iframe>
	<iframe id="pdfFrame" style="display: none" width="1000" height="600"></iframe>
   <iframe id="addonpdfFrame" style="display: none" width="1000" height="600"></iframe>
</div>

