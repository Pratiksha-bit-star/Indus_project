<%@ include file="../HeaderWithLeftPanel.jsp" %> 
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>User Registration</title>
<link rel="stylesheet" href="<%=context %>/css/form.css" type="text/css" media="all" />
<script src="<%= context%>/js/master.js"></script>

	   <%--  <script type="text/javascript" src="<%=context %>/js/jquery-1.11.1.min.js"></script>
		<script type="text/javascript" src="<%=context %>/js/DateTimePicker.js"></script>
		<script type="text/javascript" src="<%=context %>/js/jquery-validate.js"></script> --%>

<script type="text/javascript">	
				
			$(document).ready(function()
			{
												
				 $("#register-form").validate({
					 
		                rules: {
		                	firstname: "required",
		                	middlename: "required",
		                    lastname: "required",
		                    clname: "required",
		                    areaname : "required",
		                    clrname : "required",
		                    dislistemp : "required",
		                    citylist :"required",
		                    fdatename :"required",
		                    callerlist : "required",
		                    listsustatus :"required",
		                    listSourth :"required",
		                    remark :"required",
		                    custdis : "required",	
		                    username:{
		                    	 required: true	    	 
		                    },
		                    phno:{
		                    	 required: true,	
		                    	 digits:true		                    	 
		                    },
		                    email: {
		                        required: true,
		                        email: true
		                    },
		                         
		                    password: {
		                        required: true,
		                        minlength: 5
		                    },
		                    agree: "required"
		                },
		                messages: {
		                	firstname: "Please enter your firstname",
		                	middlename: "Please enter your firstname",
		                    lastname: "Please enter your lastname",
		                    clname: "Please enter clientname",
		                    areaname: "Please enter areaname",
		                    clrname : "Please enter  Closure Remark",
		                    dislistemp: "Please enter  Distributed name",
		                    citylist:"Please enter City name",
		                    fdatename :"Please enter Followup Date",
		                    callerlist : "Please enter Caller Name",
		                    listsustatus :"Please enter Status List",
		                    listSourth : "Please enter Sources List",
		                    remark : "Please enter Remark",
		                    custdis : "Please enter Customer Disposition",
		                    password: {
		                        required: "Please provide a password",
		                        minlength: "Your password must be at least 5 characters long"
		                    },
		                    email: "Please enter a valid email address",		                   
		                    phno: {
	                             required: "Please provide a digit",
	                             min: "Please enter a value less than or equal to {10}."
	                          },                          
	                          username : {
	                        	  required: "Please enter username"
	                        	 
	                          },
		                    agree: "Please accept our policy"
		                },
		                submitHandler: function(form) {	
		                	
	                    		 var username=$("#username").val();
	                    		 $.ajax({		                                
	                                 url:"getCheck.htm",		                                
	                           	     type: 'POST',		      
	                            	 dataType: 'json',
	                                 data:"username="+username,
	                                 success:function(data){                    
	                                	 
	                                     if(data.returnString == null){	                                   	
	                                    	 
	                                       $.ajax({		                                
	      	                                 url:"save.htm",		                                
	      	                           	     type: 'POST',		                           	     
	      	                                 data:$("#register-form").serialize(),
	      	                                     success:function(){
	      	                                    	alert("User Registration successfull");
	      	                                    	$('#register-form').trigger("reset");                                    	
	      	                                    	    
	      	                                 }
	      	                              });     	                                       
	                                       
	                                     }
	                                     else{
	                                    	 	                                    	 
	                                     alert(data.returnString);                                   	 
	                                    	
	                                     }
	                                 }
	                              });    	
		                }             
		                		                    
		                
		            });				
								
				// $("#dtBox").DateTimePicker();
			});										
		</script>		


</head>
<body>
<h4 class="pageHeader">User Registration</h4>
	<form:form action="save.htm" method="post" class="basic-grey" id="register-form">
		<div style="width:77%; align:center;float: right; 
		  float: right;    margin-right: 109px;    padding: 0 382px 16px 200px;    width: 84%;">
			<h1>
				<span>Please fill all the texts in the fields.</span>
			</h1>
			<p>
				<label id="errempno" style="display:none; color:red; margin-left:210px;">Please Enter Employee ID</label>
				<label id="errfname" style="display:none; color:red; margin-left:210px;">Please Enter First Name</label>
				<label id="errmname" style="display:none; color:red; margin-left:210px;">Please Enter Middle Name</label>
				<label id="errlname" style="display:none; color:red; margin-left:210px;">Please Enter Last Name</label>
				<label id="errdesig" style="display:none; color:red; margin-left:210px;">Please Select Designation</label>
				<label id="errdept" style="display:none; color:red; margin-left:210px;">Please Select Department</label>
				<label id="errmob" style="display:none; color:red; margin-left:210px;">Please Enter Mobile No.</label>
				<label id="errphone" style="display:none; color:red; margin-left:210px;">Please Enter Phone No.</label>
				<label id="erremail" style="display:none; color:red; margin-left:210px;">Please Enter E-mail ID</label>
				<label id="errvemail" style="display:none; color:red; margin-left:210px;">Please Enter Valid E-mail ID</label>
				<label id="errdob" style="display:none; color:red; margin-left:210px;">Please Enter Date of Birth</label>
				<label id="errdoj" style="display:none; color:red; margin-left:210px;">Please Enter Date of Joining</label>
				<label id="erruname" style="display:none; color:red; margin-left:210px;">Please Enter Username</label>
				<label id="errpwd" style="display:none; color:red; margin-left:210px;">Please Enter Password</label>
				<label id="errcnfpwd" style="display:none; color:red; margin-left:210px;">Please Re-confirm Password</label>
				<label id="errvcnfpwd" style="display:none; color:red; margin-left:210px;">Password's don't match</label> 
				<label><span>First Name* :</span><input type="text" placeholder="First Name" name="firstname" id="firstname" /></label> 
				<!-- <label><span>Middle Name* :</span><input type="text" placeholder="Middle Name" name="middlename" id="middlename" /></label> 
				<label><span>Last Name* :</span><input type="text" placeholder="Last Name" name="lastname" id="lastname" /></label> --> 
				<label><span>Designation* :</span><select name='designation' id='designation'>
    				<option value="" selected>Please select designation</option>
    					<c:forEach items="${getDesign}" var="getDesign">
       						<option value="${getDesign.desg}">${getDesign.desg}</option>
      					</c:forEach>
				</select></label> 
				<label><span>Department* :</span><select name='department' id='department'>
    				<option value="" selected>Please select department</option>
    					<c:forEach items="${getDept}" var="getDept">
       						<option value="${getDept.dept}">${getDept.dept}</option>
      					</c:forEach>
				</select></label>  
				<label><span>Phone No* :</span><input type="text" placeholder="Phone" name="phno" id="phno" /></label> 
				<label><span>Email-Id* :</span><input type="text" placeholder="Email-Id" name="email" id="email"/></label> 
				<label><span>Date Of Birth* :</span><input type="text" placeholder="Date of Birth" name="dob" id="dob"/></label> 
				<label><span>Date of Joining* :</span><input type="text" placeholder="Date of Joining" name="doj" id="doj"/></label> 
				<label><span>Username* :</span><input type="text" placeholder="Username" name="username" id="username"/></label> 
				<label><span>Password* :</span><input type="password" placeholder="Password" name="password" id="password"/></label>
				<label><span>Role* :</span>
				<select name='role' id='role'>
				<option value="ROLE_USER">ROLE_USER</option>
				<option value="ROLE_SUPERVISOR">ROLE_SUPERVISOR</option>
				<option value="ROLE_ADMIN">ROLE_ADMIN</option>
				<option value="ROLE_REPORT">ROLE_REPORT</option>
				</select>				
				</label> 
				<!-- <label><span>Confirm Password* :</span><input type="password" placeholder="Confirm Password" name="cnfpassword" id="cnfpassword"/></label> --> 
				<label><span>&nbsp;</span><input type="submit" style="width: 20%; height: 35px;" value="Save" class="button" />
				<input type="button" style="width: 20%; height: 35px;" value="Cancel" class="button" /></label>
			</p>
		</div>
	</form:form>
	<%@ include file="../New_Form.jsp" %>
</body>
</html>