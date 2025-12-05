<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script src="<%= context%>/js/mswipe/mswipe_product_master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Sale Type","Product Type","Product Name","Product Price", "Enabled"];
      var data    = ["recordid","sale_type","product_type","product_name","product_prise","enabel"];
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		    position: relative;
		}
    	/* .valid {
    		color:#009900;
		} */
    </style>
    <h4 class="pageHeader">Mswipe Product Master</h4>
    <div class="mainpanel">	
     <form id="masterForm">
        <div class="pageheader" id="pageheader2" style="height: 135px;">
            <div class="media">
              <div class="media-body">
	           	 	<div class="col-3-12 ">Sale Type
						<div class="input-group">
                            <select class="form-control" name="sale_type" id="sale_type">
                            <option value="" selected>----Select------</option>
                               <option value="c">c</option>
                               <option value="d">d</option>
                               <option value="e">e</option>
                               <option value="n">n</option>
                            </select><span class="input-group-addon"></span>
               			</div>
	               	</div>
	               	<div class="col-3-12 ">Product Type
						<div class="input-group">
               			     <select class="form-control" name="product_type" id="product_type">
               			    <option value="" selected>----Select------</option>
                               <option value="c">c</option>
                               <option value="n">n</option>
                            </select><span class="input-group-addon"></span>
               			</div>
	               	</div>
	               	<div class="col-3-12 ">Product Name
						<div class="input-group">
                   			<input id="product_name" type="text" class="form-control" placeholder="Enter product name" name="product_name" /><span class="input-group-addon"></span>
               			</div>
	               	</div>  
	               	<div class="col-3-12 ">Product Price
						<div class="input-group">
                   			<input id="product_prise" type="text" class="form-control" placeholder="Enter product price" name="product_prise" /><span class="input-group-addon"></span>
               			</div>
	               	</div>
                    <div class="col-3-12 ">Enabled
                        <div class="input-group">
                            <select class="form-control" name="enabel" id="enabel">   
                               <option value="0">False</option> 	      
                               <option value="1" selected>True</option>
                            </select><span class="input-group-addon"></span>
                         </div>
                    </div>
					<div class="col-3-12"><br> 
	               		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getMswipeProducts','update')" value="Update">&nbsp
	                    <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getMswipeProducts','insert')" value="Insert"> 
		            </div><br>
	               <div >
	               		<br><label style="margin-top:5px;" id="actionInfo"></label>
	               </div>
				</div>
	          </div>
        </div>
        
        <input type="hidden" name="record_id" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:3px;margin-top: 0px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
        
        
    </div><!-- mainpanel -->

