<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<style>
#newformpa .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:30px !important;}
.basic-grey label > span{font-size:12px;}
label{width:107% !important; max-width: none !important;}

.basic-grey label {
    display: block;
    margin: 9px 0 0 30px;
} 
.error{color:red;}
.basic-grey label .error{
    display: block;
   margin-left:120px;
} 
.broadcast
{
    height: 352px !important;
    margin-top: 5% !important;
    width: 950px !important;
}
./* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#newBroadcastMessage {  background-color: #313131;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.98;
    overflow: scroll;
    position: fixed;
    top: 0;
    width: 100%;}
/* .basic-grey label {
    display: block;
    margin: 9px 0;
} */
.basic-grey select{height:auto !important; width:100%}
</style>

<script>

	$(document).ready(function() {
		$("#newBroadcastMessageForm").validate({
			errorClass : "error",
			rules : {
				IndividualMsgId : {
					required : true,
					isEndWithSpace : true,
					NoSpace : true,
			        digits: true
				}
			},
		});
	});
	</script>

<!-- mainwrapper -->
<div id="newBroadcastMessage" style="overflow:scroll;">
<div class="broadcast userquery">
      <div class="form">
        <form class="basic-grey" id="newBroadcastMessageForm">
        <img id="newBroadcastMessageFormClose" src="<%= request.getContextPath()%>/images/3.png" style="margin-left: 40px;"/>
        <div class="col-10-12" >
	          <h1 align="center" style="margin-bottom: 6px;">Message</h1>
	         <% String uri= request.getRequestURI();
	            String pageName = uri.substring(uri.lastIndexOf("/")+1);
	            String getnamepage = pageName.split("\\.")[0];   
	                                     
	         %>         
		   
		      <div class="fieldgroup" id="IndividualMsgIdDiv" style="display:none;">
                <label>
                <span>Member ID :</span>
				<input type="text" name="IndividualMsgId" id="IndividualMsgId" placeholder="Enter Member Id"class="form-control">
				</label>	          	 
	          </div>
	          <div class="media">
	          <div  class="media-body" id="GroupMsgId" style="display:none;" >
	          <div class="col-2-12" >
	          Level 
	          <select  name="level" id="level" multiple >
	            <option value="All" selected>All</option>
	            <option value="0">0</option>
	            <option value="1">1</option>
				<option value="2">2</option>
				<option value="3">3</option>
				<option value="4">4</option>
				<option value="5">5</option>
				<option value="6">6</option>
				 <option value="7">7</option>
				<option value="8">8</option>
				<option value="9">9</option>
				</select>
				</div>
				<div class="col-2-12">
				City 
	          	<select  name="city" id="city" multiple >
	          	  <option value="All" selected>All</option>
				 </select>
				 </div>
				 <div class="col-2-12">
				  Year 
				 <select class="form-control" name="year" id="year" multiple>
				   <option value="All" selected>All</option>
				  </select>
				  </div>
				  <div class="col-2-12" style="width:167px ;">
				  Month 
				  <select class="form-control" name="month" id="month" multiple >
				     <option value="All" selected>All</option>
							 <option value="1">1</option>
							 <option value="2">2</option>
							 <option value="3">3</option>
							 <option value="4">4</option>
							 <option value="5">5</option>
							 <option value="6">6</option>
							 <option value="7">7</option>
							 <option value="8">8</option>
							 <option value="9">9</option>
							 <option value="10">10</option>
							 <option value="11">11</option>
							 <option value="12">12</option>
				 </select>
				 </div>
				 <div class="col-2-12" >
				 ForthNight 
				 <select class="form-control" name="fourthnight" id="fourthnight" multiple >
				     <option value="All" selected>All</option>
							  <option value="1">1</option>
							  <option value="2">2</option>
			    </select> 
			     <br>
			    </div> 
	           </div> 
	          </div>
	           <div class="fieldgroup">
	          	<label><span>Message Content :</span><textarea maxlength="699" placeholder="Enter Message Content" name="Content" id="Content" value='' tabindex="5"></textarea></label>
	          </div>
	          <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 		   
			   <input type="hidden" name="enabled" id="enabled" value="true"/> 
			    <input type="hidden" name="recordID" id="recordID" value=""/> 
			    <input type="hidden" id="MessageType" name="MessageType" value="">
			   <div id="dtBox"></div>
	          <BR>
	         <span>&nbsp;</span><input id="submitNewBroadcast" onclick="sendAction('addNewBroadcastMessage','Broadcast')" type="button" style="width:20%; height:35px; margin-left: 37%;" value="Submit" class="btn btn-primary" tabindex="11">
	          <label id="submitButtonWait" style="display:none;width:20%; height:35px; margin-left: 37%;" >Please wait...</label>
	          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
	          
        </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   
