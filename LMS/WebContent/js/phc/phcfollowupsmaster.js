// validation part 
function checkField(element)
 {
	   $("#actionInfo").text("");
   if (/[^0-9a-zA-Z\s]/gi.test(element.value))
       {
  	 $("#actionInfo").text("AlphaNumric value is only allowed for  "+element.name);
  	 element.value = "";
  	 element.focus();
     return false;
        }  
 }

$(document).ready(function()
{
    $( "#LMS" ).removeClass( "active" );
    $( "#masters" ).removeClass( "active" );
    $( "#Quick_Leads" ).removeClass( "active" );
    $( "#Offline_Leads" ).removeClass( "active" );
    $( "#Transation_Report" ).removeClass( "active" );      
    $( "#phc" ).addClass( "active" );  
});
