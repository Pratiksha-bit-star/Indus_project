<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script type="text/javascript">
$(document).ready(function(){
	 $( "#hims" ).addClass( "active" );
});
function fileSubmit(){
	//var data = new FormData();
	//var removeFile = $("#excelFile");
	//jQuery.each($('#excelFile')[0].files, function(i, file) {
	 //   data.append('file-'+i, file);
	//});
	//console.log('data : '+data);
	// 
	var objErrDiv = document.getElementById('divUploadCheckError');
	 objErrDiv.innerHTML=''; 
	if($('#excelFile').val()=='' |  $('#source').val()=='')
	{
        objErrDiv.innerHTML= 'Please select Excel file & Source!';
        objErrDiv.style.visibility='visible';
	}
	else
	{
		 $('#loadingImage').show();
		//objErrDiv.style.visibility='hidden';
		var form = new FormData(document.getElementById('excelForm'));
	  	$.ajax({
	  	url: 'importHIMSIHPExcelFile.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    { 
	  	  $('#loadingImage').hide();
		  objErrDiv.innerHTML = response;
		  //removeFile.replaceWith(removeFile.val('').clone(true));
		  $("#excelFile").val('');
		  $('#source').prop('selectedIndex',0);
	    },
	    error: function() 
	    {
	       $('#loadingImage').hide();
	       objErrDiv.innerHTML= 'Error occured while importing excel please check excel format';
	       $("#excelFile").val('');
		   $('#source').prop('selectedIndex',0);
	    }
	  });
	}
}

</script>

    <h4 class="pageHeader">Upload Health Record</h4>
	<div class="mainpanel">
	     <form id="excelForm" enctype="multipart/form-data">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 " style="width: 20%">Excel File<div class="input-group">
	                   <input id="excelFile" type="file" class="form-control" name="excelFile"/>
	                </div></div>
	                <div class="col-3-12" style="width:20% ; margin-top:-17px"><br>
	                	<label><span>Source :</span>
				            <select class="form-control" name="source" id="source">
				              <option value="">----Select------</option>
				              <option value="IHP">IHP</option>
				              <option value="DLPL">DR LAL</option>
				         <!--To Upload Promocode and Metatag please remove this comment  -->
				              <!-- <option value="PROMOCODE">PROMOCODE</option>
					          <option value="METATAG">METATAG</option> -->
				    	   </select>
	          			</label>
	                </div>	           
	               <div class="col-3-12" style="width:12%"><br> <input type="button" class="btn btn-primary" onclick="fileSubmit()" id="import" value="Upload">
	               </div>
	               <div class="col-3-12" style="width:18%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatIHP.xls" style="font-weight:bold;">Download Excel Format(IHP)</a>
				   </div>
				   <div class="col-3-12" style="width:21%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatDLPL.xls" style="font-weight:bold;">Download Excel Format(DLPL)</a>
				   </div>
	              
	               </div>
	              </div>
	              <div class="media-body">
	              		 <div class="col-3-12" style="width: 55%;margin-top: 5px;margin-left: 20%;color: green;"><br><label  id="actionInfo"></label>
	               <div id="divUploadCheckError"></div>
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	       </form> 
	       <img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="<%=context %>/images/loading2.gif">
	        <div class="contentpanel">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	          
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->

