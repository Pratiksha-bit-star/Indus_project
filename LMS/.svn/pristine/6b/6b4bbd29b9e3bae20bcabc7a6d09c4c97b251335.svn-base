<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<style>
#newformpa .fieldgroup label {
	font-size: 11px;
}

.basic-grey input[type="text"],.basic-grey input[type="email"],.basic-grey select,.basic-grey input[type="password"],.basic-grey input[type="number"]
	{
	height: 28px !important;
}

.basic-grey label>span {
	font-size: 12px;
}

label {
	width: 107% !important;
	max-width: none !important;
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
	margin-left: 120px;
}

.userquery {
	height: 500px;
	margin-top: 5%
}

/* .error{
left-margin:46% !important; 
}*/
.col-1-2,.col-6-12 {
	width: 43%;
}

#AddNewActivityForm {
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
/* .basic-grey label {
    display: block;
    margin: 9px 0;
} */
</style>
</div>
<!-- mainwrapper -->
</section>

<div id="AddNewActivityForm" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" id="addactivityform">
				<img id="phcleadformclose"
					src="<%= request.getContextPath()%>/images/3.png" />
				<div class="col-4-12">
					<h1 align="center" style="margin-bottom: 6px;">Business opportunity Activity</h1>
					<div class="fieldgroup">
						<label><span>Activity Type* :</span> 
						<select id="activitytype" name="activitytype" tabindex="3">
								<option value="" selected>----Select------</option>
								<c:forEach items="${phcactivitymaster}" var="phcactivitymaster">
									<option value="${phcactivitymaster}">${phcactivitymaster}</option>
								</c:forEach>
						</select> 
						</label>
					</div>

					<div class="fieldgroup">
						<label><span>Activity Name* :</span> 
						<input type="text"placeholder="activity name" name="activity_name" id="activity_name" tabindex="1" /></label>
					</div>
					<div class="fieldgroup">
						<label> <span id="fdate">Activity Date* :</span> 
						<input type="text" name="activity_date" id="datepickerLeadDatephc" readonly="readonly" tabindex="13" placeholder="Activity Date">
						</label>
					</div>
					<div class="fieldgroup">
						<label> <span>Activity Time* :</span> 
						<input type="text" name="activity_time" id="activity_time" class="timepicker" placeholder="hh:mm" readonly="readonly" tabindex="14">
						</label>
					</div>
					<div class="fieldgroup">
						<label><span>Venue :</span>
						<input type="text" placeholder="location" name="location" id="location" tabindex="4" /></label>
					</div>
					<div class="fieldgroup">
						<label><span>City :</span>
						 <select name="cityname" id="cityname" tabindex="6">
								<option value="" selected>----Select------</option>
								<c:forEach items="${CityList}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Guest Count* :</span>
						<input type="text" placeholder="No of Guests" name="guestscount" id="guestscount"tabindex="8" />
						</label>
					</div>
					<div class="fieldgroup"  style="display:none;">
						<label><span>PHC Team Location* :</span> 
						       <input type="text" placeholder="Group Location" name="group_location" id="group_location" value="${location}"/>
						</label>
                    </div>
					<div class="fieldgroup" style="display: none;">
						<label><span>ORGANISER BDE* :</span> 
						<select name="organiser_bde" id="organiser_bde" tabindex="7">
								<option value="${loginuser}">${loginuser}</option>
						</select> 
						</label>
					</div>
					<div class="fieldgroup" style="display: none;">
						<label><span>Created By* :</span> 
						<select name="created_by" id="created_by" tabindex="9">
								<option value="${loginuser}">${loginuser}</option>
						</select> 
						</label>
					</div>
					<input type="hidden" name="enabled" id="enabled" value="true" />
					<div id="dtBox"></div>
					<BR> <span>&nbsp;</span>
					<input id="popupButtonagl"type="button" style="width: 20%; height: 35px; margin-left: 35%;" value="Submit" class="btn btn-primary" tabindex="10"> 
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