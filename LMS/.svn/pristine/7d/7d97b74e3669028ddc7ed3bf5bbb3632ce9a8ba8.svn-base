<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Status","Department","Percentage","Code","Enable"];
      var data    = ["recordid","status","department","percentage","code","enable"];
      
      $(document).ready(function()
      {
    	  $("#masterForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	status :{
  		  		required: true,
		        isEndWithSpace : true,
  		  		},
  		  	percentage :{
  		  	required: true,
  		  	number: true
  		  	},
  		    code: {
  		    required: true,
  		    }
  	        },
  	      messages: {
	  			  status : "Please Enter Enquiry Status",
	  			  percentage:{
	  				required: "Please Enter Completion Percentage",
	  				number: "Enter Only Digits"
	  			    },
	  			  code: {
	  				required: "Please Enter Enquiry Code"
	  			    }
				  }
  	      });
   	  loadDataIntoMasterTable('getStatusEnquiry.htm','IHP_STATUSENQUIRY');  
      });
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Status Enquiry</h4>
    <div class="mainpanel">
     <form id="masterForm">
        <div class="pageheader" id="pageheader2" style="height: 135px;">
            <div class="media">
              <div class="media-body">
                <div class="col-3-12 ">Status of Enquiry <div class="input-group">
                   <input id="status" type="text" class="form-control" placeholder="Enquiry Status" name="status" /><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12">
						Department
						<div class="input-group">
							<select class="form-control" name='department' id='department'>
								 <option value="" selected>----Select------</option>
								<c:forEach items="${getDept}" var="getDept">
									<option value="${getDept.dept}">${getDept.dept}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
                <div class="col-3-12 ">Completion Percentage<div class="input-group">
                   <input id="percentage" type="text" class="form-control" placeholder="Completion Percentage" name="percentage" /><span class="input-group-addon"></span>
                </div></div>
                <div class="col-3-12 ">Enquiry Code<div class="input-group">
                   <input id="code" type="text" class="form-control" placeholder="Enquiry Code" name="code" /><span class="input-group-addon"></span>
                </div></div>
               
                <div class="col-3-12 ">Enabled<div class="input-group">
                   <select class="form-control" name="enabled" id="enabled">   
                      <option value="0" selected>false</option> 	      
                      <option value="1">true</option>
                   </select><span class="input-group-addon"></span>
                </div></div>
               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getStatusEnquiry.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getStatusEnquiry.htm','insert')" value="Insert"> 
               </div><br>
               <div ><br><br><label style="margin-top:5px;color:green" id="actionInfo"></label>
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
<%-- <%@ include file="../New_Form.jsp" %> --%>
