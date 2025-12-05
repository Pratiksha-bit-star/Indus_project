<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Contact_No","Enabled"];
      var data    = ["recordid","contactno","enable"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	contactno: {
		  			   required:true,	
		  			   number:true,
		  			   maxlength:10,
		  			   minlength :10
		  		   }
  	        },
  	        messages: {
  	        	contactno: {
	            	  required:'Please Enter Contact No.',
	            	  number:'Please Enter valid Contact No.',
	            	  maxlength :"Please Enter 10 digits only",
	            	  minlength:'Please Enter valid Contact No.'
	             }
  	        }
  	        
  	      });
   	  loadDataIntoMasterTable('getAutomationMobileNo.htm','IHP_TEST_LEAD_CONTACTNO');
   	 
      });
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    	/* .valid {
    		color:#009900;
		} */
    </style>
    <h4 class="pageHeader">Contact No</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height:130px;">
            <div class="media">
              <div class="media-body">
	              <div class="col-3-12 ">Contact_No<div class="input-group">
	                   <input id="contactno" type="text" class="form-control" placeholder="Enter Contact Number" name="contactno" maxlength="100" /><span class="input-group-addon"></span>
	                </div></div>            
                   <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enabled" id="enabled">   
                      <option value="0" selected>False</option> 	      
                      <option value="1">True</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getAutomationMobileNo.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getAutomationMobileNo.htm','insert')" value="Insert"> 
               </div><br>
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
<%@ include file="../New_Form.jsp" %>
