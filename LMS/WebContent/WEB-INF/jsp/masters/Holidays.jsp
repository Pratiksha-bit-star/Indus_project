<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Holiday","Holiday occasion","Category","Enabled","Type","ModifiedDate"];
      var data    = ["recordid","holiday","holiday_occasion","category","enable","type","modifiedDate"];
      
      $(document).ready(function()
      {
  	  
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	          rules: {
	        		holiday : "required",
	        		holiday_occasion:{
		          	 required : true,
		   			 stringWithspace:true
		        }
	       	 },
	       	 messages: {
	        	    holiday :"Please Select Holiday",
	        		holiday_occasion: {
	   	            	  required:'Please Enter Occasion',
	   	            	  stringWithspace:'Please Enter Valid Data'
	   	                }
	        }
  	        
  	      });
   	  loadDataIntoMasterTable('getHolidays.htm','Holidays');
      });
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Holiday</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2">
            <div class="media">
              <div class="media-body">
                <!-- <div class="col-3-12 ">Holiday<div class="input-group">
                   <input id="holiday" type="text" class="form-control" placeholder="MMM dd, yyyy hh:mm:ss" name="holiday" /><span class="input-group-addon"></span>
                </div></div> -->
                 <div class="col-3-12 ">Holiday<div class="input-group">
                    <input type="text" class="form-control" placeholder="mm-dd-yyyy" id="datepicker7" name="holiday" readonly/>
                     <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker7').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                 </div></div> 
                 
                 
                  <div class="col-3-12 ">Occasion<div class="input-group">
                    <input id="holiday_occasion" type="text" class="form-control" placeholder="Ex:Independence day" name="holiday_occasion" maxlength="30" />
                </div></div>
                 
                 
                 
                <!-- <div class="col-3-12 ">Category<div class="input-group">
                   <select class="form-control" name="category" id="category">   
                      <option value="" selected>--Select--</option> 	      
                      <option value="Indus">Indus</option>
                      <option value="Govt">Govt</option>                      
                   </select><span class="input-group-addon"></span>
                </div></div> -->
                <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enabled" id="enabled">   
                      <option value="0" selected>False</option> 	      
                      <option value="1">True</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getHolidays.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getHolidays.htm','insert')" value="Insert"> 
               </div><br>
               <div ><br><label style="margin-top:5px;" id="actionInfo"></label>
               </div>
              </div>
            </div>
        </div><!-- pageheader3 -->
       <%--  <sec:authorize url="/masterDeptDropBox">	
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
        </sec:authorize> --%>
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
