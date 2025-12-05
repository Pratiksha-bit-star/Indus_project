<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script type="text/javascript">
<% String userName = (String)request.getSession().getAttribute("userName");
if(userName == null || userName.isEmpty())
{
	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
}
%>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["Edit","Update Date","Next Followup Date","Current Followup Type","Next Followup Type","No Of Followups","Feedback","Contact Person","Contact No","Company Name","Designation","Email Id","City","No.Of.Employees","Query","Current Assignee","Assignee Name","Coverage Location","Product Name","Sub Product Name","Contract Value","Status of Enquiry","Reason for Status of Enquiry","Substatus","Lead Arrival Date",
                      "MO Corporate ID", "Inquiry Type","Source","Source Through","Sources Site","Lead From","UTM Source","UTM Medium","UTM Campaign","UTM Term","UTM Group","UTM Device","Updated By","To","CC","Subject","Body"];
       var data    = ["lmsRecordId","updatedDate","followupDate","followup_type","next_followup_type","no_of_followups","closerremark","fullName","contactNo", "company_name","designation","emailId","city","no_of_emp","query","assignto","createdby","coverage_location","product","subproduct","contract_value","enquirystatus","statusreason","substatus","createdDate",
                      "mo_corporate_id","inquiry_type","source","sourceThrough","sourceSite","referer","utm_source","utm_medium","utm_campaign","utm_term","utm_group","utm_device","updatedBy","sendTo","cc","subject","body"];
     
       jQuery(document).ready(function() {
           $("#corporate").addClass("active");
           loadUaeCorporateData("getUaeCorporateLeadFollowUp.htm");
           $(document).on('click', '.selectLead', function(event) {
               window.open("UaeCorpoUpdateFeedback.htm?Id=" + this.id, 'newwindow', 'width=1220, height=800,top=80,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
               $("[name=" + $(this).prop('name') + "]").prop("checked", false);
               $(this).prop("checked", true);
           });

       });

       function loadUaeCorporateData(link) {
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
                       datatableColumns.push();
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
                           "visible": false
                       },
                       {
	  	                   "data": "Source Site",
	  	        	       "targets": 29,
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
	    	        	       "targets": 30,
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
                       [1, 'desc']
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
    </script>
<h4 class="pageHeader">Uae Corporate Follow Up Master</h4>
<div class="mainpanel">
   <form id="validateform" method="GET"
      action="./exportUaeCorporateLeadfollowup.xls">
      <div class="pageheaderforsearch" id="pageheader1" style="height: 145px;">
         <div class="media">
            <div class="media-body">
               <div class="col-3-12 ">
                  Start Date
                  <div class="input-group">
                     <input type="text" class="form-control" placeholder="mm/dd/yyyy"
                        id="datepicker" name="startdate" readonly="readonly" /> <span
                        class="input-group-addon datepicker1"><a href="#"
                        onclick="$('#datepicker').datepicker('show'); return false"><i
                        class="glyphicon glyphicon-calendar"></i></a></span>
                  </div>
               </div>
               <div class="col-3-12 ">
                  End Date
                  <div class="input-group">
                     <input type="text" class="form-control" placeholder="mm/dd/yyyy"
                        id="datepicker0" name="enddate" readonly="readonly" /> <span
                        class="input-group-addon"><a href="#"
                        onclick="$('#datepicker0').datepicker('show'); return false"><i
                        class="glyphicon glyphicon-calendar"></i></a></span>
                  </div>
               </div>
               <div class="col-2-12" style="width: 33%;">
                  <br>
                  <input type="button" class="btn btn-primary" id="GetData1" onclick="loadUaeCorporateData('getUaeCorporateLeadFollowUp.htm');" value="Get Data">
                  <sec:authorize url="/corporatedata">						
                     <input type="submit"  class="btn btn-primary" id="agencyExportDate" value="Export Data">
                  </sec:authorize>
               </div>
            </div>
         </div>
         <div class="media">
            <div class="media-body">
               <div class="col-3-12 ">
                  Team Member
                  <div class="input-group">
                     <select class="form-control" name="caller_name" id="caller_name">
                        <c:forEach items="${listEmpUname}" var="caller">
                           <c:set var="callerName" scope="session" value=" ${caller.value}"/>
                           <c:choose>
                              <c:when test ="${callerName eq loginuser}">
                                 <option  value="${caller.key}" selected>${caller.key}</option>
                              </c:when>
                              <c:otherwise>
                                 <option value="${caller.key}" >${caller.key}</option>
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
      <br />
   </div>
</div>