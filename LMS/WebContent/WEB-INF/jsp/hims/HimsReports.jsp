<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/hims/himsreport.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      $(document).ready(function(){
    	   $('#hirtype')[0].selectedIndex = 0;
    	  	loadAgencyData('getHIMSReport.htm');
	});
    
    </script>             
       <h4 class="pageHeader">HIMS Reports</h4>
       <div class="mainpanel">
        <form id="himsreportform" method="POST" action="./exportHimsReports.xls">
           <div class="pageheader" id="pageheader1">
               <div class="media">
	                 <div class="media-body"> 
		                  <div class="col-3-12 ">Start Date <div class="input-group">
		                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="HIMS_Start_Date" name="startdate" readonly="readonly"/>
		                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#HIMS_Start_Date').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
		                   </div></div>
		                   <div class="col-3-12 ">End Date<div class="input-group">
		                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="HIMS_END_Date" name="enddate" readonly="readonly"/>
		                       <span class="input-group-addon"><a href="#" onclick="$('#HIMS_END_Date').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
		                   </div></div>
		                   
		               	 <div class="col-3-12 ">Report Type
							<div class="input-group">
								<select id="hirtype" class="form-control valid" name="hirtype">
									<option value="ALLHIR">All</option>
									<option value="HIRIHP" >IHP Report</option>
									<option value="HIRDLPL" selected>DRL Report</option>
								</select>
								<span class="input-group-addon"></span>
							</div>
						</div>
						<div class="col-3-12"><br>
			                <sec:authorize url="/hims/GetData">&nbsp;
			                 	<input type="button"  class="btn btn-primary" id="GetData1" onclick="loadAgencyData('getHIMSReport.htm');" value="Get Data">
			                 </sec:authorize>
			                 <sec:authorize url="/hims/ExportData">&nbsp;
			                 	<input type="submit"  class="btn btn-primary" id="himsexportdate" value="Export Data">
			                 </sec:authorize> 
		                 </div>  
	                  </div>
               </div>
            </div><!-- pageheader3 -->
         </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="<%=context %>/images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head" ><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
              
           </div><!-- contentpanel -->
       </div>
       
       <!-- -->

 