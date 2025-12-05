<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/phc/boactivity.js"></script>
<% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
    	  
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
        var headersParent = ["Activity Record ID","Activity Id","Activity Date","Activity Type","Activity Name","Venue","PHC Team Location","No Of Guests","City ","Creation Date","Created By"];
	    var dataParent    = ["record_id","activityid","activity_date","activitytype","activity_name","location","group_location","guestscount","cityname","creation_datetime","created_by"];
	    var headersChild = ["Activity Record ID","Activity Id","Activity Date","Activity Type","Activity Name","Venue","PHC Team Location","No Of Guests","City ","Creation Date"];
	    var dataChild    = ["record_id","activityid","activity_date","activitytype","activity_name","location","group_location","guestscount","cityname","creation_datetime"];

    </script>
<h4 class="pageHeader">Business Opportunity Activity</h4>
<div class="mainpanel">
	<form id="validateform" method="POST"
		action="./exportActivityReport.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="datepickerForPHC" name="startdate" readonly="readonly" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#datepickerForPHC').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"id="datepicker0" name="enddate" readonly="readonly" /> 
							<span class="input-group-addon">
							<a href="#"onclick="$('#datepicker0').datepicker('show'); return false"><i
							class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<input  type="hidden" placeholder="childStatus" name="childStatus" id="childStatus" >
					<div class="col-2-11">
						<br> <input type="button" class="btn btn-primary"id="GetData1" onclick="loadActivityData('getActivityList.htm');"value="Get Data">&nbsp;&nbsp;&nbsp;&nbsp;
						<sec:authorize url="/PHC/exportdata">
							<input type="submit" class="btn btn-primary" id="exportdata"value="Export Data">
						</sec:authorize>
						<sec:authorize url="/phc/createActivity.nl">						
                  	 &nbsp;<input type="button" class="btn btn-primary"
								id="createactivity" value="Create Activity">
						</sec:authorize>

					</div>
				</div>
			</div>

		</div>
		<!-- pageheader3 -->


	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context %>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->

			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>

		</div>
		<!-- panel -->
		<br />
		<!-- panel -->
		<!-- panel -->

	</div>
	<!-- contentpanel -->
</div>
<!-- mainpanel -->
<%@ include file="./boactivityform.jsp"%>
