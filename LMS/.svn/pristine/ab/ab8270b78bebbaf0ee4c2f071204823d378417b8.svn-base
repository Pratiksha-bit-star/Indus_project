var tableContent = []; 

$(document).ready(function() {
	$('#GroupMsgId').hide();
	$('#IndividualMsgIdDiv').hide();
	 $.ajax({
	 	   type:'POST',
	       dataType: 'json',
	       url: 'groupData.htm',
		   success: function(response) {
			   $('#loadingImage').hide();
			    var result = response["data"];
			    document.getElementById("city").options.length=1;
			    var cityList =  document.getElementById('city');
			    for (var i=0;i<result[0].length;i++)
				{
				var opt = result[0][i];
			    var el = document.createElement("option");
			    el.textContent = opt;
			    el.value = opt;
			    cityList.appendChild(el);
				}
			    document.getElementById("year").options.length=1;
			    var yearList =  document.getElementById('year');
			    for (var i=0;i<result[1].length;i++)
				{
				var opt = result[1][i];
			    var el = document.createElement("option");
			    el.textContent = opt;
			    el.value = opt;
			    yearList.appendChild(el);
			    } 

		   }, error:function() {
	       }
	  }); 
	
	$('#GetBroadcastData').click( function () {
		$("#createOption").show();
		$("#MessageTypes").hide();
	});
	$('#GetBroadcastData1').click( function () {
		$("#createOption").show();
		$("#MessageTypes").hide();
	});
	
	$("#messenger_Start_Date").datepicker({
   	      dateFormat: 'dd-mm-yy',
   	      maxDate: 0,
   	      onSelect: function(datetext)
   	      {
   	    	 
   	    	  $('#messenger_Start_Date').val(datetext);
   	      }
   	   }).datepicker('setDate', new Date());
    $("#messenger_End_Date").datepicker({
   	      dateFormat: 'dd-mm-yy',
   	      maxDate: 0,
   	      onSelect: function(datetext)
   	      {
   	    	 $('#messenger_End_Date').val(datetext);
   	      }
   	   }).datepicker('setDate', new Date());
	
	
	loadMessengerData("loadAllMessage");
	$('#createagBroadcast').click( function () {
		
		 if ($(this).val()=='N') {
			 $('#loadingImage').show();
			 $("#submitNewBroadcast").show();
			 $("#submitButtonWait").hide();
			 $('#GroupMsgId').hide();
				$('#IndividualMsgIdDiv').show();
				$('#Content').val('');
				$('#Content').attr('placeholder','Enter Message Content');
			    document.getElementById('newBroadcastMessage').style.display = "block";
				document.getElementById("MessageType").value = "N";
 
		 } else if ($(this).val()=='G') {
			 $('#loadingImage').show();
			 $("#submitNewBroadcast").show();
			 $("#submitButtonWait").hide();
			 $.ajax({
		  	 	   type:'POST',
			       dataType: 'json',
			       url: 'groupData.htm',
				   success: function(response) {
					   $('#loadingImage').hide();
					    var result = response["data"];
					    document.getElementById("city").options.length=1;
					    var cityList =  document.getElementById('city');
					    for (var i=0;i<result[0].length;i++)
						{
						var opt = result[0][i];
					    var el = document.createElement("option");
					    el.textContent = opt;
					    el.value = opt;
					    cityList.appendChild(el);
						}
					    document.getElementById("year").options.length=1;
					    var yearList =  document.getElementById('year');
					    for (var i=0;i<result[1].length;i++)
						{
						var opt = result[1][i];
					    var el = document.createElement("option");
					    el.textContent = opt;
					    el.value = opt;
					    yearList.appendChild(el);
					    } 
						$('#GroupMsgId').show();
						$('#IndividualMsgIdDiv').hide();
						$('#Content').val('');
					    $('#Content').attr('placeholder','Enter Message Content');  
						document.getElementById('newBroadcastMessage').style.display = "block";
						document.getElementById("MessageType").value = "G"; 
				   }, error:function() {
					   $('#loadingImage').hide();  
					   alert("You can not send the Group Message now..");    	
			       }
			  }); 
				 
		 } else if ($(this).val()=='M'){
			 $("#submitNewBroadcast").show();
			 $("#submitButtonWait").hide();
			 $('#GroupMsgId').hide();
			 $('#IndividualMsgIdDiv').hide();
			 $('#Content').val('');
				$('#Content').attr('placeholder','Enter Message Content');
				showNewBroadcatMessageForm($(this).val());
		 }
		
	});
	$('#newBroadcastMessageFormClose').click( function () {	
		hideNewBroadcatMessageForm();	
	});
	
	$('#newReplayMessageFormClose').click( function () {	
		hideNewReplayToMessageForm();		
	});
	
	$(document).on('click', '#buttonUpdate', function(){ 
     	$("[name="+$(this).prop('name')+"]").prop("checked", false);
  		$(this).prop("checked", true);		
  		var ID = '';
  		var msgType = '';
  		$('#exRowTable tbody tr input:checked').each(function(i,element){
  			var el = $(element);
	  		ID = el.parent().siblings(':eq(0)').html();
	  		msgType = el.parent().siblings(':eq(1)').html();
	  	});
  		if(msgType != 'M' && msgType != 'N' && msgType != 'G'){
  			$('#replay_text').val('');
  			$('#replay_text').attr('placeholder','Give Replay Here');
	  		setNewObjectTo(getSelectedObject(ID));
	  		$('#recordID').val(ID);
	  	} else {
	 		alert("You can not reply to this message.");
	 	}
	  });
	
});//End of document.ready

 function sendAction(link,action){
	 var str = "";
	 if(action == "Broadcast") {
		str = $("#newBroadcastMessageForm").serialize();
		var z = document.forms["newBroadcastMessageForm"]["IndividualMsgId"].value;
		
		if($('#Content').val() == '') {
			$('#Content').attr('placeholder','Please, Enter Message First....');
		} else if($('#MessageType').val()=='N' && !z.match(/^[0-9]+$/)) {
			 alert("Please Select Id First");

		} else {
		    var r = confirm("Are You review the Content!!!");
		    if (r == true) { 	
		    	SaveNewMessage(link,str);
		    } else {
		    	 $('#newBroadcastMessageForm').trigger("reset"); 
		    }
		}
	 } else if(action == "Replay"){
		str = $("#newReplayMessageForm").serialize();
		if($('#replay_text').val() == '') {
			$('#replay_text').attr('placeholder','Please, Enter Answer first....');
		} else {
			var r = confirm("Are You review the Content!!!");
		    if (r == true) { 	
		    	SaveNewMessage(link,str);
		    } else {
		    	document.getElementById("replay_text").value = "";
		    }
		}
	 }
}
 
 
function setNewObjectTo( selectedObject ) {
	setSourceObjThrough(selectedObject);	   
}

function setSourceObjThrough(selectedObject){
	$('#send_to').val(selectedObject.msg_createdby);
	$('#inquiry_text').val(selectedObject.msg_content);
	$('#new_recordID').val(selectedObject.msgId);
	$('#replay_type').val(selectedObject.type);
	showNewReplayToMessageForm(selectedObject.type);
}
 
function getSelectedObject(recordID)  {
	var returnObj = null;
	$.each(tableContent, function( index, obj ) {
		if(obj.msgId == recordID) {
			returnObj = obj;
		}
	 });
	return returnObj;
}

 function SaveNewMessage(linkURL,data) {
	 $("#submitNewBroadcast").hide();
	 $("#submitButtonWait").show();
	 $.ajax({
  	 	   type:'POST',
	       dataType: 'json',
	       url: linkURL,
	       data: data,
		   success: function(response) { 	
			   $('#newBroadcastMessageForm').trigger("reset"); 
			   $('#newReplayMessageForm').trigger("reset");
	 		   $("#newBroadcastMessage").hide();	 
	 		   $("#newReplayToMessage").hide();
	 		   loadMessengerData("loadAllMessage");
		   }, error:function() {
			   $("#submitNewBroadcast").show();
		       $("#submitButtonWaitdp").hide();
	    	   $('#submitButtonErrordp').show();	 	 	    	
	       }
	  });
 }

 
 function loadMessengerData( link ,type) {
 	var datatableColumns = [];
 	var str = $("#validateMessengerform").serialize();
    $('#loadingImage').show();
    $.ajax( {
       type: "GET",
       dataType: 'json',
       url: link,
       data: str+ "&type=" + type ,
 	   success: function(response) {
 		  //Adds checkbox as first column for each row in datatable
           datatableColumns.push({"title":"Select", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});
          	
           //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
           var headerIndex = 0;
           while(headerIndex < headers.length)
           {
        	  datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
              headerIndex++;
           }   
           getDatatable(datatableColumns, response);
            
           $.each(response, function(idx,obj) 
           {
        	   tableContent.push(obj);
           });

           if(response.length == 0)
          	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
           $('#loadingImage').hide();        },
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
       "columnDefs": [{
    	   				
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
     	              	   return '<a href="javascript:void(0)" class="selectLead" id=' + row.recordID + '>View</a>';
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
       "bSort": true,
       order: [[3, 'desc']],
       stateSave: false,
       "aDataSort":null,
       "bDestroy" : true,    
       "pageLength": 100,
       "bProcessing": true,
       "deferRender": true,
       "aoColumnDefs": [ { "sClass": "hide", "aTargets": [ 1 ] } ]
       
    });
 }
 
function showNewBroadcatMessageForm(Type) {
	
	 document.getElementById('newBroadcastMessage').style.display = "block";
	 document.getElementById("MessageType").value = Type;	
	 
}
function showNewReplayToMessageForm(msgType) {
	document.getElementById('newReplayToMessage').style.display = "block";
	if(msgType=="F")
		$('#msgHeader').text("Feedback : ");
	else
		$('#msgHeader').text("Inquiry : ");
	
}

function hideNewBroadcatMessageForm(){
	$('#newBroadcastMessageForm').trigger("reset");
	
	document.getElementById('newBroadcastMessage').style.display = "none";
}
function hideNewReplayToMessageForm(){
	document.getElementById('newReplayToMessage').style.display = "none";
}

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



