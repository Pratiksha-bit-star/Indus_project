<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Offer ID","Display Start Date","Display End Date","Message"];
     var data    = ["offer_Id","First_Start_Date","First_End_Date","Small_Description"];
      $(document).ready(function() {
    	  getDBDataCount();
    	  $("#datepicker").datepicker({
       	      dateFormat: 'dd-mm-yy',
       	      maxDate: 0,
       	      onSelect: function(datetext)
       	      {
       	    	  $('#datepicker').val(datetext);
       	      }
       	   }).datepicker('setDate', new Date());
    	  $("#datepicker0").datepicker({
       	      dateFormat: 'dd-mm-yy',
       	      maxDate: 0,
       	      onSelect: function(datetext)
       	      {
       	    	  $('#datepicker0').val(datetext);
       	      }
       	   }).datepicker('setDate', new Date());
    	
    	   $("#masterForm").validate({
	  			rules: {
	  				 errorClass: "error",
	  				First_Start_Date : {
	    					 required: true,
	    					 minlength : 3,
		    			     maxlength :50,
	    					 alphanumericWithSpace : true,
	    					 isEndWithSpace : true,
	     			         ckeckSpace : true
	    			    },
	    			    First_End_Date : {
	    			    	required: true,
	    			    	minlength : 3,
	    			    	maxlength :150,
	    			    	isEndWithSpace : true,
	    			        ckeckSpace : true
	    			    },
	    			    Small_Description:{
	    			    	required: true,
	    			    	stringWithspace:true,
	    			    }
	    			  
	    			},
	    			messages: {
	    				First_Start_Date: "Please Enter First Start Date",
	    				First_End_Date: "Please Enter First End Date",
	    				Small_Description:{
	    					required:"Please Enter Short Description",
	    				}
	    				
	    			},
	    			highlight: function(element, errorClass) {}	
    	      }); 
    
    	  loadDataIntoMasterTable('getIndusiteOffer','indusOfferMaster');
   });
      
      function getDBDataCount()
      {
    		$.ajax({
    			 type: "GET",
    			 dataType: 'json',
    		     url: "getIndusiteOffer.htm",
    		     success: function(data)
    		     {
    		    	if(data.length=='1'){
    		    		 $('#insertRecord').hide();
    		    		}
    		    	else{
    		    		 $('#insertRecord').show();
    		    	}
    			 },
    		     error: function(response)
    		     {
    		     }
    	 });
      }
      function validSelection()
      {
    	  var checkStatus = document.getElementById("buttonUpdate").checked;
    	 if(checkStatus==false)
    		 {
    		 alert("Please select row...!");
    		 return false;
    		 }
      }
    </script> 
     <style>
    	.error {
		    color:red;  /* red */
		}
    	/* .valid {
    		color:#009900;
		} */
		.multiselect {
  width: 200px;
}

.selectBox {
  position: relative;
}

.selectBox select {
  width: 100%;
  font-weight: bold;
}

.overSelect {
  position: absolute;
  left: 0;
  right: 0;
  top: 0;
  bottom: 0;
}

#checkboxes {
  display: none;
  border: 1px #dadada solid;
    position: absolute;
    width: 250px;
    height: 108px;
    overflow-y: scroll;
        padding: 5px 8px;
}
#checkboxes input[type=checkbox] {
    width: 15px;
    height: 15px;
    margin-right: 3px;
    margin-top: 0px;
}

#checkboxes label {
  display: block;
}

#checkboxes label:hover,#checkboxes input[type=checkbox]:hover {background:transperent!important}
    </style>
    <h4 class="pageHeader">Indusites Informative Message</h4>
     <form id="masterForm" method="GET" action="./exporthistory.xls">
    <div class="mainpanel">
        <div class="pageheader" id="pageheader2" style="height: 370px;">
            <div class="media">
               <div class="media-body"> 
                 <div class="col-3-12 "> Display Start Date <div class="input-group">
		                    <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker" name="datepicker" />
                             <span class="input-group-addon datepicker1"><a href="#" onclick="$('#datepicker').datepicker('show'); return false"><i  class="glyphicon glyphicon-calendar"></i></a></span>
		                    </div></div>
	                        <div class="col-3-12 ">Display End Date <div class="input-group">
		                    <input type="text" class="form-control" placeholder="mm/dd/yyyy" id="datepicker0" name="datepicker0"/>
                            <span class="input-group-addon"><a href="#" onclick="$('#datepicker0').datepicker('show'); return false"><i class="glyphicon glyphicon-calendar"></i></a></span>
		                   </div></div>
	            </div>
	            <div class="media-body">
	                 <div class="col-3-12 ">
						Short Description
						<div class="input-group">
							<textarea id="Small_Description" placeholder="Enter Short Description"
								name="Small_Description"
								style="width: 700px; height: 84px; margin: 0px;"></textarea>
							<span class="input-group-addon"></span>
						</div>
					</div>
                     <div class="col-3-12" >
                     <input style="margin-left:500px;" type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getIndusiteOffer','insert')" value="Insert">&nbsp;
	               	<input style="margin-left:500px;" type="button"  class="btn btn-primary" id="updateRecord" onclick="validSelection();sendAction('getIndusiteOffer','update');" value="Update">&nbsp;	
		            </div>
		            <label style="margin-left:-9%;margin-top: 27px;" id="actionInfo"></label>
                </div>
	         </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:233px;margin-top:-195px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
          <table  id="exRowTable" class="table table-striped table-bordered responsive" ></table>
         </div><!-- panel -->                            
        </div><!-- contentpanel -->
       </div><!-- mainpanel -->

