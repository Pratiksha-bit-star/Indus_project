<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script type="text/javascript">
function fileSubmit(){
	var objErrDiv = document.getElementById('divUploadCheckError');
	 objErrDiv.innerHTML=''; 
	if($('#excelFile').val()=='')
	{
        objErrDiv.innerHTML= 'Please select Excel file!';
        objErrDiv.style.visibility='visible';
	}
	else 
	{
	    $('#loadingImage').show();
		var form = new FormData(document.getElementById('excelForm'));
	  	$.ajax({
	  	url: 'importFacebookExcelFile.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    { 
	  	  $('#loadingImage').hide();
		  objErrDiv.innerHTML = response;
		  $("#excelFile").val('');
	    },
	    error: function() 
	    {
	       $('#loadingImage').hide();
	       objErrDiv.innerHTML= 'Error occured while importing excel please check excel format';
	       $("#excelFile").val('');
	    }
	  });
	}
}
</script>
    <h4 class="pageHeader">Upload Facebook Leads</h4>
	<div class="mainpanel">
	     <form id="excelForm" enctype="multipart/form-data">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 ">Excel File<div class="input-group">
	                   <input id="excelFile" type="file" class="form-control" name="excelFile"/>
	                </div></div>     
	               <div class="col-3-12"><br> <input type="button" class="btn btn-primary" onclick="fileSubmit()" id="import" value="Upload">
	               </div>
	               <div class="col-3-12" style="width:18%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormatFacebook.xls" style="font-weight:bold;">Download Excel Format</a>
				   </div>
	               </div>
	              </div>
	              <div class="media-body">
	              		 <div class="col-3-12" style="margin-top:-8px;color: red;width: 100%;"><br><label  id="actionInfo"></label>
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
	          
	          </div>          
	            <br />           
	        </div>
	    </div>