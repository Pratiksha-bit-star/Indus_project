<%@ include file="HeaderWithLeftPanel.jsp" %> 
   <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Status","Sub Status","Follow Up Date","Lead Date","Source","Client Name","Contact No.","Alternate No","City","Email","Query","Age","Gender",
                     "Caller Name","Assigned Date","Source Through","Open/Close","Closure Remark","Distributed To","Package Pitched","covid_19_result","100ML (100_Box_Qty)","200ML (50_Box_Qty)","500ML (20_Box_Qty)","1LTS (10_Box_Qty)",
                     "5LTS (2_Box_Qty)","10LTS (1_Box_Qty)","Total Box Qty","Pincode","Slot","Booking Date","Address"];
      var data    = ["record_id","status","substatus","followdate","ldate","source","clientname","contno","alternateno","city","email","query","age","gender",
                     "callername","assigndate","sourth","openclosed","closure_remark","distruby","pkg_pitched","covid_19_result","s_100_ML","s_200_ML","s_500_ML","s_1_LTS",
                     "s_5_LTS","s_10_LTS","total_box_qty","PINCODE","SLOT","BOOKING_DATE","ADDRESS"];
    </script>           
     <h4 class="pageHeader">Lead Report - Search Disabled Leads</h4>   
     <div class="mainpanel">
      <form id="validateform" method="GET" action="./exportDisbaledLeads.xls">
         <div class="pageheader" id="pageheader1">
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
                <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getDisabledLeads.htm');" value="Get Data">&nbsp;<input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data">
                </div>
               </div>
             </div>
         </div><!-- pageheader3 -->                   
         <input type="hidden" name="status">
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

