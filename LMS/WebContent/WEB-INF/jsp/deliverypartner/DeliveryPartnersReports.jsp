<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/deliverypartner.js"></script>  
    <% String userName = (String)request.getSession().getAttribute("userName"); 
      if(userName == null || userName.isEmpty())
      {
      	request.getSession().setAttribute("userName", request.getUserPrincipal().getName());
      }
   %> 
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","State","City","Center Name","Center Address","Contact Person","Email","Contact","Package Per","User Name","Modified Date","Modified by User","Creation Date"];
      var data    = ["record_id","state","city","centername","centeraddress","contactperson","email","contact","packageper","username","modifiedDate","modUsername","creationDate"];
    </script>             
       <h4 class="pageHeader">Delivery Partner Tracker</h4>
       <div class="mainpanel">
        <form id="validateform" method="POST" action="./exportDeliveryPartnerReport.xls">
           <div class="pageheader" id="pageheader1">
               <div class="media">
                 <div class="media-body">                  
                  <div class="col-3-12" style="padding: 0px 200px;width: 138%;"><br> 
                     <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadData('getDataPartner.htm');" value="Get Data">
                      &nbsp;<input type="submit"  class="btn btn-primary" id="exportdp" value="Export Data">
                  <sec:authorize url="/createDeliveryPartner">						
                  	 &nbsp;<input type="button"  class="btn btn-primary" id="createpartner" value="Create Partner">
                  </sec:authorize> 		
                  <sec:authorize url="/editDeliveryPartner">					
                  	 &nbsp;<input type="button"  class="btn btn-primary" id="editpartner"  value="Edit Partner">
                  </sec:authorize> 	 					
                  </div>
                 </div>
               </div>
               
           </div><!-- pageheader3 -->
                               
           
          </form> 
          <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="<%=context %>/images/loading2.gif">
           <div class="contentpanel">
             <div id="tableContainer" class="panel panel-primary-head" ><!-- panel-heading -->
                   
               <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

             </div><!-- panel -->           
               <br /><!-- panel --><!-- panel -->                  
              
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
<%@ include file="New_Formdp.jsp" %>