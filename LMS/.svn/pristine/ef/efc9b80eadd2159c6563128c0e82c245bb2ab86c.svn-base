<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","User Name","Process Group","Enabled"];
	      var data    = ["recordid","userName","userGroupDesc","enabled"];
	      
	      $(document).ready(function()
	      {
	    	  $( "#masters" ).removeClass( "active" );
	    	  $( "#security" ).addClass( "active" );
	    	  
	  		  $('#processgroup').keyup(function(){
			         this.value = this.value.toUpperCase();
				  });
	  		 $("#user").html($('#user option').sort(function(x, y) {        
    		     return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
    		}));
	  		  
	    	  $("#masterForm").validate({	
	    		  errorClass: "error",
	    	        rules: {
	    	        	processgroup : "required",
	    	        	username : "required"
	    	        },
	    	        messages: {
	    	        	processgroup :"Please Enter Process Group",
	    	        	username :"Please Enter UserName"
	    	        } 	        
	    	        
	    	      });
	    	  loadDataIntoMasterTable('getUserProcessGroups', 'UserProcessGroups');
	      });
    </script> 
 <style>
.error {
	color: red;
  }
</style>
    <h4 class="pageHeader">User Group</h4>
	<div class="mainpanel">
	     <form id="masterForm">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body"> 
	                 <div class="col-3-12">Users<div class="input-group">
                     <select class="form-control" name="username" id="username">
                    
                        <c:forEach items="${users}" var="user">
                       <option value="${user}">${user}</option>
                        </c:forEach>
                     </select><span class="input-group-addon"></span>
                   </div></div> 
	                 <div class="col-3-12 ">Process Group<div class="input-group">
	                   <input id="processgroup" type="text" class="form-control" placeholder="Enter Process Group" name="processgroup" /><span class="input-group-addon"></span>
	                </div></div>	                
	                <div class="col-3-12 ">Enabled<div class="input-group">
	                   <select class="form-control" name="enabled" id="enabled">   
	                      <option value="0">False</option> 	      
	                      <option value="1" selected>True</option>
	                   </select><span class="input-group-addon"></span>
	                </div> </div>
	                
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getUserProcessGroups.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getUserProcessGroups.htm','insert')" value="Insert"> 
	               </div>
	               <br>
	               <div class="col-3-12"><br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
	               <br>
	               <br>
	              
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	        <br>
	        <input type="hidden" name="recordID" id="recordID">
	       </form>
	       <br>
	       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
	        <div class="contentpanel">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	                
	            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
	
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->
<%@ include file="../New_Form.jsp" %>