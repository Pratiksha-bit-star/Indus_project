<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/mswipe/mswipefollowup.js"></script>  
 <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }    
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["Record ID","Creation Date","Member Id","Followup_Status","Remarks","Latitude","Longitude","Address","Area","City","State","Country","Pincode","RID","Name","EmpID"];
      var data    = ["record_id","creation_date","member_id","followup_status","remarks","latitude","longitude","address","area","city","state","country","pincode","r_id","name","empID"];
           
    </script> 
      <style>
    	.error {
		    color:red;  /* red */
		}
    	/* .valid {
    		color:#009900;
		} */
     </style>  
             
       <h4 class="pageHeader">MSwipe Followup Report</h4>
        <div class="mainpanel">
        <form id="validateformMswipe" action="./exportgetfollowuphistory.xls">
           <div class="pageheaderforsearch" id="pageheader1">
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
                  <div class="col-3-12 " style="width: 190px">Member Id <div class="input-group">
                   <input type="text" class="form-control" placeholder="Member Id" name="mmid" />
                  </div></div>
                  
                  <div class="col-3-12" style="width: auto"><br>
                  <sec:authorize url="/mswipe/mswipefollowupGetData">
                     <input type="button"  class="btn btn-primary" id="getFollowupButton" value="Get Data">
                  </sec:authorize>
                  </div>
                  <div class="col-3-12" style="width: auto"><br>
                  <sec:authorize url="/mswipe/mswipefollowupGetData">
                     <input type="submit"  class="btn btn-primary" id="getFollowupButton" value="Export">
                  </sec:authorize>
                  </div>
                 </div>
               </div>
              
           </div><!-- pageheader3 -->
                               
          <!--  <input type="hidden" name="status"> -->
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head" ><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
            
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
       <%@ include file="../New_Form.jsp" %>
