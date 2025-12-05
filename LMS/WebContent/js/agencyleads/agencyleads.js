jQuery(document).ready(function()
{
	loadAgencyData('getAgencyLeads.htm');
   //----------------------------------------new form open ---------------------------------------------

	$('#datepickerLeadDate').val(getCurrentDateAsString());
	
	
	$('#createaglead').click( function (){	
	  showCreateAgLeadsForm();
    
	}); 
	
	$('#agleadformclose').click( function () {	
	$('#newagencyleadform').trigger("reset");	
	HideCreateAgLeadForm();		
    }); 
	
	
	function showCreateAgLeadsForm() 
	{
	   document.getElementById('AddNewAgencyLead').style.display = "block";
	   $('#datepickerLeadDate').val(getCurrentDateAsString());
	}

	function HideCreateAgLeadForm()
	{
	  document.getElementById('AddNewAgencyLead').style.display = "none";
	}
	var linkURL = 'addAgencyLead.htm';
	var checkEmail = true;
	var checkContactNo = true;
	$('#popupButtonagl').click( function () 
		    {
				var form = $('#newagencyleadform');
				
				if(!form.valid())
				{
					form.submit();
				}
				else
		        {
					SaveAgencyLead(linkURL); 
				}
		    });
	
	var validator = $("#newagencyleadform").validate({

	   rules: {		  		 
	      CONTACT_NO: 
	      {
	         required : function()
	         {
	            return   $("#EMAIL_ID").val().length > 0 ? false : true; 
	         },
	         number:true,
	         maxlength:15,
	         minlength:9
	      },
	      FULL_NAME: 
	      {
	         required: true,

	      },
	      EMAIL_ID: 
	      {
	         required: function(){
	            return   $("#CONTACT_NO").val().length > 0 ? false : true;

	         } ,
	         //required: true,
	         email: true
	      },    
	      CITY: 
	      {
	         required: true,

	      },
	      QUERY: 
	      {
	         required: true,

	      },
	      age: 
	      {
	         required:false,
	         number:true,
	         maxlength:2
	      },
	      gender: 
	      {
	         required:false,

	      },


	   },
	   messages: {      

	      CONTACT_NO: {
	         required:'Please Enter Mobile No.',
	         number:'Please enter only digit',
	         minlength:'Please enter valid Cell No.'
	      },        
	      FULL_NAME : "Please Enter Client Name ",	
	      EMAIL_ID: "Please Enter Email Id",
	      CITY: "Please Select City",
	      QUERY: "Please Enter Query",
	      age:{
	         required:'Please enter Age.',
	         number:'Please enter valid Age.',
	         minlength:'Please enter valid Age.'
	      },  
	      gender : "Please Select Gender",	    

	   }    

	});

	jQuery.validator.addMethod("alpha", function(value, element) {
		return this.optional(element) || /^[a-zA-Z\s\.]+$/i.test(value);
	}, "Only Letters and Numbers allowed"); 
	
	$(document).on('click', '.selectLead', function(event){ 
        window.open("ViewStatus.htm?Id="+this.id,'newwindow','width=1220, height=400,top=75,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
	});
});	

function getCurrentDateAsString()
{
	
	
	var d =  new Date();
	var m = (d.getMonth() + 1);
	var month = m < 10 ? ("0" + m) : m;

	var day = d.getDate() ;	
	day = day < 10 ? ("0" + day) : day;	

	var hour = d.getHours();
	hour = hour < 10 ? ("0" + hour) : hour;	
	
	var mins = d.getMinutes();
	mins = mins < 10 ? ("0" + mins) : mins;
	
	var secs=d.getSeconds();
	secs = secs < 10 ? ("0" + secs) : secs;
	
	return d.getFullYear() + "-" + month + "-" + day + " " +hour +": "+mins+": "+secs;
}


function SaveAgencyLead(linkURL)
{
		
	
	$.ajax(
 	 	    {
 	 	       type:'POST',
 	 	       dataType: 'json',
 	 	       url: linkURL,
 	 	       data: $("#newagencyleadform").serialize(),
 	 		   success: function(response) 
 	 		   {	 	 			 
 	 	    	   $('#newagencyleadform').trigger("reset"); 
	 	 		   $("#AddNewAgencyLead").hide();	   
	 	 		   loadAgencyData('getAgencyLeads.htm');
 	 		   },
 	 	       error:function()
 	 	       {
 	 		       $("#popupButtonagl").show();
	 		       $("#submitButtonWaitdp").hide();
 	 	    	   $('#submitButtonErrordp').show();	 	 	    	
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
  	        	        	if(data===null){
  	        	        		return 'N/A';
     	        	    		   }
  	        	        	else if(data=='NA') {
  	        	        		return 'NA'; 
        	        	        	}
  	        	        	else if(typeof data==='undefined') {
  	        	        		return 'N/A'; 
        	        	        	}
  	        	        	else {
        	        	        	return '<a href="'+data+'">'+data+'</a>'; 
        	        	        	}
  	        	       }
  	        	      },
  	                 {
    	        	       "data": "Lead From",
    	        	       "targets": 14,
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
      order: [[11, 'desc']],
      stateSave: false,
      //"aDataSort":null,
      "bDestroy" : true,    
      "pageLength": 100,
      "bProcessing": true,
      "deferRender": true
   });
  $('a').click(function() {
	  $(this).attr('target', '_blank');
	});
}

//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadAgencyData( link )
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
      		datatableColumns.push({"title":"Status","data": null, "defaultContent": 'Pending'});	 
			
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

