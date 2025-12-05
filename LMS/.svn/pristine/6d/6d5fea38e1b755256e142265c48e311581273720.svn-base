<%@ include file="../HeaderWithLeftPanel.jsp" %>
 <script src="<%= context%>/js/phc/phc.js"></script>  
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
       <h4 class="pageHeader">Lead Activities</h4>
       <div class="mainpanel">
      
          <form id="newformphc">
                              <div class="table-responsive">
                              <table class="table table-bordered mb30">
                                <thead>
                                  <tr>
                                    <th>#</th>
                                    <th>Lead Activities</th>
                                    <th>Achievement</th>
                                    <th>Achievement %</th>
                                    <th>Target</th>
                                  </tr>
                                </thead>
                                <tbody>
                                  <tr>
                                    <td>1</td>
                                    <td>No of Presentations</td>
                                    <td><input maxlength="20" type="text" placeholder="No of Presentations" name="presentations" id="presentations" value="${phcload.presentations}" tabindex="1"></td>
                                    <td>
                                       <c:if test="${phcachievement.presentations != 'NaN'}">
                                          ${phcachievement.presentations}
                                       </c:if>
                                    </td>
                                    <td>${phctarget.presentations}</td>
                                  </tr>
                                  <tr>
                                    <td>2</td>
                                    <td>Clinical Camps</td>
                                    <td><input maxlength="20" type="text" placeholder="Clinical Camps" name="clinicalcamps" id="clinicalcamps" value="${phcload.clinicalcamps}" tabindex="2"></td>
                                    <td>${phcachievement.clinicalcamps}</td>
                                    <td>${phctarget.clinicalcamps}</td>
                                  </tr>
                                  <tr>
                                    <td>3</td>
                                    <td>Seminars</td>
                                    <td><input maxlength="20" type="text" placeholder="seminars" name="seminars" id="seminars" value="${phcload.seminars}" tabindex="3"></td>
                                    <td>${phcachievement.seminars}</td>
                                    <td>${phctarget.seminars}</td>
                                  </tr>
                                  <tr>
                                    <td>4</td>
                                    <td>Natural Market (No)</td>
                                    <td><input maxlength="20" type="text" placeholder="Natural Market (No)" name="naturalmarket" id="naturalmarket" value="${phcload.naturalmarket}" tabindex="4"></td>
                                    <td>${phcachievement.naturalmarket}</td>
                                    <td>${phctarget.naturalmarket}</td>
                                  </tr>
                                  <tr>
                                    <td>5</td>
                                    <td>Seminar Attendee's  </td>
                                    <td><input maxlength="20" type="text" placeholder="Seminar Attendee's  " name="seminarattendee" id="seminarattendee" value="${phcload.seminarattendee}" tabindex="5"></td>
                                    <td>${phcachievement.seminarattendee}</td>
                                    <td>${phctarget.seminarattendee}</td>
                                  </tr>
                                  <tr>
                                    <td>6</td>
                                    <td>Cold Call </td>
                                    <td><input maxlength="20" type="text" placeholder="Cold Call " name="coldcall" id="coldcall" value="${phcload.coldcall}" tabindex="6"></td>
                                    <td>${phcachievement.coldcall}</td>
                                    <td>${phctarget.coldcall}</td>
                                  </tr>
                                  <tr>
                                    <td>7</td>
                                    <td>Covering PHC </td>
                                    <td><input maxlength="20" type="text" placeholder="Covering PHC" name="coveringphc" id="coveringphc" value="${phcload.coveringphc}" tabindex="7"></td>
                                    <td>${phcachievement.coveringphc}</td>
                                    <td>${phctarget.coveringphc}</td>
                                  </tr>
                                  <tr>
                                    <td>8</td>
                                    <td>Trainee's Attendance </td>
                                    <td><input maxlength="20" type="text" placeholder="Trainee's Attendance " name="traineeattendance" id="traineeattendance" value="${phcload.traineeattendance}" tabindex="8"></td>
                                    <td>${phcachievement.traineeattendance}</td>
                                    <td>${phctarget.traineeattendance}</td>
                                  </tr>  
                                  <tr>
                                    <td>9</td>
                                    <td>Star Performer </td>
                                    <td><input maxlength="20" type="text" placeholder="Star Performer" name="starperformer" id="starperformer" value="${phcload.starperformer}" tabindex="9"></td>
                                    <td>${phcachievement.starperformer}</td>
                                    <td>${phctarget.starperformer}</td>
                                  </tr>                                 
                                </tbody>
                              </table>
                              </div><!-- table-responsive -->    
                                                         
                              <input type="hidden" id="record_id" name="record_id" value="${phcload.record_id}" />
                               <div class="fieldgroup">
	              <input id="popupButtondp" type="button" style="width:10%; height:35px; margin-left: 5%" value="Update" class="btn btn-primary" tabindex="10">
	              
	              <label id="submitButtonWaitdp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Please wait...</label>
                  <label id="submitButtonErrordp" style="display:none; margin-left: 114px; margin-top: 10px; text-shadow: 0px 0px 0px; left:30px;" >Error Occured while saving data, please check your input data . If issue persists, please contact your system administrator </label>
        
	      </div>
                              
              </form>
              
           </div><!-- contentpanel -->
       </div><!-- mainpanel -->
