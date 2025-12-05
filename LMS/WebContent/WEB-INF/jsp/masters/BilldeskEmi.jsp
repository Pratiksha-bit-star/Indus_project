<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/customValidation.js"></script>
<script src="<%= context%>/js/master.js"></script>
<script>
	      //---------------- This variable defines the table header for the page ------------------------------------------------------------
	      var headers = ["Record ID","Bank Name","Months","Status","Interest Rate","Interest Rate BK"];
	      var data    = ["recordID","EMI_BANKNAME","EMI_MONTH","STATUS","EMI_INT","EMI_INT_BK"];
	      
	      $(document).ready(function()
	      {
	    	    $('#EMI_BANKNAME').keyup(function(){
	              this.value = this.value.toUpperCase();
	      	    });
	    	    jQuery.validator.addMethod("integerOrDecimal", function(value,
	    				element) {
	    			var flag = false;
	    			var str = /[0-9]*\.?[0-9_]+$/;
	    			if (str.test(value)) {
	    				flag = true;
	    			}
	    			return flag;
	    		}, "Only Integer and Decimal allowed."); 
	    		
	    	  $("#masterForm").validate({	
	    		  errorClass: "error",
	    	        rules: {
	    	        	    EMI_BANKNAME : 
	    	        		{
	    	        		    required: true,
	    	        		    OnlyString:true
	    	        		},
	    	        		EMI_MONTH :
	    	        		{
	    	        			required: true,
		    	        		digits:true
	    	        		},
	    	        		EMI_INT :
	    	        		{
	    	        		    required: true,
	    	        		    integerOrDecimal:true
	    	        		}, 
	    	        		EMI_INT_BK:
	    	        		{
		    	        	    // digits:true
	    	        		},
	    	        },
	    	        messages: {
	    	        	EMI_BANKNAME : "Please Enter Bank Name",
	    	        	EMI_MONTH :{
	    	        		required : "Please Enter Month",
	    	        		digits: "Enter Only Digits"
	    	        	}, 
	     	            EMI_INT : "Please Enter Interest Rate",
	          				  }
	    	      });
	    	  loadDataIntoMasterTable('getBilldeskEmi.htm', 'BILLDESK_EMI_BANK');
	      });
    </script> 
    <style>
    .error{color:red;}
    </style>
   
    <h4 class="pageHeader">Billdesk EMI</h4>
	<div class="mainpanel">
	     <form id="masterForm" method="GET" action="./exporthistory.xls">
	        <div class="pageheader" id="pageheader2" style="padding: 5px; padding-left: 15px;border-bottom: 1px solid #eee;padding-bottom: 20px;height: 164px;">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 ">EMI Bank Name<div class="input-group">
	                   <input id="EMI_BANKNAME" type="text" class="form-control" placeholder="Enter Bank Name" name="EMI_BANKNAME" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Months<div class="input-group">
	                   <input id="EMI_MONTH" type="text" class="form-control" placeholder="Enter No Of Months" name="EMI_MONTH" /><span class="input-group-addon"></span>
	                </div></div>		  
	                <div class="col-3-12 ">Status<div class="input-group">
	                   <select class="form-control" name="STATUS" id="STATUS">   
	                      <option value="A" selected>A</option> 
	                      <option value="N" >N</option> 	   
	                   </select><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Interest Rate<div class="input-group">
	                   <input id="EMI_INT" type="text" class="form-control" placeholder="Enter Interest Rate" name="EMI_INT" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-3-12 ">Interest Rate BK<div class="input-group">
	                   <input id="EMI_INT_BK" type="text" class="form-control" placeholder="Enter Interest Rate" name="EMI_INT_BK" /><span class="input-group-addon"></span>
	                </div></div>	                 
	               <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getBilldeskEmi.htm','update')" value="Update">&nbsp
	                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getBilldeskEmi.htm','insert')" value="Insert"> 
	               </div>
	               <div class="col-3-12"><br><label style="margin-top:5px;color:green" id="actionInfo"></label>
	               </div>	               
	              </div>
	            </div>
	             
	        </div><!-- pageheader3 -->       	        
	        <input type="hidden" name="SR_NO" id="recordID">
	       </form> 
	       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
	        <div class="contentpanel">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	                
	            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
	
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->