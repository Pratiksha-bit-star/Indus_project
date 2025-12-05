<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<script>

function setData(text){
	
	var source = text.value;
	optionsHTML = [];
	
	var firstSelect = document.getElementById("activityid");
	
	$.ajax({
		
		type:"GET",
		url:"activitytype.htm?activitytype="+source,
		success:function(response){	
			
			response = JSON.parse(response);
			
			for(var i in response){		
								
				optionsHTML.push("<option value=\"" + response[i] + "\">" + response[i] + "</option>");				
			}
			
			firstSelect.innerHTML = optionsHTML.join('\n');
			
		}
	});	
}
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}
</script>


<style>
#newformpa .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:28px !important;}
.basic-grey label > span{font-size:12px;}
label{width:107% !important; max-width: none !important;}
.basic-grey label {
    display: block;
    margin: 9px 0 0 30px;
} 
.error{color:red;}
.basic-grey label .error{
    display: block;
   margin-left:120px;
} 
.userquery
{
   height: 539px;
   margin-top: 5%
}

/* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#registerform{  background-color: #313131;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.98;
    overflow: scroll;
    position: fixed;
    top: 0;
    width: 100%;}
/* .basic-grey label {
    display: block;
    margin: 9px 0;
} */
</style>
</div><!-- mainwrapper -->
</section> 

<div id="registerform" style="overflow:scroll;">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="addphcform">
        <img id="phcleadformclose" src="<%= request.getContextPath()%>/images/3.png"/>
        <div class="col-4-12" >
          <h1 align="center" style="margin-bottom: 6px;">Pre Registeration</h1>
               
          <div class="fieldgroup">
          	  <label><span>First Name* :</span><input type="text" placeholder="first name" name="first_name" id="first_name" tabindex="1" onkeypress="return AvoidSpace(event)"/></label>
         </div> 
          
           <div class="fieldgroup">
          	  <label><span>Last name* :</span><input type="text" placeholder="last name" name="last_name"  id="last_name" tabindex="2" onkeypress="return AvoidSpace(event)" /></label>
         </div> 
          
           <div class="fieldgroup">
          	  <label><span>Contact No* :</span><input type="text" placeholder="mobile no" name="mobile"  id="mobile" tabindex="3" Maxlength="15" onkeypress="return AvoidSpace(event)"/></label>
         </div> 
          
          <div class="fieldgroup">
          	  <label><span>Email* :</span><input type="text" placeholder="email" name="email"  id="email" tabindex="4"onkeypress="return AvoidSpace(event)" /></label>
         
          </div> 
          
          <div class="fieldgroup">
          	  <label><span>Occupation :</span><input type="text" placeholder="Occupation" name="occupation"  id="occupation"maxlength="50" tabindex="5" /></label>
          </div>          
          
          <div class="fieldgroup">
	          <label><span>City* :</span>
	            <select name="city" id="city" tabindex="6" >
	              <option value="" selected>----Select------</option>
	               <c:forEach items="${CityList}" var="City">
	        	    <option value="${City}">${City}</option>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	      
	       <div class="fieldgroup">
          	 <label><span>Pin  :</span><input type="text" placeholder="pin" name="pin"  id="pin" tabindex="7" maxlength="6"/></label>
         </div>
	       
	       <div class="fieldgroup">
          	<label><span>State * :</span><input type="text" placeholder="STATE" name="state"  id="state" tabindex="8" /></label>
          </div>
          
           <div class="fieldgroup">
          	  <label><span>Country * :</span><input type="text" placeholder="country" name="country"  id="country" tabindex="9" value="India" readonly/></label>
         </div>        
	                 
        </div>
        <div class="col-4-12" ><div></div>
          <h1 align="center" style="margin-bottom: 6px;">&nbsp;</h1>
            <div class="fieldgroup">
          	<label><span>Activity Type* :</span>          	
          	<select id="activityType" name="activityType" tabindex="10" onchange="setData(this)">
          	 <option value="" selected>----Select------</option>
	               <c:forEach items="${phcactivitymaster}" var="phcactivitymaster">
	        	    <option value="${phcactivitymaster}">${phcactivitymaster}</option>
	              </c:forEach>           
            </select>        
          	</label>
          </div> 
          
          <div class="fieldgroup">
          	<label><span>Activity* :</span>          	
          	<select id="activityid" name="activityid" tabindex="11" >
            <option value="" selected>----Select------</option>
           </select>        
          	</label>
          </div>  
        <div class="fieldgroup" style="display:none;">
            <label><span>PHC Team Location* :</span>
          	<input type="text" placeholder="Group Location" name="group_location" id="group_location" value="${location}"/>
          	</label>
        </div>         
          <div class="fieldgroup">
				<label>
					<span id="fdate">Next Followup Date* :</span>
					<input type="text" name="followupDate" id="phc_reg_foll_date" readonly="readonly" tabindex="13" placeholder="Select Followup Date">
				</label>
		</div>	
		<div class="fieldgroup">
				<label>	
					<span>Next Followup Time* :</span>
					<input type="text"  name="followupTime"  id="phc_reg_foll_time" class="timepicker" placeholder="hh:mm" value ="" readonly="readonly" tabindex="14">
				</label>
		</div>	
	      <div class="fieldgroup" style="display:none;">
	          <label><span>Created By* :</span>
	            <select name="createdBy_Name" id="createdBy_Name" tabindex="15">
	            <option value="${loginuser}">${loginuser}</option>	           
	            </select>
	          </label>
	      </div>
	       <div class="fieldgroup"> <label> 
			  <span>Attended Date* :</span> 
			    <input type="text" name="attendedDate" id="Attendeddatepicker" readonly="readonly" tabindex="17">
			  </label>
		   </div>
				<div class="fieldgroup"> <label> 
				  <span>Attended Time* :</span> 
				   <input type="text" id="AttenedTime" name="attendedTime" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="18">
				</label>
			</div>	 
          <div id="dtBox"></div>
          <BR>
         <span>&nbsp;</span><input id="popupButtonagl" tabindex="16" type="button" style="width:20%; height:35px; margin-left: 35%;" value="Submit" class="btn btn-primary" >
          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   

</body>
</html>