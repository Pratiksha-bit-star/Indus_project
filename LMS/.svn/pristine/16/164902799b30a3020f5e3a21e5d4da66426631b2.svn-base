<%@ include file="HeaderWithLeftPanel.jsp" %> 
    <script type="text/javascript">
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Status","Sub Status","Follow Up Date","Lead Date","Source","Client Name","Contact No.","Alternate No","City","Email","Query","Age","Gender",
                     "Caller Name","Assigned Date","Source Through","Open/Close","Closure Remark","Distributed To","Package Pitched","Family Package Pitched","Count","Customer Rating","Covid-19 Status","100ML (100_Box_Qty)","200ML (50_Box_Qty)","500ML (20_Box_Qty)","1LTS (10_Box_Qty)",
                     "5LTS (2_Box_Qty)","10LTS (1_Box_Qty)","Total Box Qty","Pincode","Slot","Booking Date","Address"];
      var data    = ["record_id","status","substatus","followdate","ldate","source","clientname","contno","alternateno","city","email","query","age","gender",
                     "callername","assigndate","sourth","openclosed","closure_remark","distruby","pkg_pitched","pkg_pitched_status","pkg_pitched_count","rateCust","covid_19_result","s_100_ML","s_200_ML","s_500_ML","s_1_LTS",
                     "s_5_LTS","s_10_LTS","total_box_qty","PINCODE","SLOT","BOOKING_DATE","ADDRESS"];
      
     window.onload = function() { checkDateSimilar(); }
     
     jQuery(document).ready(function(){
    	 
     	loadDataIntoTable('getDataByFollowUp.htm');
     	
      });
    </script>           
     <h4 class="pageHeader">Lead Report - Search By FollowUp Date</h4>   
     <div class="mainpanel">
      <form id="validateform" method="GET" action="./exportfollowuphistory.xls">
         <div class="pageheaderforsearch" id="pageheader1">
             <div class="media">
               <div class="media-body">
                 <div class="col-3-12 ">Start Date <div class="input-group">
                    <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" onchange="checkDateSimilar();"/>
                     <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                 </div></div>
                 <div class="col-3-12 ">End Date<div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" onchange="checkDateSimilar();"/>
                     <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                 </div></div>
                  <div class="col-2-12" id="followuptime">FollowUp Time<div class="input-group">
						<select id="timesearchparam" class="form-control" name="timesearchparam">
						<option value="all">All</option>
						<option value="08:00">08:00</option>
						<option value="09:00">09:00</option>
						<option value="10:00">10:00</option>
						<option value="11:00">11:00</option>
						<option value="12:00">12:00</option>
						<option value="13:00">13:00</option>
						<option value="14:00">14:00</option>
						<option value="15:00">15:00</option>
						<option value="16:00">16:00</option>
						<option value="17:00">17:00</option>
						<option value="18:00">18:00</option>
						<option value="19:00">19:00</option>
						<option value="20:00">20:00</option>
						</select>
                    <span class="input-group-addon"></span>  
                   </div></div>
               <div class="col-2-12" style="width:33%;"><br>
               <sec:authorize url="/followupGetData.htm"> 
                   <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getDataByFollowUp.htm');" value="Get Data" >
               </sec:authorize>
               <sec:authorize url="/followupExportData.htm"> 
                   &nbsp;<input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data">
               </sec:authorize>
               <sec:authorize url="/followupAssignLead.htm">
                   &nbsp;<input type="button"  class="btn btn-primary" id="assignLeads" onclick="check();" value="Assign Leads">
               </sec:authorize>
                </div>
               </div>
             </div>

             <div class="media">
               <div class="media-body"> 
                 <div class="col-2-12 ">Caller Name <div class="input-group">
                    <select class="form-control" name="caller_name" id="caller_name">   
                      <c:forEach items="${listEmp}" var="caller">
                     <c:choose>
                         <c:when test ="${caller eq loginuser}">
                             <option selected value="${caller}">${caller}</option>
                         </c:when>
                         <c:otherwise>
                             <option value="${caller}" >${caller}</option>
                         </c:otherwise>
                     </c:choose>
                      </c:forEach>
                    </select><span class="input-group-addon"></span>
                 </div></div>
                 <div class="col-2-12 ">Lead Status<div class="input-group">
                    <select class="form-control" name="lead_status" id="lead_status">
                       <option value="all">All</option>
                       <option value="open">Open</option>
                       <option value="close">Close</option>
                    </select><span class="input-group-addon"></span>  
                 </div></div>

                 <div class="col-2-12">Sources<div class="input-group">
                   <select class="form-control" name="sources" id="sources">
                   <option value="all" selected>All</option>
                      <c:forEach items="${listsour}" var="sources">
                     <option value="${sources}">${sources}</option>
                      </c:forEach>
                   </select><span class="input-group-addon"></span>
                 </div></div>
                 
                 <div class="col-2-12">Sub Status<div class="input-group">
                    <select class="form-control" name="listsustatus" id="listsustatus">
		              <option value="all" selected>All</option>
		              <c:forEach items="${listsustatus}" var="subStatus">
		                <option value="${subStatus}">${subStatus}</option>
		              </c:forEach>
		            </select><span class="input-group-addon"></span>
                   </div></div>
       
                 </div>
             </div><!-- media -->
         </div><!-- pageheader3 -->
                             
         <input type="hidden" name="status">
        </form> 
        <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
         <div class="contentpanel">
           <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                 
             <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

           </div><!-- panel -->           
             <br /><!-- panel --><!-- panel -->   
               <%@ include file="AssignLeadForm.jsp" %>               
         </div><!-- contentpanel -->
     </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>  

