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
   margin-left:9px;
} 
.broadcast
{
    height: 455px !important;
    margin-top: 5% !important;
    width: 950px !important;
}
.col-1-2, .col-6-12 {
    width: 43%;
} 
#viewStatusPopup {  background-color: #313131;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.98;
    overflow: scroll;
    position: fixed;
    top: 0;
    width: 100%;}
.basic-grey select{height:auto !important; width:100%}

   
}
</style>

<div id="viewStatusPopup" style="overflow:scroll;">
<div class="broadcast userquery">
      <div class="form">
        <form class="basic-grey" id="newPopupForm">
        <img id="closePopup" src="<%= request.getContextPath()%>/images/3.png" style="margin-left:857px;"/>
        <h1 align="center" style="margin-bottom: 6px;">View Record Status</h1>
        <div class="col-10-12" style="margin-left:130px;">
                <br>
	            <div>
	          	<b>Record ID :</b><input type="text" placeholder="Record ID" name="recordIdNew" id="recordIdNew" style="width: 200px !important;margin-left: 18px;" readonly="readonly">
	          	<b>Enquiry Status :</b><input type="text" placeholder="Enquiry Status" name="enquiryStatusNew" id="enquiryStatusNew" style="width: 200px !important;margin-left: 18px;" readonly="readonly" >
	           </div>
	           <br>
	            <div>
	          	<b>Attachment :</b><input type="text" placeholder="Attachment" name="attachmentNew" id="attachmentNew" style="width: 200px !important;margin-left: 15px;" readonly="readonly">
	          	<b>Followup Date :</b><input type="text" placeholder="Followup Date" name="followupDateNew" id="followupDateNew" style="width: 200px !important;margin-left: 11px;" readonly="readonly">
	          </div>
	          <br>
	          <div>
	          	<b>Update Date :</b><input type="text" placeholder="Update Date" name="updateDateNew" id="updateDateNew" style="width: 200px !important;margin-left: 10px;" readonly="readonly">
	          	<b>Next Followup :</b><input type="text" placeholder="Next Followup Type" name="nextFollowupTypeNew" id="nextFollowupTypeNew" style="width: 200px !important;margin-left: 7px;" readonly="readonly">
	          </div>
	          <br>
	          <div>
	          <b>Update By :</b><input type="text" placeholder="Update By" name="" id="updateByNew" style="width: 200px !important;margin-left: 20px;" readonly="readonly">
	          </div>
	          <br>
	          <span><b>Feedback :</b></span>
	          <div style="margin-top: -16px;">
	          	<textarea maxlength="400" placeholder="feedback" name="feedbackNew" id="feedbackNew"  tabindex="5" style="width: 200px !important;margin-left: 85px;" readonly="readonly"></textarea>
	          </div>
	         </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   
