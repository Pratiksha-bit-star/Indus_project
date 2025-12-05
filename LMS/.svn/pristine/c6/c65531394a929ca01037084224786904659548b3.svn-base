<%@ include file="../HeaderWithLeftPanel.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<script src="<%= context %>/js/corporateleads/FoodHandler.js"></script>

<% if (request.getParameter("status") != null && request.getParameter("status").equals("processing")) { %>
    <link href="<%= context %>/css/qpro-style.default.css" rel="stylesheet">
<% } else { %>
    <link href="<%= context %>/css/qpen-style.default.css" rel="stylesheet">
<% } %>
	
<script>
    window.onbeforeunload = function() {
        var id = document.getElementById('id').value;
        checkIfNotOpen(id, 'remove');
    };
   
    var headers = ["Record ID","Assignee Name","Source","Source Through","City","Transaction Date & Time","Name","Cell No.","Email","Query","Enquiry Type","Source Site","Lead Priority"
    	,"Payment Type"/* ,"Employee Count" */];
    	      var data    = ["RECORDID","createdBy","source","sourceThrough","COUNTRY_OF_RESIDENCE","REQUESTDATETIME","FULL_NAME","CONTACT_NO","EMAIL_ID","QUERY","inquiryType","SOURCE_LANDINGPAGE","PagePriority","PAYMENT_TYPE"/* ,"no_emp" */];
    	      

    jQuery(document).ready(function() {
        $("#new_form").hide();
        $("#LMS, #masters, #Quick_Leads, #Offline_Leads, #Transation_Report").removeClass("active");
        $("#FoodHandler_Quick_Leads").addClass("active");

        if (getUrlParameter("notify") == "notify=notification") {
            var start = $("#datepicker").val();
            var end = $("#datepicker0").val();

            var datae = new Date();
            datae.setDate(datae.getDate() - 5);

            var prevedate = (datae.getDate() < 10 ? '0' + datae.getDate() : datae.getDate()) + '-' +
                (datae.getMonth() < 9 ? '0' + (datae.getMonth() + 1) : (datae.getMonth() + 1)) + '-' +
                datae.getFullYear();

            $("#datepicker").datepicker("setDate", prevedate);
        }

        loadDataIntoTableFoodHandler('getFoodHandlerQuickLeads.htm');
    });
</script>

<h4 class="pageHeader">Food Handler Quick Leads - ${param.status == null ? "pending" : param.status}</h4>

<div class="mainpanel">
    <form id="validateFoodHandlerform" method="GET" action="exportCorporateQuickLeadsProcessing.xls">
        <div class="pageheader" id="pageheader2">
            <div class="media">
                <div class="media-body">
                    <div class="col-3-12">Start Date
                        <div class="input-group">
                            <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" />
                            <span class="input-group-addon datepicker1">
                                <a href="#" onclick="$('#datepicker').datepicker('show'); return false">
                                    <i class="glyphicon glyphicon-calendar"></i>
                                </a>
                            </span>
                        </div>
                    </div>

                    <div class="col-3-12">End Date
                        <div class="input-group">
                            <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly" />
                            <span class="input-group-addon datepicker1">
                                <a href="#" onclick="$('#datepicker0').datepicker('show'); return false">
                                    <i class="glyphicon glyphicon-calendar"></i>
                                </a>
                            </span>
                        </div>
                    </div>

                    <div class="col-3-12" style="display: none;">Query Type
                        <div class="input-group">
                            <select class="form-control" name="listEnquiryType" id="listEnquiryType">
                                <option value="all" selected>All</option>
                                <c:forEach items="${listEnquiryType}" var="listEnQry">
                                    <option value="${listEnQry}">${listEnQry}</option>
                                </c:forEach>
                            </select>
                            <span class="input-group-addon"></span>
                        </div>
                    </div>

                    <div class="col-3-12"><br>
                        <input type="button" class="btn btn-primary" id="GetData1" onclick="loadDataIntoTableFoodHandler('getFoodHandlerQuickLeads.htm');" value="Get Data" />
                        <c:choose>
                            <c:when test="${param.status != 'pending'}">
                                <input type="submit" class="btn btn-primary" id="exportdata" value="Export Data" />
                            </c:when>
                        </c:choose>
                    </div>
                </div>
            </div>
            <input type="hidden" name="status" value="${param.status}" />
        </div>
    </form>

    <div class="contentpanel">
        <div id="tableContainer" class="panel panel-primary-head leadspecial">
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
    </div>
</div>

<%@ include file="FoodHandlerUpdateForm.jsp" %>

<div id="Modal_ChatbotDetails" class="modal" role="dialog" data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>
