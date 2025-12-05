<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      
     var headers = ["Seminar Id","Sem SubCity","Sub City","City","Sem Date","State","Sem Time","Topic","Venue"];
     var data    = ["Sm_Seminar_Id","Sm_Subcity","Subcity","City","Sm_Date","State","Sm_Time","Seminar_Type","Sm_Venue"];
     var headersChild = ["Training Id","Sem SubCity","Sub City","City","State","Sem Date","Sem Time From","Sem Time To","Inchange Member","Training Topic ","Venue"];
	 var dataChild    = ["Sm_Training_Id","Sm_Subcity","Subcity","City","State","Sm_Date","Sm_Time_From","Sm_Time_To","Incharge_Member","Training_Topic","Sm_Venue"];
      
      function valueChanged(n) 
      {
        var seminor = document.getElementById('seminor');
        var training = document.getElementById('training');
       if(n === 0){  
    	   seminor.checked = true;  
    	   training.checked = false;
    	   getSeminarStateList();
       }
       else {   
    	   seminor.checked = false;  
    	   training.checked = true;
    	   getTrainingStateList();
       }
      }
      function getSeminarStateList()
      {
    	  $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 		     url: "getSeminarStateList.htm",
 		     success: function(response)
 		     {
 		    	  var str = "";
 		    	
 			    	for(var i = 0; i<response.length; i++){
 			    		if(i=='0'){
 			    			 str = str + "<option value='Select State'> Select State </option>" ;
 			    		
 			    		}
 			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
 			    	}
 			    	$('#State').html(str); 
 			 },
 		     error: function(response)
 		     {
 		     }
 	 });	  
      }
      function getTrainingStateList(){
    	  $.ajax({
  			 type: "GET",
  			 dataType: 'json',
  		     url: "getTrainingStateList.htm",
  		     success: function(response)
  		     {
  		    	  var str = "";
  			    	for(var i = 0; i<response.length; i++){
  			    		if(i=='0'){
  			    		str = str + "<option value='" + response[0] + "'> Select State </option>" ;
  			    		}
  			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
  			    	}
  			    	$('#State').html(str); 
  			 },
  		     error: function(response)
  		     {
  		     }
  	 });	    
      }
      
      function searchClick()
      {
          if(document.getElementById('seminor').checked) {
        	  getSeminarList(); 
          }
          else{
        	  getTrainingList(); 
          }
      }
      function getSeminarList()
      {
    	  var datatableColumns = [];
    	  var e = document.getElementById("State");
    	  var State = e.options[e.selectedIndex].value;
    	  var c = document.getElementById("City");
    	  var City = c.options[c.selectedIndex].value;
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 			 url : 'getSeminarList.htm',
 			  data: { State: State , City: City },
 		     success: function(response)
 		     {
 		        var flag = 1;
	            for (i in response) {
	                flag = i;
	                for (var headerIndex = 0; headerIndex < headers.length; headerIndex++) {
	                    datatableColumns.push({
	                        "title": headers[headerIndex],
	                        "data": data[headerIndex]
	                    });
	                }
	                getSemDatatable(datatableColumns, response);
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
    
      function getTrainingList()
      {
    	  var datatableColumns = [];
    	  var e = document.getElementById("State");
    	  var State = e.options[e.selectedIndex].value;
    	  var c = document.getElementById("City");
    	  var City = c.options[c.selectedIndex].value;
    	 $.ajax({
 			 type: "GET",
 			 dataType: 'json',
 			 url : 'getTrainingList.htm',
 			  data: { State: State , City: City },
 		     success: function(response)
 		     {
 		        var flag = 1;
	            for (i in response) {
	                flag = i;
	                for(var headerIndex = 0 ; headerIndex < headersChild.length; headerIndex++)
		            {
		                datatableColumns.push({"title": headersChild[headerIndex], "data": dataChild[headerIndex]});
		            }
	                getTrainingDatatable(datatableColumns, response);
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
      
      function changeCity()
      {
    	  if(document.getElementById('seminor').checked) {
    		 getSemStateToCity();
    		}else if(document.getElementById('training').checked) {
    			 getTrainStateToCity();
    		}
      }	  
    	 function  getSemStateToCity()
    	 {
    	  var e = document.getElementById("State");
    	  var State = e.options[e.selectedIndex].value;
    	    $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getSeminarStateToCityList.htm",
		     data: { State: State},
		     success: function(response)
		     {
		    	  var str = "";
			    	for(var i = 0; i<response.length; i++){
			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
			    	}
			    	$('#City').html(str); 
			 },
		     error: function(response)
		     {
		     }
	       });  
        }
    	 function  getTrainStateToCity()
    	 {
    	  var e = document.getElementById("State");
    	  var State = e.options[e.selectedIndex].value;
    	    $.ajax({
			 type: "GET",
			 dataType: 'json',
		     url: "getTrainingStateToCityList.htm",
		     data: { State: State},
		     success: function(response)
		     {
		    	  var str = "";
			    	for(var i = 0; i<response.length; i++){
			    		str = str + "<option value='" + response[i] + "'>" + response[i] + "</option>" ;
			    	}
			    	$('#City').html(str); 
			 },
		     error: function(response)
		     {
		     }
	       });  
        }
      
    </script>
<style>
.error {
	color: red; /* red */
}
/* .valid {
    		color:#009900;
		} */
.multiselect {
	width: 200px;
}

.selectBox {
	position: relative;
}

.selectBox select {
	width: 100%;
	font-weight: bold;
}

.overSelect {
	position: absolute;
	left: 0;
	right: 0;
	top: 0;
	bottom: 0;
}

.CSSTableGenerator table tbody {
	border-collapse: collapse;
	border-spacing: 0;
	width: 100%;
	height: 100%;
	margin: 0px;
	padding: 0px;
}

.CSSTableGenerator tr:last-child td:last-child {
	-moz-border-radius-bottomright: 0px;
	-webkit-border-bottom-right-radius: 0px;
	border-bottom-right-radius: 0px;
}

.CSSTableGenerator table tbody  tr:first-child td:first-child {
	-moz-border-radius-topleft: 0px;
	-webkit-border-top-left-radius: 0px;
	border-top-left-radius: 0px;
}

.CSSTableGenerator table tbody  tr:first-child td:last-child {
	-moz-border-radius-topright: 0px;
	-webkit-border-top-right-radius: 0px;
	border-top-right-radius: 0px;
}

.CSSTableGenerator tr:last-child td:first-child {
	-moz-border-radius-bottomleft: 0px;
	-webkit-border-bottom-left-radius: 0px;
	border-bottom-left-radius: 0px;
}

.CSSTableGenerator tr:hover td {
	
}

.CSSTableGenerator tr:nth-child(odd) {
	background-color: #f4f4f4;
}

.CSSTableGenerator tr:nth-child(even) {
	background-color: #c2dee9;
}

.CSSTableGenerator td {
	vertical-align: middle;
	width: 200px;
	border: 1px solid #ccc;
	border-width: 0px 1px 1px 0px;
	text-align: center;
	padding: 7px;
	font-size: 13px;
	font-weight: normal;
	color: #363636;
}

.CSSTableGenerator tr:last-child td {
	border-width: 0px 1px 0px 0px;
}

.CSSTableGenerator tr td:last-child {
	border-width: 0px 0px 1px 0px;
}

.CSSTableGenerator tr:last-child td:last-child {
	border-width: 0px 0px 0px 0px;
}

.CSSTableGenerator tr:first-child td {
	background: -o-linear-gradient(bottom, #089de3 5%, #089de3 100%);
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0.05, #089de3
		), color-stop(1, #089de3));
	background: -moz-linear-gradient(center top, #089de3 5%, #089de3 100%);
	filter: progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3",
		endColorstr="#089de3");
	background: -o-linear-gradient(top, #089de3, 089de3);
	background-color: #089de3;
	border: 0px solid #ccc;
	text-align: center;
	border-width: 0px 0px 1px 1px;
	font-size: 14px;
	font-weight: bold;
	color: #ffffff;
}

.CSSTableGenerator tr:first-child:hover td {
	background: -o-linear-gradient(bottom, #089de3 5%, #089de3 100%);
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0.05, #089de3
		), color-stop(1, #089de3));
	background: -moz-linear-gradient(center top, #089de3 5%, #089de3 100%);
	filter: progid:DXImageTransform.Microsoft.gradient(startColorstr="#089de3",
		endColorstr="#089de3");
	background: -o-linear-gradient(top, #089de3, 089de3);
	background-color: #089de3;
}

.CSSTableGenerator tr:first-child td:first-child {
	border-width: 0px 0px 1px 0px;
	text-align: center !important;
}

.CSSTableGenerator tr:first-child td:last-child {
	border-width: 0px 0px 1px 1px;
}

#checkboxes {
	display: none;
	border: 1px #dadada solid;
	position: absolute;
	width: 250px;
	height: 108px;
	overflow-y: scroll;
	padding: 5px 8px;
}

#checkboxes input[type=checkbox] {
	width: 15px;
	height: 15px;
	margin-right: 3px;
	margin-top: 0px;
}

#checkboxes label {
	display: block;
}

#checkboxes label:hover, #checkboxes input[type=checkbox]:hover {
	background: transperent !important
}

div#myModalSeminar .modal-body, div#myModalTraining .modal-body {
	overflow: scroll;
	max-height:500px;
}

div#myModalSeminar, #myModalTraining {
	background: rgba(0, 0, 0, .6);
}

div#myModalSeminar .modal-dialog, #myModalTraining .modal-dialog {
	width: 68%;
	margin: 50px auto;
}
</style>
<h4 class="pageHeader">Seminar Training Dashboard</h4>
<form id="masterForm" method="GET" action="./exporthistory.xls">
	<div class="mainpanel">
		<div class="pageheader" id="pageheader2" style="height: 370px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						<div class="input-group">
							<label>Please Specify :</label>&nbsp; &nbsp; &nbsp;<input
								type="radio" id="seminor" name="seminor" value="Seminor"
								onchange="valueChanged(0)">&nbsp;&nbsp; <label>Seminar
							</label> &nbsp;<input type="radio" id="training" name="training"
								value="Training" onchange="valueChanged(1)"> &nbsp;<label>Training
							</label>

						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						State
						<div class="input-group">
							<select class="form-control" name="State" id="State"
								onchange="changeCity();">
								<option value="Select State">Select State</option>
								<c:forEach items="${StateList}" var="StateStatus">
									<option value="${State}">${State}</option>
									<option value="${State}">${State}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						City
						<div class="input-group">
							<select class="form-control" name="City" id="City">
								<option value="Select City">Select City</option>
								<c:forEach items="${cityList}" var="CityStatus">
									<option value="${City}">${City}</option>
								</c:forEach>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						<div class="input-group">
							<input type="hidden" placeholder="childStatus" name="childStatus"
								id="childStatus"> <input style="margin-left: 13px;"
								type="button" class="btn btn-primary" id="semListId"
								onclick="searchClick();" value="Search">&nbsp;
						</div>
					</div>


				</div>
			</div>
		</div>
	</div>
	<!-- pageheader3 -->
	<input type="hidden" name="recordID" id="recordID">
</form>
<img id="loadingImage"
	style="position: fixed; top: 50%; left: 50%; display: none;"
	src="../images/loading2.gif">

<div class="contentpanel"
	style="margin-left: 233px; margin-top: -200px;">
	<div id="tableContainer" class="panel panel-primary-head">
		<!-- panel-heading -->
		<table id="exRowTable"
			class="table table-striped table-bordered responsive"></table>
	</div>
	<!-- panel -->
</div>
<!-- contentpanel -->
<div id="myModalSeminar" class="modal" role="dialog" data-toggle="modal"
	data-backdrop="static" data-keyboard="false"></div>
<div id="myModalTraining" class="modal" role="dialog"
	data-toggle="modal" data-backdrop="static" data-keyboard="false"></div>

