jQuery(document)
		.ready(
				function() {
					remind();
					$("#showHisId").hide();
					$("#empanelmentEmpList").hide();
					"use strict";

					jQuery('.tooltips').tooltip({
						container : 'body'
					});

					// Date Picker
					jQuery('#datepicker0').datepicker({
						dateFormat : 'dd-mm-yy',
						minDate : 0
					}).datepicker('setDate', new Date());
					jQuery('#datepicker7').datepicker({
						dateFormat : 'dd-mm-yy'
					}).datepicker('setDate', new Date());
					jQuery('#datepicker').datepicker(
							{
								dateFormat : 'dd-mm-yy',
								onClose : function(selectedDate) {
									$('#datepicker0').datepicker("option",
											"minDate", selectedDate);
								}
							}).datepicker('setDate', new Date());

					jQuery('#datepicker-inline,#datepicker0-inline')
							.datepicker();
					jQuery('#datepicker-multiple,#datepicker0-multiple')
							.datepicker({
								numberOfMonths : 3,
								showButtonPanel : true
							});

					// DataTables Length to Select2
					jQuery('div.dataTables_length select').removeClass(
							'form-control input-sm');
					jQuery('div.dataTables_length select').css({
						width : '60px'
					});
					jQuery('div.dataTables_length select').select2({
						minimumResultsForSearch : -1
					});

					// Show panel buttons when hovering panel heading
					jQuery('.panel-heading').hover(function() {
						jQuery(this).find('.panel-btns').fadeIn('fast');
					}, function() {
						jQuery(this).find('.panel-btns').fadeOut('fast');
					});

					// Close Panel
					jQuery('.panel .panel-close').click(function() {
						jQuery(this).closest('.panel').fadeOut(200);
						return false;
					});
					// Minimize Panel
					jQuery('.panel .panel-minimize').click(
							function() {
								var t = jQuery(this);
								var p = t.closest('.panel');
								if (!jQuery(this).hasClass('maximize')) {
									p.find('.panel-body, .panel-footer')
											.slideUp(200);
									t.addClass('maximize');
									t.find('i').removeClass('fa-minus')
											.addClass('fa-plus');
									jQuery(this).attr('data-original-title',
											'Maximize Panel').tooltip();
								} else {
									p.find('.panel-body, .panel-footer')
											.slideDown(200);
									t.removeClass('maximize');
									t.find('i').removeClass('fa-plus')
											.addClass('fa-minus');
									jQuery(this).attr('data-original-title',
											'Minimize Panel').tooltip();
								}
								return false;
							});

					jQuery('.leftpanel .nav .parent > a')
							.click(
									function() {
										$(".leftpanel .nav").children()
												.removeClass("active");
										jQuery(this).parent()
												.addClass('active');

										var coll = jQuery(this).parents(
												'.collapsed').length;
										if (!coll) {
											jQuery(
													'.leftpanel .nav .parent-focus')
													.each(
															function() {
																jQuery(this)
																		.find(
																				'.children')
																		.slideUp(
																				'slow');
																jQuery(this)
																		.removeClass(
																				'parent-focus');
															});

											var child = jQuery(this).parent()
													.find('.children');
											if (!child.is(':visible')) {
												child.slideDown('slow');
												if (!child.parent().hasClass(
														'active')) {
													child.parent().addClass(
															'parent-focus');
												} else {
													child.slideUp('slow');
													child.parent().removeClass(
															'parent-focus');
												}
											}
										}
										return false;
									});

					jQuery('.menu-collapse').click(
							function() {
								if (!$('body').hasClass('hidden-left')) {
									if ($('.headerwrapper').hasClass(
											'collapsed')) {
										$('.headerwrapper, .mainwrapper')
												.removeClass('collapsed');
									} else {
										$('.headerwrapper, .mainwrapper')
												.addClass('collapsed');
										//$('.children').hide(); // hide sub-menu if leave open
									}
								} else {
									if (!$('body').hasClass('show-left')) {
										$('body').addClass('show-left');
									} else {
										$('body').removeClass('show-left');
									}
								}
								return false;
							});

					// Add class nav-hover to mene. Useful for viewing sub-menu
					jQuery('.leftpanel .nav li').hover(function() {
						$(this).addClass('nav-hover');
					}, function() {
						$(this).removeClass('nav-hover');
					});

					// For Media Queries
					jQuery(window).resize(function() {
						hideMenu();
					});

					hideMenu(); // for loading/refreshing the page
					function hideMenu() {
						if ($('.header-right').css('position') == 'relative') {
							$('body').addClass('hidden-left');
							$('.headerwrapper, .mainwrapper').removeClass(
									'collapsed');
						} else {
							$('body').removeClass('hidden-left');
						}

						// Search form move to left
						if ($(window).width() <= 360) {
							if ($('.leftpanel .form-search').length == 0) {
								$('.form-search').insertAfter(
										$('.profile-left'));
							}
						} else {
							if ($('.header-right .form-search').length == 0) {
								$('.form-search').insertBefore(
										$('.btn-group-notification'));
							}
						}
					}

					collapsedMenu(); // for loading/refreshing the page
					function collapsedMenu() {
						if ($('.logo').css('position') == 'relative') {
							$('.headerwrapper, .mainwrapper').addClass(
									'collapsed');
						} else {
							$('.headerwrapper, .mainwrapper').removeClass(
									'collapsed');
						}
					}

					// Add event listener for opening and closing details
					jQuery('#exRowTable tbody').on('click',
							'td.details-control', function() {
								var tr = $(this).closest('tr');
								var row = exRowTable.row(tr);
								if (row.child.isShown()) {
									// This row is already open - close it
									row.child.hide();
									tr.removeClass('shown');
								} else {
									// Open this row
									row.child(format(row.data())).show();
									tr.addClass('shown');
								}
							});

					$("#validateform")
							.validate(
									{
										rules : {
											errorClass : "error",
											mobno : {
												required : function() {
													if ($('[name="mobno"]')
															.val() == '') {
														return isFieldEmpty($('[name="email"]'))
																&& isFieldEmpty($('[name="recordId"]'))
																&& isFieldEmpty($('[name="clientname"]'));
													} else {
														return true;
													}
												},
												digits : true,
												minlength : 6,
												maxlength : 15
											},
											email : {
												required : function() {

													if ($('[name="email"]')
															.val() == '') {
														return isFieldEmpty($('[name="mobno"]'))
																&& isFieldEmpty($('[name="recordId"]'))
																&& isFieldEmpty($('[name="clientname"]'));
													} else {
														return true;
													}
												},
												email : true
											},
											recordId : {
												required : function() {
													if ($('[name="recordId"]')
															.val() == '') {
														return isFieldEmpty($('[name="mobno"]'))
																&& isFieldEmpty($('[name="email"]'))
																&& isFieldEmpty($('[name="clientname"]'));
													} else {
														return true;
													}
												},
												digits : true,
												maxlength : 9
											},
											clientname : {
												required : function() {

													if ($('[name="clientname"]')
															.val() == '') {
														return isFieldEmpty($('[name="mobno"]'))
														        && isFieldEmpty($('[name="email"]'))
																&& isFieldEmpty($('[name="recordId"]'));
													} else {
														return true;
													}
												}
											}
										},
										messages : {
											recordId : {
												required : "Please Enter Record Id",
												maxlength : "Please enter 9 digits only"
											},
											mobno : {
												required : "Please Enter Mobile No",
											},
											email : {
												required : "Please Enter Email Id"
											},
											clientname : {
												required : "Please Enter Client Name"
											}
										}
									});

					function isFieldEmpty(field) {
						var check = field.val() == '' ? true : false;
						return check;
					}

					//----------------------------------------new form open ---------------------------------------------
					$('#new_form').click(function() {
						div_show();
					});

					$('#close').click(function() {

						var page = document.getElementById("pageName").value;

						if (page == "QuickLeads") {
							var id = document.getElementById("id").value;
							checkIfNotOpen(id, 'remove');
						}

						div_hide();
					});

					$('#getHistoryButton').click(function() {
						var form = $('#validateform');
						if (!form.valid()) {
							form.submit();
						} else {
							loadDataIntoTable('getHistory.htm');
						}
					});

					$('#getEditLeadButton').click(function() {

						var form = $('#validateform');
						if (!form.valid()) {
							form.submit();
						} else {
							loadDataIntoTable('getlistEditLead.htm');
						}
					});
					$("#newform")
							.validate(
									{

										rules : {
											ldate : "required",
											source : "required",
											contact : {
												required : true,
												number : true,
												maxlength : 15,
												minlength : 10
											},
											alternateno : {
												number : true,
												maxlength : 15,
												minlength : 10
											},
											query : "required",
											clname : {
												required : true,
												stringWithspace : true
											},
											areaname : "required",
											clrname : {
												required : true,
												maxlength : 4000,
											},
											dislistemp : "required",
											city : "required",
											fdatename : "required",
											fdatetime : "required",
											callerlist : "required",
											listsustatus : "required",
											listSourth : "required",
											remark : "required",
											custdis : "required",
											pkg_pitched : "required",
											openclose : "required",
											rateCust : "required",
										//	covid_19_result : "required",

											email : {
												email : true
											},
											age : {
												required : true,
												digits : true
											// range: [18, 100]
											},
											gender : {
												required : true,
											//stringWithspace:true,
											},
											validinreason : "required",
											companyname : {
												required : true,
												stringWithspace : true,
												maxlength : 100,
											},
											empno : {
												required : true,
												digits : true,
												maxlength : 10,
											},

											pkg_pitched_status : {
												required : true,
											},
											s_100_ML : {
												digits : true,
												maxlength : 10,
											},
											s_200_ML : {
												digits : true,
												maxlength : 10,
											},
											s_500_ML : {
												digits : true,
												maxlength : 10,
											},
											s_1_LTS : {
												digits : true,
												maxlength : 10,
											},
											s_5_LTS : {
												digits : true,
												maxlength : 10,
											},
											s_10_LTS : {
												digits : true,
												maxlength : 10,
											},
											total_box_qty : {
												digits : true,
											},
											pkg_pitched_count : {
												required : true,
												digits : true
											},
											designation : {
												required : true,
												stringWithspace : true,
												maxlength : 100,
											},
											sale_done_amount : {
												required : true,
												digits : true,
												maxlength : 10,
												minlength : 2,
											},
											rateCust : {
												required : true
											}
										},
										messages : {
											ldate : "Please Enter your Lead Date",
											source : "Please Select Source",
											contact : {
												required : 'Please Enter Mobile No.',
												number : 'Please Enter valid Cell No.',
												minlength : 'Please Enter valid Cell No.'
											},
											alternateno : {
												number : 'Please Enter valid Cell No.',
												minlength : 'Please Enter valid Cell No.'
											},
											query : "Please Enter Query",
											areaname : "Please Enter Area Name",
											clrname : "Please Enter Closure Remark",
											dislistemp : "Please Enter Distributed name",
											city : "Please Select City name",
											fdatename : "Please Enter Followup Date",
											fdatetime : "Please Enter Followup time",
											callerlist : "Please Enter Caller Name",
											listsustatus : "Please Select Sub Status ",
											listSourth : "Please Select Source Through",
											remark : "Please enter Remark",
											custdis : "Please enter Customer Disposition",
											openclose : "Please enter Close/Open",
											email : "Please enter a valid email address",
											pkg_pitched : "Please Select Package Pitched",
											rateCust : "Please select/give rating to customer",
										//	covid_19_result : "Please enter covid_19_result",
											age : {
												required : "Please Enter Age",
												digit : "Please enter valid Age",
												range : "Age must be between 18 years to 100 years"
											},
											validinreason : "Please Select a Reason",
											gender : "Please Select Gender",
											pkg_pitched_status : "Select Family Package Pitched",
											s_100_ML : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											s_200_ML : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											s_500_ML : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											s_1_LTS : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											s_5_LTS : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											s_10_LTS : {
												digit : "Please Enter valid Value",
												maxlength : "Please enter 10 digits only",
											},
											total_box_qty : "Please Enter valid Value",
											clname : "Please Enter Client Name",
											companyname : {
												required : "Please Enter Company Name",
												maxlength : "Maximum Charcters lentgh must be 100."
											},
											empno : {
												required : "Please Enter No. of Employees",
												digits : "Please Enter Digits Only",
												maxlength : "No enter more than 10 digits",
											},
											designation : {
												required : "Please Enter Designation",
											},
											sale_done_amount : {
												required : "Please Enter amount",
												digits : "Please Enter Digits Only",
												maxlength : "Amount enter more than 10 digits",
												minlength : "Amount atleast two digit value",
											}
										},
										submitHandler : function(label) {
											$("#popupButton").prop("disabled",
													true);
											var sPageURL = window.location.pathname
													.substring(context.length + 1);
											$("#popupButton").hide();
											$("#submitButtonWait").show();
											$("#city").removeAttr('disabled');
											$("#source").removeAttr('disabled');
											$("#listSourth").removeAttr(
													'disabled');
											$('#datepickerLeadDate')
													.removeAttr('disabled');
											var link = '';
											if (sPageURL == 'EditLeads.htm') {
												var closerremark = $(
														'#closureRemark').val();
												var newcloserremark = appendData();
												document
														.getElementById("closureRemark").value = compareData(
														closerremark,
														newcloserremark);
												link = '/LMS/Edit.htm';
											}

											else {
												link = '/LMS/add.htm';
											}

											$
													.ajax({
														type : 'GET',
														dataType : 'json',
														url : link,
														data : $("#newform")
																.serialize(),
														success : function(
																response) {
															$("#popupButton")
																	.prop(
																			"disabled",
																			false);
															$('#newform')
																	.trigger(
																			"reset");
															$("#AddNewLeadForm")
																	.hide();
															if (sPageURL == "createNewleadform.htm") {
																window.location = "LeadsReports.htm";
															}
															reloadDatatable();
														},
														error : function() {
															$("#popupButton")
																	.show();
															$(
																	"#submitButtonWait")
																	.hide();
															$(
																	'#submitButtonError')
																	.show();

														}
													});
										}
									});

					$("#datepickerLeadDate").datepicker(
							{
								dateFormat : 'yy-mm-dd',
								maxDate : 0,
								onSelect : function(datetext) {
									var d = new Date(); // for now
									datetext = datetext + " " + d.getHours()
											+ ": " + d.getMinutes() + ": "
											+ d.getSeconds();
									$('#datepickerLeadDate').val(datetext);
								}
							});
				/*	$("#followupDate").datepicker({
						dateFormat : 'yy-mm-dd',
						minDate : 0,
						onSelect : function(datetext) {
							//var d = new Date(); // for now
							//datetext=datetext+" "+d.getHours()+": "+d.getMinutes()+": "+d.getSeconds();
							$('#followupTime').val('');
							$('#followupDate').val(datetext);
						}
					});*/
					$(function(){
				        $("#to").datepicker({ dateFormat: 'yy-mm-dd' });
				        $("#followupDate").datepicker({ dateFormat: 'yy-mm-dd' }).bind("change",function(){
				            var minValue = $(this).val();
				            minValue = $.datepicker.parseDate("yy-mm-dd", minValue);
				            minValue.setDate(minValue.getDate()+1);
				            $("#to").datepicker( "option", "minDate", minValue );
				        })
				    });
				
					$("#followupTime").focus(
							function() {
								var todayDate = new Date();
								var followUpDay = $('#followupDate').val()
										.split('-');
								var month = todayDate.getMonth() + 1;
								var hours = todayDate.getHours();
								var minutes = todayDate.getMinutes();
								var currentTime = hours + ':' + minutes;
								if (followUpDay[2] == todayDate.getDate()
										&& followUpDay[1] == month
										&& followUpDay[0] == todayDate
												.getFullYear()) {
									$('#followupTime').datetimepicker({
										datepicker : false,
										format : 'H:i',
										step : 5,
										minTime : currentTime,
										maxTime : '20:35'
									});
								} else {
									todayDate.setHours(0, 0, 0, 0);
									$('#followupTime').datetimepicker({
										datepicker : false,
										format : 'H:i',
										step : 5,
										minTime : '8:00',
										maxTime : '20:35'
									});
								}
							});
					$(function(){
				        $("#to").datepicker({ dateFormat: 'yy-mm-dd' });
				        $("#Quote_send_date").datepicker({ dateFormat: 'yy-mm-dd' }).bind("change",function(){
				            var minValue = $(this).val();
				            minValue = $.datepicker.parseDate("yy-mm-dd", minValue);
				            minValue.setDate(minValue.getDate()+1);
				            $("#to").datepicker( "option", "minDate", minValue );
				        })
				    });
				
					$("#Quote_send_time").focus(
							function() {
								var todayDate = new Date();
								var followUpDay = $('#Quote_send_date').val()
										.split('-');
								var month = todayDate.getMonth() + 1;
								var hours = todayDate.getHours();
								var minutes = todayDate.getMinutes();
								var currentTime = hours + ':' + minutes;
								if (followUpDay[2] == todayDate.getDate()
										&& followUpDay[1] == month
										&& followUpDay[0] == todayDate
												.getFullYear()) {
									$('#Quote_send_time  ').datetimepicker({
										datepicker : false,
										format : 'H:i',
										step : 5,
										minTime : currentTime,
										maxTime : '20:35'
									});
								} else {
									todayDate.setHours(0, 0, 0, 0);
									$('#Quote_send_time').datetimepicker({
										datepicker : false,
										format : 'H:i',
										step : 5,
										minTime : '8:00',
										maxTime : '20:35'
									});
								}
							});

					$('#popupButton').click(function() {
						$("#newform").submit();
					});

					$("#openclose").change(function() {
						var flag = $("#openclose").val();
						if (flag === 'close') {
							$("#followupDate").datepicker('disable');
							$("#followupTime").prop('disabled', true);
						} else {
							$("#followupDate").datepicker('enable');
							$("#followupTime").prop('disabled', false);
						}
					});

					if ($('#listsustatusPR').val() == 'Assign To Corporate Sales'
							|| $('#listsustatusPR').val() == 'Assign To UaeCorporate') {
						$("#corpid").show();
						$("#agegenderid").hide();

					} else {
						$("#corpid").hide();
						$("#agegenderid").show();
					}

					var enddatae = new Date();

					var end = (enddatae.getDate() < 10 ? ('0' + (enddatae
							.getDate())) : (enddatae.getDate()))
							+ '-'
							+ (enddatae.getMonth() < 9 ? ('0' + (enddatae
									.getMonth() + 1))
									: (enddatae.getMonth() + 1))
							+ '-'
							+ enddatae.getFullYear();

					var datae = new Date();
					datae.setDate(datae.getDate() - 5);

					var prevedate = (datae.getDate() < 10 ? ('0' + (datae
							.getDate())) : (datae.getDate()))
							+ '-'
							+ (datae.getMonth() < 9 ? ('0' + (datae.getMonth() + 1))
									: (datae.getMonth() + 1))
							+ '-'
							+ datae.getFullYear();

					dat = prevedate;
					eatdate = end;
					setInterval(notify, 300 * 1000);
					notify();

					var startdatae = new Date();
					var datae = (startdatae.getDate() < 10 ? ('0' + (startdatae
							.getDate())) : (startdatae.getDate()))
							+ '-'
							+ (startdatae.getMonth() < 9 ? ('0' + (startdatae
									.getMonth() + 1))
									: (startdatae.getMonth() + 1))
							+ '-'
							+ startdatae.getFullYear();

					remind_startdate = datae;
					remind_enddate = end;
					setInterval(remind, 600000);

					validCheck();
					EqustatusCheck();

				});
var dat;
var eatdate;

var remind_startdate;
var remind_enddate;

function notify() {
	var isNotifyEnabled = document.getElementById('notification_count') == null ? false
			: true;
	if (isNotifyEnabled) {
		$.ajax({
			type : "GET",
			datatype : "json",
			url : context + "/receiveNotification",
			data : "startdate=" + dat + "&enddate=" + eatdate,
			success : function(response) {
				var obj = JSON.parse(response);
				updateNotification(obj);
			}
		});
	}
}

var notificationCount = 0;
function updateNotification(obj) {
	var unique_id = null;
	$("#notification_count").text(obj.count);
	if (inArrayCaseInsensitive(obj.userGroup, "ROLE_TELESALES_NOTIFY")
			&& obj.count > 0 && notificationCount != obj.count) {
		notificationCount = obj.count;
		unique_id = jQuery.gritter
				.add({
					title : 'Notification',
					text : 'Received '
							+ obj.count
							+ ' new Quick Assistance lead(s).<br><a target="_blank"'
							+ 'href="QuickLeads.htm?status=pending&notify=notification" style="color: #fff;">Click here to view</a>',
					class_name : 'growl-primary',
					image : context + '/images/notification.png',
					sticky : true,
					time : ''
				});
		$.gritter.remove(unique_id - 1);
	}
}

function getUrlParameter(sParam) {
	var sPageURL = window.location.search.substring(1);
	var sURLVariables = sPageURL.split('&');
	for (i in sURLVariables) {
		if (sURLVariables[i].indexOf(sParam) > -1) {
			return sURLVariables[i];
		}
	}
	return "";
}

function addSearchParameters(url) {
	if (getUrlParameter("status")) {
		return url + "?" + getUrlParameter("status");
	} else {
		return url + "?status=";
	}
}

//------------------------------------ONCLICK GetData Button function call here ------------------   
function loadDataIntoTable(link) {

	var datatableColumns = [];
	var str = $("#validateform").serialize();
	$('#loadingImage').show();
	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : link,
				data : str,
				success : function(response) {
					var flag = 1;
					var sPageURL = window.location.pathname
							.substring(context.length + 1);
					for (i in response) {
						//If the response contains any data the flag will be set to 0, which means get will handle it.
						flag = i;

						if (!((getUrlParameter("status") == 'status=processing')
								|| ((sPageURL != null)
										&& (sPageURL
												.indexOf('SearchDisabledLeads') > -1)
										|| (sPageURL.indexOf('AtomReport') > -1)
										|| (sPageURL
												.indexOf('OfflineTransReports') > -1)
										|| (sPageURL.indexOf('showgraph') > -1) || sPageURL
										.indexOf('InfoMail') > -1)
								|| (sPageURL.indexOf('LMSReport') > -1) || (sPageURL
								.indexOf('dashboard') > -1))) {
							if (sPageURL.indexOf('TransactionReports') > -1) {
								datatableColumns
										.push({
											"title" : "View Feedback",
											"data" : null,
											"defaultContent" : '<input id=buttonUpdate type=radio name=checkbutton />'
										});
								datatableColumns
										.push({
											"title" : "Select",
											"data" : null,
											"defaultContent" : '<input type=checkbox name=selectRecordId id="selectRecordId"/>'
										});
							} else {
								if ((getUrlParameter("status") == 'status=pending')) {
									
									datatableColumns
											.push({
												"title" : "Update",
												"data" : null,
												"defaultContent" : '<input id=buttonUpdate type=radio name=checkbutton />'
											});
									datatableColumns
											.push({
												"title" : "Details",
												"data" : null,
												"defaultContent" : '<input id=buttonDetail type=radio name=detailskbutton />'
											});
								} 
								else {
									datatableColumns
											.push({
												"title" : "Update",
												"data" : null,
												"defaultContent" : '<input id=buttonUpdate type=radio name=checkbutton />'
											});
								}
							}
							if ((sPageURL.indexOf('LeadsReports') > -1)
									|| (sPageURL.indexOf('SearchByFollowUp') > -1)
									|| (sPageURL.indexOf('History') > -1)) {
								datatableColumns
										.push({
											"title" : "Assign Leads",
											"data" : null,
											"defaultContent" : '<input type=checkbox name=selectLead id="selectLead"/>'
										});
							}

						}

						//Headers are defined on each page. Variable below is used to access it by index number. Check the page for header names.

						for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
							datatableColumns.push({
								"title" : headers[headerIndex],
								"data" : data[headerIndex]
							});
						}

						getData(datatableColumns, response);
						break;
					}

					if (flag === 1)
						$('#tableContainer')
								.empty()
								.append(
										'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
					$('#loadingImage').hide();

					if (sPageURL.indexOf('TransactionReports') > -1
							|| (getUrlParameter("status") == 'status=processing')
							|| sPageURL.indexOf('OfflineTransReports') > -1
							|| sPageURL.indexOf('AtomReport') > -1) {
						if ($.fn.DataTable.isDataTable('#exRowTable')) {
							var oTable = $('#exRowTable').dataTable();
							oTable.fnSort([ [ 0, 'desc' ] ]);
						}
					}

					if (sPageURL.indexOf('LMSReport') > -1) {
						if ($.fn.DataTable.isDataTable('#exRowTable')) {
							var oTable = $('#exRowTable').dataTable();
							oTable.fnSort([ [ 5, 'desc' ] ]);
						}
					}getHistoryButton

				},
				error : function(response) {
					reloadIfSessionTimeout(response);
					$('#loadingImage').hide();
					showErrorText();
				}
			});
}
$(document).on('click','#buttonUpdate',function(event) {
	
					event.stopImmediatePropagation();
					$("[name=" + $(this).prop('name') + "]").prop(
							"checked", false);
					$(this).prop("checked", true);

					var ID = '';
					var member_id = ''; 
					var alternateno= '';
					var sPageURL = window.location.pathname
					.substring(context.length + 1);
					
					$('#exRowTable tbody tr input:checked')
							.each(
									function(i, element) {

										var el = $(element);
										var sPageURL = window.location.pathname
												.substring(context.length + 1);
										var table = $('#exRowTable')
												.DataTable();
										
										if (sPageURL != null
												&& ((sPageURL
														.indexOf('LeadsReports') > -1)
														|| (sPageURL
																.indexOf('SearchByFollowUp') > -1) || (sPageURL
														.indexOf('History') > -1))) {

											if (table.column(1).visible()) {
												ID = el.parent().siblings(
														':eq(1)').html();
											} else {
												ID = el.parent().siblings(
														':eq(0)').html();
											}
										} else if ((sPageURL
												.indexOf('TransactionReports') > -1)) {

											if (document
													.getElementById("selectRecordId") != null) {
												ID = el.parent().siblings(
														':eq(1)').html();
											} else {
												ID = el.parent().siblings(
														':eq(0)').html();
											}

										} else {

											ID = el.parent().siblings(
													':eq(0)').html();
										}
										member_id = el.parent().siblings(':eq(32)').html(); 
										alternateno = el.parent().siblings(':eq(33)').html(); 
									});
					 console.log("Fetched MEMBER_ID: " + alternateno); 

					if (sPageURL != null
							&& (sPageURL.indexOf('QuickLeads') > -1)) {
						$this = $(this);
						var first = $this.parent().siblings('td').eq(1)
								.text();
						var returnVal = checkIfNotOpen(first, 'add');
						if (!returnVal.result) {
							if (returnVal.userName == 'invaliduser') {
								alert('Invalid session, please reload the page.');
								return;
							} else if (returnVal.userName == 'processed') {
								alert('Lead already processed, please reload the page.');
								return;
							} else {
								alert('Record is being processed by '
										+ returnVal.userName);
								return;
							}
						}
						var validator = $("#newform").validate();
						validator.resetForm();
						div_show();
						var mob = $this.parent().siblings('td').eq(8)
								.text();
						var queckLeadDate = $this.parent().siblings('td')
								.eq(6).text();
						isUserExstingORNew(mob, queckLeadDate);
						var age = $this.parent().siblings('td').eq(34).text();
						var gender = $this.parent().siblings('td').eq(35).text();
						var pincode = $this.parent().siblings('td').eq(36).text();
						var bookingDate = $this.parent().siblings('td').eq(38).text();
						var address = $this.parent().siblings('td').eq(39).text();
						var corporate_email = $this.parent().siblings('td').eq(39).text();
						var city=$this.parent().siblings('td').eq(5).text();

						document.getElementById("id").value = first;
						document.getElementById("member_id").value = member_id;
						document.getElementById("alternateno").value = alternateno;
						document.getElementById("contact_no").value = mob;
						document.getElementById("flag").value = "quicklead";
						document.getElementById("age").value = age;	
						document.getElementById("pincode").value = pincode;
						/*if (gender != 'N/A') {
						document.getElementById("gender").value = gender;
						}else{
							document.getElementById("gender").value = "NA";
						}*/
						document.getElementById("city").value=$this.parent().siblings('td').eq(5).text();
						document.getElementById("bookingDate").value = bookingDate;
						document.getElementById("address").value = address;
						var email = $this.parent().siblings('td').eq(9)
								.text();

						if (email != 'N/A') {
							document.getElementById("email").value = email;
						}
						document.getElementById("client_name").value = $this
								.parent().siblings('td').eq(7).text();
						document.getElementById("datepickerLeadDate").value = DateFunction(queckLeadDate);
						document.getElementById("query").value = $this
								.parent().siblings('td').eq(10).text();
						document.getElementById("source").value = $this
								.parent().siblings('td').eq(3).text();
						document.getElementById("listSourth").value = $this
								.parent().siblings('td').eq(4).text();
						document.getElementById("companyname").value = $this
								.parent().siblings('td').eq(21).text() != "N/A" ? $this
								.parent().siblings('td').eq(21).text()
								: "";
						document.getElementById("empno").value = $this
								.parent().siblings('td').eq(21).text() != "N/A" ? $this
								.parent().siblings('td').eq(22).text()
								: "";
						document.getElementById("designation").value = $this
								.parent().siblings('td').eq(21).text() != "N/A" ? $this
								.parent().siblings('td').eq(23).text()
								: "";
								document.getElementById("corporate_email").value = $this
								.parent().siblings('td').eq(21).text() != "N/A" ? $this
								.parent().siblings('td').eq(25).text()
								: "";
						var enquiry = $this.parent().siblings('td').eq(12)
								.text().toUpperCase();
						document.getElementById("PriorityLead").value = $this
								.parent().siblings('td').eq(24).text();
				
						/*document.getElementById("covid_19_result").value = $this
								.parent().siblings('td').eq(26).text();*/

						setReadOnlyDropdownList([ [ "source", 3 ],
								[ "listSourth", 4 ]/*, [ "city", 5 ]*/
							 ]);
						setReadOnly([ "contact_no", "client_name" ]);
						$('#datepickerLeadDate').attr('disabled', true);
						if ('CORPORATE' == $this.parent().siblings('td')
								.eq(12).text()) {
							$("#listsustatus").val(
									"Assign To Corporate Sales");
							$("#corpid").show();
							$("#agegenderid").hide();
							$("#emailid").hide();
							document.getElementById("listSourth").value = $this
									.parent().siblings('td').eq(4).text();
							if (document.getElementById("listSourth").value == "CORPORATE_UAE") {
								DistributeToUaeCorpoAdmin();
								$("#listsustatus").val(
										"Assign To UaeCorporate");
							} else {
								DistributeToCorpoAdmin();
							}

						} else {
							$("#corpid").hide();
							$("#agegenderid").show();
						}
						$("#assigntoDiv").hide();

					} else if (sPageURL != null
							&& (sPageURL.indexOf('OfflineLeads') > -1)) {
						div_show();
						$this = $(this);
						var offlineleaddate = $this.parent().siblings('td')
								.eq(3).text();
						document.getElementById("id").value = $this
								.parent().siblings('td').eq(0).text();
						var contactNoOffline = $this.parent()
								.siblings('td').eq(5).text();
						var email = $this.parent().siblings('td').eq(6)
								.text();

						if (contactNoOffline != 'N/A') {
							document.getElementById("contact_no").value = contactNoOffline;
						}
						if (email != 'N/A') {
							document.getElementById("email").value = email;
						}
						document.getElementById("client_name").value = $this
								.parent().siblings('td').eq(4).text();
						document.getElementById("source").value = $this
								.parent().siblings('td').eq(1).text();
						document.getElementById("datepickerLeadDate").value = DateFunction(offlineleaddate);
						document.getElementById("query").value = $this
								.parent().siblings('td').eq(7).text();

						checkfieldEmpty();
					} else if (sPageURL != null
							&& (sPageURL.indexOf('EditLeads') > -1)) {
						div_show();
						$('#closureRemark').prop('readonly', true);
						$('#disableid1').show();
						$('#datepickerLeadDate').attr('disabled', true);

						$this = $(this);

						var ldate = $this.parent().siblings('td').eq(4)
								.text();
						var followupdate = $this.parent().siblings('td')
								.eq(3).text();

						var foldate = new Date(followupdate);
						var folday = foldate.getDate();
						var folmonth = foldate.getMonth() + 1;
						var folyear = foldate.getFullYear();
						var folh = foldate.getHours();
						var folm = foldate.getMinutes();

						var foldate = folyear + '-' + folmonth + '-'
								+ folday;

						var h = folh == 0 ? '00' : folh;
						var m = folm == 0 ? '00' : folm;

						var timefollup = h + ':' + m;

						if (isNaN(folyear) || isNaN(folh) || isNaN(folm)) {
							foldate = '';
							timefollup = '';
						}

						document.getElementById("record_id").value = $this
								.parent().siblings('td').eq(0).text();
						document.getElementById("contact_no").value = $this
								.parent().siblings('td').eq(7).text();

						if ($this.parent().siblings('td').eq(10).text() == 'N/A'
								|| $this.parent().siblings('td').eq(10)
										.text() == 'NA'
								|| $this.parent().siblings('td').eq(10)
										.text() == '-') {
							document.getElementById("email").value = "";
						} else {
							document.getElementById("email").value = $this
									.parent().siblings('td').eq(10).text();
						}

						document.getElementById("datepickerLeadDate").value = DateFunction(ldate);
						document.getElementById("client_name").value = $this
								.parent().siblings('td').eq(6).text();
						document.getElementById("query").value = $this
								.parent().siblings('td').eq(11).text();
						document.getElementById("city").value = $this
								.parent().siblings('td').eq(9).text();
						document.getElementById("listsustatus").value = $this
								.parent().siblings('td').eq(2).text();
						if ($this.parent().siblings('td').eq(2).text() == 'Assign To Corporate Sales'
								|| $this.parent().siblings('td').eq(2)
										.text() == 'Assign To UaeCorporate') {
							$("#corpid").show();
							$("#agegenderid").hide();

						} else {
							$("#corpid").hide();
							$("#agegenderid").show();
						}

						document.getElementById("listsustatus").value = $this
								.parent().siblings('td').eq(2).text();

						document.getElementById("pkg_pitched").value = $this
								.parent().siblings('td').eq(20).text();
						document.getElementById("source").value = $this
								.parent().siblings('td').eq(5).text();
						document.getElementById("listSourth").value = $this
								.parent().siblings('td').eq(16).text();
						document.getElementById("status").value = $this
								.parent().siblings('td').eq(1).text();
						document.getElementById("openclose").value = $this
								.parent().siblings('td').eq(17).text()
								.toLowerCase();
						if ($this.parent().siblings('td').eq(17).text()
								.toLowerCase() == "close") {
							document.getElementById('followupDate').disabled = true;
							document.getElementById('followupTime').disabled = true;
						} else {
							document.getElementById("followupDate").value = foldate;
							document.getElementById("followupTime").value = timefollup;

						}

						document.getElementById("dislistemp").value = $this
								.parent().siblings('td').eq(17).text();

						document.getElementById("disableid").value = '1';

						if ($this.parent().siblings('td').eq(8).text() == "N/A"
								|| $this.parent().siblings('td').eq(8)
										.text() == "NA"
								|| $this.parent().siblings('td').eq(8)
										.text() == "-") {
							document.getElementById("alternateno").value = "";

						} else {
							document.getElementById("alternateno").value = $this
									.parent().siblings('td').eq(8).text();
						}

						if ($this.parent().siblings('td').eq(12).text() == "N/A"
								|| $this.parent().siblings('td').eq(12)
										.text() == "NA"
								|| $this.parent().siblings('td').eq(12)
										.text() == "-") {
							document.getElementById("age").value = "";
						} else {
							document.getElementById("age").value = $this
									.parent().siblings('td').eq(12).text();
						}

						document.getElementById("gender").value = $this
								.parent().siblings('td').eq(13).text();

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

						document.getElementById("closureRemark").value = appendData();

						$("#followupDate").datepicker("option", "minDate",
								foldate);

						$
								.ajax({
									type : "GET",
									dataType : 'json',
									async : false,
									url : "getEditLeadData.htm",
									data : {
										"Id" : ID
									},
									success : function(response) {
										document.getElementById("area").value = response.area;
										document
												.getElementById("validinvalid").value = response.valiinvalid;
										validCheck();
										EqustatusCheck();
										document
												.getElementById('validinreason').value = response.validinreason;
										document
										.getElementById('corporate_email').value = response.corporate_email;
										document
												.getElementById('companyname').value = response.company;
										document.getElementById('empno').value = response.noofemp;
										document.getElementById('assignto').value = response.assignTo;
										document.getElementById("product").value = response.product;
										productCheck();
										document
												.getElementById('subproduct').value = response.subproduct;
									},
									error : function(response) {
										reloadIfSessionTimeout(response);
									}
								});
						$("#assigntoDiv").show();

					}

					else if (sPageURL != null
							&& (sPageURL.indexOf('TransactionReports.htm') > -1)) {

						if ((document.getElementById('normalTr').checked == true)
								|| (document.getElementById('uaeTr').checked == true)) {
							window
									.open(
											"TrFeedbackForm.htm?Id=" + ID,
											'newwindow',
											'width=1220, height=620,top=10,left=25,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
						} else {
							window
									.open(
											"TrCorpoFeedbackForm.htm?Id="
													+ ID,
											'newwindow',
											'width=1220, height=620,top=10,left=25,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
						}
					} else {
						window
								.open(
										"updateForm.htm?Id=" + ID,
										'newwindow',
										'width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
					}
				});
function sendMail(path) {
	var statuscheck;
	var emailID;
	var memberID = "-1";
	var sPageURL = window.location.pathname.substring(context.length + 1);
	if (!$.fn.DataTable.isDataTable('#exRowTable')) {
		alert('Please select a lead!');
		return;
	} else {
		var table = $('#exRowTable').DataTable();

		if (table.column(1).visible()) {
			var atLeastOneIsChecked = $('input[name="selectLead"]:checked').length > 0;
			var recordid = $('input[name="selectRecordId"]:checked').length > 0;

			$('#exRowTable tbody tr td:nth-child(2) input:checked').each(
					function(i, element) {
						var el = $(element);
						statuscheck = el.parent().siblings('td').eq(5).text();
						emailID = el.parent().siblings('td').eq(12).text();
						memberID = el.parent().siblings('td').eq(6).text();

					});
			if (atLeastOneIsChecked) {
				var str = "Assign To";
				showAssignForm(str);
			} else if (recordid && statuscheck == 'CAPTURED') {
				if ("capture" == path) {
					var str1 = "Send Mail Alert";
					showAssignForm(str1);
				} else if ("payment" == path) {
					showsendMailForm("Payment Confirmation Mail");
					$('#emailtoPayment').val(emailID);
					$('#mailType').val(path);
				} else if ("appointment" == path) {
					if (memberID != null && memberID != -1 && memberID != ""
							&& memberID != 0) {
						showsendMailForm("Appointment Confirmation Mail");
						$('#emailtoPayment').val(emailID);
						$('#mailType').val(path);
					} else {
						alert('Member ID not yet Generated');
					}
				}
			} else if (sPageURL == 'TransactionReports.htm'
					&& statuscheck != 'CAPTURED') {
				alert('Please select Captured Transaction!');
			} else {
				alert('Please select a lead!');
			}
		}
		table.column(1).visible(true);
	}
}

function check() {
	var statuscheck;
	var sPageURL = window.location.pathname.substring(context.length + 1);
	if (!$.fn.DataTable.isDataTable('#exRowTable')) {
		alert('Please select a lead!');
		return;
	} else {
		var table = $('#exRowTable').DataTable();

		if (table.column(1).visible()) {
			var atLeastOneIsChecked = $('input[name="selectLead"]:checked').length > 0;
			var recordid = $('input[name="selectRecordId"]:checked').length > 0;

			$('#exRowTable tbody tr td:nth-child(2) input:checked').each(
					function(i, element) {
						var el = $(element);
						statuscheck = el.parent().siblings('td').eq(5).text();
					});

			if (atLeastOneIsChecked) {
				var str = "Assign To";
				showAssignForm(str);
			} else if (recordid && statuscheck == 'CAPTURED') {
				var str1 = "Send Mail Alert";
				showAssignForm(str1);
			} else if (sPageURL == 'TransactionReports.htm'
					&& statuscheck != 'CAPTURED') {
				alert('Please select Captured Transaction!');
			} else {
				alert('Please select a lead!');
			}
		}
		table.column(1).visible(true);
	}
}

function getData(datatableColumns, response) {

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
//			"bProcessing" : true,
			"deferRender" : true
		});
		$('a').click(function() {
			$(this).attr('target', '_blank');
		});

		$('#exRowTable tr').each(function() {
			var c = this.childNodes;
			var p = this.parentNodes;
			var covidstatus = String($("td:eq(27)", this).text());
			var otpverified = String($("td:eq(12)", this).text());

			for (var i = 0; i < c.length; i++) {
				if (covidstatus == 'High' || otpverified == 'verified') {
					c[i].style.backgroundColor = "#32CD32";
					c[i].style.color = "black";
				}

				/* else   if(covidstatus == 'Medium')	
				 {	 
				     c[i].style.backgroundColor = "gray";
				     c[i].style.color = "black";
				  }*/
			}
		});

	}

	else if (getUrlParameter("status") == 'status=processing') {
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
			"pageLength" : 100,
			"bProcessing" : true,
			"deferRender" : true
		});
		$('a').click(function() {
			$(this).attr('target', '_blank');
		});
	} else if (sPageURL.indexOf('TransactionReports') > -1) {
		var table = jQuery('#exRowTable').DataTable({
			"columnDefs" : [ {
				"data" : null,
				"defaultContent" : "N/A",
				"targets" : "_all"
			}, {
				"data" : "Referer",
				"targets" : 17,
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
			} ],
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
		$('a').click(function() {
			$(this).attr('target', '_blank');
		});
	} else if (sPageURL.indexOf('showgraph') > -1) {
		var table = jQuery('#exRowTable').DataTable({
			"columnDefs" : [ {
				"data" : null,
				"defaultContent" : "N/A",
				"targets" : "_all"
			}, {
				"data" : "Source Site",
				"targets" : 10,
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
				"targets" : 11,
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
			} ],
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

	//if((sPageURL == 'TransactionReports.htm') || (sPageURL == 'LeadsReports.htm') || (sPageURL == 'SearchByFollowUp.htm') || (sPageURL == 'History.htm') || (sPageURL == 'EditLeads.htm') || (getUrlParameter("status")=='status=pending') || (sPageURL == 'AtomReport.htm') )
	if (sPageURL != null
			&& ((sPageURL.indexOf('LeadsReports') > -1)
					|| (sPageURL.indexOf('TransactionReports') > -1)
					|| (sPageURL.indexOf('SearchByFollowUp') > -1) || (sPageURL
					.indexOf('History') > -1))) {
		table.column(1).visible(false);
	}

	if ((sPageURL == 'TransactionReports.htm')) {
		colorTransactionReports();
		$(document).on('click', '.paginate_button,.sorting_desc,.sorting_asc',
				function() {
					colorTransactionReports();
				});
	}

	if (sPageURL == 'QuickLeads.htm') {
		colorTransactionReports();
	}
	function colorTransactionReports() {
		if ((sPageURL == 'TransactionReports.htm')) {
			$('#exRowTable tr').each(function() {
				var c = this.childNodes;
				var leadFrom = String($("td:eq(3)", this).text());
				for (var i = 0; i < c.length; i++) {
					if (leadFrom == 'NA') {
						c[i].style.backgroundColor = "white";
					} else {
						c[i].style.backgroundColor = "#deffbd";
					}

				}
			});
		} else {

			$('#exRowTable tr').each(function() {
				var c = this.childNodes;
				var contactnumber = String($("td:eq(8)", this).text());
				var keywordpriority = String($("td:eq(24)", this).text());
				var emailid = String($("td:eq(9)", this).text());
				for (var i = 0; i < c.length; i++) {
					if ((contactnumber != 'N/A') || (emailid != 'N/A')) {

						if (keywordpriority == "1") {
							c[i].style.backgroundColor = "#deffbd";
						} else if (keywordpriority == "2") {
							c[i].style.backgroundColor = "#add8e6";
						} else if (keywordpriority == "3") {
							c[i].style.backgroundColor = "#FFA500";
						} else if (keywordpriority == "5") {
							c[i].style.backgroundColor = "#F08080";
						} else if (keywordpriority == "4") {
							c[i].style.backgroundColor = "white";
						}

					} else {
						c[i].style.backgroundColor = "white";
					}
				}
			});
		}
	}

}

function showAssignForm(str) {
	$("#dialog-confirm").dialog({
		title : str,
		resizable : false,
		draggable : false,
		modal : true,
		//		 closeText: "hide",
		open : function() {
			$(".ui-dialog").css({
				background : "#FFFFFF",
				border : "2px solid #428bca"
			});
			$('.ui-widget-overlay').css({
				background : "#CECECE",
				opacity : ".50",
				filter : "Alpha(Opacity=50)"
			});
		}
	});
}

function showsendMailForm(str) {
	$("#payment-confirm").dialog({
		title : str,
		resizable : false,
		draggable : false,
		modal : true,
		//			 closeText: "hide",
		open : function() {
			$(".ui-dialog").css({
				background : "#FFFFFF",
				border : "2px solid #428bca"
			});
			$('.ui-widget-overlay').css({
				background : "#CECECE",
				opacity : ".50",
				filter : "Alpha(Opacity=50)"
			});
		}
	});
}

function div_show() {
	$('#newform').trigger("reset");
	$("#flag").val("createlead");
	$("#popupButton").show();
	$("#submitButtonWait").hide();
	$("#followupDate").datepicker('enable');
	$("#followupTime").prop('disabled', false);
	$('#submitButtonError').hide();
	var sPageURL = window.location.pathname.substring(context.length + 1);
	if (sPageURL == 'EditLeads.htm') {
		$('#disableid1').show();
	}
	$('#disableid1').hide();
	document.getElementById('AddNewLeadForm').style.display = "block";
	$("#contact_no").focus();
	$('#datepickerLeadDate').val(getCurrentDateTimeAsString());
	$('#followupDate').val(getCurrentDateAsString());
}

function getCurrentDateTimeAsString() {

	var d = new Date();
	var m = (d.getMonth() + 1);
	var month = m < 10 ? ("0" + m) : m;

	var day = d.getDate();
	day = day < 10 ? ("0" + day) : day;

	var hour = d.getHours();
	hour = hour < 10 ? ("0" + hour) : hour;

	var mins = d.getMinutes();
	mins = mins < 10 ? ("0" + mins) : mins;

	var secs = d.getSeconds();
	secs = secs < 10 ? ("0" + secs) : secs;

	return d.getFullYear() + "-" + month + "-" + day + " " + hour + ": " + mins
			+ ": " + secs;
}

function getCurrentDateAsString() {

	var d = new Date();
	var m = (d.getMonth() + 1);
	var month = m < 10 ? ("0" + m) : m;

	var day = d.getDate();
	day = day < 10 ? ("0" + day) : day;

	return d.getFullYear() + "-" + month + "-" + day;
}

function div_hide() {
	document.getElementById('AddNewLeadForm').style.display = "none";
}

function appendData() {
	var theString = $('#contact_no').val() + ", " + $('#email').val() + ", "
			+ $('#callerlist').val() + ", " + $('#client_name').val() + ", "
			+ $('#query').val() + ", " + $('#datepickerLeadDate').val() + ", "
			+ $('#city').val() + ", " + $('#source').val() + ", "
			+ $('#disableid').val() + ", " + $('#age').val() + ", "
			+ $('#alternateno').val() + ", " + $('#gender').val();
	return theString;
}

function DateFunction(ldate) {

	var date = new Date(ldate);
	var day = date.getDate();
	var month = date.getMonth() + 1;
	var year = date.getFullYear();
	var h = date.getHours();
	var m = date.getMinutes();
	var s = date.getSeconds();

	var ldatevalue = year + '-' + month + '-' + day + ' ' + h + ':' + m + ':'
			+ s;

	return ldatevalue;
}

//		---------------------------------end onclick function----------------------------------
//---------------lead assiging function-----------------------------------------------

function leadAssignFunction() {
	document.getElementById("assignedDialog").disabled = true;
	var sendID;
	$('#exRowTable tbody tr td:nth-child(2) input:checked').each(
			function(i, element) {

				var el = $(element);
				var pickedID = el.parent().siblings(':eq(1)').html();
				if (!sendID) {
					sendID = pickedID;
				} else {
					sendID = sendID + ',' + pickedID;
				}
			});

	var sel = $("#dislistemp12").val();
	if (sel != 'default') {
		var userName = $('#assingedForm').serialize();
		$.ajax({
			type : "GET",
			dataType : 'json',
			url : "assignLeadsToAnother.htm",
			data : "Id=" + sendID + "&" + userName,
			success : function(response) {
				if (response == "0") {
					alert("Kindly check your acess");
				} else {
					alert('Leads Successfully Assigned');
				}
				$("#dialog-confirm").dialog("close");
				location.reload();
				reloadDatatable();

			},
			error : function(response) {
				reloadIfSessionTimeout(response);
			}
		});
	} else {
		alert('Please select a Caller name!');
	}
}
function getSendID() {
	var sendID;
	$('#exRowTable tbody tr td:nth-child(2) input:checked').each(
			function(i, element) {

				var el = $(element);
				var pickedID = el.parent().siblings(':eq(1)').html();
				if (!sendID) {
					sendID = pickedID;
				} else {
					sendID = sendID + ',' + pickedID;
				}
			});
	return sendID;
}

function joining_type() {
	var type;
	$('#exRowTable tbody tr td:nth-child(2) input:checked').each(
			function(i, element) {

				var el = $(element);
				var joiningtype = el.parent().siblings(':eq(2)').html();
				if (!type) {
					type = joiningtype;
				} else {
					type = type + ',' + joiningtype;
				}
			});
	return type;
}

function sendEmail() {

	var sEmail = $('#emailto').val();

	var res = sEmail.split(",");

	if ($.trim(sEmail).length == 0) {
		alert('Please Enter Email id');

	} else {
		var error = false;
		for (var i = 0; i < res.length; i++) {
			if (!validateEmail(res[i])) {
				error = true;
			}
		}
		if (!error) {
			document.getElementById("assignedDialog").style.display = "none";
			document.getElementById("prid").style.display = "block";
			var data = "Id=" + getSendID() + "&" + "Joining_type="
					+ joining_type() + "&" + $('#assingedForm1').serialize();

			var url = "SendAlertMail.htm";
			var res = sendRequest(url, data);
			if (res.result == "success") {
				alert('Transaction Alert Mail send');
			} else {
				alert('Error occured while sending email. Please try again.');
			}

			$("#dialog-confirm").dialog("close");
		} else {
			alert('Invalid Email Address');
		}
	}
	$("#emailto").val('');
	document.getElementById("assignedDialog").style.display = "block";
	document.getElementById("prid").style.display = "none";

}

function sendPaymentEmail() {

	var sEmail = $('#emailtoPayment').val();
	var res = sEmail.split(",");
	var mailType = $('#mailType').val();

	if ($.trim(sEmail).length == 0) {
		alert('Please Enter Email id');

	} else {
		var error = false;
		for (var i = 0; i < res.length; i++) {
			if (!validateEmail(res[i])) {
				error = true;
			}
		}
		if (!error) {
			var data = "Id=" + getSendID() + "&" + "Joining_type="
					+ joining_type() + "&" + $('#paymentForm').serialize();
			url = "paymentConfirmation.htm";
			var res = null;
			res = sendRequest(url, data);
			if (res.response.result) {
				alert('Mail send Successfully.');
			} else {
				alert('Error occured while sending email. Please try again.');
			}

			$("#payment-confirm").dialog("close");
		} else {
			alert('Invalid Email Address');
		}
	}
	$("#emailto").val('');

}

function sendRequest(url, data) {
	var resultObject = null;
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : url,
		data : data,
		async : false,
		success : function(response) {
			resultObject = {
				result : "success",
				response : response
			};
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			resultObject = {
				result : "failure",
				response : response
			};
		}
	});
	return resultObject;
}

function reloadDatatable() {
	var element = document.getElementById('GetData1');
	var historyElement = document.getElementById('getHistoryButton');
	var editLeadElement = document.getElementById('getEditLeadButton');
	if (element) {
		var str = element.getAttribute('onclick');
		if (str) {
			str = str.replace("loadDataIntoTable('", "").replace("');", "");
			loadDataIntoTable(str);
		}
	} else if (historyElement) {

		loadDataIntoTable('getHistory.htm');
	} else if (editLeadElement) {
		loadDataIntoTable('getlistEditLead.htm');
	}
}

function showErrorText() {
	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive">')
			.append('<tr><td>')
			.append(
					'Error occured while retreiving data, please reload the page. If issue persists, please contact your system administrator.')
			.append('</td></tr></table>');
}

function checkfieldEmpty() {
	var cntct = $("#contact_no").val();
	var email = $("#email").val();
	if (!cntct == null || !cntct == '') {
		$("#contact_no").prop('readonly', true);
	} else {
		$("#contact_no").prop('readonly', false);
	}
	if (!email == null || !email == '') {
		$("#email").prop('readonly', true);
	} else {
		$("#email").prop('readonly', false);
	}
}

function setReadOnly(fields) {
	for ( var x in fields) {
		var fieldObject = $('#' + fields[x]);
		var parameter = fieldObject.val();
		if (parameter == null || parameter == 'N/A' || parameter == 'NA'
				|| parameter.trim() == '') {
			fieldObject.prop('readonly', false);
		} else {
			fieldObject.prop('readonly', true);
		}
	}
}
function setReadOnlyDropdownList(dropDownFields) {
	for ( var x in dropDownFields) {
		var options = $('#' + dropDownFields[x][0] + ' option');
		var fieldObject = $('#' + dropDownFields[x][0]);
		$(fieldObject).removeAttr('disabled');
		var text = $this.parent().siblings('td').eq(dropDownFields[x][1])
				.text().toLowerCase();
		$.each(options, function(key, value) {
			value = $(value);
			if (value.html().toLowerCase() == text) {
				document.getElementById(dropDownFields[x][0]).value = value
						.html();
				$(fieldObject).attr('disabled', true);
			}
		});
	}
}
function validCheck() {
	var selectionObject = document.getElementById("validinvalid");
	var select = document.getElementById("validinreason");

	if (selectionObject != null && select != null) {
		var selection = selectionObject.value;
		var obj = {};
		if (getval) {
			obj = JSON.parse(getval);
		}
		var valid = '';
		var optionsHTML = [];

		for ( var option in select) {
			select.remove(option);
		}
		optionsHTML.push("<option value=\"\">--Select--</option>");
		select.innerHTML = optionsHTML.join('\n');

		for (var i = 0; i < obj.length; i++) {
			if (selection == 'valid') {
				valid = "V";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			} else if (selection == 'invalid') {
				valid = "NV";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			} else {
				valid = "B";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			}
		}
	}
}

function navigationMail() {
	var selectionObject = document.getElementById("next_followup_type").value;
	if (selectionObject == 'Meeting') {
		document.getElementById('lcc').style.display = 'block';
		document.getElementById('lto').style.display = 'block';
		document.getElementById('lsubject').style.display = 'block';
		document.getElementById('lbody').style.display = 'block';
	} else {
		document.getElementById('lcc').style.display = 'none';
		document.getElementById('lto').style.display = 'none';
		document.getElementById('lsubject').style.display = 'none';
		document.getElementById('lbody').style.display = 'none';
	}
}

function EqustatusCheck() {

	var selectionObject = document.getElementById("enquiryStatus");

	var select = document.getElementById("statusreason");

	if (selectionObject != null) {
		var selection = selectionObject.value;
		var obj = {};
		var selValue = selection.split(",");
		var j = 0;
		var result = "";
		for (j = 0; j < selValue.length - 1; j++) {
			result = selValue[j + 1];
		}
		if (result == 'R') {

			document.getElementById('statusReasonId').style.display = 'block';
			document.getElementById('renewalId').style.display = 'none';
			document.getElementById('contractId').style.display = 'none';
			document.getElementById('mo_corporate_id').style.display = 'none';
			document.getElementById('NextFollowupType').style.display = 'none';
			document.getElementById('NextFollowupDate').style.display = 'none';
			document.getElementById('NextFollowupTime').style.display = 'none';
			// document.getElementById('CoverageArea').style.display = 'none';

		} else if (result == 'D') {

			document.getElementById('statusReasonId').style.display = 'none';
			document.getElementById('renewalId').style.display = 'block';
			document.getElementById('contractId').style.display = 'block';
			document.getElementById('mo_corporate_id').style.display = 'block';
			document.getElementById('NextFollowupType').style.display = 'block';
			document.getElementById('NextFollowupDate').style.display = 'block';
			document.getElementById('NextFollowupTime').style.display = 'block';

		} else if (result == 'NR') {

			document.getElementById('statusReasonId').style.display = 'none';
			document.getElementById('renewalId').style.display = 'none';
			document.getElementById('contractId').style.display = 'none';
			document.getElementById('mo_corporate_id').style.display = 'none';
			document.getElementById('NextFollowupType').style.display = 'block';
			document.getElementById('NextFollowupDate').style.display = 'block';
			document.getElementById('NextFollowupTime').style.display = 'block';

		}
		if (getval) {
			obj = JSON.parse(getval);
		}
		var valid = '';
		var optionsHTML = [];

		for ( var option in select) {
			select.remove(option);
		}
		optionsHTML.push("<option value=\"\">--Select--</option>");
		select.innerHTML = optionsHTML.join('\n');

		for (var i = 0; i < obj.length; i++) {
			if (result == 'R') {
				valid = "O";
				if (obj[i].validity == valid) {
					select.options[select.options.length] = new Option(
							obj[i].reason, obj[i].reason);
				}
			}
		}
	}
}
function ReasonCheckForStop() {
	var reason_of_lost = document.getElementById('statusreason').value;
	var enquiryStatusValue = document.getElementById('enquiryStatus').value;
	if ((enquiryStatusValue == "Closed- Lost,R")
			&& ((reason_of_lost == "Three time contacted but not interested") || (reason_of_lost == "Duplicate Lead"))) {

		document.getElementById('NextFollowupType').style.display = 'none';
		document.getElementById('NextFollowupDate').style.display = 'none';
		document.getElementById('NextFollowupTime').style.display = 'none';

	} else {
		document.getElementById('NextFollowupType').style.display = 'block';
		document.getElementById('NextFollowupDate').style.display = 'block';
		document.getElementById('NextFollowupTime').style.display = 'block';

	}
}
$(document).on('click', '#selectRecordId', function() {
	var checked = $(this).prop("checked");
	$("[name=" + $(this).prop('name') + "]").prop("checked", false);

	if (checked) {
		$(this).prop("checked", true);
	}
});
function validateEmail(sEmail) {
	var filter = /^[\w\-\.\+]+\@[a-zA-Z0-9\.\-]+\.[a-zA-z0-9]{2,4}$/;
	if (filter.test(sEmail)) {
		return true;
	} else {
		return false;
	}
}
function checkIfNotOpen(id, purpose) {
	var open = {
		"result" : true,
		"userName" : ""
	};
	$.ajax({
		type : 'GET',
		url : "checkIfNotOpen.htm",
		data : {
			recordId : id,
			purpose : purpose
		},
		async : false,
		success : function(response) {
			var result = JSON.parse(response);
			if (result.returnValue == false) {
				open.result = false;
				open.userName = result.userName;
			}
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
		}
	});
	return open;
}
//to be moved to functions js .
function checkDateSimilar() {
	var startdate = document.getElementById("datepicker").value;
	var enddate = document.getElementById("datepicker0").value;

	if (startdate == enddate) {
		document.getElementById("followuptime").style.display = 'block';

		var hourvalue = new Date().getHours() + ':' + '00';
		document.getElementById("timesearchparam").value = hourvalue;
	} else {

		document.getElementById("followuptime").style.display = 'none';
	}
}

function isUserExstingORNew(mobileNo, leadDate) {
	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : "isUserExstingORNew.htm",
				data : {
					mobileNo : mobileNo,
					leadDate : leadDate
				},
				success : function(response) {
					var obj = JSON.parse(response);
					if (obj == 0) {
						document.getElementById("userStatus").innerHTML = 'NEW';
					} else if (obj == 1) {
						document.getElementById("userStatus").innerHTML = 'EXISTING';
					} else {
						document.getElementById("userStatus").innerHTML = 'NEW AVAILABLE';
					}
				},
				error : function(response) {
				}
			});
}
function DistributeToCorpoAdmin() {
	$.ajax({
		type : 'GET',
		url : 'getcorporateAdmin',
		dataType : 'JSON',
		success : function(data) {
			document.getElementById("dislistemp").value = data;
		},
		error : function(response) {
			console.log("error" + response);
		}
	});
}
function DistributeToEmplAdmin() {
	$.ajax({
		type : 'GET',
		url : 'getempanelmentAdmin',
		dataType : 'JSON',
		success : function(data) {
			document.getElementById("dislistemp").value = data;
		},
		error : function(response) {
			console.log("error" + response);
		}
	});
}
function DistributeToUaeCorpoAdmin() {
	$.ajax({
		type : 'GET',
		url : 'getuaecorporateAdmin',
		dataType : 'JSON',
		success : function(data) {
			document.getElementById("dislistemp").value = data;
		},
		error : function(response) {
			console.log("error" + response);
		}
	});
}

function productCheck() {
	var selectionproduct = document.getElementById('product').value;
	if (selectionproduct == "Medical Camp") {
		document.getElementById('subproduct').style.display = "block";
	} else {
		document.getElementById('subproduct').style.display = "none";
	}
}
document.addEventListener("DOMContentLoaded", function () {
    checkCitySelection(document.getElementById("city").value);
});

function checkCitySelection(selectedCity) {
    var cityDropdown = document.getElementById("city");
    
    if (selectedCity === "Other") {
        // Show the city dropdown list
        cityDropdown.style.display = "block";
    }
}
function showHistoryLead(link) {
	$('#myModal1').empty();
	$('#tblId').empty();
	var textval = $('#userStatus').html();
	if ((textval == "EXISTING") || (textval == "NEW AVAILABLE")) {
		document.getElementById('myModal1').style.display = "block";
		$("#showHisId").hide();
		var mobno = document.getElementById("contact_no").value;
		var email = "";
		var recordId = "";
		var viewContent = "";
		viewContent = '<div class="modal-dialog"  style="width:850px;">'
				+ '<div  class="modal-content">'
				+ '<div class="modal-header">'
				+ '<button type="button" id="btn_popup_id" class="close" data-dismiss="modal" aria-label="Close" onclick="clspopup()" ><span aria-hidden="true">&times;</span></button>'
				+ '<h4 class="modal-title">User Update Detail</h4>'
				+ '</div>'
				+ '<div class="modal-body block-overflow">'
				+ '<div class="col-md-12">'
				+ '<table id="tblId" class="tbl-responsive table table-responsive table-bordered">'
				+ '</table>' + '</div>' + '</div>' +

				'</div>' + '</div>';
		$('#myModal1').append(viewContent);
		$
				.ajax({
					type : 'GET',
					url : 'getHistory.htm',
					dataType : "JSON",
					data : {
						mobno : mobno,
						email : email,
						recordId : recordId
					},
					success : function(response) {
						testContent = '<table class="CSSTableGenerator table table-responsive table-bordered" align="center" width="100%">'
								+ '<tr>'
								+ '<td>Sr.No.</td>'
								+ '<td>Status</td>'
								+ '<td>Sub Status</td>'
								+ '<td>Follow Up Date</td>'
								+ '<td>Lead Date</td>'
								+ '<td>Source</td>'
								+ '<td>Client Name</td>'
								+ '<td>Contact No.</td>'
								+ '<td>Alternate no</td>'
								+ '<td>City</td>'
								+ '<td>Email</td>'
								+ '<td>Query</td>'
								+ '<td>Age</td>'
								+ '<td>Gender</td>'
								+ '<td>Caller Name</td>'
								+ '<td>Assigned Date</td>'
								+ '<td>Source Through</td>'
								+ '<td>Open/Close</td>'
								+ '<td>Closure Remark</td>'
								+ '<td>Distributed By</td>'
								+ '<td>Package Pitched</td>' + '</tr>';
						$('#tblId').append(testContent);
						var srno = 1;
						response.forEach(function(data) {
							if (data.status == undefined) {
								data.status = "N/A";
							}
							if (data.substatus == undefined) {
								data.substatus = "N/A";
							}
							if (data.followdate == undefined) {
								data.followdate = "N/A";
							}
							if (data.ldate == undefined) {
								data.ldate = "N/A";
							}
							if (data.source == undefined) {
								data.source = "N/A";
							}
							if (data.clientname == undefined) {
								data.clientname = "N/A";
							}
							if (data.contno == undefined) {
								data.contno = "N/A";
							}
							if (data.alternateno == undefined) {
								data.alternateno = "N/A";
							}
							if (data.city == undefined) {
								data.city = "N/A";
							}
							if (data.email == undefined) {
								data.email = "N/A";
							}
							if (data.query == undefined) {
								data.query = "N/A";
							}
							if (data.age == undefined) {
								data.age = "N/A";
							}
							if (data.gender == undefined) {
								data.gender = "N/A";
							}
							if (data.callername == undefined) {
								data.callername = "N/A";
							}
							if (data.assigndate == undefined) {
								data.assigndate = "N/A";
							}
							if (data.sourthrough == undefined) {
								data.sourthrough = "N/A";
							}
							if (data.openclosed == undefined) {
								data.openclosed = "N/A";
							}
							if (data.closure_remark == undefined) {
								data.closure_remark = "N/A";
							}
							if (data.distruby == undefined) {
								data.distruby = "N/A";
							}
							if (data.pkg_pitched == undefined) {
								data.pkg_pitched = "N/A";
							}
							testContent = '<tr><td>' + srno 
							        + '</td><td>'+ data.status 
									+ '</td><td>'+ data.substatus 
									+ '</td><td>'+ data.followdate 
									+ '</td><td>'+ data.ldate 
									+ '</td><td>' + data.source
									+ '</td><td>' + data.clientname
									+ '</td><td>' + data.contno
									+ '</td><td>'+ data.alternateno 
									+ '</td><td>'+ data.city 
									+ '</td><td>' + data.email
									+ '</td><td>' + data.query 
									+ '</td><td>' + data.age 
									+ '</td><td>' + data.gender
									+ '</td><td>' + data.callername
									+ '</td><td>' + data.assigndate
									+ '</td><td>' + data.sourthrough
									+ '</td><td>' + data.openclosed
									+ '</td><td>' + data.closure_remark
									+ '</td><td>' + data.distruby 
									+ '</td><td>'+ data.pkg_pitched + '</td></tr>'
									+ '</table>';
							$('#tblId').append(testContent);
							srno = srno + 1;
						});
					},
					error : function(response) {
						console.log("error" + response);
					}
				});
	}
}
function clspopup() {
	$('#myModal1').empty();
	$('#tblId').empty();

	document.getElementById('myModal1').style.display = 'none';
}
function showEmpanelmentList() {
	var status = document.getElementById("listsustatus").value;
	if (status != null) {
		if (status == 'Assign To Insurance') {
			document.getElementById('empanelmentEmpList').style.display = 'block';
		} else {
			document.getElementById('empanelmentEmpList').style.display = 'none';
		}
	}
}
function getsaledonecount(record_id) {
	$.ajax({
		type : 'GET',
		url : 'getsaledonecount',
		data : {
			record_id : record_id
		},
		dataType : 'JSON',
		success : function(data) {
			if (data == 0) {
				$("#SaleDoneAmt").show();
			}
		},
		error : function(response) {
			console.log("error" + response);
		}
	});
}
function getDataOfDashboard(datatableColumns, response) {
	groupBy = document.getElementById("groupBy").value;
	subgroupBy = document.getElementById("subgroupBy").value;
	if (groupBy.length === 0
			&& (groupBy == "UTM_SOURCE" || groupBy == "UTM_MEDIUM" || groupBy == "UTM_DEVICE")) {
		var headers = [ "Source Through", "Blank", "Invalid", "Valid", "Total",
				"Blank(%)", "Invalid(%)", "Valid(%)", "Sale Count",
				"Sale Count(%)", "Clicks", "Cost" ];
		var data = [ "sourth", "blank", "invalid", "valid", "total",
				"Blank_Percent", "Invalid_Percent", "Valid_Percent",
				"conversion", "SaleDone_Percent", "Clicks", "Cost" ];
	} else {
		if (subgroupBy === "UTM_GROUP") {
			var headers = [ "Source Through", "Campaign", "AD Group", "Blank",
					"Invalid", "Valid", "Total", "Blank(%)", "Invalid(%)",
					"Valid(%)", "Sale Count", "Sale Count(%)", "Clicks", "Cost" ];
			var data = [ "sourth", "groupBy", "utm_group", "blank", "invalid",
					"valid", "total", "Blank_Percent", "Invalid_Percent",
					"Valid_Percent", "conversion", "SaleDone_Percent",
					"Clicks", "Cost" ];

		} else if (subgroupBy === "UTM_TERM") {
			var headers = [ "Source Through", "Campaign", "Keywords", "Blank",
					"Invalid", "Valid", "Total", "Blank(%)", "Invalid(%)",
					"Valid(%)", "Sale Count", "Sale Count(%)", "Clicks", "Cost" ];
			var data = [ "sourth", "groupBy", "utm_group", "blank", "invalid",
					"valid", "total", "Blank_Percent", "Invalid_Percent",
					"Valid_Percent", "conversion", "SaleDone_Percent",
					"Clicks", "Cost" ];

		} else {
			var headers = [ "Source Through", groupBy, "Blank", "Invalid",
					"Valid", "Total", "Blank(%)", "Invalid(%)", "Valid(%)",
					"Sale Count", "Sale Count(%)", "Clicks", "Cost" ];
			var data = [ "sourth", "groupBy", "blank", "invalid", "valid",
					"total", "Blank_Percent", "Invalid_Percent",
					"Valid_Percent", "conversion", "SaleDone_Percent",
					"Clicks", "Cost" ];

		}
	}
	for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
		datatableColumns.push({
			"title" : headers[headerIndex],
			"data" : data[headerIndex]
		});
	}
	$('#tableContainer')
			.empty()
			.append(
					'<table id="exRowTable" class="table table-striped table-bordered responsive"></table>');

	var table = jQuery('#exRowTable').DataTable({

		"columnDefs" : [ {
			"data" : null,
			"defaultContent" : "N/A",
			"targets" : "_all"
		} ],
		paging : true,
		responsive : false,
		"autoWidth" : false,
		"scrollY" : 500,
		"scrollX" : true,
		"data" : response,
		"columns" : datatableColumns,
		"bSort" : true,
		"order" : [ [ 0, "desc" ] ],
		stateSave : false,
		//"aDataSort":null,
		"bDestroy" : true,
		"pageLength" : 100,
		"bProcessing" : true,
		"deferRender" : true
	});

}

function LoadReportdata(link) {
	var datatableColumns = [];
	var str = $("#dashvalidateform").serialize();
	$('#loadingImage').show();
	$.ajax({
		type : "GET",
		dataType : 'json',
		url : link,
		data : str,
		success : function(response) {
			$('#loadingImage').hide();
			getDataOfDashboard(datatableColumns, response);
		},
		error : function(response) {
			reloadIfSessionTimeout(response);
			$('#loadingImage').hide();
			showErrorText();
		}
	});
}

function remind() {
	var isNotifyEnabled = document.getElementById('reminder_count') == null ? false
			: true;

	if (isNotifyEnabled) {
		$.ajax({
			type : "GET",
			datatype : "json",
			url : context + "/receiveReminder",
			data : "startdate=" + remind_startdate + "&enddate="
					+ remind_enddate,
			success : function(response) {
				updateReminder(response);
			}
		});
	}
}

function updateReminder(obj) {
	if (obj != '0') {
		var unique_id = null;
		unique_id = jQuery.gritter
				.add({
					title : 'Reminder',
					text : 'Todays FollowUp : '
							+ obj
							+ ' <div class="notification-box" id="notificationbox_id" onclick="showReminderDetails()"> '
							+ '<span id= "reminder_count" class="reminder_count" >'
							+ obj + '</span>'
							+ '<div class="notification-bell"> '
							+ '<span class="bell-top"></span>'
							+ '<span class="bell-middle"></span>'
							+ '<span class="bell-bottom"></span>'
							+ '<span class="bell-rad"></span> ' + '</div> '
							+ '</div> ' + '</div>',
					class_name : 'growl-primary',
					sticky : true,
					time : '',
				});
		$.gritter.remove(unique_id - 1);
	}
}

function showReminderDetails() {
	$('#myModal2').empty();
	$('#tblId').empty();
	document.getElementById('myModal2').style.display = "block";
	var viewContent = "";
	viewContent = '<div class="modal-dialog"  style="width:850px;">'
			+ '<div  class="modal-content">'
			+ '<div class="modal-header">'
			+ '<button type="button" id="btn_popup_id" class="close" data-dismiss="modal" aria-label="Close" onclick="clspopup()" ><span aria-hidden="true">&times;</span></button>'
			+ '<h4 class="modal-title">Reminder</h4>'
			+ '</div>'
			+ '<div class="modal-body block-overflow">'
			+ '<div class="col-md-12">'
			+ '<table id="tblId" class="tbl-responsive table table-responsive table-bordered">'
			+ '</table>' + '</div>' + '</div>' + '</div>' + '</div>';
	$('#myModal2').append(viewContent);
	$
			.ajax({
				type : "GET",
				datatype : "json",
				url : context + "/receiveReminderData",
				data : "startdate=" + remind_startdate + "&enddate="
						+ remind_enddate,
				success : function(response) {
					testContent = '<table class="CSSTableGenerator table table-responsive table-bordered" align="center" width="100%">'
							+ '<tr>'
							+ '<td>UPDATE</td>'
							+ '<td>RECORD_ID</td>'
							+ '<td>CONTACTNO</td>'
							+ '<td>NAME</td>'
							+ '<td>STATUS</td>'
							+ '<td>SUBSTATUS</td>'
							+ '<td>FOLLOWUPDATE</td>' + '</tr>';
					$('#tblId').append(testContent);
					var obj = JSON.parse(response);
					for (var i = 0; i < obj.length; i++) {
						var UPDATE = obj[i].record_id;
						var RECORDID = obj[i].record_id;
						var CONTACTNO = obj[i].contno;
						var NAME = obj[i].clientname;
						var STATUS = obj[i].status;
						var SUBSTATUS = obj[i].substatus;
						var FOLLOWUPDATE = obj[i].followdate;
						testContent = '<tr><td><a><input type=radio name=checkbutton1 onclick="showUpdateFormPopUp('
								+ UPDATE
								+ ')"></a></td><td>'
								+ RECORDID
								+ '</td><td>'
								+ CONTACTNO
								+ '</td><td>'
								+ NAME
								+ '</td><td>'
								+ STATUS
								+ '</td><td>'
								+ SUBSTATUS
								+ '</td><td>'
								+ FOLLOWUPDATE
								+ '</td></tr>' + '</table>';
						$('#tblId').append(testContent);
					}
				},
				error : function(response) {
					console.log("error" + response);
				}
			});
}

function clspopup() {
	$('#myModal2').empty();
	$('#tblId').empty();
	document.getElementById('myModal2').style.display = 'none';
}

function showUpdateFormPopUp(UPDATE) {
	window
			.open(
					"updateForm.htm?Id=" + UPDATE,
					'newwindow',
					'width=1220, height=550,top=120,left=75,dialog=yes , scrollbars=yes,location=no,resizable=no,directories=no,titlebar=no,toolbar=no,status=no,menubar=no');
	clspopup();
}

function loadDataIntoTableChatbot(link) {
	var datatableColumns = [];
	var str = $("#validateform").serialize();
	$('#loadingImage').show();
	$
			.ajax({
				type : "GET",
				dataType : 'json',
				url : link,
				data : str,
				success : function(response) {
					var flag = 1;
					for (i in response) {
						flag = i;

						datatableColumns
								.push({
									"title" : "Update",
									"data" : null,
									"defaultContent" : '<input id=buttonUpdate type=radio name=checkbutton />'
								});
						datatableColumns
								.push({
									"title" : "Details",
									"data" : null,
									"defaultContent" : '<input id=buttonDetail type=radio name=buttonDetail />'
								});

						for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
							datatableColumns.push({
								"title" : headers[headerIndex],
								"data" : data[headerIndex]
							});
						}
						getDataChatbot(datatableColumns, response);
						break;
					}

					if (flag === 1)
						$('#tableContainer')
								.empty()
								.append(
										'<table id="exRowTable" class="table table-striped table-bordered responsive"><tr><td>No Records Found</td></tr></table>');
					$('#loadingImage').hide();
				},
				error : function(response) {
					reloadIfSessionTimeout(response);
					$('#loadingImage').hide();
					showErrorText();
				}
			});
}
$(document).on('click', '#buttonDetail', function(event) {

	event.stopImmediatePropagation();
	$("[name=" + $(this).prop('name') + "]").prop("checked", false);
	$(this).prop("checked", true);
	var ID = '';
	$('#exRowTable tbody tr input:checked').each(function(i, element) {
		var el = $(element);
		var sPageURL = window.location.pathname.substring(context.length + 1);
		var table = $('#exRowTable').DataTable();
		ID = el.parent().siblings(':eq(1)').html();
		showChatbotdetails(ID);
	});
	$(this).prop("checked", false);
});
function showChatbotdetails(ID) {
	$('#tblId').empty();
	$('#Modal_ChatbotDetails').empty();
	var viewContent = "";
	viewContent = '<div id="tblId">'
			+ '</div>'
			+ $
					.ajax({
						type : "GET",
						dataType : 'json',
						url : "getChatbotDetails.htm",
						data : {
							ID : ID
						},
						success : function(data) {
							var tableContent = '<div class="userquery" style="background-color: #fff; overflow-y: scroll;border: 1px solid #ccc;width: 50%;height: 600px"'
									+ 'box-shadow: 0 0 12px rgba(0, 0, 0, 0.75) !important;'
									+ 'margin: 3% auto 0;'
									+ 'margin-top: 3%;'
									+ 'height: 360px;'
									+ 'padding: 20px;'
									+ 'width: 60%;">'
									+ '<button type="button" class="close" data-dismiss="modal" aria-label="Close" onclick="closechotbotDetails();" ><span aria-hidden="true">&times;</span></button>'
									+ '<div class="col-md-12 text-center"><h2>Chatbot Details</h2><hr>'
									+ '</div>'
									+ '<form class="basic-grey" id="chatbotpopup" name= "chatbotpopup">'
									+ '<div class="col-md-12" >'
									+ '<div class="fieldgroup">'
									+ '<label> <span>RECORD_ID :</span> <input type="text"'
									+ 'placeholder="RECORD_ID" name="RECORD_ID" id="RECORD_ID"'
									+ 'readonly="readonly">'
									+ '</label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label> <span>Name :</span> <input type="text"'
									+ 'placeholder="Name" name="name" id="name"'
									+ 'readonly="readonly">'
									+ '</label>'
									+ '	</div>'
									+ '<div class="fieldgroup">'
									+ '<label> <span>Age :</span> <input type="text"'
									+ 'placeholder="Age" name="ageval" id="ageval"'
									+ 'readonly="readonly">'
									+ '</label>'
									+ '	</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Checkup City :</span> <input type="text"'
									+ 'placeholder="Checkup City" name="checkup_city" id="checkup_city"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Medical History :</span> <input type="text"'
									+ 'placeholder="Medical History" name="medical_history" id="medical_history"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Family History :</span> <input type="text"'
									+ 'placeholder="family_history" name="family_history" id="family_history"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Package Selected :</span> <input type="text"'
									+ 'placeholder="Package Selected" name="package_selected" id="package_selected"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label> <span>Height :</span> <input type="text"'
									+ 'placeholder="Height" name="height" id="height"'
									+ 'readonly="readonly">'
									+ '</label>'
									+ '	</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Weight</span> <input type="text" placeholder="Weight" name="weight" id="weight"readonly="readonly">'
									+ ' </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>BMI :</span><input type="text"'
									+ 'placeholder="BMI" name="bmi" id="bmi"'
									+ 'readonly="readonly"></label>'
									+ '</div>'

									+ '<div class="fieldgroup">'
									+ '<label><span>Drinking :</span> <input type="text"'
									+ 'placeholder="Drinking" name="DRINKING" id="DRINKING"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Exercise :</span> <input type="text"'
									+ 'placeholder="Exercise" name="EXERCISE" id="EXERCISE"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Smoking :</span> <input type="text"'
									+ 'placeholder="Smoking" name="SMOKING" id="SMOKING"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Contact No :</span> <input type="text"'
									+ 'placeholder="Contact No" name="CONTACT_NO" id="CONTACT_NO"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>City :</span> <input type="text"'
									+ 'placeholder="City" name="CITY" id="CITY"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Email Id :</span> <input type="text"'
									+ 'placeholder="Email Id" name="EMAIL_ID" id="EMAIL_ID"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Gender :</span> <input type="text"'
									+ 'placeholder="Gender" name="GENDER" id="GENDER"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>IP :</span> <input type="text"'
									+ 'placeholder="IP" name="IP" id="IP"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Medical Condition :</span> <input type="text"'
									+ 'placeholder="Medical Condition" name="MEDICAL_CONDITION" id="MEDICAL_CONDITION"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Whatsapp No :</span> <input type="text"'
									+ 'placeholder="Whatsapp No" name="WHAT_CONTACT_NO" id="WHAT_CONTACT_NO"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>MLM Status :</span> <input type="text"'
									+ 'placeholder="MLM Status" name="MLM_STATUS" id="MLM_STATUS"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'
									+ '<div class="fieldgroup">'
									+ '<label><span>Package For :</span> <input type="text"'
									+ 'placeholder="Package For" name="PACKAGE_FOR" id="PACKAGE_FOR"'
									+ 'readonly="readonly"> </label>'
									+ '</div>'

									+ '</div>' + '</form>' + '</div>'
							$('#tblId').append(tableContent)
							var chtbotdata = data.toString().split(',');
							for (var i = 0; i < chtbotdata.length; i++) {
								document.getElementById("RECORD_ID").value = chtbotdata[0];
								document.getElementById("name").value = chtbotdata[1];
								document.getElementById("ageval").value = chtbotdata[2];
								document.getElementById("checkup_city").value = chtbotdata[3];
								document.getElementById("medical_history").value = chtbotdata[4];
								document.getElementById("family_history").value = chtbotdata[5];
								document.getElementById("package_selected").value = chtbotdata[6];
								document.getElementById("height").value = chtbotdata[7];
								document.getElementById("weight").value = chtbotdata[8];
								document.getElementById("bmi").value = chtbotdata[9];
								document.getElementById("DRINKING").value = chtbotdata[10];
								document.getElementById("EXERCISE").value = chtbotdata[11];
								document.getElementById("SMOKING").value = chtbotdata[12];
								document.getElementById("CONTACT_NO").value = chtbotdata[13];
								document.getElementById("CITY").value = chtbotdata[14];
								document.getElementById("EMAIL_ID").value = chtbotdata[15];
								document.getElementById("GENDER").value = chtbotdata[16];
								document.getElementById("IP").value = chtbotdata[17];
								document.getElementById("MEDICAL_CONDITION").value = chtbotdata[18];
								document.getElementById("WHAT_CONTACT_NO").value = chtbotdata[19];
								document.getElementById("MLM_STATUS").value = chtbotdata[20];
								document.getElementById("PACKAGE_FOR").value = chtbotdata[21];

							}
						},

						error : function(response) {
						}
					});
	document.getElementById("Modal_ChatbotDetails").style.display = "block";
	$('#Modal_ChatbotDetails').append(viewContent);

}
function closechotbotDetails() {
	$("#Modal_ChatbotDetails").hide();
	document.getElementById("Modal_ChatbotDetails").style.display = "none";
}