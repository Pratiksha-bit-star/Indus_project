<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","TRAIT","OUTCOME","RESULT","COMB CODE","COMB CODE DETAILS","BMI NORML","BMI OVERWEIGHT","BMI OBESE","BMI UNDERWEIGHT","CHILDREN GROUP","TEENAGERS","PRIORITY","REPORT VERSION","CREATED BY","UPDATED BY"];
      var data    = ["record_id","traits","outcome","result","combination_code","comb_code_details","bmi_normal","bmi_overweight","bmi_obese","bmi_underweight","children_group","teenagers","priority","report_version","created_by","updated_by"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	trait : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	outcome : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	result : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	combination_code : {
  	        		//required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	comb_code_details : {
  	        		//required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	bmi_normal : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	bmi_overweight : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	bmi_underweight : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	children_group : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	teenagers : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	priority : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	report_version : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	}
  	        },
  	      messages: {
	        	
  	    	trait : {
    	    		required : "Please Enter disease",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	outcome : {
    	    		required : "Please Enter outcome",
    	    		isEndWithSpace : "Outcome should not end with space"
    	    	},
    	    	result : {
    	    		required : "Please Enter result",
    	    		isEndWithSpace : "Result should not end with space"
    	    	},
    	    		
    	    	combination_code : {
    	    		required : "Please Enter Combination Code",
    	    		isEndWithSpace : "Combination Code should not end with space"
    	    	},
    	    		
  	      	     	        	
    	    	comb_code_details : {
    	    		required : "Please Enter Comb Code Details",
    	    		isEndWithSpace : "Comb Code Details should not end with space"
    	    	},
    	    	bmi_normal : {
    	    		required : "Please Enter Bmi Normal",
    	    		isEndWithSpace : "Bmi Normal should not end with space"
    	    	},
    	    	bmi_overweight : {
    	    		required : "Please Enter Bmi Overweight",
    	    		isEndWithSpace : "Bmi Overweight should not end with space"
    	    	},
    	    	bmi_obese : {
    	    		required : "Please Enter Bmi obese",
    	    		isEndWithSpace : "Bmi Obese should not end with space"
    	    	},
    	    	bmi_obese : {
    	    		required : "Please Enter Bmi underweigth",
    	    		isEndWithSpace : "Bmi underweigth should not end with space"
    	    	},
    	    	children_group : {
    	    		required : "Please Enter Children's Group Details",
    	    		isEndWithSpace : "Children's Group Details should not end with space"
    	    	},
    	    	teenagers : {
    	    		required : "Please Enter Teenagers's Details",
    	    		isEndWithSpace : "Teenagers's Details should not end with space"
    	    	},
    	    	priority : {
    	    		required : "Please Enter priority",
    	    		isEndWithSpace : "Priority should not end with space"
    	    	},
    	    	report_version : {
    	    		required : "Please Enter Report_Version",
    	    		isEndWithSpace : "Report_Version should not end with space"
    	    	}
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GeneSummaryAutoMasterData','IHP_GENE_COUNS_AUTO_SUM_MASTER');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Genetics Nutrition Panel Static Data Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="trait">Trait</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="trait" type="text" class="form-control" placeholder="Enter Trait" name="trait" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="outcome">Outcome</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="outcome" type="text" class="form-control" placeholder="Enter Outcome" name="outcome" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="result">Result</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="result" type="text" class="form-control" placeholder="Enter Result" name="result" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="combination_code">Combination Code</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="combination_code" type="text" class="form-control" placeholder="Enter Combination Code" name="combination_code" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="comb_code_details">Combination Code Details</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="comb_code_details" class="form-control" placeholder="Enter Combination Details" name="comb_code_details"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="bmi_normal">BMI Normal</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="bmi_normal" class="form-control" placeholder="Enter Bmi normal" name="bmi_normal"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="bmi_overweight">BMI Overweight</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="bmi_overweight" class="form-control" placeholder="Enter BMI Overweight"
								name="bmi_overweight"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="bmi_obese">BMI Obese</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="bmi_obese" class="form-control" placeholder="Enter BMI Obese" name="bmi_obese"></textarea>
							</div>
					</div>
				</div>

				<div class="media-body">
				<div class="col-6-12 ">
						<label for="children_group">BMI Underweight</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="bmi_underweight" class="form-control" placeholder="Enter Bmi underweigth" name="bmi_underweight"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="children_group">Children Group</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="children_group" class="form-control" placeholder="Enter Children Group" name="children_group"></textarea>
						</div>
					</div>
					
				</div>
				<div class="media-body">
				<div class="col-6-12 ">
						<label for="teenagers">TEENAGERS</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
						<textarea style="width: 100%; height: 115px; resize: none;" id="teenagers" class="form-control" placeholder="Enter Children Group" name="teenagers"></textarea>
						</div>
					</div>
				<div class="col-3-12 ">
						<label for="priority">Priority</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="priority" type="text" class="form-control" placeholder="Enter Priority" name="priority" />
						</div>
					</div>
					<div class="col-3-12 ">
						<label for="reportversion">Report Version</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="report_version" type="text" class="form-control" placeholder="Enter Report Version" name="report_version" />
						</div>
					</div>
					<div class="col-6-12">
						<br> 
						 <input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneSummaryAutoMaster.htm','insert')" value="Insert">
						 <input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneSummaryAutoMaster.htm','update')" value="Update">
					</div>
				</div>
			</div>
			<br>
		</div>

		<input type="hidden" name="record_id" id="record_id">
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
</div>
