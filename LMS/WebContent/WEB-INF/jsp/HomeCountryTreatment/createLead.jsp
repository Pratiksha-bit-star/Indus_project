<%@ include file="../HeaderWithLeftPanel.jsp" %>
<div class="newCustomlead">
<%@ include file="HTC_New_Form.jsp" %>  
<script>
$('#newform').trigger("reset");
$("#flag").val("createlead");
$("#popupButton").show();
$("#submitButtonWait").hide();
$("#followupDate").datepicker('enable');
$("#followupTime").prop('disabled', false); 
$('#submitButtonError').hide();
var sPageURL = window.location.pathname.substring(context.length + 1);
if(sPageURL == 'EditLeads.htm'){
	 $('#disableid1').show();
}
$('#disableid1').hide();
$("#AddNewLeadForm").show();	
$("#contact_no").focus();
$('#datepickerLeadDate').val(getCurrentDateTimeAsString());
$('#followupDate').val(getCurrentDateAsString());
$('#close').click(function(){
	 window.location="LeadsReports.htm";
	});
</script>
</div>