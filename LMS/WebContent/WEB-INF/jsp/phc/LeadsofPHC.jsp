<%@ include file="../HeaderWithLeftPanel.jsp" %>
  <script src="<%= context%>/js/phc/leadsofphc.js"></script>   
   <script>

      //---------------- This variable defines the table header for the page ------------------------------------------------------------
        var headersParent = ["Record ID","Next FollowUp Date","Next FollowUp Type","Employee Id","Lead Name","Contact No","Alternate Ph no.","Email","Pincode","PHC Team Location","Activity ID","City","Country","Status","Sale Type","Package Amount","Organiser PHC","Package Taken","Receipt No.","Receipt Date","Member Id","MR corp Id","Join Date","No Of FollowUps","Comment","Creation Date","Created By","Updated By", "Modified Date"];
      var dataParent    = ["record_id","next_followup_date","next_followup_type","employeeId","lead_name","mobile","alternateNo","email","pincode","groupLocation","activityId","cityName","country","currentleadstatus","saletype","packageamount","organiserphc","packagetaken","receiptNo","receiptDate","member_id","mr_corp_Id","cd_join_Date","nooffolowups","comments","creationDate","createdBy","updatedBy","modifieddate"];
	  var headersChild = ["Record ID","Employee Id","Lead Name","Contact No","Alternate Ph no.","Email","Pincode","PHC Team Location","Activity ID","City","Country","Status","Sale Type","Package Amount","Organiser PHC","Package Taken","Receipt No.","Receipt Date","Member Id","No Of FollowUps","Comment","Creation Date","Modified Date"];
      var dataChild    = ["record_id","employeeId","lead_name","mobile","alternateNo","email","pincode","groupLocation","activityId","cityName","country","currentleadstatus","saletype","packageamount","organiserphc","packagetaken","receiptNo","receiptDate","member_id","nooffolowups","comments","creationDate","modifieddate"];

      jQuery(document).ready(function(){
    	  $("#phc_lead_start_date").datepicker({
    	      dateFormat: 'dd-mm-yy',
    	      maxDate: 0,
    	      onSelect: function(datetext)
    	      {
    	          $('#phc_lead_start_date').val(datetext);
    	      }
    	   }).datepicker('setDate', new Date());
    	
    	  $("#new_form").hide();
    	 	 $( "#LMS" ).removeClass( "active" );
    		 $( "#masters" ).removeClass( "active" );
    		 $( "#Quick_Leads" ).removeClass( "active" );
    		 $( "#phc" ).addClass( "active" );
    		 $( "#Transation_Report" ).removeClass( "active" );
    		 
    		 var validator = $("#newphcleadform").validate({
    				
    			    rules: {		  		 
    			    	mobile: {
    			    		required : true,
    				        digits :true,
    				        maxlength : 10,
    				        minlength : 9,
    				       // isSame :true
	  				  	},
	  				  alternateNo: {
   				  			digits :true,
   					        maxlength : 15,
   					        minlength : 9,
   					        isSame : true
  				  		},
  				  		pincode: {
					        digits :true,
					        maxlength : 6,
					        minlength : 6
			  		   	},
    				  	lead_name: {
				  			required: true,
	    			        minlength:2,
	    			        maxlength:25,
	    			        stringWithspace : true,
	    			        isEndWithSpace : true,
	    			        ckeckSpace : true
		                    
		                },
   			            email:{

			                 email: true
		                },
		                groupLocation:{
		          	     	required: true,	                 
		                },
		                country: {
		          	     	required: true,
		                 
		                },
		               activityType: {
			  			   required:true,
			  			  
			  		   },
   				  		saletype: 
			  		   {
			  			   required:true,
			  			  
			  		   },
			  		 packagename :
			  		   {
			  			 
			  			   required : true, 
			  		   },
			  		 followupDate :"required",
			  		 activity:"required",
			  		 organiserphc:"required",
			  		 followupTime:{
			  			isCorrectTime : true
			  		 },
			  		 cityName:"required",
			  		   
		             },
    			     messages: {    
    			    	lead_name:{
    			    		maxlength: "Maxlength atmost 25 charcters",
    			    			required:"Please Enter Lead Name"
    			    	},
    			    	mobile:{
    			    		required:"Please Enter Mobile No.",
    			    		digits: "Enter only digits",
    			    		maxlength: "Please enter no more than 10 digits",
    			    	    minlength: "Please enter valid cell no."
    			    	}, 
    			        email: "Please enter a valid email address",	           
    			        country: "Please Enter Country",
   			            age:{
   			             	  required:'Please enter Age.',
   			               	  number:'Please enter valid Age.',
   			               	  minlength:'Please enter valid Age.'
   			                },  
   			            gender : "Please Select Gender",	    
   			            packagename : "Please Select the Package",
   			            activityType:"Please Select Activity Type",
   			            activity : "Please Select a Activity",
   			            groupLocation: "Please Select a Group Location",
   			            saletype:"Please Select a Sale Type",
   			            organiserphc:"Please Select a Organiser PHC",
   			         cityName:"Please Select City Name"
    			    }    
    			});
    		 loadPHcLeadsData('getphcleads.htm');
    		 jQuery.validator.addMethod("isSame",
 					function(value, element) {
 						if(value == $('#mobile').val()){
 							return false;
 						} 
 						return true;
 					}, "Contact No. and Alternate No. should not be same");
    	});
      
      
    </script>
<h4 class="pageHeader">Leads Of PHC - ${param.status == null ? "pending" : param.status}</h4>
<div class="mainpanel">
	<form id="validateform" method="POST" action="./exportPHCLeads.xls">
		<input type="hidden" name="status" value="${param.status}" />
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="phc_lead_start_date" name="startdate" readonly="readonly" />
							<span class="input-group-addon datepicker1">
							<a href="#"onclick="$('#phc_lead_start_date').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="phc_lead_end_date" name="enddate" readonly="readonly" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#phc_lead_end_date').datepicker('show'); return false"><i lass="glyphicon glyphicon-calendar"></i></a>
						   </span>
						</div>
					</div>
					 <input  type="hidden" placeholder="childStatus" name="childStatus" id="childStatus" >
					<div class="col-2-11">
						<br> 
						<input type="button" class="btn btn-primary" id="GetData1" onclick="loadPHcLeadsData('getphcleads.htm')" value="Get Data">&nbsp;&nbsp;&nbsp;&nbsp;
						<sec:authorize url="/PHC/exportdata">
							<input type="submit" class="btn btn-primary" id="exportdata" value="Export Data">
						</sec:authorize>
						<c:choose>
							<c:when test="${param.status != 'PROCESSING'}">
								<sec:authorize url="/phc/createLeadByPHC.nl"> &nbsp;					
                  	            <input type="button" class="btn btn-primary" id="createaglead" value="Create Lead">
								</sec:authorize>
							</c:when>
						</c:choose>
					</div>
				</div>
			</div>

		</div>
		<!-- pageheader3 -->


	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context %>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->

			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>

		</div>
		<!-- panel -->
		<br />
		<!-- panel -->
		<!-- panel -->

	</div>
	<!-- contentpanel -->
</div>
<!-- mainpanel -->
<%@ include file="NewPHCLead.jsp"%>
