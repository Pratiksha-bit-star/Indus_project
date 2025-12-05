<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","SOURCENAME","QUANTITY","CATEGORY","SUBPRIORITY","SRC_CAT","PRIORITY"];
      var data    = ["record_id","sourcename","quantity","category","subpriority","src","priority"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	sourcename : {
  	        		required: true,
  	        		isEndWithSpace:true,  
  	        		maxlength:500  	        		
  	        	},
  	        	quantity : {
  	        		required: true,
  	        		isEndWithSpace:true, 
  	        		maxlength:200          		
  	        		
  	        	},
  	        	category : {
  	        		required: true,
  	        		isEndWithSpace:true,  
  	        		maxlength:300
  	        		
  	        	},
  	        	subpriority : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		digits:true,
  	        		NoSpace : true,
  	        		maxlength:3
  	        	},  	        	
  	        	src : {
  	        		required: true,
  	        		isEndWithSpace:true,  	
  	        		maxlength:500,
  	        		stringWithspace : true
  	        		
  	        	},
  	        	priority : {
  	        		required: true,
  	        		isEndWithSpace:true,
  	        		digits:true,
  	        		NoSpace : true,
  	        		maxlength:3
  	        	}
  	        },
  	      messages: {
	        	
  	    	sourcename : {
    	    		required : "Please Enter sourcename",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	quantity : {
    	    		required : "Please Enter quantity",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	category : {
    	    		required : "Please Enter category",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	subpriority : {
    	    		required : "Please Enter subpriority",
    	    		isEndWithSpace : "Phenotype Tested should not end with space"
    	    	}, 
    	    	src : {
    	    		required : "Please Enter src",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	priority : {
    	    		required : "Please Enter priority",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	}
  	        }
  	      });
    	  loadDataIntoMasterTable('GeneFoodSourcesStaticData','IHP_GENE_FOOD_SOURCES');
      });
    </script> 
    <style>
    
    table.dataTable thead > tr > th {
    padding-left: 18px;
    padding-right: 95px;
}
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Gene Food Sources Data Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="sourcename">SourceName</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="sourcename" type="text" class="form-control" placeholder="Enter Sourcename" name="sourcename" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="quantity">Quantity</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="quantity" type="text" class="form-control" placeholder="Enter Quantity" name="quantity" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="category">Category</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<input id="category" type="text" class="form-control" placeholder="Enter Category" name="category" />
							<!-- <textarea style="width: 100%; height: 115px; resize: none;" id="category" class="form-control" placeholder="Enter Category" name="category"></textarea>-->
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="subpriority">SubPriority</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<input id="subpriority" type="text" class="form-control" placeholder="Enter SubPriority" name="subpriority" />
							<!-- <textarea style="width: 100%; height: 115px; resize: none;" id="subpriority" class="form-control" placeholder="Enter SubPriority" name="subpriority"> </textarea>-->
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="src">SRC_CAT</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<input id="src" type="text" class="form-control" placeholder="Enter SRC_CAT" name="src" />
							<!-- <textarea style="width: 100%; height: 115px; resize: none;" id="src-cat" class="form-control" placeholder="Enter SRC_CAT" name="src-cat"> </textarea>-->
							</div>
					</div>
					<div class="col-6-12 ">
						<label for="priority">Priority</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<input id="priority" type="text" class="form-control" placeholder="Enter Priority" name="priority" />					
							<!-- <textarea style="width: 100%; height: 115px; resize: none;" id="priority" class="form-control" placeholder="Enter Priority"
								name="priority"></textarea> -->
						</div>
					</div>
				
				
					<div class="col-6-12">
						<br> 
						 <input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneFoodSourcesStaticData.htm','insert')" value="Insert">
						 <input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneFoodSourcesStaticData.htm','update')" value="Update">
					</div>
				</div>
			</div>
			<br>
		</div>

		<input type="hidden" name="record_id" id="record_id">
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: block;" src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
</div>
