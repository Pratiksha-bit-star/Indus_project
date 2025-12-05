<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<style>
#newformpa .fieldgroup label {
	font-size: 11px;
}

.basic-grey input[type="text"], .basic-grey input[type="email"],
	.basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]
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
	height: 640px;
	margin-top: 5%
}

.col-1-2, .col-6-12 {
	width: 43%;
}

#AddNewCorporateLead {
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
<div id="AddNewCorporateLead" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" id="newcorporateleadform">
				<img id="corpleadformclose"
					src="<%= request.getContextPath()%>/images/3.png" />
				<div class="col-4-12">
					<h1 align="center" style="margin-bottom: 6px;">Corporate Form</h1>
					<% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];                             
         %> <div class="fieldgroup">
	          	<label><span>Corporate Lead Type* :</span>
			    <select id="corpoleadtype" name="corpoleadtype" tabindex="1">    
				  <option value="NormalCorporate">Normal Corporate</option>
				  <option value="ColdCorporate">Cold Corporate</option>
				</select>
	          </label>
	      </div>
					<div class="fieldgroup">
						<label><span> Contact No* :</span><input 
							type="text" placeholder="Contact No" name="contact"
							id="contact" value="" maxlength="15" tabindex="1"></label>
					</div>
					  <div class="fieldgroup">
          	           <label><span>Alternate Number :</span>
          	           <input maxlength="10" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	         </label>
                    </div>
					<div class="fieldgroup">
						<label><span>Email :</span><input
							type="text" placeholder="Email" name="email" id="email"
							tabindex="3" maxlength="35"></label>
					</div>
					<div class="fieldgroup">
						<label><span>Contact Person* :</span><input 
							type="text" placeholder="Contact Person"name="clname" id="clname" value="${fname}"  maxlength="35" tabindex="4"></label>
					</div>
					<div class="fieldgroup">
						<label><span>City* :</span> <select name="city" id="city"
							tabindex="5">
								<option value="" selected>----Select------</option>
								<c:forEach items="${allcity}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Source :</span> <select name="source"
							id="source" tabindex="6">
								<c:forEach items="${listsour}" var="sources">
									<option value="${sources}">${sources}</option>
								</c:forEach>
						</select> </label>
					</div>
						<div class="fieldgroup">
						<label><span>Company Name* :</span><input 
							type="text" placeholder="Company Name" name="companyname"
							id="companyname" tabindex="7" maxlength="35"></label>
					</div>
					<div class="fieldgroup" style="padding: 3px;">
						<label><span>Number of Employees* :</span> <input
							maxlength="10" type="text" placeholder="total number of employee"
							name="empno" id="empno" tabindex="8"> </label>
					</div>
							<div class="fieldgroup">
						<label><span>Designation :</span><input 
							type="text" placeholder="Designation" name="designation"
							id="designation" tabindex="9" maxlength="25"></label>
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
		            </select>
		          </label>
		   </div>
					<div class="fieldgroup">
						<label><span>Source Thr :</span> <select
							name="listSourth" id="listSourth" tabindex="8">
								<option value="" selected>----Select------</option>
								<c:forEach items="${listSourth}" var="sourceThr">
									<option value="${sourceThr}">${sourceThr}</option>
								</c:forEach>
						</select> </label>
					</div>
					   <div class="fieldgroup">
          		  <label><span>Area* : </span><input maxlength="49" type="text" placeholder="Area" name="areaname" id="areaname" maxlength="15" tabindex="17"></label>
           </div>
          <div class="fieldgroup">
          		  <label><span>Closure Remark* :</span><textarea type = "text" placeholder="Closure Remark" name="query" id="query" maxlength="190" tabindex="18"></textarea></label>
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
				
					 <div class="fieldgroup" style="display:none;">
          	        <label><span>Lead Date* :</span><input type="text" placeholder="Lead Date" name="ldate" readonly="readonly" id="datepickerLeadDate" tabindex="8" /></label>
                   </div>
					<div class="fieldgroup" style="display: none;">
						<label><span>Created By* :</span> <select name="createdBy"
							id="createdBy" tabindex="9">
								<option value="${loginuser1}">${loginuser1}</option>
						</select> </label>
					</div>
					<div class="fieldgroup" style="display:none;">
	          <label><span>Caller Name* :</span>
	            <select name="callerlist" id="callerlist" tabindex="9">
	           <option value="${loginuser}">${loginuser}</option>    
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
		  	<input type="hidden" name="pageName" id="pageName"
						value="<%=getnamepage%>" /> <input type="hidden" name="enabled"
						id="enabled" value="true" />
						  <input type="hidden" name="user" id="user" value="${loginuser}"/>
					<div id="dtBox"></div>
					<BR> <span>&nbsp;</span><input id="popupButtoncorp"
						type="button"
						style="width: 20%; height: 35px; margin-left: 142px;"
						value="Submit" class="btn btn-primary" tabindex="11"> <label
						id="submitButtonWait"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please
						wait...</label> <label id="submitButtonError"
						style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error
						Occured while saving data, please check your input data . If issue
						persists, please contact your system administrator </label>
				</div>
			</form>
		</div>
	</div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->
</body>
</html>