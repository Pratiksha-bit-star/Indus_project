<%@ include file="../HeaderWithLeftPanel.jsp" %> 
  <script src="<%= context%>/js/master.js"></script>
  <script src="<%= context%>/js/phc/phcfollowupsmaster.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["recordID","FOLLOWUP DESC","CREATED BY","FOLLOWUP CODE","CREATION DATE","MODIFIED DATE","ENABLED"];
      var data    = ["recordid","followup_desc","created_by","followup_code","creationDate","modifiedDate","enable"];
      
      $(document).ready(function()
      {
    	  $( "#phc" ).addClass( "active" );  
    	  $("#masterForm").validate({
  			rules: {
      			errorClass: "error",      			    
      			Followupcode: {
 				     required : true,
 				     minlength : 1,
 				     maxlength : 25,
 				     isEndWithSpace : true,
 				     stringWithspace :  true,
 				     notAllowSpecialSym : true,
 				     ckeckSpace : true
			     },
      			Followupdesc:{
					required : true,
					minlength : 1,
	 				maxlength : 50,
				    isEndWithSpace : true,
				    ckeckSpace : true     				
                }   			
    		}, 
    		messages: {
    			Followupdesc :"Please Select FollowUp Type",
    			Followupcode: "Please Select Short Code"
    		}
     	  });
       	  loadDataIntoMasterTable('getPhcFollowupsMaster.htm','PhcFollowupsMaster');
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
    <h4 class="pageHeader">PHC Followups Master</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 110px;">
            <div class="media">
              <div class="media-body">
                  <div class="col-3-12 ">Followup Type<div class="input-group">
                     <input id="followup_desc" type="text" class="form-control" placeholder="Enter Followup Type" name="Followupdesc" onblur="checkField(this)"/><span class="input-group-addon"></span>
                  </div></div>    
                  <div class="col-3-12 ">Followup Short Code<div class="input-group">
                     <input id="followup_code" type="text" class="form-control" placeholder="Enter Followup Short Code" name="Followupcode" onblur="checkField(this)"/><span class="input-group-addon"></span>
                  </div></div>     
                  <div class="col-3-12 ">Enabled<div class="input-group">
                     <select class="form-control" name="Enabled" id="enable">   
                        <option value="0">False</option> 	      
                        <option value="1" selected>True</option> 
                     </select><span class="input-group-addon"></span>
                  </div></div>
                  <div class="col-3-12"><br> 
                  		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPhcFollowupsMaster.htm','update')" value="Update">&nbsp
                        <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPhcFollowupsMaster.htm','insert')" value="Insert"> 
                  </div><br>
                  <div>
                  	<br>
                  	<label style="margin-top:6px;color:green; margin-left:75%;" id="actionInfo"></label>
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
 
