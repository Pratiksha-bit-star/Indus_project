<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script src="<%= context%>/js/mswipe/mswipeRunner.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","NAME","Runner ID","LOCATION", "Enabled","Employee ID"];
      var data    = ["recordid","name","runnerID","location", "enabled","empID"];
    </script> 
    <style>
    .error {
	color: red;
      }
</style>
    <h4 class="pageHeader">Mswipe Runner</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 190px;">
            <div class="media">
              <div class="media-body">
	           	 	<div class="col-3-12 ">Name
						<div class="input-group">
                   			<input id="name" type="text" class="form-control" placeholder="Enter name" name="name" /><span class="input-group-addon"></span>
               			</div>
	               	</div>
	               	<div class="col-3-12 ">Runner ID
						<div class="input-group">
                   			<input id="runnerID" type="text" class="form-control" placeholder="Enter runner id" name="runnerID" /><span class="input-group-addon"></span>
               			</div>
	               	</div> 
	               	<div class="col-3-12 ">Location
						<div class="input-group">
                   			<input id="location" type="text" class="form-control" placeholder="Enter location" name="location" /><span class="input-group-addon"></span>
               			</div>
	               	</div>  
	               	<div class="col-3-12 ">Enabled
                        <div class="input-group">
                            <select class="form-control" name="enabled" id="enabled">   
                               <option value="0">False</option> 	      
                               <option value="1" selected>True</option>
                            </select><span class="input-group-addon"></span>
                         </div>
                    </div>
                    	<div class="col-3-12 ">Employee ID
						<div class="input-group">
                   			<input id="empID" type="text" class="form-control" placeholder="Enter Employee id" name="empID" /><span class="input-group-addon"></span>
               			</div>
	               	</div>
					
	               <div>
	               		<br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
				</div>
				
				<div class="col-3-12" style=""><br> 
	               		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getMswipeRunner.htm','update')" value="Update">&nbsp
	                    <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getMswipeRunner.htm','insert')" value="Insert"> 
		            </div>
				
	          </div>
        </div>
        
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:3px;margin-top: 0px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
        
        
    </div><!-- mainpanel -->

