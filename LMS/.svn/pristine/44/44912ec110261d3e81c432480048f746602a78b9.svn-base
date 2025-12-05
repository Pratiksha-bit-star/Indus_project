<%@ include file="HeaderWithLeftPanel.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%if(request.getParameter("status") != null && request.getParameter("status").equals("processing")){ %>
<link href="<%= context%>/css/qpro-style.default.css" rel="stylesheet">
<%}else{%>
 <link href="<%= context%>/css/qpen-style.default.css" rel="stylesheet">
 
<%} %>


   <script>
   
   window.onbeforeunload = function() {
		 var id=document.getElementById('id').value;
		 checkIfNotOpen(id,'remove');
	        };
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
       var headers = ["Record ID","Assignee Name","Source","Source Through","City","Transaction Date & Time","Name","Cell No.","Email","Query","OTP Verified","Enquiry Type","Source Site","Lead From","UTM Source","UTM Medium","UTM Campaign","UTM Term","UTM Group","UTM Device","Company Name","No of Emp","Designation","Lead Priority","Corporate EmailID",
         "Age","Gender","PINCODE","Slot","BookingDate","Address","MemberId","Alternate No"];
      var data    = ["RECORDID","createdBy","source","sourceThrough","CITY","REQUESTDATETIME","FULL_NAME","CONTACT_NO","EMAIL_ID","QUERY","otp","inquiryType","SOURCE_LANDINGPAGE","REFERER","utm_source","utm_medium","utm_campaign","utm_term","utm_group","utm_device","companyname","no_emp","designation","PagePriority","corporate_email",
         "age","gender","PINCODE","SLOT","BOOKING_DATE","ADDRESS","MEMBER_ID","SENT_CONTACT_REQ"];
      
          
          /* "OTP Verified",Covid 19 Status
          "100ML (100_Box_Qty)","200ML (50_Box_Qty)","500ML (20_Box_Qty)","1LTS (10_Box_Qty)",
          "5LTS (2_Box_Qty)","10LTS (1_Box_Qty)","Total Box Qty","Query" ,"QUERY"*/
          
          
          
      jQuery(document).ready(function(){
    	
    	
    	  $("#new_form").hide();
    	 	 $( "#LMS" ).removeClass( "active" );
    		 $( "#masters" ).removeClass( "active" );
    		 $( "#Quick_Leads" ).addClass( "active" );
    		 $( "#Offline_Leads" ).removeClass( "active" );
    		 $( "#Transation_Report" ).removeClass( "active" );
    		 
    		 if(getUrlParameter("notify") == "notify=notification"){	   		    	
    		    	
    		        	var start =$("#datepicker").val();
    		    	    var end =$("#datepicker0").val();    		    	    
    		    	    
    		    	    var datae = new Date();
    		    	    datae.setDate(datae.getDate()-5);
    		    	    		    	    
    		    	    var prevedate =(datae.getDate() < 10 ? ('0' + (datae.getDate())) : (datae.getDate())) + '-' + (datae.getMonth() < 9 ? ('0' + (datae.getMonth()+1)) : (datae.getMonth()+1)) + '-' + datae.getFullYear();
    		   	    		    	   		    	    
    		    	
    		    	    $( "#datepicker" ).datepicker( "setDate", prevedate);
    		    	    
    		    	    
    		    	    		    	
    		    }	
    		 loadDataIntoTable('getQuickLeads.htm');
      });
    
       
    </script>     
    
       <h4 class="pageHeader">Quick Leads - ${param.status == null ? "pending" : param.status}</h4>
       <div class="mainpanel">
        <form id="validateform" method="GET" action="exportQuickLeadsProcessing.xls">
           <div class="pageheader" id="pageheader2">
               <div class="media">
                 <div class="media-body">
                   <div class="col-3-12 ">Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate" readonly="readonly" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                    <div class="col-3-12 ">End Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate" readonly="readonly" />
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                  <div class="col-3-12">Query Type<div class="input-group">
                    <select class="form-control" name="listEnquiryType" id="listEnquiryType">
		               <option value="all" selected>All</option>
		               <c:forEach items="${listEnquiryType}" var="listEnQry">
		              <option value="${listEnQry}">${listEnQry}</option>
		         <!--    <c:choose>
		                     <c:when test="${listEnQry == 'NORMAL'}">
		                        <option value="${listEnQry}" selected>${listEnQry}</option>
		                     </c:when> 
		                     <c:otherwise>
		                        <option value="${listEnQry}">${listEnQry}</option>
		                     </c:otherwise>
		                  </c:choose> -->
		               </c:forEach>	              
		            </select><span class="input-group-addon"></span>
                   </div></div>
                   <div class="col-3-12"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadDataIntoTable('getQuickLeads.htm');" value="Get Data">&nbsp;
                   <c:choose>
		           		<c:when test="${param.status != 'pending'}">
		                	<input type="submit"  class="btn btn-primary" id="exportdata" value="Export Data" />
		                </c:when> 
		           </c:choose>              
                  </div>
                 </div>
               </div>

               <input type="hidden" name="status" value="${param.status}"/>
           </div><!-- pageheader3 -->
                             
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head leadspecial"><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
       
      
<%@ include file="New_Form.jsp" %>
<div id="Modal_ChatbotDetails" class="modal" role="dialog" data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>	
