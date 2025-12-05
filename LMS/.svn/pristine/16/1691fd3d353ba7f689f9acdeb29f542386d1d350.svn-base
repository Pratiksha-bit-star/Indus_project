<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Corporate Product","Enabled","Status"];
      var data    = ["recordID","corpo_product_name","enabled","status"];
      
      $(document).ready(function()
      {

    	  $("#masterForm").validate({
  			 
    	        rules: {
    	        	corpo_product_name :{
    	      		  		required: true,
    	    		        minlength:2,
    	    		        maxlength:25,
    	    		        stringWithspace : true,
    	    		        isEndWithSpace : true,
    	    		        ckeckSpace : true
    	      		  		}
    	        },
    	        messages: {
    	        	corpo_product_name :"Please Enter Product Name"
    	        }
    	      });
    	  loadDataIntoMasterTable('getCorporateProductsList','corporateproducts');
      });
    </script>
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
<h4 class="pageHeader">Corporate Product Master</h4>
<div class="mainpanel">
	<form id="masterForm" method="GET" action="./exporthistory.xls">
		<div class="pageheader" id="pageheader2">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Corporate Product Name
						<div class="input-group">
							<input id="corpo_product_name" type="text" class="form-control" placeholder="Enter product name" name="corpo_product_name" /><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Enabled
						<div class="input-group">
							<select class="form-control" name="enabled" id="enabled">
								<option value="0" selected>False</option>
								<option value="1">True</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Status
						<div class="input-group">
							<select class="form-control" name="status" id="status">
								<option value="Independent" selected>Independent</option>
								<option value="Dependent">Dependent</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12">
						<br> 
						<input type="button" class="btn btn-primary" id="updateRecord"  onclick="sendAction('getCorporateProductsList','update')" value="Update">&nbsp 
						<input type="button" class="btn btn-primary" id="insertRecord" onclick="sendAction('getCorporateProductsList','insert')" value="Insert">
					</div>
					<div class="col-3-12">
						<label style="margin-top:7px;color:red" id="actionInfo"></label>
					</div>
				</div>
			</div>
		</div>

		<input type="hidden" name="recordID" id="recordID">
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
		  <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
		<br />
	</div>
</div>

