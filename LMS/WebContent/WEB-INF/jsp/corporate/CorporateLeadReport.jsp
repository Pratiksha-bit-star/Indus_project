<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/corporateleads/corporateleads.js"></script>
    <% String userName = (String)request.getSession().getAttribute("userName");
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %>
    <script>/* ,"Package Pitched",,"pkg_pitched","Lead Assigned Date","assignDate",,"Sub Status","substatus"*/
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Edit","Update Date","Next Followup Date","Current Followup Type","Next Followup Type","No Of FollowUps","Feedback","Contact Person","Contact No","Company Name","Designation","Email Id","City","No.Of.Employees","Query","Current Assignee","Assignee Name","Coverage Location","Product Name","Sub Product Name","Contract Value","Substatus","Status of Enquiry"," Reason for Status of Enquiry","Lead Arrival Date",
                    "MO Corporate ID", "Inquiry Type","Source","Source Through","Sources Site","Lead From","UTM Source","UTM Medium","UTM Campaign","UTM Term","UTM Group","UTM Device","Updated By","Update Date","To","CC","Subject","Body","Lead Type"];
      var data    = ["lmsRecordId","creationdate","followupDate","followup_type","next_followup_type","no_of_followups","closerremark","fullName","contactNo", "company_name","designation","emailId","city","no_of_emp","query","assignto","createdby","coverage_location","product","subproduct","contract_value","substatus","enquirystatus","statusreason","createdDate",
                    "mo_corporate_id","inquiry_type","source","sourceThrough","sourceSite","referer","utm_source","utm_medium","utm_campaign","utm_term","utm_group","utm_device","updatedBy","updatedDate","sendTo","cc","subject","body","corporate_lead_type"];
    </script>
     <h4 class="pageHeader">Corporate Leads Tracker</h4>
<div class="mainpanel">
   <form id="validateform" method="POST" action="./exportCorporateLeads.xls">
      <div class="pageheaderforsearch" id="pageheader1">
         <div class="media">
            <div class="media-body">
               <div class="col-3-12 ">
                  Start Date 
                  <div class="input-group">
                     <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate"  readonly="readonly"/>
                     <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker1').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                  </div>
               </div>
               <div class="col-3-12 ">
                  End Date
                  <div class="input-group">
                     <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"  readonly="readonly"/>
                     <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                  </div>
               </div>
               <div class="col-2-11">
                  <br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadCorporateData('getCorporateLeads.htm');" value="Get Data">&nbsp;
                  <%-- <sec:authorize url="/corporatedata"> --%>						
                     <input type="submit"  class="btn btn-primary" id="agencyExportDate" value="Export Data">
                  <%-- </sec:authorize> --%>
                  <%-- <sec:authorize url="/createcorporatelead"> --%>						
                     &nbsp;<input type="button"  class="btn btn-primary" id="createcorporatelead" value="Create Lead">
                     &nbsp;<input type="button"  class="btn btn-primary" id="assigncorporatelead"  onclick="Assign_Coporate_Lead();" value="Assign Lead">
                  <%-- </sec:authorize> --%>
               </div>
            </div>
            <!-- media body -->
         </div>
         <!-- media -->
         <div class="media">
            <div class="media-body">
               <div class="col-3-12 ">
                  Team Member
                  <div class="input-group">
                     <select class="form-control" name="caller_name" id="caller_name">
                        <option value="" selected>All</option>
                        <c:forEach items="${listEmpUname}" var="caller">
                           <c:set var="callerName" scope="session" value=" ${caller.value}"/>
                           <c:choose>
                              <c:when test ="${callerName eq loginuser}">
                                 <option selected value="${caller.key}">${caller.key}</option>
                              </c:when>
                              <c:otherwise>
                                 <option value="${caller.key}" >${caller.key}</option>
                              </c:otherwise>
                           </c:choose>
                        </c:forEach>
                     </select>
                     <span class="input-group-addon"></span>
                  </div>
               </div>
            </div>
         </div>
      </div>
      <!-- pageheaderforsearch -->               
   </form>
   <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="<%=context %>/images/loading2.gif">
   <div class="contentpanel">
      <div id="tableContainer" class="panel panel-primary-head">
         <!-- panel-heading -->
         <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
      </div>
      <!-- panel -->           
      <br /><!-- panel --><!-- panel -->   
      <%@ include file="NewCorporateLead.jsp" %>      
      <%@ include file="CorporateLeadAssignLeadForm.jsp" %>     
   </div>
   <!-- contentpanel -->
</div>
<!-- mainpanel -->