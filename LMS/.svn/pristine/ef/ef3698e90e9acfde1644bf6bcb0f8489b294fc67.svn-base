<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Url Group","Home URL","Preference","Enabled"];
	      var data    = ["recordid","urlGroup","homeURL","preference","enabled"];
	      
	      $(document).ready(function()
	      {
	    	  $( "#masters" ).removeClass( "active" );
	    	  $( "#security" ).addClass( "active" );
	    	  $("#masterForm").validate({	
	    		  errorClass: "error",
	    	        rules: {
	    	        	preference : {
	 		  			     required:true,
			  			     number:true
			  			   }
	    	        },
	    	        messages: {
	    	        	preference :{
	    	        		required :"Please Enter Preference",
	    	        		digits:"Please Enter Digits"
	    	        	}
	    	        }  
	    	      });
	    	  loadDataIntoMasterTable('getHomeUrlMaps', 'URLGroupHome');
	    	  $("#url").html($('#url option').sort(function(x, y) {        
		   		     return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
		   		}));
	      });
    </script> 
 <style>
.error {
	color: red;
}
</style> 
    <h4 class="pageHeader">URL Group Home URL</h4>
	<div class="mainpanel">
	     <form id="masterForm">
	        <div class="pageheaderforsearch" id="pageheader1">
	            <div class="media">
	              <div class="media-body">              
	                 <div class="col-3-12 ">URL Group<div class="input-group">
	                 	<select class="form-control" name='urlgroup' id='urlgroup'>	
							<c:forEach items="${urlGroups}" var="urlGroup">
							  <option value="${urlGroup}">${urlGroup}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Home URL<div class="input-group">
	                   <select class="form-control" name='url' id='url'>	
							<c:forEach items="${urls}" var="url">
							  <option value="${url}">${url}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Preference<div class="input-group">
                       <input id="preference" type="text" class="form-control" placeholder="Enter a digit" name="preference" maxlength="3"/>
                       <span class="input-group-addon"></span>
	                </div></div>	                
 	                <div class="col-3-12 ">Enabled<div class="input-group">
	                   <select class="form-control" name="enabled" id="enabled">   
	                      <option value="0">False</option> 	      
	                      <option value="1" selected>True</option>
	                   </select><span class="input-group-addon"></span>
	                </div></div> 
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getHomeUrlMaps.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getHomeUrlMaps.htm','insert')" value="Insert"> 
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