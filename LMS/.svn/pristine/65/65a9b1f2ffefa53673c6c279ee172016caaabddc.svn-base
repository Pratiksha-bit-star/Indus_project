<%@ include file="HeaderWithLeftPanel.jsp" %> 
<script type="text/javascript">
function hideError()
{
	var objErrDiv = document.getElementById('divUploadCheckError');
	objErrDiv.innerHTML= '';
    objErrDiv.style.visibility='hidden';
}
function fileSubmit(){

    var objErrDiv = document.getElementById('divUploadCheckError');	  
	var upload1 =  document.getElementById('excelFile').value;
	var srcpath =  document.getElementById('pancardretrievepath').value;	
	var destpath =  document.getElementById('pancardstorepath').value;
	var objErrDiv = document.getElementById('divUploadCheckError');
	
	if(upload1 == '' || srcpath == '' || destpath == '')
	{
        objErrDiv.innerHTML= 'Please select Excel file & Enter the source and Destination paths!';
        objErrDiv.style.visibility='visible';
	}	
	else
	{
		//objErrDiv.style.visibility='hidden';
		var form = new FormData(document.getElementById('excelForm'));
	  	$.ajax({
	  	url: 'pansepsubmit.htm',
	  	data: form,
	  	processData: false,
	  	contentType: false,
	  	type: 'POST',
	  	async: false,
	  	success: function(response) 
	    { 
		  objErrDiv.innerHTML = response;
		  objErrDiv.style.visibility='visible';
		  //removeFile.replaceWith(removeFile.val('').clone(true));
		  $("#excelFile").val('');
		  $('#pancardretrievepath').val('');
		  $('#pancardstorepath').val('');
	    },
	    error: function() 
	    {
	       objErrDiv.innerHTML= response;	      
	       $('#pancardretrievepath').val('');
			  $('#pancardstorepath').val('');
	    }
	  });
	}
}

</script>

    <h4 class="pageHeader">PanCard File Separator</h4>
	<div class="mainpanel">
	     <form id="excelForm" enctype="multipart/form-data">
	        <div class="pageheader" id="pageheader2" style="height:240px;">
	            <div class="media">
	              <div class="media-body" style="margin-top:25px;">
	                
	                <div class="col-1-12 " style="width: 60%;font-weight: bold;" >Select PanCard Excel File<div class="input-group">
	                   <input id="excelFile" type="file" class="form-control" name="file" onclick="hideError();"/>
	                </div>
	                </div>
	                <br><br>
	                
	                
	                  <div class="col-1-12 " style="width: 60%;font-weight: bold; margin-top:10px;" >
	                <label><span  style="font-weight: bold;">Copy Path of Directory that contains PanCardFiles:</span>
	                <input maxlength="100" type="text" placeholder="" name="pancardretrievepath" id="pancardretrievepath" tabindex="3" onclick="hideError();"></label>
	                </div>
	                 <br><br>
	                <div class="col-1-12 " style="width: 60%;font-weight: bold; margin-top:10px;" >
	                <label><span style="font-weight: bold;">Copy Path of Directory that will store UnMatched PanCardFiles :</span><input maxlength="100" type="text"  name="pancardstorepath" id="pancardstorepath" tabindex="3"  onclick="hideError();"></label>
	                </div>
	                <br><br>                           
	                 <div class="col-1-12" style="width:60% ;margin-left:180px;float:left;"><br> <input type="button" class="btn btn-primary" onclick="fileSubmit()" id="import" value="Upload">
	               </div>
	               <div id="divUploadCheckError" class="col-1-12 " style="width: 60%; margin-top:10px;" ></div>
	               <div class="col-1-12" style="width:25%;float:right;"><a href="<%= context%>/excel/PanCardExcelFormat.xls" style="font-weight:bold;">Download Pancard Excel File format</a></div>

	              </div>
	            </div>
	        </div><!-- pageheader3 -->
	       </form> 
	       
	        <div class="contentpanel">
	        
	          
	          </div><!-- panel -->           
	            <br /><!-- panel --><!-- panel -->                  
	        </div><!-- contentpanel -->
	    </div><!-- mainpanel -->