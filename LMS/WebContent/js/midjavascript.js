$(document).ready(function() {

	$("#mmidForm").validate({

		rules : {

			beneficiary_name : "required",
			ben_contact_no : {
				required : true,
				number : true,
				maxlength : 15
			},
			ben_email : {
				required : true,
				email : true
			},
			cityname : "required",
			centrename : "required",
			appt_date : "required",
			dateOfBirth : "required",
			address :"required",
		},
		messages : {
			beneficiary_name : "Please First name",
			ben_contact_no : {
				number : 'Please enter valid Cell No.',
				minlength : 'Please enter valid Cell No.',
			},
			ben_email : "Please Enter valid email address",
			cityname : "Please select City name",
			centrename : "Please select Center name",
			appt_date : "Please select Appointment Date",
			dateOfBirth : "Please select Date of Birth",
			address : "Please Enter Address",
		},

		submitHandler : function(form) {

			generateApptNo();

		}
	});
});

function callbeneficiaryform() {

	checkidexist();
}

var validobj;
var benfjson;
var getmid;
var apptnum;
var paramidvalue;
function checkidexist() {

	paramidvalue = paramid;

	 $.ajax({
				url : "validateTransaction",
				data : {
					"recordid" : paramidvalue
				},
				timeout: 120000,
				type : "POST",
				beforeSend : function() {

					$.blockUI({
								message : '<h3><img src="./images/loading2.gif" /></h3>'
							});
				},
				success : function(jObject) {
					if (jObject.showBenf == true) {
						displayApointmentDetailsTable(jObject.benf);
						$('#updateformdiv').hide();
						$('#bendetails').show();
						
					} else if (jObject.success == false) {
											
						alert(jObject.errormsg);
											
					} else {
						$('#mmiddiv').show();
						$('#updateformdiv').hide();

						validobj = jObject.centres;
						benfjson = jObject.benf;
						getmid = jObject.mmid;
						document.getElementById("trackid").value = jObject.trackid;
						document.getElementById("member_id").value = getmid;
						document.getElementById("productname").value = jObject.productnametesthdfc;

						document.getElementById("product_code").value = jObject.procodeindus;

						for ( var key in validobj) {

							console.log("City1: " + key + "; ");

							$("#cityname").append(
									"<option value='" + key + "'>" + key
											+ "</option>");
						}
					}
				},
				error : function() {
					alert("Member ID service could not be reached.");
				},
				cache : false,
				dataType : "json",
				complete : function() {

					$.unblockUI();
				},
			})
}

var varobj;
function onCityChange() {

	var city = document.getElementById("cityname").value;

	console.log("object print : " + validobj);

	document.getElementById("centrename").innerHTML = '';
	document.getElementById("appt_date").innerHTML = '';

	if (validobj) {

		for ( var key1 in validobj) {

			console.log("CityNam: " + key1 + "; ");

			//	$("#city").append("<option value='"+key+"'>"+key+"</option>");

			var varobj = JSON.parse(JSON.stringify(validobj[key1]));

			// console.log("obj print: "+ varobj +" na : "+varobj.centreNumber );

			console.log("print: " + varobj + "; ");

			for ( var data1 in validobj[key1]) {

				if (city == key1) {

					if (data1 == 0) {

						document.getElementById("centre_code").value = varobj[data1].centreNumber;
					}

					$("#centrename").append(
							"<option value='" + varobj[data1].centreName + "'>"
									+ varobj[data1].centreName + "</option>");

					console.log("number " + varobj[data1].centreNumber);				
					
					var arratdates = varobj[data1].appointmentsList;					
					var uniquedate = [];
					
					for(var i = 0;i <= arratdates.length - 1 ;i++){
						if(arratdates[i] != arratdates[i+1]){
							uniquedate.push(arratdates[i]);
						}						
					}					

					var centercode = document.getElementById("centre_code").value;

					if (varobj[data1].centreNumber == centercode) {		

						for ( var listapt in uniquedate) {
							
							$("#appt_date").append(
											"<option value='"
													+ uniquedate[listapt]
													+ "'>"
													+ uniquedate[listapt]
													+ "</option>");
						}
					}
				}
			}
		}
	}
}

function getAppList() {

	for ( var key1 in validobj) {

		var varobj = JSON.parse(JSON.stringify(validobj[key1]));

		for ( var data1 in validobj[key1]) {

			var centername = document.getElementById("centrename").value;

			console.log("centername  : " + varobj[data1].centreName
					+ "center code  : " + varobj[data1].centreNumber);

			if (varobj[data1].centreName == centername) {

				document.getElementById("centre_code").value = varobj[data1].centreNumber;
			}
		}
	}

	if (validobj) {

		var center = document.getElementById("centre_code").value;

		console.log("object print : " + validobj);

		console.log("object print code : " + center);

		document.getElementById("appt_date").innerHTML = '';

		for ( var key1 in validobj) {

			console.log("CityNam: " + key1 + "; ");

			var varobj = JSON.parse(JSON.stringify(validobj[key1]));

			console.log("print: " + varobj + "; ");

			for ( var data1 in validobj[key1]) {

				if (varobj[data1].centreNumber == center) {

					for ( var listapt in varobj[data1].appointmentsList) {

						console.log("Appt list : "
								+ varobj[data1].appointmentsList);
						$("#appt_date").append(
										"<option value='"
												+ varobj[data1].appointmentsList[listapt]
												+ "'>"
												+ varobj[data1].appointmentsList[listapt]
												+ "</option>");
					}
				}
			}
		}
	}
}

function getSelf() {

	if (benfjson) {

		if ($("#checkself").is(":checked")) {

			document.getElementById("firstname").value = benfjson.name;
			document.getElementById("ben_email").value = benfjson.email;
			document.getElementById("ben_contact_no").value = benfjson.mobno;

		} else {

			document.getElementById("firstname").value = "";
			document.getElementById("ben_email").value = "";
			document.getElementById("ben_contact_no").value = "";
		}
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

function generateApptNo() {

	var validated = false;
	var form = $('#mmidForm');
	$.ajax({
		url : "SetAppointmentDetails",
		type : "POST",
		async : true,
		timeout : 120000,
		data : form.serialize(),
		beforeSend : function() {

			$.blockUI({
				message : '<h3><img src="./images/loading2.gif" /></h3>'
			});
		},
		success : function(jSonres) {
			if (jSonres.success == false) {
				
				alert(jSonres.errorMsg);
									
			} else if(jSonres.success == true) {
				displayApointmentDetailsTable(jSonres.benf);
				$('#updateformdiv').hide();
				$('#bendetails').show();
				$('#mmiddiv').hide();
				if(!jSonres.mailStatus) {
					alert(jSonres.errorMsg);
				}
					
			}
		},
		error : function() {
			alert("In error inserting data to Appt");
			return false;
		},
		cache : false,
		dataType : "json",
		complete : function() {
			$.unblockUI();
		},
	});
}

function show_ApptConf() {

	$("#appt_conf").fadeIn("slow");
	$("#sbmt").fadeOut();
}

function displayApointmentDetailsTable(data) {
	jQuery('#benDetailTable').DataTable({
		responsive : true,
		"scrollY" : "150px",
		"scrollX" : "100%",
		"autoWidth": false,
		scrollCollapse : true,
		"data" : data,
		"columns" : [ {
			"title" : "Record ID","width": '41px',
			"data" : "rec_id"
		}, {
			"title" : "Member ID","width": '47px',
			"data" : "member_id"
		}, {
			"title" : "Beneficiary Name","width": '64px',
			"data" : "beneficiary_name"
		}, {
			"title" : "Gender","width": '41px',
			"data" : "gender"
		}, {
			"title" : "DOB","width": '38px',
			"data" : "dateOfBirth"
		}, {
			"title" : "Beneficiary Contact No.","width": '64px',
			"data" : "ben_contact_no"
		}, {
			"title" : "Beneficiary email","width": '131px',
			"data" : "ben_email"
		}, {
			"title" : "Appointment Number","width": '72px',
			"data" : "appt_number"
		}, {
			"title" : "Appointment Date","width": '72px',
			"data" : "appt_date"
		}, {
			"title" : "Product Code","width": '45px',
			"data" : "product_code"
		}, {
			"title" : "Product Name","width": '45px',
			"data" : "productname"
		}, {
			"title" : "Center Name","width": '74px',
			"data" : "centrename"
		}, {
			"title" : "City","width": '63px',
			"data" : "cityname"
		}, {
			"title" : "Age","width": '22px',
			"data" : "age"
		}, {
			"title" : "Processed Date","width": '62px',
			"data" : "processed_date"
		}, {
			"title" : "Track ID","width": '193px',
			"data" : "trackid"
		},{
			"title" : "Address","width": '48px',
			"data" : "address"
		}, ],
		order : [ [ 0, 'asc' ] ],
		stateSave : false,
		bFilter : false,
		iDisplayLength : 5,
		language : {
			"decimal" : ",",
			"thousands" : ".",
			"lengthMenu" : "",
			"zeroRecords" : "Nothing found - sorry",
			"info" : "",
			"infoEmpty" : "No records available",
			"infoFiltered" : "(filtered from _MAX_ total records)"
		},
		destroy : "true"
	});
}

function hideApointmentDetailsTable() 
{
	$('#bendetails').hide();
	$('#updateformdiv').show();
}

function displayFollowUpForm() 
{
	document.getElementById("mmidForm").reset();
	$('#cityname').empty(); 
	$('#cityname').append('<option value="">Select City</option>');
	$('#centrename').empty(); 
	$('#centrename').append('<option value="">Select Center Near You</option>');
	$('#appt_date').empty(); 
	$('#appt_date').append('<option value="">Select Appointment Date</option>');
	$('#mmiddiv').hide();
	$('#updateformdiv').show();
}