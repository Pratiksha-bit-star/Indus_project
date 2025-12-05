
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
	<title>Update Feedback</title>
	<link href="css/jquery.datetimepicker.css" rel="stylesheet">
	<link href="css/style.default.css" rel="stylesheet">
	<link href="css/select2.css" rel="stylesheet">		
	<link href="css/simplegrid.css" rel="stylesheet" />
	<link href="css/style.datatables.css" rel="stylesheet">
	<link href="css/dataTables.responsive.css" rel="stylesheet">
	<link href="css/dataTables.bootstrap.css" rel="stylesheet">
	<link rel="stylesheet" type="text/css" href="css/form.css">	
<style type="text/css">
	#updateForm .fieldgroup label { color: red; text-align: center;}
	.dataTables_scrollBody{height:150px !important;}
</style>

<script src="js/jquery-1.11.1.min.js"></script>
<script src="js/jquery-ui-1.10.3.min.js"></script>
<script src="js/jquery-migrate-1.2.1.min.js"></script>
<script src="js/jquery.datetimepicker.js"></script>
<script src="js/modernizr.min.js"></script>
<script src="js/pace.min.js"></script>
<script src="js/retina.min.js"></script>
<script src="js/jquery.dataTables.min.js"></script>
<script src="js/dataTables.bootstrap.js"></script>
<script src="js/select2.min.js"></script>
<script src="js/functions.js"></script>
<script src="js/custom.js"></script>
<script type="text/javascript" src="js/jquery-validate.js"></script>
<script><!--
jQuery(document).ready(function(){
	
	
    var getfeedback = ${getmodeldata};
    jQuery('#basicTable').DataTable(
    	    {        	   
    	       responsive: true,    	       
    	       "scrollY": "350px",
    	       "scrollX": true,
    	       scrollCollapse: true,
    	       "data": getfeedback,
    	        "columns": [
    	                    { "title": "Feedback ID", "data":"feedback_id" },
    	                    { "title": "TR Record ID","data":"trRecordID"  },
    	                    { "title": "Feedback","data":"feedback"  },
    	                    { "title": "Current Date","data":"current_date","class": "center", "width": '30%' },
    	                    { "title": "Caller Name","data":"caller_name","class": "center" },
    	                    { "title": "Sale Type","data":"sale_type","class": "center" },
    	                    { "title": "Open Close","data":"openclose","class": "center" },
    	                    { "title": "Txn Current Status","data":"txtCurrentStatus","class": "center" },
    	                    { "title": "City","data":"city","class": "center" },    	                       	               
    	                    { "title": "Forwarded To","data":"forwardedTo","class": "center" }                   
    	                ],
    	                
    	       order: [[0, 'asc']],
    	       stateSave: false,
    	       bFilter: false,
    	       iDisplayLength: 5,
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
    
    var benDetail = ${apptDetail};
    //if(benDetail)
    {
       jQuery('#benDetailTable').DataTable(
       {        	   
          responsive: true,    	       
          "scrollY": "200px",
          "scrollX": true,
          scrollCollapse: true,
          "data": benDetail,
          "columns": [
                       { "title": "Record ID", "data":"rec_id" },
                       { "title": "Member ID","data":"member_id" },
                       { "title": "Beneficiary Name","data":"beneficiary_name" },
                       { "title": "Gender","data":"gender" },
                       { "title": "DOB","data":"dateOfBirth" },
                       { "title": "Beneficiary Contact No.","data":"ben_contact_no" },
                       { "title": "Beneficiary email","data":"ben_email" },
                       { "title": "Appointment Number","data":"appt_number" }, 
                       { "title": "Appointment Date","data":"appt_date" }, 
                       { "title": "Product Code","data":"product_code" },
                       { "title": "Product Name","data":"productname" },
                       { "title": "Centre Name","data":"centrename" },
                       { "title": "City","data":"cityname" },
                       { "title": "Age","data":"age" },
                       { "title": "Processed Date","data":"processed_date" },
                       { "title": "Track ID","data":"trackid" },
                       { "title": "Address","data":"address" },
                     ],
           order: [[0, 'asc']],
           stateSave: false,
           bFilter: false,
           iDisplayLength: 5,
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
	<h4 align="center">View Feedback</h4>
	<div style="">
        <div class="contentpanel">
            <div class="panel panel-primary-head">                      
				<table id="basicTable" class="table table-striped table-bordered responsive">	
				</table>
			</div>
        </div>
	</div>
	
    <h4 align="center">Beneficiary Details</h4>
	<div style="">
        <div class="contentpanel">
            <div class="panel panel-primary-head">                      
				<table id="benDetailTable" class="table table-striped table-bordered responsive">
				</table>
			</div>
        </div>
	</div>
	

</body>
</html>