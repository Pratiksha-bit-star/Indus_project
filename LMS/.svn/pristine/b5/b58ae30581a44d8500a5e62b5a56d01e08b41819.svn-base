<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Event Code","Promo Code","Type","Used Before","Status","Usage Count","Special Promo","From Date","To Date"];
      var data    = ["recordid","eventcode","promocode","type","usedbefore","status","usagecount","specialpromo","fromdate","todate"];
      
      $(document).ready(function()
      {
    	  jQuery('#datepicker01').datepicker({dateFormat: 'dd-mm-yy'});
    	  jQuery('#datepicker02').datepicker({dateFormat: 'dd-mm-yy'});
    	  
    	  $("#masterForm").validate({
    		  errorClass: "error",
    		rules: {
    	        	event_code : "required",
    	        	promo_code : "required",
    	        	type : "required",
    	        	used_before : "required",
    	        	discount : "required",
    	        	status : "required",
    	        	usage_count : {
    			        required: true,
    			        digits: true
    				},
    				special_promo:{
 			          	 required : true
 			        }
   	        },
   	       messages: {
			 event_code :"Please Select Event Code",
			 promo_code : "Please Enter Promo Code",
			 usage_count : {
				 required: "Please Enter Usage Count",
				 digits: "Please Enter Only Digits"
			    },
			    special_promo : {
					 required: "Please Enter Special Promo"
			    },		        
  	        },
  	      highlight: function(element, errorClass) {}
  	        
  	      });
   	  loadDataIntoMasterTable('getPromocodeDetails.htm','PromocodeDetails');
      });
    </script> 
      <style>
    	.error {
		    color:red;  /* red */
		}
    </style>
    <h4 class="pageHeader">Promocode Details</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 152px;">
            <div class="media">
              <div class="media-body">
	              <div class="col-2-12 ">Event Code<div class="input-group">
							<select class="form-control" name='event_code' id='event_code'>
								<option value="" selected>----Select----</option>
								<c:forEach items="${getPromoEvents}" var="getPromoEvents">
									<option value="${getPromoEvents.eventcode}">${getPromoEvents.eventcode}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div></div>       
	                <div class="col-2-12 ">Promo Code<div class="input-group">
	                   <input id="promo_code" type="text" class="form-control" placeholder="Enter Promo Code" name="promo_code" maxlength="20" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-2-12 ">Type<div class="input-group">
	                	<select class="form-control" name='type' id='type'>
							<option value="R">R</option>
							<option value="NR">NR</option>								
						</select>
						<span class="input-group-addon"></span>
	                </div></div> 
	                <div class="col-2-12 ">Used Before<div class="input-group">
	                	<select class="form-control" name='used_before' id='used_before'>
							<option value="unused">unused</option>	
							<option value="used">used</option>							
						</select>
						<span class="input-group-addon"></span>
	                </div></div> 
	                                  
               <div class="col-2-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPromocodeDetails.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPromocodeDetails.htm','insert')" value="Insert"> 
               </div><br>
               <!-- <div ><br><label style="margin-top:5px;" id="actionInfo"></label>
               </div> -->
              </div>
              <div class="media-body">  
	              <div class="col-2-12 ">Status<div class="input-group">
	                   <select class="form-control" name='status' id='status'>
							<option value="A">A</option>
							<option value="N">N</option>								
						</select>
						<span class="input-group-addon"></span>
	                </div></div>       
	                <div class="col-2-12 ">Usage Count<div class="input-group">
	                   <input id="usage_count" type="text" class="form-control" placeholder="Enter Usage count" name="usage_count" maxlength="8" /><span class="input-group-addon"></span>
	                </div></div>
	                <div class="col-2-12 ">Special Promo<div class="input-group">
	                   <input id="special_promo" type="text" class="form-control" placeholder="Enter Special Promo" name="special_promo" maxlength="10"/><span class="input-group-addon"></span>
	                </div></div> 
	                <div class="col-2-12 ">From Date<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker01" name="from_date" /> 
							<span class="input-group-addon datepicker1">
								<a href="#" onclick="$('#datepicker01').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div></div> 
	                <div class="col-2-12 ">To Date<div class="input-group">
                        	<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker02" name="to_date"/>
	                       	<span class="input-group-addon">
	                       		<a href="#" onclick="$('#datepicker02').datepicker('show'); return false">
	                       			<i class="glyphicon glyphicon-calendar"></i>
	                       		</a>
	                       	</span>
                   		</div></div>     
                   
               <!-- <div class="col-2-12"><br> <input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getPromocodeEvents.htm','update')" value="Update">&nbsp
                                          <input type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getPromocodeEvents.htm','insert')" value="Insert"> 
               </div> --><br>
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
