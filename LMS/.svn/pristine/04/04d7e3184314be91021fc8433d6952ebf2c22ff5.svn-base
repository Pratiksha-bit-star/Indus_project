var filename=null;
var id=null;
var checkwhetherpending="na";
var version_type=null;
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
                        var beneficary_id=row.beneficary_id;
                      
                  return '<div onclick=lockOnLoad("'+row.beneficary_id+'","'+row.report_version+'"); class="selectLead" id=' + row.beneficary_id + '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
                
                 }
                   },
                   {
                       "targets": 1,
                       "render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
                       {
                    	   var English=encodeURI(row.eng_report_loc); 
                    	
		                     return '<div onclick=ShowExistingMainReport("'+English+'","'+row.report_version+'","'+row.barcode+'");  class="selectLead" id=' + row.BARCODE + '><input id=showpdf type=radio value="Report" name=checkbutton/>English</div';     
		            
                                       
                      }
                        },
                        {
                            "targets": 2,
                            "render": function ( data, type, row ) // This function adds view radio button in status column if record id is present
                            {
                            	var beneficary_id=row.beneficary_id;
                            
                            return '<div onclick=ShowExistingReport("'+row.beneficary_id+'","'+row.report_version+'"); class="selectLead" id=' + row.beneficary_id + '><input id=showpdf type=radio value="Report" name=checkbutton/></div>';
                
     		                   }
                             },
            {
             "data": "beneficary_id",
             "targets": 4,
           "render": function ( data, type, row ) 
             {
             var beneficary_id=row.beneficary_id.replace(/\s/g, "");
           
             return '<a onclick=genartePdfOfGenetice("'+row.beneficary_id+'","nonprintable","'+row.report_version+'");>'+data+'</a>'; 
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
function loadSummaryReportData(link) {
      $('#SummarypdfFrame').hide();
      var datatableColumns = [];
     
      var beneficary_id = document.getElementById("beneficary_id").value.replace(/\s/g, "");
      var version_type = document.getElementById("version_type").value.replace(/\s/g, "");
      beneficary_id=beneficary_id.trim();
      $('#loadingImage').show();
      $('#tableContainer').show();
      $('#exRowTable').show();
      $('#geneticsreport').show();
      $.ajax({
            type: "GET",
            dataType: 'json',
            url: link,
            data: {
            	beneficary_id:beneficary_id,
            	version_type:version_type
            },
            async: false,
            success: function (response) {
                  $('#loadingImage').hide();
                  var flag = 1;
                  var sPageURL = window.location.pathname.substring(context.length + 1);

                  for (i in response) {
                        flag = i;
                        var headers = [ "REPORT","BARCODE","NAME", "BENEFICARY_ID","MEMBER ID","AGE", "GENDER", "NUTRITION AND FITNESS","ADDITIONAL REMARKS" ,"SIGNIFICANT CLINICAL HISTORY" ,"NUTRITION_AND_FITNESS_ADD"];
                              var data = [  "REPORT","barcode", "name","beneficary_id","member_id","age","gender", "nutrition_and_fitness", "addtional_remarks" ,"significant_clinical_history","nutrition_and_fitness_add"];

                            
                        for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
                              datatableColumns.push({
                                    "title": headers[headerIndex],
                                    "data": data[headerIndex]
                              });
                        }

                        getDatatable(datatableColumns, response);
                        break;
                  }

                  if (flag === 1){
                        $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
                  
                  

                  }
            },
            error: function (response) {
                  reloadIfSessionTimeout(response);
                  $('#loadingImage').hide();
                  showErrorText();
            }
      });


}

function loadGeneticsSummaryReportData(link) {
      $('#SummarypdfFrame').hide();
      $('#pdfFrame').hide();
      var datatableColumns = [];
      var str = $("#GeneticsSummaryDataReports").serialize();
      $('#loadingImage').show();
      $('#tableContainer').show();
      $('#exRowTable').show();
      $('#geneticsreport').show();
      $.ajax({
            type: "GET",
            dataType: 'json',
            url: link,
            data: str,
            async: false,
            success: function (response) {
                  $('#loadingImage').hide();
                  var flag = 1;
                  var sPageURL = window.location.pathname.substring(context.length + 1);

                  for (i in response) {
                        flag = i;

                        var headers = ["SUMMARY REPORT","DNAWISE REPORT","SENT SUMMARY REPORT","NAME","BARCODE","BENEFICIARY_ID","MEMBER ID", "PHYSICIAN_COMMENT","DATE_OF_SEND_TO_PHYSICIAN", "PHYSICIAN_COMMENT_DATE","SUMMARY_REPORT_SEND_STATUS", "DATE_OF_FILE_SEND_STATUS", "REPORT APPROVED/REJECT REASON", "DATE_OF_APPROVED/REJECT_REASON", "PHYSICIAN_STATUS","SEND_TO_PHYSICIAN_STATUS","COUNSELLOR NAME","PHYSICIAN NAME","RECORD ID","VERSION"];
                        var data = [ "REPORT","eng_report_loc","report_path","name","barcode","beneficary_id","member_id", "physician_comment","date_of_send_to_physician", "physician_comment_date", "summary_report_send_status", "date_of_file_send_status", "report_approvedreject_reason", "date_approvedreject_reason", "physician_status","send_to_physician_status","created_by","examine_by","record_id","report_version"];

            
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

function GenearteSummaryReport(printtype) {
      var beneficary_id = document.getElementById("beneficary_id").value.replace(/\s/g, "");
      beneficary_id=beneficary_id.trim();
      var version_type = document.getElementById("version_type").value.replace(/\s/g, "");
      $('#loadingImage').show();
      genartePdfOfGenetice(beneficary_id,printtype,version_type);
}

function genartePdfOfGenetice(beneficary_id,printtype,version_type) {
      var beneficary = document.getElementById("beneficary_id").value;
      beneficary=beneficary.trim();
      $.ajax({
            type: 'GET',
            url: 'getGneticsSummaryPdfReport',
            data: {
                  beneficary_id: beneficary_id,
                  printtype:printtype,
                  version_type:version_type
            },
            async: false,
            cache: false,
            success: function (data) {
                
                  //$('#tableContainer').hide();
                  //$('#exRowTable').hide();
                  $('#loadingImage').hide();
                  GetSummaryReportfilename(beneficary_id,version_type);


            },
            error: function (response) {
                  $('#loadingImage').hide();
                  alert("Kindly Check your beneficary id");


            }
      });

}
function GetSummaryReportfilename(beneficary_id,version_type){


      $('#loadingImage').show();
      $.ajax({
            type: 'GET',
            url: 'GetSummaryReportfilename',
            data: {
                  beneficary_id: beneficary_id,
                  version_type:version_type
                  
            },
            async: false,
            cache: false,
            success: function (data) {
            	//alert("File Name : "+data);
              filename= data;
              $('#SummarypdfFrame').show();
                  $('#SummarypdfFrame').attr("src", "readSummaryPdf?pdfFileName="+filename);
                  $('#loadingImage').hide();
                  CheckSummaryReportStatus(beneficary_id,version_type);
            },
            error: function (response) {
                  alert("Newtwork Issue: Please Try again");
                  $('#loadingImage').hide();

            }
      });

}

function SaveSummaryPDFToHRA(filename,beneficary_id,version_type) {
      $.ajax({
            type: 'GET',
            url: 'SaveSummaryPDFToHRA',
            data: {
                  filename: filename,
                  beneficary_id:beneficary_id,
                  version_type:version_type
            },
            async: false,
            cache: false,
            success: function (data) {
                  if (data == "Sucess") {
                        alert("File transfer sucessully");
                        //UpdateSummaryFileSendStatus(beneficary_id);
                        //ApiCallToEhr();
                        GetDataforSmsEmail(beneficary_id,version_type);
                  }
            },
            error: function (response) {
                  alert("Newtwork Issue: Please Try again");
                  //alert("Kindly check your barcode or contact to LMS admin");

            }
      });

}
function UpdateSummaryReportStatus(status) {
	  var version_type = document.getElementById("version_type").value;
      if (status == 'Reject') {
            $('#approved_report').hide();
            $("#Status_Reason_Form").dialog();
      } else {
            $('#rejected_report').hide();
            comment = "Okay good!!!";
            var beneficary_id = document.getElementById("beneficary_id").value;
            beneficary_id=beneficary_id.trim();
            var today = new Date();
        	var dd = today.getDate();
        	var mm = today.getMonth()+1; //January is 0!
        	var yyyy = today.getFullYear();

        	if(dd<10) {
        	    dd = '0'+dd
        	} 

        	if(mm<10) {
        	    mm = '0'+mm
        	} 
        	var barcodenoval;
        	today =yyyy +'-'+mm+'-'+dd;
        	if (typeof barcodeno  !== "undefined"){
        		barcodenoval= barcodeno;
        	}else{
        		barcodenoval="null"
        	}
        	pdf_name=filename.replace("D://", "");
        
        	var path;
        	if(version_type=="v1"){
        		path="//172.16.1.252//Genetic_SFTP//GENETIC_SUMMARY//"+today+"//"+pdf_name;
        	}else if(version_type=="v2"){
        		path="//172.16.1.252//Genetic_SFTP//GENETIC_SUMMARY//v2//"+today+"//"+pdf_name;
        	}else if(version_type=="v2.3"){
        		path="//172.16.1.252//Genetic_SFTP//GENETIC_SUMMARY//v2.3//"+today+"//"+pdf_name;
        	}else if(version_type=="v2.2"){
        		path="//172.16.1.252//Genetic_SFTP//GENETIC_SUMMARY//v2.2//"+today+"//"+pdf_name;
        	}else{
        		path="NA";
        	}
            
            
            $.ajax({
                  type: 'GET',
                  url: 'SummaryReportApproved',
                  data: {
                        beneficary_id: beneficary_id,
                        status: "Approved",
                        comment: comment,
                        version_type:version_type,
                        path:path
                  },
                  async: false,
                  cache: false,
                  success: function (data) {

                        SaveSummaryPDFToHRA(filename,beneficary_id,version_type);
                  },
                  error: function (response) {
                        alert("2something went wrong" + response);

                  }
            });
      }


}
function UpdatePhysician_Status_final() {
      $("#Status_Physician").dialog();


}
function checkIfNotOpenSummay(id,purpose)
{
   var open = {"result" : true, "userName" : ""}; 
   $.ajax(
   {
      type:'GET',
      url: "checkIfNotOpenSummay",           
      data:{ recordId: id, purpose: purpose },
      async:false,
      success: function(response) 
        { 
           var result = JSON.parse(response);
            if(result.returnValue == false) 
             {
                 open.result = false;
                 open.userName = result.userName;
            }
      },
        error:function( response )
        { 
            reloadIfSessionTimeout( response );
        }
   });
   return open;
} 


function CheckSummaryReportStatus(beneficary_id,version_type) {

      $.ajax({
            type: 'GET',
            url: 'CheckSummaryReportStatus',
            data: {
                  beneficary_id: beneficary_id,
                  version_type:version_type
            },
            async: false,
            cache: false,
            success: function (data) {
                  var RESULT= jQuery.parseJSON(data);

                if(RESULT[0].physician_comment=="Done" && RESULT[0].summary_report_send_status=="Approved")
                        {
                        $('#approved_report').hide();
                        $('#rejected_report').hide();
                        $('#physician_approval').hide();
                        } 
                       if(RESULT[0].physician_comment=="Done" && RESULT[0].summary_report_send_status=="Reject")
                          {
                  
                              $('#approved_report').show();
                         
                              $('#rejected_report').hide();
                              $('#physician_approval').hide();
                              }
                       if(RESULT[0].physician_comment=="Done" && RESULT[0].summary_report_send_status==null)
                          {
                     
                              $('#approved_report').show();
                              $('#rejected_report').show();
                           }
                              $('#physician_approval').hide();
                              
                          if(RESULT[0].physician_comment == null && RESULT[0].summary_report_send_status == null)
                            {
                              checkwhetherpending="true";
                               $('#approved_report').show();
                              $('#rejected_report').show();
                       
   
                              $('#physician_approval').show();
                              
                              }
                         
            },
            error: function (response) {
                  alert("some thing went wrong" + response);

            }
      });
}
function UpdateSummaryFileSendStatus(beneficary_id) {
            $.ajax({
                  type: 'GET',
                  url: 'UpdateSummaryFileSendStatus',
                  data: {
                        beneficary_id: beneficary_id
                  },
                  async: false,
                  cache: false,
                  success: function (data) {
                        var RESULT= jQuery.parseJSON(data);
                        ApiCallToEhr(RESULT[0].BARCODE,RESULT[0].EHR_ID,RESULT[0].VISIT_ID,RESULT[0].NAME);
                  },
                  error: function (response) {
                        alert("3" + response);

                  }
            });


}
function GetDataforSmsEmail(beneficary_id,version_type) {
            $.ajax({
                  type: 'GET',
                  url: 'GetDataforSmsEmail',
                  data: {
                        beneficary_id: beneficary_id,
                        version_type: version_type
                  },
                  async: false,
                  cache: false,
                  success: function (data) {
                        var RESULT= jQuery.parseJSON(data);
                       // ApiCallToEhr(RESULT[0].BARCODE,RESULT[0].EHR_ID,RESULT[0].VISIT_ID,RESULT[0].NAME);
                        SendEmailSms(RESULT[0].barcode,RESULT[0].email_id,RESULT[0].contact_no,version_type,beneficary_id);
                  },
                  error: function (response) {
                        alert("3" + response);

                  }
            });


}
function ApiCallToEhr(BARCODE,EHR_ID,VISIT_ID,NAME) {
      var today = new Date();
      var dd = today.getDate();
      var mm = today.getMonth()+1; //January is 0!
      var yyyy = today.getFullYear();

      if(dd<10) {
          dd = '0'+dd
      } 

      if(mm<10) {
          mm = '0'+mm
      } 

      today = mm + '-' + dd + '-' + yyyy;
      pdf_name=BARCODE+'_'+NAME+'_Summary.pdf';
      var parametereReportDetails = [];
      var parametereReportDetail = {
                  "addedBy": "Alaknanda",
                  "ehrId": 1441610,
                  "visitId": 2093985,
                  "packageId": 75,
                  "testId": 0,
                  "centerId":3,
                  "fileName": pdf_name,
                  "reportDescription": "Indus Optima Health Check-up package"
            };
      parametereReportDetails.push(parametereReportDetail);
      $.ajax({
            type: "POST",
            contentType : 'application/json; charset=utf-8',
            url: "http://172.16.3.10/IndusHealth/api/saveClientReports",
            data : JSON.stringify(parametereReportDetails),
            async: false,
            cache: false,
            success: function (data) {
            
                  updateEhrStatus(BARCODE,data.data[0].ehrId,data.data[0].visitId,data.data[0].reportId,data.msg);
            },
            error: function (response) {
                  alert("okay" + response);

            }
      });
}
function updateEhrStatus(barcodeno,ehrId,visitId,reportId,msg) {

            $.ajax({
                  type: 'GET',
                  url: 'updateEhrStatus',
                  data: {
                        barcodeno: barcodeno,
                        ehrId: ehrId,
                        visitId: visitId,
                        reportId: reportId,
                        msg: msg
                  },
                  async: false,
                  cache: false,
                  success: function (data) {
                        alert("Process done");
                  },
                  error: function (response) {
                        alert("Something went wrong");

                  }
            });


}
function SendPhysicianComment() {
      checkIfNotOpenSummay(id,'remove');
      var comment = document.getElementById("physician_comment").value;
      var beneficary_id = document.getElementById("beneficary_id").value;
      beneficary_id=beneficary_id.trim();
      var version_type = document.getElementById("version_type").value;
      $("#Status_Physician").dialog('close');
      $.ajax({
            type: 'GET',
            url: 'SendPhysicianComment',
            data: {
                  beneficary_id: beneficary_id,
                  phy_status: "Done",
                  phy_comment: comment,
                  version_type:version_type
            },
            async: false,
            cache: false,
            success: function (data) {
                  alert("Comment saved successfully");
                  $('#Status_Physician').trigger("reset");
                  $('#physician_approval').hide();
            },
            error: function (response) {
                  $('#Status_Physician').trigger("reset");
                  alert("3someythibg went wrong" + response);

            }
      });
}
function Closepopup(){
      checkIfNotOpenSummay(id,'remove');
      $("#Status_Physician").dialog('close');
      window.location.reload();
}


function lockOnLoad(beneficiary_id,version_type){
	CheckSummaryReportStatus(beneficiary_id,version_type);
	if(checkwhetherpending=="true"){
      $.ajax({
            type: 'GET',
            url: 'checkdept',
            async: false,
            cache: false,
            success: function (data) {
                  if(data == "GENETICS_PHYSICIAN"){
           
                	  beneficiary_id=beneficiary_id.trim();
                        document.getElementById("beneficary_id").value=beneficiary_id;
                       
                        //var beneficary_id = document.getElementById("beneficary_id").value;
                        $.ajax({
                              type: 'GET',
                              url: 'getRecordIdForBeneficaryId',
                              data: {
                                    beneficary_id: beneficiary_id,
                                    version_type:version_type
                              },
                              async: false,
                              cache: false,
                              success: function (data) {
                                    id=data;
                                    var returnVal = checkIfNotOpenSummay(data,'add');
                                 
                                    if(!returnVal.result)
                                         {
                                          alert("returnVal.userName" + returnVal.userName);
                                    if( returnVal.userName == 'invaliduser')
                                    {
                                       alert('Invalid session, please reload the page.'  );
                                       return;
                                    }
                                    else if( returnVal.userName == 'processed')
                                    {
                                       alert('Record already processed, please reload the page.'  );
                                       return;
                                    }
                                    else
                                    {
                                       alert('Record is being process by ' +  returnVal.userName );
                                       return;
                                    }
                              }else{
                            	  document.getElementById("beneficary_id").value=beneficiary_id.trim();
                                    genartePdfOfGenetice(beneficiary_id,"nonprintable",version_type);
                                    
                              }
                             
                              },
                              error: function (response) {
                                    alert("2something went wrong" + response);
                                    //$("#Status_Physician").dialog();

                              }
                              
                        });

                              }else{
                            	  document.getElementById("beneficary_id").value=beneficiary_id.trim();
                            	  genartePdfOfGenetice(beneficiary_id,"nonprintable",version_type);
                                    
                              }
            },
            error: function (response) {
                  alert("Something went wrong");

            }
      });
	} else{
		document.getElementById("beneficary_id").value=beneficiary_id.trim();
        genartePdfOfGenetice(beneficiary_id,"nonprintable",version_type);
	}
}


function checkVersion(val){
	version_type= val.value;
	
	
}
function SendEhrReportRejectComment() {
	var comment = document.getElementById("comment").value;
	var beneficary_id = document.getElementById("beneficary_id").value;
	beneficary_id=beneficary_id.trim();
	var version_type = document.getElementById("version_type").value;
	var path=null;
	$("#Status_Reason_Form").dialog('close');
	$.ajax({
		type: 'GET',
		url: 'SummaryReportApproved',
		data: {
			beneficary_id: beneficary_id,
			status: "Reject",
			comment: comment,
			version_type:version_type,
			path:path
		},
		async: false,
		cache: false,
		success: function (data) {
			
		},
		error: function (response) {
			alert("3someythibg went wrong" + response);

		}
	});
}
function ShowExistingReport(beneficary_id,version){
    $.ajax({
        type: 'GET',
        url: 'GetReportPathOfSummary',
        data: {
              beneficary_id: beneficary_id,
              version_type:version
        },
        async: false,
        cache: false,
        success: function (data) {
        	data=data.replace('"', '');
        	data=data.replace('.Pdf"', '.pdf');
        	$('#SummarypdfFrame').show();
            $('#SummarypdfFrame').attr("src", "readPdf?pdfFileName="+data); 
            $('#loadingImage').hide();
        },
        error: function (response) {
              alert("some thing went wrong" + response);

        }
  });
}	
    function ShowExistingMainReport(report,version_type,barcodeno){
    	
    	var data,pathaddon;
    	if(report!="NA"){
    		data=report;
    	}
    	data=data.replace('"', '');
    	data=data.replace('.Pdf"', '.pdf');
    	$('#pdfFrame').show();
    	$('#pdfFrame').attr("src", "readPdf?pdfFileName="+data);
    	if(version_type=="v2.2" ||version_type=="v1"){
    		$.ajax({
        		type: "GET",
        		url: 'getAddonGeneticsReport',
        		data: {
        			barcode: barcodeno,
        			version_type:version_type
        		},
        		async: false,
        		cache: false,
        		success: function (reportpath) {
        			if(reportpath!="NA"){
        	    		pathaddon=reportpath;
        	    	}
        			pathaddon=pathaddon.replace('"', '');
        			pathaddon=pathaddon.replace('.Pdf"', '.pdf');
        	    	$('#addonpdfFrame').show();
        	    	$('#addonpdfFrame').attr("src", "readPdf?pdfFileName="+pathaddon);
        			
        			
        		},
        		error: function (response) {
        			alert("Please check your nework connection");
        		}
        	});
    		
    	}
        $('#loadingImage').hide();
    }
    function SendEmailSms(barcode,email_id,contact_number,version_type,beneficary_id){
    	
    	SendSMSForSummaryReport(barcode,contact_number,version_type,beneficary_id);
    	SendSWhatsappMessageForSummaryReport(barcode,contact_number,version_type,beneficary_id);
        SendEmailForSummaryReport(barcode,email_id,version_type,beneficary_id);
    }
    function SendSWhatsappMessageForSummaryReport(barcodeno,contact_number,version_type,beneficary_id) {
    	$.ajax({
    		type: "GET",
    		url: 'SendSWhatsappMessageForSummaryReport',
    		data: {
    			barcode: barcodeno,
    			contact_number: contact_number,
    			version_type:version_type
    		},
    		async: false,
    		cache: false,
    		success: function (data) {
    			updateStatusForEmailSms(beneficary_id,data,"whatsapp",version_type);
    			alert("Sent whatsapp message successfully");
    		},
    		error: function (response) {
    			alert("Please check your nework connection");
    		}
    	});

    }
    function SendSMSForSummaryReport(barcodeno,contact_number,version_type,beneficary_id) {
    	$.ajax({
    		type: "GET",
    		url: 'SendSMSForSummaryReport',
    		data: {
    			barcode: barcodeno,
    			contact_number: contact_number,
    			version_type:version_type
    		},
    		async: false,
    		cache: false,
    		success: function (data) {
    			updateStatusForEmailSms(beneficary_id,data,"sms",version_type);
    			alert("Sent sms successfully");
    		},
    		error: function (response) {
    			alert("Please check your nework connection");
    		}
    	});

    }
    function SendEmailForSummaryReport(barcode,email_id,version_type,beneficary_id) {
    	$.ajax({
    		type: 'GET',
    		url: 'SendEmailForSummaryReport',
    		data: {
    			barcode: barcode,
    			email_id: email_id,
    			version_type:version_type
    		},
    		async: false,
    		cache: false,
    		success: function (data) {
    			if(data=="true"){
    				var dataval="Sent";
    				updateStatusForEmailSms(beneficary_id,dataval,"email",version_type);
    				alert("Sent email successfully");
    			}else{
    				var dataval="Fail";
    				updateStatusForEmailSms(beneficary_id,dataval,"email",version_type);
    				alert("Unable to send email");
    			}
    			
    		
    			
    		},
    		error: function (response) {
    			alert("Please check your nework connection");
    		}
    	});

    }
    
    function updateStatusForEmailSms(beneficary_id,data,action,version_type){
    		$.ajax({
    			type: 'GET',
    			url: 'UpdateSummaryReportSmsEmailSendStatus',
    			data: {
    				beneficary_id: beneficary_id,
    				data: data,
    				action: action,
    				version_type:version_type
    			},
    			async: false,
    			cache: false,
    			success: function (data) {
    			
    				//alert("Process done");

    			},
    			error: function (response) {
    				alert("some thing went wrong" + response);

    			}
    		});
    	}