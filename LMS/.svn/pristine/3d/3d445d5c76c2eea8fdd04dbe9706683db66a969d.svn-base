<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script>
	function showLoadingImage() {
		document.getElementById('loadingImage').style.display = 'block';
	}
	function sendAction() {
		$.ajax({
			type : "POST",
			dataType : 'json',
			url : "sendWhatsAppNotificationForUpselling",
			success : function(response) {
				alert('Notification Sent Successfully');
				location.reload();
			},
			error : function(response) {
				alert("Action cannot be performed.");
			}
		});
	}
</script>
<style>
</style>
<h4 class="pageHeader">IndusHealthPlus - Upselling WhatsApp Console</h4>
<form id="sendUpsellingWhatsApp" method="POST"
	action="./exporthistory.xls">
	<div class="mainpanel">
		<div class="pageheader" id="pageheader2" style="height: 370px;">
			<div class="media">
				<div class="media-body"></div>
			</div>
			<div class="media">
				<div class="media-body"></div>
			</div>
			<div class="media">
				<div class="media-body">
					<input id="sendNotification" onclick="sendAction()"
						style="width: 30%; height: 35px; margin-left: 37%;"
						value="Send Notificaion For Upselling" class="btn btn-primary"
						tabindex="11" type="button">
				</div>
			</div>
			<br>
			<div>
				<br> <label style="margin-top: 5px;" id="actionInfo"></label>
			</div>
		</div>
	</div>
	<!-- pageheader3 -->
	<input type="hidden" name="recordID" id="recordID">
</form>
<img id="loadingImage"
	style="position: fixed; top: 50%; left: 50%; display: none;"
	src="../images/loading2.gif">
<div class="contentpanel"
	style="margin-left: 233px; margin-top: -125px;">
	<div id="tableContainer" class="panel panel-primary-head">
		<!-- panel-heading -->
		<table id="exRowTable"
			class="table table-striped table-bordered responsive"></table>
	</div>
	<!-- panel -->
</div>