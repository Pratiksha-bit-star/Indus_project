<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/genetics/geneticsmasters.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["RECORD_ID","TERM","TERM_DESC","PRIORITY"];
      var data    = ["record_id","term","term_desc","priority"];
      
      $(document).ready(function()
      {
    	  $("#HealthPanelForm").validate({
    		  errorClass: "error",
  	        rules: {
  	        	term : {
  	        		required: true,
  	        		isEndWithSpace:true,  	        		
  	        		maxlength:500,
  	        		stringWithspace : true
  	        	},
  	        	term_desc : {
  	        		required: true,
  	        		isEndWithSpace:true,  	        			        
  	        		maxlength:1000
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
	        	
  	    	term : {
    	    		required : "Please Enter term",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	term_desc : {
    	    		required : "Please Enter term_desc",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	},
    	    	priority : {
    	    		required : "Please Enter priority",
    	    		isEndWithSpace : "Phenotype should not end with space"
    	    	}
  	        }
  	        
  	      });
    	  loadDataIntoMasterTable('GeneGlossaryStaticData','IHP_GENE_GLOSSARY');
      });
      
    </script> 
    <style>
    
     table.dataTable thead > tr > th {
    		padding-left: 18px;
    		padding-right: 188px;
    	    /* padding-right: 188px; */
    	}
    
    	.error {
		    color:red;  /* red */
		}
		.media-body {margin-bottom:5px} 
		.btn.btn-primary.genbtn {width: 120px;padding: 4px;margin-top: 5px;margin-right: 5px;}
    </style>
<h4 class="pageHeader">Gene Glossary Master</h4>
<div class="mainpanel">
	<form id="HealthPanelForm" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="term">TERM</label>
						<div class="input-group">
							<span class="input-group-addon"></span> 
							 <input id="term" type="text" class="form-control" placeholder="Enter TERM" name="term" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="term_desc">TERM_DESC</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							 <input id="term_desc" type="text" class="form-control" placeholder="Enter TERM_DESC" name="term_desc" />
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
						 <input type="button" class="btn btn-primary genbtn" id="insertRecord" onclick="sendAction('GeneGlossaryStaticData.htm','insert')" value="Insert">
						 <input type="button" class="btn btn-primary genbtn" id="updateRecord" onclick="sendAction('GeneGlossaryStaticData.htm','update')" value="Update">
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
