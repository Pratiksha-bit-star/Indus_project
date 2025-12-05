<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Reason","Validity","Enabled","Department"];
      var data    = ["recordid","reason","validity","enable","department"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	reason : "required"			
  	        },
  	        messages: {
  	        	reason :"Please Enter Reason"
  	        }
  	      });
   	  loadDataIntoMasterTable('getReasons.htm','Reason');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Reason</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2">
            <div class="media">
              <div class="media-body">
                <div class="col-3-12 ">Reason<div class="input-group">
                   <input id="reason" type="text" class="form-control" placeholder="Enter Reason" name="reason" maxlength="100" /><span class="input-group-addon"></span>
                </div></div>
                <div class="col-3-12 ">Validity<div class="input-group">
                   <select class="form-control" name="validity" id="validity">   
                   <option value="V" selected>Valid</option> 	      
                      <option value="NV">Not Valid</option>
                       <option value="B">Blank</option>
                        <option value="O">Other</option> 
                                      </select><span class="input-group-addon"></span>
                </div></div>
                <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enabled" id="enabled">   
                      <option value="0" selected>False</option> 	      
                      <option value="1">True</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getReasons.htm','update')" value="Update">&nbsp          		

                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getReasons.htm','insert')" value="Insert"> 
               </div><br>
               <div ><br><label style="margin-top:5px; color:green;margin-left:825px;" id="actionInfo"></label>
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
