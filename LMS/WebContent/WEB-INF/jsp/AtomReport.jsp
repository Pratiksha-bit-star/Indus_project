<%@ include file="HeaderWithLeftPanel.jsp" %>
<link href="<%= context%>/css/tr-style.default.css" rel="stylesheet">
   <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["TXN_ID", "ATOM_TXN_ID", "RESERVATION_ID", "HOTEL_ID", "CALLER_ID", "CALL_TYPE", "PAYMENT_TYPE",
                     "CARD_NUMBER", "AMOUNT", "TXN_DATETIME","TXN_STATUS", "REASON", "CHANNEL_TYPE", "PG_TXN_ID", "AUTH_CODE"];
      var data    = ["TXN_ID", "ATOM_TXN_ID", "RESERVATION_ID", "HOTEL_ID", "CALLER_ID", "CALL_TYPE", "PAYMENT_TYPE",
                     "CARD_NUMBER", "AMOUNT", "TXN_DATETIME","TXN_STATUS", "REASON", "CHANNEL_TYPE", "PG_TXN_ID", "AUTH_CODE"];

	  $( "#LMS" ).removeClass( "active" );
	  $( "#masters" ).removeClass( "active" );
	  $( "#Quick_Leads" ).removeClass( "active" );
	  $( "#Offline_Leads" ).removeClass( "active" );
	  $( "#Transation_Report" ).addClass( "active" );
    </script>             
       <h4 class="pageHeader">IVR Transaction Reports</h4>
       <div class="mainpanel">
        <form id="validateform" method="GET" action="exportAtomReport.xls">
           <div class="pageheader-lr-ivr" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                   <div class="col-3-12 ">Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12 ">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"/>
                       <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>  
                   <div class="col-3-12 " style="width: 20%">Select Status<div class="input-group">
                      <select class="form-control" name="status" id="status">
							<option value="all" selected>All-Status</option>
							<option value="CAPTURED">Captured</option>
							<option value="Pending">Pending</option>
							<option value="decline">Decline</option>
							<option value="NOT CAPTURED">Not Captured</option>
							<option value="NP">Not Processed</option>
                     </select><span class="input-group-addon"></span> 
                   </div></div>
                   <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getAtomReport.htm');" value="Get Data"/>
                   &nbsp;<input type="submit"  class="btn btn-primary" id="" value="Export Data" />
                  </div>
                 </div>
               </div>
           </div><!-- pageheader3 -->
                             
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>
