<%@ include file="../HeaderWithLeftPanel.jsp"%>
<%--     <script src="<%= context%>/js/master.js"></script> --%>

<%
	String userName = (String) request.getSession().getAttribute(
			"userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName",
				request.getUserPrincipal().getName());
	}
%>
<script>
	var headers = [ "Status","Next FollowUp Date", "Next FollowUp Type", "Comment", "Lead Name","Mobile", "Package Taken","Updated By"];
    var data = [ "record_id","next_followup_date","next_followup_type", "comments", "lead_name","mobile", "packagetaken","updatedBy" ];

	$(document).ready(function() {

		$("#datepicker01").datepicker({
			dateFormat : 'dd-mm-yy',
             onSelect : function(datetext) {
             $('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		
		$("#datepicker02").datepicker({
			dateFormat : 'dd-mm-yy',
           onSelect : function(datetext) {
				$('#datepicker02').val(datetext);
			}
		}).datepicker('setDate', new Date());
		loadFollowUpData('getPhcFollowUpDataReports.htm');
  });

	$(document).on('click','.selectLead',function(event) {
						var Id = this.id.split('|');
						if (Id[1] != 'undefined') {
							window.open("LeadFeedback.htm?Id=" + Id[0],'newwindow','width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
						} else {
                              window.open("feedbackform.htm?Id=" + Id[0],'newwindow','width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
						}
					});
	function loadFollowUpData(link) {
		var datatableColumns = [];
		var str = $("#phcFollowUpdateForm").serialize();
		$('#loadingImage').show();
       $.ajax({
					type : "GET",
					dataType : 'json',
					url : link,
					data : str,
					success : function(response) {
                         var flag = 1;
                   for (i in response) {
                           flag = i;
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
							$('#tableContainer').empty().append(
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
       $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
		var table = jQuery('#exRowTable')
				.DataTable(
						{
							"columnDefs" : [
									{
										"data" : null,
										"defaultContent" : "N/A",
										"targets" : "_all"
									},
									{
										"targets" : 0,
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											if (row.record_id) {
												var IdType = row.record_id
														+ "|" + row.saletype;
												return '<a href="javascript:void(0)" class="selectLead" id='+ IdType + '>Update</a>';
											}
										}
									}, {
										"targets" : -2,
										"visible" : false
									} ],
							paging : true,
							responsive : false,
							"autoWidth" : false,
							"scrollY" : 500,
							"scrollX" : true,
							"data" : response,
							"columns" : datatableColumns,
							stateSave : false,
							//"aDataSort":null,
							"bDestroy" : true,
							"pageLength" : 100,
							"bProcessing" : true,
							"deferRender" : true
						});
	}
</script>
<style>
.error {
	color: red; /* red */
}
</style>

<h4 class="pageHeader">FollowUp date</h4>
<div class="mainpanel">
	<form id="phcFollowUpdateForm" method="GET"
		action="./exportphcFollowUpDataReports.xls">
		<div class="pageheader" id="pageheader2" style="height: 122px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 " id="startdate"> Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker01" name="START_DATE" /> 
							 <span class="input-group-addon"> 
							 <a href="#" onclick="$('#datepicker01').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-3-12 " id="enddate"> End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker02" name="END_DATE" /> 
						     <span class="input-group-addon">
						      <a href="#" onclick="$('#datepicker02').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
				    <div class="col-3-12">
						<br>
						<input type="button" class="btn btn-primary" id="getdata" onclick="loadFollowUpData('getPhcFollowUpDataReports.htm')" value="Get Data">&nbsp;&nbsp;
						<input type="submit" class="btn btn-primary" id="exportdata" value="Export Data">
					</div><br>
					<div><br>
					</div>
				</div>
			</div>
		</div>

	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
           <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
		<br/>
	</div>
</div>
