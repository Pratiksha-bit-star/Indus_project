<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<style>
#newform .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:28px !important;}
.basic-grey label > span{font-size:12px;}
label{width:107% !important; max-width: none !important;}
.modal-body.block-overflow {overflow: scroll;max-height: 500px;}
.custom-model {background: #000c;}
/* Table css*/
.CSSTableGenerator th{text-align: center;margin: 0px !important;color: #fff !important; background-color: #038ad3!important;font-weight: bold}
.CSSTableGenerator {
	margin:0px;padding:0px;
	border:1px solid #ccc;
	margin:0px 0px 0px;
	
	-moz-border-radius-bottomleft:0px;
	-webkit-border-bottom-left-radius:0px;
	border-bottom-left-radius:0px;
	
	-moz-border-radius-bottomright:0px;
	-webkit-border-bottom-right-radius:0px;
	border-bottom-right-radius:0px;
	
	-moz-border-radius-topright:0px;
	-webkit-border-top-right-radius:0px;
	border-top-right-radius:0px;
	
	-moz-border-radius-topleft:0px;
	-webkit-border-top-left-radius:0px;
	border-top-left-radius:0px;
}.CSSTableGenerator table tbody {
    border-collapse: collapse;
        border-spacing: 0;
	width:100%;
	height:100%;
	margin:0px;padding:0px;
}.CSSTableGenerator tr:last-child td:last-child {
	-moz-border-radius-bottomright:0px;
	-webkit-border-bottom-right-radius:0px;
	border-bottom-right-radius:0px;
}
.CSSTableGenerator table tbody  tr:first-child td:first-child {
	-moz-border-radius-topleft:0px;
	-webkit-border-top-left-radius:0px;
	border-top-left-radius:0px;
}
.CSSTableGenerator table tbody  tr:first-child td:last-child {
	-moz-border-radius-topright:0px;
	-webkit-border-top-right-radius:0px;
	border-top-right-radius:0px;
}.CSSTableGenerator tr:last-child td:first-child{
	-moz-border-radius-bottomleft:0px;
	-webkit-border-bottom-left-radius:0px;
	border-bottom-left-radius:0px;
}.CSSTableGenerator tr:hover td{
	
}
.CSSTableGenerator tr:nth-child(odd){ background-color:#f4f4f4; }
.CSSTableGenerator tr:nth-child(even)    { background-color:#c2dee9; }.CSSTableGenerator td{
	vertical-align:middle;
	width:200px;
	border:1px solid #ccc;
	border-width:0px 1px 1px 0px;
	text-align:center;
	padding:7px;
	font-size:13px;
	font-weight:normal;
	color:#363636;
}.CSSTableGenerator tr:last-child td{
	border-width:0px 1px 0px 0px;
}.CSSTableGenerator tr td:last-child{
	border-width:0px 0px 1px 0px;
}.CSSTableGenerator tr:last-child td:last-child{
	border-width:0px 0px 0px 0px;
}
.CSSTableGenerator tr:first-child td{
	background:-o-linear-gradient(bottom, #089de3 5%, #089de3 100%);	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #089de3), color-stop(1, #089de3) );
	background:-moz-linear-gradient( center top, #089de3 5%, #089de3 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3", endColorstr="#089de3");	background: -o-linear-gradient(top,#089de3,089de3);
	background-color:#089de3;
	border:0px solid #ccc;
	text-align:center;
	border-width:0px 0px 1px 1px;
	font-size:14px;
	font-weight:bold;
	color:#ffffff;
}
.CSSTableGenerator tr:first-child:hover td{
	background:-o-linear-gradient(bottom, #089de3 5%, #089de3 100%);	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #089de3), color-stop(1, #089de3) );
	background:-moz-linear-gradient( center top, #089de3 5%, #089de3 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3", endColorstr="#089de3");	background: -o-linear-gradient(top,#089de3,089de3);
	background-color:#089de3;
}
.CSSTableGenerator tr:first-child td:first-child{
	border-width:0px 0px 1px 0px;text-align:center !important;
}
.CSSTableGenerator tr:first-child td:last-child{
	border-width:0px 0px 1px 1px;
}
/*end table css */
table tr td{
padding:5px;	
}
.custom-model .modal-header {
    min-height: 16.43px;
    padding: 15px;
    border-bottom: 1px solid #e5e5e5;
}
.custom-model .modal-title {
    font-size: 20px!important;
    color: #333;
}
.custom-model .modal-header .close {
    opacity: 1!important;
    background: #ba2227!important;
    padding: 3px 6px!important;
    color: #fff;
}
.fieldgroup {
    position: relative;
}
#userStatus {
    position: absolute;
    top: 8px;
    right: 15px;
}
</style>
 <script type="text/javascript">
$( document ).ready(function() {
	$("#familyDiv").show();
});
function corpcheck(optionselect){

   var subst = optionselect.value; 
    
   if(subst == 'Assign To Corporate Sales' || subst == 'Assign To UaeCorporate')
   {
    	$("#corpid").show();
    	$("#familyDiv").hide();
    	$("#agegenderid").hide();
    	document.getElementById("listSourth").value=$this.parent().siblings('td').eq(3).text(); 
	 	if(document.getElementById("listSourth").value=="CORPORATE_UAE"){
	 		DistributeToUaeCorpoAdmin();
	 	}
	 	else{
	 		DistributeToCorpoAdmin();
	 	}
      
    	
   } else if(subst == 'Assign To Insurance'){
        $("#corpid").show();
        $("#familyDiv").hide();
        $("#familyDiv").hide();
    	$("#agegenderid").hide();
        DistributeToEmplAdmin();
   } else {  
	   $("#corpid").hide();
	   $("#familyDiv").show();
    	$("#agegenderid").show();
    	$("#automailerid").hide();
    	var uservalue= document.getElementById("user").value; 
    	document.getElementById("dislistemp").value= uservalue;
		loadAutoMailerData(subst);
   }
}
function validReasonCheck(optionselect){

	   var validInvalidReason = optionselect.value; 
	    
	   if(validInvalidReason == 'Sale done')
	   {
		   var record_id;
		   var sPageURL = window.location.pathname.substring(context.length + 1);
			 if(sPageURL == 'EditLeads.htm'){
				  record_id= document.getElementById("record_id").value; 
			 }else{
				 record_id= document.getElementById("id").value;  
			 }
		  
		   getsaledonecount(record_id);
	   
	   }
		
	}
function familycheck(optionselect){
	   var pval = optionselect.value; 
	   if(pval == 'Yes'){
		  $("#famcountid").show();    	
	   } else {
		  $("#famcountid").hide();
	   }
}
function loadAutoMailerData(flag)
{
  $.ajax({
 	          type:'GET',
 	           dataType: 'json',
 	 	       url: 'getAutomailerSubStatus',
 	 	       dataType:'JSON',
 	 	       data: "Subsvalue="+flag,
 	 		   success: function(data) 
 	 		   { 
 	 			  
 	 			  	if(data == "false"){
 	 			  		$("#automailerid").hide();
 	 				 	$("#Mail_sub_type").hide();
 	 			   	} else if(data.length == 0) {
 	 			   		alert("This offer is already expired please select another offer.");
	 	 			   	$("#automailerid").hide();
 	 				 	$("#Mail_sub_type").hide();
 	 			   	} else {
 	 			     	$("#Mail_sub_type").empty();
	 	 			   	$.each(data, function (index, optiondata) {
 	 						$("#Mail_sub_type").append("<option value='" + data[index] + "'>" +data[index]+ "</option>");
 	 	        		});
	 	 				$("#closureRemark").val(flag +"-" + $("#Mail_sub_type").val());
	 	 				$("#automailerid").show();
 	 				 	$("#Mail_sub_type").show();
 	 			   	}
 	 		   },
	 	 	    error: function( response )
	 		    {
	 			  if(response.status==500) {
	 				  $("#actionInfo").text("Action cannot be performed.");
	 	         }
	 		  }
 	 	    
 	 	    }); 

}
function checkproduct(optionselect){
	   var pval = optionselect.value;
	   if(pval == 'Indus Sanitizer'){
	   $("#sanitizer_details").show(); 
	   }else{
	    $("#sanitizer_details").hide(); 
	    }
	    }
</script> 

<div id="AddNewLeadForm" style="overflow:scroll;">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="newform">
       <%--  <img id="close" src="<%= request.getContextPath()%>/images/3.png"/> --%>
        <i id="close" onclick="closeFunction()" style="cursor: pointer; color: red; font-size: 15px; position: absolute; right: 200px; top: 60px;" >&#x2716;</i>
        <div class="col-4-12" >
          <h1 align="center" style="margin-bottom: 6px;">User Query Form</h1>
         <% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];   
         %>         
           <div class="fieldgroup">
          	<label>
          	<div><input id=showHisId type=radio name=showHisId  onclick="showHistoryLead('getHistory.htm');"/></div>
          		<span>Contact No* :</span>
          		<input maxlength="20" type="text" placeholder="Contact No" name="contact" id="contact_no" value="" tabindex="1">
          	<div id="userStatus"></div>          		        		
          	</label>
           </div>
          <div class="fieldgroup">
          	<label><span>Alternate Number :</span>          	
          	<input maxlength="20" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	</label>
          </div>
          <div id="emailid">
          <div class="fieldgroup">
          	<label><span>Email :</span><input maxlength="100" type="text" placeholder="Email" name="email" id="email" tabindex="3"></label>
          </div>
          </div>
           <div class="fieldgroup">
          	<label><span>Client Name* :</span><input maxlength="49" type="text" placeholder="Client Name" name="clname" id="client_name" tabindex="4"></label>
          </div>
          <div class="fieldgroup">
	          <label><span>City* :</span>
	            <select name="city" id="city" tabindex="5">
	              <option value="" selected>----Select------</option>
	              <c:forEach items="${CityList}" var="City">
	        	    <option value="${City}">${City}</option>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	      <div class="fieldgroup">
          	<label><span>Pincode* :</span>          	
          	<input maxlength="20" type="text" placeholder="Pincode" name="pincode" id="pincode" value="" tabindex="2">      	
          	</label>
          </div>
          <div class="fieldgroup">
          	  <label><span>Address* :</span><textarea maxlength="100" placeholder="Address" name="address" id="address" tabindex="6"></textarea></label>
          </div>
	      <div class="fieldgroup">
          	  <label><span>Query* :</span><textarea maxlength="699" placeholder="Query" name="query" id="query" tabindex="6"></textarea></label>
          </div>         
          <div class="fieldgroup">
	          <label><span>Source* :</span>
	            <select name="source" id="source" tabindex="7">
	              <option value="" selected>----Select------</option>
	    	      <c:forEach items="${listsour}" var="sources">
	        	    <option value="${sources}">${sources}</option>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	       <div class="fieldgroup" style="display:none;">
          	<label><span>Lead Date* :</span><input type="text" placeholder="Lead Date" name="ldate" readonly="readonly" id="datepickerLeadDate" tabindex="8" /></label>
          </div>
	      <div class="fieldgroup">
	          <label><span>Caller Name* :</span>
	            <select name="callerlist" id="callerlist" tabindex="9">
	            <%if(getnamepage.equals("EditLeads")){%>
	            	<c:forEach items="${distby}" var="caller">
	        	    <option value="${caller}">${caller}</option>
	                </c:forEach>
	            <%}else{%>
	             <option value="${loginuser}">${loginuser}</option>
	            <%}%>       
	            </select>
	          </label>
	      </div>	      
          <div class="fieldgroup" style="display:none;">
	          <label><span>Distributed To* :</span>
	            <select name="dislistemp" id="dislistemp" tabindex="10">
	              <c:forEach items="${distby}" var="caller">
	              <c:choose>
                         <c:when test ="${caller eq loginuser}">
                             <option selected value="${caller}">${caller}</option>
                         </c:when>
                         <c:otherwise>
                             <option value="${caller}" >${caller}</option>
                         </c:otherwise>
                     </c:choose>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	       <div class="fieldgroup" id="disableid1">
          	<label><span>Disable :</span>          	
          	<select id="disableid" name="disableid" tabindex="11">
            <option value="0">Disable</option>
            <option value="1" selected>Enable</option>
            </select>          	
          	</label>
          </div>         
           <div id="agegenderid">
          <div class="fieldgroup" style=" padding: 3px;">
          	<label><span>Age* :</span>          	
          	<input maxlength="20" type="text" placeholder="Age" name="age" id="age" value="" tabindex="12">     	
          	</label>
          </div>
          <div class="fieldgroup">
          	<label><span>Gender* :</span>          	
          	<select id="gender" name="gender" tabindex="13">
          	<option value="" selected>Select</option>
            <option value="M" >Male</option>
            <option value="F" >Female</option>
             <option value="-" >-</option>
            </select>        
          	</label>
          </div>
          </div>
            <div class="fieldgroup" id="covid_19">
          	<label><span>Covid-19 Status :</span>          	
          	<select id="covid_19_result" name="covid_19_result" tabindex="14">
            <option  value="No">No</option>
            <option value="Yes">Yes</option>
            <option value="Low">Low</option>
            <option value="Medium">Medium</option>
            <option value="High">High</option>
            </select>      	
          	</label>
          </div> 
     
 <!-- --------Sanitizer------- -->
  <div class="fieldgroup" id="sanitizer_details" style="display:none;color:black">
			  <label><span>Indus Sanitizer :</span>
			
				<input type="text"  name="s_100_ML" id="s_100_ML" placeholder="100 ML( 100 Box Qty )" /><br />
				
				<input type="text" style=" margin-left: 136px;" name="s_200_ML" id="s_200_ML"  placeholder="200 ML( 500 Box Qty )"/> <br />
				
				<input type="text" style=" margin-left: 136px;"  name="s_500_ML" id="s_500_ML" placeholder="500 ML( 20 Box Qty )"/> <br />
				
			    <input type="text" style=" margin-left: 136px;" name="s_1_LTS" id="s_1_LTS"  placeholder="1 LTS(10 Box Qty)"/> <br />
				
			    <input type="text" style=" margin-left: 136px;" name="s_5_LTS" id="s_5_LTS" placeholder="5 LTS(2 Box Qty)"/> <br />
				
			    <input type="text" style=" margin-left: 136px;"  name="s_10_LTS" id="s_10_LTS" placeholder="10 LTS(1 Box Qty)"/>
			         	
			  </label>
			</div>	
          <div id="corpid" style="display: none;">
          
          <div class="fieldgroup">
		          <label><span>Corporate Email* :</span>
			       <input type="text" placeholder="Corporate Email" name="corporate_email" id="corporate_email" tabindex="24">
		          </label>
		    </div>
		    <div class="fieldgroup">
		          <label><span>Company name* :</span>
			       <input type="text" placeholder="Company name" name="companyname" id="companyname" tabindex="24">
		          </label>
		    </div>
		    <div class="fieldgroup">
		          <label><span>Number Of Employee* :</span>
			       <input type="text" placeholder="Employee no" name="empno" id="empno" tabindex="25">
		          </label>
		    </div>
		     <div class="fieldgroup">
		          <label><span>Designation* :</span>
			       <input type="text" placeholder="Designation" name="designation" id="designation" tabindex="25">
		          </label>
		    </div>
		    <div class="fieldgroup" style="margin-bottom: 20px;display:none" id="assigntoDiv">
		          <label><span>Assign To* :</span>
			       <select name="assignto" id="assignto" tabindex="10">
	              <c:forEach items="${listEmp}" var="caller">
	              <c:choose>
                         <c:when test ="${caller eq assignTo}">
                             <option selected value="${caller}">${caller}</option>
                         </c:when>
                         <c:otherwise>
                             <option value="${caller}" >${caller}</option>
                         </c:otherwise>
                     </c:choose>
	              </c:forEach>
	            </select>
		          </label>
		    </div>
		  </div>  
		  <%-- <div id="familyDiv" style="display:none">
		  <% if("QuickLeads".equalsIgnoreCase(getnamepage)) { %> 
		   <div class="fieldgroup faclass">
          	<label><span>Family Package Pitched* :</span> <!--  Family Package Pitched*:      --> 	
          	<select id="pkg_pitched_status" name="pkg_pitched_status" tabindex="13" onchange="familycheck(this)">
          	<option value="" selected>Select  Yes / No</option>
            <option value="Yes" >Yes</option>
            <option value="No" >No</option>
            </select>        
          	</label>
          </div>
          <div class="fieldgroup" id=famcountid style="display: none;">
		          <label><span >Count *:</span>
			       <input type="text" placeholder="Count" name="pkg_pitched_count" id="pkg_pitched_count" tabindex="12">
		          </label>
		    </div>  
		  <%}%>
          </div>   --%>          
        </div>
        <div class="col-4-12" ><div></div>
          <h1 align="center" style="margin-bottom: 6px;">Feedback Form</h1>
          <div class="fieldgroup">
	          	<label><span>Status* :</span>
			    <select id="status" name="status" tabindex="14">    
				  <option value="Contactable">Contactable</option>
				  <option value="Non - Contactable">Non - Contactable</option>
				</select>
	          </label>
	      </div>
	      <div class="fieldgroup">
		          <label><span>Sub Status* :</span>
		            <select name="listsustatus" id="listsustatus" tabindex="15" onchange="corpcheck(this)">
		              <option value="" selected>----Select------</option>
		              <option value="">Other</option>
		              <c:forEach items="${listsustatus}" var="subStatus">
		                <option value="${subStatus}">${subStatus}</option>
		              </c:forEach>
		            </select>
		          </label>
		   </div>
		   <div id="automailerid" style="display:none;">
		    <span class="fieldgroup">
		          <label>
		          <span>Mail Sub Type :</span>
					<select id="Mail_sub_type"  name="Mail_sub_type" tabindex="8">
					 <option value="" selected>----Select------</option>
			        </select>
		          </label>
		    </span>
		    </div>
		   <div class="fieldgroup">
		          <label><span>Source Through* :</span>
		            <select name="listSourth" id="listSourth" tabindex="16">
		              <option value="" selected>----Select------</option>
		              <c:forEach items="${listSourth}" var="sourceThr">        
		       		    <option value="${sourceThr}">${sourceThr}</option>
		              </c:forEach>    
		            </select>
		          </label>
		   </div>
		   <div class="fieldgroup">
          		  <label><span>Area* : </span><input maxlength="49" type="text" placeholder="Area" name="areaname" id="area" tabindex="17"></label>
           </div>
          <div class="fieldgroup">
          		  <label><span>Closure Remark* :</span><textarea type="text" placeholder="Closure Remark" name="clrname" id="closureRemark" tabindex="18"></textarea></label>
          </div>
          <div class="fieldgroup">
          		  <label><span>Booking Date* :</span><input maxlength="49" type="text" placeholder="Booking Date" name="bookingdate" id="bookingDate" tabindex="17"></input></label>
          </div>
          <div class="fieldgroup">
		          <label><span>Close/Open* :</span>
		            <select name="openclose" id="openclose" tabindex="19">
		              <option value="open">Open</option>
		              <option value="close">Close</option>
		            </select>
		          </label>
		  </div>
          <div class="fieldgroup">
          		  <label><span>Follow up Date* :</span><input type="text" placeholder="Followup Date" name="fdatename" id="followupDate" tabindex="20"></label>
          </div>
          <div class="fieldgroup">
				<label>
					<span>Follow up Time* :</span>
					<input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" tabindex="21"  >
				</label>
			</div>	
		   <div class="fieldgroup">
		          <label><span>Valid/Invalid* :</span>
			        <select name="validinvalid" id="validinvalid" onchange="validCheck()" tabindex="22">
			        <c:forEach items="${validinvalid}" var="getvalidinvalid">        
		       		     <option value="${getvalidinvalid.key}">${getvalidinvalid.value}</option>
		              </c:forEach> 
		            </select>
		          </label>
		    </div>		   
		    <div class="fieldgroup">
		          <label><span>Closure Reason* :</span>
			        <select name="validinreason" id="validinreason" onchange="validReasonCheck(this)" tabindex="23">
			          <option value="" selected>---Select---</option>
			          <option value="">Other</option>
		            </select>
		          </label>
		    </div>	
		        <div class="fieldgroup"  id="SaleDoneAmt" style="margin-bottom: 20px;display: none;">
		          <label><span>Sale Done Amount *:</span>
			       <input type="text" placeholder="Sale Done Amount" maxlength="10" name="sale_done_amount" id="sale_done_amount" tabindex="24">
		          </label>
		    </div>	    
            <div class="fieldgroup">
		          <label><span>Package Pitched* :</span>
		            <select name="pkg_pitched" id="pkg_pitched" tabindex="25" onchange="checkproduct(this)">
		              <option value="" selected>----Select------</option>
		              <option value="NA">NA</option>
		              <c:forEach items="${getProductMaster}" var="getProductMaster">        
		       		    <option value="${getProductMaster.product_name}">${getProductMaster.product_name}</option>
		              </c:forEach>    
		            </select>
		          </label>
		     </div> 
		    <div class="fieldgroup">
		          <label><span>Rate Customer* :</span>
		            <select name="rateCust" id="rateCust" tabindex="26" required>
		              <option value="" selected>----Select------</option>
		           			<option value="Not Interested">Not Interested</option>
							<option value="Not Sure">Not Sure</option>
							<option value="Interested">Interested</option>
							<option value="No Response">No Response</option>  
		            </select>
		          </label>
		   </div> 
		   <input type="hidden" name="PriorityLead" id="PriorityLead" value=""/>    
		   <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 
           <input type="hidden" name="user" id="user" value="${loginuser}"/>
		   <input type="hidden" name="id" id="id" value=""/>
		    <input type="hidden" name="member_id" id=member_id value="" />
		   <input type="hidden" name="record_id" id="record_id" value=""/>
	       <input type="hidden" name="flag" id="flag">
          <div id="dtBox"></div>
         <span>&nbsp;</span><input id="popupButton" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="24">
          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        </form>
      </div>
    </div>
</div>
<div id="myModal1" class="modal custom-model" role="dialog"></div>
<div id="myModal2" class="modal custom-model" role="dialog"></div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   
</body>
</html>