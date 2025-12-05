<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<style>
#newform .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:28px !important;}
.basic-grey label > span{font-size:12px;}
label{width:107% !important; max-width: none !important;}
</style>
<style>
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"] {
    height: 28px !important;
}
.basic-grey label {
	display: block;
	margin: 9px 0 0 30px;
}
.error {
	color: red;
}
.basic-grey label .error {
	display: block;
	margin-left: 136px;
}
.error {
	color: red;
}
.userquery {
	height: 800px;
	margin-top: 5%
}
#AddNewEmpanelmentLead {
	background-color: #313131;
	display: none;
	height: 100%;
	left: 0;
	opacity: 0.98;
	overflow: scroll;
	position: fixed;
	top: 0;
	width: 100%;
}
</style>
<script type="text/javascript">

$("#followupDate").datepicker({
    dateFormat: 'yy-mm-dd',
    minDate: 0,
    onSelect: function(datetext){
        //var d = new Date(); // for now
        //datetext=datetext+" "+d.getHours()+": "+d.getMinutes()+": "+d.getSeconds();
    	 $('#followupTime').val('');
    	 alert("kkkk");
        $('#followupDate').val(datetext);
     }
});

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
</script> 
<div id="AddNewEmpanelmentLead" style="overflow:scroll;">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="newEmpanelmentleadform">
        <img id="corpleadformclose" src="<%= request.getContextPath()%>/images/3.png"/>
        <div class="col-4-12" >
          <h1 align="center" style="margin-bottom: 6px;">Lead Form</h1>
         <% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];   
                                     
         %>         
           <div class="fieldgroup">
          	<label><span>Contact No* :</span>
          		<input maxlength="15" type="text" placeholder="Contact No" name="contact" id="contact_no" value="" tabindex="1">	
         	</label>
          </div>
          <div class="fieldgroup">
          	<label><span>Alternate Number :</span>          	
          	<input maxlength="15" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	</label>
          </div>
          <div class="fieldgroup">
          	<label><span>Email :</span><input maxlength="100" type="text" placeholder="Email" name="email" id="email" tabindex="3"></label>
          </div>
           <div class="fieldgroup">
          	<label><span>Client Name* :</span><input maxlength="49" type="text" placeholder="Client Name" name="clname" id="client_name" tabindex="4"></label>
          </div>
          <div class="fieldgroup">
	          <label><span>City* :</span>
	            <select name="city" id="city" tabindex="5">
	              <option value="" selected>----Select------</option>
	              <c:forEach items="${allcity}" var="City">
	        	    <option value="${City}">${City}</option>
	              </c:forEach>
	            </select>
	          </label>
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
	      <div class="fieldgroup" style="display:none;">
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
	       <div class="fieldgroup" id="disableid1" style="display:none;">
          	<label><span>Disable :</span>          	
          	<select id="disableid" name="disableid" tabindex="11">
            <option value="1" selected>Enable</option>
            <option value="0">Disable</option>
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
          <div id="corpid" style="display: none;">
		    <div class="fieldgroup" style="margin-bottom: 20px;">
		          <label><span>Company name* :</span>
			       <input type="text" placeholder="Company name" name="companyname" id="companyname" tabindex="24">
		          </label>
		    </div>
		    <div class="fieldgroup" style="margin-bottom: 20px;">
		          <label><span>Number Of Employee* :</span>
			       <input type="text" placeholder="Employee no" name="empno" id="empno" tabindex="25">
		          </label>
		    </div>
		     <div class="fieldgroup" style="margin-bottom: 20px;">
		          <label><span>Designation :</span>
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
		            <select name="listsustatus" id="listsustatus" tabindex="15">
		              <option value="Assign To Insurance">Assign To Insurance</option>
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
		          <label><span>Source Thr* :</span>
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
          		  <label><span>Closure Remark* :</span><textarea type = "text" placeholder="Closure Remark" name="clrname" id="closureRemark" tabindex="18"></textarea></label>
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
          		  <label><span>FollowUp Date* :</span><input type="text" placeholder="Followup Date" name="fdatename" id="followupDate" tabindex="20"></label>
          </div>
          <div class="fieldgroup">
				<label>
					<span>FollowUp Time* :</span>
					<input type="text" id="followupTime" name="fdatetime" class="timepicker" placeholder="hh:mm" readonly="readonly" tabindex="21" >
				</label>
			</div>	
		   <div class="fieldgroup" style="display:none;">
		          <label><span>Valid/Invalid* :</span>
			        <select name="validinvalid" id="validinvalid" onchange="validCheck()" tabindex="22">
			        <option value="valid" selected>valid</option>
			        <c:forEach items="${validinvalid}" var="getvalidinvalid">        
		       		     <option value="${getvalidinvalid.key}">${getvalidinvalid.value}</option>
		              </c:forEach> 
		            </select>
		          </label>
		    </div>		   
		    <div class="fieldgroup" style="margin-bottom: 20px;display:none;">
		          <label><span>Valid/Invalid Reason* :</span>
			        <select name="validinreason" id="validinreason" tabindex="23">
			          <option value="">---Select---</option>
		            </select>
		          </label>
		    </div>		    
          	     <div class="fieldgroup" style="display:none;">
		          <label><span>Package Pitched* :</span>
		            <select name="pkg_pitched" id="pkg_pitched" tabindex="24">
		              <option value="" selected>----Select------</option>
		              <option value="NA">NA</option>
		              <c:forEach items="${getProductMaster}" var="getProductMaster">        
		       		    <option value="${getProductMaster.product_name}">${getProductMaster.product_name}</option>
		              </c:forEach>    
		            </select>
		          </label>
		   </div>   
		   <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 
           <input type="hidden" name="user" id="user" value="${loginuser}"/>
		   <input type="hidden" name="id" id="id" value=""/>
		   <input type="hidden" name="record_id" id="record_id" value=""/>
	       <input type="hidden" name="flag" id="flag">
          <div id="dtBox"></div>
         <span>&nbsp;</span><input id="popupButtonempl" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="24">
          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        </form>
      </div>
    </div>
</div>
</body>
</html>