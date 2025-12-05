jQuery(document).ready(function()
{
		
	$( "#mswipe" ).addClass( "active" );
	$( "#LMS" ).removeClass( "active" );

  
$('#getFollowupButton').click( function () {
	var form = $('#validateformMswipe');
	if(!form.valid())
	{
		form.submit();
	}
	else
    {
		loadData('getFollowupHistory');
	}
});


$("#validateformMswipe").validate(
		   {	
			   errorClass: "error",
		      rules: {		                	
		                startdate : "required",
		                enddate : "required",
		                	mmid:{
		 		  			   digits:true,
		 	              }
		          
		              },
		      messages: {
	                       startdate : "Please enter start Date",
	                       enddate : "Please enter end Date",
	                       mmid:"Please enter only digit"
		                }
		   });	

});

//------------------------------------ONCLICK GetData Button function call here ------------------   
 function loadData( link )
 { 
	var datatableColumns = [];
	var str = $("#validateformMswipe").serialize();
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       data:str,
	   success: function(response) 
	   	{	          	
			  
		 var flag = 1;  
		 var sPageURL = window.location.pathname.substring(context.length + 1);
       	 for(i in response) 
       	 {	
       		 //If the response contains any data the flag will be set to 0, which means get will handle it.
       		 flag = i;       			 
 			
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
       order: [[0, 'desc']],
      stateSave: false,
      //"aDataSort":null,
      "bDestroy" : true,    
      "pageLength": 100,
      "bProcessing": true,
      "deferRender": true
   });
}