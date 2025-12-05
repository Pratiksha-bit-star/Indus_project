<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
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
 .mainwrapper:before {
    border-right: 1px solid #e7e7e7;
} 
#close_corp:hover {
    color: darkred;
}
</style>

<div id="updateformdiv" style="overflow:scroll;display:none">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="updateForm">
       <%--  <img id="close_corp" src="<%= request.getContextPath()%>/images/3.png"/ onclick="closecorpupdate()"> --%>
       <i id="close_corp" onclick="closeFunction()" style="cursor: pointer; color: red; font-size: 15px; position: absolute; right: 200px; top: 70px;">&#x2716;</i>        <div class="col-4-12" >
          <h1 align="center" style="text-align: right; style="margin-bottom: 10px;">CORPORATE FORM</h1>
         <% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];   
         %>    
         <div class="fieldgroup">
	          	<label><span>Corporate Lead Type* :</span>
			    <select id="corpoleadtype_corpupdate" name="corpoleadtype_corpupdate" tabindex="1">    
			
				  <option value="NormalCorporate">Normal Corporate</option>
				  <option value="ColdCorporate">Cold Corporate</option>
				</select>
	          </label>
	      </div>  
         <!--  <div class="fieldgroup">
				<label><span> Record_Id* :</span>
			</div>  -->
			<input 
							type="hidden" placeholder="Record_Id" name="id"
							id="id" value="${id}" maxlength="15" tabindex="1"></label>
           <div class="fieldgroup">
				<label><span> Contact No* :</span><input 
							type="text" placeholder="Contact No" name="contact"
							id="contact_corpupdate" value="${contno}" maxlength="15" tabindex="1" readonly="readonly"></label>
			</div>
		 <div class="fieldgroup">
          	    <label><span>Alternate Number :</span>
          	           <input maxlength="10" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	    </label>
         </div>
          <div class="fieldgroup">
						<label><span>Email :</span><input
							type="text" placeholder="Email" name="email" id="email_corpupdate" 
							tabindex="3" value="${femail}" maxlength="100"></label>
		  </div>
		  <div class="fieldgroup">
						<label><span>Contact Person* :</span><input 
						type="text" placeholder="Contact Person"name="clname" id="clname_corpupdate" value="${fname}"  maxlength="100" tabindex="4" readonly="readonly"></label>
		 </div>
		 <div class="fieldgroup">
	          <label><span>City* :</span>
	            <select name="citylist" id="city_corpupdate" tabindex="5" required>
	            </select>
	          </label>
	      </div>
		 <div class="fieldgroup">
						<label><span>Source :</span>
						 <select name="source" id="source_corpupdate" tabindex="6" >
						</select> </label>
		</div>
		<div class="fieldgroup">
			<label><span>Company Name* :</span><input 
					type="text" placeholder="Company Name" name="companyname"
				    id="companyname_corpupdate" tabindex="7" value="${companyname}" maxlength="50"></label>
		</div>
		
		<div class="fieldgroup" style="padding: 3px;">
						<label><span>Number of Employees* :</span> <input
							maxlength="10" type="text" placeholder="total number of employee"
							name="empno" value="${empno}"id="empno_corpupdate" tabindex="8"> </label>
	   </div>
	   <div class="fieldgroup">
				<label><span>Designation :</span><input 
							type="text" placeholder="Designation" name="designation"
							id="designation_corpupdate"  tabindex="9" value="${designation}" maxlength="25"></label>
	   </div>
      <div class="fieldgroup">
	          	<label><span>Status* :</span>
			    <select id="status" name="status" tabindex="14">    
				  <option value="Contactable">Contactable</option>
				  <option value="Non - Contactable">Non - Contactable</option>
				</select>
	          </label>
	      </div>
	  </div>
				<div class="col-4-12">
					<div></div>
					<h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
	      
	     <div class="fieldgroup">
		          <label><span>Sub Status* :</span>
		            <select name="listsustatus" id="listsustatus" tabindex="15">
		              <option value="Assign To Corporate Sales">Assign To Corporate Sales</option>
		              <option value="Assign To Empanelment">Assign To Empanelment</option>  
					  <option value="Assign To Telesales">Assign To Telesales</option>    
		            </select>
		          </label>
		   </div>  
	      
	      <div class="fieldgroup">
						<label><span>Source Thr :</span> 
								 <select name="listSourth" id="sourth_corpupdate" tabindex="8" >
						</select> </label>
		 </div>
					 <div class="fieldgroup">
          		  <label><span>Area* : </span><input maxlength="49" type="text" placeholder="Area" name="areaname" id="areaname" maxlength="15" tabindex="17" required oninput="validateStringInput(this)"></label>
           </div>
            <div class="fieldgroup">
          		  <label><span>Closure Remark* :</span><textarea type = "text" placeholder="Closure Remark" name="query" id="query" maxlength="190" tabindex="18" required></textarea></label>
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
          		  <label><span>FollowUp Date* :</span><input type="text" placeholder="Followup Date" name="fdatename" id="followupDate1" tabindex="20"></label>
          </div>
          <div class="fieldgroup">
				<label>
					<span>FollowUp Time* :</span>
					<input type="text" id="followupTime_corp" name="fdatetime" class="timepicker" placeholder="hh:mm"  tabindex="21" readonly="readonly" required>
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
	           
     <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 
		  
          <div id="dtBox"></div>
         <span>&nbsp;</span><input id="btncorpupdate" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="24">
          <label id="submitButtonWaitCorp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        
        
        <img id="loadingImage" style="position: fixed; top: 50%; left: 50%; display: none;" src="https://iconnect.indushealthplus.com/LMS/images/loading2.gif">
        
        </form >
        <style>
        .invalid-field {
               border: 2px solid red !important;
           }
        </style>
        <script>
       
        function closeFunction() {
        	  /*   var contentBox = document.getElementById("AddNewLeadForm");
        	    if (contentBox) {
        	        contentBox.style.display = "none"; // Hide the content box
        	    } */
        	    document.getElementById('updateformdiv').style.display = "none";
        	    $('#tableContainer').css('display','block');
        		$(".pageheader").css('display','block');
        		$(".leftpanel").css("display","block");
        		$(".mainwrapper").css('background-color','white');
        		var styleElem = document.head.appendChild(document.createElement("style"));

        		styleElem.innerHTML = ".mainwrapper:before {border-right: 1px solid #e7e7e7 !important;}";
        	}
        function validateStringInput(input) {
            // Regular expression to match only alphabetic characters (letters)
            var regex = /^[A-Za-z]+$/;

            if (!regex.test(input.value)) {
                // If the input does not match the regex, clear the value
                input.value = input.value.replace(/[^A-Za-z]+/g, '');
            }
        }
        $(document).ready(function() {
        	$("#btncorpupdate").click(function() {
        		 var form = $('#updateForm');
        		 form.find('.invalid-field').removeClass('invalid-field');
        		 var isValid = true;
        		 form.find('[required]').each(function() {
        	            if (!$(this).val()) {
        	                isValid = false;
        	                $(this).addClass('invalid-field');
        	                //$(this).setCustomValidity('');
        	                // You can customize the error message for each field like this:
        	                // this.setCustomValidity('This field is required.');
        	            }
        	        });
   	 		  if(form.valid())
   	 		  {
   	 		    $('#loadingImage').show();
   	 			$.ajax({
	    	      	  url: "CorpUpdatefeedback",
	    	      	  type: "POST",
	    	      	  data:$('#updateForm').serialize(),
	    	      	  success:function(){
	    	      	    alert("Lead Updated Successfully");
	    	        	location.reload();
	    	      	    $("#updateForm").trigger("reset");
	    	      	   	document.getElementById('updateformdiv').style.display = "none";
	    	      	    $('#tableContainer').css('display','block');
	    	      		$(".pageheader").css('display','block');
	    	      		$(".leftpanel").css("display","block");
	    	      		$(".mainwrapper").css('background-color','white');
	    	      		 $('#loadingImage').hide(); 
	    	      	            // Whatever you want to do after the form is successfully submitted
	    	      	  },
	    	      	error: function ( response ) 
	     	       {     
	     	          $('#loadingImage').hide(); 
	     	       }
	    	      });
   	 		  }
   	 		  else{
   	 			  alert("Please Fill All Details");
   	 		  }
        	});
        	
        })
        </script>
      </div>
    </div>
</div>

<!-- ------------------- End New Form ------------------------------------------------------------- -->   
</body>
</html>