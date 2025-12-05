<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Process Group","Url Group","Enabled"];
	      var data    = ["recordid","userGroup","urlGroup","enabled"];
	      
	      $(document).ready(function()
	      {
	    	  $( "#masters" ).removeClass( "active" );
	    	  $( "#security" ).addClass( "active" );
	    	  $("#masterForm").validate({	  			 
	    	        rules: {
	    	        	urlgroup : "required",
	    	        	usergroup : "required"	
	    	        },
	    	        messages: {
	    	        	urlgroup :"Please Enter Url Group",
	    	        	usergroup :"Please Enter User Group"
	    	        }   	        
	    	        
	    	      });
	    	  loadDataIntoMasterTable('getUserUrlMaps', 'UserUrlGroupMaps');
	      });
    </script> 
    <h4 class="pageHeader">User Group - URL Group Mapping</h4>
	<div class="mainpanel">
	     <form id="masterForm">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">              
	                
	                 <div class="col-3-12 ">User Group<div class="input-group">
	                 	<select class="form-control" name='usergroup' id='usergroup'>	
							<c:forEach items="${userGroups}" var="userGroup">
							  <option value="${userGroup}">${userGroup}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>
	                
	                 <div class="col-3-12 ">Url Group<div class="input-group">
	                 	<select class="form-control" name='urlgroup' id='urlgroup'>	
							<c:forEach items="${urlGroups}" var="urlGroup">
							  <option value="${urlGroup}">${urlGroup}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>	                
	                <div class="col-3-12 ">Enabled<div class="input-group">
	                   <select class="form-control" name="enabled" id="enabled">   
	                      <option value="0">False</option> 	      
	                      <option value="1" selected>True</option>
	                   </select><span class="input-group-addon"></span>
	                </div> </div>
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getUserUrlMaps.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getUserUrlMaps.htm','insert')" value="Insert"> 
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