<%@ include file="HeaderWithLeftPanel.jsp" %> 
<script src="<%= context%>/js/CorporateFeedback.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Name","Corporate Name","Mobile","How would you rate the checkup process? ","How were the facilities provided at the center? ","How would you rate the overall service experience?"," updated_at","created_at"];
      var data    = ["name","corporate_name","phone","checkup","facilities","experience","updated_at","created_at"];
    </script>
       <h4 class="pageHeader">Empanelment Lead Reports</h4>
       <div class="mainpanel">
        <form id="validateform" method="POST" action="./exportFeedbackData.xls">
           <div class="pageheaderforsearch" id="pageheader1">
               <div class="media">
                 <div class="media-body">
                  <div class="col-3-12 ">Start Date <div class="input-group">
                      <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="startdate"  readonly="readonly"/>
                       <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-3-12 ">End Date<div class="input-group">
                        <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="enddate"  readonly="readonly"/>
                       <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
                   </div></div>
                   <div class="col-2-11"><br> <input type="button"  class="btn btn-primary" id="GetData1" onclick="loadCorporateFeedbacktData('getCorporateFeedback.htm');" value="Get Data">&nbsp;
                     <%-- <sec:authorize url="/empanelmentdata">	 --%>					
                  	     <input type="submit"  class="btn btn-primary" id="emplExportDate" value="Export Data">
                     
                  </div>
                </div>
              </div>
                 <div class="media">
                <div class="media-body">
                   <div class="col-3-12 "><div class="input-group">
                      
                   </div></div>                           
                 </div> 
               </div> 
          </div>               
          </form>                                  
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="<%=context %>/images/loading2.gif">
         <div class="contentpanel">
           <div id="tableContainer" class="panel panel-primary-head">
             <table id="exRowTable" class="table table-striped table-bordered responsive"></table>
           </div>           
             <br /> 
<%--              <%@ include file="HTCNewEmpanelmentLead.jsp" %>          
 --%>         </div>
     </div>