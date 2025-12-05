<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script src="<%=context%>/js/genetics/geneticshealthcurationmaster.js"></script>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "RECORD_ID", "RSID", "PHENOTYPE", "GENOTYPE", "GENE",
			"PVALUE", "RISKALLELEMAF", "CIINTERVAL", "GENESYNONYMS",
			"CHROMOSOMEPOSITION", "CASES", "CONTROLS", "POPULATIONETHENICITY",
			"GENOTYPECASES", "PMID", "REFCITATION", "INFERENCE", "JOURNAL",
			"COMMENTS", "CURATEDBY", "CURATEDDATE", "QCONE", "FIRSTCOMMENT",
			"QCTWO", "SECONDCOMMENT", "APPROVEDBY", "APPROVEDDATE" ];
	var data = [ "record_id", "rsid", "phenotype", "genotype", "gene",
			"p_value", "risk_allele_maf", "ci_interval", "gene_synonyms",
			"chromosome_position", "cases", "controls", "population_ethencity",
			"geno_type_cases", "pmid", "ref_citation", "inference", "journal",
			"comments", "curated_by", "current_date", "qc_one",
			"first_comment", "qc_two", "second_comment", "approved_by",
			"approved_date" ];

	$(document)
			.ready(
					function() {

						$("#current_date").datepicker({
							dateFormat : 'dd-mm-yy',
							maxDate : 0,
							onSelect : function(datetext) {
								$('#current_date').val(datetext);
							}
						}).datepicker('setDate', new Date());
						$("#approved_date").datepicker({
							dateFormat : 'dd-mm-yy',
							maxDate : 0,
							onSelect : function(datetext) {
								$('#approved_date').val(datetext);
							}
						}).datepicker('setDate', new Date());

										 $("#HealthCurationForm").validate({
											rules: {
											    errorClass: "error",
												
												rsid : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												phenotype : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												genotype : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												gene : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												p_value : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												risk_allele_maf : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												ci_interval : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												gene_synonyms : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												chromosome_position : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												cases : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												controls : {
													isEndWithSpace : true,
													ckeckSpace : true,
													digits : true
												},
												population_ethencity : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												geno_type_cases : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												pmid : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												ref_citation : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												inference : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												journal : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												comments : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												curated_by : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												current_date : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												qc_one : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												first_comment : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												qc_two : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												second_comment : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												approved_by : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												approved_date : {
													isEndWithSpace : true,
													ckeckSpace : true
												}
											},
											messages : {

												rsid : {
													isEndWithSpace : "Rsid should not end with space"
												},

												phenotype : {
													isEndWithSpace : "Phenotype should not end with space"
												},

												genotype : {
													isEndWithSpace : "Genotype should not end with space",
													digits : "Please Enter Digits Only"
												},

												gene : {
													isEndWithSpace : "Gene should not end with space"
												},
												p_value : {
													isEndWithSpace : "Pvalue should not end with space",
													digits : "Please Enter Digits Only"
												},
												risk_allele_maf : {
													required : "Please Enter Risk Allele Maf",
													isEndWithSpace : "Risk Allele Maf should not end with space",
													digits : "Please Enter Digits Only"
												},
												ci_interval : {
													isEndWithSpace : "Ci_Interval should not end with space",
													digits : "Please Enter Digits Only"
												},
												gene_synonyms : {
													isEndWithSpace : "Gene_Synonyms should not end with space"
												},
												chromosome_position : {
													required : "Please Enter Chromosome_position",
													isEndWithSpace : "Chromosome_Position should not end with space"
												},
												cases : {
													isEndWithSpace : "Cases should not end with space",
													digits : "Please Enter Digits Only"
												},
												controls : {
													isEndWithSpace : "Controls should not end with space",
													digits : "Please Enter Digits Only"
												},
												population_ethencity : {
													isEndWithSpace : "Population_Ethencity should not end with space"
												},
												geno_type_cases : {
													isEndWithSpace : "Geno_Type_Cases should not end with space"
												},
												pmid : {
													isEndWithSpace : "Pmid should not end with space"
												},
												ref_citation : {
													isEndWithSpace : "Ref_Citation should not end with space"
												},
												inference : {
													isEndWithSpace : "Inference should not end with space"
												},
												journal : {
													isEndWithSpace : "Journal should not end with space"
												},
												comments : {
													isEndWithSpace : "Comments should not end with space"
												},
												curated_by : {
													isEndWithSpace : "Curated_By should not end with space"
												},
												current_date : {
													isEndWithSpace : "Current_Date should not end with space"
												},
												qc_one : {
													isEndWithSpace : "Qc_One should not end with space"
												},
												first_comment : {
													isEndWithSpace : "First_Comment should not end with space"
												},
												qc_two : {
													isEndWithSpace : "Qc_Two should not end with space"
												},
												second_comment : {
													isEndWithSpace : "Second_Comment should not end with space"
												},
												approved_by : {
													isEndWithSpace : "Approved_By should not end with space"
												},
												approved_date : {
													isEndWithSpace : "Approved Date should not end with space"
												},

											}

										});
						loadDataIntoMasterTable('GeneHealthCurationcData',
								'IHP_GEN_HEALTH_CURATION');
						
						$('#closePopup').click( function () {	
							$("#updateButton").prop("disabled", false);
							closePopup();

						});

					});
	function closePopup(){
		$('#closePopup').trigger("reset");
		document.getElementById('viewStatusPopup').style.display = "none";
	}
</script>
<style>
.error {
	color: red; /* red */
}

.media-body {
	margin-bottom: 5px
}

.btn.btn-primary.genbtn {
	width: 120px;
	padding: 4px;
	margin-top: 5px;
	margin-right: 5px;
}
</style>
<h4 class="pageHeader">Genetics Health Curation Master</h4>
<div class="mainpanel">
	<form id="HealthCurationForm" method="GET">
		<div class="pageheader" id="pageheader2" style="height: auto;">
			<div class="media">
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="rsid">RSID</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="rsid"
								type="text" class="form-control" placeholder="Enter rsid"
								name="rsid" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="phenotype">Pheno Type</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="phenotype"
								type="text" class="form-control" placeholder="Enter Pheno type"
								name="phenotype" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="genotype">Geno Type</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="genotype"
								type="text" class="form-control"
								placeholder="Enter Geno Type(Number)" name="genotype" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="gene">Gene</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="gene"
								type="text" class="form-control" placeholder="Enter Gene"
								name="gene" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="p_value">P Value</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="p_value"
								type="text" class="form-control"
								placeholder="Enter P Value(Number)" name="p_value" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="risk_allele_maf">Risk Allele Maf</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input
								id="risk_allele_maf" type="text" class="form-control"
								placeholder="Enter risk_allele_maf(Number)"
								name="risk_allele_maf" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="ci_interval">CI_Interval</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="ci_interval"
								type="text" class="form-control"
								placeholder="Enter ci_interval(Number)" name="ci_interval" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="gene_synonyms">Gene_Synonyms</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="gene_synonyms"
								type="text" class="form-control"
								placeholder="Enter gene_synonyms" name="gene_synonyms" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="chromosome_position">Chromosome_Position</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input
								id="chromosome_position" type="text" class="form-control"
								placeholder="Enter chromosome_position"
								name="chromosome_position" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="cases">Cases</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="cases"
								type="text" class="form-control"
								placeholder="Enter cases(Number)" name="cases" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="controls">Controls</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="controls"
								type="text" class="form-control"
								placeholder="Enter controls(Number)" name="controls" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="population_ethencity">Population_Ethencity</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="population_ethencity" class="form-control"
								placeholder="Enter population_ethencity"
								name="population_ethencity"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="geno_type_cases">Geno_Type_Cases</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="geno_type_cases" class="form-control"
								placeholder="Enter geno_type_cases" name="geno_type_cases"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="pmid">Pmid</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="pmid" class="form-control" placeholder="Enter pmid"
								name="pmid"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="ref_citation">Ref_Citation</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="ref_citation" class="form-control"
								placeholder="Enter ref_citation" name="ref_citation"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="inference">Inference</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="inference" class="form-control"
								placeholder="Enter inference" name="inference"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="journal">Journal</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="journal" class="form-control" placeholder="Enter journal"
								name="journal"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="comments">Comments</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="comments" class="form-control" placeholder="Enter comments"
								name="comments"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="curated_by">Curated_By</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="curated_by"
								type="text" class="form-control" placeholder="Enter curated_by"
								name="curated_by" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						Curated_Date
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="current_date" name="current_date" readonly="readonly" /> <span
								class="input-group-addon datepicker1"> <a href="#"
								onclick="$('#current_date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="qc_one">Qc_One</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="qc_one"
								type="text" class="form-control" placeholder="Enter qc_one"
								name="qc_one" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="first_comment">First_Comment</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="first_comment" class="form-control"
								placeholder="Enter first_comment" name="first_comment"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="qc_two">Qc_Two</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="qc_two"
								type="text" class="form-control" placeholder="Enter qc_two"
								name="qc_two" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="second_comment">Second_Comment</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="second_comment" class="form-control"
								placeholder="Enter second_comment" name="second_comment"></textarea>
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="approved_by">Approved_By</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="approved_by"
								type="text" class="form-control" placeholder="Enter approved_by"
								name="approved_by" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="approved_date">Approved_Date</label>
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="approved_date" name="approved_date" readonly="readonly" />
							<span class="input-group-addon datepicker1"> <a href="#"
								onclick="$('#approved_date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
					<div class="col-6-12">
						<br> <input type="button" class="btn btn-primary genbtn"
							id="insertRecord"
							onclick="sendAction('GeneHealthCurationcData.htm','insert')"
							value="Insert"> <input type="button"
							class="btn btn-primary genbtn" id="updateRecord"
							onclick="sendAction('GeneHealthCurationcData.htm','update')"
							value="Update"> <input type="button"
							class="btn btn-primary genbtn" id="viewrecord"
							onclick="viewHistory();" value="View History">
					</div>
				</div>

			</div>
			<br>
		</div>

		<input type="hidden" name="record_id" id="record_id">
	</form>
	<img id="loadingImage"
		style="position: fixed; top: 50%; left: 50%; display: none;"
		src="../images/loading2.gif">
	<div class="contentpanel">
		<div id="tableContainer" class="panel panel-primary-head">
			<table id="exRowTable"
				class="table table-striped table-bordered responsive"></table>
		</div>
		<br />
	</div>
	<%@ include file="../Genetics/geneticsHealthCurationPopup.jsp"%>
</div>


