<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@page import="java.util.Calendar"%>
<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<title>Update Feedback</title>
<link href="<%= context%>/css/jquery.datetimepicker.css"
	rel="stylesheet">
<link href="<%= context%>/css/style.default.css" rel="stylesheet">
<link href="<%= context%>/css/select2.css" rel="stylesheet">
<link href="<%= context%>/css/simplegrid.css" rel="stylesheet" />
<link href="<%= context%>/css/style.datatables.css" rel="stylesheet">
<link href="<%= context%>/css/dataTables.responsive.css"
	rel="stylesheet">
<link href="<%= context%>/css/dataTables.bootstrap.css" rel="stylesheet">
<link rel="stylesheet" type="text/css" href="<%= context%>/css/form.css">
<link href="<%= context%>/css/styles.css" rel="stylesheet">

<style type="text/css">
#updateForm .fieldgroup label {
	color: red;
	text-align: center;
}

.dataTables_scrollBody {
	height: 150px !important;
}
</style>

<script src="<%= context%>/js/jquery-1.11.1.min.js"></script>
<script src="<%= context%>/js/jquery-ui-1.10.3.min.js"></script>
<script src="<%= context%>/js/jquery-migrate-1.2.1.min.js"></script>
<script src="<%= context%>/js/jquery.datetimepicker.js"></script>
<script src="<%= context%>/js/modernizr.min.js"></script>
<script src="<%= context%>/js/pace.min.js"></script>
<script src="<%= context%>/js/retina.min.js"></script>
<script src="<%= context%>/js/jquery.dataTables.min.js"></script>
<script src="<%= context%>/js/dataTables.bootstrap.js"></script>
<script src="<%= context%>/js/select2.min.js"></script>
<script type="text/javascript" src="<%= context%>/js/jquery-validate.js"></script>
<script type="text/javascript"
	src="<%= context%>/js/jquery.date-dropdowns.js"></script>
<script src="<%= context%>/js/jquery.blockUI.js"></script>
<script src="<%= context%>/js/customValidation.js"></script>
<script>
jQuery(document).ready(function(){
	 var getfeedback  = ${getmodeldata};
	 var url=location.href; 
	 if(url.substring(url.lastIndexOf("?")+1,url.lastIndexOf("=")) =='PhcDetails') {
		 jQuery('#basicTable').DataTable(
		    	    {        	   
		    	       responsive: true,    	       
		    	       scrollCollapse: true,
		    	       "data": getfeedback,
		    	       "columns": [ 	                     	                 
		    	                    { "title": "Record ID" ,"data" : "record_id"},   	                     	                 
		    	                    { "title": "first_name", "class": "center" ,"data" : "first_name"},
		    	                    { "title": "last_name", "class": "center" ,"data" : "last_name"},
		    	                    { "title": "email", "class": "center" ,"data" : "email"},
		    	                    { "title": "mobile", "class": "center" ,"data" : "mobile"},    
		    	                    { "title": "city", "class": "center" ,"data" : "city"}, 
		    	                    { "title": "state", "class": "center" ,"data" : "state"},    
		    	                    { "title": "occupation", "class": "center" ,"data" : "occupation"},  
		    	                    { "title": "Activity Id", "class": "center" ,"data" : "activityid"}, 
		    	                    { "title": "PHC Team Location", "class": "center" ,"data" : "group_location"}, 
		    	                    { "title": "PHC Status", "class": "center" ,"data" : "status"},  
		    	                    { "title": "creationDate", "class": "center" ,"data" : "creationDate"}, 
		    	                    { "title": "Created By", "class": "center" ,"data" : "createdby"}, 
		    	                    { "title": "Updated By", "class": "center" ,"data" : "updatedBy"}, 
		    	                ],
		    	                
		    	       order: [[0, 'desc']],
		    	       stateSave: false,
		    	       bFilter: false,
		    	       language : {    				
					    	    	"decimal": ",",
					    			"thousands": ".",
					    			"lengthMenu": "",
					    			"zeroRecords": "Nothing found - sorry",
					    			"info": "",
					    			"infoEmpty": "No records available",
					    			"infoFiltered": "(filtered from _MAX_ total records)"   				
		    			},
		    	       destroy : "true"    	   
		    	    });
	 } else  if(url.substring(url.lastIndexOf("?")+1,url.lastIndexOf("=")) == 'LeadDetails'){
		 jQuery('#basicTable').DataTable(
		    	    {        	   
		    	       responsive: true,    	       
		    	       scrollCollapse: true,
		    	       "data": getfeedback,
		    	       "columns": [ 	                     	                 	                     	                 
		    	                    { "title": "Record ID" ,"data" : "record_id"},   	                     	                 
		    	                    { "title": "Lead Name", "class": "center" ,"data" : "lead_name"},
		    	                    { "title": "Contact No", "class": "center" ,"data" : "mobile"},
		    	                    { "title": "Email", "class": "center" ,"data" : "email"},    
		    	                    { "title": "PHC Team Location", "class": "center" ,"data" : "groupLocation"},
		    	                    { "title": "Activity ID", "class": "center" ,"data" : "activityId"}, 
		    	                    { "title": "City", "class": "center" ,"data" : "cityName"},    
		    	                    { "title": "Country", "class": "center" ,"data" : "country"},  
		    	                    { "title": "Status", "class": "center" ,"data" : "currentleadstatus"}, 
		    	                    { "title": "Sale Type", "class": "center" ,"data" : "saletype"}, 
		    	                    { "title": "Package Amount", "class": "center" ,"data" : "packageamount"}, 
		    	                    { "title": "Organiser PHC", "class": "center" ,"data" : "organiserphc"}, 
		    	                    { "title": "Package Taken", "class": "center" ,"data" : "packagetaken"}, 
		    	                    { "title": "No Of FolowUps", "class": "center" ,"data" : "nooffolowups"}, 
		    	                    { "title": "Creation Date", "class": "center" ,"data" : "creationDate"}, 
		    	                    { "title": "Created By", "class": "center" ,"data" : "createdBy"},
		    	                    { "title": "Updated By", "class": "center" ,"data" : "updatedBy"},
		    	                ],
		    	                
		    	       order: [[0, 'desc']],
		    	       stateSave: false,
		    	       bFilter: false,
		    	       language : {    				
					    	    	"decimal": ",",
					    			"thousands": ".",
					    			"lengthMenu": "",
					    			"zeroRecords": "Nothing found - sorry",
					    			"info": "",
					    			"infoEmpty": "No records available",
					    			"infoFiltered": "(filtered from _MAX_ total records)"   				
		    			},
		    	       destroy : "true"    	   
		    	    });
	 }					
});
</script>
</head>
<body>
     <table id="basicTable" class="table table-striped table-bordered responsive">
     </table>
</body>
</html>