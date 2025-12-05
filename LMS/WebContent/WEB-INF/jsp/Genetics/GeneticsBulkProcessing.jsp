<%@ include file="../HeaderWithLeftPanel.jsp" %>


 <script src="<%= context%>/js/genetics/geneticsreportbulk.js"></script>  
  <script src="<%= context%>/js/genetics/geneticsreport.js"></script>  

    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 

   
<h4 class="pageHeader">Genetics Reports Bulk Processing</h4>
<div class="mainpanel">
	<form id="geneticsreportsbulkprocessing" method="GET">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-2-12">
						Report version
						<div class="input-group">
						<select class="form-control" name="version_type" id="version_type" onchange="checkVersion(this)">
                        <option value="v2" selected>Version 2</option>
                        <option value="v2.1">Version 2.1</option>
                     </select>
		                </div>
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
					<div class="col-3-12 one-line-div last">
					<!-- <input type="button" class="btn btn-primary spacing-btn" id="GetData" onclick="GenerateBulkSet();" value="Bulk Processing"> -->
					<input type="button" class="btn btn-primary spacing-btn" id="SetPerm" onclick="SetPermission();" value="Bulk Permission">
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

