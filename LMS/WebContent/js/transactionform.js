jQuery(document).ready(function() {
	 $('#transactionForm').click(function() {
	    	validator.resetForm();
			showCreateTransForm();
		});

		$('#transformclose').click(function() {
			$('#newtransactionform').trigger("reset");
			$("#popupButtonTran").prop("disabled", false);
			HideCreateTransactionForm();
		});

		function showCreateTransForm() {
			document.getElementById('AddNewTransaction').style.display = "block";
		}
		function HideCreateTransactionForm() {
			document.getElementById('AddNewTransaction').style.display = "none";
		}

		var linkURL = 'Addtransactionform.htm';
		$('#popupButtonTran').click(function() {
			var form = $('#newtransactionform');
			if (!form.valid()) {
				form.submit();
			} else {
				$("#popupButtonTran").prop("disabled", true); 
				SaveTransactionForm(linkURL);
			}
		});

		var validator = $("#newtransactionform").validate({
			errorClass : "error",
			rules : {
				first_name : {
					required : true,
					alpha : true
				},
				middle_name : {
					alpha : true
				},
				last_name : {
					required : true,
					alpha : true
				},
				udf2 : {
					required : true,
					number : true,
					maxlength : 15,
					minlength :10
				},
				udf4 : {
					required : true,
					number : true,
					maxlength : 3,
					minlength: 2
				},
				udf5 : {
					required : true,
				},
				city : {
					required : true,
				},
				amt : {
					required : true,
					number : true,
					maxlength : 20
				},
				gender : {
					required : true,
				},
				payment_option : {
					required : true,
				}
			},
			messages : {
				first_name : {
					required : 'Please Enter First Name',
					alpha : 'Please Enter valid Character.',
					atleatOneChar: 'Please Enter First Name'
				},
				middle_name : {
					alpha : 'Please Enter valid Character.'
				},
				last_name : {
					required : 'Please Enter last Name',
					alpha : 'Please Enter valid Character.',
					atleatOneChar: 'Please Enter First Name'
				},
				udf2 : {
					required : 'Please Enter Mobile No.',
					number : 'Please Enter Only Digits',
					minlength : 'Please enter valid Cell No.'
				},
				udf4 : {
						required : 'Please Enter Age',
						number : 'Please Enter Only Digits',
					},
				udf5 : "Please Select Package",
				city : "Please Select City",
				amt : {
					required : 'Please Enter Amount',
					number : 'Please Enter Only Digits',
				},
				gender : "Please Select Gender",
				payment_option : "Please Select Payment Option"
				
			}
		});

		jQuery.validator.addMethod("alpha", function(value, element) {
			return this.optional(element) || /^[a-zA-Z\s\.]+$/i.test(value);
		}, "Only Letters and Numbers allowed");
		
		jQuery.validator.addMethod("isEndWithSpace", function(value, element) {
	        var CharArray = value.split('');
	        var len = CharArray.length;
	        for (var i = 0; i < len; i++) {
	            if (CharArray[len - 1] == " ") {
	                return false;
	            }
	        }
	        return true;
	    }, "Should not end with space.");
		
		jQuery.validator.addMethod("OnlyString", function(value, element) {
			var flag = false;
			var str = /^[A-Za-z]{0,100}$/;
			if (str.test(value)) {

				flag = true;
			}
			return flag;
		}, "Only Letters allowed here Without space");
		
		jQuery.validator.addMethod("atleatOneChar",
				function(value, element) {
					var CharArray = value.split('');
					var len = CharArray.length;
					var count = 0;
					var str = /^[A-Za-z]$/;
					for ( var i = 0; i < len; i++) {
						if (str.test(CharArray[i])) {
							return true;
						}
					}

					return false;
				}, "Atleast one character requried");
		
	});	
function SaveTransactionForm(linkURL) {
	$.ajax({
		type : 'POST',
		dataType : 'json',
		Accept : 'application/json',
		url : linkURL,
		data : $("#newtransactionform").serialize(),
		success : function() {
			$('#newtransactionform').trigger("reset");
			$("#AddNewTransaction").hide();
			 $("#popupButtonTran").prop("disabled", false);
			loadDataIntoTable('TransactionReports.htm');
		},
		error : function() {
			$("#popupButtonTran").show();
			$("#submitButtonWait").hide();
			$('#submitButtonError').show();
			$("#popupButtonTran").prop("disabled", false);
		}
	});
}