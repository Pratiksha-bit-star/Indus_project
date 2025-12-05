var contact_number=null;
var email_id =null;
var barcode= null;
var version_type= "v2";
function getDatatable(datatableColumns, response) {

	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');

	var table = jQuery('#exRowTable').DataTable({


		"columnDefs": [{
			"data": null,
			"defaultContent": "NA",
			"targets": "_all"
		}, {
	            "targets": 0,
   	            "render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
   	            {
   	            	//alert(row);
   	            	var CELL_NO_val,EMAIL_val;
   	            	if(row.CELL_NO == 'undefined' ||row.CELL_NO ==null){
   	            		CELL_NO_val="NA";
   	            	}
   	            	if(row.EMAIL == 'undefined' ||row.EMAIL ==null){
   	            		EMAIL_val="NA";
   	            	}
   	            	//var barcode=row.BARCODE.replace(/\s/g, "");
   	            return '<div onclick=getDataforAction("'+row.CELL_NO+'","'+row.EMAIL+'","'+row.BARCODE+'"); class="selectLead" id=' +row.BARCODE + '><input id=showpdf type=radio value="ACTION" name=checkbutton/></div>';
   	          
   	           }
	             },{
	 	            "targets": 1,
	   	            "render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
	   	            {
	   	            	//alert(row);
	   	            	var CELL_NO_val,EMAIL_val;
	   	            	if(row.CELL_NO == 'undefined' ||row.CELL_NO ==null){
	   	            		CELL_NO_val="NA";
	   	            	}
	   	            	if(row.EMAIL == 'undefined' ||row.EMAIL ==null){
	   	            		EMAIL_val="NA";
	   	            	}
	   	            	//var barcode=row.BARCODE.replace(/\s/g, "");
	   	            return '<div onclick=lockOnLoad("'+row.BARCODE+'"); class="selectLead" id=' + row.BARCODE + '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
	   	          
	   	           }
		             },],
		paging: true,
		responsive: false,
		"autoWidth": false,
		"scrollY": 500,
		"scrollX": true,
		"data": response,
		"columns": datatableColumns,
		"bSort": true,
		"order": [
			[0, "asc"]
		],
		stateSave: false,
		//"aDataSort":null,
		"bDestroy": true,
		"pageLength": 100,
		"bProcessing": true,
		"deferRender": true
	});


}

//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadGeneticsReportData(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();

	$('#loadingImage').show();
	$.ajax({
		type: "GET",
		dataType: 'json',
		url: link,
		data: str,
		async: false,
		success: function (response) {
			var flag = 1;
			var sPageURL = window.location.pathname.substring(context.length + 1);

			for (i in response) {
				flag = i;

				var headers = ["ACTION","PREVIEW","BARCODE", "BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME", "AGE", "GENDER", "REPORT_STATUS","RECORD_ID", "REASON_FOR_STATUS", "STATUS","CELL NO","EMAIL","SMS STATUS","EMAIL STATUS"];
				var data = ["ACTION","PREVIEW","BARCODE", "BENEFICARY_ID", "EHR_ID", "VISIT_ID", "NAME", "AGE", "GENDER", "REPORT_STATUS","RECORD_ID", "REASON_FOR_STATUS", "STATUS","CELL_NO","EMAIL","SMS_STATUS","EMAIL_STATUS"];

				for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
					datatableColumns.push({
						"title": headers[headerIndex],
						"data": data[headerIndex]
					});
				}

				getDatatable(datatableColumns, response);
				break;
			}

			if (flag === 1)
				$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
			
			$('#loadingImage').hide();


		},
		error: function (response) {
			reloadIfSessionTimeout(response);
			$('#loadingImage').hide();
			showErrorText();
		}
	});


}
function SendBoth(){
	SendSMSForGeneticsReport(barcode,contact_number,version_type);
	SendEmailForGeneticsReport(barcode,email_id,version_type);
}
function getDataforAction(CELL_NO,EMAIL,BARCODE_VALUE){
	
	barcode=BARCODE_VALUE;
	
	$('#send_sms').hide();
	$('#send_email').hide();
	$('#send_both').hide();
	if(CELL_NO =='null'){
		
		alert("Cell no is not exist");
	}
	if(CELL_NO!= 'null' ){
		contact_number=CELL_NO;
		$('#send_sms').show();	
	}
   if(EMAIL!= 'null' ){
	   email_id=EMAIL;
	$('#send_email').show();	
	}
   if(EMAIL!= 'null' && CELL_NO!= 'null' ){
	   email_id=EMAIL;
	   contact_number=CELL_NO;
	$('#send_both').show();
	}
}
function SendSms(){
	//SendSMSForGeneticsReport(barcode,contact_number,version_type);
	SendSWhatsappMessageForGeneticReport(barcode,contact_number,version_type);
}
function SendSWhatsappMessageForGeneticReport(barcodeno,contact_number,version_type) {
	var langmsg=document.getElementById("ReportStatusLanguage").value;
	$.ajax({
		type: "GET",
		url: 'SendSWhatsappMessageForGeneticReport',
		data: {
			barcode: barcodeno,
			contact_number: contact_number,
			version_type:version_type,
			langSms:langmsg
		},
		async: false,
		cache: false,
		success: function (data) {
			updateStatusForEmailSms(barcodeno,data,"whatsapp",langmsg);
			alert("Sent whatsappmessage successfully");
		},
		error: function (response) {
			alert("Please check your nework connection");
		}
	});

}
function SendSMSForGeneticsReport(barcodeno,contact_number,version_type) {
	var langSms=document.getElementById("ReportStatusLanguage").value;
	$.ajax({
		type: "GET",
		url: 'SendSMSForGeneticsReport',
		data: {
			barcode: barcodeno,
			contact_number: contact_number,
			version_type:version_type,
			langSms:langSms
		},
		async: false,
		cache: false,
		success: function (data) {

			if(data.includes("Failure")){
				alert("Please check your nework connection with data ");	
			}else{
			updateStatusForEmailSms(barcodeno,data,"sms",langSms);
			alert("Sent sms successfully");
			}
		},
		error: function (response) {
			alert("Please check your nework connection");
		}
	});

}
function SendEmail(){
	SendEmailForGeneticsReport(barcode,email_id,version_type);
}
function updateStatusForEmailSms(barcode,data,action,language){
	$.ajax({
		type: 'GET',
		url: 'UpdateReportTransferAction',
		data: {
			barcode: barcode,
			data: data,
			action: action,
			version_type:version_type,
			language:language
		},
		async: false,
		cache: false,
		success: function (data) {
	        //alert("Process done");
        },
		error: function (response) {
			alert("SavePDFToHRA went wrong" + response);

		}
	});
}
function SendEmailForGeneticsReport(barcode,email_id,version_type) {
	var langEmail=document.getElementById("ReportStatusLanguage").value;
	$.ajax({
		type: 'GET',
		url: 'SendEmailForGeneticsReport',
		data: {
			barcode: barcode,
			email_id: email_id,
			version_type:version_type,
			langEmail:langEmail
		},
		async: false,
		cache: false,
		success: function (data) {
		if(data=="true"){
			data="Sent";
			updateStatusForEmailSms(barcode,data,"email",langEmail);
			alert("Sent email successfully");
		}else{
			data="Fail";
			updateStatusForEmailSms(barcode,data,"email",langEmail);
			alert("Unable to send email");
		}
		},
		error: function (response) {
			alert("Please check your nework connection");
		}
	});

}

function DoSmsBatchProcessing(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();
  $('#loadingImage').show();
	$.ajax({
		type: 'GET',
		url: link,
		data: str,
		async: false,
		cache: false,
		success: function (data) {
			var response = jQuery.parseJSON(data);
			for (var i in response) {
			SendSMSForGeneticsReport(response[i].BARCODE,response[i].CELL_NO,"v2");
			}

		},
		error: function (response) {
			$('#loadingImage').hide();
		}
	});


}

function DoEmailBatchProcessing(link) {
	var datatableColumns = [];
	var str = $("#geneticsreports").serialize();
  $('#loadingImage').show();
	$.ajax({
		type: 'GET',
		url: link,
		data: str,
		async: false,
		cache: false,
		success: function (data) {
			$('#loadingImage').hide();
			var response = jQuery.parseJSON(data);
			for (var i in response) {
				SendEmailForGeneticsReport(response[i].BARCODE,response[i].EMAIL,version_type);
			}

		},
		error: function (response) {
			$('#loadingImage').hide();
		}
	});


}

function lockOnLoad(barcodeno){
	
	$('#loadingImage').show();
	var lang=document.getElementById("ReportStatusLanguage").value;
	$.ajax({
		type: "GET",
		dataType: 'json',
		url: 'getGeneticsReport.htm',
		data: {
		
			barcodeno: barcodeno,
			ReportLanguage:lang,
			version_type:version_type
		},
		async: false,
		cache: false,
		success: function (data) {
			if(lang=="Marathi"){
				filename= data[0].MAR_REPORT_LOC.trim();
			}else if(lang=="Hindi"){
				filename= data[0].HIN_REPORT_LOC.trim();
			}else{
				filename= data[0].ENG_REPORT_LOC.trim();
			}
			filename=filename.replace('"', '');
			filename=filename.replace('.pdf"', '.Pdf');
		  var pdfFrame = document.getElementById("pdfFrame");
			pdfFrame.style.display = "block";
			
			$('#pdfFrame').attr("src", "readPdf?pdfFileName="+filename);
			$('#geneticsreport').hide();
			$('#loadingImage').hide();
			
		},
		error: function (response) {
			alert("Newtwork Issue: Please Try again");
			$('#loadingImage').hide();

		}
	});
}
function checkVersion(value) {
	var ver_value=value.value;
	version_type="v2";
	
	
	  $('#geneticsreportprint').hide();
	 $('#ReportLanguage').attr('disabled', true);
	 if(ver_value=="v1"){
		 $('#ReportLanguage').attr('disabled', false);
		 $('#geneticsreportprint').show();
		 version_type="v1";
		
	 }else  if(ver_value=="v2.1" ||ver_value=="v2.2"||ver_value=="v2.3"||ver_value=="v2.4"){
		 $('#ReportLanguage').attr('disabled', true);
	
			 version_type=ver_value;
       $('#geneticsreportprint').hide();
	 } else{
		 $('#ReportLanguage').attr('disabled', true);
		 version_type="v2";
		  $('#geneticsreportprint').hide();
		  }
	
	
	
	}