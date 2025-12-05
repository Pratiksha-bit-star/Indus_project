//Variable to store received JSON data from response
var tableContent = [];
var currentTableName = '';
var str;
var actionValue;
 function sendAction( link, action )
 { 
	actionValue = action;
	if(!$("#masterForm").valid())
	{
		form.submit();
	}
   if(action == 'update')
   {
	  if($('#recordID').val().length == 0)
	  {
		 $("#actionInfo").text('Please select a record to update');
		 return;
	  }
	  else
	  {
		 if(currentTableName=='User' && action == 'update')
		 {
		    if(isUsernameChanged())
			{
			   $("#actionInfo").text('Username cannot be changed');
			   return;
			}
		  }
	  }
   }
   if(currentTableName=='LoggedUsers') { 
	   urlLink="getLoggedUsers.htm";
   } else {
	   urlLink="updateMaster.htm";
   } 
	if (document.getElementById('MAIL_CONTENT')) {
	
		MAIL_CONTENT = 	$('#MAIL_CONTENT').val();
		str = $("#masterForm").serialize();
		str = str + "&action=" + action + "&tableName=" + currentTableName
				+ "&MAIL_CONTENT" + MAIL_CONTENT;
	}
	
	if(document.getElementById('CATEGORY'))
		{		
		 var PdfFiles = "";
		 var input = document.getElementById('PDF_URL');
		 for (var i = 0; i < input.files.length; ++i) 
		 {
			  PdfFiles =PdfFiles+input.files.item(i).name+"|";			  
		 }
		 var PageImages = "";
		 var pages = document.getElementById('PAGE_IMAGE');
		 for (var i = 0; i < pages.files.length; ++i) 
		 {
			 PageImages =PageImages+pages.files.item(i).name+"|";		
			
		 }
		SLIDER_IMAGE = 	$('#SLIDER_IMAGE').val();
		SLIDER_THUMB = 	$('#SLIDER_THUMB').val();
		str = $("#masterForm").serialize();
		str = str + "&action=" + action + "&tableName=" + currentTableName
				+ "&PDF_URL=" + PdfFiles + "&PAGE_IMAGE=" + PageImages + "&SLIDER_IMAGE=" + SLIDER_IMAGE + "&SLIDER_THUMB=" + SLIDER_THUMB;
		
		}
	else {
		
		str = $("#masterForm").serialize();
		str = str + "&action=" + action + "&tableName=" + currentTableName;
	}
	
	$.ajax({
		type : "POST",
		url : urlLink,
		data : str,
		success : function(response) {
			$("#actionInfo").show();
			$("#actionInfo").text(response);
			loadDataIntoMasterTable(link, currentTableName);
			if(link=='getUser.htm'){
				LoadUserListData();
			}	
			$('#recordID').val("");	
			var form = document.getElementById("masterForm");
			form.reset();
			$('#autoMailerEmailContentMessage').hide();
 			location.reload();
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			if (response.status == 500) {
				$("#actionInfo").text("Action cannot be performed.");
			}
		}
	});
}
 
 
 
 function sendCostAction(link,action){
	 if(!$("#excelFormm").valid())
		{
			form.submit();
		}
	 
	 if(action == 'update')
	   {
		  if($('#RECORD_ID').val().length == 0)
		  {
			 $("#actionInfo").text('Please select a record to update');
			 return;
		  }
		 /* else
		  {
			 if(currentTableName=='User' && action == 'update')
			 {
			    if(isUsernameChanged())
				{
				   $("#actionInfo").text('Username cannot be changed');
				   return;
				}
			  }
		  }*/
	   }
	 
 	str = $("#excelFormm").serialize();
 	str=str+"&action="+action+ "&tableName=" + currentTableName;
 	
 	$('#loadingImage').show();
 	$.ajax({
 		type : "POST",
 		url : link,
 		data : str,
 		success : function(response) {	
 			loadMVTDataIntoMasterTable(link, currentTableName);
 			$('#loadingImage').hide();
 			var form = document.getElementById("excelFormm");
 			form.reset();
 			location.reload();
 		},
 		error : function(response) {
 			reloadIfSessionTimeout(response);
 			if (response.status == 500) {
 				$("#actionInfo").text("Action cannot be performed.");
 			}
 		}
 	});
 }
 
 
 function loadDataIntoMasterTable( link, tableName )
 {
	 if(currentTableName=='IHP_NEWS_FOR_MARCOM'){
			storeImagesInFolder();
		}
	currentTableName = tableName;
  	var datatableColumns = [];
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
  	   success: function(response) 
  	   {
  		  $('#autoMailerPopupDivId').hide();
          if(currentTableName=='IHP_NEWS_FOR_MARCOM'){
        	datatableColumns.push({"title":"UPDATE", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});	
          } else {
        	datatableColumns.push({"title":"Select", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});
          }
          //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
          var headerIndex = 0;
          if(currentTableName=='IHP_NEWS_FOR_MARCOM'){
      		
      		while(headerIndex < headers.length)
             {
      			if(headerIndex =='18'){
      				datatableColumns.push({"title":"DELETE", "data": null, "defaultContent": '<input id=buttonDelete type=checkbox name=checkbutton />'});
      				datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
      			} else {
      				datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
      			}
                headerIndex++;
             } 
      	 } else {
     		while(headerIndex < headers.length)
            {
               datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
               headerIndex++;
            } 
     	 }
             
          genarateMasterTableView(datatableColumns, response);
           
          $.each(response, function(idx,obj) 
          {
          	tableContent.push(obj);
          });
         /* if( tableName == 'CheckupCenter') {
        	  $('table').css('width','1080px');
        	  $('#exRowTable').css('width','1080px');
          }*/
          if(response.length == 0)
         	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
            $('#loadingImage').hide();
        },
        error: function( response )
        {
        	reloadIfSessionTimeout( response );
        }
      });
   }
 
 
 function loadMVTDataIntoMasterTable( link, tableName )
 {
	/* if(currentTableName=='IHP_MT_COST_MASTER1'){
			storeImagesInFolder();
		}*/
	currentTableName = tableName;
  	var datatableColumns = [];
    $('#loadingImage').show();
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
  	   success: function(response) 
  	   {
  		  $('#autoMailerPopupDivId').hide();
          if(currentTableName=='IHP_MT_COST_MASTER1'){
        	 
        	datatableColumns.push({"title":"UPDATE", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});	
          } else {
        	datatableColumns.push({"title":"Select", "data": null, "defaultContent": '<input id=buttonUpdate type=checkbox name=checkbutton />'});
          }
          //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
          var headerIndex = 0;
          if(currentTableName=='IHP_MT_COST_MASTER1'){
      		
      		while(headerIndex < headers.length)
             { 
      			if(headerIndex =='18'){
      				datatableColumns.push({"title":"DELETE", "data": null, "defaultContent": '<input id=buttonDelete type=checkbox name=checkbutton />'});
      				datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
      			} else {
      				datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
      			}
                headerIndex++;
             } 
      	 } else {
     		while(headerIndex < headers.length)
            {
               datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
               headerIndex++;
            } 
     	 }
             
          genarateMasterTableView(datatableColumns, response);
           
          $.each(response, function(idx,obj) 
          {
          	tableContent.push(obj);
          });
         /* if( tableName == 'CheckupCenter') {
        	  $('table').css('width','1080px');
        	  $('#exRowTable').css('width','1080px');
          }*/
          if(response.length == 0)
         	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
            $('#loadingImage').hide();
        },
        error: function( response )
        {
        	reloadIfSessionTimeout( response );
        }
      });
   }
 
 
 function storeImagesInFolder()
 {
 var str2 = new FormData(document.getElementById('masterForm'));
 if(actionValue=='insert' || actionValue=='update')
 {
 $.ajax({
 	type : 'POST',
 	url : 'newsUpdateForMarcom.htm',
 	data : str2,
 	processData : false,
 	contentType :false,
 	success : function(response) {
 		$('#loadingImage').hide();
 		checkMailType('Browse');
 	},
 	error : function() {
 		$('#loadingImage').hide();
 	}
  }); 
 } else {
 	checkMailType('Browse');
 }
 }
 
 function getDSRReportData(link, tableName)
 {
	var currentTableName = tableName;
  	var datatableColumns = [];
  	var startdate = document.getElementById("startdate").value;
  	var enddate = document.getElementById("enddate").value;
  	var dept = document.getElementById("department");
	var department = dept.options[dept.selectedIndex].value;
	var subDept = document.getElementById("subDepartment");
	var subDepartment = subDept.options[subDept.selectedIndex].value;
    str = $("#masterForm").serialize();
 	str=str+"&tableName=" + currentTableName;
    $.ajax(
    {
       type: "GET",
       dataType: 'json',
       url: link,
       data : "jewellerId=" + filter+ "&locale=" +  locale,  
  	   success: function(response) 
  	   {
        },
        error: function( response )
        {
        	reloadIfSessionTimeout( response );
        }
      });
 }
 
   function genarateMasterTableView(datatableColumns, response) 
   {
	   $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
      jQuery('#exRowTable').DataTable(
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
         "autoWidth": true,
         "scrollY": 355,
         "scrollX": true,
         "data": response,
         "columns" :datatableColumns,
         order: [[2, 'asc']],
         stateSave: false,
         "aDataSort":null,
         "bDestroy" : true,
         "pageLength": 100,
         "bProcessing": true,
         "deferRender": true,
         "aoColumnDefs": [ { "sClass": "hide", "aTargets": [ 1 ] } ]
      });          
   }
   
   $(document).on('click', '#buttonUpdate', function(){
	 	
	 //remove error class after checked record
	   $("label.error").hide();
	   $(".error").removeClass("error");
       $('#autoMailerPopupDivId').show();  
       $("[name="+$(this).prop('name')+"]").prop("checked", false);
 		 $(this).prop("checked", true);		
 			 
 		 var ID = '';
 		 $('#exRowTable tbody tr input:checked').each(function(i,element){
 			 
 		 var el = $(element);	
 		 ID = el.parent().siblings(':eq(0)').html(); 		
 		 }); 		
 		 var selectedObject = getObject(ID);
 		 setObjectOnForm(selectedObject);
 		 $('#recordID').val(ID);
 		 if(currentTableName=='IHP_MT_COST_MASTER1'){
 		 		$('#RECORD_ID').val(ID);
 		 	}
 		 $('#actionInfo').empty();
     });   
   $(document).on('click', '#buttonDelete', function(){
       $('#autoMailerPopupDivId').show();
       $("[name="+$(this).prop('name')+"]").prop("checked", false);
 		 $(this).prop("checked", true);		
 			 
 		 var ID = '';
 		 $('#exRowTable tbody tr input:checked').each(function(i,element){
 			 
 		 var el = $(element);	
 		 ID = el.parent().siblings(':eq(19)').html(); 	
 		 }); 
 		 $.ajax({
 			type : "POST",
 			url : "DeleteNewsRecord.htm",
 			data : "recordId= "+ID,
 			success : function(response) {
 			  alert("Record successfully deleted!");
 			  loadDataIntoMasterTable('getNewsUpdate.htm', 'IHP_NEWS_FOR_MARCOM');	
 			},
 			error : function(response) {
 				reloadIfSessionTimeout(response);
 				if (response.status == 500) {
 					$("#actionInfo").text("Action cannot be performed.");
 				}
 			}
 		});
 	
     }); 
   
   function getObject( recordID )
   {
  	 var returnObj = null;
  	 
  	if(currentTableName == 'User') {
  		 $.each(tableContent, function( index, obj ) {
  			 
  			if(obj.record_id == recordID)
  			{
  			  returnObj = obj;
  			}
  		 });	   
  		}
  	else if(currentTableName == 'LoggedUsers') {
		 $.each(tableContent, function( index, obj ) {
			if(obj.prin.username == recordID)
			{
			  returnObj = obj;
			}
		 });	   
	} else if((currentTableName == 'ProductMaster')||(currentTableName == 'TEMPLATE_MAILER')) {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID == recordID) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'CheckupCenter') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.slNo == recordID) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'eventMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.event_id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'videoConsoleMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.Video_Id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'indusOfferMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.offer_Id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
    /* else if(currentTableName == 'seminorTrainingMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.Video_Id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}*/
      	
     else if(currentTableName == 'PhcActivityMaster') {
    	
		 $.each(tableContent, function( index, obj ) {
				if(obj.activity_type_id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'PhcGroupLocationMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.record_id ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'MetaTagMaster') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'BILLDESK_EMI_BANK') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
     else if(currentTableName == 'IHP_NEWS_FOR_MARCOM') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID ==recordID ) {
				  returnObj = obj;
				}
			 });	   
	
	}
    else if(currentTableName == 'corporateproducts') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID == recordID ) {
					 returnObj = obj;
				}
			 });	   
	
	} else if(currentTableName == 'IHP_MT_COST_MASTER1') {
		 $.each(tableContent, function( index, obj ) {
			
				if(obj.RECORD_ID == recordID ) {
					 returnObj = obj;
					
				}
			 });	   
	
	} else if(currentTableName == 'IHP_LEAD_PRIORITY') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID == recordID ) {
					 returnObj = obj;
					
				}
			 });	   
	
	}
	else if(currentTableName == 'IHP_EMP_DSR_MST') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.RECORD_ID == recordID ) {
				  returnObj = obj;
				}
			 });	   
	}
	else if(currentTableName == 'IHP_EMP_SPRINT_MST') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.RECORD_ID == recordID ) {
				  returnObj = obj;
				}
			 });	   
	}
	else if(currentTableName == 'IHP_EMP_SPRINT_SCHEDULAR') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.RECORD_ID == recordID ) {
				  returnObj = obj;
				}
			 });	   
	}
	else if(currentTableName == 'IHP_EMP_DSR_USER_MAP') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID == recordID ) {
				  returnObj = obj;
				}
			 });	   
	}
	else if(currentTableName == 'IHP_EMP_DSR_PROJECT_MST') {
		 $.each(tableContent, function( index, obj ) {
				if(obj.recordID == recordID ) {
				  returnObj = obj;
				}
			 });	   
	}
  	else{
  	 $.each(tableContent, function( index, obj ) {
  		if(obj.recordid == recordID)
  		{
  		  returnObj = obj;
  		}
  	 });}
  	
  	 return returnObj;
   }
   
 function setObjectOnForm( selectedObject )
 {
	 
	if(currentTableName == 'SourceThrough')
	{
		setSourceThrough(selectedObject);	   
	}
	else if(currentTableName == 'Source')
	{
		setSource(selectedObject);
	}
	else if(currentTableName == 'SubStatus')
	{
		setSubStatus(selectedObject);
	}
	else if(currentTableName == 'Reason')
	{
		setReason(selectedObject);		
	}
	else if(currentTableName == 'JoiningType')
	{
	    setJoiningType(selectedObject);		
	}
	else if(currentTableName == 'User')
	{
		setUser(selectedObject);		
	}
	else if(currentTableName == 'LoggedUsers')
	{
		setLoggedUsers(selectedObject);		
	}	
	else if(currentTableName == 'City')
	{
		setCity(selectedObject);
	}
    else if(currentTableName == 'UrlGroups')
	{
		setUrlGroup(selectedObject);
	}	
	else if(currentTableName == 'UserUrlGroupMaps')
	{
		setUserUrlMaps(selectedObject);
	}	
	else if(currentTableName == 'UserProcessGroups')
	{
		setUserProcessGroups(selectedObject);
	}
	else if(currentTableName == 'URLGroupHome')
	{
		setURLGroupHome(selectedObject);
	}
	else if(currentTableName == 'Department')
	{
		setDepartment(selectedObject);
	}
	else if(currentTableName == 'PromocodeEvents')
	{
		setPromoEvents(selectedObject);
	}
	else if(currentTableName == 'PromocodeDetails')
	{
		setPromoDetails(selectedObject);
	}
	else if(currentTableName == 'ProductEventPromo')
	{
		setProdEventPromo(selectedObject);
	}
	else if(currentTableName == 'Holidays')
	{
		setHolidays(selectedObject);
		
	} else if(currentTableName == 'ProductMaster') {
		
		setProductMaster(selectedObject);
	
	}
	else if(currentTableName=='IHP_MSWIPE_FOLLOWUPMASTER')
   {
	   setFollowups(selectedObject);
	}
	else if(currentTableName == 'mswipeRunner') 
	{
      setMswipeRunner(selectedObject);
   } 
	else if(currentTableName == 'mswipeProducts')
   {
      setMswipeProduct(selectedObject);
   } 
	else if(currentTableName == 'PhcFollowupsMaster') 
   {
		setPhcFollowupsMaster(selectedObject);
   }
   else if(currentTableName == 'FollowupTypeMaster') 
   {
	   setFollowupTypeMaster(selectedObject);
   }
	else if(currentTableName == 'CheckupCenter') 
   {
		setCheckupCenterMaster(selectedObject);
   }
	else if(currentTableName=='eventMaster')
	{
		 setMaEvent(selectedObject);
	}
	else if(currentTableName=='videoConsoleMaster')
	{
		 setvideoConsoleMaster(selectedObject);
	}
	else if(currentTableName=='IHP_EMP_DSR_MST')
		{
		setEmployeeDSRMaster(selectedObject);
		}
	else if(currentTableName=='IHP_EMP_SPRINT_MST')
	 {
		setEmployeeSprintMaster(selectedObject);
	 }
	else if(currentTableName=='IHP_EMP_SPRINT_SCHEDULAR')
	 {
		setEmployeeSprintSchedular(selectedObject);
	 }
	else if(currentTableName=='IHP_EMP_DSR_USER_MAP')
	{
		setEmployeeUserMapping(selectedObject);
	}
	else if(currentTableName=='IHP_EMP_DSR_PROJECT_MST')
	{
		setEmployeeSuperProjectAndProject(selectedObject);
	}
	else if(currentTableName=='indusOfferMaster')
	{
		 setindusOfferMaster(selectedObject);
	}
	else if(currentTableName=='PhcActivityMaster')
	{
		 setPhcActivityMaster(selectedObject);
	}
	else if(currentTableName=='PhcGroupLocationMaster')
	{
		 setPhcGroupLocationMaster(selectedObject);
	} else if(currentTableName == 'TEMPLATE_MAILER')
	{
		setAutoMailer(selectedObject);
	}
	else if(currentTableName == 'MetaTagMaster')
	{
	    setMetaTag(selectedObject);
	}
	else if(currentTableName == 'BILLDESK_EMI_BANK')
	{
	    setBilldeskEmi(selectedObject);
	}
	else if(currentTableName == 'IHP_NEWS_FOR_MARCOM')
	{
	    setNewsForMarcom(selectedObject);
	}
	else if(currentTableName == 'IHP_STATUSENQUIRY')
	{
		setStatusEnquiry(selectedObject);
	}
	else if(currentTableName == 'corporateproducts')
	{
	    setCorporateProducts(selectedObject);
	}
	else if(currentTableName == 'IHP_MT_COST_MASTER1')
	{
	    setCostProcedureDetail(selectedObject);
	}
	else if(currentTableName == 'IHP_LEAD_PRIORITY')
	{
		setleadPriorityStatus(selectedObject);
	}else if(currentTableName == 'IHP_RELATION_MASTER')
	{
		setRelationMaster(selectedObject);
	}
  	else if(currentTableName == 'IHP_TEST_LEAD_CONTACTNO')
	{
		setAutomationMobileNo(selectedObject);
	}
 }

 function setLoggedUsers( selectedObject )
 {
	 $('#sess').val(selectedObject.sess);
 }
 
 function setSourceThrough( selectedObject )
 {
    $('#sourceThrough').val(selectedObject.sourceth);
  	if(selectedObject.enabled == true)
  	{
  	  $("#enabled").val("1");
  	}
  	else
	{
	   $("#enabled").val("0");
  	}
  	
  	if($('#department'))
    {
  		$('#department').val(selectedObject.department);
  	}
 }
 
 function setPhcFollowupsMaster(selectedObject) 
 {
	$('#followup_desc').val(selectedObject.followup_desc);
	$('#followup_code').val(selectedObject.followup_code);
	if(selectedObject.enable)
	{
	   $("#enable").val("1");
	}
	else
	{
	   $("#enable").val("0");	 
	}
 }
 
 function setFollowupTypeMaster(selectedObject) 
 {
	$('#followup_desc').val(selectedObject.followup_desc);
	$('#followup_code').val(selectedObject.followup_code);
	if(selectedObject.enable)
	{
	   $("#enable").val("1");
	}
	else
	{
	   $("#enable").val("0");	 
	}
 }
 
 function setEmployeeUserMapping(selectedObject) 
 {
	$('#recordID').val(selectedObject.recordID); 
   $('#DEPARTMENT').val(selectedObject.DEPARTMENT);
   $('#SUB_DEPARTMENT').val(selectedObject.SUB_DEPARTMENT);
   $('#USERNAME').val(selectedObject.USERNAME);
   $('#DEPTCOMBINATION').val(selectedObject.DEPTCOMBINATION);
   $('#UPDATED_BY').val(selectedObject.UPDATED_BY);
   if(selectedObject.ENABLE == true)
   {
      $("#ENABLE").val("1");
   }
   else
   {
      $("#ENABLE").val("0");  
   }
 }
 
 function setEmployeeSuperProjectAndProject(selectedObject) 
 {
   $('#recordID').val(selectedObject.recordID); 
   $('#SUPER_PROJECT').val(selectedObject.SUPER_PROJECT);
   $('#PROJECT').val(selectedObject.PROJECT);
   $('#PROJECT_TYPE').val(selectedObject.PROJECT_TYPE);
   $('#DEPARTMENT').val(selectedObject.DEPARTMENT);
   $('#SUB_DEPARTMENT').val(selectedObject.SUB_DEPARTMENT);
   $('#UPDATED_BY').val(selectedObject.UPDATED_BY);
   if(selectedObject.ENABLE == true)
   {
      $("#ENABLE").val("1");
   }
   else
   {
      $("#ENABLE").val("0");  
   }
 }

 
 function setSource( selectedObject )
 {
  	$('#source').val(selectedObject.sources);
	 
  	if(selectedObject.enable == true)
  	{
  	   $("#enabled").val("1");
  	}
  	else
  	{
  	   $("#enabled").val("0");
  	}
  	
  	if($('#department'))
    {
  		$('#department').val(selectedObject.department);
  	}
 }
 function setSubStatus( selectedObject ) 
 {
	$('#substatus').val(selectedObject.substatus);
	if(selectedObject.enabled == true)
	{
	   $("#enabled").val("1");
	}
	else
	{
	   $("#enabled").val("0");	 
	}
	 
	if($('#department'))
	{
	   $('#department').val(selectedObject.department);
	}	 
 }
 
 function setUrlGroup( selectedObject ) 
 {
	 $('#urlmapping').val(selectedObject.urlString);
	 if(selectedObject.enabled == true)
	{
		 $("#enabled").val("1");
	}
	 else
	 {
		 $("#enabled").val("0");	 
	 }
	 
	 $('#urlgroup').val(selectedObject.urlGroup); 
 }
 
 function setUserProcessGroups( selectedObject ) 
 {
	 $('#username').val(selectedObject.userName);
	 if(selectedObject.enabled == true)
	{
		 $("#enabled").val("1");
	}
	 else
	 {
		 $("#enabled").val("0");	 
	 }
	 
	 $('#processgroup').val(selectedObject.userGroupDesc);
 }
 
 function setUserUrlMaps( selectedObject ) 
 {
	 $('#usergroup').val(selectedObject.userGroup);
	 if(selectedObject.enabled == true)
	{
		 $("#enabled").val("1");
	}
	 else
	 {
		 $("#enabled").val("0");	 
	 }
	 
	 $('#urlgroup').val(selectedObject.urlGroup);
	 
	 
 }
 
 function setHolidays(selectedObject) 
 {
	// var holidayDate =  '26-01-2014';
	 //alert(selectedObject.holiday);
	 jQuery('#datepicker7').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.holiday));
	//$('#holiday').val(holidayDate);
   // $('#category').val(selectedObject.state);
 
  	if(selectedObject.enable == true)
  	{
  	   $("#enabled").val("1");
  	}
  	else
  	{
  	   $("#enabled").val("0");
  	}
  	
	if($('#holiday_occasion'))
	{
	   $('#holiday_occasion').val(selectedObject.holiday_occasion);
	}
 }
 function setCity(selectedObject) 
 {
	 $('#city').val(selectedObject.city);
	 $('#state').val(selectedObject.state);
	 $('#country').val(selectedObject.country);
	 if(selectedObject.enable == true)
	 {
		 $("#enabled").val("1");
	 }
	 else
	 {
		 $("#enabled").val("0");
	 }
	 
	 if($('#department'))
	 {
		 $('#department').val(selectedObject.department);
	 }
 }
 
 // followup
 
 
 function setFollowups(selectedObject) 
 {	
     $('#tcode').val(selectedObject.templatecode);
     $('#description').val(selectedObject.description);
     if(selectedObject.enable == true)
     {
	 $("#enabled").val("1");
     }
     else
     {
	 $("#enabled").val("0");
     }	 
     $('#scode').val(selectedObject.sms_template);
 }
 
 function setReason(selectedObject) 
 {
	$('#reason').val(selectedObject.reason);
	$('#validity').val(selectedObject.validity);

  	if(selectedObject.enable == true)
  	{
  	   $("#enabled").val("1");
  	}
  	else
  	{
  	   $("#enabled").val("0");
  	}
	if($('#department'))
	{
	   $('#department').val(selectedObject.department);
	}
 }
 
 function setJoiningType(selectedObject) 
 {
	$('#joiningCode').val(selectedObject.joiningCode);
	$('#joiningType').val(selectedObject.joiningType);
	$('#displayName').val(selectedObject.displayName);
	$('#displayedCurrency').val(selectedObject.displayedCurrency);
 
  	if(selectedObject.enable == true)
  	{
  	   $("#enable").val("1");
  	}
  	else
  	{
  	   $("#enable").val("0");
  	}
 }
 
 function setMswipeProduct(selectedObject) 
 {
	$('#sale_type').val(selectedObject.sale_type);
	$('#product_type').val(selectedObject.product_type);
	$('#product_name').val(selectedObject.product_name);
	$('#product_prise').val(selectedObject.product_prise);
	if(selectedObject.enabel == true)
	{
	   $("#enabel").val("1");
	}
	else
	{
	   $("#enabel").val("0");	 
	}
 }
 
 function setPromoEvents(selectedObject) 
 {
	$('#event_code').val(selectedObject.eventcode);
	$('#event_name').val(selectedObject.eventname);
	$('#event_description').val(selectedObject.eventdescription);
 }
 function setCheckupCenterMaster(selectedObject)
 {
	 $('#cc_number').val(selectedObject.cc_number);
	 $('#center_code').val(selectedObject.centerCode);
	 $('#longitude').val(selectedObject.cc_longitude);
	 $('#latitude').val(selectedObject.cc_latitude);
	 $('#hospital_name').val(selectedObject.hospital_name);
	 $('#url').val(selectedObject.url);
	 $('#hospital_address').val(selectedObject.hospitial_address);
	 $('#city').val(selectedObject.city);
	 $('#state').val(selectedObject.state);
	 $('#services').val(selectedObject.services);
	 $('#cc_name').val(selectedObject.cc_name);
	 $('#cc_email').val(selectedObject.cc_email);
	 $('#hospital_image').val(selectedObject.hospital_image);
	 $('#hospital_Desc').val(selectedObject.hospital_desc);
	 $('#country').val(selectedObject.country);
	 $('#product_idfr').val(selectedObject.product_idfr);
	 $('#product_code').val(selectedObject.product_code);
	 $('#domain').val(selectedObject.domain);
	if(selectedObject.enabled) {
		 $('#enabled').val("1");
	 } else {
		 $('#enabled').val("0");
	 }
}
 function setMaEvent(selectedObject)
 {
	if(selectedObject.event_type =="Target")
  	 {
  		$("#event_type").val("1");
  	 }
  	 else if(selectedObject.event_type =="Event")
  	 {
  		 $("#event_type").val("0");
  	 }
	
	 $('#event_name').val(selectedObject.event_name);
	 $('#image_url').val(selectedObject.image_url);
	 $('#image_redirection_url').val(selectedObject.image_redirection_url);
	 if(selectedObject.enabled)
		 $("#enabled").val("1");
	 else
		 $("#enabled").val("0");
 }
 
 function setvideoConsoleMaster(selectedObject)
 {
	 $('#Video_Url').val(selectedObject.Video_Url);
	 $('#Video_Speaker').val(selectedObject.Video_Speaker);
	 $('#video_Title').val(selectedObject.video_Title);
	 jQuery('#Video_Date').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.Video_Date));
	 var len = selectedObject.Curr_Level.length;
	 for(var i = 0; i < len; i++) {
		 if(selectedObject.Curr_Level=='0')
			 {
			 document.getElementById("one").checked = true;
			 document.getElementById("two").checked = true;
			 document.getElementById("three").checked = true;
			 document.getElementById("four").checked = true;
			 document.getElementById("five").checked = true;
			 document.getElementById("six").checked = true;
			 document.getElementById("seven").checked = true;
			 document.getElementById("eight").checked = true;
			 document.getElementById("nine").checked = true;
			 document.getElementById("ten").checked = true;
			 document.getElementById("eleven").checked = true;
			 document.getElementById("tweleve").checked = true;
			 document.getElementById("thirteen").checked = true;
			 document.getElementById("all").checked = true;
			 
			 document.getElementById("one").disabled = true;
			 document.getElementById("two").disabled = true;
			 document.getElementById("three").disabled = true;
			 document.getElementById("four").disabled = true;
			 document.getElementById("five").disabled = true;
			 document.getElementById("six").disabled = true;
			 document.getElementById("seven").disabled = true;
			 document.getElementById("eight").disabled = true;
			 document.getElementById("nine").disabled = true;
			 document.getElementById("ten").disabled = true;
			 document.getElementById("eleven").disabled = true;
			 document.getElementById("tweleve").disabled = true;
			 document.getElementById("thirteen").disabled = true;
			 }
		 var str_array = selectedObject.Curr_Level.split(',');
		   if(str_array[i]=='1')
		    {
			document.getElementById("one").checked = true;
			}
		   if(str_array[i]=='2')
		   {
		   document.getElementById("two").checked = true;
		   }
		   if(str_array[i]=='3')
		   {
		   document.getElementById("three").checked = true;
		   }
		   if(str_array[i]=='4')
		   {
		   document.getElementById("four").checked = true;
		   }
		   if(str_array[i]=='5')
		   {
		   document.getElementById("five").checked = true;
		   }
		   if(str_array[i]=='6')
		   {
		   document.getElementById("six").checked = true;
		   }
		   if(str_array[i]=='7')
		   {
		   document.getElementById("seven").checked = true;
		   }
		   if(str_array[i]=='8')
		   {
		   document.getElementById("eight").checked = true;
		   }
		   if(str_array[i]=='9')
		   {
		   document.getElementById("nine").checked = true;
		   }
		   if(str_array[i]=='10')
		   {
		   document.getElementById("ten").checked = true;
		   }
		   if(str_array[i]=='11')
		   {
		   document.getElementById("eleven").checked = true;
		   }
		   if(str_array[i]=='12')
		   {
		   document.getElementById("tweleve").checked = true;
		   }
		   if(str_array[i]=='13')
		   {
		   document.getElementById("thirteen").checked = true;
		   }
		   if(str_array[i]=='All')
		   {
		   document.getElementById("all").checked = true;
		   }
		}
	 if(selectedObject.Enabled == true){
	  	   $("#Enabled").val("1");}
	  	else{
	  	   $("#Enabled").val("0");}
 }
 function setindusOfferMaster(selectedObject)
 {
	 $('#Small_Description').val(selectedObject.Small_Description);
	 jQuery('#datepicker').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.First_Start_Date)); 
	  jQuery('#datepicker0').datepicker({dateFormat: 'd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.First_End_Date)); 
	 
 }
 function setPhcActivityMaster(selectedObject)
 {
	 $('#activitytypedesc').val(selectedObject.activitytypedesc);
	 if(selectedObject.enabled)
	 {
		  $("#enabled").val("1");
	 }
	 else
	 {
		  $("#enabled").val("0");	 
	 }
 }
 function setPhcGroupLocationMaster(selectedObject){
	if(selectedObject.enable)
		 $("#enable").val("1");
	 else
		 $("#enable").val("0");
	 $('#group_loc_name').val(selectedObject.group_location_name);
	 $('#EMP_USERNAME').val(selectedObject.phcUserName);
}
 
 function setPromoDetails(selectedObject) 
 {
	$('#event_code').val(selectedObject.eventcode);
	$('#promo_code').val(selectedObject.promocode);
	$('#type').val(selectedObject.type);
	$('#used_before').val(selectedObject.usedbefore);
	$('#discount').val(selectedObject.discount);
	$('#status').val(selectedObject.status);
	$('#usage_count').val(selectedObject.usagecount);
	$('#special_promo').val(selectedObject.specialpromo);
	$('#datepicker01').val(selectedObject.fromdateStr);
	$('#datepicker02').val(selectedObject.todateStr);
 }
 
 function setProdEventPromo(selectedObject) 
 {
	$('#event_code').val(selectedObject.eventcode);
	$('#product_code').val(selectedObject.productcode);
	$('#disc_type').val(selectedObject.disctype);
	$('#discount').val(selectedObject.discount);
	$('#scheme_no').val(selectedObject.schemeno);
	$('#scheme_sr_no').val(selectedObject.schemesrno);
	$('#applicable_paymodes').val(selectedObject.applicable_paymodes);
 }
 
 function setProductMaster(selectedObject) {
	 $('#product_code').val(selectedObject.product_code);
	 $('#product_name').val(selectedObject.product_name);
	 $('#product_short_code').val(selectedObject.product_short_code);
	 $('#product_type').val(selectedObject.product_type);
	 $('#product_desc').val(selectedObject.product_desc);
	 $('#product_tests').val(selectedObject.product_tests);
	 $('#product_off_Price').val(selectedObject.product_off_Price);
	 $('#product_MRP').val(selectedObject.product_MRP);
	 $('#produst_status').val(selectedObject.produst_status);
	 $('#dollar_price').val(selectedObject.dollar_price);
	 if(selectedObject.visibility_flag == 0){
		 $('#visibility_flag').val(0);
	 } else  if(selectedObject.visibility_flag == 1){
		 $('#visibility_flag').val(1);
	 }
	 $('#thumbnaimage_path').val(selectedObject.thumbnaimage_path);
	 $('#view_details_link').val(selectedObject.view_details_link);
	 $('#AED_price').val(selectedObject.AED_price);
	 if(selectedObject.product_sale_start_date != null){
		$('#datepickerBlank').datepicker({dateFormat: 'dd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.product_sale_start_date));
	 } else {
		$('#datepickerBlank').val("");
	 }
	 if(selectedObject.product_sale_end_date != null){
	 	$('#datepickerBlank1').datepicker({dateFormat: 'dd-mm-yy', minDate: 0}).datepicker('setDate', new Date(selectedObject.product_sale_end_date));
	 } else {
		 $('#datepickerBlank1').val("");
	 }
 }
 
 
 function setUser(selectedObject) 
 {
	 
	 $('#firstname').val(selectedObject.emp_firstname);
	 $('#designation').val(selectedObject.designation);
	 $('#department').val(selectedObject.department);
	 $('#phno').val(selectedObject.phno);
	 $('#email').val(selectedObject.emailid);
	 $('#datepicker').val(selectedObject.dob);
	
	 $('#datepicker0').val(selectedObject.doj);
	 
	 $('#role').val(selectedObject.role);
	 $('#username').val(selectedObject.username);
	 $('#usernametemp').val(selectedObject.username);
	 $('#password').val(selectedObject.password);
	 $('#enabled').val(selectedObject.enabled);
	 $('#parentid').val(selectedObject.parentid);
	 $('#empid').val(selectedObject.empid);
	 
  	if(selectedObject.enabled == true)
  	{
  		
  	   $("#enabled").val("1");
  	}
  	else
  	{
  	   $("#enabled").val("0");
  	}
 }
 
 function isUsernameChanged()
 {
	 return $('#username').val() != $('#usernametemp').val();
 }
 
 function setURLGroupHome( selectedObject ) 
 {
	 $('#urlgroup').val(selectedObject.urlGroup);
	 $('#url').val(selectedObject.homeURL);
	 $('#preference').val(selectedObject.preference);
	 if(selectedObject.enabled == true)
	{
		 $("#enabled").val("1");
	}
	 else
	 {
		 $("#enabled").val("0");	 
	 }
 }
 
 function setDepartment(selectedObject) 
 {
   $('#department').val(selectedObject.dept);
   if(selectedObject.status == true)
   {
      $("#enabled").val("1");
   }
   else
   {
      $("#enabled").val("0");  
   }
 }
 function setMetaTag(selectedObject) 
 {
        $('#recordID').val(selectedObject.recordID);
		$('#page_url').val(selectedObject.page_url);
		$('#canonical_url').val(selectedObject.canonical_url);
		$('#twitter_card').val(selectedObject.twitter_card);
		$('#twitter_data1').val(selectedObject.twitter_data1);
		$('#twitter_label1').val(selectedObject.twitter_label1);
		$('#facebook_image').val(selectedObject.facebook_image);
		$('#page_type').val(selectedObject.page_type);
		$('#og_type').val(selectedObject.og_type);
		$('#images').val(selectedObject.images);
		$('#meta_title').val(selectedObject.meta_title);
		$('#meta_desc').val(selectedObject.meta_desc);
		$('#meta_keywords').val(selectedObject.meta_keywords);
		if (selectedObject.enable) {
			$("#enable").val("1");
		} else {
			$("#enable").val("0");
		}
		
		if (selectedObject.country == "IND") {
			$("#IND").attr('checked', 'checked');
		} else {
			$("#UAE").attr('checked', 'checked');
		}
 }
 function setAutoMailer(selectedObject) 
 {
	 $('#recordID').val(selectedObject.recordID);
		$('#MAIL_TYPE').val(selectedObject.MAIL_TYPE);
		$('#MAIL_SUB_TYPE').val(selectedObject.MAIL_SUB_TYPE);
		$('#MAIL_SUBJECT').val(selectedObject.MAIL_SUBJECT);
		jQuery('#datepicker01').datepicker({
			dateFormat : 'dd-mm-yyyy',
			minDate : 0
		}).datepicker('setDate', new Date(selectedObject.START_DATE));
		jQuery('#datepicker02').datepicker({
			dateFormat : 'dd-mm-yyyy',
			minDate : 0
		}).datepicker('setDate', new Date(selectedObject.END_DATE));
		if (selectedObject.ENABLED == true) {
			$("#ENABLED").val("1");
		} else {
			$("#ENABLED").val("0");
		}
		$('#MAIL_CONTENT').val(selectedObject.MAIL_CONTENT);
	    
 }
 function setNewsForMarcom(selectedObject)
 { 
     checkMailType('Update');
	 $('#recordID').val(selectedObject.recordID);
		$('#HEADER_NAME').val(selectedObject.TITLE);
		$('#SHORT_DESC').val(selectedObject.SMALL_DESCRIPTION);
		$('#LONG_DESC').val(selectedObject.DETAIL_DESCRIPTION);
		jQuery('#datepicker01').datepicker({
			dateFormat : 'dd-mm-yyyy',
			minDate : 0
		}).datepicker('setDate', new Date(selectedObject.CREATE_DATE));
		jQuery('#datepicker02').datepicker({
			dateFormat : 'dd-mm-yyyy',
			minDate : 0
		}).datepicker('setDate', new Date(selectedObject.PRIORITY));
		if (selectedObject.ENABLED == true) {
			$("#ENABLED").val("1");
		} else {
			$("#ENABLED").val("0");
		}
		$('#URL').val(selectedObject.URL); 
		$('#PUBLISHER').val(selectedObject.PUBLISHER); 
		$('#PUBLISHER_TABLE').val(selectedObject.PUBLISHER_TABLE); 
		$('#meta_title').val(selectedObject.meta_title); 
		$('#meta_desc').val(selectedObject.meta_desc); 
		$('#meta_keywords').val(selectedObject.meta_keywords); 
		$('#DOMAIN').val(selectedObject.DOMAIN); 
		$('#CATEGORY').val(selectedObject.CATEGORY);
 }

 
 function setMswipeRunner(selectedObject)
 {
    $('#name').val(selectedObject.name);
    $('#runnerID').val(selectedObject.runnerID);
    $('#location').val(selectedObject.location);
    $('#empID').val(selectedObject.empID);
    if(selectedObject.enabled == true)
    {
        $("#enabled").val("1");
    }
    else
    {
       $("#enabled").val("0");    
    }
 }
 function setBilldeskEmi(selectedObject) 
 {
        $('#recordID').val(selectedObject.recordID);
		$('#EMI_BANKNAME').val(selectedObject.EMI_BANKNAME);
		$('#EMI_MONTH').val(selectedObject.EMI_MONTH);
		$('#STATUS').val(selectedObject.STATUS);
		$('#EMI_INT').val(selectedObject.EMI_INT);
		$('#EMI_INT_BK').val(selectedObject.EMI_INT_BK);
 }
 function setCorporateProducts(selectedObject) 
 {
 	  $('#corpo_product_name').val(selectedObject.corpo_product_name);
 	  	if(selectedObject.enabled == true)
 	  	{
 	  	  $("#enabled").val("1");
 	  	}
 	  	else
 		{
 		   $("#enabled").val("0");
 	  	}
 	   $('#status').val(selectedObject.status);
 	  	
 }
 
 function setCostProcedureDetail(selectedObject) 
 {
 	  $('#TREATMENT').val(selectedObject.TREATMENT);
 	 $('#PROCEDURE_URL').val(selectedObject.PROCEDURE_URL);
 	 $('#PROCEDURE_DETAILS').val(selectedObject.PROCEDURE_DETAILS);
 	 $('#PRIORITY').val(selectedObject.PRIORITY);
 	 $('#ENABLE').val(selectedObject.ENABLE);
 	 $('#DEPARTMENT').val(selectedObject.DEPARTMENT);
 	 $('#SHORT_PROCE_DESC').val(selectedObject.SHORT_PROCE_DESC);
 	  	
 }
 function setleadPriorityStatus(selectedObject) 
 {
	 $('#recordID').val(selectedObject.recordID);
	$('#keyword_priority').val(selectedObject.keywordpriority);
	$('#keyword_details').val(selectedObject.keyworddetails);
	$('#keyword_status').val(selectedObject.keywordstatus);
	
 }
 function setRelationMaster( selectedObject )
 {
    $('#relation').val(selectedObject.relation);
  	if(selectedObject.enabled == true)
  	{
  	  $("#enabled").val("1");
  	}
  	else
 	{
 	   $("#enabled").val("0");
  	}
  	if($('#department'))
    {
  		$('#department').val(selectedObject.department);
  	}
 }
 function setAutomationMobileNo(selectedObject) 
 {
   $('#contactno').val(selectedObject.contactno);
   if(selectedObject.enable == true)
   {
      $("#enabled").val("1");
   }
   else
   {
      $("#enabled").val("0");  
   }
 }
 
$(document).ready(function()
    {
	 $( "#LMS" ).removeClass( "active" );
	 $( "#masters" ).addClass( "active" );
	 $( "#Quick_Leads" ).removeClass( "active" );
	 $( "#Offline_Leads" ).removeClass( "active" );
	 $( "#Transation_Report" ).removeClass( "active" );
	 $(document).keypress(function(e) {
		 $("#actionInfo").hide();
	 });
    });


function LoadUserListData() {
	$.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getUserListData.htm",
	     success: function(response)
	     {
	        var str = "";
	    	for(var i = 0; i<response.length; i++){
	    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
	    	}
	    	$('#parentid').html(str);
		 },
	     error: function(response)
	     {
	   
	     }
   });
}

function PHCUserListData() {
	$.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getPhcGroupLocationPhcUsers.htm",
	     success: function(response)
	     {
	        var str = "";
	    	for(var i = 0; i<response.length; i++){
	    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
	    	}
	    	$('#EMP_USERNAME').html(str);
		 },
	     error: function(response)
	     {
	   
	     }
   });
}

function setStatusEnquiry(selectedObject)
{
   $('#recordID').val(selectedObject.recordID);
   $('#status').val(selectedObject.status);
   $('#department').val(selectedObject.department);
   $('#percentage').val(selectedObject.percentage);
   $('#code').val(selectedObject.code);
   if(selectedObject.enable == true)
   {
       $("#enabled").val("1");
   }
   else
   {
      $("#enabled").val("0");    
   }
}

function getSemDatatable(datatableColumns, response) {
    $('#tableContainer')
        .empty()
        .append(
            '<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
    var table = jQuery('#exRowTable')
        .DataTable({
            "columnDefs": [{
                    "data": null,
                    "defaultContent": "N/A",
                    "targets": "_all"
                },
                {
                    "targets": 0,
                    "render": function(data, type, row) {
                        if (row.Sm_Seminar_Id) {
                            return '<a href="javascript:void(0)" class="selectLead" id=' +
                                row.Sm_Seminar_Id +
                                '><input type=radio name=checkbutton onclick="showPopup('+row.Sm_Seminar_Id+');"></a>';
                        }
                    }
                }, {
                    "targets": 1,
                    "render": function(data, type, row) {
                        if (row.Sm_Seminar_Id) {
                            return '<a href="javascript:void(0)" class="assignLead" id=' +
                                row.Sm_Seminar_Id +
                                '><input type=checkbox name=checkbuttons id=checkbuttons /></a>';
                        }
                    },
                    "visible": false
                }
            ],
            paging: true,
            responsive: false,
            "autoWidth": false,
            "scrollY": 500,
            "scrollX": true,
            "data": response,
            "columns": datatableColumns,
            "bSort": true,
            order: [
                [2, 'desc']
            ],
            stateSave: false,
            "bDestroy": true,
            "pageLength": 100,
            "bProcessing": true,
            "deferRender": true
        });
}

function showPopup(Sm_Seminar_Id)
{
	var viewContent = "";
	viewContent = '<div class="modal-dialog"  style="width:1000px;">'+
		'<div  class="modal-content">'+
		  '<div class="modal-header">'+
			'<button type="button" class="close" data-dismiss="modal" aria-label="Close" onclick="closeSemPopup();" ><span aria-hidden="true">&times;</span></button>'+
			'<h4 class="modal-title">CD Members Detail:</h4>'+
		  '</div>'+
		  '<div class="modal-body">'+
				'<div class="row">'+			
				'<div class="col-md-12">'+
					
				'</div>'+
				'</div>'+
				'<table  id="tblId">'+
				'</table>'+
		  '</div>'+
		'</div>'+
'</div>';
	    $.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getSponsorList.htm",
	     data: { Sm_Seminar_Id: Sm_Seminar_Id},
	     success: function(data)
	     {
	    	 if(data==null)
    		 {
    		 alert("No Details Found...!");
    		 $('#myModalSeminar').empty();
    		 document.getElementById("myModalSeminar").style.display="none"; 
    		 }
	    	 else{
	    	var tableContent = '<table class="CSSTableGenerator" align="center" width="100%">'+
	    	'<tr>'+
	    	   '<td>Slip No.</td>'+
	    	   '<td>Guest FirstName</td>'+
	    	   '<td>Guest MidName</td>'+
	    	   '<td>Guest LastName</td>'+
	    	   '<td>Cell No.</td>'+
	    	   '<td>Address</td>'+
	    	   '<td>Email-ID</td>'+
	    	   '<td>Sponsor ID</td>'+
	    	   '<td>Seminar Attended</td>'+
	    	   '<td>Guest Status</td>'+
	    	   '<td>Source</td>'+
	    	   '<td>Next Followup Time</td>'+
	    	  '</tr>';
	    	 $('#tblId').append(tableContent);
	    	var Ma_Req_Id;
 			var Ma_Slip_No;
 			var Ma_Sem_Guest_Name;
 			var Ma_Guest_Cellno;
 			var Ma_Guest_Addr;
 			var Ma_Guest_Pincode;
 			var Ma_Guest_Emailid;
 			var Ma_Sponsor_Id;
 			var Ma_Member_Id;
 			var Ma_Guest_First_Name;
 			var Ma_Guest_Middle_Name;
 			var Ma_Guest_Last_Name;
 			var Ma_Sem_Attended;
 			var Ma_Guest_Status;
 			var Ma_Source;
 			var Ma_Update_Source;
 			var Ma_Next_Followup_Time;
	    	 for(var i = 0; i<data.length; i++)
	    		 {
	    		   var mystring = data[i];
	    		 for(var k =0;k<17;k++)
	    			 {
		    		 Ma_Slip_No = mystring[1];
		    		 Ma_Guest_Cellno = mystring[3];
		    		 Ma_Guest_Addr = mystring[4];
		    		 Ma_Guest_Emailid = mystring[6];
		    		 Ma_Sponsor_Id = mystring[7];
		    		 Ma_Guest_First_Name = mystring[9];
		    		 Ma_Guest_Middle_Name = mystring[10];
		    		 Ma_Guest_Last_Name = mystring[11];
		    		 Ma_Sem_Attended = mystring[12];
		    		 Ma_Guest_Status = mystring[13];
		    		 Ma_Source = mystring[14];
		    		if(Ma_Source==null)
		    			{
		    			Ma_Source = 'MA';
		    			}
		    		 Ma_Next_Followup_Time = mystring[16];
	    			 }
	    		 tableContent = '<tr><td>'+Ma_Slip_No+'</td><td>'+Ma_Guest_First_Name+'</td><td>'+Ma_Guest_Middle_Name+'</td><td>'+Ma_Guest_Last_Name+'</td><td>'+Ma_Guest_Cellno+'</td><td>'+Ma_Guest_Addr+'</td><td>'+Ma_Guest_Emailid+'</td><td>'+Ma_Sponsor_Id+'</td><td>'+Ma_Sem_Attended+'</td><td>'+Ma_Guest_Status+'</td><td>'+Ma_Source+'</td><td>'+Ma_Next_Followup_Time+'</td></tr>'+
					'</table>';	
					 $('#tblId').append(tableContent);
	    		 }
	    	 }
		 },
	     error: function(response)
	     {
	     }
      });  
   
	document.getElementById("myModalSeminar").style.display="block"; 
	 $('#myModalSeminar').append(viewContent); 
}

function getTrainingDatatable(datatableColumns, response) {
	
    $('#tableContainer')
        .empty()
        .append(
            '<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
    var table = jQuery('#exRowTable')
        .DataTable({
            "columnDefs": [{
                    "data": null,
                    "defaultContent": "N/A",
                    "targets": "_all"
                },
                {
                    "targets": 0,
                    "render": function(data, type, row) {
                        if (row.Sm_Training_Id) {
                            return '<a href="javascript:void(0)" class="selectLead" id=' +
                                row.Sm_Training_Id +
                                '><input type=radio name=checkTrainingButtons onclick="showTrainingPopup('+row.Sm_Training_Id+');"></a>';
                        }
                    }
                }, {
                    "targets": 1,
                    "render": function(data, type, row) {
                        if (row.Sm_Training_Id) {
                            return '<a href="javascript:void(0)" class="assignLead" id=' +
                                row.Sm_Training_Id +
                                '><input type=checkbox name=checkTrainingButtons id=checkTrainingButtons /></a>';
                        }
                    },
                    "visible": false
                }
            ],
            paging: true,
            responsive: false,
            "autoWidth": false,
            "scrollY": 500,
            "scrollX": true,
            "data": response,
            "columns": datatableColumns,
            "bSort": true,
            order: [
                [2, 'desc']
            ],
            stateSave: false,
            "bDestroy": true,
            "pageLength": 100,
            "bProcessing": true,
            "deferRender": true
        });
}

function showTrainingPopup(Sm_Training_Id)
{
	var viewContent = "";
	viewContent = '<div class="modal-dialog"  style="width:1000px;">'+
		'<div  class="modal-content">'+
		  '<div class="modal-header">'+
			'<button type="button" class="close" data-dismiss="modal" aria-label="Close" onclick="showTraPopup();" ><span aria-hidden="true">&times;</span></button>'+
			'<h4 class="modal-title">CD Members Detail:</h4>'+
		  '</div>'+
		  '<div class="modal-body">'+
				'<div class="row">'+			
				'<div class="col-md-12">'+
				'</div>'+
				'</div>'+
				'<table  id="tblTrainId">'+
				'</table>'+
		  '</div>'+
		'</div>'+
'</div>';
	    $.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getTrainingMemberList.htm",
	     data: { Sm_Training_Id: Sm_Training_Id},
	     success: function(data)
	     {
	    	 if(data==null)
    		 {
    		 alert("No Details Found...!");
    		 $('#myModalTraining').empty();
    		 document.getElementById("myModalTraining").style.display="none"; 
    		 }
	    	 else{
	    	var tableContent = '<table class="CSSTableGenerator" align="center" width="100%">'+
	    	'<tr>'+
	    	   '<td>Training ID</td>'+
	    	   '<td>Entered Date.</td>'+
	    	   '<td>Entered By</td>'+
	    	   '<td>Member ID</td>'+
	    	   '<td>Participants</td>'+
	    	   '<td>Topic Name</td>'+
	    	   '<td>Date</td>'+
	    	   '<td>Venue</td>'+
	    	   '<td>Sub-City</td>'+
	    	  '</tr>';
	    	 $('#tblTrainId').append(tableContent);
	    	var Mst_Training_Id;
 			var Mst_Entered_Date;
 			var Mst_Entered_By;
 			var Mst_Member_Id;
 			var Mst_Participants;
 			var Mst_Topic_Name;
 			var Mst_Date;
 			var Mst_Venue;
 			var Mst_Subcity;
	    	 for(var i = 0; i<data.length; i++)
	    		 {
	    		   var mystring = data[i];
	    		  for(var k =0;k<9;k++)
	    			 {
	    			 Mst_Training_Id = mystring[0];
	    			 Mst_Entered_Date = mystring[1];
	    			 Mst_Entered_By = mystring[2];
	    			 Mst_Member_Id = mystring[3];
	    			 Mst_Participants = mystring[4];
	    			 Mst_Topic_Name = mystring[5];
	    			 Mst_Date = mystring[6];
	    			 Mst_Venue = mystring[7];
	    			 Mst_Subcity = mystring[8];
	    			 }
	    		 tableContent = '<tr><td>'+Mst_Training_Id+'</td><td>'+Mst_Entered_Date+'</td><td>'+Mst_Entered_By+'</td><td>'+Mst_Member_Id+'</td><td>'+Mst_Participants+'</td><td>'+Mst_Topic_Name+'</td><td>'+Mst_Date+'</td><td>'+Mst_Venue+'</td><td>'+Mst_Subcity+'</td></tr>'+
					'</table>';	
					 $('#tblTrainId').append(tableContent);
	    		 }
	     }
		 },
	     error: function(response)
	     {
	     }
      });  
	document.getElementById("myModalTraining").style.display="block"; 
	 $('#myModalTraining').append(viewContent); 
}
function closeSemPopup()
{
	$('#myModalSeminar').empty();
	 document.getElementById("myModalSeminar").style.display="none"; 
}
function showTraPopup()
{
	$('#myModalTraining').empty();
	 document.getElementById("myModalTraining").style.display="none"; 
}

function setEmployeeDSRMaster(selectedObject)
{
	$('#department').val(selectedObject.DEPARTMENT);
	 $('#subTask').val(selectedObject.SUB_TASK);
	 $('#status').val(selectedObject.STATUS);
	 $('#statusPercent').val(selectedObject.STATUS_PERCENTAGE);
	 $('#estimatedHrs').val(selectedObject.ESTIMATED_HRS);
	 $('#spentHrs').val(selectedObject.SPENT_HRS);
	 $('#datepicker00').val(selectedObject.STARTDATES);
	 $('#datepicker01').val(selectedObject.ENDDATES);
	 $('#datepicker02').val(selectedObject.DELIVARYDATES);
	 $('#subDepartment').val(selectedObject.SUB_DEPARTMENT);
	 $('#project').val(selectedObject.PROJECT);
	 $('#type').val(selectedObject.TYPE);
	 $('#task').val(selectedObject.TASK);
	 $('#priority').val(selectedObject.PRIORITY);
	 $('#superproject').val(selectedObject.SUPERPROJECT);
	 
	 var e = document.getElementById("project");
	 var project = e.options[e.selectedIndex].value;
	   	 $.ajax({
	 			 type: "GET",
	 			 dataType: 'json',
	 		     url: "getProjectToSprintTask.htm",
	 		     data: { project: project },
	 		     success: function(response)
	 		     {
	 		    	    var str = "";
	 			    	for(var i = 0; i<response.length; i++){
	 			    		if(i=='0'){
	 			    			 str = str + "<option value=''> Select Task </option>" ;
	 			    		}
	 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
	 			    	} 	
	 			    	$('#task').html(str); 
	 			 },
	 		     error: function(response)
	 		     {
	 		     }
	        }); 
	   	 
	     var s = document.getElementById("subDepartment");
	      	var subDepartment = s.options[s.selectedIndex].value;
	      	 $.ajax({
	    			 type: "GET",
	    			 dataType: 'json',
	    		     url: "getSuperProjectFromSprint.htm",
	    		     data: { subDepartment: subDepartment },
	    		     success: function(response)
	    		     {
	    		    	  var str = "";
	    			    	for(var i = 0; i<response.length; i++){
	    			    		if(i=='0'){
	    			    			 str = str + "<option value=''> Select superproject </option>" ;
	    			    		}
	    			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
	    			    	}
	    			    	$('#superproject').html(str); 
	    			 },
	    		     error: function(response)
	    		     {
	    		     }
	           });   
}

function setEmployeeSprintMaster(selectedObject)
{
	 $('#department').val(selectedObject.DEPARTMENT);
	 $('#task').val(selectedObject.TASK);
	 $('#priority').val(selectedObject.PRIORITY);
	 $('#status').val(selectedObject.STATUS);
	 $('#statusPercent').val(selectedObject.STATUS_PERCENTAGE);
	 $('#estimatedHrs').val(selectedObject.ESTIMATED_HRS);
	 $('#remark').val(selectedObject.REMARK);
	 $('#dependencies').val(selectedObject.DEPENDENCIES);
	 $('#assignTo').val(selectedObject.ASSIGNTO);
	 $('#datepicker00').val(selectedObject.STARTDATES);
	 $('#datepicker01').val(selectedObject.ENDDATES);
	 $('#datepicker02').val(selectedObject.DELIVARYDATES);
	 
    var subDepartment = selectedObject.SUB_DEPARTMENT;
    var assign = selectedObject.ASSIGNTO;
    var superProject = selectedObject.SUPERPROJECT;
    var project = selectedObject.PROJECT;
    
	var task = selectedObject.TASK;
	var startdate = selectedObject.STARTDATES;
	var enddate = selectedObject.ENDDATES;
	/* $.ajax({
		 type: "GET",
		 dataType: 'json',
	     url: "getSpentHrsFromDSR.htm",
	     data: { task: task,startdate:startdate,enddate:enddate},
	     success: function(response)
	     {
	    	 var sum = 0;
		    	for(var i = 0; i<response.length; i++){
		    		sum += parseInt(response[i]);
		    	}
		    	$("#spentHrs").val(sum); 
		 },
	     error: function(response)
	     {
	     }
  });  
	statusChange();*/
}

function setEmployeeSprintSchedular(selectedObject)
{
	 $('#datepicker00').val(selectedObject.STARTDATES);
	 $('#datepicker01').val(selectedObject.ENDDATES);
	 $('#department').val(selectedObject.DEPARTMENT);
}

function getEmpDatatable(datatableColumns, response) {
	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	var table = jQuery('#exRowTable')
			.DataTable(
					{
						"columnDefs" : [
								{
									"data" : null,
									"defaultContent" : "N/A",
									"targets" : "_all"
								},
								{
									"targets" : 0,
									"render" : function(data, type, row) {
										if (row.RECORD_ID) {
											return '<a><input type=radio name=checkbutton1 onclick="showDSRReportPopuptable(' + row.RECORD_ID + ');"></a>';
										}
									}
								}],
					 	 paging : true,
						 responsive : false,
						"autoWidth" : false,
						"scrollY" : 500,
						"scrollX" : true,
						"data" : response,
						"columns" : datatableColumns,
						"bSort" : true,
						 order : [ [ 2, 'desc' ] ],
						 stateSave : false,
						"bDestroy" : true,
						"pageLength" : 100,
						"bProcessing" : true,
						"deferRender" : true
					});
}

function freezeOnclick()
{
if(!$('#freeze').is(':checked')){
  var FREEZECOUNT = 0;
	 $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getSChedularFreeze.htm",
		     data: { FREEZECOUNT: FREEZECOUNT },
		     success: function(response)
		     {
		    	 $("#labelId :input").prop("disabled", false);
		    	 $("#insertBtnId :input").prop("disabled", false);
		    	 $("#updateBtnId :input").prop("disabled", false);
		    	 $("#tableContainer :input").prop("disabled", false);
			 },
		     error: function(response)
		     {
		     }
 });
}else{
	var FREEZECOUNT = 1;
	 $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getSChedularFreeze.htm",
		     data: { FREEZECOUNT: FREEZECOUNT },
		     success: function(response)
		     {
		    	 $("#labelId :input").prop("disabled", true);
		    	 $("#insertBtnId :input").prop("disabled", true);
		    	 $("#updateBtnId :input").prop("disabled", true);
		    	 $("#tableContainer :input").prop("disabled", true);
		    	 
			 },
		     error: function(response)
		     {
		     }
  });
}
}

function closeOnclick()
{
	  if(!$('#closeDsr').is(':checked')){
		    var CLOSECOUNT = 0;
			 $.ajax({
					 type: "GET",
					 dataType: 'json',
				     url: "getSChedularClose.htm",
				     data: { CLOSECOUNT: CLOSECOUNT },
				     success: function(response)
				     {
				    	 if($('#freeze').is(':checked')){
					    		 $("#labelId :input").prop("disabled", true);
						    	 $("#insertBtnId :input").prop("disabled", true);
						    	 $("#updateBtnId :input").prop("disabled", true);
						    	 $("#tableContainer :input").prop("disabled", true);
				    		}else{
				    	 document.getElementById("freeze").disabled = false;
				    	 $("#labelId :input").prop("disabled", false);
				    	 $("#insertBtnId :input").prop("disabled", false);
				    	 $("#updateBtnId :input").prop("disabled", false);
				    	 $("#tableContainer :input").prop("disabled", false);
				    		}
					 },
				     error: function(response)
				     {
				     }
		   });
		}else{
			var CLOSECOUNT = 1;
			 $.ajax({
					 type: "GET",
					 dataType: 'json',
				     url: "getSChedularClose.htm",
				     data: { CLOSECOUNT: CLOSECOUNT },
				     success: function(response)
				     {
				    	 document.getElementById("freeze").disabled = true;
				    	 $("#labelId :input").prop("disabled", true);
				    	 $("#insertBtnId :input").prop("disabled", true);
				    	 $("#updateBtnId :input").prop("disabled", true);
				    	 $("#tableContainer :input").prop("disabled", true);
					 },
				     error: function(response)
				     {
				     }
		    });
		}  
}


function showSprintReportPopuptable(recordID) {
	var viewContent = "";
	viewContent ='<div id="tblId">'+
				'</div>'+
			$.ajax({
				type : "GET",
				dataType : 'json',
				url : "getSprintReportList.htm",
				data : {
					recordID : recordID
				},
				success : function(data) {
					if (data == null) {
						alert("No Details Found...!");
						$('#myModalSprint').empty();
						document.getElementById("myModalSprint").style.display = "none";
					} else {
						var tableContent = '<div class="userquery" style="background-color: #f2eeee; "overflow-y: scroll;border: 1px solid #ccc;"'
							+'box-shadow: 0 0 12px rgba(0, 0, 0, 0.75) !important;'
							+'margin: 3% auto 0;'
							+'margin-top: 3%;'
							+'height: 750px;'
							+'padding: 20px;'
							+'width: 80%;">'
			  				+'<button type="button" class="close" data-dismiss="modal" aria-label="Close" onclick="closeSprintReportPopup();" ><span aria-hidden="true">&times;</span></button>'
							+ '<div class="col-md-12 text-center"><h2>Add Remark</h2><hr>'
							+ '</div>'
							+ '<form class="basic-grey" id="newPopupFormDsr" name= "newPopupFormDsr">'
								+ '<div class="col-6-12" >'
										+'<div class="fieldgroup">'
											+ '<label> <span>RECORD_ID :</span> <input type="text"'
												+ 'placeholder="RECORD_ID" name="RECORD_ID" id="RECORD_ID"'
												+ 'readonly="readonly">'
											+ '</label>'
										+ '</div>'
									+ '<div class="fieldgroup">'
										+ '<label> <span>SUPERPROJECT :</span> <input type="text"'
											+ 'placeholder="SUPERPROJECT" name="SUPERPROJECT" id="SUPERPROJECT"'
											+ 'readonly="readonly">'
										+ '</label>'
									+ '	</div>'
									+ '<div class="fieldgroup">'
									+ '<label> <span>DEPARTMENT :</span> <input type="text"'
										+ 'placeholder="DEPARTMENT" name="DEPARTMENT" id="DEPARTMENT"'
										+ 'readonly="readonly">'
									+ '</label>'
								    + '	</div>'
									+ '<div class="fieldgroup">'
											+ '<label><span>SUB_DEPARTMENT</span> <input type="text" placeholder="SUB_DEPARTMENT" name="SUB_DEPARTMENT" id="SUB_DEPARTMENT"readonly="readonly">'
											+ ' </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
										+ '<label><span>PROJECT :</span><input type="text"'
											+ 'placeholder="PROJECT" name="PROJECT" id="PROJECT"'
												+ 'readonly="readonly"></label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
										+ '<label><span>TASK :</span> <input type="text"'
											+ 'placeholder="TASK" name="TASK" id="TASK"'
											+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
										+ '<label><span>PRIORITY :</span><input type="text"'
											+ 'placeholder="PRIORITY " name="PRIORITY" id="PRIORITY"'
											+ 'readonly="readonly"></label>'
									+ '</div>'
									+ '<div class="fieldgroup" ">'
										+ '<label><span>STARTDATE* :</span><input type="text"'
											+ 'placeholder="STARTDATE" name="STARTDATES" id="STARTDATES" readonly="readonly"></label>'
									+ '</div>'
									+ '<div class="fieldgroup" >'
										+ '<label><span>DELIVARYDATE* :</span><input type="text"'
											+ '	placeholder="DELIVARYDATE" name="DELIVARYDATES" id="DELIVARYDATES" readonly="readonly"></label>'
									+ '</div>'
									+ '<div class="fieldgroup" >'
										+ '<label><span>ENDDATE* :</span><input type="text"'
											+ 'placeholder="ENDDATE " name="ENDDATES" id="ENDDATES" readonly="readonly"></label>'
									+ '</div>'
								+ '</div>'
								+ '<div class="col-6-12">'
								+ '<div></div>'
								+ '<div class="fieldgroup" >'
								+ '<label><span>ESTIMATED_HRS :</span><input type="text"'
								+ 'placeholder="ESTIMATED_HRS " name="ESTIMATED_HRS"'
								+ 'id="ESTIMATED_HRS" readonly="readonly"></label>'
								+ '</div>'
								+ '<div class="fieldgroup" >'
								+ '<label><span>SPENT_HRS :</span><input type="text"'
								+ 'placeholder="SPENT_HRS " name="SPENT_HRS" id="SPENT_HRS" readonly="readonly"></label>'
								+ '</div>'
								+'<div class="fieldgroup" >'
								+'<label><span>STATUS :</span><select class="form-control" name="STATUS" id="STATUS"></label>'
								+'<option value="Completed">Completed</option>'
								+'<option value="Pending">Pending</option>'
								+'<option value="Hold">Hold</option>'
								+'<option value="Park">Park</option>'
								+'<option value="Cancelled">cancelled </option>'
								+'<option value="Pending To Give Live">Pending To Give Live </option>'
								+'<option value="MovedToNextSprint">MovedToNextSprint</option>'
								+'</select>'
								+ '</div>'
								+ '<div class="fieldgroup" >'
								+ '<label><span>STATUS_PERCENTAGE :</span><input type="text"'
								+ 'placeholder="STATUS_PERCENTAGE " name="STATUS_PERCENTAGE"'
								+ 'id="STATUS_PERCENTAGE"></label>'
								+ '</div>'
								+ '<div class="fieldgroup" >'
								+ '<label><span>ASSIGNTO :</span><input type="text"'
								+ 'placeholder="ASSIGNTO " name="ASSIGNTO" id="ASSIGNTO" readonly="readonly"></label>'
								+ '</div>'
								+ '<div class="fieldgroup">'
								+ '<label><span>REMARK :</span>'
								+ '<textarea maxlength="400" placeholder="REMARK" name="REMARK"'
								+ 'id="REMARK" tabindex="5"></textarea>'
								+ '</label>'
								+ '</div>'
								+ '<div class="fieldgroup">'
								+ '<label><span>DEPENDENCIES :</span><input type="text"'
								+ 'placeholder="DEPENDENCIES" name="DEPENDENCIES" id="DEPENDENCIES"> </label>'
								+ '</div>'
								+'<div id="dtBox"></div>'
								+ '<BR> <span>&nbsp;</span><input id="popupButtonRemark" type="button" value="Update" onClick="updateDSRRemark();" class="btn btn-primary" tabindex="11"> '
								+ '<label id="submitButtonWait" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Pleasewait...</label> '
								+ '<label id="submitButtonError" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">'
								+ '	Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label> '
								+ '</div>'
								+ '</form>'
								+ '</div>'
						$('#tblId').append(tableContent);
						
						for (var i = 0; i < data.length; i++) {
							var mystring = data[i];
							document.getElementById("RECORD_ID").value = mystring[0];
							document.getElementById("SUPERPROJECT").value = mystring[1];
							document.getElementById("DEPARTMENT").value = mystring[2];
							document.getElementById("SUB_DEPARTMENT").value = mystring[3];
							document.getElementById("PROJECT").value = mystring[4];
							document.getElementById("TASK").value = mystring[5];
							document.getElementById("PRIORITY").value = mystring[6];
							document.getElementById("STATUS").value = mystring[7];
							document.getElementById("STATUS_PERCENTAGE").value = mystring[8];
							document.getElementById("STARTDATES").value = mystring[9];
							document.getElementById("DELIVARYDATES").value = mystring[10];
							document.getElementById("ENDDATES").value = mystring[11];
							var ESTIMATED_HRS=	document.getElementById("ESTIMATED_HRS").value = mystring[12];
							var SPENT_HRS= document.getElementById("SPENT_HRS").value = mystring[13];
							document.getElementById("ASSIGNTO").value = mystring[14];
							document.getElementById("REMARK").value = mystring[15];
							document.getElementById("DEPENDENCIES").value = mystring[16];
								
						 $('#tblId').append(tableContent);
						}
					}
				},

				error : function(response) {
					$("#submitButtonWait").hide();
					$('#submitButtonError').show();
					$("#popupButtonRemark").prop("disabled", false);
				}
			});
	document.getElementById("myModalSprint").style.display = "block";
	 document.getElementById("myModalDSR").style.display="none"; 
	$('#myModalSprint').append(viewContent);
}


function updateDSRRemark(){
	
	var recordID= document.getElementById("RECORD_ID").value ;
	var remark= document.getElementById("REMARK").value ;
	var status= document.getElementById("STATUS").value ;
	var statusperc= document.getElementById("STATUS_PERCENTAGE").value ;
	if( remark == "") {
	    alert( "Please provide - Remark!" );
	    REMARK.focus() ;
	    return false;
	 }
	if( remark != null) {
		reWhiteSpace = new RegExp(/^\s+$/);
		if (reWhiteSpace.test(remark)) {
	      alert("Please Check Your Remark Fields For Spaces");
	      return false;
	    }
	}
	if( STATUS == "" ) {
	    alert( "Please provide - STATUS!" );
	    STATUS.focus() ;
	    return false;
	 }
	if( STATUS != null) {
		reWhiteSpace = new RegExp(/^\s+$/);
		if (reWhiteSpace.test(STATUS)) {
	      alert("Please Check Your Status Fields For Spaces");
	      return false;
	    }
	}
	if( STATUS_PERCENTAGE == "" ) {
	    alert( "Please provide - STATUS_PERCENTAGE!" );
	    STATUS_PERCENTAGE.focus() ;
	    return false;
	 }
		$.ajax({
		type : "POST",
		dataType : 'json',
		url : "updateDSRRemark.htm",
		data : {
			recordID: recordID,
			remark: remark,
			status: status,
			statusperc: statusperc
		},
		success : function(response) {
				alert("Successfully Updated");
				getEmpReportUpdateRemarkList();
				 document.getElementById("myModalDSR").style.display="none"; 
				 $("#myModalSprint").hide();
		},
		error : function(response) {
			alert("In Ajax Error");
			$("#popupButtonRemark").show();
			$("#submitButtonWait").hide();
			$('#submitButtonError').show();
			$("#popupButtonRemark").prop("disabled", false);
		}
	});
}

function showDSRReportPopuptable(recordID){
	var viewContent = "";
		viewContent = '<div id ="dsrtable" class="modal-dialog"  style="width:1000px;">'+
			'<div  class="modal-content" style=" border-radius: 4px; box-shadow: 0 0 12px rgba(0, 0, 0, 0.75);" >'+
			  '<div class="modal-header">'+
				'<button type="button" class="close" data-dismiss="modal" aria-label="Close" onclick="closeSprintReportPopup();"><span aria-hidden="true">&times;</span></button>'+
				'<h4 class="modal-title" style="text-align: center;font-size: 22px !important;">DSR Task Detail</h4>'+
			  '</div>'+
			  '<div class="modal-body" style="height:500px;overflow-y: scroll;border: 1px solid #ccc;">'+
					'<div class="row">'+			
					'<div class="col-md-12">'+
					'</div>'+
					'</div>'+
					'<table id="tblId2">'+
					'</table>'+
			  '</div>'+
			'</div>'+
	'</div>';
 		    $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getEmpDSRtData.htm",
 		     data: {recordID: recordID},
 		     success: function(response)
 		     {
 		    	 if(response==null)
 	    		 {
 	    		 alert("No Details Found...!");
 	    		 $('#myModalDSR').empty();
 	    		 }
 		    	if(response==''){
 		    	    var tableContent = '<table class="table table-striped table-bordered responsive" style="margin-left: 0px; width: 955px; height: auto;;"><tr><td>No Task Details Found</td></tr></table>';
 		    	   $('#tblId2').append(tableContent);
 		    	 }
 		    	 else{
 		    		 
 		    		document.getElementById("myModalDSR").style.display="block"; 
 		    	    var tableContent = '<table class="table table-striped table-bordered responsive dataTable no-footer" role="grid" style="margin-left: 0px; width: 1862px;">'+
 		    	   '<tr>'+
 		    	   //'<td>RECORD_ID</td>'+
 		    	   '<td>DEPARTMENT</td>'+
 		    	   '<td>SUB_DEPARTMENT</td>'+
		    	   '<td>PROJECT</td>'+
 		    	   '<td>TASK</td>'+
 		    	   '<td>SUB_TASK</td>'+
 		    	   '<td>PRIORITY</td>'+
 		    	   '<td>STARTDATE</td>'+
 		    	   '<td>DELIVARYDATE</td>'+
 		    	   '<td>ENDDATE</td>'+
 		    	   '<td>ESTIMATED_HRS</td>'+
 		    	   '<td>SPENT_HRS</td>'+
 		    	   '<td>STATUS</td>'+
 		    	   '<td>STATUS_PERCENTAGE</td>'+
 		    	   '<td>USERNAME</td>'+
 		    	  '</tr>';
 		    	
 		    	document.getElementById("myModalDSR").style.display="block"; 
 		    	$('#tblId2').append(tableContent);
 		    	
 		    	 for(var i = 0; i<=response.length; i++)
 		    		{
 		    		
 		    		var RECORD_ID= response[i].RECORD_ID;
 		    		var DEPARTMENT= response[i].DEPARTMENT;
 		    		var SUB_DEPARTMENT= response[i].SUB_DEPARTMENT;
 		    		var PROJECT= response[i].PROJECT;
 		    		var TASK= response[i].TASK;
 		    		var SUB_TASK = response[i].SUB_TASK;
 		    		var PRIORITY = response[i].PRIORITY;
 		    		var STARTDATE=response[i].STARTDATES;
 		    		var DELIVARYDATE=response[i].DELIVARYDATES;
 		    		var ENDDATE=response[i].ENDDATES;
 		    		var ESTIMATED_HRS=response[i].ESTIMATED_HRS;
 		    		var SPENT_HRS=response[i].SPENT_HRS;
 		    		var STATUS = response[i].STATUS;
 		    		var STATUS_PERCENTAGE = response[i].STATUS_PERCENTAGE;
 		    		var USERNAME=response[i].USERNAME;
 		    		
 		    		
 		    		tableContent = '<tr><<td>'+DEPARTMENT+'</td><td>'+SUB_DEPARTMENT+'</td><td>'+PROJECT+'</td><td>'+TASK+'</td><td>'+SUB_TASK+'</td><td>'+PRIORITY+'</td><td>'+STARTDATE+'</td><td>'+DELIVARYDATE+'</td><td>'+ENDDATE+'</td><td>'+ESTIMATED_HRS+'</td><td>'+SPENT_HRS+'</td><td>'+STATUS+'</td><td>'+STATUS_PERCENTAGE+'</td><td>'+USERNAME+'</td></tr>'+
 		    		'</table>';
 					$('#tblId2').append(tableContent);
 		    	 
 		    		}
 		    	 }
 		     },
 		     error: function(response)
 		     {
 		    	alert("In Ajax Error");
 		     }
 		     
 	      });  
 	   
 		 document.getElementById("myModalDSR").style.display="block"; 
 		 $('#myModalDSR').append(viewContent);
 }

function closeSprintReportPopup()
	  	  {
	  	  	$('#myModalDSR').empty();
	  	    $("#myModalSprint").hide();
	  	  	document.getElementById("myModalDSR").style.display="none"; 
	  	  }

function getEmpUpdateRemakDatatable(datatableColumns, response) {
	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	var table = jQuery('#exRowTable')
			.DataTable(
					{
						"columnDefs" : [
								{
									"data" : null,
									"defaultContent" : "N/A",
									"targets" : "_all"
								},
								{
									"targets" : 0,
									"render" : function(data, type, row) {
										if (row.RECORD_ID) {
											return '<a><input type=radio name=checkbutton onclick="showSprintReportPopuptable('
													+ row.RECORD_ID
													+ ');"></a>';
										}
									}
								},
								{
									"targets" : 1,
									"render" : function(data, type, row) {
										if (row.RECORD_ID) {
											return '<a><input type=radio name=checkbutton1 onclick="showDSRReportPopuptable(' + row.RECORD_ID + ');"></a>';
										}
									}
								}],
					 	 paging : true,
						 responsive : false,
						"autoWidth" : false,
						"scrollY" : 500,
						"scrollX" : true,
						"data" : response,
						"columns" : datatableColumns,
						"bSort" : true,
						 order : [ [ 2, 'desc' ] ],
						 stateSave : false,
						"bDestroy" : true,
						"pageLength" : 100,
						"bProcessing" : true,
						"deferRender" : true
					});
}


	  
	  