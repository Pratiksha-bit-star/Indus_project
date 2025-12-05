<%@ include file="../HeaderWithLeftPanel.jsp" %> 
  <script src="<%= context%>/js/master.js"></script>

    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["record_id","Activity Type","Created Date","Enabled","Created By","Updated By","Modified Date"];
      var data    = ["activity_type_id","activitytypedesc","creation_datetime","enabled","created_by","updated_by","modified_datetime"];
      
      
      $(document).ready(function() {
    	  $('#activitytypedesc').keyup(function(){
              this.value = this.value.toUpperCase();
      	  });
    	  
    	  $( "#phc" ).addClass( "active" );  
    	  $("#masterForm").validate({
	  			rules: {
	  				 errorClass: "error",
	  				activitytypedesc : {
	    					 required: true,
	    					 minlength : 3,
		    			     maxlength :25,
		    			     stringWithspace : true,
	    					 isEndWithSpace : true,
	     			         ckeckSpace : true
	    			    }
	    			},
	    			messages: {
	    				activitytypedesc: "Please Select Activity Type"
	    			}
    	      });
    	 loadDataIntoMasterTable('getPhcActivityMaster.htm','PhcActivityMaster');
       	 
    });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		    position: relative;
		}
    	/* .valid {
    		color:#009900;
		} */
    </style>
    <h4 class="pageHeader">PHC Activity Master</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 152px;">
            <div class="media">
              <div class="media-body">
                 <div class="col-3-12 ">Activity Type<div class="input-group">
	                         <input id="activitytypedesc" type="text" class="form-control" placeholder="Enter Activity Type" name="activitytypedesc" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>    
                   <div class="col-3-12 ">Enabled
                        <div class="input-group">
                            <select class="form-control" name="enabled" id="enabled">   
                               <option value="0" selected>False</option> 	      
                               <option value="1" >True</option>
                            </select><span class="input-group-addon"></span>
                         </div>
                    </div>
                    <div class="col-3-12"><br> 
                         <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPhcActivityMaster.htm','update')" value="Update">&nbsp
                         <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPhcActivityMaster.htm','insert')" value="Insert"> 
                  </div>
                  <div ><br> <label style="margin-top:6px;color:green;margin-left:-75px;" id="actionInfo"></label>
                  </div>
              </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 30%;left: 50%; display:none;" src="../images/loading2.gif">
        <div class="contentpanel">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
    </div><!-- mainpanel -->
 
