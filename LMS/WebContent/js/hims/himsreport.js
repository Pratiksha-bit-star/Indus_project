jQuery(document).ready(function()
{	
	$("#HIMS_Start_Date").datepicker({
	      dateFormat: 'dd-mm-yy',
	      maxDate: 0,
	      onSelect: function(datetext)
	      {
	    	  $('#HIMS_Start_Date').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	  $("#HIMS_END_Date").datepicker({
	      dateFormat: 'dd-mm-yy',
	      maxDate: 0,
	      onSelect: function(datetext)
	      {
	    	 $('#HIMS_END_Date').val(datetext);
	      }
	   }).datepicker('setDate', new Date());
	  	 $( "#hims" ).addClass( "active" );

   //----------------------------------------new form open ---------------------------------------------

});	

function getCurrentDateAsString()
{
	
	
	var d =  new Date();
	var m = (d.getMonth() + 1);
	var month = m < 10 ? ("0" + m) : m;

	var day = d.getDate() ;	
	day = day < 10 ? ("0" + day) : day;	

	var hour = d.getHours();
	hour = hour < 10 ? ("0" + hour) : hour;	
	
	var mins = d.getMinutes();
	mins = mins < 10 ? ("0" + mins) : mins;
	
	var secs=d.getSeconds();
	secs = secs < 10 ? ("0" + secs) : secs;
	
	return d.getFullYear() + "-" + month + "-" + day + " " +hour +": "+mins+": "+secs;
}


function getDatatable(datatableColumns, response,HIMSType) 
{
	$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
	if(HIMSType == "HIRDLPL" | HIMSType == "HIRIHP" | HIMSType == "ALLHIR" ){
		var table =  jQuery('#exRowTable').DataTable(
				   {
					   
					   
					   "columnDefs": [
				 	                 {
				 	                   "data": null,
				 	                   "defaultContent": "N/A",
				 	                   "targets": "_all"
				 	                 }    	                 
				 	              ],
				      paging: true,
				      responsive:false,
				      "autoWidth": false,
				      "scrollY": 500,
				      "scrollX": true,
				      "data": response,
				      "columns" :datatableColumns,
				      "bSort": true,
				      "order": [[ 0, "desc"]],
				      stateSave: false,
				      //"aDataSort":null,
				      "bDestroy" : true,    
				      "pageLength": 100,
				      "bProcessing": true,
				      "deferRender": true
				   });
	} else {
		var table =  jQuery('#exRowTable').DataTable(
				   {
					   
					   
					   "columnDefs": [
				 	                 {
				 	                   "data": null,
				 	                   "defaultContent": "N/A",
				 	                   "targets": "_all"
				 	                 }    	                 
				 	              ],
				      paging: true,
				      responsive:false,
				      "autoWidth": false,
				      "scrollY": 500,
				      "scrollX": true,
				      "data": response,
				      "columns" :datatableColumns,
				      "bSort": true,
				      "order": [[ 0, "asc"]],
				      stateSave: false,
				      //"aDataSort":null,
				      "bDestroy" : true,    
				      "pageLength": 100,
				      "bProcessing": true,
				      "deferRender": true
				   });
	}
  
}
//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadAgencyData( link )
{ 
	var datatableColumns = [];
	if(link=="getHimsDashboard.htm"){
		var str = $("#himsDashbordform").serialize();	
	}
	else{
		var str = $("#himsreportform").serialize();
	}
	var hims_type = "";
	if(document.getElementById("hirtype")) {
		hims_type = document.getElementById("hirtype").value;
	}
	
	if(document.getElementById("report_types")) {
		hims_type=document.getElementById("report_types").value;
		if(hims_type == "City Wise Monthly Report")
			{
			hims_type=document.getElementById("report_types").value;
			}
		else{
			if(document.getElementById("hims_type")) {
			hims_type=document.getElementById("hims_type").value;
			}
		}
		
	}
	
	if($("#HIMS_Start_Date").val()!="" && $("#HIMS_END_Date").val()!=""){
  	  var startDate = $('#HIMS_Start_Date').val().split('-');
  	  var endDate = $('#HIMS_END_Date').val().split('-');
  	  var monthDiff = startDate[1]- endDate[1];
      var yearDiff = startDate[2]- endDate[2];
      var date1 = new Date(startDate);
      var date2 = new Date(endDate);
      var startdd = date1.getDate();
      var startmm = date1.getMonth()+1; //January is 0!
      var startyyyy = date1.getFullYear();
      var enddd = date2.getDate();
      var endmm = date2.getMonth()+1; //January is 0!
      var endyyyy = date2.getFullYear();
      if(startdd < 10){
    	  startdd = '0'+ startdd;
        }
      else{
    	  startdd =  startDate[1]; 
      }
      if(startmm < 10){
    	  startmm = '0' + startmm;
      }
      else{
    	  startmm =  startDate[0]; 
      }
      if(startyyyy="NaN")
    	  {
    	  startyyyy = startDate[2]; 
    	  }
      var sDate = startmm+'/'+startdd+'/'+startyyyy;
      if(enddd < 10){
    	  enddd = '0'+ enddd;
      }
      else{
    	  enddd = endDate[1]; 
      }
      if(endmm < 10){
    	  endmm = '0' + endmm;
      }
      else{
    	  endmm = endDate[0];
      }
      if(endyyyy="NaN")
	  {
    	  endyyyy = endDate[2]; 
	  }
      var eDate = endmm+'/'+enddd+'/'+endyyyy;
      var today = sDate;
    	  today = new Date(today.split('/')[2],today.split('/')[1]-1,today.split('/')[0]);
    	  var date2 = eDate;
    	  date2 = new Date(date2.split('/')[2],date2.split('/')[1]-1,date2.split('/')[0]);
    	  var timeDiff = Math.abs(date2.getTime() - today.getTime());
    	  var diffDays = Math.ceil(timeDiff / (1000 * 3600 * 24));    
	  if(diffDays > 60 ){
  		  var objErrDiv = document.getElementById('tableContainer');
  		  objErrDiv.innerHTML= 'Date Range Should be less than 2 Months.';
  	      objErrDiv.style.visibility='visible';
  	  } else{
  		  
  	   $('#loadingImage').show();
  	   $.ajax(
  	   {
  	      type: "GET",
  	      dataType: 'json',
  	      url: link,
  	      data: str,
  		   success: function(response) 
  		   	{
  			 var flag = 1;  
  			 var sPageURL = window.location.pathname.substring(context.length + 1);

  	      	 for(i in response) 
  	      	 {	
  	      		//If the response contains any data the flag will be set to 0, which means get will handle it.
  	      		flag = i;
  	      		//datatableColumns.push({"title":"Status","data": response[i].P_ID});	 
  				
  	      		 //Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.       		 
  	             
  	      		if(hims_type == "HIRDLPL")
  	      		{
  	      			
  	      			 var headers = ["Registration Date","Lab Number","First Name","Middle Name","Last Name","Age","Sex","Random Blood Sugar","RBS Range","RBS Unit","Cholesterol Result","Cholesterol Range","Cholesterol Unit","R Random Blood Sugar","R Serum Cholestrol"];
  	      		      
  	      		      var data    = ["P_RECORD_DATE","LAB_NUMBER","P_FIRST_NAME","P_MID_NAME","P_LAST_NAME","AGE","SEX","RANDOM_BLOOD_SUGAR","RBS_RANGE","RBS_UNIT","CHOLESTEROL_RESULT","CHOLESTEROL_RANGE","CHOLESREROL_UNIT","R_RANDOM_BLOOD_SUGAR","R_SERUM_CHOLESTROL"];
  	      			
  	      		}	
  	      		
  	      		if(hims_type == "HIRIHP")
  	      		{
  	      			
  	      			
  	      		
  	      	  var headers = ["Registration Date","Name","Adhar ID","Patient ID","Village Name","Tahsil","Age","Sex","Behavioral Risk factor-1(Tobacco)","Behavioral Risk factor-2(Alcohol)","Behavioral Risk factor-3(oil & Salt intake)","Behavioral Risk factor-4(exercise)","Height in cm","Weight","BMI","Systolic BP","Diasystolic BP","City","Age Range","R BMI","R Systolic BP","R Diasystolic BP"];
  	          
  	          var data    = ["P_RECORD_DATE","P_NAME","P_ADHAR_ID","P_ID","P_VILLAGE_NAME","P_TAHSIL","P_AGE","P_SEX","P_BEHAVE_RISK_FACTOR_ONE","P_BEHAVE_RISK_FACTOR_TWO","P_BEHAVE_RISK_FACTOR_OIL_SALT","P_BEHAVE_RISK_FACTOR_FOUR","P_HEIGHT","P_WEIGHT","P_BMI","P_SYSTOLIC_BP","P_DIASYSTOLIC_BP","P_CITY","R_AGE_RANGE","R_BMI","R_SYSTOLIC_BP","R_DIASYSTOLIC_BP"];
  	      		
  	      		}	 
  	      		if(hims_type == "ALLHIR")
  	      		{
  	             
  	      			var headers = ["Date","Name","Adhar ID","Patient ID","Village Name","Tahsil","Age","Sex","Behavioral Risk factor-1(Tobacco)","Behavioral Risk factor-2(Alcohol)","Behavioral Risk factor-3(oil & Salt intake)","Behavioral Risk factor-4(exercise)","Height in cm","Weight","BMI","Systolic BP","Diasystolic BP","City","Random Blood Sugar","cholesterol Result","Age Range","R BMI","R Systolic BP","R Diasystolic BP","R Random Blood Sugar","R Serum Cholestrol"];               
  	                var data    = ["P_RECORD_DATE_IHP","P_NAME","P_ADHAR_ID","P_ID","P_VILLAGE_NAME","P_TAHSIL","P_AGE","P_SEX","P_BEHAVE_RISK_FACTOR_ONE","P_BEHAVE_RISK_FACTOR_TWO","P_BEHAVE_RISK_FACTOR_OIL_SALT","P_BEHAVE_RISK_FACTOR_FOUR","P_HEIGHT","P_WEIGHT","P_BMI","P_SYSTOLIC_BP","P_DIASYSTOLIC_BP","P_CITY","RANDOM_BLOOD_SUGAR","CHOLESTEROL_RESULT","R_AGE_RANGE","R_BMI","R_SYSTOLIC_BP","R_DIASYSTOLIC_BP","R_RANDOM_BLOOD_SUGAR","R_SERUM_CHOLESTROL"];
  	      			
  	      		}	
  	      		if(hims_type == "SYSTOLIC_BP")
  	      		{
  	             
  	      			 
  	       			var headers = ["AGE RANGE","HIGH SYSTOLIC BP","LOW SYSTOLIC BP","NORMAL SYSTOLIC BP","BLANK SYSTOLIC BP","GRAND TOTAL"];               
  	                 var data    = ["R_AGE_RANGE","highCount","lowCount","normalCount","blankCount","GrandTotalCount"];
  	      			
  	      		}
  	      		if(hims_type == "DIASTOLIC_BP")
  	      		{
  	      			
  	                var headers = ["AGE RANGE","HIGH DIASTOLIC BP","LOW DIASTOLIC BP","NORMAL DIASTOLIC BP","BLANK DIASTOLIC BP","GRAND TOTAL"];               
  	                var data    = ["R_AGE_RANGE","highCount","lowCount","normalCount","blankCount","GrandTotalCount"];
  	      			
  	      		}
  	      		if(hims_type == "RANDOM_BLOOD_SUGAR")
  	      		{
  	             
  	      			var headers = ["AGE RANGE","BORDERLINEHIGH BLOOD SUGAR","HIGH RANDOM BLOOD SUGAR","LOW RANDOM BLOOD SUGAR","NORMAL RANDOM BLOOD SUGAR","BLANK RANDOM BLOOD SUGAR","GRAND TOTAL"];               
  	      			var data = ["R_AGE_RANGE","BoderlineHighCount","highCount","lowCount","normalCount","blankCount","GrandTotalCount"];  
  	      			
  	      		}
  	      		if(hims_type == "SERUM_CHOLESTROL")
  	      		{
  	             
  	      			var headers = ["AGE RANGE","BORDERLINE SERUM CHOLESTROL","HIGH SERUM CHOLESTROL","LOW SERUM CHOLESTROL","NORMAL SERUM CHOLESTROL","BLANK SERUM CHOLESTROL","GRAND TOTAL"];  
  	      			var data = ["R_AGE_RANGE","BoderlineCount","highCount","lowCount","normalCount","blankCount","GrandTotalCount"];  
  	      			
  	      		}
  	      		if(hims_type == "BMI")
  	      		{
  	      			var headers = ["AGE RANGE","NORMAL BMI","HIGH BMI","LOW BMI","BLANK BMI","GRAND TOTAL"];               
  	      			var data    = ["R_AGE_RANGE","normalCount","highCount","lowCount","blankCount","GrandTotalCount"];
  	      		}
  	      		if(hims_type == "City Wise Monthly Report")
  	      		{
  	      	        var headers = ["City","January","February","March","April","May","June","July","August","September","October","November","December","GRAND_TOTAL"];               
  	      			var  data = ["P_CITY","janCount","febCount","marCount","aprilCount","mayCount","junCount","julCount","augCount","sepCount","octCount","novCount","decCount","TotalCount"];
  	      		
  	      			var maxlen = response.length;
  	      		    var lastObj = response[maxlen-1];
  	      			for (var k in lastObj){
  	      		    if(lastObj[k] == 0){
  	      			    	if(k == 'janCount'){
  	          					    headers.splice(headers.indexOf('January'),1);
  	          						data.splice(data.indexOf('janCount'),1);
  	          				 } else if(k == "febCount"){
  	        	  						headers.splice(headers.indexOf('February'),1);
  	        	  						data.splice(data.indexOf('febCount'),1);
  	        	  			 }else if(k == "marCount"){
  	        	  						headers.splice(headers.indexOf('March'),1);
  	        	  						data.splice(data.indexOf('marCount'),1);
  	        	  			 }else if(k == "aprilCount"){
  	        	  						headers.splice(headers.indexOf('April'),1);
  	        	  						data.splice(data.indexOf('aprilCount'),1);
  	        	  		    }else if(k == "mayCount"){
  	        	  						headers.splice(headers.indexOf('May'),1);
  	        	  						data.splice(data.indexOf('mayCount'),1);
  	        	  		    }else if(k == "junCount"){
  	        	  						headers.splice(headers.indexOf('June'),1);
  	        	  						data.splice(data.indexOf('junCount'),1);
  	        	  		    }else if(k =="julCount"){
  	        	  						headers.splice(headers.indexOf('July'),1);
  	        	  						data.splice(data.indexOf('julCount'),1);
  	        	  		    }else if(k =="augCount"){
  	        	  						headers.splice(headers.indexOf('August'),1);
  	        	  						data.splice(data.indexOf('augCount'),1);
  	        	            }else if(k =="sepCount"){
  	        	  						headers.splice(headers.indexOf('September'),1);
  	        	  						data.splice(data.indexOf('sepCount'),1);
  	        	  	        }else if(k =="octCount"){
  	        	  						headers.splice(headers.indexOf('October'),1);
  	        	  						data.splice(data.indexOf('octCount'),1);
  	        	  		   }else if(k =="novCount"){
  	        	  						headers.splice(headers.indexOf('November'),1);
  	        	  						data.splice(data.indexOf('novCount'),1);
  	        	  		  }else if(k =="decCount"){
  	        	  						headers.splice(headers.indexOf('December'),1);
  	        	  						data.splice(data.indexOf('decCount'),1);
  	        	  		 } else if(k =="TotalCount"){
  	        	             flag = 1;
  	        	         }
  	        	  }
  	      	   }
  	     }
	
  	            for(var headerIndex = 0 ; headerIndex < headers.length; headerIndex++)
  	            {
  	                datatableColumns.push({"title": headers[headerIndex], "data": data[headerIndex]});
  	            }             	                   
  	             
  	            getDatatable(datatableColumns, response,hims_type);
  	         	 break;
  	          }

  	      	   if(flag === 1)
  	      		$('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
  	      	    $('#loadingImage').hide();		
  	       },
  	       error: function ( response ) 
  	       { 
  	          reloadIfSessionTimeout( response );
  	          $('#loadingImage').hide(); 
  	          showErrorText();
  	       }
  	   });
  	  } /*else {
  		  var objErrDiv = document.getElementById('tableContainer');
 		  objErrDiv.innerHTML= 'Date Range should be less than 2 months.';
 	      objErrDiv.style.visibility='visible';
  	  }*/
  	 } 
}

