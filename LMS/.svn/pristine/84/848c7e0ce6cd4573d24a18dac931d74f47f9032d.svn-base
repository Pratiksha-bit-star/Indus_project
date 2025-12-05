jQuery(document).ready(function()
{
	jQuery('#datepickerStartDate').datepicker({dateFormat: 'dd-mm-yy', maxDate: 0}).datepicker('setDate', new Date());
	jQuery('#datepickerEndDate').datepicker({dateFormat: 'dd-mm-yy', maxDate: 0}).datepicker('setDate', new Date());
	$( "#phc" ).addClass( "active" );
	
   $("#phc_reg_foll_date").datepicker({
      dateFormat: 'dd-mm-yy',
      minDate: 0,
      onSelect: function(datetext)
      {
    	  $('#phc_reg_foll_time').val('');
    	  $('#phc_reg_foll_date').val(datetext);
      }
   }).datepicker('setDate', new Date());
   $("#phc_reg_foll_time").focus(function(){
	   var todayDate = new Date();
	   var followUpDay = $('#phc_reg_foll_date').val().split('-');
	   var month = todayDate.getMonth()+1;
	   if(followUpDay[0] == todayDate.getDate() && followUpDay[1] == month && followUpDay[2] == todayDate.getFullYear()){
		   $('#phc_reg_foll_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date());
	   } else {
		    todayDate.setHours(0, 0,0,0);
		   $('#phc_reg_foll_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: todayDate});
	   }
	});
   
   $("#Attendeddatepicker").datepicker({
	    dateFormat: 'dd-mm-yy',
	    maxDate: 0,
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
	}); 
  
   if((getUrlParameter("status")=='phcstatus=activated')){	
		
	
		$("#toptitle").text("Registration Process");
		
		loadActivityData('getPhcRegisterList.htm?phcstatus=activated');
		
		$("#registerForm").hide();		
		
	}else{
		
		$("#toptitle").text("Pre Registration Process");
		loadActivityData('getPhcRegisterList.htm?phcstatus=pending');
	}
	

   //----------------------------------------new form open ---------------------------------------------

	$('#datepickerLeadDate').val(getCurrentDateAsString());
	
	
	$('#registerForm').click( function (){	
	  showcreateleadactivitysForm();
    
	}); 
	
	$('#phcleadformclose').click( function () {	
	$('#newagencyleadform').trigger("reset");	
	HidecreateleadactivityForm();		
    }); 
	
	PHCGroupLocationListData();
	function showcreateleadactivitysForm() 
	{
	   document.getElementById('registerform').style.display = "block";
	   $('#datepickerLeadDate').val(getCurrentDateAsString());
	}

	function HidecreateleadactivityForm()
	{
	  document.getElementById('registerform').style.display = "none";
	}
	var linkURL = 'addphc.htm';
	
	$('#popupButtonagl').click( function () 
		    {
		   
				var form = $('#addphcform');
				
				if(!form.valid())
				{
					form.submit();
				}
				else
		        {
					SaveAgencyLead(linkURL); 
				}
		    });
	
/*var validator = $("#addphcform").validate({
		
	    rules: {		  		 
	    	mobile: 
		  		   {
		  			   required:true,
		  			   digit:true,
		  			   maxlength:15,
		  			   minlength:9
		  		   },		  		
		  		 pin: 
		  		   {
		  			   required:true,
		  			   digit:true,
		  			   maxlength:15,
		  			   minlength:6
		  		   },		  	
	                email: 
	                {
	          	     required: true,
	                 email: true
	                },
	                city: 
	                {
	          	     required: true,	                 
	                },
	                group_location: 
	                {
	          	     required: true,	                 
	                },	               
	               first_name: 
		  		   {
		  			
		  			  minlength:2,
		  			  maxlength:20,
		  			  required :true
		  		   },		  		   
		  		   last_name: 
		  		   {
		  			   required:true,	  			  
		  			  // Onlystring :true
		  		   },
		  		   activityid:"required",
		  		   activityType:"required",
		  		   followupDate:"required"
	           },
	     messages: {
	    	 first_name 	 :{
	    		 required:"Enter",
	    	 },
	            email: "Please enter a valid Email address",
	            city: "Please select City",	           
	            pin: {
		           	  required:'Please enter Pincode.',
		           	  number:'Please enter valid Pincode.',
		           	  minlength:'Please enter valid Pincode.'
		            },	            
		        group_location: "Please enter Group Location",
		        activityid: "Please select Activity ID",
		        activityType: "Please select Activity Type",	
		        followupDate:"Please select followup-date"     
	        }    
	        
	});*/
	jQuery.validator.addMethod("alpha", function(value, element) {
		return this.optional(element) || /^[a-zA-Z\s\.]+$/i.test(value);
	}, "Only Letters and Numbers allowed"); 
	
	$(document).on('click', '.selectLead', function(event){ 
      
        
        window.open("feedbackform.htm?Id="+this.id+"&"+getUrlParameter("status"),'newwindow','width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');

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
	
	return d.getFullYear() + "-" + month + "-" + day + " " +hour +":"+mins+":"+secs;
}

function SaveAgencyLead(linkURL)
{
	$.ajax(
 	 	    {
 	 	       type:'POST',
 	 	       dataType: 'json',
 	 	       url: linkURL,
 	 	       data: $("#addphcform").serialize(),
 	 	       async:false,
 	 		   success: function(response) 
 	 		   {
 	 			   if(response["result"]=='sucess'){
 	 				 
 	 		    	  $('#addphcform').trigger("reset"); 
 		 	 		  $("#registerform").hide();	   
 		 	 		  loadActivityData('getPhcRegisterList.htm?status=pending');
 	 		    	} else {
 	 		    		var fname = $('#first_name').val();
 	 		    		var lname = $('#last_name').val();
 	 		    		var phno = $('#mobile').val();
 	 		    		alert("Record Already Exists, Click OK to see the Record.");
 	 		    		window.open("UserInfo.htm?PhcDetails="+fname+'|'+lname+'|'+phno,'newwindow','width=1220, height=200,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
 	 		    		$('#addphcform').trigger("reset"); 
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
function loadActivityData( link )
{ 
	
    if((getUrlParameter("status")=='phcstatus=activated')){		
						
		link="getPhcRegisterList.htm?phcstatus=activated";
		
	}else{
		link="getPhcRegisterList.htm?phcstatus=pending";
	}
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
      		datatableColumns.push({"title":"Status","data": null, "defaultContent": 'Pending'});	 
			
      		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.       		 
         
      		datatableColumns.push({"title":"Select","data": null, "defaultContent": '<input type=checkbox name=selectRecordId id="selectRecordId"/>'});
      		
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

function getUrlParameter(sParam)
{
   var sPageURL = window.location.search.substring(1);
   var sURLVariables = sPageURL.split('&');
   for (i in sURLVariables)
   {
      if (sURLVariables[i].indexOf(sParam) > -1)
      {
        return sURLVariables[i];
      }
   }
   return "";
}  

 function addSearchParameters( url )
 {
	 if(getUrlParameter("status"))
	 {
	    return url + "?"+getUrlParameter("status");
	 }
	 else
	 {
	    return url + "?status=";
	 }
 }
 function reloadIfSessionTimeout( response )
 {
 	if( response != null  && response.status === 200 )
 	{
 	   var contentType = response.getResponseHeader("Content-Type");
 	   if( contentType != null && contentType.toLowerCase().indexOf("text/html") > -1 )	
 	   {
 		   var responseText = response.responseText;
 		   if( responseText != null && responseText.toLowerCase().indexOf("<title>login</title>") > -1)
 		   {
 			  window.location.reload();
 		   }
 	   }
 	}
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
