jQuery(document).ready(function()
{
	$( "#phc" ).addClass( "active" );	
	$('#popupButtondp').click( function () 
    {
		if($('#caller_name').val() == '')
		{
		   alert('Please select an Employee name');	
		   return;
		}
		var form = $('#newformphctarget');	
	    sendCall(linkURL);
    });
	
    $( "#caller_name" ).change(function() {
    	loadData('loadPhctarget.htm');
    });
});	

var linkURL = 'addPhctarget.htm';

function sendCall(linkURL)
{
	$.ajax(
 	 	    {
 	 	       type:'POST',
 	 	       dataType: 'json',
 	 	       url: linkURL,
 	 	       data: $("#newformphctarget").serialize(),
 	 		   success: function(response) 
 	 		   {	
 	 			   alert("Record sucessfully updated.");
 	 			   
 	 	    	   //$('#newformpa').trigger("reset"); 
	 	 		   //$("#AddNewLeadFormdp").hide();	   
	 	 		   loadData('loadPhctarget.htm');
 	 		   },
 	 	    error:function(){
 	 		    $("#popupButtondp").show();
	 		    $("#submitButtonWaitdp").hide();
 	 	    	$('#submitButtonErrordp').show();	 	 	    	
 	 	       }
 	 	  });
}

//------------------------------------ONCLICK GetData Button function call here ------------------   
 function loadData( link )
 { 
	var datatableColumns = [];
	var str = $("#caller_name").val();
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       data:"caller_name="+str,
	   success: function(response) 
	   	{	          	        
		      document.getElementById("presentations").value=response.presentations;        
		      document.getElementById("clinicalcamps").value= response.clinicalcamps;    	    					
		      document.getElementById("seminars").value= response.seminars;
		      document.getElementById("naturalmarket").value= response.naturalmarket;	    	
		      document.getElementById("seminarattendee").value= response.seminarattendee;
		      document.getElementById("coldcall").value = response.coldcall;	 			
		      document.getElementById("coveringphc").value = response.coveringphc;
		      document.getElementById("traineeattendance").value = response.traineeattendance;				
		      document.getElementById("starperformer").value = response.starperformer;	
		      document.getElementById("record_id").value = response.record_id;	
        },
        error: function ( response ) 
        { 
           reloadIfSessionTimeout( response );
           $('#loadingImage').hide(); 
           showErrorText();
        }
    });
}
 

		
		 
		 
