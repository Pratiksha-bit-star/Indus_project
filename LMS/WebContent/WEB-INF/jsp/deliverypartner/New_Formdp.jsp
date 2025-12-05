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

.basic-grey label .error{
    display: block;
   margin-left:120px;
} 


/* .error{
left-margin:46% !important; 
}*/
.col-1-2, .col-6-12 {
    width: 43%;
} 
#AddNewLeadFormdp {  background-color: #313131;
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

.error {
	color: red;
}
</style>
</div><!-- mainwrapper -->
</section> 

<div id="AddNewLeadFormdp" style="overflow: scroll;  position: absolute; width: 100%; z-index: 999;">
<div class="userquery">
      <div class="form">
        <form class="basic-grey" id="newformpa">
        <img id="closedp" src="<%= request.getContextPath()%>/images/3.png"/>
        <div class="col-10-12" >
          <h1 align="center" style="margin-bottom: 6px;">Add Delivery Partner Form</h1>
         </div>
         <div class="col-6-12">      
           <div class="fieldgroup">
          	<label><span>Contact No* :</span><input maxlength="20" type="text" placeholder="Contact No" name="contact" id="contact_no" value="" tabindex="1"></label>
          </div>
          <div class="fieldgroup">
          	<label><span>Contact Person* :</span>          	
          	<input maxlength="20" type="text" placeholder="Contact Person" name="contactperson" id="contactperson" value="" tabindex="2">      	
          	</label>
          </div>
          <div class="fieldgroup">
          	<label><span>Email* :</span><input maxlength="100" type="text" placeholder="Email" name="email" id="email" tabindex="3"></label>
          </div>
           <div class="fieldgroup">
          	<label><span>Center Name* :</span><input maxlength="49" type="text" placeholder="Center Name" name="centername" id="centername" tabindex="4"></label>
          </div>
            <div class="fieldgroup" style=" padding: 3px;">
          	<label><span>State :</span>          	
          	<input maxlength="20" type="text" placeholder="State" name="state" id="state" value="" tabindex="5">     	
          	</label>
          </div> 
          
	        <div class="fieldgroup" style=" padding: 3px;">
          	<label><span>User name :</span>          	
          	 <select name="username" id="username" tabindex="9">
	            <option value="${loginuser}">${loginuser}</option>	                      	             
	            </select>     	
          	</label>
          </div>
	      
        </div>
        <div class="col-6-12" ><div></div>          
         
          <div class="fieldgroup">
	          <label><span>City :</span>
	            <input maxlength="49" type="text" placeholder="City" name="city" id="city" tabindex="6">
	          </label>
	      </div>
        
          <div class="fieldgroup">
          	  <label><span>Center Address* :</span><textarea maxlength="699" placeholder="Center Address" name="centeraddress" id="centeraddress" tabindex="7"></textarea></label>
          </div>         
          <div class="fieldgroup">
	          <label><span>Package Price* :</span>
	            <input maxlength="49" type="text" placeholder="Package Price" name="packageper" id="packageper" tabindex="8">
	          </label>
	      </div>
	       <div class="fieldgroup">
	              <input id="popupButtondp" type="button" style="width:20%; height:35px; margin-left: 142px;" value="Submit" class="btn btn-primary" tabindex="9">
	      </div>	
			
		   <input type="hidden" name="record_id" id="record_iddp" value=""/> 
		  
          <div id="dtBox"></div>
          <span>&nbsp;</span>
          <label id="submitButtonWaitdp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
          <label id="submitButtonErrordp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        </div>
        </form>

    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   

</body>
</html>