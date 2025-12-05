jQuery(document).ready(function()
{
	$("#datepickerForPHC").datepicker({
		dateFormat: 'dd-mm-yy', 
	    maxDate: 0,
	    onClose: function(selectedDate) {
	    	$('#datepicker0').datepicker("option", "minDate", selectedDate);
	    }
	
	}).datepicker('setDate', new Date());  
	
	$("#datepickerLeadDatephc").datepicker({
	      dateFormat: 'yy-mm-dd',
	      minDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#activity_time').val('');
	    	  $('#datepickerLeadDatephc').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	   $("#activity_time").focus(function(){
		   var todayDate = new Date();
		   var followUpDay = $('#datepickerLeadDatephc').val().split('-');
		   var month = todayDate.getMonth()+1;
		   if(followUpDay[2] == todayDate.getDate() && followUpDay[1] == month && followUpDay[0] == todayDate.getFullYear()){
			   $('#activity_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime:new Date()}).datetimepicker('defaultTime', new Date());
		   } else {
			    todayDate.setHours(0, 0,0,0);
			   $('#activity_time').datetimepicker({datepicker:false,format:'H:i',step:5,minTime: todayDate});
		   }
		});
	 jQuery.validator.addMethod("Onlystring", function(value, element) {
			var flag = false;
				var str =  /^[A-Za-z]{2,500}$/;
		    	if(str.test( value)){
		    		flag = true;
		    	}
		    	return flag;
		}, "No Digit and special Symbol and Space are allowed");
	 jQuery.validator.addMethod("isEndWithSpace", function(value, element) {
 		 var CharArray = value.split('');
 		 var len = CharArray.length;
 		 for(var i=0;i < len; i++)
   		   {
  			   if(CharArray[len-1]== " "){
  				   return false;
  			   }
   		   }
 		   
 		   return true;
		}, "Should not end with space.");  
	 
	 jQuery.validator.addMethod("maxGuestsLimit", function(value, element) {
			if(value >500){
				return false;
			}	
			return true;
		}, "Guest not more than 500");
	 jQuery.validator.addMethod("minGuestsLimit", function(value, element) {
			if(value < 1){
				return false;
			}	
			return true;
		}, "Guest count more than zero.");
	 
	$( "#phc" ).addClass( "active" );
	loadActivityData('getActivityList.htm');
	
   //----------------------------------------new form open ---------------------------------------------

	$('#datepickerLeadDate').val(getCurrentDateAsString());
	
	
	$('#createactivity').click( function (){	
	  showcreateleadactivitysForm();
    
	}); 
	
	$('#phcleadformclose').click( function () {	
	$('#newagencyleadform').trigger("reset");	
	HidecreateleadactivityForm();		
    }); 
	
	
	function showcreateleadactivitysForm() 
	{
	   $('#addactivityform').trigger("reset"); 
	   $( "#datepickerLeadDatephc" ).datepicker({
			 dateFormat: 'yy-mm-dd',
			 minDate: 0,
			 onSelect: function(datetext){
				$('#datepickerLeadDatephc').val(datetext);
			 }
		}).datepicker('setDate', new Date()); 
	   document.getElementById('AddNewActivityForm').style.display = "block";
	   $('#datepickerLeadDate').val(getCurrentDateAsString());
	}
	PHCGroupLocationListData();
	function HidecreateleadactivityForm()
	{
	  document.getElementById('AddNewActivityForm').style.display = "none";
	}
	var linkURL = 'addphcactivity.htm';
	
	$('#popupButtonagl').click( function () 
		    {	   
				var form = $('#addactivityform');
				
				if(!form.valid())
				{
					form.submit();
					
				}
				else
		        {
					SaveAgencyLead(linkURL); 
				}
		    });
	
var validator = $("#addactivityform").validate({
		
	    rules: {	
	    	activity_name: 
            {
      	       required: true,      	      
			   minlength:6,
			   isEndWithSpace : true,
			   Onlystring :true
            },
            location :{
            	maxlength:25,
		        stringWithspace : true,
		        isEndWithSpace : true,
		        ckeckSpace : true
            },
            activitytype:
            {
         	     required: true,	                 
            },
            activity_date :{
            	 required: true	  
            },
            activity_time :{
            	 required: true	  
            },
	    	guestscount: 
		  		   {
		  			   required:true,
		  			   digits:true,
		  			   maxGuestsLimit : true,
		  			   minGuestsLimit : true
		  			}		  		   
	           },
	     messages: {  
	    	 activity_name: 
             {
	    		  required:'Please Enter Activity Name.',
	    		  minlength:'Please enter min 6 length activity name.',
	    		  
	           	           
             },
             activitytype: 
             {
	    		  required:'Please Select Activity Type.'
	           	           
             },
             activity_time: 
             {
	    		  required:'Please Select Activity time.'
	           	           
             },
	    	 guestscount: {
		           	  required:'Please Enter Guest Count.'
		     },                   
	        }            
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
	
	return d.getFullYear() + "-" + month + "-" + day + " " +hour +":"+mins+":"+secs;
}


function SaveAgencyLead(linkURL)
{
		
	
	$.ajax(
 	 	    {
 	 	       type:'POST',
 	 	       dataType: 'json',
 	 	       url: linkURL,
 	 	       data: $("#addactivityform").serialize(),
 	 		   success: function(response) 
 	 		   {	 
 	 			   $('#addactivityform').trigger("reset"); 
	 	 		   $("#AddNewActivityForm").hide();	   
	 	 		   loadActivityData('getActivityList.htm');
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
           	            	
           	              	   return '<a href="javascript:void(0)" class="selectLead" id=' + row.record_id + '><input id=buttonUpdate type=radio value="Update" name=checkbutton/></a>';
           	               	}
           	            	
           	            }
       	             },
   	                 
   	                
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
$(document).on('click', '.selectLead', function(event){ 
	var activityID = "";
   	activityID = $(this).parent().siblings('td').eq(0).text(); 
	recordId = this.id;
	$.ajax(
			   {
			      type: "GET",
			      dataType: 'json',
			      async: false,
			      url: "checkActivityStatus.htm",
			      data : "activityid="+activityID,
			      success: function(response) 
				   	{ 
			    	  var flag = response["result"];  
			    	  checkStatus(flag,recordId);		    	    
			       },
			       error: function ( response ) 
			       { 
			          reloadIfSessionTimeout( response );
			          $('#loadingImage').hide(); 
			          showErrorText();
			       }
			   });
	
	
});
function checkStatus(flag,recordId)
{	
   if ( flag== 'sucess' ){
	     window.open("updateactivityform.htm?Id="+recordId,'newwindow','width=1000, height=450,top=120,left=200,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
   } else {
	   
	     alert("Activity is Already mapped, you can not update.");
   }
}
//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadActivityData( link )
{ 
	$( "#datepickerLeadDatephc" ).datepicker({
		 dateFormat: 'yy-mm-dd',
		 minDate: 0,
		 onSelect: function(datetext){
			$('#datepickerLeadDatephc').val(datetext);
		 }
   }).datepicker('setDate', new Date());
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