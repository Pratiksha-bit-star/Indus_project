<%@ include file="../HeaderWithLeftPanel.jsp" %> 
<script src="<%= context%>/js/master.js"></script>
<script>
   //---------------- This variable defines the table header for the page ------------------------------------------------------------
   var headers = ["Record ID", "City", "State", "Country", "Enabled", "Department"];
    var data = ["recordid", "city", "state", "country", "enable", "department"];

$(document).ready(function() {
    $("#masterForm").validate({
        errorClass: "error",
        rules: {
            city: {
                required: true,
                minlength: 2,
                maxlength: 25,
                stringWithspace: true,
                isEndWithSpace: true,
                ckeckSpace: true
            },
            state: {
                required: true,
            },
            otherState: {
                required: true,
                minlength: 2,
                maxlength: 25,
                stringWithspace: true,
                isEndWithSpace: true,
                ckeckSpace: true
            },
            country: {
                required: true,
            },
            otherCountry: {
                required: true,
                minlength: 2,
                maxlength: 25,
                stringWithspace: true,
                isEndWithSpace: true,
                ckeckSpace: true
            }
        },
        messages: {
            city: {
                required: "Please Enter City Name"
            },
            state: {
                required: "Please Select State"
            },

            otherState: {
                required: "Please Enter State Name"
            },
            country: {
                required: "Please Select Country"
            },
            otherCountry: {
                required: "Please Enter Country Name"
            }
        },
        highlight: function(element, errorClass) {}
    });
    loadDataIntoMasterTable('getCity.htm', 'City');
    $('#state')[0].selectedIndex = 0;
    $("#state").change(function() {
        var getstate = $("#state").val();
        if (getstate == 'OTHER')
            $("#otherState").show();
        else
            $("#otherState").hide();
    });
    $('#country')[0].selectedIndex = 0;
    $("#country").change(function() {
        var getcountry = $("#country").val();
        if (getcountry == 'OTHER')
            $("#otherCountry").show();
        else
            $("#otherCountry").hide();
    });
});
</script> 
<style>
   .error {
   color:red;  
   }
</style>
<h4 class="pageHeader">City</h4>
<div class="mainpanel">
    <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2">
            <div class="media">
                <div class="media-body">
                    <div class="col-3-12 ">
                        City
                        <div class="input-group">
                            <input id="city" type="text" class="form-control" placeholder="Enter City" name="city" maxlength="25" /><span class="input-group-addon"></span>
                        </div>
                    </div>
                    <div class="col-3-12 ">
                        State
                        <div class="input-group">
                            <select class="form-control" name='state' id='state'>
                                <option value="" selected>--Select--</option>
                                <c:forEach items="${state}" var="state">
                                    <option value="${state}">${state}</option>
                                </c:forEach>
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
                    <div class="col-3-12 " id="otherState" style="display: none;">
                        Please Specify State Name
                        <div class="input-group">
                            <input id="otherState" type="text" class="form-control" placeholder="Enter State Name" name="otherState" required /><span class="input-group-addon"></span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="pageheader" id="pageheader3">
            <div class="media">
                <div class="media-body">
                    <div class="col-3-12 ">
                        Country
                        <div class="input-group">
                            <select class="form-control" name='country' id='country'>
                                <option value="" selected>--Select--</option>
                                <c:forEach items="${country}" var="country">
                                    <option value="${country}">${country}</option>
                                </c:forEach>
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
                    <div class="col-3-12 " id="otherCountry" style="display: none;">
                        Please Specify Country Name
                        <div class="input-group">
                            <input id="otherCountry" type="text" class="form-control" placeholder="Enter Country Name" name="otherCountry" required /><span class="input-group-addon"></span>
                        </div>
                    </div>
                    <div class="col-3-12 ">
                        Enabled
                        <div class="input-group">
                            <select class="form-control" name="enabled" id="enabled">
                                <option value="0" selected>False</option>
                                <option value="1">True</option>
                            </select> <span class="input-group-addon"></span>
                        </div>
                    </div>
                    <div class="col-3-12">
                            <br> <input type="button" class="btn btn-primary" id="updateRecord" onclick="sendAction('getCity.htm','update')" value="Update">&nbsp <input type="button" class="btn btn-primary" id="insertRecord" onclick="sendAction('getCity.htm','insert')" value="Insert">
                        </div>
                </div>
            </div>
        </div>
        <sec:authorize url="/masterDeptDropBox">
            <div class="pageheader" id="pageheader2">
                <div class="media">
                    <div class="media-body">
                        <div class="col-3-12">
                            Department
                            <div class="input-group">
                                <select class="form-control" name='department' id='department'>
                                    <c:forEach items="${getDept}" var="getDept">
                                        <option value="${getDept.dept}">${getDept.dept}</option>
                                    </c:forEach>
                                </select> <span class="input-group-addon"></span>
                            </div>
                        </div>
                                                
                        <br>
                        <div>
                            <br>
                            <label style="margin-top: 5px;" id="actionInfo"></label>
                        </div>
                    </div>
                </div>
            </div>
       </sec:authorize> 
        <input type="hidden" name="recordID" id="recordID">
    </form>
    <img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="../images/loading2.gif">
    <div class="contentpanel">
        <div id="tableContainer" class="panel panel-primary-head">
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
        </div>
        <br />
    </div>
</div>
<%@ include file="../New_Form.jsp"%>