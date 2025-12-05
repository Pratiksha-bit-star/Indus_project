<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/phc/phctarget.js"></script>  
    <% 
    String userName = (String)request.getSession().getAttribute("userName"); 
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
       <h4 class="pageHeader">Lead Targets</h4>
       <div class="mainpanel">
       <form id="newformphctarget">
           <div class="pageheader" id="pageheader1">
               <div class="media">
                 <div class="media-body">                  
                  <div class="col-3-12" style="padding: 0px 0px;width: 138%;"><br> 
                    <!--  <input type="button"  class="btn btn-primary" id="getTargetData" onclick="loadData('loadPhctarget.htm');" value="Get Data"> -->
                                      	 	
                  
                   <div class="col-3-12 ">Employee Name <div class="input-group">
                      <select class="form-control" name="username" id="caller_name">                       
                       <option value="" >-- Select a name --</option>
                     <c:forEach items="${userlist}" var="caller">   
                     <c:if test="${caller.department eq 'PHC' || caller.department eq 'phc'}">
                      <option value="${caller.username}" >${caller.emp_firstname}</option>
                     </c:if> 
                                           
                     </c:forEach>
                     
                     
                      </select><span class="input-group-addon"></span>
                   </div></div>				
                  </div>
                 </div>
               </div>
               
           </div><!-- pageheader3 -->
                              <div class="table-responsive">
                              <table class="table table-bordered mb30">
                                <thead>
                                  <tr>
                                    <th>#</th>
                                    <th>Lead Activities</th>
                                    <th>Target</th>                                  
                                  </tr>
                                </thead>
                                <tbody>
                                  <tr>
                                    <td>1</td>
                                    <td>No of Presentations</td>
                                    <td><input maxlength="20" type="text" placeholder="No of Presentations" name="presentations" id="presentations" value="" tabindex="1"></td>
                                    
                                  </tr>
                                  <tr>
                                    <td>2</td>
                                    <td>Clinical Camps</td>
                                    <td><input maxlength="20" type="text" placeholder="Clinical Camps" name="clinicalcamps" id="clinicalcamps" value="" tabindex="2"></td>
                                   
                                  </tr>
                                  <tr>
                                    <td>3</td>
                                    <td>Seminars</td>
                                    <td><input maxlength="20" type="text" placeholder="seminars" name="seminars" id="seminars" value="" tabindex="3"></td>
                                  
                                  </tr>
                                  <tr>
                                    <td>4</td>
                                    <td>Natural Market (No)</td>
                                    <td><input maxlength="20" type="text" placeholder="Natural Market (No)" name="naturalmarket" id="naturalmarket" value="" tabindex="4"></td>
                                   
                                  </tr>
                                  <tr>
                                    <td>5</td>
                                    <td>Seminar Attendee's  </td>
                                    <td><input maxlength="20" type="text" placeholder="Seminar Attendee's  " name="seminarattendee" id="seminarattendee" value="" tabindex="5"></td>
                                    
                                  </tr>
                                  <tr>
                                    <td>6</td>
                                    <td>Cold Call </td>
                                    <td><input maxlength="20" type="text" placeholder="Cold Call " name="coldcall" id="coldcall" value="" tabindex="6"></td>
                                   
                                  </tr>
                                  <tr>
                                    <td>7</td>
                                    <td>Covering PHC </td>
                                    <td><input maxlength="20" type="text" placeholder="Covering PHC" name="coveringphc" id="coveringphc" value="" tabindex="7"></td>
                                  
                                  </tr>
                                  <tr>
                                    <td>8</td>
                                    <td>Trainee's Attendance </td>
                                    <td><input maxlength="20" type="text" placeholder="Trainee's Attendance " name="traineeattendance" id="traineeattendance" value="" tabindex="8"></td>
                                    
                                  </tr>  
                                  <tr>
                                    <td>9</td>
                                    <td>Star Performer </td>
                                    <td><input maxlength="20" type="text" placeholder="Star Performer" name="starperformer" id="starperformer" value="" tabindex="9"></td>
                                   
                                  </tr>                                 
                                </tbody>
                              </table>
                              </div><!-- table-responsive -->    
                                                         
                              <input type="hidden" id="record_id" name="record_id" value="" />
                               <div class="fieldgroup">
	              <input id="popupButtondp" type="button" style="width:10%; height:35px; margin-left: 5%" value="Update" class="btn btn-primary" tabindex="10">
	              
	              <label id="submitButtonWaitdp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
                  <label id="submitButtonErrordp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        
	      </div>
                              
              </form>
              
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
