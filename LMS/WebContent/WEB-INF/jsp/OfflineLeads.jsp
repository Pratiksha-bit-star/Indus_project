<%@ include file="HeaderWithLeftPanel.jsp" %>
   <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Source","Source Through","City","Lead Date & Time","Name","Cell No.","Email","QUERY"];
      var data    = ["RECORDID","source","sourceThrough","CITY","REQUESTDATETIME","FULL_NAME","CONTACT_NO","EMAIL_ID",
                     "QUERY"];
      
      jQuery(document).ready(function(){
    	
    	  $("#new_form").hide();
    	 	 $( "#LMS" ).removeClass( "active" );
    		 $( "#masters" ).removeClass( "active" );
    		 $( "#Quick_Leads" ).removeClass( "active" );
    		 $( "#Offline_Leads" ).addClass( "active" );
    		 $( "#Transation_Report" ).removeClass( "active" );
    	  
      });
      
      
    </script>             
       <h4 class="pageHeader">Offline Leads - ${param.status == null ? "pending" : param.status}</h4>
       <div class="mainpanel">
        <form id="validateform" method="GET" action="./exporthistory.xls">
           <div class="pageheader" id="pageheader2">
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
                   <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getOfflineLeads.htm');" value="Get Data">&nbsp;<!-- <input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data"> -->
                  </div>
                 </div>
               </div>

               <input type="hidden" name="status" value="${param.status}"/>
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
