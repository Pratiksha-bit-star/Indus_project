<%@ include file="../HeaderWithLeftPanel.jsp" %> 
<script src="<%= context%>/js/mobileApp/messenger.js"></script>
   
    <script>
    
     //---------------- This variable defines the table header for the page -----------------------------------------------------------//
      
      var headers = ["Record ID","Type","Message","Sent On","Replied"];
      var data    = ["msgId","type","msg_content","msg_createddt","replied"];
     
      function messageTypesCheck() {
    	  $("#createOption").hide();
    	  $("#MessageTypes").show();
      }
      </script> 
      <h4 class="pageHeader">Mobile Messenger</h4>
      <div class="mainpanel">
      <form id="validateMessengerform" method=POST action="./excelMessengerSheet.xls">
           <div class="pageheader" id="pageheader1" style="height: 163px;">
               <div class="media">
	                 <div class="media-body"> 
		                  <div class="col-3-12 ">Start Date <div class="input-group">
		                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="messenger_Start_Date" name="startdate" readonly="readonly"/>
		                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#messenger_Start_Date').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
		                   </div></div>
		                   <div class="col-3-12 ">End Date<div class="input-group">
		                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="messenger_End_Date" name="enddate" readonly="readonly"/>
		                       <span class="input-group-addon"><a href="#" onclick="$('#messenger_End_Date').datepicker('show'); return false" ><i class="glyphicon glyphicon-calendar"></i></a></span>
		                   </div></div>
		                    <div class="col-3-12 ">Status <div class="input-group">
                     			 <select class="form-control" name="msg_status" id="msg_status">
                     			 	 <option  value="2">All</option>
                     			 	  <option selected value="1">Read</option>
                     			 	   <option selected value="0">Unread</option>
                     			 </select>
                     		</div></div>                 
	                      <div class="col-2-11" style="margin-left: 60%;margin-top: -3%"> <input type="button"  class="btn btn-primary" id="GetBroadcastData" onclick="loadMessengerData('loadAllMessage',$(this).val());" value="Inbox">&nbsp;
			                <div id="sentOption" style="margin-top: -31px;margin-left: 204px;"> 
			                 	    <input type="button" class="btn btn-primary" id="GetBroadcastData1" onclick="loadMessengerData('loadAllMessage' ,$(this).val())" value="Sent" style="width:71px;">
	                	    </div>
	                	    <div id="createOption" style="margin-top: -31px;margin-left: 289px;"> 
	                	       <sec:authorize url="/mobileApp/createBroadCast">&nbsp;
			                 		<input type="button"  class="btn btn-primary" onclick="messageTypesCheck()" value="Create">
			                   </sec:authorize>
	                	     </div> 	
	                	  </div> 
	                	  <sec:authorize url="/mobileApp/exportMaMessenger">&nbsp;
			                 	<input type="submit"  class="btn btn-primary" id="messengerExportData" value="Export Data" style="margin-top:14px;margin-left:-89px">
			              </sec:authorize>
	                	   
	                	 <div class="col-3-12" id="MessageTypes" style="width:32%;display:none;">
						Message Type 
						<div class="input-group">
							<select class="form-control" name="createagBroadcast" id="createagBroadcast" multiple>
							    <option value="N" selected>Individual Message</option>
							    <option value="G">Group Message</option>
							    <option value="M">Broadcast Message</option>
							</select>
							<span class="input-group-addon"></span>
						</div>
					</div> 
	                 </div>
               </div>
             </div><!-- pageheader3 -->
           </form>
         
             <img id="loadingImage" style="position: fixed;top: 28%;left: 50%; display:none;" src="../images/loading2.gif">
            <div class="contentpanel">
               <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->      
                  <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
               </div><!-- panel -->           
             <br /><!-- panel --><!-- panel -->                  
           </div><!-- contentpanel -->
    </div><!-- mainpanel -->
 <%@ include file="../mobileApp/NewBroadcatMessage.jsp" %>
  <%@ include file="MessengerReply.jsp" %>