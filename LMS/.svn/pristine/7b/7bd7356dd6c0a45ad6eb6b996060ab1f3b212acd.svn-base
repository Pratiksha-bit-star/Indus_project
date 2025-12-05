 jQuery(document).ready(function(){
     	 $( "#corporate" ).addClass( "active" ); 
     	 loadCorporateData('getCorporateHistory.htm');
     	 
     	 $(document).on('click', '.selectLead', function(event){ 
     	        window.open("ViewStatus.htm?Id="+this.id,'newwindow','width=1220, height=800,top=80,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
     	        $("[name="+$(this).prop('name')+"]").prop("checked", false);
     		    $(this).prop("checked", true);		
     	    });
     	 
     	$('#getCorporateHistoryButton').click( function () {
    		var form = $('#validateform');
    		if(!form.valid())
    		{
    			form.submit();
    		}
    		else
            {
    			loadCorporateData('getCorporateHistory.htm');
    		}
        });
     	
       });
      
      function loadCorporateData(link) {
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
  			 for (i in response) {
                flag = i;
	            datatableColumns.push({"title":"Update", "data": null, "defaultContent": '<input type=radio name=checkbutton />'});
                datatableColumns.push({"title":"Assign Leads","data": null, "defaultContent": '<input type=checkbox name=checkbuttons id="selectLead"/>'});
        		 for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
                    datatableColumns.push({
                        "title": headers[headerIndex],
                        "data": data[headerIndex]
                    });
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
      function getDatatable(datatableColumns, response) {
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
									"render" : function(data, type, row) 
									{
										
										if (row.record_id) {
											return '<a href="javascript:void(0)" class="selectLead" id='
											+ row.record_id
											+ '><input type=radio name=checkbutton></a>';
										}
									}
								}, {
									"targets" : 1,
									"render" : function(data, type, row) {
										if (row.record_id) {
											return '<a href="javascript:void(0)" class="assignLead" id='
											+ row.record_id
											+'><input type=checkbox name=checkbuttons id=checkbuttons /></a>';
										}
									},
 									"visible" : false
 								}
 								],
 						paging : true,
 						responsive : false,
 						"autoWidth" : false,
 						"scrollY" : 500,
 						"scrollX" : true,
 						"data" : response,
 						"columns" : datatableColumns,
 						"bSort" : true,
 						order : [ [ 1, 'desc' ] ],
 						stateSave : false,
						"bDestroy" : true,
 						"pageLength" : 100,
 						"bProcessing" : true,
 						"deferRender" : true
 					});
 	    
     	} 
      
      function checkCorporateHistory() {
    	    var statuscheck;
    	    var sPageURL = window.location.pathname.substring(context.length + 1);
    	    if (!$.fn.DataTable.isDataTable('#exRowTable')) {
    	        alert('Please select a lead!');
    	        return;
    	    } else {
    	        var table = $('#exRowTable').DataTable();
    	        if (table.column(2).visible()) {
    	            var atLeastOneIsChecked = $('input[name="checkbuttons"]:checked').length > 0;
    	            $('#exRowTable tbody tr td:nth-child(2) input:checked').each(function(i, element) {
    	                var el = $(element);
    	                statuscheck = el.parent().siblings('td').eq(5).text();
    	            });
    	            if (atLeastOneIsChecked) {
    	                var str = "Assign To";
    	                showAssignForm(str);
    	            } else {
    	                alert('Please select a lead!');
    	            }
    	        }
    	        table.column(1).visible(true);
    	    }
    	}
      function showAssignForm(str) {
    	    $("#dialog-confirm").dialog({
    	        title: str,
    	        resizable: false,
    	        draggable: false,
    	        modal: true,
    	        open: function() {
    	            $(".ui-dialog").css({
    	                background: "#FFFFFF",
    	                border: "2px solid #428bca"
    	            });
    	            $('.ui-widget-overlay').css({
    	                background: "#CECECE",
    	                opacity: ".50",
    	                filter: "Alpha(Opacity=50)"
    	            });
    	        }
    	    });
    	}
      function CorporateLeadAssignFun() {
    	    var sendID = document.getElementById('recordId').value;
    	    var sel = $("#dislistCorpoemp").val();
    	    if (sel != 'default') {
    	        var userName = $('#assingedForm').serialize();
    	        $.ajax({
    	            type: "GET",
    	            dataType: 'json',
    	            url: "AssignCorpoLeadsToAnother.htm",
    	            data: "Id=" + sendID + "&" + userName,
    	            success: function(response) {
    	                $("#dialog-confirm").dialog("close");
    	                loadCorporateData('getCorporateHistory.htm');
    	                alert('Leads Successfully Assigned');

    	            },
    	            error: function(response) {
    	                reloadIfSessionTimeout(response);
    	            }
    	        });
    	    } else {
    	        alert('Please select a Caller name!');
    	    }
    	}
      
    	$(document).on('click', '.assignLead', function(event) {
    	    var recordId = document.getElementById('recordId').value;
    	    if (recordId == "") {
    	        recordId = this.id;
    	    } else {
    	        recordId = recordId + ',' + this.id;
    	    }
    	    document.getElementById('recordId').value = recordId;
    	});