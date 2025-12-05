jQuery(document).ready(function() {
	 $("#popupButtonuaecorpo").prop("disabled", false);
    $("#corpid").show();
    $("#agegenderid").hide();
    $("#uaecorporate").addClass("active");
    loadCorporateLeadData('getuaecorporateLeads.htm');

    $("#followupDate").datepicker({
        dateFormat: 'yy-mm-dd',
        minDate: 0,
        onSelect: function(datetext) {
            $('#followupTime').val('');
            $('#followupDate').val(datetext);
        }
    });

    $("#followupTime").focus(function() {
        var todayDate = new Date();
        var followUpDay = $('#followupDate').val().split('-');
        var month = todayDate.getMonth() + 1;
        var hours = todayDate.getHours();
        var minutes = todayDate.getMinutes();
        var currentTime = hours + ':' + minutes;
        if (followUpDay[2] == todayDate.getDate() && followUpDay[1] == month && followUpDay[0] == todayDate.getFullYear()) {
            $('#followupTime').datetimepicker({
                datepicker: false,
                format: 'H:i',
                step: 5,
                minTime: currentTime,
                maxTime: '20:35'
            });
        } else {
            todayDate.setHours(0, 0, 0, 0);
            $('#followupTime').datetimepicker({
                datepicker: false,
                format: 'H:i',
                step: 5,
                minTime: '8:00',
                maxTime: '20:35'
            });
        }
    });

    $("#openclose").change(function() {
        var flag = $("#openclose").val();
        if (flag === 'close') {
            $("#followupDate").datepicker('disable');
            $("#followupTime").prop('disabled', true);
        } else {
            $("#followupDate").datepicker('enable');
            $("#followupTime").prop('disabled', false);
        }
    });

    $('#datepickerLeadDate').val(getCurrentDateAsString());

    $('#createUaeCorporatelead').click(function() {

        showCreateUaeCorpoLeadsForm();

    });

    $('#corpleadformclose').click(function() {
        $('#newUaeCorporateleadform').trigger("reset");
        HideCreateUaeCorpoForm();
    });

    function showCreateUaeCorpoLeadsForm() {
        document.getElementById('AddNewUaeCorporateLead').style.display = "block";
        $('#datepickerLeadDate').val(getCurrentDateAsString());
        $('#followupDate').val(getCurrentDate);

    }

    function HideCreateUaeCorpoForm() {
        document.getElementById('AddNewUaeCorporateLead').style.display = "none";
    }

    $('#popupButtonuaecorpo').click(function() {
        var form = $('#newUaeCorporateleadform');

        if (!form.valid()) {
            form.submit();
        } else {
        	$("#popupButtonuaecorpo").prop("disabled", true);
            SaveCorporateLead('addUaeCorporateLead');
        }
    });

    var validator = $("#newUaeCorporateleadform").validate({
        rules: {
            ldate: "required",
            source: "required",
            contact: {
                required: true,
                isEndWithSpace: true,
                digits: true,
                maxlength: 15,
                minlength: 10
            },
            alternateno: {
                isEndWithSpace: true,
                digits: true,
                maxlength: 15,
                minlength: 10
            },
            query: "required",
            clname: {
                required: true,
                onlyCharacters: true,
                isEndWithSpace: true,
            },
            areaname: {
                required: true,
                isEndWithSpace: true,
            },
            clrname: "required",
            dislistemp: "required",
            city: "required",
            fdatename: "required",
            fdatetime: "required",
            callerlist: "required",
            listsustatus: "required",
            listSourth: "required",
            remark: "required",
            custdis: "required",
            pkg_pitched: "required",
            openclose: "required",

            email: {
                email: true,
                isEndWithSpace: true,
            },
            age: {
                required: true,
                digits: true,
                isEndWithSpace: true,
            },
            gender: {
                required: true,
            },
            validinreason: "required",
            companyname: {
                required: true,
                isEndWithSpace: true,
            },
            empno: {
                required: true,
                isEndWithSpace: true,
                digits: true,
                maxlength: 6,
            },
            designation: {
                isEndWithSpace: true,
            }

        },
        messages: {
            ldate: "Please Enter your Lead Date",
            source: "Please Select Source",
            contact: {
                required: 'Please Enter Mobile No.',
                number: 'Please Enter valid Cell No.',
                minlength: 'Please Enter valid Cell No.'
            },
            alternateno: {
                number: 'Please Enter valid Cell No.',
                minlength: 'Please Enter valid Cell No.'
            },
            query: "Please Eneter Query",
            areaname: {
                required: "Please Enter Areaname",
            },
            clrname: "Please Enter  Closure Remark",
            dislistemp: "Please Enter  Distributed name",
            city: "Please Select City name",
            fdatename: "Please Enter FollowUp Date",
            fdatetime: "Please Enter FollowUp time",
            callerlist: "Please Enter Caller Name",
            listsustatus: "Please Select Sub Status ",
            listSourth: "Please Select Source Through",
            remark: "Please enter Remark",
            custdis: "Please enter Customer Disposition",
            openclose: "Please enter Close/Open",
            email: "Please enter a valid email address",
            pkg_pitched: "Please Select Package Pitched",
            age: {
                required: "Please Enter Age",
                digit: "Please enter valid Age",
                range: "Age must be between 18 years to 100 years"
            },
            empno: {
                required: "Please Enter No. of Employees"
            },
            validinreason: "Please Select a Reason",
            gender: "Please Select Gender",
            clname: {
                required: 'Please Enter Client Name',
            },
            companyname: {
                required: "Please Enter Company Name",
            },
        },
    });
    jQuery.validator.addMethod("onlyCharacters", function(value,
        element) {
        var flag = false;
        var str = /^[A-Za-z ]{0,500}$/;
        if (str.test(value)) {
            flag = true;
        }
        return flag;
    }, "No Digit and special Symbol");

    jQuery.validator.addMethod("isEndWithSpace", function(value, element) {
        var CharArray = value.split('');
        var len = CharArray.length;
        for (var i = 0; i < len; i++) {
            if (CharArray[len - 1] == " ") {
                return false;
            }
        }
        return true;
    }, "Should not end with space.");

    $(document).on('click', '.selectLead', function(event) {
        window.open("UaeCorpoUpdateFeedback.htm?Id=" + this.id, 'newwindow', 'width=1220, height=800,top=80,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
        $("[name=" + $(this).prop('name') + "]").prop("checked", false);
        $(this).prop("checked", true);
    });
    $(document).on('click', '.assignLead', function(event) {
        var recordId = document.getElementById('recordId').value;
        if (recordId == "") {
            recordId = this.id;
        } else {
            recordId = recordId + ',' + this.id;
        }
        document.getElementById('recordId').value = recordId;
    });
});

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

function check() {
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

function getCurrentDate() {

    var d = new Date();
    var m = (d.getMonth() + 1);
    var month = m < 10 ? ("0" + m) : m;

    var day = d.getDate();
    day = day < 10 ? ("0" + day) : day;

    return d.getFullYear() + "-" + month + "-" + day;
}
$("#datepickerLeadDate").datepicker({
    dateFormat: 'yy-mm-dd',
    maxDate: 0,
    onSelect: function(datetext) {
        var d = new Date(); // for now
        datetext = datetext + " " + d.getHours() + ": " + d.getMinutes() + ": " + d.getSeconds();
        $('#datepickerLeadDate').val(datetext);
    }
});

function SaveCorporateLead(linkURL) {
    $.ajax({
        type: 'POST',
        dataType: 'json',
        url: linkURL,
        data: $("#newUaeCorporateleadform").serialize(),
        success: function(response) {
            $('#newUaeCorporateleadform').trigger("reset");
            $("#AddNewUaeCorporateLead").hide();
            $("#popupButtonuaecorpo").prop("disabled", false);
            loadCorporateLeadData('getuaecorporateLeads.htm');
        },
        error: function() {
            $("#popupButtonuaecorpo").show();
            $("#submitButtonWait").hide();
            $('#submitButtonError').show();
            $("#popupButtonuaecorpo").prop("disabled", false);
        }
    });
}
//---------------lead assiging function-----------------------------------------------
function CorporateUaeLeadAssignFun() {
    var sendID = document.getElementById('recordId').value;
    var sel = $("#dislistemp12").val();
    if (sel != 'default') {
        var userName = $('#assingedForm').serialize();
        $.ajax({
            type: "GET",
            dataType: 'json',
            url: "AssignUaeCorpoLeadsToAnother.htm",
            data: "Id=" + sendID + "&" + userName,
            success: function(response) {
                $("#dialog-confirm").dialog("close");
                loadCorporateLeadData('getuaecorporateLeads.htm');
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
//------------------------------------ONCLICK GetData Button function call here
function loadCorporateLeadData(link) {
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
                var sPageURL = window.location.pathname.substring(context.length + 1);
                if ((sPageURL.indexOf('LeadsReports') > -1)) {
                    datatableColumns.push({
                        "title": "Assign Leads",
                        "data": null,
                        "defaultContent": '<input type=checkbox name=selectLead id="selectLead"/>'
                    });
                }
                flag = i;
                datatableColumns.push({
                    "title": "Update",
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
        }
    });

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
}