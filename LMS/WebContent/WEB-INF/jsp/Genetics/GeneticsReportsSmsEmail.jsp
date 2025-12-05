<%@ include file="../HeaderWithLeftPanel.jsp" %>


 <script src="<%= context%>/js/genetics/geneticsreportSmsEmail.js"></script>  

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
.pageheader .media .media-body .input-group {
    display: flex;
}
    </style>
<h4 class="pageHeader">Genetics Reports SMS/EMAIL UI</h4>
<div class="mainpanel">
	<form id="geneticsreports" method="GET" >
		<div class="pageheader" id="pageheader1" style="height:auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
							Report version
						<div class="input-group">
						<select class="form-control" name="version_type" id="version_type" onchange="checkVersion(this)">
                        <option value="v1">Version 1</option>
                        <option value="v2" selected>Version 2</option>
                        <option value="v2.1">Version 2.1</option>
                        <option value="v2.2">Version 2.2</option>
                        <option value="v2.3">Version 2.3</option>
                        <option value="v2.4">Version 2.4</option>
                     </select>
		                </div>
					</div>
					<div class="col-3-12 ">Language
						<div class="input-group select">
							<select id="ReportStatusLanguage" class="form-control valid" name="ReportStatusLanguage">
									<option value="English" selected>English</option>
									<option value="Marathi">Marathi</option>
									<option value="Hindi">Hindi</option>
							</select></div>
			         </div>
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
					<div class="col-3-12 one-line-div select" style="display: none;">
						Report Status
						<div class="input-group">
							<select id="reportStatus" class="form-control valid" name="reportStatus">
								<option value="Pending" >Pending</option>
								<option value="Approved selected">Approved</option>
								<option value="Rejected">Rejected</option>
							</select> <span class="input-group-addon no_icon"></span>
						</div>
					</div>
					
					<div class="col-12 one-line-div">
					<input type="button" class="btn btn-primary spacing-btn" id="GetData" onclick="loadGeneticsReportData('getAllGeneticsReportSmsData.htm');" value="Get Report Data">
					</div>
					<div class="col-12 one-line-div last">
					<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="BatchSms" onclick="DoSmsBatchProcessing('getAllSmsData.htm');" value="SEND SMS TO BATCH">
					<input type="button" style="display: none;" class="btn btn-primary spacing-btn" id="BatchEmail" onclick="DoEmailBatchProcessing('getAllSmsData.htm');" value="SEND EMAIL TO BATCH">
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

