<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<style>
#newformpa .fieldgroup label{font-size:11px;}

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
.reply
{
   height: 350px;
   margin-top: 10%;
   width: 750px;
}

/* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#newReplayToMessage {  background-color: #313131;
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
</style>
<div id="newReplayToMessage" style="overflow:scroll;">
<div class="reply userquery">
      <div class="form">
        <form class="basic-grey" id="newReplayMessageForm">
        <img id="newReplayMessageFormClose" src="<%= request.getContextPath()%>/images/3.png"     style="margin-left: 5%;"/>
        <div class="col-10-12" >
	          <h1 align="center" style="margin-bottom: 6px;">Reply To Message</h1>
	         <% String uri1= request.getRequestURI();
	            String pageName1 = uri1.substring(uri1.lastIndexOf("/")+1);
	            String getnamepage1 = pageName1.split("\\.")[0];   
	                                     
	         %>         
	          <div class="fieldgroup">
	          	<label><span><div id="msgHeader"></div></span><textarea maxlength="699" placeholder="Message Content" name="inquiry_text" id="inquiry_text"  readonly="readonly" tabindex="5"></textarea></label>
	          </div>
	        
	           <div class="fieldgroup">
	          	<label><span >Reply Text :</span><textarea maxlength="699" placeholder="Replay Text" name="replay_text" id="replay_text" tabindex="5"></textarea></label>
	          </div>
	          <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage1%>"/> 		   
			  <input type="hidden" name="enabled" id="enabled" value="true"/> 
			   <input type="hidden" name="new_recordID" id="new_recordID" value=""/> 
			   <input type="hidden" name="send_to" id="send_to" value=""/>
			   <input type="hidden" name="replay_type" id="replay_type" value=""/>
			 
	         <span>&nbsp;</span><input id="submitInquiryText" onclick="sendAction('addNewReplayedMessage','Replay')" type="button" style="width:20%; height:35px; margin-left: 50%; margin-right: 50%;" value="Submit" class="btn btn-primary" tabindex="11">
	          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
	          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
<%--         <div class="col-4-12" >
	          <h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
	          <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage1%>"/> 		   
			  <input type="hidden" name="enabled" id="enabled" value="true"/> 
			   <input type="hidden" name="new_recordID" id="new_recordID" value=""/> 
			   <input type="hidden" name="send_to" id="send_to" value=""/>
			   <input type="hidden" name="replay_type" id="replay_type" value=""/>
			 
	          <div id="dtBox"></div>
	          <BR>
	         <span>&nbsp;</span><input id="submitInquiryText" onclick="sendAction('addNewReplayedMessage','Replay')" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="11">
	          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
	          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div> --%>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   
