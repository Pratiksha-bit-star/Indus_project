<%@ include file="HeaderWithLeftPanel.jsp" %>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Mail Date","Subject","Message Body","Source","Type","From","To","CC","RECEVIED_INFO"];
      var data    = ["record_id","mailDate","subjectmessage","emailmessage","source","mailType","frommessage","tomessage","ccmessage","receviedfrom"];
    </script>             
       <h4 class="pageHeader">Info / CC Mail - Pending</h4>
       <div class="mainpanel">
        <form id="validateform" method="GET" action="./exporthistory.xls">
           <div class="pageheader" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                   <div class="col-3-12" style="width:20% !important">Start Date <div class="input-group">
                   <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12" style="width:20% !important">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"/>
                       <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12" style="width:20% !important">Source<div class="input-group">
                     <select class="form-control" name="source" id="source">
                       <option value="" selected>All</option>
                       <option value="Email-Info">Email-Info</option>
                       <option value="Email-CC">Email-CC</option>
                       <option value="Other">Other</option>
                     </select><span class="input-group-addon"></span>
                   </div></div>
                   <div class="col-3-12" style="width:20% !important">Mail Type<div class="input-group">
                      <select class="form-control" name="mailType" id="mailType">
		                 <option value="" selected>All</option>
		                 <option value="internal">internal</option>
		                 <option value="external">external</option>
		              </select><span class="input-group-addon"></span>
                   </div></div>
                  <div class="col-3-12" style="width: 20% !important"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getMailInfo.htm');" value="Get Data">
                  </div> 
                   </div>
               </div><!-- media -->
           </div><!-- pageheader3 -->
                               
           <input type="hidden" name="status">
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head" ><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
               <%@ include file="AssignLeadForm.jsp" %>
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>
