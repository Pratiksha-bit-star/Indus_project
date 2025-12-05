<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Event Code","Product Code","Discount Type","Discount","Scheme No","Scheme No Sr","Applicable Paymodes"];
      var data    = ["recordid","eventcode","productcode","disctype","discount","schemeno","schemesrno","applicable_paymodes"];
      
      $(document).ready(function()
      {
    	  	   	  
    	  		jQuery.validator.addMethod(
    			    "percent",
    			    function validate(x) {
    			    	if($('#disc_type').val() == 'Percentage'){
    			        var parts = x.split(".");
    			        if (typeof parts[1] == "string" && (parts[1].length == 0 || parts[1].length > 2))
    			            return false;
    			        var n = parseFloat(x);
    			        if (isNaN(n))
    			            return false;
    			        if (n < 0 || n > 100)
    			            return false;

    			        return true;
    			    } else {return true;} }
,
    			    "Please enter appropriate percentage"
    			);
    	
    	  $("#masterForm").validate({
    		  errorClass: "error",
      		rules: {
      	        	event_code : "required",
      	        	product_code : {
    			        required: true,
    			        digits: true
    				},
      	        	disc_type : "required",
      	        	discount: {
      	        		required: true,
    			        /* digits: true, */
      	        		percent: true       		
      				},       			
      	        	scheme_no : {
    			        digits: true
    				},
    				applicable_paymodes : {
    					required: true
    				},
      	        	scheme_sr_no : {
    			        digits: true
    				}  	  
     	        },
     	       messages: {
      	    	  event_code :"Please Select Event Code",
      	    	 product_code : "Please Select Product Code",
      	    	applicable_paymodes : "Please Enter Applicable Paymodes",
      	    	discount: "Please Enter Discount"
 		  	        },
 		  	     highlight: function(element, errorClass) {}
    	      });
   	  loadDataIntoMasterTable('getProductEventPromo.htm','ProductEventPromo');
      });
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Product Event Promo Details</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 152px;">
            <div class="media">
              <div class="media-body">
	              <div class="col-3-12 ">Event Code<div class="input-group">
							<select class="form-control" name='event_code' id='event_code'>
								<option value="" selected>----Select----</option>
								<c:forEach items="${getPromoEvents}" var="getPromoEvents">
									<option value="${getPromoEvents.eventcode}">${getPromoEvents.eventcode}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div></div>       
	                <div class="col-3-12 ">Product Code<div class="input-group">
	                   <select class="form-control" name='product_code' id='product_code'>
							<option value="" selected>----Select----</option>
							<c:forEach items="${getProducts}" var="getProducts">
								<option value="${getProducts.productcode}">${getProducts.productcode}</option>
							</c:forEach>
						</select><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Discount Type<div class="input-group">
	                	<select class="form-control" name='disc_type' id='disc_type'>
							<option value="Amount">Amount</option>
							<option value="Percentage">Percentage</option>								
						</select>
						<span class="input-group-addon"></span>
	                </div></div> 
	                <div class="col-3-12 ">Applicable Paymodes<div class="input-group">
	                   <input id="applicable_paymodes" type="text" class="form-control" placeholder="Enter Applicable Paymodes" name="applicable_paymodes" maxlength="80" /><span class="input-group-addon"></span>
	                </div></div>                  
              </div>
              <div class="media-body">  
	              <div class="col-3-12 ">Discount<div class="input-group">
	                   <input id="discount" type="text" class="form-control" placeholder="Enter Discount" name="discount" /><span class="input-group-addon"></span>
	                </div></div>  
	                <div class="col-3-12 ">Scheme No<div class="input-group">
	                   <input id="scheme_no" type="text" class="form-control" placeholder="Enter Scheme No" name="scheme_no" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Scheme Sr No<div class="input-group">
	                   <input id="scheme_sr_no" type="text" class="form-control" placeholder="Enter Scheme Sr No" name="scheme_sr_no" maxlength="10"/><span class="input-group-addon"></span>
	                </div></div>
	                 <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getProductEventPromo.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getProductEventPromo.htm','insert')" value="Insert"> 
               </div><br>
               <br>
               <div ><br><label style="margin-top:5px;" id="actionInfo"></label>
               </div>
              </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
        <div class="contentpanel">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
    </div><!-- mainpanel -->
<%@ include file="../New_Form.jsp" %>
