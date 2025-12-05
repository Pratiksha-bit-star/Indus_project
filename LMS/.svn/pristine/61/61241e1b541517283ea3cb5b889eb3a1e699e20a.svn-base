<%@ include file="../HeaderWithLeftPanel.jsp" %> 
  <script src="<%= context%>/js/master.js"></script>
  <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["recordID","GROUP LOCATION NAME","USER NAME","CREATED BY","UPDATED BY","CREATED DATE","MODIFIED DATE","ENABLED"];
      var data    = ["record_id","group_location_name","phcUserName","created_by","updated_by","creationDate","modifiedDate","enable"];
      
      $(document).ready(function()
      {
    	  $('#group_loc_name').keyup(function(){
              this.value = this.value.toUpperCase();
      	  });
    	  
    	  $( "#phc" ).addClass( "active" );  
    	  $("#masterForm").validate({
  			rules: {
  				errorClass: "error",
  				group_loc_name :{
      				 required:true,
      				 minlength : 3,
					 maxlength : 25,
      				 stringWithspace : true,
					 notAllowSpecialSym :true,
					 isEndWithSpace : true,
					 ckeckSpace : true
      			}
      		},
      		messages: {
      			group_loc_name : "Please Select Group Location"
      		}
      			
      	});
      loadDataIntoMasterTable('getPhcGroupLocationMaster.htm','PhcGroupLocationMaster');
      PHCUserListData();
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
    <h4 class="pageHeader">PHC Group Location Master</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 112px;">
            <div class="media">
              <div class="media-body">
                  <div class="col-3-12 ">Group Location Name<div class="input-group">
                     <input id="group_loc_name" type="text" class="form-control" placeholder="Enter Group Location Name" name="group_loc_name"/><span class="input-group-addon"></span>
                  </div></div>     
                  <div class="col-3-12">
						User Name
						<div class="input-group">
							<select class="form-control" name='EMP_USERNAME' id='EMP_USERNAME'>
								<option value=All selected>All</option> 
								
								 <c:forEach items="${usernameList}" var="username">
									<option value="${username}">${username}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
				  </div> 
                  <div class="col-3-12 ">Enabled<div class="input-group">
                     <select class="form-control" name="enable" id="enable">   
                        <option value="0">False</option> 	      
                        <option value="1" selected>True</option> 
                     </select><span class="input-group-addon"></span>
                  </div></div>
                  <div class="col-3-12"><br> 
               	  		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPhcGroupLocationMaster.htm','update')" value="Update">&nbsp
                        <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPhcGroupLocationMaster.htm','insert')" value="Insert"> 
                  </div>
                   <label style="margin-top:6px;color:green;margin-left:75%;" id="actionInfo"></label>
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
 
