function loadDataIntoTableB2B(link) 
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
						$("#AddNewLeadForm").css('display','none');
						datatableColumns
					    .push({
						"title" : "Update",
						"data" : null,
						"defaultContent" : '<input id=button_Update type=radio name=checkbutton />'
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
				"targets" : 12,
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
	$('#newform_b2b')
	.trigger(
			"reset");
$("#AddNewLeadForm")
	.hide();
	function closeb2bupdate() 
	{
		
	    document.getElementById('AddNewLeadForm').style.display = "none";
	    $('#tableContainer').css('display','block');
		$(".pageheader").css('display','block');
		$(".leftpanel").css("display","block");
		$(".mainwrapper").css('background-color','white');
		var styleElem = document.head.appendChild(document.createElement("style"));

		styleElem.innerHTML = ".mainwrapper:before {border-right: 1px solid #e7e7e7 !important;}";
	}
	function div_hide() {
		document.getElementById('AddNewLeadForm').style.display = "none";
	}

	$(document)
			.on(
					'click',
					'#button_Update',
					function(event) {
						event.stopImmediatePropagation();
						$("[name=" + $(this).prop('name') + "]").prop(
								"checked", false);
						$(this).prop("checked", true);

						var ID = '';
						//alert(ID)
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
						if (sPageURL != null && (sPageURL.indexOf('B2BQuickLeads') > -1)) 
						{
							 $this = $(this);
								var first = $this.parent().siblings('td').eq(1)
										.text();
//							
								 const validator = $("#updateForm");
								  div_show();
								
								   
								  const mob = $this.parent().siblings('td').eq(7).text();
								  var email = $this.parent().siblings('td').eq(8).text();
								  var client_b2b = $this.parent().siblings('td').eq(6).text();
								  var company_name =  $this.parent().siblings('td').eq(14).text();
								
								  var no_emp =  $this.parent().siblings('td').eq(21).text();
								  var designation=$this.parent().siblings('td').eq(22).text();
								 // var city=$this.parent().siblings('td').eq(4).text();
								  var source = $this.parent().siblings('td').eq(2).text();
								  var sourth = $this.parent().siblings('td').eq(3).text();
								  var city=$this.parent().siblings('td').eq(4).text();
								  var Record_id=$this.parent().siblings('td').eq(0).text();
								  var SOURCE_LANDINGPAGE = $this.parent().siblings('td').eq(12).text();
								  
								  var healthcaretype = $this.parent().siblings('td').eq(15).text();
								  var howhelp=$this.parent().siblings('td').eq(9).text();
			
								
								  
					              
								  $("#contact_b2b").val(mob);
                                  if (email != 'N/A') 
                                  {
								    		$("#email_b2b").val(email);
								  }
                                  var options = $('#callerlist option');
                                  var searchText = $this.parent().siblings('td').eq(14).text().toLowerCase();

                                  options.each(function(key, value) {
                                      var optionText = $(value).text().toLowerCase();

                                      if (optionText === searchText) {
                                          $('#callerlist').val($(value).val());
                                          return false; // Exit the loop once a matching option is found
                                      }
                                  });

								  $("#clname_b2b").val(client_b2b);
								  $("#companyname_corpupdate").val(company_name);
								  $("#empno_corpupdate").val(no_emp);
								  $("#designation_corpupdate").val(designation);
								  $("#id").val(Record_id);
								  $("#sourcelandingpage_update").val(SOURCE_LANDINGPAGE);
								  $("#HEALTH_CARE_TYPE").val(healthcaretype);
								  $("#How_Can_We_Help").val(howhelp);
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
//											  $('#City').empty();
											 $('#source_b2b').append($('<option>', {
												value:"",
											 	text: "----Select------"
											 	
											 }));
//											 
										     for (var i = 0; i < array_c.length; i++) {
										    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
													{	
										    		
										    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == source)
										    			 {
										    			 $('#source_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																selected: 'selected'
															}));
										    			 }
										    		 else{
										    			 $('#source_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
															}));
										    		 }
										    	
													
													}
											}   
//													 
//										     $('#City').append($('<option>', {
//										         value: "Other",
//										         text: "Other"
//										     }));
										},
										error: function (error) {
											alert(error);
										}
									});
								  
								  
								  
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
									     
//											  $('#City').empty();
											 $('#sourth_b2b').append($('<option>', {
												value:"",
											 	text: "----Select------"
											 	
											 }));
//											
										     for (var i = 0; i < array_c.length; i++) {
										    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
													{	
										    		
										    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == sourth)
										    			 {
										    			 $('#sourth_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																selected: 'selected'
															}));
										    			 }
										    		 else{
										    			 $('#sourth_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
															}));
										    		 }
										    	
													   
													}
											}   
//													 
//										     $('#City').append($('<option>', {
//										         value: "Other",
//										         text: "Other"
//										     }));
										},
										error: function (error) {
											alert(error);
										}
									});
								  $.ajax({
										type: 'get',
										url: '/LMS/getAllCountry',
										datatype: 'json',
										success: function (data) {
											 var arr = [];
											 const set = new Set([data]);
									         var data1 = Array.from(set);
									         var array_c = data1[0].split(",");
									         console.log(array_c);
//											  $('#City').empty();
											 $('#Country').append($('<option>', {
												value:"",
											 	text: "----Select------"
											 	
											 }));
//											 
										     for (var i = 0; i < array_c.length; i++) {
										    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
													{	
										    		
										    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == city)
										    			 {
										    			 $('#Country').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																selected: 'selected'
															}));
										    			 }
										    		 else{
										    			 $('#Country').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
															}));
										    		 }
										    	
													
													}
											}   
 													 
										   /*  $('#Country').append($('<option>', {
									         value: "Other",
									         text: "Other"
									     }));*/
										},
										error: function (error) {
											alert(error);
										}
									});
								  
								  
								/*  //ending of sourth ajax
								  $.ajax({
										type: 'get',
										url: '/LMS/getSubStatus',
										datatype: 'json',
										success: function (data) {
											 var arr = [];
											 const set = new Set([data]);
									         var data1 = Array.from(set);
									         var array_c = data1[0].split(",");
									         console.log(array_c);
//											  $('#City').empty();
											 $('#substatus_b2b').append($('<option>', {
												value:"",
											 	text: "----Select------"
											 	
											 }));
//											 
										     for (var i = 0; i < array_c.length; i++) {
										    	 if(array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") != "")
													{	
										    		
										    		 if( array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "") == city)
										    			 {
										    			 $('#substatus_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																selected: 'selected'
															}));
										    			 }
										    		 else{
										    			 $('#substatus_b2b').append($('<option>', {
																value: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, ""),
																text: array_c[i].replace(/[\[\]']+/g,"").replace(/\"/g, "")
															}));
										    		 }
										    	
													
													}
											}   
//													 
//										     $('#City').append($('<option>', {
//										         value: "Other",
//										         text: "Other"
//										     }));
										},
										error: function (error) {
											alert(error);
										}
									});*/
								
								  
						}
				
						 
					});
}

var options = $('#callerlist option');

$
		.each(
				options,
				function(key, value) {
					value = $(value);

					if (value.html().toLowerCase() == $this
							.parent()
							.siblings('td').eq(14)
							.text().toLowerCase()) {

						document
								.getElementById("callerlist").value = value
								.html();

					}
				});

document.getElementById("dislistemp").value = $this
		.parent().siblings('td').eq(19).text();
function appendData() {
	var theString = $('#contact_no').val() + ", " + $('#email').val() + ", "
			+ $('#callerlist').val() + ", " + $('#client_name').val() + ", "
			+ $('#query').val() + ", " + $('#datepickerLeadDate').val() + ", "
			+ $('#city').val() + ", " + $('#source').val() + ", "
			+ $('#disableid').val() + ", " + $('#age').val() + ", "
			+ $('#alternateno').val() + ", " + $('#gender').val();
	return theString;
}
function loadB2BData(link) {
    var datatableColumns = [];
    var str = $("#validateform").serialize();
    $('#loadingImage').show();
    $.ajax({
        type: "GET",
        dataType: 'json',
        url: link,
        data: str,
        success: function(response) {
            var flag = 1;
            for (i in response) {
                flag = i;
                datatableColumns.push({
                    "title": "Status",
                    "data": null,
                    "defaultContent": 'Pending'
                });

                for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
                    datatableColumns.push({
                        "title": headers[headerIndex],
                        "data": data[headerIndex]
                    });
                }

                getDatatable(datatableColumns, response);
                break;
            }

            if (flag === 1)
                $('#tableContainer').empty().append('<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
            $('#loadingImage').hide();
        },
        error: function(response) {
            reloadIfSessionTimeout(response);
            $('#loadingImage').hide();
            showErrorText();
        }
    });
}
/**************************/
