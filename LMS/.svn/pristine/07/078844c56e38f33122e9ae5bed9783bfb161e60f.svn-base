jQuery(document).ready(function()
{
	loadData('getDataPartner.htm');
   //----------------------------------------new form open ---------------------------------------------
	$('#createpartner').click( function (){		
		showCreatePartnerForm();
    }); 
	
	$('#closedp').click( function () {	
		$('#newformpa').trigger("reset");	
		hideCreatePartnerForm();		
    }); 	
	
	var validator = $("#newformpa").validate({
		 errorClass: "error",
	     rules: {		  		 
		  		   contact: {
		  			   required:true,
		  			   number:true,
		  			   maxlength:15
		  		   },
		  		 packageper:{
		  			   required:true,
		  			   number:true,		  			   
		  		   },
		  		   centeraddress : "required",
	               centername : "required",	               
	               email: {
	            	        required: true,
	                        email: true
	                      },
	                      contactperson:{
	                    	  required: true,
	                          alpha:true
	                      }     
	            },
	      messages: {      
	             
	             contact: {
	            	  required:'Please Enter Mobile No.',
	            	  number:'Please Enter Only Digits',
	            	  minlength:'Please enter valid Cell No.'
	             },
	             packageper: {
	            	  required:'Please Enter Price.',
	            	  number:'Please Enter valid Price.',
	            	  
	             },
	             contactperson: {
	            	  required:'Please Enter Contact Person Name',
	            	  alpha:'Please Enter valid Character.',
	            	 
	             },
	             centeraddress : "Please Eneter Address",	            
	             centername: "Please Enter Areaname",	            
	             email: "Please Enter a valid Email Id",	                          
	         }    
	         
	 });
	
    jQuery.validator.addMethod("alpha", function(value, element) {
		return this.optional(element) || /^[a-zA-Z\s\.]+$/i.test(value);
	}, "Only Letters and Numbers allowed");  
    
	$('#popupButtondp').click( function () 
    {
		var form = $('#newformpa');
		
		if(!form.valid())
		{
			form.submit();
		}
		else
        {
			sendCall(linkURL);
		}
    });
	
	$('#editpartner').click( function () 
    {
		validator.resetForm();
		$('#submitButtonErrordp').hide();	 
		editPartner();
		linkURL = 'editPartner.htm';
    });
	
	$('#createpartner').click( function () 
    {
		validator.resetForm();
		$('#submitButtonErrordp').hide();	 
		document.getElementById("record_iddp").value= "";
		linkURL = 'addDeliveryPartner.htm';
	});
	
	 $(document).on('click', '#selectLead', function(event){ 
	 	event.stopImmediatePropagation();
	 	$("[name="+$(this).prop('name')+"]").prop("checked", false);
	    $(this).prop("checked", true);	
    });
	
});	

var linkURL = 'addDeliveryPartner.htm';

function sendCall(linkURL)
{
	$.ajax(
 	 	    {
 	 	       type:'POST',
 	 	       dataType: 'json',
 	 	       url: linkURL,
 	 	       data: $("#newformpa").serialize(),
 	 		   success: function(response) 
 	 		   {	 	 			 
 	 	    	   $('#newformpa').trigger("reset"); 
	 	 		   $("#AddNewLeadFormdp").hide();	   
	 	 		   loadData('getDataPartner.htm');
 	 		   },
 	 	    error:function(){
 	 		    $("#popupButtondp").show();
	 		    $("#submitButtonWaitdp").hide();
 	 	    	$('#submitButtonErrordp').show();	 	 	    	
 	 	       }
 	 	  });
}

function showCreatePartnerForm() 
{
   document.getElementById('AddNewLeadFormdp').style.display = "block";
}

function hideCreatePartnerForm()
{
  document.getElementById('AddNewLeadFormdp').style.display = "none";
}

//------------------------------------ONCLICK GetData Button function call here ------------------   
 function loadData( link )
 { 
	var datatableColumns = [];
	var str = $("#validateform").serialize();
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       //data: str,
	   success: function(response) 
	   	{
		 var flag = 1;  
		 var sPageURL = window.location.pathname.substring(context.length + 1);
       	 for(i in response) 
       	 {	
       		 //If the response contains any data the flag will be set to 0, which means get will handle it.
       		 flag = i;
       		datatableColumns.push({"title":"Edit Record","data": null, "defaultContent": '<input type=checkbox name=selectLead id="selectLead"/>'});	 
 			
       		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.       		 
          
             for(var headerIndex = 0 ; headerIndex < headers.length; headerIndex++)
             {
                 datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
             }             	                   
              
             getDatatable(datatableColumns, response);
          	 break;
           }

       	   if(flag === 1)
       		$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
       	    $('#loadingImage').hide();		
        },
        error: function ( response ) 
        { 
           reloadIfSessionTimeout( response );
           $('#loadingImage').hide(); 
           showErrorText();
        }
    });
 }
 function editPartner()
 {	
	 var statuscheck;
	 var sPageURL = window.location.pathname.substring(context.length + 1); 
 	if ( ! $.fn.DataTable.isDataTable( '#exRowTable' ) ) 
 	{
 		alert('Please select a Delivery Partner!');
 		return;
 	}
 	else 
 	{
 		var table = $('#exRowTable').DataTable(); 
 	     
 		if(table.column( 1 ).visible())
 		{
 		   var atLeastOneIsChecked = $('input[name="selectLead"]:checked').length > 0; 		   
 		   var recordid =  $('input[name="selectRecordId"]:checked').length > 0;     		
 		    
 		  $('#exRowTable tbody tr td:nth-child(2) input:checked').each(function(i,element){
 			 var el = $(element);
 			 statuscheck = el.parent().siblings('td').eq(5).text();
 		  }); 		  		   
          		
 		   if(atLeastOneIsChecked)
 		   { 
 			   populateFields();
 			   showCreatePartnerForm();
 		   }
 		   else
 		   {
 			   alert('Please select a Delivery Partner!');
 		   }
 		} 	
 	} 
 }  
 
function populateFields()
{ 		 
   var ID = '';
   $('#exRowTable tbody tr input:checked').each(function(i,element)
   {		 
      var el = $(element);
      var sPageURL = window.location.pathname.substring(context.length + 1);
      var table = $('#exRowTable').DataTable();
         
      ID = el.parent().siblings(':eq(0)').html();
						
      $this = $(this);	        
		       	       
      document.getElementById("record_iddp").value= $this.parent().siblings('td').eq(0).text();		       	        
      document.getElementById("state").value=$this.parent().siblings('td').eq(1).text();        
      document.getElementById("contact_no").value= $this.parent().siblings('td').eq(7).text();    	    					
      document.getElementById("contactperson").value= $this.parent().siblings('td').eq(5).text();
      document.getElementById("email").value= $this.parent().siblings('td').eq(6).text();	    	
      document.getElementById("centername").value= $this.parent().siblings('td').eq(3).text();
      document.getElementById("city").value=$this.parent().siblings('td').eq(2).text();	 			
      document.getElementById("centeraddress").value=$this.parent().siblings('td').eq(4).text();
      document.getElementById("packageper").value=$this.parent().siblings('td').eq(8).text();				
      document.getElementById('submitButtonWaitdp').style.display = "none"; 				
    });
 }

function getDatatable(datatableColumns, response) 
{

  $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
  var table =  jQuery('#exRowTable').DataTable(
   {
      "columnDefs": [
   	                 {
   	                   "data": null,
   	                   "defaultContent": "N/A",
   	                   "targets": "_all"
   	                 }
   	              ],    	
      paging: true,
      responsive:false,
      "autoWidth": false,
      "scrollY": 500,
      "scrollX": true,
      "data": response,
      "columns" :datatableColumns,
      "bSort": true,
      order: [[1, 'desc']],
      stateSave: false,
      //"aDataSort":null,
      "bDestroy" : true,    
      "pageLength": 100,
      "bProcessing": true,
      "deferRender": true
   });
}


		
		 
		 
