      $(document).ready(function() {
    	  
    	  $( "#mswipe" ).addClass( "active" );
    	  $( "#LMS" ).removeClass( "active" );
    	  $( "#masters" ).removeClass( "active" );
         
         $("#masterForm").validate({
          
            rules: {
                  name : {
                    required: true,
                    checkSpace:true
                 },
               
                 runnerID : {
                    required: true,
                    digits: true
               },
               epmID : {
                   required: true,
                   digits: true
              },
               location : {
                   required: true,
                    digits: false
               }
            },
            messages: {
            	name: "Pease Enter Name",
            	runnerID:{
            		required: "Please Enter RunnerId",
            		digits: "Enter Only Digits"
            	},
            	empID: "Please Enter Employee Id",
            	location: "Please Enter Location"
            }
              
            }); 
        loadDataIntoMasterTable('getMswipeRunner.htm','mswipeRunner');
        
        jQuery.validator.addMethod("checkSpace", function(value, element) {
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
		
      });