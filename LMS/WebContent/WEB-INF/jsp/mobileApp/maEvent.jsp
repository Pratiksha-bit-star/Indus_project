<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","Event Type","Event Name","Image Url","Image Redirection Url","Created Date","Created By",
                    "Enabled","Modified Date"];
     var data    = ["event_id","event_type","event_name","image_url","image_redirection_url","created_date","created_by",
                    "enabled","modified_date"];
      $(document).ready(function() {
    		
    	  $("#masterForm").validate({
	  			rules: {
	  				 errorClass: "error",
						event_name : {
	    					 required: true,
	    					 minlength : 3,
		    			     maxlength :50,
	    					 alphanumericWithSpace : true,
	    					 isEndWithSpace : true,
	     			         ckeckSpace : true
	    			    },
	    			    image_url : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    			    },
	    			    image_redirection_url : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    				}
	    			},
	    			messages: {
	    				event_name: "Please Enter Event Name",
	    				image_url: "Please Enter Image URL",
	    				image_redirection_url: "Please Enter Image Redirection URL"
	    			}
    	      });
    	 loadDataIntoMasterTable('getAllMaEvent','eventMaster');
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
    <h4 class="pageHeader">Event\Activity Master</h4>
     <form id="masterForm" method="GET" action="./exporthistory.xls">
    <div class="mainpanel">
        <div class="pageheader" id="pageheader2" style="height: 370px;">
            <div class="media">
               <div class="media-body"> 
	                  <div class="col-3-12 ">Event Type
                        <div class="input-group">
                            <select class="form-control" name="event_type" id="event_type">   
                               <option value="0">Event</option> 	      
                               <option value="1" selected>Target</option>
                            </select><span class="input-group-addon"></span>
                         </div>
                    </div>
	                    <div class="col-3-12 ">Event Name<div class="input-group">
	                         <input id="event_name" type="text" class="form-control" placeholder="Enter Event Name" name="event_name" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	                   <div class="col-3-12 ">Image Url<div class="input-group">
	                         <input id="image_url" type="text" class="form-control" placeholder="Enter Image Url" name="image_url" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	            </div>
	            <div class="media-body">
	            	<div class="col-3-12 ">Image Redirection Url<div class="input-group">
                      <input id="image_redirection_url" type="text" class="form-control" placeholder="Enter Image Redirection Url" name="image_redirection_url" />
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
                     <div class="col-3-12" style=" margin-top: 17px;">
	               		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getAllMaEvent','update')" value="Update">&nbsp
	                    <input style="margin-left:13px;" type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getAllMaEvent','insert')" value="Insert"> 
		            </div>
		            <label style="margin-left:-9%;margin-top: 27px;" id="actionInfo"></label>
                </div>
	         </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:233px;margin-top:-200px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
          <table  id="exRowTable" class="table table-striped table-bordered responsive" ></table>
         </div><!-- panel -->                            
        </div><!-- contentpanel -->
       </div><!-- mainpanel -->

