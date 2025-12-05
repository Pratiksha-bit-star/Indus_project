<%@ include file="HeaderWithLeftPanel.jsp" %>
  <script type="text/javascript" src="<%= context%>/js/graphjs/Chart.min.js"></script>
   <script src="<%= context%>/js/graphjs/Chart.js"></script>  
   <script src="<%= context%>/js/graphjs/graph.js"></script>  
<link href="<%= context%>/css/tr-style.default.css" rel="stylesheet">
   <script>
   
   
   $(document).ready(function(){

		 $("#enDDate").datepicker({
			    dateFormat: 'dd-mm-yy',
			    maxDate: 0,
			    onSelect: function(datetext)
			    {
			       $('#enDDate').val(datetext);
			    }
			 }).datepicker('setDate', new Date());
		  
		   });
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["Transaction Date","No Of Transaction","Captured","Not Processing","Pending","Not Captured","Authenticaton Error","Dined by Risk","Canceled","Decline"];
       var data    = ["datee","no_of_trans","auth","amt_sent","mm_temp_id","member_id","dc_age","appt_number","canceled","decline"];

	    
      function loadReportDataa(link){
    	 
    		var datatableColumns = [];
    		var str = $("#validateformm").serialize();
    	    $('#loadingImage').show();
    	    $.ajax(
    	    {
    	       type: "GET",
    	       dataType: 'json',
    	       url: link,
    	       data: str,
    		   success: function(response) 
    		   	{ 
    			  var flag = 1;  
    			 var sPageURL = window.location.pathname.substring(context.length + 1);
    	       	 for(i in response) 
    	       	 {	
    	       		 //If the response contains any data the flag will be set to 0, which means get will handle it.
    	       		 flag = i;
    			 		 			 
    	       		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
    	       		                     
    	                               //    datatableColumns.push({"title":"Status","data": null, "defaultContent": 'Pending'});
    	            	                   
    	                                   for(var headerIndex = 0 ; headerIndex < headers.length; headerIndex++)
    	            	                   {
    	             	                      datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
    	            	                   }             
    	                                   getDataLmsReportt(datatableColumns, response);
    	           	 break;
    	           }
    	      
    	       	   if(flag === 1)
    	           $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
    	           $('#loadingImage').hide();   
    	       	 
    				if( sPageURL.indexOf('TransactioinReportMaster') > -1)
    		 		{
    					if (  $.fn.DataTable.isDataTable( '#exRowTable' ) )
    					{
    				        var oTable = $('#exRowTable').dataTable();
    				        oTable.fnSort([[5, 'desc']]);
    					}
    		 		} 
    				
    	        },
    	        error: function ( response ) 
    	        { 
    	           reloadIfSessionTimeout( response );
    	           $('#loadingImage').hide(); 
    	           showErrorText();
    	        }
    	    });
    	 
      }
      
      
      function getDataLmsReportt(datatableColumns, response) 
      {
        //var sPageURL = window.location.pathname.substring(context.length + 1);
        $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
        var table =  jQuery('#exRowTable').DataTable(
         {  
            "columnDefs": [
         	                 {
         	                   "data": null,
         	                   "defaultContent": "N/A",
         	                   "targets": "_all"
         	                 }
         	              ],    	
            paging: true,
            responsive:false,
            "autoWidth": false,
            "scrollY": 500,
            "scrollX": true,
            "data": response,
            "columns" :datatableColumns,
            "bSort": true,
            //order: [[1, 'desc']],
            stateSave: false,
            //"aDataSort":null,
            "bDestroy" : true,    
            "pageLength": 100,
            "bProcessing": true,
            "deferRender": true
         });
     
      }
      $("#datepicker0").datepicker({
  	     
  	      minDate: 0,
  	     
  	   })
    </script>             
       <h4 class="pageHeader">Transaction Report Master</h4>
       <div class="mainpanel">
        <form id="validateformm" method="GET" action="./exportTransactionReport.xls">
           <div class="pageheaderforsearch" id="pageheader1" style="height: 160px;">
               <div class="media">
                 <div class="media-body">
                   <div class="col-2-12" >Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-2-12 ">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="enDDate" name="enddate"/>
                       
                   </div></div>    

                   <div class="col-1-1" style="width: 9%;">
                   <br>
                   <input id="GetDatadd" class="btn btn-primary" type="button" value="Get Data" onclick="showTransactionDetails('TransactionReportmaster');">
                   </div>
                   <div class="col-1-1" style="width: 10%;" id="exportdata" style="display:none;">
                   <br>
                   <sec:authorize url="/ExportTransactionReportData">
                   &nbsp;<input id="exportdata" class="btn btn-primary" type="submit" value="Export Data">
                   </sec:authorize>
                   </div>
                 </div>
               </div>
               <div class="media">
                 <div class="media-body"> 
                 <div class="col-3-12 " style="width: 20%">Select type<div class="input-group">
                      <select class="form-control" name="type" id="status">
							<option value="datewise" selected>Date wise</option>
							<option value="monthwise">Month wise</option>
                     </select><span class="input-group-addon"></span> 
                   </div></div>   
                   </div>
               </div><!-- media -->
           </div><!-- pageheader3 -->
                             
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel" id="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->   
                <%@ include file="SendNotification.html" %>
                <%@ include file="sendPaymentConfirmationMail.html" %>                        
           </div><!-- contentpanel -->
           <div id="graphcontentpanel" class="contentpanel" style="display:none;margin-top:100px;margin-left:240px">
          <!-- <div  style="padding-top:70px;padding-left:240px" >       -->	
     <div id="barcanvascontainer"  style="width:45%;float:left;">
     <canvas id="barcanvas"></canvas>
	 </div>
	 <div id="piecanvascontainer" style="width:45%;float:left;margin-left:80px;">
	 <canvas id="piecanvas"></canvas>
	 </div> 
	 <div style="clear:both;"><ul class="doughnut-legend" id="pielegend"></ul></div>
	 <!-- </div> -->
           </div>
           
           
       </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>
