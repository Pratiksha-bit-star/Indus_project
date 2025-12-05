<%@ include file="HeaderWithLeftPanel.jsp" %>
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %>             
       <h4 class="pageHeader">Home</h4>
       <div class="mainpanel">
        <form id="validateform">
           <div class="pageheaderforsearch" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                 <div style="font-size: 18px;">You have not been assigned any links, please contact your system administrator for details. </div>
                 </div>
               </div>
               <div class="media">
                 <div class="media-body">                   
                   </div>
               </div><!-- media -->
           </div><!-- pageheader3 -->
                               
           <input type="hidden" name="status">
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head" ><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
               <%@ include file="AssignLeadForm.jsp" %>
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>
