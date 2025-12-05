<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","Keyword Priority","Keyword Details","Keyword Status"];
      var data    = ["recordID","keywordpriority","keyworddetails","keywordstatus"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	keyword_priority: {
			        required: true,
			        maxlength: 1
				},
				keyword_details : "required",
				keyword_status : "required"	
  	        },
  	      messages: {
	        	
  	    	keyword_priority : {
    	    		required : "Please Enter keyword Priority",
    	    		maxlength : "Max lentgh should be four Charcters"
    	    	},
    	    		
    	    	keyword_details : "Please Enter keyword,Links",
  	      	     	        	
    	    	keyword_status : "Please Select keyword status"
  	        
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GetLeadPriorityMaster.htm','IHP_LEAD_PRIORITY');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
    </style> 
    <h4 class="pageHeader">Lead Priority Status</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 182px;">
            <div class="media">
              <div class="media-body">
	              <div class="col-3-12 ">Lead Priority<div class="input-group">
                    <select class="form-control" name='keyword_priority' id=keyword_priority>
							<option value="1">1</option>
							<option value="2">2</option>
							<option value="3">3</option>
							<option value="4">4</option>										
						</select>
	                   <span class="input-group-addon"></span>
	                </div></div>       
	                <div class="col-3-12 ">Lead Keyword,links<div class="input-group">
	                   <input id="keyword_details" type="text" class="form-control" placeholder="Enter Name" name="keyword_details" /><span class="input-group-addon"></span>
	                </div></div>                    
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('GetLeadPriorityMaster.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('GetLeadPriorityMaster.htm','insert')" value="Insert"> 
               </div><br>              
              </div>
              <div class="media-body">
	              <div class="col-3-12 ">Keyword Status<div class="input-group">
	                <select class="form-control" name='keyword_status' id='keyword_status'>
							<option value="Active">Active</option>
							<option value="InActive">InActive</option>								
						</select>
	                   <span class="input-group-addon"></span>
	                </div></div>                         
               <br>
               <div ><br><label style="margin-top:5px;" id="actionInfo"></label>
               </div>
              </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
        <div class="contentpanel">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
    </div><!-- mainpanel -->

