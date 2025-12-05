<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/agencyleads/agencyleads.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["LMS Record ID","Name","Age","Gender","Cell No.","Email","Query","Source","Source Through","City","Creation Date",
                      "Created By","Sources Site","Lead From","UTM Source","UTM Medium",
                      "UTM Campaign","UTM Term","UTM Group","UTM Device","OTP Verified","Lead Date","Assign Date","Sub Status","Followup Date","Status","Lead Status",
                      "Valid/Invalid","Closure Reason","Pacakge Pitched","Pincode","Slot","Booking Date","Address"];
      
      var data    = ["lmsRecordId","fullName","age","gender","contactNo","emailId","query","source","sourceThrough","city","createdDate",
                     "createdBy","sourceSite","referer","utm_source","utm_medium",
                     "utm_campaign","utm_term","utm_group","utm_device","otpv","leadDate","assignDate","substatus","followupDate","Status","leadStatus",
                     "ValidInvalid","ValidInvalidReason","Pkg_pitched","PINCODE","SLOT","BOOKING_DATE","ADDRESS"];
    </script>             
       <h4 class="pageHeader">Agency Leads Tracker</h4>
       <div class="mainpanel">
        <form id="validateform" method="POST" action="./exportAgencyLeads.xls">
           <div class="pageheader" id="pageheader1">
               <div class="media">
                 <div class="media-body"> 
                  <div class="col-3-12 ">Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly"/>
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12 ">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly"/>
                       <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>                 
                      <div class="col-2-11"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadAgencyData('getAgencyLeads.htm');" value="Get Data">&nbsp;
                      <input type="submit"  class="btn btn-primary" id="agencyExportDate" value="Export Data">
                 <sec:authorize url="/createAgencyLead">						
                  	 &nbsp;<input type="button"  class="btn btn-primary" id="createaglead" value="Create Lead">
                  </sec:authorize> 	
                
                <%--    <c:choose>
		           		<c:when test="${param.status != 'pending'}">
		                	<input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data" />
		                </c:when> 
		           </c:choose>   --%>            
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
       </div><!-- mainpanel -->
 <%@ include file="NewAgencyLead.jsp" %>