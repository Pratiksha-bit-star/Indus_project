jQuery(document).ready(function()
{
	  $("#phc_lead_start_date").datepicker({
	      dateFormat: 'dd-mm-yy',
	      maxDate: 0,
	      onSelect: function(datetext)
	      {
	          $('#phc_lead_start_date').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	  
	  $("#phc_lead_end_date").datepicker({
	      dateFormat: 'dd-mm-yy',
	      maxDate: 0,
	      onSelect: function(datetext)
	      {
	          $('#phc_lead_end_date').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	  
	loadPHcLeadsData('getphcleads.htm');
   //----------------------------------------new form open ---------------------------------------------
	$("#phc_lead_foll_date").datepicker({
	      dateFormat: 'dd-mm-yy',
	      minDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#phc_lead_foll_time').val('');
	    	  $('#phc_lead_foll_date').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	   $("#phc_lead_foll_time").focus(function(){
		   var todayDate = new Date();
		   var followUpDay = $('#phc_lead_foll_date').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(followUpDay[0] == todayDate.getDate() && followUpDay[1] == month && followUpDay[2] == todayDate.getFullYear()){
			   $('#phc_lead_foll_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			   $('#phc_lead_foll_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: todayDate});
		   }
		});
	   $("#Attendeddatepicker").datepicker({
		    dateFormat: 'dd-mm-yy',
		    maxDate:0,
		    onSelect: function(datetext)
		    {
		       $('#AttenedTime').val('');
		       $('#Attendeddatepicker').val(datetext);
		    }
		 }).datepicker('setDate', new Date());
	 $("#AttenedTime").focus(function(){
		 
		   var todayDate = new Date();
		   var attendedDate = $('#Attendeddatepicker').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(attendedDate[0] == todayDate.getDate() && attendedDate[1] == month && attendedDate[2] == todayDate.getFullYear()){
			   $('#AttenedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			    $('#AttenedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		   }
		 
		
		 //  $('#AttenedTime').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: '8:00',maxTime:'22:00'});
		}); 
	$('#datepickerLeadDate').val(getCurrentDateAsString());
	
	
	$('#createaglead').click( function (){	
	  showCreateAgLeadsForm();
    
	}); 
	$('#activityType').change( function () {			
		$('#activitybox').hide();
		var sourcevalue=$('#activityType').val();
		if(sourcevalue!="")
		{
		    var optionsHTML = [];
		    $.ajax(
  	 	 	 {
  	 	 	    	type:'GET',
  	     	 	   dataType: 'json',
  	     	 	   url: "activitytype.htm",
  	     	 	   async:false,
  	     	 	   data:{ activitytype:sourcevalue},
  	 	 		   success: function(response) 
  	 	 		   {       
  	 	 			   $('#activitybox').show();  
  	 	 			   var select = document.getElementById("activity");
  	 	 			   for(i in response)
  	 	 			   {  	 	 				
  	 	 			      optionsHTML.push('<option value="'+response[i]+'">'+response[i]+'</option>');	
  	 	 			      select.innerHTML = optionsHTML.join('\n');
  	 	 			   }	   	 	 	
  	 	 		   }
  	 	 	    }); 
		   }	
	});
	
	$('#phcleadformclose').click( function () {	
	$('#newphcleadform').trigger("reset");	
	HideCreateAgLeadForm();	
	
    }); 
	
	PHCGroupLocationListData();
	function showCreateAgLeadsForm() 
	{
	   document.getElementById('AddNewAgencyLead').style.display = "block";
	   $('#datepickerLeadDate').val(getCurrentDateAsString());
	}

	function HideCreateAgLeadForm()
	{
	  document.getElementById('AddNewAgencyLead').style.display = "none";
	}
	var linkURL = 'addPHCLead.htm';
	
	$('#popupButtonagl').click( function () 
		    {

		var form = $('#newphcleadform');
				
				if(!form.valid())
				{
					form.submit();
				}
				else
		        {
					SaveAgencyLead(linkURL); 
				}
		    });
	
	/*var validator = $("#newphcleadform").validate({
		
	    rules: {		  		 
	    	mobile: 
		  		   {
		  			   required:true,
		  			   number:true,
		  			   maxlength:15,
		  			   minlength:9
		  		   },
		  		 phone: 
		  		   {
		  			   
		  			   number:true,
		  			   maxlength:15,
		  			   minlength:9
		  		   },
		  		 pincode: 
		  		   {
		  			required:true,
		  			   number:true,
		  			   maxlength:15,
		  			   minlength:6
		  		   },
		  		 
		  		 lead_name: 
		  		    {
		  			 	//required:true,
	        	        minlength : 2,
	        	        maxlength : 25,
	        	        stringWithspace :true
	                    
	                },
	                email: 
	                {
	          	     required: true,
	                 email: true
	                },
	                groupLocation: 
	                {
	          	     required: true,	                 
	                },
	                country: 
	                {
	          	     required: true,
	                 
	                },
	               
	                activityType: 
		  		   {
		  			   required:true,
		  			  
		  		   },
		  		   
		  		  saletype: 
		  		   {
		  			   required:true,
		  			  
		  		   },
		  		 packagename :
		  		   {
		  			 
		  			   required : true, 
		  		   },	 
		  		   activity:"required",
		  		   organiserphc:"required"
		  		   
	           },
	     messages: {      
	            
	    	 mobile: {
	           	  required:'Please enter Cell No.',
	           	  number:'Please enter valid Cell No.',
	           	  minlength:'Please enter valid Cell No.'
	            },   
	            phone: {
		           	  required:'Please enter Phone No.',
		           	  number:'Please enter valid Phone No.',
		           	  minlength:'Please enter valid Phone No.'
		            },
		            lead_name : "Please Enter Client Name ",	
	            email: "Please enter a valid email address",	           
	            pincode: {
		           	  required:'Please enter pincode.',
		           	  number:'Please enter valid pincode.',
		           	  minlength:'Please enter valid pincode.'
		            },
	            
	            country: "Please Enter Country",
	            age:{
	             	  required:'Please enter Age.',
	               	  number:'Please enter valid Age.',
	               	  minlength:'Please enter valid Age.'
	                },  
	            gender : "Please Select Gender",	    
	            packagename : "Please select the Package",
	            activityType:"Please select Activity Type",
	            activity : "Please select an Activity",
	            groupLocation: "Please select a Group Location",
	            saletype:"Please select a Sale Type",
	            organiserphc:"Please select a Organiser PHC"
	                
	        }    
	        
	});*/

	jQuery.validator.addMethod("alpha", function(value, element) {
		return this.optional(element) || /^[a-zA-Z\s\.]+$/i.test(value);
	}, "Only Letters and Numbers allowed"); 
	
	$(document).on('click', '.selectLead', function(event){        
        window.open("LeadFeedback.htm?Id="+this.id,'newwindow','width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');    
	});
	 jQuery.validator.addMethod("stringWithspace", function(value, element) {
			var flag = false;
				var str =  /^[A-Za-z ]{0,500}$/;
		    	if(str.test( value)){
		    		flag = true;
		    	}
		    	return flag;
		}, "No Digit and special Symbol");
	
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
 	 	       data: $("#newphcleadform").serialize(),
 	 		   success: function(response) 
 	 		   {
 	 			 if(response["result"]=='sucess'){
 	 				 
	 		    	  $('#newphcleadform').trigger("reset"); 
		 	 		  $("#AddNewAgencyLead").hide();	   
		 	 		  loadPHcLeadsData('getphcleads.htm');
	 		    	} else {
	 		    		var leadName = $('#lead_name').val();
	 		    		var mobile = $('#mobile').val();
	 		    		alert("Record Already Exists, Click OK to see the Record.");
	 		    		window.open("UserInfo.htm?LeadDetails="+leadName+'|'+mobile,'newwindow','width=1220, height=250,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
	 		    		$('#newphcleadform').trigger("reset"); 
	 		    	}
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
        	            	
        	            
        	            	if(row.record_id)
        	               	{
        	            	
        	              	   return '<a href="javascript:void(0)" class="selectLead" id=' + row.record_id + '>Update</a>';
        	               	}
        	            	
        	            }
    	             },
   	                 {
       	                "targets" : 1,
       	                "visible" : false
   	                 }
   	              ],    	
      paging: true,
      responsive:false,
      "autoWidth": false,
      "scrollY": 500,
      "scrollX": true,
      "data": response,
      "columns" :datatableColumns,
      stateSave: false,
      //"aDataSort":null,
      "bDestroy" : true,    
      "pageLength": 100,
      "bProcessing": true,
      "deferRender": true
   });
}

//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadPHcLeadsData( link )
{ 
	loadChildData();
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
      		datatableColumns.push({"title":"Operation","data": null, "defaultContent": 'Pending'});	 
			
      		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.       		 
         
      	if(document.getElementById("childStatus").value=='sucess'){
      		
            for(var headerIndex = 0 ; headerIndex < headersParent.length; headerIndex++)
            {
                datatableColumns.push({"title": headersParent[headerIndex], "data": dataParent[headerIndex]});
            }             	                   
      	 }  
      	else
      	{
      		for(var headerIndex = 0 ; headerIndex < headersChild.length; headerIndex++)
            {
                datatableColumns.push({"title": headersChild[headerIndex], "data": dataChild[headerIndex]});
            }		 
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
function PHCGroupLocationListData() {
	$.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getPHCGroupLocationListData.htm",
	     success: function(response)
	     {
	    	 document.getElementById("group_location").value=response;
		 },
	     error: function(response)
	     {
	   
	     }
   });
}
function loadChildData()
{
	
	 $.ajax({
		 type: "POST",
		 dataType: 'json',
	     url: "ChildNames.htm",
	     success: function(response)
	     {
	    	
	    	 document.getElementById("childStatus").value = response.result;
		 },
	     error: function(response)
	     {
	   
	     }
  }); 
}
