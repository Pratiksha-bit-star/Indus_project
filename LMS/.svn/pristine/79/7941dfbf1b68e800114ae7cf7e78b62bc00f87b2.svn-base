jQuery(document).ready(function() {
	loadCorporateFeedbacktData('getCorporateFeedback.htm');
});

function loadCorporateFeedbacktData(link) {
    var str = $("#validateform").serialize();
    $('#loadingImage').show();

    $.ajax({
        type: "GET",
        dataType: 'json',
        url: link,
        data: str,
        success: function (response) {
            console.log("Response data:", response);
            $('#loadingImage').hide();

            if (!response || response.length === 0) {
                $('#tableContainer').empty().append(
                    '<table id="exRowTable" class="table table-striped table-bordered responsive">' +
                    '<tr><td>No Records Found</td></tr></table>'
                );
                return;
            }

            // Build column definitions based on headers and data arrays
            var datatableColumns = [];

            // Optional: Conditionally add checkbox column if on LeadsReports page
            var sPageURL = window.location.pathname.substring(context.length + 1);
            if (sPageURL.indexOf('LeadsReports') > -1) {
                datatableColumns.push({
                    "title": "Assign Leads",
                    "data": null,
                    "defaultContent": '<input type="checkbox" name="selectLead" class="selectLead" id="selectLead"/>'
                });
            }

            // Use headers and data arrays (defined in your JSP)
            for (var i = 0; i < headers.length; i++) {
                datatableColumns.push({
                    "title": headers[i],
                    "data": data[i]
                });
            }

            getDatatable(datatableColumns, response);
        },
        error: function (response) {
            reloadIfSessionTimeout(response);
            $('#loadingImage').hide();
        }
    });

    function getDatatable(datatableColumns, response) {
        $('#tableContainer').empty().append(
            '<table id="exRowTable" class="table table-striped table-bordered responsive"></table>'
        );

        $('#exRowTable').DataTable({
            columnDefs: [
                {
                    defaultContent: "N/A",
                    targets: "_all"
                }
            ],
            paging: true,
            responsive: false,
            autoWidth: false,
            scrollY: 500,
            scrollX: true,
            data: response,
            columns: datatableColumns,
            bSort: true,
            order: [[7, 'desc']], // Sort by created_at
            stateSave: false,
            bDestroy: true,
            pageLength: 100,
            bProcessing: true,
            deferRender: true
        });
}
}