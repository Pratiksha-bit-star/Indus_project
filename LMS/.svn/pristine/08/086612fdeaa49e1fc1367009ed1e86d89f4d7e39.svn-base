<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Url Mapping","Url Group","Enabled"];
	      var data    = ["recordid","urlString","urlGroup","enabled"];
	      
	      $(document).ready(function()
	      {
	    	  $( "#masters" ).removeClass( "active" );
	    	  $( "#security" ).addClass( "active" );
	    	  
	  		  $('#urlgroup').keyup(function(){
		         this.value = this.value.toUpperCase();
			  });
	  		
	  		
	    	  $("#masterForm").validate({	
	    		  errorClass: "error",
	    	        rules: {
	    	        	urlmapping : "required",
	    	        	urlgroup : "required"
	    	        },
	    	        messages: {
	    	        	urlmapping :"Please Enter Url Mapping",
	    	        	urlgroup :"Please Enter Url Group"
	    	        } 	        
	    	        
	    	      });
	    	    loadDataIntoMasterTable('getUrlGroups.htm', 'UrlGroups');
	    	    $("#urlmapping").html($('#urlmapping option').sort(function(x, y) {        
	   		     return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
	   		}));
	      });
    </script> 
    <style>
.error {
	color: red;
}
</style>
    <h4 class="pageHeader">URL Groups</h4>
	<div class="mainpanel">
	     <form id="masterForm">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 ">URL<div class="input-group">
	                   <select class="form-control" name='urlmapping' id='urlmapping'>	
							<c:forEach items="${urls}" var="url">
							  <option value="${url}">${url}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>
	                
	                 <div class="col-3-12 ">Url Group<div class="input-group">
	                   <input id="urlgroup" type="text" class="form-control" placeholder="Enter Url Group" name="urlgroup" /><span class="input-group-addon"></span>
	                </div></div>	                
	                <div class="col-3-12 ">Enabled<div class="input-group">
	                   <select class="form-control" name="enabled" id="enabled">   
	                      <option value="0">False</option> 	      
	                      <option value="1" selected>True</option>
	                   </select><span class="input-group-addon"></span>
	                </div></div>
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getUrlGroups.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getUrlGroups.htm','insert')" value="Insert"> 
	               </div>
	               <div class="col-3-12"><br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
	              
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	        <input type="hidden" name="recordID" id="recordID">
	       </form> 
	       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
	        <br><br>
	        <div class="contentpanel">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	                
	            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
	
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->
<%@ include file="../New_Form.jsp" %>