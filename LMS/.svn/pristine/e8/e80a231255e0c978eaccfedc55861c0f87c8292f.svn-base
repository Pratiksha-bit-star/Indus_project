<%@ include file="HeaderWithLeftPanel.jsp"%>
<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>
<script>
	var file_name = null;
	var url = null;
	var recordIdExitst = null;

	function loadDataforpaymentlink(link) {
		
		
		$('#paymentlinkcopy1').hide();
		var datatableColumns = []; 	
		
		var record_id = document.getElementById("record_id").value.replace(
				/\s/g, "");
		if (record_id.length == 0) {
			alert("Please Enter Record Id");
		} else {
			//checkRecordIdExist(record_id);
			//if (recordIdExitst.length > 0) {
				$('#loadingImage').show();
				$
						.ajax({
							type : 'GET',
							url : 'getDataForContactNo',
							data : {
								record_id : record_id
							},
							async : false,
							cache : false,
							success : function(data) {
								
								
								var RESULT = jQuery.parseJSON(data);
								
								var details = RESULT[0];
								if (RESULT.length == 0) {
									
									//$('#paymentlinkcopy1').hide();
									$('#Payment_Link').hide();
									document.getElementById("record_id").value = "";
										alert("Lead data is not available for this Record Id");
								} else {
										
									$('#Payment_Link').show();
									document.getElementById("contactNo").value = details.contact_No;
									document.getElementById("fullname").value = details.client_name;
									//document.getElementById("middlename").value = details.middleName;
									//document.getElementById("lastname").value = details.lastName;
									document.getElementById("email").value = details.email;
									document.getElementById("age").value = details.age;
									document.getElementById("city").value = details.city;
									document.getElementById("bookingamt").value = "";
									document.getElementById("packagename").value = "";
									document.getElementById("currency").value = "";
										//}
									
								}
							},
							error : function(response) {
								alert("Please Enter Valid Record Id");
							}
						});
			/* } else {
				alert("Please Enter valid record id");
			} */
		}
	}	         
	function paymentLinkGenerate() {
		var contactNo = document.getElementById("contactNo").value;
		var fullname = document.getElementById("fullname").value;
		/* var middleName = document.getElementById("middlename").value;
		var lastName = document.getElementById("lastname").value; */
		var email = document.getElementById("email").value;
		var gender = document.getElementById("gender").value;
		var age = document.getElementById("age").value;
		var city = document.getElementById("city").value;
		var packageName = document.getElementById("packagename").value;
		var bookingAmt = document.getElementById("bookingamt").value;
		var recordId = document.getElementById("record_id").value;
		var currency = document.getElementById("currency").value;

		if(contactNo.length > 0 && fullname.length>0 && email.length>0 && gender.length>0 && age.length>0 && city.length>0 && packageName.length>0 && bookingAmt>=1 && currency.length>0 && packageName != "" && bookingAmt != "" && currency != "")
			{
			var str = encodeURI("fullname=" + fullname + "&contactNo=" + contactNo
					+ "&email=" + email + "&gender=" + gender + "&age=" + age
					+ "&city=" + city + "&packageName=" + packageName
					+ "&bookingAmt=" + bookingAmt + "&recordId=" + recordId
					+ "&currency=" + currency);
			


			 $.ajax({
				type : "POST",
				url : "SaveDetailsForPG",
				data : str,
				dataType : "json",
				success : function(response) {
					Reportencrypt(recordId);
					url = "https://iconnect.indushealthplus.com/IHP/IPGLink?url="
							+ file_name;
					$('#paymentlinkcopy1').show();
					document.getElementById("paymentlink").value = url;
					//alert(url)
				},
				error : function(response) {
					alert("Something went wrong");
				}
			}); 
			}
		else 
			{
			
			}
		
		
		
	
	}

	function checkRecordIdExist(recordId) {
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			url : 'checkRecordIdExist',
			data : {
				recordId : recordId
			},
			async : false,
			cache : false,
			success : function(data) {
				recordIdExitst = data;
			},
			error : function(response) {
				alert("Please Enter Valid Record Id");
			}
		});
	}

	function Reportencrypt(recordId) {
		$('#loadingImage').show();
		$.ajax({
			type : "GET",
			url : 'Genetics/Reportencrypt',
			data : {
				value : recordId
			},
			async : false,
			cache : false,
			success : function(data) {
				file_name = data;
			},
			error : function(response) {
				alert("Check report path");
			}
		});
	}

	function sendPGLinkSMS(contactNo, firstName, recordId, bookingAmt) {
		$.ajax({
			type : "GET",
			url : 'SendSMSPaymentLink',
			data : {
				contactNo : contactNo,
				firstName : firstName,
				recordId : recordId,
				bookingAmt : bookingAmt
			},
			async : false,
			cache : false,
			success : function(data){
				if(data=="SUCCESS"){
					//updateStatusForEmailSms(contactNo, data);
					alert("Sent sms successfully");
				}else{
					alert("Unable to sent sms")
				}
				
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});
	}

	function updateStatusForEmailSms(contactNo, data) {
		
		$.ajax({
			type : 'GET',
			url : 'UpdateIpgLinkSmsEmailSendStatus',
			data : {
				contactNo : contactNo,
				data : data
			},
			async : false,
			cache : false,
			success : function(data) {
				// alert("Process done");
			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});
	}

	function sendPGLinkEmail(email, firstName, recordId,bookingAmt) {
		
		$.ajax({
			type : 'GET',
			url : 'SendEmailPaymentLink',
			data : {
				email : email,
				firstName : firstName,
				recordId : recordId,
				bookingAmt : bookingAmt
			},
			async : false,
			cache : false,
			success : function(data) {
				if (data =="SUCCESS") {
					//data = "Sent";
					alert("Sent email successfully");
					//updateStatusForEmailSms(email, data, "email");
				} else {
					//data = "Fail";
					alert("Unable to send email");
				}
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});
	}

	function updateStatusForEmailSms(email, data) {
		$.ajax({
			type : 'GET',
			url : 'UpdateIpgLinkSmsEmailSendStatus',
			data : {
				contactNo : contactNo,
				data : data
			},
			async : false,
			cache : false,
			success : function(data) {
				// alert("Process done");
			},
			error : function(response) {
				alert("some thing went wrong" + response);

			}
		});
	}

	function sendPGLinkWhatasApp(contactNo, firstName, recordId,bookingAmt) {
		$.ajax({
			type : "GET",
			url : 'SendWhatsAppPaymentLink',
			data : {
				contactNo : contactNo,
				firstName : firstName,
				recordId : recordId,
				bookingAmt : bookingAmt
			},
			async : false,
			cache : false,
			success : function(data) {
				if(data=="SUCCESS"){
				 alert("Sent whatsapp successfully");
				}else{
				 alert("Unable to send WhatsApp Message");
				}	
			},
			error : function(response) {
				alert("Please check your nework connection");
			}
		});
	}


	function copyLink() {
		let copyInput = document.querySelector('#paymentlink')
		copyInput.select()
		document.execCommand("copy")
	}
	function sendSMS() {
		var contactNo = document.getElementById("contactNo").value;
		var firstName = document.getElementById("fullname").value;
		var recordId = document.getElementById("record_id").value;
		var bookingAmt = document.getElementById("bookingamt").value;
		sendPGLinkSMS(contactNo, firstName, recordId, bookingAmt);
	}
	function sendEmail() {
		var email = document.getElementById("email").value;
		var firstName = document.getElementById("fullname").value;
		var recordId = document.getElementById("record_id").value;
		var bookingAmt = document.getElementById("bookingamt").value;
		sendPGLinkEmail(email, firstName, recordId,bookingAmt);
	}
	function sendWhatsApp() {
		var contactNo = document.getElementById("contactNo").value;
		var firstName = document.getElementById("fullname").value;
		var recordId = document.getElementById("record_id").value;
		var bookingAmt = document.getElementById("bookingamt").value;
		sendPGLinkWhatasApp(contactNo, firstName, recordId,bookingAmt);
	}
</script>

<!-- <script src='//cdn.indushealthplus.com/front/js/Parsley.js' ></script>
<script type="text/javascript">
$(document).ready(function(){
$(function () {
	
  $('#Payment_Link1').parsley().on('field:validated', function() {
    var ok = $('.parsley-error').length === 0;
    
    $('.bs-callout-info').toggleClass('hidden', !ok);
    $('.bs-callout-warning').toggleClass('hidden', ok);
   // paymentLinkGenerate(); 
      
  })
  .on('form:submit', function() {
	  alert("asdfgh");
	  paymentLinkGenerate();
    return false; // Don't submit form for this demo
  });
});
});
</script> -->

<style>
input[type=text], select {
	width: 100%;
	padding: 12px 20px;
	margin: 8px 0;
	display: inline-block;
	border: 1px solid #ccc;
	border-radius: 4px;
	box-sizing: border-box;
}

input[type=email], select {
	width: 100%;
	padding: 12px 20px;
	margin: 8px 0;
	display: inline-block;
	border: 1px solid #ccc;
	border-radius: 4px;
	box-sizing: border-box;
}
</style>

<h4 class="pageHeader1">Payment Link</h4>
<div class="container">
	<form id="paymentlinkcreate1" method="GET">
		<div class="row" style="padding-left: 200px;">
			<div class="col-3-12">
				Record Id
				<div class="input-group input-group-txt">
					<input type="text" class="form-control"
						placeholder="Enter Record Id" name="record_id" id="record_id"
						maxlength="6" data-parsley-type="digits" required=""  oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\./g, '$1');" />
				</div>
			</div>
			<div class="col-12 one-line-div">
				<input type="button" class="btn btn-primary spacing-btn"
					id="GetData" style="padding: 10px; margin-top: 30px;"
					onclick="loadDataforpaymentlink('getDataForPaymentLink.htm');"
					value="Get Data" >
			</div>
		</div>
	</form>
</div>

<div class="container" style="display: none;" id="Payment_Link">
	<div class="panelmargin panelborder">
	<form onsubmit="return false">
	
		<div  style="padding-left: 200px; padding-top: 25px">
 			<h2 id="toptitle" class="m-top0">Payment Link</h2>
			<div class="row">

				<div class="col-md-12">
					<label for="firstname">Customer Name</label> <input type="text"
						id="fullname" name="fullname" placeholder="Enter Name"
						maxlength="1000" required="">
				</div>

			</div>
			<div class="row">
				<div class="col-md-4">
					<label for="email">Email</label> <input type="text" id="email"
						name="email" placeholder="Email ID" maxlength="50">
				</div>

				<div class="col-md-4">
					<label for="contactNo">Contact Number</label> <input type="text"
						id="contactNo" name="contactNo" data-parsley-type="digits" placeholder="Contact Number"
						maxlength="15" required=""  oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\./g, '$1');"/>
				</div>
				   <div class="col-md-4">
					<label for="lname">Gender</label> <select id="gender" name="gender">
						<option value="Male">Male</option>
						<option value="Female">Female</option>
					</select>
				</div>  
			</div> 
			<div class="row">
				<div class="col-md-4">
					<label for="age">Age</label> <input type="text" id="age" name="age"
						placeholder="Age" maxlength="2" data-parsley-type="digits" required=""  oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\./g, '$1');" />
				</div> 

				<div class="col-md-4">
					<label for="city">City</label> <input type="text" id="city" onkeypress="return ((event.charCode >= 65 && event.charCode <= 90) || (event.charCode >= 97 && event.charCode <= 122) || (event.charCode == 32))"
						name="city" maxlength="15" placeholder="Enter City" required=""/>
				</div>
				<div class="col-md-4">
					<label for="pacname">Package Name</label> <input type="text"
						id="packagename" name="packagename" placeholder="Package Name" 
						maxlength="50" required="">
				</div>
			</div>
			<div class="row">
				<div class="col-md-4">
					<label for="bamount">Booking Amount</label> <input type="text"
						id="bookingamt" name="bookingamt" placeholder="Booking Amount"
						maxlength="15" data-parsley-type="digits" required="" >
				</div>
				<div class="col-md-4">
					<label for="currency">Currency</label> <select size="1"
						title="Select bankcurrency" name="currency" id="currency" required="">
						<option value="" selected="selected">&nbsp;Select
							Currency</option>
						<option value="INR">&nbsp;INR</option>
						<option value="AED">&nbsp;AED</option>
					</select>
				</div>
				<div class="col-md-4" style="text-align: center;">
					 <!-- <button
						style="margin: 31px 0px; float: left; padding: 10px; width: 66%;"
						class="btn btn-primary" type="button"
						>Create Link</button>  -->
						
						<button class="btn btn-primary" style="margin: 31px 0px; float: left; padding: 10px; width: 66%;" onclick="paymentLinkGenerate()">
						Create Link
						</button>
				</div>
			</div>
			</div>
		</form>
	</div>
</div>

<div class="container" style="display: none; " id="paymentlinkcopy1">
	<form id="paymentlinkcopy1"
		style="padding-left: 200px; padding-top: 25px">
		<div class="row">
			<div class="col-md-8">
				<h2 id="toptitle" class="m-top0">Generated Payment Link</h2>
				<input type="text" id="paymentlink" name="paymentlink">
			</div>
				<div class="col-md-4">
				<button
					style="margin: 72px 0px;background-color:#1b890c; float: left; padding: 10px; width: 66%;"
					class="btn btn-primary" type="button" onclick="copyLink()">Copy
					</button>
				</div>
			</div>
			<div class="row">
				<div class="col-md-4">
					<button
						style="float: left; padding: 10px; width: 66%;"
						class="btn btn-primary" type="button" onclick="sendSMS()">Send
						SMS</button>
				</div>
				<div class="col-md-4">
					<button
						style="float: left; padding: 10px; width: 66%;"
						class="btn btn-primary" type="button" onclick="sendEmail()">Send
						Email</button> 
				</div>
				   <div class="col-md-4">
					<button
						style="float: left; padding: 10px; width: 66%;"
						class="btn btn-primary" type="button" onclick="sendWhatsApp()">Send
						WhatsApp</button> 
				</div>  
			</div> 
		</div>
