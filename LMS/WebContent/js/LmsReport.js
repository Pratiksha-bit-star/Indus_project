
//------------------------------------ONCLICK GetData Button function call here ------------------   
 function loadDataIntoTableLmsReport( link )
 { 
	var datatableColumns = [];
	var str = $("#validateform").serialize();
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       data: str,
	   success: function(response) 
	   	{
		 var flag = 1;  
		 var sPageURL = window.location.pathname.substring(context.length + 1);
       	 for(i in response) 
       	 {	
       		 //If the response contains any data the flag will be set to 0, which means get will handle it.
       		 flag = i;
		 		 			 
       		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
       		                     
                                   datatableColumns.push({"title":"Status","data": null, "defaultContent": 'Pending'});
            	                   
                                   for(var headerIndex = 0 ; headerIndex < headers.length; headerIndex++)
            	                   {
             	                      datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
            	                   }             	                   
              
             getDataLmsReport(datatableColumns, response);
           	 break;
           }
		   
       	   if(flag === 1)
           $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
           $('#loadingImage').hide();   
       	 
			if( sPageURL.indexOf('LMSReport') > -1)
	 		{
				if (  $.fn.DataTable.isDataTable( '#exRowTable' ) )
				{
			        var oTable = $('#exRowTable').dataTable();
			        oTable.fnSort([[5, 'desc']]);
				}

			    $('a').click(function() {
			   	  $(this).attr('target', '_blank');
			   	});
			   
	 		}
			
        },
        error: function ( response ) 
        { 
           reloadIfSessionTimeout( response );
           $('#loadingImage').hide(); 
           showErrorText();
        }
    });
 }


 function getDataLmsReport(datatableColumns, response) 
 {
   //var sPageURL = window.location.pathname.substring(context.length + 1);
   $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
   var table =  jQuery('#exRowTable').DataTable(
    {  
       "columnDefs": [
    	                 {
    	                   "data": null,
    	                   "defaultContent": "N/A",
    	                   "targets": "_all"
    	                 },
    	                 {
    	        	            "targets": 0,
    	        	            "render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
    	        	            {
    	        	             	if(row.lmsRecordId)
    	        	               	{
    	        	              	   return '<a href="javascript:void(0)" class="selectLead" id=' + row.lmsRecordId + '>View</a>';
    	        	               	}
    	        	            }
    	    	             },
    	   	                 {
    	       	                "targets" : 1,
    	       	                "visible" : false
    	   	                 },
    	   	              {
    	    	                   "data": "Source Site",
    	    	        	       "targets": 13,
    	    	        	       "render": function ( data, type, full, meta ) 
    	    	        	       {
    	    	        	        	if(data === null){
    	    	        	        		return 'N/A';
    	       	        	    		   }
    	    	        	        	else if(data=='NA') {
    	    	        	        		return 'NA'; 
    	          	        	        	}
    	    	        	        	else if(typeof data ==='undefined') {
    	    	        	        		return 'N/A'; 
    	          	        	        	}
    	    	        	        	else {
    	          	        	        	return '<a href="'+data+'">'+data+'</a>'; 
    	          	        	        	}
    	    	        	       }
    	    	        	      },
    	    	                 {
    	      	        	       "data": "Lead From",
    	      	        	       "targets": 15,
    	      	        	       "render": function ( data, type, full, meta ) 
    	      	        	       {
    	      	        	    	 if(data===null){
    	  	        	        		return 'N/A';
    	    	        	    		   }
    	      	        	    	else if(data=='NA'){
    	   	        	    		   return 'NA';
    	   	        	    		   }
    	      	        	    	else if(typeof data === 'undefined') {
    	  	        	        		return 'N/A'; 
    	      	        	        	}
    	      	        	    	   else {
    	      	        	        	return '<a href="'+data+'">'+data+'</a>'; }
    	      	        	       }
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
       //order: [[1, 'desc']],
       stateSave: false,
       //"aDataSort":null,
       "bDestroy" : true,    
       "pageLength": 100,
       "bProcessing": true,
       "deferRender": true
    });
	$('#reasonslist').keyup(function(){
		table
      .columns( 31 )
      .search( this.value )
      .draw();
	});
	
	$('#validInvalid').keyup(function(){
		table
      .columns( 30 )
      .search( "^" + this.value, true, false, true )
      .draw();
	});
 }
 
 $(document).on('click', '.selectLead', function(event){ 
     window.open("ViewStatus.htm?Id="+this.id,'newwindow','width=1220, height=400,top=75,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
	});
 