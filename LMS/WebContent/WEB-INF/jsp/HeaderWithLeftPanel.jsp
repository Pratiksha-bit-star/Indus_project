<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/security/tags"
	prefix="sec"%>
<%
	String context = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">

<head>
<%
	response.setHeader("pragma", "no-cache");
	response.setHeader("Cache-control", "no-cache, no-store, must-revalidate");
	response.setHeader("Expires", "0");
%>
<script type="text/javascript">
	var context = "${pageContext.request.contextPath}";
	var getval = '${getResonjason}';
</script>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<meta name="description" content="">
<meta name="author" content="">
<title>LMS</title>
<link rel="shortcut icon" href="#">
<link href="<%=context%>/css/style.default.css" rel="stylesheet">
<link href="<%=context%>/css/select2.css" rel="stylesheet">
<link rel="stylesheet" type="text/css" href="<%=context%>/css/form.css">
<link href="<%=context%>/css/simplegrid.css" rel="stylesheet" />
<link href="<%=context%>/css/style.datatables.css" rel="stylesheet">
<link href="<%=context%>/css/dataTables.responsive.css" rel="stylesheet">
<link href="<%=context%>/css/dataTables.bootstrap.css" rel="stylesheet">
<link href="<%=context%>/css/bootstrap-timepicker.min.css"
	rel="stylesheet">
<link href="<%=context%>/css/jquery.datetimepicker.css" rel="stylesheet">
<link href="<%=context%>/css/jquery.gritter.css" rel="stylesheet">
<link href="<%=context%>/css/custom.css" rel="stylesheet">
<script src="<%=context%>/js/jquery-1.11.1.min.js"></script>
<script src="<%=context%>/js/jquery-ui-1.10.3.min.js"></script>
<script src="<%=context%>/js/jquery-migrate-1.2.1.min.js"></script>
<script src="<%=context%>/js/bootstrap.min.js"></script>
<script src="<%=context%>/js/modernizr.min.js"></script>
<script src="<%=context%>/js/pace.min.js"></script>
<script src="<%=context%>/js/retina.min.js"></script>
<script src="<%=context%>/js/jquery.dataTables.min.js"></script>
<script src="<%=context%>/js/jquery.dataTables.js"></script>
<script src="<%=context%>/js/jquery.datetimepicker.js"></script>
<script type="text/javascript" src="<%=context%>/js/jquery-validate.js"></script>
<script src="<%=context%>/js/dataTables.bootstrap.js"></script>
<script src="<%=context%>/js/dataTables.responsive.js"></script>
<script src="<%=context%>/js/select2.min.js"></script>
<script src="<%=context%>/js/jquery.gritter.min.js"></script>
<script src="<%=context%>/js/custom.js"></script>
<script src="<%=context%>/js/functions.js"></script>
<script src="<%=context%>/js/customValidation.js"></script>
<style>
.remindwrapper {
	position: center;
	right: 0
}

.remindwrapper ul li a {
	background: #f58345;
	padding: 5px;
	border-radius: 4px;
}

.notification-box {
	text-align: center;
}

.notification-bell {
	animation: bell 1s 1s both infinite;
	float: right;
	margin-right: 25px;
	position: absolute;
	right: 23px;
	top: 32px;
}

.notification-bell * {
	display: block;
	margin: 0 auto;
	background-color: #f58345;
	box-shadow: 0px 0px 15px #000;
}

.bell-top {
	width: 6px;
	height: 6px;
	border-radius: 3px 1px 0 0;
}

.bell-middle {
	width: 25px;
	height: 25px;
	margin-top: -1px;
	border-radius: 12.5px 12.5px 0 0;
}

.bell-bottom {
	position: relative;
	z-index: 0;
	width: 32px;
	height: 2px;
}

.bell-bottom::before, .bell-bottom::after {
	content: '';
	position: absolute;
	top: -4px;
}

.bell-bottom::before {
	left: 1px;
	border-bottom: 4px solid #fff;
	border-right: 0 solid transparent;
	border-left: 4px solid transparent;
}

.bell-bottom::after {
	right: 1px;
	border-bottom: 4px solid #fff;
	border-right: 4px solid transparent;
	border-left: 0 solid transparent;
}

.bell-rad {
	width: 8px;
	height: 4px;
	margin-top: 2px;
	border-radius: 0 0 4px 4px;
	animation: rad 1s 2s both infinite;
}

.reminder_count {
	position: absolute;
	z-index: 1;
	top: 6px;
	right: 25px;
	width: 30px;
	height: 30px;
	line-height: 30px;
	font-size: 18px;
	border-radius: 50%;
	background-color: #ff4927;
	color: #fff;
	animation: zoom 3s 3s both infinite;
}

@
keyframes bell { 0% {
	transform: rotate(0);
}

10%
{
transform






:






rotate






(30
deg






);
}
20%
{
transform






:






rotate






(0);
}
80%
{
transform






:






rotate






(0);
}
90%
{
transform






:






rotate






(-30
deg






);
}
100%
{
transform






:






rotate






(0);
}
}
@
keyframes rad { 0% {
	transform: translateX(0);
}

10%
{
transform






:






translateX






(6
px






);
}
20%
{
transform






:






translateX






(0);
}
80%
{
transform






:






translateX






(0);
}
90%
{
transform






:






translateX






(-6
px






);
}
100%
{
transform






:






translateX






(0);
}
}
@
keyframes zoom { 0% {
	opacity: 0;
	transform: scale(0);
}

10%
{
opacity






:






1;
transform






:






scale






(1);
}
50%
{
opacity






:






1;
}
51%
{
opacity






:






0;
}
100%
{
opacity






:






0;
}
}
@
keyframes moon-moving { 0% {
	transform: translate(-200%, 600%);
}
100%
{
transform






:






translate






(800%
,
-200%);
}
}
</style>
</head>

<body id="GetData">

	<header>
		<div class="headerwrapper">
			<div class="header-left">
				<div class="pull-right">
					<a href="#" class="menu-collapse"> <i class="fa fa-bars"></i>
					</a>
				</div>
			</div>
			<c:url value="/logout" var="logoutUrl" />
			<form action="${logoutUrl}" method="post" id="logoutForm">
				<input type="hidden" name="${_csrf.parameterName}"
					value="${_csrf.token}" />
			</form>
			<c:if test="${pageContext.request.userPrincipal.name != null}">

			</c:if>
			<script>
				function formSubmit() {
					document.getElementById("logoutForm").submit();
					//sendAction('getLoggedUsers.htm','expire');
				}
			</script>

			<c:if test="${pageContext.request.userPrincipal.name != null}">
				<h4 class="membername">
					Welcome : ${pageContext.request.userPrincipal.name} | <span
						style="cursor: pointer;"
						onclick="javascript:document.getElementById('logoutForm').submit()">Logout</span>
				</h4>
			</c:if>
			<ul>
				<sec:authorize url="/QuickLeads.htm">
					<li id="notification_li"
						style="margin-left: 1118px; list-style-type: none;"><span
						id="notification_count"></span> <a target="_blank"
						href="/LMS/QuickLeads.htm?status=pending&notify=notification"
						id="notificationLink" style="color: #fff; margin-left: 10px;">Notifications</a>

					</li>
				</sec:authorize>
			</ul>

			<ul>
				<div class="remindwrapper">
					<div class="notification-box" id="notificationbox_id">
						<span STYLE="DISPLAY: NONE;" id="reminder_count"
							class="reminder_count"></span>
						<div class="notification-bell" display="none"></div>
					</div>
				</div>
			</ul>

		</div>
		<!-- headerwrapper -->
	</header>

	<section>
		<div class="mainwrapper">
			<div class="leftpanel">
				<div class="media profile-left">
					<a class="pull-left profile-thumb" href="#"> <img
						class="img-circle" src="<%=context%>/images/indus-logo.png" alt="">
					</a>
				</div>
				<!-- media -->
				<ul class="nav nav-pills nav-stacked">


					<sec:authorize
						access="hasCustomPermission('
                             			/CreateLead.nl','/LeadsReports.htm','/SearchByFollowUp.htm','/History.htm',
                             			'/SearchDisabledLeads.htm','/EditLeads.htm','/CorporateFeedback.htm')">

						<li id="LMS" class="parent active"><a href="#"><i
								class="fa fa-file-text"></i> <span>LMS</span></a>
							<ul class="children">
								<sec:authorize url="/CreateLead.nl">
									<li><a id="new_form"
										href="<%=context%>/createNewleadform.htm">Create New Lead</a></li>
								</sec:authorize>
								<sec:authorize url="/LeadsReports.htm">
									<li><a id="search_leads"
										href="<%=context%>/LeadsReports.htm">Search by Creation
											Date</a></li>
								</sec:authorize>
								<sec:authorize url="/SearchByFollowUp.htm">
									<li><a id="search_leads_followup"
										href="<%=context%>/SearchByFollowUp.htm">Search by
											Follow-up Date</a></li>
								</sec:authorize>
								<sec:authorize url="/History.htm">
									<li><a id="history" href="<%=context%>/History.htm">Search
											by Phone No./Email</a></li>
								</sec:authorize>
								<sec:authorize url="/SearchDisabledLeads.htm">
									<li><a id="search_disabled_leads"
										href="<%=context%>/SearchDisabledLeads.htm">Search
											Disabled Leads</a></li>
								</sec:authorize>
								<sec:authorize url="/EditLeads.htm">
									<li><a id="history" href="<%=context%>/EditLeads.htm">Edit
											Lead</a></li>
								</sec:authorize>
								<sec:authorize url="/CorporateFeedback.htm">
									<li><a id="feedback" href="<%=context%>/CorporateFeedback.htm">Corporate 
											Feedback</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/TransactionReports.htm','/AtomReport.htm','/showgraph.htm',
                             				'/OfflineTransReports.htm','/dashboard.htm','/LMSReport.htm','/TransactioinReportMaster.htm')">
						<li id="Transation_Report" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Report</span></a>
							<ul class="children">
								<sec:authorize url="/TransactionReports.htm">
									<li><a id="new_formtr" target="_blank"
										href="<%=context%>/TransactionReports.htm">Online
											Transactions Report</a></li>
								</sec:authorize>
								<sec:authorize url="/AtomReport.htm">
									<li><a id="" href="<%=context%>/AtomReport.htm"
										target="_blank">IVR Transactions Report</a></li>
								</sec:authorize>
								<sec:authorize url="/showgraph.htm">
									<li><a id="" href="<%=context%>/showgraph.htm"
										target="_blank">Lead Report</a></li>
								</sec:authorize>
								<sec:authorize url="/OfflineTransReports.htm">
									<li><a id="" href="<%=context%>/OfflineTransReports.htm"
										target="_blank">Offline Transactions Report</a></li>
								</sec:authorize>
								<sec:authorize url="/dashboard.htm">
									<li><a id="" href="<%=context%>/dashboard.htm"
										target="_blank">LMS Dashboard</a></li>
								</sec:authorize>
								<sec:authorize url="/LMSReport.htm">
									<li><a id="" href="<%=context%>/LMSReport.htm"
										target="_blank">LMS Report</a></li>
								</sec:authorize>
								<sec:authorize url="/TransactioinReportMaster.htm">
									<li><a id=""
										href="<%=context%>/TransactioinReportMaster.htm"
										target="_blank">Transaction Report Master</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize url="/QuickLeads.htm">
						<li id="Quick_Leads" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Quick
									Assistance</span></a>
							<ul class="children">
								<li><a id="new_formQ"
									href="<%=context%>/QuickLeads.htm?status=pending"
									target="_blank">Pending</a></li>
								<li><a id="new_formQ"
									href="<%=context%>/QuickLeads.htm?status=processing"
									target="_blank">Processing</a></li>
								<sec:authorize url="/PaymentLinkGeneration">
									<li><a id="PaymentLinkGeneration"
										href="<%=context%>/PaymentLinkGeneration.htm">Payment Link
											Generation</a></li>
								</sec:authorize>
								<sec:authorize url="/RE-CreateLead">
									<li><a id="RE-CreateLead"
										href="<%=context%>/RE-CreateLead.htm">RE - Create Lead</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>


					<sec:authorize
						access="hasCustomPermission('/MarketingQuickLeads.htm','/MarketingLeadFollowUp.htm')">
						<li id="MarketingLead" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Marketing</span></a>
							<ul class="children">
								<%-- <sec:authorize url="/MarketingQuickLeads.htm">
                                         <li><a id="new_formtr" target="_blank" href="<%= context%>/MarketingQuickLeads.htm">Quick Leads</a></li>
                                      </sec:authorize> --%>
								<sec:authorize url="/MarketingLeadFollowUp.htm">
									<li><a id="new_formtr" target="_blank"
										href="<%=context%>/MarketingLeadFollowUp.htm">Follow Up</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize url="/OfflineLeads.htm">
						<li id="Offline_Leads" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Offline
									Leads</span></a>
							<ul class="children">
								<li><a id="new_formO"
									href="<%=context%>/OfflineLeads.htm?status=pending"
									target="_blank">Pending</a></li>
								<li><a id="new_formO"
									href="<%=context%>/OfflineLeads.htm?status=processing"
									target="_blank">Processing</a></li>
							</ul></li>
					</sec:authorize>
					<sec:authorize url="/DashboardGoogleReport.htm">
						<li id="dashboardgoogle" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>SEM/SEO
									Reports</span></a>
							<ul class="children">
								<li><a id="sem"
									href="<%=context%>/DashboardGoogleReport.htm" target="_blank">SEM
										Report</a></li>
							</ul></li>
					</sec:authorize>
					<sec:authorize url="/InfoMail.htm">
						<li id="Info_Mail" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>InfoMail</span></a>
							<ul class="children">
								<li><a id="new_formO" href="<%=context%>/InfoMail.htm"
									target="_blank">Pending</a></li>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/masters/City.htm','/masters/Holidays.htm','/masters/Source.htm',
                             			'/masters/SourceThrough.htm','/masters/SubStatus.htm','/masters/showReason.htm','/masters/Department.htm',
                             			'/masters/showJoiningType.htm','/masters/importExcel.htm','/masters/PromocodeEvents.htm','/masters/PromocodeDetails.htm',
                             			'/masters/ProductEventPromo.htm','/masters/ProductMaster.htm','/masters/AutoMailer.htm','/masters/MetaTag.htm',
                             			'/masters/NewsUpdate.htm','/masters/corporateFollowupType','/masters/CorporateProducts','/masters/CorporateFollowupReports.htm','/masters/AllLeadsFollowupReports.htm','/masters/LeadPriorityMaster.htm','/masters/Automation_Mobile_No.htm')">
						<li id="masters" class="parent"><a href="javascript:void(0);"><i
								class="fa fa-edit"></i> <span>Masters</span></a>
							<ul class="children">
								<sec:authorize url="/masters/City.htm">
									<li><a id="cityMaster"
										href="<%=context%>/masters/City.htm">City</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/Holidays.htm">
									<li><a id="HolidayMaster"
										href="<%=context%>/masters/Holidays.htm">Holidays</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/Source.htm">
									<li><a id="sourceMaster"
										href="<%=context%>/masters/Source.htm">Sources</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/SourceThrough.htm">
									<li><a id="sourceThroughMaster"
										href="<%=context%>/masters/SourceThrough.htm">Source
											Through</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/SubStatus.htm">
									<li><a id="subStatusMaster"
										href="<%=context%>/masters/SubStatus.htm">Sub Status</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/showReason.htm">
									<li><a id="ReasonMaster"
										href="<%=context%>/masters/showReason.htm">Reasons</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/Department.htm">
									<li><a id="Departments"
										href="<%=context%>/masters/Department.htm">Departments</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/showJoiningType.htm">
									<li><a id="JoiningTypeMaster"
										href="<%=context%>/masters/showJoiningType.htm">JoiningType</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/importExcel.htm">
									<li><a id="importExcel"
										href="<%=context%>/masters/importExcel.htm">Upload Offline
											Leads</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/PromocodeEvents.htm">
									<li><a id="promocodeEventsMaster"
										href="<%=context%>/masters/PromocodeEvents.htm">Promocode
											Events</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/PromocodeDetails.htm">
									<li><a id="promocodeDetailsMaster"
										href="<%=context%>/masters/PromocodeDetails.htm">Promocode
											Details</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/ProductEventPromo.htm">
									<li><a id="productEventPromosMaster"
										href="<%=context%>/masters/ProductEventPromo.htm">Product
											Event Promo</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/ProductMaster.htm">
									<li><a id="productMaster"
										href="<%=context%>/masters/ProductMaster.htm">Product
											Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/AutoMailer.htm">
									<li><a id="AutoMailer"
										href="<%=context%>/masters/AutoMailer.htm">Auto Mailer</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/MetaTag.htm">
									<li><a id="MetaTag"
										href="<%=context%>/masters/MetaTag.htm">Meta Tag</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/BilldeskEmi.htm">
									<li><a id="BilldeskEmi"
										href="<%=context%>/masters/BilldeskEmi.htm">Billdesk EMI</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/NewsUpdate.htm">
									<li><a id="NewsUpdate"
										href="<%=context%>/masters/NewsUpdate.htm">News Marcom</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/ActiveUserReports.htm">
									<li><a id="ActiveUserReports"
										href="<%=context%>/masters/ActiveUserReports.htm">Active
											User Reports</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/corporateFollowupType">
									<li><a id="followupsmaster"
										href="<%=context%>/masters/corporateFollowupType.htm">Followup
											Type Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/StatusEnquiry.htm">
									<li><a id="StatusEnquiry"
										href="<%=context%>/masters/StatusEnquiry.htm">Status
											Enquiry</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/CorporateProducts.htm">
									<li><a id="CorporateProducts"
										href="<%=context%>/masters/CorporateProducts.htm">Corporate
											Product Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/CorporateFollowupReports.htm">
									<li><a id="corporateFollowup"
										href="<%=context%>/masters/CorporateFollowupReports.htm">Corporate
											Followup Reports</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/AllLeadsFollowupReports.htm">
									<li><a id="LeadFollowup"
										href="<%=context%>/masters/AllLeadsFollowupReports.htm">All
											Lead's Followup Reports</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/UploadFacebookLeads.htm">
									<li><a id="uploadFacebookLeads"
										href="<%=context%>/masters/UploadFacebookLeads.htm">Upload
											Facebook Leads</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/UploadMVTData.htm">
									<li><a id="UploadMVTData"
										href="<%=context%>/masters/UploadMVTData.htm">Upload MVT
											Data</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/LeadPriorityMaster.htm">
									<li><a id="LeadPriorityMaster"
										href="<%=context%>/masters/LeadPriorityMaster.htm">Lead
											Priority Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/RelationMaster.htm">
									<li><a id="RelationMaster"
										href="<%=context%>/masters/RelationMaster.htm">Relation
											Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/Automation_Mobile_No.htm">
									<li><a id="automation_Mobile_No"
										href="<%=context%>/masters/Automation_Mobile_No.htm">Automation
											Mobile No.</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/security/UserRegister.htm','/security/showUserProcessGroup.htm','security/showUrlGroup.htm',
                            						'/security/showUrlGroup.htm','/security/URLGroupHome.htm','/masters/loggedInUsers.htm')">
						<li id="security" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Security</span></a>
							<ul class="children">
								<sec:authorize url="/security/UserRegister.htm">
									<li><a id="userMaster"
										href="<%=context%>/security/UserRegister.htm">User</a></li>
								</sec:authorize>
								<sec:authorize url="/security/showUrlGroup.htm">
									<li><a id="UrlGroupMaster"
										href="<%=context%>/security/showUrlGroup.htm">URL Groups</a></li>
								</sec:authorize>
								<sec:authorize url="/security/showUserProcessGroup.htm">
									<li><a id="UserProcessGroupMaster"
										href="<%=context%>/security/showUserProcessGroup.htm">User
											Groups</a></li>
								</sec:authorize>
								<sec:authorize url="/security/showUserUrlGroup.htm">
									<li><a id="UserUrlGroupMaster"
										href="<%=context%>/security/showUserUrlGroup.htm">User
											Group - URL Group map</a></li>
								</sec:authorize>
								<sec:authorize url="/security/URLGroupHome.htm">
									<li><a id="UserUrlGroupMaster"
										href="<%=context%>/security/URLGroupHome.htm">URL Group
											Home</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/loggedInUsers.htm">
									<li><a id="loggedInUsers"
										href="<%=context%>/masters/loggedInUsers.htm">Logged In
											Users</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize url="/pancardsep.htm">
						<li id="Quick_Leads" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Accounts</span></a>
							<ul class="children">
								<li><a id="new_formQ" href="<%=context%>/pancardsep.htm"
									target="_blank">PanCard File Separation</a></li>
							</ul></li>
					</sec:authorize>
					<sec:authorize url="/deliverypartner/DeliveryPartnersReports">
						<li id="deliverypartner" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>DeliveryPartner</span></a>
							<ul class="children">
								<li><a id="deliveryPartnersReports"
									href="<%=context%>/deliverypartner/DeliveryPartnersReports.htm">Delivery
										Partner</a></li>
							</ul></li>
					</sec:authorize>
					<sec:authorize url="/agencyleads/AgencyLeadReports">
						<li id="AgencyLeads" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Agency
									Leads</span></a>
							<ul class="children">
								<li><a id="AgencyLeadsReports"
									href="<%=context%>/agencyleads/AgencyLeadReports.htm">AgencyLeadReport</a></li>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/phc/activity','/phc/register','/phc/showphcleads.htm','/phc/phctarget'
                            						,'/phc/showphcleads','/phc/PhcFollowupsMaster','/phc/PhcGroupLocationMaster','/phc/PhcActivityMaster','/phc/PhcFollowUpDataReports','/phc/phcReports')">
						<li id="phc" class="parent"><a href="javascript:void(0);"><i
								class="fa fa-edit"></i> <span>PHC</span></a>
							<ul class="children">
								<sec:authorize url="/phc/activity">
									<li><a id="idphc" href="<%=context%>/phc/activity.htm">Business
											opportunity Activity</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/register">
									<li><a id="idphc"
										href="<%=context%>/phc/register.htm?phcstatus=pending">Pre
											Registration Process</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/register">
									<li><a id="idphc"
										href="<%=context%>/phc/register.htm?phcstatus=activated">Registration
											Process</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/showphcleads">
									<li><a id="idpendingleads"
										href="<%=context%>/phc/showphcleads.htm?status=PENDING">Leads
											- PHC wise</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/showphcleads">
									<li><a id="idprocessingleads"
										href="<%=context%>/phc/showphcleads.htm?status=PROCESSING">Sale
											Done - PHC wise</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/PhcFollowupsMaster">
									<li><a id="phcfollowupsmaster"
										href="<%=context%>/phc/PhcFollowupsMaster.htm">PHC
											Followup Type Master</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/PhcGroupLocationMaster">
									<li><a id="PhcGroupLocationMaster"
										href="<%=context%>/phc/PhcGroupLocationMaster.htm">PHC
											Group Location Master</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/PhcActivityMaster">
									<li><a id="idphc"
										href="<%=context%>/phc/PhcActivityMaster.htm">PHC Activity
											Master</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/PhcFollowUpDataReports">
									<li><a id="idphcfollowup"
										href="<%=context%>/phc/PhcFollowUpDataReports.htm">PHC
											Followup Master</a></li>
								</sec:authorize>
								<sec:authorize url="/phc/phcReports">
									<li><a id="idphcReports"
										href="<%=context%>/phc/phcReports.htm">PHC Followup
											Reports</a></li>
								</sec:authorize>
								<%-- <sec:authorize url="/phc/phc">
                                       <li><a id="idphc" href="<%= context%>/phc/phc.htm">Lead Activities</a></li> 
                                    </sec:authorize> 
                                    <sec:authorize url="/phc/phctarget">
                                       <li><a id="idphctarget" href="<%= context%>/phc/phctarget.htm">Lead Targets</a></li>
                                    </sec:authorize>  --%>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/mswipe/mswipetransaction','/mswipe/mswipefollowup','/mswipe/mswipeRunner','/mswipe/mswipeProductMaster','/masters/FollowUp')">
						<li id="mswipe" class="parent"><a href="javascript:void(0);"><i
								class="fa fa-edit"></i> <span>Mswipe</span></a>
							<ul class="children">
								<sec:authorize url="/mswipe/mswipetransaction">
									<li><a id="mswipeTrReports"
										href="<%=context%>/mswipe/mswipetransaction.htm">Transaction
											Report</a></li>
								</sec:authorize>
								<sec:authorize url="/mswipe/mswipefollowup">
									<li><a id="mswipeFollowupReports"
										href="<%=context%>/mswipe/mswipefollowup.htm">Followup
											Report</a></li>
								</sec:authorize>
								<sec:authorize url="/mswipe/mswipeRunner">
									<li><a id="mswipeRunner"
										href="<%=context%>/mswipe/mswipeRunner.htm">Runners Master</a></li>
								</sec:authorize>
								<sec:authorize url="/mswipe/mswipeProductMaster">
									<li><a id="/mswipe/mswipeProductMaster"
										href="<%=context%>/mswipe/mswipeProductMaster.htm">Products
											Master</a></li>
								</sec:authorize>
								<sec:authorize url="/masters/FollowUp.htm">
									<li><a id="FollowUpMaster"
										href="<%=context%>/masters/FollowUp.htm">FollowUp Master</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/corporate/createLead','/corporate/CorporateQuickLeads','/corporate/CorporateLeadReport','/corporate/SearchByHistory.htm','/corporate/CorporateEmpanelment.htm','/corporate/FoodHandlerQuickLeads','/corporate/FoodHandlerLeadFollowUp')">
						<li id="corporate" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Corporate</span></a>
							<ul class="children">
								<sec:authorize url="/corporate/createLead">
									<li><a id="createlead"
										href="<%=context%>/corporate/createLead.htm" target="_blank">Create
											Lead</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/CorporateQuickLeads">
									<li><a id="Corppendding"
										href="<%=context%>/corporate/CorporateQuickLeads.htm?status=pending"
										target="_blank">Pending</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/CorporateLeadReport">
									<li><a id="LeadReport"
										href="<%=context%>/corporate/CorporateLeadReport.htm"
										target="_blank">Corporate Leads Tracker</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/CorporateLeadFollowUp">
									<li><a id="LeadFollowUp"
										href="<%=context%>/corporate/CorporateLeadFollowUp.htm"
										target="_blank">Follow Up</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/SearchByHistory">
									<li><a id="corporatehistory"
										href="<%=context%>/corporate/SearchByHistory.htm"
										target="_blank">Corporate Lead - Search By History</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/FoodHandlerQuickLeads">
									<li><a id="foodhandlerpendding"
										href="<%=context%>/corporate/FoodHandlerQuickLeads.htm?status=pending"
										target="_blank">FSSAI Pending</a></li>
								</sec:authorize>
								<sec:authorize url="/corporate/FoodHandlerLeadFollowUp">
									<li><a id="FoodHAndlerLeadFollowUp"
										href="<%=context%>/corporate/FoodHandlerLeadFollowUp.htm"
										target="_blank">FSSAI FollowUp</a></li>
								</sec:authorize>
								<%-- <sec:authorize url="/corporate/CorporateEmpanelment">
                                       <li><a id="corporateemp" href="<%= context%>/corporate/CorporateEmpanelment.htm" target="_blank">Corporate Empanelment</a></li> 
                                  </sec:authorize>  --%>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/B2BGenetics/B2BQuickLeads','/B2BGenetics/B2BLeadFollowUp','/B2BGenetics/B2BCreateLead')">
						<li id="b2bgenetics" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>B2B
									Genetics</span></a>
							<ul class="children">
								<sec:authorize url="/B2BGenetics/B2BCreateLead">
									<li><a id=b2bgeneticspending
										href="<%=context%>/B2BGenetics/B2BCreateLead.htm"
										target="_blank">B2B Create Lead</a></li>
								</sec:authorize>
								<sec:authorize url="/B2BGenetics/B2BQuickLeads">
									<li><a id=b2bgeneticspending
										href="<%=context%>/B2BGenetics/B2BQuickLeads.htm?status=pending"
										target="_blank">Pending Leads</a></li>
								</sec:authorize>
								<sec:authorize url="/B2BGenetics/B2BLeadFollowUp">
									<li><a id="LeadFollowUp"
										href="<%=context%>/B2BGenetics/B2BLeadFollowUp.htm"
										target="_blank">B2B Follow Up</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/Empanelment/LeadReports','/Empanelment/MVTLeadReports','/Empanelment/MVTQuickLeads','/Empanelment/MVTLeadFollowUp')">
						<li id="empanelment" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>EMPANELMENT
							</span></a>
							<ul class="children">
								<sec:authorize url="/Empanelment/LeadReports">
									<li><a id="EmpanelmentReport"
										href="<%=context%>/Empanelment/LeadReports.htm">Empanelment</a></li>
								</sec:authorize>
								<sec:authorize url="/Empanelment/LeadReports">
									<li><a id="MVTReport"
										href="<%=context%>/Empanelment/MVTLeadReports.htm">Medical
											Tourism</a></li>
								</sec:authorize>
								<sec:authorize url="/Empanelment/EmpanelmentLeadFollowUp">
									<li><a id="LeadFollowUp"
										href="<%=context%>/Empanelment/EmpanelmentLeadFollowUp.htm">Follow
											Up</a></li>
								</sec:authorize>
								<sec:authorize url="/Empanelment/MVTQuickLeads">
									<li><a id="MVTQuickLeads"
										href="<%=context%>/Empanelment/MVTQuickLeads.htm?status=pending">MVT
											Pendding Leads</a></li>
								</sec:authorize>
								<sec:authorize url="/Empanelment/MVTLeadFollowUp">
									<li><a id="LeadFollowUp"
										href="<%=context%>/Empanelment/MVTLeadFollowUp.htm"
										target="_blank">MVT Follow Up</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/HomeCountryTreatment/createLead','/HomeCountryTreatment/LeadReports','/HomeCountryTreatment/HCTQuickLeads','/HomeCountryTreatment/LeadData')">
						<li id="HomeCountryTreatment" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Home
									Country Treatment </span></a>
							<ul class="children">
								<sec:authorize url="/HomeCountryTreatment/createLead">
									<li><a id="create_lead"
										href="<%=context%>/HomeCountryTreatment/createLead"
										target="_blank">HCT Create Lead</a></li>
								</sec:authorize>
								<sec:authorize url="/HomeCountryTreatment/LeadData">
									<li><a id="HCTLeaddata"
										href="<%=context%>/HomeCountryTreatment/LeadData"
										target="_blank">Created Lead</a></li>
								</sec:authorize>
	
								<sec:authorize url="/HomeCountryTreatment/LeadReports">
									<li><a id="HCTReportdata"
										href="<%=context%>/HomeCountryTreatment/LeadReports"
										target="_blank">Follow Up</a></li>
								</sec:authorize>

								<sec:authorize url="/HomeCountryTreatment/HCTQuickLeads">
									<li><a id="Hctpendding"
										href="<%=context%>/HomeCountryTreatment/HCTQuickLeads.htm?status=pending"
										target="_blank">Pending</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/Skin/SkinReports','/Skin/SkinReportSmsEmail','/Sleep/SleepReports','/Sleep/SleepReportSmsEmail','/Skin/SkinSummaryReports','/Sleep/SleepSummaryReports','/Skin/SkinSummaryAutomation','/Sleep/SleepSummaryAutomation')">
						<li id="genetics" class="parent"><a
							href="javascript:void(0);"> <i class="fa fa-edit"></i> <span>DNAwise
									Skin and Sleep</span>
						</a>
							<ul class="children">
								<sec:authorize url="/Skin/SkinReports">
									<li><a id="SkinReports"
										href="<%=context%>/Skin/SkinReports">Skin Report</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/Skin/SkinReportSmsEmail">
									<li><a id="SkinReportsSmsEmail"
										href="<%=context%>/Skin/SkinReportSmsEmail">Skin Report
											SMS/EMAIL UI</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/Skin/SkinSummaryReports">
									<li><a id="SkinReports"
										href="<%=context%>/Skin/SkinSummaryReports">Skin Summary
											Report</a></li>
								</sec:authorize>
							</ul>
							 <ul class="children">
								<sec:authorize url="/Skin/SkinSummaryAutomation">
									<li><a id="SkinReportsAutomation"
										href="<%=context%>/Skin/SkinSummaryAutomation">Skin Summary
											Automation</a></li>
								</sec:authorize>
							</ul> 
							<ul class="children">
								<sec:authorize url="/Sleep/SleepReports">
									<li><a id="SleepReports"
										href="<%=context%>/Sleep/SleepReports">Sleep Report</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/Sleep/SleepReportSmsEmail">
									<li><a id="SleepReportSmsEmail"
										href="<%=context%>/Sleep/SleepReportSmsEmail">Sleep Report
											SMS/EMAIL UI</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/Sleep/SleepSummaryReports">
									<li><a id="SleepSummaryReports"
										href="<%=context%>/Sleep/SleepSummaryReports">Sleep
											Summary Report</a></li>
								</sec:authorize>
							</ul>
							 <%-- <ul class="children">
								<sec:authorize url="/Sleep/SleepSummaryAutomation">
									<li><a id="SleepSummaryReports"
										href="<%=context%>/Sleep/SleepSummaryAutomation">Sleep
											Summary Automation</a></li>
								</sec:authorize>
							</ul> --%>
							</li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/Genetics/GeneticsReportsSmsEmail','/Genetics/MedSummaryReport','/Genetics/GeneticsReports','/Genetics/GeneticsGlobeReports','/Genetics/GeneHealthPanelDataMaster','/Genetics/GeneNutriPanelDataMaster','/Genetics/GeneCounselingSummaryMaster','/Genetics/GeneSummaryReportMaster','/Genetics/GeneticsSummaryReports','/Genetics/SummaryReportsSmsEmail','/Genetics/GeneFoodSourcesDataMaster','/Genetics/GeneHindiRef','/Genetics/GeneSummaryAutoMaster','/Genetics/GeneGlossaryMaster','/Genetics/SummaryAutomation','/Genetics/GeneCustomerEmailIdUpdate','/Genetics/GeneExportData','/Genetics/NewSummaryAutomation')">
						<li id="genetics" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Genetics
									DNAwise Reports</span></a>
							<ul class="children">
								<sec:authorize url="/Genetics/GeneticsReportsSmsEmail">
									<li><a id="GeneticsReportsSmsEmail"
										href="<%=context%>/Genetics/GeneticsReportsSmsEmail.htm">Genetics
											Report SMS/EMAIL UI</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneticsReports">
									<li><a id="GeneticsReport"
										href="<%=context%>/Genetics/GeneticsReports.htm">Genetics
											Report</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneticsGlobeReports">
									<li><a id="GeneticsGlobeReports"
										href="<%=context%>/Genetics/GeneticsGlobeReports.htm">Genetics
											Globe Report</a></li>
								</sec:authorize>
								<%--  <sec:authorize url="/Genetics/MedSummaryReport">
                                       <li><a id="MedSummaryReport" href="<%= context%>/Genetics/MedSummaryReport.htm">Med Summary Report</a></li> 
                                    </sec:authorize>  --%>
								<sec:authorize url="/Genetics/GeneHealthPanelDataMaster">
									<li><a id="GeneHealthPanelDataMaster"
										href="<%=context%>/Genetics/GeneHealthPanelDataMaster.htm">Genetics
											Health Panel Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneNutriPanelDataMaster">
									<li><a id="GeneNutriPanelDataMaster"
										href="<%=context%>/Genetics/GeneNutriPanelDataMaster.htm">Genetics
											Nutrition Panel Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneCounselingSummaryMaster">
									<li><a id="GeneCounselingSummaryMaster"
										href="<%=context%>/Genetics/GeneCounselingSummaryMaster.htm">Genetics
											Counseling Summary Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneSummaryReportMaster">
									<li><a id="GeneSummaryReportMaster"
										href="<%=context%>/Genetics/GeneSummaryReportMaster.htm">Genetics
											Summary Report Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneticsSummaryReports">
									<li><a id="GeneticsSummaryReports"
										href="<%=context%>/Genetics/GeneticsSummaryReports.htm">Genetics
											Summary Report</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneticsBulkProcessing">
									<li><a id="GeneticsBulkProcessing"
										href="<%=context%>/Genetics/GeneticsBulkProcessing.htm">Genetics
											Report Bulk Processing</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/SummaryReportsSmsEmail">
									<li><a id="SummaryReportsSmsEmail"
										href="<%=context%>/Genetics/SummaryReportsSmsEmail.htm">Genetics
											Summary Report SMS/EMAIL UI</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneHealthCurationMaster">
									<li><a id="GeneHealthCurationMaster"
										href="<%=context%>/Genetics/GeneHealthCurationMaster.htm">Genetics
											Health Curation Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneNutriCurationMaster">
									<li><a id="GeneNutriCurationMaster"
										href="<%=context%>/Genetics/GeneNutriCurationMaster.htm">Genetics
											Nutrition Curation Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneFoodSourcesDataMaster">
									<li><a id="GeneFoodSourcesDataMaster"
										href="<%=context%>/Genetics/GeneFoodSourcesDataMaster.htm">Genetics
											Food Sources Panel Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneHindiRef">
									<li><a id="GeneHindiRef"
										href="<%=context%>/Genetics/GeneHindiRef.htm">Genetics
											Hindi Reference</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneGlossaryMaster">
									<li><a id="GeneGlossaryMaster"
										href="<%=context%>/Genetics/GeneGlossaryMaster.htm">Gene
											Glossary Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneSummaryAutoMaster">
									<li><a id="GeneSummaryAutoMaster"
										href="<%=context%>/Genetics/GeneSummaryAutoMaster.htm">Genetics
											Summary Automation Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/SummaryAutomation">
									<li><a id="SummaryAutomation"
										href="<%=context%>/Genetics/SummaryAutomation.htm">Summary
											Automation Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/NewSummaryAutomation">
									<li><a id="NewSummaryAutomation"
										href="<%=context%>/Genetics/NewSummaryAutomation.htm">New
											Summary Automation Master</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneCustomerEmailIdUpdate">
									<li><a id="EmailIdUpdate"
										href="<%=context%>/Genetics/GeneCustomerEmailIdUpdate.htm">Email
											Id Update</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/GeneExportData">
									<li><a id="GeneExportData"
										href="<%=context%>/Genetics/GeneExportData.htm">MED Gene
											Export</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/Summary">
									<li><a id="Genesummarycust"
										href="<%=context%>/Genetics/Summary.htm">DNAWise Summary Customization</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/Genetics/MEDNAwiseReports','/Genetics/MEDNAwiseSummaryReports','/Genetics/MEDNAwiseReportSmsEmail','/Genetics/MednawiseSummaryAutomation','/Genetics/MEDNAwiseSummaryReportSmsEmail','/Genetics/MednawiseResearchReport','/Genetics/MednawiseCustSummaryAutomation')">
						<li id="genetics" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>MEDNAWISE
									Report</span></a>
							<ul class="children">
								<sec:authorize url="/Genetics/MEDNAwiseReports">
									<li><a id="MEDNAwiseReports"
										href="<%=context%>/Genetics/MEDNAwiseReports.htm">MEDNAwise
											Report</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MEDNAwiseReportSmsEmail">
									<li><a id="MEDNAwiseReportSmsEmail"
										href="<%=context%>/Genetics/MEDNAwiseReportSmsEmail.htm">MEDNAwise
											Report SMS/EMAIL UI</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MednawiseSummaryAutomation">
									<li><a id="MednawiseSummaryAutomation"
										href="<%=context%>/Genetics/MednawiseSummaryAutomation.htm">MEDNAwise
											Summary Automation</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MednawiseCustSummaryAutomation">
									<li><a id="MednawiseSummaryCustAutomation"
										href="<%=context%>/Genetics/MednawiseCustSummaryAutomation.htm">MEDNAwise
											Summary Customization</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MEDNAwiseSummaryReportSmsEmail">
									<li><a id="MEDNAwiseSummaryReportSmsEmail"
										href="<%=context%>/Genetics/MEDNAwiseSummaryReportSmsEmail.htm">MEDNAwise
											Summary Report SMS/EMAIL UI</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MednawiseSummaryReports">
									<li><a id="MEDNAwiseSummaryReports"
										href="<%=context%>/Genetics/MednawiseSummaryReports.htm">MEDNAwise
											Summary Reports</a></li>
								</sec:authorize>
								<sec:authorize url="/Genetics/MednawiseResearchReport">
									<li><a id="MednawiseResearchReport"
										href="<%=context%>/Genetics/MednawiseResearchReport.htm">MEDNAwise
											Research Reports</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/GeneticsOtherLabReports/LabReports')">
						<li id="genetics" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Other
									LABS Report</span></a>
							<ul class="children">
								<sec:authorize url="/GeneticsOtherLabReports/LabReports">
									<li><a id="LabReports"
										href="<%=context%>/GeneticsOtherLabReports/LabReports.htm">LAB
											Reports</a></li>
								</sec:authorize>
								<%-- <sec:authorize url="/Genetics/MEDNAwiseReportSmsEmail">
                                       <li><a id="MEDNAwiseReportSmsEmail" href="<%= context%>/Genetics/MEDNAwiseReportSmsEmail.htm">MEDNAwise Report SMS/EMAIL UI</a></li> 
                                    </sec:authorize> --%>
							</ul></li>
					</sec:authorize>

					<sec:authorize
						access="hasCustomPermission('/UaeCorporate/LeadReports','/UaeCorporate/UaeCorporateLeadFollowUp')">
						<li id="uaecorporate" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>UAE
									Corporate</span></a>
							<ul class="children">
								<sec:authorize url="/UaeCorporate/LeadReports">
									<li><a id="UaeCorporateReport"
										href="<%=context%>/UaeCorporate/LeadReports.htm">Corporate
											Leads Tracker</a></li>
								</sec:authorize>
								<sec:authorize url="/UaeCorporate/UaeCorporateLeadFollowUp">
									<li><a id="UaeCorporateLeadFollowUp"
										href="<%=context%>/UaeCorporate/UaeCorporateLeadFollowUp.htm">Followup
											Master</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/mobileApp/messenger','/mobileApp/maCheckupCenter','/mobileApp/maEvent','/mobileApp/videoConsole','/mobileApp/SeminorTraining','/mobileApp/DateManageOnIndusite','/mobileApp/MobileUserTrackingIHP')">
						<li id="mobileApp" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Mobile
									App</span></a>
							<ul class="children">
								<sec:authorize url="/mobileApp/messenger">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/messenger.htm">Messenger</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/maEvent">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/maEvent.htm">Event\Activity
											Master</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/maCheckupCenter">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/maCheckupCenter.htm">Checkup
											Center Master</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/mobileUserTracking">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/mobileUserTracking.htm">User
											Tracking Report</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/videoConsole">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/videoConsole.htm">Video
											Console</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/SeminorTraining">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/SeminorTraining.htm">Seminar
											And Training</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/DateManageOnIndusite">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/DateManageOnIndusite.htm">Indusites
											Informative Message</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/mobileApp/NotificationConsole">
									<li><a id="messenger"
										href="<%=context%>/mobileApp/NotificationConsole.htm">Notification
											Console</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<li><a id="messenger"
									href="<%=context%>/mobileApp/IndusBuddyNotificationConsole.htm">IndusBuddy
										- Notification Console</a></li>
							</ul>
							<ul class="children">
								<li><a id="messenger"
									href="<%=context%>/mobileApp/upsellingIHPNotifi">IndusHealthPlus
										- Upselling WhatsApp Console</a></li>
							</ul>
							<ul class="children">
								<li><a id="usertrackingihp"
									href="<%=context%>/mobileApp/MobileUserTrackingIHP">User
										Tracking IHP</a></li>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/hims/uploadHIMSExcel','/hims/showHimsReports')">
						<li id=hims class="parent"><a href="javascript:void(0);"><i
								class="fa fa-edit"></i> <span>HIMS</span></a>
							<ul class="children">
								<sec:authorize url="/hims/uploadHIMSExcel">
									<li><a id="hims"
										href="<%=context%>/hims/uploadHIMSExcel.htm">Upload
											Records</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/hims/showHimsReports">
									<li><a id="hims"
										href="<%=context%>/hims/showHimsReports.htm">Reports</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/hims/dashboard">
									<li><a id="hims" href="<%=context%>/hims/dashboard.htm">Dashboard</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/emp/dsrManagement','/emp/getEmployeesList','/emp/getSprintDetailList','/emp/getSprintSchedular','/emp/getDsrReportList','/emp/getUserMappingTab','/emp/getSuperProjectAndProjectTab')">
						<li id=emp class="parent"><a href="javascript:void(0);"><i
								class="fa fa-edit"></i> <span>Employee Mgmt SYS.</span></a>
							<ul class="children">
								<sec:authorize url="/emp/getEmployeesList">
									<li><a id="emp" href="<%=context%>/emp/dsrManagement.htm">DSR</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/emp/getSprintDetailList">
									<li><a id="emp"
										href="<%=context%>/emp/dsrSprintMaster.htm">Sprint Master</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/emp/getSprintSchedular">
									<li><a id="emp"
										href="<%=context%>/emp/dsrSprintSchedular.htm">Sprint
											Schedular</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/emp/getDsrReportList">
									<li><a id="emp"
										href="<%=context%>/emp/dsrReportManagement.htm">Sprint
											Report</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/emp/getUserMappingTab">
									<li><a id="emp"
										href="<%=context%>/emp/dsrUserMappingTab.htm">DSR User
											Mapping</a></li>
								</sec:authorize>
							</ul>
							<ul class="children">
								<sec:authorize url="/emp/getSuperProjectAndProjectTab">
									<li><a id="emp"
										href="<%=context%>/emp/dsrSuperProjectAndProjectTab.htm">DSR
											SuperProject And Project</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/client_details/ClientDetails')">
						<li id="clientdetails" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Client
									Details</span></a>
							<ul class="children">
								<sec:authorize url="/client_details/ClientDetails">
									<li><a id="ClientDetails"
										href="<%=context%>/client_details/ClientDetails.htm" target="">Insert
											Client Details</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
					<sec:authorize
						access="hasCustomPermission('/Genetics/genarateReport')">
						<li id="genaratereport" class="parent"><a
							href="javascript:void(0);"><i class="fa fa-edit"></i> <span>Report Genaration
									</span></a>
							<ul class="children">
								<sec:authorize url="/Genetics/genarateReport">
									<li><a id="genaratereport"
										href="<%=context%>/Genetics/ReportGenarate.htm" target="">Genarate Report Section
											</a></li>
								</sec:authorize>
							</ul></li>
					</sec:authorize>
				</ul>


			</div>
			<!-- leftpanel -->