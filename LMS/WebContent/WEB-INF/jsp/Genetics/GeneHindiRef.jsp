<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","TERM_IN_REPORT","COMMON_NAME","PRIORITY"];
      var data    = ["record_id","term_in_report","common_name","priority"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	term_in_report : {
  	        		required: true,
  	        		isEndWithSpace:true,  	        		
  	        		maxlength:500,
  	        		stringWithspace : true
  	        	},
  	        	common_name : {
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
	        	
  	    	term_in_report : {
    	    		required : "Please Enter term_in_report",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	common_name : {
    	    		required : "Please Enter common_name",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	priority : {
    	    		required : "Please Enter priority",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	}
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GeneHindiRefStaticData','IHP_GENE_HINDI_REF');
      });
    </script> 
    <style>
    
    table.dataTable thead > tr > th {
    padding-left: 18px;
    padding-right: 50px;
}
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Gene Hindi Ref Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="term_in_report">TERM IN REPORT</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="term_in_report" type="text" class="form-control" placeholder="Enter TERM IN REPORT" name="term_in_report" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="common_name">COMMON NAME</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="common_name" type="text" class="form-control" placeholder="Enter COMMON NAME" name="common_name" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						<label for="priority">Priority</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="priority" type="text" class="form-control" placeholder="Enter Priority" name="priority" />
						</div>
					</div>
					<div class="col-6-12">
						<br> 
						 <input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneHindiRefStaticData.htm','insert')" value="Insert">
						 <input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneHindiRefStaticData.htm','update')" value="Update">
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
