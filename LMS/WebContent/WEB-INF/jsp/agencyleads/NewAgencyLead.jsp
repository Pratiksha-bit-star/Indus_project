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
.userquery
{
   height: 500px;
   margin-top: 5%
}

/* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#AddNewAgencyLead {  background-color: #313131;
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

<div id="AddNewAgencyLead" style="overflow:scroll;">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="newagencyleadform">
        <img id="agleadformclose" src="<%= request.getContextPath()%>/images/3.png"/>
        <div class="col-4-12" >
          <h1 align="center" style="margin-bottom: 6px;">User Query Form</h1>
         <% String uri= request.getRequestURI();
            String pageName = uri.substring(uri.lastIndexOf("/")+1);
            String getnamepage = pageName.split("\\.")[0];   
                                     
         %>         
           <div class="fieldgroup">
          	<label><span> Contact No* :</span><input maxlength="20" type="text" placeholder="Contact No" name="CONTACT_NO" id="CONTACT_NO" value="" tabindex="1"></label>
          </div>
        <!--   <div class="fieldgroup">
          	<label><span>Alternate Number :</span>          	
          	<input maxlength="20" type="text" placeholder="Alternate Number" name="alternateno" id="alternateno" value="" tabindex="2">      	
          	</label>
          </div> -->
          <div class="fieldgroup">
          	<label><span>Email Id* :</span><input maxlength="100" type="text" placeholder="Email" name="EMAIL_ID" id="EMAIL_ID" tabindex="3"></label>
          </div>
           <div class="fieldgroup">
          	<label><span>Client Name* :</span><input maxlength="49" type="text" placeholder="Client Name" name="FULL_NAME" id="FULL_NAME" tabindex="4"></label>
          </div>
          <div class="fieldgroup">
	          <label><span>City* :</span>
	            <select name="CITY" id="CITY" tabindex="5">
	              <option value="" selected>----Select------</option>
	              <c:forEach items="${AllCities}" var="City">
	        	    <option value="${City}">${City}</option>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	      <div class="fieldgroup">
          	  <label><span>Query* :</span><textarea maxlength="699" placeholder="Query" name="QUERY" id="QUERY" tabindex="5"></textarea></label>
          </div>         
          <div class="fieldgroup">
	          <%-- <label><span>Source* :</span>
	            <select name="source" id="source" tabindex="7">
	              <option value="" selected>----Select------</option>
	    	      <c:forEach items="${listsour}" var="sources">
	        	    <option value="${sources}">${sources}</option>
	              </c:forEach>
	            </select>
	          </label> --%>
	         <!--  <input maxlength="49" type="hidden" placeholder="Client Name" name="source" id="source" tabindex="6" value="UAEXCHANGE"></label> -->
	      </div>
	            
         
	                 
        </div>
        <div class="col-4-12" ><div></div>
          <h1 align="center" style="margin-bottom: 6px;">&nbsp</h1>
          <div class="fieldgroup">
	          <label><span>Source :</span>
	            <select name="source" id="source" tabindex="7">
	    	      <c:forEach items="${listsour}" var="sources">
	        	    <option value="${sources}">${sources}</option>
	              </c:forEach>
	            </select>
	          </label>
	      </div>
	      <div class="fieldgroup">
		          <label><span>Source Thr :</span>
		            <select name="sourceThrough" id="listSourth" tabindex="16">
		              <option value="" selected>----Select------</option>
		              <c:forEach items="${listSourth}" var="sourceThr">        
		       		    <option value="${sourceThr}">${sourceThr}</option>
		              </c:forEach>    
		            </select>
		          </label>
		  </div>
          <div class="fieldgroup" style=" padding: 3px;">
          	<label><span>Age :</span>          	
          	<input maxlength="20" type="text" placeholder="Age" name="age" id="age" value="" tabindex="7">     	
          	</label>
          </div>
          <div class="fieldgroup">
          	<label><span>Gender :</span>          	
          	<select id="gender" name="gender" tabindex="8">
          	<option value="" selected>Select</option>
            <option value="M" >Male</option>
            <option value="F" >Female</option>
            </select>        
          	</label>
          </div> 
           <div class="fieldgroup">
          	<label><span>Lead Date* :</span><input type="text" placeholder="Lead Date" name="REQUESTDATETIME" readonly="readonly" id="datepickerLeadDate" tabindex="11" /></label>
          </div>
	      <div class="fieldgroup">
	          <label><span>Created By* :</span>
	            <select name="createdBy_Name" id="createdBy_Name" tabindex="9">
	            <%if(getnamepage.equals("EditLeads")){%>
	            	<c:forEach items="${distby}" var="caller">
	        	    <option value="${caller}">${caller}</option>
	                </c:forEach>
	            <%}else{%>
	             <option value="${loginuser}">${loginuser}</option>
	            <%}%>
	           	             
	            </select>
	          </label>
	      </div>	 
		   <input type="hidden" name="pageName" id="pageName" value="<%=getnamepage%>"/> 		   
		   <input type="hidden" name="enabled" id="enabled" value="true"/> 
          <div id="dtBox"></div>
          <BR>
         <span>&nbsp;</span><input id="popupButtonagl" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="11">
          <label id="submitButtonWait" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonError" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   

</body>
</html>