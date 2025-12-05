jQuery(document).ready(
		function() {
			 $.validator.addMethod("isCorrectTime", function(value, element) {
				 if(value == null || value == ""){
						return false;
					}
					return true;
				}, "Please select Time");
			$.validator.addMethod("isFloat", function(value, element) {
				var flag = false;
				var str = /^[0-9]{1,2}[.]+[0-9]{4,10}$/;
				if (str.test(value)) {
					flag = true;
				}
				return flag;
			}, "Enter In Decimal Format");
			jQuery.validator.addMethod("checkAddress",
					function(value, element) {
						var flag = true;
						var str = /[@$%^&*:!]/;
						if (str.test(value)) {
							flag = false;
						}
						return flag;
					}, "Special Symbol not allow");
			jQuery.validator.addMethod("alphanumeric",
					function(value, element) {
						var flag = false;
						var str = /^[A-Za-z0-9_]{1,500}$/;
						if (str.test(value)) {
							flag = true;
						}
						return flag;
					}, "Only Letters and Numbers allowed without space");
			jQuery.validator.addMethod("onlyAlphanumeric", function(value,
					element) {
				var flag = false;
				var str = /^[A-Za-z0-9]{1,500}$/;
				if (str.test(value)) {
					flag = true;
				}
				return flag;
			}, "Only Letters and Numbers allowed without space");
			jQuery.validator.addMethod("alphanumericWithSpaceAndTag", function(
					value, element) {
				var flag = false;
				var str = /^[A-Za-z0-9_\-.\/<>]{1,500}$/;
				if (str.test(value)) {
					flag = true;
				}
				var temp = (value.trim()).charAt(0);
				if (temp == '_' | temp == '-' & (value.trim()).length == 1) {
					return false;
				}
				return flag;
			}, "Only Letters and Numbers allowed");
			
			jQuery.validator.addMethod("NoSpace", function(
					value, element) {
				return value.indexOf(' ') === -1;
			}, "Please remove space between character");
			
			jQuery.validator.addMethod("alphanumericWithSpace", function(value,
					element) {
				var flag = false;
				var str = /^[A-Za-z0-9_\-. ]{1,500}$/;
				if (str.test(value)) {
					flag = true;
				}
				var temp = (value.trim()).charAt(0);
				if (temp == '_' | temp == '-' & (value.trim()).length == 1) {
					return false;
				}
				return flag;
			}, "Only Letters and Numbers allowed");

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
			
			jQuery.validator.addMethod("OnlyString", function(value, element) {
				var flag = false;
				var str = /^[A-Za-z]{0,100}$/;
				if (str.test(value)) {

					flag = true;
				}
				return flag;
			}, "Only Letters allowed here Without space");

			jQuery.validator.addMethod("stringWithspace", function(value,
					element) {
				var flag = false;
				var str = /^[A-Za-z ]{0,500}$/;
				if (str.test(value)) {
					flag = true;
				}
				return flag;
			}, "No Digit and special Symbol");

			jQuery.validator.addMethod("notAllowSpecialSym", function(value,
					element) {
				var flag = true;
				var str = /[@#$%^&*:!]/;
				if (str.test(value)) {
					flag = false;
				}
				return flag;
			}, "Special Symbol not allow");
			jQuery.validator.addMethod("notAllowSpecialSymbutpercentageallow", function(value,
					element) {
				var flag = true;
				var str = /[@#$^&*:!'"]/;
				if (str.test(value)) {
					flag = false;
				}
				return flag;
			}, "Special Symbol not allow but % allow");
			jQuery.validator.addMethod("noDigit", function(value, element) {
				var flag = true;
				var str = /[0-9]/;
				if (str.test(value)) {
					flag = false;
				}
				return flag;
			}, "Number are not allow");

			jQuery.validator.addMethod("isEndWithSpace", function(value,
					element) {
				var CharArray = value.split('');
				var len = CharArray.length;
				if (CharArray[len - 1] == " ") {
					return false;
				}
				return true;
			}, "Should not end with space.");

			jQuery.validator.addMethod("ckeckSpace", function(value, element) {
				var CharArray = value.split('');
				var len = CharArray.length;
				var count = 0;
				for ( var i = 0; i < len; i++) {
					if (CharArray[0] == " " | CharArray[len - 1] == " ") {
						return false;
					} else {
						if (i != len - 1) {
							if (CharArray[i] == " ") {
								if (count == 0) {
									count = count + 1;
								} else {
									return false;
								}
							} else {
								count = 0;
							}
						}
					}
				}

				return true;
			}, "Only one space allow between two character");
			
			jQuery.validator.addMethod("isHtmlFile", function(value,
					element) {
				if (value.substr(value.length - 5) != ".html") {
					return false;
				}
				return true;
		
			}, "Should html file");
			jQuery.validator.addMethod("isPdfFile", function(value,
					element) {
				if (value.substr(value.length - 4) != ".pdf") {
					return false;
				}
				return true;
		
			}, "Should pdf file");
			/*jQuery.validator.addMethod("isImageOnly", function(value,
					element) {
				if(value.length!=0){
				if (value.substr(value.length - 4) != ".png" || value.substr(value.length - 4) != ".jpg") {
					return false;
				}
			}
				return true;
			}, "Should be image");*/
			jQuery.validator.addMethod("isJpgImage", function(value,
					element) {
				if(value.length!=0){
				if (value.substr(value.length - 4) != ".jpg") {
					return false;
				}
			}
				return true;
			}, "Should jpg image");
			
			jQuery.validator.addMethod("notMoreThanOneDot", function(value,
					element) {
				if(value.substr(value.length - 5) == ".html" ||value.substr(value.length - 4) == ".jpg"){
					var  toCheck = '.';
				    var  count = 0;
					for (var  i = 0; i < value.length; i++) {
					    if (value.charAt(i) == toCheck){
					        count++;
					    }
					   }
					 if(count>1)
					return false;	
					}
				return true;
			}, "Should Not More Than One Dot Symbol");
			
			jQuery.validator.addMethod("notAllowApostrophes", function(value,
					element) {
				var flag = true;
				var str = /[']/;
				if (str.test(value)) {
					flag = false;
				}
				return flag;
			}, "apostrophes Symbol not allow ex: compititor's you can write compititors ");

			
		});