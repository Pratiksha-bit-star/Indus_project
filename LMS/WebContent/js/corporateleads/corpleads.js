
function closecorpupdate() 
{
	
    document.getElementById('updateformdiv').style.display = "none";
    $('#tableContainer').css('display','block');
	$(".pageheader").css('display','block');
	$(".leftpanel").css("display","block");
	$(".mainwrapper").css('background-color','white');
	var styleElem = document.head.appendChild(document.createElement("style"));

	styleElem.innerHTML = ".mainwrapper:before {border-right: 1px solid #e7e7e7 !important;}";
}
function loadDataIntoTableCorporate(link) 
{
	var datatableColumns = [];
	var str = $("#validateform").serialize();
	$.ajax({
	  type : "GET",
	  dataType : 'json',
	  url : link,
	  data : str,
	  success : function(response) 
	  {
			var flag = 1;
			var sPageURL = window.location.pathname.substring(context.length + 1);
		
			for (i in response)
			{
					//If the response contains any data the flag will be set to 0, which means get will handle it.
					flag = i;
					if ((getUrlParameter("status") == 'status=pending')) 
					{
						
						$("#updateformdiv").css('display','none');
						datatableColumns
					    .push({
						"title" : "Update",
						"data" : null,
						"defaultContent" : '<input id=corpbuttonUpdate type=radio name=checkbutton />'
					});
								
								
			 } 
			//Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.
			for (var headerIndex = 0; headerIndex < headers.length; headerIndex++)
			{
				 datatableColumns.push({
				 "title" : headers[headerIndex],
				 "data" : data[headerIndex]
			});
	   }
	   getData(datatableColumns, response);
	   break;
   }
   if (flag === 1)
  {
	   document.getElementById('updateformdiv').style.display = "none";
	   $('#tableContainer')
	   .empty()
	   .append(
	   '<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');  
  }
  
   },
   error : function(response)
   {
						reloadIfSessionTimeout(response);
						$('#loadingImage').hide();
						showErrorText();
	}
 });
}
//END OF FUNCTION
 //START OF FUNCTION
	function getData(datatableColumns, response)
	{
		console.log(datatableColumns);
		var sPageURL = window.location.pathname.substring(context.length + 1);
	
		$('#tableContainer')
				.empty()
				.append(
						'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');
		if (getUrlParameter("status") == 'status=pending') {
			var table = jQuery('#exRowTable').DataTable({
				"columnDefs" : [ {
					"data" : null,
					"defaultContent" : "N/A",
					"targets" : "_all"
				}, {
					"data" : "Source Site",
					"targets" : 13,
					"render" : function(data, type, full, meta) {
						if (data === null) {
							return 'N/A';
						} else if (data == 'NA') {
							return 'NA';
						} else if (typeof data === 'undefined') {
							return 'N/A';
						} else {
							return '<a href="' + data + '">' + data + '</a>';
						}
					}
				}, {
					"data" : "Lead From",
					"targets" : 14,
					"render" : function(data, type, full, meta) {
						if (data === null) {
							return 'N/A';
						} else if (data == 'NA') {
							return 'NA';
						} else if (typeof data === 'undefined') {
							return 'N/A';
						} else {
							return '<a href="' + data + '">' + data + '</a>';
						}
					}
				}

				],
				paging : true,
				responsive : false,
				"autoWidth" : false,
				"scrollY" : 500,
				"scrollX" : true,
				"data" : response,
				"columns" : datatableColumns,
				"bSort" : true,
				//order: [[1, 'desc']],
				stateSave : false,
				//"aDataSort":null,
				"bDestroy" : true,
				"pageLength" : 200,
				"bProcessing" : true,
				"deferRender" : true
			});
			$('a').click(function() {
				$(this).attr('target', '_blank');
			});

		}
		else {
			var table = jQuery('#exRowTable').DataTable({
				"columnDefs" : [ {
					"data" : null,
					"defaultContent" : "N/A",
					"targets" : "_all"
				}

				],
				paging : true,
				responsive : false,
				"autoWidth" : false,
				"scrollY" : 500,
				"scrollX" : true,
				"data" : response,
				"columns" : datatableColumns,
				"bSort" : true,
				//order: [[1, 'desc']],
				stateSave : false,
				//"aDataSort":null,
				"bDestroy" : true,
				"pageLength" : 100,
				"bProcessing" : true,
				"deferRender" : true
			});
		}

		$(document).on('click','#corpbuttonUpdate',function(event) {
							
							event.stopImmediatePropagation();
							$("[name=" + $(this).prop('name') + "]").prop(
									"checked", false);
							$(this).prop("checked", true);

							var ID = '';
							
							$('#exRowTable tbody tr input:checked')
									.each(
											function(i, element) 
											{

												var el = $(element);
												var sPageURL = window.location.pathname
														.substring(context.length + 1);
												var table = $('#exRowTable')
														.DataTable();
												ID = el.parent().siblings(
														':eq(0)').html();
											

											});
							if (sPageURL != null && (sPageURL.indexOf('CorporateQuickLeads') > -1)) 
							{
								 $this = $(this);
									var first = $this.parent().siblings('td').eq(1)
											.text();
									 const validator = $("#updateForm");
									  div_show();
									
									   
									  const mob = $this.parent().siblings('td').eq(7).text();
									  var email_corp = $this.parent().siblings('td').eq(8).text();
									  var client_corp = $this.parent().siblings('td').eq(6).text();
									  var company_name =  $this.parent().siblings('td').eq(20).text();
									  var no_emp =  $this.parent().siblings('td').eq(21).text();
									  var designation=$this.parent().siblings('td').eq(22).text();
									 // var city=$this.parent().siblings('td').eq(4).text();
									  var source = $this.parent().siblings('td').eq(2).text();
									  var sourth = $this.parent().siblings('td').eq(3).text();
									  var city=$this.parent().siblings('td').eq(4).text();
									  var Record_id=$this.parent().siblings('td').eq(0).text();
									  var SOURCE_LANDINGPAGE = $this.parent().siblings('td').eq(12).text();
									
									  $("#contact_corpupdate").val(mob);
                                      if (email_corp != 'N/A') 
                                      {
									    		$("#email_corpupdate").val(email_corp);
									  }
									  $("#clname_corpupdate").val(client_corp);
									  $("#companyname_corpupdate").val(company_name);
									  $("#empno_corpupdate").val(no_emp);
									  $("#designation_corpupdate").val(designation);
									  $("#id").val(Record_id);
									  $("#sourcelandingpage_update").val(SOURCE_LANDINGPAGE);
									  //starting of source ajax
									  $.ajax({
											type: 'get',
											url: '/LMS/getAllSource',
											datatype: 'json',
											success: function (data) {
												 var arr = [];
												 const set = new Set([data]);
										         var data1 = Array.from(set);
										         var array_c = data1[0].split(",");
										         console.log(array_c);
//												  $('#City').empty();
												 $('#source_corpupdate').append($('<option>', {
													value:"",
												 	text: "----Select------"
												 	
												 }));
//												 
											     for (var i = 0; i < array_c.length; i++) {
											    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
														{	
											    		
											    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == source)
											    			 {
											    			 $('#source_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	selected: 'selected'
																}));
											    			 }
											    		 else{
											    			 $('#source_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
																}));
											    		 }
											    	
														
														}
												}   
//														 
//											     $('#City').append($('<option>', {
//											         value: "Other",
//											         text: "Other"
//											     }));
											},
											error: function (error) {
												alert(error);
											}
										});
									  
									  //ending of source ajax
									  //starting of city ajax
									  $.ajax({
											type: 'get',
											url: '/LMS/getAllCity',
											datatype: 'json',
											success: function (data) {
												 var arr = [];
												 const set = new Set([data]);
										         var data1 = Array.from(set);
										         var array_c = data1[0].split(",");
										         console.log(array_c);
//												  $('#City').empty();
												 $('#city_corpupdate').append($('<option>', {
													value:"",
												 	text: "----Select------"
												 	
												 }));
//												 
											     for (var i = 0; i < array_c.length; i++) {
											    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
														{	
											    		
											    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == city)
											    			 {
											    			 $('#city_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	selected: 'selected'
																}));
											    			 }
											    		 else{
											    			 $('#city_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
																}));
											    		 }
											    	
														
														}
												}   
//														 
//											     $('#City').append($('<option>', {
//											         value: "Other",
//											         text: "Other"
//											     }));
											},
											error: function (error) {
												alert(error);
											}
										});
									  
									  //ending of city ajax
									  //starting of sourth ajax
									  $.ajax({
											type: 'get',
											url: '/LMS/getAllSourth',
											datatype: 'json',
											success: function (data) {
												 var arr = [];
												 const set = new Set([data]);
										         var data1 = Array.from(set);
										         var array_c = data1[0].split(",");
										         console.log(array_c);
										     
//												  $('#City').empty();
												 $('#sourth_corpupdate').append($('<option>', {
													value:"",
												 	text: "----Select------"
												 	
												 }));
//												
											     for (var i = 0; i < array_c.length; i++) {
											    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
														{	
											    		
											    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == sourth)
											    			 {
											    			 $('#sourth_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	selected: 'selected'
																}));
											    			 }
											    		 else{
											    			 $('#sourth_corpupdate').append($('<option>', {
																	value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																	text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
																}));
											    		 }
											    	
														   
														}
												}   
//														 
//											     $('#City').append($('<option>', {
//											         value: "Other",
//											         text: "Other"
//											     }));
											},
											error: function (error) {
												alert(error);
											}
										});
									  
									  //ending of sourth ajax
									
									  
							}
					
							 
						});
	}
//end of function
//start of function
function showErrorText()
{
$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive">')
			.append('<tr><td>')
			.append(
					'Error occured while retreiving data, please reload the page. If issue persists, please contact your system administrator.')
			.append('</td></tr></table>');
}
//end of function
//start of function
function getUrlParameter(sParam) 
{
		var sPageURL = window.location.search.substring(1);
		var sURLVariables = sPageURL.split('&');
		for (i in sURLVariables) 
		{
			if (sURLVariables[i].indexOf(sParam) > -1) 
			{
				return sURLVariables[i];
			}
		}
		return "";
}
//end of function
	
	function div_show() 
	{
		$('#followupDate1').datepicker({ dateFormat: 'dd-mm-yy' }).val();
//		$("#followupDate1").datepicker();
		document.getElementById('updateformdiv').style.display = "block";
		$('#tableContainer').css('display','none');
		$(".pageheader").css('display','none');
		$(".leftpanel").css("display","none");
		$('#followupDate1').val(getCurrentDateAsString());
		
		var styleElem = document.head.appendChild(document.createElement("style"));

		styleElem.innerHTML = ".mainwrapper:before {border-right: 0px solid #e7e7e7 !important;}";
//		$(".mainwrapper").css(':before','border-right','0px solid #e7e7e7');
		$(".mainwrapper").css('background-color','black');
		
		var todayDate = new Date();
		var month = todayDate.getMonth() + 1;
		var hours = todayDate.getHours();
		var minutes = todayDate.getMinutes();
		var currentTime = hours + ':' + minutes;
		$('#followupTime_corp').datetimepicker({
			datepicker : false,
			format : 'H:i',
			step : 5,
			minTime : 0,
			//maxTime : '20:35'
		});
		$('#followupTime_corp').val();
			
		
	}
	
	function getCurrentDateAsString() 
	{

		var d = new Date();
		var m = (d.getMonth() + 1);
		var month = m < 10 ? ("0" + m) : m;

		var day = d.getDate();
		day = day < 10 ? ("0" + day) : day;

		return d.getFullYear() + "-" + month + "-" + day;
	}
	
	