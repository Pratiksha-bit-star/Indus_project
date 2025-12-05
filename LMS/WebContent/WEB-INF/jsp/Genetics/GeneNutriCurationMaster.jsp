<%@ include file="../HeaderWithLeftPanel.jsp"%>
<script
	src="<%=context%>/js/genetics/geneticsnutritioncurationmaster.js"></script>
<script>
	//---------------- This variable defines the table header for the page ------------------------------------------------------------
	var headers = [ "RECORD_ID", "RSID", "PHENOTYPE", "GENOTYPE", "GENE",
			"OUTCOME", "YOURRESULTS", "CATEGORY", "INFERENCE", "REFERENCE",
			"JOURNAL", "COMMENTS", "CURATEDBY", "CURATEDDATE", "QCONE",
			"COMENTONE", "QCTWO", "COMENTTWO", "APPROVEDBY", "APPROVEDDATE" ];
	var data = [ "record_id", "rsid", "phenotype", "genotype", "gene",
			"outcome", "your_results", "category", "inference", "reference",
			"journal", "comments", "curated_by", "current_date", "qc_one",
			"coment_one", "qc_two", "coment_two", "approved_by",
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

						$("#NutritionCurationForm")
								.validate(
										{
											errorClass : "error",
											rules : {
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
												outcome : {
													isEndWithSpace : true,
													ckeckSpace : true
												},

												your_results : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												category : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												inference : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												reference : {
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
												curated_date : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												qc_one : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												coment_one : {
													isEndWithSpace : true,
													ckeckSpace : true
												},
												qc_two : {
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
												outcome : {
													isEndWithSpace : "OutCome should not end with space"
												},
												your_results : {
													isEndWithSpace : "Your_Results should not end with space"
												},
												category : {
													isEndWithSpace : "Category should not end with space"
												},
												inference : {
													isEndWithSpace : "Inference should not end with space"
												},
												reference : {
													isEndWithSpace : "Reference should not end with space"
												},
												journal : {
													isEndWithSpace : "Journal should not end with space"
												},
												comments : {
													isEndWithSpace : "Comments should not end with space"
												},
												curated_by : {
													isEndWithSpace : "Curated_by should not end with space"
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

												curated_by : {
													isEndWithSpace : "Curated_By should not end with space"
												},
												curated_date : {
													isEndWithSpace : "Curated_Date should not end with space"
												},
												qc_one : {
													isEndWithSpace : "Qc_One should not end with space"
												},
												qc_two : {
													isEndWithSpace : "qc_two should not end with space"
												},
												coment_one : {
													isEndWithSpace : "Coment_One should not end with space"
												},
												coment_two : {
													isEndWithSpace : "Coment_Two should not end with space"
												},
												approved_by : {
													isEndWithSpace : "Approved_By should not end with space"
												},
												approved_date : {
													isEndWithSpace : "Approved_Date should not end with space"
												},

											}

										});
						loadDataIntoMasterTable('GeneNutriCurationcData',
								'IHP_GEN_NUTRI_CURATION');

						$('#closePopup').click(function() {
							$("#updateButton").prop("disabled", false);
							closePopup();

						});

					});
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
<h4 class="pageHeader">Genetics Nutrition Curation Master</h4>
<div class="mainpanel">
	<form id="NutritionCurationForm" method="GET"">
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
						<label for="outcome">OutCome</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="outcome"
								type="text" class="form-control" placeholder="Enter outcome"
								name="outcome" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="your_results">Your Results</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="your_results"
								type="text" class="form-control"
								placeholder="Enter your_results" name="your_results" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="category">Category</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="category"
								type="text" class="form-control" placeholder="Enter category"
								name="category" />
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
						<label for="reference">Reference</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="reference"
								type="text" class="form-control" placeholder="Enter reference"
								name="reference" />
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="journal">Journal</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="journal"
								type="text" class="form-control" placeholder="Enter journal"
								name="journal" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="comments">Comments</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="comments" class="form-control" placeholder="Enter comments"
								name="comments"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="curated_by">Curated_By</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="curated_by"
								type="text" class="form-control" placeholder="Enter curated_by"
								name="curated_by" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="curated_date">Curated_Date</label>
						<div class="input-group">
							<input type="text" class="form-control" placeholder="mm/dd/yyyy"
								id="current_date" name="current_date" readonly="readonly" /> <span
								class="input-group-addon datepicker1"> <a href="#"
								onclick="$('#current_date').datepicker('show'); return false"><i
									class="glyphicon glyphicon-calendar"></i></a>
							</span>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="qc_one">Qc_One</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="qc_one"
								type="text" class="form-control" placeholder="Enter qc_one"
								name="qc_one" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="coment_one">Comment One</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="coment_one" class="form-control" placeholder="Enter coment"
								name="coment_one"></textarea>
						</div>
					</div>
				</div>
				<div class="media-body">
					<div class="col-6-12 ">
						<label for="qc_two">Qc_Two</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="qc_two"
								type="text" class="form-control" placeholder="Enter qc_two"
								name="qc_two" />
						</div>
					</div>
					<div class="col-6-12 ">
						<label for="coment_two">Comment Two</label>
						<div class="input-group">
							<span class="input-group-addon"></span>
							<textarea style="width: 100%; height: 115px; resize: none;"
								id="coment_two" class="form-control" placeholder="Enter coment"
								name="coment_two"></textarea>
						</div>
					</div>
				</div>



				<div class="media-body">
					<div class="col-6-12 ">
						<label for="approved_by">Approved_By</label>
						<div class="input-group">
							<span class="input-group-addon"></span> <input id="approved_by"
								type="text" class="form-control" placeholder="Enter approved_by"
								name="approved_by" />
						</div>
					</div>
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
				</div>
				<div class="media-body">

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

		<input type="text" name=record_id id="record_id">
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
	<%@ include file="../Genetics/geneticsNutritionCurationPopup.jsp"%>
</div>


