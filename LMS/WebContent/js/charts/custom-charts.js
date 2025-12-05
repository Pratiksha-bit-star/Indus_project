var colorpalette = [ "#D9534F", "#1CAF9A", "#F0AD4E", "#428BCA", "#5BC0DE", "#332288", "#88CCEE", "#44AA99", "#117733", "#999933", "#DDCC77", "#CC6677", "#882255", "#AA4499", "#D9534F", "#1CAF9A", "#F0AD4E", "#428BCA", "#5BC0DE", "#332288", "#88CCEE", "#44AA99", "#117733", "#999933", "#DDCC77", "#CC6677", "#882255", "#AA4499" ];

function showHideButtons(clickedradio, reportname) {
	console.log(clickedradio.value);
	if (reportname == "getLMSReport") {
		if (clickedradio.value == "graph") {
			document.getElementById('exportdata').style.display = 'none';
			document.getElementById('barValue').style.display = 'block';
		} else {
			document.getElementById('exportdata').style.display = 'block';
			document.getElementById('barValue').style.display = 'none';
		}
	}
}

function showDataOrGraph(reportname) {
	if (reportname == "getLMSReport") {
		if (document.getElementById('graph').checked) {
			showGraphDiv('getLMSGraph');
		} else {
			$("#validity").show();
			$("#reasons").show();
			document.getElementById("validInvalid").value = "";
			document.getElementById("reasons").value = "";
			showDataDiv('getLMSReport.htm');
			 
		}
	} else if (reportname == 'getDashboardReport') {
		/*showBothDiv('getDashboardReport');*/
		if (document.getElementById('graph').checked) {
			showGraphDiv('getDashboardReport');
		} else {
			showDataDiv('getDashboardReport.htm');
		}
	} else {}
}

function showDataDiv(link) {	
	document.getElementById('panel').style.visibility = 'hidden';
	document.getElementById('contentpanel').style.display = 'block';
	loadDataIntoTableLmsReport(link);
}

function showGraphDiv(report) {
	document.getElementById('contentpanel').style.display = 'none';
	document.getElementById('panel').style.visibility = 'visible';
	var barresult;
	var pieresult;
	if (report == "getLMSGraph") {
		barresult = sendAjax("GET", "/LMS/masters/getLMSBarGraphData", $("#validateform").serialize());
		pieresult = sendAjax("GET", "/LMS/masters/getLMSPieGraphData", $("#validateform").serialize());
		console.log(pieresult);
		displaybargraph(barresult, pieresult);
	} else if (report == "getDashboardReport") {
		$('#bar-chart').empty();
		var chartResult;
		chartResult = sendAjax("GET", "getDashboardReport", $("#validateform").serialize());
		displayChart(chartResult);
	} else {}
}

function showBothDiv(link) {
	console.log("Both");
	loadDataIntoTableLmsReport(link);
	$('#bar-chart').empty();
	console.log(document.getElementById('panel').style.visibility);
	if((document.getElementById('panel').style.visibility) == 'hidden') {
		document.getElementById('panel').style.visibility = 'visible';
	}
	var chartResult;
	chartResult = sendAjax("GET", "getDashboardReport", $("#validateform").serialize());
	console.log(chartResult);
	displayChart(chartResult);
}

function sendAjax(reqType, urlLink, formData) {
	var result = null;
	$.ajax({
		async   : false,
		type    : reqType,
		url     : urlLink,
		data    : formData,
		success : function(res) {
			result = {
				status   : "success",
				response : res
			};
		},
		error   : function(res) {
			result = {
				status   : "error",
				response : res
			};
		}
	});
	return result;
}

function displayChart(chartResult) {
	console.log(chartResult.status);
	if (chartResult.status == 'success') {
		var labelAndData = getLabelAndData(chartResult.response);
		console.log(labelAndData);
		var chartObject = getMultipleBarChartObject(labelAndData);
		drawMultipleBarChart(chartObject);
	}
}

function getLabelAndData(response) {
	var obj = $.parseJSON(response);
	/*var labelset = Object.keys(obj);*/
//	console.log(labelset);
	var dataset = [];
	for ( var key in obj) {
		dataset.push(obj[key]);
	}
	console.log(dataset);
	return {		
		data  : dataset
	};
}

function getMultipleBarChartObject(labelAndData) {
	
	var arrayLength = labelAndData.data.length;
	console.log(arrayLength);
	var multipleBarData = [];
	for (var i = 0; i < arrayLength; i++) {
		multipleBarData.push({
			y : labelAndData.data[i].sourth + ( labelAndData.data[i].groupBy ? " + " + labelAndData.data[i].groupBy : "" ),
			a : labelAndData.data[i].total,
			b : labelAndData.data[i].blank,
			c : labelAndData.data[i].invalid,
			d : labelAndData.data[i].valid,
			e : labelAndData.data[i].conversion
		});			
	}
	return multipleBarData;
}

function drawMultipleBarChart(chartObject) {
	 var m3 = new Morris.Bar({
        element    : 'bar-chart',
        data       : chartObject,
        xkey       : 'y',
        ykeys      : ['a', 'b', 'c', 'd', 'e'],
        labels     : ['Total', 'Blank', 'Invalid', 'Valid', 'Conversion'],
        lineWidth  : '1px',
        fillOpacity: 0.8,
        smooth     : false,
        hideHover  : true
    });
	 
}

function displaybargraph(barresult, pieresult) {
	console.log(barresult.status);
	if (pieresult.status == 'success') {
		var labelAndData = getLabelandData(pieresult.response);
		console.log(labelAndData);
		var donutObject = getdonutObject(labelAndData);
		var donutColorPalette = getdonutColorPalette(labelAndData);
		generateDonutGraph(donutObject, donutColorPalette);
		/*showCount(labelAndData);*/
	}
	if (barresult.status == 'success') {
		var labelAndData = getLabelandData(barresult.response);
		console.log(labelAndData);
		var barObject = getBarObject(labelAndData);
		generateBarGraph(barObject);
		/*showCount(labelAndData);*/
	}
}

function getLabelandData(response) {
	var obj = $.parseJSON(response);
	var labelset = Object.keys(obj);
	var dataset = [];
	for ( var key in obj) {
		dataset.push(obj[key]);
	}
	console.log(labelset+dataset);
	return {
		label : labelset,
		data  : dataset
	};
}

function getdonutObject(labelAndData) {
	var arrayLength = labelAndData.data.length;
	var donutData = [];
	for (var i = 0; i < arrayLength; i++) {
		donutData.push({
			label  : labelAndData.label[i],
			value : labelAndData.data[i]
		});
	}
	return donutData;
}

function getdonutColorPalette(labelAndData) {
	var arrayLength = labelAndData.data.length;
	var donutColors = [];
	for (var i = 0; i < arrayLength; i++) {
		donutColors.push(
			colorpalette[i]
		);
	}
	return donutColors;
}

function generateDonutGraph(donutObject, donutColorPalette) {
	var m6 = new Morris.Donut({
        element: 'donut-chart2',
        data: donutObject,
        colors: donutColorPalette
    });
}

function getBarObject(labelAndData) {
	
	var arrayLength = labelAndData.data.length;
	var bardata = [];
	for (var i = 0; i < arrayLength; i++) {
		bardata.push([labelAndData.label[i], labelAndData.data[i]]);
	}
	return bardata;
}

function generateBarGraph(bardata) {
	jQuery.plot("#barchart", [ bardata ], {
		  series: {
          lines: {
            lineWidth: 1  
          },
				bars: {
					show: true,
					barWidth: 0.5,
					align: "center",
             lineWidth: 0,
             fillColor: "#428BCA"
				}
		  },
      grid: {
          borderColor: '#ddd',
          borderWidth: 1,
          labelMargin: 10
		  },
		  xaxis: {
				mode: "categories",
				tickLength: 0
		  }
	 });
}