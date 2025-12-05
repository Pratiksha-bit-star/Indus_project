<%@ include file="../HeaderWithLeftPanel.jsp"%>
 <script src="<%= context%>/js/corporateleads/CorpoSearchByHistory.js"></script>
   <script type="text/javascript">
   <% String userName = (String)request.getSession().getAttribute("userName");
   if(userName == null || userName.isEmpty())
   {
   	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
   }
   %>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","Status","Sub Status","Follow Up Date","Lead Date","Source","Client Name","Contact No.","Alternate no","City","Email","Query","Age","Gender",
                     "Caller Name","Assigned Date","Source Through","Open/Close","Closure Remark","Distributed By","Enabled","Company","No of Emplyee"];
      var data    = ["record_id","status","substatus","followdate","ldate","source","clientname","contno","alternateno","city","email","query","age","gender",
                     "callername","assigndate","sourth","openclosed","closure_remark","distruby","enable","company","noofemp"];
     
     </script>
     <style>
    	.error {
		    color:red;
		}
	</style>
    <h4 class="pageHeader">Corporate Lead Report - Search By Email/Phone no.</h4>
    <div class="mainpanel">
     <form id="validateform">
        <div class="pageheaderforsearch" id="pageheader2">
            <div class="media">
              <div class="media-body">
                <div class="col-3-12 " style="width: 260px">Mobile No <div class="input-group">
                   <input type="text" class="form-control" placeholder="Enter Mobile No." name="mobno" />
                </div></div>
                <div class="col-3-12 " style="width: 260px">Email Id<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Email Id" name="email"/>
                </div></div>
                <div class="col-3-12 " style="width: 210px">Record Id<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Record Id" name="recordId"/>
                </div></div>
                <div class="col-3-12 " style="width: 210px">Name<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Name" name="clientname"/>
                </div></div>
               <div class="col-2-11" style=" margin-top: 50px; position: absolute;"><br>
                  <input type="button"  class="btn btn-primary" id="getCorporateHistoryButton" value="Get Data">
                  &nbsp <input type="button"  class="btn btn-primary" id="CorporateassignLeads" onclick="checkCorporateHistory();" value="Assign Leads">
               </div>
              </div>
            </div>
        </div>
                            
        <input type="hidden" name="status"> 
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
        <div class="contentpanel">
          <div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
          </div>         
            <br />
             <%@ include file="NewCorporateLead.jsp" %>      
             <%@ include file="CorporateLeadAssignLeadForm.jsp" %>  
        </div>
    </div>
    