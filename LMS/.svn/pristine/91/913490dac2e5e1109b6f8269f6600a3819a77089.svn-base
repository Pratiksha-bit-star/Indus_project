<%@ include file="../HeaderWithLeftPanel.jsp" %> 
    <script src="<%= context%>/js/master.js"></script>
    <script>
      //---------------- This variable defines the table header for the page ------------------------------------------------------------
     var headers = ["Record ID","DOMAIN","HOSPITAL NAME","URL","PRODUCT CODE","HOSPITAL IMAGE","HOSPITAL ADDRESS",
                    "CITY","STATE","HOSPITAL DESCRIPTION","SERVICES","CC NAME","PRODUCT IDENTIFIRE","LONGITUTE","LATITUDE",
                    "CENTER CODE","CC NUMBER","CC EMAIL","COUNTRY","ENABLED"];
     var data    = ["slNo","domain","hospital_name","url","product_code","hospital_image","hospitial_address",
                    "city","state","hospital_desc","services","cc_name","product_idfr","cc_longitude","cc_latitude",
                    "centerCode","cc_number","cc_email","country","enabled"];
      $(document).ready(function() {
    		
    	  $("#masterForm").validate({
	  			rules: {
	  				 errorClass: "error",
	  					cc_number : {
	    			        required: true,
	    			        digits: true,
	    			        minlength : 10,
	    			        maxlength :15
	    				},
	    				latitude : {
	    			        required: true,
	    			        minlength:2,
	    			        maxlength:10,
	    			        isFloat : [$('#longitude').val()]
	    			      
	    				},
	    				longitude : {
	    			        required: true,
	    			        minlength:2,
	    			        maxlength:10,
	    			        isFloat : [$('#longitude').val()]
	    			    },
	    			    center_code : {
	    			        required : true,
	    			        digits :true,
	    			        maxlength : 10,
	    			        minlength : 1
	    			       
	    				},
	    				hospital_name : {
	    			        required: true,
	    			        minlength:2,
	    			        maxlength:200,
	    			        isEndWithSpace : true,
	    			        notAllowSpecialSym :true,
	    			        ckeckSpace : true,
	    			        noDigit : true
	    			    },
	    				 url : {
	    					 ckeckSpace : true,
	    					 isEndWithSpace : true,
	    					 notAllowSpecialSym :true
	    				}, 
	    				hospital_address : {
	    			        required: true,
	    			        minlength:5,
	    			        maxlength:500,
	    			        checkAddress :true,
	    			        isEndWithSpace : true,
	    			        ckeckSpace : true,
	    			        atleatOneChar: true
	    			       
	    			    },
	    				city : {
	    					required: true,
	    			        minlength:2,
	    			        maxlength:25,
	    			        stringWithspace : true,
	    			        isEndWithSpace : true,
	    			        ckeckSpace : true
	    			       
	    			    },
	    				state : {
	    					required: true,
	    			        minlength:2,
	    			        maxlength:25,
	    			        stringWithspace : true,
	    			        isEndWithSpace : true,
	    			        ckeckSpace : true,
	    			       
	    			    },
	    				services : {
	    					required: true,
	    					 minlength:1,
		    			     maxlength:1000,
		    			     notAllowSpecialSym :true,
		    			     isEndWithSpace : true,
	    					 ckeckSpace : true,
	    					 atleatOneChar: true
	    					
	    			    },
	    				cc_name :{
	    					 required: true,
	    					 minlength:2,
	    					 maxlength:30,
	    					 stringWithspace : true,
	    					 isEndWithSpace : true,
	    					 ckeckSpace : true,
	    					
	    				},
	    				cc_email :{
	    					required: true,
	    					email : true
	    				},
	    				hospital_image :{
	    					 required: true,
	    					 minlength:1,
		    			     maxlength:100,
		    			     notAllowSpecialSym : true
	    				},
	    				hospital_Desc :{
	    					 required: true,
	    					 minlength:1,
		    			     maxlength:1000,
		    			     notAllowSpecialSym :true,
		    			     isEndWithSpace : true,
	    					 ckeckSpace : true,
	    					 atleatOneChar: true
	    					 
	    				},
	    				country : {
	    			        required: true,
	    			        minlength:2,
	    			        maxlength:25,
	    			        stringWithspace : true,
	    			        isEndWithSpace : true,
	    			        ckeckSpace : true,
	    			      
	    				},
	    				product_idfr :{
	    					required: true,
	    					 minlength:1,
		    			     maxlength:5,
	    					alphanumeric : true
	    				},
	    				product_code :{
	    					 required: true,
	    					 minlength:1,
		    			     maxlength:10,
	    					 digits : true,
	    					
	    				},
	    				domain:{
	    					required: true,
	    					OnlyString : true
	    				}
	    			},
	    			messages: {
	    				cc_number:{
	    					required: "Please Enter CC No.",
	    					digits: "Please Enter Only Digits"
	    				},
	    				cc_name: "Please Enter CC Name",
	    				cc_email: "Please Enter CC Email",
	    				center_code: "Please Enter Center Code",
	    				hospital_name: "Please Enter Hospital Name",
	    				hospital_image: "Please Enter Hospital Image",
	    				hospital_address: "Please Enter Hospital Address",
	    				hospital_Desc: "Please Enter Hospital Description",
	    				services: "Please Enter Services",
	    				country: "Please Enter Country",
	    				state: "Please Enter State",
	    				city: "Please Enter City",
	    				product_idfr: "Please Enter Product Identifier",
	    				product_code: {
	    					required: "Please Enter Product Code",
	    					digits: "Please Enter Digits Only"
	    				},
	    				domain: "Please Enter Domain",
	    				longitude: "Please Enter Longitude in number format ",
	    				latitude: "Please Enter Latitude in number format"
	    			}
    	        
    	      });
    	 loadDataIntoMasterTable('getCheckupCenter.htm','CheckupCenter');
    });
    </script> 
    
    <style>
    	.error {
		    color:red;  /* red */
		}
    	/* .valid {
    		color:#009900;
		} */
    </style>
    <h4 class="pageHeader">Check-up Center Details</h4>
    <div class="mainpanel">
     <form id="masterForm" method="GET" action="./exporthistory.xls">
        <div class="pageheader" id="pageheader2" style="height: 365px;">
            <div class="media">
               <div class="media-body"> 
	                  <div class="col-3-12 ">CC Number <div class="input-group">
	                      	<input id="cc_number" type="text" class="form-control" placeholder="Enter CC Number" name="cc_number" maxlength=15 />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	                   <div class="col-3-12 ">CC Name<div class="input-group">
                        	 <input id="cc_name" type="text" class="form-control" placeholder="Enter CC Name " name="cc_name" />
                      		<span class="input-group-addon"></span>
                   		</div></div>
	                    <div class="col-3-12 ">CC Email<div class="input-group">
	                         <input id="cc_email" type="text" class="form-control" placeholder="Enter CC Email" name="cc_email" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	                   <div class="col-3-12 ">Center Code<div class="input-group">
	                         <input id="center_code" type="text" class="form-control" placeholder="Enter Center Code" name="center_code" maxlength=10 />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	            </div>
	            <div class="media-body">
	            	<div class="col-3-12 ">Hospital Name <div class="input-group">
                      <input id="hospital_name" type="text" class="form-control" placeholder="Enter hospital Name" name="hospital_name" />
                      <span class="input-group-addon"></span>
                   </div></div>
                   	<div class="col-3-12 ">Hospital Image <div class="input-group">
                      <input id="hospital_image" type="text" class="form-control" placeholder="Enter hospital image Path" name="hospital_image" />
                      <span class="input-group-addon"></span>
                   </div></div>
                   <div class="col-3-12 ">Hospital Description<div class="input-group">
                         <input id="hospital_Desc" type="text" class="form-control" placeholder="Enter Hospital Description " name="hospital_Desc" />
                      	<span class="input-group-addon"></span>
                   </div></div>
                     <div class="col-3-12 ">Hospital Address<div class="input-group">
                         <input id="hospital_address" type="text" class="form-control" placeholder="Enter Hospital Address " name="hospital_address" />
                      	<span class="input-group-addon"></span>
                   </div></div>
                </div>
	             <div class="media-body">
	              <div class="col-3-12 ">Services<div class="input-group">
                         <input id="services" type="text" class="form-control" placeholder="Enter Services" name="services" />
                      	<span class="input-group-addon"></span>
                   </div></div>
	            	<div class="col-3-12 ">Country<div class="input-group">
                         <input id="country" type="text" class="form-control" placeholder="Enter Country" name="country" />
                      	<span class="input-group-addon"></span>
                   </div></div>
	            	<div class="col-3-12 ">State<div class="input-group">
                         <input id="state" type="text" class="form-control" placeholder="Enter State " name="state" />
                      	<span class="input-group-addon"></span>
                   </div></div>
    				<div class="col-3-12 ">City<div class="input-group">
                         <input id="city" type="text" class="form-control" placeholder="Enter city" name="city" />
                      	<span class="input-group-addon"></span>
                   </div></div>
               </div>
	            <div class="media-body">
	            	<div class="col-3-12 ">Product identifier<div class="input-group">
                         <input id="product_idfr" type="text" class="form-control" placeholder="Enter Product Identifier" name="product_idfr" />
                      	<span class="input-group-addon"></span>
                   </div></div>
                   	<div class="col-3-12 ">Product Code<div class="input-group">
	                         <input id="product_code" type="text" class="form-control" placeholder="Enter Product Code" name="product_code" maxlength=10/>
	                      	<span class="input-group-addon"></span>
	                   </div></div>
                   	<div class="col-3-12 ">Enabled<div class="input-group">
						<select class="form-control" name='enabled' id='enabled'>
							<option value="0" >False</option>
							<option value="1" >True</option>
						</select>
							<span class="input-group-addon"></span>
						</div></div>
                    <div class="col-3-12 ">Domain<div class="input-group">
                         <input id="domain" type="text" class="form-control" placeholder="Enter Domain" name="domain" />
                      	<span class="input-group-addon"></span>
                   </div></div>
	          </div>
	            <div class="media-body">
	             		<div class="col-3-12 ">Longitude<div class="input-group">
	                        <input id="longitude" type="text" class="form-control" placeholder="Enter Longitude" name="longitude" />
	                      	<span class="input-group-addon"></span>
	                	 </div></div>
	            		<div class="col-3-12 ">Latitude<div class="input-group">
	                         <input id="latitude" type="text" class="form-control" placeholder="Enter Latitude" name="latitude" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	                   <div class="col-3-12 ">Url<div class="input-group">
	                         <input id="url" type="text" class="form-control" placeholder="Enter Url" name="url" />
	                      	<span class="input-group-addon"></span>
	                   </div></div>
	                   
                  <div class="col-3-12" style=" margin-top: 17px;">
	               		<input type="button"  class="btn btn-primary" id="updateRecord" onclick="sendAction('getCheckupCenter.htm','update')" value="Update">&nbsp
	                    <input style="margin-left:13px;" type="button"  class="btn btn-primary" id="insertRecord" onclick="sendAction('getCheckupCenter.htm','insert')" value="Insert"> 
		            </div>
	               <div >
	               		<label style="margin-left:75%; margin-top: 10px;" id="actionInfo"></label>
	               </div>
	           </div>
	           
            </div>
            </div>
        </div><!-- pageheader3 -->
        <input type="hidden" name="recordID" id="recordID">
       </form> 
       <img id="loadingImage" style="position: fixed;top: 50%;left: 50%; display:none;" src="../images/loading2.gif">
       
        <div class="contentpanel"  style="margin-left:233px;margin-top:0px;">
          <div id="tableContainer" class="panel panel-primary-head"><!-- panel-heading -->
                
            <table  id="exRowTable" class="table table-striped table-bordered responsive" ></table>

          </div><!-- panel -->           
            <br /><!-- panel --><!-- panel -->                  
        </div><!-- contentpanel -->
        
        
    </div><!-- mainpanel -->

