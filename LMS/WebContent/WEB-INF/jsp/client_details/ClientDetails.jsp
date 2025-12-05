<%@ include file="../HeaderWithLeftPanel.jsp"%>
<%-- <script src="<%= context%>/js/genetics/geneticsreportSmsEmail.js"></script> --%>

<%
	String userName = (String) request.getSession().getAttribute("userName");
	if (userName == null || userName.isEmpty()) {
		request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
	}
%>

<script type="text/javascript">
  //window.open("https://staging.indushealthplus.com/User_reports/");
  window.open("https://staging.indushealthplus.com/B2BIndusHealthPlusApis/ClientDetails")
</script>
