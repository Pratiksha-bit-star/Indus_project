<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","SUMMARY","DISEASE","DESCRIPTION","RECOMMENDATION HIGH RISK","RECOMMENDATION MEDIUM RISK","RECOMMENDATION LOW RISK","GENE_TESTED","GENE_VS_ENVIROMENT","DISEASE PRIORITY","Created By","Updated By"];
      var data    = ["record_id","summary","disease","description","recommendation_high_risk","recommendation_medium_risk","recommendation_low_risk","gene_tested","gene_env","priority","created_by","updated_by"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	disease : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	gene_tested : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	description : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	recommendation_high_risk : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	recommendation_medium_risk : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	recommendation_low_risk : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	gene_env : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	},
  	        	priority : {
  	        		required: true,
  	        		isEndWithSpace:true
  	        	}
  	        },
  	      messages: {
	        	
  	    	disease : {
    	    		required : "Please Enter disease",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    		
    	    	gene_tested : {
    	    		required : "Please Enter Gene Tested",
    	    		isEndWithSpace : "Gene Tested should not end with space"
    	    	},
    	    		
  	      	     	        	
    	    	description : {
    	    		required : "Please Enter Disease Description",
    	    		isEndWithSpace : "Phenotype Description should not end with space"
    	    	},
    	    	recommendation_high_risk : {
    	    		required : "Please Enter Recommendation For High Risk",
    	    		isEndWithSpace : "Recommendation should not end with space"
    	    	},
    	    	recommendation_medium_risk : {
    	    		required : "Please Enter Recommendation For Medium Risk",
    	    		isEndWithSpace : "Recommendation should not end with space"
    	    	},
    	    	recommendation_low_risk : {
    	    		required : "Please Enter Recommendation For Low Risk",
    	    		isEndWithSpace : "Recommendation should not end with space"
    	    	},
    	    	gene_env : {
    	    		required : "Please Enter Gene Vs Environment",
    	    		isEndWithSpace : "Gene Vs Environment should not end with space"
    	    	},
    	    	priority : {
    	    		required : "Please Enter Priority",
    	    		isEndWithSpace : "Priority should not end with space"
    	    	}
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GeneHealthPanelStaticData','IHP_GENE_HEALTH_PANEL_MASTER');
      });
    </script> 
    <style>
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Genetics Health Panel Static Data Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET"">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="disease">Disease</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="disease" type="text" class="form-control" placeholder="Enter Disease" name="disease" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="gene_tested">Gene Tested</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="gene_tested" type="text" class="form-control" placeholder="Enter Gene Tested" name="gene_tested" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="description">Description</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="description" class="form-control" placeholder="Enter Description" name="description"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="recommendation_high_risk">Recommendation High
							Risk</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="recommendation_high_risk" class="form-control" placeholder="Enter Recommendation For High Risk" name="recommendation_high_risk"></textarea>
							</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="recommendation_medium_risk">Recommendation Medium Risk</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="recommendation_medium_risk" class="form-control" placeholder="Enter Recommendation For Medium Risk" name="recommendation_medium_risk"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="recommendation_low_risk">Recommendation Low Risk</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;" id="recommendation_low_risk" class="form-control" placeholder="Enter Recommendation For Medium Risk" name="recommendation_low_risk"></textarea>
							</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="gene_env">Gene Vs Environment</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="gene_env" type="text" class="form-control" placeholder="Enter Gene Enviornment" name="gene_env" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="summary">Summary</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							<input id="summary" type="text" class="form-control" placeholder="Enter Summary" name="summary" />
						</div>
					</div>
					<div class="col-3-12 ">
						<label for="disease">Priority</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							<input id="priority" type="text" class="form-control" placeholder="Enter Priority" name="priority" />
						</div>
					</div>
					<div class="col-6-12">
						<br>
						<input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneHealthPanelStaticData.htm','insert')" value="Insert"> 
						<input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneHealthPanelStaticData.htm','update')" value="Update">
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
		<br />
	</div>
</div>


