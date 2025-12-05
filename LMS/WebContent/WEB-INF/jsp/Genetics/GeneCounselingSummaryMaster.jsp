<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","REPORT_VERSION","GENDER","DISEASE","Priority","ASSOCIATED RISK FACTORS","Survelliance Strategey","Created By","Updated By"];
      var data    = ["record_id","REPORT_VERSION","GENDER","disease","priority","associated_risk_factors","survelliance_strategey","created_by","updated_by"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	disease : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		 maxlength: 30
  	        	},
  	        	priority : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		maxlength: 2,
  	        		 digits: true
  	        	},
  	        	associated_risk_factors : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		maxlength: 500
  	        	},
  	        	survelliance_strategey : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		maxlength: 1000
  	        	}
  	        },
  	      messages: {
	        	
  	    	disease : {
    	    		required : "Please Enter disease",
    	    		isEndWithSpace : "Disease should not end with space",
    	    		maxlength : "Disease should have maxlength 30 character"
    	    	},
    	    	priority : {
    	    		required : "Please Enter Priority",
    	    		isEndWithSpace : "Priority should not end with space",
    	    		maxlength : "Priority should have maxlength 2 character",
    	    		digits : "Priority should have only digit"
    	    	},
    	    		
    	    	associated_risk_factors : {
    	    		required : "Please Enter Associated Risk Factors",
    	    		isEndWithSpace : "Associated Risk Factors should not end with space",
    	    		maxlength : "Associated Risk Factors should have maxlength 500 character"
    	    	},
    	    		
  	      	     	        	
    	    	survelliance_strategey : {
    	    		required : "Please Enter Survelliance Strategey",
    	    		isEndWithSpace : "Survelliance Strategey should not end with space",
    	    		maxlength : "Survelliance Strategey should have maxlength 1000 character"
    	    	}
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GeneCounselingSummaryData','IHP_GENE_COUNS_SUMMARY_MASTER');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Genetics Counseling Summary Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET"">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
			<div class="media-body">
			<div class="col-6-12">							
						<label for="disease">Report Version</label>
						<div class="input-group">
						<span class="input-group-addon"></span> 
						<select class="form-control" name="REPORT_VERSION" id="REPORT_VERSION" onchange="checkVersion(this)">
                        <option value="v1" selected>v1</option>
                        <option value="v2">v2</option>
                        <option value="v2.1">v2.1</option>
                     </select>
		                </div>
					</div>
                            
                <div class="col-6-12 ">
					<label for="disease">Gender</label>
					<div class="input-group">
					<span class="input-group-addon"></span> 
                    <select class="form-control" name="GENDER" id="GENDER">   
                   	    <option value="Male" selected>Male</option> 	      
                        <option value="Female">Female</option>
                   </select>
                </div></div>
			</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="disease">Disease</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="disease" type="text" class="form-control" placeholder="Enter Disease" name="disease" />
						</div>
					</div>
					<div class="col-6-12 ">
					     <label for="priority">Priority</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							<input id="priority" type="text" class="form-control" placeholder="Enter Priority" name="priority" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="associated_risk_factors">Associated Risk Factors</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="associated_risk_factors" class="form-control" placeholder="Enter Associated Risk Factors" name="associated_risk_factors"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="survelliance_strategey">Recommended Tests</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="survelliance_strategey" class="form-control" placeholder="Enter Recommended Tests" name="survelliance_strategey"></textarea>
							</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12">
						<br>
						<input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneCounselingSummaryMaster.htm','insert')" value="Insert"> 
						<input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneCounselingSummaryMaster.htm','update')" value="Update">
					</div>
				</div>

			</div>
			<br>
		</div>

		<input type="hidden" name="record_id" id="record_id"> 
		<input type="hidden" name="type" id="type" value="Disease">
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;"src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br/>
	</div>
</div>


