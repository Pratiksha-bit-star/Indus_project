<!-- --------------------------------------New Form Starts From Here --------------------------------------------- -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<style>
#newformpa .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:28px !important;}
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
    height: 650px !important;
    margin-top: 5% !important;
    width: 1000px !important;
}
./* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#autoMailerEmailContentMessage {  background-color: #313131;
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
</div><!-- mainwrapper -->
</section> 

<div id="autoMailerEmailContentMessage" style="overflow:scroll;">
<div  class="broadcast userquery" >
      <div class="form">
        <form class="basic-grey" id="newBroadcastMessageForm">
        <img id="autoMailerMessageFormClose" src="<%= request.getContextPath()%>/images/3.png" style="margin-left: 40px;"/>
        <div class="col-10-12" >
	          <h1 align="center" style="margin-bottom: 6px;">Email Contents</h1>
	         <% String uri= request.getRequestURI();
	            String pageName = uri.substring(uri.lastIndexOf("/")+1);
	            String getnamepage = pageName.split("\\.")[0];   
	                                     
	         %>         
	          
	           <div class="fieldgroup">
	          	<label><span>Email Content :</span><textarea style="width: 780px; height: 500px;" name="Content" id="Content" placeholder="Enter Content" value='' tabindex="200" onchange="showVal()"></textarea></label>
	          </div>
	          <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 		   
			   <input type="hidden" name="enabled" id="enabled" value="true"/> 
			    <input type="hidden" name="recordID" id="recordID" value=""/> 
			   <div id="dtBox"></div>
	          <BR>
	         <span>&nbsp;</span><input id="submitNewBroadcast" onclick="sendAction('getAutoMailer.htm','update')" type="button" style="width:20%; height:35px; margin-left: 37%;" value="Update" class="btn btn-primary" tabindex="11">
	          
        </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   

</body>
</html>