<%@ include file="../HeaderWithLeftPanel.jsp"%>
<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------

	function loadGeneticsData(link) {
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
									"BENEFICARY_ID", "EHR_ID",
									"NAME", "AGE", "GENDER",
									"CELL NO", "EMAIL" ];
							var data = [ "ACTION", "BARCODE", "BENEFICARY_ID",
									"EHR_ID", "NAME", "AGE",
									"GENDER", "CELL_NO",
									"EMAIL" ];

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
										"render" : function(data, type, row) // This function adds view radio button in status column if record id is present
										{
											return '<div onclick=getDataforAction()><input id=showpdf type=radio value="ACTION" name=checkbutton/></div>';
										}
									} ],
							paging : true,
							responsive : true,
							"autoWidth" : false,
							"scrollY" : 500,
							"scrollX" : true,
							"data" : response,
							"columns" : datatableColumns,
							"bSort" : true,
							"order" : [ [ 0, "asc" ] ],
							stateSave : false,
							//"aDataSort":null,
							"bDestroy" : true,
							"pageLength" : 100,
							"bProcessing" : true,
							"deferRender" : true
						});
	}
	function getDataforAction() {
		document.getElementById("emailupdateform").style.display = "block";
	}
	function Closepopup() {
		document.getElementById("emailupdateform").style.display = "none";
	}
	function ValidateEmail() {
		var email_id = document.getElementById("email_id").value;
		console.log(email_id);
		var mailformat = /^([0-9a-zA-Z]([-_\\.]*[0-9a-zA-Z]+)*)@([0-9a-zA-Z]([-_\\.]*[0-9a-zA-Z]+)*)[\\.]([a-zA-Z]{2,9})$/;
		if (email_id.match(mailformat)) {
			alert("Valid email address!");
			updateEmailId('UpdateEmailIdIDAgainstBarcode.htm');
		} else {
			alert("You have entered an invalid email address!");
		}
	}
	function updateEmailId(link) {
		var version_type = document.getElementById("version_type").value;
		//var language = document.getElementById("ReportStatusLanguage").value;
		var barcode = document.getElementById("barcode").value;
		var email_id = document.getElementById("email_id").value;
		$.ajax({
			type : "GET",
			url : link,
			data : {
				barcode : barcode,
				version_type : version_type,
				email_id : email_id
			},
			async : false,
			success : function(data) {

				console.log(data);
				alert("Email ID Updated Successfully");
			},
			error : function(response) {
				alert("someythibg went wrong");
			}
		});
	}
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

#emailupdateform {
	max-width: 300px;
	padding: 20px;
	background-color: #fff;
}

#emailupdateform input[type=text] {
	width: 100%;
	padding: 15px;
	margin: 5px 0 20px 0;
	border: none;
	background: #eee;
}
</style>

<h4 class="pageHeader">Genetics Email Id Update</h4>
<div class="mainpanel">
	<form id="geneticsreports" method="GET">
		<div class="pageheader" id="pageheader1" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						Report version
						<div class="input-group">
							<select class="form-control" name="version_type"
								id="version_type">
								<option value="v1">Version 1</option>
								<option value="v2" selected>Version 2</option>
								<option value="v2.1">Version 2.1</option>
								<option value="v2.2">Version 2.2</option>
								<option value="v2.3">Version 2.3</option>
								<option value="v2.4">Version 2.4</option>
							</select>
						</div>
					</div>
					<!-- <div class="col-3-12 ">
						Language
						<div class="input-group select">
							<select id="ReportStatusLanguage" class="form-control valid"
								name="ReportStatusLanguage">
								<option value="English" selected>English</option>
								<option value="Marathi">Marathi</option>
								<option value="Hindi">Hindi</option>
							</select>
						</div>
					</div> -->
					<div class="col-6-12 ">
						Barcode
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="barcode"
								type="text" class="form-control" placeholder="Enter Barcode"
								name="barcode" />
						</div>
					</div>
					<div class="col-12 one-line-div">
						<input type="button" class="btn btn-primary spacing-btn"
							id="GetData"
							onclick="loadGeneticsData('getGeneticDataForEmailIdUpdate.htm');"
							value="Get Data">
					</div>
					<!-- <div class="col-12 one-line-div last">
						<input type="button" style="display: none;"
							class="btn btn-primary spacing-btn" id="openForm" name="openForm"
							value="OPEN FORM" onclick="openForm()">
					</div> -->
				</div>
	</form>
	<form id='emailupdateform' style='display: none'>
		<div class="media">
			<div class="media-body">
				<img id="closeSummary"
					src="<%=request.getContextPath()%>/images/3.png"
					onclick="Closepopup();" class="custom" />
				<h3>
					<label style="width: 100%; padding: 0">Email Id Update</label>
				</h3>
				<div class="col-3-12" style="width: 100%; padding: 0"
					id="weight_div">
					<div class="input-group" style="display: inherit;">
						<input type="text" class="form-control"
							placeholder="Enter New Email Id" name="email_id" id="email_id" />
					</div>
				</div>
				<input type="button" class="btn btn-primary " id="Update Email"
					name="Update Email" value="Update Email"
					onclick="ValidateEmail();">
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

