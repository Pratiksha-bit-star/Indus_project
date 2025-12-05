<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","CREATION_DATE","TEMPLATE_CODE","DESCRIPTION","ENABLE","SMS_TEMPLATE"];
      var data    = ["recordid","creationDate","templatecode","description","enable","sms_template"];
      
      $(document).ready(function()
      {
    	$( "#mswipe" ).addClass( "active" );
  		$( "#LMS" ).removeClass( "active" );
  		$( "#masters" ).removeClass( "active" );
    	  
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	templatecode : "required", description :"required", smstemplate:"required"	
  	        	
  	        },
  	        messages: {
  	        	templatecode :"Please Enter Template Code", description: "Please Enter Description",smstemplate: "Please Enter SMS Template"
  	        	 
  	        }
  	        
  	      });
   	      loadDataIntoMasterTable('getFollowUp.htm','IHP_MSWIPE_FOLLOWUPMASTER');
    
      });
    </script>
     <style>
    	.error {
		    color:red;  /* red */
		}
        </style>
     
    <h4 class="pageHeader">FollowUp</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheaderforsearch" id="pageheader1" style="height:155px">
            <div class="media">
              <div class="media-body">
                
                <div class="col-3-12 ">Template Code<div class="input-group">
                   <input id="tcode" type="text" class="form-control" placeholder="Enter Template Code" name="templatecode" /><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12 ">Description<div class="input-group">
                   <input id="description" type="text" class="form-control" placeholder="Enter Description" name="description" /><span class="input-group-addon"></span>
                </div></div>
                <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enabled" id="enabled">   
                      <option value="0" selected>False</option> 	      
                      <option value="1">True</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
            </div>
            <div class="media-body">
             	<div class="col-3-12 ">SMS Template<div class="input-group">
	                  <textarea  style="width:498px;height:40px" id="scode" class="form-control" placeholder="Enter sms template" name="smstemplate" ></textarea><span class="input-group-addon"></span>
	           </div></div>
	           <div style="margin-left: 276px; margin-top:4px" class="col-3-12"><br> 
	           		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getFollowUp.htm','update')" value="Update">&nbsp
	                <input style="margin-left: 11px;" type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getFollowUp.htm','insert')" value="Insert"> 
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
