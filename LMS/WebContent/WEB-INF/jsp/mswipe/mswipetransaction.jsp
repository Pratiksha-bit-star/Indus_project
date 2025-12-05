<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/mswipe/mswipetr.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
    
   %> 
    <script>	
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","Transaction Date","Mid","Product Type","RUNNER_NAME","Customer Name","Transaction Type","Application no","Merchant Name","Merchant City","Merchant Mobile","Tid","Amt","Card Number","Message","Auth No","RR No","Batch No","CC/DD","Type","Total Transaction","Notes","Sale Type","Creation Date","Longitude","Latitude","Address","Area","City","State","Country","Pincode","RID","EMP_ID"];
      var data    = ["record_id","transaction_date","mid","product_type","runner_name","customer_name","transaction_type","application_no","merchant_name","merchant_city","merchant_mobile","tid","amt","card_number","message","auth_no","rr_no","batch_no","cc_dd","type","total_transaction","notes","sale_type","creation_date","longitude","latitude","address","area","city","state","country","pincode","rid","empID"]; 
      </script>             
       <h4 class="pageHeader">MSwipe Transaction Report</h4>
        <div class="mainpanel">
        <form id="viewformMswipe" method="GET" action="./exportmswipetransaction.xls">
           <div class="pageheaderforsearch" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                   <div class="col-3-12 ">Start Date <div class="input-group">
                   <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickerMswipeTr" name="startdate" readonly="readonly" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepickerMswipeTr').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div> 
                   <div class="col-3-12 ">End Date <div class="input-group">
                   <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickers" name="enddate" readonly="readonly" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepickers').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                  <div class="col-3-12" style="width: 36%"><br> 
                  <sec:authorize url="/mswipe/mswipetransactionGetData">
                     <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadData('getMswipeTransactionReport.htm');" value="Get Data">
                  </sec:authorize> 
                  <sec:authorize url="/mswipe/mswipetransactionExport">						
                  	 &nbsp;<input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data">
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
