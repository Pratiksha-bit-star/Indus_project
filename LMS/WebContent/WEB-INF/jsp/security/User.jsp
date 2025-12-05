<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%=context%>/js/master.js"></script>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "Record ID", "First Name", "Designation", "Department", "Phone", "Email-Id", "DOB", "DOJ", "Username", "Enabled", "Parent id","Emp ID"];
	var data = [ "record_id", "emp_firstname", "designation", "department", "phno", "emailid", "dob", "doj", "username", "enabled", "parentid","empid"];

	$(document).ready(function() {
  	  $( "#masters" ).removeClass( "active" );
	  $( "#security" ).addClass( "active" );
	  
		$('#username').keyup(function(){
	        this.value = this.value.toLowerCase();
		});
		 $("#designation").html($('#designation option').sort(function(x, y) {        
		     return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
		}));
		
		jQuery.validator.addMethod(
		    "dateUS",
		    function(value, element) {
		        var check = false;
		        var re = /^\d{1,2}\-\d{1,2}\-\d{4}$/;
		        if( re.test(value)){
		            var adata = value.split('-');
		            var dd = parseInt(adata[0],10);
		            var mm = parseInt(adata[1],10);
		            var yyyy = parseInt(adata[2],10);
		            var xdata = new Date(yyyy,mm-1,dd);
		            if ( ( xdata.getFullYear() === yyyy ) && ( xdata.getMonth () === mm - 1 ) && ( xdata.getDate() === dd ) ) {
		                check = true;
		            }
		            else {
		                check = false;
		            }
		        } else {
		            check = false;
		        }
		        return this.optional(element) || check;
		    },
		    "Please enter a date in the format dd-mm-yyyy"
		);
		
		$("#masterForm").validate({
		 errorClass: "error",
			rules : {
				firstname: "required",
				/* designation: "required",
				department: "required", */
				phno: {
			        digits: true,
			        required: true,
				},
				email: {
				    required: true,
			        email: true
				},
				dob: {
			        dateUS: true
				},
				doj: {
			        dateUS: true
				},
				role: "required",
				username: {
					required: true,
					alphanumeric: true
				},
				password: {
			        required: true,
			        minlength: 3
				},
				enabled: "required"
			},
			messages: {
				 firstname :"Please Enter First Name",
				 phno : "Please Enter Phone No.",
				 email : "Please Enter Email Id",
				 username : "Please Enter User Name",
				 password : "Please Enter Password"
	        }
		});
		loadDataIntoMasterTable('getUser.htm', 'User');
		$('#username').keyup(function(){
           this.value = this.value.toLowerCase();
		});

		jQuery.validator.addMethod("alphanumeric", function(value, element) {
			var flag = false;
				var str =  /^\w+$/;
		    	if(str.test( value)){
		    		flag = true;
		    	}
		    	return flag;
		}, "Only Letters and Numbers allowed");
	});
</script>
<style>
.error {
	color: red;
}
</style>
<h4 class="pageHeader">User</h4>
<div class="mainpanel">
	<form id="masterForm">
		<div class="pageheader" id="pageheader2" style="height: 250px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						First Name
						<div class="input-group">
							<input id="firstname" type="text" class="form-control" placeholder="First Name" name="firstname" />
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Designation
						<div class="input-group">
							<select class="form-control" name='designation' id='designation'>
								<option value="" selected>----Select----</option>
								<c:forEach items="${getDesign}" var="getDesign">
									<option value="${getDesign.desg}">${getDesign.desg}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12">
						Department
						<div class="input-group">
							<select class="form-control" name='department' id='department'>
								<c:forEach items="${getDept}" var="getDept">
									<option value="${getDept.dept}">${getDept.dept}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Phone No.
						<div class="input-group">
							<input id="phno" type="text" class="form-control" placeholder="Phone No." name="phno" />
							<span class="input-group-addon"></span>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						Email-Id
						<div class="input-group">
							<input id="email" type="text" class="form-control" placeholder="Email-Id" name="email" />
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Date of Birth
						<div class="input-group">
							<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker" name="dob" /> 
							<span class="input-group-addon datepicker1">
								<a href="#" onclick="$('#datepicker').datepicker('show'); return false">
									<i class="glyphicon glyphicon-calendar"></i>
								</a>
							</span>
						</div>
					</div>
					<div class="col-3-12">
						Date of Joining
						<div class="input-group">
                        	<input type="text" class="form-control" placeholder="dd-mm-yyyy" id="datepicker0" name="doj"/>
	                       	<span class="input-group-addon">
	                       		<a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
	                       			<i class="glyphicon glyphicon-calendar"></i>
	                       		</a>
	                       	</span>
                   		</div>
					</div>
					<div class="col-3-12">
						Parent id
						<div class="input-group">
                        	<select class="form-control" name='parentid' id='parentid'>
                        	    <option value="" selected>----Select----</option>
								<c:forEach items="${users}" var="user">
								<option value="${user}">${user}</option>
								</c:forEach>
							</select>
							<span class="input-group-addon"></span>
                   		</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						Username
						<div class="input-group">
							<input id="username" type="text" class="form-control" placeholder="Username" name="username" />
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Password
						<div class="input-group">
							<input id="password" type="password" class="form-control" placeholder="Password" name="password" />
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12">
						Enabled
						<div class="input-group">
							<select class="form-control" name="enabled" id="enabled">   
		                      	<option value="0" selected>False</option> 	      
		                      	<option value="1">True</option>
		                 	</select>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Employee ID
						<div class="input-group">
							<input id="empid" type="text" class="form-control" placeholder="Employee ID." name="empid" />
							<span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12">
						<br> <input type="button" class="btn btn-primary" id="updateRecord" onclick="sendAction('getUser.htm','update')" value="Update">&nbsp;
						<input type="button" class="btn btn-primary" id="insertRecord" onclick="sendAction('getUser.htm','insert')" value="Insert">
					</div>
				</div>
				<div class="media-body">
					<div class="col-3-12">
						<br>
						<label style="margin-top: 5px;" id="actionInfo"></label>
					</div>
				</div>
			</div>
		</div>
		<!-- pageheader3 -->
		<input type="hidden" name="recordID" id="recordID" />
		<input type="hidden" name="usernametemp" id="usernametemp" />
	</form>
	<img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<!-- panel-heading -->
			<table id="exRowTable" class="table table-striped table-bordered responsive"></table>
		</div>
		<!-- panel -->
		<br />
		<!-- panel -->
		<!-- panel -->
	</div>
	<!-- contentpanel -->
</div>
<!-- mainpanel -->
<%@ include file="../New_Form.jsp"%>