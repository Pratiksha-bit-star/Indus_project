<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%=context%>/js/master.js"></script>
<script>
var headers =  ["Record ID", "TITLE", "CATEGORY", "CATEGORY_TYPE","DOMAIN_NAME",
			    "SMALL_DESCRIPTION", "DETAIL_DESCRIPTION", "PDF_URL","PAGE_IMAGE","SLIDER_IMAGE","SLIDER_THUMB",
			    "URL","CREATION_DATE","PRIORITY", "META_TITLE", "META_DESCRIPTION", "METE_KEYWORDS", "ENABLED","RECORD_ID" ];
	var data = ["recordID","TITLE", "CATEGORY", "CATEGORY_TYPE","DOMAIN",
			    "SMALL_DESCRIPTION", "DETAIL_DESCRIPTION", "PDF_URL","PAGE_IMAGE","SLIDER_IMAGE","SLIDER_THUMB", "URL",
			    "CREATE_DATE","PRIORITY","META_TITLE", "META_DESC", "META_KEYWORDS", "ENABLED","recordID"];

	$(document).ready(function() {
		document.getElementById('tableView').style.display = 'block';
		document.getElementById('createView').style.display = 'none';
		$("#datepicker01").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		$("#datepicker02").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		$("#masterForm").validate({
			errorClass : "error",
			rules : {
				URL : {
					required : true,
					isEndWithSpace : true,
					NoSpace : true,
					isHtmlFile : true,
					notMoreThanOneDot : true
				},
				HEADER_NAME : {
					required : true,
				},
				SHORT_DESC : {
					required : true,
				},
				LONG_DESC : {
					required : true,
				},
				CREATE_DATE:{
					required : true
				},
				PRIORITY :{
					required : true
				},
				META_TITLE : {
					isEndWithSpace : true,
					ckeckSpace : true
				},
				META_DESC : {
					isEndWithSpace : true,
					ckeckSpace : true
				},
				META_KEYWORDS : {
					isEndWithSpace : true,
					ckeckSpace : true
				},
				/* PDF_URL : {
					required : true,
					isPdfFile : true,
				},
				PAGE_IMAGE : {
					required : true,
				},
				SLIDER_IMAGE : {
					required : true,
				},
				SLIDER_THUMB : {
					required : true,
				},
 */
			},
			 messages: {
				 HEADER_NAME : "Please Enter Header Name",
				 URL : "Please Enter URL",
  	             EMI_INT : "Please Enter Interest Rate",
  	             SHORT_DESC : "Please Enter Short Discription",
  	             LONG_DESC : "Please Enetr Long Discription",
  	             CREATE_DATE: "Please Enter Date",
  	             PRIORITY: "Please Enter Priority"
       				  }
		});
	
	});
	function checkMailType(Type)
	{
		if(Type.value=='Browse' || Type=='Browse')
		{
		document.getElementById("masterForm").reset();
		javascript:location.reload(true)
		}
		else if(Type.value=='Import' || Type=='Import')
		{
		document.getElementById("masterForm").reset();
		$("#actionInfo").text("");
		$("#datepicker01").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		$("#datepicker02").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		document.getElementById("import").checked = true;
		document.getElementById('createView').style.display = 'block';
		document.getElementById('tableView').style.display = 'none';
		document.getElementById('insertbutton').style.display = 'block';	
		document.getElementById('updatebutton').style.display = 'none';   
		document.getElementById('resetdiv').style.display = 'block';
		document.getElementById('backbutton').style.display = 'none';
		document.getElementById('browseFilesDiv').style.display = 'block';
		}
		else if(Type.value=='Update' || Type=='Update')
		{
		document.getElementById('createView').style.display = 'block';
		document.getElementById('tableView').style.display = 'none';
		document.getElementById('insertbutton').style.display = 'none';	
		document.getElementById('updatebutton').style.display = 'block';
		document.getElementById('backbutton').style.display = 'block';
		document.getElementById('resetdiv').style.display = 'none';
		document.getElementById('browseFilesDiv').style.display = 'block';
		}
	}
	function clearFun()
	{
		document.getElementById("masterForm").reset();
		document.getElementById("import").checked = true;
		$("#datepicker01").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		$("#datepicker02").datepicker({
			dateFormat : 'dd-mm-yy',
			onSelect : function(datetext) {

				$('#datepicker01').val(datetext);
			}
		}).datepicker('setDate', new Date());
		$("#actionInfo").text("");
	}
	function backFunction()
	{  
		checkMailType('Browse');
	}
	loadDataIntoMasterTable('getNewsUpdate.htm', 'IHP_NEWS_FOR_MARCOM');
</script>
<style>
.error {
	color: red;
}
</style>
<h4 class="pageHeader">News Marcom</h4>
<div class="mainpanel">
	<form id="masterForm" method="POST" enctype="multipart/form-data"
		action="./getNewsUpdate.htm">
		<div class="pageheader" id="pageheader2"
			style="padding: 5px; padding-left: 15px; border-bottom: 1px solid #eee; padding-bottom: 20px; height: 1000px;">
			<div class="col-3-12" id="radiodiv" style="width:30%;color:black">
	     Type of View
			<div class="input-group">
				<input type="radio" id="table" name="dataorgraph"
								onclick="checkMailType(this);" value="Browse"
								checked>&nbsp;Browse&nbsp;&nbsp;
								<input type="radio" id="import"
								name="dataorgraph"
								onclick="checkMailType(this);" value="Import">
							    Import&nbsp;							
			</div> 
			<br>
			</div>
		
			<div class="media" style="display:none;color:black" id="createView">
				<div class="media-body">
					<div class="col-3-12 ">
						Header Name
						<div class="input-group">
							<input id="HEADER_NAME" type="text" class="form-control"
								placeholder="Enter Header Name" name="HEADER_NAME" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						URL
						<div class="input-group">
							<input id="URL" type="text" class="form-control"
								placeholder="Enter URL" name="URL" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy"
								id="datepicker01" name="CREATE_DATE" /> <span
								class="input-group-addon"> <a href="#"
								onclick="$('#datepicker01').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
							</a>
							</span>
						</div>
					</div>
					<div class="col-3-12 ">
						Priority
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy"
								id="datepicker02" name="PRIORITY" /> <span
								class="input-group-addon"> <a href="#"
								onclick="$('#datepicker01').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
							</a>
							</span>
						</div>
					</div>
				</div>
				&nbsp;
				<div class="media-body">
					<div class="col-3-12">
						Category
						<div class="input-group">
							<select class="form-control" name='CATEGORY' id='CATEGORY'>
								<option value="NEWS">NEWS</option>
								<option value="AWARDS">AWARDS</option>
								<option value="TESTIMONIALS">TESTIMONIALS</option>
								<option value="EVENT">EVENT</option>
								<option value="CONFERENCE">CONFERENCE</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Category Type
						<div class="input-group">
						<select class="form-control" name="CATEGORY_TYPE" id="CATEGORY_TYPE">
								<option value="Indus News" selected>Indus News</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<!-- <div class="col-3-12 ">
						Publisher
						<div class="input-group">
							<input id="PUBLISHER" type="text" class="form-control"
								placeholder="Enter publisher" name="PUBLISHER" /><span
								class="input-group-addon"></span>
						</div>
					</div> -->
					<div class="col-3-12 " >
						Domain Name
						<div class="input-group">
							<select class="form-control" name='DOMAIN' id='DOMAIN'>
								<option value="IHP">Indus Health Plus</option>
								<option value="IS">Indusites</option>
								<option value="IHPIS">Both</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Enabled
						<div class="input-group">
							<select class="form-control" name="ENABLED" id="ENABLED">
								<option value="0" selected>False</option>
								<option value="1">True</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
				</div>
				&nbsp;
				<div class="media-body" id="browseFilesDiv" style="display:none">
					<div class="col-3-12 " style="width: 25%">
						PDF File
						<div class="input-group">
							<input id="PDF_URL" type="file" class="form-control"
								name="PDF_URL" multiple/>
						</div>
					</div>
					<div class="col-3-12 " style="width: 25%">
						Page Image
						<div class="input-group">
							<input id="PAGE_IMAGE" type="file" class="form-control"
								name="PAGE_IMAGE" multiple/>
						</div>
					</div>
					<div class="col-3-12 " style="width: 25%">
						Slider Image
						<div class="input-group">
							<input id="SLIDER_IMAGE" type="file" class="form-control"
								name="SLIDER_IMAGE" />
						</div>
					</div>
					<div class="col-3-12 " style="width: 25%">
						Thumb Image
						<div class="input-group">
							<input id="SLIDER_THUMB" type="file" class="form-control"
								name="SLIDER_THUMB" />
						</div>
					</div>
				</div>
				&nbsp;
				<div class="media-body">
					<div class="col-3-12 ">
						Short Description
						<div class="input-group">
							<textarea id="SHORT_DESC" placeholder="Enter Short Description"
								name="SHORT_DESC"
								style="width: 1046px; height: 84px; margin: 0px;"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<!-- <div class="col-3-12 " style = "margin-left: 25%;">
						Domain Name
						<div class="input-group">
							<select class="form-control" name='DOMAIN' id='DOMAIN'>
								<option value="IHP">Indus Health Plus</option>
								<option value="IS">Indusites</option>
								<option value="IHPIS">Both</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div> -->
				</div>
					&nbsp;
				<div class="media-body">
				<div class="col-3-12 ">
						Long Description
						<div class="input-group">
							<textarea id="LONG_DESC" placeholder="Enter Long Description"
								name="LONG_DESC"
								style="width: 1046px; height: 181px; margin: 0px;"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>	
					</div>			
				<div class="media-body">
					<div class="col-3-12">
						<br>
						<div id="updatebutton" style="display:none">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="button"
							class="btn btn-primary" id="updatePdfImage"
							onclick="sendAction('getNewsUpdate.htm','update')" value="Update">&nbsp;
						</div>
						<div id="insertbutton" style="display:none"><input type="button" style="margin-left:27px;" class="btn btn-primary" id="insertPdfImage"
							onclick="sendAction('getNewsUpdate.htm','insert')" value="Insert">
						</div>
						<div id="backbutton" style="display:none">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="button"
							class="btn btn-primary" id="backoption" style="margin-left:86px;margin-top:-51px;"
							onclick="backFunction()" value="Back">&nbsp;
						</div>
						<div id="resetdiv"><input type="button" style="margin-left:101px;margin-top:-49px;" class="btn btn-primary" id="resetButton"
							onclick="clearFun()" value="Clear">
						</div>
							<label style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
					</div>
				</div>
			</div>
		</div>
		<input type="hidden" name="recordID" id="recordID">
	</form>
	<img id="loadingImage"
		style="position: fixed; top:50%; left:50%; display: none;"
		src="../images/loading2.gif">
	<div class="contentpanel" id="tableView" style="margin-top: -84%;display:none;">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br/>
	</div>
</div>

