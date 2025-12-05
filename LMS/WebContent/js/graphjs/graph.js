var colorpalette =  ["#2d4d86","#9bafb6","#2d3d4d","#684690","#64aa23","#a7caf0","#e08500","#14b0d1","#727272","#f1595f","#9e66ab","#cd7058"  ,"#599ad3","#f9a65a","#d77fb3"];
                   
                    
                     
                     
var vStrokeColor = "rgba(220,220,220,0.8)";
var vHighlightFill = "rgba(220,220,220,0.75)";
var vHighlightStroke = "rgba(220,220,220,1)";

 /* var colorpalette=["#b06144","#44aeb0","#873c9a","#939393","#1b0a0e","#a1c480","#b04644","#46271b","#7874ca"]; lalit dim first slot */
 /* var colorpalette=["#FF8000","#00BFFF","#DF01D7","#999999","#280000","#82FA58","#FF4000","#663300","#F781F3"];first slot */
 /* var colorpalette=["#68bfd1","#309db9","#097aa4","#4994b5","#0f6395","#376d9b","#5b77a1","#3f538b","#7c8eb3"]; lalit std color (blue gradient)*/
   	
function displaybargraph(result)
{
    
	if(result.status == 'success')
	{
		var labelAndData = getLabelandData(result.response);
		var barObject = getBarObject(labelAndData);
		generateBarGraph(barObject);
		var doughnutObject = getdoughnutObject(labelAndData);
		generateDoughnutGraph(doughnutObject);
		showCount(labelAndData);
	}
}
function displaydashboardbargraph(result, type_of_graph) {
	if (result.status == 'success') {
		var labelAndData = getLabelandData(result.response);
		var barObject = getBarObject(labelAndData);
		generateBarGraph(barObject);
		var doughnutObject = getdoughnutObject(labelAndData);
		generateDoughnutGraph(doughnutObject);
		showCount(labelAndData);
		document.getElementById('piecanvas').style.display = 'none';
		document.getElementById('barcanvas').style.display = 'none';
		document.getElementById('pielegend').style.display = 'none';
		document.getElementById('perlegend').style.display = 'none';
		if (type_of_graph == 'all')
		{  
			document.getElementById('pielegend').style.display = 'block';
			document.getElementById('barcanvas').style.display = 'block';
		    document.getElementById('piecanvas').style.display = 'block';
		    document.getElementById('perlegend').style.display = 'block';
			//var pieObject = getpieObject(labelAndData);
			//generatePieGraph(pieObject);	
		}else if (type_of_graph == 'Bar Graph')
	    {
			document.getElementById('barcanvas').style.display = 'block';
		} else if (type_of_graph == 'Doughnut Graph') 
		{   
			document.getElementById('piecanvas').style.display = 'block';
		    document.getElementById('perlegend').style.display = 'block';
		} else if (type_of_graph == 'Show Count') 
		{
			document.getElementById('pielegend').style.display = 'block';
		}
	}
}
function sendAjax(reqType, urlLink, formData)
{
	var result = null;
    $.ajax({    	    			        
        async: false,
        type: reqType,
        url: urlLink,
        data: formData,
        success: function(res) 
        {
        	result = { status:"success", response: res};
        },
        error: function(res) 
        {
        	result =  { status:"error", response: res};
        }
    });
    return result;
}

function getLabelandData( response)
{
    var obj = $.parseJSON(response);
    var labelset = Object.keys(obj);
    var dataset = [];
    
    for ( var key  in obj)
    {
       dataset.push(obj[key]);
    }	
    
    return { label : labelset, data : dataset};
}

function getBarObject(labelAndData)
{
	var barChartData = {		
    labels : labelAndData.label,
	datasets : [{
                    strokeColor : vStrokeColor,
			        highlightFill: vHighlightFill,
			        highlightStroke: vHighlightStroke,
			        data : labelAndData.data,
			        fillColor: "#FFFFFF"
		       }]

	};
    return barChartData;
}

function generateBarGraph(barChartData)
{
    var ctx = document.getElementById("barcanvas").getContext("2d");
    var myBar = new Chart(ctx).Bar(barChartData, {responsive : true });
    for(var i = 0; i < barChartData.labels.length; i++)
    {
	   myBar.datasets[0].bars[i].fillColor = colorpalette[i]; //bar i
	   myBar.update();
    }
}

function generateDoughnutGraph(doughnutData)
{
	$("#pielegend").html("");	
    var ctx = document.getElementById("piecanvas").getContext("2d");
    new Chart(ctx).Doughnut(doughnutData, {responsive : true});
}

function getdoughnutObject(labelAndData)
{
	var doughnutData = [];
	var percentage ;
	var total = 0 ;
	for (var i = 0; i < labelAndData.data.length; i++) 
	{  
		 total = total + labelAndData.data[i];  
	}
    for (var i = 0; i < labelAndData.data.length; i++) 
    { 
    	percentage = Math.round((labelAndData.data[i]/total)*100);
       
       doughnutData.push({
            value: percentage,
            label: labelAndData.label[i],
            color: colorpalette[i]

          });
    }
	return doughnutData;
}



function showCount(labelAndData)
{
	var totalCount = 0;
	var array=[];

	for (var i = 0; i < labelAndData.data.length; i++) 
    {
	   array.push([labelAndData.label[i],labelAndData.data[i]]);
    }

	//array.sort(function(a,b){return a[1] - b[1];});
	
	//array.reverse();
	    
    for (var i = 0; i < labelAndData.data.length; i++) 
    {
    	totalCount += parseInt(labelAndData.data[i]);
    	$("#pielegend").append('<li style="list-style-type: square; font-size:15px;color:'+colorpalette[i]+'" ><span style="color:'+ colorpalette[i]+'">'+ array[i][0] +' <==> '+ array[i][1] +'</span></li>');
    }
        
	if(totalCount != 0)
	{
	  $("#pielegend").append('<li style="list-style-type: square; font-size:15px;color:green" ><span style="color:green">Total Count<==> '+totalCount+'</span></li>');
	}
}
  function showgraph(report)
  {
     $('#barcanvas').remove(); // this is bargraph <canvas> element
     $('#barcanvascontainer').append('<canvas id="barcanvas" height="300" width="500"></canvas>');
     $('#piecanvas').remove(); // this is piechart<canvas> element
     $('#piecanvascontainer').append('<canvas id="piecanvas" height="300" width="500"></canvas>');
     document.getElementById('contentpanel').style.display = 'none';
	 document.getElementById('graphcontentpanel').style.display = 'block';
     var result;
     if(report=="LeadReport")
     {
    	 
    	 result=sendAjax("GET", "/LMS/masters/getsrcgraphdata", $("#validateform").serialize());
    	 displaybargraph(result);
     }
     else if(report=="TransactionReport")
     { 
    	 
    	
    	 result= sendAjax("GET", "/LMS/masters/getTrgraphdata", $("#validateform").serialize());  	
    	 displaybargraph(result);
     }
     else if(report=="HimsDashboard")
     { 
    	 result= sendAjax("GET", "getHimsDashboard.htm", $("#himsDashbordform").serialize());
    	 var type_of_graph=$( "#graph_type" ).val();
    	 displaydashboardbargraph(result,type_of_graph);
     }
     else
     {
    	 
     }
  }
  function showDataOrGraph(reportname) 
{  
	if(reportname=='LeadReport')
	{	
       if(document.getElementById('graph').checked)
       {
           showgraph('LeadReport');
       }
       else
       {          
            makeDataDivActive('getQuickLeads.htm');
       }    
	}	
	else if(reportname=='TransactionReport')
	{
		
	   if(document.getElementById('graph').checked == true)
	   {
	       showgraph('TransactionReport');
	   }
	   else if( document.getElementById('normalTr').checked == true){
		   makeDataDivActive('getTransaction.htm');
	   } else if( document.getElementById('corpoTr').checked == true){
		   makeDataDivActive('getCorpoTransaction.htm');
	   } else if( document.getElementById('uaeTr').checked == true){
		   makeDataDivActive('getUAETransactionReport.htm');
	   }		
	 }
	else if(reportname=='HimsDashboard')
	{
	   if(document.getElementById('graph').checked)
	   {
	       showgraph('HimsDashboard');
	   }
	   else
	   {      
	       makeDataDivActive('getHimsDashboard.htm');
	   }  	
	     			
	 }
	else
	 {
		
	 }	
}
  function showTransactionDetails(reportname) {
		loadReportDataa(reportname);
	}
  
  function showHideReportFor(clickedradio,reportname)
  {  
	   if(clickedradio.value=="graph")
	   {
		   if(reportname=='LeadReport')
		   {
			     document.getElementById('graphFor').style.display = 'block';
			     document.getElementById('citydiv').style.display = 'block';
			     document.getElementById('query').style.display = 'none';	
		   }   
		   else if (reportname=='TransactionReport')
		   {
		          document.getElementById('sendmail').style.display = 'none';
		          document.getElementById('capsendmail').style.display = 'none';	
		          document.getElementById('paysendmail').style.display = 'none';	
		          
		   } else if (reportname=='HimsDashboard')
		   {
		    	 document.getElementById('graphtype').style.display = 'block'; 
		    	 return;
		   }
			   document.getElementById('exportdata').style.display = 'none';		  	          
	   }
	   else  
	   {
           if(reportname=='LeadReport')
		    {
		           document.getElementById('query').style.display = 'block';		
		           document.getElementById('graphFor').style.display = 'none';
		           document.getElementById('citydiv').style.display = 'none';
			}
		    else if (reportname=='TransactionReport')
		    {			      
			      document.getElementById('sendmail').style.display = 'block'; 
			      document.getElementById('capsendmail').style.display = 'block'; 	
			      document.getElementById('paysendmail').style.display = 'block'; 	
			}
		    else if (reportname=='HimsDashboard')
		    {
		    	 document.getElementById('graphtype').style.display = 'none'; 	
		    	 return;
		    }
	        	 document.getElementById('exportdata').style.display = 'block';	      	  
		}
  }
   function makeDataDivActive(link)
 {
	 $('#barcanvas').remove(); // this is bargraph <canvas> element
     $('#piecanvas').remove(); // this is piechart<canvas> element 
     //$('#newcanvas').remove(); 
	 document.getElementById('graphcontentpanel').style.display = 'none';
	 document.getElementById('contentpanel').style.display = 'block';
	 if(link=='getHimsDashboard.htm')
		 { 
		 loadAgencyData(link);
		 return;
		 }
	 loadDataIntoTable(link);
 }
   function showNormalData(normalData) 
   {  	$("#exportdata").show();
   $("#sendMailButtonAppt").show();
   	 if(normalData=='NormalTransactionReport')
   	{
   	   makeDataDivActive('getTransaction.htm');
   	     	
   	 }
   }
   function showCorporateData(corpoData) 
   {  	$("#exportdata").hide();
   		$("#sendMailButtonAppt").hide();
   
   	 if(corpoData=='CorpoTransactionReport')
   	{     
   	   makeDataDivActive('getCorpoTransaction.htm');
   	     	
   	 }
   }
   function showUAEData(uaeData) 
   {  	$("#exportdata").show();
   		$("#sendMailButtonAppt").hide();
   
   	 if(uaeData=='UAETransactionReport')
   	{     
   	   makeDataDivActive('getUAETransactionReport.htm');
   	     	
   	 }
   }