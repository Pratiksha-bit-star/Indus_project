$(document).ready(function() 
{  
	
	$( "#mswipe" ).addClass( "active" );
	$( "#LMS" ).removeClass( "active" );
	$( "#masters" ).removeClass( "active" );
  
	$("#masterForm").validate({
		 errorClass: "error",
       rules: 
       {
         sale_type : "required",
         product_type : "required",
         product_name : "required",
         product_prise : 
         {
            required:true,
            number: true
         }
       },
       messages: {
    	   sale_type: "Please Select Sale Type",
    	   product_type: "Please Select Product Type",
    	   product_name: "Please Enter Product Name",
    	   product_prise: {
    		   required:"Please Enter Product Praise",
    			   number:"Please Enter Only Digits"
    		   }
       },
       highlight: function(element, errorClass) {}
    }); 
    loadDataIntoMasterTable('getMswipeProducts','mswipeProducts');
});