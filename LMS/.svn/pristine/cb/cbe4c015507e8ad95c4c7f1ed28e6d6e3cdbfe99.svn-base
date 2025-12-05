jQuery(document).ready(function() {
    $("#corporate").addClass("active");
    loadCorporateData('getCorporateLeads.htm');
    $("#popupButtoncorp").prop("disabled", false);

    $('#datepickerLeadDate').val(getCurrentDateAsString());

    $('#createcorporatelead').click(function() {
        showCreateCorpLeadsForm();

    });

    $('#corpleadformclose').click(function() {
    	 $('#newcorporateleadform').trigger("reset");
        $("#popupButtoncorp").prop("disabled", false);
        HideCreateCorpLeadForm();
    });

    function showCreateCorpLeadsForm() {
        document.getElementById('AddNewCorporateLead').style.display = "block";
        $('#datepickerLeadDate').val(getCurrentDateAsString());
       $("#followupDate").datepicker({
  	      dateFormat: 'yy-mm-dd',
  	      minDate: 0,
  	      onSelect: function(datetext)
  	      {
  	    	 $('#followupTime').val('');
             $('#followupDate').val(datetext);
  	      }
  	   }).datepicker('setDate', new Date());

    }

    $(document).ready(function () {
        // Initialize the datepicker
        $("#datepicker").datepicker({
          dateFormat: "mm/dd/yy"
        });

        // Set the default date to the first day of the current month
        var today = new Date();
        var firstDayOfMonth = new Date(today.getFullYear(), today.getMonth(), 1);
        $("#datepicker").datepicker("setDate", firstDayOfMonth);

        // Show the calendar popup on page load
        $("#datepicker").datepicker("show");
      });

    
    function HideCreateCorpLeadForm() {
        document.getElementById('AddNewCorporateLead').style.display = "none";
    }

    $('#popupButtoncorp').click(function() {
        var form = $('#newcorporateleadform');
       
        if (!form.valid()) {
            form.submit();
        } else {
           $("#popupButtoncorp").prop("disabled", true);
            SaveCorporateLead('addCorporateLead');
        }
    });

    var validator = $("#newcorporateleadform").validate({

        rules: {
            contact: {
                required: function() {
                    return $("#email").val().length > 0 ? false : true;
                },
                number: true,
                maxlength: 15,
                minlength: 10
            },
            alternateno: {
                number: true,
                maxlength: 15,
                minlength: 10
            },
            companyname: {
                required: true,
                stringWithspace: true
            },
            clname: {
                required: true,
                digits: false,
                stringWithspace: true
            },
            designation: {
                required: true,
                digits: false,
                stringWithspace: true
            },
            areaname: {
                required: true,
                stringWithspace: true
            },
            email: {
                required: function() {
                    return $("#contact").val().length > 0 ? false : true;

                },
                email: true
            },
            city: {
                required: true,
            },

            query: {
                required: true,

            },

            empno: {
                required: true,
                digits: true,
            },

        },
        messages: {
            contact: {
                required: 'Please Enter Mobile No.',
                number: 'Please Enter valid Cell No.',
                minlength: 'Please Enter valid Cell No.',
                maxlength: 'Please Enter No More Than 15 Digits.',
            },
            alternateno: {
                required: 'Please Enter Mobile No.',
                number: 'Please Enter valid Cell No.',
                minlength: 'Please Enter valid Cell No.',
                maxlength: 'Please Enter No More Than 15 Digits.',
            },
            areaname: "Please Enter Area",
            email: "Please Enter Email Id",
            city: "Please Select City",
            query: "Please Enter Comment",
            empno: {
                required: "Please Enter No. of Employees",
                digits: "Please enter only digits.",
            },
            clname: {
                required: "Please Enter Contact Person Name",
                required: "Please Enter Valid Contact Person Name",
                digits: "Please Enter Valid Contact Person Name",
            },
            companyname: {
                required: "Please Enter Company Name",
                stringWithspace: "Please Enter Valid Company Name",
                digits: "Please Enter Valid Company Name",
            },
            designation: "Plase Enter Designation"
        }

    });

    $(document).on('click', '.selectLead', function(event) {
        window.open("ViewStatus.htm?Id=" + this.id, 'newwindow', 'width=1220, height=800,top=80,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
        $("[name=" + $(this).prop('name') + "]").prop("checked", false);
        $(this).prop("checked", true);
    });
});

function getCurrentDateAsString() {

    var d = new Date();
    var m = (d.getMonth() + 1);
    var month = m < 10 ? ("0" + m) : m;

    var day = d.getDate();
    day = day < 10 ? ("0" + day) : day;

    var hour = d.getHours();
    hour = hour < 10 ? ("0" + hour) : hour;

    var mins = d.getMinutes();
    mins = mins < 10 ? ("0" + mins) : mins;

    var secs = d.getSeconds();
    secs = secs < 10 ? ("0" + secs) : secs;

    return d.getFullYear() + "-" + month + "-" + day + " " + hour + ": " + mins +
        ": " + secs;
}

function SaveCorporateLead(linkURL) {
    $.ajax({
        type: 'POST',
        dataType: 'json',
        Accept: 'application/json',
        url: linkURL,
        data: $("#newcorporateleadform").serialize(),
        success: function() {
            alert("Lead has been created successfully");
            $('#newcorporateleadform').trigger("reset");
            $("#AddNewCorporateLead").hide();
            $("#popupButtoncorp").prop("disabled", false);
            loadCorporateData('getCorporateLeads.htm');
        },
        error: function() {
            $("#popupButtoncorp").show();
            $("#submitButtonWaitdp").hide();
            $('#submitButtonErrordp').show();
            $("#popupButtoncorp").prop("disabled", false);
        }
    });
}

function getDatatable(datatableColumns, response) {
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

                        if (row.lmsRecordId) {
                            return '<a href="javascript:void(0)" class="selectLead" id=' +
                                row.lmsRecordId +
                                '><input type=radio name=checkbutton></a>';
                        }
                    }
                }, {
                    "targets": 1,
                    "render": function(data, type, row) {
                        if (row.lmsRecordId) {
                            return '<a href="javascript:void(0)" class="assignLead" id=' +
                                row.lmsRecordId +
                                '><input type=checkbox name=checkbuttons id=checkbuttons /></a>';
                        }
                    },
                    "visible": false
                },
                {
	                   "data": "Source Site",
	        	       "targets": 30,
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
 	        	       "targets": 31,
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
    $('a').click(function() {
  	  $(this).attr('target', '_blank');
  	});
}

// ------------------------------------ONCLICK GetData Button function call here
// ------------------
function loadCorporateData(link) {
    var datatableColumns = [];
    var str = $("#validateform").serialize();
    $('#loadingImage').show();
    $.ajax({
        type: "GET",
        dataType: 'json',
        url: link,
        data: str,
        success: function(response) {
            var flag = 1;
            for (i in response) {
                flag = i;
                datatableColumns.push({
                    "title": "Status",
                    "data": null,
                    "defaultContent": 'Pending'
                });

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
        error: function(response) {
            reloadIfSessionTimeout(response);
            $('#loadingImage').hide();
            showErrorText();
        }
    });
}

function Assign_Coporate_Lead() {
    var statuscheck;
    var sPageURL = window.location.pathname.substring(context.length + 1);
    if (!$.fn.DataTable.isDataTable('#exRowTable')) {
        alert('Please select a lead!');
        return;
    } else {
        var table = $('#exRowTable').DataTable();
        if (table.column(1).visible()) {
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
        //		 closeText: "hide",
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
	document.getElementById("assignedDialog").disabled = true;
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
                loadCorporateData('getCorporateLeads.htm');
                alert('Leads Successfully Assigned');
                location.reload();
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