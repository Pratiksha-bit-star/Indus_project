<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
    //---------------- This variable defines the table header for the page ------------------------------------------------------------
    var headers = ["Record ID","Product Code","Product Name","Product Short Code","Product Type","Product Tests","Product Off Price",
                    "Product MRP","Product Status","Doller Price","AED price","Visibility Flag","Thumbnaimage Path","Product Description","View Details Link"];
   /*"Product Date Added","Product Sale Start Date","Product Last Modified","Product Sale End Date","Product Order","USD Price BK","USD Price",,"Joining Type"  */
    var data    = ["recordID","product_code","product_name","product_short_code","product_type","product_tests","product_off_Price",
                   "product_MRP","produst_status","dollar_price","AED_price","visibility_flag","thumbnaimage_path","product_desc","view_details_link"];
    /*"product_date_added","product_sale_start_date","product_Last_modified","product_sale_end_date","product_order", "USD_price_BK","USD_price","joining_type" */
      $(document).ready(function() {
    	  jQuery('#datepickerBlank').datepicker({dateFormat: 'dd-mm-yy', minDate: 0}).datepicker();
    	  jQuery('#datepickerBlank1').datepicker({dateFormat: 'dd-mm-yy', minDate: 0}).datepicker();
    	  $( "#product_code" ).focus(function() {    		 
    		  $('#actionInfo').empty();
    		});
    	  $("#masterForm").validate({
    		  errorClass: "error",
      		rules: {
      				product_code : {
    			        required: true,
    			        digits: true,
    			        maxlength: 5
    				},
    				//product_name :"required", 
    				product_name : {
    			        required: true,
    			        stringWithspace:true
    				},
    				product_type : {
    			       	 digits: true
    				},
    				product_tests : {
    			        digits: true
    				},
    				product_off_Price : {
    					  digits: true
    				},
    				
    				product_MRP : {
    			        required: true,
    			        digits: true
    				},
    				AED_price : {
    			        digits: true
    				},
    				produst_status: {
    					 maxlength : 1,
    					 required: true
    				},
    				dollar_price : {
	  					  digits: true
	  						
	  				},
	  				product_short_code:{
	  					required: true,
	  					alpha: true
	  				}
						product_desc:{
	  					required: true,
	  					//alpha: true  					
    			                         stringWithspace:true
	  				},
	  				view_details_link :{
	  					required: true,
       				                 
       			    }
      		},
      		 messages: {
       			product_code :{
       				 required: "Please Enter Product Code",
       				 digits: "Please Enter Only Digits"
       			    },
       			//product_name : "Please Enter Product Name",
       			product_name :{
      				 required: "Please Enter Product Name",
      				 stringWithspace:"Please Enter Valid Data"
      			    },
       			//product_short_code : "Please Enter Short Code",
       			product_short_code :{
      				 required: "Please Enter Short Code"
      			    },
       		    product_MRP : {
       		    	 required: "Please Enter Product MRP",
       		    	 digits: "Please Enter Only Digits"
       		        },
       		  	AED_price : {
       		  	    digits: "Please Enter Only Digits"
       		  	    },
       		    product_type : {
         		  	digits: "Please Enter Only Digits"
         		  	},
                 product_off_Price: {
         		  	digits: "Please Enter Only Digits"
         		  	},
                 product_tests :{
         		  	digits: "Please Enter Only Digits"
         		  	},
         	    dollar_price: {
         		  	digits: "Please Enter Only Digits"
         		  	},
         		  	product_desc :{
          				 required: "Please Enter Product Code",
          				 stringWithspace:"Please Enter Valid Data"
          			    },
          			  view_details_link :{
            				 required: "Please Enter Product Code" 
            			    }
 	  	        }
    	        
    	      });
   	  loadDataIntoMasterTable('getProductMasters.htm','ProductMaster');
      });      
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Product Master</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 418px;">
            <div class="media">
              <div class="media-body">
	           	 	<div class="col-3-12 ">Product Code*<div class="input-group">
	           	 		<input id="product_code" type="text" class="form-control" placeholder="Enter Product Code" name="product_code" maxlength="5"/><span class="input-group-addon"></span>
					</div></div> 
					<div class="col-3-12 ">Product Name*<div class="input-group"> 
						<input id="product_name" type="text" class="form-control" placeholder="Enter Product Name" name="product_name" maxlength="100" /><span class="input-group-addon"></span>
	               	</div></div>
	               	<div class="col-3-12 ">Product Short Code*<div class="input-group"> 
						<input id="product_short_code" type="text" class="form-control" placeholder="Enter Product Short Code" name="product_short_code" maxlength="10" /><span class="input-group-addon"></span>
	               	</div></div>
	               	
					<div class="col-3-12 ">Product Type<div class="input-group">
						<input id="product_type" type="text" class="form-control" placeholder="Enter Product Type" name="product_type" maxlength="5"/><span class="input-group-addon"></span>
	               	</div></div>
	               
	          </div>
	               	<div class="media-body"> 
	               		<div class="col-3-12 ">Product Tests
							<div class="input-group">
	                   			<input id="product_tests" type="text" class="form-control" placeholder="Enter Product Test" name="product_tests" maxlength="3"/><span class="input-group-addon"></span>
	               			</div>
	               		</div>
	               		<div class="col-3-12 ">Product Off Price
							<div class="input-group">
	                   			<input id="product_off_Price" type="text" class="form-control" placeholder="Enter Product Off Price" name="product_off_Price" maxlength="5" /><span class="input-group-addon"></span>
	               			</div>
	               		</div> 
	               		<div class="col-3-12 ">Product MRP
							<div class="input-group">
	                   			<input id="product_MRP" type="text" class="form-control" placeholder="Enter Product MRP" name="product_MRP" maxlength="5" /><span class="input-group-addon"></span>
	               			</div>
	               		</div> 
	               		<div class="col-3-12 ">Product Status<div class="input-group">							
							<select class="form-control" name='produst_status' id='produst_status'>
								<option value="A">A</option>
								<option value="N">N</option>
							</select>
							<span class="input-group-addon"></span>
						</div></div>
					</div>
					<div class="media-body">
						<div class="col-3-12 ">Dollar Price
							<div class="input-group">
	                   			<input id="dollar_price" type="text" class="form-control" placeholder="Enter Product Dollar Price" name="dollar_price" maxlength="4" /><span class="input-group-addon"></span>
	               			</div>
	               		</div> 
						<div class="col-3-12 ">Visibility Flag<div class="input-group">
							
							<select class="form-control" name='visibility_flag' id='visibility_flag'>
								<option value="0" >False</option>
								<option value="1" >True</option>
							</select>
							<span class="input-group-addon"></span>
						</div></div>
						<div class="col-3-12 ">Thumbnail image path
							<div class="input-group">
	                   			<input id="thumbnaimage_path" type="text" class="form-control" placeholder="Enter Thumbnaimage path" name="thumbnaimage_path" /><span class="input-group-addon"></span>
	               			</div>
	               		</div>
	               		<div class="col-3-12 ">AED Price
							<div class="input-group">
	                   			<input id="AED_price" type="text" class="form-control" placeholder="Enter AED Price" name="AED_price" maxlength="5" /><span class="input-group-addon"></span>
	               			</div>
						</div>
	            </div>
				<div class="media-body">
					<div class="col-3-12 ">Product Sale Start Date <div class="input-group">
	                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickerBlank" name="Product_sale_start_date" readonly="readonly"/>
	                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepickerBlank').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
	                 </div></div> 
	                  <div class="col-3-12 ">Product Sale End Date<div class="input-group">
	                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickerBlank1" name="Product_sale_end_date" readonly="readonly"/>
	                       <span class="input-group-addon"><a href="#" onclick="$('#datepickerBlank1').datepicker('show'); return false" ><i class="glyphicon glyphicon-calendar"></i></a></span>
	                   </div></div>
	                 <div class="col-3-12 ">Product Description*
							<div class="input-group">
		                 			<textarea style="width:498px;height:115px;resize: none;margin-left: -7px;margin-top: 2px;" id="product_desc" class="form-control" placeholder="Enter Description" name="product_desc" maxlength="1000" ></textarea>
		                 			<span class="input-group-addon"></span>
		             		</div>
		             	</div>
		             	
		             	<div class="col-3-12 " style="margin-left: 1px; margin-top: -80px;">View Details Link*<div class="input-group">
							<input id="view_details_link" type="text" class="form-control" placeholder="Enter Link" name="view_details_link" /><span class="input-group-addon"></span>
						</div></div>	
		             	
		            <div class="col-3-12" style="margin-top: -30px"><br>
	               		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getProductMasters.htm','update')" value="Update">&nbsp
	                    <input style="margin-left:13px;" type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getProductMasters.htm','insert')" value="Insert"> 
		            <label style="width: 128px;margin-left: 169px;" id="actionInfo"></label>
		            </div><br>	             
				</div>
            </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:233px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
        
        
    </div><!-- mainpanel -->

