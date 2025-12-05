<%@ include file="HeaderWithLeftPanel.jsp" %> 
   <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
      var headers = ["Record ID","Status","Sub Status","Follow Up Date","Lead Date","Source","Client Name","Contact No.","Alternate no","City","Email","Query","Age","Gender",
                     "Caller Name","Assigned Date","Source Through","Open/Close","Closure Remark","Distributed By","Package Pitched","Family Package Pitched","Count","Customer Rating","100ML (100_Box_Qty)","200ML (50_Box_Qty)","500ML (20_Box_Qty)","1LTS (10_Box_Qty)",
                     "5LTS (2_Box_Qty)","10LTS (1_Box_Qty)","Total Box Qty","Pincode","Slot","Booking Date","Address","MemberId"];
      var data    = ["record_id","status","substatus","followdate","ldate","source","clientname","contno","alternateno","city","email","query","age","gender",
                     "callername","assigndate","sourth","openclosed","closure_remark","distruby","pkg_pitched","pkg_pitched_status","pkg_pitched_count","rate_customer","s_100_ML","s_200_ML","s_500_ML","s_1_LTS",
                     "s_5_LTS","s_10_LTS","total_box_qty","PINCODE","SLOT","BOOKING_DATE","ADDRESS","member_id"];
    </script>
     <style>
    	.error {
		    color:red;  /* red */
		}
		</style>
    <h4 class="pageHeader">Lead Report - Search By Email/Phone no.</h4>
    <div class="mainpanel">
     <form id="validateform">
        <div class="pageheaderforsearch" id="pageheader2">
            <div class="media">
              <div class="media-body">
                <div class="col-3-12 " style="width: 260px">Mobile No <div class="input-group">
                   <input type="text" class="form-control" placeholder="Enter Mobile No." name="mobno" />
                </div></div>
                <div class="col-3-12 " style="width: 260px">Email Id<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Email Id" name="email"/>
                </div></div>
                <div class="col-3-12 " style="width: 210px">Record Id<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Record Id" name="recordId"/>
                </div></div>
                <div class="col-3-12 " style="width: 210px">Name<div class="input-group">
                     <input type="text" class="form-control" placeholder="Enter Name" name="clientname"/>
                </div></div>
               <div class="col-2-11" style=" margin-top: 50px; position: absolute;"><br>
               <sec:authorize url="/historyGetData.htm">  
                  <input type="button"  class="btn btn-primary" id="getHistoryButton" value="Get Data">
               </sec:authorize>
               <sec:authorize url="/historyAssignLead.htm">
                  &nbsp <input type="button"  class="btn btn-primary" id="assignLeads" onclick="check();" value="Assign Leads">
               </sec:authorize>
               </div>
              </div>
            </div>
        </div><!-- pageheader3 -->
                            
        <!-- <input type="hidden" name="status"> -->
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="images/loading2.gif">
        <div class="contentpanel">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table id="exRowTable" class="table table-striped table-bordered responsive"></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->
             <%@ include file="AssignLeadForm.jsp" %>                   
        </div><!-- contentpanel -->
    </div><!-- mainpanel -->
<%@ include file="New_Form.jsp" %>
