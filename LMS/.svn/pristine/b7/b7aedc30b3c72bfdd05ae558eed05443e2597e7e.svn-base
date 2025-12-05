<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","JoiningCode","JoiningType","DisplayName","DisplayCurrency","Enabled"];
      var data    = ["recordid","joiningCode","joiningType","displayName","displayedCurrency","enable"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	joiningCode : "required",
  	        	joiningType : "required", 
  	        	displayName : "required", 
  	        	displayedCurrency : "required"
  	        },
  	        messages: {
  	        	
  	        	joiningCode :"Please Enter joining Code",
  	        	joiningType : "Please Enter joining Type",
  	        	displayName : "Please Enter Display Name",
  	        	displayedCurrency : "Please Enter Display Currency"
  	        }
  	      });
   	  loadDataIntoMasterTable('getJoiningTypes.htm','JoiningType');
      });
    </script>
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style> 
    <h4 class="pageHeader">Joining Type</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheaderforsearch" id="pageheader1" style="height:145px;">
            <div class="media">
              <div class="media-body">
                <div class="col-3-12 ">Joining Code<div class="input-group">
                   <input id="joiningCode" type="text" class="form-control" placeholder="Enter JoiningCode" name="joiningCode" maxlength="10" /><span class="input-group-addon"></span>
                </div></div>
                <div class="col-3-12 ">Joining Type<div class="input-group">
                   <input id="joiningType" type="text" class="form-control" placeholder="Enter JoiningType" name="joiningType" maxlength="255"/><span class="input-group-addon"></span>
                </div></div>
                
                 <div class="col-3-12 ">Display Name<div class="input-group">
                   <input id="displayName" type="text" class="form-control" placeholder="Enter DisplayName" name="displayName" maxlength="255" /><span class="input-group-addon"></span>
                </div></div>
                
                 <div class="col-3-12 ">Displayed Currency <div class="input-group">
                   <input id="displayedCurrency" type="text" class="form-control" placeholder="Enter DisplayedCurrency" name="displayedCurrency" maxlength="255" /><span class="input-group-addon"></span>
                </div></div>

               </div>
               </div>
               <div class="media">
                 <div class="media-body"> 
                <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enable" id=enable>   
                      <option value="0" selected>False</option> 	      
                      <option value="1">True</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getJoiningTypes.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getJoiningTypes.htm','insert')" value="Insert"> 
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
