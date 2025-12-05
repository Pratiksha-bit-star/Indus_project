<%@ include file="../HeaderWithLeftPanel.jsp"%>

<script src="<%=context%>/js/master.js"></script>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "Username", "Username", "Session ID","Creation Time", "Last Access Time", "Used Time","Inactive Time","TTL"];
	var data =    [ "prin.username", "prin.username", "sess","creationTime","lAccess","usedTime","inactiveTime","ttl" ];

	$(document).ready(function() {
		loadDataIntoMasterTable('getLoggedUsers.htm', 'LoggedUsers');
	});
</script>
<h4 class="pageHeader">Logged In Users</h4>
<div class="mainpanel">
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif" />
	<div class="contentpanel">
	<form id="masterForm" method="GET" action="">
		<!-- <div class="pageheader" id="pageheader2" style="height: 200px;">
			<div class="media"> -->
				<div class="media-body">
					<div class="col-3-12">
						<br>
						<label style="margin-top: 5px;" id="actionInfo"></label>
					</div>
				</div>
			<!-- </div>
		</div> -->
		<input type="hidden" name="sess" id="sess" />
		<input type="button" class="btn btn-primary" id="getdata" onclick="loadDataIntoMasterTable('getLoggedUsers.htm', 'LoggedUsers')" value="Get Data" style="margin-left:500px; margin-top:10px;" />
		<input type="button" class="btn btn-primary" id="insertRecord" onclick="sendAction('getLoggedUsers.htm','expire')" value="Invalidate" style=" margin-top:10px;" />
	</form>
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
<%@ include file="../New_Form.jsp"%>
