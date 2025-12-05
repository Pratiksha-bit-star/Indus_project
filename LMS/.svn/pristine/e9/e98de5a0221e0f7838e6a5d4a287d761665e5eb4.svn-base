<%@ include file="../HeaderWithLeftPanel.jsp" %>
<script src="<%= context%>/js/master.js"></script>
<script type="text/javascript">
function fileSubmit(){
	//var data = new FormData();
	//var removeFile = $("#excelFile");
	//jQuery.each($('#excelFile')[0].files, function(i, file) {
	 //   data.append('file-'+i, file);
	//});
	//console.log('data : '+data);
	  
	var upload1 =  document.getElementById('excelFile').value;
	var src =  document.getElementById('source').value;
	var objErrDiv = document.getElementById('divUploadCheckError');
	console.log('here : '+upload1+' - '+src);
	if(upload1 == '' || src == 'NA')
	{
        objErrDiv.innerHTML= 'Please select Excel file & Source!';
        objErrDiv.style.visibility='visible';
	}
	else
	{
		//objErrDiv.style.visibility='hidden';
		var form = new FormData(document.getElementById('excelForm'));
	  	$.ajax({
	  	url: 'importExcelFile.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    { 
		  objErrDiv.innerHTML = response;
		  //removeFile.replaceWith(removeFile.val('').clone(true));
		  $("#excelFile").val('');
		  $('#source').prop('selectedIndex',0);
	    },
	    error: function() 
	    {
	       objErrDiv.innerHTML= 'Error occured while importing excel please check excel format';
	       $("#excelFile").val('');
		   $('#source').prop('selectedIndex',0);
	    }
	  });
	}
}

</script>

    <h4 class="pageHeader">Import Excel</h4>
	<div class="mainpanel">
	     <form id="excelForm" enctype="multipart/form-data">
	        <div class="pageheader" id="pageheader2">
	            <div class="media">
	              <div class="media-body">
	                <div class="col-3-12 " style="width: 20%">Excel File<div class="input-group">
	                   <input id="excelFile" type="file" class="form-control" name="excelFile" style="width: 96px;" onchange="this.style.width = '100%';"/>
	                </div></div>
	                <div class="col-3-12" style="width:20% ; margin-top:-17px"><br>
	                	<label><span>Source :</span>
				            <select class="form-control" name="source" id="source">
				              <option value="NA">----Select------</option>
				    	      <c:forEach items="${listsour}" var="sources">
				        	    <option value="${sources}">${sources}</option>
				              </c:forEach>
				            </select>
	          			</label>
	                </div>	           
	               <div class="col-3-12" style="width:12%"><br> <input type="button" class="btn btn-primary" onclick="fileSubmit()" id="import" value="Import">
	               </div>
	               <div class="col-3-12" style="width:18%; margin-top: 24px;"><a href="<%= context%>/excel/ExcelFormat.xls" style="font-weight:bold;">Download format(Excel)</a>
				   </div>
	               <div class="col-3-12" style="width:20%; margin-top:-35px; color:red"><br><label  id="actionInfo"></label>
	               <div id="divUploadCheckError"></div>
	               </div>
	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	       </form> 
	       
	        <div class="contentpanel">
	          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
	          
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->
<%@ include file="../New_Form.jsp" %>
