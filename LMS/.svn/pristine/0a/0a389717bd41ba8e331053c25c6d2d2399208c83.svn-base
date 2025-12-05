<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<style>
#newformpa .fieldgroup label{font-size:11px;}
.basic-grey input[type="text"], .basic-grey input[type="email"], .basic-grey select, .basic-grey input[type="password"], .basic-grey input[type="number"]{height:30px !important;}
.basic-grey label > span{font-size:12px;}
label{width:107% !important; max-width: none !important;}

.basic-grey label {
    display: block;
    margin: 9px 0 0 30px;
} 
.error{color:red;}
.basic-grey label .error{
    display: block;
   margin-left:9px;
} 
.broadcast
{
    height: 455px !important;
    margin-top: 5% !important;
    width: 950px !important;
}
.col-1-2, .col-6-12 {
    width: 43%;
} 
#viewStatusPopup {  background-color: #313131;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.98;
    overflow: scroll;
    position: fixed;
    top: 0;
    width: 100%;}
.basic-grey select{height:auto !important; width:100%}
</style>

<div id="viewStatusPopup" style="overflow:scroll;">
<div class="broadcast userquery">
      <div class="form">
        <form class="basic-grey" id="newPopupForm">
        <img id="closePopup" src="<%= request.getContextPath()%>/images/3.png" style="margin-left:857px;"/>
        <h1 align="center" style="margin-bottom: 6px;"> Record Status View</h1>
        <div class="col-10-12" style="margin-left:130px;">
                <br>
	            <div>
	          	<b>Record ID :</b><input type="text" placeholder="Record ID" name="record_idNew" id="record_idNew" style="width: 200px !important;margin-left: 18px;" readonly="readonly">
	          	<b>phenotype :</b><input type="text" placeholder="phenotype" name="phenotypeNew" id="phenotypeNew" style="width: 200px !important;margin-left: 21px;" readonly="readonly" >
	           </div>
	           <br>
	            <div>
	          	<b>genotype :</b><input type="text" placeholder="genotype" name="genotypeNew" id="genotypeNew" style="width: 200px !important;margin-left: 5px;" readonly="readonly">
	          	<b>gene :</b><input type="text" placeholder="gene" name="geneNew" id="geneNew" style="width: 200px !important;margin-left: 26px;" readonly="readonly">
	          </div>
	          <br>
	          <div>
	          	<b>p_value :</b><input type="text" placeholder="p_value" name="p_valueNew" id="p_valueNew" style="width: 200px !important;" readonly="readonly">
	          	<b>risk_allele_maf :</b><input type="text" placeholder="risk_allele_maf" name="risk_allele_mafNew" id="risk_allele_mafNew" style="width: 200px !important;margin-left: 1px;" readonly="readonly">
	          </div>
	          <br>
	          <div>
	          <b>ci_interval :</b><input type="text" placeholder="ci_interval" name="" id="ci_intervalNew" style="width: 200px !important;margin-left: 13px;" readonly="readonly">
	          </div>
	          <br>
	          <span><b>gene_synonyms :</b></span>
	          <div style="margin-top: -16px;">
	          	<input type="text" placeholder="gene_synonyms" name="gene_synonymsNew" id="gene_synonymsNew"  tabindex="5" style="width: 200px !important;margin-left: 73px;" readonly="readonly">
	          </div>
	         </div>
        </form>
      </div>
    </div>
</div>
<!-- ------------------- End New Form ------------------------------------------------------------- -->   
