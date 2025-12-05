<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<% String context = request.getContextPath();%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
	<title>View Status</title>
	<link href="<%= context%>/css/jquery.datetimepicker.css" rel="stylesheet">
	<link href="<%= context%>/css/style.default.css" rel="stylesheet">
	<link href="<%= context%>/css/select2.css" rel="stylesheet">		
	<link href="<%= context%>/css/simplegrid.css" rel="stylesheet" />
	<link href="<%= context%>/css/style.datatables.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.responsive.css" rel="stylesheet">
	<link href="<%= context%>/css/dataTables.bootstrap.css" rel="stylesheet">
	<link rel="stylesheet" type="text/css" href="<%= context%>/css/form.css">	
<style type="text/css">
	#updateForm .fieldgroup label { color: red; text-align: center;}
	.dataTables_scrollBody{height:300px !important;}
	.col-1-3{width:33.33% !important; border:0px solid red;}
	.form{margin:0px !important;  }
	.basic-grey select, .basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{width:43% !important}
	.basic-grey label > span{ width:35% !important; margin-top: 0 !important;}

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
<script src="<%= context%>/js/custom.js"></script>
<script src="<%= context%>/js/functions.js"></script> 
<script type="text/javascript" src="<%= context%>/js/jquery-validate.js"></script>
<script>

jQuery(document).ready(function()
{
    var getfeedback = ${feedbackList};
    jQuery('#basicTable').DataTable(
    {
       "columnDefs": [{"targets" : 3, "visible" : false}],
  	   responsive: true,    	       
  	   "scrollY": "150px",
  	   "scrollX": true,
  	   scrollCollapse: true,
  	   "data": getfeedback,
  	   "columns": [
  	        	     { "title": "Record_id" },
  	        	     { "title": "Followupdate" },
  	        	     { "title": "Open/Closed" },
  	        	     { "title": "Feedback", "class": "center", "width": '30%' },
  	        	     { "title": "Source Through", "class": "center" },
  	        	     { "title": "Status", "class": "center" },
  	        	     { "title": "Substatus", "class": "center" },
  	        	     { "title": "Valid/Invaid", "class": "center" },
  	        	     { "title": "CurrentDate", "class": "center" },    	                       	               
  	        	     { "title": "Updated By", "class": "center" },
  	        	     { "title": "Valid/Invalid Reason", "class": "center" }  
  	        	  ],   
  	    order: [[0, 'asc']],
  	    stateSave: false,
  	    bFilter: false,
  	    iDisplayLength: 5,
  	    language : {    				
  	  	              "decimal": ",",
  	  	              "thousands": ".",
  	  	              "lengthMenu": "",
  	  	              "zeroRecords": "No records available",
  	  	              "info": "",
  	  	              "infoEmpty": "No records available",
  	  	              "infoFiltered": "(filtered from _MAX_ total records)"   				
    			   },
        destroy : "true"    	   
    });
});

</script>

</head>
<body>
	<div class="col-1-1" style="margin-top:10px">
        <div class="contentpanel" style="margin-top:-30px !important;">
            <div class="panel panel-primary-head">                      
				<table id="basicTable" class="table table-striped table-bordered responsive">
				</table>
			</div>
        </div>
	</div>
</body>
</html>