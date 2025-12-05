var version_type=null;
function GenerateBulkSet() {
	alert("call come");
	var str = $("#geneticsreportsbulkprocessing").serialize();
	$.ajax({
		type: 'GET',
		url: 'GenerateBulkSet',
		data: str,
		async: false,
		cache: false,
		success: function (data) {
			var response = jQuery.parseJSON(data);
			alert(response.length);
			var count =0;
			for (var i in response) {
				
				//genartePdfOfGenetice(response[i].BARCODE,response[i].NAME,"notprintable","v2");
				$.ajax({
					type: 'GET',
					url: 'getGneticsPdfReport',
					data: {
						barcodeno: response[i].BARCODE,
						language:response[i].STATUS,
						reportpurpose:"notprintable",
						version_type:"v2"
					},
					async: false,
					cache: false,
					success: function (data) {
						count= count+1;
						
					},
					error: function (response) {
						$('#loadingImage').hide();
						alert("Kindly Check your barcode");
					}
				});
				
				if(count==response.length){
					alert('well done dear step 1');
					for (var i in response) {
						alert(response[i].BARCODE);
						$.ajax({
							type: 'GET',
							url: 'sharePdfReportToHRA',
							data: {
								filename:"D://" + response[i].BARCODE +"_"+ response[i].NAME + ".Pdf",
								version_type:"v2"
							},
							async: false,
							cache: false,
							success: function (data) {
								if (data == "Sucess") {
									alert("File transfer sucessully");
									$.ajax({
										type: 'GET',
										url: 'ReportApproved',
										data: {
											barcodeno: response[i].BARCODE,
											status: "Approved",
											comment: "Bulk Proceed",
											language: response[i].STATUS,
											version_type:"v2"
										},
										async: false,
										cache: false,
										success: function (data) {
										
											alert("data done"+ data);
								
										},
										error: function (response) {
											alert("SavePDFToHRA went wrong" + response);

										}
									});
								}
							},
							error: function (response) {
							}
						});

					}
				}

			}
			
			
		},
		error: function (response) {
			alert("failure");
		}
	});

}

function SetPermission() {
	alert("stay happy and healthy" +version_type);
	var str = $("#geneticsreportsbulkprocessing").serialize();
	
	$.ajax({
		type: 'GET',
		url: 'SetbulkPermission',
		data:str,
		async: false,
		cache: false,
		success: function (data) {
			if(data==="Sucess"){
				alert("Batch get approved");
			}else{
				alert("Cordinate with Software administartive");
			}
			
		},
		error: function (response) {
			alert("Cordinate with Software administartive");
		}
	});
}
function checkVersion(value) {
	var ver_value=value.value;
	version_type=ver_value;
		 
	
	};