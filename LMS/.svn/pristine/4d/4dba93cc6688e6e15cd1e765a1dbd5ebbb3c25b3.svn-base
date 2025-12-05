<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<style>
#newformtran .fieldgroup label {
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
	margin-left: 124px;
}

.userquery {
	height: 500px;
	margin-top: 5%
}

.col-1-2, .col-6-12 {
	width: 43%;
}

#AddNewTransaction {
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

<div id="AddNewTransaction" style="overflow: scroll;">
	<div class="userquery">
		<div class="form">
			<form class="basic-grey" id="newtransactionform">
				<img id="transformclose"
					src="<%=request.getContextPath()%>/images/3.png" />

				<div class="col-6-12">
					<h1 align="center" style="margin-bottom: 6px;">Create Transaction Form</h1>
					<%
						String uri = request.getRequestURI();
						String pageName = uri.substring(uri.lastIndexOf("/") + 1);
						String getnamepage = pageName.split("\\.")[0];
					%>
					<div class="fieldgroup">
						<label> <span>First Name* :</span> <input maxlength="20"
							type="text" placeholder="First Name " name="first_name"
							id="first_name" value="" tabindex="1" pattern="[a-zA-z]">
						</label>
					</div>
					<div class="fieldgroup">
						<label> <span>Middle Name :</span> <input maxlength="20"
							type="text" placeholder="Midddle Name" name="middle_name"
							id="middle_name" value="" tabindex="2" pattern="[a-zA-z]">
						</label>
					</div>
					<div class="fieldgroup">
						<label> <span>Last Name* :</span> <input maxlength="20"
							type="text" placeholder="Last Name" name="last_name"
							id="last_name" value="" tabindex="3" pattern="[a-zA-z]">
						</label>
					</div>
					<div class="fieldgroup">
						<label> <span>Mobile No* :</span> <input maxlength="15"
							type="text" placeholder="Mobile No" name="udf2" id="udf2"
							value="" tabindex="4">
						</label>
					</div>
					<div class="fieldgroup">
						<label><span>Email* :</span><input  type="email" maxlength="100"
							type="text" placeholder="Email" name="udf3" id="udf3"
							tabindex="5" required></label>
					</div>
					<div class="fieldgroup">
						<label><span>Age* :</span> <input maxlength="3" type="number" min=2 
						 placeholder="Age" name="udf4" id="udf4" value=""
							tabindex="6"> </label>
					</div>

				</div>
				<div class="col-6-12">
					<div></div>
					<h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
					<div class="fieldgroup">
						<label><span>Gender* :</span> <select id="gender" name="gender" tabindex="7">
								<option value="" selected>Select</option>
								<option value="M">Male</option>
								<option value="F">Female</option>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>City* :</span> <select name="city" id="city"
							tabindex="8">
								<option value="" selected>----Select------</option>
								<c:forEach items="${CityList}" var="City">
									<option value="${City}">${City}</option>
								</c:forEach>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Package* :</span> <select id="udf5"
							name="udf5" tabindex="9">
								<option value="" selected>----Select------</option>
								<option value="Optima">Optima</option>
								<option value="Prima">Prima</option>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Amount* :</span> <input maxlength="20"
							type="text" placeholder="Amount" name="amt" id="amt" value=""
							tabindex="9"> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Payment Option* :</span> <select
							id="payment_option" name="payment_option" tabindex="10">
								<option value="" selected>----Select------</option>
								<option value="card">Card</option>
								<option value="cash">Cash</option>
						</select> </label>
					</div>
					<div class="fieldgroup">
						<label><span>Status* :</span> <select id="result"
							name="result" tabindex="11">
								<option value="" selected>----Select------</option>
								<option value="CAPTURED">Capture</option>
							   <!-- <option value="pending">Pending</option> -->
						</select> </label>
					</div>
					<div id="dtBox"></div>
					<BR> <span>&nbsp;</span><input id="popupButtonTran" type="button" style="width: 20%; height: 35px; margin-left: 142px;"
						value="Submit" class="btn btn-primary" tabindex="11"> <label id="submitButtonWait" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Please wait...</label> 
						<label id="submitButtonError" style="display: none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left: 30px;">Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
				</div>
			</form>
		</div>
	</div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->

</body>
</html>