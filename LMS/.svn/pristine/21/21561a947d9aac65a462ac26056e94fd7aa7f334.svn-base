<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
   
<script>
    //---------------- This variable defines the table header for the page ------------------------------------------------------------
    var headers = ["Record ID","Page Url","Country","Canonical Url","Twitter Card","Twitter Data1","Twitter Label1","Facebook Image",
                    "Og Type","Enable","Page Type","Image","Meta Title","Meta Description","Meta KeywordsMeta Keywords","Creation Date",
                    "Modified Date","Created By","Updated By"];
  
    var data    = ["recordID","page_url","country","canonical_url","twitter_card","twitter_data1","twitter_label1","facebook_image",
                   "og_type","enable","page_type","images","meta_title","meta_desc","meta_keywords","creation_date",
                   "modified_date","created_by","updated_by"];
  
      $(document).ready(function() {
    	$("#masterForm").validate({
    		errorClass: "error", 
      		rules: {
      			page_url : {
    			        required: true,
    			        isEndWithSpace:true,
    			        NoSpace : true,
    			        isHtmlFile: true,
    			        notMoreThanOneDot:true
    			     },
    				images : {
    					isJpgImage:true,
    					isEndWithSpace:true,
    					notMoreThanOneDot:true
    				},
    				twitter_data1 : {
    					required: true,
    					digits:true,
    					isEndWithSpace:true
    				},
    				meta_title : {
    					required: true,
    					isEndWithSpace:true,
    					ckeckSpace:true
    				},
    				meta_desc : {
    					required: true,
    					isEndWithSpace:true,
    					ckeckSpace:true
    				},
    				meta_keywords : {
    					required: true,
    					isEndWithSpace:true,
    					ckeckSpace:true
    				},
    				country :{
    					required: true
    				}
      		},
      		messages: {
      			page_url : "Please Enter Page Url",
      			country : "Please Choose Option",
      			twitter_data1 : {
      				  			digits: "Please Enter Digit Only"
 	                     		},
 	            meta_title : "Please Enter Meta Title",
 	            meta_keywords : "Please Enter Meta Keywords",
 	            meta_desc : "Please Enter Meta Discription"
      				  }
    	      });
   	  loadDataIntoMasterTable('getMetaTag.htm','MetaTagMaster');
   	 $('#page_type')[0].selectedIndex = 0;
     $( "#page_type" ).change(function() {
     var getpage_type = $( "#page_type" ).val();
     if (getpage_type =='OTHER')
         $("#page_types").show();
 	  	 else
 	  	 $("#page_types").hide();
   	});
      });      
    </script>
<style>
.error {
	color: red;
}
</style>
<h4 class="pageHeader">Meta Tag Master</h4>
<div class="mainpanel">
	<form id="masterForm" method="GET" action="./exporthistory.xls">
		<div class="pageheader" id="pageheader2" style="height: 510px;">
			<div class="media">
				<div class="media-body">
					<div class="col-3-12 ">
						Page Url
						<div class="input-group">
							<input id="page_url" type="text" class="form-control"
								placeholder="Enter Page Url" name="page_url" maxlength="255"/><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Canonical Url
						<div class="input-group">
							<input id="canonical_url" type="text" class="form-control"
								placeholder="Enter Canonical Url" name="canonical_url" maxlength="255" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Twitter Card
						<div class="input-group">
							<input id="twitter_card" type="text" class="form-control"
								placeholder="Enter Twitter Card" name="twitter_card" maxlength="255" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Twitter Data1
						<div class="input-group">
							<select class="form-control" name='twitter_data1'
								id='twitter_data1'>
								<option value="0">0</option>
								<option value="1">1</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>
				</div>
				<div class="media-body">

					<div class="col-3-12 ">
						Twitter Label1
						<div class="input-group">
							<input id="twitter_label1" type="text" class="form-control"
								placeholder="Enter Twitter Label1" name="twitter_label1" maxlength="255" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Facebook Image
						<div class="input-group">
							<input id="facebook_image" type="text" class="form-control"
								placeholder="Enter Facebook Image" name="facebook_image" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 ">
						Og Type
						<div class="input-group">
							<input id="og_type" type="text" class="form-control"
								placeholder="Enter Og Type" name="og_type" maxlength="255" /><span
								class="input-group-addon"></span>
						</div>
					</div>

					<div class="col-3-12 ">
						Enable
						<div class="input-group">
							<select class="form-control" name='enable' id='enable'>
								<option value="0">False</option>
								<option value="1">True</option>
							</select> <span class="input-group-addon"></span>
						</div>
					</div>

				</div>
				<div class="media-body">
					<div class="col-3-12 ">
						Image
						<div class="input-group">
							<input id="images" type="text" class="form-control"
								placeholder="Enter Image" name="images" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					
					<div class="col-3-12 ">
						Page Type
						<div class="input-group">
							<select class="form-control" name='page_type' id='page_type'>
								<c:forEach items="${page_type}" var="page_type">
									<option value="${page_type}">${page_type}</option>
								</c:forEach>
							</select><span class="input-group-addon"></span>
						</div>
					</div>
					<div class="col-3-12 " id="page_types" style="display:none;">
						Page Type
						<div class="input-group">
							<input id="page_types" type="text" class="form-control"
								placeholder="Enter Page Type" name="page_types" /><span
								class="input-group-addon"></span>
						</div>
					</div>
					 <div class="col-3-12">
	              		 <br> 
	              		 INDIA  &nbsp&nbsp&nbsp<input type="radio" name="country" id= "IND" value="IND" > 
	              		 &nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp
	              		 UAE  &nbsp&nbsp&nbsp<input type="radio" name="country" id="UAE" value="UAE" > 
	               </div>	 
										
				</div>
				<div class="media-body">
				<div class="col-3-12 ">
						Meta Title
						<div class="input-group">
							<textarea
								style="width: 498px; height: 115px; resize: none; margin-left: 3px; margin-top: 2px;"
								id="meta_title" class="form-control"
								placeholder="Enter Meta Title" name="meta_title" maxlength="255"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>
					<label style="margin-left: 280px;"> Meta Description </label><br>
					<div class="col-3-12 ">
						<div class="input-group">
							<textarea
								style="width: 498px; height: 115px; resize: none; margin-left: 275px; margin-top: -3px;"
								id="meta_desc" class="form-control"
								placeholder="Enter Meta Description" name="meta_desc" maxlength="300"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>
				
					</div>
				 <div class="media-body">
                 <div class="col-3-12 ">
						Meta Keywords
						<div class="input-group">
							<textarea
								style="width: 498px; height: 115px; resize: none; margin-left: 3px; margin-top: 4px;"
								id="meta_keywords" class="form-control"
								placeholder="Enter Meta Keyword" name="meta_keywords" maxlength="255"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>


				</div>
				<div class="media-body">
					<div class="col-3-12" style="margin-top: 2px">
						<br> <input type="button" class="btn btn-primary"
							id="updateRecord" onclick="sendAction('getMetaTag.htm','update')"
							value="Update">&nbsp <input style="margin-left: 13px;"
							type="button" class="btn btn-primary" id="insertRecord"
							onclick="sendAction('getMetaTag.htm','insert')" value="Insert">
						<label style="width: 128px; margin-left: 169px;" id="actionInfo"></label>
					</div>
				</div>
			</div>
		</div>
</div>
<!-- pageheader3 -->
<input type="hidden" name=recordID id="recordID">
</form>
<img id="loadingImage"
	style="position: fixed; top: 50%; left: 50%; display: none;"
	src="../images/loading2.gif">

<div class="contentpanel" style="margin-left: 233px;">
	<div id="tableContainer" class="panel panel-primary-head">
		<!-- panel-heading -->

		<table id="exRowTable"
			class="table table-striped table-bordered responsive"></table>

	</div>
	<!-- panel -->
	<br />
	<!-- panel -->
	<!-- panel -->
</div>
<!-- contentpanel -->


</div>
<!-- mainpanel -->

