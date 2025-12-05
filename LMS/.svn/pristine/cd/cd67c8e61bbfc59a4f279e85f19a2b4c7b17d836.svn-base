<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/phc/phcregister.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
    	  
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headersParent = ["Record ID","Next FollowUp Date","Next FollowUp Type","Employee ID","PHC ID","Creation Date","PHC Team Location","First Name","Last Name","Email","Contact No","Occupation ","Comment","Activity Id","PHC Status","Created By", "Updated By"];
       var dataParent    = ["record_id","next_followup_date","next_followup_type","employeeId","phcid","creationDate","group_location","first_name","last_name","email","mobile","occupation","closerremark","activityid","status","createdby", "updatedBy"];
       var headersChild = ["Record ID","Next FollowUp Date","Employee ID","PHC ID","Creation Date","PHC Team Location","First Name","Last Name","Email","Contact No","Occupation ","Comment","Activity Id","PHC Status"];
       var dataChild    = ["record_id","next_followup_date","employeeId","phcid","creationDate","group_location","first_name","last_name","email","mobile","occupation","closerremark","activityid","status"];
      $(document).ready(function() {
    	   
    	   
           var PageURL = window.location.search.substring(1);
           var phcstatusvalue = PageURL.substr(PageURL.indexOf("=") + 1);
           document.getElementById('phcstatus').value = phcstatusvalue;
           
    	   
    	   
       var validator = $("#addphcform").validate({
   		
   	    rules: {		  		 
   	    	mobile: 
   		  		   {
		   	    	required : true,
		   	    	number: true,
				    maxlength : 10,
				    minlength : 9
   		  		   },		  		
   		  	  pin: 
   		  		  {
				   digits :true,
				   maxlength : 6,
				   minlength : 6
   		  		   },		  	
   	           email: 
   	                {
   	                 required: true,
   	                 email: true
   	                },
   	           state:{
   	                 required: true,
    			     minlength:2,
    			     maxlength:25,
    			     stringWithspace : true,
    			     isEndWithSpace : true,
    			     ckeckSpace : true,
    			     accept: "[a-zA-Z]+"
   	                },
   	             country:{
	                	required: true,
 			       	 	minlength:2,
 			        	maxlength:25,
 			       		stringWithspace : true,
 			       		isEndWithSpace : true,
 			        	ckeckSpace : true
	                },
   	               group_location: 
   	                {
   	          	     required: true                
   	                },	               
   	               first_name: 
   		  		   {
   					 required :true,
   					 accept: "[a-zA-Z]+"
   		  		   },		  		   
   		  		   last_name: 
   		  		   {
   		  			required :true,
   		  		    accept: "[a-zA-Z]+"
   		  		   },
   		  		   activityid:"required",
   		  		   activityType:"required",
   		  		   followupDate:"required",
   		  		   occupation:   {
   		  				stringWithspace : true,
   		  				notAllowSpecialSym :true,
   		  				noDigit :true,
   		  				isEndWithSpace : true,
   		  				ckeckSpace :true
   		  		   },
   		  		followupTime:{
   		  			isCorrectTime :true
   		  		},
   		  	city:{
   		  		required: true,
   		  	},
   		    attendedDate:"required",
   		 attendedTime:{
	  			isCorrectTime :true
	  		},
   	           },
   	        messages: {
   	    		email: {
   	    			required: "Please Enter Email Id",
   	    			email:"Please Enter a valid Email Id",
   	    		},
   	            city: "Please Select City Name",	           
   	           	group_location: "Please Enter Group Location",
   		        activityid: "Please Select Activity ID",
   		        activityType: "Please Select Activity Type"	,
   		        first_name:{
   		        	required:  "Please Enter First Name",
   		        	accept: "Enter Only Charcters"
   		        },
   		     	last_name: {
   		     	      required:  "Please Enter First Name",
		        	  accept: "Enter Only Charcters"
   		     	},
   		  	    mobile:{
   		  	         required: "Please Enter Mobile No.",
   		  	         number: "Enter Only Digits",
   		  	         minlength: "Enter atleast 9 digits",
   		  	         maxlength: "Please enter no more than 10 digits"
   		  	    },
   		  	    state:{
   		  	         required:"Please Enter State Name",
   		    	     accept: "Enter Only Charcters"
   		  	    },
   		  		country: "Please Enter Country Name"
   	     }
   	        
   	});
       $.validator.addMethod("isNameSame", function(value, element) {
			if($('#last_name').val().toLowerCase() == $('#first_name').val().toLowerCase()){
				return false;
			}
			return true;
		}, "First name and last name should not be same");
    }); 
       </script>

<h4 class="pageHeader" id="toptitle">Pre Registration Process</h4>
<div class="mainpanel">
	<form id="validateform" method="GET"
		action="./exportPreRegistrationProcess.xls">
		<div class="pageheader" id="pageheader1">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Start Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickerStartDate" name="startdate" readonly="readonly" />
							<span class="input-group-addon datepicker1">
							<a href="#" onclick="$('#datepickerStartDate').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-3-12 ">
						End Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepickerEndDate" name="enddate" readonly="readonly" /> 
							<span class="input-group-addon">
								<a href="#" onclick="$('#datepickerEndDate').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a> 
							</span>
						</div>
					</div>
					<div class="col-2-11"><br> 
						<input type="button" class="btn btn-primary" id="GetData1" onclick="loadActivityData('getPhcRegisterList.htm');" value="Get Data">&nbsp;&nbsp;&nbsp;
						<sec:authorize url="/PHC/exportdata">
						 <input type="submit" class="btn btn-primary" id="exportdata" value="Export Data">
						</sec:authorize>
						<sec:authorize url="/phc/registerPHC.nl"> &nbsp;
						<input type="button" class="btn btn-primary" id="registerForm" value="Pre Registeration Process">
						</sec:authorize>
				  </div>
				  <input  type="hidden" placeholder="childStatus" name="childStatus" id="childStatus" >
				</div>
			</div>
		</div>
		<!-- pageheader3 -->

		<input type="hidden" id="phcstatus" name='phcstatus' value="" />
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="<%=context %>/images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
                <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
	 <br />
    </div>
</div>
<!-- mainpanel -->
<%@ include file="./registerform.jsp"%>
