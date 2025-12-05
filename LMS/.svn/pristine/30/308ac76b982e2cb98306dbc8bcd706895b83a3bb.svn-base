<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script type="text/javascript">
<% 
    String userName = (String) request.getSession().getAttribute("userName");
    if (userName == null || userName.isEmpty()) {
        request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
    }
%>
var headers = ["Edit", "Update Date", "Next Followup Date", "Current Followup Type", "Next Followup Type", "No Of Followups", "Feedback", "Contact Person","CME / Doctor Ref /Personal Ref","Contact No", "Company Name",  "Email Id","Country", "City", "How Can We Help", "Current Assignee", "Status of Enquiry", "Substatus", "Lead Arrival Date", "Inquiry Type", "Source", "Source Through","Health_Care_Type", "Sources Site", "Updated By"];
var data = ["lmsRecordId", "updatedDate", "followupDate", "followup_type", "next_followup_type", "no_of_followups", "closerremark", "fullName", "cmename","contactNo", "company_name",  "emailId","Country" ,"city", "query", "assignto", "enquirystatus", "substatus", "createdDate", "inquiry_type", "source", "sourceThrough","HEALTH_CARE_TYPE", "sourceSite", "updatedBy"];

jQuery(document).ready(function() {
    $("#b2b").addClass("active");
    loadB2BData('getB2BLeadFollowUp.htm');

    $(document).on('click', '.selectLead', function(event) {
        window.open("View_Status.htm?Id=" + this.id, 'newwindow', 'width=1220, height=800, top=80, left=75, dialog=yes, scrollbars=yes, location=no, resizable=no, directories=no, titlebar=no, toolbar=no, status=no, menubar=no');
        $("[name=" + $(this).prop('name') + "]").prop("checked", false);
        $(this).prop("checked", true);
    });
});

function loadB2BData(link) {
    var datatableColumns = headers.map(function(header, index) {
        return {"title": header, "data": data[index]};
    });

    var str = $("#validateform").serialize();
    $('#loadingImage').show();

    $.ajax({
        type: "GET",
        dataType: 'json',
        url: link,
        data: str,
        success: function(response) {
            if (response.length > 0) {
                getDatatable(datatableColumns, response);
            } else {
                $('#tableContainer').html('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
            }
            $('#loadingImage').hide();
        },
        error: function(response) {
            reloadIfSessionTimeout(response);
            $('#loadingImage').hide();
            showErrorText();
        }
    });
}

function getDatatable(datatableColumns, response) {
    $('#tableContainer').html('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
    var table = $('#exRowTable').DataTable({
        "columnDefs": [
            {
                "data": null,
                "defaultContent": "N/A",
                "targets": "_all"
            },
            {
                "targets": 0,
                "render": function(data, type, row) {
                    return row.lmsRecordId ? '<a href="javascript:void(0)" class="selectLead" id=' + row.lmsRecordId + '><input type=radio name=checkbutton></a>' : '';
                }
            },
            {
                "targets": headers.indexOf("Sources Site"),
                "render": function(data, type, full, meta) {
                    return data ? '<a href="' + data + '">' + data + '</a>' : 'N/A';
                }
            },
            {
                "targets": headers.indexOf("Source Through"),
                "render": function(data, type, full, meta) {
                    return data ? '<a href="' + data + '">' + data + '</a>' : 'N/A';
                }
            }
        ],
        "paging": true,
        "responsive": false,
        "autoWidth": false,
        "scrollY": 500,
        "scrollX": true,
        "data": response,
        "columns": datatableColumns,
        "bSort": true,
        "order": [[1, 'desc']],
        "stateSave": false,
        "bDestroy": true,
        "pageLength": 100,
        "bProcessing": true,
        "deferRender": true
    });

    $('a').click(function() {
        $(this).attr('target', '_blank');
    });
}
</script>

<h4 class="pageHeader">B2B Follow Up Master</h4>
<div class="mainpanel">
    <form id="validateform" method="GET" action="./exportB2BLeadfollowup.xls">
        <div class="pageheaderforsearch" id="pageheader1" style="height: 145px;">
            <div class="media">
                <div class="media-body">
                    <div class="col-3-12">
                        Start Date
                        <div class="input-group">
                            <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" /> 
                            <span class="input-group-addon datepicker1">
                                <a href="#" onclick="$('#datepicker').datepicker('show'); return false">
                                    <i class="glyphicon glyphicon-calendar"></i>
                                </a>
                            </span>
                        </div>
                    </div>
                    <div class="col-3-12">
                        End Date
                        <div class="input-group">
                            <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly" /> 
                            <span class="input-group-addon">
                                <a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
                                    <i class="glyphicon glyphicon-calendar"></i>
                                </a>
                            </span>
                        </div>
                    </div>
                    <div class="col-2-12" style="width: 33%;">
                        <br>
                        <input type="button" class="btn btn-primary" id="GetData1" onclick="loadB2BData('getB2BLeadFollowUp.htm');" value="Get Data">
                        <input type="submit" class="btn btn-primary" id="agencyExportDate" onclick="exportData('/B2BGenetics/exportB2BLeadfollowup.htm');" value="Export Data">
                    </div>
                </div>
            </div>
            <div class="media">
                <div class="media-body">
                    <div class="col-3-12">
                        Team Member
                        <div class="input-group">
                            <select class="form-control" name="caller_name" id="caller_name">
                                <option value="" selected>All</option>
                                <c:forEach items="${listEmpUname}" var="caller">
                                    <c:set var="callerName" scope="session" value="${caller.value}"/>
                                    <c:choose>
                                        <c:when test="${callerName eq loginuser}">
                                            <option selected value="${caller.key}">${caller.key}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${caller.key}">${caller.key}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                            <span class="input-group-addon"></span>
                        </div>
                    </div>                             
                </div>
            </div>
        </div>
    </form>
    <img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="<%=context%>/images/loading2.gif">
    <div class="contentpanel">
        <div id="tableContainer" class="panel panel-primary-head">
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
    </div>
</div>
