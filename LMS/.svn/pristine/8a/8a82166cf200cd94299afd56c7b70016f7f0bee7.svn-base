<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Event Code","Event Name","Event Description"];
      var data    = ["recordid","eventcode","eventname","eventdescription"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	event_code: {
			        required: true,
			        maxlength: 4
				},
  	        	//event_name : "required",
  	        	event_name: {
 	        		 required : true,
		   			 stringWithspace:true
	                },
  	        	//event_description : "required"
  	        		event_description: {
  	 	        		 required : true,
  			   			 stringWithspace:true
  		                }
  	        	
  	        },
  	      messages: {
	        	
    	    	event_code : {
    	    		required : "Please Enter Event Code",
    	    		//maxlength : "Max lentgh should be four Charcters"
    	    	},
    	    	
    	    	event_name: {
 	            	  required:'Please Enter Event Type',
 	            	  stringWithspace:'Please Enter Valid Data'
 	                },
    	    		event_description: {
   	            	  required:'Please Enter Event Discription',
   	            	  stringWithspace:'Please Enter Valid Data'
   	                },
  	        
  	        }
  	        
  	      });
   	  loadDataIntoMasterTable('getPromocodeEvents.htm','PromocodeEvents');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
    </style> 
    <h4 class="pageHeader">Promocode Events</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 182px;">
            <div class="media">
              <div class="media-body">
	              <div class="col-3-12 ">Event Code<div class="input-group">
	                   <input id="event_code" type="text" class="form-control" placeholder="Enter Code" name="event_code" /><span class="input-group-addon"></span>
	                </div></div>       
	                <div class="col-3-12 ">Event Name<div class="input-group">
	                   <input id="event_name" type="text" class="form-control" placeholder="Enter Name" name="event_name" maxlength="50"/><span class="input-group-addon"></span>
	                </div></div>                    
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPromocodeEvents.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPromocodeEvents.htm','insert')" value="Insert"> 
               </div><br>              
              </div>
              <div class="media-body">
	              <div class="col-3-12 ">Event Description<div class="input-group">
	                   <textarea id="event_description" class="form-control" placeholder="Enter Description" name="event_description" maxlength="200" ></textarea><span class="input-group-addon"></span>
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
<%@ include file="../New_Form.jsp" %>
