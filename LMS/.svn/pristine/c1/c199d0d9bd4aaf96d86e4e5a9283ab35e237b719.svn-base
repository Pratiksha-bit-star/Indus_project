<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/HomeCountryTreatment/HTCempanelmentleadsbyFollowupdate.js"></script>
    <% String userName = (String)request.getSession().getAttribute("userName");
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Assign Leads","Record_id","First Name","Middle Name","Last Name","Treatment Requirement","EDD"," Country","State","City","Create Lead Date","Insurance Name","Email","Contact No"];
      var data    = ["record_id","record_id","Patient_Name","Middle_Name","Last_Name","Treatment_Requirement","EDD","Country","State_Name","City","lead_datename","Insurance_Name","Email","Contact_No"];
    </script>
       <h4 class="pageHeader">Empanelment Lead Reports</h4>
       <div class="mainpanel">
        <form id="validateform" method="POST" action="./exportEmpanelmentLeadsHtcbyFollowUp.xls">
           <div class="pageheaderforsearch" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                  <div class="col-3-12 ">Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate"  readonly="readonly"/>
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12 ">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"  readonly="readonly"/>
                       <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                    <div class="col-3-12 ">Lead Status<div class="input-group">
                    <select class="form-control" name="status" id="status">
                       <option value="All">All</option>
                       <option value="Convert">Convert</option>
	               <option value="Prospect">Prospect</option>
	                <option value="Submitted">Submitted</option>
	               <option value="Non Convert">Non Convert</option>
                   <option value="Not Valid">Not Valid</option>
                    </select><span class="input-group-addon"></span>  
                 </div></div>
                   <div class="col-2-11"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadEmpanelmentData('getEmpanelmentLeadsHtcbyfollowupDate.htm');" value="Get Data">&nbsp;
                     <%-- <sec:authorize url="/empanelmentdata">	 --%>					
                  	     <input type="submit"  class="btn btn-primary" id="emplExportDate" value="Export Data">
                     
                  </div>
                </div>
              </div>
                 <div class="media">
                <div class="media-body">
                   <div class="col-3-12 "><div class="input-group">
                      
                   </div></div>                           
                 </div> 
               </div> 
          </div>               
          </form>                                  
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="<%=context %>/images/loading2.gif">
         <div class="contentpanel">
           <div id="tableContainer" class="panel panel-primary-head">
             <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
           </div>           
             <br /> 
<%--              <%@ include file="HTCNewEmpanelmentLead.jsp" %>          
 --%>         </div>
     </div>