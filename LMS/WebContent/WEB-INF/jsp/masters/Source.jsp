<%@ include file="../HeaderWithLeftPanel.jsp" %> 
	<script src="<%= context%>/js/master.js"></script>
	<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Source","Enabled","Department"];
	      var data    = ["recordid","sources","enable","department"];
	      
	      $(document).ready(function()
	      {    errorClass: "error",
	    	  $("#masterForm").validate({
	    	        rules: {
	    	        	source : "required"				
	    	        },
	    	        messages: {
	    	        	source :"Please Enter Source"
	    	        }
	    	      });
	    	  loadDataIntoMasterTable('getSource.htm', 'Source');
	      });
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Source</h4>
	<div class="mainpanel">
	     <form id="masterForm" method="GET" action="./exporthistory.xls">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 ">Source<div class="input-group">
	                   <input id="source" type="text" class="form-control" placeholder="Enter Source" name="source" maxlength="50" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Enabled<div class="input-group">
	                   <select class="form-control" name="enabled" id="enabled">   
	                      <option value="0" selected>False</option> 	      
	                      <option value="1">True</option>
	                   </select><span class="input-group-addon"></span>
	                </div></div>
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getSource.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getSource.htm','insert')" value="Insert"> 
	               </div>
	               <div class="col-3-12"><br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	        
        <sec:authorize url="/masterDeptDropBox">	
           <div class="pageheader" id="pageheader2">
               <div class="media">
                 <div class="media-body">
                     <div class="col-3-12">
						Department
						<div class="input-group">
							<select class="form-control" name='department' id='department'>
								<c:forEach items="${getDept}" var="getDept">
									<option value="${getDept.dept}">${getDept.dept}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
                 </div>
              </div>
           </div>
        </sec:authorize>
        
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
