<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%= context%>/js/master.js"></script>
<script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","Video URL","Video Date","Video Speaker","Video Title","Enabled","Current Level"];
     var data    = ["Video_Id","Video_Url","Video_Date","Video_Speaker","video_Title","Enabled","Curr_Level"];
      $(document).ready(function() {
    	  $("#Video_Date").datepicker({
       	      dateFormat: 'dd-mm-yy',
       	      maxDate: 0,
       	      onSelect: function(datetext)
       	      {
       	    	  $('#Video_Date').val(datetext);
       	      }
       	   }).datepicker('setDate', new Date());
    	  $("#masterForm").validate({
	  			rules: {
	  				 errorClass: "error",
	  					Video_Url : {
	    					 required: true,
	    					 minlength : 3,
		    			     maxlength :150,
	    					
	    			    },
	    			    Video_Speaker : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    			    },
	    			    video_Title : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    				}
	    			},
	    			messages: {
	    				Video_Url: "Please Enter Video Url Name",
	    				Video_Speaker: "Please Enter Video Speaker Name",
	    				video_Title: "Please Enter Video Title Name"
	    			}
    	      });
    	 loadDataIntoMasterTable('getAllVideoConsoleList','videoConsoleMaster');
   });
      var expanded = false;

      function showCheckboxes() {
        var checkboxes = document.getElementById("checkboxes");
       
        if (!expanded) {
          checkboxes.style.display = "block";
          expanded = true;
        } else {
          checkboxes.style.display = "none";
          expanded = false;
        }
      }
      function testFun()
      {
       	  var checkboxValues = [];
    	  $('input[name=locationthemes]:checked').map(function() {
    	              checkboxValues.push($(this).val());
    	  });
    	  if(checkboxValues[0]=='0')
    		  {
    		  document.getElementById("Curr_Level").value = checkboxValues[0];
    		  }
    	  else{
    		  document.getElementById("Curr_Level").value = checkboxValues;
    	  }
      }
      function selectAll(source) {
  		checkboxes = document.getElementsByName('locationthemes');
  		for(var i in checkboxes)
  			checkboxes[i].checked = source.checked;
  		 document.getElementById("one").disabled = false;
		 document.getElementById("two").disabled = false;
		 document.getElementById("three").disabled = false;
		 document.getElementById("four").disabled = false;
		 document.getElementById("five").disabled = false;
		 document.getElementById("six").disabled = false;
		 document.getElementById("seven").disabled = false;
		 document.getElementById("eight").disabled = false;
		 document.getElementById("nine").disabled = false;
		 document.getElementById("ten").disabled = false;
		 document.getElementById("eleven").disabled = false;
		 document.getElementById("tweleve").disabled = false;
		 document.getElementById("thirteen").disabled = false;
  	}
      
      function ckChange(ckType){
  		  var ckName = document.getElementsByName(ckType.name);
   		  var checked = document.getElementById(ckType.id);
       if (checked.checked) {
          for(var i=0; i < ckName.length; i++){
          if(!ckName[i].checked){
              ckName[i].disabled = true;
          }else{
              ckName[i].disabled = false;
          }
      } 
    }
    else {
      for(var i=0; i < ckName.length; i++){
        ckName[i].disabled = false;
      } 
    }    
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
</style>
<h4 class="pageHeader">Video Console</h4>
<form id="masterForm" method="GET" action="./exporthistory.xls">
	<div class="mainpanel">
		<div class="pageheader" id="pageheader2" style="height: 370px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						URL
						<div class="input-group">
							<input id="Video_Url" type="text" class="form-control"
								placeholder="Enter URL" name="Video_Url" /> <span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Speaker
						<div class="input-group">
							<input id="Video_Speaker" type="text" class="form-control"
								placeholder="Enter Speaker" name="Video_Speaker" /> <span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="Video_Date" name="Video_Date" readonly="readonly" /> <span
								class="input-group-addon datepicker1"><a href="#"
								onclick="$('#videoConsole_Date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Level
						<div class="selectBox" onclick="showCheckboxes()">
							<select class="form-control">
								<option>Select an option</option>
							</select>
							<div class="overSelect"></div>
						</div>
						<div id="checkboxes" onclick="testFun()">
							<label for="all"> <input type="checkbox"
								name="locationthemes" id="all" value="0"
								onClick="selectAll(this)" />All
							</label> <label for="one"> <input type="checkbox"
								name="locationthemes" id="one" value="1"
								onClick="ckChange(this)" />1
							</label> <label for="two"> <input type="checkbox"
								name="locationthemes" id="two" value="2"
								onClick="ckChange(this)" />2
							</label> <label for="three"> <input type="checkbox"
								name="locationthemes" id="three" value="3"
								onClick="ckChange(this)" />3
							</label> <label for="four"> <input type="checkbox"
								name="locationthemes" id="four" value="4"
								onClick="ckChange(this)" />4
							</label> <label for="five"> <input type="checkbox"
								name="locationthemes" id="five" value="5"
								onClick="ckChange(this)" />5
							</label> <label for="six"> <input type="checkbox"
								name="locationthemes" id="six" value="6"
								onClick="ckChange(this)" />6
							</label> <label for="seven"> <input type="checkbox"
								name="locationthemes" id="seven" value="7"
								onClick="ckChange(this)" />7
							</label> <label for="eight"> <input type="checkbox"
								name="locationthemes" id="eight" value="8"
								onClick="ckChange(this)" />8
							</label> <label for="nine"> <input type="checkbox"
								name="locationthemes" id="nine" value="9"
								onClick="ckChange(this)" />9
							</label> <label for="ten"> <input type="checkbox"
								name="locationthemes" id="ten" value="10"
								onClick="ckChange(this)" />10
							</label> <label for="eleven"> <input type="checkbox"
								name="locationthemes" id="eleven" value="11"
								onClick="ckChange(this)" />11
							</label> <label for="tweleve"> <input type="checkbox"
								name="locationthemes" id="tweleve" value="12"
								onClick="ckChange(this)" />12
							</label> <label for="thirteen"> <input type="checkbox"
								name="locationthemes" id="thirteen" value="13"
								onClick="ckChange(this)" />13
							</label>
						</div>
					</div>
					<input type="hidden" name="Curr_Level" id="Curr_Level" />
				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						Video Title
						<div class="input-group">
							<input id="video_Title" type="text" class="form-control"
								placeholder="Enter Video Title" name="video_Title" /> <span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Enable
						<div class="input-group">
							<select class="form-control" name="Enabled" id="Enabled">
								<option value="0">False</option>
								<option value="1" selected>True</option>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12" style="margin-top: 17px;">
						<input style="margin-left: 13px;" type="button"
							class="btn btn-primary" id="insertRecord"
							onclick="sendAction('getAllVideoConsoleList','insert')"
							value="Insert">&nbsp; <input type="button"
							class="btn btn-primary" id="updateRecord"
							onclick="sendAction('getAllVideoConsoleList','update')"
							value="Update">
					</div>
					<label style="margin-left: -9%; margin-top: 27px;" id="actionInfo"></label>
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


