<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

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
   height: 500px;
   margin-top: 5%
}

/* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#AddNewAgencyLead {  background-color: #313131;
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

<div id="AddNewAgencyLead" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" id="newphcleadform">
				<img id="phcleadformclose"
					src="<%= request.getContextPath()%>/images/3.png" />
				<div class="col-4-12">
					<h1 align="center" style="margin-bottom: 6px;">Lead
						Registration</h1>
					<% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];   
                    %>
					<div class="fieldgroup">
						<label>
						<span>Lead Name* :</span>
						<input maxlength="49"type="text" placeholder="Lead Name" name="lead_name" id="lead_name" tabindex="1"></label>
					</div>

					<div class="fieldgroup">
						<label>
						<span> Contact No* :</span>
						<input type="text" placeholder="Mobile No" name="mobile" id="mobile" tabindex="2"maxlength="15">
						</label>
					</div>
					
					<div class="fieldgroup">
						<label>
						<span>Alternate Number :</span> 
						<input type="text"placeholder="Alternate Number" name="alternateNo" id="phone" value="" tabindex="3" maxlength="15"> </label>
					</div>
					
					<div class="fieldgroup">
						<label>
						<span>Email :</span>
						<input maxlength="100" type="text" placeholder="Email" name="email" id="email"tabindex="4">
						</label>
					</div>
					
					<div class="fieldgroup">
						<label><span>PinCode :</span>
						<input maxlength="6"  type="number" min=1 placeholder="Pin Code" name="pincode" id="pincode" tabindex="5"></label>
					</div>
					
                   <div class="fieldgroup">
						<label>
						<span>City *:</span> 
						<select name="cityName" id="cityName" tabindex="6">
								<option value="" selected>----Select------</option>
								<c:forEach items="${CityList}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> 
						</label>
					</div>
					
                 <div class="fieldgroup">
						<label><span>Country :</span>
						<input maxlength="49" type="text" placeholder="Country" name="country" id="country"value="INDIA" tabindex="7" readonly="readonly">
						</label>
					</div>
            </div>
				<div class="col-4-12">
				 <h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
                	<div class="fieldgroup">
						<label>
						<span>Activity Type *:</span>
						 <select id="activityType" name="activityType" tabindex="8">
								<option value="" selected>----Select------</option>
								<c:forEach items="${phcactivitymaster}" var="phcactivitymaster">
									<option value="${phcactivitymaster}">${phcactivitymaster}</option>
								</c:forEach>
						</select> 
						</label>
					</div>
					
					<div class="fieldgroup" id="activitybox" style="display: none;">
						<label><span>Activity* :</span> 
						<select name="activityId" id="activity" tabindex="9">
						</select> 
						</label>
					</div>

					<div class="fieldgroup" style="display:none;">
						<label>
						<span>PHC Team Location*:</span> 
						<input type="text" placeholder="Group Location" name="group_location" id="group_location" value="${location}"/>
						</label>
					</div>
					<div class="fieldgroup">
						<label><span>Organiser PHC*:</span> 
						<select id="organiserphc" name="organiserphc" tabindex="11">
								<option value="" selected>----Select------</option>
								<c:forEach items="${listofphcusers}" var="listofphcusers">
									<option value="${empty listofphcusers.phcid ? '0' : listofphcusers.phcid} - ${listofphcusers.first_name} ${listofphcusers.last_name}">
										${empty listofphcusers.phcid ? '0' : listofphcusers.phcid} -
										${listofphcusers.first_name} ${listofphcusers.last_name}</option>
								</c:forEach>
						</select> 
						</label>
					</div>
					<div class="fieldgroup">
						<label>
						<span>Sale type*:</span> 
						<select id="saletype" name="saletype" tabindex="12">
								<option value="New" selected>New</option>
								<option value="Renewal">Renewal</option>
						</select> 
						</label>
					</div>
					
					<div class="fieldgroup">
						<label> 
						<span id="fdate">Next Followup Date* :</span>
						 <input type="text" name="followupDate" id="phc_lead_foll_date" readonly="readonly" tabindex="13" placeholder="Select Followup Date">
						</label>
					</div>
					<div class="fieldgroup">
						<label> 
						<span>Next Followup Time* :</span> 
						<input type="text" name="followupTime" id="phc_lead_foll_time" class="timepicker" placeholder="hh:mm" readonly="readonly" value="" tabindex="14">
						</label>
					</div>

					<div class="fieldgroup" style="display: none;">
						<label>
						<span>Created By* :</span> <select name="createdBy" id="createdBy" tabindex="13">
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
					<input type="hidden" name="pageName" id="pageName"value="<%=getnamepage%>" /> 
					<input type="hidden" name="enable" id="enable" value="true" />
					<div id="dtBox"></div>
					<BR> 
					<span>&nbsp;</span>
					<input id="popupButtonagl" type="button" style="width: 20%; height: 35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="14"> 
					<label id="submitButtonWait" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please wait...</label> 
					<label id="submitButtonError" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
				</div>
			</form>
		</div>
	</div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->

</body>
</html>